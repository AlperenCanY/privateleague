/*     */ package aoc.kingdoms.lukasz.jakowski.Steam.Multi.Synchronize;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_Helper;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_MessageType;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_ReadPacket;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.SteamMultiManager;
/*     */ import aoc.kingdoms.lukasz.map.army.ArmyDivision;
/*     */ import aoc.kingdoms.lukasz.map.army.ArmyGeneral;
/*     */ import aoc.kingdoms.lukasz.map.army.ArmyRegiment;
/*     */ import java.nio.ByteBuffer;
/*     */ 
/*     */ 
/*     */ public class M_SyncArmies
/*     */ {
/*     */   public static void serializeArmies() {
/*  18 */     ByteBuffer buffer = ByteBuffer.allocateDirect(M_ReadPacket.BUFFER_SIZE_LARGE);
/*     */ 
/*     */     
/*  21 */     buffer.putInt(M_MessageType.SYNC_ARMIES.ordinal());
/*     */     
/*  23 */     int armyCount = 0;
/*     */     
/*  25 */     for (int i = 0; i < Game.getProvincesSize(); i++) {
/*  26 */       for (int j = 0; j < Game.getProvince(i).getArmySize(); j++) {
/*  27 */         ArmyDivision army = Game.getProvince(i).getArmy(j);
/*     */ 
/*     */         
/*  30 */         ByteBuffer armyBuffer = serializeArmy(army);
/*     */         
/*  32 */         if (armyBuffer != null) {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*  39 */           if (buffer.position() + armyBuffer.limit() >= buffer.capacity()) {
/*     */             
/*  41 */             buffer.flip();
/*  42 */             SteamMultiManager.sendDataToPlayers_Large(buffer);
/*     */ 
/*     */ 
/*     */             
/*  46 */             armyCount = 0;
/*  47 */             buffer.clear();
/*  48 */             buffer.putInt(M_MessageType.SYNC_ARMIES.ordinal());
/*     */           } 
/*     */           
/*  51 */           buffer.put(armyBuffer);
/*  52 */           armyCount++;
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/*  57 */     if (armyCount > 0 && buffer.position() > 0) {
/*  58 */       buffer.flip();
/*  59 */       SteamMultiManager.sendDataToPlayers_Large(buffer);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public static ByteBuffer serializeArmy(ArmyDivision army) {
/*     */     try {
/*  66 */       ByteBuffer buffer = ByteBuffer.allocateDirect(M_ReadPacket.BUFFER_SIZE_MEDIUM);
/*     */ 
/*     */       
/*  69 */       M_Helper.writeStringToBuffer(buffer, army.key);
/*  70 */       buffer.putInt(army.civID);
/*  71 */       buffer.putInt(army.provinceID);
/*  72 */       M_Helper.putBoolean(buffer, army.inRetreat);
/*  73 */       buffer.putFloat(army.fMorale);
/*     */ 
/*     */       
/*  76 */       buffer.putInt(army.iArmyRegimentSize);
/*  77 */       for (ArmyRegiment regiment : army.lArmyRegiment) {
/*  78 */         M_Helper.writeStringToBuffer(buffer, regiment.key);
/*  79 */         buffer.putInt(regiment.uID);
/*  80 */         buffer.putInt(regiment.aID);
/*  81 */         buffer.putInt(regiment.num);
/*  82 */         buffer.putFloat(regiment.mo);
/*     */       } 
/*     */ 
/*     */       
/*  86 */       if (army.armyGeneral != null) {
/*  87 */         M_Helper.putBoolean(buffer, true);
/*  88 */         M_Helper.writeStringToBuffer(buffer, army.armyGeneral.key);
/*  89 */         buffer.putInt(army.armyGeneral.c);
/*  90 */         M_Helper.writeStringToBuffer(buffer, army.armyGeneral.n);
/*  91 */         buffer.putInt(army.armyGeneral.y);
/*  92 */         buffer.putInt(army.armyGeneral.m);
/*  93 */         buffer.putInt(army.armyGeneral.d);
/*  94 */         buffer.putInt(army.armyGeneral.g);
/*  95 */         M_Helper.writeStringToBuffer(buffer, army.armyGeneral.sI);
/*  96 */         buffer.putInt(army.armyGeneral.at);
/*  97 */         buffer.putInt(army.armyGeneral.df);
/*  98 */         buffer.putInt(army.armyGeneral.e);
/*     */       } else {
/*     */         
/* 101 */         M_Helper.putBoolean(buffer, false);
/*     */       } 
/*     */       
/* 104 */       buffer.limit(buffer.position());
/* 105 */       buffer.position(0);
/*     */       
/* 107 */       return buffer;
/* 108 */     } catch (Exception ex) {
/* 109 */       CFG.exceptionStack(ex);
/* 110 */       return null;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void readArmyData(ByteBuffer buffer) {
/* 118 */     while (buffer.hasRemaining()) {
/*     */ 
/*     */ 
/*     */       
/* 122 */       String armyKey = M_Helper.readStringFromBuffer(buffer);
/* 123 */       int civID = buffer.getInt();
/* 124 */       int provinceID = buffer.getInt();
/* 125 */       boolean inRetreat = (buffer.get() == 1);
/* 126 */       float morale = buffer.getFloat();
/*     */       
/* 128 */       ArmyDivision army = new ArmyDivision();
/* 129 */       army.key = armyKey;
/* 130 */       army.civID = civID;
/* 131 */       army.provinceID = provinceID;
/* 132 */       army.inRetreat = inRetreat;
/* 133 */       army.fMorale = morale;
/*     */ 
/*     */       
/* 136 */       int regimentCount = buffer.getInt();
/* 137 */       for (int i = 0; i < regimentCount; i++) {
/* 138 */         String regimentKey = M_Helper.readStringFromBuffer(buffer);
/* 139 */         int unitID = buffer.getInt();
/* 140 */         int armyID = buffer.getInt();
/* 141 */         int numSoldiers = buffer.getInt();
/* 142 */         float regimentMorale = buffer.getFloat();
/*     */         
/* 144 */         ArmyRegiment regiment = new ArmyRegiment();
/* 145 */         regiment.key = regimentKey;
/* 146 */         regiment.uID = unitID;
/* 147 */         regiment.aID = armyID;
/* 148 */         regiment.num = numSoldiers;
/* 149 */         regiment.mo = regimentMorale;
/*     */         
/* 151 */         army.lArmyRegiment.add(regiment);
/* 152 */         army.iArmyRegimentSize++;
/*     */       } 
/*     */ 
/*     */       
/* 156 */       boolean hasGeneral = (buffer.get() == 1);
/* 157 */       if (hasGeneral) {
/* 158 */         String generalKey = M_Helper.readStringFromBuffer(buffer);
/* 159 */         int c = buffer.getInt();
/* 160 */         String name = M_Helper.readStringFromBuffer(buffer);
/* 161 */         int yearOfBirth = buffer.getInt();
/* 162 */         int monthOfBirth = buffer.getInt();
/* 163 */         int dayOfBirth = buffer.getInt();
/* 164 */         int generalImage = buffer.getInt();
/* 165 */         String generalImageString = M_Helper.readStringFromBuffer(buffer);
/* 166 */         int attack = buffer.getInt();
/* 167 */         int defense = buffer.getInt();
/* 168 */         int experience = buffer.getInt();
/*     */         
/* 170 */         ArmyGeneral general = new ArmyGeneral();
/* 171 */         general.key = generalKey;
/* 172 */         general.c = c;
/* 173 */         general.n = name;
/* 174 */         general.y = yearOfBirth;
/* 175 */         general.m = monthOfBirth;
/* 176 */         general.d = dayOfBirth;
/* 177 */         general.g = generalImage;
/* 178 */         general.sI = generalImageString;
/* 179 */         general.at = attack;
/* 180 */         general.df = defense;
/* 181 */         general.e = experience;
/*     */         
/* 183 */         army.armyGeneral = general;
/*     */       } 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 189 */       army.iArmyRegimentSize = army.lArmyRegiment.size();
/* 190 */       army.updateMoraleIMG();
/* 191 */       army.updateArmy(true);
/*     */       
/* 193 */       boolean updated = false;
/* 194 */       for (int j = 0; j < Game.getProvince(army.provinceID).getArmySize(); j++) {
/* 195 */         if ((Game.getProvince(army.provinceID).getArmy(j)).civID == army.civID && (Game.getProvince(army.provinceID).getArmy(j)).key.equals(army.key)) {
/* 196 */           Game.getProvince(army.provinceID).setArmy(j, army);
/* 197 */           Game.getProvince(army.provinceID).updateDrawArmy();
/* 198 */           Game.getProvince(army.provinceID).updateArmyPosY();
/* 199 */           updated = true;
/* 200 */           break;
/*     */         } 
/*     */       } 
/*     */       
/* 204 */       if (updated) {
/* 205 */         continue;
/*     */       }
/*     */       
/* 208 */       Game.getProvince(army.provinceID).addArmy(army);
/* 209 */       Game.getProvince(army.provinceID).updateDrawArmy();
/* 210 */       Game.getProvince(army.provinceID).updateArmyPosY();
/* 211 */       Game.gameThread.addCivUpdateArmyMaintenance(civID);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\Steam\Multi\Synchronize\M_SyncArmies.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */
