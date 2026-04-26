/*     */ package aoc.kingdoms.lukasz.menusInGame;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.map.BuildingsManager;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitle;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitleIMG_DoubleText;
/*     */ import aoc.kingdoms.lukasz.menu_element.Empty;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonBuilding_Special;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_Title_v2Center;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Civ.InGame_Civ;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Court.InGame_CourtOptions2;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Technology.InGame_TechnologyChoose;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ public class InGame_ListOfBuildings
/*     */   extends Menu
/*     */ {
/*     */   protected static final int ANIMATION_TIME = 60;
/*  28 */   public static long lTime = 0L;
/*  29 */   public static long lTime2 = 0L;
/*     */   
/*     */   public static boolean IN_BUILDINGS = false;
/*     */   
/*     */   public InGame_ListOfBuildings() {
/*  34 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  36 */     int paddingLeft = CFG.PADDING * 2 + Images.boxTitleBORDERWIDTH;
/*  37 */     int titleHeight = ImageManager.getImage(Images.title500).getHeight();
/*     */     
/*  39 */     int menuWidth = ImageManager.getImage(Images.insideTop500).getWidth();
/*     */     
/*  41 */     int menuX = InGame_CourtOptions2.getOtherMenuPosX_2();
/*  42 */     int menuY = ImageManager.getImage(Images.flagBG).getHeight() + Renderer.boxBGExtraY + CFG.PADDING + ImageManager.getImage(Images.title500).getHeight();
/*     */     
/*  44 */     int buttonX = paddingLeft;
/*  45 */     int buttonY = 0;
/*  46 */     int buttonYPadding = CFG.PADDING;
/*     */     
/*  48 */     IN_BUILDINGS = true;
/*  49 */     InGame_TechnologyChoose.IN_TECHNOLOGY_CHOOSE = false;
/*     */     
/*  51 */     int numOfBuildings = 0;
/*     */     
/*  53 */     for (int x = 0; x < 4; x++) {
/*  54 */       menuElements.add(new Text_Title_v2Center(
/*  55 */             (x == 0) ? Game.lang.get("Administration") : ((x == 1) ? Game.lang.get("Military") : ((x == 2) ? Game.lang.get("Economy") : Game.lang.get("UniqueCapitalBuildings"))), -1, Images.boxTitleBORDERWIDTH, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 6));
/*     */       
/*  57 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */       
/*  59 */       for (int j = 0; j < BuildingsManager.buildingsSize; j++) {
/*  60 */         for (int k = 0; k < ((Integer)BuildingsManager.buildingSize.get(j)).intValue(); k++) {
/*  61 */           if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(j)).GroupID == x) {
/*  62 */             menuElements.add(new ButtonBuilding_Special(true, j, k, paddingLeft, buttonY, menuWidth - paddingLeft * 2, true, true, "", false));
/*  63 */             buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*  64 */             numOfBuildings++;
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/*  70 */     menuElements.add(new Text_Title_v2Center(Game.lang.get("Resources"), -1, Images.boxTitleBORDERWIDTH, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 6));
/*     */     
/*  72 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */     
/*  74 */     for (int i = BuildingsManager.buildingsResourceStartID; i < BuildingsManager.buildingsResourceSize; i++) {
/*  75 */       for (int j = 0; j < ((Integer)BuildingsManager.buildingSize.get(i)).intValue(); j++) {
/*  76 */         if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(i)).RequiredResource >= 0 && !((BuildingsManager.Buildings)BuildingsManager.buildings.get(i)).UniqueCapitalBuilding) {
/*  77 */           menuElements.add(new ButtonBuilding_Special(true, i, j, paddingLeft, buttonY, menuWidth - paddingLeft * 2, true, true, "", false));
/*  78 */           buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*  79 */           numOfBuildings++;
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/*  84 */     int menuHeight = Math.min(buttonY, CFG.GAME_HEIGHT - menuY - CFG.PADDING * 3);
/*     */     
/*  86 */     menuElements.add(new Empty(0, 0, menuWidth, Math.max(buttonY, menuHeight)));
/*     */     
/*  88 */     initMenu((MenuTitle)new MenuTitleIMG_DoubleText(Game.lang.get("ListOfBuildings"), "" + numOfBuildings, false, false, Images.title500)
/*     */         {
/*     */           public long getTime() {
/*  91 */             return InGame_ListOfBuildings.lTime2;
/*     */           }
/*     */         }menuX, menuY, menuWidth, menuHeight, menuElements, false, true);
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/*  98 */     if (lTime + 60L >= CFG.currentTimeMillis) {
/*  99 */       iTranslateX = iTranslateX - CFG.BUTTON_WIDTH + (int)(CFG.BUTTON_WIDTH * (float)(CFG.currentTimeMillis - lTime) / 60.0F);
/*     */     }
/*     */     
/* 102 */     Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() - getTitle().getHeight() + iTranslateY, getWidth(), getHeight() + getTitle().getHeight() + CFG.PADDING);
/* 103 */     Renderer.drawMenusBox(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight() + CFG.PADDING, false, Images.insideTop500, Images.insideBot500);
/* 104 */     ImageManager.getImage(Images.rulerOver).draw2(oSB, getPosX() + getWidth() / 2 - ImageManager.getImage(Images.rulerOver).getWidth() / 2 + iTranslateX, getPosY() + iTranslateY, ImageManager.getImage(Images.rulerOver).getWidth(), Math.min(getHeight(), ImageManager.getImage(Images.rulerOver).getHeight()));
/*     */     
/* 106 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setVisible(boolean visible) {
/* 111 */     super.setVisible(visible);
/* 112 */     lTime = CFG.currentTimeMillis;
/* 113 */     lTime2 = CFG.currentTimeMillis;
/*     */   }
/*     */ 
/*     */   
/*     */   public void actionCloseMenu() {
/* 118 */     super.actionCloseMenu();
/* 119 */     InGame_Civ.actionOnClose();
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusInGame\InGame_ListOfBuildings.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */