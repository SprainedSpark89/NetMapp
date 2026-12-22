package io.github.SprainedSpark89.netmapp.version.java.release.snapshot.r12w22a;

import java.nio.ByteBuffer;
import java.util.List;

import io.github.SprainedSpark89.netmapp.NetMapp;
import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.PacketType;
import io.github.SprainedSpark89.netmapp.version.base.ParsedPacket;
import io.github.SprainedSpark89.netmapp.version.base.SpecialRead;
import io.github.SprainedSpark89.netmapp.version.base.PacketWriter;

public class PacketPlace extends Packet {

	public PacketPlace(List<Class<?>> inputs, List<String> descriptions) {
		super(inputs, descriptions);
		// TODO Auto-generated constructor stub
		this.args.add(Integer.TYPE);
		this.args.add(Byte.TYPE);
		this.args.add(Integer.TYPE);
		this.args.add(Byte.TYPE);
		this.args.add(Short.TYPE);
		this.args.add(Byte.TYPE);
		this.args.add(Short.TYPE);
		this.args.add(byte[].class);
		this.args.add(Byte.TYPE);
		this.args.add(Byte.TYPE);
		this.args.add(Byte.TYPE);
		this.argsDesc.add("X");
		this.argsDesc.add("Y");
		this.argsDesc.add("Z");
		this.argsDesc.add("Face Placed On");
		this.argsDesc.add("ItemID");
		this.argsDesc.add("Item Amount"); // only reads if id > -1
		this.argsDesc.add("Item Damage"); // only reads if id > -1
		this.argsDesc.add("NBT"); // only reads if id > -1
		this.argsDesc.add("Face X");
		this.argsDesc.add("Face Y");
		this.argsDesc.add("Face Z");
		this.packetID = 15;
		this.packetType = PacketType.playerUse;
		this.read = new SpecialRead(true, 5);
	}
	
	@Override
	public void read(ByteBuffer buf, ParsedPacket out, StringBuilder desc, Class<?> arg) {
		byte amount = 0;
		short damage = 0;
		byte[] nbt = null;
		if((short)out.values.get(4) >= 0) {
			amount = (byte)NetMapp.parseArgs(out.packet, buf, Byte.TYPE, (short) 0);
			damage = (short)NetMapp.parseArgs(out.packet, buf, Short.TYPE, (short) 0);
			
			int itemEnd = buf.position();
			
			buf.mark();
			if (buf.remaining() >= Short.BYTES) {
				nbt = (byte[])NetMapp.parseArgs(out.packet, buf, byte[].class, (short)0);
				
			} else {
				buf.reset();
				buf.position(itemEnd);
			}
		}
		
		byte fX = (byte)NetMapp.parseArgs(out.packet, buf, Byte.TYPE, (short) 0), fY = (byte)NetMapp.parseArgs(out.packet, buf, Byte.TYPE, (short) 0), fZ = (byte)NetMapp.parseArgs(out.packet, buf, Byte.TYPE, (short) 0);
		
		
		out.values.add(amount);
		desc.append("Byte: ").append(amount).append(", ");
		out.values.add(damage);
		desc.append("Short: ").append(damage).append(", ");
		out.values.add(nbt);
		if(nbt != null) {
			desc.append("ByteArray[").append(nbt.length).append("], ");
		} else {
			desc.append("ByteArray[").append("null").append("], ");
		}
		
		out.values.add(fX);
		desc.append("Byte: ").append(fX).append(", ");
		out.values.add(fY);
		desc.append("Byte: ").append(fY).append(", ");
		out.values.add(fZ);
		desc.append("Byte: ").append(fZ).append(", ");
	}

	@Override
	public boolean write(ByteBuffer out, List<Object> values, int index) {
		if (((Number) values.get(index - 1)).shortValue() >= 0) {
			PacketWriter.writeItemStackTail(out, ((Number) values.get(index)).byteValue(), (Number) values.get(index + 1), true, (byte[]) values.get(index + 2));
		}
		out.put(((Number) values.get(index + 3)).byteValue());
		out.put(((Number) values.get(index + 4)).byteValue());
		out.put(((Number) values.get(index + 5)).byteValue());
		return true;
	}
}
