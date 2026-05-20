/*    */ package aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_MessageType;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.SteamMultiManager;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.VDSClient;
/*    */ import java.nio.ByteBuffer;
/*    */ 
/*    */ 
/*    */ public class M_Gold
/*    */ {
/*    */   public static void serializeCommand(int civID, float gold) {
/*    */     try {
/* 14 */       ByteBuffer buffer = ByteBuffer.allocateDirect(16);
/*    */       
/* 16 */       buffer.putInt(M_MessageType.CIV_GOLD_UPDATE.ordinal());
/*    */       
/* 18 */       buffer.putInt(civID);
/* 19 */       buffer.putFloat(gold);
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
/* 32 */       float gold = buffer.getFloat();
/*    */       
/*    */       if (VDSClient.isEnabled() && civID == Game.player.iCivID) {
/*    */         return;
/*    */       }
/* 34 */       (Game.getCiv(civID)).fGold += gold;
/* 35 */     } catch (Exception ex) {
/* 36 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Users\PC\Downloads\multi-hotjoin-client-consent-async2.jar!\aoc\kingdoms\lukasz\jakowski\Steam\Multi\Civilization\M_Gold.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */
