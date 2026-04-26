/*     */ package aoc.kingdoms.lukasz.menusInGame;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.map.army.ArmyManager;
/*     */ import aoc.kingdoms.lukasz.map.army.ArmyRegiment;
/*     */ import aoc.kingdoms.lukasz.map.battles.BattleManager;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu.MenuManager;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitle;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitleIMG;
/*     */ import aoc.kingdoms.lukasz.menu_element.Empty;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonArmyBattle;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonArmyBattle_Upgrade;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonArmyGeneral2_Armies;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonArmyIcon_Special;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonArmyNoGeneral2_Armies;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonStatsRectIMG_Active_Click;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonStatsRectIMG_Bonuses_Style;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Empty;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Image;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Line;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text_Desc;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.TextArmies;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_Title_v2Center;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Battle.InGame_Battlefield;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Court.InGame_CourtOptions2;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Info.InGame_Info;
/*     */ import aoc.kingdoms.lukasz.menusInGame.RecruitArmy.InGame_RecruitArmy;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ public class InGame_Armies
/*     */   extends Menu
/*     */ {
/*     */   protected static final int ANIMATION_TIME = 60;
/*  56 */   public static long lTime = 0L;
/*     */   
/*     */   public InGame_Armies(boolean noGenerals) {
/*  59 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  61 */     int paddingLeft = CFG.PADDING * 2;
/*  62 */     int titleHeight = ImageManager.getImage(Images.title2).getHeight();
/*     */     
/*  64 */     int menuWidth = ImageManager.getImage(Images.insideTop500).getWidth() - Images.boxTitleBORDERWIDTH * 2;
/*     */     
/*  66 */     int menuX = InGame_CourtOptions2.getOtherMenuPosX_2();
/*  67 */     int menuY = ImageManager.getImage(Images.flagBG).getHeight() + Renderer.boxBGExtraY + CFG.PADDING + ImageManager.getImage(Images.title1Red).getHeight();
/*     */     
/*  69 */     int buttonYPadding = CFG.PADDING;
/*  70 */     int buttonY = buttonYPadding;
/*  71 */     int buttonX = paddingLeft;
/*     */     
/*  73 */     int extraX = 0;
/*     */     
/*  75 */     int regimentsToUpgrade = ArmyManager.getRegimentsAvailableToUpgrade(Game.player.iCivID);
/*     */     
/*  77 */     int leftW = (menuWidth - paddingLeft * 2 - CFG.PADDING) * 3 / 5;
/*  78 */     int rightW = (menuWidth - paddingLeft * 2 - CFG.PADDING) * 2 / 5;
/*  79 */     int buttonH = CFG.isDesktop() ? CFG.BUTTON_HEIGHT3 : CFG.BUTTON_HEIGHT2;
/*     */     
/*  81 */     int maxIconWidth = ImageManager.getImage(Game_Calendar.IMG_MANPOWER).getWidth();
/*     */     
/*  83 */     menuElements.add(new ButtonStatsRectIMG_Active_Click(Game.lang.get("CreateNewArmy"), Game_Calendar.IMG_MANPOWER, buttonX + CFG.PADDING + rightW, buttonY, leftW, buttonH, maxIconWidth, 0, true)
/*     */         {
/*     */           public void actionElement() {
/*  86 */             Game.menuManager.setVisibleInGame_Armies(false);
/*  87 */             InGame_RecruitArmy.actionCreateNewArmy();
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/*  92 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  93 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/*  95 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("CreateNewArmy"), Colors.HOVER_GOLD));
/*  96 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Game_Calendar.IMG_MANPOWER, CFG.PADDING, 0));
/*  97 */             nElements.add(new MenuElement_HoverElement(nData));
/*  98 */             nData.clear();
/*     */             
/* 100 */             if (CFG.isDesktop()) {
/* 101 */               nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Shortcut") + ": ", CFG.FONT_REGULAR_SMALL, Colors.HOVER_LEFT));
/* 102 */               nData.add(new MenuElement_HoverElement_Type_Text("V", CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 103 */               nData.add(new MenuElement_HoverElement_Type_Image(Game_Calendar.IMG_MANPOWER, CFG.PADDING, 0));
/* 104 */               nElements.add(new MenuElement_HoverElement(nData));
/* 105 */               nData.clear();
/*     */             } 
/*     */             
/* 108 */             this.menuElementHover = new MenuElement_Hover(nElements, !CFG.isDesktop());
/*     */           }
/*     */         });
/*     */     
/* 112 */     menuElements.add(new ButtonStatsRectIMG_Active_Click(Game.lang.get("Back"), Game_Calendar.IMG_MANPOWER, buttonX, buttonY, rightW, buttonH, maxIconWidth, 0)
/*     */         {
/*     */           public void actionElement() {
/* 115 */             InGame.action3();
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 120 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 121 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 123 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("Back"), Colors.HOVER_GOLD));
/* 124 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Game_Calendar.IMG_MANPOWER, CFG.PADDING, 0));
/* 125 */             nElements.add(new MenuElement_HoverElement(nData));
/* 126 */             nData.clear();
/*     */             
/* 128 */             this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */           }
/*     */         });
/* 131 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */ 
/*     */     
/* 134 */     menuElements.add(new Text_Title_v2Center(Game.lang.get("AvailableUpgrades"), -1, Images.boxTitleBORDERWIDTH, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 6));
/* 135 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/* 137 */     if (regimentsToUpgrade == 0) {
/* 138 */       menuElements.add(new Text_StaticBG(Game.lang.get("None"), CFG.FONT_REGULAR, -1, paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.BUTTON_HEIGHT2)
/*     */           {
/*     */             public void buildElementHover() {
/* 141 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 142 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */               
/* 144 */               nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("LandUnits"), Colors.HOVER_GOLD));
/* 145 */               nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Game_Calendar.IMG_MANPOWER, CFG.PADDING, 0));
/* 146 */               nElements.add(new MenuElement_HoverElement(nData));
/* 147 */               nData.clear();
/*     */               
/* 149 */               this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */             }
/*     */ 
/*     */             
/*     */             public void actionElement() {
/* 154 */               if (Game.menuManager.getVisibleInGame_RecruitArmy()) {
/* 155 */                 Game.menuManager.setVisibleInGame_RecruitArmy(false);
/*     */               } else {
/*     */                 
/* 158 */                 if (Game.menuManager.getVisibleInGame_Armies()) {
/* 159 */                   Game.menuManager.setVisibleInGame_Armies(false);
/*     */                 }
/*     */                 
/* 162 */                 Game.menuManager.rebuildInGame_RecruitArmy();
/* 163 */                 Game.menuManager.setVisibleInGame_RecruitArmy(true);
/*     */               } 
/*     */             }
/*     */           });
/* 167 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     } else {
/*     */       
/* 170 */       menuElements.add(new ButtonStatsRectIMG_Bonuses_Style(Game.lang
/* 171 */             .get("UpgradeAllRegiments") + ": ", "" + regimentsToUpgrade, Game_Calendar.IMG_MANPOWER, paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.BUTTON_HEIGHT3, 
/*     */ 
/*     */             
/* 174 */             ImageManager.getImage(Images.battleWidth).getWidth())
/*     */           {
/*     */             public Color getColorBonus() {
/* 177 */               return Colors.HOVER_GOLD;
/*     */             }
/*     */ 
/*     */             
/*     */             public void buildElementHover() {
/* 182 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 183 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */ 
/*     */               
/* 186 */               nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("UpgradeAllRegiments"), Colors.HOVER_GOLD));
/* 187 */               nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.upgrade, CFG.PADDING, 0));
/* 188 */               nElements.add(new MenuElement_HoverElement(nData));
/* 189 */               nData.clear();
/*     */               
/* 191 */               int tNumOfRegiments = ArmyManager.getRegimentsAvailableToUpgrade(Game.player.iCivID);
/*     */               
/* 193 */               nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("AvailableUpgrades") + ": ", CFG.FONT_REGULAR_SMALL));
/* 194 */               nData.add(new MenuElement_HoverElement_Type_Text("" + tNumOfRegiments, Colors.HOVER_GOLD));
/* 195 */               nData.add(new MenuElement_HoverElement_Type_Image(Game_Calendar.IMG_MANPOWER, CFG.PADDING, 0));
/* 196 */               nElements.add(new MenuElement_HoverElement(nData));
/* 197 */               nData.clear();
/*     */               
/* 199 */               nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Cost") + ": ", CFG.FONT_REGULAR_SMALL));
/* 200 */               nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(ArmyManager.getUpgradeRegimentCost(Game.player.iCivID) * tNumOfRegiments, 10), Colors.HOVER_GOLD));
/* 201 */               nData.add(new MenuElement_HoverElement_Type_Image(Images.gold, CFG.PADDING, 0));
/* 202 */               nElements.add(new MenuElement_HoverElement(nData));
/* 203 */               nData.clear();
/*     */               
/* 205 */               nData.add(new MenuElement_HoverElement_Type_Text(" = " + Game.lang.get("NumberOfRegiments") + " * " + CFG.getPrecision2(ArmyManager.getUpgradeRegimentCost(Game.player.iCivID), 100), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/* 206 */               nElements.add(new MenuElement_HoverElement(nData, false));
/* 207 */               nData.clear();
/*     */               
/* 209 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*     */             }
/*     */ 
/*     */             
/*     */             public void actionElement() {
/* 214 */               if ((Game.getCiv(Game.player.iCivID)).fGold < ArmyManager.getUpgradeRegimentCost(Game.player.iCivID)) {
/* 215 */                 Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientGold") + ": ", CFG.getPrecision2(ArmyManager.getUpgradeRegimentCost(Game.player.iCivID), 100), Images.gold);
/*     */               } else {
/*     */                 
/* 218 */                 int tNum = ArmyManager.upgradeAllArmies(Game.player.iCivID);
/*     */                 
/* 220 */                 InGame_Info.iCivID = Game.player.iCivID;
/* 221 */                 InGame_Info.iCivID2 = 0;
/*     */                 
/* 223 */                 Game.menuManager.rebuildInGame_Info(Game.getCiv(Game.player.iCivID).getCivName(), Game.lang.get("RegimentsUpgraded") + ": " + tNum);
/* 224 */                 InGame_Info.imgID = Images.infoCrown;
/*     */                 
/* 226 */                 Game.menuManager.rebuildInGame_Armies(false, true);
/* 227 */                 Game.menuManager.setVisibleInGame_Armies(true);
/* 228 */                 InGame_Armies.lTime = 0L;
/*     */               } 
/*     */             }
/*     */           });
/* 232 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */       
/* 234 */       menuElements.add(new ButtonStatsRectIMG_Bonuses_Style(Game.lang
/* 235 */             .get("Regiments") + ": ", "" + regimentsToUpgrade, Game_Calendar.IMG_MANPOWER, paddingLeft, buttonY, (menuWidth - paddingLeft * 2 - CFG.PADDING) / 2, CFG.BUTTON_HEIGHT3, 
/*     */ 
/*     */             
/* 238 */             ImageManager.getImage(Images.battleWidth).getWidth())
/*     */           {
/*     */             public Color getColorBonus() {
/* 241 */               return Colors.HOVER_GOLD;
/*     */             }
/*     */ 
/*     */             
/*     */             public void buildElementHover() {
/* 246 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 247 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */ 
/*     */               
/* 250 */               nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("UpgradeAllRegiments"), Colors.HOVER_GOLD));
/* 251 */               nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.upgrade, CFG.PADDING, 0));
/* 252 */               nElements.add(new MenuElement_HoverElement(nData));
/* 253 */               nData.clear();
/*     */               
/* 255 */               int tNumOfRegiments = ArmyManager.getRegimentsAvailableToUpgrade(Game.player.iCivID);
/*     */               
/* 257 */               nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("AvailableUpgrades") + ": ", CFG.FONT_REGULAR_SMALL));
/* 258 */               nData.add(new MenuElement_HoverElement_Type_Text("" + tNumOfRegiments, Colors.HOVER_GOLD));
/* 259 */               nData.add(new MenuElement_HoverElement_Type_Image(Game_Calendar.IMG_MANPOWER, CFG.PADDING, 0));
/* 260 */               nElements.add(new MenuElement_HoverElement(nData));
/* 261 */               nData.clear();
/*     */               
/* 263 */               nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Cost") + ": ", CFG.FONT_REGULAR_SMALL));
/* 264 */               nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(ArmyManager.getUpgradeRegimentCost(Game.player.iCivID) * tNumOfRegiments, 10), Colors.HOVER_GOLD));
/* 265 */               nData.add(new MenuElement_HoverElement_Type_Image(Images.gold, CFG.PADDING, 0));
/* 266 */               nElements.add(new MenuElement_HoverElement(nData));
/* 267 */               nData.clear();
/*     */               
/* 269 */               nData.add(new MenuElement_HoverElement_Type_Text(" = " + Game.lang.get("NumberOfRegiments") + " * " + CFG.getPrecision2(ArmyManager.getUpgradeRegimentCost(Game.player.iCivID), 100), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/* 270 */               nElements.add(new MenuElement_HoverElement(nData, false));
/* 271 */               nData.clear();
/*     */               
/* 273 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*     */             }
/*     */ 
/*     */             
/*     */             public void actionElement() {
/* 278 */               if ((Game.getCiv(Game.player.iCivID)).fGold < ArmyManager.getUpgradeRegimentCost(Game.player.iCivID)) {
/* 279 */                 Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientGold") + ": ", CFG.getPrecision2(ArmyManager.getUpgradeRegimentCost(Game.player.iCivID), 100), Images.gold);
/*     */               } else {
/*     */                 
/* 282 */                 int tNum = ArmyManager.upgradeAllArmies(Game.player.iCivID);
/*     */                 
/* 284 */                 InGame_Info.iCivID = Game.player.iCivID;
/* 285 */                 InGame_Info.iCivID2 = 0;
/*     */                 
/* 287 */                 Game.menuManager.rebuildInGame_Info(Game.getCiv(Game.player.iCivID).getCivName(), Game.lang.get("RegimentsUpgraded") + ": " + tNum);
/* 288 */                 InGame_Info.imgID = Images.infoCrown;
/*     */                 
/* 290 */                 Game.menuManager.rebuildInGame_Armies(false, true);
/* 291 */                 Game.menuManager.setVisibleInGame_Armies(true);
/* 292 */                 InGame_Armies.lTime = 0L;
/*     */               } 
/*     */             }
/*     */           });
/* 296 */       menuElements.add(new ButtonStatsRectIMG_Bonuses_Style(Game.lang
/* 297 */             .get("Cost") + ": ", "" + 
/* 298 */             CFG.getPrecision2(ArmyManager.getUpgradeRegimentCost(Game.player.iCivID) * regimentsToUpgrade, 10), Images.gold, paddingLeft + CFG.PADDING + (menuWidth - paddingLeft * 2 - CFG.PADDING) / 2, buttonY, (menuWidth - paddingLeft * 2 - CFG.PADDING) / 2, CFG.BUTTON_HEIGHT3, 
/*     */             
/* 300 */             ImageManager.getImage(Images.battleWidth).getWidth())
/*     */           {
/*     */             public Color getColorBonus() {
/* 303 */               return Colors.HOVER_GOLD;
/*     */             }
/*     */ 
/*     */             
/*     */             public void buildElementHover() {
/* 308 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 309 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */ 
/*     */               
/* 312 */               nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("UpgradeAllRegiments"), Colors.HOVER_GOLD));
/* 313 */               nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.upgrade, CFG.PADDING, 0));
/* 314 */               nElements.add(new MenuElement_HoverElement(nData));
/* 315 */               nData.clear();
/*     */               
/* 317 */               int tNumOfRegiments = ArmyManager.getRegimentsAvailableToUpgrade(Game.player.iCivID);
/*     */               
/* 319 */               nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("AvailableUpgrades") + ": ", CFG.FONT_REGULAR_SMALL));
/* 320 */               nData.add(new MenuElement_HoverElement_Type_Text("" + tNumOfRegiments, Colors.HOVER_GOLD));
/* 321 */               nData.add(new MenuElement_HoverElement_Type_Image(Game_Calendar.IMG_MANPOWER, CFG.PADDING, 0));
/* 322 */               nElements.add(new MenuElement_HoverElement(nData));
/* 323 */               nData.clear();
/*     */               
/* 325 */               nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Cost") + ": ", CFG.FONT_REGULAR_SMALL));
/* 326 */               nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(ArmyManager.getUpgradeRegimentCost(Game.player.iCivID) * tNumOfRegiments, 10), Colors.HOVER_GOLD));
/* 327 */               nData.add(new MenuElement_HoverElement_Type_Image(Images.gold, CFG.PADDING, 0));
/* 328 */               nElements.add(new MenuElement_HoverElement(nData));
/* 329 */               nData.clear();
/*     */               
/* 331 */               nData.add(new MenuElement_HoverElement_Type_Text(" = " + Game.lang.get("NumberOfRegiments") + " * " + CFG.getPrecision2(ArmyManager.getUpgradeRegimentCost(Game.player.iCivID), 100), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/* 332 */               nElements.add(new MenuElement_HoverElement(nData, false));
/* 333 */               nData.clear();
/*     */               
/* 335 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*     */             }
/*     */ 
/*     */             
/*     */             public void actionElement() {
/* 340 */               if ((Game.getCiv(Game.player.iCivID)).fGold < ArmyManager.getUpgradeRegimentCost(Game.player.iCivID)) {
/* 341 */                 Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientGold") + ": ", CFG.getPrecision2(ArmyManager.getUpgradeRegimentCost(Game.player.iCivID), 100), Images.gold);
/*     */               } else {
/*     */                 
/* 344 */                 int tNum = ArmyManager.upgradeAllArmies(Game.player.iCivID);
/*     */                 
/* 346 */                 InGame_Info.iCivID = Game.player.iCivID;
/* 347 */                 InGame_Info.iCivID2 = 0;
/*     */                 
/* 349 */                 Game.menuManager.rebuildInGame_Info(Game.getCiv(Game.player.iCivID).getCivName(), Game.lang.get("RegimentsUpgraded") + ": " + tNum);
/* 350 */                 InGame_Info.imgID = Images.infoCrown;
/*     */                 
/* 352 */                 Game.menuManager.rebuildInGame_Armies(false, true);
/* 353 */                 Game.menuManager.setVisibleInGame_Armies(true);
/* 354 */                 InGame_Armies.lTime = 0L;
/*     */               } 
/*     */             }
/*     */           });
/* 358 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     } 
/*     */ 
/*     */     
/* 362 */     menuElements.add(new Text_Title_v2Center(Game.lang.get("Armies"), -1, Images.boxTitleBORDERWIDTH, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 6));
/* 363 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/* 365 */     menuElements.add(new ButtonStatsRectIMG_Bonuses_Style(Game.lang
/* 366 */           .get("MilitaryAcademy") + ": ", "" + 
/* 367 */           Game.getCiv(Game.player.iCivID).getMilitaryAcademyLevel() + " / " + Game.getMilitaryAcademy_MaxLvl(Game.player.iCivID), Game_Calendar.IMG_MANPOWER, paddingLeft, buttonY, menuWidth - paddingLeft * 2, buttonH, 
/*     */           
/* 369 */           ImageManager.getImage(Images.battleWidth).getWidth())
/*     */         {
/*     */           public Color getColorBonus() {
/* 372 */             return Colors.HOVER_GOLD;
/*     */           }
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 377 */             if (Game.getCiv(Game.player.iCivID).getMilitaryAcademyLevel() >= Game.getMilitaryAcademy_MaxLvl(Game.player.iCivID)) {
/* 378 */               Game.menuManager.addToastInsufficient(Game.lang.get("MaximumLevel") + ": ", "" + Game.getCiv(Game.player.iCivID).getMilitaryAcademyLevel() + " / " + Game.getMilitaryAcademy_MaxLvl(Game.player.iCivID), Game_Calendar.IMG_MANPOWER);
/*     */             
/*     */             }
/* 381 */             else if (Game.menuManager.getVisibleInGame_PopUp() && MenuManager.IN_GAME_POP_UP_MENU_ID == 2) {
/* 382 */               Game.menuManager.setVisibleInGame_PopUp(false);
/*     */             } else {
/* 384 */               Game.menuManager.rebuildInGame_UpgradeMilitaryAcademy();
/*     */             } 
/*     */           }
/*     */ 
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 391 */             this.menuElementHover = InGame_RecruitArmy.getHoverMilitaryAcademy();
/*     */           }
/*     */         });
/* 394 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/* 396 */     menuElements.add(new ButtonStatsRectIMG_Bonuses_Style(Game.lang
/* 397 */           .get("BattleWidth") + ": ", "" + 
/* 398 */           BattleManager.getBattleWidth(Game.player.iCivID) + " / " + GameValues.battle.BATTLE_MAX_BATTLE_WIDTH, Images.battleWidth, paddingLeft, buttonY, (menuWidth - paddingLeft * 2 - CFG.PADDING) / 2, CFG.BUTTON_HEIGHT3, 
/*     */           
/* 400 */           ImageManager.getImage(Images.battleWidth).getWidth())
/*     */         {
/*     */           public Color getColorBonus() {
/* 403 */             return Colors.HOVER_GOLD;
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 408 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 409 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 411 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("BattleWidth") + ": "));
/* 412 */             nData.add(new MenuElement_HoverElement_Type_TextTitle("" + BattleManager.getBattleWidth(Game.player.iCivID) + " / " + GameValues.battle.BATTLE_MAX_BATTLE_WIDTH, Colors.HOVER_GOLD));
/* 413 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle(Images.battleWidth, CFG.PADDING, 0));
/* 414 */             nElements.add(new MenuElement_HoverElement(nData));
/* 415 */             nData.clear();
/*     */             
/* 417 */             nData.add(new MenuElement_HoverElement_Type_Line());
/* 418 */             nElements.add(new MenuElement_HoverElement(nData));
/* 419 */             nData.clear();
/*     */             
/* 421 */             nData.add(new MenuElement_HoverElement_Type_Text_Desc(Game.lang.get("BattleWidthRefersToTheNumberOfUnitsThatCanBeDeployedInAFormationOnTheBattlefield"), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 422 */             nElements.add(new MenuElement_HoverElement(nData));
/* 423 */             nData.clear();
/*     */             
/* 425 */             nData.add(new MenuElement_HoverElement_Type_Empty());
/* 426 */             nElements.add(new MenuElement_HoverElement(nData));
/* 427 */             nData.clear();
/*     */             
/* 429 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("ArmyDeployment"), Colors.HOVER_GOLD));
/* 430 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.battleWidth, CFG.PADDING, 0));
/* 431 */             nElements.add(new MenuElement_HoverElement(nData));
/* 432 */             nData.clear();
/*     */             
/* 434 */             this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */           }
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 439 */             if ((Game.getCiv(Game.player.iCivID)).iArmyPositionSize > 0) {
/*     */               try {
/* 441 */                 if (Game.menuManager.getVisibleInGame_PopUp() && MenuManager.IN_GAME_POP_UP_MENU_ID == 51) {
/* 442 */                   Game.menuManager.setVisibleInGame_PopUp(false);
/*     */                 } else {
/*     */                   
/* 445 */                   InGame_Battlefield.armyDivision = Game.getProvince(Game.getCiv(Game.player.iCivID).getArmyPosition(0)).getArmy(Game.getCiv(Game.player.iCivID).getArmyPositionKey(0));
/* 446 */                   if (InGame_Battlefield.armyDivision != null) {
/* 447 */                     Game.menuManager.rebuildInGame_Battlefield();
/*     */                   } else {
/* 449 */                     Game.menuManager.setVisibleInGame_PopUp(false);
/*     */                   } 
/*     */                 } 
/* 452 */               } catch (Exception ex) {
/* 453 */                 CFG.exceptionStack(ex);
/*     */               } 
/*     */             }
/*     */           }
/*     */         });
/* 458 */     menuElements.add(new ButtonStatsRectIMG_Bonuses_Style(Game.lang
/* 459 */           .get("Discipline") + ": ", "" + 
/* 460 */           CFG.getPrecision2((Game.getCiv(Game.player.iCivID)).civBonuses.Discipline * 100.0F, 10) + "%", Images.discipline, paddingLeft + CFG.PADDING + (menuWidth - paddingLeft * 2 - CFG.PADDING) / 2, buttonY, (menuWidth - paddingLeft * 2 - CFG.PADDING) / 2, CFG.BUTTON_HEIGHT3, 
/*     */           
/* 462 */           ImageManager.getImage(Images.battleWidth).getWidth())
/*     */         {
/*     */           public Color getColorBonus() {
/* 465 */             return Colors.HOVER_GOLD;
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 470 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 471 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 473 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Discipline") + ": "));
/* 474 */             nData.add(new MenuElement_HoverElement_Type_TextTitle("" + CFG.getPrecision2((Game.getCiv(Game.player.iCivID)).civBonuses.Discipline * 100.0F, 10) + "%", Colors.HOVER_GOLD));
/* 475 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle(Images.discipline, CFG.PADDING, 0));
/* 476 */             nElements.add(new MenuElement_HoverElement(nData));
/* 477 */             nData.clear();
/*     */             
/* 479 */             nData.add(new MenuElement_HoverElement_Type_Line());
/* 480 */             nElements.add(new MenuElement_HoverElement(nData));
/* 481 */             nData.clear();
/*     */             
/* 483 */             nData.add(new MenuElement_HoverElement_Type_Text_Desc(Game.lang.get("DisciplineSignifiesOrganizationAndCoordinationOfTheArmyInBattleIncreasingUnitsAttack"), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 484 */             nElements.add(new MenuElement_HoverElement(nData));
/* 485 */             nData.clear();
/*     */             
/* 487 */             nData.add(new MenuElement_HoverElement_Type_Empty());
/* 488 */             nElements.add(new MenuElement_HoverElement(nData));
/* 489 */             nData.clear();
/*     */             
/* 491 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("LandUnits"), Colors.HOVER_GOLD));
/* 492 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Game_Calendar.IMG_MANPOWER, CFG.PADDING, 0));
/* 493 */             nElements.add(new MenuElement_HoverElement(nData));
/* 494 */             nData.clear();
/*     */             
/* 496 */             this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */           }
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 501 */             if (Game.menuManager.getVisibleInGame_RecruitArmy()) {
/* 502 */               Game.menuManager.setVisibleInGame_RecruitArmy(false);
/*     */             } else {
/*     */               
/* 505 */               if (Game.menuManager.getVisibleInGame_Armies()) {
/* 506 */                 Game.menuManager.setVisibleInGame_Armies(false);
/*     */               }
/*     */               
/* 509 */               Game.menuManager.rebuildInGame_RecruitArmy();
/* 510 */               Game.menuManager.setVisibleInGame_RecruitArmy(true);
/*     */             } 
/*     */           }
/*     */         });
/* 514 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 547 */     if ((Game.getCiv(Game.player.iCivID)).iArmyPositionSize == 0) {
/* 548 */       menuElements.add(new Text_StaticBG(Game.lang.get("ArmyNotFound") + ".", CFG.FONT_REGULAR_SMALL, -1, paddingLeft + extraX, buttonY, menuWidth - paddingLeft * 2, ImageManager.getImage(Images.generalFrameBattle).getHeight() + CFG.TEXT_HEIGHT + CFG.PADDING * 2));
/* 549 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */     } else {
/*     */       
/* 552 */       buttonX = paddingLeft;
/*     */ 
/*     */       
/* 555 */       List<SortedArmies> toSort = new ArrayList<>();
/* 556 */       List<SortedArmies> sortedArmies = new ArrayList<>();
/*     */       
/* 558 */       for (int j = 0; j < (Game.getCiv(Game.player.iCivID)).iArmyPositionSize; j++) {
/* 559 */         int nProvinceID = Game.getCiv(Game.player.iCivID).getArmyPosition(j);
/*     */         
/* 561 */         if (nProvinceID >= 0) {
/* 562 */           for (int n = Game.getProvince(nProvinceID).getArmySize() - 1; n >= 0; n--) {
/* 563 */             if ((Game.getProvince(nProvinceID).getArmy(n)).civID == Game.player.iCivID && 
/* 564 */               Game.getCiv(Game.player.iCivID).getArmyPositionKey(j).equals((Game.getProvince(nProvinceID).getArmy(n)).key)) {
/* 565 */               toSort.add(new SortedArmies(nProvinceID, n, getSortKey((Game.getProvince(nProvinceID).getArmy(n)).key)));
/*     */             }
/*     */           } 
/*     */         }
/*     */       } 
/*     */ 
/*     */ 
/*     */       
/* 573 */       if (noGenerals) {
/* 574 */         List<SortedArmies> toAddTemp = new ArrayList<>();
/*     */         
/* 576 */         while (toSort.size() > 0) {
/* 577 */           int addID = 0;
/*     */           
/* 579 */           for (int n = 1, i1 = toSort.size(); n < i1; n++) {
/* 580 */             if (((SortedArmies)toSort.get(addID)).sortKey > ((SortedArmies)toSort.get(n)).sortKey) {
/* 581 */               addID = n;
/*     */             }
/*     */           } 
/*     */           
/* 585 */           if ((Game.getProvince(((SortedArmies)toSort.get(addID)).iProvinceID).getArmy(((SortedArmies)toSort.get(addID)).iArmyID)).armyGeneral == null) {
/* 586 */             sortedArmies.add(toSort.get(addID));
/*     */           } else {
/*     */             
/* 589 */             toAddTemp.add(toSort.get(addID));
/*     */           } 
/*     */           
/* 592 */           toSort.remove(addID);
/*     */         } 
/*     */         
/* 595 */         while (toAddTemp.size() > 0) {
/* 596 */           sortedArmies.add(toAddTemp.get(0));
/* 597 */           toAddTemp.remove(0);
/*     */         } 
/*     */       } else {
/*     */         
/* 601 */         while (toSort.size() > 0) {
/* 602 */           int addID = 0;
/*     */           
/* 604 */           for (int n = 1, i1 = toSort.size(); n < i1; n++) {
/* 605 */             if (((SortedArmies)toSort.get(addID)).sortKey > ((SortedArmies)toSort.get(n)).sortKey) {
/* 606 */               addID = n;
/*     */             }
/*     */           } 
/*     */           
/* 610 */           sortedArmies.add(toSort.get(addID));
/* 611 */           toSort.remove(addID);
/*     */         } 
/*     */       } 
/*     */       
/* 615 */       int pinH = (ButtonArmyBattle.getButtonHeight() - CFG.PADDING) / 2;
/*     */       
/* 617 */       for (int k = 0, m = sortedArmies.size(); k < m; k++) {
/* 618 */         int tTitleY = buttonY;
/*     */         
/* 620 */         buttonY += CFG.TEXT_HEIGHT + CFG.PADDING * 6;
/* 621 */         buttonX += CFG.PADDING;
/*     */         
/* 623 */         if ((Game.getProvince(((SortedArmies)sortedArmies.get(k)).iProvinceID).getArmy(((SortedArmies)sortedArmies.get(k)).iArmyID)).armyGeneral == null) {
/* 624 */           menuElements.add(new ButtonArmyNoGeneral2_Armies(Game.lang.get("NoGeneral"), Game.player.iCivID, buttonX + extraX, buttonY, 
/* 625 */                 (Game.getProvince(((SortedArmies)sortedArmies.get(k)).iProvinceID).getArmy(((SortedArmies)sortedArmies.get(k)).iArmyID)).key, (Game.getProvince(((SortedArmies)sortedArmies.get(k)).iProvinceID).getArmy(((SortedArmies)sortedArmies.get(k)).iArmyID)).civID, ((SortedArmies)sortedArmies.get(k)).iProvinceID));
/*     */         } else {
/*     */           
/* 628 */           menuElements.add(new ButtonArmyGeneral2_Armies((Game.getProvince(((SortedArmies)sortedArmies.get(k)).iProvinceID).getArmy(((SortedArmies)sortedArmies.get(k)).iArmyID)).armyGeneral.n, 
/* 629 */                 (Game.getProvince(((SortedArmies)sortedArmies.get(k)).iProvinceID).getArmy(((SortedArmies)sortedArmies.get(k)).iArmyID)).civID, 
/* 630 */                 (Game.getProvince(((SortedArmies)sortedArmies.get(k)).iProvinceID).getArmy(((SortedArmies)sortedArmies.get(k)).iArmyID)).armyGeneral.getAttack(), 
/* 631 */                 (Game.getProvince(((SortedArmies)sortedArmies.get(k)).iProvinceID).getArmy(((SortedArmies)sortedArmies.get(k)).iArmyID)).armyGeneral.getDefense(), buttonX + extraX, buttonY, 
/*     */                 
/* 633 */                 (Game.getProvince(((SortedArmies)sortedArmies.get(k)).iProvinceID).getArmy(((SortedArmies)sortedArmies.get(k)).iArmyID)).armyGeneral.g, 
/* 634 */                 (Game.getProvince(((SortedArmies)sortedArmies.get(k)).iProvinceID).getArmy(((SortedArmies)sortedArmies.get(k)).iArmyID)).armyGeneral.d, 
/* 635 */                 (Game.getProvince(((SortedArmies)sortedArmies.get(k)).iProvinceID).getArmy(((SortedArmies)sortedArmies.get(k)).iArmyID)).armyGeneral.m, 
/* 636 */                 (Game.getProvince(((SortedArmies)sortedArmies.get(k)).iProvinceID).getArmy(((SortedArmies)sortedArmies.get(k)).iArmyID)).armyGeneral.y, 
/* 637 */                 (Game.getProvince(((SortedArmies)sortedArmies.get(k)).iProvinceID).getArmy(((SortedArmies)sortedArmies.get(k)).iArmyID)).key, (Game.getProvince(((SortedArmies)sortedArmies.get(k)).iProvinceID).getArmy(((SortedArmies)sortedArmies.get(k)).iArmyID)).civID, ((SortedArmies)sortedArmies.get(k)).iProvinceID, 
/* 638 */                 (Game.getProvince(((SortedArmies)sortedArmies.get(k)).iProvinceID).getArmy(((SortedArmies)sortedArmies.get(k)).iArmyID)).armyGeneral.sI, 
/* 639 */                 (Game.getProvince(((SortedArmies)sortedArmies.get(k)).iProvinceID).getArmy(((SortedArmies)sortedArmies.get(k)).iArmyID)).armyGeneral.getCombatExperience()));
/*     */         } 
/* 641 */         buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */         
/* 643 */         menuElements.add(new ButtonArmyIcon_Special(Images.pin, buttonX, buttonY, Game.player.isPinned((Game.getProvince(((SortedArmies)sortedArmies.get(k)).iProvinceID).getArmy(((SortedArmies)sortedArmies.get(k)).iArmyID)).key), (Game.getProvince(((SortedArmies)sortedArmies.get(k)).iProvinceID).getArmy(((SortedArmies)sortedArmies.get(k)).iArmyID)).key, pinH)
/*     */             {
/*     */               public int getImageID() {
/* 646 */                 return Images.pin;
/*     */               }
/*     */ 
/*     */               
/*     */               public void actionElement() {
/* 651 */                 this.checkbox = !this.checkbox;
/* 652 */                 Game.player.actionPinArmy(this.armyKey);
/*     */                 
/* 654 */                 Game.menuManager.rebuildInGame_Right();
/*     */               }
/*     */ 
/*     */               
/*     */               public void buildElementHover() {
/* 659 */                 List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 660 */                 List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */                 
/* 662 */                 nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("Pin"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 663 */                 nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.pin, CFG.PADDING, 0));
/* 664 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 665 */                 nData.clear();
/*     */                 
/* 667 */                 this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */               }
/*     */ 
/*     */               
/*     */               protected void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 672 */                 if (!this.checkbox) {
/* 673 */                   if (getIsHovered()) {
/* 674 */                     oSB.setColor(new Color(1.0F, 1.0F, 1.0F, 0.75F));
/*     */                   } else {
/* 676 */                     oSB.setColor(new Color(1.0F, 1.0F, 1.0F, 0.25F));
/*     */                   } 
/*     */                 }
/*     */                 
/* 680 */                 super.drawText(oSB, iTranslateX, iTranslateY, isActive);
/* 681 */                 oSB.setColor(Color.WHITE);
/*     */               }
/*     */             });
/* 684 */         menuElements.add(new ButtonArmyIcon_Special(Images.center, buttonX, buttonY + CFG.PADDING + pinH, Game.player.isPinned((Game.getProvince(((SortedArmies)sortedArmies.get(k)).iProvinceID).getArmy(((SortedArmies)sortedArmies.get(k)).iArmyID)).key), (Game.getProvince(((SortedArmies)sortedArmies.get(k)).iProvinceID).getArmy(((SortedArmies)sortedArmies.get(k)).iArmyID)).key, pinH)
/*     */             {
/*     */               public int getImageID() {
/* 687 */                 return Images.center;
/*     */               }
/*     */ 
/*     */               
/*     */               public void actionElement() {
/* 692 */                 Game.ArmyPos nArmyPos = Game.findArmy_FullCheck(Game.player.iCivID, this.armyKey);
/*     */                 
/* 694 */                 if (nArmyPos != null) {
/* 695 */                   Game.mapCoords.centerToProvinceID(nArmyPos.iProvinceID);
/*     */                 }
/*     */               }
/*     */ 
/*     */               
/*     */               public void buildElementHover() {
/* 701 */                 List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 702 */                 List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */                 
/* 704 */                 nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("CenterToProvince"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 705 */                 nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.center, CFG.PADDING, 0));
/* 706 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 707 */                 nData.clear();
/*     */                 
/* 709 */                 this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */               }
/*     */             });
/* 712 */         buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */         
/* 714 */         for (int n = 0; n < (Game.getProvince(((SortedArmies)sortedArmies.get(k)).iProvinceID).getArmy(((SortedArmies)sortedArmies.get(k)).iArmyID)).iArmyRegimentSize; n++) {
/* 715 */           int tUnits = ((ArmyRegiment)(Game.getProvince(((SortedArmies)sortedArmies.get(k)).iProvinceID).getArmy(((SortedArmies)sortedArmies.get(k)).iArmyID)).lArmyRegiment.get(n)).num;
/* 716 */           int numOfRegiments = 1;
/*     */           
/* 718 */           for (int o = n + 1; o < (Game.getProvince(((SortedArmies)sortedArmies.get(k)).iProvinceID).getArmy(((SortedArmies)sortedArmies.get(k)).iArmyID)).iArmyRegimentSize && 
/* 719 */             ((ArmyRegiment)(Game.getProvince(((SortedArmies)sortedArmies.get(k)).iProvinceID).getArmy(((SortedArmies)sortedArmies.get(k)).iArmyID)).lArmyRegiment.get(n)).uID == ((ArmyRegiment)(Game.getProvince(((SortedArmies)sortedArmies.get(k)).iProvinceID).getArmy(((SortedArmies)sortedArmies.get(k)).iArmyID)).lArmyRegiment.get(o)).uID && 
/* 720 */             ((ArmyRegiment)(Game.getProvince(((SortedArmies)sortedArmies.get(k)).iProvinceID).getArmy(((SortedArmies)sortedArmies.get(k)).iArmyID)).lArmyRegiment.get(n)).aID == ((ArmyRegiment)(Game.getProvince(((SortedArmies)sortedArmies.get(k)).iProvinceID).getArmy(((SortedArmies)sortedArmies.get(k)).iArmyID)).lArmyRegiment.get(o)).aID; o++) {
/* 721 */             n++;
/* 722 */             numOfRegiments++;
/* 723 */             tUnits += ((ArmyRegiment)(Game.getProvince(((SortedArmies)sortedArmies.get(k)).iProvinceID).getArmy(((SortedArmies)sortedArmies.get(k)).iArmyID)).lArmyRegiment.get(n)).num;
/*     */           } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 730 */           if (ArmyManager.armyCanBeUpgraded(Game.player.iCivID, ((ArmyRegiment)(Game.getProvince(((SortedArmies)sortedArmies.get(k)).iProvinceID).getArmy(((SortedArmies)sortedArmies.get(k)).iArmyID)).lArmyRegiment.get(n)).uID, ((ArmyRegiment)(Game.getProvince(((SortedArmies)sortedArmies.get(k)).iProvinceID).getArmy(((SortedArmies)sortedArmies.get(k)).iArmyID)).lArmyRegiment.get(n)).aID)) {
/* 731 */             menuElements.add(new ButtonArmyBattle_Upgrade("" + tUnits, numOfRegiments, (Game.getProvince(((SortedArmies)sortedArmies.get(k)).iProvinceID).getArmy(((SortedArmies)sortedArmies.get(k)).iArmyID)).civID, buttonX + extraX, buttonY, ((ArmyRegiment)(Game.getProvince(((SortedArmies)sortedArmies.get(k)).iProvinceID).getArmy(((SortedArmies)sortedArmies.get(k)).iArmyID)).lArmyRegiment.get(n)).uID, ((ArmyRegiment)(Game.getProvince(((SortedArmies)sortedArmies.get(k)).iProvinceID).getArmy(((SortedArmies)sortedArmies.get(k)).iArmyID)).lArmyRegiment.get(n)).aID, false, (Game.getProvince(((SortedArmies)sortedArmies.get(k)).iProvinceID).getArmy(((SortedArmies)sortedArmies.get(k)).iArmyID)).key));
/*     */           } else {
/*     */             
/* 734 */             menuElements.add(new ButtonArmyBattle("" + tUnits, numOfRegiments, (Game.getProvince(((SortedArmies)sortedArmies.get(k)).iProvinceID).getArmy(((SortedArmies)sortedArmies.get(k)).iArmyID)).civID, buttonX + extraX, buttonY, ((ArmyRegiment)(Game.getProvince(((SortedArmies)sortedArmies.get(k)).iProvinceID).getArmy(((SortedArmies)sortedArmies.get(k)).iArmyID)).lArmyRegiment.get(n)).uID, ((ArmyRegiment)(Game.getProvince(((SortedArmies)sortedArmies.get(k)).iProvinceID).getArmy(((SortedArmies)sortedArmies.get(k)).iArmyID)).lArmyRegiment.get(n)).aID, false));
/*     */           } 
/*     */           
/* 737 */           buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */         } 
/*     */         
/* 740 */         buttonY = ((MenuElement)menuElements.get(menuElements.size() - 1)).getPosY() + ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding + CFG.PADDING;
/* 741 */         menuElements.add(new TextArmies(Game.getProvince((Game.getProvince(((SortedArmies)sortedArmies.get(k)).iProvinceID).getArmy(((SortedArmies)sortedArmies.get(k)).iArmyID)).iArmyOfProvinceID).getProvinceName(), 
/* 742 */               CFG.getNumberWithSpaces("" + (Game.getProvince(((SortedArmies)sortedArmies.get(k)).iProvinceID).getArmy(((SortedArmies)sortedArmies.get(k)).iArmyID)).iArmy), paddingLeft + extraX + CFG.PADDING + menuWidth * 3 / 10, tTitleY, 
/*     */               
/* 744 */               Math.max(buttonX, menuWidth - paddingLeft * 2) - menuWidth * 3 / 10 - CFG.PADDING, CFG.TEXT_HEIGHT + CFG.PADDING * 5, 
/* 745 */               (Game.getProvince(((SortedArmies)sortedArmies.get(k)).iProvinceID).getArmy(((SortedArmies)sortedArmies.get(k)).iArmyID)).key, (Game.getProvince(((SortedArmies)sortedArmies.get(k)).iProvinceID).getArmy(((SortedArmies)sortedArmies.get(k)).iArmyID)).civID, ((SortedArmies)sortedArmies.get(k)).iProvinceID, menuWidth - paddingLeft * 2));
/*     */ 
/*     */         
/* 748 */         menuElements.add(new ButtonStatsRectIMG_Active_Click(Game.lang.get("ArmyDeployment"), Images.battleWidth, paddingLeft + extraX, tTitleY, menuWidth * 3 / 10, CFG.TEXT_HEIGHT + CFG.PADDING * 5, ImageManager.getImage(Images.battleWidth).getWidth(), ((SortedArmies)sortedArmies.get(k)).iProvinceID, true)
/*     */             {
/*     */               String key;
/*     */               
/*     */               public void setText2(String sText) {
/* 753 */                 this.key = sText;
/*     */               }
/*     */ 
/*     */               
/*     */               public void buildElementHover() {
/* 758 */                 List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 759 */                 List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */                 
/* 761 */                 nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("BattleWidth") + ": "));
/* 762 */                 nData.add(new MenuElement_HoverElement_Type_TextTitle("" + BattleManager.getBattleWidth(Game.player.iCivID) + " / " + GameValues.battle.BATTLE_MAX_BATTLE_WIDTH, Colors.HOVER_GOLD));
/* 763 */                 nData.add(new MenuElement_HoverElement_Type_ImageTitle(Images.battleWidth, CFG.PADDING, 0));
/* 764 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 765 */                 nData.clear();
/*     */                 
/* 767 */                 nData.add(new MenuElement_HoverElement_Type_Empty());
/* 768 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 769 */                 nData.clear();
/*     */                 
/* 771 */                 nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("ArmyDeployment"), Colors.HOVER_GOLD));
/* 772 */                 nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.battleWidth, CFG.PADDING, 0));
/* 773 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 774 */                 nData.clear();
/*     */                 
/* 776 */                 this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */               }
/*     */ 
/*     */               
/*     */               public void actionElement() {
/* 781 */                 if ((Game.getCiv(Game.player.iCivID)).iArmyPositionSize > 0) {
/*     */                   try {
/* 783 */                     if (Game.menuManager.getVisibleInGame_PopUp() && MenuManager.IN_GAME_POP_UP_MENU_ID == 51) {
/* 784 */                       Game.menuManager.setVisibleInGame_PopUp(false);
/*     */                     } else {
/*     */                       
/* 787 */                       int nArmyID = Game.getProvince(this.id).getArmyKeyID(this.key);
/*     */                       
/* 789 */                       if (nArmyID < 0) {
/* 790 */                         for (int i = 0; i < Game.getProvincesSize(); i++) {
/* 791 */                           int outID = Game.getProvince(i).getArmyKeyID(this.key, Game.player.iCivID);
/*     */                           
/* 793 */                           if (outID >= 0) {
/* 794 */                             this.id = i;
/* 795 */                             nArmyID = outID;
/*     */                             
/*     */                             break;
/*     */                           } 
/*     */                         } 
/*     */                       }
/* 801 */                       if (nArmyID >= 0) {
/* 802 */                         InGame_Battlefield.armyDivision = Game.getProvince(this.id).getArmy(nArmyID);
/* 803 */                         if (InGame_Battlefield.armyDivision != null) {
/* 804 */                           Game.menuManager.rebuildInGame_Battlefield();
/*     */                         } else {
/* 806 */                           Game.menuManager.setVisibleInGame_PopUp(false);
/*     */                         } 
/*     */                       } 
/*     */                     } 
/* 810 */                   } catch (Exception ex) {
/* 811 */                     CFG.exceptionStack(ex);
/*     */                   } 
/*     */                 }
/*     */               }
/*     */             });
/* 816 */         ((MenuElement)menuElements.get(menuElements.size() - 1)).setText2((Game.getProvince(((SortedArmies)sortedArmies.get(k)).iProvinceID).getArmy(((SortedArmies)sortedArmies.get(k)).iArmyID)).key);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 823 */         buttonX = paddingLeft;
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 828 */     buttonY = 0;
/*     */     
/* 830 */     for (int i = 0, iSize = menuElements.size(); i < iSize; i++) {
/* 831 */       if (buttonY < ((MenuElement)menuElements.get(i)).getPosY() + ((MenuElement)menuElements.get(i)).getHeight() + CFG.PADDING) {
/* 832 */         buttonY = ((MenuElement)menuElements.get(i)).getPosY() + ((MenuElement)menuElements.get(i)).getHeight() + CFG.PADDING;
/*     */       }
/*     */     } 
/*     */     
/* 836 */     int menuHeight = Math.min(buttonY, CFG.GAME_HEIGHT - menuY - CFG.PADDING * 3);
/*     */     
/* 838 */     menuElements.add(new Empty(0, 0, menuWidth, Math.max(buttonY, menuHeight)));
/*     */     
/* 840 */     initMenu((MenuTitle)new MenuTitleIMG("", false, false, Images.title500)
/*     */         {
/*     */           public void draw(SpriteBatch oSB, int nPosX, int nPosY, int nWidth, Status titleStatus) {
/* 843 */             nWidth += Images.boxTitleBORDERWIDTH * 2;
/*     */             
/* 845 */             super.draw(oSB, nPosX - Images.boxTitleBORDERWIDTH, nPosY, nWidth, titleStatus);
/*     */           }
/*     */ 
/*     */           
/*     */           public long getTime() {
/* 850 */             return InGame_Armies.lTime;
/*     */           }
/*     */         }menuX + Images.boxTitleBORDERWIDTH, menuY, menuWidth, menuHeight, menuElements, false, true);
/*     */     
/* 854 */     this.scrollExtraPosX = Images.boxTitleBORDERWIDTH;
/*     */   }
/*     */   
/*     */   public static int getSortKey(String key) {
/* 858 */     int out = 0;
/*     */     
/* 860 */     for (int i = 0, iSize = key.length(); i < iSize; i++) {
/* 861 */       out += key.charAt(i);
/*     */     }
/*     */     
/* 864 */     return out;
/*     */   }
/*     */   
/*     */   public static class SortedArmies {
/*     */     public int iProvinceID;
/*     */     public int iArmyID;
/*     */     public int sortKey;
/*     */     
/*     */     public SortedArmies(int iProvinceID, int iArmyID, int sortKey) {
/* 873 */       this.iProvinceID = iProvinceID;
/* 874 */       this.iArmyID = iArmyID;
/* 875 */       this.sortKey = sortKey;
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 881 */     if (lTime + 60L >= CFG.currentTimeMillis) {
/* 882 */       iTranslateX = iTranslateX - CFG.BUTTON_WIDTH + (int)(CFG.BUTTON_WIDTH * (float)(CFG.currentTimeMillis - lTime) / 60.0F);
/*     */     }
/*     */     
/* 885 */     Renderer.drawBoxCorner(oSB, getPosX() - Images.boxTitleBORDERWIDTH + iTranslateX, getPosY() - getTitle().getHeight() + iTranslateY, getWidth() + Images.boxTitleBORDERWIDTH * 2, getHeight() + getTitle().getHeight() + CFG.PADDING);
/*     */     
/* 887 */     Renderer.drawMenusBox(oSB, getPosX() - Images.boxTitleBORDERWIDTH + iTranslateX, getPosY() + iTranslateY, getWidth() + Images.boxTitleBORDERWIDTH * 2, getHeight() + CFG.PADDING, false, Images.insideTop500, Images.insideBot500);
/* 888 */     ImageManager.getImage(Images.rulerOver).draw2(oSB, getPosX() + (getWidth() + Images.boxTitleBORDERWIDTH) / 2 - ImageManager.getImage(Images.rulerOver).getWidth() / 2 + iTranslateX, getPosY() + iTranslateY, ImageManager.getImage(Images.rulerOver).getWidth(), Math.min(getHeight(), ImageManager.getImage(Images.rulerOver).getHeight()));
/*     */     
/* 890 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ 
/*     */   
/*     */   public void updateLanguage() {
/* 895 */     super.updateLanguage();
/*     */     
/* 897 */     getTitle().setText(Game.lang.get("Armies"));
/*     */   }
/*     */ 
/*     */   
/*     */   public void setVisible(boolean visible) {
/* 902 */     super.setVisible(visible);
/* 903 */     lTime = CFG.currentTimeMillis;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean getVisible() {
/* 908 */     return (super.getVisible() && Game.mapBG.getHideMenuZoomOut());
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusInGame\InGame_Armies.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */