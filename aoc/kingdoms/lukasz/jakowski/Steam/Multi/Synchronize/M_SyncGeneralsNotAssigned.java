/*     */ package aoc.kingdoms.lukasz.jakowski.Steam.Multi.Synchronize;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_Helper;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_MessageType;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_ReadPacket;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.SteamMultiManager;
/*     */ import aoc.kingdoms.lukasz.map.army.ArmyGeneral;
/*     */ import java.nio.ByteBuffer;
/*     */ 
/*     */ 
/*     */ public class M_SyncGeneralsNotAssigned
/*     */ {
/*     */   public static void serializeData() {
/*  16 */     ByteBuffer buffer = ByteBuffer.allocateDirect(M_ReadPacket.BUFFER_SIZE_LARGE);
/*     */     
/*  18 */     buffer.putInt(M_MessageType.SYNC_GENERALS_NOT_ASSIGNED.ordinal());
/*     */     
/*  20 */     int count = 0;
/*     */     
/*  22 */     for (int i = 0; i < Game.getCivsSize(); i++) {
/*  23 */       for (int j = 0; j < (Game.getCiv(i)).iGeneralsSize; j++) {
/*     */         
/*  25 */         ByteBuffer armyBuffer = serializeGeneral(i, Game.getCiv(i).getGeneralNotAssigned(j));
/*     */         
/*  27 */         if (armyBuffer != null) {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*  34 */           if (buffer.position() + armyBuffer.limit() >= buffer.capacity()) {
/*     */             
/*  36 */             buffer.flip();
/*  37 */             SteamMultiManager.sendDataToPlayers_Large(buffer);
/*     */ 
/*     */             
/*  40 */             count = 0;
/*  41 */             buffer.clear();
/*  42 */             buffer.putInt(M_MessageType.SYNC_GENERALS_NOT_ASSIGNED.ordinal());
/*     */           } 
/*     */           
/*  45 */           buffer.put(armyBuffer);
/*  46 */           count++;
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/*  51 */     if (count > 0 && buffer.position() > 0) {
/*  52 */       buffer.flip();
/*  53 */       SteamMultiManager.sendDataToPlayers_Large(buffer);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static ByteBuffer serializeGeneral(int civID, ArmyGeneral armyGeneral) {
/*     */     try {
/*  59 */       ByteBuffer buffer = ByteBuffer.allocateDirect(M_ReadPacket.BUFFER_SIZE_MEDIUM);
/*     */       
/*  61 */       buffer.putInt(civID);
/*     */       
/*  63 */       M_Helper.writeStringToBuffer(buffer, armyGeneral.key);
/*  64 */       buffer.putInt(armyGeneral.c);
/*  65 */       M_Helper.writeStringToBuffer(buffer, armyGeneral.n);
/*  66 */       buffer.putInt(armyGeneral.y);
/*  67 */       buffer.putInt(armyGeneral.m);
/*  68 */       buffer.putInt(armyGeneral.d);
/*  69 */       buffer.putInt(armyGeneral.g);
/*  70 */       M_Helper.writeStringToBuffer(buffer, armyGeneral.sI);
/*  71 */       buffer.putInt(armyGeneral.at);
/*  72 */       buffer.putInt(armyGeneral.df);
/*  73 */       buffer.putInt(armyGeneral.e);
/*     */       
/*  75 */       buffer.limit(buffer.position());
/*  76 */       buffer.position(0);
/*     */       
/*  78 */       return buffer;
/*  79 */     } catch (Exception ex) {
/*  80 */       CFG.exceptionStack(ex);
/*  81 */       return null;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void readData(ByteBuffer buffer) {
/*  89 */     while (buffer.hasRemaining()) {
/*  90 */       int civID = buffer.getInt();
/*     */       
/*  92 */       String generalKey = M_Helper.readStringFromBuffer(buffer);
/*  93 */       int c = buffer.getInt();
/*  94 */       String name = M_Helper.readStringFromBuffer(buffer);
/*  95 */       int yearOfBirth = buffer.getInt();
/*  96 */       int monthOfBirth = buffer.getInt();
/*  97 */       int dayOfBirth = buffer.getInt();
/*  98 */       int generalImage = buffer.getInt();
/*  99 */       String generalImageString = M_Helper.readStringFromBuffer(buffer);
/* 100 */       int attack = buffer.getInt();
/* 101 */       int defense = buffer.getInt();
/* 102 */       int experience = buffer.getInt();
/*     */       
/* 104 */       ArmyGeneral general = new ArmyGeneral();
/* 105 */       general.key = generalKey;
/* 106 */       general.c = c;
/* 107 */       general.n = name;
/* 108 */       general.y = yearOfBirth;
/* 109 */       general.m = monthOfBirth;
/* 110 */       general.d = dayOfBirth;
/* 111 */       general.g = generalImage;
/* 112 */       general.sI = generalImageString;
/* 113 */       general.at = attack;
/* 114 */       general.df = defense;
/* 115 */       general.e = experience;
/*     */       
/* 117 */       Game.getCiv(civID).addGeneral(general);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\Steam\Multi\Synchronize\M_SyncGeneralsNotAssigned.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */