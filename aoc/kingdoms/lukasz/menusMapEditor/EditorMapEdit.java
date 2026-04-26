/*     */ package aoc.kingdoms.lukasz.menusMapEditor;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.map.map.Map_Data;
/*     */ import aoc.kingdoms.lukasz.map.province.ProvinceDrawDetails;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu.View;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitle;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonMain;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ public class EditorMapEdit
/*     */   extends Menu
/*     */ {
/*     */   public EditorMapEdit() {
/*  22 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  24 */     int paddingLeft = CFG.PADDING * 2;
/*  25 */     int titleHeight = CFG.BUTTON_HEIGHT + CFG.BUTTON_HEIGHT / 2;
/*     */     
/*  27 */     int menuX = CFG.GAME_WIDTH / 10;
/*  28 */     int menuY = CFG.GAME_HEIGHT / 10;
/*     */     
/*  30 */     int buttonYPadding = CFG.PADDING * 2;
/*  31 */     int buttonY = buttonYPadding;
/*     */     
/*  33 */     int textPosX = CFG.PADDING * 4;
/*     */     
/*  35 */     menuElements.add(new ButtonMain(null, 1, -1, paddingLeft, buttonY, CFG.LEFT_MENU_WIDTH - paddingLeft * 2, true)
/*     */         {
/*     */           public void updateLanguage() {
/*  38 */             setText(Game.lang.get("Back"));
/*     */           }
/*     */ 
/*     */           
/*     */           public void actionElement() {
/*  43 */             CFG.brushTool = false;
/*  44 */             Game.menuManager.setViewID(View.EDITOR_MAPS);
/*     */           }
/*     */         });
/*  47 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */ 
/*     */     
/*  50 */     menuElements.add(new ButtonMain("", 1, textPosX, paddingLeft, buttonY, CFG.LEFT_MENU_WIDTH - paddingLeft * 2, true)
/*     */         {
/*     */           public void updateLanguage() {
/*  53 */             setText(((Map_Data)Game.map.lMaps.get(Game.map.getActiveMapID())).mapData.Name + " | " + ((Map_Data)Game.map.lMaps.get(Game.map.getActiveMapID())).mapData.NumOfProvinces + " - " + Game.lang.get("Scale") + ": " + ((Map_Data)Game.map.lMaps.get(Game.map.getActiveMapID())).mapData.DefaultMapScale);
/*     */           }
/*     */ 
/*     */ 
/*     */           
/*     */           public void actionElement() {}
/*     */ 
/*     */ 
/*     */           
/*     */           protected void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/*  63 */             super.drawText(oSB, iTranslateX + ((Map_Data)Game.map.lMaps.get(Game.map.getActiveMapID())).Icon.getWidth(), iTranslateY, isActive);
/*     */             
/*  65 */             ((Map_Data)Game.map.lMaps.get(Game.map.getActiveMapID())).Icon.draw(oSB, iTranslateX + getPosX() + CFG.PADDING * 2, iTranslateY + getPosY() + getHeight() / 2 - ((Map_Data)Game.map.lMaps.get(Game.map.getActiveMapID())).Icon.getHeight() / 2);
/*     */           }
/*     */         });
/*  68 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */     
/*  70 */     menuElements.add(new ButtonMain("", 1, textPosX, paddingLeft, buttonY, CFG.LEFT_MENU_WIDTH - paddingLeft * 2, true)
/*     */         {
/*     */           public void updateLanguage() {
/*  73 */             setText(Game.lang.get("FormableCivilizations"));
/*     */           }
/*     */ 
/*     */           
/*     */           public void actionElement() {
/*  78 */             Renderer.drawArmyInProvince = false;
/*  79 */             Game.menuManager.setViewID(View.EDITOR_MAPS_EDIT_FORMABLE_CIVS);
/*     */           }
/*     */         });
/*  82 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */     
/*  84 */     menuElements.add(new ButtonMain("", 1, textPosX, paddingLeft, buttonY, CFG.LEFT_MENU_WIDTH - paddingLeft * 2, true)
/*     */         {
/*     */           public void updateLanguage() {
/*  87 */             setText(Game.lang.get("EditConnectionsAndProvinces"));
/*     */           }
/*     */ 
/*     */           
/*     */           public void actionElement() {
/*  92 */             Renderer.drawArmyInProvince = false;
/*  93 */             ProvinceDrawDetails.updateDrawProvinceDetails_ProvinceID();
/*  94 */             Game.menuManager.setViewID(View.EDITOR_MAPS_EDIT_PROVINCE_CONNECTIONS);
/*     */           }
/*     */         });
/*  97 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */ 
/*     */     
/* 100 */     menuElements.add(new ButtonMain("", 1, textPosX, paddingLeft, buttonY, CFG.LEFT_MENU_WIDTH - paddingLeft * 2, true)
/*     */         {
/*     */           public void updateLanguage() {
/* 103 */             setText(Game.lang.get("EditSeaProvinces"));
/*     */           }
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 108 */             Renderer.drawArmyInProvince = false;
/* 109 */             ProvinceDrawDetails.updateDrawProvinceDetails_SeaProvinces();
/* 110 */             Game.menuManager.setViewID(View.EDITOR_MAPS_EDIT_SEA_PROVINCES);
/*     */           }
/*     */         });
/* 113 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */     
/* 115 */     menuElements.add(new ButtonMain("", 1, textPosX, paddingLeft, buttonY, CFG.LEFT_MENU_WIDTH - paddingLeft * 2, true)
/*     */         {
/*     */           public void updateLanguage() {
/* 118 */             setText(Game.lang.get("EditTerrainTypes"));
/*     */           }
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 125 */             Game.menuManager.setViewID(View.EDITOR_MAPS_EDIT_TERRAIN);
/*     */           }
/*     */         });
/* 128 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */     
/* 130 */     menuElements.add(new ButtonMain("", 1, textPosX, paddingLeft, buttonY, CFG.LEFT_MENU_WIDTH - paddingLeft * 2, true)
/*     */         {
/*     */           public void updateLanguage() {
/* 133 */             setText(Game.lang.get("Resources"));
/*     */           }
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 138 */             Renderer.drawArmyInProvince = false;
/* 139 */             ProvinceDrawDetails.updateDrawProvinceDetails_Resource();
/* 140 */             Game.menuManager.setViewID(View.EDITOR_MAPS_EDIT_RESOURCE);
/*     */           }
/*     */         });
/* 143 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */     
/* 145 */     menuElements.add(new ButtonMain("", 1, textPosX, paddingLeft, buttonY, CFG.LEFT_MENU_WIDTH - paddingLeft * 2, true)
/*     */         {
/*     */           public void updateLanguage() {
/* 148 */             setText(Game.lang.get("GrowthRateEditor"));
/*     */           }
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 153 */             CFG.brushTool = false;
/* 154 */             Renderer.drawArmyInProvince = false;
/* 155 */             ProvinceDrawDetails.updateDrawProvinceDetails_GrowthRate();
/* 156 */             Game.menuManager.setViewID(View.EDITOR_MAPS_EDIT_GROWTH_RATE);
/*     */           }
/*     */         });
/* 159 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */     
/* 161 */     menuElements.add(new ButtonMain("", 1, textPosX, paddingLeft, buttonY, CFG.LEFT_MENU_WIDTH - paddingLeft * 2, true)
/*     */         {
/*     */           public void updateLanguage() {
/* 164 */             setText(Game.lang.get("BaseDevelopmentLevel"));
/*     */           }
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 169 */             CFG.brushTool = false;
/* 170 */             Renderer.drawArmyInProvince = false;
/* 171 */             ProvinceDrawDetails.updateDrawProvinceDetails_Economy();
/* 172 */             Game.menuManager.setViewID(View.EDITOR_MAPS_EDIT_ECONOMY);
/*     */           }
/*     */         });
/* 175 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */     
/* 177 */     menuElements.add(new ButtonMain("", 1, textPosX, paddingLeft, buttonY, CFG.LEFT_MENU_WIDTH - paddingLeft * 2, true)
/*     */         {
/*     */           public void updateLanguage() {
/* 180 */             setText(Game.lang.get("ContinentsEditor"));
/*     */           }
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 185 */             Renderer.drawArmyInProvince = false;
/* 186 */             ProvinceDrawDetails.updateDrawProvinceDetails_Continent();
/* 187 */             Game.menuManager.setViewID(View.EDITOR_MAPS_EDIT_CONTINENTS);
/*     */           }
/*     */         });
/* 190 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */     
/* 192 */     menuElements.add(new ButtonMain("", 1, textPosX, paddingLeft, buttonY, CFG.LEFT_MENU_WIDTH - paddingLeft * 2, true)
/*     */         {
/*     */           public void updateLanguage() {
/* 195 */             setText(Game.lang.get("RegionsEditor"));
/*     */           }
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 200 */             Renderer.drawArmyInProvince = false;
/* 201 */             ProvinceDrawDetails.updateDrawProvinceDetails_GeoRegion();
/* 202 */             Game.menuManager.setViewID(View.EDITOR_MAPS_EDIT_GEO_REGION);
/*     */           }
/*     */         });
/* 205 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */     
/* 207 */     menuElements.add(new ButtonMain("", 1, textPosX, paddingLeft, buttonY, CFG.LEFT_MENU_WIDTH - paddingLeft * 2, true)
/*     */         {
/*     */           public void updateLanguage() {
/* 210 */             setText(Game.lang.get("ArmyPositionEditor"));
/*     */           }
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 215 */             Renderer.drawArmyInProvince = false;
/* 216 */             ProvinceDrawDetails.updateDrawProvinceDetails_ProvinceID();
/* 217 */             Game.menuManager.setViewID(View.EDITOR_MAPS_EDIT_ARMY_POSITION);
/*     */           }
/*     */         });
/* 220 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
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
/* 237 */     menuElements.add(new ButtonMain("", 1, textPosX, paddingLeft, buttonY, CFG.LEFT_MENU_WIDTH - paddingLeft * 2, true)
/*     */         {
/*     */           public void updateLanguage() {
/* 240 */             setText(Game.lang.get("ProvinceName"));
/*     */           }
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 245 */             Game.menuManager.setViewID(View.EDITOR_MAPS_EDIT_PROVINCE_NAMES);
/*     */           }
/*     */         });
/* 248 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */     
/* 250 */     menuElements.add(new ButtonMain("", 1, textPosX, paddingLeft, buttonY, CFG.LEFT_MENU_WIDTH - paddingLeft * 2, true)
/*     */         {
/*     */           public void updateLanguage() {
/* 253 */             setText(Game.lang.get("OptimizationRegionsEditor"));
/*     */           }
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 258 */             Renderer.drawArmyInProvince = false;
/* 259 */             ProvinceDrawDetails.updateDrawProvinceDetails_OptimizationRegions();
/* 260 */             Game.menuManager.setViewID(View.EDITOR_MAPS_EDIT_OPTIMIZATION_REGIONS);
/*     */             
/* 262 */             EditorMapOptimizationRegions.lColors.clear();
/* 263 */             for (int i = 0; i < Game.regions.iRegionsSize; i++) {
/* 264 */               EditorMapOptimizationRegions.lColors.add(CFG.getRandomColor());
/*     */             }
/*     */           }
/*     */         });
/* 268 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */     
/* 270 */     menuElements.add(new ButtonMain("", 1, textPosX, paddingLeft, buttonY, CFG.LEFT_MENU_WIDTH - paddingLeft * 2, true, true)
/*     */         {
/*     */           public void updateLanguage() {
/* 273 */             setText(Game.lang.get("GenerateSuggestedCivilizations"));
/*     */           }
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 278 */             Game.menuManager.setViewID(View.EDITOR_MAPS_EDIT_SUGGESTED_CIVILIZATIONS);
/*     */           }
/*     */         });
/* 281 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */     
/* 283 */     menuElements.add(new ButtonMain("", 1, textPosX, paddingLeft, buttonY, CFG.LEFT_MENU_WIDTH - paddingLeft * 2, false, true)
/*     */         {
/*     */           public void updateLanguage() {
/* 286 */             setText(Game.lang.get("GenerateSeaRoutes"));
/*     */           }
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*     */           public void actionElement() {}
/*     */         });
/* 294 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */     
/* 296 */     menuElements.add(new ButtonMain("", 1, textPosX, paddingLeft, buttonY, CFG.LEFT_MENU_WIDTH - paddingLeft * 2, true)
/*     */         {
/*     */           public void updateLanguage() {
/* 299 */             setText(Game.lang.get("Lines"));
/*     */           }
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 304 */             Game.menuManager.setViewID(View.EDITOR_MAPS_EDIT_LINES);
/*     */           }
/*     */         });
/* 307 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */     
/* 309 */     menuElements.add(new ButtonMain("", 1, textPosX, paddingLeft, buttonY, CFG.LEFT_MENU_WIDTH - paddingLeft * 2, false)
/*     */         {
/*     */           public void updateLanguage() {
/* 312 */             setText(Game.lang.get("Waves"));
/*     */           }
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 317 */             Game.menuManager.setViewID(View.EDITOR_MAPS_EDIT_WAVES);
/*     */           }
/*     */         });
/* 320 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */     
/* 322 */     menuElements.add(new ButtonMain(null, 1, -1, paddingLeft, buttonY, CFG.LEFT_MENU_WIDTH - paddingLeft * 2, CFG.isDesktop())
/*     */         {
/*     */           public void updateLanguage() {
/* 325 */             setText("Print Map - Scale 0.1");
/*     */           }
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 330 */             EditorMap_PrintMap.goBack = View.EDITOR_MAPS_EDIT;
/* 331 */             CFG.brushTool = false;
/* 332 */             EditorMap_PrintMap.scale = 12.5F;
/* 333 */             Game.menuManager.setViewIDWithoutAnimation(View.PRINT_A_MAP);
/*     */           }
/*     */         });
/* 336 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */     
/* 338 */     menuElements.add(new ButtonMain(null, 1, -1, paddingLeft, buttonY, CFG.LEFT_MENU_WIDTH - paddingLeft * 2, CFG.isDesktop())
/*     */         {
/*     */           public void updateLanguage() {
/* 341 */             setText("Print Map - Scale 0.25");
/*     */           }
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 346 */             EditorMap_PrintMap.goBack = View.EDITOR_MAPS_EDIT;
/* 347 */             CFG.brushTool = false;
/* 348 */             EditorMap_PrintMap.scale = 4.166667F;
/* 349 */             Game.menuManager.setViewIDWithoutAnimation(View.PRINT_A_MAP);
/*     */           }
/*     */         });
/* 352 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */     
/* 354 */     menuElements.add(new ButtonMain(null, 1, -1, paddingLeft, buttonY, CFG.LEFT_MENU_WIDTH - paddingLeft * 2, CFG.isDesktop())
/*     */         {
/*     */           public void updateLanguage() {
/* 357 */             setText("Print Map - Scale 0.5");
/*     */           }
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 362 */             EditorMap_PrintMap.goBack = View.EDITOR_MAPS_EDIT;
/* 363 */             CFG.brushTool = false;
/* 364 */             EditorMap_PrintMap.scale = 2.272727F;
/* 365 */             Game.menuManager.setViewIDWithoutAnimation(View.PRINT_A_MAP);
/*     */           }
/*     */         });
/* 368 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */     
/* 370 */     menuElements.add(new ButtonMain(null, 1, -1, paddingLeft, buttonY, CFG.LEFT_MENU_WIDTH - paddingLeft * 2, CFG.isDesktop())
/*     */         {
/*     */           public void updateLanguage() {
/* 373 */             setText("Print Map - Scale 1");
/*     */           }
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 378 */             EditorMap_PrintMap.goBack = View.EDITOR_MAPS_EDIT;
/* 379 */             CFG.brushTool = false;
/* 380 */             EditorMap_PrintMap.scale = 1.0F;
/* 381 */             Game.menuManager.setViewIDWithoutAnimation(View.PRINT_A_MAP);
/*     */           }
/*     */         });
/* 384 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */     
/* 386 */     initMenu(new MenuTitle("", 1.0F, titleHeight, true, true), menuX, titleHeight + menuY, CFG.LEFT_MENU_WIDTH, Math.min(buttonY, CFG.GAME_HEIGHT - titleHeight - menuY - CFG.PADDING * 2), menuElements, true);
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 391 */     Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() - getTitle().getHeight() + iTranslateY, getWidth(), getHeight() + getTitle().getHeight() + CFG.PADDING);
/* 392 */     Renderer.drawEditorMenuBG(oSB, getPosX(), getPosY(), getWidth(), getHeight() + CFG.PADDING, iTranslateX, iTranslateY);
/* 393 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ 
/*     */   
/*     */   public void updateLanguage() {
/* 398 */     super.updateLanguage();
/*     */     
/* 400 */     getTitle().setText(Game.lang.get("EditMap") + ": " + ((Map_Data)Game.map.lMaps.get(Game.map.getActiveMapID())).mapData.Name);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusMapEditor\EditorMapEdit.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */