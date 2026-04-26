/*     */ package aoc.kingdoms.lukasz.menusInGame;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.map.army.ArmyManager;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitle;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitleIMG_DoubleText;
/*     */ import aoc.kingdoms.lukasz.menu_element.Empty;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonUnit_03;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Civ.InGame_Civ;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Court.InGame_CourtOptions2;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Technology.InGame_TechnologyChoose;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ public class InGame_ListOfUnits
/*     */   extends Menu
/*     */ {
/*     */   protected static final int ANIMATION_TIME = 60;
/*  27 */   public static long lTime = 0L;
/*  28 */   public static long lTime2 = 0L;
/*     */   
/*     */   public InGame_ListOfUnits() {
/*  31 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  33 */     int paddingLeft = CFG.PADDING * 2;
/*  34 */     int titleHeight = ImageManager.getImage(Images.title698).getHeight();
/*     */     
/*  36 */     int menuWidth = ImageManager.getImage(Images.insideTop698).getWidth() - Images.boxTitleBORDERWIDTH * 2;
/*     */     
/*  38 */     int menuX = InGame_CourtOptions2.getOtherMenuPosX_2();
/*  39 */     int menuY = ImageManager.getImage(Images.flagBG).getHeight() + Renderer.boxBGExtraY + CFG.PADDING + ImageManager.getImage(Images.title698).getHeight();
/*     */     
/*  41 */     int buttonX = paddingLeft;
/*  42 */     int buttonY = CFG.PADDING;
/*     */     
/*  44 */     InGame_ListOfBuildings.IN_BUILDINGS = false;
/*  45 */     InGame_TechnologyChoose.IN_TECHNOLOGY_CHOOSE = false;
/*     */     
/*  47 */     int numOfUnits = 0;
/*     */     
/*  49 */     int buttonWidth = ImageManager.getImage(Images.insideTop).getWidth() - paddingLeft * 2 - CFG.BUTTON_HEIGHT;
/*     */     
/*  51 */     for (int i = 0; i < ArmyManager.lArmy.size(); i++) {
/*  52 */       for (int k = 0; k < ((ArrayList)ArmyManager.lArmy.get(i)).size(); k++) {
/*  53 */         menuElements.add(new ButtonUnit_03(i, k, buttonX, buttonY, buttonWidth, true));
/*  54 */         buttonX += buttonWidth + CFG.PADDING;
/*  55 */         numOfUnits++;
/*     */       } 
/*     */       
/*  58 */       buttonX = paddingLeft;
/*  59 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     } 
/*     */     
/*  62 */     int menuHeight = Math.min(buttonY, CFG.GAME_HEIGHT - menuY - CFG.PADDING * 3);
/*     */     
/*  64 */     int maxWidth = 0;
/*     */     
/*  66 */     for (int j = menuElements.size() - 1; j >= 0; j--) {
/*  67 */       maxWidth = Math.max(maxWidth, ((MenuElement)menuElements.get(j)).getPosX() + ((MenuElement)menuElements.get(j)).getWidth() + CFG.PADDING);
/*     */     }
/*     */     
/*  70 */     menuElements.add(new Empty(0, 0, maxWidth, Math.max(buttonY, menuHeight)));
/*     */     
/*  72 */     initMenu((MenuTitle)new MenuTitleIMG_DoubleText(Game.lang.get("ListOfUnits"), "" + numOfUnits, false, false, Images.title698)
/*     */         {
/*     */           public void draw(SpriteBatch oSB, int nPosX, int nPosY, int nWidth, Status titleStatus) {
/*  75 */             nWidth += Images.boxTitleBORDERWIDTH * 2;
/*     */             
/*  77 */             super.draw(oSB, nPosX - Images.boxTitleBORDERWIDTH, nPosY, nWidth, titleStatus);
/*     */           }
/*     */ 
/*     */           
/*     */           public long getTime() {
/*  82 */             return InGame_ListOfUnits.lTime2;
/*     */           }
/*     */         }menuX + Images.boxTitleBORDERWIDTH, menuY, menuWidth, menuHeight, menuElements, false, true);
/*     */     
/*  86 */     this.scrollExtraPosX = Images.boxTitleBORDERWIDTH;
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/*  91 */     if (lTime + 60L >= CFG.currentTimeMillis) {
/*  92 */       iTranslateX = iTranslateX - CFG.BUTTON_WIDTH + (int)(CFG.BUTTON_WIDTH * (float)(CFG.currentTimeMillis - lTime) / 60.0F);
/*     */     }
/*     */     
/*  95 */     Renderer.drawBoxCorner(oSB, getPosX() - Images.boxTitleBORDERWIDTH + iTranslateX, getPosY() - getTitle().getHeight() + iTranslateY, getWidth() + Images.boxTitleBORDERWIDTH * 2, getHeight() + getTitle().getHeight() + CFG.PADDING);
/*  96 */     Renderer.drawMenusBox(oSB, getPosX() - Images.boxTitleBORDERWIDTH + iTranslateX, getPosY() + iTranslateY, getWidth() + Images.boxTitleBORDERWIDTH * 2, getHeight() + CFG.PADDING, false, Images.insideTop698, Images.insideBot698);
/*  97 */     ImageManager.getImage(Images.outlinerOver).draw2(oSB, getPosX() + (getWidth() + Images.boxTitleBORDERWIDTH) / 2 - ImageManager.getImage(Images.outlinerOver).getWidth() / 2 + iTranslateX, getPosY() + iTranslateY, ImageManager.getImage(Images.outlinerOver).getWidth(), Math.min(getHeight(), ImageManager.getImage(Images.outlinerOver).getHeight()));
/*     */     
/*  99 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setVisible(boolean visible) {
/* 104 */     super.setVisible(visible);
/* 105 */     lTime = CFG.currentTimeMillis;
/* 106 */     lTime2 = CFG.currentTimeMillis;
/*     */   }
/*     */ 
/*     */   
/*     */   public void actionCloseMenu() {
/* 111 */     super.actionCloseMenu();
/* 112 */     InGame_Civ.actionOnClose();
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusInGame\InGame_ListOfUnits.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */