/*    */ package aoc.kingdoms.lukasz.jakowski.Steam.Multi.Diplomacy;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_MessageType;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.SteamMultiManager;
/*    */ import aoc.kingdoms.lukasz.map.diplomacy.DiplomacyManager;
/*    */ import java.nio.ByteBuffer;
/*    */ 
/*    */ public class M_DemandMilitaryAccessAccept_Player {
/*    */   public static void serializeCommand(int fromCivID, int toCivID) {
/*    */     try {
/* 13 */       ByteBuffer buffer = ByteBuffer.allocateDirect(12);
/*    */       
/* 15 */       buffer.putInt(M_MessageType.DIPLOMACY_DEMAND_MILITARY_ACCESS_ACCEPT_PLAYER.ordinal());
/*    */       
/* 17 */       buffer.putInt(fromCivID);
/* 18 */       buffer.putInt(toCivID);
/*    */       
/* 20 */       buffer.flip();
/*    */       
/* 22 */       SteamMultiManager.sendDataToPlayers_Command(buffer);
/* 23 */     } catch (Exception ex) {
/* 24 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */   
/*    */   public static void readCommand(ByteBuffer buffer) {
/*    */     try {
/* 30 */       int fromCivID = buffer.getInt();
/* 31 */       int toCivID = buffer.getInt();
/*    */       
/* 33 */       DiplomacyManager.acceptDemandMilitaryAccess(fromCivID, toCivID, true);
/* 34 */     } catch (Exception ex) {
/* 35 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */ }
