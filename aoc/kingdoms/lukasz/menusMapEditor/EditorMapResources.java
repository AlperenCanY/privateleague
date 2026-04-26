/*     */ package aoc.kingdoms.lukasz.menusMapEditor;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.jakowski.SaveLoad.SaveManager;
/*     */ import aoc.kingdoms.lukasz.map.ResourcesManager;
/*     */ import aoc.kingdoms.lukasz.map.province.ProvinceDrawDetails;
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
/*     */ 
/*     */ public class EditorMapResources
/*     */   extends Menu
/*     */ {
/*     */   public EditorMapResources() {
/*  27 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  29 */     menuElements.add(new ButtonMain(null, 1, -1, CFG.PADDING, CFG.GAME_HEIGHT - CFG.BUTTON_HEIGHT - CFG.PADDING, CFG.BUTTON_WIDTH * 2, true)
/*     */         {
/*     */           public void updateLanguage() {
/*  32 */             setText(Game.lang.get("Save"));
/*     */           }
/*     */ 
/*     */           
/*     */           public void actionElement() {
/*  37 */             SaveManager.saveProvinceDetails();
/*  38 */             Renderer.drawArmyInProvince = true;
/*  39 */             Game.menuManager.setViewID(View.EDITOR_MAPS_EDIT);
/*  40 */             Game.menuManager.addToast(Game.lang.get("Saved"));
/*     */           }
/*     */         });
/*     */     
/*  44 */     menuElements.add(new ButtonMain("", 1, -1, CFG.GAME_WIDTH - CFG.BUTTON_WIDTH * 2 - CFG.PADDING, CFG.PADDING, CFG.BUTTON_WIDTH * 2, true, false)
/*     */         {
/*     */           public void actionElement() {
/*  47 */             CFG.brushTool = !CFG.brushTool;
/*     */           }
/*     */ 
/*     */           
/*     */           public void updateLanguage() {
/*  52 */             setText(Game.lang.get("Brush"));
/*     */           }
/*     */ 
/*     */           
/*     */           public boolean getCheckboxState() {
/*  57 */             return CFG.brushTool;
/*     */           }
/*     */         });
/*     */     
/*  61 */     menuElements.add(new ButtonMain("", 1, -1, CFG.GAME_WIDTH - CFG.BUTTON_WIDTH * 3 - CFG.PADDING * 2, CFG.PADDING, CFG.BUTTON_WIDTH, true)
/*     */         {
/*     */           public void actionElement() {
/*  64 */             EditorMapResources.popUndo();
/*     */           }
/*     */ 
/*     */           
/*     */           public void updateLanguage() {
/*  69 */             setText(Game.lang.get("Undo"));
/*     */           }
/*     */ 
/*     */           
/*     */           public boolean getClickable() {
/*  74 */             return (EditorMapResources.lUndo.size() > 0);
/*     */           }
/*     */         });
/*     */     
/*  78 */     menuElements.add(new ButtonMain(null, 1, -1, CFG.PADDING * 2 + CFG.BUTTON_WIDTH * 2, CFG.GAME_HEIGHT - CFG.BUTTON_HEIGHT - CFG.PADDING, CFG.BUTTON_WIDTH * 2, true)
/*     */         {
/*     */           public void updateLanguage() {
/*  81 */             setText(Game.lang.get("Back"));
/*     */           }
/*     */ 
/*     */           
/*     */           public void actionElement() {
/*  86 */             Game.menuManager.setViewID(View.EDITOR_MAPS_EDIT);
/*     */           }
/*     */         });
/*  89 */     menuElements.add(new ButtonMain("", 1, -1, CFG.GAME_WIDTH - CFG.BUTTON_WIDTH * 4 - CFG.PADDING * 3, CFG.PADDING, CFG.BUTTON_WIDTH, MenuManager.mapEditorDrawProvinces)
/*     */         {
/*     */           public void actionElement() {
/*  92 */             MenuManager.mapEditorDrawProvinces = !MenuManager.mapEditorDrawProvinces;
/*     */           }
/*     */ 
/*     */           
/*     */           public boolean getCheckboxState() {
/*  97 */             return MenuManager.mapEditorDrawProvinces;
/*     */           }
/*     */ 
/*     */           
/*     */           public void updateLanguage() {
/* 102 */             setText(Game.lang.get("Map"));
/*     */           }
/*     */         });
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 113 */     initMenu(null, 0, 0, CFG.GAME_WIDTH, CFG.GAME_HEIGHT, menuElements, true);
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 118 */     Renderer.drawBox_EDGE_TOP_LR(oSB, Images.boxSimple, iTranslateX, iTranslateY + CFG.GAME_HEIGHT - CFG.BUTTON_HEIGHT - CFG.PADDING * 2, CFG.BUTTON_WIDTH * 4 + CFG.PADDING * 3, CFG.BUTTON_HEIGHT + CFG.PADDING * 2);
/* 119 */     Renderer.drawBox_EDGE_LorR(oSB, Images.boxSimple, CFG.GAME_WIDTH - CFG.BUTTON_WIDTH * 4 - CFG.PADDING * 4 + iTranslateX, iTranslateY, CFG.BUTTON_WIDTH * 4 + CFG.PADDING * 4, CFG.BUTTON_HEIGHT + CFG.PADDING * 2, false, true);
/*     */     
/* 121 */     drawEditorText(oSB, iTranslateX, iTranslateY);
/* 122 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */   
/*     */   public final void drawEditorText(SpriteBatch oSB, int iTranslateX, int iTranslateY) {
/* 126 */     String sText = Game.lang.get("Resource") + ": " + ((currentResourceID >= 0) ? ((ResourcesManager.Resources)ResourcesManager.lResources.get(currentResourceID)).Name : Game.lang.get("None"));
/*     */     
/* 128 */     Renderer.glyphLayout.setText(Renderer.fontMain.get(0), sText);
/*     */     
/* 130 */     oSB.setColor(new Color(1.0F, 1.0F, 1.0F, 0.6F));
/* 131 */     Renderer.drawBoxCorner(oSB, iTranslateX + CFG.PADDING * 4, iTranslateY + CFG.PADDING * 4, (int)Renderer.glyphLayout.width, (int)Renderer.glyphLayout.height);
/* 132 */     oSB.setColor(Color.WHITE);
/* 133 */     Renderer.drawText(oSB, sText, iTranslateX + CFG.PADDING * 4, iTranslateY + CFG.PADDING * 4, Colors.COLOR_TEXT_TITLE);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/* 138 */   protected static int currentResourceID = 0;
/* 139 */   protected static List<UndoResource> lUndo = new ArrayList<>();
/*     */   
/*     */   public static class UndoResource {
/*     */     protected int iProvinceID;
/*     */     protected int iResourceID;
/*     */     
/*     */     public UndoResource(int iProvinceID, int iResourceID) {
/* 146 */       this.iProvinceID = iProvinceID;
/* 147 */       this.iResourceID = iResourceID;
/*     */     }
/*     */   }
/*     */   
/*     */   public static void actionUpdateData(boolean addUndo) {
/* 152 */     if (Game.iActiveProvince >= 0 && !Game.getProvince(Game.iActiveProvince).getSeaProvince()) {
/* 153 */       if (addUndo) {
/* 154 */         addUndo(Game.iActiveProvince);
/*     */       }
/*     */       
/* 157 */       Game.getProvince(Game.iActiveProvince).setResourceID(currentResourceID);
/* 158 */       ProvinceDrawDetails.updateDrawProvinceDetails_Resource(Game.iActiveProvince);
/*     */     } 
/*     */   }
/*     */   
/*     */   private static final void addUndo(int nProvinceID) {
/* 163 */     if (nProvinceID < 0) {
/*     */       return;
/*     */     }
/*     */     
/* 167 */     if (lUndo.size() > 0) {
/* 168 */       if (((UndoResource)lUndo.get(lUndo.size() - 1)).iProvinceID != nProvinceID && currentResourceID != Game.getProvince(nProvinceID).getResourceID()) {
/* 169 */         if (lUndo.size() > 50) {
/* 170 */           lUndo.remove(0);
/*     */         }
/*     */         
/* 173 */         lUndo.add(new UndoResource(nProvinceID, Game.getProvince(nProvinceID).getResourceID()));
/*     */       }
/*     */     
/* 176 */     } else if (currentResourceID != Game.getProvince(nProvinceID).getResourceID()) {
/* 177 */       lUndo.add(new UndoResource(nProvinceID, Game.getProvince(nProvinceID).getResourceID()));
/*     */     } 
/*     */   }
/*     */   
/*     */   protected static void popUndo() {
/* 182 */     if (lUndo.size() > 0) {
/* 183 */       Game.iActiveProvince = ((UndoResource)lUndo.get(lUndo.size() - 1)).iProvinceID;
/* 184 */       currentResourceID = ((UndoResource)lUndo.get(lUndo.size() - 1)).iResourceID;
/* 185 */       actionUpdateData(false);
/*     */       
/* 187 */       if (!Game.getProvince(Game.iActiveProvince).getDrawProvince()) {
/* 188 */         Game.mapCoords.centerToProvinceID(Game.iActiveProvince);
/*     */       }
/*     */       
/* 191 */       lUndo.remove(lUndo.size() - 1);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusMapEditor\EditorMapResources.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */