/*     */ package aoc.kingdoms.lukasz.menu_element.pieChart;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ 
/*     */ public class PieChart_WithStats
/*     */   extends PieChart
/*     */ {
/*  17 */   protected float TEXT_SCALE = 0.72F;
/*     */   
/*     */   protected static final int ANIMATION_TIME = 300;
/*  20 */   protected long lTime = 0L;
/*     */   
/*     */   protected boolean isDescriptionActive = true;
/*     */   
/*     */   protected boolean hideAnimation = false;
/*     */   protected boolean scrollable = false;
/*  26 */   protected int statsPosY = 0;
/*     */   
/*  28 */   protected int statsExtraWidth = 0;
/*     */ 
/*     */   
/*     */   public boolean enableHideStats = false;
/*     */ 
/*     */   
/*     */   public PieChart_WithStats(int iPosX, int iPosY, int iWidth, int iHeight, PieChart_Data nPieChartData, MenuElement_Hover menuElementHover) {
/*  35 */     super(iPosX, iPosY, iWidth, iHeight, nPieChartData, menuElementHover);
/*     */     
/*  37 */     initPieChartStats();
/*     */   }
/*     */   
/*     */   public PieChart_WithStats(int iPosX, int iPosY, int iWidth, int iHeight, PieChart_Data nPieChartData, MenuElement_Hover menuElementHover, float textScale) {
/*  41 */     super(iPosX, iPosY, iWidth, iHeight, nPieChartData, menuElementHover);
/*     */     
/*  43 */     this.TEXT_SCALE = textScale;
/*     */     
/*  45 */     initPieChartStats();
/*     */   }
/*     */   
/*     */   public void initPieChartStats() {
/*  49 */     this.typeOfElement = MenuElement_Type.PIECHART_WITH_STATS;
/*     */     
/*  51 */     updateScrollable_Y();
/*     */     
/*     */     try {
/*  54 */       float tempMaxWidth = 0.0F;
/*     */       
/*  56 */       for (int i = 0; i < this.pieChartData.getPieChartValuesSize(); i++) {
/*  57 */         Renderer.glyphLayout.setText(Renderer.fontMain.get(this.fontID), "" + CFG.getPercentage(this.pieChartData.getPieChartValue(i).getPercentage(), 5) + "%");
/*     */         
/*  59 */         if (tempMaxWidth < Renderer.glyphLayout.width) {
/*  60 */           tempMaxWidth = Renderer.glyphLayout.width;
/*     */         }
/*     */       } 
/*     */       
/*  64 */       this.statsExtraWidth = (int)(tempMaxWidth * this.TEXT_SCALE) + CFG.PADDING * 4;
/*  65 */     } catch (IndexOutOfBoundsException ex) {
/*  66 */       this.statsExtraWidth = super.getWidth();
/*  67 */     } catch (IllegalArgumentException ex) {
/*  68 */       this.statsExtraWidth = super.getWidth();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {
/*  76 */     drawPieChart(oSB, iTranslateX, iTranslateY, isActive, scrollableY, getPosX(), getPosY(), getWidth_StatsExtraWidth(super.getWidth()), getHeight_StatsExtraHeight(), this.iPieChartWidth);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void drawPieChart(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY, int nPosX, int nPosY, int nWidth, int nHeight, int nWidth_LEFT) {
/*  81 */     Renderer.pieChartRenderer.draw(oSB, getPieChartBackground(), nPosX + iTranslateX, nPosY + iTranslateY, this.iPieChartWidth, this.iPieChartHeight, this.pieChartData, (isActive || getIsHovered()), animationPerc());
/*     */     
/*  83 */     if (this.isDescriptionActive || this.hideAnimation) {
/*  84 */       if (!Renderer.clipView_Start(oSB, nPosX + iTranslateX, CFG.GAME_HEIGHT - nPosY - iTranslateY, nWidth, -nHeight)) {
/*     */         return;
/*     */       }
/*     */       
/*  88 */       Renderer.setFontScale(this.TEXT_SCALE);
/*  89 */       iTranslateY += this.statsPosY;
/*     */       
/*  91 */       for (int i = 0; i < this.pieChartData.getPieChartValuesSize(); i++) {
/*     */         try {
/*  93 */           oSB.setColor(new Color(this.pieChartData.getPieChartValue_ColorR(i), this.pieChartData.getPieChartValue_ColorG(i), this.pieChartData.getPieChartValue_ColorB(i), 0.725F));
/*  94 */           Images.pix.draw(oSB, nPosX + nWidth_LEFT + CFG.PADDING + iTranslateX, nPosY + (int)(CFG.TEXT_HEIGHT * this.TEXT_SCALE + (CFG.PADDING * 2)) * i + CFG.PADDING * i + iTranslateY, CFG.COLOR_WIDTH, (int)(CFG.TEXT_HEIGHT * this.TEXT_SCALE + (CFG.PADDING * 2)));
/*     */           
/*  96 */           oSB.setColor(new Color(this.pieChartData.getPieChartValue_ColorR(i), this.pieChartData.getPieChartValue_ColorG(i), this.pieChartData.getPieChartValue_ColorB(i), 0.425F));
/*  97 */           ImageManager.getImage(Images.gradientHorizontal).draw(oSB, nPosX + nWidth_LEFT + CFG.PADDING + iTranslateX, nPosY + (int)(CFG.TEXT_HEIGHT * this.TEXT_SCALE + (CFG.PADDING * 2)) * i + CFG.PADDING * i + iTranslateY, CFG.COLOR_WIDTH + nWidth - nWidth_LEFT, (int)(CFG.TEXT_HEIGHT * this.TEXT_SCALE + (CFG.PADDING * 2)));
/*     */           
/*  99 */           oSB.setColor(new Color(this.pieChartData.getPieChartValue_ColorR(i), this.pieChartData.getPieChartValue_ColorG(i), this.pieChartData.getPieChartValue_ColorB(i), 0.3F));
/* 100 */           ImageManager.getImage(Images.gradientVertical).draw(oSB, nPosX + nWidth_LEFT + CFG.PADDING + iTranslateX, nPosY + (int)(CFG.TEXT_HEIGHT * this.TEXT_SCALE + (CFG.PADDING * 2)) * i + CFG.PADDING * i + iTranslateY, CFG.COLOR_WIDTH + nWidth - nWidth_LEFT, (int)(CFG.TEXT_HEIGHT * this.TEXT_SCALE + (CFG.PADDING * 2)) / 4);
/*     */ 
/*     */           
/* 103 */           ImageManager.getImage(Images.gradientVertical).draw(oSB, nPosX + nWidth_LEFT + CFG.PADDING + iTranslateX, nPosY + (int)(CFG.TEXT_HEIGHT * this.TEXT_SCALE + (CFG.PADDING * 2)) * i + CFG.PADDING * i + iTranslateY + (int)(CFG.TEXT_HEIGHT * this.TEXT_SCALE + (CFG.PADDING * 2)) - (int)(CFG.TEXT_HEIGHT * this.TEXT_SCALE + (CFG.PADDING * 2)) / 4, CFG.COLOR_WIDTH + nWidth - nWidth_LEFT, (int)(CFG.TEXT_HEIGHT * this.TEXT_SCALE + (CFG.PADDING * 2)) / 4, false, true);
/*     */ 
/*     */ 
/*     */           
/* 107 */           oSB.setColor(Color.WHITE);
/* 108 */         } catch (IndexOutOfBoundsException ex) {
/* 109 */           oSB.setColor(new Color(Colors.COLOR_UNKNOWN.r, Colors.COLOR_UNKNOWN.g, Colors.COLOR_UNKNOWN.b, 0.725F));
/* 110 */           Images.pix.draw(oSB, nPosX + nWidth_LEFT + CFG.PADDING + iTranslateX, nPosY + (int)(CFG.TEXT_HEIGHT * this.TEXT_SCALE + (CFG.PADDING * 2)) * i + CFG.PADDING * i + iTranslateY, CFG.COLOR_WIDTH, (int)(CFG.TEXT_HEIGHT * this.TEXT_SCALE + (CFG.PADDING * 2)));
/*     */           
/* 112 */           oSB.setColor(new Color(Colors.COLOR_UNKNOWN.r, Colors.COLOR_UNKNOWN.g, Colors.COLOR_UNKNOWN.b, 0.45F));
/* 113 */           ImageManager.getImage(Images.gradientHorizontal).draw(oSB, nPosX + nWidth_LEFT + CFG.PADDING + iTranslateX, nPosY + (int)(CFG.TEXT_HEIGHT * this.TEXT_SCALE + (CFG.PADDING * 2)) * i + CFG.PADDING * i + iTranslateY, CFG.COLOR_WIDTH + nWidth - nWidth_LEFT, (int)(CFG.TEXT_HEIGHT * this.TEXT_SCALE + (CFG.PADDING * 2)));
/*     */           
/* 115 */           oSB.setColor(new Color(Colors.COLOR_UNKNOWN.r, Colors.COLOR_UNKNOWN.g, Colors.COLOR_UNKNOWN.b, 0.2F));
/* 116 */           ImageManager.getImage(Images.gradientVertical).draw(oSB, nPosX + nWidth_LEFT + CFG.PADDING + iTranslateX, nPosY + (int)(CFG.TEXT_HEIGHT * this.TEXT_SCALE + (CFG.PADDING * 2)) * i + CFG.PADDING * i + iTranslateY, CFG.COLOR_WIDTH + nWidth - nWidth_LEFT, (int)(CFG.TEXT_HEIGHT * this.TEXT_SCALE + (CFG.PADDING * 2)) / 4);
/* 117 */           ImageManager.getImage(Images.gradientVertical).draw(oSB, nPosX + nWidth_LEFT + CFG.PADDING + iTranslateX, (int)(CFG.TEXT_HEIGHT * this.TEXT_SCALE + (CFG.PADDING * 2)) - (int)(CFG.TEXT_HEIGHT * this.TEXT_SCALE + (CFG.PADDING * 2)) / 4 + nPosY + (int)(CFG.TEXT_HEIGHT * this.TEXT_SCALE + (CFG.PADDING * 2)) * i + CFG.PADDING * i + iTranslateY, CFG.COLOR_WIDTH + nWidth - nWidth_LEFT, (int)(CFG.TEXT_HEIGHT * this.TEXT_SCALE + (CFG.PADDING * 2)) / 4, false, true);
/*     */           
/* 119 */           oSB.setColor(Color.WHITE);
/*     */         } 
/*     */         
/* 122 */         Renderer.drawTextWithShadow(oSB, this.fontID, "" + CFG.getPercentage(this.pieChartData.getPieChartValue(i).getPercentage(), 5) + "%", nPosX + nWidth_LEFT + CFG.PADDING + CFG.PADDING + CFG.COLOR_WIDTH + iTranslateX, nPosY + (int)(CFG.TEXT_HEIGHT * this.TEXT_SCALE + (CFG.PADDING * 2)) * i + CFG.PADDING * i + (int)(CFG.TEXT_HEIGHT * this.TEXT_SCALE + (CFG.PADDING * 2)) / 2 - (int)(CFG.TEXT_HEIGHT * this.TEXT_SCALE / 2.0F) + iTranslateY, Colors.COLOR_TEXT_PIE_CHART_STATS);
/*     */       } 
/* 124 */       iTranslateY -= this.statsPosY;
/*     */       
/* 126 */       Renderer.resetFontScale();
/* 127 */       Renderer.clipView_End(oSB);
/*     */     } 
/*     */     
/* 130 */     PieChart_Renderer.pieChart_Frame.draw(oSB, nPosX + iTranslateX, nPosY + iTranslateY, this.iPieChartWidth, this.iPieChartHeight);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected final void updateScrollable_Y() {
/* 136 */     if (getMaxHeight() > getHeight_StatsExtraHeight()) {
/* 137 */       this.scrollable = true;
/*     */     } else {
/*     */       
/* 140 */       this.scrollable = false;
/* 141 */       this.statsPosY = 0;
/*     */     } 
/*     */   }
/*     */   
/*     */   protected final int getMaxHeight() {
/* 146 */     return (int)(CFG.TEXT_HEIGHT * this.TEXT_SCALE + (CFG.PADDING * 2)) * this.pieChartData.getPieChartValuesSize() + CFG.PADDING * (this.pieChartData.getPieChartValuesSize() - 1);
/*     */   }
/*     */ 
/*     */   
/*     */   public int getScrollPosY() {
/* 151 */     return this.statsPosY;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setScrollPosY(int nStatsPosY) {
/* 156 */     if (nStatsPosY > 0) {
/* 157 */       nStatsPosY = 0;
/* 158 */       Game.menuManager.setUpdateSliderMenuPosY(true);
/* 159 */     } else if (nStatsPosY < -getMaxHeight() + getHeight_StatsExtraHeight()) {
/* 160 */       nStatsPosY = -getMaxHeight() + getHeight_StatsExtraHeight();
/* 161 */       Game.menuManager.setUpdateSliderMenuPosY(true);
/*     */     } 
/*     */     
/* 164 */     if (this.statsPosY != nStatsPosY) {
/* 165 */       this.statsPosY = nStatsPosY;
/*     */     }
/*     */   }
/*     */   
/*     */   protected int getHeight_StatsExtraHeight() {
/* 170 */     return this.iPieChartHeight;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getWidth() {
/* 177 */     return getWidth_StatsExtraWidth(super.getWidth());
/*     */   }
/*     */   
/*     */   protected int getWidth_StatsExtraWidth(int nWidth) {
/* 181 */     if (this.isDescriptionActive) {
/* 182 */       if (this.lTime + 300L >= CFG.currentTimeMillis) {
/* 183 */         return nWidth + (int)(this.statsExtraWidth * (float)(CFG.currentTimeMillis - this.lTime) / 300.0F);
/*     */       }
/* 185 */       return nWidth + this.statsExtraWidth;
/*     */     } 
/*     */     
/* 188 */     if (this.hideAnimation) {
/* 189 */       if (this.lTime + 300L >= CFG.currentTimeMillis) {
/* 190 */         return nWidth + this.statsExtraWidth - (int)(this.statsExtraWidth * (float)(CFG.currentTimeMillis - this.lTime) / 300.0F);
/*     */       }
/* 192 */       this.hideAnimation = false;
/* 193 */       return nWidth;
/*     */     } 
/*     */ 
/*     */     
/* 197 */     return nWidth;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean getScrollable() {
/* 202 */     return this.scrollable;
/*     */   }
/*     */   
/*     */   public void setScrollable(boolean scrollable) {
/* 206 */     this.scrollable = scrollable;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean getDescription() {
/* 211 */     return this.isDescriptionActive;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setDescription(boolean isDescriptionActive) {
/* 216 */     if (this.enableHideStats) {
/* 217 */       this.isDescriptionActive = isDescriptionActive;
/*     */       
/* 219 */       if (getVisible()) {
/* 220 */         this.hideAnimation = !this.isDescriptionActive;
/* 221 */         this.lTime = CFG.currentTimeMillis;
/*     */       } else {
/*     */         
/* 224 */         this.lTime = 0L;
/*     */       } 
/*     */       
/* 227 */       this.animationTimer = CFG.currentTimeMillis - 37L;
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void scrollByWheel(int nScoll) {
/* 233 */     setScrollPosY(getScrollPosY() + nScoll);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\pieChart\PieChart_WithStats.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */