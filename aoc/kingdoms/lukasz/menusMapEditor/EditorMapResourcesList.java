/*    */ package aoc.kingdoms.lukasz.menusMapEditor;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*    */ import aoc.kingdoms.lukasz.map.ResourcesManager;
/*    */ import aoc.kingdoms.lukasz.menu.Menu;
/*    */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitle;
/*    */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*    */ import aoc.kingdoms.lukasz.menu_element.Status;
/*    */ import aoc.kingdoms.lukasz.menu_element.button.ButtonMain;
/*    */ import aoc.kingdoms.lukasz.textures.Image;
/*    */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ 
/*    */ public class EditorMapResourcesList
/*    */   extends Menu
/*    */ {
/*    */   public EditorMapResourcesList() {
/* 21 */     List<MenuElement> menuElements = new ArrayList<>();
/*    */     
/* 23 */     int paddingLeft = CFG.PADDING * 2;
/* 24 */     int titleHeight = CFG.BUTTON_HEIGHT;
/*    */     
/* 26 */     int menuWidth = CFG.LEFT_MENU_WIDTH * 3 / 5;
/* 27 */     int menuX = CFG.GAME_WIDTH - menuWidth - CFG.PADDING * 4;
/* 28 */     int menuY = CFG.BUTTON_HEIGHT + CFG.PADDING * 4;
/*    */     
/* 30 */     int buttonYPadding = CFG.PADDING * 2;
/* 31 */     int buttonY = buttonYPadding;
/*    */     
/* 33 */     for (int i = 0; i < ResourcesManager.iResourcesSize; i++) {
/* 34 */       menuElements.add(new ButtonMain("" + ((ResourcesManager.Resources)ResourcesManager.lResources.get(i)).Name, 1, -1, paddingLeft, buttonY, menuWidth - paddingLeft * 2, true, true)
/*    */           {
/*    */             public void actionElement() {
/* 37 */               EditorMapResources.currentResourceID = getCurrent();
/*    */             }
/*    */ 
/*    */             
/*    */             public boolean getCheckboxState() {
/* 42 */               return (getCurrent() == EditorMapResources.currentResourceID);
/*    */             }
/*    */ 
/*    */             
/*    */             protected void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 47 */               super.drawText(oSB, iTranslateX, iTranslateY, isActive);
/*    */               
/* 49 */               ((Image)ResourcesManager.resourceImages.get(getCurrent())).draw(oSB, 
/* 50 */                   getPosX() + CFG.PADDING + iTranslateX, 
/* 51 */                   getPosY() + getHeight() / 2 - ((Image)ResourcesManager.resourceImages.get(getCurrent())).getHeight() / 2 + iTranslateY);
/*    */             }
/*    */           });
/* 54 */       ((MenuElement)menuElements.get(menuElements.size() - 1)).setCurrent(i);
/* 55 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*    */     } 
/*    */     
/* 58 */     initMenu(new MenuTitle(Game.lang.get("Resources"), 1.0F, titleHeight, true, true), menuX, titleHeight + menuY, menuWidth, Math.min(buttonY, CFG.GAME_HEIGHT - titleHeight - menuY * 2), menuElements, true, false);
/*    */   }
/*    */ 
/*    */   
/*    */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 63 */     Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() - getTitle().getHeight() + iTranslateY, getWidth(), getHeight() + getTitle().getHeight() + CFG.PADDING);
/* 64 */     Renderer.drawEditorMenuBG(oSB, getPosX(), getPosY(), getWidth(), getHeight() + CFG.PADDING, iTranslateX, iTranslateY);
/* 65 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*    */   }
/*    */ 
/*    */   
/*    */   public void updateLanguage() {
/* 70 */     super.updateLanguage();
/*    */     
/* 72 */     getTitle().setText(Game.lang.get("Resources"));
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusMapEditor\EditorMapResourcesList.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */