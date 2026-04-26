/*    */ package aoc.kingdoms.lukasz.menu_element.textStatic;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ 
/*    */ public class TextTop_Manpower
/*    */   extends TextTop {
/*  8 */   public double lastValuePerMonth = -997654.3125D;
/*  9 */   public double lastValueDouble = -997654.3125D;
/*    */   
/*    */   public TextTop_Manpower(int imageID, String sText, String sText2, int iPosX, int iPosY) {
/* 12 */     super(imageID, sText, sText2, iPosX, iPosY);
/*    */   }
/*    */ 
/*    */   
/*    */   public String getTextToDraw() {
/* 17 */     if (this.lastValuePerMonth != (Game.getCiv(Game.player.iCivID)).fManpowerPerMonth) {
/* 18 */       if ((Game.getCiv(Game.player.iCivID)).fManpowerPerMonth < 10.0D) {
/* 19 */         setText2("+" + CFG.getPrecision2((Game.getCiv(Game.player.iCivID)).fManpowerPerMonth, 100));
/*    */       }
/* 21 */       else if ((Game.getCiv(Game.player.iCivID)).fManpowerPerMonth < 100.0D) {
/* 22 */         setText2("+" + CFG.getPrecision2((Game.getCiv(Game.player.iCivID)).fManpowerPerMonth, 10));
/*    */       }
/* 24 */       else if ((Game.getCiv(Game.player.iCivID)).fManpowerPerMonth > 10000.0D) {
/* 25 */         setText2("+" + CFG.getShortNumber((int)(Game.getCiv(Game.player.iCivID)).fManpowerPerMonth));
/*    */       } else {
/*    */         
/* 28 */         setText2("+" + CFG.getPrecision2((Game.getCiv(Game.player.iCivID)).fManpowerPerMonth, 1));
/*    */       } 
/*    */       
/* 31 */       this.lastValuePerMonth = (Game.getCiv(Game.player.iCivID)).fManpowerPerMonth;
/*    */     } 
/*    */     
/* 34 */     if (this.lastValueDouble != (Game.getCiv(Game.player.iCivID)).fManpower) {
/* 35 */       if ((Game.getCiv(Game.player.iCivID)).fManpower >= 10000.0D) {
/* 36 */         setText("" + CFG.getShortNumber((int)Math.floor((Game.getCiv(Game.player.iCivID)).fManpower)));
/*    */       } else {
/*    */         
/* 39 */         setText("" + (int)Math.floor((Game.getCiv(Game.player.iCivID)).fManpower));
/*    */       } 
/*    */       
/* 42 */       if ((Game.getCiv(Game.player.iCivID)).fManpower >= (Game.getCiv(Game.player.iCivID)).fManpowerMax) {
/* 43 */         setText2("---");
/*    */       }
/*    */       
/* 46 */       this.lastValueDouble = (Game.getCiv(Game.player.iCivID)).fManpower;
/*    */     } 
/*    */     
/* 49 */     return super.getTextToDraw();
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean getIsActiveButton() {
/* 54 */     return Game.menuManager.getVisibleInGame_RecruitArmy();
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\textStatic\TextTop_Manpower.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */