/*     */ package aoc.kingdoms.lukasz.menusMapEditor;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.jakowski.SaveLoad.SaveManager;
/*     */ import aoc.kingdoms.lukasz.map.FormableCivManager;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu.View;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonMain;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ public class EditorMap_FormableCiv
/*     */   extends Menu
/*     */ {
/*     */   public static boolean drawMap = true;
/*     */   
/*     */   public EditorMap_FormableCiv() {
/*  25 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  27 */     menuElements.add(new ButtonMain(null, 1, -1, CFG.PADDING, CFG.GAME_HEIGHT - CFG.BUTTON_HEIGHT - CFG.PADDING, CFG.BUTTON_WIDTH * 2, true)
/*     */         {
/*     */           public void updateLanguage() {
/*  30 */             setText(Game.lang.get("Save"));
/*     */           }
/*     */ 
/*     */           
/*     */           public void actionElement() {
/*  35 */             if (FormableCivManager.activeFormableCiv.FormableCivTag == null) {
/*  36 */               Game.menuManager.addToast_Error(Game.lang.get("SelectCivilization") + ": " + Game.lang.get("FormableCivilization"));
/*     */             }
/*  38 */             else if (FormableCivManager.activeFormableCiv.ClaimantsTag.size() == 0) {
/*  39 */               Game.menuManager.addToast_Error(Game.lang.get("SelectCivilization") + ": " + Game.lang.get("Claimants"));
/*     */             }
/*  41 */             else if (FormableCivManager.activeFormableCiv.Provinces.size() == 0) {
/*  42 */               Game.menuManager.addToast_Error(Game.lang.get("NumberOfProvinces") + ": " + FormableCivManager.activeFormableCiv.Provinces.size());
/*     */             }
/*  44 */             else if (FormableCivManager.activeFormableCiv.CapitalProvinceID < 0) {
/*  45 */               Game.menuManager.addToast_Error(Game.lang.get("SelectCapital"));
/*     */             } else {
/*     */               
/*  48 */               CFG.brushTool = false;
/*  49 */               SaveManager.saveFormableCiv();
/*  50 */               Renderer.drawArmyInProvince = true;
/*  51 */               Game.menuManager.setViewID(View.EDITOR_MAPS_EDIT_FORMABLE_CIVS);
/*  52 */               Game.menuManager.addToast(Game.lang.get("Saved"));
/*     */             } 
/*     */           }
/*     */         });
/*     */     
/*  57 */     menuElements.add(new ButtonMain("", 1, -1, CFG.GAME_WIDTH - CFG.BUTTON_WIDTH * 2 - CFG.PADDING, CFG.PADDING, CFG.BUTTON_WIDTH * 2, true, false)
/*     */         {
/*     */           public void actionElement() {
/*  60 */             CFG.brushTool = !CFG.brushTool;
/*     */           }
/*     */ 
/*     */           
/*     */           public void updateLanguage() {
/*  65 */             setText(Game.lang.get("Brush"));
/*     */           }
/*     */ 
/*     */           
/*     */           public boolean getCheckboxState() {
/*  70 */             return CFG.brushTool;
/*     */           }
/*     */         });
/*     */     
/*  74 */     menuElements.add(new ButtonMain("", 1, -1, CFG.GAME_WIDTH - CFG.BUTTON_WIDTH * 3 - CFG.PADDING * 2, CFG.PADDING, CFG.BUTTON_WIDTH, true, CFG.selectMode)
/*     */         {
/*     */           public void actionElement() {
/*  77 */             CFG.selectMode = !CFG.selectMode;
/*     */           }
/*     */ 
/*     */           
/*     */           public void updateLanguage() {
/*  82 */             setText(Game.lang.get("Select"));
/*     */           }
/*     */ 
/*     */           
/*     */           public boolean getCheckboxState() {
/*  87 */             return CFG.selectMode;
/*     */           }
/*     */         });
/*     */     
/*  91 */     menuElements.add(new ButtonMain("", 1, -1, CFG.GAME_WIDTH - CFG.BUTTON_WIDTH * 5 - CFG.PADDING * 3, CFG.PADDING, CFG.BUTTON_WIDTH * 2, true, drawMap)
/*     */         {
/*     */           public void actionElement() {
/*  94 */             EditorMap_FormableCiv.drawMap = !EditorMap_FormableCiv.drawMap;
/*     */           }
/*     */ 
/*     */           
/*     */           public void updateLanguage() {
/*  99 */             setText(Game.lang.get("FillTheMap"));
/*     */           }
/*     */ 
/*     */           
/*     */           public boolean getCheckboxState() {
/* 104 */             return EditorMap_FormableCiv.drawMap;
/*     */           }
/*     */         });
/*     */     
/* 108 */     menuElements.add(new ButtonMain(null, 1, -1, CFG.PADDING * 2 + CFG.BUTTON_WIDTH * 2, CFG.GAME_HEIGHT - CFG.BUTTON_HEIGHT - CFG.PADDING, CFG.BUTTON_WIDTH, true)
/*     */         {
/*     */           public void updateLanguage() {
/* 111 */             setText(Game.lang.get("Back"));
/*     */           }
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 116 */             CFG.brushTool = false;
/* 117 */             Renderer.drawArmyInProvince = true;
/* 118 */             Game.menuManager.setViewID(View.EDITOR_MAPS_EDIT_FORMABLE_CIVS);
/*     */           }
/*     */         });
/*     */     
/* 122 */     initMenu(null, 0, 0, CFG.GAME_WIDTH, CFG.GAME_HEIGHT, menuElements, true);
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 127 */     Renderer.drawBox_EDGE_TOP_LR(oSB, Images.boxSimple, iTranslateX, iTranslateY + CFG.GAME_HEIGHT - CFG.BUTTON_HEIGHT - CFG.PADDING * 2, CFG.BUTTON_WIDTH * 3 + CFG.PADDING * 3, CFG.BUTTON_HEIGHT + CFG.PADDING * 2);
/* 128 */     Renderer.drawBox_EDGE_LorR(oSB, Images.boxSimple, CFG.GAME_WIDTH - CFG.BUTTON_WIDTH * 5 - CFG.PADDING * 5 + iTranslateX, iTranslateY, CFG.BUTTON_WIDTH * 5 + CFG.PADDING * 5, CFG.BUTTON_HEIGHT + CFG.PADDING * 2, false, true);
/*     */     
/* 130 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusMapEditor\EditorMap_FormableCiv.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */