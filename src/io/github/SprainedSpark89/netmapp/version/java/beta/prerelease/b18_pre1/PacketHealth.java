package io.github.SprainedSpark89.netmapp.version.java.beta.prerelease.b18_pre1;

import java.util.List;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;

public class PacketHealth extends Packet {

	public PacketHealth(List<Class<?>> inputs, List<String> descriptions) {
		super(inputs, descriptions);
		// TODO Auto-generated constructor stub
		this.args.add(Short.TYPE);
		this.args.add(Short.TYPE);
		this.args.add(Float.TYPE);
		this.argsDesc.add("Health");
		this.argsDesc.add("Hunger");
		this.argsDesc.add("Saturation");
		this.packetType = PacketType.playerHealth;
		this.packetID = 8;
	}

}
