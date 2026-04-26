/*     */ package aoc.kingdoms.lukasz.menusInGame.Right;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.map.army.ArmyRecruit;
/*     */ import aoc.kingdoms.lukasz.map.civilization.Civilization;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.Button_QueueBuilding;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.Button_QueueUnit;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ public class InGame_RightQueue
/*     */   extends Menu
/*     */ {
/*  24 */   public static int extraY = 0;
/*     */   
/*     */   public InGame_RightQueue() {
/*  27 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  29 */     int paddingLeft = 0;
/*  30 */     int paddingRight = CFG.PADDING;
/*  31 */     int titleHeight = ImageManager.getImage(Images.title2).getHeight();
/*     */     
/*  33 */     int menuWidth = Game.mapBG.iMinimapWidth + Images.boxTitleBORDERWIDTH;
/*     */     
/*  35 */     int menuX = CFG.GAME_WIDTH - menuWidth;
/*  36 */     int menuY = ImageManager.getImage(Images.topStats).getHeight() + CFG.PADDING;
/*     */     
/*  38 */     menuWidth -= CFG.PADDING;
/*     */     
/*  40 */     int buttonY = CFG.PADDING;
/*  41 */     int buttonX = paddingLeft;
/*     */     
/*  43 */     int buttonH = ImageManager.getImage(Images.unitsFrameMap).getHeight();
/*     */     
/*  45 */     if (InGame_Right.outlinerInView) {
/*     */       try {
/*  47 */         Civilization civ = Game.getCiv(Game.player.iCivID);
/*     */         int i;
/*  49 */         for (i = 0; i < civ.getArmyRecruitSize(); i++) {
/*  50 */           for (int j = 0; j < ((ArrayList)civ.lArmyRecruit.get(i)).size(); j++) {
/*  51 */             menuElements.add(new Button_QueueUnit(buttonX, buttonY, ((ArrayList<ArmyRecruit>)civ.lArmyRecruit.get(i)).get(j)));
/*  52 */             buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */           } 
/*     */         } 
/*     */         
/*  56 */         for (i = 0; i < civ.getNumOfProvinces(); i++) {
/*  57 */           if ((Game.getProvince(civ.getProvinceID(i))).iBuildingsConstructionSize > 0) {
/*  58 */             for (int j = 0; j < (Game.getProvince(civ.getProvinceID(i))).iBuildingsConstructionSize; j++) {
/*  59 */               menuElements.add(new Button_QueueBuilding(buttonX, buttonY, civ.getProvinceID(i), Game.getProvince(civ.getProvinceID(i)).getBuildingsConstruction(j)));
/*  60 */               buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */             } 
/*     */           }
/*     */         } 
/*  64 */       } catch (Exception ex) {
/*  65 */         CFG.exceptionStack(ex);
/*     */       } 
/*     */     }
/*     */     
/*  69 */     int menuHeight = buttonH + CFG.PADDING * 2;
/*     */ 
/*     */ 
/*     */     
/*  73 */     initMenu(null, menuX + CFG.PADDING, menuY, menuWidth - CFG.PADDING * 2, menuHeight, menuElements, (menuElements.size() > 0), false);
/*     */     
/*  75 */     if (getVisible()) {
/*  76 */       extraY = menuHeight + CFG.PADDING;
/*     */     } else {
/*     */       
/*  79 */       extraY = 0;
/*     */     } 
/*     */     
/*  82 */     this.drawScrollPositionAlways = false;
/*  83 */     this.drawScrollPositionAlways2 = false;
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/*  88 */     int posX = getPosX() + iTranslateX - CFG.PADDING;
/*  89 */     int nWidth = getWidth() + CFG.PADDING * 2;
/*     */     
/*  91 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_BG_BLUE.r, Colors.COLOR_GRADIENT_BG_BLUE.g, Colors.COLOR_GRADIENT_BG_BLUE.b, 0.9F));
/*  92 */     Renderer.drawBox(oSB, Images.statsRectBG, posX, getPosY() + iTranslateY, nWidth, getHeight(), 1.0F);
/*     */     
/*  94 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 0.3F));
/*  95 */     Images.gradientFull.draw(oSB, posX, getPosY() + iTranslateY, nWidth, getHeight());
/*     */     
/*  97 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 0.35F));
/*  98 */     Images.gradientFull.draw(oSB, posX, getPosY() + iTranslateY, nWidth, getHeight());
/*     */     
/* 100 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 0.3F));
/* 101 */     Images.gradientXY.draw(oSB, posX, getPosY() + iTranslateY, nWidth, getHeight());
/*     */     
/* 103 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.25F));
/* 104 */     Images.gradientXY.draw(oSB, posX, getPosY() + iTranslateY, nWidth, CFG.PADDING * 2, false, true);
/* 105 */     Images.gradientXY.draw(oSB, posX, getPosY() + getHeight() - CFG.PADDING * 2 + iTranslateY, nWidth, CFG.PADDING * 2);
/*     */     
/* 107 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.25F));
/* 108 */     Renderer.drawBox(oSB, Images.statsRectBGBorder, posX, getPosY() + iTranslateY, nWidth, getHeight(), 1.0F);
/*     */     
/* 110 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.5F));
/* 111 */     Images.gradientFull.draw(oSB, posX, getPosY() + getHeight() - 1 + iTranslateY, nWidth, 1);
/* 112 */     Images.gradientFull.draw(oSB, posX, getPosY() + iTranslateY, nWidth, 1);
/*     */     
/* 114 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 0.85F));
/* 115 */     Images.gradientFull.draw(oSB, posX, getPosY() + getHeight() - 2 + iTranslateY, nWidth, 1);
/* 116 */     Images.gradientFull.draw(oSB, posX, getPosY() + 1 + iTranslateY, nWidth, 1);
/*     */     
/* 118 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.55F));
/* 119 */     Images.gradientFull.draw(oSB, posX, getPosY() + getHeight() - 1 + iTranslateY, nWidth, 1);
/* 120 */     Images.gradientFull.draw(oSB, posX, getPosY() + iTranslateY, nWidth, 1);
/*     */     
/* 122 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 0.9F));
/* 123 */     Images.gradientFull.draw(oSB, posX, getPosY() + getHeight() - 2 + iTranslateY, nWidth, 1);
/* 124 */     Images.gradientFull.draw(oSB, posX, getPosY() + 1 + iTranslateY, nWidth, 1);
/*     */     
/* 126 */     oSB.setColor(Color.WHITE);
/*     */     
/* 128 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean getVisible() {
/* 133 */     return (super.getVisible() && Game.mapBG.getHideMenuZoomOut() && !Game.menuManager.getVisibleInGame_CivBonuses());
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusInGame\Right\InGame_RightQueue.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */