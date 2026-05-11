/*      */ package aoc.kingdoms.lukasz.menusInGame.Court;
/*      */ 
/*      */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*      */ import aoc.kingdoms.lukasz.jakowski.Game;
/*      */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*      */ import aoc.kingdoms.lukasz.jakowski.Game_Ages;
/*      */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*      */ import aoc.kingdoms.lukasz.jakowski.Keyboard;
/*      */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*      */ import aoc.kingdoms.lukasz.jakowski.SoundsManager;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.SteamAchievementsManager;
/*      */ import aoc.kingdoms.lukasz.map.LeaderPortraitSafe;
/*      */ import aoc.kingdoms.lukasz.map.RulersManager;
/*      */ import aoc.kingdoms.lukasz.map.advisors.AdvisorManager;
/*      */ import aoc.kingdoms.lukasz.map.civilization.CivilizationRanking;
/*      */ import aoc.kingdoms.lukasz.map.diplomacy.DiplomacyEspionageMission;
/*      */ import aoc.kingdoms.lukasz.map.diplomacy.DiplomacyManager;
/*      */ import aoc.kingdoms.lukasz.map.diplomacy.Vassal;
/*      */ import aoc.kingdoms.lukasz.map.map.Map_Data;
/*      */ import aoc.kingdoms.lukasz.map.province.ProvinceBorderManager;
/*      */ import aoc.kingdoms.lukasz.menu.ClickAnimation;
/*      */ import aoc.kingdoms.lukasz.menu.Colors;
/*      */ import aoc.kingdoms.lukasz.menu.Menu;
/*      */ import aoc.kingdoms.lukasz.menu.MenuManager;
/*      */ import aoc.kingdoms.lukasz.menu.View;
/*      */ import aoc.kingdoms.lukasz.menu_element.Empty;
/*      */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*      */ import aoc.kingdoms.lukasz.menu_element.Status;
/*      */ import aoc.kingdoms.lukasz.menu_element.button.ButtonAdvisor;
/*      */ import aoc.kingdoms.lukasz.menu_element.button.ButtonAdvisorGeneral;
/*      */ import aoc.kingdoms.lukasz.menu_element.button.ButtonAdvisor_No;
/*      */ import aoc.kingdoms.lukasz.menu_element.button.ButtonCurrentSituation;
/*      */ import aoc.kingdoms.lukasz.menu_element.button.ButtonIcon;
/*      */ import aoc.kingdoms.lukasz.menu_element.button.ButtonReligion2;
/*      */ import aoc.kingdoms.lukasz.menu_element.button.ButtonRuler2;
/*      */ import aoc.kingdoms.lukasz.menu_element.button.ButtonStatsRectIMG_Bonuses;
/*      */ import aoc.kingdoms.lukasz.menu_element.button.ButtonStatsRectIMG_Bonuses_Right;
/*      */ import aoc.kingdoms.lukasz.menu_element.button.Button_OutlinerEspionageMission;
/*      */ import aoc.kingdoms.lukasz.menu_element.button.Button_OutlinerEspionageMissionReport;
/*      */ import aoc.kingdoms.lukasz.menu_element.graph.Graph_Vertical;
/*      */ import aoc.kingdoms.lukasz.menu_element.graph.Graph_Vertical_Data_Type;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Button_TextBonus;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Empty;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Flag;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_FlagCiv_Title;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_FlagTitle;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Image;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle_BG;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Line;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG_Center;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG_Clear;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text_Desc;
/*      */ import aoc.kingdoms.lukasz.menu_element.textStatic.TextIcon2;
/*      */ import aoc.kingdoms.lukasz.menu_element.textStatic.TextIcon2_Value;
/*      */ import aoc.kingdoms.lukasz.menu_element.textStatic.TextIcon2_Value_Levels;
/*      */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG;
/*      */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG_Advisor;
/*      */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG_Advisor_Skill;
/*      */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG_ID_FlagCiv;
/*      */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG_ID_FlagCiv_SpecialCiv;
/*      */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG_ID_FlagCiv_SpecialEmpty;
/*      */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG_ID_Special;
/*      */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG_Ruler;
/*      */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG_RulerTitle;
/*      */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_Title_Diplomacy;
/*      */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_Title_v2Center;
/*      */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_Title_v2_TextLR;
/*      */ import aoc.kingdoms.lukasz.menus.Dialog;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Civ.InGame_Civ;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Court.World.InGame_Court_WorldCivs;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Court.World.InGame_Court_WorldSearch;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Goods.InGame_Goods;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Graph.InGame_GraphPopulation;
/*      */ import aoc.kingdoms.lukasz.menusInGame.InGame_AdvisorRecruit;
/*      */ import aoc.kingdoms.lukasz.menusInGame.InGame_CivBonuses;
/*      */ import aoc.kingdoms.lukasz.menusInGame.InGame_Encyclopedia;
/*      */ import aoc.kingdoms.lukasz.menusInGame.InGame_HideUI;
/*      */ import aoc.kingdoms.lukasz.menusInGame.InGame_ReleaseAVassal;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Info.InGame_Info;
/*      */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*      */ import aoc.kingdoms.lukasz.textures.Images;
/*      */ import com.badlogic.gdx.graphics.Color;
/*      */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*      */ import java.util.ArrayList;
/*      */ import java.util.List;
/*      */ 
/*      */ public class InGame_Court extends Menu {
/*      */   public static final int ANIMATION_TIME = 60;
/*   95 */   public static long lTime = 0L;
/*   96 */   public static long lTime2 = 0L;
/*      */   
/*   98 */   public static int iActiveCivID = 0;
/*      */   
/*  100 */   public static int FIRE_ID = 0;
/*      */   
/*      */   public static boolean inCourt = true;
/*      */   
/*      */   public static boolean inSearchProvinces = false;
/*  105 */   public static int modeID = 0;
/*      */   
/*      */   public static boolean UPDATE_INCOME_MANPOWER_FROM_VASSAL = false;
/*      */   
/*      */   public InGame_Court() {
/*  110 */     List<MenuElement> menuElements = new ArrayList<>();
/*      */     
/*  112 */     int paddingLeft = Images.boxTitleBORDERWIDTH + CFG.PADDING * 2;
/*  113 */     int paddingLeft2 = Images.boxTitleBORDERWIDTH + CFG.PADDING;
/*      */     
/*  115 */     int menuWidth = ImageManager.getImage(Images.insideTop500).getWidth();
/*      */     
/*  117 */     int menuX = InGame_CourtOptions2.getOtherMenuPosX();
/*  118 */     int menuY = ImageManager.getImage(Images.flagBG).getHeight() + Renderer.boxBGExtraY + CFG.PADDING;
/*      */     
/*  120 */     int buttonYPadding = CFG.PADDING * 2;
/*  121 */     int buttonX = paddingLeft;
/*  122 */     int buttonY = 0;
/*      */     
/*  124 */     inCourt = true;
/*  125 */     inSearchProvinces = false;
/*      */     
/*  127 */     if (iActiveCivID != Game.player.iCivID) {
/*  128 */       modeID = 0;
/*      */     }
/*      */     
/*  131 */     LeaderPortraitSafe.ensureRuler(iActiveCivID);
/*  132 */     RulersManager.loadRulerIMG(iActiveCivID);
/*      */     
/*  133 */     buttonX = paddingLeft;
/*      */     
/*  135 */     menuElements.add(new Text_Title_v2Center((Game.ideologiesManager.getIdeology(Game.getCiv(iActiveCivID).getIdeologyID())).RulerTitle, -1, Images.boxTitleBORDERWIDTH, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 6));
/*  136 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING * 2;
/*      */     
/*  138 */     int rulerBGY = buttonY - CFG.PADDING;
/*      */     
/*  140 */     menuElements.add(new ButtonRuler2(iActiveCivID, buttonX, buttonY)
/*      */         {
/*      */           public void actionElement() {
/*  143 */             if (Game.getCiv(InGame_Court.iActiveCivID).getCapitalProvinceID() >= 0) {
/*  144 */               Game.setActiveProvinceID(Game.getCiv(InGame_Court.iActiveCivID).getCapitalProvinceID());
/*  145 */               ProvinceBorderManager.action.setProvinceID(Game.iActiveProvince);
/*      */               
/*  147 */               Game.menuManager.rebuildInGame_Civ();
/*      */             } 
/*      */           }
/*      */         });
/*  151 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*      */     
/*  153 */     int statsH = 0;
/*      */     
/*  155 */     menuElements.add(new Text_StaticBG_RulerTitle((Game.getCiv(iActiveCivID)).ruler.Name, buttonX, buttonY, menuWidth - buttonX - paddingLeft, CFG.TEXT_HEIGHT + CFG.PADDING * 6)
/*      */         {
/*      */           public void buildElementHover() {
/*  158 */             this.menuElementHover = ButtonRuler2.getHoverRuler(InGame_Court.iActiveCivID, false);
/*      */           }
/*      */ 
/*      */           
/*      */           public String getTextToDraw() {
/*      */             try {
/*  164 */               if (Keyboard.keyboardActionType == Keyboard.KeyboardActionType.INGAME_RULER_NAME) {
/*  165 */                 if (!getText().equals((Game.getCiv(InGame_Court.iActiveCivID)).ruler.Name)) {
/*  166 */                   setText((Game.getCiv(InGame_Court.iActiveCivID)).ruler.Name);
/*      */                 }
/*      */                 
/*  169 */                 return (Game.getCiv(InGame_Court.iActiveCivID)).ruler.Name + ((Keyboard.keyboardActionType == Keyboard.KeyboardActionType.INGAME_RULER_NAME) ? Keyboard.getKeyboardVerticalLine() : "");
/*      */               } 
/*  171 */             } catch (Exception exception) {}
/*      */ 
/*      */ 
/*      */             
/*  175 */             return super.getTextToDraw();
/*      */           }
/*      */ 
/*      */           
/*      */           public void actionElement() {
/*  180 */             if (Keyboard.keyboardMode && Keyboard.keyboardActionType == Keyboard.KeyboardActionType.INGAME_RULER_NAME) {
/*  181 */               Game.keyboard.hideKeyboard();
/*      */             } else {
/*  183 */               Game.keyboard.showKeyboard(Keyboard.KeyboardActionType.INGAME_RULER_NAME, (Game.getCiv(InGame_Court.iActiveCivID)).ruler.Name);
/*      */             } 
/*      */           }
/*      */         });
/*      */ 
/*      */     
/*  189 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*  190 */     statsH += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */     
/*  192 */     menuElements.add(new Text_StaticBG_Ruler("" + (Game.getCiv(iActiveCivID)).ruler.BornDay + " " + Game_Calendar.getMonthName((Game.getCiv(iActiveCivID)).ruler.BornMonth) + " " + (Game.getCiv(iActiveCivID)).ruler.BornYear, Game.lang.get("XYearsOld", Math.min(99, Game_Calendar.currentYear - (Game.getCiv(iActiveCivID)).ruler.BornYear)), buttonX, buttonY, menuWidth - buttonX - paddingLeft, CFG.TEXT_HEIGHT + CFG.PADDING * 3)
/*      */         {
/*      */           public void buildElementHover()
/*      */           {
/*  196 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  197 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */             
/*  199 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG_Center((Game.getCiv(InGame_Court.iActiveCivID)).ruler.Name, CFG.FONT_BOLD, Colors.HOVER_GOLD));
/*  200 */             nElements.add(new MenuElement_HoverElement(nData));
/*  201 */             nData.clear();
/*      */             
/*  203 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Born") + ": ", "" + (Game.getCiv(InGame_Court.iActiveCivID)).ruler.BornDay + " " + Game_Calendar.getMonthName((Game.getCiv(InGame_Court.iActiveCivID)).ruler.BornMonth) + " " + (Game.getCiv(InGame_Court.iActiveCivID)).ruler.BornYear, Images.time, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/*  204 */             nElements.add(new MenuElement_HoverElement(nData));
/*  205 */             nData.clear();
/*      */             
/*  207 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("XYearsOld", Math.min(99, Game_Calendar.currentYear - (Game.getCiv(InGame_Court.iActiveCivID)).ruler.BornYear)), "", Images.time, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_RIGHT));
/*  208 */             nElements.add(new MenuElement_HoverElement(nData));
/*  209 */             nData.clear();
/*      */             
/*  211 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*      */           }
/*      */         });
/*      */     
/*  215 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*  216 */     statsH += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */     
/*  218 */     int tWidth = (menuWidth - buttonX - paddingLeft - CFG.PADDING * 2) / 3;
/*  219 */     statsH = ButtonRuler2.getButtonHeight() - statsH;
/*      */     
/*  221 */     if ((Game.getCiv(iActiveCivID)).ruler.rulerBonuses.UnitsAttack != 0 || (Game.getCiv(iActiveCivID)).ruler.rulerBonuses.UnitsDefense != 0 || (Game.getCiv(iActiveCivID)).ruler.rulerBonuses.GeneralAttack != 0 || (Game.getCiv(iActiveCivID)).ruler.rulerBonuses.GeneralDefense != 0) {
/*  222 */       tWidth = (menuWidth - buttonX - paddingLeft - CFG.PADDING * 3) / 4;
/*      */     }
/*      */ 
/*      */ 
/*      */     
/*  227 */     menuElements.add(new ButtonReligion2(Game.getCiv(iActiveCivID).getReligionID(), buttonX, buttonY, tWidth, statsH)
/*      */         {
/*      */           
/*      */           public void buildElementHover()
/*      */           {
/*  232 */             this.menuElementHover = Game.religionManager.getHoverReligion(this.religionID, InGame_Court.iActiveCivID);
/*      */           }
/*      */ 
/*      */           
/*      */           public void actionElement() {
/*  237 */             InGame_Court_Government.modeID = 0;
/*  238 */             InGame_Court.iActiveCivID = Game.player.iCivID;
/*  239 */             InGame_CourtOptions.iActiveID = InGame_CourtOptions.iGovernmentID;
/*  240 */             InGame_CourtOptions2.disableAllViews();
/*      */             
/*  242 */             Game.menuManager.rebuildInGame_Government();
/*  243 */             Game.menuManager.setVisibleInGame_Court(true);
/*      */             
/*  245 */             InGame_Court.lTime = 0L;
/*      */           }
/*      */         });
/*  248 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*      */     
/*      */     menuElements.add(new TextIcon2("Mutluluk", Images.heart, buttonX, buttonY, tWidth, statsH)
/*      */         {
/*      */           public void actionElement() {
/*      */             Game.menuManager.rebuildInGame_Revolutions();
/*      */           }
/*      */ 
/*      */           
/*      */           public void buildElementHover() {
/*      */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*      */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */             
/*      */             nData.add(new MenuElement_HoverElement_Type_TextTitle("Mutluluk", CFG.FONT_BOLD, Colors.HOVER_GOLD));
/*      */             nData.add(new MenuElement_HoverElement_Type_ImageTitle(Images.heart, CFG.PADDING, 0));
/*      */             nElements.add(new MenuElement_HoverElement(nData));
/*      */             
/*      */             this.menuElementHover = new MenuElement_Hover(nElements);
/*      */           }
/*      */ 
/*      */           
/*      */           public int getSFX() {
/*      */             return SoundsManager.getClickSound_CivOptions();
/*      */           }
/*      */         });
/*      */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*      */     
/*  250 */     if ((Game.getCiv(iActiveCivID)).ruler.rulerBonuses.MonthlyIncome != 0.0F) {
/*  251 */       menuElements.add(new TextIcon2(CFG.getPrecision2((Game.getCiv(iActiveCivID)).ruler.rulerBonuses.MonthlyIncome, 100), Images.gold, buttonX, buttonY, tWidth, statsH)
/*      */           {
/*      */             public void buildElementHover() {
/*  254 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  255 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */               
/*  257 */               nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("MonthlyIncome") + ": ", CFG.FONT_BOLD));
/*  258 */               nData.add(new MenuElement_HoverElement_Type_TextTitle(getText(), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/*  259 */               nData.add(new MenuElement_HoverElement_Type_ImageTitle(Images.gold, CFG.PADDING, 0));
/*  260 */               nElements.add(new MenuElement_HoverElement(nData));
/*  261 */               nData.clear();
/*      */               
/*  263 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*      */             }
/*      */           });
/*  266 */       buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*      */     } 
/*  268 */     if ((Game.getCiv(iActiveCivID)).ruler.rulerBonuses.TaxEfficiency != 0.0F) {
/*  269 */       menuElements.add(new TextIcon2(CFG.getPrecision2((Game.getCiv(iActiveCivID)).ruler.rulerBonuses.TaxEfficiency, 100) + "%", Images.tax, buttonX, buttonY, tWidth, statsH)
/*      */           {
/*      */             public void buildElementHover() {
/*  272 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  273 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */               
/*  275 */               nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("TaxEfficiency") + ": ", CFG.FONT_BOLD));
/*  276 */               nData.add(new MenuElement_HoverElement_Type_TextTitle(getText(), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/*  277 */               nData.add(new MenuElement_HoverElement_Type_ImageTitle(Images.tax, CFG.PADDING, 0));
/*  278 */               nElements.add(new MenuElement_HoverElement(nData));
/*  279 */               nData.clear();
/*      */               
/*  281 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*      */             }
/*      */           });
/*  284 */       buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*      */     } 
/*  286 */     if ((Game.getCiv(iActiveCivID)).ruler.rulerBonuses.ProductionEfficiency != 0.0F) {
/*  287 */       menuElements.add(new TextIcon2(CFG.getPrecision2((Game.getCiv(iActiveCivID)).ruler.rulerBonuses.ProductionEfficiency, 100) + "%", Images.goods, buttonX, buttonY, tWidth, statsH)
/*      */           {
/*      */             public void buildElementHover() {
/*  290 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  291 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */               
/*  293 */               nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("ProductionEfficiency") + ": ", CFG.FONT_BOLD));
/*  294 */               nData.add(new MenuElement_HoverElement_Type_TextTitle(getText(), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/*  295 */               nData.add(new MenuElement_HoverElement_Type_ImageTitle(Images.goods, CFG.PADDING, 0));
/*  296 */               nElements.add(new MenuElement_HoverElement(nData));
/*  297 */               nData.clear();
/*      */               
/*  299 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*      */             }
/*      */           });
/*  302 */       buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*      */     } 
/*  304 */     if ((Game.getCiv(iActiveCivID)).ruler.rulerBonuses.ProvinceMaintenance != 0.0F) {
/*  305 */       menuElements.add(new TextIcon2(CFG.getPrecision2((Game.getCiv(iActiveCivID)).ruler.rulerBonuses.ProvinceMaintenance, 100) + "%", Images.provinces, buttonX, buttonY, tWidth, statsH)
/*      */           {
/*      */             public void buildElementHover() {
/*  308 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  309 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */               
/*  311 */               nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("ProvinceMaintenance") + ": ", CFG.FONT_BOLD));
/*  312 */               nData.add(new MenuElement_HoverElement_Type_TextTitle(getText(), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/*  313 */               nData.add(new MenuElement_HoverElement_Type_ImageTitle(Images.provinces, CFG.PADDING, 0));
/*  314 */               nElements.add(new MenuElement_HoverElement(nData));
/*  315 */               nData.clear();
/*      */               
/*  317 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*      */             }
/*      */           });
/*  320 */       buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*      */     } 
/*  322 */     if ((Game.getCiv(iActiveCivID)).ruler.rulerBonuses.BuildingsMaintenanceCost != 0.0F) {
/*  323 */       menuElements.add(new TextIcon2(CFG.getPrecision2((Game.getCiv(iActiveCivID)).ruler.rulerBonuses.BuildingsMaintenanceCost * 100.0F, 100) + "%", Images.buildings, buttonX, buttonY, tWidth, statsH)
/*      */           {
/*      */             public void buildElementHover() {
/*  326 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  327 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */               
/*  329 */               nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("BuildingsMaintenanceCost") + ": ", CFG.FONT_BOLD));
/*  330 */               nData.add(new MenuElement_HoverElement_Type_TextTitle(getText(), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/*  331 */               nData.add(new MenuElement_HoverElement_Type_ImageTitle(Images.buildings, CFG.PADDING, 0));
/*  332 */               nElements.add(new MenuElement_HoverElement(nData));
/*  333 */               nData.clear();
/*      */               
/*  335 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*      */             }
/*      */           });
/*  338 */       buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*      */     } 
/*  340 */     if ((Game.getCiv(iActiveCivID)).ruler.rulerBonuses.MaxManpower != 0.0F) {
/*  341 */       menuElements.add(new TextIcon2(CFG.getPrecision2((Game.getCiv(iActiveCivID)).ruler.rulerBonuses.MaxManpower, 1), Game_Calendar.IMG_MANPOWER_UP, buttonX, buttonY, tWidth, statsH)
/*      */           {
/*      */             public void buildElementHover() {
/*  344 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  345 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */               
/*  347 */               nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("MaximumManpower") + ": ", CFG.FONT_BOLD));
/*  348 */               nData.add(new MenuElement_HoverElement_Type_TextTitle(getText(), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/*  349 */               nData.add(new MenuElement_HoverElement_Type_ImageTitle(Game_Calendar.IMG_MANPOWER_UP, CFG.PADDING, 0));
/*  350 */               nElements.add(new MenuElement_HoverElement(nData));
/*  351 */               nData.clear();
/*      */               
/*  353 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*      */             }
/*      */           });
/*  356 */       buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*      */     } 
/*  358 */     if ((Game.getCiv(iActiveCivID)).ruler.rulerBonuses.RecruitmentTime != 0.0F) {
/*  359 */       menuElements.add(new TextIcon2(CFG.getPrecision2((Game.getCiv(iActiveCivID)).ruler.rulerBonuses.RecruitmentTime, 100) + "%", Game_Calendar.IMG_MANPOWER_TIME, buttonX, buttonY, tWidth, statsH)
/*      */           {
/*      */             public void buildElementHover() {
/*  362 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  363 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */               
/*  365 */               nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("RecruitmentTime") + ": ", CFG.FONT_BOLD));
/*  366 */               nData.add(new MenuElement_HoverElement_Type_TextTitle(getText(), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/*  367 */               nData.add(new MenuElement_HoverElement_Type_ImageTitle(Game_Calendar.IMG_MANPOWER_TIME, CFG.PADDING, 0));
/*  368 */               nElements.add(new MenuElement_HoverElement(nData));
/*  369 */               nData.clear();
/*      */               
/*  371 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*      */             }
/*      */           });
/*  374 */       buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*      */     } 
/*  376 */     if ((Game.getCiv(iActiveCivID)).ruler.rulerBonuses.ResearchPoints != 0.0F) {
/*  377 */       menuElements.add(new TextIcon2(CFG.getPrecision2((Game.getCiv(iActiveCivID)).ruler.rulerBonuses.ResearchPoints, 100), Game_Calendar.IMG_TECHNOLOGY, buttonX, buttonY, tWidth, statsH)
/*      */           {
/*      */             public void buildElementHover() {
/*  380 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  381 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */               
/*  383 */               nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("ResearchPerMonth") + ": ", CFG.FONT_BOLD));
/*  384 */               nData.add(new MenuElement_HoverElement_Type_TextTitle(getText(), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/*  385 */               nData.add(new MenuElement_HoverElement_Type_ImageTitle(Game_Calendar.IMG_TECHNOLOGY, CFG.PADDING, 0));
/*  386 */               nElements.add(new MenuElement_HoverElement(nData));
/*  387 */               nData.clear();
/*      */               
/*  389 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*      */             }
/*      */           });
/*  392 */       buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*      */     } 
/*  394 */     if ((Game.getCiv(iActiveCivID)).ruler.rulerBonuses.Devastation != 0.0F) {
/*  395 */       menuElements.add(new TextIcon2("+" + CFG.getPrecision2((Game.getCiv(iActiveCivID)).ruler.rulerBonuses.Devastation * 100.0F, 100) + "%", Images.devastation, buttonX, buttonY, tWidth, statsH)
/*      */           {
/*      */             public void buildElementHover() {
/*  398 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  399 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */               
/*  401 */               nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Devastation") + ": ", CFG.FONT_BOLD));
/*  402 */               nData.add(new MenuElement_HoverElement_Type_TextTitle(getText(), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/*  403 */               nData.add(new MenuElement_HoverElement_Type_ImageTitle(Images.devastation, CFG.PADDING, 0));
/*  404 */               nElements.add(new MenuElement_HoverElement(nData));
/*  405 */               nData.clear();
/*      */               
/*  407 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*      */             }
/*      */           });
/*  410 */       buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*      */     } 
/*  412 */     if ((Game.getCiv(iActiveCivID)).ruler.rulerBonuses.Research != 0.0F) {
/*  413 */       menuElements.add(new TextIcon2(CFG.getPrecision2((Game.getCiv(iActiveCivID)).ruler.rulerBonuses.Research, 100) + "%", Game_Calendar.IMG_TECHNOLOGY, buttonX, buttonY, tWidth, statsH)
/*      */           {
/*      */             public void buildElementHover() {
/*  416 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  417 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */               
/*  419 */               nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Research") + ": ", CFG.FONT_BOLD));
/*  420 */               nData.add(new MenuElement_HoverElement_Type_TextTitle(getText(), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/*  421 */               nData.add(new MenuElement_HoverElement_Type_ImageTitle(Game_Calendar.IMG_TECHNOLOGY, CFG.PADDING, 0));
/*  422 */               nElements.add(new MenuElement_HoverElement(nData));
/*  423 */               nData.clear();
/*      */               
/*  425 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*      */             }
/*      */           });
/*  428 */       buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*      */     } 
/*  430 */     if ((Game.getCiv(iActiveCivID)).ruler.rulerBonuses.GeneralCost != 0.0F) {
/*  431 */       menuElements.add(new TextIcon2(CFG.getPrecision2((Game.getCiv(iActiveCivID)).ruler.rulerBonuses.GeneralCost * 100.0F, 100) + "%", Game_Calendar.IMG_MANPOWER, buttonX, buttonY, tWidth, statsH)
/*      */           {
/*      */             public void buildElementHover() {
/*  434 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  435 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */               
/*  437 */               nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("GeneralCost") + ": ", CFG.FONT_BOLD));
/*  438 */               nData.add(new MenuElement_HoverElement_Type_TextTitle(getText(), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/*  439 */               nData.add(new MenuElement_HoverElement_Type_ImageTitle(Game_Calendar.IMG_MANPOWER, CFG.PADDING, 0));
/*  440 */               nElements.add(new MenuElement_HoverElement(nData));
/*  441 */               nData.clear();
/*      */               
/*  443 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*      */             }
/*      */           });
/*  446 */       buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*      */     } 
/*  448 */     if ((Game.getCiv(iActiveCivID)).ruler.rulerBonuses.ConstructionCost != 0.0F) {
/*  449 */       menuElements.add(new TextIcon2(CFG.getPrecision2((Game.getCiv(iActiveCivID)).ruler.rulerBonuses.ConstructionCost * 100.0F, 100) + "%", Images.construction, buttonX, buttonY, tWidth, statsH)
/*      */           {
/*      */             public void buildElementHover() {
/*  452 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  453 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */               
/*  455 */               nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("ConstructionCost") + ": ", CFG.FONT_BOLD));
/*  456 */               nData.add(new MenuElement_HoverElement_Type_TextTitle(getText(), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/*  457 */               nData.add(new MenuElement_HoverElement_Type_ImageTitle(Images.construction, CFG.PADDING, 0));
/*  458 */               nElements.add(new MenuElement_HoverElement(nData));
/*  459 */               nData.clear();
/*      */               
/*  461 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*      */             }
/*      */           });
/*  464 */       buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*      */     } 
/*  466 */     if ((Game.getCiv(iActiveCivID)).ruler.rulerBonuses.AdministrationBuildingsCost != 0.0F) {
/*  467 */       menuElements.add(new TextIcon2(CFG.getPrecision2((Game.getCiv(iActiveCivID)).ruler.rulerBonuses.AdministrationBuildingsCost * 100.0F, 100) + "%", Images.construction, buttonX, buttonY, tWidth, statsH)
/*      */           {
/*      */             public void buildElementHover() {
/*  470 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  471 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */               
/*  473 */               nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("AdministrationBuildingsCost") + ": ", CFG.FONT_BOLD));
/*  474 */               nData.add(new MenuElement_HoverElement_Type_TextTitle(getText(), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/*  475 */               nData.add(new MenuElement_HoverElement_Type_ImageTitle(Images.construction, CFG.PADDING, 0));
/*  476 */               nElements.add(new MenuElement_HoverElement(nData));
/*  477 */               nData.clear();
/*      */               
/*  479 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*      */             }
/*      */           });
/*  482 */       buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*      */     } 
/*  484 */     if ((Game.getCiv(iActiveCivID)).ruler.rulerBonuses.EconomyBuildingsCost != 0.0F) {
/*  485 */       menuElements.add(new TextIcon2(CFG.getPrecision2((Game.getCiv(iActiveCivID)).ruler.rulerBonuses.EconomyBuildingsCost * 100.0F, 100) + "%", Images.construction, buttonX, buttonY, tWidth, statsH)
/*      */           {
/*      */             public void buildElementHover() {
/*  488 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  489 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */               
/*  491 */               nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("EconomyBuildingsCost") + ": ", CFG.FONT_BOLD));
/*  492 */               nData.add(new MenuElement_HoverElement_Type_TextTitle(getText(), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/*  493 */               nData.add(new MenuElement_HoverElement_Type_ImageTitle(Images.construction, CFG.PADDING, 0));
/*  494 */               nElements.add(new MenuElement_HoverElement(nData));
/*  495 */               nData.clear();
/*      */               
/*  497 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*      */             }
/*      */           });
/*  500 */       buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*      */     } 
/*  502 */     if ((Game.getCiv(iActiveCivID)).ruler.rulerBonuses.MilitaryBuildingsCost != 0.0F) {
/*  503 */       menuElements.add(new TextIcon2(CFG.getPrecision2((Game.getCiv(iActiveCivID)).ruler.rulerBonuses.MilitaryBuildingsCost * 100.0F, 100) + "%", Images.construction, buttonX, buttonY, tWidth, statsH)
/*      */           {
/*      */             public void buildElementHover() {
/*  506 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  507 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */               
/*  509 */               nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("MilitaryBuildingsCost") + ": ", CFG.FONT_BOLD));
/*  510 */               nData.add(new MenuElement_HoverElement_Type_TextTitle(getText(), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/*  511 */               nData.add(new MenuElement_HoverElement_Type_ImageTitle(Images.construction, CFG.PADDING, 0));
/*  512 */               nElements.add(new MenuElement_HoverElement(nData));
/*  513 */               nData.clear();
/*      */               
/*  515 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*      */             }
/*      */           });
/*  518 */       buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*      */     } 
/*  520 */     if ((Game.getCiv(iActiveCivID)).ruler.rulerBonuses.InvestInEconomyCost != 0.0F) {
/*  521 */       menuElements.add(new TextIcon2(CFG.getPrecision2((Game.getCiv(iActiveCivID)).ruler.rulerBonuses.InvestInEconomyCost * 100.0F, 100) + "%", Game_Calendar.IMG_ECONOMY_UP, buttonX, buttonY, tWidth, statsH)
/*      */           {
/*      */             public void buildElementHover() {
/*  524 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  525 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */               
/*  527 */               nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("InvestInEconomyCost") + ": ", CFG.FONT_BOLD));
/*  528 */               nData.add(new MenuElement_HoverElement_Type_TextTitle(getText(), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/*  529 */               nData.add(new MenuElement_HoverElement_Type_ImageTitle(Game_Calendar.IMG_ECONOMY_UP, CFG.PADDING, 0));
/*  530 */               nElements.add(new MenuElement_HoverElement(nData));
/*  531 */               nData.clear();
/*      */               
/*  533 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*      */             }
/*      */           });
/*  536 */       buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*      */     } 
/*  538 */     if ((Game.getCiv(iActiveCivID)).ruler.rulerBonuses.IncreaseTaxEfficiencyCost != 0.0F) {
/*  539 */       menuElements.add(new TextIcon2(CFG.getPrecision2((Game.getCiv(iActiveCivID)).ruler.rulerBonuses.IncreaseTaxEfficiencyCost * 100.0F, 100) + "%", Images.taxUp, buttonX, buttonY, tWidth, statsH)
/*      */           {
/*      */             public void buildElementHover() {
/*  542 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  543 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */               
/*  545 */               nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("IncreaseTaxEfficiencyCost") + ": ", CFG.FONT_BOLD));
/*  546 */               nData.add(new MenuElement_HoverElement_Type_TextTitle(getText(), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/*  547 */               nData.add(new MenuElement_HoverElement_Type_ImageTitle(Images.taxUp, CFG.PADDING, 0));
/*  548 */               nElements.add(new MenuElement_HoverElement(nData));
/*  549 */               nData.clear();
/*      */               
/*  551 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*      */             }
/*      */           });
/*  554 */       buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*      */     } 
/*  556 */     if ((Game.getCiv(iActiveCivID)).ruler.rulerBonuses.IncreaseGrowthRateCost != 0.0F) {
/*  557 */       menuElements.add(new TextIcon2(CFG.getPrecision2((Game.getCiv(iActiveCivID)).ruler.rulerBonuses.IncreaseGrowthRateCost * 100.0F, 100) + "%", Images.populationUp, buttonX, buttonY, tWidth, statsH)
/*      */           {
/*      */             public void buildElementHover() {
/*  560 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  561 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */               
/*  563 */               nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("IncreaseGrowthRateCost") + ": ", CFG.FONT_BOLD));
/*  564 */               nData.add(new MenuElement_HoverElement_Type_TextTitle(getText(), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/*  565 */               nData.add(new MenuElement_HoverElement_Type_ImageTitle(Images.populationUp, CFG.PADDING, 0));
/*  566 */               nElements.add(new MenuElement_HoverElement(nData));
/*  567 */               nData.clear();
/*      */               
/*  569 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*      */             }
/*      */           });
/*  572 */       buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*      */     } 
/*  574 */     if ((Game.getCiv(iActiveCivID)).ruler.rulerBonuses.DevelopInfrastructureCost != 0.0F) {
/*  575 */       menuElements.add(new TextIcon2(CFG.getPrecision2((Game.getCiv(iActiveCivID)).ruler.rulerBonuses.DevelopInfrastructureCost * 100.0F, 100) + "%", Images.infrastructureUp, buttonX, buttonY, tWidth, statsH)
/*      */           {
/*      */             public void buildElementHover() {
/*  578 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  579 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */               
/*  581 */               nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("DevelopInfrastructureCost") + ": ", CFG.FONT_BOLD));
/*  582 */               nData.add(new MenuElement_HoverElement_Type_TextTitle(getText(), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/*  583 */               nData.add(new MenuElement_HoverElement_Type_ImageTitle(Images.infrastructureUp, CFG.PADDING, 0));
/*  584 */               nElements.add(new MenuElement_HoverElement(nData));
/*  585 */               nData.clear();
/*      */               
/*  587 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*      */             }
/*      */           });
/*  590 */       buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*      */     } 
/*  592 */     if ((Game.getCiv(iActiveCivID)).ruler.rulerBonuses.IncreaseManpowerCost != 0.0F) {
/*  593 */       menuElements.add(new TextIcon2(CFG.getPrecision2((Game.getCiv(iActiveCivID)).ruler.rulerBonuses.IncreaseManpowerCost, 100) + "%", Game_Calendar.IMG_MANPOWER_UP, buttonX, buttonY, tWidth, statsH)
/*      */           {
/*      */             public void buildElementHover() {
/*  596 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  597 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */               
/*  599 */               nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("IncreaseManpowerCost") + ": ", CFG.FONT_BOLD));
/*  600 */               nData.add(new MenuElement_HoverElement_Type_TextTitle(getText(), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/*  601 */               nData.add(new MenuElement_HoverElement_Type_ImageTitle(Game_Calendar.IMG_MANPOWER_UP, CFG.PADDING, 0));
/*  602 */               nElements.add(new MenuElement_HoverElement(nData));
/*  603 */               nData.clear();
/*      */               
/*  605 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*      */             }
/*      */           });
/*  608 */       buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*      */     } 
/*  610 */     if ((Game.getCiv(iActiveCivID)).ruler.rulerBonuses.ImproveRelationsModifier != 0.0F) {
/*  611 */       menuElements.add(new TextIcon2(CFG.getPrecision2((Game.getCiv(iActiveCivID)).ruler.rulerBonuses.ImproveRelationsModifier, 100) + "%", Images.diplomacy, buttonX, buttonY, tWidth, statsH)
/*      */           {
/*      */             public void buildElementHover() {
/*  614 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  615 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */               
/*  617 */               nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("ImproveRelationsModifier") + ": ", CFG.FONT_BOLD));
/*  618 */               nData.add(new MenuElement_HoverElement_Type_TextTitle(getText(), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/*  619 */               nData.add(new MenuElement_HoverElement_Type_ImageTitle(Images.diplomacy, CFG.PADDING, 0));
/*  620 */               nElements.add(new MenuElement_HoverElement(nData));
/*  621 */               nData.clear();
/*      */               
/*  623 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*      */             }
/*      */           });
/*  626 */       buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*      */     } 
/*  628 */     if ((Game.getCiv(iActiveCivID)).ruler.rulerBonuses.LoanInterest != 0.0F) {
/*  629 */       menuElements.add(new TextIcon2(CFG.getPrecision2((Game.getCiv(iActiveCivID)).ruler.rulerBonuses.LoanInterest, 100) + "%", Images.loan, buttonX, buttonY, tWidth, statsH)
/*      */           {
/*      */             public void buildElementHover() {
/*  632 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  633 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */               
/*  635 */               nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Interest") + ": ", CFG.FONT_BOLD));
/*  636 */               nData.add(new MenuElement_HoverElement_Type_TextTitle(getText(), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/*  637 */               nData.add(new MenuElement_HoverElement_Type_ImageTitle(Images.loan, CFG.PADDING, 0));
/*  638 */               nElements.add(new MenuElement_HoverElement(nData));
/*  639 */               nData.clear();
/*      */               
/*  641 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*      */             }
/*      */           });
/*  644 */       buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*      */     } 
/*  646 */     if ((Game.getCiv(iActiveCivID)).ruler.rulerBonuses.MonthlyLegacy != 0.0F) {
/*  647 */       menuElements.add(new TextIcon2(CFG.getPrecision2((Game.getCiv(iActiveCivID)).ruler.rulerBonuses.MonthlyLegacy, 100), Images.legacy, buttonX, buttonY, tWidth, statsH)
/*      */           {
/*      */             public void buildElementHover() {
/*  650 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  651 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */               
/*  653 */               nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("MonthlyLegacy") + ": ", CFG.FONT_BOLD));
/*  654 */               nData.add(new MenuElement_HoverElement_Type_TextTitle(getText(), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/*  655 */               nData.add(new MenuElement_HoverElement_Type_ImageTitle(Images.legacy, CFG.PADDING, 0));
/*  656 */               nElements.add(new MenuElement_HoverElement(nData));
/*  657 */               nData.clear();
/*      */               
/*  659 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*      */             }
/*      */           });
/*  662 */       buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*      */     } 
/*  664 */     if ((Game.getCiv(iActiveCivID)).ruler.rulerBonuses.UnitsAttack != 0) {
/*  665 */       menuElements.add(new TextIcon2("" + (((Game.getCiv(iActiveCivID)).ruler.rulerBonuses.UnitsAttack > 0) ? "+" : "") + (Game.getCiv(iActiveCivID)).ruler.rulerBonuses.UnitsAttack, Images.attack, buttonX, buttonY, tWidth, statsH)
/*      */           {
/*      */             public void buildElementHover() {
/*  668 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  669 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */               
/*  671 */               nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("UnitsAttack") + ": ", CFG.FONT_BOLD));
/*  672 */               nData.add(new MenuElement_HoverElement_Type_TextTitle(getText(), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/*  673 */               nData.add(new MenuElement_HoverElement_Type_ImageTitle(Images.attack, CFG.PADDING, 0));
/*  674 */               nElements.add(new MenuElement_HoverElement(nData));
/*  675 */               nData.clear();
/*      */               
/*  677 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*      */             }
/*      */           });
/*  680 */       buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*      */     } 
/*  682 */     if ((Game.getCiv(iActiveCivID)).ruler.rulerBonuses.UnitsDefense != 0) {
/*  683 */       menuElements.add(new TextIcon2("" + (((Game.getCiv(iActiveCivID)).ruler.rulerBonuses.UnitsDefense > 0) ? "+" : "") + (Game.getCiv(iActiveCivID)).ruler.rulerBonuses.UnitsDefense, Images.defense, buttonX, buttonY, tWidth, statsH)
/*      */           {
/*      */             public void buildElementHover() {
/*  686 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  687 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */               
/*  689 */               nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("UnitsDefense") + ": ", CFG.FONT_BOLD));
/*  690 */               nData.add(new MenuElement_HoverElement_Type_TextTitle(getText(), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/*  691 */               nData.add(new MenuElement_HoverElement_Type_ImageTitle(Images.defense, CFG.PADDING, 0));
/*  692 */               nElements.add(new MenuElement_HoverElement(nData));
/*  693 */               nData.clear();
/*      */               
/*  695 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*      */             }
/*      */           });
/*  698 */       buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*      */     } 
/*  700 */     if ((Game.getCiv(iActiveCivID)).ruler.rulerBonuses.GeneralAttack != 0) {
/*  701 */       menuElements.add(new TextIcon2("" + (((Game.getCiv(iActiveCivID)).ruler.rulerBonuses.GeneralAttack > 0) ? "+" : "") + (Game.getCiv(iActiveCivID)).ruler.rulerBonuses.GeneralAttack, Images.attack, buttonX, buttonY, tWidth, statsH)
/*      */           {
/*      */             public void buildElementHover() {
/*  704 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  705 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */               
/*  707 */               nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("GeneralsAttack") + ": ", CFG.FONT_BOLD));
/*  708 */               nData.add(new MenuElement_HoverElement_Type_TextTitle(getText(), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/*  709 */               nData.add(new MenuElement_HoverElement_Type_ImageTitle(Images.attack, CFG.PADDING, 0));
/*  710 */               nElements.add(new MenuElement_HoverElement(nData));
/*  711 */               nData.clear();
/*      */               
/*  713 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*      */             }
/*      */           });
/*  716 */       buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*      */     } 
/*  718 */     if ((Game.getCiv(iActiveCivID)).ruler.rulerBonuses.GeneralDefense != 0) {
/*  719 */       menuElements.add(new TextIcon2("" + (((Game.getCiv(iActiveCivID)).ruler.rulerBonuses.GeneralDefense > 0) ? "+" : "") + (Game.getCiv(iActiveCivID)).ruler.rulerBonuses.GeneralDefense, Images.defense, buttonX, buttonY, tWidth, statsH)
/*      */           {
/*      */             public void buildElementHover() {
/*  722 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  723 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */               
/*  725 */               nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("GeneralsDefense") + ": ", CFG.FONT_BOLD));
/*  726 */               nData.add(new MenuElement_HoverElement_Type_TextTitle(getText(), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/*  727 */               nData.add(new MenuElement_HoverElement_Type_ImageTitle(Images.defense, CFG.PADDING, 0));
/*  728 */               nElements.add(new MenuElement_HoverElement(nData));
/*  729 */               nData.clear();
/*      */               
/*  731 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*      */             }
/*      */           });
/*  734 */       buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*      */     } 
/*      */ 
/*      */     
/*  738 */     menuElements.add(new Text_StaticBG_ID_FlagCiv_SpecialEmpty(CFG.PADDING + Images.boxTitleBORDERWIDTH, rulerBGY, menuWidth - (CFG.PADDING + Images.boxTitleBORDERWIDTH) * 2, ButtonRuler2.getButtonHeight() + CFG.PADDING * 2));
/*      */     
/*  740 */     buttonY = ((MenuElement)menuElements.get(1)).getPosY() + ((MenuElement)menuElements.get(1)).getHeight() + CFG.PADDING * 2;
/*      */ 
/*      */ 
/*      */     
/*  744 */     menuElements.add(new Text_Title_Diplomacy(Game.lang.get(GameValues.court.COUNCIL_NAME), Images.boxTitleBORDERWIDTH, buttonY, (menuWidth - Images.boxTitleBORDERWIDTH * 2) / 3, CFG.BUTTON_HEIGHT4, (modeID == 0))
/*      */         {
/*      */           public void actionElement() {
/*  747 */             InGame_Court.modeID = 0;
/*      */             
/*  749 */             InGame_Court.iActiveCivID = Game.player.iCivID;
/*  750 */             Game.menuManager.rebuildInGame_Court();
/*  751 */             Game.menuManager.setVisibleInGame_Court(true);
/*      */             
/*  753 */             InGame_Court.lTime = 0L;
/*      */             
/*  755 */             Game.setRegroupArmyMode(false);
/*      */           }
/*      */ 
/*      */           
/*      */           public void buildElementHover() {
/*  760 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  761 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */             
/*  763 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(getText(), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/*  764 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.council, CFG.PADDING, 0));
/*  765 */             nElements.add(new MenuElement_HoverElement(nData));
/*  766 */             nData.clear();
/*      */             
/*  768 */             this.menuElementHover = new MenuElement_Hover(nElements, true);
/*      */           }
/*      */ 
/*      */           
/*      */           public int getSFX() {
/*  773 */             return Game.soundsManager.getTab();
/*      */           }
/*      */         });
/*  776 */     menuElements.add(new Text_Title_Diplomacy(Game.lang.get(Game_Ages.getVassals()), Images.boxTitleBORDERWIDTH + (menuWidth - Images.boxTitleBORDERWIDTH * 2) / 3, buttonY, (menuWidth - Images.boxTitleBORDERWIDTH * 2) / 3, CFG.BUTTON_HEIGHT4, (modeID == 1 || modeID == 11))
/*      */         {
/*      */           public void actionElement() {
/*  779 */             InGame_Court.modeID = 1;
/*      */             
/*  781 */             InGame_Court.iActiveCivID = Game.player.iCivID;
/*  782 */             Game.menuManager.rebuildInGame_Court();
/*  783 */             Game.menuManager.setVisibleInGame_Court(true);
/*      */             
/*  785 */             InGame_Court.lTime = 0L;
/*      */             
/*  787 */             Game.setRegroupArmyMode(false);
/*      */           }
/*      */ 
/*      */           
/*      */           public void buildElementHover() {
/*  792 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  793 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */             
/*  795 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(getText(), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/*  796 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.vassal, CFG.PADDING, 0));
/*  797 */             nElements.add(new MenuElement_HoverElement(nData));
/*  798 */             nData.clear();
/*      */             
/*  800 */             this.menuElementHover = new MenuElement_Hover(nElements, true);
/*      */           }
/*      */ 
/*      */           
/*      */           public int getSFX() {
/*  805 */             return Game.soundsManager.getTab();
/*      */           }
/*      */         });
/*  808 */     menuElements.add(new Text_Title_Diplomacy(Game.lang.get("More"), Images.boxTitleBORDERWIDTH + (menuWidth - Images.boxTitleBORDERWIDTH * 2) / 3 * 2, buttonY, (menuWidth - Images.boxTitleBORDERWIDTH * 2) / 3, CFG.BUTTON_HEIGHT4, (modeID == 2))
/*      */         {
/*      */           public void actionElement() {
/*  811 */             InGame_Court.modeID = 2;
/*      */             
/*  813 */             InGame_Court.iActiveCivID = Game.player.iCivID;
/*  814 */             Game.menuManager.rebuildInGame_Court();
/*  815 */             Game.menuManager.setVisibleInGame_Court(true);
/*      */             
/*  817 */             InGame_Court.lTime = 0L;
/*      */             
/*  819 */             Game.setRegroupArmyMode(false);
/*      */           }
/*      */ 
/*      */           
/*      */           public void buildElementHover() {
/*  824 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  825 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */             
/*  827 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(getText(), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/*  828 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.world, CFG.PADDING, 0));
/*  829 */             nElements.add(new MenuElement_HoverElement(nData));
/*  830 */             nData.clear();
/*      */             
/*  832 */             this.menuElementHover = new MenuElement_Hover(nElements, true);
/*      */           }
/*      */ 
/*      */           
/*      */           public int getSFX() {
/*  837 */             return Game.soundsManager.getTab();
/*      */           }
/*      */         });
/*  840 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*  841 */     buttonX = paddingLeft;
/*      */ 
/*      */     
/*  844 */     if (modeID == 0) {
/*  845 */       if (iActiveCivID == Game.player.iCivID) {
/*  846 */         int typeX = paddingLeft;
/*  847 */         int typeW = (menuWidth - paddingLeft * 2 - CFG.PADDING * 4) / 5;
/*  848 */         int typeH = CFG.BUTTON_HEIGHT4;
/*      */         
/*  850 */         menuElements.add(new ButtonIcon("", Images.missions, typeX, buttonY, typeW, typeH)
/*      */             {
/*      */               public void actionElement() {
/*  853 */                 InGame_Court.inCourt = false;
/*  854 */                 InGame_Court.inSearchProvinces = false;
/*  855 */                 InGame_CourtOptions.disableAllViews();
/*      */                 
/*  857 */                 Game.menuManager.rebuildInGame_CourtMissions();
/*  858 */                 Game.menuManager.setVisibleInGame_Court(true);
/*      */                 
/*  860 */                 InGame_Court.lTime = 0L;
/*      */               }
/*      */ 
/*      */               
/*      */               public void buildElementHover() {
/*  865 */                 List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  866 */                 List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */                 
/*  868 */                 nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("Events"), Colors.HOVER_GOLD));
/*  869 */                 nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.missions, CFG.PADDING, 0));
/*  870 */                 nElements.add(new MenuElement_HoverElement(nData));
/*  871 */                 nData.clear();
/*      */                 
/*  873 */                 this.menuElementHover = new MenuElement_Hover(nElements, true);
/*      */               }
/*      */ 
/*      */               
/*      */               public int getSFX() {
/*  878 */                 return SoundsManager.getClickSound_CivOptions();
/*      */               }
/*      */             });
/*  881 */         typeX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*      */         
/*  883 */         menuElements.add(new ButtonIcon("", Images.encyclopedia, typeX, buttonY, typeW, typeH)
/*      */             {
/*      */               public void actionElement() {
/*  886 */                 if (Game.menuManager.getVisibleInGame_PopUp() && MenuManager.IN_GAME_POP_UP_MENU_ID == 15) {
/*  887 */                   Game.menuManager.setVisibleInGame_PopUp(false);
/*      */                 } else {
/*      */                   
/*  890 */                   InGame_Encyclopedia.sSearch = "";
/*  891 */                   Game.menuManager.rebuildInGame_Encyclopedia();
/*      */                 } 
/*      */               }
/*      */ 
/*      */               
/*      */               public void buildElementHover() {
/*  897 */                 List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  898 */                 List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */                 
/*  900 */                 nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("Encyclopedia"), Colors.HOVER_GOLD));
/*  901 */                 nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.encyclopedia, CFG.PADDING, 0));
/*  902 */                 nElements.add(new MenuElement_HoverElement(nData));
/*  903 */                 nData.clear();
/*      */                 
/*  905 */                 this.menuElementHover = new MenuElement_Hover(nElements, true);
/*      */               }
/*      */ 
/*      */               
/*      */               public int getSFX() {
/*  910 */                 return SoundsManager.getClickSound_CivOptions();
/*      */               }
/*      */             });
/*  913 */         typeX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*      */         
/*  915 */         menuElements.add(new ButtonIcon("", Images.development, typeX, buttonY, typeW, typeH)
/*      */             {
/*      */               public void actionElement() {
/*  918 */                 InGame_Court.inCourt = false;
/*  919 */                 InGame_Court.inSearchProvinces = false;
/*  920 */                 InGame_CourtOptions.disableAllViews();
/*      */                 
/*  922 */                 Game.menuManager.rebuildInGame_CourtStatistics();
/*  923 */                 Game.menuManager.setVisibleInGame_Court(true);
/*      */               }
/*      */ 
/*      */ 
/*      */ 
/*      */               
/*      */               public void buildElementHover() {
/*  930 */                 List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  931 */                 List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */                 
/*  933 */                 nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("Statistics"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/*  934 */                 nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.development, CFG.PADDING, 0));
/*  935 */                 nElements.add(new MenuElement_HoverElement(nData));
/*  936 */                 nData.clear();
/*      */                 
/*  938 */                 nData.add(new MenuElement_HoverElement_Type_Text(Game.getCiv(InGame_Court.iActiveCivID).getCivName(), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/*  939 */                 nData.add(new MenuElement_HoverElement_Type_Flag(InGame_Court.iActiveCivID, CFG.PADDING, 0));
/*  940 */                 nElements.add(new MenuElement_HoverElement(nData));
/*  941 */                 nData.clear();
/*      */                 
/*  943 */                 this.menuElementHover = new MenuElement_Hover(nElements);
/*      */               }
/*      */ 
/*      */               
/*      */               public int getSFX() {
/*  948 */                 return SoundsManager.getClickSound_CivOptions();
/*      */               }
/*      */             });
/*  951 */         typeX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*      */         
/*  953 */         menuElements.add(new ButtonIcon("", Images.provinces, typeX, buttonY, typeW, typeH)
/*      */             {
/*      */               public void actionElement() {
/*  956 */                 InGame_CourtOptions2.actionProvinces(InGame_CourtOptions2.idProvinces);
/*      */               }
/*      */ 
/*      */               
/*      */               public void buildElementHover() {
/*  961 */                 List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  962 */                 List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */                 
/*  964 */                 nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("Provinces"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/*  965 */                 nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.provinces, CFG.PADDING, 0));
/*  966 */                 nElements.add(new MenuElement_HoverElement(nData));
/*  967 */                 nData.clear();
/*      */                 
/*  969 */                 nData.add(new MenuElement_HoverElement_Type_Text(Game.getCiv(InGame_Court.iActiveCivID).getCivName(), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/*  970 */                 nData.add(new MenuElement_HoverElement_Type_Flag(InGame_Court.iActiveCivID, CFG.PADDING, 0));
/*  971 */                 nElements.add(new MenuElement_HoverElement(nData));
/*  972 */                 nData.clear();
/*      */                 
/*  974 */                 this.menuElementHover = new MenuElement_Hover(nElements);
/*      */               }
/*      */ 
/*      */               
/*      */               public int getSFX() {
/*  979 */                 return SoundsManager.getClickSound_CivOptions();
/*      */               }
/*      */             });
/*  982 */         typeX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*      */         
/*  984 */         menuElements.add(new ButtonIcon("", Images.settings, typeX, buttonY, typeW, typeH)
/*      */             {
/*      */               public void actionElement() {
/*  987 */                 if (Game.menuManager.getVisibleInGame_Escape()) {
/*  988 */                   Game.menuManager.setVisibleInGame_Escape(false);
/*      */                 } else {
/*      */                   
/*  991 */                   InGame_CourtOptions2.disableAllViews();
/*      */                   
/*  993 */                   Game.menuManager.setVisibleInGame_Escape(true);
/*      */                 } 
/*      */               }
/*      */ 
/*      */               
/*      */               public void buildElementHover() {
/*  999 */                 List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 1000 */                 List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */                 
/* 1002 */                 nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("Options"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 1003 */                 nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.settings, CFG.PADDING, 0));
/* 1004 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 1005 */                 nData.clear();
/*      */                 
/* 1007 */                 this.menuElementHover = new MenuElement_Hover(nElements, true);
/*      */               }
/*      */ 
/*      */               
/*      */               public int getSFX() {
/* 1012 */                 return SoundsManager.getClickSound_CivOptions();
/*      */               }
/*      */             });
/* 1015 */         buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */       } 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/* 1140 */       if (iActiveCivID == Game.player.iCivID) {
/* 1141 */         Game.player.playerData.espionage.removeExpiredEspionageMissions();
/*      */         
/* 1143 */         if (Game.player.playerData.espionage.iEspionageMissionsSize > 0) {
/* 1144 */           menuElements.add(new Text_Title_v2_TextLR(Game.lang.get("EspionageMission"), CFG.BUTTON_WIDTH / 4, Images.boxTitleBORDERWIDTH, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 4, ""));
/* 1145 */           buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */           
/* 1147 */           int buttonH_Spy = Math.max(CFG.BUTTON_HEIGHT3, Math.max(Math.max(ImageManager.getImage(Images.flag_rect).getHeight(), ImageManager.getImage(Images.spy).getHeight()), CFG.TEXT_HEIGHT) + CFG.PADDING * 2);
/*      */           
/*      */           try {
/*      */             int i;
/* 1151 */             for (i = 0; i < Game.player.playerData.espionage.iEspionageMissionsSize; i++) {
/* 1152 */               if (((DiplomacyEspionageMission)Game.player.playerData.espionage.espionageMissions.get(i)).iReportTurnID <= Game_Calendar.TURN_ID) {
/* 1153 */                 menuElements.add(new Button_OutlinerEspionageMissionReport(Game.lang
/* 1154 */                       .get("Completed"), "", paddingLeft, buttonY, menuWidth - paddingLeft * 2, buttonH_Spy, Images.spy, ((DiplomacyEspionageMission)Game.player.playerData.espionage.espionageMissions
/*      */ 
/*      */                       
/* 1157 */                       .get(i)).iCivID, ((DiplomacyEspionageMission)Game.player.playerData.espionage.espionageMissions
/* 1158 */                       .get(i)).iReportTurnID - DiplomacyManager.sendSpyTime(Game.player.iCivID, ((DiplomacyEspionageMission)Game.player.playerData.espionage.espionageMissions.get(i)).iCivID), ((DiplomacyEspionageMission)Game.player.playerData.espionage.espionageMissions
/* 1159 */                       .get(i)).iReportExpiresTurnID - Game_Calendar.TURN_ID, false)
/*      */                     {
/*      */                       public void actionElement()
/*      */                       {
/* 1163 */                         InGame_CourtOptions2.disableAllViews();
/*      */                         
/* 1165 */                         Game.menuManager.rebuildInGame_EspionageReportCourt(getCurrent(), Game.player.playerData.espionage.espionageMission_ReportEndTurn(getCurrent()));
/* 1166 */                         Game.menuManager.setVisibleInGame_Court(true);
/*      */                         
/* 1168 */                         InGame_Court.lTime = 0L;
/*      */                       }
/*      */                     });
/*      */                 
/* 1172 */                 buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */               } 
/*      */             } 
/*      */ 
/*      */             
/* 1177 */             for (i = 0; i < Game.player.playerData.espionage.iEspionageMissionsSize; i++) {
/* 1178 */               if (((DiplomacyEspionageMission)Game.player.playerData.espionage.espionageMissions.get(i)).iReportTurnID > Game_Calendar.TURN_ID) {
/* 1179 */                 menuElements.add(new Button_OutlinerEspionageMission(Game.lang
/* 1180 */                       .get("Progress"), "%", paddingLeft, buttonY, menuWidth - paddingLeft * 2, buttonH_Spy, Images.spy, ((DiplomacyEspionageMission)Game.player.playerData.espionage.espionageMissions
/*      */ 
/*      */                       
/* 1183 */                       .get(i)).iCivID, ((DiplomacyEspionageMission)Game.player.playerData.espionage.espionageMissions
/* 1184 */                       .get(i)).iReportTurnID - DiplomacyManager.sendSpyTime(Game.player.iCivID, ((DiplomacyEspionageMission)Game.player.playerData.espionage.espionageMissions.get(i)).iCivID), ((DiplomacyEspionageMission)Game.player.playerData.espionage.espionageMissions
/* 1185 */                       .get(i)).iReportTurnID, false)
/*      */                     {
/*      */                       public void actionElement() {}
/*      */                     });
/*      */ 
/*      */                 
/* 1191 */                 buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */               } 
/*      */             } 
/* 1194 */           } catch (Exception exception) {}
/*      */         } 
/*      */       } 
/*      */ 
/*      */ 
/*      */       
/* 1200 */       menuElements.add(new Text_Title_v2_TextLR(Game.lang.get(GameValues.court.ADVISOR_NAME_ADMINISTRATIVE), CFG.BUTTON_WIDTH / 4, Images.boxTitleBORDERWIDTH, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 4, ((Game.getCiv(iActiveCivID)).advisorAdministration.sName != null) ? Game.lang.get("XYearsOld", Math.min(99, Game_Calendar.currentYear - (Game.getCiv(iActiveCivID)).advisorAdministration.iYearOfBirth)) : ""));
/* 1201 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING * 2;
/*      */       
/* 1203 */       tWidth = menuWidth - ButtonAdvisor.getButtonWidth() - paddingLeft * 2 - CFG.PADDING;
/*      */       
/* 1205 */       buttonX = paddingLeft;
/*      */       
/* 1207 */       int maxIconW = ImageManager.getImage(Images.gold).getWidth();
/*      */ 
/*      */       
/* 1210 */       if ((Game.getCiv(iActiveCivID)).advisorAdministration.sName == null) {
/* 1211 */         menuElements.add(new ButtonAdvisor_No(buttonX, buttonY)
/*      */             {
/*      */               public void actionElement() {
/* 1214 */                 if (InGame_Court.iActiveCivID == Game.player.iCivID) {
/* 1215 */                   if (Game.menuManager.getVisibleInGame_AdvisorRecruit() && InGame_AdvisorRecruit.iActiveAdvisorTypeID == 0) {
/* 1216 */                     Game.menuManager.setVisibleInGame_AdvisorRecruit(false);
/*      */                   } else {
/*      */                     
/* 1219 */                     InGame_AdvisorRecruit.iActiveAdvisorTypeID = 0;
/* 1220 */                     Game.menuManager.rebuildInGame_AdvisorRecruit();
/*      */                   } 
/*      */                 }
/*      */               }
/*      */             });
/* 1225 */         buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*      */         
/* 1227 */         menuElements.add(new Text_StaticBG(Game.lang.get("NoAdvisor"), CFG.FONT_REGULAR_SMALL, -1, buttonX, buttonY, tWidth, ButtonAdvisor.getButtonHeight())
/*      */             {
/*      */               public void actionElement() {
/* 1230 */                 if (InGame_Court.iActiveCivID == Game.player.iCivID) {
/* 1231 */                   if (Game.menuManager.getVisibleInGame_AdvisorRecruit() && InGame_AdvisorRecruit.iActiveAdvisorTypeID == 0) {
/* 1232 */                     Game.menuManager.setVisibleInGame_AdvisorRecruit(false);
/*      */                   } else {
/*      */                     
/* 1235 */                     InGame_AdvisorRecruit.iActiveAdvisorTypeID = 0;
/* 1236 */                     Game.menuManager.rebuildInGame_AdvisorRecruit();
/*      */                   } 
/*      */                 }
/*      */               }
/*      */ 
/*      */               
/*      */               public void buildElementHover() {
/* 1243 */                 List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 1244 */                 List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */                 
/* 1246 */                 if (InGame_Court.iActiveCivID == Game.player.iCivID) {
/* 1247 */                   nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("NoAdvisor"), CFG.FONT_BOLD));
/* 1248 */                   nData.add(new MenuElement_HoverElement_Type_FlagTitle(InGame_Court.iActiveCivID, CFG.PADDING, 0));
/* 1249 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 1250 */                   nData.clear();
/*      */                   
/* 1252 */                   nData.add(new MenuElement_HoverElement_Type_Empty());
/* 1253 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 1254 */                   nData.clear();
/*      */                   
/* 1256 */                   nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("ClickToHireAnAdvisor"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 1257 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 1258 */                   nData.clear();
/*      */                   
/* 1260 */                   this.menuElementHover = new MenuElement_Hover(nElements, true);
/*      */                 } else {
/*      */                   
/* 1263 */                   nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("NoAdvisor"), CFG.FONT_BOLD));
/* 1264 */                   nData.add(new MenuElement_HoverElement_Type_FlagTitle(InGame_Court.iActiveCivID, CFG.PADDING, 0));
/* 1265 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 1266 */                   nData.clear();
/*      */                   
/* 1268 */                   this.menuElementHover = new MenuElement_Hover(nElements);
/*      */                 } 
/*      */               }
/*      */             });
/*      */       } else {
/*      */         
/* 1274 */         menuElements.add(new ButtonAdvisor(buttonX, buttonY, (Game.getCiv(iActiveCivID)).advisorAdministration.sName, (Game.getCiv(iActiveCivID)).advisorAdministration.imageID, iActiveCivID, -1, 0, (Game.getCiv(iActiveCivID)).advisorAdministration.sIMG)
/*      */             {
/*      */               public void actionElement() {
/* 1277 */                 if (InGame_Court.iActiveCivID == Game.player.iCivID) {
/* 1278 */                   if (Game.menuManager.getVisibleInGame_AdvisorRecruit() && InGame_AdvisorRecruit.iActiveAdvisorTypeID == 0) {
/* 1279 */                     Game.menuManager.setVisibleInGame_AdvisorRecruit(false);
/*      */                   } else {
/*      */                     
/* 1282 */                     InGame_AdvisorRecruit.iActiveAdvisorTypeID = 0;
/* 1283 */                     Game.menuManager.rebuildInGame_AdvisorRecruit();
/*      */                   } 
/*      */                 }
/*      */               }
/*      */ 
/*      */               
/*      */               public void actionElementPPM() {
/* 1290 */                 if (InGame_Court.iActiveCivID == Game.player.iCivID) {
/* 1291 */                   InGame_Court.FIRE_ID = 0;
/* 1292 */                   Dialog.setDialogType(Dialog.DialogType.FIRE_ADVISOR);
/*      */                 } 
/*      */               }
/*      */             });
/*      */         
/* 1297 */         buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*      */         
/* 1299 */         int statsY = 0;
/* 1300 */         int statW = menuWidth - buttonX - paddingLeft;
/* 1301 */         int statH = (ButtonAdvisor.getButtonHeight() - CFG.PADDING * 2) / 3;
/*      */         
/* 1303 */         menuElements.add(new Text_StaticBG_Advisor_Skill(Game.lang.get("Skill") + ": " + (Game.getCiv(iActiveCivID)).advisorAdministration.iLevel + " / " + AdvisorManager.getAdvisorMaxLevel(iActiveCivID), buttonX, buttonY, CFG.PADDING, statH)
/*      */             {
/*      */               public void actionElement() {
/* 1306 */                 if (InGame_Court.iActiveCivID == Game.player.iCivID && (Game.getCiv(InGame_Court.iActiveCivID)).advisorAdministration.iLevel < AdvisorManager.getAdvisorMaxLevel(InGame_Court.iActiveCivID)) {
/* 1307 */                   if ((Game.getCiv(InGame_Court.iActiveCivID)).fGold < AdvisorManager.getAdvisorPromoteCost(InGame_Court.iActiveCivID, (Game.getCiv(InGame_Court.iActiveCivID)).advisorAdministration.iLevel)) {
/* 1308 */                     Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientGold") + ": ", CFG.getPrecision2(AdvisorManager.getAdvisorPromoteCost(InGame_Court.iActiveCivID, (Game.getCiv(InGame_Court.iActiveCivID)).advisorAdministration.iLevel), 100), Images.gold);
/*      */                   }
/* 1310 */                   else if ((Game.getCiv(InGame_Court.iActiveCivID)).fLegacy < AdvisorManager.getAdvisorPromoteCostLegacy(InGame_Court.iActiveCivID, (Game.getCiv(InGame_Court.iActiveCivID)).advisorAdministration.iLevel)) {
/* 1311 */                     Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientLegacy") + ": ", CFG.getPrecision2(AdvisorManager.getAdvisorPromoteCostLegacy(InGame_Court.iActiveCivID, (Game.getCiv(InGame_Court.iActiveCivID)).advisorAdministration.iLevel), 100), Images.legacy);
/*      */                   } 
/*      */                   
/* 1314 */                   if (AdvisorManager.promoteAdvisor(Game.player.iCivID, 0, false)) {
/* 1315 */                     InGame_Info.iCivID = Game.player.iCivID;
/* 1316 */                     InGame_Info.iCivID2 = 0;
/*      */                     
/* 1318 */                     Game.menuManager.rebuildInGame_Info((Game.getCiv(InGame_Court.iActiveCivID)).advisorAdministration.sName, Game.lang.get("AdvisorSkills") + ": " + (Game.getCiv(InGame_Court.iActiveCivID)).advisorAdministration.iLevel + " / " + AdvisorManager.getAdvisorMaxLevel(InGame_Court.iActiveCivID));
/* 1319 */                     InGame_Info.imgID = Images.infoCrown;
/*      */                     
/* 1321 */                     SteamAchievementsManager.unlockAchievement(SteamAchievementsManager.PROMOTE_ADVISOR);
/*      */                   } 
/*      */                   
/* 1324 */                   Game.menuManager.rebuildInGame_CourtSavePos();
/*      */                 } 
/*      */               }
/*      */ 
/*      */               
/*      */               public void buildElementHover() {
/* 1330 */                 List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 1331 */                 List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */                 
/* 1333 */                 nData.add(new MenuElement_HoverElement_Type_TextTitle_BG_Center((Game.getCiv(InGame_Court.iActiveCivID)).advisorAdministration.sName, CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 1334 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 1335 */                 nData.clear();
/*      */                 
/* 1337 */                 nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("AdvisorSkillLevel") + ": ", "" + (Game.getCiv(InGame_Court.iActiveCivID)).advisorAdministration.iLevel + " / " + AdvisorManager.getAdvisorMaxLevel(InGame_Court.iActiveCivID), Images.skill, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 1338 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 1339 */                 nData.clear();
/*      */                 
/* 1341 */                 if (InGame_Court.iActiveCivID == Game.player.iCivID && (Game.getCiv(InGame_Court.iActiveCivID)).advisorAdministration.iLevel < AdvisorManager.getAdvisorMaxLevel(InGame_Court.iActiveCivID)) {
/* 1342 */                   nData.add(new MenuElement_HoverElement_Type_Empty());
/* 1343 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 1344 */                   nData.clear();
/*      */                   
/* 1346 */                   nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("PromoteAdvisor"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 1347 */                   nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.skill, CFG.PADDING, 0));
/* 1348 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 1349 */                   nData.clear();
/*      */                   
/* 1351 */                   nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("AdvisorSkills") + ": ", CFG.FONT_REGULAR_SMALL));
/* 1352 */                   nData.add(new MenuElement_HoverElement_Type_Text("+" + CFG.getPrecision2(GameValues.advisors.ADVISOR_BONUSES_UPGRADE_PER_LEVEL * 100.0F, 100) + "%", CFG.FONT_BOLD_SMALL, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 1353 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 1354 */                   nData.clear();
/*      */                   
/* 1356 */                   nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Cost") + ": ", CFG.FONT_REGULAR_SMALL));
/* 1357 */                   nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(AdvisorManager.getAdvisorPromoteCost(InGame_Court.iActiveCivID, (Game.getCiv(InGame_Court.iActiveCivID)).advisorAdministration.iLevel), 100), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 1358 */                   nData.add(new MenuElement_HoverElement_Type_Image(Images.gold, CFG.PADDING, 0));
/* 1359 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 1360 */                   nData.clear();
/*      */                   
/* 1362 */                   nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("LegacyPoints") + ": ", CFG.FONT_REGULAR_SMALL));
/* 1363 */                   nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(AdvisorManager.getAdvisorPromoteCostLegacy(InGame_Court.iActiveCivID, (Game.getCiv(InGame_Court.iActiveCivID)).advisorAdministration.iLevel), 100), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 1364 */                   nData.add(new MenuElement_HoverElement_Type_Image(Images.legacy, CFG.PADDING, 0));
/* 1365 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 1366 */                   nData.clear();
/*      */                 } 
/*      */                 
/* 1369 */                 this.menuElementHover = new MenuElement_Hover(nElements);
/*      */               }
/*      */             });
/* 1372 */         ((MenuElement)menuElements.get(menuElements.size() - 1)).setPosX(menuWidth - paddingLeft - ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth());
/*      */ 
/*      */         
/* 1375 */         menuElements.add(new Text_StaticBG_Advisor((Game.getCiv(iActiveCivID)).advisorAdministration.sName, buttonX, buttonY, ((MenuElement)menuElements.get(menuElements.size() - 1)).getPosX() - buttonX - CFG.PADDING, statH)
/*      */             {
/*      */               public String getTextToDraw() {
/*      */                 try {
/* 1379 */                   if (Keyboard.keyboardActionType == Keyboard.KeyboardActionType.INGAME_ADVISOR_ADMINISTRATIVE_NAME) {
/* 1380 */                     if (!getText().equals((Game.getCiv(InGame_Court.iActiveCivID)).advisorAdministration.sName)) {
/* 1381 */                       setText((Game.getCiv(InGame_Court.iActiveCivID)).advisorAdministration.sName);
/*      */                     }
/*      */                     
/* 1384 */                     return (Game.getCiv(InGame_Court.iActiveCivID)).advisorAdministration.sName + ((Keyboard.keyboardActionType == Keyboard.KeyboardActionType.INGAME_ADVISOR_ADMINISTRATIVE_NAME) ? Keyboard.getKeyboardVerticalLine() : "");
/*      */                   } 
/* 1386 */                 } catch (Exception exception) {}
/*      */ 
/*      */ 
/*      */                 
/* 1390 */                 return super.getTextToDraw();
/*      */               }
/*      */ 
/*      */               
/*      */               public void actionElement() {
/* 1395 */                 if (Keyboard.keyboardMode && Keyboard.keyboardActionType == Keyboard.KeyboardActionType.INGAME_ADVISOR_ADMINISTRATIVE_NAME) {
/* 1396 */                   Game.keyboard.hideKeyboard();
/*      */                 } else {
/* 1398 */                   Game.keyboard.showKeyboard(Keyboard.KeyboardActionType.INGAME_ADVISOR_ADMINISTRATIVE_NAME, (Game.getCiv(InGame_Court.iActiveCivID)).advisorAdministration.sName);
/*      */                 } 
/*      */               }
/*      */ 
/*      */               
/*      */               public void buildElementHover() {
/* 1404 */                 List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 1405 */                 List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */                 
/* 1407 */                 nData.add(new MenuElement_HoverElement_Type_TextTitle_BG_Center((Game.getCiv(InGame_Court.iActiveCivID)).advisorAdministration.sName, CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 1408 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 1409 */                 nData.clear();
/*      */                 
/* 1411 */                 nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("AdvisorSkillLevel") + ": ", "" + (Game.getCiv(InGame_Court.iActiveCivID)).advisorAdministration.iLevel + " / " + AdvisorManager.getAdvisorMaxLevel(InGame_Court.iActiveCivID), Images.skill, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 1412 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 1413 */                 nData.clear();
/*      */                 
/* 1415 */                 this.menuElementHover = new MenuElement_Hover(nElements);
/*      */               }
/*      */             });
/* 1418 */         statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */ 
/*      */         
/* 1421 */         if ((Game.getCiv(iActiveCivID)).advisorAdministration.TaxEfficiency != 0.0F) {
/* 1422 */           menuElements.add(new ButtonStatsRectIMG_Bonuses_Right(Game.lang
/* 1423 */                 .get("TaxEfficiency") + "", "+" + 
/* 1424 */                 CFG.getPrecision2((Game.getCiv(iActiveCivID)).advisorAdministration.TaxEfficiency, 100) + "%", Images.tax, buttonX, buttonY + statsY, statW, statH, maxIconW));
/*      */ 
/*      */           
/* 1427 */           statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */         } 
/*      */         
/* 1430 */         if ((Game.getCiv(iActiveCivID)).advisorAdministration.ProvinceMaintenance != 0.0F) {
/* 1431 */           menuElements.add(new ButtonStatsRectIMG_Bonuses_Right(Game.lang
/* 1432 */                 .get("ProvinceMaintenance") + "", "" + 
/* 1433 */                 CFG.getPrecision2((Game.getCiv(iActiveCivID)).advisorAdministration.ProvinceMaintenance, 100) + "%", Images.gold, buttonX, buttonY + statsY, statW, statH, maxIconW));
/*      */ 
/*      */           
/* 1436 */           statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */         } 
/*      */         
/* 1439 */         if ((Game.getCiv(iActiveCivID)).advisorAdministration.GrowthRate != 0.0F) {
/* 1440 */           menuElements.add(new ButtonStatsRectIMG_Bonuses_Right(Game.lang
/* 1441 */                 .get("GrowthRate") + "", "+" + 
/* 1442 */                 CFG.getPrecision2((Game.getCiv(iActiveCivID)).advisorAdministration.GrowthRate, 100) + "%", Images.populationGrowth, buttonX, buttonY + statsY, statW, statH, maxIconW));
/*      */ 
/*      */           
/* 1445 */           statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */         } 
/*      */         
/* 1448 */         if ((Game.getCiv(iActiveCivID)).advisorAdministration.ConstructionCost != 0.0F) {
/* 1449 */           menuElements.add(new ButtonStatsRectIMG_Bonuses_Right(Game.lang
/* 1450 */                 .get("ConstructionCost") + "", "" + 
/* 1451 */                 CFG.getPrecision2((Game.getCiv(iActiveCivID)).advisorAdministration.ConstructionCost * 100.0F, 100) + "%", Images.construction, buttonX, buttonY + statsY, statW, statH, maxIconW));
/*      */ 
/*      */           
/* 1454 */           statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */         } 
/*      */         
/* 1457 */         if ((Game.getCiv(iActiveCivID)).advisorAdministration.AdministrationBuildingsCost != 0.0F) {
/* 1458 */           menuElements.add(new ButtonStatsRectIMG_Bonuses_Right(Game.lang
/* 1459 */                 .get("AdministrationBuildingsCost") + "", "" + 
/* 1460 */                 CFG.getPrecision2((Game.getCiv(iActiveCivID)).advisorAdministration.AdministrationBuildingsCost * 100.0F, 100) + "%", Images.construction, buttonX, buttonY + statsY, statW, statH, maxIconW));
/*      */ 
/*      */           
/* 1463 */           statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */         } 
/*      */         
/* 1466 */         if ((Game.getCiv(iActiveCivID)).advisorAdministration.EconomyBuildingsCost != 0.0F) {
/* 1467 */           menuElements.add(new ButtonStatsRectIMG_Bonuses_Right(Game.lang
/* 1468 */                 .get("EconomyBuildingsCost") + "", "" + 
/* 1469 */                 CFG.getPrecision2((Game.getCiv(iActiveCivID)).advisorAdministration.EconomyBuildingsCost * 100.0F, 100) + "%", Images.construction, buttonX, buttonY + statsY, statW, statH, maxIconW));
/*      */ 
/*      */           
/* 1472 */           statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */         } 
/* 1474 */         if ((Game.getCiv(iActiveCivID)).advisorAdministration.MilitaryBuildingsCost != 0.0F) {
/* 1475 */           menuElements.add(new ButtonStatsRectIMG_Bonuses_Right(Game.lang
/* 1476 */                 .get("MilitaryBuildingsCost") + "", "" + 
/* 1477 */                 CFG.getPrecision2((Game.getCiv(iActiveCivID)).advisorAdministration.MilitaryBuildingsCost * 100.0F, 100) + "%", Images.construction, buttonX, buttonY + statsY, statW, statH, maxIconW));
/*      */ 
/*      */           
/* 1480 */           statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */         } 
/*      */ 
/*      */         
/* 1484 */         if ((Game.getCiv(iActiveCivID)).advisorAdministration.InvestInEconomyCost != 0.0F) {
/* 1485 */           menuElements.add(new ButtonStatsRectIMG_Bonuses_Right(Game.lang
/* 1486 */                 .get("InvestInEconomyCost") + "", "" + 
/* 1487 */                 CFG.getPrecision2((Game.getCiv(iActiveCivID)).advisorAdministration.InvestInEconomyCost * 100.0F, 100) + "%", Game_Calendar.IMG_ECONOMY_UP, buttonX, buttonY + statsY, statW, statH, maxIconW));
/*      */ 
/*      */           
/* 1490 */           statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */         } 
/*      */         
/* 1493 */         if ((Game.getCiv(iActiveCivID)).advisorAdministration.IncreaseTaxEfficiencyCost != 0.0F) {
/* 1494 */           menuElements.add(new ButtonStatsRectIMG_Bonuses_Right(Game.lang
/* 1495 */                 .get("IncreaseTaxEfficiencyCost") + "", "" + 
/* 1496 */                 CFG.getPrecision2((Game.getCiv(iActiveCivID)).advisorAdministration.IncreaseTaxEfficiencyCost * 100.0F, 100) + "%", Images.taxUp, buttonX, buttonY + statsY, statW, statH, maxIconW));
/*      */ 
/*      */           
/* 1499 */           statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */         } 
/*      */         
/* 1502 */         if ((Game.getCiv(iActiveCivID)).advisorAdministration.IncreaseGrowthRateCost != 0.0F) {
/* 1503 */           menuElements.add(new ButtonStatsRectIMG_Bonuses_Right(Game.lang
/* 1504 */                 .get("IncreaseGrowthRateCost") + "", "" + 
/* 1505 */                 CFG.getPrecision2((Game.getCiv(iActiveCivID)).advisorAdministration.IncreaseGrowthRateCost * 100.0F, 100) + "%", Images.populationUp, buttonX, buttonY + statsY, statW, statH, maxIconW));
/*      */ 
/*      */           
/* 1508 */           statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */         } 
/*      */ 
/*      */         
/* 1512 */         if ((Game.getCiv(iActiveCivID)).advisorAdministration.DevelopInfrastructureCost != 0.0F) {
/* 1513 */           menuElements.add(new ButtonStatsRectIMG_Bonuses_Right(Game.lang
/* 1514 */                 .get("DevelopInfrastructureCost") + "", "" + 
/* 1515 */                 CFG.getPrecision2((Game.getCiv(iActiveCivID)).advisorAdministration.DevelopInfrastructureCost * 100.0F, 100) + "%", Images.infrastructureUp, buttonX, buttonY + statsY, statW, statH, maxIconW));
/*      */ 
/*      */           
/* 1518 */           statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */         } 
/*      */         
/* 1521 */         if ((Game.getCiv(iActiveCivID)).advisorAdministration.ProductionEfficiency != 0.0F) {
/* 1522 */           menuElements.add(new ButtonStatsRectIMG_Bonuses_Right(Game.lang
/* 1523 */                 .get("ProductionEfficiency") + "", "+" + 
/* 1524 */                 CFG.getPrecision2((Game.getCiv(iActiveCivID)).advisorAdministration.ProductionEfficiency, 100) + "%", Images.goods, buttonX, buttonY + statsY, statW, statH, maxIconW));
/*      */ 
/*      */           
/* 1527 */           statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */         } 
/*      */         
/* 1530 */         if ((Game.getCiv(iActiveCivID)).advisorAdministration.Research != 0.0F) {
/* 1531 */           menuElements.add(new ButtonStatsRectIMG_Bonuses_Right(Game.lang
/* 1532 */                 .get("ResearchPerMonth") + "", "+" + 
/* 1533 */                 CFG.getPrecision2((Game.getCiv(iActiveCivID)).advisorAdministration.Research, 100), Game_Calendar.IMG_TECHNOLOGY, buttonX, buttonY + statsY, statW, statH, maxIconW));
/*      */ 
/*      */           
/* 1536 */           statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */         } 
/*      */         
/* 1539 */         if ((Game.getCiv(iActiveCivID)).advisorAdministration.MonthlyLegacy != 0.0F) {
/* 1540 */           menuElements.add(new ButtonStatsRectIMG_Bonuses_Right(Game.lang
/* 1541 */                 .get("MonthlyLegacy") + "", "+" + 
/* 1542 */                 CFG.getPrecision2((Game.getCiv(iActiveCivID)).advisorAdministration.MonthlyLegacy, 100), Images.legacy, buttonX, buttonY + statsY, statW, statH, maxIconW));
/*      */ 
/*      */           
/* 1545 */           statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */         } 
/*      */         
/* 1548 */         if ((Game.getCiv(iActiveCivID)).advisorAdministration.GeneralAttack != 0.0F) {
/* 1549 */           menuElements.add(new ButtonStatsRectIMG_Bonuses_Right(Game.lang
/* 1550 */                 .get("GeneralsAttack") + "", "+" + 
/* 1551 */                 CFG.getPrecision2((Game.getCiv(iActiveCivID)).advisorAdministration.GeneralAttack, 100), Images.attack, buttonX, buttonY + statsY, statW, statH, maxIconW));
/*      */ 
/*      */           
/* 1554 */           statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */         } 
/*      */         
/* 1557 */         if ((Game.getCiv(iActiveCivID)).advisorAdministration.GeneralDefense != 0.0F) {
/* 1558 */           menuElements.add(new ButtonStatsRectIMG_Bonuses_Right(Game.lang
/* 1559 */                 .get("GeneralsDefense") + "", "+" + 
/* 1560 */                 CFG.getPrecision2((Game.getCiv(iActiveCivID)).advisorAdministration.GeneralDefense, 100), Images.defense, buttonX, buttonY + statsY, statW, statH, maxIconW));
/*      */ 
/*      */           
/* 1563 */           statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */         } 
/*      */         
/* 1566 */         if ((Game.getCiv(iActiveCivID)).advisorAdministration.ArmyMaintenance != 0.0F) {
/* 1567 */           menuElements.add(new ButtonStatsRectIMG_Bonuses_Right(Game.lang
/* 1568 */                 .get("ArmyMaintenance") + "", "" + 
/* 1569 */                 CFG.getPrecision2((Game.getCiv(iActiveCivID)).advisorAdministration.ArmyMaintenance, 100) + "%", Images.armyMaintenance, buttonX, buttonY + statsY, statW, statH, maxIconW));
/*      */ 
/*      */           
/* 1572 */           statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */         } 
/*      */         
/* 1575 */         if ((Game.getCiv(iActiveCivID)).advisorAdministration.RecruitArmyCost != 0.0F) {
/* 1576 */           menuElements.add(new ButtonStatsRectIMG_Bonuses_Right(Game.lang
/* 1577 */                 .get("ArmyRecruitmentCost") + "", "" + 
/* 1578 */                 CFG.getPrecision2((Game.getCiv(iActiveCivID)).advisorAdministration.RecruitArmyCost, 100) + "%", Images.gold, buttonX, buttonY + statsY, statW, statH, maxIconW));
/*      */ 
/*      */           
/* 1581 */           statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */         } 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/* 1587 */         if ((Game.getCiv(iActiveCivID)).advisorAdministration.ConstructionTime != 0.0F) {
/* 1588 */           menuElements.add(new ButtonStatsRectIMG_Bonuses_Right(Game.lang
/* 1589 */                 .get("ConstructionTime") + "", "" + 
/* 1590 */                 CFG.getPrecision2((Game.getCiv(iActiveCivID)).advisorAdministration.ConstructionTime * 100.0F, 100) + "%", Images.buildTime, buttonX, buttonY + statsY, statW, statH, maxIconW));
/*      */ 
/*      */           
/* 1593 */           statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */         } 
/*      */         
/* 1596 */         if ((Game.getCiv(iActiveCivID)).advisorAdministration.IncreaseManpowerCost != 0.0F) {
/* 1597 */           menuElements.add(new ButtonStatsRectIMG_Bonuses_Right(Game.lang
/* 1598 */                 .get("IncreaseManpowerCost") + "", "" + 
/* 1599 */                 CFG.getPrecision2((Game.getCiv(iActiveCivID)).advisorAdministration.IncreaseManpowerCost, 100) + "%", Game_Calendar.IMG_MANPOWER, buttonX, buttonY + statsY, statW, statH, maxIconW));
/*      */ 
/*      */           
/* 1602 */           statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */         } 
/*      */         
/* 1605 */         if ((Game.getCiv(iActiveCivID)).advisorAdministration.RecruitmentTime != 0.0F) {
/* 1606 */           menuElements.add(new ButtonStatsRectIMG_Bonuses_Right(Game.lang
/* 1607 */                 .get("RecruitmentTime") + "", "" + 
/* 1608 */                 CFG.getPrecision2((Game.getCiv(iActiveCivID)).advisorAdministration.RecruitmentTime, 100) + "%", Game_Calendar.IMG_MANPOWER_TIME, buttonX, buttonY + statsY, statW, statH, maxIconW));
/*      */ 
/*      */           
/* 1611 */           statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */         } 
/*      */         
/* 1614 */         if ((Game.getCiv(iActiveCivID)).advisorAdministration.LoanInterest != 0.0F) {
/* 1615 */           menuElements.add(new ButtonStatsRectIMG_Bonuses_Right(Game.lang
/* 1616 */                 .get("LoanInterest") + "", "" + 
/* 1617 */                 CFG.getPrecision2((Game.getCiv(iActiveCivID)).advisorAdministration.LoanInterest, 100) + "%", Images.loan, buttonX, buttonY + statsY, statW, statH, maxIconW));
/*      */ 
/*      */           
/* 1620 */           statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */         } 
/*      */         
/* 1623 */         if ((Game.getCiv(iActiveCivID)).advisorAdministration.CoreCost != 0.0F) {
/* 1624 */           menuElements.add(new ButtonStatsRectIMG_Bonuses_Right(Game.lang
/* 1625 */                 .get("CoreConstruction") + "", "" + 
/* 1626 */                 CFG.getPrecision2((Game.getCiv(iActiveCivID)).advisorAdministration.CoreCost, 100) + "%", Images.core, buttonX, buttonY + statsY, statW, statH, maxIconW));
/*      */ 
/*      */           
/* 1629 */           statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */         } 
/*      */         
/* 1632 */         if ((Game.getCiv(iActiveCivID)).advisorAdministration.ReligionCost != 0.0F) {
/* 1633 */           menuElements.add(new ButtonStatsRectIMG_Bonuses_Right(Game.lang
/* 1634 */                 .get("ReligionConversionCost") + "", "" + 
/* 1635 */                 CFG.getPrecision2((Game.getCiv(iActiveCivID)).advisorAdministration.ReligionCost, 100) + "%", Images.religion, buttonX, buttonY + statsY, statW, statH, maxIconW));
/*      */ 
/*      */           
/* 1638 */           statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */         } 
/*      */         
/* 1641 */         if ((Game.getCiv(iActiveCivID)).advisorAdministration.IncomeProduction != 0.0F) {
/* 1642 */           menuElements.add(new ButtonStatsRectIMG_Bonuses_Right(Game.lang
/* 1643 */                 .get("IncomeProduction") + "", "+" + 
/* 1644 */                 CFG.getPrecision2((Game.getCiv(iActiveCivID)).advisorAdministration.IncomeProduction, 100) + "%", Images.goods, buttonX, buttonY + statsY, statW, statH, maxIconW));
/*      */ 
/*      */           
/* 1647 */           statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */         } 
/*      */         
/* 1650 */         if ((Game.getCiv(iActiveCivID)).advisorAdministration.MaxManpower != 0.0F) {
/* 1651 */           menuElements.add(new ButtonStatsRectIMG_Bonuses_Right(Game.lang
/* 1652 */                 .get("MaximumManpower") + "", "+" + 
/* 1653 */                 (int)(Game.getCiv(iActiveCivID)).advisorAdministration.MaxManpower, Game_Calendar.IMG_MANPOWER_UP, buttonX, buttonY + statsY, statW, statH, maxIconW));
/*      */ 
/*      */           
/* 1656 */           statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */         } 
/*      */         
/* 1659 */         if ((Game.getCiv(iActiveCivID)).advisorAdministration.UnitsAttack != 0.0F) {
/* 1660 */           menuElements.add(new ButtonStatsRectIMG_Bonuses_Right(Game.lang
/* 1661 */                 .get("UnitsAttack") + "", "+" + 
/* 1662 */                 CFG.getPrecision2((Game.getCiv(iActiveCivID)).advisorAdministration.UnitsAttack, 100), Images.attack, buttonX, buttonY + statsY, statW, statH, maxIconW));
/*      */ 
/*      */           
/* 1665 */           statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */         } 
/*      */         
/* 1668 */         if ((Game.getCiv(iActiveCivID)).advisorAdministration.UnitsDefense != 0.0F) {
/* 1669 */           menuElements.add(new ButtonStatsRectIMG_Bonuses_Right(Game.lang
/* 1670 */                 .get("UnitsDefense") + "", "+" + 
/* 1671 */                 CFG.getPrecision2((Game.getCiv(iActiveCivID)).advisorAdministration.UnitsDefense, 100), Images.defense, buttonX, buttonY + statsY, statW, statH, maxIconW));
/*      */ 
/*      */           
/* 1674 */           statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */         } 
/*      */         
/* 1677 */         if ((Game.getCiv(iActiveCivID)).advisorAdministration.RegimentsLimit != 0) {
/* 1678 */           menuElements.add(new ButtonStatsRectIMG_Bonuses_Right(Game.lang
/* 1679 */                 .get("RegimentsLimit") + "", "+" + 
/* 1680 */                 CFG.getPrecision2((Game.getCiv(iActiveCivID)).advisorAdministration.RegimentsLimit, 1), Images.regimentsLimit, buttonX, buttonY + statsY, statW, statH, maxIconW));
/*      */ 
/*      */           
/* 1683 */           statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */         } 
/*      */         
/* 1686 */         if ((Game.getCiv(iActiveCivID)).advisorAdministration.ImproveRelationsModifier != 0.0F) {
/* 1687 */           menuElements.add(new ButtonStatsRectIMG_Bonuses_Right(Game.lang
/* 1688 */                 .get("ImproveRelationsModifier") + "", "+" + 
/* 1689 */                 CFG.getPrecision2((Game.getCiv(iActiveCivID)).advisorAdministration.ImproveRelationsModifier, 100) + "%", Images.relations, buttonX, buttonY + statsY, statW, statH, maxIconW));
/*      */ 
/*      */           
/* 1692 */           statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */         } 
/*      */         
/* 1695 */         if ((Game.getCiv(iActiveCivID)).advisorAdministration.ArmyMovementSpeed != 0.0F) {
/* 1696 */           menuElements.add(new ButtonStatsRectIMG_Bonuses_Right(Game.lang
/* 1697 */                 .get("ArmyMovementSpeed") + "", "+" + 
/* 1698 */                 CFG.getPrecision2((Game.getCiv(iActiveCivID)).advisorAdministration.ArmyMovementSpeed, 100) + "%", Images.movementSpeed, buttonX, buttonY + statsY, statW, statH, maxIconW));
/*      */ 
/*      */           
/* 1701 */           statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */         } 
/*      */         
/* 1704 */         if ((Game.getCiv(iActiveCivID)).advisorAdministration.SiegeEffectiveness != 0.0F) {
/* 1705 */           menuElements.add(new ButtonStatsRectIMG_Bonuses_Right(Game.lang
/* 1706 */                 .get("SiegeEffectiveness") + "", "+" + 
/* 1707 */                 CFG.getPrecision2((Game.getCiv(iActiveCivID)).advisorAdministration.SiegeEffectiveness * 100.0F, 100) + "%", Images.siege, buttonX, buttonY + statsY, statW, statH, maxIconW));
/*      */ 
/*      */           
/* 1710 */           statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */         } 
/*      */         
/* 1713 */         buttonX = paddingLeft;
/*      */       } 
/*      */       
/* 1716 */       menuElements.add(new Text_StaticBG_ID_FlagCiv_SpecialEmpty(CFG.PADDING + Images.boxTitleBORDERWIDTH, buttonY - CFG.PADDING, menuWidth - (CFG.PADDING + Images.boxTitleBORDERWIDTH) * 2, ButtonAdvisor.getButtonHeight() + CFG.PADDING * 2));
/*      */       
/* 1718 */       buttonY += ButtonAdvisor.getButtonHeight() + CFG.PADDING * 2;
/*      */ 
/*      */       
/* 1721 */       menuElements.add(new Text_Title_v2_TextLR(Game.lang.get(GameValues.court.ADVISOR_NAME_ECONOMIC), CFG.BUTTON_WIDTH / 4, Images.boxTitleBORDERWIDTH, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 4, ((Game.getCiv(iActiveCivID)).advisorEconomy.sName != null) ? Game.lang.get("XYearsOld", Math.min(99, Game_Calendar.currentYear - (Game.getCiv(iActiveCivID)).advisorEconomy.iYearOfBirth)) : ""));
/* 1722 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING * 2;
/* 1723 */       buttonX = paddingLeft;
/*      */       
/* 1725 */       if ((Game.getCiv(iActiveCivID)).advisorEconomy.sName == null) {
/* 1726 */         menuElements.add(new ButtonAdvisor_No(buttonX, buttonY)
/*      */             {
/*      */               public void actionElement() {
/* 1729 */                 if (InGame_Court.iActiveCivID == Game.player.iCivID) {
/* 1730 */                   if (Game.menuManager.getVisibleInGame_AdvisorRecruit() && InGame_AdvisorRecruit.iActiveAdvisorTypeID == 1) {
/* 1731 */                     Game.menuManager.setVisibleInGame_AdvisorRecruit(false);
/*      */                   } else {
/*      */                     
/* 1734 */                     InGame_AdvisorRecruit.iActiveAdvisorTypeID = 1;
/* 1735 */                     Game.menuManager.rebuildInGame_AdvisorRecruit();
/*      */                   } 
/*      */                 }
/*      */               }
/*      */             });
/* 1740 */         buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*      */         
/* 1742 */         menuElements.add(new Text_StaticBG(Game.lang.get("NoAdvisor"), CFG.FONT_REGULAR_SMALL, -1, buttonX, buttonY, tWidth, ButtonAdvisor.getButtonHeight())
/*      */             {
/*      */               public void actionElement() {
/* 1745 */                 if (InGame_Court.iActiveCivID == Game.player.iCivID) {
/* 1746 */                   if (Game.menuManager.getVisibleInGame_AdvisorRecruit() && InGame_AdvisorRecruit.iActiveAdvisorTypeID == 1) {
/* 1747 */                     Game.menuManager.setVisibleInGame_AdvisorRecruit(false);
/*      */                   } else {
/*      */                     
/* 1750 */                     InGame_AdvisorRecruit.iActiveAdvisorTypeID = 1;
/* 1751 */                     Game.menuManager.rebuildInGame_AdvisorRecruit();
/*      */                   } 
/*      */                 }
/*      */               }
/*      */ 
/*      */               
/*      */               public void buildElementHover() {
/* 1758 */                 List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 1759 */                 List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */                 
/* 1761 */                 if (InGame_Court.iActiveCivID == Game.player.iCivID) {
/* 1762 */                   nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("NoAdvisor"), CFG.FONT_BOLD));
/* 1763 */                   nData.add(new MenuElement_HoverElement_Type_FlagTitle(InGame_Court.iActiveCivID, CFG.PADDING, 0));
/* 1764 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 1765 */                   nData.clear();
/*      */                   
/* 1767 */                   nData.add(new MenuElement_HoverElement_Type_Empty());
/* 1768 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 1769 */                   nData.clear();
/*      */                   
/* 1771 */                   nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("ClickToHireAnAdvisor"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 1772 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 1773 */                   nData.clear();
/*      */                   
/* 1775 */                   this.menuElementHover = new MenuElement_Hover(nElements, true);
/*      */                 } else {
/*      */                   
/* 1778 */                   nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("NoAdvisor"), CFG.FONT_BOLD));
/* 1779 */                   nData.add(new MenuElement_HoverElement_Type_FlagTitle(InGame_Court.iActiveCivID, CFG.PADDING, 0));
/* 1780 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 1781 */                   nData.clear();
/*      */                   
/* 1783 */                   this.menuElementHover = new MenuElement_Hover(nElements);
/*      */                 } 
/*      */               }
/*      */             });
/*      */       } else {
/*      */         
/* 1789 */         menuElements.add(new ButtonAdvisor(buttonX, buttonY, (Game.getCiv(iActiveCivID)).advisorEconomy.sName, (Game.getCiv(iActiveCivID)).advisorEconomy.imageID, iActiveCivID, -1, 1, (Game.getCiv(iActiveCivID)).advisorEconomy.sIMG)
/*      */             {
/*      */               public void actionElement() {
/* 1792 */                 if (InGame_Court.iActiveCivID == Game.player.iCivID) {
/* 1793 */                   if (Game.menuManager.getVisibleInGame_AdvisorRecruit() && InGame_AdvisorRecruit.iActiveAdvisorTypeID == 1) {
/* 1794 */                     Game.menuManager.setVisibleInGame_AdvisorRecruit(false);
/*      */                   } else {
/*      */                     
/* 1797 */                     InGame_AdvisorRecruit.iActiveAdvisorTypeID = 1;
/* 1798 */                     Game.menuManager.rebuildInGame_AdvisorRecruit();
/*      */                   } 
/*      */                 }
/*      */               }
/*      */ 
/*      */               
/*      */               public void actionElementPPM() {
/* 1805 */                 if (InGame_Court.iActiveCivID == Game.player.iCivID) {
/* 1806 */                   InGame_Court.FIRE_ID = 1;
/* 1807 */                   Dialog.setDialogType(Dialog.DialogType.FIRE_ADVISOR);
/*      */                 } 
/*      */               }
/*      */             });
/*      */         
/* 1812 */         buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*      */         
/* 1814 */         int statsY = 0;
/* 1815 */         int statW = menuWidth - buttonX - paddingLeft;
/* 1816 */         int statH = (ButtonAdvisor.getButtonHeight() - CFG.PADDING * 2) / 3;
/*      */ 
/*      */         
/* 1819 */         menuElements.add(new Text_StaticBG_Advisor_Skill(Game.lang.get("Skill") + ": " + (Game.getCiv(iActiveCivID)).advisorEconomy.iLevel + " / " + AdvisorManager.getAdvisorMaxLevel(iActiveCivID), buttonX, buttonY, CFG.PADDING, statH)
/*      */             {
/*      */               public void actionElement() {
/* 1822 */                 if (InGame_Court.iActiveCivID == Game.player.iCivID && (Game.getCiv(InGame_Court.iActiveCivID)).advisorEconomy.iLevel < AdvisorManager.getAdvisorMaxLevel(InGame_Court.iActiveCivID)) {
/* 1823 */                   if ((Game.getCiv(InGame_Court.iActiveCivID)).fGold < AdvisorManager.getAdvisorPromoteCost(InGame_Court.iActiveCivID, (Game.getCiv(InGame_Court.iActiveCivID)).advisorEconomy.iLevel)) {
/* 1824 */                     Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientGold") + ": ", CFG.getPrecision2(AdvisorManager.getAdvisorPromoteCost(InGame_Court.iActiveCivID, (Game.getCiv(InGame_Court.iActiveCivID)).advisorEconomy.iLevel), 100), Images.gold);
/*      */                   }
/* 1826 */                   else if ((Game.getCiv(InGame_Court.iActiveCivID)).fLegacy < AdvisorManager.getAdvisorPromoteCostLegacy(InGame_Court.iActiveCivID, (Game.getCiv(InGame_Court.iActiveCivID)).advisorEconomy.iLevel)) {
/* 1827 */                     Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientLegacy") + ": ", CFG.getPrecision2(AdvisorManager.getAdvisorPromoteCostLegacy(InGame_Court.iActiveCivID, (Game.getCiv(InGame_Court.iActiveCivID)).advisorEconomy.iLevel), 100), Images.legacy);
/*      */                   } 
/*      */ 
/*      */                   
/* 1831 */                   if (AdvisorManager.promoteAdvisor(Game.player.iCivID, 1, false)) {
/* 1832 */                     InGame_Info.iCivID = Game.player.iCivID;
/* 1833 */                     InGame_Info.iCivID2 = 0;
/*      */                     
/* 1835 */                     Game.menuManager.rebuildInGame_Info((Game.getCiv(InGame_Court.iActiveCivID)).advisorEconomy.sName, Game.lang.get("AdvisorSkills") + ": " + (Game.getCiv(InGame_Court.iActiveCivID)).advisorEconomy.iLevel + " / " + AdvisorManager.getAdvisorMaxLevel(InGame_Court.iActiveCivID));
/* 1836 */                     InGame_Info.imgID = Images.infoCrown;
/*      */                     
/* 1838 */                     SteamAchievementsManager.unlockAchievement(SteamAchievementsManager.PROMOTE_ADVISOR);
/*      */                   } 
/*      */                   
/* 1841 */                   Game.menuManager.rebuildInGame_CourtSavePos();
/*      */                 } 
/*      */               }
/*      */ 
/*      */               
/*      */               public void buildElementHover() {
/* 1847 */                 List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 1848 */                 List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */                 
/* 1850 */                 nData.add(new MenuElement_HoverElement_Type_TextTitle_BG_Center((Game.getCiv(InGame_Court.iActiveCivID)).advisorEconomy.sName, CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 1851 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 1852 */                 nData.clear();
/*      */                 
/* 1854 */                 nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("AdvisorSkillLevel") + ": ", "" + (Game.getCiv(InGame_Court.iActiveCivID)).advisorEconomy.iLevel + " / " + AdvisorManager.getAdvisorMaxLevel(InGame_Court.iActiveCivID), Images.skill, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 1855 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 1856 */                 nData.clear();
/*      */                 
/* 1858 */                 if (InGame_Court.iActiveCivID == Game.player.iCivID && (Game.getCiv(InGame_Court.iActiveCivID)).advisorEconomy.iLevel < AdvisorManager.getAdvisorMaxLevel(InGame_Court.iActiveCivID)) {
/* 1859 */                   nData.add(new MenuElement_HoverElement_Type_Empty());
/* 1860 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 1861 */                   nData.clear();
/*      */                   
/* 1863 */                   nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("PromoteAdvisor"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 1864 */                   nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.skill, CFG.PADDING, 0));
/* 1865 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 1866 */                   nData.clear();
/*      */                   
/* 1868 */                   nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("AdvisorSkills") + ": ", CFG.FONT_REGULAR_SMALL));
/* 1869 */                   nData.add(new MenuElement_HoverElement_Type_Text("+" + CFG.getPrecision2(GameValues.advisors.ADVISOR_BONUSES_UPGRADE_PER_LEVEL * 100.0F, 100) + "%", CFG.FONT_BOLD_SMALL, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 1870 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 1871 */                   nData.clear();
/*      */                   
/* 1873 */                   nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Cost") + ": ", CFG.FONT_REGULAR_SMALL));
/* 1874 */                   nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(AdvisorManager.getAdvisorPromoteCost(InGame_Court.iActiveCivID, (Game.getCiv(InGame_Court.iActiveCivID)).advisorEconomy.iLevel), 100), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 1875 */                   nData.add(new MenuElement_HoverElement_Type_Image(Images.gold, CFG.PADDING, 0));
/* 1876 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 1877 */                   nData.clear();
/*      */                   
/* 1879 */                   nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("LegacyPoints") + ": ", CFG.FONT_REGULAR_SMALL));
/* 1880 */                   nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(AdvisorManager.getAdvisorPromoteCostLegacy(InGame_Court.iActiveCivID, (Game.getCiv(InGame_Court.iActiveCivID)).advisorEconomy.iLevel), 100), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 1881 */                   nData.add(new MenuElement_HoverElement_Type_Image(Images.legacy, CFG.PADDING, 0));
/* 1882 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 1883 */                   nData.clear();
/*      */                 } 
/*      */                 
/* 1886 */                 this.menuElementHover = new MenuElement_Hover(nElements);
/*      */               }
/*      */             });
/* 1889 */         ((MenuElement)menuElements.get(menuElements.size() - 1)).setPosX(menuWidth - paddingLeft - ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth());
/*      */         
/* 1891 */         menuElements.add(new Text_StaticBG_Advisor((Game.getCiv(iActiveCivID)).advisorEconomy.sName, buttonX, buttonY, ((MenuElement)menuElements.get(menuElements.size() - 1)).getPosX() - buttonX - CFG.PADDING, statH)
/*      */             {
/*      */               public String getTextToDraw() {
/*      */                 try {
/* 1895 */                   if (Keyboard.keyboardActionType == Keyboard.KeyboardActionType.INGAME_ADVISOR_ECONOMIC_NAME) {
/* 1896 */                     if (!getText().equals((Game.getCiv(InGame_Court.iActiveCivID)).advisorEconomy.sName)) {
/* 1897 */                       setText((Game.getCiv(InGame_Court.iActiveCivID)).advisorEconomy.sName);
/*      */                     }
/*      */                     
/* 1900 */                     return (Game.getCiv(InGame_Court.iActiveCivID)).advisorEconomy.sName + ((Keyboard.keyboardActionType == Keyboard.KeyboardActionType.INGAME_ADVISOR_ECONOMIC_NAME) ? Keyboard.getKeyboardVerticalLine() : "");
/*      */                   } 
/* 1902 */                 } catch (Exception exception) {}
/*      */ 
/*      */ 
/*      */                 
/* 1906 */                 return super.getTextToDraw();
/*      */               }
/*      */ 
/*      */               
/*      */               public void actionElement() {
/* 1911 */                 if (Keyboard.keyboardMode && Keyboard.keyboardActionType == Keyboard.KeyboardActionType.INGAME_ADVISOR_ECONOMIC_NAME) {
/* 1912 */                   Game.keyboard.hideKeyboard();
/*      */                 } else {
/* 1914 */                   Game.keyboard.showKeyboard(Keyboard.KeyboardActionType.INGAME_ADVISOR_ECONOMIC_NAME, (Game.getCiv(InGame_Court.iActiveCivID)).advisorEconomy.sName);
/*      */                 } 
/*      */               }
/*      */ 
/*      */               
/*      */               public void buildElementHover() {
/* 1920 */                 List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 1921 */                 List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */                 
/* 1923 */                 nData.add(new MenuElement_HoverElement_Type_TextTitle_BG_Center((Game.getCiv(InGame_Court.iActiveCivID)).advisorEconomy.sName, CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 1924 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 1925 */                 nData.clear();
/*      */                 
/* 1927 */                 nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("AdvisorSkillLevel") + ": ", "" + (Game.getCiv(InGame_Court.iActiveCivID)).advisorEconomy.iLevel + " / " + AdvisorManager.getAdvisorMaxLevel(InGame_Court.iActiveCivID), Images.skill, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 1928 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 1929 */                 nData.clear();
/*      */                 
/* 1931 */                 this.menuElementHover = new MenuElement_Hover(nElements);
/*      */               }
/*      */             });
/*      */         
/* 1935 */         statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */ 
/*      */         
/* 1938 */         if ((Game.getCiv(iActiveCivID)).advisorEconomy.TaxEfficiency != 0.0F) {
/* 1939 */           menuElements.add(new ButtonStatsRectIMG_Bonuses_Right(Game.lang
/* 1940 */                 .get("TaxEfficiency") + "", "+" + 
/* 1941 */                 CFG.getPrecision2((Game.getCiv(iActiveCivID)).advisorEconomy.TaxEfficiency, 100) + "%", Images.tax, buttonX, buttonY + statsY, statW, statH, maxIconW));
/*      */ 
/*      */           
/* 1944 */           statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */         } 
/*      */         
/* 1947 */         if ((Game.getCiv(iActiveCivID)).advisorEconomy.ProvinceMaintenance != 0.0F) {
/* 1948 */           menuElements.add(new ButtonStatsRectIMG_Bonuses_Right(Game.lang
/* 1949 */                 .get("ProvinceMaintenance") + "", "" + 
/* 1950 */                 CFG.getPrecision2((Game.getCiv(iActiveCivID)).advisorEconomy.ProvinceMaintenance, 100) + "%", Images.gold, buttonX, buttonY + statsY, statW, statH, maxIconW));
/*      */ 
/*      */           
/* 1953 */           statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */         } 
/*      */         
/* 1956 */         if ((Game.getCiv(iActiveCivID)).advisorEconomy.GrowthRate != 0.0F) {
/* 1957 */           menuElements.add(new ButtonStatsRectIMG_Bonuses_Right(Game.lang
/* 1958 */                 .get("GrowthRate") + "", "+" + 
/* 1959 */                 CFG.getPrecision2((Game.getCiv(iActiveCivID)).advisorEconomy.GrowthRate, 100) + "%", Images.populationGrowth, buttonX, buttonY + statsY, statW, statH, maxIconW));
/*      */ 
/*      */           
/* 1962 */           statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */         } 
/*      */         
/* 1965 */         if ((Game.getCiv(iActiveCivID)).advisorEconomy.ConstructionCost != 0.0F) {
/* 1966 */           menuElements.add(new ButtonStatsRectIMG_Bonuses_Right(Game.lang
/* 1967 */                 .get("ConstructionCost") + "", "" + 
/* 1968 */                 CFG.getPrecision2((Game.getCiv(iActiveCivID)).advisorEconomy.ConstructionCost * 100.0F, 100) + "%", Images.construction, buttonX, buttonY + statsY, statW, statH, maxIconW));
/*      */ 
/*      */           
/* 1971 */           statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */         } 
/*      */         
/* 1974 */         if ((Game.getCiv(iActiveCivID)).advisorEconomy.AdministrationBuildingsCost != 0.0F) {
/* 1975 */           menuElements.add(new ButtonStatsRectIMG_Bonuses_Right(Game.lang
/* 1976 */                 .get("AdministrationBuildingsCost") + "", "" + 
/* 1977 */                 CFG.getPrecision2((Game.getCiv(iActiveCivID)).advisorEconomy.AdministrationBuildingsCost * 100.0F, 100) + "%", Images.construction, buttonX, buttonY + statsY, statW, statH, maxIconW));
/*      */ 
/*      */           
/* 1980 */           statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */         } 
/*      */         
/* 1983 */         if ((Game.getCiv(iActiveCivID)).advisorEconomy.EconomyBuildingsCost != 0.0F) {
/* 1984 */           menuElements.add(new ButtonStatsRectIMG_Bonuses_Right(Game.lang
/* 1985 */                 .get("EconomyBuildingsCost") + "", "" + 
/* 1986 */                 CFG.getPrecision2((Game.getCiv(iActiveCivID)).advisorEconomy.EconomyBuildingsCost * 100.0F, 100) + "%", Images.construction, buttonX, buttonY + statsY, statW, statH, maxIconW));
/*      */ 
/*      */           
/* 1989 */           statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */         } 
/* 1991 */         if ((Game.getCiv(iActiveCivID)).advisorEconomy.MilitaryBuildingsCost != 0.0F) {
/* 1992 */           menuElements.add(new ButtonStatsRectIMG_Bonuses_Right(Game.lang
/* 1993 */                 .get("MilitaryBuildingsCost") + "", "" + 
/* 1994 */                 CFG.getPrecision2((Game.getCiv(iActiveCivID)).advisorEconomy.MilitaryBuildingsCost * 100.0F, 100) + "%", Images.construction, buttonX, buttonY + statsY, statW, statH, maxIconW));
/*      */ 
/*      */           
/* 1997 */           statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */         } 
/*      */         
/* 2000 */         if ((Game.getCiv(iActiveCivID)).advisorEconomy.InvestInEconomyCost != 0.0F) {
/* 2001 */           menuElements.add(new ButtonStatsRectIMG_Bonuses_Right(Game.lang
/* 2002 */                 .get("InvestInEconomyCost") + "", "" + 
/* 2003 */                 CFG.getPrecision2((Game.getCiv(iActiveCivID)).advisorEconomy.InvestInEconomyCost * 100.0F, 100) + "%", Game_Calendar.IMG_ECONOMY_UP, buttonX, buttonY + statsY, statW, statH, maxIconW));
/*      */ 
/*      */           
/* 2006 */           statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */         } 
/*      */         
/* 2009 */         if ((Game.getCiv(iActiveCivID)).advisorEconomy.IncreaseTaxEfficiencyCost != 0.0F) {
/* 2010 */           menuElements.add(new ButtonStatsRectIMG_Bonuses_Right(Game.lang
/* 2011 */                 .get("IncreaseTaxEfficiencyCost") + "", "" + 
/* 2012 */                 CFG.getPrecision2((Game.getCiv(iActiveCivID)).advisorEconomy.IncreaseTaxEfficiencyCost * 100.0F, 100) + "%", Images.taxUp, buttonX, buttonY + statsY, statW, statH, maxIconW));
/*      */ 
/*      */           
/* 2015 */           statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */         } 
/*      */ 
/*      */         
/* 2019 */         if ((Game.getCiv(iActiveCivID)).advisorEconomy.IncreaseGrowthRateCost != 0.0F) {
/* 2020 */           menuElements.add(new ButtonStatsRectIMG_Bonuses_Right(Game.lang
/* 2021 */                 .get("IncreaseGrowthRateCost") + "", "" + 
/* 2022 */                 CFG.getPrecision2((Game.getCiv(iActiveCivID)).advisorEconomy.IncreaseGrowthRateCost * 100.0F, 100) + "%", Images.populationUp, buttonX, buttonY + statsY, statW, statH, maxIconW));
/*      */ 
/*      */           
/* 2025 */           statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */         } 
/*      */         
/* 2028 */         if ((Game.getCiv(iActiveCivID)).advisorEconomy.DevelopInfrastructureCost != 0.0F) {
/* 2029 */           menuElements.add(new ButtonStatsRectIMG_Bonuses_Right(Game.lang
/* 2030 */                 .get("DevelopInfrastructureCost") + "", "" + 
/* 2031 */                 CFG.getPrecision2((Game.getCiv(iActiveCivID)).advisorEconomy.DevelopInfrastructureCost * 100.0F, 100) + "%", Images.infrastructureUp, buttonX, buttonY + statsY, statW, statH, maxIconW));
/*      */ 
/*      */           
/* 2034 */           statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */         } 
/*      */ 
/*      */         
/* 2038 */         if ((Game.getCiv(iActiveCivID)).advisorEconomy.ProductionEfficiency != 0.0F) {
/* 2039 */           menuElements.add(new ButtonStatsRectIMG_Bonuses_Right(Game.lang
/* 2040 */                 .get("ProductionEfficiency") + "", "+" + 
/* 2041 */                 CFG.getPrecision2((Game.getCiv(iActiveCivID)).advisorEconomy.ProductionEfficiency, 100) + "%", Images.goods, buttonX, buttonY + statsY, statW, statH, maxIconW));
/*      */ 
/*      */           
/* 2044 */           statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */         } 
/*      */         
/* 2047 */         if ((Game.getCiv(iActiveCivID)).advisorEconomy.Research != 0.0F) {
/* 2048 */           menuElements.add(new ButtonStatsRectIMG_Bonuses_Right(Game.lang
/* 2049 */                 .get("ResearchPerMonth") + "", "+" + 
/* 2050 */                 CFG.getPrecision2((Game.getCiv(iActiveCivID)).advisorEconomy.Research, 100), Game_Calendar.IMG_TECHNOLOGY, buttonX, buttonY + statsY, statW, statH, maxIconW));
/*      */ 
/*      */           
/* 2053 */           statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */         } 
/*      */         
/* 2056 */         if ((Game.getCiv(iActiveCivID)).advisorEconomy.MonthlyLegacy != 0.0F) {
/* 2057 */           menuElements.add(new ButtonStatsRectIMG_Bonuses_Right(Game.lang
/* 2058 */                 .get("MonthlyLegacy") + "", "+" + 
/* 2059 */                 CFG.getPrecision2((Game.getCiv(iActiveCivID)).advisorEconomy.MonthlyLegacy, 100), Images.legacy, buttonX, buttonY + statsY, statW, statH, maxIconW));
/*      */ 
/*      */           
/* 2062 */           statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */         } 
/*      */         
/* 2065 */         if ((Game.getCiv(iActiveCivID)).advisorEconomy.GeneralAttack != 0.0F) {
/* 2066 */           menuElements.add(new ButtonStatsRectIMG_Bonuses_Right(Game.lang
/* 2067 */                 .get("GeneralsAttack") + "", "+" + 
/* 2068 */                 CFG.getPrecision2((Game.getCiv(iActiveCivID)).advisorEconomy.GeneralAttack, 100), Images.attack, buttonX, buttonY + statsY, statW, statH, maxIconW));
/*      */ 
/*      */           
/* 2071 */           statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */         } 
/*      */         
/* 2074 */         if ((Game.getCiv(iActiveCivID)).advisorEconomy.GeneralDefense != 0.0F) {
/* 2075 */           menuElements.add(new ButtonStatsRectIMG_Bonuses_Right(Game.lang
/* 2076 */                 .get("GeneralsDefense") + "", "+" + 
/* 2077 */                 CFG.getPrecision2((Game.getCiv(iActiveCivID)).advisorEconomy.GeneralDefense, 100), Images.defense, buttonX, buttonY + statsY, statW, statH, maxIconW));
/*      */ 
/*      */           
/* 2080 */           statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */         } 
/*      */         
/* 2083 */         if ((Game.getCiv(iActiveCivID)).advisorEconomy.ArmyMaintenance != 0.0F) {
/* 2084 */           menuElements.add(new ButtonStatsRectIMG_Bonuses_Right(Game.lang
/* 2085 */                 .get("ArmyMaintenance") + "", "" + 
/* 2086 */                 CFG.getPrecision2((Game.getCiv(iActiveCivID)).advisorEconomy.ArmyMaintenance, 100) + "%", Images.armyMaintenance, buttonX, buttonY + statsY, statW, statH, maxIconW));
/*      */ 
/*      */           
/* 2089 */           statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */         } 
/*      */         
/* 2092 */         if ((Game.getCiv(iActiveCivID)).advisorEconomy.RecruitArmyCost != 0.0F) {
/* 2093 */           menuElements.add(new ButtonStatsRectIMG_Bonuses_Right(Game.lang
/* 2094 */                 .get("ArmyRecruitmentCost") + "", "" + 
/* 2095 */                 CFG.getPrecision2((Game.getCiv(iActiveCivID)).advisorEconomy.RecruitArmyCost, 100) + "%", Images.gold, buttonX, buttonY + statsY, statW, statH, maxIconW));
/*      */ 
/*      */           
/* 2098 */           statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */         } 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/* 2104 */         if ((Game.getCiv(iActiveCivID)).advisorEconomy.ConstructionTime != 0.0F) {
/* 2105 */           menuElements.add(new ButtonStatsRectIMG_Bonuses_Right(Game.lang
/* 2106 */                 .get("ConstructionTime") + "", "" + 
/* 2107 */                 CFG.getPrecision2((Game.getCiv(iActiveCivID)).advisorEconomy.ConstructionTime * 100.0F, 100) + "%", Images.buildTime, buttonX, buttonY + statsY, statW, statH, maxIconW));
/*      */ 
/*      */           
/* 2110 */           statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */         } 
/*      */         
/* 2113 */         if ((Game.getCiv(iActiveCivID)).advisorEconomy.IncreaseManpowerCost != 0.0F) {
/* 2114 */           menuElements.add(new ButtonStatsRectIMG_Bonuses_Right(Game.lang
/* 2115 */                 .get("IncreaseManpowerCost") + "", "" + 
/* 2116 */                 CFG.getPrecision2((Game.getCiv(iActiveCivID)).advisorEconomy.IncreaseManpowerCost, 100) + "%", Game_Calendar.IMG_MANPOWER_UP, buttonX, buttonY + statsY, statW, statH, maxIconW));
/*      */ 
/*      */           
/* 2119 */           statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */         } 
/*      */         
/* 2122 */         if ((Game.getCiv(iActiveCivID)).advisorEconomy.RecruitmentTime != 0.0F) {
/* 2123 */           menuElements.add(new ButtonStatsRectIMG_Bonuses_Right(Game.lang
/* 2124 */                 .get("RecruitmentTime") + "", "" + 
/* 2125 */                 CFG.getPrecision2((Game.getCiv(iActiveCivID)).advisorEconomy.RecruitmentTime, 100) + "%", Images.time, buttonX, buttonY + statsY, statW, statH, maxIconW));
/*      */ 
/*      */           
/* 2128 */           statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */         } 
/*      */         
/* 2131 */         if ((Game.getCiv(iActiveCivID)).advisorEconomy.LoanInterest != 0.0F) {
/* 2132 */           menuElements.add(new ButtonStatsRectIMG_Bonuses_Right(Game.lang
/* 2133 */                 .get("LoanInterest") + "", "" + 
/* 2134 */                 CFG.getPrecision2((Game.getCiv(iActiveCivID)).advisorEconomy.LoanInterest, 100) + "%", Images.loan, buttonX, buttonY + statsY, statW, statH, maxIconW));
/*      */ 
/*      */           
/* 2137 */           statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */         } 
/*      */         
/* 2140 */         if ((Game.getCiv(iActiveCivID)).advisorEconomy.CoreCost != 0.0F) {
/* 2141 */           menuElements.add(new ButtonStatsRectIMG_Bonuses_Right(Game.lang
/* 2142 */                 .get("CoreConstruction") + "", "" + 
/* 2143 */                 CFG.getPrecision2((Game.getCiv(iActiveCivID)).advisorEconomy.CoreCost, 100) + "%", Images.core, buttonX, buttonY + statsY, statW, statH, maxIconW));
/*      */ 
/*      */           
/* 2146 */           statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */         } 
/*      */         
/* 2149 */         if ((Game.getCiv(iActiveCivID)).advisorEconomy.ReligionCost != 0.0F) {
/* 2150 */           menuElements.add(new ButtonStatsRectIMG_Bonuses_Right(Game.lang
/* 2151 */                 .get("ReligionConversionCost") + "", "" + 
/* 2152 */                 CFG.getPrecision2((Game.getCiv(iActiveCivID)).advisorEconomy.ReligionCost, 100) + "%", Images.religion, buttonX, buttonY + statsY, statW, statH, maxIconW));
/*      */ 
/*      */           
/* 2155 */           statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */         } 
/*      */         
/* 2158 */         if ((Game.getCiv(iActiveCivID)).advisorEconomy.IncomeProduction != 0.0F) {
/* 2159 */           menuElements.add(new ButtonStatsRectIMG_Bonuses_Right(Game.lang
/* 2160 */                 .get("IncomeProduction") + "", "+" + 
/* 2161 */                 CFG.getPrecision2((Game.getCiv(iActiveCivID)).advisorEconomy.IncomeProduction, 100) + "%", Images.goods, buttonX, buttonY + statsY, statW, statH, maxIconW));
/*      */ 
/*      */           
/* 2164 */           statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */         } 
/*      */         
/* 2167 */         if ((Game.getCiv(iActiveCivID)).advisorEconomy.MaxManpower != 0.0F) {
/* 2168 */           menuElements.add(new ButtonStatsRectIMG_Bonuses_Right(Game.lang
/* 2169 */                 .get("MaximumManpower") + "", "+" + 
/* 2170 */                 (int)(Game.getCiv(iActiveCivID)).advisorEconomy.MaxManpower, Game_Calendar.IMG_MANPOWER_UP, buttonX, buttonY + statsY, statW, statH, maxIconW));
/*      */ 
/*      */           
/* 2173 */           statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */         } 
/*      */         
/* 2176 */         if ((Game.getCiv(iActiveCivID)).advisorEconomy.UnitsAttack != 0.0F) {
/* 2177 */           menuElements.add(new ButtonStatsRectIMG_Bonuses_Right(Game.lang
/* 2178 */                 .get("UnitsAttack") + "", "+" + 
/* 2179 */                 CFG.getPrecision2((Game.getCiv(iActiveCivID)).advisorEconomy.UnitsAttack, 100), Images.attack, buttonX, buttonY + statsY, statW, statH, maxIconW));
/*      */ 
/*      */           
/* 2182 */           statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */         } 
/*      */         
/* 2185 */         if ((Game.getCiv(iActiveCivID)).advisorEconomy.UnitsDefense != 0.0F) {
/* 2186 */           menuElements.add(new ButtonStatsRectIMG_Bonuses_Right(Game.lang
/* 2187 */                 .get("UnitsDefense") + "", "+" + 
/* 2188 */                 CFG.getPrecision2((Game.getCiv(iActiveCivID)).advisorEconomy.UnitsDefense, 100), Images.defense, buttonX, buttonY + statsY, statW, statH, maxIconW));
/*      */ 
/*      */           
/* 2191 */           statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */         } 
/*      */         
/* 2194 */         if ((Game.getCiv(iActiveCivID)).advisorEconomy.RegimentsLimit != 0) {
/* 2195 */           menuElements.add(new ButtonStatsRectIMG_Bonuses_Right(Game.lang
/* 2196 */                 .get("RegimentsLimit") + "", "+" + 
/* 2197 */                 CFG.getPrecision2((Game.getCiv(iActiveCivID)).advisorEconomy.RegimentsLimit, 1), Images.regimentsLimit, buttonX, buttonY + statsY, statW, statH, maxIconW));
/*      */ 
/*      */           
/* 2200 */           statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */         } 
/*      */         
/* 2203 */         if ((Game.getCiv(iActiveCivID)).advisorEconomy.ImproveRelationsModifier != 0.0F) {
/* 2204 */           menuElements.add(new ButtonStatsRectIMG_Bonuses_Right(Game.lang
/* 2205 */                 .get("ImproveRelationsModifier") + "", "+" + 
/* 2206 */                 CFG.getPrecision2((Game.getCiv(iActiveCivID)).advisorEconomy.ImproveRelationsModifier, 100) + "%", Images.relations, buttonX, buttonY + statsY, statW, statH, maxIconW));
/*      */ 
/*      */           
/* 2209 */           statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */         } 
/*      */         
/* 2212 */         if ((Game.getCiv(iActiveCivID)).advisorEconomy.ArmyMovementSpeed != 0.0F) {
/* 2213 */           menuElements.add(new ButtonStatsRectIMG_Bonuses_Right(Game.lang
/* 2214 */                 .get("ArmyMovementSpeed") + "", "+" + 
/* 2215 */                 CFG.getPrecision2((Game.getCiv(iActiveCivID)).advisorEconomy.ArmyMovementSpeed, 100) + "%", Images.movementSpeed, buttonX, buttonY + statsY, statW, statH, maxIconW));
/*      */ 
/*      */           
/* 2218 */           statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */         } 
/*      */         
/* 2221 */         if ((Game.getCiv(iActiveCivID)).advisorEconomy.SiegeEffectiveness != 0.0F) {
/* 2222 */           menuElements.add(new ButtonStatsRectIMG_Bonuses_Right(Game.lang
/* 2223 */                 .get("SiegeEffectiveness") + "", "+" + 
/* 2224 */                 CFG.getPrecision2((Game.getCiv(iActiveCivID)).advisorEconomy.SiegeEffectiveness * 100.0F, 100) + "%", Images.siege, buttonX, buttonY + statsY, statW, statH, maxIconW));
/*      */ 
/*      */           
/* 2227 */           statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */         } 
/*      */         
/* 2230 */         buttonX = paddingLeft;
/*      */       } 
/*      */       
/* 2233 */       menuElements.add(new Text_StaticBG_ID_FlagCiv_SpecialEmpty(CFG.PADDING + Images.boxTitleBORDERWIDTH, buttonY - CFG.PADDING, menuWidth - (CFG.PADDING + Images.boxTitleBORDERWIDTH) * 2, ButtonAdvisor.getButtonHeight() + CFG.PADDING * 2));
/*      */       
/* 2235 */       buttonY += ButtonAdvisor.getButtonHeight() + CFG.PADDING * 2;
/*      */ 
/*      */ 
/*      */       
/* 2239 */       menuElements.add(new Text_Title_v2_TextLR(Game.lang.get(GameValues.court.ADVISOR_NAME_INNOVATION), CFG.BUTTON_WIDTH / 4, Images.boxTitleBORDERWIDTH, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 4, ((Game.getCiv(iActiveCivID)).advisorTechnology.sName != null) ? Game.lang.get("XYearsOld", Math.min(99, Game_Calendar.currentYear - (Game.getCiv(iActiveCivID)).advisorTechnology.iYearOfBirth)) : ""));
/* 2240 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING * 2;
/* 2241 */       buttonX = paddingLeft;
/*      */       
/* 2243 */       if ((Game.getCiv(iActiveCivID)).advisorTechnology.sName == null) {
/* 2244 */         menuElements.add(new ButtonAdvisor_No(buttonX, buttonY)
/*      */             {
/*      */               public void actionElement() {
/* 2247 */                 if (InGame_Court.iActiveCivID == Game.player.iCivID) {
/* 2248 */                   if (Game.menuManager.getVisibleInGame_AdvisorRecruit() && InGame_AdvisorRecruit.iActiveAdvisorTypeID == 2) {
/* 2249 */                     Game.menuManager.setVisibleInGame_AdvisorRecruit(false);
/*      */                   } else {
/*      */                     
/* 2252 */                     InGame_AdvisorRecruit.iActiveAdvisorTypeID = 2;
/* 2253 */                     Game.menuManager.rebuildInGame_AdvisorRecruit();
/*      */                   } 
/*      */                 }
/*      */               }
/*      */             });
/* 2258 */         buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*      */         
/* 2260 */         menuElements.add(new Text_StaticBG(Game.lang.get("NoAdvisor"), CFG.FONT_REGULAR_SMALL, -1, buttonX, buttonY, tWidth, ButtonAdvisor.getButtonHeight())
/*      */             {
/*      */               public void actionElement() {
/* 2263 */                 if (InGame_Court.iActiveCivID == Game.player.iCivID) {
/* 2264 */                   if (Game.menuManager.getVisibleInGame_AdvisorRecruit() && InGame_AdvisorRecruit.iActiveAdvisorTypeID == 2) {
/* 2265 */                     Game.menuManager.setVisibleInGame_AdvisorRecruit(false);
/*      */                   } else {
/*      */                     
/* 2268 */                     InGame_AdvisorRecruit.iActiveAdvisorTypeID = 2;
/* 2269 */                     Game.menuManager.rebuildInGame_AdvisorRecruit();
/*      */                   } 
/*      */                 }
/*      */               }
/*      */ 
/*      */               
/*      */               public void buildElementHover() {
/* 2276 */                 List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 2277 */                 List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */                 
/* 2279 */                 if (InGame_Court.iActiveCivID == Game.player.iCivID) {
/* 2280 */                   nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("NoAdvisor"), CFG.FONT_BOLD));
/* 2281 */                   nData.add(new MenuElement_HoverElement_Type_FlagTitle(InGame_Court.iActiveCivID, CFG.PADDING, 0));
/* 2282 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 2283 */                   nData.clear();
/*      */                   
/* 2285 */                   nData.add(new MenuElement_HoverElement_Type_Empty());
/* 2286 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 2287 */                   nData.clear();
/*      */                   
/* 2289 */                   nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("ClickToHireAnAdvisor"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 2290 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 2291 */                   nData.clear();
/*      */                   
/* 2293 */                   this.menuElementHover = new MenuElement_Hover(nElements, true);
/*      */                 } else {
/*      */                   
/* 2296 */                   nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("NoAdvisor"), CFG.FONT_BOLD));
/* 2297 */                   nData.add(new MenuElement_HoverElement_Type_FlagTitle(InGame_Court.iActiveCivID, CFG.PADDING, 0));
/* 2298 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 2299 */                   nData.clear();
/*      */                   
/* 2301 */                   this.menuElementHover = new MenuElement_Hover(nElements);
/*      */                 } 
/*      */               }
/*      */             });
/*      */       } else {
/*      */         
/* 2307 */         menuElements.add(new ButtonAdvisor(buttonX, buttonY, (Game.getCiv(iActiveCivID)).advisorTechnology.sName, (Game.getCiv(iActiveCivID)).advisorTechnology.imageID, iActiveCivID, -1, 2, (Game.getCiv(iActiveCivID)).advisorTechnology.sIMG)
/*      */             {
/*      */               public void actionElement() {
/* 2310 */                 if (InGame_Court.iActiveCivID == Game.player.iCivID) {
/* 2311 */                   if (Game.menuManager.getVisibleInGame_AdvisorRecruit() && InGame_AdvisorRecruit.iActiveAdvisorTypeID == 2) {
/* 2312 */                     Game.menuManager.setVisibleInGame_AdvisorRecruit(false);
/*      */                   } else {
/*      */                     
/* 2315 */                     InGame_AdvisorRecruit.iActiveAdvisorTypeID = 2;
/* 2316 */                     Game.menuManager.rebuildInGame_AdvisorRecruit();
/*      */                   } 
/*      */                 }
/*      */               }
/*      */ 
/*      */               
/*      */               public void actionElementPPM() {
/* 2323 */                 if (InGame_Court.iActiveCivID == Game.player.iCivID) {
/* 2324 */                   InGame_Court.FIRE_ID = 2;
/* 2325 */                   Dialog.setDialogType(Dialog.DialogType.FIRE_ADVISOR);
/*      */                 } 
/*      */               }
/*      */             });
/*      */         
/* 2330 */         buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*      */         
/* 2332 */         int statsY = 0;
/* 2333 */         int statW = menuWidth - buttonX - paddingLeft;
/* 2334 */         int statH = (ButtonAdvisor.getButtonHeight() - CFG.PADDING * 2) / 3;
/*      */         
/* 2336 */         menuElements.add(new Text_StaticBG_Advisor_Skill(Game.lang.get("Skill") + ": " + (Game.getCiv(iActiveCivID)).advisorTechnology.iLevel + " / " + AdvisorManager.getAdvisorMaxLevel(iActiveCivID), buttonX, buttonY, CFG.PADDING, statH)
/*      */             {
/*      */               public void actionElement() {
/* 2339 */                 if (InGame_Court.iActiveCivID == Game.player.iCivID && (Game.getCiv(InGame_Court.iActiveCivID)).advisorTechnology.iLevel < AdvisorManager.getAdvisorMaxLevel(InGame_Court.iActiveCivID)) {
/* 2340 */                   if ((Game.getCiv(InGame_Court.iActiveCivID)).fGold < AdvisorManager.getAdvisorPromoteCost(InGame_Court.iActiveCivID, (Game.getCiv(InGame_Court.iActiveCivID)).advisorTechnology.iLevel)) {
/* 2341 */                     Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientGold") + ": ", CFG.getPrecision2(AdvisorManager.getAdvisorPromoteCost(InGame_Court.iActiveCivID, (Game.getCiv(InGame_Court.iActiveCivID)).advisorTechnology.iLevel), 100), Images.gold);
/*      */                   }
/* 2343 */                   else if ((Game.getCiv(InGame_Court.iActiveCivID)).fLegacy < AdvisorManager.getAdvisorPromoteCostLegacy(InGame_Court.iActiveCivID, (Game.getCiv(InGame_Court.iActiveCivID)).advisorTechnology.iLevel)) {
/* 2344 */                     Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientLegacy") + ": ", CFG.getPrecision2(AdvisorManager.getAdvisorPromoteCostLegacy(InGame_Court.iActiveCivID, (Game.getCiv(InGame_Court.iActiveCivID)).advisorTechnology.iLevel), 100), Images.legacy);
/*      */                   } 
/*      */                   
/* 2347 */                   if (AdvisorManager.promoteAdvisor(Game.player.iCivID, 2, false)) {
/* 2348 */                     InGame_Info.iCivID = Game.player.iCivID;
/* 2349 */                     InGame_Info.iCivID2 = 0;
/*      */                     
/* 2351 */                     Game.menuManager.rebuildInGame_Info((Game.getCiv(InGame_Court.iActiveCivID)).advisorTechnology.sName, Game.lang.get("AdvisorSkills") + ": " + (Game.getCiv(InGame_Court.iActiveCivID)).advisorTechnology.iLevel + " / " + AdvisorManager.getAdvisorMaxLevel(InGame_Court.iActiveCivID));
/* 2352 */                     InGame_Info.imgID = Images.infoCrown;
/*      */                     
/* 2354 */                     SteamAchievementsManager.unlockAchievement(SteamAchievementsManager.PROMOTE_ADVISOR);
/*      */                   } 
/*      */                   
/* 2357 */                   Game.menuManager.rebuildInGame_CourtSavePos();
/*      */                 } 
/*      */               }
/*      */ 
/*      */               
/*      */               public void buildElementHover() {
/* 2363 */                 List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 2364 */                 List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */                 
/* 2366 */                 nData.add(new MenuElement_HoverElement_Type_TextTitle_BG_Center((Game.getCiv(InGame_Court.iActiveCivID)).advisorTechnology.sName, CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 2367 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 2368 */                 nData.clear();
/*      */                 
/* 2370 */                 nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("AdvisorSkillLevel") + ": ", "" + (Game.getCiv(InGame_Court.iActiveCivID)).advisorTechnology.iLevel + " / " + AdvisorManager.getAdvisorMaxLevel(InGame_Court.iActiveCivID), Images.skill, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 2371 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 2372 */                 nData.clear();
/*      */                 
/* 2374 */                 if (InGame_Court.iActiveCivID == Game.player.iCivID && (Game.getCiv(InGame_Court.iActiveCivID)).advisorTechnology.iLevel < AdvisorManager.getAdvisorMaxLevel(InGame_Court.iActiveCivID)) {
/* 2375 */                   nData.add(new MenuElement_HoverElement_Type_Empty());
/* 2376 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 2377 */                   nData.clear();
/*      */                   
/* 2379 */                   nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("PromoteAdvisor"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 2380 */                   nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.skill, CFG.PADDING, 0));
/* 2381 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 2382 */                   nData.clear();
/*      */                   
/* 2384 */                   nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("AdvisorSkills") + ": ", CFG.FONT_REGULAR_SMALL));
/* 2385 */                   nData.add(new MenuElement_HoverElement_Type_Text("+" + CFG.getPrecision2(GameValues.advisors.ADVISOR_BONUSES_UPGRADE_PER_LEVEL * 100.0F, 100) + "%", CFG.FONT_BOLD_SMALL, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 2386 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 2387 */                   nData.clear();
/*      */                   
/* 2389 */                   nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Cost") + ": ", CFG.FONT_REGULAR_SMALL));
/* 2390 */                   nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(AdvisorManager.getAdvisorPromoteCost(InGame_Court.iActiveCivID, (Game.getCiv(InGame_Court.iActiveCivID)).advisorTechnology.iLevel), 100), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 2391 */                   nData.add(new MenuElement_HoverElement_Type_Image(Images.gold, CFG.PADDING, 0));
/* 2392 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 2393 */                   nData.clear();
/*      */                   
/* 2395 */                   nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("LegacyPoints") + ": ", CFG.FONT_REGULAR_SMALL));
/* 2396 */                   nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(AdvisorManager.getAdvisorPromoteCostLegacy(InGame_Court.iActiveCivID, (Game.getCiv(InGame_Court.iActiveCivID)).advisorTechnology.iLevel), 100), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 2397 */                   nData.add(new MenuElement_HoverElement_Type_Image(Images.legacy, CFG.PADDING, 0));
/* 2398 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 2399 */                   nData.clear();
/*      */                 } 
/*      */                 
/* 2402 */                 this.menuElementHover = new MenuElement_Hover(nElements);
/*      */               }
/*      */             });
/* 2405 */         ((MenuElement)menuElements.get(menuElements.size() - 1)).setPosX(menuWidth - paddingLeft - ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth());
/*      */         
/* 2407 */         menuElements.add(new Text_StaticBG_Advisor((Game.getCiv(iActiveCivID)).advisorTechnology.sName, buttonX, buttonY, ((MenuElement)menuElements.get(menuElements.size() - 1)).getPosX() - buttonX - CFG.PADDING, statH)
/*      */             {
/*      */               public String getTextToDraw() {
/*      */                 try {
/* 2411 */                   if (Keyboard.keyboardActionType == Keyboard.KeyboardActionType.INGAME_ADVISOR_INNOVATION_NAME) {
/* 2412 */                     if (!getText().equals((Game.getCiv(InGame_Court.iActiveCivID)).advisorTechnology.sName)) {
/* 2413 */                       setText((Game.getCiv(InGame_Court.iActiveCivID)).advisorTechnology.sName);
/*      */                     }
/*      */                     
/* 2416 */                     return (Game.getCiv(InGame_Court.iActiveCivID)).advisorTechnology.sName + ((Keyboard.keyboardActionType == Keyboard.KeyboardActionType.INGAME_ADVISOR_INNOVATION_NAME) ? Keyboard.getKeyboardVerticalLine() : "");
/*      */                   } 
/* 2418 */                 } catch (Exception exception) {}
/*      */ 
/*      */ 
/*      */                 
/* 2422 */                 return super.getTextToDraw();
/*      */               }
/*      */ 
/*      */               
/*      */               public void actionElement() {
/* 2427 */                 if (Keyboard.keyboardMode && Keyboard.keyboardActionType == Keyboard.KeyboardActionType.INGAME_ADVISOR_INNOVATION_NAME) {
/* 2428 */                   Game.keyboard.hideKeyboard();
/*      */                 } else {
/* 2430 */                   Game.keyboard.showKeyboard(Keyboard.KeyboardActionType.INGAME_ADVISOR_INNOVATION_NAME, (Game.getCiv(InGame_Court.iActiveCivID)).advisorTechnology.sName);
/*      */                 } 
/*      */               }
/*      */ 
/*      */               
/*      */               public void buildElementHover() {
/* 2436 */                 List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 2437 */                 List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */                 
/* 2439 */                 nData.add(new MenuElement_HoverElement_Type_TextTitle_BG_Center((Game.getCiv(InGame_Court.iActiveCivID)).advisorTechnology.sName, CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 2440 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 2441 */                 nData.clear();
/*      */                 
/* 2443 */                 nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("AdvisorSkillLevel") + ": ", "" + (Game.getCiv(InGame_Court.iActiveCivID)).advisorTechnology.iLevel + " / " + AdvisorManager.getAdvisorMaxLevel(InGame_Court.iActiveCivID), Images.skill, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 2444 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 2445 */                 nData.clear();
/*      */                 
/* 2447 */                 this.menuElementHover = new MenuElement_Hover(nElements);
/*      */               }
/*      */             });
/*      */         
/* 2451 */         statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */ 
/*      */         
/* 2454 */         if ((Game.getCiv(iActiveCivID)).advisorTechnology.TaxEfficiency != 0.0F) {
/* 2455 */           menuElements.add(new ButtonStatsRectIMG_Bonuses_Right(Game.lang
/* 2456 */                 .get("TaxEfficiency") + "", "+" + 
/* 2457 */                 CFG.getPrecision2((Game.getCiv(iActiveCivID)).advisorTechnology.TaxEfficiency, 100) + "%", Images.tax, buttonX, buttonY + statsY, statW, statH, maxIconW));
/*      */ 
/*      */           
/* 2460 */           statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */         } 
/*      */         
/* 2463 */         if ((Game.getCiv(iActiveCivID)).advisorTechnology.ProvinceMaintenance != 0.0F) {
/* 2464 */           menuElements.add(new ButtonStatsRectIMG_Bonuses_Right(Game.lang
/* 2465 */                 .get("ProvinceMaintenance") + "", "" + 
/* 2466 */                 CFG.getPrecision2((Game.getCiv(iActiveCivID)).advisorTechnology.ProvinceMaintenance, 100) + "%", Images.gold, buttonX, buttonY + statsY, statW, statH, maxIconW));
/*      */ 
/*      */           
/* 2469 */           statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */         } 
/*      */         
/* 2472 */         if ((Game.getCiv(iActiveCivID)).advisorTechnology.GrowthRate != 0.0F) {
/* 2473 */           menuElements.add(new ButtonStatsRectIMG_Bonuses_Right(Game.lang
/* 2474 */                 .get("GrowthRate") + "", "+" + 
/* 2475 */                 CFG.getPrecision2((Game.getCiv(iActiveCivID)).advisorTechnology.GrowthRate, 100) + "%", Images.populationGrowth, buttonX, buttonY + statsY, statW, statH, maxIconW));
/*      */ 
/*      */           
/* 2478 */           statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */         } 
/*      */         
/* 2481 */         if ((Game.getCiv(iActiveCivID)).advisorTechnology.ConstructionCost != 0.0F) {
/* 2482 */           menuElements.add(new ButtonStatsRectIMG_Bonuses_Right(Game.lang
/* 2483 */                 .get("ConstructionCost") + "", "" + 
/* 2484 */                 CFG.getPrecision2((Game.getCiv(iActiveCivID)).advisorTechnology.ConstructionCost * 100.0F, 100) + "%", Images.construction, buttonX, buttonY + statsY, statW, statH, maxIconW));
/*      */ 
/*      */           
/* 2487 */           statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */         } 
/* 2489 */         if ((Game.getCiv(iActiveCivID)).advisorTechnology.AdministrationBuildingsCost != 0.0F) {
/* 2490 */           menuElements.add(new ButtonStatsRectIMG_Bonuses_Right(Game.lang
/* 2491 */                 .get("AdministrationBuildingsCost") + "", "" + 
/* 2492 */                 CFG.getPrecision2((Game.getCiv(iActiveCivID)).advisorTechnology.AdministrationBuildingsCost * 100.0F, 100) + "%", Images.construction, buttonX, buttonY + statsY, statW, statH, maxIconW));
/*      */ 
/*      */           
/* 2495 */           statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */         } 
/*      */         
/* 2498 */         if ((Game.getCiv(iActiveCivID)).advisorTechnology.EconomyBuildingsCost != 0.0F) {
/* 2499 */           menuElements.add(new ButtonStatsRectIMG_Bonuses_Right(Game.lang
/* 2500 */                 .get("EconomyBuildingsCost") + "", "" + 
/* 2501 */                 CFG.getPrecision2((Game.getCiv(iActiveCivID)).advisorTechnology.EconomyBuildingsCost * 100.0F, 100) + "%", Images.construction, buttonX, buttonY + statsY, statW, statH, maxIconW));
/*      */ 
/*      */           
/* 2504 */           statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */         } 
/* 2506 */         if ((Game.getCiv(iActiveCivID)).advisorTechnology.MilitaryBuildingsCost != 0.0F) {
/* 2507 */           menuElements.add(new ButtonStatsRectIMG_Bonuses_Right(Game.lang
/* 2508 */                 .get("MilitaryBuildingsCost") + "", "" + 
/* 2509 */                 CFG.getPrecision2((Game.getCiv(iActiveCivID)).advisorTechnology.MilitaryBuildingsCost * 100.0F, 100) + "%", Images.construction, buttonX, buttonY + statsY, statW, statH, maxIconW));
/*      */ 
/*      */           
/* 2512 */           statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */         } 
/*      */         
/* 2515 */         if ((Game.getCiv(iActiveCivID)).advisorTechnology.InvestInEconomyCost != 0.0F) {
/* 2516 */           menuElements.add(new ButtonStatsRectIMG_Bonuses_Right(Game.lang
/* 2517 */                 .get("InvestInEconomyCost") + "", "" + 
/* 2518 */                 CFG.getPrecision2((Game.getCiv(iActiveCivID)).advisorTechnology.InvestInEconomyCost * 100.0F, 100) + "%", Game_Calendar.IMG_ECONOMY_UP, buttonX, buttonY + statsY, statW, statH, maxIconW));
/*      */ 
/*      */           
/* 2521 */           statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */         } 
/*      */         
/* 2524 */         if ((Game.getCiv(iActiveCivID)).advisorTechnology.IncreaseTaxEfficiencyCost != 0.0F) {
/* 2525 */           menuElements.add(new ButtonStatsRectIMG_Bonuses_Right(Game.lang
/* 2526 */                 .get("IncreaseTaxEfficiencyCost") + "", "" + 
/* 2527 */                 CFG.getPrecision2((Game.getCiv(iActiveCivID)).advisorTechnology.IncreaseTaxEfficiencyCost * 100.0F, 100) + "%", Images.taxUp, buttonX, buttonY + statsY, statW, statH, maxIconW));
/*      */ 
/*      */           
/* 2530 */           statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */         } 
/*      */         
/* 2533 */         if ((Game.getCiv(iActiveCivID)).advisorTechnology.IncreaseGrowthRateCost != 0.0F) {
/* 2534 */           menuElements.add(new ButtonStatsRectIMG_Bonuses_Right(Game.lang
/* 2535 */                 .get("IncreaseGrowthRateCost") + "", "" + 
/* 2536 */                 CFG.getPrecision2((Game.getCiv(iActiveCivID)).advisorTechnology.IncreaseGrowthRateCost * 100.0F, 100) + "%", Images.populationUp, buttonX, buttonY + statsY, statW, statH, maxIconW));
/*      */ 
/*      */           
/* 2539 */           statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */         } 
/*      */         
/* 2542 */         if ((Game.getCiv(iActiveCivID)).advisorTechnology.DevelopInfrastructureCost != 0.0F) {
/* 2543 */           menuElements.add(new ButtonStatsRectIMG_Bonuses_Right(Game.lang
/* 2544 */                 .get("DevelopInfrastructureCost") + "", "" + 
/* 2545 */                 CFG.getPrecision2((Game.getCiv(iActiveCivID)).advisorTechnology.DevelopInfrastructureCost * 100.0F, 100) + "%", Images.infrastructureUp, buttonX, buttonY + statsY, statW, statH, maxIconW));
/*      */ 
/*      */           
/* 2548 */           statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */         } 
/*      */         
/* 2551 */         if ((Game.getCiv(iActiveCivID)).advisorTechnology.ProductionEfficiency != 0.0F) {
/* 2552 */           menuElements.add(new ButtonStatsRectIMG_Bonuses_Right(Game.lang
/* 2553 */                 .get("ProductionEfficiency") + "", "+" + 
/* 2554 */                 CFG.getPrecision2((Game.getCiv(iActiveCivID)).advisorTechnology.ProductionEfficiency, 100) + "%", Images.goods, buttonX, buttonY + statsY, statW, statH, maxIconW));
/*      */ 
/*      */           
/* 2557 */           statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */         } 
/*      */         
/* 2560 */         if ((Game.getCiv(iActiveCivID)).advisorTechnology.Research != 0.0F) {
/* 2561 */           menuElements.add(new ButtonStatsRectIMG_Bonuses_Right(Game.lang
/* 2562 */                 .get("ResearchPerMonth") + "", "+" + 
/* 2563 */                 CFG.getPrecision2((Game.getCiv(iActiveCivID)).advisorTechnology.Research, 100), Game_Calendar.IMG_TECHNOLOGY, buttonX, buttonY + statsY, statW, statH, maxIconW));
/*      */ 
/*      */           
/* 2566 */           statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */         } 
/*      */         
/* 2569 */         if ((Game.getCiv(iActiveCivID)).advisorTechnology.MonthlyLegacy != 0.0F) {
/* 2570 */           menuElements.add(new ButtonStatsRectIMG_Bonuses_Right(Game.lang
/* 2571 */                 .get("MonthlyLegacy") + "", "+" + 
/* 2572 */                 CFG.getPrecision2((Game.getCiv(iActiveCivID)).advisorTechnology.MonthlyLegacy, 100), Images.legacy, buttonX, buttonY + statsY, statW, statH, maxIconW));
/*      */ 
/*      */           
/* 2575 */           statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */         } 
/*      */         
/* 2578 */         if ((Game.getCiv(iActiveCivID)).advisorTechnology.GeneralAttack != 0.0F) {
/* 2579 */           menuElements.add(new ButtonStatsRectIMG_Bonuses_Right(Game.lang
/* 2580 */                 .get("GeneralsAttack") + "", "+" + 
/* 2581 */                 CFG.getPrecision2((Game.getCiv(iActiveCivID)).advisorTechnology.GeneralAttack, 100), Images.attack, buttonX, buttonY + statsY, statW, statH, maxIconW));
/*      */ 
/*      */           
/* 2584 */           statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */         } 
/*      */         
/* 2587 */         if ((Game.getCiv(iActiveCivID)).advisorTechnology.GeneralDefense != 0.0F) {
/* 2588 */           menuElements.add(new ButtonStatsRectIMG_Bonuses_Right(Game.lang
/* 2589 */                 .get("GeneralsDefense") + "", "+" + 
/* 2590 */                 CFG.getPrecision2((Game.getCiv(iActiveCivID)).advisorTechnology.GeneralDefense, 100), Images.defense, buttonX, buttonY + statsY, statW, statH, maxIconW));
/*      */ 
/*      */           
/* 2593 */           statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */         } 
/*      */         
/* 2596 */         if ((Game.getCiv(iActiveCivID)).advisorTechnology.ArmyMaintenance != 0.0F) {
/* 2597 */           menuElements.add(new ButtonStatsRectIMG_Bonuses_Right(Game.lang
/* 2598 */                 .get("ArmyMaintenance") + "", "" + 
/* 2599 */                 CFG.getPrecision2((Game.getCiv(iActiveCivID)).advisorTechnology.ArmyMaintenance, 100) + "%", Images.armyMaintenance, buttonX, buttonY + statsY, statW, statH, maxIconW));
/*      */ 
/*      */           
/* 2602 */           statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */         } 
/*      */         
/* 2605 */         if ((Game.getCiv(iActiveCivID)).advisorTechnology.RecruitArmyCost != 0.0F) {
/* 2606 */           menuElements.add(new ButtonStatsRectIMG_Bonuses_Right(Game.lang
/* 2607 */                 .get("ArmyRecruitmentCost") + "", "" + 
/* 2608 */                 CFG.getPrecision2((Game.getCiv(iActiveCivID)).advisorTechnology.RecruitArmyCost, 100) + "%", Images.gold, buttonX, buttonY + statsY, statW, statH, maxIconW));
/*      */ 
/*      */           
/* 2611 */           statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */         } 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/* 2617 */         if ((Game.getCiv(iActiveCivID)).advisorTechnology.ConstructionTime != 0.0F) {
/* 2618 */           menuElements.add(new ButtonStatsRectIMG_Bonuses_Right(Game.lang
/* 2619 */                 .get("ConstructionTime") + "", "" + 
/* 2620 */                 CFG.getPrecision2((Game.getCiv(iActiveCivID)).advisorTechnology.ConstructionTime * 100.0F, 100) + "%", Images.buildTime, buttonX, buttonY + statsY, statW, statH, maxIconW));
/*      */ 
/*      */           
/* 2623 */           statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */         } 
/*      */         
/* 2626 */         if ((Game.getCiv(iActiveCivID)).advisorTechnology.IncreaseManpowerCost != 0.0F) {
/* 2627 */           menuElements.add(new ButtonStatsRectIMG_Bonuses_Right(Game.lang
/* 2628 */                 .get("IncreaseManpowerCost") + "", "" + 
/* 2629 */                 CFG.getPrecision2((Game.getCiv(iActiveCivID)).advisorTechnology.IncreaseManpowerCost, 100) + "%", Game_Calendar.IMG_MANPOWER_UP, buttonX, buttonY + statsY, statW, statH, maxIconW));
/*      */ 
/*      */           
/* 2632 */           statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */         } 
/*      */         
/* 2635 */         if ((Game.getCiv(iActiveCivID)).advisorTechnology.RecruitmentTime != 0.0F) {
/* 2636 */           menuElements.add(new ButtonStatsRectIMG_Bonuses_Right(Game.lang
/* 2637 */                 .get("RecruitmentTime") + "", "" + 
/* 2638 */                 CFG.getPrecision2((Game.getCiv(iActiveCivID)).advisorTechnology.RecruitmentTime, 100) + "%", Game_Calendar.IMG_MANPOWER_TIME, buttonX, buttonY + statsY, statW, statH, maxIconW));
/*      */ 
/*      */           
/* 2641 */           statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */         } 
/*      */         
/* 2644 */         if ((Game.getCiv(iActiveCivID)).advisorTechnology.LoanInterest != 0.0F) {
/* 2645 */           menuElements.add(new ButtonStatsRectIMG_Bonuses_Right(Game.lang
/* 2646 */                 .get("LoanInterest") + "", "" + 
/* 2647 */                 CFG.getPrecision2((Game.getCiv(iActiveCivID)).advisorTechnology.LoanInterest, 100) + "%", Images.loan, buttonX, buttonY + statsY, statW, statH, maxIconW));
/*      */ 
/*      */           
/* 2650 */           statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */         } 
/*      */         
/* 2653 */         if ((Game.getCiv(iActiveCivID)).advisorTechnology.CoreCost != 0.0F) {
/* 2654 */           menuElements.add(new ButtonStatsRectIMG_Bonuses_Right(Game.lang
/* 2655 */                 .get("CoreConstruction") + "", "" + 
/* 2656 */                 CFG.getPrecision2((Game.getCiv(iActiveCivID)).advisorTechnology.CoreCost, 100) + "%", Images.core, buttonX, buttonY + statsY, statW, statH, maxIconW));
/*      */ 
/*      */           
/* 2659 */           statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */         } 
/*      */         
/* 2662 */         if ((Game.getCiv(iActiveCivID)).advisorTechnology.ReligionCost != 0.0F) {
/* 2663 */           menuElements.add(new ButtonStatsRectIMG_Bonuses_Right(Game.lang
/* 2664 */                 .get("ReligionConversionCost") + "", "" + 
/* 2665 */                 CFG.getPrecision2((Game.getCiv(iActiveCivID)).advisorTechnology.ReligionCost, 100) + "%", Images.religion, buttonX, buttonY + statsY, statW, statH, maxIconW));
/*      */ 
/*      */           
/* 2668 */           statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */         } 
/*      */         
/* 2671 */         if ((Game.getCiv(iActiveCivID)).advisorTechnology.IncomeProduction != 0.0F) {
/* 2672 */           menuElements.add(new ButtonStatsRectIMG_Bonuses_Right(Game.lang
/* 2673 */                 .get("IncomeProduction") + "", "+" + 
/* 2674 */                 CFG.getPrecision2((Game.getCiv(iActiveCivID)).advisorTechnology.IncomeProduction, 100) + "%", Images.goods, buttonX, buttonY + statsY, statW, statH, maxIconW));
/*      */ 
/*      */           
/* 2677 */           statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */         } 
/*      */         
/* 2680 */         if ((Game.getCiv(iActiveCivID)).advisorTechnology.MaxManpower != 0.0F) {
/* 2681 */           menuElements.add(new ButtonStatsRectIMG_Bonuses_Right(Game.lang
/* 2682 */                 .get("MaximumManpower") + "", "+" + 
/* 2683 */                 (int)(Game.getCiv(iActiveCivID)).advisorTechnology.MaxManpower, Game_Calendar.IMG_MANPOWER_UP, buttonX, buttonY + statsY, statW, statH, maxIconW));
/*      */ 
/*      */           
/* 2686 */           statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */         } 
/*      */         
/* 2689 */         if ((Game.getCiv(iActiveCivID)).advisorTechnology.UnitsAttack != 0.0F) {
/* 2690 */           menuElements.add(new ButtonStatsRectIMG_Bonuses_Right(Game.lang
/* 2691 */                 .get("UnitsAttack") + "", "+" + 
/* 2692 */                 CFG.getPrecision2((Game.getCiv(iActiveCivID)).advisorTechnology.UnitsAttack, 100), Images.attack, buttonX, buttonY + statsY, statW, statH, maxIconW));
/*      */ 
/*      */           
/* 2695 */           statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */         } 
/*      */         
/* 2698 */         if ((Game.getCiv(iActiveCivID)).advisorTechnology.UnitsDefense != 0.0F) {
/* 2699 */           menuElements.add(new ButtonStatsRectIMG_Bonuses_Right(Game.lang
/* 2700 */                 .get("UnitsDefense") + "", "+" + 
/* 2701 */                 CFG.getPrecision2((Game.getCiv(iActiveCivID)).advisorTechnology.UnitsDefense, 100), Images.defense, buttonX, buttonY + statsY, statW, statH, maxIconW));
/*      */ 
/*      */           
/* 2704 */           statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */         } 
/*      */         
/* 2707 */         if ((Game.getCiv(iActiveCivID)).advisorTechnology.RegimentsLimit != 0) {
/* 2708 */           menuElements.add(new ButtonStatsRectIMG_Bonuses_Right(Game.lang
/* 2709 */                 .get("RegimentsLimit") + "", "+" + 
/* 2710 */                 CFG.getPrecision2((Game.getCiv(iActiveCivID)).advisorTechnology.RegimentsLimit, 1), Images.regimentsLimit, buttonX, buttonY + statsY, statW, statH, maxIconW));
/*      */ 
/*      */           
/* 2713 */           statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */         } 
/*      */         
/* 2716 */         if ((Game.getCiv(iActiveCivID)).advisorTechnology.ImproveRelationsModifier != 0.0F) {
/* 2717 */           menuElements.add(new ButtonStatsRectIMG_Bonuses_Right(Game.lang
/* 2718 */                 .get("ImproveRelationsModifier") + "", "+" + 
/* 2719 */                 CFG.getPrecision2((Game.getCiv(iActiveCivID)).advisorTechnology.ImproveRelationsModifier, 100) + "%", Images.relations, buttonX, buttonY + statsY, statW, statH, maxIconW));
/*      */ 
/*      */           
/* 2722 */           statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */         } 
/*      */         
/* 2725 */         if ((Game.getCiv(iActiveCivID)).advisorTechnology.ArmyMovementSpeed != 0.0F) {
/* 2726 */           menuElements.add(new ButtonStatsRectIMG_Bonuses_Right(Game.lang
/* 2727 */                 .get("ArmyMovementSpeed") + "", "+" + 
/* 2728 */                 CFG.getPrecision2((Game.getCiv(iActiveCivID)).advisorTechnology.ArmyMovementSpeed, 100) + "%", Images.movementSpeed, buttonX, buttonY + statsY, statW, statH, maxIconW));
/*      */ 
/*      */           
/* 2731 */           statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */         } 
/*      */         
/* 2734 */         if ((Game.getCiv(iActiveCivID)).advisorTechnology.SiegeEffectiveness != 0.0F) {
/* 2735 */           menuElements.add(new ButtonStatsRectIMG_Bonuses_Right(Game.lang
/* 2736 */                 .get("SiegeEffectiveness") + "", "+" + 
/* 2737 */                 CFG.getPrecision2((Game.getCiv(iActiveCivID)).advisorTechnology.SiegeEffectiveness * 100.0F, 100) + "%", Images.siege, buttonX, buttonY + statsY, statW, statH, maxIconW));
/*      */ 
/*      */           
/* 2740 */           statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */         } 
/*      */         
/* 2743 */         buttonX = paddingLeft;
/*      */       } 
/*      */       
/* 2746 */       menuElements.add(new Text_StaticBG_ID_FlagCiv_SpecialEmpty(CFG.PADDING + Images.boxTitleBORDERWIDTH, buttonY - CFG.PADDING, menuWidth - (CFG.PADDING + Images.boxTitleBORDERWIDTH) * 2, ButtonAdvisor.getButtonHeight() + CFG.PADDING * 2));
/*      */       
/* 2748 */       buttonY += ButtonAdvisor.getButtonHeight() + CFG.PADDING * 2;
/*      */ 
/*      */ 
/*      */       
/* 2752 */       menuElements.add(new Text_Title_v2_TextLR(Game.lang.get(GameValues.court.ADVISOR_NAME_MILITARY), CFG.BUTTON_WIDTH / 4, Images.boxTitleBORDERWIDTH, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 4, ((Game.getCiv(iActiveCivID)).advisorMilitary.sName != null) ? Game.lang.get("XYearsOld", Math.min(99, Game_Calendar.currentYear - (Game.getCiv(iActiveCivID)).advisorMilitary.iYearOfBirth)) : ""));
/* 2753 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING * 2;
/* 2754 */       buttonX = paddingLeft;
/*      */       
/* 2756 */       if ((Game.getCiv(iActiveCivID)).advisorMilitary.sName == null) {
/* 2757 */         menuElements.add(new ButtonAdvisor_No(buttonX, buttonY)
/*      */             {
/*      */               public void actionElement() {
/* 2760 */                 if (InGame_Court.iActiveCivID == Game.player.iCivID) {
/* 2761 */                   if (Game.menuManager.getVisibleInGame_AdvisorRecruit() && InGame_AdvisorRecruit.iActiveAdvisorTypeID == 3) {
/* 2762 */                     Game.menuManager.setVisibleInGame_AdvisorRecruit(false);
/*      */                   } else {
/*      */                     
/* 2765 */                     InGame_AdvisorRecruit.iActiveAdvisorTypeID = 3;
/* 2766 */                     Game.menuManager.rebuildInGame_AdvisorRecruit();
/*      */                   } 
/*      */                 }
/*      */               }
/*      */             });
/* 2771 */         buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*      */         
/* 2773 */         menuElements.add(new Text_StaticBG(Game.lang.get("NoAdvisor"), CFG.FONT_REGULAR_SMALL, -1, buttonX, buttonY, tWidth, ButtonAdvisor.getButtonHeight())
/*      */             {
/*      */               public void actionElement() {
/* 2776 */                 if (InGame_Court.iActiveCivID == Game.player.iCivID) {
/* 2777 */                   if (Game.menuManager.getVisibleInGame_AdvisorRecruit() && InGame_AdvisorRecruit.iActiveAdvisorTypeID == 3) {
/* 2778 */                     Game.menuManager.setVisibleInGame_AdvisorRecruit(false);
/*      */                   } else {
/*      */                     
/* 2781 */                     InGame_AdvisorRecruit.iActiveAdvisorTypeID = 3;
/* 2782 */                     Game.menuManager.rebuildInGame_AdvisorRecruit();
/*      */                   } 
/*      */                 }
/*      */               }
/*      */ 
/*      */               
/*      */               public void buildElementHover() {
/* 2789 */                 List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 2790 */                 List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */                 
/* 2792 */                 if (InGame_Court.iActiveCivID == Game.player.iCivID) {
/* 2793 */                   nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("NoAdvisor"), CFG.FONT_BOLD));
/* 2794 */                   nData.add(new MenuElement_HoverElement_Type_FlagTitle(InGame_Court.iActiveCivID, CFG.PADDING, 0));
/* 2795 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 2796 */                   nData.clear();
/*      */                   
/* 2798 */                   nData.add(new MenuElement_HoverElement_Type_Empty());
/* 2799 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 2800 */                   nData.clear();
/*      */                   
/* 2802 */                   nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("ClickToHireAnAdvisor"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 2803 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 2804 */                   nData.clear();
/*      */                   
/* 2806 */                   this.menuElementHover = new MenuElement_Hover(nElements, true);
/*      */                 } else {
/*      */                   
/* 2809 */                   nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("NoAdvisor"), CFG.FONT_BOLD));
/* 2810 */                   nData.add(new MenuElement_HoverElement_Type_FlagTitle(InGame_Court.iActiveCivID, CFG.PADDING, 0));
/* 2811 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 2812 */                   nData.clear();
/*      */                   
/* 2814 */                   this.menuElementHover = new MenuElement_Hover(nElements);
/*      */                 } 
/*      */               }
/*      */             });
/*      */       } else {
/*      */         
/* 2820 */         menuElements.add(new ButtonAdvisorGeneral(buttonX, buttonY, (Game.getCiv(iActiveCivID)).advisorMilitary.sName, (Game.getCiv(iActiveCivID)).advisorMilitary.imageID, iActiveCivID, -1, (Game.getCiv(iActiveCivID)).advisorMilitary.sIMG)
/*      */             {
/*      */               public void actionElement() {
/* 2823 */                 if (InGame_Court.iActiveCivID == Game.player.iCivID) {
/* 2824 */                   if (Game.menuManager.getVisibleInGame_AdvisorRecruit() && InGame_AdvisorRecruit.iActiveAdvisorTypeID == 3) {
/* 2825 */                     Game.menuManager.setVisibleInGame_AdvisorRecruit(false);
/*      */                   } else {
/*      */                     
/* 2828 */                     InGame_AdvisorRecruit.iActiveAdvisorTypeID = 3;
/* 2829 */                     Game.menuManager.rebuildInGame_AdvisorRecruit();
/*      */                   } 
/*      */                 }
/*      */               }
/*      */ 
/*      */               
/*      */               public void actionElementPPM() {
/* 2836 */                 if (InGame_Court.iActiveCivID == Game.player.iCivID) {
/* 2837 */                   InGame_Court.FIRE_ID = 3;
/* 2838 */                   Dialog.setDialogType(Dialog.DialogType.FIRE_ADVISOR);
/*      */                 } 
/*      */               }
/*      */             });
/*      */         
/* 2843 */         buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*      */         
/* 2845 */         int statsY = 0;
/* 2846 */         int statW = menuWidth - buttonX - paddingLeft;
/* 2847 */         int statH = (ButtonAdvisor.getButtonHeight() - CFG.PADDING * 2) / 3;
/*      */         
/* 2849 */         menuElements.add(new Text_StaticBG_Advisor_Skill(Game.lang.get("Skill") + ": " + (Game.getCiv(iActiveCivID)).advisorMilitary.iLevel + " / " + AdvisorManager.getAdvisorMaxLevel(iActiveCivID), buttonX, buttonY, CFG.PADDING, statH)
/*      */             {
/*      */               public void actionElement() {
/* 2852 */                 if (InGame_Court.iActiveCivID == Game.player.iCivID && (Game.getCiv(InGame_Court.iActiveCivID)).advisorMilitary.iLevel < AdvisorManager.getAdvisorMaxLevel(InGame_Court.iActiveCivID)) {
/* 2853 */                   if ((Game.getCiv(InGame_Court.iActiveCivID)).fGold < AdvisorManager.getAdvisorPromoteCost(InGame_Court.iActiveCivID, (Game.getCiv(InGame_Court.iActiveCivID)).advisorMilitary.iLevel)) {
/* 2854 */                     Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientGold") + ": ", CFG.getPrecision2(AdvisorManager.getAdvisorPromoteCost(InGame_Court.iActiveCivID, (Game.getCiv(InGame_Court.iActiveCivID)).advisorMilitary.iLevel), 100), Images.gold);
/*      */                   }
/* 2856 */                   else if ((Game.getCiv(InGame_Court.iActiveCivID)).fLegacy < AdvisorManager.getAdvisorPromoteCostLegacy(InGame_Court.iActiveCivID, (Game.getCiv(InGame_Court.iActiveCivID)).advisorMilitary.iLevel)) {
/* 2857 */                     Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientLegacy") + ": ", CFG.getPrecision2(AdvisorManager.getAdvisorPromoteCostLegacy(InGame_Court.iActiveCivID, (Game.getCiv(InGame_Court.iActiveCivID)).advisorMilitary.iLevel), 100), Images.legacy);
/*      */                   } 
/*      */                   
/* 2860 */                   if (AdvisorManager.promoteAdvisor(Game.player.iCivID, 3, false)) {
/* 2861 */                     InGame_Info.iCivID = Game.player.iCivID;
/* 2862 */                     InGame_Info.iCivID2 = 0;
/*      */                     
/* 2864 */                     Game.menuManager.rebuildInGame_Info((Game.getCiv(InGame_Court.iActiveCivID)).advisorMilitary.sName, Game.lang.get("AdvisorSkills") + ": " + (Game.getCiv(InGame_Court.iActiveCivID)).advisorMilitary.iLevel + " / " + AdvisorManager.getAdvisorMaxLevel(InGame_Court.iActiveCivID));
/* 2865 */                     InGame_Info.imgID = Images.infoCrown;
/*      */                     
/* 2867 */                     SteamAchievementsManager.unlockAchievement(SteamAchievementsManager.PROMOTE_ADVISOR);
/*      */                   } 
/*      */                   
/* 2870 */                   Game.menuManager.rebuildInGame_CourtSavePos();
/*      */                 } 
/*      */               }
/*      */ 
/*      */               
/*      */               public void buildElementHover() {
/* 2876 */                 List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 2877 */                 List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */                 
/* 2879 */                 nData.add(new MenuElement_HoverElement_Type_TextTitle_BG_Center((Game.getCiv(InGame_Court.iActiveCivID)).advisorMilitary.sName, CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 2880 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 2881 */                 nData.clear();
/*      */                 
/* 2883 */                 nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("AdvisorSkillLevel") + ": ", "" + (Game.getCiv(InGame_Court.iActiveCivID)).advisorMilitary.iLevel + " / " + AdvisorManager.getAdvisorMaxLevel(InGame_Court.iActiveCivID), Images.skill, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 2884 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 2885 */                 nData.clear();
/*      */                 
/* 2887 */                 if (InGame_Court.iActiveCivID == Game.player.iCivID && (Game.getCiv(InGame_Court.iActiveCivID)).advisorMilitary.iLevel < AdvisorManager.getAdvisorMaxLevel(InGame_Court.iActiveCivID)) {
/* 2888 */                   nData.add(new MenuElement_HoverElement_Type_Empty());
/* 2889 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 2890 */                   nData.clear();
/*      */                   
/* 2892 */                   nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("PromoteAdvisor"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 2893 */                   nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.skill, CFG.PADDING, 0));
/* 2894 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 2895 */                   nData.clear();
/*      */                   
/* 2897 */                   nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("AdvisorSkills") + ": ", CFG.FONT_REGULAR_SMALL));
/* 2898 */                   nData.add(new MenuElement_HoverElement_Type_Text("+" + CFG.getPrecision2(GameValues.advisors.ADVISOR_BONUSES_UPGRADE_PER_LEVEL * 100.0F, 100) + "%", CFG.FONT_BOLD_SMALL, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 2899 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 2900 */                   nData.clear();
/*      */                   
/* 2902 */                   nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Cost") + ": ", CFG.FONT_REGULAR_SMALL));
/* 2903 */                   nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(AdvisorManager.getAdvisorPromoteCost(InGame_Court.iActiveCivID, (Game.getCiv(InGame_Court.iActiveCivID)).advisorMilitary.iLevel), 100), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 2904 */                   nData.add(new MenuElement_HoverElement_Type_Image(Images.gold, CFG.PADDING, 0));
/* 2905 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 2906 */                   nData.clear();
/*      */                   
/* 2908 */                   nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("LegacyPoints") + ": ", CFG.FONT_REGULAR_SMALL));
/* 2909 */                   nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(AdvisorManager.getAdvisorPromoteCostLegacy(InGame_Court.iActiveCivID, (Game.getCiv(InGame_Court.iActiveCivID)).advisorMilitary.iLevel), 100), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 2910 */                   nData.add(new MenuElement_HoverElement_Type_Image(Images.legacy, CFG.PADDING, 0));
/* 2911 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 2912 */                   nData.clear();
/*      */                 } 
/*      */                 
/* 2915 */                 this.menuElementHover = new MenuElement_Hover(nElements);
/*      */               }
/*      */             });
/* 2918 */         ((MenuElement)menuElements.get(menuElements.size() - 1)).setPosX(menuWidth - paddingLeft - ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth());
/*      */         
/* 2920 */         menuElements.add(new Text_StaticBG_Advisor((Game.getCiv(iActiveCivID)).advisorMilitary.sName, buttonX, buttonY, ((MenuElement)menuElements.get(menuElements.size() - 1)).getPosX() - buttonX - CFG.PADDING, statH)
/*      */             {
/*      */               public String getTextToDraw() {
/*      */                 try {
/* 2924 */                   if (Keyboard.keyboardActionType == Keyboard.KeyboardActionType.INGAME_ADVISOR_MILITARY_NAME) {
/* 2925 */                     if (!getText().equals((Game.getCiv(InGame_Court.iActiveCivID)).advisorMilitary.sName)) {
/* 2926 */                       setText((Game.getCiv(InGame_Court.iActiveCivID)).advisorMilitary.sName);
/*      */                     }
/*      */                     
/* 2929 */                     return (Game.getCiv(InGame_Court.iActiveCivID)).advisorMilitary.sName + ((Keyboard.keyboardActionType == Keyboard.KeyboardActionType.INGAME_ADVISOR_MILITARY_NAME) ? Keyboard.getKeyboardVerticalLine() : "");
/*      */                   } 
/* 2931 */                 } catch (Exception exception) {}
/*      */ 
/*      */ 
/*      */                 
/* 2935 */                 return super.getTextToDraw();
/*      */               }
/*      */ 
/*      */               
/*      */               public void actionElement() {
/* 2940 */                 if (Keyboard.keyboardMode && Keyboard.keyboardActionType == Keyboard.KeyboardActionType.INGAME_ADVISOR_MILITARY_NAME) {
/* 2941 */                   Game.keyboard.hideKeyboard();
/*      */                 } else {
/* 2943 */                   Game.keyboard.showKeyboard(Keyboard.KeyboardActionType.INGAME_ADVISOR_MILITARY_NAME, (Game.getCiv(InGame_Court.iActiveCivID)).advisorMilitary.sName);
/*      */                 } 
/*      */               }
/*      */ 
/*      */               
/*      */               public void buildElementHover() {
/* 2949 */                 List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 2950 */                 List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */                 
/* 2952 */                 nData.add(new MenuElement_HoverElement_Type_TextTitle_BG_Center((Game.getCiv(InGame_Court.iActiveCivID)).advisorMilitary.sName, CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 2953 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 2954 */                 nData.clear();
/*      */                 
/* 2956 */                 nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("AdvisorSkillLevel") + ": ", "" + (Game.getCiv(InGame_Court.iActiveCivID)).advisorMilitary.iLevel + " / " + AdvisorManager.getAdvisorMaxLevel(InGame_Court.iActiveCivID), Images.skill, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 2957 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 2958 */                 nData.clear();
/*      */                 
/* 2960 */                 this.menuElementHover = new MenuElement_Hover(nElements);
/*      */               }
/*      */             });
/*      */         
/* 2964 */         statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */ 
/*      */         
/* 2967 */         if ((Game.getCiv(iActiveCivID)).advisorMilitary.TaxEfficiency != 0.0F) {
/* 2968 */           menuElements.add(new ButtonStatsRectIMG_Bonuses_Right(Game.lang
/* 2969 */                 .get("TaxEfficiency") + "", "+" + 
/* 2970 */                 CFG.getPrecision2((Game.getCiv(iActiveCivID)).advisorMilitary.TaxEfficiency, 100) + "%", Images.tax, buttonX, buttonY + statsY, statW, statH, maxIconW));
/*      */ 
/*      */           
/* 2973 */           statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */         } 
/*      */         
/* 2976 */         if ((Game.getCiv(iActiveCivID)).advisorMilitary.ProvinceMaintenance != 0.0F) {
/* 2977 */           menuElements.add(new ButtonStatsRectIMG_Bonuses_Right(Game.lang
/* 2978 */                 .get("ProvinceMaintenance") + "", "" + 
/* 2979 */                 CFG.getPrecision2((Game.getCiv(iActiveCivID)).advisorMilitary.ProvinceMaintenance, 100) + "%", Images.gold, buttonX, buttonY + statsY, statW, statH, maxIconW));
/*      */ 
/*      */           
/* 2982 */           statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */         } 
/*      */         
/* 2985 */         if ((Game.getCiv(iActiveCivID)).advisorMilitary.GrowthRate != 0.0F) {
/* 2986 */           menuElements.add(new ButtonStatsRectIMG_Bonuses_Right(Game.lang
/* 2987 */                 .get("GrowthRate") + "", "+" + 
/* 2988 */                 CFG.getPrecision2((Game.getCiv(iActiveCivID)).advisorMilitary.GrowthRate, 100) + "%", Images.populationGrowth, buttonX, buttonY + statsY, statW, statH, maxIconW));
/*      */ 
/*      */           
/* 2991 */           statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */         } 
/*      */         
/* 2994 */         if ((Game.getCiv(iActiveCivID)).advisorMilitary.ConstructionCost != 0.0F) {
/* 2995 */           menuElements.add(new ButtonStatsRectIMG_Bonuses_Right(Game.lang
/* 2996 */                 .get("ConstructionCost") + "", "" + 
/* 2997 */                 CFG.getPrecision2((Game.getCiv(iActiveCivID)).advisorMilitary.ConstructionCost * 100.0F, 100) + "%", Images.construction, buttonX, buttonY + statsY, statW, statH, maxIconW));
/*      */ 
/*      */           
/* 3000 */           statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */         } 
/* 3002 */         if ((Game.getCiv(iActiveCivID)).advisorMilitary.AdministrationBuildingsCost != 0.0F) {
/* 3003 */           menuElements.add(new ButtonStatsRectIMG_Bonuses_Right(Game.lang
/* 3004 */                 .get("AdministrationBuildingsCost") + "", "" + 
/* 3005 */                 CFG.getPrecision2((Game.getCiv(iActiveCivID)).advisorMilitary.AdministrationBuildingsCost * 100.0F, 100) + "%", Images.construction, buttonX, buttonY + statsY, statW, statH, maxIconW));
/*      */ 
/*      */           
/* 3008 */           statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */         } 
/*      */         
/* 3011 */         if ((Game.getCiv(iActiveCivID)).advisorMilitary.EconomyBuildingsCost != 0.0F) {
/* 3012 */           menuElements.add(new ButtonStatsRectIMG_Bonuses_Right(Game.lang
/* 3013 */                 .get("EconomyBuildingsCost") + "", "" + 
/* 3014 */                 CFG.getPrecision2((Game.getCiv(iActiveCivID)).advisorMilitary.EconomyBuildingsCost * 100.0F, 100) + "%", Images.construction, buttonX, buttonY + statsY, statW, statH, maxIconW));
/*      */ 
/*      */           
/* 3017 */           statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */         } 
/* 3019 */         if ((Game.getCiv(iActiveCivID)).advisorMilitary.MilitaryBuildingsCost != 0.0F) {
/* 3020 */           menuElements.add(new ButtonStatsRectIMG_Bonuses_Right(Game.lang
/* 3021 */                 .get("MilitaryBuildingsCost") + "", "" + 
/* 3022 */                 CFG.getPrecision2((Game.getCiv(iActiveCivID)).advisorMilitary.MilitaryBuildingsCost * 100.0F, 100) + "%", Images.construction, buttonX, buttonY + statsY, statW, statH, maxIconW));
/*      */ 
/*      */           
/* 3025 */           statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */         } 
/*      */         
/* 3028 */         if ((Game.getCiv(iActiveCivID)).advisorMilitary.InvestInEconomyCost != 0.0F) {
/* 3029 */           menuElements.add(new ButtonStatsRectIMG_Bonuses_Right(Game.lang
/* 3030 */                 .get("InvestInEconomyCost") + "", "" + 
/* 3031 */                 CFG.getPrecision2((Game.getCiv(iActiveCivID)).advisorMilitary.InvestInEconomyCost * 100.0F, 100) + "%", Game_Calendar.IMG_ECONOMY_UP, buttonX, buttonY + statsY, statW, statH, maxIconW));
/*      */ 
/*      */           
/* 3034 */           statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */         } 
/*      */         
/* 3037 */         if ((Game.getCiv(iActiveCivID)).advisorMilitary.IncreaseTaxEfficiencyCost != 0.0F) {
/* 3038 */           menuElements.add(new ButtonStatsRectIMG_Bonuses_Right(Game.lang
/* 3039 */                 .get("IncreaseTaxEfficiencyCost") + "", "" + 
/* 3040 */                 CFG.getPrecision2((Game.getCiv(iActiveCivID)).advisorMilitary.IncreaseTaxEfficiencyCost * 100.0F, 100) + "%", Images.taxUp, buttonX, buttonY + statsY, statW, statH, maxIconW));
/*      */ 
/*      */           
/* 3043 */           statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */         } 
/*      */         
/* 3046 */         if ((Game.getCiv(iActiveCivID)).advisorMilitary.IncreaseGrowthRateCost != 0.0F) {
/* 3047 */           menuElements.add(new ButtonStatsRectIMG_Bonuses_Right(Game.lang
/* 3048 */                 .get("IncreaseGrowthRateCost") + "", "" + 
/* 3049 */                 CFG.getPrecision2((Game.getCiv(iActiveCivID)).advisorMilitary.IncreaseGrowthRateCost * 100.0F, 100) + "%", Images.populationUp, buttonX, buttonY + statsY, statW, statH, maxIconW));
/*      */ 
/*      */           
/* 3052 */           statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */         } 
/*      */         
/* 3055 */         if ((Game.getCiv(iActiveCivID)).advisorMilitary.DevelopInfrastructureCost != 0.0F) {
/* 3056 */           menuElements.add(new ButtonStatsRectIMG_Bonuses_Right(Game.lang
/* 3057 */                 .get("DevelopInfrastructureCost") + "", "" + 
/* 3058 */                 CFG.getPrecision2((Game.getCiv(iActiveCivID)).advisorMilitary.DevelopInfrastructureCost * 100.0F, 100) + "%", Images.infrastructureUp, buttonX, buttonY + statsY, statW, statH, maxIconW));
/*      */ 
/*      */           
/* 3061 */           statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */         } 
/*      */ 
/*      */         
/* 3065 */         if ((Game.getCiv(iActiveCivID)).advisorMilitary.ProductionEfficiency != 0.0F) {
/* 3066 */           menuElements.add(new ButtonStatsRectIMG_Bonuses_Right(Game.lang
/* 3067 */                 .get("ProductionEfficiency") + "", "+" + 
/* 3068 */                 CFG.getPrecision2((Game.getCiv(iActiveCivID)).advisorMilitary.ProductionEfficiency, 100) + "%", Images.goods, buttonX, buttonY + statsY, statW, statH, maxIconW));
/*      */ 
/*      */           
/* 3071 */           statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */         } 
/*      */         
/* 3074 */         if ((Game.getCiv(iActiveCivID)).advisorMilitary.Research != 0.0F) {
/* 3075 */           menuElements.add(new ButtonStatsRectIMG_Bonuses_Right(Game.lang
/* 3076 */                 .get("ResearchPerMonth") + "", "+" + 
/* 3077 */                 CFG.getPrecision2((Game.getCiv(iActiveCivID)).advisorMilitary.Research, 100), Game_Calendar.IMG_TECHNOLOGY, buttonX, buttonY + statsY, statW, statH, maxIconW));
/*      */ 
/*      */           
/* 3080 */           statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */         } 
/*      */         
/* 3083 */         if ((Game.getCiv(iActiveCivID)).advisorMilitary.MonthlyLegacy != 0.0F) {
/* 3084 */           menuElements.add(new ButtonStatsRectIMG_Bonuses_Right(Game.lang
/* 3085 */                 .get("MonthlyLegacy") + "", "+" + 
/* 3086 */                 CFG.getPrecision2((Game.getCiv(iActiveCivID)).advisorMilitary.MonthlyLegacy, 100), Images.legacy, buttonX, buttonY + statsY, statW, statH, maxIconW));
/*      */ 
/*      */           
/* 3089 */           statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */         } 
/*      */         
/* 3092 */         if ((Game.getCiv(iActiveCivID)).advisorMilitary.GeneralAttack != 0.0F) {
/* 3093 */           menuElements.add(new ButtonStatsRectIMG_Bonuses_Right(Game.lang
/* 3094 */                 .get("GeneralsAttack") + "", "+" + 
/* 3095 */                 CFG.getPrecision2((Game.getCiv(iActiveCivID)).advisorMilitary.GeneralAttack, 100), Images.attack, buttonX, buttonY + statsY, statW, statH, maxIconW));
/*      */ 
/*      */           
/* 3098 */           statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */         } 
/*      */         
/* 3101 */         if ((Game.getCiv(iActiveCivID)).advisorMilitary.GeneralDefense != 0.0F) {
/* 3102 */           menuElements.add(new ButtonStatsRectIMG_Bonuses_Right(Game.lang
/* 3103 */                 .get("GeneralsDefense") + "", "+" + 
/* 3104 */                 CFG.getPrecision2((Game.getCiv(iActiveCivID)).advisorMilitary.GeneralDefense, 100), Images.defense, buttonX, buttonY + statsY, statW, statH, maxIconW));
/*      */ 
/*      */           
/* 3107 */           statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */         } 
/*      */         
/* 3110 */         if ((Game.getCiv(iActiveCivID)).advisorMilitary.ArmyMaintenance != 0.0F) {
/* 3111 */           menuElements.add(new ButtonStatsRectIMG_Bonuses_Right(Game.lang
/* 3112 */                 .get("ArmyMaintenance") + "", "" + 
/* 3113 */                 CFG.getPrecision2((Game.getCiv(iActiveCivID)).advisorMilitary.ArmyMaintenance, 100) + "%", Images.armyMaintenance, buttonX, buttonY + statsY, statW, statH, maxIconW));
/*      */ 
/*      */           
/* 3116 */           statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */         } 
/*      */         
/* 3119 */         if ((Game.getCiv(iActiveCivID)).advisorMilitary.RecruitArmyCost != 0.0F) {
/* 3120 */           menuElements.add(new ButtonStatsRectIMG_Bonuses_Right(Game.lang
/* 3121 */                 .get("ArmyRecruitmentCost") + "", "" + 
/* 3122 */                 CFG.getPrecision2((Game.getCiv(iActiveCivID)).advisorMilitary.RecruitArmyCost, 100) + "%", Images.gold, buttonX, buttonY + statsY, statW, statH, maxIconW));
/*      */ 
/*      */           
/* 3125 */           statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */         } 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/* 3131 */         if ((Game.getCiv(iActiveCivID)).advisorMilitary.ConstructionTime != 0.0F) {
/* 3132 */           menuElements.add(new ButtonStatsRectIMG_Bonuses_Right(Game.lang
/* 3133 */                 .get("ConstructionTime") + "", "" + 
/* 3134 */                 CFG.getPrecision2((Game.getCiv(iActiveCivID)).advisorMilitary.ConstructionTime * 100.0F, 100) + "%", Images.buildTime, buttonX, buttonY + statsY, statW, statH, maxIconW));
/*      */ 
/*      */           
/* 3137 */           statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */         } 
/*      */         
/* 3140 */         if ((Game.getCiv(iActiveCivID)).advisorMilitary.IncreaseManpowerCost != 0.0F) {
/* 3141 */           menuElements.add(new ButtonStatsRectIMG_Bonuses_Right(Game.lang
/* 3142 */                 .get("IncreaseManpowerCost") + "", "" + 
/* 3143 */                 CFG.getPrecision2((Game.getCiv(iActiveCivID)).advisorMilitary.IncreaseManpowerCost, 100) + "%", Game_Calendar.IMG_MANPOWER_UP, buttonX, buttonY + statsY, statW, statH, maxIconW));
/*      */ 
/*      */           
/* 3146 */           statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */         } 
/*      */         
/* 3149 */         if ((Game.getCiv(iActiveCivID)).advisorMilitary.RecruitmentTime != 0.0F) {
/* 3150 */           menuElements.add(new ButtonStatsRectIMG_Bonuses_Right(Game.lang
/* 3151 */                 .get("RecruitmentTime") + "", "" + 
/* 3152 */                 CFG.getPrecision2((Game.getCiv(iActiveCivID)).advisorMilitary.RecruitmentTime, 100) + "%", Game_Calendar.IMG_MANPOWER_TIME, buttonX, buttonY + statsY, statW, statH, maxIconW));
/*      */ 
/*      */           
/* 3155 */           statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */         } 
/*      */         
/* 3158 */         if ((Game.getCiv(iActiveCivID)).advisorMilitary.LoanInterest != 0.0F) {
/* 3159 */           menuElements.add(new ButtonStatsRectIMG_Bonuses_Right(Game.lang
/* 3160 */                 .get("LoanInterest") + "", "" + 
/* 3161 */                 CFG.getPrecision2((Game.getCiv(iActiveCivID)).advisorMilitary.LoanInterest, 100) + "%", Images.loan, buttonX, buttonY + statsY, statW, statH, maxIconW));
/*      */ 
/*      */           
/* 3164 */           statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */         } 
/*      */         
/* 3167 */         if ((Game.getCiv(iActiveCivID)).advisorMilitary.CoreCost != 0.0F) {
/* 3168 */           menuElements.add(new ButtonStatsRectIMG_Bonuses_Right(Game.lang
/* 3169 */                 .get("CoreConstruction") + "", "" + 
/* 3170 */                 CFG.getPrecision2((Game.getCiv(iActiveCivID)).advisorMilitary.CoreCost, 100) + "%", Images.core, buttonX, buttonY + statsY, statW, statH, maxIconW));
/*      */ 
/*      */           
/* 3173 */           statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */         } 
/*      */         
/* 3176 */         if ((Game.getCiv(iActiveCivID)).advisorMilitary.ReligionCost != 0.0F) {
/* 3177 */           menuElements.add(new ButtonStatsRectIMG_Bonuses_Right(Game.lang
/* 3178 */                 .get("ReligionConversionCost") + "", "" + 
/* 3179 */                 CFG.getPrecision2((Game.getCiv(iActiveCivID)).advisorMilitary.ReligionCost, 100) + "%", Images.religion, buttonX, buttonY + statsY, statW, statH, maxIconW));
/*      */ 
/*      */           
/* 3182 */           statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */         } 
/*      */         
/* 3185 */         if ((Game.getCiv(iActiveCivID)).advisorMilitary.IncomeProduction != 0.0F) {
/* 3186 */           menuElements.add(new ButtonStatsRectIMG_Bonuses_Right(Game.lang
/* 3187 */                 .get("IncomeProduction") + "", "+" + 
/* 3188 */                 CFG.getPrecision2((Game.getCiv(iActiveCivID)).advisorMilitary.IncomeProduction, 100) + "%", Images.goods, buttonX, buttonY + statsY, statW, statH, maxIconW));
/*      */ 
/*      */           
/* 3191 */           statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */         } 
/*      */         
/* 3194 */         if ((Game.getCiv(iActiveCivID)).advisorMilitary.MaxManpower != 0.0F) {
/* 3195 */           menuElements.add(new ButtonStatsRectIMG_Bonuses_Right(Game.lang
/* 3196 */                 .get("MaximumManpower") + "", "+" + 
/* 3197 */                 (int)(Game.getCiv(iActiveCivID)).advisorMilitary.MaxManpower, Game_Calendar.IMG_MANPOWER_UP, buttonX, buttonY + statsY, statW, statH, maxIconW));
/*      */ 
/*      */           
/* 3200 */           statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */         } 
/*      */         
/* 3203 */         if ((Game.getCiv(iActiveCivID)).advisorMilitary.UnitsAttack != 0.0F) {
/* 3204 */           menuElements.add(new ButtonStatsRectIMG_Bonuses_Right(Game.lang
/* 3205 */                 .get("UnitsAttack") + "", "+" + 
/* 3206 */                 CFG.getPrecision2((Game.getCiv(iActiveCivID)).advisorMilitary.UnitsAttack, 100), Images.attack, buttonX, buttonY + statsY, statW, statH, maxIconW));
/*      */ 
/*      */           
/* 3209 */           statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */         } 
/*      */         
/* 3212 */         if ((Game.getCiv(iActiveCivID)).advisorMilitary.UnitsDefense != 0.0F) {
/* 3213 */           menuElements.add(new ButtonStatsRectIMG_Bonuses_Right(Game.lang
/* 3214 */                 .get("UnitsDefense") + "", "+" + 
/* 3215 */                 CFG.getPrecision2((Game.getCiv(iActiveCivID)).advisorMilitary.UnitsDefense, 100), Images.defense, buttonX, buttonY + statsY, statW, statH, maxIconW));
/*      */ 
/*      */           
/* 3218 */           statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */         } 
/*      */         
/* 3221 */         if ((Game.getCiv(iActiveCivID)).advisorMilitary.RegimentsLimit != 0) {
/* 3222 */           menuElements.add(new ButtonStatsRectIMG_Bonuses_Right(Game.lang
/* 3223 */                 .get("RegimentsLimit") + "", "+" + 
/* 3224 */                 CFG.getPrecision2((Game.getCiv(iActiveCivID)).advisorMilitary.RegimentsLimit, 1), Images.regimentsLimit, buttonX, buttonY + statsY, statW, statH, maxIconW));
/*      */ 
/*      */           
/* 3227 */           statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */         } 
/*      */         
/* 3230 */         if ((Game.getCiv(iActiveCivID)).advisorMilitary.ImproveRelationsModifier != 0.0F) {
/* 3231 */           menuElements.add(new ButtonStatsRectIMG_Bonuses_Right(Game.lang
/* 3232 */                 .get("ImproveRelationsModifier") + "", "+" + 
/* 3233 */                 CFG.getPrecision2((Game.getCiv(iActiveCivID)).advisorMilitary.ImproveRelationsModifier, 100) + "%", Images.relations, buttonX, buttonY + statsY, statW, statH, maxIconW));
/*      */ 
/*      */           
/* 3236 */           statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */         } 
/*      */         
/* 3239 */         if ((Game.getCiv(iActiveCivID)).advisorMilitary.ArmyMovementSpeed != 0.0F) {
/* 3240 */           menuElements.add(new ButtonStatsRectIMG_Bonuses_Right(Game.lang
/* 3241 */                 .get("ArmyMovementSpeed") + "", "+" + 
/* 3242 */                 CFG.getPrecision2((Game.getCiv(iActiveCivID)).advisorMilitary.ArmyMovementSpeed, 100) + "%", Images.movementSpeed, buttonX, buttonY + statsY, statW, statH, maxIconW));
/*      */ 
/*      */           
/* 3245 */           statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */         } 
/*      */         
/* 3248 */         if ((Game.getCiv(iActiveCivID)).advisorMilitary.SiegeEffectiveness != 0.0F) {
/* 3249 */           menuElements.add(new ButtonStatsRectIMG_Bonuses_Right(Game.lang
/* 3250 */                 .get("SiegeEffectiveness") + "", "+" + 
/* 3251 */                 CFG.getPrecision2((Game.getCiv(iActiveCivID)).advisorMilitary.SiegeEffectiveness * 100.0F, 100) + "%", Images.siege, buttonX, buttonY + statsY, statW, statH, maxIconW));
/*      */ 
/*      */           
/* 3254 */           statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */         } 
/*      */         
/* 3257 */         buttonX = paddingLeft;
/*      */       } 
/*      */       
/* 3260 */       menuElements.add(new Text_StaticBG_ID_FlagCiv_SpecialEmpty(CFG.PADDING + Images.boxTitleBORDERWIDTH, buttonY - CFG.PADDING, menuWidth - (CFG.PADDING + Images.boxTitleBORDERWIDTH) * 2, ButtonAdvisor.getButtonHeight() + CFG.PADDING * 2));
/*      */       
/* 3262 */       buttonY += CFG.PADDING;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/* 3423 */       buttonY += ButtonAdvisor.getButtonHeight() + CFG.PADDING;
/*      */ 
/*      */       
/* 3426 */       if (iActiveCivID == Game.player.iCivID || Game.SPECTATOR_MODE) {
/* 3427 */         menuElements.add(new Text_Title_v2_TextLR(Game.lang.get("BattleTactics"), CFG.BUTTON_WIDTH / 4, Images.boxTitleBORDERWIDTH, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 4, "")
/*      */             {
/*      */               public void buildElementHover() {
/* 3430 */                 List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 3431 */                 List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */                 
/* 3433 */                 nData.add(new MenuElement_HoverElement_Type_Text_Desc(Game.lang.get("BattleTacticsDesc"), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 3434 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 3435 */                 nData.clear();
/*      */                 
/* 3437 */                 this.menuElementHover = new MenuElement_Hover(nElements);
/*      */               }
/*      */             });
/* 3440 */         buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */         
/* 3442 */         buttonX = paddingLeft;
/*      */         
/* 3444 */         menuElements.add(new ButtonCurrentSituation(Game.lang.get(GameValues.battleTactics.BATTLE_TACTICS[Game.getCiv(iActiveCivID).getBattleTacticsID()]), Images.battle, paddingLeft, buttonY, menuWidth - paddingLeft * 2 - CFG.BUTTON_HEIGHT2 * 2 - CFG.PADDING * 2, CFG.BUTTON_HEIGHT2, ImageManager.getImage(Images.gold).getWidth() + CFG.PADDING * 4, true)
/*      */             {
/*      */               public void actionElement() {
/* 3447 */                 if (Game.menuManager.getVisibleInGame_PopUp() && MenuManager.IN_GAME_POP_UP_MENU_ID == 26) {
/* 3448 */                   Game.menuManager.setVisibleInGame_PopUp(false);
/*      */                 } else {
/* 3450 */                   Game.menuManager.rebuildInGame_BattleTactics();
/*      */                 } 
/*      */               }
/*      */ 
/*      */               
/*      */               public void buildElementHover() {
/* 3456 */                 List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 3457 */                 List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */                 
/* 3459 */                 nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("BattleTactics"), Colors.HOVER_GOLD));
/* 3460 */                 nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.battle, CFG.PADDING, 0));
/* 3461 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 3462 */                 nData.clear();
/*      */ 
/*      */                 
/* 3465 */                 nData.add(new MenuElement_HoverElement_Type_Text_Desc(Game.lang.get("BattleTacticsDesc"), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 3466 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 3467 */                 nData.clear();
/*      */                 
/* 3469 */                 nData.add(new MenuElement_HoverElement_Type_Line());
/* 3470 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 3471 */                 nData.clear();
/*      */                 
/* 3473 */                 nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("UnitsAttack") + ": ", (
/* 3474 */                       (GameValues.battleTactics.BATTLE_TACTICS_ATTACK[Game.getCiv(InGame_Court.iActiveCivID).getBattleTacticsID()] > 0) ? "+" : "") + GameValues.battleTactics.BATTLE_TACTICS_ATTACK[Game.getCiv(InGame_Court.iActiveCivID).getBattleTacticsID()], Images.attack, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, 
/* 3475 */                       (GameValues.battleTactics.BATTLE_TACTICS_ATTACK[Game.getCiv(InGame_Court.iActiveCivID).getBattleTacticsID()] == 0) ? Colors.HOVER_NEUTRAL : ((GameValues.battleTactics.BATTLE_TACTICS_ATTACK[Game.getCiv(InGame_Court.iActiveCivID).getBattleTacticsID()] > 0) ? Colors.COLOR_TEXT_MODIFIER_POSITIVE : Colors.COLOR_TEXT_MODIFIER_NEGATIVE)));
/* 3476 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 3477 */                 nData.clear();
/*      */ 
/*      */                 
/* 3480 */                 nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("UnitsDefense") + ": ", (
/* 3481 */                       (GameValues.battleTactics.BATTLE_TACTICS_DEFENSE[Game.getCiv(InGame_Court.iActiveCivID).getBattleTacticsID()] > 0) ? "+" : "") + GameValues.battleTactics.BATTLE_TACTICS_DEFENSE[Game.getCiv(InGame_Court.iActiveCivID).getBattleTacticsID()], Images.defense, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, 
/* 3482 */                       (GameValues.battleTactics.BATTLE_TACTICS_DEFENSE[Game.getCiv(InGame_Court.iActiveCivID).getBattleTacticsID()] == 0) ? Colors.HOVER_NEUTRAL : ((GameValues.battleTactics.BATTLE_TACTICS_DEFENSE[Game.getCiv(InGame_Court.iActiveCivID).getBattleTacticsID()] > 0) ? Colors.COLOR_TEXT_MODIFIER_POSITIVE : Colors.COLOR_TEXT_MODIFIER_NEGATIVE)));
/* 3483 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 3484 */                 nData.clear();
/*      */                 
/* 3486 */                 this.menuElementHover = new MenuElement_Hover(nElements);
/*      */               }
/*      */             });
/* 3489 */         buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*      */         
/* 3491 */         menuElements.add(new TextIcon2_Value(((GameValues.battleTactics.BATTLE_TACTICS_ATTACK[Game.getCiv(iActiveCivID).getBattleTacticsID()] > 0) ? "+" : "") + GameValues.battleTactics.BATTLE_TACTICS_ATTACK[Game.getCiv(iActiveCivID).getBattleTacticsID()], Images.attack, buttonX, buttonY, CFG.BUTTON_HEIGHT2, CFG.BUTTON_HEIGHT2, Game.getCiv(iActiveCivID).getBattleTacticsID())
/*      */             {
/*      */               public void buildElementHover() {
/* 3494 */                 List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 3495 */                 List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */                 
/* 3497 */                 nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("UnitsAttack") + ": ", (
/* 3498 */                       (GameValues.battleTactics.BATTLE_TACTICS_ATTACK[Game.getCiv(InGame_Court.iActiveCivID).getBattleTacticsID()] > 0) ? "+" : "") + GameValues.battleTactics.BATTLE_TACTICS_ATTACK[Game.getCiv(InGame_Court.iActiveCivID).getBattleTacticsID()], Images.attack, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, 
/* 3499 */                       (GameValues.battleTactics.BATTLE_TACTICS_ATTACK[Game.getCiv(InGame_Court.iActiveCivID).getBattleTacticsID()] == 0) ? Colors.HOVER_NEUTRAL : ((GameValues.battleTactics.BATTLE_TACTICS_ATTACK[Game.getCiv(InGame_Court.iActiveCivID).getBattleTacticsID()] > 0) ? Colors.COLOR_TEXT_MODIFIER_POSITIVE : Colors.COLOR_TEXT_MODIFIER_NEGATIVE)));
/* 3500 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 3501 */                 nData.clear();
/*      */                 
/* 3503 */                 this.menuElementHover = new MenuElement_Hover(nElements);
/*      */               }
/*      */ 
/*      */               
/*      */               protected Color getColor(boolean isActive) {
/* 3508 */                 if (getIsHovered()) {
/* 3509 */                   return super.getColor(isActive);
/*      */                 }
/*      */                 
/* 3512 */                 return (GameValues.battleTactics.BATTLE_TACTICS_ATTACK[getCurrent()] == 0) ? Colors.HOVER_NEUTRAL : ((GameValues.battleTactics.BATTLE_TACTICS_ATTACK[getCurrent()] > 0) ? Colors.COLOR_TEXT_MODIFIER_POSITIVE : Colors.COLOR_TEXT_MODIFIER_NEGATIVE);
/*      */               }
/*      */             });
/* 3515 */         buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*      */         
/* 3517 */         menuElements.add(new TextIcon2_Value(((GameValues.battleTactics.BATTLE_TACTICS_DEFENSE[Game.getCiv(iActiveCivID).getBattleTacticsID()] > 0) ? "+" : "") + GameValues.battleTactics.BATTLE_TACTICS_DEFENSE[Game.getCiv(iActiveCivID).getBattleTacticsID()], Images.defense, buttonX, buttonY, CFG.BUTTON_HEIGHT2, CFG.BUTTON_HEIGHT2, Game.getCiv(iActiveCivID).getBattleTacticsID())
/*      */             {
/*      */               public void buildElementHover() {
/* 3520 */                 List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 3521 */                 List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */                 
/* 3523 */                 nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("UnitsDefense") + ": ", (
/* 3524 */                       (GameValues.battleTactics.BATTLE_TACTICS_DEFENSE[Game.getCiv(InGame_Court.iActiveCivID).getBattleTacticsID()] > 0) ? "+" : "") + GameValues.battleTactics.BATTLE_TACTICS_DEFENSE[Game.getCiv(InGame_Court.iActiveCivID).getBattleTacticsID()], Images.defense, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, 
/* 3525 */                       (GameValues.battleTactics.BATTLE_TACTICS_DEFENSE[Game.getCiv(InGame_Court.iActiveCivID).getBattleTacticsID()] == 0) ? Colors.HOVER_NEUTRAL : ((GameValues.battleTactics.BATTLE_TACTICS_DEFENSE[Game.getCiv(InGame_Court.iActiveCivID).getBattleTacticsID()] > 0) ? Colors.COLOR_TEXT_MODIFIER_POSITIVE : Colors.COLOR_TEXT_MODIFIER_NEGATIVE)));
/* 3526 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 3527 */                 nData.clear();
/*      */                 
/* 3529 */                 this.menuElementHover = new MenuElement_Hover(nElements);
/*      */               }
/*      */ 
/*      */               
/*      */               protected Color getColor(boolean isActive) {
/* 3534 */                 if (getIsHovered()) {
/* 3535 */                   return super.getColor(isActive);
/*      */                 }
/*      */                 
/* 3538 */                 return (GameValues.battleTactics.BATTLE_TACTICS_DEFENSE[getCurrent()] == 0) ? Colors.HOVER_NEUTRAL : ((GameValues.battleTactics.BATTLE_TACTICS_DEFENSE[getCurrent()] > 0) ? Colors.COLOR_TEXT_MODIFIER_POSITIVE : Colors.COLOR_TEXT_MODIFIER_NEGATIVE);
/*      */               }
/*      */             });
/* 3541 */         buttonX = paddingLeft;
/*      */         
/* 3543 */         buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */       } 
/*      */       
/* 3546 */       if (iActiveCivID == Game.player.iCivID) {
/* 3547 */         menuElements.add(new Text_Title_v2_TextLR(Game.lang.get("Military"), CFG.BUTTON_WIDTH / 4, Images.boxTitleBORDERWIDTH, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 4, ""));
/* 3548 */         buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/* 3586 */         menuElements.add(new ButtonCurrentSituation(Game.lang.get("Armies") + ": " + Game.lang.get("Colors"), Images.brush, paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.BUTTON_HEIGHT2, ImageManager.getImage(Images.gold).getWidth() + CFG.PADDING * 4, true)
/*      */             {
/*      */               public void actionElement() {
/* 3589 */                 Game.menuManager.hideCourtCiv();
/* 3590 */                 Game.menuManager.rebuildInGame_CustomizeArmy();
/*      */               }
/*      */ 
/*      */               
/*      */               public void buildElementHover() {
/* 3595 */                 List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 3596 */                 List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */                 
/* 3598 */                 nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("Armies") + ": " + Game.lang.get("Colors"), Colors.HOVER_GOLD));
/* 3599 */                 nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.brush, CFG.PADDING, 0));
/* 3600 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 3601 */                 nData.clear();
/*      */                 
/* 3603 */                 this.menuElementHover = new MenuElement_Hover(nElements, true);
/*      */               }
/*      */             });
/* 3606 */         buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */         
/* 3608 */         if (GameValues.colonization.ALLOW_COLONIZATION_BY_SPENDING_GOLD || (GameValues.colonization.ALLOW_COLONIZATION_BY_SPENDING_GOLD_PLAYER_TRIBAL && (Game.ideologiesManager.getIdeology(Game.getCiv(Game.player.iCivID).getIdeologyID())).TRIBAL)) {
/* 3609 */           menuElements.add(new Text_Title_v2_TextLR(Game.lang.get("Colonization"), CFG.BUTTON_WIDTH / 4, Images.boxTitleBORDERWIDTH, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 4, ""));
/* 3610 */           buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */           
/* 3612 */           menuElements.add(new ButtonCurrentSituation(Game.lang.get("Colonize") + ": " + Game.lang.get("ChooseAProvince"), Images.populationGrowth, paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.BUTTON_HEIGHT2, ImageManager.getImage(Images.gold).getWidth() + CFG.PADDING * 4, true)
/*      */               {
/*      */                 public void actionElement() {
/* 3615 */                   if ((Game.getCiv(Game.player.iCivID)).fGold < GameValues.colonization.ALLOW_COLONIZATION_BY_SPENDING_GOLD_COST) {
/* 3616 */                     Game.menuManager.addToast_Error(Game.lang.get("InsufficientGold") + ": " + CFG.getPrecision2(GameValues.colonization.ALLOW_COLONIZATION_BY_SPENDING_GOLD_COST, 1), Images.gold);
/*      */                   }
/*      */                   
/* 3619 */                   if (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_COLONIZE_CHOOSE_PROVINCE) {
/* 3620 */                     Game.mapModes.setActiveViewID(Game.mapModes.MODE_DEFAULT);
/*      */                   } else {
/*      */                     
/* 3623 */                     Game.gameActiveProvince.resetLastActiveProvince();
/* 3624 */                     Game.setActiveProvinceID(-1);
/* 3625 */                     Game.menuManager.setVisibleInGame_ProvinceInfo(false);
/*      */                     
/* 3627 */                     Game.mapModes.setActiveViewID(Game.mapModes.MODE_COLONIZE_CHOOSE_PROVINCE);
/*      */                   } 
/*      */                 }
/*      */ 
/*      */                 
/*      */                 protected Color getColor(boolean isActive) {
/* 3633 */                   if (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_COLONIZE_CHOOSE_PROVINCE) {
/* 3634 */                     return Colors.HOVER_GOLD;
/*      */                   }
/*      */                   
/* 3637 */                   return super.getColor(isActive);
/*      */                 }
/*      */ 
/*      */                 
/*      */                 public void buildElementHover() {
/* 3642 */                   List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 3643 */                   List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */                   
/* 3645 */                   nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("Colonize") + ": " + Game.lang.get("ChooseAProvince"), Colors.HOVER_GOLD));
/* 3646 */                   nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.populationGrowth, CFG.PADDING, 0));
/* 3647 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 3648 */                   nData.clear();
/*      */                   
/* 3650 */                   nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Cost") + ": ", "" + CFG.getPrecision2(GameValues.colonization.ALLOW_COLONIZATION_BY_SPENDING_GOLD_COST, 100), Images.gold, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 3651 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 3652 */                   nData.clear();
/*      */                   
/* 3654 */                   this.menuElementHover = new MenuElement_Hover(nElements);
/*      */                 }
/*      */               });
/* 3657 */           buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */         }
/*      */       
/*      */       } 
/* 3661 */     } else if (modeID == 11) {
/*      */ 
/*      */       
/* 3664 */       menuElements.add(new ButtonCurrentSituation(Game.lang.get("Back"), Images.council, paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.BUTTON_HEIGHT4, ImageManager.getImage(Images.gold).getWidth() + CFG.PADDING * 4, true)
/*      */           {
/*      */             public int getSFX() {
/* 3667 */               return SoundsManager.SOUND_CLICK_TOP;
/*      */             }
/*      */ 
/*      */             
/*      */             public void actionElement() {
/* 3672 */               InGame_Court.modeID = 1;
/*      */               
/* 3674 */               InGame_Court.iActiveCivID = Game.player.iCivID;
/* 3675 */               Game.menuManager.rebuildInGame_Court();
/* 3676 */               Game.menuManager.setVisibleInGame_Court(true);
/*      */               
/* 3678 */               InGame_Court.lTime = 0L;
/*      */               
/* 3680 */               Game.setRegroupArmyMode(false);
/*      */             }
/*      */ 
/*      */             
/*      */             public void buildElementHover() {
/* 3685 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 3686 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */               
/* 3688 */               nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get(Game_Ages.getVassals()), Colors.HOVER_GOLD));
/* 3689 */               nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.council, CFG.PADDING, 0));
/* 3690 */               nElements.add(new MenuElement_HoverElement(nData));
/* 3691 */               nData.clear();
/*      */               
/* 3693 */               this.menuElementHover = new MenuElement_Hover(nElements, true);
/*      */             }
/*      */           });
/* 3696 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */       
/* 3698 */       menuElements.add(new Text_Title_v2_TextLR(Game.lang.get(Game_Ages.getReleaseAVassal()), CFG.BUTTON_WIDTH / 4, Images.boxTitleBORDERWIDTH, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 4, ""));
/* 3699 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */ 
/*      */       
/* 3702 */       int tempElementsBefore = menuElements.size();
/*      */       
/* 3704 */       List<Game.VassalsToRelease> listRelease = Game.getVassalsToRelease(iActiveCivID);
/*      */       
/* 3706 */       if (listRelease.size() > 0) {
/* 3707 */         int r0W0 = (int)((menuWidth - paddingLeft * 2 - CFG.PADDING) * 0.25F);
/* 3708 */         int r0W = (int)((menuWidth - paddingLeft * 2 - CFG.PADDING) * 0.75F);
/*      */         
/* 3710 */         int buttonH = CFG.isDesktop() ? CFG.BUTTON_HEIGHT3 : CFG.BUTTON_HEIGHT2;
/*      */         
/* 3712 */         while (listRelease.size() > 0) {
/* 3713 */           int bestID = 0;
/*      */           
/* 3715 */           for (int i = listRelease.size() - 1; i > 0; i--) {
/* 3716 */             if (CFG.compareAlphabetic_TwoString(Game.getCiv(((Game.VassalsToRelease)listRelease.get(bestID)).iCivID).getCivName(), Game.getCiv(((Game.VassalsToRelease)listRelease.get(i)).iCivID).getCivName())) {
/* 3717 */               bestID = i;
/*      */             }
/*      */           } 
/*      */           
/* 3721 */           menuElements.add(new Text_StaticBG_ID_FlagCiv("" + Game.getCiv(((Game.VassalsToRelease)listRelease.get(bestID)).iCivID).getCivName(), CFG.FONT_REGULAR_SMALL, CFG.PADDING * 2, buttonX, buttonY, r0W, buttonH, ((Game.VassalsToRelease)listRelease.get(bestID)).iCivID)
/*      */               {
/*      */                 public void actionElement() {
/* 3724 */                   InGame_ReleaseAVassal.buildData(Game.player.iCivID, getCurrent());
/* 3725 */                   InGame_ReleaseAVassal.buildData_MapMode(Game.player.iCivID, getCurrent());
/* 3726 */                   Game.menuManager.rebuildInGame_ReleaseAVassal();
/*      */                   
/* 3728 */                   Game.mapModes.setActiveViewID(Game.mapModes.MODE_RELEASE_VASSAL);
/*      */                 }
/*      */ 
/*      */                 
/*      */                 public void buildElementHover() {
/* 3733 */                   List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 3734 */                   List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */                   
/* 3736 */                   nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get(Game_Ages.getReleaseAVassal()), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 3737 */                   nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.vassal, CFG.PADDING, 0));
/* 3738 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 3739 */                   nData.clear();
/*      */                   
/* 3741 */                   nData.add(new MenuElement_HoverElement_Type_Flag(getCurrent(), 0, CFG.PADDING));
/* 3742 */                   nData.add(new MenuElement_HoverElement_Type_Text(getText(), CFG.FONT_REGULAR_SMALL, Colors.HOVER_LEFT));
/* 3743 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 3744 */                   nData.clear();
/*      */                   
/* 3746 */                   nData.add(new MenuElement_HoverElement_Type_Line());
/* 3747 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 3748 */                   nData.clear();
/*      */ 
/*      */                   
/* 3751 */                   List<Integer> tProvinces = Game.getVassalsToRelease_Provinces(InGame_Court.iActiveCivID, getCurrent());
/*      */ 
/*      */                   
/* 3754 */                   for (int i = 0; i < 10 && tProvinces.size() > 0; i++) {
/* 3755 */                     int bestID = 0;
/*      */                     
/* 3757 */                     for (int j = tProvinces.size() - 1; j > 0; j--) {
/* 3758 */                       if (Game.getProvince(((Integer)tProvinces.get(bestID)).intValue()).getPopulationTotal() < Game.getProvince(((Integer)tProvinces.get(j)).intValue()).getPopulationTotal()) {
/* 3759 */                         bestID = j;
/*      */                       }
/*      */                     } 
/*      */                     
/* 3763 */                     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.getProvince(((Integer)tProvinces.get(bestID)).intValue()).getProvinceName() + "  ", CFG.getNumberWithSpaces("" + Game.getProvince(((Integer)tProvinces.get(bestID)).intValue()).getPopulationTotal()), Images.population, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.COLOR_POPULATION));
/* 3764 */                     nElements.add(new MenuElement_HoverElement(nData));
/* 3765 */                     nData.clear();
/*      */                     
/* 3767 */                     tProvinces.remove(bestID);
/*      */                   } 
/*      */                   
/* 3770 */                   this.menuElementHover = new MenuElement_Hover(nElements);
/*      */                 }
/*      */               });
/* 3773 */           buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*      */           
/* 3775 */           menuElements.add(new Text_StaticBG_ID_Special("" + ((Game.VassalsToRelease)listRelease.get(bestID)).iNumOfProvinces, CFG.FONT_REGULAR_SMALL, -1, buttonX, buttonY, r0W0, buttonH, ((Game.VassalsToRelease)listRelease.get(bestID)).iCivID)
/*      */               {
/*      */                 public void buildElementHover() {
/* 3778 */                   List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 3779 */                   List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */                   
/* 3781 */                   nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Provinces") + ": ", getText(), Images.provinces, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 3782 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 3783 */                   nData.clear();
/*      */                   
/* 3785 */                   this.menuElementHover = new MenuElement_Hover(nElements);
/*      */                 }
/*      */               });
/* 3788 */           buttonX = paddingLeft;
/* 3789 */           buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */           
/* 3791 */           listRelease.remove(bestID);
/*      */         } 
/*      */       } 
/*      */ 
/*      */       
/* 3796 */       if (tempElementsBefore == menuElements.size()) {
/* 3797 */         menuElements.add(new Text_StaticBG(Game.lang.get("None"), CFG.FONT_REGULAR, -1, paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.BUTTON_HEIGHT2));
/* 3798 */         buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */       
/*      */       }
/*      */     
/*      */     }
/* 3803 */     else if (modeID == 1) {
/*      */ 
/*      */       
/* 3806 */       menuElements.add(new ButtonCurrentSituation(Game.lang.get(Game_Ages.getReleaseAVassal()), Images.vassal, paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.BUTTON_HEIGHT4, ImageManager.getImage(Images.gold).getWidth() + CFG.PADDING * 4, true)
/*      */           {
/*      */             public int getSFX() {
/* 3809 */               return SoundsManager.SOUND_CLICK_TOP;
/*      */             }
/*      */ 
/*      */             
/*      */             public void actionElement() {
/* 3814 */               InGame_Court.modeID = 11;
/*      */               
/* 3816 */               InGame_Court.iActiveCivID = Game.player.iCivID;
/* 3817 */               Game.menuManager.rebuildInGame_Court();
/* 3818 */               Game.menuManager.setVisibleInGame_Court(true);
/*      */               
/* 3820 */               InGame_Court.lTime = 0L;
/*      */               
/* 3822 */               Game.setRegroupArmyMode(false);
/*      */             }
/*      */ 
/*      */             
/*      */             public void buildElementHover() {
/* 3827 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 3828 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */               
/* 3830 */               nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get(Game_Ages.getReleaseAVassal()), Colors.HOVER_GOLD));
/* 3831 */               nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.vassal, CFG.PADDING, 0));
/* 3832 */               nElements.add(new MenuElement_HoverElement(nData));
/* 3833 */               nData.clear();
/*      */               
/* 3835 */               this.menuElementHover = new MenuElement_Hover(nElements, true);
/*      */             }
/*      */           });
/* 3838 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */       
/* 3840 */       if (Game.getCiv(Game.player.iCivID).getPuppetOfCivID() != Game.player.iCivID) {
/* 3841 */         menuElements.add(new Text_Title_v2_TextLR(Game.lang.get(Game_Ages.getLord()), CFG.BUTTON_WIDTH / 4, Images.boxTitleBORDERWIDTH, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 4, ""));
/* 3842 */         buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */         
/* 3844 */         int buttonH2 = CFG.isDesktop() ? CFG.BUTTON_HEIGHT3 : CFG.BUTTON_HEIGHT2;
/*      */         
/* 3846 */         int statsRightW = (menuWidth - paddingLeft * 2 - CFG.PADDING * 6) / 7;
/* 3847 */         int statsRightH = CFG.BUTTON_HEIGHT;
/*      */         
/* 3849 */         int emptyBGH = buttonH2 + CFG.PADDING + statsRightH;
/*      */         
/* 3851 */         int nCivID = Game.getCiv(Game.player.iCivID).getPuppetOfCivID();
/*      */         
/* 3853 */         menuElements.add(new Text_StaticBG_ID_FlagCiv_SpecialCiv(Game.getCiv(nCivID).getCivName(), CFG.FONT_REGULAR, CFG.PADDING * 2, paddingLeft, buttonY, menuWidth - paddingLeft * 2, buttonH2, nCivID, Images.population, CFG.getNumberWithSpaces("" + Game.getCiv(nCivID).getPopulationTotal()))
/*      */             {
/*      */               public void actionElement() {
/* 3856 */                 if (Game.getCiv(getCurrent()).getCapitalProvinceID() >= 0 && Game.getProvince(Game.getCiv(getCurrent()).getCapitalProvinceID()).getCivID() == getCurrent()) {
/* 3857 */                   if (Game.iActiveProvince >= 0 && Game.getProvince(Game.iActiveProvince).getCivID() == getCurrent()) {
/* 3858 */                     Game.menuManager.hideCourtCiv();
/* 3859 */                     Game.menuManager.setVisibleInGame_Civ(false);
/*      */                     
/* 3861 */                     Game.menuManager.rebuildInGame_Civ();
/*      */                   } else {
/*      */                     
/* 3864 */                     Game.mapCoords.centerToProvinceID(Game.getCiv(getCurrent()).getCapitalProvinceID());
/*      */                     
/* 3866 */                     Game.setActiveProvinceID(Game.getCiv(getCurrent()).getCapitalProvinceID());
/* 3867 */                     ProvinceBorderManager.action.setProvinceID(Game.iActiveProvince);
/*      */                   } 
/*      */                 }
/*      */               }
/*      */ 
/*      */               
/*      */               public void buildElementHover() {
/* 3874 */                 List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 3875 */                 List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */                 
/* 3877 */                 nData.add(new MenuElement_HoverElement_Type_FlagCiv_Title(this.id, Game.getProvince(Game.getCiv(this.id).getCapitalProvinceID()).getProvinceName()));
/* 3878 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 3879 */                 nData.clear();
/*      */                 
/* 3881 */                 nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Population") + ": ", CFG.getNumberWithSpaces("" + Game.getCiv(this.id).getPopulationTotal()), Images.population, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.COLOR_POPULATION));
/* 3882 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 3883 */                 nData.clear();
/*      */                 
/* 3885 */                 this.menuElementHover = new MenuElement_Hover(nElements);
/*      */               }
/*      */ 
/*      */               
/*      */               public Color getColor2(boolean isActive) {
/* 3890 */                 return Colors.getColorPopulation(isActive, getIsHovered());
/*      */               }
/*      */             });
/* 3893 */         buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight();
/*      */         
/* 3895 */         buttonX = paddingLeft;
/* 3896 */         menuElements.add(new TextIcon2_Value(Game.lang.get("Tribute"), CFG.FONT_REGULAR_SMALL, Images.tax, buttonX, buttonY, statsRightW * 2 + CFG.PADDING, statsRightH, nCivID)
/*      */             {
/*      */               public void buildElementHover() {
/* 3899 */                 List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 3900 */                 List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */                 
/* 3902 */                 nData.add(new MenuElement_HoverElement_Type_FlagCiv_Title(this.id, Game.getProvince(Game.getCiv(this.id).getCapitalProvinceID()).getProvinceName()));
/* 3903 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 3904 */                 nData.clear();
/*      */                 
/* 3906 */                 nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Tribute"), "", Images.gold, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 3907 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 3908 */                 nData.clear();
/*      */                 
/* 3910 */                 this.menuElementHover = new MenuElement_Hover(nElements);
/*      */               }
/*      */             });
/* 3913 */         buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*      */         
/* 3915 */         menuElements.add(new TextIcon2_Value("" + CFG.getPrecision2(Game.getIncomeFromVassal(nCivID, Game.player.iCivID, (Game.getCiv(nCivID)).diplomacy.getVassal_TributeLevel(Game.player.iCivID)), 100), CFG.FONT_REGULAR_SMALL, Images.gold, buttonX, buttonY, statsRightW * 2 + CFG.PADDING, statsRightH, nCivID)
/*      */             {
/*      */               public void buildElementHover() {
/* 3918 */                 List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 3919 */                 List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */                 
/* 3921 */                 nData.add(new MenuElement_HoverElement_Type_FlagCiv_Title(this.id, Game.getProvince(Game.getCiv(this.id).getCapitalProvinceID()).getProvinceName()));
/* 3922 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 3923 */                 nData.clear();
/*      */                 
/* 3925 */                 nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Tribute") + ": ", CFG.getPrecision2(GameValues.vassal.VASSAL_INCOME_TO_LORD[(Game.getCiv(this.id)).diplomacy.getVassal_TributeLevel(Game.player.iCivID)] * 100.0F, 10) + "%", Images.gold, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 3926 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 3927 */                 nData.clear();
/*      */                 
/* 3929 */                 nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Gold") + ": ", Game.lang.get("XPerMonth", "" + CFG.getPrecision2(Game.getIncomeFromVassal(this.id, Game.player.iCivID, (Game.getCiv(this.id)).diplomacy.getVassal_TributeLevel(Game.player.iCivID)), 100)), Images.gold, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 3930 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 3931 */                 nData.clear();
/*      */                 
/* 3933 */                 this.menuElementHover = new MenuElement_Hover(nElements);
/*      */               }
/*      */             });
/* 3936 */         buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*      */ 
/*      */         
/* 3939 */         menuElements.add(new TextIcon2_Value(Game.lang.get("Manpower"), CFG.FONT_REGULAR_SMALL, Game_Calendar.IMG_MANPOWER, buttonX, buttonY, statsRightW * 2 + CFG.PADDING, statsRightH, nCivID)
/*      */             {
/*      */               public void buildElementHover() {
/* 3942 */                 List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 3943 */                 List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */                 
/* 3945 */                 nData.add(new MenuElement_HoverElement_Type_FlagCiv_Title(this.id, Game.getProvince(Game.getCiv(this.id).getCapitalProvinceID()).getProvinceName()));
/* 3946 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 3947 */                 nData.clear();
/*      */                 
/* 3949 */                 nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Manpower"), "", Game_Calendar.IMG_MANPOWER, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 3950 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 3951 */                 nData.clear();
/*      */                 
/* 3953 */                 this.menuElementHover = new MenuElement_Hover(nElements);
/*      */               }
/*      */             });
/* 3956 */         buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*      */ 
/*      */         
/* 3959 */         double tVal = Game.getManpowerFromVassal_INFO(nCivID, Game.player.iCivID, (Game.getCiv(nCivID)).diplomacy.getVassal_ManpowerLevel(Game.player.iCivID));
/* 3960 */         menuElements.add(new TextIcon2_Value("" + CFG.getPrecision2(tVal, 1), CFG.FONT_REGULAR_SMALL, Game_Calendar.IMG_MANPOWER_UP, buttonX, buttonY, statsRightW, statsRightH, nCivID)
/*      */             {
/*      */               public void buildElementHover() {
/* 3963 */                 List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 3964 */                 List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */                 
/* 3966 */                 nData.add(new MenuElement_HoverElement_Type_FlagCiv_Title(this.id, Game.getProvince(Game.getCiv(this.id).getCapitalProvinceID()).getProvinceName()));
/* 3967 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 3968 */                 nData.clear();
/*      */                 
/* 3970 */                 nData.add(new MenuElement_HoverElement_Type_FlagTitle(this.id, 0, CFG.PADDING));
/* 3971 */                 nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.getCiv(this.id).getCivName(), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 3972 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 3973 */                 nData.clear();
/*      */                 
/* 3975 */                 double tVal = Game.getManpowerFromVassal_INFO(this.id, Game.player.iCivID, (Game.getCiv(this.id)).diplomacy.getVassal_ManpowerLevel(Game.player.iCivID));
/* 3976 */                 nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("MaximumManpower") + ": ", ((tVal > 0.0D) ? "+" : "") + CFG.getPrecision2(tVal, 1), Game_Calendar.IMG_MANPOWER, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 3977 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 3978 */                 nData.clear();
/*      */                 
/* 3980 */                 this.menuElementHover = new MenuElement_Hover(nElements);
/*      */               }
/*      */             });
/* 3983 */         buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*      */ 
/*      */         
/* 3986 */         buttonX = paddingLeft;
/* 3987 */         buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */         
/* 3989 */         menuElements.add(new Text_StaticBG_ID_FlagCiv_SpecialEmpty(paddingLeft2, buttonY - emptyBGH, menuWidth - paddingLeft2 * 2, emptyBGH));
/*      */         
/* 3991 */         buttonY += CFG.PADDING;
/*      */       } 
/*      */       
/* 3994 */       menuElements.add(new Text_Title_v2_TextLR(Game.lang.get(Game_Ages.getManageVassals()), CFG.BUTTON_WIDTH / 4, Images.boxTitleBORDERWIDTH, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 4, "" + CFG.getNumberWithSpaces("" + (Game.getCiv(Game.player.iCivID)).diplomacy.iVassalsSize)));
/* 3995 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */       
/* 3997 */       int tempElementsBefore = menuElements.size();
/*      */       
/*      */       try {
/* 4000 */         if ((Game.getCiv(Game.player.iCivID)).diplomacy.iVassalsSize > 0) {
/*      */           
/* 4002 */           Graph_Vertical.graphCivs.clear();
/* 4003 */           for (int a = 0; a < (Game.getCiv(Game.player.iCivID)).diplomacy.iVassalsSize; a++) {
/* 4004 */             Graph_Vertical.graphCivs.add(Integer.valueOf(((Vassal)(Game.getCiv(Game.player.iCivID)).diplomacy.lVassals.get(a)).c));
/*      */           }
/*      */           
/* 4007 */           if (Graph_Vertical.graphCivs.size() == 1 || GameValues.court.COUNCIL_VIEW_VASSAL_GRAPH_INCLUDE_PLAYER) {
/* 4008 */             Graph_Vertical.graphCivs.add(Integer.valueOf(Game.player.iCivID));
/*      */           }
/*      */           
/* 4011 */           if (!Graph_Vertical.graphCivs.isEmpty()) {
/* 4012 */             if (Game.oR.nextInt(100) < 50) {
/*      */ 
/*      */               
/* 4015 */               Graph_Vertical graphVertical = new Graph_Vertical(Graph_Vertical_Data_Type.CIVS_LIST_PROVINCES, Game.lang.get("Civilizations"), Game.lang.get("Civilizations"), paddingLeft, buttonY, menuWidth - paddingLeft * 2, (int)(menuWidth * 0.35F), true)
/*      */                 {
/*      */                 
/*      */                 };
/*      */ 
/*      */               
/* 4021 */               menuElements.add(graphVertical);
/*      */             }
/*      */             else {
/*      */               
/* 4025 */               Graph_Vertical graphVertical = new Graph_Vertical(Graph_Vertical_Data_Type.CIVS_LIST_POPULATION, Game.lang.get("Civilizations"), Game.lang.get("Civilizations"), paddingLeft, buttonY, menuWidth - paddingLeft * 2, (int)(menuWidth * 0.35F), true)
/*      */                 {
/*      */                 
/*      */                 };
/*      */ 
/*      */               
/* 4031 */               menuElements.add(graphVertical);
/*      */             } 
/*      */ 
/*      */             
/* 4035 */             buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight();
/*      */           } 
/*      */ 
/*      */ 
/*      */ 
/*      */           
/* 4041 */           int buttonH2 = CFG.isDesktop() ? CFG.BUTTON_HEIGHT3 : CFG.BUTTON_HEIGHT2;
/*      */           
/* 4043 */           int statsRightW = (menuWidth - paddingLeft * 2 - CFG.PADDING * 6) / 7;
/* 4044 */           int statsRightH = CFG.BUTTON_HEIGHT;
/*      */           
/* 4046 */           int emptyBGH = buttonH2 + CFG.PADDING * 2 + statsRightH * 2;
/*      */ 
/*      */           
/* 4049 */           float goldFromVassals = 0.0F;
/* 4050 */           float manpowerFromVassals = 0.0F;
/*      */ 
/*      */           
/* 4053 */           for (int i = 0; i < (Game.getCiv(Game.player.iCivID)).diplomacy.iVassalsSize; i++) {
/* 4054 */             goldFromVassals += Game.getIncomeFromVassal(Game.player.iCivID, ((Vassal)(Game.getCiv(Game.player.iCivID)).diplomacy.lVassals.get(i)).c, ((Vassal)(Game.getCiv(Game.player.iCivID)).diplomacy.lVassals.get(i)).tL);
/* 4055 */             manpowerFromVassals = (float)(manpowerFromVassals + Game.getManpowerFromVassal_INFO(Game.player.iCivID, ((Vassal)(Game.getCiv(Game.player.iCivID)).diplomacy.lVassals.get(i)).c, ((Vassal)(Game.getCiv(Game.player.iCivID)).diplomacy.lVassals.get(i)).mL));
/*      */           } 
/*      */           
/* 4058 */           int maxIconW = ImageManager.getImage(Images.gold).getWidth();
/* 4059 */           int statW = (menuWidth - paddingLeft * 2 - CFG.PADDING) / 2;
/* 4060 */           int statH = CFG.TEXT_HEIGHT + CFG.PADDING * 4;
/*      */           
/* 4062 */           menuElements.add(new ButtonStatsRectIMG_Bonuses("", (
/*      */                 
/* 4064 */                 (goldFromVassals > 0.0F) ? "+" : "") + CFG.getPrecision2(goldFromVassals, 100), Images.gold, buttonX, buttonY, statW, statH, maxIconW)
/*      */               {
/*      */ 
/*      */                 
/*      */                 public void buildElementHover()
/*      */                 {
/* 4070 */                   List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 4071 */                   List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */                   
/* 4073 */                   nData.add(new MenuElement_HoverElement_Type_FlagCiv_Title(Game.player.iCivID, Game.lang.get("Lord")));
/* 4074 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 4075 */                   nData.clear();
/*      */                   
/* 4077 */                   nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("MonthlyIncome") + ": ", "" + this.sText2, Images.gold, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_POSITIVE));
/* 4078 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 4079 */                   nData.clear();
/*      */                   
/* 4081 */                   this.menuElementHover = new MenuElement_Hover(nElements);
/*      */                 }
/*      */ 
/*      */                 
/*      */                 public String getTextToDraw() {
/* 4086 */                   if (InGame_Court.UPDATE_INCOME_MANPOWER_FROM_VASSAL) {
/* 4087 */                     float goldFromVassals = 0.0F;
/*      */                     
/* 4089 */                     for (int i = 0; i < (Game.getCiv(Game.player.iCivID)).diplomacy.iVassalsSize; i++) {
/* 4090 */                       goldFromVassals += Game.getIncomeFromVassal(Game.player.iCivID, ((Vassal)(Game.getCiv(Game.player.iCivID)).diplomacy.lVassals.get(i)).c, ((Vassal)(Game.getCiv(Game.player.iCivID)).diplomacy.lVassals.get(i)).tL);
/*      */                     }
/*      */                     
/* 4093 */                     setText2(((goldFromVassals > 0.0F) ? "+" : "") + CFG.getPrecision2(goldFromVassals, 100));
/*      */                     
/* 4095 */                     InGame_Court.UPDATE_INCOME_MANPOWER_FROM_VASSAL = false;
/*      */                   } 
/*      */                   
/* 4098 */                   return super.getTextToDraw();
/*      */                 }
/*      */               });
/*      */           
/* 4102 */           menuElements.add(new ButtonStatsRectIMG_Bonuses("", (
/*      */                 
/* 4104 */                 (manpowerFromVassals > 0.0F) ? "+" : "") + CFG.getPrecision2(manpowerFromVassals, 1), Game_Calendar.IMG_MANPOWER, buttonX + statW + CFG.PADDING, buttonY, statW, statH, maxIconW)
/*      */               {
/*      */ 
/*      */                 
/*      */                 public void buildElementHover()
/*      */                 {
/* 4110 */                   List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 4111 */                   List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */                   
/* 4113 */                   nData.add(new MenuElement_HoverElement_Type_FlagCiv_Title(Game.player.iCivID, Game.lang.get("Lord")));
/* 4114 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 4115 */                   nData.clear();
/*      */                   
/* 4117 */                   nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("MaximumManpower") + ": ", "" + this.sText2, Game_Calendar.IMG_MANPOWER, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_POSITIVE));
/* 4118 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 4119 */                   nData.clear();
/*      */                   
/* 4121 */                   this.menuElementHover = new MenuElement_Hover(nElements);
/*      */                 }
/*      */ 
/*      */                 
/*      */                 public String getTextToDraw() {
/* 4126 */                   if (InGame_Court.UPDATE_INCOME_MANPOWER_FROM_VASSAL) {
/* 4127 */                     float manpowerFromVassals = 0.0F;
/*      */                     
/* 4129 */                     for (int i = 0; i < (Game.getCiv(Game.player.iCivID)).diplomacy.iVassalsSize; i++) {
/* 4130 */                       manpowerFromVassals = (float)(manpowerFromVassals + Game.getManpowerFromVassal_INFO(Game.player.iCivID, ((Vassal)(Game.getCiv(Game.player.iCivID)).diplomacy.lVassals.get(i)).c, ((Vassal)(Game.getCiv(Game.player.iCivID)).diplomacy.lVassals.get(i)).mL));
/*      */                     }
/*      */                     
/* 4133 */                     setText2(((manpowerFromVassals > 0.0F) ? "+" : "") + CFG.getPrecision2(manpowerFromVassals, 1));
/*      */                   } 
/*      */                   
/* 4136 */                   return super.getTextToDraw();
/*      */                 }
/*      */               });
/* 4139 */           buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */           
/* 4141 */           List<Integer> tVassals = new ArrayList<>();
/*      */           
/* 4143 */           for (int j = 0; j < (Game.getCiv(Game.player.iCivID)).diplomacy.iVassalsSize; j++) {
/* 4144 */             if (Game.getCiv(((Vassal)(Game.getCiv(Game.player.iCivID)).diplomacy.lVassals.get(j)).c).getNumOfProvinces() > 0) {
/* 4145 */               tVassals.add(Integer.valueOf(j));
/*      */             }
/*      */           } 
/*      */           
/* 4149 */           while (!tVassals.isEmpty()) {
/* 4150 */             int bestID = 0;
/*      */ 
/*      */             
/* 4153 */             for (int k = tVassals.size() - 1; k > 0; k--) {
/* 4154 */               if (Game.getCiv(((Vassal)(Game.getCiv(Game.player.iCivID)).diplomacy.lVassals.get(((Integer)tVassals.get(k)).intValue())).c).getNumOfProvinces() > Game.getCiv(((Vassal)(Game.getCiv(Game.player.iCivID)).diplomacy.lVassals.get(((Integer)tVassals.get(bestID)).intValue())).c).getNumOfProvinces()) {
/* 4155 */                 bestID = k;
/*      */               }
/*      */             } 
/*      */             
/* 4159 */             if (Game.getCiv(((Vassal)(Game.getCiv(Game.player.iCivID)).diplomacy.lVassals.get(((Integer)tVassals.get(bestID)).intValue())).c).getNumOfProvinces() > 0) {
/*      */               
/* 4161 */               int nCivID = ((Vassal)(Game.getCiv(Game.player.iCivID)).diplomacy.lVassals.get(((Integer)tVassals.get(bestID)).intValue())).c;
/*      */               
/* 4163 */               menuElements.add(new Text_StaticBG_ID_FlagCiv_SpecialCiv(Game.getCiv(nCivID).getCivName(), CFG.FONT_REGULAR, CFG.PADDING * 2, paddingLeft, buttonY, menuWidth - paddingLeft * 2, buttonH2, nCivID, Images.population, CFG.getNumberWithSpaces("" + Game.getCiv(nCivID).getPopulationTotal()))
/*      */                   {
/*      */                     public void actionElement() {
/* 4166 */                       if (Game.getCiv(getCurrent()).getCapitalProvinceID() >= 0 && Game.getProvince(Game.getCiv(getCurrent()).getCapitalProvinceID()).getCivID() == getCurrent()) {
/* 4167 */                         if (Game.iActiveProvince >= 0 && Game.getProvince(Game.iActiveProvince).getCivID() == getCurrent()) {
/* 4168 */                           Game.menuManager.hideCourtCiv();
/* 4169 */                           Game.menuManager.setVisibleInGame_Civ(false);
/*      */                           
/* 4171 */                           Game.menuManager.rebuildInGame_Civ();
/*      */                         } else {
/*      */                           
/* 4174 */                           Game.mapCoords.centerToProvinceID(Game.getCiv(getCurrent()).getCapitalProvinceID());
/*      */                           
/* 4176 */                           Game.setActiveProvinceID(Game.getCiv(getCurrent()).getCapitalProvinceID());
/* 4177 */                           ProvinceBorderManager.action.setProvinceID(Game.iActiveProvince);
/*      */                         } 
/*      */                       }
/*      */                     }
/*      */ 
/*      */                     
/*      */                     public void buildElementHover() {
/* 4184 */                       List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 4185 */                       List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */                       
/* 4187 */                       nData.add(new MenuElement_HoverElement_Type_FlagCiv_Title(this.id, Game.getProvince(Game.getCiv(this.id).getCapitalProvinceID()).getProvinceName()));
/* 4188 */                       nElements.add(new MenuElement_HoverElement(nData));
/* 4189 */                       nData.clear();
/*      */                       
/* 4191 */                       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Population") + ": ", CFG.getNumberWithSpaces("" + Game.getCiv(this.id).getPopulationTotal()), Images.population, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.COLOR_POPULATION));
/* 4192 */                       nElements.add(new MenuElement_HoverElement(nData));
/* 4193 */                       nData.clear();
/*      */                       
/* 4195 */                       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Economy") + ": ", CFG.getPrecision2(Game.getCiv(this.id).getEconomyTotal(), 10), Game_Calendar.IMG_ECONOMY, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 4196 */                       nElements.add(new MenuElement_HoverElement(nData));
/* 4197 */                       nData.clear();
/*      */                       
/* 4199 */                       nData.add(new MenuElement_HoverElement_Type_Line());
/* 4200 */                       nElements.add(new MenuElement_HoverElement(nData));
/* 4201 */                       nData.clear();
/*      */                       
/* 4203 */                       float fGold = (Game.getCiv(this.id)).fTotalIncomePerMonth;
/*      */                       
/* 4205 */                       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Income") + ": ", CFG.getPrecision2(fGold, 10), Images.gold, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 4206 */                       nElements.add(new MenuElement_HoverElement(nData));
/* 4207 */                       nData.clear();
/*      */                       
/* 4209 */                       fGold = (Game.getCiv(this.id)).fTotalIncomePerMonth + (Game.getCiv(this.id)).civBonuses.MonthlyIncome - (Game.getCiv(this.id)).fTotalExpensesPerMonth;
/* 4210 */                       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Balance") + ": ", CFG.getPrecision2(fGold, 10), Images.gold, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 4211 */                       nElements.add(new MenuElement_HoverElement(nData));
/* 4212 */                       nData.clear();
/*      */                       
/* 4214 */                       nData.add(new MenuElement_HoverElement_Type_Line());
/* 4215 */                       nElements.add(new MenuElement_HoverElement(nData));
/* 4216 */                       nData.clear();
/*      */                       
/* 4218 */                       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Manpower") + ": ", CFG.getPrecision2((Game.getCiv(this.id)).fManpower, 1), Game_Calendar.IMG_MANPOWER, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 4219 */                       nElements.add(new MenuElement_HoverElement(nData));
/* 4220 */                       nData.clear();
/*      */                       
/* 4222 */                       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("MaximumManpower") + ": ", CFG.getPrecision2((Game.getCiv(this.id)).fManpowerMax, 1), Game_Calendar.IMG_MANPOWER, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 4223 */                       nElements.add(new MenuElement_HoverElement(nData));
/* 4224 */                       nData.clear();
/*      */                       
/* 4226 */                       this.menuElementHover = new MenuElement_Hover(nElements);
/*      */                     }
/*      */ 
/*      */                     
/*      */                     public Color getColor2(boolean isActive) {
/* 4231 */                       return Colors.getColorPopulation(isActive, getIsHovered());
/*      */                     }
/*      */                   });
/* 4234 */               buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight();
/*      */ 
/*      */               
/* 4237 */               buttonX = paddingLeft;
/* 4238 */               menuElements.add(new TextIcon2_Value(Game.lang.get("Tribute"), CFG.FONT_REGULAR_SMALL, Images.tax, buttonX, buttonY, statsRightW * 2 + CFG.PADDING, statsRightH, nCivID)
/*      */                   {
/*      */                     public void buildElementHover() {
/* 4241 */                       List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 4242 */                       List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */                       
/* 4244 */                       nData.add(new MenuElement_HoverElement_Type_FlagCiv_Title(this.id, Game.getProvince(Game.getCiv(this.id).getCapitalProvinceID()).getProvinceName()));
/* 4245 */                       nElements.add(new MenuElement_HoverElement(nData));
/* 4246 */                       nData.clear();
/*      */                       
/* 4248 */                       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Tribute"), "", Images.gold, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 4249 */                       nElements.add(new MenuElement_HoverElement(nData));
/* 4250 */                       nData.clear();
/*      */                       
/* 4252 */                       this.menuElementHover = new MenuElement_Hover(nElements);
/*      */                     }
/*      */                   });
/* 4255 */               buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*      */ 
/*      */               
/* 4258 */               menuElements.add(new TextIcon2_Value_Levels(Game.lang.get("Low"), CFG.FONT_REGULAR_SMALL, Images.gold, buttonX, buttonY, statsRightW, statsRightH, nCivID, 0)
/*      */                   {
/*      */                     public void actionElement() {
/* 4261 */                       (Game.getCiv(Game.player.iCivID)).diplomacy.setVassal_TributeLevel(this.id, this.iLevel, Game.player.iCivID);
/*      */                       
/* 4263 */                       Game.getCiv(this.id).updateTotalIncomePerMonth();
/* 4264 */                       Game.getCiv(Game.player.iCivID).updateTotalIncomePerMonth();
/*      */                       
/* 4266 */                       Game.getCiv(this.id).updateManpowerPerMonth();
/* 4267 */                       Game.getCiv(Game.player.iCivID).updateManpowerPerMonth();
/*      */                       
/* 4269 */                       InGame_Court.UPDATE_INCOME_MANPOWER_FROM_VASSAL = true;
/*      */                       
/* 4271 */                       MenuManager.addClickAnimation(new ClickAnimation(getPosX() + getWidth() / 2 + InGame_Court.this.getMenuPosX(), getPosY() + getHeight() / 2 + InGame_Court.this.getMenuPosY(), getWidth(), getHeight())
/*      */                           {
/*      */                             public Color getColor() {
/* 4274 */                               return Colors.HOVER_GOLD;
/*      */                             }
/*      */                           });
/*      */                     }
/*      */ 
/*      */                     
/*      */                     public void buildElementHover() {
/* 4281 */                       List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 4282 */                       List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */                       
/* 4284 */                       nData.add(new MenuElement_HoverElement_Type_FlagCiv_Title(this.id, Game.getProvince(Game.getCiv(this.id).getCapitalProvinceID()).getProvinceName()));
/* 4285 */                       nElements.add(new MenuElement_HoverElement(nData));
/* 4286 */                       nData.clear();
/*      */                       
/* 4288 */                       nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(getText(), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 4289 */                       nElements.add(new MenuElement_HoverElement(nData));
/* 4290 */                       nData.clear();
/*      */                       
/* 4292 */                       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Tribute") + ": ", CFG.getPrecision2(GameValues.vassal.VASSAL_INCOME_TO_LORD[this.iLevel] * 100.0F, 10) + "%", Images.gold, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 4293 */                       nElements.add(new MenuElement_HoverElement(nData));
/* 4294 */                       nData.clear();
/*      */                       
/* 4296 */                       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Gold") + ": ", Game.lang.get("XPerMonth", "" + CFG.getPrecision2(Game.getIncomeFromVassal(Game.player.iCivID, this.id, this.iLevel), 100)), Images.gold, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 4297 */                       nElements.add(new MenuElement_HoverElement(nData));
/* 4298 */                       nData.clear();
/*      */                       
/* 4300 */                       this.menuElementHover = new MenuElement_Hover(nElements);
/*      */                     }
/*      */ 
/*      */                     
/*      */                     public int getSFX() {
/* 4305 */                       return SoundsManager.SOUND_GOLD_LEVEL_0;
/*      */                     }
/*      */ 
/*      */                     
/*      */                     public boolean isLeveLActive() {
/* 4310 */                       return ((Game.getCiv(Game.player.iCivID)).diplomacy.getVassal_TributeLevel(this.id) == this.iLevel);
/*      */                     }
/*      */                   });
/* 4313 */               buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*      */               
/* 4315 */               menuElements.add(new TextIcon2_Value_Levels(Game.lang.get("Medium"), CFG.FONT_REGULAR_SMALL, Images.gold, buttonX, buttonY, statsRightW, statsRightH, nCivID, 1)
/*      */                   {
/*      */                     public void actionElement() {
/* 4318 */                       (Game.getCiv(Game.player.iCivID)).diplomacy.setVassal_TributeLevel(this.id, this.iLevel, Game.player.iCivID);
/*      */                       
/* 4320 */                       Game.getCiv(this.id).updateTotalIncomePerMonth();
/* 4321 */                       Game.getCiv(Game.player.iCivID).updateTotalIncomePerMonth();
/*      */                       
/* 4323 */                       Game.getCiv(this.id).updateManpowerPerMonth();
/* 4324 */                       Game.getCiv(Game.player.iCivID).updateManpowerPerMonth();
/*      */                       
/* 4326 */                       InGame_Court.UPDATE_INCOME_MANPOWER_FROM_VASSAL = true;
/*      */                       
/* 4328 */                       MenuManager.addClickAnimation(new ClickAnimation(getPosX() + getWidth() / 2 + InGame_Court.this.getMenuPosX(), getPosY() + getHeight() / 2 + InGame_Court.this.getMenuPosY(), getWidth(), getHeight())
/*      */                           {
/*      */                             public Color getColor() {
/* 4331 */                               return Colors.HOVER_GOLD;
/*      */                             }
/*      */                           });
/*      */                     }
/*      */ 
/*      */                     
/*      */                     public void buildElementHover() {
/* 4338 */                       List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 4339 */                       List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */                       
/* 4341 */                       nData.add(new MenuElement_HoverElement_Type_FlagCiv_Title(this.id, Game.getProvince(Game.getCiv(this.id).getCapitalProvinceID()).getProvinceName()));
/* 4342 */                       nElements.add(new MenuElement_HoverElement(nData));
/* 4343 */                       nData.clear();
/*      */                       
/* 4345 */                       nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(getText(), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 4346 */                       nElements.add(new MenuElement_HoverElement(nData));
/* 4347 */                       nData.clear();
/*      */                       
/* 4349 */                       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Tribute") + ": ", CFG.getPrecision2(GameValues.vassal.VASSAL_INCOME_TO_LORD[this.iLevel] * 100.0F, 10) + "%", Images.gold, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 4350 */                       nElements.add(new MenuElement_HoverElement(nData));
/* 4351 */                       nData.clear();
/*      */                       
/* 4353 */                       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Gold") + ": ", Game.lang.get("XPerMonth", "" + CFG.getPrecision2(Game.getIncomeFromVassal(Game.player.iCivID, this.id, this.iLevel), 100)), Images.gold, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 4354 */                       nElements.add(new MenuElement_HoverElement(nData));
/* 4355 */                       nData.clear();
/*      */                       
/* 4357 */                       this.menuElementHover = new MenuElement_Hover(nElements);
/*      */                     }
/*      */ 
/*      */                     
/*      */                     public int getSFX() {
/* 4362 */                       return SoundsManager.SOUND_GOLD_LEVEL_1;
/*      */                     }
/*      */ 
/*      */                     
/*      */                     public boolean isLeveLActive() {
/* 4367 */                       return ((Game.getCiv(Game.player.iCivID)).diplomacy.getVassal_TributeLevel(this.id) == this.iLevel);
/*      */                     }
/*      */                   });
/* 4370 */               buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*      */               
/* 4372 */               menuElements.add(new TextIcon2_Value_Levels(Game.lang.get("High"), CFG.FONT_REGULAR_SMALL, Images.gold, buttonX, buttonY, statsRightW, statsRightH, nCivID, 2)
/*      */                   {
/*      */                     public void actionElement() {
/* 4375 */                       (Game.getCiv(Game.player.iCivID)).diplomacy.setVassal_TributeLevel(this.id, this.iLevel, Game.player.iCivID);
/*      */                       
/* 4377 */                       Game.getCiv(this.id).updateTotalIncomePerMonth();
/* 4378 */                       Game.getCiv(Game.player.iCivID).updateTotalIncomePerMonth();
/*      */                       
/* 4380 */                       Game.getCiv(this.id).updateManpowerPerMonth();
/* 4381 */                       Game.getCiv(Game.player.iCivID).updateManpowerPerMonth();
/*      */                       
/* 4383 */                       InGame_Court.UPDATE_INCOME_MANPOWER_FROM_VASSAL = true;
/*      */                       
/* 4385 */                       MenuManager.addClickAnimation(new ClickAnimation(getPosX() + getWidth() / 2 + InGame_Court.this.getMenuPosX(), getPosY() + getHeight() / 2 + InGame_Court.this.getMenuPosY(), getWidth(), getHeight())
/*      */                           {
/*      */                             public Color getColor() {
/* 4388 */                               return Colors.HOVER_GOLD;
/*      */                             }
/*      */                           });
/*      */                     }
/*      */ 
/*      */                     
/*      */                     public void buildElementHover() {
/* 4395 */                       List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 4396 */                       List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */                       
/* 4398 */                       nData.add(new MenuElement_HoverElement_Type_FlagCiv_Title(this.id, Game.getProvince(Game.getCiv(this.id).getCapitalProvinceID()).getProvinceName()));
/* 4399 */                       nElements.add(new MenuElement_HoverElement(nData));
/* 4400 */                       nData.clear();
/*      */                       
/* 4402 */                       nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(getText(), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 4403 */                       nElements.add(new MenuElement_HoverElement(nData));
/* 4404 */                       nData.clear();
/*      */                       
/* 4406 */                       nData.add(new MenuElement_HoverElement_Type_FlagTitle(Game.player.iCivID, 0, CFG.PADDING));
/* 4407 */                       nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.getCiv(Game.player.iCivID).getCivName(), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 4408 */                       nElements.add(new MenuElement_HoverElement(nData));
/* 4409 */                       nData.clear();
/*      */                       
/* 4411 */                       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Tribute") + ": ", CFG.getPrecision2(GameValues.vassal.VASSAL_INCOME_TO_LORD[this.iLevel] * 100.0F, 10) + "%", Images.gold, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 4412 */                       nElements.add(new MenuElement_HoverElement(nData));
/* 4413 */                       nData.clear();
/*      */                       
/* 4415 */                       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Gold") + ": ", Game.lang.get("XPerMonth", "" + CFG.getPrecision2(Game.getIncomeFromVassal(Game.player.iCivID, this.id, this.iLevel), 100)), Images.gold, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 4416 */                       nElements.add(new MenuElement_HoverElement(nData));
/* 4417 */                       nData.clear();
/*      */                       
/* 4419 */                       this.menuElementHover = new MenuElement_Hover(nElements);
/*      */                     }
/*      */ 
/*      */                     
/*      */                     public int getSFX() {
/* 4424 */                       return SoundsManager.SOUND_GOLD_LEVEL_2;
/*      */                     }
/*      */ 
/*      */                     
/*      */                     public boolean isLeveLActive() {
/* 4429 */                       return ((Game.getCiv(Game.player.iCivID)).diplomacy.getVassal_TributeLevel(this.id) == this.iLevel);
/*      */                     }
/*      */                   });
/* 4432 */               buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*      */               
/* 4434 */               menuElements.add(new TextIcon2_Value("" + CFG.getPrecision2(Game.getIncomeFromVassal(Game.player.iCivID, nCivID, (Game.getCiv(Game.player.iCivID)).diplomacy.getVassal_TributeLevel(nCivID)), 100), CFG.FONT_REGULAR_SMALL, Images.gold, buttonX, buttonY, statsRightW * 2 + CFG.PADDING, statsRightH, nCivID)
/*      */                   {
/*      */                     public void buildElementHover() {
/* 4437 */                       List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 4438 */                       List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */                       
/* 4440 */                       nData.add(new MenuElement_HoverElement_Type_FlagCiv_Title(this.id, Game.getProvince(Game.getCiv(this.id).getCapitalProvinceID()).getProvinceName()));
/* 4441 */                       nElements.add(new MenuElement_HoverElement(nData));
/* 4442 */                       nData.clear();
/*      */                       
/* 4444 */                       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Tribute") + ": ", CFG.getPrecision2(GameValues.vassal.VASSAL_INCOME_TO_LORD[(Game.getCiv(Game.player.iCivID)).diplomacy.getVassal_TributeLevel(this.id)] * 100.0F, 10) + "%", Images.gold, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 4445 */                       nElements.add(new MenuElement_HoverElement(nData));
/* 4446 */                       nData.clear();
/*      */                       
/* 4448 */                       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Gold") + ": ", Game.lang.get("XPerMonth", "" + CFG.getPrecision2(Game.getIncomeFromVassal(Game.player.iCivID, this.id, (Game.getCiv(Game.player.iCivID)).diplomacy.getVassal_TributeLevel(this.id)), 100)), Images.gold, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 4449 */                       nElements.add(new MenuElement_HoverElement(nData));
/* 4450 */                       nData.clear();
/*      */                       
/* 4452 */                       this.menuElementHover = new MenuElement_Hover(nElements);
/*      */                     }
/*      */                     
/* 4455 */                     int lastLevel = 0;
/*      */ 
/*      */                     
/*      */                     public void setCurrent(int nCurrent) {
/* 4459 */                       this.lastLevel = nCurrent;
/*      */                     }
/*      */ 
/*      */                     
/*      */                     public String getTextToDraw() {
/* 4464 */                       if (this.lastLevel != (Game.getCiv(Game.player.iCivID)).diplomacy.getVassal_TributeLevel(this.id)) {
/* 4465 */                         this.lastLevel = (Game.getCiv(Game.player.iCivID)).diplomacy.getVassal_TributeLevel(this.id);
/* 4466 */                         setText("" + CFG.getPrecision2(Game.getIncomeFromVassal(Game.player.iCivID, this.id, this.lastLevel), 100));
/*      */                       } 
/*      */                       
/* 4469 */                       return super.getTextToDraw();
/*      */                     }
/*      */                   });
/* 4472 */               ((MenuElement)menuElements.get(menuElements.size() - 1)).setCurrent((Game.getCiv(Game.player.iCivID)).diplomacy.getVassal_TributeLevel(nCivID));
/*      */ 
/*      */               
/* 4475 */               buttonX = paddingLeft;
/* 4476 */               buttonY += statsRightH + CFG.PADDING;
/*      */               
/* 4478 */               menuElements.add(new TextIcon2_Value(Game.lang.get("Manpower"), CFG.FONT_REGULAR_SMALL, Game_Calendar.IMG_MANPOWER, buttonX, buttonY, statsRightW * 2 + CFG.PADDING, statsRightH, nCivID)
/*      */                   {
/*      */                     public void buildElementHover() {
/* 4481 */                       List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 4482 */                       List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */                       
/* 4484 */                       nData.add(new MenuElement_HoverElement_Type_FlagCiv_Title(this.id, Game.getProvince(Game.getCiv(this.id).getCapitalProvinceID()).getProvinceName()));
/* 4485 */                       nElements.add(new MenuElement_HoverElement(nData));
/* 4486 */                       nData.clear();
/*      */                       
/* 4488 */                       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Manpower"), "", Game_Calendar.IMG_MANPOWER, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 4489 */                       nElements.add(new MenuElement_HoverElement(nData));
/* 4490 */                       nData.clear();
/*      */                       
/* 4492 */                       this.menuElementHover = new MenuElement_Hover(nElements);
/*      */                     }
/*      */                   });
/* 4495 */               buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*      */               
/* 4497 */               menuElements.add(new TextIcon2_Value_Levels(Game.lang.get("Low"), CFG.FONT_REGULAR_SMALL, Game_Calendar.IMG_MANPOWER, buttonX, buttonY, statsRightW, statsRightH, nCivID, 0)
/*      */                   {
/*      */                     public void actionElement() {
/* 4500 */                       (Game.getCiv(Game.player.iCivID)).diplomacy.setVassal_ManpowerLevel(this.id, this.iLevel, Game.player.iCivID);
/*      */                       
/* 4502 */                       Game.getCiv(this.id).updateTotalIncomePerMonth();
/* 4503 */                       Game.getCiv(Game.player.iCivID).updateTotalIncomePerMonth();
/*      */                       
/* 4505 */                       Game.getCiv(this.id).updateManpowerPerMonth();
/* 4506 */                       Game.getCiv(Game.player.iCivID).updateManpowerPerMonth();
/*      */                       
/* 4508 */                       InGame_Court.UPDATE_INCOME_MANPOWER_FROM_VASSAL = true;
/*      */                       
/* 4510 */                       MenuManager.addClickAnimation(new ClickAnimation(getPosX() + getWidth() / 2 + InGame_Court.this.getMenuPosX(), getPosY() + getHeight() / 2 + InGame_Court.this.getMenuPosY(), getWidth(), getHeight())
/*      */                           {
/*      */                             public Color getColor() {
/* 4513 */                               return DiplomacyManager.COLOR_WAR;
/*      */                             }
/*      */                           });
/*      */                     }
/*      */ 
/*      */                     
/*      */                     public void buildElementHover() {
/* 4520 */                       List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 4521 */                       List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */                       
/* 4523 */                       nData.add(new MenuElement_HoverElement_Type_FlagCiv_Title(this.id, Game.getProvince(Game.getCiv(this.id).getCapitalProvinceID()).getProvinceName()));
/* 4524 */                       nElements.add(new MenuElement_HoverElement(nData));
/* 4525 */                       nData.clear();
/*      */                       
/* 4527 */                       nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(getText(), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 4528 */                       nElements.add(new MenuElement_HoverElement(nData));
/* 4529 */                       nData.clear();
/*      */                       
/* 4531 */                       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Manpower") + ": ", CFG.getPrecision2(GameValues.vassal.VASSAL_MANPOWER_TO_LORD[this.iLevel] * 100.0F, 10) + "%", Game_Calendar.IMG_MANPOWER, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 4532 */                       nElements.add(new MenuElement_HoverElement(nData));
/* 4533 */                       nData.clear();
/*      */                       
/* 4535 */                       double tVal = Game.getManpowerFromVassal_INFO(Game.player.iCivID, this.id, this.iLevel);
/* 4536 */                       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("MaximumManpower") + ": ", ((tVal > 0.0D) ? "+" : "") + CFG.getPrecision2(tVal, 1), Game_Calendar.IMG_MANPOWER, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 4537 */                       nElements.add(new MenuElement_HoverElement(nData));
/* 4538 */                       nData.clear();
/*      */                       
/* 4540 */                       this.menuElementHover = new MenuElement_Hover(nElements);
/*      */                     }
/*      */ 
/*      */                     
/*      */                     public boolean isLeveLActive() {
/* 4545 */                       return ((Game.getCiv(Game.player.iCivID)).diplomacy.getVassal_ManpowerLevel(this.id) == this.iLevel);
/*      */                     }
/*      */                   });
/* 4548 */               buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*      */               
/* 4550 */               menuElements.add(new TextIcon2_Value_Levels(Game.lang.get("Medium"), CFG.FONT_REGULAR_SMALL, Game_Calendar.IMG_MANPOWER, buttonX, buttonY, statsRightW, statsRightH, nCivID, 1)
/*      */                   {
/*      */                     public void actionElement() {
/* 4553 */                       (Game.getCiv(Game.player.iCivID)).diplomacy.setVassal_ManpowerLevel(this.id, this.iLevel, Game.player.iCivID);
/*      */                       
/* 4555 */                       Game.getCiv(this.id).updateTotalIncomePerMonth();
/* 4556 */                       Game.getCiv(Game.player.iCivID).updateTotalIncomePerMonth();
/*      */                       
/* 4558 */                       Game.getCiv(this.id).updateManpowerPerMonth();
/* 4559 */                       Game.getCiv(Game.player.iCivID).updateManpowerPerMonth();
/*      */                       
/* 4561 */                       InGame_Court.UPDATE_INCOME_MANPOWER_FROM_VASSAL = true;
/*      */                       
/* 4563 */                       MenuManager.addClickAnimation(new ClickAnimation(getPosX() + getWidth() / 2 + InGame_Court.this.getMenuPosX(), getPosY() + getHeight() / 2 + InGame_Court.this.getMenuPosY(), getWidth(), getHeight())
/*      */                           {
/*      */                             public Color getColor() {
/* 4566 */                               return DiplomacyManager.COLOR_WAR;
/*      */                             }
/*      */                           });
/*      */                     }
/*      */ 
/*      */                     
/*      */                     public void buildElementHover() {
/* 4573 */                       List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 4574 */                       List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */                       
/* 4576 */                       nData.add(new MenuElement_HoverElement_Type_FlagCiv_Title(this.id, Game.getProvince(Game.getCiv(this.id).getCapitalProvinceID()).getProvinceName()));
/* 4577 */                       nElements.add(new MenuElement_HoverElement(nData));
/* 4578 */                       nData.clear();
/*      */                       
/* 4580 */                       nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("Medium"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 4581 */                       nElements.add(new MenuElement_HoverElement(nData));
/* 4582 */                       nData.clear();
/*      */                       
/* 4584 */                       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Manpower") + ": ", CFG.getPrecision2(GameValues.vassal.VASSAL_MANPOWER_TO_LORD[this.iLevel] * 100.0F, 10) + "%", Game_Calendar.IMG_MANPOWER, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 4585 */                       nElements.add(new MenuElement_HoverElement(nData));
/* 4586 */                       nData.clear();
/*      */                       
/* 4588 */                       double tVal = Game.getManpowerFromVassal_INFO(Game.player.iCivID, this.id, this.iLevel);
/* 4589 */                       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("MaximumManpower") + ": ", ((tVal > 0.0D) ? "+" : "") + CFG.getPrecision2(tVal, 1), Game_Calendar.IMG_MANPOWER, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 4590 */                       nElements.add(new MenuElement_HoverElement(nData));
/* 4591 */                       nData.clear();
/*      */                       
/* 4593 */                       this.menuElementHover = new MenuElement_Hover(nElements);
/*      */                     }
/*      */ 
/*      */                     
/*      */                     public boolean isLeveLActive() {
/* 4598 */                       return ((Game.getCiv(Game.player.iCivID)).diplomacy.getVassal_ManpowerLevel(this.id) == this.iLevel);
/*      */                     }
/*      */                   });
/* 4601 */               buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*      */               
/* 4603 */               menuElements.add(new TextIcon2_Value_Levels(Game.lang.get("High"), CFG.FONT_REGULAR_SMALL, Game_Calendar.IMG_MANPOWER, buttonX, buttonY, statsRightW, statsRightH, nCivID, 2)
/*      */                   {
/*      */                     public void actionElement() {
/* 4606 */                       (Game.getCiv(Game.player.iCivID)).diplomacy.setVassal_ManpowerLevel(this.id, this.iLevel, Game.player.iCivID);
/*      */                       
/* 4608 */                       Game.getCiv(this.id).updateTotalIncomePerMonth();
/* 4609 */                       Game.getCiv(Game.player.iCivID).updateTotalIncomePerMonth();
/*      */                       
/* 4611 */                       Game.getCiv(this.id).updateManpowerPerMonth();
/* 4612 */                       Game.getCiv(Game.player.iCivID).updateManpowerPerMonth();
/*      */                       
/* 4614 */                       InGame_Court.UPDATE_INCOME_MANPOWER_FROM_VASSAL = true;
/*      */                       
/* 4616 */                       MenuManager.addClickAnimation(new ClickAnimation(getPosX() + getWidth() / 2 + InGame_Court.this.getMenuPosX(), getPosY() + getHeight() / 2 + InGame_Court.this.getMenuPosY(), getWidth(), getHeight())
/*      */                           {
/*      */                             public Color getColor() {
/* 4619 */                               return DiplomacyManager.COLOR_WAR;
/*      */                             }
/*      */                           });
/*      */                     }
/*      */ 
/*      */                     
/*      */                     public void buildElementHover() {
/* 4626 */                       List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 4627 */                       List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */                       
/* 4629 */                       nData.add(new MenuElement_HoverElement_Type_FlagCiv_Title(this.id, Game.getProvince(Game.getCiv(this.id).getCapitalProvinceID()).getProvinceName()));
/* 4630 */                       nElements.add(new MenuElement_HoverElement(nData));
/* 4631 */                       nData.clear();
/*      */                       
/* 4633 */                       nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(getText(), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 4634 */                       nElements.add(new MenuElement_HoverElement(nData));
/* 4635 */                       nData.clear();
/*      */                       
/* 4637 */                       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Manpower") + ": ", CFG.getPrecision2(GameValues.vassal.VASSAL_MANPOWER_TO_LORD[this.iLevel] * 100.0F, 10) + "%", Game_Calendar.IMG_MANPOWER, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 4638 */                       nElements.add(new MenuElement_HoverElement(nData));
/* 4639 */                       nData.clear();
/*      */                       
/* 4641 */                       double tVal = Game.getManpowerFromVassal_INFO(Game.player.iCivID, this.id, this.iLevel);
/* 4642 */                       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("MaximumManpower") + ": ", ((tVal > 0.0D) ? "+" : "") + CFG.getPrecision2(tVal, 1), Game_Calendar.IMG_MANPOWER, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 4643 */                       nElements.add(new MenuElement_HoverElement(nData));
/* 4644 */                       nData.clear();
/*      */                       
/* 4646 */                       this.menuElementHover = new MenuElement_Hover(nElements);
/*      */                     }
/*      */ 
/*      */                     
/*      */                     public boolean isLeveLActive() {
/* 4651 */                       return ((Game.getCiv(Game.player.iCivID)).diplomacy.getVassal_ManpowerLevel(this.id) == this.iLevel);
/*      */                     }
/*      */                   });
/* 4654 */               buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*      */               
/* 4656 */               double tVal = Game.getManpowerFromVassal_INFO(Game.player.iCivID, nCivID, (Game.getCiv(Game.player.iCivID)).diplomacy.getVassal_ManpowerLevel(nCivID));
/* 4657 */               menuElements.add(new TextIcon2_Value("" + CFG.getPrecision2(tVal, 1), CFG.FONT_REGULAR_SMALL, Game_Calendar.IMG_MANPOWER_UP, buttonX, buttonY, statsRightW, statsRightH, nCivID)
/*      */                   {
/*      */                     public void buildElementHover() {
/* 4660 */                       List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 4661 */                       List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */                       
/* 4663 */                       nData.add(new MenuElement_HoverElement_Type_FlagCiv_Title(this.id, Game.getProvince(Game.getCiv(this.id).getCapitalProvinceID()).getProvinceName()));
/* 4664 */                       nElements.add(new MenuElement_HoverElement(nData));
/* 4665 */                       nData.clear();
/*      */                       
/* 4667 */                       nData.add(new MenuElement_HoverElement_Type_FlagTitle(Game.player.iCivID, 0, CFG.PADDING));
/* 4668 */                       nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.getCiv(Game.player.iCivID).getCivName(), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 4669 */                       nElements.add(new MenuElement_HoverElement(nData));
/* 4670 */                       nData.clear();
/*      */                       
/* 4672 */                       double tVal = Game.getManpowerFromVassal_INFO(Game.player.iCivID, this.id, (Game.getCiv(Game.player.iCivID)).diplomacy.getVassal_ManpowerLevel(this.id));
/* 4673 */                       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("MaximumManpower") + ": ", ((tVal > 0.0D) ? "+" : "") + CFG.getPrecision2(tVal, 1), Game_Calendar.IMG_MANPOWER, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 4674 */                       nElements.add(new MenuElement_HoverElement(nData));
/* 4675 */                       nData.clear();
/*      */                       
/* 4677 */                       this.menuElementHover = new MenuElement_Hover(nElements);
/*      */                     }
/*      */                     
/* 4680 */                     int lastLevel = 0;
/*      */ 
/*      */                     
/*      */                     public void setCurrent(int nCurrent) {
/* 4684 */                       this.lastLevel = nCurrent;
/*      */                     }
/*      */ 
/*      */                     
/*      */                     public String getTextToDraw() {
/* 4689 */                       if (this.lastLevel != (Game.getCiv(Game.player.iCivID)).diplomacy.getVassal_ManpowerLevel(this.id)) {
/* 4690 */                         this.lastLevel = (Game.getCiv(Game.player.iCivID)).diplomacy.getVassal_ManpowerLevel(this.id);
/* 4691 */                         setText("" + CFG.getPrecision2(Game.getManpowerFromVassal_INFO(Game.player.iCivID, this.id, this.lastLevel), 1));
/*      */                       } 
/*      */                       
/* 4694 */                       return super.getTextToDraw();
/*      */                     }
/*      */                   });
/* 4697 */               ((MenuElement)menuElements.get(menuElements.size() - 1)).setCurrent((Game.getCiv(Game.player.iCivID)).diplomacy.getVassal_ManpowerLevel(nCivID));
/* 4698 */               buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*      */ 
/*      */               
/* 4701 */               menuElements.add(new TextIcon2_Value_Levels(Game.lang.get("Wars"), CFG.FONT_REGULAR_SMALL, Images.war, buttonX, buttonY, statsRightW, statsRightH, nCivID, (Game.getCiv(Game.player.iCivID)).diplomacy.getVassal_CanDeclareWar(nCivID) ? 1 : 0)
/*      */                   {
/*      */                     public void actionElement() {
/* 4704 */                       (Game.getCiv(Game.player.iCivID)).diplomacy.setVassal_CanDeclareWar(this.id, !(Game.getCiv(Game.player.iCivID)).diplomacy.getVassal_CanDeclareWar(this.id), Game.player.iCivID);
/*      */                       
/* 4706 */                       this.iLevel = (Game.getCiv(Game.player.iCivID)).diplomacy.getVassal_CanDeclareWar(this.id) ? 1 : 0;
/*      */                       
/* 4708 */                       MenuManager.addClickAnimation(new ClickAnimation(getPosX() + getWidth() / 2 + InGame_Court.this.getMenuPosX(), getPosY() + getHeight() / 2 + InGame_Court.this.getMenuPosY(), getWidth(), getHeight())
/*      */                           {
/*      */                             public Color getColor() {
/* 4711 */                               return DiplomacyManager.COLOR_WAR;
/*      */                             }
/*      */                           });
/*      */                     }
/*      */ 
/*      */                     
/*      */                     public void buildElementHover() {
/* 4718 */                       List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 4719 */                       List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */                       
/* 4721 */                       nData.add(new MenuElement_HoverElement_Type_FlagCiv_Title(this.id, Game.getProvince(Game.getCiv(this.id).getCapitalProvinceID()).getProvinceName()));
/* 4722 */                       nElements.add(new MenuElement_HoverElement(nData));
/* 4723 */                       nData.clear();
/*      */                       
/* 4725 */                       nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("CanDeclareWars"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 4726 */                       nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG((this.iLevel == 1) ? Images.v : Images.x, CFG.PADDING, 0));
/* 4727 */                       nElements.add(new MenuElement_HoverElement(nData));
/* 4728 */                       nData.clear();
/*      */                       
/* 4730 */                       if (this.iLevel == 0) {
/* 4731 */                         nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("LibertyDesire") + ": ", "+" + CFG.getPrecision2(GameValues.vassal.LIBERTY_DESIRE_CANT_DECLARE_WAR, 100), Images.revolutionRisk, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_NEGATIVE));
/* 4732 */                         nElements.add(new MenuElement_HoverElement(nData));
/* 4733 */                         nData.clear();
/*      */                       } 
/*      */                       
/* 4736 */                       this.menuElementHover = new MenuElement_Hover(nElements, (this.iLevel != 0));
/*      */                     }
/*      */ 
/*      */                     
/*      */                     public boolean isLeveLActive() {
/* 4741 */                       return (1 == this.iLevel);
/*      */                     }
/*      */ 
/*      */                     
/*      */                     public float getScale() {
/* 4746 */                       return Math.min(1.0F, getImageScale(this.imageID));
/*      */                     }
/*      */                   });
/* 4749 */               buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*      */               
/* 4751 */               buttonX = paddingLeft;
/* 4752 */               buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */               
/* 4754 */               menuElements.add(new Text_StaticBG_ID_FlagCiv_SpecialEmpty(paddingLeft2, buttonY - emptyBGH, menuWidth - paddingLeft2 * 2, emptyBGH));
/*      */               
/* 4756 */               buttonY += CFG.PADDING;
/*      */             } 
/*      */             
/* 4759 */             tVassals.remove(bestID);
/*      */           } 
/*      */         } 
/* 4762 */       } catch (Exception ex) {
/* 4763 */         CFG.exceptionStack(ex);
/*      */       } 
/*      */       
/* 4766 */       if (tempElementsBefore == menuElements.size()) {
/* 4767 */         menuElements.add(new Text_StaticBG(Game.lang.get("None"), CFG.FONT_REGULAR, -1, paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.BUTTON_HEIGHT2));
/* 4768 */         buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */       
/*      */       }
/*      */     
/*      */     }
/* 4773 */     else if (modeID == 2) {
/* 4774 */       menuElements.add(new Text_Title_v2_TextLR(Game.lang.get("Tutorial"), CFG.BUTTON_WIDTH / 4, Images.boxTitleBORDERWIDTH, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 4, ""));
/* 4775 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */       
/* 4777 */       menuElements.add(new ButtonCurrentSituation(Game.lang.get("Encyclopedia"), Images.encyclopedia, paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.BUTTON_HEIGHT4, ImageManager.getImage(Images.gold).getWidth() + CFG.PADDING * 4, true)
/*      */           {
/*      */             public void actionElement() {
/* 4780 */               if (Game.menuManager.getVisibleInGame_PopUp() && MenuManager.IN_GAME_POP_UP_MENU_ID == 15) {
/* 4781 */                 Game.menuManager.setVisibleInGame_PopUp(false);
/*      */               } else {
/*      */                 
/* 4784 */                 InGame_Encyclopedia.sSearch = "";
/* 4785 */                 Game.menuManager.rebuildInGame_Encyclopedia();
/*      */               } 
/*      */             }
/*      */ 
/*      */             
/*      */             public void buildElementHover() {
/* 4791 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 4792 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */               
/* 4794 */               nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("Encyclopedia"), Colors.HOVER_GOLD));
/* 4795 */               nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.encyclopedia, CFG.PADDING, 0));
/* 4796 */               nElements.add(new MenuElement_HoverElement(nData));
/* 4797 */               nData.clear();
/*      */               
/* 4799 */               this.menuElementHover = new MenuElement_Hover(nElements, true);
/*      */             }
/*      */ 
/*      */             
/*      */             public int getSFX() {
/* 4804 */               return SoundsManager.getClickSound_CivOptions();
/*      */             }
/*      */           });
/* 4807 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */       
/* 4809 */       menuElements.add(new Text_Title_v2_TextLR(Game.lang.get("Goods"), CFG.BUTTON_WIDTH / 4, Images.boxTitleBORDERWIDTH, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 4, "")
/*      */           {
/*      */             public void buildElementHover() {
/* 4812 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 4813 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */               
/* 4815 */               nData.add(new MenuElement_HoverElement_Type_Text_Desc(Game.lang.get("Production2"), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 4816 */               nElements.add(new MenuElement_HoverElement(nData));
/* 4817 */               nData.clear();
/*      */               
/* 4819 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*      */             }
/*      */           });
/* 4822 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */       
/* 4824 */       menuElements.add(new ButtonCurrentSituation(Game.lang.get("LargestGoodsProducers"), Images.goods, paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.BUTTON_HEIGHT4, ImageManager.getImage(Images.gold).getWidth() + CFG.PADDING * 4, true)
/*      */           {
/*      */             public void actionElement() {
/* 4827 */               Game.menuManager.rebuildInGame_Goods();
/* 4828 */               Game.menuManager.setVisibleInGame_Goods(true);
/* 4829 */               InGame_Goods.lTime = 0L;
/*      */             }
/*      */ 
/*      */             
/*      */             public void buildElementHover() {
/* 4834 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 4835 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */               
/* 4837 */               nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("LargestGoodsProducers"), Colors.HOVER_GOLD));
/* 4838 */               nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.goods, CFG.PADDING, 0));
/* 4839 */               nElements.add(new MenuElement_HoverElement(nData));
/* 4840 */               nData.clear();
/*      */               
/* 4842 */               nData.add(new MenuElement_HoverElement_Type_Text_Desc(Game.lang.get("Production2"), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 4843 */               nElements.add(new MenuElement_HoverElement(nData));
/* 4844 */               nData.clear();
/*      */               
/* 4846 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*      */             }
/*      */ 
/*      */             
/*      */             public int getSFX() {
/* 4851 */               return SoundsManager.getClickSound_CivOptions();
/*      */             }
/*      */           });
/* 4854 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */       
/* 4856 */       menuElements.add(new Text_Title_v2_TextLR(Game.lang.get("Search"), CFG.BUTTON_WIDTH / 4, Images.boxTitleBORDERWIDTH, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 4, ""));
/* 4857 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */ 
/*      */       
/* 4860 */       menuElements.add(new ButtonCurrentSituation(Game.lang.get("Search") + ": " + Game.lang.get("Civilizations"), Images.world, paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.BUTTON_HEIGHT4, ImageManager.getImage(Images.gold).getWidth() + CFG.PADDING * 4, true)
/*      */           {
/*      */             public void actionElement() {
/* 4863 */               InGame_Court.inCourt = false;
/* 4864 */               InGame_Court.inSearchProvinces = false;
/* 4865 */               InGame_CourtOptions.disableAllViews();
/*      */               
/* 4867 */               InGame_Court_WorldCivs.sSearch = "";
/*      */               
/* 4869 */               Game.menuManager.rebuildInGame_CourtSearchCivs();
/* 4870 */               Game.menuManager.setVisibleInGame_Court(true);
/*      */               
/* 4872 */               InGame_Court.lTime = 0L;
/*      */             }
/*      */ 
/*      */             
/*      */             public void buildElementHover() {
/* 4877 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 4878 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */               
/* 4880 */               nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("Search") + ": " + Game.lang.get("Civilizations"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 4881 */               nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.world, CFG.PADDING, 0));
/* 4882 */               nElements.add(new MenuElement_HoverElement(nData));
/* 4883 */               nData.clear();
/*      */               
/* 4885 */               this.menuElementHover = new MenuElement_Hover(nElements, true);
/*      */             }
/*      */ 
/*      */             
/*      */             public int getSFX() {
/* 4890 */               return SoundsManager.getClickSound_CivOptions();
/*      */             }
/*      */           });
/* 4893 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */       
/* 4895 */       menuElements.add(new ButtonCurrentSituation(Game.lang.get("Search") + ": " + Game.lang.get("Provinces"), Images.world, paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.BUTTON_HEIGHT4, ImageManager.getImage(Images.gold).getWidth() + CFG.PADDING * 4, true)
/*      */           {
/*      */             public void actionElement() {
/* 4898 */               InGame_Court.actionSearchProvinces();
/*      */             }
/*      */ 
/*      */             
/*      */             public void buildElementHover() {
/* 4903 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 4904 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */               
/* 4906 */               nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("Search") + ": " + Game.lang.get("Provinces"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 4907 */               nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.world, CFG.PADDING, 0));
/* 4908 */               nElements.add(new MenuElement_HoverElement(nData));
/* 4909 */               nData.clear();
/*      */               
/* 4911 */               if (CFG.isDesktop()) {
/* 4912 */                 nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Shortcut") + ": ", CFG.FONT_REGULAR_SMALL, Colors.HOVER_LEFT));
/* 4913 */                 nData.add(new MenuElement_HoverElement_Type_Text("F", CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 4914 */                 nData.add(new MenuElement_HoverElement_Type_Image(Images.world, CFG.PADDING, 0));
/* 4915 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 4916 */                 nData.clear();
/*      */               } 
/*      */               
/* 4919 */               this.menuElementHover = new MenuElement_Hover(nElements, !CFG.isDesktop());
/*      */             }
/*      */ 
/*      */             
/*      */             public int getSFX() {
/* 4924 */               return SoundsManager.getClickSound_CivOptions();
/*      */             }
/*      */           });
/* 4927 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */       
/* 4929 */       menuElements.add(new Text_Title_v2_TextLR(Game.lang.get("Statistics"), CFG.BUTTON_WIDTH / 4, Images.boxTitleBORDERWIDTH, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 4, ""));
/* 4930 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */       
/* 4932 */       menuElements.add(new ButtonCurrentSituation(Game.lang.get("Missions") + ": " + Game.lang.get("GoldenAge"), Images.goldenGold, paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.BUTTON_HEIGHT4, ImageManager.getImage(Images.gold).getWidth() + CFG.PADDING * 4, true)
/*      */           {
/*      */             public void actionElement() {
/* 4935 */               InGame_CourtOptions.disableAllViews();
/*      */               
/* 4937 */               Game.menuManager.rebuildInGame_CourtGoldenAges();
/* 4938 */               Game.menuManager.setVisibleInGame_Court(true);
/*      */               
/* 4940 */               InGame_Court.lTime = 0L;
/*      */             }
/*      */ 
/*      */             
/*      */             public void buildElementHover() {
/* 4945 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 4946 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */               
/* 4948 */               nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("Missions") + ": " + Game.lang.get("GoldenAge"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 4949 */               nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.goldenGold, CFG.PADDING, 0));
/* 4950 */               nElements.add(new MenuElement_HoverElement(nData));
/* 4951 */               nData.clear();
/*      */               
/* 4953 */               this.menuElementHover = new MenuElement_Hover(nElements, true);
/*      */             }
/*      */ 
/*      */             
/*      */             public int getSFX() {
/* 4958 */               return SoundsManager.getClickSound_CivOptions();
/*      */             }
/*      */           });
/* 4961 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */       
/* 4963 */       menuElements.add(new ButtonCurrentSituation(Game.lang.get("Statistics"), Images.stats, paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.BUTTON_HEIGHT4, ImageManager.getImage(Images.gold).getWidth() + CFG.PADDING * 4, true)
/*      */           {
/*      */             public void actionElement() {
/* 4966 */               InGame_Court.inCourt = false;
/* 4967 */               InGame_Court.inSearchProvinces = false;
/* 4968 */               InGame_CourtOptions.disableAllViews();
/*      */               
/* 4970 */               Game.menuManager.rebuildInGame_CourtStatistics();
/* 4971 */               Game.menuManager.setVisibleInGame_Court(true);
/*      */               
/* 4973 */               InGame_Court.lTime = 0L;
/*      */             }
/*      */ 
/*      */             
/*      */             public void buildElementHover() {
/* 4978 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 4979 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */               
/* 4981 */               nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("Statistics"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 4982 */               nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.stats, CFG.PADDING, 0));
/* 4983 */               nElements.add(new MenuElement_HoverElement(nData));
/* 4984 */               nData.clear();
/*      */               
/* 4986 */               this.menuElementHover = new MenuElement_Hover(nElements, true);
/*      */             }
/*      */ 
/*      */             
/*      */             public int getSFX() {
/* 4991 */               return SoundsManager.getClickSound_CivOptions();
/*      */             }
/*      */           });
/* 4994 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */       
/* 4996 */       menuElements.add(new ButtonCurrentSituation(Game.lang.get("Graph"), Images.stats, paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.BUTTON_HEIGHT4, ImageManager.getImage(Images.gold).getWidth() + CFG.PADDING * 4, true)
/*      */           {
/*      */             public void actionElement() {
/* 4999 */               InGame_GraphPopulation.activeModeID = 0;
/* 5000 */               Game.menuManager.rebuildInGame_GraphPopulation();
/*      */             }
/*      */ 
/*      */             
/*      */             public void buildElementHover() {
/* 5005 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 5006 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */               
/* 5008 */               nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("Graph"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 5009 */               nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.stats, CFG.PADDING, 0));
/* 5010 */               nElements.add(new MenuElement_HoverElement(nData));
/* 5011 */               nData.clear();
/*      */               
/* 5013 */               this.menuElementHover = new MenuElement_Hover(nElements, true);
/*      */             }
/*      */ 
/*      */             
/*      */             public int getSFX() {
/* 5018 */               return SoundsManager.getClickSound_CivOptions();
/*      */             }
/*      */           });
/* 5021 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */       
/* 5023 */       menuElements.add(new ButtonCurrentSituation(Game.lang.get("CivilizationBonuses"), CivilizationRanking.getCivilizationRank_IMG(Game.player.iCivID), paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.BUTTON_HEIGHT4, ImageManager.getImage(Images.gold).getWidth() + CFG.PADDING * 4, true)
/*      */           {
/*      */             public void actionElement() {
/* 5026 */               InGame_CivBonuses.iCivID = Game.player.iCivID;
/* 5027 */               InGame_Civ.actionCivBonuses();
/*      */             }
/*      */ 
/*      */             
/*      */             public void buildElementHover() {
/* 5032 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 5033 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */               
/* 5035 */               nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("CivilizationBonuses"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 5036 */               nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(CivilizationRanking.getCivilizationRank_IMG(Game.player.iCivID), CFG.PADDING, 0));
/* 5037 */               nElements.add(new MenuElement_HoverElement(nData));
/* 5038 */               nData.clear();
/*      */               
/* 5040 */               this.menuElementHover = new MenuElement_Hover(nElements, true);
/*      */             }
/*      */ 
/*      */             
/*      */             public int getSFX() {
/* 5045 */               return SoundsManager.getClickSound_CivOptions();
/*      */             }
/*      */           });
/* 5048 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */       
/* 5050 */       menuElements.add(new Text_Title_v2_TextLR(Game.lang.get("More"), CFG.BUTTON_WIDTH / 4, Images.boxTitleBORDERWIDTH, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 4, ""));
/* 5051 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */       
/* 5053 */       menuElements.add(new ButtonCurrentSituation(Game.lang.get("Hide") + ": UI", Images.x, paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.BUTTON_HEIGHT4, ImageManager.getImage(Images.gold).getWidth() + CFG.PADDING * 4, true)
/*      */           {
/*      */             public void actionElement() {
/* 5056 */               InGame_HideUI.addDate = false;
/* 5057 */               Game.menuManager.setViewIDWithoutAnimation(View.IN_GAME_HIDE_UI);
/*      */               
/* 5059 */               Game.menuManager.addToastGold(Game.lang.get("Close") + " - Click the TOP LEFT", Images.x);
/* 5060 */               Game.menuManager.addToastGold(Game.lang.get("Close") + " - Click the TOP LEFT", Images.x);
/*      */             }
/*      */ 
/*      */             
/*      */             public void buildElementHover() {
/* 5065 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 5066 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */               
/* 5068 */               nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("Hide") + ": UI", CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 5069 */               nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.x, CFG.PADDING, 0));
/* 5070 */               nElements.add(new MenuElement_HoverElement(nData));
/* 5071 */               nData.clear();
/*      */               
/* 5073 */               this.menuElementHover = new MenuElement_Hover(nElements, true);
/*      */             }
/*      */ 
/*      */             
/*      */             public int getSFX() {
/* 5078 */               return SoundsManager.getClickSound_CivOptions();
/*      */             }
/*      */           });
/* 5081 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */       
/* 5083 */       menuElements.add(new ButtonCurrentSituation(Game.lang.get("Hide") + ": UI - " + Game.lang.get("Date"), Images.x, paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.BUTTON_HEIGHT4, ImageManager.getImage(Images.gold).getWidth() + CFG.PADDING * 4, true)
/*      */           {
/*      */             public void actionElement() {
/* 5086 */               InGame_HideUI.addDate = true;
/* 5087 */               Game.menuManager.setViewIDWithoutAnimation(View.IN_GAME_HIDE_UI);
/*      */               
/* 5089 */               Game.menuManager.addToastGold(Game.lang.get("Close") + " - Click the TOP LEFT", Images.x);
/* 5090 */               Game.menuManager.addToastGold(Game.lang.get("Close") + " - Click the TOP LEFT", Images.x);
/*      */             }
/*      */ 
/*      */             
/*      */             public void buildElementHover() {
/* 5095 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 5096 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */               
/* 5098 */               nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("Hide") + ": UI - " + Game.lang.get("Date"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 5099 */               nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.x, CFG.PADDING, 0));
/* 5100 */               nElements.add(new MenuElement_HoverElement(nData));
/* 5101 */               nData.clear();
/*      */               
/* 5103 */               this.menuElementHover = new MenuElement_Hover(nElements, true);
/*      */             }
/*      */ 
/*      */             
/*      */             public int getSFX() {
/* 5108 */               return SoundsManager.getClickSound_CivOptions();
/*      */             }
/*      */           });
/* 5111 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */       
/* 5113 */       menuElements.add(new Text_Title_v2_TextLR(Game.lang.get("Diplomacy"), CFG.BUTTON_WIDTH / 4, Images.boxTitleBORDERWIDTH, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 4, ""));
/* 5114 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */       
/* 5116 */       menuElements.add(new ButtonCurrentSituation(Game.lang.get("CurrentWars"), Images.war, paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.BUTTON_HEIGHT4, ImageManager.getImage(Images.gold).getWidth() + CFG.PADDING * 4, true)
/*      */           {
/*      */             public void actionElement() {
/* 5119 */               InGame_Court.inCourt = false;
/* 5120 */               InGame_Court.inSearchProvinces = false;
/* 5121 */               InGame_CourtOptions.disableAllViews();
/*      */               
/* 5123 */               Game.menuManager.rebuildInGame_CourtWorld_Wars();
/* 5124 */               Game.menuManager.setVisibleInGame_Court(true);
/*      */               
/* 5126 */               InGame_Court.lTime = 0L;
/*      */             }
/*      */ 
/*      */             
/*      */             public void buildElementHover() {
/* 5131 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 5132 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */               
/* 5134 */               nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get(((Map_Data)Game.map.lMaps.get(Game.map.getActiveMapID())).mapData.Name) + ": ", CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 5135 */               nData.add(new MenuElement_HoverElement_Type_TextTitle_BG_Clear(Game.lang.get("CurrentWars"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 5136 */               nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.war, CFG.PADDING, 0));
/* 5137 */               nElements.add(new MenuElement_HoverElement(nData));
/* 5138 */               nData.clear();
/*      */               
/* 5140 */               this.menuElementHover = new MenuElement_Hover(nElements, true);
/*      */             }
/*      */ 
/*      */             
/*      */             public int getSFX() {
/* 5145 */               return SoundsManager.getClickSound_CivOptions();
/*      */             }
/*      */           });
/* 5148 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */       
/* 5150 */       menuElements.add(new ButtonCurrentSituation(Game.lang.get("Alliances"), Images.alliance, paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.BUTTON_HEIGHT4, ImageManager.getImage(Images.gold).getWidth() + CFG.PADDING * 4, true)
/*      */           {
/*      */             public void actionElement() {
/* 5153 */               InGame_Court.inCourt = false;
/* 5154 */               InGame_Court.inSearchProvinces = false;
/* 5155 */               InGame_CourtOptions.disableAllViews();
/*      */               
/* 5157 */               Game.menuManager.rebuildInGame_CourtWorld_Alliances();
/* 5158 */               Game.menuManager.setVisibleInGame_Court(true);
/*      */               
/* 5160 */               InGame_Court.lTime = 0L;
/*      */             }
/*      */ 
/*      */             
/*      */             public void buildElementHover() {
/* 5165 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 5166 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */               
/* 5168 */               nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get(((Map_Data)Game.map.lMaps.get(Game.map.getActiveMapID())).mapData.Name) + ": ", CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 5169 */               nData.add(new MenuElement_HoverElement_Type_TextTitle_BG_Clear(Game.lang.get("Alliances"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 5170 */               nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.alliance, CFG.PADDING, 0));
/* 5171 */               nElements.add(new MenuElement_HoverElement(nData));
/* 5172 */               nData.clear();
/*      */               
/* 5174 */               this.menuElementHover = new MenuElement_Hover(nElements, true);
/*      */             }
/*      */ 
/*      */             
/*      */             public int getSFX() {
/* 5179 */               return SoundsManager.getClickSound_CivOptions();
/*      */             }
/*      */           });
/* 5182 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */       
/* 5184 */       menuElements.add(new ButtonCurrentSituation(Game.lang.get(Game_Ages.getVassals()), Images.vassal, paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.BUTTON_HEIGHT4, ImageManager.getImage(Images.gold).getWidth() + CFG.PADDING * 4, true)
/*      */           {
/*      */             public void actionElement() {
/* 5187 */               InGame_Court.inCourt = false;
/* 5188 */               InGame_Court.inSearchProvinces = false;
/* 5189 */               InGame_CourtOptions.disableAllViews();
/*      */               
/* 5191 */               Game.menuManager.rebuildInGame_CourtWorld_Vassals();
/* 5192 */               Game.menuManager.setVisibleInGame_Court(true);
/*      */               
/* 5194 */               InGame_Court.lTime = 0L;
/*      */             }
/*      */ 
/*      */             
/*      */             public void buildElementHover() {
/* 5199 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 5200 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */               
/* 5202 */               nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get(((Map_Data)Game.map.lMaps.get(Game.map.getActiveMapID())).mapData.Name) + ": ", CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 5203 */               nData.add(new MenuElement_HoverElement_Type_TextTitle_BG_Clear(Game.lang.get(Game_Ages.getVassals()), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 5204 */               nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.vassal, CFG.PADDING, 0));
/* 5205 */               nElements.add(new MenuElement_HoverElement(nData));
/* 5206 */               nData.clear();
/*      */               
/* 5208 */               this.menuElementHover = new MenuElement_Hover(nElements, true);
/*      */             }
/*      */ 
/*      */             
/*      */             public int getSFX() {
/* 5213 */               return SoundsManager.getClickSound_CivOptions();
/*      */             }
/*      */           });
/* 5216 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */       
/* 5218 */       menuElements.add(new ButtonCurrentSituation(Game.lang.get("DefensivePacts"), Images.defensivePact, paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.BUTTON_HEIGHT4, ImageManager.getImage(Images.gold).getWidth() + CFG.PADDING * 4, true)
/*      */           {
/*      */             public void actionElement() {
/* 5221 */               InGame_Court.inCourt = false;
/* 5222 */               InGame_Court.inSearchProvinces = false;
/* 5223 */               InGame_CourtOptions.disableAllViews();
/*      */               
/* 5225 */               Game.menuManager.rebuildInGame_CourtWorld_Defensive();
/* 5226 */               Game.menuManager.setVisibleInGame_Court(true);
/*      */               
/* 5228 */               InGame_Court.lTime = 0L;
/*      */             }
/*      */ 
/*      */             
/*      */             public void buildElementHover() {
/* 5233 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 5234 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */               
/* 5236 */               nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get(((Map_Data)Game.map.lMaps.get(Game.map.getActiveMapID())).mapData.Name) + ": ", CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 5237 */               nData.add(new MenuElement_HoverElement_Type_TextTitle_BG_Clear(Game.lang.get("DefensivePacts"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 5238 */               nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.defensivePact, CFG.PADDING, 0));
/* 5239 */               nElements.add(new MenuElement_HoverElement(nData));
/* 5240 */               nData.clear();
/*      */               
/* 5242 */               this.menuElementHover = new MenuElement_Hover(nElements, true);
/*      */             }
/*      */ 
/*      */             
/*      */             public int getSFX() {
/* 5247 */               return SoundsManager.getClickSound_CivOptions();
/*      */             }
/*      */           });
/* 5250 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */       
/* 5252 */       menuElements.add(new ButtonCurrentSituation(Game.lang.get("NonAggressionPacts"), Images.nonAggression, paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.BUTTON_HEIGHT4, ImageManager.getImage(Images.gold).getWidth() + CFG.PADDING * 4, true)
/*      */           {
/*      */             public void actionElement() {
/* 5255 */               InGame_Court.inCourt = false;
/* 5256 */               InGame_Court.inSearchProvinces = false;
/* 5257 */               InGame_CourtOptions.disableAllViews();
/*      */               
/* 5259 */               Game.menuManager.rebuildInGame_CourtWorld_NonAggression();
/* 5260 */               Game.menuManager.setVisibleInGame_Court(true);
/*      */               
/* 5262 */               InGame_Court.lTime = 0L;
/*      */             }
/*      */ 
/*      */             
/*      */             public void buildElementHover() {
/* 5267 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 5268 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */               
/* 5270 */               nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get(((Map_Data)Game.map.lMaps.get(Game.map.getActiveMapID())).mapData.Name) + ": ", CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 5271 */               nData.add(new MenuElement_HoverElement_Type_TextTitle_BG_Clear(Game.lang.get("NonAggressionPacts"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 5272 */               nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.nonAggression, CFG.PADDING, 0));
/* 5273 */               nElements.add(new MenuElement_HoverElement(nData));
/* 5274 */               nData.clear();
/*      */               
/* 5276 */               this.menuElementHover = new MenuElement_Hover(nElements, true);
/*      */             }
/*      */ 
/*      */             
/*      */             public int getSFX() {
/* 5281 */               return SoundsManager.getClickSound_CivOptions();
/*      */             }
/*      */           });
/* 5284 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */       
/* 5286 */       menuElements.add(new ButtonCurrentSituation(Game.lang.get("Truces"), Images.truce, paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.BUTTON_HEIGHT4, ImageManager.getImage(Images.gold).getWidth() + CFG.PADDING * 4, true)
/*      */           {
/*      */             public void actionElement() {
/* 5289 */               InGame_Court.inCourt = false;
/* 5290 */               InGame_Court.inSearchProvinces = false;
/* 5291 */               InGame_CourtOptions.disableAllViews();
/*      */               
/* 5293 */               Game.menuManager.rebuildInGame_CourtWorld_Truces();
/* 5294 */               Game.menuManager.setVisibleInGame_Court(true);
/*      */               
/* 5296 */               InGame_Court.lTime = 0L;
/*      */             }
/*      */ 
/*      */             
/*      */             public void buildElementHover() {
/* 5301 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 5302 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */               
/* 5304 */               nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get(((Map_Data)Game.map.lMaps.get(Game.map.getActiveMapID())).mapData.Name) + ": ", CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 5305 */               nData.add(new MenuElement_HoverElement_Type_TextTitle_BG_Clear(Game.lang.get("Truces"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 5306 */               nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.truce, CFG.PADDING, 0));
/* 5307 */               nElements.add(new MenuElement_HoverElement(nData));
/* 5308 */               nData.clear();
/*      */               
/* 5310 */               this.menuElementHover = new MenuElement_Hover(nElements, true);
/*      */             }
/*      */ 
/*      */             
/*      */             public int getSFX() {
/* 5315 */               return SoundsManager.getClickSound_CivOptions();
/*      */             }
/*      */           });
/* 5318 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */     } 
/*      */     
/* 5321 */     menuY += InGame_CourtOptions.menuH;
/* 5322 */     int menuHeight = Math.min(buttonY, CFG.GAME_HEIGHT - menuY - CFG.PADDING * 3);
/*      */     
/* 5324 */     menuElements.add(new Empty(0, 0, menuWidth, Math.max(buttonY, menuHeight)));
/*      */     
/* 5326 */     initMenu(null, menuX, menuY, menuWidth, menuHeight, menuElements, false, false);
/*      */     
/* 5328 */     this.drawScrollPositionAlways = false;
/*      */     
/* 5330 */     Game.menuManager.setInGame_CivOptions_Title(Game.lang.get(GameValues.court.COUNCIL_NAME));
/*      */   }
/*      */ 
/*      */   
/*      */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 5335 */     if (lTime + 60L >= CFG.currentTimeMillis) {
/* 5336 */       iTranslateX = iTranslateX - CFG.BUTTON_WIDTH + (int)(CFG.BUTTON_WIDTH * (float)(CFG.currentTimeMillis - lTime) / 60.0F);
/*      */     }
/*      */     
/* 5339 */     Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() - InGame_CourtOptions.menuH + iTranslateY, getWidth(), getHeight() + InGame_CourtOptions.menuH + CFG.PADDING);
/* 5340 */     Renderer.drawMenusBox(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight() + CFG.PADDING, false, Images.insideTop500, Images.insideBot500);
/* 5341 */     ImageManager.getImage(Images.rulerOver).draw2(oSB, getPosX() + getWidth() / 2 - ImageManager.getImage(Images.rulerOver).getWidth() / 2 + iTranslateX, getPosY() + iTranslateY, getWidth(), Math.min(getHeight(), ImageManager.getImage(Images.rulerOver).getHeight()));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 5351 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*      */   }
/*      */ 
/*      */   
/*      */   public void setVisible(boolean visible) {
/* 5356 */     super.setVisible(visible);
/* 5357 */     lTime = CFG.currentTimeMillis;
/* 5358 */     lTime2 = CFG.currentTimeMillis;
/*      */     
/* 5360 */     if (!visible && 
/* 5361 */       Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_COLONIZE_CHOOSE_PROVINCE) {
/* 5362 */       Game.mapModes.setActiveViewID(Game.mapModes.MODE_DEFAULT);
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void actionCloseMenu() {
/* 5369 */     super.actionCloseMenu();
/*      */     
/* 5371 */     if (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_COLONIZE_CHOOSE_PROVINCE) {
/* 5372 */       Game.mapModes.setActiveViewID(Game.mapModes.MODE_DEFAULT);
/*      */     }
/*      */   }
/*      */ 
/*      */   
/*      */   public void onHovered() {
/* 5378 */     super.onHovered();
/*      */     
/* 5380 */     Game.menuManager.setOrderOfMenu_InGameCourt();
/*      */   }
/*      */   
/*      */   public static final void actionSearchProvinces() {
/* 5384 */     inCourt = false;
/* 5385 */     inSearchProvinces = true;
/* 5386 */     InGame_CourtOptions.disableAllViews();
/*      */     
/* 5388 */     InGame_Court_WorldSearch.sSearch = "";
/*      */     
/* 5390 */     Game.menuManager.rebuildInGame_CourtSearch();
/* 5391 */     Game.menuManager.setVisibleInGame_Court(true);
/*      */     
/* 5393 */     lTime = 0L;
/*      */   }
/*      */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusInGame\Court\InGame_Court.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */
