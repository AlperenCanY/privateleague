/*    */ package aoc.kingdoms.lukasz.map.province.animation;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ 
/*    */ public class ProvinceAnimation
/*    */ {
/*  7 */   public final int START_PROVINCE_ALPHA = 30;
/*  8 */   public final int START_PROVINCE_BORDER_ALPHA = 255;
/*    */   
/* 10 */   public final int TIME_UPDATE = 45;
/*    */ 
/*    */ 
/*    */   
/* 14 */   public long lTime = 0L;
/* 15 */   public float fAlpha = 30.0F;
/*    */   public int iColorStepID;
/* 17 */   public int iStepID = 0;
/*    */ 
/*    */   
/*    */   public boolean backAnimation = false;
/*    */   
/* 22 */   public long lTimeBorder = 0L;
/* 23 */   public int iStepIDBorder = 0;
/*    */   
/* 25 */   public int iBorderAlpha = 255;
/*    */   
/*    */   public boolean backAnimationBorder = false;
/*    */ 
/*    */   
/*    */   public final void update() {
/* 31 */     if (this.lTime < CFG.currentTimeMillis - 45L) {
/* 32 */       this.iStepID++;
/* 33 */       if (this.backAnimation) {
/* 34 */         this.fAlpha += 1.25F;
/* 35 */         this.iBorderAlpha += 6;
/* 36 */         this.iColorStepID--;
/*    */       } else {
/* 38 */         this.fAlpha -= 1.25F;
/* 39 */         this.iBorderAlpha -= 6;
/* 40 */         this.iColorStepID++;
/*    */       } 
/*    */       
/* 43 */       this.lTime = CFG.currentTimeMillis;
/*    */       
/* 45 */       if (this.iStepID == 20) {
/* 46 */         if (this.backAnimation) {
/* 47 */           this.fAlpha = 30.0F;
/* 48 */           this.iBorderAlpha = 255;
/*    */         } 
/* 50 */         this.iStepID = 0;
/* 51 */         this.backAnimation = !this.backAnimation;
/* 52 */         this.backAnimationBorder = !this.backAnimationBorder;
/*    */         
/* 54 */         this.lTime += this.backAnimation ? 450L : 600L;
/*    */       } 
/*    */     } 
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public final void resetAnimationData() {
/* 62 */     this.lTime = 0L;
/* 63 */     this.fAlpha = 30.0F;
/* 64 */     this.iStepID = 0;
/* 65 */     this.backAnimation = false;
/*    */     
/* 67 */     this.iColorStepID = 0;
/*    */     
/* 69 */     this.lTimeBorder = CFG.currentTimeMillis + 200L;
/* 70 */     this.iStepIDBorder = 0;
/* 71 */     this.iBorderAlpha = 255;
/* 72 */     this.backAnimationBorder = false;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public final float getAlpha() {
/* 78 */     return this.fAlpha;
/*    */   }
/*    */   
/*    */   public final int getBorderAlpha() {
/* 82 */     return this.iBorderAlpha;
/*    */   }
/*    */   
/*    */   public final boolean getBackAnimation() {
/* 86 */     return this.backAnimation;
/*    */   }
/*    */   
/*    */   public final int getStepID() {
/* 90 */     return this.iStepID;
/*    */   }
/*    */   
/*    */   public final int getColorStepID() {
/* 94 */     return this.iColorStepID;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\map\province\animation\ProvinceAnimation.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */