/*    */ package aoc.kingdoms.lukasz.menu_element.textStatic;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ 
/*    */ public class TextTop_Legacy
/*    */   extends TextTop {
/*  8 */   public float lastValuePerMonth = -997654.3F;
/*    */   
/*    */   public TextTop_Legacy(int imageID, String sText, String sText2, int iPosX, int iPosY) {
/* 11 */     super(imageID, sText, sText2, iPosX, iPosY);
/*    */   }
/*    */ 
/*    */   
/*    */   public String getTextToDraw() {
/* 16 */     if (this.lastValue != (Game.getCiv(Game.player.iCivID)).fLegacy) {
/* 17 */       if ((Game.getCiv(Game.player.iCivID)).fLegacy >= 10000.0F) {
/* 18 */         setText("" + CFG.getShortNumber((int)Math.floor((Game.getCiv(Game.player.iCivID)).fLegacy)));
/*    */       } else {
/*    */         
/* 21 */         setText(CFG.getPrecision2((Game.getCiv(Game.player.iCivID)).fLegacy, ((Game.getCiv(Game.player.iCivID)).fLegacy < 100.0F) ? (((Game.getCiv(Game.player.iCivID)).fLegacy < 10.0F) ? 10 : 10) : 1));
/*    */       } 
/*    */       
/* 24 */       this.lastValue = (Game.getCiv(Game.player.iCivID)).fLegacy;
/*    */     } 
/*    */     
/* 27 */     if (this.lastValuePerMonth != Game.getCiv(Game.player.iCivID).getLegacyPerMonth()) {
/* 28 */       this.lastValuePerMonth = Game.getCiv(Game.player.iCivID).getLegacyPerMonth();
/* 29 */       setText2(((this.lastValuePerMonth > 0.0F) ? "+" : "") + CFG.getPrecision2(this.lastValuePerMonth, (this.lastValuePerMonth < 100.0F) ? ((this.lastValuePerMonth < 10.0F) ? 100 : 10) : 1));
/*    */     } 
/*    */     
/* 32 */     return super.getTextToDraw();
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\textStatic\TextTop_Legacy.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */