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
/*     */ import java.nio.charset.StandardCharsets;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Collections;
/*     */ import java.util.List;
/*     */ 
/*     */ public class M_ArmyRecruit
/*     */ {
/*     */   private static final int MAX_STRING_BYTES = 4096;
/*     */   private static boolean lastStringReadFailed = false;
/*     */   
/*     */   private static boolean isValidRecruitRequest(int paramInt1, int paramInt2, int paramInt3) {
/*     */     try {
/*  24 */       if (paramInt1 < 0 || paramInt1 >= Game.getProvincesSize()) {
/*  25 */         return false;
/*     */       }
/*  27 */       int i = Game.getProvince(paramInt1).getCivID();
/*  28 */       if (i <= 0 || i >= Game.getCivsSize()) {
/*  29 */         return false;
/*     */       }
/*  31 */       if (paramInt2 < 0 || paramInt2 >= ArmyManager.lArmy.size()) {
/*  32 */         return false;
/*     */       }
/*  34 */       ArrayList arrayList = ArmyManager.lArmy.get(paramInt2);
/*  35 */       return (arrayList != null && paramInt3 >= 0 && paramInt3 < arrayList.size());
/*  36 */     } catch (Exception exception) {
/*  37 */       CFG.exceptionStack(exception);
/*  38 */       return false;
/*     */     } 
/*     */   }
/*     */   
/*     */   private static boolean canWriteString(String paramString) {
/*  43 */     return (M_Helper.calculateStringSize(paramString) <= 4096);
/*     */   }
/*     */   
/*     */   private static String readSafeString(ByteBuffer paramByteBuffer) {
/*  47 */     lastStringReadFailed = false;
/*  48 */     if (paramByteBuffer.remaining() < 4) {
/*  49 */       lastStringReadFailed = true;
/*  50 */       paramByteBuffer.position(paramByteBuffer.limit());
/*  51 */       return null;
/*     */     } 
/*  53 */     int i = paramByteBuffer.getInt();
/*  54 */     if (i < 0) {
/*  55 */       return null;
/*     */     }
/*  57 */     if (i == 0) {
/*  58 */       return "";
/*     */     }
/*  60 */     if (i > 4096 || i > paramByteBuffer.remaining()) {
/*  61 */       lastStringReadFailed = true;
/*  62 */       paramByteBuffer.position(paramByteBuffer.limit());
/*  63 */       return null;
/*     */     } 
/*  65 */     byte[] arrayOfByte = new byte[i];
/*  66 */     paramByteBuffer.get(arrayOfByte);
/*  67 */     return new String(arrayOfByte, StandardCharsets.UTF_8);
/*     */   }
/*     */   
/*     */   public static void requestCommand(ArmyRecruit paramArmyRecruit) {
/*     */     try {
/*  72 */       if (paramArmyRecruit == null || !isValidRecruitRequest(paramArmyRecruit.provinceID, paramArmyRecruit.unitID, paramArmyRecruit.armyID) || !canWriteString(paramArmyRecruit.toArmyKey)) {
/*     */         return;
/*     */       }
/*  75 */       ByteBuffer byteBuffer = ByteBuffer.allocateDirect(M_ReadPacket.BUFFER_SIZE);
/*     */       
/*  77 */       byteBuffer.putInt(M_MessageType.RECRUIT_ARMY_REQUEST.ordinal());
/*     */       
/*  79 */       byteBuffer.putInt(paramArmyRecruit.provinceID);
/*  80 */       byteBuffer.putInt(paramArmyRecruit.unitID);
/*  81 */       byteBuffer.putInt(paramArmyRecruit.armyID);
/*     */       
/*  83 */       M_Helper.writeStringToBuffer(byteBuffer, paramArmyRecruit.toArmyKey);
/*     */       
/*  85 */       byteBuffer.flip();
/*     */       
/*  87 */       SteamMultiManager.sendDataToHost_Command(byteBuffer);
/*  88 */     } catch (Exception exception) {
/*  89 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void readRequestHost(ByteBuffer paramByteBuffer) {
/*     */     try {
/*  95 */       if (paramByteBuffer.remaining() < 12) {
/*     */         return;
/*     */       }
/*  98 */       int i = paramByteBuffer.getInt();
/*  99 */       int j = paramByteBuffer.getInt();
/* 100 */       int k = paramByteBuffer.getInt();
/*     */       
/* 102 */       String str = readSafeString(paramByteBuffer);
/* 103 */       if (lastStringReadFailed) {
/*     */         return;
/*     */       }
/*     */       
/* 107 */       if (!isValidRecruitRequest(i, j, k)) {
/*     */         return;
/*     */       }
/* 110 */       Game.getCiv(Game.getProvince(i).getCivID()).recruitArmy(new ArmyRecruit(i, j, k, str), false);
/* 111 */     } catch (Exception exception) {
/* 112 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/* 118 */   public static List<ArmyRecruit> armyRecruitList = Collections.synchronizedList(new ArrayList<>());
/*     */   
/*     */   public static void serializeCommands_All() {
/*     */     try {
/* 122 */       if (!armyRecruitList.isEmpty()) {
/* 123 */         ByteBuffer byteBuffer = ByteBuffer.allocateDirect(M_ReadPacket.BUFFER_SIZE_LARGE);
/*     */ 
/*     */         
/* 126 */         byteBuffer.putInt(M_MessageType.RECRUIT_ARMY_COMMANDS.ordinal());
/*     */         
/* 128 */         byte b1 = 0; byte b2;
/*     */         int i;
/* 130 */         for (b2 = 0, i = armyRecruitList.size(); b2 < i && !armyRecruitList.isEmpty(); b2++) {
/*     */           
/* 132 */           ByteBuffer byteBuffer1 = serializeArmyRecruit(armyRecruitList.get(0));
/*     */           
/* 134 */           if (byteBuffer1 == null) {
/* 135 */             armyRecruitList.remove(0);
/*     */ 
/*     */           
/*     */           }
/*     */           else {
/*     */ 
/*     */             
/* 142 */             if (byteBuffer.position() + byteBuffer1.limit() >= byteBuffer.capacity()) {
/*     */               
/* 144 */               byteBuffer.flip();
/* 145 */               SteamMultiManager.sendDataToPlayers_Large(byteBuffer);
/*     */ 
/*     */               
/* 148 */               b1 = 0;
/* 149 */               byteBuffer.clear();
/* 150 */               byteBuffer.putInt(M_MessageType.RECRUIT_ARMY_COMMANDS.ordinal());
/*     */             } 
/*     */             
/* 153 */             byteBuffer.put(byteBuffer1);
/* 154 */             b1++;
/*     */             
/* 156 */             armyRecruitList.remove(0);
/*     */           } 
/*     */         } 
/* 159 */         if (b1 > 0 && byteBuffer.position() > 0) {
/* 160 */           byteBuffer.flip();
/* 161 */           SteamMultiManager.sendDataToPlayers_Large(byteBuffer);
/*     */         } 
/*     */       } 
/* 164 */     } catch (Exception exception) {
/* 165 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public static ByteBuffer serializeArmyRecruit(ArmyRecruit paramArmyRecruit) {
/*     */     try {
/* 172 */       if (paramArmyRecruit == null || !isValidRecruitRequest(paramArmyRecruit.provinceID, paramArmyRecruit.unitID, paramArmyRecruit.armyID) || !canWriteString(paramArmyRecruit.toArmyKey) || !canWriteString(paramArmyRecruit.armyKey)) {
/* 173 */         return null;
/*     */       }
/* 175 */       ByteBuffer byteBuffer = ByteBuffer.allocateDirect(M_ReadPacket.BUFFER_SIZE_MEDIUM);
/*     */       
/* 177 */       byteBuffer.putInt(paramArmyRecruit.provinceID);
/* 178 */       byteBuffer.putInt(paramArmyRecruit.unitID);
/* 179 */       byteBuffer.putInt(paramArmyRecruit.armyID);
/*     */       
/* 181 */       M_Helper.writeStringToBuffer(byteBuffer, paramArmyRecruit.toArmyKey);
/* 182 */       M_Helper.writeStringToBuffer(byteBuffer, paramArmyRecruit.armyKey);
/*     */       
/* 184 */       byteBuffer.limit(byteBuffer.position());
/* 185 */       byteBuffer.position(0);
/*     */       
/* 187 */       return byteBuffer;
/* 188 */     } catch (Exception exception) {
/* 189 */       CFG.exceptionStack(exception);
/* 190 */       return null;
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void readCommands(ByteBuffer paramByteBuffer) {
/*     */     try {
/* 196 */       while (paramByteBuffer.remaining() >= 12) {
/* 197 */         int i = paramByteBuffer.getInt();
/* 198 */         int j = paramByteBuffer.getInt();
/* 199 */         int k = paramByteBuffer.getInt();
/*     */         
/* 201 */         String str1 = readSafeString(paramByteBuffer);
/* 202 */         if (lastStringReadFailed) {
/*     */           return;
/*     */         }
/* 205 */         String str2 = readSafeString(paramByteBuffer);
/* 206 */         if (lastStringReadFailed || str2 == null) {
/*     */           return;
/*     */         }
/*     */         
/* 210 */         if (!isValidRecruitRequest(i, j, k)) {
/*     */           continue;
/*     */         }
/* 213 */         ArmyRecruit armyRecruit = new ArmyRecruit(i, j, k, str1);
/* 214 */         armyRecruit.armyKey = str2;
/*     */         
/* 216 */         Game.getCiv(Game.getProvince(i).getCivID()).recruitArmy(armyRecruit, true);
/*     */       } 
/* 218 */     } catch (Exception exception) {
/* 219 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Users\User\Desktop\privateleague\test74_multiplayer_ready_meeting_gold_20260612.jar!\aoc\kingdoms\lukasz\jakowski\Steam\Multi\ArmyRecruit\M_ArmyRecruit.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */