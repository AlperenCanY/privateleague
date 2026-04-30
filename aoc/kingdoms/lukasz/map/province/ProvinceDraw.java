/*      */ package aoc.kingdoms.lukasz.map.province;
/*      */ 
/*      */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*      */ import aoc.kingdoms.lukasz.jakowski.FBO.FBOProvincesBG;
/*      */ import aoc.kingdoms.lukasz.jakowski.Game;
/*      */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*      */ import aoc.kingdoms.lukasz.jakowski.Region;
/*      */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*      */ import aoc.kingdoms.lukasz.jakowski.setting.SettingsProvince;
/*      */ import aoc.kingdoms.lukasz.map.BuildingsManager;
/*      */ import aoc.kingdoms.lukasz.map.FormableCivManager;
/*      */ import aoc.kingdoms.lukasz.map.ResourcesManager;
/*      */ import aoc.kingdoms.lukasz.map.WondersManager;
/*      */ import aoc.kingdoms.lukasz.map.army.ArmyInvasion;
/*      */ import aoc.kingdoms.lukasz.map.army.ArmyManager;
/*      */ import aoc.kingdoms.lukasz.map.army.ArmyRecruit;
/*      */ import aoc.kingdoms.lukasz.map.civilization.Civilization;
/*      */ import aoc.kingdoms.lukasz.map.diplomacy.Diplomacy;
/*      */ import aoc.kingdoms.lukasz.map.diplomacy.DiplomacyManager;
/*      */ import aoc.kingdoms.lukasz.map.diplomacy.Vassal;
/*      */ import aoc.kingdoms.lukasz.map.map.Continents;
/*      */ import aoc.kingdoms.lukasz.map.map.GeographicalRegions;
/*      */ import aoc.kingdoms.lukasz.map.map.MapMode;
/*      */ import aoc.kingdoms.lukasz.map.map.MapModeManager;
/*      */ import aoc.kingdoms.lukasz.map.map.MapScale;
/*      */ import aoc.kingdoms.lukasz.map.map.MapScenarios;
/*      */ import aoc.kingdoms.lukasz.map.map.Map_Data;
/*      */ import aoc.kingdoms.lukasz.map.moveUnits.MoveUnits;
/*      */ import aoc.kingdoms.lukasz.map.moveUnits.other.MoveUnits_BiggestCities;
/*      */ import aoc.kingdoms.lukasz.map.moveUnits.other.MoveUnits_BiggestCities_Diplomacy;
/*      */ import aoc.kingdoms.lukasz.map.moveUnits.other.MoveUnits_BiggestCities_Siege;
/*      */ import aoc.kingdoms.lukasz.map.province.animation.ProvinceAnimationDot;
/*      */ import aoc.kingdoms.lukasz.map.technology.TechnologyTree;
/*      */ import aoc.kingdoms.lukasz.map.terrain.Terrain;
/*      */ import aoc.kingdoms.lukasz.menu.Colors;
/*      */ import aoc.kingdoms.lukasz.menu.MenuManager;
/*      */ import aoc.kingdoms.lukasz.menus.Settings.Settings_Menu;
/*      */ import aoc.kingdoms.lukasz.menusEditor.CreateCiv;
/*      */ import aoc.kingdoms.lukasz.menusEditor.GameCivsEdit;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Civ.InGame_Civ;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Diplomacy.InGame_DeclareWar;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Diplomacy.InGame_FormCiv;
/*      */ import aoc.kingdoms.lukasz.menusInGame.InGame;
/*      */ import aoc.kingdoms.lukasz.menusInGame.InGame_ReleaseAVassal;
/*      */ import aoc.kingdoms.lukasz.menusMapEditor.EditorMapOptimizationRegions;
/*      */ import aoc.kingdoms.lukasz.menusMapEditor.EditorMap_FormableCiv;
/*      */ import aoc.kingdoms.lukasz.menusMapEditor.EditorSelectProvinces;
/*      */ import aoc.kingdoms.lukasz.menusScenarioEditor.Diplomacy.ScenarioRelationsList;
/*      */ import aoc.kingdoms.lukasz.menusScenarioEditor.ScenarioCreateAllianceList;
/*      */ import aoc.kingdoms.lukasz.textures.Image;
/*      */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*      */ import aoc.kingdoms.lukasz.textures.Images;
/*      */ import com.badlogic.gdx.Gdx;
/*      */ import com.badlogic.gdx.graphics.Color;
/*      */ import com.badlogic.gdx.graphics.Pixmap;
/*      */ import com.badlogic.gdx.graphics.Texture;
/*      */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*      */ import com.badlogic.gdx.graphics.glutils.FrameBuffer;
/*      */ import java.util.ArrayList;
/*      */ import java.util.List;
/*      */ import java.util.Map;
/*      */ import space.earlygrey.shapedrawer.JoinType;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ public class ProvinceDraw
/*      */ {
/*      */   public static DrawProvinces drawProvinces;
/*      */   public static final float PROVINCE_ALPHA_TERRAIN = 0.55F;
/*   71 */   public static DrawExtraDetails drawExtraDetails = new DrawExtraDetails();
/*      */   
/*      */   public static class DrawExtraDetails {
/*      */     public void draw(SpriteBatch oSB) {}
/*      */   }
/*      */   
/*   77 */   public static Color progressBarBG = new Color(0.09803922F, 0.09803922F, 0.15686275F, 1.0F);
/*   78 */   public static Color progressBar = new Color(0.29411766F, 0.49019608F, 0.64705884F, 1.0F);
/*   79 */   public static Color progressBar2 = new Color(0.3529412F, 0.64705884F, 0.8039216F, 1.0F);
/*      */   
/*      */   public static void updateDrawExtraDetails() {
/*   82 */     if (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_RECRUIT_ARMY) {
/*   83 */       drawExtraDetails = new DrawExtraDetails()
/*      */         {
/*      */           public void draw(SpriteBatch oSB) {
/*      */             try {
/*   87 */               if (Game.mapScale.getCurrentScale() >= Game.DRAW_CIV_NAMES_START_DRAWING_MAP_SCALE) {
/*   88 */                 for (int i = 0; i < Game.getCiv(Game.player.iCivID).getArmyRecruitSize(); i++) {
/*   89 */                   for (int j = 0; j < ((ArrayList)(Game.getCiv(Game.player.iCivID)).lArmyRecruit.get(i)).size(); j++) {
/*   90 */                     if (Game.getProvince(((ArmyRecruit)((ArrayList)(Game.getCiv(Game.player.iCivID)).lArmyRecruit.get(i)).get(j)).provinceID).getDrawProvince()) {
/*      */                       
/*   92 */                       oSB.setShader(Renderer.shaderAlpha);
/*      */                       
/*   94 */                       ((Image)ArmyManager.armyImages.get(((ArmyManager.Data_Army)((ArrayList)ArmyManager.lArmy.get(((ArmyRecruit)((ArrayList)(Game.getCiv(Game.player.iCivID)).lArmyRecruit.get(i)).get(j)).unitID)).get(((ArmyRecruit)((ArrayList)(Game.getCiv(Game.player.iCivID)).lArmyRecruit.get(i)).get(j)).armyID)).ImageID)).getTexture().bind(1);
/*   95 */                       Gdx.gl.glActiveTexture(33984);
/*      */                       
/*   97 */                       ImageManager.getImage(Images.unitsFrameMapMask).draw(oSB, 
/*   98 */                           (int)((Game.getProvince(((ArmyRecruit)((ArrayList)(Game.getCiv(Game.player.iCivID)).lArmyRecruit.get(i)).get(j)).provinceID).getTranslateProvincePosX() + (Game.getProvince(((ArmyRecruit)((ArrayList)(Game.getCiv(Game.player.iCivID)).lArmyRecruit.get(i)).get(j)).provinceID)).iCenterShiftX) * Game.mapScale.getCurrentScale() - (ImageManager.getImage(Images.unitsFrameMap).getWidth() / 2)), 
/*   99 */                           (int)((Game.mapCoords.getPosY() + (Game.getProvince(((ArmyRecruit)((ArrayList)(Game.getCiv(Game.player.iCivID)).lArmyRecruit.get(i)).get(j)).provinceID)).iCenterShiftY) * Game.mapScale.getCurrentScale() - (ProvinceDrawArmy.getArmyHeight() / 2) - (ImageManager.getImage(Images.unitsFrameMap).getHeight() * (j + 1)) - (1 * (j + 1))));
/*      */                       
/*  101 */                       oSB.flush();
/*  102 */                       oSB.setShader(Renderer.shaderDefault);
/*      */                       
/*  104 */                       ImageManager.getImage(Images.unitsFrameMap).draw(oSB, 
/*  105 */                           (int)((Game.getProvince(((ArmyRecruit)((ArrayList)(Game.getCiv(Game.player.iCivID)).lArmyRecruit.get(i)).get(j)).provinceID).getTranslateProvincePosX() + (Game.getProvince(((ArmyRecruit)((ArrayList)(Game.getCiv(Game.player.iCivID)).lArmyRecruit.get(i)).get(j)).provinceID)).iCenterShiftX) * Game.mapScale.getCurrentScale() - (ImageManager.getImage(Images.unitsFrameMap).getWidth() / 2)), 
/*  106 */                           (int)((Game.mapCoords.getPosY() + (Game.getProvince(((ArmyRecruit)((ArrayList)(Game.getCiv(Game.player.iCivID)).lArmyRecruit.get(i)).get(j)).provinceID)).iCenterShiftY) * Game.mapScale.getCurrentScale() - (ProvinceDrawArmy.getArmyHeight() / 2) - (ImageManager.getImage(Images.unitsFrameMap).getHeight() * (j + 1)) - (1 * (j + 1))));
/*      */ 
/*      */ 
/*      */                       
/*  110 */                       int tCenterX = (ImageManager.getImage(Images.progressBarFrame).getWidth() - ImageManager.getImage(Images.progressBarFrameMask).getWidth()) / 2;
/*  111 */                       int tCenterY = (ImageManager.getImage(Images.progressBarFrame).getHeight() - ImageManager.getImage(Images.progressBarFrameMask).getHeight()) / 2;
/*      */                       
/*  113 */                       oSB.setColor(ProvinceDraw.progressBarBG);
/*  114 */                       ImageManager.getImage(Images.progressBarFrameMask).draw(oSB, tCenterX + 
/*  115 */                           (int)((Game.getProvince(((ArmyRecruit)((ArrayList)(Game.getCiv(Game.player.iCivID)).lArmyRecruit.get(i)).get(j)).provinceID).getTranslateProvincePosX() + (Game.getProvince(((ArmyRecruit)((ArrayList)(Game.getCiv(Game.player.iCivID)).lArmyRecruit.get(i)).get(j)).provinceID)).iCenterShiftX) * Game.mapScale.getCurrentScale() - (ImageManager.getImage(Images.unitsFrameMap).getWidth() / 2)), tCenterY + 
/*  116 */                           (int)((Game.mapCoords.getPosY() + (Game.getProvince(((ArmyRecruit)((ArrayList)(Game.getCiv(Game.player.iCivID)).lArmyRecruit.get(i)).get(j)).provinceID)).iCenterShiftY) * Game.mapScale.getCurrentScale() - (ProvinceDrawArmy.getArmyHeight() / 2) - (ImageManager.getImage(Images.unitsFrameMap).getHeight() * (j + 1)) - (1 * (j + 1)) + ImageManager.getImage(Images.unitsFrameMap).getHeight() - ImageManager.getImage(Images.progressBarFrame).getHeight()));
/*      */                       
/*  118 */                       oSB.setColor(ProvinceDraw.progressBar);
/*  119 */                       ImageManager.getImage(Images.progressBarFrameMask).draw(oSB, tCenterX + 
/*  120 */                           (int)((Game.getProvince(((ArmyRecruit)((ArrayList)(Game.getCiv(Game.player.iCivID)).lArmyRecruit.get(i)).get(j)).provinceID).getTranslateProvincePosX() + (Game.getProvince(((ArmyRecruit)((ArrayList)(Game.getCiv(Game.player.iCivID)).lArmyRecruit.get(i)).get(j)).provinceID)).iCenterShiftX) * Game.mapScale.getCurrentScale() - (ImageManager.getImage(Images.unitsFrameMap).getWidth() / 2)), tCenterY + 
/*  121 */                           (int)((Game.mapCoords.getPosY() + (Game.getProvince(((ArmyRecruit)((ArrayList)(Game.getCiv(Game.player.iCivID)).lArmyRecruit.get(i)).get(j)).provinceID)).iCenterShiftY) * Game.mapScale.getCurrentScale() - (ProvinceDrawArmy.getArmyHeight() / 2) - (ImageManager.getImage(Images.unitsFrameMap).getHeight() * (j + 1)) - (1 * (j + 1)) + ImageManager.getImage(Images.unitsFrameMap).getHeight() - ImageManager.getImage(Images.progressBarFrame).getHeight()), 
/*  122 */                           (int)(ImageManager.getImage(Images.progressBarFrameMask).getWidth() * (((ArmyManager.Data_Army)((ArrayList)ArmyManager.lArmy.get(((ArmyRecruit)((ArrayList)(Game.getCiv(Game.player.iCivID)).lArmyRecruit.get(i)).get(j)).unitID)).get(((ArmyRecruit)((ArrayList)(Game.getCiv(Game.player.iCivID)).lArmyRecruit.get(i)).get(j)).armyID)).RecruitmentTime - ((ArmyRecruit)((ArrayList)(Game.getCiv(Game.player.iCivID)).lArmyRecruit.get(i)).get(j)).timeLeft) / ((ArmyManager.Data_Army)((ArrayList)ArmyManager.lArmy.get(((ArmyRecruit)((ArrayList)(Game.getCiv(Game.player.iCivID)).lArmyRecruit.get(i)).get(j)).unitID)).get(((ArmyRecruit)((ArrayList)(Game.getCiv(Game.player.iCivID)).lArmyRecruit.get(i)).get(j)).armyID)).RecruitmentTime), 
/*  123 */                           ImageManager.getImage(Images.progressBarFrameMask).getHeight());
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */                       
/*  132 */                       oSB.setColor(Color.WHITE);
/*      */                       
/*  134 */                       ImageManager.getImage(Images.progressBarFrame).draw(oSB, 
/*  135 */                           (int)((Game.getProvince(((ArmyRecruit)((ArrayList)(Game.getCiv(Game.player.iCivID)).lArmyRecruit.get(i)).get(j)).provinceID).getTranslateProvincePosX() + (Game.getProvince(((ArmyRecruit)((ArrayList)(Game.getCiv(Game.player.iCivID)).lArmyRecruit.get(i)).get(j)).provinceID)).iCenterShiftX) * Game.mapScale.getCurrentScale() - (ImageManager.getImage(Images.unitsFrameMap).getWidth() / 2)), 
/*  136 */                           (int)((Game.mapCoords.getPosY() + (Game.getProvince(((ArmyRecruit)((ArrayList)(Game.getCiv(Game.player.iCivID)).lArmyRecruit.get(i)).get(j)).provinceID)).iCenterShiftY) * Game.mapScale.getCurrentScale() - (ProvinceDrawArmy.getArmyHeight() / 2) - (ImageManager.getImage(Images.unitsFrameMap).getHeight() * (j + 1)) - (1 * (j + 1)) + ImageManager.getImage(Images.unitsFrameMap).getHeight() - ImageManager.getImage(Images.progressBarFrame).getHeight()));
/*      */                     } 
/*      */                   } 
/*      */                 } 
/*      */               }
/*  141 */             } catch (Exception ex) {
/*  142 */               CFG.exceptionStack(ex);
/*      */             } 
/*      */           }
/*      */         };
/*      */     } else {
/*      */       
/*  148 */       drawExtraDetails = new DrawExtraDetails()
/*      */         {
/*      */           public void draw(SpriteBatch oSB) {
/*  151 */             if (Game.mapScale.getCurrentScale() >= Game.DRAW_CIV_NAMES_START_DRAWING_MAP_SCALE) {
/*  152 */               if (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_DEFAULT) {
/*  153 */                 ProvinceDraw.drawWondersConstruction(oSB);
/*      */                 
/*  155 */                 ProvinceDraw.drawBuildingsInConstruction(oSB);
/*      */                 
/*  157 */                 ProvinceDraw.drawRecruitingArmyPlayer(oSB);
/*      */               } else {
/*      */                 
/*  160 */                 ProvinceDraw.drawBuildingsInConstruction(oSB);
/*      */               } 
/*      */             }
/*      */           }
/*      */         };
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void drawProvinces(SpriteBatch oSB) {
/*      */     try {
/*  174 */       Game.updateProvincesInView();
/*  175 */     } catch (Exception ex) {
/*  176 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  182 */     oSB.setShader(Renderer.shaderDefaultProvince);
/*      */     
/*      */     try {
/*  185 */       MapModeManager.updateAlpha();
/*  186 */       drawProvinces.draw(oSB);
/*  187 */     } catch (Exception ex) {
/*  188 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */     
/*  191 */     oSB.setShader(Renderer.shaderDefault);
/*      */ 
/*      */ 
/*      */     
/*  195 */     oSB.setColor(Color.WHITE);
/*      */   }
/*      */   
/*      */   public static final void drawProvinces_Settings(SpriteBatch oSB) {
/*  199 */     long time = System.nanoTime();
/*      */     
/*      */     try {
/*  202 */       Game.updateProvincesInView();
/*  203 */     } catch (Exception ex) {
/*  204 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */     
/*  207 */     if (Settings_Menu.updateTimes) {
/*  208 */       Settings_Menu.provinceInView_Time = System.nanoTime() - time;
/*  209 */       time = System.nanoTime();
/*      */     } 
/*      */     
/*  212 */     oSB.setShader(Renderer.shaderDefaultProvince);
/*      */     
/*      */     try {
/*  215 */       MapModeManager.updateAlpha();
/*  216 */       drawProvinces.draw(oSB);
/*  217 */     } catch (Exception ex) {
/*  218 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */     
/*  221 */     oSB.setShader(Renderer.shaderDefault);
/*      */     
/*  223 */     if (Settings_Menu.updateTimes) {
/*  224 */       Settings_Menu.drawProvinces_Time = System.nanoTime() - time;
/*      */     }
/*  226 */     oSB.setColor(Color.WHITE);
/*      */   }
/*      */   
/*      */   public static final void updateDrawProvinces() {
/*  230 */     if (Game.menuManager.getInInitGameMenu() || Game.menuManager.getInInitGame_Menus() || Game.menuManager.getInLoadScenario()) {
/*  231 */       drawProvinces = new DrawProvinces()
/*      */         {
/*      */ 
/*      */ 
/*      */           
/*      */           public void draw(SpriteBatch oSB) {}
/*      */         };
/*  238 */     } else if (Game.menuManager.getInGame()) {
/*  239 */       drawProvinces = ((MapMode)Game.mapModes.lMapModes.get(Game.mapModes.iActiveMapModeID)).drawProvinces;
/*      */     }
/*  241 */     else if (Game.menuManager.getInMapEditorProvinceConnections()) {
/*  242 */       drawProvinces = new DrawProvinces()
/*      */         {
/*      */           public void draw(SpriteBatch oSB) {
/*  245 */             ProvinceDraw.drawProvincesInMapEditor_Connections(oSB);
/*      */           }
/*      */         };
/*      */     }
/*  249 */     else if (Game.menuManager.getInEditorGameCivsEdit()) {
/*  250 */       drawProvinces = new DrawProvinces()
/*      */         {
/*      */           public void draw(SpriteBatch oSB) {
/*  253 */             float fAlpha = ProvinceDraw.getProvinceAlpha();
/*      */             int i;
/*  255 */             for (i = 0; i < Game.NUM_OF_PROVINCES_IN_VIEW; i++) {
/*  256 */               oSB.setColor(new Color(GameCivsEdit.nCiv.iR / 255.0F, GameCivsEdit.nCiv.iG / 255.0F, GameCivsEdit.nCiv.iB / 255.0F, fAlpha));
/*  257 */               Game.getProvince(Game.getProvinceInViewID(i)).drawLandProvince(oSB);
/*      */             } 
/*      */             
/*  260 */             for (i = 0; i < Game.NUM_OF_EXTRA_PROVINCES_IN_VIEW; i++) {
/*  261 */               oSB.setColor(new Color(GameCivsEdit.nCiv.iR / 255.0F, GameCivsEdit.nCiv.iG / 255.0F, GameCivsEdit.nCiv.iB / 255.0F, fAlpha));
/*  262 */               Game.getProvince(Game.getExtraProvinceInViewID(i)).drawLandProvinceExtra(oSB);
/*      */             }
/*      */           
/*      */           }
/*      */         };
/*  267 */     } else if (Game.menuManager.getInEditorCreateCiv()) {
/*  268 */       drawProvinces = new DrawProvinces()
/*      */         {
/*      */           public void draw(SpriteBatch oSB) {
/*  271 */             float fAlpha = ProvinceDraw.getProvinceAlpha();
/*      */             int i;
/*  273 */             for (i = 0; i < Game.NUM_OF_PROVINCES_IN_VIEW; i++) {
/*  274 */               oSB.setColor(new Color(CreateCiv.nCiv.iR / 255.0F, CreateCiv.nCiv.iG / 255.0F, CreateCiv.nCiv.iB / 255.0F, fAlpha));
/*  275 */               Game.getProvince(Game.getProvinceInViewID(i)).drawLandProvince(oSB);
/*      */             } 
/*      */             
/*  278 */             for (i = 0; i < Game.NUM_OF_EXTRA_PROVINCES_IN_VIEW; i++) {
/*  279 */               oSB.setColor(new Color(CreateCiv.nCiv.iR / 255.0F, CreateCiv.nCiv.iG / 255.0F, CreateCiv.nCiv.iB / 255.0F, fAlpha));
/*  280 */               Game.getProvince(Game.getExtraProvinceInViewID(i)).drawLandProvinceExtra(oSB);
/*      */             }
/*      */           
/*      */           }
/*      */         };
/*  285 */     } else if (Game.menuManager.getInMapEditorGrowthRate()) {
/*  286 */       drawProvinces = new DrawProvinces()
/*      */         {
/*      */           public void draw(SpriteBatch oSB) {
/*  289 */             if (MenuManager.mapEditorDrawProvinces) {
/*  290 */               int i; for (i = 0; i < Game.NUM_OF_PROVINCES_IN_VIEW; i++) {
/*  291 */                 oSB.setColor(CFG.getGrowthRateColor((int)Game.getProvince(Game.getProvinceInViewID(i)).getGrowthRate(), 0.75F));
/*  292 */                 Game.getProvince(Game.getProvinceInViewID(i)).drawLandProvince(oSB);
/*      */               } 
/*      */               
/*  295 */               for (i = 0; i < Game.NUM_OF_EXTRA_PROVINCES_IN_VIEW; i++) {
/*  296 */                 oSB.setColor(CFG.getGrowthRateColor((int)Game.getProvince(Game.getExtraProvinceInViewID(i)).getGrowthRate(), 0.75F));
/*  297 */                 Game.getProvince(Game.getExtraProvinceInViewID(i)).drawLandProvinceExtra(oSB);
/*      */               }
/*      */             
/*      */             } 
/*      */           }
/*      */         };
/*  303 */     } else if (Game.menuManager.getInScenarioEditor_CreateAllianceEdit()) {
/*  304 */       drawProvinces = new DrawProvinces() {
/*      */           public void draw(SpriteBatch oSB) {
/*      */             int i;
/*  307 */             for (i = 0; i < Game.NUM_OF_PROVINCES_IN_VIEW; i++) {
/*  308 */               if (Game.getProvince(Game.getProvinceInViewID(i)).getCivID() > 0) {
/*  309 */                 if (ScenarioCreateAllianceList.editAlliance.isInAlliance(Game.getProvince(Game.getProvinceInViewID(i)).getCivID())) {
/*  310 */                   Game.getProvince(Game.getProvinceInViewID(i)).setProvinceColor(oSB, Game.settingsManager.PROVINCE_ALPHA * 1.75F);
/*      */                 } else {
/*      */                   
/*  313 */                   Game.getProvince(Game.getProvinceInViewID(i)).setProvinceColor(oSB, Game.settingsManager.PROVINCE_ALPHA / 3.0F);
/*      */                 } 
/*      */                 
/*  316 */                 Game.getProvince(Game.getProvinceInViewID(i)).drawLandProvince(oSB);
/*      */               } 
/*      */             } 
/*      */             
/*  320 */             for (i = 0; i < Game.NUM_OF_EXTRA_PROVINCES_IN_VIEW; i++) {
/*  321 */               if (Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID() > 0) {
/*  322 */                 if (ScenarioCreateAllianceList.editAlliance.isInAlliance(Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID())) {
/*  323 */                   Game.getProvince(Game.getExtraProvinceInViewID(i)).setProvinceColor(oSB, Game.settingsManager.PROVINCE_ALPHA * 1.75F);
/*      */                 } else {
/*      */                   
/*  326 */                   Game.getProvince(Game.getExtraProvinceInViewID(i)).setProvinceColor(oSB, Game.settingsManager.PROVINCE_ALPHA / 3.0F);
/*      */                 } 
/*      */                 
/*  329 */                 Game.getProvince(Game.getExtraProvinceInViewID(i)).drawLandProvinceExtra(oSB);
/*      */               }
/*      */             
/*      */             } 
/*      */           }
/*      */         };
/*  335 */     } else if (Game.menuManager.getInPrintMap()) {
/*  336 */       drawProvinces = new DrawProvinces()
/*      */         {
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */           
/*      */           public void draw(SpriteBatch oSB)
/*      */           {
/*  349 */             ProvinceDraw.updateDrawProvinces_Standard();
/*      */           }
/*      */         };
/*      */     }
/*  353 */     else if (Game.menuManager.getInMapEditorEconomy()) {
/*  354 */       drawProvinces = new DrawProvinces()
/*      */         {
/*      */           public void draw(SpriteBatch oSB) {
/*  357 */             if (MenuManager.mapEditorDrawProvinces) {
/*  358 */               int i; for (i = 0; i < Game.NUM_OF_PROVINCES_IN_VIEW; i++) {
/*  359 */                 oSB.setColor(CFG.getGrowthRateColor((int)(Game.getProvince(Game.getProvinceInViewID(i))).BaseDevelopment, 0.75F));
/*  360 */                 Game.getProvince(Game.getProvinceInViewID(i)).drawLandProvince(oSB);
/*      */               } 
/*      */               
/*  363 */               for (i = 0; i < Game.NUM_OF_EXTRA_PROVINCES_IN_VIEW; i++) {
/*  364 */                 oSB.setColor(CFG.getGrowthRateColor((int)(Game.getProvince(Game.getExtraProvinceInViewID(i))).BaseDevelopment, 0.75F));
/*  365 */                 Game.getProvince(Game.getExtraProvinceInViewID(i)).drawLandProvinceExtra(oSB);
/*      */               }
/*      */             
/*      */             } 
/*      */           }
/*      */         };
/*  371 */     } else if (Game.menuManager.getInMapEditorLines() || Game.menuManager.getInMapEditorWaves()) {
/*  372 */       drawProvinces = new DrawProvinces()
/*      */         {
/*      */           public void draw(SpriteBatch oSB) {
/*  375 */             ProvinceDraw.updateDrawProvinces_Standard();
/*      */           }
/*      */         };
/*      */     }
/*  379 */     else if (Game.menuManager.getInScenarioEditorAlliances()) {
/*  380 */       drawProvinces = new DrawProvinces() {
/*      */           public void draw(SpriteBatch oSB) {
/*      */             int i;
/*  383 */             for (i = 0; i < Game.NUM_OF_PROVINCES_IN_VIEW; i++) {
/*  384 */               if (Game.getProvince(Game.getProvinceInViewID(i)).getCivID() != 0) {
/*  385 */                 if ((Game.getCiv(Game.getProvince(Game.getProvinceInViewID(i)).getCivID())).diplomacy.alliance.size() > 0) {
/*      */                   
/*  387 */                   Game.getProvince(Game.getProvinceInViewID(i)).setProvinceColor(oSB, 1.0F);
/*      */                 } else {
/*      */                   
/*  390 */                   Game.getProvince(Game.getProvinceInViewID(i)).setProvinceColor(oSB, Game.settingsManager.PROVINCE_ALPHA);
/*      */                 } 
/*      */                 
/*  393 */                 Game.getProvince(Game.getProvinceInViewID(i)).drawLandProvince(oSB);
/*      */               } 
/*      */             } 
/*      */             
/*  397 */             for (i = 0; i < Game.NUM_OF_EXTRA_PROVINCES_IN_VIEW; i++) {
/*  398 */               if (Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID() != 0) {
/*  399 */                 if ((Game.getCiv(Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID())).diplomacy.alliance.size() > 0) {
/*      */                   
/*  401 */                   Game.getProvince(Game.getExtraProvinceInViewID(i)).setProvinceColor(oSB, 1.0F);
/*      */                 } else {
/*      */                   
/*  404 */                   Game.getProvince(Game.getExtraProvinceInViewID(i)).setProvinceColor(oSB, Game.settingsManager.PROVINCE_ALPHA);
/*      */                 } 
/*      */                 
/*  407 */                 Game.getProvince(Game.getExtraProvinceInViewID(i)).drawLandProvinceExtra(oSB);
/*      */               }
/*      */             
/*      */             } 
/*      */           }
/*      */         };
/*  413 */     } else if (Game.menuManager.getInScenarioEditorVassals()) {
/*  414 */       drawProvinces = new DrawProvinces() {
/*      */           public void draw(SpriteBatch oSB) {
/*      */             int i;
/*  417 */             for (i = 0; i < Game.NUM_OF_PROVINCES_IN_VIEW; i++) {
/*  418 */               if (Game.getProvince(Game.getProvinceInViewID(i)).getCivID() != 0) {
/*  419 */                 if ((Game.getCiv(Game.getProvince(Game.getProvinceInViewID(i)).getCivID())).diplomacy.lVassals.size() > 0) {
/*      */                   
/*  421 */                   Game.getProvince(Game.getProvinceInViewID(i)).setProvinceColor(oSB, 1.0F);
/*      */                 } else {
/*      */                   
/*  424 */                   Game.getProvince(Game.getProvinceInViewID(i)).setProvinceColor(oSB, Game.settingsManager.PROVINCE_ALPHA);
/*      */                 } 
/*      */                 
/*  427 */                 Game.getProvince(Game.getProvinceInViewID(i)).drawLandProvince(oSB);
/*      */               } 
/*      */             } 
/*      */             
/*  431 */             for (i = 0; i < Game.NUM_OF_EXTRA_PROVINCES_IN_VIEW; i++) {
/*  432 */               if (Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID() != 0) {
/*  433 */                 if ((Game.getCiv(Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID())).diplomacy.lVassals.size() > 0) {
/*      */                   
/*  435 */                   Game.getProvince(Game.getExtraProvinceInViewID(i)).setProvinceColor(oSB, 1.0F);
/*      */                 } else {
/*      */                   
/*  438 */                   Game.getProvince(Game.getExtraProvinceInViewID(i)).setProvinceColor(oSB, Game.settingsManager.PROVINCE_ALPHA);
/*      */                 } 
/*      */                 
/*  441 */                 Game.getProvince(Game.getExtraProvinceInViewID(i)).drawLandProvinceExtra(oSB);
/*      */               }
/*      */             
/*      */             } 
/*      */           }
/*      */         };
/*  447 */     } else if (Game.menuManager.getInScenarioEditorTruces()) {
/*  448 */       drawProvinces = new DrawProvinces() {
/*      */           public void draw(SpriteBatch oSB) {
/*      */             int i;
/*  451 */             for (i = 0; i < Game.NUM_OF_PROVINCES_IN_VIEW; i++) {
/*  452 */               if (Game.getProvince(Game.getProvinceInViewID(i)).getCivID() != 0) {
/*  453 */                 if ((Game.getCiv(Game.getProvince(Game.getProvinceInViewID(i)).getCivID())).diplomacy.truce.size() > 0) {
/*      */                   
/*  455 */                   Game.getProvince(Game.getProvinceInViewID(i)).setProvinceColor(oSB, 1.0F);
/*      */                 } else {
/*      */                   
/*  458 */                   Game.getProvince(Game.getProvinceInViewID(i)).setProvinceColor(oSB, Game.settingsManager.PROVINCE_ALPHA);
/*      */                 } 
/*      */                 
/*  461 */                 Game.getProvince(Game.getProvinceInViewID(i)).drawLandProvince(oSB);
/*      */               } 
/*      */             } 
/*      */             
/*  465 */             for (i = 0; i < Game.NUM_OF_EXTRA_PROVINCES_IN_VIEW; i++) {
/*  466 */               if (Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID() != 0) {
/*  467 */                 if ((Game.getCiv(Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID())).diplomacy.truce.size() > 0) {
/*      */                   
/*  469 */                   Game.getProvince(Game.getExtraProvinceInViewID(i)).setProvinceColor(oSB, 1.0F);
/*      */                 } else {
/*      */                   
/*  472 */                   Game.getProvince(Game.getExtraProvinceInViewID(i)).setProvinceColor(oSB, Game.settingsManager.PROVINCE_ALPHA);
/*      */                 } 
/*      */                 
/*  475 */                 Game.getProvince(Game.getExtraProvinceInViewID(i)).drawLandProvinceExtra(oSB);
/*      */               }
/*      */             
/*      */             } 
/*      */           }
/*      */         };
/*  481 */     } else if (Game.menuManager.getInScenarioEditorGuarantee()) {
/*  482 */       drawProvinces = new DrawProvinces() {
/*      */           public void draw(SpriteBatch oSB) {
/*      */             int i;
/*  485 */             for (i = 0; i < Game.NUM_OF_PROVINCES_IN_VIEW; i++) {
/*  486 */               if (Game.getProvince(Game.getProvinceInViewID(i)).getCivID() != 0) {
/*  487 */                 if ((Game.getCiv(Game.getProvince(Game.getProvinceInViewID(i)).getCivID())).diplomacy.guarantee.size() > 0) {
/*  488 */                   Game.getProvince(Game.getProvinceInViewID(i)).setProvinceColor(oSB, 1.0F);
/*      */                 } else {
/*      */                   
/*  491 */                   Game.getProvince(Game.getProvinceInViewID(i)).setProvinceColor(oSB, Game.settingsManager.PROVINCE_ALPHA);
/*      */                 } 
/*      */                 
/*  494 */                 Game.getProvince(Game.getProvinceInViewID(i)).drawLandProvince(oSB);
/*      */               } 
/*      */             } 
/*      */             
/*  498 */             for (i = 0; i < Game.NUM_OF_EXTRA_PROVINCES_IN_VIEW; i++) {
/*  499 */               if (Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID() != 0) {
/*  500 */                 if ((Game.getCiv(Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID())).diplomacy.guarantee.size() > 0) {
/*  501 */                   Game.getProvince(Game.getExtraProvinceInViewID(i)).setProvinceColor(oSB, 1.0F);
/*      */                 } else {
/*      */                   
/*  504 */                   Game.getProvince(Game.getExtraProvinceInViewID(i)).setProvinceColor(oSB, Game.settingsManager.PROVINCE_ALPHA);
/*      */                 } 
/*      */                 
/*  507 */                 Game.getProvince(Game.getExtraProvinceInViewID(i)).drawLandProvinceExtra(oSB);
/*      */               }
/*      */             
/*      */             } 
/*      */           }
/*      */         };
/*  513 */     } else if (Game.menuManager.getInScenarioEditorMilitaryAccess()) {
/*  514 */       drawProvinces = new DrawProvinces() {
/*      */           public void draw(SpriteBatch oSB) {
/*      */             int i;
/*  517 */             for (i = 0; i < Game.NUM_OF_PROVINCES_IN_VIEW; i++) {
/*  518 */               if (Game.getProvince(Game.getProvinceInViewID(i)).getCivID() != 0) {
/*  519 */                 if ((Game.getCiv(Game.getProvince(Game.getProvinceInViewID(i)).getCivID())).diplomacy.militaryAccess.size() > 0) {
/*  520 */                   Game.getProvince(Game.getProvinceInViewID(i)).setProvinceColor(oSB, 1.0F);
/*      */                 } else {
/*      */                   
/*  523 */                   Game.getProvince(Game.getProvinceInViewID(i)).setProvinceColor(oSB, Game.settingsManager.PROVINCE_ALPHA);
/*      */                 } 
/*      */                 
/*  526 */                 Game.getProvince(Game.getProvinceInViewID(i)).drawLandProvince(oSB);
/*      */               } 
/*      */             } 
/*      */             
/*  530 */             for (i = 0; i < Game.NUM_OF_EXTRA_PROVINCES_IN_VIEW; i++) {
/*  531 */               if (Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID() != 0) {
/*  532 */                 if ((Game.getCiv(Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID())).diplomacy.militaryAccess.size() > 0) {
/*  533 */                   Game.getProvince(Game.getExtraProvinceInViewID(i)).setProvinceColor(oSB, 1.0F);
/*      */                 } else {
/*      */                   
/*  536 */                   Game.getProvince(Game.getExtraProvinceInViewID(i)).setProvinceColor(oSB, Game.settingsManager.PROVINCE_ALPHA);
/*      */                 } 
/*      */                 
/*  539 */                 Game.getProvince(Game.getExtraProvinceInViewID(i)).drawLandProvinceExtra(oSB);
/*      */               }
/*      */             
/*      */             } 
/*      */           }
/*      */         };
/*  545 */     } else if (Game.menuManager.getInScenarioEditorNonAggression()) {
/*  546 */       drawProvinces = new DrawProvinces() {
/*      */           public void draw(SpriteBatch oSB) {
/*      */             int i;
/*  549 */             for (i = 0; i < Game.NUM_OF_PROVINCES_IN_VIEW; i++) {
/*  550 */               if (Game.getProvince(Game.getProvinceInViewID(i)).getCivID() != 0) {
/*  551 */                 if ((Game.getCiv(Game.getProvince(Game.getProvinceInViewID(i)).getCivID())).diplomacy.nonAggressionPact.size() > 0) {
/*  552 */                   Game.getProvince(Game.getProvinceInViewID(i)).setProvinceColor(oSB, 1.0F);
/*      */                 } else {
/*      */                   
/*  555 */                   Game.getProvince(Game.getProvinceInViewID(i)).setProvinceColor(oSB, Game.settingsManager.PROVINCE_ALPHA);
/*      */                 } 
/*      */                 
/*  558 */                 Game.getProvince(Game.getProvinceInViewID(i)).drawLandProvince(oSB);
/*      */               } 
/*      */             } 
/*      */             
/*  562 */             for (i = 0; i < Game.NUM_OF_EXTRA_PROVINCES_IN_VIEW; i++) {
/*  563 */               if (Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID() != 0) {
/*  564 */                 if ((Game.getCiv(Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID())).diplomacy.nonAggressionPact.size() > 0) {
/*  565 */                   Game.getProvince(Game.getExtraProvinceInViewID(i)).setProvinceColor(oSB, 1.0F);
/*      */                 } else {
/*      */                   
/*  568 */                   Game.getProvince(Game.getExtraProvinceInViewID(i)).setProvinceColor(oSB, Game.settingsManager.PROVINCE_ALPHA);
/*      */                 } 
/*      */                 
/*  571 */                 Game.getProvince(Game.getExtraProvinceInViewID(i)).drawLandProvinceExtra(oSB);
/*      */               }
/*      */             
/*      */             } 
/*      */           }
/*      */         };
/*  577 */     } else if (Game.menuManager.getInScenarioEditorDefensive()) {
/*  578 */       drawProvinces = new DrawProvinces() {
/*      */           public void draw(SpriteBatch oSB) {
/*      */             int i;
/*  581 */             for (i = 0; i < Game.NUM_OF_PROVINCES_IN_VIEW; i++) {
/*  582 */               if (Game.getProvince(Game.getProvinceInViewID(i)).getCivID() != 0) {
/*  583 */                 if ((Game.getCiv(Game.getProvince(Game.getProvinceInViewID(i)).getCivID())).diplomacy.defensivePact.size() > 0) {
/*  584 */                   Game.getProvince(Game.getProvinceInViewID(i)).setProvinceColor(oSB, 1.0F);
/*      */                 } else {
/*      */                   
/*  587 */                   Game.getProvince(Game.getProvinceInViewID(i)).setProvinceColor(oSB, Game.settingsManager.PROVINCE_ALPHA);
/*      */                 } 
/*      */                 
/*  590 */                 Game.getProvince(Game.getProvinceInViewID(i)).drawLandProvince(oSB);
/*      */               } 
/*      */             } 
/*      */             
/*  594 */             for (i = 0; i < Game.NUM_OF_EXTRA_PROVINCES_IN_VIEW; i++) {
/*  595 */               if (Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID() != 0) {
/*  596 */                 if ((Game.getCiv(Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID())).diplomacy.defensivePact.size() > 0) {
/*  597 */                   Game.getProvince(Game.getExtraProvinceInViewID(i)).setProvinceColor(oSB, 1.0F);
/*      */                 } else {
/*      */                   
/*  600 */                   Game.getProvince(Game.getExtraProvinceInViewID(i)).setProvinceColor(oSB, Game.settingsManager.PROVINCE_ALPHA);
/*      */                 } 
/*      */                 
/*  603 */                 Game.getProvince(Game.getExtraProvinceInViewID(i)).drawLandProvinceExtra(oSB);
/*      */               }
/*      */             
/*      */             } 
/*      */           }
/*      */         };
/*  609 */     } else if (Game.menuManager.getInScenarioEditorRelations()) {
/*  610 */       drawProvinces = new DrawProvinces()
/*      */         {
/*      */           public void draw(SpriteBatch oSB) {
/*  613 */             if (ScenarioRelationsList.activeCivID == 0) {
/*  614 */               int i; for (i = 0; i < Game.NUM_OF_PROVINCES_IN_VIEW; i++) {
/*  615 */                 if (Game.getProvince(Game.getProvinceInViewID(i)).getCivID() != 0) {
/*  616 */                   Game.getProvince(Game.getProvinceInViewID(i)).setProvinceColor(oSB, Game.settingsManager.PROVINCE_ALPHA);
/*  617 */                   Game.getProvince(Game.getProvinceInViewID(i)).drawLandProvince(oSB);
/*      */                 } 
/*      */               } 
/*      */               
/*  621 */               for (i = 0; i < Game.NUM_OF_EXTRA_PROVINCES_IN_VIEW; i++) {
/*  622 */                 if (Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID() != 0) {
/*  623 */                   Game.getProvince(Game.getExtraProvinceInViewID(i)).setProvinceColor(oSB, Game.settingsManager.PROVINCE_ALPHA);
/*  624 */                   Game.getProvince(Game.getExtraProvinceInViewID(i)).drawLandProvinceExtra(oSB);
/*      */                 } 
/*      */               } 
/*      */             } else {
/*      */               int i;
/*  629 */               for (i = 0; i < Game.NUM_OF_PROVINCES_IN_VIEW; i++) {
/*  630 */                 if (Game.getProvince(Game.getProvinceInViewID(i)).getCivID() != 0) {
/*      */                   
/*  632 */                   if (Game.getProvince(Game.getProvinceInViewID(i)).getCivID() == ScenarioRelationsList.activeCivID) {
/*  633 */                     oSB.setColor(new Color(Colors.HOVER_GOLD.r, Colors.HOVER_GOLD.g, Colors.HOVER_GOLD.b, Game.settingsManager.PROVINCE_ALPHA));
/*      */                   } else {
/*      */                     
/*  636 */                     int tempRelation = (int)(Game.getCiv(ScenarioRelationsList.activeCivID)).diplomacy.getRelation(Game.getProvince(Game.getProvinceInViewID(i)).getCivID());
/*      */                     
/*  638 */                     if (tempRelation == 0) {
/*  639 */                       oSB.setColor(new Color(ProvinceDraw.PROVINCE_DIPLOMACY_NEUTRAL_GREEN.r, ProvinceDraw.PROVINCE_DIPLOMACY_NEUTRAL_GREEN.g, ProvinceDraw.PROVINCE_DIPLOMACY_NEUTRAL_GREEN.b, Game.settingsManager.PROVINCE_ALPHA));
/*      */                     }
/*  641 */                     else if (tempRelation > 0) {
/*  642 */                       oSB.setColor(CFG.getColorStep(ProvinceDraw.PROVINCE_DIPLOMACY_GREEN, ProvinceDraw.PROVINCE_DIPLOMACY_GREEN2, tempRelation, (int)GameValues.diplomacy.DIPLOMACY_RELATIONS_MAX, Game.settingsManager.PROVINCE_ALPHA));
/*      */                     } else {
/*      */                       
/*  645 */                       oSB.setColor(CFG.getColorStep(ProvinceDraw.PROVINCE_DIPLOMACY_RED, ProvinceDraw.PROVINCE_DIPLOMACY_RED2, -tempRelation, (int)-GameValues.diplomacy.DIPLOMACY_RELATIONS_MIN, Game.settingsManager.PROVINCE_ALPHA));
/*      */                     } 
/*      */                   } 
/*      */                   
/*  649 */                   Game.getProvince(Game.getProvinceInViewID(i)).drawLandProvince(oSB);
/*      */                 } 
/*      */               } 
/*      */               
/*  653 */               for (i = 0; i < Game.NUM_OF_EXTRA_PROVINCES_IN_VIEW; i++) {
/*  654 */                 if (Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID() == 0) {
/*  655 */                   if (Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID() != ScenarioRelationsList.activeCivID) {
/*  656 */                     oSB.setColor(new Color(Colors.HOVER_GOLD.r, Colors.HOVER_GOLD.g, Colors.HOVER_GOLD.b, Game.settingsManager.PROVINCE_ALPHA));
/*      */                   } else {
/*      */                     
/*  659 */                     int tempRelation = (int)(Game.getCiv(ScenarioRelationsList.activeCivID)).diplomacy.getRelation(Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID());
/*      */                     
/*  661 */                     if (tempRelation == 0) {
/*  662 */                       oSB.setColor(new Color(ProvinceDraw.PROVINCE_DIPLOMACY_NEUTRAL_GREEN.r, ProvinceDraw.PROVINCE_DIPLOMACY_NEUTRAL_GREEN.g, ProvinceDraw.PROVINCE_DIPLOMACY_NEUTRAL_GREEN.b, Game.settingsManager.PROVINCE_ALPHA));
/*      */                     }
/*  664 */                     else if (tempRelation > 0) {
/*  665 */                       oSB.setColor(CFG.getColorStep(ProvinceDraw.PROVINCE_DIPLOMACY_GREEN, ProvinceDraw.PROVINCE_DIPLOMACY_GREEN2, tempRelation, (int)GameValues.diplomacy.DIPLOMACY_RELATIONS_MAX, Game.settingsManager.PROVINCE_ALPHA));
/*      */                     } else {
/*      */                       
/*  668 */                       oSB.setColor(CFG.getColorStep(ProvinceDraw.PROVINCE_DIPLOMACY_RED, ProvinceDraw.PROVINCE_DIPLOMACY_RED2, -tempRelation, (int)-GameValues.diplomacy.DIPLOMACY_RELATIONS_MIN, Game.settingsManager.PROVINCE_ALPHA));
/*      */                     } 
/*      */                   } 
/*      */                   
/*  672 */                   Game.getProvince(Game.getExtraProvinceInViewID(i)).drawLandProvince(oSB);
/*      */                 }
/*      */               
/*      */               } 
/*      */             } 
/*      */           }
/*      */         };
/*  679 */     } else if (Game.menuManager.getInMapEditorTerrain()) {
/*  680 */       drawProvinces = new DrawProvinces()
/*      */         {
/*      */           public void draw(SpriteBatch oSB) {
/*  683 */             if (MenuManager.mapEditorDrawProvinces) {
/*  684 */               int i; for (i = 0; i < Game.NUM_OF_PROVINCES_IN_VIEW; i++) {
/*  685 */                 oSB.setColor(new Color(((Terrain)Game.terrainManager.terrains.get(Game.getProvince(Game.getProvinceInViewID(i)).getTerrainID())).Color[0], ((Terrain)Game.terrainManager.terrains.get(Game.getProvince(Game.getProvinceInViewID(i)).getTerrainID())).Color[1], ((Terrain)Game.terrainManager.terrains.get(Game.getProvince(Game.getProvinceInViewID(i)).getTerrainID())).Color[2], 0.55F));
/*  686 */                 Game.getProvince(Game.getProvinceInViewID(i)).drawLandProvince(oSB);
/*      */               } 
/*      */               
/*  689 */               for (i = 0; i < Game.NUM_OF_EXTRA_PROVINCES_IN_VIEW; i++) {
/*  690 */                 oSB.setColor(new Color(((Terrain)Game.terrainManager.terrains.get(Game.getProvince(Game.getExtraProvinceInViewID(i)).getTerrainID())).Color[0], ((Terrain)Game.terrainManager.terrains.get(Game.getProvince(Game.getExtraProvinceInViewID(i)).getTerrainID())).Color[1], ((Terrain)Game.terrainManager.terrains.get(Game.getProvince(Game.getExtraProvinceInViewID(i)).getTerrainID())).Color[2], 0.55F));
/*  691 */                 Game.getProvince(Game.getExtraProvinceInViewID(i)).drawLandProvinceExtra(oSB);
/*      */               }
/*      */             
/*      */             } 
/*      */           }
/*      */         };
/*  697 */     } else if (Game.menuManager.getInScenarioEditorTechnologiesCivs()) {
/*  698 */       drawProvinces = new DrawProvinces() {
/*      */           public void draw(SpriteBatch oSB) {
/*      */             int i;
/*  701 */             for (i = 0; i < Game.NUM_OF_PROVINCES_IN_VIEW; i++) {
/*  702 */               if (Game.getProvince(Game.getProvinceInViewID(i)).getCivID() > 0) {
/*  703 */                 if ((Game.getCiv(Game.getProvince(Game.getProvinceInViewID(i)).getCivID())).scenarioEditorData.TechnologyID == MapScenarios.DEFAULT_VALUE) {
/*  704 */                   oSB.setColor(Colors.getWhiteBlackColor((int)(Math.max(Math.max(0, MapScenarios.scenarioEditorDetails.CivDefault_Technology), (Game.getCiv(Game.getProvince(Game.getProvinceInViewID(i)).getCivID())).scenarioEditorData.TechnologyID) / TechnologyTree.iTechnologySize * 100.0F), Game.settingsManager.PROVINCE_ALPHA));
/*      */                 } else {
/*  706 */                   oSB.setColor(Colors.getWhiteBlackColor((int)(Math.max(0, (Game.getCiv(Game.getProvince(Game.getProvinceInViewID(i)).getCivID())).scenarioEditorData.TechnologyID) / TechnologyTree.iTechnologySize * 100.0F), Game.settingsManager.PROVINCE_ALPHA));
/*      */                 } 
/*      */                 
/*  709 */                 Game.getProvince(Game.getProvinceInViewID(i)).drawLandProvince(oSB);
/*      */               } 
/*      */             } 
/*      */             
/*  713 */             for (i = 0; i < Game.NUM_OF_EXTRA_PROVINCES_IN_VIEW; i++) {
/*  714 */               if (Game.getProvince(Game.getProvinceInViewID(i)).getCivID() > 0) {
/*  715 */                 if ((Game.getCiv(Game.getProvince(Game.getProvinceInViewID(i)).getCivID())).scenarioEditorData.TechnologyID == MapScenarios.DEFAULT_VALUE) {
/*  716 */                   oSB.setColor(Colors.getWhiteBlackColor((int)(Math.max(Math.max(0, MapScenarios.scenarioEditorDetails.CivDefault_Technology), (Game.getCiv(Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID())).scenarioEditorData.TechnologyID) / TechnologyTree.iTechnologySize * 100.0F), Game.settingsManager.PROVINCE_ALPHA));
/*      */                 } else {
/*  718 */                   oSB.setColor(Colors.getWhiteBlackColor((int)(Math.max(0, (Game.getCiv(Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID())).scenarioEditorData.TechnologyID) / TechnologyTree.iTechnologySize * 100.0F), Game.settingsManager.PROVINCE_ALPHA));
/*      */                 } 
/*  720 */                 Game.getProvince(Game.getExtraProvinceInViewID(i)).drawLandProvinceExtra(oSB);
/*      */               }
/*      */             
/*      */             } 
/*      */           }
/*      */         };
/*  726 */     } else if (Game.menuManager.getInEditorFormableCiv()) {
/*  727 */       drawProvinces = new DrawProvinces()
/*      */         {
/*      */           public void draw(SpriteBatch oSB) {
/*  730 */             if (EditorMap_FormableCiv.drawMap) {
/*  731 */               ProvinceDraw.drawProvinces_Standard(oSB);
/*      */             }
/*      */             
/*  734 */             oSB.setShader(Renderer.shaderDefaultProvince);
/*      */             
/*      */             try {
/*  737 */               for (int i = 0; i < FormableCivManager.activeFormableCiv.Provinces.size(); i++) {
/*  738 */                 if (Game.getProvince(((Integer)FormableCivManager.activeFormableCiv.Provinces.get(i)).intValue()).getDrawProvince()) {
/*  739 */                   oSB.setColor(new Color(1.0F, 1.0F, 1.0F, Game.settingsManager.PROVINCE_ALPHA));
/*  740 */                   Game.getProvince(((Integer)FormableCivManager.activeFormableCiv.Provinces.get(i)).intValue()).drawLandProvince(oSB);
/*      */                 } 
/*      */               } 
/*  743 */             } catch (Exception ex) {
/*  744 */               CFG.exceptionStack(ex);
/*      */             } 
/*      */             
/*  747 */             oSB.setShader(Renderer.shaderDefault);
/*      */           }
/*      */         };
/*      */     }
/*  751 */     else if (Game.menuManager.getInEditorSelectProvinces()) {
/*  752 */       drawProvinces = new DrawProvinces()
/*      */         {
/*      */           public void draw(SpriteBatch oSB) {
/*  755 */             if (MenuManager.mapEditorDrawProvinces) {
/*  756 */               ProvinceDraw.drawProvinces_Standard(oSB);
/*      */             }
/*      */             
/*      */             try {
/*  760 */               for (int i = 0; i < EditorSelectProvinces.selectedProvinces.size(); i++) {
/*  761 */                 if (Game.getProvince(((Integer)EditorSelectProvinces.selectedProvinces.get(i)).intValue()).getDrawProvince()) {
/*  762 */                   oSB.setColor(new Color(1.0F, 1.0F, 1.0F, Game.settingsManager.PROVINCE_ALPHA));
/*  763 */                   Game.getProvince(((Integer)EditorSelectProvinces.selectedProvinces.get(i)).intValue()).drawLandProvince(oSB);
/*      */                 } 
/*      */               } 
/*  766 */             } catch (Exception ex) {
/*  767 */               CFG.exceptionStack(ex);
/*      */             }
/*      */           
/*      */           }
/*      */         };
/*      */     }
/*  773 */     else if (Game.menuManager.getInScenarioCores()) {
/*  774 */       drawProvinces = new DrawProvinces()
/*      */         {
/*      */           public void draw(SpriteBatch oSB) {
/*  777 */             if (MenuManager.mapEditorDrawProvinces) {
/*  778 */               ProvinceDraw.drawProvinces_Standard(oSB);
/*      */             }
/*      */             
/*      */             try {
/*  782 */               for (int i = 0; i < EditorSelectProvinces.selectedProvinces.size(); i++) {
/*  783 */                 if (Game.getProvince(((Integer)EditorSelectProvinces.selectedProvinces.get(i)).intValue()).getDrawProvince()) {
/*  784 */                   oSB.setColor(new Color(1.0F, 1.0F, 1.0F, Game.settingsManager.PROVINCE_ALPHA));
/*  785 */                   Game.getProvince(((Integer)EditorSelectProvinces.selectedProvinces.get(i)).intValue()).drawLandProvince(oSB);
/*      */                 } 
/*      */               } 
/*  788 */             } catch (Exception ex) {
/*  789 */               CFG.exceptionStack(ex);
/*      */             }
/*      */           
/*      */           }
/*      */         };
/*      */     }
/*  795 */     else if (Game.menuManager.getInScenarioReligion()) {
/*  796 */       drawProvinces = new DrawProvinces()
/*      */         {
/*      */           public void draw(SpriteBatch oSB) {
/*  799 */             if (MenuManager.mapEditorDrawProvinces) {
/*  800 */               ProvinceDraw.drawProvinces_Standard(oSB);
/*      */             }
/*      */             
/*      */             try {
/*  804 */               for (int i = 0; i < EditorSelectProvinces.selectedProvinces.size(); i++) {
/*  805 */                 if (Game.getProvince(((Integer)EditorSelectProvinces.selectedProvinces.get(i)).intValue()).getDrawProvince()) {
/*  806 */                   oSB.setColor(new Color(1.0F, 1.0F, 1.0F, Game.settingsManager.PROVINCE_ALPHA));
/*  807 */                   Game.getProvince(((Integer)EditorSelectProvinces.selectedProvinces.get(i)).intValue()).drawLandProvince(oSB);
/*      */                 } 
/*      */               } 
/*  810 */             } catch (Exception ex) {
/*  811 */               CFG.exceptionStack(ex);
/*      */             }
/*      */           
/*      */           }
/*      */         };
/*  816 */     } else if (Game.menuManager.getInScenarioEditorBuildings()) {
/*  817 */       drawProvinces = new DrawProvinces() {
/*      */           public void draw(SpriteBatch oSB) {
/*      */             int i;
/*  820 */             for (i = 0; i < Game.NUM_OF_PROVINCES_IN_VIEW; i++) {
/*  821 */               if (Game.getProvince(Game.getProvinceInViewID(i)).getCivID() != 0) {
/*  822 */                 Game.getProvince(Game.getProvinceInViewID(i)).setProvinceColor(oSB, ((Game.getProvince(Game.getProvinceInViewID(i))).iBuildingsSize > 0) ? 1.0F : Game.settingsManager.PROVINCE_ALPHA);
/*  823 */                 Game.getProvince(Game.getProvinceInViewID(i)).drawLandProvince(oSB);
/*      */               } 
/*      */             } 
/*      */             
/*  827 */             for (i = 0; i < Game.NUM_OF_EXTRA_PROVINCES_IN_VIEW; i++) {
/*  828 */               if (Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID() != 0) {
/*  829 */                 Game.getProvince(Game.getExtraProvinceInViewID(i)).setProvinceColor(oSB, ((Game.getProvince(Game.getProvinceInViewID(i))).iBuildingsSize > 0) ? 1.0F : Game.settingsManager.PROVINCE_ALPHA);
/*  830 */                 Game.getProvince(Game.getExtraProvinceInViewID(i)).drawLandProvinceExtra(oSB);
/*      */               } 
/*      */             } 
/*      */             
/*      */             try {
/*  835 */               for (i = 0; i < EditorSelectProvinces.selectedProvinces.size(); i++) {
/*  836 */                 if (Game.getProvince(((Integer)EditorSelectProvinces.selectedProvinces.get(i)).intValue()).getDrawProvince()) {
/*  837 */                   oSB.setColor(new Color(1.0F, 1.0F, 1.0F, Game.settingsManager.PROVINCE_ALPHA));
/*  838 */                   Game.getProvince(((Integer)EditorSelectProvinces.selectedProvinces.get(i)).intValue()).drawLandProvince(oSB);
/*      */                 } 
/*      */               } 
/*  841 */             } catch (Exception ex) {
/*  842 */               CFG.exceptionStack(ex);
/*      */             }
/*      */           
/*      */           }
/*      */         };
/*      */     }
/*  848 */     else if (Game.menuManager.getInMapEditorResource()) {
/*  849 */       drawProvinces = new DrawProvinces()
/*      */         {
/*      */           public void draw(SpriteBatch oSB) {
/*  852 */             if (MenuManager.mapEditorDrawProvinces) {
/*  853 */               int i; for (i = 0; i < Game.NUM_OF_PROVINCES_IN_VIEW; i++) {
/*  854 */                 if (Game.getProvince(Game.getProvinceInViewID(i)).getResourceID() >= 0) {
/*  855 */                   oSB.setColor(new Color(((ResourcesManager.Resources)ResourcesManager.lResources.get(Game.getProvince(Game.getProvinceInViewID(i)).getResourceID())).Color[0], ((ResourcesManager.Resources)ResourcesManager.lResources.get(Game.getProvince(Game.getProvinceInViewID(i)).getResourceID())).Color[1], ((ResourcesManager.Resources)ResourcesManager.lResources.get(Game.getProvince(Game.getProvinceInViewID(i)).getResourceID())).Color[2], 0.55F));
/*  856 */                   Game.getProvince(Game.getProvinceInViewID(i)).drawLandProvince(oSB);
/*      */                 } 
/*      */               } 
/*      */               
/*  860 */               for (i = 0; i < Game.NUM_OF_EXTRA_PROVINCES_IN_VIEW; i++) {
/*  861 */                 if (Game.getProvince(Game.getExtraProvinceInViewID(i)).getResourceID() >= 0) {
/*  862 */                   oSB.setColor(new Color(((ResourcesManager.Resources)ResourcesManager.lResources.get(Game.getProvince(Game.getExtraProvinceInViewID(i)).getResourceID())).Color[0], ((ResourcesManager.Resources)ResourcesManager.lResources.get(Game.getProvince(Game.getExtraProvinceInViewID(i)).getResourceID())).Color[1], ((ResourcesManager.Resources)ResourcesManager.lResources.get(Game.getProvince(Game.getExtraProvinceInViewID(i)).getResourceID())).Color[2], 0.55F));
/*  863 */                   Game.getProvince(Game.getExtraProvinceInViewID(i)).drawLandProvinceExtra(oSB);
/*      */                 }
/*      */               
/*      */               } 
/*      */             } 
/*      */           }
/*      */         };
/*  870 */     } else if (Game.menuManager.getInMapEditorContinents()) {
/*  871 */       drawProvinces = new DrawProvinces() {
/*      */           public void draw(SpriteBatch oSB) {
/*      */             int i;
/*  874 */             for (i = 0; i < Game.NUM_OF_PROVINCES_IN_VIEW; i++) {
/*  875 */               oSB.setColor(new Color(((Continents.Continent)Game.continents.lContinents.get(Game.getProvince(Game.getProvinceInViewID(i)).getContinent())).iR / 255.0F, ((Continents.Continent)Game.continents.lContinents.get(Game.getProvince(Game.getProvinceInViewID(i)).getContinent())).iG / 255.0F, ((Continents.Continent)Game.continents.lContinents.get(Game.getProvince(Game.getProvinceInViewID(i)).getContinent())).iB / 255.0F, 0.55F));
/*  876 */               Game.getProvince(Game.getProvinceInViewID(i)).drawLandProvince(oSB);
/*      */             } 
/*      */             
/*  879 */             for (i = 0; i < Game.NUM_OF_EXTRA_PROVINCES_IN_VIEW; i++) {
/*  880 */               oSB.setColor(new Color(((Continents.Continent)Game.continents.lContinents.get(Game.getProvince(Game.getExtraProvinceInViewID(i)).getContinent())).iR / 255.0F, ((Continents.Continent)Game.continents.lContinents.get(Game.getProvince(Game.getExtraProvinceInViewID(i)).getContinent())).iG / 255.0F, ((Continents.Continent)Game.continents.lContinents.get(Game.getProvince(Game.getExtraProvinceInViewID(i)).getContinent())).iB / 255.0F, 0.55F));
/*  881 */               Game.getProvince(Game.getExtraProvinceInViewID(i)).drawLandProvinceExtra(oSB);
/*      */             }
/*      */           
/*      */           }
/*      */         };
/*  886 */     } else if (Game.menuManager.getInMapEditorGeoRegions()) {
/*  887 */       drawProvinces = new DrawProvinces() {
/*      */           public void draw(SpriteBatch oSB) {
/*      */             int i;
/*  890 */             for (i = 0; i < Game.NUM_OF_PROVINCES_IN_VIEW; i++) {
/*  891 */               oSB.setColor(new Color(((GeographicalRegions.GeographicalRegion)Game.geographicalRegions.lGeographicalRegions.get(Game.getProvince(Game.getProvinceInViewID(i)).getGeoRegion())).iR / 255.0F, ((GeographicalRegions.GeographicalRegion)Game.geographicalRegions.lGeographicalRegions.get(Game.getProvince(Game.getProvinceInViewID(i)).getGeoRegion())).iG / 255.0F, ((GeographicalRegions.GeographicalRegion)Game.geographicalRegions.lGeographicalRegions.get(Game.getProvince(Game.getProvinceInViewID(i)).getGeoRegion())).iB / 255.0F, 0.55F));
/*  892 */               Game.getProvince(Game.getProvinceInViewID(i)).drawLandProvince(oSB);
/*      */             } 
/*      */             
/*  895 */             for (i = 0; i < Game.NUM_OF_EXTRA_PROVINCES_IN_VIEW; i++) {
/*  896 */               oSB.setColor(new Color(((GeographicalRegions.GeographicalRegion)Game.geographicalRegions.lGeographicalRegions.get(Game.getProvince(Game.getExtraProvinceInViewID(i)).getGeoRegion())).iR / 255.0F, ((GeographicalRegions.GeographicalRegion)Game.geographicalRegions.lGeographicalRegions.get(Game.getProvince(Game.getExtraProvinceInViewID(i)).getGeoRegion())).iG / 255.0F, ((GeographicalRegions.GeographicalRegion)Game.geographicalRegions.lGeographicalRegions.get(Game.getProvince(Game.getExtraProvinceInViewID(i)).getGeoRegion())).iB / 255.0F, 0.55F));
/*  897 */               Game.getProvince(Game.getExtraProvinceInViewID(i)).drawLandProvinceExtra(oSB);
/*      */             }
/*      */           
/*      */           }
/*      */         };
/*  902 */     } else if (Game.menuManager.getInMapEditorOptimizationRegions()) {
/*  903 */       drawProvinces = new DrawProvinces() {
/*      */           public void draw(SpriteBatch oSB) {
/*      */             int i;
/*  906 */             for (i = 0; i < Game.NUM_OF_PROVINCES_IN_VIEW; i++) {
/*  907 */               oSB.setColor(new Color(((Color)EditorMapOptimizationRegions.lColors.get(Game.regions.getRegionID(Game.getProvinceInViewID(i)))).r, ((Color)EditorMapOptimizationRegions.lColors.get(Game.regions.getRegionID(Game.getProvinceInViewID(i)))).g, ((Color)EditorMapOptimizationRegions.lColors.get(Game.regions.getRegionID(Game.getProvinceInViewID(i)))).b, 0.55F));
/*  908 */               Game.getProvince(Game.getProvinceInViewID(i)).drawLandProvince(oSB);
/*      */             } 
/*      */             
/*  911 */             for (i = 0; i < Game.NUM_OF_EXTRA_PROVINCES_IN_VIEW; i++) {
/*  912 */               oSB.setColor(new Color(((Color)EditorMapOptimizationRegions.lColors.get(Game.regions.getRegionID(Game.getExtraProvinceInViewID(i)))).r, ((Color)EditorMapOptimizationRegions.lColors.get(Game.regions.getRegionID(Game.getExtraProvinceInViewID(i)))).g, ((Color)EditorMapOptimizationRegions.lColors.get(Game.regions.getRegionID(Game.getExtraProvinceInViewID(i)))).b, 0.55F));
/*  913 */               Game.getProvince(Game.getExtraProvinceInViewID(i)).drawLandProvinceExtra(oSB);
/*      */             } 
/*      */             
/*  916 */             if (Game.iActiveProvince >= 0) {
/*  917 */               oSB.setColor(new Color(1.0F, 1.0F, 1.0F, 0.2F));
/*  918 */               Images.pix.draw(oSB, ((Region)Game.regions.lRegions.get(Game.regions.getRegionID(Game.iActiveProvince))).getMinX() + Game.mapCoords.getPosX(), ((Region)Game.regions.lRegions.get(Game.regions.getRegionID(Game.iActiveProvince))).getMinY() + Game.mapCoords.getPosY(), ((Region)Game.regions.lRegions.get(Game.regions.getRegionID(Game.iActiveProvince))).getMaxX() - ((Region)Game.regions.lRegions.get(Game.regions.getRegionID(Game.iActiveProvince))).getMinX(), ((Region)Game.regions.lRegions.get(Game.regions.getRegionID(Game.iActiveProvince))).getMaxY() - ((Region)Game.regions.lRegions.get(Game.regions.getRegionID(Game.iActiveProvince))).getMinY());
/*  919 */               oSB.setColor(new Color(1.0F, 1.0F, 1.0F, 0.6F));
/*  920 */               Renderer.drawRect(oSB, ((Region)Game.regions.lRegions.get(Game.regions.getRegionID(Game.iActiveProvince))).getMinX() + Game.mapCoords.getPosX(), ((Region)Game.regions.lRegions.get(Game.regions.getRegionID(Game.iActiveProvince))).getMinY() + Game.mapCoords.getPosY(), ((Region)Game.regions.lRegions.get(Game.regions.getRegionID(Game.iActiveProvince))).getMaxX() - ((Region)Game.regions.lRegions.get(Game.regions.getRegionID(Game.iActiveProvince))).getMinX(), ((Region)Game.regions.lRegions.get(Game.regions.getRegionID(Game.iActiveProvince))).getMaxY() - ((Region)Game.regions.lRegions.get(Game.regions.getRegionID(Game.iActiveProvince))).getMinY());
/*      */               
/*  922 */               if (Game.map.getMapWorldMap(Game.map.getActiveMapID())) {
/*  923 */                 oSB.setColor(new Color(1.0F, 1.0F, 1.0F, 0.2F));
/*  924 */                 Images.pix.draw(oSB, ((Region)Game.regions.lRegions.get(Game.regions.getRegionID(Game.iActiveProvince))).getMinX() + Game.mapCoords.getPosX() + Game.mapBG.getWidth(), ((Region)Game.regions.lRegions.get(Game.regions.getRegionID(Game.iActiveProvince))).getMinY() + Game.mapCoords.getPosY(), ((Region)Game.regions.lRegions.get(Game.regions.getRegionID(Game.iActiveProvince))).getMaxX() - ((Region)Game.regions.lRegions.get(Game.regions.getRegionID(Game.iActiveProvince))).getMinX(), ((Region)Game.regions.lRegions.get(Game.regions.getRegionID(Game.iActiveProvince))).getMaxY() - ((Region)Game.regions.lRegions.get(Game.regions.getRegionID(Game.iActiveProvince))).getMinY());
/*  925 */                 oSB.setColor(new Color(1.0F, 1.0F, 1.0F, 0.6F));
/*  926 */                 Renderer.drawRect(oSB, ((Region)Game.regions.lRegions.get(Game.regions.getRegionID(Game.iActiveProvince))).getMinX() + Game.mapCoords.getPosX() + Game.mapBG.getWidth(), ((Region)Game.regions.lRegions.get(Game.regions.getRegionID(Game.iActiveProvince))).getMinY() + Game.mapCoords.getPosY(), ((Region)Game.regions.lRegions.get(Game.regions.getRegionID(Game.iActiveProvince))).getMaxX() - ((Region)Game.regions.lRegions.get(Game.regions.getRegionID(Game.iActiveProvince))).getMinX(), ((Region)Game.regions.lRegions.get(Game.regions.getRegionID(Game.iActiveProvince))).getMaxY() - ((Region)Game.regions.lRegions.get(Game.regions.getRegionID(Game.iActiveProvince))).getMinY());
/*      */               }
/*      */             
/*      */             }
/*      */           
/*      */           }
/*      */         };
/*  933 */     } else if (Game.menuManager.getInMapEditorSeaProvinces()) {
/*  934 */       drawProvinces = new DrawProvinces() {
/*      */           public void draw(SpriteBatch oSB) {
/*      */             try {
/*      */               int i;
/*  938 */               for (i = 0; i < Game.NUM_OF_PROVINCES_IN_VIEW; i++) {
/*  939 */                 if (Game.getProvince(Game.getProvinceInViewID(i)).getLevelOfPort() >= -1) {
/*  940 */                   oSB.setColor(new Color(0.1254902F, 0.2901961F, 0.043137256F, 0.6F));
/*  941 */                   Game.getProvince(Game.getProvinceInViewID(i)).drawProvince_ActiveProvince(oSB);
/*  942 */                 } else if (Game.getProvince(Game.getProvinceInViewID(i)).getLevelOfPort() == -1) {
/*  943 */                   oSB.setColor(new Color(0.02745098F, 0.12941177F, 0.18431373F, 0.6F));
/*  944 */                   Game.getProvince(Game.getProvinceInViewID(i)).drawProvince_ActiveProvince(oSB);
/*      */                 } else {
/*  946 */                   oSB.setColor(new Color(0.007843138F, 0.09411765F, 0.13725491F, 0.6F));
/*  947 */                   Game.getProvince(Game.getProvinceInViewID(i)).drawProvince_ActiveProvince(oSB);
/*      */                 } 
/*      */                 
/*  950 */                 Game.getProvince(Game.getProvinceInViewID(i)).drawLandProvince(oSB);
/*      */               } 
/*      */               
/*  953 */               for (i = 0; i < Game.NUM_OF_EXTRA_PROVINCES_IN_VIEW; i++) {
/*  954 */                 if (Game.getProvince(Game.getExtraProvinceInViewID(i)).getLevelOfPort() >= -1) {
/*  955 */                   oSB.setColor(new Color(0.1254902F, 0.2901961F, 0.043137256F, 0.6F));
/*  956 */                   Game.getProvince(Game.getExtraProvinceInViewID(i)).drawProvince_ActiveProvince(oSB);
/*  957 */                 } else if (Game.getProvince(Game.getExtraProvinceInViewID(i)).getLevelOfPort() == -1) {
/*  958 */                   oSB.setColor(new Color(0.02745098F, 0.12941177F, 0.18431373F, 0.6F));
/*  959 */                   Game.getProvince(Game.getExtraProvinceInViewID(i)).drawProvince_ActiveProvince(oSB);
/*      */                 } else {
/*  961 */                   oSB.setColor(new Color(0.007843138F, 0.09411765F, 0.13725491F, 0.6F));
/*  962 */                   Game.getProvince(Game.getExtraProvinceInViewID(i)).drawProvince_ActiveProvince(oSB);
/*      */                 } 
/*      */                 
/*  965 */                 Game.getProvince(Game.getExtraProvinceInViewID(i)).drawLandProvinceExtra(oSB);
/*      */               } 
/*  967 */             } catch (Exception exception) {}
/*      */           }
/*      */         };
/*      */     
/*      */     }
/*      */     else {
/*      */       
/*  974 */       drawProvinces = new DrawProvinces()
/*      */         {
/*      */           public void draw(SpriteBatch oSB) {
/*  977 */             ProvinceDraw.updateDrawProvinces_Standard();
/*      */           }
/*      */         };
/*      */     } 
/*      */   }
/*      */   
/*      */   public static final void drawRecruitingArmyPlayer(SpriteBatch oSB) {
/*  984 */     Civilization civPlayer = Game.getCiv(Game.player.iCivID);
/*  985 */     Image progressBarFrame = ImageManager.getImage(Images.progressBarFrame);
/*  986 */     Image progressBarFrameMask = ImageManager.getImage(Images.progressBarFrameMask);
/*  987 */     Image unitsFrameMap = ImageManager.getImage(Images.unitsFrameMap);
/*      */     
/*  989 */     for (int i = 0; i < civPlayer.getArmyRecruitSize(); i++) {
/*  990 */       for (int j = 0; j < ((ArrayList)civPlayer.lArmyRecruit.get(i)).size() && j < 1; j++) {
/*  991 */         ArmyRecruit armyRecruit = ((ArrayList<ArmyRecruit>)civPlayer.lArmyRecruit.get(i)).get(j);
/*      */         
/*  993 */         Province province = Game.getProvince(armyRecruit.provinceID);
/*      */         
/*  995 */         if (province.getDrawProvince()) {
/*  996 */           int extraY = (province.iBuildingsConstructionSize > 0) ? 1 : 0;
/*      */ 
/*      */           
/*  999 */           if (province.wonderConstruction != null) {
/* 1000 */             extraY++;
/*      */           }
/*      */           
/* 1003 */           oSB.setShader(Renderer.shaderAlpha);
/*      */           
/* 1005 */           ((Image)ArmyManager.armyImages.get(((ArmyManager.Data_Army)((ArrayList)ArmyManager.lArmy.get(armyRecruit.unitID)).get(armyRecruit.armyID)).ImageID)).getTexture().bind(1);
/* 1006 */           Gdx.gl.glActiveTexture(33984);
/*      */           
/* 1008 */           ImageManager.getImage(Images.unitsFrameMapMask).draw(oSB, 
/* 1009 */               (int)((province.getTranslateProvincePosX() + province.iCenterShiftX) * Game.mapScale.getCurrentScale() - (unitsFrameMap.getWidth() / 2)), 
/* 1010 */               (int)((Game.mapCoords.getPosY() + province.iCenterShiftY) * Game.mapScale.getCurrentScale() - (ProvinceDrawArmy.getArmyHeight() / 2) - (unitsFrameMap.getHeight() * (j + extraY + 1)) - (1 * j)));
/*      */           
/* 1012 */           oSB.flush();
/* 1013 */           oSB.setShader(Renderer.shaderDefault);
/*      */           
/* 1015 */           unitsFrameMap.draw(oSB, 
/* 1016 */               (int)((province.getTranslateProvincePosX() + province.iCenterShiftX) * Game.mapScale.getCurrentScale() - (unitsFrameMap.getWidth() / 2)), 
/* 1017 */               (int)((Game.mapCoords.getPosY() + province.iCenterShiftY) * Game.mapScale.getCurrentScale() - (ProvinceDrawArmy.getArmyHeight() / 2) - (unitsFrameMap.getHeight() * (j + extraY + 1)) - (1 * j)));
/*      */           
/* 1019 */           int tCenterX = (progressBarFrame.getWidth() - progressBarFrameMask.getWidth()) / 2;
/* 1020 */           int tCenterY = (progressBarFrame.getHeight() - progressBarFrameMask.getHeight()) / 2;
/*      */           
/* 1022 */           oSB.setColor(new Color(progressBarBG));
/* 1023 */           progressBarFrameMask.draw(oSB, tCenterX + 
/* 1024 */               (int)((province.getTranslateProvincePosX() + province.iCenterShiftX) * Game.mapScale.getCurrentScale() - (unitsFrameMap.getWidth() / 2)), tCenterY + 
/* 1025 */               (int)((Game.mapCoords.getPosY() + province.iCenterShiftY) * Game.mapScale.getCurrentScale() - (ProvinceDrawArmy.getArmyHeight() / 2) - (unitsFrameMap.getHeight() * (j + extraY + 1)) - (1 * j) + unitsFrameMap.getHeight() - progressBarFrame.getHeight()));
/*      */           
/* 1027 */           oSB.setColor(progressBar);
/* 1028 */           progressBarFrameMask.draw(oSB, tCenterX + 
/* 1029 */               (int)((province.getTranslateProvincePosX() + province.iCenterShiftX) * Game.mapScale.getCurrentScale() - (unitsFrameMap.getWidth() / 2)), tCenterY + 
/* 1030 */               (int)((Game.mapCoords.getPosY() + province.iCenterShiftY) * Game.mapScale.getCurrentScale() - (ProvinceDrawArmy.getArmyHeight() / 2) - (unitsFrameMap.getHeight() * (j + extraY + 1)) - (1 * j) + unitsFrameMap.getHeight() - progressBarFrame.getHeight()), 
/* 1031 */               (int)Math.max(1.0F, progressBarFrameMask.getWidth() * (((ArmyManager.Data_Army)((ArrayList)ArmyManager.lArmy.get(armyRecruit.unitID)).get(armyRecruit.armyID)).RecruitmentTime - armyRecruit.timeLeft) / ((ArmyManager.Data_Army)((ArrayList)ArmyManager.lArmy.get(armyRecruit.unitID)).get(armyRecruit.armyID)).RecruitmentTime), progressBarFrameMask
/* 1032 */               .getHeight());
/*      */           
/* 1034 */           oSB.setColor(Color.WHITE);
/*      */           
/* 1036 */           progressBarFrame.draw(oSB, 
/* 1037 */               (int)((province.getTranslateProvincePosX() + province.iCenterShiftX) * Game.mapScale.getCurrentScale() - (unitsFrameMap.getWidth() / 2)), 
/* 1038 */               (int)((Game.mapCoords.getPosY() + province.iCenterShiftY) * Game.mapScale.getCurrentScale() - (ProvinceDrawArmy.getArmyHeight() / 2) - (unitsFrameMap.getHeight() * (j + extraY + 1)) - (1 * j) + unitsFrameMap.getHeight() - progressBarFrame.getHeight()));
/*      */         } 
/*      */       } 
/*      */     } 
/*      */   }
/*      */   
/*      */   public static final void drawWondersConstruction(SpriteBatch oSB) {
/*      */     try {
/* 1046 */       for (int i = 0; i < Game.NUM_OF_PROVINCES_IN_VIEW; i++) {
/* 1047 */         if ((Game.getProvince(Game.getProvinceInViewID(i))).wonderConstruction != null) {
/* 1048 */           oSB.setShader(Renderer.shaderAlpha);
/*      */           
/* 1050 */           ((Image)WondersManager.wonderImages.get(((WondersManager.Wonders)WondersManager.wonders.get((Game.getProvince(Game.getProvinceInViewID(i))).wonderID)).ImageID)).getTexture().bind(1);
/* 1051 */           Gdx.gl.glActiveTexture(33984);
/*      */           
/* 1053 */           ImageManager.getImage(Images.unitsFrameMapMask).draw(oSB, 
/* 1054 */               (int)((Game.getProvince(Game.getProvinceInViewID(i)).getTranslateProvincePosX() + (Game.getProvince(Game.getProvinceInViewID(i))).iCenterShiftX) * Game.mapScale.getCurrentScale() - (ImageManager.getImage(Images.unitsFrameMap).getWidth() / 2)), 
/* 1055 */               (int)((Game.mapCoords.getPosY() + (Game.getProvince(Game.getProvinceInViewID(i))).iCenterShiftY) * Game.mapScale.getCurrentScale() - (ProvinceDrawArmy.getArmyHeight() / 2) - ImageManager.getImage(Images.unitsFrameMap).getHeight()));
/*      */           
/* 1057 */           oSB.flush();
/* 1058 */           oSB.setShader(Renderer.shaderDefault);
/*      */           
/* 1060 */           ImageManager.getImage(Images.unitsFrameMap).draw(oSB, 
/* 1061 */               (int)((Game.getProvince(Game.getProvinceInViewID(i)).getTranslateProvincePosX() + (Game.getProvince(Game.getProvinceInViewID(i))).iCenterShiftX) * Game.mapScale.getCurrentScale() - (ImageManager.getImage(Images.unitsFrameMap).getWidth() / 2)), 
/* 1062 */               (int)((Game.mapCoords.getPosY() + (Game.getProvince(Game.getProvinceInViewID(i))).iCenterShiftY) * Game.mapScale.getCurrentScale() - (ProvinceDrawArmy.getArmyHeight() / 2) - ImageManager.getImage(Images.unitsFrameMap).getHeight()));
/*      */           
/* 1064 */           int tCenterX = (ImageManager.getImage(Images.progressBarFrame).getWidth() - ImageManager.getImage(Images.progressBarFrameMask).getWidth()) / 2;
/* 1065 */           int tCenterY = (ImageManager.getImage(Images.progressBarFrame).getHeight() - ImageManager.getImage(Images.progressBarFrameMask).getHeight()) / 2;
/*      */           
/* 1067 */           oSB.setColor(new Color(progressBarBG));
/* 1068 */           ImageManager.getImage(Images.progressBarFrameMask).draw(oSB, tCenterX + 
/* 1069 */               (int)((Game.getProvince(Game.getProvinceInViewID(i)).getTranslateProvincePosX() + (Game.getProvince(Game.getProvinceInViewID(i))).iCenterShiftX) * Game.mapScale.getCurrentScale() - (ImageManager.getImage(Images.unitsFrameMap).getWidth() / 2)), tCenterY + 
/* 1070 */               (int)((Game.mapCoords.getPosY() + (Game.getProvince(Game.getProvinceInViewID(i))).iCenterShiftY) * Game.mapScale.getCurrentScale() - (ProvinceDrawArmy.getArmyHeight() / 2) - ImageManager.getImage(Images.unitsFrameMap).getHeight() + ImageManager.getImage(Images.unitsFrameMap).getHeight() - ImageManager.getImage(Images.progressBarFrame).getHeight()));
/*      */           
/* 1072 */           oSB.setColor(progressBar);
/* 1073 */           ImageManager.getImage(Images.progressBarFrameMask).draw(oSB, tCenterX + 
/* 1074 */               (int)((Game.getProvince(Game.getProvinceInViewID(i)).getTranslateProvincePosX() + (Game.getProvince(Game.getProvinceInViewID(i))).iCenterShiftX) * Game.mapScale.getCurrentScale() - (ImageManager.getImage(Images.unitsFrameMap).getWidth() / 2)), tCenterY + 
/* 1075 */               (int)((Game.mapCoords.getPosY() + (Game.getProvince(Game.getProvinceInViewID(i))).iCenterShiftY) * Game.mapScale.getCurrentScale() - (ProvinceDrawArmy.getArmyHeight() / 2) - ImageManager.getImage(Images.unitsFrameMap).getHeight() + ImageManager.getImage(Images.unitsFrameMap).getHeight() - ImageManager.getImage(Images.progressBarFrame).getHeight()), 
/* 1076 */               (int)(ImageManager.getImage(Images.progressBarFrameMask).getWidth() * (1.0F - (Game.getProvince(Game.getProvinceInViewID(i))).wonderConstruction.daysLeft / (Game.getProvince(Game.getProvinceInViewID(i))).wonderConstruction.investTime)), 
/* 1077 */               ImageManager.getImage(Images.progressBarFrameMask).getHeight());
/*      */           
/* 1079 */           oSB.setColor(Color.WHITE);
/*      */           
/* 1081 */           ImageManager.getImage(Images.progressBarFrame).draw(oSB, 
/* 1082 */               (int)((Game.getProvince(Game.getProvinceInViewID(i)).getTranslateProvincePosX() + (Game.getProvince(Game.getProvinceInViewID(i))).iCenterShiftX) * Game.mapScale.getCurrentScale() - (ImageManager.getImage(Images.unitsFrameMap).getWidth() / 2)), 
/* 1083 */               (int)((Game.mapCoords.getPosY() + (Game.getProvince(Game.getProvinceInViewID(i))).iCenterShiftY) * Game.mapScale.getCurrentScale() - (ProvinceDrawArmy.getArmyHeight() / 2) - ImageManager.getImage(Images.unitsFrameMap).getHeight() + ImageManager.getImage(Images.unitsFrameMap).getHeight() - ImageManager.getImage(Images.progressBarFrame).getHeight()));
/*      */         }
/*      */       
/*      */       } 
/* 1087 */     } catch (Exception exception) {}
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void drawBuildingsInConstruction(SpriteBatch oSB) {
/*      */     try {
/* 1094 */       if (Game.FOG_OF_WAR) {
/* 1095 */         for (int i = 0; i < Game.NUM_OF_PROVINCES_IN_VIEW; i++) {
/*      */           try {
/* 1097 */             Province province = Game.getProvince(Game.getProvinceInViewID(i));
/*      */             
/* 1099 */             if (province.getCivID() == Game.player.iCivID && province.iBuildingsConstructionSize > 0) {
/* 1100 */               int extraY = (province.wonderConstruction != null) ? 1 : 0;
/*      */               
/* 1102 */               Image unitsFrame = ImageManager.getImage(Images.unitsFrameMap);
/* 1103 */               Image progressBarFrame = ImageManager.getImage(Images.progressBarFrame);
/* 1104 */               Image progressBarFrameMask = ImageManager.getImage(Images.progressBarFrameMask);
/*      */               
/* 1106 */               oSB.setShader(Renderer.shaderAlpha);
/*      */               
/* 1108 */               ((Image)BuildingsManager.buildingImages.get(((BuildingsManager.Buildings)BuildingsManager.buildings.get(province.getBuildingsConstruction(0).getBuilding())).ImageID[province.getBuildingsConstruction(0).getBuildingID()])).getTexture().bind(1);
/* 1109 */               Gdx.gl.glActiveTexture(33984);
/*      */               
/* 1111 */               ImageManager.getImage(Images.unitsFrameMapMask).draw(oSB, 
/* 1112 */                   (int)((province.getTranslateProvincePosX() + province.iCenterShiftX) * Game.mapScale.getCurrentScale() - (unitsFrame.getWidth() / 2)), 
/* 1113 */                   (int)((Game.mapCoords.getPosY() + province.iCenterShiftY) * Game.mapScale.getCurrentScale() - (ProvinceDrawArmy.getArmyHeight() / 2) - unitsFrame.getHeight() - (unitsFrame.getHeight() * extraY)));
/*      */               
/* 1115 */               oSB.flush();
/* 1116 */               oSB.setShader(Renderer.shaderDefault);
/*      */               
/* 1118 */               unitsFrame.draw(oSB, 
/* 1119 */                   (int)((province.getTranslateProvincePosX() + province.iCenterShiftX) * Game.mapScale.getCurrentScale() - (unitsFrame.getWidth() / 2)), 
/* 1120 */                   (int)((Game.mapCoords.getPosY() + province.iCenterShiftY) * Game.mapScale.getCurrentScale() - (ProvinceDrawArmy.getArmyHeight() / 2) - unitsFrame.getHeight() - (unitsFrame.getHeight() * extraY)));
/*      */               
/* 1122 */               int tCenterX = (progressBarFrame.getWidth() - progressBarFrameMask.getWidth()) / 2;
/* 1123 */               int tCenterY = (progressBarFrame.getHeight() - progressBarFrameMask.getHeight()) / 2;
/*      */               
/* 1125 */               oSB.setColor(new Color(progressBarBG));
/* 1126 */               progressBarFrameMask.draw(oSB, tCenterX + 
/* 1127 */                   (int)((province.getTranslateProvincePosX() + province.iCenterShiftX) * Game.mapScale.getCurrentScale() - (unitsFrame.getWidth() / 2)), tCenterY + 
/* 1128 */                   (int)((Game.mapCoords.getPosY() + province.iCenterShiftY) * Game.mapScale.getCurrentScale() - (ProvinceDrawArmy.getArmyHeight() / 2) - unitsFrame.getHeight() + unitsFrame.getHeight() - progressBarFrame.getHeight() - (unitsFrame.getHeight() * extraY)));
/*      */               
/* 1130 */               oSB.setColor(progressBar);
/* 1131 */               progressBarFrameMask.draw(oSB, tCenterX + 
/* 1132 */                   (int)((province.getTranslateProvincePosX() + province.iCenterShiftX) * Game.mapScale.getCurrentScale() - (unitsFrame.getWidth() / 2)), tCenterY + 
/* 1133 */                   (int)((Game.mapCoords.getPosY() + province.iCenterShiftY) * Game.mapScale.getCurrentScale() - (ProvinceDrawArmy.getArmyHeight() / 2) - unitsFrame.getHeight() + unitsFrame.getHeight() - progressBarFrame.getHeight() - (unitsFrame.getHeight() * extraY)), 
/* 1134 */                   (int)(progressBarFrameMask.getWidth() * (1.0F - province.getBuildingsConstruction(0).getConstructionTimeLeft() / province.getBuildingsConstruction(0).getConstructionTime())), progressBarFrameMask
/* 1135 */                   .getHeight());
/*      */               
/* 1137 */               oSB.setColor(Color.WHITE);
/*      */               
/* 1139 */               progressBarFrame.draw(oSB, 
/* 1140 */                   (int)((province.getTranslateProvincePosX() + province.iCenterShiftX) * Game.mapScale.getCurrentScale() - (unitsFrame.getWidth() / 2)), 
/* 1141 */                   (int)((Game.mapCoords.getPosY() + province.iCenterShiftY) * Game.mapScale.getCurrentScale() - (ProvinceDrawArmy.getArmyHeight() / 2) - unitsFrame.getHeight() + unitsFrame.getHeight() - progressBarFrame.getHeight() - (unitsFrame.getHeight() * extraY)));
/*      */             }
/*      */           
/* 1144 */           } catch (Exception exception) {}
/*      */         }
/*      */       
/*      */       }
/*      */       else {
/*      */         
/* 1150 */         for (int i = 0; i < Game.NUM_OF_PROVINCES_IN_VIEW; i++) {
/*      */           try {
/* 1152 */             Province province = Game.getProvince(Game.getProvinceInViewID(i));
/*      */             
/* 1154 */             if (province.iBuildingsConstructionSize > 0) {
/* 1155 */               int extraY = (province.wonderConstruction != null) ? 1 : 0;
/* 1156 */               Image unitsFrame = ImageManager.getImage(Images.unitsFrameMap);
/* 1157 */               Image progressBarFrame = ImageManager.getImage(Images.progressBarFrame);
/* 1158 */               Image progressBarFrameMask = ImageManager.getImage(Images.progressBarFrameMask);
/*      */               
/* 1160 */               oSB.setShader(Renderer.shaderAlpha);
/*      */               
/* 1162 */               ((Image)BuildingsManager.buildingImages.get(((BuildingsManager.Buildings)BuildingsManager.buildings.get(province.getBuildingsConstruction(0).getBuilding())).ImageID[province.getBuildingsConstruction(0).getBuildingID()])).getTexture().bind(1);
/* 1163 */               Gdx.gl.glActiveTexture(33984);
/*      */               
/* 1165 */               ImageManager.getImage(Images.unitsFrameMapMask).draw(oSB, 
/* 1166 */                   (int)((province.getTranslateProvincePosX() + province.iCenterShiftX) * Game.mapScale.getCurrentScale() - (unitsFrame.getWidth() / 2)), 
/* 1167 */                   (int)((Game.mapCoords.getPosY() + province.iCenterShiftY) * Game.mapScale.getCurrentScale() - (ProvinceDrawArmy.getArmyHeight() / 2) - unitsFrame.getHeight() - (unitsFrame.getHeight() * extraY)));
/*      */               
/* 1169 */               oSB.flush();
/* 1170 */               oSB.setShader(Renderer.shaderDefault);
/*      */               
/* 1172 */               unitsFrame.draw(oSB, 
/* 1173 */                   (int)((province.getTranslateProvincePosX() + province.iCenterShiftX) * Game.mapScale.getCurrentScale() - (unitsFrame.getWidth() / 2)), 
/* 1174 */                   (int)((Game.mapCoords.getPosY() + province.iCenterShiftY) * Game.mapScale.getCurrentScale() - (ProvinceDrawArmy.getArmyHeight() / 2) - unitsFrame.getHeight() - (unitsFrame.getHeight() * extraY)));
/*      */               
/* 1176 */               int tCenterX = (progressBarFrame.getWidth() - progressBarFrameMask.getWidth()) / 2;
/* 1177 */               int tCenterY = (progressBarFrame.getHeight() - progressBarFrameMask.getHeight()) / 2;
/*      */               
/* 1179 */               oSB.setColor(new Color(progressBarBG));
/* 1180 */               progressBarFrameMask.draw(oSB, tCenterX + 
/* 1181 */                   (int)((province.getTranslateProvincePosX() + province.iCenterShiftX) * Game.mapScale.getCurrentScale() - (unitsFrame.getWidth() / 2)), tCenterY + 
/* 1182 */                   (int)((Game.mapCoords.getPosY() + province.iCenterShiftY) * Game.mapScale.getCurrentScale() - (ProvinceDrawArmy.getArmyHeight() / 2) - unitsFrame.getHeight() + unitsFrame.getHeight() - progressBarFrame.getHeight() - (unitsFrame.getHeight() * extraY)));
/*      */               
/* 1184 */               oSB.setColor(progressBar);
/* 1185 */               progressBarFrameMask.draw(oSB, tCenterX + 
/* 1186 */                   (int)((province.getTranslateProvincePosX() + province.iCenterShiftX) * Game.mapScale.getCurrentScale() - (unitsFrame.getWidth() / 2)), tCenterY + 
/* 1187 */                   (int)((Game.mapCoords.getPosY() + province.iCenterShiftY) * Game.mapScale.getCurrentScale() - (ProvinceDrawArmy.getArmyHeight() / 2) - unitsFrame.getHeight() + unitsFrame.getHeight() - progressBarFrame.getHeight() - (unitsFrame.getHeight() * extraY)), 
/* 1188 */                   (int)(progressBarFrameMask.getWidth() * (1.0F - province.getBuildingsConstruction(0).getConstructionTimeLeft() / province.getBuildingsConstruction(0).getConstructionTime())), progressBarFrameMask
/* 1189 */                   .getHeight());
/*      */               
/* 1191 */               oSB.setColor(Color.WHITE);
/*      */               
/* 1193 */               progressBarFrame.draw(oSB, 
/* 1194 */                   (int)((province.getTranslateProvincePosX() + province.iCenterShiftX) * Game.mapScale.getCurrentScale() - (unitsFrame.getWidth() / 2)), 
/* 1195 */                   (int)((Game.mapCoords.getPosY() + province.iCenterShiftY) * Game.mapScale.getCurrentScale() - (ProvinceDrawArmy.getArmyHeight() / 2) - unitsFrame.getHeight() + unitsFrame.getHeight() - progressBarFrame.getHeight() - (unitsFrame.getHeight() * extraY)));
/*      */             }
/*      */           
/* 1198 */           } catch (Exception exception) {}
/*      */         }
/*      */       
/*      */       }
/*      */     
/* 1203 */     } catch (Exception exception) {}
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void updateDrawProvinces_Standard() {
/* 1211 */     drawProvinces = new DrawProvinces()
/*      */       {
/*      */         public void draw(SpriteBatch oSB)
/*      */         {
/* 1215 */           ProvinceDraw.drawProvinces_Standard(oSB);
/*      */         }
/*      */       };
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void drawProvinces_StandardFog2(SpriteBatch oSB) {
/* 1239 */     float fProvinceAlpha = getLandProvinces_Alpha();
/*      */     int i;
/* 1241 */     for (i = 0; i < Game.NUM_OF_PROVINCES_IN_VIEW; i++) {
/* 1242 */       if (Game.getProvince(Game.getProvinceInViewID(i)).getCivID() != 0) {
/* 1243 */         Game.getProvince(Game.getProvinceInViewID(i)).drawLandProvince_Fog(oSB, fProvinceAlpha);
/*      */       }
/*      */     } 
/*      */     
/* 1247 */     for (i = 0; i < Game.NUM_OF_EXTRA_PROVINCES_IN_VIEW; i++) {
/* 1248 */       if (Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID() != 0) {
/* 1249 */         Game.getProvince(Game.getExtraProvinceInViewID(i)).drawLandProvince_Fog(oSB, fProvinceAlpha);
/*      */       }
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/* 1256 */   public static int drawProvincesCiv_HoveredFlagID = 0;
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void drawProvinces_Standard(SpriteBatch oSB) {
/* 1261 */     drawProvinces_Standard_InvasionArmy(oSB);
/*      */     
/*      */     try {
/* 1264 */       drawWastelandProvinces(oSB);
/*      */       
/* 1266 */       drawProvinces_Standard_LandProvinces(oSB, getLandProvinces_Alpha());
/*      */ 
/*      */       
/* 1269 */       drawOccupiedProvinces(oSB);
/* 1270 */     } catch (Exception ex) {
/* 1271 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */     
/* 1274 */     drawProvinces_Standard_RegroupArmy(oSB);
/*      */   }
/*      */   
/*      */   public static final void drawProvinces_Standard_FBO(SpriteBatch oSB) {
/* 1278 */     drawProvinces_Standard_InvasionArmy(oSB);
/*      */     
/*      */     try {
/* 1281 */       drawWastelandProvinces(oSB);
/*      */ 
/*      */       
/* 1284 */       drawProvinces_Standard_LandProvinces_FBO(oSB);
/*      */     
/*      */     }
/* 1287 */     catch (Exception ex) {
/* 1288 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */     
/* 1291 */     drawProvinces_Standard_RegroupArmy(oSB);
/*      */   }
/*      */   
/*      */   public static final void drawProvinces_Standard_InGame(SpriteBatch oSB) {
/* 1295 */     drawProvinces_Standard_InvasionArmy(oSB);
/*      */     
/*      */     try {
/* 1298 */       drawWastelandProvinces(oSB);
/*      */       
/* 1300 */       drawProvinces_Standard_LandProvinces_InGame(oSB, getLandProvinces_Alpha());
/*      */ 
/*      */       
/* 1303 */       drawOccupiedProvinces(oSB);
/* 1304 */     } catch (Exception ex) {
/* 1305 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */     
/* 1308 */     drawProvinces_Standard_RegroupArmy(oSB);
/*      */   }
/*      */   
/*      */   public static final void drawProvinces_Standard_FBO_InGame(SpriteBatch oSB) {
/* 1312 */     drawProvinces_Standard_InvasionArmy(oSB);
/*      */     
/*      */     try {
/* 1315 */       drawWastelandProvinces(oSB);
/*      */ 
/*      */       
/* 1318 */       drawProvinces_Standard_LandProvinces_FBO(oSB);
/*      */     
/*      */     }
/* 1321 */     catch (Exception ex) {
/* 1322 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */     
/* 1325 */     drawProvinces_Standard_RegroupArmy(oSB);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void drawProvinces_Standard_RegroupArmy(SpriteBatch oSB) {
/*      */     try {
/* 1332 */       if (Game.regroupArmyMode) {
/* 1333 */         oSB.setColor(new Color(1.0F, 1.0F, 1.0F, Game.selectedProvinces_Animation_Data.fAlpha / 255.0F));
/*      */         
/* 1335 */         for (int i = 0; i < Game.iRegroupArmyProvincesSize; i++) {
/* 1336 */           if (Game.getProvince(((Integer)Game.regroupArmyProvinces.get(i)).intValue()).getDrawProvince()) {
/* 1337 */             Game.getProvince(((Integer)Game.regroupArmyProvinces.get(i)).intValue()).drawLandProvince(oSB);
/*      */           }
/*      */         } 
/*      */       } 
/* 1341 */     } catch (Exception ex) {
/* 1342 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static final void drawProvinces_Standard_InvasionArmy(SpriteBatch oSB) {
/* 1347 */     if (Game.invasionArmyMode) {
/*      */       try {
/* 1349 */         if (Game.player.playerData.invasion.invasionsSize > 0) {
/* 1350 */           oSB.setColor(new Color(1.0F, 1.0F, 1.0F, Game.settingsManager.PROVINCE_ALPHA / 2.0F + Game.selectedProvinces_Animation_Data.fAlpha / 255.0F));
/*      */           
/* 1352 */           for (int i = 0; i < Game.player.playerData.invasion.invasionsSize; i++) {
/* 1353 */             for (int j = 0, jSize = ((ArmyInvasion)Game.player.playerData.invasion.invasions.get(i)).lProvinces.size(); j < jSize; j++) {
/* 1354 */               if (Game.getProvince(((Integer)((ArmyInvasion)Game.player.playerData.invasion.invasions.get(i)).lProvinces.get(j)).intValue()).getDrawProvince()) {
/* 1355 */                 Game.getProvince(((Integer)((ArmyInvasion)Game.player.playerData.invasion.invasions.get(i)).lProvinces.get(j)).intValue()).drawLandProvince(oSB);
/*      */               }
/*      */             } 
/*      */           } 
/*      */         } 
/* 1360 */       } catch (Exception ex) {
/* 1361 */         CFG.exceptionStack(ex);
/*      */       } 
/*      */       
/*      */       try {
/* 1365 */         oSB.setColor(new Color(1.0F, 1.0F, 1.0F, Game.settingsManager.PROVINCE_ALPHA + Game.selectedProvinces_Animation_Data.fAlpha / 255.0F));
/*      */         
/* 1367 */         for (int i = 0; i < Game.invasionArmyProvincesSize; i++) {
/* 1368 */           if (Game.getProvince(((Integer)Game.invasionArmyProvinces.get(i)).intValue()).getDrawProvince()) {
/* 1369 */             Game.getProvince(((Integer)Game.invasionArmyProvinces.get(i)).intValue()).drawLandProvince(oSB);
/*      */           }
/*      */         } 
/* 1372 */       } catch (Exception ex) {
/* 1373 */         CFG.exceptionStack(ex);
/*      */       } 
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final float getLandProvinces_Alpha() {
/* 1381 */     return getProvinceAlpha() * MapModeManager.fAlphaAnimation;
/*      */   }
/*      */   public static final void drawProvinces_Standard_LandProvinces(SpriteBatch oSB, float fProvinceAlpha) {
/*      */     int i;
/* 1385 */     for (i = 0; i < Game.NUM_OF_PROVINCES_IN_VIEW; i++) {
/* 1386 */       if (Game.getProvince(Game.getProvinceInViewID(i)).getCivID() != 0) {
/* 1387 */         Game.getProvince(Game.getProvinceInViewID(i)).drawLandProvince(oSB, fProvinceAlpha);
/*      */       }
/*      */     } 
/*      */     
/* 1391 */     for (i = 0; i < Game.NUM_OF_EXTRA_PROVINCES_IN_VIEW; i++) {
/* 1392 */       if (Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID() != 0) {
/* 1393 */         Game.getProvince(Game.getExtraProvinceInViewID(i)).drawLandProvince(oSB, fProvinceAlpha);
/*      */       }
/*      */     } 
/*      */   }
/*      */   
/*      */   public static final void drawProvinces_Standard_LandProvinces_InGame(SpriteBatch oSB, float fProvinceAlpha) {
/* 1399 */     if (Game.mapScale.getCurrentScale() >= Game.DRAW_CIV_NAMES_START_DRAWING_MAP_SCALE) {
/* 1400 */       int i; for (i = 0; i < Game.NUM_OF_PROVINCES_IN_VIEW; i++) {
/* 1401 */         if (Game.getProvince(Game.getProvinceInViewID(i)).getCivID() != 0) {
/* 1402 */           (Game.getProvince(Game.getProvinceInViewID(i))).fog_drawLandProvince.drawLandProvinceFog(oSB, fProvinceAlpha);
/*      */         }
/*      */       } 
/*      */       
/* 1406 */       for (i = 0; i < Game.NUM_OF_EXTRA_PROVINCES_IN_VIEW; i++) {
/* 1407 */         if (Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID() != 0) {
/* 1408 */           (Game.getProvince(Game.getExtraProvinceInViewID(i))).fog_drawLandProvince.drawLandProvinceFog(oSB, fProvinceAlpha);
/*      */         }
/*      */       } 
/*      */     } else {
/*      */       
/* 1413 */       drawProvinces_Standard_LandProvinces(oSB, fProvinceAlpha);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void drawProvinces_Standard_LandProvinces_FBO(SpriteBatch oSB) {
/*      */     try {
/* 1433 */       if (FBOProvincesBG.textureProvince_PBG != null) {
/* 1434 */         if (FBOProvincesBG.lastPosX != Game.mapCoords.getPosX() || FBOProvincesBG.lastPosY != Game.mapCoords.getPosY()) {
/*      */ 
/*      */ 
/*      */           
/* 1438 */           FBOProvincesBG.disposeProvincesTexture();
/* 1439 */           FBOProvincesBG.disposeProvincesFBO();
/*      */           
/* 1441 */           drawProvinces_Standard_LandProvinces_InGame(oSB, getLandProvinces_Alpha());
/*      */         } 
/*      */       } else {
/*      */         
/* 1445 */         FBOProvincesBG.updateFBO();
/*      */         
/* 1447 */         if (FBOProvincesBG.fboNumToGenerate_PB >= GameValues.value.FBO_NUM_TO_GENERATE_PB) {
/* 1448 */           FBOProvincesBG.fboNumToGenerate_PB = 0;
/*      */           
/* 1450 */           oSB.end();
/*      */           
/* 1452 */           FBOProvincesBG.disposeProvincesFBO();
/* 1453 */           FBOProvincesBG.disposeProvincesTexture();
/*      */           
/* 1455 */           FBOProvincesBG.fboProvince_PBG = new FrameBuffer(Pixmap.Format.RGBA8888, CFG.GAME_WIDTH, CFG.GAME_HEIGHT, false);
/*      */           
/* 1457 */           FBOProvincesBG.textureProvince_PBG = new Texture(CFG.GAME_WIDTH, CFG.GAME_HEIGHT, Pixmap.Format.RGBA8888);
/*      */           
/* 1459 */           FBOProvincesBG.fboProvince_PBG.begin();
/* 1460 */           oSB.begin();
/*      */           
/* 1462 */           drawProvinces_Standard_LandProvinces_InGame(oSB, 1.0F);
/*      */           
/* 1464 */           oSB.end();
/* 1465 */           FBOProvincesBG.fboProvince_PBG.end();
/*      */           
/* 1467 */           FBOProvincesBG.textureProvince_PBG = (Texture)FBOProvincesBG.fboProvince_PBG.getColorBufferTexture();
/*      */           
/* 1469 */           FBOProvincesBG.fboPosX = Game.mapCoords.getPosX();
/* 1470 */           FBOProvincesBG.fboPosY = Game.mapCoords.getPosY();
/*      */           
/* 1472 */           oSB.begin();
/*      */           
/* 1474 */           if (FBOProvincesBG.textureProvince_PBG != null);
/*      */         
/*      */         }
/*      */         else {
/*      */           
/* 1479 */           drawProvinces_Standard_LandProvinces_InGame(oSB, getLandProvinces_Alpha());
/*      */         } 
/*      */       } 
/* 1482 */     } catch (Exception ex) {
/* 1483 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/* 1489 */   public static Color PROVINCE_DIPLOMACY_NEUTRAL = new Color(0.8235294F, 0.8235294F, 0.78431374F, 1.0F);
/* 1490 */   public static Color PROVINCE_DIPLOMACY_NEUTRAL_GREEN = new Color(0.9019608F, 0.9019608F, 0.8235294F, 1.0F);
/*      */   
/* 1492 */   public static Color PROVINCE_DIPLOMACY_RED = new Color(0.92941177F, 0.627451F, 0.5882353F, 1.0F);
/* 1493 */   public static Color PROVINCE_DIPLOMACY_RED2 = new Color(0.627451F, 0.19607843F, 0.19607843F, 1.0F);
/* 1494 */   public static Color PROVINCE_DIPLOMACY_GREEN = new Color(0.5176471F, 0.74509805F, 0.43137255F, 1.0F);
/* 1495 */   public static Color PROVINCE_DIPLOMACY_GREEN2 = new Color(0.0F, 0.4F, 0.0F, 1.0F);
/*      */   
/* 1497 */   public static Color PROVINCE_DIPLOMACY_ALLIANCE = new Color(0.0F, 0.627451F, 0.92156863F, 1.0F);
/* 1498 */   public static Color PROVINCE_DIPLOMACY_AT_WAR = new Color(0.8039216F, 0.0F, 0.0F, 1.0F);
/* 1499 */   public static Color PROVINCE_DIPLOMACY_VASSAL = new Color(0.21568628F, 0.9529412F, 0.8745098F, 1.0F);
/* 1500 */   public static Color PROVINCE_DIPLOMACY_PACT = new Color(0.8F, 0.8F, 0.0F, 1.0F);
/* 1501 */   public static Color PROVINCE_DIPLOMACY_INDEPENDENCE = new Color(0.74509805F, 0.23529412F, 0.627451F, 1.0F);
/* 1502 */   public static Color PROVINCE_DIPLOMACY_INDEPENDENCE2 = new Color(0.5882353F, 0.15686275F, 0.47058824F, 1.0F);
/* 1503 */   public static Color PROVINCE_DIPLOMACY_MILITARY_ACCESS = new Color(0.08627451F, 0.08627451F, 0.5411765F, 1.0F);
/* 1504 */   public static Color PROVINCE_DIPLOMACY_DEFENSIVE_PACT = new Color(0.5019608F, 0.23921569F, 0.7490196F, 1.0F);
/* 1505 */   public static Color PROVINCE_DIPLOMACY_TRUCE = new Color(0.92156863F, 0.92156863F, 0.92156863F, 1.0F);
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void drawProvinces_Diplomacy(SpriteBatch oSB) {
/* 1510 */     float fProvinceAlpha2 = getProvinceAlpha() * MapModeManager.fAlphaAnimation;
/*      */     
/* 1512 */     if (InGame.ONLY_MAP_MODE) {
/* 1513 */       int i; for (i = 0; i < Game.NUM_OF_PROVINCES_IN_VIEW; i++) {
/* 1514 */         if (Game.getCiv(Game.getProvince(Game.getProvinceInViewID(i)).getCivID()).getPuppetOfCivID() == MapModeManager.diplomacyActiveCivID) {
/* 1515 */           Game.getProvince(Game.getProvinceInViewID(i)).drawLandProvince(oSB, fProvinceAlpha2);
/*      */         }
/*      */       } 
/*      */       
/* 1519 */       for (i = 0; i < Game.NUM_OF_EXTRA_PROVINCES_IN_VIEW; i++) {
/* 1520 */         if (Game.getCiv(Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID()).getPuppetOfCivID() == MapModeManager.diplomacyActiveCivID) {
/* 1521 */           Game.getProvince(Game.getExtraProvinceInViewID(i)).drawLandProvince(oSB, fProvinceAlpha2);
/*      */         }
/*      */       } 
/*      */     } else {
/*      */       
/* 1526 */       drawWastelandProvinces(oSB);
/*      */       int i;
/* 1528 */       for (i = 0; i < Game.NUM_OF_PROVINCES_IN_VIEW; i++) {
/* 1529 */         if (Game.getProvince(Game.getProvinceInViewID(i)).getCivID() > 0) {
/* 1530 */           oSB.setColor(new Color((Game.getProvince(Game.getProvinceInViewID(i))).provinceColor.r, (Game.getProvince(Game.getProvinceInViewID(i))).provinceColor.g, (Game.getProvince(Game.getProvinceInViewID(i))).provinceColor.b, fProvinceAlpha2 * (Game.getProvince(Game.getProvinceInViewID(i))).provinceColor.a));
/* 1531 */           Game.getProvince(Game.getProvinceInViewID(i)).drawLandProvince(oSB);
/*      */         } 
/*      */       } 
/*      */       
/* 1535 */       for (i = 0; i < Game.NUM_OF_EXTRA_PROVINCES_IN_VIEW; i++) {
/* 1536 */         if (Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID() > 0) {
/* 1537 */           oSB.setColor(new Color((Game.getProvince(Game.getExtraProvinceInViewID(i))).provinceColor.r, (Game.getProvince(Game.getExtraProvinceInViewID(i))).provinceColor.g, (Game.getProvince(Game.getExtraProvinceInViewID(i))).provinceColor.b, fProvinceAlpha2 * (Game.getProvince(Game.getExtraProvinceInViewID(i))).provinceColor.a));
/* 1538 */           Game.getProvince(Game.getExtraProvinceInViewID(i)).drawLandProvince(oSB);
/*      */         } 
/*      */       } 
/*      */       
/* 1542 */       drawOccupiedProvinces(oSB);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static final void drawProvinces_Diplomacy_Hover(SpriteBatch oSB) {
/* 1547 */     float fProvinceAlpha = getProvinceAlpha(Colors.PROVINCE_ALPHA_POPULATION) * MapModeManager.fAlphaAnimation;
/* 1548 */     float fProvinceAlpha2 = getProvinceAlpha() * MapModeManager.fAlphaAnimation;
/*      */     
/* 1550 */     drawWastelandProvinces(oSB);
/*      */     int i;
/* 1552 */     for (i = 0; i < Game.NUM_OF_PROVINCES_IN_VIEW; i++) {
/* 1553 */       if (Game.getProvince(Game.getProvinceInViewID(i)).getCivID() > 0) {
/* 1554 */         if (Game.getProvince(Game.getProvinceInViewID(i)).getCivID() == MapModeManager.diplomacyActiveCivID) {
/* 1555 */           oSB.setColor(new Color((Game.getProvince(Game.getProvinceInViewID(i))).provinceColor.r, (Game.getProvince(Game.getProvinceInViewID(i))).provinceColor.g, (Game.getProvince(Game.getProvinceInViewID(i))).provinceColor.b, fProvinceAlpha));
/*      */         } else {
/* 1557 */           oSB.setColor(new Color((Game.getProvince(Game.getProvinceInViewID(i))).provinceColor.r, (Game.getProvince(Game.getProvinceInViewID(i))).provinceColor.g, (Game.getProvince(Game.getProvinceInViewID(i))).provinceColor.b, fProvinceAlpha2 * (Game.getProvince(Game.getProvinceInViewID(i))).provinceColor.a));
/*      */         } 
/* 1559 */         Game.getProvince(Game.getProvinceInViewID(i)).drawLandProvince(oSB);
/*      */       } 
/*      */     } 
/*      */     
/* 1563 */     for (i = 0; i < Game.NUM_OF_EXTRA_PROVINCES_IN_VIEW; i++) {
/* 1564 */       if (Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID() > 0) {
/* 1565 */         if (Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID() == MapModeManager.diplomacyActiveCivID) {
/* 1566 */           oSB.setColor(new Color((Game.getProvince(Game.getExtraProvinceInViewID(i))).provinceColor.r, (Game.getProvince(Game.getExtraProvinceInViewID(i))).provinceColor.g, (Game.getProvince(Game.getExtraProvinceInViewID(i))).provinceColor.b, fProvinceAlpha));
/*      */         } else {
/* 1568 */           oSB.setColor(new Color((Game.getProvince(Game.getExtraProvinceInViewID(i))).provinceColor.r, (Game.getProvince(Game.getExtraProvinceInViewID(i))).provinceColor.g, (Game.getProvince(Game.getExtraProvinceInViewID(i))).provinceColor.b, fProvinceAlpha2 * (Game.getProvince(Game.getExtraProvinceInViewID(i))).provinceColor.a));
/*      */         } 
/*      */         
/* 1571 */         Game.getProvince(Game.getExtraProvinceInViewID(i)).drawLandProvince(oSB);
/*      */       } 
/*      */     } 
/*      */     
/* 1575 */     drawOccupiedProvinces(oSB);
/*      */   }
/*      */   
/*      */   public static final void drawProvinces_DiplomacyRelations(SpriteBatch oSB) {
/* 1579 */     float fProvinceAlpha = getProvinceAlpha() * MapModeManager.fAlphaAnimation;
/* 1580 */     float fProvinceAlpha2 = getProvinceAlpha() * MapModeManager.fAlphaAnimation;
/*      */     
/* 1582 */     drawWastelandProvinces(oSB);
/*      */     
/* 1584 */     int nActiveCivID = InGame_Civ.iActiveCivID;
/*      */     int i;
/* 1586 */     for (i = 0; i < Game.NUM_OF_PROVINCES_IN_VIEW; i++) {
/* 1587 */       if (Game.getProvince(Game.getProvinceInViewID(i)).getCivID() > 0) {
/* 1588 */         if (Game.getProvince(Game.getProvinceInViewID(i)).getCivID() == nActiveCivID) {
/* 1589 */           oSB.setColor(Game.getCiv(Game.getProvince(Game.getProvinceInViewID(i)).getCivID()).getColor(fProvinceAlpha));
/*      */         }
/* 1591 */         else if (DiplomacyManager.isAtWar(nActiveCivID, Game.getProvince(Game.getProvinceInViewID(i)).getCivID())) {
/* 1592 */           oSB.setColor(new Color(PROVINCE_DIPLOMACY_AT_WAR.r, PROVINCE_DIPLOMACY_AT_WAR.g, PROVINCE_DIPLOMACY_AT_WAR.b, fProvinceAlpha));
/*      */         
/*      */         }
/*      */         else {
/*      */           
/* 1597 */           int tempRelation = (int)(Game.getCiv(nActiveCivID)).diplomacy.getRelation(Game.getProvince(Game.getProvinceInViewID(i)).getCivID());
/*      */           
/* 1599 */           if (tempRelation == 0) {
/* 1600 */             oSB.setColor(new Color(PROVINCE_DIPLOMACY_NEUTRAL_GREEN.r, PROVINCE_DIPLOMACY_NEUTRAL_GREEN.g, PROVINCE_DIPLOMACY_NEUTRAL_GREEN.b, fProvinceAlpha2 / 3.0F));
/*      */           }
/* 1602 */           else if (tempRelation > 0) {
/* 1603 */             oSB.setColor(CFG.getColorStep(PROVINCE_DIPLOMACY_GREEN, PROVINCE_DIPLOMACY_GREEN2, tempRelation, (int)GameValues.diplomacy.DIPLOMACY_RELATIONS_MAX, fProvinceAlpha2));
/*      */           } else {
/*      */             
/* 1606 */             oSB.setColor(CFG.getColorStep(PROVINCE_DIPLOMACY_RED, PROVINCE_DIPLOMACY_RED2, -tempRelation, (int)-GameValues.diplomacy.DIPLOMACY_RELATIONS_MIN, fProvinceAlpha2));
/*      */           } 
/*      */         } 
/*      */         
/* 1610 */         Game.getProvince(Game.getProvinceInViewID(i)).drawLandProvince(oSB);
/*      */       } 
/*      */     } 
/*      */     
/* 1614 */     for (i = 0; i < Game.NUM_OF_EXTRA_PROVINCES_IN_VIEW; i++) {
/* 1615 */       if (Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID() > 0) {
/* 1616 */         if (Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID() == nActiveCivID) {
/* 1617 */           oSB.setColor(Game.getCiv(Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID()).getColor(fProvinceAlpha));
/*      */         }
/* 1619 */         else if (DiplomacyManager.isAtWar(nActiveCivID, Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID())) {
/* 1620 */           oSB.setColor(new Color(PROVINCE_DIPLOMACY_AT_WAR.r, PROVINCE_DIPLOMACY_AT_WAR.g, PROVINCE_DIPLOMACY_AT_WAR.b, fProvinceAlpha));
/*      */         
/*      */         }
/*      */         else {
/*      */           
/* 1625 */           int tempRelation = (int)(Game.getCiv(nActiveCivID)).diplomacy.getRelation(Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID());
/*      */           
/* 1627 */           if (tempRelation == 0) {
/* 1628 */             oSB.setColor(new Color(PROVINCE_DIPLOMACY_NEUTRAL_GREEN.r, PROVINCE_DIPLOMACY_NEUTRAL_GREEN.g, PROVINCE_DIPLOMACY_NEUTRAL_GREEN.b, fProvinceAlpha2 / 3.0F));
/*      */           }
/* 1630 */           else if (tempRelation > 0) {
/* 1631 */             oSB.setColor(CFG.getColorStep(PROVINCE_DIPLOMACY_GREEN, PROVINCE_DIPLOMACY_GREEN2, tempRelation, (int)GameValues.diplomacy.DIPLOMACY_RELATIONS_MAX, fProvinceAlpha2));
/*      */           } else {
/*      */             
/* 1634 */             oSB.setColor(CFG.getColorStep(PROVINCE_DIPLOMACY_RED, PROVINCE_DIPLOMACY_RED2, -tempRelation, (int)-GameValues.diplomacy.DIPLOMACY_RELATIONS_MIN, fProvinceAlpha2));
/*      */           } 
/*      */         } 
/*      */         
/* 1638 */         Game.getProvince(Game.getExtraProvinceInViewID(i)).drawLandProvince(oSB);
/*      */       } 
/*      */     } 
/*      */     
/* 1642 */     drawOccupiedProvinces(oSB);
/*      */   }
/*      */   
/*      */   public static final void drawProvinces_DeclareWar(SpriteBatch oSB) {
/* 1646 */     float fProvinceAlpha = getProvinceAlpha() * MapModeManager.fAlphaAnimation;
/* 1647 */     float fProvinceAlphaGray = getProvinceAlpha() * MapModeManager.fAlphaAnimation * 0.4F;
/*      */     
/* 1649 */     drawWastelandProvinces(oSB);
/*      */     int i;
/* 1651 */     for (i = 0; i < Game.NUM_OF_PROVINCES_IN_VIEW; i++) {
/* 1652 */       if (Game.getProvince(Game.getProvinceInViewID(i)).getCivID() > 0) {
/* 1653 */         if (Game.getProvince(Game.getProvinceInViewID(i)).getCivID() == Game.player.iCivID) {
/* 1654 */           oSB.setColor(new Color(MapModeManager.PROVINCE_BLUE2.r, MapModeManager.PROVINCE_BLUE2.g, MapModeManager.PROVINCE_BLUE2.b, fProvinceAlpha));
/*      */         }
/* 1656 */         else if (Game.getProvince(Game.getProvinceInViewID(i)).getCivID() == InGame_DeclareWar.iCivID) {
/* 1657 */           oSB.setColor(new Color(MapModeManager.PROVINCE_RED2.r, MapModeManager.PROVINCE_RED2.g, MapModeManager.PROVINCE_RED2.b, fProvinceAlpha));
/*      */         }
/* 1659 */         else if ((Game.getCiv(Game.getProvince(Game.getProvinceInViewID(i)).getCivID())).warView_IsAggressor) {
/* 1660 */           oSB.setColor(new Color(MapModeManager.PROVINCE_BLUE2_ALLY.r, MapModeManager.PROVINCE_BLUE2_ALLY.g, MapModeManager.PROVINCE_BLUE2_ALLY.b, fProvinceAlpha));
/*      */         }
/* 1662 */         else if ((Game.getCiv(Game.getProvince(Game.getProvinceInViewID(i)).getCivID())).warView_ParticipatesInWar) {
/* 1663 */           oSB.setColor(new Color(MapModeManager.PROVINCE_RED2_ALLY.r, MapModeManager.PROVINCE_RED2_ALLY.g, MapModeManager.PROVINCE_RED2_ALLY.b, fProvinceAlpha));
/*      */         } else {
/*      */           
/* 1666 */           oSB.setColor(new Color(MapModeManager.PROVINCE_GRAY.r, MapModeManager.PROVINCE_GRAY.g, MapModeManager.PROVINCE_GRAY.b, fProvinceAlphaGray));
/*      */         } 
/*      */         
/* 1669 */         Game.getProvince(Game.getProvinceInViewID(i)).drawLandProvince(oSB);
/*      */       } 
/*      */     } 
/*      */     
/* 1673 */     for (i = 0; i < Game.NUM_OF_EXTRA_PROVINCES_IN_VIEW; i++) {
/* 1674 */       if (Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID() > 0) {
/* 1675 */         if (Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID() == Game.player.iCivID) {
/* 1676 */           oSB.setColor(new Color(MapModeManager.PROVINCE_BLUE2.r, MapModeManager.PROVINCE_BLUE2.g, MapModeManager.PROVINCE_BLUE2.b, fProvinceAlpha));
/*      */         }
/* 1678 */         else if (Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID() == InGame_DeclareWar.iCivID) {
/* 1679 */           oSB.setColor(new Color(MapModeManager.PROVINCE_RED2.r, MapModeManager.PROVINCE_RED2.g, MapModeManager.PROVINCE_RED2.b, fProvinceAlpha));
/*      */         }
/* 1681 */         else if ((Game.getCiv(Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID())).warView_IsAggressor) {
/* 1682 */           oSB.setColor(new Color(MapModeManager.PROVINCE_BLUE2_ALLY.r, MapModeManager.PROVINCE_BLUE2_ALLY.g, MapModeManager.PROVINCE_BLUE2_ALLY.b, fProvinceAlpha));
/*      */         }
/* 1684 */         else if ((Game.getCiv(Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID())).warView_ParticipatesInWar) {
/* 1685 */           oSB.setColor(new Color(MapModeManager.PROVINCE_RED2_ALLY.r, MapModeManager.PROVINCE_RED2_ALLY.g, MapModeManager.PROVINCE_RED2_ALLY.b, fProvinceAlpha));
/*      */         } else {
/*      */           
/* 1688 */           oSB.setColor(new Color(MapModeManager.PROVINCE_GRAY.r, MapModeManager.PROVINCE_GRAY.g, MapModeManager.PROVINCE_GRAY.b, fProvinceAlphaGray));
/*      */         } 
/*      */         
/* 1691 */         Game.getProvince(Game.getExtraProvinceInViewID(i)).drawLandProvinceExtra(oSB);
/*      */       } 
/*      */     } 
/*      */     
/* 1695 */     drawOccupiedProvinces(oSB);
/*      */   }
/*      */   
/*      */   public static final void drawProvinces_CurrentWars(SpriteBatch oSB) {
/* 1699 */     float fProvinceAlpha = getProvinceAlpha() * MapModeManager.fAlphaAnimation;
/* 1700 */     float fProvinceAlphaGray = getProvinceAlpha() * MapModeManager.fAlphaAnimation * 0.4F;
/*      */     
/* 1702 */     drawWastelandProvinces(oSB);
/*      */     int i;
/* 1704 */     for (i = 0; i < Game.NUM_OF_PROVINCES_IN_VIEW; i++) {
/* 1705 */       if (Game.getProvince(Game.getProvinceInViewID(i)).getCivID() > 0) {
/* 1706 */         if (Game.getProvince(Game.getProvinceInViewID(i)).getCivID() == Game.player.iCivID) {
/* 1707 */           oSB.setColor(new Color(MapModeManager.PROVINCE_BLUE2.r, MapModeManager.PROVINCE_BLUE2.g, MapModeManager.PROVINCE_BLUE2.b, fProvinceAlpha));
/*      */         }
/* 1709 */         else if ((Game.getCiv(Game.getProvince(Game.getProvinceInViewID(i)).getCivID())).diplomacy.isAtWar()) {
/* 1710 */           oSB.setColor(new Color(MapModeManager.PROVINCE_RED2.r, MapModeManager.PROVINCE_RED2.g, MapModeManager.PROVINCE_RED2.b, fProvinceAlpha));
/*      */         } else {
/*      */           
/* 1713 */           oSB.setColor(new Color(MapModeManager.PROVINCE_GRAY.r, MapModeManager.PROVINCE_GRAY.g, MapModeManager.PROVINCE_GRAY.b, fProvinceAlphaGray));
/*      */         } 
/*      */         
/* 1716 */         Game.getProvince(Game.getProvinceInViewID(i)).drawLandProvince(oSB);
/*      */       } 
/*      */     } 
/*      */     
/* 1720 */     for (i = 0; i < Game.NUM_OF_EXTRA_PROVINCES_IN_VIEW; i++) {
/* 1721 */       if (Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID() > 0) {
/* 1722 */         if (Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID() == Game.player.iCivID) {
/* 1723 */           oSB.setColor(new Color(MapModeManager.PROVINCE_BLUE2.r, MapModeManager.PROVINCE_BLUE2.g, MapModeManager.PROVINCE_BLUE2.b, fProvinceAlpha));
/*      */         }
/* 1725 */         else if ((Game.getCiv(Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID())).diplomacy.isAtWar()) {
/* 1726 */           oSB.setColor(new Color(MapModeManager.PROVINCE_RED2.r, MapModeManager.PROVINCE_RED2.g, MapModeManager.PROVINCE_RED2.b, fProvinceAlpha));
/*      */         } else {
/*      */           
/* 1729 */           oSB.setColor(new Color(MapModeManager.PROVINCE_GRAY.r, MapModeManager.PROVINCE_GRAY.g, MapModeManager.PROVINCE_GRAY.b, fProvinceAlphaGray));
/*      */         } 
/*      */         
/* 1732 */         Game.getProvince(Game.getExtraProvinceInViewID(i)).drawLandProvinceExtra(oSB);
/*      */       } 
/*      */     } 
/*      */     
/* 1736 */     drawOccupiedProvinces(oSB);
/*      */   }
/*      */   
/*      */   public static final void drawProvinces_Alliances(SpriteBatch oSB) {
/* 1740 */     float fProvinceAlpha = getProvinceAlpha() * MapModeManager.fAlphaAnimation;
/* 1741 */     float fProvinceAlphaGray = getProvinceAlpha() * MapModeManager.fAlphaAnimation * 0.4F;
/*      */     
/* 1743 */     drawWastelandProvinces(oSB);
/*      */     int i;
/* 1745 */     for (i = 0; i < Game.NUM_OF_PROVINCES_IN_VIEW; i++) {
/* 1746 */       if (Game.getProvince(Game.getProvinceInViewID(i)).getCivID() > 0) {
/* 1747 */         if (Game.getProvince(Game.getProvinceInViewID(i)).getCivID() == Game.player.iCivID) {
/* 1748 */           oSB.setColor(new Color(MapModeManager.PROVINCE_BLUE2.r, MapModeManager.PROVINCE_BLUE2.g, MapModeManager.PROVINCE_BLUE2.b, fProvinceAlpha));
/*      */         }
/* 1750 */         else if (!(Game.getCiv(Game.getProvince(Game.getProvinceInViewID(i)).getCivID())).diplomacy.alliance.isEmpty()) {
/* 1751 */           oSB.setColor(new Color(DiplomacyManager.COLOR_ALLIANCE.r, DiplomacyManager.COLOR_ALLIANCE.g, DiplomacyManager.COLOR_ALLIANCE.b, fProvinceAlpha));
/*      */         } else {
/*      */           
/* 1754 */           oSB.setColor(new Color(MapModeManager.PROVINCE_GRAY.r, MapModeManager.PROVINCE_GRAY.g, MapModeManager.PROVINCE_GRAY.b, fProvinceAlphaGray));
/*      */         } 
/*      */         
/* 1757 */         Game.getProvince(Game.getProvinceInViewID(i)).drawLandProvince(oSB);
/*      */       } 
/*      */     } 
/*      */     
/* 1761 */     for (i = 0; i < Game.NUM_OF_EXTRA_PROVINCES_IN_VIEW; i++) {
/* 1762 */       if (Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID() > 0) {
/* 1763 */         if (Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID() == Game.player.iCivID) {
/* 1764 */           oSB.setColor(new Color(MapModeManager.PROVINCE_BLUE2.r, MapModeManager.PROVINCE_BLUE2.g, MapModeManager.PROVINCE_BLUE2.b, fProvinceAlpha));
/*      */         }
/* 1766 */         else if (!(Game.getCiv(Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID())).diplomacy.alliance.isEmpty()) {
/* 1767 */           oSB.setColor(new Color(DiplomacyManager.COLOR_ALLIANCE.r, DiplomacyManager.COLOR_ALLIANCE.g, DiplomacyManager.COLOR_ALLIANCE.b, fProvinceAlpha));
/*      */         } else {
/*      */           
/* 1770 */           oSB.setColor(new Color(MapModeManager.PROVINCE_GRAY.r, MapModeManager.PROVINCE_GRAY.g, MapModeManager.PROVINCE_GRAY.b, fProvinceAlphaGray));
/*      */         } 
/*      */         
/* 1773 */         Game.getProvince(Game.getExtraProvinceInViewID(i)).drawLandProvinceExtra(oSB);
/*      */       } 
/*      */     } 
/*      */     
/* 1777 */     drawOccupiedProvinces(oSB);
/*      */   }
/*      */   
/*      */   public static final void drawProvinces_DefensivePacts(SpriteBatch oSB) {
/* 1781 */     float fProvinceAlpha = getProvinceAlpha() * MapModeManager.fAlphaAnimation;
/* 1782 */     float fProvinceAlphaGray = getProvinceAlpha() * MapModeManager.fAlphaAnimation * 0.4F;
/*      */     
/* 1784 */     drawWastelandProvinces(oSB);
/*      */     int i;
/* 1786 */     for (i = 0; i < Game.NUM_OF_PROVINCES_IN_VIEW; i++) {
/* 1787 */       if (Game.getProvince(Game.getProvinceInViewID(i)).getCivID() > 0) {
/* 1788 */         if (Game.getProvince(Game.getProvinceInViewID(i)).getCivID() == Game.player.iCivID) {
/* 1789 */           oSB.setColor(new Color(MapModeManager.PROVINCE_BLUE2.r, MapModeManager.PROVINCE_BLUE2.g, MapModeManager.PROVINCE_BLUE2.b, fProvinceAlpha));
/*      */         }
/* 1791 */         else if (!(Game.getCiv(Game.getProvince(Game.getProvinceInViewID(i)).getCivID())).diplomacy.defensivePact.isEmpty()) {
/* 1792 */           oSB.setColor(new Color(DiplomacyManager.COLOR_DEFENSIVE_PACT.r, DiplomacyManager.COLOR_DEFENSIVE_PACT.g, DiplomacyManager.COLOR_DEFENSIVE_PACT.b, fProvinceAlpha));
/*      */         } else {
/*      */           
/* 1795 */           oSB.setColor(new Color(MapModeManager.PROVINCE_GRAY.r, MapModeManager.PROVINCE_GRAY.g, MapModeManager.PROVINCE_GRAY.b, fProvinceAlphaGray));
/*      */         } 
/*      */         
/* 1798 */         Game.getProvince(Game.getProvinceInViewID(i)).drawLandProvince(oSB);
/*      */       } 
/*      */     } 
/*      */     
/* 1802 */     for (i = 0; i < Game.NUM_OF_EXTRA_PROVINCES_IN_VIEW; i++) {
/* 1803 */       if (Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID() > 0) {
/* 1804 */         if (Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID() == Game.player.iCivID) {
/* 1805 */           oSB.setColor(new Color(MapModeManager.PROVINCE_BLUE2.r, MapModeManager.PROVINCE_BLUE2.g, MapModeManager.PROVINCE_BLUE2.b, fProvinceAlpha));
/*      */         }
/* 1807 */         else if (!(Game.getCiv(Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID())).diplomacy.defensivePact.isEmpty()) {
/* 1808 */           oSB.setColor(new Color(DiplomacyManager.COLOR_DEFENSIVE_PACT.r, DiplomacyManager.COLOR_DEFENSIVE_PACT.g, DiplomacyManager.COLOR_DEFENSIVE_PACT.b, fProvinceAlpha));
/*      */         } else {
/*      */           
/* 1811 */           oSB.setColor(new Color(MapModeManager.PROVINCE_GRAY.r, MapModeManager.PROVINCE_GRAY.g, MapModeManager.PROVINCE_GRAY.b, fProvinceAlphaGray));
/*      */         } 
/*      */         
/* 1814 */         Game.getProvince(Game.getExtraProvinceInViewID(i)).drawLandProvinceExtra(oSB);
/*      */       } 
/*      */     } 
/*      */     
/* 1818 */     drawOccupiedProvinces(oSB);
/*      */   }
/*      */   
/*      */   public static final void drawProvinces_NonAggressionPacts(SpriteBatch oSB) {
/* 1822 */     float fProvinceAlpha = getProvinceAlpha() * MapModeManager.fAlphaAnimation;
/* 1823 */     float fProvinceAlphaGray = getProvinceAlpha() * MapModeManager.fAlphaAnimation * 0.4F;
/*      */     
/* 1825 */     drawWastelandProvinces(oSB);
/*      */     int i;
/* 1827 */     for (i = 0; i < Game.NUM_OF_PROVINCES_IN_VIEW; i++) {
/* 1828 */       if (Game.getProvince(Game.getProvinceInViewID(i)).getCivID() > 0) {
/* 1829 */         if (Game.getProvince(Game.getProvinceInViewID(i)).getCivID() == Game.player.iCivID) {
/* 1830 */           oSB.setColor(new Color(MapModeManager.PROVINCE_BLUE2.r, MapModeManager.PROVINCE_BLUE2.g, MapModeManager.PROVINCE_BLUE2.b, fProvinceAlpha));
/*      */         }
/* 1832 */         else if (!(Game.getCiv(Game.getProvince(Game.getProvinceInViewID(i)).getCivID())).diplomacy.nonAggressionPact.isEmpty()) {
/* 1833 */           oSB.setColor(new Color(DiplomacyManager.COLOR_NON_AGGRESSION_PACT.r, DiplomacyManager.COLOR_NON_AGGRESSION_PACT.g, DiplomacyManager.COLOR_NON_AGGRESSION_PACT.b, fProvinceAlpha));
/*      */         } else {
/*      */           
/* 1836 */           oSB.setColor(new Color(MapModeManager.PROVINCE_GRAY.r, MapModeManager.PROVINCE_GRAY.g, MapModeManager.PROVINCE_GRAY.b, fProvinceAlphaGray));
/*      */         } 
/*      */         
/* 1839 */         Game.getProvince(Game.getProvinceInViewID(i)).drawLandProvince(oSB);
/*      */       } 
/*      */     } 
/*      */     
/* 1843 */     for (i = 0; i < Game.NUM_OF_EXTRA_PROVINCES_IN_VIEW; i++) {
/* 1844 */       if (Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID() > 0) {
/* 1845 */         if (Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID() == Game.player.iCivID) {
/* 1846 */           oSB.setColor(new Color(MapModeManager.PROVINCE_BLUE2.r, MapModeManager.PROVINCE_BLUE2.g, MapModeManager.PROVINCE_BLUE2.b, fProvinceAlpha));
/*      */         }
/* 1848 */         else if (!(Game.getCiv(Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID())).diplomacy.nonAggressionPact.isEmpty()) {
/* 1849 */           oSB.setColor(new Color(DiplomacyManager.COLOR_NON_AGGRESSION_PACT.r, DiplomacyManager.COLOR_NON_AGGRESSION_PACT.g, DiplomacyManager.COLOR_NON_AGGRESSION_PACT.b, fProvinceAlpha));
/*      */         } else {
/*      */           
/* 1852 */           oSB.setColor(new Color(MapModeManager.PROVINCE_GRAY.r, MapModeManager.PROVINCE_GRAY.g, MapModeManager.PROVINCE_GRAY.b, fProvinceAlphaGray));
/*      */         } 
/*      */         
/* 1855 */         Game.getProvince(Game.getExtraProvinceInViewID(i)).drawLandProvinceExtra(oSB);
/*      */       } 
/*      */     } 
/*      */     
/* 1859 */     drawOccupiedProvinces(oSB);
/*      */   }
/*      */   
/*      */   public static final void drawProvinces_Nuke(SpriteBatch oSB) {
/* 1863 */     float fProvinceAlpha = getProvinceAlpha() * MapModeManager.fAlphaAnimation;
/* 1864 */     float fProvinceAlphaGray = getProvinceAlpha() * MapModeManager.fAlphaAnimation * 0.4F;
/*      */     
/* 1866 */     drawWastelandProvinces(oSB);
/*      */     int i;
/* 1868 */     for (i = 0; i < Game.NUM_OF_PROVINCES_IN_VIEW; i++) {
/* 1869 */       if (Game.getProvince(Game.getProvinceInViewID(i)).getCivID() > 0) {
/* 1870 */         if (Game.getProvince(Game.getProvinceInViewID(i)).getCivID() == Game.player.iCivID) {
/* 1871 */           oSB.setColor(new Color(MapModeManager.PROVINCE_BLUE2.r, MapModeManager.PROVINCE_BLUE2.g, MapModeManager.PROVINCE_BLUE2.b, fProvinceAlpha));
/*      */         }
/* 1873 */         else if (DiplomacyManager.isAtWar(Game.player.iCivID, Game.getProvince(Game.getProvinceInViewID(i)).getCivID())) {
/* 1874 */           oSB.setColor(Game.getCiv(Game.getProvince(Game.getProvinceInViewID(i)).getCivID()).getColor(fProvinceAlpha));
/*      */         } else {
/*      */           
/* 1877 */           oSB.setColor(new Color(MapModeManager.PROVINCE_GRAY.r, MapModeManager.PROVINCE_GRAY.g, MapModeManager.PROVINCE_GRAY.b, fProvinceAlphaGray));
/*      */         } 
/*      */         
/* 1880 */         Game.getProvince(Game.getProvinceInViewID(i)).drawLandProvince(oSB);
/*      */       } 
/*      */     } 
/*      */     
/* 1884 */     for (i = 0; i < Game.NUM_OF_EXTRA_PROVINCES_IN_VIEW; i++) {
/* 1885 */       if (Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID() > 0) {
/* 1886 */         if (Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID() == Game.player.iCivID) {
/* 1887 */           oSB.setColor(new Color(MapModeManager.PROVINCE_BLUE2.r, MapModeManager.PROVINCE_BLUE2.g, MapModeManager.PROVINCE_BLUE2.b, fProvinceAlpha));
/*      */         }
/* 1889 */         else if (DiplomacyManager.isAtWar(Game.player.iCivID, Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID())) {
/* 1890 */           oSB.setColor(Game.getCiv(Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID()).getColor(fProvinceAlpha));
/*      */         } else {
/*      */           
/* 1893 */           oSB.setColor(new Color(MapModeManager.PROVINCE_GRAY.r, MapModeManager.PROVINCE_GRAY.g, MapModeManager.PROVINCE_GRAY.b, fProvinceAlphaGray));
/*      */         } 
/*      */         
/* 1896 */         Game.getProvince(Game.getExtraProvinceInViewID(i)).drawLandProvinceExtra(oSB);
/*      */       } 
/*      */     } 
/*      */     
/* 1900 */     drawOccupiedProvinces(oSB);
/*      */   }
/*      */   
/*      */   public static final void drawProvinces_Colonize(SpriteBatch oSB) {
/* 1904 */     float fProvinceAlpha = getProvinceAlpha() * MapModeManager.fAlphaAnimation;
/* 1905 */     float fProvinceAlphaGray = getProvinceAlpha() * MapModeManager.fAlphaAnimation * 0.4F;
/*      */     
/* 1907 */     drawWastelandProvinces(oSB);
/*      */     
/* 1909 */     if ((Game.getCiv(Game.player.iCivID)).fGold < GameValues.colonization.ALLOW_COLONIZATION_BY_SPENDING_GOLD_COST) {
/* 1910 */       int i; for (i = 0; i < Game.NUM_OF_PROVINCES_IN_VIEW; i++) {
/* 1911 */         if (Game.getProvince(Game.getProvinceInViewID(i)).getWasteland() < 0) {
/* 1912 */           if (Game.getProvince(Game.getProvinceInViewID(i)).getCivID() > 0) {
/* 1913 */             oSB.setColor(Game.getCiv(Game.getProvince(Game.getProvinceInViewID(i)).getCivID()).getColor(fProvinceAlpha));
/*      */           } else {
/*      */             
/* 1916 */             oSB.setColor(new Color(MapModeManager.PROVINCE_RED2.r, MapModeManager.PROVINCE_RED2.g, MapModeManager.PROVINCE_RED2.b, fProvinceAlphaGray));
/*      */           } 
/*      */           
/* 1919 */           Game.getProvince(Game.getProvinceInViewID(i)).drawLandProvince(oSB);
/*      */         } 
/*      */       } 
/*      */       
/* 1923 */       for (i = 0; i < Game.NUM_OF_EXTRA_PROVINCES_IN_VIEW; i++) {
/* 1924 */         if (Game.getProvince(Game.getExtraProvinceInViewID(i)).getWasteland() < 0) {
/* 1925 */           if (Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID() > 0) {
/* 1926 */             oSB.setColor(Game.getCiv(Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID()).getColor(fProvinceAlpha));
/*      */           } else {
/*      */             
/* 1929 */             oSB.setColor(new Color(MapModeManager.PROVINCE_RED2.r, MapModeManager.PROVINCE_RED2.g, MapModeManager.PROVINCE_RED2.b, fProvinceAlphaGray));
/*      */           } 
/*      */           
/* 1932 */           Game.getProvince(Game.getExtraProvinceInViewID(i)).drawLandProvinceExtra(oSB);
/*      */         } 
/*      */       } 
/*      */     } else {
/*      */       int i;
/* 1937 */       for (i = 0; i < Game.NUM_OF_PROVINCES_IN_VIEW; i++) {
/* 1938 */         if (Game.getProvince(Game.getProvinceInViewID(i)).getWasteland() < 0) {
/* 1939 */           if (Game.getProvince(Game.getProvinceInViewID(i)).getCivID() > 0) {
/* 1940 */             oSB.setColor(Game.getCiv(Game.getProvince(Game.getProvinceInViewID(i)).getCivID()).getColor(fProvinceAlpha));
/*      */           } else {
/*      */             
/* 1943 */             oSB.setColor(new Color(MapModeManager.PROVINCE_GREEN.r, MapModeManager.PROVINCE_GREEN.g, MapModeManager.PROVINCE_GREEN.b, fProvinceAlphaGray));
/*      */           } 
/*      */           
/* 1946 */           Game.getProvince(Game.getProvinceInViewID(i)).drawLandProvince(oSB);
/*      */         } 
/*      */       } 
/*      */       
/* 1950 */       for (i = 0; i < Game.NUM_OF_EXTRA_PROVINCES_IN_VIEW; i++) {
/* 1951 */         if (Game.getProvince(Game.getExtraProvinceInViewID(i)).getWasteland() < 0) {
/* 1952 */           if (Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID() > 0) {
/* 1953 */             oSB.setColor(Game.getCiv(Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID()).getColor(fProvinceAlpha));
/*      */           } else {
/*      */             
/* 1956 */             oSB.setColor(new Color(MapModeManager.PROVINCE_GREEN.r, MapModeManager.PROVINCE_GREEN.g, MapModeManager.PROVINCE_GREEN.b, fProvinceAlphaGray));
/*      */           } 
/*      */           
/* 1959 */           Game.getProvince(Game.getExtraProvinceInViewID(i)).drawLandProvinceExtra(oSB);
/*      */         } 
/*      */       } 
/*      */     } 
/*      */ 
/*      */     
/* 1965 */     drawOccupiedProvinces(oSB);
/*      */   }
/*      */   
/*      */   public static final void drawProvinces_FormCiv(SpriteBatch oSB) {
/* 1969 */     float fProvinceAlpha = getProvinceAlpha() * MapModeManager.fAlphaAnimation;
/* 1970 */     float fProvinceAlphaGray = getProvinceAlpha() * MapModeManager.fAlphaAnimation * 0.6F;
/*      */     
/* 1972 */     drawWastelandProvinces(oSB);
/*      */     
/*      */     try {
/* 1975 */       if (InGame_FormCiv.formCivID >= 0 && Game.player.formableCivs.size() > InGame_FormCiv.formCivID) {
/* 1976 */         int i; for (i = 0; i < Game.NUM_OF_PROVINCES_IN_VIEW; i++) {
/* 1977 */           if (Game.getProvince(Game.getProvinceInViewID(i)).getCivID() > 0) {
/* 1978 */             if ((Game.getProvince(Game.getProvinceInViewID(i))).drawInMapMode) {
/* 1979 */               if (Game.getProvince(Game.getProvinceInViewID(i)).getCivID() == Game.player.iCivID) {
/* 1980 */                 Game.getProvince(Game.getProvinceInViewID(i)).setProvinceColor(oSB, fProvinceAlpha);
/*      */               } else {
/*      */                 
/* 1983 */                 oSB.setColor(new Color(MapModeManager.PROVINCE_RED2.r, MapModeManager.PROVINCE_RED2.g, MapModeManager.PROVINCE_RED2.b, fProvinceAlphaGray));
/*      */               }
/*      */             
/* 1986 */             } else if (Game.getProvince(Game.getProvinceInViewID(i)).getCivID() == Game.player.iCivID) {
/* 1987 */               Game.getProvince(Game.getProvinceInViewID(i)).setProvinceColor(oSB, fProvinceAlphaGray);
/*      */             } else {
/*      */               
/* 1990 */               oSB.setColor(new Color(MapModeManager.PROVINCE_GRAY.r, MapModeManager.PROVINCE_GRAY.g, MapModeManager.PROVINCE_GRAY.b, fProvinceAlphaGray));
/*      */             } 
/*      */             
/* 1993 */             Game.getProvince(Game.getProvinceInViewID(i)).drawLandProvince(oSB);
/*      */           } 
/*      */         } 
/*      */         
/* 1997 */         for (i = 0; i < Game.NUM_OF_EXTRA_PROVINCES_IN_VIEW; i++) {
/* 1998 */           if (Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID() > 0) {
/* 1999 */             if ((Game.getProvince(Game.getExtraProvinceInViewID(i))).drawInMapMode) {
/* 2000 */               if (Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID() == Game.player.iCivID) {
/* 2001 */                 Game.getProvince(Game.getExtraProvinceInViewID(i)).setProvinceColor(oSB, fProvinceAlpha);
/*      */               } else {
/*      */                 
/* 2004 */                 oSB.setColor(new Color(MapModeManager.PROVINCE_RED2.r, MapModeManager.PROVINCE_RED2.g, MapModeManager.PROVINCE_RED2.b, fProvinceAlphaGray));
/*      */               }
/*      */             
/* 2007 */             } else if (Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID() == Game.player.iCivID) {
/* 2008 */               Game.getProvince(Game.getExtraProvinceInViewID(i)).setProvinceColor(oSB, fProvinceAlphaGray);
/*      */             } else {
/*      */               
/* 2011 */               oSB.setColor(new Color(MapModeManager.PROVINCE_GRAY.r, MapModeManager.PROVINCE_GRAY.g, MapModeManager.PROVINCE_GRAY.b, fProvinceAlphaGray));
/*      */             } 
/*      */             
/* 2014 */             Game.getProvince(Game.getExtraProvinceInViewID(i)).drawLandProvince(oSB);
/*      */           } 
/*      */         } 
/*      */       } 
/* 2018 */     } catch (Exception ex) {
/* 2019 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */     
/* 2022 */     drawOccupiedProvinces(oSB);
/*      */   }
/*      */   
/*      */   public static final void drawProvinces_SpecialAlliance_View(SpriteBatch oSB) {
/* 2026 */     float fProvinceAlpha = getProvinceAlpha() * MapModeManager.fAlphaAnimation;
/* 2027 */     float fProvinceAlphaGray = getProvinceAlpha() * MapModeManager.fAlphaAnimation * 0.4F;
/*      */     
/* 2029 */     drawWastelandProvinces(oSB);
/*      */     int i;
/* 2031 */     for (i = 0; i < Game.NUM_OF_PROVINCES_IN_VIEW; i++) {
/* 2032 */       if (Game.getProvince(Game.getProvinceInViewID(i)).getCivID() > 0) {
/* 2033 */         if ((Game.getCiv(Game.getProvince(Game.getProvinceInViewID(i)).getCivID())).warView_ParticipatesInWar) {
/* 2034 */           if ((Game.getCiv(Game.getProvince(Game.getProvinceInViewID(i)).getCivID())).warView_IsAggressor) {
/* 2035 */             oSB.setColor(new Color(Colors.HOVER_YELLOW.r, Colors.HOVER_YELLOW.g, Colors.HOVER_YELLOW.b, fProvinceAlpha));
/*      */           } else {
/*      */             
/* 2038 */             oSB.setColor(new Color(Colors.HOVER_GOLD.r, Colors.HOVER_GOLD.g, Colors.HOVER_GOLD.b, fProvinceAlpha));
/*      */           } 
/*      */         } else {
/*      */           
/* 2042 */           oSB.setColor(new Color(MapModeManager.PROVINCE_GRAY.r, MapModeManager.PROVINCE_GRAY.g, MapModeManager.PROVINCE_GRAY.b, fProvinceAlphaGray));
/*      */         } 
/*      */         
/* 2045 */         Game.getProvince(Game.getProvinceInViewID(i)).drawLandProvince(oSB);
/*      */       } 
/*      */     } 
/*      */     
/* 2049 */     for (i = 0; i < Game.NUM_OF_EXTRA_PROVINCES_IN_VIEW; i++) {
/* 2050 */       if (Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID() > 0) {
/* 2051 */         if ((Game.getCiv(Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID())).warView_ParticipatesInWar) {
/* 2052 */           if ((Game.getCiv(Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID())).warView_IsAggressor) {
/* 2053 */             oSB.setColor(new Color(Colors.HOVER_YELLOW.r, Colors.HOVER_YELLOW.g, Colors.HOVER_YELLOW.b, fProvinceAlpha));
/*      */           } else {
/*      */             
/* 2056 */             oSB.setColor(new Color(Colors.HOVER_GOLD.r, Colors.HOVER_GOLD.g, Colors.HOVER_GOLD.b, fProvinceAlpha));
/*      */           } 
/*      */         } else {
/*      */           
/* 2060 */           oSB.setColor(new Color(MapModeManager.PROVINCE_GRAY.r, MapModeManager.PROVINCE_GRAY.g, MapModeManager.PROVINCE_GRAY.b, fProvinceAlphaGray));
/*      */         } 
/*      */         
/* 2063 */         Game.getProvince(Game.getExtraProvinceInViewID(i)).drawLandProvinceExtra(oSB);
/*      */       } 
/*      */     } 
/*      */     
/* 2067 */     drawOccupiedProvinces(oSB);
/*      */   }
/*      */   
/*      */   public static final void drawProvinces_WarView(SpriteBatch oSB) {
/* 2071 */     float fProvinceAlpha = getProvinceAlpha() * MapModeManager.fAlphaAnimation;
/* 2072 */     float fProvinceAlphaGray = getProvinceAlpha() * MapModeManager.fAlphaAnimation * 0.4F;
/*      */     
/* 2074 */     drawWastelandProvinces(oSB);
/*      */     int i;
/* 2076 */     for (i = 0; i < Game.NUM_OF_PROVINCES_IN_VIEW; i++) {
/* 2077 */       if (Game.getProvince(Game.getProvinceInViewID(i)).getCivID() > 0) {
/* 2078 */         if ((Game.getCiv(Game.getProvince(Game.getProvinceInViewID(i)).getCivID())).warView_ParticipatesInWar) {
/* 2079 */           if ((Game.getCiv(Game.getProvince(Game.getProvinceInViewID(i)).getCivID())).warView_IsAggressor) {
/* 2080 */             oSB.setColor(new Color(MapModeManager.PROVINCE_BLUE2.r, MapModeManager.PROVINCE_BLUE2.g, MapModeManager.PROVINCE_BLUE2.b, fProvinceAlpha));
/*      */           } else {
/*      */             
/* 2083 */             oSB.setColor(new Color(MapModeManager.PROVINCE_RED2.r, MapModeManager.PROVINCE_RED2.g, MapModeManager.PROVINCE_RED2.b, fProvinceAlpha));
/*      */           } 
/*      */         } else {
/*      */           
/* 2087 */           oSB.setColor(new Color(MapModeManager.PROVINCE_GRAY.r, MapModeManager.PROVINCE_GRAY.g, MapModeManager.PROVINCE_GRAY.b, fProvinceAlphaGray));
/*      */         } 
/*      */         
/* 2090 */         Game.getProvince(Game.getProvinceInViewID(i)).drawLandProvince(oSB);
/*      */       } 
/*      */     } 
/*      */     
/* 2094 */     for (i = 0; i < Game.NUM_OF_EXTRA_PROVINCES_IN_VIEW; i++) {
/* 2095 */       if (Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID() > 0) {
/* 2096 */         if ((Game.getCiv(Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID())).warView_ParticipatesInWar) {
/* 2097 */           if ((Game.getCiv(Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID())).warView_IsAggressor) {
/* 2098 */             oSB.setColor(new Color(MapModeManager.PROVINCE_BLUE2.r, MapModeManager.PROVINCE_BLUE2.g, MapModeManager.PROVINCE_BLUE2.b, fProvinceAlpha));
/*      */           } else {
/*      */             
/* 2101 */             oSB.setColor(new Color(MapModeManager.PROVINCE_RED2.r, MapModeManager.PROVINCE_RED2.g, MapModeManager.PROVINCE_RED2.b, fProvinceAlpha));
/*      */           } 
/*      */         } else {
/*      */           
/* 2105 */           oSB.setColor(new Color(MapModeManager.PROVINCE_GRAY.r, MapModeManager.PROVINCE_GRAY.g, MapModeManager.PROVINCE_GRAY.b, fProvinceAlphaGray));
/*      */         } 
/*      */         
/* 2108 */         Game.getProvince(Game.getExtraProvinceInViewID(i)).drawLandProvinceExtra(oSB);
/*      */       } 
/*      */     } 
/*      */     
/* 2112 */     drawOccupiedProvinces(oSB);
/*      */   }
/*      */   
/*      */   public static final void drawProvinces_Peace(SpriteBatch oSB) {
/* 2116 */     float fProvinceAlpha = getProvinceAlpha() * MapModeManager.fAlphaAnimation;
/* 2117 */     float fProvinceAlphaGray = getProvinceAlpha() * MapModeManager.fAlphaAnimation * 0.4F;
/*      */     
/* 2119 */     drawWastelandProvinces(oSB);
/*      */     int i;
/* 2121 */     for (i = 0; i < Game.NUM_OF_PROVINCES_IN_VIEW; i++) {
/* 2122 */       if (Game.getProvince(Game.getProvinceInViewID(i)).getCivID() > 0) {
/* 2123 */         if ((Game.getCiv(Game.getProvince(Game.getProvinceInViewID(i)).getCivID())).warView_ParticipatesInWar) {
/* 2124 */           if ((Game.getCiv(Game.getProvince(Game.getProvinceInViewID(i)).getCivID())).warView_IsAggressor) {
/* 2125 */             oSB.setColor(Game.getCiv(Game.getProvince(Game.getProvinceInViewID(i)).getCivID()).getColor(fProvinceAlpha));
/*      */           
/*      */           }
/* 2128 */           else if ((Game.getProvince(Game.getProvinceInViewID(i))).peaceTreatyIsTaken) {
/* 2129 */             oSB.setColor(Game.getCiv(Math.max(1, (Game.getProvince(Game.getProvinceInViewID(i))).aiPeaceCivID)).getColor(fProvinceAlpha));
/*      */           } else {
/*      */             
/* 2132 */             oSB.setColor(Game.getCiv(Game.getProvince(Game.getProvinceInViewID(i)).getCivID()).getColor(fProvinceAlpha));
/*      */           }
/*      */         
/*      */         } else {
/*      */           
/* 2137 */           oSB.setColor(new Color(MapModeManager.PROVINCE_GRAY.r, MapModeManager.PROVINCE_GRAY.g, MapModeManager.PROVINCE_GRAY.b, fProvinceAlphaGray));
/*      */         } 
/*      */         
/* 2140 */         Game.getProvince(Game.getProvinceInViewID(i)).drawLandProvince(oSB);
/*      */       } 
/*      */     } 
/*      */     
/* 2144 */     for (i = 0; i < Game.NUM_OF_EXTRA_PROVINCES_IN_VIEW; i++) {
/* 2145 */       if (Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID() > 0) {
/* 2146 */         if ((Game.getCiv(Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID())).warView_ParticipatesInWar) {
/* 2147 */           if ((Game.getCiv(Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID())).warView_IsAggressor) {
/* 2148 */             oSB.setColor(Game.getCiv(Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID()).getColor(fProvinceAlpha));
/*      */           
/*      */           }
/* 2151 */           else if ((Game.getProvince(Game.getExtraProvinceInViewID(i))).peaceTreatyIsTaken) {
/* 2152 */             oSB.setColor(Game.getCiv(Math.max(1, (Game.getProvince(Game.getExtraProvinceInViewID(i))).aiPeaceCivID)).getColor(fProvinceAlpha));
/*      */           } else {
/*      */             
/* 2155 */             oSB.setColor(Game.getCiv(Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID()).getColor(fProvinceAlpha));
/*      */           }
/*      */         
/*      */         } else {
/*      */           
/* 2160 */           oSB.setColor(new Color(MapModeManager.PROVINCE_GRAY.r, MapModeManager.PROVINCE_GRAY.g, MapModeManager.PROVINCE_GRAY.b, fProvinceAlphaGray));
/*      */         } 
/*      */         
/* 2163 */         Game.getProvince(Game.getExtraProvinceInViewID(i)).drawLandProvince(oSB);
/*      */       } 
/*      */     } 
/*      */     
/*      */     try {
/* 2168 */       for (i = Game.player.peaceTreaty.lProvinces_Liberate.size() - 1; i >= 0; i--) {
/* 2169 */         if (Game.getProvince(((Integer)Game.player.peaceTreaty.lProvinces_Liberate.get(i)).intValue()).getDrawProvince()) {
/* 2170 */           oSB.setColor(new Color(MapModeManager.PROVINCE_GRAY.r, MapModeManager.PROVINCE_GRAY.g, MapModeManager.PROVINCE_GRAY.b, fProvinceAlphaGray));
/* 2171 */           Game.getProvince(((Integer)Game.player.peaceTreaty.lProvinces_Liberate.get(i)).intValue()).drawLandProvince(oSB);
/*      */         } 
/*      */       } 
/* 2174 */     } catch (Exception ex) {
/* 2175 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void drawProvinces_ReleaseVassal(SpriteBatch oSB) {
/* 2182 */     float fProvinceAlpha = getProvinceAlpha() * MapModeManager.fAlphaAnimation;
/* 2183 */     float fProvinceAlphaGray = getProvinceAlpha() * MapModeManager.fAlphaAnimation * 0.4F;
/*      */     
/* 2185 */     drawWastelandProvinces(oSB);
/*      */     int i;
/* 2187 */     for (i = 0; i < Game.NUM_OF_PROVINCES_IN_VIEW; i++) {
/* 2188 */       if (Game.getProvince(Game.getProvinceInViewID(i)).getCivID() > 0) {
/* 2189 */         if (Game.getProvince(Game.getProvinceInViewID(i)).getCivID() == Game.player.iCivID) {
/* 2190 */           if ((Game.getProvince(Game.getProvinceInViewID(i))).peaceTreatyIsTaken) {
/* 2191 */             oSB.setColor(Game.getCiv(InGame_ReleaseAVassal.releaseVassalData.iCivID).getColor(fProvinceAlpha));
/*      */           } else {
/*      */             
/* 2194 */             oSB.setColor(Game.getCiv(Game.getProvince(Game.getProvinceInViewID(i)).getCivID()).getColor(fProvinceAlpha));
/*      */           } 
/*      */         } else {
/*      */           
/* 2198 */           oSB.setColor(new Color(MapModeManager.PROVINCE_GRAY.r, MapModeManager.PROVINCE_GRAY.g, MapModeManager.PROVINCE_GRAY.b, fProvinceAlphaGray));
/*      */         } 
/*      */         
/* 2201 */         Game.getProvince(Game.getProvinceInViewID(i)).drawLandProvince(oSB);
/*      */       } 
/*      */     } 
/*      */     
/* 2205 */     for (i = 0; i < Game.NUM_OF_EXTRA_PROVINCES_IN_VIEW; i++) {
/* 2206 */       if (Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID() > 0) {
/* 2207 */         if (Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID() == Game.player.iCivID) {
/* 2208 */           if ((Game.getProvince(Game.getExtraProvinceInViewID(i))).peaceTreatyIsTaken) {
/* 2209 */             oSB.setColor(Game.getCiv(InGame_ReleaseAVassal.releaseVassalData.iCivID).getColor(fProvinceAlpha));
/*      */           } else {
/*      */             
/* 2212 */             oSB.setColor(Game.getCiv(Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID()).getColor(fProvinceAlpha));
/*      */           } 
/*      */         } else {
/*      */           
/* 2216 */           oSB.setColor(new Color(MapModeManager.PROVINCE_GRAY.r, MapModeManager.PROVINCE_GRAY.g, MapModeManager.PROVINCE_GRAY.b, fProvinceAlphaGray));
/*      */         } 
/*      */         
/* 2219 */         Game.getProvince(Game.getExtraProvinceInViewID(i)).drawLandProvince(oSB);
/*      */       } 
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void drawWastelandProvinces(SpriteBatch oSB) {
/* 2227 */     for (int i = 0; i < Game.NUM_OF_WASTELAND_PROVINCES_IN_VIEW; i++) {
/* 2228 */       oSB.setColor(getWastelandColor(Game.getProvince(Game.getWastelandProvinceInViewID(i)).getWasteland(), Game.settingsManager.PROVINCE_ALPHA_WASTELAND));
/* 2229 */       Game.getProvince(Game.getWastelandProvinceInViewID(i)).drawLandProvince(oSB);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static final float getProvinceAlpha() {
/* 2234 */     if (Game.mapScale.getCurrentScale() > 1.0F) {
/* 2235 */       return Math.max(0.0F, Game.settingsManager.PROVINCE_ALPHA * (1.0F - GameValues.zoom.PROVINCE_ALPHA_ZOOM_IN * Game.mapScale.getCurrentScale() / MapScale.defScales.definedScales[0]));
/*      */     }
/* 2237 */     if (Game.mapScale.getCurrentScale() == 1.0F) {
/* 2238 */       return Game.settingsManager.PROVINCE_ALPHA;
/*      */     }
/*      */     
/* 2241 */     if (Game.mapScale.getCurrentScale() < (Game.map.getActiveMap_MapData()).mapData.BackgroundZoomOut_Scale)
/*      */     {
/* 2243 */       return Math.min(1.0F, Game.settingsManager.PROVINCE_ALPHA + (1.0F - Game.settingsManager.PROVINCE_ALPHA) * GameValues.zoom.PROVINCE_ALPHA_ZOOM_OUT * 1.5F * (1.0F - Game.mapScale.getCurrentScale()));
/*      */     }
/*      */     
/* 2246 */     return Math.min(1.0F, Game.settingsManager.PROVINCE_ALPHA + (1.0F - Game.settingsManager.PROVINCE_ALPHA) * GameValues.zoom.PROVINCE_ALPHA_ZOOM_OUT * (1.0F - Game.mapScale.getCurrentScale()));
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final float getProvinceAlpha(float fAlpha) {
/* 2252 */     if (Game.mapScale.getCurrentScale() > 1.0F) {
/* 2253 */       return Math.max(0.0F, fAlpha * (1.0F - GameValues.zoom.PROVINCE_ALPHA_ZOOM_IN * Game.mapScale.getCurrentScale() / MapScale.defScales.definedScales[0]));
/*      */     }
/* 2255 */     if (Game.mapScale.getCurrentScale() == 1.0F) {
/* 2256 */       return fAlpha;
/*      */     }
/*      */     
/* 2259 */     return Math.min(1.0F, fAlpha + (1.0F - fAlpha) * GameValues.zoom.PROVINCE_ALPHA_ZOOM_OUT * (1.0F - Game.mapScale.getCurrentScale()));
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void drawOccupiedProvinces(SpriteBatch oSB) {
/* 2265 */     if (CFG.isDesktop() && drawProvincesCiv_HoveredFlagID > 0) {
/* 2266 */       oSB.setShader(Renderer.shaderDefaultProvince);
/*      */       
/* 2268 */       float fProvinceAlpha = getProvinceAlpha() * MapModeManager.fAlphaAnimation;
/*      */       int i;
/* 2270 */       for (i = 0; i < Game.NUM_OF_PROVINCES_IN_VIEW; i++) {
/* 2271 */         if (Game.getProvince(Game.getProvinceInViewID(i)).getCivID() == drawProvincesCiv_HoveredFlagID) {
/* 2272 */           Game.getProvince(Game.getProvinceInViewID(i)).setProvinceColor(oSB, fProvinceAlpha);
/* 2273 */           Game.getProvince(Game.getProvinceInViewID(i)).drawLandProvince(oSB);
/*      */         } 
/*      */       } 
/*      */       
/* 2277 */       for (i = 0; i < Game.NUM_OF_EXTRA_PROVINCES_IN_VIEW; i++) {
/* 2278 */         if (Game.getProvince(Game.getExtraProvinceInViewID(i)).getCivID() == drawProvincesCiv_HoveredFlagID) {
/* 2279 */           Game.getProvince(Game.getExtraProvinceInViewID(i)).setProvinceColor(oSB, fProvinceAlpha);
/* 2280 */           Game.getProvince(Game.getExtraProvinceInViewID(i)).drawLandProvinceExtra(oSB);
/*      */         } 
/*      */       } 
/*      */       
/* 2284 */       oSB.setShader(Renderer.shaderDefault);
/*      */     } 
/*      */     
/* 2287 */     if (Game.mapScale.getCurrentScale() >= Game.DRAW_OCCUPIED_PROVINCES_MIN_SCALE) {
/* 2288 */       drawOccupiedProvinces_Just(oSB);
/*      */     
/*      */     }
/* 2291 */     else if (ProvinceDrawArmy.drawOccupiedHideAnimation) {
/* 2292 */       drawOccupiedProvinces_Just(oSB);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   private static final void drawOccupiedProvinces_Just(SpriteBatch oSB) {
/* 2299 */     float fAlpha = getProvinceAlpha() * (1.0F + Game.settingsManager.PROVINCE_OCCUPIED_ALPHA_EXTRA) * ProvinceDrawArmy.DRAW_OCCUPIED_ALPHA;
/*      */     
/* 2301 */     if (fAlpha > 0.001F) {
/* 2302 */       oSB.setShader(Renderer.shaderAlpha_Pattern);
/*      */       int i;
/* 2304 */       for (i = 0; i < Game.NUM_OF_PROVINCES_IN_VIEW; i++) {
/* 2305 */         if (Game.getProvince(Game.getProvinceInViewID(i)).isOccupied()) {
/* 2306 */           Game.getProvince(Game.getProvinceInViewID(i)).drawOccupiedProvince(oSB, fAlpha);
/*      */         }
/*      */       } 
/*      */       
/* 2310 */       for (i = 0; i < Game.NUM_OF_EXTRA_PROVINCES_IN_VIEW; i++) {
/* 2311 */         if (Game.getProvince(Game.getExtraProvinceInViewID(i)).isOccupied()) {
/* 2312 */           Game.getProvince(Game.getExtraProvinceInViewID(i)).drawOccupiedProvince(oSB, fAlpha);
/*      */         }
/*      */       } 
/*      */       
/* 2316 */       oSB.setShader(Renderer.shaderDefault);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static final Color getWastelandColor(int wastelandLevel, float fAlpha) {
/* 2321 */     return new Color(
/* 2322 */         ((Map_Data)Game.map.lMaps.get(Game.map.getActiveMapID())).mapData.WastelandColor[0] - 0.0209F * wastelandLevel, 
/* 2323 */         ((Map_Data)Game.map.lMaps.get(Game.map.getActiveMapID())).mapData.WastelandColor[1] - 0.0176F * wastelandLevel, 
/* 2324 */         ((Map_Data)Game.map.lMaps.get(Game.map.getActiveMapID())).mapData.WastelandColor[2] - 0.0148F * wastelandLevel, fAlpha);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/* 2329 */   public static JoinType joinType = JoinType.POINTY;
/* 2330 */   public static JoinType joinType_Shadow = JoinType.SMOOTH;
/*      */   
/* 2332 */   public static float lineWidth = 1.0F;
/*      */   
/*      */   public static final void drawProvincesBorder_Prepare() {
/* 2335 */     lineWidth = 1.5F;
/*      */     
/* 2337 */     if (Game.mapScale.getCurrentScale() < 1.0F) {
/* 2338 */       lineWidth = Math.min(6.0F, lineWidth / Game.mapScale.getCurrentScale());
/*      */     }
/*      */     
/* 2341 */     lineWidth += Game.settingsManager.BORDER_EXTRA_WIDTH;
/*      */     
/* 2343 */     ProvinceBorder.mapCordsPosY = -Game.mapCoords.getPosY();
/* 2344 */     ProvinceBorder.pathProvinceBorderExtraWidth = Math.min(SettingsProvince.value.MAX_BORDER_WIDTH, Math.max(SettingsProvince.value.MIN_BORDER_WIDTH, SettingsProvince.value.MAX_BORDER_WIDTH / Game.mapScale.getCurrentScale())) + Game.settingsManager.BORDER_EXTRA_WIDTH;
/* 2345 */     ProvinceBorder.pathProvinceBorderExtraWidth2 = Math.max(1.0F, ProvinceBorder.pathProvinceBorderExtraWidth / SettingsProvince.value.BORDER_WIDTH_DIVIDE) + Game.settingsManager.BORDER_EXTRA_WIDTH;
/*      */ 
/*      */     
/* 2348 */     if (Game.mapScale.getCurrentScale() < SettingsProvince.value.SCALE_NONE_NONE) {
/* 2349 */       joinType = JoinType.NONE;
/* 2350 */       joinType_Shadow = JoinType.NONE;
/*      */     }
/* 2352 */     else if (Game.mapScale.getCurrentScale() < SettingsProvince.value.SCALE_NONE_POINTY) {
/* 2353 */       joinType = JoinType.NONE;
/* 2354 */       joinType_Shadow = JoinType.POINTY;
/*      */     }
/* 2356 */     else if (Game.mapScale.getCurrentScale() < SettingsProvince.value.SCALE_POINTY_POINTY) {
/* 2357 */       joinType = JoinType.POINTY;
/* 2358 */       joinType_Shadow = JoinType.POINTY;
/*      */     }
/* 2360 */     else if (Game.mapScale.getCurrentScale() < SettingsProvince.value.SCALE_POINTY_SMOOTH) {
/* 2361 */       joinType = JoinType.POINTY;
/* 2362 */       joinType_Shadow = JoinType.SMOOTH;
/*      */     } else {
/*      */       
/* 2365 */       joinType = JoinType.SMOOTH;
/* 2366 */       joinType_Shadow = JoinType.SMOOTH;
/*      */     } 
/*      */   }
/*      */   
/*      */   public static final void drawProvincesBorder(SpriteBatch oSB) {
/* 2371 */     if (Game.settingsManager.SETTINGS_PROVINCE_BORDER > 0 && Game.mapScale.getCurrentScale() > SettingsProvince.value.DRAW_BORDERS) {
/* 2372 */       Renderer.oSBBorder.begin();
/*      */       
/* 2374 */       drawProvincesBorder_Prepare();
/*      */       try {
/*      */         int i;
/* 2377 */         for (i = 0; i < Game.NUM_OF_WASTELAND_PROVINCES_IN_VIEW; i++) {
/* 2378 */           Game.getProvince(Game.getWastelandProvinceInViewID(i)).drawProvinceBorder(oSB, lineWidth, joinType);
/*      */         }
/*      */         
/* 2381 */         for (i = 0; i < Game.NUM_OF_SEA_PROVINCES_IN_VIEW; i++) {
/* 2382 */           Game.getProvince(Game.getSeaProvinceInViewID(i)).drawProvinceBorder(oSB, lineWidth, joinType);
/*      */         }
/*      */         
/* 2385 */         for (i = 0; i < Game.NUM_OF_EXTRA_PROVINCES_IN_VIEW; i++) {
/* 2386 */           Game.getProvince(Game.getExtraProvinceInViewID(i)).drawProvinceBorder(oSB, lineWidth, joinType);
/*      */         }
/*      */         
/* 2389 */         for (i = 0; i < Game.NUM_OF_PROVINCES_IN_VIEW; i++) {
/* 2390 */           Game.getProvince(Game.getProvinceInViewID(i)).drawProvinceBorder(oSB, lineWidth, joinType);
/*      */         }
/* 2392 */       } catch (Exception ex) {
/* 2393 */         CFG.exceptionStack(ex);
/*      */       } 
/*      */       
/* 2396 */       Renderer.oSBBorder.end();
/* 2397 */       oSB.setColor(Color.WHITE);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   protected static final void drawProvincesInMapEditor_Connections(SpriteBatch oSB) {
/* 2404 */     oSB.setColor(new Color(1.0F, 1.0F, 1.0F, 0.1F)); int i;
/* 2405 */     for (i = 0; i < Game.NUM_OF_PROVINCES_IN_VIEW; i++) {
/* 2406 */       Game.getProvince(Game.getProvinceInViewID(i)).drawLandProvince(oSB);
/*      */     }
/*      */     
/* 2409 */     oSB.setColor(new Color(1.0F, 1.0F, 1.0F, 0.4F));
/*      */     
/* 2411 */     for (i = 0; i < Game.NUM_OF_PROVINCES_IN_VIEW; i++) {
/* 2412 */       int j; for (j = 0; j < Game.getProvince(Game.getProvinceInViewID(i)).getProvinceBordersLandByLandSize(); j++) {
/* 2413 */         drawProvincesInMapEditor_Connections_Line(oSB, Images.pix2, Game.getProvinceInViewID(i), ((ProvinceBorder)Game.getProvince(Game.getProvinceInViewID(i)).getProvinceBordersLandByLand().get(j)).getWithProvinceID());
/*      */       }
/*      */       
/* 2416 */       for (j = 0; j < Game.getProvince(Game.getProvinceInViewID(i)).getProvinceBordersLandBySeaSize(); j++) {
/* 2417 */         drawProvincesInMapEditor_Connections_Line(oSB, Images.line_33, Game.getProvinceInViewID(i), ((ProvinceBorder)Game.getProvince(Game.getProvinceInViewID(i)).getProvinceBordersLandBySea().get(j)).getWithProvinceID());
/*      */       }
/*      */     } 
/*      */     
/* 2421 */     for (i = 0; i < Game.NUM_OF_SEA_PROVINCES_IN_VIEW; i++) {
/* 2422 */       int j; for (j = 0; j < Game.getProvince(Game.getSeaProvinceInViewID(i)).getProvinceBordersLandBySeaSize(); j++) {
/* 2423 */         drawProvincesInMapEditor_Connections_Line(oSB, Images.line_33, Game.getSeaProvinceInViewID(i), ((ProvinceBorder)Game.getProvince(Game.getSeaProvinceInViewID(i)).getProvinceBordersLandBySea().get(j)).getWithProvinceID());
/*      */       }
/*      */       
/* 2426 */       oSB.setColor(new Color(1.0F, 1.0F, 1.0F, 0.25F));
/*      */       
/* 2428 */       for (j = 0; j < Game.getProvince(Game.getSeaProvinceInViewID(i)).getProvinceBordersSeaBySeaSize(); j++) {
/* 2429 */         drawProvincesInMapEditor_Connections_Line(oSB, Images.line_33, Game.getSeaProvinceInViewID(i), ((ProvinceBorder)Game.getProvince(Game.getSeaProvinceInViewID(i)).getProvinceBordersSeaBySea().get(j)).getWithProvinceID());
/*      */       }
/*      */     } 
/*      */   }
/*      */   
/*      */   private static final void drawProvincesInMapEditor_Connections_Line(SpriteBatch oSB, int nImageID, int fromProvinceID, int toProvinceID) {
/* 2435 */     if (!Game.getProvince(toProvinceID).getDrawProvince()) {
/*      */       return;
/*      */     }
/*      */     
/* 2439 */     int iWidth = (int)Math.ceil(Math.sqrt((((Game.getProvince(toProvinceID)).iCenterShiftX + Game.getProvince(toProvinceID).getTranslateProvincePosX() - (Game.getProvince(fromProvinceID)).iCenterShiftX + Game.getProvince(fromProvinceID).getTranslateProvincePosX()) * ((Game.getProvince(toProvinceID)).iCenterShiftX + Game.getProvince(toProvinceID).getTranslateProvincePosX() - (Game.getProvince(fromProvinceID)).iCenterShiftX + Game.getProvince(fromProvinceID).getTranslateProvincePosX()) + ((Game.getProvince(fromProvinceID)).iCenterShiftY - (Game.getProvince(toProvinceID)).iCenterShiftY) * ((Game.getProvince(fromProvinceID)).iCenterShiftY - (Game.getProvince(toProvinceID)).iCenterShiftY))));
/* 2440 */     float fAngle = (float)(Math.atan2(((Game.getProvince(fromProvinceID)).iCenterShiftY - (Game.getProvince(toProvinceID)).iCenterShiftY), (-((Game.getProvince(fromProvinceID)).iCenterShiftX + Game.getProvince(fromProvinceID).getTranslateProvincePosX()) + (Game.getProvince(toProvinceID)).iCenterShiftX + Game.getProvince(toProvinceID).getTranslateProvincePosX())) * 180.0D / Math.PI);
/*      */     
/* 2442 */     ImageManager.getImage(nImageID).draw(oSB, 
/* 2443 */         (Game.getProvince(fromProvinceID)).iCenterShiftX + Game.getProvince(fromProvinceID).getTranslateProvincePosX(), 
/* 2444 */         (Game.getProvince(fromProvinceID)).iCenterShiftY + Game.mapCoords.getPosY(), iWidth, 
/*      */ 
/*      */         
/* 2447 */         ImageManager.getImage(nImageID).getHeight(), fAngle, 0);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void drawProvinces(SpriteBatch oSB, int nPosX, int nPosY, float scale, int nAlpha) {
/* 2455 */     for (int i = 0; i < Game.getProvincesSize(); i++) {
/* 2456 */       if (Game.getProvince(i).getCivID() != 0) {
/* 2457 */         Game.getProvince(i).draw(oSB, nPosX, nPosY, scale, nAlpha);
/*      */       }
/* 2459 */       else if (Game.getProvince(i).getWasteland() >= 0) {
/* 2460 */         Game.getProvince(i).drawWasteland(oSB, nPosX, nPosY, scale, nAlpha);
/*      */       } 
/*      */     } 
/*      */     
/* 2464 */     oSB.setColor(Color.WHITE);
/*      */   }
/*      */   
/*      */   public static final void drawProvinces_Minimap(SpriteBatch oSB, int nPosX, int nPosY, float scale, int nAlpha) {
/* 2468 */     for (int i = 0; i < Game.getProvincesSize(); i++) {
/* 2469 */       if (Game.getProvince(i).getCivID() != 0) {
/* 2470 */         Game.getProvince(i).draw(oSB, nPosX, nPosY, scale, nAlpha);
/*      */       }
/*      */     } 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 2477 */     oSB.setColor(Color.WHITE);
/*      */   }
/*      */ 
/*      */   
/*      */   public static final void drawProvinces_FogOfWarDiscovery(SpriteBatch oSB, int nPosX, int nPosY, float scale, int nAlpha) {
/* 2482 */     for (int i = 0; i < Game.getProvincesSize(); i++) {
/* 2483 */       if (Game.getProvince(i).getCivID() != 0) {
/* 2484 */         Game.getProvince(i).draw_FogOfWarDiscovery(oSB, nPosX, nPosY, scale, nAlpha);
/*      */       }
/* 2486 */       else if (Game.getProvince(i).getWasteland() >= 0 && 
/* 2487 */         CFG.getMetProvince(i)) {
/* 2488 */         Game.getProvince(i).drawWasteland(oSB, nPosX, nPosY, scale, nAlpha);
/*      */       } 
/*      */     } 
/*      */ 
/*      */     
/* 2493 */     oSB.setColor(Color.WHITE);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/* 2502 */   public static DrawMoveUnits oDrawMoveUnits = new DrawMoveUnits()
/*      */     {
/*      */       public void drawMoveUnits(SpriteBatch oSB) {}
/*      */     };
/*      */   
/*      */   public static final void updateDrawMoveUnits() {
/* 2508 */     if (Game.menuManager.getInGame()) {
/* 2509 */       oDrawMoveUnits = new DrawMoveUnits()
/*      */         {
/*      */           public void drawMoveUnits(SpriteBatch oSB) {
/* 2512 */             if (Game.mapScale.getCurrentScale() >= Game.DRAW_ARMY_MIN_SCALE) {
/* 2513 */               ProvinceDraw.drawMoveUnits_Just(oSB, Game.mapScale.getCurrentScale());
/*      */               
/*      */               try {
/* 2516 */                 if (Game.regroupArmyLine != null) {
/* 2517 */                   Game.regroupArmyLine.draw(oSB, Game.mapScale.getCurrentScale());
/*      */                   
/*      */                   try {
/* 2520 */                     Renderer.oSBBorder.end();
/* 2521 */                     Renderer.oSBBorder.begin();
/* 2522 */                   } catch (Exception ex) {
/* 2523 */                     CFG.exceptionStack(ex);
/*      */                   } 
/*      */                 } 
/* 2526 */               } catch (Exception ex) {
/* 2527 */                 CFG.exceptionStack(ex);
/*      */               } 
/*      */             } 
/*      */           }
/*      */         };
/*      */     } else {
/*      */       
/* 2534 */       oDrawMoveUnits = new DrawMoveUnits()
/*      */         {
/*      */           public void drawMoveUnits(SpriteBatch oSB) {}
/*      */         };
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/* 2543 */   public static int FRAME_ID = 0;
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void drawMoveUnits_Just_CheckArmies() {
/*      */     try {
/* 2549 */       for (Map.Entry<Integer, Diplomacy.DiplomacyData> entry : (Iterable<Map.Entry<Integer, Diplomacy.DiplomacyData>>)(Game.getCiv(Game.player.iCivID)).diplomacy.alliance.entrySet()) {
/* 2550 */         int civID = ((Integer)entry.getKey()).intValue();
/*      */         
/* 2552 */         if (Game.getCiv(civID).getPuppetOfCivID() != Game.player.iCivID) {
/* 2553 */           for (int k = Game.getCiv(civID).getMoveUnitsSize() - 1; k >= 0; k--) {
/* 2554 */             if (Game.getProvince(Game.getCiv(civID).getMoveUnits(k).getFromProvinceID()).getArmy((Game.getCiv(civID).getMoveUnits(k)).key) == null) {
/* 2555 */               Game.getCiv(civID).removeMove(k);
/*      */             }
/*      */           } 
/*      */         }
/*      */       } 
/*      */       
/* 2561 */       for (int i = 0; i < (Game.getCiv(Game.player.iCivID)).diplomacy.iVassalsSize; i++) {
/* 2562 */         int civID = ((Vassal)(Game.getCiv(Game.player.iCivID)).diplomacy.lVassals.get(i)).c;
/*      */         
/* 2564 */         for (int k = Game.getCiv(civID).getMoveUnitsSize() - 1; k >= 0; k--) {
/* 2565 */           if (Game.getProvince(Game.getCiv(civID).getMoveUnits(k).getFromProvinceID()).getArmy((Game.getCiv(civID).getMoveUnits(k)).key) == null) {
/* 2566 */             Game.getCiv(civID).removeMove(k);
/*      */           }
/*      */         } 
/*      */       } 
/*      */       
/* 2571 */       for (int j = Game.getCiv(Game.player.iCivID).getMoveUnitsSize() - 1; j >= 0; j--) {
/* 2572 */         if (Game.getProvince(Game.getCiv(Game.player.iCivID).getMoveUnits(j).getFromProvinceID()).getArmy((Game.getCiv(Game.player.iCivID).getMoveUnits(j)).key) == null) {
/* 2573 */           Game.getCiv(Game.player.iCivID).removeMove(j);
/* 2574 */           CFG.LOG("REMOVED");
/*      */         } 
/*      */       } 
/* 2577 */     } catch (Exception ex) {
/* 2578 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static final void drawMoveUnits_Just(SpriteBatch oSB, float nScale) {
/* 2583 */     oSB.setColor(Color.WHITE);
/*      */     
/* 2585 */     boolean drawn = false;
/*      */     
/*      */     try {
/* 2588 */       if (++FRAME_ID >= 14400) {
/* 2589 */         FRAME_ID = 0;
/* 2590 */         drawMoveUnits_Just_CheckArmies();
/*      */       } 
/*      */       
/* 2593 */       for (int i = 1; i < Game.getCivsSize(); i++) {
/* 2594 */         if (Game.getCiv(i).getMoveUnitsSize() > 0) {
/* 2595 */           for (int k = 0; k < Game.getCiv(i).getMoveUnitsSize(); k++) {
/*      */             try {
/* 2597 */               Game.getCiv(i).getMoveUnits(k).update();
/* 2598 */             } catch (Exception exception) {}
/*      */           } 
/*      */         }
/*      */       } 
/*      */ 
/*      */ 
/*      */       
/* 2605 */       for (int j = 0; j < Game.revolutionMoveUnits.iMoveUnitsSize; j++) {
/*      */         try {
/* 2607 */           ((MoveUnits)Game.revolutionMoveUnits.lMoveUnits.get(j)).update();
/* 2608 */         } catch (Exception exception) {}
/*      */       } 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*      */       try {
/* 2616 */         for (Map.Entry<Integer, Diplomacy.DiplomacyData> entry : (Iterable<Map.Entry<Integer, Diplomacy.DiplomacyData>>)(Game.getCiv(Game.player.iCivID)).diplomacy.alliance.entrySet()) {
/* 2617 */           int civID = ((Integer)entry.getKey()).intValue();
/*      */           
/* 2619 */           if (Game.getCiv(civID).getPuppetOfCivID() != Game.player.iCivID) {
/* 2620 */             for (int n = 0; n < Game.getCiv(civID).getMoveUnitsSize(); n++) {
/*      */               try {
/* 2622 */                 Game.getCiv(civID).getMoveUnits(n).draw_Ally(oSB, nScale);
/* 2623 */                 drawn = true;
/* 2624 */               } catch (Exception exception) {}
/*      */             } 
/*      */           }
/*      */         } 
/*      */ 
/*      */ 
/*      */         
/* 2631 */         for (int m = 0; m < (Game.getCiv(Game.player.iCivID)).diplomacy.iVassalsSize; m++) {
/* 2632 */           int civID = ((Vassal)(Game.getCiv(Game.player.iCivID)).diplomacy.lVassals.get(m)).c;
/*      */           
/* 2634 */           for (int n = 0; n < Game.getCiv(civID).getMoveUnitsSize(); n++) {
/*      */             try {
/* 2636 */               Game.getCiv(civID).getMoveUnits(n).draw_Ally(oSB, nScale);
/* 2637 */               drawn = true;
/* 2638 */             } catch (Exception exception) {}
/*      */           } 
/*      */         } 
/*      */ 
/*      */ 
/*      */         
/* 2644 */         for (int k = 0; k < Game.getCiv(Game.player.iCivID).getMoveUnitsSize(); k++) {
/*      */           try {
/* 2646 */             Game.getCiv(Game.player.iCivID).getMoveUnits(k).draw(oSB, nScale);
/* 2647 */             drawn = true;
/* 2648 */           } catch (Exception exception) {}
/*      */         }
/*      */       
/*      */       }
/* 2652 */       catch (Exception exception) {}
/*      */     
/*      */     }
/* 2655 */     catch (Exception exception) {}
/*      */ 
/*      */ 
/*      */     
/* 2659 */     if (drawn) {
/*      */       try {
/* 2661 */         Renderer.oSBBorder.end();
/* 2662 */         Renderer.oSBBorder.begin();
/* 2663 */       } catch (Exception ex) {
/* 2664 */         CFG.exceptionStack(ex);
/*      */       } 
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */   
/* 2671 */   public static List<MoveUnits_BiggestCities_Siege> siegeLines = new ArrayList<>();
/* 2672 */   public static int iSiegeLinesSize = 0;
/*      */   
/*      */   public static final void buildSiegeLines(int provinceID) {
/* 2675 */     clearSiegeLines();
/*      */     
/* 2677 */     Province province = Game.getProvince(provinceID);
/*      */     
/* 2679 */     for (int i = 0; i < province.getNeighboringProvincesSize(); i++) {
/* 2680 */       if (province.getCivID() == Game.getProvince(province.getNeighboringProvinces(i)).getCivID() && Game.getProvince(province.getNeighboringProvinces(i)).getFortLevel() == 0) {
/* 2681 */         MoveUnits_BiggestCities_Siege nLine = new MoveUnits_BiggestCities_Siege(province.getCivID(), provinceID, province.getNeighboringProvinces(i));
/*      */         
/* 2683 */         siegeLines.add(nLine);
/*      */       } 
/*      */     } 
/*      */     
/* 2687 */     iSiegeLinesSize = siegeLines.size();
/*      */   }
/*      */   
/*      */   public static final void drawSiegeLines_Just(SpriteBatch oSB, float nScale) {
/* 2691 */     if (iSiegeLinesSize > 0 && 
/* 2692 */       Game.mapScale.getCurrentScale() > Game.DRAW_INNER_BORDERS) {
/*      */       try {
/* 2694 */         oSB.setColor(Color.WHITE);
/*      */ 
/*      */ 
/*      */         
/*      */         int j;
/*      */ 
/*      */         
/* 2701 */         for (j = 0; j < iSiegeLinesSize; j++) {
/*      */           try {
/* 2703 */             ((MoveUnits_BiggestCities_Siege)siegeLines.get(j)).update();
/* 2704 */           } catch (Exception exception) {}
/*      */         } 
/*      */ 
/*      */ 
/*      */         
/*      */         try {
/* 2710 */           for (j = 0; j < iSiegeLinesSize; j++) {
/*      */             try {
/* 2712 */               ((MoveUnits_BiggestCities_Siege)siegeLines.get(j)).draw(oSB, nScale);
/* 2713 */             } catch (Exception exception) {}
/*      */           }
/*      */         
/*      */         }
/* 2717 */         catch (Exception exception) {}
/*      */       
/*      */       }
/* 2720 */       catch (Exception exception) {}
/*      */ 
/*      */ 
/*      */       
/*      */       try {
/* 2725 */         Renderer.oSBBorder.end();
/* 2726 */         Renderer.oSBBorder.begin();
/* 2727 */       } catch (Exception ex) {
/* 2728 */         CFG.exceptionStack(ex);
/*      */       } 
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public static final void clearSiegeLines() {
/* 2735 */     siegeLines.clear();
/* 2736 */     iSiegeLinesSize = 0;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/* 2741 */   public static List<MoveUnits_BiggestCities> biggestCitiesLines = new ArrayList<>();
/* 2742 */   public static int iBiggestCitiesLinesSize = 0;
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void buildBiggestCitiesLines(int iCivID) {
/* 2747 */     final List<Integer> lCiv = new ArrayList<>();
/* 2748 */     lCiv.add(Integer.valueOf(iCivID));
/*      */     
/* 2750 */     Game.gameThreadUpdate.addSimpleTask(new Game.SimpleTask("buildBiggestCitiesLines" + iCivID)
/*      */         {
/*      */           public void update() {
/* 2753 */             ProvinceDraw.buildBiggestCitiesLines(lCiv);
/*      */             
/* 2755 */             if (Game.mapModes.iActiveMapModeID != Game.mapModes.MODE_DIPLOMACY) {
/* 2756 */               ProvinceDraw.clearBiggestCities();
/*      */             }
/*      */           }
/*      */         });
/*      */   }
/*      */   
/*      */   public static final void buildBiggestCitiesLines(List<Integer> iCivID) {
/* 2763 */     biggestCitiesLines.clear();
/* 2764 */     iBiggestCitiesLinesSize = 0;
/*      */     
/* 2766 */     for (int k = 0, kSize = iCivID.size(); k < kSize; k++) {
/* 2767 */       if (Game.getCiv(((Integer)iCivID.get(k)).intValue()).getNumOfProvinces() > 1 && Game.getCiv(((Integer)iCivID.get(k)).intValue()).getCapitalProvinceID() >= 0) {
/* 2768 */         int numOfLines = Math.min(GameValues.diplomacy.DIPLOMACY_VIEW_BIGGEST_CITIES_LINES_MAX, Math.min(Math.max(GameValues.diplomacy.DIPLOMACY_VIEW_BIGGEST_CITIES_LINES_MIN, (int)(Game.getCiv(((Integer)iCivID.get(k)).intValue()).getNumOfProvinces() * GameValues.diplomacy.DIPLOMACY_VIEW_BIGGEST_CITIES_LINES_PERC_OF_PROVINCES)), Game.getCiv(((Integer)iCivID.get(k)).intValue()).getNumOfProvinces() - 1));
/*      */         
/* 2770 */         List<Integer> tProvinces = new ArrayList<>();
/*      */         int i;
/* 2772 */         for (i = 0; i < Game.getCiv(((Integer)iCivID.get(k)).intValue()).getNumOfProvinces(); i++) {
/* 2773 */           if (Game.getCiv(((Integer)iCivID.get(k)).intValue()).getProvinceID(i) != Game.getCiv(((Integer)iCivID.get(k)).intValue()).getCapitalProvinceID()) {
/* 2774 */             tProvinces.add(Integer.valueOf(Game.getCiv(((Integer)iCivID.get(k)).intValue()).getProvinceID(i)));
/*      */           }
/*      */         } 
/*      */         
/* 2778 */         for (i = 0; i < numOfLines && i < tProvinces.size(); i++) {
/* 2779 */           int bestID = 0;
/*      */           
/* 2781 */           for (int j = 1, jSize = tProvinces.size(); j < jSize; j++) {
/* 2782 */             if (Game.getProvince(((Integer)tProvinces.get(bestID)).intValue()).getPopulationTotal() < Game.getProvince(((Integer)tProvinces.get(j)).intValue()).getPopulationTotal()) {
/* 2783 */               bestID = j;
/*      */             }
/*      */           } 
/*      */           
/*      */           try {
/* 2788 */             MoveUnits_BiggestCities nLine = new MoveUnits_BiggestCities(((Integer)iCivID.get(k)).intValue(), Game.getCiv(((Integer)iCivID.get(k)).intValue()).getCapitalProvinceID(), ((Integer)tProvinces.get(bestID)).intValue());
/*      */             
/* 2790 */             if (nLine.iRouteSize > 0) {
/* 2791 */               biggestCitiesLines.add(nLine);
/*      */             } else {
/* 2793 */               i--;
/*      */             } 
/* 2795 */           } catch (Exception ex) {
/* 2796 */             CFG.exceptionStack(ex);
/*      */           } 
/* 2798 */           tProvinces.remove(bestID);
/*      */         } 
/*      */ 
/*      */         
/* 2802 */         tProvinces.clear();
/*      */       } 
/*      */     } 
/*      */     
/* 2806 */     iBiggestCitiesLinesSize = biggestCitiesLines.size();
/*      */   }
/*      */   
/*      */   public static final void buildBiggestCitiesLines_Province(int iProvinceA, int iProvinceB) {
/* 2810 */     biggestCitiesLines.clear();
/* 2811 */     iBiggestCitiesLinesSize = 0;
/*      */     
/* 2813 */     MoveUnits_BiggestCities nLine = new MoveUnits_BiggestCities(Game.getProvince(iProvinceA).getCivID(), iProvinceA, iProvinceB)
/*      */       {
/*      */         public boolean isFriendlyProvince(int nCivID, int toProvinceID) {
/* 2816 */           return true;
/*      */         }
/*      */ 
/*      */         
/*      */         public boolean canBeUsedInPath(int nCivID, int nProvinceID, boolean moveToFriendlyProvince, int toProvinceID) {
/* 2821 */           if (Game.getProvince(nProvinceID).getWasteland() >= 0) {
/* 2822 */             return false;
/*      */           }
/*      */           
/* 2825 */           return true;
/*      */         }
/*      */       };
/*      */     
/* 2829 */     if (nLine.iRouteSize > 0) {
/* 2830 */       biggestCitiesLines.add(nLine);
/*      */     }
/*      */     
/* 2833 */     iBiggestCitiesLinesSize = biggestCitiesLines.size();
/*      */   }
/*      */   
/*      */   public static final void drawBiggestCitiesLines_Just(SpriteBatch oSB, float nScale) {
/* 2837 */     if (iBiggestCitiesLinesSize > 0 && 
/* 2838 */       Game.mapScale.getCurrentScale() > Game.DRAW_INNER_BORDERS) {
/*      */       try {
/* 2840 */         oSB.setColor(Color.WHITE);
/*      */         int j;
/* 2842 */         for (j = 0; j < iBiggestCitiesLinesSize; j++) {
/*      */           try {
/* 2844 */             ((MoveUnits_BiggestCities)biggestCitiesLines.get(j)).update();
/* 2845 */           } catch (Exception exception) {}
/*      */         } 
/*      */ 
/*      */ 
/*      */         
/*      */         try {
/* 2851 */           for (j = 0; j < iBiggestCitiesLinesSize; j++) {
/*      */             try {
/* 2853 */               ((MoveUnits_BiggestCities)biggestCitiesLines.get(j)).draw(oSB, nScale);
/* 2854 */             } catch (Exception exception) {}
/*      */           }
/*      */         
/*      */         }
/* 2858 */         catch (Exception exception) {}
/*      */       
/*      */       }
/* 2861 */       catch (Exception exception) {}
/*      */ 
/*      */ 
/*      */       
/*      */       try {
/* 2866 */         Renderer.oSBBorder.end();
/* 2867 */         Renderer.oSBBorder.begin();
/* 2868 */       } catch (Exception ex) {
/* 2869 */         CFG.exceptionStack(ex);
/*      */       } 
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public static final void clearBiggestCities() {
/* 2876 */     biggestCitiesLines.clear();
/* 2877 */     iBiggestCitiesLinesSize = 0;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/* 2882 */   public static List<MoveUnits_BiggestCities> diplomacyLines = new ArrayList<>();
/* 2883 */   public static int iDiplomacyLinesSize = 0;
/*      */   
/*      */   public static final void addDiplomacyLines(int iProvinceA, int iProvinceB, Color nColor) {
/*      */     try {
/* 2887 */       if (iProvinceA < 0 || iProvinceB < 0) {
/*      */         return;
/*      */       }
/*      */       
/* 2891 */       if ((Game.getProvince(iProvinceA).getDrawProvince() || Game.getProvince(iProvinceB).getDrawProvince()) && Game.mapScale.getCurrentScale() > Game.DRAW_INNER_BORDERS) {
/* 2892 */         for (int i = diplomacyLines.size() - 1; i >= 0; i--) {
/* 2893 */           if (((MoveUnits_BiggestCities)diplomacyLines.get(i)).getFromProvinceID() == iProvinceA && ((MoveUnits_BiggestCities)diplomacyLines.get(i)).getToProvinceLastID() == iProvinceB) {
/*      */             return;
/*      */           }
/*      */         } 
/*      */         
/* 2898 */         MoveUnits_BiggestCities_Diplomacy moveUnits_BiggestCities_Diplomacy = new MoveUnits_BiggestCities_Diplomacy(Game.getProvince(iProvinceA).getCivID(), iProvinceA, iProvinceB, nColor)
/*      */           {
/*      */             public boolean isFriendlyProvince(int nCivID, int toProvinceID) {
/* 2901 */               return true;
/*      */             }
/*      */ 
/*      */             
/*      */             public boolean canBeUsedInPath(int nCivID, int nProvinceID, boolean moveToFriendlyProvince, int toProvinceID) {
/* 2906 */               if (Game.getProvince(nProvinceID).getWasteland() >= 0) {
/* 2907 */                 return false;
/*      */               }
/*      */               
/* 2910 */               return true;
/*      */             }
/*      */           };
/*      */         
/* 2914 */         if (((MoveUnits_BiggestCities)moveUnits_BiggestCities_Diplomacy).iRouteSize > 0) {
/* 2915 */           diplomacyLines.add(moveUnits_BiggestCities_Diplomacy);
/*      */         }
/*      */         
/* 2918 */         iDiplomacyLinesSize = diplomacyLines.size();
/*      */       } 
/* 2920 */     } catch (Exception ex) {
/* 2921 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static final void drawDiplomacyLines_Just(SpriteBatch oSB, float nScale) {
/* 2926 */     if (iDiplomacyLinesSize > 0) {
/*      */       
/*      */       try {
/* 2929 */         oSB.setColor(Color.WHITE);
/* 2930 */         Renderer.oSBBorder.begin();
/*      */         int j;
/* 2932 */         for (j = iDiplomacyLinesSize - 1; j >= 0; j--) {
/*      */           try {
/* 2934 */             ((MoveUnits_BiggestCities)diplomacyLines.get(j)).update();
/* 2935 */           } catch (Exception ex) {
/* 2936 */             diplomacyLines.remove(j);
/* 2937 */             CFG.exceptionStack(ex);
/*      */           } 
/*      */         } 
/*      */         
/*      */         try {
/* 2942 */           for (j = iDiplomacyLinesSize - 1; j >= 0; j--) {
/*      */             try {
/* 2944 */               if (((MoveUnits_BiggestCities)diplomacyLines.get(j)).draw2(oSB, nScale)) {
/* 2945 */                 diplomacyLines.remove(j);
/*      */               }
/* 2947 */             } catch (Exception ex) {
/* 2948 */               diplomacyLines.remove(j);
/* 2949 */               CFG.exceptionStack(ex);
/*      */             } 
/*      */           } 
/*      */           
/* 2953 */           iDiplomacyLinesSize = diplomacyLines.size();
/* 2954 */         } catch (Exception ex) {
/* 2955 */           CFG.exceptionStack(ex);
/*      */         } 
/* 2957 */       } catch (Exception ex) {
/* 2958 */         CFG.exceptionStack(ex);
/*      */       } 
/*      */       
/*      */       try {
/* 2962 */         Renderer.oSBBorder.end();
/* 2963 */       } catch (Exception ex) {
/* 2964 */         CFG.exceptionStack(ex);
/*      */       } 
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public static final void clearDiplomacyLines() {
/* 2971 */     diplomacyLines.clear();
/* 2972 */     iDiplomacyLinesSize = 0;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/* 2977 */   public static List<ProvinceAnimationDot> provinceDots = new ArrayList<>();
/* 2978 */   public static int iProvinceDotsSize = 0;
/*      */   
/*      */   public static final void addProvinceDot(int iProvinceA, Color nColor) {
/*      */     try {
/* 2982 */       for (int i = provinceDots.size() - 1; i >= 0; i--) {
/* 2983 */         if (((ProvinceAnimationDot)provinceDots.get(i)).iProvinceID == iProvinceA && ((ProvinceAnimationDot)provinceDots.get(i)).fPerc > 0.9F) {
/*      */           return;
/*      */         }
/*      */       } 
/*      */       
/* 2988 */       provinceDots.add(new ProvinceAnimationDot(iProvinceA, nColor));
/* 2989 */       iProvinceDotsSize = provinceDots.size();
/* 2990 */     } catch (Exception ex) {
/* 2991 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void addProvinceDot_Economy(int iProvinceID) {
/* 2998 */     addProvinceDot(iProvinceID, Colors.COLOR_TEXT_ECONOMY);
/*      */   }
/*      */   
/*      */   public static final void addProvinceDot_TaxEfficiency(int iProvinceID) {
/* 3002 */     addProvinceDot(iProvinceID, Colors.HOVER_YELLOW);
/*      */   }
/*      */   
/*      */   public static final void addProvinceDot_Manpower(int iProvinceID) {
/* 3006 */     addProvinceDot(iProvinceID, Game.getCiv(Game.getProvince(iProvinceID).getCivID()).getColor(1.0F));
/*      */   }
/*      */   
/*      */   public static final void addProvinceDot_GrowthRate(int iProvinceID) {
/* 3010 */     addProvinceDot(iProvinceID, Colors.COLOR_POPULATION);
/*      */   }
/*      */   
/*      */   public static final void addProvinceDot_Infrastructure(int iProvinceID) {
/* 3014 */     addProvinceDot(iProvinceID, Colors.HOVER_LEFT);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void drawProvinceDots_Just(SpriteBatch oSB, float nScale) {
/* 3020 */     if (iProvinceDotsSize > 0 && 
/* 3021 */       Game.mapScale.getCurrentScale() > Game.DRAW_INNER_BORDERS) {
/*      */       try {
/* 3023 */         oSB.setColor(Color.WHITE);
/* 3024 */         Renderer.oSBBorder.begin();
/*      */         
/*      */         try {
/* 3027 */           for (int j = iProvinceDotsSize - 1; j >= 0; j--) {
/*      */             try {
/* 3029 */               if (((ProvinceAnimationDot)provinceDots.get(j)).draw(oSB, nScale)) {
/* 3030 */                 provinceDots.remove(j);
/*      */               }
/* 3032 */             } catch (Exception ex) {
/* 3033 */               CFG.exceptionStack(ex);
/*      */             } 
/*      */           } 
/*      */           
/* 3037 */           iProvinceDotsSize = provinceDots.size();
/* 3038 */         } catch (Exception ex) {
/* 3039 */           CFG.exceptionStack(ex);
/*      */         } 
/* 3041 */       } catch (Exception ex) {
/* 3042 */         CFG.exceptionStack(ex);
/*      */       } 
/*      */       
/*      */       try {
/* 3046 */         Renderer.oSBBorder.end();
/* 3047 */       } catch (Exception ex) {
/* 3048 */         CFG.exceptionStack(ex);
/*      */       } 
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public static final void clearProvinceDots() {
/* 3055 */     provinceDots.clear();
/* 3056 */     iProvinceDotsSize = 0;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static void drawReligionConversion(SpriteBatch oSB) {
/* 3062 */     if (Game.mapScale.getCurrentScale() >= Game.DRAW_ARMY_MIN_SCALE) {
/* 3063 */       drawReligionConversion(oSB, ProvinceDrawArmy.DRAW_ARMY_ALPHA);
/*      */     
/*      */     }
/* 3066 */     else if (Game.mapTouchManager.selectMode) {
/* 3067 */       drawReligionConversion(oSB, 1.0F);
/*      */     }
/* 3069 */     else if (ProvinceDrawArmy.drawHideAnimation && Game.mapScale.getCurrentScale() >= ProvinceDrawArmy.DRAW_ARMY_MIN_SCALE_ANIMATION) {
/* 3070 */       drawReligionConversion(oSB, ProvinceDrawArmy.DRAW_ARMY_ALPHA);
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public static final void drawReligionConversion(SpriteBatch oSB, float fAlpha) {
/*      */     try {
/* 3077 */       if ((Game.getCiv(Game.player.iCivID)).convertReligion.provincesSize > 0) {
/* 3078 */         int iW = ((Image)Game.religionManager.religionImages.get(Game.getCiv(Game.player.iCivID).getReligionID())).getWidth();
/* 3079 */         int iH = ((Image)Game.religionManager.religionImages.get(Game.getCiv(Game.player.iCivID).getReligionID())).getHeight();
/*      */         
/* 3081 */         oSB.setColor(new Color(1.0F, 1.0F, 1.0F, fAlpha));
/*      */         
/* 3083 */         for (int i = 0; i < (Game.getCiv(Game.player.iCivID)).convertReligion.provincesSize; i++) {
/* 3084 */           if (Game.getProvince(((Integer)(Game.getCiv(Game.player.iCivID)).convertReligion.provinces.get(i)).intValue()).getDrawProvince()) {
/* 3085 */             drawReligionConversion(oSB, fAlpha, ((Integer)(Game.getCiv(Game.player.iCivID)).convertReligion.provinces.get(i)).intValue(), iW, iH);
/*      */           }
/*      */         } 
/*      */       } 
/* 3089 */     } catch (Exception ex) {
/* 3090 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */     
/* 3093 */     oSB.setColor(Color.WHITE);
/*      */   }
/*      */   
/*      */   private static final void drawReligionConversion(SpriteBatch oSB, float fAlpha, int provinceID, int iW, int iH) {
/*      */     try {
/* 3098 */       int iPosX = (int)((((Game.getProvince(provinceID).getCitiesSize() > 0) ? Game.getProvince(provinceID).getCity(0).getPosX() : (Game.getProvince(provinceID)).iCenterShiftX) + Game.getProvince(provinceID).getTranslateProvincePosX()) * Game.mapScale.getCurrentScale()) - iW / 2;
/* 3099 */       int iPosY = (int)((((Game.getProvince(provinceID).getCitiesSize() > 0) ? Game.getProvince(provinceID).getCity(0).getPosY() : (Game.getProvince(provinceID)).iCenterShiftY) + Game.mapCoords.getPosY()) * Game.mapScale.getCurrentScale() - (iH / 2));
/*      */       
/* 3101 */       ((Image)Game.religionManager.religionImages.get(Game.getCiv(Game.player.iCivID).getReligionID())).draw(oSB, iPosX, iPosY, iW, iH);
/* 3102 */     } catch (Exception ex) {
/* 3103 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static interface DrawProvinces {
/*      */     void draw(SpriteBatch param1SpriteBatch);
/*      */   }
/*      */   
/*      */   public static interface DrawMoveUnits {
/*      */     void drawMoveUnits(SpriteBatch param1SpriteBatch);
/*      */   }
/*      */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\map\province\ProvinceDraw.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */
