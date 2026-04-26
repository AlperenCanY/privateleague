/*     */ package aoc.kingdoms.lukasz.menusMapEditor;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.map.terrain.Terrain;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitle;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonMain;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Line;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ public class EditorMapProvinceConnectionsList
/*     */   extends Menu
/*     */ {
/*     */   public EditorMapProvinceConnectionsList() {
/*  26 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  28 */     int paddingLeft = CFG.PADDING * 2;
/*  29 */     int titleHeight = CFG.BUTTON_HEIGHT;
/*     */     
/*  31 */     int menuWidth = CFG.LEFT_MENU_WIDTH / 2;
/*  32 */     int menuX = CFG.GAME_WIDTH - menuWidth - CFG.PADDING * 4;
/*  33 */     int menuY = CFG.PADDING * 4;
/*     */     
/*  35 */     int buttonYPadding = CFG.PADDING * 2;
/*  36 */     int buttonY = buttonYPadding;
/*     */     
/*  38 */     if (EditorMapProvinceConnections.activeProvinceID >= 0) {
/*  39 */       int i; for (i = 0; i < Game.getProvince(EditorMapProvinceConnections.activeProvinceID).getNeighboringProvincesSize(); i++) {
/*  40 */         menuElements.add(new ButtonMain("" + Game.getProvince(EditorMapProvinceConnections.activeProvinceID).getNeighboringProvinces(i), 1, -1, paddingLeft, buttonY, menuWidth - paddingLeft * 2, true)
/*     */             {
/*     */               public void actionElement() {
/*  43 */                 Game.mapCoords.centerToProvinceID(getCurrent());
/*     */               }
/*     */ 
/*     */               
/*     */               public void buildElementHover() {
/*  48 */                 List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  49 */                 List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */                 
/*  51 */                 nData.add(new MenuElement_HoverElement_Type_Text(Game.getProvince(getCurrent()).getProvinceName(), CFG.FONT_BOLD_SMALL));
/*  52 */                 nElements.add(new MenuElement_HoverElement(nData));
/*     */                 
/*  54 */                 nData.clear();
/*  55 */                 nData.add(new MenuElement_HoverElement_Type_Line());
/*  56 */                 nElements.add(new MenuElement_HoverElement(nData));
/*     */                 
/*  58 */                 nData.clear();
/*  59 */                 nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Province") + ": ", CFG.FONT_BOLD_SMALL));
/*  60 */                 nData.add(new MenuElement_HoverElement_Type_Text("" + Game.getProvince(getCurrent()).getProvinceID(), CFG.FONT_REGULAR_SMALL, Colors.BUTTON_TEXT_ACTIVE));
/*  61 */                 nElements.add(new MenuElement_HoverElement(nData));
/*     */                 
/*  63 */                 nData.clear();
/*  64 */                 nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Terrain") + ": ", CFG.FONT_BOLD_SMALL));
/*  65 */                 nData.add(new MenuElement_HoverElement_Type_Text("" + ((Terrain)Game.terrainManager.terrains.get(Game.getProvince(getCurrent()).getTerrainID())).Name, CFG.FONT_REGULAR_SMALL, Colors.BUTTON_TEXT_ACTIVE));
/*  66 */                 nElements.add(new MenuElement_HoverElement(nData));
/*     */                 
/*  68 */                 this.menuElementHover = new MenuElement_Hover(nElements);
/*     */               }
/*     */             });
/*  71 */         ((MenuElement)menuElements.get(menuElements.size() - 1)).setCurrent(Game.getProvince(EditorMapProvinceConnections.activeProvinceID).getNeighboringProvinces(i));
/*  72 */         buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */       } 
/*     */       
/*  75 */       for (i = 0; i < Game.getProvince(EditorMapProvinceConnections.activeProvinceID).getNeighboringSeaProvincesSize(); i++) {
/*  76 */         menuElements.add(new ButtonMain("" + Game.getProvince(EditorMapProvinceConnections.activeProvinceID).getNeighboringSeaProvinces(i), 1, -1, paddingLeft, buttonY, menuWidth - paddingLeft * 2, true)
/*     */             {
/*     */               public void actionElement() {
/*  79 */                 Game.mapCoords.centerToProvinceID(getCurrent());
/*     */               }
/*     */ 
/*     */               
/*     */               public void buildElementHover() {
/*  84 */                 List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  85 */                 List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */                 
/*  87 */                 nData.add(new MenuElement_HoverElement_Type_Text(Game.getProvince(getCurrent()).getProvinceName(), CFG.FONT_BOLD_SMALL));
/*  88 */                 nElements.add(new MenuElement_HoverElement(nData));
/*     */                 
/*  90 */                 nData.clear();
/*  91 */                 nData.add(new MenuElement_HoverElement_Type_Line());
/*  92 */                 nElements.add(new MenuElement_HoverElement(nData));
/*     */                 
/*  94 */                 nData.clear();
/*  95 */                 nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Province") + ": ", CFG.FONT_BOLD_SMALL));
/*  96 */                 nData.add(new MenuElement_HoverElement_Type_Text("" + Game.getProvince(getCurrent()).getProvinceID(), CFG.FONT_REGULAR_SMALL, Colors.BUTTON_TEXT_ACTIVE));
/*  97 */                 nElements.add(new MenuElement_HoverElement(nData));
/*     */                 
/*  99 */                 nData.clear();
/* 100 */                 nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Terrain") + ": ", CFG.FONT_BOLD_SMALL));
/* 101 */                 nData.add(new MenuElement_HoverElement_Type_Text("" + ((Terrain)Game.terrainManager.terrains.get(Game.getProvince(getCurrent()).getTerrainID())).Name, CFG.FONT_REGULAR_SMALL, Colors.BUTTON_TEXT_ACTIVE));
/* 102 */                 nElements.add(new MenuElement_HoverElement(nData));
/*     */                 
/* 104 */                 this.menuElementHover = new MenuElement_Hover(nElements);
/*     */               }
/*     */             });
/* 107 */         ((MenuElement)menuElements.get(menuElements.size() - 1)).setCurrent(Game.getProvince(EditorMapProvinceConnections.activeProvinceID).getNeighboringSeaProvinces(i));
/* 108 */         buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */       } 
/*     */     } 
/*     */     
/* 112 */     initMenu(new MenuTitle(Game.lang.get("Province") + ": " + EditorMapProvinceConnections.activeProvinceID, 1.0F, titleHeight, true, true), menuX, titleHeight + menuY, menuWidth, Math.min(buttonY, CFG.GAME_HEIGHT - titleHeight - menuY * 2), menuElements, (EditorMapProvinceConnections.activeProvinceID >= 0), false);
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 117 */     Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() - getTitle().getHeight() + iTranslateY, getWidth(), getHeight() + getTitle().getHeight() + CFG.PADDING);
/* 118 */     Renderer.drawEditorMenuBG(oSB, getPosX(), getPosY(), getWidth(), getHeight() + CFG.PADDING, iTranslateX, iTranslateY);
/* 119 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ 
/*     */   
/*     */   public void updateLanguage() {
/* 124 */     super.updateLanguage();
/*     */     
/* 126 */     getTitle().setText(Game.lang.get("Province") + ": " + EditorMapProvinceConnections.activeProvinceID);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusMapEditor\EditorMapProvinceConnectionsList.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */