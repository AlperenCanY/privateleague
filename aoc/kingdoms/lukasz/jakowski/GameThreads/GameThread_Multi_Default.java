/*    */ package aoc.kingdoms.lukasz.jakowski.GameThreads;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_ReadPacket;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.SteamMultiManager;
/*    */ 
/*    */ public class GameThread_Multi_Default
/*    */   extends Thread {
/* 10 */   public static int MULTI_SLEEP = 5;
/*    */   public static long calculationsTime;
/*    */   
/*    */   public void run() {
/* 14 */     while (Game.gameThread.running) {
/*    */       try {
/* 16 */         calculationsTime = System.currentTimeMillis();
/*    */         
/* 18 */         if (Game.menuManager.getInGame() || Game.menuManager.getInMultiLobby() || Game.menuManager.getInGameLegacies()) {
/*    */           try {
/* 20 */             SteamMultiManager.updateLobbyData();
/* 21 */           } catch (Exception ex) {
/* 22 */             CFG.exceptionStack(ex);
/*    */           } 
/*    */           
/*    */           try {
/* 26 */             M_ReadPacket.processIncomingP2PPacket(M_ReadPacket.BUFFER_SIZE_GAME_STATE, M_ReadPacket.channelGameState);
/* 27 */           } catch (Exception ex) {
/* 28 */             CFG.exceptionStack(ex);
/*    */           } 
/*    */           
/*    */           try {
/* 32 */             M_ReadPacket.processIncomingP2PPacket(M_ReadPacket.BUFFER_SIZE, M_ReadPacket.channelMain);
/* 33 */           } catch (Exception ex) {
/* 34 */             CFG.exceptionStack(ex);
/*    */           } 
/*    */         } 
/*    */         
/*    */         try {
/* 39 */           Thread.sleep(Math.max(2L, MULTI_SLEEP - (System.currentTimeMillis() - calculationsTime)));
/* 40 */         } catch (InterruptedException interruptedException) {}
/*    */       
/*    */       }
/* 43 */       catch (Exception ex) {
/* 44 */         CFG.exceptionStack(ex);
/*    */       } 
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi.jar!\aoc\kingdoms\lukasz\jakowski\GameThreads\GameThread_Multi_Default.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */
