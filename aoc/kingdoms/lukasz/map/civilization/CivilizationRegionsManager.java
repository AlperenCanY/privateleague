/*     */ package aoc.kingdoms.lukasz.map.civilization;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.BitmapFont;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import com.badlogic.gdx.math.Matrix4;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ public class CivilizationRegionsManager
/*     */ {
/*  16 */   public static List<Boolean> isProvinceAssigned = new ArrayList<>();
/*     */ 
/*     */ 
/*     */   
/*     */   private static Renderer_CivRegionNames oRenderer_CivRegionNames;
/*     */ 
/*     */   
/*     */   public static boolean updateRegionsInView = true;
/*     */ 
/*     */ 
/*     */   
/*     */   public static final void buildCivilizationsRegions() {
/*     */     int i;
/*  29 */     for (i = 1; i < Game.getCivsSize(); i++) {
/*  30 */       Game.getCiv(i).clearCivRegions_Just();
/*     */     }
/*     */     
/*  33 */     isProvinceAssigned.clear();
/*  34 */     for (i = 0; i < Game.getProvincesSize(); i++) {
/*  35 */       Game.getProvince(i).setCivRegionID(-1);
/*  36 */       isProvinceAssigned.add(Boolean.valueOf(false));
/*     */     } 
/*  38 */     for (i = 0; i < Game.getProvincesSize(); i++) {
/*  39 */       if (Game.getProvince(i).getCivID() != 0 && 
/*  40 */         !((Boolean)isProvinceAssigned.get(i)).booleanValue()) {
/*     */         
/*  42 */         updateIsProvinceAssigned(i, true);
/*  43 */         Game.getCiv(Game.getProvince(i).getCivID()).createCivilizationRegion(i);
/*     */       } 
/*     */     } 
/*     */     
/*  47 */     isProvinceAssigned.clear();
/*     */     
/*  49 */     buildCivilizationsRegions_TextOver();
/*     */   }
/*     */   
/*     */   public static final void buildCivilizationsRegion(int nCivID) {
/*     */     try {
/*  54 */       Game.getCiv(nCivID).clearCivRegions_Just();
/*     */       
/*  56 */       isProvinceAssigned.clear(); int i;
/*  57 */       for (i = 0; i < Game.getProvincesSize(); i++) {
/*  58 */         isProvinceAssigned.add(Boolean.valueOf(false));
/*     */       }
/*     */       
/*  61 */       for (i = 0; i < Game.getCiv(nCivID).getNumOfProvinces(); i++) {
/*  62 */         Game.getProvince(Game.getCiv(nCivID).getProvinceID(i)).setCivRegionID(-1);
/*     */       }
/*     */       
/*  65 */       for (i = 0; i < Game.getCiv(nCivID).getNumOfProvinces(); i++) {
/*  66 */         if (!((Boolean)isProvinceAssigned.get(Game.getCiv(nCivID).getProvinceID(i))).booleanValue()) {
/*  67 */           Game.getCiv(nCivID).createCivilizationRegion(Game.getCiv(nCivID).getProvinceID(i));
/*  68 */           updateIsProvinceAssigned(Game.getCiv(nCivID).getProvinceID(i), true);
/*     */         } 
/*     */       } 
/*     */       
/*  72 */       isProvinceAssigned.clear();
/*     */       
/*  74 */       Renderer.addSimpleTaskCivsNames(new Game.SimpleTask("" + nCivID, nCivID)
/*     */           {
/*     */             public void update() {
/*  77 */               CivilizationRegionsManager.buildCivilizationsRegions_TextOver(this.id);
/*     */             }
/*     */           });
/*  80 */     } catch (Exception exception) {}
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static void updateIsProvinceAssigned(int nProvinceID, boolean nIsProvinceAssigned) {
/*     */     try {
/*  87 */       isProvinceAssigned.set(nProvinceID, Boolean.valueOf(nIsProvinceAssigned));
/*  88 */     } catch (Exception exception) {}
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static final void buildCivilizationsRegions_TextOver() {
/*  96 */     for (int i = 1; i < Game.getCivsSize(); i++) {
/*  97 */       buildCivilizationsRegions_TextOver(i);
/*     */     }
/*     */   }
/*     */   
/*     */   public static final void buildCivilizationsRegions_TextOver(int iCivID) {
/* 102 */     for (int j = 0; j < Game.getCiv(iCivID).getCivRegionsSize(); j++) {
/* 103 */       Game.getCiv(iCivID).getCivRegion(j).buildRegionPath_TriedToUse();
/* 104 */       Game.getCiv(iCivID).getCivRegion(j).buildRegionPath();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/* 110 */   public static float civsRegionsAlpha = 1.0F;
/*     */   
/*     */   public static Matrix4 oldTransformMatrix;
/*     */   
/*     */   public static final void drawCivNames(SpriteBatch oSB) {
/* 115 */     if (Game.mapScale.getCurrentScale() >= Game.DRAW_CIV_NAMES_START_DRAWING_MAP_SCALE) {
/* 116 */       if (drawHideAnimation) {
/* 117 */         if (updateRegionsInView) {
/* 118 */           oRenderer_CivRegionNames.update();
/* 119 */           updateRegionsInView = false;
/*     */         } 
/*     */         
/* 122 */         drawCivNames_Begin(oSB);
/* 123 */         drawCivRegions_Names_UpdateTimeHide();
/* 124 */         oRenderer_CivRegionNames.draw(oSB);
/* 125 */         drawCivNames_End(oSB);
/*     */       } else {
/*     */         
/* 128 */         CIVILIZATIONS_NAMES_TIME = 0L;
/*     */       } 
/*     */     } else {
/*     */       
/* 132 */       if (updateRegionsInView) {
/* 133 */         oRenderer_CivRegionNames.update();
/* 134 */         updateRegionsInView = false;
/*     */       } 
/*     */       
/* 137 */       drawCivNames_Begin(oSB);
/* 138 */       drawCivRegions_Names_UpdateTime();
/* 139 */       oRenderer_CivRegionNames.draw(oSB);
/* 140 */       drawCivNames_End(oSB);
/*     */       
/* 142 */       drawHideAnimation = true;
/* 143 */       CIVILIZATIONS_NAMES_TIME_HIDE = 0L;
/*     */     } 
/*     */     
/* 146 */     oSB.setColor(Color.WHITE);
/*     */   }
/*     */   
/*     */   public static final synchronized void drawCivNames_Begin(SpriteBatch oSB) {
/* 150 */     civsRegionsAlpha = CIVILIZATION_NAMES_ALPHA * (1.0F + 0.25F * (1.0F - Game.mapScale.getCurrentScale()));
/*     */     
/* 152 */     oldTransformMatrix = oSB.getTransformMatrix().cpy();
/*     */     
/* 154 */     ((BitmapFont)Renderer.fontBorder.get(0)).setColor(new Color(1.0F, 1.0F, 1.0F, civsRegionsAlpha));
/*     */   }
/*     */   
/*     */   public static final void drawCivNames_End(SpriteBatch oSB) {
/* 158 */     oSB.setTransformMatrix(oldTransformMatrix);
/*     */   }
/*     */   
/*     */   public static final void updateRenderer_CivNames() {
/* 162 */     if (!Game.menuManager.getInInitGameMenu() && !Game.menuManager.getInInitGame_Menus() && !Game.menuManager.getInMainMenu() && 
/* 163 */       !Game.menuManager.getInLoadGamesList() && 
/* 164 */       !Game.menuManager.getInScenarios_NewGame() && 
/* 165 */       !Game.menuManager.getInGameLegacies() && 
/* 166 */       !Game.menuManager.getInLoadScenario()) {
/*     */ 
/*     */       
/* 169 */       if (Game.settingsManager.SETTINGS_CIV_NAMES == 2) {
/* 170 */         oRenderer_CivRegionNames = new Renderer_CivRegionNames()
/*     */           {
/*     */             public void draw(SpriteBatch oSB) {
/* 173 */               CivilizationRegionsManager.drawCivRegions_Names2(oSB);
/*     */             }
/*     */ 
/*     */             
/*     */             public void update() {
/* 178 */               CivilizationRegionsManager.updateRegionsInView2();
/*     */             }
/*     */           };
/*     */       }
/* 182 */       else if (Game.settingsManager.SETTINGS_CIV_NAMES == 1) {
/* 183 */         oRenderer_CivRegionNames = new Renderer_CivRegionNames()
/*     */           {
/*     */             public void draw(SpriteBatch oSB) {
/* 186 */               CivilizationRegionsManager.drawCivRegions_Names2_Low(oSB);
/*     */             }
/*     */ 
/*     */             
/*     */             public void update() {
/* 191 */               CivilizationRegionsManager.updateRegionsInView2();
/*     */             }
/*     */           };
/*     */       } else {
/*     */         
/* 196 */         oRenderer_CivRegionNames = new Renderer_CivRegionNames()
/*     */           {
/*     */             public void draw(SpriteBatch oSB) {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */             
/*     */             public void update() {}
/*     */           };
/*     */       } 
/*     */     } else {
/* 210 */       oRenderer_CivRegionNames = new Renderer_CivRegionNames() {
/*     */           public void draw(SpriteBatch oSB) {}
/*     */           
/*     */           public void update() {}
/*     */         };
/*     */     } 
/*     */   }
/*     */   
/*     */   public static interface Renderer_CivRegionNames {
/*     */     void draw(SpriteBatch param1SpriteBatch);
/*     */     
/*     */     void update();
/*     */   }
/*     */   
/* 224 */   private static List<Integer> lRegions_Civs = new ArrayList<>();
/* 225 */   private static List<List<Integer>> lRegions_Civs_RegionsID = new ArrayList<>();
/* 226 */   public static int NUM_OF_REGIONS_IN_VIEW = 0;
/*     */   
/*     */   private static final void updateRegionsInView2() {
/* 229 */     lRegions_Civs.clear();
/* 230 */     lRegions_Civs_RegionsID.clear();
/*     */     
/*     */     try {
/* 233 */       int[] tempCivs = new int[Game.getCivsSize()];
/*     */       int i;
/* 235 */       for (i = 0; i < Game.NUM_OF_PROVINCES_IN_VIEW; i++) {
/* 236 */         processProvince(Game.getProvinceInViewID(i), tempCivs);
/*     */       }
/*     */       
/* 239 */       for (i = 0; i < Game.NUM_OF_EXTRA_PROVINCES_IN_VIEW; i++) {
/* 240 */         processProvince(Game.getExtraProvinceInViewID(i), tempCivs);
/*     */       }
/*     */       
/* 243 */       NUM_OF_REGIONS_IN_VIEW = lRegions_Civs.size();
/* 244 */     } catch (Exception ex) {
/* 245 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */   
/*     */   private static void processProvince(int provinceID, int[] tempCivs) {
/* 250 */     if (Game.getProvince(provinceID).getCivID() > 0) {
/* 251 */       int civID = Game.getProvince(provinceID).getCivID();
/* 252 */       int civIndex = tempCivs[civID];
/*     */       
/* 254 */       if (civIndex > 0) {
/* 255 */         if (!((List)lRegions_Civs_RegionsID.get(civIndex - 1)).contains(Integer.valueOf(Game.getProvince(provinceID).getCivRegionID()))) {
/* 256 */           ((List<Integer>)lRegions_Civs_RegionsID.get(civIndex - 1)).add(Integer.valueOf(Game.getProvince(provinceID).getCivRegionID()));
/*     */         }
/*     */       } else {
/* 259 */         lRegions_Civs.add(Integer.valueOf(civID));
/* 260 */         civIndex = lRegions_Civs.size();
/* 261 */         tempCivs[civID] = civIndex;
/*     */         
/* 263 */         lRegions_Civs_RegionsID.add(new ArrayList<>());
/* 264 */         if (Game.getProvince(provinceID).getCivRegionID() >= 0) {
/* 265 */           ((List<Integer>)lRegions_Civs_RegionsID.get(civIndex - 1)).add(Integer.valueOf(Game.getProvince(provinceID).getCivRegionID()));
/*     */         }
/*     */       } 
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
/*     */   public static boolean drawHideAnimation = false;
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
/*     */ 
/*     */   
/* 344 */   public static float CIVILIZATION_NAMES_ALPHA = 0.1F;
/* 345 */   public static long CIVILIZATIONS_NAMES_TIME = 0L;
/* 346 */   public static long CIVILIZATIONS_NAMES_TIME_HIDE = 0L;
/*     */   
/*     */   public static final void drawCivRegions_Names_UpdateTime() {
/* 349 */     if (CIVILIZATIONS_NAMES_TIME == 0L) {
/* 350 */       CIVILIZATIONS_NAMES_TIME = CFG.currentTimeMillis;
/* 351 */       CIVILIZATION_NAMES_ALPHA = 0.0F;
/*     */     
/*     */     }
/* 354 */     else if (CIVILIZATION_NAMES_ALPHA < Game.settingsManager.CIV_NAMES_TEXT_ALPHA) {
/* 355 */       CIVILIZATION_NAMES_ALPHA = Game.settingsManager.CIV_NAMES_TEXT_ALPHA * (float)(CFG.currentTimeMillis - CIVILIZATIONS_NAMES_TIME) / Game.settingsManager.CIVILIZATIONS_NAMES_INTERVAL;
/*     */       
/* 357 */       if (CIVILIZATION_NAMES_ALPHA > Game.settingsManager.CIV_NAMES_TEXT_ALPHA) {
/* 358 */         CIVILIZATION_NAMES_ALPHA = Game.settingsManager.CIV_NAMES_TEXT_ALPHA;
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public static final void drawCivRegions_Names_UpdateTimeHide() {
/* 365 */     if (CIVILIZATIONS_NAMES_TIME_HIDE == 0L) {
/* 366 */       CIVILIZATIONS_NAMES_TIME_HIDE = CFG.currentTimeMillis;
/* 367 */       CIVILIZATION_NAMES_ALPHA = Game.settingsManager.CIV_NAMES_TEXT_ALPHA;
/*     */     } else {
/*     */       
/* 370 */       CIVILIZATION_NAMES_ALPHA = Game.settingsManager.CIV_NAMES_TEXT_ALPHA - Game.settingsManager.CIV_NAMES_TEXT_ALPHA * (float)(CFG.currentTimeMillis - CIVILIZATIONS_NAMES_TIME_HIDE) / Game.settingsManager.CIVILIZATIONS_NAMES_INTERVAL / 2.0F;
/*     */       
/* 372 */       if (CIVILIZATION_NAMES_ALPHA <= 0.0F) {
/* 373 */         CIVILIZATION_NAMES_ALPHA = 0.0F;
/* 374 */         drawHideAnimation = false;
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   protected static final void drawCivRegions_Names2(SpriteBatch oSB) {
/*     */     try {
/* 381 */       for (int i = 0; i < lRegions_Civs_RegionsID.size(); i++) {
/*     */         try {
/* 383 */           for (int j = ((List)lRegions_Civs_RegionsID.get(i)).size() - 1; j >= 0; j--) {
/*     */             try {
/* 385 */               Game.getCiv(((Integer)lRegions_Civs.get(i)).intValue()).getCivRegion(((Integer)((List<Integer>)lRegions_Civs_RegionsID.get(i)).get(j)).intValue()).drawCivRegion(oSB);
/* 386 */             } catch (IndexOutOfBoundsException ex) {
/* 387 */               updateRegionsInView2();
/*     */               break;
/* 389 */             } catch (Exception ex) {
/* 390 */               CFG.exceptionStack(ex);
/*     */             }
/*     */           
/*     */           } 
/* 394 */         } catch (Exception exr) {
/* 395 */           CFG.exceptionStack(exr);
/*     */         } 
/*     */       } 
/* 398 */     } catch (Exception ex) {
/* 399 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */   
/*     */   protected static final void drawCivRegions_Names2_Low(SpriteBatch oSB) {
/*     */     try {
/* 405 */       for (int i = 0; i < NUM_OF_REGIONS_IN_VIEW; i++) {
/*     */         try {
/* 407 */           for (int j = ((List)lRegions_Civs_RegionsID.get(i)).size() - 1; j >= 0; j--) {
/*     */             try {
/* 409 */               Game.getCiv(((Integer)lRegions_Civs.get(i)).intValue()).getCivRegion(((Integer)((List<Integer>)lRegions_Civs_RegionsID.get(i)).get(j)).intValue()).drawCivRegion_Low(oSB);
/* 410 */             } catch (IndexOutOfBoundsException ex) {
/* 411 */               updateRegionsInView2();
/*     */               break;
/* 413 */             } catch (Exception ex) {
/* 414 */               CFG.exceptionStack(ex);
/*     */             }
/*     */           
/*     */           } 
/* 418 */         } catch (Exception exr) {
/* 419 */           CFG.exceptionStack(exr);
/*     */         } 
/*     */       } 
/* 422 */     } catch (Exception ex) {
/* 423 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\map\civilization\CivilizationRegionsManager.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */