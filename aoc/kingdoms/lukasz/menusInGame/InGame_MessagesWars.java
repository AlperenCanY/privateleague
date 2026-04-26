/*    */ package aoc.kingdoms.lukasz.menusInGame;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.jakowski.Renderer.SparksAnimation;
/*    */ import aoc.kingdoms.lukasz.map.war.War;
/*    */ import aoc.kingdoms.lukasz.map.war.WarCivilization;
/*    */ import aoc.kingdoms.lukasz.map.war.WarManager;
/*    */ import aoc.kingdoms.lukasz.menu.Menu;
/*    */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*    */ import aoc.kingdoms.lukasz.menu_element.MessageWar;
/*    */ import aoc.kingdoms.lukasz.menu_element.Status;
/*    */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ import com.badlogic.gdx.graphics.Color;
/*    */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ 
/*    */ public class InGame_MessagesWars
/*    */   extends Menu {
/* 22 */   public static SparksAnimation sparksAnimation = new SparksAnimation();
/*    */   
/*    */   public InGame_MessagesWars() {
/* 25 */     List<MenuElement> menuElements = new ArrayList<>();
/*    */     
/* 27 */     int iWarsWidth = Math.min(4, Math.max((Game.getCiv(Game.player.iCivID)).diplomacy.iWarsSize, 1));
/* 28 */     int menuPadding = CFG.PADDING * 3;
/*    */     
/* 30 */     int menuWidth = ImageManager.getImage(Images.warBG).getWidth() * iWarsWidth + CFG.PADDING * (iWarsWidth - 1);
/* 31 */     int menuX = CFG.GAME_WIDTH - Game.mapBG.iMinimapWidth + Images.boxTitleBORDERWIDTH - menuWidth - menuPadding;
/* 32 */     menuWidth += ((Game.getCiv(Game.player.iCivID)).diplomacy.iWarsSize > 4) ? menuPadding : 0;
/*    */ 
/*    */     
/* 35 */     int buttonX = 0;
/* 36 */     int buttonY = CFG.PADDING / 2;
/*    */     
/* 38 */     for (int i = 0; i < (Game.getCiv(Game.player.iCivID)).diplomacy.iWarsSize; i++) {
/*    */       try {
/* 40 */         if (((War)WarManager.lWars.get((Game.getCiv(Game.player.iCivID)).diplomacy.lWars.get(i))).isAggressor(Game.player.iCivID)) {
/* 41 */           menuElements.add(new MessageWar(buttonX, buttonY, true, ((WarCivilization)((War)WarManager.lWars.get((Game.getCiv(Game.player.iCivID)).diplomacy.lWars.get(i))).lDefenders.get(0)).iCivID, (Game.getCiv(Game.player.iCivID)).diplomacy.lWars.get(i)));
/* 42 */           buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*    */         }
/* 44 */         else if (((War)WarManager.lWars.get((Game.getCiv(Game.player.iCivID)).diplomacy.lWars.get(i))).isDefender(Game.player.iCivID)) {
/* 45 */           menuElements.add(new MessageWar(buttonX, buttonY, true, ((WarCivilization)((War)WarManager.lWars.get((Game.getCiv(Game.player.iCivID)).diplomacy.lWars.get(i))).lAggressors.get(0)).iCivID, (Game.getCiv(Game.player.iCivID)).diplomacy.lWars.get(i)));
/* 46 */           buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*    */         } 
/* 48 */       } catch (Exception ex) {
/* 49 */         CFG.exceptionStack(ex);
/*    */       } 
/*    */     } 
/*    */     
/* 53 */     initMenu(null, menuX, CFG.GAME_HEIGHT - menuPadding - ImageManager.getImage(Images.warBG).getHeight(), menuWidth, 
/*    */         
/* 55 */         ImageManager.getImage(Images.warBG).getHeight() + CFG.PADDING * 4, menuElements, true);
/*    */     
/* 57 */     this.drawScrollPositionAlways = false;
/*    */   }
/*    */ 
/*    */   
/*    */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 62 */     if (getMenuElementsSize() > 0) {
/* 63 */       oSB.setColor(new Color(1.0F, 1.0F, 1.0F, 0.5F));
/* 64 */       sparksAnimation.draw2(oSB, CFG.GAME_WIDTH - Game.mapBG.iMinimapWidth + Images.boxTitleBORDERWIDTH - Images.sparkWidth * 3 / 4 + iTranslateX, CFG.GAME_HEIGHT - Images.sparkHeight * 3 / 4 + iTranslateY, Images.sparkWidth * 3 / 4, Images.sparkHeight * 3 / 4);
/* 65 */       oSB.setColor(Color.WHITE);
/*    */     } 
/*    */     
/* 68 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean getVisible() {
/* 73 */     return (super.getVisible() && Game.mapBG.getHideMenuZoomOut());
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusInGame\InGame_MessagesWars.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */