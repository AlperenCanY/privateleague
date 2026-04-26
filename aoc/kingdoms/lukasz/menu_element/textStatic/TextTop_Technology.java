/*    */ package aoc.kingdoms.lukasz.menu_element.textStatic;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ 
/*    */ public class TextTop_Technology
/*    */   extends TextTop {
/*  8 */   public float lastValue = -997654.3F;
/*  9 */   public float lastValueResearch = -997654.3F;
/*    */   
/*    */   public TextTop_Technology(int imageID, String sText, String sText2, int iPosX, int iPosY) {
/* 12 */     super(imageID, sText, sText2, iPosX, iPosY);
/*    */   }
/*    */ 
/*    */   
/*    */   public String getTextToDraw() {
/* 17 */     if (Game.getCiv(Game.player.iCivID).getActiveTechResearch() < 0) {
/* 18 */       if (this.lastValue != -997652.3F) {
/* 19 */         setText("---");
/* 20 */         this.lastValue = 997652.3F;
/*    */       }
/*    */     
/*    */     }
/* 24 */     else if (this.lastValue != Game.getCiv(Game.player.iCivID).getResearchProgress(Game.getCiv(Game.player.iCivID).getActiveTechResearch())) {
/* 25 */       setText("" + CFG.getPrecision2(Game.getCiv(Game.player.iCivID).getResearchProgress(Game.getCiv(Game.player.iCivID).getActiveTechResearch()) * 100.0F, 1) + "%");
/* 26 */       this.lastValue = Game.getCiv(Game.player.iCivID).getResearchProgress(Game.getCiv(Game.player.iCivID).getActiveTechResearch());
/*    */     } 
/*    */ 
/*    */     
/* 30 */     if (this.lastValueResearch != (Game.getCiv(Game.player.iCivID)).fResearchPerMonth) {
/* 31 */       setText2((((Game.getCiv(Game.player.iCivID)).fResearchPerMonth > 0.0F) ? "+" : "") + CFG.getPrecision2((Game.getCiv(Game.player.iCivID)).fResearchPerMonth, ((Game.getCiv(Game.player.iCivID)).fResearchPerMonth < 100.0F) ? (((Game.getCiv(Game.player.iCivID)).fResearchPerMonth < 10.0F) ? 100 : 10) : 1));
/* 32 */       this.lastValueResearch = (Game.getCiv(Game.player.iCivID)).fResearchPerMonth;
/*    */     } 
/*    */     
/* 35 */     return super.getTextToDraw();
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean getIsActiveButton() {
/* 40 */     return Game.menuManager.getVisibleInGame_TechnologyChoose();
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\textStatic\TextTop_Technology.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */