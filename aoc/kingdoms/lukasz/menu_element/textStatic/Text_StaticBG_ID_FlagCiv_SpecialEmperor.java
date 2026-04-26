/*    */ package aoc.kingdoms.lukasz.menu_element.textStatic;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*    */ import aoc.kingdoms.lukasz.map.province.ProvinceDraw;
/*    */ import aoc.kingdoms.lukasz.menu.Colors;
/*    */ import aoc.kingdoms.lukasz.menu_element.MenuElement_Type;
/*    */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ import com.badlogic.gdx.graphics.Color;
/*    */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*    */ 
/*    */ 
/*    */ public class Text_StaticBG_ID_FlagCiv_SpecialEmperor
/*    */   extends Text_StaticBG
/*    */ {
/*    */   public int id;
/*    */   public String text;
/*    */   public int iTextW;
/*    */   public int iTextH;
/*    */   
/*    */   public Text_StaticBG_ID_FlagCiv_SpecialEmperor(String text, String sText, int fontID, int iTextPositionX, int iPosX, int iPosY, int iWidth, int iHeight, int id) {
/* 24 */     super(sText, fontID, iTextPositionX, iPosX, iPosY, iWidth, iHeight);
/*    */     
/* 26 */     this.typeOfElement = MenuElement_Type.BUTTON_FLAG;
/* 27 */     this.id = id;
/*    */     
/* 29 */     this.text = text;
/* 30 */     Renderer.glyphLayout.setText(Renderer.fontMain.get(fontID), text);
/* 31 */     this.iTextW = (int)Renderer.glyphLayout.width;
/* 32 */     this.iTextH = (int)Renderer.glyphLayout.height;
/*    */   }
/*    */ 
/*    */   
/*    */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {
/* 37 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_BG_BLUE.r, Colors.COLOR_GRADIENT_BG_BLUE.g, Colors.COLOR_GRADIENT_BG_BLUE.b, (getIsHovered() || isActive) ? 0.5F : 0.3F));
/* 38 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), 1.0F);
/*    */     
/* 40 */     oSB.setColor(Color.WHITE);
/*    */     
/* 42 */     Game.getCiv(this.id).getFlag().draw(oSB, getPosX() + iTranslateX + CFG.PADDING * 2, getPosY() + getHeight() / 2 - ImageManager.getImage(Images.flag_rect).getHeight() / 2 + iTranslateY, ImageManager.getImage(Images.flag_rect).getWidth(), ImageManager.getImage(Images.flag_rect).getHeight());
/* 43 */     ImageManager.getImage(Images.flag_rect).draw(oSB, getPosX() + iTranslateX + CFG.PADDING * 2, getPosY() + getHeight() / 2 - ImageManager.getImage(Images.flag_rect).getHeight() / 2 + iTranslateY);
/*    */     
/* 45 */     Renderer.drawTextWithShadow(oSB, this.fontID, this.text, getPosX() + CFG.PADDING * 4 + ImageManager.getImage(Images.flag_rect).getWidth() + iTranslateX, getPosY() + getHeight() / 2 - this.iTextH / 2 + iTranslateY, getColor2(isActive));
/* 46 */     Renderer.drawTextWithShadow(oSB, this.fontID, this.sText, getPosX() + CFG.PADDING * 4 + this.iTextW + ImageManager.getImage(Images.flag_rect).getWidth() + iTranslateX, getPosY() + getHeight() / 2 - this.iTextH / 2 + iTranslateY, getColor(isActive));
/*    */   }
/*    */ 
/*    */   
/*    */   public int getCurrent() {
/* 51 */     return this.id;
/*    */   }
/*    */   
/*    */   public Color getColor2(boolean isActive) {
/* 55 */     return Colors.getColorButtonHover(isActive, getIsHovered());
/*    */   }
/*    */   
/*    */   protected Color getColor(boolean isActive) {
/* 59 */     return Colors.getColorButtonHover2(isActive, getIsHovered());
/*    */   }
/*    */ 
/*    */   
/*    */   public void setIsHovered(boolean isHovered) {
/* 64 */     super.setIsHovered(isHovered);
/*    */     
/* 66 */     if (isHovered)
/* 67 */       ProvinceDraw.drawProvincesCiv_HoveredFlagID = this.id; 
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\textStatic\Text_StaticBG_ID_FlagCiv_SpecialEmperor.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */