/*    */ package aoc.kingdoms.lukasz.jakowski.Steam.Multi.General;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.GameThreads.GameThread_Turns;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_Helper;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_MessageType;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_ReadPacket;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.SteamMultiManager;
/*    */ import java.nio.ByteBuffer;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class M_GeneralDied
/*    */ {
/*    */   public static void serializeCommand(int provinceID, String key, int civID) {
/*    */     try {
/* 17 */       ByteBuffer buffer = ByteBuffer.allocateDirect(M_ReadPacket.BUFFER_SIZE);
/*    */       
/* 19 */       buffer.putInt(M_MessageType.GENERAL_DIED_COMMAND.ordinal());
/*    */       
/* 21 */       buffer.putInt(provinceID);
/* 22 */       M_Helper.writeStringToBuffer(buffer, key);
/* 23 */       buffer.putInt(civID);
/*    */       
/* 25 */       buffer.flip();
/*    */       
/* 27 */       SteamMultiManager.sendDataToPlayers_Command(buffer);
/* 28 */     } catch (Exception ex) {
/* 29 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */   
/*    */   public static void readCommand(ByteBuffer buffer) {
/*    */     try {
/* 35 */       int provinceID = buffer.getInt();
/* 36 */       String key = M_Helper.readStringFromBuffer(buffer);
/* 37 */       int civID = buffer.getInt();
/*    */       
/* 39 */       GameThread_Turns.generalDied_Multi(provinceID, key, civID);
/* 40 */     } catch (Exception ex) {
/* 41 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\Steam\Multi\General\M_GeneralDied.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */