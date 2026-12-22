package io.github.SprainedSpark89.netmapp.version.java.alpha.a105_01;

import java.util.ArrayList;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.alpha.AlphaVersion;
import io.github.SprainedSpark89.netmapp.version.java.alpha.a105.PacketLogin;
import io.github.SprainedSpark89.netmapp.version.java.alpha.a105.PacketKickDisconnect;
import io.github.SprainedSpark89.netmapp.version.java.alpha.a105.PacketMapChunk;

public class a1_0_5_01 extends AlphaVersion {
	public a1_0_5_01(Versions ver) {
		super(ver);
		// TODO Auto-generated constructor stub
		this.version = "a1.0.5_01";
		this.protocolNumber = 10;
		
		Packet p;
		
		p = new PacketLogin(new ArrayList<Class<?>>(), new ArrayList<String>());
		this.register(p.flow("BOTH"));
		
		p = new PacketPlayerMoveLook(new ArrayList<Class<?>>(), new ArrayList<String>());
		this.register(p.flow("BOTH"));
		
		p = new PacketMapChunk(new ArrayList<Class<?>>(), new ArrayList<String>());
		this.register(p.flow("CLIENTBOUND"));
		
		p = new PacketMultiBlockChange(new ArrayList<Class<?>>(), new ArrayList<String>());
		this.register(p.flow("CLIENTBOUND"));
		
		p = new PacketBlockChange(new ArrayList<Class<?>>(), new ArrayList<String>());
		this.register(p.flow("CLIENTBOUND"));
		
		p = new PacketDig(new ArrayList<Class<?>>(), new ArrayList<String>());
		this.register(p.flow("SERVERBOUND"));
		
		p = new PacketKickDisconnect(new ArrayList<Class<?>>(), new ArrayList<String>());
		this.register(p.flow("BOTH"));
	}
}
