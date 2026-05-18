/*    */ package aoc.kingdoms.lukasz.jakowski.Steam.Multi.MoveUnits.OLD;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.SteamMultiManager;
/*    */ import aoc.kingdoms.lukasz.map.moveUnits.MoveUnits;
/*    */ import com.codedisaster.steamworks.SteamID;
/*    */ import com.codedisaster.steamworks.SteamNetworking;
/*    */ import java.nio.ByteBuffer;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class M_MoveUnitsSender
/*    */ {
/*    */   public void sendArmyMovementData(int civID, MoveUnits moveUnits) {
/*    */     try {
/* 17 */       CFG.LOG("sendArmyMovementData: 111");
/*    */       
/* 19 */       M_MoveUnits movementData = new M_MoveUnits();
/*    */       
/* 21 */       ByteBuffer buffer = movementData.serializeArmyMovementData(civID, moveUnits);
/*    */       if (aoc.kingdoms.lukasz.jakowski.Steam.Multi.VDSClient.isEnabled()) {
/*    */         SteamMultiManager.sendDataToPlayers_MoveUnits(buffer);
/*    */         return;
/*    */       }
/*    */       
/* 23 */       int numPlayers = SteamMultiManager.steamMatchmaking.getNumLobbyMembers(SteamMultiManager.lobbyData.lobbyID);
/*    */       
/* 25 */       CFG.LOG("numPlayers: " + numPlayers);
/*    */ 
/*    */       
/* 28 */       for (int i = 0; i < numPlayers; i++) {
/* 29 */         SteamID playerID = SteamMultiManager.steamMatchmaking.getLobbyMemberByIndex(SteamMultiManager.lobbyData.lobbyID, i);
/*    */         
/* 31 */         if (!SteamMultiManager.isPlayer(playerID)) {
/* 32 */           CFG.LOG("SendData: playerID, " + playerID + ", lobbyID: " + SteamMultiManager.lobbyData.lobbyID + ", [i: " + i + "]");
/* 33 */           SteamMultiManager.steamNetworking.sendP2PPacket(playerID, buffer, SteamNetworking.P2PSend.Reliable, 0);
/*    */         } 
/*    */       } 
/* 36 */     } catch (Exception ex) {
/* 37 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Users\PC\Downloads\multi-hotjoin-client-consent-async2.jar!\aoc\kingdoms\lukasz\jakowski\Steam\Multi\MoveUnits\OLD\M_MoveUnitsSender.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */
