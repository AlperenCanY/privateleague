/*    */ package aoc.kingdoms.lukasz.jakowski.Steam.Multi.General;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_Helper;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_MessageType;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_ReadPacket;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.SteamMultiManager;
/*    */ import java.nio.ByteBuffer;
/*    */ 
/*    */ 
/*    */ public class M_GeneralDied_NotAssigned
/*    */ {
/*    */   public static void serializeCommand(int civID, String key) {
/*    */     try {
/* 16 */       ByteBuffer buffer = ByteBuffer.allocateDirect(M_ReadPacket.BUFFER_SIZE);
/*    */       
/* 18 */       buffer.putInt(M_MessageType.GENERAL_DIED_NOT_ASSIGNED_COMMAND.ordinal());
/*    */       
/* 20 */       buffer.putInt(civID);
/* 21 */       M_Helper.writeStringToBuffer(buffer, key);
/*    */       
/* 23 */       buffer.flip();
/*    */       
/* 25 */       SteamMultiManager.sendDataToPlayers_Command(buffer);
/* 26 */     } catch (Exception ex) {
/* 27 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */   
/*    */   public static void readCommand(ByteBuffer buffer) {
/*    */     try {
/* 33 */       int civID = buffer.getInt();
/* 34 */       String key = M_Helper.readStringFromBuffer(buffer);
/*    */       
/* 36 */       Game.getCiv(civID).generalDied_NotAssigned_Multi(key);
/* 37 */     } catch (Exception ex) {
/* 38 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\Steam\Multi\General\M_GeneralDied_NotAssigned.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */