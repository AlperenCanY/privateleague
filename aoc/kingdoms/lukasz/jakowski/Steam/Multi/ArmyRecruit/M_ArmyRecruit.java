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
/*     */   private static boolean isValidRecruitRequest(int paramInt1, int paramInt2, int paramInt3) {
/*  20 */     if (paramInt1 < 0 || paramInt1 >= Game.iProvincesSize) {
/*  21 */       return false;
/*     */     }
/*  23 */     if (Game.getProvince(paramInt1).getCivID() < 0) {
/*  24 */       return false;
/*     */     }
/*  26 */     if (paramInt2 < 0 || paramInt2 >= ArmyManager.lArmy.size()) {
/*  27 */       return false;
/*     */     }
/*  29 */     ArrayList arrayList = ArmyManager.lArmy.get(paramInt2);
/*  30 */     return (paramInt3 >= 0 && paramInt3 < arrayList.size());
/*     */   }
/*     */   
/*     */   public static void requestCommand(ArmyRecruit paramArmyRecruit) {
/*     */     try {
/*  35 */       ByteBuffer byteBuffer = ByteBuffer.allocateDirect(M_ReadPacket.BUFFER_SIZE);
/*     */       
/*  37 */       byteBuffer.putInt(M_MessageType.RECRUIT_ARMY_REQUEST.ordinal());
/*     */       
/*  39 */       byteBuffer.putInt(paramArmyRecruit.provinceID);
/*  40 */       byteBuffer.putInt(paramArmyRecruit.unitID);
/*  41 */       byteBuffer.putInt(paramArmyRecruit.armyID);
/*     */       
/*  43 */       M_Helper.writeStringToBuffer(byteBuffer, paramArmyRecruit.toArmyKey);
/*     */       
/*  45 */       byteBuffer.flip();
/*     */       
/*  47 */       SteamMultiManager.sendDataToHost_Command(byteBuffer);
/*  48 */     } catch (Exception exception) {
/*  49 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void readRequestHost(ByteBuffer paramByteBuffer) {
/*     */     try {
/*  55 */       int i = paramByteBuffer.getInt();
/*  56 */       int j = paramByteBuffer.getInt();
/*  57 */       int k = paramByteBuffer.getInt();
/*     */       
/*  59 */       String str = M_Helper.readStringFromBuffer(paramByteBuffer);
/*     */       
/*  61 */       if (!isValidRecruitRequest(i, j, k)) {
/*     */         return;
/*     */       }
/*  64 */       Game.getCiv(Game.getProvince(i).getCivID()).recruitArmy(new ArmyRecruit(i, j, k, str), false);
/*  65 */     } catch (Exception exception) {
/*  66 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*  72 */   public static List<ArmyRecruit> armyRecruitList = Collections.synchronizedList(new ArrayList<>());
/*     */   
/*     */   public static void serializeCommands_All() {
/*     */     try {
/*  76 */       if (!armyRecruitList.isEmpty()) {
/*  77 */         ByteBuffer byteBuffer = ByteBuffer.allocateDirect(M_ReadPacket.BUFFER_SIZE_LARGE);
/*     */ 
/*     */         
/*  80 */         byteBuffer.putInt(M_MessageType.RECRUIT_ARMY_COMMANDS.ordinal());
/*     */         
/*  82 */         byte b1 = 0; byte b2;
/*     */         int i;
/*  84 */         for (b2 = 0, i = armyRecruitList.size(); b2 < i; b2++) {
/*     */           
/*  86 */           ByteBuffer byteBuffer1 = serializeArmyRecruit(armyRecruitList.get(0));
/*     */           
/*  88 */           if (byteBuffer1 != null) {
/*     */ 
/*     */ 
/*     */ 
/*     */             
/*  93 */             if (byteBuffer.position() + byteBuffer1.limit() >= byteBuffer.capacity()) {
/*     */               
/*  95 */               byteBuffer.flip();
/*  96 */               SteamMultiManager.sendDataToPlayers_Large(byteBuffer);
/*     */ 
/*     */               
/*  99 */               b1 = 0;
/* 100 */               byteBuffer.clear();
/* 101 */               byteBuffer.putInt(M_MessageType.RECRUIT_ARMY_COMMANDS.ordinal());
/*     */             } 
/*     */             
/* 104 */             byteBuffer.put(byteBuffer1);
/* 105 */             b1++;
/*     */             
/* 107 */             armyRecruitList.remove(0);
/*     */           } 
/*     */         } 
/*     */         
/* 111 */         if (b1 > 0 && byteBuffer.position() > 0) {
/* 112 */           byteBuffer.flip();
/* 113 */           SteamMultiManager.sendDataToPlayers_Large(byteBuffer);
/*     */         } 
/*     */       } 
/* 116 */     } catch (Exception exception) {
/* 117 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public static ByteBuffer serializeArmyRecruit(ArmyRecruit paramArmyRecruit) {
/*     */     try {
/* 124 */       ByteBuffer byteBuffer = ByteBuffer.allocateDirect(M_ReadPacket.BUFFER_SIZE_MEDIUM);
/*     */       
/* 126 */       byteBuffer.putInt(paramArmyRecruit.provinceID);
/* 127 */       byteBuffer.putInt(paramArmyRecruit.unitID);
/* 128 */       byteBuffer.putInt(paramArmyRecruit.armyID);
/*     */       
/* 130 */       M_Helper.writeStringToBuffer(byteBuffer, paramArmyRecruit.toArmyKey);
/* 131 */       M_Helper.writeStringToBuffer(byteBuffer, paramArmyRecruit.armyKey);
/*     */       
/* 133 */       byteBuffer.limit(byteBuffer.position());
/* 134 */       byteBuffer.position(0);
/*     */       
/* 136 */       return byteBuffer;
/* 137 */     } catch (Exception exception) {
/* 138 */       CFG.exceptionStack(exception);
/* 139 */       return null;
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void readCommands(ByteBuffer paramByteBuffer) {
/*     */     try {
/* 145 */       while (paramByteBuffer.hasRemaining()) {
/* 146 */         int i = paramByteBuffer.getInt();
/* 147 */         int j = paramByteBuffer.getInt();
/* 148 */         int k = paramByteBuffer.getInt();
/*     */         
/* 150 */         String str1 = M_Helper.readStringFromBuffer(paramByteBuffer);
/* 151 */         String str2 = M_Helper.readStringFromBuffer(paramByteBuffer);
/*     */         
/* 153 */         if (!isValidRecruitRequest(i, j, k)) {
/*     */           continue;
/*     */         }
/* 156 */         ArmyRecruit armyRecruit = new ArmyRecruit(i, j, k, str1);
/* 157 */         armyRecruit.armyKey = str2;
/*     */         
/* 159 */         Game.getCiv(Game.getProvince(i).getCivID()).recruitArmy(armyRecruit, true);
/*     */       } 
/* 161 */     } catch (Exception exception) {
/* 162 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Users\PC\Downloads\multi-hotjoin-client-consent-async2.jar!\aoc\kingdoms\lukasz\jakowski\Steam\Multi\ArmyRecruit\M_ArmyRecruit.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */