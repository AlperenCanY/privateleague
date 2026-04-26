/*     */ package aoc.kingdoms.lukasz.menu_element.textStatic;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.map.province.ProvinceDraw;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement_Type;
/*     */ import aoc.kingdoms.lukasz.textures.Image;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.Gdx;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class Text_StaticBG_ID_FlagCiv_Religion
/*     */   extends Text_StaticBG
/*     */ {
/*     */   public int id;
/*     */   public int religionID;
/*     */   public int religionW;
/*     */   public int religionH;
/*     */   public int maxW;
/*     */   
/*     */   public Text_StaticBG_ID_FlagCiv_Religion(String sText, int fontID, int iTextPositionX, int iPosX, int iPosY, int iWidth, int iHeight, int id) {
/*  29 */     super(sText, fontID, iTextPositionX, iPosX, iPosY, iWidth, iHeight);
/*     */     
/*  31 */     this.typeOfElement = MenuElement_Type.BUTTON_FLAG;
/*  32 */     this.id = id;
/*     */     
/*  34 */     this.religionID = Game.getCiv(id).getReligionID();
/*     */     
/*  36 */     float tempScale = CFG.TEXT_HEIGHT / ((Image)Game.religionManager.religionImages.get(this.religionID)).getHeight();
/*     */     
/*  38 */     this.religionW = (int)(((Image)Game.religionManager.religionImages.get(this.religionID)).getWidth() * tempScale);
/*  39 */     this.religionH = (int)(((Image)Game.religionManager.religionImages.get(this.religionID)).getHeight() * tempScale);
/*     */     
/*  41 */     this.maxW = (int)(Game.religionManager.maxWidth * tempScale);
/*     */     
/*  43 */     int tWMax = 0;
/*  44 */     while (this.iTextWidth > getWidth() - CFG.PADDING * 5 + this.maxW + ImageManager.getImage(Images.flagRect2).getWidth() && getText().length() > 4 && ++tWMax < 100) {
/*  45 */       setText(getText().substring(0, Math.max(1, getText().length() - 3)) + "..");
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {
/*  51 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_BG_BLUE.r, Colors.COLOR_GRADIENT_BG_BLUE.g, Colors.COLOR_GRADIENT_BG_BLUE.b, 0.5F));
/*  52 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), 1.0F);
/*  53 */     oSB.setColor(Color.WHITE);
/*     */     
/*  55 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_BG_BLUE.r, Colors.COLOR_GRADIENT_BG_BLUE.g, Colors.COLOR_GRADIENT_BG_BLUE.b, (getIsHovered() || isActive) ? 0.65F : 0.35F));
/*  56 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), 1.0F);
/*  57 */     oSB.setColor(Color.WHITE);
/*     */     
/*  59 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 0.3F));
/*  60 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight());
/*     */     
/*  62 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 0.35F));
/*  63 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight());
/*     */     
/*  65 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 0.3F));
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
/*  76 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.5F));
/*  77 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - 1 + iTranslateY, getWidth(), 1);
/*  78 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), 1);
/*     */     
/*  80 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 0.85F));
/*  81 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - 2 + iTranslateY, getWidth(), 1);
/*  82 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + 1 + iTranslateY, getWidth(), 1);
/*     */ 
/*     */     
/*  85 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.55F));
/*  86 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - 1 + iTranslateY, getWidth(), 1);
/*  87 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), 1);
/*     */     
/*  89 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 0.9F));
/*  90 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - 2 + iTranslateY, getWidth(), 1);
/*  91 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + 1 + iTranslateY, getWidth(), 1);
/*     */     
/*  93 */     oSB.setColor(Color.WHITE);
/*     */     
/*  95 */     oSB.setShader(Renderer.shaderAlpha);
/*  96 */     if (this.id >= 0) {
/*  97 */       Game.getCiv(this.id).getFlag().getTexture().bind(1);
/*     */     } else {
/*  99 */       ImageManager.getImage(Images.randomCivilizationFlag).getTexture().bind(1);
/*     */     } 
/* 101 */     Gdx.gl.glActiveTexture(33984);
/*     */     
/* 103 */     ImageManager.getImage(Images.flagRect2Mask).draw(oSB, 
/* 104 */         getPosX() + iTranslateX + CFG.PADDING * 2, getPosY() + getHeight() / 2 - ImageManager.getImage(Images.flagRect2).getHeight() / 2 + iTranslateY, ImageManager.getImage(Images.flagRect2).getWidth(), ImageManager.getImage(Images.flagRect2).getHeight());
/*     */     
/* 106 */     oSB.flush();
/* 107 */     oSB.setShader(Renderer.shaderDefault);
/* 108 */     ImageManager.getImage(Images.flagRect2).draw(oSB, getPosX() + iTranslateX + CFG.PADDING * 2, getPosY() + getHeight() / 2 - ImageManager.getImage(Images.flagRect2).getHeight() / 2 + iTranslateY, ImageManager.getImage(Images.flagRect2).getWidth(), ImageManager.getImage(Images.flagRect2).getHeight());
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 114 */     ((Image)Game.religionManager.religionImages.get(this.religionID)).draw(oSB, getPosX() + getWidth() - CFG.PADDING - this.maxW / 2 - this.religionW / 2 + iTranslateX, getPosY() + getHeight() / 2 - this.religionH / 2 + iTranslateY, this.religionW, this.religionH);
/*     */     
/* 116 */     drawText(oSB, iTranslateX, iTranslateY, isActive);
/*     */   }
/*     */   
/*     */   public void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 120 */     drawTextCivCapital(oSB, iTranslateX, iTranslateY, isActive);
/*     */   }
/*     */   
/*     */   public void drawTextCiv(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 124 */     Renderer.drawTextWithShadow(oSB, this.fontID, getTextToDraw(), getPosX() + CFG.PADDING * 4 + ImageManager.getImage(Images.flagRect2).getWidth() + iTranslateX, getPosY() + (getHeight() - CFG.TEXT_HEIGHT) / 2 + iTranslateY, getColor(isActive));
/*     */   }
/*     */   
/*     */   public void drawTextCivCapital(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 128 */     if (getIsHovered() && Game.getCiv(this.id).getCapitalProvinceID() >= 0) {
/* 129 */       Renderer.drawTextWithShadow(oSB, this.fontID, Game.getProvince(Game.getCiv(this.id).getCapitalProvinceID()).getProvinceName(), getPosX() + CFG.PADDING * 4 + ImageManager.getImage(Images.flagRect2).getWidth() + iTranslateX, getPosY() + (getHeight() - CFG.TEXT_HEIGHT) / 2 + iTranslateY, getColor(isActive));
/*     */     } else {
/*     */       
/* 132 */       Renderer.drawTextWithShadow(oSB, this.fontID, getTextToDraw(), getPosX() + CFG.PADDING * 4 + ImageManager.getImage(Images.flagRect2).getWidth() + iTranslateX, getPosY() + (getHeight() - CFG.TEXT_HEIGHT) / 2 + iTranslateY, getColor(isActive));
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public String getTextToDraw() {
/* 138 */     return this.sText;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getCurrent() {
/* 143 */     return this.id;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setIsHovered(boolean isHovered) {
/* 148 */     super.setIsHovered(isHovered);
/*     */     
/* 150 */     if (isHovered) {
/* 151 */       ProvinceDraw.drawProvincesCiv_HoveredFlagID = this.id;
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void actionElementPPM() {
/* 157 */     if (getCurrent() > 0 && Game.getCiv(getCurrent()).getCapitalProvinceID() >= 0 && getCurrent() == Game.getProvince(Game.getCiv(getCurrent()).getCapitalProvinceID()).getCivID())
/* 158 */       Game.mapCoords.centerToProvinceID(Game.getCiv(getCurrent()).getCapitalProvinceID()); 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\textStatic\Text_StaticBG_ID_FlagCiv_Religion.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */