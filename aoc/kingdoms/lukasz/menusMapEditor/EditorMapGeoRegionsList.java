/*    */ package aoc.kingdoms.lukasz.menusMapEditor;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*    */ import aoc.kingdoms.lukasz.map.map.GeographicalRegions;
/*    */ import aoc.kingdoms.lukasz.menu.Menu;
/*    */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitle;
/*    */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*    */ import aoc.kingdoms.lukasz.menu_element.Status;
/*    */ import aoc.kingdoms.lukasz.menu_element.button.ButtonMain;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ import com.badlogic.gdx.graphics.Color;
/*    */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ public class EditorMapGeoRegionsList
/*    */   extends Menu
/*    */ {
/*    */   public EditorMapGeoRegionsList() {
/* 23 */     List<MenuElement> menuElements = new ArrayList<>();
/*    */     
/* 25 */     int paddingLeft = CFG.PADDING * 2;
/* 26 */     int titleHeight = CFG.BUTTON_HEIGHT;
/*    */     
/* 28 */     int menuWidth = CFG.LEFT_MENU_WIDTH * 3 / 5;
/* 29 */     int menuX = CFG.GAME_WIDTH - menuWidth - CFG.PADDING * 4;
/* 30 */     int menuY = CFG.BUTTON_HEIGHT + CFG.PADDING * 5;
/*    */     
/* 32 */     int buttonYPadding = CFG.PADDING * 2;
/* 33 */     int buttonY = buttonYPadding;
/*    */     
/* 35 */     for (int i = 1, iSize = Game.geographicalRegions.lGeographicalRegions.size(); i < iSize; i++) {
/* 36 */       menuElements.add(new ButtonMain("" + ((GeographicalRegions.GeographicalRegion)Game.geographicalRegions.lGeographicalRegions.get(i)).sName, 1, -1, paddingLeft, buttonY, menuWidth - paddingLeft * 2, true, true)
/*    */           {
/*    */             public void actionElement() {
/* 39 */               EditorMapGeoRegions.currentGeoRegionID = getCurrent();
/*    */             }
/*    */ 
/*    */             
/*    */             public boolean getCheckboxState() {
/* 44 */               return (getCurrent() == EditorMapGeoRegions.currentGeoRegionID);
/*    */             }
/*    */ 
/*    */             
/*    */             protected void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 49 */               oSB.setColor(new Color(((GeographicalRegions.GeographicalRegion)Game.geographicalRegions.lGeographicalRegions.get(getCurrent())).iR / 255.0F, ((GeographicalRegions.GeographicalRegion)Game.geographicalRegions.lGeographicalRegions.get(getCurrent())).iG / 255.0F, ((GeographicalRegions.GeographicalRegion)Game.geographicalRegions.lGeographicalRegions.get(getCurrent())).iB / 255.0F, 1.0F));
/* 50 */               Images.pix.draw(oSB, iTranslateX + getPosX() + CFG.PADDING, iTranslateY + getPosY() + getHeight() / 2 - CFG.TEXT_HEIGHT / 2, CFG.CIV_FLAG_WIDTH, CFG.TEXT_HEIGHT);
/* 51 */               oSB.setColor(Color.WHITE);
/*    */               
/* 53 */               super.drawText(oSB, iTranslateX, iTranslateY, isActive);
/*    */             }
/*    */           });
/* 56 */       ((MenuElement)menuElements.get(menuElements.size() - 1)).setCurrent(i);
/* 57 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*    */     } 
/*    */     
/* 60 */     initMenu(new MenuTitle(Game.lang.get("Regions"), 1.0F, titleHeight, true, true), menuX, titleHeight + menuY, menuWidth, Math.min(buttonY, CFG.GAME_HEIGHT - titleHeight - menuY * 2), menuElements, true, false);
/*    */   }
/*    */ 
/*    */   
/*    */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 65 */     Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() - getTitle().getHeight() + iTranslateY, getWidth(), getHeight() + getTitle().getHeight() + CFG.PADDING);
/* 66 */     Renderer.drawEditorMenuBG(oSB, getPosX(), getPosY(), getWidth(), getHeight() + CFG.PADDING, iTranslateX, iTranslateY);
/* 67 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*    */   }
/*    */ 
/*    */   
/*    */   public void updateLanguage() {
/* 72 */     super.updateLanguage();
/*    */     
/* 74 */     getTitle().setText(Game.lang.get("Regions"));
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusMapEditor\EditorMapGeoRegionsList.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */