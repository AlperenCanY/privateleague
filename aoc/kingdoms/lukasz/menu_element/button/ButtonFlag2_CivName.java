/*     */ package aoc.kingdoms.lukasz.menu_element.button;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.map.province.ProvinceDraw;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Button_TextBonusFlag;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Image;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text;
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
/*     */ 
/*     */ public class ButtonFlag2_CivName
/*     */   extends Button
/*     */ {
/*     */   public int iCivID;
/*     */   
/*     */   public ButtonFlag2_CivName(int iCivID, int iPosX, int iPosY, boolean isClickable) {
/*  33 */     init(Game.getCiv(iCivID).getCivName(), CFG.FONT_REGULAR_SMALL, -1, iPosX, iPosY, ImageManager.getImage(Images.flagOverDefault).getWidth(), ImageManager.getImage(Images.flagOverDefault).getHeight() + CFG.TEXT_HEIGHT + CFG.PADDING * 2, isClickable, true, false, false);
/*     */     
/*  35 */     this.typeOfElement = MenuElement_Type.BUTTON_FLAG;
/*  36 */     this.iCivID = iCivID;
/*     */     
/*  38 */     int tWMax = 0;
/*  39 */     while (this.iTextWidth >= getWidth() - ((this.iTextPositionX > 0) ? this.iTextPositionX : 0) - CFG.PADDING && getText().length() > 5 && ++tWMax < 100) {
/*  40 */       setText(getText().substring(0, Math.max(1, getText().length() - 3)) + ".");
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   protected void drawButtonBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/*  46 */     if (getIsHovered() || isActive) {
/*  47 */       oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, getBoxAlpha(getClickable(), getIsHovered(), isActive)));
/*  48 */       Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), 1.0F);
/*  49 */       oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, 0.5F));
/*  50 */       Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - CFG.TEXT_HEIGHT - CFG.PADDING * 2 + iTranslateY, getWidth(), CFG.TEXT_HEIGHT + CFG.PADDING * 2);
/*  51 */       oSB.setColor(Color.WHITE);
/*     */       
/*  53 */       oSB.setShader(Renderer.shaderAlpha);
/*     */       
/*  55 */       if (getFlagCivID() < 0) {
/*  56 */         ImageManager.getImage(Images.rebelsFlag).getTexture().bind(1);
/*     */       } else {
/*  58 */         Game.getCiv(getFlagCivID()).getFlag().getTexture().bind(1);
/*     */       } 
/*  60 */       Gdx.gl.glActiveTexture(33984);
/*     */       
/*  62 */       ImageManager.getImage(Images.flagMaskDefault).draw(oSB, 
/*  63 */           getPosX() + iTranslateX + (ImageManager.getImage(Images.flagOverDefault).getWidth() - ImageManager.getImage(Images.flagMaskDefault).getWidth()) / 2, 
/*  64 */           getPosY() + iTranslateY + (ImageManager.getImage(Images.flagOverDefault).getHeight() - ImageManager.getImage(Images.flagMaskDefault).getHeight()) / 2, 
/*  65 */           ImageManager.getImage(Images.flagMaskDefault).getWidth(), ImageManager.getImage(Images.flagMaskDefault).getHeight());
/*     */       
/*  67 */       oSB.flush();
/*  68 */       oSB.setShader(Renderer.shaderDefault);
/*     */       
/*  70 */       ImageManager.getImage(Images.flagOverDefault).draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY);
/*     */       
/*  72 */       Renderer.drawText(oSB, this.fontID, this.sText, getPosX() + this.textPosition.getTextPosition() + iTranslateX, getPosY() + ImageManager.getImage(Images.flagOverDefault).getHeight() + (CFG.TEXT_HEIGHT + CFG.PADDING * 2) / 2 - getTextHeight() / 2 + iTranslateY, getColor(isActive));
/*     */     } else {
/*     */       
/*  75 */       int nY = getPosY() + CFG.TEXT_HEIGHT + CFG.PADDING * 2;
/*  76 */       int nH = getHeight() - CFG.TEXT_HEIGHT - CFG.PADDING * 2;
/*     */       
/*  78 */       oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, getBoxAlpha(getClickable(), getIsHovered(), isActive)));
/*  79 */       Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + iTranslateX, nY + iTranslateY, getWidth(), nH, 1.0F);
/*  80 */       oSB.setColor(Color.WHITE);
/*     */       
/*  82 */       oSB.setShader(Renderer.shaderAlpha);
/*     */       
/*  84 */       if (getFlagCivID() < 0) {
/*  85 */         ImageManager.getImage(Images.rebelsFlag).getTexture().bind(1);
/*     */       } else {
/*  87 */         Game.getCiv(getFlagCivID()).getFlag().getTexture().bind(1);
/*     */       } 
/*  89 */       Gdx.gl.glActiveTexture(33984);
/*     */       
/*  91 */       ImageManager.getImage(Images.flagMaskDefault).draw(oSB, 
/*  92 */           getPosX() + iTranslateX + (ImageManager.getImage(Images.flagOverDefault).getWidth() - ImageManager.getImage(Images.flagMaskDefault).getWidth()) / 2, nY + iTranslateY + (
/*  93 */           ImageManager.getImage(Images.flagOverDefault).getHeight() - ImageManager.getImage(Images.flagMaskDefault).getHeight()) / 2, 
/*  94 */           ImageManager.getImage(Images.flagMaskDefault).getWidth(), ImageManager.getImage(Images.flagMaskDefault).getHeight());
/*     */       
/*  96 */       oSB.flush();
/*  97 */       oSB.setShader(Renderer.shaderDefault);
/*     */       
/*  99 */       ImageManager.getImage(Images.flagOverDefault).draw(oSB, getPosX() + iTranslateX, nY + iTranslateY);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   protected void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {}
/*     */   
/*     */   public static final float getBoxAlpha(boolean clickable, boolean isHovered, boolean isActive) {
/* 107 */     return clickable ? (isActive ? 0.85F : (isHovered ? 0.7F : 0.5F)) : 0.2F;
/*     */   }
/*     */   
/*     */   public int getFlagCivID() {
/* 111 */     return this.iCivID;
/*     */   }
/*     */ 
/*     */   
/*     */   public void buildElementHover() {
/* 116 */     List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 117 */     List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */     
/* 119 */     if (getFlagCivID() < 0) {
/* 120 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.rebelsFlag, 0, CFG.PADDING));
/* 121 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Rebels"), Colors.HOVER_GOLD));
/*     */     } else {
/*     */       
/* 124 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonusFlag(Game.getCiv(getFlagCivID()).getCivName(), "", getFlagCivID(), CFG.FONT_BOLD_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD, Colors.HOVER_GOLD));
/*     */     } 
/*     */     
/* 127 */     nElements.add(new MenuElement_HoverElement(nData));
/* 128 */     nData.clear();
/*     */     
/* 130 */     this.menuElementHover = new MenuElement_Hover(nElements);
/*     */   }
/*     */ 
/*     */   
/*     */   public int getCurrent() {
/* 135 */     return this.iCivID;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setIsHovered(boolean isHovered) {
/* 140 */     super.setIsHovered(isHovered);
/*     */     
/* 142 */     if (isHovered && this.iCivID > 0) {
/* 143 */       ProvinceDraw.drawProvincesCiv_HoveredFlagID = this.iCivID;
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void actionElementPPM() {
/* 149 */     if (getCurrent() > 0 && Game.getCiv(getCurrent()).getCapitalProvinceID() >= 0 && getCurrent() == Game.getProvince(Game.getCiv(getCurrent()).getCapitalProvinceID()).getCivID())
/* 150 */       Game.mapCoords.centerToProvinceID(Game.getCiv(getCurrent()).getCapitalProvinceID()); 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\button\ButtonFlag2_CivName.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */