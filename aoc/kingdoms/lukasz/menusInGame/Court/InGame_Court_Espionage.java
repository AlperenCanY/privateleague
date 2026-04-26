/*      */ package aoc.kingdoms.lukasz.menusInGame.Court;
/*      */ 
/*      */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*      */ import aoc.kingdoms.lukasz.jakowski.Game;
/*      */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*      */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*      */ import aoc.kingdoms.lukasz.map.army.ArmyRegiment;
/*      */ import aoc.kingdoms.lukasz.map.battles.BattleManager;
/*      */ import aoc.kingdoms.lukasz.map.civilization.CivilizationRanking;
/*      */ import aoc.kingdoms.lukasz.map.technology.TechnologyTree;
/*      */ import aoc.kingdoms.lukasz.menu.Colors;
/*      */ import aoc.kingdoms.lukasz.menu.Menu;
/*      */ import aoc.kingdoms.lukasz.menu_element.Empty;
/*      */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*      */ import aoc.kingdoms.lukasz.menu_element.Status;
/*      */ import aoc.kingdoms.lukasz.menu_element.button.ButtonArmyBattle;
/*      */ import aoc.kingdoms.lukasz.menu_element.button.ButtonArmyGeneral2_Armies;
/*      */ import aoc.kingdoms.lukasz.menu_element.button.ButtonArmyNoGeneral2_Armies;
/*      */ import aoc.kingdoms.lukasz.menu_element.button.ButtonFlag;
/*      */ import aoc.kingdoms.lukasz.menu_element.button.ButtonStatsBudget_Balance_Spy;
/*      */ import aoc.kingdoms.lukasz.menu_element.button.ButtonStatsBudget_Right2;
/*      */ import aoc.kingdoms.lukasz.menu_element.button.ButtonStatsRectIMG_Bonuses;
/*      */ import aoc.kingdoms.lukasz.menu_element.button.ButtonStatsRectIMG_Bonuses_Style;
/*      */ import aoc.kingdoms.lukasz.menu_element.button.ButtonTechnology;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Button_TextBonus;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_FlagCiv_Title;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_FlagTitle;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Image;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle_BG;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Line;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text_Desc;
/*      */ import aoc.kingdoms.lukasz.menu_element.textStatic.TextArmies;
/*      */ import aoc.kingdoms.lukasz.menu_element.textStatic.TextIcon2;
/*      */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG;
/*      */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG_RulerTitle;
/*      */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_Title_v2Center;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Civ.InGame_Civ;
/*      */ import aoc.kingdoms.lukasz.menusInGame.InGame_Armies;
/*      */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*      */ import aoc.kingdoms.lukasz.textures.Images;
/*      */ import com.badlogic.gdx.graphics.Color;
/*      */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*      */ import java.util.ArrayList;
/*      */ import java.util.List;
/*      */ 
/*      */ public class InGame_Court_Espionage
/*      */   extends Menu
/*      */ {
/*   56 */   public int iCivID = 1;
/*      */   
/*      */   public int iReportEndTurnID;
/*      */   
/*      */   public InGame_Court_Espionage(final int iCivID, int iReportEndTurnID) {
/*   61 */     List<MenuElement> menuElements = new ArrayList<>();
/*      */     
/*   63 */     this.iCivID = iCivID;
/*   64 */     this.iReportEndTurnID = iReportEndTurnID;
/*      */     
/*   66 */     int paddingLeft = Images.boxTitleBORDERWIDTH + CFG.PADDING * 2;
/*      */     
/*   68 */     int menuWidth = ImageManager.getImage(Images.insideTop500).getWidth();
/*      */ 
/*      */     
/*   71 */     int menuX = InGame_CourtOptions2.getOtherMenuPosX();
/*   72 */     int menuY = ImageManager.getImage(Images.flagBG).getHeight() + Renderer.boxBGExtraY + CFG.PADDING;
/*      */     
/*   74 */     int buttonYPadding = CFG.PADDING * 2;
/*   75 */     int buttonX = paddingLeft;
/*   76 */     int buttonY = CFG.PADDING * 2;
/*      */ 
/*      */     
/*   79 */     int rightW = menuWidth - paddingLeft * 2 - ButtonFlag.getButtonWidth() - CFG.PADDING * 2;
/*   80 */     int rightH = (ButtonFlag.getButtonHeight() - CFG.PADDING) / 2;
/*      */     
/*   82 */     menuElements.add(new ButtonFlag(iCivID, buttonX, buttonY, true)
/*      */         {
/*      */           public int getFlagCivID() {
/*   85 */             return this.iCivID;
/*      */           }
/*      */ 
/*      */           
/*      */           public void actionElement() {
/*   90 */             if (Game.menuManager.getVisibleInGame_Civ() && InGame_Civ.iActiveCivID == getCurrent()) {
/*   91 */               Game.menuManager.setVisibleInGame_Civ(false);
/*      */             } else {
/*      */               
/*   94 */               boolean resetTime = Game.menuManager.getVisibleInGame_Civ();
/*      */               
/*   96 */               InGame_Civ.iRebuildToCivID = this.iCivID;
/*   97 */               Game.menuManager.rebuildInGame_Civ();
/*      */               
/*   99 */               if (resetTime) {
/*  100 */                 InGame_Civ.lTime = 0L;
/*      */               }
/*      */             } 
/*      */           }
/*      */ 
/*      */           
/*      */           public void buildElementHover() {
/*  107 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  108 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */             
/*  110 */             nData.add(new MenuElement_HoverElement_Type_FlagCiv_Title(this.iCivID, CivilizationRanking.getCivilizationRank_Name((Game.getCiv(this.iCivID)).iCivRankID)));
/*  111 */             nElements.add(new MenuElement_HoverElement(nData));
/*  112 */             nData.clear();
/*      */             
/*  114 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("OpenTheDiplomacyView"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/*  115 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.diplomacy, CFG.PADDING, 0));
/*  116 */             nElements.add(new MenuElement_HoverElement(nData));
/*  117 */             nData.clear();
/*      */             
/*  119 */             this.menuElementHover = new MenuElement_Hover(nElements, true);
/*      */           }
/*      */         });
/*      */     
/*  123 */     menuElements.add(new Text_StaticBG_RulerTitle(Game.getCiv(iCivID).getCivName(), buttonX + ButtonFlag.getButtonWidth() + CFG.PADDING * 2, buttonY, rightW, rightH)
/*      */         {
/*      */           public void actionElement() {
/*  126 */             Game.mapCoords.centerToProvinceID(Game.getCiv(iCivID).getCapitalProvinceID());
/*      */           }
/*      */ 
/*      */           
/*      */           public void buildElementHover() {
/*  131 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  132 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */             
/*  134 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("CenterToCivilization"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/*  135 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.capital, CFG.PADDING, 0));
/*  136 */             nElements.add(new MenuElement_HoverElement(nData));
/*  137 */             nData.clear();
/*      */             
/*  139 */             if (Game.getCiv(iCivID).getCapitalProvinceID() >= 0) {
/*  140 */               nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Capital") + ": ", CFG.FONT_BOLD, Colors.HOVER_LEFT));
/*  141 */               nData.add(new MenuElement_HoverElement_Type_Text(Game.getProvince(Game.getCiv(iCivID).getCapitalProvinceID()).getProvinceName(), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/*  142 */               nData.add(new MenuElement_HoverElement_Type_Image(Images.capital, CFG.PADDING, 0));
/*  143 */               nElements.add(new MenuElement_HoverElement(nData));
/*  144 */               nData.clear();
/*      */             } 
/*      */             
/*  147 */             this.menuElementHover = new MenuElement_Hover(nElements, (Game.getCiv(iCivID).getCapitalProvinceID() < 0));
/*      */           }
/*      */         });
/*      */     
/*  151 */     menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang
/*  152 */           .get("Expires") + ": ", "" + 
/*  153 */           Game_Calendar.getDate_ByTurnID(iReportEndTurnID), Images.time, buttonX + 
/*      */           
/*  155 */           ButtonFlag.getButtonWidth() + CFG.PADDING * 2, buttonY + rightH + CFG.PADDING, rightW, rightH, ImageManager.getImage(Images.gold).getWidth()));
/*      */     
/*  157 */     buttonY += ButtonFlag.getButtonHeight() + CFG.PADDING;
/*      */ 
/*      */     
/*  160 */     paddingLeft = Images.boxTitleBORDERWIDTH + CFG.PADDING;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  180 */     int tIconMaxW = ImageManager.getImage(Images.gold).getWidth() + CFG.PADDING * 4 + CFG.PADDING / 2;
/*  181 */     int tButtonH = CFG.TEXT_HEIGHT + CFG.PADDING * 4;
/*      */     
/*  183 */     Renderer.glyphLayout.setText(Renderer.fontMain.get(CFG.FONT_BOLD), "+999 999");
/*  184 */     int tButtonRightW = (int)Renderer.glyphLayout.width + CFG.PADDING * 4 + CFG.PADDING / 2;
/*  185 */     int tButtonW = menuWidth - paddingLeft * 2 - CFG.PADDING - tButtonRightW;
/*      */     
/*  187 */     int iRow = 0;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  193 */     menuElements.add(new Text_Title_v2Center(Game.lang.get("Budget"), -1, Images.boxTitleBORDERWIDTH, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 6));
/*      */     
/*  195 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */ 
/*      */ 
/*      */     
/*  199 */     menuElements.add(new ButtonStatsRectIMG_Bonuses_Style(Game.lang.get("TotalIncome"), "", Images.goldPositive, paddingLeft, buttonY, tButtonW, tButtonH, tIconMaxW)
/*      */         {
/*      */           public void buildElementHover() {
/*  202 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  203 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */             
/*  205 */             float fVal = (Game.getCiv(iCivID)).fTotalIncomePerMonth + (Game.getCiv(iCivID)).civBonuses.MonthlyIncome;
/*  206 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("TotalIncome") + ": ", "" + ((fVal > 0.0F) ? "+" : "") + CFG.getPrecision2(fVal, 100), Images.gold, CFG.FONT_REGULAR, CFG.FONT_BOLD, Colors.HOVER_LEFT, (fVal == 0.0F) ? Colors.COLOR_TEXT_MODIFIER_NEUTRAL : ((fVal > 0.0F) ? Colors.COLOR_TEXT_MODIFIER_POSITIVE : Colors.COLOR_TEXT_MODIFIER_NEGATIVE)));
/*  207 */             nElements.add(new MenuElement_HoverElement(nData));
/*  208 */             nData.clear();
/*      */             
/*  210 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*      */           }
/*      */           
/*      */           protected void drawButtonBG_Animation(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {}
/*      */         });
/*  215 */     menuElements.add(new ButtonStatsBudget_Right2("+" + CFG.getPrecision2((Game.getCiv(iCivID)).fTotalIncomePerMonth + (Game.getCiv(iCivID)).civBonuses.MonthlyIncome, 100), paddingLeft + tButtonW + CFG.PADDING, buttonY, tButtonRightW, tButtonH)
/*      */         {
/*      */           public String getTextToDraw() {
/*  218 */             if (this.lastValue != (Game.getCiv(iCivID)).fTotalIncomePerMonth + (Game.getCiv(iCivID)).civBonuses.MonthlyIncome) {
/*  219 */               float fVal = (Game.getCiv(iCivID)).fTotalIncomePerMonth + (Game.getCiv(iCivID)).civBonuses.MonthlyIncome;
/*  220 */               setText(((fVal > 0.0F) ? "+" : "") + CFG.getPrecision2(fVal, 100));
/*  221 */               this.lastValue = fVal;
/*      */               
/*  223 */               if (fVal == 0.0F) {
/*  224 */                 this.nColor = Colors.COLOR_TEXT_MODIFIER_NEUTRAL;
/*  225 */                 this.nColorH = Colors.COLOR_TEXT_MODIFIER_NEUTRAL_HOVER;
/*  226 */                 this.nColorA = Colors.COLOR_TEXT_MODIFIER_NEUTRAL_ACTIVE;
/*  227 */               } else if (fVal > 0.0F) {
/*  228 */                 this.nColor = Colors.COLOR_TEXT_MODIFIER_POSITIVE;
/*  229 */                 this.nColorH = Colors.COLOR_TEXT_MODIFIER_POSITIVE_HOVER;
/*  230 */                 this.nColorA = Colors.COLOR_TEXT_MODIFIER_POSITIVE_ACTIVE;
/*      */               } else {
/*  232 */                 this.nColor = Colors.COLOR_TEXT_MODIFIER_NEGATIVE;
/*  233 */                 this.nColorH = Colors.COLOR_TEXT_MODIFIER_NEGATIVE_HOVER;
/*  234 */                 this.nColorA = Colors.COLOR_TEXT_MODIFIER_NEGATIVE_ACTIVE;
/*      */               } 
/*      */             } 
/*      */             
/*  238 */             return super.getTextToDraw();
/*      */           }
/*      */         });
/*  241 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */     
/*  243 */     float fGold = (Game.getCiv(iCivID)).fTotalExpensesPerMonth;
/*      */     
/*  245 */     menuElements.add(new ButtonStatsRectIMG_Bonuses_Style(Game.lang.get("TotalExpenses"), "", Images.goldNegative, paddingLeft, buttonY, tButtonW, tButtonH, tIconMaxW)
/*      */         {
/*      */           public void buildElementHover() {
/*  248 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  249 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */             
/*  251 */             float fVal = (Game.getCiv(iCivID)).fTotalExpensesPerMonth;
/*  252 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("TotalExpenses") + ": ", "" + ((fVal > 0.0F) ? "-" : "") + CFG.getPrecision2(fVal, 100), Images.goldNegative, CFG.FONT_REGULAR, CFG.FONT_BOLD, Colors.HOVER_LEFT, (fVal == 0.0F) ? Colors.COLOR_TEXT_MODIFIER_NEUTRAL : ((fVal > 0.0F) ? Colors.COLOR_TEXT_MODIFIER_NEGATIVE : Colors.COLOR_TEXT_MODIFIER_POSITIVE)));
/*  253 */             nElements.add(new MenuElement_HoverElement(nData));
/*  254 */             nData.clear();
/*      */             
/*  256 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*      */           }
/*      */           
/*      */           protected void drawButtonBG_Animation(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {}
/*      */         });
/*  261 */     menuElements.add(new ButtonStatsBudget_Right2(((fGold >= 0.0F) ? "+" : "-") + CFG.getPrecision2((Game.getCiv(iCivID)).fTotalExpensesPerMonth, 100), paddingLeft + tButtonW + CFG.PADDING, buttonY, tButtonRightW, tButtonH)
/*      */         {
/*      */           public String getTextToDraw() {
/*  264 */             if (this.lastValue != (Game.getCiv(iCivID)).fTotalExpensesPerMonth) {
/*  265 */               float fVal = (Game.getCiv(iCivID)).fTotalExpensesPerMonth;
/*  266 */               setText(((fVal > 0.0F) ? "-" : "") + CFG.getPrecision2(fVal, 100));
/*  267 */               this.lastValue = fVal;
/*      */               
/*  269 */               if (fVal == 0.0F) {
/*  270 */                 this.nColor = Colors.COLOR_TEXT_MODIFIER_NEUTRAL;
/*  271 */                 this.nColorH = Colors.COLOR_TEXT_MODIFIER_NEUTRAL_HOVER;
/*  272 */                 this.nColorA = Colors.COLOR_TEXT_MODIFIER_NEUTRAL_ACTIVE;
/*  273 */               } else if (fVal > 0.0F) {
/*  274 */                 this.nColor = Colors.COLOR_TEXT_MODIFIER_NEGATIVE;
/*  275 */                 this.nColorH = Colors.COLOR_TEXT_MODIFIER_NEGATIVE_HOVER;
/*  276 */                 this.nColorA = Colors.COLOR_TEXT_MODIFIER_NEGATIVE_ACTIVE;
/*      */               } else {
/*  278 */                 this.nColor = Colors.COLOR_TEXT_MODIFIER_POSITIVE;
/*  279 */                 this.nColorH = Colors.COLOR_TEXT_MODIFIER_POSITIVE_HOVER;
/*  280 */                 this.nColorA = Colors.COLOR_TEXT_MODIFIER_POSITIVE_ACTIVE;
/*      */               } 
/*      */             } 
/*      */             
/*  284 */             return super.getTextToDraw();
/*      */           }
/*      */         });
/*  287 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  293 */     fGold = (Game.getCiv(iCivID)).fTotalIncomePerMonth + (Game.getCiv(iCivID)).civBonuses.MonthlyIncome - (Game.getCiv(iCivID)).fTotalExpensesPerMonth;
/*  294 */     menuElements.add(new ButtonStatsRectIMG_Bonuses_Style(Game.lang.get("Balance"), "", Images.gold, paddingLeft, buttonY, tButtonW, tButtonH, tIconMaxW)
/*      */         {
/*      */           public void buildElementHover() {
/*  297 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  298 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */             
/*  300 */             float fVal = (Game.getCiv(iCivID)).fTotalIncomePerMonth + (Game.getCiv(iCivID)).civBonuses.MonthlyIncome - (Game.getCiv(iCivID)).fTotalExpensesPerMonth;
/*  301 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("TotalIncome") + ": ", "" + ((fVal > 0.0F) ? "+" : "") + CFG.getPrecision2(fVal, 100), Images.gold, CFG.FONT_REGULAR, CFG.FONT_BOLD, Colors.HOVER_LEFT, (fVal == 0.0F) ? Colors.COLOR_TEXT_MODIFIER_NEUTRAL : ((fVal > 0.0F) ? Colors.COLOR_TEXT_MODIFIER_POSITIVE : Colors.COLOR_TEXT_MODIFIER_NEGATIVE)));
/*  302 */             nElements.add(new MenuElement_HoverElement(nData));
/*  303 */             nData.clear();
/*      */             
/*  305 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*      */           }
/*      */           
/*      */           protected void drawButtonBG_Animation(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {}
/*      */         });
/*  310 */     menuElements.add(new ButtonStatsBudget_Right2(((fGold >= 0.0F) ? "+" : "") + CFG.getPrecision2(fGold, 100), paddingLeft + tButtonW + CFG.PADDING, buttonY, tButtonRightW, tButtonH)
/*      */         {
/*      */           public String getTextToDraw() {
/*  313 */             if (this.lastValue != (Game.getCiv(iCivID)).fTotalIncomePerMonth + (Game.getCiv(iCivID)).civBonuses.MonthlyIncome - (Game.getCiv(iCivID)).fTotalExpensesPerMonth) {
/*  314 */               float fVal = (Game.getCiv(iCivID)).fTotalIncomePerMonth + (Game.getCiv(iCivID)).civBonuses.MonthlyIncome - (Game.getCiv(iCivID)).fTotalExpensesPerMonth;
/*  315 */               setText2(((fVal > 0.0F) ? "+" : "") + CFG.getPrecision2(fVal, 100));
/*  316 */               this.lastValue = fVal;
/*      */               
/*  318 */               if (fVal == 0.0F) {
/*  319 */                 this.nColor = Colors.COLOR_TEXT_MODIFIER_NEUTRAL;
/*  320 */                 this.nColorH = Colors.COLOR_TEXT_MODIFIER_NEUTRAL_HOVER;
/*  321 */                 this.nColorA = Colors.COLOR_TEXT_MODIFIER_NEUTRAL_ACTIVE;
/*  322 */               } else if (fVal > 0.0F) {
/*  323 */                 this.nColor = Colors.COLOR_TEXT_MODIFIER_POSITIVE;
/*  324 */                 this.nColorH = Colors.COLOR_TEXT_MODIFIER_POSITIVE_HOVER;
/*  325 */                 this.nColorA = Colors.COLOR_TEXT_MODIFIER_POSITIVE_ACTIVE;
/*      */               } else {
/*  327 */                 this.nColor = Colors.COLOR_TEXT_MODIFIER_NEGATIVE;
/*  328 */                 this.nColorH = Colors.COLOR_TEXT_MODIFIER_NEGATIVE_HOVER;
/*  329 */                 this.nColorA = Colors.COLOR_TEXT_MODIFIER_NEGATIVE_ACTIVE;
/*      */               } 
/*      */             } 
/*      */             
/*  333 */             return super.getTextToDraw();
/*      */           }
/*      */         });
/*  336 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  387 */     fGold = (Game.getCiv(iCivID)).fGold;
/*  388 */     menuElements.add(new ButtonStatsBudget_Balance_Spy(Game.lang.get("Treasury") + ": ", ((fGold > 0.0F) ? "" : "") + CFG.getPrecision2(fGold, 100), Images.gold, paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 10)
/*      */         {
/*      */           public void buildElementHover() {
/*  391 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  392 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */             
/*  394 */             nData.add(new MenuElement_HoverElement_Type_FlagCiv_Title(iCivID, CivilizationRanking.getCivilizationRank_Name((Game.getCiv(iCivID)).iCivRankID)));
/*  395 */             nElements.add(new MenuElement_HoverElement(nData));
/*  396 */             nData.clear();
/*      */             
/*  398 */             float fVal = (Game.getCiv(iCivID)).fGold;
/*  399 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Treasury") + ": ", "" + ((fVal > 0.0F) ? "" : "") + CFG.getPrecision2(fVal, 100), Images.gold, CFG.FONT_REGULAR, CFG.FONT_BOLD, Colors.HOVER_LEFT, (fVal == 0.0F) ? Colors.COLOR_TEXT_MODIFIER_NEUTRAL : ((fVal > 0.0F) ? Colors.COLOR_TEXT_MODIFIER_POSITIVE : Colors.COLOR_TEXT_MODIFIER_NEGATIVE)));
/*  400 */             nElements.add(new MenuElement_HoverElement(nData));
/*  401 */             nData.clear();
/*      */             
/*  403 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*      */           }
/*      */ 
/*      */           
/*      */           public String getText2() {
/*  408 */             if (this.lastValue != (Game.getCiv(iCivID)).fGold) {
/*  409 */               float fGold = (Game.getCiv(iCivID)).fGold;
/*  410 */               setText2(((fGold > 0.0F) ? "+" : "") + CFG.getPrecision2(fGold, 100));
/*  411 */               this.lastValue = fGold;
/*      */               
/*  413 */               if (fGold == 0.0F) {
/*  414 */                 this.nColor = Colors.COLOR_TEXT_MODIFIER_NEUTRAL;
/*  415 */                 this.nColorH = Colors.COLOR_TEXT_MODIFIER_NEUTRAL_HOVER;
/*  416 */                 this.nColorA = Colors.COLOR_TEXT_MODIFIER_NEUTRAL_ACTIVE;
/*  417 */               } else if (fGold > 0.0F) {
/*  418 */                 this.nColor = Colors.COLOR_TEXT_MODIFIER_POSITIVE;
/*  419 */                 this.nColorH = Colors.COLOR_TEXT_MODIFIER_POSITIVE_HOVER;
/*  420 */                 this.nColorA = Colors.COLOR_TEXT_MODIFIER_POSITIVE_ACTIVE;
/*      */               } else {
/*  422 */                 this.nColor = Colors.COLOR_TEXT_MODIFIER_NEGATIVE;
/*  423 */                 this.nColorH = Colors.COLOR_TEXT_MODIFIER_NEGATIVE_HOVER;
/*  424 */                 this.nColorA = Colors.COLOR_TEXT_MODIFIER_NEGATIVE_ACTIVE;
/*      */               } 
/*      */             } 
/*      */             
/*  428 */             return this.sText2;
/*      */           }
/*      */         });
/*  431 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  439 */     menuElements.add(new Text_Title_v2Center(Game.lang.get("Armies"), -1, Images.boxTitleBORDERWIDTH, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 6));
/*      */     
/*  441 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  470 */     menuElements.add(new ButtonStatsRectIMG_Bonuses_Style(Game.lang
/*  471 */           .get("Manpower") + ": ", "" + 
/*  472 */           CFG.getNumberWithSpaces("" + CFG.getPrecision2((Game.getCiv(iCivID)).fManpower, 1)), Game_Calendar.IMG_MANPOWER, paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.BUTTON_HEIGHT3, 
/*      */           
/*  474 */           ImageManager.getImage(Images.gold).getWidth())
/*      */         {
/*      */           public Color getColorBonus()
/*      */           {
/*  478 */             return Colors.HOVER_GOLD;
/*      */           }
/*      */ 
/*      */           
/*      */           protected void drawButtonBG_Animation(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {}
/*      */         });
/*  484 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */     
/*  486 */     menuElements.add(new ButtonStatsRectIMG_Bonuses_Style(Game.lang
/*  487 */           .get("MaximumManpower") + ": ", "" + 
/*  488 */           CFG.getNumberWithSpaces("" + CFG.getPrecision2((Game.getCiv(iCivID)).fManpowerMax, 1)), Game_Calendar.IMG_MANPOWER, paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.BUTTON_HEIGHT3, 
/*      */           
/*  490 */           ImageManager.getImage(Images.gold).getWidth())
/*      */         {
/*      */           public Color getColorBonus() {
/*  493 */             return Colors.HOVER_GOLD;
/*      */           }
/*      */ 
/*      */           
/*      */           protected void drawButtonBG_Animation(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {}
/*      */         });
/*  499 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */     
/*  501 */     menuElements.add(new ButtonStatsRectIMG_Bonuses_Style(Game.lang
/*  502 */           .get("ManpowerPerMonth") + ": ", "+" + 
/*  503 */           CFG.getPrecision2((Game.getCiv(iCivID)).fManpowerPerMonth, 10), Game_Calendar.IMG_MANPOWER, paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.BUTTON_HEIGHT3, 
/*      */           
/*  505 */           ImageManager.getImage(Images.gold).getWidth())
/*      */         {
/*      */           public Color getColorBonus() {
/*  508 */             return Colors.COLOR_TEXT_MODIFIER_POSITIVE;
/*      */           }
/*      */ 
/*      */           
/*      */           protected void drawButtonBG_Animation(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {}
/*      */         });
/*  514 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  519 */     int extraX = 0;
/*      */     
/*  521 */     menuElements.add(new ButtonStatsRectIMG_Bonuses_Style(Game.lang
/*  522 */           .get("BattleWidth") + ": ", "" + 
/*  523 */           BattleManager.getBattleWidth(iCivID), Images.battleWidth, paddingLeft, buttonY, (menuWidth - paddingLeft * 2 - CFG.PADDING) / 2, CFG.BUTTON_HEIGHT3, 
/*      */           
/*  525 */           ImageManager.getImage(Images.battleWidth).getWidth())
/*      */         {
/*      */           public Color getColorBonus() {
/*  528 */             return Colors.HOVER_GOLD;
/*      */           }
/*      */ 
/*      */           
/*      */           public void buildElementHover() {
/*  533 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  534 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */             
/*  536 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("BattleWidth") + ": "));
/*  537 */             nData.add(new MenuElement_HoverElement_Type_TextTitle("" + BattleManager.getBattleWidth(iCivID), Colors.HOVER_GOLD));
/*  538 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle(Images.battleWidth, CFG.PADDING, 0));
/*  539 */             nElements.add(new MenuElement_HoverElement(nData));
/*  540 */             nData.clear();
/*      */             
/*  542 */             nData.add(new MenuElement_HoverElement_Type_Line());
/*  543 */             nElements.add(new MenuElement_HoverElement(nData));
/*  544 */             nData.clear();
/*      */             
/*  546 */             nData.add(new MenuElement_HoverElement_Type_Text_Desc(Game.lang.get("BattleWidthRefersToTheNumberOfUnitsThatCanBeDeployedInAFormationOnTheBattlefield"), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/*  547 */             nElements.add(new MenuElement_HoverElement(nData));
/*  548 */             nData.clear();
/*      */             
/*  550 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*      */           }
/*      */           
/*      */           protected void drawButtonBG_Animation(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {}
/*      */         });
/*  555 */     menuElements.add(new ButtonStatsRectIMG_Bonuses_Style(Game.lang
/*  556 */           .get("Discipline") + ": ", "" + 
/*  557 */           CFG.getPrecision2((Game.getCiv(iCivID)).civBonuses.Discipline * 100.0F, 10) + "%", Images.discipline, paddingLeft + CFG.PADDING + (menuWidth - paddingLeft * 2 - CFG.PADDING) / 2, buttonY, (menuWidth - paddingLeft * 2 - CFG.PADDING) / 2, CFG.BUTTON_HEIGHT3, 
/*      */           
/*  559 */           ImageManager.getImage(Images.battleWidth).getWidth())
/*      */         {
/*      */           public Color getColorBonus() {
/*  562 */             return Colors.HOVER_GOLD;
/*      */           }
/*      */ 
/*      */           
/*      */           public void buildElementHover() {
/*  567 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  568 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */             
/*  570 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Discipline") + ": "));
/*  571 */             nData.add(new MenuElement_HoverElement_Type_TextTitle("" + CFG.getPrecision2((Game.getCiv(iCivID)).civBonuses.Discipline * 100.0F, 10) + "%", Colors.HOVER_GOLD));
/*  572 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle(Images.discipline, CFG.PADDING, 0));
/*  573 */             nElements.add(new MenuElement_HoverElement(nData));
/*  574 */             nData.clear();
/*      */             
/*  576 */             nData.add(new MenuElement_HoverElement_Type_Line());
/*  577 */             nElements.add(new MenuElement_HoverElement(nData));
/*  578 */             nData.clear();
/*      */             
/*  580 */             nData.add(new MenuElement_HoverElement_Type_Text_Desc(Game.lang.get("DisciplineSignifiesOrganizationAndCoordinationOfTheArmyInBattleIncreasingUnitsAttack"), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/*  581 */             nElements.add(new MenuElement_HoverElement(nData));
/*  582 */             nData.clear();
/*      */             
/*  584 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*      */           }
/*      */           
/*      */           protected void drawButtonBG_Animation(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {}
/*      */         });
/*  589 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */ 
/*      */     
/*  592 */     menuElements.add(new ButtonStatsRectIMG_Bonuses_Style(Game.lang
/*  593 */           .get("NumberOfRegiments") + ": ", "" + 
/*  594 */           CFG.getNumberWithSpaces("" + CFG.getPrecision2(Game.getCiv(iCivID).getArmyRegimentSize(), 1)), Game_Calendar.IMG_MANPOWER, paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.BUTTON_HEIGHT3, 
/*      */           
/*  596 */           ImageManager.getImage(Images.gold).getWidth())
/*      */         {
/*      */           public Color getColorBonus()
/*      */           {
/*  600 */             return Colors.HOVER_GOLD;
/*      */           }
/*      */           
/*      */           protected void drawButtonBG_Animation(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {}
/*      */         });
/*  605 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */ 
/*      */     
/*  608 */     if ((Game.getCiv(iCivID)).iArmyPositionSize == 0) {
/*  609 */       menuElements.add(new Text_StaticBG(Game.lang.get("None") + ".", CFG.FONT_REGULAR_SMALL, -1, paddingLeft + extraX, buttonY, menuWidth - paddingLeft * 2, ImageManager.getImage(Images.generalFrameBattle).getHeight() + CFG.TEXT_HEIGHT + CFG.PADDING * 2));
/*  610 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */     } else {
/*      */       
/*  613 */       buttonX = paddingLeft;
/*      */       
/*  615 */       List<InGame_Armies.SortedArmies> toSort = new ArrayList<>();
/*  616 */       List<InGame_Armies.SortedArmies> sortedArmies = new ArrayList<>();
/*      */       
/*  618 */       for (int i = 0; i < (Game.getCiv(iCivID)).iArmyPositionSize; i++) {
/*  619 */         int nProvinceID = Game.getCiv(iCivID).getArmyPosition(i);
/*      */         
/*  621 */         if (nProvinceID >= 0) {
/*  622 */           for (int k = Game.getProvince(nProvinceID).getArmySize() - 1; k >= 0; k--) {
/*  623 */             if ((Game.getProvince(nProvinceID).getArmy(k)).civID == iCivID && 
/*  624 */               Game.getCiv(iCivID).getArmyPositionKey(i).equals((Game.getProvince(nProvinceID).getArmy(k)).key)) {
/*  625 */               toSort.add(new InGame_Armies.SortedArmies(nProvinceID, k, InGame_Armies.getSortKey((Game.getProvince(nProvinceID).getArmy(k)).key)));
/*      */             }
/*      */           } 
/*      */         }
/*      */       } 
/*      */ 
/*      */ 
/*      */       
/*  633 */       while (toSort.size() > 0) {
/*  634 */         int addID = 0;
/*      */         
/*  636 */         for (int k = 1, m = toSort.size(); k < m; k++) {
/*  637 */           if (((InGame_Armies.SortedArmies)toSort.get(addID)).sortKey > ((InGame_Armies.SortedArmies)toSort.get(k)).sortKey) {
/*  638 */             addID = k;
/*      */           }
/*      */         } 
/*      */         
/*  642 */         sortedArmies.add(toSort.get(addID));
/*  643 */         toSort.remove(addID);
/*      */       } 
/*      */       
/*  646 */       int pinH = (ButtonArmyBattle.getButtonHeight() - CFG.PADDING) / 2;
/*      */       
/*  648 */       for (int j = 0, iSize = sortedArmies.size(); j < iSize; j++) {
/*  649 */         int tTitleY = buttonY;
/*      */         
/*  651 */         buttonY += CFG.TEXT_HEIGHT + CFG.PADDING * 6;
/*  652 */         buttonX += CFG.PADDING;
/*      */         
/*  654 */         if ((Game.getProvince(((InGame_Armies.SortedArmies)sortedArmies.get(j)).iProvinceID).getArmy(((InGame_Armies.SortedArmies)sortedArmies.get(j)).iArmyID)).armyGeneral == null) {
/*  655 */           menuElements.add(new ButtonArmyNoGeneral2_Armies(Game.lang.get("NoGeneral"), iCivID, buttonX + extraX, buttonY, 
/*  656 */                 (Game.getProvince(((InGame_Armies.SortedArmies)sortedArmies.get(j)).iProvinceID).getArmy(((InGame_Armies.SortedArmies)sortedArmies.get(j)).iArmyID)).key, (Game.getProvince(((InGame_Armies.SortedArmies)sortedArmies.get(j)).iProvinceID).getArmy(((InGame_Armies.SortedArmies)sortedArmies.get(j)).iArmyID)).civID, ((InGame_Armies.SortedArmies)sortedArmies.get(j)).iProvinceID)
/*      */               {
/*      */                 public void actionElement() {}
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */                 
/*      */                 public void buildElementHover() {
/*  665 */                   List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  666 */                   List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */                   
/*  668 */                   nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("NoGeneral"), CFG.FONT_BOLD));
/*  669 */                   nData.add(new MenuElement_HoverElement_Type_FlagTitle(this.iCivID, CFG.PADDING, 0));
/*  670 */                   nElements.add(new MenuElement_HoverElement(nData));
/*  671 */                   nData.clear();
/*      */                   
/*  673 */                   this.menuElementHover = new MenuElement_Hover(nElements);
/*      */                 }
/*      */               });
/*      */         }
/*      */         else {
/*      */           
/*  679 */           menuElements.add(new ButtonArmyGeneral2_Armies((Game.getProvince(((InGame_Armies.SortedArmies)sortedArmies.get(j)).iProvinceID).getArmy(((InGame_Armies.SortedArmies)sortedArmies.get(j)).iArmyID)).armyGeneral.n, 
/*  680 */                 (Game.getProvince(((InGame_Armies.SortedArmies)sortedArmies.get(j)).iProvinceID).getArmy(((InGame_Armies.SortedArmies)sortedArmies.get(j)).iArmyID)).civID, 
/*  681 */                 (Game.getProvince(((InGame_Armies.SortedArmies)sortedArmies.get(j)).iProvinceID).getArmy(((InGame_Armies.SortedArmies)sortedArmies.get(j)).iArmyID)).armyGeneral.getAttack(), 
/*  682 */                 (Game.getProvince(((InGame_Armies.SortedArmies)sortedArmies.get(j)).iProvinceID).getArmy(((InGame_Armies.SortedArmies)sortedArmies.get(j)).iArmyID)).armyGeneral.getDefense(), buttonX + extraX, buttonY, 
/*      */                 
/*  684 */                 (Game.getProvince(((InGame_Armies.SortedArmies)sortedArmies.get(j)).iProvinceID).getArmy(((InGame_Armies.SortedArmies)sortedArmies.get(j)).iArmyID)).armyGeneral.g, 
/*  685 */                 (Game.getProvince(((InGame_Armies.SortedArmies)sortedArmies.get(j)).iProvinceID).getArmy(((InGame_Armies.SortedArmies)sortedArmies.get(j)).iArmyID)).armyGeneral.d, 
/*  686 */                 (Game.getProvince(((InGame_Armies.SortedArmies)sortedArmies.get(j)).iProvinceID).getArmy(((InGame_Armies.SortedArmies)sortedArmies.get(j)).iArmyID)).armyGeneral.m, 
/*  687 */                 (Game.getProvince(((InGame_Armies.SortedArmies)sortedArmies.get(j)).iProvinceID).getArmy(((InGame_Armies.SortedArmies)sortedArmies.get(j)).iArmyID)).armyGeneral.y, 
/*  688 */                 (Game.getProvince(((InGame_Armies.SortedArmies)sortedArmies.get(j)).iProvinceID).getArmy(((InGame_Armies.SortedArmies)sortedArmies.get(j)).iArmyID)).key, (Game.getProvince(((InGame_Armies.SortedArmies)sortedArmies.get(j)).iProvinceID).getArmy(((InGame_Armies.SortedArmies)sortedArmies.get(j)).iArmyID)).civID, ((InGame_Armies.SortedArmies)sortedArmies.get(j)).iProvinceID, 
/*  689 */                 (Game.getProvince(((InGame_Armies.SortedArmies)sortedArmies.get(j)).iProvinceID).getArmy(((InGame_Armies.SortedArmies)sortedArmies.get(j)).iArmyID)).armyGeneral.sI, 
/*  690 */                 (Game.getProvince(((InGame_Armies.SortedArmies)sortedArmies.get(j)).iProvinceID).getArmy(((InGame_Armies.SortedArmies)sortedArmies.get(j)).iArmyID)).armyGeneral.getCombatExperience())
/*      */               {
/*      */                 public void actionElement() {}
/*      */               });
/*      */         } 
/*      */ 
/*      */ 
/*      */         
/*  698 */         buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  771 */         for (int k = 0; k < (Game.getProvince(((InGame_Armies.SortedArmies)sortedArmies.get(j)).iProvinceID).getArmy(((InGame_Armies.SortedArmies)sortedArmies.get(j)).iArmyID)).iArmyRegimentSize; k++) {
/*  772 */           int tUnits = ((ArmyRegiment)(Game.getProvince(((InGame_Armies.SortedArmies)sortedArmies.get(j)).iProvinceID).getArmy(((InGame_Armies.SortedArmies)sortedArmies.get(j)).iArmyID)).lArmyRegiment.get(k)).num;
/*  773 */           int numOfRegiments = 1;
/*      */           
/*  775 */           for (int o = k + 1; o < (Game.getProvince(((InGame_Armies.SortedArmies)sortedArmies.get(j)).iProvinceID).getArmy(((InGame_Armies.SortedArmies)sortedArmies.get(j)).iArmyID)).iArmyRegimentSize && 
/*  776 */             ((ArmyRegiment)(Game.getProvince(((InGame_Armies.SortedArmies)sortedArmies.get(j)).iProvinceID).getArmy(((InGame_Armies.SortedArmies)sortedArmies.get(j)).iArmyID)).lArmyRegiment.get(k)).uID == ((ArmyRegiment)(Game.getProvince(((InGame_Armies.SortedArmies)sortedArmies.get(j)).iProvinceID).getArmy(((InGame_Armies.SortedArmies)sortedArmies.get(j)).iArmyID)).lArmyRegiment.get(o)).uID && 
/*  777 */             ((ArmyRegiment)(Game.getProvince(((InGame_Armies.SortedArmies)sortedArmies.get(j)).iProvinceID).getArmy(((InGame_Armies.SortedArmies)sortedArmies.get(j)).iArmyID)).lArmyRegiment.get(k)).aID == ((ArmyRegiment)(Game.getProvince(((InGame_Armies.SortedArmies)sortedArmies.get(j)).iProvinceID).getArmy(((InGame_Armies.SortedArmies)sortedArmies.get(j)).iArmyID)).lArmyRegiment.get(o)).aID; o++) {
/*  778 */             k++;
/*  779 */             numOfRegiments++;
/*  780 */             tUnits += ((ArmyRegiment)(Game.getProvince(((InGame_Armies.SortedArmies)sortedArmies.get(j)).iProvinceID).getArmy(((InGame_Armies.SortedArmies)sortedArmies.get(j)).iArmyID)).lArmyRegiment.get(k)).num;
/*      */           } 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */           
/*  787 */           menuElements.add(new ButtonArmyBattle("" + tUnits, numOfRegiments, (Game.getProvince(((InGame_Armies.SortedArmies)sortedArmies.get(j)).iProvinceID).getArmy(((InGame_Armies.SortedArmies)sortedArmies.get(j)).iArmyID)).civID, buttonX + extraX, buttonY, ((ArmyRegiment)(Game.getProvince(((InGame_Armies.SortedArmies)sortedArmies.get(j)).iProvinceID).getArmy(((InGame_Armies.SortedArmies)sortedArmies.get(j)).iArmyID)).lArmyRegiment.get(k)).uID, ((ArmyRegiment)(Game.getProvince(((InGame_Armies.SortedArmies)sortedArmies.get(j)).iProvinceID).getArmy(((InGame_Armies.SortedArmies)sortedArmies.get(j)).iArmyID)).lArmyRegiment.get(k)).aID, false)
/*      */               {
/*      */                 public void actionElement() {}
/*      */               });
/*      */           
/*  792 */           buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*      */         } 
/*      */         
/*  795 */         buttonY = ((MenuElement)menuElements.get(menuElements.size() - 1)).getPosY() + ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding + CFG.PADDING;
/*      */         
/*  797 */         menuElements.add(new TextArmies(Game.lang.get("Army"), 
/*  798 */               CFG.getNumberWithSpaces("" + (Game.getProvince(((InGame_Armies.SortedArmies)sortedArmies.get(j)).iProvinceID).getArmy(((InGame_Armies.SortedArmies)sortedArmies.get(j)).iArmyID)).iArmy), paddingLeft + extraX, tTitleY, 
/*      */               
/*  800 */               Math.max(buttonX, menuWidth - paddingLeft * 2), CFG.TEXT_HEIGHT + CFG.PADDING * 5, 
/*  801 */               (Game.getProvince(((InGame_Armies.SortedArmies)sortedArmies.get(j)).iProvinceID).getArmy(((InGame_Armies.SortedArmies)sortedArmies.get(j)).iArmyID)).key, (Game.getProvince(((InGame_Armies.SortedArmies)sortedArmies.get(j)).iProvinceID).getArmy(((InGame_Armies.SortedArmies)sortedArmies.get(j)).iArmyID)).civID, ((InGame_Armies.SortedArmies)sortedArmies.get(j)).iProvinceID, menuWidth - paddingLeft * 2)
/*      */             {
/*      */               public void actionElement() {}
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */               
/*      */               public void buildElementHover() {
/*  810 */                 this.menuElementHover = null;
/*      */               }
/*      */             });
/*      */         
/*  814 */         buttonX = paddingLeft;
/*      */       } 
/*      */     } 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  823 */     menuElements.add(new Text_Title_v2Center(Game.lang.get("Technology"), -1, Images.boxTitleBORDERWIDTH, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 6));
/*      */     
/*  825 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */ 
/*      */     
/*  828 */     menuElements.add(new ButtonStatsRectIMG_Bonuses_Style(Game.lang
/*  829 */           .get("UnlockedTechnologies") + ": ", "" + 
/*  830 */           CFG.getNumberWithSpaces("" + Game.getCiv(iCivID).getResearchedTechnologies()), Game_Calendar.IMG_TECHNOLOGY, paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.BUTTON_HEIGHT3, 
/*      */           
/*  832 */           ImageManager.getImage(Images.gold).getWidth())
/*      */         {
/*      */           public Color getColorBonus()
/*      */           {
/*  836 */             return Colors.HOVER_GOLD;
/*      */           }
/*      */           
/*      */           protected void drawButtonBG_Animation(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {}
/*      */         });
/*  841 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */     
/*  843 */     menuElements.add(new ButtonStatsRectIMG_Bonuses_Style(Game.lang
/*  844 */           .get("ResearchPerMonth") + ": ", "" + 
/*  845 */           CFG.getPrecision2((Game.getCiv(iCivID)).fResearchPerMonth, 100), Game_Calendar.IMG_TECHNOLOGY, paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.BUTTON_HEIGHT3, 
/*      */           
/*  847 */           ImageManager.getImage(Images.gold).getWidth())
/*      */         {
/*      */           public Color getColorBonus()
/*      */           {
/*  851 */             return Colors.HOVER_GOLD;
/*      */           }
/*      */           
/*      */           protected void drawButtonBG_Animation(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {}
/*      */         });
/*  856 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */     
/*  858 */     int techID = -1;
/*      */     
/*  860 */     if (Game.getCiv(iCivID).getActiveTechResearch() >= 0) {
/*  861 */       techID = Game.getCiv(iCivID).getActiveTechResearch();
/*      */     }
/*  863 */     else if (Game.getCiv(iCivID).getAlternativeTechResearch() >= 0) {
/*  864 */       techID = Game.getCiv(iCivID).getAlternativeTechResearch();
/*      */     } 
/*  866 */     buttonX = paddingLeft;
/*      */     
/*  868 */     if (techID >= 0) {
/*  869 */       int statW = menuWidth - paddingLeft * 2 - CFG.PADDING * 3 - ImageManager.getImage(Images.techGray).getWidth();
/*      */       
/*  871 */       menuElements.add(new TextIcon2("" + CFG.getPrecision2(TechnologyTree.getResearchCost(techID, iCivID), 10), Game_Calendar.IMG_TECHNOLOGY, buttonX, buttonY, statW, ImageManager.getImage(Images.techGray).getHeight())
/*      */           {
/*      */             public void buildElementHover() {
/*  874 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  875 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */               
/*  877 */               nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("ResearchCost") + ": ", CFG.FONT_BOLD));
/*  878 */               nData.add(new MenuElement_HoverElement_Type_TextTitle(getText(), CFG.FONT_BOLD, Colors.COLOR_TEXT_RESEARCH));
/*  879 */               nData.add(new MenuElement_HoverElement_Type_ImageTitle(Game_Calendar.IMG_TECHNOLOGY, CFG.PADDING, 0));
/*  880 */               nElements.add(new MenuElement_HoverElement(nData));
/*  881 */               nData.clear();
/*      */               
/*  883 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*      */             }
/*      */ 
/*      */             
/*      */             public int getTextH() {
/*  888 */               return CFG.TEXT_HEIGHT + CFG.PADDING * 4;
/*      */             }
/*      */           });
/*      */       
/*  892 */       buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*      */       
/*  894 */       menuElements.add(new ButtonTechnology(Images.techBlue, techID, buttonX, buttonY, false, -1, iCivID)
/*      */           {
/*      */             public void actionElement() {}
/*      */           });
/*      */     } 
/*      */ 
/*      */     
/*  901 */     buttonX = paddingLeft;
/*  902 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  908 */     menuElements.add(new Text_Title_v2Center(Game.lang.get("More"), -1, Images.boxTitleBORDERWIDTH, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 6));
/*      */     
/*  910 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */     
/*  912 */     if (Game.getCiv(iCivID).getNukes() > 0 || (Game.getCiv(iCivID)).canBuildNuke) {
/*  913 */       menuElements.add(new ButtonStatsRectIMG_Bonuses_Style(Game.lang
/*  914 */             .get("AtomicBombs") + ": ", "" + 
/*  915 */             CFG.getNumberWithSpaces("" + CFG.getPrecision2(Game.getCiv(iCivID).getNukes(), 1)), Images.nuke, paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.BUTTON_HEIGHT3, 
/*      */             
/*  917 */             ImageManager.getImage(Images.gold).getWidth())
/*      */           {
/*      */             public Color getColorBonus()
/*      */             {
/*  921 */               return Colors.HOVER_GOLD;
/*      */             }
/*      */             
/*      */             protected void drawButtonBG_Animation(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {}
/*      */           });
/*  926 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */     } 
/*      */     
/*  929 */     menuElements.add(new ButtonStatsRectIMG_Bonuses_Style(Game.lang
/*  930 */           .get("LegacyPoints") + ": ", "" + 
/*  931 */           CFG.getNumberWithSpaces("" + CFG.getPrecision2((Game.getCiv(iCivID)).fLegacy, 1)), Images.legacy, paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.BUTTON_HEIGHT3, 
/*      */           
/*  933 */           ImageManager.getImage(Images.gold).getWidth())
/*      */         {
/*      */           public Color getColorBonus()
/*      */           {
/*  937 */             return Colors.HOVER_GOLD;
/*      */           }
/*      */           
/*      */           protected void drawButtonBG_Animation(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {}
/*      */         });
/*  942 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */     
/*  944 */     menuElements.add(new ButtonStatsRectIMG_Bonuses_Style(Game.lang
/*  945 */           .get("Loans") + ": ", "" + 
/*  946 */           (Game.getCiv(iCivID)).iLoansSize + " / " + Game.getLoanMaxNumber(iCivID), Images.loan, paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.BUTTON_HEIGHT3, 
/*      */           
/*  948 */           ImageManager.getImage(Images.gold).getWidth())
/*      */         {
/*      */           public Color getColorBonus()
/*      */           {
/*  952 */             return Colors.HOVER_GOLD;
/*      */           }
/*      */           
/*      */           protected void drawButtonBG_Animation(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {}
/*      */         });
/*  957 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */ 
/*      */ 
/*      */     
/*  961 */     menuY += InGame_CourtOptions.menuH;
/*  962 */     int menuHeight = Math.min(buttonY, CFG.GAME_HEIGHT - menuY - CFG.PADDING * 3);
/*      */     
/*  964 */     menuElements.add(new Empty(0, 0, menuWidth, Math.max(buttonY, menuHeight)));
/*      */     
/*  966 */     initMenu(null, menuX, menuY, menuWidth, menuHeight, menuElements, false, false);
/*      */     
/*  968 */     this.drawScrollPositionAlways = false;
/*      */     
/*  970 */     Game.menuManager.setInGame_CivOptions_Title(Game.lang.get("EspionageReports"));
/*      */   }
/*      */ 
/*      */   
/*      */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/*  975 */     if (InGame_Court.lTime + 60L >= CFG.currentTimeMillis) {
/*  976 */       iTranslateX = iTranslateX - CFG.BUTTON_WIDTH + (int)(CFG.BUTTON_WIDTH * (float)(CFG.currentTimeMillis - InGame_Court.lTime) / 60.0F);
/*      */     }
/*      */     
/*  979 */     Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() - InGame_CourtOptions.menuH + iTranslateY, getWidth(), getHeight() + InGame_CourtOptions.menuH + CFG.PADDING);
/*  980 */     Renderer.drawMenusBox(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight() + CFG.PADDING, false, Images.insideTop500, Images.insideBot500);
/*  981 */     ImageManager.getImage(Images.rulerOver).draw2(oSB, getPosX() + getWidth() / 2 - ImageManager.getImage(Images.rulerOver).getWidth() / 2 + iTranslateX, getPosY() + iTranslateY, getWidth(), Math.min(getHeight(), ImageManager.getImage(Images.rulerOver).getHeight()));
/*      */     
/*  983 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*      */     
/*  985 */     if (Game_Calendar.TURN_ID >= this.iReportEndTurnID) {
/*  986 */       InGame_Court.iActiveCivID = Game.player.iCivID;
/*  987 */       Game.menuManager.rebuildInGame_Court();
/*  988 */       Game.menuManager.setVisibleInGame_Court(true);
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public void setVisible(boolean visible) {
/*  994 */     super.setVisible(visible);
/*  995 */     InGame_Court.lTime = CFG.currentTimeMillis;
/*  996 */     InGame_Court.lTime2 = CFG.currentTimeMillis;
/*      */   }
/*      */ 
/*      */   
/*      */   public void onHovered() {
/* 1001 */     super.onHovered();
/* 1002 */     Game.menuManager.setOrderOfMenu_InGameCourt();
/*      */   }
/*      */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusInGame\Court\InGame_Court_Espionage.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */