/*     */ package aoc.kingdoms.lukasz.menusInGame.Court;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.jakowski.SoundsManager;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu_element.Empty;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonCurrentSituation;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.Button_GoldenAge;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Button_TextBonus;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Line;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Title;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_Title_v2Center;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ public class InGame_Court_GoldenAges
/*     */   extends Menu
/*     */ {
/*     */   public InGame_Court_GoldenAges() {
/*  36 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  38 */     int paddingLeft = CFG.PADDING * 2 + Images.boxTitleBORDERWIDTH;
/*     */     
/*  40 */     int menuWidth = ImageManager.getImage(Images.insideTop500).getWidth();
/*     */ 
/*     */     
/*  43 */     int menuX = InGame_CourtOptions2.getOtherMenuPosX();
/*  44 */     int menuY = ImageManager.getImage(Images.flagBG).getHeight() + Renderer.boxBGExtraY + CFG.PADDING;
/*     */     
/*  46 */     int buttonX = paddingLeft;
/*  47 */     int buttonYPadding = CFG.PADDING;
/*  48 */     int buttonY = CFG.PADDING;
/*     */     
/*  50 */     int iCivID = Game.player.iCivID;
/*  51 */     int tAddedMissions = 0;
/*     */     
/*  53 */     menuElements.add(new ButtonCurrentSituation(Game.lang.get(GameValues.court.COUNCIL_NAME), Images.council, paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.BUTTON_HEIGHT4, ImageManager.getImage(Images.council).getWidth() + CFG.PADDING * 4, true)
/*     */         {
/*     */           public void actionElement() {
/*  56 */             InGame_Court.iActiveCivID = Game.player.iCivID;
/*  57 */             Game.menuManager.rebuildInGame_Court();
/*  58 */             Game.menuManager.setVisibleInGame_Court(true);
/*     */             
/*  60 */             InGame_Court.lTime = 0L;
/*     */             
/*  62 */             Game.setRegroupArmyMode(false);
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/*  67 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  68 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/*  70 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get(GameValues.court.COUNCIL_NAME), Colors.HOVER_GOLD));
/*  71 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.council, CFG.PADDING, 0));
/*  72 */             nElements.add(new MenuElement_HoverElement(nData));
/*  73 */             nData.clear();
/*     */             
/*  75 */             this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */           }
/*     */ 
/*     */           
/*     */           public int getSFX() {
/*  80 */             return SoundsManager.getClickSound_CivOptions();
/*     */           }
/*     */         });
/*  83 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/*  85 */     menuElements.add(new ButtonCurrentSituation(Game.lang.get("Missions"), Images.missions, paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.BUTTON_HEIGHT4, ImageManager.getImage(Images.council).getWidth() + CFG.PADDING * 4, true)
/*     */         {
/*     */           public void actionElement() {
/*  88 */             InGame_CourtOptions.disableAllViews();
/*     */             
/*  90 */             Game.menuManager.rebuildInGame_CourtMissions();
/*  91 */             Game.menuManager.setVisibleInGame_Court(true);
/*     */             
/*  93 */             InGame_Court.lTime = 0L;
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/*  98 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  99 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 101 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("Missions"), Colors.HOVER_GOLD));
/* 102 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.missions, CFG.PADDING, 0));
/* 103 */             nElements.add(new MenuElement_HoverElement(nData));
/* 104 */             nData.clear();
/*     */             
/* 106 */             this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */           }
/*     */ 
/*     */           
/*     */           public int getSFX() {
/* 111 */             return SoundsManager.getClickSound_CivOptions();
/*     */           }
/*     */         });
/* 114 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/* 116 */     menuElements.add(new Text_Title_v2Center(Game.lang.get("GoldenAge"), -1, CFG.FONT_BOLD, Images.boxTitleBORDERWIDTH, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 6));
/* 117 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */     
/* 119 */     menuElements.add(new Button_GoldenAge(Game.lang.get("GAProsperity"), paddingLeft, buttonY, menuWidth - paddingLeft * 2, Images.goldenGold, Game_Calendar.IMG_ECONOMY, Images.buildings, Game.lang
/*     */ 
/*     */ 
/*     */           
/* 123 */           .get("InvestedInEconomy") + ": ", "" + 
/* 124 */           CFG.getPrecision2((Game.getCiv(Game.player.iCivID)).eventsData.getInvestedInEconomy() / 100.0F, 10) + " / " + CFG.getPrecision2(GameValues.goldenAge.GA_PROSPERITY_INVESTED_IN_ECONOMY[Math.min((Game.getCiv(Game.player.iCivID)).goldenAge.getGoldenAgeProsperity(), GameValues.iGoldenAge_ProsperitySize - 1)], 10), Game.lang
/* 125 */           .get("EconomyBuildingsConstructed") + ": ", "" + 
/* 126 */           CFG.getPrecision2((Game.getCiv(Game.player.iCivID)).eventsData2.getEconomyBuildingsConstructed(), 10) + " / " + CFG.getPrecision2(GameValues.goldenAge.GA_PROSPERITY_ECONOMY_BUILDINGS[Math.min((Game.getCiv(Game.player.iCivID)).goldenAge.getGoldenAgeProsperity(), GameValues.iGoldenAge_ProsperitySize - 1)], 10), "" + 
/* 127 */           (Game.getCiv(Game.player.iCivID)).goldenAge.getGoldenAgeProsperity() + " / " + GameValues.iGoldenAge_ProsperitySize + "")
/*     */         {
/*     */           public void buildElementHover() {
/* 130 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 131 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 133 */             nData.add(new MenuElement_HoverElement_Type_Title(Images.goldenGold, "", Game.lang.get("GoldenAge"), Colors.HOVER_GOLD, Game.lang.get("GAProsperity"), "", Colors.HOVER_RIGHT));
/* 134 */             nElements.add(new MenuElement_HoverElement(nData));
/* 135 */             nData.clear();
/*     */             
/* 137 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("MonthlyIncome") + ": ", "+" + CFG.getPrecision2(GameValues.goldenAge.GA_PROSPERITY_MONTHLY_INCOME[Math.min((Game.getCiv(Game.player.iCivID)).goldenAge.getGoldenAgeProsperity(), GameValues.iGoldenAge_ProsperitySize - 1)], 100), Images.gold, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_POSITIVE));
/* 138 */             nElements.add(new MenuElement_HoverElement(nData));
/* 139 */             nData.clear();
/*     */             
/* 141 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("IncomeProduction") + ": ", "+" + CFG.getPrecision2(GameValues.goldenAge.GA_PROSPERITY_INCOME_PRODUCTION[Math.min((Game.getCiv(Game.player.iCivID)).goldenAge.getGoldenAgeProsperity(), GameValues.iGoldenAge_ProsperitySize - 1)], 100) + "%", Images.goods, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_POSITIVE));
/* 142 */             nElements.add(new MenuElement_HoverElement(nData));
/* 143 */             nData.clear();
/*     */             
/* 145 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Duration") + ": ", "" + Game.lang.get("XDays", GameValues.goldenAge.GA_PROSPERITY_DURATION_DAYS[Math.min((Game.getCiv(Game.player.iCivID)).goldenAge.getGoldenAgeProsperity(), GameValues.iGoldenAge_ProsperitySize - 1)]), Images.time, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 146 */             nElements.add(new MenuElement_HoverElement(nData));
/* 147 */             nData.clear();
/*     */             
/* 149 */             nData.add(new MenuElement_HoverElement_Type_Line());
/* 150 */             nElements.add(new MenuElement_HoverElement(nData));
/* 151 */             nData.clear();
/*     */             
/* 153 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Unlocked") + ": ", "" + 
/* 154 */                   (Game.getCiv(Game.player.iCivID)).goldenAge.getGoldenAgeProsperity() + " / " + GameValues.iGoldenAge_ProsperitySize, Images.goldenGold, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/*     */ 
/*     */             
/* 157 */             nElements.add(new MenuElement_HoverElement(nData));
/* 158 */             nData.clear();
/*     */             
/* 160 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 165 */             Game.gameThreadTurns.updateGoldenAge_Prosperity(Game.player.iCivID);
/*     */           }
/*     */         });
/* 168 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */ 
/*     */     
/* 171 */     menuElements.add(new Button_GoldenAge(Game.lang.get("GAMilitary"), paddingLeft, buttonY, menuWidth - paddingLeft * 2, Images.goldenGreen, Game_Calendar.IMG_MANPOWER, Images.buildings, Game.lang
/*     */ 
/*     */ 
/*     */           
/* 175 */           .get("IncreasedManpower") + ": ", "" + 
/* 176 */           CFG.getPrecision2((Game.getCiv(Game.player.iCivID)).eventsData.getIncreasedManpower() / 100.0F, 10) + " / " + CFG.getPrecision2(GameValues.goldenAge.GA_MILITARY_INCREASED_MANPOWER[Math.min((Game.getCiv(Game.player.iCivID)).goldenAge.getGoldenAgeMilitary(), GameValues.iGoldenAge_MilitarySize - 1)], 10), Game.lang
/* 177 */           .get("MilitaryBuildingsConstructed") + ": ", "" + 
/* 178 */           CFG.getPrecision2((Game.getCiv(Game.player.iCivID)).eventsData2.getMilitaryBuildingsConstructed(), 10) + " / " + CFG.getPrecision2(GameValues.goldenAge.GA_MILITARY_MILITARY_BUILDINGS[Math.min((Game.getCiv(Game.player.iCivID)).goldenAge.getGoldenAgeMilitary(), GameValues.iGoldenAge_MilitarySize - 1)], 10), "" + 
/* 179 */           (Game.getCiv(Game.player.iCivID)).goldenAge.getGoldenAgeMilitary() + " / " + GameValues.iGoldenAge_MilitarySize + "")
/*     */         {
/*     */           public void buildElementHover() {
/* 182 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 183 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 185 */             nData.add(new MenuElement_HoverElement_Type_Title(Images.goldenGreen, "", Game.lang.get("GoldenAge"), Colors.HOVER_GOLD, Game.lang.get("GAMilitary"), "", Colors.HOVER_RIGHT));
/* 186 */             nElements.add(new MenuElement_HoverElement(nData));
/* 187 */             nData.clear();
/*     */             
/* 189 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("UnitsAttack") + ": ", "+" + GameValues.goldenAge.GA_MILITARY_UNITS_ATTACK[Math.min((Game.getCiv(Game.player.iCivID)).goldenAge.getGoldenAgeMilitary(), GameValues.iGoldenAge_MilitarySize - 1)], Images.attack, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_POSITIVE));
/* 190 */             nElements.add(new MenuElement_HoverElement(nData));
/* 191 */             nData.clear();
/*     */             
/* 193 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("UnitsDefense") + ": ", "+" + GameValues.goldenAge.GA_MILITARY_UNITS_DEFENSE[Math.min((Game.getCiv(Game.player.iCivID)).goldenAge.getGoldenAgeMilitary(), GameValues.iGoldenAge_MilitarySize - 1)], Images.defense, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_POSITIVE));
/* 194 */             nElements.add(new MenuElement_HoverElement(nData));
/* 195 */             nData.clear();
/*     */             
/* 197 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("MaximumManpower") + ": ", "+" + CFG.getPrecision2(100.0F * GameValues.goldenAge.GA_MILITARY_MAX_MANPOWER_PERC[Math.min((Game.getCiv(Game.player.iCivID)).goldenAge.getGoldenAgeMilitary(), GameValues.iGoldenAge_MilitarySize - 1)], 10) + "%", Game_Calendar.IMG_MANPOWER, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_POSITIVE));
/* 198 */             nElements.add(new MenuElement_HoverElement(nData));
/* 199 */             nData.clear();
/*     */             
/* 201 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Duration") + ": ", "" + Game.lang.get("XDays", GameValues.goldenAge.GA_MILITARY_DURATION_DAYS[Math.min((Game.getCiv(Game.player.iCivID)).goldenAge.getGoldenAgeMilitary(), GameValues.iGoldenAge_MilitarySize - 1)]), Images.time, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 202 */             nElements.add(new MenuElement_HoverElement(nData));
/* 203 */             nData.clear();
/*     */             
/* 205 */             nData.add(new MenuElement_HoverElement_Type_Line());
/* 206 */             nElements.add(new MenuElement_HoverElement(nData));
/* 207 */             nData.clear();
/*     */             
/* 209 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Unlocked") + ": ", "" + 
/* 210 */                   (Game.getCiv(Game.player.iCivID)).goldenAge.getGoldenAgeMilitary() + " / " + GameValues.iGoldenAge_MilitarySize, Images.goldenGreen, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/*     */ 
/*     */             
/* 213 */             nElements.add(new MenuElement_HoverElement(nData));
/* 214 */             nData.clear();
/*     */             
/* 216 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 221 */             Game.gameThreadTurns.updateGoldenAge_Military(Game.player.iCivID);
/*     */           }
/*     */         });
/* 224 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */     
/* 226 */     menuElements.add(new Button_GoldenAge(Game.lang.get("GAScience"), paddingLeft, buttonY, menuWidth - paddingLeft * 2, Images.goldenBlue, Images.infrastructure, Images.buildings, Game.lang
/*     */ 
/*     */ 
/*     */           
/* 230 */           .get("DevelopedInfrastructure") + ": ", "" + 
/* 231 */           CFG.getPrecision2((Game.getCiv(Game.player.iCivID)).eventsData.getDevelopedInfrastructure(), 10) + " / " + CFG.getPrecision2(GameValues.goldenAge.GA_SCIENCE_DEVELOPED_INFRASTRUCTURE[Math.min((Game.getCiv(Game.player.iCivID)).goldenAge.getGoldenAgeScience(), GameValues.iGoldenAge_ScienceSize - 1)], 10), Game.lang
/* 232 */           .get("AdministrativeBuildingsConstructed") + ": ", "" + 
/* 233 */           CFG.getPrecision2((Game.getCiv(Game.player.iCivID)).eventsData2.getAdministrativeBuildingsConstructed(), 10) + " / " + CFG.getPrecision2(GameValues.goldenAge.GA_SCIENCE_ADMINISTRATIVE_BUILDINGS[Math.min((Game.getCiv(Game.player.iCivID)).goldenAge.getGoldenAgeScience(), GameValues.iGoldenAge_ScienceSize - 1)], 10), "" + 
/* 234 */           (Game.getCiv(Game.player.iCivID)).goldenAge.getGoldenAgeScience() + " / " + GameValues.iGoldenAge_ScienceSize + "")
/*     */         {
/*     */           public void buildElementHover() {
/* 237 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 238 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 240 */             nData.add(new MenuElement_HoverElement_Type_Title(Images.goldenBlue, "", Game.lang.get("GoldenAge"), Colors.HOVER_GOLD, Game.lang.get("GAScience"), "", Colors.HOVER_RIGHT));
/* 241 */             nElements.add(new MenuElement_HoverElement(nData));
/* 242 */             nData.clear();
/*     */             
/* 244 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("ResearchPerMonth") + ": ", "+" + CFG.getPrecision2(GameValues.goldenAge.GA_SCIENCE_RESEARCH[Math.min((Game.getCiv(Game.player.iCivID)).goldenAge.getGoldenAgeScience(), GameValues.iGoldenAge_ScienceSize - 1)], 100), Game_Calendar.IMG_TECHNOLOGY, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_POSITIVE));
/* 245 */             nElements.add(new MenuElement_HoverElement(nData));
/* 246 */             nData.clear();
/*     */             
/* 248 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("MonthlyLegacy") + ": ", "+" + CFG.getPrecision2(GameValues.goldenAge.GA_SCIENCE_LEGACY[Math.min((Game.getCiv(Game.player.iCivID)).goldenAge.getGoldenAgeScience(), GameValues.iGoldenAge_ScienceSize - 1)], 100), Game_Calendar.IMG_TECHNOLOGY, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_POSITIVE));
/* 249 */             nElements.add(new MenuElement_HoverElement(nData));
/* 250 */             nData.clear();
/*     */             
/* 252 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Duration") + ": ", "" + Game.lang.get("XDays", GameValues.goldenAge.GA_SCIENCE_DURATION_DAYS[Math.min((Game.getCiv(Game.player.iCivID)).goldenAge.getGoldenAgeScience(), GameValues.iGoldenAge_ScienceSize - 1)]), Images.time, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 253 */             nElements.add(new MenuElement_HoverElement(nData));
/* 254 */             nData.clear();
/*     */             
/* 256 */             nData.add(new MenuElement_HoverElement_Type_Line());
/* 257 */             nElements.add(new MenuElement_HoverElement(nData));
/* 258 */             nData.clear();
/*     */             
/* 260 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Unlocked") + ": ", "" + 
/* 261 */                   (Game.getCiv(Game.player.iCivID)).goldenAge.getGoldenAgeScience() + " / " + GameValues.iGoldenAge_ScienceSize, Images.goldenBlue, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/*     */ 
/*     */             
/* 264 */             nElements.add(new MenuElement_HoverElement(nData));
/* 265 */             nData.clear();
/*     */             
/* 267 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 272 */             Game.gameThreadTurns.updateGoldenAge_Science(Game.player.iCivID);
/*     */           }
/*     */         });
/* 275 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */     
/* 277 */     menuY += InGame_CourtOptions.menuH;
/* 278 */     int menuHeight = Math.min(buttonY, CFG.GAME_HEIGHT - menuY - CFG.PADDING * 3);
/*     */     
/* 280 */     menuElements.add(new Empty(0, 0, menuWidth, Math.max(buttonY, menuHeight)));
/*     */     
/* 282 */     initMenu(null, menuX, menuY, menuWidth, menuHeight, menuElements, false, false);
/*     */     
/* 284 */     this.drawScrollPositionAlways = false;
/*     */     
/* 286 */     Game.menuManager.setInGame_CivOptions_Title(Game.lang.get("GoldenAge"));
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 291 */     if (InGame_Court.lTime + 60L >= CFG.currentTimeMillis) {
/* 292 */       iTranslateX = iTranslateX - CFG.BUTTON_WIDTH + (int)(CFG.BUTTON_WIDTH * (float)(CFG.currentTimeMillis - InGame_Court.lTime) / 60.0F);
/*     */     }
/*     */     
/* 295 */     Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() - InGame_CourtOptions.menuH + iTranslateY, getWidth(), getHeight() + InGame_CourtOptions.menuH + CFG.PADDING);
/* 296 */     Renderer.drawMenusBox(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight() + CFG.PADDING, false, Images.insideTop500, Images.insideBot500);
/* 297 */     ImageManager.getImage(Images.rulerOver).draw2(oSB, getPosX() + getWidth() / 2 - ImageManager.getImage(Images.rulerOver).getWidth() / 2 + iTranslateX, getPosY() + iTranslateY, getWidth(), Math.min(getHeight(), ImageManager.getImage(Images.rulerOver).getHeight()));
/*     */     
/* 299 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setVisible(boolean visible) {
/* 304 */     super.setVisible(visible);
/* 305 */     InGame_Court.lTime = CFG.currentTimeMillis;
/* 306 */     InGame_Court.lTime2 = CFG.currentTimeMillis;
/*     */   }
/*     */ 
/*     */   
/*     */   public void onHovered() {
/* 311 */     super.onHovered();
/* 312 */     Game.menuManager.setOrderOfMenu_InGameCourt();
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusInGame\Court\InGame_Court_GoldenAges.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */