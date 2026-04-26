/*    */ package aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_MessageType;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.SteamMultiManager;
/*    */ import java.nio.ByteBuffer;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class M_LegacyUnlock
/*    */ {
/*    */   public static void requestCommand(int civID, int legacyID) {
/*    */     try {
/* 19 */       ByteBuffer buffer = ByteBuffer.allocateDirect(16);
/*    */       
/* 21 */       buffer.putInt(M_MessageType.LEGACY_UNLOCK_REQUEST.ordinal());
/*    */       
/* 23 */       buffer.putInt(civID);
/* 24 */       buffer.putInt(legacyID);
/*    */       
/* 26 */       buffer.flip();
/*    */       
/* 28 */       SteamMultiManager.sendDataToHost_Command(buffer);
/* 29 */     } catch (Exception ex) {
/* 30 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */   
/*    */   public static void readRequestHost(ByteBuffer buffer) {
/*    */     try {
/* 36 */       int civID = buffer.getInt();
/* 37 */       int legacyID = buffer.getInt();
/*    */       
/* 39 */       Game.getCiv(civID).unlockLegacy(legacyID, false);
/* 40 */     } catch (Exception ex) {
/* 41 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public static void serializeCommand(int civID, int legacyID) {
/*    */     try {
/* 49 */       ByteBuffer buffer = ByteBuffer.allocateDirect(16);
/*    */       
/* 51 */       buffer.putInt(M_MessageType.LEGACY_UNLOCK_COMMAND.ordinal());
/*    */       
/* 53 */       buffer.putInt(civID);
/* 54 */       buffer.putInt(legacyID);
/*    */       
/* 56 */       buffer.flip();
/*    */       
/* 58 */       SteamMultiManager.sendDataToPlayers_Command(buffer);
/* 59 */     } catch (Exception ex) {
/* 60 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */   
/*    */   public static void readCommand(ByteBuffer buffer) {
/*    */     try {
/* 66 */       int civID = buffer.getInt();
/* 67 */       int legacyID = buffer.getInt();
/*    */       
/* 69 */       Game.getCiv(civID).unlockLegacy(legacyID, true);
/* 70 */     } catch (Exception ex) {
/* 71 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\Steam\Multi\Civilization\M_LegacyUnlock.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */