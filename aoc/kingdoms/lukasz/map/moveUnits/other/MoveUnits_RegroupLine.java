/*     */ package aoc.kingdoms.lukasz.map.moveUnits.other;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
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
/*     */ public class MoveUnits_RegroupLine
/*     */ {
/*  20 */   private List<Integer> lRoute = new ArrayList<>();
/*  21 */   public int iRouteSize = 0;
/*     */ 
/*     */   
/*     */   public Color ColorLine;
/*     */   
/*     */   public Color ColorLine2;
/*     */   
/*     */   private int iPrecision;
/*     */   
/*     */   private Vector2[] vPoints;
/*     */   
/*     */   public static final int PRECISION = 15;
/*     */ 
/*     */   
/*     */   protected final void setPath(List<Integer> lPath) {
/*  36 */     for (int i = 0; i < lPath.size(); i++) {
/*  37 */       this.lRoute.add(lPath.get(i));
/*     */     }
/*     */     
/*  40 */     this.iRouteSize = this.lRoute.size();
/*     */   }
/*     */ 
/*     */   
/*     */   public MoveUnits_RegroupLine(List<Integer> nProvinces) {
/*  45 */     this.ColorLine = new Color(0.57254905F, 0.50980395F, 0.4509804F, 1.0F);
/*  46 */     this.ColorLine2 = new Color(0.04F, 0.04F, 0.04F, 1.0F); setPath(nProvinces); if (this.iRouteSize > 1) {
/*     */       buildMoveUnitsLine(true);
/*     */       this.ColorLine2 = CFG.getColorStep(Colors.HOVER_GOLD, Game.getCiv(Game.getProvince(((Integer)this.lRoute.get(0)).intValue()).getCivID()).getColor(1.0F), 50, 100, 0.4F);
/*     */     }  } public void draw(SpriteBatch oSB, float nScale) { try {
/*  50 */       if (this.iRouteSize > 0) {
/*  51 */         Array<Vector2> nPath = new Array();
/*     */         
/*  53 */         if (Game.getProvince(((Integer)this.lRoute.get(0)).intValue()).getDrawProvince()) {
/*  54 */           for (int j = 0; j < this.iPrecision - 2; j++) {
/*  55 */             nPath.add(new Vector2(((this.vPoints[j]).x + Game.getProvince(((Integer)this.lRoute.get(0)).intValue()).getTranslateProvincePosX()) * nScale, ((this.vPoints[j]).y - Game.mapCoords
/*  56 */                   .getPosY()) * nScale));
/*     */           }
/*     */         } else {
/*     */           
/*  60 */           for (int j = 0; j < this.iPrecision; j++) {
/*  61 */             nPath.add(new Vector2(((this.vPoints[j]).x + Game.mapCoords.getPosX()) * nScale, ((this.vPoints[j]).y - Game.mapCoords
/*  62 */                   .getPosY()) * nScale));
/*     */           }
/*     */         } 
/*     */         
/*  66 */         Renderer.shapeDrawer.setColor(new Color(this.ColorLine2.r, this.ColorLine2.g, this.ColorLine2.b, 0.4F));
/*  67 */         Renderer.shapeDrawer.path((Iterable)nPath, 3.0F, JoinType.SMOOTH, true);
/*     */       } 
/*  69 */     } catch (Exception ex) {
/*  70 */       CFG.exceptionStack(ex);
/*     */     }  }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void buildMoveUnitsLine(boolean updateAnimation) {
/*  82 */     this.iPrecision = 15 * this.iRouteSize;
/*  83 */     this.vPoints = new Vector2[this.iPrecision];
/*  84 */     Vector2[] dataSet = new Vector2[this.iRouteSize + 2];
/*     */     
/*  86 */     for (int i = 0; i < this.iRouteSize; i++) {
/*  87 */       if (Game.getProvince(((Integer)this.lRoute.get(i)).intValue()).getCitiesSize() > 0) {
/*  88 */         dataSet[i + 1] = new Vector2(
/*  89 */             Game.getProvince(((Integer)this.lRoute.get(i)).intValue()).getCity(0).getPosX(), 
/*  90 */             -Game.getProvince(((Integer)this.lRoute.get(i)).intValue()).getCity(0).getPosY());
/*     */       } else {
/*     */         
/*  93 */         dataSet[i + 1] = new Vector2(
/*  94 */             (Game.getProvince(((Integer)this.lRoute.get(i)).intValue())).iCenterShiftX, 
/*  95 */             -(Game.getProvince(((Integer)this.lRoute.get(i)).intValue())).iCenterShiftY);
/*     */       } 
/*     */     } 
/*     */     
/*  99 */     if (Game.getProvince(((Integer)this.lRoute.get(0)).intValue()).getCitiesSize() > 0) {
/* 100 */       dataSet[0] = new Vector2((
/* 101 */           Game.getProvince(((Integer)this.lRoute.get(0)).intValue()).getCity(0).getPosX() - 15 + Game.oR.nextInt(31)), 
/* 102 */           -(Game.getProvince(((Integer)this.lRoute.get(0)).intValue()).getCity(0).getPosY() - 15 + Game.oR.nextInt(31)));
/*     */     } else {
/*     */       
/* 105 */       dataSet[0] = new Vector2((
/* 106 */           (Game.getProvince(((Integer)this.lRoute.get(0)).intValue())).iCenterShiftX - 15 + Game.oR.nextInt(31)), 
/* 107 */           -((Game.getProvince(((Integer)this.lRoute.get(0)).intValue())).iCenterShiftY - 15 + Game.oR.nextInt(31)));
/*     */     } 
/*     */     
/* 110 */     if (Game.getProvince(((Integer)this.lRoute.get(this.iRouteSize - 1)).intValue()).getCitiesSize() > 0) {
/* 111 */       dataSet[this.iRouteSize + 1] = new Vector2(
/* 112 */           Game.getProvince(((Integer)this.lRoute.get(this.iRouteSize - 1)).intValue()).getCity(0).getPosX(), 
/* 113 */           -Game.getProvince(((Integer)this.lRoute.get(this.iRouteSize - 1)).intValue()).getCity(0).getPosY());
/*     */     } else {
/*     */       
/* 116 */       dataSet[this.iRouteSize + 1] = new Vector2(
/* 117 */           (Game.getProvince(((Integer)this.lRoute.get(this.iRouteSize - 1)).intValue())).iCenterShiftX, 
/* 118 */           -(Game.getProvince(((Integer)this.lRoute.get(this.iRouteSize - 1)).intValue())).iCenterShiftY);
/*     */     } 
/*     */     
/* 121 */     CatmullRomSpline<Vector2> oCatmull = new CatmullRomSpline((Vector[])dataSet, false);
/*     */     
/* 123 */     for (int j = 0; j < this.iPrecision; j++) {
/* 124 */       this.vPoints[j] = new Vector2();
/* 125 */       oCatmull.valueAt((Vector)this.vPoints[j], j / (this.iPrecision - 1.0F));
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public int getFromProvinceID() {
/* 132 */     return ((Integer)this.lRoute.get(0)).intValue();
/*     */   }
/*     */   
/*     */   public int getToProvinceID() {
/* 136 */     return ((Integer)this.lRoute.get(1)).intValue();
/*     */   }
/*     */   
/*     */   public int getToProvinceLastID() {
/* 140 */     return ((Integer)this.lRoute.get(this.iRouteSize - 1)).intValue();
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\map\moveUnits\other\MoveUnits_RegroupLine.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */