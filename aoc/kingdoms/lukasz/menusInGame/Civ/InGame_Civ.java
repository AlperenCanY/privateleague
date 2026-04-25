/*      */ package aoc.kingdoms.lukasz.menusInGame.Civ;
/*      */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*      */ import aoc.kingdoms.lukasz.jakowski.Game;
/*      */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*      */ import aoc.kingdoms.lukasz.jakowski.Game_Ages;
/*      */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*      */ import aoc.kingdoms.lukasz.jakowski.Keyboard;
/*      */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*      */ import aoc.kingdoms.lukasz.jakowski.SoundsManager;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Diplomacy.Relations.M_DamageRelationsRemove;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Diplomacy.Relations.M_ImproveRelationsRemove;
/*      */ import aoc.kingdoms.lukasz.map.FormableCivManager;
/*      */ import aoc.kingdoms.lukasz.map.LegacyManager;
/*      */ import aoc.kingdoms.lukasz.map.PeaceTreaty;
/*      */ import aoc.kingdoms.lukasz.map.ResourcesManager;
/*      */ import aoc.kingdoms.lukasz.map.RivalsManager;
/*      */ import aoc.kingdoms.lukasz.map.RulersManager;
/*      */ import aoc.kingdoms.lukasz.map.allianceHRE.Alliance;
/*      */ import aoc.kingdoms.lukasz.map.battles.BattleManager;
/*      */ import aoc.kingdoms.lukasz.map.civilization.CivilizationRanking;
/*      */ import aoc.kingdoms.lukasz.map.civilization.CivilizationsNeighbors;
/*      */ import aoc.kingdoms.lukasz.map.diplomacy.Diplomacy;
/*      */ import aoc.kingdoms.lukasz.map.diplomacy.DiplomacyManager;
/*      */ import aoc.kingdoms.lukasz.map.diplomacy.Diplomacy_RelationsAction;
/*      */ import aoc.kingdoms.lukasz.map.diplomacy.Vassal;
/*      */ import aoc.kingdoms.lukasz.map.map.Continents;
/*      */ import aoc.kingdoms.lukasz.map.province.ProvinceBorderManager;
/*      */ import aoc.kingdoms.lukasz.map.province.ProvinceDraw;
/*      */ import aoc.kingdoms.lukasz.map.war.War;
/*      */ import aoc.kingdoms.lukasz.map.war.WarManager;
/*      */ import aoc.kingdoms.lukasz.menu.ClickAnimation;
/*      */ import aoc.kingdoms.lukasz.menu.ColorPicker;
/*      */ import aoc.kingdoms.lukasz.menu.Colors;
/*      */ import aoc.kingdoms.lukasz.menu.Menu;
/*      */ import aoc.kingdoms.lukasz.menu.MenuManager;
/*      */ import aoc.kingdoms.lukasz.menu.View;
/*      */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitle;
/*      */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitleIMG;
/*      */ import aoc.kingdoms.lukasz.menu_element.Empty;
/*      */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*      */ import aoc.kingdoms.lukasz.menu_element.MessageWar;
/*      */ import aoc.kingdoms.lukasz.menu_element.Status;
/*      */ import aoc.kingdoms.lukasz.menu_element.button.ButtonDiplomacy;
/*      */ import aoc.kingdoms.lukasz.menu_element.button.ButtonFlag;
/*      */ import aoc.kingdoms.lukasz.menu_element.button.ButtonFlag_Diplomacy;
/*      */ import aoc.kingdoms.lukasz.menu_element.button.ButtonFlag_Diplomacy_Alliance;
/*      */ import aoc.kingdoms.lukasz.menu_element.button.ButtonFlag_Formable;
/*      */ import aoc.kingdoms.lukasz.menu_element.button.ButtonIdeology2;
/*      */ import aoc.kingdoms.lukasz.menu_element.button.ButtonReligion2;
/*      */ import aoc.kingdoms.lukasz.menu_element.button.ButtonResource2;
/*      */ import aoc.kingdoms.lukasz.menu_element.button.ButtonRuler;
/*      */ import aoc.kingdoms.lukasz.menu_element.button.ButtonStatsRectIMG_Active_Click;
/*      */ import aoc.kingdoms.lukasz.menu_element.button.ButtonStatsRectIMG_Bonuses;
/*      */ import aoc.kingdoms.lukasz.menu_element.button.ButtonStatsRectIMG_Rank;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Button_TextBonus;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Button_TextBonusFlag;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Button_TextBonusResource;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Empty;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Flag;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_FlagCiv_Title;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_FlagTitle;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Image;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle_BG;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Line;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ResourceTitle;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text_Desc;
/*      */ import aoc.kingdoms.lukasz.menu_element.textStatic.TextIcon2_Horizontal;
/*      */ import aoc.kingdoms.lukasz.menu_element.textStatic.TextIcon2_HorizontalSplit;
/*      */ import aoc.kingdoms.lukasz.menu_element.textStatic.TextIcon2_Rank;
/*      */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_Static;
/*      */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG;
/*      */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG_ID_FlagCiv;
/*      */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG_ID_FlagCiv_SpecialEmpty;
/*      */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG_ID_SpecialColor;
/*      */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG_RulerTitle;
/*      */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_Static_Opinion;
/*      */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_TitleBlueSort;
/*      */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_Title_Diplomacy;
/*      */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_Title_v2Center;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Battle.InGame_Battlefield;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Court.InGame_Court;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Court.InGame_CourtOptions;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Court.InGame_CourtOptions2;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Court.InGame_Court_Government;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Diplomacy.InGame_Alliance;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Diplomacy.InGame_DefensivePact;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Diplomacy.InGame_DemandMilitaryAccess;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Diplomacy.InGame_FormCiv;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Diplomacy.InGame_Guarantee;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Diplomacy.InGame_LiberateCivilization;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Diplomacy.InGame_NonAggression;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Diplomacy.InGame_OfferMilitaryAccess;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Diplomacy.InGame_Rivals;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Diplomacy.InGame_Rivals_End;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Diplomacy.InGame_SellProvince;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Diplomacy.InGame_SendGift;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Diplomacy.InGame_SendInsult;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Diplomacy.InGame_ShareTechnology;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Goods.InGame_GoodsMarket;
/*      */ import aoc.kingdoms.lukasz.menusInGame.InGame_Generals;
/*      */ import aoc.kingdoms.lukasz.menusInGame.InGame_Legacies;
/*      */ import aoc.kingdoms.lukasz.menusInGame.InGame_MapModes;
/*      */ import aoc.kingdoms.lukasz.menusInGame.InGame_Ranking;
/*      */ import aoc.kingdoms.lukasz.menusInGame.InGame_War;
/*      */ import aoc.kingdoms.lukasz.menusInGame.RecruitArmy.InGame_RecruitArmy;
/*      */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*      */ import aoc.kingdoms.lukasz.textures.Images;
/*      */ import com.badlogic.gdx.graphics.Color;
/*      */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*      */ import java.util.ArrayList;
/*      */ import java.util.Iterator;
/*      */ import java.util.List;
/*      */ import java.util.Map;
/*      */ 
/*      */ public class InGame_Civ extends Menu {
/*  123 */   public static long lTime = 0L; public static final int ANIMATION_TIME = 60;
/*  124 */   public static long lTime2 = 0L;
/*      */   
/*  126 */   public static int iActiveCivID = 0;
/*  127 */   public static int iRebuildToCivID = -1;
/*      */   
/*      */   public static boolean diplomacyMode = true;
/*  130 */   public static int iSortID = 0;
/*      */   public int flagX;
/*      */   public int flagY;
/*      */   public int flagW;
/*      */   public int flagH;
/*      */   public static boolean enabledByScaleOut = false;
/*  136 */   public static String renameCiv = "";
/*      */   
/*  138 */   public static int iMaxH_DiplomacyIcon = 0;
/*      */ 
/*      */   
/*      */   public static boolean relationsMode = false;
/*      */ 
/*      */   
/*      */   public InGame_Civ() {
/*  145 */     List<MenuElement> menuElements = new ArrayList<>();
/*      */     
/*  147 */     int paddingLeft = Images.boxTitleBORDERWIDTH + CFG.PADDING;
/*  148 */     int paddingLeft2 = Images.boxTitleBORDERWIDTH + CFG.PADDING * 2;
/*      */     
/*  150 */     int menuWidth = ImageManager.getImage(Images.insideTop500).getWidth();
/*      */     
/*  152 */     int menuX = InGame_CourtOptions2.getOtherMenuPosX_2();
/*  153 */     int menuY = ImageManager.getImage(Images.flagBG).getHeight() + Renderer.boxBGExtraY + CFG.PADDING + ImageManager.getImage(Images.title1Red).getHeight();
/*      */     
/*  155 */     int buttonYPadding = CFG.PADDING;
/*  156 */     int buttonX = paddingLeft;
/*  157 */     int buttonY = buttonYPadding;
/*      */     
/*  159 */     if (iRebuildToCivID >= 0) {
/*  160 */       iActiveCivID = iRebuildToCivID;
/*  161 */       iRebuildToCivID = -1;
/*      */     }
/*  163 */     else if (Game.iActiveProvince >= 0 && Game.getProvince(Game.iActiveProvince).getCivID() > 0) {
/*  164 */       iActiveCivID = Game.getProvince(Game.iActiveProvince).getCivID();
/*      */     } else {
/*      */       
/*  167 */       iActiveCivID = Game.player.iCivID;
/*      */     } 
/*      */     
/*  170 */     updateMaxIconH();
/*      */     
/*  172 */     RulersManager.loadRulerIMG(iActiveCivID);
/*      */     
/*  174 */     menuElements.add(new ButtonRuler(iActiveCivID, buttonX, buttonY)
/*      */         {
/*      */           public void actionElement() {
/*  177 */             InGame_Court.iActiveCivID = InGame_Civ.iActiveCivID;
/*      */             
/*  179 */             Game.menuManager.setVisibleInGame_Civ(false);
/*      */             
/*  181 */             Game.menuManager.rebuildInGame_Court();
/*  182 */             Game.menuManager.setVisibleInGame_Court(true);
/*      */           }
/*      */         });
/*  185 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*      */     
/*  187 */     int flagPadding = CFG.PADDING * 3;
/*      */     
/*  189 */     this.flagX = buttonX;
/*  190 */     this.flagY = buttonY;
/*  191 */     this.flagW = menuWidth - ButtonRuler.getButtonWidth() * 2 - paddingLeft * 2 - CFG.PADDING * 2;
/*  192 */     this.flagH = ButtonFlag.getButtonHeight() + flagPadding * 2;
/*      */     
/*  194 */     menuElements.add(new ButtonFlag(this.flagX + this.flagW / 2 - ButtonFlag.getButtonWidth() / 2, this.flagY + flagPadding, true)
/*      */         {
/*      */           public int getFlagCivID() {
/*  197 */             return InGame_Civ.iActiveCivID;
/*      */           }
/*      */ 
/*      */           
/*      */           public void actionElement() {
/*  202 */             if (Game.menuManager.getColorPicker().getVisible()) {
/*  203 */               Game.menuManager.getColorPicker().hideColorPicker();
/*      */             } else {
/*      */               
/*  206 */               ColorPicker.ACTIVE_CIV_ID = InGame_Civ.iActiveCivID;
/*      */               
/*  208 */               Game.menuManager.getColorPicker().setActiveRGBColor(Game.getCiv(InGame_Civ.iActiveCivID).getR(), Game.getCiv(InGame_Civ.iActiveCivID).getG(), Game.getCiv(InGame_Civ.iActiveCivID).getB());
/*  209 */               Game.menuManager.getColorPicker().setVisible(true, ColorPicker.PickerAction.CIV_COLOR_INGAME);
/*      */               
/*  211 */               Game.menuManager.getColorPicker().setPosX(CFG.GAME_WIDTH - CFG.BUTTON_WIDTH - Game.menuManager.getColorPicker().getWidth());
/*  212 */               Game.menuManager.getColorPicker().setPosY(CFG.GAME_HEIGHT / 10);
/*      */               
/*  214 */               Game.menuManager.setVisibleInGame_Civ(false);
/*      */             } 
/*      */           }
/*      */ 
/*      */           
/*      */           public void buildElementHover() {
/*  220 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  221 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */             
/*  223 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("ShowHideColorPicker"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/*  224 */             nElements.add(new MenuElement_HoverElement(nData));
/*  225 */             nData.clear();
/*      */             
/*  227 */             if (Game.getCiv(InGame_Civ.iActiveCivID).getPuppetOfCivID() != InGame_Civ.iActiveCivID) {
/*  228 */               nData.add(new MenuElement_HoverElement_Type_Button_TextBonusFlag(Game.lang.get(Game_Ages.getLord()) + ": ", Game.getCiv(Game.getCiv(InGame_Civ.iActiveCivID).getPuppetOfCivID()).getCivName(), Game.getCiv(InGame_Civ.iActiveCivID).getPuppetOfCivID(), CFG.FONT_BOLD_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD, Colors.HOVER_GOLD));
/*  229 */               nElements.add(new MenuElement_HoverElement(nData));
/*  230 */               nData.clear();
/*      */               
/*  232 */               nData.add(new MenuElement_HoverElement_Type_Line());
/*  233 */               nElements.add(new MenuElement_HoverElement(nData));
/*  234 */               nData.clear();
/*      */             } 
/*      */             
/*  237 */             nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("CapitalCity") + ": ", CFG.FONT_REGULAR_SMALL));
/*  238 */             nData.add(new MenuElement_HoverElement_Type_Text(Game.getCiv(InGame_Civ.iActiveCivID).getCapitalLevel() + " / " + Game.getCapital_MaxLvl(InGame_Civ.iActiveCivID), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/*  239 */             nData.add(new MenuElement_HoverElement_Type_Image(Images.capital, CFG.PADDING, 0));
/*  240 */             nElements.add(new MenuElement_HoverElement(nData));
/*  241 */             nData.clear();
/*      */             
/*  243 */             nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("MilitaryAcademy") + ": ", CFG.FONT_REGULAR_SMALL));
/*  244 */             nData.add(new MenuElement_HoverElement_Type_Text(Game.getCiv(InGame_Civ.iActiveCivID).getMilitaryAcademyLevel() + " / " + Game.getMilitaryAcademy_MaxLvl(InGame_Civ.iActiveCivID), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/*  245 */             nData.add(new MenuElement_HoverElement_Type_Image(Game_Calendar.IMG_MANPOWER, CFG.PADDING, 0));
/*  246 */             nElements.add(new MenuElement_HoverElement(nData));
/*  247 */             nData.clear();
/*      */             
/*  249 */             nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("MilitaryAcademyForGenerals") + ": ", CFG.FONT_REGULAR_SMALL));
/*  250 */             nData.add(new MenuElement_HoverElement_Type_Text(Game.getCiv(InGame_Civ.iActiveCivID).getMilitaryAcademyForGeneralsLevel() + " / " + Game.getMilitaryAcademyForGenerals_MaxLvl(InGame_Civ.iActiveCivID), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/*  251 */             nData.add(new MenuElement_HoverElement_Type_Image(Images.general, CFG.PADDING, 0));
/*  252 */             nElements.add(new MenuElement_HoverElement(nData));
/*  253 */             nData.clear();
/*      */             
/*  255 */             nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("SupremeCourt") + ": ", CFG.FONT_REGULAR_SMALL));
/*  256 */             nData.add(new MenuElement_HoverElement_Type_Text(Game.getCiv(InGame_Civ.iActiveCivID).getSupremeCourtLevel() + " / " + Game.getSupremeCourt_MaxLvl(InGame_Civ.iActiveCivID), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/*  257 */             nData.add(new MenuElement_HoverElement_Type_Image(Images.stability, CFG.PADDING, 0));
/*  258 */             nElements.add(new MenuElement_HoverElement(nData));
/*  259 */             nData.clear();
/*      */ 
/*      */             
/*  262 */             if ((Game.getCiv(InGame_Civ.iActiveCivID)).canBuildNuke || Game.getCiv(InGame_Civ.iActiveCivID).getNuclearReactorLevel() > 0) {
/*  263 */               nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("NuclearReactor") + ": ", CFG.FONT_REGULAR_SMALL));
/*  264 */               nData.add(new MenuElement_HoverElement_Type_Text(Game.getCiv(InGame_Civ.iActiveCivID).getNuclearReactorLevel() + " / " + Game.getNuclearReactor_MaxLvl(InGame_Civ.iActiveCivID), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/*  265 */               nData.add(new MenuElement_HoverElement_Type_Image(Images.nuke, CFG.PADDING, 0));
/*  266 */               nElements.add(new MenuElement_HoverElement(nData));
/*  267 */               nData.clear();
/*      */             } 
/*      */             
/*  270 */             if ((Game.getCiv(InGame_Civ.iActiveCivID)).canBuildNuke) {
/*  271 */               nData.add(new MenuElement_HoverElement_Type_Line());
/*  272 */               nElements.add(new MenuElement_HoverElement(nData));
/*  273 */               nData.clear();
/*      */               
/*  275 */               nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("NuclearWeapons"), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/*  276 */               nData.add(new MenuElement_HoverElement_Type_Image(Images.nuke, CFG.PADDING, 0));
/*  277 */               nElements.add(new MenuElement_HoverElement(nData));
/*  278 */               nData.clear();
/*      */               
/*  280 */               nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("AtomicBombs") + ": ", CFG.FONT_REGULAR_SMALL));
/*  281 */               nData.add(new MenuElement_HoverElement_Type_Text("" + Game.getCiv(InGame_Civ.iActiveCivID).getNukes(), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/*  282 */               nData.add(new MenuElement_HoverElement_Type_Image(Images.nuke, CFG.PADDING, 0));
/*  283 */               nElements.add(new MenuElement_HoverElement(nData));
/*  284 */               nData.clear();
/*      */             } 
/*      */             
/*  287 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*      */           }
/*      */ 
/*      */           
/*      */           protected void drawButtonBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/*  292 */             oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, 0.5F));
/*  293 */             Renderer.drawBox(oSB, Images.statsRectBG, InGame_Civ.this.flagX + iTranslateX, InGame_Civ.this.flagY + iTranslateY, InGame_Civ.this.flagW, InGame_Civ.this.flagH, 1.0F);
/*  294 */             oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, 0.5F));
/*  295 */             Images.gradientXY.draw(oSB, InGame_Civ.this.flagX + iTranslateX, InGame_Civ.this.flagY + iTranslateY, InGame_Civ.this.flagW, InGame_Civ.this.flagH);
/*  296 */             oSB.setColor(Color.WHITE);
/*      */             
/*  298 */             oSB.setColor(new Color(Colors.COLOR_GRADIENT.r, Colors.COLOR_GRADIENT.g, Colors.COLOR_GRADIENT.b, 0.55F));
/*  299 */             Images.gradientXY.draw(oSB, InGame_Civ.this.flagX + iTranslateX, InGame_Civ.this.flagY + iTranslateY, InGame_Civ.this.flagW, InGame_Civ.this.flagH / 2, false, true);
/*  300 */             Images.gradientXY.draw(oSB, InGame_Civ.this.flagX + iTranslateX, InGame_Civ.this.flagY + InGame_Civ.this.flagH / 2 + iTranslateY, InGame_Civ.this.flagW, InGame_Civ.this.flagH / 2, false, false);
/*      */             
/*  302 */             Images.gradientFull.draw(oSB, InGame_Civ.this.flagX + iTranslateX, InGame_Civ.this.flagY + InGame_Civ.this.flagH - 2 + iTranslateY, InGame_Civ.this.flagW, 1);
/*  303 */             Images.gradientFull.draw(oSB, InGame_Civ.this.flagX + iTranslateX, InGame_Civ.this.flagY + 1 + iTranslateY, InGame_Civ.this.flagW, 1);
/*  304 */             oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.2F));
/*  305 */             Images.gradientFull.draw(oSB, InGame_Civ.this.flagX + iTranslateX, InGame_Civ.this.flagY + iTranslateY, InGame_Civ.this.flagW, 1);
/*  306 */             Images.gradientFull.draw(oSB, InGame_Civ.this.flagX + iTranslateX, InGame_Civ.this.flagY + InGame_Civ.this.flagH - 1 + iTranslateY, InGame_Civ.this.flagW, 1);
/*  307 */             oSB.setColor(Color.WHITE);
/*      */             
/*  309 */             if (getIsHovered()) {
/*  310 */               oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 1.0F));
/*  311 */               Renderer.drawBox(oSB, Images.statsRectBGBorder, InGame_Civ.this.flagX + iTranslateX, InGame_Civ.this.flagY + iTranslateY, InGame_Civ.this.flagW, InGame_Civ.this.flagH, 1.0F);
/*  312 */               oSB.setColor(Color.WHITE);
/*      */             } 
/*      */             
/*  315 */             super.drawButtonBG(oSB, iTranslateX, iTranslateY, isActive);
/*      */           }
/*      */         });
/*      */     
/*  319 */     buttonX = this.flagX + this.flagW + CFG.PADDING;
/*      */     
/*  321 */     int tTextButtonH = (this.flagH - CFG.PADDING * 2) / 3;
/*  322 */     int maxIconWidth = ImageManager.getImage(Images.capital).getWidth();
/*      */     
/*  324 */     menuElements.add(new TextIcon2_Horizontal("" + (
/*  325 */           ((Game.getCiv(iActiveCivID)).iCivRankPosition > 0) ? (String)Integer.valueOf((Game.getCiv(iActiveCivID)).iCivRankPosition) : "---"), 
/*  326 */           CivilizationRanking.getCivilizationRanking_IMG_STAR_CIVID(iActiveCivID), buttonX, buttonY, ButtonRuler.getButtonWidth(), tTextButtonH, maxIconWidth, true)
/*      */         {
/*      */           
/*  329 */           int lastValue = 0;
/*      */ 
/*      */           
/*      */           public String getTextToDraw() {
/*  333 */             if (this.lastValue != (Game.getCiv(InGame_Civ.iActiveCivID)).iCivRankPosition) {
/*  334 */               this.lastValue = (Game.getCiv(InGame_Civ.iActiveCivID)).iCivRankPosition;
/*  335 */               setText("" + ((this.lastValue > 0) ? ("" + this.lastValue) : "---"));
/*      */             } 
/*      */             
/*  338 */             return this.sText;
/*      */           }
/*      */ 
/*      */           
/*      */           public void actionElement() {
/*  343 */             if (Game.menuManager.getVisibleInGame_CurrentSituation() && !MenuManager.currentSituationMode) {
/*  344 */               Game.menuManager.setVisibleInGame_CurrentSituation(false);
/*      */             } else {
/*      */               
/*  347 */               InGame_Civ_Compare.civLeft_Rank = -1;
/*  348 */               InGame_Civ_Compare.civRight_Rank = -1;
/*      */               
/*  350 */               InGame_Ranking.sSearch = "";
/*  351 */               Game.menuManager.rebuildInGame_CurrentSituation_Ranking();
/*      */             } 
/*      */           }
/*      */ 
/*      */           
/*      */           public void buildElementHover() {
/*  357 */             this.menuElementHover = CivilizationRanking.getHover_CivilizationRanking(InGame_Civ.iActiveCivID, true, false);
/*      */           }
/*      */         });
/*  360 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */     
/*  362 */     menuElements.add(new TextIcon2_Horizontal(
/*  363 */           CivilizationRanking.getCivilizationRank_Name((Game.getCiv(iActiveCivID)).iCivRankID), 
/*  364 */           CivilizationRanking.getCivilizationRank_IMG((Game.getCiv(iActiveCivID)).iCivRankID), buttonX, buttonY, ButtonRuler.getButtonWidth(), tTextButtonH, maxIconWidth, true)
/*      */         {
/*      */           public void buildElementHover()
/*      */           {
/*  368 */             this.menuElementHover = CivilizationRanking.buildElementHover(InGame_Civ.iActiveCivID, (Game.getCiv(InGame_Civ.iActiveCivID)).iCivRankID);
/*      */           }
/*      */ 
/*      */           
/*      */           public void actionElement() {
/*  373 */             Game.menuManager.rebuildInGame_CivRank();
/*      */           }
/*      */         });
/*  376 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */     
/*  378 */     menuElements.add(new TextIcon2_Horizontal(
/*  379 */           (Game.getCiv(iActiveCivID).getCapitalProvinceID() >= 0) ? Game.getProvince(Game.getCiv(iActiveCivID).getCapitalProvinceID()).getProvinceName() : "", Images.capital, buttonX, buttonY, 
/*  380 */           ButtonRuler.getButtonWidth(), tTextButtonH, maxIconWidth, true)
/*      */         {
/*      */           public void buildElementHover() {
/*  383 */             if (Game.getCiv(InGame_Civ.iActiveCivID).getCapitalProvinceID() >= 0) {
/*  384 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  385 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */               
/*  387 */               nData.add(new MenuElement_HoverElement_Type_FlagCiv_Title(InGame_Civ.iActiveCivID, Game.lang.get("Capital") + ": " + Game.getProvince(Game.getCiv(InGame_Civ.iActiveCivID).getCapitalProvinceID()).getProvinceName()));
/*  388 */               nElements.add(new MenuElement_HoverElement(nData));
/*  389 */               nData.clear();
/*      */               
/*  391 */               nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Population") + ": ", CFG.getNumberWithSpaces("" + Game.getProvince(Game.getCiv(InGame_Civ.iActiveCivID).getCapitalProvinceID()).getPopulationTotal()), Images.population, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.COLOR_POPULATION));
/*  392 */               nElements.add(new MenuElement_HoverElement(nData));
/*  393 */               nData.clear();
/*      */               
/*  395 */               nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Economy") + ": ", CFG.getPrecision2(Game.getProvince(Game.getCiv(InGame_Civ.iActiveCivID).getCapitalProvinceID()).getEconomyWithBonuses(), 10), Game_Calendar.IMG_ECONOMY, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/*  396 */               nElements.add(new MenuElement_HoverElement(nData));
/*  397 */               nData.clear();
/*      */               
/*  399 */               nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Income") + ": ", CFG.getPrecision2(Game.getProvince(Game.getCiv(InGame_Civ.iActiveCivID).getCapitalProvinceID()).getProvinceIncome() - (Game.getProvince(Game.getCiv(InGame_Civ.iActiveCivID).getCapitalProvinceID())).fProvinceMaintenance, 100), Images.gold, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/*  400 */               nElements.add(new MenuElement_HoverElement(nData));
/*  401 */               nData.clear();
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */               
/*      */               try {
/*  420 */                 if (Game.player.iCivID != InGame_Civ.iActiveCivID && Game.getCiv(Game.player.iCivID).getCapitalProvinceID() >= 0 && Game.getCiv(InGame_Civ.iActiveCivID).getCapitalProvinceID() >= 0) {
/*  421 */                   nData.add(new MenuElement_HoverElement_Type_Line());
/*  422 */                   nElements.add(new MenuElement_HoverElement(nData));
/*  423 */                   nData.clear();
/*      */                   
/*  425 */                   nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("DistanceFromCapital") + ": ", CFG.FONT_REGULAR_SMALL));
/*  426 */                   nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(Game.getDistanceFromAToB_Km(Game.getCiv(Game.player.iCivID).getCapitalProvinceID(), Game.getCiv(InGame_Civ.iActiveCivID).getCapitalProvinceID()), 10) + " km", CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/*  427 */                   nData.add(new MenuElement_HoverElement_Type_Flag(Game.player.iCivID, CFG.PADDING, 0));
/*  428 */                   nData.add(new MenuElement_HoverElement_Type_Image(Images.capital, CFG.PADDING, 0));
/*  429 */                   nData.add(new MenuElement_HoverElement_Type_Flag(InGame_Civ.iActiveCivID, CFG.PADDING, 0));
/*  430 */                   nElements.add(new MenuElement_HoverElement(nData));
/*  431 */                   nData.clear();
/*      */                   
/*  433 */                   nData.add(new MenuElement_HoverElement_Type_Text(Game.getCiv(InGame_Civ.iActiveCivID).getCivName() + " - " + Game.getCiv(Game.player.iCivID).getCivName(), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/*  434 */                   nElements.add(new MenuElement_HoverElement(nData));
/*  435 */                   nData.clear();
/*      */                 } 
/*  437 */               } catch (Exception ex) {
/*  438 */                 CFG.exceptionStack(ex);
/*      */               } 
/*      */               
/*  441 */               if (InGame_Civ.iActiveCivID == Game.player.iCivID) {
/*  442 */                 nData.add(new MenuElement_HoverElement_Type_Line());
/*  443 */                 nElements.add(new MenuElement_HoverElement(nData));
/*  444 */                 nData.clear();
/*      */                 
/*  446 */                 nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Shortcut") + ": ", CFG.FONT_REGULAR_SMALL, Colors.HOVER_LEFT));
/*  447 */                 nData.add(new MenuElement_HoverElement_Type_Text("HOME", CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/*  448 */                 nData.add(new MenuElement_HoverElement_Type_Image(Game_Calendar.IMG_MANPOWER, CFG.PADDING, 0));
/*  449 */                 nElements.add(new MenuElement_HoverElement(nData));
/*  450 */                 nData.clear();
/*      */               } 
/*      */               
/*  453 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*      */             } else {
/*      */               
/*  456 */               this.menuElementHover = null;
/*      */             } 
/*      */           }
/*      */ 
/*      */           
/*      */           public void actionElement() {
/*  462 */             if (Game.getCiv(InGame_Civ.iActiveCivID).getCapitalProvinceID() >= 0) {
/*  463 */               if (Game.iActiveProvince == Game.getCiv(InGame_Civ.iActiveCivID).getCapitalProvinceID()) {
/*  464 */                 Game.menuManager.hideCourtCiv();
/*  465 */                 Game.menuManager.setVisibleInGame_Civ(false);
/*      */                 
/*  467 */                 Game.setActiveProvinceID(Game.getCiv(InGame_Civ.iActiveCivID).getCapitalProvinceID());
/*  468 */                 Game.menuManager.rebuildInGame_ProvinceInfo(true);
/*  469 */                 ProvinceBorderManager.action.setProvinceID(Game.iActiveProvince);
/*      */               } else {
/*      */                 
/*  472 */                 Game.mapCoords.centerToProvinceID(Game.getCiv(InGame_Civ.iActiveCivID).getCapitalProvinceID());
/*      */                 
/*  474 */                 Game.setActiveProvinceID(Game.getCiv(InGame_Civ.iActiveCivID).getCapitalProvinceID());
/*  475 */                 ProvinceBorderManager.action.setProvinceID(Game.iActiveProvince);
/*      */               } 
/*      */             }
/*      */           }
/*      */         });
/*      */     
/*  481 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */ 
/*      */     
/*  484 */     menuElements.add(new ButtonIdeology2(Game.getCiv(iActiveCivID).getIdeologyID(), buttonX, buttonY, 
/*      */           
/*  486 */           ButtonRuler.getButtonWidth() / 2 - CFG.PADDING / 2, ButtonRuler.getButtonHeight() - buttonY + CFG.PADDING)
/*      */         {
/*      */           public void actionElement()
/*      */           {
/*  490 */             InGame_Civ_Government.iGovID = Game.getCiv(InGame_Civ.iActiveCivID).getIdeologyID();
/*      */             
/*  492 */             Game.menuManager.rebuildInGame_Civ_Government();
/*      */           }
/*      */ 
/*      */           
/*      */           public void actionElementPPM() {
/*  497 */             InGame_MapModes.actionGovernment();
/*      */           }
/*      */         });
/*      */     
/*  501 */     menuElements.add(new ButtonResource2(ResourcesManager.getLargestGoodsProducedByCiv(iActiveCivID), buttonX + 
/*  502 */           ButtonRuler.getButtonWidth() / 2 + CFG.PADDING, buttonY, 
/*  503 */           ButtonRuler.getButtonWidth() / 2 - CFG.PADDING / 2, ButtonRuler.getButtonHeight() - buttonY + CFG.PADDING)
/*      */         {
/*      */           public void actionElement()
/*      */           {
/*  507 */             Game.menuManager.setVisibleInGame_Civ(false);
/*      */             
/*  509 */             InGame_GoodsMarket.iActiveCivID = InGame_Civ.iActiveCivID;
/*  510 */             Game.menuManager.rebuildInGame_GoodsMarket();
/*      */           }
/*      */ 
/*      */           
/*      */           public void actionElementPPM() {
/*  515 */             InGame_MapModes.actionGoods();
/*      */           }
/*      */ 
/*      */           
/*      */           public void buildElementHover() {
/*  520 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  521 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */             
/*  523 */             nData.add(new MenuElement_HoverElement_Type_FlagCiv_Title(InGame_Civ.iActiveCivID, Game.lang.get("ProducedGoods")));
/*  524 */             nElements.add(new MenuElement_HoverElement(nData));
/*  525 */             nData.clear();
/*      */             
/*  527 */             List<Float> goodsProduced = new ArrayList<>();
/*      */             
/*  529 */             for (int i = 0; i < ResourcesManager.iResourcesSize; i++) {
/*  530 */               goodsProduced.add(Float.valueOf(0.0F));
/*      */             }
/*      */             
/*  533 */             int bestResourceID = -1;
/*      */             
/*  535 */             for (int j = 0; j < Game.getCiv(InGame_Civ.iActiveCivID).getNumOfProvinces(); j++) {
/*  536 */               if (Game.getProvince(Game.getCiv(InGame_Civ.iActiveCivID).getProvinceID(j)).getResourceID() >= 0) {
/*  537 */                 goodsProduced.set(Game.getProvince(Game.getCiv(InGame_Civ.iActiveCivID).getProvinceID(j)).getResourceID(), Float.valueOf(((Float)goodsProduced.get(Game.getProvince(Game.getCiv(InGame_Civ.iActiveCivID).getProvinceID(j)).getResourceID())).floatValue() + ResourcesManager.getProducedGoods(Game.getCiv(InGame_Civ.iActiveCivID).getProvinceID(j))));
/*  538 */                 bestResourceID = Game.getProvince(Game.getCiv(InGame_Civ.iActiveCivID).getProvinceID(j)).getResourceID();
/*      */               } 
/*      */             } 
/*      */             
/*  542 */             if (bestResourceID >= 0) {
/*  543 */               int numAdded = 0;
/*      */               
/*  545 */               while (numAdded++ < 6) {
/*  546 */                 for (int k = 0; k < ResourcesManager.iResourcesSize; k++) {
/*  547 */                   if (((Float)goodsProduced.get(bestResourceID)).floatValue() < ((Float)goodsProduced.get(k)).floatValue()) {
/*  548 */                     bestResourceID = k;
/*      */                   }
/*      */                 } 
/*      */                 
/*  552 */                 if (((Float)goodsProduced.get(bestResourceID)).floatValue() > 0.0F) {
/*  553 */                   nData.add(new MenuElement_HoverElement_Type_Button_TextBonusResource(ResourcesManager.getResourceName(bestResourceID) + ": ", CFG.getPrecision2(((Float)goodsProduced.get(bestResourceID)).floatValue(), 10), bestResourceID, CFG.FONT_BOLD_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/*  554 */                   nElements.add(new MenuElement_HoverElement(nData));
/*  555 */                   nData.clear();
/*      */                   
/*  557 */                   goodsProduced.set(bestResourceID, Float.valueOf(0.0F));
/*      */                 
/*      */                 }
/*      */ 
/*      */               
/*      */               }
/*      */             
/*      */             }
/*      */             else {
/*      */               
/*  567 */               nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("None"), "", Images.resourceNone, CFG.FONT_BOLD_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/*  568 */               nElements.add(new MenuElement_HoverElement(nData));
/*  569 */               nData.clear();
/*      */             } 
/*      */             
/*  572 */             goodsProduced.clear();
/*      */             
/*  574 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*      */           }
/*      */         });
/*      */     
/*  578 */     menuElements.add(new ButtonReligion2(Game.getCiv(iActiveCivID).getReligionID(), this.flagX, buttonY, this.flagW, 
/*  579 */           ButtonRuler.getButtonHeight() - buttonY + CFG.PADDING)
/*      */         {
/*      */           public void actionElement()
/*      */           {
/*  583 */             InGame_Civ_Religion.iReligionID = Game.getCiv(InGame_Civ.iActiveCivID).getReligionID();
/*      */             
/*  585 */             Game.menuManager.rebuildInGame_Civ_Religion();
/*      */           }
/*      */ 
/*      */           
/*      */           public void actionElementPPM() {
/*  590 */             InGame_MapModes.actionReligion();
/*      */           }
/*      */ 
/*      */           
/*      */           public void buildElementHover() {
/*  595 */             this.menuElementHover = Game.religionManager.getHoverReligion(this.religionID, InGame_Civ.iActiveCivID);
/*      */           }
/*      */         });
/*      */ 
/*      */     
/*  600 */     buttonY = buttonYPadding + ButtonRuler.getButtonHeight() + CFG.PADDING;
/*      */     
/*  602 */     int tWidth = (menuWidth - paddingLeft * 2 - CFG.PADDING * 5) / 6;
/*  603 */     buttonX = paddingLeft;
/*  604 */     int statsH = ImageManager.getImage(Images.provinces).getHeight() + CFG.TEXT_HEIGHT + CFG.PADDING * 6;
/*  605 */     int statsH2 = (ImageManager.getImage(Images.provinces).getHeight() + CFG.TEXT_HEIGHT + CFG.PADDING * 6 - CFG.PADDING) / 2;
/*      */     
/*  607 */     menuElements.add(new TextIcon2_Rank("#" + getRankProvinces(iActiveCivID), "" + Game.getCiv(iActiveCivID).getNumOfProvinces(), Images.provinces, buttonX, buttonY, tWidth, statsH)
/*      */         {
/*      */           public void actionElement() {
/*  610 */             Game.menuManager.rebuildInGame_Civ_Provinces();
/*      */           }
/*      */ 
/*      */           
/*      */           public void buildElementHover() {
/*  615 */             if (Game.getCiv(InGame_Civ.iActiveCivID).getCapitalProvinceID() >= 0) {
/*  616 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  617 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */               
/*  619 */               nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.getCiv(InGame_Civ.iActiveCivID).getCivName() + ": " + Game.lang.get("Provinces"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/*  620 */               nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.provinces, CFG.PADDING, 0));
/*  621 */               nElements.add(new MenuElement_HoverElement(nData));
/*  622 */               nData.clear();
/*      */               
/*  624 */               int mapProvinces = Game.countPlayableProvince();
/*      */               
/*  626 */               nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Provinces") + ": ", CFG.FONT_REGULAR_SMALL));
/*  627 */               nData.add(new MenuElement_HoverElement_Type_TextTitle("" + Game.getCiv(InGame_Civ.iActiveCivID).getNumOfProvinces() + " / " + mapProvinces, CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/*  628 */               nData.add(new MenuElement_HoverElement_Type_TextTitle(" [" + CFG.getPrecision2(Game.getCiv(InGame_Civ.iActiveCivID).getNumOfProvinces() / mapProvinces * 100.0F, 100) + "%]", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT2));
/*  629 */               nData.add(new MenuElement_HoverElement_Type_ImageTitle(Images.provinces, CFG.PADDING, 0));
/*  630 */               nElements.add(new MenuElement_HoverElement(nData));
/*  631 */               nData.clear();
/*      */               
/*      */               try {
/*  634 */                 nData.add(new MenuElement_HoverElement_Type_Line());
/*  635 */                 nElements.add(new MenuElement_HoverElement(nData));
/*  636 */                 nData.clear();
/*      */                 
/*  638 */                 List<Integer> tContNum = new ArrayList<>();
/*      */                 int i;
/*  640 */                 for (i = 0; i < Game.continents.iContinentsSize; i++) {
/*  641 */                   tContNum.add(Integer.valueOf(0));
/*      */                 }
/*      */                 
/*  644 */                 for (i = 0; i < Game.getCiv(InGame_Civ.iActiveCivID).getNumOfProvinces(); i++) {
/*  645 */                   tContNum.set(Game.getProvince(Game.getCiv(InGame_Civ.iActiveCivID).getProvinceID(i)).getContinent(), Integer.valueOf(((Integer)tContNum.get(Game.getProvince(Game.getCiv(InGame_Civ.iActiveCivID).getProvinceID(i)).getContinent())).intValue() + 1));
/*      */                 }
/*      */                 
/*  648 */                 for (i = 0; i < Game.continents.iContinentsSize; ) {
/*  649 */                   int bestID = 0;
/*      */                   
/*  651 */                   for (int j = 1; j < Game.continents.iContinentsSize; j++) {
/*  652 */                     if (((Integer)tContNum.get(bestID)).intValue() < ((Integer)tContNum.get(j)).intValue()) {
/*  653 */                       bestID = j;
/*      */                     }
/*      */                   } 
/*      */                   
/*  657 */                   if (((Integer)tContNum.get(bestID)).intValue() > 0) {
/*  658 */                     nData.add(new MenuElement_HoverElement_Type_Text(((Continents.Continent)Game.continents.lContinents.get(bestID)).sName + ": ", CFG.FONT_REGULAR_SMALL));
/*  659 */                     nData.add(new MenuElement_HoverElement_Type_Text("" + tContNum.get(bestID), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/*  660 */                     nData.add(new MenuElement_HoverElement_Type_Image(Images.provinces, CFG.PADDING, 0));
/*  661 */                     nElements.add(new MenuElement_HoverElement(nData));
/*  662 */                     nData.clear();
/*      */                     
/*  664 */                     tContNum.set(bestID, Integer.valueOf(0));
/*      */ 
/*      */                     
/*      */                     i++;
/*      */                   } 
/*      */                 } 
/*  670 */               } catch (Exception ex) {
/*  671 */                 CFG.exceptionStack(ex);
/*      */               } 
/*      */               
/*  674 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*      */             } else {
/*      */               
/*  677 */               this.menuElementHover = null;
/*      */             } 
/*      */           }
/*      */         });
/*  681 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*      */     
/*  683 */     menuElements.add(new TextIcon2_Rank("#" + getRankPopulation(iActiveCivID), CFG.getShortNumber(Game.getCiv(iActiveCivID).getPopulationTotal()), Images.population, buttonX, buttonY, tWidth, statsH)
/*      */         {
/*      */           public void actionElement() {
/*  686 */             InGame_Civ_Population.goBackToRank = false;
/*  687 */             Game.menuManager.rebuildInGame_Civ_Population();
/*      */             
/*  689 */             if (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_CIV_POPULATION_HOVER) {
/*  690 */               Game.mapModes.setActiveViewID(Game.mapModes.MODE_DIPLOMACY);
/*      */             }
/*      */           }
/*      */ 
/*      */           
/*      */           public void actionElementPPM() {
/*  696 */             Game.mapModes.setActiveViewID(Game.mapModes.MODE_POPULATION);
/*      */           }
/*      */ 
/*      */           
/*      */           public void setIsHovered(boolean isHovered) {
/*  701 */             super.setIsHovered(isHovered);
/*      */             
/*  703 */             if (isHovered) {
/*  704 */               if (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_DIPLOMACY || Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_DEFAULT || Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_CIV_ECONOMY_HOVER) {
/*  705 */                 Game.mapModes.setActiveViewID(Game.mapModes.MODE_CIV_POPULATION_HOVER);
/*      */               }
/*      */             }
/*  708 */             else if (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_CIV_POPULATION_HOVER) {
/*  709 */               Game.mapModes.setActiveViewID(Game.mapModes.MODE_DIPLOMACY);
/*      */             } 
/*      */           }
/*      */ 
/*      */           
/*      */           public void buildElementHover() {
/*  715 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  716 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */             
/*  718 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.getCiv(InGame_Civ.iActiveCivID).getCivName() + ": " + Game.lang.get("Population"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/*  719 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.population, CFG.PADDING, 0));
/*  720 */             nElements.add(new MenuElement_HoverElement(nData));
/*  721 */             nData.clear();
/*      */             
/*  723 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Population") + ": ", "" + CFG.getNumberWithSpaces("" + Game.getCiv(InGame_Civ.iActiveCivID).getPopulationTotal()), Images.population, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.COLOR_POPULATION));
/*  724 */             nElements.add(new MenuElement_HoverElement(nData));
/*  725 */             nData.clear();
/*      */             
/*  727 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Ranking") + ": ", "#" + InGame_Civ.getRankPopulation(InGame_Civ.iActiveCivID) + " / " + InGame_Civ.getRankCivsWithProvinces(InGame_Civ.iActiveCivID), CivilizationRanking.getCivilizationRanking_IMG_STAR_CIVID(InGame_Civ.iActiveCivID), CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_RIGHT));
/*  728 */             nElements.add(new MenuElement_HoverElement(nData));
/*  729 */             nData.clear();
/*      */             
/*  731 */             nData.add(new MenuElement_HoverElement_Type_Line());
/*  732 */             nElements.add(new MenuElement_HoverElement(nData));
/*  733 */             nData.clear();
/*      */             
/*  735 */             nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("GrowthRate") + ", " + Game.lang.get("Average") + ": ", CFG.FONT_REGULAR_SMALL));
/*  736 */             nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(Game.getCiv(InGame_Civ.iActiveCivID).getAverageGrowthRate(), 100) + "%", CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/*  737 */             nData.add(new MenuElement_HoverElement_Type_Image(Images.populationGrowth, CFG.PADDING, 0));
/*  738 */             nElements.add(new MenuElement_HoverElement(nData));
/*  739 */             nData.clear();
/*      */             
/*  741 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*      */           }
/*      */           
/*      */           protected Color getColor(boolean isActive) {
/*  745 */             if (isActive) {
/*  746 */               return Colors.COLOR_POPULATION_ACTIVE;
/*      */             }
/*  748 */             if (getIsHovered()) {
/*  749 */               return Colors.COLOR_POPULATION_HOVER;
/*      */             }
/*      */             
/*  752 */             return getClickable() ? Colors.COLOR_POPULATION : Colors.BUTTON_TEXT_DISABLED;
/*      */           }
/*      */         });
/*  755 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*      */     
/*  757 */     menuElements.add(new TextIcon2_Rank("#" + getRankEconomy(iActiveCivID), "" + CFG.getShortNumber((int)Game.getCiv(iActiveCivID).getEconomyTotal()), Game_Calendar.IMG_ECONOMY, buttonX, buttonY, tWidth, statsH)
/*      */         {
/*      */           public void actionElement() {
/*  760 */             InGame_Civ_Economy.goBackToRank = false;
/*  761 */             Game.menuManager.rebuildInGame_Civ_Economy();
/*      */             
/*  763 */             if (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_CIV_ECONOMY_HOVER) {
/*  764 */               Game.mapModes.setActiveViewID(Game.mapModes.MODE_DIPLOMACY);
/*      */             }
/*      */           }
/*      */ 
/*      */           
/*      */           public void actionElementPPM() {
/*  770 */             Game.mapModes.setActiveViewID(Game.mapModes.MODE_ECONOMY);
/*      */           }
/*      */ 
/*      */           
/*      */           public void setIsHovered(boolean isHovered) {
/*  775 */             super.setIsHovered(isHovered);
/*      */             
/*  777 */             if (isHovered) {
/*  778 */               if (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_DIPLOMACY || Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_DEFAULT || Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_CIV_POPULATION_HOVER) {
/*  779 */                 Game.mapModes.setActiveViewID(Game.mapModes.MODE_CIV_ECONOMY_HOVER);
/*      */               }
/*      */             }
/*  782 */             else if (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_CIV_ECONOMY_HOVER) {
/*  783 */               Game.mapModes.setActiveViewID(Game.mapModes.MODE_DIPLOMACY);
/*      */             } 
/*      */           }
/*      */ 
/*      */           
/*      */           public void buildElementHover() {
/*  789 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  790 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */             
/*  792 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.getCiv(InGame_Civ.iActiveCivID).getCivName() + ": " + Game.lang.get("Economy"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/*  793 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Game_Calendar.IMG_ECONOMY, CFG.PADDING, 0));
/*  794 */             nElements.add(new MenuElement_HoverElement(nData));
/*  795 */             nData.clear();
/*      */             
/*  797 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Economy") + ": ", "" + CFG.getPrecision2(Game.getCiv(InGame_Civ.iActiveCivID).getEconomyTotal(), 100), Game_Calendar.IMG_ECONOMY, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.COLOR_TEXT_ECONOMY));
/*  798 */             nElements.add(new MenuElement_HoverElement(nData));
/*  799 */             nData.clear();
/*      */             
/*  801 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Ranking") + ": ", "#" + InGame_Civ.this.getRankEconomy(InGame_Civ.iActiveCivID) + " / " + InGame_Civ.getRankCivsWithProvinces(InGame_Civ.iActiveCivID), CivilizationRanking.getCivilizationRanking_IMG_STAR_CIVID(InGame_Civ.iActiveCivID), CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_RIGHT));
/*  802 */             nElements.add(new MenuElement_HoverElement(nData));
/*  803 */             nData.clear();
/*      */             
/*  805 */             nData.add(new MenuElement_HoverElement_Type_Line());
/*  806 */             nElements.add(new MenuElement_HoverElement(nData));
/*  807 */             nData.clear();
/*      */             
/*  809 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Infrastructure") + ": ", "" + CFG.getPrecision2(Game.getCiv(InGame_Civ.iActiveCivID).getInfrastructure(), 1), Images.infrastructure, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.COLOR_TEXT_ECONOMY));
/*  810 */             nElements.add(new MenuElement_HoverElement(nData));
/*  811 */             nData.clear();
/*      */             
/*  813 */             nData.add(new MenuElement_HoverElement_Type_Line());
/*  814 */             nElements.add(new MenuElement_HoverElement(nData));
/*  815 */             nData.clear();
/*      */             
/*  817 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Loans") + ": ", "" + (Game.getCiv(InGame_Civ.iActiveCivID)).loans.size() + " / " + Game.getLoanMaxNumber(InGame_Civ.iActiveCivID), Images.loan, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.COLOR_TEXT_ECONOMY));
/*  818 */             nElements.add(new MenuElement_HoverElement(nData));
/*  819 */             nData.clear();
/*      */             
/*  821 */             nData.add(new MenuElement_HoverElement_Type_Line());
/*  822 */             nElements.add(new MenuElement_HoverElement(nData));
/*  823 */             nData.clear();
/*      */             
/*  825 */             nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("ProsperityTier") + ": ", CFG.FONT_REGULAR_SMALL));
/*  826 */             nData.add(new MenuElement_HoverElement_Type_Text("" + Game.getProsperityLevel(InGame_Civ.iActiveCivID), CFG.FONT_BOLD_SMALL, Colors.getEconomyColor((int)((Game.getCiv(InGame_Civ.iActiveCivID)).fProsperity_AverageEconomy / GameValues.prosperity.PROSPERITY_INCOME), 1.0F)));
/*  827 */             nData.add(new MenuElement_HoverElement_Type_Image(Images.goldPositive, CFG.PADDING, 0));
/*  828 */             nElements.add(new MenuElement_HoverElement(nData));
/*  829 */             nData.clear();
/*      */             
/*  831 */             nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("MonthlyIncomeEconomy") + ": ", CFG.FONT_REGULAR_SMALL));
/*  832 */             nData.add(new MenuElement_HoverElement_Type_Text("+" + CFG.getPrecision2((Game.getCiv(InGame_Civ.iActiveCivID)).fProsperity_AverageEconomy * GameValues.prosperity.PROSPERITY_INCOME, 100) + "%", CFG.FONT_BOLD_SMALL, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/*  833 */             nData.add(new MenuElement_HoverElement_Type_Image(Images.goldPositive, CFG.PADDING, 0));
/*  834 */             nElements.add(new MenuElement_HoverElement(nData));
/*  835 */             nData.clear();
/*      */ 
/*      */             
/*  838 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*      */           }
/*      */         });
/*      */     
/*  842 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*      */     
/*  844 */     menuElements.add(new TextIcon2_Horizontal("" + (Game.getCiv(iActiveCivID)).largestProducerNum, Images.goods, buttonX, buttonY, tWidth, statsH2, maxIconWidth)
/*      */         {
/*      */           public void actionElement() {
/*  847 */             Game.menuManager.setVisibleInGame_Civ(false);
/*      */             
/*  849 */             InGame_GoodsMarket.iActiveCivID = InGame_Civ.iActiveCivID;
/*  850 */             Game.menuManager.rebuildInGame_GoodsMarket();
/*      */           }
/*      */ 
/*      */           
/*      */           public void actionElementPPM() {
/*  855 */             InGame_MapModes.actionGoods();
/*      */           }
/*      */ 
/*      */           
/*      */           public void buildElementHover() {
/*  860 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  861 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */             
/*  863 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.getCiv(InGame_Civ.iActiveCivID).getCivName() + ": " + Game.lang.get("ProducedGoods"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/*  864 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.goods, CFG.PADDING, 0));
/*  865 */             nElements.add(new MenuElement_HoverElement(nData));
/*  866 */             nData.clear();
/*      */             
/*  868 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("UniqueResources") + ": ", "" + (Game.getCiv(InGame_Civ.iActiveCivID)).iUniqueResources, Images.goods, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/*  869 */             nElements.add(new MenuElement_HoverElement(nData));
/*  870 */             nData.clear();
/*      */             
/*  872 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("LargestProducer") + ": ", "" + (Game.getCiv(InGame_Civ.iActiveCivID)).largestProducerNum, Images.goods, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/*  873 */             nElements.add(new MenuElement_HoverElement(nData));
/*  874 */             nData.clear();
/*      */             
/*  876 */             if ((Game.getCiv(InGame_Civ.iActiveCivID)).largestProducerNum > 0) {
/*  877 */               nData.add(new MenuElement_HoverElement_Type_Line());
/*  878 */               nElements.add(new MenuElement_HoverElement(nData));
/*  879 */               nData.clear();
/*      */               
/*  881 */               for (int i = 0; i < ResourcesManager.worldResources_LargestProducer.size(); i++) {
/*  882 */                 if (InGame_Civ.iActiveCivID == ((Integer)ResourcesManager.worldResources_LargestProducer.get(i)).intValue()) {
/*  883 */                   nData.add(new MenuElement_HoverElement_Type_TextTitle(((ResourcesManager.Resources)ResourcesManager.lResources.get(i)).Name, CFG.FONT_REGULAR_SMALL));
/*  884 */                   nData.add(new MenuElement_HoverElement_Type_ResourceTitle(i, CFG.PADDING, 0));
/*  885 */                   nElements.add(new MenuElement_HoverElement(nData));
/*  886 */                   nData.clear();
/*      */                 } 
/*      */               } 
/*      */             } 
/*      */ 
/*      */             
/*  892 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*      */           }
/*      */         });
/*      */     
/*  896 */     menuElements.add(new TextIcon2_Horizontal("" + CFG.getShortNumber(Game.getCiv(iActiveCivID).getLegaciesUnlocked()), Images.legacy, buttonX, buttonY + CFG.PADDING + statsH2, tWidth, statsH2, maxIconWidth)
/*      */         {
/*      */           public void actionElement() {
/*  899 */             InGame_Legacies.iActiveCivID = InGame_Civ.iActiveCivID;
/*      */             
/*  901 */             Game.menuManager.setViewIDWithoutAnimation(View.IN_GAME_LEGACIES);
/*  902 */             Game.menuManager.setOrderOfMenu_InGameLegacies();
/*      */           }
/*      */ 
/*      */           
/*      */           public void buildElementHover() {
/*  907 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  908 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */             
/*  910 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.getCiv(InGame_Civ.iActiveCivID).getCivName() + ": " + Game.lang.get("Legacy"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/*  911 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.legacy, CFG.PADDING, 0));
/*  912 */             nElements.add(new MenuElement_HoverElement(nData));
/*  913 */             nData.clear();
/*      */             
/*  915 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("UnlockedLegacy") + ": ", "" + Game.getCiv(InGame_Civ.iActiveCivID).getLegaciesUnlocked(), Images.legacy, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/*  916 */             nElements.add(new MenuElement_HoverElement(nData));
/*  917 */             nData.clear();
/*      */             
/*  919 */             nData.add(new MenuElement_HoverElement_Type_Line());
/*  920 */             nElements.add(new MenuElement_HoverElement(nData));
/*  921 */             nData.clear();
/*      */ 
/*      */             
/*  924 */             for (int i = 0; i < LegacyManager.iLegacyGroupsSize; i++) {
/*  925 */               nData.add(new MenuElement_HoverElement_Type_Text((String)LegacyManager.legacyGroups.get(i) + ": ", CFG.FONT_REGULAR_SMALL));
/*  926 */               nData.add(new MenuElement_HoverElement_Type_Text("" + Game.getCiv(InGame_Civ.iActiveCivID).getLegaciesUnlocked(i), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/*  927 */               nData.add(new MenuElement_HoverElement_Type_Image(Images.legacy, CFG.PADDING, 0));
/*  928 */               nElements.add(new MenuElement_HoverElement(nData));
/*  929 */               nData.clear();
/*      */             } 
/*      */             
/*  932 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*      */           }
/*      */         });
/*  935 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  980 */     menuElements.add(new TextIcon2_Horizontal("" + Game.getCiv(iActiveCivID).getResearchedTechnologies(), Game_Calendar.IMG_TECHNOLOGY, buttonX, buttonY, tWidth, statsH2, maxIconWidth)
/*      */         {
/*      */           public void actionElement() {
/*  983 */             Game.menuManager.rebuildInGame_Civ_UnlockedTechnologies();
/*      */           }
/*      */ 
/*      */           
/*      */           public void buildElementHover() {
/*  988 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  989 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */             
/*  991 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.getCiv(InGame_Civ.iActiveCivID).getCivName() + ": " + Game.lang.get("UnlockedTechnologies"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/*  992 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Game_Calendar.IMG_TECHNOLOGY, CFG.PADDING, 0));
/*  993 */             nElements.add(new MenuElement_HoverElement(nData));
/*  994 */             nData.clear();
/*      */             
/*  996 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Technologies") + ": ", "" + Game.getCiv(InGame_Civ.iActiveCivID).getResearchedTechnologies(), Game_Calendar.IMG_TECHNOLOGY, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/*  997 */             nElements.add(new MenuElement_HoverElement(nData));
/*  998 */             nData.clear();
/*      */             
/* 1000 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("ResearchPerMonth") + ": ", "" + CFG.getPrecision2((Game.getCiv(InGame_Civ.iActiveCivID)).fResearchPerMonth, 100), Game_Calendar.IMG_TECHNOLOGY, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 1001 */             nElements.add(new MenuElement_HoverElement(nData));
/* 1002 */             nData.clear();
/*      */             
/* 1004 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*      */           }
/*      */         });
/*      */     
/* 1008 */     menuElements.add(new TextIcon2_Horizontal("" + (Game.getCiv(iActiveCivID)).iAdvantagesSize, Images.advantages, buttonX, buttonY + CFG.PADDING + statsH2, tWidth, statsH2, maxIconWidth)
/*      */         {
/*      */           public void actionElement() {
/* 1011 */             Game.menuManager.rebuildInGame_Civ_UnlockedAdvantages();
/*      */           }
/*      */ 
/*      */           
/*      */           public void buildElementHover() {
/* 1016 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 1017 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */             
/* 1019 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.getCiv(InGame_Civ.iActiveCivID).getCivName() + ": " + Game.lang.get("CivilizationAdvantages"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 1020 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.advantages, CFG.PADDING, 0));
/* 1021 */             nElements.add(new MenuElement_HoverElement(nData));
/* 1022 */             nData.clear();
/*      */             
/* 1024 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("CivilizationAdvantages") + ": ", "" + (Game.getCiv(InGame_Civ.iActiveCivID)).iAdvantagesSize, Images.advantages, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 1025 */             nElements.add(new MenuElement_HoverElement(nData));
/* 1026 */             nData.clear();
/*      */             
/* 1028 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*      */           }
/*      */         });
/* 1031 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*      */     
/* 1033 */     menuElements.add(new TextIcon2_Horizontal("" + (Game.getCiv(iActiveCivID)).iRegimentsLimit, Images.regimentsLimit, buttonX, buttonY, tWidth, statsH2, maxIconWidth)
/*      */         {
/*      */           public void actionElement() {
/* 1036 */             Game.menuManager.rebuildInGame_Civ_Regiments();
/*      */             
/* 1038 */             if (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_CIV_POPULATION_HOVER) {
/* 1039 */               Game.mapModes.setActiveViewID(Game.mapModes.MODE_DIPLOMACY);
/*      */             }
/*      */           }
/*      */ 
/*      */           
/*      */           public void buildElementHover() {
/* 1045 */             if (Game.getCiv(InGame_Civ.iActiveCivID).getCapitalProvinceID() >= 0) {
/* 1046 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 1047 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */               
/* 1049 */               nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("Civilizations") + ": " + Game.lang.get("RegimentsLimit"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 1050 */               nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.regimentsLimit, CFG.PADDING, 0));
/* 1051 */               nElements.add(new MenuElement_HoverElement(nData));
/* 1052 */               nData.clear();
/*      */               
/* 1054 */               nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("RegimentsLimit") + ": ", "" + (Game.getCiv(InGame_Civ.iActiveCivID)).iRegimentsLimit, Images.regimentsLimit, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 1055 */               nElements.add(new MenuElement_HoverElement(nData));
/* 1056 */               nData.clear();
/*      */               
/* 1058 */               nData.add(new MenuElement_HoverElement_Type_Line());
/* 1059 */               nElements.add(new MenuElement_HoverElement(nData));
/* 1060 */               nData.clear();
/*      */               
/* 1062 */               nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("BaseValue") + ": ", CFG.FONT_REGULAR_SMALL));
/* 1063 */               nData.add(new MenuElement_HoverElement_Type_Text("" + ((Game_Ages.Data_Ages)Game.gameAges.lAges.get(Game_Calendar.CURRENT_AGEID)).REGIMENTS_LIMIT_BASE_VALUE, CFG.FONT_BOLD_SMALL, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 1064 */               nData.add(new MenuElement_HoverElement_Type_Image(Images.regimentsLimit, CFG.PADDING, 0));
/* 1065 */               nElements.add(new MenuElement_HoverElement(nData));
/* 1066 */               nData.clear();
/*      */               
/* 1068 */               if ((Game.getCiv(InGame_Civ.iActiveCivID)).civBonuses.RegimentsLimit > 0) {
/* 1069 */                 nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Bonuses") + ": ", CFG.FONT_REGULAR_SMALL));
/* 1070 */                 nData.add(new MenuElement_HoverElement_Type_Text("" + (Game.getCiv(InGame_Civ.iActiveCivID)).civBonuses.RegimentsLimit, CFG.FONT_BOLD_SMALL, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 1071 */                 nData.add(new MenuElement_HoverElement_Type_Image(Images.regimentsLimit, CFG.PADDING, 0));
/* 1072 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 1073 */                 nData.clear();
/*      */               } 
/*      */               
/* 1076 */               if ((Game.getCiv(InGame_Civ.iActiveCivID)).diplomacy.iVassalsSize > 0) {
/* 1077 */                 nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Vassals") + ": ", CFG.FONT_REGULAR_SMALL));
/* 1078 */                 nData.add(new MenuElement_HoverElement_Type_Text("" + (GameValues.army.REGIMENTS_LIMIT_PER_VASSAL * (Game.getCiv(InGame_Civ.iActiveCivID)).diplomacy.iVassalsSize), CFG.FONT_BOLD_SMALL, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 1079 */                 nData.add(new MenuElement_HoverElement_Type_Image(Images.vassal, CFG.PADDING, 0));
/* 1080 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 1081 */                 nData.clear();
/*      */               } 
/*      */               
/* 1084 */               nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("LocalManpower") + ": ", CFG.FONT_REGULAR_SMALL));
/* 1085 */               nData.add(new MenuElement_HoverElement_Type_Text("" + Game.getCiv(InGame_Civ.iActiveCivID).getRegimentsLimit_Manpower(), CFG.FONT_BOLD_SMALL, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 1086 */               nData.add(new MenuElement_HoverElement_Type_Image(Game_Calendar.IMG_MANPOWER, CFG.PADDING, 0));
/* 1087 */               nElements.add(new MenuElement_HoverElement(nData));
/* 1088 */               nData.clear();
/*      */               
/* 1090 */               float value = Game.getCiv(InGame_Civ.iActiveCivID).getRegimentsLimit_FromAllianceSpecial();
/* 1091 */               if (value > 0.0F) {
/* 1092 */                 nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Alliances") + ": ", CFG.FONT_REGULAR_SMALL));
/* 1093 */                 nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(value, 1), CFG.FONT_BOLD_SMALL, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 1094 */                 nData.add(new MenuElement_HoverElement_Type_Image(Images.alliance, CFG.PADDING, 0));
/* 1095 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 1096 */                 nData.clear();
/*      */               } 
/*      */               
/* 1099 */               if (Game.getCiv(InGame_Civ.iActiveCivID).getPuppetOfCivID() != InGame_Civ.iActiveCivID) {
/* 1100 */                 nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Vassal") + ": ", CFG.FONT_REGULAR_SMALL));
/* 1101 */                 nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(GameValues.army.REGIMENTS_LIMIT_VASSAL * 100.0F, 1) + "%", CFG.FONT_BOLD_SMALL, Colors.HOVER_NEGATIVE));
/* 1102 */                 nData.add(new MenuElement_HoverElement_Type_Image(Images.vassal, CFG.PADDING, 0));
/* 1103 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 1104 */                 nData.clear();
/*      */               } 
/*      */               
/* 1107 */               nData.add(new MenuElement_HoverElement_Type_Line());
/* 1108 */               nElements.add(new MenuElement_HoverElement(nData));
/* 1109 */               nData.clear();
/*      */               
/* 1111 */               nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("MaximumManpower") + ": ", "" + CFG.getNumberWithSpaces("" + (int)(Game.getCiv(InGame_Civ.iActiveCivID)).fManpowerMax), Game_Calendar.IMG_MANPOWER_UP, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 1112 */               nElements.add(new MenuElement_HoverElement(nData));
/* 1113 */               nData.clear();
/*      */               
/* 1115 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*      */             } else {
/*      */               
/* 1118 */               this.menuElementHover = null;
/*      */             } 
/*      */           }
/*      */         });
/*      */     
/* 1123 */     menuElements.add(new TextIcon2_Horizontal("" + CFG.getPrecision2((Game.getCiv(iActiveCivID)).civBonuses.Discipline * 100.0F, 1) + "%", Images.discipline, buttonX, buttonY + CFG.PADDING + statsH2, tWidth, statsH2, maxIconWidth)
/*      */         {
/*      */           public void buildElementHover() {
/* 1126 */             if (Game.getCiv(InGame_Civ.iActiveCivID).getCapitalProvinceID() >= 0) {
/* 1127 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 1128 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */               
/* 1130 */               nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("CivilizationBonuses"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 1131 */               nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(CivilizationRanking.getCivilizationRank_IMG(InGame_Civ.iActiveCivID), CFG.PADDING, 0));
/* 1132 */               nElements.add(new MenuElement_HoverElement(nData));
/* 1133 */               nData.clear();
/*      */               
/* 1135 */               nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Discipline") + ": ", CFG.getPrecision2((Game.getCiv(InGame_Civ.iActiveCivID)).civBonuses.Discipline * 100.0F, 100) + "%", Images.discipline, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 1136 */               nElements.add(new MenuElement_HoverElement(nData));
/* 1137 */               nData.clear();
/*      */               
/* 1139 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*      */             } else {
/*      */               
/* 1142 */               this.menuElementHover = null;
/*      */             } 
/*      */           }
/*      */ 
/*      */           
/*      */           public void actionElement() {
/* 1148 */             InGame_Civ.actionCivBonuses();
/*      */           }
/*      */         });
/* 1151 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*      */     
/* 1153 */     buttonY = ((MenuElement)menuElements.get(0)).getPosY() + ((MenuElement)menuElements.get(0)).getHeight() + CFG.PADDING;
/* 1154 */     buttonY += statsH + CFG.PADDING;
/*      */     
/* 1156 */     buttonX = paddingLeft;
/*      */     
/* 1158 */     menuElements.add(new TextIcon2_Horizontal("" + Game.getCiv(iActiveCivID).getCapitalLevel(), Images.capital, buttonX, buttonY, tWidth, statsH2, maxIconWidth) {
/* 1159 */           int lastValue = 0;
/*      */ 
/*      */           
/*      */           public String getTextToDraw() {
/* 1163 */             if (this.lastValue != Game.getCiv(InGame_Civ.iActiveCivID).getCapitalLevel()) {
/* 1164 */               this.lastValue = Game.getCiv(InGame_Civ.iActiveCivID).getCapitalLevel();
/* 1165 */               setText("" + this.lastValue);
/*      */             } 
/*      */             
/* 1168 */             return this.sText;
/*      */           }
/*      */ 
/*      */           
/*      */           public void buildElementHover() {
/* 1173 */             if (Game.getCiv(InGame_Civ.iActiveCivID).getCapitalProvinceID() >= 0) {
/* 1174 */               this.menuElementHover = InGame_Court_Government.getHoverCapitalCity((InGame_Civ.iActiveCivID == Game.player.iCivID), InGame_Civ.iActiveCivID);
/*      */             } else {
/*      */               
/* 1177 */               this.menuElementHover = null;
/*      */             } 
/*      */           }
/*      */ 
/*      */           
/*      */           public void actionElement() {
/* 1183 */             if (InGame_Civ.iActiveCivID == Game.player.iCivID) {
/* 1184 */               if (Game.getCiv(Game.player.iCivID).getCapitalLevel() >= Game.getCapital_MaxLvl(Game.player.iCivID)) {
/* 1185 */                 Game.menuManager.addToastInsufficient(Game.lang.get("MaximumLevel") + ": ", "" + Game.getCiv(Game.player.iCivID).getCapitalLevel() + " / " + Game.getCapital_MaxLvl(Game.player.iCivID), Images.capital);
/*      */               
/*      */               }
/* 1188 */               else if (Game.menuManager.getVisibleInGame_PopUp() && MenuManager.IN_GAME_POP_UP_MENU_ID == 8) {
/* 1189 */                 Game.menuManager.setVisibleInGame_PopUp(false);
/*      */               } else {
/* 1191 */                 Game.menuManager.rebuildInGame_UpgradeCapital();
/*      */               }
/*      */             
/*      */             } else {
/*      */               
/* 1196 */               Game.menuManager.rebuildInGame_Civ_CapitalCity();
/*      */               
/* 1198 */               if (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_CIV_POPULATION_HOVER) {
/* 1199 */                 Game.mapModes.setActiveViewID(Game.mapModes.MODE_DIPLOMACY);
/*      */               }
/*      */             } 
/*      */           }
/*      */         });
/* 1204 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*      */     
/* 1206 */     menuElements.add(new TextIcon2_Horizontal("" + Game.getCiv(iActiveCivID).getMilitaryAcademyLevel(), Game_Calendar.IMG_MANPOWER, buttonX, buttonY, tWidth, statsH2, maxIconWidth) {
/* 1207 */           int lastValue = 0;
/*      */ 
/*      */           
/*      */           public String getTextToDraw() {
/* 1211 */             if (this.lastValue != Game.getCiv(InGame_Civ.iActiveCivID).getMilitaryAcademyLevel()) {
/* 1212 */               this.lastValue = Game.getCiv(InGame_Civ.iActiveCivID).getMilitaryAcademyLevel();
/* 1213 */               setText("" + this.lastValue);
/*      */             } 
/*      */             
/* 1216 */             return this.sText;
/*      */           }
/*      */ 
/*      */           
/*      */           public void buildElementHover() {
/* 1221 */             this.menuElementHover = InGame_RecruitArmy.getHoverMilitaryAcademy((InGame_Civ.iActiveCivID == Game.player.iCivID), InGame_Civ.iActiveCivID);
/*      */           }
/*      */ 
/*      */           
/*      */           public void actionElement() {
/* 1226 */             if (InGame_Civ.iActiveCivID == Game.player.iCivID) {
/* 1227 */               if (Game.getCiv(Game.player.iCivID).getMilitaryAcademyLevel() >= Game.getMilitaryAcademy_MaxLvl(Game.player.iCivID)) {
/* 1228 */                 Game.menuManager.addToastInsufficient(Game.lang.get("MaximumLevel") + ": ", "" + Game.getCiv(Game.player.iCivID).getMilitaryAcademyLevel() + " / " + Game.getMilitaryAcademy_MaxLvl(Game.player.iCivID), Game_Calendar.IMG_MANPOWER);
/*      */               
/*      */               }
/* 1231 */               else if (Game.menuManager.getVisibleInGame_PopUp() && MenuManager.IN_GAME_POP_UP_MENU_ID == 2) {
/* 1232 */                 Game.menuManager.setVisibleInGame_PopUp(false);
/*      */               } else {
/* 1234 */                 Game.menuManager.rebuildInGame_UpgradeMilitaryAcademy();
/*      */               }
/*      */             
/*      */             } else {
/*      */               
/* 1239 */               Game.menuManager.rebuildInGame_Civ_MilitaryAcademy();
/*      */               
/* 1241 */               if (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_CIV_POPULATION_HOVER) {
/* 1242 */                 Game.mapModes.setActiveViewID(Game.mapModes.MODE_DIPLOMACY);
/*      */               }
/*      */             } 
/*      */           }
/*      */         });
/* 1247 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*      */ 
/*      */     
/* 1250 */     menuElements.add(new TextIcon2_Horizontal("" + Game.getCiv(iActiveCivID).getMilitaryAcademyForGeneralsLevel(), Images.general, buttonX, buttonY, tWidth, statsH2, maxIconWidth) {
/* 1251 */           int lastValue = 0;
/*      */ 
/*      */           
/*      */           public String getTextToDraw() {
/* 1255 */             if (this.lastValue != Game.getCiv(InGame_Civ.iActiveCivID).getMilitaryAcademyForGeneralsLevel()) {
/* 1256 */               this.lastValue = Game.getCiv(InGame_Civ.iActiveCivID).getMilitaryAcademyForGeneralsLevel();
/* 1257 */               setText("" + this.lastValue);
/*      */             } 
/*      */             
/* 1260 */             return this.sText;
/*      */           }
/*      */ 
/*      */           
/*      */           public void buildElementHover() {
/* 1265 */             this.menuElementHover = InGame_Generals.getHoverMilitaryAcademyForGenerals((InGame_Civ.iActiveCivID == Game.player.iCivID), InGame_Civ.iActiveCivID);
/*      */           }
/*      */ 
/*      */           
/*      */           public void actionElement() {
/* 1270 */             if (InGame_Civ.iActiveCivID == Game.player.iCivID) {
/* 1271 */               if (Game.getCiv(Game.player.iCivID).getMilitaryAcademyForGeneralsLevel() >= Game.getMilitaryAcademyForGenerals_MaxLvl(Game.player.iCivID)) {
/* 1272 */                 Game.menuManager.addToastInsufficient(Game.lang.get("MaximumLevel") + ": ", "" + Game.getCiv(Game.player.iCivID).getMilitaryAcademyForGeneralsLevel() + " / " + Game.getMilitaryAcademyForGenerals_MaxLvl(Game.player.iCivID), Images.general);
/*      */               
/*      */               }
/* 1275 */               else if (Game.menuManager.getVisibleInGame_PopUp() && MenuManager.IN_GAME_POP_UP_MENU_ID == 3) {
/* 1276 */                 Game.menuManager.setVisibleInGame_PopUp(false);
/*      */               } else {
/* 1278 */                 Game.menuManager.rebuildInGame_UpgradeMilitaryAcademyForGenerals();
/*      */               }
/*      */             
/*      */             } else {
/*      */               
/* 1283 */               Game.menuManager.rebuildInGame_Civ_MilitaryAcademy();
/*      */               
/* 1285 */               if (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_CIV_POPULATION_HOVER) {
/* 1286 */                 Game.mapModes.setActiveViewID(Game.mapModes.MODE_DIPLOMACY);
/*      */               }
/*      */             } 
/*      */           }
/*      */         });
/* 1291 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*      */ 
/*      */     
/* 1294 */     menuElements.add(new TextIcon2_Horizontal("" + CFG.getPrecision2(Game.getCiv(iActiveCivID).getAggressiveExpansion(), (Game.getCiv(iActiveCivID).getAggressiveExpansion() < 100.0F) ? 10 : 1), Images.aggressiveExpansion, buttonX, buttonY, tWidth, statsH2, maxIconWidth) {
/* 1295 */           float lastValue = 0.0F;
/*      */ 
/*      */           
/*      */           public String getTextToDraw() {
/* 1299 */             if (this.lastValue != Game.getCiv(InGame_Civ.iActiveCivID).getAggressiveExpansion()) {
/* 1300 */               this.lastValue = Game.getCiv(InGame_Civ.iActiveCivID).getAggressiveExpansion();
/* 1301 */               setText("" + CFG.getPrecision2(Game.getCiv(InGame_Civ.iActiveCivID).getAggressiveExpansion(), (Game.getCiv(InGame_Civ.iActiveCivID).getAggressiveExpansion() < 100.0F) ? 10 : 1));
/*      */             } 
/*      */             
/* 1304 */             return this.sText;
/*      */           }
/*      */ 
/*      */           
/*      */           public void buildElementHover() {
/* 1309 */             if (Game.getCiv(InGame_Civ.iActiveCivID).getCapitalProvinceID() >= 0) {
/* 1310 */               this.menuElementHover = InGame_Civ.getHover_AggressiveExpansion(InGame_Civ.iActiveCivID, true);
/*      */             } else {
/*      */               
/* 1313 */               this.menuElementHover = null;
/*      */             } 
/*      */           }
/*      */ 
/*      */           
/*      */           public void actionElement() {
/* 1319 */             Game.menuManager.rebuildInGame_Civ_AggressiveExpansion();
/*      */             
/* 1321 */             if (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_CIV_POPULATION_HOVER) {
/* 1322 */               Game.mapModes.setActiveViewID(Game.mapModes.MODE_DIPLOMACY);
/*      */             }
/*      */           }
/*      */         });
/* 1326 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*      */     
/* 1328 */     menuElements.add(new TextIcon2_Horizontal("" + CFG.getPrecision2(Game.getCiv(iActiveCivID).getWarWeariness(), 10) + "%", Images.weariness, buttonX, buttonY, tWidth, statsH2, maxIconWidth) {
/* 1329 */           float lastValue = 0.0F;
/*      */ 
/*      */           
/*      */           public String getTextToDraw() {
/* 1333 */             if (this.lastValue != Game.getCiv(InGame_Civ.iActiveCivID).getWarWeariness()) {
/* 1334 */               this.lastValue = Game.getCiv(InGame_Civ.iActiveCivID).getWarWeariness();
/* 1335 */               setText(CFG.getPrecision2(Game.getCiv(InGame_Civ.iActiveCivID).getWarWeariness(), 1) + "%");
/*      */             } 
/*      */             
/* 1338 */             return this.sText;
/*      */           }
/*      */ 
/*      */ 
/*      */           
/*      */           public void buildElementHover() {
/* 1344 */             if (Game.getCiv(InGame_Civ.iActiveCivID).getCapitalProvinceID() >= 0) {
/* 1345 */               this.menuElementHover = InGame_Civ.getHover_WarWeariness(InGame_Civ.iActiveCivID, true);
/*      */             } else {
/*      */               
/* 1348 */               this.menuElementHover = null;
/*      */             } 
/*      */           }
/*      */ 
/*      */           
/*      */           public void actionElement() {
/* 1354 */             Game.menuManager.rebuildInGame_Civ_AggressiveExpansion();
/*      */             
/* 1356 */             if (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_CIV_POPULATION_HOVER) {
/* 1357 */               Game.mapModes.setActiveViewID(Game.mapModes.MODE_DIPLOMACY);
/*      */             }
/*      */           }
/*      */         });
/* 1361 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*      */     
/* 1363 */     menuElements.add(new TextIcon2_Horizontal("" + BattleManager.getBattleWidth(iActiveCivID), Images.battleWidth, buttonX, buttonY, tWidth, statsH2, maxIconWidth)
/*      */         {
/*      */           public void buildElementHover() {
/* 1366 */             if (Game.getCiv(InGame_Civ.iActiveCivID).getCapitalProvinceID() >= 0) {
/* 1367 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 1368 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */               
/* 1370 */               nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("BattleWidth") + ": ", "" + BattleManager.getBattleWidth(InGame_Civ.iActiveCivID) + " / " + GameValues.battle.BATTLE_MAX_BATTLE_WIDTH, Images.battleWidth, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 1371 */               nElements.add(new MenuElement_HoverElement(nData));
/* 1372 */               nData.clear();
/*      */               
/* 1374 */               nData.add(new MenuElement_HoverElement_Type_Empty());
/* 1375 */               nElements.add(new MenuElement_HoverElement(nData));
/* 1376 */               nData.clear();
/*      */               
/* 1378 */               nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("ArmyDeployment"), Colors.HOVER_GOLD));
/* 1379 */               nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.battleWidth, CFG.PADDING, 0));
/* 1380 */               nElements.add(new MenuElement_HoverElement(nData));
/* 1381 */               nData.clear();
/*      */               
/* 1383 */               this.menuElementHover = new MenuElement_Hover(nElements, true);
/*      */             } else {
/*      */               
/* 1386 */               this.menuElementHover = null;
/*      */             } 
/*      */           }
/*      */ 
/*      */           
/*      */           public void actionElement() {
/* 1392 */             if ((Game.getCiv(Game.player.iCivID)).iArmyPositionSize > 0) {
/*      */               try {
/* 1394 */                 if (Game.menuManager.getVisibleInGame_PopUp() && MenuManager.IN_GAME_POP_UP_MENU_ID == 51) {
/* 1395 */                   Game.menuManager.setVisibleInGame_PopUp(false);
/*      */                 } else {
/*      */                   
/* 1398 */                   InGame_Battlefield.armyDivision = Game.getProvince(Game.getCiv(Game.player.iCivID).getArmyPosition(0)).getArmy(Game.getCiv(Game.player.iCivID).getArmyPositionKey(0));
/* 1399 */                   if (InGame_Battlefield.armyDivision != null) {
/* 1400 */                     Game.menuManager.rebuildInGame_Battlefield();
/*      */                   } else {
/* 1402 */                     Game.menuManager.setVisibleInGame_PopUp(false);
/*      */                   } 
/*      */                 } 
/* 1405 */               } catch (Exception ex) {
/* 1406 */                 CFG.exceptionStack(ex);
/*      */               } 
/*      */             }
/*      */           }
/*      */         });
/* 1411 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*      */     
/* 1413 */     buttonY += statsH2 + CFG.PADDING;
/* 1414 */     buttonX = paddingLeft;
/*      */ 
/*      */     
/* 1417 */     if (CFG.debugMode) {
/* 1418 */       List<MenuElement> debugList = InGame_Civ_AI.getMenuElements(iActiveCivID, buttonY, menuWidth);
/*      */       
/* 1420 */       for (int j = 0, iSize = debugList.size(); j < iSize; j++) {
/* 1421 */         menuElements.add(debugList.get(j));
/* 1422 */         buttonY = Math.max(buttonY, ((MenuElement)debugList.get(j)).getPosY() + ((MenuElement)debugList.get(j)).getHeight() + CFG.PADDING);
/*      */       } 
/*      */     } 
/*      */     
/* 1426 */     if (iActiveCivID == Game.player.iCivID) {
/*      */       
/* 1428 */       menuElements.add(new Text_Title_Diplomacy(Game.lang.get("Diplomacy"), Images.boxTitleBORDERWIDTH, buttonY, (menuWidth - Images.boxTitleBORDERWIDTH * 2) / 2, CFG.BUTTON_HEIGHT4, diplomacyMode)
/*      */           {
/*      */             public void actionElement() {
/* 1431 */               InGame_Civ.diplomacyMode = !InGame_Civ.diplomacyMode;
/* 1432 */               if (Game.mapModes.iActiveMapModeID != Game.mapModes.MODE_DIPLOMACY) {
/* 1433 */                 Game.mapModes.setActiveViewID(Game.mapModes.MODE_DIPLOMACY);
/*      */               }
/*      */               
/* 1436 */               InGame_Civ.iRebuildToCivID = InGame_Civ.iActiveCivID;
/* 1437 */               Game.menuManager.rebuildInGame_Civ(true);
/* 1438 */               InGame_Civ.lTime = 0L;
/*      */             }
/*      */ 
/*      */             
/*      */             public int getSFX() {
/* 1443 */               return Game.soundsManager.getTab();
/*      */             }
/*      */           });
/* 1446 */       menuElements.add(new Text_Title_Diplomacy(Game.lang.get("Civilizations"), Images.boxTitleBORDERWIDTH + (menuWidth - Images.boxTitleBORDERWIDTH * 2) / 2, buttonY, (menuWidth - Images.boxTitleBORDERWIDTH * 2) / 2, CFG.BUTTON_HEIGHT4, !diplomacyMode)
/*      */           {
/*      */             public void actionElement() {
/* 1449 */               InGame_Civ.diplomacyMode = !InGame_Civ.diplomacyMode;
/* 1450 */               if (Game.mapModes.iActiveMapModeID != Game.mapModes.MODE_DIPLOMACY) {
/* 1451 */                 Game.mapModes.setActiveViewID(Game.mapModes.MODE_DIPLOMACY);
/*      */               }
/*      */               
/* 1454 */               InGame_Civ.iRebuildToCivID = InGame_Civ.iActiveCivID;
/* 1455 */               Game.menuManager.rebuildInGame_Civ(true);
/* 1456 */               InGame_Civ.lTime = 0L;
/*      */             }
/*      */ 
/*      */             
/*      */             public int getSFX() {
/* 1461 */               return Game.soundsManager.getTab();
/*      */             }
/*      */           });
/*      */     } else {
/*      */       
/* 1466 */       menuElements.add(new Text_Title_Diplomacy(Game.lang.get("Diplomacy"), Images.boxTitleBORDERWIDTH, buttonY, (menuWidth - Images.boxTitleBORDERWIDTH * 2) / 2, CFG.BUTTON_HEIGHT4, (diplomacyMode || iActiveCivID == Game.player.iCivID))
/*      */           {
/*      */             public void actionElement() {
/* 1469 */               InGame_Civ.diplomacyMode = !InGame_Civ.diplomacyMode;
/* 1470 */               if (Game.mapModes.iActiveMapModeID != Game.mapModes.MODE_DIPLOMACY) {
/* 1471 */                 Game.mapModes.setActiveViewID(Game.mapModes.MODE_DIPLOMACY);
/*      */               }
/*      */               
/* 1474 */               InGame_Civ.iRebuildToCivID = InGame_Civ.iActiveCivID;
/* 1475 */               Game.menuManager.rebuildInGame_Civ(true);
/* 1476 */               InGame_Civ.lTime = 0L;
/*      */             }
/*      */ 
/*      */             
/*      */             public int getSFX() {
/* 1481 */               return Game.soundsManager.getTab();
/*      */             }
/*      */           });
/* 1484 */       menuElements.add(new Text_Title_Diplomacy(Game.lang.get("Interactions"), Images.boxTitleBORDERWIDTH + (menuWidth - Images.boxTitleBORDERWIDTH * 2) / 2, buttonY, (menuWidth - Images.boxTitleBORDERWIDTH * 2) / 2, CFG.BUTTON_HEIGHT4, (!diplomacyMode && iActiveCivID != Game.player.iCivID))
/*      */           {
/*      */             public void actionElement() {
/* 1487 */               InGame_Civ.diplomacyMode = !InGame_Civ.diplomacyMode;
/* 1488 */               if (Game.mapModes.iActiveMapModeID != Game.mapModes.MODE_DIPLOMACY) {
/* 1489 */                 Game.mapModes.setActiveViewID(Game.mapModes.MODE_DIPLOMACY);
/*      */               }
/*      */               
/* 1492 */               InGame_Civ.iRebuildToCivID = InGame_Civ.iActiveCivID;
/* 1493 */               Game.menuManager.rebuildInGame_Civ(true);
/* 1494 */               InGame_Civ.lTime = 0L;
/*      */             }
/*      */ 
/*      */             
/*      */             public int getSFX() {
/* 1499 */               return Game.soundsManager.getTab();
/*      */             }
/*      */           });
/*      */     } 
/*      */ 
/*      */     
/* 1505 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight();
/*      */ 
/*      */     
/* 1508 */     int leftW = menuWidth - paddingLeft * 2 - ButtonFlag_Diplomacy.getButtonWidth() * 4 - CFG.PADDING * 4;
/* 1509 */     int lineH = ImageManager.getImage(Images.flagDiplomacyOver).getHeight() + CFG.PADDING * 2;
/* 1510 */     int maxIconW = ImageManager.getImage(Images.relations).getWidth() + CFG.PADDING * 2;
/*      */     
/* 1512 */     int tOpinion = (int)(Game.getCiv(iActiveCivID)).diplomacy.getRelation(Game.player.iCivID);
/* 1513 */     int tOpinionW = menuWidth - paddingLeft * 2 - leftW;
/*      */ 
/*      */     
/* 1516 */     if (iActiveCivID != Game.player.iCivID) {
/* 1517 */       menuElements.add(new Text_Static_Opinion(((tOpinion > 0) ? "+" : "") + tOpinion, CFG.FONT_REGULAR_SMALL, -1, paddingLeft + leftW, buttonY, tOpinionW / 2, lineH, tOpinion, false)
/*      */           {
/*      */             public void buildElementHover() {
/* 1520 */               this.menuElementHover = InGame_Civ.getHoverBetweenCivilizations(InGame_Civ.iActiveCivID, Game.player.iCivID, false, false);
/*      */             }
/*      */ 
/*      */             
/*      */             public void actionElement() {
/* 1525 */               InGame_Civ.diplomacyMode = !InGame_Civ.diplomacyMode;
/* 1526 */               if (Game.mapModes.iActiveMapModeID != Game.mapModes.MODE_DIPLOMACY) {
/* 1527 */                 Game.mapModes.setActiveViewID(Game.mapModes.MODE_DIPLOMACY);
/*      */               }
/*      */               
/* 1530 */               InGame_Civ.iRebuildToCivID = InGame_Civ.iActiveCivID;
/* 1531 */               Game.menuManager.rebuildInGame_Civ(true);
/* 1532 */               InGame_Civ.lTime = 0L;
/*      */             }
/*      */ 
/*      */             
/*      */             public int getSFX() {
/* 1537 */               return Game.soundsManager.getTab();
/*      */             }
/*      */           });
/* 1540 */       menuElements.add(new Text_Static_Opinion(DiplomacyManager.getOpinion_String(tOpinion), CFG.FONT_REGULAR_SMALL, -1, paddingLeft + leftW + tOpinionW / 2, buttonY, tOpinionW / 2, lineH, tOpinion, true)
/*      */           {
/*      */             public void buildElementHover() {
/* 1543 */               this.menuElementHover = InGame_Civ.getHoverBetweenCivilizations(InGame_Civ.iActiveCivID, Game.player.iCivID, false, false);
/*      */             }
/*      */ 
/*      */             
/*      */             public void actionElement() {
/* 1548 */               InGame_Civ.diplomacyMode = !InGame_Civ.diplomacyMode;
/* 1549 */               if (Game.mapModes.iActiveMapModeID != Game.mapModes.MODE_DIPLOMACY) {
/* 1550 */                 Game.mapModes.setActiveViewID(Game.mapModes.MODE_DIPLOMACY);
/*      */               }
/*      */               
/* 1553 */               InGame_Civ.iRebuildToCivID = InGame_Civ.iActiveCivID;
/* 1554 */               Game.menuManager.rebuildInGame_Civ(true);
/* 1555 */               InGame_Civ.lTime = 0L;
/*      */             }
/*      */ 
/*      */             
/*      */             public int getSFX() {
/* 1560 */               return Game.soundsManager.getTab();
/*      */             }
/*      */           });
/* 1563 */       menuElements.add(new TextIcon2_HorizontalSplit(Game.lang.get("Opinion"), Images.relations, paddingLeft, buttonY, leftW, lineH, maxIconW, menuWidth - paddingLeft * 2)
/*      */           {
/*      */             public void actionElement() {
/* 1566 */               InGame_Civ.diplomacyMode = !InGame_Civ.diplomacyMode;
/* 1567 */               if (Game.mapModes.iActiveMapModeID != Game.mapModes.MODE_DIPLOMACY) {
/* 1568 */                 Game.mapModes.setActiveViewID(Game.mapModes.MODE_DIPLOMACY);
/*      */               }
/*      */               
/* 1571 */               InGame_Civ.iRebuildToCivID = InGame_Civ.iActiveCivID;
/* 1572 */               Game.menuManager.rebuildInGame_Civ(true);
/* 1573 */               InGame_Civ.lTime = 0L;
/*      */             }
/*      */ 
/*      */             
/*      */             public int getSFX() {
/* 1578 */               return Game.soundsManager.getTab();
/*      */             }
/*      */           });
/* 1581 */       buttonY += lineH;
/*      */     } 
/*      */     
/* 1584 */     for (int i = 0; i < (Game.getCiv(iActiveCivID)).inAlliance.size(); i++) {
/*      */       try {
/* 1586 */         buttonX = paddingLeft + leftW + CFG.PADDING;
/* 1587 */         menuElements.add(new ButtonFlag_Diplomacy_Alliance(((Integer)(Game.getCiv(iActiveCivID)).inAlliance.get(i)).intValue(), paddingLeft + leftW + CFG.PADDING, buttonY + CFG.PADDING, true));
/* 1588 */         menuElements.add(new TextIcon2_HorizontalSplit(Game.lang.get(((Alliance)Game.alliancesSpecial.get(((Integer)(Game.getCiv(iActiveCivID)).inAlliance.get(i)).intValue())).Name_Alliance), Images.alliance, paddingLeft, buttonY, leftW, lineH, maxIconW, menuWidth - paddingLeft * 2) {
/* 1589 */               int id = 0;
/*      */               public void setCurrent(int nCurrent) {
/* 1591 */                 this.id = nCurrent;
/*      */               }
/*      */               
/*      */               public void actionElement() {
/* 1595 */                 InGame_Civ_List.civsList.clear();
/* 1596 */                 InGame_Civ_List.civsListTitle = Game.lang.get(((Alliance)Game.alliancesSpecial.get(((Integer)(Game.getCiv(InGame_Civ.iActiveCivID)).inAlliance.get(this.id)).intValue())).Name_Alliance);
/* 1597 */                 InGame_Civ_List.civsListTitle2 = Game.getCiv(InGame_Civ.iActiveCivID).getCivName();
/*      */                 
/* 1599 */                 InGame_Civ_List.civsList.add(Integer.valueOf(((Alliance)Game.alliancesSpecial.get(((Integer)(Game.getCiv(InGame_Civ.iActiveCivID)).inAlliance.get(this.id)).intValue())).iLeaderCivID));
/*      */                 int i;
/* 1601 */                 for (i = ((Alliance)Game.alliancesSpecial.get(((Integer)(Game.getCiv(InGame_Civ.iActiveCivID)).inAlliance.get(this.id)).intValue())).firstTier.size() - 1; i >= 0; i--) {
/* 1602 */                   InGame_Civ_List.addCiv(((Integer)((Alliance)Game.alliancesSpecial.get(((Integer)(Game.getCiv(InGame_Civ.iActiveCivID)).inAlliance.get(this.id)).intValue())).firstTier.get(i)).intValue());
/*      */                 }
/*      */                 
/* 1605 */                 for (i = ((Alliance)Game.alliancesSpecial.get(((Integer)(Game.getCiv(InGame_Civ.iActiveCivID)).inAlliance.get(this.id)).intValue())).secondTier.size() - 1; i >= 0; i--) {
/* 1606 */                   InGame_Civ_List.addCiv(((Integer)((Alliance)Game.alliancesSpecial.get(((Integer)(Game.getCiv(InGame_Civ.iActiveCivID)).inAlliance.get(this.id)).intValue())).secondTier.get(i)).intValue());
/*      */                 }
/*      */                 
/* 1609 */                 InGame_Civ_List.addCiv(InGame_Civ.iActiveCivID);
/*      */                 
/* 1611 */                 Game.menuManager.rebuildInGame_Civ_List();
/*      */               }
/*      */ 
/*      */               
/*      */               public int getSFX() {
/* 1616 */                 return Game.soundsManager.getTab();
/*      */               }
/*      */             });
/* 1619 */         ((MenuElement)menuElements.get(menuElements.size() - 1)).setCurrent(i);
/* 1620 */         buttonY += Math.max(lineH, ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight());
/* 1621 */       } catch (Exception ex) {
/* 1622 */         CFG.exceptionStack(ex);
/*      */       } 
/*      */     } 
/*      */     
/* 1626 */     buttonX = paddingLeft + leftW + CFG.PADDING;
/*      */     
/* 1628 */     if (Game.getCiv(iActiveCivID).getPuppetOfCivID() != Game.getCiv(iActiveCivID).getCivID()) {
/* 1629 */       buttonX = paddingLeft + leftW + CFG.PADDING;
/* 1630 */       menuElements.add(new ButtonFlag_Diplomacy(Game.getCiv(iActiveCivID).getPuppetOfCivID(), paddingLeft + leftW + CFG.PADDING, buttonY + CFG.PADDING, true, true, false));
/*      */       
/* 1632 */       if (iActiveCivID != Game.player.iCivID) {
/* 1633 */         int libertyWidth = menuWidth - paddingLeft - paddingLeft + leftW + CFG.PADDING * 2 + ButtonFlag_Diplomacy.getButtonWidth();
/* 1634 */         menuElements.add(new Text_Static("" + CFG.getPrecision2((Game.getCiv(Game.getCiv(iActiveCivID).getPuppetOfCivID())).diplomacy.getVassal_LibertyDesire(iActiveCivID), 10) + "%", CFG.FONT_REGULAR_SMALL, -1, paddingLeft + leftW + CFG.PADDING * 2 + ButtonFlag_Diplomacy.getButtonWidth(), buttonY, libertyWidth, lineH)
/*      */             {
/*      */               public String getTextToDraw() {
/* 1637 */                 return this.sText;
/*      */               }
/*      */ 
/*      */               
/*      */               public void buildElementHover() {
/* 1642 */                 List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 1643 */                 List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */                 
/* 1645 */                 nData.add(new MenuElement_HoverElement_Type_Button_TextBonusFlag(Game.getCiv(InGame_Civ.iActiveCivID).getCivName(), "", InGame_Civ.iActiveCivID, CFG.FONT_BOLD_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD, Colors.HOVER_GOLD));
/* 1646 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 1647 */                 nData.clear();
/*      */                 
/* 1649 */                 nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("LibertyDesire") + ": ", CFG.getPrecision2((Game.getCiv(Game.getCiv(InGame_Civ.iActiveCivID).getPuppetOfCivID())).diplomacy.getVassal_LibertyDesire(InGame_Civ.iActiveCivID), 10) + "%", Images.revolutionRisk, CFG.FONT_BOLD, CFG.FONT_BOLD, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 1650 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 1651 */                 nData.clear();
/*      */                 
/* 1653 */                 this.menuElementHover = new MenuElement_Hover(nElements);
/*      */               }
/*      */             });
/*      */       } 
/*      */       
/* 1658 */       menuElements.add(new TextIcon2_HorizontalSplit(Game.lang.get(Game_Ages.getLord()), Images.vassal, paddingLeft, buttonY, leftW, lineH, maxIconW, menuWidth - paddingLeft * 2)
/*      */           {
/*      */             public void actionElement() {
/* 1661 */               InGame_Civ_List.civsList.clear();
/* 1662 */               InGame_Civ_List.civsListTitle = Game.lang.get(Game_Ages.getLord());
/* 1663 */               InGame_Civ_List.civsListTitle2 = Game.getCiv(InGame_Civ.iActiveCivID).getCivName();
/*      */               
/* 1665 */               InGame_Civ_List.civsList.add(Integer.valueOf(InGame_Civ.iActiveCivID));
/* 1666 */               InGame_Civ_List.civsList.add(Integer.valueOf(Game.getCiv(InGame_Civ.iActiveCivID).getPuppetOfCivID()));
/*      */               
/* 1668 */               Game.menuManager.rebuildInGame_Civ_List();
/*      */             }
/*      */           });
/*      */       
/* 1672 */       buttonY += lineH;
/*      */     } 
/*      */     
/* 1675 */     if (iActiveCivID == Game.player.iCivID && !diplomacyMode) {
/* 1676 */       buttonY += CFG.PADDING;
/*      */       
/* 1678 */       int buttonW = (menuWidth - paddingLeft * 2 - CFG.PADDING * 3) / 4;
/* 1679 */       int buttonH = (int)(buttonW * 1.1F);
/* 1680 */       buttonX = paddingLeft;
/*      */       
/* 1682 */       if (!relationsMode) {
/* 1683 */         List<MenuElement> tempElements = new ArrayList<>();
/*      */         
/* 1685 */         if (Game.getCiv(Game.player.iCivID).getNumOfProvinces() <= 0) {
/* 1686 */           tempElements.add(new ButtonDiplomacy(Game.lang.get("Provinces") + ": " + Game.getCiv(Game.player.iCivID).getNumOfProvinces(), Images.provinces, buttonX, buttonY, menuWidth - paddingLeft * 2, buttonH)
/*      */               {
/*      */                 public void actionElement() {}
/*      */ 
/*      */ 
/*      */ 
/*      */                 
/*      */                 public Color getColorHover1() {
/* 1694 */                   return new Color(DiplomacyManager.COLOR_RED.r, DiplomacyManager.COLOR_RED.g, DiplomacyManager.COLOR_RED.b, 0.15F);
/*      */                 }
/*      */ 
/*      */                 
/*      */                 public Color getColorHover2() {
/* 1699 */                   return new Color(DiplomacyManager.COLOR_RED.r, DiplomacyManager.COLOR_RED.g, DiplomacyManager.COLOR_RED.b, 0.5F);
/*      */                 }
/*      */ 
/*      */                 
/*      */                 public void buildElementHover() {
/* 1704 */                   List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 1705 */                   List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */                   
/* 1707 */                   nData.add(new MenuElement_HoverElement_Type_Button_TextBonusFlag(Game.getCiv(Game.player.iCivID).getCivName(), "", Game.player.iCivID, CFG.FONT_BOLD_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD, Colors.HOVER_GOLD));
/* 1708 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 1709 */                   nData.clear();
/*      */                   
/* 1711 */                   nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Provinces") + ": ", CFG.FONT_BOLD, Colors.HOVER_LEFT));
/* 1712 */                   nData.add(new MenuElement_HoverElement_Type_TextTitle("" + Game.getCiv(Game.player.iCivID).getNumOfProvinces(), CFG.FONT_BOLD, Colors.HOVER_NEGATIVE));
/* 1713 */                   nData.add(new MenuElement_HoverElement_Type_ImageTitle(Images.provinces, CFG.PADDING, 0));
/* 1714 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 1715 */                   nData.clear();
/*      */                   
/* 1717 */                   this.menuElementHover = new MenuElement_Hover(nElements);
/*      */                 }
/*      */ 
/*      */                 
/*      */                 public boolean getIsHovered() {
/* 1722 */                   return true;
/*      */                 }
/*      */ 
/*      */                 
/*      */                 public int getSFX() {
/* 1727 */                   return SoundsManager.SOUND_CLICK_TOP;
/*      */                 }
/*      */               });
/*      */         } else {
/*      */           
/* 1732 */           tempElements.add(new ButtonDiplomacy(Game.lang.get("ImproveRelations"), Images.relationsUp, buttonX, buttonY, buttonW, buttonH)
/*      */               {
/*      */                 public void buildElementHover() {
/* 1735 */                   List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 1736 */                   List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */                   
/* 1738 */                   nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("ImproveRelations"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 1739 */                   nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.relationsUp, CFG.PADDING, 0));
/* 1740 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 1741 */                   nData.clear();
/*      */                   
/* 1743 */                   nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("SelectOnMap"), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 1744 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 1745 */                   nData.clear();
/*      */                   
/* 1747 */                   this.menuElementHover = new MenuElement_Hover(nElements);
/*      */                 }
/*      */ 
/*      */                 
/*      */                 public void actionElement() {
/* 1752 */                   if (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_DIPLOMACY_IMPROVE_RELATIONS) {
/* 1753 */                     Game.mapModes.setActiveViewID(Game.mapModes.MODE_DIPLOMACY);
/*      */                   } else {
/*      */                     
/* 1756 */                     Game.mapModes.setActiveViewID(Game.mapModes.MODE_DIPLOMACY_IMPROVE_RELATIONS);
/*      */                   } 
/*      */                   
/* 1759 */                   InGame_Civ.iRebuildToCivID = InGame_Civ.iActiveCivID;
/* 1760 */                   Game.menuManager.rebuildInGame_Civ(true);
/* 1761 */                   InGame_Civ.lTime = 0L;
/*      */                 }
/*      */ 
/*      */                 
/*      */                 public Color getColorHover1() {
/* 1766 */                   return new Color(DiplomacyManager.COLOR_GREEN.r, DiplomacyManager.COLOR_GREEN.g, DiplomacyManager.COLOR_GREEN.b, 0.15F);
/*      */                 }
/*      */ 
/*      */                 
/*      */                 public Color getColorHover2() {
/* 1771 */                   return new Color(DiplomacyManager.COLOR_GREEN.r, DiplomacyManager.COLOR_GREEN.g, DiplomacyManager.COLOR_GREEN.b, 0.5F);
/*      */                 }
/*      */ 
/*      */                 
/*      */                 public boolean getIsHovered() {
/* 1776 */                   return (super.getIsHovered() || Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_DIPLOMACY_IMPROVE_RELATIONS);
/*      */                 }
/*      */ 
/*      */                 
/*      */                 public int getSFX() {
/* 1781 */                   return SoundsManager.SOUND_CLICK_TOP;
/*      */                 }
/*      */               });
/*      */           
/* 1785 */           tempElements.add(new ButtonDiplomacy(Game.lang.get("DamageRelations"), Images.relationsDown, buttonX, buttonY, buttonW, buttonH)
/*      */               {
/*      */                 public void actionElement() {
/* 1788 */                   if (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_DIPLOMACY_DAMAGE_RELATIONS) {
/* 1789 */                     Game.mapModes.setActiveViewID(Game.mapModes.MODE_DIPLOMACY);
/*      */                   } else {
/*      */                     
/* 1792 */                     Game.mapModes.setActiveViewID(Game.mapModes.MODE_DIPLOMACY_DAMAGE_RELATIONS);
/*      */                   } 
/*      */                   
/* 1795 */                   InGame_Civ.iRebuildToCivID = InGame_Civ.iActiveCivID;
/* 1796 */                   Game.menuManager.rebuildInGame_Civ(true);
/* 1797 */                   InGame_Civ.lTime = 0L;
/*      */                 }
/*      */ 
/*      */                 
/*      */                 public void buildElementHover() {
/* 1802 */                   List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 1803 */                   List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */                   
/* 1805 */                   nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("DamageRelations"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 1806 */                   nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.relationsDown, CFG.PADDING, 0));
/* 1807 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 1808 */                   nData.clear();
/*      */                   
/* 1810 */                   nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("SelectOnMap"), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 1811 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 1812 */                   nData.clear();
/*      */                   
/* 1814 */                   this.menuElementHover = new MenuElement_Hover(nElements);
/*      */                 }
/*      */ 
/*      */                 
/*      */                 public Color getColorHover1() {
/* 1819 */                   return new Color(DiplomacyManager.COLOR_RED.r, DiplomacyManager.COLOR_RED.g, DiplomacyManager.COLOR_RED.b, 0.15F);
/*      */                 }
/*      */ 
/*      */                 
/*      */                 public Color getColorHover2() {
/* 1824 */                   return new Color(DiplomacyManager.COLOR_RED.r, DiplomacyManager.COLOR_RED.g, DiplomacyManager.COLOR_RED.b, 0.5F);
/*      */                 }
/*      */ 
/*      */                 
/*      */                 public boolean getIsHovered() {
/* 1829 */                   return (super.getIsHovered() || Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_DIPLOMACY_DAMAGE_RELATIONS);
/*      */                 }
/*      */ 
/*      */                 
/*      */                 public int getSFX() {
/* 1834 */                   return SoundsManager.SOUND_CLICK_TOP;
/*      */                 }
/*      */               });
/*      */           
/* 1838 */           tempElements.add(new ButtonDiplomacy(Game.lang.get("Rivals"), Images.rivals, buttonX, buttonY, buttonW, buttonH)
/*      */               {
/*      */                 public void actionElement() {
/* 1841 */                   InGame_Civ.actionRivals();
/*      */                 }
/*      */ 
/*      */                 
/*      */                 public void buildElementHover() {
/* 1846 */                   List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 1847 */                   List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */                   
/* 1849 */                   nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("ChooseYourRivals"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 1850 */                   nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.rivals, CFG.PADDING, 0));
/* 1851 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 1852 */                   nData.clear();
/*      */                   
/* 1854 */                   nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Rivals") + ": ", "" + (Game.getCiv(InGame_Civ.iActiveCivID)).diplomacy.rivals.size() + " / " + GameValues.rivals.RIVALS_LIMIT, Images.rivals, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 1855 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 1856 */                   nData.clear();
/*      */                   
/* 1858 */                   nData.add(new MenuElement_HoverElement_Type_Line());
/* 1859 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 1860 */                   nData.clear();
/*      */                   
/* 1862 */                   nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("MaximumManpower") + ": ", "+" + CFG.getPrecision2(((Game.getCiv(InGame_Civ.iActiveCivID)).diplomacy.rivals.size() * GameValues.rivals.RIVAL_MANPOWER_MIN), 1), Game_Calendar.IMG_MANPOWER, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, !(Game.getCiv(InGame_Civ.iActiveCivID)).diplomacy.rivals.isEmpty() ? Colors.HOVER_GOLD : Colors.HOVER_NEUTRAL));
/* 1863 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 1864 */                   nData.clear();
/*      */                   
/* 1866 */                   nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("MonthlyLegacy") + ": ", "+" + CFG.getPrecision2((Game.getCiv(InGame_Civ.iActiveCivID)).diplomacy.rivals.size() * GameValues.rivals.RIVAL_LEGACY_MIN, 100), Images.legacy, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, !(Game.getCiv(InGame_Civ.iActiveCivID)).diplomacy.rivals.isEmpty() ? Colors.HOVER_GOLD : Colors.HOVER_NEUTRAL));
/* 1867 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 1868 */                   nData.clear();
/*      */ 
/*      */                   
/* 1871 */                   if (!(Game.getCiv(InGame_Civ.iActiveCivID)).diplomacy.rivals.isEmpty()) {
/* 1872 */                     nData.add(new MenuElement_HoverElement_Type_Line());
/* 1873 */                     nElements.add(new MenuElement_HoverElement(nData));
/* 1874 */                     nData.clear();
/*      */                     
/* 1876 */                     if (!(Game.getCiv(InGame_Civ.iActiveCivID)).diplomacy.rivals.isEmpty()) {
/* 1877 */                       Iterator<Map.Entry<Integer, Diplomacy.DiplomacyData>> it = (Game.getCiv(InGame_Civ.iActiveCivID)).diplomacy.rivals.entrySet().iterator();
/*      */ 
/*      */                       
/* 1880 */                       while (it.hasNext()) {
/* 1881 */                         Diplomacy.DiplomacyData tData = (Diplomacy.DiplomacyData)((Map.Entry)it.next()).getValue();
/*      */                         
/* 1883 */                         nData.add(new MenuElement_HoverElement_Type_Button_TextBonusFlag(Game.getCiv(tData.iCivID).getCivName(), "", tData.iCivID, CFG.FONT_BOLD_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD, Colors.HOVER_GOLD));
/* 1884 */                         nElements.add(new MenuElement_HoverElement(nData));
/* 1885 */                         nData.clear();
/*      */                       } 
/*      */                     } 
/*      */                   } 
/*      */                   
/* 1890 */                   this.menuElementHover = new MenuElement_Hover(nElements);
/*      */                 }
/*      */ 
/*      */                 
/*      */                 public Color getColorHover1() {
/* 1895 */                   return new Color(DiplomacyManager.COLOR_RED.r, DiplomacyManager.COLOR_RED.g, DiplomacyManager.COLOR_RED.b, 0.15F);
/*      */                 }
/*      */ 
/*      */                 
/*      */                 public Color getColorHover2() {
/* 1900 */                   return new Color(DiplomacyManager.COLOR_RED.r, DiplomacyManager.COLOR_RED.g, DiplomacyManager.COLOR_RED.b, 0.5F);
/*      */                 }
/*      */ 
/*      */                 
/*      */                 public int getSFX() {
/* 1905 */                   return SoundsManager.SOUND_CLICK_TOP;
/*      */                 }
/*      */               });
/*      */           
/* 1909 */           tempElements.add(new ButtonDiplomacy(Game.lang.get("FormAlliance"), Images.alliance, buttonX, buttonY, buttonW, buttonH)
/*      */               {
/*      */                 public void actionElement() {
/* 1912 */                   if (Game.menuManager.getVisibleInGame_PopUp() && MenuManager.IN_GAME_POP_UP_MENU_ID == 47) {
/* 1913 */                     Game.menuManager.setVisibleInGame_PopUp(false);
/*      */                   } else {
/* 1915 */                     Game.menuManager.rebuildInGame_AllianceList();
/*      */                   } 
/*      */                 }
/*      */ 
/*      */                 
/*      */                 public Color getColorHover1() {
/* 1921 */                   return new Color(DiplomacyManager.COLOR_ALLIANCE.r, DiplomacyManager.COLOR_ALLIANCE.g, DiplomacyManager.COLOR_ALLIANCE.b, 0.15F);
/*      */                 }
/*      */ 
/*      */                 
/*      */                 public Color getColorHover2() {
/* 1926 */                   return new Color(DiplomacyManager.COLOR_ALLIANCE.r, DiplomacyManager.COLOR_ALLIANCE.g, DiplomacyManager.COLOR_ALLIANCE.b, 0.5F);
/*      */                 }
/*      */ 
/*      */                 
/*      */                 public int getSFX() {
/* 1931 */                   return SoundsManager.SOUND_CLICK_TOP;
/*      */                 }
/*      */               });
/*      */         } 
/*      */         
/*      */         int j, iSize;
/*      */         
/* 1938 */         for (j = 0, iSize = tempElements.size(); j < iSize; j++) {
/* 1939 */           ((MenuElement)tempElements.get(j)).setPosX(buttonX);
/* 1940 */           ((MenuElement)tempElements.get(j)).setPosY(buttonY);
/* 1941 */           buttonX += ((MenuElement)tempElements.get(j)).getWidth() + CFG.PADDING;
/*      */           
/* 1943 */           menuElements.add(tempElements.get(j));
/*      */           
/* 1945 */           if ((j + 1) % 4 == 0 || j == iSize - 1) {
/* 1946 */             buttonY += ((MenuElement)tempElements.get(j)).getHeight() + CFG.PADDING;
/* 1947 */             buttonX = paddingLeft;
/*      */           } 
/*      */         } 
/*      */         
/* 1951 */         tempElements.clear();
/*      */         
/* 1953 */         if (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_DIPLOMACY_IMPROVE_RELATIONS) {
/* 1954 */           menuElements.add(new Text_StaticBG(Game.lang.get("ChooseAProvince"), CFG.FONT_REGULAR, -1, paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.BUTTON_HEIGHT2));
/* 1955 */           buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */         }
/* 1957 */         else if (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_DIPLOMACY_DAMAGE_RELATIONS) {
/* 1958 */           menuElements.add(new Text_StaticBG(Game.lang.get("ChooseAProvince"), CFG.FONT_REGULAR, -1, paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.BUTTON_HEIGHT2));
/* 1959 */           buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */         } 
/*      */         
/* 1962 */         if (!GameValues.diplomacy.SHOW_LIST_OF_CIVS_RELATIONS_IN_PLAYERS_CIV_VIEW) {
/* 1963 */           menuElements.add(new ButtonStatsRectIMG_Active_Click(Game.lang.get("Relations"), Images.relations, paddingLeft, buttonY, (menuWidth - paddingLeft * 2 - CFG.PADDING) / 2, CFG.BUTTON_HEIGHT3, maxIconW, 0, true)
/*      */               {
/*      */                 public void actionElement() {
/* 1966 */                   InGame_Civ.relationsMode = !InGame_Civ.relationsMode;
/*      */                   
/* 1968 */                   InGame_Civ.iRebuildToCivID = InGame_Civ.iActiveCivID;
/* 1969 */                   Game.menuManager.rebuildInGame_Civ(true);
/* 1970 */                   InGame_Civ.lTime = 0L;
/*      */                 }
/*      */               });
/* 1973 */           menuElements.add(new ButtonStatsRectIMG_Active_Click(Game.lang.get("Government"), Images.government, paddingLeft + CFG.PADDING + (menuWidth - paddingLeft * 2 - CFG.PADDING) / 2, buttonY, (menuWidth - paddingLeft * 2 - CFG.PADDING) / 2, CFG.BUTTON_HEIGHT3, maxIconW, 0, true)
/*      */               {
/*      */                 public void actionElement() {
/* 1976 */                   Game.menuManager.setVisibleInGame_Civ(false);
/*      */                   
/* 1978 */                   InGame_Court.iActiveCivID = Game.player.iCivID;
/* 1979 */                   InGame_CourtOptions.iActiveID = InGame_CourtOptions.iGovernmentID;
/* 1980 */                   InGame_CourtOptions2.disableAllViews();
/*      */                   
/* 1982 */                   Game.menuManager.rebuildInGame_Government();
/* 1983 */                   Game.menuManager.setVisibleInGame_Court(true);
/*      */                   
/* 1985 */                   InGame_Court.lTime = 0L;
/*      */                 }
/*      */               });
/* 1988 */           buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */         } 
/*      */         
/* 1991 */         menuElements.add(new Text_Title_v2Center(Game.lang.get("FormableCivilizations"), -1, Images.boxTitleBORDERWIDTH, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 6));
/* 1992 */         buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */         
/* 1994 */         if (!(Game.getCiv(Game.player.iCivID)).sTagsCanForm.isEmpty()) {
/* 1995 */           buttonX = paddingLeft2;
/*      */           
/*      */           try {
/* 1998 */             for (j = 0; j < (Game.getCiv(Game.player.iCivID)).sTagsCanForm.size(); j++) {
/* 1999 */               buttonY += CFG.PADDING;
/*      */               
/* 2001 */               menuElements.add(new ButtonFlag_Formable(j, buttonX, buttonY)
/*      */                   {
/*      */                     public void buildElementHover() {
/* 2004 */                       this.menuElementHover = FormableCivManager.getHover(getCurrent());
/*      */                     }
/*      */ 
/*      */                     
/*      */                     public void actionElement() {
/* 2009 */                       Game.menuManager.setVisibleInGame_Civ(false);
/* 2010 */                       Game.menuManager.setVisibleInGame_CivBonuses(false);
/*      */                       
/* 2012 */                       InGame_FormCiv.GO_BACK_TO_COURT = false;
/*      */                       
/* 2014 */                       Game.menuManager.rebuildInGame_FormCiv(getCurrent());
/* 2015 */                       Game.mapModes.setActiveViewID(Game.mapModes.MODE_FORM_CIV);
/*      */                     }
/*      */                   });
/*      */               
/* 2019 */               buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*      */               
/* 2021 */               int bHeight = (ButtonFlag_Formable.getButtonHeight() - CFG.PADDING) / 2;
/*      */ 
/*      */               
/* 2024 */               menuElements.add(new Text_StaticBG_RulerTitle(Game.lang.getCiv((Game.getCiv(Game.player.iCivID)).sTagsCanForm.get(j)), buttonX, buttonY, menuWidth - buttonX - paddingLeft2, bHeight)
/*      */                   {
/*      */                     int id;
/*      */                     
/*      */                     public int getCurrent() {
/* 2029 */                       return this.id;
/*      */                     }
/*      */ 
/*      */                     
/*      */                     public void setCurrent(int nCurrent) {
/* 2034 */                       this.id = nCurrent;
/*      */                     }
/*      */ 
/*      */                     
/*      */                     public void actionElement() {
/* 2039 */                       Game.menuManager.setVisibleInGame_Civ(false);
/* 2040 */                       Game.menuManager.setVisibleInGame_CivBonuses(false);
/*      */                       
/* 2042 */                       InGame_FormCiv.GO_BACK_TO_COURT = false;
/*      */                       
/* 2044 */                       Game.menuManager.rebuildInGame_FormCiv(getCurrent());
/* 2045 */                       Game.mapModes.setActiveViewID(Game.mapModes.MODE_FORM_CIV);
/*      */                     }
/*      */ 
/*      */                     
/*      */                     public void buildElementHover() {
/* 2050 */                       this.menuElementHover = FormableCivManager.getHover(getCurrent());
/*      */                     }
/*      */                   });
/* 2053 */               ((MenuElement)menuElements.get(menuElements.size() - 1)).setCurrent(j);
/*      */               
/* 2055 */               menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang
/* 2056 */                     .get("Provinces") + ": ", ((FormableCivManager.FormableCiv)Game.player.formableCivs
/* 2057 */                     .get(j)).getControlledProvinces(Game.player.iCivID) + " / " + ((FormableCivManager.FormableCiv)Game.player.formableCivs.get(j)).getProvincesSize_WithoutNeutral(), Images.provinces, buttonX, buttonY + bHeight + CFG.PADDING, menuWidth - buttonX - paddingLeft2, bHeight, maxIconW)
/*      */                   {
/*      */                     int id;
/*      */ 
/*      */ 
/*      */ 
/*      */                     
/*      */                     public int getCurrent() {
/* 2065 */                       return this.id;
/*      */                     }
/*      */ 
/*      */                     
/*      */                     public void setCurrent(int nCurrent) {
/* 2070 */                       this.id = nCurrent;
/*      */                     }
/*      */ 
/*      */                     
/*      */                     public void actionElement() {
/* 2075 */                       Game.menuManager.setVisibleInGame_Civ(false);
/* 2076 */                       Game.menuManager.setVisibleInGame_CivBonuses(false);
/*      */                       
/* 2078 */                       InGame_FormCiv.GO_BACK_TO_COURT = false;
/*      */                       
/* 2080 */                       Game.menuManager.rebuildInGame_FormCiv(getCurrent());
/* 2081 */                       Game.mapModes.setActiveViewID(Game.mapModes.MODE_FORM_CIV);
/*      */                     }
/*      */ 
/*      */                     
/*      */                     public void buildElementHover() {
/* 2086 */                       this.menuElementHover = FormableCivManager.getHover(getCurrent());
/*      */                     }
/*      */ 
/*      */                     
/*      */                     public Color getColorBonus() {
/* 2091 */                       return Colors.HOVER_GOLD;
/*      */                     }
/*      */                   });
/* 2094 */               ((MenuElement)menuElements.get(menuElements.size() - 1)).setCurrent(j);
/*      */               
/* 2096 */               buttonX = paddingLeft2;
/* 2097 */               buttonY += ButtonFlag_Formable.getButtonHeight() + CFG.PADDING;
/*      */               
/* 2099 */               menuElements.add(new Text_StaticBG_ID_FlagCiv_SpecialEmpty(paddingLeft, buttonY - ButtonFlag_Formable.getButtonHeight() + CFG.PADDING * 2, menuWidth - paddingLeft * 2, ButtonFlag_Formable.getButtonHeight() + CFG.PADDING * 2));
/*      */               
/* 2101 */               buttonY += CFG.PADDING;
/*      */             } 
/* 2103 */           } catch (Exception ex) {
/* 2104 */             CFG.exceptionStack(ex);
/*      */           } 
/*      */           
/* 2107 */           buttonX = paddingLeft;
/*      */         } else {
/*      */           
/* 2110 */           menuElements.add(new Text_StaticBG(Game.lang.get("None"), CFG.FONT_REGULAR, -1, paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.BUTTON_HEIGHT4));
/* 2111 */           buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */         }
/*      */       
/*      */       }
/* 2115 */       else if (!GameValues.diplomacy.SHOW_LIST_OF_CIVS_RELATIONS_IN_PLAYERS_CIV_VIEW) {
/* 2116 */         menuElements.add(new ButtonStatsRectIMG_Active_Click(Game.lang.get("Back"), Images.relations, paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.BUTTON_HEIGHT3, maxIconW, 0, true)
/*      */             {
/*      */               public void actionElement() {
/* 2119 */                 InGame_Civ.relationsMode = false;
/*      */                 
/* 2121 */                 InGame_Civ.iRebuildToCivID = InGame_Civ.iActiveCivID;
/* 2122 */                 Game.menuManager.rebuildInGame_Civ(true);
/* 2123 */                 InGame_Civ.lTime = 0L;
/*      */               }
/*      */             });
/* 2126 */         buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */       } 
/*      */     } 
/*      */ 
/*      */ 
/*      */     
/* 2132 */     if (diplomacyMode || iActiveCivID == Game.player.iCivID) {
/* 2133 */       if (iActiveCivID == Game.player.iCivID && !diplomacyMode) {
/* 2134 */         if (GameValues.diplomacy.SHOW_LIST_OF_CIVS_RELATIONS_IN_PLAYERS_CIV_VIEW || relationsMode) {
/*      */ 
/*      */           
/* 2137 */           int r0W0 = (int)((menuWidth - Images.boxTitleBORDERWIDTH * 2) * 0.175F);
/* 2138 */           int r0W = (int)((menuWidth - Images.boxTitleBORDERWIDTH * 2) * 0.45F);
/* 2139 */           int r1W = (int)((menuWidth - Images.boxTitleBORDERWIDTH * 2) * 0.375F);
/*      */           
/* 2141 */           buttonX = Images.boxTitleBORDERWIDTH;
/*      */           
/* 2143 */           menuElements.add(new Text_TitleBlueSort((iSortID == 0 || iSortID == 1), (iSortID == 1), Game.lang.get("Ranking"), -1, buttonX, buttonY, r0W0, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_BOLD_SMALL)
/*      */               {
/*      */                 public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*      */ 
/*      */                 
/*      */                 public void actionElement() {
/* 2149 */                   if (InGame_Civ.iSortID == 0) {
/* 2150 */                     InGame_Civ.iSortID = 1;
/*      */                   } else {
/* 2152 */                     InGame_Civ.iSortID = 0;
/*      */                   } 
/* 2154 */                   InGame_Civ.relationsMode = true;
/*      */                   
/* 2156 */                   InGame_Civ.iRebuildToCivID = InGame_Civ.iActiveCivID;
/* 2157 */                   Game.menuManager.rebuildInGame_Civ(true);
/* 2158 */                   InGame_Civ.lTime = 0L;
/*      */                 }
/*      */ 
/*      */                 
/*      */                 public void buildElementHover() {
/* 2163 */                   List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 2164 */                   List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */                   
/* 2166 */                   nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SortBy") + ": "));
/* 2167 */                   nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Ranking"), Colors.HOVER_GOLD));
/* 2168 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 2169 */                   nData.clear();
/*      */                   
/* 2171 */                   this.menuElementHover = new MenuElement_Hover(nElements);
/*      */                 }
/*      */               });
/* 2174 */           buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth();
/*      */           
/* 2176 */           menuElements.add(new Text_TitleBlueSort((iSortID == 2 || iSortID == 3), (iSortID == 3), Game.lang.get("Name"), -1, buttonX, buttonY, r0W, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_BOLD_SMALL)
/*      */               {
/*      */                 public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*      */ 
/*      */                 
/*      */                 public void actionElement() {
/* 2182 */                   if (InGame_Civ.iSortID == 2) {
/* 2183 */                     InGame_Civ.iSortID = 3;
/*      */                   } else {
/* 2185 */                     InGame_Civ.iSortID = 2;
/*      */                   } 
/* 2187 */                   InGame_Civ.relationsMode = true;
/*      */                   
/* 2189 */                   InGame_Civ.iRebuildToCivID = InGame_Civ.iActiveCivID;
/* 2190 */                   Game.menuManager.rebuildInGame_Civ(true);
/* 2191 */                   InGame_Civ.lTime = 0L;
/*      */                 }
/*      */ 
/*      */                 
/*      */                 public void buildElementHover() {
/* 2196 */                   List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 2197 */                   List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */                   
/* 2199 */                   nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SortBy") + ": "));
/* 2200 */                   nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Name"), Colors.HOVER_GOLD));
/* 2201 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 2202 */                   nData.clear();
/*      */                   
/* 2204 */                   this.menuElementHover = new MenuElement_Hover(nElements);
/*      */                 }
/*      */               });
/* 2207 */           buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth();
/* 2208 */           menuElements.add(new Text_TitleBlueSort((iSortID == 4 || iSortID == 5), (iSortID == 5), Game.lang.get("Opinion"), -1, buttonX, buttonY, r1W, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_BOLD_SMALL)
/*      */               {
/*      */                 public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*      */ 
/*      */                 
/*      */                 public void actionElement() {
/* 2214 */                   if (InGame_Civ.iSortID == 4) {
/* 2215 */                     InGame_Civ.iSortID = 5;
/*      */                   } else {
/* 2217 */                     InGame_Civ.iSortID = 4;
/*      */                   } 
/* 2219 */                   InGame_Civ.relationsMode = true;
/*      */                   
/* 2221 */                   InGame_Civ.iRebuildToCivID = InGame_Civ.iActiveCivID;
/* 2222 */                   Game.menuManager.rebuildInGame_Civ(true);
/* 2223 */                   InGame_Civ.lTime = 0L;
/*      */                 }
/*      */ 
/*      */                 
/*      */                 public void buildElementHover() {
/* 2228 */                   List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 2229 */                   List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */                   
/* 2231 */                   nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SortBy") + ": "));
/* 2232 */                   nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Opinion"), Colors.HOVER_GOLD));
/* 2233 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 2234 */                   nData.clear();
/*      */                   
/* 2236 */                   this.menuElementHover = new MenuElement_Hover(nElements);
/*      */                 }
/*      */               });
/*      */           
/* 2240 */           buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/* 2241 */           buttonX = paddingLeft;
/*      */ 
/*      */           
/* 2244 */           List<Integer> tCivs = new ArrayList<>();
/* 2245 */           List<Float> tCivOpinion = new ArrayList<>();
/*      */           
/* 2247 */           for (int j = 1; j < Game.getCivsSize(); j++) {
/* 2248 */             if (Game.getCiv(j).getNumOfProvinces() > 0 && j != iActiveCivID) {
/* 2249 */               tCivs.add(Integer.valueOf(j));
/* 2250 */               tCivOpinion.add(Float.valueOf((Game.getCiv(iActiveCivID)).diplomacy.getRelation(j)));
/*      */             } 
/*      */           } 
/*      */           
/* 2254 */           r0W0 = (int)((menuWidth - paddingLeft * 2 - CFG.PADDING * 2) * 0.175F);
/* 2255 */           r0W = (int)((menuWidth - paddingLeft * 2 - CFG.PADDING * 2) * 0.45F);
/* 2256 */           r1W = (int)((menuWidth - paddingLeft * 2 - CFG.PADDING * 2) * 0.375F);
/*      */           
/* 2258 */           int buttonH = CFG.isDesktop() ? CFG.BUTTON_HEIGHT3 : CFG.BUTTON_HEIGHT2;
/*      */           
/* 2260 */           while (!tCivs.isEmpty()) {
/* 2261 */             int toAddID = 0;
/*      */             
/* 2263 */             if (iSortID == 0) {
/* 2264 */               for (int o = 1; o < tCivs.size(); o++) {
/* 2265 */                 if ((Game.getCiv(((Integer)tCivs.get(toAddID)).intValue())).iCivRankPosition > (Game.getCiv(((Integer)tCivs.get(o)).intValue())).iCivRankPosition) {
/* 2266 */                   toAddID = o;
/*      */                 }
/*      */               }
/*      */             
/* 2270 */             } else if (iSortID == 1) {
/* 2271 */               for (int o = 1; o < tCivs.size(); o++) {
/* 2272 */                 if ((Game.getCiv(((Integer)tCivs.get(toAddID)).intValue())).iCivRankPosition < (Game.getCiv(((Integer)tCivs.get(o)).intValue())).iCivRankPosition) {
/* 2273 */                   toAddID = o;
/*      */                 }
/*      */               }
/*      */             
/* 2277 */             } else if (iSortID == 2) {
/* 2278 */               for (int o = 1; o < tCivs.size(); o++) {
/* 2279 */                 if (CFG.compareAlphabetic_TwoString(Game.getCiv(((Integer)tCivs.get(toAddID)).intValue()).getCivName(), Game.getCiv(((Integer)tCivs.get(o)).intValue()).getCivName())) {
/* 2280 */                   toAddID = o;
/*      */                 }
/*      */               }
/*      */             
/* 2284 */             } else if (iSortID == 3) {
/* 2285 */               for (int o = 1; o < tCivs.size(); o++) {
/* 2286 */                 if (CFG.compareAlphabetic_TwoString(Game.getCiv(((Integer)tCivs.get(o)).intValue()).getCivName(), Game.getCiv(((Integer)tCivs.get(toAddID)).intValue()).getCivName())) {
/* 2287 */                   toAddID = o;
/*      */                 }
/*      */               }
/*      */             
/* 2291 */             } else if (iSortID == 4) {
/* 2292 */               for (int o = 1; o < tCivs.size(); o++) {
/* 2293 */                 if (((Float)tCivOpinion.get(toAddID)).floatValue() < ((Float)tCivOpinion.get(o)).floatValue()) {
/* 2294 */                   toAddID = o;
/*      */                 }
/*      */               }
/*      */             
/* 2298 */             } else if (iSortID == 5) {
/* 2299 */               for (int o = 1; o < tCivs.size(); o++) {
/* 2300 */                 if (((Float)tCivOpinion.get(toAddID)).floatValue() > ((Float)tCivOpinion.get(o)).floatValue()) {
/* 2301 */                   toAddID = o;
/*      */                 }
/*      */               } 
/*      */             } 
/*      */             
/* 2306 */             buttonX = paddingLeft;
/*      */             
/* 2308 */             menuElements.add(new ButtonStatsRectIMG_Rank("" + (((Game.getCiv(((Integer)tCivs.get(toAddID)).intValue())).iCivRankPosition > 0) ? (String)Integer.valueOf((Game.getCiv(((Integer)tCivs.get(toAddID)).intValue())).iCivRankPosition) : "---"), CivilizationRanking.getCivilizationRanking_IMG_STAR_CIVID(((Integer)tCivs.get(toAddID)).intValue()), buttonX, buttonY, r0W0, buttonH, ImageManager.getImage(Images.rankGold).getWidth()) {
/*      */                 
/*      */                 });
/* 2311 */             buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*      */             
/* 2313 */             menuElements.add(new Text_StaticBG_ID_FlagCiv("" + Game.getCiv(((Integer)tCivs.get(toAddID)).intValue()).getCivName(), CFG.FONT_REGULAR_SMALL, CFG.PADDING * 2, buttonX, buttonY, r0W, buttonH, ((Integer)tCivs.get(toAddID)).intValue())
/*      */                 {
/*      */                   public void actionElement() {
/* 2316 */                     if (Game.getCiv(getCurrent()).getCapitalProvinceID() >= 0 && Game.getProvince(Game.getCiv(getCurrent()).getCapitalProvinceID()).getCivID() == getCurrent()) {
/* 2317 */                       if (Game.iActiveProvince >= 0 && Game.getProvince(Game.iActiveProvince).getCivID() == getCurrent()) {
/* 2318 */                         Game.menuManager.rebuildInGame_Civ();
/*      */                       } else {
/*      */                         
/* 2321 */                         Game.mapCoords.centerToProvinceID(Game.getCiv(getCurrent()).getCapitalProvinceID());
/*      */                         
/* 2323 */                         Game.setActiveProvinceID(Game.getCiv(getCurrent()).getCapitalProvinceID());
/* 2324 */                         ProvinceBorderManager.action.setProvinceID(Game.iActiveProvince);
/*      */                       } 
/*      */                     }
/*      */                   }
/*      */ 
/*      */                   
/*      */                   public void buildElementHover() {
/* 2331 */                     List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 2332 */                     List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */                     
/* 2334 */                     nData.add(new MenuElement_HoverElement_Type_FlagCiv_Title(getCurrent(), DiplomacyManager.getOpinion_String((int)(Game.getCiv(InGame_Civ.iActiveCivID)).diplomacy.getRelation(getCurrent()))));
/* 2335 */                     nElements.add(new MenuElement_HoverElement(nData));
/* 2336 */                     nData.clear();
/*      */                     
/* 2338 */                     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Prestige") + ": ", "" + CFG.getPrecision2(CivilizationRanking.getCivilizationRanking_INFO(getCurrent()), 10), CivilizationRanking.getCivilizationRanking_IMG_STAR_CIVID(getCurrent()), CFG.FONT_REGULAR, CFG.FONT_BOLD, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 2339 */                     nElements.add(new MenuElement_HoverElement(nData));
/* 2340 */                     nData.clear();
/*      */                     
/* 2342 */                     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Population") + ": ", CFG.getShortNumber(Game.getCiv(getCurrent()).getPopulationTotal()), Images.population, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.COLOR_POPULATION));
/* 2343 */                     nElements.add(new MenuElement_HoverElement(nData));
/* 2344 */                     nData.clear();
/*      */                     
/* 2346 */                     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Economy") + ": ", CFG.getPrecision2(Game.getCiv(getCurrent()).getEconomyTotal(), 10), Game_Calendar.IMG_ECONOMY, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 2347 */                     nElements.add(new MenuElement_HoverElement(nData));
/* 2348 */                     nData.clear();
/*      */                     
/* 2350 */                     this.menuElementHover = new MenuElement_Hover(nElements);
/*      */                   }
/*      */                 });
/* 2353 */             buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*      */             
/* 2355 */             menuElements.add(new Text_StaticBG_ID_SpecialColor(DiplomacyManager.getOpinion_String((int)((Float)tCivOpinion.get(toAddID)).floatValue()), "" + CFG.getPrecision2(((Float)tCivOpinion.get(toAddID)).floatValue(), 1), CFG.FONT_REGULAR_SMALL, CFG.PADDING * 2 + CFG.PADDING / 2, buttonX, buttonY, r1W, buttonH, ((Integer)tCivs.get(toAddID)).intValue(), DiplomacyManager.getOpinion_Color((int)((Float)tCivOpinion.get(toAddID)).floatValue()))
/*      */                 {
/*      */                   public void actionElement() {
/* 2358 */                     if (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_DIPLOMACY_IMPROVE_RELATIONS) {
/* 2359 */                       int iActiveCivID = getCurrent();
/*      */                       
/* 2361 */                       if (iActiveCivID != Game.player.iCivID) {
/* 2362 */                         if (DiplomacyManager.isAtWar(Game.player.iCivID, iActiveCivID)) {
/* 2363 */                           Game.menuManager.addToastNegative("", Game.lang.get("WeAreAtWar"), Images.war);
/*      */                         }
/* 2365 */                         else if ((Game.getCiv(Game.player.iCivID)).diplomacy.isRival(iActiveCivID) || (Game.getCiv(iActiveCivID)).diplomacy.isRival(Game.player.iCivID)) {
/* 2366 */                           Game.menuManager.addToastNegative("", Game.lang.get("WeAreRivals"), Images.rivals);
/*      */                         }
/* 2368 */                         else if ((Game.getCiv(Game.player.iCivID)).diplomacy.isImprovingRelations(iActiveCivID)) {
/* 2369 */                           (Game.getCiv(Game.player.iCivID)).diplomacy.removeImproveRelations(iActiveCivID);
/* 2370 */                           Game.menuManager.addToastNegative(Game.lang.get("Removed") + ": ", "" + Game.getCiv(iActiveCivID).getCivName(), Images.relationsDown);
/* 2371 */                           ProvinceDraw.addDiplomacyLines(Game.getCiv(iActiveCivID).getCapitalProvinceID(), Game.getCiv(Game.player.iCivID).getCapitalProvinceID(), Colors.HOVER_POSITIVE);
/*      */                           
/* 2373 */                           M_ImproveRelationsRemove.serializeCommand(Game.player.iCivID, iActiveCivID);
/*      */                         }
/* 2375 */                         else if ((Game.getCiv(iActiveCivID)).diplomacy.getRelation(Game.player.iCivID) >= GameValues.diplomacy.DIPLOMACY_IMPROVE_RELATIONS_MAX) {
/* 2376 */                           Game.menuManager.addToastNegative(Game.lang.get("MaximumOpinion") + ": ", "" + CFG.getPrecision2(GameValues.diplomacy.DIPLOMACY_IMPROVE_RELATIONS_MAX, 1), Images.relations);
/*      */                         } else {
/* 2378 */                           (Game.getCiv(Game.player.iCivID)).diplomacy.addImproveRelations(Game.player.iCivID, iActiveCivID);
/* 2379 */                           Game.menuManager.addToastPositive(Game.lang.get("ImprovingRelations") + ": ", "" + Game.getCiv(iActiveCivID).getCivName(), Images.relationsDown);
/*      */                           
/* 2381 */                           ProvinceDraw.addDiplomacyLines(Game.getCiv(Game.player.iCivID).getCapitalProvinceID(), Game.getCiv(iActiveCivID).getCapitalProvinceID(), Colors.HOVER_POSITIVE);
/*      */                         } 
/*      */ 
/*      */                         
/* 2385 */                         Game.menuManager.rebuildInGame_Right();
/*      */                         
/* 2387 */                         Game.soundsManager.playSound(SoundsManager.DIPLOMACY_CLICK);
/*      */                       }
/*      */                     
/* 2390 */                     } else if (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_DIPLOMACY_DAMAGE_RELATIONS) {
/* 2391 */                       int iActiveCivID = getCurrent();
/*      */                       
/* 2393 */                       if (iActiveCivID != Game.player.iCivID) {
/* 2394 */                         if (DiplomacyManager.isAtWar(Game.player.iCivID, iActiveCivID)) {
/* 2395 */                           Game.menuManager.addToastNegative("", Game.lang.get("WeAreAtWar"), Images.war);
/*      */                         }
/* 2397 */                         else if ((Game.getCiv(Game.player.iCivID)).diplomacy.isDamagingRelations(iActiveCivID)) {
/* 2398 */                           (Game.getCiv(Game.player.iCivID)).diplomacy.removeDamageRelations(iActiveCivID);
/* 2399 */                           Game.menuManager.addToastNegative(Game.lang.get("Removed") + ": ", "" + Game.getCiv(iActiveCivID).getCivName(), Images.relationsDown);
/* 2400 */                           ProvinceDraw.addDiplomacyLines(Game.getCiv(iActiveCivID).getCapitalProvinceID(), Game.getCiv(Game.player.iCivID).getCapitalProvinceID(), Colors.HOVER_POSITIVE);
/*      */                           
/* 2402 */                           M_DamageRelationsRemove.serializeCommand(Game.player.iCivID, iActiveCivID);
/*      */                         }
/* 2404 */                         else if ((Game.getCiv(iActiveCivID)).diplomacy.getRelation(Game.player.iCivID) <= GameValues.diplomacy.DIPLOMACY_DAMAGE_RELATIONS_MAX) {
/* 2405 */                           Game.menuManager.addToastInsufficient(Game.lang.get("MaximumOpinion") + ": ", "" + CFG.getPrecision2(GameValues.diplomacy.DIPLOMACY_DAMAGE_RELATIONS_MAX, 1), Images.relations);
/*      */                         } else {
/*      */                           
/* 2408 */                           (Game.getCiv(Game.player.iCivID)).diplomacy.addDamageRelations(Game.player.iCivID, iActiveCivID);
/*      */                           
/* 2410 */                           ProvinceDraw.addDiplomacyLines(Game.getCiv(Game.player.iCivID).getCapitalProvinceID(), Game.getCiv(iActiveCivID).getCapitalProvinceID(), Colors.HOVER_NEGATIVE);
/* 2411 */                           Game.menuManager.addToastNegative(Game.lang.get("DamagingRelations") + ": ", "" + Game.getCiv(iActiveCivID).getCivName(), Images.relationsDown);
/*      */                         } 
/*      */ 
/*      */                         
/* 2415 */                         Game.menuManager.rebuildInGame_Right();
/*      */                         
/* 2417 */                         Game.soundsManager.playSound(SoundsManager.DIPLOMACY_CLICK);
/*      */                       } 
/*      */                     } 
/*      */                   }
/*      */ 
/*      */                   
/*      */                   public void buildElementHover() {
/* 2424 */                     this.menuElementHover = InGame_Civ.getHoverBetweenCivilizations_RightMenu(InGame_Civ.iActiveCivID, getCurrent(), false, false);
/*      */                   }
/*      */                 });
/*      */             
/* 2428 */             buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*      */             
/* 2430 */             buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */             
/* 2432 */             tCivs.remove(toAddID);
/* 2433 */             tCivOpinion.remove(toAddID);
/*      */           } 
/*      */         } 
/*      */       } else {
/*      */         
/* 2438 */         int linesAdded = 0;
/*      */         
/* 2440 */         if ((Game.getCiv(iActiveCivID)).diplomacy.iAtWarSize > 0) {
/* 2441 */           buttonX = paddingLeft + leftW + CFG.PADDING;
/* 2442 */           for (int j = 0; j < (Game.getCiv(iActiveCivID)).diplomacy.iAtWarSize; j++) {
/*      */             try {
/* 2444 */               Color textColor; if (buttonX + ButtonFlag_Diplomacy.getButtonWidth() > menuWidth) {
/* 2445 */                 buttonX = paddingLeft + leftW + CFG.PADDING;
/* 2446 */                 buttonY += lineH + CFG.TEXT_HEIGHT + CFG.PADDING * 2;
/* 2447 */                 linesAdded++;
/*      */               } 
/*      */ 
/*      */ 
/*      */               
/* 2452 */               String warKey = WarManager.getWarKey(iActiveCivID, ((Integer)(Game.getCiv(iActiveCivID)).diplomacy.atWar.get(j)).intValue());
/*      */               
/* 2454 */               String warScore = "";
/* 2455 */               if (warScore != null) {
/* 2456 */                 float tempWarScore = ((War)WarManager.lWars.get(warKey)).warScore * ((War)WarManager.lWars.get(warKey)).getWarScore_Side(((Integer)(Game.getCiv(iActiveCivID)).diplomacy.atWar.get(j)).intValue());
/*      */                 
/* 2458 */                 warScore = ((tempWarScore > 0.0F) ? "+" : "") + CFG.getPrecision2(Math.max(Math.min(tempWarScore, 100.0F), -100.0F), 1) + "%";
/*      */                 
/* 2460 */                 if ((int)tempWarScore == 0) {
/* 2461 */                   textColor = Colors.COLOR_TOP_STATS3;
/*      */                 }
/* 2463 */                 else if (tempWarScore < 0.0F) {
/* 2464 */                   textColor = Colors.COLOR_TEXT_MODIFIER_NEGATIVE;
/*      */                 } else {
/*      */                   
/* 2467 */                   textColor = Colors.COLOR_TEXT_MODIFIER_POSITIVE;
/*      */                 } 
/*      */               } else {
/*      */                 
/* 2471 */                 warScore = "";
/* 2472 */                 textColor = Colors.COLOR_TOP_STATS3;
/*      */               } 
/*      */               
/* 2475 */               menuElements.add(new ButtonFlag_DiplomacyWar(((Integer)(Game.getCiv(iActiveCivID)).diplomacy.atWar.get(j)).intValue(), buttonX, buttonY + CFG.PADDING, true, warScore, textColor, warKey));
/* 2476 */               buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/* 2477 */             } catch (Exception ex) {
/* 2478 */               CFG.exceptionStack(ex);
/*      */             } 
/*      */           } 
/*      */           
/* 2482 */           menuElements.add(new TextIcon2_HorizontalSplit(Game.lang.get("AtWarWith"), Images.war, paddingLeft, buttonY - (lineH + CFG.TEXT_HEIGHT + CFG.PADDING * 2) * linesAdded, leftW, (lineH + CFG.TEXT_HEIGHT + CFG.PADDING * 2) * (linesAdded + 1), maxIconW, menuWidth - paddingLeft * 2)
/*      */               {
/*      */                 public void actionElement() {
/* 2485 */                   InGame_Civ_List.civsList.clear();
/* 2486 */                   InGame_Civ_List.civsListTitle = Game.lang.get("AtWarWith");
/* 2487 */                   InGame_Civ_List.civsListTitle2 = Game.getCiv(InGame_Civ.iActiveCivID).getCivName();
/*      */                   
/* 2489 */                   InGame_Civ_List.civsList.add(Integer.valueOf(InGame_Civ.iActiveCivID));
/*      */                   
/* 2491 */                   for (int i = 0; i < (Game.getCiv(InGame_Civ.iActiveCivID)).diplomacy.iAtWarSize; i++) {
/* 2492 */                     InGame_Civ_List.civsList.add((Game.getCiv(InGame_Civ.iActiveCivID)).diplomacy.atWar.get(i));
/*      */                   }
/*      */                   
/* 2495 */                   Game.menuManager.rebuildInGame_Civ_List();
/*      */                 }
/*      */               });
/* 2498 */           linesAdded = 0;
/* 2499 */           buttonY += lineH + CFG.TEXT_HEIGHT + CFG.PADDING * 2;
/*      */         } 
/*      */         
/* 2502 */         if ((Game.getCiv(iActiveCivID)).diplomacy.iVassalsSize > 0) {
/* 2503 */           buttonX = paddingLeft + leftW + CFG.PADDING;
/*      */           
/* 2505 */           for (int j = 0; j < (Game.getCiv(iActiveCivID)).diplomacy.iVassalsSize; j++) {
/* 2506 */             if (buttonX + ButtonFlag_Diplomacy.getButtonWidth() > menuWidth) {
/* 2507 */               buttonX = paddingLeft + leftW + CFG.PADDING;
/* 2508 */               buttonY += lineH;
/* 2509 */               linesAdded++;
/*      */             } 
/*      */             
/* 2512 */             menuElements.add(new ButtonFlag_Diplomacy(((Vassal)(Game.getCiv(iActiveCivID)).diplomacy.lVassals.get(j)).c, buttonX, buttonY + CFG.PADDING, true, true, true));
/* 2513 */             buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*      */           } 
/*      */           
/* 2516 */           menuElements.add(new TextIcon2_HorizontalSplit(Game.lang.get(Game_Ages.getVassals()), Images.vassal, paddingLeft, buttonY - lineH * linesAdded, leftW, lineH * (linesAdded + 1), maxIconW, menuWidth - paddingLeft * 2)
/*      */               {
/*      */                 public void actionElement() {
/* 2519 */                   InGame_Civ_List.civsList.clear();
/* 2520 */                   InGame_Civ_List.civsListTitle = Game.lang.get(Game_Ages.getVassals());
/* 2521 */                   InGame_Civ_List.civsListTitle2 = Game.getCiv(InGame_Civ.iActiveCivID).getCivName();
/*      */                   
/* 2523 */                   InGame_Civ_List.civsList.add(Integer.valueOf(InGame_Civ.iActiveCivID));
/*      */                   
/* 2525 */                   for (int i = 0; i < (Game.getCiv(InGame_Civ.iActiveCivID)).diplomacy.iVassalsSize; i++) {
/* 2526 */                     InGame_Civ_List.civsList.add(Integer.valueOf(((Vassal)(Game.getCiv(InGame_Civ.iActiveCivID)).diplomacy.lVassals.get(i)).c));
/*      */                   }
/*      */                   
/* 2529 */                   Game.menuManager.rebuildInGame_Civ_List();
/*      */                 }
/*      */               });
/* 2532 */           linesAdded = 0;
/* 2533 */           buttonY += lineH;
/*      */         } 
/*      */         
/*      */         try {
/* 2537 */           if (!(Game.getCiv(iActiveCivID)).diplomacy.alliance.isEmpty()) {
/* 2538 */             buttonX = paddingLeft + leftW + CFG.PADDING;
/*      */             
/* 2540 */             for (Diplomacy.DiplomacyData nData : (Game.getCiv(iActiveCivID)).diplomacy.alliance.values()) {
/* 2541 */               if (buttonX + ButtonFlag_Diplomacy.getButtonWidth() > menuWidth) {
/* 2542 */                 buttonX = paddingLeft + leftW + CFG.PADDING;
/* 2543 */                 buttonY += lineH;
/* 2544 */                 linesAdded++;
/*      */               } 
/*      */               
/* 2547 */               menuElements.add(new ButtonFlag_Diplomacy(nData.iCivID, buttonX, buttonY + CFG.PADDING, true)
/*      */                   {
/*      */                     public void buildElementHover() {
/* 2550 */                       List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 2551 */                       List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */                       
/* 2553 */                       nData.add(new MenuElement_HoverElement_Type_Button_TextBonusFlag(Game.getCiv(getFlagCivID()).getCivName(), "", getFlagCivID(), CFG.FONT_BOLD_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD, Colors.HOVER_GOLD));
/* 2554 */                       nElements.add(new MenuElement_HoverElement(nData));
/* 2555 */                       nData.clear();
/*      */                       
/* 2557 */                       nData.add(new MenuElement_HoverElement_Type_Line());
/* 2558 */                       nElements.add(new MenuElement_HoverElement(nData));
/* 2559 */                       nData.clear();
/*      */                       
/*      */                       try {
/* 2562 */                         nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Expires") + ": ", "" + Game_Calendar.getDate_ByTurnID(((Diplomacy.DiplomacyData)(Game.getCiv(InGame_Civ.iActiveCivID)).diplomacy.alliance.get(Integer.valueOf(getFlagCivID()))).iTurnID), Images.time, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 2563 */                         nElements.add(new MenuElement_HoverElement(nData));
/* 2564 */                         nData.clear();
/* 2565 */                       } catch (Exception exception) {}
/*      */ 
/*      */ 
/*      */                       
/* 2569 */                       this.menuElementHover = new MenuElement_Hover(nElements);
/*      */                     }
/*      */                   });
/* 2572 */               buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*      */             } 
/*      */             
/* 2575 */             menuElements.add(new TextIcon2_HorizontalSplit(Game.lang.get("Alliance"), Images.alliance, paddingLeft, buttonY - lineH * linesAdded, leftW, lineH * (linesAdded + 1), maxIconW, menuWidth - paddingLeft * 2)
/*      */                 {
/*      */                   public void actionElement() {
/* 2578 */                     InGame_Civ_List.civsList.clear();
/* 2579 */                     InGame_Civ_List.civsListTitle = Game.lang.get("Alliance");
/* 2580 */                     InGame_Civ_List.civsListTitle2 = Game.getCiv(InGame_Civ.iActiveCivID).getCivName();
/*      */                     
/* 2582 */                     InGame_Civ_List.civsList.add(Integer.valueOf(InGame_Civ.iActiveCivID));
/*      */                     
/* 2584 */                     for (Diplomacy.DiplomacyData nData : (Game.getCiv(InGame_Civ.iActiveCivID)).diplomacy.alliance.values()) {
/* 2585 */                       InGame_Civ_List.civsList.add(Integer.valueOf(nData.iCivID));
/*      */                     }
/*      */                     
/* 2588 */                     Game.menuManager.rebuildInGame_Civ_List();
/*      */                   }
/*      */                 });
/*      */             
/* 2592 */             linesAdded = 0;
/* 2593 */             buttonY = Math.max(buttonY + lineH, ((MenuElement)menuElements.get(menuElements.size() - 1)).getPosY() + ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight());
/*      */           }
/*      */         
/* 2596 */         } catch (Exception ex) {
/* 2597 */           CFG.exceptionStack(ex);
/*      */         } 
/*      */         
/*      */         try {
/* 2601 */           if (!(Game.getCiv(iActiveCivID)).diplomacy.truce.isEmpty()) {
/* 2602 */             boolean addTruces = false;
/*      */             
/* 2604 */             for (Diplomacy.DiplomacyData nData : (Game.getCiv(iActiveCivID)).diplomacy.truce.values()) {
/* 2605 */               if (Game.getCiv(nData.iCivID).getNumOfProvinces() > 0) {
/* 2606 */                 addTruces = true;
/*      */                 
/*      */                 break;
/*      */               } 
/*      */             } 
/* 2611 */             if (addTruces) {
/* 2612 */               buttonX = paddingLeft + leftW + CFG.PADDING;
/*      */               
/* 2614 */               for (Diplomacy.DiplomacyData nData : (Game.getCiv(iActiveCivID)).diplomacy.truce.values()) {
/* 2615 */                 if (Game.getCiv(nData.iCivID).getNumOfProvinces() > 0) {
/* 2616 */                   if (buttonX + ButtonFlag_Diplomacy.getButtonWidth() > menuWidth) {
/* 2617 */                     buttonX = paddingLeft + leftW + CFG.PADDING;
/* 2618 */                     buttonY += lineH;
/* 2619 */                     linesAdded++;
/*      */                   } 
/*      */                   
/* 2622 */                   menuElements.add(new ButtonFlag_Diplomacy(nData.iCivID, buttonX, buttonY + CFG.PADDING, true)
/*      */                       {
/*      */                         public void buildElementHover() {
/* 2625 */                           List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 2626 */                           List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */                           
/* 2628 */                           nData.add(new MenuElement_HoverElement_Type_Button_TextBonusFlag(Game.getCiv(getFlagCivID()).getCivName(), "", getFlagCivID(), CFG.FONT_BOLD_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD, Colors.HOVER_GOLD));
/* 2629 */                           nElements.add(new MenuElement_HoverElement(nData));
/* 2630 */                           nData.clear();
/*      */                           
/* 2632 */                           nData.add(new MenuElement_HoverElement_Type_Line());
/* 2633 */                           nElements.add(new MenuElement_HoverElement(nData));
/* 2634 */                           nData.clear();
/*      */                           
/*      */                           try {
/* 2637 */                             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Expires") + ": ", "" + Game_Calendar.getDate_ByTurnID(((Diplomacy.DiplomacyData)(Game.getCiv(InGame_Civ.iActiveCivID)).diplomacy.truce.get(Integer.valueOf(getFlagCivID()))).iTurnID), Images.time, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 2638 */                             nElements.add(new MenuElement_HoverElement(nData));
/* 2639 */                             nData.clear();
/* 2640 */                           } catch (Exception exception) {}
/*      */ 
/*      */ 
/*      */                           
/* 2644 */                           this.menuElementHover = new MenuElement_Hover(nElements);
/*      */                         }
/*      */                       });
/* 2647 */                   buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*      */                 } 
/*      */               } 
/*      */               
/* 2651 */               menuElements.add(new TextIcon2_HorizontalSplit(Game.lang.get("Truce"), Images.truce, paddingLeft, buttonY - lineH * linesAdded, leftW, lineH * (linesAdded + 1), maxIconW, menuWidth - paddingLeft * 2)
/*      */                   {
/*      */                     public void actionElement() {
/* 2654 */                       InGame_Civ_List.civsList.clear();
/* 2655 */                       InGame_Civ_List.civsListTitle = Game.lang.get("Truce");
/* 2656 */                       InGame_Civ_List.civsListTitle2 = Game.getCiv(InGame_Civ.iActiveCivID).getCivName();
/*      */                       
/* 2658 */                       InGame_Civ_List.civsList.add(Integer.valueOf(InGame_Civ.iActiveCivID));
/*      */                       
/* 2660 */                       for (Diplomacy.DiplomacyData nData : (Game.getCiv(InGame_Civ.iActiveCivID)).diplomacy.truce.values()) {
/* 2661 */                         InGame_Civ_List.civsList.add(Integer.valueOf(nData.iCivID));
/*      */                       }
/*      */                       
/* 2664 */                       Game.menuManager.rebuildInGame_Civ_List();
/*      */                     }
/*      */                   });
/*      */               
/* 2668 */               linesAdded = 0;
/* 2669 */               buttonY = Math.max(buttonY + lineH, ((MenuElement)menuElements.get(menuElements.size() - 1)).getPosY() + ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight());
/*      */             }
/*      */           
/*      */           }
/*      */         
/* 2674 */         } catch (Exception ex) {
/* 2675 */           CFG.exceptionStack(ex);
/*      */         } 
/*      */         
/*      */         try {
/* 2679 */           if (!(Game.getCiv(iActiveCivID)).diplomacy.defensivePact.isEmpty()) {
/* 2680 */             buttonX = paddingLeft + leftW + CFG.PADDING;
/*      */             
/* 2682 */             for (Diplomacy.DiplomacyData nData : (Game.getCiv(iActiveCivID)).diplomacy.defensivePact.values()) {
/* 2683 */               if (buttonX + ButtonFlag_Diplomacy.getButtonWidth() > menuWidth) {
/* 2684 */                 buttonX = paddingLeft + leftW + CFG.PADDING;
/* 2685 */                 buttonY += lineH;
/* 2686 */                 linesAdded++;
/*      */               } 
/*      */               
/* 2689 */               menuElements.add(new ButtonFlag_Diplomacy(nData.iCivID, buttonX, buttonY + CFG.PADDING, true)
/*      */                   {
/*      */                     public void buildElementHover() {
/* 2692 */                       List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 2693 */                       List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */                       
/* 2695 */                       nData.add(new MenuElement_HoverElement_Type_Button_TextBonusFlag(Game.getCiv(getFlagCivID()).getCivName(), "", getFlagCivID(), CFG.FONT_BOLD_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD, Colors.HOVER_GOLD));
/* 2696 */                       nElements.add(new MenuElement_HoverElement(nData));
/* 2697 */                       nData.clear();
/*      */                       
/* 2699 */                       nData.add(new MenuElement_HoverElement_Type_Line());
/* 2700 */                       nElements.add(new MenuElement_HoverElement(nData));
/* 2701 */                       nData.clear();
/*      */                       
/*      */                       try {
/* 2704 */                         nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Expires") + ": ", "" + Game_Calendar.getDate_ByTurnID(((Diplomacy.DiplomacyData)(Game.getCiv(InGame_Civ.iActiveCivID)).diplomacy.defensivePact.get(Integer.valueOf(getFlagCivID()))).iTurnID), Images.time, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 2705 */                         nElements.add(new MenuElement_HoverElement(nData));
/* 2706 */                         nData.clear();
/* 2707 */                       } catch (Exception exception) {}
/*      */ 
/*      */ 
/*      */                       
/* 2711 */                       this.menuElementHover = new MenuElement_Hover(nElements);
/*      */                     }
/*      */                   });
/* 2714 */               buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*      */             } 
/*      */             
/* 2717 */             menuElements.add(new TextIcon2_HorizontalSplit(Game.lang.get("DefensivePact"), Images.defensivePact, paddingLeft, buttonY - lineH * linesAdded, leftW, lineH * (linesAdded + 1), maxIconW, menuWidth - paddingLeft * 2)
/*      */                 {
/*      */                   public void actionElement() {
/* 2720 */                     InGame_Civ_List.civsList.clear();
/* 2721 */                     InGame_Civ_List.civsListTitle = Game.lang.get("DefensivePact");
/* 2722 */                     InGame_Civ_List.civsListTitle2 = Game.getCiv(InGame_Civ.iActiveCivID).getCivName();
/*      */                     
/* 2724 */                     InGame_Civ_List.civsList.add(Integer.valueOf(InGame_Civ.iActiveCivID));
/*      */                     
/* 2726 */                     for (Diplomacy.DiplomacyData nData : (Game.getCiv(InGame_Civ.iActiveCivID)).diplomacy.defensivePact.values()) {
/* 2727 */                       InGame_Civ_List.civsList.add(Integer.valueOf(nData.iCivID));
/*      */                     }
/*      */                     
/* 2730 */                     Game.menuManager.rebuildInGame_Civ_List();
/*      */                   }
/*      */                 });
/*      */             
/* 2734 */             linesAdded = 0;
/* 2735 */             buttonY = Math.max(buttonY + lineH, ((MenuElement)menuElements.get(menuElements.size() - 1)).getPosY() + ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight());
/*      */           }
/*      */         
/* 2738 */         } catch (Exception ex) {
/* 2739 */           CFG.exceptionStack(ex);
/*      */         } 
/*      */         
/*      */         try {
/* 2743 */           if (!(Game.getCiv(iActiveCivID)).diplomacy.rivals.isEmpty()) {
/* 2744 */             buttonX = paddingLeft + leftW + CFG.PADDING;
/*      */             
/* 2746 */             for (Diplomacy.DiplomacyData data : (Game.getCiv(iActiveCivID)).diplomacy.rivals.values()) {
/*      */               
/* 2748 */               if (buttonX + ButtonFlag_Diplomacy.getButtonWidth() > menuWidth) {
/* 2749 */                 buttonX = paddingLeft + leftW + CFG.PADDING;
/* 2750 */                 buttonY += lineH;
/* 2751 */                 linesAdded++;
/*      */               } 
/*      */               
/* 2754 */               menuElements.add(new ButtonFlag_Diplomacy(data.iCivID, buttonX, buttonY + CFG.PADDING, true)
/*      */                   {
/*      */                     public void buildElementHover() {
/* 2757 */                       List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 2758 */                       List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */                       
/* 2760 */                       nData.add(new MenuElement_HoverElement_Type_Button_TextBonusFlag(Game.getCiv(getFlagCivID()).getCivName(), "", getFlagCivID(), CFG.FONT_BOLD_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD, Colors.HOVER_GOLD));
/* 2761 */                       nElements.add(new MenuElement_HoverElement(nData));
/* 2762 */                       nData.clear();
/*      */                       
/* 2764 */                       nData.add(new MenuElement_HoverElement_Type_Line());
/* 2765 */                       nElements.add(new MenuElement_HoverElement(nData));
/* 2766 */                       nData.clear();
/*      */                       
/*      */                       try {
/* 2769 */                         nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Expires") + ": ", "" + Game_Calendar.getDate_ByTurnID(((Diplomacy.DiplomacyData)(Game.getCiv(InGame_Civ.iActiveCivID)).diplomacy.rivals.get(Integer.valueOf(getFlagCivID()))).iTurnID), Images.time, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 2770 */                         nElements.add(new MenuElement_HoverElement(nData));
/* 2771 */                         nData.clear();
/* 2772 */                       } catch (Exception exception) {}
/*      */ 
/*      */ 
/*      */                       
/* 2776 */                       this.menuElementHover = new MenuElement_Hover(nElements);
/*      */                     }
/*      */                   });
/* 2779 */               buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*      */             } 
/*      */ 
/*      */             
/* 2783 */             menuElements.add(new TextIcon2_HorizontalSplit(Game.lang.get("Rivals"), Images.rivals, paddingLeft, buttonY - lineH * linesAdded, leftW, lineH * (linesAdded + 1), maxIconW, menuWidth - paddingLeft * 2)
/*      */                 {
/*      */                   public void actionElement() {
/* 2786 */                     InGame_Civ_List.civsList.clear();
/* 2787 */                     InGame_Civ_List.civsListTitle = Game.lang.get("Rivals");
/* 2788 */                     InGame_Civ_List.civsListTitle2 = Game.getCiv(InGame_Civ.iActiveCivID).getCivName();
/*      */                     
/* 2790 */                     InGame_Civ_List.civsList.add(Integer.valueOf(InGame_Civ.iActiveCivID));
/*      */                     
/* 2792 */                     for (Diplomacy.DiplomacyData nData : (Game.getCiv(InGame_Civ.iActiveCivID)).diplomacy.rivals.values()) {
/* 2793 */                       InGame_Civ_List.civsList.add(Integer.valueOf(nData.iCivID));
/*      */                     }
/*      */                     
/* 2796 */                     Game.menuManager.rebuildInGame_Civ_List();
/*      */                   }
/*      */                 });
/*      */             
/* 2800 */             linesAdded = 0;
/* 2801 */             buttonY = Math.max(buttonY + lineH, ((MenuElement)menuElements.get(menuElements.size() - 1)).getPosY() + ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight());
/*      */           }
/*      */         
/* 2804 */         } catch (Exception ex) {
/* 2805 */           CFG.exceptionStack(ex);
/*      */         } 
/*      */         
/*      */         try {
/* 2809 */           if (!(Game.getCiv(iActiveCivID)).diplomacy.guarantee.isEmpty()) {
/* 2810 */             buttonX = paddingLeft + leftW + CFG.PADDING;
/*      */             
/* 2812 */             for (Diplomacy.DiplomacyData nData : (Game.getCiv(iActiveCivID)).diplomacy.guarantee.values()) {
/* 2813 */               if (buttonX + ButtonFlag_Diplomacy.getButtonWidth() > menuWidth) {
/* 2814 */                 buttonX = paddingLeft + leftW + CFG.PADDING;
/* 2815 */                 buttonY += lineH;
/* 2816 */                 linesAdded++;
/*      */               } 
/*      */               
/* 2819 */               menuElements.add(new ButtonFlag_Diplomacy(nData.iCivID, buttonX, buttonY + CFG.PADDING, true)
/*      */                   {
/*      */                     public void buildElementHover() {
/* 2822 */                       List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 2823 */                       List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */                       
/* 2825 */                       nData.add(new MenuElement_HoverElement_Type_Button_TextBonusFlag(Game.getCiv(getFlagCivID()).getCivName(), "", getFlagCivID(), CFG.FONT_BOLD_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD, Colors.HOVER_GOLD));
/* 2826 */                       nElements.add(new MenuElement_HoverElement(nData));
/* 2827 */                       nData.clear();
/*      */                       
/* 2829 */                       nData.add(new MenuElement_HoverElement_Type_Line());
/* 2830 */                       nElements.add(new MenuElement_HoverElement(nData));
/* 2831 */                       nData.clear();
/*      */                       
/*      */                       try {
/* 2834 */                         nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Expires") + ": ", "" + Game_Calendar.getDate_ByTurnID(((Diplomacy.DiplomacyData)(Game.getCiv(InGame_Civ.iActiveCivID)).diplomacy.guarantee.get(Integer.valueOf(getFlagCivID()))).iTurnID), Images.time, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 2835 */                         nElements.add(new MenuElement_HoverElement(nData));
/* 2836 */                         nData.clear();
/* 2837 */                       } catch (Exception exception) {}
/*      */ 
/*      */ 
/*      */                       
/* 2841 */                       this.menuElementHover = new MenuElement_Hover(nElements);
/*      */                     }
/*      */                   });
/* 2844 */               buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*      */             } 
/*      */             
/* 2847 */             menuElements.add(new TextIcon2_HorizontalSplit(Game.lang.get("GuaranteeIndependence"), Images.guaranteeIndependence, paddingLeft, buttonY - lineH * linesAdded, leftW, lineH * (linesAdded + 1), maxIconW, menuWidth - paddingLeft * 2)
/*      */                 {
/*      */                   public void actionElement() {
/* 2850 */                     InGame_Civ_List.civsList.clear();
/* 2851 */                     InGame_Civ_List.civsListTitle = Game.lang.get("GuaranteeIndependence");
/* 2852 */                     InGame_Civ_List.civsListTitle2 = Game.getCiv(InGame_Civ.iActiveCivID).getCivName();
/*      */                     
/* 2854 */                     InGame_Civ_List.civsList.add(Integer.valueOf(InGame_Civ.iActiveCivID));
/*      */                     
/* 2856 */                     for (Diplomacy.DiplomacyData nData : (Game.getCiv(InGame_Civ.iActiveCivID)).diplomacy.guarantee.values()) {
/* 2857 */                       InGame_Civ_List.civsList.add(Integer.valueOf(nData.iCivID));
/*      */                     }
/*      */                     
/* 2860 */                     Game.menuManager.rebuildInGame_Civ_List();
/*      */                   }
/*      */                 });
/*      */             
/* 2864 */             linesAdded = 0;
/* 2865 */             buttonY = Math.max(buttonY + lineH, ((MenuElement)menuElements.get(menuElements.size() - 1)).getPosY() + ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight());
/*      */           }
/*      */         
/* 2868 */         } catch (Exception ex) {
/* 2869 */           CFG.exceptionStack(ex);
/*      */         } 
/*      */         
/*      */         try {
/* 2873 */           if (!(Game.getCiv(iActiveCivID)).diplomacy.guaranteeByCivID.isEmpty()) {
/* 2874 */             buttonX = paddingLeft + leftW + CFG.PADDING;
/*      */             
/* 2876 */             for (Diplomacy.DiplomacyData nData : (Game.getCiv(iActiveCivID)).diplomacy.guaranteeByCivID.values()) {
/* 2877 */               if (buttonX + ButtonFlag_Diplomacy.getButtonWidth() > menuWidth) {
/* 2878 */                 buttonX = paddingLeft + leftW + CFG.PADDING;
/* 2879 */                 buttonY += lineH;
/* 2880 */                 linesAdded++;
/*      */               } 
/*      */               
/* 2883 */               menuElements.add(new ButtonFlag_Diplomacy(nData.iCivID, buttonX, buttonY + CFG.PADDING, true)
/*      */                   {
/*      */                     public void buildElementHover() {
/* 2886 */                       List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 2887 */                       List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */                       
/* 2889 */                       nData.add(new MenuElement_HoverElement_Type_Button_TextBonusFlag(Game.getCiv(getFlagCivID()).getCivName(), "", getFlagCivID(), CFG.FONT_BOLD_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD, Colors.HOVER_GOLD));
/* 2890 */                       nElements.add(new MenuElement_HoverElement(nData));
/* 2891 */                       nData.clear();
/*      */                       
/* 2893 */                       nData.add(new MenuElement_HoverElement_Type_Line());
/* 2894 */                       nElements.add(new MenuElement_HoverElement(nData));
/* 2895 */                       nData.clear();
/*      */                       
/*      */                       try {
/* 2898 */                         nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Expires") + ": ", "" + Game_Calendar.getDate_ByTurnID(((Diplomacy.DiplomacyData)(Game.getCiv(InGame_Civ.iActiveCivID)).diplomacy.guaranteeByCivID.get(Integer.valueOf(getFlagCivID()))).iTurnID), Images.time, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 2899 */                         nElements.add(new MenuElement_HoverElement(nData));
/* 2900 */                         nData.clear();
/* 2901 */                       } catch (Exception exception) {}
/*      */ 
/*      */ 
/*      */                       
/* 2905 */                       this.menuElementHover = new MenuElement_Hover(nElements);
/*      */                     }
/*      */                   });
/* 2908 */               buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*      */             } 
/*      */             
/* 2911 */             menuElements.add(new TextIcon2_HorizontalSplit(Game.lang.get("GuaranteeTheirIndependence"), Images.guaranteeIndependence, paddingLeft, buttonY - lineH * linesAdded, leftW, lineH * (linesAdded + 1), maxIconW, menuWidth - paddingLeft * 2)
/*      */                 {
/*      */                   public void actionElement() {
/* 2914 */                     InGame_Civ_List.civsList.clear();
/* 2915 */                     InGame_Civ_List.civsListTitle = Game.lang.get("GuaranteeTheirIndependence");
/* 2916 */                     InGame_Civ_List.civsListTitle2 = Game.getCiv(InGame_Civ.iActiveCivID).getCivName();
/*      */                     
/* 2918 */                     InGame_Civ_List.civsList.add(Integer.valueOf(InGame_Civ.iActiveCivID));
/*      */                     
/* 2920 */                     for (Diplomacy.DiplomacyData nData : (Game.getCiv(InGame_Civ.iActiveCivID)).diplomacy.guaranteeByCivID.values()) {
/* 2921 */                       InGame_Civ_List.civsList.add(Integer.valueOf(nData.iCivID));
/*      */                     }
/*      */                     
/* 2924 */                     Game.menuManager.rebuildInGame_Civ_List();
/*      */                   }
/*      */                 });
/*      */             
/* 2928 */             linesAdded = 0;
/* 2929 */             buttonY = Math.max(buttonY + lineH, ((MenuElement)menuElements.get(menuElements.size() - 1)).getPosY() + ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight());
/*      */           }
/*      */         
/* 2932 */         } catch (Exception ex) {
/* 2933 */           CFG.exceptionStack(ex);
/*      */         } 
/*      */         
/*      */         try {
/* 2937 */           if (!(Game.getCiv(iActiveCivID)).diplomacy.nonAggressionPact.isEmpty()) {
/* 2938 */             buttonX = paddingLeft + leftW + CFG.PADDING;
/*      */             
/* 2940 */             for (Diplomacy.DiplomacyData nData : (Game.getCiv(iActiveCivID)).diplomacy.nonAggressionPact.values()) {
/* 2941 */               if (buttonX + ButtonFlag_Diplomacy.getButtonWidth() > menuWidth) {
/* 2942 */                 buttonX = paddingLeft + leftW + CFG.PADDING;
/* 2943 */                 buttonY += lineH;
/* 2944 */                 linesAdded++;
/*      */               } 
/*      */               
/* 2947 */               menuElements.add(new ButtonFlag_Diplomacy(nData.iCivID, buttonX, buttonY + CFG.PADDING, true)
/*      */                   {
/*      */                     public void buildElementHover() {
/* 2950 */                       List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 2951 */                       List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */                       
/* 2953 */                       nData.add(new MenuElement_HoverElement_Type_Button_TextBonusFlag(Game.getCiv(getFlagCivID()).getCivName(), "", getFlagCivID(), CFG.FONT_BOLD_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD, Colors.HOVER_GOLD));
/* 2954 */                       nElements.add(new MenuElement_HoverElement(nData));
/* 2955 */                       nData.clear();
/*      */                       
/* 2957 */                       nData.add(new MenuElement_HoverElement_Type_Line());
/* 2958 */                       nElements.add(new MenuElement_HoverElement(nData));
/* 2959 */                       nData.clear();
/*      */                       
/*      */                       try {
/* 2962 */                         nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Expires") + ": ", "" + Game_Calendar.getDate_ByTurnID(((Diplomacy.DiplomacyData)(Game.getCiv(InGame_Civ.iActiveCivID)).diplomacy.nonAggressionPact.get(Integer.valueOf(getFlagCivID()))).iTurnID), Images.time, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 2963 */                         nElements.add(new MenuElement_HoverElement(nData));
/* 2964 */                         nData.clear();
/* 2965 */                       } catch (Exception exception) {}
/*      */ 
/*      */ 
/*      */                       
/* 2969 */                       this.menuElementHover = new MenuElement_Hover(nElements);
/*      */                     }
/*      */                   });
/* 2972 */               buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*      */             } 
/*      */             
/* 2975 */             menuElements.add(new TextIcon2_HorizontalSplit(Game.lang.get("NonAggressionPact").replace("-", " "), Images.nonAggression, paddingLeft, buttonY - lineH * linesAdded, leftW, lineH * (linesAdded + 1), maxIconW, menuWidth - paddingLeft * 2)
/*      */                 {
/*      */                   public void actionElement() {
/* 2978 */                     InGame_Civ_List.civsList.clear();
/* 2979 */                     InGame_Civ_List.civsListTitle = Game.lang.get("NonAggressionPact");
/* 2980 */                     InGame_Civ_List.civsListTitle2 = Game.getCiv(InGame_Civ.iActiveCivID).getCivName();
/*      */                     
/* 2982 */                     InGame_Civ_List.civsList.add(Integer.valueOf(InGame_Civ.iActiveCivID));
/*      */                     
/* 2984 */                     for (Diplomacy.DiplomacyData nData : (Game.getCiv(InGame_Civ.iActiveCivID)).diplomacy.nonAggressionPact.values()) {
/* 2985 */                       InGame_Civ_List.civsList.add(Integer.valueOf(nData.iCivID));
/*      */                     }
/*      */                     
/* 2988 */                     Game.menuManager.rebuildInGame_Civ_List();
/*      */                   }
/*      */                 });
/*      */             
/* 2992 */             linesAdded = 0;
/* 2993 */             buttonY = Math.max(buttonY + lineH, ((MenuElement)menuElements.get(menuElements.size() - 1)).getPosY() + ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight());
/*      */           }
/*      */         
/* 2996 */         } catch (Exception ex) {
/* 2997 */           CFG.exceptionStack(ex);
/*      */         } 
/*      */         
/*      */         try {
/* 3001 */           List<Integer> improvingRelationsFrom = new ArrayList<>();
/*      */           int j;
/* 3003 */           for (j = 1; j < Game.getCivsSize(); j++) {
/* 3004 */             if ((Game.getCiv(j)).diplomacy.isImprovingRelations(iActiveCivID) && !(Game.getCiv(iActiveCivID)).diplomacy.isImprovingRelations(j)) {
/* 3005 */               improvingRelationsFrom.add(Integer.valueOf(j));
/*      */             }
/*      */           } 
/*      */           
/* 3009 */           if ((Game.getCiv(iActiveCivID)).diplomacy.iImprovingRelationsSize > 0 || !improvingRelationsFrom.isEmpty()) {
/* 3010 */             buttonX = paddingLeft + leftW + CFG.PADDING;
/* 3011 */             for (j = 0; j < (Game.getCiv(iActiveCivID)).diplomacy.iImprovingRelationsSize; j++) {
/* 3012 */               if (buttonX + ButtonFlag_Diplomacy.getButtonWidth() > menuWidth) {
/* 3013 */                 buttonX = paddingLeft + leftW + CFG.PADDING;
/* 3014 */                 buttonY += lineH;
/* 3015 */                 linesAdded++;
/*      */               } 
/*      */               
/* 3018 */               if ((Game.getCiv(((Diplomacy_RelationsAction)(Game.getCiv(iActiveCivID)).diplomacy.improvingRelations.get(j)).iCivID)).diplomacy.isImprovingRelations(iActiveCivID)) {
/* 3019 */                 menuElements.add(new ButtonFlag_Diplomacy(((Diplomacy_RelationsAction)(Game.getCiv(iActiveCivID)).diplomacy.improvingRelations.get(j)).iCivID, buttonX, buttonY + CFG.PADDING, true, true));
/*      */               } else {
/* 3021 */                 menuElements.add(new ButtonFlag_Diplomacy(((Diplomacy_RelationsAction)(Game.getCiv(iActiveCivID)).diplomacy.improvingRelations.get(j)).iCivID, buttonX, buttonY + CFG.PADDING, true, true, true));
/*      */               } 
/* 3023 */               buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*      */             } 
/*      */             
/* 3026 */             for (j = 0; j < improvingRelationsFrom.size(); j++) {
/* 3027 */               if (buttonX + ButtonFlag_Diplomacy.getButtonWidth() > menuWidth) {
/* 3028 */                 buttonX = paddingLeft + leftW + CFG.PADDING;
/* 3029 */                 buttonY += lineH;
/* 3030 */                 linesAdded++;
/*      */               } 
/*      */               
/* 3033 */               menuElements.add(new ButtonFlag_Diplomacy(((Integer)improvingRelationsFrom.get(j)).intValue(), buttonX, buttonY + CFG.PADDING, true, true, false));
/* 3034 */               buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*      */             } 
/*      */             
/* 3037 */             menuElements.add(new TextIcon2_HorizontalSplit(Game.lang.get("ImprovingRelations"), Images.relationsUp, paddingLeft, buttonY - lineH * linesAdded, leftW, lineH * (linesAdded + 1), maxIconW, menuWidth - paddingLeft * 2)
/*      */                 {
/*      */                   public void actionElement() {
/* 3040 */                     List<Integer> improvingRelationsFrom = new ArrayList<>();
/*      */                     int i;
/* 3042 */                     for (i = 1; i < Game.getCivsSize(); i++) {
/* 3043 */                       if ((Game.getCiv(i)).diplomacy.isImprovingRelations(InGame_Civ.iActiveCivID) && !(Game.getCiv(InGame_Civ.iActiveCivID)).diplomacy.isImprovingRelations(i)) {
/* 3044 */                         improvingRelationsFrom.add(Integer.valueOf(i));
/*      */                       }
/*      */                     } 
/*      */                     
/* 3048 */                     InGame_Civ_List.civsList.clear();
/* 3049 */                     InGame_Civ_List.civsListTitle = Game.lang.get("ImprovingRelations");
/* 3050 */                     InGame_Civ_List.civsListTitle2 = Game.getCiv(InGame_Civ.iActiveCivID).getCivName();
/*      */                     
/* 3052 */                     InGame_Civ_List.civsList.add(Integer.valueOf(InGame_Civ.iActiveCivID));
/*      */                     
/* 3054 */                     for (i = 0; i < (Game.getCiv(InGame_Civ.iActiveCivID)).diplomacy.iImprovingRelationsSize; i++) {
/* 3055 */                       InGame_Civ_List.addCiv(((Diplomacy_RelationsAction)(Game.getCiv(InGame_Civ.iActiveCivID)).diplomacy.improvingRelations.get(i)).iCivID);
/*      */                     }
/*      */                     
/* 3058 */                     for (i = improvingRelationsFrom.size() - 1; i >= 0; i--) {
/* 3059 */                       InGame_Civ_List.addCiv(((Integer)improvingRelationsFrom.get(i)).intValue());
/*      */                     }
/*      */                     
/* 3062 */                     Game.menuManager.rebuildInGame_Civ_List();
/*      */                   }
/*      */                 });
/* 3065 */             linesAdded = 0;
/* 3066 */             buttonY = Math.max(buttonY + lineH, ((MenuElement)menuElements.get(menuElements.size() - 1)).getPosY() + ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight());
/*      */           }
/*      */         
/* 3069 */         } catch (Exception ex) {
/* 3070 */           CFG.exceptionStack(ex);
/*      */         } 
/*      */ 
/*      */         
/*      */         try {
/* 3075 */           List<Integer> damagingRelationsFrom = new ArrayList<>();
/*      */           int j;
/* 3077 */           for (j = 1; j < Game.getCivsSize(); j++) {
/* 3078 */             if ((Game.getCiv(j)).diplomacy.isDamagingRelations(iActiveCivID) && !(Game.getCiv(iActiveCivID)).diplomacy.isDamagingRelations(j)) {
/* 3079 */               damagingRelationsFrom.add(Integer.valueOf(j));
/*      */             }
/*      */           } 
/*      */           
/* 3083 */           if ((Game.getCiv(iActiveCivID)).diplomacy.iDamagingRelationsSize > 0 || !damagingRelationsFrom.isEmpty()) {
/* 3084 */             buttonX = paddingLeft + leftW + CFG.PADDING;
/* 3085 */             for (j = 0; j < (Game.getCiv(iActiveCivID)).diplomacy.iDamagingRelationsSize; j++) {
/* 3086 */               if (buttonX + ButtonFlag_Diplomacy.getButtonWidth() > menuWidth) {
/* 3087 */                 buttonX = paddingLeft + leftW + CFG.PADDING;
/* 3088 */                 buttonY += lineH;
/* 3089 */                 linesAdded++;
/*      */               } 
/*      */               
/* 3092 */               if ((Game.getCiv(((Diplomacy_RelationsAction)(Game.getCiv(iActiveCivID)).diplomacy.damagingRelations.get(j)).iCivID)).diplomacy.isDamagingRelations(iActiveCivID)) {
/* 3093 */                 menuElements.add(new ButtonFlag_Diplomacy(((Diplomacy_RelationsAction)(Game.getCiv(iActiveCivID)).diplomacy.damagingRelations.get(j)).iCivID, buttonX, buttonY + CFG.PADDING, true, true));
/*      */               } else {
/* 3095 */                 menuElements.add(new ButtonFlag_Diplomacy(((Diplomacy_RelationsAction)(Game.getCiv(iActiveCivID)).diplomacy.damagingRelations.get(j)).iCivID, buttonX, buttonY + CFG.PADDING, true, true, true));
/*      */               } 
/* 3097 */               buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*      */             } 
/*      */             
/* 3100 */             for (j = 0; j < damagingRelationsFrom.size(); j++) {
/* 3101 */               if (buttonX + ButtonFlag_Diplomacy.getButtonWidth() > menuWidth) {
/* 3102 */                 buttonX = paddingLeft + leftW + CFG.PADDING;
/* 3103 */                 buttonY += lineH;
/* 3104 */                 linesAdded++;
/*      */               } 
/*      */               
/* 3107 */               menuElements.add(new ButtonFlag_Diplomacy(((Integer)damagingRelationsFrom.get(j)).intValue(), buttonX, buttonY + CFG.PADDING, true, true, false));
/* 3108 */               buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*      */             } 
/*      */             
/* 3111 */             menuElements.add(new TextIcon2_HorizontalSplit(Game.lang.get("DamagingRelations"), Images.relationsDown, paddingLeft, buttonY - lineH * linesAdded, leftW, lineH * (linesAdded + 1), maxIconW, menuWidth - paddingLeft * 2)
/*      */                 {
/*      */                   public void actionElement() {
/* 3114 */                     List<Integer> damagingRelationsFrom = new ArrayList<>();
/*      */                     int i;
/* 3116 */                     for (i = 1; i < Game.getCivsSize(); i++) {
/* 3117 */                       if ((Game.getCiv(i)).diplomacy.isDamagingRelations(InGame_Civ.iActiveCivID) && !(Game.getCiv(InGame_Civ.iActiveCivID)).diplomacy.isDamagingRelations(i)) {
/* 3118 */                         damagingRelationsFrom.add(Integer.valueOf(i));
/*      */                       }
/*      */                     } 
/*      */                     
/* 3122 */                     InGame_Civ_List.civsList.clear();
/* 3123 */                     InGame_Civ_List.civsListTitle = Game.lang.get("DamagingRelations");
/* 3124 */                     InGame_Civ_List.civsListTitle2 = Game.getCiv(InGame_Civ.iActiveCivID).getCivName();
/*      */                     
/* 3126 */                     InGame_Civ_List.civsList.add(Integer.valueOf(InGame_Civ.iActiveCivID));
/*      */                     
/* 3128 */                     for (i = 0; i < (Game.getCiv(InGame_Civ.iActiveCivID)).diplomacy.iDamagingRelationsSize; i++) {
/* 3129 */                       InGame_Civ_List.addCiv(((Diplomacy_RelationsAction)(Game.getCiv(InGame_Civ.iActiveCivID)).diplomacy.damagingRelations.get(i)).iCivID);
/*      */                     }
/*      */                     
/* 3132 */                     for (i = damagingRelationsFrom.size() - 1; i >= 0; i--) {
/* 3133 */                       InGame_Civ_List.addCiv(((Integer)damagingRelationsFrom.get(i)).intValue());
/*      */                     }
/*      */                     
/* 3136 */                     Game.menuManager.rebuildInGame_Civ_List();
/*      */                   }
/*      */                 });
/* 3139 */             linesAdded = 0;
/* 3140 */             buttonY = Math.max(buttonY + lineH, ((MenuElement)menuElements.get(menuElements.size() - 1)).getPosY() + ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight());
/*      */           }
/*      */         
/* 3143 */         } catch (Exception ex) {
/* 3144 */           CFG.exceptionStack(ex);
/*      */         } 
/*      */         
/*      */         try {
/* 3148 */           List<Integer> friendly = new ArrayList<>();
/*      */           int j;
/* 3150 */           for (j = 1; j < Game.getCivsSize(); j++) {
/* 3151 */             if ((Game.getCiv(j)).diplomacy.getRelation(iActiveCivID) >= GameValues.diplomacy.DIPLOMACY_RELATIONS_FRIENDLY && !(Game.getCiv(j)).diplomacy.isRival(iActiveCivID) && !(Game.getCiv(iActiveCivID)).diplomacy.isRival(j)) {
/* 3152 */               friendly.add(Integer.valueOf(j));
/*      */             }
/*      */           } 
/*      */ 
/*      */           
/* 3157 */           if (!friendly.isEmpty()) {
/* 3158 */             buttonX = paddingLeft + leftW + CFG.PADDING;
/*      */             
/* 3160 */             for (j = 0; j < GameValues.diplomacy.DIPLOMACY_FRIENDLY_LIMIT_IN_DIPLOMACY_VIEW && j < friendly.size(); j++) {
/* 3161 */               int tBestID = 0;
/*      */               
/* 3163 */               for (int k = friendly.size() - 1; k > 0; k--) {
/* 3164 */                 if ((Game.getCiv(((Integer)friendly.get(tBestID)).intValue())).diplomacy.getRelation(iActiveCivID) < (Game.getCiv(((Integer)friendly.get(k)).intValue())).diplomacy.getRelation(iActiveCivID)) {
/* 3165 */                   tBestID = k;
/*      */                 }
/*      */               } 
/*      */               
/* 3169 */               if (buttonX + ButtonFlag_Diplomacy.getButtonWidth() > menuWidth) {
/* 3170 */                 buttonX = paddingLeft + leftW + CFG.PADDING;
/* 3171 */                 buttonY += lineH;
/* 3172 */                 linesAdded++;
/*      */               } 
/*      */               
/* 3175 */               menuElements.add(new ButtonFlag_Diplomacy(((Integer)friendly.get(tBestID)).intValue(), buttonX, buttonY + CFG.PADDING, true));
/* 3176 */               buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*      */               
/* 3178 */               friendly.remove(tBestID);
/*      */             } 
/*      */             
/* 3181 */             menuElements.add(new TextIcon2_HorizontalSplit(Game.lang.get("FriendlyCivilizations"), Images.heart, paddingLeft, buttonY - lineH * linesAdded, leftW, lineH * (linesAdded + 1), maxIconW, menuWidth - paddingLeft * 2)
/*      */                 {
/*      */                   public void actionElement() {
/* 3184 */                     List<Integer> friendly = new ArrayList<>();
/*      */                     int i;
/* 3186 */                     for (i = 1; i < Game.getCivsSize(); i++) {
/* 3187 */                       if ((Game.getCiv(i)).diplomacy.getRelation(InGame_Civ.iActiveCivID) >= GameValues.diplomacy.DIPLOMACY_RELATIONS_FRIENDLY && !(Game.getCiv(i)).diplomacy.isRival(InGame_Civ.iActiveCivID) && !(Game.getCiv(InGame_Civ.iActiveCivID)).diplomacy.isRival(i)) {
/* 3188 */                         friendly.add(Integer.valueOf(i));
/*      */                       }
/*      */                     } 
/*      */                     
/* 3192 */                     InGame_Civ_List.civsList.clear();
/* 3193 */                     InGame_Civ_List.civsListTitle = Game.lang.get("FriendlyCivilizations");
/* 3194 */                     InGame_Civ_List.civsListTitle2 = Game.getCiv(InGame_Civ.iActiveCivID).getCivName();
/*      */                     
/* 3196 */                     InGame_Civ_List.civsList.add(Integer.valueOf(InGame_Civ.iActiveCivID));
/*      */                     
/* 3198 */                     for (i = friendly.size() - 1; i >= 0; i--) {
/* 3199 */                       InGame_Civ_List.civsList.add(friendly.get(i));
/*      */                     }
/*      */                     
/* 3202 */                     Game.menuManager.rebuildInGame_Civ_List();
/*      */                   }
/*      */                 });
/*      */             
/* 3206 */             linesAdded = 0;
/* 3207 */             buttonY = Math.max(buttonY + lineH, ((MenuElement)menuElements.get(menuElements.size() - 1)).getPosY() + ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight());
/*      */ 
/*      */           
/*      */           }
/*      */ 
/*      */         
/*      */         }
/* 3214 */         catch (Exception ex) {
/* 3215 */           CFG.exceptionStack(ex);
/*      */         } 
/*      */         
/*      */         try {
/* 3219 */           if (!(Game.getCiv(iActiveCivID)).diplomacy.militaryAccess.isEmpty()) {
/* 3220 */             buttonX = paddingLeft + leftW + CFG.PADDING;
/*      */             
/* 3222 */             for (Diplomacy.DiplomacyData nData : (Game.getCiv(iActiveCivID)).diplomacy.militaryAccess.values()) {
/* 3223 */               if (buttonX + ButtonFlag_Diplomacy.getButtonWidth() > menuWidth) {
/* 3224 */                 buttonX = paddingLeft + leftW + CFG.PADDING;
/* 3225 */                 buttonY += lineH;
/* 3226 */                 linesAdded++;
/*      */               } 
/*      */               
/* 3229 */               menuElements.add(new ButtonFlag_Diplomacy(nData.iCivID, buttonX, buttonY + CFG.PADDING, true)
/*      */                   {
/*      */                     public void buildElementHover() {
/* 3232 */                       List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 3233 */                       List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */                       
/* 3235 */                       nData.add(new MenuElement_HoverElement_Type_Button_TextBonusFlag(Game.getCiv(getFlagCivID()).getCivName(), "", getFlagCivID(), CFG.FONT_BOLD_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD, Colors.HOVER_GOLD));
/* 3236 */                       nElements.add(new MenuElement_HoverElement(nData));
/* 3237 */                       nData.clear();
/*      */                       
/* 3239 */                       nData.add(new MenuElement_HoverElement_Type_Line());
/* 3240 */                       nElements.add(new MenuElement_HoverElement(nData));
/* 3241 */                       nData.clear();
/*      */                       
/*      */                       try {
/* 3244 */                         nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Expires") + ": ", "" + Game_Calendar.getDate_ByTurnID(((Diplomacy.DiplomacyData)(Game.getCiv(InGame_Civ.iActiveCivID)).diplomacy.militaryAccess.get(Integer.valueOf(getFlagCivID()))).iTurnID), Images.time, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 3245 */                         nElements.add(new MenuElement_HoverElement(nData));
/* 3246 */                         nData.clear();
/* 3247 */                       } catch (Exception exception) {}
/*      */ 
/*      */ 
/*      */                       
/* 3251 */                       this.menuElementHover = new MenuElement_Hover(nElements);
/*      */                     }
/*      */                   });
/* 3254 */               buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*      */             } 
/*      */             
/* 3257 */             menuElements.add(new TextIcon2_HorizontalSplit(Game.lang.get("HaveMilitaryAccess"), Images.militaryAccess, paddingLeft, buttonY - lineH * linesAdded, leftW, lineH * (linesAdded + 1), maxIconW, menuWidth - paddingLeft * 2)
/*      */                 {
/*      */                   public void actionElement() {
/* 3260 */                     InGame_Civ_List.civsList.clear();
/* 3261 */                     InGame_Civ_List.civsListTitle = Game.lang.get("HaveMilitaryAccess");
/* 3262 */                     InGame_Civ_List.civsListTitle2 = Game.getCiv(InGame_Civ.iActiveCivID).getCivName();
/*      */                     
/* 3264 */                     InGame_Civ_List.civsList.add(Integer.valueOf(InGame_Civ.iActiveCivID));
/*      */                     
/* 3266 */                     for (Diplomacy.DiplomacyData nData : (Game.getCiv(InGame_Civ.iActiveCivID)).diplomacy.militaryAccess.values()) {
/* 3267 */                       InGame_Civ_List.civsList.add(Integer.valueOf(nData.iCivID));
/*      */                     }
/*      */                     
/* 3270 */                     Game.menuManager.rebuildInGame_Civ_List();
/*      */                   }
/*      */                 });
/*      */             
/* 3274 */             linesAdded = 0;
/* 3275 */             buttonY = Math.max(buttonY + lineH, ((MenuElement)menuElements.get(menuElements.size() - 1)).getPosY() + ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight());
/*      */           }
/*      */         
/* 3278 */         } catch (Exception ex) {
/* 3279 */           CFG.exceptionStack(ex);
/*      */         } 
/*      */         
/*      */         try {
/* 3283 */           List<Integer> tMilitaryAccessGives = new ArrayList<>();
/*      */           int j;
/* 3285 */           for (j = 1; j < Game.getCivsSize(); j++) {
/* 3286 */             if (Game.getCiv(j).getNumOfProvinces() > 0 && 
/* 3287 */               (Game.getCiv(j)).diplomacy.militaryAccess.containsKey(Integer.valueOf(iActiveCivID))) {
/* 3288 */               tMilitaryAccessGives.add(Integer.valueOf(j));
/*      */             }
/*      */           } 
/*      */ 
/*      */           
/* 3293 */           if (!tMilitaryAccessGives.isEmpty()) {
/* 3294 */             buttonX = paddingLeft + leftW + CFG.PADDING;
/*      */             
/* 3296 */             for (j = 0; j < tMilitaryAccessGives.size(); j++) {
/* 3297 */               if (buttonX + ButtonFlag_Diplomacy.getButtonWidth() > menuWidth) {
/* 3298 */                 buttonX = paddingLeft + leftW + CFG.PADDING;
/* 3299 */                 buttonY += lineH;
/* 3300 */                 linesAdded++;
/*      */               } 
/*      */               
/* 3303 */               menuElements.add(new ButtonFlag_Diplomacy(((Integer)tMilitaryAccessGives.get(j)).intValue(), buttonX, buttonY + CFG.PADDING, true)
/*      */                   {
/*      */                     public void buildElementHover() {
/* 3306 */                       List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 3307 */                       List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */                       
/* 3309 */                       nData.add(new MenuElement_HoverElement_Type_Button_TextBonusFlag(Game.getCiv(getFlagCivID()).getCivName(), "", getFlagCivID(), CFG.FONT_BOLD_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD, Colors.HOVER_GOLD));
/* 3310 */                       nElements.add(new MenuElement_HoverElement(nData));
/* 3311 */                       nData.clear();
/*      */                       
/* 3313 */                       nData.add(new MenuElement_HoverElement_Type_Line());
/* 3314 */                       nElements.add(new MenuElement_HoverElement(nData));
/* 3315 */                       nData.clear();
/*      */                       
/*      */                       try {
/* 3318 */                         nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Expires") + ": ", "" + Game_Calendar.getDate_ByTurnID(((Diplomacy.DiplomacyData)(Game.getCiv(getFlagCivID())).diplomacy.militaryAccess.get(Integer.valueOf(InGame_Civ.iActiveCivID))).iTurnID), Images.time, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 3319 */                         nElements.add(new MenuElement_HoverElement(nData));
/* 3320 */                         nData.clear();
/* 3321 */                       } catch (Exception exception) {}
/*      */ 
/*      */ 
/*      */                       
/* 3325 */                       this.menuElementHover = new MenuElement_Hover(nElements);
/*      */                     }
/*      */                   });
/* 3328 */               buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*      */             } 
/*      */             
/* 3331 */             menuElements.add(new TextIcon2_HorizontalSplit(Game.lang.get("GivesMilitaryAccess"), Images.militaryAccess2, paddingLeft, buttonY - lineH * linesAdded, leftW, lineH * (linesAdded + 1), maxIconW, menuWidth - paddingLeft * 2)
/*      */                 {
/*      */                   public void actionElement() {
/* 3334 */                     List<Integer> tMilitaryAccessGives = new ArrayList<>();
/*      */                     
/* 3336 */                     for (int i = 1; i < Game.getCivsSize(); i++) {
/* 3337 */                       if (Game.getCiv(i).getNumOfProvinces() > 0 && 
/* 3338 */                         (Game.getCiv(i)).diplomacy.militaryAccess.containsKey(Integer.valueOf(InGame_Civ.iActiveCivID))) {
/* 3339 */                         tMilitaryAccessGives.add(Integer.valueOf(i));
/*      */                       }
/*      */                     } 
/*      */ 
/*      */                     
/* 3344 */                     InGame_Civ_List.civsList.clear();
/* 3345 */                     InGame_Civ_List.civsListTitle = Game.lang.get("GivesMilitaryAccess");
/* 3346 */                     InGame_Civ_List.civsListTitle2 = Game.getCiv(InGame_Civ.iActiveCivID).getCivName();
/*      */                     
/* 3348 */                     InGame_Civ_List.civsList.add(Integer.valueOf(InGame_Civ.iActiveCivID));
/*      */                     
/* 3350 */                     for (int a = 0; a < tMilitaryAccessGives.size(); a++) {
/* 3351 */                       InGame_Civ_List.civsList.add(tMilitaryAccessGives.get(a));
/*      */                     }
/*      */                     
/* 3354 */                     Game.menuManager.rebuildInGame_Civ_List();
/*      */                   }
/*      */                 });
/*      */             
/* 3358 */             linesAdded = 0;
/* 3359 */             buttonY = Math.max(buttonY + lineH, ((MenuElement)menuElements.get(menuElements.size() - 1)).getPosY() + ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight());
/*      */           }
/*      */         
/* 3362 */         } catch (Exception ex) {
/* 3363 */           CFG.exceptionStack(ex);
/*      */         } 
/*      */         
/*      */         try {
/* 3367 */           List<Integer> rivaledBy = RivalsManager.getRivaledBy(iActiveCivID);
/*      */           
/* 3369 */           if (!rivaledBy.isEmpty()) {
/* 3370 */             buttonX = paddingLeft + leftW + CFG.PADDING;
/*      */             
/* 3372 */             for (int j = 0, iSize = rivaledBy.size(); j < iSize; j++) {
/* 3373 */               if (buttonX + ButtonFlag_Diplomacy.getButtonWidth() > menuWidth) {
/* 3374 */                 buttonX = paddingLeft + leftW + CFG.PADDING;
/* 3375 */                 buttonY += lineH;
/* 3376 */                 linesAdded++;
/*      */               } 
/*      */               
/* 3379 */               menuElements.add(new ButtonFlag_Diplomacy(((Integer)rivaledBy.get(j)).intValue(), buttonX, buttonY + CFG.PADDING, true));
/* 3380 */               buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*      */             } 
/*      */             
/* 3383 */             menuElements.add(new TextIcon2_HorizontalSplit(Game.lang.get("RivaledBy"), Images.rivals, paddingLeft, buttonY - lineH * linesAdded, leftW, lineH * (linesAdded + 1), maxIconW, menuWidth - paddingLeft * 2)
/*      */                 {
/*      */                   public void actionElement() {
/* 3386 */                     List<Integer> rivaledBy = RivalsManager.getRivaledBy(InGame_Civ.iActiveCivID);
/*      */                     
/* 3388 */                     InGame_Civ_List.civsList.clear();
/* 3389 */                     InGame_Civ_List.civsListTitle = Game.lang.get("RivaledBy");
/* 3390 */                     InGame_Civ_List.civsListTitle2 = Game.getCiv(InGame_Civ.iActiveCivID).getCivName();
/*      */                     
/* 3392 */                     InGame_Civ_List.civsList.add(Integer.valueOf(InGame_Civ.iActiveCivID));
/*      */                     
/* 3394 */                     for (int a = 0; a < rivaledBy.size(); a++) {
/* 3395 */                       InGame_Civ_List.civsList.add(rivaledBy.get(a));
/*      */                     }
/*      */                     
/* 3398 */                     Game.menuManager.rebuildInGame_Civ_List();
/*      */                   }
/*      */                 });
/*      */             
/* 3402 */             linesAdded = 0;
/* 3403 */             buttonY = Math.max(buttonY + lineH, ((MenuElement)menuElements.get(menuElements.size() - 1)).getPosY() + ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight());
/*      */           }
/*      */         
/* 3406 */         } catch (Exception ex) {
/* 3407 */           CFG.exceptionStack(ex);
/*      */         } 
/*      */         
/*      */         try {
/* 3411 */           if ((Game.getCiv(iActiveCivID)).civNeighbors.civsSize > 0) {
/* 3412 */             buttonX = paddingLeft + leftW + CFG.PADDING;
/* 3413 */             int elementsBefore = menuElements.size();
/*      */             
/* 3415 */             for (int a = 0; a < (Game.getCiv(iActiveCivID)).civNeighbors.civsSize; a++) {
/* 3416 */               if (((CivilizationsNeighbors.CivNeighbor)(Game.getCiv(iActiveCivID)).civNeighbors.civs.get(a)).byLand) {
/* 3417 */                 if (buttonX + ButtonFlag_Diplomacy.getButtonWidth() > menuWidth) {
/* 3418 */                   buttonX = paddingLeft + leftW + CFG.PADDING;
/* 3419 */                   buttonY += lineH;
/* 3420 */                   linesAdded++;
/*      */                 } 
/*      */                 
/* 3423 */                 menuElements.add(new ButtonFlag_Diplomacy(((CivilizationsNeighbors.CivNeighbor)(Game.getCiv(iActiveCivID)).civNeighbors.civs.get(a)).civID, buttonX, buttonY + CFG.PADDING, true)
/*      */                     {
/*      */                       public void buildElementHover() {
/* 3426 */                         List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 3427 */                         List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */                         
/* 3429 */                         nData.add(new MenuElement_HoverElement_Type_Button_TextBonusFlag(Game.getCiv(getFlagCivID()).getCivName(), "", getFlagCivID(), CFG.FONT_BOLD_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD, Colors.HOVER_GOLD));
/* 3430 */                         nElements.add(new MenuElement_HoverElement(nData));
/* 3431 */                         nData.clear();
/*      */                         
/* 3433 */                         nData.add(new MenuElement_HoverElement_Type_Line());
/* 3434 */                         nElements.add(new MenuElement_HoverElement(nData));
/* 3435 */                         nData.clear();
/*      */                         
/*      */                         try {
/* 3438 */                           nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Provinces") + ": ", "" + Game.getCiv(getCurrent()).getNumOfProvinces(), Images.provinces, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 3439 */                           nElements.add(new MenuElement_HoverElement(nData));
/* 3440 */                           nData.clear();
/*      */                           
/* 3442 */                           nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Population") + ": ", "" + CFG.getNumberWithSpaces("" + Game.getCiv(getCurrent()).getPopulationTotal()), Images.population, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.COLOR_POPULATION));
/* 3443 */                           nElements.add(new MenuElement_HoverElement(nData));
/* 3444 */                           nData.clear();
/*      */                           
/* 3446 */                           nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Economy") + ": ", "" + CFG.getPrecision2(Game.getCiv(getCurrent()).getEconomyTotal(), 1), Game_Calendar.IMG_ECONOMY, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 3447 */                           nElements.add(new MenuElement_HoverElement(nData));
/* 3448 */                           nData.clear();
/* 3449 */                         } catch (Exception exception) {}
/*      */ 
/*      */ 
/*      */                         
/* 3453 */                         this.menuElementHover = new MenuElement_Hover(nElements);
/*      */                       }
/*      */                     });
/* 3456 */                 buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*      */               } 
/*      */             } 
/*      */             
/* 3460 */             if (elementsBefore != menuElements.size()) {
/* 3461 */               menuElements.add(new TextIcon2_HorizontalSplit(Game.lang.get("NeighbouringCivilizations") + ": " + (menuElements.size() - elementsBefore), Images.frontLine, paddingLeft, buttonY - lineH * linesAdded, leftW, lineH * (linesAdded + 1), maxIconW, menuWidth - paddingLeft * 2)
/*      */                   {
/*      */                     public void actionElement() {
/* 3464 */                       InGame_Civ_List.civsList.clear();
/* 3465 */                       InGame_Civ_List.civsListTitle = Game.lang.get("NeighbouringCivilizations");
/* 3466 */                       InGame_Civ_List.civsListTitle2 = Game.getCiv(InGame_Civ.iActiveCivID).getCivName();
/*      */                       
/* 3468 */                       InGame_Civ_List.civsList.add(Integer.valueOf(InGame_Civ.iActiveCivID));
/*      */                       
/* 3470 */                       for (int a = 0; a < (Game.getCiv(InGame_Civ.iActiveCivID)).civNeighbors.civsSize; a++) {
/* 3471 */                         if (((CivilizationsNeighbors.CivNeighbor)(Game.getCiv(InGame_Civ.iActiveCivID)).civNeighbors.civs.get(a)).byLand) {
/* 3472 */                           InGame_Civ_List.civsList.add(Integer.valueOf(((CivilizationsNeighbors.CivNeighbor)(Game.getCiv(InGame_Civ.iActiveCivID)).civNeighbors.civs.get(a)).civID));
/*      */                         }
/*      */                       } 
/*      */                       
/* 3476 */                       Game.menuManager.rebuildInGame_Civ_List();
/*      */                     }
/*      */                   });
/*      */               
/* 3480 */               linesAdded = 0;
/* 3481 */               buttonY = Math.max(buttonY + lineH, ((MenuElement)menuElements.get(menuElements.size() - 1)).getPosY() + ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight());
/*      */             }
/*      */           
/*      */           } 
/* 3485 */         } catch (Exception ex) {
/* 3486 */           CFG.exceptionStack(ex);
/*      */         } 
/*      */         
/*      */         try {
/* 3490 */           List<Integer> conqueredCivs = PeaceTreaty.getCivsPossibleToLiberate(iActiveCivID);
/*      */           
/* 3492 */           if (!conqueredCivs.isEmpty()) {
/* 3493 */             buttonX = paddingLeft + leftW + CFG.PADDING;
/*      */             
/* 3495 */             for (int a = 0, aSize = conqueredCivs.size(); a < aSize; a++) {
/* 3496 */               if (buttonX + ButtonFlag_Diplomacy.getButtonWidth() > menuWidth) {
/* 3497 */                 buttonX = paddingLeft + leftW + CFG.PADDING;
/* 3498 */                 buttonY += lineH;
/* 3499 */                 linesAdded++;
/*      */               } 
/*      */               
/* 3502 */               menuElements.add(new ButtonFlag_Diplomacy(((Integer)conqueredCivs.get(a)).intValue(), buttonX, buttonY + CFG.PADDING, true)
/*      */                   {
/*      */                     public void buildElementHover() {
/* 3505 */                       List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 3506 */                       List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */                       
/* 3508 */                       nData.add(new MenuElement_HoverElement_Type_Button_TextBonusFlag(Game.getCiv(getFlagCivID()).getCivName(), "", getFlagCivID(), CFG.FONT_BOLD_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD, Colors.HOVER_GOLD));
/* 3509 */                       nElements.add(new MenuElement_HoverElement(nData));
/* 3510 */                       nData.clear();
/*      */                       
/* 3512 */                       nData.add(new MenuElement_HoverElement_Type_Line());
/* 3513 */                       nElements.add(new MenuElement_HoverElement(nData));
/* 3514 */                       nData.clear();
/*      */                       
/*      */                       try {
/* 3517 */                         nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Provinces") + ": ", "" + PeaceTreaty.getLiberateCivProvinces(InGame_Civ.iActiveCivID, getCurrent()), Images.provinces, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 3518 */                         nElements.add(new MenuElement_HoverElement(nData));
/* 3519 */                         nData.clear();
/*      */                         
/* 3521 */                         nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Population") + ": ", "" + CFG.getNumberWithSpaces("" + PeaceTreaty.getLiberateCivPopulation(InGame_Civ.iActiveCivID, getCurrent())), Images.population, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.COLOR_POPULATION));
/* 3522 */                         nElements.add(new MenuElement_HoverElement(nData));
/* 3523 */                         nData.clear();
/*      */                         
/* 3525 */                         nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Economy") + ": ", "" + PeaceTreaty.getLiberateCivEconomy(InGame_Civ.iActiveCivID, getCurrent()), Game_Calendar.IMG_ECONOMY, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 3526 */                         nElements.add(new MenuElement_HoverElement(nData));
/* 3527 */                         nData.clear();
/* 3528 */                       } catch (Exception exception) {}
/*      */ 
/*      */ 
/*      */                       
/* 3532 */                       this.menuElementHover = new MenuElement_Hover(nElements);
/*      */                     }
/*      */                   });
/* 3535 */               buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*      */             } 
/*      */             
/* 3538 */             menuElements.add(new TextIcon2_HorizontalSplit(Game.lang.get("ConqueredCivilizations"), Images.conqueredCivs, paddingLeft, buttonY - lineH * linesAdded, leftW, lineH * (linesAdded + 1), maxIconW, menuWidth - paddingLeft * 2)
/*      */                 {
/*      */                   public void actionElement() {
/* 3541 */                     List<Integer> conqueredCivs = PeaceTreaty.getCivsPossibleToLiberate(InGame_Civ.iActiveCivID);
/*      */                     
/* 3543 */                     InGame_Civ_List.civsList.clear();
/* 3544 */                     InGame_Civ_List.civsListTitle = Game.lang.get("ConqueredCivilizations");
/* 3545 */                     InGame_Civ_List.civsListTitle2 = Game.getCiv(InGame_Civ.iActiveCivID).getCivName();
/*      */                     
/* 3547 */                     InGame_Civ_List.civsList.add(Integer.valueOf(InGame_Civ.iActiveCivID));
/*      */                     
/* 3549 */                     for (int a = 0; a < conqueredCivs.size(); a++) {
/* 3550 */                       InGame_Civ_List.civsList.add(conqueredCivs.get(a));
/*      */                     }
/*      */                     
/* 3553 */                     Game.menuManager.rebuildInGame_Civ_List();
/*      */                   }
/*      */                 });
/*      */             
/* 3557 */             linesAdded = 0;
/* 3558 */             buttonY = Math.max(buttonY + lineH, ((MenuElement)menuElements.get(menuElements.size() - 1)).getPosY() + ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight());
/*      */           }
/*      */         
/* 3561 */         } catch (Exception ex) {
/* 3562 */           CFG.exceptionStack(ex);
/*      */         } 
/*      */         
/* 3565 */         buttonY += CFG.PADDING;
/*      */       } 
/*      */     } else {
/*      */       
/* 3569 */       buttonY += CFG.PADDING;
/*      */ 
/*      */       
/* 3572 */       int buttonW = (menuWidth - paddingLeft * 2 - CFG.PADDING * 3) / 4;
/* 3573 */       int buttonH = (int)(buttonW * 1.1F);
/* 3574 */       buttonX = paddingLeft;
/*      */ 
/*      */       
/* 3577 */       List<MenuElement> tempElements = new ArrayList<>();
/*      */       
/* 3579 */       if (Game.getCiv(Game.player.iCivID).getNumOfProvinces() <= 0) {
/* 3580 */         tempElements.add(new ButtonDiplomacy(Game.lang.get("Provinces") + ": " + Game.getCiv(Game.player.iCivID).getNumOfProvinces(), Images.provinces, buttonX, buttonY, menuWidth - paddingLeft * 2, buttonH)
/*      */             {
/*      */               public void actionElement() {}
/*      */ 
/*      */ 
/*      */ 
/*      */               
/*      */               public Color getColorHover1() {
/* 3588 */                 return new Color(DiplomacyManager.COLOR_RED.r, DiplomacyManager.COLOR_RED.g, DiplomacyManager.COLOR_RED.b, 0.15F);
/*      */               }
/*      */ 
/*      */               
/*      */               public Color getColorHover2() {
/* 3593 */                 return new Color(DiplomacyManager.COLOR_RED.r, DiplomacyManager.COLOR_RED.g, DiplomacyManager.COLOR_RED.b, 0.5F);
/*      */               }
/*      */ 
/*      */               
/*      */               public void buildElementHover() {
/* 3598 */                 List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 3599 */                 List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */                 
/* 3601 */                 nData.add(new MenuElement_HoverElement_Type_Button_TextBonusFlag(Game.getCiv(Game.player.iCivID).getCivName(), "", Game.player.iCivID, CFG.FONT_BOLD_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD, Colors.HOVER_GOLD));
/* 3602 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 3603 */                 nData.clear();
/*      */                 
/* 3605 */                 nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Provinces") + ": ", CFG.FONT_BOLD, Colors.HOVER_LEFT));
/* 3606 */                 nData.add(new MenuElement_HoverElement_Type_TextTitle("" + Game.getCiv(Game.player.iCivID).getNumOfProvinces(), CFG.FONT_BOLD, Colors.HOVER_NEGATIVE));
/* 3607 */                 nData.add(new MenuElement_HoverElement_Type_ImageTitle(Images.provinces, CFG.PADDING, 0));
/* 3608 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 3609 */                 nData.clear();
/*      */                 
/* 3611 */                 this.menuElementHover = new MenuElement_Hover(nElements);
/*      */               }
/*      */ 
/*      */               
/*      */               public boolean getIsHovered() {
/* 3616 */                 return true;
/*      */               }
/*      */ 
/*      */               
/*      */               public int getSFX() {
/* 3621 */                 return SoundsManager.SOUND_CLICK_TOP;
/*      */               }
/*      */             });
/*      */       }
/* 3625 */       else if (Game.getCiv(iActiveCivID).getNumOfProvinces() == 0) {
/* 3626 */         tempElements.add(new ButtonDiplomacy(Game.lang.get("Provinces") + ": " + Game.getCiv(iActiveCivID).getNumOfProvinces(), Images.provinces, buttonX, buttonY, buttonW * 2 + CFG.PADDING, buttonH)
/*      */             {
/*      */               public void actionElement() {}
/*      */ 
/*      */ 
/*      */ 
/*      */               
/*      */               public Color getColorHover1() {
/* 3634 */                 return new Color(DiplomacyManager.COLOR_RED.r, DiplomacyManager.COLOR_RED.g, DiplomacyManager.COLOR_RED.b, 0.15F);
/*      */               }
/*      */ 
/*      */               
/*      */               public Color getColorHover2() {
/* 3639 */                 return new Color(DiplomacyManager.COLOR_RED.r, DiplomacyManager.COLOR_RED.g, DiplomacyManager.COLOR_RED.b, 0.5F);
/*      */               }
/*      */ 
/*      */               
/*      */               public void buildElementHover() {
/* 3644 */                 List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 3645 */                 List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */                 
/* 3647 */                 nData.add(new MenuElement_HoverElement_Type_Button_TextBonusFlag(Game.getCiv(InGame_Civ.iActiveCivID).getCivName(), "", InGame_Civ.iActiveCivID, CFG.FONT_BOLD_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD, Colors.HOVER_GOLD));
/* 3648 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 3649 */                 nData.clear();
/*      */                 
/* 3651 */                 nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Provinces") + ": ", CFG.FONT_BOLD, Colors.HOVER_LEFT));
/* 3652 */                 nData.add(new MenuElement_HoverElement_Type_TextTitle("" + Game.getCiv(InGame_Civ.iActiveCivID).getNumOfProvinces(), CFG.FONT_BOLD, Colors.HOVER_NEGATIVE));
/* 3653 */                 nData.add(new MenuElement_HoverElement_Type_ImageTitle(Images.provinces, CFG.PADDING, 0));
/* 3654 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 3655 */                 nData.clear();
/*      */                 
/* 3657 */                 this.menuElementHover = new MenuElement_Hover(nElements);
/*      */               }
/*      */ 
/*      */               
/*      */               public boolean getIsHovered() {
/* 3662 */                 return true;
/*      */               }
/*      */ 
/*      */               
/*      */               public int getSFX() {
/* 3667 */                 return SoundsManager.SOUND_CLICK_TOP;
/*      */               }
/*      */             });
/*      */         
/* 3671 */         tempElements.add(new ButtonDiplomacy(Game.lang.get("SellProvince"), Images.provinces, buttonX, buttonY, buttonW * 2 + CFG.PADDING, buttonH)
/*      */             {
/*      */               public void actionElement() {
/* 3674 */                 if (Game.menuManager.getVisibleInGame_PopUp() && MenuManager.IN_GAME_POP_UP_MENU_ID == 41 && InGame_SellProvince.sellToCivID == InGame_Civ.iActiveCivID) {
/* 3675 */                   Game.menuManager.setVisibleInGame_PopUp(false);
/*      */                 } else {
/* 3677 */                   Game.menuManager.setVisibleInGame_Civ(false);
/* 3678 */                   Game.menuManager.rebuildInGame_SellProvince(InGame_Civ.iActiveCivID);
/*      */                 } 
/*      */               }
/*      */ 
/*      */               
/*      */               public int getSFX() {
/* 3684 */                 return SoundsManager.SOUND_CLICK_TOP;
/*      */               }
/*      */             });
/*      */       }
/* 3688 */       else if (DiplomacyManager.isAtWar(Game.player.iCivID, iActiveCivID)) {
/* 3689 */         tempElements.add(new ButtonDiplomacy(Game.lang.get("WeAreAtWar"), Images.war, buttonX, buttonY, menuWidth - paddingLeft * 2, buttonH)
/*      */             {
/*      */               public void actionElement() {
/* 3692 */                 String warKey = WarManager.getWarKey(Game.player.iCivID, InGame_Civ.iActiveCivID);
/*      */                 
/* 3694 */                 if (warKey != null) {
/* 3695 */                   if (Game.menuManager.getVisibleInGame_War() && InGame_War.key.equals(warKey)) {
/* 3696 */                     Game.menuManager.setVisibleInGame_War(false);
/*      */                   } else {
/*      */                     
/* 3699 */                     Game.gameActiveProvince.resetLastActiveProvince();
/* 3700 */                     Game.setActiveProvinceID(-1);
/*      */                     
/* 3702 */                     Game.clearActiveArmy();
/*      */                     
/* 3704 */                     Game.menuManager.showInGame_Battle_HideMenus();
/*      */                     
/* 3706 */                     InGame_War.key = warKey;
/* 3707 */                     Game.menuManager.rebuildInGame_War();
/*      */                     
/* 3709 */                     if (Game.mapModes.iActiveMapModeID != Game.mapModes.MODE_WAR_VIEW) {
/* 3710 */                       Game.mapModes.setActiveViewID(Game.mapModes.MODE_WAR_VIEW);
/*      */                     } else {
/* 3712 */                       Game.mapModes.updateWarView(InGame_War.key);
/*      */                     } 
/*      */                   } 
/*      */                 }
/*      */               }
/*      */ 
/*      */               
/*      */               public Color getColorHover1() {
/* 3720 */                 return new Color(DiplomacyManager.COLOR_WAR.r, DiplomacyManager.COLOR_WAR.g, DiplomacyManager.COLOR_WAR.b, 0.15F);
/*      */               }
/*      */ 
/*      */               
/*      */               public Color getColorHover2() {
/* 3725 */                 return new Color(DiplomacyManager.COLOR_WAR.r, DiplomacyManager.COLOR_WAR.g, DiplomacyManager.COLOR_WAR.b, 0.5F);
/*      */               }
/*      */ 
/*      */               
/*      */               public void buildElementHover() {
/* 3730 */                 String warKey = WarManager.getWarKey(Game.player.iCivID, InGame_Civ.iActiveCivID);
/* 3731 */                 this.menuElementHover = MessageWar.getHoverWar(warKey, Game.player.iCivID);
/*      */               }
/*      */ 
/*      */               
/*      */               public boolean getIsHovered() {
/* 3736 */                 return true;
/*      */               }
/*      */ 
/*      */               
/*      */               public int getSFX() {
/* 3741 */                 return SoundsManager.SOUND_CLICK_TOP;
/*      */               }
/*      */             });
/*      */       } else {
/*      */         
/* 3746 */         if ((Game.getCiv(Game.player.iCivID)).diplomacy.truce.containsKey(Integer.valueOf(iActiveCivID))) {
/* 3747 */           tempElements.add(new ButtonDiplomacy(Game.lang.get("Truce"), Images.truce, buttonX, buttonY, buttonW, buttonH)
/*      */               {
/*      */                 public void actionElement() {
/* 3750 */                   if ((Game.getCiv(Game.player.iCivID)).diplomacy.truce.containsKey(Integer.valueOf(InGame_Civ.iActiveCivID))) {
/* 3751 */                     if (((Diplomacy.DiplomacyData)(Game.getCiv(Game.player.iCivID)).diplomacy.truce.get(Integer.valueOf(InGame_Civ.iActiveCivID))).iTurnID < Game_Calendar.TURN_ID) {
/* 3752 */                       (Game.getCiv(Game.player.iCivID)).diplomacy.truce.remove(Integer.valueOf(InGame_Civ.iActiveCivID));
/* 3753 */                       (Game.getCiv(InGame_Civ.iActiveCivID)).diplomacy.truce.remove(Integer.valueOf(Game.player.iCivID));
/* 3754 */                       InGame_Civ.rebuildMenu();
/*      */                     } else {
/*      */                       
/* 3757 */                       Game.menuManager.addToastInsufficient(Game.lang.get("Expires") + ": ", Game_Calendar.getDate_ByTurnID(((Diplomacy.DiplomacyData)(Game.getCiv(Game.player.iCivID)).diplomacy.truce.get(Integer.valueOf(InGame_Civ.iActiveCivID))).iTurnID), Images.time);
/*      */                     } 
/*      */                   } else {
/*      */                     
/* 3761 */                     InGame_Civ.rebuildMenu();
/*      */                   } 
/*      */                 }
/*      */ 
/*      */                 
/*      */                 public Color getColorHover1() {
/* 3767 */                   return new Color(DiplomacyManager.COLOR_PEACE.r, DiplomacyManager.COLOR_PEACE.g, DiplomacyManager.COLOR_PEACE.b, 0.15F);
/*      */                 }
/*      */ 
/*      */                 
/*      */                 public Color getColorHover2() {
/* 3772 */                   return new Color(DiplomacyManager.COLOR_PEACE.r, DiplomacyManager.COLOR_PEACE.g, DiplomacyManager.COLOR_PEACE.b, 0.5F);
/*      */                 }
/*      */ 
/*      */                 
/*      */                 public void buildElementHover() {
/* 3777 */                   List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 3778 */                   List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */                   
/* 3780 */                   nData.add(new MenuElement_HoverElement_Type_Button_TextBonusFlag(Game.getCiv(InGame_Civ.iActiveCivID).getCivName(), "", InGame_Civ.iActiveCivID, CFG.FONT_BOLD_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD, Colors.HOVER_GOLD));
/* 3781 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 3782 */                   nData.clear();
/*      */                   
/* 3784 */                   nData.add(new MenuElement_HoverElement_Type_Line());
/* 3785 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 3786 */                   nData.clear();
/*      */                   
/*      */                   try {
/* 3789 */                     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Expires") + ": ", "" + Game_Calendar.getDate_ByTurnID(((Diplomacy.DiplomacyData)(Game.getCiv(InGame_Civ.iActiveCivID)).diplomacy.truce.get(Integer.valueOf(Game.player.iCivID))).iTurnID), Images.time, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 3790 */                     nElements.add(new MenuElement_HoverElement(nData));
/* 3791 */                     nData.clear();
/* 3792 */                   } catch (Exception exception) {}
/*      */ 
/*      */ 
/*      */                   
/* 3796 */                   this.menuElementHover = new MenuElement_Hover(nElements);
/*      */                 }
/*      */ 
/*      */                 
/*      */                 public int getSFX() {
/* 3801 */                   return SoundsManager.SOUND_CLICK_TOP;
/*      */                 }
/*      */               });
/*      */         
/*      */         }
/* 3806 */         else if (Game.getCiv(Game.player.iCivID).getPuppetOfCivID() == iActiveCivID) {
/* 3807 */           tempElements.add(new ButtonDiplomacy(Game.lang.get("ProclaimIndependence"), Images.vassal, buttonX, buttonY, buttonW, buttonH)
/*      */               {
/*      */                 public void actionElement() {
/* 3810 */                   if (Game.menuManager.getVisibleInGame_PopUp() && MenuManager.IN_GAME_POP_UP_MENU_ID == 12) {
/* 3811 */                     Game.mapModes.setActiveViewID(Game.mapModes.MODE_DEFAULT);
/* 3812 */                     Game.menuManager.setVisibleInGame_PopUp(false);
/*      */                   } else {
/* 3814 */                     Game.menuManager.setVisibleInGame_Civ(false);
/*      */                     
/* 3816 */                     Game.menuManager.rebuildInGame_DeclareWar(InGame_Civ.iActiveCivID);
/* 3817 */                     Game.mapModes.setActiveViewID(Game.mapModes.MODE_DECLARE_WAR);
/*      */                     
/* 3819 */                     if ((Game.getCiv(InGame_Civ.iActiveCivID)).diplomacy.getRelation(Game.player.iCivID) > GameValues.war.RELATIONS_TO_DECLARE_WAR) {
/* 3820 */                       Game.menuManager.addToast_Error(Game.lang.get("ToDeclareWarTheRelationsBetweenCivilizationsMustBeBelowX", GameValues.war.RELATIONS_TO_DECLARE_WAR), Images.relations);
/*      */                     }
/*      */                     
/* 3823 */                     if ((Game.getCiv(Game.player.iCivID)).diplomacy.haveNonAggressionPact(InGame_Civ.iActiveCivID)) {
/* 3824 */                       Game.menuManager.addToast_Error(Game.lang.get("NonAggressionPact") + ": " + Game.getCiv(Game.player.iCivID).getCivName() + " - " + Game.getCiv(InGame_Civ.iActiveCivID).getCivName(), Images.nonAggression);
/*      */                     }
/*      */                     
/* 3827 */                     if ((Game.getCiv(Game.player.iCivID)).diplomacy.haveAlliance(InGame_Civ.iActiveCivID) || (Game.getCiv(InGame_Civ.iActiveCivID)).diplomacy.haveAlliance(Game.player.iCivID)) {
/* 3828 */                       Game.menuManager.addToast_Error(Game.lang.get("Alliance") + ": " + Game.getCiv(Game.player.iCivID).getCivName() + " - " + Game.getCiv(InGame_Civ.iActiveCivID).getCivName(), Images.alliance);
/*      */                     }
/*      */                   } 
/*      */                 }
/*      */ 
/*      */                 
/*      */                 public Color getColorHover1() {
/* 3835 */                   return new Color(DiplomacyManager.COLOR_BATTLE.r, DiplomacyManager.COLOR_BATTLE.g, DiplomacyManager.COLOR_BATTLE.b, 0.15F);
/*      */                 }
/*      */ 
/*      */                 
/*      */                 public Color getColorHover2() {
/* 3840 */                   return new Color(DiplomacyManager.COLOR_BATTLE.r, DiplomacyManager.COLOR_BATTLE.g, DiplomacyManager.COLOR_BATTLE.b, 0.5F);
/*      */                 }
/*      */ 
/*      */                 
/*      */                 public void buildElementHover() {
/*      */                   try {
/* 3846 */                     List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 3847 */                     List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */                     
/* 3849 */                     int iCivB = InGame_Civ.iActiveCivID;
/* 3850 */                     int iCivFrom = Game.player.iCivID;
/*      */                     
/* 3852 */                     nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("ProclaimIndependence"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 3853 */                     nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.war, CFG.PADDING, 0));
/* 3854 */                     nElements.add(new MenuElement_HoverElement(nData));
/* 3855 */                     nData.clear();
/*      */                     
/* 3857 */                     if ((Game.getCiv(InGame_Civ.iActiveCivID)).diplomacy.getRelation(Game.player.iCivID) > GameValues.war.RELATIONS_TO_DECLARE_WAR) {
/* 3858 */                       nData.add(new MenuElement_HoverElement_Type_Text_Desc(Game.lang.get("ToDeclareWarTheRelationsBetweenCivilizationsMustBeBelowX", GameValues.war.RELATIONS_TO_DECLARE_WAR), CFG.FONT_REGULAR_SMALL, Colors.HOVER_NEGATIVE));
/* 3859 */                       nElements.add(new MenuElement_HoverElement(nData));
/* 3860 */                       nData.clear();
/*      */                       
/* 3862 */                       nData.add(new MenuElement_HoverElement_Type_Line());
/* 3863 */                       nElements.add(new MenuElement_HoverElement(nData));
/* 3864 */                       nData.clear();
/*      */                     } 
/*      */                     
/* 3867 */                     if ((Game.getCiv(Game.player.iCivID)).diplomacy.haveNonAggressionPact(InGame_Civ.iActiveCivID)) {
/* 3868 */                       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("NonAggressionPact"), "", Images.nonAggression, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 3869 */                       nElements.add(new MenuElement_HoverElement(nData));
/* 3870 */                       nData.clear();
/*      */                       
/* 3872 */                       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Expires") + ": ", "" + Game_Calendar.getDate_ByTurnID(((Diplomacy.DiplomacyData)(Game.getCiv(Game.player.iCivID)).diplomacy.nonAggressionPact.get(Integer.valueOf(InGame_Civ.iActiveCivID))).iTurnID), Images.time, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 3873 */                       nElements.add(new MenuElement_HoverElement(nData));
/* 3874 */                       nData.clear();
/*      */                       
/* 3876 */                       nData.add(new MenuElement_HoverElement_Type_Line());
/* 3877 */                       nElements.add(new MenuElement_HoverElement(nData));
/* 3878 */                       nData.clear();
/*      */                     } 
/*      */                     
/* 3881 */                     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Opinion") + ": ", (((Game.getCiv(iCivB)).diplomacy.getRelation(iCivFrom) > 0.0F) ? "+" : "") + CFG.getPrecision2((Game.getCiv(iCivB)).diplomacy.getRelation(iCivFrom), 10), Images.relations, CFG.FONT_BOLD, CFG.FONT_BOLD, Colors.HOVER_LEFT, DiplomacyManager.getOpinion_Color((int)(Game.getCiv(iCivB)).diplomacy.getRelation(iCivFrom))));
/* 3882 */                     nElements.add(new MenuElement_HoverElement(nData));
/* 3883 */                     nData.clear();
/*      */                     
/* 3885 */                     this.menuElementHover = new MenuElement_Hover(nElements);
/* 3886 */                   } catch (Exception ex) {
/* 3887 */                     this.menuElementHover = null;
/*      */                   } 
/*      */                   
/* 3890 */                   if ((Game.getCiv(InGame_Civ.iActiveCivID)).diplomacy.getRelation(Game.player.iCivID) <= GameValues.war.RELATIONS_TO_DECLARE_WAR)
/*      */                   {
/*      */ 
/*      */                     
/* 3894 */                     this.menuElementHover = null;
/*      */                   }
/*      */                 }
/*      */ 
/*      */                 
/*      */                 public int getSFX() {
/* 3900 */                   return SoundsManager.SOUND_CLICK_TOP;
/*      */                 }
/*      */               });
/*      */         } else {
/*      */           
/* 3905 */           tempElements.add(new ButtonDiplomacy(Game.lang.get("DeclareWar"), Images.war, buttonX, buttonY, buttonW, buttonH)
/*      */               {
/*      */                 public void actionElement() {
/* 3908 */                   if (Game.menuManager.getVisibleInGame_PopUp() && MenuManager.IN_GAME_POP_UP_MENU_ID == 12) {
/* 3909 */                     Game.mapModes.setActiveViewID(Game.mapModes.MODE_DEFAULT);
/* 3910 */                     Game.menuManager.setVisibleInGame_PopUp(false);
/*      */                   } else {
/* 3912 */                     Game.menuManager.setVisibleInGame_Civ(false);
/*      */                     
/* 3914 */                     Game.menuManager.rebuildInGame_DeclareWar(InGame_Civ.iActiveCivID);
/* 3915 */                     Game.mapModes.setActiveViewID(Game.mapModes.MODE_DECLARE_WAR);
/*      */                     
/* 3917 */                     if ((Game.getCiv(InGame_Civ.iActiveCivID)).diplomacy.getRelation(Game.player.iCivID) > GameValues.war.RELATIONS_TO_DECLARE_WAR) {
/* 3918 */                       Game.menuManager.addToast_Error(Game.lang.get("ToDeclareWarTheRelationsBetweenCivilizationsMustBeBelowX", GameValues.war.RELATIONS_TO_DECLARE_WAR), Images.relations);
/*      */                     }
/*      */                     
/* 3921 */                     if ((Game.getCiv(Game.player.iCivID)).diplomacy.haveNonAggressionPact(InGame_Civ.iActiveCivID)) {
/* 3922 */                       Game.menuManager.addToast_Error(Game.lang.get("NonAggressionPact") + ": " + Game.getCiv(Game.player.iCivID).getCivName() + " - " + Game.getCiv(InGame_Civ.iActiveCivID).getCivName(), Images.nonAggression);
/*      */                     }
/*      */                     
/* 3925 */                     if ((Game.getCiv(Game.player.iCivID)).diplomacy.haveAlliance(InGame_Civ.iActiveCivID) || (Game.getCiv(InGame_Civ.iActiveCivID)).diplomacy.haveAlliance(Game.player.iCivID)) {
/* 3926 */                       Game.menuManager.addToast_Error(Game.lang.get("Alliance") + ": " + Game.getCiv(Game.player.iCivID).getCivName() + " - " + Game.getCiv(InGame_Civ.iActiveCivID).getCivName(), Images.alliance);
/*      */                     }
/*      */                   } 
/*      */                 }
/*      */ 
/*      */                 
/*      */                 public Color getColorHover1() {
/* 3933 */                   return new Color(DiplomacyManager.COLOR_WAR.r, DiplomacyManager.COLOR_WAR.g, DiplomacyManager.COLOR_WAR.b, 0.15F);
/*      */                 }
/*      */ 
/*      */                 
/*      */                 public Color getColorHover2() {
/* 3938 */                   return new Color(DiplomacyManager.COLOR_WAR.r, DiplomacyManager.COLOR_WAR.g, DiplomacyManager.COLOR_WAR.b, 0.5F);
/*      */                 }
/*      */ 
/*      */                 
/*      */                 public void buildElementHover() {
/*      */                   try {
/* 3944 */                     List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 3945 */                     List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */                     
/* 3947 */                     int iCivB = InGame_Civ.iActiveCivID;
/* 3948 */                     int iCivFrom = Game.player.iCivID;
/*      */                     
/* 3950 */                     nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("DeclareWar"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 3951 */                     nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.war, CFG.PADDING, 0));
/* 3952 */                     nElements.add(new MenuElement_HoverElement(nData));
/* 3953 */                     nData.clear();
/*      */                     
/* 3955 */                     if ((Game.getCiv(InGame_Civ.iActiveCivID)).diplomacy.getRelation(Game.player.iCivID) > GameValues.war.RELATIONS_TO_DECLARE_WAR) {
/* 3956 */                       nData.add(new MenuElement_HoverElement_Type_Text_Desc(Game.lang.get("ToDeclareWarTheRelationsBetweenCivilizationsMustBeBelowX", GameValues.war.RELATIONS_TO_DECLARE_WAR), CFG.FONT_REGULAR_SMALL, Colors.HOVER_NEGATIVE));
/* 3957 */                       nElements.add(new MenuElement_HoverElement(nData));
/* 3958 */                       nData.clear();
/*      */                       
/* 3960 */                       nData.add(new MenuElement_HoverElement_Type_Line());
/* 3961 */                       nElements.add(new MenuElement_HoverElement(nData));
/* 3962 */                       nData.clear();
/*      */                     } 
/*      */                     
/* 3965 */                     if ((Game.getCiv(Game.player.iCivID)).diplomacy.haveNonAggressionPact(InGame_Civ.iActiveCivID)) {
/* 3966 */                       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("NonAggressionPact"), "", Images.nonAggression, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 3967 */                       nElements.add(new MenuElement_HoverElement(nData));
/* 3968 */                       nData.clear();
/*      */                       
/* 3970 */                       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Expires") + ": ", "" + Game_Calendar.getDate_ByTurnID(((Diplomacy.DiplomacyData)(Game.getCiv(Game.player.iCivID)).diplomacy.nonAggressionPact.get(Integer.valueOf(InGame_Civ.iActiveCivID))).iTurnID), Images.time, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 3971 */                       nElements.add(new MenuElement_HoverElement(nData));
/* 3972 */                       nData.clear();
/*      */                       
/* 3974 */                       nData.add(new MenuElement_HoverElement_Type_Line());
/* 3975 */                       nElements.add(new MenuElement_HoverElement(nData));
/* 3976 */                       nData.clear();
/*      */                     } 
/*      */                     
/* 3979 */                     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Opinion") + ": ", (((Game.getCiv(iCivB)).diplomacy.getRelation(iCivFrom) > 0.0F) ? "+" : "") + CFG.getPrecision2((Game.getCiv(iCivB)).diplomacy.getRelation(iCivFrom), 10), Images.relations, CFG.FONT_BOLD, CFG.FONT_BOLD, Colors.HOVER_LEFT, DiplomacyManager.getOpinion_Color((int)(Game.getCiv(iCivB)).diplomacy.getRelation(iCivFrom))));
/* 3980 */                     nElements.add(new MenuElement_HoverElement(nData));
/* 3981 */                     nData.clear();
/*      */                     
/* 3983 */                     this.menuElementHover = new MenuElement_Hover(nElements);
/* 3984 */                   } catch (Exception ex) {
/* 3985 */                     this.menuElementHover = null;
/*      */                   } 
/*      */                   
/* 3988 */                   if ((Game.getCiv(InGame_Civ.iActiveCivID)).diplomacy.getRelation(Game.player.iCivID) <= GameValues.war.RELATIONS_TO_DECLARE_WAR)
/*      */                   {
/*      */ 
/*      */                     
/* 3992 */                     this.menuElementHover = null;
/*      */                   }
/*      */                 }
/*      */ 
/*      */                 
/*      */                 public int getSFX() {
/* 3998 */                   return SoundsManager.SOUND_CLICK_TOP;
/*      */                 }
/*      */               });
/*      */         } 
/*      */ 
/*      */         
/* 4004 */         tempElements.add(new ButtonDiplomacy((Game.getCiv(Game.player.iCivID)).diplomacy.isImprovingRelations(iActiveCivID) ? Game.lang.get("StopImprovingRelations") : Game.lang.get("ImproveRelations"), Images.relationsUp, buttonX, buttonY, buttonW, buttonH, (!(Game.getCiv(iActiveCivID)).diplomacy.isRival(Game.player.iCivID) && !(Game.getCiv(Game.player.iCivID)).diplomacy.isRival(iActiveCivID)))
/*      */             {
/*      */               public void actionElement() {
/* 4007 */                 if (DiplomacyManager.isAtWar(Game.player.iCivID, InGame_Civ.iActiveCivID)) {
/* 4008 */                   Game.menuManager.addToastNegative("", Game.lang.get("WeAreAtWar"), Images.war);
/*      */                 }
/* 4010 */                 else if ((Game.getCiv(Game.player.iCivID)).diplomacy.isRival(InGame_Civ.iActiveCivID) || (Game.getCiv(InGame_Civ.iActiveCivID)).diplomacy.isRival(Game.player.iCivID)) {
/* 4011 */                   Game.menuManager.addToastNegative("", Game.lang.get("WeAreRivals"), Images.rivals);
/*      */                 }
/* 4013 */                 else if ((Game.getCiv(Game.player.iCivID)).diplomacy.isImprovingRelations(InGame_Civ.iActiveCivID)) {
/* 4014 */                   (Game.getCiv(Game.player.iCivID)).diplomacy.removeImproveRelations(InGame_Civ.iActiveCivID);
/* 4015 */                   Game.menuManager.addToastNegative(Game.lang.get("Removed") + ": ", "" + Game.getCiv(InGame_Civ.iActiveCivID).getCivName(), Images.relationsDown);
/* 4016 */                   ProvinceDraw.addDiplomacyLines(Game.getCiv(InGame_Civ.iActiveCivID).getCapitalProvinceID(), Game.getCiv(Game.player.iCivID).getCapitalProvinceID(), Colors.HOVER_POSITIVE);
/*      */                   
/* 4018 */                   M_ImproveRelationsRemove.serializeCommand(Game.player.iCivID, InGame_Civ.iActiveCivID);
/*      */                 
/*      */                 }
/* 4021 */                 else if ((Game.getCiv(InGame_Civ.iActiveCivID)).diplomacy.getRelation(Game.player.iCivID) >= GameValues.diplomacy.DIPLOMACY_IMPROVE_RELATIONS_MAX) {
/* 4022 */                   Game.menuManager.addToastInsufficient(Game.lang.get("MaximumOpinion") + ": ", "" + CFG.getPrecision2(GameValues.diplomacy.DIPLOMACY_IMPROVE_RELATIONS_MAX, 1), Images.relations);
/*      */                 } else {
/*      */                   
/* 4025 */                   (Game.getCiv(Game.player.iCivID)).diplomacy.addImproveRelations(Game.player.iCivID, InGame_Civ.iActiveCivID);
/*      */                   
/* 4027 */                   ProvinceDraw.addDiplomacyLines(Game.getCiv(Game.player.iCivID).getCapitalProvinceID(), Game.getCiv(InGame_Civ.iActiveCivID).getCapitalProvinceID(), Colors.HOVER_POSITIVE);
/* 4028 */                   Game.menuManager.addToastPositive(Game.lang.get("ImprovingRelations") + ": ", "" + Game.getCiv(InGame_Civ.iActiveCivID).getCivName(), Images.relationsDown);
/*      */                   
/* 4030 */                   MenuManager.addClickAnimation(new ClickAnimation(getPosX() + getWidth() / 2 + InGame_Civ.this.getMenuPosX(), getPosY() + getHeight() / 2 + InGame_Civ.this.getMenuPosY(), getWidth(), getHeight())
/*      */                       {
/*      */                         public Color getColor() {
/* 4033 */                           return DiplomacyManager.COLOR_GREEN;
/*      */                         }
/*      */                       });
/*      */                 } 
/*      */ 
/*      */                 
/* 4039 */                 Game.menuManager.rebuildInGame_Right();
/* 4040 */                 InGame_Civ.rebuildMenu();
/*      */               }
/*      */ 
/*      */ 
/*      */ 
/*      */               
/*      */               public void buildElementHover() {
/* 4047 */                 this.menuElementHover = InGame_Civ.getHoverBetweenCivilizations(InGame_Civ.iActiveCivID, Game.player.iCivID, true, false);
/*      */               }
/*      */ 
/*      */               
/*      */               public Color getColorHover1() {
/* 4052 */                 return new Color(DiplomacyManager.COLOR_GREEN.r, DiplomacyManager.COLOR_GREEN.g, DiplomacyManager.COLOR_GREEN.b, 0.15F);
/*      */               }
/*      */ 
/*      */               
/*      */               public Color getColorHover2() {
/* 4057 */                 return new Color(DiplomacyManager.COLOR_GREEN.r, DiplomacyManager.COLOR_GREEN.g, DiplomacyManager.COLOR_GREEN.b, 0.5F);
/*      */               }
/*      */             });
/*      */         
/* 4061 */         tempElements.add(new ButtonDiplomacy((Game.getCiv(Game.player.iCivID)).diplomacy.isDamagingRelations(iActiveCivID) ? Game.lang.get("StopDamagingRelations") : Game.lang.get("DamageRelations"), Images.relationsDown, buttonX, buttonY, buttonW, buttonH)
/*      */             {
/*      */               public void actionElement() {
/* 4064 */                 if (DiplomacyManager.isAtWar(Game.player.iCivID, InGame_Civ.iActiveCivID)) {
/* 4065 */                   Game.menuManager.addToastNegative("", Game.lang.get("WeAreAtWar"), Images.war);
/*      */                 }
/* 4067 */                 else if ((Game.getCiv(Game.player.iCivID)).diplomacy.isDamagingRelations(InGame_Civ.iActiveCivID)) {
/* 4068 */                   (Game.getCiv(Game.player.iCivID)).diplomacy.removeDamageRelations(InGame_Civ.iActiveCivID);
/* 4069 */                   Game.menuManager.addToastNegative(Game.lang.get("Removed") + ": ", "" + Game.getCiv(InGame_Civ.iActiveCivID).getCivName(), Images.relationsDown);
/* 4070 */                   ProvinceDraw.addDiplomacyLines(Game.getCiv(InGame_Civ.iActiveCivID).getCapitalProvinceID(), Game.getCiv(Game.player.iCivID).getCapitalProvinceID(), Colors.HOVER_NEGATIVE);
/*      */                   
/* 4072 */                   M_DamageRelationsRemove.serializeCommand(Game.player.iCivID, InGame_Civ.iActiveCivID);
/*      */                 
/*      */                 }
/* 4075 */                 else if ((Game.getCiv(InGame_Civ.iActiveCivID)).diplomacy.getRelation(Game.player.iCivID) <= GameValues.diplomacy.DIPLOMACY_DAMAGE_RELATIONS_MAX) {
/* 4076 */                   Game.menuManager.addToastInsufficient(Game.lang.get("MaximumOpinion") + ": ", "" + CFG.getPrecision2(GameValues.diplomacy.DIPLOMACY_DAMAGE_RELATIONS_MAX, 1), Images.relations);
/*      */                 } else {
/*      */                   
/* 4079 */                   (Game.getCiv(Game.player.iCivID)).diplomacy.addDamageRelations(Game.player.iCivID, InGame_Civ.iActiveCivID);
/*      */                   
/* 4081 */                   ProvinceDraw.addDiplomacyLines(Game.getCiv(Game.player.iCivID).getCapitalProvinceID(), Game.getCiv(InGame_Civ.iActiveCivID).getCapitalProvinceID(), Colors.HOVER_NEGATIVE);
/* 4082 */                   Game.menuManager.addToastNegative(Game.lang.get("DamagingRelations") + ": ", "" + Game.getCiv(InGame_Civ.iActiveCivID).getCivName(), Images.relationsDown);
/*      */                   
/* 4084 */                   MenuManager.addClickAnimation(new ClickAnimation(getPosX() + getWidth() / 2 + InGame_Civ.this.getMenuPosX(), getPosY() + getHeight() / 2 + InGame_Civ.this.getMenuPosY(), getWidth(), getHeight())
/*      */                       {
/*      */                         public Color getColor() {
/* 4087 */                           return DiplomacyManager.COLOR_RED;
/*      */                         }
/*      */                       });
/*      */                 } 
/*      */ 
/*      */                 
/* 4093 */                 Game.menuManager.rebuildInGame_Right();
/* 4094 */                 InGame_Civ.rebuildMenu();
/*      */               }
/*      */ 
/*      */               
/*      */               public void buildElementHover() {
/* 4099 */                 this.menuElementHover = InGame_Civ.getHoverBetweenCivilizations(InGame_Civ.iActiveCivID, Game.player.iCivID, false, true);
/*      */               }
/*      */ 
/*      */               
/*      */               public Color getColorHover1() {
/* 4104 */                 return new Color(DiplomacyManager.COLOR_RED.r, DiplomacyManager.COLOR_RED.g, DiplomacyManager.COLOR_RED.b, 0.15F);
/*      */               }
/*      */ 
/*      */               
/*      */               public Color getColorHover2() {
/* 4109 */                 return new Color(DiplomacyManager.COLOR_RED.r, DiplomacyManager.COLOR_RED.g, DiplomacyManager.COLOR_RED.b, 0.5F);
/*      */               }
/*      */             });
/*      */         
/* 4113 */         tempElements.add(new ButtonDiplomacy(Game.lang.get("SendAnInsult"), Images.insult, buttonX, buttonY, buttonW, buttonH)
/*      */             {
/*      */               public void actionElement() {
/* 4116 */                 if (Game.menuManager.getVisibleInGame_PopUp() && MenuManager.IN_GAME_POP_UP_MENU_ID == 13 && InGame_SendInsult.iCivID == InGame_Civ.iActiveCivID) {
/* 4117 */                   Game.menuManager.setVisibleInGame_PopUp(false);
/*      */                 } else {
/* 4119 */                   Game.menuManager.rebuildInGame_SendInsult(InGame_Civ.iActiveCivID);
/*      */                 } 
/*      */               }
/*      */ 
/*      */               
/*      */               public void buildElementHover() {
/* 4125 */                 this.menuElementHover = InGame_Civ.getHoverInsult(Game.player.iCivID, InGame_Civ.iActiveCivID);
/*      */               }
/*      */ 
/*      */               
/*      */               public Color getColorHover1() {
/* 4130 */                 return new Color(DiplomacyManager.COLOR_INSULT.r, DiplomacyManager.COLOR_INSULT.g, DiplomacyManager.COLOR_INSULT.b, 0.15F);
/*      */               }
/*      */ 
/*      */               
/*      */               public Color getColorHover2() {
/* 4135 */                 return new Color(DiplomacyManager.COLOR_INSULT.r, DiplomacyManager.COLOR_INSULT.g, DiplomacyManager.COLOR_INSULT.b, 0.5F);
/*      */               }
/*      */ 
/*      */               
/*      */               public int getSFX() {
/* 4140 */                 return SoundsManager.SOUND_CLICK_TOP;
/*      */               }
/*      */             });
/*      */         
/* 4144 */         tempElements.add(new ButtonDiplomacy(!(Game.getCiv(Game.player.iCivID)).diplomacy.isRival(iActiveCivID) ? Game.lang.get("Rivalry") : Game.lang.get("EndRivalry"), Images.rivals, buttonX, buttonY, buttonW, buttonH, true)
/*      */             {
/*      */               public void actionElement() {
/* 4147 */                 if ((Game.getCiv(Game.player.iCivID)).diplomacy.isRival(InGame_Civ.iActiveCivID)) {
/* 4148 */                   if (Game.menuManager.getVisibleInGame_PopUp() && MenuManager.IN_GAME_POP_UP_MENU_ID == 40 && InGame_Rivals_End.endRivalryWithCivID == InGame_Civ.iActiveCivID) {
/* 4149 */                     Game.menuManager.setVisibleInGame_PopUp(false);
/*      */                   } else {
/*      */                     
/* 4152 */                     InGame_Rivals_End.endRivalryWithCivID = InGame_Civ.iActiveCivID;
/* 4153 */                     Game.menuManager.rebuildInGame_Rivals_End();
/*      */                   }
/*      */                 
/*      */                 }
/* 4157 */                 else if (Game.menuManager.getVisibleInGame_PopUp() && MenuManager.IN_GAME_POP_UP_MENU_ID == 25 && InGame_Rivals.rivalCivID == InGame_Civ.iActiveCivID) {
/* 4158 */                   Game.menuManager.setVisibleInGame_PopUp(false);
/*      */                 } else {
/*      */                   
/* 4161 */                   InGame_Rivals.rivalCivID = InGame_Civ.iActiveCivID;
/* 4162 */                   InGame_Rivals.backToRivalsList = false;
/* 4163 */                   Game.menuManager.rebuildInGame_Rivals();
/*      */                 } 
/*      */               }
/*      */ 
/*      */ 
/*      */               
/*      */               public Color getColorHover1() {
/* 4170 */                 return new Color(DiplomacyManager.COLOR_RED.r, DiplomacyManager.COLOR_RED.g, DiplomacyManager.COLOR_RED.b, 0.15F);
/*      */               }
/*      */ 
/*      */               
/*      */               public Color getColorHover2() {
/* 4175 */                 return new Color(DiplomacyManager.COLOR_RED.r, DiplomacyManager.COLOR_RED.g, DiplomacyManager.COLOR_RED.b, 0.5F);
/*      */               }
/*      */ 
/*      */               
/*      */               public int getSFX() {
/* 4180 */                 return SoundsManager.SOUND_CLICK_TOP;
/*      */               }
/*      */             });
/*      */ 
/*      */         
/* 4185 */         tempElements.add(new ButtonDiplomacy(Game.lang.get("FormAlliance"), Images.alliance, buttonX, buttonY, buttonW, buttonH)
/*      */             {
/*      */               public void actionElement() {
/* 4188 */                 if (Game.menuManager.getVisibleInGame_PopUp() && MenuManager.IN_GAME_POP_UP_MENU_ID == 18 && InGame_Alliance.iCivID == InGame_Civ.iActiveCivID) {
/* 4189 */                   Game.menuManager.setVisibleInGame_PopUp(false);
/*      */                 } else {
/* 4191 */                   Game.menuManager.rebuildInGame_Alliance(InGame_Civ.iActiveCivID);
/*      */                 } 
/*      */               }
/*      */ 
/*      */               
/*      */               public Color getColorHover1() {
/* 4197 */                 return new Color(DiplomacyManager.COLOR_ALLIANCE.r, DiplomacyManager.COLOR_ALLIANCE.g, DiplomacyManager.COLOR_ALLIANCE.b, 0.15F);
/*      */               }
/*      */ 
/*      */               
/*      */               public Color getColorHover2() {
/* 4202 */                 return new Color(DiplomacyManager.COLOR_ALLIANCE.r, DiplomacyManager.COLOR_ALLIANCE.g, DiplomacyManager.COLOR_ALLIANCE.b, 0.5F);
/*      */               }
/*      */ 
/*      */               
/*      */               public int getSFX() {
/* 4207 */                 return SoundsManager.SOUND_CLICK_TOP;
/*      */               }
/*      */             });
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/* 4239 */         tempElements.add(new ButtonDiplomacy(Game.lang.get("DefensivePact"), Images.defensivePact, buttonX, buttonY, buttonW, buttonH)
/*      */             {
/*      */               public void actionElement() {
/* 4242 */                 if (Game.menuManager.getVisibleInGame_PopUp() && MenuManager.IN_GAME_POP_UP_MENU_ID == 16 && InGame_DefensivePact.iCivID == InGame_Civ.iActiveCivID) {
/* 4243 */                   Game.menuManager.setVisibleInGame_PopUp(false);
/*      */                 } else {
/* 4245 */                   Game.menuManager.rebuildInGame_DefensivePact(InGame_Civ.iActiveCivID);
/*      */                 } 
/*      */               }
/*      */ 
/*      */               
/*      */               public Color getColorHover1() {
/* 4251 */                 return new Color(DiplomacyManager.COLOR_DEFENSIVE_PACT.r, DiplomacyManager.COLOR_DEFENSIVE_PACT.g, DiplomacyManager.COLOR_DEFENSIVE_PACT.b, 0.15F);
/*      */               }
/*      */ 
/*      */               
/*      */               public Color getColorHover2() {
/* 4256 */                 return new Color(DiplomacyManager.COLOR_DEFENSIVE_PACT.r, DiplomacyManager.COLOR_DEFENSIVE_PACT.g, DiplomacyManager.COLOR_DEFENSIVE_PACT.b, 0.5F);
/*      */               }
/*      */ 
/*      */               
/*      */               public int getSFX() {
/* 4261 */                 return SoundsManager.SOUND_CLICK_TOP;
/*      */               }
/*      */             });
/*      */         
/* 4265 */         tempElements.add(new ButtonDiplomacy(Game.lang.get("NonAggressionPact").replace("-", " "), Images.nonAggression, buttonX, buttonY, buttonW, buttonH)
/*      */             {
/*      */               public void actionElement() {
/* 4268 */                 if (Game.menuManager.getVisibleInGame_PopUp() && MenuManager.IN_GAME_POP_UP_MENU_ID == 17 && InGame_NonAggression.iCivID == InGame_Civ.iActiveCivID) {
/* 4269 */                   Game.menuManager.setVisibleInGame_PopUp(false);
/*      */                 } else {
/* 4271 */                   Game.menuManager.rebuildInGame_NonAggression(InGame_Civ.iActiveCivID);
/*      */                 } 
/*      */               }
/*      */ 
/*      */               
/*      */               public Color getColorHover1() {
/* 4277 */                 return new Color(DiplomacyManager.COLOR_NON_AGGRESSION_PACT.r, DiplomacyManager.COLOR_NON_AGGRESSION_PACT.g, DiplomacyManager.COLOR_NON_AGGRESSION_PACT.b, 0.15F);
/*      */               }
/*      */ 
/*      */               
/*      */               public Color getColorHover2() {
/* 4282 */                 return new Color(DiplomacyManager.COLOR_NON_AGGRESSION_PACT.r, DiplomacyManager.COLOR_NON_AGGRESSION_PACT.g, DiplomacyManager.COLOR_NON_AGGRESSION_PACT.b, 0.5F);
/*      */               }
/*      */ 
/*      */               
/*      */               public int getSFX() {
/* 4287 */                 return SoundsManager.SOUND_CLICK_TOP;
/*      */               }
/*      */             });
/*      */ 
/*      */         
/* 4292 */         tempElements.add(new ButtonDiplomacy(Game.lang.get("DemandMilitaryAccess"), Images.militaryAccess, buttonX, buttonY, buttonW, buttonH)
/*      */             {
/*      */               public void actionElement() {
/* 4295 */                 if (Game.menuManager.getVisibleInGame_PopUp() && MenuManager.IN_GAME_POP_UP_MENU_ID == 19 && InGame_DemandMilitaryAccess.iCivID == InGame_Civ.iActiveCivID) {
/* 4296 */                   Game.menuManager.setVisibleInGame_PopUp(false);
/*      */                 } else {
/* 4298 */                   Game.menuManager.rebuildInGame_DemandMilitaryAccess(InGame_Civ.iActiveCivID);
/*      */                 } 
/*      */               }
/*      */ 
/*      */               
/*      */               public Color getColorHover1() {
/* 4304 */                 return new Color(DiplomacyManager.COLOR_MILITARY_ACCESS.r, DiplomacyManager.COLOR_MILITARY_ACCESS.g, DiplomacyManager.COLOR_MILITARY_ACCESS.b, 0.15F);
/*      */               }
/*      */ 
/*      */               
/*      */               public Color getColorHover2() {
/* 4309 */                 return new Color(DiplomacyManager.COLOR_MILITARY_ACCESS.r, DiplomacyManager.COLOR_MILITARY_ACCESS.g, DiplomacyManager.COLOR_MILITARY_ACCESS.b, 0.5F);
/*      */               }
/*      */ 
/*      */               
/*      */               public int getSFX() {
/* 4314 */                 return SoundsManager.SOUND_CLICK_TOP;
/*      */               }
/*      */             });
/*      */         
/* 4318 */         tempElements.add(new ButtonDiplomacy(Game.lang.get("OfferMilitaryAccess"), Images.militaryAccess2, buttonX, buttonY, buttonW, buttonH)
/*      */             {
/*      */               public void actionElement() {
/* 4321 */                 if (Game.menuManager.getVisibleInGame_PopUp() && MenuManager.IN_GAME_POP_UP_MENU_ID == 20 && InGame_OfferMilitaryAccess.iCivID == InGame_Civ.iActiveCivID) {
/* 4322 */                   Game.menuManager.setVisibleInGame_PopUp(false);
/*      */                 } else {
/* 4324 */                   Game.menuManager.rebuildInGame_OfferMilitaryAccess(InGame_Civ.iActiveCivID);
/*      */                 } 
/*      */               }
/*      */ 
/*      */               
/*      */               public Color getColorHover1() {
/* 4330 */                 return new Color(DiplomacyManager.COLOR_MILITARY_ACCESS.r, DiplomacyManager.COLOR_MILITARY_ACCESS.g, DiplomacyManager.COLOR_MILITARY_ACCESS.b, 0.15F);
/*      */               }
/*      */ 
/*      */               
/*      */               public Color getColorHover2() {
/* 4335 */                 return new Color(DiplomacyManager.COLOR_MILITARY_ACCESS.r, DiplomacyManager.COLOR_MILITARY_ACCESS.g, DiplomacyManager.COLOR_MILITARY_ACCESS.b, 0.5F);
/*      */               }
/*      */ 
/*      */               
/*      */               public int getSFX() {
/* 4340 */                 return SoundsManager.SOUND_CLICK_TOP;
/*      */               }
/*      */             });
/*      */         
/* 4344 */         tempElements.add(new ButtonDiplomacy(Game.lang.get("GuaranteeIndependence"), Images.guaranteeIndependence, buttonX, buttonY, buttonW, buttonH)
/*      */             {
/*      */               public void actionElement() {
/* 4347 */                 if (Game.menuManager.getVisibleInGame_PopUp() && MenuManager.IN_GAME_POP_UP_MENU_ID == 21 && InGame_Guarantee.iCivID == InGame_Civ.iActiveCivID) {
/* 4348 */                   Game.menuManager.setVisibleInGame_PopUp(false);
/*      */                 } else {
/* 4350 */                   Game.menuManager.rebuildInGame_Guarantee(InGame_Civ.iActiveCivID);
/*      */                 } 
/*      */               }
/*      */ 
/*      */               
/*      */               public Color getColorHover1() {
/* 4356 */                 return new Color(DiplomacyManager.COLOR_GUARANTEE.r, DiplomacyManager.COLOR_GUARANTEE.g, DiplomacyManager.COLOR_GUARANTEE.b, 0.15F);
/*      */               }
/*      */ 
/*      */               
/*      */               public Color getColorHover2() {
/* 4361 */                 return new Color(DiplomacyManager.COLOR_GUARANTEE.r, DiplomacyManager.COLOR_GUARANTEE.g, DiplomacyManager.COLOR_GUARANTEE.b, 0.5F);
/*      */               }
/*      */ 
/*      */               
/*      */               public int getSFX() {
/* 4366 */                 return SoundsManager.SOUND_CLICK_TOP;
/*      */               }
/*      */             });
/*      */         
/* 4370 */         tempElements.add(new ButtonDiplomacy(Game.lang.get("SendGift"), Images.gift, buttonX, buttonY, buttonW, buttonH)
/*      */             {
/*      */               public void actionElement() {
/* 4373 */                 if (Game.menuManager.getVisibleInGame_PopUp() && MenuManager.IN_GAME_POP_UP_MENU_ID == 22 && InGame_SendGift.iCivID == InGame_Civ.iActiveCivID) {
/* 4374 */                   Game.menuManager.setVisibleInGame_PopUp(false);
/*      */                 } else {
/* 4376 */                   Game.menuManager.rebuildInGame_SendGift(InGame_Civ.iActiveCivID);
/*      */                 } 
/*      */               }
/*      */ 
/*      */               
/*      */               public Color getColorHover1() {
/* 4382 */                 return new Color(Colors.HOVER_GOLD.r, Colors.HOVER_GOLD.g, Colors.HOVER_GOLD.b, 0.15F);
/*      */               }
/*      */ 
/*      */               
/*      */               public Color getColorHover2() {
/* 4387 */                 return new Color(Colors.HOVER_GOLD.r, Colors.HOVER_GOLD.g, Colors.HOVER_GOLD.b, 0.5F);
/*      */               }
/*      */ 
/*      */               
/*      */               public int getSFX() {
/* 4392 */                 return SoundsManager.SOUND_CLICK_TOP;
/*      */               }
/*      */             });
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/* 4400 */         if (Game.player.iCivID != iActiveCivID && Game.player.iCivID == Game.getCiv(iActiveCivID).getPuppetOfCivID()) {
/* 4401 */           tempElements.add(new ButtonDiplomacy(Game.lang.get("LiberateCivilization"), Images.vassalBig, buttonX, buttonY, buttonW, buttonH)
/*      */               {
/*      */                 public void actionElement() {
/* 4404 */                   if (Game.menuManager.getVisibleInGame_PopUp() && MenuManager.IN_GAME_POP_UP_MENU_ID == 43 && InGame_LiberateCivilization.iCivID == InGame_Civ.iActiveCivID) {
/* 4405 */                     Game.menuManager.setVisibleInGame_PopUp(false);
/*      */                   } else {
/* 4407 */                     Game.menuManager.rebuildInGame_LiberateCivilization(InGame_Civ.iActiveCivID);
/*      */                   } 
/*      */                 }
/*      */ 
/*      */                 
/*      */                 public int getSFX() {
/* 4413 */                   return SoundsManager.SOUND_CLICK_TOP;
/*      */                 }
/*      */               });
/*      */         }
/*      */         
/* 4418 */         tempElements.add(new ButtonDiplomacy(Game.lang.get("SendSpy"), Images.spy, buttonX, buttonY, buttonW, buttonH)
/*      */             {
/*      */               public void actionElement() {
/* 4421 */                 if (Game.menuManager.getVisibleInGame_PopUp() && MenuManager.IN_GAME_POP_UP_MENU_ID == 27 && InGame_SendGift.iCivID == InGame_Civ.iActiveCivID) {
/* 4422 */                   Game.menuManager.setVisibleInGame_PopUp(false);
/*      */                 } else {
/* 4424 */                   Game.menuManager.rebuildInGame_SendSpy(InGame_Civ.iActiveCivID);
/*      */                 } 
/*      */               }
/*      */ 
/*      */               
/*      */               public Color getColorHover1() {
/* 4430 */                 return new Color(DiplomacyManager.COLOR_SPY.r, DiplomacyManager.COLOR_SPY.g, DiplomacyManager.COLOR_SPY.b, 0.15F);
/*      */               }
/*      */ 
/*      */               
/*      */               public Color getColorHover2() {
/* 4435 */                 return new Color(DiplomacyManager.COLOR_SPY.r, DiplomacyManager.COLOR_SPY.g, DiplomacyManager.COLOR_SPY.b, 0.5F);
/*      */               }
/*      */ 
/*      */               
/*      */               public int getSFX() {
/* 4440 */                 return SoundsManager.SOUND_CLICK_TOP;
/*      */               }
/*      */             });
/*      */         
/* 4444 */         tempElements.add(new ButtonDiplomacy(Game.lang.get("ShareTechnology"), Game_Calendar.IMG_TECHNOLOGY, buttonX, buttonY, buttonW, buttonH)
/*      */             {
/*      */               public void actionElement() {
/* 4447 */                 if (Game.menuManager.getVisibleInGame_PopUp() && MenuManager.IN_GAME_POP_UP_MENU_ID == 44 && InGame_ShareTechnology.shareWithCivID == InGame_Civ.iActiveCivID) {
/* 4448 */                   Game.menuManager.setVisibleInGame_PopUp(false);
/*      */                 } else {
/* 4450 */                   Game.menuManager.rebuildInGame_ShareTechnology(InGame_Civ.iActiveCivID);
/*      */                 } 
/*      */               }
/*      */ 
/*      */               
/*      */               public int getSFX() {
/* 4456 */                 return SoundsManager.SOUND_CLICK_TOP;
/*      */               }
/*      */             });
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/* 4476 */         tempElements.add(new ButtonDiplomacy(Game.lang.get("SellProvince"), Images.provinces, buttonX, buttonY, buttonW, buttonH)
/*      */             {
/*      */               public void actionElement() {
/* 4479 */                 if (Game.menuManager.getVisibleInGame_PopUp() && MenuManager.IN_GAME_POP_UP_MENU_ID == 41 && InGame_SellProvince.sellToCivID == InGame_Civ.iActiveCivID) {
/* 4480 */                   Game.menuManager.setVisibleInGame_PopUp(false);
/*      */                 } else {
/* 4482 */                   Game.menuManager.setVisibleInGame_Civ(false);
/* 4483 */                   Game.menuManager.rebuildInGame_SellProvince(InGame_Civ.iActiveCivID);
/*      */                 } 
/*      */               }
/*      */ 
/*      */               
/*      */               public int getSFX() {
/* 4489 */                 return SoundsManager.SOUND_CLICK_TOP;
/*      */               }
/*      */             });
/*      */         
/* 4493 */         tempElements.add(new ButtonDiplomacy(Game.lang.get("CompareCivilizations"), Images.compare, buttonX, buttonY, buttonW, buttonH)
/*      */             {
/*      */               public void actionElement() {
/* 4496 */                 InGame_Civ_Compare.civLeft = Game.player.iCivID;
/* 4497 */                 InGame_Civ_Compare.civRight = InGame_Civ.iActiveCivID;
/*      */                 
/* 4499 */                 Game.menuManager.rebuildInGame_Civ_Compare();
/*      */               }
/*      */ 
/*      */               
/*      */               public void buildElementHover() {
/* 4504 */                 List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 4505 */                 List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */                 
/* 4507 */                 nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("CompareCivilizations"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 4508 */                 nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.compare, CFG.PADDING, 0));
/* 4509 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 4510 */                 nData.clear();
/*      */                 
/* 4512 */                 nData.add(new MenuElement_HoverElement_Type_Button_TextBonusFlag(Game.getCiv(InGame_Civ.iActiveCivID).getCivName(), "", InGame_Civ.iActiveCivID, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 4513 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 4514 */                 nData.clear();
/*      */                 
/* 4516 */                 nData.add(new MenuElement_HoverElement_Type_Button_TextBonusFlag(Game.getCiv(Game.player.iCivID).getCivName(), "", Game.player.iCivID, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 4517 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 4518 */                 nData.clear();
/*      */                 
/* 4520 */                 this.menuElementHover = new MenuElement_Hover(nElements);
/*      */               }
/*      */ 
/*      */               
/*      */               public int getSFX() {
/* 4525 */                 return SoundsManager.SOUND_CLICK_TOP;
/*      */               }
/*      */             });
/*      */       } 
/*      */ 
/*      */ 
/*      */       
/* 4532 */       for (int j = 0, iSize = tempElements.size(); j < iSize; j++) {
/* 4533 */         ((MenuElement)tempElements.get(j)).setPosX(buttonX);
/* 4534 */         ((MenuElement)tempElements.get(j)).setPosY(buttonY);
/* 4535 */         buttonX += ((MenuElement)tempElements.get(j)).getWidth() + CFG.PADDING;
/*      */         
/* 4537 */         menuElements.add(tempElements.get(j));
/*      */         
/* 4539 */         if ((j + 1) % 4 == 0 || j == iSize - 1) {
/* 4540 */           buttonY += ((MenuElement)tempElements.get(j)).getHeight() + CFG.PADDING;
/* 4541 */           buttonX = paddingLeft;
/*      */         } 
/*      */       } 
/*      */       
/* 4545 */       tempElements.clear();
/*      */     } 
/*      */ 
/*      */     
/* 4549 */     int menuHeight = Math.min(buttonY, CFG.GAME_HEIGHT - menuY - CFG.PADDING * 3);
/*      */     
/* 4551 */     menuElements.add(new Empty(0, 0, menuWidth, Math.max(buttonY, menuHeight)));
/*      */     
/* 4553 */     initMenu((MenuTitle)new MenuTitleIMG(Game.getCiv(iActiveCivID).getCivName(), false, false, Images.title500)
/*      */         {
/*      */           public long getTime() {
/* 4556 */             return InGame_Civ.lTime2;
/*      */           }
/*      */ 
/*      */           
/*      */           public String getText() {
/* 4561 */             if (Keyboard.keyboardActionType == Keyboard.KeyboardActionType.INGAME_RENAME_CIV) {
/* 4562 */               return InGame_Civ.renameCiv + Keyboard.getKeyboardVerticalLine();
/*      */             }
/*      */             
/* 4565 */             return super.getText();
/*      */           }
/*      */ 
/*      */           
/*      */           public void action() {
/* 4570 */             super.action();
/*      */             
/* 4572 */             if (Keyboard.keyboardActionType != Keyboard.KeyboardActionType.INGAME_RENAME_CIV) {
/* 4573 */               InGame_Civ.renameCiv = Game.getCiv(InGame_Civ.iActiveCivID).getCivName();
/*      */               
/* 4575 */               Game.keyboard.showKeyboard(Keyboard.KeyboardActionType.INGAME_RENAME_CIV, Game.getCiv(InGame_Civ.iActiveCivID).getCivName());
/* 4576 */               Game.menuManager.addToastGold(Game.lang.get("CivilizationName") + ": " + Game.getCiv(InGame_Civ.iActiveCivID).getCivName(), Images.council);
/*      */             } else {
/*      */               
/* 4579 */               Game.keyboard.hideKeyboard();
/*      */             } 
/*      */           }
/*      */         }menuX, menuY, menuWidth, menuHeight, menuElements, false, true);
/*      */     
/* 4584 */     InGame_Court_Government.loadFormableFlags();
/*      */     
/* 4586 */     relationsMode = false;
/*      */   }
/*      */ 
/*      */   
/*      */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 4591 */     if (lTime + 60L >= CFG.currentTimeMillis) {
/* 4592 */       iTranslateX = iTranslateX - CFG.BUTTON_WIDTH + (int)(CFG.BUTTON_WIDTH * (float)(CFG.currentTimeMillis - lTime) / 60.0F);
/*      */     }
/*      */     
/* 4595 */     Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() - getTitle().getHeight() + iTranslateY, getWidth(), getHeight() + getTitle().getHeight() + CFG.PADDING);
/* 4596 */     Renderer.drawMenusBox(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight() + CFG.PADDING, false, Images.insideTop500, Images.insideBot500);
/* 4597 */     ImageManager.getImage(Images.civInfoOver).draw2(oSB, getPosX() + getWidth() / 2 - ImageManager.getImage(Images.civInfoOver).getWidth() / 2 + iTranslateX, getPosY() + iTranslateY, getWidth(), Math.min(getHeight(), ImageManager.getImage(Images.civInfoOver).getHeight()));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 4605 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*      */   }
/*      */ 
/*      */   
/*      */   public void setVisible(boolean visible) {
/* 4610 */     super.setVisible(visible);
/* 4611 */     lTime = CFG.currentTimeMillis;
/* 4612 */     lTime2 = lTime;
/*      */     
/* 4614 */     if (Keyboard.keyboardMode && Keyboard.keyboardActionType == Keyboard.KeyboardActionType.INGAME_RENAME_CIV) {
/* 4615 */       Game.keyboard.hideKeyboard();
/*      */     }
/*      */   }
/*      */ 
/*      */   
/*      */   public void updateLanguage() {
/* 4621 */     super.updateLanguage();
/*      */     
/* 4623 */     getTitle().setText(Game.getCiv(iActiveCivID).getCivName());
/*      */   }
/*      */   
/*      */   public static final void actionCivBonuses() {
/* 4627 */     if (Game.menuManager.getVisibleInGame_CivBonuses()) {
/* 4628 */       Game.menuManager.setVisibleInGame_CivBonuses(false);
/*      */     } else {
/*      */       
/* 4631 */       InGame_CivBonuses.iCivID = iActiveCivID;
/*      */       
/* 4633 */       Game.menuManager.rebuildInGame_CivBonuses();
/* 4634 */       Game.menuManager.setVisibleInGame_CivBonuses(true);
/*      */       
/* 4636 */       if (Game.menuManager.getVisibleInGame_Armies()) {
/* 4637 */         Game.menuManager.setVisibleInGame_Armies(false);
/*      */       }
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public void actionCloseMenu() {
/* 4644 */     super.actionCloseMenu();
/* 4645 */     actionOnClose();
/*      */     
/* 4647 */     if (Keyboard.keyboardMode && Keyboard.keyboardActionType == Keyboard.KeyboardActionType.INGAME_RENAME_CIV) {
/* 4648 */       Game.keyboard.hideKeyboard();
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void actionOnOpen() {
/* 4655 */     if (Game.mapModes.iActiveMapModeID != Game.mapModes.MODE_DIPLOMACY) {
/* 4656 */       Game.mapModes.setActiveViewID(Game.mapModes.MODE_DIPLOMACY);
/*      */     }
/*      */     
/* 4659 */     ProvinceBorderManager.updateDrawProvinceBorder_SelectCiv_ByCivID(iActiveCivID);
/* 4660 */     ProvinceDraw.buildBiggestCitiesLines(iActiveCivID);
/*      */   }
/*      */   
/*      */   public static final void actionOnClose() {
/* 4664 */     if (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_DIPLOMACY || Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_DIPLOMACY_IMPROVE_RELATIONS || Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_DIPLOMACY_DAMAGE_RELATIONS) {
/* 4665 */       Game.mapModes.setActiveViewID(Game.mapModes.MODE_DEFAULT);
/*      */     }
/*      */     
/* 4668 */     Game.iActiveProvince = -1;
/* 4669 */     ProvinceBorderManager.clearProvinceBorder();
/* 4670 */     ProvinceDraw.clearBiggestCities();
/*      */     
/* 4672 */     if (Keyboard.keyboardMode && Keyboard.keyboardActionType == Keyboard.KeyboardActionType.INGAME_RENAME_CIV) {
/* 4673 */       Game.keyboard.hideKeyboard();
/*      */     }
/*      */   }
/*      */   
/*      */   public static final void actionRivals() {
/* 4678 */     if (Game.menuManager.getVisibleInGame_PopUp() && MenuManager.IN_GAME_POP_UP_MENU_ID == 38) {
/* 4679 */       Game.menuManager.setVisibleInGame_PopUp(false);
/*      */     } else {
/* 4681 */       Game.menuManager.rebuildInGame_RivalsList();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static MenuElement_Hover getHoverBetweenCivilizations_RightMenu(int iCivA, int iCivB, boolean showImprovingRelations, boolean showDamagingRelations) {
/* 4688 */     List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 4689 */     List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */     
/* 4691 */     if (showImprovingRelations) {
/* 4692 */       nData.add(new MenuElement_HoverElement_Type_FlagCiv_Title(iCivA, Game.lang.get("ImprovingRelations")));
/* 4693 */     } else if (showDamagingRelations) {
/* 4694 */       nData.add(new MenuElement_HoverElement_Type_FlagCiv_Title(iCivA, Game.lang.get("DamagingRelations")));
/*      */     } else {
/*      */       
/* 4697 */       nData.add(new MenuElement_HoverElement_Type_FlagCiv_Title(iCivB, Game.getCiv(iCivA).getCivName()));
/*      */     } 
/* 4699 */     nElements.add(new MenuElement_HoverElement(nData));
/* 4700 */     nData.clear();
/*      */ 
/*      */     
/* 4703 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Opinion") + ": ", (((Game.getCiv(iCivA)).diplomacy.getRelation(iCivB) > 0.0F) ? "+" : "") + CFG.getPrecision2((Game.getCiv(iCivA)).diplomacy.getRelation(iCivB), 10), Images.relations, CFG.FONT_REGULAR, CFG.FONT_BOLD, Colors.HOVER_LEFT, DiplomacyManager.getOpinion_Color((int)(Game.getCiv(iCivA)).diplomacy.getRelation(iCivB))));
/* 4704 */     nElements.add(new MenuElement_HoverElement(nData));
/* 4705 */     nData.clear();
/*      */     
/* 4707 */     nData.add(new MenuElement_HoverElement_Type_Empty());
/* 4708 */     nElements.add(new MenuElement_HoverElement(nData, false));
/* 4709 */     nData.clear();
/*      */     
/* 4711 */     nData.add(new MenuElement_HoverElement_Type_FlagTitle(iCivA, 0, CFG.PADDING));
/* 4712 */     nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("AttitudeTowards"), CFG.FONT_REGULAR));
/* 4713 */     nData.add(new MenuElement_HoverElement_Type_FlagTitle(iCivB, CFG.PADDING, CFG.PADDING));
/* 4714 */     nElements.add(new MenuElement_HoverElement(nData, false));
/* 4715 */     nData.clear();
/*      */     
/* 4717 */     nData.add(new MenuElement_HoverElement_Type_TextTitle(DiplomacyManager.getOpinion_String((int)(Game.getCiv(iCivA)).diplomacy.getRelation(iCivB)) + "", CFG.FONT_BOLD, DiplomacyManager.getOpinion_Color((int)(Game.getCiv(iCivA)).diplomacy.getRelation(iCivB))));
/* 4718 */     nElements.add(new MenuElement_HoverElement(nData, false));
/* 4719 */     nData.clear();
/*      */     
/* 4721 */     if (showImprovingRelations) {
/* 4722 */       nData.add(new MenuElement_HoverElement_Type_Empty());
/* 4723 */       nElements.add(new MenuElement_HoverElement(nData));
/* 4724 */       nData.clear();
/*      */       
/* 4726 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("AfterXDays", GameValues.diplomacy.DIPLOMACY_IMPROVE_RELATIONS_TIME) + ": ", CFG.FONT_REGULAR_SMALL, Colors.HOVER_LEFT2));
/* 4727 */       nElements.add(new MenuElement_HoverElement(nData));
/* 4728 */       nData.clear();
/*      */       
/* 4730 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Opinion") + ": ", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 4731 */       nData.add(new MenuElement_HoverElement_Type_Text("+" + CFG.getPrecision2(DiplomacyManager.getRelationImprove(iCivB, iCivA), 100), CFG.FONT_BOLD_SMALL, DiplomacyManager.COLOR_GREEN));
/* 4732 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.relations, CFG.PADDING, 0));
/* 4733 */       nElements.add(new MenuElement_HoverElement(nData));
/* 4734 */       nData.clear();
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     }
/* 4744 */     else if (showDamagingRelations) {
/* 4745 */       nData.add(new MenuElement_HoverElement_Type_Empty());
/* 4746 */       nElements.add(new MenuElement_HoverElement(nData));
/* 4747 */       nData.clear();
/*      */       
/* 4749 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("AfterXDays", GameValues.diplomacy.DIPLOMACY_DAMAGE_RELATIONS_TIME) + ": ", CFG.FONT_REGULAR_SMALL, Colors.HOVER_LEFT2));
/* 4750 */       nElements.add(new MenuElement_HoverElement(nData));
/* 4751 */       nData.clear();
/*      */       
/* 4753 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Opinion") + ": ", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 4754 */       nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(DiplomacyManager.getRelationDamage(iCivB, iCivA), 100), CFG.FONT_BOLD_SMALL, Colors.HOVER_NEGATIVE));
/* 4755 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.relations, CFG.PADDING, 0));
/* 4756 */       nElements.add(new MenuElement_HoverElement(nData));
/* 4757 */       nData.clear();
/*      */     } 
/*      */     
/* 4760 */     nData.add(new MenuElement_HoverElement_Type_Line());
/* 4761 */     nElements.add(new MenuElement_HoverElement(nData, false));
/* 4762 */     nData.clear();
/*      */     
/* 4764 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Prestige") + ": ", CFG.FONT_REGULAR_SMALL));
/* 4765 */     nData.add(new MenuElement_HoverElement_Type_Text(CFG.getPrecision2((Game.getCiv(iCivB)).iCivRankScore, 1), CFG.FONT_BOLD_SMALL, Colors.HOVER_RIGHT));
/* 4766 */     nData.add(new MenuElement_HoverElement_Type_Image(CivilizationRanking.getCivilizationRanking_IMG_STAR_CIVID(iCivB), CFG.PADDING, 0));
/* 4767 */     nData.add(new MenuElement_HoverElement_Type_Flag(iCivB, CFG.PADDING, 0));
/* 4768 */     nElements.add(new MenuElement_HoverElement(nData, false));
/* 4769 */     nData.clear();
/*      */     
/* 4771 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Prestige") + ": ", CFG.FONT_REGULAR_SMALL));
/* 4772 */     nData.add(new MenuElement_HoverElement_Type_Text(CFG.getPrecision2((Game.getCiv(iCivA)).iCivRankScore, 1), CFG.FONT_BOLD_SMALL, Colors.HOVER_RIGHT));
/* 4773 */     nData.add(new MenuElement_HoverElement_Type_Image(CivilizationRanking.getCivilizationRanking_IMG_STAR_CIVID(iCivA), CFG.PADDING, 0));
/* 4774 */     nData.add(new MenuElement_HoverElement_Type_Flag(iCivA, CFG.PADDING, 0));
/* 4775 */     nElements.add(new MenuElement_HoverElement(nData, false));
/* 4776 */     nData.clear();
/*      */     
/* 4778 */     return new MenuElement_Hover(nElements);
/*      */   }
/*      */   
/*      */   public static MenuElement_Hover getHoverBetweenCivilizations(int iCivA, int iCivB, boolean showImprovingRelations, boolean showDamagingRelations) {
/* 4782 */     List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 4783 */     List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */ 
/*      */     
/* 4786 */     if (showImprovingRelations) {
/* 4787 */       nData.add(new MenuElement_HoverElement_Type_TextTitle_BG((Game.getCiv(iCivB)).diplomacy.isImprovingRelations(iCivA) ? Game.lang.get("StopImprovingRelations") : Game.lang.get("ImproveRelations"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 4788 */       nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.relationsUp, CFG.PADDING, 0));
/* 4789 */       nElements.add(new MenuElement_HoverElement(nData));
/* 4790 */       nData.clear();
/*      */       
/* 4792 */       if ((Game.getCiv(iCivA)).diplomacy.isRival(iCivB) || (Game.getCiv(iCivB)).diplomacy.isRival(iCivA)) {
/* 4793 */         nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("WeAreRivals"), CFG.FONT_BOLD_SMALL, Colors.HOVER_NEGATIVE));
/* 4794 */         nData.add(new MenuElement_HoverElement_Type_Image(Images.rivals, CFG.PADDING, 0));
/* 4795 */         nElements.add(new MenuElement_HoverElement(nData));
/* 4796 */         nData.clear();
/*      */       } else {
/*      */         
/* 4799 */         nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Cost") + ": ", CFG.FONT_REGULAR_SMALL, Colors.HOVER_LEFT));
/* 4800 */         nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("XPerMonth", "" + CFG.getPrecision2(GameValues.diplomacy.DIPLOMACY_IMPROVE_RELATIONS_COST_PER_MONTH, 100)), CFG.FONT_BOLD_SMALL, Colors.HOVER_NEGATIVE));
/* 4801 */         nData.add(new MenuElement_HoverElement_Type_Image(Images.diplomacy, CFG.PADDING, 0));
/* 4802 */         nElements.add(new MenuElement_HoverElement(nData));
/* 4803 */         nData.clear();
/*      */         
/* 4805 */         nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("AfterXDays", GameValues.diplomacy.DIPLOMACY_IMPROVE_RELATIONS_TIME) + ": ", CFG.FONT_REGULAR_SMALL, Colors.HOVER_LEFT2));
/* 4806 */         nElements.add(new MenuElement_HoverElement(nData));
/* 4807 */         nData.clear();
/*      */         
/* 4809 */         nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Opinion") + ": ", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 4810 */         nData.add(new MenuElement_HoverElement_Type_Text("+" + CFG.getPrecision2(DiplomacyManager.getRelationImprove(iCivB, iCivA), 100), CFG.FONT_BOLD_SMALL, DiplomacyManager.COLOR_GREEN));
/* 4811 */         nData.add(new MenuElement_HoverElement_Type_Image(Images.relations, CFG.PADDING, 0));
/* 4812 */         nElements.add(new MenuElement_HoverElement(nData));
/* 4813 */         nData.clear();
/*      */         
/* 4815 */         nData.add(new MenuElement_HoverElement_Type_Text(" = " + CFG.getPrecision2(GameValues.diplomacy.DIPLOMACY_IMPROVE_RELATIONS_VALUE, 100) + " + " + CFG.getPrecision2(GameValues.diplomacy.DIPLOMACY_IMPROVE_RELATIONS_VALUE_PRESTIGE, 100) + " * min(1, " + Game.lang.get("Prestige") + " ", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/* 4816 */         nData.add(new MenuElement_HoverElement_Type_Flag(iCivB, 0, 0));
/* 4817 */         nData.add(new MenuElement_HoverElement_Type_Text(" / " + Game.lang.get("Prestige") + " ", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/* 4818 */         nData.add(new MenuElement_HoverElement_Type_Flag(iCivA, 0, 0));
/* 4819 */         nData.add(new MenuElement_HoverElement_Type_Text(" )", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/* 4820 */         nElements.add(new MenuElement_HoverElement(nData, false));
/* 4821 */         nData.clear();
/*      */       }
/*      */     
/* 4824 */     } else if (showDamagingRelations) {
/* 4825 */       nData.add(new MenuElement_HoverElement_Type_TextTitle_BG((Game.getCiv(iCivB)).diplomacy.isDamagingRelations(iCivA) ? Game.lang.get("StopDamagingRelations") : Game.lang.get("DamageRelations"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 4826 */       nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.relationsDown, CFG.PADDING, 0));
/* 4827 */       nElements.add(new MenuElement_HoverElement(nData));
/* 4828 */       nData.clear();
/*      */       
/* 4830 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Cost") + ": ", CFG.FONT_REGULAR_SMALL, Colors.HOVER_LEFT));
/* 4831 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("XPerMonth", "" + CFG.getPrecision2(GameValues.diplomacy.DIPLOMACY_DAMAGE_RELATIONS_COST_PER_MONTH, 100)), CFG.FONT_BOLD_SMALL, Colors.HOVER_NEGATIVE));
/* 4832 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.diplomacy, CFG.PADDING, 0));
/* 4833 */       nElements.add(new MenuElement_HoverElement(nData));
/* 4834 */       nData.clear();
/*      */       
/* 4836 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("AfterXDays", GameValues.diplomacy.DIPLOMACY_DAMAGE_RELATIONS_TIME) + ": ", CFG.FONT_REGULAR_SMALL, Colors.HOVER_LEFT2));
/* 4837 */       nElements.add(new MenuElement_HoverElement(nData));
/* 4838 */       nData.clear();
/*      */       
/* 4840 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Opinion") + ": ", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 4841 */       nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(DiplomacyManager.getRelationDamage(iCivB, iCivA), 100), CFG.FONT_BOLD_SMALL, Colors.HOVER_NEGATIVE));
/* 4842 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.relations, CFG.PADDING, 0));
/* 4843 */       nElements.add(new MenuElement_HoverElement(nData));
/* 4844 */       nData.clear();
/*      */     } 
/*      */     
/* 4847 */     if (showImprovingRelations || showDamagingRelations) {
/* 4848 */       nData.add(new MenuElement_HoverElement_Type_Line());
/* 4849 */       nElements.add(new MenuElement_HoverElement(nData));
/* 4850 */       nData.clear();
/*      */     } 
/*      */     
/* 4853 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Opinion") + ": ", (((Game.getCiv(iCivA)).diplomacy.getRelation(iCivB) > 0.0F) ? "+" : "") + CFG.getPrecision2((Game.getCiv(iCivA)).diplomacy.getRelation(iCivB), 10), Images.relations, CFG.FONT_BOLD, CFG.FONT_BOLD, Colors.HOVER_LEFT, DiplomacyManager.getOpinion_Color((int)(Game.getCiv(iCivA)).diplomacy.getRelation(iCivB))));
/* 4854 */     nElements.add(new MenuElement_HoverElement(nData));
/* 4855 */     nData.clear();
/*      */     
/* 4857 */     nData.add(new MenuElement_HoverElement_Type_Empty());
/* 4858 */     nElements.add(new MenuElement_HoverElement(nData, false));
/* 4859 */     nData.clear();
/*      */     
/* 4861 */     nData.add(new MenuElement_HoverElement_Type_FlagTitle(iCivA, 0, CFG.PADDING));
/* 4862 */     nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("AttitudeTowards"), CFG.FONT_REGULAR));
/* 4863 */     nData.add(new MenuElement_HoverElement_Type_FlagTitle(iCivB, CFG.PADDING, CFG.PADDING));
/* 4864 */     nData.add(new MenuElement_HoverElement_Type_TextTitle(DiplomacyManager.getOpinion_String((int)(Game.getCiv(iCivA)).diplomacy.getRelation(iCivB)) + "", CFG.FONT_REGULAR, DiplomacyManager.getOpinion_Color((int)(Game.getCiv(iCivA)).diplomacy.getRelation(iCivB))));
/* 4865 */     nElements.add(new MenuElement_HoverElement(nData, false));
/* 4866 */     nData.clear();
/*      */     
/* 4868 */     nData.add(new MenuElement_HoverElement_Type_Line());
/* 4869 */     nElements.add(new MenuElement_HoverElement(nData, false));
/* 4870 */     nData.clear();
/*      */     
/* 4872 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Prestige") + ": ", CFG.FONT_REGULAR_SMALL));
/* 4873 */     nData.add(new MenuElement_HoverElement_Type_Text(CFG.getPrecision2((Game.getCiv(iCivB)).iCivRankScore, 1), CFG.FONT_BOLD_SMALL, Colors.HOVER_RIGHT));
/* 4874 */     nData.add(new MenuElement_HoverElement_Type_Image(CivilizationRanking.getCivilizationRanking_IMG_STAR_CIVID(iCivB), CFG.PADDING, 0));
/* 4875 */     nData.add(new MenuElement_HoverElement_Type_Flag(iCivB, CFG.PADDING, 0));
/* 4876 */     nElements.add(new MenuElement_HoverElement(nData, false));
/* 4877 */     nData.clear();
/*      */     
/* 4879 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Prestige") + ": ", CFG.FONT_REGULAR_SMALL));
/* 4880 */     nData.add(new MenuElement_HoverElement_Type_Text(CFG.getPrecision2((Game.getCiv(iCivA)).iCivRankScore, 1), CFG.FONT_BOLD_SMALL, Colors.HOVER_RIGHT));
/* 4881 */     nData.add(new MenuElement_HoverElement_Type_Image(CivilizationRanking.getCivilizationRanking_IMG_STAR_CIVID(iCivA), CFG.PADDING, 0));
/* 4882 */     nData.add(new MenuElement_HoverElement_Type_Flag(iCivA, CFG.PADDING, 0));
/* 4883 */     nElements.add(new MenuElement_HoverElement(nData, false));
/* 4884 */     nData.clear();
/*      */     
/* 4886 */     return new MenuElement_Hover(nElements);
/*      */   }
/*      */   
/*      */   public static MenuElement_Hover getHoverInsult(int iCivFrom, int iCivB) {
/* 4890 */     List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 4891 */     List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */ 
/*      */     
/* 4894 */     nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("SendAnInsult"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 4895 */     nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.insult, CFG.PADDING, 0));
/* 4896 */     nElements.add(new MenuElement_HoverElement(nData));
/* 4897 */     nData.clear();
/*      */ 
/*      */     
/* 4900 */     nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Opinion") + ": ", CFG.FONT_REGULAR_SMALL));
/* 4901 */     nData.add(new MenuElement_HoverElement_Type_TextTitle(CFG.getPrecision2(GameValues.diplomacy.DIPLOMACY_SEND_AN_INSULT_DAMAGE, 100), CFG.FONT_BOLD_SMALL, Colors.HOVER_NEGATIVE));
/* 4902 */     nData.add(new MenuElement_HoverElement_Type_ImageTitle(Images.relations, CFG.PADDING, 0));
/* 4903 */     nElements.add(new MenuElement_HoverElement(nData));
/* 4904 */     nData.clear();
/*      */     
/* 4906 */     nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Legacy") + ": ", CFG.FONT_REGULAR_SMALL));
/* 4907 */     nData.add(new MenuElement_HoverElement_Type_TextTitle(CFG.getPrecision2(GameValues.diplomacy.DIPLOMACY_SEND_AN_INSULT_COST_LEGACY, 100), CFG.FONT_BOLD_SMALL, Colors.HOVER_NEGATIVE));
/* 4908 */     nData.add(new MenuElement_HoverElement_Type_ImageTitle(Images.legacy, CFG.PADDING, 0));
/* 4909 */     nElements.add(new MenuElement_HoverElement(nData));
/* 4910 */     nData.clear();
/*      */     
/* 4912 */     nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("DiplomacyPoints") + ": ", CFG.FONT_REGULAR_SMALL));
/* 4913 */     nData.add(new MenuElement_HoverElement_Type_TextTitle("-" + CFG.getPrecision2(GameValues.diplomacy.DIPLOMACY_SEND_INSULT_COST, 100), CFG.FONT_BOLD_SMALL, Colors.HOVER_NEGATIVE));
/* 4914 */     nData.add(new MenuElement_HoverElement_Type_ImageTitle(Images.diplomacy, CFG.PADDING, 0));
/* 4915 */     nElements.add(new MenuElement_HoverElement(nData));
/* 4916 */     nData.clear();
/*      */     
/* 4918 */     nData.add(new MenuElement_HoverElement_Type_Line());
/* 4919 */     nElements.add(new MenuElement_HoverElement(nData));
/* 4920 */     nData.clear();
/*      */     
/* 4922 */     nData.add(new MenuElement_HoverElement_Type_FlagTitle(iCivB, 0, CFG.PADDING));
/* 4923 */     nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("AttitudeTowards"), CFG.FONT_BOLD));
/* 4924 */     nData.add(new MenuElement_HoverElement_Type_FlagTitle(iCivFrom, CFG.PADDING, CFG.PADDING));
/* 4925 */     nData.add(new MenuElement_HoverElement_Type_TextTitle(DiplomacyManager.getOpinion_String((int)(Game.getCiv(iCivB)).diplomacy.getRelation(iCivFrom)) + "", CFG.FONT_BOLD, DiplomacyManager.getOpinion_Color((int)(Game.getCiv(iCivB)).diplomacy.getRelation(iCivFrom))));
/* 4926 */     nElements.add(new MenuElement_HoverElement(nData, false));
/* 4927 */     nData.clear();
/*      */ 
/*      */     
/* 4930 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Opinion") + ": ", (((Game.getCiv(iCivB)).diplomacy.getRelation(iCivFrom) > 0.0F) ? "+" : "") + CFG.getPrecision2((Game.getCiv(iCivB)).diplomacy.getRelation(iCivFrom), 10), Images.relations, CFG.FONT_BOLD, CFG.FONT_BOLD, Colors.HOVER_LEFT, DiplomacyManager.getOpinion_Color((int)(Game.getCiv(iCivB)).diplomacy.getRelation(iCivFrom))));
/* 4931 */     nElements.add(new MenuElement_HoverElement(nData));
/* 4932 */     nData.clear();
/*      */ 
/*      */     
/* 4935 */     return new MenuElement_Hover(nElements);
/*      */   }
/*      */   
/*      */   public static final void rebuildMenu() {
/* 4939 */     iRebuildToCivID = iActiveCivID;
/* 4940 */     Game.menuManager.rebuildInGame_Civ_SavePos();
/* 4941 */     lTime = 0L;
/* 4942 */     lTime2 = 0L;
/*      */   }
/*      */   
/*      */   public static int getRankPopulation(int civID) {
/* 4946 */     int out = 1;
/* 4947 */     long num = Game.getCiv(civID).getPopulationTotal();
/*      */     int i;
/* 4949 */     for (i = 1; i < civID; i++) {
/* 4950 */       if (Game.getCiv(i).getPopulationTotal() > num) {
/* 4951 */         out++;
/*      */       }
/*      */     } 
/*      */     
/* 4955 */     for (i = civID + 1; i < Game.getCivsSize(); i++) {
/* 4956 */       if (Game.getCiv(i).getPopulationTotal() > num) {
/* 4957 */         out++;
/*      */       }
/*      */     } 
/*      */     
/* 4961 */     return out;
/*      */   }
/*      */   
/*      */   public int getRankEconomy(int civID) {
/* 4965 */     int out = 1;
/* 4966 */     float num = Game.getCiv(civID).getEconomyTotal();
/*      */     int i;
/* 4968 */     for (i = 1; i < civID; i++) {
/* 4969 */       if (Game.getCiv(i).getEconomyTotal() > num) {
/* 4970 */         out++;
/*      */       }
/*      */     } 
/*      */     
/* 4974 */     for (i = civID + 1; i < Game.getCivsSize(); i++) {
/* 4975 */       if (Game.getCiv(i).getEconomyTotal() > num) {
/* 4976 */         out++;
/*      */       }
/*      */     } 
/*      */     
/* 4980 */     return out;
/*      */   }
/*      */   
/*      */   public int getRankProvinces(int civID) {
/* 4984 */     int out = 1;
/* 4985 */     int num = Game.getCiv(civID).getNumOfProvinces();
/*      */     int i;
/* 4987 */     for (i = 1; i < civID; i++) {
/* 4988 */       if (Game.getCiv(i).getNumOfProvinces() > num) {
/* 4989 */         out++;
/*      */       }
/*      */     } 
/*      */     
/* 4993 */     for (i = civID + 1; i < Game.getCivsSize(); i++) {
/* 4994 */       if (Game.getCiv(i).getNumOfProvinces() > num) {
/* 4995 */         out++;
/*      */       }
/*      */     } 
/*      */     
/* 4999 */     return out;
/*      */   }
/*      */   
/*      */   public static int getRankCivsWithProvinces(int civID) {
/* 5003 */     int out = 0;
/*      */     
/* 5005 */     for (int i = 1; i < Game.getCivsSize(); i++) {
/* 5006 */       if (Game.getCiv(i).getNumOfProvinces() > 0) {
/* 5007 */         out++;
/*      */       }
/*      */     } 
/*      */     
/* 5011 */     return out;
/*      */   }
/*      */   
/*      */   public static MenuElement_Hover getHover_AggressiveExpansion(int civID, boolean addTitle) {
/* 5015 */     List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 5016 */     List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */     
/* 5018 */     if (addTitle) {
/* 5019 */       nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("Civilizations") + ": " + Game.lang.get("AggressiveExpansion"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 5020 */       nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.aggressiveExpansion, CFG.PADDING, 0));
/* 5021 */       nElements.add(new MenuElement_HoverElement(nData));
/* 5022 */       nData.clear();
/*      */     } 
/*      */     
/* 5025 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("AggressiveExpansion") + ": ", CFG.getPrecision2(Game.getCiv(civID).getAggressiveExpansion(), 100), Images.aggressiveExpansion, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 5026 */     nElements.add(new MenuElement_HoverElement(nData));
/* 5027 */     nData.clear();
/*      */     
/* 5029 */     nData.add(new MenuElement_HoverElement_Type_Line());
/* 5030 */     nElements.add(new MenuElement_HoverElement(nData));
/* 5031 */     nData.clear();
/*      */     
/* 5033 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("XDays", GameValues.aggressiveExpansion.GAME_UPDATE_AE_DECAY_TURNS) + ": ", "-" + CFG.getPrecision2(GameValues.aggressiveExpansion.AE_DECAY_PER_TICK, 100), Images.aggressiveExpansion, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 5034 */     nElements.add(new MenuElement_HoverElement(nData));
/* 5035 */     nData.clear();
/*      */ 
/*      */     
/* 5038 */     nData.add(new MenuElement_HoverElement_Type_Line());
/* 5039 */     nElements.add(new MenuElement_HoverElement(nData));
/* 5040 */     nData.clear();
/*      */     
/* 5042 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("AggressiveExpansion") + " > " + CFG.getPrecision2(GameValues.aggressiveExpansion.START_COALITION_IF_AE_OVER, 10) + " = ", Game.lang.get("Coalition"), Images.alliance, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_NEGATIVE));
/* 5043 */     nElements.add(new MenuElement_HoverElement(nData));
/* 5044 */     nData.clear();
/*      */     
/* 5046 */     return new MenuElement_Hover(nElements);
/*      */   }
/*      */   
/*      */   public static MenuElement_Hover getHover_WarWeariness(int civID, boolean addTitle) {
/* 5050 */     List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 5051 */     List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */     
/* 5053 */     if (addTitle) {
/* 5054 */       nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("Civilizations") + ": " + Game.lang.get("WarWeariness"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 5055 */       nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.weariness, CFG.PADDING, 0));
/* 5056 */       nElements.add(new MenuElement_HoverElement(nData));
/* 5057 */       nData.clear();
/*      */     } 
/*      */     
/* 5060 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("WarWeariness") + ": ", CFG.getPrecision2(Game.getCiv(civID).getWarWeariness(), 100) + "%", Images.weariness, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 5061 */     nElements.add(new MenuElement_HoverElement(nData));
/* 5062 */     nData.clear();
/*      */     
/* 5064 */     nData.add(new MenuElement_HoverElement_Type_Line());
/* 5065 */     nElements.add(new MenuElement_HoverElement(nData));
/* 5066 */     nData.clear();
/*      */     
/* 5068 */     float value = Game.getCiv(civID).getWarWeariness() * GameValues.warWeariness.WW_LEGACY_PER_POINT * 100.0F;
/*      */     
/* 5070 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Legacy") + ": ", ((value > 0.0F) ? "+" : "") + CFG.getPrecision2(value, 10) + "%", Images.legacy, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, (value == 0.0F) ? Colors.HOVER_NEUTRAL : ((value > 0.0F) ? Colors.HOVER_POSITIVE : Colors.HOVER_NEGATIVE)));
/* 5071 */     nElements.add(new MenuElement_HoverElement(nData));
/* 5072 */     nData.clear();
/*      */     
/* 5074 */     value = Game.getCiv(civID).getWarWeariness() * GameValues.warWeariness.WW_GOODS_PRODUCTION_PER_POINT * 100.0F;
/*      */     
/* 5076 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("ProducedGoods") + ": ", ((value > 0.0F) ? "+" : "") + CFG.getPrecision2(value, 10) + "%", Images.goods, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, (value == 0.0F) ? Colors.HOVER_NEUTRAL : ((value > 0.0F) ? Colors.HOVER_POSITIVE : Colors.HOVER_NEGATIVE)));
/* 5077 */     nElements.add(new MenuElement_HoverElement(nData));
/* 5078 */     nData.clear();
/*      */     
/* 5080 */     value = Game.getCiv(civID).getWarWeariness() * GameValues.warWeariness.WW_CORE_COST_PER_POINT * 100.0F;
/*      */     
/* 5082 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("CoreConstruction") + ": ", ((value > 0.0F) ? "+" : "") + CFG.getPrecision2(value, 10) + "%", Images.core, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, (value == 0.0F) ? Colors.HOVER_NEUTRAL : ((value < 0.0F) ? Colors.HOVER_POSITIVE : Colors.HOVER_NEGATIVE)));
/* 5083 */     nElements.add(new MenuElement_HoverElement(nData));
/* 5084 */     nData.clear();
/*      */     
/* 5086 */     value = Game.getCiv(civID).getWarWeariness() * GameValues.warWeariness.WW_CONVERSION_COST_PER_POINT * 100.0F;
/*      */     
/* 5088 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("ReligionConversionCost") + ": ", ((value > 0.0F) ? "+" : "") + CFG.getPrecision2(value, 10) + "%", Images.religion, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, (value == 0.0F) ? Colors.HOVER_NEUTRAL : ((value < 0.0F) ? Colors.HOVER_POSITIVE : Colors.HOVER_NEGATIVE)));
/* 5089 */     nElements.add(new MenuElement_HoverElement(nData));
/* 5090 */     nData.clear();
/*      */     
/* 5092 */     value = Game.getCiv(civID).getWarWeariness() * GameValues.warWeariness.WW_RECRUITMENT_TIME_PER_POINT * 100.0F;
/*      */     
/* 5094 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("RecruitmentTime") + ": ", ((value > 0.0F) ? "+" : "") + CFG.getPrecision2(value, 10) + "%", Game_Calendar.IMG_MANPOWER_TIME, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, (value == 0.0F) ? Colors.HOVER_NEUTRAL : ((value < 0.0F) ? Colors.HOVER_POSITIVE : Colors.HOVER_NEGATIVE)));
/* 5095 */     nElements.add(new MenuElement_HoverElement(nData));
/* 5096 */     nData.clear();
/*      */     
/* 5098 */     value = Game.getCiv(civID).getWarWeariness() * GameValues.warWeariness.WW_ARMY_MOVEMENT_SPEED_PER_POINT * 100.0F;
/*      */     
/* 5100 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("ArmyMovementSpeed") + ": ", ((value > 0.0F) ? "+" : "") + CFG.getPrecision2(value, 10) + "%", Images.movementSpeed, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, (value == 0.0F) ? Colors.HOVER_NEUTRAL : ((value < 0.0F) ? Colors.HOVER_POSITIVE : Colors.HOVER_NEGATIVE)));
/* 5101 */     nElements.add(new MenuElement_HoverElement(nData));
/* 5102 */     nData.clear();
/*      */     
/* 5104 */     value = Game.getCiv(civID).getWarWeariness() * GameValues.warWeariness.WW_SIEGE_EFFECTIVENESS_PER_POINT * 100.0F;
/*      */     
/* 5106 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("SiegeEffectiveness") + ": ", ((value > 0.0F) ? "+" : "") + CFG.getPrecision2(value, 10) + "%", Images.siege, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, (value == 0.0F) ? Colors.HOVER_NEUTRAL : ((value > 0.0F) ? Colors.HOVER_POSITIVE : Colors.HOVER_NEGATIVE)));
/* 5107 */     nElements.add(new MenuElement_HoverElement(nData));
/* 5108 */     nData.clear();
/*      */     
/* 5110 */     value = Game.getCiv(civID).getWarWeariness() * GameValues.warWeariness.WW_UNREST_PER_POINT;
/*      */     
/* 5112 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Unrest") + ": ", ((value > 0.0F) ? "+" : "") + Game.lang.get("XPerMonth", CFG.getPrecision2(value, 100)), Images.revolutionRisk, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, (value == 0.0F) ? Colors.HOVER_NEUTRAL : ((value < 0.0F) ? Colors.HOVER_POSITIVE : Colors.HOVER_NEGATIVE)));
/* 5113 */     nElements.add(new MenuElement_HoverElement(nData));
/* 5114 */     nData.clear();
/*      */     
/* 5116 */     value = Game.getCiv(civID).getWarWeariness() * GameValues.warWeariness.WW_UNREST_NON_CORE_PER_POINT;
/*      */     
/* 5118 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Unrest") + ": " + Game.lang.get("NonCoreProvince") + ": ", ((value > 0.0F) ? "+" : "") + Game.lang.get("XPerMonth", CFG.getPrecision2(value, 100)), Images.revolutionRisk, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, (value == 0.0F) ? Colors.HOVER_NEUTRAL : ((value < 0.0F) ? Colors.HOVER_POSITIVE : Colors.HOVER_NEGATIVE)));
/* 5119 */     nElements.add(new MenuElement_HoverElement(nData));
/* 5120 */     nData.clear();
/*      */     
/* 5122 */     value = Game.getCiv(civID).getWarWeariness() * GameValues.warWeariness.WW_UNREST_DIFFERENT_RELIGION_PER_POINT;
/*      */     
/* 5124 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Unrest") + ": " + Game.lang.get("DifferentReligion") + ": ", ((value > 0.0F) ? "+" : "") + Game.lang.get("XPerMonth", CFG.getPrecision2(value, 100)), Images.revolutionRisk, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, (value == 0.0F) ? Colors.HOVER_NEUTRAL : ((value < 0.0F) ? Colors.HOVER_POSITIVE : Colors.HOVER_NEGATIVE)));
/* 5125 */     nElements.add(new MenuElement_HoverElement(nData));
/* 5126 */     nData.clear();
/*      */     
/* 5128 */     nData.add(new MenuElement_HoverElement_Type_Line());
/* 5129 */     nElements.add(new MenuElement_HoverElement(nData, false));
/* 5130 */     nData.clear();
/*      */     
/* 5132 */     nData.add(new MenuElement_HoverElement_Type_Text_Desc(Game.lang.get("WarWearinessH1"), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 5133 */     nElements.add(new MenuElement_HoverElement(nData, false));
/* 5134 */     nData.clear();
/*      */     
/* 5136 */     nData.add(new MenuElement_HoverElement_Type_Line());
/* 5137 */     nElements.add(new MenuElement_HoverElement(nData, false));
/* 5138 */     nData.clear();
/*      */     
/* 5140 */     nData.add(new MenuElement_HoverElement_Type_Text_Desc(Game.lang.get("WarWearinessH2"), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 5141 */     nElements.add(new MenuElement_HoverElement(nData, false));
/* 5142 */     nData.clear();
/*      */     
/* 5144 */     return new MenuElement_Hover(nElements);
/*      */   }
/*      */   
/*      */   public static MenuElement_Hover getHover_CivStability(int civID) {
/* 5148 */     List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 5149 */     List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */     
/* 5151 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("CivilizationStability") + ": ", CFG.getPrecision2((1.0F - (Game.getCiv(civID)).civStability_LostFrom100) * 100.0F, 100) + "%", Images.civStability, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 5152 */     nElements.add(new MenuElement_HoverElement(nData));
/* 5153 */     nData.clear();
/*      */     
/* 5155 */     nData.add(new MenuElement_HoverElement_Type_Line());
/* 5156 */     nElements.add(new MenuElement_HoverElement(nData));
/* 5157 */     nData.clear();
/*      */ 
/*      */     
/* 5160 */     float value = (Game.getCiv(civID)).civStability_LostFrom100 * GameValues.civStability.CS_UNREST_PER_POINT;
/*      */     
/* 5162 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Unrest") + ": ", ((value > 0.0F) ? "+" : "") + Game.lang.get("XPerMonth", CFG.getPrecision2(value, 100)), Images.revolutionRisk, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, (value == 0.0F) ? Colors.HOVER_NEUTRAL : ((value < 0.0F) ? Colors.HOVER_POSITIVE : Colors.HOVER_NEGATIVE)));
/* 5163 */     nElements.add(new MenuElement_HoverElement(nData));
/* 5164 */     nData.clear();
/*      */     
/* 5166 */     value = (Game.getCiv(civID)).civStability_LostFrom100 * GameValues.civStability.CS_UNREST_NON_CORE_PER_POINT;
/*      */     
/* 5168 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Unrest") + ": " + Game.lang.get("NonCoreProvince") + ": ", ((value > 0.0F) ? "+" : "") + Game.lang.get("XPerMonth", CFG.getPrecision2(value, 100)), Images.revolutionRisk, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, (value == 0.0F) ? Colors.HOVER_NEUTRAL : ((value < 0.0F) ? Colors.HOVER_POSITIVE : Colors.HOVER_NEGATIVE)));
/* 5169 */     nElements.add(new MenuElement_HoverElement(nData));
/* 5170 */     nData.clear();
/*      */     
/* 5172 */     value = (Game.getCiv(civID)).civStability_LostFrom100 * GameValues.civStability.CS_UNREST_DIFFERENT_RELIGION_PER_POINT;
/*      */     
/* 5174 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Unrest") + ": " + Game.lang.get("DifferentReligion") + ": ", ((value > 0.0F) ? "+" : "") + Game.lang.get("XPerMonth", CFG.getPrecision2(value, 100)), Images.revolutionRisk, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, (value == 0.0F) ? Colors.HOVER_NEUTRAL : ((value < 0.0F) ? Colors.HOVER_POSITIVE : Colors.HOVER_NEGATIVE)));
/* 5175 */     nElements.add(new MenuElement_HoverElement(nData));
/* 5176 */     nData.clear();
/*      */     
/* 5178 */     value = (Game.getCiv(civID)).civStability_LostFrom100 * GameValues.civStability.CS_ARMY_MORALE_RECOVERY_PER_POINT * 100.0F;
/*      */     
/* 5180 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("ArmyMoraleRecovery") + ": ", ((value > 0.0F) ? "+" : "") + CFG.getPrecision2(value, 10) + "%", Images.morale, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, (value == 0.0F) ? Colors.HOVER_NEUTRAL : ((value > 0.0F) ? Colors.HOVER_POSITIVE : Colors.HOVER_NEGATIVE)));
/* 5181 */     nElements.add(new MenuElement_HoverElement(nData));
/* 5182 */     nData.clear();
/*      */ 
/*      */     
/* 5185 */     nData.add(new MenuElement_HoverElement_Type_Line());
/* 5186 */     nElements.add(new MenuElement_HoverElement(nData, false));
/* 5187 */     nData.clear();
/*      */     
/* 5189 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Provinces") + ": ", "" + (Game.getCiv(civID).getNumOfProvinces() - Game.getCiv(civID).civStability_NumOfProvinces()) + " / " + Game.getCiv(civID).getNumOfProvinces(), Images.provinces, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_RIGHT));
/* 5190 */     nElements.add(new MenuElement_HoverElement(nData, false));
/* 5191 */     nData.clear();
/*      */     
/* 5193 */     nData.add(new MenuElement_HoverElement_Type_Line());
/* 5194 */     nElements.add(new MenuElement_HoverElement(nData, false));
/* 5195 */     nData.clear();
/*      */     
/* 5197 */     nData.add(new MenuElement_HoverElement_Type_Text_Desc(Game.lang.get("CivilizationStabilityReflectsThePercentageOfYourProvincesWithLegitimateClaimsComparedToThoseWithoutAndTakesIntoAccountYourReligiousUnity"), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 5198 */     nElements.add(new MenuElement_HoverElement(nData, false));
/* 5199 */     nData.clear();
/*      */ 
/*      */     
/* 5202 */     return new MenuElement_Hover(nElements);
/*      */   }
/*      */   
/*      */   public static void updateMaxIconH() {
/* 5206 */     if (iMaxH_DiplomacyIcon == 0) {
/* 5207 */       iMaxH_DiplomacyIcon = Math.max(iMaxH_DiplomacyIcon, ImageManager.getImage(Images.alliance).getHeight());
/* 5208 */       iMaxH_DiplomacyIcon = Math.max(iMaxH_DiplomacyIcon, ImageManager.getImage(Images.rivals).getHeight());
/*      */       
/* 5210 */       iMaxH_DiplomacyIcon = Math.max(iMaxH_DiplomacyIcon, ImageManager.getImage(Images.war).getHeight());
/* 5211 */       iMaxH_DiplomacyIcon = Math.max(iMaxH_DiplomacyIcon, ImageManager.getImage(Images.relationsUp).getHeight());
/* 5212 */       iMaxH_DiplomacyIcon = Math.max(iMaxH_DiplomacyIcon, ImageManager.getImage(Images.relationsDown).getHeight());
/* 5213 */       iMaxH_DiplomacyIcon = Math.max(iMaxH_DiplomacyIcon, ImageManager.getImage(Images.militaryAccess).getHeight());
/* 5214 */       iMaxH_DiplomacyIcon = Math.max(iMaxH_DiplomacyIcon, ImageManager.getImage(Images.defensivePact).getHeight());
/* 5215 */       iMaxH_DiplomacyIcon = Math.max(iMaxH_DiplomacyIcon, ImageManager.getImage(Images.alliance).getHeight());
/* 5216 */       iMaxH_DiplomacyIcon = Math.max(iMaxH_DiplomacyIcon, ImageManager.getImage(Images.nonAggression).getHeight());
/* 5217 */       iMaxH_DiplomacyIcon = Math.max(iMaxH_DiplomacyIcon, ImageManager.getImage(Images.vassal).getHeight());
/* 5218 */       iMaxH_DiplomacyIcon = Math.max(iMaxH_DiplomacyIcon, ImageManager.getImage(Images.militaryAccess).getHeight());
/* 5219 */       iMaxH_DiplomacyIcon = Math.max(iMaxH_DiplomacyIcon, ImageManager.getImage(Images.militaryAccess2).getHeight());
/* 5220 */       iMaxH_DiplomacyIcon = Math.max(iMaxH_DiplomacyIcon, ImageManager.getImage(Images.gift).getHeight());
/* 5221 */       iMaxH_DiplomacyIcon = Math.max(iMaxH_DiplomacyIcon, ImageManager.getImage(Images.guaranteeIndependence).getHeight());
/* 5222 */       iMaxH_DiplomacyIcon = Math.max(iMaxH_DiplomacyIcon, ImageManager.getImage(Images.spy).getHeight());
/*      */     } 
/*      */   }
/*      */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi.jar!\aoc\kingdoms\lukasz\menusInGame\Civ\InGame_Civ.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */