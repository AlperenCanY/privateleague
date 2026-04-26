/*    */ package aoc.kingdoms.lukasz.menu_element.textStatic;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*    */ import aoc.kingdoms.lukasz.menu.Colors;
/*    */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ import com.badlogic.gdx.graphics.Color;
/*    */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*    */ 
/*    */ 
/*    */ public class Text_StaticBG_ID_FlagCiv_Special
/*    */   extends Text_StaticBG
/*    */ {
/*    */   public int id;
/*    */   public static int img;
/*    */   public static int imgW;
/*    */   public static int imgH;
/*    */   public String text;
/*    */   public int iTextW;
/*    */   public int iTextH;
/*    */   public static int coreW;
/*    */   public static int coreH;
/*    */   
/*    */   public Text_StaticBG_ID_FlagCiv_Special(String sText, int fontID, int iTextPositionX, int iPosX, int iPosY, int iWidth, int iHeight, int id, int img, String text) {
/* 27 */     super(sText, fontID, iTextPositionX, iPosX, iPosY, iWidth, iHeight);
/*    */ 
/*    */     
/* 30 */     this.id = id;
/*    */     
/* 32 */     float iconScale = getImageScale(Images.gold);
/*    */     
/* 34 */     this.text = text;
/* 35 */     Renderer.glyphLayout.setText(Renderer.fontMain.get(CFG.FONT_REGULAR_SMALL), text);
/* 36 */     this.iTextW = (int)Renderer.glyphLayout.width;
/* 37 */     this.iTextH = (int)Renderer.glyphLayout.height;
/*    */     
/* 39 */     this; Text_StaticBG_ID_FlagCiv_Special.img = img;
/*    */     
/* 41 */     imgW = (int)(ImageManager.getImage(img).getWidth() * iconScale);
/* 42 */     imgH = (int)(ImageManager.getImage(img).getHeight() * iconScale);
/*    */     
/* 44 */     coreW = (int)(ImageManager.getImage(Images.core).getWidth() * iconScale);
/* 45 */     coreH = (int)(ImageManager.getImage(Images.core).getHeight() * iconScale);
/*    */   }
/*    */ 
/*    */   
/*    */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {
/* 50 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_BG_BLUE.r, Colors.COLOR_GRADIENT_BG_BLUE.g, Colors.COLOR_GRADIENT_BG_BLUE.b, (getIsHovered() || isActive) ? 0.5F : 0.3F));
/* 51 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + iTranslateX, getPosY() + CFG.PADDING + iTranslateY, getWidth(), getHeight() - CFG.PADDING * 2, 1.0F);
/*    */     
/* 53 */     if ((Game.getProvince(this.id)).haveACore) {
/* 54 */       oSB.setColor(Color.WHITE);
/*    */     } else {
/* 56 */       oSB.setColor(new Color(1.0F, 1.0F, 1.0F, 0.25F));
/*    */     } 
/* 58 */     ImageManager.getImage(Images.core).draw(oSB, getPosX() + getWidth() - CFG.PADDING * 2 - coreW + iTranslateX, getPosY() + getHeight() / 2 - imgH / 2 + iTranslateY, coreW, coreH);
/*    */     
/* 60 */     oSB.setColor(Color.WHITE);
/* 61 */     ImageManager.getImage(img).draw(oSB, getPosX() + getWidth() - CFG.PADDING * 3 - imgW - coreW + iTranslateX, getPosY() + getHeight() / 2 - imgH / 2 + iTranslateY, imgW, imgH);
/* 62 */     Renderer.drawTextWithShadow(oSB, CFG.FONT_REGULAR_SMALL, this.text, getPosX() + getWidth() - CFG.PADDING * 4 - this.iTextW - imgW - coreW + iTranslateX, getPosY() + getHeight() / 2 - this.iTextH / 2 + iTranslateY, getColor2(isActive));
/*    */     
/* 64 */     Game.getCiv(Game.getProvince(this.id).getCivID()).getFlag().draw(oSB, getPosX() + iTranslateX + CFG.PADDING * 2, getPosY() + getHeight() / 2 - ImageManager.getImage(Images.flag_rect).getHeight() / 2 + iTranslateY, ImageManager.getImage(Images.flag_rect).getWidth(), ImageManager.getImage(Images.flag_rect).getHeight());
/* 65 */     ImageManager.getImage(Images.flag_rect).draw(oSB, getPosX() + iTranslateX + CFG.PADDING * 2, getPosY() + getHeight() / 2 - ImageManager.getImage(Images.flag_rect).getHeight() / 2 + iTranslateY);
/*    */     
/* 67 */     Renderer.drawTextWithShadow(oSB, this.fontID, this.sText, getPosX() + CFG.PADDING * 4 + ImageManager.getImage(Images.flag_rect).getWidth() + iTranslateX, getPosY() + (getHeight() - CFG.TEXT_HEIGHT) / 2 + iTranslateY, getColor(isActive));
/*    */   }
/*    */ 
/*    */   
/*    */   public int getCurrent() {
/* 72 */     return this.id;
/*    */   }
/*    */   
/*    */   public Color getColor2(boolean isActive) {
/* 76 */     return Colors.getColorButtonHover(isActive, getIsHovered());
/*    */   }
/*    */   
/*    */   protected Color getColor(boolean isActive) {
/* 80 */     return Colors.getColorButtonHover2(isActive, getIsHovered());
/*    */   }
/*    */ 
/*    */   
/*    */   public void setIsHovered(boolean isHovered) {
/* 85 */     super.setIsHovered(isHovered);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   private final float getImageScale(int iImageID) {
/* 93 */     return Math.min(1.0F, CFG.TEXT_HEIGHT / ImageManager.getImage(iImageID).getHeight() * 1.15F);
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\textStatic\Text_StaticBG_ID_FlagCiv_Special.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */