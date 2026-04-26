/*    */ package aoc.kingdoms.lukasz.jakowski.Steam.Multi.Diplomacy.Alliance;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_MessageType;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.SteamMultiManager;
/*    */ import aoc.kingdoms.lukasz.map.diplomacy.DiplomacyManager;
/*    */ import java.nio.ByteBuffer;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class M_AllianceOffer_Player
/*    */ {
/*    */   public static void serializeCommand(int fromCivID, int toCivID) {
/*    */     try {
/* 15 */       ByteBuffer buffer = ByteBuffer.allocateDirect(12);
/*    */       
/* 17 */       buffer.putInt(M_MessageType.DIPLOMACY_ALLIANCE_PLAYER.ordinal());
/*    */       
/* 19 */       buffer.putInt(fromCivID);
/* 20 */       buffer.putInt(toCivID);
/*    */       
/* 22 */       buffer.flip();
/*    */       
/* 24 */       SteamMultiManager.sendDataToPlayers_Command(buffer);
/* 25 */     } catch (Exception ex) {
/* 26 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */   
/*    */   public static void readCommand(ByteBuffer buffer) {
/*    */     try {
/* 32 */       int fromCivID = buffer.getInt();
/* 33 */       int toCivID = buffer.getInt();
/*    */       
/* 35 */       DiplomacyManager.offerAlliance(fromCivID, toCivID, true);
/* 36 */     } catch (Exception ex) {
/* 37 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\Steam\Multi\Diplomacy\Alliance\M_AllianceOffer_Player.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */