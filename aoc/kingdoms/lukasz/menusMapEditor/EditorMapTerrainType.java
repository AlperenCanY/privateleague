/*     */ package aoc.kingdoms.lukasz.menusMapEditor;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.jakowski.SaveLoad.SaveManager;
/*     */ import aoc.kingdoms.lukasz.map.province.ProvinceDrawDetails;
/*     */ import aoc.kingdoms.lukasz.map.terrain.Terrain;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu.MenuManager;
/*     */ import aoc.kingdoms.lukasz.menu.View;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonMain;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ public class EditorMapTerrainType
/*     */   extends Menu
/*     */ {
/*     */   public EditorMapTerrainType() {
/*  26 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  28 */     menuElements.add(new ButtonMain(null, 1, -1, CFG.PADDING, CFG.GAME_HEIGHT - CFG.BUTTON_HEIGHT - CFG.PADDING, CFG.BUTTON_WIDTH * 2, true)
/*     */         {
/*     */           public void updateLanguage() {
/*  31 */             setText(Game.lang.get("Save"));
/*     */           }
/*     */ 
/*     */           
/*     */           public void actionElement() {
/*  36 */             SaveManager.saveProvinceDetails();
/*  37 */             Renderer.drawArmyInProvince = true;
/*  38 */             Game.menuManager.setViewID(View.EDITOR_MAPS_EDIT);
/*  39 */             Game.menuManager.addToast(Game.lang.get("Saved"));
/*     */           }
/*     */         });
/*     */     
/*  43 */     menuElements.add(new ButtonMain("", 1, -1, CFG.GAME_WIDTH - CFG.BUTTON_WIDTH * 2 - CFG.PADDING, CFG.PADDING, CFG.BUTTON_WIDTH * 2, true, false)
/*     */         {
/*     */           public void actionElement() {
/*  46 */             CFG.brushTool = !CFG.brushTool;
/*     */           }
/*     */ 
/*     */           
/*     */           public void updateLanguage() {
/*  51 */             setText(Game.lang.get("Brush"));
/*     */           }
/*     */ 
/*     */           
/*     */           public boolean getCheckboxState() {
/*  56 */             return CFG.brushTool;
/*     */           }
/*     */         });
/*     */     
/*  60 */     menuElements.add(new ButtonMain("", 1, -1, CFG.GAME_WIDTH - CFG.BUTTON_WIDTH * 3 - CFG.PADDING * 2, CFG.PADDING, CFG.BUTTON_WIDTH, true)
/*     */         {
/*     */           public void actionElement() {
/*  63 */             EditorMapTerrainType.popUndo();
/*     */           }
/*     */ 
/*     */           
/*     */           public void updateLanguage() {
/*  68 */             setText(Game.lang.get("Undo"));
/*     */           }
/*     */ 
/*     */           
/*     */           public boolean getClickable() {
/*  73 */             return (EditorMapTerrainType.lUndo.size() > 0);
/*     */           }
/*     */         });
/*  76 */     menuElements.add(new ButtonMain("", 1, -1, CFG.GAME_WIDTH - CFG.BUTTON_WIDTH * 4 - CFG.PADDING * 3, CFG.PADDING, CFG.BUTTON_WIDTH, MenuManager.mapEditorDrawProvinces)
/*     */         {
/*     */           public void actionElement() {
/*  79 */             MenuManager.mapEditorDrawProvinces = !MenuManager.mapEditorDrawProvinces;
/*     */           }
/*     */ 
/*     */           
/*     */           public boolean getCheckboxState() {
/*  84 */             return MenuManager.mapEditorDrawProvinces;
/*     */           }
/*     */ 
/*     */           
/*     */           public void updateLanguage() {
/*  89 */             setText(Game.lang.get("Map"));
/*     */           }
/*     */         });
/*     */     
/*  93 */     menuElements.add(new ButtonMain(null, 1, -1, CFG.PADDING * 2 + CFG.BUTTON_WIDTH * 2, CFG.GAME_HEIGHT - CFG.BUTTON_HEIGHT - CFG.PADDING, CFG.BUTTON_WIDTH * 2, true)
/*     */         {
/*     */           public void updateLanguage() {
/*  96 */             setText(Game.lang.get("Back"));
/*     */           }
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 101 */             Game.menuManager.setViewID(View.EDITOR_MAPS_EDIT);
/*     */           }
/*     */         });
/*     */     
/* 105 */     initMenu(null, 0, 0, CFG.GAME_WIDTH, CFG.GAME_HEIGHT, menuElements, true);
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 110 */     Renderer.drawBox_EDGE_TOP_LR(oSB, Images.boxSimple, iTranslateX, iTranslateY + CFG.GAME_HEIGHT - CFG.BUTTON_HEIGHT - CFG.PADDING * 2, CFG.BUTTON_WIDTH * 4 + CFG.PADDING * 3, CFG.BUTTON_HEIGHT + CFG.PADDING * 2);
/* 111 */     Renderer.drawBox_EDGE_LorR(oSB, Images.boxSimple, CFG.GAME_WIDTH - CFG.BUTTON_WIDTH * 4 - CFG.PADDING * 4 + iTranslateX, iTranslateY, CFG.BUTTON_WIDTH * 4 + CFG.PADDING * 4, CFG.BUTTON_HEIGHT + CFG.PADDING * 2, false, true);
/*     */     
/* 113 */     drawEditorText(oSB, iTranslateX, iTranslateY);
/* 114 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */   
/*     */   public final void drawEditorText(SpriteBatch oSB, int iTranslateX, int iTranslateY) {
/* 118 */     String sText = Game.lang.get("Terrain") + ": " + ((Terrain)Game.terrainManager.terrains.get(currentTerrainTypeID)).Name;
/*     */     
/* 120 */     Renderer.glyphLayout.setText(Renderer.fontMain.get(0), sText);
/*     */     
/* 122 */     oSB.setColor(new Color(1.0F, 1.0F, 1.0F, 0.6F));
/* 123 */     Renderer.drawBoxCorner(oSB, iTranslateX + CFG.PADDING * 4, iTranslateY + CFG.PADDING * 4, (int)Renderer.glyphLayout.width, (int)Renderer.glyphLayout.height);
/* 124 */     oSB.setColor(Color.WHITE);
/* 125 */     Renderer.drawText(oSB, sText, iTranslateX + CFG.PADDING * 4, iTranslateY + CFG.PADDING * 4, Colors.COLOR_TEXT_TITLE);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/* 130 */   protected static int currentTerrainTypeID = 1;
/* 131 */   protected static List<UndoTerrain> lUndo = new ArrayList<>();
/*     */   
/*     */   public static class UndoTerrain {
/*     */     protected int iProvinceID;
/*     */     protected int iTerrainID;
/*     */     
/*     */     public UndoTerrain(int iProvinceID, int iTerrainID) {
/* 138 */       this.iProvinceID = iProvinceID;
/* 139 */       this.iTerrainID = iTerrainID;
/*     */     }
/*     */   }
/*     */   
/*     */   public static void actionUpdateData(boolean addUndo) {
/* 144 */     if (Game.iActiveProvince >= 0 && !Game.getProvince(Game.iActiveProvince).getSeaProvince()) {
/* 145 */       if (addUndo) {
/* 146 */         addUndo(Game.iActiveProvince);
/*     */       }
/*     */       
/* 149 */       Game.getProvince(Game.iActiveProvince).setTerrainID(currentTerrainTypeID);
/* 150 */       ProvinceDrawDetails.updateDrawProvinceDetails_Terrain(Game.iActiveProvince);
/*     */     } 
/*     */   }
/*     */   
/*     */   private static final void addUndo(int nProvinceID) {
/* 155 */     if (nProvinceID < 0) {
/*     */       return;
/*     */     }
/*     */     
/* 159 */     if (lUndo.size() > 0) {
/* 160 */       if (((UndoTerrain)lUndo.get(lUndo.size() - 1)).iProvinceID != nProvinceID && currentTerrainTypeID != Game.getProvince(nProvinceID).getTerrainID()) {
/* 161 */         if (lUndo.size() > 50) {
/* 162 */           lUndo.remove(0);
/*     */         }
/*     */         
/* 165 */         lUndo.add(new UndoTerrain(nProvinceID, Game.getProvince(nProvinceID).getTerrainID()));
/*     */       }
/*     */     
/* 168 */     } else if (currentTerrainTypeID != Game.getProvince(nProvinceID).getTerrainID()) {
/* 169 */       lUndo.add(new UndoTerrain(nProvinceID, Game.getProvince(nProvinceID).getTerrainID()));
/*     */     } 
/*     */   }
/*     */   
/*     */   protected static void popUndo() {
/* 174 */     if (lUndo.size() > 0) {
/* 175 */       Game.iActiveProvince = ((UndoTerrain)lUndo.get(lUndo.size() - 1)).iProvinceID;
/* 176 */       currentTerrainTypeID = ((UndoTerrain)lUndo.get(lUndo.size() - 1)).iTerrainID;
/* 177 */       actionUpdateData(false);
/*     */       
/* 179 */       if (!Game.getProvince(Game.iActiveProvince).getDrawProvince()) {
/* 180 */         Game.mapCoords.centerToProvinceID(Game.iActiveProvince);
/*     */       }
/*     */       
/* 183 */       lUndo.remove(lUndo.size() - 1);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusMapEditor\EditorMapTerrainType.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */