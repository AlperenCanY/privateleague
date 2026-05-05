/*    */ package aoc.kingdoms.lukasz.jakowski.GameThreads;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.HotJoin.HotJoinManager;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_ReadPacket;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.SteamMultiManager;
/*    */ 
/*    */ public class GameThread_Multi_Default
/*    */   extends Thread {
/* 11 */   public static int MULTI_SLEEP = 5;
/*    */   public static long calculationsTime;
/*    */   
/*    */   public void run() {
/* 15 */     while (Game.gameThread.running) {
/*    */       try {
/* 17 */         calculationsTime = System.currentTimeMillis();
/*    */         
/* 19 */         if (Game.menuManager.getInGame() || Game.menuManager.getInMultiLobby() || Game.menuManager.getInGameLegacies()) {
/* 20 */           HotJoinManager.update();
/*    */           try {
/* 22 */             SteamMultiManager.updateLobbyData();
/* 23 */           } catch (Exception exception) {
/* 24 */             CFG.exceptionStack(exception);
/*    */           } 
/*    */           
/*    */           try {
/* 28 */             M_ReadPacket.processIncomingP2PPacket(M_ReadPacket.BUFFER_SIZE_GAME_STATE, M_ReadPacket.channelGameState);
/* 29 */           } catch (Exception exception) {
/* 30 */             CFG.exceptionStack(exception);
/*    */           } 
/*    */           
/*    */           try {
/* 34 */             M_ReadPacket.processIncomingP2PPacket(M_ReadPacket.BUFFER_SIZE, M_ReadPacket.channelMain);
/* 35 */           } catch (Exception exception) {
/* 36 */             CFG.exceptionStack(exception);
/*    */           } 
/*    */         } 
/*    */         
/*    */         try {
/* 41 */           Thread.sleep(Math.max(2L, MULTI_SLEEP - System.currentTimeMillis() - calculationsTime));
/* 42 */         } catch (InterruptedException interruptedException) {}
/*    */       
/*    */       }
/* 45 */       catch (Exception exception) {
/* 46 */         CFG.exceptionStack(exception);
/*    */       } 
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Users\PC\Downloads\Test16.jar!\aoc\kingdoms\lukasz\jakowski\GameThreads\GameThread_Multi_Default.class
 * Java compiler version: 26 (70.0)
 * JD-Core Version:       1.1.3
 */