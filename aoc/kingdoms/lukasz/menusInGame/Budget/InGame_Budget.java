/*      */ package aoc.kingdoms.lukasz.menusInGame.Budget;
/*      */ 
/*      */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*      */ import aoc.kingdoms.lukasz.jakowski.Game;
/*      */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*      */ import aoc.kingdoms.lukasz.jakowski.Game_Ages;
/*      */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*      */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*      */ import aoc.kingdoms.lukasz.jakowski.SoundsManager;
/*      */ import aoc.kingdoms.lukasz.map.Loan;
/*      */ import aoc.kingdoms.lukasz.map.ResourcesManager;
/*      */ import aoc.kingdoms.lukasz.map.WondersManager;
/*      */ import aoc.kingdoms.lukasz.map.allianceHRE.Alliance;
/*      */ import aoc.kingdoms.lukasz.map.allianceHRE.HREManager;
/*      */ import aoc.kingdoms.lukasz.map.civilization.CivilizationRanking;
/*      */ import aoc.kingdoms.lukasz.map.diplomacy.DiplomacyManager;
/*      */ import aoc.kingdoms.lukasz.menu.ClickAnimation;
/*      */ import aoc.kingdoms.lukasz.menu.Colors;
/*      */ import aoc.kingdoms.lukasz.menu.Menu;
/*      */ import aoc.kingdoms.lukasz.menu.MenuManager;
/*      */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitle;
/*      */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitleIMG_FlagCenter;
/*      */ import aoc.kingdoms.lukasz.menu_element.Empty;
/*      */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*      */ import aoc.kingdoms.lukasz.menu_element.Status;
/*      */ import aoc.kingdoms.lukasz.menu_element.button.ButtonGame;
/*      */ import aoc.kingdoms.lukasz.menu_element.button.ButtonStatsBudget;
/*      */ import aoc.kingdoms.lukasz.menu_element.button.ButtonStatsBudget_Balance;
/*      */ import aoc.kingdoms.lukasz.menu_element.button.ButtonStatsBudget_Balance_Spy;
/*      */ import aoc.kingdoms.lukasz.menu_element.button.ButtonStatsBudget_Icon;
/*      */ import aoc.kingdoms.lukasz.menu_element.button.ButtonStatsBudget_Right2;
/*      */ import aoc.kingdoms.lukasz.menu_element.graph.Graph;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Button_TextBonus;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Empty;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_FlagCiv_Title;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Graph;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Image;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle_BG;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Line;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Resource;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text_Desc;
/*      */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_Title_Diplomacy;
/*      */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_Title_v2;
/*      */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_Title_v2_TextLR;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Court.InGame_CourtOptions2;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Info.InGame_Info;
/*      */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*      */ import aoc.kingdoms.lukasz.textures.Images;
/*      */ import com.badlogic.gdx.graphics.Color;
/*      */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*      */ import java.util.ArrayList;
/*      */ import java.util.List;
/*      */ 
/*      */ public class InGame_Budget extends Menu {
/*      */   protected static final int ANIMATION_TIME = 60;
/*   63 */   public static long lTime = 0L;
/*      */   public int iActiveCivID;
/*      */   
/*      */   public class ProvValue
/*      */   {
/*      */     public int iProvinceID;
/*      */     public float fValue;
/*      */     
/*      */     public ProvValue(int iProvinceID, float fValue) {
/*   72 */       this.iProvinceID = iProvinceID;
/*   73 */       this.fValue = fValue;
/*      */     }
/*      */   }
/*      */   
/*      */   public InGame_Budget() {
/*   78 */     List<MenuElement> menuElements = new ArrayList<>();
/*      */     
/*   80 */     int paddingLeft = Images.boxTitleBORDERWIDTH + CFG.PADDING * 2;
/*      */     
/*   82 */     int menuWidth = ImageManager.getImage(Images.insideTop500).getWidth();
/*      */     
/*   84 */     int menuX = InGame_CourtOptions2.getOtherMenuPosX_2();
/*   85 */     int menuY = ImageManager.getImage(Images.flagBG).getHeight() + Renderer.boxBGExtraY + CFG.PADDING + ImageManager.getImage(Images.title500).getHeight();
/*      */     
/*   87 */     int buttonYPadding = CFG.PADDING * 2;
/*   88 */     int buttonX = paddingLeft;
/*   89 */     int buttonY = 0;
/*      */     
/*   91 */     this.iActiveCivID = Game.player.iCivID;
/*      */     
/*   93 */     int tIconMaxW = ImageManager.getImage(Images.gold).getWidth() + CFG.PADDING * 4 + CFG.PADDING / 2;
/*   94 */     int tButtonH = CFG.TEXT_HEIGHT + CFG.PADDING * 4;
/*   95 */     int tButtonH2 = CFG.BUTTON_HEIGHT * 4 / 5;
/*      */     
/*   97 */     Renderer.glyphLayout.setText(Renderer.fontMain.get(CFG.FONT_BOLD), "+999 999");
/*   98 */     int tButtonRightW = (int)Renderer.glyphLayout.width + CFG.PADDING * 4 + CFG.PADDING / 2;
/*   99 */     int tButtonW = menuWidth - paddingLeft * 2 - CFG.PADDING - tButtonRightW;
/*      */     
/*  101 */     int iRow = 0;
/*      */ 
/*      */     
/*  104 */     menuElements.add(new Text_Title_Diplomacy(Game.lang.get("Budget"), Images.boxTitleBORDERWIDTH, buttonY, (menuWidth - Images.boxTitleBORDERWIDTH * 2) / 2, CFG.BUTTON_HEIGHT4, true)
/*      */         {
/*      */           public void actionElement() {
/*  107 */             Game.menuManager.rebuildInGame_BudgetBalanceProvinces();
/*      */           }
/*      */ 
/*      */           
/*      */           public void buildElementHover() {
/*  112 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  113 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */             
/*  115 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(getText(), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/*  116 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.gold, CFG.PADDING, 0));
/*  117 */             nElements.add(new MenuElement_HoverElement(nData));
/*  118 */             nData.clear();
/*      */             
/*  120 */             this.menuElementHover = new MenuElement_Hover(nElements, true);
/*      */           }
/*      */ 
/*      */           
/*      */           public int getSFX() {
/*  125 */             return Game.soundsManager.getTab();
/*      */           }
/*      */         });
/*  128 */     menuElements.add(new Text_Title_Diplomacy(Game.lang.get("Provinces"), Images.boxTitleBORDERWIDTH + (menuWidth - Images.boxTitleBORDERWIDTH * 2) / 2, buttonY, (menuWidth - Images.boxTitleBORDERWIDTH * 2) / 2, CFG.BUTTON_HEIGHT4, false)
/*      */         {
/*      */           public void actionElement() {
/*  131 */             Game.menuManager.rebuildInGame_BudgetBalanceProvinces();
/*      */           }
/*      */ 
/*      */           
/*      */           public void buildElementHover() {
/*  136 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  137 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */             
/*  139 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(getText(), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/*  140 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.provinces, CFG.PADDING, 0));
/*  141 */             nElements.add(new MenuElement_HoverElement(nData));
/*  142 */             nData.clear();
/*      */             
/*  144 */             this.menuElementHover = new MenuElement_Hover(nElements, true);
/*      */           }
/*      */ 
/*      */           
/*      */           public int getSFX() {
/*  149 */             return Game.soundsManager.getTab();
/*      */           }
/*      */         });
/*  152 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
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
/*  286 */     float fGold = (Game.getCiv(this.iActiveCivID)).fGold;
/*  287 */     menuElements.add(new ButtonStatsBudget_Balance_Spy(Game.lang.get("Treasury") + ": ", ((fGold > 0.0F) ? "" : "") + CFG.getPrecision2(fGold, 100), Images.gold, paddingLeft, buttonY, menuWidth - paddingLeft * 2, Math.max(CFG.TEXT_HEIGHT, ImageManager.getImage(Images.gold).getHeight()) + CFG.PADDING * 6)
/*      */         {
/*      */           public void buildElementHover() {
/*  290 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  291 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */             
/*  293 */             nData.add(new MenuElement_HoverElement_Type_FlagCiv_Title(InGame_Budget.this.iActiveCivID, CivilizationRanking.getCivilizationRank_Name((Game.getCiv(InGame_Budget.this.iActiveCivID)).iCivRankID)));
/*  294 */             nElements.add(new MenuElement_HoverElement(nData));
/*  295 */             nData.clear();
/*      */             
/*  297 */             float fVal = (Game.getCiv(InGame_Budget.this.iActiveCivID)).fGold;
/*  298 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Treasury") + ": ", "" + ((fVal > 0.0F) ? "" : "") + CFG.getPrecision2(fVal, 100), Images.gold, CFG.FONT_REGULAR, CFG.FONT_BOLD, Colors.HOVER_LEFT, (fVal == 0.0F) ? Colors.COLOR_TEXT_MODIFIER_NEUTRAL : ((fVal > 0.0F) ? Colors.COLOR_TEXT_MODIFIER_POSITIVE : Colors.COLOR_TEXT_MODIFIER_NEGATIVE)));
/*  299 */             nElements.add(new MenuElement_HoverElement(nData));
/*  300 */             nData.clear();
/*      */             
/*  302 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*      */           }
/*      */ 
/*      */           
/*      */           public String getText2() {
/*  307 */             if (this.lastValue != (Game.getCiv(InGame_Budget.this.iActiveCivID)).fGold) {
/*  308 */               float fGold = (Game.getCiv(InGame_Budget.this.iActiveCivID)).fGold;
/*      */               
/*  310 */               setText2(((fGold >= 100000.0F) ? CFG.getShortNumber((int)fGold) : ((fGold >= 1000.0F) ? CFG.getNumberWithSpaces("" + (int)fGold) : CFG.getPrecision2(fGold, (fGold >= 100.0F) ? 10 : 100))) + " / " + CFG.getNumberWithSpaces("" + CFG.getPrecision2(Game.getMaxAmountOfGold(Game.player.iCivID), 1)));
/*  311 */               this.lastValue = fGold;
/*      */               
/*  313 */               if (fGold == 0.0F) {
/*  314 */                 this.nColor = Colors.COLOR_TEXT_MODIFIER_NEUTRAL;
/*  315 */                 this.nColorH = Colors.COLOR_TEXT_MODIFIER_NEUTRAL_HOVER;
/*  316 */                 this.nColorA = Colors.COLOR_TEXT_MODIFIER_NEUTRAL_ACTIVE;
/*  317 */               } else if (fGold > 0.0F) {
/*  318 */                 this.nColor = Colors.COLOR_TEXT_MODIFIER_POSITIVE;
/*  319 */                 this.nColorH = Colors.COLOR_TEXT_MODIFIER_POSITIVE_HOVER;
/*  320 */                 this.nColorA = Colors.COLOR_TEXT_MODIFIER_POSITIVE_ACTIVE;
/*      */               } else {
/*  322 */                 this.nColor = Colors.COLOR_TEXT_MODIFIER_NEGATIVE;
/*  323 */                 this.nColorH = Colors.COLOR_TEXT_MODIFIER_NEGATIVE_HOVER;
/*  324 */                 this.nColorA = Colors.COLOR_TEXT_MODIFIER_NEGATIVE_ACTIVE;
/*      */               } 
/*      */             } 
/*      */             
/*  328 */             return this.sText2;
/*      */           }
/*      */         });
/*  331 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */     
/*  333 */     fGold = Game.getCiv(this.iActiveCivID).getBalance();
/*  334 */     menuElements.add(new ButtonStatsBudget_Balance(Game.lang.get("Balance") + ": ", ((fGold > 0.0F) ? "+" : "") + CFG.getPrecision2(fGold, 100), Images.gold, paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 10)
/*      */         {
/*      */           public void buildElementHover() {
/*  337 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  338 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */             
/*  340 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("Balance") + ": " + Game.lang.get("Provinces"), Colors.HOVER_GOLD));
/*  341 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.provinces, CFG.PADDING, 0));
/*  342 */             nElements.add(new MenuElement_HoverElement(nData));
/*  343 */             nData.clear();
/*      */             
/*  345 */             float fVal = Game.getCiv(Game.player.iCivID).getBalance();
/*  346 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Balance") + ": ", "" + ((fVal > 0.0F) ? "+" : "") + CFG.getPrecision2(fVal, 100), Images.gold, CFG.FONT_REGULAR, CFG.FONT_BOLD, Colors.HOVER_LEFT, (fVal == 0.0F) ? Colors.COLOR_TEXT_MODIFIER_NEUTRAL : ((fVal > 0.0F) ? Colors.COLOR_TEXT_MODIFIER_POSITIVE : Colors.COLOR_TEXT_MODIFIER_NEGATIVE)));
/*  347 */             nElements.add(new MenuElement_HoverElement(nData));
/*  348 */             nData.clear();
/*      */             
/*      */             try {
/*  351 */               nData.add(new MenuElement_HoverElement_Type_Empty());
/*  352 */               nElements.add(new MenuElement_HoverElement(nData));
/*  353 */               nData.clear();
/*      */               
/*  355 */               nData.add(new MenuElement_HoverElement_Type_Graph(Game.lang.get("Balance"), Graph.GraphType.PLAYER_BALANCE, true));
/*  356 */               nElements.add(new MenuElement_HoverElement(nData));
/*  357 */               nData.clear();
/*  358 */             } catch (Exception ex) {
/*  359 */               CFG.exceptionStack(ex);
/*      */             } 
/*      */             
/*  362 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*      */           }
/*      */ 
/*      */           
/*      */           public void actionElement() {
/*  367 */             Game.menuManager.rebuildInGame_BudgetBalanceProvinces();
/*      */           }
/*      */         });
/*  370 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */     
/*  372 */     menuElements.add(new ButtonStatsBudget_Right2("+" + CFG.getPrecision2((Game.getCiv(Game.player.iCivID)).fTotalIncomePerMonth + (Game.getCiv(this.iActiveCivID)).civBonuses.MonthlyIncome, 100), paddingLeft + tButtonW + CFG.PADDING, buttonY + 1 + (int)Math.ceil(((CFG.TEXT_HEIGHT + CFG.PADDING * 6 - tButtonH) / 2.0F)), tButtonRightW, tButtonH)
/*      */         {
/*      */           public String getTextToDraw() {
/*  375 */             if (this.lastValue != (Game.getCiv(Game.player.iCivID)).fTotalIncomePerMonth + (Game.getCiv(InGame_Budget.this.iActiveCivID)).civBonuses.MonthlyIncome) {
/*  376 */               float fVal = (Game.getCiv(Game.player.iCivID)).fTotalIncomePerMonth + (Game.getCiv(InGame_Budget.this.iActiveCivID)).civBonuses.MonthlyIncome;
/*      */               
/*  378 */               if (fVal >= 1000.0F) {
/*  379 */                 setText(((fVal > 0.0F) ? "+" : "") + CFG.getNumberWithSpaces("" + (int)fVal));
/*      */               } else {
/*      */                 
/*  382 */                 setText(((fVal > 0.0F) ? "+" : "") + CFG.getPrecision2(fVal, 100));
/*      */               } 
/*      */               
/*  385 */               this.lastValue = fVal;
/*      */               
/*  387 */               if (fVal == 0.0F) {
/*  388 */                 this.nColor = Colors.COLOR_TEXT_MODIFIER_NEUTRAL;
/*  389 */                 this.nColorH = Colors.COLOR_TEXT_MODIFIER_NEUTRAL_HOVER;
/*  390 */                 this.nColorA = Colors.COLOR_TEXT_MODIFIER_NEUTRAL_ACTIVE;
/*  391 */               } else if (fVal > 0.0F) {
/*  392 */                 this.nColor = Colors.COLOR_TEXT_MODIFIER_POSITIVE;
/*  393 */                 this.nColorH = Colors.COLOR_TEXT_MODIFIER_POSITIVE_HOVER;
/*  394 */                 this.nColorA = Colors.COLOR_TEXT_MODIFIER_POSITIVE_ACTIVE;
/*      */               } else {
/*  396 */                 this.nColor = Colors.COLOR_TEXT_MODIFIER_NEGATIVE;
/*  397 */                 this.nColorH = Colors.COLOR_TEXT_MODIFIER_NEGATIVE_HOVER;
/*  398 */                 this.nColorA = Colors.COLOR_TEXT_MODIFIER_NEGATIVE_ACTIVE;
/*      */               } 
/*      */             } 
/*      */             
/*  402 */             return super.getTextToDraw();
/*      */           }
/*      */         });
/*  405 */     menuElements.add(new Text_Title_v2(Game.lang.get("MonthlyIncome"), CFG.FONT_BOLD, CFG.BUTTON_WIDTH / 4, Images.boxTitleBORDERWIDTH, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 6));
/*      */ 
/*      */     
/*  408 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */ 
/*      */     
/*  411 */     menuElements.add(new ButtonStatsBudget(Game.lang.get("TaxationLevel"), Images.tax, paddingLeft, buttonY, menuWidth - paddingLeft * 2 - CFG.PADDING * 3 - tButtonH2 * 3, tButtonH2, tIconMaxW, (iRow++ % 2 == 0))
/*      */         {
/*      */           public void actionElement() {
/*  414 */             Game.menuManager.rebuildInGame_BudgetIncomeProvinces();
/*      */           }
/*      */ 
/*      */           
/*      */           public void buildElementHover() {
/*  419 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  420 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */             
/*  422 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("Income") + ": " + Game.lang.get("Provinces"), Colors.HOVER_GOLD));
/*  423 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.provinces, CFG.PADDING, 0));
/*  424 */             nElements.add(new MenuElement_HoverElement(nData));
/*  425 */             nData.clear();
/*      */             
/*  427 */             this.menuElementHover = new MenuElement_Hover(nElements, true);
/*      */           }
/*      */         });
/*  430 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*      */     
/*  432 */     menuElements.add(new ButtonStatsBudget_Icon(Images.gold, buttonX, buttonY, tButtonH2, tButtonH2, 0)
/*      */         {
/*      */           public int getSFX() {
/*  435 */             return SoundsManager.SOUND_GOLD_LEVEL_0;
/*      */           }
/*      */ 
/*      */           
/*      */           public boolean isLeveLActive() {
/*  440 */             return (this.iLevel == Game.getCiv(Game.player.iCivID).getTaxationLevel());
/*      */           }
/*      */ 
/*      */           
/*      */           public void actionElement() {
/*  445 */             Game.getCiv(Game.player.iCivID).updateTaxationLevel(0);
/*      */             
/*  447 */             MenuManager.addClickAnimation(new ClickAnimation(getPosX() + getWidth() / 2 + InGame_Budget.this.getMenuPosX(), getPosY() + getHeight() / 2 + InGame_Budget.this.getMenuPosY(), getWidth(), getHeight())
/*      */                 {
/*      */                   public Color getColor() {
/*  450 */                     return Colors.HOVER_GOLD;
/*      */                   }
/*      */                 });
/*      */           }
/*      */         });
/*  455 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*      */     
/*  457 */     menuElements.add(new ButtonStatsBudget_Icon(Images.gold, buttonX, buttonY, tButtonH2, tButtonH2, 1)
/*      */         {
/*      */           public int getSFX() {
/*  460 */             return SoundsManager.SOUND_GOLD_LEVEL_1;
/*      */           }
/*      */ 
/*      */           
/*      */           public boolean isLeveLActive() {
/*  465 */             return (this.iLevel == Game.getCiv(Game.player.iCivID).getTaxationLevel());
/*      */           }
/*      */ 
/*      */           
/*      */           public void actionElement() {
/*  470 */             Game.getCiv(Game.player.iCivID).updateTaxationLevel(1);
/*      */             
/*  472 */             MenuManager.addClickAnimation(new ClickAnimation(getPosX() + getWidth() / 2 + InGame_Budget.this.getMenuPosX(), getPosY() + getHeight() / 2 + InGame_Budget.this.getMenuPosY(), getWidth(), getHeight())
/*      */                 {
/*      */                   public Color getColor() {
/*  475 */                     return Colors.HOVER_GOLD;
/*      */                   }
/*      */                 });
/*      */           }
/*      */         });
/*  480 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*      */     
/*  482 */     menuElements.add(new ButtonStatsBudget_Icon(Images.gold, buttonX, buttonY, tButtonH2, tButtonH2, 2)
/*      */         {
/*      */           public int getSFX() {
/*  485 */             return SoundsManager.SOUND_GOLD_LEVEL_2;
/*      */           }
/*      */ 
/*      */           
/*      */           public boolean isLeveLActive() {
/*  490 */             return (this.iLevel == Game.getCiv(Game.player.iCivID).getTaxationLevel());
/*      */           }
/*      */ 
/*      */           
/*      */           public void actionElement() {
/*  495 */             Game.getCiv(Game.player.iCivID).updateTaxationLevel(2);
/*      */             
/*  497 */             MenuManager.addClickAnimation(new ClickAnimation(getPosX() + getWidth() / 2 + InGame_Budget.this.getMenuPosX(), getPosY() + getHeight() / 2 + InGame_Budget.this.getMenuPosY(), getWidth(), getHeight())
/*      */                 {
/*      */                   public Color getColor() {
/*  500 */                     return Colors.HOVER_GOLD;
/*      */                   }
/*      */                 });
/*      */           }
/*      */ 
/*      */           
/*      */           protected void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/*  507 */             if (isLeveLActive()) {
/*  508 */               oSB.setColor(1.0F, 1.0F, 1.0F, isLeveLActive() ? 1.0F : (getIsHovered() ? 0.65F : 0.15F));
/*  509 */               ImageManager.getImage(Images.revolutionRisk).draw(oSB, getPosX() + getWidth() / 2 - ImageManager.getImage(Images.revolutionRisk).getWidth() / 2 + iTranslateX, getPosY() + (getHeight() - ImageManager.getImage(Images.revolutionRisk).getHeight()) / 2 + iTranslateY, ImageManager.getImage(Images.revolutionRisk).getWidth(), ImageManager.getImage(Images.revolutionRisk).getHeight());
/*  510 */               oSB.setColor(Color.WHITE);
/*      */             } else {
/*      */               
/*  513 */               super.drawText(oSB, iTranslateX, iTranslateY, isActive);
/*      */             } 
/*      */           }
/*      */         });
/*  517 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*      */     
/*  519 */     buttonX = paddingLeft;
/*  520 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  525 */     fGold = Game.getCiv(this.iActiveCivID).getIncomeTaxation();
/*  526 */     menuElements.add(new ButtonStatsBudget(Game.lang.get("IncomeTaxation"), Images.tax, paddingLeft, buttonY, tButtonW, tButtonH, tIconMaxW, (iRow++ % 2 == 0))
/*      */         {
/*      */           public void actionElement() {
/*  529 */             Game.menuManager.rebuildInGame_BudgetIncomeTaxation();
/*      */           }
/*      */ 
/*      */           
/*      */           public void buildElementHover() {
/*  534 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  535 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */             
/*  537 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("MonthlyIncomeTaxation"), Colors.HOVER_GOLD));
/*  538 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.tax, CFG.PADDING, 0));
/*  539 */             nElements.add(new MenuElement_HoverElement(nData));
/*  540 */             nData.clear();
/*      */             
/*  542 */             this.menuElementHover = new MenuElement_Hover(nElements, true);
/*      */           }
/*      */         });
/*  545 */     menuElements.add(new ButtonStatsBudget_Right2(((fGold > 0.0F) ? "+" : "") + CFG.getPrecision2(fGold, 100), paddingLeft + tButtonW + CFG.PADDING, buttonY, tButtonRightW, tButtonH)
/*      */         {
/*      */           public String getTextToDraw() {
/*  548 */             if (this.lastValue != Game.getCiv(Game.player.iCivID).getIncomeTaxation()) {
/*  549 */               float fVal = Game.getCiv(Game.player.iCivID).getIncomeTaxation();
/*      */               
/*  551 */               if (fVal >= 1000.0F) {
/*  552 */                 setText(((fVal > 0.0F) ? "+" : "") + CFG.getNumberWithSpaces("" + (int)fVal));
/*      */               } else {
/*      */                 
/*  555 */                 setText(((fVal > 0.0F) ? "+" : "") + CFG.getPrecision2(fVal, 100));
/*      */               } 
/*      */               
/*  558 */               this.lastValue = fVal;
/*      */               
/*  560 */               if (fVal == 0.0F) {
/*  561 */                 this.nColor = Colors.COLOR_TEXT_MODIFIER_NEUTRAL;
/*  562 */                 this.nColorH = Colors.COLOR_TEXT_MODIFIER_NEUTRAL_HOVER;
/*  563 */                 this.nColorA = Colors.COLOR_TEXT_MODIFIER_NEUTRAL_ACTIVE;
/*      */               }
/*  565 */               else if (fVal > 0.0F) {
/*  566 */                 this.nColor = Colors.COLOR_TEXT_MODIFIER_POSITIVE;
/*  567 */                 this.nColorH = Colors.COLOR_TEXT_MODIFIER_POSITIVE_HOVER;
/*  568 */                 this.nColorA = Colors.COLOR_TEXT_MODIFIER_POSITIVE_ACTIVE;
/*      */               } else {
/*  570 */                 this.nColor = Colors.COLOR_TEXT_MODIFIER_NEGATIVE;
/*  571 */                 this.nColorH = Colors.COLOR_TEXT_MODIFIER_NEGATIVE_HOVER;
/*  572 */                 this.nColorA = Colors.COLOR_TEXT_MODIFIER_NEGATIVE_ACTIVE;
/*      */               } 
/*      */             } 
/*      */             
/*  576 */             return super.getTextToDraw();
/*      */           }
/*      */ 
/*      */           
/*      */           public void buildElementHover() {
/*  581 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  582 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */             
/*  584 */             float fGold = Game.getCiv(InGame_Budget.this.iActiveCivID).getIncomeTaxation();
/*  585 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("IncomeTaxation") + ": ", ((fGold > 0.0F) ? "+" : "") + CFG.getPrecision2(fGold, 100), Images.gold, CFG.FONT_BOLD, CFG.FONT_BOLD, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/*  586 */             nElements.add(new MenuElement_HoverElement(nData));
/*  587 */             nData.clear();
/*      */             
/*  589 */             nData.add(new MenuElement_HoverElement_Type_Line());
/*  590 */             nElements.add(new MenuElement_HoverElement(nData));
/*  591 */             nData.clear();
/*      */             
/*  593 */             List<InGame_Budget.ProvValue> tProvinces = new ArrayList<>();
/*      */             
/*  595 */             for (int i = 0; i < Game.getCiv(Game.player.iCivID).getNumOfProvinces(); i++) {
/*  596 */               tProvinces.add(new InGame_Budget.ProvValue(Game.getCiv(Game.player.iCivID).getProvinceID(i), Game.getIncomePopulationTaxation(Game.getCiv(Game.player.iCivID).getProvinceID(i))));
/*      */             }
/*      */             
/*  599 */             int tAdded = 0;
/*      */             
/*  601 */             while (tProvinces.size() > 0 && tAdded++ < 10) {
/*  602 */               int bestID = 0;
/*      */               
/*  604 */               for (int j = tProvinces.size() - 1; j > 0; j--) {
/*  605 */                 if (((InGame_Budget.ProvValue)tProvinces.get(j)).fValue > ((InGame_Budget.ProvValue)tProvinces.get(bestID)).fValue) {
/*  606 */                   bestID = j;
/*      */                 }
/*      */               } 
/*      */               
/*  610 */               if (((InGame_Budget.ProvValue)tProvinces.get(bestID)).fValue == 0.0F) {
/*      */                 break;
/*      */               }
/*      */               
/*  614 */               nData.add(new MenuElement_HoverElement_Type_Text("" + tAdded + ". ", CFG.FONT_REGULAR_SMALL, Colors.HOVER_LEFT2));
/*  615 */               nData.add(new MenuElement_HoverElement_Type_Text(Game.getProvince(((InGame_Budget.ProvValue)tProvinces.get(bestID)).iProvinceID).getProvinceName() + ": ", CFG.FONT_REGULAR_SMALL));
/*  616 */               nData.add(new MenuElement_HoverElement_Type_Text(((((InGame_Budget.ProvValue)tProvinces.get(bestID)).fValue > 0.0F) ? "+" : "") + CFG.getPrecision2(((InGame_Budget.ProvValue)tProvinces.get(bestID)).fValue, 100), CFG.FONT_BOLD_SMALL, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/*  617 */               nData.add(new MenuElement_HoverElement_Type_Image(Images.gold, CFG.PADDING, 0));
/*  618 */               nElements.add(new MenuElement_HoverElement(nData));
/*  619 */               nData.clear();
/*      */               
/*  621 */               tProvinces.remove(bestID);
/*      */             } 
/*      */             
/*  624 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*      */           }
/*      */         });
/*  627 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */     
/*  629 */     fGold = Game.getCiv(this.iActiveCivID).getIncomeEconomy();
/*  630 */     menuElements.add(new ButtonStatsBudget(Game.lang.get("Economy"), Game_Calendar.IMG_ECONOMY, paddingLeft, buttonY, tButtonW, tButtonH, tIconMaxW, (iRow++ % 2 == 0))
/*      */         {
/*      */           public void actionElement() {
/*  633 */             Game.menuManager.rebuildInGame_BudgetIncomeEconomy();
/*      */           }
/*      */ 
/*      */           
/*      */           public void buildElementHover() {
/*  638 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  639 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */             
/*  641 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("MonthlyIncomeEconomy"), Colors.HOVER_GOLD));
/*  642 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Game_Calendar.IMG_ECONOMY, CFG.PADDING, 0));
/*  643 */             nElements.add(new MenuElement_HoverElement(nData));
/*  644 */             nData.clear();
/*      */             
/*  646 */             this.menuElementHover = new MenuElement_Hover(nElements, true);
/*      */           }
/*      */         });
/*  649 */     menuElements.add(new ButtonStatsBudget_Right2(((fGold > 0.0F) ? "+" : "") + CFG.getPrecision2(fGold, 100), paddingLeft + tButtonW + CFG.PADDING, buttonY, tButtonRightW, tButtonH)
/*      */         {
/*      */           public String getTextToDraw() {
/*  652 */             if (this.lastValue != Game.getCiv(Game.player.iCivID).getIncomeEconomy()) {
/*  653 */               float fVal = Game.getCiv(Game.player.iCivID).getIncomeEconomy();
/*      */               
/*  655 */               if (fVal >= 1000.0F) {
/*  656 */                 setText(((fVal > 0.0F) ? "+" : "") + CFG.getNumberWithSpaces("" + (int)fVal));
/*      */               } else {
/*      */                 
/*  659 */                 setText(((fVal > 0.0F) ? "+" : "") + CFG.getPrecision2(fVal, 100));
/*      */               } 
/*      */               
/*  662 */               this.lastValue = fVal;
/*      */               
/*  664 */               if (fVal == 0.0F) {
/*  665 */                 this.nColor = Colors.COLOR_TEXT_MODIFIER_NEUTRAL;
/*  666 */                 this.nColorH = Colors.COLOR_TEXT_MODIFIER_NEUTRAL_HOVER;
/*  667 */                 this.nColorA = Colors.COLOR_TEXT_MODIFIER_NEUTRAL_ACTIVE;
/*      */               }
/*  669 */               else if (fVal > 0.0F) {
/*  670 */                 this.nColor = Colors.COLOR_TEXT_MODIFIER_POSITIVE;
/*  671 */                 this.nColorH = Colors.COLOR_TEXT_MODIFIER_POSITIVE_HOVER;
/*  672 */                 this.nColorA = Colors.COLOR_TEXT_MODIFIER_POSITIVE_ACTIVE;
/*      */               } else {
/*  674 */                 this.nColor = Colors.COLOR_TEXT_MODIFIER_NEGATIVE;
/*  675 */                 this.nColorH = Colors.COLOR_TEXT_MODIFIER_NEGATIVE_HOVER;
/*  676 */                 this.nColorA = Colors.COLOR_TEXT_MODIFIER_NEGATIVE_ACTIVE;
/*      */               } 
/*      */             } 
/*      */             
/*  680 */             return super.getTextToDraw();
/*      */           }
/*      */ 
/*      */           
/*      */           public void buildElementHover() {
/*  685 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  686 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */             
/*  688 */             float fGold = Game.getCiv(InGame_Budget.this.iActiveCivID).getIncomeEconomy();
/*  689 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Economy") + ": ", ((fGold > 0.0F) ? "+" : "") + CFG.getPrecision2(fGold, 100), Images.gold, CFG.FONT_BOLD, CFG.FONT_BOLD, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/*  690 */             nElements.add(new MenuElement_HoverElement(nData));
/*  691 */             nData.clear();
/*      */             
/*  693 */             nData.add(new MenuElement_HoverElement_Type_Line());
/*  694 */             nElements.add(new MenuElement_HoverElement(nData));
/*  695 */             nData.clear();
/*      */             
/*  697 */             List<InGame_Budget.ProvValue> tProvinces = new ArrayList<>();
/*      */             
/*  699 */             for (int i = 0; i < Game.getCiv(Game.player.iCivID).getNumOfProvinces(); i++) {
/*  700 */               tProvinces.add(new InGame_Budget.ProvValue(Game.getCiv(Game.player.iCivID).getProvinceID(i), Game.getIncomeFromEconomy(Game.getCiv(Game.player.iCivID).getProvinceID(i))));
/*      */             }
/*      */             
/*  703 */             int tAdded = 0;
/*      */             
/*  705 */             while (tProvinces.size() > 0 && tAdded++ < 10) {
/*  706 */               int bestID = 0;
/*      */               
/*  708 */               for (int j = tProvinces.size() - 1; j > 0; j--) {
/*  709 */                 if (((InGame_Budget.ProvValue)tProvinces.get(j)).fValue > ((InGame_Budget.ProvValue)tProvinces.get(bestID)).fValue) {
/*  710 */                   bestID = j;
/*      */                 }
/*      */               } 
/*      */               
/*  714 */               if (((InGame_Budget.ProvValue)tProvinces.get(bestID)).fValue == 0.0F) {
/*      */                 break;
/*      */               }
/*      */               
/*  718 */               nData.add(new MenuElement_HoverElement_Type_Text("" + tAdded + ". ", CFG.FONT_REGULAR_SMALL, Colors.HOVER_LEFT2));
/*  719 */               nData.add(new MenuElement_HoverElement_Type_Text("" + Game.getProvince(((InGame_Budget.ProvValue)tProvinces.get(bestID)).iProvinceID).getProvinceName() + ": ", CFG.FONT_REGULAR_SMALL));
/*  720 */               nData.add(new MenuElement_HoverElement_Type_Text(((((InGame_Budget.ProvValue)tProvinces.get(bestID)).fValue > 0.0F) ? "+" : "") + CFG.getPrecision2(((InGame_Budget.ProvValue)tProvinces.get(bestID)).fValue, 100), CFG.FONT_BOLD_SMALL, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/*  721 */               nData.add(new MenuElement_HoverElement_Type_Image(Images.gold, CFG.PADDING, 0));
/*  722 */               nElements.add(new MenuElement_HoverElement(nData));
/*  723 */               nData.clear();
/*      */               
/*  725 */               tProvinces.remove(bestID);
/*      */             } 
/*      */             
/*  728 */             if (tAdded > 0) {
/*  729 */               nData.add(new MenuElement_HoverElement_Type_Line());
/*  730 */               nElements.add(new MenuElement_HoverElement(nData));
/*  731 */               nData.clear();
/*      */             } 
/*      */             
/*  734 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("ProsperityTier") + ": ", CFG.getPrecision2((Game.getCiv(Game.player.iCivID)).fProsperity_AverageEconomy, 100), Images.goldPositive, CFG.FONT_BOLD, CFG.FONT_BOLD, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/*  735 */             nElements.add(new MenuElement_HoverElement(nData));
/*  736 */             nData.clear();
/*      */             
/*  738 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*      */           }
/*      */         });
/*  741 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */     
/*  743 */     fGold = Game.getCiv(this.iActiveCivID).getIncomeProduction();
/*  744 */     menuElements.add(new ButtonStatsBudget(Game.lang.get("Production"), Images.goods, paddingLeft, buttonY, tButtonW, tButtonH, tIconMaxW, (iRow++ % 2 == 0))
/*      */         {
/*      */           public void actionElement() {
/*  747 */             Game.menuManager.rebuildInGame_BudgetIncomeProduction();
/*      */           }
/*      */ 
/*      */           
/*      */           public void buildElementHover() {
/*  752 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  753 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */             
/*  755 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("IncomeProduction"), Colors.HOVER_GOLD));
/*  756 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.goods, CFG.PADDING, 0));
/*  757 */             nElements.add(new MenuElement_HoverElement(nData));
/*  758 */             nData.clear();
/*      */             
/*  760 */             this.menuElementHover = new MenuElement_Hover(nElements, true);
/*      */           }
/*      */         });
/*  763 */     menuElements.add(new ButtonStatsBudget_Right2(((fGold > 0.0F) ? "+" : "") + CFG.getPrecision2(fGold, 100), paddingLeft + tButtonW + CFG.PADDING, buttonY, tButtonRightW, tButtonH)
/*      */         {
/*      */           public String getTextToDraw() {
/*  766 */             if (this.lastValue != Game.getCiv(Game.player.iCivID).getIncomeProduction()) {
/*  767 */               float fVal = Game.getCiv(Game.player.iCivID).getIncomeProduction();
/*      */               
/*  769 */               if (fVal >= 1000.0F) {
/*  770 */                 setText(((fVal > 0.0F) ? "+" : "") + CFG.getNumberWithSpaces("" + (int)fVal));
/*      */               } else {
/*      */                 
/*  773 */                 setText(((fVal > 0.0F) ? "+" : "") + CFG.getPrecision2(fVal, 100));
/*      */               } 
/*      */               
/*  776 */               this.lastValue = fVal;
/*      */               
/*  778 */               if (fVal == 0.0F) {
/*  779 */                 this.nColor = Colors.COLOR_TEXT_MODIFIER_NEUTRAL;
/*  780 */                 this.nColorH = Colors.COLOR_TEXT_MODIFIER_NEUTRAL_HOVER;
/*  781 */                 this.nColorA = Colors.COLOR_TEXT_MODIFIER_NEUTRAL_ACTIVE;
/*      */               }
/*  783 */               else if (fVal > 0.0F) {
/*  784 */                 this.nColor = Colors.COLOR_TEXT_MODIFIER_POSITIVE;
/*  785 */                 this.nColorH = Colors.COLOR_TEXT_MODIFIER_POSITIVE_HOVER;
/*  786 */                 this.nColorA = Colors.COLOR_TEXT_MODIFIER_POSITIVE_ACTIVE;
/*      */               } else {
/*  788 */                 this.nColor = Colors.COLOR_TEXT_MODIFIER_NEGATIVE;
/*  789 */                 this.nColorH = Colors.COLOR_TEXT_MODIFIER_NEGATIVE_HOVER;
/*  790 */                 this.nColorA = Colors.COLOR_TEXT_MODIFIER_NEGATIVE_ACTIVE;
/*      */               } 
/*      */             } 
/*      */             
/*  794 */             return super.getTextToDraw();
/*      */           }
/*      */ 
/*      */           
/*      */           public void buildElementHover() {
/*  799 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  800 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */             
/*  802 */             float fGold = Game.getCiv(InGame_Budget.this.iActiveCivID).getIncomeProduction();
/*  803 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("IncomeProduction") + ": ", ((fGold > 0.0F) ? "+" : "") + CFG.getPrecision2(fGold, 100), Images.gold, CFG.FONT_BOLD, CFG.FONT_BOLD, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/*  804 */             nElements.add(new MenuElement_HoverElement(nData));
/*  805 */             nData.clear();
/*      */             
/*  807 */             List<InGame_Budget.ProvValue> tProvinces = new ArrayList<>();
/*      */             
/*  809 */             for (int i = 0; i < Game.getCiv(Game.player.iCivID).getNumOfProvinces(); i++) {
/*  810 */               if (Game.getProvince(Game.getCiv(Game.player.iCivID).getProvinceID(i)).getResourceID() >= 0) {
/*  811 */                 tProvinces.add(new InGame_Budget.ProvValue(Game.getCiv(Game.player.iCivID).getProvinceID(i), ResourcesManager.getMonthlyIncome(Game.getCiv(Game.player.iCivID).getProvinceID(i), Game.getProvince(Game.getCiv(Game.player.iCivID).getProvinceID(i)).getResourceID())));
/*      */               }
/*      */             } 
/*      */             
/*  815 */             int tAdded = 0;
/*      */             
/*  817 */             if (tProvinces.size() > 0) {
/*  818 */               nData.add(new MenuElement_HoverElement_Type_Line());
/*  819 */               nElements.add(new MenuElement_HoverElement(nData));
/*  820 */               nData.clear();
/*      */             } 
/*      */             
/*  823 */             while (tProvinces.size() > 0 && tAdded++ < 10) {
/*  824 */               int bestID = 0;
/*      */               
/*  826 */               for (int j = tProvinces.size() - 1; j > 0; j--) {
/*  827 */                 if (((InGame_Budget.ProvValue)tProvinces.get(j)).fValue > ((InGame_Budget.ProvValue)tProvinces.get(bestID)).fValue) {
/*  828 */                   bestID = j;
/*      */                 }
/*      */               } 
/*      */               
/*  832 */               if (((InGame_Budget.ProvValue)tProvinces.get(bestID)).fValue == 0.0F) {
/*      */                 break;
/*      */               }
/*      */               
/*  836 */               if (Game.getProvince(((InGame_Budget.ProvValue)tProvinces.get(bestID)).iProvinceID).getResourceID() >= 0) {
/*  837 */                 nData.add(new MenuElement_HoverElement_Type_Text("" + tAdded + ". ", CFG.FONT_REGULAR_SMALL, Colors.HOVER_LEFT2));
/*  838 */                 nData.add(new MenuElement_HoverElement_Type_Text(Game.getProvince(((InGame_Budget.ProvValue)tProvinces.get(bestID)).iProvinceID).getProvinceName() + ": ", CFG.FONT_REGULAR_SMALL));
/*  839 */                 nData.add(new MenuElement_HoverElement_Type_Text(((((InGame_Budget.ProvValue)tProvinces.get(bestID)).fValue > 0.0F) ? "+" : "") + CFG.getPrecision2(((InGame_Budget.ProvValue)tProvinces.get(bestID)).fValue, 100), CFG.FONT_BOLD_SMALL, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/*  840 */                 nData.add(new MenuElement_HoverElement_Type_Image(Images.gold, CFG.PADDING, CFG.PADDING));
/*      */                 
/*  842 */                 nData.add(new MenuElement_HoverElement_Type_Text(ResourcesManager.getResourceName(Game.getProvince(((InGame_Budget.ProvValue)tProvinces.get(bestID)).iProvinceID).getResourceID()), CFG.FONT_BOLD_SMALL, Colors.HOVER_RIGHT2));
/*  843 */                 nData.add(new MenuElement_HoverElement_Type_Resource(Game.getProvince(((InGame_Budget.ProvValue)tProvinces.get(bestID)).iProvinceID).getResourceID(), CFG.PADDING, 0));
/*      */                 
/*  845 */                 nElements.add(new MenuElement_HoverElement(nData));
/*  846 */                 nData.clear();
/*      */               } 
/*      */               
/*  849 */               tProvinces.remove(bestID);
/*      */             } 
/*      */             
/*  852 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*      */           }
/*      */         });
/*  855 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */     
/*  857 */     fGold = Game.getCiv(this.iActiveCivID).getIncomeBuildings();
/*  858 */     menuElements.add(new ButtonStatsBudget(Game.lang.get("Buildings"), Images.buildings, paddingLeft, buttonY, tButtonW, tButtonH, tIconMaxW, (iRow++ % 2 == 0))
/*      */         {
/*      */           public void actionElement() {
/*  861 */             Game.menuManager.rebuildInGame_BudgetIncomeBuildings();
/*      */           }
/*      */ 
/*      */           
/*      */           public void buildElementHover() {
/*  866 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  867 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */             
/*  869 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("Income") + ": " + Game.lang.get("Buildings"), Colors.HOVER_GOLD));
/*  870 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.buildings, CFG.PADDING, 0));
/*  871 */             nElements.add(new MenuElement_HoverElement(nData));
/*  872 */             nData.clear();
/*      */             
/*  874 */             this.menuElementHover = new MenuElement_Hover(nElements, true);
/*      */           }
/*      */         });
/*  877 */     menuElements.add(new ButtonStatsBudget_Right2(((fGold > 0.0F) ? "+" : "") + CFG.getPrecision2(fGold, 1000), paddingLeft + tButtonW + CFG.PADDING, buttonY, tButtonRightW, tButtonH)
/*      */         {
/*      */           public String getTextToDraw() {
/*  880 */             if (this.lastValue != Game.getCiv(Game.player.iCivID).getIncomeBuildings()) {
/*  881 */               float fVal = Game.getCiv(Game.player.iCivID).getIncomeBuildings();
/*      */               
/*  883 */               if (fVal >= 1000.0F) {
/*  884 */                 setText(((fVal > 0.0F) ? "+" : "") + CFG.getNumberWithSpaces("" + (int)fVal));
/*      */               } else {
/*      */                 
/*  887 */                 setText(((fVal > 0.0F) ? "+" : "") + CFG.getPrecision2(fVal, 100));
/*      */               } 
/*      */               
/*  890 */               this.lastValue = fVal;
/*      */               
/*  892 */               if (fVal == 0.0F) {
/*  893 */                 this.nColor = Colors.COLOR_TEXT_MODIFIER_NEUTRAL;
/*  894 */                 this.nColorH = Colors.COLOR_TEXT_MODIFIER_NEUTRAL_HOVER;
/*  895 */                 this.nColorA = Colors.COLOR_TEXT_MODIFIER_NEUTRAL_ACTIVE;
/*      */               }
/*  897 */               else if (fVal > 0.0F) {
/*  898 */                 this.nColor = Colors.COLOR_TEXT_MODIFIER_POSITIVE;
/*  899 */                 this.nColorH = Colors.COLOR_TEXT_MODIFIER_POSITIVE_HOVER;
/*  900 */                 this.nColorA = Colors.COLOR_TEXT_MODIFIER_POSITIVE_ACTIVE;
/*      */               } else {
/*  902 */                 this.nColor = Colors.COLOR_TEXT_MODIFIER_NEGATIVE;
/*  903 */                 this.nColorH = Colors.COLOR_TEXT_MODIFIER_NEGATIVE_HOVER;
/*  904 */                 this.nColorA = Colors.COLOR_TEXT_MODIFIER_NEGATIVE_ACTIVE;
/*      */               } 
/*      */             } 
/*      */             
/*  908 */             return super.getTextToDraw();
/*      */           }
/*      */         });
/*  911 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */     
/*  913 */     fGold = 0.0F;
/*  914 */     for (int i = 0; i < (Game.getCiv(Game.player.iCivID)).inAllianceSize; i++) {
/*  915 */       if (((Alliance)Game.alliancesSpecial.get(((Integer)(Game.getCiv(Game.player.iCivID)).inAlliance.get(i)).intValue())).iLeaderCivID == Game.player.iCivID && 
/*  916 */         ((Alliance)Game.alliancesSpecial.get(((Integer)(Game.getCiv(Game.player.iCivID)).inAlliance.get(i)).intValue())).typeOfAlliance == 0) {
/*  917 */         fGold += HREManager.getIncome_Emperor(((Integer)(Game.getCiv(Game.player.iCivID)).inAlliance.get(i)).intValue());
/*      */       }
/*      */     } 
/*      */ 
/*      */     
/*  922 */     fGold += (Game.getCiv(this.iActiveCivID)).civBonuses.MonthlyIncome + (Game.getCiv(this.iActiveCivID)).fIncomeLord + ((this.iActiveCivID == Game.getCiv(this.iActiveCivID).getPuppetOfCivID()) ? GameValues.civRank.CIV_BASE_INCOME[(Game.getCiv(this.iActiveCivID)).iCivRankID] : GameValues.civRank.CIV_BASE_INCOME_VASSAL[(Game.getCiv(this.iActiveCivID)).iCivRankID]);
/*  923 */     menuElements.add(new ButtonStatsBudget(Game.lang.get("AdditionalIncome"), Images.diplomacy, paddingLeft, buttonY, tButtonW, tButtonH, tIconMaxW, (iRow++ % 2 == 0)));
/*  924 */     menuElements.add(new ButtonStatsBudget_Right2(((fGold > 0.0F) ? "+" : "") + CFG.getPrecision2(fGold, 100), paddingLeft + tButtonW + CFG.PADDING, buttonY, tButtonRightW, tButtonH, fGold)
/*      */         {
/*      */           public void buildElementHover() {
/*  927 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  928 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */             
/*  930 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Gold") + ": ", getText(), Images.gold, CFG.FONT_BOLD, CFG.FONT_BOLD, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/*  931 */             nElements.add(new MenuElement_HoverElement(nData));
/*  932 */             nData.clear();
/*      */             
/*  934 */             nData.add(new MenuElement_HoverElement_Type_Line());
/*  935 */             nElements.add(new MenuElement_HoverElement(nData));
/*  936 */             nData.clear();
/*      */             
/*  938 */             if (InGame_Budget.this.iActiveCivID == Game.getCiv(InGame_Budget.this.iActiveCivID).getPuppetOfCivID()) {
/*  939 */               nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("BaseValue") + ": ", CFG.getPrecision2(GameValues.civRank.CIV_BASE_INCOME[(Game.getCiv(InGame_Budget.this.iActiveCivID)).iCivRankID], 100), Images.gold, CFG.FONT_BOLD, CFG.FONT_BOLD, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/*      */             } else {
/*      */               
/*  942 */               nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Vassal") + ", " + Game.lang.get("BaseValue") + ": ", CFG.getPrecision2(GameValues.civRank.CIV_BASE_INCOME_VASSAL[(Game.getCiv(InGame_Budget.this.iActiveCivID)).iCivRankID], 100), Images.gold, CFG.FONT_BOLD, CFG.FONT_BOLD, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/*      */             } 
/*  944 */             nElements.add(new MenuElement_HoverElement(nData));
/*  945 */             nData.clear();
/*      */             
/*  947 */             List<Integer> tProvinces = new ArrayList<>();
/*      */             int i;
/*  949 */             for (i = 0; i < Game.getCiv(InGame_Budget.this.iActiveCivID).getNumOfProvinces(); i++) {
/*  950 */               if ((Game.getProvince(Game.getCiv(InGame_Budget.this.iActiveCivID).getProvinceID(i))).wonderID >= 0 && Game.getProvince(Game.getCiv(InGame_Budget.this.iActiveCivID).getProvinceID(i)).getWonderBuilt() && 
/*  951 */                 ((WondersManager.Wonders)WondersManager.wonders.get((Game.getProvince(Game.getCiv(InGame_Budget.this.iActiveCivID).getProvinceID(i))).wonderID)).MonthlyIncome != 0.0F) {
/*  952 */                 tProvinces.add(Integer.valueOf(Game.getCiv(InGame_Budget.this.iActiveCivID).getProvinceID(i)));
/*      */               }
/*      */             } 
/*      */ 
/*      */             
/*  957 */             if (tProvinces.size() != 0) {
/*  958 */               nData.add(new MenuElement_HoverElement_Type_Line());
/*  959 */               nElements.add(new MenuElement_HoverElement(nData));
/*      */               
/*  961 */               nData.clear();
/*      */               
/*  963 */               for (i = 0; i < tProvinces.size(); i++) {
/*  964 */                 float fGold = ((WondersManager.Wonders)WondersManager.wonders.get((Game.getProvince(((Integer)tProvinces.get(i)).intValue())).wonderID)).MonthlyIncome;
/*      */                 
/*  966 */                 nData.add(new MenuElement_HoverElement_Type_Text(((WondersManager.Wonders)WondersManager.wonders.get((Game.getProvince(((Integer)tProvinces.get(i)).intValue())).wonderID)).Name + ": ", CFG.FONT_BOLD));
/*  967 */                 nData.add(new MenuElement_HoverElement_Type_Text(((fGold > 0.0F) ? "+" : "") + CFG.getPrecision2(fGold, 100), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/*  968 */                 nData.add(new MenuElement_HoverElement_Type_Image(Images.gold, CFG.PADDING, 0));
/*  969 */                 nElements.add(new MenuElement_HoverElement(nData));
/*  970 */                 nData.clear();
/*      */               } 
/*      */             } 
/*      */             
/*      */             try {
/*  975 */               if ((Game.getCiv(InGame_Budget.this.iActiveCivID)).ruler.rulerBonuses.MonthlyIncome != 0.0F) {
/*  976 */                 nData.add(new MenuElement_HoverElement_Type_Line());
/*  977 */                 nElements.add(new MenuElement_HoverElement(nData));
/*  978 */                 nData.clear();
/*      */                 
/*  980 */                 nData.add(new MenuElement_HoverElement_Type_Text((Game.ideologiesManager.getIdeology(Game.getCiv(InGame_Budget.this.iActiveCivID).getIdeologyID())).RulerTitle + ", " + Game.lang.get("MonthlyIncome") + ": ", CFG.FONT_REGULAR_SMALL));
/*  981 */                 nData.add(new MenuElement_HoverElement_Type_Text((((Game.getCiv(InGame_Budget.this.iActiveCivID)).ruler.rulerBonuses.MonthlyIncome > 0.0F) ? "+" : "") + CFG.getPrecision2((Game.getCiv(InGame_Budget.this.iActiveCivID)).ruler.rulerBonuses.MonthlyIncome, 100), CFG.FONT_BOLD_SMALL, ((Game.getCiv(InGame_Budget.this.iActiveCivID)).ruler.rulerBonuses.MonthlyIncome > 0.0F) ? Colors.COLOR_TEXT_MODIFIER_POSITIVE : Colors.COLOR_TEXT_MODIFIER_NEGATIVE));
/*  982 */                 nData.add(new MenuElement_HoverElement_Type_Image(Images.gold, CFG.PADDING, 0));
/*  983 */                 nElements.add(new MenuElement_HoverElement(nData));
/*  984 */                 nData.clear();
/*      */               } 
/*  986 */             } catch (Exception ex) {
/*  987 */               CFG.exceptionStack(ex);
/*      */             } 
/*      */             
/*  990 */             if ((Game.getCiv(InGame_Budget.this.iActiveCivID)).fIncomeLord > 0.0F) {
/*  991 */               nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get(Game_Ages.getVassals()) + ": ", CFG.FONT_REGULAR_SMALL));
/*  992 */               nData.add(new MenuElement_HoverElement_Type_Text((((Game.getCiv(InGame_Budget.this.iActiveCivID)).fIncomeLord > 0.0F) ? "+" : "") + CFG.getPrecision2((Game.getCiv(InGame_Budget.this.iActiveCivID)).fIncomeLord, 100), CFG.FONT_BOLD_SMALL, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/*  993 */               nData.add(new MenuElement_HoverElement_Type_Image(Images.gold, CFG.PADDING, 0));
/*  994 */               nElements.add(new MenuElement_HoverElement(nData));
/*  995 */               nData.clear();
/*      */             } 
/*      */             
/*  998 */             for (i = 0; i < (Game.getCiv(Game.player.iCivID)).inAllianceSize; i++) {
/*  999 */               if (((Alliance)Game.alliancesSpecial.get(((Integer)(Game.getCiv(Game.player.iCivID)).inAlliance.get(i)).intValue())).iLeaderCivID == Game.player.iCivID && 
/* 1000 */                 ((Alliance)Game.alliancesSpecial.get(((Integer)(Game.getCiv(Game.player.iCivID)).inAlliance.get(i)).intValue())).typeOfAlliance == 0) {
/* 1001 */                 nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get(((Alliance)Game.alliancesSpecial.get(((Integer)(Game.getCiv(Game.player.iCivID)).inAlliance.get(i)).intValue())).Name_Alliance) + ": ", CFG.FONT_REGULAR_SMALL));
/* 1002 */                 nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(HREManager.getIncome_Emperor(((Integer)(Game.getCiv(Game.player.iCivID)).inAlliance.get(i)).intValue()), 100), CFG.FONT_BOLD_SMALL, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 1003 */                 nData.add(new MenuElement_HoverElement_Type_Image(Images.gold, CFG.PADDING, 0));
/* 1004 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 1005 */                 nData.clear();
/*      */               } 
/*      */             } 
/*      */ 
/*      */             
/* 1010 */             if (Game.getCiv(InGame_Budget.this.iActiveCivID).getCapitalLevel() > 0) {
/* 1011 */               nData.add(new MenuElement_HoverElement_Type_Line());
/* 1012 */               nElements.add(new MenuElement_HoverElement(nData));
/* 1013 */               nData.clear();
/*      */               
/* 1015 */               nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("CapitalCity") + ": ", CFG.FONT_REGULAR_SMALL));
/* 1016 */               nData.add(new MenuElement_HoverElement_Type_Text(((Game.getCapital_Income(InGame_Budget.this.iActiveCivID) > 0.0F) ? "+" : "") + CFG.getPrecision2(Game.getCapital_Income(InGame_Budget.this.iActiveCivID), 100), CFG.FONT_BOLD_SMALL, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 1017 */               nData.add(new MenuElement_HoverElement_Type_Image(Images.gold, CFG.PADDING, 0));
/* 1018 */               nElements.add(new MenuElement_HoverElement(nData));
/* 1019 */               nData.clear();
/*      */             } 
/*      */             
/* 1022 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*      */           }
/*      */         });
/* 1025 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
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
/* 1036 */     menuElements.add(new ButtonStatsBudget_Right2(((fGold >= 0.0F) ? "+" : "-") + CFG.getPrecision2((Game.getCiv(this.iActiveCivID)).fTotalExpensesPerMonth, 100), paddingLeft + tButtonW + CFG.PADDING, buttonY + 1 + (int)Math.ceil(((CFG.TEXT_HEIGHT + CFG.PADDING * 6 - tButtonH) / 2.0F)), tButtonRightW, tButtonH)
/*      */         {
/*      */           public String getTextToDraw() {
/* 1039 */             if (this.lastValue != (Game.getCiv(Game.player.iCivID)).fTotalExpensesPerMonth) {
/* 1040 */               float fVal = (Game.getCiv(Game.player.iCivID)).fTotalExpensesPerMonth;
/*      */               
/* 1042 */               if (fVal >= 1000.0F) {
/* 1043 */                 setText(((fVal > 0.0F) ? "-" : "") + CFG.getNumberWithSpaces("" + (int)fVal));
/*      */               } else {
/*      */                 
/* 1046 */                 setText(((fVal > 0.0F) ? "-" : "") + CFG.getPrecision2(fVal, 100));
/*      */               } 
/*      */               
/* 1049 */               this.lastValue = fVal;
/*      */               
/* 1051 */               if (fVal == 0.0F) {
/* 1052 */                 this.nColor = Colors.COLOR_TEXT_MODIFIER_NEUTRAL;
/* 1053 */                 this.nColorH = Colors.COLOR_TEXT_MODIFIER_NEUTRAL_HOVER;
/* 1054 */                 this.nColorA = Colors.COLOR_TEXT_MODIFIER_NEUTRAL_ACTIVE;
/* 1055 */               } else if (fVal > 0.0F) {
/* 1056 */                 this.nColor = Colors.COLOR_TEXT_MODIFIER_NEGATIVE;
/* 1057 */                 this.nColorH = Colors.COLOR_TEXT_MODIFIER_NEGATIVE_HOVER;
/* 1058 */                 this.nColorA = Colors.COLOR_TEXT_MODIFIER_NEGATIVE_ACTIVE;
/*      */               } else {
/* 1060 */                 this.nColor = Colors.COLOR_TEXT_MODIFIER_POSITIVE;
/* 1061 */                 this.nColorH = Colors.COLOR_TEXT_MODIFIER_POSITIVE_HOVER;
/* 1062 */                 this.nColorA = Colors.COLOR_TEXT_MODIFIER_POSITIVE_ACTIVE;
/*      */               } 
/*      */             } 
/*      */             
/* 1066 */             return super.getTextToDraw();
/*      */           }
/*      */         });
/* 1069 */     menuElements.add(new Text_Title_v2(Game.lang.get("MonthlyExpenses"), CFG.FONT_BOLD, CFG.BUTTON_WIDTH / 4, Images.boxTitleBORDERWIDTH, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 6));
/* 1070 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */ 
/*      */     
/* 1073 */     menuElements.add(new ButtonStatsBudget(Game.lang.get("ArmyMaintenance"), Images.armyMaintenance, paddingLeft, buttonY, menuWidth - paddingLeft * 2 - CFG.PADDING * 3 - tButtonH2 * 3, tButtonH2, tIconMaxW, (iRow++ % 2 == 0)));
/* 1074 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*      */     
/* 1076 */     menuElements.add(new ButtonStatsBudget_Icon(Images.gold, buttonX, buttonY, tButtonH2, tButtonH2, 0)
/*      */         {
/*      */           public int getSFX() {
/* 1079 */             return SoundsManager.SOUND_GOLD_LEVEL_0;
/*      */           }
/*      */ 
/*      */           
/*      */           public boolean isLeveLActive() {
/* 1084 */             return (Game.getCiv(InGame_Budget.this.iActiveCivID).getMilitaryLevel() == 0);
/*      */           }
/*      */ 
/*      */           
/*      */           public void actionElement() {
/* 1089 */             Game.getCiv(InGame_Budget.this.iActiveCivID).updateMilitaryLevel(0);
/*      */             
/* 1091 */             MenuManager.addClickAnimation(new ClickAnimation(getPosX() + getWidth() / 2 + InGame_Budget.this.getMenuPosX(), getPosY() + getHeight() / 2 + InGame_Budget.this.getMenuPosY(), getWidth(), getHeight())
/*      */                 {
/*      */                   public Color getColor() {
/* 1094 */                     return DiplomacyManager.COLOR_WAR;
/*      */                   }
/*      */                 });
/*      */           }
/*      */ 
/*      */           
/*      */           public void buildElementHover() {
/* 1101 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 1102 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */             
/* 1104 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("DecreasedPay"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 1105 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.gold, CFG.PADDING, 0));
/* 1106 */             nElements.add(new MenuElement_HoverElement(nData));
/* 1107 */             nData.clear();
/*      */             
/* 1109 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("ArmyMaintenance") + ": ", "" + CFG.getPrecision2(GameValues.budget.MILITARY_LEVEL_ARMY_MAINTENANCE[0] * 100.0F, 100) + "%", Images.armyMaintenance, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 1110 */             nElements.add(new MenuElement_HoverElement(nData));
/* 1111 */             nData.clear();
/*      */             
/* 1113 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("ManpowerPerMonth") + ": ", ((GameValues.budget.MILITARY_LEVEL_MANPOWER[0] > 0.0F) ? "+" : "") + CFG.getPrecision2(GameValues.budget.MILITARY_LEVEL_MANPOWER[0] * 100.0F, 100) + "%", Images.armyMaintenance, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, (GameValues.budget.MILITARY_LEVEL_MANPOWER[0] == 0.0F) ? Colors.COLOR_TEXT_MODIFIER_NEUTRAL : ((GameValues.budget.MILITARY_LEVEL_MANPOWER[0] > 0.0F) ? Colors.COLOR_TEXT_MODIFIER_POSITIVE : Colors.COLOR_TEXT_MODIFIER_NEGATIVE)));
/* 1114 */             nElements.add(new MenuElement_HoverElement(nData));
/* 1115 */             nData.clear();
/*      */             
/* 1117 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("MoraleOfArmy") + ": ", "" + CFG.getPrecision2(GameValues.budget.MILITARY_LEVEL_MORALE[0] * 100.0F, 100) + "%", Images.morale, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, (GameValues.budget.MILITARY_LEVEL_MORALE[0] == 0.0F) ? Colors.COLOR_TEXT_MODIFIER_NEUTRAL : ((GameValues.budget.MILITARY_LEVEL_MORALE[0] > 0.99F) ? Colors.COLOR_TEXT_MODIFIER_POSITIVE : Colors.COLOR_TEXT_MODIFIER_NEGATIVE)));
/* 1118 */             nElements.add(new MenuElement_HoverElement(nData));
/* 1119 */             nData.clear();
/*      */             
/* 1121 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("ReinforcementSpeed") + ": ", "" + CFG.getPrecision2(GameValues.budget.MILITARY_LEVEL_REINFORCE_SPEED[0] * 100.0F, 100) + "%", Game_Calendar.IMG_MANPOWER_TIME, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, (GameValues.budget.MILITARY_LEVEL_REINFORCE_SPEED[0] == 0.0F) ? Colors.COLOR_TEXT_MODIFIER_NEUTRAL : ((GameValues.budget.MILITARY_LEVEL_REINFORCE_SPEED[0] > 0.99F) ? Colors.COLOR_TEXT_MODIFIER_POSITIVE : Colors.COLOR_TEXT_MODIFIER_NEGATIVE)));
/* 1122 */             nElements.add(new MenuElement_HoverElement(nData));
/* 1123 */             nData.clear();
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
/* 1149 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*      */           }
/*      */         });
/* 1152 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*      */     
/* 1154 */     menuElements.add(new ButtonStatsBudget_Icon(Images.gold, buttonX, buttonY, tButtonH2, tButtonH2, 1)
/*      */         {
/*      */           public int getSFX() {
/* 1157 */             return SoundsManager.SOUND_GOLD_LEVEL_1;
/*      */           }
/*      */ 
/*      */           
/*      */           public boolean isLeveLActive() {
/* 1162 */             return (Game.getCiv(InGame_Budget.this.iActiveCivID).getMilitaryLevel() == 1);
/*      */           }
/*      */ 
/*      */           
/*      */           public void actionElement() {
/* 1167 */             Game.getCiv(InGame_Budget.this.iActiveCivID).updateMilitaryLevel(1);
/*      */             
/* 1169 */             MenuManager.addClickAnimation(new ClickAnimation(getPosX() + getWidth() / 2 + InGame_Budget.this.getMenuPosX(), getPosY() + getHeight() / 2 + InGame_Budget.this.getMenuPosY(), getWidth(), getHeight())
/*      */                 {
/*      */                   public Color getColor() {
/* 1172 */                     return DiplomacyManager.COLOR_WAR;
/*      */                   }
/*      */                 });
/*      */           }
/*      */ 
/*      */           
/*      */           public void buildElementHover() {
/* 1179 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 1180 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */             
/* 1182 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("Default"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 1183 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.gold, CFG.PADDING, 0));
/* 1184 */             nElements.add(new MenuElement_HoverElement(nData));
/* 1185 */             nData.clear();
/*      */             
/* 1187 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("ArmyMaintenance") + ": ", "" + CFG.getPrecision2(GameValues.budget.MILITARY_LEVEL_ARMY_MAINTENANCE[1] * 100.0F, 100) + "%", Images.armyMaintenance, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.COLOR_TEXT_MODIFIER_NEUTRAL));
/* 1188 */             nElements.add(new MenuElement_HoverElement(nData));
/* 1189 */             nData.clear();
/*      */             
/* 1191 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("ManpowerPerMonth") + ": ", ((GameValues.budget.MILITARY_LEVEL_MANPOWER[1] > 0.0F) ? "+" : "") + CFG.getPrecision2(GameValues.budget.MILITARY_LEVEL_MANPOWER[1] * 100.0F, 100) + "%", Images.armyMaintenance, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, (GameValues.budget.MILITARY_LEVEL_MANPOWER[1] == 0.0F) ? Colors.COLOR_TEXT_MODIFIER_NEUTRAL : ((GameValues.budget.MILITARY_LEVEL_MANPOWER[1] > 0.0F) ? Colors.COLOR_TEXT_MODIFIER_POSITIVE : Colors.COLOR_TEXT_MODIFIER_NEGATIVE)));
/* 1192 */             nElements.add(new MenuElement_HoverElement(nData));
/* 1193 */             nData.clear();
/*      */             
/* 1195 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("MoraleOfArmy") + ": ", "" + CFG.getPrecision2(GameValues.budget.MILITARY_LEVEL_MORALE[1] * 100.0F, 100) + "%", Images.morale, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, (GameValues.budget.MILITARY_LEVEL_MORALE[1] == 0.0F) ? Colors.COLOR_TEXT_MODIFIER_NEUTRAL : ((GameValues.budget.MILITARY_LEVEL_MORALE[1] > 0.99F) ? Colors.COLOR_TEXT_MODIFIER_POSITIVE : Colors.COLOR_TEXT_MODIFIER_NEGATIVE)));
/* 1196 */             nElements.add(new MenuElement_HoverElement(nData));
/* 1197 */             nData.clear();
/*      */             
/* 1199 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("ReinforcementSpeed") + ": ", "" + CFG.getPrecision2(GameValues.budget.MILITARY_LEVEL_REINFORCE_SPEED[1] * 100.0F, 100) + "%", Game_Calendar.IMG_MANPOWER_TIME, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, (GameValues.budget.MILITARY_LEVEL_REINFORCE_SPEED[1] == 0.0F) ? Colors.COLOR_TEXT_MODIFIER_NEUTRAL : ((GameValues.budget.MILITARY_LEVEL_REINFORCE_SPEED[1] > 0.99F) ? Colors.COLOR_TEXT_MODIFIER_POSITIVE : Colors.COLOR_TEXT_MODIFIER_NEGATIVE)));
/* 1200 */             nElements.add(new MenuElement_HoverElement(nData));
/* 1201 */             nData.clear();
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
/* 1228 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*      */           }
/*      */         });
/* 1231 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*      */     
/* 1233 */     menuElements.add(new ButtonStatsBudget_Icon(Images.gold, buttonX, buttonY, tButtonH2, tButtonH2, 2)
/*      */         {
/*      */           public int getSFX() {
/* 1236 */             return SoundsManager.SOUND_GOLD_LEVEL_2;
/*      */           }
/*      */ 
/*      */           
/*      */           public boolean isLeveLActive() {
/* 1241 */             return (Game.getCiv(InGame_Budget.this.iActiveCivID).getMilitaryLevel() == 2);
/*      */           }
/*      */ 
/*      */           
/*      */           public void actionElement() {
/* 1246 */             Game.getCiv(InGame_Budget.this.iActiveCivID).updateMilitaryLevel(2);
/*      */             
/* 1248 */             MenuManager.addClickAnimation(new ClickAnimation(getPosX() + getWidth() / 2 + InGame_Budget.this.getMenuPosX(), getPosY() + getHeight() / 2 + InGame_Budget.this.getMenuPosY(), getWidth(), getHeight())
/*      */                 {
/*      */                   public Color getColor() {
/* 1251 */                     return DiplomacyManager.COLOR_WAR;
/*      */                   }
/*      */                 });
/*      */           }
/*      */ 
/*      */           
/*      */           public void buildElementHover() {
/* 1258 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 1259 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */             
/* 1261 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("IncreasedPay"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 1262 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.gold, CFG.PADDING, 0));
/* 1263 */             nElements.add(new MenuElement_HoverElement(nData));
/* 1264 */             nData.clear();
/*      */             
/* 1266 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("ArmyMaintenance") + ": ", "+" + CFG.getPrecision2(GameValues.budget.MILITARY_LEVEL_ARMY_MAINTENANCE[2] * 100.0F, 100) + "%", Images.armyMaintenance, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.COLOR_TEXT_MODIFIER_NEGATIVE));
/* 1267 */             nElements.add(new MenuElement_HoverElement(nData));
/* 1268 */             nData.clear();
/*      */             
/* 1270 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("ManpowerPerMonth") + ": ", ((GameValues.budget.MILITARY_LEVEL_MANPOWER[2] > 0.0F) ? "+" : "") + CFG.getPrecision2(GameValues.budget.MILITARY_LEVEL_MANPOWER[2] * 100.0F, 100) + "%", Images.armyMaintenance, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, (GameValues.budget.MILITARY_LEVEL_MANPOWER[2] == 0.0F) ? Colors.COLOR_TEXT_MODIFIER_NEUTRAL : ((GameValues.budget.MILITARY_LEVEL_MANPOWER[2] > 0.0F) ? Colors.COLOR_TEXT_MODIFIER_POSITIVE : Colors.COLOR_TEXT_MODIFIER_NEGATIVE)));
/* 1271 */             nElements.add(new MenuElement_HoverElement(nData));
/* 1272 */             nData.clear();
/*      */             
/* 1274 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("MoraleOfArmy") + ": ", "" + CFG.getPrecision2(GameValues.budget.MILITARY_LEVEL_MORALE[2] * 100.0F, 100) + "%", Images.morale, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, (GameValues.budget.MILITARY_LEVEL_MORALE[2] == 0.0F) ? Colors.COLOR_TEXT_MODIFIER_NEUTRAL : ((GameValues.budget.MILITARY_LEVEL_MORALE[2] > 0.99F) ? Colors.COLOR_TEXT_MODIFIER_POSITIVE : Colors.COLOR_TEXT_MODIFIER_NEGATIVE)));
/* 1275 */             nElements.add(new MenuElement_HoverElement(nData));
/* 1276 */             nData.clear();
/*      */             
/* 1278 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("ReinforcementSpeed") + ": ", "" + CFG.getPrecision2(GameValues.budget.MILITARY_LEVEL_REINFORCE_SPEED[2] * 100.0F, 100) + "%", Game_Calendar.IMG_MANPOWER_TIME, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, (GameValues.budget.MILITARY_LEVEL_REINFORCE_SPEED[2] == 0.0F) ? Colors.COLOR_TEXT_MODIFIER_NEUTRAL : ((GameValues.budget.MILITARY_LEVEL_REINFORCE_SPEED[2] > 0.99F) ? Colors.COLOR_TEXT_MODIFIER_POSITIVE : Colors.COLOR_TEXT_MODIFIER_NEGATIVE)));
/* 1279 */             nElements.add(new MenuElement_HoverElement(nData));
/* 1280 */             nData.clear();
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
/* 1307 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*      */           }
/*      */ 
/*      */           
/*      */           protected void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 1312 */             if (isLeveLActive()) {
/* 1313 */               oSB.setColor(1.0F, 1.0F, 1.0F, isLeveLActive() ? 1.0F : (getIsHovered() ? 0.65F : 0.15F));
/* 1314 */               ImageManager.getImage(Images.morale).draw(oSB, getPosX() + getWidth() / 2 - ImageManager.getImage(Images.morale).getWidth() / 2 + iTranslateX, getPosY() + (getHeight() - ImageManager.getImage(Images.morale).getHeight()) / 2 + iTranslateY, ImageManager.getImage(Images.morale).getWidth(), ImageManager.getImage(Images.morale).getHeight());
/* 1315 */               oSB.setColor(Color.WHITE);
/*      */             } else {
/*      */               
/* 1318 */               super.drawText(oSB, iTranslateX, iTranslateY, isActive);
/*      */             } 
/*      */           }
/*      */         });
/* 1322 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*      */     
/* 1324 */     buttonX = paddingLeft;
/* 1325 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1330 */     menuElements.add(new ButtonStatsBudget(Game.lang.get("ResearchExpenses"), Game_Calendar.IMG_TECHNOLOGY, paddingLeft, buttonY, menuWidth - paddingLeft * 2 - CFG.PADDING * 3 - tButtonH2 * 3, tButtonH2, tIconMaxW, (iRow++ % 2 == 0)));
/* 1331 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*      */     
/* 1333 */     menuElements.add(new ButtonStatsBudget_Icon(Images.gold, buttonX, buttonY, tButtonH2, tButtonH2, 0)
/*      */         {
/*      */           public int getSFX() {
/* 1336 */             return SoundsManager.SOUND_GOLD_LEVEL_0;
/*      */           }
/*      */ 
/*      */           
/*      */           public boolean isLeveLActive() {
/* 1341 */             return (Game.getCiv(InGame_Budget.this.iActiveCivID).getResearchLevel() == 0);
/*      */           }
/*      */ 
/*      */           
/*      */           public void buildElementHover() {
/* 1346 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 1347 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */             
/* 1349 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("DecreasedPay"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 1350 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.gold, CFG.PADDING, 0));
/* 1351 */             nElements.add(new MenuElement_HoverElement(nData));
/* 1352 */             nData.clear();
/*      */             
/* 1354 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Research") + ": ", "" + CFG.getPrecision2(GameValues.budget.RESEARCH_LEVEL_RESEARCH[0] * 100.0F, 100) + "%", Game_Calendar.IMG_TECHNOLOGY, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.COLOR_TEXT_MODIFIER_NEGATIVE));
/* 1355 */             nElements.add(new MenuElement_HoverElement(nData));
/* 1356 */             nData.clear();
/*      */             
/* 1358 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("ResearchCost") + ": ", "" + CFG.getPrecision2(GameValues.budget.RESEARCH_LEVEL_COST[0] * 100.0F, 100) + "%", Images.gold, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 1359 */             nElements.add(new MenuElement_HoverElement(nData));
/* 1360 */             nData.clear();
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
/* 1374 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*      */           }
/*      */ 
/*      */           
/*      */           public void actionElement() {
/* 1379 */             Game.getCiv(InGame_Budget.this.iActiveCivID).updateResearchLevel(0);
/*      */             
/* 1381 */             MenuManager.addClickAnimation(new ClickAnimation(getPosX() + getWidth() / 2 + InGame_Budget.this.getMenuPosX(), getPosY() + getHeight() / 2 + InGame_Budget.this.getMenuPosY(), getWidth(), getHeight()));
/*      */           }
/*      */         });
/* 1384 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*      */     
/* 1386 */     menuElements.add(new ButtonStatsBudget_Icon(Images.gold, buttonX, buttonY, tButtonH2, tButtonH2, 1)
/*      */         {
/*      */           public int getSFX() {
/* 1389 */             return SoundsManager.SOUND_GOLD_LEVEL_1;
/*      */           }
/*      */ 
/*      */           
/*      */           public boolean isLeveLActive() {
/* 1394 */             return (Game.getCiv(InGame_Budget.this.iActiveCivID).getResearchLevel() == 1);
/*      */           }
/*      */ 
/*      */           
/*      */           public void buildElementHover() {
/* 1399 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 1400 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */             
/* 1402 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("Default"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 1403 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.gold, CFG.PADDING, 0));
/* 1404 */             nElements.add(new MenuElement_HoverElement(nData));
/* 1405 */             nData.clear();
/*      */             
/* 1407 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Research") + ": ", "+" + CFG.getPrecision2(GameValues.budget.RESEARCH_LEVEL_RESEARCH[1] * 100.0F, 100) + "%", Game_Calendar.IMG_TECHNOLOGY, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.COLOR_TEXT_MODIFIER_NEUTRAL));
/* 1408 */             nElements.add(new MenuElement_HoverElement(nData));
/* 1409 */             nData.clear();
/*      */             
/* 1411 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("ResearchCost") + ": ", "+" + CFG.getPrecision2(GameValues.budget.RESEARCH_LEVEL_COST[1] * 100.0F, 100) + "%", Images.gold, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.COLOR_TEXT_MODIFIER_NEUTRAL));
/* 1412 */             nElements.add(new MenuElement_HoverElement(nData));
/* 1413 */             nData.clear();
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
/* 1427 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*      */           }
/*      */ 
/*      */           
/*      */           public void actionElement() {
/* 1432 */             Game.getCiv(InGame_Budget.this.iActiveCivID).updateResearchLevel(1);
/*      */             
/* 1434 */             MenuManager.addClickAnimation(new ClickAnimation(getPosX() + getWidth() / 2 + InGame_Budget.this.getMenuPosX(), getPosY() + getHeight() / 2 + InGame_Budget.this.getMenuPosY(), getWidth(), getHeight()));
/*      */           }
/*      */         });
/* 1437 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*      */     
/* 1439 */     menuElements.add(new ButtonStatsBudget_Icon(Images.gold, buttonX, buttonY, tButtonH2, tButtonH2, 2)
/*      */         {
/*      */           public int getSFX() {
/* 1442 */             return SoundsManager.SOUND_GOLD_LEVEL_2;
/*      */           }
/*      */ 
/*      */           
/*      */           public boolean isLeveLActive() {
/* 1447 */             return (Game.getCiv(InGame_Budget.this.iActiveCivID).getResearchLevel() == 2);
/*      */           }
/*      */ 
/*      */           
/*      */           public void buildElementHover() {
/* 1452 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 1453 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */             
/* 1455 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("IncreasedPay"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 1456 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.gold, CFG.PADDING, 0));
/* 1457 */             nElements.add(new MenuElement_HoverElement(nData));
/* 1458 */             nData.clear();
/*      */             
/* 1460 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Research") + ": ", "+" + CFG.getPrecision2(GameValues.budget.RESEARCH_LEVEL_RESEARCH[2] * 100.0F, 100) + "%", Game_Calendar.IMG_TECHNOLOGY, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 1461 */             nElements.add(new MenuElement_HoverElement(nData));
/* 1462 */             nData.clear();
/*      */             
/* 1464 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("ResearchCost") + ": ", "+" + CFG.getPrecision2(GameValues.budget.RESEARCH_LEVEL_COST[2] * 100.0F, 100) + "%", Images.gold, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.COLOR_TEXT_MODIFIER_NEGATIVE));
/* 1465 */             nElements.add(new MenuElement_HoverElement(nData));
/* 1466 */             nData.clear();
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
/* 1480 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*      */           }
/*      */ 
/*      */           
/*      */           public void actionElement() {
/* 1485 */             Game.getCiv(InGame_Budget.this.iActiveCivID).updateResearchLevel(2);
/*      */             
/* 1487 */             MenuManager.addClickAnimation(new ClickAnimation(getPosX() + getWidth() / 2 + InGame_Budget.this.getMenuPosX(), getPosY() + getHeight() / 2 + InGame_Budget.this.getMenuPosY(), getWidth(), getHeight()));
/*      */           }
/*      */ 
/*      */           
/*      */           protected void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 1492 */             if (isLeveLActive()) {
/* 1493 */               oSB.setColor(1.0F, 1.0F, 1.0F, isLeveLActive() ? 1.0F : (getIsHovered() ? 0.65F : 0.15F));
/* 1494 */               ImageManager.getImage(Game_Calendar.IMG_TECHNOLOGY).draw(oSB, getPosX() + getWidth() / 2 - ImageManager.getImage(Game_Calendar.IMG_TECHNOLOGY).getWidth() / 2 + iTranslateX, getPosY() + (getHeight() - ImageManager.getImage(Game_Calendar.IMG_TECHNOLOGY).getHeight()) / 2 + iTranslateY, ImageManager.getImage(Game_Calendar.IMG_TECHNOLOGY).getWidth(), ImageManager.getImage(Game_Calendar.IMG_TECHNOLOGY).getHeight());
/* 1495 */               oSB.setColor(Color.WHITE);
/*      */             } else {
/*      */               
/* 1498 */               super.drawText(oSB, iTranslateX, iTranslateY, isActive);
/*      */             } 
/*      */           }
/*      */         });
/* 1502 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*      */     
/* 1504 */     buttonX = paddingLeft;
/* 1505 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */ 
/*      */     
/* 1508 */     fGold = (Game.getCiv(this.iActiveCivID)).fArmyMaintenance;
/* 1509 */     menuElements.add(new ButtonStatsBudget(Game.lang.get("Military"), Game_Calendar.IMG_MANPOWER, paddingLeft, buttonY, tButtonW, tButtonH, tIconMaxW, (iRow++ % 2 == 0)));
/* 1510 */     menuElements.add(new ButtonStatsBudget_Right2(((fGold > 0.0F) ? "-" : "") + CFG.getPrecision2(fGold, 100), paddingLeft + tButtonW + CFG.PADDING, buttonY, tButtonRightW, tButtonH)
/*      */         {
/*      */           public String getTextToDraw() {
/* 1513 */             if (this.lastValue != (Game.getCiv(InGame_Budget.this.iActiveCivID)).fArmyMaintenance) {
/* 1514 */               float fVal = (Game.getCiv(InGame_Budget.this.iActiveCivID)).fArmyMaintenance;
/*      */               
/* 1516 */               if (fVal >= 1000.0F) {
/* 1517 */                 setText(((fVal > 0.0F) ? "-" : "") + CFG.getNumberWithSpaces("" + (int)fVal));
/*      */               } else {
/*      */                 
/* 1520 */                 setText(((fVal > 0.0F) ? "-" : "") + CFG.getPrecision2(fVal, 100));
/*      */               } 
/*      */               
/* 1523 */               this.lastValue = fVal;
/*      */               
/* 1525 */               if (fVal == 0.0F) {
/* 1526 */                 this.nColor = Colors.COLOR_TEXT_MODIFIER_NEUTRAL;
/* 1527 */                 this.nColorH = Colors.COLOR_TEXT_MODIFIER_NEUTRAL_HOVER;
/* 1528 */                 this.nColorA = Colors.COLOR_TEXT_MODIFIER_NEUTRAL_ACTIVE;
/* 1529 */               } else if (fVal > 0.0F) {
/* 1530 */                 this.nColor = Colors.COLOR_TEXT_MODIFIER_NEGATIVE;
/* 1531 */                 this.nColorH = Colors.COLOR_TEXT_MODIFIER_NEGATIVE_HOVER;
/* 1532 */                 this.nColorA = Colors.COLOR_TEXT_MODIFIER_NEGATIVE_ACTIVE;
/*      */               } else {
/* 1534 */                 this.nColor = Colors.COLOR_TEXT_MODIFIER_POSITIVE;
/* 1535 */                 this.nColorH = Colors.COLOR_TEXT_MODIFIER_POSITIVE_HOVER;
/* 1536 */                 this.nColorA = Colors.COLOR_TEXT_MODIFIER_POSITIVE_ACTIVE;
/*      */               } 
/*      */             } 
/*      */             
/* 1540 */             return super.getTextToDraw();
/*      */           }
/*      */         });
/* 1543 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */     
/* 1545 */     menuElements.add(new ButtonStatsBudget(Game.lang.get("ResearchCost"), Game_Calendar.IMG_TECHNOLOGY, paddingLeft, buttonY, tButtonW, tButtonH, tIconMaxW, (iRow++ % 2 == 0)));
/* 1546 */     menuElements.add(new ButtonStatsBudget_Right2("", paddingLeft + tButtonW + CFG.PADDING, buttonY, tButtonRightW, tButtonH)
/*      */         {
/*      */           public String getTextToDraw() {
/* 1549 */             if (this.lastValue != Game.getResearchCost(InGame_Budget.this.iActiveCivID)) {
/* 1550 */               float fVal = Game.getResearchCost(InGame_Budget.this.iActiveCivID);
/*      */               
/* 1552 */               if (fVal >= 1000.0F) {
/* 1553 */                 setText(((fVal > 0.0F) ? "-" : "") + CFG.getNumberWithSpaces("" + (int)fVal));
/*      */               } else {
/*      */                 
/* 1556 */                 setText(((fVal > 0.0F) ? "-" : "") + CFG.getPrecision2(fVal, 100));
/*      */               } 
/*      */               
/* 1559 */               this.lastValue = fVal;
/*      */               
/* 1561 */               if (fVal == 0.0F) {
/* 1562 */                 this.nColor = Colors.COLOR_TEXT_MODIFIER_NEUTRAL;
/* 1563 */                 this.nColorH = Colors.COLOR_TEXT_MODIFIER_NEUTRAL_HOVER;
/* 1564 */                 this.nColorA = Colors.COLOR_TEXT_MODIFIER_NEUTRAL_ACTIVE;
/* 1565 */               } else if (fVal > 0.0F) {
/* 1566 */                 this.nColor = Colors.COLOR_TEXT_MODIFIER_NEGATIVE;
/* 1567 */                 this.nColorH = Colors.COLOR_TEXT_MODIFIER_NEGATIVE_HOVER;
/* 1568 */                 this.nColorA = Colors.COLOR_TEXT_MODIFIER_NEGATIVE_ACTIVE;
/*      */               } else {
/* 1570 */                 this.nColor = Colors.COLOR_TEXT_MODIFIER_POSITIVE;
/* 1571 */                 this.nColorH = Colors.COLOR_TEXT_MODIFIER_POSITIVE_HOVER;
/* 1572 */                 this.nColorA = Colors.COLOR_TEXT_MODIFIER_POSITIVE_ACTIVE;
/*      */               } 
/*      */             } 
/*      */             
/* 1576 */             return super.getTextToDraw();
/*      */           }
/*      */ 
/*      */           
/*      */           public void buildElementHover() {
/* 1581 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 1582 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */             
/* 1584 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("ResearchCost") + ": ", CFG.getPrecision2(Game.getResearchCost(InGame_Budget.this.iActiveCivID), 100), Images.goldNegative, CFG.FONT_BOLD, CFG.FONT_BOLD, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 1585 */             nElements.add(new MenuElement_HoverElement(nData));
/* 1586 */             nData.clear();
/*      */             
/* 1588 */             nData.add(new MenuElement_HoverElement_Type_Text(" = " + Game.lang.get("ResearchPerMonth") + " * " + CFG.getPrecision2(GameValues.research.RESEARCH_MAINTENANCE_COST, 100), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/* 1589 */             nElements.add(new MenuElement_HoverElement(nData, false));
/* 1590 */             nData.clear();
/*      */             
/* 1592 */             nData.add(new MenuElement_HoverElement_Type_Line());
/* 1593 */             nElements.add(new MenuElement_HoverElement(nData));
/* 1594 */             nData.clear();
/*      */             
/* 1596 */             nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("ResearchPerMonth") + ": ", CFG.FONT_REGULAR_SMALL));
/* 1597 */             nData.add(new MenuElement_HoverElement_Type_Text("+" + CFG.getPrecision2((Game.getCiv(InGame_Budget.this.iActiveCivID)).fResearchPerMonth, 100), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 1598 */             nData.add(new MenuElement_HoverElement_Type_Image(Game_Calendar.IMG_TECHNOLOGY, CFG.PADDING, 0));
/* 1599 */             nElements.add(new MenuElement_HoverElement(nData));
/* 1600 */             nData.clear();
/*      */             
/* 1602 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*      */           }
/*      */         });
/* 1605 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */     
/* 1607 */     fGold = Game.getCiv(this.iActiveCivID).getProvinceMaintenance();
/* 1608 */     menuElements.add(new ButtonStatsBudget(Game.lang.get("ProvinceMaintenance"), Images.provinces, paddingLeft, buttonY, tButtonW, tButtonH, tIconMaxW, (iRow++ % 2 == 0))
/*      */         {
/*      */           public void actionElement() {
/* 1611 */             Game.menuManager.rebuildInGame_BudgetExpensesMaintenance();
/*      */           }
/*      */ 
/*      */           
/*      */           public void buildElementHover() {
/* 1616 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 1617 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */             
/* 1619 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("ProvinceMaintenance"), Colors.HOVER_GOLD));
/* 1620 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.provinces, CFG.PADDING, 0));
/* 1621 */             nElements.add(new MenuElement_HoverElement(nData));
/* 1622 */             nData.clear();
/*      */             
/* 1624 */             this.menuElementHover = new MenuElement_Hover(nElements, true);
/*      */           }
/*      */         });
/* 1627 */     menuElements.add(new ButtonStatsBudget_Right2(((fGold > 0.0F) ? "-" : "") + CFG.getPrecision2(fGold, 100), paddingLeft + tButtonW + CFG.PADDING, buttonY, tButtonRightW, tButtonH)
/*      */         {
/*      */           public String getTextToDraw() {
/* 1630 */             if (this.lastValue != Game.getCiv(InGame_Budget.this.iActiveCivID).getProvinceMaintenance()) {
/* 1631 */               float fVal = Game.getCiv(InGame_Budget.this.iActiveCivID).getProvinceMaintenance();
/*      */               
/* 1633 */               if (fVal >= 1000.0F) {
/* 1634 */                 setText(((fVal > 0.0F) ? "-" : "") + CFG.getNumberWithSpaces("" + (int)fVal));
/*      */               } else {
/*      */                 
/* 1637 */                 setText(((fVal > 0.0F) ? "-" : "") + CFG.getPrecision2(fVal, 100));
/*      */               } 
/*      */               
/* 1640 */               this.lastValue = fVal;
/*      */               
/* 1642 */               if (fVal == 0.0F) {
/* 1643 */                 this.nColor = Colors.COLOR_TEXT_MODIFIER_NEUTRAL;
/* 1644 */                 this.nColorH = Colors.COLOR_TEXT_MODIFIER_NEUTRAL_HOVER;
/* 1645 */                 this.nColorA = Colors.COLOR_TEXT_MODIFIER_NEUTRAL_ACTIVE;
/* 1646 */               } else if (fVal > 0.0F) {
/* 1647 */                 this.nColor = Colors.COLOR_TEXT_MODIFIER_NEGATIVE;
/* 1648 */                 this.nColorH = Colors.COLOR_TEXT_MODIFIER_NEGATIVE_HOVER;
/* 1649 */                 this.nColorA = Colors.COLOR_TEXT_MODIFIER_NEGATIVE_ACTIVE;
/*      */               } else {
/* 1651 */                 this.nColor = Colors.COLOR_TEXT_MODIFIER_POSITIVE;
/* 1652 */                 this.nColorH = Colors.COLOR_TEXT_MODIFIER_POSITIVE_HOVER;
/* 1653 */                 this.nColorA = Colors.COLOR_TEXT_MODIFIER_POSITIVE_ACTIVE;
/*      */               } 
/*      */             } 
/*      */             
/* 1657 */             return super.getTextToDraw();
/*      */           }
/*      */ 
/*      */           
/*      */           public void buildElementHover() {
/* 1662 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 1663 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */             
/* 1665 */             float fGold = Game.getCiv(InGame_Budget.this.iActiveCivID).getProvinceMaintenance();
/* 1666 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("ProvinceMaintenance") + ": ", ((fGold > 0.0F) ? "-" : "") + CFG.getPrecision2(fGold, 100), Images.gold, CFG.FONT_BOLD, CFG.FONT_BOLD, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 1667 */             nElements.add(new MenuElement_HoverElement(nData));
/* 1668 */             nData.clear();
/*      */             
/* 1670 */             nData.add(new MenuElement_HoverElement_Type_Line());
/* 1671 */             nElements.add(new MenuElement_HoverElement(nData));
/* 1672 */             nData.clear();
/*      */             
/* 1674 */             List<InGame_Budget.ProvValue> tProvinces = new ArrayList<>();
/*      */             
/* 1676 */             for (int i = 0; i < Game.getCiv(Game.player.iCivID).getNumOfProvinces(); i++) {
/* 1677 */               tProvinces.add(new InGame_Budget.ProvValue(Game.getCiv(Game.player.iCivID).getProvinceID(i), Game.getProvince(Game.getCiv(Game.player.iCivID).getProvinceID(i)).getProvinceMaintenance()));
/*      */             }
/*      */             
/* 1680 */             int tAdded = 0;
/*      */             
/* 1682 */             while (tProvinces.size() > 0 && tAdded++ < 10) {
/* 1683 */               int bestID = 0;
/*      */               
/* 1685 */               for (int j = tProvinces.size() - 1; j > 0; j--) {
/* 1686 */                 if (((InGame_Budget.ProvValue)tProvinces.get(j)).fValue > ((InGame_Budget.ProvValue)tProvinces.get(bestID)).fValue) {
/* 1687 */                   bestID = j;
/*      */                 }
/*      */               } 
/*      */               
/* 1691 */               if (((InGame_Budget.ProvValue)tProvinces.get(bestID)).fValue == 0.0F) {
/*      */                 break;
/*      */               }
/*      */               
/* 1695 */               nData.add(new MenuElement_HoverElement_Type_Text("" + tAdded + ". ", CFG.FONT_REGULAR_SMALL, Colors.HOVER_LEFT2));
/* 1696 */               nData.add(new MenuElement_HoverElement_Type_Text("" + Game.getProvince(((InGame_Budget.ProvValue)tProvinces.get(bestID)).iProvinceID).getProvinceName() + ": ", CFG.FONT_REGULAR_SMALL));
/* 1697 */               nData.add(new MenuElement_HoverElement_Type_Text(((((InGame_Budget.ProvValue)tProvinces.get(bestID)).fValue > 0.0F) ? "-" : "") + CFG.getPrecision2(((InGame_Budget.ProvValue)tProvinces.get(bestID)).fValue, 100), CFG.FONT_BOLD_SMALL, Colors.COLOR_TEXT_MODIFIER_NEGATIVE));
/* 1698 */               nData.add(new MenuElement_HoverElement_Type_Image(Images.gold, CFG.PADDING, 0));
/* 1699 */               nElements.add(new MenuElement_HoverElement(nData));
/* 1700 */               nData.clear();
/*      */               
/* 1702 */               tProvinces.remove(bestID);
/*      */             } 
/*      */             
/* 1705 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*      */           }
/*      */         });
/* 1708 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */     
/* 1710 */     fGold = Game.getCiv(this.iActiveCivID).getBuildingsMaintenance();
/* 1711 */     menuElements.add(new ButtonStatsBudget(Game.lang.get("BuildingsMaintenance"), Images.buildings, paddingLeft, buttonY, tButtonW, tButtonH, tIconMaxW, (iRow++ % 2 == 0))
/*      */         {
/*      */           public void actionElement() {
/* 1714 */             Game.menuManager.rebuildInGame_BudgetExpensesBuildingsMaintenance();
/*      */           }
/*      */ 
/*      */           
/*      */           public void buildElementHover() {
/* 1719 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 1720 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */             
/* 1722 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("BuildingsMaintenance"), Colors.HOVER_GOLD));
/* 1723 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.buildings, CFG.PADDING, 0));
/* 1724 */             nElements.add(new MenuElement_HoverElement(nData));
/* 1725 */             nData.clear();
/*      */             
/* 1727 */             this.menuElementHover = new MenuElement_Hover(nElements, true);
/*      */           }
/*      */         });
/* 1730 */     menuElements.add(new ButtonStatsBudget_Right2(((fGold > 0.0F) ? "-" : "") + CFG.getPrecision2(fGold, 100), paddingLeft + tButtonW + CFG.PADDING, buttonY, tButtonRightW, tButtonH)
/*      */         {
/*      */           public String getTextToDraw() {
/* 1733 */             if (this.lastValue != Game.getCiv(Game.player.iCivID).getBuildingsMaintenance()) {
/* 1734 */               float fVal = Game.getCiv(Game.player.iCivID).getBuildingsMaintenance();
/*      */               
/* 1736 */               if (fVal >= 1000.0F) {
/* 1737 */                 setText(((fVal > 0.0F) ? "-" : "") + CFG.getNumberWithSpaces("" + (int)fVal));
/*      */               } else {
/*      */                 
/* 1740 */                 setText(((fVal > 0.0F) ? "-" : "") + CFG.getPrecision2(fVal, 100));
/*      */               } 
/*      */               
/* 1743 */               this.lastValue = fVal;
/*      */               
/* 1745 */               if (fVal == 0.0F) {
/* 1746 */                 this.nColor = Colors.COLOR_TEXT_MODIFIER_NEUTRAL;
/* 1747 */                 this.nColorH = Colors.COLOR_TEXT_MODIFIER_NEUTRAL_HOVER;
/* 1748 */                 this.nColorA = Colors.COLOR_TEXT_MODIFIER_NEUTRAL_ACTIVE;
/* 1749 */               } else if (fVal > 0.0F) {
/* 1750 */                 this.nColor = Colors.COLOR_TEXT_MODIFIER_NEGATIVE;
/* 1751 */                 this.nColorH = Colors.COLOR_TEXT_MODIFIER_NEGATIVE_HOVER;
/* 1752 */                 this.nColorA = Colors.COLOR_TEXT_MODIFIER_NEGATIVE_ACTIVE;
/*      */               } else {
/* 1754 */                 this.nColor = Colors.COLOR_TEXT_MODIFIER_POSITIVE;
/* 1755 */                 this.nColorH = Colors.COLOR_TEXT_MODIFIER_POSITIVE_HOVER;
/* 1756 */                 this.nColorA = Colors.COLOR_TEXT_MODIFIER_POSITIVE_ACTIVE;
/*      */               } 
/*      */             } 
/*      */             
/* 1760 */             return super.getTextToDraw();
/*      */           }
/*      */ 
/*      */           
/*      */           public void buildElementHover() {
/* 1765 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 1766 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */             
/* 1768 */             float fGold = Game.getCiv(InGame_Budget.this.iActiveCivID).getBuildingsMaintenance();
/* 1769 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("BuildingsMaintenance") + ": ", ((fGold > 0.0F) ? "-" : "") + CFG.getPrecision2(fGold, 100), Images.gold, CFG.FONT_BOLD, CFG.FONT_BOLD, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 1770 */             nElements.add(new MenuElement_HoverElement(nData));
/* 1771 */             nData.clear();
/*      */             
/* 1773 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*      */           }
/*      */         });
/* 1776 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */     
/* 1778 */     menuElements.add(new ButtonStatsBudget(Game.lang.get("Interest"), Images.loan, paddingLeft, buttonY, tButtonW, tButtonH, tIconMaxW, (iRow++ % 2 == 0))
/*      */         {
/*      */           public void actionElement() {
/* 1781 */             if (Game.menuManager.getVisibleInGame_TakeLoanRepay()) {
/* 1782 */               Game.menuManager.setVisibleInGame_TakeLoanRepay(false);
/*      */             } else {
/*      */               
/* 1785 */               Game.menuManager.rebuildInGame_TakeLoanRepay();
/* 1786 */               Game.menuManager.setVisibleInGame_TakeLoan(false);
/*      */             } 
/*      */           }
/*      */ 
/*      */           
/*      */           public void buildElementHover() {
/* 1792 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 1793 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */             
/* 1795 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Loans") + ": ", CFG.FONT_REGULAR_SMALL));
/* 1796 */             nData.add(new MenuElement_HoverElement_Type_TextTitle("" + (Game.getCiv(Game.player.iCivID)).iLoansSize, CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 1797 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle(Images.loan, CFG.PADDING, 0));
/* 1798 */             nElements.add(new MenuElement_HoverElement(nData));
/* 1799 */             nData.clear();
/*      */             
/* 1801 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("MaximumNumberOfLoans") + ": ", CFG.FONT_REGULAR_SMALL));
/* 1802 */             nData.add(new MenuElement_HoverElement_Type_TextTitle("" + Game.getLoanMaxNumber(Game.player.iCivID), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 1803 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle(Images.loan, CFG.PADDING, 0));
/* 1804 */             nElements.add(new MenuElement_HoverElement(nData));
/* 1805 */             nData.clear();
/*      */             
/* 1807 */             if ((Game.getCiv(Game.player.iCivID)).iLoansSize > 0) {
/* 1808 */               nData.add(new MenuElement_HoverElement_Type_Line());
/* 1809 */               nElements.add(new MenuElement_HoverElement(nData));
/* 1810 */               nData.clear();
/*      */               
/* 1812 */               for (int i = 0; i < (Game.getCiv(Game.player.iCivID)).iLoansSize; i++) {
/* 1813 */                 nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Total") + ": ", CFG.FONT_REGULAR_SMALL));
/* 1814 */                 nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(((Loan)(Game.getCiv(Game.player.iCivID)).loans.get(i)).getLoanValueLeft(), 100), CFG.FONT_BOLD_SMALL, Colors.HOVER_RIGHT));
/* 1815 */                 nData.add(new MenuElement_HoverElement_Type_Text(" / " + CFG.getPrecision2(((Loan)(Game.getCiv(Game.player.iCivID)).loans.get(i)).fLoanValue, 100), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 1816 */                 nData.add(new MenuElement_HoverElement_Type_Image(Images.loan, CFG.PADDING, 0));
/* 1817 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 1818 */                 nData.clear();
/*      */                 
/* 1820 */                 nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("EveryMonth") + ": ", CFG.FONT_REGULAR_SMALL));
/* 1821 */                 nData.add(new MenuElement_HoverElement_Type_Text("-" + CFG.getPrecision2(((Loan)(Game.getCiv(Game.player.iCivID)).loans.get(i)).fInterestPerMonth, 100), CFG.FONT_BOLD_SMALL, Colors.COLOR_TEXT_MODIFIER_NEGATIVE));
/* 1822 */                 nData.add(new MenuElement_HoverElement_Type_Image(Images.gold, CFG.PADDING, 0));
/* 1823 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 1824 */                 nData.clear();
/*      */                 
/* 1826 */                 nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Expires") + ": ", CFG.FONT_REGULAR_SMALL));
/* 1827 */                 nData.add(new MenuElement_HoverElement_Type_Text("" + Game_Calendar.getNumOfDates_ByTurnID(((Loan)(Game.getCiv(Game.player.iCivID)).loans.get(i)).iExpires_TurnID), CFG.FONT_BOLD_SMALL, Colors.HOVER_RIGHT));
/* 1828 */                 nData.add(new MenuElement_HoverElement_Type_Image(Images.time, CFG.PADDING, 0));
/* 1829 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 1830 */                 nData.clear();
/*      */                 
/* 1832 */                 if (i != (Game.getCiv(Game.player.iCivID)).iLoansSize - 1) {
/* 1833 */                   nData.add(new MenuElement_HoverElement_Type_Line());
/* 1834 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 1835 */                   nData.clear();
/*      */                 } 
/*      */               } 
/*      */             } 
/*      */             
/* 1840 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*      */           }
/*      */         });
/* 1843 */     menuElements.add(new ButtonStatsBudget_Right2("0", paddingLeft + tButtonW + CFG.PADDING, buttonY, tButtonRightW, tButtonH)
/*      */         {
/*      */           public String getTextToDraw() {
/* 1846 */             if (this.lastValue != (Game.getCiv(Game.player.iCivID)).fLoansCost) {
/* 1847 */               float fVal = (Game.getCiv(Game.player.iCivID)).fLoansCost;
/*      */               
/* 1849 */               if (fVal >= 1000.0F) {
/* 1850 */                 setText(((fVal > 0.005F) ? "-" : "") + CFG.getNumberWithSpaces("" + (int)fVal));
/*      */               } else {
/*      */                 
/* 1853 */                 setText(((fVal > 0.005F) ? "-" : "") + CFG.getPrecision2(fVal, 100));
/*      */               } 
/*      */               
/* 1856 */               this.lastValue = fVal;
/*      */               
/* 1858 */               if (fVal == 0.0F) {
/* 1859 */                 this.nColor = Colors.COLOR_TEXT_MODIFIER_NEUTRAL;
/* 1860 */                 this.nColorH = Colors.COLOR_TEXT_MODIFIER_NEUTRAL_HOVER;
/* 1861 */                 this.nColorA = Colors.COLOR_TEXT_MODIFIER_NEUTRAL_ACTIVE;
/* 1862 */               } else if (fVal > 0.0F) {
/* 1863 */                 this.nColor = Colors.COLOR_TEXT_MODIFIER_NEGATIVE;
/* 1864 */                 this.nColorH = Colors.COLOR_TEXT_MODIFIER_NEGATIVE_HOVER;
/* 1865 */                 this.nColorA = Colors.COLOR_TEXT_MODIFIER_NEGATIVE_ACTIVE;
/*      */               } else {
/* 1867 */                 this.nColor = Colors.COLOR_TEXT_MODIFIER_POSITIVE;
/* 1868 */                 this.nColorH = Colors.COLOR_TEXT_MODIFIER_POSITIVE_HOVER;
/* 1869 */                 this.nColorA = Colors.COLOR_TEXT_MODIFIER_POSITIVE_ACTIVE;
/*      */               } 
/*      */             } 
/*      */             
/* 1873 */             return super.getTextToDraw();
/*      */           }
/*      */         });
/* 1876 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */     
/* 1878 */     menuElements.add(new ButtonStatsBudget(Game.lang.get("AdditionalExpenses"), Images.diplomacy, paddingLeft, buttonY, tButtonW, tButtonH, tIconMaxW, (iRow++ % 2 == 0))
/*      */         {
/*      */           public void buildElementHover() {
/* 1881 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 1882 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */             
/* 1884 */             nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("MilitaryAcademy") + ": ", CFG.FONT_REGULAR_SMALL));
/* 1885 */             nData.add(new MenuElement_HoverElement_Type_Text(CFG.getPrecision2(Game.getMilitaryAcademy_MaintenanceCost(InGame_Budget.this.iActiveCivID), 100), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 1886 */             nData.add(new MenuElement_HoverElement_Type_Image(Images.gold, CFG.PADDING, 0));
/* 1887 */             nElements.add(new MenuElement_HoverElement(nData));
/* 1888 */             nData.clear();
/*      */             
/* 1890 */             nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("MilitaryAcademyForGenerals") + ": ", CFG.FONT_REGULAR_SMALL));
/* 1891 */             nData.add(new MenuElement_HoverElement_Type_Text(CFG.getPrecision2(Game.getMilitaryAcademyForGenerals_MaintenanceCost(InGame_Budget.this.iActiveCivID), 100), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 1892 */             nData.add(new MenuElement_HoverElement_Type_Image(Images.gold, CFG.PADDING, 0));
/* 1893 */             nElements.add(new MenuElement_HoverElement(nData));
/* 1894 */             nData.clear();
/*      */             
/* 1896 */             if ((Game.getCiv(Game.player.iCivID)).fExpenseVassal > 0.0F) {
/* 1897 */               nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get(Game_Ages.getLord()) + ": ", CFG.FONT_REGULAR_SMALL));
/* 1898 */               nData.add(new MenuElement_HoverElement_Type_Text((((Game.getCiv(Game.player.iCivID)).fExpenseVassal > 0.0F) ? "-" : "") + CFG.getPrecision2((Game.getCiv(Game.player.iCivID)).fExpenseVassal, 100), CFG.FONT_BOLD_SMALL, Colors.HOVER_NEGATIVE));
/* 1899 */               nData.add(new MenuElement_HoverElement_Type_Image(Images.gold, CFG.PADDING, 0));
/* 1900 */               nElements.add(new MenuElement_HoverElement(nData));
/* 1901 */               nData.clear();
/*      */             } 
/*      */             
/* 1904 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*      */           }
/*      */         });
/* 1907 */     menuElements.add(new ButtonStatsBudget_Right2("" + CFG.getPrecision2(-Game.getCiv(this.iActiveCivID).getAdditionalExpenses(), 100), paddingLeft + tButtonW + CFG.PADDING, buttonY, tButtonRightW, tButtonH)
/*      */         {
/*      */           public void buildElementHover() {
/* 1910 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 1911 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */             
/* 1913 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Gold") + ": ", getText(), Images.gold, CFG.FONT_BOLD, CFG.FONT_BOLD, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 1914 */             nElements.add(new MenuElement_HoverElement(nData));
/* 1915 */             nData.clear();
/*      */             
/* 1917 */             nData.add(new MenuElement_HoverElement_Type_Line());
/* 1918 */             nElements.add(new MenuElement_HoverElement(nData));
/* 1919 */             nData.clear();
/*      */             
/* 1921 */             nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("MilitaryAcademy") + ": ", CFG.FONT_REGULAR_SMALL));
/* 1922 */             nData.add(new MenuElement_HoverElement_Type_Text(CFG.getPrecision2(Game.getMilitaryAcademy_MaintenanceCost(InGame_Budget.this.iActiveCivID), 100), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 1923 */             nData.add(new MenuElement_HoverElement_Type_Image(Images.gold, CFG.PADDING, 0));
/* 1924 */             nElements.add(new MenuElement_HoverElement(nData));
/* 1925 */             nData.clear();
/*      */             
/* 1927 */             nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("MilitaryAcademyForGenerals") + ": ", CFG.FONT_REGULAR_SMALL));
/* 1928 */             nData.add(new MenuElement_HoverElement_Type_Text(CFG.getPrecision2(Game.getMilitaryAcademyForGenerals_MaintenanceCost(InGame_Budget.this.iActiveCivID), 100), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 1929 */             nData.add(new MenuElement_HoverElement_Type_Image(Images.gold, CFG.PADDING, 0));
/* 1930 */             nElements.add(new MenuElement_HoverElement(nData));
/* 1931 */             nData.clear();
/*      */             
/* 1933 */             if ((Game.getCiv(Game.player.iCivID)).fExpenseVassal > 0.0F) {
/* 1934 */               nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get(Game_Ages.getLord()) + ": ", CFG.FONT_REGULAR_SMALL));
/* 1935 */               nData.add(new MenuElement_HoverElement_Type_Text((((Game.getCiv(Game.player.iCivID)).fExpenseVassal > 0.0F) ? "-" : "") + CFG.getPrecision2((Game.getCiv(Game.player.iCivID)).fExpenseVassal, 100), CFG.FONT_BOLD_SMALL, Colors.HOVER_NEGATIVE));
/* 1936 */               nData.add(new MenuElement_HoverElement_Type_Image(Images.gold, CFG.PADDING, 0));
/* 1937 */               nElements.add(new MenuElement_HoverElement(nData));
/* 1938 */               nData.clear();
/*      */             } 
/*      */             
/* 1941 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*      */           }
/*      */ 
/*      */           
/*      */           public String getTextToDraw() {
/* 1946 */             if (this.lastValue != (Game.getCiv(Game.player.iCivID)).fLoansCost) {
/* 1947 */               float fVal = Game.getCiv(InGame_Budget.this.iActiveCivID).getAdditionalExpenses();
/*      */               
/* 1949 */               if (fVal >= 1000.0F) {
/* 1950 */                 setText(((fVal > 0.005F) ? "-" : "") + CFG.getNumberWithSpaces("" + (int)fVal));
/*      */               } else {
/*      */                 
/* 1953 */                 setText(((fVal > 0.005F) ? "-" : "") + CFG.getPrecision2(fVal, 100));
/*      */               } 
/*      */               
/* 1956 */               this.lastValue = fVal;
/*      */               
/* 1958 */               if (fVal == 0.0F) {
/* 1959 */                 this.nColor = Colors.COLOR_TEXT_MODIFIER_NEUTRAL;
/* 1960 */                 this.nColorH = Colors.COLOR_TEXT_MODIFIER_NEUTRAL_HOVER;
/* 1961 */                 this.nColorA = Colors.COLOR_TEXT_MODIFIER_NEUTRAL_ACTIVE;
/* 1962 */               } else if (fVal > 0.0F) {
/* 1963 */                 this.nColor = Colors.COLOR_TEXT_MODIFIER_NEGATIVE;
/* 1964 */                 this.nColorH = Colors.COLOR_TEXT_MODIFIER_NEGATIVE_HOVER;
/* 1965 */                 this.nColorA = Colors.COLOR_TEXT_MODIFIER_NEGATIVE_ACTIVE;
/*      */               } else {
/* 1967 */                 this.nColor = Colors.COLOR_TEXT_MODIFIER_POSITIVE;
/* 1968 */                 this.nColorH = Colors.COLOR_TEXT_MODIFIER_POSITIVE_HOVER;
/* 1969 */                 this.nColorA = Colors.COLOR_TEXT_MODIFIER_POSITIVE_ACTIVE;
/*      */               } 
/*      */             } 
/*      */             
/* 1973 */             return super.getTextToDraw();
/*      */           }
/*      */         });
/* 1976 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */     
/* 1978 */     fGold = Game.getCiv(this.iActiveCivID).getInflation() * 100.0F;
/* 1979 */     menuElements.add(new ButtonStatsBudget(Game.lang.get("Inflation"), Images.inflation, paddingLeft, buttonY, tButtonW, tButtonH, tIconMaxW, (iRow++ % 2 == 0))
/*      */         {
/*      */           public void actionElement() {
/* 1982 */             if (Game.getCiv(Game.player.iCivID).reduceInflation()) {
/* 1983 */               Game.player.currSituation.updateCurrentSituation();
/*      */               
/* 1985 */               InGame_Info.iCivID = Game.player.iCivID;
/* 1986 */               InGame_Info.iCivID2 = 0;
/*      */               
/* 1988 */               Game.menuManager.rebuildInGame_Info(Game.lang.get("InflationReduced"), Game.lang.get("Inflation") + ": " + CFG.getPrecision2(Game.getCiv(Game.player.iCivID).getInflation() * 100.0F, 100) + "%");
/* 1989 */               InGame_Info.imgID = Images.infoCrown;
/*      */             } 
/*      */           }
/*      */ 
/*      */           
/*      */           public void buildElementHover() {
/* 1995 */             this.menuElementHover = InGame_Budget.getHoverInflation(InGame_Budget.this.iActiveCivID);
/*      */           }
/*      */         });
/* 1998 */     menuElements.add(new ButtonStatsBudget_Right2(((fGold > 0.0F) ? "+" : "") + CFG.getPrecision2(Game.getCiv(this.iActiveCivID).getInflation() * 100.0F, 100) + "%", paddingLeft + tButtonW + CFG.PADDING, buttonY, tButtonRightW, tButtonH)
/*      */         {
/*      */           public String getTextToDraw() {
/* 2001 */             if (this.lastValue != Game.getCiv(Game.player.iCivID).getInflation()) {
/* 2002 */               float fVal = Game.getCiv(Game.player.iCivID).getInflation();
/* 2003 */               setText(((fVal > 0.0F) ? "+" : "") + CFG.getPrecision2(fVal * 100.0F, 100) + "%");
/* 2004 */               this.lastValue = fVal;
/*      */               
/* 2006 */               if (fVal == 0.0F) {
/* 2007 */                 this.nColor = Colors.COLOR_TEXT_MODIFIER_NEUTRAL;
/* 2008 */                 this.nColorH = Colors.COLOR_TEXT_MODIFIER_NEUTRAL_HOVER;
/* 2009 */                 this.nColorA = Colors.COLOR_TEXT_MODIFIER_NEUTRAL_ACTIVE;
/* 2010 */               } else if (fVal > 0.0F) {
/* 2011 */                 this.nColor = Colors.COLOR_TEXT_MODIFIER_NEGATIVE;
/* 2012 */                 this.nColorH = Colors.COLOR_TEXT_MODIFIER_NEGATIVE_HOVER;
/* 2013 */                 this.nColorA = Colors.COLOR_TEXT_MODIFIER_NEGATIVE_ACTIVE;
/*      */               } else {
/* 2015 */                 this.nColor = Colors.COLOR_TEXT_MODIFIER_POSITIVE;
/* 2016 */                 this.nColorH = Colors.COLOR_TEXT_MODIFIER_POSITIVE_HOVER;
/* 2017 */                 this.nColorA = Colors.COLOR_TEXT_MODIFIER_POSITIVE_ACTIVE;
/*      */               } 
/*      */             } 
/*      */             
/* 2021 */             return super.getTextToDraw();
/*      */           }
/*      */ 
/*      */           
/*      */           public void actionElement() {
/* 2026 */             if (Game.getCiv(Game.player.iCivID).reduceInflation()) {
/* 2027 */               Game.player.currSituation.updateCurrentSituation();
/*      */               
/* 2029 */               InGame_Info.iCivID = Game.player.iCivID;
/* 2030 */               InGame_Info.iCivID2 = 0;
/*      */               
/* 2032 */               Game.menuManager.rebuildInGame_Info(Game.lang.get("InflationReduced"), Game.lang.get("Inflation") + ": " + CFG.getPrecision2(Game.getCiv(Game.player.iCivID).getInflation() * 100.0F, 100) + "%");
/* 2033 */               InGame_Info.imgID = Images.infoCrown;
/*      */             } 
/*      */           }
/*      */ 
/*      */           
/*      */           public void buildElementHover() {
/* 2039 */             this.menuElementHover = InGame_Budget.getHoverInflation(InGame_Budget.this.iActiveCivID);
/*      */           }
/*      */         });
/* 2042 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */ 
/*      */     
/* 2045 */     menuElements.add(new Text_Title_v2_TextLR(Game.lang.get("ProsperityTier"), CFG.FONT_BOLD, CFG.BUTTON_WIDTH / 4, Images.boxTitleBORDERWIDTH, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 6, Game.getProsperityLevel(Game.player.iCivID))
/*      */         {
/*      */           public void buildElementHover() {
/* 2048 */             this.menuElementHover = InGame_Budget.this.getHoverProsperity(Game.player.iCivID);
/*      */           }
/*      */ 
/*      */           
/*      */           protected Color getColor2(boolean isActive) {
/* 2053 */             return Colors.getEconomyColor((int)((Game.getCiv(Game.player.iCivID)).fProsperity_AverageEconomy / GameValues.prosperity.PROSPERITY_INCOME), 1.0F);
/*      */           }
/*      */         });
/* 2056 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */     
/* 2058 */     menuElements.add(new ButtonStatsBudget(Game.lang.get("MonthlyIncomeEconomy"), Images.goldPositive, paddingLeft, buttonY, tButtonW, CFG.TEXT_HEIGHT + CFG.PADDING * 6, tIconMaxW, false)
/*      */         {
/*      */           public void buildElementHover() {
/* 2061 */             this.menuElementHover = InGame_Budget.this.getHoverProsperity(Game.player.iCivID);
/*      */           }
/*      */         });
/* 2064 */     menuElements.add(new ButtonStatsBudget_Right2("+" + CFG.getPrecision2((Game.getCiv(Game.player.iCivID)).fProsperity_AverageEconomy * GameValues.prosperity.PROSPERITY_INCOME, 100) + "%", paddingLeft + tButtonW + CFG.PADDING, buttonY, tButtonRightW, CFG.TEXT_HEIGHT + CFG.PADDING * 6)
/*      */         {
/*      */           public void buildElementHover() {
/* 2067 */             this.menuElementHover = InGame_Budget.this.getHoverProsperity(Game.player.iCivID);
/*      */           }
/*      */ 
/*      */           
/*      */           protected Color getColor(boolean isActive) {
/* 2072 */             return Colors.getColorPositive(isActive, getIsHovered());
/*      */           }
/*      */         });
/* 2075 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */ 
/*      */     
/* 2078 */     menuElements.add(new Text_Title_v2_TextLR(Game.lang.get("Loans"), CFG.BUTTON_WIDTH / 4, Images.boxTitleBORDERWIDTH, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 4, ""));
/* 2079 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */     
/* 2081 */     menuElements.add(new ButtonStatsBudget(Game.lang.get("Loans"), Images.loan, paddingLeft, buttonY, tButtonW, CFG.TEXT_HEIGHT + CFG.PADDING * 6, tIconMaxW, false)
/*      */         {
/*      */           public void actionElement() {
/* 2084 */             InGame_Budget.actionTakeLoan();
/*      */           }
/*      */ 
/*      */           
/*      */           public void buildElementHover() {
/* 2089 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 2090 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */             
/* 2092 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("TakeLoan"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 2093 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.loan, CFG.PADDING, 0));
/* 2094 */             nElements.add(new MenuElement_HoverElement(nData));
/* 2095 */             nData.clear();
/*      */             
/* 2097 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Loan") + ": ", CFG.getPrecision2(Game.getLoanValue(Game.player.iCivID), 100), Images.gold, CFG.FONT_BOLD, CFG.FONT_BOLD, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 2098 */             nElements.add(new MenuElement_HoverElement(nData));
/* 2099 */             nData.clear();
/*      */             
/* 2101 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*      */           }
/*      */         });
/* 2104 */     menuElements.add(new ButtonStatsBudget_Right2("" + (Game.getCiv(Game.player.iCivID)).iLoansSize + " / " + Game.getLoanMaxNumber(Game.player.iCivID), paddingLeft + tButtonW + CFG.PADDING, buttonY, tButtonRightW, CFG.TEXT_HEIGHT + CFG.PADDING * 6) {
/* 2105 */           int currentNum = 0;
/*      */           
/*      */           public void setCurrent(int nCurrent) {
/* 2108 */             this.currentNum = nCurrent;
/*      */           }
/*      */           
/*      */           public void actionElement() {
/* 2112 */             InGame_Budget.actionTakeLoan();
/*      */           }
/*      */ 
/*      */           
/*      */           public String getTextToDraw() {
/* 2117 */             if (this.currentNum != (Game.getCiv(Game.player.iCivID)).iLoansSize) {
/* 2118 */               this.currentNum = (Game.getCiv(Game.player.iCivID)).iLoansSize;
/* 2119 */               setText("" + (Game.getCiv(Game.player.iCivID)).iLoansSize + " / " + Game.getLoanMaxNumber(Game.player.iCivID));
/*      */             } 
/*      */             
/* 2122 */             return super.getTextToDraw();
/*      */           }
/*      */ 
/*      */           
/*      */           public void buildElementHover() {
/* 2127 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 2128 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */             
/* 2130 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("TakeLoan"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 2131 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.loan, CFG.PADDING, 0));
/* 2132 */             nElements.add(new MenuElement_HoverElement(nData));
/* 2133 */             nData.clear();
/*      */             
/* 2135 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Loan") + ": ", CFG.getPrecision2(Game.getLoanValue(Game.player.iCivID), 100), Images.gold, CFG.FONT_BOLD, CFG.FONT_BOLD, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 2136 */             nElements.add(new MenuElement_HoverElement(nData));
/* 2137 */             nData.clear();
/*      */             
/* 2139 */             nData.add(new MenuElement_HoverElement_Type_Line());
/* 2140 */             nElements.add(new MenuElement_HoverElement(nData));
/* 2141 */             nData.clear();
/*      */             
/* 2143 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Loans") + ": ", CFG.FONT_REGULAR_SMALL));
/* 2144 */             nData.add(new MenuElement_HoverElement_Type_TextTitle("" + (Game.getCiv(Game.player.iCivID)).iLoansSize, CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 2145 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle(Images.loan, CFG.PADDING, 0));
/* 2146 */             nElements.add(new MenuElement_HoverElement(nData));
/* 2147 */             nData.clear();
/*      */             
/* 2149 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("MaximumNumberOfLoans") + ": ", CFG.FONT_REGULAR_SMALL));
/* 2150 */             nData.add(new MenuElement_HoverElement_Type_TextTitle("" + Game.getLoanMaxNumber(Game.player.iCivID), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 2151 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle(Images.loan, CFG.PADDING, 0));
/* 2152 */             nElements.add(new MenuElement_HoverElement(nData));
/* 2153 */             nData.clear();
/*      */             
/* 2155 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*      */           }
/*      */         });
/* 2158 */     ((MenuElement)menuElements.get(menuElements.size() - 1)).setCurrent((Game.getCiv(Game.player.iCivID)).iLoansSize);
/* 2159 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING * 2;
/*      */ 
/*      */     
/* 2162 */     paddingLeft += CFG.PADDING;
/* 2163 */     menuElements.add(new ButtonGame(Game.lang.get("RepayLoans"), CFG.FONT_REGULAR, -1, paddingLeft, buttonY, (menuWidth - paddingLeft * 2 - CFG.PADDING) / 2, true)
/*      */         {
/*      */           public void actionElement() {
/* 2166 */             if (Game.menuManager.getVisibleInGame_TakeLoanRepay()) {
/* 2167 */               Game.menuManager.setVisibleInGame_TakeLoanRepay(false);
/*      */             } else {
/*      */               
/* 2170 */               Game.menuManager.rebuildInGame_TakeLoanRepay();
/* 2171 */               Game.menuManager.setVisibleInGame_TakeLoan(false);
/*      */             } 
/*      */           }
/*      */ 
/*      */           
/*      */           public void buildElementHover() {
/* 2177 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 2178 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */             
/* 2180 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("RepayLoans"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 2181 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.loan, CFG.PADDING, 0));
/* 2182 */             nElements.add(new MenuElement_HoverElement(nData));
/* 2183 */             nData.clear();
/*      */             
/* 2185 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Loans") + ": ", CFG.FONT_REGULAR_SMALL));
/* 2186 */             nData.add(new MenuElement_HoverElement_Type_TextTitle("" + (Game.getCiv(Game.player.iCivID)).iLoansSize, CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 2187 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle(Images.loan, CFG.PADDING, 0));
/* 2188 */             nElements.add(new MenuElement_HoverElement(nData));
/* 2189 */             nData.clear();
/*      */             
/* 2191 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("MaximumNumberOfLoans") + ": ", CFG.FONT_REGULAR_SMALL));
/* 2192 */             nData.add(new MenuElement_HoverElement_Type_TextTitle("" + Game.getLoanMaxNumber(Game.player.iCivID), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 2193 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle(Images.loan, CFG.PADDING, 0));
/* 2194 */             nElements.add(new MenuElement_HoverElement(nData));
/* 2195 */             nData.clear();
/*      */             
/* 2197 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*      */           }
/*      */         });
/* 2200 */     menuElements.add(new ButtonGame(Game.lang.get("TakeLoan"), CFG.FONT_REGULAR, -1, paddingLeft + CFG.PADDING + (menuWidth - paddingLeft * 2 - CFG.PADDING) / 2, buttonY, (menuWidth - paddingLeft * 2 - CFG.PADDING) / 2, true)
/*      */         {
/*      */           public void actionElement() {
/* 2203 */             InGame_Budget.actionTakeLoan();
/*      */           }
/*      */ 
/*      */           
/*      */           public void buildElementHover() {
/* 2208 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 2209 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */             
/* 2211 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("TakeLoan"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 2212 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.loan, CFG.PADDING, 0));
/* 2213 */             nElements.add(new MenuElement_HoverElement(nData));
/* 2214 */             nData.clear();
/*      */             
/* 2216 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Loan") + ": ", CFG.getPrecision2(Game.getLoanValue(Game.player.iCivID), 100), Images.gold, CFG.FONT_BOLD, CFG.FONT_BOLD, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 2217 */             nElements.add(new MenuElement_HoverElement(nData));
/* 2218 */             nData.clear();
/*      */             
/* 2220 */             nData.add(new MenuElement_HoverElement_Type_Line());
/* 2221 */             nElements.add(new MenuElement_HoverElement(nData));
/* 2222 */             nData.clear();
/*      */             
/* 2224 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Loans") + ": ", CFG.FONT_REGULAR_SMALL));
/* 2225 */             nData.add(new MenuElement_HoverElement_Type_TextTitle("" + (Game.getCiv(Game.player.iCivID)).iLoansSize, CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 2226 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle(Images.loan, CFG.PADDING, 0));
/* 2227 */             nElements.add(new MenuElement_HoverElement(nData));
/* 2228 */             nData.clear();
/*      */             
/* 2230 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("MaximumNumberOfLoans") + ": ", CFG.FONT_REGULAR_SMALL));
/* 2231 */             nData.add(new MenuElement_HoverElement_Type_TextTitle("" + Game.getLoanMaxNumber(Game.player.iCivID), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 2232 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle(Images.loan, CFG.PADDING, 0));
/* 2233 */             nElements.add(new MenuElement_HoverElement(nData));
/* 2234 */             nData.clear();
/*      */             
/* 2236 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*      */           }
/*      */         });
/* 2239 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING * 2;
/*      */     
/* 2241 */     buttonY += CFG.PADDING;
/* 2242 */     int menuHeight = Math.min(buttonY, CFG.GAME_HEIGHT - menuY - CFG.PADDING * 3);
/*      */     
/* 2244 */     menuElements.add(new Empty(0, 0, menuWidth, Math.max(buttonY, menuHeight)));
/*      */     
/* 2246 */     initMenu((MenuTitle)new MenuTitleIMG_FlagCenter(Game.lang.get("Treasury"), Game.getCiv(this.iActiveCivID).getCivName(), false, false, Images.title500)
/*      */         {
/*      */           public int getFlagCivID() {
/* 2249 */             return InGame_Budget.this.iActiveCivID;
/*      */           }
/*      */ 
/*      */           
/*      */           public long getTime() {
/* 2254 */             return InGame_Budget.lTime;
/*      */           }
/*      */         }menuX, menuY, menuWidth, menuHeight, menuElements, false, true);
/*      */     
/* 2258 */     this.drawScrollPositionAlways = false;
/*      */   }
/*      */ 
/*      */   
/*      */   public void updateLanguage() {
/* 2263 */     super.updateLanguage();
/*      */     
/* 2265 */     getTitle().setText(Game.lang.get("Treasury"));
/*      */   }
/*      */ 
/*      */   
/*      */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 2270 */     if (lTime + 60L >= CFG.currentTimeMillis) {
/* 2271 */       iTranslateX = iTranslateX - CFG.BUTTON_WIDTH + (int)(CFG.BUTTON_WIDTH * (float)(CFG.currentTimeMillis - lTime) / 60.0F);
/*      */     }
/*      */     
/* 2274 */     Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() - getTitle().getHeight() + iTranslateY, getWidth(), getHeight() + getTitle().getHeight() + CFG.PADDING);
/* 2275 */     Renderer.drawMenusBox(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight() + CFG.PADDING, false, Images.insideTop500, Images.insideBot500);
/* 2276 */     ImageManager.getImage(Images.budgetOver).draw2(oSB, getPosX() + getWidth() / 2 - ImageManager.getImage(Images.budgetOver).getWidth() / 2 + iTranslateX, getPosY() + iTranslateY, getWidth(), Math.min(getHeight(), ImageManager.getImage(Images.budgetOver).getHeight()));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 2286 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*      */   }
/*      */ 
/*      */   
/*      */   public void setVisible(boolean visible) {
/* 2291 */     super.setVisible(visible);
/* 2292 */     lTime = CFG.currentTimeMillis;
/*      */   }
/*      */   
/*      */   public static MenuElement_Hover getHoverCorruption() {
/* 2296 */     List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 2297 */     List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */     
/* 2299 */     nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Corruption") + ": ", CFG.FONT_BOLD));
/* 2300 */     nData.add(new MenuElement_HoverElement_Type_TextTitle(CFG.getPrecision2(Game.getCiv(Game.player.iCivID).getCorruption() * 100.0F, 100) + "%", CFG.FONT_BOLD, (Game.getCiv(Game.player.iCivID).getCorruption() > 0.005F) ? Colors.COLOR_TEXT_MODIFIER_NEGATIVE : Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 2301 */     nData.add(new MenuElement_HoverElement_Type_ImageTitle(Images.corruption, CFG.PADDING, 0));
/* 2302 */     nElements.add(new MenuElement_HoverElement(nData));
/* 2303 */     nData.clear();
/*      */     
/* 2305 */     nData.add(new MenuElement_HoverElement_Type_Line());
/* 2306 */     nElements.add(new MenuElement_HoverElement(nData));
/* 2307 */     nData.clear();
/*      */     
/* 2309 */     nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("ProvinceIncome") + ": ", CFG.FONT_REGULAR));
/* 2310 */     nData.add(new MenuElement_HoverElement_Type_TextTitle("-" + CFG.getPrecision2(Game.getCiv(Game.player.iCivID).getCorruption() * 100.0F, 100) + "%", CFG.FONT_BOLD, (Game.getCiv(Game.player.iCivID).getCorruption() > 0.005F) ? Colors.COLOR_TEXT_MODIFIER_NEGATIVE : Colors.COLOR_TEXT_MODIFIER_NEUTRAL));
/* 2311 */     nData.add(new MenuElement_HoverElement_Type_ImageTitle(Images.gold, CFG.PADDING, 0));
/* 2312 */     nElements.add(new MenuElement_HoverElement(nData));
/* 2313 */     nData.clear();
/*      */     
/* 2315 */     if (Game.getCiv(Game.player.iCivID).getSupremeCourtLevel() >= Game.getSupremeCourt_MaxLvl(Game.player.iCivID)) {
/* 2316 */       nData.add(new MenuElement_HoverElement_Type_Line());
/* 2317 */       nElements.add(new MenuElement_HoverElement(nData));
/* 2318 */       nData.clear();
/*      */       
/* 2320 */       nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SupremeCourt"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 2321 */       nData.add(new MenuElement_HoverElement_Type_ImageTitle(Images.stability, CFG.PADDING, 0));
/* 2322 */       nElements.add(new MenuElement_HoverElement(nData));
/* 2323 */       nData.clear();
/*      */     } else {
/*      */       
/* 2326 */       nData.add(new MenuElement_HoverElement_Type_Empty());
/* 2327 */       nElements.add(new MenuElement_HoverElement(nData));
/* 2328 */       nData.clear();
/*      */       
/* 2330 */       nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("UpgradeTheSupremeCourtLevelToReduceCorruption"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 2331 */       nElements.add(new MenuElement_HoverElement(nData));
/* 2332 */       nData.clear();
/*      */     } 
/*      */     
/* 2335 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Level") + ": ", CFG.FONT_REGULAR_SMALL));
/* 2336 */     nData.add(new MenuElement_HoverElement_Type_Text("" + Game.getCiv(Game.player.iCivID).getSupremeCourtLevel() + " / " + Game.getSupremeCourt_MaxLvl(Game.player.iCivID), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 2337 */     nData.add(new MenuElement_HoverElement_Type_Image(Images.stability, CFG.PADDING, 0));
/* 2338 */     nElements.add(new MenuElement_HoverElement(nData));
/* 2339 */     nData.clear();
/*      */     
/* 2341 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("CorruptionPerLevel") + ": ", CFG.FONT_REGULAR_SMALL));
/* 2342 */     nData.add(new MenuElement_HoverElement_Type_Text(CFG.getPrecision2(GameValues.supremeCourt.SUPREME_COURT_CORRUPTION_REDUCTION_PER_LVL * 100.0F, 100) + "%", CFG.FONT_BOLD_SMALL, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 2343 */     nData.add(new MenuElement_HoverElement_Type_Image(Images.corruption, CFG.PADDING, 0));
/* 2344 */     nElements.add(new MenuElement_HoverElement(nData));
/* 2345 */     nData.clear();
/*      */     
/* 2347 */     nData.add(new MenuElement_HoverElement_Type_Line());
/* 2348 */     nElements.add(new MenuElement_HoverElement(nData));
/* 2349 */     nData.clear();
/*      */     
/* 2351 */     nData.add(new MenuElement_HoverElement_Type_Text_Desc(Game.lang.get("Corruption0"), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT2));
/* 2352 */     nElements.add(new MenuElement_HoverElement(nData));
/* 2353 */     nData.clear();
/*      */     
/* 2355 */     nData.add(new MenuElement_HoverElement_Type_Text_Desc(Game.lang.get("Corruption1"), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT2));
/* 2356 */     nElements.add(new MenuElement_HoverElement(nData));
/* 2357 */     nData.clear();
/*      */     
/* 2359 */     return new MenuElement_Hover(nElements);
/*      */   }
/*      */   
/*      */   public static MenuElement_Hover getHoverInflation(int iActiveCivID) {
/* 2363 */     List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 2364 */     List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */     
/* 2366 */     float fInflation = Game.getCiv(iActiveCivID).getInflation() * 100.0F;
/*      */     
/* 2368 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Inflation") + ": ", CFG.getPrecision2(fInflation, 100) + "%", Images.inflation, CFG.FONT_BOLD, CFG.FONT_BOLD, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 2369 */     nElements.add(new MenuElement_HoverElement(nData));
/* 2370 */     nData.clear();
/*      */     
/* 2372 */     nData.add(new MenuElement_HoverElement_Type_Line());
/* 2373 */     nElements.add(new MenuElement_HoverElement(nData));
/* 2374 */     nData.clear();
/*      */     
/* 2376 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("ConstructionCost") + ": ", CFG.FONT_REGULAR_SMALL));
/* 2377 */     nData.add(new MenuElement_HoverElement_Type_Text("+" + CFG.getPrecision2(fInflation, 100) + "%", CFG.FONT_BOLD_SMALL, (fInflation > 0.0F) ? Colors.COLOR_TEXT_MODIFIER_NEGATIVE : Colors.COLOR_TEXT_MODIFIER_NEUTRAL));
/* 2378 */     nData.add(new MenuElement_HoverElement_Type_Image(Images.construction, CFG.PADDING, 0));
/* 2379 */     nElements.add(new MenuElement_HoverElement(nData));
/* 2380 */     nData.clear();
/*      */     
/* 2382 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("InvestInEconomyCost") + ": ", CFG.FONT_REGULAR_SMALL));
/* 2383 */     nData.add(new MenuElement_HoverElement_Type_Text("+" + CFG.getPrecision2(fInflation, 100) + "%", CFG.FONT_BOLD_SMALL, (fInflation > 0.0F) ? Colors.COLOR_TEXT_MODIFIER_NEGATIVE : Colors.COLOR_TEXT_MODIFIER_NEUTRAL));
/* 2384 */     nData.add(new MenuElement_HoverElement_Type_Image(Game_Calendar.IMG_ECONOMY_UP, CFG.PADDING, 0));
/* 2385 */     nElements.add(new MenuElement_HoverElement(nData));
/* 2386 */     nData.clear();
/*      */     
/* 2388 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("IncreaseTaxEfficiencyCost") + ": ", CFG.FONT_REGULAR_SMALL));
/* 2389 */     nData.add(new MenuElement_HoverElement_Type_Text("+" + CFG.getPrecision2(fInflation, 100) + "%", CFG.FONT_BOLD_SMALL, (fInflation > 0.0F) ? Colors.COLOR_TEXT_MODIFIER_NEGATIVE : Colors.COLOR_TEXT_MODIFIER_NEUTRAL));
/* 2390 */     nData.add(new MenuElement_HoverElement_Type_Image(Images.taxUp, CFG.PADDING, 0));
/* 2391 */     nElements.add(new MenuElement_HoverElement(nData));
/* 2392 */     nData.clear();
/*      */     
/* 2394 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("CoreConstruction") + ": ", CFG.FONT_REGULAR_SMALL));
/* 2395 */     nData.add(new MenuElement_HoverElement_Type_Text("+" + CFG.getPrecision2(fInflation, 100) + "%", CFG.FONT_BOLD_SMALL, (fInflation > 0.0F) ? Colors.COLOR_TEXT_MODIFIER_NEGATIVE : Colors.COLOR_TEXT_MODIFIER_NEUTRAL));
/* 2396 */     nData.add(new MenuElement_HoverElement_Type_Image(Images.core, CFG.PADDING, 0));
/* 2397 */     nElements.add(new MenuElement_HoverElement(nData));
/* 2398 */     nData.clear();
/*      */     
/* 2400 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("ReligionConversionCost") + ": ", CFG.FONT_REGULAR_SMALL));
/* 2401 */     nData.add(new MenuElement_HoverElement_Type_Text("+" + CFG.getPrecision2(fInflation, 100) + "%", CFG.FONT_BOLD_SMALL, (fInflation > 0.0F) ? Colors.COLOR_TEXT_MODIFIER_NEGATIVE : Colors.COLOR_TEXT_MODIFIER_NEUTRAL));
/* 2402 */     nData.add(new MenuElement_HoverElement_Type_Image(Images.religion, CFG.PADDING, 0));
/* 2403 */     nElements.add(new MenuElement_HoverElement(nData));
/* 2404 */     nData.clear();
/*      */     
/* 2406 */     nData.add(new MenuElement_HoverElement_Type_Empty());
/* 2407 */     nElements.add(new MenuElement_HoverElement(nData));
/* 2408 */     nData.clear();
/*      */     
/* 2410 */     nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("ReduceInflation"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 2411 */     nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.inflation, CFG.PADDING, 0));
/* 2412 */     nElements.add(new MenuElement_HoverElement(nData));
/* 2413 */     nData.clear();
/*      */     
/* 2415 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("LegacyPoints") + ": ", CFG.FONT_REGULAR_SMALL));
/* 2416 */     nData.add(new MenuElement_HoverElement_Type_Text(CFG.getPrecision2(Game.getInflationReduceCost_Legacy(Game.player.iCivID), 100), CFG.FONT_BOLD_SMALL, Colors.HOVER_RIGHT));
/* 2417 */     nData.add(new MenuElement_HoverElement_Type_Image(Images.legacy, CFG.PADDING, 0));
/* 2418 */     nElements.add(new MenuElement_HoverElement(nData));
/* 2419 */     nData.clear();
/*      */     
/* 2421 */     return new MenuElement_Hover(nElements);
/*      */   }
/*      */   
/*      */   public MenuElement_Hover getHoverProsperity(int iCivID) {
/* 2425 */     List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 2426 */     List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */     
/* 2428 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("ProsperityTier") + ": ", Game.getProsperityLevel(iCivID), Images.goldPositive, CFG.FONT_BOLD, CFG.FONT_BOLD, Colors.HOVER_LEFT, Colors.getEconomyColor((int)((Game.getCiv(iCivID)).fProsperity_AverageEconomy / GameValues.prosperity.PROSPERITY_INCOME), 1.0F)));
/* 2429 */     nElements.add(new MenuElement_HoverElement(nData));
/* 2430 */     nData.clear();
/*      */     
/* 2432 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("MonthlyIncomeEconomy") + ": ", "+" + CFG.getPrecision2((Game.getCiv(iCivID)).fProsperity_AverageEconomy * GameValues.prosperity.PROSPERITY_INCOME, 100) + "%", Images.goldPositive, CFG.FONT_BOLD, CFG.FONT_BOLD, Colors.HOVER_RIGHT, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 2433 */     nElements.add(new MenuElement_HoverElement(nData));
/* 2434 */     nData.clear();
/*      */     
/* 2436 */     nData.add(new MenuElement_HoverElement_Type_Line());
/* 2437 */     nElements.add(new MenuElement_HoverElement(nData));
/* 2438 */     nData.clear();
/*      */     
/* 2440 */     nData.add(new MenuElement_HoverElement_Type_Text_Desc(Game.lang.get("ProsperityTierReflectsTheAverageEconomyOfYourProvincesImpactingIncomeFromEconomy"), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 2441 */     nElements.add(new MenuElement_HoverElement(nData));
/* 2442 */     nData.clear();
/*      */     
/* 2444 */     nData.add(new MenuElement_HoverElement_Type_Line());
/* 2445 */     nElements.add(new MenuElement_HoverElement(nData, false));
/* 2446 */     nData.clear();
/*      */     
/* 2448 */     nData.add(new MenuElement_HoverElement_Type_Text_Desc(Game.lang.get("ProsperityTier") + " = " + Game.lang.get("AverageEconomybasedOnPopulationOfAllProvinces"), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT2));
/* 2449 */     nElements.add(new MenuElement_HoverElement(nData, false));
/* 2450 */     nData.clear();
/*      */     
/* 2452 */     nData.add(new MenuElement_HoverElement_Type_Empty());
/* 2453 */     nElements.add(new MenuElement_HoverElement(nData));
/* 2454 */     nData.clear();
/*      */     
/* 2456 */     return new MenuElement_Hover(nElements);
/*      */   }
/*      */   
/*      */   public static void actionTakeLoan() {
/* 2460 */     if (Game.menuManager.getVisibleInGame_TakeLoan()) {
/* 2461 */       Game.menuManager.setVisibleInGame_TakeLoan(false);
/*      */     } else {
/*      */       
/* 2464 */       Game.menuManager.rebuildInGame_TakeLoan();
/* 2465 */       Game.menuManager.setVisibleInGame_TakeLoanRepay(false);
/*      */     } 
/*      */   }
/*      */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusInGame\Budget\InGame_Budget.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */