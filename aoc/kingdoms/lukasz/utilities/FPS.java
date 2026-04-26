/*    */ package aoc.kingdoms.lukasz.utilities;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*    */ import com.badlogic.gdx.graphics.Color;
/*    */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*    */ 
/*    */ 
/*    */ public class FPS
/*    */ {
/*    */   public long lTimeFPS;
/* 13 */   public int iFPS_Counter = 0;
/*    */   
/* 15 */   public int iNumOfFPS = 60;
/*    */   
/*    */   public static final int MIN_NUM_OF_FPS = 22;
/*    */   public static boolean drawFPS = false;
/*    */   
/*    */   public void countFPS() {
/* 21 */     this.iFPS_Counter++;
/*    */     
/* 23 */     if (CFG.currentTimeMillis > this.lTimeFPS + 1000L) {
/* 24 */       this.lTimeFPS = CFG.currentTimeMillis;
/* 25 */       this.iNumOfFPS = this.iFPS_Counter;
/* 26 */       this.iFPS_Counter = 0;
/*    */     } 
/*    */   }
/*    */   
/*    */   public final void drawFPS(SpriteBatch oSB) {
/* 31 */     if (drawFPS || Game.menuManager.getInSettingsMenu())
/*    */     {
/*    */ 
/*    */       
/* 35 */       Renderer.drawText(oSB, "" + this.iNumOfFPS, CFG.PADDING, CFG.PADDING, new Color(1.0F, 1.0F, 1.0F, 0.3F));
/*    */     }
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukas\\utilities\FPS.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */