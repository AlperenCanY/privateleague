/*     */ package aoc.kingdoms.lukasz.menu_element.button;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.GlyphLayout_Game;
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
/*     */ import aoc.kingdoms.lukasz.menus.MainMenu;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.Gdx;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class Button_LoadGame_MainMenu
/*     */   extends Button
/*     */ {
/*     */   public String sText2;
/*     */   public int iTextWidth2;
/*     */   public int iTextHeight2;
/*  35 */   protected static long lTimeAnimation = 0L;
/*  36 */   protected static int animationState = 0;
/*     */   
/*     */   protected static final int ANIMATION_T = 1000;
/*     */   public static final int EXTRA_Y = 3;
/*     */   
/*     */   public Button_LoadGame_MainMenu(String sText, String sText2, int iPosX, int iPosY, int nWidth) {
/*  42 */     init(sText, CFG.FONT_REGULAR, 0, iPosX, iPosY, nWidth, getButtonHeight(), true, true, false, false);
/*     */     
/*  44 */     this.sText2 = sText2;
/*     */     
/*  46 */     GlyphLayout_Game glyphLayout = new GlyphLayout_Game();
/*  47 */     glyphLayout.setText(Renderer.fontMain.get(this.fontID), sText2);
/*  48 */     this.iTextWidth2 = (int)glyphLayout.width;
/*  49 */     this.iTextHeight2 = (int)glyphLayout.height;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void drawButtonBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/*  55 */     if ((isActive || getIsHovered()) && getClickable()) {
/*  56 */       Renderer.drawBox(oSB, getButtonBG_Active(), getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), 1.0F);
/*  57 */       oSB.setColor(ButtonGame2.colorGradientHover);
/*     */     } else {
/*  59 */       Renderer.drawBox(oSB, getButtonBG(), getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), 1.0F);
/*  60 */       oSB.setColor(ButtonGame2.colorGradient);
/*     */     } 
/*     */     
/*  63 */     Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + 2 + iTranslateY, getWidth(), getHeight() - 4);
/*     */     
/*  65 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.35F));
/*  66 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - 3 + iTranslateY, getWidth(), 1);
/*  67 */     oSB.setColor(Color.WHITE);
/*     */     
/*  69 */     if (getIsHovered() || isActive) {
/*  70 */       oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BG_RED.r, Colors.COLOR_GRADIENT_OVER_BG_RED.g, Colors.COLOR_GRADIENT_OVER_BG_RED.b, 0.4F));
/*     */     } else {
/*     */       
/*  73 */       oSB.setColor(new Color(Colors.COLOR_GRADIENT_BG_BLUE.r, Colors.COLOR_GRADIENT_BG_BLUE.g, Colors.COLOR_GRADIENT_BG_BLUE.b, 0.4F));
/*     */     } 
/*  75 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + getInnerPosX() + CFG.PADDING + iTranslateX, getPosY() + 3 + CFG.PADDING + iTranslateY, getInnerWidth() - CFG.PADDING * 3, (getButtonHeight() - CFG.PADDING * 3) / 2, 1.0F);
/*  76 */     oSB.setColor(Color.WHITE);
/*     */     
/*  78 */     if (getClickable() && getIsHovered() && animationState >= 0) {
/*  79 */       if (animationState == 0) {
/*  80 */         float drawPerc = Math.min(1.0F * (float)(CFG.currentTimeMillis - lTimeAnimation) / 1000.0F, 1.0F);
/*     */         
/*  82 */         oSB.setColor(getColorLine());
/*  83 */         Images.line_32_off1.draw(oSB, getPosX() + CFG.PADDING + iTranslateX, getPosY() + 1 + iTranslateY, (int)((getWidth() - CFG.PADDING * 2) * drawPerc), 1);
/*  84 */         Images.line_32_off1.draw(oSB, getPosX() + CFG.PADDING + iTranslateX, getPosY() + getHeight() - 2 + iTranslateY, (int)((getWidth() - CFG.PADDING * 2) * drawPerc), 1);
/*     */         
/*  86 */         if (lTimeAnimation < CFG.currentTimeMillis - 1000L) {
/*  87 */           animationState++;
/*  88 */           lTimeAnimation = CFG.currentTimeMillis;
/*     */         } 
/*     */       } else {
/*     */         
/*  92 */         float drawPerc = Math.min(1.0F * (float)(CFG.currentTimeMillis - lTimeAnimation) / 1000.0F, 1.0F);
/*     */         
/*  94 */         oSB.setColor(getColorLine());
/*  95 */         Images.line_32_off1.draw(oSB, getPosX() + CFG.PADDING + (int)((getWidth() - CFG.PADDING * 2) * drawPerc) + iTranslateX, getPosY() + 1 + iTranslateY, getWidth() - CFG.PADDING * 2 - (int)((getWidth() - CFG.PADDING * 2) * drawPerc), 1);
/*  96 */         Images.line_32_off1.draw(oSB, getPosX() + CFG.PADDING + (int)((getWidth() - CFG.PADDING * 2) * drawPerc) + iTranslateX, getPosY() + getHeight() - 2 + iTranslateY, getWidth() - CFG.PADDING * 2 - (int)((getWidth() - CFG.PADDING * 2) * drawPerc), 1);
/*     */         
/*  98 */         if (lTimeAnimation < CFG.currentTimeMillis - 1000L) {
/*  99 */           animationState = 0;
/* 100 */           lTimeAnimation = CFG.currentTimeMillis;
/*     */         } 
/*     */       } 
/*     */       
/* 104 */       oSB.setColor(Color.WHITE);
/*     */     } 
/*     */     
/* 107 */     drawImage(oSB, iTranslateX, iTranslateY, isActive);
/*     */   }
/*     */   
/*     */   public int getButtonBG() {
/* 111 */     return Images.buttonGame;
/*     */   }
/*     */   
/*     */   public int getButtonBG_Active() {
/* 115 */     return Images.buttonGameH;
/*     */   }
/*     */   
/* 118 */   private static final Color colorLine = new Color(0.5176471F, 0.43529412F, 0.25882354F, 0.55F);
/*     */   
/*     */   protected static final Color getColorLine() {
/* 121 */     return colorLine;
/*     */   }
/*     */   
/*     */   protected void drawImage(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 125 */     if (MainMenu.flag != null) {
/* 126 */       oSB.setShader(Renderer.shaderAlpha);
/*     */       
/*     */       try {
/* 129 */         MainMenu.flag.getTexture().bind(1);
/* 130 */         Gdx.gl.glActiveTexture(33984);
/*     */         
/* 132 */         ImageManager.getImage(Images.flagMaskDefault).draw(oSB, 
/* 133 */             getPosX() + getPaddingIMG() + iTranslateX + (ImageManager.getImage(Images.flagOverDefault).getWidth() - ImageManager.getImage(Images.flagMaskDefault).getWidth()) / 2, 
/* 134 */             getPosY() + getPaddingIMG() + iTranslateY + (ImageManager.getImage(Images.flagOverDefault).getHeight() - ImageManager.getImage(Images.flagMaskDefault).getHeight()) / 2, 
/* 135 */             ImageManager.getImage(Images.flagMaskDefault).getWidth(), ImageManager.getImage(Images.flagMaskDefault).getHeight());
/* 136 */       } catch (Exception ex) {
/* 137 */         CFG.exceptionStack(ex);
/*     */       } 
/*     */       
/* 140 */       oSB.flush();
/* 141 */       oSB.setShader(Renderer.shaderDefault);
/*     */       
/* 143 */       ImageManager.getImage(Images.flagOverDefault).draw(oSB, getPosX() + getPaddingIMG() + iTranslateX, getPosY() + getPaddingIMG() + iTranslateY);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   protected void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 149 */     Renderer.drawText(oSB, this.fontID, this.sText, getPosX() + getInnerPosX() + CFG.PADDING * 3 + iTranslateX, getPosY() + 3 + getButtonHeight() / 4 - this.iTextHeight / 2 + iTranslateY, getColor(isActive));
/*     */     
/* 151 */     Renderer.drawText(oSB, this.fontID, this.sText2, getPosX() + getInnerPosX() + CFG.PADDING * 3 + iTranslateX, getPosY() + getButtonHeight() / 2 + getButtonHeight() / 4 - this.iTextHeight2 / 2 - CFG.PADDING / 2 + iTranslateY, getColor(isActive));
/*     */   }
/*     */   
/*     */   public static int getButtonHeight() {
/* 155 */     return ImageManager.getImage(Images.flagOverDefault).getHeight() + getPaddingIMG() * 2;
/*     */   }
/*     */   
/*     */   public static int getPaddingIMG() {
/* 159 */     return CFG.PADDING * 2;
/*     */   }
/*     */   
/*     */   public int getInnerPosX() {
/* 163 */     return getPaddingIMG() * 2 + ImageManager.getImage(Images.flagOverDefault).getWidth();
/*     */   }
/*     */   
/*     */   public int getInnerWidth() {
/* 167 */     return getWidth() - getInnerPosX();
/*     */   }
/*     */ 
/*     */   
/*     */   protected Color getColor(boolean isActive) {
/* 172 */     return Colors.getColorButtonHover2(isActive, getIsHovered());
/*     */   }
/*     */ 
/*     */   
/*     */   public void setIsHovered(boolean isHovered) {
/* 177 */     super.setIsHovered(isHovered);
/*     */     
/* 179 */     lTimeAnimation = CFG.currentTimeMillis;
/* 180 */     animationState = 0;
/*     */   }
/*     */ 
/*     */   
/*     */   public void buildElementHover() {
/* 185 */     List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 186 */     List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */     
/* 188 */     nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("LoadGame"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 189 */     nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.save, CFG.PADDING, 0));
/* 190 */     nElements.add(new MenuElement_HoverElement(nData));
/* 191 */     nData.clear();
/*     */     
/* 193 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(this.sText, "", Images.council, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 194 */     nElements.add(new MenuElement_HoverElement(nData));
/* 195 */     nData.clear();
/*     */     
/* 197 */     nData.add(new MenuElement_HoverElement_Type_Line());
/* 198 */     nElements.add(new MenuElement_HoverElement(nData));
/* 199 */     nData.clear();
/*     */     
/* 201 */     nData.add(new MenuElement_HoverElement_Type_Text(this.sText2, CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 202 */     nData.add(new MenuElement_HoverElement_Type_Image(Images.time, CFG.PADDING, 0));
/* 203 */     nElements.add(new MenuElement_HoverElement(nData));
/* 204 */     nData.clear();
/*     */     
/* 206 */     this.menuElementHover = new MenuElement_Hover(nElements);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\button\Button_LoadGame_MainMenu.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */