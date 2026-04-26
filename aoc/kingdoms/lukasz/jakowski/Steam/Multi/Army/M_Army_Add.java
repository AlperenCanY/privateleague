/*     */ package aoc.kingdoms.lukasz.jakowski.Steam.Multi.Army;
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
/*     */ public class M_Army_Add
/*     */ {
/*     */   public static void serializeArmy(ArmyDivision army) {
/*     */     try {
/*  19 */       ByteBuffer buffer = ByteBuffer.allocateDirect(M_ReadPacket.BUFFER_SIZE_MEDIUM);
/*     */       
/*  21 */       buffer.putInt(M_MessageType.ARMY_ADD.ordinal());
/*     */       
/*  23 */       M_Helper.writeStringToBuffer(buffer, army.key);
/*  24 */       buffer.putInt(army.civID);
/*  25 */       buffer.putInt(army.provinceID);
/*  26 */       M_Helper.putBoolean(buffer, army.inRetreat);
/*  27 */       buffer.putFloat(army.fMorale);
/*     */ 
/*     */       
/*  30 */       buffer.putInt(army.iArmyRegimentSize);
/*  31 */       for (ArmyRegiment regiment : army.lArmyRegiment) {
/*  32 */         M_Helper.writeStringToBuffer(buffer, regiment.key);
/*  33 */         buffer.putInt(regiment.uID);
/*  34 */         buffer.putInt(regiment.aID);
/*  35 */         buffer.putInt(regiment.num);
/*  36 */         buffer.putFloat(regiment.mo);
/*     */       } 
/*     */ 
/*     */       
/*  40 */       if (army.armyGeneral != null) {
/*  41 */         M_Helper.putBoolean(buffer, true);
/*  42 */         M_Helper.writeStringToBuffer(buffer, army.armyGeneral.key);
/*  43 */         buffer.putInt(army.armyGeneral.c);
/*  44 */         M_Helper.writeStringToBuffer(buffer, army.armyGeneral.n);
/*  45 */         buffer.putInt(army.armyGeneral.y);
/*  46 */         buffer.putInt(army.armyGeneral.m);
/*  47 */         buffer.putInt(army.armyGeneral.d);
/*  48 */         buffer.putInt(army.armyGeneral.g);
/*  49 */         M_Helper.writeStringToBuffer(buffer, army.armyGeneral.sI);
/*  50 */         buffer.putInt(army.armyGeneral.at);
/*  51 */         buffer.putInt(army.armyGeneral.df);
/*  52 */         buffer.putInt(army.armyGeneral.e);
/*     */       } else {
/*     */         
/*  55 */         M_Helper.putBoolean(buffer, false);
/*     */       } 
/*     */       
/*  58 */       buffer.flip();
/*  59 */       SteamMultiManager.sendDataToPlayers_Large(buffer);
/*  60 */     } catch (Exception ex) {
/*  61 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public static void readArmyData(ByteBuffer buffer) {
/*     */     try {
/*  68 */       String armyKey = M_Helper.readStringFromBuffer(buffer);
/*  69 */       int civID = buffer.getInt();
/*  70 */       int provinceID = buffer.getInt();
/*  71 */       boolean inRetreat = (buffer.get() == 1);
/*  72 */       float morale = buffer.getFloat();
/*     */       
/*  74 */       ArmyDivision army = new ArmyDivision();
/*  75 */       army.key = armyKey;
/*  76 */       army.civID = civID;
/*  77 */       army.provinceID = provinceID;
/*  78 */       army.inRetreat = inRetreat;
/*  79 */       army.fMorale = morale;
/*     */ 
/*     */       
/*  82 */       int regimentCount = buffer.getInt();
/*  83 */       for (int i = 0; i < regimentCount; i++) {
/*  84 */         String regimentKey = M_Helper.readStringFromBuffer(buffer);
/*  85 */         int unitID = buffer.getInt();
/*  86 */         int armyID = buffer.getInt();
/*  87 */         int numSoldiers = buffer.getInt();
/*  88 */         float regimentMorale = buffer.getFloat();
/*     */         
/*  90 */         ArmyRegiment regiment = new ArmyRegiment();
/*  91 */         regiment.key = regimentKey;
/*  92 */         regiment.uID = unitID;
/*  93 */         regiment.aID = armyID;
/*  94 */         regiment.num = numSoldiers;
/*  95 */         regiment.mo = regimentMorale;
/*     */         
/*  97 */         army.lArmyRegiment.add(regiment);
/*  98 */         army.iArmyRegimentSize++;
/*     */       } 
/*     */ 
/*     */       
/* 102 */       boolean hasGeneral = (buffer.get() == 1);
/* 103 */       if (hasGeneral) {
/* 104 */         String generalKey = M_Helper.readStringFromBuffer(buffer);
/* 105 */         int c = buffer.getInt();
/* 106 */         String name = M_Helper.readStringFromBuffer(buffer);
/* 107 */         int yearOfBirth = buffer.getInt();
/* 108 */         int monthOfBirth = buffer.getInt();
/* 109 */         int dayOfBirth = buffer.getInt();
/* 110 */         int generalImage = buffer.getInt();
/* 111 */         String generalImageString = M_Helper.readStringFromBuffer(buffer);
/* 112 */         int attack = buffer.getInt();
/* 113 */         int defense = buffer.getInt();
/* 114 */         int experience = buffer.getInt();
/*     */         
/* 116 */         ArmyGeneral general = new ArmyGeneral();
/* 117 */         general.key = generalKey;
/* 118 */         general.c = c;
/* 119 */         general.n = name;
/* 120 */         general.y = yearOfBirth;
/* 121 */         general.m = monthOfBirth;
/* 122 */         general.d = dayOfBirth;
/* 123 */         general.g = generalImage;
/* 124 */         general.sI = generalImageString;
/* 125 */         general.at = attack;
/* 126 */         general.df = defense;
/* 127 */         general.e = experience;
/*     */         
/* 129 */         army.armyGeneral = general;
/*     */       } 
/*     */       
/* 132 */       army.iArmyRegimentSize = army.lArmyRegiment.size();
/* 133 */       army.updateMoraleIMG();
/* 134 */       army.updateArmy(true);
/*     */       
/* 136 */       for (int j = 0; j < Game.getProvince(army.provinceID).getArmySize(); j++) {
/* 137 */         if ((Game.getProvince(army.provinceID).getArmy(j)).key.equals(army.key)) {
/* 138 */           Game.getProvince(army.provinceID).setArmy(j, army);
/*     */           
/* 140 */           Game.getProvince(army.provinceID).updateDrawArmy();
/* 141 */           Game.getProvince(army.provinceID).updateArmyPosY();
/*     */           
/*     */           return;
/*     */         } 
/*     */       } 
/* 146 */       Game.getProvince(army.provinceID).addArmy(army);
/*     */       
/* 148 */       Game.getProvince(army.provinceID).updateDrawArmy();
/* 149 */       Game.getProvince(army.provinceID).updateArmyPosY();
/*     */       
/* 151 */       Game.gameThread.addCivUpdateArmyMaintenance(civID);
/* 152 */     } catch (Exception e) {
/* 153 */       CFG.exceptionStack(e);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\Steam\Multi\Army\M_Army_Add.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */