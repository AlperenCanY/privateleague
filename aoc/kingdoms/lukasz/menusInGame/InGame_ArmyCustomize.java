/*     */ package aoc.kingdoms.lukasz.menusInGame;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.jakowski.SoundsManager;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitle;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitleIMG_FlagCenter;
/*     */ import aoc.kingdoms.lukasz.menu_element.Empty;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonCurrentSituation;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonStatsRect_ArmyPlayer;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_Title_v2_TextLR;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Court.InGame_Court;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Court.InGame_CourtOptions2;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class InGame_ArmyCustomize
/*     */   extends Menu
/*     */ {
/*     */   protected static final int ANIMATION_TIME = 60;
/*  41 */   public static long lTime = 0L;
/*     */   
/*     */   public InGame_ArmyCustomize() {
/*  44 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  46 */     int paddingLeft = CFG.PADDING * 2 + Images.boxTitleBORDERWIDTH;
/*  47 */     int titleHeight = ImageManager.getImage(Images.title500).getHeight();
/*     */     
/*  49 */     int menuWidth = ImageManager.getImage(Images.title500).getWidth();
/*     */     
/*  51 */     int menuX = InGame_CourtOptions2.getOtherMenuPosX_2();
/*  52 */     int menuY = ImageManager.getImage(Images.flagBG).getHeight() + Renderer.boxBGExtraY + CFG.PADDING + ImageManager.getImage(Images.title1Red).getHeight();
/*     */     
/*  54 */     int buttonY = CFG.PADDING;
/*  55 */     int buttonX = Images.boxTitleBORDERWIDTH;
/*     */     
/*  57 */     menuElements.add(new ButtonCurrentSituation(Game.lang.get(GameValues.court.COUNCIL_NAME), Images.council, paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.BUTTON_HEIGHT4, ImageManager.getImage(Images.council).getWidth() + CFG.PADDING * 4, true)
/*     */         {
/*     */           public void actionElement() {
/*  60 */             InGame_Court.iActiveCivID = Game.player.iCivID;
/*  61 */             Game.menuManager.rebuildInGame_Court();
/*  62 */             Game.menuManager.setVisibleInGame_Court(true);
/*     */             
/*  64 */             InGame_Court.lTime = 0L;
/*     */             
/*  66 */             Game.setRegroupArmyMode(false);
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/*  71 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  72 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/*  74 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get(GameValues.court.COUNCIL_NAME), Colors.HOVER_GOLD));
/*  75 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.council, CFG.PADDING, 0));
/*  76 */             nElements.add(new MenuElement_HoverElement(nData));
/*  77 */             nData.clear();
/*     */             
/*  79 */             this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */           }
/*     */ 
/*     */           
/*     */           public int getSFX() {
/*  84 */             return SoundsManager.getClickSound_CivOptions();
/*     */           }
/*     */         });
/*  87 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/*  89 */     menuElements.add(new Text_Title_v2_TextLR(Game.lang.get("Colors"), CFG.BUTTON_WIDTH / 4, Images.boxTitleBORDERWIDTH, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 4, ""));
/*  90 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/*  92 */     int buttonH = CFG.BUTTON_HEIGHT3;
/*  93 */     int buttonW = (menuWidth - paddingLeft * 2 - CFG.PADDING) / 2;
/*     */     
/*  95 */     menuElements.add(new ButtonStatsRect_ArmyPlayer("1", 0, Images.armyPlayer0, paddingLeft, buttonY, buttonW, buttonH));
/*  96 */     menuElements.add(new ButtonStatsRect_ArmyPlayer("2", 1, Images.armyPlayer1, paddingLeft + CFG.PADDING + buttonW, buttonY, buttonW, buttonH));
/*  97 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/*  99 */     menuElements.add(new ButtonStatsRect_ArmyPlayer("3", 2, Images.armyPlayer2, paddingLeft, buttonY, buttonW, buttonH));
/* 100 */     menuElements.add(new ButtonStatsRect_ArmyPlayer("4", 3, Images.armyPlayer3, paddingLeft + CFG.PADDING + buttonW, buttonY, buttonW, buttonH));
/* 101 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/* 103 */     menuElements.add(new ButtonStatsRect_ArmyPlayer("5", 4, Images.armyPlayer4, paddingLeft, buttonY, buttonW, buttonH));
/* 104 */     menuElements.add(new ButtonStatsRect_ArmyPlayer("6", 5, Images.armyPlayer5, paddingLeft + CFG.PADDING + buttonW, buttonY, buttonW, buttonH));
/* 105 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/* 107 */     menuElements.add(new ButtonStatsRect_ArmyPlayer("7", 6, Images.armyPlayer6, paddingLeft, buttonY, buttonW, buttonH));
/* 108 */     menuElements.add(new ButtonStatsRect_ArmyPlayer("8", 7, Images.armyPlayer7, paddingLeft + CFG.PADDING + buttonW, buttonY, buttonW, buttonH));
/* 109 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/* 111 */     menuElements.add(new ButtonStatsRect_ArmyPlayer("9", 8, Images.armyPlayer8, paddingLeft, buttonY, buttonW, buttonH));
/* 112 */     menuElements.add(new ButtonStatsRect_ArmyPlayer("10", 9, Images.armyPlayer9, paddingLeft + CFG.PADDING + buttonW, buttonY, buttonW, buttonH));
/* 113 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/* 115 */     menuElements.add(new ButtonStatsRect_ArmyPlayer("11", 10, Images.armyPlayer10, paddingLeft, buttonY, buttonW, buttonH));
/* 116 */     menuElements.add(new ButtonStatsRect_ArmyPlayer("12", 11, Images.armyPlayer11, paddingLeft + CFG.PADDING + buttonW, buttonY, buttonW, buttonH));
/* 117 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/* 119 */     menuElements.add(new ButtonStatsRect_ArmyPlayer("13", 12, Images.armyPlayer12, paddingLeft, buttonY, buttonW, buttonH));
/* 120 */     menuElements.add(new ButtonStatsRect_ArmyPlayer("14", 13, Images.armyPlayer13, paddingLeft + CFG.PADDING + buttonW, buttonY, buttonW, buttonH));
/* 121 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/* 123 */     menuElements.add(new ButtonStatsRect_ArmyPlayer("15", 14, Images.armyPlayer14, paddingLeft, buttonY, buttonW, buttonH));
/* 124 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */ 
/*     */     
/* 127 */     buttonY = 0;
/*     */     
/* 129 */     for (int i = 0, iSize = menuElements.size(); i < iSize; i++) {
/* 130 */       if (buttonY < ((MenuElement)menuElements.get(i)).getPosY() + ((MenuElement)menuElements.get(i)).getHeight() + CFG.PADDING * 2) {
/* 131 */         buttonY = ((MenuElement)menuElements.get(i)).getPosY() + ((MenuElement)menuElements.get(i)).getHeight() + CFG.PADDING * 2;
/*     */       }
/*     */     } 
/*     */     
/* 135 */     int tMenuHeight = Math.min(buttonY, CFG.GAME_HEIGHT - menuY * 2 - CFG.PADDING * 2);
/*     */     
/* 137 */     menuElements.add(new Empty(0, 0, menuWidth, Math.max(buttonY, tMenuHeight)));
/*     */     
/* 139 */     initMenu((MenuTitle)new MenuTitleIMG_FlagCenter(Game.lang.get("Armies"), Game.getCiv(Game.player.iCivID).getCivName(), true, false, Images.title500)
/*     */         {
/*     */           public int getFlagCivID() {
/* 142 */             return Game.player.iCivID;
/*     */           }
/*     */ 
/*     */           
/*     */           public long getTime() {
/* 147 */             return InGame_ArmyCustomize.lTime;
/*     */           }
/*     */         }menuX, menuY, menuWidth, tMenuHeight, menuElements, false, true);
/*     */     
/* 151 */     this.drawScrollPositionAlways = false;
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 156 */     if (lTime + 60L >= CFG.currentTimeMillis) {
/* 157 */       iTranslateY = iTranslateY - CFG.BUTTON_HEIGHT + (int)(CFG.BUTTON_HEIGHT * (float)(CFG.currentTimeMillis - lTime) / 60.0F);
/*     */     }
/*     */     
/* 160 */     Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() - getTitle().getHeight() + iTranslateY, getWidth(), getHeight() + getTitle().getHeight() + CFG.PADDING);
/* 161 */     Renderer.drawMenusBox(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight() + CFG.PADDING, false, Images.insideTop500, Images.insideBot500);
/* 162 */     ImageManager.getImage(Images.newGameOver).draw2(oSB, getPosX() + getWidth() / 2 - ImageManager.getImage(Images.newGameOver).getWidth() / 2 + iTranslateX, getPosY() + iTranslateY, getWidth(), Math.min(getHeight(), ImageManager.getImage(Images.newGameOver).getHeight()));
/*     */     
/* 164 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setVisible(boolean visible) {
/* 169 */     super.setVisible(visible);
/* 170 */     lTime = CFG.currentTimeMillis;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusInGame\InGame_ArmyCustomize.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */