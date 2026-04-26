/*     */ package aoc.kingdoms.lukasz.map.map.Waves;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.jakowski.Touch;
/*     */ import aoc.kingdoms.lukasz.jakowski.zOther.Point_XY;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import com.badlogic.gdx.math.CatmullRomSpline;
/*     */ import com.badlogic.gdx.math.Vector;
/*     */ import com.badlogic.gdx.math.Vector2;
/*     */ import com.badlogic.gdx.utils.Array;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import space.earlygrey.shapedrawer.JoinType;
/*     */ 
/*     */ 
/*     */ public class WavesLine
/*     */ {
/*  22 */   public List<Point_XY> points = new ArrayList<>();
/*  23 */   public int pointsSize = 0;
/*     */   
/*     */   public Vector2[] vPoints;
/*  26 */   public List<Integer> width = new ArrayList<>();
/*     */   
/*     */   public final float ANIMATION_TIME = 5000.0F;
/*     */   
/*     */   public long time;
/*     */   
/*     */   public boolean direction;
/*     */   
/*     */   public void addNewPoint() {
/*  35 */     this.points.add(new Point_XY((int)(Game.mapCoords.getPosX() - Touch.getMousePosX() / Game.mapScale.getCurrentScale()) * -1, (int)(Game.mapCoords.getPosY() - Touch.getMousePosY() / Game.mapScale.getCurrentScale()) * -1));
/*  36 */     this.pointsSize = this.points.size();
/*     */     
/*  38 */     buildData();
/*     */   }
/*     */   
/*     */   public void removePoint() {
/*  42 */     if (this.pointsSize > 0) {
/*  43 */       this.points.remove(this.pointsSize - 1);
/*  44 */       this.pointsSize = this.points.size();
/*     */     } 
/*     */     
/*  47 */     buildData();
/*     */   }
/*     */   
/*     */   public void addNewPoint_Just(int nX, int nY) {
/*  51 */     this.points.add(new Point_XY(nX, nY));
/*  52 */     this.pointsSize = this.points.size();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void buildData() {
/*  58 */     if (this.pointsSize > 2) {
/*  59 */       this.width.clear();
/*     */       
/*  61 */       this.vPoints = new Vector2[GameValues.ships.SHIP_LINE_PRECISION];
/*  62 */       Vector2[] dataSet = new Vector2[this.pointsSize + 2];
/*     */       
/*  64 */       dataSet[0] = new Vector2(((Point_XY)this.points.get(0)).getPosX(), ((Point_XY)this.points.get(0)).getPosY());
/*  65 */       for (int i = 0; i < this.pointsSize; i++) {
/*  66 */         dataSet[i + 1] = new Vector2(((Point_XY)this.points.get(i)).getPosX(), ((Point_XY)this.points.get(i)).getPosY());
/*     */       }
/*  68 */       dataSet[this.pointsSize + 1] = new Vector2(((Point_XY)this.points.get(this.pointsSize - 1)).getPosX(), ((Point_XY)this.points.get(this.pointsSize - 1)).getPosY());
/*     */       
/*  70 */       CatmullRomSpline<Vector2> oCatmull = new CatmullRomSpline((Vector[])dataSet, false);
/*     */       int j;
/*  72 */       for (j = 0; j < GameValues.ships.SHIP_LINE_PRECISION; j++) {
/*  73 */         this.vPoints[j] = new Vector2();
/*  74 */         oCatmull.valueAt((Vector)this.vPoints[j], j / (GameValues.ships.SHIP_LINE_PRECISION - 1.0F));
/*     */       } 
/*     */       
/*  77 */       for (j = 0; j < GameValues.ships.SHIP_LINE_PRECISION - 1; j++) {
/*  78 */         this.width.add(Integer.valueOf((int)Math.ceil(Math.sqrt((((this.vPoints[j + 1]).x - (this.vPoints[j]).x) * ((this.vPoints[j + 1]).x - (this.vPoints[j]).x) + ((this.vPoints[j]).y - (this.vPoints[j + 1]).y) * ((this.vPoints[j]).y - (this.vPoints[j + 1]).y))))));
/*     */       }
/*     */       
/*  81 */       this.width.add(Integer.valueOf(1));
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public WavesLine() {
/*  87 */     this.ANIMATION_TIME = 5000.0F;
/*  88 */     this.time = 0L;
/*  89 */     this.direction = false;
/*     */     this.time = CFG.currentTimeMillis;
/*     */   } public void draw(SpriteBatch oSB) {
/*     */     try {
/*  93 */       if (this.pointsSize > 2) {
/*  94 */         float perc = (float)(CFG.currentTimeMillis - this.time) / 5000.0F;
/*     */         
/*  96 */         if (perc >= 1.0F) {
/*  97 */           this.time = CFG.currentTimeMillis;
/*  98 */           this.direction = !this.direction;
/*     */           
/* 100 */           if (this.direction) {
/* 101 */             perc = 1.0F;
/*     */           } else {
/* 103 */             perc = 1.0F;
/*     */           } 
/*     */         } 
/*     */         
/* 107 */         if (!this.direction) {
/* 108 */           perc = 1.0F - perc;
/*     */         }
/*     */         
/* 111 */         Array<Vector2> nPath = new Array();
/*     */         
/* 113 */         for (int j = 0; j < GameValues.ships.SHIP_LINE_PRECISION; j++) {
/* 114 */           nPath.add(new Vector2(((this.vPoints[j]).x + Game.mapCoords.getPosX()) * Game.mapScale.getCurrentScale(), (-(this.vPoints[j]).y - Game.mapCoords
/* 115 */                 .getPosY()) * Game.mapScale.getCurrentScale()));
/*     */         }
/*     */         
/* 118 */         Renderer.shapeDrawer.setColor(new Color(1.0F, 1.0F, 1.0F, 0.025F + 0.125F * perc));
/* 119 */         Renderer.shapeDrawer.path((Iterable)nPath, 0.1F + 0.85F * perc, JoinType.SMOOTH, true);
/*     */         
/* 121 */         Renderer.oSBBorder.end();
/* 122 */         Renderer.oSBBorder.begin();
/*     */       } 
/* 124 */     } catch (Exception ex) {
/* 125 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\map\map\Waves\WavesLine.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */