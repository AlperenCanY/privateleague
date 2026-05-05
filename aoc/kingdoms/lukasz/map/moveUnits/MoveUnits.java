/*     */ package aoc.kingdoms.lukasz.map.moveUnits;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.MoveUnits.M_MoveUnits_Command_2;
/*     */ import aoc.kingdoms.lukasz.league.canals.StrategicCanalPassageService;
/*     */ import aoc.kingdoms.lukasz.league.oil.LeagueOilAssets;
/*     */ import aoc.kingdoms.lukasz.league.oil.LeagueOilManager;
/*     */ import aoc.kingdoms.lukasz.map.diplomacy.DiplomacyManager;
/*     */ import aoc.kingdoms.lukasz.map.navy.NavalArmyManager;
/*     */ import aoc.kingdoms.lukasz.map.province.Province;
/*     */ import aoc.kingdoms.lukasz.map.province.ProvinceDrawArmy;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import com.badlogic.gdx.math.CatmullRomSpline;
/*     */ import com.badlogic.gdx.math.Vector;
/*     */ import com.badlogic.gdx.math.Vector2;
/*     */ import com.badlogic.gdx.utils.Array;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Collections;
/*     */ import java.util.Comparator;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.PriorityQueue;
/*     */ import space.earlygrey.shapedrawer.JoinType;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class MoveUnits
/*     */ {
/*     */   private static final int NAVAL_MOVE_OIL_COST = 20;
/*     */   public String key;
/*     */   public int turnID;
/*  36 */   public List<Integer> lRoute = new ArrayList<>();
/*  37 */   public int iRouteSize = 0;
/*     */   
/*  39 */   public float doneMovementProgressWidth = 0.0F;
/*  40 */   public float currentMovementProgressWidth = 0.0F;
/*  41 */   public float movementProgressOverWidth = 0.0F;
/*     */ 
/*     */   
/*     */   public boolean inBattle = false;
/*     */ 
/*     */   
/*     */   public boolean inRetreat = false;
/*     */   
/*  49 */   public List<Integer> iWidth = new ArrayList<>();
/*     */   
/*  51 */   public long lMovingTime = 0L;
/*  52 */   public float fMovingPercentage = 0.0F;
/*     */   
/*  54 */   public long lCurrentMovingTime = 0L;
/*  55 */   public float fCurrentMovingPercentage = 0.0F;
/*     */   
/*  57 */   public float fSpeed = 0.0F;
/*     */   
/*  59 */   public int extraArmyY = 0;
/*     */   
/*     */   public Color colorLine;
/*     */   
/*     */   private int iPrecision;
/*     */   
/*     */   private Vector2[] vPoints;
/*     */   
/*     */   public static final int PRECISION = 16;
/*     */   
/*     */   public boolean isBelowZero = false;
/*     */   
/*     */   public LittleAnimation littleAnimationMainLine;
/*     */   
/*     */   public LittleAnimation littleAnimationMovingArmy;
/*     */ 
/*     */   
/*     */   public MoveUnits() {}
/*     */   
/*     */   public MoveUnits(int nCivID, int iFromProvinceID, int iToProvinceID, String key, int extraArmyY, boolean inRetreat, boolean landOnly) {
/*  79 */     this.key = key;
/*  80 */     this.extraArmyY = ProvinceDrawArmy.getArmyHeight() * extraArmyY + extraArmyY * 2;
/*     */     
/*  82 */     this.inRetreat = inRetreat;
/*  83 */     this.turnID = Game_Calendar.TURN_ID;
/*     */     
/*  85 */     updateColorLine(nCivID, inRetreat);
/*     */     
/*  87 */     updateSpeed(nCivID, iFromProvinceID);
/*     */     
/*  89 */     buildRoute2(nCivID, iFromProvinceID, iToProvinceID, landOnly);
/*     */     
/*  91 */     if (this.iRouteSize > 1 && !trySpendNavalOil(nCivID, iFromProvinceID)) {
/*  92 */       stopMovementAtProvince(iFromProvinceID);
/*     */       return;
/*     */     }
/*  95 */     if (this.iRouteSize > 1) {
/*  96 */       buildMoveUnitsLine(true, nCivID);
/*     */       
/*  98 */       int armyID = Game.getProvince(iFromProvinceID).getArmyKeyID(key);
/*     */       
/* 100 */       if (armyID >= 0) {
/* 101 */         (Game.getProvince(iFromProvinceID).getArmy(armyID)).iShiftX = Game.getProvince(iFromProvinceID).getArmy(armyID).defaultShiftX();
/* 102 */         (Game.getProvince(iFromProvinceID).getArmy(armyID)).iShiftY = Game.getProvince(iFromProvinceID).getArmy(armyID).defaultShiftY();
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   public MoveUnits(int nCivID, int iFromProvinceID, int iToProvinceID, String key, int extraArmyY, int iFromProvinceIDExtra) {
/* 104 */     this.key = key;
/* 105 */     this.extraArmyY = extraArmyY;
/*     */     
/* 107 */     this.turnID = Game_Calendar.TURN_ID;
/*     */     
/* 109 */     updateColorLine(nCivID, this.inRetreat);
/*     */     
/* 111 */     updateSpeed(nCivID, iFromProvinceID);
/*     */     
/* 113 */     buildRoute2(nCivID, iFromProvinceID, iToProvinceID, false);
/*     */     
/* 115 */     if (this.iRouteSize > 1) {
/* 116 */       List<Integer> tRoute = new ArrayList<>();
/*     */       int i;
/* 118 */       for (i = 0; i < this.iRouteSize; i++) {
/* 119 */         tRoute.add(this.lRoute.get(i));
/*     */       }
/* 121 */       this.lRoute.clear();
/*     */       
/* 123 */       this.lRoute.add(Integer.valueOf(iFromProvinceIDExtra));
/* 124 */       for (i = 0; i < this.iRouteSize; i++) {
/* 125 */         this.lRoute.add(tRoute.get(i));
/*     */       }
/* 127 */       this.iRouteSize = this.lRoute.size();
/*     */       
/* 129 */       if (!trySpendNavalOil(nCivID, iFromProvinceIDExtra)) {
/* 130 */         stopMovementAtProvince(iFromProvinceIDExtra);
/*     */         return;
/*     */       }
/* 133 */       buildMoveUnitsLine_FromToTheSameProvince(true, nCivID);
/*     */     } 
/*     */   }
/*     */   
/*     */   public MoveUnits(M_MoveUnits_Command_2.MoveUnitsCommand moveUnitsCommand) {
/* 134 */     this.key = moveUnitsCommand.key;
/* 135 */     this.extraArmyY = 0;
/*     */     
/* 137 */     this.turnID = moveUnitsCommand.turnID;
/*     */     
/* 139 */     updateColorLine(moveUnitsCommand.civID, moveUnitsCommand.inRetreat);
/*     */     
/* 141 */     this.fSpeed = moveUnitsCommand.fSpeed;
/*     */     
/* 143 */     this.lRoute = moveUnitsCommand.lRoute;
/* 144 */     this.iRouteSize = this.lRoute.size();
/*     */     
/* 146 */     this.inRetreat = moveUnitsCommand.inRetreat;
/*     */     
/* 148 */     this.doneMovementProgressWidth = moveUnitsCommand.doneMovementProgressWidth;
/* 149 */     this.currentMovementProgressWidth = moveUnitsCommand.currentMovementProgressWidth;
/* 150 */     this.movementProgressOverWidth = moveUnitsCommand.movementProgressOverWidth;
/*     */     
/* 152 */     if (this.iRouteSize > 1) {
/* 153 */       buildMoveUnitsLine_FromToTheSameProvince(true, moveUnitsCommand.civID);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void updateColorLine(int nCivID, boolean inRetreat) {
/* 160 */     if (inRetreat) {
/* 161 */       this.colorLine = Colors.HOVER_NEGATIVE;
/*     */     }
/* 163 */     else if (nCivID == Game.player.iCivID) {
/* 164 */       this.colorLine = Colors.HOVER_GOLD;
/*     */     } else {
/*     */       
/* 167 */       this.colorLine = CFG.getColorStep(Colors.HOVER_GOLD, Game.getCiv(nCivID).getColor(1.0F), 60, 100, 0.4F);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void updateSpeed(int nCivID, int iFromProvinceID) {
/* 173 */     int tArmyID = Game.getProvince(iFromProvinceID).getArmyKeyID(this.key);
/* 174 */     this.fSpeed = GameValues.army.MIN_ARMY_MOVEMENT_SPEED;
/*     */     
/*     */     try {
/* 177 */       if (tArmyID >= 0) {
/*     */         
/* 179 */         this.fSpeed = Math.max(GameValues.army.MIN_ARMY_MOVEMENT_SPEED, 
/* 180 */             Game.getProvince(iFromProvinceID).getArmy(tArmyID).getArmyMovementSpeed() * (this.inRetreat ? GameValues.army.RETREATING_ARMY_MOVEMENT_SPEED : 1.0F));
/*     */       } else {
/*     */         
/* 183 */         Game.ArmyPos nArmyPos = Game.findArmy_FullCheck(nCivID, this.key);
/*     */         
/* 185 */         if (nArmyPos != null) {
/* 186 */           this.fSpeed = Math.max(GameValues.army.MIN_ARMY_MOVEMENT_SPEED, Game.getProvince(nArmyPos.iProvinceID).getArmy(nArmyPos.iID).getArmyMovementSpeed() * (this.inRetreat ? GameValues.army.RETREATING_ARMY_MOVEMENT_SPEED : 1.0F));
/*     */         
/*     */         }
/* 189 */         else if (this.fSpeed <= GameValues.army.MIN_ARMY_MOVEMENT_SPEED) {
/* 190 */           this.fSpeed = GameValues.army.MIN_ARMY_MOVEMENT_SPEED * (this.inRetreat ? GameValues.army.RETREATING_ARMY_MOVEMENT_SPEED : 1.0F);
/*     */         }
/*     */       
/*     */       } 
/* 194 */     } catch (Exception ex) {
/* 195 */       CFG.exceptionStack(ex);
/*     */       
/* 197 */       if (this.fSpeed <= GameValues.army.MIN_ARMY_MOVEMENT_SPEED) {
/* 198 */         this.fSpeed = GameValues.army.MIN_ARMY_MOVEMENT_SPEED * (this.inRetreat ? GameValues.army.RETREATING_ARMY_MOVEMENT_SPEED : 1.0F);
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public class Node
/*     */   {
/*     */     int provinceID;
/*     */     Node parent;
/*     */     float gCost;
/*     */     float hCost;
/*     */     
/*     */     public Node(int provinceID, Node parent, float gCost, float hCost) {
/* 212 */       this.provinceID = provinceID;
/* 213 */       this.parent = parent;
/* 214 */       this.gCost = gCost;
/* 215 */       this.hCost = hCost;
/*     */     }
/*     */     
/*     */     public float getFCost() {
/* 219 */       return this.gCost + this.hCost;
/*     */     }
/*     */   }
/*     */   
/*     */   protected boolean buildRoute2(int nCivID, int fromProvinceID, int toProvinceID, boolean landOnly) {
/* 224 */     this.lRoute.clear();
/*     */     
/* 226 */     if (fromProvinceID < 0 || toProvinceID < 0 || Game.getProvince(toProvinceID).getWasteland() >= 0) {
/* 227 */       return false;
/*     */     }
/* 229 */     if (!canTravelToProvince(nCivID, toProvinceID, fromProvinceID)) {
/* 230 */       return false;
/*     */     }
/*     */     
/* 233 */     PriorityQueue<Node> openSet = new PriorityQueue<>(Comparator.comparingDouble(Node::getFCost));
/* 234 */     Map<Integer, Node> closedSet = new HashMap<>();
/*     */     
/* 233 */     Node startNode = new Node(fromProvinceID, null, 0.0F, 0.0F);
/* 234 */     openSet.add(startNode);
/* 235 */     closedSet.put(Integer.valueOf(fromProvinceID), startNode);
/*     */     
/* 237 */     while (!openSet.isEmpty()) {
/* 238 */       Node currentNode = openSet.poll();
/*     */       
/* 240 */       if (currentNode.provinceID == toProvinceID) {
/* 241 */         setPath(fromProvinceID, toProvinceID, reconstructPath(currentNode), toProvinceID, fromProvinceID);
/* 242 */         return true;
/*     */       } 
/*     */       Iterator<Integer> iterator;
/* 245 */       for (iterator = (Game.getProvince(currentNode.provinceID)).lNeighboringProvinces.iterator(); iterator.hasNext(); ) { int neighbor = ((Integer)iterator.next()).intValue();
/* 246 */         if (!closedSet.containsKey(Integer.valueOf(neighbor))) {
/* 247 */           if (canTravelToProvince(nCivID, Game.getProvince(neighbor).getProvinceID(), fromProvinceID) && canBeUsedInPath(nCivID, Game.getProvince(neighbor).getProvinceID(), this.inRetreat, fromProvinceID)) {
/* 248 */             float gCost = currentNode.gCost + Game.getManhattanDistance(currentNode.provinceID, neighbor);
/* 249 */             float hCost = Game.getManhattanDistance(neighbor, toProvinceID);
/* 250 */             float fCost = gCost + hCost;
/*     */             
/* 252 */             Node neighborNode = new Node(neighbor, currentNode, gCost, hCost);
/*     */             
/* 254 */             if (!openSet.contains(neighborNode) || fCost < ((Node)openSet.peek()).getFCost()) {
/* 255 */               if (openSet.contains(neighborNode)) {
/* 256 */                 openSet.remove(neighborNode);
/*     */               }
/* 258 */               openSet.add(neighborNode);
/*     */             } 
/* 260 */             closedSet.put(Integer.valueOf(neighbor), neighborNode);
/*     */             continue;
/*     */           } 
/* 263 */           closedSet.put(Integer.valueOf(neighbor), null);
/*     */         }  }
/*     */ 
/*     */ 
/*     */       
/* 268 */       if (!landOnly && canUseSeaRoute(fromProvinceID)) {
/* 269 */         for (iterator = (Game.getProvince(currentNode.provinceID)).lNeighboringSeaProvinces.iterator(); iterator.hasNext(); ) { int neighbor = ((Integer)iterator.next()).intValue();
/* 270 */           if (!closedSet.containsKey(Integer.valueOf(neighbor))) {
/* 271 */             if (!StrategicCanalPassageService.canPass(nCivID, currentNode.provinceID, neighbor)) {
/* 272 */               closedSet.put(Integer.valueOf(neighbor), null);
/*     */               continue;
/*     */             }
/* 275 */             float gCost = currentNode.gCost + Game.getDistanceFromProvinceToProvince(currentNode.provinceID, neighbor);
/* 276 */             float hCost = Game.getDistanceFromProvinceToProvince(neighbor, toProvinceID);
/* 277 */             float fCost = gCost + hCost;
/*     */             
/* 275 */             Node neighborNode = new Node(neighbor, currentNode, gCost, hCost);
/*     */             
/* 277 */             if (!openSet.contains(neighborNode)) {
/* 278 */               openSet.add(neighborNode);
/*     */             }
/* 280 */             else if (fCost < ((Node)openSet.peek()).getFCost()) {
/* 281 */               if (openSet.contains(neighborNode)) {
/* 282 */                 openSet.remove(neighborNode);
/*     */               }
/* 284 */               openSet.add(neighborNode);
/*     */             } 
/*     */             
/* 287 */             closedSet.put(Integer.valueOf(neighbor), neighborNode);
/*     */           }  }
/*     */       
/*     */       }
/*     */     } 
/*     */     
/* 293 */     return false;
/*     */   }
/*     */   
/*     */   private static List<Integer> reconstructPath(Node node) {
/* 297 */     List<Integer> path = new ArrayList<>();
/*     */     
/* 299 */     while (node != null) {
/* 300 */       path.add(Integer.valueOf(node.provinceID));
/* 301 */       node = node.parent;
/*     */     } 
/* 303 */     Collections.reverse(path);
/*     */     
/* 305 */     path.remove(0);
/*     */     
/* 307 */     return path;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected boolean buildRoute(int nCivID, int fromProvinceID, int toProvinceID, boolean landOnly) {
/* 313 */     this.lRoute.clear();
/*     */     
/* 315 */     if (fromProvinceID < 0 || toProvinceID < 0 || Game.getProvince(toProvinceID).getWasteland() >= 0) {
/* 316 */       return false;
/*     */     }
/* 318 */     if (!canTravelToProvince(nCivID, toProvinceID, fromProvinceID)) {
/* 319 */       return false;
/*     */     }
/*     */     
/* 322 */     List<Integer> was = new ArrayList<>();
/* 320 */     was.add(Integer.valueOf(fromProvinceID));
/* 321 */     for (int i = 0; i < Game.getProvincesSize(); i++) {
/* 322 */       setWas(i, false);
/*     */     }
/* 324 */     setWas(fromProvinceID, true);
/*     */     
/* 326 */     List<Integer> in = new ArrayList<>();
/* 327 */     List<List<Integer>> inPath = new ArrayList<>();
/*     */     
/* 329 */     Province provinceA = Game.getProvince(fromProvinceID);
/*     */     int j;
/* 331 */     for (j = 0; j < provinceA.getNeighboringProvincesSize(); j++) {
/* 332 */       if (canTravelToProvince(nCivID, provinceA.getNeighboringProvinces(j), fromProvinceID) && canBeUsedInPath(nCivID, provinceA.getNeighboringProvinces(j), this.inRetreat, fromProvinceID)) {
/* 333 */         in.add(Integer.valueOf(Game.getProvince(provinceA.getNeighboringProvinces(j)).getProvinceID()));
/*     */         
/* 335 */         List<Integer> tP = new ArrayList<>();
/* 336 */         tP.add(Integer.valueOf(Game.getProvince(provinceA.getNeighboringProvinces(j)).getProvinceID()));
/* 337 */         inPath.add(tP);
/*     */         
/* 339 */         was.add(Integer.valueOf(Game.getProvince(provinceA.getNeighboringProvinces(j)).getProvinceID()));
/* 340 */         setWas(Game.getProvince(provinceA.getNeighboringProvinces(j)).getProvinceID(), true);
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 345 */     if (!landOnly && canUseSeaRoute(fromProvinceID) && !provinceA.getSeaProvince()) {
/* 346 */       for (j = 0; j < provinceA.getNeighboringSeaProvincesSize(); j++) {
/* 347 */         if (!StrategicCanalPassageService.canPass(nCivID, provinceA.getProvinceID(), Game.getProvince(provinceA.getNeighboringSeaProvinces(j)).getProvinceID())) {
/*     */           continue;
/*     */         }
/* 350 */         in.add(Integer.valueOf(Game.getProvince(provinceA.getNeighboringSeaProvinces(j)).getProvinceID()));
/*     */         
/* 349 */         List<Integer> tP = new ArrayList<>();
/* 350 */         tP.add(Integer.valueOf(Game.getProvince(provinceA.getNeighboringSeaProvinces(j)).getProvinceID()));
/* 351 */         inPath.add(tP);
/*     */         
/* 353 */         was.add(Integer.valueOf(Game.getProvince(provinceA.getNeighboringSeaProvinces(j)).getProvinceID()));
/* 354 */         setWas(Game.getProvince(provinceA.getNeighboringSeaProvinces(j)).getProvinceID(), true);
/*     */       } 
/*     */     }
/*     */     
/* 358 */     for (j = 0; j < in.size(); j++) {
/* 359 */       if (Game.getProvince(((Integer)in.get(j)).intValue()).getProvinceID() == toProvinceID) {
/* 360 */         setPath(fromProvinceID, toProvinceID, inPath.get(j), toProvinceID, fromProvinceID);
/* 361 */         clearWas(was);
/* 362 */         return true;
/*     */       } 
/*     */     } 
/*     */     
/* 366 */     buildPath(nCivID, was, in, inPath, fromProvinceID, toProvinceID, true, landOnly);
/*     */     
/* 368 */     return true;
/*     */   }
/*     */   
/*     */   protected boolean buildPath(int civID, List<Integer> was, List<Integer> in, List<List<Integer>> inPath, int from, int lookingFor, boolean forDirection, boolean landOnly) {
/* 372 */     List<Integer> nIN = new ArrayList<>();
/* 373 */     List<List<Integer>> nINPath = new ArrayList<>();
/*     */     
/* 375 */     if (forDirection) {
/* 376 */       for (int i = 0; i < in.size(); i++) {
/* 377 */         int j; for (j = 0; j < Game.getProvince(((Integer)in.get(i)).intValue()).getNeighboringProvincesSize(); j++) {
/* 378 */           if (!getWas(Game.getProvince(Game.getProvince(((Integer)in.get(i)).intValue()).getNeighboringProvinces(j)).getProvinceID()) && 
/* 379 */             canTravelToProvince(civID, Game.getProvince(Game.getProvince(((Integer)in.get(i)).intValue()).getNeighboringProvinces(j)).getProvinceID(), from) &&
/* 380 */             canBeUsedInPath(civID, Game.getProvince(Game.getProvince(((Integer)in.get(i)).intValue()).getNeighboringProvinces(j)).getProvinceID(), this.inRetreat, from)) {
/*     */             
/* 381 */             if (Game.getProvince(Game.getProvince(((Integer)in.get(i)).intValue()).getNeighboringProvinces(j)).getProvinceID() == lookingFor) {
/* 382 */               setPath(from, lookingFor, inPath.get(i), lookingFor, from);
/* 383 */               clearWas(was);
/* 384 */               return true;
/*     */             } 
/*     */             
/* 387 */             nIN.add(Integer.valueOf(Game.getProvince(Game.getProvince(((Integer)in.get(i)).intValue()).getNeighboringProvinces(j)).getProvinceID()));
/* 388 */             List<Integer> tPL = new ArrayList<>(inPath.get(i));
/* 389 */             tPL.add(Integer.valueOf(Game.getProvince(Game.getProvince(((Integer)in.get(i)).intValue()).getNeighboringProvinces(j)).getProvinceID()));
/*     */             
/* 391 */             nINPath.add(tPL);
/*     */             
/* 393 */             setWas(Game.getProvince(Game.getProvince(((Integer)in.get(i)).intValue()).getNeighboringProvinces(j)).getProvinceID(), true);
/* 394 */             was.add(Integer.valueOf(Game.getProvince(Game.getProvince(((Integer)in.get(i)).intValue()).getNeighboringProvinces(j)).getProvinceID()));
/*     */           } 
/*     */         } 
/*     */ 
/*     */ 
/*     */         
/* 400 */         if (!landOnly && canUseSeaRoute(from) && !Game.getProvince(((Integer)in.get(i)).intValue()).getSeaProvince()) {
/* 401 */           for (j = 0; j < Game.getProvince(((Integer)in.get(i)).intValue()).getNeighboringSeaProvincesSize(); j++) {
/* 402 */             if (!getWas(Game.getProvince(Game.getProvince(((Integer)in.get(i)).intValue()).getNeighboringSeaProvinces(j)).getProvinceID()) && 
/* 403 */               StrategicCanalPassageService.canPass(civID, ((Integer)in.get(i)).intValue(), Game.getProvince(Game.getProvince(((Integer)in.get(i)).intValue()).getNeighboringSeaProvinces(j)).getProvinceID())) {
/* 404 */               if (Game.getProvince(Game.getProvince(((Integer)in.get(i)).intValue()).getNeighboringSeaProvinces(j)).getProvinceID() == lookingFor) {
/* 404 */                 setPath(from, lookingFor, inPath.get(i), lookingFor, from);
/* 405 */                 clearWas(was);
/* 406 */                 return true;
/*     */               } 
/*     */               
/* 409 */               nIN.add(Integer.valueOf(Game.getProvince(Game.getProvince(((Integer)in.get(i)).intValue()).getNeighboringSeaProvinces(j)).getProvinceID()));
/* 410 */               List<Integer> tPL = new ArrayList<>(inPath.get(i));
/* 411 */               tPL.add(Integer.valueOf(Game.getProvince(Game.getProvince(((Integer)in.get(i)).intValue()).getNeighboringSeaProvinces(j)).getProvinceID()));
/*     */               
/* 413 */               nINPath.add(tPL);
/*     */               
/* 415 */               setWas(Game.getProvince(Game.getProvince(((Integer)in.get(i)).intValue()).getNeighboringSeaProvinces(j)).getProvinceID(), true);
/* 416 */               was.add(Integer.valueOf(Game.getProvince(Game.getProvince(((Integer)in.get(i)).intValue()).getNeighboringSeaProvinces(j)).getProvinceID()));
/*     */             }
/*     */           
/*     */           }
/*     */         
/*     */         }
/*     */       }
/*     */     
/*     */     } else {
/*     */       
/* 426 */       for (int i = 0; i < in.size(); i++) {
/* 427 */         int j; for (j = Game.getProvince(((Integer)in.get(i)).intValue()).getNeighboringProvincesSize() - 1; j >= 0; j--) {
/* 428 */           if (!getWas(Game.getProvince(Game.getProvince(((Integer)in.get(i)).intValue()).getNeighboringProvinces(j)).getProvinceID()) && 
/* 429 */             canTravelToProvince(civID, Game.getProvince(Game.getProvince(((Integer)in.get(i)).intValue()).getNeighboringProvinces(j)).getProvinceID(), from) &&
/* 430 */             canBeUsedInPath(civID, Game.getProvince(Game.getProvince(((Integer)in.get(i)).intValue()).getNeighboringProvinces(j)).getProvinceID(), this.inRetreat, from)) {
/* 430 */             if (Game.getProvince(Game.getProvince(((Integer)in.get(i)).intValue()).getNeighboringProvinces(j)).getProvinceID() == lookingFor) {
/* 431 */               setPath(from, lookingFor, inPath.get(i), lookingFor, from);
/* 432 */               clearWas(was);
/* 433 */               return true;
/*     */             } 
/*     */             
/* 436 */             nIN.add(Integer.valueOf(Game.getProvince(Game.getProvince(((Integer)in.get(i)).intValue()).getNeighboringProvinces(j)).getProvinceID()));
/* 437 */             List<Integer> tPL = new ArrayList<>(inPath.get(i));
/* 438 */             tPL.add(Integer.valueOf(Game.getProvince(Game.getProvince(((Integer)in.get(i)).intValue()).getNeighboringProvinces(j)).getProvinceID()));
/*     */             
/* 440 */             nINPath.add(tPL);
/*     */             
/* 442 */             setWas(Game.getProvince(Game.getProvince(((Integer)in.get(i)).intValue()).getNeighboringProvinces(j)).getProvinceID(), true);
/* 443 */             was.add(Integer.valueOf(Game.getProvince(Game.getProvince(((Integer)in.get(i)).intValue()).getNeighboringProvinces(j)).getProvinceID()));
/*     */           } 
/*     */         } 
/*     */ 
/*     */ 
/*     */         
/* 449 */         if (!landOnly && canUseSeaRoute(from) && !Game.getProvince(((Integer)in.get(i)).intValue()).getSeaProvince()) {
/* 450 */           for (j = Game.getProvince(((Integer)in.get(i)).intValue()).getNeighboringSeaProvincesSize() - 1; j >= 0; j--) {
/* 451 */             if (!getWas(Game.getProvince(Game.getProvince(((Integer)in.get(i)).intValue()).getNeighboringSeaProvinces(j)).getProvinceID()) && 
/* 452 */               StrategicCanalPassageService.canPass(civID, ((Integer)in.get(i)).intValue(), Game.getProvince(Game.getProvince(((Integer)in.get(i)).intValue()).getNeighboringSeaProvinces(j)).getProvinceID())) {
/* 453 */               if (Game.getProvince(Game.getProvince(((Integer)in.get(i)).intValue()).getNeighboringSeaProvinces(j)).getProvinceID() == lookingFor) {
/* 453 */                 setPath(from, lookingFor, inPath.get(i), lookingFor, from);
/* 454 */                 clearWas(was);
/* 455 */                 return true;
/*     */               } 
/*     */               
/* 458 */               nIN.add(Integer.valueOf(Game.getProvince(Game.getProvince(((Integer)in.get(i)).intValue()).getNeighboringSeaProvinces(j)).getProvinceID()));
/* 459 */               List<Integer> tPL = new ArrayList<>(inPath.get(i));
/* 460 */               tPL.add(Integer.valueOf(Game.getProvince(Game.getProvince(((Integer)in.get(i)).intValue()).getNeighboringSeaProvinces(j)).getProvinceID()));
/*     */               
/* 462 */               nINPath.add(tPL);
/*     */               
/* 464 */               setWas(Game.getProvince(Game.getProvince(((Integer)in.get(i)).intValue()).getNeighboringSeaProvinces(j)).getProvinceID(), true);
/* 465 */               was.add(Integer.valueOf(Game.getProvince(Game.getProvince(((Integer)in.get(i)).intValue()).getNeighboringSeaProvinces(j)).getProvinceID()));
/*     */             } 
/*     */           } 
/*     */         }
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 473 */     if (nIN.isEmpty()) {
/* 474 */       return false;
/*     */     }
/*     */     
/*     */     try {
/* 478 */       return buildPath(civID, was, nIN, nINPath, from, lookingFor, !forDirection, landOnly);
/* 479 */     } catch (StackOverflowError ex) {
/* 480 */       clearWas(was);
/* 481 */       return false;
/*     */     } 
/*     */   }
/*     */   
/*     */   protected final void clearWas(List<Integer> was) {
/* 486 */     for (int i = was.size() - 1; i >= 0; i--) {
/* 487 */       setWas(((Integer)was.get(i)).intValue(), true);
/*     */     }
/*     */   }
/*     */   
/*     */   protected final void setPath(int p1, int p2, List<Integer> lPath, int toProvinceID, int fromProvinceID) {
/* 492 */     this.lRoute.add(Integer.valueOf(fromProvinceID));
/*     */     
/* 494 */     for (int i = 0; i < lPath.size(); i++) {
/* 495 */       this.lRoute.add(lPath.get(i));
/*     */     }
/* 497 */     if (toProvinceID != ((Integer)this.lRoute.get(this.lRoute.size() - 1)).intValue()) {
/* 498 */       this.lRoute.add(Integer.valueOf(toProvinceID));
/*     */     }
/*     */     
/* 501 */     this.iRouteSize = this.lRoute.size();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static final boolean isFriendlyProvince(int civID, int toProvinceID) {
/* 507 */     return (GameValues.move.ENABLE_MOVE_UNITS_TO_ANY_PROVINCE || 
/* 508 */       Game.getProvince(toProvinceID).getCivID() == civID || 
/* 509 */       Game.getProvince(toProvinceID).getCivID() == 0 || 
/* 510 */       Game.getProvince(toProvinceID).getSeaProvince() || 
/* 511 */       (Game.getCiv(civID)).diplomacy.haveAlliance(Game.getProvince(toProvinceID).getCivID()) || 
/* 512 */       Game.getCiv(civID).areInAllianceSpecial(Game.getProvince(toProvinceID).getCivID()) || 
/* 513 */       Game.getCiv(civID).getPuppetOfCivID() == Game.getProvince(toProvinceID).getCivID() || 
/* 514 */       Game.getCiv(Game.getProvince(toProvinceID).getCivID()).getPuppetOfCivID() == civID || 
/* 515 */       Game.getCiv(Game.getProvince(toProvinceID).getCivID()).getPuppetOfCivID() == Game.getCiv(civID).getPuppetOfCivID() || 
/* 516 */       (Game.getCiv(civID)).diplomacy.militaryAccess.containsKey(Integer.valueOf(Game.getProvince(toProvinceID).getCivID())) || civID < 0);
/*     */   }
/*     */ 
/*     */   
/*     */   public static final boolean isFriendlyProvince_OrAtWAr(int civID, int nProvinceID) {
/* 521 */     return (isFriendlyProvince(civID, nProvinceID) || DiplomacyManager.isAtWar(civID, Game.getProvince(nProvinceID).getCivID()));
/*     */   }
/*     */   
/*     */   public static boolean canBeUsedInPath(int nCivID, int nProvinceID, boolean inRetreat, int fromProvince) {
/* 525 */     if (Game.getProvince(nProvinceID).getWasteland() >= 0) {
/* 526 */       return false;
/*     */     }
/* 528 */     if (!StrategicCanalPassageService.canPass(nCivID, fromProvince, nProvinceID)) {
/* 529 */       return false;
/*     */     }
/*     */     
/* 532 */     return (inRetreat || isFriendlyProvince_OrAtWAr(nCivID, nProvinceID) || Game.getProvince(nProvinceID).getCivID() == Game.getProvince(fromProvince).getCivID());
/*     */   }
/*     */   
/*     */   private boolean canTravelToProvince(int nCivID, int targetProvinceID, int fromProvinceID) {
/* 536 */     if (!StrategicCanalPassageService.canPass(nCivID, fromProvinceID, targetProvinceID)) {
/* 537 */       return false;
/*     */     }
/* 539 */     if (isNavalMovement(fromProvinceID)) {
/* 540 */       return NavalArmyManager.isCoastalOrSeaProvince(targetProvinceID);
/*     */     }
/* 542 */     return !Game.getProvince(targetProvinceID).getSeaProvince();
/*     */   }
/*     */   
/*     */   private boolean canUseSeaRoute(int fromProvinceID) {
/* 540 */     return isNavalMovement(fromProvinceID);
/*     */   }
/*     */   
/*     */   private boolean isNavalMovement(int fromProvinceID) {
/* 544 */     return NavalArmyManager.isNavalArmyDivision(fromProvinceID, this.key);
/*     */   }
/*     */   
/*     */   private boolean requiresNavalOil(int fromProvinceID) {
/* 548 */     return (isNavalMovement(fromProvinceID) && !Game.getProvince(fromProvinceID).getSeaProvince());
/*     */   }
/*     */   
/*     */   private boolean trySpendNavalOil(int civID, int fromProvinceID) {
/* 552 */     if (!requiresNavalOil(fromProvinceID)) {
/* 553 */       return true;
/*     */     }
/* 555 */     if (LeagueOilManager.getOil(civID) < NAVAL_MOVE_OIL_COST) {
/* 556 */       showInsufficientOilToast(civID);
/* 557 */       return false;
/*     */     }
/* 559 */     LeagueOilManager.addOil(civID, -NAVAL_MOVE_OIL_COST);
/* 560 */     return true;
/*     */   }
/*     */   
/*     */   private void showInsufficientOilToast(int civID) {
/* 564 */     if (civID == Game.player.iCivID) {
/* 565 */       Game.menuManager.addToastInsufficient("Petrol: ", NAVAL_MOVE_OIL_COST + "L", LeagueOilAssets.getOilBarImage());
/*     */     }
/*     */   }
/*     */   
/*     */   private void stopMovementAtProvince(int provinceID) {
/* 570 */     this.lRoute.clear();
/* 571 */     this.lRoute.add(Integer.valueOf(provinceID));
/* 572 */     this.iRouteSize = this.lRoute.size();
/* 573 */     this.iWidth.clear();
/* 574 */     this.doneMovementProgressWidth = 0.0F;
/* 575 */     this.currentMovementProgressWidth = 0.0F;
/* 576 */     this.movementProgressOverWidth = 0.0F;
/* 577 */     this.fMovingPercentage = 0.0F;
/* 578 */     this.fCurrentMovingPercentage = 0.0F;
/* 579 */     this.littleAnimationMainLine = new LittleAnimation()
/*     */       {
/*     */         public void update() {}
/*     */       };
/* 583 */     this.littleAnimationMovingArmy = new LittleAnimation()
/*     */       {
/*     */         public void update() {}
/*     */       };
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
/*     */   public void update() {
/* 542 */     this.littleAnimationMainLine.update();
/* 543 */     this.littleAnimationMovingArmy.update();
/*     */     
/*     */     try {
/* 546 */       int armyID = Game.getProvince(((Integer)this.lRoute.get(0)).intValue()).getArmyKeyID(this.key);
/*     */       
/* 548 */       if (armyID < 0) {
/*     */         return;
/*     */       }
/*     */       
/* 552 */       Province provinceA = Game.getProvince(((Integer)this.lRoute.get(0)).intValue());
/* 553 */       Province provinceB = Game.getProvince(((Integer)this.lRoute.get(1)).intValue());
/*     */       
/* 555 */       if ((provinceA.getBelowZero() || provinceB.getBelowZero()) && (!provinceA.getBelowZero() || !provinceB.getBelowZero())) {
/* 556 */         if (provinceA.getBelowZero()) {
/* 557 */           if (provinceB.iCenterShiftX > Game.mapBG.getWidth() / 2) {
/* 558 */             (provinceA.getArmy(armyID)).iShiftX_Scaled = (int)((provinceB.iCenterShiftX - Game.mapBG.getWidth() - provinceA.iCenterShiftX) * (this.doneMovementProgressWidth + (this.currentMovementProgressWidth - this.doneMovementProgressWidth) * this.fCurrentMovingPercentage) / ((Integer)this.iWidth.get(0)).intValue());
/*     */           } else {
/*     */             
/* 561 */             (provinceA.getArmy(armyID)).iShiftX_Scaled = (int)((provinceB.iCenterShiftX - provinceA.iCenterShiftX) * (this.doneMovementProgressWidth + (this.currentMovementProgressWidth - this.doneMovementProgressWidth) * this.fCurrentMovingPercentage) / ((Integer)this.iWidth.get(0)).intValue());
/*     */           }
/*     */         
/*     */         }
/* 565 */         else if (provinceA.iCenterShiftX > Game.mapBG.getWidth() / 2) {
/* 566 */           (provinceA.getArmy(armyID)).iShiftX_Scaled = (int)((provinceB.iCenterShiftX + Game.mapBG.getWidth() - provinceA.iCenterShiftX) * (this.doneMovementProgressWidth + (this.currentMovementProgressWidth - this.doneMovementProgressWidth) * this.fCurrentMovingPercentage) / ((Integer)this.iWidth.get(0)).intValue());
/*     */         } else {
/*     */           
/* 569 */           (provinceA.getArmy(armyID)).iShiftX_Scaled = (int)((provinceB.iCenterShiftX - provinceA.iCenterShiftX) * (this.doneMovementProgressWidth + (this.currentMovementProgressWidth - this.doneMovementProgressWidth) * this.fCurrentMovingPercentage) / ((Integer)this.iWidth.get(0)).intValue());
/*     */         }
/*     */       
/*     */       } else {
/*     */         
/* 574 */         (provinceA.getArmy(armyID)).iShiftX_Scaled = (int)((provinceB.iCenterShiftX - provinceA.iCenterShiftX) * (this.doneMovementProgressWidth + (this.currentMovementProgressWidth - this.doneMovementProgressWidth) * this.fCurrentMovingPercentage) / ((Integer)this.iWidth.get(0)).intValue());
/*     */       } 
/*     */       
/* 577 */       (provinceA.getArmy(armyID)).iShiftY_Scaled = (int)((provinceB.iCenterShiftY - provinceA.iCenterShiftY) * (this.doneMovementProgressWidth + (this.currentMovementProgressWidth - this.doneMovementProgressWidth) * this.fCurrentMovingPercentage) / ((Integer)this.iWidth.get(0)).intValue()) + (int)(this.extraArmyY / Game.mapScale.getCurrentScale());
/*     */     }
/* 579 */     catch (Exception exception) {}
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, float nScale) {
/*     */     try {
/* 586 */       Array<Vector2> nPath = new Array();
/*     */       
/* 588 */       if (this.isBelowZero) {
/* 589 */         if (Game.getProvince(((Integer)this.lRoute.get(0)).intValue()).getDrawProvince()) {
/* 590 */           for (int j = 0; j < (int)((this.iPrecision - 2) * this.fMovingPercentage); j++) {
/* 591 */             nPath.add(new Vector2(((this.vPoints[j]).x + Game.getProvince(((Integer)this.lRoute.get(0)).intValue()).getTranslateProvincePosX() + Game.mapBG.getWidth()) * nScale, ((this.vPoints[j]).y - Game.mapCoords
/* 592 */                   .getPosY()) * nScale));
/*     */           }
/*     */         } else {
/*     */           
/* 596 */           for (int j = 0; j < (int)(this.iPrecision * this.fMovingPercentage); j++) {
/* 597 */             nPath.add(new Vector2(((this.vPoints[j]).x + Game.mapCoords.getPosX() + Game.mapBG.getWidth()) * nScale, ((this.vPoints[j]).y - Game.mapCoords
/* 598 */                   .getPosY()) * nScale));
/*     */           }
/*     */         } 
/*     */         
/* 602 */         Renderer.shapeDrawer.setColor(new Color(this.colorLine.r, this.colorLine.g, this.colorLine.b, 0.4F));
/* 603 */         Renderer.shapeDrawer.path((Iterable)nPath, 3.0F * (0.25F + 0.75F * this.fMovingPercentage), JoinType.SMOOTH, true);
/*     */ 
/*     */         
/* 606 */         nPath.clear();
/*     */         
/* 608 */         if (Game.getProvince(((Integer)this.lRoute.get(0)).intValue()).getDrawProvince()) {
/* 609 */           for (int j = 0; j < (int)((this.iPrecision - 2) * this.fMovingPercentage); j++) {
/* 610 */             nPath.add(new Vector2(((this.vPoints[j]).x + Game.getProvince(((Integer)this.lRoute.get(0)).intValue()).getTranslateProvincePosX()) * nScale, ((this.vPoints[j]).y - Game.mapCoords
/* 611 */                   .getPosY()) * nScale));
/*     */           }
/*     */         } else {
/*     */           
/* 615 */           for (int j = 0; j < (int)(this.iPrecision * this.fMovingPercentage); j++) {
/* 616 */             nPath.add(new Vector2(((this.vPoints[j]).x + Game.mapCoords.getPosX()) * nScale, ((this.vPoints[j]).y - Game.mapCoords
/* 617 */                   .getPosY()) * nScale));
/*     */           }
/*     */         } 
/*     */         
/* 621 */         Renderer.shapeDrawer.setColor(new Color(this.colorLine.r, this.colorLine.g, this.colorLine.b, 0.4F));
/* 622 */         Renderer.shapeDrawer.path((Iterable)nPath, 3.0F * (0.25F + 0.75F * this.fMovingPercentage), JoinType.SMOOTH, true);
/*     */       } else {
/*     */         
/* 625 */         if (Game.getProvince(((Integer)this.lRoute.get(0)).intValue()).getDrawProvince()) {
/* 626 */           for (int j = 0; j < (int)((this.iPrecision - 2) * this.fMovingPercentage); j++) {
/* 627 */             nPath.add(new Vector2(((this.vPoints[j]).x + Game.getProvince(((Integer)this.lRoute.get(0)).intValue()).getTranslateProvincePosX()) * nScale, ((this.vPoints[j]).y - Game.mapCoords
/* 628 */                   .getPosY()) * nScale));
/*     */           }
/*     */         } else {
/*     */           
/* 632 */           for (int j = 0; j < (int)(this.iPrecision * this.fMovingPercentage); j++) {
/* 633 */             nPath.add(new Vector2(((this.vPoints[j]).x + Game.mapCoords.getPosX()) * nScale, ((this.vPoints[j]).y - Game.mapCoords
/* 634 */                   .getPosY()) * nScale));
/*     */           }
/*     */         } 
/*     */         
/* 638 */         Renderer.shapeDrawer.setColor(new Color(this.colorLine.r, this.colorLine.g, this.colorLine.b, 0.4F));
/* 639 */         Renderer.shapeDrawer.path((Iterable)nPath, 3.0F * (0.25F + 0.75F * this.fMovingPercentage), JoinType.SMOOTH, true);
/*     */       }
/*     */     
/*     */     }
/* 643 */     catch (Exception exception) {}
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void draw_Ally(SpriteBatch oSB, float nScale) {
/*     */     try {
/* 650 */       Array<Vector2> nPath = new Array();
/*     */       
/* 652 */       if (this.isBelowZero) {
/* 653 */         if (Game.getProvince(((Integer)this.lRoute.get(0)).intValue()).getDrawProvince()) {
/* 654 */           for (int j = 0; j < (int)((this.iPrecision - 2) * this.fMovingPercentage); j++) {
/* 655 */             nPath.add(new Vector2(((this.vPoints[j]).x + Game.getProvince(((Integer)this.lRoute.get(0)).intValue()).getTranslateProvincePosX() + Game.mapBG.getWidth()) * nScale, ((this.vPoints[j]).y - Game.mapCoords
/* 656 */                   .getPosY()) * nScale));
/*     */           }
/*     */         } else {
/*     */           
/* 660 */           for (int j = 0; j < (int)(this.iPrecision * this.fMovingPercentage); j++) {
/* 661 */             nPath.add(new Vector2(((this.vPoints[j]).x + Game.mapCoords.getPosX() + Game.mapBG.getWidth()) * nScale, ((this.vPoints[j]).y - Game.mapCoords
/* 662 */                   .getPosY()) * nScale));
/*     */           }
/*     */         } 
/*     */         
/* 666 */         Renderer.shapeDrawer.setColor(new Color(this.colorLine.r, this.colorLine.g, this.colorLine.b, 0.4F));
/* 667 */         Renderer.shapeDrawer.path((Iterable)nPath, 2.0F * (0.25F + 0.75F * this.fMovingPercentage), JoinType.SMOOTH, true);
/*     */         
/* 669 */         nPath.clear();
/*     */         
/* 671 */         if (Game.getProvince(((Integer)this.lRoute.get(0)).intValue()).getDrawProvince()) {
/* 672 */           for (int j = 0; j < (int)((this.iPrecision - 2) * this.fMovingPercentage); j++) {
/* 673 */             nPath.add(new Vector2(((this.vPoints[j]).x + Game.getProvince(((Integer)this.lRoute.get(0)).intValue()).getTranslateProvincePosX()) * nScale, ((this.vPoints[j]).y - Game.mapCoords
/* 674 */                   .getPosY()) * nScale));
/*     */           }
/*     */         } else {
/*     */           
/* 678 */           for (int j = 0; j < (int)(this.iPrecision * this.fMovingPercentage); j++) {
/* 679 */             nPath.add(new Vector2(((this.vPoints[j]).x + Game.mapCoords.getPosX()) * nScale, ((this.vPoints[j]).y - Game.mapCoords
/* 680 */                   .getPosY()) * nScale));
/*     */           }
/*     */         } 
/*     */         
/* 684 */         Renderer.shapeDrawer.setColor(new Color(this.colorLine.r, this.colorLine.g, this.colorLine.b, 0.4F));
/* 685 */         Renderer.shapeDrawer.path((Iterable)nPath, 2.0F * (0.25F + 0.75F * this.fMovingPercentage), JoinType.SMOOTH, true);
/*     */       } else {
/*     */         
/* 688 */         if (Game.getProvince(((Integer)this.lRoute.get(0)).intValue()).getDrawProvince()) {
/* 689 */           for (int j = 0; j < (int)((this.iPrecision - 2) * this.fMovingPercentage); j++) {
/* 690 */             nPath.add(new Vector2(((this.vPoints[j]).x + Game.getProvince(((Integer)this.lRoute.get(0)).intValue()).getTranslateProvincePosX()) * nScale, ((this.vPoints[j]).y - Game.mapCoords
/* 691 */                   .getPosY()) * nScale));
/*     */           }
/*     */         } else {
/*     */           
/* 695 */           for (int j = 0; j < (int)(this.iPrecision * this.fMovingPercentage); j++) {
/* 696 */             nPath.add(new Vector2(((this.vPoints[j]).x + Game.mapCoords.getPosX()) * nScale, ((this.vPoints[j]).y - Game.mapCoords
/* 697 */                   .getPosY()) * nScale));
/*     */           }
/*     */         } 
/*     */         
/* 701 */         Renderer.shapeDrawer.setColor(new Color(this.colorLine.r, this.colorLine.g, this.colorLine.b, 0.4F));
/* 702 */         Renderer.shapeDrawer.path((Iterable)nPath, 2.0F * (0.25F + 0.75F * this.fMovingPercentage), JoinType.SMOOTH, true);
/*     */       }
/*     */     
/*     */     }
/* 706 */     catch (Exception exception) {}
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void updateToNextProvince(int civID) {
/* 714 */     this.lRoute.remove(0);
/* 715 */     this.iRouteSize = this.lRoute.size();
/*     */     
/* 717 */     if (this.iRouteSize > 1 && !StrategicCanalPassageService.canPass(civID, ((Integer)this.lRoute.get(0)).intValue(), ((Integer)this.lRoute.get(1)).intValue())) {
/* 718 */       stopMovementAtProvince(((Integer)this.lRoute.get(0)).intValue());
/*     */       return;
/*     */     }
/* 721 */     if (this.iRouteSize > 1 && !trySpendNavalOil(civID, ((Integer)this.lRoute.get(0)).intValue())) {
/* 722 */       stopMovementAtProvince(((Integer)this.lRoute.get(0)).intValue());
/*     */       return;
/*     */     }
/* 725 */     buildMoveUnitsLine(false, civID);
/*     */   }
/*     */   
/*     */   public final void buildMoveUnitsLine(boolean updateAnimation, int civID) {
/* 721 */     this.iWidth.clear();
/* 722 */     this.isBelowZero = false;
/*     */     
/* 724 */     buildWidth();
/*     */     
/* 726 */     if (updateAnimation) {
/* 727 */       this.lMovingTime = CFG.currentTimeMillis;
/* 728 */       this.fMovingPercentage = 0.01F;
/*     */       
/* 730 */       this.littleAnimationMainLine = new LittleAnimation()
/*     */         {
/*     */           public void update() {
/* 733 */             MoveUnits.this.fMovingPercentage += (float)(CFG.currentTimeMillis - MoveUnits.this.lMovingTime) / GameValues.inGame.MOVE_UNITS_ANIMATION_DURATION;
/* 734 */             MoveUnits.this.lMovingTime = CFG.currentTimeMillis;
/*     */             
/* 736 */             if (MoveUnits.this.fMovingPercentage >= 1.0F) {
/* 737 */               MoveUnits.this.fMovingPercentage = 1.0F;
/*     */               
/* 739 */               MoveUnits.this.littleAnimationMainLine = new MoveUnits.LittleAnimation()
/*     */                 {
/*     */                   public void update() {}
/*     */                 };
/*     */             } 
/*     */           }
/*     */         };
/*     */     } 
/*     */     
/* 748 */     updateLittleAnimationMovingArmy();
/*     */     
/* 750 */     buildLine(civID);
/*     */   }
/*     */   
/*     */   public final void buildLine(int civID) {
/* 754 */     if (civID == Game.player.iCivID || (Game.getCiv(civID)).isPlayerAlly) {
/*     */ 
/*     */       
/* 757 */       this.iPrecision = 16 * this.iRouteSize;
/* 758 */       this.vPoints = new Vector2[this.iPrecision];
/* 759 */       Vector2[] dataSet = new Vector2[this.iRouteSize + 2];
/*     */       int i;
/* 761 */       for (i = 0; i < this.iRouteSize; i++) {
/* 762 */         if (Game.getProvince(((Integer)this.lRoute.get(i)).intValue()).getBelowZero()) {
/* 763 */           this.isBelowZero = true;
/*     */           
/*     */           break;
/*     */         } 
/*     */       } 
/* 768 */       if (this.isBelowZero) {
/* 769 */         for (i = 0; i < this.iRouteSize; i++) {
/* 770 */           dataSet[i + 1] = new Vector2((
/* 771 */               (Game.getProvince(((Integer)this.lRoute.get(i)).intValue())).iCenterShiftX + ((!Game.getProvince(((Integer)this.lRoute.get(i)).intValue()).getBelowZero() && (Game.getProvince(((Integer)this.lRoute.get(i)).intValue())).iCenterShiftX > Game.mapBG.getWidth() / 2) ? -Game.mapBG.getWidth() : 0)), 
/* 772 */               -(Game.getProvince(((Integer)this.lRoute.get(i)).intValue())).iCenterShiftY);
/*     */         }
/*     */         
/* 775 */         dataSet[0] = new Vector2((
/* 776 */             (Game.getProvince(((Integer)this.lRoute.get(0)).intValue())).iCenterShiftX + ((!Game.getProvince(((Integer)this.lRoute.get(0)).intValue()).getBelowZero() && (Game.getProvince(((Integer)this.lRoute.get(0)).intValue())).iCenterShiftX > Game.mapBG.getWidth() / 2) ? -Game.mapBG.getWidth() : 0)), 
/* 777 */             -(Game.getProvince(((Integer)this.lRoute.get(0)).intValue())).iCenterShiftY);
/* 778 */         dataSet[this.iRouteSize + 1] = new Vector2((
/* 779 */             (Game.getProvince(((Integer)this.lRoute.get(this.iRouteSize - 1)).intValue())).iCenterShiftX + ((!Game.getProvince(((Integer)this.lRoute.get(this.iRouteSize - 1)).intValue()).getBelowZero() && (Game.getProvince(((Integer)this.lRoute.get(this.iRouteSize - 1)).intValue())).iCenterShiftX > Game.mapBG.getWidth() / 2) ? -Game.mapBG.getWidth() : 0)), 
/* 780 */             -(Game.getProvince(((Integer)this.lRoute.get(this.iRouteSize - 1)).intValue())).iCenterShiftY);
/*     */       } else {
/*     */         
/* 783 */         for (i = 0; i < this.iRouteSize; i++) {
/* 784 */           dataSet[i + 1] = new Vector2(
/* 785 */               (Game.getProvince(((Integer)this.lRoute.get(i)).intValue())).iCenterShiftX, 
/* 786 */               -(Game.getProvince(((Integer)this.lRoute.get(i)).intValue())).iCenterShiftY);
/*     */         }
/*     */         
/* 789 */         dataSet[0] = new Vector2(
/* 790 */             (Game.getProvince(((Integer)this.lRoute.get(0)).intValue())).iCenterShiftX, 
/* 791 */             -(Game.getProvince(((Integer)this.lRoute.get(0)).intValue())).iCenterShiftY);
/* 792 */         dataSet[this.iRouteSize + 1] = new Vector2(
/* 793 */             (Game.getProvince(((Integer)this.lRoute.get(this.iRouteSize - 1)).intValue())).iCenterShiftX, 
/* 794 */             -(Game.getProvince(((Integer)this.lRoute.get(this.iRouteSize - 1)).intValue())).iCenterShiftY);
/*     */       } 
/*     */       
/* 797 */       CatmullRomSpline<Vector2> oCatmull = new CatmullRomSpline((Vector[])dataSet, false);
/*     */       
/* 799 */       for (int j = 0; j < this.iPrecision; j++) {
/* 800 */         this.vPoints[j] = new Vector2();
/* 801 */         oCatmull.valueAt(this.vPoints[j], j / (this.iPrecision - 1.0F));
/*     */       } 
/*     */       
/* 804 */       dataSet = null;
/*     */     } 
/*     */   } public static interface LittleAnimation {
/*     */     void update(); }
/*     */   public final void buildWidth() {
/*     */     try {
/* 810 */       for (int i = 0; i < this.iRouteSize - 1; i++) {
/* 811 */         Province provinceA = Game.getProvince(((Integer)this.lRoute.get(i)).intValue());
/* 812 */         Province provinceB = Game.getProvince(((Integer)this.lRoute.get(i + 1)).intValue());
/*     */         
/* 814 */         this.iWidth.add(Integer.valueOf(Math.max(1, (int)Math.ceil(Math.sqrt(((provinceB.iCenterShiftX - provinceA.iCenterShiftX) * (provinceB.iCenterShiftX - provinceA.iCenterShiftX) + (provinceA.iCenterShiftY - provinceB.iCenterShiftY) * (provinceA.iCenterShiftY - provinceB.iCenterShiftY)))) / Game.mapBG.iMapScale)));
/*     */       } 
/* 816 */     } catch (Exception ex) {
/* 817 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */   
/*     */   public final void buildMoveUnitsLine_FromToTheSameProvince(boolean updateAnimation, int civID) {
/* 822 */     this.iWidth.clear();
/* 823 */     this.isBelowZero = false;
/*     */     
/* 825 */     buildWidth();
/*     */     
/* 827 */     if (updateAnimation) {
/* 828 */       this.lMovingTime = CFG.currentTimeMillis;
/* 829 */       this.fMovingPercentage = 0.01F;
/*     */       
/* 831 */       this.littleAnimationMainLine = new LittleAnimation()
/*     */         {
/*     */           public void update() {
/* 834 */             MoveUnits.this.fMovingPercentage += (float)(CFG.currentTimeMillis - MoveUnits.this.lMovingTime) / GameValues.inGame.MOVE_UNITS_ANIMATION_DURATION;
/* 835 */             MoveUnits.this.lMovingTime = CFG.currentTimeMillis;
/*     */             
/* 837 */             if (MoveUnits.this.fMovingPercentage >= 1.0F) {
/* 838 */               MoveUnits.this.fMovingPercentage = 1.0F;
/*     */               
/* 840 */               MoveUnits.this.littleAnimationMainLine = new MoveUnits.LittleAnimation()
/*     */                 {
/*     */                   public void update() {}
/*     */                 };
/*     */             } 
/*     */           }
/*     */         };
/*     */     } 
/*     */     
/* 849 */     updateLittleAnimationMovingArmy();
/*     */     
/* 851 */     buildLine(civID);
/*     */   }
/*     */   
/*     */   public void updateLittleAnimationMovingArmy() {
/* 855 */     this.lCurrentMovingTime = CFG.currentTimeMillis;
/* 856 */     this.fCurrentMovingPercentage = 0.01F;
/*     */     
/* 858 */     this.littleAnimationMovingArmy = new LittleAnimation()
/*     */       {
/*     */         public void update() {
/* 861 */           MoveUnits.this.fCurrentMovingPercentage += (float)(CFG.currentTimeMillis - MoveUnits.this.lCurrentMovingTime) / Game.gameThread.playSpeedTIME;
/* 862 */           MoveUnits.this.lCurrentMovingTime = CFG.currentTimeMillis;
/*     */           
/* 864 */           if (MoveUnits.this.fCurrentMovingPercentage >= 1.0F) {
/* 865 */             MoveUnits.this.fCurrentMovingPercentage = 1.0F;
/*     */             
/* 867 */             MoveUnits.this.littleAnimationMovingArmy = new MoveUnits.LittleAnimation()
/*     */               {
/*     */                 public void update() {}
/*     */               };
/*     */           } 
/*     */         }
/*     */       };
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public int getFromProvinceID() {
/* 879 */     if (this.lRoute.isEmpty()) {
/* 880 */       return -1;
/*     */     }
/* 882 */     return ((Integer)this.lRoute.get(0)).intValue();
/*     */   }
/*     */   
/*     */   public int getToProvinceID() {
/* 886 */     if (this.lRoute.isEmpty()) {
/* 887 */       return -1;
/*     */     }
/* 889 */     if (this.lRoute.size() == 1) {
/* 890 */       return ((Integer)this.lRoute.get(0)).intValue();
/*     */     }
/* 892 */     return ((Integer)this.lRoute.get(1)).intValue();
/*     */   }
/*     */   
/*     */   public int getToProvinceLastID() {
/* 896 */     if (this.lRoute.isEmpty()) {
/* 897 */       return -1;
/*     */     }
/* 899 */     return ((Integer)this.lRoute.get(this.lRoute.size() - 1)).intValue();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final float getProgressPerc() {
/* 893 */     return this.currentMovementProgressWidth / ((Integer)this.iWidth.get(0)).intValue();
/*     */   }
/*     */   
/*     */   public int getWidthTotal() {
/* 897 */     int out = 0;
/*     */     
/* 899 */     for (int i = this.iWidth.size() - 1; i >= 0; i--) {
/* 900 */       out += ((Integer)this.iWidth.get(i)).intValue();
/*     */     }
/*     */     
/* 903 */     return out;
/*     */   }
/*     */   
/*     */   public boolean haveSeaProvince() {
/* 907 */     for (int i = 0; i < this.iRouteSize; i++) {
/* 908 */       if (Game.getProvince(((Integer)this.lRoute.get(i)).intValue()).getSeaProvince()) {
/* 909 */         return true;
/*     */       }
/*     */     } 
/*     */     
/* 913 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean getWas(int nProvinceID) {
/* 919 */     return (Game.getProvince(nProvinceID)).was;
/*     */   }
/*     */   
/*     */   public void setWas(int nProvinceID, boolean nWas) {
/* 923 */     (Game.getProvince(nProvinceID)).was = nWas;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\map\moveUnits\MoveUnits.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */
