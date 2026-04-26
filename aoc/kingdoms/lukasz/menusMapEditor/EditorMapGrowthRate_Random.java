/*    */ package aoc.kingdoms.lukasz.menusMapEditor;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*    */ import aoc.kingdoms.lukasz.menu.Menu;
/*    */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitle;
/*    */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*    */ import aoc.kingdoms.lukasz.menu_element.Slider;
/*    */ import aoc.kingdoms.lukasz.menu_element.Status;
/*    */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ public class EditorMapGrowthRate_Random
/*    */   extends Menu
/*    */ {
/* 19 */   public static int iRandom = 0;
/*    */   
/*    */   public EditorMapGrowthRate_Random() {
/* 22 */     List<MenuElement> menuElements = new ArrayList<>();
/*    */     
/* 24 */     int paddingLeft = CFG.PADDING * 2;
/* 25 */     int titleHeight = CFG.BUTTON_HEIGHT;
/*    */     
/* 27 */     int menuWidth = CFG.LEFT_MENU_WIDTH * 3 / 5;
/* 28 */     int menuX = CFG.GAME_WIDTH - menuWidth - CFG.PADDING * 4;
/* 29 */     int menuY = CFG.BUTTON_HEIGHT + CFG.PADDING * 4;
/*    */     
/* 31 */     int buttonYPadding = CFG.PADDING * 2;
/* 32 */     int buttonY = buttonYPadding;
/*    */     
/* 34 */     menuElements.add(new Slider(paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.BUTTON_HEIGHT, 0, 20, iRandom)
/*    */         {
/*    */           public void actionElement() {
/* 37 */             EditorMapGrowthRate_Random.iRandom = getCurrent();
/*    */           }
/*    */         });
/* 40 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*    */     
/* 42 */     initMenu(new MenuTitle(Game.lang.get("Random"), 1.0F, titleHeight, true, true), menuX, titleHeight + menuY, menuWidth, Math.min(buttonY, CFG.GAME_HEIGHT - titleHeight - menuY * 2), menuElements, true, false);
/*    */   }
/*    */ 
/*    */   
/*    */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 47 */     Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() - getTitle().getHeight() + iTranslateY, getWidth(), getHeight() + getTitle().getHeight() + CFG.PADDING);
/* 48 */     Renderer.drawEditorMenuBG(oSB, getPosX(), getPosY(), getWidth(), getHeight() + CFG.PADDING, iTranslateX, iTranslateY);
/* 49 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusMapEditor\EditorMapGrowthRate_Random.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */