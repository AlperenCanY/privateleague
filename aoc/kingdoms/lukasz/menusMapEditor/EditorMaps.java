/*     */ package aoc.kingdoms.lukasz.menusMapEditor;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.map.map.Map_Data;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu.View;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitle;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonMain;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonMainDescripted;
/*     */ import aoc.kingdoms.lukasz.menus.Dialog;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ public class EditorMaps
/*     */   extends Menu
/*     */ {
/*     */   public EditorMaps() {
/*  23 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  25 */     int paddingLeft = CFG.PADDING * 2;
/*  26 */     int titleHeight = CFG.BUTTON_HEIGHT + CFG.BUTTON_HEIGHT / 2;
/*     */     
/*  28 */     int menuX = CFG.GAME_WIDTH / 10;
/*  29 */     int menuY = CFG.GAME_HEIGHT / 10;
/*     */     
/*  31 */     int buttonYPadding = CFG.PADDING * 2;
/*  32 */     int buttonY = buttonYPadding;
/*     */     
/*  34 */     int textPosX = CFG.PADDING * 4 + ((Map_Data)Game.map.lMaps.get(0)).Icon.getWidth();
/*     */ 
/*     */     
/*  37 */     menuElements.add(new ButtonMain(null, 1, -1, paddingLeft, CFG.PADDING, CFG.LEFT_MENU_WIDTH - paddingLeft * 2, true)
/*     */         {
/*     */           public void updateLanguage() {
/*  40 */             setText(Game.lang.get("Back"));
/*     */           }
/*     */ 
/*     */           
/*     */           public void actionElement() {
/*  45 */             Game.menuManager.setViewID(View.EDITOR);
/*     */           }
/*     */         });
/*     */     
/*  49 */     menuElements.add(new ButtonMain("", 1, -1, paddingLeft, buttonY, CFG.LEFT_MENU_WIDTH - paddingLeft * 2, true)
/*     */         {
/*     */           public void actionElement() {
/*  52 */             Dialog.GO_TO_LINK = "http://www.ageofhistorygame.com/mapEditorTutorial.html";
/*  53 */             Dialog.setDialogType(Dialog.DialogType.GO_TO_LINK);
/*     */           }
/*     */ 
/*     */           
/*     */           public void updateLanguage() {
/*  58 */             setText(Game.lang.get("Tutorial"));
/*     */           }
/*     */         });
/*  61 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */ 
/*     */ 
/*     */     
/*  65 */     for (int i = 0, iSize = Game.map.lMaps.size(); i < iSize; i++) {
/*  66 */       menuElements.add(new ButtonMainDescripted(Game.lang.get("MapType") + ": " + ((Map_Data)Game.map.lMaps.get(i)).mapData.Name + " | " + ((Map_Data)Game.map.lMaps.get(i)).mapData.NumOfProvinces, Game.lang.get("Author") + ": " + ((Map_Data)Game.map.lMaps.get(i)).mapData.Author, 1, textPosX, paddingLeft, buttonY, CFG.LEFT_MENU_WIDTH - paddingLeft * 2, true, (i == Game.map.getActiveMapID()))
/*     */           {
/*     */             public void actionElement() {
/*  69 */               Game.menuManager.setViewID(View.EDITOR_MAPS_EDIT);
/*     */             }
/*     */ 
/*     */             
/*     */             protected void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/*  74 */               super.drawText(oSB, iTranslateX, iTranslateY, isActive);
/*     */               
/*  76 */               ((Map_Data)Game.map.lMaps.get(getCurrent())).Icon.draw(oSB, iTranslateX + getPosX() + CFG.PADDING * 2, iTranslateY + getPosY() + getHeight() / 2 - ((Map_Data)Game.map.lMaps.get(getCurrent())).Icon.getHeight() / 2);
/*     */             }
/*     */           });
/*  79 */       ((MenuElement)menuElements.get(menuElements.size() - 1)).setCurrent(i);
/*  80 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */     } 
/*     */ 
/*     */     
/*  84 */     buttonY += ((MenuElement)menuElements.get(0)).getHeight() + buttonYPadding;
/*     */     
/*  86 */     initMenuWithBackButton(new MenuTitle("", 1.0F, titleHeight, true, true), menuX, titleHeight + menuY, CFG.LEFT_MENU_WIDTH, Math.min(buttonY, CFG.GAME_HEIGHT - titleHeight - menuY - CFG.PADDING * 2), menuElements, false);
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/*  91 */     Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() - getTitle().getHeight() + iTranslateY, getWidth(), getHeight() + getTitle().getHeight() + CFG.PADDING);
/*  92 */     Renderer.drawEditorMenuBG(oSB, getPosX(), getPosY(), getWidth(), getHeight() + CFG.PADDING, iTranslateX, iTranslateY);
/*  93 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ 
/*     */   
/*     */   public void updateLanguage() {
/*  98 */     super.updateLanguage();
/*     */     
/* 100 */     getTitle().setText(Game.lang.get("MapEditor"));
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusMapEditor\EditorMaps.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */