/*     */ package aoc.kingdoms.lukasz.menu_element;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.map.province.ProvinceDraw;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class Slider
/*     */   extends MenuElement
/*     */ {
/*     */   public int iMin;
/*     */   public int iMax;
/*  19 */   public int iCurrentPosX = -1;
/*     */   
/*  21 */   public String sText = null;
/*     */ 
/*     */   
/*     */   private int iCurrent;
/*     */   
/*  26 */   private int iTextWidth = -1;
/*  27 */   private int iTextHeight = -1;
/*     */ 
/*     */ 
/*     */   
/*  31 */   private long lTime = 0L;
/*  32 */   public int iDifference_CurrentPosX = 0;
/*  33 */   private int iDifference_PosX = 0;
/*     */ 
/*     */   
/*     */   public Slider() {}
/*     */ 
/*     */   
/*     */   public Slider(int iPosX, int iPosY, int iWidth, int iHeight, int iMin, int iMax, int iCurrent) {
/*  40 */     initSlider("", iPosX, iPosY, iWidth, iHeight, iMin, iMax, iCurrent);
/*     */   }
/*     */   
/*     */   public Slider(String sText, int iPosX, int iPosY, int iWidth, int iHeight, int iMin, int iMax, int iCurrent) {
/*  44 */     initSlider(sText, iPosX, iPosY, iWidth, iHeight, iMin, iMax, iCurrent);
/*     */   }
/*     */   
/*     */   public void initSlider(String sText, int iPosX, int iPosY, int iWidth, int iHeight, int iMin, int iMax, int iCurrent) {
/*  48 */     setPosX(iPosX);
/*  49 */     setPosY(iPosY);
/*  50 */     setWidth(iWidth);
/*  51 */     setHeight(iHeight);
/*     */     
/*  53 */     this.fontID = CFG.FONT_REGULAR_SMALL;
/*     */     
/*  55 */     this.sText = sText;
/*     */     
/*  57 */     this.iMin = iMin;
/*  58 */     this.iMax = iMax;
/*  59 */     this.iCurrent = iCurrent;
/*  60 */     updateSlider(-1);
/*     */     
/*  62 */     this.typeOfElement = MenuElement_Type.SLIDER;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {
/*  69 */     drawSliderBG(oSB, iTranslateX, iTranslateY, isActive, scrollableY);
/*     */     
/*  71 */     drawSliderText(oSB, iTranslateX, iTranslateY, isActive, scrollableY);
/*  72 */     drawSliderBorder(oSB, iTranslateX, iTranslateY, isActive, scrollableY);
/*     */ 
/*     */     
/*  75 */     oSB.setColor(Color.WHITE);
/*     */   }
/*     */   
/*     */   public final void drawSliderBG_UpdateAnimation() {
/*  79 */     if (this.iDifference_CurrentPosX != 0) {
/*  80 */       if (this.lTime == 0L) {
/*  81 */         this.lTime = CFG.currentTimeMillis;
/*     */       }
/*     */       
/*  84 */       this.iDifference_CurrentPosX = this.iDifference_PosX - (int)(this.iDifference_PosX * (float)(CFG.currentTimeMillis - this.lTime) / 375.0F);
/*     */       
/*  86 */       if (CFG.currentTimeMillis >= this.lTime + 375L) {
/*  87 */         this.iDifference_CurrentPosX = 0;
/*     */       }
/*     */     } 
/*     */   }
/*     */   
/*     */   public void drawSliderBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {
/*  93 */     drawSliderBG_UpdateAnimation();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 111 */     oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, 0.5F));
/* 112 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), 1.0F);
/*     */     
/* 114 */     oSB.setColor(new Color(ProvinceDraw.progressBar.r, ProvinceDraw.progressBar.g, ProvinceDraw.progressBar.b, 0.5F));
/* 115 */     Renderer.drawBoxProgress(oSB, Images.statsRectBG, getPosX() + iTranslateX, getPosY() + iTranslateY, this.iCurrentPosX + this.iDifference_CurrentPosX, getHeight(), getWidth());
/* 116 */     oSB.setColor(Color.WHITE);
/*     */     
/* 118 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_BG_BLUE.r, Colors.COLOR_GRADIENT_BG_BLUE.g, Colors.COLOR_GRADIENT_BG_BLUE.b, 0.2F));
/* 119 */     Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight());
/* 120 */     oSB.setColor(Color.WHITE);
/*     */   }
/*     */   
/*     */   public Color getColorLEFT() {
/* 124 */     return Colors.COLOR_SLIDER_LEFT_BG;
/*     */   }
/*     */   
/*     */   public Color getColorRIGHT() {
/* 128 */     return Colors.COLOR_SLIDER_RIGHT_BG;
/*     */   }
/*     */   
/*     */   public void drawSliderText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {
/* 132 */     Renderer.drawTextWithShadow(oSB, this.fontID, getDrawText(), getPosX() + getWidth() / 2 - getTextWidth() / 2 + iTranslateX, getPosY() + getHeight() / 2 - getTextHeight() / 2 + iTranslateY, new Color(0.945F, 0.945F, 0.945F, 1.0F));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void drawSliderBorder(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*     */ 
/*     */   
/*     */   public String getDrawText() {
/* 141 */     return this.sText + this.iCurrent;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void updateSlider(int nX) {
/* 147 */     if (nX >= 0) {
/* 148 */       nX -= getPosX();
/* 149 */       this.iCurrent = (int)(nX * 100.0F / getWidth() * (this.iMax - this.iMin) / 100.0F + this.iMin);
/*     */     } 
/*     */ 
/*     */     
/* 153 */     if (this.iCurrent < this.iMin) {
/* 154 */       this.iCurrent = this.iMin;
/* 155 */     } else if (this.iCurrent > this.iMax) {
/* 156 */       this.iCurrent = this.iMax;
/*     */     } 
/*     */ 
/*     */     
/* 160 */     updateCurrentPosX();
/*     */     
/* 162 */     updateTextWidth();
/*     */     
/* 164 */     this.iDifference_CurrentPosX = 0;
/* 165 */     this.iDifference_PosX = 0;
/*     */   }
/*     */   
/*     */   private final void updateCurrentPosX() {
/* 169 */     this.iCurrentPosX = (int)((this.iCurrent - this.iMin) * 100.0F / (this.iMax - this.iMin) * getWidth() / 100.0F);
/*     */   }
/*     */   
/*     */   public final void updateTextWidth() {
/* 173 */     Renderer.glyphLayout.setText(Renderer.fontMain.get(this.fontID), getDrawText());
/*     */     
/* 175 */     this.iTextWidth = (int)Renderer.glyphLayout.width;
/* 176 */     this.iTextHeight = (int)Renderer.glyphLayout.height;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final String getText() {
/* 183 */     return this.sText;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setText(String sText) {
/* 188 */     this.sText = sText;
/* 189 */     updateTextWidth();
/*     */   }
/*     */ 
/*     */   
/*     */   public void setCurrent(int nCurrent) {
/* 194 */     int tempCurr = this.iCurrentPosX;
/*     */     
/* 196 */     if (nCurrent > this.iMax) {
/* 197 */       this.iCurrent = this.iMax;
/* 198 */     } else if (nCurrent < this.iMin) {
/* 199 */       this.iCurrent = this.iMin;
/*     */     } else {
/* 201 */       this.iCurrent = nCurrent;
/*     */     } 
/*     */     
/* 204 */     updateCurrentPosX();
/* 205 */     updateTextWidth();
/*     */     
/* 207 */     if (tempCurr != this.iCurrentPosX) {
/* 208 */       this.lTime = 0L;
/* 209 */       this.iDifference_CurrentPosX = tempCurr - this.iCurrentPosX;
/* 210 */       this.iDifference_PosX = this.iDifference_CurrentPosX;
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public final int getCurrent() {
/* 216 */     return this.iCurrent;
/*     */   }
/*     */   
/*     */   public int getTextWidth() {
/* 220 */     return this.iTextWidth;
/*     */   }
/*     */   
/*     */   public final int getTextHeight() {
/* 224 */     return this.iTextHeight;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setMin(int iMin) {
/* 229 */     this.iMin = iMin;
/*     */     
/* 231 */     if (this.iCurrent < iMin) {
/* 232 */       this.iCurrent = iMin;
/* 233 */       updateTextWidth();
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void setMax(int iMax) {
/* 239 */     this.iMax = iMax;
/*     */     
/* 241 */     if (this.iCurrent > iMax) {
/* 242 */       this.iCurrent = iMax;
/* 243 */       updateTextWidth();
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public int getTextPos() {
/* 249 */     return this.iMax;
/*     */   }
/*     */ 
/*     */   
/*     */   public void scrollByWheel(int nScoll) {
/* 254 */     setCurrent(getCurrent() + nScoll);
/*     */     
/* 256 */     actionElement();
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean getScrollable() {
/* 261 */     return true;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\Slider.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */