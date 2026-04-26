/*     */ package aoc.kingdoms.lukasz.menusInGame;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitle;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitleIMG_FlagCenter;
/*     */ import aoc.kingdoms.lukasz.menu_element.Empty;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.Button_Advantage2;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_Desc2;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG_ID_FlagCiv_SpecialEmpty;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Civ.InGame_Civ;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Court.InGame_CourtOptions2;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Technology.InGame_TechnologyChoose;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ public class InGame_CivilizationAdvantages2
/*     */   extends Menu
/*     */ {
/*     */   protected static final int ANIMATION_TIME = 60;
/*  28 */   public static long lTime = 0L;
/*  29 */   public static long lTime2 = 0L;
/*     */   
/*  31 */   public static int iMenuWidth = 0;
/*     */   
/*     */   public InGame_CivilizationAdvantages2() {
/*  34 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  36 */     int paddingLeft = Images.boxTitleBORDERWIDTH + CFG.PADDING * 2;
/*  37 */     int paddingLeft2 = Images.boxTitleBORDERWIDTH + CFG.PADDING;
/*     */     
/*  39 */     int titleHeight = ImageManager.getImage(Images.title928).getHeight();
/*     */     
/*  41 */     int menuWidth = ImageManager.getImage(Images.insideTop928).getWidth();
/*  42 */     iMenuWidth = menuWidth - Images.boxTitleBORDERWIDTH * 2;
/*     */     
/*  44 */     int menuX = InGame_CourtOptions2.getOtherMenuPosX_2();
/*  45 */     int menuY = ImageManager.getImage(Images.flagBG).getHeight() + Renderer.boxBGExtraY + CFG.PADDING + ImageManager.getImage(Images.title928).getHeight();
/*     */     
/*  47 */     int buttonYPadding = CFG.PADDING + CFG.PADDING / 2;
/*  48 */     int buttonX = paddingLeft;
/*  49 */     int buttonY = CFG.PADDING * 2;
/*     */     
/*  51 */     int buttonH = CFG.isDesktop() ? CFG.BUTTON_HEIGHT3 : CFG.BUTTON_HEIGHT2;
/*     */     
/*  53 */     InGame_TechnologyChoose.IN_TECHNOLOGY_CHOOSE = false;
/*     */ 
/*     */     
/*  56 */     List<List<MenuElement>> toSort = new ArrayList<>();
/*     */ 
/*     */ 
/*     */     
/*  60 */     int buttonWidth = (menuWidth - paddingLeft * 2 - CFG.PADDING * 4) / 3;
/*     */ 
/*     */     
/*  63 */     menuElements.add(new Button_Advantage2(buttonX, buttonY, 0, 0, Game.lang
/*  64 */           .get("ArmyRecruitmentCost"), "-10%", Images.gold));
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  69 */     menuElements.add(new Text_Desc2(Game.lang.get("AdditionalBuildingsInProvince"), buttonX + Button_Advantage2.getButtonHeight() + CFG.PADDING, buttonY, buttonWidth - Button_Advantage2.getButtonWidth() - CFG.PADDING));
/*     */     
/*  71 */     menuElements.add(new Text_StaticBG_ID_FlagCiv_SpecialEmpty(buttonX - CFG.PADDING, buttonY - CFG.PADDING, buttonWidth + CFG.PADDING * 2, Button_Advantage2.getButtonHeight() + CFG.PADDING * 2));
/*     */ 
/*     */     
/*  74 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */     
/*  76 */     menuElements.add(new Button_Advantage2(buttonX, buttonY, 0, 0, Game.lang
/*  77 */           .get("ArmyRecruitmentCost"), "-10%", Images.gold));
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  82 */     menuElements.add(new Text_Desc2(Game.lang.get("AdditionalBuildingsInProvince"), buttonX + Button_Advantage2.getButtonHeight() + CFG.PADDING, buttonY, buttonWidth - Button_Advantage2.getButtonWidth() - CFG.PADDING));
/*     */     
/*  84 */     menuElements.add(new Text_StaticBG_ID_FlagCiv_SpecialEmpty(buttonX - CFG.PADDING, buttonY - CFG.PADDING, buttonWidth + CFG.PADDING * 2, Button_Advantage2.getButtonHeight() + CFG.PADDING * 2));
/*     */     
/*  86 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */     
/*  88 */     menuElements.add(new Button_Advantage2(buttonX, buttonY, 0, 0, Game.lang
/*  89 */           .get("ArmyRecruitmentCost"), "-10%", Images.gold));
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  94 */     menuElements.add(new Text_Desc2(Game.lang.get("AdditionalBuildingsInProvince"), buttonX + Button_Advantage2.getButtonHeight() + CFG.PADDING, buttonY, buttonWidth - Button_Advantage2.getButtonWidth() - CFG.PADDING));
/*     */     
/*  96 */     menuElements.add(new Text_StaticBG_ID_FlagCiv_SpecialEmpty(buttonX - CFG.PADDING, buttonY - CFG.PADDING, buttonWidth + CFG.PADDING * 2, Button_Advantage2.getButtonHeight() + CFG.PADDING * 2));
/*     */ 
/*     */     
/*  99 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/* 101 */     int menuHeight = Math.min(buttonY, CFG.GAME_HEIGHT - menuY - CFG.PADDING * 3);
/*     */     
/* 103 */     menuElements.add(new Empty(0, 0, menuWidth, Math.max(buttonY, menuHeight)));
/*     */     
/* 105 */     initMenu((MenuTitle)new MenuTitleIMG_FlagCenter(Game.lang.get("CivilizationAdvantages"), Game.lang.get("AdvantagePoints") + ": " + Game.getCiv(Game.player.iCivID).getAdvantagePoints(), false, false, Images.title928)
/*     */         {
/*     */           public long getTime() {
/* 108 */             return InGame_CivilizationAdvantages2.lTime2;
/*     */           }
/*     */ 
/*     */           
/*     */           public int getFlagCivID() {
/* 113 */             return Game.player.iCivID;
/*     */           }
/*     */         }menuX, menuY, menuWidth, menuHeight, menuElements, false, true);
/*     */     
/* 117 */     this.drawScrollPositionAlways = false;
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 122 */     if (lTime + 60L >= CFG.currentTimeMillis) {
/* 123 */       iTranslateX = iTranslateX - CFG.BUTTON_WIDTH + (int)(CFG.BUTTON_WIDTH * (float)(CFG.currentTimeMillis - lTime) / 60.0F);
/*     */     }
/*     */     
/* 126 */     Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() - getTitle().getHeight() + iTranslateY, getWidth(), getHeight() + getTitle().getHeight() + CFG.PADDING);
/* 127 */     Renderer.drawMenusBox(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight() + CFG.PADDING, false, Images.insideTop928, Images.insideBot928);
/*     */ 
/*     */     
/* 130 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setVisible(boolean visible) {
/* 135 */     super.setVisible(visible);
/* 136 */     lTime = CFG.currentTimeMillis;
/* 137 */     lTime2 = CFG.currentTimeMillis;
/*     */   }
/*     */ 
/*     */   
/*     */   public void actionCloseMenu() {
/* 142 */     super.actionCloseMenu();
/* 143 */     InGame_Civ.actionOnClose();
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusInGame\InGame_CivilizationAdvantages2.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */