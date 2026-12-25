package io.github.SprainedSpark89.netmapp.version.base;

/**
 * Entity state tracked separately from chunks (spawn / move / despawn packets carry this data).
 */
public class Entity {
	/** Entity type id (namespaced in modern versions, name/numeric in older ones). */
	public String type;
	/** Version-specific numeric entity type id / remap key (sent as a short in older versions). */
	public long internalId;
	public float w, h, d; // width, height, depth
	public double x, y, z, vX, vY, vZ; // position and velocity
	public float health;
	public IDable[] equipment;
	public boolean hasName;
	public String displayName;
	public Nbt nbt;
}
