/*    */ package aoc.kingdoms.lukasz.map.map;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.map.province.Province;
/*    */ import aoc.kingdoms.lukasz.map.province.ProvinceDraw;
/*    */ import com.badlogic.gdx.graphics.Color;
/*    */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*    */ 
/*    */ public final class HappinessMapView implements ProvinceDraw.DrawProvinces {
/* 11 */   private static final HappinessMapView INSTANCE = new HappinessMapView();
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static void enable() {
/* 17 */     ProvinceDraw.drawProvinces = INSTANCE;
/*    */   }
/*    */ 
/*    */   
/*    */   public void draw(SpriteBatch paramSpriteBatch) {
/*    */     try {
/* 23 */       ProvinceDraw.drawProvinces_Standard_InvasionArmy(paramSpriteBatch);
/* 24 */       ProvinceDraw.drawWastelandProvinces(paramSpriteBatch);
/* 25 */       drawVisibleProvinces(paramSpriteBatch, ProvinceDraw.getProvinceAlpha() * MapModeManager.fAlphaAnimation);
/* 26 */       ProvinceDraw.drawOccupiedProvinces(paramSpriteBatch);
/*    */     }
/* 28 */     catch (Exception exception) {
/* 29 */       CFG.exceptionStack(exception);
/*    */     } 
/*    */     
/* 32 */     ProvinceDraw.drawProvinces_Standard_RegroupArmy(paramSpriteBatch);
/*    */   }
/*    */   private static void drawVisibleProvinces(SpriteBatch paramSpriteBatch, float paramFloat) {
/*    */     byte b;
/* 36 */     for (b = 0; b < Game.NUM_OF_PROVINCES_IN_VIEW; b++) {
/* 37 */       drawProvince(paramSpriteBatch, Game.getProvinceInViewID(b), paramFloat);
/*    */     }
/* 39 */     for (b = 0; b < Game.NUM_OF_EXTRA_PROVINCES_IN_VIEW; b++) {
/* 40 */       drawProvince(paramSpriteBatch, Game.getExtraProvinceInViewID(b), paramFloat);
/*    */     }
/*    */   }
/*    */   
/*    */   private static void drawProvince(SpriteBatch paramSpriteBatch, int paramInt, float paramFloat) {
/* 45 */     Province province = Game.getProvince(paramInt);
/* 46 */     if (province.getCivID() > 0 && province.getDrawProvince()) {
/* 47 */       paramSpriteBatch.setColor(getHappinessColor(province, paramFloat));
/* 48 */       province.drawLandProvince(paramSpriteBatch);
/*    */     } 
/*    */   }
/*    */   
/*    */   private static Color getHappinessColor(Province paramProvince, float paramFloat) {
/* 53 */     float f2, f3, f1 = 100.0F - paramProvince.getRevulutionaryRisk();
/* 54 */     f1 = Math.max(0.0F, Math.min(100.0F, f1));
/*    */ 
/*    */ 
/*    */     
/* 58 */     if (f1 >= 50.0F) {
/* 59 */       float f = (f1 - 50.0F) / 50.0F;
/* 60 */       f2 = 1.0F - f;
/* 61 */       f3 = 0.55F + 0.25F * f;
/*    */     } else {
/*    */       
/* 64 */       float f = f1 / 50.0F;
/* 65 */       f2 = 0.85F + 0.15F * f;
/* 66 */       f3 = 0.55F * f;
/*    */     } 
/*    */     
/* 69 */     return new Color(f2, f3, 0.0F, paramFloat);
/*    */   }
/*    */ }


/* Location:              C:\Users\User\Desktop\privateleague\test74_multiplayer_ready_meeting_gold_20260612.jar!\aoc\kingdoms\lukasz\map\map\HappinessMapView.class
 * Java compiler version: 26 (70.0)
 * JD-Core Version:       1.1.3
 */