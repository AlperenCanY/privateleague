/*     */ package aoc.kingdoms.lukasz.menu_element.graph;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import com.badlogic.gdx.math.Vector2;
/*     */ import com.badlogic.gdx.utils.Array;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import space.earlygrey.shapedrawer.JoinType;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class GraphData
/*     */ {
/*     */   private static final float ALPHA_CIV_LINE = 0.8F;
/*     */   private int iCivID;
/*     */   private List<Integer> lPointsY;
/*  25 */   private int iPointsSize = 0;
/*     */   
/*     */   private Array<Vector2> lVectorPoints;
/*     */   
/*     */   private int iBeginTurnID;
/*     */   
/*     */   private boolean drawData = true;
/*     */   
/*     */   private boolean visible = true;
/*     */   
/*     */   private boolean backAnimation = false;
/*     */   
/*     */   protected static final int ANIMATION_TIME = 450;
/*     */   
/*  39 */   private long lTime = 0L;
/*     */ 
/*     */ 
/*     */   
/*     */   protected GraphData(int iCivID, List<Integer> nPointsY, int iBeginTurnID) {
/*  44 */     this.iCivID = iCivID;
/*     */     
/*  46 */     this.iPointsSize = nPointsY.size();
/*  47 */     this.lPointsY = new ArrayList<>();
/*  48 */     this.lVectorPoints = new Array();
/*     */     
/*  50 */     for (int i = 0; i < this.iPointsSize; i++) {
/*  51 */       this.lPointsY.add(nPointsY.get(i));
/*     */     }
/*     */     
/*  54 */     this.iBeginTurnID = iBeginTurnID;
/*     */     
/*  56 */     this.drawData = false;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected final void draw(SpriteBatch oSB, int iPosX, int iPosY, int iWidth, int iHeight, List<Integer> nPointsPosX, int id, boolean active, int iFixPosY) {
/*  62 */     if (this.lTime + 450L >= CFG.currentTimeMillis) {
/*  63 */       drawAnimation(oSB, iPosX, iPosY, iWidth, iHeight, nPointsPosX, id, active, iFixPosY);
/*     */     } else {
/*     */       
/*  66 */       drawGraphData(oSB, iPosX, iPosY - iFixPosY, nPointsPosX, id, active);
/*     */     } 
/*     */   }
/*     */   
/*     */   protected final void drawAnimation(SpriteBatch oSB, int iPosX, int iPosY, int iWidth, int iHeight, List<Integer> nPointsPosX, int id, boolean active, int iFixPosY) {
/*  71 */     if (this.backAnimation) {
/*  72 */       Renderer.clipView_Start(oSB, iPosX, CFG.GAME_HEIGHT - iPosY, iWidth - (int)(iWidth * (float)(CFG.currentTimeMillis - this.lTime) / 450.0F), -iHeight);
/*     */     } else {
/*     */       
/*  75 */       Renderer.clipView_Start(oSB, iPosX, CFG.GAME_HEIGHT - iPosY, (int)(iWidth * (float)(CFG.currentTimeMillis - this.lTime) / 450.0F), -iHeight);
/*     */     } 
/*     */     
/*  78 */     drawGraphData(oSB, iPosX, iPosY - iFixPosY, nPointsPosX, id, true);
/*     */ 
/*     */     
/*  81 */     Renderer.clipView_End(oSB);
/*     */   }
/*     */   
/*     */   private final void drawGraphData(SpriteBatch oSB, int iPosX, int iPosY, List<Integer> nPointsPosX, int id, boolean active) {
/*     */     try {
/*  86 */       oSB.setColor(new Color(Game.getCiv(this.iCivID).getR(), Game.getCiv(this.iCivID).getG(), Game.getCiv(this.iCivID).getB(), active ? 1.0F : 0.8F));
/*  87 */     } catch (IndexOutOfBoundsException ex) {
/*  88 */       oSB.setColor(new Color(0.05882353F, 0.05882353F, 0.05882353F, active ? 1.0F : 0.8F));
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  97 */     if (this.lVectorPoints.size > 1) {
/*  98 */       Array<Vector2> nPath = new Array();
/*     */       
/* 100 */       nPath.add(new Vector2(iPosX + ((Vector2)this.lVectorPoints.get(0)).x, -iPosY + 
/* 101 */             -((Vector2)this.lVectorPoints.get(0)).y));
/*     */       
/* 103 */       for (int i = 1, iSize = this.lVectorPoints.size; i < iSize; i++) {
/* 104 */         if (((Vector2)this.lVectorPoints.get(i)).x != ((Vector2)this.lVectorPoints.get(i - 1)).x) {
/* 105 */           nPath.add(new Vector2(iPosX + ((Vector2)this.lVectorPoints.get(i)).x, -iPosY + 
/* 106 */                 -((Vector2)this.lVectorPoints.get(i)).y));
/*     */         }
/*     */       } 
/*     */       
/* 110 */       Renderer.shapeDrawer.setColor(Graph.GRAPH_LINE_COLOR);
/* 111 */       Renderer.shapeDrawer.path((Iterable)nPath, 1.0F, JoinType.SMOOTH, true);
/*     */       
/* 113 */       Renderer.oSBBorder.end();
/* 114 */       Renderer.oSBBorder.begin();
/*     */     } 
/*     */   }
/*     */   
/*     */   protected final void drawCivButton(SpriteBatch oSB, int iPosX, int iPosY, boolean active) {
/* 119 */     oSB.setColor(new Color(Graph.GRAPH_BG_COLOR.r, Graph.GRAPH_BG_COLOR.g, Graph.GRAPH_BG_COLOR.b, active ? (Graph.GRAPH_BG_COLOR.a * 2.0F) : (this.drawData ? Graph.GRAPH_BG_COLOR.a : (Graph.GRAPH_BG_COLOR.a / 4.0F))));
/* 120 */     Images.pix.draw(oSB, iPosX, iPosY, Graph.getGraphButtonWidth(), Graph.getGraphButtonHeight());
/*     */     
/* 122 */     oSB.setColor(new Color(Graph.GRAPH_BORDERS_COLOR.r, Graph.GRAPH_BORDERS_COLOR.g, Graph.GRAPH_BORDERS_COLOR.b, this.drawData ? Graph.GRAPH_BORDERS_COLOR.a : 0.25F));
/*     */     try {
/* 124 */       oSB.setColor(new Color(Game.getCiv(this.iCivID).getR(), Game.getCiv(this.iCivID).getG(), Game.getCiv(this.iCivID).getB(), this.drawData ? 0.8F : 0.4F));
/* 125 */     } catch (IndexOutOfBoundsException ex) {
/* 126 */       oSB.setColor(new Color(0.05882353F, 0.05882353F, 0.05882353F, this.drawData ? 0.8F : 0.4F));
/*     */     } 
/*     */     
/* 129 */     Images.pix.draw(oSB, iPosX, iPosY, CFG.CIV_COLOR_WIDTH, Graph.getGraphButtonHeight());
/*     */     
/* 131 */     oSB.setColor(this.drawData ? Color.WHITE : new Color(1.0F, 1.0F, 1.0F, 0.25F));
/*     */     try {
/* 133 */       Game.getCiv(this.iCivID).getFlag().draw(oSB, iPosX + Graph.getGraphButtonWidth() / 2 - CFG.CIV_FLAG_WIDTH / 2, iPosY + Graph.getGraphButtonHeight() / 2 - CFG.CIV_FLAG_HEIGHT / 2, CFG.CIV_FLAG_WIDTH, CFG.CIV_FLAG_HEIGHT);
/* 134 */     } catch (IndexOutOfBoundsException ex) {
/* 135 */       ImageManager.getImage(Images.randomCivilizationFlag).draw(oSB, iPosX + Graph.getGraphButtonWidth() / 2 - CFG.CIV_FLAG_WIDTH / 2, iPosY + Graph.getGraphButtonHeight() / 2 - CFG.CIV_FLAG_HEIGHT / 2 - ImageManager.getImage(Images.randomCivilizationFlag).getHeight(), CFG.CIV_FLAG_WIDTH, CFG.CIV_FLAG_HEIGHT);
/*     */     } 
/*     */ 
/*     */     
/* 139 */     oSB.setColor(Color.WHITE);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected final void buildGraph(int iHeight, int nMinPoint, int nMaxPoint, List<Integer> nPointsPosX) {
/* 145 */     this.lVectorPoints.clear();
/*     */     
/* 147 */     for (int i = 0; i < this.iPointsSize; i++) {
/* 148 */       this.lVectorPoints.add(new Vector2(((Integer)nPointsPosX.get(this.iBeginTurnID + i)).intValue(), iHeight - iHeight * 100.0F * ((Integer)this.lPointsY.get(i)).intValue() / (nMaxPoint - nMinPoint) / 100.0F));
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected final int getPointY(int i) {
/*     */     try {
/* 156 */       return ((Integer)this.lPointsY.get(i)).intValue();
/* 157 */     } catch (IndexOutOfBoundsException ex) {
/* 158 */       return 0;
/*     */     } 
/*     */   }
/*     */   
/*     */   protected final int getPointsSize() {
/* 163 */     return this.iPointsSize;
/*     */   }
/*     */   
/*     */   protected final int getCivID() {
/* 167 */     return this.iCivID;
/*     */   }
/*     */   
/*     */   protected final int getBeginTurnID() {
/* 171 */     return this.iBeginTurnID;
/*     */   }
/*     */   
/*     */   protected final boolean getDrawData() {
/* 175 */     return this.drawData;
/*     */   }
/*     */   
/*     */   protected final void setDrawData(boolean drawData) {
/* 179 */     if (drawData != this.drawData) {
/* 180 */       if (this.lTime > CFG.currentTimeMillis - 450L && (this.drawData || this.backAnimation)) {
/* 181 */         this.lTime = CFG.currentTimeMillis - 450L - CFG.currentTimeMillis - this.lTime;
/*     */       } else {
/*     */         
/* 184 */         this.lTime = CFG.currentTimeMillis;
/*     */       } 
/*     */       
/* 187 */       this.backAnimation = !drawData;
/*     */     } 
/*     */     
/* 190 */     this.drawData = drawData;
/*     */   }
/*     */   
/*     */   protected final boolean getVisible() {
/* 194 */     return this.visible;
/*     */   }
/*     */   
/*     */   protected final void setVisible(boolean visible) {
/* 198 */     this.visible = visible;
/*     */   }
/*     */   
/*     */   protected final boolean getBackAnimation() {
/* 202 */     return this.backAnimation;
/*     */   }
/*     */   
/*     */   protected final void setBackAnimation(boolean backAnimation) {
/* 206 */     this.backAnimation = backAnimation;
/*     */   }
/*     */   
/*     */   protected final long getTime() {
/* 210 */     return this.lTime;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\graph\GraphData.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */