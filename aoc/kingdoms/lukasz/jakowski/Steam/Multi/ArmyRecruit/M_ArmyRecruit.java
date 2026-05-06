/*     */ package aoc.kingdoms.lukasz.jakowski.Steam.Multi.ArmyRecruit;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_Helper;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_MessageType;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_ReadPacket;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.SteamMultiManager;
/*     */ import aoc.kingdoms.lukasz.map.army.ArmyManager;
/*     */ import aoc.kingdoms.lukasz.map.army.ArmyRecruit;
/*     */ import java.nio.ByteBuffer;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Collections;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ public class M_ArmyRecruit
/*     */ {
/*     */   private static boolean isValidRecruitRequest(int provinceID, int unitID, int armyID) {
/*  18 */     if (provinceID < 0 || provinceID >= Game.iProvincesSize) {
/*  19 */       return false;
/*     */     }
/*  21 */     if (Game.getProvince(provinceID).getCivID() < 0) {
/*  22 */       return false;
/*     */     }
/*  24 */     if (unitID < 0 || unitID >= ArmyManager.lArmy.size()) {
/*  25 */       return false;
/*     */     }
/*  27 */     ArrayList unitArmies = (ArrayList)ArmyManager.lArmy.get(unitID);
/*  28 */     return (armyID >= 0 && armyID < unitArmies.size());
/*     */   }
/*     */   
/*     */   public static void requestCommand(ArmyRecruit armyRecruit) {
/*     */     try {
/*  33 */       ByteBuffer buffer = ByteBuffer.allocateDirect(M_ReadPacket.BUFFER_SIZE);
/*     */       
/*  35 */       buffer.putInt(M_MessageType.RECRUIT_ARMY_REQUEST.ordinal());
/*     */       
/*  37 */       buffer.putInt(armyRecruit.provinceID);
/*  38 */       buffer.putInt(armyRecruit.unitID);
/*  39 */       buffer.putInt(armyRecruit.armyID);
/*     */       
/*  41 */       M_Helper.writeStringToBuffer(buffer, armyRecruit.toArmyKey);
/*     */       
/*  43 */       buffer.flip();
/*     */       
/*  45 */       SteamMultiManager.sendDataToHost_Command(buffer);
/*  46 */     } catch (Exception ex) {
/*  47 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void readRequestHost(ByteBuffer buffer) {
/*     */     try {
/*  53 */       int provinceID = buffer.getInt();
/*  54 */       int unitID = buffer.getInt();
/*  55 */       int armyID = buffer.getInt();
/*     */       
/*  57 */       String toArmyKey = M_Helper.readStringFromBuffer(buffer);
/*     */       
/*  59 */       if (!isValidRecruitRequest(provinceID, unitID, armyID)) {
/*     */         return;
/*     */       }
/*  62 */       Game.getCiv(Game.getProvince(provinceID).getCivID()).recruitArmy(new ArmyRecruit(provinceID, unitID, armyID, toArmyKey), false);
/*  63 */     } catch (Exception ex) {
/*  64 */       CFG.exceptionStack(ex);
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
/* 143 */       while (buffer.hasRemaining()) {
/* 144 */         int provinceID = buffer.getInt();
/* 145 */         int unitID = buffer.getInt();
/* 146 */         int armyID = buffer.getInt();
/*     */         
/* 148 */         String toArmyKey = M_Helper.readStringFromBuffer(buffer);
/* 149 */         String armyKey = M_Helper.readStringFromBuffer(buffer);
/*     */         
/* 151 */         if (!isValidRecruitRequest(provinceID, unitID, armyID)) {
/*     */           continue;
/*     */         }
/* 154 */         ArmyRecruit armyRecruit = new ArmyRecruit(provinceID, unitID, armyID, toArmyKey);
/* 155 */         armyRecruit.armyKey = armyKey;
/*     */         
/* 157 */         Game.getCiv(Game.getProvince(provinceID).getCivID()).recruitArmy(armyRecruit, true);
/*     */       } 
/* 159 */     } catch (Exception ex) {
/* 160 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\Steam\Multi\ArmyRecruit\M_ArmyRecruit.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */
