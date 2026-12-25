package io.github.SprainedSpark89.netmapp.version.java.beta.prerelease.b18_pre1;

import java.util.List;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;

public class PacketLogin extends Packet {

	public PacketLogin(List<Class<?>> inputs, List<String> descriptions) {
		super(inputs, descriptions);
		// TODO Auto-generated constructor stub
		this.args.add(Integer.TYPE);
		this.args.add(String.class);
		this.args.add(Long.TYPE);
		this.args.add(Integer.TYPE);
		this.args.add(Byte.TYPE);
		this.args.add(Byte.TYPE);
		this.args.add(Byte.TYPE);
		this.argsDesc.add("Protocol | PlayerID"); // left to server | right to client
		this.argsDesc.add("Username");
		this.argsDesc.add("Seed");
		this.argsDesc.add("Gamemode");
		this.argsDesc.add("Dimension");
		// Beta 1.8-pre1 has no difficulty field in the login packet; its last two bytes are
		// world height and max players (difficulty was added in b1.8-pre2/b1.8.1).
		this.argsDesc.add("World Height"); // no longer hard coded?
		this.argsDesc.add("Max Player Count");
		this.packetID = 1;
		this.packetType = PacketType.login;
	}

}
