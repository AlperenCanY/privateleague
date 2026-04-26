/*    */ package aoc.kingdoms.lukasz.menu_element.textStatic;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.map.province.ProvinceInvest;
/*    */ 
/*    */ public class TextTop_Nukes extends TextTop {
/*  8 */   public int lastValuePerMonth = -997654;
/*    */   
/*    */   public TextTop_Nukes(int imageID, String sText, String sText2, int iPosX, int iPosY) {
/* 11 */     super(imageID, sText, sText2, iPosX, iPosY);
/*    */     
/* 13 */     setText2("---");
/*    */   }
/*    */ 
/*    */   
/*    */   public String getTextToDraw() {
/* 18 */     if (this.lastValuePerMonth != Game.getCiv(Game.player.iCivID).getNukes()) {
/* 19 */       setText(CFG.getPrecision2(Game.getCiv(Game.player.iCivID).getNukes(), 1));
/* 20 */       this.lastValuePerMonth = Game.getCiv(Game.player.iCivID).getNukes();
/*    */     } 
/*    */     
/* 23 */     if ((Game.getCiv(Game.player.iCivID)).iNukesSize > 0) {
/*    */       try {
/* 25 */         if (this.lastValue != ((ProvinceInvest)(Game.getCiv(Game.player.iCivID)).nukesDaysLeft.get(0)).daysLeft / ((ProvinceInvest)(Game.getCiv(Game.player.iCivID)).nukesDaysLeft.get(0)).investTime) {
/* 26 */           setText2(CFG.getPrecision2((1.0F - ((ProvinceInvest)(Game.getCiv(Game.player.iCivID)).nukesDaysLeft.get(0)).daysLeft / ((ProvinceInvest)(Game.getCiv(Game.player.iCivID)).nukesDaysLeft.get(0)).investTime) * 100.0F, 1) + "%");
/* 27 */           this.lastValue = ((ProvinceInvest)(Game.getCiv(Game.player.iCivID)).nukesDaysLeft.get(0)).daysLeft / ((ProvinceInvest)(Game.getCiv(Game.player.iCivID)).nukesDaysLeft.get(0)).investTime;
/*    */         } 
/* 29 */       } catch (Exception ex) {
/* 30 */         CFG.exceptionStack(ex);
/*    */       }
/*    */     
/*    */     }
/* 34 */     else if (this.lastValue != 97948.25F) {
/* 35 */       setText2("---");
/* 36 */       this.lastValue = 97948.25F;
/*    */     } 
/*    */ 
/*    */     
/* 40 */     return super.getTextToDraw();
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean getIsActiveButton() {
/* 45 */     return Game.menuManager.getVisibleInGame_Nukes();
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\textStatic\TextTop_Nukes.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */