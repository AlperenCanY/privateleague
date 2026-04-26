/*     */ package aoc.kingdoms.lukasz.menusInGame.Province;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.Button_PinnedArmy_Province;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ public class InGame_ProvinceInfo_Army
/*     */   extends Menu
/*     */ {
/*  19 */   public long LAST_TIME_CHECK = 0L;
/*  20 */   public long TIME_CHECK = 1000L;
/*     */   
/*     */   public InGame_ProvinceInfo_Army() {
/*  23 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  25 */     int buttonX = 0;
/*  26 */     int buttonY = 0;
/*     */     
/*  28 */     int menuH = ImageManager.getImage(Images.pinnedGeneralFrame).getHeight() + 1;
/*     */     
/*  30 */     if (InGame_ProvinceInfo.iProvinceID >= 0) {
/*     */       try {
/*  32 */         if (!Game.FOG_OF_WAR || Game.getProvince(InGame_ProvinceInfo.iProvinceID).getFogDrawArmy()) {
/*  33 */           int i; for (i = 0; i < Game.getProvince(InGame_ProvinceInfo.iProvinceID).getArmySize(); i++) {
/*  34 */             if ((Game.getProvince(InGame_ProvinceInfo.iProvinceID).getArmy(i)).civID == Game.player.iCivID) {
/*  35 */               menuElements.add(new Button_PinnedArmy_Province((Game.getProvince(InGame_ProvinceInfo.iProvinceID).getArmy(i)).civID, (Game.getProvince(InGame_ProvinceInfo.iProvinceID).getArmy(i)).key, buttonX, buttonY, InGame_ProvinceInfo.iProvinceID));
/*  36 */               buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */             } 
/*     */           } 
/*     */           
/*  40 */           for (i = 0; i < Game.getProvince(InGame_ProvinceInfo.iProvinceID).getArmySize(); i++) {
/*  41 */             if ((Game.getProvince(InGame_ProvinceInfo.iProvinceID).getArmy(i)).civID != Game.player.iCivID) {
/*  42 */               menuElements.add(new Button_PinnedArmy_Province((Game.getProvince(InGame_ProvinceInfo.iProvinceID).getArmy(i)).civID, (Game.getProvince(InGame_ProvinceInfo.iProvinceID).getArmy(i)).key, buttonX, buttonY, InGame_ProvinceInfo.iProvinceID));
/*  43 */               buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */             } 
/*     */           } 
/*     */         } 
/*  47 */       } catch (Exception ex) {
/*  48 */         CFG.exceptionStack(ex);
/*     */       } 
/*     */     }
/*     */     
/*  52 */     initMenu(null, ImageManager.getImage(Images.title580).getWidth() + CFG.PADDING + 1, CFG.GAME_HEIGHT - menuH, 
/*     */         
/*  54 */         ImageManager.getImage(Images.pinnedGeneralFrame).getWidth() * 3 + CFG.PADDING * 2, menuH, menuElements, Game.menuManager
/*  55 */         .getVisibleInGame_ProvinceInfo());
/*     */     
/*  57 */     this.drawScrollPositionAlways = false;
/*     */     
/*  59 */     this.LAST_TIME_CHECK = CFG.currentTimeMillis;
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/*  64 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */     
/*  66 */     if (getMenuElementsSize() == 0 && 
/*  67 */       this.LAST_TIME_CHECK + this.TIME_CHECK < CFG.currentTimeMillis) {
/*  68 */       this.LAST_TIME_CHECK = CFG.currentTimeMillis;
/*     */       
/*     */       try {
/*  71 */         for (int i = 0; i < Game.getProvince(InGame_ProvinceInfo.iProvinceID).getArmySize(); i++) {
/*  72 */           if ((Game.getProvince(InGame_ProvinceInfo.iProvinceID).getArmy(i)).civID == Game.player.iCivID) {
/*     */             
/*  74 */             Game.addSimpleTask(new Game.SimpleTask("rebuildInGame_ProvinceInfo_Army")
/*     */                 {
/*     */                   public void update() {
/*  77 */                     Game.menuManager.rebuildInGame_ProvinceInfo_Army();
/*     */                   }
/*     */                 });
/*     */             return;
/*     */           } 
/*     */         } 
/*  83 */       } catch (Exception ex) {
/*  84 */         CFG.exceptionStack(ex);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void onHovered() {
/*  92 */     super.onHovered();
/*     */     
/*  94 */     Game.menuManager.setOrderOfMenu_InGameProvinceInfo();
/*     */   }
/*     */ 
/*     */   
/*     */   public int getMenuPosY() {
/*  99 */     return super.getMenuPosY() + InGame_ProvinceInfo.nTranslateY;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getPosY() {
/* 104 */     return super.getPosY() + InGame_ProvinceInfo.nTranslateY;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getPosX() {
/* 109 */     return super.getPosX() + InGame_ProvinceInfo.nTranslateX;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getMenuPosX() {
/* 114 */     return super.getMenuPosX() + InGame_ProvinceInfo.nTranslateX;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean getVisible() {
/* 119 */     return (super.getVisible() && Game.mapBG.getHideMenuZoomOut());
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusInGame\Province\InGame_ProvinceInfo_Army.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */