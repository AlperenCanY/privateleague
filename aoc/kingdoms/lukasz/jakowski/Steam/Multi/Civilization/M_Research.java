/*     */ package aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_MessageType;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_ReadPacket;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.SteamMultiManager;
/*     */ import java.nio.ByteBuffer;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Collections;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class M_Research
/*     */ {
/*     */   public static void requestCommand(int civID, int techID) {
/*     */     try {
/*  19 */       ByteBuffer buffer = ByteBuffer.allocateDirect(12);
/*     */       
/*  21 */       buffer.putInt(M_MessageType.RESEARCH_CHOOSE_TECHNOLOGY_REQUEST.ordinal());
/*     */       
/*  23 */       buffer.putInt(civID);
/*  24 */       buffer.putInt(techID);
/*     */       
/*  26 */       buffer.flip();
/*     */       
/*  28 */       SteamMultiManager.sendDataToHost_Command(buffer);
/*  29 */     } catch (Exception ex) {
/*  30 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void readRequestHost(ByteBuffer buffer) {
/*     */     try {
/*  36 */       int civID = buffer.getInt();
/*  37 */       int techID = buffer.getInt();
/*     */       
/*  39 */       Game.getCiv(civID).setActiveTechResearch(techID, true);
/*  40 */     } catch (Exception ex) {
/*  41 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static void sendCommand(int civID, int techID) {
/*     */     try {
/*  49 */       ByteBuffer buffer = ByteBuffer.allocateDirect(12);
/*     */       
/*  51 */       buffer.putInt(M_MessageType.RESEARCH_CHOOSE_TECHNOLOGY_COMMAND.ordinal());
/*     */       
/*  53 */       buffer.putInt(civID);
/*  54 */       buffer.putInt(techID);
/*     */       
/*  56 */       buffer.flip();
/*     */       
/*  58 */       SteamMultiManager.sendDataToPlayers_Command(buffer);
/*  59 */     } catch (Exception ex) {
/*  60 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void readCommand(ByteBuffer buffer) {
/*     */     try {
/*  66 */       int civID = buffer.getInt();
/*  67 */       int techID = buffer.getInt();
/*     */       
/*  69 */       Game.getCiv(civID).setActiveTechResearch(techID, true);
/*  70 */     } catch (Exception ex) {
/*  71 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public static class TechData
/*     */   {
/*     */     public int civID;
/*     */     public int id;
/*     */     
/*     */     public TechData(int civID, int id) {
/*  82 */       this.civID = civID;
/*  83 */       this.id = id;
/*     */     }
/*     */   }
/*     */   
/*  87 */   public static List<TechData> unlockData = Collections.synchronizedList(new ArrayList<>());
/*     */   
/*     */   public static void serializeCommand_All() {
/*     */     try {
/*  91 */       if (!unlockData.isEmpty()) {
/*  92 */         ByteBuffer buffer = ByteBuffer.allocateDirect(M_ReadPacket.BUFFER_SIZE_COMMANDS_LARGE);
/*     */         
/*  94 */         buffer.putInt(M_MessageType.TECHNOLOGY_UNLOCK_COMMAND.ordinal());
/*     */         
/*  96 */         int entrySize = 8;
/*  97 */         for (int i = 0, iSize = unlockData.size(); i < iSize; i++) {
/*  98 */           if (buffer.remaining() < entrySize) {
/*  99 */             buffer.flip();
/*     */             
/* 101 */             SteamMultiManager.sendDataToPlayers_CommandsLarge(buffer);
/*     */             
/* 103 */             buffer.clear();
/* 104 */             buffer.putInt(M_MessageType.TECHNOLOGY_UNLOCK_COMMAND.ordinal());
/*     */           } 
/* 106 */           buffer.putInt(((TechData)unlockData.get(0)).civID);
/* 107 */           buffer.putInt(((TechData)unlockData.get(0)).id);
/*     */           
/* 109 */           unlockData.remove(0);
/*     */         } 
/*     */ 
/*     */         
/* 113 */         if (buffer.position() > 4) {
/* 114 */           buffer.flip();
/* 115 */           SteamMultiManager.sendDataToPlayers_CommandsLarge(buffer);
/*     */         } 
/*     */       } 
/* 118 */     } catch (Exception ex) {
/* 119 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void readCommandAll(ByteBuffer buffer) {
/*     */     try {
/* 125 */       while (buffer.remaining() >= 8) {
/* 126 */         int civID = buffer.getInt();
/* 127 */         int id = buffer.getInt();
/*     */         
/* 129 */         Game.getCiv(civID).addTechnology(id, false, true);
/*     */       } 
/* 131 */     } catch (Exception ex) {
/* 132 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\Steam\Multi\Civilization\M_Research.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */