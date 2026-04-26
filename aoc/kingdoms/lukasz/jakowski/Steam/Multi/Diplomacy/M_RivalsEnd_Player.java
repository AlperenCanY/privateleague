/*    */ package aoc.kingdoms.lukasz.jakowski.Steam.Multi.Diplomacy;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_MessageType;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.SteamMultiManager;
/*    */ import aoc.kingdoms.lukasz.menusInGame.Diplomacy.InGame_Rivals_End;
/*    */ import java.nio.ByteBuffer;
/*    */ 
/*    */ 
/*    */ public class M_RivalsEnd_Player
/*    */ {
/*    */   public static void serializeCommand(int fromCivID, int toCivID) {
/*    */     try {
/* 14 */       ByteBuffer buffer = ByteBuffer.allocateDirect(12);
/*    */       
/* 16 */       buffer.putInt(M_MessageType.DIPLOMACY_RIVALS_END_COMMAND.ordinal());
/*    */       
/* 18 */       buffer.putInt(fromCivID);
/* 19 */       buffer.putInt(toCivID);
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
/* 31 */       int fromCivID = buffer.getInt();
/* 32 */       int toCivID = buffer.getInt();
/*    */       
/* 34 */       InGame_Rivals_End.endRivalry(fromCivID, toCivID);
/* 35 */     } catch (Exception ex) {
/* 36 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\Steam\Multi\Diplomacy\M_RivalsEnd_Player.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */