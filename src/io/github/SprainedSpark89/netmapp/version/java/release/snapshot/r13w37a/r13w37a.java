package io.github.SprainedSpark89.netmapp.version.java.release.snapshot.r13w37a;

import java.util.ArrayList;

import io.github.SprainedSpark89.netmapp.version.base.Packet;
import io.github.SprainedSpark89.netmapp.version.base.Versions;
import io.github.SprainedSpark89.netmapp.version.java.alpha.a1010.PacketChat;
import io.github.SprainedSpark89.netmapp.version.java.alpha.a1010.PacketCollect;
import io.github.SprainedSpark89.netmapp.version.java.alpha.a1013.PacketEntityLook;
import io.github.SprainedSpark89.netmapp.version.java.alpha.a1015.PacketAnimate;
import io.github.SprainedSpark89.netmapp.version.java.alpha.a1015.PacketPlayerMoveLook;
import io.github.SprainedSpark89.netmapp.version.java.alpha.a1015.PacketPlayerPos;
import io.github.SprainedSpark89.netmapp.version.java.alpha.a105.PacketKickDisconnect;
import io.github.SprainedSpark89.netmapp.version.java.release.snapshot.r12w30a.PacketBlockChange;
import io.github.SprainedSpark89.netmapp.version.java.alpha.a105_01.PacketDig;
import io.github.SprainedSpark89.netmapp.version.java.alpha.a106.PacketEntity;
import io.github.SprainedSpark89.netmapp.version.java.alpha.a106.PacketEntityTP;
import io.github.SprainedSpark89.netmapp.version.java.alpha.a106.PacketRelEntityMove;
import io.github.SprainedSpark89.netmapp.version.java.alpha.a106.PacketRelEntityMoveLook;
import io.github.SprainedSpark89.netmapp.version.java.alpha.a107.PacketFlying;
import io.github.SprainedSpark89.netmapp.version.java.alpha.a107.PacketPlayerLook;
import io.github.SprainedSpark89.netmapp.version.java.alpha.a110.PacketSetSpawn;
import io.github.SprainedSpark89.netmapp.version.java.alpha.a122.PacketEntityVelocity;
import io.github.SprainedSpark89.netmapp.version.java.alpha.a123.PacketEntityClick;
import io.github.SprainedSpark89.netmapp.version.java.alpha.a123.PacketEntityTrigger;
import io.github.SprainedSpark89.netmapp.version.java.beta.b10.PacketCloseInv;
import io.github.SprainedSpark89.netmapp.version.java.beta.b10.PacketCurrentSlot;
import io.github.SprainedSpark89.netmapp.version.java.beta.b10.PacketInvData;
import io.github.SprainedSpark89.netmapp.version.java.beta.b10.PacketInvVerify;
import io.github.SprainedSpark89.netmapp.version.java.beta.b10.PacketSignData;
import io.github.SprainedSpark89.netmapp.version.java.beta.b12.PacketPaintingSpawn;
import io.github.SprainedSpark89.netmapp.version.java.beta.b13.PacketEntityDataSync;
import io.github.SprainedSpark89.netmapp.version.java.beta.b13.PacketSleep;
import io.github.SprainedSpark89.netmapp.version.java.beta.prerelease.b18_pre1.PacketNotification;
import io.github.SprainedSpark89.netmapp.version.java.beta.b15.PacketForceAddEntity;
import io.github.SprainedSpark89.netmapp.version.java.beta.prerelease.b18_pre1.PacketEffectAdd;
import io.github.SprainedSpark89.netmapp.version.java.beta.prerelease.b18_pre1.PacketEffectRemove;
import io.github.SprainedSpark89.netmapp.version.java.beta.prerelease.b18_pre1.PacketKeepAlive;
import io.github.SprainedSpark89.netmapp.version.java.beta.prerelease.b18_pre1.PacketPlayerListEntry;
import io.github.SprainedSpark89.netmapp.version.java.beta.prerelease.b18_pre2.PacketExecutionPointOrbAdd;
import io.github.SprainedSpark89.netmapp.version.java.beta.prerelease.b19_pre2.PacketInvContents;
import io.github.SprainedSpark89.netmapp.version.java.beta.prerelease.b19_pre2.PacketSlotContents;
import io.github.SprainedSpark89.netmapp.version.java.beta.prerelease.b19_pre4.PacketExecutionPoints;
import io.github.SprainedSpark89.netmapp.version.java.beta.prerelease.b19_pre4.PacketMenuClick;
import io.github.SprainedSpark89.netmapp.version.java.beta.prerelease.b19_pre5.PacketCreativeMenuSlot;
import io.github.SprainedSpark89.netmapp.version.java.release.snapshot.r12w42b.PacketBlockUpdate;
import io.github.SprainedSpark89.netmapp.version.java.release.r144.PacketMapData;
import io.github.SprainedSpark89.netmapp.version.java.release.r161.PacketServerListEntry;
import io.github.SprainedSpark89.netmapp.version.java.release.r162.PacketEntityData;
import io.github.SprainedSpark89.netmapp.version.java.release.r162.PacketSignGui;
import io.github.SprainedSpark89.netmapp.version.java.release.snapshot.ReleaseSnapshotVersion;
import io.github.SprainedSpark89.netmapp.version.java.release.snapshot.r11w49a.PacketModPluginDataTransfer;
import io.github.SprainedSpark89.netmapp.version.java.release.snapshot.r12w03a.PacketHeadAngles;
import io.github.SprainedSpark89.netmapp.version.java.release.snapshot.r12w08a.PacketMultiBlockChange;
import io.github.SprainedSpark89.netmapp.version.java.release.snapshot.r12w08a.PacketRespawn;
import io.github.SprainedSpark89.netmapp.version.java.release.snapshot.r12w16a.PacketCommandSuggestion;
import io.github.SprainedSpark89.netmapp.version.java.release.snapshot.r12w25a.PacketServerEncryption;
import io.github.SprainedSpark89.netmapp.version.java.release.snapshot.r12w18a.PacketHandshake;
import io.github.SprainedSpark89.netmapp.version.java.release.snapshot.r12w18a.PacketLogin;
import io.github.SprainedSpark89.netmapp.version.java.release.snapshot.r12w22a.PacketPlace;
import io.github.SprainedSpark89.netmapp.version.java.release.snapshot.r12w23a.PacketMiningProgress;
import io.github.SprainedSpark89.netmapp.version.java.release.snapshot.r12w23a.PacketSetSlot;
import io.github.SprainedSpark89.netmapp.version.java.release.snapshot.r12w24a.PacketExplosion;
import io.github.SprainedSpark89.netmapp.version.java.release.snapshot.r12w24a.PacketRespawnRequest;
import io.github.SprainedSpark89.netmapp.version.java.release.snapshot.r12w25a.PacketClientEncryption;
import io.github.SprainedSpark89.netmapp.version.java.release.snapshot.r12w27a.PacketAddEntity;
import io.github.SprainedSpark89.netmapp.version.java.release.snapshot.r12w50a.PacketChunks;
import io.github.SprainedSpark89.netmapp.version.java.release.snapshot.r12w27a.PacketMapChunk;
import io.github.SprainedSpark89.netmapp.version.java.release.snapshot.r12w27a.PacketRemoveEntity;
import io.github.SprainedSpark89.netmapp.version.java.release.snapshot.r12w27a.PacketTriggerBlockEvent;
import io.github.SprainedSpark89.netmapp.version.java.release.snapshot.r12w30a.PacketNamedEntitySpawn;
import io.github.SprainedSpark89.netmapp.version.java.release.snapshot.r12w30c.PacketTileEntityData;
import io.github.SprainedSpark89.netmapp.version.java.release.snapshot.r12w32a.PacketTime;
import io.github.SprainedSpark89.netmapp.version.java.release.snapshot.r12w40a.PacketInvClick;
import io.github.SprainedSpark89.netmapp.version.java.release.snapshot.r12w41a.PacketClientSettings;
import io.github.SprainedSpark89.netmapp.version.java.release.snapshot.r12w49a.PacketVehicleSpawn;
import io.github.SprainedSpark89.netmapp.version.java.release.snapshot.r13w04a.PacketScoreboardDisplay;
import io.github.SprainedSpark89.netmapp.version.java.release.snapshot.r13w04a.PacketScoreboardObjective;
import io.github.SprainedSpark89.netmapp.version.java.release.snapshot.r13w04a.PacketScoreboardScore;
import io.github.SprainedSpark89.netmapp.version.java.release.snapshot.r13w09a.PacketTeaming;
import io.github.SprainedSpark89.netmapp.version.java.release.snapshot.r13w09c.PacketParticles;
import io.github.SprainedSpark89.netmapp.version.java.release.snapshot.r13w16a.PacketEntityMount;
import io.github.SprainedSpark89.netmapp.version.java.release.snapshot.r13w16a.PacketHealth;
import io.github.SprainedSpark89.netmapp.version.java.release.snapshot.r13w16a.PacketPerms;
import io.github.SprainedSpark89.netmapp.version.java.release.snapshot.r13w16a.PacketPlayerActionChange;
import io.github.SprainedSpark89.netmapp.version.java.release.snapshot.r13w16b.PacketPlayerInput;
import io.github.SprainedSpark89.netmapp.version.java.release.snapshot.r13w21a.PacketOpenInv;
import io.github.SprainedSpark89.netmapp.version.java.release.snapshot.r13w36a.PacketSound;
import io.github.SprainedSpark89.netmapp.version.java.release.snapshot.r13w36a.PacketStat;

public class r13w37a extends ReleaseSnapshotVersion {

	public r13w37a(Versions ver) {
		super(ver);
		this.version = "13w37a";
		this.protocolNumber = 76;
		
		Packet p;
		
		p = new PacketKeepAlive(new ArrayList<Class<?>>(), new ArrayList<String>()); // 0
		p.packetID = 0;
		this.register(p.flow("BOTH"));
		
		p = new PacketLogin(new ArrayList<Class<?>>(), new ArrayList<String>()); // 1
		this.register(p.flow("BOTH"));
		
		p = new PacketHandshake(new ArrayList<Class<?>>(), new ArrayList<String>()); // 2
		this.register(p.flow("SERVERBOUND"));
		
		p = new PacketChat(new ArrayList<Class<?>>(), new ArrayList<String>()); // 3
		this.register(p.flow("BOTH"));
		
		p = new PacketTime(new ArrayList<Class<?>>(), new ArrayList<String>()); // 4
		this.register(p.flow("CLIENTBOUND"));
		
		p = new PacketSetSlot(new ArrayList<Class<?>>(), new ArrayList<String>()); // 5
		this.register(p.flow("CLIENTBOUND"));
		
		p = new PacketSetSpawn(new ArrayList<Class<?>>(), new ArrayList<String>()); // 6
		this.register(p.flow("CLIENTBOUND"));
		
		p = new PacketEntityClick(new ArrayList<Class<?>>(), new ArrayList<String>()); // 7
		this.register(p.flow("SERVERBOUND"));
		
		p = new PacketHealth(new ArrayList<Class<?>>(), new ArrayList<String>()); // 8
		this.register(p.flow("CLIENTBOUND"));
		
		p = new PacketRespawn(new ArrayList<Class<?>>(), new ArrayList<String>()); // 9
		this.register(p.flow("BOTH"));
		
		p = new PacketFlying(new ArrayList<Class<?>>(), new ArrayList<String>()); // 10
		this.register(p.flow("BOTH"));
		
		p = new PacketPlayerPos(new ArrayList<Class<?>>(), new ArrayList<String>()); // 11
		this.register(p.flow("BOTH"));
		
		p = new PacketPlayerLook(new ArrayList<Class<?>>(), new ArrayList<String>()); // 12
		this.register(p.flow("BOTH"));
		
		p = new PacketPlayerMoveLook(new ArrayList<Class<?>>(), new ArrayList<String>()); // 13
		this.register(p.flow("BOTH"));
		
		p = new PacketDig(new ArrayList<Class<?>>(), new ArrayList<String>()); // 14
		p.packetID = 14;
		this.register(p.flow("SERVERBOUND"));
		
		p = new PacketPlace(new ArrayList<Class<?>>(), new ArrayList<String>()); // 15
		this.register(p.flow("SERVERBOUND"));
		
		p = new PacketCurrentSlot(new ArrayList<Class<?>>(), new ArrayList<String>()); // 16
		this.register(p.flow("BOTH"));
		
		p = new PacketSleep(new ArrayList<Class<?>>(), new ArrayList<String>()); // 17
		this.register(p.flow("CLIENTBOUND"));
		
		p = new PacketAnimate(new ArrayList<Class<?>>(), new ArrayList<String>()); // 18
		this.register(p.flow("BOTH"));
		
		p = new PacketPlayerActionChange(new ArrayList<Class<?>>(), new ArrayList<String>()); // 19
		this.register(p.flow("SERVERBOUND"));
		
		p = new PacketNamedEntitySpawn(new ArrayList<Class<?>>(), new ArrayList<String>()); // 20
		this.register(p.flow("CLIENTBOUND"));
		
		
		p = new PacketCollect(new ArrayList<Class<?>>(), new ArrayList<String>()); // 22
		this.register(p.flow("CLIENTBOUND"));
		
		p = new PacketVehicleSpawn(new ArrayList<Class<?>>(), new ArrayList<String>()); // 23
		this.register(p.flow("CLIENTBOUND"));
		
		p = new PacketAddEntity(new ArrayList<Class<?>>(), new ArrayList<String>()); // 24
		this.register(p.flow("CLIENTBOUND"));
		
		p = new PacketPaintingSpawn(new ArrayList<Class<?>>(), new ArrayList<String>()); // 25
		this.register(p.flow("CLIENTBOUND"));
		
		p = new PacketExecutionPointOrbAdd(new ArrayList<Class<?>>(), new ArrayList<String>()); // 26
		this.register(p.flow("CLIENTBOUND"));
		
		p = new PacketPlayerInput(new ArrayList<Class<?>>(), new ArrayList<String>()); // 27
		this.register(p.flow("SERVERBOUND"));
		
		p = new PacketEntityVelocity(new ArrayList<Class<?>>(), new ArrayList<String>()); // 28
		this.register(p.flow("CLIENTBOUND"));
		
		p = new PacketRemoveEntity(new ArrayList<Class<?>>(), new ArrayList<String>()); // 29
		this.register(p.flow("CLIENTBOUND"));
		
		p = new PacketEntity(new ArrayList<Class<?>>(), new ArrayList<String>()); // 30
		p.packetID = 30;
		this.register(p.flow("CLIENTBOUND"));
		
		p = new PacketRelEntityMove(new ArrayList<Class<?>>(), new ArrayList<String>()); // 31
		p.packetID = 31;
		this.register(p.flow("CLIENTBOUND"));
		
		p = new PacketEntityLook(new ArrayList<Class<?>>(), new ArrayList<String>()); // 32
		p.packetID = 32;
		this.register(p.flow("CLIENTBOUND"));
		
		p = new PacketRelEntityMoveLook(new ArrayList<Class<?>>(), new ArrayList<String>()); // 33
		p.packetID = 33;
		this.register(p.flow("CLIENTBOUND"));
		
		p = new PacketEntityTP(new ArrayList<Class<?>>(), new ArrayList<String>()); // 34
		p.packetID = 34;
		this.register(p.flow("CLIENTBOUND"));
		
		p = new PacketHeadAngles(new ArrayList<Class<?>>(), new ArrayList<String>()); // 35
		this.register(p.flow("CLIENTBOUND"));
		
		
		p = new PacketEntityTrigger(new ArrayList<Class<?>>(), new ArrayList<String>()); // 38
		this.register(p.flow("CLIENTBOUND"));
		
		p = new PacketEntityMount(new ArrayList<Class<?>>(), new ArrayList<String>()); // 39
		this.register(p.flow("CLIENTBOUND"));
		
		p = new PacketEntityDataSync(new ArrayList<Class<?>>(), new ArrayList<String>()); // 40
		this.register(p.flow("CLIENTBOUND"));
		
		p = new PacketEffectAdd(new ArrayList<Class<?>>(), new ArrayList<String>()); // 41
		this.register(p.flow("CLIENTBOUND"));
		
		p = new PacketEffectRemove(new ArrayList<Class<?>>(), new ArrayList<String>()); // 42
		this.register(p.flow("CLIENTBOUND"));
		
		p = new PacketExecutionPoints(new ArrayList<Class<?>>(), new ArrayList<String>()); // 43
		this.register(p.flow("CLIENTBOUND"));
		
		p = new PacketEntityData(new ArrayList<Class<?>>(), new ArrayList<String>()); // 44
		this.register(p.flow("CLIENTBOUND"));
		
		
		p = new PacketMapChunk(new ArrayList<Class<?>>(), new ArrayList<String>()); // 51
		this.register(p.flow("CLIENTBOUND"));
		
		p = new PacketMultiBlockChange(new ArrayList<Class<?>>(), new ArrayList<String>()); // 52
		this.register(p.flow("CLIENTBOUND"));
		
		p = new PacketBlockChange(new ArrayList<Class<?>>(), new ArrayList<String>()); // 53
		this.register(p.flow("CLIENTBOUND"));
		
		p = new PacketTriggerBlockEvent(new ArrayList<Class<?>>(), new ArrayList<String>()); // 54
		this.register(p.flow("CLIENTBOUND"));
		
		p = new PacketMiningProgress(new ArrayList<Class<?>>(), new ArrayList<String>()); // 55
		this.register(p.flow("CLIENTBOUND"));
		
		p = new PacketChunks(new ArrayList<Class<?>>(), new ArrayList<String>()); // 56
		this.register(p.flow("CLIENTBOUND"));
		
		
		p = new PacketExplosion(new ArrayList<Class<?>>(), new ArrayList<String>()); // 60
		this.register(p.flow("CLIENTBOUND"));
		
		p = new PacketBlockUpdate(new ArrayList<Class<?>>(), new ArrayList<String>()); // 61
		this.register(p.flow("CLIENTBOUND"));
		
		p = new PacketSound(new ArrayList<Class<?>>(), new ArrayList<String>()); // 62
		p.packetID = 62;
		this.register(p.flow("CLIENTBOUND"));
		
		p = new PacketParticles(new ArrayList<Class<?>>(), new ArrayList<String>()); // 63
		this.register(p.flow("CLIENTBOUND"));
		
		
		p = new PacketNotification(new ArrayList<Class<?>>(), new ArrayList<String>()); // 70
		this.register(p.flow("CLIENTBOUND"));
		
		p = new PacketForceAddEntity(new ArrayList<Class<?>>(), new ArrayList<String>()); // 71
		this.register(p.flow("CLIENTBOUND"));
		
		
		p = new PacketOpenInv(new ArrayList<Class<?>>(), new ArrayList<String>()); // 100
		this.register(p.flow("CLIENTBOUND"));
		
		p = new PacketCloseInv(new ArrayList<Class<?>>(), new ArrayList<String>()); // 101
		this.register(p.flow("BOTH"));
		
		p = new PacketInvClick(new ArrayList<Class<?>>(), new ArrayList<String>()); // 102
		this.register(p.flow("SERVERBOUND"));
		
		p = new PacketSlotContents(new ArrayList<Class<?>>(), new ArrayList<String>()); // 103
		this.register(p.flow("CLIENTBOUND"));
		
		p = new PacketInvContents(new ArrayList<Class<?>>(), new ArrayList<String>()); // 104
		this.register(p.flow("CLIENTBOUND"));
		
		p = new PacketInvData(new ArrayList<Class<?>>(), new ArrayList<String>()); // 105
		this.register(p.flow("CLIENTBOUND"));
		
		p = new PacketInvVerify(new ArrayList<Class<?>>(), new ArrayList<String>()); // 106
		this.register(p.flow("BOTH"));
		
		p = new PacketCreativeMenuSlot(new ArrayList<Class<?>>(), new ArrayList<String>()); // 107
		this.register(p.flow("BOTH"));
		
		p = new PacketMenuClick(new ArrayList<Class<?>>(), new ArrayList<String>()); // 108
		this.register(p.flow("SERVERBOUND"));
		
		
		p = new PacketSignData(new ArrayList<Class<?>>(), new ArrayList<String>()); // 130
		this.register(p.flow("BOTH"));
		
		p = new PacketMapData(new ArrayList<Class<?>>(), new ArrayList<String>()); // 131
		this.register(p.flow("CLIENTBOUND"));
		
		p = new PacketTileEntityData(new ArrayList<Class<?>>(), new ArrayList<String>()); // 132
		this.register(p.flow("CLIENTBOUND"));
		
		p = new PacketSignGui(new ArrayList<Class<?>>(), new ArrayList<String>()); // 133
		this.register(p.flow("CLIENTBOUND"));
		
		
		p = new PacketStat(new ArrayList<Class<?>>(), new ArrayList<String>()); // 200
		this.register(p.flow("CLIENTBOUND"));
		
		p = new PacketPlayerListEntry(new ArrayList<Class<?>>(), new ArrayList<String>()); // 201
		this.register(p.flow("CLIENTBOUND"));
		
		p = new PacketPerms(new ArrayList<Class<?>>(), new ArrayList<String>()); // 202
		this.register(p.flow("BOTH"));
		
		p = new PacketCommandSuggestion(new ArrayList<Class<?>>(), new ArrayList<String>()); // 203
		this.register(p.flow("BOTH"));
		
		p = new PacketClientSettings(new ArrayList<Class<?>>(), new ArrayList<String>()); // 204
		this.register(p.flow("SERVERBOUND"));
		
		p = new PacketRespawnRequest(new ArrayList<Class<?>>(), new ArrayList<String>()); // 205
		this.register(p.flow("SERVERBOUND"));
		
		p = new PacketScoreboardObjective(new ArrayList<Class<?>>(), new ArrayList<String>()); // 206
		this.register(p.flow("CLIENTBOUND"));
		
		p = new PacketScoreboardScore(new ArrayList<Class<?>>(), new ArrayList<String>()); // 207
		this.register(p.flow("CLIENTBOUND"));
		
		p = new PacketScoreboardDisplay(new ArrayList<Class<?>>(), new ArrayList<String>()); // 208
		this.register(p.flow("CLIENTBOUND"));
		
		p = new PacketTeaming(new ArrayList<Class<?>>(), new ArrayList<String>()); // 209
		this.register(p.flow("CLIENTBOUND"));
		
		
		p = new PacketModPluginDataTransfer(new ArrayList<Class<?>>(), new ArrayList<String>()); // 250
		this.register(p.flow("BOTH"));
		
		
		p = new PacketClientEncryption(new ArrayList<Class<?>>(), new ArrayList<String>()); // 252
		this.register(p.flow("BOTH"));
		
		p = new PacketServerEncryption(new ArrayList<Class<?>>(), new ArrayList<String>()); // 253
		this.register(p.flow("CLIENTBOUND"));
		
		p = new PacketServerListEntry(new ArrayList<Class<?>>(), new ArrayList<String>()); // 254
		this.register(p.flow("SERVERBOUND"));
		
		p = new PacketKickDisconnect(new ArrayList<Class<?>>(), new ArrayList<String>()); // 255
		this.register(p.flow("BOTH"));
	}

}
