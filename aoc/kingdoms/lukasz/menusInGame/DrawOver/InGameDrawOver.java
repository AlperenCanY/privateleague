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
/*    */ 
/*    */ public class InGameDrawOver
/*    */ {
/* 14 */   public int fontID = 0;
/*    */   
/*    */   public String sText;
/*    */   
/*    */   public int iTextWidth;
/*    */   
/*    */   public int iTextHeight;
/*    */   
/*    */   public int iPosY;
/*    */   public static boolean drawAllTheTime;
/*    */   
/*    */   public InGameDrawOver() {
/* 26 */     this.fontID = CFG.FONT_REGULAR_SMALL;
/*    */     
/* 28 */     this.sText = Game.lang.get("Paused");
/*    */     
/* 30 */     Renderer.glyphLayout.setText(Renderer.fontMain.get(this.fontID), this.sText);
/* 31 */     this.iTextWidth = (int)Renderer.glyphLayout.width;
/* 32 */     this.iTextHeight = (int)Renderer.glyphLayout.height;
/*    */     
/* 34 */     this.iPosY = ButtonFlag.getButtonHeight() + CFG.PADDING;
/*    */     
/* 36 */     this; drawAllTheTime = false;
/*    */   }
/*    */ 
/*    */   
/*    */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY) {
/* 41 */     if (!Game.gameThread.play || drawAllTheTime) {
/* 42 */       oSB.setColor(new Color(1.0F, 1.0F, 1.0F, 0.6F));
/*    */       
/* 44 */       int tX = CFG.GAME_WIDTH / 2 - this.iTextWidth / 2 - CFG.PADDING * 7 + iTranslateX;
/*    */ 
/*    */ 
/*    */ 
/*    */       
/* 49 */       Renderer.drawBoxCorner2(oSB, tX, this.iPosY - CFG.PADDING * 2 + iTranslateY, this.iTextWidth + CFG.PADDING * 14, this.iTextHeight + CFG.PADDING * 4);
/* 50 */       oSB.setColor(Color.WHITE);
/*    */       
/* 52 */       Renderer.drawTextWithShadow(oSB, this.fontID, this.sText, CFG.GAME_WIDTH / 2 - this.iTextWidth / 2 + iTranslateX, this.iPosY + CFG.PADDING + iTranslateY, Colors.COLOR_TOP_STATS3);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusInGame\DrawOver\InGameDrawOver.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */