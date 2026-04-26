/*     */ package aoc.kingdoms.lukasz.menusInGame.Diplomacy;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.jakowski.SoundsManager;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.SteamMultiManager;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.SteamAchievementsManager;
/*     */ import aoc.kingdoms.lukasz.map.RulersManager;
/*     */ import aoc.kingdoms.lukasz.map.civilization.CivilizationRanking;
/*     */ import aoc.kingdoms.lukasz.map.diplomacy.Diplomacy;
/*     */ import aoc.kingdoms.lukasz.map.diplomacy.DiplomacyManager;
/*     */ import aoc.kingdoms.lukasz.map.province.ProvinceBorderManager;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitle;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitleIMG;
/*     */ import aoc.kingdoms.lukasz.menu_element.Empty;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonFlag_Diplomacy;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonGame;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonGame_ImageSparks;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonRuler_Diplomacy;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonStatsRectIMG_Bonuses;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonStatsRectIMG_Diplomacy;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonStatsRectIMG_Diplomacy_Flip;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Button_TextBonus;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_FlagCiv_Title;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Line;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text_Desc;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.TextBonus;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.TextIcon_Diplomacy;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_Desc;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG_ID_FlagCiv;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG_ID_FlagCiv_GreenRed;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_Static_ID;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_Title_v2Center;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Civ.InGame_Civ;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Court.InGame_CourtOptions2;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Info.InGame_Info;
/*     */ import aoc.kingdoms.lukasz.textures.Image;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class InGame_DeclareWar
/*     */   extends Menu
/*     */ {
/*     */   public static final int ANIMATION_TIME = 60;
/*  66 */   public static long lTime = 0L;
/*     */   
/*  68 */   public static int iCivID = 0;
/*     */   
/*  70 */   public static List<Integer> callToWar = new ArrayList<>();
/*     */   
/*     */   public InGame_DeclareWar(int nCivID) {
/*  73 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  75 */     callToWar.clear();
/*     */     
/*  77 */     int paddingLeft = CFG.PADDING + Images.boxTitleBORDERWIDTH;
/*  78 */     int titleHeight = ImageManager.getImage(Images.title600).getHeight();
/*     */     
/*  80 */     int menuWidth = ImageManager.getImage(Images.insideTop600).getWidth();
/*     */     
/*  82 */     int menuX = InGame_CourtOptions2.getOtherMenuPosX_2();
/*  83 */     int menuY = ImageManager.getImage(Images.flagBG).getHeight() + Renderer.boxBGExtraY + CFG.PADDING + ImageManager.getImage(Images.title1Red).getHeight();
/*     */     
/*  85 */     int buttonYPadding = CFG.PADDING * 2;
/*  86 */     int buttonY = CFG.PADDING;
/*  87 */     int buttonX = paddingLeft;
/*     */     
/*  89 */     iCivID = nCivID;
/*     */     
/*  91 */     int maxWidth = ImageManager.getImage(Images.warBig).getWidth() + CFG.PADDING * 4;
/*     */     
/*  93 */     int tempTitlePaddingY = CFG.PADDING;
/*  94 */     int tempTitleH = ImageManager.getImage(Images.flagDiplomacyOver).getHeight() + tempTitlePaddingY * 2;
/*  95 */     int tempTextW = menuWidth / 2 - paddingLeft - CFG.PADDING * 2 - maxWidth / 2 - ImageManager.getImage(Images.flagDiplomacyOver).getWidth();
/*     */     
/*  97 */     menuElements.add(new ButtonFlag_Diplomacy(Game.player.iCivID, menuWidth / 2 - maxWidth / 2 - CFG.PADDING * 2 - ImageManager.getImage(Images.flagDiplomacyOver).getWidth(), buttonY + tempTitlePaddingY, true));
/*  98 */     menuElements.add(new ButtonFlag_Diplomacy(iCivID, menuWidth / 2 + maxWidth / 2 + CFG.PADDING * 2, buttonY + tempTitlePaddingY, true));
/*     */     
/* 100 */     menuElements.add(new Text_Static_ID(iCivID, Game.getCiv(iCivID).getCivName(), CFG.FONT_REGULAR, -1, menuWidth / 2 + maxWidth / 2 + CFG.PADDING * 2 + ImageManager.getImage(Images.flagDiplomacyOver).getWidth(), buttonY, tempTextW, tempTitleH));
/* 101 */     menuElements.add(new Text_Static_ID(Game.player.iCivID, Game.getCiv(Game.player.iCivID).getCivName(), CFG.FONT_REGULAR, -1, paddingLeft, buttonY, tempTextW, tempTitleH));
/*     */     
/* 103 */     menuElements.add(new TextIcon_Diplomacy(Images.warBig, paddingLeft, buttonY, menuWidth - paddingLeft * 2, tempTitleH, maxWidth));
/* 104 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/* 106 */     int statsX = paddingLeft + ButtonRuler_Diplomacy.getButtonWidth() + CFG.PADDING;
/* 107 */     int statsW = menuWidth / 2 - statsX - CFG.PADDING / 2;
/* 108 */     int statsH = (ButtonRuler_Diplomacy.getButtonHeight() - CFG.PADDING * 2) / 3;
/*     */     
/* 110 */     int maxIconW = ImageManager.getImage(Game_Calendar.IMG_MANPOWER).getWidth() + CFG.PADDING * 2;
/*     */     
/* 112 */     menuElements.add(new ButtonStatsRectIMG_Diplomacy("" + CFG.getShortNumber((Game.getCiv(Game.player.iCivID)).iRegimentsLimit), Images.regimentsLimit, statsX, buttonY, statsW, statsH, maxIconW, 0)
/*     */         {
/*     */           public void buildElementHover() {
/* 115 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 116 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 118 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("RegimentsLimit") + ": ", CFG.FONT_BOLD));
/* 119 */             nData.add(new MenuElement_HoverElement_Type_TextTitle("" + CFG.getShortNumber((Game.getCiv(Game.player.iCivID)).iRegimentsLimit), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 120 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle(Images.regimentsLimit, CFG.PADDING, 0));
/* 121 */             nElements.add(new MenuElement_HoverElement(nData));
/* 122 */             nData.clear();
/*     */             
/* 124 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 127 */     menuElements.add(new ButtonStatsRectIMG_Diplomacy("" + Game.getCiv(Game.player.iCivID).getResearchedTechnologies(), Game_Calendar.IMG_TECHNOLOGY, statsX, buttonY + CFG.PADDING + statsH, statsW, statsH, maxIconW, 0)
/*     */         {
/*     */           public void buildElementHover() {
/* 130 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 131 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 133 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("UnlockedTechnologies") + ": ", CFG.FONT_BOLD));
/* 134 */             nData.add(new MenuElement_HoverElement_Type_TextTitle("" + Game.getCiv(Game.player.iCivID).getResearchedTechnologies(), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 135 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle(Game_Calendar.IMG_TECHNOLOGY, CFG.PADDING, 0));
/* 136 */             nElements.add(new MenuElement_HoverElement(nData));
/* 137 */             nData.clear();
/*     */             
/* 139 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 142 */     menuElements.add(new ButtonStatsRectIMG_Diplomacy("" + Game.getCiv(Game.player.iCivID).getNumOfProvinces(), Images.provinces, statsX, buttonY + (CFG.PADDING + statsH) * 2, statsW, statsH, maxIconW, 0)
/*     */         {
/*     */           public void buildElementHover() {
/* 145 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 146 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 148 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Provinces") + ": ", CFG.FONT_BOLD));
/* 149 */             nData.add(new MenuElement_HoverElement_Type_TextTitle("" + Game.getCiv(Game.player.iCivID).getNumOfProvinces(), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 150 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle(Images.provinces, CFG.PADDING, 0));
/* 151 */             nElements.add(new MenuElement_HoverElement(nData));
/* 152 */             nData.clear();
/*     */             
/* 154 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/*     */ 
/*     */     
/* 159 */     menuElements.add(new ButtonStatsRectIMG_Diplomacy_Flip("" + CFG.getShortNumber((Game.getCiv(iCivID)).iRegimentsLimit), Images.regimentsLimit, statsX + CFG.PADDING + statsW, buttonY, statsW, statsH, maxIconW, 0)
/*     */         {
/*     */           public void buildElementHover() {
/* 162 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 163 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 165 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("RegimentsLimit") + ": ", CFG.FONT_BOLD));
/* 166 */             nData.add(new MenuElement_HoverElement_Type_TextTitle("" + CFG.getShortNumber((Game.getCiv(InGame_DeclareWar.iCivID)).iRegimentsLimit), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 167 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle(Images.regimentsLimit, CFG.PADDING, 0));
/* 168 */             nElements.add(new MenuElement_HoverElement(nData));
/* 169 */             nData.clear();
/*     */             
/* 171 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 174 */     menuElements.add(new ButtonStatsRectIMG_Diplomacy_Flip("" + Game.getCiv(iCivID).getResearchedTechnologies(), Game_Calendar.IMG_TECHNOLOGY, statsX + CFG.PADDING + statsW, buttonY + CFG.PADDING + statsH, statsW, statsH, maxIconW, 0)
/*     */         {
/*     */           public void buildElementHover() {
/* 177 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 178 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 180 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("UnlockedTechnologies") + ": ", CFG.FONT_BOLD));
/* 181 */             nData.add(new MenuElement_HoverElement_Type_TextTitle("" + Game.getCiv(InGame_DeclareWar.iCivID).getResearchedTechnologies(), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 182 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle(Game_Calendar.IMG_TECHNOLOGY, CFG.PADDING, 0));
/* 183 */             nElements.add(new MenuElement_HoverElement(nData));
/* 184 */             nData.clear();
/*     */             
/* 186 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 189 */     menuElements.add(new ButtonStatsRectIMG_Diplomacy_Flip("" + Game.getCiv(iCivID).getNumOfProvinces(), Images.provinces, statsX + CFG.PADDING + statsW, buttonY + (CFG.PADDING + statsH) * 2, statsW, statsH, maxIconW, 0)
/*     */         {
/*     */           public void buildElementHover() {
/* 192 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 193 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 195 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Provinces") + ": ", CFG.FONT_BOLD));
/* 196 */             nData.add(new MenuElement_HoverElement_Type_TextTitle("" + Game.getCiv(InGame_DeclareWar.iCivID).getNumOfProvinces(), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 197 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle(Images.provinces, CFG.PADDING, 0));
/* 198 */             nElements.add(new MenuElement_HoverElement(nData));
/* 199 */             nData.clear();
/*     */             
/* 201 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/*     */ 
/*     */ 
/*     */     
/* 207 */     RulersManager.loadRulerIMG_DiplomacyLeft(Game.player.iCivID);
/* 208 */     RulersManager.loadRulerIMG_DiplomacyRight(iCivID);
/*     */     
/* 210 */     menuElements.add(new ButtonRuler_Diplomacy(Game.player.iCivID, buttonX, buttonY));
/*     */     
/* 212 */     menuElements.add(new ButtonRuler_Diplomacy(iCivID, menuWidth - paddingLeft - ButtonRuler_Diplomacy.getButtonWidth(), buttonY)
/*     */         {
/*     */           public Image getRulerImage() {
/* 215 */             return RulersManager.rulerIMG_DiplomacyRight;
/*     */           }
/*     */         });
/* 218 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/* 220 */     menuElements.add(new Text_Desc(DiplomacyManager.getWarMessage(), paddingLeft, buttonY, menuWidth - paddingLeft * 2)
/*     */         {
/*     */           protected Color getColor(boolean isActive) {
/* 223 */             return Colors.getColorButtonHover2(isActive, getIsHovered());
/*     */           }
/*     */         });
/* 226 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/* 228 */     if ((Game.getCiv(iCivID)).diplomacy.getRelation(Game.player.iCivID) > GameValues.war.RELATIONS_TO_DECLARE_WAR) {
/* 229 */       menuElements.add(new Text_Desc(Game.lang.get("ToDeclareWarTheRelationsBetweenCivilizationsMustBeBelowX", GameValues.war.RELATIONS_TO_DECLARE_WAR), paddingLeft, buttonY, menuWidth - paddingLeft * 2)
/*     */           {
/*     */             protected Color getColor(boolean isActive) {
/* 232 */               return Colors.getColorNegative(isActive, getIsHovered());
/*     */             }
/*     */ 
/*     */             
/*     */             public void buildElementHover() {
/* 237 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 238 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */               
/* 240 */               nData.add(new MenuElement_HoverElement_Type_FlagCiv_Title(Game.player.iCivID, Game.getCiv(InGame_DeclareWar.iCivID).getCivName()));
/* 241 */               nElements.add(new MenuElement_HoverElement(nData));
/* 242 */               nData.clear();
/*     */               
/* 244 */               nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Opinion") + ": ", (((Game.getCiv(InGame_DeclareWar.iCivID)).diplomacy.getRelation(Game.player.iCivID) > 0.0F) ? "+" : "") + CFG.getPrecision2((Game.getCiv(InGame_DeclareWar.iCivID)).diplomacy.getRelation(Game.player.iCivID), 10), Images.relations, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 245 */               nElements.add(new MenuElement_HoverElement(nData));
/* 246 */               nData.clear();
/*     */               
/* 248 */               nData.add(new MenuElement_HoverElement_Type_Line());
/* 249 */               nElements.add(new MenuElement_HoverElement(nData));
/* 250 */               nData.clear();
/*     */               
/* 252 */               nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("DamageRelations"), "", Images.relationsDown, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 253 */               nElements.add(new MenuElement_HoverElement(nData));
/* 254 */               nData.clear();
/*     */               
/* 256 */               nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("SendAnInsult"), "", Images.insult, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 257 */               nElements.add(new MenuElement_HoverElement(nData));
/* 258 */               nData.clear();
/*     */               
/* 260 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*     */             }
/*     */ 
/*     */             
/*     */             public void actionElement() {
/* 265 */               if (Game.getCiv(InGame_DeclareWar.iCivID).getCapitalProvinceID() >= 0) {
/* 266 */                 Game.setActiveProvinceID(Game.getCiv(InGame_DeclareWar.iCivID).getCapitalProvinceID());
/* 267 */                 ProvinceBorderManager.action.setProvinceID(Game.iActiveProvince);
/*     */                 
/* 269 */                 Game.menuManager.rebuildInGame_Civ();
/*     */               } 
/*     */             }
/*     */           });
/* 273 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     } 
/*     */     
/* 276 */     paddingLeft += CFG.PADDING;
/* 277 */     int iconWidth = (int)Math.ceil((ImageManager.getImage(Images.gold).getWidth() * 1.5F));
/*     */     
/* 279 */     if ((Game.getCiv(Game.player.iCivID)).fManpower / (Game.getCiv(Game.player.iCivID)).fManpowerMax < GameValues.diplomacy.DIPLOMACY_DECLARE_WAR_LOW_MANPOWER_INFO_IF_BELOW) {
/* 280 */       menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang.get("Manpower") + ": ", "" + 
/* 281 */             CFG.getNumberWithSpaces("" + (int)(Game.getCiv(Game.player.iCivID)).fManpower) + " / " + CFG.getNumberWithSpaces("" + (int)(Game.getCiv(Game.player.iCivID)).fManpowerMax) + " [" + CFG.getPrecision2((Game.getCiv(Game.player.iCivID)).fManpower / (Game.getCiv(Game.player.iCivID)).fManpowerMax * 100.0D, 10) + "%]", Game_Calendar.IMG_MANPOWER, paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.BUTTON_HEIGHT3, iconWidth, CFG.FONT_REGULAR_SMALL, CFG.FONT_REGULAR_SMALL)
/*     */           {
/*     */             
/*     */             public Color getColorBonus()
/*     */             {
/* 286 */               return Colors.HOVER_NEGATIVE;
/*     */             }
/*     */ 
/*     */             
/*     */             public void buildElementHover() {
/* 291 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 292 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */               
/* 294 */               nData.add(new MenuElement_HoverElement_Type_FlagCiv_Title(Game.player.iCivID, Game.lang.get("MaximumManpower") + ": " + CFG.getNumberWithSpaces("" + (int)(Game.getCiv(Game.player.iCivID)).fManpowerMax)));
/* 295 */               nElements.add(new MenuElement_HoverElement(nData));
/* 296 */               nData.clear();
/*     */               
/* 298 */               nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(getText(), this.sText2, this.imageID, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 299 */               nElements.add(new MenuElement_HoverElement(nData));
/* 300 */               nData.clear();
/*     */               
/* 302 */               nData.add(new MenuElement_HoverElement_Type_Line());
/* 303 */               nElements.add(new MenuElement_HoverElement(nData));
/* 304 */               nData.clear();
/*     */               
/* 306 */               nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Manpower") + ": 0% -> 100%: ", Game.lang.get("MonthsX", (int)GameValues.manpower.MANPOWER_FULL_RECOVERY_MONTHS), Game_Calendar.IMG_MANPOWER, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 307 */               nElements.add(new MenuElement_HoverElement(nData));
/* 308 */               nData.clear();
/*     */               
/* 310 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*     */             }
/*     */           });
/* 313 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     } 
/*     */     
/* 316 */     menuElements.add(new TextBonus(Game.lang.get("Opinion") + ": ", (((Game.getCiv(iCivID)).diplomacy.getRelation(Game.player.iCivID) > 0.0F) ? "+" : "") + CFG.getPrecision2((Game.getCiv(iCivID)).diplomacy.getRelation(Game.player.iCivID), 10), Images.relations, paddingLeft, buttonY, (menuWidth - paddingLeft * 2 - CFG.PADDING / 2 * 2) / 2, CFG.TEXT_HEIGHT + CFG.PADDING * 5, iconWidth)
/*     */         {
/*     */           
/*     */           public void buildElementHover()
/*     */           {
/* 321 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 322 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 324 */             nData.add(new MenuElement_HoverElement_Type_FlagCiv_Title(Game.player.iCivID, Game.getCiv(InGame_DeclareWar.iCivID).getCivName()));
/* 325 */             nElements.add(new MenuElement_HoverElement(nData));
/* 326 */             nData.clear();
/*     */             
/* 328 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Opinion") + ": ", (((Game.getCiv(InGame_DeclareWar.iCivID)).diplomacy.getRelation(Game.player.iCivID) > 0.0F) ? "+" : "") + CFG.getPrecision2((Game.getCiv(InGame_DeclareWar.iCivID)).diplomacy.getRelation(Game.player.iCivID), 10), Images.relations, CFG.FONT_BOLD, CFG.FONT_BOLD, Colors.HOVER_LEFT, DiplomacyManager.getOpinion_Color((int)(Game.getCiv(InGame_DeclareWar.iCivID)).diplomacy.getRelation(Game.player.iCivID))));
/* 329 */             nElements.add(new MenuElement_HoverElement(nData));
/* 330 */             nData.clear();
/*     */ 
/*     */             
/* 333 */             nData.add(new MenuElement_HoverElement_Type_Line());
/* 334 */             nElements.add(new MenuElement_HoverElement(nData));
/* 335 */             nData.clear();
/*     */             
/* 337 */             nData.add(new MenuElement_HoverElement_Type_Text_Desc(Game.lang.get("ToDeclareWarTheRelationsBetweenCivilizationsMustBeBelowX", GameValues.war.RELATIONS_TO_DECLARE_WAR), CFG.FONT_REGULAR_SMALL, Colors.HOVER_LEFT));
/* 338 */             nElements.add(new MenuElement_HoverElement(nData));
/* 339 */             nData.clear();
/*     */             
/* 341 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 346 */             if ((Game.getCiv(InGame_DeclareWar.iCivID)).diplomacy.getRelation(Game.player.iCivID) > GameValues.war.RELATIONS_TO_DECLARE_WAR && 
/* 347 */               Game.getCiv(InGame_DeclareWar.iCivID).getCapitalProvinceID() >= 0) {
/* 348 */               Game.setActiveProvinceID(Game.getCiv(InGame_DeclareWar.iCivID).getCapitalProvinceID());
/* 349 */               ProvinceBorderManager.action.setProvinceID(Game.iActiveProvince);
/*     */               
/* 351 */               Game.menuManager.rebuildInGame_Civ();
/*     */             } 
/*     */           }
/*     */         });
/*     */     
/* 356 */     menuElements.add(new TextBonus(Game.lang.get("Cost") + ": ", "" + 
/* 357 */           CFG.getPrecision2(GameValues.diplomacy.DIPLOMACY_DECLARE_WAR_COST, 100), Images.diplomacy, paddingLeft + CFG.PADDING + (menuWidth - paddingLeft * 2 - CFG.PADDING / 2 * 2) / 2, buttonY, (menuWidth - paddingLeft * 2 - CFG.PADDING / 2 * 2) / 2, CFG.TEXT_HEIGHT + CFG.PADDING * 5, iconWidth)
/*     */         {
/*     */           
/*     */           public void buildElementHover()
/*     */           {
/* 362 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 363 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 365 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("DiplomacyPoints") + ": ", "" + CFG.getPrecision2(GameValues.diplomacy.DIPLOMACY_DECLARE_WAR_COST, 100), Images.diplomacy, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 366 */             nElements.add(new MenuElement_HoverElement(nData));
/* 367 */             nData.clear();
/*     */             
/* 369 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 372 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */ 
/*     */     
/* 375 */     menuElements.add(new ButtonGame(Game.lang.get("Cancel"), CFG.FONT_REGULAR, -1, paddingLeft, buttonY, (menuWidth - paddingLeft * 2 - CFG.PADDING / 2 * 2) / 2, true)
/*     */         {
/*     */           public void actionElement() {
/* 378 */             Game.menuManager.setVisibleInGame_PopUp(false);
/*     */             
/* 380 */             if (Game.mapModes.iActiveMapModeID != Game.mapModes.MODE_DIPLOMACY) {
/* 381 */               Game.mapModes.setActiveViewID(Game.mapModes.MODE_DIPLOMACY);
/*     */             }
/*     */             
/* 384 */             ProvinceBorderManager.updateDrawProvinceBorder_SelectCiv_ByCivID(InGame_DeclareWar.iCivID);
/*     */             
/* 386 */             InGame_Civ.iRebuildToCivID = InGame_DeclareWar.iCivID;
/* 387 */             Game.menuManager.rebuildInGame_Civ(true);
/* 388 */             InGame_Civ.lTime = 0L;
/*     */           }
/*     */         });
/* 391 */     menuElements.add(new ButtonGame_ImageSparks(Game.lang.get("DeclareWar"), CFG.FONT_REGULAR, -1, paddingLeft + CFG.PADDING + (menuWidth - paddingLeft * 2 - CFG.PADDING / 2 * 2) / 2, buttonY, (menuWidth - paddingLeft * 2 - CFG.PADDING / 2 * 2) / 2, true, Images.war)
/*     */         {
/*     */           public int getSFX() {
/* 394 */             return -1;
/*     */           }
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 399 */             InGame_DeclareWar.confirm();
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 404 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 405 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 407 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("DeclareWar"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 408 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.war, CFG.PADDING, 0));
/* 409 */             nElements.add(new MenuElement_HoverElement(nData));
/* 410 */             nData.clear();
/*     */             
/* 412 */             if ((Game.getCiv(InGame_DeclareWar.iCivID)).diplomacy.getRelation(Game.player.iCivID) > GameValues.war.RELATIONS_TO_DECLARE_WAR) {
/* 413 */               nData.add(new MenuElement_HoverElement_Type_Text_Desc(Game.lang.get("ToDeclareWarTheRelationsBetweenCivilizationsMustBeBelowX", GameValues.war.RELATIONS_TO_DECLARE_WAR), CFG.FONT_REGULAR_SMALL, ((Game.getCiv(InGame_DeclareWar.iCivID)).diplomacy.getRelation(Game.player.iCivID) > GameValues.war.RELATIONS_TO_DECLARE_WAR) ? Colors.HOVER_NEGATIVE : Colors.HOVER_LEFT));
/* 414 */               nElements.add(new MenuElement_HoverElement(nData));
/* 415 */               nData.clear();
/*     */               
/* 417 */               nData.add(new MenuElement_HoverElement_Type_Line());
/* 418 */               nElements.add(new MenuElement_HoverElement(nData));
/* 419 */               nData.clear();
/*     */             } 
/*     */             
/* 422 */             if ((Game.getCiv(Game.player.iCivID)).diplomacy.haveNonAggressionPact(InGame_DeclareWar.iCivID)) {
/* 423 */               nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("NonAggressionPact"), "", Images.nonAggression, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 424 */               nElements.add(new MenuElement_HoverElement(nData));
/* 425 */               nData.clear();
/*     */               
/* 427 */               nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Expires") + ": ", "" + Game_Calendar.getDate_ByTurnID(((Diplomacy.DiplomacyData)(Game.getCiv(Game.player.iCivID)).diplomacy.nonAggressionPact.get(Integer.valueOf(InGame_DeclareWar.iCivID))).iTurnID), Images.time, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 428 */               nElements.add(new MenuElement_HoverElement(nData));
/* 429 */               nData.clear();
/*     */               
/* 431 */               nData.add(new MenuElement_HoverElement_Type_Line());
/* 432 */               nElements.add(new MenuElement_HoverElement(nData));
/* 433 */               nData.clear();
/*     */             } 
/*     */             
/* 436 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("DiplomacyPoints") + ": ", "" + CFG.getPrecision2(GameValues.diplomacy.DIPLOMACY_DECLARE_WAR_COST, 100), Images.diplomacy, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 437 */             nElements.add(new MenuElement_HoverElement(nData));
/* 438 */             nData.clear();
/*     */             
/* 440 */             if (GameValues.aggressiveExpansion.AE_DECLARE_WAR > 0.0F) {
/* 441 */               nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("AggressiveExpansion") + ": ", ((GameValues.aggressiveExpansion.AE_DECLARE_WAR > 0.0F) ? "+" : "") + CFG.getPrecision2(GameValues.aggressiveExpansion.AE_DECLARE_WAR, 100), Images.aggressiveExpansion, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 442 */               nElements.add(new MenuElement_HoverElement(nData));
/* 443 */               nData.clear();
/*     */             } 
/*     */             
/* 446 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 449 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */ 
/*     */     
/* 452 */     List<Integer> alliesLeft = DiplomacyManager.declareWar_AlliesAttacker(Game.player.iCivID, iCivID);
/* 453 */     List<Integer> alliesRight = DiplomacyManager.declareWar_AlliesDefender(iCivID, Game.player.iCivID);
/*     */     
/* 455 */     if (alliesLeft.size() > 0 || alliesRight.size() > 0) {
/* 456 */       menuElements.add(new Text_Title_v2Center(Game.lang.get("Allies"), -1, CFG.FONT_BOLD, Images.boxTitleBORDERWIDTH, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 6));
/* 457 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */       
/* 459 */       int alliesWidth = (menuWidth - paddingLeft * 2 - CFG.PADDING) / 2;
/* 460 */       int buttonH = CFG.BUTTON_HEIGHT3;
/*     */       
/* 462 */       int tMenuElementsBefore = menuElements.size();
/* 463 */       int buttonYStart = buttonY;
/*     */ 
/*     */ 
/*     */       
/* 467 */       if (alliesLeft.size() > 1) {
/* 468 */         menuElements.add(new Text_StaticBG_ID_FlagCiv("" + Game.lang.get("CallAllies"), CFG.FONT_REGULAR_SMALL, CFG.PADDING * 2, paddingLeft, buttonY, alliesWidth, buttonH, Game.player.iCivID)
/*     */             {
/*     */               public void actionElement() {
/* 471 */                 List<Integer> alliesLeft = DiplomacyManager.declareWar_AlliesAttacker(Game.player.iCivID, InGame_DeclareWar.iCivID);
/*     */                 
/* 473 */                 if (alliesLeft.size() > 0) {
/* 474 */                   for (int i = alliesLeft.size() - 1; i >= 0; i--) {
/* 475 */                     if (InGame_DeclareWar.callToWar.contains(alliesLeft.get(i))) {
/* 476 */                       for (int a = InGame_DeclareWar.callToWar.size() - 1; a >= 0; a--) {
/* 477 */                         if (((Integer)InGame_DeclareWar.callToWar.get(a)).equals(alliesLeft.get(i))) {
/* 478 */                           InGame_DeclareWar.callToWar.remove(a);
/*     */                           
/*     */                           break;
/*     */                         } 
/*     */                       } 
/*     */                     } else {
/* 484 */                       InGame_DeclareWar.callToWar.add(alliesLeft.get(i));
/*     */                     } 
/*     */                   } 
/*     */                 }
/*     */               }
/*     */             });
/* 490 */         buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */       } 
/*     */       int j;
/* 493 */       for (j = 0; j < alliesLeft.size(); j++) {
/* 494 */         menuElements.add(new Text_StaticBG_ID_FlagCiv_GreenRed("" + Game.getCiv(((Integer)alliesLeft.get(j)).intValue()).getCivName(), CFG.FONT_REGULAR_SMALL, CFG.PADDING * 2, paddingLeft, buttonY, alliesWidth, buttonH, ((Integer)alliesLeft.get(j)).intValue())
/*     */             {
/*     */               public void actionElement() {
/* 497 */                 if (InGame_DeclareWar.callToWar.contains(Integer.valueOf(getCurrent()))) {
/* 498 */                   for (int i = InGame_DeclareWar.callToWar.size() - 1; i >= 0; i--) {
/* 499 */                     if (((Integer)InGame_DeclareWar.callToWar.get(i)).intValue() == getCurrent()) {
/* 500 */                       InGame_DeclareWar.callToWar.remove(i);
/*     */ 
/*     */                       
/*     */                       break;
/*     */                     } 
/*     */                   } 
/*     */                 } else {
/* 507 */                   InGame_DeclareWar.callToWar.add(Integer.valueOf(getCurrent()));
/*     */                 } 
/*     */               }
/*     */ 
/*     */ 
/*     */               
/*     */               public boolean getCheckboxState() {
/* 514 */                 return InGame_DeclareWar.callToWar.contains(Integer.valueOf(getCurrent()));
/*     */               }
/*     */ 
/*     */               
/*     */               public void buildElementHover() {
/* 519 */                 List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 520 */                 List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */                 
/* 522 */                 nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("CallAlly") + ": " + Game.getCiv(getCurrent()).getCivName(), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 523 */                 nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.alliance, CFG.PADDING, 0));
/* 524 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 525 */                 nData.clear();
/*     */                 
/* 527 */                 this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */               }
/*     */             });
/* 530 */         buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */       } 
/*     */       
/* 533 */       if (tMenuElementsBefore == menuElements.size()) {
/* 534 */         menuElements.add(new Text_StaticBG(Game.lang.get("None"), CFG.FONT_REGULAR, -1, paddingLeft, buttonY, alliesWidth, buttonH));
/* 535 */         buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */       } 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 541 */       buttonY = buttonYStart;
/* 542 */       tMenuElementsBefore = menuElements.size();
/*     */       
/* 544 */       for (j = 0; j < alliesRight.size(); j++) {
/* 545 */         menuElements.add(new Text_StaticBG_ID_FlagCiv("" + Game.getCiv(((Integer)alliesRight.get(j)).intValue()).getCivName(), CFG.FONT_REGULAR_SMALL, CFG.PADDING * 2, paddingLeft + CFG.PADDING + alliesWidth, buttonY, alliesWidth, buttonH, ((Integer)alliesRight.get(j)).intValue())
/*     */             {
/*     */               public void actionElement() {
/* 548 */                 if (Game.getCiv(getCurrent()).getCapitalProvinceID() >= 0 && Game.getProvince(Game.getCiv(getCurrent()).getCapitalProvinceID()).getCivID() == getCurrent()) {
/* 549 */                   if (Game.iActiveProvince >= 0 && Game.getProvince(Game.iActiveProvince).getCivID() == getCurrent()) {
/* 550 */                     Game.menuManager.rebuildInGame_Civ();
/*     */                   } else {
/*     */                     
/* 553 */                     Game.mapCoords.centerToProvinceID(Game.getCiv(getCurrent()).getCapitalProvinceID());
/*     */                     
/* 555 */                     Game.setActiveProvinceID(Game.getCiv(getCurrent()).getCapitalProvinceID());
/* 556 */                     ProvinceBorderManager.action.setProvinceID(Game.iActiveProvince);
/*     */                   } 
/*     */                 }
/*     */               }
/*     */ 
/*     */               
/*     */               public void buildElementHover() {
/* 563 */                 this.menuElementHover = CivilizationRanking.getHover_CivilizationRanking(getCurrent(), false, false);
/*     */               }
/*     */             });
/* 566 */         buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */       } 
/*     */       
/* 569 */       if (tMenuElementsBefore == menuElements.size()) {
/* 570 */         menuElements.add(new Text_StaticBG(Game.lang.get("None"), CFG.FONT_REGULAR, -1, paddingLeft + CFG.PADDING + alliesWidth, buttonY, alliesWidth, buttonH));
/* 571 */         buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */       } 
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 577 */     for (int i = menuElements.size() - 1; i >= 0; i--) {
/* 578 */       buttonY = Math.max(buttonY, ((MenuElement)menuElements.get(i)).getPosY() + ((MenuElement)menuElements.get(i)).getHeight() + CFG.PADDING);
/*     */     }
/*     */     
/* 581 */     int menuHeight = Math.min(buttonY, CFG.GAME_HEIGHT - menuY - CFG.PADDING * 3);
/*     */     
/* 583 */     menuElements.add(new Empty(0, 0, menuWidth, Math.max(buttonY, buttonY)));
/*     */     
/* 585 */     initMenu((MenuTitle)new MenuTitleIMG(Game.lang.get("DeclareWar"), true, false, Images.title600)
/*     */         {
/*     */           public long getTime() {
/* 588 */             return InGame_DeclareWar.lTime;
/*     */           }
/*     */         }menuX, menuY, menuWidth, menuHeight, menuElements, false, true);
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 595 */     DiplomacyManager.updateInAnimation();
/* 596 */     if (lTime + 60L >= CFG.currentTimeMillis) {
/* 597 */       iTranslateX = iTranslateX - CFG.BUTTON_WIDTH + (int)(CFG.BUTTON_WIDTH * (float)(CFG.currentTimeMillis - lTime) / 60.0F);
/*     */     }
/*     */     
/* 600 */     Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() - getTitle().getHeight() + iTranslateY, getWidth(), getHeight() + getTitle().getHeight() + CFG.PADDING);
/* 601 */     Renderer.drawMenusBox(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight() + CFG.PADDING, false, Images.insideTop600, Images.insideBot600);
/* 602 */     ImageManager.getImage(Images.civInfoOver).draw2(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), Math.min(getHeight(), ImageManager.getImage(Images.civInfoOver).getHeight()));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 608 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setVisible(boolean visible) {
/* 613 */     super.setVisible(visible);
/* 614 */     lTime = CFG.currentTimeMillis;
/* 615 */     DiplomacyManager.updateAnimationTime();
/*     */   }
/*     */   
/*     */   public static final boolean actionDeclareWar(int iCivPlayer, int onCivID) {
/* 619 */     return actionDeclareWar(iCivPlayer, onCivID, false);
/*     */   }
/*     */   
/*     */   public static final boolean actionDeclareWar(int iCivPlayer, int onCivID, boolean free) {
/* 623 */     return actionDeclareWar(iCivPlayer, onCivID, free, new ArrayList<>());
/*     */   }
/*     */   
/*     */   public static final boolean actionDeclareWar(int iCivPlayer, int onCivID, boolean free, List<Integer> callToWarAttacker) {
/* 627 */     if (!free) {
/* 628 */       if ((Game.getCiv(onCivID)).diplomacy.getRelation(iCivPlayer) > GameValues.war.RELATIONS_TO_DECLARE_WAR) {
/* 629 */         Game.menuManager.addToast_Error(Game.lang.get("ToDeclareWarTheRelationsBetweenCivilizationsMustBeBelowX", GameValues.war.RELATIONS_TO_DECLARE_WAR), Images.relations);
/* 630 */         return false;
/*     */       } 
/* 632 */       if ((Game.getCiv(iCivPlayer)).diplomacy.haveNonAggressionPact(onCivID)) {
/* 633 */         Game.menuManager.addToast_Error(Game.lang.get("NonAggressionPact") + ": " + Game.getCiv(iCivPlayer).getCivName() + " - " + Game.getCiv(onCivID).getCivName(), Images.nonAggression);
/* 634 */         return false;
/*     */       } 
/* 636 */       if ((Game.getCiv(iCivPlayer)).diplomacy.haveAlliance(onCivID) || (Game.getCiv(onCivID)).diplomacy.haveAlliance(iCivPlayer)) {
/* 637 */         Game.menuManager.addToast_Error(Game.lang.get("Alliance") + ": " + Game.getCiv(iCivPlayer).getCivName() + " - " + Game.getCiv(onCivID).getCivName(), Images.alliance);
/* 638 */         return false;
/*     */       } 
/* 640 */       if ((Game.getCiv(iCivPlayer)).fDiplomacy < GameValues.diplomacy.DIPLOMACY_DECLARE_WAR_COST) {
/* 641 */         Game.menuManager.addToastInsufficient(Game.lang.get("Cost") + ", " + Game.lang.get("DiplomacyPoints") + ": ", CFG.getPrecision2(GameValues.diplomacy.DIPLOMACY_DECLARE_WAR_COST, 100), Images.diplomacy);
/* 642 */         return false;
/*     */       } 
/*     */     } 
/*     */     
/* 646 */     if ((Game.getCiv(iCivPlayer)).diplomacy.truce.containsKey(Integer.valueOf(onCivID))) {
/* 647 */       if (((Diplomacy.DiplomacyData)(Game.getCiv(iCivPlayer)).diplomacy.truce.get(Integer.valueOf(onCivID))).iTurnID < Game_Calendar.TURN_ID) {
/* 648 */         (Game.getCiv(iCivPlayer)).diplomacy.truce.remove(Integer.valueOf(onCivID));
/* 649 */         (Game.getCiv(onCivID)).diplomacy.truce.remove(Integer.valueOf(iCivPlayer));
/*     */       } else {
/*     */         
/* 652 */         Game.menuManager.addToastInsufficient(Game.lang.get("Truce") + ": " + Game.lang.get("Expires") + ": ", Game_Calendar.getDate_ByTurnID(((Diplomacy.DiplomacyData)(Game.getCiv(iCivPlayer)).diplomacy.truce.get(Integer.valueOf(onCivID))).iTurnID), Images.time);
/* 653 */         return false;
/*     */       } 
/*     */     }
/*     */     
/*     */     try {
/* 658 */       if (!SteamMultiManager.isHost()) {
/* 659 */         Game.menuManager.setVisibleInGame_PopUp(false);
/*     */       }
/*     */       
/* 662 */       if (DiplomacyManager.declareWar(iCivPlayer, onCivID, free, callToWarAttacker)) {
/* 663 */         if (GameValues.provinceBorderWar.ENABLE_WAR_BORDER) {
/* 664 */           Game.addSimpleTask(new Game.SimpleTask("updateProvinceBorder")
/*     */               {
/*     */                 public void update() {
/* 667 */                   ProvinceBorderManager.updateProvinceBorder();
/*     */                 }
/*     */               });
/*     */         }
/*     */         
/* 672 */         Game.menuManager.rebuildInGame_Wars();
/*     */         
/* 674 */         Game.menuManager.setVisibleInGame_PopUp(false);
/*     */         
/* 676 */         InGame_Info.iCivID = iCivPlayer;
/* 677 */         InGame_Info.iCivID2 = onCivID;
/*     */         
/* 679 */         Game.menuManager.rebuildInGame_Info(Game.lang.get("War"), Game.getCiv(iCivPlayer).getCivName() + " - " + Game.getCiv(onCivID).getCivName());
/* 680 */         InGame_Info.imgID = Images.infoWar;
/*     */         
/* 682 */         Game.soundsManager.loadNextMusicWar();
/*     */         
/* 684 */         Game.menuManager.WAR_TIME = CFG.currentTimeMillis;
/*     */       } else {
/*     */         
/* 687 */         Game.menuManager.addToastInsufficient(Game.lang.get("Refused"), "", Images.x);
/*     */       } 
/* 689 */     } catch (Exception ex) {
/* 690 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */     
/* 693 */     return true;
/*     */   }
/*     */   
/*     */   public static void confirm() {
/* 697 */     if (actionDeclareWar(Game.player.iCivID, iCivID, false, callToWar)) {
/* 698 */       Game.soundsManager.playSound(SoundsManager.WAR);
/*     */       
/* 700 */       SteamAchievementsManager.unlockAchievement(SteamAchievementsManager.DECLARE_WAR);
/*     */     } else {
/*     */       
/* 703 */       Game.soundsManager.playSound(Game.soundsManager.getClickMain());
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusInGame\Diplomacy\InGame_DeclareWar.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */