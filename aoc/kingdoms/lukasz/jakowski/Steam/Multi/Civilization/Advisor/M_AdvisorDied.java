/*    */ package aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization.Advisor;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_MessageType;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.SteamMultiManager;
/*    */ import java.nio.ByteBuffer;
/*    */ 
/*    */ 
/*    */ public class M_AdvisorDied
/*    */ {
/*    */   public static void serializeCommand(int civID, int advisorTypeID) {
/*    */     try {
/* 14 */       ByteBuffer buffer = ByteBuffer.allocateDirect(12);
/*    */       
/* 16 */       buffer.putInt(M_MessageType.ADVISOR_DIED_COMMAND.ordinal());
/*    */       
/* 18 */       buffer.putInt(civID);
/* 19 */       buffer.putInt(advisorTypeID);
/*    */       
/* 21 */       buffer.flip();
/*    */       
/* 23 */       SteamMultiManager.sendDataToPlayers_Command(buffer);
/* 24 */     } catch (Exception ex) {
/* 25 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */   
/*    */   public static void readCommand(ByteBuffer buffer) {
/*    */     try {
/* 31 */       int civID = buffer.getInt();
/* 32 */       int advisorTypeID = buffer.getInt();
/*    */       
/* 34 */       Game.advisorManager.advisorDied(civID, advisorTypeID, true);
/* 35 */     } catch (Exception ex) {
/* 36 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\Steam\Multi\Civilization\Advisor\M_AdvisorDied.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */