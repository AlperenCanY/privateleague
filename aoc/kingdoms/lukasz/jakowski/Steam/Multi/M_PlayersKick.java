/*    */ package aoc.kingdoms.lukasz.jakowski.Steam.Multi;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.menu.View;
/*    */ import com.codedisaster.steamworks.SteamID;
/*    */ import java.nio.ByteBuffer;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class M_PlayersKick
/*    */ {
/*    */   public static void serializeCommand(SteamID toPlayerID) {
/*    */     try {
/* 17 */       ByteBuffer buffer = ByteBuffer.allocateDirect(M_ReadPacket.BUFFER_SIZE_LARGE);
/*    */       
/* 19 */       buffer.putInt(M_MessageType.KICK_PLAYER.ordinal());
/*    */       
/* 21 */       M_Helper.writeStringToBuffer(buffer, M_StartGame.KICK_FROM_LOBBY);
/*    */       
/* 23 */       buffer.flip();
/* 24 */       SteamMultiManager.sendDataToPlayer_Kick(buffer, toPlayerID);
/* 25 */     } catch (Exception ex) {
/* 26 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */   
/*    */   public static void readCommand(ByteBuffer buffer) {
/*    */     try {
/* 32 */       String message = M_Helper.readStringFromBuffer(buffer);
/*    */       
/* 34 */       if (M_StartGame.KICK_FROM_LOBBY.equals(message)) {
/* 35 */         if (VDSClient.isEnabled()) {
/*    */           VDSClient.leaveLobby();
/*    */         } else {
/*    */           SteamMultiManager.steamMatchmaking.leaveLobby(SteamMultiManager.lobbyData.lobbyID);
/*    */         }
/*    */         if (SteamMultiManager.lobbyData != null) {
/*    */           SteamMultiManager.lobbyData.gameStarted = false;
/*    */         }
/*    */         try {
/*    */           Game.gameThread.play = false;
/*    */         } catch (Exception ignored) {}
/* 36 */         Game.menuManager.setViewID(View.MULTIPLAYER);
/*    */       } 
/* 38 */     } catch (Exception ex) {
/* 39 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Users\PC\Downloads\multi-hotjoin-client-consent-async2.jar!\aoc\kingdoms\lukasz\jakowski\Steam\Multi\M_PlayersKick.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */
