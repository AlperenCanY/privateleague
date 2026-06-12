/*    */ package aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization.Vassals;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_MessageType;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_ReadPacket;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.SteamMultiManager;
/*    */ import java.nio.ByteBuffer;
/*    */ 
/*    */ 
/*    */ public class M_Vassal_Manpower
/*    */ {
/*    */   public static void serializeCommand(int vassalCivID, int levelID, int civID) {
/*    */     try {
/* 15 */       ByteBuffer buffer = ByteBuffer.allocateDirect(M_ReadPacket.BUFFER_SIZE);
/*    */       
/* 17 */       buffer.putInt(M_MessageType.VASSAL_MANPOWER_COMMAND.ordinal());
/*    */       
/* 19 */       buffer.putInt(vassalCivID);
/* 20 */       buffer.putInt(levelID);
/* 21 */       buffer.putInt(civID);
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
/* 33 */       int vassalCivID = buffer.getInt();
/* 34 */       int levelID = buffer.getInt();
/* 35 */       int civID = buffer.getInt();
/*    */       
/* 37 */       (Game.getCiv(civID)).diplomacy.setVassal_ManpowerLevel(vassalCivID, levelID, civID, true);
/* 38 */     } catch (Exception ex) {
/* 39 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Users\User\Desktop\privateleague\test74_multiplayer_ready_meeting_gold_20260612.jar!\aoc\kingdoms\lukasz\jakowski\Steam\Multi\Civilization\Vassals\M_Vassal_Manpower.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */