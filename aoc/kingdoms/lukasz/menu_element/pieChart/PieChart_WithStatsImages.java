/*     */ package aoc.kingdoms.lukasz.menu_element.pieChart;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.textures.Image;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ 
/*     */ public class PieChart_WithStatsImages
/*     */   extends PieChart_WithStats
/*     */ {
/*     */   public PieChart_WithStatsImages(int iPosX, int iPosY, int iWidth, int iHeight, PieChart_Data nPieChartData, MenuElement_Hover menuElementHover) {
/*  18 */     super(iPosX, iPosY, iWidth, iHeight, nPieChartData, menuElementHover);
/*     */   }
/*     */ 
/*     */   
/*     */   public void initPieChartStats() {
/*  23 */     this.typeOfElement = MenuElement_Type.PIECHART_WITH_STATS;
/*     */     
/*  25 */     updateScrollable_Y();
/*     */     
/*     */     try {
/*  28 */       float tempMaxWidth = 0.0F;
/*     */       
/*  30 */       for (int i = 0; i < this.pieChartData.getPieChartValuesSize(); i++) {
/*  31 */         Renderer.glyphLayout.setText(Renderer.fontMain.get(this.fontID), "" + CFG.getPercentage(this.pieChartData.getPieChartValue(i).getPercentage(), 5) + "%");
/*     */         
/*  33 */         if (tempMaxWidth < Renderer.glyphLayout.width) {
/*  34 */           tempMaxWidth = Renderer.glyphLayout.width;
/*     */         }
/*     */       } 
/*     */       
/*  38 */       this.statsExtraWidth = (int)(tempMaxWidth * this.TEXT_SCALE) + CFG.PADDING * 4 + (int)(getStatsImageWidth() * CFG.TEXT_HEIGHT * this.TEXT_SCALE / getStatsImageHeight());
/*  39 */     } catch (IndexOutOfBoundsException ex) {
/*  40 */       this.statsExtraWidth = getWidth();
/*  41 */     } catch (IllegalArgumentException ex) {
/*  42 */       this.statsExtraWidth = getWidth();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Image getStatImage(int nID) {
/*  49 */     return ImageManager.getImage(Images.time);
/*     */   }
/*     */   
/*     */   public int getStatsImageWidth() {
/*  53 */     return getStatImage(0).getWidth();
/*     */   }
/*     */   
/*     */   public int getStatsImageHeight() {
/*  57 */     return getStatImage(0).getHeight();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void drawPieChart(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY, int nPosX, int nPosY, int nWidth, int nHeight, int nWidth_LEFT) {
/*  64 */     Renderer.pieChartRenderer.draw(oSB, getPieChartBackground(), nPosX + iTranslateX, nPosY + iTranslateY, this.iPieChartWidth, this.iPieChartHeight, this.pieChartData, (isActive || getIsHovered()), animationPerc());
/*     */     
/*  66 */     if (this.isDescriptionActive || this.hideAnimation) {
/*  67 */       if (!Renderer.clipView_Start(oSB, nPosX + iTranslateX, CFG.GAME_HEIGHT - nPosY - iTranslateY, nWidth, -nHeight)) {
/*     */         return;
/*     */       }
/*     */       
/*  71 */       Renderer.setFontScale(this.TEXT_SCALE);
/*  72 */       iTranslateY += this.statsPosY;
/*     */       
/*  74 */       float tempFlagScale = CFG.TEXT_HEIGHT * this.TEXT_SCALE / getStatsImageHeight();
/*     */       
/*  76 */       for (int i = 0; i < this.pieChartData.getPieChartValuesSize(); i++) {
/*     */         try {
/*  78 */           oSB.setColor(new Color(this.pieChartData.getPieChartValue_ColorR(i), this.pieChartData.getPieChartValue_ColorG(i), this.pieChartData.getPieChartValue_ColorB(i), 0.725F));
/*  79 */           Images.pix.draw(oSB, nPosX + nWidth_LEFT + CFG.PADDING + iTranslateX, nPosY + (int)(CFG.TEXT_HEIGHT * this.TEXT_SCALE + (CFG.PADDING * 2)) * i + CFG.PADDING * i + iTranslateY, CFG.COLOR_WIDTH, (int)(CFG.TEXT_HEIGHT * this.TEXT_SCALE + (CFG.PADDING * 2)));
/*     */           
/*  81 */           oSB.setColor(new Color(this.pieChartData.getPieChartValue_ColorR(i), this.pieChartData.getPieChartValue_ColorG(i), this.pieChartData.getPieChartValue_ColorB(i), 0.425F));
/*  82 */           ImageManager.getImage(Images.gradientHorizontal).draw(oSB, nPosX + nWidth_LEFT + CFG.PADDING + iTranslateX, nPosY + (int)(CFG.TEXT_HEIGHT * this.TEXT_SCALE + (CFG.PADDING * 2)) * i + CFG.PADDING * i + iTranslateY, CFG.COLOR_WIDTH + nWidth - nWidth_LEFT, (int)(CFG.TEXT_HEIGHT * this.TEXT_SCALE + (CFG.PADDING * 2)));
/*     */           
/*  84 */           oSB.setColor(new Color(this.pieChartData.getPieChartValue_ColorR(i), this.pieChartData.getPieChartValue_ColorG(i), this.pieChartData.getPieChartValue_ColorB(i), 0.3F));
/*  85 */           ImageManager.getImage(Images.gradientVertical).draw(oSB, nPosX + nWidth_LEFT + CFG.PADDING + iTranslateX, nPosY + (int)(CFG.TEXT_HEIGHT * this.TEXT_SCALE + (CFG.PADDING * 2)) * i + CFG.PADDING * i + iTranslateY, CFG.COLOR_WIDTH + nWidth - nWidth_LEFT, (int)(CFG.TEXT_HEIGHT * this.TEXT_SCALE + (CFG.PADDING * 2)) / 4);
/*     */ 
/*     */           
/*  88 */           ImageManager.getImage(Images.gradientVertical).draw(oSB, nPosX + nWidth_LEFT + CFG.PADDING + iTranslateX, nPosY + (int)(CFG.TEXT_HEIGHT * this.TEXT_SCALE + (CFG.PADDING * 2)) * i + CFG.PADDING * i + iTranslateY + (int)(CFG.TEXT_HEIGHT * this.TEXT_SCALE + (CFG.PADDING * 2)) - (int)(CFG.TEXT_HEIGHT * this.TEXT_SCALE + (CFG.PADDING * 2)) / 4, CFG.COLOR_WIDTH + nWidth - nWidth_LEFT, (int)(CFG.TEXT_HEIGHT * this.TEXT_SCALE + (CFG.PADDING * 2)) / 4, false, true);
/*     */ 
/*     */ 
/*     */           
/*  92 */           oSB.setColor(Color.WHITE);
/*     */           
/*  94 */           getStatImage(this.pieChartData.getPieChartValue(i).getDataID()).draw(oSB, nPosX + nWidth_LEFT + CFG.PADDING * 2 + CFG.COLOR_WIDTH + iTranslateX, nPosY + (int)(CFG.TEXT_HEIGHT * this.TEXT_SCALE + (CFG.PADDING * 2)) * i + CFG.PADDING * i + (int)(CFG.TEXT_HEIGHT * this.TEXT_SCALE + (CFG.PADDING * 2)) / 2 - (int)(CFG.TEXT_HEIGHT * this.TEXT_SCALE / 2.0F) + iTranslateY, (int)(getStatsImageWidth() * tempFlagScale), (int)(getStatsImageHeight() * tempFlagScale));
/*  95 */         } catch (IndexOutOfBoundsException ex) {
/*  96 */           oSB.setColor(new Color(Colors.COLOR_UNKNOWN.r, Colors.COLOR_UNKNOWN.g, Colors.COLOR_UNKNOWN.b, 0.45F));
/*  97 */           ImageManager.getImage(Images.gradientHorizontal).draw(oSB, nPosX + nWidth_LEFT + CFG.PADDING + iTranslateX, nPosY + (int)(CFG.TEXT_HEIGHT * this.TEXT_SCALE + (CFG.PADDING * 2)) * i + CFG.PADDING * i + iTranslateY, CFG.COLOR_WIDTH + nWidth - nWidth_LEFT, (int)(CFG.TEXT_HEIGHT * this.TEXT_SCALE + (CFG.PADDING * 2)));
/*     */           
/*  99 */           oSB.setColor(new Color(Colors.COLOR_UNKNOWN.r, Colors.COLOR_UNKNOWN.g, Colors.COLOR_UNKNOWN.b, 0.2F));
/* 100 */           ImageManager.getImage(Images.gradientVertical).draw(oSB, nPosX + nWidth_LEFT + CFG.PADDING + iTranslateX, nPosY + (int)(CFG.TEXT_HEIGHT * this.TEXT_SCALE + (CFG.PADDING * 2)) * i + CFG.PADDING * i + iTranslateY, CFG.COLOR_WIDTH + nWidth - nWidth_LEFT, (int)(CFG.TEXT_HEIGHT * this.TEXT_SCALE + (CFG.PADDING * 2)) / 4);
/* 101 */           ImageManager.getImage(Images.gradientVertical).draw(oSB, nPosX + nWidth_LEFT + CFG.PADDING + iTranslateX, (int)(CFG.TEXT_HEIGHT * this.TEXT_SCALE + (CFG.PADDING * 2)) - (int)(CFG.TEXT_HEIGHT * this.TEXT_SCALE + (CFG.PADDING * 2)) / 4 + nPosY + (int)(CFG.TEXT_HEIGHT * this.TEXT_SCALE + (CFG.PADDING * 2)) * i + CFG.PADDING * i + iTranslateY, CFG.COLOR_WIDTH + nWidth - nWidth_LEFT, (int)(CFG.TEXT_HEIGHT * this.TEXT_SCALE + (CFG.PADDING * 2)) / 4, false, true);
/*     */           
/* 103 */           oSB.setColor(Color.WHITE);
/*     */         } 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 109 */         Renderer.drawTextWithShadow(oSB, this.fontID, "" + CFG.getPercentage(this.pieChartData.getPieChartValue(i).getPercentage(), 5) + "%", nPosX + nWidth_LEFT + (int)(getStatsImageWidth() * tempFlagScale) + CFG.PADDING * 3 + CFG.COLOR_WIDTH + iTranslateX, nPosY + (int)(CFG.TEXT_HEIGHT * this.TEXT_SCALE + (CFG.PADDING * 2)) * i + CFG.PADDING * i + (int)(CFG.TEXT_HEIGHT * this.TEXT_SCALE + (CFG.PADDING * 2)) / 2 - (int)(CFG.TEXT_HEIGHT * this.TEXT_SCALE / 2.0F) + iTranslateY, Colors.COLOR_TEXT_PIE_CHART_STATS);
/*     */       } 
/* 111 */       iTranslateY -= this.statsPosY;
/*     */       
/* 113 */       Renderer.resetFontScale();
/* 114 */       Renderer.clipView_End(oSB);
/*     */     } 
/*     */     
/* 117 */     PieChart_Renderer.pieChart_Frame.draw(oSB, nPosX + iTranslateX, nPosY + iTranslateY, this.iPieChartWidth, this.iPieChartHeight);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\pieChart\PieChart_WithStatsImages.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */