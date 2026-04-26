/*     */ package aoc.kingdoms.lukasz.menusMapEditor;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.FileManager;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Region;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.map.province.ProvinceDrawDetails;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu.View;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.Slider;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonMain;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.files.FileHandle;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class EditorMapOptimizationRegions
/*     */   extends Menu
/*     */ {
/*     */   public EditorMapOptimizationRegions() {
/*  29 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  31 */     menuElements.add(new ButtonMain("-", 1, -1, CFG.PADDING, CFG.GAME_HEIGHT - CFG.BUTTON_HEIGHT - CFG.PADDING, CFG.BUTTON_WIDTH, true)
/*     */         {
/*     */           public void actionElement() {
/*  34 */             EditorMapOptimizationRegions.this.getMenuElement(1).setCurrent(EditorMapOptimizationRegions.this.getMenuElement(1).getCurrent() - 1);
/*  35 */             EditorMapOptimizationRegions.this.getMenuElement(1).setMax(Game.regions.iRegionsSize);
/*  36 */             EditorMapOptimizationRegions.activeRegion = EditorMapOptimizationRegions.this.getMenuElement(1).getCurrent();
/*  37 */             EditorMapOptimizationRegions.this.centerToActiveRegionID();
/*     */           }
/*     */         });
/*     */     
/*  41 */     menuElements.add(new Slider("SET TO REGION ID: ", CFG.BUTTON_WIDTH + CFG.PADDING * 2, CFG.GAME_HEIGHT - CFG.BUTTON_HEIGHT - CFG.PADDING, CFG.GAME_WIDTH - CFG.BUTTON_WIDTH * 2 - CFG.PADDING * 4, CFG.BUTTON_HEIGHT, 0, Game.regions.iRegionsSize, 0)
/*     */         {
/*     */           public void actionElement() {
/*  44 */             EditorMapOptimizationRegions.activeRegion = getCurrent();
/*     */           }
/*     */         });
/*     */     
/*  48 */     menuElements.add(new ButtonMain("+", 1, -1, CFG.GAME_WIDTH - CFG.PADDING - CFG.BUTTON_WIDTH, CFG.GAME_HEIGHT - CFG.BUTTON_HEIGHT - CFG.PADDING, CFG.BUTTON_WIDTH, true)
/*     */         {
/*     */           public void actionElement() {
/*  51 */             EditorMapOptimizationRegions.this.getMenuElement(1).setCurrent(EditorMapOptimizationRegions.this.getMenuElement(1).getCurrent() + 1);
/*  52 */             EditorMapOptimizationRegions.this.getMenuElement(1).setMax(Game.regions.iRegionsSize);
/*  53 */             EditorMapOptimizationRegions.activeRegion = EditorMapOptimizationRegions.this.getMenuElement(1).getCurrent();
/*  54 */             EditorMapOptimizationRegions.this.centerToActiveRegionID();
/*     */           }
/*     */         });
/*     */     
/*  58 */     menuElements.add(new ButtonMain("", 1, -1, CFG.PADDING, CFG.PADDING, CFG.BUTTON_WIDTH * 2, true)
/*     */         {
/*     */           public void actionElement() {
/*  61 */             CFG.brushTool = false;
/*  62 */             EditorMapOptimizationRegions.saveRegions();
/*  63 */             Renderer.drawArmyInProvince = true;
/*  64 */             Game.menuManager.setViewID(View.EDITOR_MAPS_EDIT);
/*  65 */             Game.menuManager.addToast(Game.lang.get("Saved"));
/*     */           }
/*     */ 
/*     */           
/*     */           public void updateLanguage() {
/*  70 */             setText(Game.lang.get("Save"));
/*     */           }
/*     */         });
/*     */     
/*  74 */     menuElements.add(new ButtonMain("", 1, -1, CFG.GAME_WIDTH - CFG.BUTTON_WIDTH * 2 - CFG.PADDING, CFG.PADDING, CFG.BUTTON_WIDTH * 2, true, false)
/*     */         {
/*     */           public void actionElement() {
/*  77 */             CFG.brushTool = !CFG.brushTool;
/*     */           }
/*     */ 
/*     */           
/*     */           public void updateLanguage() {
/*  82 */             setText(Game.lang.get("Brush"));
/*     */           }
/*     */ 
/*     */           
/*     */           public boolean getCheckboxState() {
/*  87 */             return CFG.brushTool;
/*     */           }
/*     */         });
/*     */     
/*  91 */     menuElements.add(new ButtonMain("", 1, -1, CFG.GAME_WIDTH - CFG.BUTTON_WIDTH * 3 - CFG.PADDING * 2, CFG.PADDING, CFG.BUTTON_WIDTH, true)
/*     */         {
/*     */           public void actionElement() {
/*  94 */             EditorMapOptimizationRegions.popUndo();
/*     */           }
/*     */ 
/*     */           
/*     */           public void updateLanguage() {
/*  99 */             setText(Game.lang.get("Undo"));
/*     */           }
/*     */ 
/*     */           
/*     */           public boolean getClickable() {
/* 104 */             return (EditorMapOptimizationRegions.lUndo.size() > 0);
/*     */           }
/*     */         });
/*     */     
/* 108 */     menuElements.add(new ButtonMain("", 1, -1, CFG.PADDING * 2 + CFG.BUTTON_WIDTH * 2, CFG.PADDING, CFG.BUTTON_WIDTH * 2, true)
/*     */         {
/*     */           public void actionElement() {
/* 111 */             CFG.brushTool = false;
/* 112 */             Game.menuManager.setViewID(View.EDITOR_MAPS_EDIT);
/*     */           }
/*     */ 
/*     */           
/*     */           public void updateLanguage() {
/* 117 */             setText(Game.lang.get("Back"));
/*     */           }
/*     */         });
/*     */     
/* 121 */     initMenu(null, 0, 0, CFG.GAME_WIDTH, CFG.GAME_HEIGHT, menuElements, true);
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 126 */     Renderer.drawBox_EDGE_TOP_LR(oSB, Images.boxSimple, iTranslateX, iTranslateY + CFG.GAME_HEIGHT - CFG.BUTTON_HEIGHT - CFG.PADDING * 2, CFG.GAME_WIDTH, CFG.BUTTON_HEIGHT + CFG.PADDING * 2);
/*     */     
/* 128 */     Renderer.drawBox_EDGE_LorR(oSB, Images.boxSimple, iTranslateX, iTranslateY, CFG.BUTTON_WIDTH * 4 + CFG.PADDING * 3, CFG.BUTTON_HEIGHT + CFG.PADDING * 2, true, true);
/* 129 */     Renderer.drawBox_EDGE_LorR(oSB, Images.boxSimple, CFG.GAME_WIDTH - CFG.BUTTON_WIDTH * 3 - CFG.PADDING * 3 + iTranslateX, iTranslateY, CFG.BUTTON_WIDTH * 3 + CFG.PADDING * 3, CFG.BUTTON_HEIGHT + CFG.PADDING * 2, false, true);
/*     */     
/* 131 */     drawEditorText(oSB, iTranslateX, iTranslateY);
/*     */     
/* 133 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */   
/*     */   public final void drawEditorText(SpriteBatch oSB, int iTranslateX, int iTranslateY) {
/* 137 */     String sText = "SET TO REGION ID: " + activeRegion + ((Game.iActiveProvince >= 0) ? ("\n\nACTIVE PROVINCE REGION ID: " + Game.getRegionID(Game.iActiveProvince) + "\nNUMBER OF PROVINCES: " + ((Region)Game.regions.lRegions.get(Game.getRegionID(Game.iActiveProvince))).getProvincesSize() + "\nWIDTH: " + (((Region)Game.regions.lRegions.get(Game.getRegionID(Game.iActiveProvince))).getMaxX() - ((Region)Game.regions.lRegions.get(Game.getRegionID(Game.iActiveProvince))).getMinX()) + " [" + (int)((((Region)Game.regions.lRegions.get(Game.getRegionID(Game.iActiveProvince))).getMaxX() - ((Region)Game.regions.lRegions.get(Game.getRegionID(Game.iActiveProvince))).getMinX()) * 100.0F / Game.mapBG.getWidth()) + "%]\nHEIGHT:" + (((Region)Game.regions.lRegions.get(Game.getRegionID(Game.iActiveProvince))).getMaxY() - ((Region)Game.regions.lRegions.get(Game.getRegionID(Game.iActiveProvince))).getMinY()) + " [" + (int)((((Region)Game.regions.lRegions.get(Game.getRegionID(Game.iActiveProvince))).getMaxY() - ((Region)Game.regions.lRegions.get(Game.getRegionID(Game.iActiveProvince))).getMinY()) * 100.0F / Game.mapBG.getHeight()) + "%]") : "");
/*     */     
/* 139 */     Renderer.glyphLayout.setText(Renderer.fontMain.get(0), sText);
/*     */     
/* 141 */     oSB.setColor(new Color(1.0F, 1.0F, 1.0F, 0.6F));
/* 142 */     Renderer.drawBoxCorner(oSB, iTranslateX + CFG.PADDING * 4, iTranslateY + CFG.PADDING * 6 + CFG.BUTTON_HEIGHT, (int)Renderer.glyphLayout.width, (int)Renderer.glyphLayout.height);
/* 143 */     oSB.setColor(Color.WHITE);
/* 144 */     Renderer.drawText(oSB, sText, iTranslateX + CFG.PADDING * 4, iTranslateY + CFG.PADDING * 6 + CFG.BUTTON_HEIGHT, Colors.COLOR_TEXT_TITLE);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/* 149 */   public static int activeRegion = 0;
/* 150 */   public static List<UndoOptimizationRegions> lUndo = new ArrayList<>();
/* 151 */   public static List<Color> lColors = new ArrayList<>();
/*     */   
/*     */   public static class UndoOptimizationRegions {
/*     */     public int iProvinceID;
/*     */     public int iRegionID;
/*     */     
/*     */     public UndoOptimizationRegions(int iProvinceID, int iRegionID) {
/* 158 */       this.iProvinceID = iProvinceID;
/* 159 */       this.iRegionID = iRegionID;
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static void actionUpdateData(boolean addUndo) {
/* 166 */     if (Game.iActiveProvince >= 0) {
/* 167 */       if (addUndo) {
/* 168 */         addUndo(Game.iActiveProvince);
/*     */       }
/*     */       
/* 171 */       for (int i = 0; i < Game.regions.lRegions.size(); i++) {
/* 172 */         for (int j = 0; j < ((Region)Game.regions.lRegions.get(i)).getProvincesSize(); j++) {
/* 173 */           if (((Region)Game.regions.lRegions.get(i)).getProvince(j) == Game.iActiveProvince) {
/* 174 */             ((Region)Game.regions.lRegions.get(i)).removeProvince(j);
/* 175 */             ((Region)Game.regions.lRegions.get(i)).buildRegionBounds();
/*     */           } 
/*     */         } 
/*     */       } 
/*     */       
/* 180 */       if (activeRegion >= Game.regions.lRegions.size()) {
/* 181 */         lColors.add(CFG.getRandomColor());
/*     */         
/* 183 */         Game.regions.lRegions.add(new Region());
/* 184 */         ((Region)Game.regions.lRegions.get(Game.regions.lRegions.size() - 1)).addProvince(Game.iActiveProvince);
/* 185 */         ((Region)Game.regions.lRegions.get(Game.regions.lRegions.size() - 1)).buildRegionBounds();
/*     */         
/* 187 */         Game.regions.updateRegionsSize();
/*     */       } else {
/* 189 */         ((Region)Game.regions.lRegions.get(activeRegion)).addProvince(Game.iActiveProvince);
/* 190 */         ((Region)Game.regions.lRegions.get(activeRegion)).buildRegionBounds();
/*     */       } 
/*     */       
/* 193 */       ProvinceDrawDetails.updateDrawProvinceDetails_OptimizationRegions(Game.iActiveProvince);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static final void addUndo(int nProvinceID) {
/* 200 */     if (nProvinceID < 0) {
/*     */       return;
/*     */     }
/*     */     
/* 204 */     if (lUndo.size() > 0) {
/* 205 */       if (((UndoOptimizationRegions)lUndo.get(lUndo.size() - 1)).iProvinceID != nProvinceID && activeRegion != Game.getRegionID(nProvinceID)) {
/* 206 */         if (lUndo.size() > 50) {
/* 207 */           lUndo.remove(0);
/* 208 */           lUndo.add(new UndoOptimizationRegions(nProvinceID, Game.getRegionID(nProvinceID)));
/*     */         } else {
/*     */           
/* 211 */           lUndo.add(new UndoOptimizationRegions(nProvinceID, Game.getRegionID(nProvinceID)));
/*     */         }
/*     */       
/*     */       }
/* 215 */     } else if (activeRegion != Game.getRegionID(nProvinceID)) {
/* 216 */       lUndo.add(new UndoOptimizationRegions(nProvinceID, Game.getRegionID(nProvinceID)));
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void popUndo() {
/* 221 */     if (lUndo.size() > 0) {
/* 222 */       Game.gameActiveProvince.setActiveProvinceID(((UndoOptimizationRegions)lUndo.get(lUndo.size() - 1)).iProvinceID);
/* 223 */       int tempRegionID = activeRegion;
/* 224 */       activeRegion = ((UndoOptimizationRegions)lUndo.get(lUndo.size() - 1)).iRegionID;
/* 225 */       actionUpdateData(false);
/* 226 */       activeRegion = tempRegionID;
/*     */       
/* 228 */       if (!Game.getProvince(Game.iActiveProvince).getDrawProvince()) {
/* 229 */         Game.mapCoords.centerToProvinceID(Game.iActiveProvince);
/*     */       }
/*     */       
/* 232 */       lUndo.remove(lUndo.size() - 1);
/*     */     } 
/*     */   }
/*     */   
/*     */   private final void centerToActiveRegionID() {
/* 237 */     for (int i = 0; i < Game.getProvincesSize(); i++) {
/* 238 */       if (Game.regions.getRegionID(i) == activeRegion) {
/* 239 */         Game.mapCoords.centerToProvinceID(i);
/* 240 */         Game.iActiveProvince = i;
/*     */         
/*     */         return;
/*     */       } 
/*     */     } 
/* 245 */     Game.menuManager.addToast("0 PROVINCES");
/*     */   }
/*     */   
/*     */   protected static final void saveRegions() {
/* 249 */     FileHandle fileSave = FileManager.getSaveType("map/" + Game.map.getFile_ActiveMap_Path() + "data/" + "ProvinceOptimizationRegions.txt");
/*     */     
/* 251 */     String sLine = "";
/*     */     int i;
/* 253 */     for (i = 0; i < Game.regions.lRegions.size(); i++) {
/* 254 */       if (((Region)Game.regions.lRegions.get(i)).getProvincesSize() == 0) {
/* 255 */         Game.regions.lRegions.remove(i--);
/* 256 */         Game.regions.iRegionsSize = Game.regions.lRegions.size();
/*     */       } 
/*     */     } 
/*     */     
/* 260 */     for (i = 0; i < Game.regions.lRegions.size(); i++) {
/* 261 */       for (int j = 0; j < ((Region)Game.regions.lRegions.get(i)).getProvincesSize(); j++) {
/* 262 */         sLine = sLine + ((Region)Game.regions.lRegions.get(i)).getProvince(j) + ";";
/*     */       }
/*     */       
/* 265 */       if (i != Game.regions.lRegions.size() - 1) {
/* 266 */         sLine = sLine + "\n";
/*     */       }
/*     */     } 
/*     */     
/* 270 */     fileSave.writeString(sLine, false);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusMapEditor\EditorMapOptimizationRegions.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */