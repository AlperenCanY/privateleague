/*    */ package aoc.kingdoms.lukasz.jakowski.GameThreads;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*    */ import java.util.concurrent.ConcurrentLinkedDeque;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class GameThread_Update
/*    */   extends Thread
/*    */ {
/*    */   public boolean running = true;
/* 18 */   private ConcurrentLinkedDeque<Game.SimpleTask> simpleTasks = new ConcurrentLinkedDeque<>();
/*    */   
/*    */   public final void updateSimpleTask() {
/*    */     try {
/* 22 */       for (int i = this.simpleTasks.size() - 1; i >= 0; i--) {
/*    */         try {
/* 24 */           ((Game.SimpleTask)this.simpleTasks.remove()).update();
/* 25 */         } catch (Exception ex) {
/* 26 */           CFG.exceptionStack(ex);
/*    */         } 
/*    */       } 
/* 29 */     } catch (Exception ex) {
/* 30 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */   
/*    */   public final void addSimpleTask(Game.SimpleTask nSimpleTask) {
/* 35 */     if (this.simpleTasks.contains(nSimpleTask)) {
/*    */       return;
/*    */     }
/*    */     
/* 39 */     this.simpleTasks.add(nSimpleTask);
/*    */   }
/*    */   
/*    */   public final void addSimpleTask_First(Game.SimpleTask nSimpleTask) {
/* 43 */     if (this.simpleTasks.contains(nSimpleTask)) {
/*    */       return;
/*    */     }
/*    */     
/* 47 */     this.simpleTasks.addFirst(nSimpleTask);
/*    */   }
/*    */   
/*    */   public void clearData() {
/* 51 */     this.simpleTasks.clear();
/* 52 */     this.iLastUpdateTurnID = 0;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/* 57 */   public int iLastUpdateTurnID = -1;
/*    */   
/*    */   public long timeSleep;
/*    */   
/*    */   public void run() {
/* 62 */     while (this.running) {
/*    */       try {
/*    */         try {
/* 65 */           this.timeSleep = System.currentTimeMillis();
/*    */           
/* 67 */           Game.updateGame();
/*    */           
/* 69 */           updateSimpleTask();
/*    */           
/* 71 */           if ((Game.menuManager.getInGame() || Game.menuManager.getInGameLegacies()) && 
/* 72 */             Game_Calendar.TURN_ID != this.iLastUpdateTurnID) {
/*    */             try {
/* 74 */               if (Game_Calendar.TURN_ID % GameValues.gameUpdate.GAME_UPDATE_CURRENT_SITUATION_EVERY_X_DAYS == 0) {
/* 75 */                 Game.player.currSituation.updateCurrentSituation();
/*    */               }
/*    */               
/* 78 */               Game.player.updateNotifications();
/* 79 */               Game.player.updateMessages();
/* 80 */             } catch (Exception ex) {
/* 81 */               CFG.exceptionStack(ex);
/*    */             } 
/*    */             
/* 84 */             this.iLastUpdateTurnID = Game_Calendar.TURN_ID;
/*    */           }
/*    */         
/* 87 */         } catch (Exception ex) {
/* 88 */           CFG.exceptionStack(ex);
/*    */         } 
/*    */         
/*    */         try {
/* 92 */           Thread.sleep(Math.max(1L, 15L - (System.currentTimeMillis() - this.timeSleep)));
/* 93 */         } catch (InterruptedException interruptedException) {}
/*    */       
/*    */       }
/* 96 */       catch (Exception ex) {
/* 97 */         CFG.exceptionStack(ex);
/*    */       } 
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi.jar!\aoc\kingdoms\lukasz\jakowski\GameThreads\GameThread_Update.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */
