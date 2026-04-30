/*      */ package aoc.kingdoms.lukasz.menusInGame.RecruitArmy;
/*      */ 
/*      */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*      */ import aoc.kingdoms.lukasz.jakowski.Game;
/*      */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*      */ import aoc.kingdoms.lukasz.jakowski.Game_Ages;
/*      */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*      */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*      */ import aoc.kingdoms.lukasz.jakowski.Renderer.SparksAnimation;
/*      */ import aoc.kingdoms.lukasz.jakowski.SoundsManager;
/*      */ import aoc.kingdoms.lukasz.map.allianceHRE.Alliance;
/*      */ import aoc.kingdoms.lukasz.map.allianceHRE.HREManager;
/*      */ import aoc.kingdoms.lukasz.map.navy.NavalArmyManager;
/*      */ import aoc.kingdoms.lukasz.map.army.ArmyRecruit;
/*      */ import aoc.kingdoms.lukasz.map.battles.BattleManager;
/*      */ import aoc.kingdoms.lukasz.map.civilization.Civilization;
/*      */ import aoc.kingdoms.lukasz.menu.Colors;
/*      */ import aoc.kingdoms.lukasz.menu.Menu;
/*      */ import aoc.kingdoms.lukasz.menu.MenuManager;
/*      */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitle;
/*      */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitleIMG_DoubleText;
/*      */ import aoc.kingdoms.lukasz.menu_element.Empty;
/*      */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*      */ import aoc.kingdoms.lukasz.menu_element.Status;
/*      */ import aoc.kingdoms.lukasz.menu_element.button.ButtonStatsRectIMG_Active_Click;
/*      */ import aoc.kingdoms.lukasz.menu_element.button.ButtonStatsRectIMG_Active_Click_Sparks;
/*      */ import aoc.kingdoms.lukasz.menu_element.button.ButtonStatsRectIMG_Bonuses_Style;
/*      */ import aoc.kingdoms.lukasz.menu_element.button.ButtonNavalUnit3_3;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_BattleRegiment;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_BattleRegimentEmpty;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Button_TextBonus;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Button_TextBonus_Perc;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Empty;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Image;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageFull;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle_BG;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Line;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG_Center;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG_Clear;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text_Desc;
/*      */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_Desc;
/*      */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG;
/*      */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_Title;
/*      */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_TitleBlue;
/*      */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_Title_BattleLine;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Battle.InGame_Battlefield;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Court.InGame_CourtOptions2;
/*      */ import aoc.kingdoms.lukasz.menusInGame.InGame_Generals;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Info.InGame_Info;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Technology.InGame_TechnologyTree;
/*      */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*      */ import aoc.kingdoms.lukasz.textures.Images;
/*      */ import com.badlogic.gdx.graphics.Color;
/*      */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*      */ import java.util.ArrayList;
/*      */ import java.util.List;
/*      */ 
/*      */ 
/*      */ 
/*      */ public class InGame_RecruitNavy
/*      */   extends Menu
/*      */ {
/*   70 */   public static SparksAnimation sparksAnimation = new SparksAnimation();
/*   71 */   public static Color sparksColor = new Color(1.0F, 1.0F, 1.0F, 0.25F);
/*      */   
/*   73 */   public static int HOVER_POSX = 0;
/*      */   
/*      */   protected static final int ANIMATION_TIME = 60;
/*   76 */   public static long lTime = 0L;
/*      */   
/*   78 */   public static String key = "";
/*      */   
/*      */   private static String getRecruitTargetKey() {
/*   81 */     return (key != null && key.length() > 0) ? key : null;
/*      */   }
/*      */   
/*      */   public InGame_RecruitNavy() { NavalArmyManager.ensureLoaded();
/*   85 */     List<MenuElement> menuElements = new ArrayList<>();
/*      */     
/*   83 */     int paddingLeft = CFG.PADDING + Images.boxTitleBORDERWIDTH;
/*   84 */     int titleHeight = ImageManager.getImage(Images.title2).getHeight();
/*      */     
/*   86 */     int menuWidth = ImageManager.getImage(Images.insideTop).getWidth();
/*      */     
/*   88 */     int menuX = InGame_CourtOptions2.getOtherMenuPosX_2();
/*   89 */     int menuY = ImageManager.getImage(Images.flagBG).getHeight() + Renderer.boxBGExtraY + CFG.PADDING + ImageManager.getImage(Images.title1Red).getHeight();
/*      */     
/*   91 */     int buttonYPadding = CFG.PADDING * 2;
/*   92 */     int buttonY = CFG.PADDING;
/*   93 */     int buttonX = paddingLeft;
/*      */     
/*   95 */     int textTitleH = Math.max(ImageManager.getImage(Images.battleArmy0).getHeight() * 2 + CFG.PADDING * 3, CFG.TEXT_HEIGHT + CFG.PADDING * 6);
/*      */     
/*   97 */     int buttonH = CFG.isDesktop() ? CFG.BUTTON_HEIGHT3 : CFG.BUTTON_HEIGHT2;
/*      */     
/*   99 */     int upgrades = NavalArmyManager.getRegimentsAvailableToUpgrade(Game.player.iCivID);
/*      */     
/*  101 */     if (upgrades > 0) {
/*  102 */       buttonX = paddingLeft;
/*  103 */       menuElements.add(new ButtonStatsRectIMG_Active_Click_Sparks(Game.lang.get("UpgradeRegiments"), Game_Calendar.IMG_MANPOWER_UP, buttonX, buttonY, menuWidth - paddingLeft * 2, buttonH, ImageManager.getImage(Game_Calendar.IMG_MANPOWER).getWidth(), 0, true)
/*      */           {
/*      */             public void actionElement() {
/*  106 */               if (Game.menuManager.getVisibleInGame_Armies()) {
/*  107 */                 Game.menuManager.setVisibleInGame_Armies(false);
/*      */               } else {
/*      */                 
/*  110 */                 Game.menuManager.rebuildInGame_Armies(false, false);
/*  111 */                 Game.menuManager.setVisibleInGame_Armies(true);
/*      */                 
/*  113 */                 Game.menuManager.setVisibleInGame_RecruitArmy(false);
/*      */               } 
/*      */             }
/*      */ 
/*      */             
/*      */             public void buildElementHover() {
/*  119 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  120 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */               
/*  122 */               nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("UpgradeRegiments"), Colors.HOVER_GOLD));
/*  123 */               nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Game_Calendar.IMG_MANPOWER_UP, CFG.PADDING, 0));
/*  124 */               nElements.add(new MenuElement_HoverElement(nData));
/*  125 */               nData.clear();
/*      */               
/*  127 */               int upgrades = NavalArmyManager.getRegimentsAvailableToUpgrade(Game.player.iCivID);
/*      */               
/*  129 */               nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("AvailableUpgrades") + ": ", CFG.FONT_REGULAR_SMALL));
/*  130 */               nData.add(new MenuElement_HoverElement_Type_Text(CFG.getNumberWithSpaces("" + upgrades), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/*  131 */               nData.add(new MenuElement_HoverElement_Type_Image(Images.upgrade, CFG.PADDING, 0));
/*  132 */               nElements.add(new MenuElement_HoverElement(nData));
/*  133 */               nData.clear();
/*      */               
/*  135 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*      */             }
/*      */           });
/*  138 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */     } 
/*      */     
/*  141 */     int leftW = (menuWidth - paddingLeft * 2 - CFG.PADDING) * 3 / 5;
/*  142 */     int rightW = (menuWidth - paddingLeft * 2 - CFG.PADDING) * 2 / 5;
/*      */     
/*  144 */     int maxIconWidth = ImageManager.getImage(Game_Calendar.IMG_MANPOWER).getWidth();
/*      */     
/*  146 */     menuElements.add(new ButtonStatsRectIMG_Active_Click_Sparks(Game.lang.get("CreateNewArmy"), Game_Calendar.IMG_MANPOWER, buttonX + CFG.PADDING + rightW, buttonY, leftW, buttonH, maxIconWidth, 0, true)
/*      */         {
/*      */           public void actionElement() {
/*  149 */             InGame_RecruitNavy.actionCreateNewArmy();
/*      */           }
/*      */ 
/*      */           
/*      */           public void buildElementHover() {
/*  154 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  155 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */             
/*  157 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("CreateNewArmy"), Colors.HOVER_GOLD));
/*  158 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Game_Calendar.IMG_MANPOWER, CFG.PADDING, 0));
/*  159 */             nElements.add(new MenuElement_HoverElement(nData));
/*  160 */             nData.clear();
/*      */             
/*  162 */             nData.add(new MenuElement_HoverElement_Type_Text_Desc(Game.lang.get("CreateArmyT"), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT2));
/*  163 */             nElements.add(new MenuElement_HoverElement(nData));
/*  164 */             nData.clear();
/*      */             
/*  166 */             if (CFG.isDesktop()) {
/*  167 */               nData.add(new MenuElement_HoverElement_Type_Line());
/*  168 */               nElements.add(new MenuElement_HoverElement(nData));
/*  169 */               nData.clear();
/*      */               
/*  171 */               nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Shortcut") + ": ", CFG.FONT_REGULAR_SMALL, Colors.HOVER_LEFT));
/*  172 */               nData.add(new MenuElement_HoverElement_Type_Text("V", CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/*  173 */               nData.add(new MenuElement_HoverElement_Type_Image(Game_Calendar.IMG_MANPOWER, CFG.PADDING, 0));
/*  174 */               nElements.add(new MenuElement_HoverElement(nData));
/*  175 */               nData.clear();
/*      */             } 
/*      */             
/*  178 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*      */           }
/*      */         });
/*      */     
/*  182 */     menuElements.add(new ButtonStatsRectIMG_Active_Click("" + CFG.getShortNumber(Game.getCiv(Game.player.iCivID).getArmySize()) + " / " + CFG.getShortNumber((Game.getCiv(Game.player.iCivID)).iRegimentsLimit * ((Game_Ages.Data_Ages)Game.gameAges.lAges.get(Game_Calendar.CURRENT_AGEID)).REGIMENT_SIZE), Game_Calendar.IMG_MANPOWER, buttonX, buttonY, rightW, buttonH, maxIconWidth, 0)
/*      */         {
/*      */           public void actionElement() {
/*  185 */             InGame_RecruitNavy.actionArmies();
/*      */           }
/*      */ 
/*      */           
/*      */           protected Color getColor(boolean isActive) {
/*  190 */             if (Game.getCiv(Game.player.iCivID).getArmyRegimentSize() + (Game.getCiv(Game.player.iCivID)).iArmyRecruitSize_Total > (Game.getCiv(Game.player.iCivID)).iRegimentsLimit) {
/*  191 */               return Colors.COLOR_TEXT_MODIFIER_NEGATIVE;
/*      */             }
/*      */             
/*  194 */             return super.getColor(isActive);
/*      */           }
/*      */ 
/*      */           
/*      */           public void buildElementHover() {
/*  199 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  200 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */             
/*  202 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("Armies"), Colors.HOVER_GOLD));
/*  203 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Game_Calendar.IMG_MANPOWER, CFG.PADDING, 0));
/*  204 */             nElements.add(new MenuElement_HoverElement(nData));
/*  205 */             nData.clear();
/*      */             
/*  207 */             nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("ArmySize") + ": ", CFG.FONT_REGULAR_SMALL));
/*  208 */             nData.add(new MenuElement_HoverElement_Type_Text(CFG.getNumberWithSpaces("" + Game.getCiv(Game.player.iCivID).getArmySize()), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/*  209 */             nData.add(new MenuElement_HoverElement_Type_Image(Game_Calendar.IMG_MANPOWER, CFG.PADDING, 0));
/*  210 */             nElements.add(new MenuElement_HoverElement(nData));
/*  211 */             nData.clear();
/*      */             
/*  213 */             nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("RegimentsLimit") + ": ", CFG.FONT_REGULAR_SMALL));
/*  214 */             nData.add(new MenuElement_HoverElement_Type_Text("" + (Game.getCiv(Game.player.iCivID)).iRegimentsLimit, CFG.FONT_BOLD_SMALL, (Game.getCiv(Game.player.iCivID).getArmyRegimentSize() + (Game.getCiv(Game.player.iCivID)).iArmyRecruitSize_Total > (Game.getCiv(Game.player.iCivID)).iRegimentsLimit) ? Colors.COLOR_TEXT_MODIFIER_NEGATIVE : Colors.HOVER_GOLD));
/*  215 */             nData.add(new MenuElement_HoverElement_Type_Image(Images.regimentsLimit, CFG.PADDING, 0));
/*  216 */             nElements.add(new MenuElement_HoverElement(nData));
/*  217 */             nData.clear();
/*      */             
/*  219 */             nData.add(new MenuElement_HoverElement_Type_Line());
/*  220 */             nElements.add(new MenuElement_HoverElement(nData, false));
/*  221 */             nData.clear();
/*      */             
/*  223 */             nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("BaseValue") + ": ", CFG.FONT_REGULAR_SMALL));
/*  224 */             nData.add(new MenuElement_HoverElement_Type_Text("" + ((Game_Ages.Data_Ages)Game.gameAges.lAges.get(Game_Calendar.CURRENT_AGEID)).REGIMENTS_LIMIT_BASE_VALUE, CFG.FONT_BOLD_SMALL, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/*  225 */             nData.add(new MenuElement_HoverElement_Type_Image(Images.regimentsLimit, CFG.PADDING, 0));
/*  226 */             nElements.add(new MenuElement_HoverElement(nData, false));
/*  227 */             nData.clear();
/*      */             
/*  229 */             if ((Game.getCiv(Game.player.iCivID)).civBonuses.RegimentsLimit > 0) {
/*  230 */               nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Bonuses") + ": ", CFG.FONT_REGULAR_SMALL));
/*  231 */               nData.add(new MenuElement_HoverElement_Type_Text("" + (Game.getCiv(Game.player.iCivID)).civBonuses.RegimentsLimit, CFG.FONT_BOLD_SMALL, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/*  232 */               nData.add(new MenuElement_HoverElement_Type_Image(Images.regimentsLimit, CFG.PADDING, 0));
/*  233 */               nElements.add(new MenuElement_HoverElement(nData, false));
/*  234 */               nData.clear();
/*      */             } 
/*      */             
/*  237 */             if ((Game.getCiv(Game.player.iCivID)).diplomacy.iVassalsSize > 0) {
/*  238 */               nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Vassals") + ": ", CFG.FONT_REGULAR_SMALL));
/*  239 */               nData.add(new MenuElement_HoverElement_Type_Text("" + (GameValues.army.REGIMENTS_LIMIT_PER_VASSAL * (Game.getCiv(Game.player.iCivID)).diplomacy.iVassalsSize), CFG.FONT_BOLD_SMALL, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/*  240 */               nData.add(new MenuElement_HoverElement_Type_Image(Images.vassal, CFG.PADDING, 0));
/*  241 */               nElements.add(new MenuElement_HoverElement(nData, false));
/*  242 */               nData.clear();
/*      */             } 
/*      */             
/*  245 */             nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("LocalManpower") + ": ", CFG.FONT_REGULAR_SMALL));
/*  246 */             nData.add(new MenuElement_HoverElement_Type_Text("" + Game.getCiv(Game.player.iCivID).getRegimentsLimit_Manpower(), CFG.FONT_BOLD_SMALL, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/*  247 */             nData.add(new MenuElement_HoverElement_Type_Image(Game_Calendar.IMG_MANPOWER, CFG.PADDING, 0));
/*  248 */             nElements.add(new MenuElement_HoverElement(nData, false));
/*  249 */             nData.clear();
/*      */             
/*  251 */             float value = Game.getCiv(Game.player.iCivID).getRegimentsLimit_FromAllianceSpecial();
/*  252 */             if (value > 0.0F) {
/*  253 */               nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Alliances") + ": ", CFG.FONT_REGULAR_SMALL));
/*  254 */               nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(value, 1), CFG.FONT_BOLD_SMALL, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/*  255 */               nData.add(new MenuElement_HoverElement_Type_Image(Images.alliance, CFG.PADDING, 0));
/*  256 */               nElements.add(new MenuElement_HoverElement(nData, false));
/*  257 */               nData.clear();
/*      */             } 
/*      */             
/*  260 */             if (Game.getCiv(Game.player.iCivID).getPuppetOfCivID() != Game.player.iCivID) {
/*  261 */               nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Vassal") + ": ", CFG.FONT_REGULAR_SMALL));
/*  262 */               nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(GameValues.army.REGIMENTS_LIMIT_VASSAL * 100.0F, 1) + "%", CFG.FONT_BOLD_SMALL, Colors.HOVER_NEGATIVE));
/*  263 */               nData.add(new MenuElement_HoverElement_Type_Image(Images.vassal, CFG.PADDING, 0));
/*  264 */               nElements.add(new MenuElement_HoverElement(nData, false));
/*  265 */               nData.clear();
/*      */             } 
/*      */             
/*  268 */             if (Game.getCiv(Game.player.iCivID).getArmyRegimentSize() + (Game.getCiv(Game.player.iCivID)).iArmyRecruitSize_Total >= (Game.getCiv(Game.player.iCivID)).iRegimentsLimit) {
/*  269 */               nData.add(new MenuElement_HoverElement_Type_Line());
/*  270 */               nElements.add(new MenuElement_HoverElement(nData));
/*  271 */               nData.clear();
/*      */               
/*  273 */               nData.add(new MenuElement_HoverElement_Type_Text_Desc(Game.lang.get("WhenTheMaximumRegimentLimitIsReachedArmyRecruitmentCostIncreasesBy") + ": " + CFG.getPrecision2(GameValues.army.REGIMENTS_LIMIT_RECRUIT_COST_OVER * 100.0F, 10) + "%", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/*  274 */               nElements.add(new MenuElement_HoverElement(nData));
/*  275 */               nData.clear();
/*      */               
/*  277 */               nData.add(new MenuElement_HoverElement_Type_Line());
/*  278 */               nElements.add(new MenuElement_HoverElement(nData));
/*  279 */               nData.clear();
/*      */             } 
/*      */             
/*  282 */             nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("BattleWidth") + ": ", CFG.FONT_REGULAR_SMALL));
/*  283 */             nData.add(new MenuElement_HoverElement_Type_Text("" + BattleManager.getBattleWidth(Game.player.iCivID), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/*  284 */             nData.add(new MenuElement_HoverElement_Type_Image(Images.battleWidth, CFG.PADDING, 0));
/*  285 */             nElements.add(new MenuElement_HoverElement(nData));
/*  286 */             nData.clear();
/*      */             
/*  288 */             nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Discipline") + ": ", CFG.FONT_REGULAR_SMALL));
/*  289 */             nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2((Game.getCiv(Game.player.iCivID)).civBonuses.Discipline * 100.0F, 10) + "%", CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/*  290 */             nData.add(new MenuElement_HoverElement_Type_Image(Images.discipline, CFG.PADDING, 0));
/*  291 */             nElements.add(new MenuElement_HoverElement(nData));
/*  292 */             nData.clear();
/*      */             
/*  294 */             nData.add(new MenuElement_HoverElement_Type_Line());
/*  295 */             nElements.add(new MenuElement_HoverElement(nData));
/*  296 */             nData.clear();
/*      */             
/*  298 */             nData.add(new MenuElement_HoverElement_Type_Text_Desc(Game.lang.get("ManpowerRecoveryFromADisbandedArmy") + ": " + CFG.getPrecision2(Game.getManpowerRecoveryFromADisbandedArmy(Game.player.iCivID) * 100.0F, 10) + "%", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/*  299 */             nElements.add(new MenuElement_HoverElement(nData));
/*  300 */             nData.clear();
/*      */             
/*  302 */             if (CFG.isDesktop()) {
/*  303 */               nData.add(new MenuElement_HoverElement_Type_Line());
/*  304 */               nElements.add(new MenuElement_HoverElement(nData));
/*  305 */               nData.clear();
/*      */               
/*  307 */               nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Shortcut") + ": ", CFG.FONT_REGULAR_SMALL, Colors.HOVER_LEFT));
/*  308 */               nData.add(new MenuElement_HoverElement_Type_Text("M", CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/*  309 */               nData.add(new MenuElement_HoverElement_Type_Image(Game_Calendar.IMG_MANPOWER, CFG.PADDING, 0));
/*  310 */               nElements.add(new MenuElement_HoverElement(nData));
/*  311 */               nData.clear();
/*      */             } 
/*      */             
/*  314 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*      */           }
/*      */         });
/*  317 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */ 
/*      */     
/*  320 */     menuElements.add(new ButtonStatsRectIMG_Active_Click(Game.lang.get("Mercenaries"), Images.mercenaries, buttonX + CFG.PADDING + rightW, buttonY, leftW, buttonH, maxIconWidth, 0, true)
/*      */         {
/*      */           public void actionElement() {
/*  323 */             InGame_RecruitNavy.actionMercenaries();
/*      */           }
/*      */ 
/*      */           
/*      */           public void buildElementHover() {
/*  328 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  329 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */             
/*  331 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("RecruitMercenaries"), Colors.HOVER_GOLD));
/*  332 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.mercenaries, CFG.PADDING, 0));
/*  333 */             nElements.add(new MenuElement_HoverElement(nData));
/*  334 */             nData.clear();
/*      */             
/*  336 */             if (CFG.isDesktop()) {
/*  337 */               nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Shortcut") + ": ", CFG.FONT_REGULAR_SMALL, Colors.HOVER_LEFT));
/*  338 */               nData.add(new MenuElement_HoverElement_Type_Text("C", CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/*  339 */               nData.add(new MenuElement_HoverElement_Type_Image(Images.mercenaries, CFG.PADDING, 0));
/*  340 */               nElements.add(new MenuElement_HoverElement(nData));
/*  341 */               nData.clear();
/*      */             } 
/*      */             
/*  344 */             this.menuElementHover = new MenuElement_Hover(nElements, !CFG.isDesktop());
/*      */           }
/*      */         });
/*      */     
/*  348 */     menuElements.add(new ButtonStatsRectIMG_Active_Click("" + Game.getCiv(Game.player.iCivID).getTotalGenerals(), Images.general, buttonX, buttonY, rightW, buttonH, maxIconWidth, 0)
/*      */         {
/*      */           public int getSFX() {
/*  351 */             return SoundsManager.GENERALS_CLICK;
/*      */           }
/*      */ 
/*      */           
/*      */           public void actionElement() {
/*  356 */             InGame_Generals.backButton = true;
/*  357 */             InGame_RecruitNavy.actionGenerals();
/*  358 */             InGame_Generals.backButton = true;
/*      */           }
/*      */ 
/*      */           
/*      */           public void buildElementHover() {
/*  363 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  364 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */             
/*  366 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("Generals"), Colors.HOVER_GOLD));
/*  367 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.general, CFG.PADDING, 0));
/*  368 */             nElements.add(new MenuElement_HoverElement(nData));
/*  369 */             nData.clear();
/*      */             
/*  371 */             nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Generals") + ": ", CFG.FONT_REGULAR_SMALL));
/*  372 */             nData.add(new MenuElement_HoverElement_Type_Text("" + Game.getCiv(Game.player.iCivID).getTotalGenerals(), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/*  373 */             nData.add(new MenuElement_HoverElement_Type_Image(Images.general, CFG.PADDING, 0));
/*  374 */             nElements.add(new MenuElement_HoverElement(nData));
/*  375 */             nData.clear();
/*      */             
/*  377 */             nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("UnassignedGenerals") + ": ", CFG.FONT_REGULAR_SMALL));
/*  378 */             nData.add(new MenuElement_HoverElement_Type_Text("" + Game.getCiv(Game.player.iCivID).getGeneralsNotAssignedSize(), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/*  379 */             nData.add(new MenuElement_HoverElement_Type_Image(Images.general, CFG.PADDING, 0));
/*  380 */             nElements.add(new MenuElement_HoverElement(nData));
/*  381 */             nData.clear();
/*      */             
/*  383 */             nData.add(new MenuElement_HoverElement_Type_Line());
/*  384 */             nElements.add(new MenuElement_HoverElement(nData));
/*  385 */             nData.clear();
/*      */             
/*  387 */             nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("MilitaryAcademyForGenerals"), CFG.FONT_BOLD_SMALL));
/*  388 */             nData.add(new MenuElement_HoverElement_Type_Image(Images.general, CFG.PADDING, 0));
/*  389 */             nElements.add(new MenuElement_HoverElement(nData));
/*  390 */             nData.clear();
/*      */             
/*  392 */             nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Level") + ": ", CFG.FONT_REGULAR_SMALL));
/*  393 */             nData.add(new MenuElement_HoverElement_Type_Text(Game.getCiv(Game.player.iCivID).getMilitaryAcademyForGeneralsLevel() + " / " + Game.getMilitaryAcademyForGenerals_MaxLvl(Game.player.iCivID), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/*  394 */             nElements.add(new MenuElement_HoverElement(nData));
/*  395 */             nData.clear();
/*      */             
/*  397 */             if (CFG.isDesktop()) {
/*  398 */               nData.add(new MenuElement_HoverElement_Type_Line());
/*  399 */               nElements.add(new MenuElement_HoverElement(nData));
/*  400 */               nData.clear();
/*      */               
/*  402 */               nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Shortcut") + ": ", CFG.FONT_REGULAR_SMALL, Colors.HOVER_LEFT));
/*  403 */               nData.add(new MenuElement_HoverElement_Type_Text("G", CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/*  404 */               nData.add(new MenuElement_HoverElement_Type_Image(Images.general, CFG.PADDING, 0));
/*  405 */               nElements.add(new MenuElement_HoverElement(nData));
/*  406 */               nData.clear();
/*      */             } 
/*      */             
/*  409 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*      */           }
/*      */         });
/*  412 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */ 
/*      */     
/*  415 */     List<MenuElement> tElements = getRecruitMenuElements(buttonY, menuWidth, paddingLeft, CFG.PADDING, textTitleH);
/*      */     
/*  417 */     for (int i = 0, iSize = tElements.size(); i < iSize; i++) {
/*  418 */       menuElements.add(tElements.get(i));
/*      */       
/*  420 */       buttonY = Math.max(buttonY, ((MenuElement)tElements.get(i)).getPosY() + ((MenuElement)tElements.get(i)).getHeight() + CFG.PADDING);
/*      */     } 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  427 */     menuElements.add(new Text_TitleBlue(Game.lang.get("Army"), CFG.BUTTON_WIDTH / 4, Images.boxTitleBORDERWIDTH, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2, textTitleH)
/*      */         {
/*      */           public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*      */ 
/*      */           
/*      */           public void buildElementHover() {
/*  433 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  434 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */             
/*  436 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("More"), CFG.FONT_BOLD));
/*  437 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle(Game_Calendar.IMG_MANPOWER, CFG.PADDING, 0));
/*  438 */             nElements.add(new MenuElement_HoverElement(nData));
/*  439 */             nData.clear();
/*      */             
/*  441 */             this.menuElementHover = new MenuElement_Hover(nElements)
/*      */               {
/*      */                 public int getMinPosX() {
/*  444 */                   return InGame_RecruitNavy.HOVER_POSX;
/*      */                 }
/*      */               };
/*      */           }
/*      */         });
/*  449 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */ 
/*      */     
/*  452 */     menuElements.add(new ButtonStatsRectIMG_Bonuses_Style(Game.lang
/*  453 */           .get("MilitaryAcademy") + ": ", "" + 
/*  454 */           Game.getCiv(Game.player.iCivID).getMilitaryAcademyLevel() + " / " + Game.getMilitaryAcademy_MaxLvl(Game.player.iCivID), Game_Calendar.IMG_MANPOWER, paddingLeft, buttonY, menuWidth - paddingLeft * 2, buttonH, 
/*      */           
/*  456 */           ImageManager.getImage(Images.battleWidth).getWidth())
/*      */         {
/*      */           public Color getColorBonus() {
/*  459 */             return Colors.HOVER_GOLD;
/*      */           }
/*      */ 
/*      */           
/*      */           public void actionElement() {
/*  464 */             if (Game.getCiv(Game.player.iCivID).getMilitaryAcademyLevel() >= Game.getMilitaryAcademy_MaxLvl(Game.player.iCivID)) {
/*  465 */               Game.menuManager.addToastInsufficient(Game.lang.get("MaximumLevel") + ": ", "" + Game.getCiv(Game.player.iCivID).getMilitaryAcademyLevel() + " / " + Game.getMilitaryAcademy_MaxLvl(Game.player.iCivID), Game_Calendar.IMG_MANPOWER);
/*      */             
/*      */             }
/*  468 */             else if (Game.menuManager.getVisibleInGame_PopUp() && MenuManager.IN_GAME_POP_UP_MENU_ID == 2) {
/*  469 */               Game.menuManager.setVisibleInGame_PopUp(false);
/*      */             } else {
/*  471 */               Game.menuManager.rebuildInGame_UpgradeMilitaryAcademy();
/*      */             } 
/*      */           }
/*      */ 
/*      */ 
/*      */           
/*      */           public void buildElementHover() {
/*  478 */             this.menuElementHover = InGame_RecruitNavy.getHoverMilitaryAcademy();
/*      */           }
/*      */         });
/*  481 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */     
/*  483 */     menuElements.add(new ButtonStatsRectIMG_Bonuses_Style(Game.lang
/*  484 */           .get("BattleWidth") + ": ", "" + 
/*  485 */           BattleManager.getBattleWidth(Game.player.iCivID) + " / " + GameValues.battle.BATTLE_MAX_BATTLE_WIDTH, Images.battleWidth, paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.BUTTON_HEIGHT3, 
/*      */           
/*  487 */           ImageManager.getImage(Images.battleWidth).getWidth())
/*      */         {
/*      */           public Color getColorBonus() {
/*  490 */             return Colors.HOVER_GOLD;
/*      */           }
/*      */ 
/*      */           
/*      */           public void buildElementHover() {
/*  495 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  496 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */             
/*  498 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("BattleWidth") + ": "));
/*  499 */             nData.add(new MenuElement_HoverElement_Type_TextTitle("" + BattleManager.getBattleWidth(Game.player.iCivID) + " / " + GameValues.battle.BATTLE_MAX_BATTLE_WIDTH, Colors.HOVER_GOLD));
/*  500 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle(Images.battleWidth, CFG.PADDING, 0));
/*  501 */             nElements.add(new MenuElement_HoverElement(nData));
/*  502 */             nData.clear();
/*      */             
/*  504 */             nData.add(new MenuElement_HoverElement_Type_Line());
/*  505 */             nElements.add(new MenuElement_HoverElement(nData));
/*  506 */             nData.clear();
/*      */             
/*  508 */             nData.add(new MenuElement_HoverElement_Type_Text_Desc(Game.lang.get("BattleWidthRefersToTheNumberOfUnitsThatCanBeDeployedInAFormationOnTheBattlefield"), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/*  509 */             nElements.add(new MenuElement_HoverElement(nData));
/*  510 */             nData.clear();
/*      */             
/*  512 */             nData.add(new MenuElement_HoverElement_Type_Empty());
/*  513 */             nElements.add(new MenuElement_HoverElement(nData));
/*  514 */             nData.clear();
/*      */             
/*  516 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("ArmyDeployment"), Colors.HOVER_GOLD));
/*  517 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.battleWidth, CFG.PADDING, 0));
/*  518 */             nElements.add(new MenuElement_HoverElement(nData));
/*  519 */             nData.clear();
/*      */             
/*  521 */             this.menuElementHover = new MenuElement_Hover(nElements, true);
/*      */           }
/*      */ 
/*      */           
/*      */           public void actionElement() {
/*  526 */             if ((Game.getCiv(Game.player.iCivID)).iArmyPositionSize > 0) {
/*      */               try {
/*  528 */                 if (Game.menuManager.getVisibleInGame_PopUp() && MenuManager.IN_GAME_POP_UP_MENU_ID == 51) {
/*  529 */                   Game.menuManager.setVisibleInGame_PopUp(false);
/*      */                 } else {
/*      */                   
/*  532 */                   InGame_Battlefield.armyDivision = Game.getProvince(Game.getCiv(Game.player.iCivID).getArmyPosition(0)).getArmy(Game.getCiv(Game.player.iCivID).getArmyPositionKey(0));
/*  533 */                   if (InGame_Battlefield.armyDivision != null) {
/*  534 */                     Game.menuManager.rebuildInGame_Battlefield();
/*      */                   } else {
/*  536 */                     Game.menuManager.setVisibleInGame_PopUp(false);
/*      */                   } 
/*      */                 } 
/*  539 */               } catch (Exception ex) {
/*  540 */                 CFG.exceptionStack(ex);
/*      */               } 
/*      */             }
/*      */           }
/*      */         });
/*  545 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*  546 */     menuElements.add(new ButtonStatsRectIMG_Bonuses_Style(Game.lang
/*  547 */           .get("Discipline") + ": ", "" + 
/*  548 */           CFG.getPrecision2((Game.getCiv(Game.player.iCivID)).civBonuses.Discipline * 100.0F, 10) + "%", Images.discipline, paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.BUTTON_HEIGHT3, 
/*      */           
/*  550 */           ImageManager.getImage(Images.battleWidth).getWidth())
/*      */         {
/*      */           public Color getColorBonus() {
/*  553 */             return Colors.HOVER_GOLD;
/*      */           }
/*      */ 
/*      */           
/*      */           public void buildElementHover() {
/*  558 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  559 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */             
/*  561 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("Civilizations") + ": " + Game.lang.get("Discipline"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/*  562 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.discipline, CFG.PADDING, 0));
/*  563 */             nElements.add(new MenuElement_HoverElement(nData));
/*  564 */             nData.clear();
/*      */             
/*  566 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Discipline") + ": "));
/*  567 */             nData.add(new MenuElement_HoverElement_Type_TextTitle("" + CFG.getPrecision2((Game.getCiv(Game.player.iCivID)).civBonuses.Discipline * 100.0F, 10) + "%", Colors.HOVER_GOLD));
/*  568 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle(Images.discipline, CFG.PADDING, 0));
/*  569 */             nElements.add(new MenuElement_HoverElement(nData));
/*  570 */             nData.clear();
/*      */             
/*  572 */             nData.add(new MenuElement_HoverElement_Type_Line());
/*  573 */             nElements.add(new MenuElement_HoverElement(nData));
/*  574 */             nData.clear();
/*      */             
/*  576 */             nData.add(new MenuElement_HoverElement_Type_Text_Desc(Game.lang.get("DisciplineSignifiesOrganizationAndCoordinationOfTheArmyInBattleIncreasingUnitsAttack"), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/*  577 */             nElements.add(new MenuElement_HoverElement(nData));
/*  578 */             nData.clear();
/*      */             
/*  580 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*      */           }
/*      */ 
/*      */           
/*      */           public void actionElement() {
/*  585 */             Game.menuManager.rebuildInGame_Civ_Regiments();
/*      */             
/*  587 */             if (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_CIV_POPULATION_HOVER) {
/*  588 */               Game.mapModes.setActiveViewID(Game.mapModes.MODE_DIPLOMACY);
/*      */             }
/*      */           }
/*      */         });
/*  592 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */     
/*  594 */     menuElements.add(new ButtonStatsRectIMG_Bonuses_Style(Game.lang
/*  595 */           .get("RegimentsLimit") + ": ", 
/*  596 */           CFG.getNumberWithSpaces("" + (Game.getCiv(Game.player.iCivID)).iRegimentsLimit), Images.regimentsLimit, paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.BUTTON_HEIGHT3, 
/*      */           
/*  598 */           ImageManager.getImage(Images.battleWidth).getWidth())
/*      */         {
/*      */           public Color getColorBonus() {
/*  601 */             return Colors.HOVER_GOLD;
/*      */           }
/*      */ 
/*      */           
/*      */           public void buildElementHover() {
/*  606 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  607 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */             
/*  609 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("Civilizations") + ": " + Game.lang.get("RegimentsLimit"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/*  610 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.regimentsLimit, CFG.PADDING, 0));
/*  611 */             nElements.add(new MenuElement_HoverElement(nData));
/*  612 */             nData.clear();
/*      */             
/*  614 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("RegimentsLimit") + ": ", "" + (Game.getCiv(Game.player.iCivID)).iRegimentsLimit, Images.regimentsLimit, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/*  615 */             nElements.add(new MenuElement_HoverElement(nData));
/*  616 */             nData.clear();
/*      */             
/*  618 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("MaximumManpower") + ": ", "" + CFG.getNumberWithSpaces("" + (int)(Game.getCiv(Game.player.iCivID)).fManpowerMax), Game_Calendar.IMG_MANPOWER_UP, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/*  619 */             nElements.add(new MenuElement_HoverElement(nData));
/*  620 */             nData.clear();
/*      */             
/*  622 */             nData.add(new MenuElement_HoverElement_Type_Line());
/*  623 */             nElements.add(new MenuElement_HoverElement(nData));
/*  624 */             nData.clear();
/*      */             
/*  626 */             nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("BaseValue") + ": ", CFG.FONT_REGULAR_SMALL));
/*  627 */             nData.add(new MenuElement_HoverElement_Type_Text("" + ((Game_Ages.Data_Ages)Game.gameAges.lAges.get(Game_Calendar.CURRENT_AGEID)).REGIMENTS_LIMIT_BASE_VALUE, CFG.FONT_BOLD_SMALL, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/*  628 */             nData.add(new MenuElement_HoverElement_Type_Image(Images.regimentsLimit, CFG.PADDING, 0));
/*  629 */             nElements.add(new MenuElement_HoverElement(nData));
/*  630 */             nData.clear();
/*      */             
/*  632 */             if ((Game.getCiv(Game.player.iCivID)).civBonuses.RegimentsLimit > 0) {
/*  633 */               nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Bonuses") + ": ", CFG.FONT_REGULAR_SMALL));
/*  634 */               nData.add(new MenuElement_HoverElement_Type_Text("" + (Game.getCiv(Game.player.iCivID)).civBonuses.RegimentsLimit, CFG.FONT_BOLD_SMALL, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/*  635 */               nData.add(new MenuElement_HoverElement_Type_Image(Images.regimentsLimit, CFG.PADDING, 0));
/*  636 */               nElements.add(new MenuElement_HoverElement(nData));
/*  637 */               nData.clear();
/*      */             } 
/*      */             
/*  640 */             if ((Game.getCiv(Game.player.iCivID)).diplomacy.iVassalsSize > 0) {
/*  641 */               nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Vassals") + ": ", CFG.FONT_REGULAR_SMALL));
/*  642 */               nData.add(new MenuElement_HoverElement_Type_Text("" + (GameValues.army.REGIMENTS_LIMIT_PER_VASSAL * (Game.getCiv(Game.player.iCivID)).diplomacy.iVassalsSize), CFG.FONT_BOLD_SMALL, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/*  643 */               nData.add(new MenuElement_HoverElement_Type_Image(Images.vassal, CFG.PADDING, 0));
/*  644 */               nElements.add(new MenuElement_HoverElement(nData));
/*  645 */               nData.clear();
/*      */             } 
/*      */             
/*  648 */             nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("LocalManpower") + ": ", CFG.FONT_REGULAR_SMALL));
/*  649 */             nData.add(new MenuElement_HoverElement_Type_Text("" + Game.getCiv(Game.player.iCivID).getRegimentsLimit_Manpower(), CFG.FONT_BOLD_SMALL, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/*  650 */             nData.add(new MenuElement_HoverElement_Type_Image(Game_Calendar.IMG_MANPOWER, CFG.PADDING, 0));
/*  651 */             nElements.add(new MenuElement_HoverElement(nData));
/*  652 */             nData.clear();
/*      */             
/*  654 */             float value = Game.getCiv(Game.player.iCivID).getRegimentsLimit_FromAllianceSpecial();
/*  655 */             if (value > 0.0F) {
/*  656 */               nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Alliances") + ": ", CFG.FONT_REGULAR_SMALL));
/*  657 */               nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(value, 1), CFG.FONT_BOLD_SMALL, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/*  658 */               nData.add(new MenuElement_HoverElement_Type_Image(Images.alliance, CFG.PADDING, 0));
/*  659 */               nElements.add(new MenuElement_HoverElement(nData));
/*  660 */               nData.clear();
/*      */             } 
/*      */             
/*  663 */             if (Game.getCiv(Game.player.iCivID).getPuppetOfCivID() != Game.player.iCivID) {
/*  664 */               nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Vassal") + ": ", CFG.FONT_REGULAR_SMALL));
/*  665 */               nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(GameValues.army.REGIMENTS_LIMIT_VASSAL * 100.0F, 1) + "%", CFG.FONT_BOLD_SMALL, Colors.HOVER_NEGATIVE));
/*  666 */               nData.add(new MenuElement_HoverElement_Type_Image(Images.vassal, CFG.PADDING, 0));
/*  667 */               nElements.add(new MenuElement_HoverElement(nData));
/*  668 */               nData.clear();
/*      */             } 
/*      */             
/*  671 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*      */           }
/*      */ 
/*      */           
/*      */           public void actionElement() {
/*  676 */             Game.menuManager.rebuildInGame_Civ_Regiments();
/*      */             
/*  678 */             if (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_CIV_POPULATION_HOVER) {
/*  679 */               Game.mapModes.setActiveViewID(Game.mapModes.MODE_DIPLOMACY);
/*      */             }
/*      */           }
/*      */         });
/*  683 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */     
/*  685 */     menuElements.add(new ButtonStatsRectIMG_Bonuses_Style(Game.lang
/*  686 */           .get("Manpower") + ": ", 
/*  687 */           CFG.getNumberWithSpaces("" + (int)(Game.getCiv(Game.player.iCivID)).fManpower) + " [" + (int)(Math.min(1.0D, (Game.getCiv(Game.player.iCivID)).fManpower / (Game.getCiv(Game.player.iCivID)).fManpowerMax) * 100.0D) + "%]", Game_Calendar.IMG_MANPOWER, paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.BUTTON_HEIGHT3, 
/*      */           
/*  689 */           ImageManager.getImage(Images.battleWidth).getWidth())
/*      */         {
/*      */           public Color getColorBonus() {
/*  692 */             return Colors.HOVER_GOLD;
/*      */           }
/*      */ 
/*      */           
/*      */           public void buildElementHover() {
/*  697 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  698 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */             
/*  700 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("Civilizations") + ": " + Game.lang.get("MaximumManpower"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/*  701 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Game_Calendar.IMG_MANPOWER, CFG.PADDING, 0));
/*  702 */             nElements.add(new MenuElement_HoverElement(nData));
/*  703 */             nData.clear();
/*      */             
/*  705 */             float manpowerPerc = (float)Math.min(1.0D, (Game.getCiv(Game.player.iCivID)).fManpower / (Game.getCiv(Game.player.iCivID)).fManpowerMax);
/*  706 */             int manpowerDays = (int)((1.0F - manpowerPerc) * GameValues.manpower.MANPOWER_FULL_RECOVERY_MONTHS * 30.0F);
/*      */             
/*  708 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus_Perc(Game.lang.get("Manpower") + ": ", "" + CFG.getNumberWithSpaces("" + (int)(Game.getCiv(Game.player.iCivID)).fManpower) + " [" + (int)(manpowerPerc * 100.0F) + "%]", Game_Calendar.IMG_MANPOWER, CFG.FONT_REGULAR, CFG.FONT_BOLD, Colors.HOVER_LEFT, Colors.HOVER_GOLD, manpowerPerc));
/*  709 */             nElements.add(new MenuElement_HoverElement(nData));
/*  710 */             nData.clear();
/*      */             
/*  712 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("MaximumManpower") + ": ", "" + CFG.getNumberWithSpaces("" + (int)(Game.getCiv(Game.player.iCivID)).fManpowerMax), Game_Calendar.IMG_MANPOWER, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/*  713 */             nElements.add(new MenuElement_HoverElement(nData));
/*  714 */             nData.clear();
/*      */             
/*  716 */             nData.add(new MenuElement_HoverElement_Type_Line());
/*  717 */             nElements.add(new MenuElement_HoverElement(nData));
/*  718 */             nData.clear();
/*      */             
/*  720 */             if (manpowerPerc < 0.98F && Game_Calendar.getNumOfDays_ByTurnsPlayed(manpowerDays).length() > 0) {
/*  721 */               nData.add(new MenuElement_HoverElement_Type_Button_TextBonus((int)(manpowerPerc * 100.0F) + "% -> 100%: ", Game_Calendar.getNumOfDays_ByTurnsPlayed(manpowerDays), Game_Calendar.IMG_MANPOWER_TIME, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/*  722 */               nElements.add(new MenuElement_HoverElement(nData));
/*  723 */               nData.clear();
/*      */             } 
/*      */             
/*  726 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus("0% -> 100%: ", "" + Game.lang.get("MonthsX", (int)(GameValues.manpower.MANPOWER_FULL_RECOVERY_MONTHS * (1.0F + (Game.getCiv(Game.player.iCivID)).civBonuses.ManpowerRecoverySpeed))), Game_Calendar.IMG_MANPOWER_TIME, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/*  727 */             nElements.add(new MenuElement_HoverElement(nData));
/*  728 */             nData.clear();
/*      */             
/*  730 */             nData.add(new MenuElement_HoverElement_Type_Line());
/*  731 */             nElements.add(new MenuElement_HoverElement(nData));
/*  732 */             nData.clear();
/*      */             
/*  734 */             Civilization playerCiv = Game.getCiv(Game.player.iCivID);
/*      */             
/*  736 */             nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("BaseValue") + ": ", CFG.FONT_REGULAR_SMALL));
/*  737 */             nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getNumberWithSpaces("" + GameValues.manpower.MANPOWER_MAX_BASE), CFG.FONT_BOLD_SMALL, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/*  738 */             nElements.add(new MenuElement_HoverElement(nData, false));
/*  739 */             nData.clear();
/*      */             
/*  741 */             nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Provinces") + ": ", CFG.FONT_REGULAR_SMALL));
/*  742 */             nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getNumberWithSpaces("" + (int)Math.floor(Math.max(0.0F, playerCiv.getManpowerMax_Provinces_INFO()))), CFG.FONT_BOLD_SMALL, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/*  743 */             nElements.add(new MenuElement_HoverElement(nData, false));
/*  744 */             nData.clear();
/*      */             
/*  746 */             if (GameValues.civRank.CIV_RANK_MANPOWER_MAX[playerCiv.iCivRankID] != 0) {
/*  747 */               nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("CivilizationRank") + ": ", CFG.FONT_REGULAR_SMALL));
/*  748 */               nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getNumberWithSpaces("" + CFG.getPrecision2(GameValues.civRank.CIV_RANK_MANPOWER_MAX[playerCiv.iCivRankID], 1)), CFG.FONT_BOLD_SMALL, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/*  749 */               nElements.add(new MenuElement_HoverElement(nData, false));
/*  750 */               nData.clear();
/*      */             } 
/*      */             
/*  753 */             nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("CivilizationBonuses") + ": ", CFG.FONT_REGULAR_SMALL));
/*  754 */             nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getNumberWithSpaces("" + CFG.getPrecision2(playerCiv.civBonuses.MaxManpower, 1)), CFG.FONT_BOLD_SMALL, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/*  755 */             nElements.add(new MenuElement_HoverElement(nData, false));
/*  756 */             nData.clear();
/*      */             
/*  758 */             float tNum = playerCiv.getManpowerMax_Vassals_INFO();
/*      */             
/*  760 */             if (tNum > 0.0F) {
/*  761 */               nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get(Game_Ages.getVassals()) + ": ", CFG.FONT_REGULAR_SMALL));
/*  762 */               nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getNumberWithSpaces("" + (int)Math.floor(tNum)), CFG.FONT_BOLD_SMALL, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/*  763 */               nElements.add(new MenuElement_HoverElement(nData, false));
/*  764 */               nData.clear();
/*      */             } 
/*      */             
/*  767 */             if (playerCiv.fManpowerMax_ToLord != 0.0D) {
/*  768 */               nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get(Game_Ages.getLord()) + ": ", CFG.FONT_REGULAR_SMALL));
/*  769 */               nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(playerCiv.fManpowerMax_ToLord * -1.0D, 1), CFG.FONT_BOLD_SMALL, Colors.HOVER_NEGATIVE));
/*  770 */               nElements.add(new MenuElement_HoverElement(nData, false));
/*  771 */               nData.clear();
/*      */             } 
/*      */             
/*  774 */             for (int i = 0; i < playerCiv.inAllianceSize; i++) {
/*  775 */               if (((Alliance)Game.alliancesSpecial.get(((Integer)playerCiv.inAlliance.get(i)).intValue())).iLeaderCivID == Game.player.iCivID && 
/*  776 */                 ((Alliance)Game.alliancesSpecial.get(((Integer)playerCiv.inAlliance.get(i)).intValue())).typeOfAlliance == 0) {
/*  777 */                 nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get(((Alliance)Game.alliancesSpecial.get(((Integer)playerCiv.inAlliance.get(i)).intValue())).Name_Alliance) + ": ", CFG.FONT_REGULAR_SMALL));
/*  778 */                 nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getNumberWithSpaces("" + CFG.getPrecision2(HREManager.getManpower_Emperor(((Integer)playerCiv.inAlliance.get(i)).intValue()), 1)), CFG.FONT_BOLD_SMALL, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/*  779 */                 nElements.add(new MenuElement_HoverElement(nData, false));
/*  780 */                 nData.clear();
/*      */               } 
/*      */             } 
/*      */ 
/*      */             
/*  785 */             if (playerCiv.civBonuses.MaxManpower_Percentage != 0.0F) {
/*  786 */               nData.add(new MenuElement_HoverElement_Type_Line());
/*  787 */               nElements.add(new MenuElement_HoverElement(nData, false));
/*  788 */               nData.clear();
/*      */               
/*  790 */               nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("MaximumManpower") + ": ", CFG.FONT_REGULAR_SMALL));
/*  791 */               nData.add(new MenuElement_HoverElement_Type_Text(((playerCiv.civBonuses.MaxManpower_Percentage > 0.0F) ? "+" : "") + CFG.getPrecision2(playerCiv.civBonuses.MaxManpower_Percentage * 100.0F, 100) + "%", CFG.FONT_BOLD_SMALL, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/*  792 */               nElements.add(new MenuElement_HoverElement(nData, false));
/*  793 */               nData.clear();
/*      */             } 
/*      */             
/*  796 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*      */           }
/*      */ 
/*      */           
/*      */           public void actionElement() {
/*  801 */             Game.menuManager.rebuildInGame_Civ_Regiments();
/*      */             
/*  803 */             if (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_CIV_POPULATION_HOVER) {
/*  804 */               Game.mapModes.setActiveViewID(Game.mapModes.MODE_DIPLOMACY);
/*      */             }
/*      */           }
/*      */         });
/*  808 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */     
/*  810 */     menuElements.add(new ButtonStatsRectIMG_Bonuses_Style(Game.lang
/*  811 */           .get("MaximumManpower") + ": ", 
/*  812 */           CFG.getNumberWithSpaces("" + (int)(Game.getCiv(Game.player.iCivID)).fManpowerMax), Game_Calendar.IMG_MANPOWER, paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.BUTTON_HEIGHT3, 
/*      */           
/*  814 */           ImageManager.getImage(Images.battleWidth).getWidth())
/*      */         {
/*      */           public Color getColorBonus() {
/*  817 */             return Colors.HOVER_GOLD;
/*      */           }
/*      */ 
/*      */           
/*      */           public void buildElementHover() {
/*  822 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  823 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */             
/*  825 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("Civilizations") + ": " + Game.lang.get("MaximumManpower"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/*  826 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Game_Calendar.IMG_MANPOWER, CFG.PADDING, 0));
/*  827 */             nElements.add(new MenuElement_HoverElement(nData));
/*  828 */             nData.clear();
/*      */             
/*  830 */             float manpowerPerc = (float)Math.min(1.0D, (Game.getCiv(Game.player.iCivID)).fManpower / (Game.getCiv(Game.player.iCivID)).fManpowerMax);
/*  831 */             int manpowerDays = (int)((1.0F - manpowerPerc) * GameValues.manpower.MANPOWER_FULL_RECOVERY_MONTHS * 30.0F);
/*      */             
/*  833 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus_Perc(Game.lang.get("Manpower") + ": ", "" + CFG.getNumberWithSpaces("" + (int)(Game.getCiv(Game.player.iCivID)).fManpower) + " [" + (int)(manpowerPerc * 100.0F) + "%]", Game_Calendar.IMG_MANPOWER, CFG.FONT_REGULAR, CFG.FONT_BOLD, Colors.HOVER_LEFT, Colors.HOVER_GOLD, manpowerPerc));
/*  834 */             nElements.add(new MenuElement_HoverElement(nData));
/*  835 */             nData.clear();
/*      */             
/*  837 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("MaximumManpower") + ": ", "" + CFG.getNumberWithSpaces("" + (int)(Game.getCiv(Game.player.iCivID)).fManpowerMax), Game_Calendar.IMG_MANPOWER, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/*  838 */             nElements.add(new MenuElement_HoverElement(nData));
/*  839 */             nData.clear();
/*      */             
/*  841 */             nData.add(new MenuElement_HoverElement_Type_Line());
/*  842 */             nElements.add(new MenuElement_HoverElement(nData));
/*  843 */             nData.clear();
/*      */             
/*  845 */             if (manpowerPerc < 0.98F && Game_Calendar.getNumOfDays_ByTurnsPlayed(manpowerDays).length() > 0) {
/*  846 */               nData.add(new MenuElement_HoverElement_Type_Button_TextBonus((int)(manpowerPerc * 100.0F) + "% -> 100%: ", Game_Calendar.getNumOfDays_ByTurnsPlayed(manpowerDays), Game_Calendar.IMG_MANPOWER_TIME, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/*  847 */               nElements.add(new MenuElement_HoverElement(nData));
/*  848 */               nData.clear();
/*      */             } 
/*      */             
/*  851 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus("0% -> 100%: ", "" + Game.lang.get("MonthsX", (int)(GameValues.manpower.MANPOWER_FULL_RECOVERY_MONTHS * (1.0F + (Game.getCiv(Game.player.iCivID)).civBonuses.ManpowerRecoverySpeed))), Game_Calendar.IMG_MANPOWER_TIME, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/*  852 */             nElements.add(new MenuElement_HoverElement(nData));
/*  853 */             nData.clear();
/*      */             
/*  855 */             nData.add(new MenuElement_HoverElement_Type_Line());
/*  856 */             nElements.add(new MenuElement_HoverElement(nData));
/*  857 */             nData.clear();
/*      */             
/*  859 */             Civilization playerCiv = Game.getCiv(Game.player.iCivID);
/*      */             
/*  861 */             nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("BaseValue") + ": ", CFG.FONT_REGULAR_SMALL));
/*  862 */             nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getNumberWithSpaces("" + GameValues.manpower.MANPOWER_MAX_BASE), CFG.FONT_BOLD_SMALL, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/*  863 */             nElements.add(new MenuElement_HoverElement(nData));
/*  864 */             nData.clear();
/*      */             
/*  866 */             nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Provinces") + ": ", CFG.FONT_REGULAR_SMALL));
/*  867 */             nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getNumberWithSpaces("" + (int)Math.floor(Math.max(0.0F, playerCiv.getManpowerMax_Provinces_INFO()))), CFG.FONT_BOLD_SMALL, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/*  868 */             nElements.add(new MenuElement_HoverElement(nData));
/*  869 */             nData.clear();
/*      */             
/*  871 */             if (GameValues.civRank.CIV_RANK_MANPOWER_MAX[playerCiv.iCivRankID] != 0) {
/*  872 */               nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("CivilizationRank") + ": ", CFG.FONT_REGULAR_SMALL));
/*  873 */               nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getNumberWithSpaces("" + CFG.getPrecision2(GameValues.civRank.CIV_RANK_MANPOWER_MAX[playerCiv.iCivRankID], 1)), CFG.FONT_BOLD_SMALL, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/*  874 */               nElements.add(new MenuElement_HoverElement(nData));
/*  875 */               nData.clear();
/*      */             } 
/*      */             
/*  878 */             nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("CivilizationBonuses") + ": ", CFG.FONT_REGULAR_SMALL));
/*  879 */             nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getNumberWithSpaces("" + CFG.getPrecision2(playerCiv.civBonuses.MaxManpower, 1)), CFG.FONT_BOLD_SMALL, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/*  880 */             nElements.add(new MenuElement_HoverElement(nData));
/*  881 */             nData.clear();
/*      */             
/*  883 */             float tNum = playerCiv.getManpowerMax_Vassals_INFO();
/*      */             
/*  885 */             if (tNum > 0.0F) {
/*  886 */               nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get(Game_Ages.getVassals()) + ": ", CFG.FONT_REGULAR_SMALL));
/*  887 */               nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getNumberWithSpaces("" + (int)Math.floor(tNum)), CFG.FONT_BOLD_SMALL, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/*  888 */               nElements.add(new MenuElement_HoverElement(nData));
/*  889 */               nData.clear();
/*      */             } 
/*      */             
/*  892 */             if (playerCiv.fManpowerMax_ToLord != 0.0D) {
/*  893 */               nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get(Game_Ages.getLord()) + ": ", CFG.FONT_REGULAR_SMALL));
/*  894 */               nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(playerCiv.fManpowerMax_ToLord * -1.0D, 1), CFG.FONT_BOLD_SMALL, Colors.HOVER_NEGATIVE));
/*  895 */               nElements.add(new MenuElement_HoverElement(nData));
/*  896 */               nData.clear();
/*      */             } 
/*      */             
/*  899 */             for (int i = 0; i < playerCiv.inAllianceSize; i++) {
/*  900 */               if (((Alliance)Game.alliancesSpecial.get(((Integer)playerCiv.inAlliance.get(i)).intValue())).iLeaderCivID == Game.player.iCivID && 
/*  901 */                 ((Alliance)Game.alliancesSpecial.get(((Integer)playerCiv.inAlliance.get(i)).intValue())).typeOfAlliance == 0) {
/*  902 */                 nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get(((Alliance)Game.alliancesSpecial.get(((Integer)playerCiv.inAlliance.get(i)).intValue())).Name_Alliance) + ": ", CFG.FONT_REGULAR_SMALL));
/*  903 */                 nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getNumberWithSpaces("" + CFG.getPrecision2(HREManager.getManpower_Emperor(((Integer)playerCiv.inAlliance.get(i)).intValue()), 1)), CFG.FONT_BOLD_SMALL, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/*  904 */                 nElements.add(new MenuElement_HoverElement(nData));
/*  905 */                 nData.clear();
/*      */               } 
/*      */             } 
/*      */ 
/*      */             
/*  910 */             if (playerCiv.civBonuses.MaxManpower_Percentage != 0.0F) {
/*  911 */               nData.add(new MenuElement_HoverElement_Type_Line());
/*  912 */               nElements.add(new MenuElement_HoverElement(nData));
/*  913 */               nData.clear();
/*      */               
/*  915 */               nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("MaximumManpower") + ": ", CFG.FONT_REGULAR_SMALL));
/*  916 */               nData.add(new MenuElement_HoverElement_Type_Text(((playerCiv.civBonuses.MaxManpower_Percentage > 0.0F) ? "+" : "") + CFG.getPrecision2(playerCiv.civBonuses.MaxManpower_Percentage * 100.0F, 100) + "%", CFG.FONT_BOLD_SMALL, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/*  917 */               nElements.add(new MenuElement_HoverElement(nData));
/*  918 */               nData.clear();
/*      */             } 
/*      */             
/*  921 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*      */           }
/*      */ 
/*      */           
/*      */           public void actionElement() {
/*  926 */             Game.menuManager.rebuildInGame_Civ_Regiments();
/*      */             
/*  928 */             if (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_CIV_POPULATION_HOVER) {
/*  929 */               Game.mapModes.setActiveViewID(Game.mapModes.MODE_DIPLOMACY);
/*      */             }
/*      */           }
/*      */         });
/*  933 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */     
/*  935 */     menuElements.add(new Text_Desc(Game.lang.get("Manpower") + ": 0% -> 100%: " + Game.lang.get("MonthsX", (int)GameValues.manpower.MANPOWER_FULL_RECOVERY_MONTHS), paddingLeft, buttonY, menuWidth - paddingLeft * 2));
/*  936 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  943 */     if (GameValues.inGame.SHOW_TO_BE_RESEARCHED_UNITS) {
/*  944 */       int tempAdded = 0;
/*      */       
/*  946 */       menuElements.add(new Text_Title(Game.lang.get("ToBeResearched"), CFG.BUTTON_WIDTH / 4, Images.boxTitleBORDERWIDTH, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2, textTitleH)
/*      */           {
/*      */             public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*      */ 
/*      */             
/*      */             public void buildElementHover() {
/*  952 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  953 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */               
/*  955 */               nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("ToBeResearched"), CFG.FONT_BOLD));
/*  956 */               nData.add(new MenuElement_HoverElement_Type_ImageTitle(Game_Calendar.IMG_MANPOWER, CFG.PADDING, 0));
/*  957 */               nElements.add(new MenuElement_HoverElement(nData));
/*  958 */               nData.clear();
/*      */               
/*  960 */               this.menuElementHover = new MenuElement_Hover(nElements)
/*      */                 {
/*      */                   public int getMinPosX() {
/*  963 */                     return InGame_RecruitNavy.HOVER_POSX;
/*      */                   }
/*      */                 };
/*      */             }
/*      */           });
/*  968 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */       
/*  970 */       for (int o = 0; o < 3; o++) {
/*  971 */         for (int j = 0; j < NavalArmyManager.iUnitsTypesSize; j++) {
/*  972 */           for (int k = 0; k < ((Integer)NavalArmyManager.lArmySize.get(j)).intValue(); k++) {
/*  973 */             if (((NavalArmyManager.Data_UnitTypes)NavalArmyManager.lUnitsTypes.get(j)).Line == o && 
/*  974 */               !NavalArmyManager.isUnitResearchedForCiv(Game.player.iCivID, j, k)) {
/*  975 */               tempAdded++;
/*      */               
/*  977 */               menuElements.add(new ButtonNavalUnit3_3(j, k, paddingLeft, buttonY, menuWidth - paddingLeft * 2, true, false)
/*      */                   {
/*      */                     public void actionElement() {
/*  980 */                       if (Game.menuManager.getVisibleInGame_TechnologyTree()) {
/*  981 */                         Game.menuManager.setVisibleInGame_TechnologyTree(false);
/*      */                       } else {
/*      */                         
/*  984 */                         Game.menuManager.setVisibleInGame_TechnologyChoose(false);
/*  985 */                         InGame_TechnologyTree.centerToTechID = ((NavalArmyManager.Data_Army)((ArrayList)NavalArmyManager.lArmy.get(getValue1())).get(getValue2())).RequiredTechID;
/*  986 */                         Game.menuManager.rebuildInGame_TechnologyTree(false, true);
/*      */                       } 
/*      */                     }
/*      */                   });
/*  990 */               buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */             } 
/*      */           } 
/*      */         } 
/*      */       } 
/*      */ 
/*      */       
/*  997 */       if (tempAdded == 0) {
/*  998 */         menuElements.add(new Text_StaticBG(Game.lang.get("None"), CFG.FONT_REGULAR, -1, paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.BUTTON_HEIGHT2));
/*  999 */         buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */       } 
/*      */     } 
/*      */     
/* 1003 */     int menuHeight = Math.min(buttonY, CFG.GAME_HEIGHT - menuY - CFG.PADDING * 3);
/*      */     
/* 1005 */     menuElements.add(new Empty(0, 0, menuWidth, Math.max(buttonY, menuHeight)));
/*      */     
/* 1007 */     HOVER_POSX = menuX + menuWidth + CFG.PADDING;
/*      */     
/* 1009 */     initMenu((MenuTitle)new MenuTitleIMG_DoubleText("", Game.lang.get("BattleWidth") + ": " + BattleManager.getBattleWidth(Game.player.iCivID), false, false, Images.title1Red)
/*      */         {
/*      */           public long getTime() {
/* 1012 */             return InGame_RecruitNavy.lTime;
/*      */           }
/*      */         }, menuX, menuY, menuWidth, menuHeight, menuElements, false, true);
/*      */     
/* 1016 */     this.drawScrollPositionAlways = false;
/*      */   }
/*      */ 
/*      */   
/*      */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 1021 */     if (lTime + 60L >= CFG.currentTimeMillis) {
/* 1022 */       iTranslateX = iTranslateX - CFG.BUTTON_WIDTH + (int)(CFG.BUTTON_WIDTH * (float)(CFG.currentTimeMillis - lTime) / 60.0F);
/*      */     }
/*      */     
/* 1025 */     Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() - getTitle().getHeight() + iTranslateY, getWidth(), getHeight() + getTitle().getHeight() + CFG.PADDING);
/* 1026 */     Renderer.drawMenusBox(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight() + CFG.PADDING, false);
/* 1027 */     ImageManager.getImage(Images.recruitArmyOver).draw2(oSB, getPosX() + getWidth() / 2 - ImageManager.getImage(Images.recruitArmyOver).getWidth() / 2 + iTranslateX, getPosY() + iTranslateY, getWidth(), Math.min(getHeight(), ImageManager.getImage(Images.recruitArmyOver).getHeight()));
/*      */     
/* 1029 */     if ((Game.getCiv(Game.player.iCivID)).diplomacy.isAtWar()) {
/* 1030 */       oSB.setColor(sparksColor);
/* 1031 */       sparksAnimation.draw2(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), Images.sparkHeight, false, true);
/* 1032 */       oSB.setColor(Color.WHITE);
/*      */     } 
/*      */     
/* 1035 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*      */   }
/*      */ 
/*      */   
/*      */   public void updateLanguage() {
/* 1040 */     super.updateLanguage();
/*      */     
/* 1042 */     getTitle().setText(Game.lang.get("LandUnits"));
/*      */   }
/*      */ 
/*      */   
/*      */   public void setVisible(boolean visible) {
/* 1047 */     super.setVisible(visible);
/* 1048 */     lTime = CFG.currentTimeMillis;
/*      */     
/* 1050 */     if (!visible && 
/* 1051 */       Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_RECRUIT_ARMY) {
/* 1052 */       Game.mapModes.setActiveViewID(Game.mapModes.MODE_DEFAULT);
/*      */     }
/*      */   }
/*      */ 
/*      */   
/*      */   public static MenuElement_Hover getHoverMilitaryAcademy() {
/* 1058 */     return getHoverMilitaryAcademy(true, Game.player.iCivID);
/*      */   }
/*      */   
/*      */   public static MenuElement_Hover getHoverMilitaryAcademy(boolean showUpgrade, int iCivID) {
/* 1062 */     List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 1063 */     List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */     
/* 1065 */     nData.add(new MenuElement_HoverElement_Type_TextTitle_BG_Center(Game.lang.get("MilitaryAcademy"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/*      */     
/* 1067 */     nElements.add(new MenuElement_HoverElement(nData));
/* 1068 */     nData.clear();
/*      */     
/* 1070 */     nData.add(new MenuElement_HoverElement_Type_ImageFull(Images.armyMilitaryAcademyBig, 0, 0));
/* 1071 */     nElements.add(new MenuElement_HoverElement(nData));
/* 1072 */     nData.clear();
/*      */     
/* 1074 */     nData.add(new MenuElement_HoverElement_Type_Line());
/* 1075 */     nElements.add(new MenuElement_HoverElement(nData));
/* 1076 */     nData.clear();
/*      */     
/* 1078 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Level") + ": ", CFG.FONT_REGULAR_SMALL));
/* 1079 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.getCiv(iCivID).getMilitaryAcademyLevel() + " / " + Game.getMilitaryAcademy_MaxLvl(iCivID), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 1080 */     nElements.add(new MenuElement_HoverElement(nData));
/* 1081 */     nData.clear();
/*      */     
/* 1083 */     nData.add(new MenuElement_HoverElement_Type_Line());
/* 1084 */     nElements.add(new MenuElement_HoverElement(nData));
/* 1085 */     nData.clear();
/*      */     
/* 1087 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("UnitsAttack") + ": ", ((Game.getMilitaryAcademy_Attack(iCivID) > 0) ? "+" : "") + CFG.getPrecision2(Game.getMilitaryAcademy_Attack(iCivID), 100), Images.attack, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, (Game.getMilitaryAcademy_Attack(iCivID) > 0) ? Colors.COLOR_TEXT_MODIFIER_POSITIVE : Colors.HOVER_RIGHT));
/* 1088 */     nElements.add(new MenuElement_HoverElement(nData));
/* 1089 */     nData.clear();
/*      */     
/* 1091 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("UnitsDefense") + ": ", ((Game.getMilitaryAcademy_Defense(iCivID) > 0) ? "+" : "") + CFG.getPrecision2(Game.getMilitaryAcademy_Defense(iCivID), 100), Images.defense, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, (Game.getMilitaryAcademy_Defense(iCivID) > 0) ? Colors.COLOR_TEXT_MODIFIER_POSITIVE : Colors.HOVER_RIGHT));
/* 1092 */     nElements.add(new MenuElement_HoverElement(nData));
/* 1093 */     nData.clear();
/*      */     
/* 1095 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("RegimentsLimit") + ": ", ((Game.getMilitaryAcademy_RegimentsLimit(iCivID) > 0) ? "+" : "") + CFG.getPrecision2(Game.getMilitaryAcademy_RegimentsLimit(iCivID), 1), Images.regimentsLimit, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, (Game.getMilitaryAcademy_RegimentsLimit(iCivID) > 0) ? Colors.COLOR_TEXT_MODIFIER_POSITIVE : Colors.HOVER_RIGHT));
/* 1096 */     nElements.add(new MenuElement_HoverElement(nData));
/* 1097 */     nData.clear();
/*      */     
/* 1099 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("MaintenanceCost") + ": ", "" + CFG.getPrecision2(Game.getMilitaryAcademy_MaintenanceCost(iCivID), 100), Images.gold, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, (Game.getMilitaryAcademy_MaintenanceCost(iCivID) > 0.0F) ? Colors.COLOR_TEXT_MODIFIER_NEGATIVE : Colors.HOVER_RIGHT));
/* 1100 */     nElements.add(new MenuElement_HoverElement(nData));
/* 1101 */     nData.clear();
/*      */     
/* 1103 */     if (showUpgrade) {
/* 1104 */       if (Game.getCiv(iCivID).getMilitaryAcademyLevel() >= Game.getMilitaryAcademy_MaxLvl(iCivID)) {
/* 1105 */         nData.add(new MenuElement_HoverElement_Type_Line());
/* 1106 */         nElements.add(new MenuElement_HoverElement(nData));
/* 1107 */         nData.clear();
/*      */         
/* 1109 */         nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("MaximumLevel"), CFG.FONT_BOLD_SMALL));
/* 1110 */         nData.add(new MenuElement_HoverElement_Type_Image(Game_Calendar.IMG_MANPOWER, CFG.PADDING, 0));
/* 1111 */         nElements.add(new MenuElement_HoverElement(nData));
/* 1112 */         nData.clear();
/*      */       } else {
/*      */         
/* 1115 */         nData.add(new MenuElement_HoverElement_Type_Empty());
/* 1116 */         nElements.add(new MenuElement_HoverElement(nData));
/* 1117 */         nData.clear();
/*      */         
/* 1119 */         nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("UpgradeMilitaryAcademy"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 1120 */         nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Game_Calendar.IMG_MANPOWER, CFG.PADDING, 0));
/* 1121 */         nElements.add(new MenuElement_HoverElement(nData));
/* 1122 */         nData.clear();
/*      */         
/* 1124 */         nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Cost") + ": ", CFG.FONT_REGULAR_SMALL));
/* 1125 */         nData.add(new MenuElement_HoverElement_Type_Text(CFG.getPrecision2(Game.getMilitaryAcademy_Cost(iCivID), 100), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 1126 */         nData.add(new MenuElement_HoverElement_Type_Image(Images.gold, CFG.PADDING, 0));
/* 1127 */         nElements.add(new MenuElement_HoverElement(nData));
/* 1128 */         nData.clear();
/*      */         
/* 1130 */         nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("UnitsAttackPerLevel") + ": ", CFG.FONT_REGULAR_SMALL));
/* 1131 */         nData.add(new MenuElement_HoverElement_Type_Text("+" + CFG.getPrecision2(GameValues.militaryAcademy.MILITARY_ACADEMY_ATTACK_PER_LVL, 100), CFG.FONT_BOLD_SMALL, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 1132 */         nData.add(new MenuElement_HoverElement_Type_Image(Images.attack, CFG.PADDING, 0));
/* 1133 */         nElements.add(new MenuElement_HoverElement(nData));
/* 1134 */         nData.clear();
/*      */         
/* 1136 */         nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("UnitsDefensePerLevel") + ": ", CFG.FONT_REGULAR_SMALL));
/* 1137 */         nData.add(new MenuElement_HoverElement_Type_Text("+" + CFG.getPrecision2(GameValues.militaryAcademy.MILITARY_ACADEMY_DEFENSE_PER_LVL, 100), CFG.FONT_BOLD_SMALL, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 1138 */         nData.add(new MenuElement_HoverElement_Type_Image(Images.defense, CFG.PADDING, 0));
/* 1139 */         nElements.add(new MenuElement_HoverElement(nData));
/* 1140 */         nData.clear();
/*      */         
/* 1142 */         nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("RegimentsLimitPerLevel") + ": ", CFG.FONT_REGULAR_SMALL));
/* 1143 */         nData.add(new MenuElement_HoverElement_Type_Text("+" + CFG.getPrecision2(GameValues.militaryAcademy.MILITARY_ACADEMY_REGIMENTS_LIMIT_PER_LVL, 1), CFG.FONT_BOLD_SMALL, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 1144 */         nData.add(new MenuElement_HoverElement_Type_Image(Images.regimentsLimit, CFG.PADDING, 0));
/* 1145 */         nElements.add(new MenuElement_HoverElement(nData));
/* 1146 */         nData.clear();
/*      */         
/* 1148 */         nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("MaintenanceCost") + ": ", CFG.FONT_REGULAR_SMALL));
/* 1149 */         nData.add(new MenuElement_HoverElement_Type_Text("+" + CFG.getPrecision2(GameValues.militaryAcademy.MILITARY_ACADEMY_MAINTENANCE_COST_PER_LVL, 100), CFG.FONT_BOLD_SMALL, Colors.COLOR_TEXT_MODIFIER_NEGATIVE));
/* 1150 */         nData.add(new MenuElement_HoverElement_Type_Image(Images.gold, CFG.PADDING, 0));
/* 1151 */         nElements.add(new MenuElement_HoverElement(nData));
/* 1152 */         nData.clear();
/*      */       } 
/*      */     }
/*      */     
/* 1156 */     return new MenuElement_Hover(nElements);
/*      */   }
/*      */   
/*      */   public static final void upgradeMilitaryAcademy() {
/* 1160 */     if (Game.getCiv(Game.player.iCivID).getMilitaryAcademyLevel() >= Game.getMilitaryAcademy_MaxLvl(Game.player.iCivID)) {
/* 1161 */       Game.menuManager.addToastInsufficient(Game.lang.get("MaximumLevel") + ": ", "" + Game.getCiv(Game.player.iCivID).getMilitaryAcademyLevel() + " / " + Game.getMilitaryAcademy_MaxLvl(Game.player.iCivID), Game_Calendar.IMG_MANPOWER);
/*      */     }
/* 1163 */     else if ((Game.getCiv(Game.player.iCivID)).fGold < Game.getMilitaryAcademy_Cost(Game.player.iCivID)) {
/* 1164 */       Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientGold") + ": ", CFG.getPrecision2(Game.getMilitaryAcademy_Cost(Game.player.iCivID), 100), Images.gold);
/*      */     } else {
/*      */       
/* 1167 */       Game.getCiv(Game.player.iCivID).upgradeMilitaryAcademy();
/*      */       
/* 1169 */       InGame_Info.iCivID = Game.player.iCivID;
/* 1170 */       InGame_Info.iCivID2 = 0;
/*      */       
/* 1172 */       Game.menuManager.rebuildInGame_Info(Game.lang.get("MilitaryAcademy"), Game.lang.get("Level") + ": " + Game.getCiv(Game.player.iCivID).getMilitaryAcademyLevel() + " / " + Game.getMilitaryAcademy_MaxLvl(Game.player.iCivID));
/* 1173 */       InGame_Info.imgID = Images.infoGeneral;
/*      */       
/* 1175 */       Game.getCiv(Game.player.iCivID).updateTotalIncomePerMonth();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static MenuElement getTitleFirstLine(int buttonY, int menuWidth, int textTitleH) {
/* 1182 */     return (MenuElement)new Text_Title_BattleLine(Game.lang.get("FirstLine"), CFG.BUTTON_WIDTH / 4, Images.boxTitleBORDERWIDTH, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2, textTitleH, 0)
/*      */       {
/*      */         public void actionElement() {
/* 1185 */           if ((Game.getCiv(Game.player.iCivID)).iArmyPositionSize > 0) {
/*      */             try {
/* 1187 */               if (Game.menuManager.getVisibleInGame_PopUp() && MenuManager.IN_GAME_POP_UP_MENU_ID == 51) {
/* 1188 */                 Game.menuManager.setVisibleInGame_PopUp(false);
/*      */               } else {
/*      */                 
/* 1191 */                 InGame_Battlefield.armyDivision = Game.getProvince(Game.getCiv(Game.player.iCivID).getArmyPosition(0)).getArmy(Game.getCiv(Game.player.iCivID).getArmyPositionKey(0));
/* 1192 */                 if (InGame_Battlefield.armyDivision != null) {
/* 1193 */                   Game.menuManager.rebuildInGame_Battlefield();
/*      */                 } else {
/* 1195 */                   Game.menuManager.setVisibleInGame_PopUp(false);
/*      */                 } 
/*      */               } 
/* 1198 */             } catch (Exception ex) {
/* 1199 */               CFG.exceptionStack(ex);
/*      */             } 
/*      */           }
/*      */         }
/*      */ 
/*      */         
/*      */         public void buildElementHover() {
/* 1206 */           List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 1207 */           List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */           
/* 1209 */           nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("BattlePosition") + ": ", CFG.FONT_BOLD));
/* 1210 */           nData.add(new MenuElement_HoverElement_Type_TextTitle_BG_Clear(Game.lang.get("FirstLine"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 1211 */           nElements.add(new MenuElement_HoverElement(nData));
/* 1212 */           nData.clear();
/*      */ 
/*      */           
/* 1215 */           nData.add(new MenuElement_HoverElement_Type_BattleRegimentEmpty(Game.player.iCivID, Images.battleArmy2));
/* 1216 */           nData.add(new MenuElement_HoverElement_Type_BattleRegimentEmpty(Game.player.iCivID, Images.battleArmy2));
/* 1217 */           nData.add(new MenuElement_HoverElement_Type_BattleRegimentEmpty(Game.player.iCivID, Images.battleArmy2));
/* 1218 */           nData.add(new MenuElement_HoverElement_Type_BattleRegimentEmpty(Game.player.iCivID, Images.battleArmy2));
/* 1219 */           nData.add(new MenuElement_HoverElement_Type_BattleRegimentEmpty(Game.player.iCivID, Images.battleArmy2));
/* 1220 */           nData.add(new MenuElement_HoverElement_Type_BattleRegimentEmpty(Game.player.iCivID, Images.battleArmy2));
/* 1221 */           nData.add(new MenuElement_HoverElement_Type_BattleRegimentEmpty(Game.player.iCivID, Images.battleArmy2));
/* 1222 */           nData.add(new MenuElement_HoverElement_Type_BattleRegimentEmpty(Game.player.iCivID, Images.battleArmy2));
/* 1223 */           nData.add(new MenuElement_HoverElement_Type_BattleRegimentEmpty(Game.player.iCivID, Images.battleArmy2));
/* 1224 */           nData.add(new MenuElement_HoverElement_Type_BattleRegimentEmpty(Game.player.iCivID, Images.battleArmy2));
/* 1225 */           nData.add(new MenuElement_HoverElement_Type_BattleRegimentEmpty(Game.player.iCivID, Images.battleArmy2));
/* 1226 */           nData.add(new MenuElement_HoverElement_Type_BattleRegimentEmpty(Game.player.iCivID, Images.battleArmy2));
/* 1227 */           nElements.add(new MenuElement_HoverElement(nData));
/* 1228 */           nData.clear();
/*      */           
/* 1230 */           nData.add(new MenuElement_HoverElement_Type_BattleRegimentEmpty(Game.player.iCivID, Images.battleArmy1));
/* 1231 */           nData.add(new MenuElement_HoverElement_Type_BattleRegimentEmpty(Game.player.iCivID, Images.battleArmy1));
/* 1232 */           nData.add(new MenuElement_HoverElement_Type_BattleRegiment(Game.player.iCivID, Images.battleArmy0));
/* 1233 */           nData.add(new MenuElement_HoverElement_Type_BattleRegiment(Game.player.iCivID, Images.battleArmy0));
/* 1234 */           nData.add(new MenuElement_HoverElement_Type_BattleRegiment(Game.player.iCivID, Images.battleArmy0));
/* 1235 */           nData.add(new MenuElement_HoverElement_Type_BattleRegiment(Game.player.iCivID, Images.battleArmy0));
/* 1236 */           nData.add(new MenuElement_HoverElement_Type_BattleRegiment(Game.player.iCivID, Images.battleArmy0));
/* 1237 */           nData.add(new MenuElement_HoverElement_Type_BattleRegiment(Game.player.iCivID, Images.battleArmy0));
/* 1238 */           nData.add(new MenuElement_HoverElement_Type_BattleRegiment(Game.player.iCivID, Images.battleArmy0));
/* 1239 */           nData.add(new MenuElement_HoverElement_Type_BattleRegiment(Game.player.iCivID, Images.battleArmy0));
/* 1240 */           nData.add(new MenuElement_HoverElement_Type_BattleRegimentEmpty(Game.player.iCivID, Images.battleArmy1));
/* 1241 */           nData.add(new MenuElement_HoverElement_Type_BattleRegimentEmpty(Game.player.iCivID, Images.battleArmy1));
/* 1242 */           nElements.add(new MenuElement_HoverElement(nData));
/* 1243 */           nData.clear();
/*      */           
/* 1245 */           nData.add(new MenuElement_HoverElement_Type_Line());
/* 1246 */           nElements.add(new MenuElement_HoverElement(nData));
/* 1247 */           nData.clear();
/*      */           
/* 1249 */           nData.add(new MenuElement_HoverElement_Type_BattleRegimentEmpty(Game.player.iCivID, Images.battleArmy1));
/* 1250 */           nData.add(new MenuElement_HoverElement_Type_BattleRegimentEmpty(Game.player.iCivID, Images.battleArmy1));
/* 1251 */           nData.add(new MenuElement_HoverElement_Type_BattleRegiment(Game.player.iCivID, Images.battleArmy0));
/* 1252 */           nData.add(new MenuElement_HoverElement_Type_BattleRegiment(Game.player.iCivID, Images.battleArmy0));
/* 1253 */           nData.add(new MenuElement_HoverElement_Type_BattleRegiment(Game.player.iCivID, Images.battleArmy0));
/* 1254 */           nData.add(new MenuElement_HoverElement_Type_BattleRegiment(Game.player.iCivID, Images.battleArmy0));
/* 1255 */           nData.add(new MenuElement_HoverElement_Type_BattleRegiment(Game.player.iCivID, Images.battleArmy0));
/* 1256 */           nData.add(new MenuElement_HoverElement_Type_BattleRegiment(Game.player.iCivID, Images.battleArmy0));
/* 1257 */           nData.add(new MenuElement_HoverElement_Type_BattleRegiment(Game.player.iCivID, Images.battleArmy0));
/* 1258 */           nData.add(new MenuElement_HoverElement_Type_BattleRegiment(Game.player.iCivID, Images.battleArmy0));
/* 1259 */           nData.add(new MenuElement_HoverElement_Type_BattleRegimentEmpty(Game.player.iCivID, Images.battleArmy1));
/* 1260 */           nData.add(new MenuElement_HoverElement_Type_BattleRegimentEmpty(Game.player.iCivID, Images.battleArmy1));
/* 1261 */           nElements.add(new MenuElement_HoverElement(nData));
/* 1262 */           nData.clear();
/*      */           
/* 1264 */           nData.add(new MenuElement_HoverElement_Type_BattleRegimentEmpty(Game.player.iCivID, Images.battleArmy2));
/* 1265 */           nData.add(new MenuElement_HoverElement_Type_BattleRegimentEmpty(Game.player.iCivID, Images.battleArmy2));
/* 1266 */           nData.add(new MenuElement_HoverElement_Type_BattleRegimentEmpty(Game.player.iCivID, Images.battleArmy2));
/* 1267 */           nData.add(new MenuElement_HoverElement_Type_BattleRegimentEmpty(Game.player.iCivID, Images.battleArmy2));
/* 1268 */           nData.add(new MenuElement_HoverElement_Type_BattleRegimentEmpty(Game.player.iCivID, Images.battleArmy2));
/* 1269 */           nData.add(new MenuElement_HoverElement_Type_BattleRegimentEmpty(Game.player.iCivID, Images.battleArmy2));
/* 1270 */           nData.add(new MenuElement_HoverElement_Type_BattleRegimentEmpty(Game.player.iCivID, Images.battleArmy2));
/* 1271 */           nData.add(new MenuElement_HoverElement_Type_BattleRegimentEmpty(Game.player.iCivID, Images.battleArmy2));
/* 1272 */           nData.add(new MenuElement_HoverElement_Type_BattleRegimentEmpty(Game.player.iCivID, Images.battleArmy2));
/* 1273 */           nData.add(new MenuElement_HoverElement_Type_BattleRegimentEmpty(Game.player.iCivID, Images.battleArmy2));
/* 1274 */           nData.add(new MenuElement_HoverElement_Type_BattleRegimentEmpty(Game.player.iCivID, Images.battleArmy2));
/* 1275 */           nData.add(new MenuElement_HoverElement_Type_BattleRegimentEmpty(Game.player.iCivID, Images.battleArmy2));
/* 1276 */           nElements.add(new MenuElement_HoverElement(nData));
/* 1277 */           nData.clear();
/*      */           
/* 1279 */           this.menuElementHover = new MenuElement_Hover(nElements)
/*      */             {
/*      */               public int getMinPosX() {
/* 1282 */                 return InGame_RecruitNavy.HOVER_POSX;
/*      */               }
/*      */             };
/*      */         }
/*      */       };
/*      */   }
/*      */   
/*      */   public static MenuElement getTitleFirstLineSide(int buttonY, int menuWidth, int textTitleH) {
/* 1290 */     return (MenuElement)new Text_Title_BattleLine(Game.lang.get("Flank"), CFG.BUTTON_WIDTH / 4, Images.boxTitleBORDERWIDTH, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2, textTitleH, 1)
/*      */       {
/*      */         public void actionElement() {
/* 1293 */           if ((Game.getCiv(Game.player.iCivID)).iArmyPositionSize > 0) {
/*      */             try {
/* 1295 */               if (Game.menuManager.getVisibleInGame_PopUp() && MenuManager.IN_GAME_POP_UP_MENU_ID == 51) {
/* 1296 */                 Game.menuManager.setVisibleInGame_PopUp(false);
/*      */               } else {
/*      */                 
/* 1299 */                 InGame_Battlefield.armyDivision = Game.getProvince(Game.getCiv(Game.player.iCivID).getArmyPosition(0)).getArmy(Game.getCiv(Game.player.iCivID).getArmyPositionKey(0));
/* 1300 */                 if (InGame_Battlefield.armyDivision != null) {
/* 1301 */                   Game.menuManager.rebuildInGame_Battlefield();
/*      */                 } else {
/* 1303 */                   Game.menuManager.setVisibleInGame_PopUp(false);
/*      */                 } 
/*      */               } 
/* 1306 */             } catch (Exception ex) {
/* 1307 */               CFG.exceptionStack(ex);
/*      */             } 
/*      */           }
/*      */         }
/*      */ 
/*      */         
/*      */         public void buildElementHover() {
/* 1314 */           List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 1315 */           List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */           
/* 1317 */           nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("BattlePosition") + ": ", CFG.FONT_BOLD));
/* 1318 */           nData.add(new MenuElement_HoverElement_Type_TextTitle_BG_Clear(Game.lang.get("Flank"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 1319 */           nElements.add(new MenuElement_HoverElement(nData));
/* 1320 */           nData.clear();
/*      */           
/* 1322 */           nData.add(new MenuElement_HoverElement_Type_BattleRegimentEmpty(Game.player.iCivID, Images.battleArmy2));
/* 1323 */           nData.add(new MenuElement_HoverElement_Type_BattleRegimentEmpty(Game.player.iCivID, Images.battleArmy2));
/* 1324 */           nData.add(new MenuElement_HoverElement_Type_BattleRegimentEmpty(Game.player.iCivID, Images.battleArmy2));
/* 1325 */           nData.add(new MenuElement_HoverElement_Type_BattleRegimentEmpty(Game.player.iCivID, Images.battleArmy2));
/* 1326 */           nData.add(new MenuElement_HoverElement_Type_BattleRegimentEmpty(Game.player.iCivID, Images.battleArmy2));
/* 1327 */           nData.add(new MenuElement_HoverElement_Type_BattleRegimentEmpty(Game.player.iCivID, Images.battleArmy2));
/* 1328 */           nData.add(new MenuElement_HoverElement_Type_BattleRegimentEmpty(Game.player.iCivID, Images.battleArmy2));
/* 1329 */           nData.add(new MenuElement_HoverElement_Type_BattleRegimentEmpty(Game.player.iCivID, Images.battleArmy2));
/* 1330 */           nData.add(new MenuElement_HoverElement_Type_BattleRegimentEmpty(Game.player.iCivID, Images.battleArmy2));
/* 1331 */           nData.add(new MenuElement_HoverElement_Type_BattleRegimentEmpty(Game.player.iCivID, Images.battleArmy2));
/* 1332 */           nData.add(new MenuElement_HoverElement_Type_BattleRegimentEmpty(Game.player.iCivID, Images.battleArmy2));
/* 1333 */           nData.add(new MenuElement_HoverElement_Type_BattleRegimentEmpty(Game.player.iCivID, Images.battleArmy2));
/* 1334 */           nElements.add(new MenuElement_HoverElement(nData));
/* 1335 */           nData.clear();
/*      */           
/* 1337 */           nData.add(new MenuElement_HoverElement_Type_BattleRegiment(Game.player.iCivID, Images.battleArmy1));
/* 1338 */           nData.add(new MenuElement_HoverElement_Type_BattleRegiment(Game.player.iCivID, Images.battleArmy1));
/* 1339 */           nData.add(new MenuElement_HoverElement_Type_BattleRegimentEmpty(Game.player.iCivID, Images.battleArmy0));
/* 1340 */           nData.add(new MenuElement_HoverElement_Type_BattleRegimentEmpty(Game.player.iCivID, Images.battleArmy0));
/* 1341 */           nData.add(new MenuElement_HoverElement_Type_BattleRegimentEmpty(Game.player.iCivID, Images.battleArmy0));
/* 1342 */           nData.add(new MenuElement_HoverElement_Type_BattleRegimentEmpty(Game.player.iCivID, Images.battleArmy0));
/* 1343 */           nData.add(new MenuElement_HoverElement_Type_BattleRegimentEmpty(Game.player.iCivID, Images.battleArmy0));
/* 1344 */           nData.add(new MenuElement_HoverElement_Type_BattleRegimentEmpty(Game.player.iCivID, Images.battleArmy0));
/* 1345 */           nData.add(new MenuElement_HoverElement_Type_BattleRegimentEmpty(Game.player.iCivID, Images.battleArmy0));
/* 1346 */           nData.add(new MenuElement_HoverElement_Type_BattleRegimentEmpty(Game.player.iCivID, Images.battleArmy0));
/* 1347 */           nData.add(new MenuElement_HoverElement_Type_BattleRegiment(Game.player.iCivID, Images.battleArmy1));
/* 1348 */           nData.add(new MenuElement_HoverElement_Type_BattleRegiment(Game.player.iCivID, Images.battleArmy1));
/* 1349 */           nElements.add(new MenuElement_HoverElement(nData));
/* 1350 */           nData.clear();
/*      */           
/* 1352 */           nData.add(new MenuElement_HoverElement_Type_Line());
/* 1353 */           nElements.add(new MenuElement_HoverElement(nData));
/* 1354 */           nData.clear();
/*      */           
/* 1356 */           nData.add(new MenuElement_HoverElement_Type_BattleRegiment(Game.player.iCivID, Images.battleArmy1));
/* 1357 */           nData.add(new MenuElement_HoverElement_Type_BattleRegiment(Game.player.iCivID, Images.battleArmy1));
/* 1358 */           nData.add(new MenuElement_HoverElement_Type_BattleRegimentEmpty(Game.player.iCivID, Images.battleArmy0));
/* 1359 */           nData.add(new MenuElement_HoverElement_Type_BattleRegimentEmpty(Game.player.iCivID, Images.battleArmy0));
/* 1360 */           nData.add(new MenuElement_HoverElement_Type_BattleRegimentEmpty(Game.player.iCivID, Images.battleArmy0));
/* 1361 */           nData.add(new MenuElement_HoverElement_Type_BattleRegimentEmpty(Game.player.iCivID, Images.battleArmy0));
/* 1362 */           nData.add(new MenuElement_HoverElement_Type_BattleRegimentEmpty(Game.player.iCivID, Images.battleArmy0));
/* 1363 */           nData.add(new MenuElement_HoverElement_Type_BattleRegimentEmpty(Game.player.iCivID, Images.battleArmy0));
/* 1364 */           nData.add(new MenuElement_HoverElement_Type_BattleRegimentEmpty(Game.player.iCivID, Images.battleArmy0));
/* 1365 */           nData.add(new MenuElement_HoverElement_Type_BattleRegimentEmpty(Game.player.iCivID, Images.battleArmy0));
/* 1366 */           nData.add(new MenuElement_HoverElement_Type_BattleRegiment(Game.player.iCivID, Images.battleArmy1));
/* 1367 */           nData.add(new MenuElement_HoverElement_Type_BattleRegiment(Game.player.iCivID, Images.battleArmy1));
/* 1368 */           nElements.add(new MenuElement_HoverElement(nData));
/* 1369 */           nData.clear();
/*      */           
/* 1371 */           nData.add(new MenuElement_HoverElement_Type_BattleRegimentEmpty(Game.player.iCivID, Images.battleArmy2));
/* 1372 */           nData.add(new MenuElement_HoverElement_Type_BattleRegimentEmpty(Game.player.iCivID, Images.battleArmy2));
/* 1373 */           nData.add(new MenuElement_HoverElement_Type_BattleRegimentEmpty(Game.player.iCivID, Images.battleArmy2));
/* 1374 */           nData.add(new MenuElement_HoverElement_Type_BattleRegimentEmpty(Game.player.iCivID, Images.battleArmy2));
/* 1375 */           nData.add(new MenuElement_HoverElement_Type_BattleRegimentEmpty(Game.player.iCivID, Images.battleArmy2));
/* 1376 */           nData.add(new MenuElement_HoverElement_Type_BattleRegimentEmpty(Game.player.iCivID, Images.battleArmy2));
/* 1377 */           nData.add(new MenuElement_HoverElement_Type_BattleRegimentEmpty(Game.player.iCivID, Images.battleArmy2));
/* 1378 */           nData.add(new MenuElement_HoverElement_Type_BattleRegimentEmpty(Game.player.iCivID, Images.battleArmy2));
/* 1379 */           nData.add(new MenuElement_HoverElement_Type_BattleRegimentEmpty(Game.player.iCivID, Images.battleArmy2));
/* 1380 */           nData.add(new MenuElement_HoverElement_Type_BattleRegimentEmpty(Game.player.iCivID, Images.battleArmy2));
/* 1381 */           nData.add(new MenuElement_HoverElement_Type_BattleRegimentEmpty(Game.player.iCivID, Images.battleArmy2));
/* 1382 */           nData.add(new MenuElement_HoverElement_Type_BattleRegimentEmpty(Game.player.iCivID, Images.battleArmy2));
/* 1383 */           nElements.add(new MenuElement_HoverElement(nData));
/* 1384 */           nData.clear();
/*      */           
/* 1386 */           this.menuElementHover = new MenuElement_Hover(nElements)
/*      */             {
/*      */               public int getMinPosX() {
/* 1389 */                 return InGame_RecruitNavy.HOVER_POSX;
/*      */               }
/*      */             };
/*      */         }
/*      */       };
/*      */   }
/*      */   
/*      */   public static MenuElement getTitleSecondLine(int buttonY, int menuWidth, int textTitleH) {
/* 1397 */     return (MenuElement)new Text_Title_BattleLine(Game.lang.get("Support"), CFG.BUTTON_WIDTH / 4, Images.boxTitleBORDERWIDTH, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2, textTitleH, 2)
/*      */       {
/*      */         public void actionElement() {
/* 1400 */           if ((Game.getCiv(Game.player.iCivID)).iArmyPositionSize > 0) {
/*      */             try {
/* 1402 */               if (Game.menuManager.getVisibleInGame_PopUp() && MenuManager.IN_GAME_POP_UP_MENU_ID == 51) {
/* 1403 */                 Game.menuManager.setVisibleInGame_PopUp(false);
/*      */               } else {
/*      */                 
/* 1406 */                 InGame_Battlefield.armyDivision = Game.getProvince(Game.getCiv(Game.player.iCivID).getArmyPosition(0)).getArmy(Game.getCiv(Game.player.iCivID).getArmyPositionKey(0));
/* 1407 */                 if (InGame_Battlefield.armyDivision != null) {
/* 1408 */                   Game.menuManager.rebuildInGame_Battlefield();
/*      */                 } else {
/* 1410 */                   Game.menuManager.setVisibleInGame_PopUp(false);
/*      */                 } 
/*      */               } 
/* 1413 */             } catch (Exception ex) {
/* 1414 */               CFG.exceptionStack(ex);
/*      */             } 
/*      */           }
/*      */         }
/*      */ 
/*      */         
/*      */         public void buildElementHover() {
/* 1421 */           List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 1422 */           List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */           
/* 1424 */           nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("BattlePosition") + ": ", CFG.FONT_BOLD));
/* 1425 */           nData.add(new MenuElement_HoverElement_Type_TextTitle_BG_Clear(Game.lang.get("Support"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 1426 */           nElements.add(new MenuElement_HoverElement(nData));
/* 1427 */           nData.clear();
/*      */           
/* 1429 */           nData.add(new MenuElement_HoverElement_Type_BattleRegiment(Game.player.iCivID, Images.battleArmy2));
/* 1430 */           nData.add(new MenuElement_HoverElement_Type_BattleRegiment(Game.player.iCivID, Images.battleArmy2));
/* 1431 */           nData.add(new MenuElement_HoverElement_Type_BattleRegiment(Game.player.iCivID, Images.battleArmy2));
/* 1432 */           nData.add(new MenuElement_HoverElement_Type_BattleRegiment(Game.player.iCivID, Images.battleArmy2));
/* 1433 */           nData.add(new MenuElement_HoverElement_Type_BattleRegiment(Game.player.iCivID, Images.battleArmy2));
/* 1434 */           nData.add(new MenuElement_HoverElement_Type_BattleRegiment(Game.player.iCivID, Images.battleArmy2));
/* 1435 */           nData.add(new MenuElement_HoverElement_Type_BattleRegiment(Game.player.iCivID, Images.battleArmy2));
/* 1436 */           nData.add(new MenuElement_HoverElement_Type_BattleRegiment(Game.player.iCivID, Images.battleArmy2));
/* 1437 */           nData.add(new MenuElement_HoverElement_Type_BattleRegiment(Game.player.iCivID, Images.battleArmy2));
/* 1438 */           nData.add(new MenuElement_HoverElement_Type_BattleRegiment(Game.player.iCivID, Images.battleArmy2));
/* 1439 */           nData.add(new MenuElement_HoverElement_Type_BattleRegiment(Game.player.iCivID, Images.battleArmy2));
/* 1440 */           nData.add(new MenuElement_HoverElement_Type_BattleRegiment(Game.player.iCivID, Images.battleArmy2));
/* 1441 */           nElements.add(new MenuElement_HoverElement(nData));
/* 1442 */           nData.clear();
/*      */           
/* 1444 */           nData.add(new MenuElement_HoverElement_Type_BattleRegimentEmpty(Game.player.iCivID, Images.battleArmy1));
/* 1445 */           nData.add(new MenuElement_HoverElement_Type_BattleRegimentEmpty(Game.player.iCivID, Images.battleArmy1));
/* 1446 */           nData.add(new MenuElement_HoverElement_Type_BattleRegimentEmpty(Game.player.iCivID, Images.battleArmy0));
/* 1447 */           nData.add(new MenuElement_HoverElement_Type_BattleRegimentEmpty(Game.player.iCivID, Images.battleArmy0));
/* 1448 */           nData.add(new MenuElement_HoverElement_Type_BattleRegimentEmpty(Game.player.iCivID, Images.battleArmy0));
/* 1449 */           nData.add(new MenuElement_HoverElement_Type_BattleRegimentEmpty(Game.player.iCivID, Images.battleArmy0));
/* 1450 */           nData.add(new MenuElement_HoverElement_Type_BattleRegimentEmpty(Game.player.iCivID, Images.battleArmy0));
/* 1451 */           nData.add(new MenuElement_HoverElement_Type_BattleRegimentEmpty(Game.player.iCivID, Images.battleArmy0));
/* 1452 */           nData.add(new MenuElement_HoverElement_Type_BattleRegimentEmpty(Game.player.iCivID, Images.battleArmy0));
/* 1453 */           nData.add(new MenuElement_HoverElement_Type_BattleRegimentEmpty(Game.player.iCivID, Images.battleArmy0));
/* 1454 */           nData.add(new MenuElement_HoverElement_Type_BattleRegimentEmpty(Game.player.iCivID, Images.battleArmy1));
/* 1455 */           nData.add(new MenuElement_HoverElement_Type_BattleRegimentEmpty(Game.player.iCivID, Images.battleArmy1));
/* 1456 */           nElements.add(new MenuElement_HoverElement(nData));
/* 1457 */           nData.clear();
/*      */           
/* 1459 */           nData.add(new MenuElement_HoverElement_Type_Line());
/* 1460 */           nElements.add(new MenuElement_HoverElement(nData));
/* 1461 */           nData.clear();
/*      */           
/* 1463 */           nData.add(new MenuElement_HoverElement_Type_BattleRegimentEmpty(Game.player.iCivID, Images.battleArmy1));
/* 1464 */           nData.add(new MenuElement_HoverElement_Type_BattleRegimentEmpty(Game.player.iCivID, Images.battleArmy1));
/* 1465 */           nData.add(new MenuElement_HoverElement_Type_BattleRegimentEmpty(Game.player.iCivID, Images.battleArmy0));
/* 1466 */           nData.add(new MenuElement_HoverElement_Type_BattleRegimentEmpty(Game.player.iCivID, Images.battleArmy0));
/* 1467 */           nData.add(new MenuElement_HoverElement_Type_BattleRegimentEmpty(Game.player.iCivID, Images.battleArmy0));
/* 1468 */           nData.add(new MenuElement_HoverElement_Type_BattleRegimentEmpty(Game.player.iCivID, Images.battleArmy0));
/* 1469 */           nData.add(new MenuElement_HoverElement_Type_BattleRegimentEmpty(Game.player.iCivID, Images.battleArmy0));
/* 1470 */           nData.add(new MenuElement_HoverElement_Type_BattleRegimentEmpty(Game.player.iCivID, Images.battleArmy0));
/* 1471 */           nData.add(new MenuElement_HoverElement_Type_BattleRegimentEmpty(Game.player.iCivID, Images.battleArmy0));
/* 1472 */           nData.add(new MenuElement_HoverElement_Type_BattleRegimentEmpty(Game.player.iCivID, Images.battleArmy0));
/* 1473 */           nData.add(new MenuElement_HoverElement_Type_BattleRegimentEmpty(Game.player.iCivID, Images.battleArmy1));
/* 1474 */           nData.add(new MenuElement_HoverElement_Type_BattleRegimentEmpty(Game.player.iCivID, Images.battleArmy1));
/* 1475 */           nElements.add(new MenuElement_HoverElement(nData));
/* 1476 */           nData.clear();
/*      */           
/* 1478 */           nData.add(new MenuElement_HoverElement_Type_BattleRegiment(Game.player.iCivID, Images.battleArmy2));
/* 1479 */           nData.add(new MenuElement_HoverElement_Type_BattleRegiment(Game.player.iCivID, Images.battleArmy2));
/* 1480 */           nData.add(new MenuElement_HoverElement_Type_BattleRegiment(Game.player.iCivID, Images.battleArmy2));
/* 1481 */           nData.add(new MenuElement_HoverElement_Type_BattleRegiment(Game.player.iCivID, Images.battleArmy2));
/* 1482 */           nData.add(new MenuElement_HoverElement_Type_BattleRegiment(Game.player.iCivID, Images.battleArmy2));
/* 1483 */           nData.add(new MenuElement_HoverElement_Type_BattleRegiment(Game.player.iCivID, Images.battleArmy2));
/* 1484 */           nData.add(new MenuElement_HoverElement_Type_BattleRegiment(Game.player.iCivID, Images.battleArmy2));
/* 1485 */           nData.add(new MenuElement_HoverElement_Type_BattleRegiment(Game.player.iCivID, Images.battleArmy2));
/* 1486 */           nData.add(new MenuElement_HoverElement_Type_BattleRegiment(Game.player.iCivID, Images.battleArmy2));
/* 1487 */           nData.add(new MenuElement_HoverElement_Type_BattleRegiment(Game.player.iCivID, Images.battleArmy2));
/* 1488 */           nData.add(new MenuElement_HoverElement_Type_BattleRegiment(Game.player.iCivID, Images.battleArmy2));
/* 1489 */           nData.add(new MenuElement_HoverElement_Type_BattleRegiment(Game.player.iCivID, Images.battleArmy2));
/* 1490 */           nElements.add(new MenuElement_HoverElement(nData));
/* 1491 */           nData.clear();
/*      */           
/* 1493 */           this.menuElementHover = new MenuElement_Hover(nElements)
/*      */             {
/*      */               public int getMinPosX() {
/* 1496 */                 return InGame_RecruitNavy.HOVER_POSX;
/*      */               }
/*      */             };
/*      */         }
/*      */       };
/*      */   }
/*      */   
/*      */   public static List<MenuElement> getRecruitMenuElements(int buttonY, int menuWidth, int paddingLeft, int buttonYPadding, int textTitleH) {
/* 1504 */     List<MenuElement> menuElements = new ArrayList<>();
/*      */     
/* 1506 */     menuElements.add(getTitleFirstLine(buttonY, menuWidth, textTitleH));
/* 1507 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/* 1508 */     InGame_RecruitSameType.firstLineUnits = menuElements.size() - 1;
/*      */     
/* 1510 */     int tempAdded = 0;
/*      */     int i;
/* 1512 */     for (i = 0; i < NavalArmyManager.iUnitsTypesSize; i++) {
/* 1513 */       for (int j = 0; j < ((Integer)NavalArmyManager.lArmySize.get(i)).intValue(); j++) {
/* 1514 */         if (((NavalArmyManager.Data_UnitTypes)NavalArmyManager.lUnitsTypes.get(i)).Line == 0 && !((NavalArmyManager.Data_Army)((ArrayList)NavalArmyManager.lArmy.get(i)).get(j)).isSettler && 
/* 1515 */           NavalArmyManager.shouldDisplayUnitForCiv(Game.player.iCivID, i, j)) {
/* 1516 */           tempAdded++;
/*      */           
/* 1518 */           menuElements.add(new ButtonNavalUnit3_3(i, j, paddingLeft, buttonY, menuWidth - paddingLeft * 2, true, true)
/*      */               {
/*      */                 public void actionElement() {
/* 1521 */                   super.actionElement();
/*      */                   
/* 1523 */                   if (Game.mapModes.iActiveMapModeID != Game.mapModes.MODE_RECRUIT_ARMY) {
/* 1524 */                     Game.gameActiveProvince.resetLastActiveProvince();
/* 1525 */                     Game.setActiveProvinceID(-1);
/* 1526 */                     Game.menuManager.setVisibleInGame_ProvinceInfo(false);
/*      */                     
/* 1528 */                     Game.armyRecruit = new ArmyRecruit(0, NavalArmyManager.getArmyManagerUnitTypeID(getValue1()), getValue2(), getRecruitTargetKey());
/* 1529 */                     Game.armyRecruit.cost = NavalArmyManager.getRecruitmentCost(Game.player.iCivID, -1, getValue1(), getValue2());
/* 1530 */                     Game.mapModes.setActiveViewID(Game.mapModes.MODE_RECRUIT_ARMY);
/*      */                   
/*      */                   }
/* 1533 */                   else if (Game.armyRecruit.unitID == getValue1() && Game.armyRecruit.armyID == getValue2()) {
/* 1534 */                     Game.mapModes.setActiveViewID(Game.mapModes.MODE_DEFAULT);
/*      */                   } else {
/*      */                     
/* 1537 */                     Game.gameActiveProvince.resetLastActiveProvince();
/* 1538 */                     Game.setActiveProvinceID(-1);
/* 1539 */                     Game.menuManager.setVisibleInGame_ProvinceInfo(false);
/*      */                     
/* 1541 */                     Game.armyRecruit = new ArmyRecruit(0, NavalArmyManager.getArmyManagerUnitTypeID(getValue1()), getValue2(), getRecruitTargetKey());
/* 1542 */                     Game.armyRecruit.cost = NavalArmyManager.getRecruitmentCost(Game.player.iCivID, -1, getValue1(), getValue2());
/*      */                   } 
/*      */                 }
/*      */               });
/*      */           
/* 1547 */           buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*      */         } 
/*      */       } 
/*      */     } 
/*      */ 
/*      */     
/* 1553 */     if (tempAdded == 0) {
/* 1554 */       menuElements.add(new Text_StaticBG(Game.lang.get("None"), CFG.FONT_REGULAR, -1, paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.BUTTON_HEIGHT2));
/* 1555 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */     } 
/* 1557 */     tempAdded = 0;
/*      */     
/* 1559 */     menuElements.add(getTitleFirstLineSide(buttonY, menuWidth, textTitleH));
/* 1560 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/* 1561 */     InGame_RecruitSameType.flankLineElemID = menuElements.size() - 1;
/*      */     
/* 1563 */     for (i = 0; i < NavalArmyManager.iUnitsTypesSize; i++) {
/* 1564 */       for (int j = 0; j < ((Integer)NavalArmyManager.lArmySize.get(i)).intValue(); j++) {
/* 1565 */         if (((NavalArmyManager.Data_UnitTypes)NavalArmyManager.lUnitsTypes.get(i)).Line == 1 && !((NavalArmyManager.Data_Army)((ArrayList)NavalArmyManager.lArmy.get(i)).get(j)).isSettler && 
/* 1566 */           NavalArmyManager.shouldDisplayUnitForCiv(Game.player.iCivID, i, j)) {
/* 1567 */           tempAdded++;
/*      */           
/* 1569 */           menuElements.add(new ButtonNavalUnit3_3(i, j, paddingLeft, buttonY, menuWidth - paddingLeft * 2, true, true)
/*      */               {
/*      */                 public void actionElement() {
/* 1572 */                   super.actionElement();
/*      */                   
/* 1574 */                   if (Game.mapModes.iActiveMapModeID != Game.mapModes.MODE_RECRUIT_ARMY) {
/* 1575 */                     Game.gameActiveProvince.resetLastActiveProvince();
/* 1576 */                     Game.setActiveProvinceID(-1);
/* 1577 */                     Game.menuManager.setVisibleInGame_ProvinceInfo(false);
/*      */                     
/* 1579 */                     Game.armyRecruit = new ArmyRecruit(0, NavalArmyManager.getArmyManagerUnitTypeID(getValue1()), getValue2(), getRecruitTargetKey());
/* 1580 */                     Game.armyRecruit.cost = NavalArmyManager.getRecruitmentCost(Game.player.iCivID, -1, getValue1(), getValue2());
/* 1581 */                     Game.mapModes.setActiveViewID(Game.mapModes.MODE_RECRUIT_ARMY);
/*      */                   
/*      */                   }
/* 1584 */                   else if (Game.armyRecruit.unitID == getValue1() && Game.armyRecruit.armyID == getValue2()) {
/* 1585 */                     Game.mapModes.setActiveViewID(Game.mapModes.MODE_DEFAULT);
/*      */                   } else {
/*      */                     
/* 1588 */                     Game.gameActiveProvince.resetLastActiveProvince();
/* 1589 */                     Game.setActiveProvinceID(-1);
/* 1590 */                     Game.menuManager.setVisibleInGame_ProvinceInfo(false);
/*      */                     
/* 1592 */                     Game.armyRecruit = new ArmyRecruit(0, NavalArmyManager.getArmyManagerUnitTypeID(getValue1()), getValue2(), getRecruitTargetKey());
/* 1593 */                     Game.armyRecruit.cost = NavalArmyManager.getRecruitmentCost(Game.player.iCivID, -1, getValue1(), getValue2());
/*      */                   } 
/*      */                 }
/*      */               });
/*      */           
/* 1598 */           buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*      */         } 
/*      */       } 
/*      */     } 
/*      */ 
/*      */     
/* 1604 */     if (tempAdded == 0) {
/* 1605 */       menuElements.add(new Text_StaticBG(Game.lang.get("None"), CFG.FONT_REGULAR, -1, paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.BUTTON_HEIGHT2));
/* 1606 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */     } 
/* 1608 */     tempAdded = 0;
/*      */     
/* 1610 */     menuElements.add(getTitleSecondLine(buttonY, menuWidth, textTitleH));
/* 1611 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/* 1612 */     InGame_RecruitSameType.supportLineElemID = menuElements.size() - 1;
/*      */     
/* 1614 */     for (i = 0; i < NavalArmyManager.iUnitsTypesSize; i++) {
/* 1615 */       for (int j = 0; j < ((Integer)NavalArmyManager.lArmySize.get(i)).intValue(); j++) {
/* 1616 */         if (((NavalArmyManager.Data_UnitTypes)NavalArmyManager.lUnitsTypes.get(i)).Line > 1 && !((NavalArmyManager.Data_Army)((ArrayList)NavalArmyManager.lArmy.get(i)).get(j)).isSettler && 
/* 1617 */           NavalArmyManager.shouldDisplayUnitForCiv(Game.player.iCivID, i, j)) {
/* 1618 */           tempAdded++;
/*      */           
/* 1620 */           menuElements.add(new ButtonNavalUnit3_3(i, j, paddingLeft, buttonY, menuWidth - paddingLeft * 2, true, true)
/*      */               {
/*      */                 public void actionElement() {
/* 1623 */                   super.actionElement();
/*      */                   
/* 1625 */                   if (Game.mapModes.iActiveMapModeID != Game.mapModes.MODE_RECRUIT_ARMY) {
/* 1626 */                     Game.gameActiveProvince.resetLastActiveProvince();
/* 1627 */                     Game.setActiveProvinceID(-1);
/* 1628 */                     Game.menuManager.setVisibleInGame_ProvinceInfo(false);
/*      */                     
/* 1630 */                     Game.armyRecruit = new ArmyRecruit(0, NavalArmyManager.getArmyManagerUnitTypeID(getValue1()), getValue2(), getRecruitTargetKey());
/* 1631 */                     Game.armyRecruit.cost = NavalArmyManager.getRecruitmentCost(Game.player.iCivID, -1, getValue1(), getValue2());
/* 1632 */                     Game.mapModes.setActiveViewID(Game.mapModes.MODE_RECRUIT_ARMY);
/*      */                   
/*      */                   }
/* 1635 */                   else if (Game.armyRecruit.unitID == getValue1() && Game.armyRecruit.armyID == getValue2()) {
/* 1636 */                     Game.mapModes.setActiveViewID(Game.mapModes.MODE_DEFAULT);
/*      */                   } else {
/*      */                     
/* 1639 */                     Game.gameActiveProvince.resetLastActiveProvince();
/* 1640 */                     Game.setActiveProvinceID(-1);
/* 1641 */                     Game.menuManager.setVisibleInGame_ProvinceInfo(false);
/*      */                     
/* 1643 */                     Game.armyRecruit = new ArmyRecruit(0, NavalArmyManager.getArmyManagerUnitTypeID(getValue1()), getValue2(), getRecruitTargetKey());
/* 1644 */                     Game.armyRecruit.cost = NavalArmyManager.getRecruitmentCost(Game.player.iCivID, -1, getValue1(), getValue2());
/*      */                   } 
/*      */                 }
/*      */               });
/*      */           
/* 1649 */           buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*      */         } 
/*      */       } 
/*      */     } 
/*      */ 
/*      */     
/* 1655 */     if (tempAdded == 0) {
/* 1656 */       menuElements.add(new Text_StaticBG(Game.lang.get("None"), CFG.FONT_REGULAR, -1, paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.BUTTON_HEIGHT2));
/* 1657 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */     } 
/* 1659 */     tempAdded = 0;
/*      */ 
/*      */     
/* 1662 */     menuElements.add(new Text_TitleBlue(Game.lang.get("Settlers"), CFG.BUTTON_WIDTH / 4, Images.boxTitleBORDERWIDTH, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2, textTitleH)
/*      */         {
/*      */           public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*      */ 
/*      */           
/*      */           public void buildElementHover() {
/* 1668 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 1669 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */             
/* 1671 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Settlers"), CFG.FONT_BOLD));
/* 1672 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle(Images.population, CFG.PADDING, 0));
/* 1673 */             nElements.add(new MenuElement_HoverElement(nData));
/* 1674 */             nData.clear();
/*      */             
/* 1676 */             this.menuElementHover = new MenuElement_Hover(nElements)
/*      */               {
/*      */                 public int getMinPosX() {
/* 1679 */                   return InGame_RecruitNavy.HOVER_POSX;
/*      */                 }
/*      */               };
/*      */           }
/*      */         });
/* 1684 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*      */     
/* 1686 */     for (i = 0; i < NavalArmyManager.iUnitsTypesSize; i++) {
/* 1687 */       for (int j = 0; j < ((Integer)NavalArmyManager.lArmySize.get(i)).intValue(); j++) {
/* 1688 */         if (((NavalArmyManager.Data_Army)((ArrayList)NavalArmyManager.lArmy.get(i)).get(j)).isSettler && 
/* 1689 */           NavalArmyManager.shouldDisplayUnitForCiv(Game.player.iCivID, i, j)) {
/* 1690 */           tempAdded++;
/*      */           
/* 1692 */           menuElements.add(new ButtonNavalUnit3_3(i, j, paddingLeft, buttonY, menuWidth - paddingLeft * 2, true, true)
/*      */               {
/*      */                 public void actionElement() {
/* 1695 */                   super.actionElement();
/*      */                   
/* 1697 */                   if (Game.mapModes.iActiveMapModeID != Game.mapModes.MODE_RECRUIT_ARMY) {
/* 1698 */                     Game.gameActiveProvince.resetLastActiveProvince();
/* 1699 */                     Game.setActiveProvinceID(-1);
/* 1700 */                     Game.menuManager.setVisibleInGame_ProvinceInfo(false);
/*      */                     
/* 1702 */                     Game.armyRecruit = new ArmyRecruit(0, NavalArmyManager.getArmyManagerUnitTypeID(getValue1()), getValue2(), getRecruitTargetKey());
/* 1703 */                     Game.armyRecruit.cost = NavalArmyManager.getRecruitmentCost(Game.player.iCivID, -1, getValue1(), getValue2());
/* 1704 */                     Game.mapModes.setActiveViewID(Game.mapModes.MODE_RECRUIT_ARMY);
/*      */                   
/*      */                   }
/* 1707 */                   else if (Game.armyRecruit.unitID == getValue1() && Game.armyRecruit.armyID == getValue2()) {
/* 1708 */                     Game.mapModes.setActiveViewID(Game.mapModes.MODE_DEFAULT);
/*      */                   } else {
/*      */                     
/* 1711 */                     Game.gameActiveProvince.resetLastActiveProvince();
/* 1712 */                     Game.setActiveProvinceID(-1);
/* 1713 */                     Game.menuManager.setVisibleInGame_ProvinceInfo(false);
/*      */                     
/* 1715 */                     Game.armyRecruit = new ArmyRecruit(0, NavalArmyManager.getArmyManagerUnitTypeID(getValue1()), getValue2(), getRecruitTargetKey());
/* 1716 */                     Game.armyRecruit.cost = NavalArmyManager.getRecruitmentCost(Game.player.iCivID, -1, getValue1(), getValue2());
/*      */                   } 
/*      */                 }
/*      */               });
/*      */           
/* 1721 */           buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*      */         } 
/*      */       } 
/*      */     } 
/*      */ 
/*      */     
/* 1727 */     if (tempAdded == 0) {
/* 1728 */       menuElements.add(new Text_StaticBG(Game.lang.get("None"), CFG.FONT_REGULAR, -1, paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.BUTTON_HEIGHT2));
/* 1729 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */     } 
/* 1731 */     tempAdded = 0;
/*      */ 
/*      */     
/* 1734 */     if (GameValues.inGame.SHOW_OBSOLETE_UNITS) {
/* 1735 */       if (GameValues.army.CAN_RECRUIT_OBSOLETE_UNITS) {
/* 1736 */         menuElements.add(new Text_TitleBlue(Game.lang.get("Obsolete"), CFG.BUTTON_WIDTH / 4, Images.boxTitleBORDERWIDTH, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2, textTitleH)
/*      */             {
/*      */               public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*      */ 
/*      */               
/*      */               public void buildElementHover() {
/* 1742 */                 List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 1743 */                 List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */                 
/* 1745 */                 nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Obsolete"), CFG.FONT_BOLD));
/* 1746 */                 nData.add(new MenuElement_HoverElement_Type_ImageTitle(Game_Calendar.IMG_MANPOWER, CFG.PADDING, 0));
/* 1747 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 1748 */                 nData.clear();
/*      */                 
/* 1750 */                 this.menuElementHover = new MenuElement_Hover(nElements)
/*      */                   {
/*      */                     public int getMinPosX() {
/* 1753 */                       return InGame_RecruitNavy.HOVER_POSX;
/*      */                     }
/*      */                   };
/*      */               }
/*      */             });
/*      */       } else {
/*      */         
/* 1760 */         menuElements.add(new Text_Title(Game.lang.get("Obsolete"), CFG.BUTTON_WIDTH / 4, Images.boxTitleBORDERWIDTH, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2, textTitleH)
/*      */             {
/*      */               public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*      */ 
/*      */               
/*      */               public void buildElementHover() {
/* 1766 */                 List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 1767 */                 List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */                 
/* 1769 */                 nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Obsolete"), CFG.FONT_BOLD));
/* 1770 */                 nData.add(new MenuElement_HoverElement_Type_ImageTitle(Game_Calendar.IMG_MANPOWER, CFG.PADDING, 0));
/* 1771 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 1772 */                 nData.clear();
/*      */                 
/* 1774 */                 this.menuElementHover = new MenuElement_Hover(nElements)
/*      */                   {
/*      */                     public int getMinPosX() {
/* 1777 */                       return InGame_RecruitNavy.HOVER_POSX;
/*      */                     }
/*      */                   };
/*      */               }
/*      */             });
/*      */       } 
/*      */       
/* 1784 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*      */       
/* 1786 */       for (int o = 0; o < 3; o++) {
/* 1787 */         for (int j = 0; j < NavalArmyManager.iUnitsTypesSize; j++) {
/* 1788 */           for (int k = 0; k < ((Integer)NavalArmyManager.lArmySize.get(j)).intValue(); k++) {
/* 1789 */             if (((NavalArmyManager.Data_UnitTypes)NavalArmyManager.lUnitsTypes.get(j)).Line == o && 
/* 1790 */               NavalArmyManager.isUnitResearchedForCiv(Game.player.iCivID, j, k) && !NavalArmyManager.isUnitBestForCiv(Game.player.iCivID, j, k)) {
/* 1791 */               tempAdded++;
/*      */               
/* 1793 */               menuElements.add(new ButtonNavalUnit3_3(j, k, paddingLeft, buttonY, menuWidth - paddingLeft * 2, true, true)
/*      */                   {
/*      */                     public void actionElement() {
/* 1796 */                       super.actionElement();
/*      */                       
/* 1798 */                       if (GameValues.army.CAN_RECRUIT_OBSOLETE_UNITS) {
/* 1799 */                         if (Game.mapModes.iActiveMapModeID != Game.mapModes.MODE_RECRUIT_ARMY) {
/* 1800 */                           Game.gameActiveProvince.resetLastActiveProvince();
/* 1801 */                           Game.setActiveProvinceID(-1);
/* 1802 */                           Game.menuManager.setVisibleInGame_ProvinceInfo(false);
/*      */                           
/* 1804 */                           Game.armyRecruit = new ArmyRecruit(0, NavalArmyManager.getArmyManagerUnitTypeID(getValue1()), getValue2(), getRecruitTargetKey());
/* 1805 */                           Game.armyRecruit.cost = NavalArmyManager.getRecruitmentCost(Game.player.iCivID, -1, getValue1(), getValue2());
/* 1806 */                           Game.mapModes.setActiveViewID(Game.mapModes.MODE_RECRUIT_ARMY);
/*      */                         
/*      */                         }
/* 1809 */                         else if (Game.armyRecruit.unitID == getValue1() && Game.armyRecruit.armyID == getValue2()) {
/* 1810 */                           Game.mapModes.setActiveViewID(Game.mapModes.MODE_DEFAULT);
/*      */                         } else {
/*      */                           
/* 1813 */                           Game.gameActiveProvince.resetLastActiveProvince();
/* 1814 */                           Game.setActiveProvinceID(-1);
/* 1815 */                           Game.menuManager.setVisibleInGame_ProvinceInfo(false);
/*      */                           
/* 1817 */                           Game.armyRecruit = new ArmyRecruit(0, NavalArmyManager.getArmyManagerUnitTypeID(getValue1()), getValue2(), getRecruitTargetKey());
/* 1818 */                           Game.armyRecruit.cost = NavalArmyManager.getRecruitmentCost(Game.player.iCivID, -1, getValue1(), getValue2());
/*      */                         } 
/*      */                       }
/*      */                     }
/*      */                   });
/*      */               
/* 1824 */               buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*      */             } 
/*      */           } 
/*      */         } 
/*      */       } 
/*      */ 
/*      */       
/* 1831 */       if (tempAdded == 0) {
/* 1832 */         menuElements.add(new Text_StaticBG(Game.lang.get("None"), CFG.FONT_REGULAR, -1, paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.BUTTON_HEIGHT2));
/* 1833 */         buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */       } 
/* 1835 */       tempAdded = 0;
/*      */     } 
/*      */     
/* 1838 */     return menuElements;
/*      */   }
/*      */   
/*      */   public static void actionCreateNewArmy() {
/* 1842 */     if (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_RECRUIT_ARMY) {
/* 1843 */       Game.mapModes.setActiveViewID(Game.mapModes.MODE_DEFAULT);
/*      */     }
/* 1845 */     aoc.kingdoms.lukasz.league.navy.LeagueNavyRecruitBridge.showNewArmyMenu();
/*      */   }
/*      */   
/*      */   public static void actionGenerals() {
/* 1849 */     Game.menuManager.setVisibleInGame_RecruitArmy(false);
/*      */     
/* 1851 */     InGame_Generals.assignProvinceID = -1;
/* 1852 */     InGame_Generals.assignArmyKey = "";
/*      */     
/* 1854 */     Game.menuManager.rebuildInGame_Generals();
/* 1855 */     Game.menuManager.setVisibleInGame_Generals(true);
/*      */     
/* 1857 */     InGame_Generals.backButton = false;
/*      */   }
/*      */   
/*      */   public static void actionArmies() {
/* 1861 */     if (Game.menuManager.getVisibleInGame_Armies()) {
/* 1862 */       Game.menuManager.setVisibleInGame_Armies(false);
/*      */     } else {
/*      */       
/* 1865 */       Game.menuManager.rebuildInGame_Armies(false, false);
/* 1866 */       Game.menuManager.setVisibleInGame_Armies(true);
/*      */       
/* 1868 */       Game.menuManager.setVisibleInGame_RecruitArmy(false);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static void actionMercenaries() {
/* 1873 */     if (Game.menuManager.getVisibleInGame_Armies()) {
/* 1874 */       Game.menuManager.setVisibleInGame_Armies(false);
/*      */     } else {
/*      */       
/* 1877 */       Game.menuManager.rebuildInGame_Mercenaries();
/* 1878 */       Game.menuManager.setVisibleInGame_Armies(true);
/*      */       
/* 1880 */       Game.menuManager.setVisibleInGame_RecruitArmy(false);
/*      */     } 
/*      */   }
/*      */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusInGame\RecruitArmy\InGame_RecruitNavy.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */
