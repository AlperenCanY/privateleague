/*     */ package aoc.kingdoms.lukasz.menusInGame;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.SparksAnimation;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Peace.M_WhitePeace;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.SteamMultiManager;
/*     */ import aoc.kingdoms.lukasz.map.RulersManager;
/*     */ import aoc.kingdoms.lukasz.map.civilization.CivilizationRanking;
/*     */ import aoc.kingdoms.lukasz.map.diplomacy.DiplomacyManager;
/*     */ import aoc.kingdoms.lukasz.map.province.ProvinceBorderManager;
/*     */ import aoc.kingdoms.lukasz.map.war.War;
/*     */ import aoc.kingdoms.lukasz.map.war.WarCivilization;
/*     */ import aoc.kingdoms.lukasz.map.war.WarManager;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu.MenuManager;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitle;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitleIMG_War;
/*     */ import aoc.kingdoms.lukasz.menu_element.Empty;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonFlag_Diplomacy;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonGame_Image;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonRuler_Diplomacy;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonStatsRectIMG_Diplomacy;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonStatsRectIMG_Diplomacy_Flip;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonStats_WarScore;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Button_TextBonusFlag;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_FlagTitle;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Image;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Line;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text_Desc;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.TextIcon_Diplomacy;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG_ID_FlagCiv;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG_ID_Image;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_Title_v2Center;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Diplomacy.InGame_CallAllies;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Diplomacy.InGame_Intervene;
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
/*     */ public class InGame_War
/*     */   extends Menu
/*     */ {
/*  66 */   public static SparksAnimation sparksAnimation = new SparksAnimation();
/*     */   
/*     */   public static String key;
/*     */   
/*     */   public static final int ANIMATION_TIME = 60;
/*  71 */   public static long lTime = 0L;
/*     */   
/*  73 */   public int imageOverID = 0;
/*     */   
/*     */   public boolean whitePeaceConfirm = false;
/*     */   public boolean surrenderConfirm = false;
/*     */   
/*     */   public InGame_War() {
/*  79 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  81 */     int paddingLeft = Images.boxTitleBORDERWIDTH + CFG.PADDING;
/*  82 */     int titleHeight = ImageManager.getImage(Images.title580).getHeight();
/*     */     
/*  84 */     int menuWidth = ImageManager.getImage(Images.title580).getWidth() - Images.boxTitleBORDERWIDTH;
/*  85 */     int menuMinHeight = 50;
/*  86 */     int menuHeight = 50;
/*     */     
/*  88 */     int menuX = 0;
/*  89 */     int menuY = CFG.GAME_HEIGHT - menuHeight;
/*     */     
/*  91 */     int buttonY = CFG.PADDING;
/*  92 */     int buttonX = paddingLeft;
/*     */     
/*  94 */     String tTitle = WarManager.getWarName(key);
/*     */     
/*     */     try {
/*  97 */       if (WarManager.lWars.containsKey(key)) {
/*  98 */         int iCivLeft = ((WarCivilization)((War)WarManager.lWars.get(key)).lAggressors.get(0)).iCivID;
/*  99 */         int iCivRight = ((WarCivilization)((War)WarManager.lWars.get(key)).lDefenders.get(0)).iCivID;
/*     */         
/* 101 */         int maxWidth = ImageManager.getImage(Images.warBig).getWidth() + CFG.PADDING * 4;
/*     */         
/* 103 */         int tempTitlePaddingY = CFG.PADDING;
/* 104 */         int tempTitleH = ImageManager.getImage(Images.flagDiplomacyOver).getHeight() + tempTitlePaddingY * 2;
/*     */         
/* 106 */         int statsX = paddingLeft + ButtonRuler_Diplomacy.getButtonWidth() + CFG.PADDING;
/* 107 */         int statsW = menuWidth / 2 - statsX - CFG.PADDING / 2;
/* 108 */         int statsH = (ButtonRuler_Diplomacy.getButtonHeight() - tempTitleH - CFG.PADDING * 3) / 3;
/*     */         
/*     */         try {
/* 111 */           if (((War)WarManager.lWars.get(key)).isCoalition) {
/* 112 */             tTitle = Game.lang.get("Coalition");
/*     */           }
/* 114 */         } catch (Exception exception) {}
/*     */ 
/*     */ 
/*     */         
/* 118 */         menuElements.add(new ButtonFlag_Diplomacy(iCivLeft, menuWidth / 2 - maxWidth / 2 - CFG.PADDING * 2 - ImageManager.getImage(Images.flagDiplomacyOver).getWidth(), buttonY + tempTitlePaddingY, true));
/* 119 */         menuElements.add(new ButtonFlag_Diplomacy(iCivRight, menuWidth / 2 + maxWidth / 2 + CFG.PADDING * 2, buttonY + tempTitlePaddingY, true));
/*     */         
/* 121 */         menuElements.add(new TextIcon_Diplomacy(Images.warBig, statsX, buttonY, statsW * 2 + CFG.PADDING, tempTitleH, maxWidth)
/*     */             {
/*     */               public Color getColorBar() {
/* 124 */                 return DiplomacyManager.COLOR_RED;
/*     */               }
/*     */             });
/* 127 */         buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */ 
/*     */         
/* 130 */         int maxIconW = ImageManager.getImage(Game_Calendar.IMG_MANPOWER).getWidth() + CFG.PADDING * 2;
/*     */         
/* 132 */         menuElements.add(new ButtonStats_WarScore(Game.lang.get("WarScore") + ": ", statsX, buttonY, statsW * 2 + CFG.PADDING, statsH, iCivLeft, iCivRight, key)
/*     */             {
/*     */               public void buildElementHover() {
/* 135 */                 List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 136 */                 List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */                 
/* 138 */                 float lastValue2 = ((War)WarManager.lWars.get(InGame_War.key)).getWarScore_Side(getCurrent());
/*     */                 
/* 140 */                 nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("WarScore") + ": ", CFG.FONT_BOLD));
/* 141 */                 nData.add(new MenuElement_HoverElement_Type_TextTitle(CFG.getPrecision2(Math.min(Math.max(((War)WarManager.lWars.get(this.key)).warScore * lastValue2, -100.0F), 100.0F), 1) + "%", CFG.FONT_BOLD, Colors.COLOR_TEXT_MODIFIER_NEGATIVE));
/* 142 */                 nData.add(new MenuElement_HoverElement_Type_ImageTitle(Images.victoryPoints, CFG.PADDING, 0));
/* 143 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 144 */                 nData.clear();
/*     */                 
/* 146 */                 if (Math.abs(((War)WarManager.lWars.get(this.key)).warScore) >= 1.0F) {
/* 147 */                   nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("InFavorOf") + ": ", CFG.FONT_REGULAR));
/* 148 */                   nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.getCiv((((War)WarManager.lWars.get(this.key)).warScore > 0.0F) ? ((WarCivilization)((War)WarManager.lWars.get(this.key)).lAggressors.get(0)).iCivID : ((WarCivilization)((War)WarManager.lWars.get(this.key)).lDefenders.get(0)).iCivID).getCivName(), CFG.FONT_BOLD, Colors.HOVER_POSITIVE));
/* 149 */                   nData.add(new MenuElement_HoverElement_Type_FlagTitle((((War)WarManager.lWars.get(this.key)).warScore > 0.0F) ? ((WarCivilization)((War)WarManager.lWars.get(this.key)).lAggressors.get(0)).iCivID : ((WarCivilization)((War)WarManager.lWars.get(this.key)).lDefenders.get(0)).iCivID, CFG.PADDING, 0));
/* 150 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 151 */                   nData.clear();
/*     */                 } 
/*     */                 
/* 154 */                 nData.add(new MenuElement_HoverElement_Type_Line());
/* 155 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 156 */                 nData.clear();
/*     */                 
/* 158 */                 nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("OccupiedProvinces") + ": ", CFG.FONT_REGULAR_SMALL));
/* 159 */                 nData.add(new MenuElement_HoverElement_Type_Text(CFG.getPrecision2(((War)WarManager.lWars.get(this.key)).warScoreFromOccupiedProvinces * lastValue2, 10) + "%", CFG.FONT_BOLD_SMALL, Colors.COLOR_TEXT_MODIFIER_NEGATIVE));
/* 160 */                 nData.add(new MenuElement_HoverElement_Type_Image(Images.victoryPoints, CFG.PADDING, 0));
/* 161 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 162 */                 nData.clear();
/*     */                 
/* 164 */                 nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("WarScoreFromBattles") + ": ", CFG.FONT_REGULAR_SMALL));
/* 165 */                 nData.add(new MenuElement_HoverElement_Type_Text(CFG.getPrecision2(((War)WarManager.lWars.get(this.key)).warScoreFromBattles * lastValue2, 10) + "%", CFG.FONT_BOLD_SMALL, Colors.COLOR_TEXT_MODIFIER_NEGATIVE));
/* 166 */                 nData.add(new MenuElement_HoverElement_Type_Image(Images.victoryPoints, CFG.PADDING, 0));
/* 167 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 168 */                 nData.clear();
/*     */                 
/* 170 */                 nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("TickingWarScore") + ": ", CFG.FONT_REGULAR_SMALL));
/* 171 */                 nData.add(new MenuElement_HoverElement_Type_Text(CFG.getPrecision2(((War)WarManager.lWars.get(this.key)).tickingWarScore * lastValue2, 10) + "%", CFG.FONT_BOLD_SMALL, Colors.COLOR_TEXT_MODIFIER_NEGATIVE));
/* 172 */                 nData.add(new MenuElement_HoverElement_Type_Image(Images.victoryPoints, CFG.PADDING, 0));
/* 173 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 174 */                 nData.clear();
/*     */                 
/* 176 */                 nData.add(new MenuElement_HoverElement_Type_Line());
/* 177 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 178 */                 nData.clear();
/*     */ 
/*     */                 
/* 181 */                 nData.add(new MenuElement_HoverElement_Type_Text_Desc(Game.lang.get("EachMonthTheWinningSideGainsXOfTheTickingWarScoreBasedOnTheCurrentOverallWarScoreFromBattlesAndOccupiedProvinces", CFG.getPrecision2(GameValues.war.TICKING_WAR_SCORE_EACH_MONTH * 100.0F, 100)), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT2));
/* 182 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 183 */                 nData.clear();
/*     */ 
/*     */                 
/* 186 */                 this.menuElementHover = new MenuElement_Hover(nElements);
/*     */               }
/*     */             });
/*     */         
/* 190 */         menuElements.add(new ButtonStatsRectIMG_Diplomacy("" + CFG.getShortNumber(((War)WarManager.lWars.get(key)).getCasualties_Aggressors()), Images.skull, statsX, buttonY + CFG.PADDING + statsH, statsW, statsH, maxIconW, 0)
/*     */             {
/*     */               public void buildElementHover() {
/* 193 */                 List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 194 */                 List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */                 
/* 196 */                 nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Casualties") + ": ", CFG.FONT_BOLD));
/* 197 */                 nData.add(new MenuElement_HoverElement_Type_TextTitle(CFG.getNumberWithSpaces("" + ((War)WarManager.lWars.get(InGame_War.key)).getCasualties_Aggressors()), CFG.FONT_BOLD, Colors.COLOR_TEXT_MODIFIER_NEGATIVE));
/* 198 */                 nData.add(new MenuElement_HoverElement_Type_ImageTitle(Images.skull, CFG.PADDING, 0));
/* 199 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 200 */                 nData.clear();
/*     */ 
/*     */                 
/* 203 */                 this.menuElementHover = new MenuElement_Hover(nElements);
/*     */               }
/*     */             });
/* 206 */         menuElements.add(new ButtonStatsRectIMG_Diplomacy("" + CFG.getPrecision2(Game.getCiv(iCivLeft).getWarWeariness(), 10) + "%", Images.weariness, statsX, buttonY + CFG.PADDING * 2 + statsH * 2, statsW, statsH, maxIconW, iCivLeft)
/*     */             {
/*     */               public void buildElementHover() {
/* 209 */                 List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 210 */                 List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */                 
/* 212 */                 nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("WarWeariness") + ": ", CFG.FONT_BOLD));
/* 213 */                 nData.add(new MenuElement_HoverElement_Type_TextTitle(CFG.getPrecision2(Game.getCiv(this.id).getWarWeariness(), 10) + "%", CFG.FONT_BOLD, Colors.COLOR_TEXT_MODIFIER_NEGATIVE));
/* 214 */                 nData.add(new MenuElement_HoverElement_Type_ImageTitle(Images.weariness, CFG.PADDING, 0));
/* 215 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 216 */                 nData.clear();
/*     */                 
/* 218 */                 this.menuElementHover = new MenuElement_Hover(nElements);
/*     */               }
/*     */             });
/*     */         
/* 222 */         menuElements.add(new ButtonStatsRectIMG_Diplomacy_Flip("" + CFG.getShortNumber(((War)WarManager.lWars.get(key)).getCasualties_Defenders()), Images.skull, statsX + CFG.PADDING + statsW, buttonY + CFG.PADDING + statsH, statsW, statsH, maxIconW, 0)
/*     */             {
/*     */               public void buildElementHover() {
/* 225 */                 List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 226 */                 List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */                 
/* 228 */                 nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Casualties") + ": ", CFG.FONT_BOLD));
/* 229 */                 nData.add(new MenuElement_HoverElement_Type_TextTitle(CFG.getNumberWithSpaces("" + ((War)WarManager.lWars.get(InGame_War.key)).getCasualties_Defenders()), CFG.FONT_BOLD, Colors.COLOR_TEXT_MODIFIER_NEGATIVE));
/* 230 */                 nData.add(new MenuElement_HoverElement_Type_ImageTitle(Images.skull, CFG.PADDING, 0));
/* 231 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 232 */                 nData.clear();
/*     */ 
/*     */                 
/* 235 */                 this.menuElementHover = new MenuElement_Hover(nElements);
/*     */               }
/*     */             });
/* 238 */         menuElements.add(new ButtonStatsRectIMG_Diplomacy_Flip("" + CFG.getPrecision2(Game.getCiv(iCivRight).getWarWeariness(), 10) + "%", Images.weariness, statsX + CFG.PADDING + statsW, buttonY + CFG.PADDING * 2 + statsH * 2, statsW, statsH, maxIconW, iCivRight)
/*     */             {
/*     */               public void buildElementHover() {
/* 241 */                 List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 242 */                 List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */                 
/* 244 */                 nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("WarWeariness") + ": ", CFG.FONT_BOLD));
/* 245 */                 nData.add(new MenuElement_HoverElement_Type_TextTitle(CFG.getPrecision2(Game.getCiv(this.id).getWarWeariness(), 10) + "%", CFG.FONT_BOLD, Colors.COLOR_TEXT_MODIFIER_NEGATIVE));
/* 246 */                 nData.add(new MenuElement_HoverElement_Type_ImageTitle(Images.weariness, CFG.PADDING, 0));
/* 247 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 248 */                 nData.clear();
/*     */                 
/* 250 */                 this.menuElementHover = new MenuElement_Hover(nElements);
/*     */               }
/*     */             });
/*     */         
/* 254 */         buttonY = CFG.PADDING;
/*     */         
/* 256 */         RulersManager.loadRulerIMG_DiplomacyLeft(iCivLeft);
/* 257 */         RulersManager.loadRulerIMG_DiplomacyRight(iCivRight);
/*     */         
/* 259 */         menuElements.add(new ButtonRuler_Diplomacy(iCivLeft, buttonX, buttonY));
/*     */         
/* 261 */         menuElements.add(new ButtonRuler_Diplomacy(iCivRight, menuWidth - paddingLeft - ButtonRuler_Diplomacy.getButtonWidth(), buttonY)
/*     */             {
/*     */               public Image getRulerImage() {
/* 264 */                 return RulersManager.rulerIMG_DiplomacyRight;
/*     */               }
/*     */             });
/* 267 */         buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */ 
/*     */         
/*     */         try {
/* 271 */           if (((WarCivilization)((War)WarManager.lWars.get(key)).lAggressors.get(0)).iCivID == Game.player.iCivID || ((WarCivilization)((War)WarManager.lWars.get(key)).lDefenders.get(0)).iCivID == Game.player.iCivID) {
/* 272 */             menuElements.add(new ButtonGame_Image(Game.lang.get("Surrender"), CFG.FONT_REGULAR, -1, paddingLeft, buttonY, (menuWidth - paddingLeft * 2 - CFG.PADDING * 2) / 3, CFG.BUTTON_HEIGHT4, false, Images.warSurrender)
/*     */                 {
/*     */                   public void actionElement() {
/* 275 */                     if (!InGame_War.this.surrenderConfirm) {
/* 276 */                       InGame_War.this.surrenderConfirm = true;
/* 277 */                       setText(Game.lang.get("Confirm"));
/*     */                     } else {
/*     */                       
/* 280 */                       int tCivID = ((WarCivilization)((War)WarManager.lWars.get(InGame_War.key)).lAggressors.get(0)).iCivID;
/* 281 */                       int tCivID2 = ((WarCivilization)((War)WarManager.lWars.get(InGame_War.key)).lDefenders.get(0)).iCivID;
/*     */                       
/* 283 */                       if ((tCivID == Game.player.iCivID || tCivID2 == Game.player.iCivID) && 
/* 284 */                         DiplomacyManager.surrenderWar(InGame_War.key, Game.player.iCivID)) {
/* 285 */                         Game.menuManager.setVisibleInGame_War(false);
/* 286 */                         Game.menuManager.rebuildInGame_Wars();
/*     */                       } 
/*     */                     } 
/*     */                   }
/*     */ 
/*     */ 
/*     */                   
/*     */                   public boolean getIsHovered() {
/* 294 */                     return (super.getIsHovered() || InGame_War.this.surrenderConfirm);
/*     */                   }
/*     */ 
/*     */                   
/*     */                   public void buildElementHover() {
/* 299 */                     List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 300 */                     List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */                     
/* 302 */                     nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("Surrender"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 303 */                     nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.warSurrender, CFG.PADDING, 0));
/* 304 */                     nElements.add(new MenuElement_HoverElement(nData));
/* 305 */                     nData.clear();
/*     */                     
/* 307 */                     this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */                   }
/*     */                 });
/* 310 */             menuElements.add(new ButtonGame_Image(Game.lang.get("WhitePeace"), CFG.FONT_REGULAR, -1, paddingLeft + CFG.PADDING + (menuWidth - paddingLeft * 2 - CFG.PADDING * 2) / 3, buttonY, (menuWidth - paddingLeft * 2 - CFG.PADDING * 2) / 3, CFG.BUTTON_HEIGHT4, true, Images.warPeace)
/*     */                 {
/*     */                   public void actionElement() {
/* 313 */                     float tWarScore = (int)((War)WarManager.lWars.get(InGame_War.key)).warScore;
/*     */                     
/* 315 */                     if (((War)WarManager.lWars.get(InGame_War.key)).isDefender(Game.player.iCivID) || ((War)WarManager.lWars.get(InGame_War.key)).isAggressor(Game.player.iCivID)) {
/* 316 */                       tWarScore = tWarScore * ((War)WarManager.lWars.get(InGame_War.key)).getWarScore_Side(Game.player.iCivID) * -1.0F;
/*     */                     } else {
/*     */                       
/* 319 */                       Game.menuManager.addToast_Error(Game.lang.get("Error"));
/*     */                       
/*     */                       return;
/*     */                     } 
/* 323 */                     if (tWarScore < GameValues.peace.WAR_WHITE_PEACE_MIN_WAR_SCORE) {
/* 324 */                       Game.menuManager.addToast_Error(Game.lang.get("WithAWarScoreOfXTheWinningSideCanProposeAWhitePeace", CFG.getPrecision2(GameValues.peace.WAR_WHITE_PEACE_MIN_WAR_SCORE, 100) + "%"), Images.warPeace);
/*     */                       
/*     */                       return;
/*     */                     } 
/* 328 */                     if (!InGame_War.this.whitePeaceConfirm) {
/* 329 */                       InGame_War.this.whitePeaceConfirm = true;
/* 330 */                       setText(Game.lang.get("Confirm"));
/*     */                     } else {
/*     */                       
/* 333 */                       InGame_War.whitePeace(InGame_War.key, false, Game.player.iCivID);
/*     */                     } 
/*     */                   }
/*     */ 
/*     */                   
/*     */                   public boolean getIsHovered() {
/* 339 */                     return (super.getIsHovered() || InGame_War.this.whitePeaceConfirm);
/*     */                   }
/*     */ 
/*     */                   
/*     */                   public void buildElementHover() {
/* 344 */                     List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 345 */                     List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */                     
/* 347 */                     nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("WhitePeace"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 348 */                     nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.warPeace, CFG.PADDING, 0));
/* 349 */                     nElements.add(new MenuElement_HoverElement(nData));
/* 350 */                     nData.clear();
/*     */                     
/* 352 */                     nData.add(new MenuElement_HoverElement_Type_Text_Desc(Game.lang.get("WithAWarScoreOfXTheWinningSideCanProposeAWhitePeace", CFG.getPrecision2(GameValues.peace.WAR_WHITE_PEACE_MIN_WAR_SCORE, 100) + "%"), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT2));
/* 353 */                     nElements.add(new MenuElement_HoverElement(nData));
/* 354 */                     nData.clear();
/*     */                     
/* 356 */                     this.menuElementHover = new MenuElement_Hover(nElements);
/*     */                   }
/*     */                 });
/* 359 */             menuElements.add(new ButtonGame_Image(Game.lang.get("MakeDemands"), CFG.FONT_REGULAR, -1, paddingLeft + CFG.PADDING * 2 + (menuWidth - paddingLeft * 2 - CFG.PADDING * 2) / 3 * 2, buttonY, (menuWidth - paddingLeft * 2 - CFG.PADDING * 2) / 3, CFG.BUTTON_HEIGHT4, true, Images.warDemands)
/*     */                 {
/*     */                   public void actionElement() {
/* 362 */                     float tWarScore = (int)((War)WarManager.lWars.get(InGame_War.key)).warScore;
/*     */                     
/* 364 */                     if (((War)WarManager.lWars.get(InGame_War.key)).isDefender(Game.player.iCivID) || ((War)WarManager.lWars.get(InGame_War.key)).isAggressor(Game.player.iCivID)) {
/* 365 */                       tWarScore = tWarScore * ((War)WarManager.lWars.get(InGame_War.key)).getWarScore_Side(Game.player.iCivID) * -1.0F;
/*     */                     } else {
/*     */                       
/* 368 */                       Game.menuManager.addToast_Error(Game.lang.get("Error"));
/*     */                       
/*     */                       return;
/*     */                     } 
/* 372 */                     if (tWarScore < GameValues.peace.WAR_MAKE_DEMANDS_MIN_WAR_SCORE) {
/* 373 */                       Game.menuManager.addToast_Error(Game.lang.get("WithAWarScoreOfXTheWinningSideCanMakeDemands", CFG.getPrecision2(GameValues.peace.WAR_MAKE_DEMANDS_MIN_WAR_SCORE, 100) + "%"), Images.warDemands);
/*     */                       
/*     */                       return;
/*     */                     } 
/* 377 */                     Game.player.initPeaceTreaty_Player(InGame_War.key);
/*     */                     
/* 379 */                     Game.menuManager.setVisibleInGame_War(false);
/* 380 */                     Game.menuManager.rebuildInGame_Peace();
/*     */                     
/* 382 */                     if (Game.mapModes.iActiveMapModeID != Game.mapModes.MODE_PEACE_VIEW) {
/* 383 */                       Game.mapModes.setActiveViewID(Game.mapModes.MODE_PEACE_VIEW);
/*     */                     }
/*     */                   }
/*     */ 
/*     */                   
/*     */                   public void buildElementHover() {
/* 389 */                     List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 390 */                     List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */                     
/* 392 */                     nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("MakeDemands"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 393 */                     nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.warDemands, CFG.PADDING, 0));
/* 394 */                     nElements.add(new MenuElement_HoverElement(nData));
/* 395 */                     nData.clear();
/*     */                     
/* 397 */                     nData.add(new MenuElement_HoverElement_Type_Text_Desc(Game.lang.get("WithAWarScoreOfXTheWinningSideCanMakeDemands", CFG.getPrecision2(GameValues.peace.WAR_MAKE_DEMANDS_MIN_WAR_SCORE, 100) + "%"), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT2));
/* 398 */                     nElements.add(new MenuElement_HoverElement(nData));
/* 399 */                     nData.clear();
/*     */                     
/* 401 */                     this.menuElementHover = new MenuElement_Hover(nElements);
/*     */                   }
/*     */                 });
/*     */             
/* 405 */             buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */ 
/*     */ 
/*     */             
/*     */             try {
/* 410 */               if (((War)WarManager.lWars.get(key)).isCoalition) {
/* 411 */                 tTitle = Game.lang.get("Coalition");
/*     */               }
/* 413 */             } catch (Exception exception) {}
/*     */           }
/*     */         
/*     */         }
/* 417 */         catch (Exception ex) {
/* 418 */           CFG.exceptionStack(ex);
/*     */         } 
/*     */         
/* 421 */         List<Integer> alliesCall = new ArrayList<>();
/* 422 */         List<Integer> alliesCall_Right = new ArrayList<>();
/*     */         
/* 424 */         if (((WarCivilization)((War)WarManager.lWars.get(key)).lAggressors.get(0)).iCivID == Game.player.iCivID) {
/* 425 */           alliesCall = DiplomacyManager.declareWar_AlliesAttacker(Game.player.iCivID, ((WarCivilization)((War)WarManager.lWars.get(key)).lDefenders.get(0)).iCivID);
/*     */           
/* 427 */           for (int m = alliesCall.size() - 1; m >= 0; m--) {
/* 428 */             for (int n = ((War)WarManager.lWars.get(key)).lAggressors.size() - 1; n >= 0; n--) {
/* 429 */               if (((WarCivilization)((War)WarManager.lWars.get(key)).lAggressors.get(n)).iCivID == ((Integer)alliesCall.get(m)).intValue()) {
/* 430 */                 alliesCall.remove(m);
/*     */                 
/*     */                 break;
/*     */               } 
/*     */             } 
/*     */           } 
/* 436 */         } else if (((WarCivilization)((War)WarManager.lWars.get(key)).lDefenders.get(0)).iCivID == Game.player.iCivID) {
/* 437 */           alliesCall_Right = DiplomacyManager.declareWar_AlliesDefender(((WarCivilization)((War)WarManager.lWars.get(key)).lAggressors.get(0)).iCivID, Game.player.iCivID);
/*     */ 
/*     */ 
/*     */           
/* 441 */           for (int m = alliesCall_Right.size() - 1; m >= 0; m--) {
/* 442 */             for (int n = ((War)WarManager.lWars.get(key)).lDefenders.size() - 1; n >= 0; n--) {
/* 443 */               if (((WarCivilization)((War)WarManager.lWars.get(key)).lDefenders.get(n)).iCivID == ((Integer)alliesCall_Right.get(m)).intValue()) {
/* 444 */                 alliesCall_Right.remove(m);
/*     */                 
/*     */                 break;
/*     */               } 
/*     */             } 
/*     */           } 
/*     */         } 
/* 451 */         if (!((War)WarManager.lWars.get(key)).isInThisWar(Game.player.iCivID)) {
/* 452 */           int alliesWidth = (menuWidth - paddingLeft * 2 - CFG.PADDING) / 2;
/* 453 */           int buttonH = CFG.BUTTON_HEIGHT3;
/*     */           
/* 455 */           int maxIconW_Intervene = ImageManager.getImage(Images.intervene).getWidth() + CFG.PADDING * 3;
/*     */           
/* 457 */           menuElements.add(new Text_StaticBG_ID_Image(Game.lang.get("InterveneInWar"), CFG.FONT_REGULAR_SMALL, maxIconW_Intervene, paddingLeft, buttonY, alliesWidth, buttonH, ((WarCivilization)((War)WarManager.lWars.get(key)).lAggressors.get(0)).iCivID, Images.intervene)
/*     */               {
/*     */                 public void actionElement() {
/* 460 */                   if (Game.menuManager.getVisibleInGame_PopUp() && MenuManager.IN_GAME_POP_UP_MENU_ID == 48 && InGame_Intervene.warKey.equals(InGame_War.key)) {
/* 461 */                     Game.menuManager.setVisibleInGame_PopUp(false);
/*     */                   } else {
/* 463 */                     InGame_Intervene.warKey = InGame_War.key;
/* 464 */                     Game.menuManager.rebuildInGame_Intervene(((WarCivilization)((War)WarManager.lWars.get(InGame_War.key)).lAggressors.get(0)).iCivID, ((WarCivilization)((War)WarManager.lWars.get(InGame_War.key)).lDefenders.get(0)).iCivID);
/*     */                   } 
/*     */                 }
/*     */ 
/*     */                 
/*     */                 public void buildElementHover() {
/* 470 */                   List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 471 */                   List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */                   
/* 473 */                   nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("InterveneInWar"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 474 */                   nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.intervene, CFG.PADDING, 0));
/* 475 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 476 */                   nData.clear();
/*     */                   
/*     */                   try {
/* 479 */                     nData.add(new MenuElement_HoverElement_Type_Button_TextBonusFlag(Game.lang.get("JoinAWarAgainst") + ": ", Game.getCiv(((WarCivilization)((War)WarManager.lWars.get(InGame_War.key)).lDefenders.get(0)).iCivID).getCivName(), ((WarCivilization)((War)WarManager.lWars.get(InGame_War.key)).lDefenders.get(0)).iCivID, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 480 */                     nElements.add(new MenuElement_HoverElement(nData));
/* 481 */                     nData.clear();
/* 482 */                   } catch (Exception exception) {}
/*     */ 
/*     */ 
/*     */                   
/* 486 */                   this.menuElementHover = new MenuElement_Hover(nElements);
/*     */                 }
/*     */               });
/*     */           
/* 490 */           menuElements.add(new Text_StaticBG_ID_Image(Game.lang.get("InterveneInWar"), CFG.FONT_REGULAR_SMALL, maxIconW_Intervene, paddingLeft + CFG.PADDING + alliesWidth, buttonY, alliesWidth, buttonH, ((WarCivilization)((War)WarManager.lWars.get(key)).lDefenders.get(0)).iCivID, Images.intervene)
/*     */               {
/*     */                 public void actionElement() {
/* 493 */                   if (Game.menuManager.getVisibleInGame_PopUp() && MenuManager.IN_GAME_POP_UP_MENU_ID == 48 && InGame_Intervene.warKey.equals(InGame_War.key)) {
/* 494 */                     Game.menuManager.setVisibleInGame_PopUp(false);
/*     */                   } else {
/* 496 */                     InGame_Intervene.warKey = InGame_War.key;
/* 497 */                     Game.menuManager.rebuildInGame_Intervene(((WarCivilization)((War)WarManager.lWars.get(InGame_War.key)).lDefenders.get(0)).iCivID, ((WarCivilization)((War)WarManager.lWars.get(InGame_War.key)).lAggressors.get(0)).iCivID);
/*     */                   } 
/*     */                 }
/*     */ 
/*     */                 
/*     */                 public void buildElementHover() {
/* 503 */                   List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 504 */                   List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */                   
/* 506 */                   nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("InterveneInWar"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 507 */                   nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.intervene, CFG.PADDING, 0));
/* 508 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 509 */                   nData.clear();
/*     */                   
/*     */                   try {
/* 512 */                     nData.add(new MenuElement_HoverElement_Type_Button_TextBonusFlag(Game.lang.get("JoinAWarAgainst") + ": ", Game.getCiv(((WarCivilization)((War)WarManager.lWars.get(InGame_War.key)).lAggressors.get(0)).iCivID).getCivName(), ((WarCivilization)((War)WarManager.lWars.get(InGame_War.key)).lAggressors.get(0)).iCivID, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 513 */                     nElements.add(new MenuElement_HoverElement(nData));
/* 514 */                     nData.clear();
/* 515 */                   } catch (Exception exception) {}
/*     */ 
/*     */ 
/*     */                   
/* 519 */                   this.menuElementHover = new MenuElement_Hover(nElements);
/*     */                 }
/*     */               });
/* 522 */           buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */         } 
/*     */         
/* 525 */         if (!alliesCall.isEmpty() || !alliesCall_Right.isEmpty() || ((War)WarManager.lWars.get(key)).lAggressors.size() > 1 || ((War)WarManager.lWars.get(key)).lDefenders.size() > 1) {
/* 526 */           menuElements.add(new Text_Title_v2Center(Game.lang.get("Allies"), -1, CFG.FONT_BOLD, Images.boxTitleBORDERWIDTH, buttonY, menuWidth - 3 - Images.boxTitleBORDERWIDTH * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 6));
/* 527 */           buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */           
/* 529 */           int tMenuElementsBefore = menuElements.size();
/* 530 */           int buttonYStart = buttonY;
/*     */           
/* 532 */           int alliesWidth = (menuWidth - paddingLeft * 2 - CFG.PADDING) / 2;
/* 533 */           int buttonH = CFG.BUTTON_HEIGHT3;
/*     */           
/* 535 */           if (((WarCivilization)((War)WarManager.lWars.get(key)).lAggressors.get(0)).iCivID == Game.player.iCivID && 
/* 536 */             !alliesCall.isEmpty()) {
/* 537 */             menuElements.add(new Text_StaticBG_ID_FlagCiv(Game.lang.get("CallAllies"), CFG.FONT_REGULAR_SMALL, CFG.PADDING * 2, paddingLeft, buttonY, alliesWidth, buttonH, Game.player.iCivID)
/*     */                 {
/*     */                   public void actionElement() {
/* 540 */                     if (Game.menuManager.getVisibleInGame_PopUp() && MenuManager.IN_GAME_POP_UP_MENU_ID == 37 && InGame_CallAllies.warKey.equals(InGame_War.key)) {
/* 541 */                       Game.menuManager.setVisibleInGame_PopUp(false);
/*     */                     } else {
/* 543 */                       InGame_CallAllies.warKey = InGame_War.key;
/* 544 */                       Game.menuManager.rebuildInGame_CallAllies(((WarCivilization)((War)WarManager.lWars.get(InGame_War.key)).lDefenders.get(0)).iCivID);
/*     */                     } 
/*     */                   }
/*     */ 
/*     */                   
/*     */                   public void buildElementHover() {
/* 550 */                     List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 551 */                     List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */                     
/* 553 */                     nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("CallAllies"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 554 */                     nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.alliance, CFG.PADDING, 0));
/* 555 */                     nElements.add(new MenuElement_HoverElement(nData));
/* 556 */                     nData.clear();
/*     */                     
/* 558 */                     this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */                   }
/*     */                 });
/* 561 */             buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */           } 
/*     */           
/*     */           int m;
/* 565 */           for (m = 1; m < ((War)WarManager.lWars.get(key)).lAggressors.size(); m++) {
/* 566 */             if (Game.getCiv(((WarCivilization)((War)WarManager.lWars.get(key)).lAggressors.get(m)).iCivID).getNumOfProvinces() > 0) {
/* 567 */               menuElements.add(new Text_StaticBG_ID_FlagCiv("" + Game.getCiv(((WarCivilization)((War)WarManager.lWars.get(key)).lAggressors.get(m)).iCivID).getCivName(), CFG.FONT_REGULAR_SMALL, CFG.PADDING * 2, paddingLeft, buttonY, alliesWidth, buttonH, ((WarCivilization)((War)WarManager.lWars.get(key)).lAggressors.get(m)).iCivID)
/*     */                   {
/*     */                     public void actionElement() {
/* 570 */                       if (Game.getCiv(getCurrent()).getCapitalProvinceID() >= 0 && Game.getProvince(Game.getCiv(getCurrent()).getCapitalProvinceID()).getCivID() == getCurrent()) {
/* 571 */                         if (Game.iActiveProvince >= 0 && Game.getProvince(Game.iActiveProvince).getCivID() == getCurrent()) {
/* 572 */                           Game.menuManager.rebuildInGame_Civ();
/*     */                         } else {
/*     */                           
/* 575 */                           Game.mapCoords.centerToProvinceID(Game.getCiv(getCurrent()).getCapitalProvinceID());
/*     */                           
/* 577 */                           Game.setActiveProvinceID(Game.getCiv(getCurrent()).getCapitalProvinceID());
/* 578 */                           ProvinceBorderManager.action.setProvinceID(Game.iActiveProvince);
/*     */                         } 
/*     */                       }
/*     */                     }
/*     */ 
/*     */                     
/*     */                     public void buildElementHover() {
/* 585 */                       this.menuElementHover = CivilizationRanking.getHover_CivilizationRanking_Short(getCurrent(), false, false);
/*     */                     }
/*     */                   });
/* 588 */               buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */             } 
/*     */           } 
/*     */           
/* 592 */           if (tMenuElementsBefore == menuElements.size()) {
/* 593 */             menuElements.add(new Text_StaticBG(Game.lang.get("None"), CFG.FONT_REGULAR, -1, paddingLeft, buttonY, alliesWidth, buttonH));
/* 594 */             buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */           } 
/*     */           
/* 597 */           buttonY = buttonYStart;
/* 598 */           tMenuElementsBefore = menuElements.size();
/*     */           
/* 600 */           if (((WarCivilization)((War)WarManager.lWars.get(key)).lDefenders.get(0)).iCivID == Game.player.iCivID && 
/* 601 */             !alliesCall_Right.isEmpty()) {
/* 602 */             menuElements.add(new Text_StaticBG_ID_FlagCiv(Game.lang.get("CallAllies"), CFG.FONT_REGULAR_SMALL, CFG.PADDING * 2, paddingLeft + CFG.PADDING + alliesWidth, buttonY, alliesWidth, buttonH, Game.player.iCivID)
/*     */                 {
/*     */                   public void actionElement() {
/* 605 */                     if (Game.menuManager.getVisibleInGame_PopUp() && MenuManager.IN_GAME_POP_UP_MENU_ID == 37 && InGame_CallAllies.warKey.equals(InGame_War.key)) {
/* 606 */                       Game.menuManager.setVisibleInGame_PopUp(false);
/*     */                     } else {
/* 608 */                       InGame_CallAllies.warKey = InGame_War.key;
/* 609 */                       Game.menuManager.rebuildInGame_CallAllies(((WarCivilization)((War)WarManager.lWars.get(InGame_War.key)).lAggressors.get(0)).iCivID);
/*     */                     } 
/*     */                   }
/*     */ 
/*     */                   
/*     */                   public void buildElementHover() {
/* 615 */                     List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 616 */                     List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */                     
/* 618 */                     nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("CallAllies"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 619 */                     nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.alliance, CFG.PADDING, 0));
/* 620 */                     nElements.add(new MenuElement_HoverElement(nData));
/* 621 */                     nData.clear();
/*     */                     
/* 623 */                     this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */                   }
/*     */                 });
/* 626 */             buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */           } 
/*     */ 
/*     */           
/* 630 */           for (m = 1; m < ((War)WarManager.lWars.get(key)).lDefenders.size(); m++) {
/* 631 */             if (Game.getCiv(((WarCivilization)((War)WarManager.lWars.get(key)).lDefenders.get(m)).iCivID).getNumOfProvinces() > 0) {
/* 632 */               menuElements.add(new Text_StaticBG_ID_FlagCiv("" + Game.getCiv(((WarCivilization)((War)WarManager.lWars.get(key)).lDefenders.get(m)).iCivID).getCivName(), CFG.FONT_REGULAR_SMALL, CFG.PADDING * 2, paddingLeft + CFG.PADDING + alliesWidth, buttonY, alliesWidth, buttonH, ((WarCivilization)((War)WarManager.lWars.get(key)).lDefenders.get(m)).iCivID)
/*     */                   {
/*     */                     public void actionElement() {
/* 635 */                       if (Game.getCiv(getCurrent()).getCapitalProvinceID() >= 0 && Game.getProvince(Game.getCiv(getCurrent()).getCapitalProvinceID()).getCivID() == getCurrent()) {
/* 636 */                         if (Game.iActiveProvince >= 0 && Game.getProvince(Game.iActiveProvince).getCivID() == getCurrent()) {
/* 637 */                           Game.menuManager.rebuildInGame_Civ();
/*     */                         } else {
/*     */                           
/* 640 */                           Game.mapCoords.centerToProvinceID(Game.getCiv(getCurrent()).getCapitalProvinceID());
/*     */                           
/* 642 */                           Game.setActiveProvinceID(Game.getCiv(getCurrent()).getCapitalProvinceID());
/* 643 */                           ProvinceBorderManager.action.setProvinceID(Game.iActiveProvince);
/*     */                         } 
/*     */                       }
/*     */                     }
/*     */ 
/*     */                     
/*     */                     public void buildElementHover() {
/* 650 */                       this.menuElementHover = CivilizationRanking.getHover_CivilizationRanking_Short(getCurrent(), false, false);
/*     */                     }
/*     */                   });
/* 653 */               buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */             } 
/*     */           } 
/*     */           
/* 657 */           if (tMenuElementsBefore == menuElements.size()) {
/* 658 */             menuElements.add(new Text_StaticBG(Game.lang.get("None"), CFG.FONT_REGULAR, -1, paddingLeft + CFG.PADDING + alliesWidth, buttonY, alliesWidth, buttonH));
/* 659 */             buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */           } 
/*     */         } 
/*     */         
/* 663 */         buttonY = 0;
/* 664 */         for (int j = 0, k = menuElements.size(); j < k; j++) {
/* 665 */           if (buttonY < ((MenuElement)menuElements.get(j)).getPosY() + ((MenuElement)menuElements.get(j)).getHeight() + CFG.PADDING) {
/* 666 */             buttonY = ((MenuElement)menuElements.get(j)).getPosY() + ((MenuElement)menuElements.get(j)).getHeight() + CFG.PADDING;
/*     */           }
/*     */         }
/*     */       
/*     */       }
/*     */     
/* 672 */     } catch (Exception ex) {
/* 673 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */     
/* 676 */     buttonY = 0;
/* 677 */     for (int i = 0, iSize = menuElements.size(); i < iSize; i++) {
/* 678 */       if (buttonY < ((MenuElement)menuElements.get(i)).getPosY() + ((MenuElement)menuElements.get(i)).getHeight() + CFG.PADDING) {
/* 679 */         buttonY = ((MenuElement)menuElements.get(i)).getPosY() + ((MenuElement)menuElements.get(i)).getHeight() + CFG.PADDING;
/*     */       }
/*     */     } 
/*     */     
/* 683 */     menuHeight = Math.max(menuMinHeight, buttonY);
/* 684 */     menuY = CFG.GAME_HEIGHT - Math.min(ImageManager.getImage(Images.warViewOver).getHeight() + CFG.PADDING * 2, menuHeight);
/*     */     
/* 686 */     menuElements.add(new Empty(0, 0, menuWidth, Math.max(buttonY, menuHeight)));
/*     */     
/* 688 */     menuHeight = Math.min(menuHeight, CFG.GAME_HEIGHT - menuY);
/*     */     
/* 690 */     String civLeft = "";
/* 691 */     String civRight = "";
/*     */     
/*     */     try {
/* 694 */       civLeft = Game.getCiv(((WarCivilization)((War)WarManager.lWars.get(key)).lAggressors.get(0)).iCivID).getCivName();
/* 695 */       civRight = Game.getCiv(((WarCivilization)((War)WarManager.lWars.get(key)).lDefenders.get(0)).iCivID).getCivName();
/* 696 */     } catch (Exception exception) {}
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 701 */     initMenu((MenuTitle)new MenuTitleIMG_War(tTitle, Game.lang.get("Attackers"), Game.lang.get("Defenders"), civLeft, civRight, false, false, Images.title580)
/*     */         {
/*     */           public void draw(SpriteBatch oSB, int nPosX, int nPosY, int nWidth, Status titleStatus) {
/* 704 */             super.draw(oSB, nPosX, nPosY, nWidth + Images.boxTitleBORDERWIDTH, titleStatus);
/*     */           }
/*     */ 
/*     */           
/*     */           public long getTime() {
/* 709 */             return InGame_War.lTime;
/*     */           }
/*     */         }menuX, menuY, menuWidth, menuHeight, menuElements, false, true);
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 716 */     DiplomacyManager.updateInAnimation();
/* 717 */     if (lTime + 60L >= CFG.currentTimeMillis) {
/* 718 */       iTranslateX = iTranslateX - CFG.BUTTON_WIDTH + (int)(CFG.BUTTON_WIDTH * (float)(CFG.currentTimeMillis - lTime) / 60.0F);
/* 719 */       iTranslateY += (int)(CFG.BUTTON_HEIGHT / 2.0F - (CFG.BUTTON_HEIGHT / 2) * (float)(CFG.currentTimeMillis - lTime) / 60.0F);
/*     */     } 
/*     */     
/* 722 */     Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() - getTitle().getHeight() + iTranslateY, getWidth() + Images.boxTitleBORDERWIDTH, getHeight() + getTitle().getHeight() + CFG.PADDING);
/* 723 */     Renderer.drawMenusBox(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth() + Images.boxTitleBORDERWIDTH, getHeight() + CFG.PADDING, false, Images.insideTop580, Images.insideBot580);
/* 724 */     ImageManager.getImage(Images.warViewOver).draw2(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), Math.min(getHeight(), ImageManager.getImage(Images.warViewOver).getHeight()));
/*     */     
/* 726 */     oSB.setColor(new Color(1.0F, 1.0F, 1.0F, 0.25F));
/* 727 */     sparksAnimation.draw2(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - Images.sparkHeight + iTranslateY, getWidth(), Images.sparkHeight);
/* 728 */     oSB.setColor(Color.WHITE);
/*     */     
/* 730 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setVisible(boolean visible) {
/* 735 */     super.setVisible(visible);
/* 736 */     lTime = CFG.currentTimeMillis;
/*     */   }
/*     */   
/*     */   public static void whitePeace(String key, boolean fromMulti, int fromCivID) {
/* 740 */     if (!fromMulti) {
/* 741 */       float tWarScore = (int)((War)WarManager.lWars.get(key)).warScore;
/*     */       
/* 743 */       if (((War)WarManager.lWars.get(key)).isDefender(fromCivID) || ((War)WarManager.lWars.get(key)).isAggressor(fromCivID)) {
/* 744 */         tWarScore = tWarScore * ((War)WarManager.lWars.get(key)).getWarScore_Side(fromCivID) * -1.0F;
/*     */       } else {
/*     */         return;
/*     */       } 
/*     */ 
/*     */ 
/*     */       
/* 751 */       if (tWarScore < GameValues.peace.WAR_WHITE_PEACE_MIN_WAR_SCORE) {
/*     */         return;
/*     */       }
/*     */ 
/*     */       
/* 756 */       int nCivID = ((WarCivilization)((War)WarManager.lWars.get(key)).lAggressors.get(0)).iCivID;
/* 757 */       int nCivID2 = ((WarCivilization)((War)WarManager.lWars.get(key)).lDefenders.get(0)).iCivID;
/*     */       
/* 759 */       if (SteamMultiManager.isHost()) {
/* 760 */         M_WhitePeace.serializeCommand(nCivID, nCivID2, false);
/*     */       } else {
/*     */         
/* 763 */         M_WhitePeace.serializeCommand(nCivID, nCivID2, true);
/*     */         
/*     */         return;
/*     */       } 
/*     */     } 
/* 768 */     int tCivID = ((WarCivilization)((War)WarManager.lWars.get(key)).lAggressors.get(0)).iCivID;
/* 769 */     int tCivID2 = ((WarCivilization)((War)WarManager.lWars.get(key)).lDefenders.get(0)).iCivID;
/*     */     
/* 771 */     if (DiplomacyManager.whitePeace(key) && (
/* 772 */       tCivID == Game.player.iCivID || tCivID2 == Game.player.iCivID)) {
/* 773 */       Game.menuManager.setVisibleInGame_War(false);
/* 774 */       Game.menuManager.rebuildInGame_Wars();
/*     */       
/* 776 */       InGame_Info.iCivID = tCivID;
/* 777 */       InGame_Info.iCivID2 = tCivID2;
/*     */       
/* 779 */       Game.menuManager.rebuildInGame_Info(Game.lang.get("WhitePeace"), Game_Calendar.getCurrentDate());
/* 780 */       InGame_Info.imgID = Images.infoDiplomacy;
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusInGame\InGame_War.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */