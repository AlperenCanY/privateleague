/*     */ package aoc.kingdoms.lukasz.menusInGame.AllianceSpecial;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.map.RulersManager;
/*     */ import aoc.kingdoms.lukasz.map.allianceHRE.Alliance;
/*     */ import aoc.kingdoms.lukasz.map.allianceHRE.HREManager;
/*     */ import aoc.kingdoms.lukasz.map.civilization.CivilizationRanking;
/*     */ import aoc.kingdoms.lukasz.map.province.ProvinceBorderManager;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu.MenuManager;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitle;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitleIMG;
/*     */ import aoc.kingdoms.lukasz.menu_element.Empty;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonFlagRect;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonFlag_AllianceSpecial;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonFlag_Diplomacy;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonGame_Image;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonRuler_Diplomacy;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonStatsRectIMG_Bonuses;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonStatsRectIMG_Rank;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.Button_HRE_Reform;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.Button_HRE_Reform_Green;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.Button_HRE_Reform_Red;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Button_TextBonus;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_FlagCiv_Title;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_FlagCiv_Title_AllianceSpecial;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Line;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text_Desc;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.TextIcon2;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.TextIcon2_Horizontal;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG_ID_FlagCiv;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG_ID_FlagCiv_SpecialEmperor;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG_ID_FlagCiv_SpecialEmpty;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG_ID_Special;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG_TitleSpecial_ID;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_Title_v2_TextLR;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Civ.InGame_Civ;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Court.InGame_CourtOptions2;
/*     */ import aoc.kingdoms.lukasz.menusInGame.InGame_CivBonuses;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Info.InGame_Info;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ public class InGame_AllianceSpecial
/*     */   extends Menu
/*     */ {
/*     */   protected static final int ANIMATION_TIME = 60;
/*  65 */   public static long lTime = 0L;
/*  66 */   public static long lTime2 = 0L;
/*     */   
/*     */   public static int allianceID;
/*     */   
/*     */   public static boolean showFirstTier = true;
/*     */   
/*     */   public static boolean showSecondTier = false;
/*     */   public boolean leaveAllianceConfirm = false;
/*     */   
/*     */   public InGame_AllianceSpecial(int nAllianceID) {
/*  76 */     allianceID = nAllianceID;
/*     */     
/*  78 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  80 */     int paddingLeft = Images.boxTitleBORDERWIDTH + CFG.PADDING * 2;
/*  81 */     int paddingLeft2 = Images.boxTitleBORDERWIDTH + CFG.PADDING;
/*     */     
/*  83 */     int titleHeight = ImageManager.getImage(Images.title500).getHeight();
/*     */     
/*  85 */     int menuWidth = ImageManager.getImage(Images.title500).getWidth();
/*     */ 
/*     */ 
/*     */     
/*  89 */     int menuX = InGame_CourtOptions2.getOtherMenuPosX_2();
/*  90 */     int menuY = ImageManager.getImage(Images.flagBG).getHeight() + Renderer.boxBGExtraY + CFG.PADDING + ImageManager.getImage(Images.title1Red).getHeight();
/*     */     
/*  92 */     int buttonY = CFG.PADDING;
/*  93 */     int buttonX = paddingLeft;
/*     */     
/*  95 */     int topHeight = ButtonRuler_Diplomacy.getButtonHeight() + CFG.PADDING * 2;
/*     */ 
/*     */     
/*  98 */     RulersManager.loadRulerIMG_DiplomacyLeft(((Alliance)Game.alliancesSpecial.get(allianceID)).iLeaderCivID);
/*     */     
/* 100 */     buttonY += CFG.PADDING;
/* 101 */     int statsY = buttonY;
/* 102 */     int topTitleH = CFG.BUTTON_HEIGHT3 - CFG.PADDING * 2;
/*     */     
/* 104 */     menuElements.add(new ButtonRuler_Diplomacy(((Alliance)Game.alliancesSpecial.get(allianceID)).iLeaderCivID, menuWidth - ButtonRuler_Diplomacy.getButtonWidth() - paddingLeft, statsY)
/*     */         {
/*     */           public void actionElement() {
/* 107 */             Game.menuManager.setVisibleInGame_PopUp(false);
/* 108 */             super.actionElement();
/*     */           }
/*     */         });
/*     */     
/* 112 */     menuElements.add(new Text_StaticBG_ID_FlagCiv_SpecialEmperor(Game.lang.get(((Alliance)Game.alliancesSpecial.get(allianceID)).Name_Leader) + ": ", 
/* 113 */           Game.getCiv(((Alliance)Game.alliancesSpecial.get(allianceID)).iLeaderCivID).getCivName(), CFG.FONT_REGULAR, CFG.PADDING * 2, paddingLeft, buttonY, menuWidth - paddingLeft * 2 - CFG.PADDING - 
/* 114 */           ButtonRuler_Diplomacy.getButtonWidth(), topTitleH, ((Alliance)Game.alliancesSpecial.get(allianceID)).iLeaderCivID)
/*     */         {
/*     */           public void actionElement()
/*     */           {
/* 118 */             if (Game.getCiv(((Alliance)Game.alliancesSpecial.get(InGame_AllianceSpecial.allianceID)).iLeaderCivID).getCapitalProvinceID() >= 0) {
/* 119 */               if (Game.iActiveProvince == Game.getCiv(((Alliance)Game.alliancesSpecial.get(InGame_AllianceSpecial.allianceID)).iLeaderCivID).getCapitalProvinceID()) {
/* 120 */                 Game.menuManager.hideCourtCiv();
/* 121 */                 Game.menuManager.setVisibleInGame_Civ(false);
/*     */                 
/* 123 */                 Game.setActiveProvinceID(Game.getCiv(((Alliance)Game.alliancesSpecial.get(InGame_AllianceSpecial.allianceID)).iLeaderCivID).getCapitalProvinceID());
/* 124 */                 Game.menuManager.rebuildInGame_ProvinceInfo(true);
/* 125 */                 ProvinceBorderManager.action.setProvinceID(Game.iActiveProvince);
/*     */                 
/* 127 */                 Game.menuManager.setVisibleInGame_PopUp(false);
/*     */               } else {
/*     */                 
/* 130 */                 Game.mapCoords.centerToProvinceID(Game.getCiv(((Alliance)Game.alliancesSpecial.get(InGame_AllianceSpecial.allianceID)).iLeaderCivID).getCapitalProvinceID());
/*     */                 
/* 132 */                 Game.setActiveProvinceID(Game.getCiv(((Alliance)Game.alliancesSpecial.get(InGame_AllianceSpecial.allianceID)).iLeaderCivID).getCapitalProvinceID());
/* 133 */                 ProvinceBorderManager.action.setProvinceID(Game.iActiveProvince);
/*     */               } 
/*     */             }
/*     */           }
/*     */         });
/*     */     
/* 139 */     statsY += topTitleH + CFG.PADDING;
/* 140 */     int statsY2 = statsY;
/*     */     
/* 142 */     int innerWidth = (menuWidth - paddingLeft * 2 - CFG.PADDING - ButtonRuler_Diplomacy.getButtonWidth() - CFG.PADDING) / 2;
/*     */ 
/*     */     
/* 145 */     menuElements.add(new TextIcon2_Horizontal(
/* 146 */           (Game.getCiv(((Alliance)Game.alliancesSpecial.get(allianceID)).iLeaderCivID).getCapitalProvinceID() >= 0) ? Game.getProvince(Game.getCiv(((Alliance)Game.alliancesSpecial.get(allianceID)).iLeaderCivID).getCapitalProvinceID()).getProvinceName() : "", Images.capital, buttonX, statsY, innerWidth, topTitleH, 
/* 147 */           ImageManager.getImage(Images.capital).getWidth() + CFG.PADDING * 2)
/*     */         {
/*     */           public void buildElementHover()
/*     */           {
/* 151 */             if (Game.getCiv(((Alliance)Game.alliancesSpecial.get(InGame_AllianceSpecial.allianceID)).iLeaderCivID).getCapitalProvinceID() >= 0) {
/* 152 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 153 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */               
/* 155 */               nData.add(new MenuElement_HoverElement_Type_FlagCiv_Title(((Alliance)Game.alliancesSpecial.get(InGame_AllianceSpecial.allianceID)).iLeaderCivID, Game.lang.get("Capital") + ": " + Game.getProvince(Game.getCiv(((Alliance)Game.alliancesSpecial.get(InGame_AllianceSpecial.allianceID)).iLeaderCivID).getCapitalProvinceID()).getProvinceName()));
/* 156 */               nElements.add(new MenuElement_HoverElement(nData));
/* 157 */               nData.clear();
/*     */               
/* 159 */               nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Population") + ": ", CFG.getNumberWithSpaces("" + Game.getProvince(Game.getCiv(((Alliance)Game.alliancesSpecial.get(InGame_AllianceSpecial.allianceID)).iLeaderCivID).getCapitalProvinceID()).getPopulationTotal()), Images.population, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.COLOR_POPULATION));
/* 160 */               nElements.add(new MenuElement_HoverElement(nData));
/* 161 */               nData.clear();
/*     */               
/* 163 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*     */             } else {
/*     */               
/* 166 */               this.menuElementHover = null;
/*     */             } 
/*     */           }
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 172 */             if (Game.getCiv(((Alliance)Game.alliancesSpecial.get(InGame_AllianceSpecial.allianceID)).iLeaderCivID).getCapitalProvinceID() >= 0) {
/* 173 */               if (Game.iActiveProvince == Game.getCiv(((Alliance)Game.alliancesSpecial.get(InGame_AllianceSpecial.allianceID)).iLeaderCivID).getCapitalProvinceID()) {
/* 174 */                 Game.menuManager.hideCourtCiv();
/* 175 */                 Game.menuManager.setVisibleInGame_Civ(false);
/*     */                 
/* 177 */                 Game.setActiveProvinceID(Game.getCiv(((Alliance)Game.alliancesSpecial.get(InGame_AllianceSpecial.allianceID)).iLeaderCivID).getCapitalProvinceID());
/* 178 */                 Game.menuManager.rebuildInGame_ProvinceInfo(true);
/* 179 */                 ProvinceBorderManager.action.setProvinceID(Game.iActiveProvince);
/*     */                 
/* 181 */                 Game.menuManager.setVisibleInGame_PopUp(false);
/*     */               } else {
/*     */                 
/* 184 */                 Game.mapCoords.centerToProvinceID(Game.getCiv(((Alliance)Game.alliancesSpecial.get(InGame_AllianceSpecial.allianceID)).iLeaderCivID).getCapitalProvinceID());
/*     */                 
/* 186 */                 Game.setActiveProvinceID(Game.getCiv(((Alliance)Game.alliancesSpecial.get(InGame_AllianceSpecial.allianceID)).iLeaderCivID).getCapitalProvinceID());
/* 187 */                 ProvinceBorderManager.action.setProvinceID(Game.iActiveProvince);
/*     */               } 
/*     */             }
/*     */           }
/*     */         });
/*     */     
/* 193 */     statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/* 195 */     menuElements.add(new ButtonFlag_AllianceSpecial(allianceID, buttonX + innerWidth / 2 - ButtonFlag_AllianceSpecial.getButtonWidth() / 2, statsY + (ButtonRuler_Diplomacy.getButtonHeight() - topTitleH * 2 - CFG.PADDING * 2) / 2 - ButtonFlag_AllianceSpecial.getButtonHeight() / 2)
/*     */         {
/*     */           public void actionElement() {}
/*     */         });
/*     */ 
/*     */ 
/*     */     
/* 202 */     int innerWidth2 = (innerWidth - CFG.PADDING) / 2;
/* 203 */     int statH2 = (ButtonRuler_Diplomacy.getButtonHeight() - topTitleH - CFG.PADDING * 2) / 2;
/*     */     
/* 205 */     menuElements.add(new TextIcon2("" + CFG.getNumberWithSpaces("" + ((Alliance)Game.alliancesSpecial.get(allianceID)).getNumOfCivilizations()), getCivilizationsIMG(), buttonX + innerWidth + CFG.PADDING, statsY2, innerWidth2, statH2)
/*     */         {
/*     */           public void buildElementHover() {
/* 208 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 209 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 211 */             nData.add(new MenuElement_HoverElement_Type_FlagCiv_Title_AllianceSpecial(InGame_AllianceSpecial.allianceID, Game.lang.get("Civilizations") + ": " + ((Alliance)Game.alliancesSpecial.get(InGame_AllianceSpecial.allianceID)).getNumOfCivilizations()));
/* 212 */             nElements.add(new MenuElement_HoverElement(nData));
/* 213 */             nData.clear();
/*     */             
/* 215 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Civilizations") + ": ", CFG.getNumberWithSpaces("" + ((Alliance)Game.alliancesSpecial.get(InGame_AllianceSpecial.allianceID)).getNumOfCivilizations()), InGame_AllianceSpecial.this.getCivilizationsIMG(), CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 216 */             nElements.add(new MenuElement_HoverElement(nData));
/* 217 */             nData.clear();
/*     */             
/* 219 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 222 */     menuElements.add(new TextIcon2("" + CFG.getNumberWithSpaces("" + ((Alliance)Game.alliancesSpecial.get(allianceID)).getProvinces()), Images.provinces, buttonX + innerWidth + CFG.PADDING * 2 + innerWidth2, statsY2, innerWidth2, statH2)
/*     */         {
/*     */           public void buildElementHover() {
/* 225 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 226 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 228 */             nData.add(new MenuElement_HoverElement_Type_FlagCiv_Title_AllianceSpecial(InGame_AllianceSpecial.allianceID, Game.lang.get("Civilizations") + ": " + ((Alliance)Game.alliancesSpecial.get(InGame_AllianceSpecial.allianceID)).getNumOfCivilizations()));
/* 229 */             nElements.add(new MenuElement_HoverElement(nData));
/* 230 */             nData.clear();
/*     */             
/* 232 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Provinces") + ": ", CFG.getNumberWithSpaces("" + ((Alliance)Game.alliancesSpecial.get(InGame_AllianceSpecial.allianceID)).getProvinces()), Images.provinces, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 233 */             nElements.add(new MenuElement_HoverElement(nData));
/* 234 */             nData.clear();
/*     */             
/* 236 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/*     */     
/* 240 */     statsY2 += statH2 + CFG.PADDING;
/*     */     
/* 242 */     menuElements.add(new TextIcon2("" + CFG.getShortNumber(((Alliance)Game.alliancesSpecial.get(allianceID)).getPopulation()), Images.population, buttonX + innerWidth + CFG.PADDING, statsY2, innerWidth2, statH2)
/*     */         {
/*     */           public void buildElementHover() {
/* 245 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 246 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 248 */             nData.add(new MenuElement_HoverElement_Type_FlagCiv_Title_AllianceSpecial(InGame_AllianceSpecial.allianceID, Game.lang.get("Civilizations") + ": " + ((Alliance)Game.alliancesSpecial.get(InGame_AllianceSpecial.allianceID)).getNumOfCivilizations()));
/* 249 */             nElements.add(new MenuElement_HoverElement(nData));
/* 250 */             nData.clear();
/*     */             
/* 252 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Population") + ": ", CFG.getNumberWithSpaces("" + ((Alliance)Game.alliancesSpecial.get(InGame_AllianceSpecial.allianceID)).getPopulation()), Images.population, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.COLOR_POPULATION));
/* 253 */             nElements.add(new MenuElement_HoverElement(nData));
/* 254 */             nData.clear();
/*     */             
/* 256 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */ 
/*     */           
/*     */           protected Color getColor(boolean isActive) {
/* 261 */             return Colors.getColorPopulation(isActive, getIsHovered());
/*     */           }
/*     */         });
/* 264 */     menuElements.add(new TextIcon2("" + CFG.getShortNumber(((Alliance)Game.alliancesSpecial.get(allianceID)).getEconomy()), Game_Calendar.IMG_ECONOMY, buttonX + innerWidth + CFG.PADDING * 2 + innerWidth2, statsY2, innerWidth2, statH2)
/*     */         {
/*     */           public void buildElementHover() {
/* 267 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 268 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 270 */             nData.add(new MenuElement_HoverElement_Type_FlagCiv_Title_AllianceSpecial(InGame_AllianceSpecial.allianceID, Game.lang.get("Civilizations") + ": " + ((Alliance)Game.alliancesSpecial.get(InGame_AllianceSpecial.allianceID)).getNumOfCivilizations()));
/* 271 */             nElements.add(new MenuElement_HoverElement(nData));
/* 272 */             nData.clear();
/*     */             
/* 274 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Economy") + ": ", CFG.getNumberWithSpaces("" + ((Alliance)Game.alliancesSpecial.get(InGame_AllianceSpecial.allianceID)).getEconomy()), Game_Calendar.IMG_ECONOMY, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 275 */             nElements.add(new MenuElement_HoverElement(nData));
/* 276 */             nData.clear();
/*     */             
/* 278 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/*     */ 
/*     */ 
/*     */     
/* 284 */     buttonY -= CFG.PADDING;
/* 285 */     menuElements.add(new Text_StaticBG_ID_FlagCiv_SpecialEmpty(paddingLeft2, buttonY, menuWidth - paddingLeft2 * 2, topHeight));
/*     */     
/* 287 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/* 288 */     buttonX = paddingLeft;
/*     */ 
/*     */     
/* 291 */     if (((Alliance)Game.alliancesSpecial.get(allianceID)).typeOfAlliance == 0) {
/* 292 */       int maxIconW = ImageManager.getImage(Images.gold).getWidth();
/* 293 */       int statW = (menuWidth - paddingLeft * 2 - CFG.PADDING * 2) / 3;
/* 294 */       int statH = CFG.TEXT_HEIGHT + CFG.PADDING * 4;
/*     */       
/* 296 */       menuElements.add(new ButtonStatsRectIMG_Bonuses("", "+" + 
/*     */             
/* 298 */             CFG.getPrecision2(HREManager.getIncome_Emperor(allianceID), 100), Images.gold, buttonX, buttonY, statW, statH, maxIconW)
/*     */           {
/*     */ 
/*     */             
/*     */             public void buildElementHover()
/*     */             {
/* 304 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 305 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */               
/* 307 */               nData.add(new MenuElement_HoverElement_Type_FlagCiv_Title(((Alliance)Game.alliancesSpecial.get(InGame_AllianceSpecial.allianceID)).iLeaderCivID, Game.lang.get(((Alliance)Game.alliancesSpecial.get(InGame_AllianceSpecial.allianceID)).Name_Leader)));
/* 308 */               nElements.add(new MenuElement_HoverElement(nData));
/* 309 */               nData.clear();
/*     */               
/* 311 */               nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("MonthlyIncome") + ": ", "+" + CFG.getPrecision2(HREManager.getIncome_Emperor(InGame_AllianceSpecial.allianceID), 100), Images.gold, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_POSITIVE));
/* 312 */               nElements.add(new MenuElement_HoverElement(nData));
/* 313 */               nData.clear();
/*     */               
/* 315 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*     */             }
/*     */           });
/*     */       
/* 319 */       menuElements.add(new ButtonStatsRectIMG_Bonuses("", "+" + 
/*     */             
/* 321 */             CFG.getPrecision2(HREManager.getManpower_Emperor(allianceID), 1), Game_Calendar.IMG_MANPOWER, buttonX + statW + CFG.PADDING, buttonY, statW, statH, maxIconW)
/*     */           {
/*     */ 
/*     */             
/*     */             public void buildElementHover()
/*     */             {
/* 327 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 328 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */               
/* 330 */               nData.add(new MenuElement_HoverElement_Type_FlagCiv_Title(((Alliance)Game.alliancesSpecial.get(InGame_AllianceSpecial.allianceID)).iLeaderCivID, Game.lang.get(((Alliance)Game.alliancesSpecial.get(InGame_AllianceSpecial.allianceID)).Name_Leader)));
/* 331 */               nElements.add(new MenuElement_HoverElement(nData));
/* 332 */               nData.clear();
/*     */               
/* 334 */               nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("MaximumManpower") + ": ", "+" + CFG.getPrecision2(HREManager.getManpower_Emperor(InGame_AllianceSpecial.allianceID), 1), Game_Calendar.IMG_MANPOWER, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_POSITIVE));
/* 335 */               nElements.add(new MenuElement_HoverElement(nData));
/* 336 */               nData.clear();
/*     */               
/* 338 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*     */             }
/*     */           });
/*     */       
/* 342 */       menuElements.add(new ButtonStatsRectIMG_Bonuses("", "+" + 
/*     */             
/* 344 */             CFG.getPrecision2(GameValues.hre.HRE_EMPEROR_REGIMENTS, 1), Images.regimentsLimit, buttonX + statW * 2 + CFG.PADDING * 2, buttonY, statW, statH, maxIconW)
/*     */           {
/*     */ 
/*     */             
/*     */             public void buildElementHover()
/*     */             {
/* 350 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 351 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */               
/* 353 */               nData.add(new MenuElement_HoverElement_Type_FlagCiv_Title(((Alliance)Game.alliancesSpecial.get(InGame_AllianceSpecial.allianceID)).iLeaderCivID, Game.lang.get(((Alliance)Game.alliancesSpecial.get(InGame_AllianceSpecial.allianceID)).Name_Leader)));
/* 354 */               nElements.add(new MenuElement_HoverElement(nData));
/* 355 */               nData.clear();
/*     */               
/* 357 */               nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("RegimentsLimit") + ": ", "+" + CFG.getPrecision2(GameValues.hre.HRE_EMPEROR_REGIMENTS, 1), Images.regimentsLimit, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_POSITIVE));
/* 358 */               nElements.add(new MenuElement_HoverElement(nData));
/* 359 */               nData.clear();
/*     */               
/* 361 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*     */             }
/*     */           });
/*     */       
/* 365 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 370 */     if (((Alliance)Game.alliancesSpecial.get(allianceID)).typeOfAlliance == 1) {
/* 371 */       menuElements.add(new TextIcon2_Horizontal(Game.lang.get("DefensiveAlliance"), Images.defensivePact, paddingLeft, buttonY, menuWidth - paddingLeft * 2, topTitleH, 
/* 372 */             ImageManager.getImage(Images.defensivePact).getWidth() + CFG.PADDING * 2)
/*     */           {
/*     */             public void actionElement() {}
/*     */           });
/*     */ 
/*     */       
/* 378 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     } 
/*     */     
/* 381 */     int buttonYBefore = buttonY;
/* 382 */     buttonY += CFG.PADDING;
/*     */     
/* 384 */     menuElements.add(new Text_StaticBG_TitleSpecial_ID(Game.lang.get(((Alliance)Game.alliancesSpecial.get(allianceID)).Name_FirstTier), CFG.FONT_REGULAR, -1, paddingLeft, buttonY, menuWidth - paddingLeft * 2, topTitleH, allianceID)
/*     */         {
/*     */           public void buildElementHover() {
/* 387 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 388 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 390 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(getText() + ": ", CFG.getNumberWithSpaces("" + ((Alliance)Game.alliancesSpecial.get(InGame_AllianceSpecial.allianceID)).getNumOfCivilizations_FirstTier()), InGame_AllianceSpecial.this.getCivilizationsIMG(), CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 391 */             nElements.add(new MenuElement_HoverElement(nData));
/* 392 */             nData.clear();
/*     */             
/* 394 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 399 */             InGame_AllianceSpecial.showFirstTier = !InGame_AllianceSpecial.showFirstTier;
/* 400 */             Game.menuManager.rebuildInGame_AllianceSpecial_SavePos(InGame_AllianceSpecial.allianceID);
/* 401 */             InGame_AllianceSpecial.lTime = 0L;
/*     */           }
/*     */         });
/* 404 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/* 405 */     buttonX = paddingLeft;
/*     */     
/* 407 */     if (showFirstTier) {
/* 408 */       int i; for (i = 0; i < ((Alliance)Game.alliancesSpecial.get(allianceID)).firstTier.size(); i++) {
/* 409 */         if (buttonX + ButtonFlag_Diplomacy.getButtonWidth() > menuWidth - paddingLeft) {
/* 410 */           buttonY += ButtonFlag_Diplomacy.getButtonHeight() + CFG.PADDING;
/* 411 */           buttonX = paddingLeft;
/*     */         } 
/*     */         
/* 414 */         if (Game.getCiv(((Integer)((Alliance)Game.alliancesSpecial.get(allianceID)).firstTier.get(i)).intValue()).getNumOfProvinces() > 0) {
/* 415 */           menuElements.add(new ButtonFlag_Diplomacy(((Integer)((Alliance)Game.alliancesSpecial.get(allianceID)).firstTier.get(i)).intValue(), buttonX, buttonY, true) {
/*     */                 public void actionElement() {
/* 417 */                   if (this.iCivID >= 0 && this.iCivID != InGame_Civ.iActiveCivID) {
/* 418 */                     Game.menuManager.setVisibleInGame_PopUp(false);
/* 419 */                     InGame_Civ.iRebuildToCivID = this.iCivID;
/* 420 */                     Game.menuManager.rebuildInGame_Civ();
/* 421 */                     InGame_Civ.lTime = 0L;
/*     */                     
/* 423 */                     if (Game.menuManager.getVisibleInGame_CivBonuses() && 
/* 424 */                       InGame_Civ.iActiveCivID != 0 && InGame_CivBonuses.iCivID != InGame_Civ.iActiveCivID) {
/* 425 */                       InGame_CivBonuses.iCivID = InGame_Civ.iActiveCivID;
/*     */                       
/* 427 */                       Game.menuManager.rebuildInGame_CivBonuses();
/* 428 */                       Game.menuManager.setVisibleInGame_CivBonuses(true);
/*     */                       
/* 430 */                       InGame_CivBonuses.lTime = 0L;
/*     */                     }
/*     */                   
/*     */                   }
/* 434 */                   else if (Game.getCiv(this.iCivID).getCapitalProvinceID() >= 0 && Game.getProvince(Game.getCiv(this.iCivID).getCapitalProvinceID()).getCivID() == this.iCivID) {
/* 435 */                     Game.mapCoords.centerToProvinceID(Game.getCiv(this.iCivID).getCapitalProvinceID());
/*     */                     
/* 437 */                     Game.setActiveProvinceID(Game.getCiv(this.iCivID).getCapitalProvinceID());
/* 438 */                     ProvinceBorderManager.action.setProvinceID(Game.getCiv(this.iCivID).getCapitalProvinceID());
/*     */                     
/* 440 */                     Game.menuManager.setVisibleInGame_PopUp(false);
/*     */                   } 
/*     */                 }
/*     */               });
/* 444 */           buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */         } 
/*     */       } 
/*     */       
/* 448 */       for (i = menuElements.size() - 1; i >= 0; i--) {
/* 449 */         buttonY = Math.max(buttonY, ((MenuElement)menuElements.get(i)).getPosY() + ((MenuElement)menuElements.get(i)).getHeight() + CFG.PADDING);
/*     */       }
/*     */     } 
/*     */     
/* 453 */     menuElements.add(new Text_StaticBG_ID_FlagCiv_SpecialEmpty(paddingLeft2, buttonYBefore, menuWidth - paddingLeft2 * 2, buttonY - buttonYBefore));
/* 454 */     buttonY += CFG.PADDING;
/* 455 */     buttonX = paddingLeft;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 461 */     buttonYBefore = buttonY;
/* 462 */     buttonY += CFG.PADDING;
/*     */     
/* 464 */     menuElements.add(new Text_StaticBG_TitleSpecial_ID(Game.lang.get(((Alliance)Game.alliancesSpecial.get(allianceID)).Name_Rest), CFG.FONT_REGULAR, -1, paddingLeft, buttonY, menuWidth - paddingLeft * 2, topTitleH, allianceID)
/*     */         {
/*     */           public void buildElementHover() {
/* 467 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 468 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 470 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(getText() + ": ", CFG.getNumberWithSpaces("" + ((Alliance)Game.alliancesSpecial.get(InGame_AllianceSpecial.allianceID)).getNumOfCivilizations_SecondTier()), InGame_AllianceSpecial.this.getCivilizationsIMG(), CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 471 */             nElements.add(new MenuElement_HoverElement(nData));
/* 472 */             nData.clear();
/*     */             
/* 474 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 479 */             InGame_AllianceSpecial.showSecondTier = !InGame_AllianceSpecial.showSecondTier;
/* 480 */             Game.menuManager.rebuildInGame_AllianceSpecial_SavePos(InGame_AllianceSpecial.allianceID);
/* 481 */             InGame_AllianceSpecial.lTime = 0L;
/*     */           }
/*     */         });
/* 484 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/* 485 */     buttonX = paddingLeft;
/*     */     
/* 487 */     if (showSecondTier) {
/* 488 */       int i; for (i = 0; i < ((Alliance)Game.alliancesSpecial.get(allianceID)).secondTier.size(); i++) {
/* 489 */         if (buttonX + ButtonFlagRect.getButtonWidth() > menuWidth - paddingLeft) {
/* 490 */           buttonY += ButtonFlagRect.getButtonHeight() + CFG.PADDING / 2;
/* 491 */           buttonX = paddingLeft;
/*     */         } 
/*     */         
/* 494 */         if (Game.getCiv(((Integer)((Alliance)Game.alliancesSpecial.get(allianceID)).secondTier.get(i)).intValue()).getNumOfProvinces() > 0) {
/* 495 */           menuElements.add(new ButtonFlagRect(((Integer)((Alliance)Game.alliancesSpecial.get(allianceID)).secondTier.get(i)).intValue(), buttonX, buttonY, true) {
/*     */                 public void actionElement() {
/* 497 */                   if (this.iCivID >= 0 && this.iCivID != InGame_Civ.iActiveCivID) {
/* 498 */                     Game.menuManager.setVisibleInGame_PopUp(false);
/* 499 */                     InGame_Civ.iRebuildToCivID = this.iCivID;
/* 500 */                     Game.menuManager.rebuildInGame_Civ();
/* 501 */                     InGame_Civ.lTime = 0L;
/*     */                     
/* 503 */                     if (Game.menuManager.getVisibleInGame_CivBonuses() && 
/* 504 */                       InGame_Civ.iActiveCivID != 0 && InGame_CivBonuses.iCivID != InGame_Civ.iActiveCivID) {
/* 505 */                       InGame_CivBonuses.iCivID = InGame_Civ.iActiveCivID;
/*     */                       
/* 507 */                       Game.menuManager.rebuildInGame_CivBonuses();
/* 508 */                       Game.menuManager.setVisibleInGame_CivBonuses(true);
/*     */                       
/* 510 */                       InGame_CivBonuses.lTime = 0L;
/*     */                     }
/*     */                   
/*     */                   }
/* 514 */                   else if (Game.getCiv(this.iCivID).getCapitalProvinceID() >= 0 && Game.getProvince(Game.getCiv(this.iCivID).getCapitalProvinceID()).getCivID() == this.iCivID) {
/* 515 */                     Game.mapCoords.centerToProvinceID(Game.getCiv(this.iCivID).getCapitalProvinceID());
/*     */                     
/* 517 */                     Game.setActiveProvinceID(Game.getCiv(this.iCivID).getCapitalProvinceID());
/* 518 */                     ProvinceBorderManager.action.setProvinceID(Game.getCiv(this.iCivID).getCapitalProvinceID());
/*     */                     
/* 520 */                     Game.menuManager.setVisibleInGame_PopUp(false);
/*     */                   } 
/*     */                 }
/*     */               });
/* 524 */           buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */         } 
/*     */       } 
/*     */       
/* 528 */       for (i = menuElements.size() - 1; i >= 0; i--) {
/* 529 */         buttonY = Math.max(buttonY, ((MenuElement)menuElements.get(i)).getPosY() + ((MenuElement)menuElements.get(i)).getHeight() + CFG.PADDING);
/*     */       }
/*     */     } 
/*     */     
/* 533 */     menuElements.add(new Text_StaticBG_ID_FlagCiv_SpecialEmpty(paddingLeft2, buttonYBefore, menuWidth - paddingLeft2 * 2, buttonY - buttonYBefore));
/* 534 */     buttonY += CFG.PADDING;
/* 535 */     buttonX = paddingLeft;
/*     */     
/* 537 */     if (((Alliance)Game.alliancesSpecial.get(allianceID)).isInAlliance(Game.player.iCivID)) {
/* 538 */       menuElements.add(new ButtonGame_Image(Game.lang.get("LeaveAlliance"), CFG.FONT_REGULAR, -1, paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.BUTTON_HEIGHT4, true, Images.x)
/*     */           {
/*     */             public void actionElement() {
/* 541 */               if (InGame_AllianceSpecial.this.leaveAllianceConfirm) {
/* 542 */                 ((Alliance)Game.alliancesSpecial.get(InGame_AllianceSpecial.allianceID)).removeCiv(Game.player.iCivID);
/* 543 */                 Game.getCiv(Game.player.iCivID).removeInAllianceSpecial(InGame_AllianceSpecial.allianceID);
/*     */                 
/* 545 */                 InGame_Info.iCivID = Game.player.iCivID;
/* 546 */                 InGame_Info.iCivID2 = Game.player.iCivID;
/*     */                 
/* 548 */                 Game.menuManager.rebuildInGame_Info(Game.lang.get(((Alliance)Game.alliancesSpecial.get(InGame_AllianceSpecial.allianceID)).Name_Alliance), Game.lang.get("LeaveAlliance"));
/* 549 */                 InGame_Info.imgID = Images.infoDiplomacy;
/*     */                 
/* 551 */                 InGame_AllianceSpecial.this.setVisible(false);
/*     */               } else {
/*     */                 
/* 554 */                 InGame_AllianceSpecial.this.leaveAllianceConfirm = true;
/* 555 */                 setText(Game.lang.get("Confirm") + ": " + Game.lang.get("LeaveAlliance"));
/*     */               } 
/*     */             }
/*     */ 
/*     */             
/*     */             public boolean getIsHovered() {
/* 561 */               return (super.getIsHovered() || InGame_AllianceSpecial.this.leaveAllianceConfirm);
/*     */             }
/*     */ 
/*     */             
/*     */             public void buildElementHover() {
/* 566 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 567 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */               
/* 569 */               nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("LeaveAlliance") + ": " + Game.lang.get(((Alliance)Game.alliancesSpecial.get(InGame_AllianceSpecial.allianceID)).Name_Alliance), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 570 */               nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.x, CFG.PADDING, 0));
/* 571 */               nElements.add(new MenuElement_HoverElement(nData));
/* 572 */               nData.clear();
/*     */               
/* 574 */               this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */             }
/*     */           });
/*     */       
/* 578 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 583 */     if (((Alliance)Game.alliancesSpecial.get(allianceID)).typeOfAlliance == 0) {
/* 584 */       menuElements.add(new Text_Title_v2_TextLR(Game.lang.get("NextElections"), CFG.BUTTON_WIDTH / 4, Images.boxTitleBORDERWIDTH, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 4, "")
/*     */           {
/*     */             public void buildElementHover() {
/* 587 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 588 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */               
/* 590 */               nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get(((Alliance)Game.alliancesSpecial.get(InGame_AllianceSpecial.allianceID)).Name_Alliance), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 591 */               nElements.add(new MenuElement_HoverElement(nData));
/* 592 */               nData.clear();
/*     */               
/* 594 */               nData.add(new MenuElement_HoverElement_Type_Line());
/* 595 */               nElements.add(new MenuElement_HoverElement(nData));
/* 596 */               nData.clear();
/*     */               
/* 598 */               nData.add(new MenuElement_HoverElement_Type_Text_Desc(Game.lang.get("CivilizationWithTheHighestRankWillWinNextElection"), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 599 */               nElements.add(new MenuElement_HoverElement(nData));
/* 600 */               nData.clear();
/*     */               
/* 602 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*     */             }
/*     */           });
/* 605 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */ 
/*     */       
/* 608 */       List<Integer> tCivs = new ArrayList<>();
/*     */       
/* 610 */       tCivs.add(Integer.valueOf(((Alliance)Game.alliancesSpecial.get(allianceID)).iLeaderCivID));
/*     */       int i;
/* 612 */       for (i = ((Alliance)Game.alliancesSpecial.get(allianceID)).firstTier.size() - 1; i >= 0; i--) {
/* 613 */         if (!tCivs.contains(((Alliance)Game.alliancesSpecial.get(allianceID)).firstTier.get(i)) && 
/* 614 */           Game.getCiv(((Integer)((Alliance)Game.alliancesSpecial.get(allianceID)).firstTier.get(i)).intValue()).getNumOfProvinces() > 0 && (Game.getCiv(((Integer)((Alliance)Game.alliancesSpecial.get(allianceID)).firstTier.get(i)).intValue())).iCivRankPosition >= 0) {
/* 615 */           tCivs.add(((Alliance)Game.alliancesSpecial.get(allianceID)).firstTier.get(i));
/*     */         }
/*     */       } 
/*     */       
/* 619 */       for (i = ((Alliance)Game.alliancesSpecial.get(allianceID)).secondTier.size() - 1; i >= 0; i--) {
/* 620 */         if (!tCivs.contains(((Alliance)Game.alliancesSpecial.get(allianceID)).secondTier.get(i)) && 
/* 621 */           Game.getCiv(((Integer)((Alliance)Game.alliancesSpecial.get(allianceID)).secondTier.get(i)).intValue()).getNumOfProvinces() > 0 && (Game.getCiv(((Integer)((Alliance)Game.alliancesSpecial.get(allianceID)).secondTier.get(i)).intValue())).iCivRankPosition >= 0) {
/* 622 */           tCivs.add(((Alliance)Game.alliancesSpecial.get(allianceID)).secondTier.get(i));
/*     */         }
/*     */       } 
/*     */ 
/*     */       
/* 627 */       int buttonH = CFG.isDesktop() ? CFG.BUTTON_HEIGHT3 : CFG.BUTTON_HEIGHT2;
/*     */       
/* 629 */       int r0W0 = (int)((menuWidth - paddingLeft * 2 - CFG.PADDING * 2) * 0.2F);
/* 630 */       int r0W = (int)((menuWidth - paddingLeft * 2 - CFG.PADDING * 2) * 0.6F);
/* 631 */       int r1W = (int)((menuWidth - paddingLeft * 2 - CFG.PADDING * 2) * 0.2F);
/*     */       
/* 633 */       for (int o = 0; o < GameValues.hre.HRE_VIEW_ELECTIONS_TOP_CIVS && o < tCivs.size(); o++) {
/* 634 */         int toAddID = 0;
/*     */         
/* 636 */         for (int k = tCivs.size() - 1; k > 0; k--) {
/* 637 */           if ((Game.getCiv(((Integer)tCivs.get(k)).intValue())).iCivRankPosition < (Game.getCiv(((Integer)tCivs.get(toAddID)).intValue())).iCivRankPosition) {
/* 638 */             toAddID = k;
/*     */           }
/*     */         } 
/*     */         
/* 642 */         menuElements.add(new ButtonStatsRectIMG_Rank("" + (Game.getCiv(((Integer)tCivs.get(toAddID)).intValue())).iCivRankPosition, CivilizationRanking.getCivilizationRanking_IMG_STAR_CIVID(((Integer)tCivs.get(toAddID)).intValue()), buttonX, buttonY, r0W0, buttonH, ImageManager.getImage(Images.rankGold).getWidth()) {
/*     */             
/*     */             });
/* 645 */         buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */         
/* 647 */         menuElements.add(new Text_StaticBG_ID_FlagCiv("" + Game.getCiv(((Integer)tCivs.get(toAddID)).intValue()).getCivName(), CFG.FONT_REGULAR_SMALL, CFG.PADDING * 2, buttonX, buttonY, r0W, buttonH, ((Integer)tCivs.get(toAddID)).intValue())
/*     */             {
/*     */               public void actionElement() {
/* 650 */                 if (Game.getCiv(getCurrent()).getCapitalProvinceID() >= 0 && Game.getProvince(Game.getCiv(getCurrent()).getCapitalProvinceID()).getCivID() == getCurrent()) {
/* 651 */                   if (Game.iActiveProvince >= 0 && Game.getProvince(Game.iActiveProvince).getCivID() == getCurrent()) {
/* 652 */                     Game.menuManager.setVisibleInGame_PopUp(false);
/* 653 */                     Game.menuManager.rebuildInGame_Civ();
/*     */                   } else {
/*     */                     
/* 656 */                     Game.mapCoords.centerToProvinceID(Game.getCiv(getCurrent()).getCapitalProvinceID());
/*     */                     
/* 658 */                     Game.setActiveProvinceID(Game.getCiv(getCurrent()).getCapitalProvinceID());
/* 659 */                     ProvinceBorderManager.action.setProvinceID(Game.iActiveProvince);
/*     */                   } 
/*     */                 }
/*     */               }
/*     */ 
/*     */               
/*     */               public void buildElementHover() {
/* 666 */                 this.menuElementHover = CivilizationRanking.getHover_CivilizationRanking(getCurrent(), false, false);
/*     */               }
/*     */             });
/* 669 */         buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */         
/* 671 */         menuElements.add(new Text_StaticBG_ID_Special("" + CFG.getPrecision2((Game.getCiv(((Integer)tCivs.get(toAddID)).intValue())).iCivRankScore, 1), CFG.FONT_REGULAR_SMALL, -1, buttonX, buttonY, r1W, buttonH, ((Integer)tCivs.get(toAddID)).intValue())
/*     */             {
/*     */               public void buildElementHover() {
/* 674 */                 this.menuElementHover = CivilizationRanking.getHover_CivilizationRanking(getCurrent(), false, false);
/*     */               }
/*     */             });
/* 677 */         buttonX = paddingLeft;
/* 678 */         buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */         
/* 680 */         tCivs.remove(toAddID);
/*     */       } 
/*     */       
/* 683 */       tCivs.clear();
/*     */       
/* 685 */       menuElements.add(new Text_Title_v2_TextLR(Game.lang.get("Reforms"), CFG.BUTTON_WIDTH / 4, Images.boxTitleBORDERWIDTH, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 4, ((Alliance)Game.alliancesSpecial.get(allianceID)).iReformsPassed + " / " + HREManager.numOfReforms));
/* 686 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */       
/* 688 */       for (int j = 0; j < HREManager.numOfReforms; j++) {
/* 689 */         if (j == ((Alliance)Game.alliancesSpecial.get(allianceID)).iReformsPassed) {
/* 690 */           menuElements.add(new Button_HRE_Reform(Game.lang.get("Reform" + j), Game.lang.get("Reform" + j + ".d"), paddingLeft + CFG.PADDING, buttonY, menuWidth - paddingLeft * 2 - CFG.PADDING * 2, j, j)
/*     */               {
/*     */                 public void actionElement() {
/* 693 */                   if (Game.menuManager.getVisibleInGame_PopUp() && MenuManager.IN_GAME_POP_UP_MENU_ID == 36 && InGame_AllianceSpecialReformHRE.allianceID == InGame_AllianceSpecial.allianceID && InGame_AllianceSpecialReformHRE.reformID == getCurrent()) {
/* 694 */                     Game.menuManager.setVisibleInGame_PopUp(false);
/*     */                   } else {
/*     */                     
/* 697 */                     Game.menuManager.rebuildInGame_AllianceSpecialReform(InGame_AllianceSpecial.allianceID, getCurrent());
/*     */                   } 
/*     */                 }
/*     */ 
/*     */                 
/*     */                 public void buildElementHover() {
/* 703 */                   this.menuElementHover = HREManager.getHoverReform(InGame_AllianceSpecial.allianceID, this.reformID);
/*     */                 }
/*     */               });
/*     */         }
/* 707 */         else if (j < ((Alliance)Game.alliancesSpecial.get(allianceID)).iReformsPassed) {
/* 708 */           menuElements.add(new Button_HRE_Reform_Green(Game.lang.get("Reform" + j), Game.lang.get("Reform" + j + ".d"), paddingLeft + CFG.PADDING, buttonY, menuWidth - paddingLeft * 2 - CFG.PADDING * 2, j, j)
/*     */               {
/*     */                 public void actionElement() {}
/*     */ 
/*     */ 
/*     */ 
/*     */                 
/*     */                 public void buildElementHover() {
/* 716 */                   this.menuElementHover = HREManager.getHoverReform(InGame_AllianceSpecial.allianceID, this.reformID);
/*     */                 }
/*     */               });
/*     */         } else {
/*     */           
/* 721 */           menuElements.add(new Button_HRE_Reform_Red(Game.lang.get("Reform" + j), Game.lang.get("Reform" + j + ".d"), paddingLeft + CFG.PADDING, buttonY, menuWidth - paddingLeft * 2 - CFG.PADDING * 2, j, j)
/*     */               {
/*     */                 public void actionElement() {
/* 724 */                   if (Game.menuManager.getVisibleInGame_PopUp() && MenuManager.IN_GAME_POP_UP_MENU_ID == 36 && InGame_AllianceSpecialReformHRE.allianceID == InGame_AllianceSpecial.allianceID && InGame_AllianceSpecialReformHRE.reformID == getCurrent()) {
/* 725 */                     Game.menuManager.setVisibleInGame_PopUp(false);
/*     */                   } else {
/*     */                     
/* 728 */                     Game.menuManager.rebuildInGame_AllianceSpecialReform(InGame_AllianceSpecial.allianceID, getCurrent());
/*     */                   } 
/*     */                 }
/*     */ 
/*     */                 
/*     */                 public void buildElementHover() {
/* 734 */                   this.menuElementHover = HREManager.getHoverReform(InGame_AllianceSpecial.allianceID, this.reformID);
/*     */                 }
/*     */               });
/*     */         } 
/*     */         
/* 739 */         buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */       } 
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 745 */     int menuHeight = Math.min(buttonY, CFG.GAME_HEIGHT - menuY - CFG.PADDING * 3);
/*     */     
/* 747 */     menuElements.add(new Empty(0, 0, menuWidth, Math.max(buttonY, menuHeight)));
/*     */     
/* 749 */     initMenu((MenuTitle)new MenuTitleIMG(Game.lang.get(((Alliance)Game.alliancesSpecial.get(allianceID)).Name_Alliance), true, false, Images.title500)
/*     */         {
/*     */           public long getTime() {
/* 752 */             return InGame_AllianceSpecial.lTime2;
/*     */           }
/*     */         }menuX, menuY, menuWidth, menuHeight, menuElements, true, true);
/*     */     
/* 756 */     this.drawScrollPositionAlways = false;
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 761 */     if (lTime + 60L >= CFG.currentTimeMillis) {
/* 762 */       iTranslateY = iTranslateY - CFG.BUTTON_HEIGHT + (int)(CFG.BUTTON_HEIGHT * (float)(CFG.currentTimeMillis - lTime) / 60.0F);
/*     */     }
/*     */     
/* 765 */     Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() - getTitle().getHeight() + iTranslateY, getWidth(), getHeight() + getTitle().getHeight() + CFG.PADDING);
/* 766 */     Renderer.drawMenusBox(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight() + CFG.PADDING, false, Images.insideTop500, Images.insideBot500);
/* 767 */     ImageManager.getImage(Images.rulerOver).draw2(oSB, getPosX() + getWidth() / 2 - ImageManager.getImage(Images.rulerOver).getWidth() / 2 + iTranslateX, getPosY() + iTranslateY, getWidth(), Math.min(getHeight(), ImageManager.getImage(Images.rulerOver).getHeight()));
/*     */     
/* 769 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setVisible(boolean visible) {
/* 774 */     super.setVisible(visible);
/* 775 */     lTime = CFG.currentTimeMillis;
/* 776 */     lTime2 = lTime;
/*     */   }
/*     */   
/*     */   public int getCivilizationsIMG() {
/* 780 */     if (((Alliance)Game.alliancesSpecial.get(allianceID)).typeOfAlliance == 0) {
/* 781 */       return Images.hre;
/*     */     }
/*     */     
/* 784 */     return Images.council;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusInGame\AllianceSpecial\InGame_AllianceSpecial.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */