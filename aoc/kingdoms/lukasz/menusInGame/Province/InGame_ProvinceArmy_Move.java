/*     */ package aoc.kingdoms.lukasz.menusInGame.Province;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonGame_Style;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ public class InGame_ProvinceArmy_Move
/*     */   extends Menu
/*     */ {
/*  23 */   public long LAST_TIME_CHECK = 0L;
/*  24 */   public long TIME_CHECK = 1000L;
/*     */   
/*     */   public InGame_ProvinceArmy_Move() {
/*  27 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  29 */     int buttonX = 0;
/*  30 */     int buttonY = 0;
/*     */     
/*  32 */     int menuH = CFG.BUTTON_HEIGHT + 1;
/*     */     
/*  34 */     menuElements.add(new ButtonGame_Style(Game.lang.get("Move"), CFG.FONT_REGULAR, -1, buttonX, buttonY, CFG.BUTTON_WIDTH, CFG.BUTTON_HEIGHT, true)
/*     */         {
/*     */           public void actionElement() {
/*  37 */             Game.chooseProvinceMode = !Game.chooseProvinceMode;
/*     */             
/*  39 */             if (Game.chooseProvinceMode) {
/*  40 */               InGame_ProvinceArmy.lTimeMOVE = CFG.currentTimeMillis;
/*  41 */               InGame_ProvinceArmy.chooseProvinceExtraY = 0;
/*     */             } 
/*     */           }
/*     */ 
/*     */           
/*     */           protected Color getColor(boolean isActive) {
/*  47 */             return Game.chooseProvinceMode ? Colors.HOVER_GOLD : super.getColor(isActive);
/*     */           }
/*     */         });
/*  50 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */ 
/*     */     
/*  53 */     boolean menuVisible = false;
/*     */     
/*  55 */     if (!CFG.isDesktop() || GameValues.move.DESKTOP_SHOW_MOVE_BUTTON)
/*     */     {
/*     */ 
/*     */       
/*  59 */       if (GameValues.move.PLAYER_CAN_MOVE_ALL_ARMIES || (Game.SPECTATOR_MODE && Game.SANDBOX)) {
/*  60 */         menuVisible = true;
/*     */       } else {
/*     */         
/*  63 */         int tDivID = Game.getProvince(((Game.HoveredArmy)Game.activeArmy.get(InGame_ProvinceArmy.iActiveID)).iProvinceID).getArmyKeyID(((Game.HoveredArmy)Game.activeArmy.get(InGame_ProvinceArmy.iActiveID)).key);
/*     */         
/*  65 */         if (tDivID >= 0) {
/*  66 */           menuVisible = ((Game.getProvince(InGame_ProvinceArmy.iProvinceID).getArmy(tDivID)).civID == Game.player.iCivID || (GameValues.move.PLAYER_CAN_MOVE_VASSALS_ARMIES && Game.getCiv((Game.getProvince(InGame_ProvinceArmy.iProvinceID).getArmy(tDivID)).civID).getPuppetOfCivID() == Game.player.iCivID));
/*     */         }
/*     */       } 
/*     */     }
/*     */     
/*  71 */     initMenu(null, ImageManager.getImage(Images.title530).getWidth() + CFG.PADDING * 2 + 1, CFG.GAME_HEIGHT - menuH - CFG.PADDING, CFG.BUTTON_WIDTH + 1, menuH, menuElements, (Game.menuManager
/*     */ 
/*     */         
/*  74 */         .getVisibleInGame_ProvinceArmy() && menuVisible));
/*     */     
/*  76 */     this.drawScrollPositionAlways = false;
/*     */     
/*  78 */     this.LAST_TIME_CHECK = CFG.currentTimeMillis;
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/*  83 */     Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth() - 1, getHeight() - 1);
/*     */     
/*  85 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ 
/*     */   
/*     */   public void onHovered() {
/*  90 */     super.onHovered();
/*     */     
/*  92 */     Game.menuManager.setOrderOfMenu_InGameProvinceArmy();
/*     */   }
/*     */ 
/*     */   
/*     */   public int getMenuPosY() {
/*  97 */     return super.getMenuPosY() + InGame_ProvinceArmy.nTranslateY;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getPosY() {
/* 102 */     return super.getPosY() + InGame_ProvinceArmy.nTranslateY;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getPosX() {
/* 107 */     return super.getPosX() + InGame_ProvinceArmy.nTranslateX;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getMenuPosX() {
/* 112 */     return super.getMenuPosX() + InGame_ProvinceArmy.nTranslateX;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean getVisible() {
/* 117 */     return (super.getVisible() && Game.mapBG.getHideMenuZoomOut());
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusInGame\Province\InGame_ProvinceArmy_Move.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */