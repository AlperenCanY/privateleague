/*    */ package aoc.kingdoms.lukasz.map.province.animation;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ 
/*    */ public class ProvinceAnimationHover
/*    */ {
/*  7 */   public final int START_ALPHA = 255;
/*  8 */   public final int TIME_UPDATE = 40;
/*    */ 
/*    */ 
/*    */   
/* 12 */   public long lTime = 0L;
/* 13 */   public float fAlpha = 255.0F;
/*    */   public int iColorStepID;
/* 15 */   public int iStepID = 0;
/*    */   
/*    */   public boolean backAnimation = false;
/*    */ 
/*    */   
/*    */   public final void update() {
/* 21 */     if (this.lTime < CFG.currentTimeMillis - 40L) {
/* 22 */       this.iStepID++;
/* 23 */       if (this.backAnimation) {
/* 24 */         this.fAlpha += 6.5F;
/* 25 */         this.iColorStepID--;
/*    */       } else {
/*    */         
/* 28 */         this.fAlpha -= 6.5F;
/* 29 */         this.iColorStepID++;
/*    */       } 
/*    */       
/* 32 */       this.lTime = CFG.currentTimeMillis;
/*    */       
/* 34 */       if (this.iStepID == 12) {
/* 35 */         if (this.backAnimation) {
/* 36 */           this.fAlpha = 255.0F;
/*    */         }
/* 38 */         this.iStepID = 0;
/* 39 */         this.backAnimation = !this.backAnimation;
/*    */       } 
/*    */     } 
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public final void resetAnimationData() {
/* 49 */     this.lTime = 0L;
/* 50 */     this.fAlpha = 255.0F;
/* 51 */     this.iStepID = 0;
/* 52 */     this.backAnimation = false;
/*    */     
/* 54 */     this.iColorStepID = 0;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public final float getAlpha() {
/* 60 */     return this.fAlpha;
/*    */   }
/*    */   
/*    */   public final boolean getBackAnimation() {
/* 64 */     return this.backAnimation;
/*    */   }
/*    */   
/*    */   public final int getStepID() {
/* 68 */     return this.iStepID;
/*    */   }
/*    */   
/*    */   public final int getColorStepID() {
/* 72 */     return this.iColorStepID;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\map\province\animation\ProvinceAnimationHover.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */