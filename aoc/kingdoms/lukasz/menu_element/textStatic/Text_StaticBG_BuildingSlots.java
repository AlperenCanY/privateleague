/*    */ package aoc.kingdoms.lukasz.menu_element.textStatic;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*    */ import aoc.kingdoms.lukasz.menu.Colors;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ import com.badlogic.gdx.graphics.Color;
/*    */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*    */ 
/*    */ public class Text_StaticBG_BuildingSlots
/*    */   extends Text_StaticBG
/*    */ {
/*    */   public int id;
/* 15 */   public int lastValue = -997654;
/*    */   
/*    */   public Text_StaticBG_BuildingSlots(String sText, int fontID, int iTextPositionX, int iPosX, int iPosY, int iWidth, int iHeight, int id) {
/* 18 */     super(sText, fontID, iTextPositionX, iPosX, iPosY, iWidth, iHeight);
/*    */     
/* 20 */     this.id = id;
/*    */   }
/*    */ 
/*    */   
/*    */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {
/* 25 */     oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, 0.5F));
/* 26 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), 1.0F);
/*    */     
/* 28 */     oSB.setColor(Color.WHITE);
/*    */     
/* 30 */     Renderer.drawTextWithShadow(oSB, this.fontID, getTextToDraw(), getPosX() + this.textPosition.getTextPosition() + iTranslateX, getPosY() + (getHeight() - CFG.TEXT_HEIGHT) / 2 + iTranslateY, getColor(isActive));
/*    */   }
/*    */ 
/*    */   
/*    */   public String getTextToDraw() {
/* 35 */     if (this.lastValue != Game.getProvince(this.id).getUsedBuildingsSlots()) {
/* 36 */       setText("" + Game.getProvince(this.id).getUsedBuildingsSlots() + " / " + (Game.getProvince(this.id)).iBuildingsLimit);
/* 37 */       this.lastValue = Game.getProvince(this.id).getUsedBuildingsSlots();
/*    */     } 
/*    */     
/* 40 */     return this.sText;
/*    */   }
/*    */ 
/*    */   
/*    */   public int getCurrent() {
/* 45 */     return this.id;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\textStatic\Text_StaticBG_BuildingSlots.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */