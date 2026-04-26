/*     */ package aoc.kingdoms.lukasz.menusMapEditor;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.jakowski.SaveLoad.SaveManager;
/*     */ import aoc.kingdoms.lukasz.map.map.GeographicalRegions;
/*     */ import aoc.kingdoms.lukasz.map.province.ProvinceDrawDetails;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu.View;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonMain;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ public class EditorMapGeoRegions
/*     */   extends Menu
/*     */ {
/*     */   public EditorMapGeoRegions() {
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
/*  63 */             EditorMapGeoRegions.popUndo();
/*     */           }
/*     */ 
/*     */           
/*     */           public void updateLanguage() {
/*  68 */             setText(Game.lang.get("Undo"));
/*     */           }
/*     */ 
/*     */           
/*     */           public boolean getClickable() {
/*  73 */             return (EditorMapGeoRegions.lUndo.size() > 0);
/*     */           }
/*     */         });
/*     */     
/*  77 */     menuElements.add(new ButtonMain(null, 1, -1, CFG.PADDING * 2 + CFG.BUTTON_WIDTH * 2, CFG.GAME_HEIGHT - CFG.BUTTON_HEIGHT - CFG.PADDING, CFG.BUTTON_WIDTH * 2, true)
/*     */         {
/*     */           public void updateLanguage() {
/*  80 */             setText(Game.lang.get("Back"));
/*     */           }
/*     */ 
/*     */           
/*     */           public void actionElement() {
/*  85 */             Game.menuManager.setViewID(View.EDITOR_MAPS_EDIT);
/*     */           }
/*     */         });
/*     */     
/*  89 */     initMenu(null, 0, 0, CFG.GAME_WIDTH, CFG.GAME_HEIGHT, menuElements, true);
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/*  94 */     ImageManager.getImage(Images.boxBIG).draw2(oSB, iTranslateX, iTranslateY + CFG.GAME_HEIGHT - CFG.BUTTON_HEIGHT - CFG.PADDING * 2 - Images.boxTitleBORDERWIDTH, CFG.BUTTON_WIDTH * 4 + CFG.PADDING * 3 + Images.boxTitleBORDERWIDTH, CFG.BUTTON_HEIGHT + CFG.PADDING * 2 + Images.boxTitleBORDERWIDTH, true, false);
/*  95 */     ImageManager.getImage(Images.boxBIG).draw2(oSB, CFG.GAME_WIDTH - CFG.BUTTON_WIDTH * 3 - CFG.PADDING * 3 - Images.boxTitleBORDERWIDTH + iTranslateX, iTranslateY, CFG.BUTTON_WIDTH * 3 + CFG.PADDING * 3 + Images.boxTitleBORDERWIDTH, CFG.BUTTON_HEIGHT + CFG.PADDING * 2 + Images.boxTitleBORDERWIDTH, false, true);
/*     */     
/*  97 */     drawEditorText(oSB, iTranslateX, iTranslateY);
/*  98 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */   
/*     */   public final void drawEditorText(SpriteBatch oSB, int iTranslateX, int iTranslateY) {
/* 102 */     String sText = "Region: " + ((GeographicalRegions.GeographicalRegion)Game.geographicalRegions.lGeographicalRegions.get(currentGeoRegionID)).sName;
/*     */     
/* 104 */     Renderer.glyphLayout.setText(Renderer.fontMain.get(0), sText);
/*     */     
/* 106 */     oSB.setColor(new Color(1.0F, 1.0F, 1.0F, 0.6F));
/* 107 */     Renderer.drawBoxCorner(oSB, iTranslateX + CFG.PADDING * 4, iTranslateY + CFG.PADDING * 4, (int)Renderer.glyphLayout.width, (int)Renderer.glyphLayout.height);
/* 108 */     oSB.setColor(Color.WHITE);
/* 109 */     Renderer.drawText(oSB, sText, iTranslateX + CFG.PADDING * 4, iTranslateY + CFG.PADDING * 4, Colors.COLOR_TEXT_TITLE);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/* 114 */   protected static int currentGeoRegionID = 1;
/* 115 */   protected static List<UndoGeoRegion> lUndo = new ArrayList<>();
/*     */   
/*     */   public static class UndoGeoRegion {
/*     */     protected int iProvinceID;
/*     */     protected int iGeoRegion;
/*     */     
/*     */     public UndoGeoRegion(int iProvinceID, int iGeoRegion) {
/* 122 */       this.iProvinceID = iProvinceID;
/* 123 */       this.iGeoRegion = iGeoRegion;
/*     */     }
/*     */   }
/*     */   
/*     */   public static void actionUpdateData(boolean addUndo) {
/* 128 */     if (Game.iActiveProvince >= 0 && !Game.getProvince(Game.iActiveProvince).getSeaProvince()) {
/* 129 */       if (addUndo) {
/* 130 */         addUndo(Game.iActiveProvince);
/*     */       }
/*     */       
/* 133 */       Game.getProvince(Game.iActiveProvince).setGeoRegion(currentGeoRegionID);
/* 134 */       ProvinceDrawDetails.updateDrawProvinceDetails_GeoRegion(Game.iActiveProvince);
/*     */     } 
/*     */   }
/*     */   
/*     */   private static final void addUndo(int nProvinceID) {
/* 139 */     if (nProvinceID < 0) {
/*     */       return;
/*     */     }
/*     */     
/* 143 */     if (lUndo.size() > 0) {
/* 144 */       if (((UndoGeoRegion)lUndo.get(lUndo.size() - 1)).iProvinceID != nProvinceID && currentGeoRegionID != Game.getProvince(nProvinceID).getGeoRegion()) {
/* 145 */         if (lUndo.size() > 50) {
/* 146 */           lUndo.remove(0);
/*     */         }
/*     */         
/* 149 */         lUndo.add(new UndoGeoRegion(nProvinceID, Game.getProvince(nProvinceID).getGeoRegion()));
/*     */       }
/*     */     
/* 152 */     } else if (currentGeoRegionID != Game.getProvince(nProvinceID).getGeoRegion()) {
/* 153 */       lUndo.add(new UndoGeoRegion(nProvinceID, Game.getProvince(nProvinceID).getGeoRegion()));
/*     */     } 
/*     */   }
/*     */   
/*     */   protected static void popUndo() {
/* 158 */     if (lUndo.size() > 0) {
/* 159 */       Game.iActiveProvince = ((UndoGeoRegion)lUndo.get(lUndo.size() - 1)).iProvinceID;
/* 160 */       currentGeoRegionID = ((UndoGeoRegion)lUndo.get(lUndo.size() - 1)).iGeoRegion;
/* 161 */       actionUpdateData(false);
/*     */       
/* 163 */       if (!Game.getProvince(Game.iActiveProvince).getDrawProvince()) {
/* 164 */         Game.mapCoords.centerToProvinceID(Game.iActiveProvince);
/*     */       }
/*     */       
/* 167 */       lUndo.remove(lUndo.size() - 1);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusMapEditor\EditorMapGeoRegions.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */