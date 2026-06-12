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
/*  18 */     ByteBuffer byteBuffer = ByteBuffer.allocateDirect(M_ReadPacket.BUFFER_SIZE_LARGE);
/*     */ 
/*     */     
/*  21 */     byteBuffer.putInt(M_MessageType.SYNC_ARMIES.ordinal());
/*     */     
/*  23 */     byte b1 = 0;
/*     */     
/*  25 */     for (byte b2 = 0; b2 < Game.getProvincesSize(); b2++) {
/*  26 */       for (byte b = 0; b < Game.getProvince(b2).getArmySize(); b++) {
/*  27 */         ArmyDivision armyDivision = Game.getProvince(b2).getArmy(b);
/*     */ 
/*     */         
/*  30 */         ByteBuffer byteBuffer1 = serializeArmy(armyDivision);
/*     */         
/*  32 */         if (byteBuffer1 != null) {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*  39 */           if (byteBuffer.position() + byteBuffer1.limit() >= byteBuffer.capacity()) {
/*     */             
/*  41 */             byteBuffer.flip();
/*  42 */             SteamMultiManager.sendDataToPlayers_Large(byteBuffer);
/*     */ 
/*     */ 
/*     */             
/*  46 */             b1 = 0;
/*  47 */             byteBuffer.clear();
/*  48 */             byteBuffer.putInt(M_MessageType.SYNC_ARMIES.ordinal());
/*     */           } 
/*     */           
/*  51 */           byteBuffer.put(byteBuffer1);
/*  52 */           b1++;
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/*  57 */     if (b1 > 0 && byteBuffer.position() > 0) {
/*  58 */       byteBuffer.flip();
/*  59 */       SteamMultiManager.sendDataToPlayers_Large(byteBuffer);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public static ByteBuffer serializeArmy(ArmyDivision paramArmyDivision) {
/*     */     try {
/*  66 */       ByteBuffer byteBuffer = ByteBuffer.allocateDirect(M_ReadPacket.BUFFER_SIZE_MEDIUM);
/*     */ 
/*     */       
/*  69 */       M_Helper.writeStringToBuffer(byteBuffer, paramArmyDivision.key);
/*  70 */       byteBuffer.putInt(paramArmyDivision.civID);
/*  71 */       byteBuffer.putInt(paramArmyDivision.provinceID);
/*  72 */       M_Helper.putBoolean(byteBuffer, paramArmyDivision.inRetreat);
/*  73 */       byteBuffer.putFloat(paramArmyDivision.fMorale);
/*     */ 
/*     */       
/*  76 */       byteBuffer.putInt(paramArmyDivision.iArmyRegimentSize);
/*  77 */       for (ArmyRegiment armyRegiment : paramArmyDivision.lArmyRegiment) {
/*  78 */         M_Helper.writeStringToBuffer(byteBuffer, armyRegiment.key);
/*  79 */         byteBuffer.putInt(armyRegiment.uID);
/*  80 */         byteBuffer.putInt(armyRegiment.aID);
/*  81 */         byteBuffer.putInt(armyRegiment.num);
/*  82 */         byteBuffer.putFloat(armyRegiment.mo);
/*     */       } 
/*     */ 
/*     */       
/*  86 */       if (paramArmyDivision.armyGeneral != null) {
/*  87 */         M_Helper.putBoolean(byteBuffer, true);
/*  88 */         M_Helper.writeStringToBuffer(byteBuffer, paramArmyDivision.armyGeneral.key);
/*  89 */         byteBuffer.putInt(paramArmyDivision.armyGeneral.c);
/*  90 */         M_Helper.writeStringToBuffer(byteBuffer, paramArmyDivision.armyGeneral.n);
/*  91 */         byteBuffer.putInt(paramArmyDivision.armyGeneral.y);
/*  92 */         byteBuffer.putInt(paramArmyDivision.armyGeneral.m);
/*  93 */         byteBuffer.putInt(paramArmyDivision.armyGeneral.d);
/*  94 */         byteBuffer.putInt(paramArmyDivision.armyGeneral.g);
/*  95 */         M_Helper.writeStringToBuffer(byteBuffer, paramArmyDivision.armyGeneral.sI);
/*  96 */         byteBuffer.putInt(paramArmyDivision.armyGeneral.at);
/*  97 */         byteBuffer.putInt(paramArmyDivision.armyGeneral.df);
/*  98 */         byteBuffer.putInt(paramArmyDivision.armyGeneral.e);
/*     */       } else {
/*     */         
/* 101 */         M_Helper.putBoolean(byteBuffer, false);
/*     */       } 
/*     */       
/* 104 */       byteBuffer.limit(byteBuffer.position());
/* 105 */       byteBuffer.position(0);
/*     */       
/* 107 */       return byteBuffer;
/* 108 */     } catch (Exception exception) {
/* 109 */       CFG.exceptionStack(exception);
/* 110 */       return null;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void readArmyData(ByteBuffer paramByteBuffer) {
/* 118 */     while (paramByteBuffer.hasRemaining()) {
/*     */ 
/*     */ 
/*     */       
/* 122 */       String str = M_Helper.readStringFromBuffer(paramByteBuffer);
/* 123 */       int i = paramByteBuffer.getInt();
/* 124 */       int j = paramByteBuffer.getInt();
/* 125 */       boolean bool1 = (paramByteBuffer.get() == 1) ? true : false;
/* 126 */       float f = paramByteBuffer.getFloat();
/*     */       
/* 128 */       ArmyDivision armyDivision = new ArmyDivision();
/* 129 */       armyDivision.key = str;
/* 130 */       armyDivision.civID = i;
/* 131 */       armyDivision.provinceID = j;
/* 132 */       armyDivision.inRetreat = bool1;
/* 133 */       armyDivision.fMorale = f;
/*     */ 
/*     */       
/* 136 */       int k = paramByteBuffer.getInt(); byte b1;
/* 137 */       for (b1 = 0; b1 < k; b1++) {
/* 138 */         String str1 = M_Helper.readStringFromBuffer(paramByteBuffer);
/* 139 */         int m = paramByteBuffer.getInt();
/* 140 */         int n = paramByteBuffer.getInt();
/* 141 */         int i1 = paramByteBuffer.getInt();
/* 142 */         float f1 = paramByteBuffer.getFloat();
/*     */         
/* 144 */         ArmyRegiment armyRegiment = new ArmyRegiment();
/* 145 */         armyRegiment.key = str1;
/* 146 */         armyRegiment.uID = m;
/* 147 */         armyRegiment.aID = n;
/* 148 */         armyRegiment.num = i1;
/* 149 */         armyRegiment.mo = f1;
/*     */         
/* 151 */         armyDivision.lArmyRegiment.add(armyRegiment);
/* 152 */         armyDivision.iArmyRegimentSize++;
/*     */       } 
/*     */ 
/*     */       
/* 156 */       b1 = (paramByteBuffer.get() == 1) ? 1 : 0;
/* 157 */       if (b1 != 0) {
/* 158 */         String str1 = M_Helper.readStringFromBuffer(paramByteBuffer);
/* 159 */         int m = paramByteBuffer.getInt();
/* 160 */         String str2 = M_Helper.readStringFromBuffer(paramByteBuffer);
/* 161 */         int n = paramByteBuffer.getInt();
/* 162 */         int i1 = paramByteBuffer.getInt();
/* 163 */         int i2 = paramByteBuffer.getInt();
/* 164 */         int i3 = paramByteBuffer.getInt();
/* 165 */         String str3 = M_Helper.readStringFromBuffer(paramByteBuffer);
/* 166 */         int i4 = paramByteBuffer.getInt();
/* 167 */         int i5 = paramByteBuffer.getInt();
/* 168 */         int i6 = paramByteBuffer.getInt();
/*     */         
/* 170 */         ArmyGeneral armyGeneral = new ArmyGeneral();
/* 171 */         armyGeneral.key = str1;
/* 172 */         armyGeneral.c = m;
/* 173 */         armyGeneral.n = str2;
/* 174 */         armyGeneral.y = n;
/* 175 */         armyGeneral.m = i1;
/* 176 */         armyGeneral.d = i2;
/* 177 */         armyGeneral.g = i3;
/* 178 */         armyGeneral.sI = str3;
/* 179 */         armyGeneral.at = i4;
/* 180 */         armyGeneral.df = i5;
/* 181 */         armyGeneral.e = i6;
/*     */         
/* 183 */         armyDivision.armyGeneral = armyGeneral;
/*     */       } 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 189 */       armyDivision.iArmyRegimentSize = armyDivision.lArmyRegiment.size();
/* 190 */       armyDivision.updateMoraleIMG();
/* 191 */       armyDivision.updateArmy(true);
/*     */       
/* 193 */       boolean bool2 = false;
/* 194 */       for (byte b2 = 0; b2 < Game.getProvince(armyDivision.provinceID).getArmySize(); b2++) {
/* 195 */         if ((Game.getProvince(armyDivision.provinceID).getArmy(b2)).civID == armyDivision.civID && (Game.getProvince(armyDivision.provinceID).getArmy(b2)).key.equals(armyDivision.key)) {
/* 196 */           Game.getProvince(armyDivision.provinceID).setArmy(b2, armyDivision);
/* 197 */           Game.getProvince(armyDivision.provinceID).updateDrawArmy();
/* 198 */           Game.getProvince(armyDivision.provinceID).updateArmyPosY();
/* 199 */           bool2 = true;
/*     */           
/*     */           break;
/*     */         } 
/*     */       } 
/* 204 */       if (bool2) {
/*     */         continue;
/*     */       }
/*     */       
/* 208 */       Game.getProvince(armyDivision.provinceID).addArmy(armyDivision);
/* 209 */       Game.getProvince(armyDivision.provinceID).updateDrawArmy();
/* 210 */       Game.getProvince(armyDivision.provinceID).updateArmyPosY();
/* 211 */       Game.gameThread.addCivUpdateArmyMaintenance(i);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Users\User\Desktop\privateleague\test74_multiplayer_ready_meeting_gold_20260612.jar!\aoc\kingdoms\lukasz\jakowski\Steam\Multi\Synchronize\M_SyncArmies.class
 * Java compiler version: 26 (70.0)
 * JD-Core Version:       1.1.3
 */