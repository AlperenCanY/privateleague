/*    */ package aoc.kingdoms.lukasz.jakowski.GameThreads;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_ReadPacket;
/*    */ 
/*    */ public class GameThread_Multi_Large
/*    */   extends Thread {
/*  9 */   public static int MULTI_SLEEP = 4;
/*    */   public static long calculationsTime;
/*    */   
/*    */   public void run() {
/* 13 */     while (Game.gameThread.running) {
/*    */       try {
/* 15 */         calculationsTime = System.currentTimeMillis();
/*    */         
/* 17 */         if (Game.menuManager.getInGame() || Game.menuManager.getInMultiLobby() || Game.menuManager.getInGameLegacies()) {
/*    */           try {
/* 19 */             M_ReadPacket.processIncomingP2PPacket(M_ReadPacket.BUFFER_SIZE_LARGE, M_ReadPacket.channelLarge);
/* 20 */           } catch (Exception exception) {
/* 21 */             CFG.exceptionStack(exception);
/*    */           } 
/*    */         }
/*    */         
/*    */         try {
/* 26 */           Thread.sleep(Math.max(2L, MULTI_SLEEP - System.currentTimeMillis() - calculationsTime));
/* 27 */         } catch (InterruptedException interruptedException) {}
/*    */       
/*    */       }
/* 30 */       catch (Exception exception) {
/* 31 */         CFG.exceptionStack(exception);
/*    */       } 
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\GameThreads\GameThread_Multi_Large.class
 * Java compiler version: 23 (67.0)
 * JD-Core Version:       1.1.3
 */