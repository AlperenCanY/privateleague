/*    */ package aoc.kingdoms.lukasz.jakowski.Steam.Multi.Synchronize;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_Helper;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_MessageType;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_Players;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_ReadPacket;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.SteamMultiManager;
/*    */ import com.codedisaster.steamworks.SteamID;
/*    */ import com.codedisaster.steamworks.SteamNetworking;
/*    */ import java.nio.ByteBuffer;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class M_GameStateTurn
/*    */ {
/*    */   public static boolean allPlayersInSameTurn() {
/* 22 */     for (int i = 0; i < M_Players.players.size(); i++) {
/* 23 */       M_Players.PlayerCiv playerCiv = (M_Players.PlayerCiv)M_Players.players.get(i);
/* 24 */       if (!SteamMultiManager.isLobbyMember(playerCiv.playerID)) {
/*    */         continue;
/*    */       }
/* 23 */       if (playerCiv.civID != Game.player.iCivID && Game_Calendar.TURN_ID != playerCiv.inTurnID) {
/* 24 */         return false;
/*    */       }
/*    */     } 
/*    */     
/* 28 */     return true;
/*    */   }
/*    */   
/*    */   public static void sendCommandToPlayers() {
/*    */     try {
/* 33 */       ByteBuffer buffer = ByteBuffer.allocateDirect(16);
/*    */       
/* 35 */       buffer.putInt(M_MessageType.SYNC_GAME_STATE_TURN_COMMAND.ordinal());
/* 36 */       buffer.putInt(Game_Calendar.TURN_ID);
/*    */       
/* 38 */       buffer.flip();
/*    */       
/* 40 */       SteamMultiManager.sendDataToPlayers_GameState(buffer);
/* 41 */     } catch (Exception ex) {
/* 42 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */   
/*    */   public static void readGameState(ByteBuffer buffer) {
/*    */     try {
/* 48 */       int turnID = buffer.getInt();
/* 49 */       Game_Calendar.TURN_ID_HOST = turnID;
/* 50 */       M_GameState.syncHostPlayerTurnID(turnID);
/* 51 */     } catch (Exception ex) {
/* 52 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public static void updateToHost_InTurnID() {
/*    */     try {
/* 58 */       ByteBuffer buffer = ByteBuffer.allocateDirect(M_ReadPacket.BUFFER_SIZE);
/*    */       
/* 60 */       buffer.putInt(M_MessageType.SYNC_GAME_STATE_TURN_TO_HOST.ordinal());
/* 61 */       buffer.putInt(Game.player.iCivID);
/* 62 */       M_Helper.writeStringToBuffer(buffer, SteamMultiManager.playerID.toString());
/* 63 */       buffer.putInt(Game_Calendar.TURN_ID);
/*    */       
/* 65 */       buffer.flip();
/*    */       
/* 67 */       int numPlayers = SteamMultiManager.steamMatchmaking.getNumLobbyMembers(SteamMultiManager.lobbyData.lobbyID);
/*    */       
/* 69 */       for (int i = 0; i < numPlayers; i++) {
/* 70 */         SteamID playerID = SteamMultiManager.steamMatchmaking.getLobbyMemberByIndex(SteamMultiManager.lobbyData.lobbyID, i);
/*    */         
/* 72 */         if (SteamMultiManager.steamMatchmaking.getLobbyOwner(SteamMultiManager.lobbyData.lobbyID).equals(playerID)) {
/*    */           
/* 74 */           SteamMultiManager.steamNetworking.sendP2PPacket(playerID, buffer, SteamNetworking.P2PSend.Reliable, M_ReadPacket.channelMain);
/*    */           
/*    */           return;
/*    */         } 
/*    */       } 
/* 79 */     } catch (Exception ex) {
/* 80 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */   
/*    */   public static void readInTurnID_ToHost(ByteBuffer buffer) {
/*    */     try {
/* 86 */       int civID = buffer.getInt();
/* 87 */       String sPlayerID = M_Helper.readStringFromBuffer(buffer);
/* 88 */       int turnID = buffer.getInt();
/*    */ 
/*    */ 
/*    */       
/* 92 */       for (int i = 0; i < M_Players.players.size(); i++) {
/* 93 */         if (sPlayerID.equals(((M_Players.PlayerCiv)M_Players.players.get(i)).playerID.toString())) {
/* 94 */           ((M_Players.PlayerCiv)M_Players.players.get(i)).inTurnID = turnID;
/*    */           return;
/*    */         } 
/*    */       } 
/* 98 */     } catch (Exception ex) {
/* 99 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\Steam\Multi\Synchronize\M_GameStateTurn.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */
