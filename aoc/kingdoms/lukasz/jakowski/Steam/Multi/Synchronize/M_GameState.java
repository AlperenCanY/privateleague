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
/*     */ import java.nio.ByteBuffer;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class M_GameState
/*     */ {
/*  19 */   public static List<Integer> channelsTurns = new ArrayList<>();
/*     */   
/*     */   public static void initChannelsTurns() {
/*  22 */     channelsTurns.clear();
/*     */     
/*  24 */     for (byte b = 1; b < M_ReadPacket.channelsNumber; b++) {
/*  25 */       channelsTurns.add(Integer.valueOf(Game_Calendar.TURN_ID));
/*     */     }
/*     */   }
/*     */   
/*     */   public static void serializeChannelsTurnID() {
/*     */     try {
/*  31 */       for (byte b = 1; b < M_ReadPacket.channelsNumber; b++) {
/*  32 */         ByteBuffer byteBuffer = ByteBuffer.allocateDirect(64);
/*     */         
/*  34 */         byteBuffer.putInt(M_MessageType.SYNC_GAME_STATE_TURN_CHANNELS.ordinal());
/*  35 */         byteBuffer.putInt(b);
/*  36 */         byteBuffer.putInt(Game_Calendar.TURN_ID);
/*     */         
/*  38 */         byteBuffer.flip();
/*     */         
/*  40 */         SteamMultiManager.sendDataToPlayers_AllChannelsTurns(byteBuffer, b);
/*     */       } 
/*  42 */     } catch (Exception exception) {
/*  43 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void readChannelsTurnID(ByteBuffer paramByteBuffer) {
/*     */     try {
/*  49 */       int i = paramByteBuffer.getInt();
/*  50 */       int j = paramByteBuffer.getInt();
/*     */       
/*  52 */       channelsTurns.set(i - 1, Integer.valueOf(j));
/*  53 */     } catch (Exception exception) {
/*  54 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static boolean allChannelsRead() {
/*  59 */     for (byte b = 0; b < channelsTurns.size(); b++) {
/*  60 */       if (Game_Calendar.TURN_ID >= ((Integer)channelsTurns.get(b)).intValue()) {
/*  61 */         return false;
/*     */       }
/*     */     } 
/*     */     
/*  65 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static void updateGameState() {
/*  71 */     if (SteamMultiManager.isHost()) {
/*  72 */       serializeGameState();
/*     */     }
/*     */   }
/*     */   
/*     */   public static void serializeGameState() {
/*     */     try {
/*  78 */       ByteBuffer byteBuffer = ByteBuffer.allocateDirect(512);
/*     */       
/*  80 */       byteBuffer.putInt(M_MessageType.SYNC_GAME_STATE.ordinal());
/*  81 */       M_Helper.putBoolean(byteBuffer, Game.gameThread.play);
/*  82 */       byteBuffer.putInt(Game.gameThread.playSpeed);
/*  83 */       byteBuffer.putInt(Game_Calendar.TURN_ID);
/*  84 */       byteBuffer.putInt(Game_Calendar.currentDay);
/*  85 */       byteBuffer.putInt(Game_Calendar.currentMonth);
/*  86 */       byteBuffer.putInt(Game_Calendar.currentYear);
/*     */       
/*  88 */       byteBuffer.flip();
/*     */       
/*  90 */       SteamMultiManager.sendDataToPlayers_GameState(byteBuffer);
/*  91 */     } catch (Exception exception) {
/*  92 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void readGameState(ByteBuffer paramByteBuffer) {
/*     */     try {
/*  98 */       boolean bool = (paramByteBuffer.get() == 1) ? true : false;
/*  99 */       int i = paramByteBuffer.getInt();
/*     */ 
/*     */       
/* 102 */       Game.gameThread.play = bool;
/* 103 */       Game.gameThread.playSpeed = i;
/*     */       
/* 105 */       int j = paramByteBuffer.getInt();
/*     */       
/* 107 */       int k = paramByteBuffer.getInt();
/* 108 */       int m = paramByteBuffer.getInt();
/* 109 */       int n = paramByteBuffer.getInt();
/*     */       
/* 111 */       Game_Calendar.TURN_ID = j;
/* 112 */       Game_Calendar.TURN_ID_HOST = j;
/* 113 */       Game_Calendar.currentDay = k;
/* 114 */       Game_Calendar.currentMonth = m;
/* 115 */       Game_Calendar.currentYear = n;
/* 116 */       Game_Calendar.updateAge(false);
/* 117 */       M_Players.seedAllPlayerTurns(j);
/* 118 */       M_Players.syncHostShadowTurn(j);
/* 119 */       M_Players.syncLocalTurnRecord();
/* 120 */       if (!SteamMultiManager.isHost()) {
/* 121 */         M_GameStateTurn.updateToHost_InTurnID();
/*     */       }
/* 123 */     } catch (Exception exception) {
/* 124 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void nonHostPlayPauseAction() {
/* 129 */     if (Game.gameThread.play) {
/* 130 */       SteamMultiManager.sendLobbyMessage_InGame(SteamMultiManager.lobbyData.lobbyID, "Request to pause the game.");
/*     */     } else {
/*     */       
/* 133 */       SteamMultiManager.sendLobbyMessage_InGame(SteamMultiManager.lobbyData.lobbyID, "Request to play the game.");
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Users\User\Desktop\privateleague\test74_multiplayer_ready_meeting_gold_20260612.jar!\aoc\kingdoms\lukasz\jakowski\Steam\Multi\Synchronize\M_GameState.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */