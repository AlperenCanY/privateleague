/*     */ package aoc.kingdoms.lukasz.menusInGame.Buildings;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.map.BuildingsManager;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitle;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitleIMG_FlagCenter;
/*     */ import aoc.kingdoms.lukasz.menu_element.Empty;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonBuilding;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_Title;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_TitleBlue;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ public class InGame_Buildings
/*     */   extends Menu
/*     */ {
/*     */   protected static final int ANIMATION_TIME = 60;
/*  26 */   private long lTime = 0L;
/*     */   
/*  28 */   public static int iProvinceID = 0;
/*     */   
/*     */   public InGame_Buildings() {
/*  31 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  33 */     int paddingLeft = CFG.PADDING * 4;
/*  34 */     int titleHeight = ImageManager.getImage(Images.title2).getHeight();
/*     */     
/*  36 */     int menuWidth = ImageManager.getImage(Images.insideTop).getWidth();
/*     */     
/*  38 */     int menuX = CFG.BUTTON_WIDTH + Renderer.boxBGExtraY + CFG.PADDING;
/*  39 */     int menuY = ImageManager.getImage(Images.flagBG).getHeight() + Renderer.boxBGExtraY + CFG.PADDING + ImageManager.getImage(Images.title1Red).getHeight();
/*     */     
/*  41 */     int buttonYPadding = CFG.PADDING * 2;
/*  42 */     int buttonY = 0;
/*     */     
/*  44 */     int textPosX = CFG.PADDING * 4;
/*     */     
/*  46 */     menuElements.add(new Text_Title(Game.lang.get("BuildingsConstructed"), -1, Images.boxTitleBORDERWIDTH, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 6)
/*     */         {
/*     */           public void updateLanguage() {
/*  49 */             setText(Game.lang.get("BuildingsConstructed"));
/*     */           }
/*     */         });
/*  52 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */     
/*  54 */     menuElements.add(new ButtonBuilding(true, 6, 0, paddingLeft, buttonY, menuWidth - paddingLeft * 2, true, true));
/*  55 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */ 
/*     */     
/*  58 */     boolean addUniqueCapitalBuildings = true;
/*     */     
/*  60 */     if (addUniqueCapitalBuildings) {
/*  61 */       menuElements.add(new Text_TitleBlue(Game.lang.get("UniqueCapitalBuildings"), -1, Images.boxTitleBORDERWIDTH, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 6)
/*     */           {
/*     */             public void updateLanguage() {
/*  64 */               setText(Game.lang.get("UniqueCapitalBuildings"));
/*     */             }
/*     */           });
/*  67 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */     } 
/*     */     
/*  70 */     boolean addOnce = true;
/*     */     
/*  72 */     for (int i = 0; i < BuildingsManager.buildingsSize; i++) {
/*  73 */       for (int j = 0; j < ((Integer)BuildingsManager.buildingSize.get(i)).intValue(); j++) {
/*  74 */         if (addOnce && !((BuildingsManager.Buildings)BuildingsManager.buildings.get(i)).UniqueCapitalBuilding) {
/*  75 */           if (addUniqueCapitalBuildings) {
/*  76 */             menuElements.add(new Text_TitleBlue(Game.lang.get("Buildings"), -1, Images.boxTitleBORDERWIDTH, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 6)
/*     */                 {
/*     */                   public void updateLanguage() {
/*  79 */                     setText(Game.lang.get("Buildings"));
/*     */                   }
/*     */                 });
/*  82 */             buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */           } 
/*     */           
/*  85 */           addOnce = false;
/*     */         } 
/*     */         
/*  88 */         menuElements.add(new ButtonBuilding(false, i, j, paddingLeft, buttonY, menuWidth - paddingLeft * 2, true, true));
/*  89 */         buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/*  94 */     int menuHeight = Math.min(buttonY, CFG.GAME_HEIGHT - titleHeight - menuY);
/*     */     
/*  96 */     menuElements.add(new Empty(0, 0, menuWidth, Math.max(buttonY, menuHeight)));
/*     */     
/*  98 */     initMenu((MenuTitle)new MenuTitleIMG_FlagCenter(Game.lang.get("ConstructNewBuilding"), Game.getProvince(iProvinceID).getProvinceName(), false, false, Images.title1Red)
/*     */         {
/*     */           public int getFlagCivID() {
/* 101 */             return Game.getProvince(InGame_Buildings.iProvinceID).getCivID();
/*     */           }
/*     */ 
/*     */           
/*     */           public long getTime() {
/* 106 */             return InGame_Buildings.this.lTime;
/*     */           }
/*     */         }menuX, menuY, menuWidth, menuHeight, menuElements, false, true);
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 113 */     if (this.lTime + 60L >= CFG.currentTimeMillis) {
/* 114 */       iTranslateX = iTranslateX - CFG.BUTTON_WIDTH + (int)(CFG.BUTTON_WIDTH * (float)(CFG.currentTimeMillis - this.lTime) / 60.0F);
/*     */     }
/*     */     
/* 117 */     Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() - getTitle().getHeight() + iTranslateY, getWidth(), getHeight() + getTitle().getHeight() + CFG.PADDING);
/* 118 */     Renderer.drawMenusBox(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight() + CFG.PADDING, false);
/* 119 */     ImageManager.getImage(Images.recruitArmyOver).draw2(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), Math.min(getHeight(), ImageManager.getImage(Images.recruitArmyOver).getHeight()));
/*     */     
/* 121 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setVisible(boolean visible) {
/* 126 */     super.setVisible(visible);
/* 127 */     this.lTime = CFG.currentTimeMillis;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusInGame\Buildings\InGame_Buildings.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */