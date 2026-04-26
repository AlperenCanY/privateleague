/*     */ package aoc.kingdoms.lukasz.menusMapEditor;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.jakowski.SaveLoad.SaveManager;
/*     */ import aoc.kingdoms.lukasz.map.province.ProvinceDrawDetails;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu.MenuManager;
/*     */ import aoc.kingdoms.lukasz.menu.View;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.Slider;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonMain;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ public class EditorMapEconomy
/*     */   extends Menu
/*     */ {
/*     */   public EditorMapEconomy() {
/*  26 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  28 */     menuElements.add(new ButtonMain("-", 1, -1, CFG.PADDING, CFG.GAME_HEIGHT - CFG.BUTTON_HEIGHT - CFG.PADDING, CFG.BUTTON_WIDTH, true)
/*     */         {
/*     */           public void actionElement() {
/*  31 */             EditorMapEconomy.this.getMenuElement(1).setCurrent(EditorMapEconomy.this.getMenuElement(1).getCurrent() - 1);
/*     */           }
/*     */         });
/*     */     
/*  35 */     menuElements.add(new Slider(CFG.BUTTON_WIDTH + CFG.PADDING * 2, CFG.GAME_HEIGHT - CFG.BUTTON_HEIGHT - CFG.PADDING, CFG.GAME_WIDTH - CFG.BUTTON_WIDTH * 2 - CFG.PADDING * 4, CFG.BUTTON_HEIGHT, 0, 100, 50)
/*     */         {
/*     */           public String getDrawText() {
/*  38 */             return getCurrent() + "%";
/*     */           }
/*     */ 
/*     */           
/*     */           public Color getColorLEFT() {
/*  43 */             return CFG.getGrowthRateColor(getCurrent(), 1.0F);
/*     */           }
/*     */ 
/*     */           
/*     */           public void actionElement() {
/*  48 */             EditorMapEconomy.currentEconomy = getCurrent();
/*     */           }
/*     */         });
/*     */     
/*  52 */     menuElements.add(new ButtonMain("+", 1, -1, CFG.GAME_WIDTH - CFG.PADDING - CFG.BUTTON_WIDTH, CFG.GAME_HEIGHT - CFG.BUTTON_HEIGHT - CFG.PADDING, CFG.BUTTON_WIDTH, true)
/*     */         {
/*     */           public void actionElement() {
/*  55 */             EditorMapEconomy.this.getMenuElement(1).setCurrent(EditorMapEconomy.this.getMenuElement(1).getCurrent() + 1);
/*     */           }
/*     */         });
/*     */     
/*  59 */     menuElements.add(new ButtonMain("", 1, -1, CFG.PADDING, CFG.PADDING, CFG.BUTTON_WIDTH * 2, true)
/*     */         {
/*     */           public void actionElement() {
/*  62 */             SaveManager.saveProvinceDetails();
/*     */             
/*  64 */             CFG.brushTool = false;
/*  65 */             Renderer.drawArmyInProvince = true;
/*  66 */             Game.menuManager.setViewID(View.EDITOR_MAPS_EDIT);
/*  67 */             Game.menuManager.addToast(Game.lang.get("Saved"));
/*     */           }
/*     */ 
/*     */           
/*     */           public void updateLanguage() {
/*  72 */             setText(Game.lang.get("Save"));
/*     */           }
/*     */         });
/*     */     
/*  76 */     menuElements.add(new ButtonMain("", 1, -1, CFG.GAME_WIDTH - CFG.BUTTON_WIDTH * 2 - CFG.PADDING, CFG.PADDING, CFG.BUTTON_WIDTH * 2, true, false)
/*     */         {
/*     */           public void actionElement() {
/*  79 */             CFG.brushTool = !CFG.brushTool;
/*     */           }
/*     */ 
/*     */           
/*     */           public void updateLanguage() {
/*  84 */             setText(Game.lang.get("Brush"));
/*     */           }
/*     */ 
/*     */           
/*     */           public boolean getCheckboxState() {
/*  89 */             return CFG.brushTool;
/*     */           }
/*     */         });
/*     */     
/*  93 */     menuElements.add(new ButtonMain("", 1, -1, CFG.GAME_WIDTH - CFG.BUTTON_WIDTH * 3 - CFG.PADDING * 2, CFG.PADDING, CFG.BUTTON_WIDTH, true)
/*     */         {
/*     */           public void actionElement() {
/*  96 */             EditorMapEconomy.popUndo();
/*     */           }
/*     */ 
/*     */           
/*     */           public void updateLanguage() {
/* 101 */             setText(Game.lang.get("Undo"));
/*     */           }
/*     */ 
/*     */           
/*     */           public boolean getClickable() {
/* 106 */             return (EditorMapEconomy.lUndo.size() > 0);
/*     */           }
/*     */         });
/*     */     
/* 110 */     menuElements.add(new ButtonMain("", 1, -1, CFG.PADDING * 2 + CFG.BUTTON_WIDTH * 2, CFG.PADDING, CFG.BUTTON_WIDTH * 2, true)
/*     */         {
/*     */           public void actionElement() {
/* 113 */             CFG.brushTool = false;
/* 114 */             Game.menuManager.setViewID(View.EDITOR_MAPS_EDIT);
/*     */           }
/*     */ 
/*     */           
/*     */           public void updateLanguage() {
/* 119 */             setText(Game.lang.get("Back"));
/*     */           }
/*     */         });
/*     */     
/* 123 */     menuElements.add(new ButtonMain("", 1, -1, CFG.GAME_WIDTH - CFG.BUTTON_WIDTH * 4 - CFG.PADDING * 3, CFG.PADDING, CFG.BUTTON_WIDTH, MenuManager.mapEditorDrawProvinces)
/*     */         {
/*     */           public void actionElement() {
/* 126 */             MenuManager.mapEditorDrawProvinces = !MenuManager.mapEditorDrawProvinces;
/*     */           }
/*     */ 
/*     */           
/*     */           public boolean getCheckboxState() {
/* 131 */             return MenuManager.mapEditorDrawProvinces;
/*     */           }
/*     */ 
/*     */           
/*     */           public void updateLanguage() {
/* 136 */             setText(Game.lang.get("Map"));
/*     */           }
/*     */         });
/*     */     
/* 140 */     initMenu(null, 0, 0, CFG.GAME_WIDTH, CFG.GAME_HEIGHT, menuElements, true);
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 145 */     Renderer.drawBox_EDGE_TOP_LR(oSB, Images.boxSimple, iTranslateX, iTranslateY + CFG.GAME_HEIGHT - CFG.BUTTON_HEIGHT - CFG.PADDING * 2, CFG.GAME_WIDTH, CFG.BUTTON_HEIGHT + CFG.PADDING * 2);
/*     */     
/* 147 */     Renderer.drawBox_EDGE_LorR(oSB, Images.boxSimple, iTranslateX, iTranslateY, CFG.BUTTON_WIDTH * 4 + CFG.PADDING * 3, CFG.BUTTON_HEIGHT + CFG.PADDING * 2, true, true);
/* 148 */     Renderer.drawBox_EDGE_LorR(oSB, Images.boxSimple, CFG.GAME_WIDTH - CFG.BUTTON_WIDTH * 4 - CFG.PADDING * 4 + iTranslateX, iTranslateY, CFG.BUTTON_WIDTH * 4 + CFG.PADDING * 4, CFG.BUTTON_HEIGHT + CFG.PADDING * 2, false, true);
/*     */     
/* 150 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/* 155 */   public static float currentEconomy = 50.0F;
/* 156 */   public static List<EditorMapGrowthRate.UndoGrowthRate> lUndo = new ArrayList<>();
/*     */ 
/*     */ 
/*     */   
/*     */   public static void actionUpdateData(boolean addUndo) {
/* 161 */     if (Game.iActiveProvince >= 0 && !Game.getProvince(Game.iActiveProvince).getSeaProvince()) {
/* 162 */       if (addUndo) {
/* 163 */         addUndo(Game.iActiveProvince);
/*     */       }
/*     */       
/* 166 */       (Game.getProvince(Game.iActiveProvince)).BaseDevelopment = currentEconomy + ((EditorMapEconomy_Random.iRandom > 0) ? Game.oR.nextInt(EditorMapEconomy_Random.iRandom + 1) : false);
/* 167 */       ProvinceDrawDetails.updateDrawProvinceDetails_Economy(Game.iActiveProvince);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static final void addUndo(int nProvinceID) {
/* 174 */     if (nProvinceID < 0) {
/*     */       return;
/*     */     }
/*     */     
/* 178 */     if (lUndo.size() > 0) {
/* 179 */       if (((EditorMapGrowthRate.UndoGrowthRate)lUndo.get(lUndo.size() - 1)).iProvinceID != nProvinceID && currentEconomy != Game.getProvince(nProvinceID).getGrowthRate()) {
/* 180 */         if (lUndo.size() > 50) {
/* 181 */           lUndo.remove(0);
/* 182 */           lUndo.add(new EditorMapGrowthRate.UndoGrowthRate(nProvinceID, Game.getProvince(nProvinceID).getGrowthRate()));
/*     */         } else {
/*     */           
/* 185 */           lUndo.add(new EditorMapGrowthRate.UndoGrowthRate(nProvinceID, Game.getProvince(nProvinceID).getGrowthRate()));
/*     */         }
/*     */       
/*     */       }
/* 189 */     } else if (currentEconomy != Game.getProvince(nProvinceID).getGrowthRate()) {
/* 190 */       lUndo.add(new EditorMapGrowthRate.UndoGrowthRate(nProvinceID, Game.getProvince(nProvinceID).getGrowthRate()));
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void popUndo() {
/* 195 */     if (lUndo.size() > 0) {
/* 196 */       Game.gameActiveProvince.setActiveProvinceID(((EditorMapGrowthRate.UndoGrowthRate)lUndo.get(lUndo.size() - 1)).iProvinceID);
/* 197 */       float tempCurrentGrowthRate = currentEconomy;
/* 198 */       currentEconomy = ((EditorMapGrowthRate.UndoGrowthRate)lUndo.get(lUndo.size() - 1)).fGrowthRate;
/* 199 */       actionUpdateData(false);
/* 200 */       currentEconomy = tempCurrentGrowthRate;
/*     */       
/* 202 */       if (!Game.getProvince(Game.iActiveProvince).getDrawProvince()) {
/* 203 */         Game.mapCoords.centerToProvinceID(Game.iActiveProvince);
/*     */       }
/*     */       
/* 206 */       lUndo.remove(lUndo.size() - 1);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusMapEditor\EditorMapEconomy.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */