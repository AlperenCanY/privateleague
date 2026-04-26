/*    */ package aoc.kingdoms.lukasz.menusInGame.DrawOver;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*    */ import aoc.kingdoms.lukasz.menu.Colors;
/*    */ import aoc.kingdoms.lukasz.menu_element.button.ButtonFlag;
/*    */ import com.badlogic.gdx.graphics.Color;
/*    */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*    */ 
/*    */ public class InGameDrawOver_RegroupArmy
/*    */   extends InGameDrawOver
/*    */ {
/*    */   public InGameDrawOver_RegroupArmy() {
/* 15 */     this.fontID = CFG.FONT_BOLD_SMALL;
/*    */     
/* 17 */     this.sText = Game.lang.get("SelectProvincesToWhichYouWantToMoveArmies");
/*    */     
/* 19 */     Renderer.glyphLayout.setText(Renderer.fontMain.get(this.fontID), this.sText);
/* 20 */     this.iTextWidth = (int)Renderer.glyphLayout.width;
/* 21 */     this.iTextHeight = (int)Renderer.glyphLayout.height;
/*    */     
/* 23 */     this.iPosY = ButtonFlag.getButtonHeight() + CFG.PADDING;
/*    */     
/* 25 */     this; drawAllTheTime = true;
/*    */   }
/*    */ 
/*    */   
/*    */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY) {
/* 30 */     if (drawAllTheTime) {
/* 31 */       oSB.setColor(new Color(1.0F, 1.0F, 1.0F, 0.6F));
/*    */       
/* 33 */       int tX = CFG.GAME_WIDTH / 2 - this.iTextWidth / 2 - CFG.PADDING * 7 + iTranslateX;
/*    */ 
/*    */ 
/*    */ 
/*    */       
/* 38 */       Renderer.drawBoxCorner2(oSB, tX, this.iPosY - CFG.PADDING * 2 + iTranslateY, this.iTextWidth + CFG.PADDING * 14, this.iTextHeight + CFG.PADDING * 4);
/* 39 */       oSB.setColor(Color.WHITE);
/*    */       
/* 41 */       Renderer.drawTextWithShadow(oSB, this.fontID, this.sText, CFG.GAME_WIDTH / 2 - this.iTextWidth / 2 + iTranslateX, this.iPosY + CFG.PADDING + iTranslateY, Colors.COLOR_TOP_STATS3);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusInGame\DrawOver\InGameDrawOver_RegroupArmy.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */