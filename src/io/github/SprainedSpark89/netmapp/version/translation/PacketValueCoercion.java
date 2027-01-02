package io.github.SprainedSpark89.netmapp.version.translation;

import io.github.SprainedSpark89.netmapp.version.base.DefinedPacket;
import io.github.SprainedSpark89.netmapp.version.base.ItemStackData;
import io.github.SprainedSpark89.netmapp.version.base.Nbt;

/** Shared defaulting and conversion rules for values written to packet fields. */
final class PacketValueCoercion {

	private PacketValueCoercion() {
	}

	static Object defaultValue(Class<?> type) {
		if (type == Byte.TYPE) return Byte.valueOf((byte) 0);
		if (type == Short.TYPE) return Short.valueOf((short) 0);
		if (type == Integer.TYPE || type == DefinedPacket.VarInt.class) return Integer.valueOf(0);
		if (type == Long.TYPE || type == DefinedPacket.VarLong.class) return Long.valueOf(0L);
		if (type == Float.TYPE) return Float.valueOf(0.0f);
		if (type == Double.TYPE) return Double.valueOf(0.0);
		if (type == Boolean.TYPE) return Boolean.FALSE;
		if (type == Character.TYPE) return Character.valueOf((char) 0);
		if (type == String.class) return "";
		// Missing byte[] fields default to null so optional NBT tails use the no-tag marker.
		if (type == byte[].class) return null;
		if (type == DefinedPacket.Bytes.class) return new byte[0];
		if (type == DefinedPacket.LpVec3.class) return new byte[] { 0 };
		if (type == short[].class) return new short[0];
		if (type == int[].class) return new int[0];
		if (type == long[].class) return new long[0];
		if (type == ItemStackData.class || type == DefinedPacket.ItemStack.class) return ItemStackData.EMPTY;
		return null;
	}

	/** Coerces a source value to the wrapper/type the target packet writer expects. */
	static Object coerce(Object raw, Class<?> type) {
		if (raw == null) {
			// Preserve null for optional NBT fields; writers encode it as the no-tag marker.
			if (type == byte[].class || type == DefinedPacket.Bytes.class
					|| type == Nbt.class || type == DefinedPacket.NBT.class) return null;
			return defaultValue(type);
		}
		if (type == Byte.TYPE) return Byte.valueOf(raw instanceof Number ? ((Number) raw).byteValue() : raw instanceof Boolean ? (byte) (((Boolean) raw).booleanValue() ? 1 : 0) : 0);
		if (type == Short.TYPE) return Short.valueOf(raw instanceof Number ? ((Number) raw).shortValue() : raw instanceof Boolean ? (short) (((Boolean) raw).booleanValue() ? 1 : 0) : 0);
		if (type == Integer.TYPE) return Integer.valueOf(raw instanceof Number ? ((Number) raw).intValue() : raw instanceof Boolean ? (((Boolean) raw).booleanValue() ? 1 : 0) : 0);
		if (type == Long.TYPE) return Long.valueOf(raw instanceof Number ? ((Number) raw).longValue() : raw instanceof Boolean ? (((Boolean) raw).booleanValue() ? 1L : 0L) : 0L);
		if (type == Float.TYPE) return Float.valueOf(raw instanceof Number ? ((Number) raw).floatValue() : 0f);
		if (type == Double.TYPE) return Double.valueOf(raw instanceof Number ? ((Number) raw).doubleValue() : 0.0);
		if (type == Boolean.TYPE) {
			if (raw instanceof Boolean) return raw;
			if (raw instanceof Number) return Boolean.valueOf(((Number) raw).byteValue() != 0);
			return Boolean.FALSE;
		}
		if (type == Character.TYPE) {
			if (raw instanceof Character) return raw;
			if (raw instanceof Number) return Character.valueOf((char) ((Number) raw).intValue());
			return Character.valueOf((char) 0);
		}
		if (type == DefinedPacket.VarInt.class) return Integer.valueOf(raw instanceof Number ? ((Number) raw).intValue() : 0);
		if (type == DefinedPacket.VarLong.class) return Long.valueOf(raw instanceof Number ? ((Number) raw).longValue() : 0L);
		if (type == String.class) return raw instanceof String ? raw : String.valueOf(raw);
		if (type == byte[].class) return raw instanceof byte[] ? raw : new byte[0];
		if (type == short[].class) return raw instanceof short[] ? raw : new short[0];
		if (type == int[].class) return raw instanceof int[] ? raw : new int[0];
		if (type == long[].class) return raw instanceof long[] ? raw : new long[0];
		if (type == Nbt.class || type == DefinedPacket.NBT.class) return raw instanceof Nbt ? raw : null;
		if (type == ItemStackData.class || type == DefinedPacket.ItemStack.class) {
			return raw instanceof ItemStackData ? raw : ItemStackData.EMPTY;
		}
		if (type == DefinedPacket.Bytes.class) return raw instanceof byte[] ? raw : new byte[0];
		if (type == DefinedPacket.LpVec3.class) {
			if (raw instanceof byte[] && ((byte[]) raw).length > 0) return raw;
			if (raw instanceof byte[] || raw instanceof Number) return raw;
			return new byte[] { 0 };
		}
		return raw;
	}

	static byte[] toBytes(Object raw, int expectedLength) {
		if (expectedLength < 0) expectedLength = 0;
		byte[] source = raw instanceof byte[] ? (byte[]) raw : new byte[0];
		if (source.length == expectedLength) return source;
		byte[] result = new byte[expectedLength];
		System.arraycopy(source, 0, result, 0, Math.min(source.length, expectedLength));
		return result;
	}
}