/*    */ package aoc.kingdoms.lukasz.menusEditor;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*    */ import aoc.kingdoms.lukasz.menu.Menu;
/*    */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitle;
/*    */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*    */ import aoc.kingdoms.lukasz.menu_element.Status;
/*    */ import aoc.kingdoms.lukasz.menu_element.button.ButtonMain;
/*    */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ public class GameCivsEditReligion
/*    */   extends Menu
/*    */ {
/*    */   public GameCivsEditReligion() {
/* 20 */     List<MenuElement> menuElements = new ArrayList<>();
/*    */     
/* 22 */     int paddingLeft = CFG.PADDING * 2;
/* 23 */     int titleHeight = CFG.BUTTON_HEIGHT;
/*    */     
/* 25 */     int menuX = CFG.GAME_WIDTH / 10;
/* 26 */     int menuY = CFG.GAME_HEIGHT / 10;
/*    */     
/* 28 */     int buttonYPadding = CFG.PADDING * 2;
/* 29 */     int buttonY = buttonYPadding;
/*    */     
/* 31 */     int textPosX = CFG.PADDING * 4;
/*    */ 
/*    */     
/* 34 */     for (int i = 0; i < Game.religionManager.getReligionsSize(); i++) {
/* 35 */       menuElements.add(new ButtonMain((Game.religionManager.getReligion(i)).Name, 1, textPosX, paddingLeft, buttonY, CFG.LEFT_MENU_WIDTH - paddingLeft * 2, true));
/* 36 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*    */     } 
/*    */     
/* 39 */     initMenu(new MenuTitle("", 1.0F, titleHeight, true, true), menuX, titleHeight + menuY, CFG.LEFT_MENU_WIDTH, CFG.GAME_HEIGHT - titleHeight - menuY * 2, menuElements, false);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 46 */     Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() - getTitle().getHeight() + iTranslateY, getWidth(), getHeight() + getTitle().getHeight() + CFG.PADDING);
/* 47 */     Renderer.drawEditorMenuBG(oSB, getPosX(), getPosY(), getWidth(), getHeight() + CFG.PADDING, iTranslateX, iTranslateY);
/* 48 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void updateLanguage() {
/* 55 */     super.updateLanguage();
/*    */     
/* 57 */     getTitle().setText(Game.lang.get("Religion"));
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void actionElement(int nMenuElementID) {
/* 64 */     GameCivsEdit.nCiv.ReligionID = nMenuElementID;
/* 65 */     Game.menuManager.editorGameCivsEditReligion().setVisible(false);
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusEditor\GameCivsEditReligion.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */