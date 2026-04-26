/*    */ package aoc.kingdoms.lukasz.menus;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*    */ import aoc.kingdoms.lukasz.map.map.Map_Data;
/*    */ import aoc.kingdoms.lukasz.menu.Menu;
/*    */ import aoc.kingdoms.lukasz.menu.View;
/*    */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitle;
/*    */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*    */ import aoc.kingdoms.lukasz.menu_element.Status;
/*    */ import aoc.kingdoms.lukasz.menu_element.button.ButtonGame2;
/*    */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ import com.badlogic.gdx.graphics.Color;
/*    */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class Init_SelectMap
/*    */   extends Menu
/*    */ {
/*    */   public Init_SelectMap() {
/* 26 */     List<MenuElement> menuElements = new ArrayList<>();
/*    */     
/* 28 */     int paddingLeft = CFG.PADDING * 2;
/* 29 */     int titleHeight = CFG.BUTTON_HEIGHT + CFG.BUTTON_HEIGHT / 2;
/*    */     
/* 31 */     int menuX = CFG.GAME_WIDTH / 10;
/* 32 */     int menuY = CFG.GAME_HEIGHT / 10;
/*    */     
/* 34 */     int buttonYPadding = CFG.PADDING * 2;
/* 35 */     int buttonY = buttonYPadding;
/*    */ 
/*    */     
/* 38 */     for (int i = 0; i < Game.map.lMaps.size(); i++) {
/* 39 */       menuElements.add(new ButtonGame2(((Map_Data)Game.map.lMaps.get(i)).Folder, 0, -1, paddingLeft, buttonY, CFG.LEFT_MENU_WIDTH - paddingLeft * 2, true) {
/* 40 */             int id = 0;
/*    */ 
/*    */             
/*    */             public void actionElement() {
/* 44 */               Game.map.setActiveMapID(this.id);
/*    */               
/* 46 */               Game.mapBG.iMapExtraScale = ((Map_Data)Game.map.lMaps.get(Game.map.getActiveMapID())).mapData.ExtraMapScale;
/* 47 */               Game.mapBG.iMapScale = (int)(((Map_Data)Game.map.lMaps.get(Game.map.getActiveMapID())).mapData.DefaultMapScale * Game.mapBG.iMapExtraScale);
/*    */               
/* 49 */               Game.menuManager.setViewIDWithoutAnimation(View.INIT_GAME_MENU);
/*    */             }
/*    */ 
/*    */             
/*    */             public void setCurrent(int nCurrent) {
/* 54 */               this.id = nCurrent;
/*    */             }
/*    */           });
/* 57 */       ((MenuElement)menuElements.get(menuElements.size() - 1)).setCurrent(i);
/* 58 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*    */     } 
/*    */     
/* 61 */     initMenu(new MenuTitle(Game.lang.get("SelectMapType"), 1.0F, titleHeight, true, true), menuX, titleHeight + menuY, CFG.LEFT_MENU_WIDTH, Math.min(buttonY, CFG.GAME_HEIGHT - titleHeight - menuY * 2), menuElements, true, false);
/*    */   }
/*    */ 
/*    */   
/*    */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 66 */     oSB.setColor(new Color(0.047058824F, 0.047058824F, 0.047058824F, 1.0F));
/* 67 */     Images.pix.draw(oSB, iTranslateX, iTranslateY, CFG.GAME_WIDTH, CFG.GAME_HEIGHT);
/*    */     
/* 69 */     oSB.setColor(new Color(1.0F, 1.0F, 1.0F, 0.2F));
/* 70 */     InitGame.background.draw(oSB, iTranslateX + (CFG.GAME_WIDTH - InitGame.backgroundWidth) / 2, iTranslateY + (CFG.GAME_HEIGHT - InitGame.backgroundHeight) / 2, InitGame.backgroundWidth, InitGame.backgroundHeight);
/*    */     
/* 72 */     oSB.setColor(Color.WHITE);
/*    */     
/* 74 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.6F));
/* 75 */     ImageManager.getImage(Images.gradientVertical).draw(oSB, iTranslateX, iTranslateY, CFG.GAME_WIDTH, CFG.PADDING * 3);
/* 76 */     ImageManager.getImage(Images.gradientVertical).draw(oSB, iTranslateX, CFG.GAME_HEIGHT - CFG.PADDING * 3 + iTranslateY, CFG.GAME_WIDTH, CFG.PADDING * 3, false, true);
/* 77 */     oSB.setColor(Color.WHITE);
/*    */     
/* 79 */     Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() - getTitle().getHeight() + iTranslateY, getWidth(), getHeight() + getTitle().getHeight() + CFG.PADDING);
/* 80 */     Renderer.drawEditorMenuBG(oSB, getPosX(), getPosY(), getWidth(), getHeight() + CFG.PADDING, iTranslateX, iTranslateY);
/* 81 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menus\Init_SelectMap.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */