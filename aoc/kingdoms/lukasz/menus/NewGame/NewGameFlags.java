/*    */ package aoc.kingdoms.lukasz.menus.NewGame;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*    */ import aoc.kingdoms.lukasz.map.province.ProvinceBorderManager;
/*    */ import aoc.kingdoms.lukasz.menu.Colors;
/*    */ import aoc.kingdoms.lukasz.menu.Menu;
/*    */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*    */ import aoc.kingdoms.lukasz.menu_element.Status;
/*    */ import aoc.kingdoms.lukasz.menu_element.button.ButtonFlag2_CivName;
/*    */ import aoc.kingdoms.lukasz.menu_element.button.ButtonFlag2_CivName_Random;
/*    */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ import com.badlogic.gdx.graphics.Color;
/*    */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class NewGameFlags
/*    */   extends Menu
/*    */ {
/*    */   public NewGameFlags() {
/* 26 */     List<MenuElement> menuElements = new ArrayList<>();
/*    */     
/* 28 */     int buttonX = CFG.PADDING * 2;
/* 29 */     int buttonY = CFG.PADDING * 2;
/*    */     
/* 31 */     List<Integer> tCivs = new ArrayList<>();
/*    */     
/* 33 */     for (int i = 1; i < Game.getCivsSize(); i++) {
/* 34 */       if (Game.getCiv(i).getNumOfProvinces() > 0 && Game.getCiv(i).getCapitalProvinceID() >= 0) {
/* 35 */         tCivs.add(Integer.valueOf(i));
/*    */       }
/*    */     } 
/*    */     
/* 39 */     menuElements.add(new ButtonFlag2_CivName_Random(buttonX, buttonY, true));
/* 40 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING + CFG.PADDING / 2;
/*    */     
/* 42 */     while (!tCivs.isEmpty()) {
/* 43 */       int bestID = 0;
/*    */       
/* 45 */       for (int j = 1, iSize = tCivs.size(); j < iSize; j++) {
/* 46 */         if ((Game.getCiv(((Integer)tCivs.get(bestID)).intValue())).iCivRankScore < (Game.getCiv(((Integer)tCivs.get(j)).intValue())).iCivRankScore) {
/* 47 */           bestID = j;
/*    */         }
/*    */       } 
/*    */       
/* 51 */       menuElements.add(new ButtonFlag2_CivName(((Integer)tCivs.get(bestID)).intValue(), buttonX, buttonY, true)
/*    */           {
/*    */             public void actionElement() {
/* 54 */               Game.setActiveProvinceID(Game.getCiv(this.iCivID).getCapitalProvinceID());
/*    */               
/* 56 */               if (Game.iActiveProvince >= 0 && 
/* 57 */                 Game.getProvince(Game.iActiveProvince).getCivID() > 0 && 
/* 58 */                 Game.player.iCivID != Game.getProvince(Game.iActiveProvince).getCivID()) {
/* 59 */                 Game.player.iCivID = Game.getProvince(Game.iActiveProvince).getCivID();
/*    */                 
/* 61 */                 ProvinceBorderManager.action.setProvinceID(Game.iActiveProvince);
/* 62 */                 Game.mapCoords.centerToProvinceID(Game.iActiveProvince);
/*    */                 
/* 64 */                 Game.menuManager.rebuildNewGameCiv();
/*    */               } 
/*    */             }
/*    */ 
/*    */ 
/*    */ 
/*    */             
/*    */             public void buildElementHover() {
/* 72 */               this.menuElementHover = null;
/*    */             }
/*    */           });
/* 75 */       buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING + CFG.PADDING / 2;
/*    */       
/* 77 */       tCivs.remove(bestID);
/*    */       
/* 79 */       if (menuElements.size() >= GameValues.newGame.NEW_GAME_FLAGS_LIMIT) {
/*    */         break;
/*    */       }
/*    */     } 
/*    */     
/* 84 */     int menuH = ImageManager.getImage(Images.flagDiplomacyOver).getHeight() + CFG.TEXT_HEIGHT + CFG.PADDING * 2 + buttonY * 2;
/* 85 */     int buttonPlayW = ImageManager.getImage(Images.buttonPlay).getWidth() + CFG.PADDING;
/*    */     
/* 87 */     initMenu(null, buttonPlayW, CFG.GAME_HEIGHT - menuH, CFG.GAME_WIDTH - buttonPlayW * 2, menuH, menuElements, true);
/*    */     
/* 89 */     this.drawScrollPositionAlways = false;
/* 90 */     this.drawScrollPositionAlways2 = false;
/*    */   }
/*    */ 
/*    */   
/*    */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 95 */     oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, 0.65F));
/* 96 */     Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() / 2 + iTranslateY, getWidth(), getHeight() / 2);
/* 97 */     oSB.setColor(Color.WHITE);
/*    */     
/* 99 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menus\NewGame\NewGameFlags.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */