/*     */ package aoc.kingdoms.lukasz.map.map.Ship;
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
/*     */ public class ShipLine
/*     */ {
/*  22 */   public int fromProvinceID = -1;
/*  23 */   public int toProvinceID = -1;
/*     */   
/*  25 */   public List<Point_XY> points = new ArrayList<>();
/*  26 */   public int pointsSize = 0;
/*     */   
/*     */   public Vector2[] vPoints;
/*  29 */   public List<Integer> width = new ArrayList<>();
/*     */ 
/*     */ 
/*     */   
/*     */   public void addNewPoint() {
/*  34 */     this.points.add(new Point_XY((int)(Game.mapCoords.getPosX() - Touch.getMousePosX() / Game.mapScale.getCurrentScale()) * -1, (int)(Game.mapCoords.getPosY() - Touch.getMousePosY() / Game.mapScale.getCurrentScale()) * -1));
/*  35 */     this.pointsSize = this.points.size();
/*     */     
/*  37 */     buildData();
/*     */   }
/*     */   
/*     */   public void removePoint() {
/*  41 */     if (this.pointsSize > 0) {
/*  42 */       this.points.remove(this.pointsSize - 1);
/*  43 */       this.pointsSize = this.points.size();
/*     */     } 
/*     */     
/*  46 */     buildData();
/*     */   }
/*     */   
/*     */   public void addNewPoint_Just(int nX, int nY) {
/*  50 */     this.points.add(new Point_XY(nX, nY));
/*  51 */     this.pointsSize = this.points.size();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void buildData() {
/*  57 */     if (this.pointsSize > 2) {
/*  58 */       this.width.clear();
/*     */       
/*  60 */       this.vPoints = new Vector2[GameValues.ships.SHIP_LINE_PRECISION];
/*  61 */       Vector2[] dataSet = new Vector2[this.pointsSize + 2];
/*     */       
/*  63 */       dataSet[0] = new Vector2(((Point_XY)this.points.get(0)).getPosX(), ((Point_XY)this.points.get(0)).getPosY());
/*  64 */       for (int i = 0; i < this.pointsSize; i++) {
/*  65 */         dataSet[i + 1] = new Vector2(((Point_XY)this.points.get(i)).getPosX(), ((Point_XY)this.points.get(i)).getPosY());
/*     */       }
/*  67 */       dataSet[this.pointsSize + 1] = new Vector2(((Point_XY)this.points.get(this.pointsSize - 1)).getPosX(), ((Point_XY)this.points.get(this.pointsSize - 1)).getPosY());
/*     */       
/*  69 */       CatmullRomSpline<Vector2> oCatmull = new CatmullRomSpline((Vector[])dataSet, false);
/*     */       int j;
/*  71 */       for (j = 0; j < GameValues.ships.SHIP_LINE_PRECISION; j++) {
/*  72 */         this.vPoints[j] = new Vector2();
/*  73 */         oCatmull.valueAt((Vector)this.vPoints[j], j / (GameValues.ships.SHIP_LINE_PRECISION - 1.0F));
/*     */       } 
/*     */       
/*  76 */       for (j = 0; j < GameValues.ships.SHIP_LINE_PRECISION - 1; j++) {
/*  77 */         this.width.add(Integer.valueOf((int)Math.ceil(Math.sqrt((((this.vPoints[j + 1]).x - (this.vPoints[j]).x) * ((this.vPoints[j + 1]).x - (this.vPoints[j]).x) + ((this.vPoints[j]).y - (this.vPoints[j + 1]).y) * ((this.vPoints[j]).y - (this.vPoints[j + 1]).y))))));
/*     */       }
/*     */       
/*  80 */       this.width.add(Integer.valueOf(1));
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB) {
/*     */     try {
/*  88 */       if (this.pointsSize > 2) {
/*  89 */         Array<Vector2> nPath = new Array();
/*     */         
/*  91 */         for (int j = 0; j < GameValues.ships.SHIP_LINE_PRECISION; j++) {
/*  92 */           nPath.add(new Vector2(((this.vPoints[j]).x + Game.mapCoords.getPosX()) * Game.mapScale.getCurrentScale(), (-(this.vPoints[j]).y - Game.mapCoords
/*  93 */                 .getPosY()) * Game.mapScale.getCurrentScale()));
/*     */         }
/*     */         
/*  96 */         Renderer.shapeDrawer.setColor(new Color(1.0F, 1.0F, 1.0F, 0.75F));
/*  97 */         Renderer.shapeDrawer.path((Iterable)nPath, 6.0F, JoinType.SMOOTH, true);
/*     */         
/*  99 */         Renderer.oSBBorder.end();
/* 100 */         Renderer.oSBBorder.begin();
/*     */       } 
/* 102 */     } catch (Exception ex) {
/* 103 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\map\map\Ship\ShipLine.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */