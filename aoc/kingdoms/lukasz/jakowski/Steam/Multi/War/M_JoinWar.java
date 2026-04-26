/*     */ package aoc.kingdoms.lukasz.jakowski.Steam.Multi.War;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_Helper;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_MessageType;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_ReadPacket;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.SteamMultiManager;
/*     */ import aoc.kingdoms.lukasz.map.war.War;
/*     */ import aoc.kingdoms.lukasz.map.war.WarManager;
/*     */ import java.nio.ByteBuffer;
/*     */ 
/*     */ 
/*     */ public class M_JoinWar
/*     */ {
/*     */   public static void serializeRequest(int iCivID, int iCivID2, boolean asAggressor, int joinCivID) {
/*     */     try {
/*  18 */       ByteBuffer buffer = ByteBuffer.allocateDirect(M_ReadPacket.BUFFER_SIZE_LARGE);
/*     */       
/*  20 */       buffer.putInt(M_MessageType.JOIN_WAR_REQUEST.ordinal());
/*     */       
/*  22 */       buffer.putInt(iCivID);
/*  23 */       buffer.putInt(iCivID2);
/*     */       
/*  25 */       M_Helper.putBoolean(buffer, asAggressor);
/*     */       
/*  27 */       buffer.putInt(joinCivID);
/*     */       
/*  29 */       buffer.flip();
/*  30 */       SteamMultiManager.sendDataToHost_Large(buffer);
/*  31 */     } catch (Exception ex) {
/*  32 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void readRequest(ByteBuffer buffer) {
/*     */     try {
/*  38 */       int iCivID = buffer.getInt();
/*  39 */       int iCivID2 = buffer.getInt();
/*     */       
/*  41 */       boolean asAggressor = M_Helper.readBoolean(buffer);
/*     */       
/*  43 */       int joinCivID = buffer.getInt();
/*     */       
/*  45 */       String warKey = WarManager.getWarKey(iCivID, iCivID2);
/*     */       
/*  47 */       if (warKey != null) {
/*  48 */         if (asAggressor) {
/*  49 */           ((War)WarManager.lWars.get(warKey)).addAggressor(joinCivID);
/*     */         } else {
/*     */           
/*  52 */           ((War)WarManager.lWars.get(warKey)).addDefender(joinCivID);
/*     */         } 
/*     */         
/*  55 */         serializeCommand(iCivID, iCivID2, asAggressor, joinCivID);
/*     */       } else {
/*     */         
/*  58 */         CFG.LOG("M_JoinWarRequest: WAR KEY IS NULL, WAR NOT FOUND !!! " + Game.getCiv(iCivID).getCivName() + " vs " + Game.getCiv(iCivID2).getCivName());
/*     */       }
/*     */     
/*  61 */     } catch (Exception ex) {
/*  62 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static void serializeCommand(int iCivID, int iCivID2, boolean asAggressor, int joinCivID) {
/*     */     try {
/*  70 */       ByteBuffer buffer = ByteBuffer.allocateDirect(M_ReadPacket.BUFFER_SIZE_LARGE);
/*     */       
/*  72 */       buffer.putInt(M_MessageType.JOIN_WAR_COMMAND.ordinal());
/*     */       
/*  74 */       buffer.putInt(iCivID);
/*  75 */       buffer.putInt(iCivID2);
/*     */       
/*  77 */       M_Helper.putBoolean(buffer, asAggressor);
/*     */       
/*  79 */       buffer.putInt(joinCivID);
/*     */       
/*  81 */       buffer.flip();
/*  82 */       SteamMultiManager.sendDataToPlayers_CommandsLarge(buffer);
/*  83 */     } catch (Exception ex) {
/*  84 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void readCommand(ByteBuffer buffer) {
/*     */     try {
/*  90 */       int iCivID = buffer.getInt();
/*  91 */       int iCivID2 = buffer.getInt();
/*     */       
/*  93 */       boolean asAggressor = M_Helper.readBoolean(buffer);
/*     */       
/*  95 */       int joinCivID = buffer.getInt();
/*     */       
/*  97 */       String warKey = WarManager.getWarKey(iCivID, iCivID2);
/*     */       
/*  99 */       if (warKey != null) {
/* 100 */         if (asAggressor) {
/* 101 */           ((War)WarManager.lWars.get(warKey)).addAggressor(joinCivID);
/*     */         } else {
/*     */           
/* 104 */           ((War)WarManager.lWars.get(warKey)).addDefender(joinCivID);
/*     */         } 
/*     */       } else {
/*     */         
/* 108 */         CFG.LOG("M_JoinWar: WAR KEY IS NULL, WAR NOT FOUND !!! " + Game.getCiv(iCivID).getCivName() + " vs " + Game.getCiv(iCivID2).getCivName());
/*     */       }
/*     */     
/* 111 */     } catch (Exception ex) {
/* 112 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\Steam\Multi\War\M_JoinWar.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */