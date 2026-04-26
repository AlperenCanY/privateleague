/*     */ package aoc.kingdoms.lukasz.menu_element.graph;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement_Type;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.Gdx;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.BitmapFont;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ public class Graph
/*     */   extends MenuElement
/*     */ {
/*  22 */   protected static final Color GRAPH_BG_COLOR = new Color(0.17254902F, 0.14901961F, 0.13333334F, 1.0F);
/*     */   
/*  24 */   protected static final Color GRAPH_BORDERS_COLOR = new Color(0.078431375F, 0.11764706F, 0.17254902F, 1.0F);
/*  25 */   protected static final Color GRAPH_LINES_COLOR = new Color(0.9F, 0.9F, 0.9F, 0.1F);
/*     */   
/*  27 */   protected static final Color GRAPH_LINES_DESC = new Color(0.9F, 0.9F, 0.9F, 0.15F);
/*     */   
/*  29 */   protected static final Color GRAPH_LINE_COLOR = new Color(0.8235294F, 0.8235294F, 0.8235294F, 1.0F);
/*     */   
/*  31 */   protected static final Color TEXT_COLOR = new Color(0.9F, 0.9F, 0.9F, 1.0F);
/*  32 */   protected static final Color DATA_COLOR = new Color(0.6862745F, 0.6862745F, 0.6862745F, 1.0F);
/*     */   
/*  34 */   protected static float POINTS_TEXT_SCALE = 0.8F;
/*     */   
/*     */   protected List<GraphData> lData;
/*     */   
/*     */   public int iDataSize;
/*     */   
/*     */   public List<Integer> lSortedData;
/*     */   
/*     */   public List<Integer> lPointsPosX;
/*     */   
/*     */   public int iPointsPosXSize;
/*     */   
/*  46 */   public int iMaxSize = 0;
/*     */   
/*     */   public int iFixPosY;
/*     */   
/*  50 */   public int iHoveredID = -1; public static final int FONT_ID = 1;
/*     */   public int iZeroPosY;
/*     */   public int iMinPoint;
/*     */   public int iMinTextWidth;
/*     */   public int iWorstCivID;
/*     */   
/*     */   protected static final int getGraphButtonWidth() {
/*  57 */     return 0;
/*     */   }
/*     */   public int iMaxPoint; public int iMaxPoint_Text; public int iMaxTextWidth; public int iBestCivID; public float fAvaragePoint; public int iAvaragePosY;
/*     */   protected static final int getGraphButtonHeight() {
/*  61 */     return CFG.BUTTON_HEIGHT / 2;
/*     */   }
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
/*  80 */   public byte bDecimal = 0;
/*     */ 
/*     */   
/*     */   public boolean lessThanTen = false;
/*     */   
/*     */   public boolean split100 = false;
/*     */   
/*  87 */   public int iDescOfTurnID = 0;
/*     */   
/*     */   public int iWorstDescDataID;
/*     */   
/*     */   public int iWorstDescDataTextWidth;
/*     */   
/*     */   public int iBestDescDataID;
/*     */   
/*     */   public int iBestDescDataTextWidth;
/*     */   
/*     */   public String sTextX;
/*     */   
/*     */   public String sTextX2;
/*     */   
/*     */   public String sTextY;
/*     */   
/*     */   public int iWidthTextX;
/*     */   
/*     */   public int iWidthTextX2;
/*     */   public int iWidthTextY;
/*     */   public static final int ANIMATION_TIME = 250;
/* 108 */   public long lTime = 0L;
/*     */   
/*     */   public static final int AUTO_MOVE_TURN_TIME = 1450;
/* 111 */   public long lAuto_Move_Turn_Time = 0L;
/*     */ 
/*     */   
/*     */   public boolean moveable = false;
/*     */   
/* 116 */   public int iButtonsPosY = 0;
/*     */   
/* 118 */   public int iActiveButtonID = -1;
/*     */   
/*     */   public GraphType graphType;
/*     */ 
/*     */   
/*     */   public enum GraphType
/*     */   {
/* 125 */     PLAYER_INCOME,
/* 126 */     PLAYER_BALANCE,
/* 127 */     PLAYER_POPULATION,
/* 128 */     PLAYER_PRESTIGE;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Graph(String sTextX, String sTextY, int iPosX, int iPosY, int iWidth, int iHeight, boolean visible, int nLoadSize, GraphType graphType, boolean split100) {
/* 134 */     this.sTextX = sTextX;
/* 135 */     this.sTextY = sTextY;
/* 136 */     this.graphType = graphType;
/*     */     
/* 138 */     this.split100 = split100;
/*     */     
/* 140 */     List<Integer> nCivs = new ArrayList<>();
/*     */     
/* 142 */     if (graphType == GraphType.PLAYER_INCOME) {
/* 143 */       nCivs.add(Integer.valueOf(Game.player.iCivID));
/*     */     } else {
/*     */       
/* 146 */       nCivs.add(Integer.valueOf(Game.player.iCivID));
/*     */     } 
/*     */     
/* 149 */     ((BitmapFont)Renderer.fontMain.get(1)).getData().setScale(0.7F);
/*     */     
/* 151 */     Renderer.glyphLayout.setText(Renderer.fontMain.get(1), sTextX);
/* 152 */     this.iWidthTextX = (int)Renderer.glyphLayout.width;
/*     */     
/* 154 */     Renderer.glyphLayout.setText(Renderer.fontMain.get(1), sTextY);
/* 155 */     this.iWidthTextY = (int)Renderer.glyphLayout.width;
/*     */     
/* 157 */     ((BitmapFont)Renderer.fontMain.get(1)).getData().setScale(1.0F);
/*     */     
/* 159 */     setPosX(iPosX);
/* 160 */     setPosY(iPosY);
/* 161 */     setWidth(iWidth);
/* 162 */     setHeight(iHeight);
/*     */     
/* 164 */     setVisible(visible);
/*     */     
/* 166 */     this.lData = new ArrayList<>();
/* 167 */     this.lSortedData = new ArrayList<>();
/* 168 */     this.lPointsPosX = new ArrayList<>();
/*     */     
/* 170 */     this.iFixPosY = 0;
/*     */     
/* 172 */     this.typeOfElement = MenuElement_Type.GRAPH;
/*     */     int i;
/* 174 */     for (i = 0; i < nCivs.size(); i++) {
/* 175 */       addData(new GraphData(((Integer)nCivs.get(i)).intValue(), new ArrayList<>(), 0));
/*     */     }
/*     */     
/* 178 */     for (i = 0; i < nLoadSize && i < this.lData.size(); i++) {
/* 179 */       loadData(i);
/*     */     }
/*     */     
/* 182 */     this.iDataSize = this.lData.size();
/*     */   }
/*     */   
/*     */   protected void loadData(int i) {
/* 186 */     int nStartTurnID = 0;
/*     */     
/* 188 */     List<Integer> tempPoints = new ArrayList<>();
/*     */     
/* 190 */     if (this.graphType == GraphType.PLAYER_INCOME) {
/* 191 */       for (int j = 0; j < Game.player.playerStats2.income.size(); j++) {
/* 192 */         tempPoints.add(Game.player.playerStats2.income.get(j));
/*     */       }
/*     */     }
/* 195 */     else if (this.graphType == GraphType.PLAYER_BALANCE) {
/* 196 */       for (int j = 0; j < Game.player.playerStats2.balance.size(); j++) {
/* 197 */         tempPoints.add(Game.player.playerStats2.balance.get(j));
/*     */       }
/*     */     }
/* 200 */     else if (this.graphType == GraphType.PLAYER_PRESTIGE) {
/* 201 */       for (int j = 0; j < Game.player.playerStats3.prestige.size(); j++) {
/* 202 */         tempPoints.add(Game.player.playerStats3.prestige.get(j));
/*     */       }
/*     */     }
/* 205 */     else if (this.graphType == GraphType.PLAYER_POPULATION) {
/* 206 */       for (int j = 0; j < Game.player.playerStats3.population.size(); j++) {
/* 207 */         tempPoints.add(Game.player.playerStats3.population.get(j));
/*     */       }
/*     */     } else {
/*     */       
/* 211 */       for (int a = 0; a < 5; a++) {
/* 212 */         tempPoints.add(Integer.valueOf(100 + Game.oR.nextInt(1 + Game.oR.nextInt(1 + Game.oR.nextInt(100)))));
/*     */       }
/*     */     } 
/*     */     
/* 216 */     if (tempPoints.size() > 0) {
/* 217 */       this.lData.set(i, new GraphData(((GraphData)this.lData.get(i)).getCivID(), tempPoints, nStartTurnID));
/* 218 */       ((GraphData)this.lData.get(i)).setDrawData(true);
/*     */       
/* 220 */       updateMoveable();
/* 221 */       buildGraph();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void updateHover(int nPosX, int nPosY, int menuPosX, int menuPosY) {
/* 229 */     for (int i = 0; i < this.iDataSize; i++) {
/* 230 */       if (getPosX() + getWidth() - getGraphButtonWidth() + menuPosX <= nPosX && getPosX() + getWidth() + menuPosX >= nPosX && 
/* 231 */         getButtonsPosY(i) + this.iButtonsPosY + menuPosY <= nPosY && getButtonsPosY(i) + getGraphButtonHeight() + this.iButtonsPosY + menuPosY >= nPosY) {
/* 232 */         setHoveredID(((Integer)this.lSortedData.get(i)).intValue());
/*     */         
/*     */         return;
/*     */       } 
/*     */     } 
/*     */     
/* 238 */     setHoveredID(-1);
/*     */   }
/*     */   
/*     */   public final void setHoveredID(int nHoveredID) {
/* 242 */     if (this.iHoveredID != nHoveredID) {
/* 243 */       this.iHoveredID = nHoveredID;
/* 244 */       buildElementHover();
/*     */     } 
/*     */   }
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
/*     */   public void buildElementHover() {}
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
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {
/* 279 */     if (this.lAuto_Move_Turn_Time + 1450L < CFG.currentTimeMillis) {
/* 280 */       incrementTurnDescInfo();
/*     */     }
/*     */ 
/*     */     
/* 284 */     oSB.setColor(Color.WHITE);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 291 */     oSB.setColor(new Color(0.06666667F, 0.07450981F, 0.09019608F, 1.0F));
/* 292 */     Renderer.drawBox2(oSB, -2 + getPosX() + (int)(CFG.TEXT_HEIGHT * 0.7F) + CFG.PADDING * 2 + iTranslateX, -2 + 
/* 293 */         getPosY() + iTranslateY, 4 + 
/* 294 */         getGraphWidth() - (int)(CFG.TEXT_HEIGHT * 0.7F) - CFG.PADDING * 2, 4 + 
/* 295 */         getHeight() - (int)(CFG.TEXT_HEIGHT * 0.7F) - CFG.PADDING * 2, 1.0F);
/*     */     
/* 297 */     oSB.setColor(new Color(1.0F, 1.0F, 1.0F, 0.75F));
/* 298 */     ImageManager.getImage(Images.graphBG).draw2(oSB, getPosX() + (int)(CFG.TEXT_HEIGHT * 0.7F) + CFG.PADDING * 2 + iTranslateX, getPosY() + iTranslateY, getGraphWidth() - (int)(CFG.TEXT_HEIGHT * 0.7F) - CFG.PADDING * 2, getHeight() - (int)(CFG.TEXT_HEIGHT * 0.7F) - CFG.PADDING * 2);
/*     */     
/* 300 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 0.8F));
/* 301 */     ImageManager.getImage(Images.gradientVertical).draw(oSB, getPosX() + (int)(CFG.TEXT_HEIGHT * 0.7F) + CFG.PADDING * 2 + iTranslateX, getPosY() + iTranslateY, getGraphWidth() - (int)(CFG.TEXT_HEIGHT * 0.7F) - CFG.PADDING * 2, getHeight() - (int)(CFG.TEXT_HEIGHT * 0.7F) - CFG.PADDING * 2, false, true);
/* 302 */     Images.gradientXY.draw(oSB, getPosX() + (int)(CFG.TEXT_HEIGHT * 0.7F) + CFG.PADDING * 2 + iTranslateX, getPosY() + iTranslateY, getGraphWidth() - (int)(CFG.TEXT_HEIGHT * 0.7F) - CFG.PADDING * 2, getHeight() - (int)(CFG.TEXT_HEIGHT * 0.7F) - CFG.PADDING * 2);
/*     */ 
/*     */     
/* 305 */     ((BitmapFont)Renderer.fontMain.get(1)).getData().setScale(0.8F);
/*     */     
/* 307 */     Renderer.drawTextWithShadowRotated(oSB, 1, this.sTextY, getPosX() - 2 + CFG.PADDING + iTranslateX, getPosY() + getHeight() / 2 + this.iWidthTextY / 2 + iTranslateY, Colors.HOVER_GOLD, 90.0F);
/* 308 */     Renderer.drawTextWithShadow(oSB, 1, this.sTextX, getPosX() + (int)(CFG.TEXT_HEIGHT * 0.8F) + CFG.PADDING * 2 + CFG.PADDING * 2 + iTranslateX, getPosY() + 2 + getHeight() - CFG.PADDING - (int)(CFG.TEXT_HEIGHT * 0.8F) + iTranslateY, DATA_COLOR);
/*     */ 
/*     */     
/* 311 */     ((BitmapFont)Renderer.fontMain.get(1)).getData().setScale(1.0F);
/*     */     
/* 313 */     oSB.setColor(GRAPH_LINES_DESC);
/* 314 */     ImageManager.getImage(Images.line_33).draw2(oSB, getPosX() + (int)(CFG.TEXT_HEIGHT * 0.7F) + CFG.PADDING * 2 + iTranslateX, getPosY() - this.iFixPosY + this.iAvaragePosY + iTranslateY, getGraphWidth() - (int)(CFG.TEXT_HEIGHT * 0.7F) - CFG.PADDING * 2);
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
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 336 */     if (getMinPoint() < 0 && this.iMaxPoint > 0) {
/* 337 */       oSB.setColor(GRAPH_LINES_COLOR);
/* 338 */       Images.pix.draw(oSB, getPosX() + (int)(CFG.TEXT_HEIGHT * 0.7F) + CFG.PADDING * 2 + 1 + iTranslateX, getPosY() - this.iFixPosY + this.iZeroPosY + iTranslateY, getGraphWidth() - (int)(CFG.TEXT_HEIGHT * 0.7F) - CFG.PADDING * 2 - 1);
/* 339 */       oSB.setColor(GRAPH_BORDERS_COLOR);
/* 340 */       Images.pix.draw(oSB, getPosX() + (int)(CFG.TEXT_HEIGHT * 0.7F) + CFG.PADDING * 2 + 1 + iTranslateX, getPosY() - 1 - this.iFixPosY + this.iZeroPosY + iTranslateY, CFG.PADDING - 1);
/*     */       
/* 342 */       ((BitmapFont)Renderer.fontMain.get(1)).getData().setScale(POINTS_TEXT_SCALE);
/*     */       
/* 344 */       Renderer.drawTextWithShadow(oSB, 1, "0", getPosX() + (int)(CFG.TEXT_HEIGHT * 0.7F) + CFG.PADDING * 2 + 1 + (int)(2.0F * CFG.GUI_SCALE) + iTranslateX, 
/* 345 */           getPosY() - (int)(2.0F * CFG.GUI_SCALE) - (int)(CFG.TEXT_HEIGHT * POINTS_TEXT_SCALE) - this.iFixPosY + this.iZeroPosY - 1 + iTranslateY, DATA_COLOR);
/*     */ 
/*     */       
/* 348 */       ((BitmapFont)Renderer.fontMain.get(1)).getData().setScale(1.0F);
/*     */     } 
/*     */     
/* 351 */     if (this.lTime + 250L > CFG.currentTimeMillis) {
/*     */       
/* 353 */       Renderer.clipView_Start(oSB, getPosX() + iTranslateX, CFG.GAME_HEIGHT - getPosY() - iTranslateY, (int)(getGraphWidth() * (float)(CFG.currentTimeMillis - this.lTime) / 250.0F), -getHeight());
/*     */       
/* 355 */       drawGraphData(oSB, iTranslateX, iTranslateY);
/*     */ 
/*     */       
/* 358 */       Renderer.clipView_End(oSB);
/*     */     } else {
/*     */       
/* 361 */       drawGraphData(oSB, iTranslateX, iTranslateY);
/*     */     } 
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
/*     */ 
/*     */ 
/*     */     
/* 383 */     oSB.setColor(GRAPH_BORDERS_COLOR);
/*     */ 
/*     */     
/* 386 */     Images.pix.draw(oSB, getPosX() + (int)(CFG.TEXT_HEIGHT * 0.7F) + CFG.PADDING * 2 + iTranslateX, getPosY() + iTranslateY, CFG.PADDING - 1);
/*     */     
/* 388 */     Images.pix.draw(oSB, getPosX() + (int)(CFG.TEXT_HEIGHT * 0.7F) + CFG.PADDING * 2 + iTranslateX, getPosY() - this.iFixPosY + this.iAvaragePosY + iTranslateY, CFG.PADDING - 1);
/*     */     
/* 390 */     Images.pix.draw(oSB, getPosX() + getGraphWidth() - 1 + iTranslateX, getPosY() + getHeight() - (int)(CFG.TEXT_HEIGHT * 0.7F) + CFG.PADDING * 2 - CFG.PADDING + 1 + iTranslateY, 1, CFG.PADDING - 1);
/*     */ 
/*     */     
/* 393 */     ((BitmapFont)Renderer.fontMain.get(1)).getData().setScale(POINTS_TEXT_SCALE);
/*     */     
/* 395 */     if (this.split100) {
/* 396 */       Renderer.drawTextWithShadow(oSB, 1, "" + CFG.getPrecision2(getMinPoint() / 100.0F, 10), getPosX() + (int)(CFG.TEXT_HEIGHT * 0.7F) + CFG.PADDING * 2 + 1 + (int)(2.0F * CFG.GUI_SCALE) + iTranslateX, 
/* 397 */           getPosY() + getHeight() - (int)(CFG.TEXT_HEIGHT * 0.7F) + CFG.PADDING * 2 - (int)(2.0F * CFG.GUI_SCALE) - (int)(CFG.TEXT_HEIGHT * POINTS_TEXT_SCALE) + iTranslateY, DATA_COLOR);
/*     */ 
/*     */       
/* 400 */       Renderer.drawTextWithShadow(oSB, 1, "" + CFG.getPrecision2(this.iMaxPoint_Text / 100.0F, 10), getPosX() + (int)(CFG.TEXT_HEIGHT * 0.7F) + CFG.PADDING * 2 + 1 + (int)(2.0F * CFG.GUI_SCALE) + iTranslateX, 
/* 401 */           getPosY() + 1 + (int)(2.0F * CFG.GUI_SCALE) + iTranslateY, DATA_COLOR);
/*     */     }
/*     */     else {
/*     */       
/* 405 */       Renderer.drawTextWithShadow(oSB, 1, "" + getMinPoint(), getPosX() + (int)(CFG.TEXT_HEIGHT * 0.7F) + CFG.PADDING * 2 + 1 + (int)(2.0F * CFG.GUI_SCALE) + iTranslateX, 
/* 406 */           getPosY() + getHeight() - (int)(CFG.TEXT_HEIGHT * 0.7F) + CFG.PADDING * 2 - (int)(2.0F * CFG.GUI_SCALE) - (int)(CFG.TEXT_HEIGHT * POINTS_TEXT_SCALE) + iTranslateY, DATA_COLOR);
/*     */ 
/*     */       
/* 409 */       Renderer.drawTextWithShadow(oSB, 1, "" + this.iMaxPoint_Text, getPosX() + (int)(CFG.TEXT_HEIGHT * 0.7F) + CFG.PADDING * 2 + 1 + (int)(2.0F * CFG.GUI_SCALE) + iTranslateX, 
/* 410 */           getPosY() + 1 + (int)(2.0F * CFG.GUI_SCALE) + iTranslateY, DATA_COLOR);
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 419 */     oSB.setColor(Color.WHITE);
/*     */     
/* 421 */     ((BitmapFont)Renderer.fontMain.get(1)).getData().setScale(1.0F);
/*     */ 
/*     */     
/* 424 */     oSB.setColor(Color.WHITE);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 430 */     oSB.setColor(GRAPH_BORDERS_COLOR);
/*     */     
/* 432 */     Images.pix.draw(oSB, getPosX() - 1 + (int)(CFG.TEXT_HEIGHT * 0.7F) + CFG.PADDING * 2 + iTranslateX, getPosY() + iTranslateY, 1, getHeight() - (int)(CFG.TEXT_HEIGHT * 0.7F) - CFG.PADDING * 2);
/* 433 */     Images.pix.draw(oSB, getPosX() - 1 + (int)(CFG.TEXT_HEIGHT * 0.7F) + CFG.PADDING * 2 + iTranslateX, getPosY() + getHeight() - (int)(CFG.TEXT_HEIGHT * 0.7F) - CFG.PADDING * 2 + iTranslateY, getGraphWidth() - (int)(CFG.TEXT_HEIGHT * 0.7F) - CFG.PADDING * 2 + 1, 1);
/*     */     
/* 435 */     Images.pix.draw(oSB, getPosX() + getGraphWidth() - CFG.PADDING + iTranslateX, getPosY() + iTranslateY, CFG.PADDING);
/* 436 */     Images.pix.draw(oSB, getPosX() - 1 + getGraphWidth() + iTranslateX, getPosY() + iTranslateY, 1, CFG.PADDING - 1);
/*     */ 
/*     */     
/* 439 */     Renderer.clipView_Start(oSB, getPosX() + iTranslateX, CFG.GAME_HEIGHT - getPosY() - iTranslateY, getWidth(), -(getHeight() - (int)(CFG.TEXT_HEIGHT * 0.7F) - CFG.PADDING * 2 + 2));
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
/* 450 */     Renderer.clipView_End(oSB);
/*     */     
/* 452 */     oSB.setColor(Color.WHITE);
/*     */   }
/*     */ 
/*     */   
/*     */   public final void drawGraphData(SpriteBatch oSB, int iTranslateX, int iTranslateY) {
/* 457 */     for (int i = 0, tempFixPosY = (getMinPoint() > 0) ? this.iFixPosY : this.iFixPosY; i < this.iDataSize; i++) {
/* 458 */       if (((GraphData)this.lData.get(i)).getDrawData()) {
/* 459 */         ((GraphData)this.lData.get(i)).draw(oSB, 
/* 460 */             getPosX() + (int)(CFG.TEXT_HEIGHT * 0.7F) + CFG.PADDING * 2 + iTranslateX, 
/* 461 */             getPosY() + iTranslateY, 
/* 462 */             getGraphWidth(), 
/* 463 */             getHeight(), this.lPointsPosX, i, 
/*     */             
/* 465 */             (this.iActiveButtonID >= 0) ? ((((Integer)this.lSortedData.get(this.iActiveButtonID)).intValue() == i)) : ((this.iHoveredID >= 0) ? ((((Integer)this.lSortedData.get(this.iHoveredID)).intValue() == i)) : false), tempFixPosY);
/*     */       }
/* 467 */       else if (((GraphData)this.lData.get(i)).getBackAnimation()) {
/* 468 */         if (((GraphData)this.lData.get(i)).getTime() + 450L <= CFG.currentTimeMillis) {
/* 469 */           ((GraphData)this.lData.get(i)).setBackAnimation(false);
/*     */         } else {
/*     */           
/* 472 */           ((GraphData)this.lData.get(i)).drawAnimation(oSB, 
/* 473 */               getPosX() + (int)(CFG.TEXT_HEIGHT * 0.7F) + CFG.PADDING * 2 + iTranslateX, 
/* 474 */               getPosY() + iTranslateY, 
/* 475 */               getGraphWidth(), 
/* 476 */               getHeight(), this.lPointsPosX, i, (this.iActiveButtonID == ((Integer)this.lSortedData
/*     */               
/* 478 */               .get(i)).intValue() || this.iHoveredID == ((Integer)this.lSortedData.get(i)).intValue()), tempFixPosY);
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected final void setData(List<GraphData> nData) {
/* 487 */     this.lData.clear();
/*     */     
/* 489 */     for (int i = 0; i < nData.size(); i++) {
/* 490 */       this.lData.add(nData.get(i));
/*     */     }
/*     */     
/* 493 */     this.iDataSize = this.lData.size();
/*     */     
/* 495 */     buildGraph();
/*     */   }
/*     */   
/*     */   protected final void addData(GraphData nData) {
/* 499 */     for (int i = 0; i < this.iDataSize; i++) {
/* 500 */       if (((GraphData)this.lData.get(i)).getCivID() == nData.getCivID()) {
/*     */         return;
/*     */       }
/*     */     } 
/*     */     
/* 505 */     this.lData.add(nData);
/* 506 */     this.iDataSize = this.lData.size();
/*     */     
/* 508 */     updateMoveable();
/* 509 */     buildGraph();
/*     */ 
/*     */     
/* 512 */     sortCivsByLastPoint();
/*     */   }
/*     */   
/*     */   protected final void removeData(int iCivID) {
/* 516 */     if (this.iDataSize > 1) {
/* 517 */       for (int i = 0; i < this.iDataSize; i++) {
/* 518 */         if (((GraphData)this.lData.get(i)).getCivID() == iCivID) {
/* 519 */           this.lData.remove(i);
/* 520 */           this.iDataSize = this.lData.size();
/*     */           
/* 522 */           updateMoveable();
/* 523 */           buildGraph();
/* 524 */           updateButtonsInView();
/*     */           
/*     */           return;
/*     */         } 
/*     */       } 
/*     */     }
/* 530 */     sortCivsByLastPoint();
/*     */   }
/*     */ 
/*     */   
/*     */   public void setMin(int nCivID) {
/* 535 */     for (int i = 0; i < this.lData.size(); i++) {
/* 536 */       if (((GraphData)this.lData.get(i)).getCivID() == nCivID) {
/* 537 */         ((GraphData)this.lData.get(i)).setDrawData(!((GraphData)this.lData.get(i)).getDrawData());
/* 538 */         if (((GraphData)this.lData.get(i)).getDrawData()) {
/* 539 */           loadData(i);
/*     */         }
/*     */         break;
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void sortCivsByLastPoint() {
/* 549 */     this.lSortedData.clear();
/* 550 */     for (int i = 0; i < this.iDataSize; i++) {
/* 551 */       this.lSortedData.add(Integer.valueOf(i));
/*     */     }
/*     */   }
/*     */   
/*     */   public final int getDataLastPoint(int id) {
/*     */     try {
/* 557 */       return ((GraphData)this.lData.get(id)).getPointY(this.iPointsPosXSize - 1 - ((GraphData)this.lData.get(id)).getBeginTurnID());
/* 558 */     } catch (IndexOutOfBoundsException ex) {
/* 559 */       return 0;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void updateSlider(int nPosX) {
/* 567 */     updateMoveTurnTime();
/*     */   }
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
/*     */   protected final void updateDescInfo() {
/* 604 */     int tempBestResult = getMinPoint();
/* 605 */     int tempWorstResult = this.iMaxPoint;
/*     */     
/* 607 */     for (int i = 0; i < this.iDataSize; i++) {
/* 608 */       if (((GraphData)this.lData.get(i)).getDrawData() && this.iDescOfTurnID >= ((GraphData)this.lData.get(i)).getBeginTurnID() && this.iDescOfTurnID < ((GraphData)this.lData.get(i)).getBeginTurnID() + ((GraphData)this.lData.get(i)).getPointsSize()) {
/* 609 */         if (((GraphData)this.lData.get(i)).getPointY(this.iDescOfTurnID - ((GraphData)this.lData.get(i)).getBeginTurnID()) > tempBestResult) {
/* 610 */           tempBestResult = ((GraphData)this.lData.get(i)).getPointY(this.iDescOfTurnID - ((GraphData)this.lData.get(i)).getBeginTurnID());
/* 611 */           this.iBestDescDataID = i;
/*     */         } 
/*     */         
/* 614 */         if (((GraphData)this.lData.get(i)).getPointY(this.iDescOfTurnID - ((GraphData)this.lData.get(i)).getBeginTurnID()) <= tempWorstResult) {
/* 615 */           tempWorstResult = ((GraphData)this.lData.get(i)).getPointY(this.iDescOfTurnID - ((GraphData)this.lData.get(i)).getBeginTurnID());
/* 616 */           this.iWorstDescDataID = i;
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/* 621 */     ((BitmapFont)Renderer.fontMain.get(1)).getData().setScale(POINTS_TEXT_SCALE);
/*     */     
/* 623 */     Renderer.glyphLayout.setText(Renderer.fontMain.get(1), "" + ((GraphData)this.lData.get(this.iWorstDescDataID)).getPointY(this.iDescOfTurnID - ((GraphData)this.lData.get(this.iWorstDescDataID)).getBeginTurnID()));
/* 624 */     this.iWorstDescDataTextWidth = (int)Renderer.glyphLayout.width;
/*     */     
/* 626 */     Renderer.glyphLayout.setText(Renderer.fontMain.get(1), "" + ((GraphData)this.lData.get(this.iBestDescDataID)).getPointY(this.iDescOfTurnID - ((GraphData)this.lData.get(this.iBestDescDataID)).getBeginTurnID()));
/* 627 */     this.iBestDescDataTextWidth = (int)Renderer.glyphLayout.width;
/*     */     
/* 629 */     ((BitmapFont)Renderer.fontMain.get(1)).getData().setScale(1.0F);
/*     */     
/* 631 */     int tempRealTurnID = 1;
/*     */     
/* 633 */     if (this.iPointsPosXSize < Game_Calendar.TURN_ID) {
/* 634 */       tempRealTurnID = Game_Calendar.TURN_ID - this.iPointsPosXSize - 1 + this.iDescOfTurnID + 1;
/*     */     } else {
/* 636 */       tempRealTurnID = this.iDescOfTurnID + 1;
/*     */     } 
/*     */ 
/*     */     
/* 640 */     this.sTextX = Game_Calendar.getDate_ByTurnID(0);
/*     */     
/* 642 */     Renderer.glyphLayout.setText(Renderer.fontMain.get(1), this.sTextX);
/* 643 */     this.iWidthTextX = (int)Renderer.glyphLayout.width;
/*     */     
/* 645 */     updateMoveTurnTime();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected final void buildGraph() {
/* 651 */     this.iMinPoint = this.iMaxPoint = ((GraphData)this.lData.get(0)).getPointY(0);
/* 652 */     this.fAvaragePoint = 0.0F;
/*     */     
/* 654 */     this.iBestCivID = this.iWorstCivID = ((GraphData)this.lData.get(0)).getCivID();
/*     */     
/* 656 */     int tempAvarageSize = 0;
/* 657 */     this.iMaxSize = 0;
/*     */     int i;
/* 659 */     for (i = 0; i < this.iDataSize; i++) {
/* 660 */       if (((GraphData)this.lData.get(i)).getDrawData()) {
/* 661 */         float tempAverage = 0.0F;
/*     */         
/* 663 */         for (int j = 0; j < ((GraphData)this.lData.get(i)).getPointsSize(); j++) {
/* 664 */           if (((GraphData)this.lData.get(i)).getPointY(j) > this.iMaxPoint) {
/* 665 */             this.iMaxPoint = ((GraphData)this.lData.get(i)).getPointY(j);
/* 666 */             this.iBestCivID = ((GraphData)this.lData.get(i)).getCivID();
/*     */           } 
/*     */           
/* 669 */           if (((GraphData)this.lData.get(i)).getPointY(j) <= this.iMinPoint) {
/* 670 */             this.iMinPoint = ((GraphData)this.lData.get(i)).getPointY(j);
/* 671 */             this.iWorstCivID = ((GraphData)this.lData.get(i)).getCivID();
/*     */           } 
/*     */           
/* 674 */           tempAverage += ((GraphData)this.lData.get(i)).getPointY(j);
/*     */         } 
/*     */         
/* 677 */         this.fAvaragePoint += tempAverage / ((GraphData)this.lData.get(i)).getPointsSize();
/* 678 */         tempAvarageSize++;
/*     */         
/* 680 */         if (this.iMaxSize < ((GraphData)this.lData.get(i)).getPointsSize() + ((GraphData)this.lData.get(i)).getBeginTurnID()) {
/* 681 */           this.iMaxSize = ((GraphData)this.lData.get(i)).getPointsSize() + ((GraphData)this.lData.get(i)).getBeginTurnID();
/*     */         }
/*     */       } else {
/*     */         
/* 685 */         for (int j = 0; j < ((GraphData)this.lData.get(i)).getPointsSize(); j++) {
/* 686 */           if (((GraphData)this.lData.get(i)).getPointY(j) > this.iMaxPoint) {
/* 687 */             this.iMaxPoint = ((GraphData)this.lData.get(i)).getPointY(j);
/* 688 */             this.iBestCivID = ((GraphData)this.lData.get(i)).getCivID();
/*     */           } 
/*     */           
/* 691 */           if (((GraphData)this.lData.get(i)).getPointY(j) <= this.iMinPoint) {
/* 692 */             this.iMinPoint = ((GraphData)this.lData.get(i)).getPointY(j);
/* 693 */             this.iWorstCivID = ((GraphData)this.lData.get(i)).getCivID();
/*     */           } 
/*     */         } 
/*     */         
/* 697 */         if (this.iMaxSize < ((GraphData)this.lData.get(i)).getPointsSize() + ((GraphData)this.lData.get(i)).getBeginTurnID()) {
/* 698 */           this.iMaxSize = ((GraphData)this.lData.get(i)).getPointsSize() + ((GraphData)this.lData.get(i)).getBeginTurnID();
/*     */         }
/*     */       } 
/*     */     } 
/*     */     
/* 703 */     this.iMaxPoint_Text = this.iMaxPoint;
/* 704 */     this.iMaxPoint = (int)(this.iMaxPoint + this.iMaxPoint * 0.05F);
/*     */     
/* 706 */     this.fAvaragePoint /= tempAvarageSize;
/*     */     
/*     */     try {
/* 709 */       if (this.iMinPoint < 0) {
/* 710 */         this.iFixPosY = -((int)((getHeight() - (int)(CFG.TEXT_HEIGHT * 0.7F) - CFG.PADDING * 2) * 100.0F * getMinPoint() / (this.iMaxPoint - getMinPoint()) / 100.0F));
/*     */         
/* 712 */         this.iZeroPosY = (int)((getHeight() - (int)(CFG.TEXT_HEIGHT * 0.7F) - CFG.PADDING * 2) - (getHeight() - (int)(CFG.TEXT_HEIGHT * 0.7F) - CFG.PADDING * 2) * 0.0F / (this.iMaxPoint - getMinPoint()) / 100.0F);
/*     */       }
/* 714 */       else if (this.iMinPoint > 0) {
/* 715 */         this.iFixPosY = (int)((getHeight() - (int)(CFG.TEXT_HEIGHT * 0.7F) - CFG.PADDING * 2) - (getHeight() - (int)(CFG.TEXT_HEIGHT * 0.7F) - CFG.PADDING * 2) * 100.0F * getMinPoint() / (this.iMaxPoint - getMinPoint()) / 100.0F - (getHeight() - (int)(CFG.TEXT_HEIGHT * 0.7F) - CFG.PADDING * 2));
/*     */       } else {
/*     */         
/* 718 */         this.iFixPosY = 0;
/*     */       }
/*     */     
/* 721 */     } catch (ArithmeticException ex) {
/* 722 */       this.iFixPosY = 0;
/*     */     } 
/*     */     
/* 725 */     this.iAvaragePosY = (int)((getHeight() - (int)(CFG.TEXT_HEIGHT * 0.7F) - CFG.PADDING * 2) - (getHeight() - (int)(CFG.TEXT_HEIGHT * 0.7F) - CFG.PADDING * 2) * 100.0F * this.fAvaragePoint / (this.iMaxPoint - getMinPoint()) / 100.0F);
/* 726 */     roundAverage();
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 731 */     this.lPointsPosX.clear();
/*     */ 
/*     */     
/* 734 */     this.lPointsPosX.add(Integer.valueOf(0));
/*     */     
/* 736 */     for (i = 1; i < this.iMaxSize - 1; i++) {
/* 737 */       this.lPointsPosX.add(Integer.valueOf((int)((getGraphWidth() - (int)(CFG.TEXT_HEIGHT * 0.7F) - CFG.PADDING * 2) * 100.0F * i / (this.iMaxSize - 1) / 100.0F)));
/*     */     }
/*     */ 
/*     */     
/* 741 */     this.lPointsPosX.add(Integer.valueOf(getGraphWidth() - (int)(CFG.TEXT_HEIGHT * 0.7F) - CFG.PADDING * 2));
/*     */     
/* 743 */     this.iPointsPosXSize = this.lPointsPosX.size();
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 748 */     for (i = 0; i < this.iDataSize; i++) {
/* 749 */       ((GraphData)this.lData.get(i)).buildGraph(getHeight() - (int)(CFG.TEXT_HEIGHT * 0.7F) - CFG.PADDING * 2, getMinPoint(), this.iMaxPoint, this.lPointsPosX);
/*     */     }
/*     */ 
/*     */     
/* 753 */     ((BitmapFont)Renderer.fontMain.get(1)).getData().setScale(POINTS_TEXT_SCALE);
/*     */     
/* 755 */     Renderer.glyphLayout.setText(Renderer.fontMain.get(1), "" + this.iMinPoint);
/* 756 */     this.iMinTextWidth = (int)Renderer.glyphLayout.width;
/*     */     
/* 758 */     Renderer.glyphLayout.setText(Renderer.fontMain.get(1), "" + this.iMaxPoint_Text);
/* 759 */     this.iMaxTextWidth = (int)Renderer.glyphLayout.width;
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 764 */     ((BitmapFont)Renderer.fontMain.get(1)).getData().setScale(1.0F);
/*     */     
/* 766 */     updateDescInfo();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void updateButtonsInView() {
/* 772 */     for (int i = 0; i < this.iDataSize; i++) {
/* 773 */       if (getButtonsPosY(i) + this.iButtonsPosY >= 0 && getButtonsPosY(i) + this.iButtonsPosY <= getHeight()) {
/* 774 */         ((GraphData)this.lData.get(((Integer)this.lSortedData.get(i)).intValue())).setVisible(true);
/*     */       }
/* 776 */       else if (getButtonsPosY(i) + getGraphButtonHeight() + this.iButtonsPosY >= 0 && getButtonsPosY(i) + getGraphButtonHeight() + this.iButtonsPosY <= getHeight()) {
/* 777 */         ((GraphData)this.lData.get(((Integer)this.lSortedData.get(i)).intValue())).setVisible(true);
/*     */       } else {
/*     */         
/* 780 */         ((GraphData)this.lData.get(((Integer)this.lSortedData.get(i)).intValue())).setVisible(false);
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   protected final void updateMoveable() {
/* 786 */     if (getButtonsHeight() > getHeight()) {
/* 787 */       this.moveable = true;
/*     */     } else {
/* 789 */       this.moveable = false;
/* 790 */       this.iButtonsPosY = 0;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void setScrollPosY(int nPosY) {
/* 797 */     nPosY -= getPosY();
/*     */     
/* 799 */     for (int i = 0; i < this.iDataSize; i++) {
/* 800 */       if (getButtonsPosY(i) + this.iButtonsPosY <= nPosY && getButtonsPosY(i) + getGraphButtonHeight() + this.iButtonsPosY >= nPosY) {
/* 801 */         this.iActiveButtonID = i;
/* 802 */         Gdx.app.log("AoC", "" + this.iActiveButtonID);
/*     */         break;
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   public final void actionUp(int nPosY) {
/* 809 */     nPosY -= getPosY();
/*     */     
/* 811 */     if (this.iActiveButtonID >= 0 && 
/* 812 */       getButtonsPosY(this.iActiveButtonID) + this.iButtonsPosY <= nPosY && getButtonsPosY(this.iActiveButtonID) + getGraphButtonHeight() + this.iButtonsPosY >= nPosY) {
/* 813 */       if (!((GraphData)this.lData.get(((Integer)this.lSortedData.get(this.iActiveButtonID)).intValue())).getDrawData()) {
/* 814 */         ((GraphData)this.lData.get(((Integer)this.lSortedData.get(this.iActiveButtonID)).intValue())).setDrawData(!((GraphData)this.lData.get(((Integer)this.lSortedData.get(this.iActiveButtonID)).intValue())).getDrawData());
/* 815 */         if (((GraphData)this.lData.get(((Integer)this.lSortedData.get(this.iActiveButtonID)).intValue())).getDrawData()) {
/* 816 */           loadData(((Integer)this.lSortedData.get(this.iActiveButtonID)).intValue());
/*     */         }
/* 818 */         buildGraph();
/*     */       } else {
/* 820 */         int numOfActiveDatas = 0;
/*     */         
/* 822 */         for (int j = 0; j < this.iDataSize; j++) {
/* 823 */           if (((GraphData)this.lData.get(j)).getDrawData()) {
/* 824 */             numOfActiveDatas++;
/*     */           }
/*     */         } 
/*     */         
/* 828 */         if (numOfActiveDatas > 1) {
/* 829 */           ((GraphData)this.lData.get(((Integer)this.lSortedData.get(this.iActiveButtonID)).intValue())).setDrawData(!((GraphData)this.lData.get(((Integer)this.lSortedData.get(this.iActiveButtonID)).intValue())).getDrawData());
/* 830 */           if (((GraphData)this.lData.get(((Integer)this.lSortedData.get(this.iActiveButtonID)).intValue())).getDrawData()) {
/* 831 */             loadData(((Integer)this.lSortedData.get(this.iActiveButtonID)).intValue());
/*     */           }
/*     */           
/* 834 */           buildGraph();
/*     */         } 
/*     */       } 
/*     */     }
/*     */ 
/*     */     
/* 840 */     this.iActiveButtonID = -1;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getCurrent() {
/* 845 */     return this.iButtonsPosY;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setCurrent(int nButtonsPosY) {
/* 850 */     if (nButtonsPosY >= 0) {
/* 851 */       nButtonsPosY = 0;
/* 852 */     } else if (nButtonsPosY <= -(getButtonsHeight() - getHeight() - (int)(CFG.TEXT_HEIGHT * 0.7F) - CFG.PADDING * 2)) {
/* 853 */       nButtonsPosY = -(getButtonsHeight() - getHeight() - (int)(CFG.TEXT_HEIGHT * 0.7F) - CFG.PADDING * 2);
/*     */     } 
/*     */     
/* 856 */     if (this.iButtonsPosY != nButtonsPosY) {
/* 857 */       this.iButtonsPosY = nButtonsPosY;
/* 858 */       updateButtonsInView();
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean getMoveable() {
/* 864 */     return this.moveable;
/*     */   }
/*     */   
/*     */   public final int getButtonsPosY(int i) {
/* 868 */     return getGraphButtonHeight() * i + CFG.PADDING * i;
/*     */   }
/*     */   
/*     */   public final int getButtonsHeight() {
/* 872 */     return getGraphButtonHeight() * this.iDataSize + CFG.PADDING * (this.iDataSize - 1);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void roundAverage() {
/* 878 */     if (this.fAvaragePoint - (int)this.fAvaragePoint != 0.0F) {
/* 879 */       this.bDecimal = (byte)Math.round((this.fAvaragePoint - (int)this.fAvaragePoint) * 100.0F);
/* 880 */       this.fAvaragePoint -= this.fAvaragePoint - (int)this.fAvaragePoint;
/* 881 */       this.lessThanTen = false;
/* 882 */       if (this.bDecimal % 10 == 0) {
/* 883 */         this.bDecimal = (byte)(this.bDecimal / 10);
/* 884 */       } else if (this.bDecimal < 10) {
/* 885 */         this.lessThanTen = true;
/*     */       } 
/*     */     } else {
/* 888 */       this.bDecimal = 0;
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void setVisible(boolean isVisible) {
/* 894 */     if (isVisible) {
/* 895 */       if (this.iDescOfTurnID != 0) {
/* 896 */         updateSlider(0);
/*     */       }
/* 898 */       this.lTime = CFG.currentTimeMillis - 1L;
/* 899 */       updateMoveTurnTime();
/*     */     } else {
/*     */       
/* 902 */       this.lTime = 0L;
/* 903 */       this.iButtonsPosY = 0;
/*     */     } 
/*     */     
/* 906 */     super.setVisible(isVisible);
/* 907 */     setHoveredID(-1);
/*     */   }
/*     */   
/*     */   protected final int getGraphWidth() {
/* 911 */     return getWidth() - getGraphButtonWidth() - CFG.PADDING;
/*     */   }
/*     */   
/*     */   public final int getMinPoint() {
/* 915 */     return (this.iMinPoint > 0) ? 0 : this.iMinPoint;
/*     */   }
/*     */   
/*     */   public final void updateMoveTurnTime() {
/* 919 */     this.lAuto_Move_Turn_Time = CFG.currentTimeMillis;
/*     */   }
/*     */   
/*     */   public final void incrementTurnDescInfo() {
/* 923 */     this.iDescOfTurnID++;
/* 924 */     if (this.iDescOfTurnID >= this.iMaxSize) {
/* 925 */       this.iDescOfTurnID = 0;
/*     */     }
/*     */     
/* 928 */     updateDescInfo();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setCheckboxState(boolean checkboxState) {
/* 934 */     buildGraph();
/* 935 */     updateMoveable();
/* 936 */     updateButtonsInView();
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\graph\Graph.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */