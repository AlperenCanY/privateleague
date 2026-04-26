/*     */ package aoc.kingdoms.lukasz.menu_element.button;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Button_TextBonus;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Image;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Line;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menus.Menu_LoadGames_List;
/*     */ import aoc.kingdoms.lukasz.textures.Image;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.Gdx;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ public class Button_LoadGame
/*     */   extends Button
/*     */ {
/*     */   public int id;
/*     */   public String sText2;
/*     */   public int iTextWidth2;
/*     */   public int iTextHeight2;
/*     */   
/*     */   public Button_LoadGame(String sText, String sText2, int iPosX, int iPosY, int nWidth, int id) {
/*  36 */     init(sText, CFG.FONT_REGULAR, 0, iPosX, iPosY, nWidth, getButtonHeight(), true, true, false, false);
/*     */     
/*  38 */     this.id = id;
/*     */     
/*  40 */     this.sText2 = sText2;
/*  41 */     Renderer.glyphLayout.setText(Renderer.fontMain.get(this.fontID), sText2);
/*  42 */     this.iTextWidth2 = (int)Renderer.glyphLayout.width;
/*  43 */     this.iTextHeight2 = (int)Renderer.glyphLayout.height;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void drawButtonBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/*  48 */     if (getIsHovered() || isActive) {
/*  49 */       Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight());
/*     */     }
/*     */     
/*  52 */     oSB.setColor(new Color(Colors.COLOR_NOTIFICATION_BG.r, Colors.COLOR_NOTIFICATION_BG.g, Colors.COLOR_NOTIFICATION_BG.b, (getIsHovered() || isActive) ? 0.5F : 0.25F));
/*  53 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), 1.0F);
/*     */     
/*  55 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_BG_BLUE.r, Colors.COLOR_GRADIENT_BG_BLUE.g, Colors.COLOR_GRADIENT_BG_BLUE.b, (getIsHovered() || isActive) ? 1.0F : 0.75F));
/*  56 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + iTranslateX, getPosY() + iTranslateY, getButtonHeight(), getHeight(), 1.0F);
/*  57 */     oSB.setColor(Color.WHITE);
/*     */     
/*  59 */     oSB.setColor(new Color(Colors.COLOR_NOTIFICATION_OVER.r, Colors.COLOR_NOTIFICATION_OVER.g, Colors.COLOR_NOTIFICATION_OVER.b, 0.3F));
/*  60 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight());
/*     */     
/*  62 */     oSB.setColor(new Color(Colors.COLOR_NOTIFICATION_OVER.r, Colors.COLOR_NOTIFICATION_OVER.g, Colors.COLOR_NOTIFICATION_OVER.b, 0.35F));
/*  63 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight());
/*     */     
/*  65 */     oSB.setColor(new Color(Colors.COLOR_NOTIFICATION_OVER.r, Colors.COLOR_NOTIFICATION_OVER.g, Colors.COLOR_NOTIFICATION_OVER.b, 0.3F));
/*  66 */     Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight());
/*     */ 
/*     */     
/*  69 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.25F));
/*  70 */     Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), CFG.PADDING * 2, false, true);
/*  71 */     Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - CFG.PADDING * 2 + iTranslateY, getWidth(), CFG.PADDING * 2);
/*     */     
/*  73 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.25F));
/*  74 */     Renderer.drawBox(oSB, Images.statsRectBGBorder, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), 1.0F);
/*     */     
/*  76 */     oSB.setColor(new Color(Colors.COLOR_NOTIFICATION_BG.r, Colors.COLOR_NOTIFICATION_BG.g, Colors.COLOR_NOTIFICATION_BG.b, 0.25F));
/*  77 */     Renderer.drawBox(oSB, Images.statsRectBGBorder, getPosX() - 1 + iTranslateX, getPosY() - 1 + iTranslateY, getWidth() + 2, getHeight() + 2, 1.0F);
/*     */ 
/*     */     
/*  80 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.5F));
/*  81 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - 1 + iTranslateY, getWidth(), 1);
/*  82 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), 1);
/*     */     
/*  84 */     oSB.setColor(new Color(Colors.COLOR_NOTIFICATION_OVER.r, Colors.COLOR_NOTIFICATION_OVER.g, Colors.COLOR_NOTIFICATION_OVER.b, 0.85F));
/*  85 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - 2 + iTranslateY, getWidth(), 1);
/*  86 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + 1 + iTranslateY, getWidth(), 1);
/*     */ 
/*     */     
/*  89 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.55F));
/*  90 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - 1 + iTranslateY, getWidth(), 1);
/*  91 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), 1);
/*     */     
/*  93 */     oSB.setColor(new Color(Colors.COLOR_NOTIFICATION_OVER.r, Colors.COLOR_NOTIFICATION_OVER.g, Colors.COLOR_NOTIFICATION_OVER.b, 0.9F));
/*  94 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - 2 + iTranslateY, getWidth(), 1);
/*  95 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + 1 + iTranslateY, getWidth(), 1);
/*     */     
/*  97 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_BG_BLUE.r, Colors.COLOR_GRADIENT_BG_BLUE.g, Colors.COLOR_GRADIENT_BG_BLUE.b, (getIsHovered() || isActive) ? 0.5F : 0.3F));
/*  98 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + getInnerPosX() + CFG.PADDING + iTranslateX, getPosY() + CFG.PADDING + iTranslateY, getInnerWidth() - CFG.PADDING * 2, (getButtonHeight() - CFG.PADDING * 3) / 2, 1.0F);
/*  99 */     oSB.setColor(Color.WHITE);
/*     */     
/* 101 */     drawImage(oSB, iTranslateX, iTranslateY, isActive);
/*     */   }
/*     */   
/*     */   protected void drawImage(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 105 */     oSB.setShader(Renderer.shaderAlpha);
/*     */     
/*     */     try {
/* 108 */       ((Image)Menu_LoadGames_List.lFlags.get(this.id)).getTexture().bind(1);
/* 109 */       Gdx.gl.glActiveTexture(33984);
/*     */       
/* 111 */       ImageManager.getImage(Images.flagMaskDefault).draw(oSB, 
/* 112 */           getPosX() + getPaddingIMG() + iTranslateX + (ImageManager.getImage(Images.flagOverDefault).getWidth() - ImageManager.getImage(Images.flagMaskDefault).getWidth()) / 2, 
/* 113 */           getPosY() + getPaddingIMG() + iTranslateY + (ImageManager.getImage(Images.flagOverDefault).getHeight() - ImageManager.getImage(Images.flagMaskDefault).getHeight()) / 2, 
/* 114 */           ImageManager.getImage(Images.flagMaskDefault).getWidth(), ImageManager.getImage(Images.flagMaskDefault).getHeight());
/* 115 */     } catch (Exception ex) {
/* 116 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */     
/* 119 */     oSB.flush();
/* 120 */     oSB.setShader(Renderer.shaderDefault);
/*     */     
/* 122 */     ImageManager.getImage(Images.flagOverDefault).draw(oSB, getPosX() + getPaddingIMG() + iTranslateX, getPosY() + getPaddingIMG() + iTranslateY);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 127 */     Renderer.drawText(oSB, this.fontID, this.sText, getPosX() + getInnerPosX() + CFG.PADDING * 3 + iTranslateX, getPosY() + getButtonHeight() / 4 - this.iTextHeight / 2 + iTranslateY, getColor(isActive));
/*     */     
/* 129 */     Renderer.drawText(oSB, this.fontID, this.sText2, getPosX() + getInnerPosX() + CFG.PADDING * 3 + iTranslateX, getPosY() + getButtonHeight() / 2 + getButtonHeight() / 4 - this.iTextHeight2 / 2 - CFG.PADDING / 2 + iTranslateY, getColor(isActive));
/*     */   }
/*     */   
/*     */   public static int getButtonHeight() {
/* 133 */     return ImageManager.getImage(Images.flagOverDefault).getHeight() + getPaddingIMG() * 2;
/*     */   }
/*     */   
/*     */   public static int getPaddingIMG() {
/* 137 */     return CFG.PADDING * 2;
/*     */   }
/*     */   
/*     */   public int getInnerPosX() {
/* 141 */     return getPaddingIMG() * 2 + ImageManager.getImage(Images.flagOverDefault).getWidth();
/*     */   }
/*     */   
/*     */   public int getInnerWidth() {
/* 145 */     return getWidth() - getInnerPosX();
/*     */   }
/*     */ 
/*     */   
/*     */   protected Color getColor(boolean isActive) {
/* 150 */     return Colors.getColorButtonHover2(isActive, getIsHovered());
/*     */   }
/*     */ 
/*     */   
/*     */   public void buildElementHover() {
/* 155 */     List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 156 */     List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */     
/* 158 */     nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("LoadGame"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 159 */     nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.save, CFG.PADDING, 0));
/* 160 */     nElements.add(new MenuElement_HoverElement(nData));
/* 161 */     nData.clear();
/*     */     
/* 163 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(this.sText, "", Images.council, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 164 */     nElements.add(new MenuElement_HoverElement(nData));
/* 165 */     nData.clear();
/*     */     
/* 167 */     nData.add(new MenuElement_HoverElement_Type_Line());
/* 168 */     nElements.add(new MenuElement_HoverElement(nData));
/* 169 */     nData.clear();
/*     */     
/* 171 */     nData.add(new MenuElement_HoverElement_Type_Text(this.sText2, CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 172 */     nData.add(new MenuElement_HoverElement_Type_Image(Images.time, CFG.PADDING, 0));
/* 173 */     nElements.add(new MenuElement_HoverElement(nData));
/* 174 */     nData.clear();
/*     */     
/* 176 */     this.menuElementHover = new MenuElement_Hover(nElements);
/*     */   }
/*     */ 
/*     */   
/*     */   public int getCurrent() {
/* 181 */     return this.id;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\button\Button_LoadGame.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */