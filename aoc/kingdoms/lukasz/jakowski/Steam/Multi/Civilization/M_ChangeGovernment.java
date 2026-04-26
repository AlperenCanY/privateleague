/*    */ package aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_Helper;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_MessageType;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.SteamMultiManager;
/*    */ import java.nio.ByteBuffer;
/*    */ 
/*    */ 
/*    */ public class M_ChangeGovernment
/*    */ {
/*    */   public static void requestCommand(int civID, int toID, boolean free) {
/*    */     try {
/* 15 */       ByteBuffer buffer = ByteBuffer.allocateDirect(16);
/*    */       
/* 17 */       buffer.putInt(M_MessageType.CHANGE_GOVERNMENT_REQUEST.ordinal());
/*    */       
/* 19 */       buffer.putInt(civID);
/* 20 */       buffer.putInt(toID);
/* 21 */       M_Helper.putBoolean(buffer, free);
/*    */       
/* 23 */       buffer.flip();
/*    */       
/* 25 */       SteamMultiManager.sendDataToHost_Command(buffer);
/* 26 */     } catch (Exception ex) {
/* 27 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */   
/*    */   public static void readRequestHost(ByteBuffer buffer) {
/*    */     try {
/* 33 */       int civID = buffer.getInt();
/* 34 */       int toID = buffer.getInt();
/* 35 */       boolean free = M_Helper.readBoolean(buffer);
/*    */       
/* 37 */       Game.ideologiesManager.changeGovernmentType(civID, toID, free, false);
/* 38 */     } catch (Exception ex) {
/* 39 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public static void serializeCommand(int civID, int toID, boolean free) {
/*    */     try {
/* 47 */       ByteBuffer buffer = ByteBuffer.allocateDirect(16);
/*    */       
/* 49 */       buffer.putInt(M_MessageType.CHANGE_GOVERNMENT_COMMAND.ordinal());
/*    */       
/* 51 */       buffer.putInt(civID);
/* 52 */       buffer.putInt(toID);
/* 53 */       M_Helper.putBoolean(buffer, free);
/*    */       
/* 55 */       buffer.flip();
/*    */       
/* 57 */       SteamMultiManager.sendDataToPlayers_Command(buffer);
/* 58 */     } catch (Exception ex) {
/* 59 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */   
/*    */   public static void readCommand(ByteBuffer buffer) {
/*    */     try {
/* 65 */       int civID = buffer.getInt();
/* 66 */       int toID = buffer.getInt();
/* 67 */       boolean free = M_Helper.readBoolean(buffer);
/*    */       
/* 69 */       Game.ideologiesManager.changeGovernmentType(civID, toID, free, true);
/* 70 */     } catch (Exception ex) {
/* 71 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\Steam\Multi\Civilization\M_ChangeGovernment.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */