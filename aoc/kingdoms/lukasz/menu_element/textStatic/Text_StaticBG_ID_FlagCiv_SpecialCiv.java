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
/*    */ public class Text_StaticBG_ID_FlagCiv_SpecialCiv
/*    */   extends Text_StaticBG
/*    */ {
/*    */   public int id;
/*    */   public static int img;
/*    */   public static int imgW;
/*    */   public static int imgH;
/*    */   public String text;
/*    */   public int iTextW;
/*    */   public int iTextH;
/*    */   
/*    */   public Text_StaticBG_ID_FlagCiv_SpecialCiv(String sText, int fontID, int iTextPositionX, int iPosX, int iPosY, int iWidth, int iHeight, int id, int img, String text) {
/* 27 */     super(sText, fontID, iTextPositionX, iPosX, iPosY, iWidth, iHeight);
/*    */     
/* 29 */     this.typeOfElement = MenuElement_Type.BUTTON_FLAG;
/* 30 */     this.id = id;
/*    */     
/* 32 */     float iconScale = getImageScale(Images.gold);
/*    */     
/* 34 */     this.text = text;
/* 35 */     Renderer.glyphLayout.setText(Renderer.fontMain.get(CFG.FONT_REGULAR_SMALL), text);
/* 36 */     this.iTextW = (int)Renderer.glyphLayout.width;
/* 37 */     this.iTextH = (int)Renderer.glyphLayout.height;
/*    */     
/* 39 */     this; Text_StaticBG_ID_FlagCiv_SpecialCiv.img = img;
/*    */     
/* 41 */     imgW = (int)(ImageManager.getImage(img).getWidth() * iconScale);
/* 42 */     imgH = (int)(ImageManager.getImage(img).getHeight() * iconScale);
/*    */   }
/*    */ 
/*    */   
/*    */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {
/* 47 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_BG_BLUE.r, Colors.COLOR_GRADIENT_BG_BLUE.g, Colors.COLOR_GRADIENT_BG_BLUE.b, (getIsHovered() || isActive) ? 0.5F : 0.3F));
/* 48 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + iTranslateX, getPosY() + CFG.PADDING + iTranslateY, getWidth(), getHeight() - CFG.PADDING * 2, 1.0F);
/*    */     
/* 50 */     oSB.setColor(Color.WHITE);
/* 51 */     ImageManager.getImage(img).draw(oSB, getPosX() + getWidth() - CFG.PADDING * 2 - imgW + iTranslateX, getPosY() + getHeight() / 2 - imgH / 2 + iTranslateY, imgW, imgH);
/* 52 */     Renderer.drawTextWithShadow(oSB, CFG.FONT_REGULAR_SMALL, this.text, getPosX() + getWidth() - CFG.PADDING * 3 - this.iTextW - imgW + iTranslateX, getPosY() + getHeight() / 2 - this.iTextH / 2 + iTranslateY, getColor2(isActive));
/*    */     
/* 54 */     Game.getCiv(this.id).getFlag().draw(oSB, getPosX() + iTranslateX + CFG.PADDING * 2, getPosY() + getHeight() / 2 - ImageManager.getImage(Images.flag_rect).getHeight() / 2 + iTranslateY, ImageManager.getImage(Images.flag_rect).getWidth(), ImageManager.getImage(Images.flag_rect).getHeight());
/* 55 */     ImageManager.getImage(Images.flag_rect).draw(oSB, getPosX() + iTranslateX + CFG.PADDING * 2, getPosY() + getHeight() / 2 - ImageManager.getImage(Images.flag_rect).getHeight() / 2 + iTranslateY);
/*    */     
/* 57 */     Renderer.drawTextWithShadow(oSB, this.fontID, this.sText, getPosX() + CFG.PADDING * 4 + ImageManager.getImage(Images.flag_rect).getWidth() + iTranslateX, getPosY() + (getHeight() - CFG.TEXT_HEIGHT) / 2 + iTranslateY, getColor(isActive));
/*    */   }
/*    */ 
/*    */   
/*    */   public int getCurrent() {
/* 62 */     return this.id;
/*    */   }
/*    */   
/*    */   public Color getColor2(boolean isActive) {
/* 66 */     return Colors.getColorButtonHover(isActive, getIsHovered());
/*    */   }
/*    */   
/*    */   protected Color getColor(boolean isActive) {
/* 70 */     return Colors.getColorButtonHover2(isActive, getIsHovered());
/*    */   }
/*    */ 
/*    */   
/*    */   public void setIsHovered(boolean isHovered) {
/* 75 */     super.setIsHovered(isHovered);
/*    */     
/* 77 */     if (isHovered) {
/* 78 */       ProvinceDraw.drawProvincesCiv_HoveredFlagID = this.id;
/*    */     }
/*    */   }
/*    */   
/*    */   private final float getImageScale(int iImageID) {
/* 83 */     return Math.min(1.0F, CFG.TEXT_HEIGHT / ImageManager.getImage(iImageID).getHeight() * 1.15F);
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\textStatic\Text_StaticBG_ID_FlagCiv_SpecialCiv.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */