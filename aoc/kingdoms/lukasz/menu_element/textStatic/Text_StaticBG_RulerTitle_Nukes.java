/*    */ package aoc.kingdoms.lukasz.menu_element.textStatic;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ 
/*    */ public class Text_StaticBG_RulerTitle_Nukes
/*    */   extends Text_StaticBG_RulerTitle {
/*  8 */   public int lastValue = -975124;
/*    */   
/*    */   public Text_StaticBG_RulerTitle_Nukes(String sText, int iPosX, int iPosY, int iWidth, int iHeight) {
/* 11 */     super(sText, iPosX, iPosY, iWidth, iHeight);
/*    */   }
/*    */ 
/*    */   
/*    */   public String getTextToDraw() {
/* 16 */     if (this.lastValue != Game.getCiv(Game.player.iCivID).getNukes()) {
/* 17 */       setText(Game.lang.get("AtomicBombs") + ": " + CFG.getPrecision2(Game.getCiv(Game.player.iCivID).getNukes(), 1));
/* 18 */       this.lastValue = Game.getCiv(Game.player.iCivID).getNukes();
/*    */     } 
/*    */     
/* 21 */     return super.getTextToDraw();
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\textStatic\Text_StaticBG_RulerTitle_Nukes.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */