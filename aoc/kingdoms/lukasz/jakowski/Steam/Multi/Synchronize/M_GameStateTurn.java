/*     */ package aoc.kingdoms.lukasz.jakowski.Steam.Multi.Synchronize;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_Helper;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_MessageType;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_Players;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_ReadPacket;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.SteamMultiManager;
/*     */ import com.codedisaster.steamworks.SteamID;
/*     */ import com.codedisaster.steamworks.SteamNetworking;
/*     */ import java.nio.ByteBuffer;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class M_GameStateTurn
/*     */ {
/*     */   public static boolean allPlayersInSameTurn() {
/*  22 */     for (byte b = 0; b < M_Players.players.size(); b++) {
/*  23 */       M_Players.PlayerCiv playerCiv = M_Players.players.get(b);
/*  24 */       if (SteamMultiManager.isLobbyMember(playerCiv.playerID))
/*     */       {
/*     */         
/*  27 */         if (playerCiv.civID != Game.player.iCivID && Game_Calendar.TURN_ID != playerCiv.inTurnID) {
/*  28 */           return false;
/*     */         }
/*     */       }
/*     */     } 
/*  32 */     return true;
/*     */   }
/*     */   
/*     */   public static void sendCommandToPlayers() {
/*     */     try {
/*  37 */       ByteBuffer byteBuffer = ByteBuffer.allocateDirect(16);
/*     */       
/*  39 */       byteBuffer.putInt(M_MessageType.SYNC_GAME_STATE_TURN_COMMAND.ordinal());
/*  40 */       byteBuffer.putInt(Game_Calendar.TURN_ID);
/*     */       
/*  42 */       byteBuffer.flip();
/*     */       
/*  44 */       SteamMultiManager.sendDataToPlayers_GameState(byteBuffer);
/*  45 */     } catch (Exception exception) {
/*  46 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void readGameState(ByteBuffer paramByteBuffer) {
/*     */     try {
/*  52 */       Game_Calendar.TURN_ID_HOST = paramByteBuffer.getInt();
/*  53 */       M_Players.syncHostShadowTurn(Game_Calendar.TURN_ID_HOST);
/*  54 */     } catch (Exception exception) {
/*  55 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static void updateToHost_InTurnID() {
/*     */     try {
/*  63 */       M_Players.syncLocalTurnRecord();
/*  64 */       ByteBuffer byteBuffer = ByteBuffer.allocateDirect(M_ReadPacket.BUFFER_SIZE);
/*     */       
/*  66 */       byteBuffer.putInt(M_MessageType.SYNC_GAME_STATE_TURN_TO_HOST.ordinal());
/*  67 */       byteBuffer.putInt(Game.player.iCivID);
/*  68 */       M_Helper.writeStringToBuffer(byteBuffer, SteamMultiManager.playerID.toString());
/*  69 */       byteBuffer.putInt(Game_Calendar.TURN_ID);
/*     */       
/*  71 */       byteBuffer.flip();
/*     */       if (aoc.kingdoms.lukasz.jakowski.Steam.Multi.VDSClient.isEnabled()) {
/*     */         SteamMultiManager.sendDataToHost(byteBuffer);
/*     */         return;
/*     */       }
/*     */       
/*  73 */       int i = SteamMultiManager.steamMatchmaking.getNumLobbyMembers(SteamMultiManager.lobbyData.lobbyID);
/*     */       
/*  75 */       for (byte b = 0; b < i; b++) {
/*  76 */         SteamID steamID = SteamMultiManager.steamMatchmaking.getLobbyMemberByIndex(SteamMultiManager.lobbyData.lobbyID, b);
/*     */         
/*  78 */         if (SteamMultiManager.steamMatchmaking.getLobbyOwner(SteamMultiManager.lobbyData.lobbyID).equals(steamID)) {
/*     */           
/*  80 */           SteamMultiManager.steamNetworking.sendP2PPacket(steamID, byteBuffer, SteamNetworking.P2PSend.Reliable, M_ReadPacket.channelMain);
/*     */           
/*     */           return;
/*     */         } 
/*     */       } 
/*  85 */     } catch (Exception exception) {
/*  86 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void readInTurnID_ToHost(ByteBuffer paramByteBuffer) {
/*     */     try {
/*  92 */       int i = paramByteBuffer.getInt();
/*  93 */       String str = M_Helper.readStringFromBuffer(paramByteBuffer);
/*  94 */       int j = paramByteBuffer.getInt();
/*     */ 
/*     */ 
/*     */       
/*  98 */       M_Players.updatePlayerTurn(str, j);
/*  99 */       if (i == Game.player.iCivID) {
/* 100 */         M_Players.syncLocalTurnRecord();
/*     */       }
/* 102 */     } catch (Exception exception) {
/* 103 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Users\PC\Downloads\multi-hotjoin-client-consent-async2.jar!\aoc\kingdoms\lukasz\jakowski\Steam\Multi\Synchronize\M_GameStateTurn.class
 * Java compiler version: 23 (67.0)
 * JD-Core Version:       1.1.3
 */
