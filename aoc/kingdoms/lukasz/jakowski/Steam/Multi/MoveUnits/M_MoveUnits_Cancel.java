/*    */ package aoc.kingdoms.lukasz.jakowski.Steam.Multi.MoveUnits;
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
/*    */ public class M_MoveUnits_Cancel
/*    */ {
/*    */   public static void serializeCommand(int civID, String key) {
/*    */     try {
/* 16 */       ByteBuffer buffer = ByteBuffer.allocateDirect(M_ReadPacket.BUFFER_SIZE);
/*    */       
/* 18 */       buffer.putInt(M_MessageType.MOVE_UNITS_CANCEL_COMMAND.ordinal());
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
/* 36 */       if (civID > 0) {
/* 37 */         Game.getCiv(civID).cancelMove(key, true);
/*    */       } else {
/*    */         
/* 40 */         Game.revolutionMoveUnits.removeMove(key);
/*    */       } 
/* 42 */     } catch (Exception ex) {
/* 43 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Users\User\Desktop\privateleague\test74_multiplayer_ready_meeting_gold_20260612.jar!\aoc\kingdoms\lukasz\jakowski\Steam\Multi\MoveUnits\M_MoveUnits_Cancel.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */