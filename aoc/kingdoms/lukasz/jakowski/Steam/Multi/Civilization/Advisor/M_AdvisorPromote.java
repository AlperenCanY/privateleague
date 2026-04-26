/*    */ package aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization.Advisor;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_Helper;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_MessageType;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.SteamMultiManager;
/*    */ import aoc.kingdoms.lukasz.map.advisors.AdvisorManager;
/*    */ import java.nio.ByteBuffer;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class M_AdvisorPromote
/*    */ {
/*    */   public static void requestCommand(int civID, int advisorTypeID, boolean free) {
/*    */     try {
/* 18 */       ByteBuffer buffer = ByteBuffer.allocateDirect(16);
/*    */       
/* 20 */       buffer.putInt(M_MessageType.ADVISOR_PROMOTE_REQUEST.ordinal());
/*    */       
/* 22 */       buffer.putInt(civID);
/* 23 */       buffer.putInt(advisorTypeID);
/* 24 */       M_Helper.putBoolean(buffer, free);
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
/* 37 */       int advisorTypeID = buffer.getInt();
/* 38 */       boolean free = M_Helper.readBoolean(buffer);
/*    */       
/* 40 */       AdvisorManager.promoteAdvisor(civID, advisorTypeID, free, false);
/* 41 */     } catch (Exception ex) {
/* 42 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public static void serializeCommand(int civID, int advisorTypeID, boolean free) {
/*    */     try {
/* 50 */       ByteBuffer buffer = ByteBuffer.allocateDirect(16);
/*    */       
/* 52 */       buffer.putInt(M_MessageType.ADVISOR_PROMOTE_COMMAND.ordinal());
/*    */       
/* 54 */       buffer.putInt(civID);
/* 55 */       buffer.putInt(advisorTypeID);
/* 56 */       M_Helper.putBoolean(buffer, free);
/*    */       
/* 58 */       buffer.flip();
/*    */       
/* 60 */       SteamMultiManager.sendDataToPlayers_Command(buffer);
/* 61 */     } catch (Exception ex) {
/* 62 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */   
/*    */   public static void readCommand(ByteBuffer buffer) {
/*    */     try {
/* 68 */       int civID = buffer.getInt();
/* 69 */       int advisorTypeID = buffer.getInt();
/* 70 */       boolean free = M_Helper.readBoolean(buffer);
/*    */       
/* 72 */       AdvisorManager.promoteAdvisor(civID, advisorTypeID, free, true);
/* 73 */     } catch (Exception ex) {
/* 74 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\Steam\Multi\Civilization\Advisor\M_AdvisorPromote.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */