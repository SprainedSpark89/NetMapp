package io.github.SprainedSpark89.netmapp.version.translation;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Per-connection world/session state shared by the two pumps of one {@link Proxy} connection.
 *
 * <p><b>Coordinate spaces.</b> "Server space" is the coordinate system of the backend server (the
 * source server for clientbound traffic). "Client space" is what the translated client sees. The
 * offset maps server space to client space:
 *
 * <pre>
 *   clientCoord = serverCoord + offset
 *   serverCoord = clientCoord - offset
 * </pre>
 *
 * Offsets are applied to absolute block/player/entity coordinates, never to relative move deltas.
 * They may be fractional for player positions, but block and chunk helpers treat the offset as a
 * whole number of blocks ({@link #getBlockOffsetX()} etc.). Chunk packets sent by the proxy are
 * only shifted when the X/Z offsets are exact multiples of 16 (see {@link #isChunkAligned()});
 * use the chunk helpers from {@link #buildClassicLevelPackets} when generating chunks yourself.
 *
 * <p><b>Limits.</b> World limits are an optional box in server space. When enabled, serverbound
 * player movement is clamped into the box (see {@link #isClampPlayerToLimits()}) and the proxy
 * teleports the client back when it crosses a boundary. Limits do not create a real world
 * border: alpha+ clients can still walk into chunks that were never sent.
 *
 * <p><b>Classic level stream.</b> Classic servers send {@code startWorldData}, any number of
 * gzipped {@code worldChunk} payloads (no dimensions yet), then {@code worldDataEnd} with
 * width/height/depth. The raw compressed chunk payloads and final dimensions are buffered here
 * until the proxy's {@code buildClassicLevelPackets} hook runs on {@code worldDataEnd}.
 *
 * <p><b>Limited-client view.</b> When a classic client joins an infinite alpha/beta server, the
 * proxy sends it a finite slice of the world centered on the player. {@link #getClassicViewRadius()}
 * sets the horizontal chunk radius and {@link #getClassicViewHeight()} the level height; the
 * default is a 7x7-chunk (112x112) area, 64 blocks tall. Players can change this with {@code \view}.
 */
public final class WorldSession {

	/** Player eye height above the feet used by the legacy stance/eye packet fields. */
	public static final double EYE_HEIGHT = 1.62D;
	/** Classic client viewport centre is this far above the player's feet (51 fixed-point units). */
	public static final double CLASSIC_PLAYER_CENTER_HEIGHT = 51.0D / 32.0D;

	/** Default finite-view radius (in chunks) used when a classic (limited) client views an infinite world. */
	public static final int DEFAULT_CLASSIC_VIEW_RADIUS = 3;
	/** Default finite-view height (in blocks) used when a classic (limited) client views an infinite world. */
	public static final int DEFAULT_CLASSIC_VIEW_HEIGHT = 64;
	public static final int MAX_CLASSIC_VIEW_RADIUS = 8;
	public static final int MIN_CLASSIC_VIEW_HEIGHT = 16;
	public static final int MAX_CLASSIC_VIEW_HEIGHT = 128;

	/**
	 * When the finite classic view re-centers around the player. {@code EDGE} (default) moves the
	 * window when the player reaches the edge band, {@code PAGE} uses fixed chunk-aligned pages
	 * (screen-by-screen), {@code CENTER} keeps the player centered (recenter every chunk change),
	 * and {@code OFF} only builds the initial window (manual {@code \recenter} still works).
	 */
	public enum ClassicRecenterMode {
		EDGE, PAGE, CENTER, OFF;

		public static ClassicRecenterMode parse(String value) {
			if (value == null) return EDGE;
			String v = value.trim().toLowerCase(java.util.Locale.ROOT);
			if (v.equals("edge") || v.equals("slide") || v.equals("band")) return EDGE;
			if (v.equals("page") || v.equals("pages") || v.equals("screen") || v.equals("screens")) return PAGE;
			if (v.equals("center") || v.equals("centre") || v.equals("auto")) return CENTER;
			if (v.equals("off") || v.equals("manual") || v.equals("none")) return OFF;
			return null;
		}
	}

	/** Mutable copy of the last known player state, always in server space (feet Y). */
	public static final class PlayerState {
		public boolean hasPosition;
		public boolean hasAngles;
		public boolean hasOnGround;
		public double x;
		public double feetY;
		public double z;
		public float yaw;
		public float pitch;
		public boolean onGround;

		public PlayerState copy() {
			PlayerState copy = new PlayerState();
			copy.hasPosition = hasPosition;
			copy.hasAngles = hasAngles;
			copy.hasOnGround = hasOnGround;
			copy.x = x;
			copy.feetY = feetY;
			copy.z = z;
			copy.yaw = yaw;
			copy.pitch = pitch;
			copy.onGround = onGround;
			return copy;
		}
	}

	/** Immutable snapshot of the buffered classic level stream (raw gzip payloads + dimensions). */
	public static final class ClassicLevel {
		private final List<byte[]> chunks;
		private final int width;
		private final int height;
		private final int depth;
		private final boolean complete;

		private ClassicLevel(List<byte[]> chunks, int width, int height, int depth, boolean complete) {
			this.chunks = Collections.unmodifiableList(chunks);
			this.width = width;
			this.height = height;
			this.depth = depth;
			this.complete = complete;
		}

		/** Raw gzip-compressed level payloads exactly as received in each classic worldChunk packet. */
		public List<byte[]> getChunks() {
			return chunks;
		}

		public byte[] getChunk(int index) {
			return chunks.get(index);
		}

		public int getChunkCount() {
			return chunks.size();
		}

		/** Classic level width in blocks, from the worldDataEnd packet. */
		public int getWidth() {
			return width;
		}

		/** Classic level height in blocks, from the worldDataEnd packet. */
		public int getHeight() {
			return height;
		}

		/** Classic level depth in blocks, from the worldDataEnd packet. */
		public int getDepth() {
			return depth;
		}

		/** True once the terminating worldDataEnd packet supplied the dimensions. */
		public boolean isComplete() {
			return complete;
		}
	}

	// ---- coordinate offsets (client = server + offset) ----
	private volatile double offsetX;
	private volatile double offsetY;
	private volatile double offsetZ;

	// ---- finite view window for limited (classic) clients ----
	private volatile int classicViewRadius = DEFAULT_CLASSIC_VIEW_RADIUS;
	private volatile int classicViewHeight = DEFAULT_CLASSIC_VIEW_HEIGHT;
	private volatile ClassicRecenterMode classicRecenterMode = ClassicRecenterMode.EDGE;

	// ---- optional server-space limits ----
	private volatile boolean limitsEnabled;
	private volatile double minX;
	private volatile double minY;
	private volatile double minZ;
	private volatile double maxX;
	private volatile double maxY;
	private volatile double maxZ;
	private volatile boolean clampPlayerToLimits = true;

	// ---- last known player state (server space, guarded by this) ----
	private final PlayerState playerState = new PlayerState();

	// ---- classic level stream buffer ----
	private final Object classicLock = new Object();
	private boolean classicActive;
	private boolean classicComplete;
	private int classicWidth;
	private int classicHeight;
	private int classicDepth;
	private int classicProgress;
	private final List<byte[]> classicChunks = new ArrayList<byte[]>();

	// ------------------------------------------------------------------ offsets

	public double getOffsetX() {
		return offsetX;
	}

	public double getOffsetY() {
		return offsetY;
	}

	public double getOffsetZ() {
		return offsetZ;
	}

	/** Sets the server-to-client offset: {@code clientCoord = serverCoord + offset}. */
	public void setOffset(double x, double y, double z) {
		this.offsetX = x;
		this.offsetY = y;
		this.offsetZ = z;
	}

	/** True when any offset component is non-zero. */
	public boolean hasOffset() {
		return offsetX != 0.0D || offsetY != 0.0D || offsetZ != 0.0D;
	}

	/** Offset of block coordinates in the X axis (offsets are rounded to whole blocks). */
	public int getBlockOffsetX() {
		return (int) Math.round(offsetX);
	}

	public int getBlockOffsetY() {
		return (int) Math.round(offsetY);
	}

	public int getBlockOffsetZ() {
		return (int) Math.round(offsetZ);
	}

	public double serverToClientX(double serverX) {
		return serverX + offsetX;
	}

	public double serverToClientY(double serverY) {
		return serverY + offsetY;
	}

	public double serverToClientZ(double serverZ) {
		return serverZ + offsetZ;
	}

	public double clientToServerX(double clientX) {
		return clientX - offsetX;
	}

	public double clientToServerY(double clientY) {
		return clientY - offsetY;
	}

	public double clientToServerZ(double clientZ) {
		return clientZ - offsetZ;
	}

	public int serverToClientBlockX(int serverBlockX) {
		return serverBlockX + getBlockOffsetX();
	}

	public int serverToClientBlockY(int serverBlockY) {
		return serverBlockY + getBlockOffsetY();
	}

	public int serverToClientBlockZ(int serverBlockZ) {
		return serverBlockZ + getBlockOffsetZ();
	}

	public int clientToServerBlockX(int clientBlockX) {
		return clientBlockX - getBlockOffsetX();
	}

	public int clientToServerBlockY(int clientBlockY) {
		return clientBlockY - getBlockOffsetY();
	}

	public int clientToServerBlockZ(int clientBlockZ) {
		return clientBlockZ - getBlockOffsetZ();
	}

	/** True when the X/Z offsets are exact multiples of 16, so chunk coordinates can be shifted as-is. */
	public boolean isChunkAligned() {
		return offsetX == Math.rint(offsetX) && offsetZ == Math.rint(offsetZ)
				&& ((long) offsetX & 15L) == 0L && ((long) offsetZ & 15L) == 0L;
	}

	/** Chunk-coordinate delta for the X axis (meaningful when {@link #isChunkAligned()}). */
	public int getChunkOffsetX() {
		return Math.floorDiv((int) Math.round(offsetX), 16);
	}

	/** Chunk-coordinate delta for the Z axis (meaningful when {@link #isChunkAligned()}). */
	public int getChunkOffsetZ() {
		return Math.floorDiv((int) Math.round(offsetZ), 16);
	}

	/** Client chunk containing the given server block X coordinate (works for any offset). */
	public int serverToClientChunkX(int serverBlockX) {
		return Math.floorDiv(serverBlockX + getBlockOffsetX(), 16);
	}

	public int serverToClientChunkZ(int serverBlockZ) {
		return Math.floorDiv(serverBlockZ + getBlockOffsetZ(), 16);
	}

	/** Server chunk containing the given client block X coordinate (works for any offset). */
	public int clientToServerChunkX(int clientBlockX) {
		return Math.floorDiv(clientBlockX - getBlockOffsetX(), 16);
	}

	public int clientToServerChunkZ(int clientBlockZ) {
		return Math.floorDiv(clientBlockZ - getBlockOffsetZ(), 16);
	}

	// ------------------------------------------------------------------ limited-client view size

	/**
	 * Horizontal chunk radius around the player for the finite classic level generated when a
	 * limited (classic) client views an infinite world. The resulting level is
	 * {@code (2*radius+1)*16} blocks wide and deep. Clamped to 0..{@link #MAX_CLASSIC_VIEW_RADIUS}.
	 */
	public int getClassicViewRadius() {
		return classicViewRadius;
	}

	public void setClassicViewRadius(int radius) {
		this.classicViewRadius = Math.max(0, Math.min(MAX_CLASSIC_VIEW_RADIUS, radius));
	}

	/** Width (and depth) in blocks of the finite classic view for the current radius. */
	public int getClassicViewWidth() {
		return (2 * classicViewRadius + 1) * 16;
	}

	/**
	 * Height in blocks of the finite classic level generated for a limited client. Rounded to a
	 * multiple of 16 and clamped to 16..{@link #MAX_CLASSIC_VIEW_HEIGHT}.
	 */
	public int getClassicViewHeight() {
		return classicViewHeight;
	}

	public void setClassicViewHeight(int height) {
		int clamped = Math.max(MIN_CLASSIC_VIEW_HEIGHT, Math.min(MAX_CLASSIC_VIEW_HEIGHT, height));
		this.classicViewHeight = (clamped / 16) * 16;
		if (this.classicViewHeight < MIN_CLASSIC_VIEW_HEIGHT) this.classicViewHeight = MIN_CLASSIC_VIEW_HEIGHT;
	}

	/** How the finite classic view recenters while the player moves. */
	public ClassicRecenterMode getClassicRecenterMode() {
		return classicRecenterMode;
	}

	public void setClassicRecenterMode(ClassicRecenterMode mode) {
		this.classicRecenterMode = mode == null ? ClassicRecenterMode.EDGE : mode;
	}

	public void resetClassicView() {
		this.classicViewRadius = DEFAULT_CLASSIC_VIEW_RADIUS;
		this.classicViewHeight = DEFAULT_CLASSIC_VIEW_HEIGHT;
		this.classicRecenterMode = ClassicRecenterMode.EDGE;
	}

	// ------------------------------------------------------------------ limits

	/**
	 * Enables a server-space limit box (inclusive bounds). The corners may be given in any order.
	 */
	public void setLimits(double x1, double y1, double z1, double x2, double y2, double z2) {
		this.minX = Math.min(x1, x2);
		this.minY = Math.min(y1, y2);
		this.minZ = Math.min(z1, z2);
		this.maxX = Math.max(x1, x2);
		this.maxY = Math.max(y1, y2);
		this.maxZ = Math.max(z1, z2);
		this.limitsEnabled = true;
	}

	/**
	 * Convenience limits for a classic finite level of {@code width x height x depth} blocks whose
	 * block coordinates are 0..width-1, 0..height-1, 0..depth-1. Players may stand on the top
	 * surface and hop one block above it, so Y is allowed up to {@code height + 1}.
	 */
	public void setClassicLimits(int width, int height, int depth) {
		setLimits(0, 0, 0, width, height + 1, depth);
	}

	public void clearLimits() {
		this.limitsEnabled = false;
	}

	public boolean hasLimits() {
		return limitsEnabled;
	}

	public double getMinX() {
		return minX;
	}

	public double getMinY() {
		return minY;
	}

	public double getMinZ() {
		return minZ;
	}

	public double getMaxX() {
		return maxX;
	}

	public double getMaxY() {
		return maxY;
	}

	public double getMaxZ() {
		return maxZ;
	}

	public double getCenterX() {
		return (minX + maxX) / 2.0D;
	}

	public double getCenterY() {
		return (minY + maxY) / 2.0D;
	}

	public double getCenterZ() {
		return (minZ + maxZ) / 2.0D;
	}

	public boolean isInsideLimits(double x, double y, double z) {
		return !limitsEnabled || (x >= minX && x <= maxX && y >= minY && y <= maxY && z >= minZ && z <= maxZ);
	}

	public double clampX(double x) {
		if (!limitsEnabled) return x;
		return Math.max(minX, Math.min(maxX, x));
	}

	public double clampY(double y) {
		if (!limitsEnabled) return y;
		return Math.max(minY, Math.min(maxY, y));
	}

	public double clampZ(double z) {
		if (!limitsEnabled) return z;
		return Math.max(minZ, Math.min(maxZ, z));
	}

	/** Whether serverbound player movement is clamped into the limit box (default true). */
	public boolean isClampPlayerToLimits() {
		return clampPlayerToLimits;
	}

	public void setClampPlayerToLimits(boolean clampPlayerToLimits) {
		this.clampPlayerToLimits = clampPlayerToLimits;
	}

	// ------------------------------------------------------------------ player state (server space)

	public synchronized PlayerState getPlayerState() {
		return playerState.copy();
	}

	public synchronized void setPlayerState(PlayerState state) {
		if (state == null) {
			clearPlayerState();
			return;
		}
		playerState.hasPosition = state.hasPosition;
		playerState.hasAngles = state.hasAngles;
		playerState.hasOnGround = state.hasOnGround;
		playerState.x = state.x;
		playerState.feetY = state.feetY;
		playerState.z = state.z;
		playerState.yaw = state.yaw;
		playerState.pitch = state.pitch;
		playerState.onGround = state.onGround;
	}

	/** Records a server-space position (Y is feet height). */
	public synchronized void recordPosition(double x, double feetY, double z) {
		playerState.x = x;
		playerState.feetY = feetY;
		playerState.z = z;
		playerState.hasPosition = true;
	}

	public synchronized void recordAngles(float yaw, float pitch) {
		playerState.yaw = yaw;
		playerState.pitch = pitch;
		playerState.hasAngles = true;
	}

	public synchronized void recordOnGround(boolean onGround) {
		playerState.onGround = onGround;
		playerState.hasOnGround = true;
	}

	public synchronized void clearPlayerState() {
		playerState.hasPosition = false;
		playerState.hasAngles = false;
		playerState.hasOnGround = false;
		playerState.x = 0.0D;
		playerState.feetY = 0.0D;
		playerState.z = 0.0D;
		playerState.yaw = 0.0F;
		playerState.pitch = 0.0F;
		playerState.onGround = false;
	}

	public synchronized boolean hasPlayerPosition() {
		return playerState.hasPosition;
	}

	public synchronized boolean hasPlayerAngles() {
		return playerState.hasAngles;
	}

	public synchronized double getLastX() {
		return playerState.x;
	}

	public synchronized double getLastFeetY() {
		return playerState.feetY;
	}

	public synchronized double getLastZ() {
		return playerState.z;
	}

	public synchronized float getLastYaw() {
		return playerState.yaw;
	}

	public synchronized float getLastPitch() {
		return playerState.pitch;
	}

	public synchronized boolean isLastOnGround() {
		return playerState.onGround;
	}

	// ------------------------------------------------------------------ classic level stream

	/** Starts buffering a new classic level stream (clears any previous chunks/dimensions). */
	public void beginClassicLevel() {
		synchronized (classicLock) {
			classicActive = true;
			classicComplete = false;
			classicWidth = 0;
			classicHeight = 0;
			classicDepth = 0;
			classicProgress = 0;
			classicChunks.clear();
		}
	}

	/**
	 * Buffers one classic worldChunk payload. The bytes are copied and kept compressed; no
	 * decompression or validation is performed here.
	 */
	public void appendClassicChunk(byte[] compressedData, int progress) {
		byte[] copy = compressedData == null ? new byte[0] : compressedData.clone();
		synchronized (classicLock) {
			if (!classicActive) beginClassicLevel();
			classicChunks.add(copy);
			classicProgress = progress;
			classicComplete = false;
		}
	}

	/**
	 * Finishes the classic level stream with the dimensions carried by worldDataEnd and returns a
	 * snapshot for the proxy's {@code buildClassicLevelPackets} hook.
	 */
	public ClassicLevel completeClassicLevel(int width, int height, int depth) {
		synchronized (classicLock) {
			if (!classicActive) classicActive = true;
			classicWidth = width;
			classicHeight = height;
			classicDepth = depth;
			classicComplete = true;
			return snapshotClassicLevel();
		}
	}

	public void clearClassicLevel() {
		synchronized (classicLock) {
			classicActive = false;
			classicComplete = false;
			classicWidth = 0;
			classicHeight = 0;
			classicDepth = 0;
			classicProgress = 0;
			classicChunks.clear();
		}
	}

	public boolean isClassicLevelActive() {
		synchronized (classicLock) {
			return classicActive;
		}
	}

	public boolean isClassicLevelComplete() {
		synchronized (classicLock) {
			return classicComplete;
		}
	}

	/** Last progress byte seen in a classic worldChunk packet. */
	public int getClassicProgress() {
		synchronized (classicLock) {
			return classicProgress;
		}
	}

	/** Snapshot of the buffered classic level, or {@code null} when no stream has been seen. */
	public ClassicLevel getClassicLevel() {
		synchronized (classicLock) {
			if (!classicActive && !classicComplete && classicChunks.isEmpty()) return null;
			return snapshotClassicLevel();
		}
	}

	private ClassicLevel snapshotClassicLevel() {
		List<byte[]> copy = new ArrayList<byte[]>(classicChunks.size());
		for (byte[] chunk : classicChunks) copy.add(chunk == null ? new byte[0] : chunk.clone());
		return new ClassicLevel(copy, classicWidth, classicHeight, classicDepth, classicComplete);
	}
}
