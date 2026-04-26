/*     */ package aoc.kingdoms.lukasz.menusInGame;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.events.Event;
/*     */ import aoc.kingdoms.lukasz.events.EventsManager;
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.jakowski.SoundsManager;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitle;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitleIMG_FlagCenter2;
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
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG_Mission;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_Title_v2Center;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Court.InGame_Court;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Court.InGame_CourtOptions2;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ public class InGame_Missions
/*     */   extends Menu {
/*     */   protected static final int ANIMATION_TIME = 60;
/*  42 */   public static long lTime = 0L;
/*     */   
/*     */   public InGame_Missions() {
/*  45 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  47 */     int paddingLeft = CFG.PADDING * 2 + Images.boxTitleBORDERWIDTH;
/*  48 */     int titleHeight = ImageManager.getImage(Images.title500).getHeight();
/*     */     
/*  50 */     int menuWidth = ImageManager.getImage(Images.title500).getWidth();
/*     */     
/*  52 */     int menuX = InGame_CourtOptions2.getOtherMenuPosX_2();
/*  53 */     int menuY = ImageManager.getImage(Images.flagBG).getHeight() + Renderer.boxBGExtraY + CFG.PADDING + ImageManager.getImage(Images.title500).getHeight();
/*     */     
/*  55 */     int buttonYPadding = CFG.PADDING;
/*  56 */     int buttonY = CFG.PADDING;
/*     */     
/*  58 */     int iCivID = Game.player.iCivID;
/*  59 */     int tAddedMissions = 0;
/*     */     
/*  61 */     menuElements.add(new ButtonCurrentSituation(Game.lang.get(GameValues.court.COUNCIL_NAME), Images.council, paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.BUTTON_HEIGHT4, ImageManager.getImage(Images.council).getWidth() + CFG.PADDING * 4, true)
/*     */         {
/*     */           public void actionElement() {
/*  64 */             InGame_Court.iActiveCivID = Game.player.iCivID;
/*  65 */             Game.menuManager.rebuildInGame_Court();
/*  66 */             Game.menuManager.setVisibleInGame_Court(true);
/*     */             
/*  68 */             InGame_Court.lTime = 0L;
/*     */             
/*  70 */             Game.setRegroupArmyMode(false);
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/*  75 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  76 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/*  78 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get(GameValues.court.COUNCIL_NAME), Colors.HOVER_GOLD));
/*  79 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.council, CFG.PADDING, 0));
/*  80 */             nElements.add(new MenuElement_HoverElement(nData));
/*  81 */             nData.clear();
/*     */             
/*  83 */             this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */           }
/*     */ 
/*     */           
/*     */           public int getSFX() {
/*  88 */             return SoundsManager.getClickSound_CivOptions();
/*     */           }
/*     */         });
/*  91 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/*  93 */     menuElements.add(new Text_Title_v2Center(Game.lang.get("GoldenAge"), -1, CFG.FONT_BOLD, Images.boxTitleBORDERWIDTH, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 6));
/*  94 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */     
/*  96 */     menuElements.add(new Button_GoldenAge(Game.lang.get("GAProsperity"), paddingLeft, buttonY, menuWidth - paddingLeft * 2, Images.goldenGold, Game_Calendar.IMG_ECONOMY, Images.buildings, Game.lang
/*     */ 
/*     */ 
/*     */           
/* 100 */           .get("InvestedInEconomy") + ": ", "" + 
/* 101 */           CFG.getPrecision2((Game.getCiv(Game.player.iCivID)).eventsData.getInvestedInEconomy() / 100.0F, 10) + " / " + CFG.getPrecision2(GameValues.goldenAge.GA_PROSPERITY_INVESTED_IN_ECONOMY[Math.min((Game.getCiv(Game.player.iCivID)).goldenAge.getGoldenAgeProsperity(), GameValues.goldenAge.GA_PROSPERITY_INVESTED_IN_ECONOMY.length - 1)], 10), Game.lang
/* 102 */           .get("EconomyBuildingsConstructed") + ": ", "" + 
/* 103 */           CFG.getPrecision2((Game.getCiv(Game.player.iCivID)).eventsData2.getEconomyBuildingsConstructed(), 10) + " / " + CFG.getPrecision2(GameValues.goldenAge.GA_PROSPERITY_ECONOMY_BUILDINGS[Math.min((Game.getCiv(Game.player.iCivID)).goldenAge.getGoldenAgeProsperity(), GameValues.goldenAge.GA_PROSPERITY_INVESTED_IN_ECONOMY.length - 1)], 10), "" + 
/* 104 */           (Game.getCiv(Game.player.iCivID)).goldenAge.getGoldenAgeProsperity() + " / " + GameValues.goldenAge.GA_PROSPERITY_INVESTED_IN_ECONOMY.length + "")
/*     */         {
/*     */           public void buildElementHover() {
/* 107 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 108 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 110 */             nData.add(new MenuElement_HoverElement_Type_Title(Images.goldenGold, "", Game.lang.get("GoldenAge"), Colors.HOVER_GOLD, Game.lang.get("GAProsperity"), "", Colors.HOVER_RIGHT));
/* 111 */             nElements.add(new MenuElement_HoverElement(nData));
/* 112 */             nData.clear();
/*     */             
/* 114 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("MonthlyIncome") + ": ", "+" + CFG.getPrecision2(GameValues.goldenAge.GA_PROSPERITY_MONTHLY_INCOME[Math.min((Game.getCiv(Game.player.iCivID)).goldenAge.getGoldenAgeProsperity(), GameValues.iGoldenAge_ProsperitySize - 1)], 100), Images.gold, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_POSITIVE));
/* 115 */             nElements.add(new MenuElement_HoverElement(nData));
/* 116 */             nData.clear();
/*     */             
/* 118 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("IncomeProduction") + ": ", "+" + CFG.getPrecision2(GameValues.goldenAge.GA_PROSPERITY_INCOME_PRODUCTION[Math.min((Game.getCiv(Game.player.iCivID)).goldenAge.getGoldenAgeProsperity(), GameValues.iGoldenAge_ProsperitySize - 1)], 100) + "%", Images.goods, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_POSITIVE));
/* 119 */             nElements.add(new MenuElement_HoverElement(nData));
/* 120 */             nData.clear();
/*     */             
/* 122 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Duration") + ": ", "" + Game.lang.get("XDays", GameValues.goldenAge.GA_PROSPERITY_DURATION_DAYS[Math.min((Game.getCiv(Game.player.iCivID)).goldenAge.getGoldenAgeProsperity(), GameValues.iGoldenAge_ProsperitySize - 1)]), Images.time, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 123 */             nElements.add(new MenuElement_HoverElement(nData));
/* 124 */             nData.clear();
/*     */             
/* 126 */             nData.add(new MenuElement_HoverElement_Type_Line());
/* 127 */             nElements.add(new MenuElement_HoverElement(nData));
/* 128 */             nData.clear();
/*     */             
/* 130 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Unlocked") + ": ", "" + 
/* 131 */                   (Game.getCiv(Game.player.iCivID)).goldenAge.getGoldenAgeProsperity() + " / " + GameValues.goldenAge.GA_PROSPERITY_INVESTED_IN_ECONOMY.length, Images.goldenGold, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/*     */ 
/*     */             
/* 134 */             nElements.add(new MenuElement_HoverElement(nData));
/* 135 */             nData.clear();
/*     */             
/* 137 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 142 */             Game.gameThreadTurns.updateGoldenAge_Prosperity(Game.player.iCivID);
/*     */           }
/*     */         });
/* 145 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */ 
/*     */     
/* 148 */     menuElements.add(new Button_GoldenAge(Game.lang.get("GAMilitary"), paddingLeft, buttonY, menuWidth - paddingLeft * 2, Images.goldenGreen, Game_Calendar.IMG_MANPOWER, Images.buildings, Game.lang
/*     */ 
/*     */ 
/*     */           
/* 152 */           .get("IncreasedManpower") + ": ", "" + 
/* 153 */           CFG.getPrecision2((Game.getCiv(Game.player.iCivID)).eventsData.getIncreasedManpower() / 100.0F, 10) + " / " + CFG.getPrecision2(GameValues.goldenAge.GA_MILITARY_INCREASED_MANPOWER[Math.min((Game.getCiv(Game.player.iCivID)).goldenAge.getGoldenAgeMilitary(), GameValues.goldenAge.GA_MILITARY_INCREASED_MANPOWER.length - 1)], 10), Game.lang
/* 154 */           .get("MilitaryBuildingsConstructed") + ": ", "" + 
/* 155 */           CFG.getPrecision2((Game.getCiv(Game.player.iCivID)).eventsData2.getMilitaryBuildingsConstructed(), 10) + " / " + CFG.getPrecision2(GameValues.goldenAge.GA_MILITARY_MILITARY_BUILDINGS[Math.min((Game.getCiv(Game.player.iCivID)).goldenAge.getGoldenAgeMilitary(), GameValues.goldenAge.GA_MILITARY_INCREASED_MANPOWER.length - 1)], 10), "" + 
/* 156 */           (Game.getCiv(Game.player.iCivID)).goldenAge.getGoldenAgeMilitary() + " / " + GameValues.goldenAge.GA_MILITARY_INCREASED_MANPOWER.length + "")
/*     */         {
/*     */           public void buildElementHover() {
/* 159 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 160 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 162 */             nData.add(new MenuElement_HoverElement_Type_Title(Images.goldenGreen, "", Game.lang.get("GoldenAge"), Colors.HOVER_GOLD, Game.lang.get("GAMilitary"), "", Colors.HOVER_RIGHT));
/* 163 */             nElements.add(new MenuElement_HoverElement(nData));
/* 164 */             nData.clear();
/*     */             
/* 166 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("UnitsAttack") + ": ", "+" + GameValues.goldenAge.GA_MILITARY_UNITS_ATTACK[Math.min((Game.getCiv(Game.player.iCivID)).goldenAge.getGoldenAgeMilitary(), GameValues.iGoldenAge_MilitarySize - 1)], Images.attack, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_POSITIVE));
/* 167 */             nElements.add(new MenuElement_HoverElement(nData));
/* 168 */             nData.clear();
/*     */             
/* 170 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("UnitsDefense") + ": ", "+" + GameValues.goldenAge.GA_MILITARY_UNITS_DEFENSE[Math.min((Game.getCiv(Game.player.iCivID)).goldenAge.getGoldenAgeMilitary(), GameValues.iGoldenAge_MilitarySize - 1)], Images.defense, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_POSITIVE));
/* 171 */             nElements.add(new MenuElement_HoverElement(nData));
/* 172 */             nData.clear();
/*     */             
/* 174 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("MaximumManpower") + ": ", "+" + CFG.getPrecision2(100.0F * GameValues.goldenAge.GA_MILITARY_MAX_MANPOWER_PERC[Math.min((Game.getCiv(Game.player.iCivID)).goldenAge.getGoldenAgeMilitary(), GameValues.iGoldenAge_MilitarySize - 1)], 10) + "%", Game_Calendar.IMG_MANPOWER, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_POSITIVE));
/* 175 */             nElements.add(new MenuElement_HoverElement(nData));
/* 176 */             nData.clear();
/*     */             
/* 178 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Duration") + ": ", "" + Game.lang.get("XDays", GameValues.goldenAge.GA_MILITARY_DURATION_DAYS[Math.min((Game.getCiv(Game.player.iCivID)).goldenAge.getGoldenAgeMilitary(), GameValues.iGoldenAge_MilitarySize - 1)]), Images.time, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 179 */             nElements.add(new MenuElement_HoverElement(nData));
/* 180 */             nData.clear();
/*     */             
/* 182 */             nData.add(new MenuElement_HoverElement_Type_Line());
/* 183 */             nElements.add(new MenuElement_HoverElement(nData));
/* 184 */             nData.clear();
/*     */             
/* 186 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Unlocked") + ": ", "" + 
/* 187 */                   (Game.getCiv(Game.player.iCivID)).goldenAge.getGoldenAgeMilitary() + " / " + GameValues.goldenAge.GA_MILITARY_INCREASED_MANPOWER.length, Images.goldenGreen, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/*     */ 
/*     */             
/* 190 */             nElements.add(new MenuElement_HoverElement(nData));
/* 191 */             nData.clear();
/*     */             
/* 193 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 198 */             Game.gameThreadTurns.updateGoldenAge_Military(Game.player.iCivID);
/*     */           }
/*     */         });
/* 201 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */     
/* 203 */     menuElements.add(new Button_GoldenAge(Game.lang.get("GAScience"), paddingLeft, buttonY, menuWidth - paddingLeft * 2, Images.goldenBlue, Images.infrastructure, Images.buildings, Game.lang
/*     */ 
/*     */ 
/*     */           
/* 207 */           .get("DevelopedInfrastructure") + ": ", "" + 
/* 208 */           CFG.getPrecision2((Game.getCiv(Game.player.iCivID)).eventsData.getDevelopedInfrastructure(), 10) + " / " + CFG.getPrecision2(GameValues.goldenAge.GA_SCIENCE_DEVELOPED_INFRASTRUCTURE[Math.min((Game.getCiv(Game.player.iCivID)).goldenAge.getGoldenAgeScience(), GameValues.goldenAge.GA_SCIENCE_DEVELOPED_INFRASTRUCTURE.length - 1)], 10), Game.lang
/* 209 */           .get("AdministrativeBuildingsConstructed") + ": ", "" + 
/* 210 */           CFG.getPrecision2((Game.getCiv(Game.player.iCivID)).eventsData2.getAdministrativeBuildingsConstructed(), 10) + " / " + CFG.getPrecision2(GameValues.goldenAge.GA_SCIENCE_ADMINISTRATIVE_BUILDINGS[Math.min((Game.getCiv(Game.player.iCivID)).goldenAge.getGoldenAgeScience(), GameValues.goldenAge.GA_SCIENCE_DEVELOPED_INFRASTRUCTURE.length - 1)], 10), "" + 
/* 211 */           (Game.getCiv(Game.player.iCivID)).goldenAge.getGoldenAgeScience() + " / " + GameValues.goldenAge.GA_SCIENCE_DEVELOPED_INFRASTRUCTURE.length + "")
/*     */         {
/*     */           public void buildElementHover() {
/* 214 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 215 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 217 */             nData.add(new MenuElement_HoverElement_Type_Title(Images.goldenBlue, "", Game.lang.get("GoldenAge"), Colors.HOVER_GOLD, Game.lang.get("GAScience"), "", Colors.HOVER_RIGHT));
/* 218 */             nElements.add(new MenuElement_HoverElement(nData));
/* 219 */             nData.clear();
/*     */             
/* 221 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("ResearchPerMonth") + ": ", "+" + CFG.getPrecision2(GameValues.goldenAge.GA_SCIENCE_RESEARCH[Math.min((Game.getCiv(Game.player.iCivID)).goldenAge.getGoldenAgeScience(), GameValues.iGoldenAge_ScienceSize - 1)], 100), Game_Calendar.IMG_TECHNOLOGY, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_POSITIVE));
/* 222 */             nElements.add(new MenuElement_HoverElement(nData));
/* 223 */             nData.clear();
/*     */             
/* 225 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("MonthlyLegacy") + ": ", "+" + CFG.getPrecision2(GameValues.goldenAge.GA_SCIENCE_LEGACY[Math.min((Game.getCiv(Game.player.iCivID)).goldenAge.getGoldenAgeScience(), GameValues.iGoldenAge_ScienceSize - 1)], 100), Game_Calendar.IMG_TECHNOLOGY, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_POSITIVE));
/* 226 */             nElements.add(new MenuElement_HoverElement(nData));
/* 227 */             nData.clear();
/*     */             
/* 229 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Duration") + ": ", "" + Game.lang.get("XDays", GameValues.goldenAge.GA_SCIENCE_DURATION_DAYS[Math.min((Game.getCiv(Game.player.iCivID)).goldenAge.getGoldenAgeScience(), GameValues.iGoldenAge_ScienceSize - 1)]), Images.time, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 230 */             nElements.add(new MenuElement_HoverElement(nData));
/* 231 */             nData.clear();
/*     */             
/* 233 */             nData.add(new MenuElement_HoverElement_Type_Line());
/* 234 */             nElements.add(new MenuElement_HoverElement(nData));
/* 235 */             nData.clear();
/*     */             
/* 237 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Unlocked") + ": ", "" + 
/* 238 */                   (Game.getCiv(Game.player.iCivID)).goldenAge.getGoldenAgeScience() + " / " + GameValues.goldenAge.GA_SCIENCE_DEVELOPED_INFRASTRUCTURE.length, Images.goldenBlue, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/*     */ 
/*     */             
/* 241 */             nElements.add(new MenuElement_HoverElement(nData));
/* 242 */             nData.clear();
/*     */             
/* 244 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 249 */             Game.gameThreadTurns.updateGoldenAge_Science(Game.player.iCivID);
/*     */           }
/*     */         });
/* 252 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */     
/* 254 */     menuElements.add(new Text_Title_v2Center(Game.lang.get("AvailableMissions"), -1, CFG.FONT_BOLD, Images.boxTitleBORDERWIDTH, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 6));
/* 255 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */     int i;
/* 257 */     for (i = 0; i < EventsManager.iEventsSize; i++) {
/* 258 */       if (((Event)EventsManager.events.get(i)).show_in_missions && 
/* 259 */         !(Game.getCiv(iCivID)).eventsDataVariables.hasVariable(((Event)EventsManager.events.get(i)).id)) {
/* 260 */         menuElements.add(new Text_StaticBG_Mission("" + Game.lang.get(((Event)EventsManager.events.get(i)).title), CFG.FONT_REGULAR_SMALL, CFG.PADDING * 4, paddingLeft, buttonY, menuWidth - paddingLeft * 2, 0, i, ((Event)EventsManager.events.get(i)).mission_image));
/*     */         
/* 262 */         buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/* 263 */         tAddedMissions++;
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 268 */     for (i = 0; i < EventsManager.iEventsScenarioSize; i++) {
/* 269 */       if (((Event)EventsManager.eventsScenario.get(i)).show_in_missions && 
/* 270 */         !(Game.getCiv(iCivID)).eventsDataVariables.hasVariable(((Event)EventsManager.eventsScenario.get(i)).id)) {
/* 271 */         menuElements.add(new Text_StaticBG_Mission("" + Game.lang.get(((Event)EventsManager.eventsScenario.get(i)).title), CFG.FONT_REGULAR_SMALL, CFG.PADDING * 4, paddingLeft, buttonY, menuWidth - paddingLeft * 2, 0, i, ((Event)EventsManager.eventsScenario.get(i)).mission_image));
/*     */         
/* 273 */         buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/* 274 */         tAddedMissions++;
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 279 */     if (tAddedMissions == 0) {
/* 280 */       menuElements.add(new Text_StaticBG(Game.lang.get("None"), CFG.FONT_REGULAR, -1, paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.BUTTON_HEIGHT2));
/* 281 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     } 
/*     */     
/* 284 */     tAddedMissions = 0;
/*     */     
/* 286 */     menuElements.add(new Text_Title_v2Center(Game.lang.get("Completed"), -1, CFG.FONT_BOLD, Images.boxTitleBORDERWIDTH, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 6));
/* 287 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */     
/* 289 */     for (i = 0; i < EventsManager.iEventsSize; i++) {
/* 290 */       if (((Event)EventsManager.events.get(i)).show_in_missions && 
/* 291 */         (Game.getCiv(iCivID)).eventsDataVariables.hasVariable(((Event)EventsManager.events.get(i)).id)) {
/* 292 */         menuElements.add(new Text_StaticBG_Mission("" + Game.lang.get(((Event)EventsManager.events.get(i)).title), CFG.FONT_REGULAR_SMALL, CFG.PADDING * 4, paddingLeft, buttonY, menuWidth - paddingLeft * 2, 0, i, ((Event)EventsManager.events.get(i)).mission_image));
/*     */         
/* 294 */         buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/* 295 */         tAddedMissions++;
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 300 */     for (i = 0; i < EventsManager.iEventsScenarioSize; i++) {
/* 301 */       if (((Event)EventsManager.eventsScenario.get(i)).show_in_missions && 
/* 302 */         (Game.getCiv(iCivID)).eventsDataVariables.hasVariable(((Event)EventsManager.eventsScenario.get(i)).id)) {
/* 303 */         menuElements.add(new Text_StaticBG_Mission("" + Game.lang.get(((Event)EventsManager.eventsScenario.get(i)).title), CFG.FONT_REGULAR_SMALL, CFG.PADDING * 4, paddingLeft, buttonY, menuWidth - paddingLeft * 2, 0, i, ((Event)EventsManager.eventsScenario.get(i)).mission_image));
/*     */         
/* 305 */         buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/* 306 */         tAddedMissions++;
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 311 */     if (tAddedMissions == 0) {
/* 312 */       menuElements.add(new Text_StaticBG(Game.lang.get("None"), CFG.FONT_REGULAR, -1, paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.BUTTON_HEIGHT2));
/* 313 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     } 
/*     */     
/* 316 */     tAddedMissions = 0;
/*     */     
/* 318 */     menuElements.add(new Text_Title_v2Center(Game.lang.get("Events"), -1, CFG.FONT_BOLD, Images.boxTitleBORDERWIDTH, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 6));
/* 319 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */     
/* 321 */     for (i = 0; i < EventsManager.iEventsSize; i++) {
/* 322 */       if (!((Event)EventsManager.events.get(i)).show_in_missions && 
/* 323 */         !(Game.getCiv(iCivID)).eventsDataVariables.hasVariable(((Event)EventsManager.events.get(i)).id)) {
/* 324 */         menuElements.add(new Text_StaticBG_Mission("" + Game.lang.get(((Event)EventsManager.events.get(i)).title), CFG.FONT_REGULAR_SMALL, CFG.PADDING * 4, paddingLeft, buttonY, menuWidth - paddingLeft * 2, 0, i, ((Event)EventsManager.events.get(i)).mission_image));
/*     */         
/* 326 */         buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/* 327 */         tAddedMissions++;
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 332 */     if (tAddedMissions == 0) {
/* 333 */       menuElements.add(new Text_StaticBG(Game.lang.get("None"), CFG.FONT_REGULAR, -1, paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.BUTTON_HEIGHT2));
/* 334 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 339 */     int menuHeight = Math.min(buttonY, CFG.GAME_HEIGHT - menuY - CFG.PADDING * 3);
/*     */     
/* 341 */     menuElements.add(new Empty(0, 0, menuWidth, Math.max(buttonY, menuHeight)));
/*     */     
/* 343 */     initMenu((MenuTitle)new MenuTitleIMG_FlagCenter2("", false, false, Images.title500)
/*     */         {
/*     */           public long getTime() {
/* 346 */             return InGame_Missions.lTime;
/*     */           }
/*     */ 
/*     */           
/*     */           public int getFlagCivID() {
/* 351 */             return Game.player.iCivID;
/*     */           }
/*     */         }menuX, menuY, menuWidth, menuHeight, menuElements, false, true);
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 358 */     if (lTime + 60L >= CFG.currentTimeMillis) {
/* 359 */       iTranslateX = iTranslateX - CFG.BUTTON_WIDTH + (int)(CFG.BUTTON_WIDTH * (float)(CFG.currentTimeMillis - lTime) / 60.0F);
/*     */     }
/*     */     
/* 362 */     Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() - getTitle().getHeight() + iTranslateY, getWidth(), getHeight() + getTitle().getHeight() + CFG.PADDING);
/* 363 */     Renderer.drawMenusBox(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight() + CFG.PADDING, false, Images.insideTop500, Images.insideBot500);
/* 364 */     ImageManager.getImage(Images.civInfoOver).draw2(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), Math.min(getHeight(), ImageManager.getImage(Images.civInfoOver).getHeight()));
/*     */     
/* 366 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ 
/*     */   
/*     */   public void updateLanguage() {
/* 371 */     super.updateLanguage();
/*     */     
/* 373 */     getTitle().setText(Game.lang.get("Missions"));
/*     */   }
/*     */ 
/*     */   
/*     */   public void setVisible(boolean visible) {
/* 378 */     super.setVisible(visible);
/* 379 */     lTime = CFG.currentTimeMillis;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusInGame\InGame_Missions.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */