package io.github.SprainedSpark89.netmapp.version.java.classic.c15;

import java.util.ArrayList;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.classic.ClassicVersion;

public class c0_0_15a extends ClassicVersion {

	public c0_0_15a(Versions ver) {
		super(ver);
		this.version = "c0.0.15a";
		this.defaultPort = 5565;
		this.protocolNumber = (int)Float.NaN; // no protocol number
		
		Packet p;
		
		p = new PacketLogin(new ArrayList<Class<?>>(), new ArrayList<String>());
		this.register(p.flow("BOTH"));
		
		p = new PacketBlank(new ArrayList<Class<?>>(), new ArrayList<String>()); // Packet 1, just unknown use for now
		this.register(p.flow("CLIENTBOUND"));

		p = new PacketLevelInit(new ArrayList<Class<?>>(), new ArrayList<String>());
		this.register(p.flow("CLIENTBOUND"));
		
		p = new PacketLevelData(new ArrayList<Class<?>>(), new ArrayList<String>());
		this.register(p.flow("CLIENTBOUND"));
		
		p = new PacketLevelEnd(new ArrayList<Class<?>>(), new ArrayList<String>());
		this.register(p.flow("CLIENTBOUND"));
		
		p = new PacketBlockUpdate(new ArrayList<Class<?>>(), new ArrayList<String>());
		this.register(p.flow("SERVERBOUND"));
		
		p = new PacketSetBlock(new ArrayList<Class<?>>(), new ArrayList<String>());
		this.register(p.flow("CLIENTBOUND"));

		p = new PacketPlayerAdd(new ArrayList<Class<?>>(), new ArrayList<String>());
		this.register(p.flow("CLIENTBOUND"));

		p = new PacketEntityMove(new ArrayList<Class<?>>(), new ArrayList<String>());
		this.register(p.flow("BOTH"));
		
		p = new PacketDisconnect(new ArrayList<Class<?>>(), new ArrayList<String>());
		this.register(p.flow("CLIENTBOUND"));
	}

}