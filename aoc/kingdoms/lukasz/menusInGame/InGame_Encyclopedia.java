/*      */ package aoc.kingdoms.lukasz.menusInGame;
/*      */ 
/*      */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*      */ import aoc.kingdoms.lukasz.jakowski.Game;
/*      */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*      */ import aoc.kingdoms.lukasz.jakowski.Game_Ages;
/*      */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*      */ import aoc.kingdoms.lukasz.jakowski.Keyboard;
/*      */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*      */ import aoc.kingdoms.lukasz.jakowski.SoundsManager;
/*      */ import aoc.kingdoms.lukasz.map.civilization.CivilizationRanking;
/*      */ import aoc.kingdoms.lukasz.menu.Colors;
/*      */ import aoc.kingdoms.lukasz.menu.Menu;
/*      */ import aoc.kingdoms.lukasz.menu.MenuManager;
/*      */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitle;
/*      */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitleIMG;
/*      */ import aoc.kingdoms.lukasz.menu_element.Empty;
/*      */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*      */ import aoc.kingdoms.lukasz.menu_element.Status;
/*      */ import aoc.kingdoms.lukasz.menu_element.button.ButtonStatsRectIMG;
/*      */ import aoc.kingdoms.lukasz.menu_element.button.ButtonStatsRectIMG_Active_Click;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTemporaryLoad;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle_BG;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG;
/*      */ import aoc.kingdoms.lukasz.menu_element.textStatic.TextIcon2_Horizontal;
/*      */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_Desc;
/*      */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG_Write;
/*      */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_Title_v2;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Battle.InGame_Battlefield;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Court.InGame_CourtOptions2;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Goods.InGame_Goods;
/*      */ import aoc.kingdoms.lukasz.menusInGame.RecruitArmy.InGame_RecruitArmy;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Technology.InGame_TechnologyChoose;
/*      */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*      */ import aoc.kingdoms.lukasz.textures.Images;
/*      */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*      */ import java.util.ArrayList;
/*      */ import java.util.List;
/*      */ 
/*      */ 
/*      */ public class InGame_Encyclopedia
/*      */   extends Menu
/*      */ {
/*      */   protected static final int ANIMATION_TIME = 60;
/*   48 */   public static long lTime = 0L;
/*      */   
/*   50 */   public static String sSearch = "";
/*      */   
/*      */   public InGame_Encyclopedia() {
/*   53 */     List<MenuElement> menuElements = new ArrayList<>();
/*      */     
/*   55 */     int paddingLeft = Images.boxTitleBORDERWIDTH + CFG.PADDING;
/*      */     
/*   57 */     int menuWidth = ImageManager.getImage(Images.insideTop500).getWidth();
/*      */     
/*   59 */     int menuX = InGame_CourtOptions2.getOtherMenuPosX_2();
/*   60 */     int menuY = ImageManager.getImage(Images.topStats).getHeight() + Renderer.boxBGExtraY + CFG.PADDING + ImageManager.getImage(Images.title1Red).getHeight();
/*      */     
/*   62 */     int buttonYPadding = CFG.PADDING * 2;
/*   63 */     int buttonX = paddingLeft;
/*   64 */     int buttonY = CFG.PADDING;
/*      */     
/*   66 */     int tTitleH = CFG.TEXT_HEIGHT + CFG.PADDING * 6;
/*   67 */     int tTitleH_Inner = CFG.TEXT_HEIGHT + CFG.PADDING * 4;
/*      */     
/*   69 */     int tMaxInconWidth = ImageManager.getImage(Images.gold).getWidth();
/*      */     
/*   71 */     if (Game.menuManager.getInGame()) {
/*   72 */       menuElements.add(new Text_StaticBG_Write(Game.lang.get("Search") + ": ", CFG.FONT_REGULAR_SMALL, CFG.PADDING * 2, paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.BUTTON_HEIGHT2)
/*      */           {
/*      */             public String getTextToDraw() {
/*   75 */               return InGame_Encyclopedia.sSearch + Keyboard.getKeyboardVerticalLine();
/*      */             }
/*      */ 
/*      */             
/*      */             public void actionElement() {
/*   80 */               Game.keyboard.showKeyboard(Keyboard.KeyboardActionType.SEARCH_ENCYCLOPEDIA, InGame_Encyclopedia.sSearch);
/*      */             }
/*      */           });
/*   83 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */     } else {
/*      */       
/*   86 */       sSearch = "";
/*      */     } 
/*      */     
/*   89 */     boolean showAll = (sSearch.length() == 0);
/*   90 */     String innerSearch = sSearch.toLowerCase();
/*      */     
/*   92 */     if (showAll || searchTexts(innerSearch, new String[] { "ArmyComposition", "ArmyComposition0", "SecondLine1", "SecondLine2", "SecondLine3" })) {
/*   93 */       menuElements.add(new Text_Title_v2(Game.lang.get("Armies"), CFG.FONT_BOLD, CFG.BUTTON_WIDTH / 4, Images.boxTitleBORDERWIDTH, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2, tTitleH));
/*   94 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*   95 */       menuElements.add(new ButtonStatsRectIMG(Game.lang.get("ArmyComposition"), Game_Calendar.IMG_MANPOWER, paddingLeft, buttonY, menuWidth - paddingLeft * 2, tTitleH_Inner, tMaxInconWidth, CFG.FONT_BOLD)
/*      */           {
/*      */             public void buildElementHover() {
/*   98 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*   99 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */               
/*  101 */               nData.add(new MenuElement_HoverElement_Type_ImageTemporaryLoad("ui/tutorial/armyComposition.png"));
/*  102 */               nElements.add(new MenuElement_HoverElement(nData));
/*  103 */               nData.clear();
/*      */               
/*  105 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*      */             }
/*      */ 
/*      */             
/*      */             public void actionElement() {
/*  110 */               if ((Game.getCiv(Game.player.iCivID)).iArmyPositionSize > 0) {
/*      */                 try {
/*  112 */                   if (Game.menuManager.getVisibleInGame_PopUp() && MenuManager.IN_GAME_POP_UP_MENU_ID == 51) {
/*  113 */                     Game.menuManager.setVisibleInGame_PopUp(false);
/*      */                   } else {
/*      */                     
/*  116 */                     InGame_Battlefield.armyDivision = Game.getProvince(Game.getCiv(Game.player.iCivID).getArmyPosition(0)).getArmy(Game.getCiv(Game.player.iCivID).getArmyPositionKey(0));
/*  117 */                     if (InGame_Battlefield.armyDivision != null) {
/*  118 */                       Game.menuManager.rebuildInGame_Battlefield();
/*      */                     } else {
/*  120 */                       Game.menuManager.setVisibleInGame_PopUp(false);
/*      */                     } 
/*      */                   } 
/*  123 */                 } catch (Exception ex) {
/*  124 */                   CFG.exceptionStack(ex);
/*      */                 } 
/*      */               }
/*      */             }
/*      */           });
/*  129 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight();
/*      */       
/*  131 */       menuElements.add(new Text_Desc(Game.lang.get("ArmyComposition0"), paddingLeft, buttonY, menuWidth - paddingLeft * 2)
/*      */           {
/*      */             public void buildElementHover() {
/*  134 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  135 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */               
/*  137 */               nData.add(new MenuElement_HoverElement_Type_ImageTemporaryLoad("ui/tutorial/armyComposition.png"));
/*  138 */               nElements.add(new MenuElement_HoverElement(nData));
/*  139 */               nData.clear();
/*      */               
/*  141 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*      */             }
/*      */           });
/*  144 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight();
/*  145 */       menuElements.add(new Text_Desc(Game.lang.get("SecondLine1"), paddingLeft, buttonY, menuWidth - paddingLeft * 2));
/*  146 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight();
/*  147 */       menuElements.add(new Text_Desc(Game.lang.get("SecondLine2"), paddingLeft, buttonY, menuWidth - paddingLeft * 2));
/*  148 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight();
/*  149 */       menuElements.add(new Text_Desc(Game.lang.get("SecondLine3"), paddingLeft, buttonY, menuWidth - paddingLeft * 2));
/*  150 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */       
/*  152 */       int textTitleH = Math.max(ImageManager.getImage(Images.battleArmy0).getHeight() * 2 + CFG.PADDING * 3, CFG.TEXT_HEIGHT + CFG.PADDING * 6);
/*  153 */       menuElements.add(InGame_RecruitArmy.getTitleFirstLine(buttonY, menuWidth, textTitleH));
/*  154 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */       
/*  156 */       menuElements.add(InGame_RecruitArmy.getTitleFirstLineSide(buttonY, menuWidth, textTitleH));
/*  157 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */       
/*  159 */       menuElements.add(InGame_RecruitArmy.getTitleSecondLine(buttonY, menuWidth, textTitleH));
/*  160 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */     } 
/*      */     
/*  163 */     if (showAll || searchTexts(innerSearch, new String[] { "Manpower", "Manpower0", "Manpower1", "Manpower2", "Manpower3" })) {
/*  164 */       menuElements.add(new Text_Title_v2(Game.lang.get("Manpower"), CFG.FONT_BOLD, CFG.BUTTON_WIDTH / 4, Images.boxTitleBORDERWIDTH, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2, tTitleH)
/*      */           {
/*      */             public void buildElementHover() {
/*  167 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  168 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */               
/*  170 */               nData.add(new MenuElement_HoverElement_Type_ImageTemporaryLoad("ui/tutorial/manpower.png"));
/*  171 */               nElements.add(new MenuElement_HoverElement(nData));
/*  172 */               nData.clear();
/*      */               
/*  174 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*      */             }
/*      */           });
/*  177 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */       
/*  179 */       menuElements.add(new ButtonStatsRectIMG(Game.lang.get("Manpower"), Game_Calendar.IMG_MANPOWER, paddingLeft, buttonY, menuWidth - paddingLeft * 2, tTitleH_Inner, tMaxInconWidth, CFG.FONT_BOLD)
/*      */           {
/*      */             public void buildElementHover() {
/*  182 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  183 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */               
/*  185 */               nData.add(new MenuElement_HoverElement_Type_ImageTemporaryLoad("ui/tutorial/manpower.png"));
/*  186 */               nElements.add(new MenuElement_HoverElement(nData));
/*  187 */               nData.clear();
/*      */               
/*  189 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*      */             }
/*      */ 
/*      */             
/*      */             public void actionElement() {
/*  194 */               InGame.action3();
/*      */             }
/*      */           });
/*  197 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight();
/*      */ 
/*      */       
/*  200 */       menuElements.add(new Text_Desc(Game.lang.get("Manpower0"), paddingLeft, buttonY, menuWidth - paddingLeft * 2));
/*  201 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight();
/*  202 */       menuElements.add(new Text_Desc(Game.lang.get("Manpower1"), paddingLeft, buttonY, menuWidth - paddingLeft * 2));
/*  203 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight();
/*  204 */       menuElements.add(new Text_Desc(Game.lang.get("Manpower2"), paddingLeft, buttonY, menuWidth - paddingLeft * 2));
/*  205 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight();
/*  206 */       menuElements.add(new Text_Desc(Game.lang.get("Manpower3"), paddingLeft, buttonY, menuWidth - paddingLeft * 2));
/*  207 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight();
/*  208 */       menuElements.add(new Text_Desc(Game.lang.get("Manpower") + ": 0% -> 100%: " + Game.lang.get("MonthsX", (int)GameValues.manpower.MANPOWER_FULL_RECOVERY_MONTHS), paddingLeft, buttonY, menuWidth - paddingLeft * 2));
/*  209 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */     } 
/*      */     
/*  212 */     if (showAll || searchTexts(innerSearch, new String[] { "ReinforceArmyCost", "ReinforceCostEncy" })) {
/*  213 */       menuElements.add(new ButtonStatsRectIMG(Game.lang.get("ReinforceArmyCost"), Game_Calendar.IMG_MANPOWER_UP, paddingLeft, buttonY, menuWidth - paddingLeft * 2, tTitleH_Inner, tMaxInconWidth, CFG.FONT_BOLD));
/*  214 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight();
/*      */       
/*  216 */       menuElements.add(new Text_Desc(Game.lang.get("ReinforceCostEncy") + " " + CFG.getPrecision2(GameValues.army.REINFORCE_ARMY_COST_MODIFIER * 100.0F, 1) + "%", paddingLeft, buttonY, menuWidth - paddingLeft * 2));
/*  217 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */     } 
/*      */     
/*  220 */     if (showAll || searchTexts(innerSearch, new String[] { "ProvinceContribution", "ProvinceContribution0" })) {
/*  221 */       menuElements.add(new ButtonStatsRectIMG(Game.lang.get("ProvinceContribution"), Images.provinces, paddingLeft, buttonY, menuWidth - paddingLeft * 2, tTitleH_Inner, tMaxInconWidth, CFG.FONT_BOLD)
/*      */           {
/*      */             public void buildElementHover() {
/*  224 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  225 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */               
/*  227 */               nData.add(new MenuElement_HoverElement_Type_ImageTemporaryLoad("ui/tutorial/manpowerProvince.png"));
/*  228 */               nElements.add(new MenuElement_HoverElement(nData));
/*  229 */               nData.clear();
/*      */               
/*  231 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*      */             }
/*      */           });
/*  234 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight();
/*      */       
/*  236 */       menuElements.add(new Text_Desc(Game.lang.get("ProvinceContribution0"), paddingLeft, buttonY, menuWidth - paddingLeft * 2));
/*  237 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */     } 
/*      */     
/*  240 */     if (showAll || searchTexts(innerSearch, new String[] { "IncreasingMaximumManpower", "IncreasingMaximumManpower0", "IncreasingMaximumManpower1", "TipForBestResultsIncreaseManpowerInProvincesWithHighestGrowthRateOfPopulation" })) {
/*  241 */       menuElements.add(new ButtonStatsRectIMG(Game.lang.get("IncreasingMaximumManpower"), Game_Calendar.IMG_MANPOWER, paddingLeft, buttonY, menuWidth - paddingLeft * 2, tTitleH_Inner, tMaxInconWidth, CFG.FONT_BOLD)
/*      */           {
/*      */             public void buildElementHover() {
/*  244 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  245 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */               
/*  247 */               nData.add(new MenuElement_HoverElement_Type_ImageTemporaryLoad("ui/tutorial/manpowerProvince.png"));
/*  248 */               nElements.add(new MenuElement_HoverElement(nData));
/*  249 */               nData.clear();
/*      */               
/*  251 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*      */             }
/*      */           });
/*  254 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight();
/*      */       
/*  256 */       menuElements.add(new Text_Desc(Game.lang.get("IncreasingMaximumManpower0"), paddingLeft, buttonY, menuWidth - paddingLeft * 2)
/*      */           {
/*      */             public void buildElementHover() {
/*  259 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  260 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */               
/*  262 */               nData.add(new MenuElement_HoverElement_Type_ImageTemporaryLoad("ui/tutorial/manpowerBuildings.png"));
/*  263 */               nElements.add(new MenuElement_HoverElement(nData));
/*  264 */               nData.clear();
/*      */               
/*  266 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*      */             }
/*      */           });
/*  269 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight();
/*  270 */       menuElements.add(new Text_Desc(Game.lang.get("IncreasingMaximumManpower1"), paddingLeft, buttonY, menuWidth - paddingLeft * 2)
/*      */           {
/*      */             public void buildElementHover() {
/*  273 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  274 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */               
/*  276 */               nData.add(new MenuElement_HoverElement_Type_ImageTemporaryLoad("ui/tutorial/manpowerProvince.png"));
/*  277 */               nElements.add(new MenuElement_HoverElement(nData));
/*  278 */               nData.clear();
/*      */               
/*  280 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*      */             }
/*      */           });
/*  283 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight();
/*      */       
/*  285 */       menuElements.add(new Text_Desc(Game.lang.get("TipForBestResultsIncreaseManpowerInProvincesWithHighestGrowthRateOfPopulation"), paddingLeft, buttonY, menuWidth - paddingLeft * 2)
/*      */           {
/*      */             public void buildElementHover() {
/*  288 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  289 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */               
/*  291 */               nData.add(new MenuElement_HoverElement_Type_ImageTemporaryLoad("ui/tutorial/manpowerProvince.png"));
/*  292 */               nElements.add(new MenuElement_HoverElement(nData));
/*  293 */               nData.clear();
/*      */               
/*  295 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*      */             }
/*      */           });
/*  298 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */     } 
/*      */     
/*  301 */     if (showAll || searchTexts(innerSearch, new String[] { "RegimentsLimit", "RegimnetsLimit0", "WhenTheMaximumRegimentLimitIsReachedArmyRecruitmentCostIncreasesBy", "Regiments3" })) {
/*  302 */       menuElements.add(new Text_Title_v2(Game.lang.get("RegimentsLimit"), CFG.FONT_BOLD, CFG.BUTTON_WIDTH / 4, Images.boxTitleBORDERWIDTH, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2, tTitleH)
/*      */           {
/*      */             public void buildElementHover() {
/*  305 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  306 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */               
/*  308 */               nData.add(new MenuElement_HoverElement_Type_ImageTemporaryLoad("ui/tutorial/regimentsLimit.png"));
/*  309 */               nElements.add(new MenuElement_HoverElement(nData));
/*  310 */               nData.clear();
/*      */               
/*  312 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*      */             }
/*      */           });
/*  315 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */       
/*  317 */       menuElements.add(new ButtonStatsRectIMG(Game.lang.get("RegimentsLimit"), Images.regimentsLimit, paddingLeft, buttonY, menuWidth - paddingLeft * 2, tTitleH_Inner, tMaxInconWidth, CFG.FONT_BOLD)
/*      */           {
/*      */             public void buildElementHover() {
/*  320 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  321 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */               
/*  323 */               nData.add(new MenuElement_HoverElement_Type_ImageTemporaryLoad("ui/tutorial/regimentsLimit.png"));
/*  324 */               nElements.add(new MenuElement_HoverElement(nData));
/*  325 */               nData.clear();
/*      */               
/*  327 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*      */             }
/*      */ 
/*      */             
/*      */             public void actionElement() {
/*  332 */               InGame.action3();
/*      */             }
/*      */           });
/*  335 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight();
/*      */       
/*  337 */       menuElements.add(new Text_Desc(Game.lang.get("RegimnetsLimit0"), paddingLeft, buttonY, menuWidth - paddingLeft * 2));
/*  338 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight();
/*  339 */       menuElements.add(new Text_Desc(" = " + ((Game_Ages.Data_Ages)Game.gameAges.lAges.get(Game_Calendar.CURRENT_AGEID)).REGIMENTS_LIMIT_BASE_VALUE + " + " + Game.lang.get("LocalManpower") + " * " + CFG.getPrecision2(GameValues.army.REGIMENTS_LIMIT_MANPOWER_LEVEL, 100) + " + " + Game.lang.get("CivilizationBonuses"), paddingLeft, buttonY, menuWidth - paddingLeft * 2));
/*  340 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight();
/*      */       
/*  342 */       menuElements.add(new Text_Desc(Game.lang.get("WhenTheMaximumRegimentLimitIsReachedArmyRecruitmentCostIncreasesBy") + ": " + CFG.getPrecision2(GameValues.army.REGIMENTS_LIMIT_RECRUIT_COST_OVER * 100.0F, 10) + "%", paddingLeft, buttonY, menuWidth - paddingLeft * 2));
/*  343 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight();
/*      */       
/*  345 */       menuElements.add(new Text_Desc(Game.lang.get("Regiments3"), paddingLeft, buttonY, menuWidth - paddingLeft * 2));
/*  346 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight();
/*      */       
/*  348 */       menuElements.add(new Text_Desc(Game.lang.get("Regiments") + " > " + Game.lang.get("RegimentsLimit") + " = " + Game.lang.get("ArmyMaintenance") + " * (" + Game.lang.get("Regiments") + " / " + Game.lang.get("RegimentsLimit") + ")%", paddingLeft, buttonY, menuWidth - paddingLeft * 2));
/*  349 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */     } 
/*      */ 
/*      */     
/*  353 */     if (showAll || searchTexts(innerSearch, new String[] { "Battles", "DeploymentPhase", "DeploymentPhase0", "DeploymentPhase1", "DeploymentPhase2" })) {
/*  354 */       menuElements.add(new Text_Title_v2(Game.lang.get("Battles"), CFG.FONT_BOLD, CFG.BUTTON_WIDTH / 4, Images.boxTitleBORDERWIDTH, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2, tTitleH)
/*      */           {
/*      */             public void buildElementHover() {
/*  357 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  358 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */               
/*  360 */               nData.add(new MenuElement_HoverElement_Type_ImageTemporaryLoad("ui/tutorial/battle.png"));
/*  361 */               nElements.add(new MenuElement_HoverElement(nData));
/*  362 */               nData.clear();
/*      */               
/*  364 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*      */             }
/*      */           });
/*  367 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */       
/*  369 */       menuElements.add(new ButtonStatsRectIMG(Game.lang.get("DeploymentPhase"), Game_Calendar.IMG_MANPOWER, paddingLeft, buttonY, menuWidth - paddingLeft * 2, tTitleH_Inner, tMaxInconWidth, CFG.FONT_BOLD)
/*      */           {
/*      */             public void buildElementHover() {
/*  372 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  373 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */               
/*  375 */               nData.add(new MenuElement_HoverElement_Type_ImageTemporaryLoad("ui/tutorial/battle.png"));
/*  376 */               nElements.add(new MenuElement_HoverElement(nData));
/*  377 */               nData.clear();
/*      */               
/*  379 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*      */             }
/*      */           });
/*  382 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight();
/*      */       
/*  384 */       menuElements.add(new Text_Desc(Game.lang.get("DeploymentPhase0"), paddingLeft, buttonY, menuWidth - paddingLeft * 2)
/*      */           {
/*      */             public void buildElementHover() {
/*  387 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  388 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */               
/*  390 */               nData.add(new MenuElement_HoverElement_Type_ImageTemporaryLoad("ui/tutorial/battle.png"));
/*  391 */               nElements.add(new MenuElement_HoverElement(nData));
/*  392 */               nData.clear();
/*      */               
/*  394 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*      */             }
/*      */           });
/*  397 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight();
/*  398 */       menuElements.add(new Text_Desc(Game.lang.get("DeploymentPhase1"), paddingLeft, buttonY, menuWidth - paddingLeft * 2)
/*      */           {
/*      */             public void buildElementHover() {
/*  401 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  402 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */               
/*  404 */               nData.add(new MenuElement_HoverElement_Type_ImageTemporaryLoad("ui/tutorial/battleLines.png"));
/*  405 */               nElements.add(new MenuElement_HoverElement(nData));
/*  406 */               nData.clear();
/*      */               
/*  408 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*      */             }
/*      */           });
/*  411 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */       
/*  413 */       int textTitleH = Math.max(ImageManager.getImage(Images.battleArmy0).getHeight() * 2 + CFG.PADDING * 3, CFG.TEXT_HEIGHT + CFG.PADDING * 6);
/*  414 */       menuElements.add(InGame_RecruitArmy.getTitleFirstLine(buttonY, menuWidth, textTitleH));
/*  415 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */       
/*  417 */       menuElements.add(InGame_RecruitArmy.getTitleFirstLineSide(buttonY, menuWidth, textTitleH));
/*  418 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */       
/*  420 */       menuElements.add(InGame_RecruitArmy.getTitleSecondLine(buttonY, menuWidth, textTitleH));
/*  421 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */       
/*  423 */       menuElements.add(new Text_Desc(Game.lang.get("DeploymentPhase2"), paddingLeft, buttonY, menuWidth - paddingLeft * 2)
/*      */           {
/*      */             public void buildElementHover() {
/*  426 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  427 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */               
/*  429 */               nData.add(new MenuElement_HoverElement_Type_ImageTemporaryLoad("ui/tutorial/battleWidth.png"));
/*  430 */               nElements.add(new MenuElement_HoverElement(nData));
/*  431 */               nData.clear();
/*      */               
/*  433 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*      */             }
/*      */           });
/*  436 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */     } 
/*      */ 
/*      */     
/*  440 */     if (showAll || searchTexts(innerSearch, new String[] { "RoleOfGenerals", "RoleOfGenerals0", "RoleOfGenerals1" })) {
/*  441 */       menuElements.add(new ButtonStatsRectIMG(Game.lang.get("RoleOfGenerals"), Images.general, paddingLeft, buttonY, menuWidth - paddingLeft * 2, tTitleH_Inner, tMaxInconWidth, CFG.FONT_BOLD)
/*      */           {
/*      */             public void buildElementHover() {
/*  444 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  445 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */               
/*  447 */               nData.add(new MenuElement_HoverElement_Type_ImageTemporaryLoad("ui/tutorial/generals.png"));
/*  448 */               nElements.add(new MenuElement_HoverElement(nData));
/*  449 */               nData.clear();
/*      */               
/*  451 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*      */             }
/*      */           });
/*  454 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight();
/*      */       
/*  456 */       menuElements.add(new Text_Desc(Game.lang.get("RoleOfGenerals0"), paddingLeft, buttonY, menuWidth - paddingLeft * 2)
/*      */           {
/*      */             public void buildElementHover() {
/*  459 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  460 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */               
/*  462 */               nData.add(new MenuElement_HoverElement_Type_ImageTemporaryLoad("ui/tutorial/generalStats.png"));
/*  463 */               nElements.add(new MenuElement_HoverElement(nData));
/*  464 */               nData.clear();
/*      */               
/*  466 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*      */             }
/*      */           });
/*  469 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight();
/*  470 */       menuElements.add(new Text_Desc(Game.lang.get("RoleOfGenerals1"), paddingLeft, buttonY, menuWidth - paddingLeft * 2)
/*      */           {
/*      */             public void buildElementHover() {
/*  473 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  474 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */               
/*  476 */               nData.add(new MenuElement_HoverElement_Type_ImageTemporaryLoad("ui/tutorial/generalStats.png"));
/*  477 */               nElements.add(new MenuElement_HoverElement(nData));
/*  478 */               nData.clear();
/*      */               
/*  480 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*      */             }
/*      */           });
/*  483 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */     } 
/*      */     
/*  486 */     if (showAll || searchTexts(innerSearch, new String[] { "Generals", "CombatExperience", "CombatExperienceDesc" })) {
/*  487 */       menuElements.add(new ButtonStatsRectIMG(Game.lang.get("Generals") + ": " + Game.lang.get("CombatExperience"), Images.general, paddingLeft, buttonY, menuWidth - paddingLeft * 2, tTitleH_Inner, tMaxInconWidth, CFG.FONT_BOLD)
/*      */           {
/*      */             public void buildElementHover() {
/*  490 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  491 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */               
/*  493 */               nData.add(new MenuElement_HoverElement_Type_ImageTemporaryLoad("ui/tutorial/generalStats.png"));
/*  494 */               nElements.add(new MenuElement_HoverElement(nData));
/*  495 */               nData.clear();
/*      */               
/*  497 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*      */             }
/*      */           });
/*  500 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight();
/*      */       
/*  502 */       menuElements.add(new Text_Desc(Game.lang.get("CombatExperienceDesc"), paddingLeft, buttonY, menuWidth - paddingLeft * 2));
/*  503 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */     } 
/*      */     
/*  506 */     if (showAll || searchTexts(innerSearch, new String[] { "BattlePhase", "BattlePhase0", "BattlePhase1", "BattlePhase2" })) {
/*  507 */       menuElements.add(new ButtonStatsRectIMG(Game.lang.get("BattlePhase"), Images.battle, paddingLeft, buttonY, menuWidth - paddingLeft * 2, tTitleH_Inner, tMaxInconWidth, CFG.FONT_BOLD)
/*      */           {
/*      */             public void buildElementHover() {
/*  510 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  511 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */               
/*  513 */               nData.add(new MenuElement_HoverElement_Type_ImageTemporaryLoad("ui/tutorial/siegeEnd.png"));
/*  514 */               nElements.add(new MenuElement_HoverElement(nData));
/*  515 */               nData.clear();
/*      */               
/*  517 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*      */             }
/*      */           });
/*  520 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight();
/*      */       
/*  522 */       menuElements.add(new Text_Desc(Game.lang.get("BattlePhase0"), paddingLeft, buttonY, menuWidth - paddingLeft * 2)
/*      */           {
/*      */             public void buildElementHover() {
/*  525 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  526 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */               
/*  528 */               nData.add(new MenuElement_HoverElement_Type_ImageTemporaryLoad("ui/tutorial/battleFirstLine.png"));
/*  529 */               nElements.add(new MenuElement_HoverElement(nData));
/*  530 */               nData.clear();
/*      */               
/*  532 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*      */             }
/*      */           });
/*  535 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight();
/*  536 */       menuElements.add(new Text_Desc(Game.lang.get("BattlePhase1"), paddingLeft, buttonY, menuWidth - paddingLeft * 2)
/*      */           {
/*      */             public void buildElementHover() {
/*  539 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  540 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */               
/*  542 */               nData.add(new MenuElement_HoverElement_Type_ImageTemporaryLoad("ui/tutorial/battleSecondLine.png"));
/*  543 */               nElements.add(new MenuElement_HoverElement(nData));
/*  544 */               nData.clear();
/*      */               
/*  546 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*      */             }
/*      */           });
/*  549 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight();
/*  550 */       menuElements.add(new Text_Desc(Game.lang.get("BattlePhase2"), paddingLeft, buttonY, menuWidth - paddingLeft * 2)
/*      */           {
/*      */             public void buildElementHover() {
/*  553 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  554 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */               
/*  556 */               nData.add(new MenuElement_HoverElement_Type_ImageTemporaryLoad("ui/tutorial/battleCombat.png"));
/*  557 */               nElements.add(new MenuElement_HoverElement(nData));
/*  558 */               nData.clear();
/*      */               
/*  560 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*      */             }
/*      */           });
/*  563 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */     } 
/*      */ 
/*      */ 
/*      */     
/*  568 */     if (showAll || searchTexts(innerSearch, new String[] { "MoraleAndRetreatMechanics", "MoraleAndRetreatMechanics0", "MoraleAndRetreatMechanics1" })) {
/*  569 */       menuElements.add(new ButtonStatsRectIMG(Game.lang.get("MoraleAndRetreatMechanics"), Images.morale, paddingLeft, buttonY, menuWidth - paddingLeft * 2, tTitleH_Inner, tMaxInconWidth, CFG.FONT_BOLD)
/*      */           {
/*      */             public void buildElementHover() {
/*  572 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  573 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */               
/*  575 */               nData.add(new MenuElement_HoverElement_Type_ImageTemporaryLoad("ui/tutorial/morale.png"));
/*  576 */               nElements.add(new MenuElement_HoverElement(nData));
/*  577 */               nData.clear();
/*      */               
/*  579 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*      */             }
/*      */           });
/*  582 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight();
/*      */       
/*  584 */       menuElements.add(new Text_Desc(Game.lang.get("MoraleAndRetreatMechanics0"), paddingLeft, buttonY, menuWidth - paddingLeft * 2)
/*      */           {
/*      */             public void buildElementHover() {
/*  587 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  588 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */               
/*  590 */               nData.add(new MenuElement_HoverElement_Type_ImageTemporaryLoad("ui/tutorial/morale.png"));
/*  591 */               nElements.add(new MenuElement_HoverElement(nData));
/*  592 */               nData.clear();
/*      */               
/*  594 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*      */             }
/*      */           });
/*  597 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight();
/*  598 */       menuElements.add(new Text_Desc(Game.lang.get("MoraleAndRetreatMechanics1"), paddingLeft, buttonY, menuWidth - paddingLeft * 2)
/*      */           {
/*      */             public void buildElementHover() {
/*  601 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  602 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */               
/*  604 */               nData.add(new MenuElement_HoverElement_Type_ImageTemporaryLoad("ui/tutorial/battleRetreat.png"));
/*  605 */               nElements.add(new MenuElement_HoverElement(nData));
/*  606 */               nData.clear();
/*      */               
/*  608 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*      */             }
/*      */           });
/*  611 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */     } 
/*      */ 
/*      */     
/*  615 */     if (showAll || searchTexts(innerSearch, new String[] { "Discipline", "DisciplineSignifiesOrganizationAndCoordinationOfTheArmyInBattleIncreasingUnitsAttack" })) {
/*  616 */       menuElements.add(new ButtonStatsRectIMG(Game.lang.get("Discipline"), Images.discipline, paddingLeft, buttonY, menuWidth - paddingLeft * 2, tTitleH_Inner, tMaxInconWidth, CFG.FONT_BOLD)
/*      */           {
/*      */             public void buildElementHover() {
/*  619 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  620 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */               
/*  622 */               nData.add(new MenuElement_HoverElement_Type_ImageTemporaryLoad("ui/tutorial/discipline.png"));
/*  623 */               nElements.add(new MenuElement_HoverElement(nData));
/*  624 */               nData.clear();
/*      */               
/*  626 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*      */             }
/*      */           });
/*  629 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight();
/*      */       
/*  631 */       menuElements.add(new Text_Desc(Game.lang.get("DisciplineSignifiesOrganizationAndCoordinationOfTheArmyInBattleIncreasingUnitsAttack"), paddingLeft, buttonY, menuWidth - paddingLeft * 2)
/*      */           {
/*      */             public void buildElementHover() {
/*  634 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  635 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */               
/*  637 */               nData.add(new MenuElement_HoverElement_Type_ImageTemporaryLoad("ui/tutorial/discipline.png"));
/*  638 */               nElements.add(new MenuElement_HoverElement(nData));
/*  639 */               nData.clear();
/*      */               
/*  641 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*      */             }
/*      */           });
/*  644 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */     } 
/*      */ 
/*      */     
/*  648 */     if (showAll || searchTexts(innerSearch, new String[] { "DestructionOrSurvival", "DestructionOrSurvival0" })) {
/*  649 */       menuElements.add(new ButtonStatsRectIMG(Game.lang.get("DestructionOrSurvival"), Images.skull, paddingLeft, buttonY, menuWidth - paddingLeft * 2, tTitleH_Inner, tMaxInconWidth, CFG.FONT_BOLD)
/*      */           {
/*      */             public void buildElementHover() {
/*  652 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  653 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */               
/*  655 */               nData.add(new MenuElement_HoverElement_Type_ImageTemporaryLoad("ui/tutorial/battleRetreat.png"));
/*  656 */               nElements.add(new MenuElement_HoverElement(nData));
/*  657 */               nData.clear();
/*      */               
/*  659 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*      */             }
/*      */           });
/*  662 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight();
/*      */       
/*  664 */       menuElements.add(new Text_Desc(Game.lang.get("DestructionOrSurvival0", GameValues.battle.BATTLE_ARMY_DESTROYED_ROUND_ID), paddingLeft, buttonY, menuWidth - paddingLeft * 2));
/*  665 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */     } 
/*      */     
/*  668 */     if (showAll || searchTexts(innerSearch, new String[] { "War", "ToDeclareWarTheRelationsBetweenCivilizationsMustBeBelowX", "WithAWarScoreOfXTheWinningSideCanProposeAWhitePeace", "WithAWarScoreOfXTheWinningSideCanMakeDemands", "EachMonthTheWinningSideGainsXOfTheTickingWarScoreBasedOnTheCurrentOverallWarScoreFromBattlesAndOccupiedProvinces", "AWhitePeaceWillBeAutomaticallySignedIfThereIsNoActivityForACertainPeriodAndTheWarscoreRemainsLow" })) {
/*  669 */       menuElements.add(new Text_Title_v2(Game.lang.get("Wars"), CFG.FONT_BOLD, CFG.BUTTON_WIDTH / 4, Images.boxTitleBORDERWIDTH, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2, tTitleH));
/*  670 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */       
/*  672 */       menuElements.add(new ButtonStatsRectIMG(Game.lang.get("War"), Images.war, paddingLeft, buttonY, menuWidth - paddingLeft * 2, tTitleH_Inner, tMaxInconWidth, CFG.FONT_BOLD));
/*  673 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight();
/*      */       
/*  675 */       menuElements.add(new Text_Desc(Game.lang.get("ToDeclareWarTheRelationsBetweenCivilizationsMustBeBelowX", GameValues.war.RELATIONS_TO_DECLARE_WAR), paddingLeft, buttonY, menuWidth - paddingLeft * 2));
/*  676 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight();
/*      */       
/*  678 */       menuElements.add(new Text_Desc(Game.lang.get("WithAWarScoreOfXTheWinningSideCanProposeAWhitePeace", CFG.getPrecision2(GameValues.peace.WAR_WHITE_PEACE_MIN_WAR_SCORE, 100) + "%"), paddingLeft, buttonY, menuWidth - paddingLeft * 2));
/*  679 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight();
/*      */       
/*  681 */       menuElements.add(new Text_Desc(Game.lang.get("WithAWarScoreOfXTheWinningSideCanMakeDemands", CFG.getPrecision2(GameValues.peace.WAR_MAKE_DEMANDS_MIN_WAR_SCORE, 100) + "%"), paddingLeft, buttonY, menuWidth - paddingLeft * 2));
/*  682 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight();
/*      */       
/*  684 */       menuElements.add(new Text_Desc(Game.lang.get("EachMonthTheWinningSideGainsXOfTheTickingWarScoreBasedOnTheCurrentOverallWarScoreFromBattlesAndOccupiedProvinces", "X"), paddingLeft, buttonY, menuWidth - paddingLeft * 2));
/*  685 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight();
/*      */       
/*  687 */       menuElements.add(new Text_Desc(Game.lang.get("AWhitePeaceWillBeAutomaticallySignedIfThereIsNoActivityForACertainPeriodAndTheWarscoreRemainsLow"), paddingLeft, buttonY, menuWidth - paddingLeft * 2));
/*  688 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight();
/*      */     } 
/*      */     
/*  691 */     if (showAll || searchTexts(innerSearch, new String[] { "PeaceTreaty", "PeaceNegotiations", "PeaceAnnex", "PeaceDemands", "WithAWarScoreOfXTheWinningSideCanMakeDemands", "WithAWarScoreOfXTheWinningSideCanProposeAWhitePeace" })) {
/*  692 */       menuElements.add(new Text_Title_v2(Game.lang.get("PeaceNegotiations"), CFG.FONT_BOLD, CFG.BUTTON_WIDTH / 4, Images.boxTitleBORDERWIDTH, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2, tTitleH));
/*  693 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */       
/*  695 */       menuElements.add(new ButtonStatsRectIMG(Game.lang.get("PeaceTreaty"), Images.peace, paddingLeft, buttonY, menuWidth - paddingLeft * 2, tTitleH_Inner, tMaxInconWidth, CFG.FONT_BOLD));
/*  696 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight();
/*      */       
/*  698 */       menuElements.add(new Text_Desc(Game.lang.get("WithAWarScoreOfXTheWinningSideCanMakeDemands", CFG.getPrecision2(GameValues.peace.WAR_MAKE_DEMANDS_MIN_WAR_SCORE, 100) + "%"), paddingLeft, buttonY, menuWidth - paddingLeft * 2));
/*  699 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight();
/*      */       
/*  701 */       menuElements.add(new Text_Desc(Game.lang.get("WithAWarScoreOfXTheWinningSideCanProposeAWhitePeace", CFG.getPrecision2(GameValues.peace.WAR_WHITE_PEACE_MIN_WAR_SCORE, 100) + "%"), paddingLeft, buttonY, menuWidth - paddingLeft * 2));
/*  702 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight();
/*      */       
/*  704 */       menuElements.add(new Text_Desc(Game.lang.get("PeaceDemands"), paddingLeft, buttonY, menuWidth - paddingLeft * 2));
/*  705 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight();
/*      */       
/*  707 */       menuElements.add(new Text_Desc(Game.lang.get("PeaceAnnex"), paddingLeft, buttonY, menuWidth - paddingLeft * 2));
/*  708 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight();
/*      */     } 
/*      */     
/*  711 */     if (showAll || searchTexts(innerSearch, new String[] { "Siege", "SiegeProgress", "DailySiegeProgressIsTheSumOfTheSiegeAbilitiesOfAllUnitsInvolvedInTheSiege", "TheSiegeEndsWhenTheProgressReachesTheProvincesDefense", "AfterASuccessfulSiegeAllNeighboringProvincesWithoutDefensiveBuildingsWillBeOccupied", "MinimumArmyRequiredToSiegeProvinceX" })) {
/*  712 */       menuElements.add(new Text_Title_v2(Game.lang.get("Siege"), CFG.FONT_BOLD, CFG.BUTTON_WIDTH / 4, Images.boxTitleBORDERWIDTH, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2, tTitleH)
/*      */           {
/*      */             public void buildElementHover() {
/*  715 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  716 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */               
/*  718 */               nData.add(new MenuElement_HoverElement_Type_ImageTemporaryLoad("ui/tutorial/siege.png"));
/*  719 */               nElements.add(new MenuElement_HoverElement(nData));
/*  720 */               nData.clear();
/*      */               
/*  722 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*      */             }
/*      */           });
/*  725 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */       
/*  727 */       menuElements.add(new ButtonStatsRectIMG(Game.lang.get("SiegeProgress"), Images.siege, paddingLeft, buttonY, menuWidth - paddingLeft * 2, tTitleH_Inner, tMaxInconWidth, CFG.FONT_BOLD)
/*      */           {
/*      */             public void buildElementHover() {
/*  730 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  731 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */               
/*  733 */               nData.add(new MenuElement_HoverElement_Type_ImageTemporaryLoad("ui/tutorial/siege.png"));
/*  734 */               nElements.add(new MenuElement_HoverElement(nData));
/*  735 */               nData.clear();
/*      */               
/*  737 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*      */             }
/*      */           });
/*  740 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight();
/*      */       
/*  742 */       menuElements.add(new Text_Desc(Game.lang.get("DailySiegeProgressIsTheSumOfTheSiegeAbilitiesOfAllUnitsInvolvedInTheSiege"), paddingLeft, buttonY, menuWidth - paddingLeft * 2)
/*      */           {
/*      */             public void buildElementHover() {
/*  745 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  746 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */               
/*  748 */               nData.add(new MenuElement_HoverElement_Type_ImageTemporaryLoad("ui/tutorial/siegeSum.png"));
/*  749 */               nElements.add(new MenuElement_HoverElement(nData));
/*  750 */               nData.clear();
/*      */               
/*  752 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*      */             }
/*      */           });
/*  755 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight();
/*  756 */       menuElements.add(new Text_Desc(Game.lang.get("TheSiegeEndsWhenTheProgressReachesTheProvincesDefense"), paddingLeft, buttonY, menuWidth - paddingLeft * 2)
/*      */           {
/*      */             public void buildElementHover() {
/*  759 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  760 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */               
/*  762 */               nData.add(new MenuElement_HoverElement_Type_ImageTemporaryLoad("ui/tutorial/siegeDefense.png"));
/*  763 */               nElements.add(new MenuElement_HoverElement(nData));
/*  764 */               nData.clear();
/*      */               
/*  766 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*      */             }
/*      */           });
/*  769 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight();
/*  770 */       menuElements.add(new Text_Desc(Game.lang.get("AfterASuccessfulSiegeAllNeighboringProvincesWithoutDefensiveBuildingsWillBeOccupied"), paddingLeft, buttonY, menuWidth - paddingLeft * 2)
/*      */           {
/*      */             public void buildElementHover() {
/*  773 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  774 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */               
/*  776 */               nData.add(new MenuElement_HoverElement_Type_ImageTemporaryLoad("ui/tutorial/siegeEnd.png"));
/*  777 */               nElements.add(new MenuElement_HoverElement(nData));
/*  778 */               nData.clear();
/*      */               
/*  780 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*      */             }
/*      */           });
/*  783 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*  784 */       menuElements.add(new Text_Desc(Game.lang.get("MinimumArmyRequiredToSiegeProvinceX", CFG.getPrecision2((GameValues.siege.SIEGE_REGIMENTS_MIN * ((Game_Ages.Data_Ages)Game.gameAges.lAges.get(Game_Calendar.CURRENT_AGEID)).REGIMENT_SIZE), 1)), paddingLeft, buttonY, menuWidth - paddingLeft * 2));
/*  785 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight();
/*      */     } 
/*      */     
/*  788 */     if (showAll || searchTexts(innerSearch, new String[] { "Fogofwar", "FogOfWarYouCanOnlyObserveActionsInYourOwnProvincesThoseOfYourAlliesAndSubjectsDirectlyBorderingProvincesAndWhatYourTroopsUncover" })) {
/*  789 */       menuElements.add(new Text_Title_v2(Game.lang.get("Fogofwar"), CFG.FONT_BOLD, CFG.BUTTON_WIDTH / 4, Images.boxTitleBORDERWIDTH, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2, tTitleH)
/*      */           {
/*      */             public void buildElementHover() {
/*  792 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  793 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */               
/*  795 */               nData.add(new MenuElement_HoverElement_Type_ImageTemporaryLoad("ui/tutorial/fogOfWar.png"));
/*  796 */               nElements.add(new MenuElement_HoverElement(nData));
/*  797 */               nData.clear();
/*      */               
/*  799 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*      */             }
/*      */           });
/*  802 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */       
/*  804 */       menuElements.add(new ButtonStatsRectIMG(Game.lang.get("Fogofwar"), Images.provinces, paddingLeft, buttonY, menuWidth - paddingLeft * 2, tTitleH_Inner, tMaxInconWidth, CFG.FONT_BOLD)
/*      */           {
/*      */             public void buildElementHover() {
/*  807 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  808 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */               
/*  810 */               nData.add(new MenuElement_HoverElement_Type_ImageTemporaryLoad("ui/tutorial/fogOfWar.png"));
/*  811 */               nElements.add(new MenuElement_HoverElement(nData));
/*  812 */               nData.clear();
/*      */               
/*  814 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*      */             }
/*      */           });
/*  817 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight();
/*      */       
/*  819 */       menuElements.add(new Text_Desc(Game.lang.get("FogOfWarYouCanOnlyObserveActionsInYourOwnProvincesThoseOfYourAlliesAndSubjectsDirectlyBorderingProvincesAndWhatYourTroopsUncover"), paddingLeft, buttonY, menuWidth - paddingLeft * 2));
/*  820 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight();
/*      */     } 
/*      */ 
/*      */     
/*  824 */     if (showAll || searchTexts(innerSearch, new String[] { "WarWeariness", "WarWearinessH1", "WarWearinessH2" })) {
/*  825 */       menuElements.add(new Text_Title_v2(Game.lang.get("WarWeariness"), CFG.FONT_BOLD, CFG.BUTTON_WIDTH / 4, Images.boxTitleBORDERWIDTH, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2, tTitleH));
/*  826 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */       
/*  828 */       menuElements.add(new ButtonStatsRectIMG(Game.lang.get("WarWeariness"), Images.weariness, paddingLeft, buttonY, menuWidth - paddingLeft * 2, tTitleH_Inner, tMaxInconWidth, CFG.FONT_BOLD)
/*      */           {
/*      */             public void buildElementHover() {
/*  831 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  832 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */               
/*  834 */               nData.add(new MenuElement_HoverElement_Type_ImageTemporaryLoad("ui/tutorial/warWeariness.png"));
/*  835 */               nElements.add(new MenuElement_HoverElement(nData));
/*  836 */               nData.clear();
/*      */               
/*  838 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*      */             }
/*      */           });
/*  841 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight();
/*      */       
/*  843 */       menuElements.add(new Text_Desc(Game.lang.get("WarWearinessH1"), paddingLeft, buttonY, menuWidth - paddingLeft * 2));
/*  844 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight();
/*      */       
/*  846 */       menuElements.add(new Text_Desc(Game.lang.get("WarWearinessH2"), paddingLeft, buttonY, menuWidth - paddingLeft * 2));
/*  847 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */     } 
/*      */ 
/*      */     
/*  851 */     if (showAll || searchTexts(innerSearch, new String[] { "Diplomacy", "DifferentGovReligion" })) {
/*  852 */       menuElements.add(new Text_Title_v2(Game.lang.get("Diplomacy"), CFG.FONT_BOLD, CFG.BUTTON_WIDTH / 4, Images.boxTitleBORDERWIDTH, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2, tTitleH));
/*  853 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */       
/*  855 */       menuElements.add(new ButtonStatsRectIMG(Game.lang.get("Diplomacy"), Images.diplomacy, paddingLeft, buttonY, menuWidth - paddingLeft * 2, tTitleH_Inner, tMaxInconWidth, CFG.FONT_BOLD));
/*  856 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight();
/*      */       
/*  858 */       menuElements.add(new Text_Desc(Game.lang.get("DifferentGovReligion"), paddingLeft, buttonY, menuWidth - paddingLeft * 2));
/*  859 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight();
/*      */     } 
/*      */     
/*  862 */     if (showAll || searchTexts(innerSearch, new String[] { "CivilizationStability", "CivilizationStabilityReflectsThePercentageOfYourProvincesWithLegitimateClaimsComparedToThoseWithoutAndTakesIntoAccountYourReligiousUnity" })) {
/*  863 */       menuElements.add(new Text_Title_v2(Game.lang.get("CivilizationStability"), CFG.FONT_BOLD, CFG.BUTTON_WIDTH / 4, Images.boxTitleBORDERWIDTH, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2, tTitleH)
/*      */           {
/*      */             public void buildElementHover() {
/*  866 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  867 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */               
/*  869 */               nData.add(new MenuElement_HoverElement_Type_ImageTemporaryLoad("ui/tutorial/civStability.png"));
/*  870 */               nElements.add(new MenuElement_HoverElement(nData));
/*  871 */               nData.clear();
/*      */               
/*  873 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*      */             }
/*      */           });
/*  876 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */       
/*  878 */       menuElements.add(new ButtonStatsRectIMG(Game.lang.get("CivilizationStability"), Images.civStability, paddingLeft, buttonY, menuWidth - paddingLeft * 2, tTitleH_Inner, tMaxInconWidth, CFG.FONT_BOLD)
/*      */           {
/*      */             public void buildElementHover() {
/*  881 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  882 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */               
/*  884 */               nData.add(new MenuElement_HoverElement_Type_ImageTemporaryLoad("ui/tutorial/civStability.png"));
/*  885 */               nElements.add(new MenuElement_HoverElement(nData));
/*  886 */               nData.clear();
/*      */               
/*  888 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*      */             }
/*      */           });
/*  891 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight();
/*      */       
/*  893 */       menuElements.add(new Text_Desc(Game.lang.get("CivilizationStabilityReflectsThePercentageOfYourProvincesWithLegitimateClaimsComparedToThoseWithoutAndTakesIntoAccountYourReligiousUnity"), paddingLeft, buttonY, menuWidth - paddingLeft * 2)
/*      */           {
/*      */             public void buildElementHover() {
/*  896 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  897 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */               
/*  899 */               nData.add(new MenuElement_HoverElement_Type_ImageTemporaryLoad("ui/tutorial/coreReligion.png"));
/*  900 */               nElements.add(new MenuElement_HoverElement(nData));
/*  901 */               nData.clear();
/*      */               
/*  903 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*      */             }
/*      */           });
/*  906 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight();
/*      */     } 
/*      */ 
/*      */     
/*  910 */     if (showAll || searchTexts(innerSearch, new String[] { "Province", "ProvinceMonthlyIncome", "Income0", "Income1" })) {
/*  911 */       menuElements.add(new Text_Title_v2(Game.lang.get("Province"), CFG.FONT_BOLD, CFG.BUTTON_WIDTH / 4, Images.boxTitleBORDERWIDTH, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2, tTitleH)
/*      */           {
/*      */             public void buildElementHover() {
/*  914 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  915 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */               
/*  917 */               nData.add(new MenuElement_HoverElement_Type_ImageTemporaryLoad("ui/tutorial/province.png"));
/*  918 */               nElements.add(new MenuElement_HoverElement(nData));
/*  919 */               nData.clear();
/*      */               
/*  921 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*      */             }
/*      */           });
/*  924 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */       
/*  926 */       menuElements.add(new ButtonStatsRectIMG(Game.lang.get("ProvinceMonthlyIncome"), Images.gold, paddingLeft, buttonY, menuWidth - paddingLeft * 2, tTitleH_Inner, tMaxInconWidth, CFG.FONT_BOLD)
/*      */           {
/*      */             public void buildElementHover() {
/*  929 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  930 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */               
/*  932 */               nData.add(new MenuElement_HoverElement_Type_ImageTemporaryLoad("ui/tutorial/provinceIncome.png"));
/*  933 */               nElements.add(new MenuElement_HoverElement(nData));
/*  934 */               nData.clear();
/*      */               
/*  936 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*      */             }
/*      */           });
/*  939 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight();
/*      */       
/*  941 */       menuElements.add(new Text_Desc(Game.lang.get("Income0"), paddingLeft, buttonY, menuWidth - paddingLeft * 2)
/*      */           {
/*      */             public void buildElementHover() {
/*  944 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  945 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */               
/*  947 */               nData.add(new MenuElement_HoverElement_Type_ImageTemporaryLoad("ui/tutorial/provinceIncome.png"));
/*  948 */               nElements.add(new MenuElement_HoverElement(nData));
/*  949 */               nData.clear();
/*      */               
/*  951 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*      */             }
/*      */           });
/*  954 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight();
/*  955 */       menuElements.add(new Text_Desc(Game.lang.get("Income1"), paddingLeft, buttonY, menuWidth - paddingLeft * 2)
/*      */           {
/*      */             public void buildElementHover() {
/*  958 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  959 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */               
/*  961 */               nData.add(new MenuElement_HoverElement_Type_ImageTemporaryLoad("ui/tutorial/provinceIncomeReduced.png"));
/*  962 */               nElements.add(new MenuElement_HoverElement(nData));
/*  963 */               nData.clear();
/*      */               
/*  965 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*      */             }
/*      */           });
/*  968 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */     } 
/*      */ 
/*      */     
/*  972 */     if (showAll || searchTexts(innerSearch, new String[] { "TaxEfficiency", "TaxEfficiency0" })) {
/*  973 */       menuElements.add(new ButtonStatsRectIMG(Game.lang.get("TaxEfficiency"), Images.tax, paddingLeft, buttonY, menuWidth - paddingLeft * 2, tTitleH_Inner, tMaxInconWidth, CFG.FONT_BOLD)
/*      */           {
/*      */             public void buildElementHover() {
/*  976 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  977 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */               
/*  979 */               nData.add(new MenuElement_HoverElement_Type_ImageTemporaryLoad("ui/tutorial/provinceTax.png"));
/*  980 */               nElements.add(new MenuElement_HoverElement(nData));
/*  981 */               nData.clear();
/*      */               
/*  983 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*      */             }
/*      */           });
/*  986 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight();
/*      */       
/*  988 */       menuElements.add(new Text_Desc(Game.lang.get("TaxEfficiency0"), paddingLeft, buttonY, menuWidth - paddingLeft * 2)
/*      */           {
/*      */             public void buildElementHover() {
/*  991 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  992 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */               
/*  994 */               nData.add(new MenuElement_HoverElement_Type_ImageTemporaryLoad("ui/tutorial/provinceTax.png"));
/*  995 */               nElements.add(new MenuElement_HoverElement(nData));
/*  996 */               nData.clear();
/*      */               
/*  998 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*      */             }
/*      */           });
/* 1001 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */     } 
/*      */     
/* 1004 */     if (showAll || searchTexts(innerSearch, new String[] { "EconomyOfProvince", "Economy0", "Economy1" })) {
/* 1005 */       menuElements.add(new ButtonStatsRectIMG(Game.lang.get("EconomyOfProvince"), Game_Calendar.IMG_ECONOMY, paddingLeft, buttonY, menuWidth - paddingLeft * 2, tTitleH_Inner, tMaxInconWidth, CFG.FONT_BOLD)
/*      */           {
/*      */             public void buildElementHover() {
/* 1008 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 1009 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */               
/* 1011 */               nData.add(new MenuElement_HoverElement_Type_ImageTemporaryLoad("ui/tutorial/provinceEconomy.png"));
/* 1012 */               nElements.add(new MenuElement_HoverElement(nData));
/* 1013 */               nData.clear();
/*      */               
/* 1015 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*      */             }
/*      */           });
/* 1018 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight();
/*      */       
/* 1020 */       menuElements.add(new Text_Desc(Game.lang.get("Economy0"), paddingLeft, buttonY, menuWidth - paddingLeft * 2)
/*      */           {
/*      */             public void buildElementHover() {
/* 1023 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 1024 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */               
/* 1026 */               nData.add(new MenuElement_HoverElement_Type_ImageTemporaryLoad("ui/tutorial/provinceEconomy.png"));
/* 1027 */               nElements.add(new MenuElement_HoverElement(nData));
/* 1028 */               nData.clear();
/*      */               
/* 1030 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*      */             }
/*      */           });
/* 1033 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight();
/* 1034 */       menuElements.add(new Text_Desc(Game.lang.get("Economy1"), paddingLeft, buttonY, menuWidth - paddingLeft * 2)
/*      */           {
/*      */             public void buildElementHover() {
/* 1037 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 1038 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */               
/* 1040 */               nData.add(new MenuElement_HoverElement_Type_ImageTemporaryLoad("ui/tutorial/provinceGrowthRate.png"));
/* 1041 */               nElements.add(new MenuElement_HoverElement(nData));
/* 1042 */               nData.clear();
/*      */               
/* 1044 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*      */             }
/*      */           });
/* 1047 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */     } 
/*      */ 
/*      */     
/* 1051 */     if (showAll || searchTexts(innerSearch, new String[] { "ProducedGoods", "Production0", "Production1", "Production2" })) {
/* 1052 */       menuElements.add(new ButtonStatsRectIMG(Game.lang.get("ProducedGoods"), Images.goods, paddingLeft, buttonY, menuWidth - paddingLeft * 2, tTitleH_Inner, tMaxInconWidth, CFG.FONT_BOLD)
/*      */           {
/*      */             public void buildElementHover() {
/* 1055 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 1056 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */               
/* 1058 */               nData.add(new MenuElement_HoverElement_Type_ImageTemporaryLoad("ui/tutorial/provinceResource.png"));
/* 1059 */               nElements.add(new MenuElement_HoverElement(nData));
/* 1060 */               nData.clear();
/*      */               
/* 1062 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*      */             }
/*      */           });
/* 1065 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight();
/*      */       
/* 1067 */       menuElements.add(new Text_Desc(Game.lang.get("Production0"), paddingLeft, buttonY, menuWidth - paddingLeft * 2)
/*      */           {
/*      */             public void buildElementHover() {
/* 1070 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 1071 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */               
/* 1073 */               nData.add(new MenuElement_HoverElement_Type_ImageTemporaryLoad("ui/tutorial/provinceResource.png"));
/* 1074 */               nElements.add(new MenuElement_HoverElement(nData));
/* 1075 */               nData.clear();
/*      */               
/* 1077 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*      */             }
/*      */           });
/* 1080 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight();
/* 1081 */       menuElements.add(new Text_Desc(Game.lang.get("Production1"), paddingLeft, buttonY, menuWidth - paddingLeft * 2)
/*      */           {
/*      */             public void buildElementHover() {
/* 1084 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 1085 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */               
/* 1087 */               nData.add(new MenuElement_HoverElement_Type_ImageTemporaryLoad("ui/tutorial/provinceProduction.png"));
/* 1088 */               nElements.add(new MenuElement_HoverElement(nData));
/* 1089 */               nData.clear();
/*      */               
/* 1091 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*      */             }
/*      */           });
/* 1094 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight();
/* 1095 */       menuElements.add(new Text_Desc(Game.lang.get("Production2"), paddingLeft, buttonY, menuWidth - paddingLeft * 2)
/*      */           {
/*      */             public void buildElementHover() {
/* 1098 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 1099 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */               
/* 1101 */               nData.add(new MenuElement_HoverElement_Type_ImageTemporaryLoad("ui/tutorial/largestGoods.png"));
/* 1102 */               nElements.add(new MenuElement_HoverElement(nData));
/* 1103 */               nData.clear();
/*      */               
/* 1105 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*      */             }
/*      */ 
/*      */             
/*      */             public void actionElement() {
/* 1110 */               Game.menuManager.rebuildInGame_Goods();
/* 1111 */               Game.menuManager.setVisibleInGame_Goods(true);
/* 1112 */               InGame_Goods.lTime = 0L;
/*      */             }
/*      */           });
/* 1115 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */     } 
/*      */     
/* 1118 */     if (showAll || searchTexts(innerSearch, new String[] { "Population", "Population0", "ThePopulationWillSlowlyAssimilateIfTheCivilizationHasACore" })) {
/* 1119 */       menuElements.add(new ButtonStatsRectIMG(Game.lang.get("Population"), Images.population, paddingLeft, buttonY, menuWidth - paddingLeft * 2, tTitleH_Inner, tMaxInconWidth, CFG.FONT_BOLD)
/*      */           {
/*      */             public void buildElementHover() {
/* 1122 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 1123 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */               
/* 1125 */               nData.add(new MenuElement_HoverElement_Type_ImageTemporaryLoad("ui/tutorial/provincePopulation.png"));
/* 1126 */               nElements.add(new MenuElement_HoverElement(nData));
/* 1127 */               nData.clear();
/*      */               
/* 1129 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*      */             }
/*      */           });
/* 1132 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight();
/*      */       
/* 1134 */       menuElements.add(new Text_Desc(Game.lang.get("Population0"), paddingLeft, buttonY, menuWidth - paddingLeft * 2)
/*      */           {
/*      */             public void buildElementHover() {
/* 1137 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 1138 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */               
/* 1140 */               nData.add(new MenuElement_HoverElement_Type_ImageTemporaryLoad("ui/tutorial/provinceTax.png"));
/* 1141 */               nElements.add(new MenuElement_HoverElement(nData));
/* 1142 */               nData.clear();
/*      */               
/* 1144 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*      */             }
/*      */           });
/* 1147 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight();
/* 1148 */       menuElements.add(new Text_Desc(Game.lang.get("ThePopulationWillSlowlyAssimilateIfTheCivilizationHasACore"), paddingLeft, buttonY, menuWidth - paddingLeft * 2)
/*      */           {
/*      */             public void buildElementHover() {
/* 1151 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 1152 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */               
/* 1154 */               nData.add(new MenuElement_HoverElement_Type_ImageTemporaryLoad("ui/tutorial/provinceAssimilation.png"));
/* 1155 */               nElements.add(new MenuElement_HoverElement(nData));
/* 1156 */               nData.clear();
/*      */               
/* 1158 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*      */             }
/*      */           });
/* 1161 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */     } 
/*      */     
/* 1164 */     if (showAll || searchTexts(innerSearch, new String[] { "GrowthRate", "GrowthRate0" })) {
/* 1165 */       menuElements.add(new ButtonStatsRectIMG(Game.lang.get("GrowthRate"), Images.populationGrowth, paddingLeft, buttonY, menuWidth - paddingLeft * 2, tTitleH_Inner, tMaxInconWidth, CFG.FONT_BOLD)
/*      */           {
/*      */             public void buildElementHover() {
/* 1168 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 1169 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */               
/* 1171 */               nData.add(new MenuElement_HoverElement_Type_ImageTemporaryLoad("ui/tutorial/provinceGrowthRate.png"));
/* 1172 */               nElements.add(new MenuElement_HoverElement(nData));
/* 1173 */               nData.clear();
/*      */               
/* 1175 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*      */             }
/*      */           });
/* 1178 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight();
/*      */       
/* 1180 */       menuElements.add(new Text_Desc(Game.lang.get("GrowthRate0"), paddingLeft, buttonY, menuWidth - paddingLeft * 2)
/*      */           {
/*      */             public void buildElementHover() {
/* 1183 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 1184 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */               
/* 1186 */               nData.add(new MenuElement_HoverElement_Type_ImageTemporaryLoad("ui/tutorial/provinceGrowthRate2.png"));
/* 1187 */               nElements.add(new MenuElement_HoverElement(nData));
/* 1188 */               nData.clear();
/*      */               
/* 1190 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*      */             }
/*      */           });
/* 1193 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */     } 
/*      */ 
/*      */     
/* 1197 */     if (showAll || searchTexts(innerSearch, new String[] { "Diseases", "Plague0", "Plague1" })) {
/* 1198 */       menuElements.add(new ButtonStatsRectIMG(Game.lang.get("Diseases"), Images.disease, paddingLeft, buttonY, menuWidth - paddingLeft * 2, tTitleH_Inner, tMaxInconWidth, CFG.FONT_BOLD)
/*      */           {
/*      */             public void buildElementHover() {
/* 1201 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 1202 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */               
/* 1204 */               nData.add(new MenuElement_HoverElement_Type_ImageTemporaryLoad("ui/tutorial/disease.png"));
/* 1205 */               nElements.add(new MenuElement_HoverElement(nData));
/* 1206 */               nData.clear();
/*      */               
/* 1208 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*      */             }
/*      */           });
/* 1211 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight();
/*      */       
/* 1213 */       menuElements.add(new Text_Desc(Game.lang.get("Plague0"), paddingLeft, buttonY, menuWidth - paddingLeft * 2)
/*      */           {
/*      */             public void buildElementHover() {
/* 1216 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 1217 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */               
/* 1219 */               nData.add(new MenuElement_HoverElement_Type_ImageTemporaryLoad("ui/tutorial/disease.png"));
/* 1220 */               nElements.add(new MenuElement_HoverElement(nData));
/* 1221 */               nData.clear();
/*      */               
/* 1223 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*      */             }
/*      */           });
/* 1226 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight();
/* 1227 */       menuElements.add(new Text_Desc(Game.lang.get("Plague1"), paddingLeft, buttonY, menuWidth - paddingLeft * 2));
/* 1228 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */     } 
/*      */     
/* 1231 */     if (showAll || searchTexts(innerSearch, new String[] { "LegacyPoints", "Legacy", "Legacy0", "Legacy1", "Legacy2" })) {
/* 1232 */       menuElements.add(new Text_Title_v2(Game.lang.get("LegacyPoints"), CFG.FONT_BOLD, CFG.BUTTON_WIDTH / 4, Images.boxTitleBORDERWIDTH, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2, tTitleH)
/*      */           {
/*      */             public void buildElementHover() {
/* 1235 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 1236 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */               
/* 1238 */               nData.add(new MenuElement_HoverElement_Type_ImageTemporaryLoad("ui/tutorial/legacy.png"));
/* 1239 */               nElements.add(new MenuElement_HoverElement(nData));
/* 1240 */               nData.clear();
/*      */               
/* 1242 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*      */             }
/*      */           });
/* 1245 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */       
/* 1247 */       menuElements.add(new ButtonStatsRectIMG(Game.lang.get("Legacy"), Images.legacy, paddingLeft, buttonY, menuWidth - paddingLeft * 2, tTitleH_Inner, tMaxInconWidth, CFG.FONT_BOLD)
/*      */           {
/*      */             public void buildElementHover() {
/* 1250 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 1251 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */               
/* 1253 */               nData.add(new MenuElement_HoverElement_Type_ImageTemporaryLoad("ui/tutorial/legacy.png"));
/* 1254 */               nElements.add(new MenuElement_HoverElement(nData));
/* 1255 */               nData.clear();
/*      */               
/* 1257 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*      */             }
/*      */           });
/* 1260 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight();
/*      */       
/* 1262 */       menuElements.add(new Text_Desc(Game.lang.get("Legacy0"), paddingLeft, buttonY, menuWidth - paddingLeft * 2));
/* 1263 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight();
/* 1264 */       menuElements.add(new Text_Desc(Game.lang.get("Legacy1"), paddingLeft, buttonY, menuWidth - paddingLeft * 2)
/*      */           {
/*      */             public void buildElementHover() {
/* 1267 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 1268 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */               
/* 1270 */               nData.add(new MenuElement_HoverElement_Type_ImageTemporaryLoad("ui/tutorial/legacy.png"));
/* 1271 */               nElements.add(new MenuElement_HoverElement(nData));
/* 1272 */               nData.clear();
/*      */               
/* 1274 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*      */             }
/*      */           });
/* 1277 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight();
/* 1278 */       menuElements.add(new Text_Desc(Game.lang.get("Legacy2"), paddingLeft, buttonY, menuWidth - paddingLeft * 2));
/* 1279 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */     } 
/*      */ 
/*      */     
/* 1283 */     if (showAll || searchTexts(innerSearch, new String[] { GameValues.court.COUNCIL_NAME, "Advisors", "Advisor0" })) {
/* 1284 */       menuElements.add(new Text_Title_v2(Game.lang.get(GameValues.court.COUNCIL_NAME), CFG.FONT_BOLD, CFG.BUTTON_WIDTH / 4, Images.boxTitleBORDERWIDTH, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2, tTitleH)
/*      */           {
/*      */             public void buildElementHover() {
/* 1287 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 1288 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */               
/* 1290 */               nData.add(new MenuElement_HoverElement_Type_ImageTemporaryLoad("ui/tutorial/advisors.png"));
/* 1291 */               nElements.add(new MenuElement_HoverElement(nData));
/* 1292 */               nData.clear();
/*      */               
/* 1294 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*      */             }
/*      */           });
/* 1297 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */       
/* 1299 */       menuElements.add(new ButtonStatsRectIMG(Game.lang.get("Advisors"), Images.council, paddingLeft, buttonY, menuWidth - paddingLeft * 2, tTitleH_Inner, tMaxInconWidth, CFG.FONT_BOLD)
/*      */           {
/*      */             public void buildElementHover() {
/* 1302 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 1303 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */               
/* 1305 */               nData.add(new MenuElement_HoverElement_Type_ImageTemporaryLoad("ui/tutorial/advisors.png"));
/* 1306 */               nElements.add(new MenuElement_HoverElement(nData));
/* 1307 */               nData.clear();
/*      */               
/* 1309 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*      */             }
/*      */           });
/* 1312 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight();
/*      */       
/* 1314 */       menuElements.add(new Text_Desc(Game.lang.get("Advisor0"), paddingLeft, buttonY, menuWidth - paddingLeft * 2)
/*      */           {
/*      */             public void buildElementHover() {
/* 1317 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 1318 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */               
/* 1320 */               nData.add(new MenuElement_HoverElement_Type_ImageTemporaryLoad("ui/tutorial/advisors.png"));
/* 1321 */               nElements.add(new MenuElement_HoverElement(nData));
/* 1322 */               nData.clear();
/*      */               
/* 1324 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*      */             }
/*      */           });
/* 1327 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */     } 
/*      */     
/* 1330 */     if (showAll || searchTexts(innerSearch, new String[] { "Corruption", "SupremeCourt", "Corruption0" })) {
/* 1331 */       menuElements.add(new Text_Title_v2(Game.lang.get("Corruption"), CFG.FONT_BOLD, CFG.BUTTON_WIDTH / 4, Images.boxTitleBORDERWIDTH, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2, tTitleH)
/*      */           {
/*      */             public void buildElementHover() {
/* 1334 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 1335 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */               
/* 1337 */               nData.add(new MenuElement_HoverElement_Type_ImageTemporaryLoad("ui/tutorial/supremeCourt.png"));
/* 1338 */               nElements.add(new MenuElement_HoverElement(nData));
/* 1339 */               nData.clear();
/*      */               
/* 1341 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*      */             }
/*      */           });
/* 1344 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */       
/* 1346 */       menuElements.add(new ButtonStatsRectIMG(Game.lang.get("SupremeCourt"), Images.corruption, paddingLeft, buttonY, menuWidth - paddingLeft * 2, tTitleH_Inner, tMaxInconWidth, CFG.FONT_BOLD)
/*      */           {
/*      */             public void buildElementHover() {
/* 1349 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 1350 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */               
/* 1352 */               nData.add(new MenuElement_HoverElement_Type_ImageTemporaryLoad("ui/tutorial/supremeCourt.png"));
/* 1353 */               nElements.add(new MenuElement_HoverElement(nData));
/* 1354 */               nData.clear();
/*      */               
/* 1356 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*      */             }
/*      */           });
/* 1359 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight();
/*      */       
/* 1361 */       menuElements.add(new Text_Desc(Game.lang.get("Corruption0"), paddingLeft, buttonY, menuWidth - paddingLeft * 2));
/* 1362 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */     } 
/*      */ 
/*      */     
/* 1366 */     if (showAll || searchTexts(innerSearch, new String[] { "Technologies", "Research", "Technology0", "Technology1" })) {
/* 1367 */       menuElements.add(new Text_Title_v2(Game.lang.get("Technologies"), CFG.FONT_BOLD, CFG.BUTTON_WIDTH / 4, Images.boxTitleBORDERWIDTH, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2, tTitleH)
/*      */           {
/*      */             public void buildElementHover() {
/* 1370 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 1371 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */               
/* 1373 */               nData.add(new MenuElement_HoverElement_Type_ImageTemporaryLoad("ui/tutorial/technology.png"));
/* 1374 */               nElements.add(new MenuElement_HoverElement(nData));
/* 1375 */               nData.clear();
/*      */               
/* 1377 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*      */             }
/*      */           });
/* 1380 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */       
/* 1382 */       menuElements.add(new ButtonStatsRectIMG(Game.lang.get("Research"), Game_Calendar.IMG_TECHNOLOGY, paddingLeft, buttonY, menuWidth - paddingLeft * 2, tTitleH_Inner, tMaxInconWidth, CFG.FONT_BOLD));
/* 1383 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight();
/*      */       
/* 1385 */       menuElements.add(new Text_Desc(Game.lang.get("Technology0"), paddingLeft, buttonY, menuWidth - paddingLeft * 2));
/* 1386 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight();
/* 1387 */       menuElements.add(new Text_Desc(Game.lang.get("Technology1"), paddingLeft, buttonY, menuWidth - paddingLeft * 2)
/*      */           {
/*      */             public void buildElementHover() {
/* 1390 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 1391 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */               
/* 1393 */               nData.add(new MenuElement_HoverElement_Type_ImageTemporaryLoad("ui/tutorial/library.png"));
/* 1394 */               nElements.add(new MenuElement_HoverElement(nData));
/* 1395 */               nData.clear();
/*      */               
/* 1397 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*      */             }
/*      */           });
/* 1400 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */     } 
/*      */ 
/*      */     
/* 1404 */     if (showAll || searchTexts(innerSearch, new String[] { "CivilizationAdvantages", "EachTimeYouUnlockATechnologyYouWillGainOneAdvantagePointThatYouCanExchangeForABonus" })) {
/* 1405 */       menuElements.add(new ButtonStatsRectIMG(Game.lang.get("CivilizationAdvantages"), Images.advantages, paddingLeft, buttonY, menuWidth - paddingLeft * 2, tTitleH_Inner, tMaxInconWidth, CFG.FONT_BOLD)
/*      */           {
/*      */             public void buildElementHover() {
/* 1408 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 1409 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */               
/* 1411 */               nData.add(new MenuElement_HoverElement_Type_ImageTemporaryLoad("ui/tutorial/advantages.png"));
/* 1412 */               nElements.add(new MenuElement_HoverElement(nData));
/* 1413 */               nData.clear();
/*      */               
/* 1415 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*      */             }
/*      */           });
/* 1418 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight();
/*      */       
/* 1420 */       menuElements.add(new Text_Desc(Game.lang.get("EachTimeYouUnlockATechnologyYouWillGainOneAdvantagePointThatYouCanExchangeForABonus"), paddingLeft, buttonY, menuWidth - paddingLeft * 2));
/* 1421 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */     } 
/*      */     
/* 1424 */     if (showAll || searchTexts(innerSearch, new String[] { "CivilizationRank" })) {
/* 1425 */       menuElements.add(new Text_Title_v2(Game.lang.get("CivilizationRank"), CFG.FONT_BOLD, CFG.BUTTON_WIDTH / 4, Images.boxTitleBORDERWIDTH, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2, tTitleH));
/* 1426 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */       
/* 1428 */       menuElements.add(new ButtonStatsRectIMG(Game.lang.get("CivilizationRank"), CivilizationRanking.getCivilizationRank_IMG((Game.getCiv(Game.player.iCivID)).iCivRankID), paddingLeft, buttonY, menuWidth - paddingLeft * 2, tTitleH_Inner, tMaxInconWidth, CFG.FONT_BOLD));
/* 1429 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */       
/* 1431 */       int maxIconWidth = ImageManager.getImage(Images.council).getWidth() + CFG.PADDING * 2;
/* 1432 */       int buttonW_Rank = (menuWidth - paddingLeft * 2 - CFG.PADDING) / 2;
/*      */       int i;
/* 1434 */       for (i = 0; i < GameValues.civRank.CIV_RANK_MANPOWER_MAX.length; ) {
/* 1435 */         if (i % 2 == 0) {
/* 1436 */           buttonX = paddingLeft;
/*      */         } else {
/*      */           
/* 1439 */           buttonX = paddingLeft + CFG.PADDING + buttonW_Rank;
/*      */         } 
/*      */         
/* 1442 */         menuElements.add(new TextIcon2_Horizontal(
/* 1443 */               CivilizationRanking.getCivilizationRank_Name(i), 
/* 1444 */               CivilizationRanking.getCivilizationRank_IMG(i), buttonX, buttonY, buttonW_Rank, CFG.BUTTON_HEIGHT3, maxIconWidth)
/*      */             {
/*      */               int id;
/*      */               
/*      */               public void buildElementHover() {
/* 1449 */                 this.menuElementHover = CivilizationRanking.buildElementHover(this.id, this.id);
/*      */               }
/*      */ 
/*      */               
/*      */               public void setCurrent(int nCurrent) {
/* 1454 */                 this.id = nCurrent;
/*      */               }
/*      */             });
/* 1457 */         ((MenuElement)menuElements.get(menuElements.size() - 1)).setCurrent(i);
/*      */         
/* 1459 */         i++;
/* 1460 */         if (i % 2 == 0) {
/* 1461 */           buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */         }
/*      */       } 
/*      */       int iSize;
/* 1465 */       for (i = 0, iSize = menuElements.size(); i < iSize; i++) {
/* 1466 */         if (buttonY < ((MenuElement)menuElements.get(i)).getPosY() + ((MenuElement)menuElements.get(i)).getHeight() + CFG.PADDING) {
/* 1467 */           buttonY = ((MenuElement)menuElements.get(i)).getPosY() + ((MenuElement)menuElements.get(i)).getHeight() + CFG.PADDING;
/*      */         }
/*      */       } 
/*      */       
/* 1471 */       buttonX = paddingLeft;
/*      */     } 
/*      */     
/* 1474 */     if (Game.menuManager.getInGame()) {
/* 1475 */       menuElements.add(new Text_Title_v2(Game.lang.get("More"), CFG.FONT_BOLD, CFG.BUTTON_WIDTH / 4, Images.boxTitleBORDERWIDTH, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2, tTitleH));
/* 1476 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */       
/* 1478 */       int buttonH = CFG.isDesktop() ? CFG.BUTTON_HEIGHT2 : CFG.BUTTON_HEIGHT;
/*      */       
/* 1480 */       menuElements.add(new ButtonStatsRectIMG_Active_Click(Game.lang.get("ListOfUnits"), Game_Calendar.IMG_MANPOWER, paddingLeft, buttonY, menuWidth - paddingLeft * 2, buttonH, ImageManager.getImage(Images.advantages).getWidth() + CFG.PADDING * 4, 0, 0L)
/*      */           {
/*      */             public int getSFX() {
/* 1483 */               return SoundsManager.SOUND_CLICK_TOP;
/*      */             }
/*      */ 
/*      */             
/*      */             public void actionElement() {
/* 1488 */               if (Game.menuManager.getVisibleInGame_TechnologyChoose() && !InGame_TechnologyChoose.IN_TECHNOLOGY_CHOOSE && !InGame_ListOfBuildings.IN_BUILDINGS) {
/* 1489 */                 Game.menuManager.setVisibleInGame_TechnologyChoose(false);
/*      */               } else {
/*      */                 
/* 1492 */                 Game.menuManager.rebuildInGame_TechnologyChoose_HideMenus();
/* 1493 */                 Game.menuManager.rebuildInGame_ListOfUnits();
/*      */               } 
/*      */             }
/*      */ 
/*      */             
/*      */             public void buildElementHover() {
/* 1499 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 1500 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */               
/* 1502 */               nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("ListOfUnits"), Colors.HOVER_GOLD));
/* 1503 */               nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Game_Calendar.IMG_MANPOWER, CFG.PADDING, 0));
/* 1504 */               nElements.add(new MenuElement_HoverElement(nData));
/* 1505 */               nData.clear();
/*      */               
/* 1507 */               this.menuElementHover = new MenuElement_Hover(nElements, true);
/*      */             }
/*      */           });
/* 1510 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */       
/* 1512 */       menuElements.add(new ButtonStatsRectIMG_Active_Click(Game.lang.get("ListOfBuildings"), Images.buildings, paddingLeft, buttonY, menuWidth - paddingLeft * 2, buttonH, ImageManager.getImage(Images.advantages).getWidth() + CFG.PADDING * 4, 0, 0L)
/*      */           {
/*      */             public int getSFX() {
/* 1515 */               return SoundsManager.SOUND_CLICK_TOP;
/*      */             }
/*      */ 
/*      */             
/*      */             public void actionElement() {
/* 1520 */               if (Game.menuManager.getVisibleInGame_TechnologyChoose() && !InGame_TechnologyChoose.IN_TECHNOLOGY_CHOOSE && InGame_ListOfBuildings.IN_BUILDINGS) {
/* 1521 */                 Game.menuManager.setVisibleInGame_TechnologyChoose(false);
/*      */               } else {
/*      */                 
/* 1524 */                 Game.menuManager.rebuildInGame_TechnologyChoose_HideMenus();
/* 1525 */                 Game.menuManager.rebuildInGame_ListOfBuildings();
/*      */               } 
/*      */             }
/*      */ 
/*      */             
/*      */             public void buildElementHover() {
/* 1531 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 1532 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */               
/* 1534 */               nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("ListOfBuildings"), Colors.HOVER_GOLD));
/* 1535 */               nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.buildings, CFG.PADDING, 0));
/* 1536 */               nElements.add(new MenuElement_HoverElement(nData));
/* 1537 */               nData.clear();
/*      */               
/* 1539 */               this.menuElementHover = new MenuElement_Hover(nElements, true);
/*      */             }
/*      */           });
/* 1542 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */     } 
/*      */ 
/*      */     
/* 1546 */     buttonY += CFG.PADDING;
/* 1547 */     int menuHeight = Math.min(buttonY, CFG.GAME_HEIGHT - menuY - (Game.menuManager.getInGame() ? (CFG.GAME_HEIGHT - Game.menuManager.getInGame_MapModesPosY() + CFG.PADDING * 3) : (ImageManager.getImage(Images.buttonPlay).getHeight() + CFG.PADDING * 3)));
/*      */     
/* 1549 */     menuElements.add(new Empty(0, 0, menuWidth, Math.max(buttonY, menuHeight)));
/*      */     
/* 1551 */     initMenu((MenuTitle)new MenuTitleIMG(Game.lang.get("Encyclopedia"), false, false, Images.title500)
/*      */         {
/*      */           public long getTime() {
/* 1554 */             return InGame_Encyclopedia.lTime;
/*      */           }
/* 1556 */         }Game.menuManager.getInGame() ? (CFG.GAME_WIDTH - menuWidth - CFG.PADDING * 2) : (CFG.PADDING * 2), menuY, menuWidth, menuHeight, menuElements, false, true);
/*      */     
/* 1558 */     this.drawScrollPositionAlways = false;
/*      */   }
/*      */ 
/*      */   
/*      */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 1563 */     if (lTime + 60L >= CFG.currentTimeMillis) {
/* 1564 */       if (Game.menuManager.getInGame()) {
/* 1565 */         iTranslateX = iTranslateX + CFG.BUTTON_WIDTH - (int)(CFG.BUTTON_WIDTH * (float)(CFG.currentTimeMillis - lTime) / 60.0F);
/*      */       } else {
/*      */         
/* 1568 */         iTranslateX = iTranslateX - CFG.BUTTON_WIDTH + (int)(CFG.BUTTON_WIDTH * (float)(CFG.currentTimeMillis - lTime) / 60.0F);
/*      */       } 
/*      */     }
/*      */     
/* 1572 */     Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() - getTitle().getHeight() + iTranslateY, getWidth(), getHeight() + getTitle().getHeight() + CFG.PADDING);
/* 1573 */     Renderer.drawMenusBox(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight() + CFG.PADDING, false, Images.insideTop500, Images.insideBot500);
/* 1574 */     ImageManager.getImage(Images.civInfoOver).draw2(oSB, getPosX() + getWidth() / 2 - ImageManager.getImage(Images.civInfoOver).getWidth() / 2 + iTranslateX, getPosY() + iTranslateY, getWidth(), Math.min(getHeight(), ImageManager.getImage(Images.civInfoOver).getHeight()));
/*      */     
/* 1576 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*      */   }
/*      */ 
/*      */   
/*      */   public void actionCloseMenu() {
/* 1581 */     super.actionCloseMenu();
/*      */     
/* 1583 */     Game.keyboard.hideKeyboard();
/*      */   }
/*      */ 
/*      */   
/*      */   public void setVisible(boolean visible) {
/* 1588 */     super.setVisible(visible);
/* 1589 */     lTime = CFG.currentTimeMillis;
/*      */     
/* 1591 */     if (!visible) {
/* 1592 */       Game.keyboard.hideKeyboard();
/*      */     }
/*      */   }
/*      */   
/*      */   public static boolean searchTexts(String innerSearch, String[] toCheck) {
/* 1597 */     for (int i = toCheck.length - 1; i >= 0; i--) {
/* 1598 */       if (Game.lang.get(toCheck[i]).toLowerCase().indexOf(innerSearch) != -1) {
/* 1599 */         return true;
/*      */       }
/*      */     } 
/*      */     
/* 1603 */     return false;
/*      */   }
/*      */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusInGame\InGame_Encyclopedia.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */