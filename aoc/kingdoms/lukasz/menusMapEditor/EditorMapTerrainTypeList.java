/*    */ package aoc.kingdoms.lukasz.menusMapEditor;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*    */ import aoc.kingdoms.lukasz.map.terrain.Terrain;
/*    */ import aoc.kingdoms.lukasz.map.terrain.TerrainManager;
/*    */ import aoc.kingdoms.lukasz.menu.Menu;
/*    */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitle;
/*    */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*    */ import aoc.kingdoms.lukasz.menu_element.Status;
/*    */ import aoc.kingdoms.lukasz.menu_element.button.ButtonMain;
/*    */ import aoc.kingdoms.lukasz.textures.Image;
/*    */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ import com.badlogic.gdx.graphics.Color;
/*    */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ 
/*    */ public class EditorMapTerrainTypeList
/*    */   extends Menu {
/*    */   public EditorMapTerrainTypeList() {
/* 24 */     List<MenuElement> menuElements = new ArrayList<>();
/*    */     
/* 26 */     int paddingLeft = CFG.PADDING * 2;
/* 27 */     int titleHeight = CFG.BUTTON_HEIGHT;
/*    */     
/* 29 */     int menuWidth = CFG.LEFT_MENU_WIDTH * 3 / 5;
/* 30 */     int menuX = CFG.GAME_WIDTH - menuWidth - CFG.PADDING * 4;
/* 31 */     int menuY = CFG.BUTTON_HEIGHT + CFG.PADDING * 4;
/*    */     
/* 33 */     int buttonYPadding = CFG.PADDING * 2;
/* 34 */     int buttonY = buttonYPadding;
/*    */     
/* 36 */     for (int i = 1, iSize = Game.terrainManager.terrains.size(); i < iSize; i++) {
/* 37 */       menuElements.add(new ButtonMain("" + ((Terrain)Game.terrainManager.terrains.get(i)).Name, 1, -1, paddingLeft, buttonY, menuWidth - paddingLeft * 2, true, true)
/*    */           {
/*    */             public void actionElement() {
/* 40 */               EditorMapTerrainType.currentTerrainTypeID = getCurrent();
/*    */             }
/*    */ 
/*    */             
/*    */             public boolean getCheckboxState() {
/* 45 */               return (getCurrent() == EditorMapTerrainType.currentTerrainTypeID);
/*    */             }
/*    */ 
/*    */             
/*    */             protected void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 50 */               oSB.setColor(new Color(((Terrain)Game.terrainManager.terrains.get(getCurrent())).Color[0], ((Terrain)Game.terrainManager.terrains.get(getCurrent())).Color[1], ((Terrain)Game.terrainManager.terrains.get(getCurrent())).Color[2], 1.0F));
/* 51 */               Images.pix.draw(oSB, iTranslateX + getPosX() + CFG.PADDING, iTranslateY + getPosY() + getHeight() / 2 - CFG.TEXT_HEIGHT / 2, CFG.CIV_FLAG_WIDTH, CFG.TEXT_HEIGHT);
/* 52 */               oSB.setColor(Color.WHITE);
/*    */               
/* 54 */               super.drawText(oSB, iTranslateX, iTranslateY, isActive);
/*    */               
/* 56 */               Renderer.clipView_Start(oSB, getPosX() + getWidth() - ImageManager.getImage(Images.terrainSmall).getWidth() - CFG.PADDING + iTranslateX, CFG.GAME_HEIGHT - 
/* 57 */                   getPosY() + getHeight() / 2 - ImageManager.getImage(Images.terrainSmall).getHeight() / 2 + iTranslateY, 
/* 58 */                   ImageManager.getImage(Images.terrainSmall).getWidth(), -ImageManager.getImage(Images.terrainSmall).getHeight());
/*    */               
/* 60 */               ((Image)((List<Image>)Game.terrainManager.terrainImages.get(getCurrent())).get(0)).draw(oSB, 
/* 61 */                   getPosX() + getWidth() - ImageManager.getImage(Images.terrainSmall).getWidth() / 2 - CFG.PADDING - TerrainManager.terrainSmallWidth / 2 + iTranslateX, 
/* 62 */                   getPosY() + getHeight() / 2 - TerrainManager.terrainSmallHeight / 2 + iTranslateY, TerrainManager.terrainSmallWidth, TerrainManager.terrainSmallHeight);
/*    */ 
/*    */ 
/*    */               
/* 66 */               ImageManager.getImage(Images.terrainSmall).draw(oSB, getPosX() + getWidth() - ImageManager.getImage(Images.terrainSmall).getWidth() - CFG.PADDING + iTranslateX, 
/* 67 */                   getPosY() + getHeight() / 2 - ImageManager.getImage(Images.terrainSmall).getHeight() / 2 + iTranslateY);
/*    */               
/* 69 */               Renderer.clipView_End(oSB);
/*    */             }
/*    */           });
/* 72 */       ((MenuElement)menuElements.get(menuElements.size() - 1)).setCurrent(i);
/* 73 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*    */     } 
/*    */     
/* 76 */     initMenu(new MenuTitle(Game.lang.get("TerrainType"), 1.0F, titleHeight, true, true), menuX, titleHeight + menuY, menuWidth, Math.min(buttonY, CFG.GAME_HEIGHT - titleHeight - menuY * 2), menuElements, true, false);
/*    */   }
/*    */ 
/*    */   
/*    */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 81 */     Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() - getTitle().getHeight() + iTranslateY, getWidth(), getHeight() + getTitle().getHeight() + CFG.PADDING);
/* 82 */     Renderer.drawEditorMenuBG(oSB, getPosX(), getPosY(), getWidth(), getHeight() + CFG.PADDING, iTranslateX, iTranslateY);
/* 83 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*    */   }
/*    */ 
/*    */   
/*    */   public void updateLanguage() {
/* 88 */     super.updateLanguage();
/*    */     
/* 90 */     getTitle().setText(Game.lang.get("TerrainType"));
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusMapEditor\EditorMapTerrainTypeList.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */