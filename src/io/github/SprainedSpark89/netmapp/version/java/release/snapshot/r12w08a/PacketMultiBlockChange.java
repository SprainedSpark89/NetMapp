package io.github.SprainedSpark89.netmapp.version.java.release.snapshot.r12w08a;

import java.util.List;

import io.github.SprainedSpark89.netmapp.version.base.DefinedPacket;
import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;

/**
 * Multi-block change (1.2.5/12w08a through 1.6.x): chunk coords, count, then a raw packed
 * updates blob whose length is the preceding int field.
 */
public class PacketMultiBlockChange extends Packet {

	public PacketMultiBlockChange(List<Class<?>> inputs, List<String> descriptions) {
		super(inputs, descriptions);
		this.args.add(Integer.TYPE);
		this.args.add(Integer.TYPE);
		this.args.add(Short.TYPE);
		this.args.add(Integer.TYPE);
		this.args.add(DefinedPacket.Bytes.class);
		this.argsDesc.add("chunkX");
		this.argsDesc.add("chunkZ");
		this.argsDesc.add("blockChangeCount");
		this.argsDesc.add("updatesLength");
		this.argsDesc.add("updates");

		this.packetID = 52;
		this.packetType = PacketType.blocksUpdate;
	}
}
