/*     */ package aoc.kingdoms.lukasz.menu_element.pieChart;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.map.ResourcesManager;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.textures.Image;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ 
/*     */ public class PieChart_WithStatsResources
/*     */   extends PieChart_WithStats
/*     */ {
/*     */   public PieChart_WithStatsResources(int iPosX, int iPosY, int iWidth, int iHeight, PieChart_Data nPieChartData, MenuElement_Hover menuElementHover) {
/*  19 */     super(iPosX, iPosY, iWidth, iHeight, nPieChartData, menuElementHover, 1.0F);
/*     */   }
/*     */ 
/*     */   
/*     */   public void initPieChartStats() {
/*  24 */     this.typeOfElement = MenuElement_Type.PIECHART_WITH_STATS;
/*     */     
/*  26 */     updateScrollable_Y();
/*     */     
/*     */     try {
/*  29 */       float tempMaxWidth = 0.0F;
/*     */       
/*  31 */       for (int i = 0; i < this.pieChartData.getPieChartValuesSize(); i++) {
/*  32 */         Renderer.glyphLayout.setText(Renderer.fontMain.get(this.fontID), "" + CFG.getPercentage(this.pieChartData.getPieChartValue(i).getPercentage(), 5) + "%");
/*     */         
/*  34 */         if (tempMaxWidth < Renderer.glyphLayout.width) {
/*  35 */           tempMaxWidth = Renderer.glyphLayout.width;
/*     */         }
/*     */       } 
/*     */       
/*  39 */       this.statsExtraWidth = (int)(tempMaxWidth * this.TEXT_SCALE) + CFG.PADDING * 4 + (int)(getStatsImageWidth() * CFG.TEXT_HEIGHT * this.TEXT_SCALE / getStatsImageHeight());
/*  40 */     } catch (IndexOutOfBoundsException ex) {
/*  41 */       this.statsExtraWidth = getWidth();
/*  42 */     } catch (IllegalArgumentException ex) {
/*  43 */       this.statsExtraWidth = getWidth();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Image getStatImage(int nID) {
/*  50 */     return ResourcesManager.resourceImages.get(nID);
/*     */   }
/*     */   
/*     */   public int getStatsImageWidth() {
/*  54 */     return ((Image)ResourcesManager.resourceImages.get(0)).getWidth();
/*     */   }
/*     */   
/*     */   public int getStatsImageHeight() {
/*  58 */     return ((Image)ResourcesManager.resourceImages.get(0)).getHeight();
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
/*  75 */       float tempFlagScale = (CFG.TEXT_HEIGHT * this.TEXT_SCALE + CFG.PADDING) / getStatsImageHeight();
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
/*  95 */           getStatImage(this.pieChartData.getPieChartValue(i).getDataID()).draw(oSB, nPosX + nWidth_LEFT + CFG.PADDING * 2 + CFG.COLOR_WIDTH + iTranslateX, nPosY + (int)(CFG.TEXT_HEIGHT * this.TEXT_SCALE + (CFG.PADDING * 2)) * i + CFG.PADDING * i - CFG.PADDING / 2 + (int)(CFG.TEXT_HEIGHT * this.TEXT_SCALE + (CFG.PADDING * 2)) / 2 - (int)(CFG.TEXT_HEIGHT * this.TEXT_SCALE / 2.0F) + iTranslateY, (int)(((Image)ResourcesManager.resourceImages.get(this.pieChartData.getPieChartValue(i).getDataID())).getWidth() * tempFlagScale), (int)(((Image)ResourcesManager.resourceImages.get(this.pieChartData.getPieChartValue(i).getDataID())).getHeight() * tempFlagScale));
/*  96 */         } catch (IndexOutOfBoundsException ex) {
/*  97 */           oSB.setColor(new Color(Colors.COLOR_UNKNOWN.r, Colors.COLOR_UNKNOWN.g, Colors.COLOR_UNKNOWN.b, 0.45F));
/*  98 */           ImageManager.getImage(Images.gradientHorizontal).draw(oSB, nPosX + nWidth_LEFT + CFG.PADDING + iTranslateX, nPosY + (int)(CFG.TEXT_HEIGHT * this.TEXT_SCALE + (CFG.PADDING * 2)) * i + CFG.PADDING * i + iTranslateY, CFG.COLOR_WIDTH + nWidth - nWidth_LEFT, (int)(CFG.TEXT_HEIGHT * this.TEXT_SCALE + (CFG.PADDING * 2)));
/*     */           
/* 100 */           oSB.setColor(new Color(Colors.COLOR_UNKNOWN.r, Colors.COLOR_UNKNOWN.g, Colors.COLOR_UNKNOWN.b, 0.2F));
/* 101 */           ImageManager.getImage(Images.gradientVertical).draw(oSB, nPosX + nWidth_LEFT + CFG.PADDING + iTranslateX, nPosY + (int)(CFG.TEXT_HEIGHT * this.TEXT_SCALE + (CFG.PADDING * 2)) * i + CFG.PADDING * i + iTranslateY, CFG.COLOR_WIDTH + nWidth - nWidth_LEFT, (int)(CFG.TEXT_HEIGHT * this.TEXT_SCALE + (CFG.PADDING * 2)) / 4);
/* 102 */           ImageManager.getImage(Images.gradientVertical).draw(oSB, nPosX + nWidth_LEFT + CFG.PADDING + iTranslateX, (int)(CFG.TEXT_HEIGHT * this.TEXT_SCALE + (CFG.PADDING * 2)) - (int)(CFG.TEXT_HEIGHT * this.TEXT_SCALE + (CFG.PADDING * 2)) / 4 + nPosY + (int)(CFG.TEXT_HEIGHT * this.TEXT_SCALE + (CFG.PADDING * 2)) * i + CFG.PADDING * i + iTranslateY, CFG.COLOR_WIDTH + nWidth - nWidth_LEFT, (int)(CFG.TEXT_HEIGHT * this.TEXT_SCALE + (CFG.PADDING * 2)) / 4, false, true);
/*     */           
/* 104 */           oSB.setColor(Color.WHITE);
/*     */         } 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 110 */         Renderer.drawTextWithShadow(oSB, this.fontID, "" + CFG.getPercentage(this.pieChartData.getPieChartValue(i).getPercentage(), 4) + "%", nPosX + nWidth_LEFT + (int)(getStatsImageWidth() * tempFlagScale) + CFG.PADDING * 3 + CFG.COLOR_WIDTH + iTranslateX, nPosY + (int)(CFG.TEXT_HEIGHT * this.TEXT_SCALE + (CFG.PADDING * 2)) * i + CFG.PADDING * i + (int)(CFG.TEXT_HEIGHT * this.TEXT_SCALE + (CFG.PADDING * 2)) / 2 - (int)(CFG.TEXT_HEIGHT * this.TEXT_SCALE / 2.0F) + iTranslateY, Colors.COLOR_TEXT_PIE_CHART_STATS);
/*     */       } 
/* 112 */       iTranslateY -= this.statsPosY;
/*     */       
/* 114 */       Renderer.resetFontScale();
/* 115 */       Renderer.clipView_End(oSB);
/*     */     } 
/*     */     
/* 118 */     PieChart_Renderer.pieChart_Frame.draw(oSB, nPosX + iTranslateX, nPosY + iTranslateY, this.iPieChartWidth, this.iPieChartHeight);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\pieChart\PieChart_WithStatsResources.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */