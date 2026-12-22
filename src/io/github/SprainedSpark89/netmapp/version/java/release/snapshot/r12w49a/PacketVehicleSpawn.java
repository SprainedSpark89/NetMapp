package io.github.SprainedSpark89.netmapp.version.java.release.snapshot.r12w49a;

import java.nio.ByteBuffer;
import java.util.List;

import io.github.SprainedSpark89.netmapp.NetMapp;
import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.ParsedPacket;
import io.github.SprainedSpark89.netmapp.version.base.SpecialRead;
import io.github.SprainedSpark89.netmapp.version.base.PacketWriter;

public class PacketVehicleSpawn extends Packet {

	public PacketVehicleSpawn(List<Class<?>> inputs, List<String> descriptions) {
		super(inputs, descriptions);
		// TODO Auto-generated constructor stub
		this.args.add(Integer.TYPE);
		this.args.add(Byte.TYPE);
		this.args.add(Integer.TYPE);
		this.args.add(Integer.TYPE);
		this.args.add(Integer.TYPE);
		this.args.add(Byte.TYPE);
		this.args.add(Byte.TYPE);
		this.args.add(Integer.TYPE);
		this.args.add(Short.TYPE);
		this.args.add(Short.TYPE);
		this.args.add(Short.TYPE);
		
		this.argsDesc.add("EntityID");
		this.argsDesc.add("VehicleType");
		this.argsDesc.add("X");
		this.argsDesc.add("Y");
		this.argsDesc.add("Z");
		this.argsDesc.add("Pitch");
		this.argsDesc.add("Yaw");
		this.argsDesc.add("Data");
		this.argsDesc.add("X Vel"); // only read when data > 0
		this.argsDesc.add("Y Vel"); // only read when data > 0
		this.argsDesc.add("Z Vel"); // only read when data > 0
		this.packetID = 23;
		this.packetType = PacketType.addEntity;
		
		this.read = new SpecialRead(true, 8);
	}
	
	@Override
	public void read(ByteBuffer buf, ParsedPacket out, StringBuilder desc, Class<?> arg) {
		short velX = 0;
		short velY = 0;
		short velZ = 0;
		if((int)out.values.get(7) > 0) {
			velX = (short)NetMapp.parseArgs(out.packet, buf, Short.TYPE, (short) 0);
			velY = (short)NetMapp.parseArgs(out.packet, buf, Short.TYPE, (short) 0);
			velZ = (short)NetMapp.parseArgs(out.packet, buf, Short.TYPE, (short) 0);
		}
		
		out.values.add(velX);
		desc.append("Short: ").append(velX).append(", ");
		out.values.add(velY);
		desc.append("Short: ").append(velY).append(", ");
		out.values.add(velZ);
		desc.append("Short: ").append(velZ).append(", ");
	}

	@Override
	public boolean write(ByteBuffer out, List<Object> values, int index) {
		if (((Number) values.get(index - 1)).intValue() > 0) {
			PacketWriter.writeSimple(out, Short.TYPE, values.get(index));
			PacketWriter.writeSimple(out, Short.TYPE, values.get(index + 1));
			PacketWriter.writeSimple(out, Short.TYPE, values.get(index + 2));
		}
		return true;
	}
}
