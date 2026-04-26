/*     */ package aoc.kingdoms.lukasz.map.moveUnits.other;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.map.moveUnits.MoveUnits;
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
/*     */ public class MoveUnits_BiggestCities
/*     */ {
/*  22 */   public List<Integer> lRoute = new ArrayList<>();
/*  23 */   public int iRouteSize = 0;
/*     */   
/*  25 */   public long lMovingTime = 0L;
/*  26 */   public float fMovingPercentage = 0.0F;
/*     */ 
/*     */   
/*     */   MoveUnits.LittleAnimation littleAnimationMainLine;
/*     */ 
/*     */   
/*     */   public Color ColorLine;
/*     */ 
/*     */   
/*     */   public Color ColorLine2;
/*     */ 
/*     */   
/*     */   public int iPrecision;
/*     */ 
/*     */   
/*     */   public Vector2[] vPoints;
/*     */ 
/*     */   
/*     */   public static final int PRECISION = 15;
/*     */ 
/*     */ 
/*     */   
/*     */   public void update() {
/*  49 */     this.littleAnimationMainLine.update();
/*     */   }
/*     */   
/*  52 */   public MoveUnits_BiggestCities(int nCivID, int iFromProvinceID, int iToProvinceID) { this.ColorLine = new Color(0.57254905F, 0.50980395F, 0.4509804F, 1.0F);
/*  53 */     this.ColorLine2 = new Color(0.04F, 0.04F, 0.04F, 1.0F); buildRoute(nCivID, iFromProvinceID, iToProvinceID); if (this.iRouteSize > 1) {
/*     */       buildMoveUnitsLine(true);
/*     */       this.ColorLine2 = CFG.getColorStep(Colors.HOVER_GOLD, Game.getCiv(Game.getProvince(((Integer)this.lRoute.get(0)).intValue()).getCivID()).getColor(1.0F), 50, 100, 0.4F);
/*     */     }  } public void draw(SpriteBatch oSB, float nScale) { try {
/*  57 */       if (this.iRouteSize > 0) {
/*  58 */         Array<Vector2> nPath = new Array();
/*     */         
/*  60 */         if (Game.getProvince(((Integer)this.lRoute.get(0)).intValue()).getDrawProvince()) {
/*  61 */           for (int j = 0; j < (int)((this.iPrecision - 2) * this.fMovingPercentage); j++) {
/*  62 */             nPath.add(new Vector2(((this.vPoints[j]).x + Game.getProvince(((Integer)this.lRoute.get(0)).intValue()).getTranslateProvincePosX()) * nScale, ((this.vPoints[j]).y - Game.mapCoords
/*  63 */                   .getPosY()) * nScale));
/*     */           }
/*     */         } else {
/*     */           
/*  67 */           for (int j = 0; j < (int)(this.iPrecision * this.fMovingPercentage); j++) {
/*  68 */             nPath.add(new Vector2(((this.vPoints[j]).x + Game.mapCoords.getPosX()) * nScale, ((this.vPoints[j]).y - Game.mapCoords
/*  69 */                   .getPosY()) * nScale));
/*     */           }
/*     */         } 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/*  76 */         if (this.fMovingPercentage < 0.99F) {
/*  77 */           Renderer.shapeDrawer.setColor(CFG.getColorStep(Colors.HOVER_GOLD, this.ColorLine2, (int)(this.fMovingPercentage * 100.0F), 100, 0.4F));
/*     */         } else {
/*  79 */           Renderer.shapeDrawer.setColor(new Color(this.ColorLine2.r, this.ColorLine2.g, this.ColorLine2.b, 0.4F));
/*     */         } 
/*     */         
/*  82 */         Renderer.shapeDrawer.path((Iterable)nPath, 3.0F * (0.25F + 0.75F * this.fMovingPercentage), JoinType.SMOOTH, true);
/*     */       } 
/*  84 */     } catch (Exception ex) {
/*  85 */       CFG.exceptionStack(ex);
/*     */     }  }
/*     */ 
/*     */   
/*     */   public boolean draw2(SpriteBatch oSB, float nScale) {
/*  90 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected boolean buildRoute(int nCivID, int fromProvinceID, int toProvinceID) {
/*  96 */     this.lRoute.clear();
/*     */     
/*  98 */     if (fromProvinceID < 0 || toProvinceID < 0 || Game.getProvince(toProvinceID).getWasteland() >= 0) {
/*  99 */       return false;
/*     */     }
/*     */ 
/*     */     
/* 103 */     List<Integer> was = new ArrayList<>();
/* 104 */     was.add(Integer.valueOf(fromProvinceID));
/* 105 */     for (int i = 0; i < Game.getProvincesSize(); i++) {
/* 106 */       (Game.getProvince(i)).wasCities = false;
/*     */     }
/* 108 */     (Game.getProvince(fromProvinceID)).wasCities = true;
/*     */     
/* 110 */     List<Integer> in = new ArrayList<>();
/* 111 */     List<List<Integer>> inPath = new ArrayList<>();
/*     */     int j;
/* 113 */     for (j = 0; j < Game.getProvince(fromProvinceID).getNeighboringProvincesSize(); j++) {
/* 114 */       if (canBeUsedInPath(nCivID, Game.getProvince(fromProvinceID).getNeighboringProvinces(j), isFriendlyProvince(nCivID, toProvinceID), toProvinceID)) {
/* 115 */         in.add(Integer.valueOf(Game.getProvince(Game.getProvince(fromProvinceID).getNeighboringProvinces(j)).getProvinceID()));
/*     */         
/* 117 */         List<Integer> tP = new ArrayList<>();
/* 118 */         tP.add(Integer.valueOf(Game.getProvince(Game.getProvince(fromProvinceID).getNeighboringProvinces(j)).getProvinceID()));
/* 119 */         inPath.add(tP);
/*     */         
/* 121 */         was.add(Integer.valueOf(Game.getProvince(Game.getProvince(fromProvinceID).getNeighboringProvinces(j)).getProvinceID()));
/* 122 */         (Game.getProvince(Game.getProvince(Game.getProvince(fromProvinceID).getNeighboringProvinces(j)).getProvinceID())).wasCities = true;
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 127 */     if (!Game.getProvince(fromProvinceID).getSeaProvince()) {
/* 128 */       for (j = 0; j < Game.getProvince(fromProvinceID).getNeighboringSeaProvincesSize(); j++) {
/* 129 */         in.add(Integer.valueOf(Game.getProvince(Game.getProvince(fromProvinceID).getNeighboringSeaProvinces(j)).getProvinceID()));
/*     */         
/* 131 */         List<Integer> tP = new ArrayList<>();
/* 132 */         tP.add(Integer.valueOf(Game.getProvince(Game.getProvince(fromProvinceID).getNeighboringSeaProvinces(j)).getProvinceID()));
/* 133 */         inPath.add(tP);
/*     */         
/* 135 */         was.add(Integer.valueOf(Game.getProvince(Game.getProvince(fromProvinceID).getNeighboringSeaProvinces(j)).getProvinceID()));
/* 136 */         (Game.getProvince(Game.getProvince(Game.getProvince(fromProvinceID).getNeighboringSeaProvinces(j)).getProvinceID())).wasCities = true;
/*     */       } 
/*     */     }
/*     */     
/* 140 */     buildPath(nCivID, was, in, inPath, fromProvinceID, toProvinceID, true);
/*     */     
/* 142 */     return true;
/*     */   }
/*     */   
/*     */   public boolean isFriendlyProvince(int nCivID, int toProvinceID) {
/* 146 */     return (Game.getProvince(toProvinceID).getCivID() == nCivID);
/*     */   }
/*     */   
/*     */   public boolean canBeUsedInPath(int nCivID, int nProvinceID, boolean moveToFriendlyProvince, int toProvinceID) {
/* 150 */     if (Game.getProvince(nProvinceID).getWasteland() >= 0) {
/* 151 */       return false;
/*     */     }
/*     */     
/* 154 */     return (Game.getProvince(nProvinceID).getCivID() == nCivID);
/*     */   }
/*     */   
/*     */   protected boolean buildPath(int nCivID, List<Integer> was, List<Integer> in, List<List<Integer>> inPath, int from, int lookingFor, boolean forDirection) {
/* 158 */     List<Integer> nIN = new ArrayList<>();
/* 159 */     List<List<Integer>> nINPath = new ArrayList<>();
/*     */     int i;
/* 161 */     for (i = 0; i < in.size(); i++) {
/* 162 */       if (Game.getProvince(((Integer)in.get(i)).intValue()).getProvinceID() == lookingFor) {
/* 163 */         setPath(from, lookingFor, inPath.get(i), lookingFor, from);
/* 164 */         clearWas(was);
/* 165 */         return true;
/*     */       } 
/*     */     } 
/*     */     
/* 169 */     if (forDirection) {
/* 170 */       for (i = 0; i < in.size(); i++) {
/* 171 */         int j; for (j = 0; j < Game.getProvince(((Integer)in.get(i)).intValue()).getNeighboringProvincesSize(); j++) {
/* 172 */           if (canBeUsedInPath(nCivID, Game.getProvince(Game.getProvince(((Integer)in.get(i)).intValue()).getNeighboringProvinces(j)).getProvinceID(), isFriendlyProvince(nCivID, lookingFor), lookingFor) && !(Game.getProvince(Game.getProvince(Game.getProvince(((Integer)in.get(i)).intValue()).getNeighboringProvinces(j)).getProvinceID())).wasCities) {
/* 173 */             if (Game.getProvince(Game.getProvince(((Integer)in.get(i)).intValue()).getNeighboringProvinces(j)).getProvinceID() == lookingFor) {
/* 174 */               setPath(from, lookingFor, inPath.get(i), lookingFor, from);
/* 175 */               clearWas(was);
/* 176 */               return true;
/*     */             } 
/*     */             
/* 179 */             nIN.add(Integer.valueOf(Game.getProvince(Game.getProvince(((Integer)in.get(i)).intValue()).getNeighboringProvinces(j)).getProvinceID()));
/* 180 */             List<Integer> tPL = new ArrayList<>();
/* 181 */             for (int u = 0; u < ((List)inPath.get(i)).size(); u++) {
/* 182 */               tPL.add(((List<Integer>)inPath.get(i)).get(u));
/*     */             }
/* 184 */             tPL.add(Integer.valueOf(Game.getProvince(Game.getProvince(((Integer)in.get(i)).intValue()).getNeighboringProvinces(j)).getProvinceID()));
/*     */             
/* 186 */             nINPath.add(tPL);
/*     */             
/* 188 */             (Game.getProvince(Game.getProvince(Game.getProvince(((Integer)in.get(i)).intValue()).getNeighboringProvinces(j)).getProvinceID())).wasCities = true;
/* 189 */             was.add(Integer.valueOf(Game.getProvince(Game.getProvince(((Integer)in.get(i)).intValue()).getNeighboringProvinces(j)).getProvinceID()));
/*     */           } 
/*     */         } 
/*     */ 
/*     */ 
/*     */         
/* 195 */         if (!Game.getProvince(((Integer)in.get(i)).intValue()).getSeaProvince()) {
/* 196 */           for (j = 0; j < Game.getProvince(((Integer)in.get(i)).intValue()).getNeighboringSeaProvincesSize(); j++) {
/* 197 */             if (!(Game.getProvince(Game.getProvince(Game.getProvince(((Integer)in.get(i)).intValue()).getNeighboringSeaProvinces(j)).getProvinceID())).wasCities) {
/* 198 */               if (Game.getProvince(Game.getProvince(((Integer)in.get(i)).intValue()).getNeighboringSeaProvinces(j)).getProvinceID() == lookingFor) {
/* 199 */                 setPath(from, lookingFor, inPath.get(i), lookingFor, from);
/* 200 */                 clearWas(was);
/* 201 */                 return true;
/*     */               } 
/*     */               
/* 204 */               nIN.add(Integer.valueOf(Game.getProvince(Game.getProvince(((Integer)in.get(i)).intValue()).getNeighboringSeaProvinces(j)).getProvinceID()));
/* 205 */               List<Integer> tPL = new ArrayList<>();
/* 206 */               for (int u = 0; u < ((List)inPath.get(i)).size(); u++) {
/* 207 */                 tPL.add(((List<Integer>)inPath.get(i)).get(u));
/*     */               }
/* 209 */               tPL.add(Integer.valueOf(Game.getProvince(Game.getProvince(((Integer)in.get(i)).intValue()).getNeighboringSeaProvinces(j)).getProvinceID()));
/*     */               
/* 211 */               nINPath.add(tPL);
/*     */               
/* 213 */               (Game.getProvince(Game.getProvince(Game.getProvince(((Integer)in.get(i)).intValue()).getNeighboringSeaProvinces(j)).getProvinceID())).wasCities = true;
/* 214 */               was.add(Integer.valueOf(Game.getProvince(Game.getProvince(((Integer)in.get(i)).intValue()).getNeighboringSeaProvinces(j)).getProvinceID()));
/*     */             }
/*     */           
/*     */           } 
/*     */         }
/*     */       } 
/*     */     } else {
/*     */       
/* 222 */       for (i = 0; i < in.size(); i++) {
/* 223 */         int j; for (j = Game.getProvince(((Integer)in.get(i)).intValue()).getNeighboringProvincesSize() - 1; j >= 0; j--) {
/* 224 */           if (canBeUsedInPath(nCivID, Game.getProvince(Game.getProvince(((Integer)in.get(i)).intValue()).getNeighboringProvinces(j)).getProvinceID(), isFriendlyProvince(nCivID, lookingFor), lookingFor) && !(Game.getProvince(Game.getProvince(Game.getProvince(((Integer)in.get(i)).intValue()).getNeighboringProvinces(j)).getProvinceID())).wasCities) {
/* 225 */             if (Game.getProvince(Game.getProvince(((Integer)in.get(i)).intValue()).getNeighboringProvinces(j)).getProvinceID() == lookingFor) {
/* 226 */               setPath(from, lookingFor, inPath.get(i), lookingFor, from);
/* 227 */               clearWas(was);
/* 228 */               return true;
/*     */             } 
/*     */             
/* 231 */             nIN.add(Integer.valueOf(Game.getProvince(Game.getProvince(((Integer)in.get(i)).intValue()).getNeighboringProvinces(j)).getProvinceID()));
/* 232 */             List<Integer> tPL = new ArrayList<>();
/* 233 */             for (int u = 0; u < ((List)inPath.get(i)).size(); u++) {
/* 234 */               tPL.add(((List<Integer>)inPath.get(i)).get(u));
/*     */             }
/* 236 */             tPL.add(Integer.valueOf(Game.getProvince(Game.getProvince(((Integer)in.get(i)).intValue()).getNeighboringProvinces(j)).getProvinceID()));
/*     */             
/* 238 */             nINPath.add(tPL);
/*     */             
/* 240 */             (Game.getProvince(Game.getProvince(Game.getProvince(((Integer)in.get(i)).intValue()).getNeighboringProvinces(j)).getProvinceID())).wasCities = true;
/* 241 */             was.add(Integer.valueOf(Game.getProvince(Game.getProvince(((Integer)in.get(i)).intValue()).getNeighboringProvinces(j)).getProvinceID()));
/*     */           } 
/*     */         } 
/*     */ 
/*     */ 
/*     */         
/* 247 */         if (!Game.getProvince(((Integer)in.get(i)).intValue()).getSeaProvince()) {
/* 248 */           for (j = Game.getProvince(((Integer)in.get(i)).intValue()).getNeighboringSeaProvincesSize() - 1; j >= 0; j--) {
/* 249 */             if (!(Game.getProvince(Game.getProvince(Game.getProvince(((Integer)in.get(i)).intValue()).getNeighboringSeaProvinces(j)).getProvinceID())).wasCities) {
/* 250 */               if (Game.getProvince(Game.getProvince(((Integer)in.get(i)).intValue()).getNeighboringSeaProvinces(j)).getProvinceID() == lookingFor) {
/* 251 */                 setPath(from, lookingFor, inPath.get(i), lookingFor, from);
/* 252 */                 clearWas(was);
/* 253 */                 return true;
/*     */               } 
/*     */               
/* 256 */               nIN.add(Integer.valueOf(Game.getProvince(Game.getProvince(((Integer)in.get(i)).intValue()).getNeighboringSeaProvinces(j)).getProvinceID()));
/* 257 */               List<Integer> tPL = new ArrayList<>();
/* 258 */               for (int u = 0; u < ((List)inPath.get(i)).size(); u++) {
/* 259 */                 tPL.add(((List<Integer>)inPath.get(i)).get(u));
/*     */               }
/* 261 */               tPL.add(Integer.valueOf(Game.getProvince(Game.getProvince(((Integer)in.get(i)).intValue()).getNeighboringSeaProvinces(j)).getProvinceID()));
/*     */               
/* 263 */               nINPath.add(tPL);
/*     */               
/* 265 */               (Game.getProvince(Game.getProvince(Game.getProvince(((Integer)in.get(i)).intValue()).getNeighboringSeaProvinces(j)).getProvinceID())).wasCities = true;
/* 266 */               was.add(Integer.valueOf(Game.getProvince(Game.getProvince(((Integer)in.get(i)).intValue()).getNeighboringSeaProvinces(j)).getProvinceID()));
/*     */             } 
/*     */           } 
/*     */         }
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 274 */     if (nIN.isEmpty()) {
/* 275 */       return false;
/*     */     }
/*     */     
/*     */     try {
/* 279 */       return buildPath(nCivID, was, nIN, nINPath, from, lookingFor, !forDirection);
/* 280 */     } catch (StackOverflowError ex) {
/* 281 */       clearWas(was);
/* 282 */       return false;
/*     */     } 
/*     */   }
/*     */   
/*     */   protected final void clearWas(List<Integer> was) {
/* 287 */     for (int i = was.size() - 1; i >= 0; i--) {
/* 288 */       (Game.getProvince(((Integer)was.get(i)).intValue())).wasCities = false;
/*     */     }
/*     */   }
/*     */   
/*     */   protected final void setPath(int p1, int p2, List<Integer> lPath, int toProvinceID, int fromProvinceID) {
/* 293 */     this.lRoute.add(Integer.valueOf(fromProvinceID));
/*     */     
/* 295 */     for (int i = 0; i < lPath.size(); i++) {
/* 296 */       this.lRoute.add(lPath.get(i));
/*     */     }
/* 298 */     if (toProvinceID != ((Integer)this.lRoute.get(this.lRoute.size() - 1)).intValue()) {
/* 299 */       this.lRoute.add(Integer.valueOf(toProvinceID));
/*     */     }
/*     */     
/* 302 */     this.iRouteSize = this.lRoute.size();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void buildAnimation(boolean updateAnimation) {
/* 313 */     if (updateAnimation) {
/* 314 */       this.lMovingTime = CFG.currentTimeMillis;
/* 315 */       this.fMovingPercentage = 0.01F;
/*     */       
/* 317 */       this.littleAnimationMainLine = new MoveUnits.LittleAnimation()
/*     */         {
/*     */           public void update() {
/* 320 */             MoveUnits_BiggestCities.this.fMovingPercentage += (float)(CFG.currentTimeMillis - MoveUnits_BiggestCities.this.lMovingTime) / GameValues.inGame.DIPLOMACY_LINES_ANIMATION_DURATION;
/* 321 */             MoveUnits_BiggestCities.this.lMovingTime = CFG.currentTimeMillis;
/*     */             
/* 323 */             if (MoveUnits_BiggestCities.this.fMovingPercentage >= 1.0F) {
/* 324 */               MoveUnits_BiggestCities.this.fMovingPercentage = 1.0F;
/*     */               
/* 326 */               MoveUnits_BiggestCities.this.littleAnimationMainLine = new MoveUnits.LittleAnimation()
/*     */                 {
/*     */                   public void update() {}
/*     */                 };
/*     */             } 
/*     */           }
/*     */         };
/*     */     } 
/*     */   }
/*     */   
/*     */   public int getShiftPosXY() {
/* 337 */     return -15 + Game.oR.nextInt(31);
/*     */   }
/*     */   
/*     */   public void buildMoveUnitsLine(boolean updateAnimation) {
/* 341 */     buildAnimation(updateAnimation);
/*     */     
/* 343 */     this.iPrecision = 15 * this.iRouteSize;
/* 344 */     this.vPoints = new Vector2[this.iPrecision];
/* 345 */     Vector2[] dataSet = new Vector2[this.iRouteSize + 2];
/*     */     
/* 347 */     for (int i = 0; i < this.iRouteSize; i++) {
/* 348 */       if (Game.getProvince(((Integer)this.lRoute.get(i)).intValue()).getCitiesSize() > 0) {
/* 349 */         dataSet[i + 1] = new Vector2(
/* 350 */             Game.getProvince(((Integer)this.lRoute.get(i)).intValue()).getCity(0).getPosX(), 
/* 351 */             -Game.getProvince(((Integer)this.lRoute.get(i)).intValue()).getCity(0).getPosY());
/*     */       } else {
/*     */         
/* 354 */         dataSet[i + 1] = new Vector2(
/* 355 */             (Game.getProvince(((Integer)this.lRoute.get(i)).intValue())).iCenterShiftX, 
/* 356 */             -(Game.getProvince(((Integer)this.lRoute.get(i)).intValue())).iCenterShiftY);
/*     */       } 
/*     */     } 
/*     */     
/* 360 */     if (Game.getProvince(((Integer)this.lRoute.get(0)).intValue()).getCitiesSize() > 0) {
/* 361 */       dataSet[0] = new Vector2((
/* 362 */           Game.getProvince(((Integer)this.lRoute.get(0)).intValue()).getCity(0).getPosX() + getShiftPosXY()), 
/* 363 */           -(Game.getProvince(((Integer)this.lRoute.get(0)).intValue()).getCity(0).getPosY() + getShiftPosXY()));
/*     */     } else {
/*     */       
/* 366 */       dataSet[0] = new Vector2((
/* 367 */           (Game.getProvince(((Integer)this.lRoute.get(0)).intValue())).iCenterShiftX + getShiftPosXY()), 
/* 368 */           -((Game.getProvince(((Integer)this.lRoute.get(0)).intValue())).iCenterShiftY + getShiftPosXY()));
/*     */     } 
/*     */     
/* 371 */     if (Game.getProvince(((Integer)this.lRoute.get(this.iRouteSize - 1)).intValue()).getCitiesSize() > 0) {
/* 372 */       dataSet[this.iRouteSize + 1] = new Vector2(
/* 373 */           Game.getProvince(((Integer)this.lRoute.get(this.iRouteSize - 1)).intValue()).getCity(0).getPosX(), 
/* 374 */           -Game.getProvince(((Integer)this.lRoute.get(this.iRouteSize - 1)).intValue()).getCity(0).getPosY());
/*     */     } else {
/*     */       
/* 377 */       dataSet[this.iRouteSize + 1] = new Vector2(
/* 378 */           (Game.getProvince(((Integer)this.lRoute.get(this.iRouteSize - 1)).intValue())).iCenterShiftX, 
/* 379 */           -(Game.getProvince(((Integer)this.lRoute.get(this.iRouteSize - 1)).intValue())).iCenterShiftY);
/*     */     } 
/*     */     
/* 382 */     CatmullRomSpline<Vector2> oCatmull = new CatmullRomSpline((Vector[])dataSet, false);
/*     */     
/* 384 */     for (int j = 0; j < this.iPrecision; j++) {
/* 385 */       this.vPoints[j] = new Vector2();
/* 386 */       oCatmull.valueAt((Vector)this.vPoints[j], j / (this.iPrecision - 1.0F));
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public int getFromProvinceID() {
/* 393 */     return ((Integer)this.lRoute.get(0)).intValue();
/*     */   }
/*     */   
/*     */   public int getToProvinceID() {
/* 397 */     return ((Integer)this.lRoute.get(1)).intValue();
/*     */   }
/*     */   
/*     */   public int getToProvinceLastID() {
/* 401 */     return ((Integer)this.lRoute.get(this.iRouteSize - 1)).intValue();
/*     */   }
/*     */   
/*     */   static interface LittleAnimation {
/*     */     void update();
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\map\moveUnits\other\MoveUnits_BiggestCities.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */