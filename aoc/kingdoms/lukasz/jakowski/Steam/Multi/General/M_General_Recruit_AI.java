/*     */ package aoc.kingdoms.lukasz.jakowski.Steam.Multi.General;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_Helper;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_MessageType;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_ReadPacket;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.SteamMultiManager;
/*     */ import aoc.kingdoms.lukasz.map.GeneralManager;
/*     */ import aoc.kingdoms.lukasz.map.army.ArmyGeneral;
/*     */ import java.nio.ByteBuffer;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Collections;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class M_General_Recruit_AI
/*     */ {
/*     */   public static class GeneralRecruit
/*     */   {
/*     */     public int civID;
/*     */     public int provinceID;
/*     */     public String key;
/*     */     public ArmyGeneral armyGeneral;
/*     */     
/*     */     public GeneralRecruit(int civID, int provinceID, String key, ArmyGeneral armyGeneral) {
/*  30 */       this.civID = civID;
/*  31 */       this.provinceID = provinceID;
/*  32 */       this.key = key;
/*  33 */       this.armyGeneral = armyGeneral;
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*  39 */   public static List<GeneralRecruit> generalRecruitList = Collections.synchronizedList(new ArrayList<>());
/*     */   
/*     */   public static void serializeCommands_All() {
/*     */     try {
/*  43 */       if (!generalRecruitList.isEmpty()) {
/*  44 */         ByteBuffer buffer = ByteBuffer.allocateDirect(M_ReadPacket.BUFFER_SIZE_LARGE);
/*     */         
/*  46 */         buffer.putInt(M_MessageType.RECRUIT_GENERAL_COMMANDS_AI.ordinal());
/*     */         
/*  48 */         int count = 0;
/*     */         
/*  50 */         for (int i = 0, iSize = generalRecruitList.size(); i < iSize; i++) {
/*     */           
/*  52 */           ByteBuffer objBuffer = serializeArmyRecruit(generalRecruitList.get(0));
/*     */           
/*  54 */           if (objBuffer != null) {
/*     */ 
/*     */ 
/*     */ 
/*     */             
/*  59 */             if (buffer.position() + objBuffer.limit() >= buffer.capacity()) {
/*     */               
/*  61 */               buffer.flip();
/*  62 */               SteamMultiManager.sendDataToPlayers_Large(buffer);
/*     */ 
/*     */               
/*  65 */               count = 0;
/*  66 */               buffer.clear();
/*  67 */               buffer.putInt(M_MessageType.RECRUIT_GENERAL_COMMANDS_AI.ordinal());
/*     */             } 
/*     */             
/*  70 */             buffer.put(objBuffer);
/*  71 */             count++;
/*     */             
/*  73 */             generalRecruitList.remove(0);
/*     */           } 
/*     */         } 
/*     */         
/*  77 */         if (count > 0 && buffer.position() > 0) {
/*  78 */           buffer.flip();
/*  79 */           SteamMultiManager.sendDataToPlayers_Large(buffer);
/*     */         } 
/*     */       } 
/*  82 */     } catch (Exception ex) {
/*  83 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static ByteBuffer serializeArmyRecruit(GeneralRecruit generalRecruit) {
/*     */     try {
/*  89 */       if (generalRecruit.armyGeneral == null) {
/*  90 */         return null;
/*     */       }
/*     */ 
/*     */       
/*  94 */       ByteBuffer buffer = ByteBuffer.allocateDirect(M_ReadPacket.BUFFER_SIZE);
/*     */       
/*  96 */       buffer.putInt(generalRecruit.civID);
/*  97 */       buffer.putInt(generalRecruit.provinceID);
/*     */       
/*  99 */       M_Helper.writeStringToBuffer(buffer, generalRecruit.key);
/*     */       
/* 101 */       M_Helper.writeStringToBuffer(buffer, generalRecruit.armyGeneral.key);
/* 102 */       buffer.putInt(generalRecruit.armyGeneral.c);
/* 103 */       M_Helper.writeStringToBuffer(buffer, generalRecruit.armyGeneral.n);
/* 104 */       buffer.putInt(generalRecruit.armyGeneral.y);
/* 105 */       buffer.putInt(generalRecruit.armyGeneral.m);
/* 106 */       buffer.putInt(generalRecruit.armyGeneral.d);
/* 107 */       buffer.putInt(generalRecruit.armyGeneral.g);
/* 108 */       M_Helper.writeStringToBuffer(buffer, generalRecruit.armyGeneral.sI);
/* 109 */       buffer.putInt(generalRecruit.armyGeneral.at);
/* 110 */       buffer.putInt(generalRecruit.armyGeneral.df);
/* 111 */       buffer.putInt(generalRecruit.armyGeneral.e);
/*     */       
/* 113 */       buffer.limit(buffer.position());
/* 114 */       buffer.position(0);
/*     */       
/* 116 */       return buffer;
/* 117 */     } catch (Exception ex) {
/* 118 */       CFG.exceptionStack(ex);
/* 119 */       return null;
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void readCommands(ByteBuffer buffer) {
/*     */     try {
/* 125 */       while (buffer.hasRemaining()) {
/* 126 */         int civID = buffer.getInt();
/* 127 */         int provinceID = buffer.getInt();
/*     */         
/* 129 */         String key = M_Helper.readStringFromBuffer(buffer);
/*     */         
/* 131 */         ArmyGeneral general = new ArmyGeneral();
/* 132 */         general.key = M_Helper.readStringFromBuffer(buffer);
/* 133 */         general.c = buffer.getInt();
/* 134 */         general.n = M_Helper.readStringFromBuffer(buffer);
/* 135 */         general.y = buffer.getInt();
/* 136 */         general.m = buffer.getInt();
/* 137 */         general.d = buffer.getInt();
/* 138 */         general.g = buffer.getInt();
/* 139 */         general.sI = M_Helper.readStringFromBuffer(buffer);
/* 140 */         general.at = buffer.getInt();
/* 141 */         general.df = buffer.getInt();
/* 142 */         general.e = buffer.getInt();
/*     */         
/* 144 */         GeneralManager.recruitGeneral_AI_Multi(civID, provinceID, key, general);
/*     */       } 
/* 146 */     } catch (Exception ex) {
/* 147 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\Steam\Multi\General\M_General_Recruit_AI.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */