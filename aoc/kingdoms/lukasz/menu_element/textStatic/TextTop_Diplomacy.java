/*    */ package aoc.kingdoms.lukasz.menu_element.textStatic;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ 
/*    */ public class TextTop_Diplomacy
/*    */   extends TextTop {
/*  8 */   public float lastValuePerMonth = -997654.3F;
/*    */   
/*    */   public TextTop_Diplomacy(int imageID, String sText, String sText2, int iPosX, int iPosY) {
/* 11 */     super(imageID, sText, sText2, iPosX, iPosY);
/*    */   }
/*    */ 
/*    */   
/*    */   public String getTextToDraw() {
/* 16 */     if (this.lastValue != (Game.getCiv(Game.player.iCivID)).fDiplomacy) {
/* 17 */       if ((Game.getCiv(Game.player.iCivID)).fDiplomacy >= 10000.0F) {
/* 18 */         setText("" + CFG.getShortNumber((int)Math.floor((Game.getCiv(Game.player.iCivID)).fDiplomacy)));
/*    */       }
/*    */       else {
/*    */         
/* 22 */         setText(CFG.getPrecision2((Game.getCiv(Game.player.iCivID)).fDiplomacy, ((Game.getCiv(Game.player.iCivID)).fDiplomacy < 100.0F) ? (((Game.getCiv(Game.player.iCivID)).fDiplomacy < 10.0F) ? 10 : 10) : 1));
/*    */       } 
/*    */       
/* 25 */       this.lastValue = (Game.getCiv(Game.player.iCivID)).fDiplomacy;
/*    */     } 
/*    */     
/* 28 */     if (this.lastValuePerMonth != Game.getCiv(Game.player.iCivID).getDiplomacyPerMonth()) {
/* 29 */       this.lastValuePerMonth = Game.getCiv(Game.player.iCivID).getDiplomacyPerMonth();
/* 30 */       setText2(((this.lastValuePerMonth > 0.0F) ? "+" : "") + CFG.getPrecision2(this.lastValuePerMonth, (this.lastValuePerMonth < 100.0F) ? ((this.lastValuePerMonth < 10.0F) ? 100 : 10) : 1));
/*    */     } 
/*    */     
/* 33 */     return super.getTextToDraw();
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean getIsActiveButton() {
/* 38 */     return Game.menuManager.getVisibleInGame_Civ();
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\textStatic\TextTop_Diplomacy.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */