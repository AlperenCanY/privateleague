/*     */ package aoc.kingdoms.lukasz.map.province;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*     */ import aoc.kingdoms.lukasz.jakowski.setting.SettingsProvince;
/*     */ import aoc.kingdoms.lukasz.map.diplomacy.Diplomacy_RelationsAction;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ public class ProvinceBorderManager
/*     */ {
/*  13 */   public static List<PBData> lProvinces = new ArrayList<>();
/*  14 */   public static List<PBData> lProvincesLandBySea = new ArrayList<>();
/*  15 */   public static List<PBData> lProvincesSeaBySea = new ArrayList<>();
/*     */   
/*     */   public static long lTimeLine;
/*  18 */   public static int iLineOffset = 0;
/*     */   
/*  20 */   public static int iLineOffsetInterval = 75;
/*     */   
/*     */   public static boolean drawInnerBorder = true;
/*     */   public static boolean drawBorder = true;
/*     */   
/*     */   public static final void update() {
/*  26 */     updateWarColor();
/*     */     
/*  28 */     if (Game.mapScale.getCurrentScale() >= Game.DRAW_INNER_BORDERS && !drawInnerBorder) {
/*  29 */       updateProvinceBorder();
/*  30 */       drawInnerBorder = true;
/*     */     }
/*  32 */     else if (Game.mapScale.getCurrentScale() < Game.DRAW_INNER_BORDERS && drawInnerBorder) {
/*  33 */       updateProvinceBorder();
/*  34 */       drawInnerBorder = false;
/*     */     }
/*  36 */     else if (Game.mapScale.getCurrentScale() > SettingsProvince.value.DRAW_BORDERS && !drawBorder) {
/*  37 */       updateProvinceBorder();
/*  38 */       drawBorder = true;
/*     */     }
/*  40 */     else if (Game.mapScale.getCurrentScale() <= SettingsProvince.value.DRAW_BORDERS && drawBorder) {
/*  41 */       updateProvinceBorder();
/*  42 */       drawBorder = false;
/*     */     } 
/*     */   }
/*     */   
/*  46 */   public static long WAR_COLOR_TIME = 0L;
/*  47 */   public static int WAR_COLOR_STEP = 1;
/*     */   
/*     */   public static boolean warColorMovingBack = false;
/*     */   
/*     */   public static final void updateWarColor() {
/*  52 */     if (GameValues.provinceBorderWar.ENABLE_WAR_BORDER) {
/*  53 */       if (warColorMovingBack) {
/*  54 */         WAR_COLOR_STEP = (int)(WAR_COLOR_STEP + Math.min(100L, CFG.currentTimeMillis - WAR_COLOR_TIME));
/*     */         
/*  56 */         if (WAR_COLOR_STEP < 0) {
/*  57 */           CFG.COLOR_PROVINCE_STRAIGHT_WAR_ACTIVE = CFG.COLOR_PROVINCE_STRAIGHT_WAR;
/*     */           
/*  59 */           WAR_COLOR_TIME = CFG.currentTimeMillis;
/*     */         } else {
/*     */           
/*  62 */           CFG.COLOR_PROVINCE_STRAIGHT_WAR_ACTIVE = CFG.getColorStep(CFG.COLOR_PROVINCE_STRAIGHT_WAR, CFG.COLOR_PROVINCE_STRAIGHT_WAR2, WAR_COLOR_STEP, GameValues.provinceBorderWar.WAR_COLOR_TIME_ANIMATION, 1.0F);
/*     */           
/*  64 */           WAR_COLOR_TIME = CFG.currentTimeMillis;
/*     */           
/*  66 */           if (WAR_COLOR_STEP >= GameValues.provinceBorderWar.WAR_COLOR_TIME_ANIMATION) {
/*  67 */             WAR_COLOR_STEP = -GameValues.provinceBorderWar.WAR_COLOR_TIME_PAUSE2;
/*  68 */             warColorMovingBack = false;
/*     */           } 
/*     */         } 
/*     */       } else {
/*     */         
/*  73 */         WAR_COLOR_STEP = (int)(WAR_COLOR_STEP + Math.min(100L, CFG.currentTimeMillis - WAR_COLOR_TIME));
/*     */         
/*  75 */         if (WAR_COLOR_STEP < 0) {
/*  76 */           CFG.COLOR_PROVINCE_STRAIGHT_WAR_ACTIVE = CFG.COLOR_PROVINCE_STRAIGHT_WAR2;
/*     */           
/*  78 */           WAR_COLOR_TIME = CFG.currentTimeMillis;
/*     */         } else {
/*     */           
/*  81 */           CFG.COLOR_PROVINCE_STRAIGHT_WAR_ACTIVE = CFG.getColorStep(CFG.COLOR_PROVINCE_STRAIGHT_WAR2, CFG.COLOR_PROVINCE_STRAIGHT_WAR, WAR_COLOR_STEP, GameValues.provinceBorderWar.WAR_COLOR_TIME_ANIMATION, 1.0F);
/*     */           
/*  83 */           WAR_COLOR_TIME = CFG.currentTimeMillis;
/*     */           
/*  85 */           if (WAR_COLOR_STEP >= GameValues.provinceBorderWar.WAR_COLOR_TIME_ANIMATION) {
/*  86 */             WAR_COLOR_STEP = -GameValues.provinceBorderWar.WAR_COLOR_TIME_PAUSE;
/*  87 */             warColorMovingBack = true;
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     }
/*     */   }
/*     */   
/*     */   public static final void updateProvinceBorder() {
/*  95 */     for (int i = 0; i < Game.getProvincesSize(); i++) {
/*  96 */       for (int j = 0; j < Game.getProvince(i).getNeighboringProvincesSize(); j++) {
/*  97 */         if (i < Game.getProvince(i).getNeighboringProvinces(j)) {
/*  98 */           if (Game.getProvince(i).getSeaProvince() && Game.getProvince(Game.getProvince(i).getNeighboringProvinces(j)).getSeaProvince()) {
/*  99 */             Game.getProvince(i).getProvinceBordersSeaBySea(Game.getProvince(i).getNeighboringProvinces(j)).updateDrawProvinceBorder(i);
/*     */           }
/* 101 */           else if (Game.getProvince(i).getSeaProvince() || Game.getProvince(Game.getProvince(i).getNeighboringProvinces(j)).getSeaProvince()) {
/* 102 */             Game.getProvince(i).getProvinceBordersLandBySea(Game.getProvince(i).getNeighboringProvinces(j)).updateDrawProvinceBorder(i);
/*     */           } else {
/*     */             
/* 105 */             Game.getProvince(i).getProvinceBordersLandByLand(Game.getProvince(i).getNeighboringProvinces(j)).updateDrawProvinceBorder(i);
/*     */           
/*     */           }
/*     */         
/*     */         }
/* 110 */         else if (Game.getProvince(i).getSeaProvince() && Game.getProvince(Game.getProvince(i).getNeighboringProvinces(j)).getSeaProvince()) {
/* 111 */           Game.getProvince(Game.getProvince(i).getNeighboringProvinces(j)).getProvinceBordersSeaBySea(j).updateDrawProvinceBorder(Game.getProvince(i).getNeighboringProvinces(j));
/*     */         }
/* 113 */         else if (Game.getProvince(i).getSeaProvince() || Game.getProvince(Game.getProvince(i).getNeighboringProvinces(j)).getSeaProvince()) {
/* 114 */           Game.getProvince(Game.getProvince(i).getNeighboringProvinces(j)).getProvinceBordersLandBySea(j).updateDrawProvinceBorder(Game.getProvince(i).getNeighboringProvinces(j));
/*     */         } else {
/*     */           
/* 117 */           Game.getProvince(Game.getProvince(i).getNeighboringProvinces(j)).getProvinceBordersLandByLand(j).updateDrawProvinceBorder(Game.getProvince(i).getNeighboringProvinces(j));
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static final void updateProvinceBorder(int i) {
/* 127 */     for (int j = 0; j < Game.getProvince(i).getNeighboringProvincesSize(); j++) {
/* 128 */       if (i < Game.getProvince(i).getNeighboringProvinces(j)) {
/* 129 */         if (Game.getProvince(i).getSeaProvince() && Game.getProvince(Game.getProvince(i).getNeighboringProvinces(j)).getSeaProvince()) {
/* 130 */           Game.getProvince(i).getProvinceBordersSeaBySea(Game.getProvince(i).getNeighboringProvinces(j)).updateDrawProvinceBorder(i);
/*     */         }
/* 132 */         else if (Game.getProvince(i).getSeaProvince() || Game.getProvince(Game.getProvince(i).getNeighboringProvinces(j)).getSeaProvince()) {
/* 133 */           Game.getProvince(i).getProvinceBordersLandBySea(Game.getProvince(i).getNeighboringProvinces(j)).updateDrawProvinceBorder(i);
/*     */         } else {
/*     */           
/* 136 */           Game.getProvince(i).getProvinceBordersLandByLand(Game.getProvince(i).getNeighboringProvinces(j)).updateDrawProvinceBorder(i);
/*     */         
/*     */         }
/*     */       
/*     */       }
/* 141 */       else if (Game.getProvince(i).getSeaProvince() && Game.getProvince(Game.getProvince(i).getNeighboringProvinces(j)).getSeaProvince()) {
/* 142 */         Game.getProvince(Game.getProvince(i).getNeighboringProvinces(j)).getProvinceBordersSeaBySea(j).updateDrawProvinceBorder(Game.getProvince(i).getNeighboringProvinces(j));
/*     */       }
/* 144 */       else if (Game.getProvince(i).getSeaProvince() || Game.getProvince(Game.getProvince(i).getNeighboringProvinces(j)).getSeaProvince()) {
/* 145 */         Game.getProvince(Game.getProvince(i).getNeighboringProvinces(j)).getProvinceBordersLandBySea(j).updateDrawProvinceBorder(Game.getProvince(i).getNeighboringProvinces(j));
/*     */       } else {
/*     */         
/* 148 */         Game.getProvince(Game.getProvince(i).getNeighboringProvinces(j)).getProvinceBordersLandByLand(j).updateDrawProvinceBorder(Game.getProvince(i).getNeighboringProvinces(j));
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public static class PBData
/*     */   {
/*     */     public int iProvinceID;
/*     */     
/*     */     public int iWithProvinceID;
/*     */     
/*     */     public PBData(int iProvinceID, int iWithProvinceID) {
/* 161 */       this.iProvinceID = iProvinceID;
/* 162 */       this.iWithProvinceID = iWithProvinceID;
/*     */     }
/*     */   }
/*     */   
/* 166 */   public static Action action = new Action()
/*     */     {
/*     */       public void setProvinceID(int nProvinceID) {}
/*     */ 
/*     */ 
/*     */       
/*     */       public void resetProvinceID() {}
/*     */ 
/*     */ 
/*     */       
/*     */       public void update() {}
/*     */     };
/*     */ 
/*     */ 
/*     */   
/*     */   public static final void clearProvinceBorder() {
/*     */     int i;
/*     */     int iSize;
/* 184 */     for (i = 0, iSize = lProvinces.size(); i < iSize; i++) {
/* 185 */       (Game.getProvince(((PBData)lProvinces.get(i)).iProvinceID).getProvinceBordersLandByLand(((PBData)lProvinces.get(i)).iWithProvinceID)).isLocked = false;
/* 186 */       Game.getProvince(((PBData)lProvinces.get(i)).iProvinceID).getProvinceBordersLandByLand(((PBData)lProvinces.get(i)).iWithProvinceID).updateDrawProvinceBorder(((PBData)lProvinces.get(i)).iProvinceID);
/*     */     } 
/*     */     
/* 189 */     lProvinces.clear();
/*     */     
/* 191 */     for (i = 0, iSize = lProvincesLandBySea.size(); i < iSize; i++) {
/* 192 */       (Game.getProvince(((PBData)lProvincesLandBySea.get(i)).iProvinceID).getProvinceBordersLandBySea(((PBData)lProvincesLandBySea.get(i)).iWithProvinceID)).isLocked = false;
/* 193 */       Game.getProvince(((PBData)lProvincesLandBySea.get(i)).iProvinceID).getProvinceBordersLandBySea(((PBData)lProvincesLandBySea.get(i)).iWithProvinceID).updateDrawProvinceBorder(((PBData)lProvincesLandBySea.get(i)).iProvinceID);
/*     */     } 
/*     */     
/* 196 */     lProvincesLandBySea.clear();
/*     */     
/* 198 */     for (i = 0, iSize = lProvincesSeaBySea.size(); i < iSize; i++) {
/* 199 */       (Game.getProvince(((PBData)lProvincesSeaBySea.get(i)).iProvinceID).getProvinceBordersSeaBySea(((PBData)lProvincesSeaBySea.get(i)).iWithProvinceID)).isLocked = false;
/* 200 */       Game.getProvince(((PBData)lProvincesSeaBySea.get(i)).iProvinceID).getProvinceBordersSeaBySea(((PBData)lProvincesSeaBySea.get(i)).iWithProvinceID).updateDrawProvinceBorder(((PBData)lProvincesSeaBySea.get(i)).iProvinceID);
/*     */     } 
/*     */     
/* 203 */     lProvincesSeaBySea.clear();
/*     */   }
/*     */   
/*     */   public static final void updateAction() {
/* 207 */     if (Game.menuManager.getInGame()) {
/* 208 */       action = new Action()
/*     */         {
/*     */           public void setProvinceID(int nProvinceID) {
/*     */             try {
/* 212 */               if (nProvinceID >= 0 && 
/* 213 */                 !Game.menuManager.getVisibleInGame_Civ())
/*     */               {
/*     */                 
/* 216 */                 if (Game.mapModes.iActiveMapModeID != Game.mapModes.MODE_PEACE_VIEW) {
/*     */ 
/*     */ 
/*     */                   
/* 220 */                   ProvinceBorderManager.clearProvinceBorder();
/*     */                   int i;
/* 222 */                   for (i = 0; i < Game.getProvince(nProvinceID).getNeighboringProvincesSize(); i++) {
/* 223 */                     if (Game.getProvince(nProvinceID).getSeaProvince() && Game.getProvince(Game.getProvince(nProvinceID).getNeighboringProvinces(i)).getSeaProvince()) {
/* 224 */                       if (nProvinceID < Game.getProvince(nProvinceID).getNeighboringProvinces(i)) {
/* 225 */                         Game.getProvince(nProvinceID).getProvinceBordersSeaBySea(Game.getProvince(nProvinceID).getNeighboringProvinces(i)).updateDrawProvinceBorder_ActiveProvince();
/* 226 */                         ProvinceBorderManager.lProvincesSeaBySea.add(new ProvinceBorderManager.PBData(nProvinceID, Game.getProvince(nProvinceID).getNeighboringProvinces(i)));
/*     */                       } else {
/*     */                         
/* 229 */                         Game.getProvince(Game.getProvince(nProvinceID).getNeighboringProvinces(i)).getProvinceBordersSeaBySea(nProvinceID).updateDrawProvinceBorder_ActiveProvince();
/* 230 */                         ProvinceBorderManager.lProvincesSeaBySea.add(new ProvinceBorderManager.PBData(Game.getProvince(nProvinceID).getNeighboringProvinces(i), nProvinceID));
/*     */                       }
/*     */                     
/* 233 */                     } else if (Game.getProvince(nProvinceID).getSeaProvince() || Game.getProvince(Game.getProvince(nProvinceID).getNeighboringProvinces(i)).getSeaProvince()) {
/* 234 */                       if (nProvinceID < Game.getProvince(nProvinceID).getNeighboringProvinces(i)) {
/* 235 */                         Game.getProvince(nProvinceID).getProvinceBordersLandBySea(Game.getProvince(nProvinceID).getNeighboringProvinces(i)).updateDrawProvinceBorder_ActiveProvince();
/* 236 */                         ProvinceBorderManager.lProvincesLandBySea.add(new ProvinceBorderManager.PBData(nProvinceID, Game.getProvince(nProvinceID).getNeighboringProvinces(i)));
/*     */                       } else {
/*     */                         
/* 239 */                         Game.getProvince(Game.getProvince(nProvinceID).getNeighboringProvinces(i)).getProvinceBordersLandBySea(nProvinceID).updateDrawProvinceBorder_ActiveProvince();
/* 240 */                         ProvinceBorderManager.lProvincesLandBySea.add(new ProvinceBorderManager.PBData(Game.getProvince(nProvinceID).getNeighboringProvinces(i), nProvinceID));
/*     */                       }
/*     */                     
/*     */                     }
/* 244 */                     else if (nProvinceID < Game.getProvince(nProvinceID).getNeighboringProvinces(i)) {
/* 245 */                       Game.getProvince(nProvinceID).getProvinceBordersLandByLand(Game.getProvince(nProvinceID).getNeighboringProvinces(i)).updateDrawProvinceBorder_ActiveProvince();
/* 246 */                       ProvinceBorderManager.lProvinces.add(new ProvinceBorderManager.PBData(nProvinceID, Game.getProvince(nProvinceID).getNeighboringProvinces(i)));
/*     */                     } else {
/*     */                       
/* 249 */                       Game.getProvince(Game.getProvince(nProvinceID).getNeighboringProvinces(i)).getProvinceBordersLandByLand(nProvinceID).updateDrawProvinceBorder_ActiveProvince();
/* 250 */                       ProvinceBorderManager.lProvinces.add(new ProvinceBorderManager.PBData(Game.getProvince(nProvinceID).getNeighboringProvinces(i), nProvinceID));
/*     */                     } 
/*     */                   } 
/*     */ 
/*     */                   
/* 255 */                   for (i = 0; i < Game.getProvince(nProvinceID).getNeighboringSeaProvincesSize(); i++) {
/* 256 */                     if (nProvinceID < Game.getProvince(nProvinceID).getNeighboringSeaProvinces(i)) {
/* 257 */                       Game.getProvince(nProvinceID).getProvinceBordersLandBySea(Game.getProvince(nProvinceID).getNeighboringSeaProvinces(i)).updateDrawProvinceBorder_ActiveProvince();
/* 258 */                       ProvinceBorderManager.lProvincesLandBySea.add(new ProvinceBorderManager.PBData(nProvinceID, Game.getProvince(nProvinceID).getNeighboringSeaProvinces(i)));
/*     */                     } else {
/*     */                       
/* 261 */                       Game.getProvince(Game.getProvince(nProvinceID).getNeighboringSeaProvinces(i)).getProvinceBordersLandBySea(nProvinceID).updateDrawProvinceBorder_ActiveProvince();
/* 262 */                       ProvinceBorderManager.lProvincesLandBySea.add(new ProvinceBorderManager.PBData(Game.getProvince(nProvinceID).getNeighboringSeaProvinces(i), nProvinceID));
/*     */                     } 
/*     */                   } 
/*     */                 } 
/*     */               }
/* 267 */             } catch (Exception ex) {
/* 268 */               CFG.exceptionStack(ex);
/*     */             } 
/*     */           }
/*     */ 
/*     */           
/*     */           public void resetProvinceID() {
/* 274 */             if (!Game.menuManager.getVisibleInGame_Civ())
/*     */             {
/*     */ 
/*     */               
/* 278 */               ProvinceBorderManager.clearProvinceBorder();
/*     */             }
/*     */           }
/*     */ 
/*     */           
/*     */           public void update() {
/* 284 */             if (ProvinceBorderManager.lTimeLine < CFG.currentTimeMillis - ProvinceBorderManager.iLineOffsetInterval) {
/* 285 */               ProvinceBorderManager.iLineOffset++;
/* 286 */               ProvinceBorderManager.lTimeLine = CFG.currentTimeMillis;
/*     */             }
/*     */           
/*     */           }
/*     */         };
/* 291 */     } else if (Game.menuManager.getInNewGame()) {
/* 292 */       action = new Action()
/*     */         {
/*     */           public void setProvinceID(int nProvinceID) {
/* 295 */             ProvinceBorderManager.updateDrawProvinceBorder_SelectCiv_ByProvinceID(nProvinceID);
/*     */           }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*     */           public void resetProvinceID() {}
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*     */           public void update() {}
/*     */         };
/* 309 */     } else if (Game.menuManager.getInMultiLobby()) {
/* 310 */       action = new Action()
/*     */         {
/*     */           public void setProvinceID(int nProvinceID) {
/* 313 */             ProvinceBorderManager.updateDrawProvinceBorder_SelectCiv_ByProvinceID(nProvinceID);
/*     */           }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*     */           public void resetProvinceID() {}
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*     */           public void update() {}
/*     */         };
/* 327 */     } else if (Game.menuManager.getInGameLost()) {
/* 328 */       action = new Action()
/*     */         {
/*     */           public void setProvinceID(int nProvinceID) {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*     */           public void resetProvinceID() {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*     */           public void update() {}
/*     */         };
/* 345 */     } else if (Game.menuManager.getInInitGameMenu() || Game.menuManager.getInInitGame_Menus() || Game.menuManager.getInLoadScenario()) {
/* 346 */       action = new Action()
/*     */         {
/*     */           public void setProvinceID(int nProvinceID) {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*     */           public void resetProvinceID() {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*     */           public void update() {}
/*     */         };
/*     */     } else {
/* 365 */       action = new Action()
/*     */         {
/*     */           public void setProvinceID(int nProvinceID) {}
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*     */           public void resetProvinceID() {}
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*     */           public void update() {}
/*     */         };
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static final void updateDrawProvinceBorder_SelectCiv_ByProvinceID(int nProvinceID) {
/* 386 */     clearProvinceBorder();
/*     */     
/* 388 */     if (Game.getProvince(nProvinceID).getCivID() > 0 && Game.getCiv(Game.getProvince(nProvinceID).getCivID()).getNumOfProvinces() > 0) {
/* 389 */       for (int o = 0; o < Game.getCiv(Game.getProvince(nProvinceID).getCivID()).getNumOfProvinces(); o++) {
/* 390 */         for (int i = 0; i < Game.getProvince(Game.getCiv(Game.getProvince(nProvinceID).getCivID()).getProvinceID(o)).getNeighboringProvincesSize(); i++) {
/*     */           
/* 392 */           if (Game.getProvince(Game.getCiv(Game.getProvince(nProvinceID).getCivID()).getProvinceID(o)).getCivID() != Game.getProvince(Game.getProvince(Game.getCiv(Game.getProvince(nProvinceID).getCivID()).getProvinceID(o)).getNeighboringProvinces(i)).getCivID()) {
/* 393 */             if (Game.getCiv(Game.getProvince(nProvinceID).getCivID()).getProvinceID(o) < Game.getProvince(Game.getCiv(Game.getProvince(nProvinceID).getCivID()).getProvinceID(o)).getNeighboringProvinces(i)) {
/* 394 */               Game.getProvince(Game.getCiv(Game.getProvince(nProvinceID).getCivID()).getProvinceID(o)).getProvinceBordersLandByLand(Game.getProvince(Game.getCiv(Game.getProvince(nProvinceID).getCivID()).getProvinceID(o)).getNeighboringProvinces(i)).updateDrawProvinceBorder_ActiveCivilizationBorder();
/* 395 */               lProvinces.add(new PBData(Game.getCiv(Game.getProvince(nProvinceID).getCivID()).getProvinceID(o), Game.getProvince(Game.getCiv(Game.getProvince(nProvinceID).getCivID()).getProvinceID(o)).getNeighboringProvinces(i)));
/*     */             } else {
/*     */               
/* 398 */               Game.getProvince(Game.getProvince(Game.getCiv(Game.getProvince(nProvinceID).getCivID()).getProvinceID(o)).getNeighboringProvinces(i)).getProvinceBordersLandByLand(Game.getCiv(Game.getProvince(nProvinceID).getCivID()).getProvinceID(o)).updateDrawProvinceBorder_ActiveCivilizationBorder();
/* 399 */               lProvinces.add(new PBData(Game.getProvince(Game.getCiv(Game.getProvince(nProvinceID).getCivID()).getProvinceID(o)).getNeighboringProvinces(i), Game.getCiv(Game.getProvince(nProvinceID).getCivID()).getProvinceID(o)));
/*     */             } 
/*     */           }
/*     */         } 
/*     */       } 
/*     */     }
/*     */   }
/*     */   
/*     */   public static final void updateDrawProvinceBorder_SelectCiv_ByCivID(int nCivID) {
/* 408 */     clearProvinceBorder();
/*     */     
/* 410 */     if (nCivID > 0 && Game.getCiv(nCivID).getNumOfProvinces() > 0) {
/* 411 */       for (int o = 0; o < Game.getCiv(nCivID).getNumOfProvinces(); o++) {
/* 412 */         for (int i = 0; i < Game.getProvince(Game.getCiv(nCivID).getProvinceID(o)).getNeighboringProvincesSize(); i++) {
/*     */           
/* 414 */           if (Game.getProvince(Game.getCiv(nCivID).getProvinceID(o)).getCivID() != Game.getProvince(Game.getProvince(Game.getCiv(nCivID).getProvinceID(o)).getNeighboringProvinces(i)).getCivID()) {
/* 415 */             if (Game.getCiv(nCivID).getProvinceID(o) < Game.getProvince(Game.getCiv(nCivID).getProvinceID(o)).getNeighboringProvinces(i)) {
/* 416 */               Game.getProvince(Game.getCiv(nCivID).getProvinceID(o)).getProvinceBordersLandByLand(Game.getProvince(Game.getCiv(nCivID).getProvinceID(o)).getNeighboringProvinces(i)).updateDrawProvinceBorder_ActiveCivilizationBorder();
/* 417 */               lProvinces.add(new PBData(Game.getCiv(nCivID).getProvinceID(o), Game.getProvince(Game.getCiv(nCivID).getProvinceID(o)).getNeighboringProvinces(i)));
/*     */             } else {
/*     */               
/* 420 */               Game.getProvince(Game.getProvince(Game.getCiv(nCivID).getProvinceID(o)).getNeighboringProvinces(i)).getProvinceBordersLandByLand(Game.getCiv(nCivID).getProvinceID(o)).updateDrawProvinceBorder_ActiveCivilizationBorder();
/* 421 */               lProvinces.add(new PBData(Game.getProvince(Game.getCiv(nCivID).getProvinceID(o)).getNeighboringProvinces(i), Game.getCiv(nCivID).getProvinceID(o)));
/*     */             } 
/*     */           }
/*     */         } 
/*     */       } 
/*     */     }
/*     */   }
/*     */   
/*     */   public static final void updateDrawProvinceBorder_ImprovingRelations() {
/* 430 */     clearProvinceBorder();
/*     */     
/* 432 */     for (int p = (Game.getCiv(Game.player.iCivID)).diplomacy.iImprovingRelationsSize - 1; p >= 0; p--) {
/* 433 */       int i = ((Diplomacy_RelationsAction)(Game.getCiv(Game.player.iCivID)).diplomacy.improvingRelations.get(p)).iCivID;
/*     */       
/* 435 */       if (i > 0 && Game.getCiv(i).getNumOfProvinces() > 0) {
/* 436 */         for (int o = 0; o < Game.getCiv(i).getNumOfProvinces(); o++) {
/* 437 */           for (int j = 0; j < Game.getProvince(Game.getCiv(i).getProvinceID(o)).getNeighboringProvincesSize(); j++) {
/*     */             
/* 439 */             if (Game.getProvince(Game.getCiv(i).getProvinceID(o)).getCivID() != Game.getProvince(Game.getProvince(Game.getCiv(i).getProvinceID(o)).getNeighboringProvinces(j)).getCivID()) {
/* 440 */               if (Game.getCiv(i).getProvinceID(o) < Game.getProvince(Game.getCiv(i).getProvinceID(o)).getNeighboringProvinces(j)) {
/* 441 */                 Game.getProvince(Game.getCiv(i).getProvinceID(o)).getProvinceBordersLandByLand(Game.getProvince(Game.getCiv(i).getProvinceID(o)).getNeighboringProvinces(j)).updateDrawProvinceBorder_RelationUp();
/* 442 */                 lProvinces.add(new PBData(Game.getCiv(i).getProvinceID(o), Game.getProvince(Game.getCiv(i).getProvinceID(o)).getNeighboringProvinces(j)));
/*     */               } else {
/*     */                 
/* 445 */                 Game.getProvince(Game.getProvince(Game.getCiv(i).getProvinceID(o)).getNeighboringProvinces(j)).getProvinceBordersLandByLand(Game.getCiv(i).getProvinceID(o)).updateDrawProvinceBorder_RelationUp();
/* 446 */                 lProvinces.add(new PBData(Game.getProvince(Game.getCiv(i).getProvinceID(o)).getNeighboringProvinces(j), Game.getCiv(i).getProvinceID(o)));
/*     */               } 
/*     */             }
/*     */           } 
/*     */         } 
/*     */       }
/*     */     } 
/*     */ 
/*     */     
/* 455 */     int nCivID = Game.player.iCivID;
/*     */     
/* 457 */     if (nCivID > 0 && Game.getCiv(nCivID).getNumOfProvinces() > 0)
/* 458 */       for (int o = 0; o < Game.getCiv(nCivID).getNumOfProvinces(); o++) {
/* 459 */         for (int i = 0; i < Game.getProvince(Game.getCiv(nCivID).getProvinceID(o)).getNeighboringProvincesSize(); i++) {
/*     */           
/* 461 */           if (Game.getProvince(Game.getCiv(nCivID).getProvinceID(o)).getCivID() != Game.getProvince(Game.getProvince(Game.getCiv(nCivID).getProvinceID(o)).getNeighboringProvinces(i)).getCivID())
/* 462 */             if (Game.getCiv(nCivID).getProvinceID(o) < Game.getProvince(Game.getCiv(nCivID).getProvinceID(o)).getNeighboringProvinces(i)) {
/* 463 */               Game.getProvince(Game.getCiv(nCivID).getProvinceID(o)).getProvinceBordersLandByLand(Game.getProvince(Game.getCiv(nCivID).getProvinceID(o)).getNeighboringProvinces(i)).updateDrawProvinceBorder_ActiveCivilizationBorder();
/* 464 */               lProvinces.add(new PBData(Game.getCiv(nCivID).getProvinceID(o), Game.getProvince(Game.getCiv(nCivID).getProvinceID(o)).getNeighboringProvinces(i)));
/*     */             } else {
/*     */               
/* 467 */               Game.getProvince(Game.getProvince(Game.getCiv(nCivID).getProvinceID(o)).getNeighboringProvinces(i)).getProvinceBordersLandByLand(Game.getCiv(nCivID).getProvinceID(o)).updateDrawProvinceBorder_ActiveCivilizationBorder();
/* 468 */               lProvinces.add(new PBData(Game.getProvince(Game.getCiv(nCivID).getProvinceID(o)).getNeighboringProvinces(i), Game.getCiv(nCivID).getProvinceID(o)));
/*     */             }  
/*     */         } 
/*     */       }  
/*     */   }
/*     */   
/*     */   public static interface Action {
/*     */     void setProvinceID(int param1Int);
/*     */     
/*     */     void resetProvinceID();
/*     */     
/*     */     void update();
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\map\province\ProvinceBorderManager.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */