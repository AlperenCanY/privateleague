/*    */ package aoc.kingdoms.lukasz.menu_element.textStatic;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*    */ import aoc.kingdoms.lukasz.map.province.ProvinceDraw;
/*    */ import aoc.kingdoms.lukasz.map.province.ProvinceInvest;
/*    */ import aoc.kingdoms.lukasz.menu.Colors;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ import com.badlogic.gdx.graphics.Color;
/*    */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*    */ 
/*    */ public class Text_StaticBG_ID_Infrastructure
/*    */   extends Text_StaticBG
/*    */ {
/*    */   public int id;
/* 17 */   public int lastValue = -997654;
/* 18 */   public int lastValue2 = -997654;
/*    */   
/*    */   public Text_StaticBG_ID_Infrastructure(String sText, int fontID, int iTextPositionX, int iPosX, int iPosY, int iWidth, int iHeight, int id) {
/* 21 */     super(sText, fontID, iTextPositionX, iPosX, iPosY, iWidth, iHeight);
/*    */     
/* 23 */     this.id = id;
/*    */   }
/*    */ 
/*    */   
/*    */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {
/* 28 */     oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, 0.5F));
/* 29 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), 1.0F);
/*    */     
/* 31 */     if ((Game.getProvince(this.id)).iProvinceDevelopInfrastructureSize > 0) {
/* 32 */       oSB.setColor(new Color(ProvinceDraw.progressBar.r, ProvinceDraw.progressBar.g, ProvinceDraw.progressBar.b, 0.5F));
/* 33 */       Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), 1.0F);
/*    */       
/* 35 */       oSB.setColor(new Color(ProvinceDraw.progressBar));
/* 36 */       Renderer.drawBoxProgress(oSB, Images.statsRectBG, getPosX() + iTranslateX, getPosY() + iTranslateY, (int)(getWidth() * (1.0F - ((ProvinceInvest)(Game.getProvince(this.id)).provinceDevelopInfrastructureDaysLeft.get(0)).daysLeft / ((ProvinceInvest)(Game.getProvince(this.id)).provinceDevelopInfrastructureDaysLeft.get(0)).investTime)), getHeight(), getWidth());
/* 37 */       oSB.setColor(Color.WHITE);
/*    */       
/* 39 */       oSB.setColor(new Color(Colors.COLOR_GRADIENT_BG_BLUE.r, Colors.COLOR_GRADIENT_BG_BLUE.g, Colors.COLOR_GRADIENT_BG_BLUE.b, 0.2F));
/* 40 */       Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight());
/* 41 */       oSB.setColor(Color.WHITE);
/*    */     } 
/*    */     
/* 44 */     oSB.setColor(Color.WHITE);
/*    */     
/* 46 */     Renderer.drawTextWithShadow(oSB, this.fontID, getTextToDraw(), getPosX() + this.textPosition.getTextPosition() + iTranslateX, getPosY() + (getHeight() - CFG.TEXT_HEIGHT) / 2 + iTranslateY, getColor(isActive));
/*    */   }
/*    */ 
/*    */   
/*    */   public String getTextToDraw() {
/* 51 */     if (this.lastValue != Game.getProvince(this.id).getInfrastructure() || this.lastValue2 != (Game.getProvince(this.id)).iInfrastructureMax) {
/* 52 */       setText("" + Game.getProvince(this.id).getInfrastructure() + " / " + (Game.getProvince(this.id)).iInfrastructureMax);
/* 53 */       this.lastValue = Game.getProvince(this.id).getInfrastructure();
/* 54 */       this.lastValue2 = (Game.getProvince(this.id)).iInfrastructureMax;
/*    */     } 
/*    */     
/* 57 */     return this.sText;
/*    */   }
/*    */ 
/*    */   
/*    */   public int getCurrent() {
/* 62 */     return this.id;
/*    */   }
/*    */ 
/*    */   
/*    */   protected Color getColor(boolean isActive) {
/* 67 */     if (Game.getProvince(this.id).getInfrastructure() + (Game.getProvince(this.id)).iProvinceDevelopInfrastructureSize == (Game.getProvince(this.id)).iInfrastructureMax) {
/* 68 */       if (isActive) {
/* 69 */         return Colors.COLOR_TEXT_MODIFIER_POSITIVE_ACTIVE;
/*    */       }
/* 71 */       if (getIsHovered()) {
/* 72 */         return Colors.COLOR_TEXT_MODIFIER_POSITIVE_HOVER;
/*    */       }
/*    */       
/* 75 */       return Colors.COLOR_TEXT_MODIFIER_POSITIVE;
/*    */     } 
/*    */     
/* 78 */     return super.getColor(isActive);
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\textStatic\Text_StaticBG_ID_Infrastructure.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */