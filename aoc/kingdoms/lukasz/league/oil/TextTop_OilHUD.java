/*    */ package aoc.kingdoms.lukasz.league.oil;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.menu_element.textStatic.TextTop_Oil;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ 
/*    */ public class TextTop_OilHUD extends TextTop_Oil {
/*    */   public TextTop_OilHUD() {
/*  9 */     super(Images.goods, "", "", 0, CFG.PADDING);
/*    */   }
/*    */   
/*    */   public int getPosX() {
/* 13 */     return Math.max(CFG.PADDING * 2, CFG.GAME_WIDTH / 2 - getWidth() / 2);
/*    */   }
/*    */   
/*    */   public boolean getClickable() {
/* 17 */     return false;
/*    */   }
/*    */   
/*    */   public void buildElementHover() {
/* 21 */     this.menuElementHover = null;
/*    */   }
/*    */ }


/* Location:              C:\Users\PC\Downloads\multi-hotjoin-client-consent-async2.jar!\aoc\kingdoms\lukasz\league\oil\TextTop_OilHUD.class
 * Java compiler version: 23 (67.0)
 * JD-Core Version:       1.1.3
 */