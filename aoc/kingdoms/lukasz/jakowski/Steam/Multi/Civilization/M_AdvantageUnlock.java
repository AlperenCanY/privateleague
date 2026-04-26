/*     */ package aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_MessageType;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_ReadPacket;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.SteamMultiManager;
/*     */ import aoc.kingdoms.lukasz.map.AdvantagesManager;
/*     */ import java.nio.ByteBuffer;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Collections;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class M_AdvantageUnlock
/*     */ {
/*     */   public static void requestCommand(int civID, int advantageID) {
/*     */     try {
/*  20 */       ByteBuffer buffer = ByteBuffer.allocateDirect(16);
/*     */       
/*  22 */       buffer.putInt(M_MessageType.ADVANTAGE_UNLOCK_REQUEST.ordinal());
/*     */       
/*  24 */       buffer.putInt(civID);
/*  25 */       buffer.putInt(advantageID);
/*     */       
/*  27 */       buffer.flip();
/*     */       
/*  29 */       SteamMultiManager.sendDataToHost_Command(buffer);
/*  30 */     } catch (Exception ex) {
/*  31 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void readRequestHost(ByteBuffer buffer) {
/*     */     try {
/*  37 */       int civID = buffer.getInt();
/*  38 */       int advantageID = buffer.getInt();
/*     */       
/*  40 */       AdvantagesManager.unlockAdvantage(civID, advantageID, false);
/*  41 */     } catch (Exception ex) {
/*  42 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public static class UnlockData
/*     */   {
/*     */     public int civID;
/*     */     public int id;
/*     */     
/*     */     public UnlockData(int civID, int id) {
/*  53 */       this.civID = civID;
/*  54 */       this.id = id;
/*     */     }
/*     */   }
/*     */   
/*  58 */   public static List<UnlockData> unlockData = Collections.synchronizedList(new ArrayList<>());
/*     */   
/*     */   public static void serializeCommand_All() {
/*     */     try {
/*  62 */       if (!unlockData.isEmpty()) {
/*  63 */         ByteBuffer buffer = ByteBuffer.allocateDirect(M_ReadPacket.BUFFER_SIZE_COMMANDS_LARGE);
/*     */         
/*  65 */         buffer.putInt(M_MessageType.ADVANTAGE_UNLOCK_COMMAND.ordinal());
/*     */         
/*  67 */         int entrySize = 8;
/*  68 */         for (int i = 0, iSize = unlockData.size(); i < iSize; i++) {
/*  69 */           if (buffer.remaining() < entrySize) {
/*  70 */             buffer.flip();
/*     */             
/*  72 */             SteamMultiManager.sendDataToPlayers_CommandsLarge(buffer);
/*     */             
/*  74 */             buffer.clear();
/*  75 */             buffer.putInt(M_MessageType.ADVANTAGE_UNLOCK_COMMAND.ordinal());
/*     */           } 
/*  77 */           buffer.putInt(((UnlockData)unlockData.get(0)).civID);
/*  78 */           buffer.putInt(((UnlockData)unlockData.get(0)).id);
/*     */           
/*  80 */           unlockData.remove(0);
/*     */         } 
/*     */ 
/*     */         
/*  84 */         if (buffer.position() > 4) {
/*  85 */           buffer.flip();
/*  86 */           SteamMultiManager.sendDataToPlayers_CommandsLarge(buffer);
/*     */         } 
/*     */       } 
/*  89 */     } catch (Exception ex) {
/*  90 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void readCommand(ByteBuffer buffer) {
/*     */     try {
/*  96 */       while (buffer.remaining() >= 8) {
/*  97 */         int civID = buffer.getInt();
/*  98 */         int id = buffer.getInt();
/*     */         
/* 100 */         AdvantagesManager.unlockAdvantage(civID, id, true);
/*     */       } 
/* 102 */     } catch (Exception ex) {
/* 103 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\Steam\Multi\Civilization\M_AdvantageUnlock.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */