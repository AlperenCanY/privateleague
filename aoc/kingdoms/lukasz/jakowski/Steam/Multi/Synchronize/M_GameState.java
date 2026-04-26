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
/*     */ import java.nio.ByteBuffer;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class M_GameState
/*     */ {
/*  18 */   public static List<Integer> channelsTurns = new ArrayList<>();
/*     */   
/*     */   public static void initChannelsTurns() {
/*  21 */     channelsTurns.clear();
/*     */     
/*  23 */     for (int i = 1; i < M_ReadPacket.channelsNumber; i++) {
/*  24 */       channelsTurns.add(Integer.valueOf(Game_Calendar.TURN_ID));
/*     */     }
/*     */   }
/*     */   
/*     */   public static void serializeChannelsTurnID() {
/*     */     try {
/*  30 */       for (int i = 1; i < M_ReadPacket.channelsNumber; i++) {
/*  31 */         ByteBuffer buffer = ByteBuffer.allocateDirect(64);
/*     */         
/*  33 */         buffer.putInt(M_MessageType.SYNC_GAME_STATE_TURN_CHANNELS.ordinal());
/*  34 */         buffer.putInt(i);
/*  35 */         buffer.putInt(Game_Calendar.TURN_ID);
/*     */         
/*  37 */         buffer.flip();
/*     */         
/*  39 */         SteamMultiManager.sendDataToPlayers_AllChannelsTurns(buffer, i);
/*     */       } 
/*  41 */     } catch (Exception ex) {
/*  42 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void readChannelsTurnID(ByteBuffer buffer) {
/*     */     try {
/*  48 */       int channelID = buffer.getInt();
/*  49 */       int turnID = buffer.getInt();
/*     */       
/*  51 */       channelsTurns.set(channelID - 1, Integer.valueOf(turnID));
/*  52 */     } catch (Exception ex) {
/*  53 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static boolean allChannelsRead() {
/*  58 */     for (int i = 0; i < channelsTurns.size(); i++) {
/*  59 */       if (Game_Calendar.TURN_ID >= ((Integer)channelsTurns.get(i)).intValue()) {
/*  60 */         return false;
/*     */       }
/*     */     } 
/*     */     
/*  64 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static void updateGameState() {
/*  70 */     if (SteamMultiManager.isHost()) {
/*  71 */       serializeGameState();
/*     */     }
/*     */   }
/*     */   
/*     */   public static void serializeGameState() {
/*     */     try {
/*  77 */       ByteBuffer buffer = ByteBuffer.allocateDirect(512);
/*     */       
/*  79 */       buffer.putInt(M_MessageType.SYNC_GAME_STATE.ordinal());
/*  80 */       M_Helper.putBoolean(buffer, Game.gameThread.play);
/*  81 */       buffer.putInt(Game.gameThread.playSpeed);
/*  82 */       buffer.putInt(Game_Calendar.TURN_ID);
/*  83 */       buffer.putInt(Game_Calendar.currentDay);
/*  84 */       buffer.putInt(Game_Calendar.currentMonth);
/*  85 */       buffer.putInt(Game_Calendar.currentYear);
/*     */       
/*  87 */       buffer.flip();
/*     */       
/*  89 */       SteamMultiManager.sendDataToPlayers_GameState(buffer);
/*  90 */     } catch (Exception ex) {
/*  91 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void readGameState(ByteBuffer buffer) {
/*     */     try {
/*  97 */       boolean isRunning = (buffer.get() == 1);
/*  98 */       int speed = buffer.getInt();
/*     */ 
/*     */       
/* 101 */       Game.gameThread.play = isRunning;
/* 102 */       Game.gameThread.playSpeed = speed;
/*     */       
/* 104 */       int turnID = buffer.getInt();
/*     */       
/* 106 */       buffer.getInt();
/* 107 */       buffer.getInt();
/* 108 */       buffer.getInt();
/*     */       
/* 110 */       Game_Calendar.TURN_ID_HOST = turnID;
/* 111 */       syncHostPlayerTurnID(turnID);
/* 112 */     } catch (Exception ex) {
/* 113 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void syncHostPlayerTurnID(int turnID) {
/*     */     try {
/* 118 */       if (SteamMultiManager.lobbyData == null || SteamMultiManager.lobbyData.lobbyID == null) {
/*     */         return;
/*     */       }
/* 121 */       SteamID hostID = SteamMultiManager.steamMatchmaking.getLobbyOwner(SteamMultiManager.lobbyData.lobbyID);
/* 122 */       for (int i = 0; i < M_Players.players.size(); i++) {
/* 123 */         if (((M_Players.PlayerCiv)M_Players.players.get(i)).playerID.equals(hostID)) {
/* 124 */           ((M_Players.PlayerCiv)M_Players.players.get(i)).inTurnID = turnID;
/*     */           return;
/*     */         } 
/*     */       } 
/* 128 */     } catch (Exception ex) {
/* 129 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void nonHostPlayPauseAction() {
/* 115 */     if (Game.gameThread.play) {
/* 116 */       SteamMultiManager.sendLobbyMessage_InGame(SteamMultiManager.lobbyData.lobbyID, "Request to pause the game.");
/*     */     } else {
/*     */       
/* 119 */       SteamMultiManager.sendLobbyMessage_InGame(SteamMultiManager.lobbyData.lobbyID, "Request to play the game.");
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\Steam\Multi\Synchronize\M_GameState.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */
