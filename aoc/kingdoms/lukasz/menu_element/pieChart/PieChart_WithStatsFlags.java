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
/*     */ public class PieChart_WithStatsFlags
/*     */   extends PieChart_WithStats {
/*     */   public int flagWidth;
/*     */   public int flagHeight;
/*     */   
/*     */   public PieChart_WithStatsFlags(int iPosX, int iPosY, int iWidth, int iHeight, PieChart_Data nPieChartData, MenuElement_Hover menuElementHover) {
/*  20 */     super(iPosX, iPosY, iWidth, iHeight, nPieChartData, menuElementHover);
/*     */   }
/*     */ 
/*     */   
/*     */   public void initPieChartStats() {
/*  25 */     this.typeOfElement = MenuElement_Type.PIECHART_WITH_STATS;
/*     */     
/*  27 */     updateScrollable_Y();
/*     */     
/*  29 */     this.flagWidth = (int)(CFG.CIV_FLAG_WIDTH * getImageScale());
/*  30 */     this.flagHeight = (int)(CFG.CIV_FLAG_HEIGHT * getImageScale());
/*     */     
/*     */     try {
/*  33 */       float tempMaxWidth = 0.0F;
/*     */       
/*  35 */       for (int i = 0; i < this.pieChartData.getPieChartValuesSize(); i++) {
/*  36 */         Renderer.glyphLayout.setText(Renderer.fontMain.get(this.fontID), "" + CFG.getPercentage(this.pieChartData.getPieChartValue(i).getPercentage(), 5) + "%");
/*     */         
/*  38 */         if (tempMaxWidth < Renderer.glyphLayout.width) {
/*  39 */           tempMaxWidth = Renderer.glyphLayout.width;
/*     */         }
/*     */       } 
/*     */       
/*  43 */       this.statsExtraWidth = (int)(tempMaxWidth * this.TEXT_SCALE) + CFG.PADDING * 4 + this.flagWidth;
/*  44 */     } catch (IndexOutOfBoundsException ex) {
/*  45 */       this.statsExtraWidth = getWidth();
/*  46 */     } catch (IllegalArgumentException ex) {
/*  47 */       this.statsExtraWidth = getWidth();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public int getStatsImageWidth() {
/*  54 */     return this.flagWidth;
/*     */   }
/*     */   
/*     */   public int getStatsImageHeight() {
/*  58 */     return this.flagHeight;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void drawPieChart(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY, int nPosX, int nPosY, int nWidth, int nHeight, int nWidth_LEFT) {
/*  65 */     Renderer.pieChartRenderer.draw(oSB, getPieChartBackground(), nPosX + iTranslateX, nPosY + iTranslateY, this.iPieChartWidth, this.iPieChartHeight, this.pieChartData, (isActive || getIsHovered()), animationPerc());
/*     */     
/*  67 */     if (this.isDescriptionActive || this.hideAnimation) {
/*  68 */       if (!Renderer.clipView_Start(oSB, nPosX + iTranslateX, CFG.GAME_HEIGHT - nPosY - iTranslateY, nWidth, -nHeight)) {
/*     */         return;
/*     */       }
/*     */       
/*  72 */       Renderer.setFontScale(this.TEXT_SCALE);
/*  73 */       iTranslateY += this.statsPosY;
/*     */       
/*  75 */       float tempFlagScale = CFG.TEXT_HEIGHT * this.TEXT_SCALE / getStatsImageHeight();
/*     */       
/*  77 */       for (int i = 0; i < this.pieChartData.getPieChartValuesSize(); i++) {
/*     */         try {
/*  79 */           oSB.setColor(new Color(this.pieChartData.getPieChartValue_ColorR(i), this.pieChartData.getPieChartValue_ColorG(i), this.pieChartData.getPieChartValue_ColorB(i), 0.725F));
/*  80 */           Images.pix.draw(oSB, nPosX + nWidth_LEFT + CFG.PADDING + iTranslateX, nPosY + (int)(CFG.TEXT_HEIGHT * this.TEXT_SCALE + (CFG.PADDING * 2)) * i + CFG.PADDING * i + iTranslateY, CFG.COLOR_WIDTH, (int)(CFG.TEXT_HEIGHT * this.TEXT_SCALE + (CFG.PADDING * 2)));
/*     */           
/*  82 */           oSB.setColor(new Color(this.pieChartData.getPieChartValue_ColorR(i), this.pieChartData.getPieChartValue_ColorG(i), this.pieChartData.getPieChartValue_ColorB(i), 0.425F));
/*  83 */           ImageManager.getImage(Images.gradientHorizontal).draw(oSB, nPosX + nWidth_LEFT + CFG.PADDING + iTranslateX, nPosY + (int)(CFG.TEXT_HEIGHT * this.TEXT_SCALE + (CFG.PADDING * 2)) * i + CFG.PADDING * i + iTranslateY, CFG.COLOR_WIDTH + nWidth - nWidth_LEFT, (int)(CFG.TEXT_HEIGHT * this.TEXT_SCALE + (CFG.PADDING * 2)));
/*     */           
/*  85 */           oSB.setColor(new Color(this.pieChartData.getPieChartValue_ColorR(i), this.pieChartData.getPieChartValue_ColorG(i), this.pieChartData.getPieChartValue_ColorB(i), 0.3F));
/*  86 */           ImageManager.getImage(Images.gradientVertical).draw(oSB, nPosX + nWidth_LEFT + CFG.PADDING + iTranslateX, nPosY + (int)(CFG.TEXT_HEIGHT * this.TEXT_SCALE + (CFG.PADDING * 2)) * i + CFG.PADDING * i + iTranslateY, CFG.COLOR_WIDTH + nWidth - nWidth_LEFT, (int)(CFG.TEXT_HEIGHT * this.TEXT_SCALE + (CFG.PADDING * 2)) / 4);
/*     */ 
/*     */           
/*  89 */           ImageManager.getImage(Images.gradientVertical).draw(oSB, nPosX + nWidth_LEFT + CFG.PADDING + iTranslateX, nPosY + (int)(CFG.TEXT_HEIGHT * this.TEXT_SCALE + (CFG.PADDING * 2)) * i + CFG.PADDING * i + iTranslateY + (int)(CFG.TEXT_HEIGHT * this.TEXT_SCALE + (CFG.PADDING * 2)) - (int)(CFG.TEXT_HEIGHT * this.TEXT_SCALE + (CFG.PADDING * 2)) / 4, CFG.COLOR_WIDTH + nWidth - nWidth_LEFT, (int)(CFG.TEXT_HEIGHT * this.TEXT_SCALE + (CFG.PADDING * 2)) / 4, false, true);
/*     */ 
/*     */ 
/*     */           
/*  93 */           oSB.setColor(Color.WHITE);
/*     */           
/*  95 */           Game.getCiv(this.pieChartData.getCivID(i)).getFlag().draw(oSB, nPosX + nWidth_LEFT + CFG.PADDING * 2 + CFG.COLOR_WIDTH + iTranslateX, nPosY + (int)(CFG.TEXT_HEIGHT * this.TEXT_SCALE + (CFG.PADDING * 2)) * i + CFG.PADDING * i + (int)(CFG.TEXT_HEIGHT * this.TEXT_SCALE + (CFG.PADDING * 2)) / 2 - (int)(CFG.TEXT_HEIGHT * this.TEXT_SCALE / 2.0F) + iTranslateY, this.flagWidth, this.flagHeight);
/*  96 */           ImageManager.getImage(Images.flag_rect).draw(oSB, nPosX + nWidth_LEFT + CFG.PADDING * 2 + CFG.COLOR_WIDTH + iTranslateX, nPosY + (int)(CFG.TEXT_HEIGHT * this.TEXT_SCALE + (CFG.PADDING * 2)) * i + CFG.PADDING * i + (int)(CFG.TEXT_HEIGHT * this.TEXT_SCALE + (CFG.PADDING * 2)) / 2 - (int)(CFG.TEXT_HEIGHT * this.TEXT_SCALE / 2.0F) + iTranslateY, this.flagWidth, this.flagHeight);
/*  97 */         } catch (IndexOutOfBoundsException ex) {
/*  98 */           oSB.setColor(new Color(Colors.COLOR_UNKNOWN.r, Colors.COLOR_UNKNOWN.g, Colors.COLOR_UNKNOWN.b, 0.45F));
/*  99 */           ImageManager.getImage(Images.gradientHorizontal).draw(oSB, nPosX + nWidth_LEFT + CFG.PADDING + iTranslateX, nPosY + (int)(CFG.TEXT_HEIGHT * this.TEXT_SCALE + (CFG.PADDING * 2)) * i + CFG.PADDING * i + iTranslateY, CFG.COLOR_WIDTH + nWidth - nWidth_LEFT, (int)(CFG.TEXT_HEIGHT * this.TEXT_SCALE + (CFG.PADDING * 2)));
/*     */           
/* 101 */           oSB.setColor(new Color(Colors.COLOR_UNKNOWN.r, Colors.COLOR_UNKNOWN.g, Colors.COLOR_UNKNOWN.b, 0.2F));
/* 102 */           ImageManager.getImage(Images.gradientVertical).draw(oSB, nPosX + nWidth_LEFT + CFG.PADDING + iTranslateX, nPosY + (int)(CFG.TEXT_HEIGHT * this.TEXT_SCALE + (CFG.PADDING * 2)) * i + CFG.PADDING * i + iTranslateY, CFG.COLOR_WIDTH + nWidth - nWidth_LEFT, (int)(CFG.TEXT_HEIGHT * this.TEXT_SCALE + (CFG.PADDING * 2)) / 4);
/* 103 */           ImageManager.getImage(Images.gradientVertical).draw(oSB, nPosX + nWidth_LEFT + CFG.PADDING + iTranslateX, (int)(CFG.TEXT_HEIGHT * this.TEXT_SCALE + (CFG.PADDING * 2)) - (int)(CFG.TEXT_HEIGHT * this.TEXT_SCALE + (CFG.PADDING * 2)) / 4 + nPosY + (int)(CFG.TEXT_HEIGHT * this.TEXT_SCALE + (CFG.PADDING * 2)) * i + CFG.PADDING * i + iTranslateY, CFG.COLOR_WIDTH + nWidth - nWidth_LEFT, (int)(CFG.TEXT_HEIGHT * this.TEXT_SCALE + (CFG.PADDING * 2)) / 4, false, true);
/*     */           
/* 105 */           oSB.setColor(Color.WHITE);
/*     */         } 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 111 */         Renderer.drawTextWithShadow(oSB, this.fontID, "" + CFG.getPercentage(this.pieChartData.getPieChartValue(i).getPercentage(), 5) + "%", nPosX + nWidth_LEFT + this.flagWidth + CFG.PADDING * 3 + CFG.COLOR_WIDTH + iTranslateX, nPosY + (int)(CFG.TEXT_HEIGHT * this.TEXT_SCALE + (CFG.PADDING * 2)) * i + CFG.PADDING * i + (int)(CFG.TEXT_HEIGHT * this.TEXT_SCALE + (CFG.PADDING * 2)) / 2 - (int)(CFG.TEXT_HEIGHT * this.TEXT_SCALE / 2.0F) + iTranslateY, Colors.COLOR_TEXT_PIE_CHART_STATS);
/*     */       } 
/* 113 */       iTranslateY -= this.statsPosY;
/*     */       
/* 115 */       Renderer.resetFontScale();
/* 116 */       Renderer.clipView_End(oSB);
/*     */     } 
/*     */     
/* 119 */     PieChart_Renderer.pieChart_Frame.draw(oSB, nPosX + iTranslateX, nPosY + iTranslateY, this.iPieChartWidth, this.iPieChartHeight);
/*     */   }
/*     */   
/*     */   private final float getImageScale() {
/* 123 */     return CFG.TEXT_HEIGHT_SMALL / CFG.CIV_FLAG_HEIGHT;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\pieChart\PieChart_WithStatsFlags.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */