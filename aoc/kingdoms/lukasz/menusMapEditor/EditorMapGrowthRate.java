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
/*     */ 
/*     */ public class EditorMapGrowthRate
/*     */   extends Menu
/*     */ {
/*     */   public EditorMapGrowthRate() {
/*  27 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  29 */     menuElements.add(new ButtonMain("-", 1, -1, CFG.PADDING, CFG.GAME_HEIGHT - CFG.BUTTON_HEIGHT - CFG.PADDING, CFG.BUTTON_WIDTH, true)
/*     */         {
/*     */           public void actionElement() {
/*  32 */             EditorMapGrowthRate.this.getMenuElement(1).setCurrent(EditorMapGrowthRate.this.getMenuElement(1).getCurrent() - 1);
/*     */           }
/*     */         });
/*     */     
/*  36 */     menuElements.add(new Slider(CFG.BUTTON_WIDTH + CFG.PADDING * 2, CFG.GAME_HEIGHT - CFG.BUTTON_HEIGHT - CFG.PADDING, CFG.GAME_WIDTH - CFG.BUTTON_WIDTH * 2 - CFG.PADDING * 4, CFG.BUTTON_HEIGHT, 0, 100, 50)
/*     */         {
/*     */           public String getDrawText() {
/*  39 */             return getCurrent() + "%";
/*     */           }
/*     */ 
/*     */           
/*     */           public Color getColorLEFT() {
/*  44 */             return CFG.getGrowthRateColor(getCurrent(), 1.0F);
/*     */           }
/*     */ 
/*     */           
/*     */           public void actionElement() {
/*  49 */             EditorMapGrowthRate.currentGrowthRate = getCurrent();
/*     */           }
/*     */         });
/*     */     
/*  53 */     menuElements.add(new ButtonMain("+", 1, -1, CFG.GAME_WIDTH - CFG.PADDING - CFG.BUTTON_WIDTH, CFG.GAME_HEIGHT - CFG.BUTTON_HEIGHT - CFG.PADDING, CFG.BUTTON_WIDTH, true)
/*     */         {
/*     */           public void actionElement() {
/*  56 */             EditorMapGrowthRate.this.getMenuElement(1).setCurrent(EditorMapGrowthRate.this.getMenuElement(1).getCurrent() + 1);
/*     */           }
/*     */         });
/*     */     
/*  60 */     menuElements.add(new ButtonMain("", 1, -1, CFG.PADDING, CFG.PADDING, CFG.BUTTON_WIDTH * 2, true)
/*     */         {
/*     */           public void actionElement() {
/*  63 */             SaveManager.saveProvinceDetails();
/*     */             
/*  65 */             CFG.brushTool = false;
/*  66 */             Renderer.drawArmyInProvince = true;
/*  67 */             Game.menuManager.setViewID(View.EDITOR_MAPS_EDIT);
/*  68 */             Game.menuManager.addToast(Game.lang.get("Saved"));
/*     */           }
/*     */ 
/*     */           
/*     */           public void updateLanguage() {
/*  73 */             setText(Game.lang.get("Save"));
/*     */           }
/*     */         });
/*     */     
/*  77 */     menuElements.add(new ButtonMain("", 1, -1, CFG.GAME_WIDTH - CFG.BUTTON_WIDTH * 2 - CFG.PADDING, CFG.PADDING, CFG.BUTTON_WIDTH * 2, true, false)
/*     */         {
/*     */           public void actionElement() {
/*  80 */             CFG.brushTool = !CFG.brushTool;
/*     */           }
/*     */ 
/*     */           
/*     */           public void updateLanguage() {
/*  85 */             setText(Game.lang.get("Brush"));
/*     */           }
/*     */ 
/*     */           
/*     */           public boolean getCheckboxState() {
/*  90 */             return CFG.brushTool;
/*     */           }
/*     */         });
/*     */     
/*  94 */     menuElements.add(new ButtonMain("", 1, -1, CFG.GAME_WIDTH - CFG.BUTTON_WIDTH * 3 - CFG.PADDING * 2, CFG.PADDING, CFG.BUTTON_WIDTH, true)
/*     */         {
/*     */           public void actionElement() {
/*  97 */             EditorMapGrowthRate.popUndo();
/*     */           }
/*     */ 
/*     */           
/*     */           public void updateLanguage() {
/* 102 */             setText(Game.lang.get("Undo"));
/*     */           }
/*     */ 
/*     */           
/*     */           public boolean getClickable() {
/* 107 */             return (EditorMapGrowthRate.lUndo.size() > 0);
/*     */           }
/*     */         });
/* 110 */     menuElements.add(new ButtonMain("", 1, -1, CFG.GAME_WIDTH - CFG.BUTTON_WIDTH * 4 - CFG.PADDING * 3, CFG.PADDING, CFG.BUTTON_WIDTH, MenuManager.mapEditorDrawProvinces)
/*     */         {
/*     */           public void actionElement() {
/* 113 */             MenuManager.mapEditorDrawProvinces = !MenuManager.mapEditorDrawProvinces;
/*     */           }
/*     */ 
/*     */           
/*     */           public boolean getCheckboxState() {
/* 118 */             return MenuManager.mapEditorDrawProvinces;
/*     */           }
/*     */ 
/*     */           
/*     */           public void updateLanguage() {
/* 123 */             setText(Game.lang.get("Map"));
/*     */           }
/*     */         });
/*     */     
/* 127 */     menuElements.add(new ButtonMain("", 1, -1, CFG.PADDING * 2 + CFG.BUTTON_WIDTH * 2, CFG.PADDING, CFG.BUTTON_WIDTH * 2, true)
/*     */         {
/*     */           public void actionElement() {
/* 130 */             CFG.brushTool = false;
/* 131 */             Game.menuManager.setViewID(View.EDITOR_MAPS_EDIT);
/*     */           }
/*     */ 
/*     */           
/*     */           public void updateLanguage() {
/* 136 */             setText(Game.lang.get("Back"));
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
/* 155 */   public static float currentGrowthRate = 50.0F;
/* 156 */   public static List<UndoGrowthRate> lUndo = new ArrayList<>();
/*     */   
/*     */   public static class UndoGrowthRate {
/*     */     public int iProvinceID;
/*     */     public float fGrowthRate;
/*     */     
/*     */     public UndoGrowthRate(int iProvinceID, float fGrowthRate) {
/* 163 */       this.iProvinceID = iProvinceID;
/* 164 */       this.fGrowthRate = fGrowthRate;
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static void actionUpdateData(boolean addUndo) {
/* 171 */     if (Game.iActiveProvince >= 0 && !Game.getProvince(Game.iActiveProvince).getSeaProvince()) {
/* 172 */       if (addUndo) {
/* 173 */         addUndo(Game.iActiveProvince);
/*     */       }
/*     */       
/* 176 */       Game.getProvince(Game.iActiveProvince).setGrowthRate(currentGrowthRate + ((EditorMapGrowthRate_Random.iRandom > 0) ? Game.oR.nextInt(EditorMapGrowthRate_Random.iRandom + 1) : false));
/* 177 */       ProvinceDrawDetails.updateDrawProvinceDetails_GrowthRate(Game.iActiveProvince);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static final void addUndo(int nProvinceID) {
/* 184 */     if (nProvinceID < 0) {
/*     */       return;
/*     */     }
/*     */     
/* 188 */     if (lUndo.size() > 0) {
/* 189 */       if (((UndoGrowthRate)lUndo.get(lUndo.size() - 1)).iProvinceID != nProvinceID && currentGrowthRate != Game.getProvince(nProvinceID).getGrowthRate()) {
/* 190 */         if (lUndo.size() > 50) {
/* 191 */           lUndo.remove(0);
/* 192 */           lUndo.add(new UndoGrowthRate(nProvinceID, Game.getProvince(nProvinceID).getGrowthRate()));
/*     */         } else {
/*     */           
/* 195 */           lUndo.add(new UndoGrowthRate(nProvinceID, Game.getProvince(nProvinceID).getGrowthRate()));
/*     */         }
/*     */       
/*     */       }
/* 199 */     } else if (currentGrowthRate != Game.getProvince(nProvinceID).getGrowthRate()) {
/* 200 */       lUndo.add(new UndoGrowthRate(nProvinceID, Game.getProvince(nProvinceID).getGrowthRate()));
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void popUndo() {
/* 205 */     if (lUndo.size() > 0) {
/* 206 */       Game.gameActiveProvince.setActiveProvinceID(((UndoGrowthRate)lUndo.get(lUndo.size() - 1)).iProvinceID);
/* 207 */       float tempCurrentGrowthRate = currentGrowthRate;
/* 208 */       currentGrowthRate = ((UndoGrowthRate)lUndo.get(lUndo.size() - 1)).fGrowthRate;
/* 209 */       actionUpdateData(false);
/* 210 */       currentGrowthRate = tempCurrentGrowthRate;
/*     */       
/* 212 */       if (!Game.getProvince(Game.iActiveProvince).getDrawProvince()) {
/* 213 */         Game.mapCoords.centerToProvinceID(Game.iActiveProvince);
/*     */       }
/*     */       
/* 216 */       lUndo.remove(lUndo.size() - 1);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusMapEditor\EditorMapGrowthRate.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */