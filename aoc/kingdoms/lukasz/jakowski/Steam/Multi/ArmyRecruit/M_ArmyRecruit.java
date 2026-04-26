/*     */ package aoc.kingdoms.lukasz.jakowski.Steam.Multi.ArmyRecruit;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_Helper;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_MessageType;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_ReadPacket;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.SteamMultiManager;
/*     */ import aoc.kingdoms.lukasz.map.army.ArmyRecruit;
/*     */ import java.nio.ByteBuffer;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Collections;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ public class M_ArmyRecruit
/*     */ {
/*     */   public static void requestCommand(ArmyRecruit armyRecruit) {
/*     */     try {
/*  20 */       ByteBuffer buffer = ByteBuffer.allocateDirect(M_ReadPacket.BUFFER_SIZE);
/*     */       
/*  22 */       buffer.putInt(M_MessageType.RECRUIT_ARMY_REQUEST.ordinal());
/*     */       
/*  24 */       buffer.putInt(armyRecruit.provinceID);
/*  25 */       buffer.putInt(armyRecruit.unitID);
/*  26 */       buffer.putInt(armyRecruit.armyID);
/*     */       
/*  28 */       M_Helper.writeStringToBuffer(buffer, armyRecruit.toArmyKey);
/*     */       
/*  30 */       buffer.flip();
/*     */       
/*  32 */       SteamMultiManager.sendDataToHost_Command(buffer);
/*  33 */     } catch (Exception ex) {
/*  34 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void readRequestHost(ByteBuffer buffer) {
/*     */     try {
/*  40 */       int provinceID = buffer.getInt();
/*  41 */       int unitID = buffer.getInt();
/*  42 */       int armyID = buffer.getInt();
/*     */       
/*  44 */       String toArmyKey = M_Helper.readStringFromBuffer(buffer);
/*     */       
/*  46 */       Game.getCiv(Game.getProvince(provinceID).getCivID()).recruitArmy(new ArmyRecruit(provinceID, unitID, armyID, toArmyKey), false);
/*  47 */     } catch (Exception ex) {
/*  48 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*  54 */   public static List<ArmyRecruit> armyRecruitList = Collections.synchronizedList(new ArrayList<>());
/*     */   
/*     */   public static void serializeCommands_All() {
/*     */     try {
/*  58 */       if (!armyRecruitList.isEmpty()) {
/*  59 */         ByteBuffer buffer = ByteBuffer.allocateDirect(M_ReadPacket.BUFFER_SIZE_LARGE);
/*     */ 
/*     */         
/*  62 */         buffer.putInt(M_MessageType.RECRUIT_ARMY_COMMANDS.ordinal());
/*     */         
/*  64 */         int armyCount = 0;
/*     */         
/*  66 */         for (int i = 0, iSize = armyRecruitList.size(); i < iSize; i++) {
/*     */           
/*  68 */           ByteBuffer armyBuffer = serializeArmyRecruit(armyRecruitList.get(0));
/*     */           
/*  70 */           if (armyBuffer != null) {
/*     */ 
/*     */ 
/*     */ 
/*     */             
/*  75 */             if (buffer.position() + armyBuffer.limit() >= buffer.capacity()) {
/*     */               
/*  77 */               buffer.flip();
/*  78 */               SteamMultiManager.sendDataToPlayers_Large(buffer);
/*     */ 
/*     */               
/*  81 */               armyCount = 0;
/*  82 */               buffer.clear();
/*  83 */               buffer.putInt(M_MessageType.RECRUIT_ARMY_COMMANDS.ordinal());
/*     */             } 
/*     */             
/*  86 */             buffer.put(armyBuffer);
/*  87 */             armyCount++;
/*     */             
/*  89 */             armyRecruitList.remove(0);
/*     */           } 
/*     */         } 
/*     */         
/*  93 */         if (armyCount > 0 && buffer.position() > 0) {
/*  94 */           buffer.flip();
/*  95 */           SteamMultiManager.sendDataToPlayers_Large(buffer);
/*     */         } 
/*     */       } 
/*  98 */     } catch (Exception ex) {
/*  99 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public static ByteBuffer serializeArmyRecruit(ArmyRecruit armyRecruit) {
/*     */     try {
/* 106 */       ByteBuffer buffer = ByteBuffer.allocateDirect(M_ReadPacket.BUFFER_SIZE_MEDIUM);
/*     */       
/* 108 */       buffer.putInt(armyRecruit.provinceID);
/* 109 */       buffer.putInt(armyRecruit.unitID);
/* 110 */       buffer.putInt(armyRecruit.armyID);
/*     */       
/* 112 */       M_Helper.writeStringToBuffer(buffer, armyRecruit.toArmyKey);
/* 113 */       M_Helper.writeStringToBuffer(buffer, armyRecruit.armyKey);
/*     */       
/* 115 */       buffer.limit(buffer.position());
/* 116 */       buffer.position(0);
/*     */       
/* 118 */       return buffer;
/* 119 */     } catch (Exception ex) {
/* 120 */       CFG.exceptionStack(ex);
/* 121 */       return null;
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void readCommands(ByteBuffer buffer) {
/*     */     try {
/* 127 */       while (buffer.hasRemaining()) {
/* 128 */         int provinceID = buffer.getInt();
/* 129 */         int unitID = buffer.getInt();
/* 130 */         int armyID = buffer.getInt();
/*     */         
/* 132 */         String toArmyKey = M_Helper.readStringFromBuffer(buffer);
/* 133 */         String armyKey = M_Helper.readStringFromBuffer(buffer);
/*     */         
/* 135 */         ArmyRecruit armyRecruit = new ArmyRecruit(provinceID, unitID, armyID, toArmyKey);
/* 136 */         armyRecruit.armyKey = armyKey;
/*     */         
/* 138 */         Game.getCiv(Game.getProvince(provinceID).getCivID()).recruitArmy(armyRecruit, true);
/*     */       } 
/* 140 */     } catch (Exception ex) {
/* 141 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\Steam\Multi\ArmyRecruit\M_ArmyRecruit.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */