package io.github.SprainedSpark89.netmapp.version.java.release.snapshot.r11w49a;

import java.util.List;

import io.github.SprainedSpark89.netmapp.version.base.DefinedPacket;
import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;

public class PacketModPluginDataTransfer extends Packet { // legacy plugin message (250): channel, short data length, raw data bytes

	public PacketModPluginDataTransfer(List<Class<?>> inputs, List<String> descriptions) {
		super(inputs, descriptions);
		// TODO Auto-generated constructor stub
		this.args.add(String.class);
		this.args.add(Short.TYPE);
		// Raw data bytes follow the explicit short length (no second length prefix like byte[]).
		this.args.add(DefinedPacket.Bytes.class);
		
		this.argsDesc.add("Text");
		this.argsDesc.add("Data Length");
		this.argsDesc.add("Data");
		
		this.packetID = 250;
		this.packetType = PacketType.customPayload;
	}

}
