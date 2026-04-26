/*     */ package aoc.kingdoms.lukasz.menusInGame.RecruitArmy;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Ages;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.map.MercenariesManager;
/*     */ import aoc.kingdoms.lukasz.map.diplomacy.DiplomacyManager;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitle;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitleIMG;
/*     */ import aoc.kingdoms.lukasz.menu_element.Empty;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonArmyBattle;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonArmyNoGeneral2_Armies;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonStatsRectIMG_Active_Click;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonStatsRectIMG_Bonuses;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_FlagTitle;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Image;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Line;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text_Desc;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_Title_v2_TextLR;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Court.InGame_CourtOptions2;
/*     */ import aoc.kingdoms.lukasz.menusInGame.InGame;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.Gdx;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ public class InGame_RecruitMercenaries
/*     */   extends Menu
/*     */ {
/*     */   protected static final int ANIMATION_TIME = 60;
/*  47 */   public static long lTime = 0L;
/*     */   
/*     */   public static List<MercenariesManager.MercenaryArmy> mercenaryArmies;
/*     */   
/*  51 */   public static int activeArmyID = 0;
/*     */   
/*     */   public InGame_RecruitMercenaries() {
/*  54 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  56 */     int paddingLeft = CFG.PADDING + Images.boxTitleBORDERWIDTH;
/*  57 */     int titleHeight = ImageManager.getImage(Images.title1Red).getHeight();
/*     */     
/*  59 */     int menuWidth = ImageManager.getImage(Images.title500).getWidth();
/*     */     
/*  61 */     int menuX = InGame_CourtOptions2.getOtherMenuPosX_2();
/*  62 */     int menuY = ImageManager.getImage(Images.flagBG).getHeight() + Renderer.boxBGExtraY + CFG.PADDING + ImageManager.getImage(Images.title1Red).getHeight();
/*     */     
/*  64 */     int buttonY = CFG.PADDING;
/*  65 */     int buttonX = paddingLeft;
/*     */     
/*  67 */     activeArmyID = -1;
/*     */     
/*  69 */     int iconWidth = (int)Math.ceil((ImageManager.getImage(Images.gold).getWidth() * 1.5F));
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
/*  95 */     if (mercenaryArmies != null) {
/*  96 */       mercenaryArmies.clear();
/*     */     }
/*  98 */     mercenaryArmies = MercenariesManager.getMercenaryArmies(Game.player.iCivID);
/*     */     
/* 100 */     int maxIconW = ImageManager.getImage(Images.gold).getWidth();
/*     */     
/* 102 */     int leftW = (menuWidth - paddingLeft * 2 - CFG.PADDING) * 3 / 5;
/* 103 */     int rightW = (menuWidth - paddingLeft * 2 - CFG.PADDING) * 2 / 5;
/* 104 */     int buttonH = CFG.isDesktop() ? CFG.BUTTON_HEIGHT3 : CFG.BUTTON_HEIGHT2;
/*     */     
/* 106 */     int maxIconWidth = ImageManager.getImage(Game_Calendar.IMG_MANPOWER).getWidth();
/*     */     
/* 108 */     menuElements.add(new ButtonStatsRectIMG_Active_Click(Game.lang.get("CreateNewArmy"), Game_Calendar.IMG_MANPOWER, buttonX + CFG.PADDING + rightW, buttonY, leftW, buttonH, maxIconWidth, 0, true)
/*     */         {
/*     */           public void actionElement() {
/* 111 */             if (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_MERCENARIES_CHOOSE_PROVINCE) {
/* 112 */               Game.mapModes.setActiveViewID(Game.mapModes.MODE_DEFAULT);
/*     */             }
/*     */             
/* 115 */             Game.menuManager.setVisibleInGame_Armies(false);
/*     */             
/* 117 */             InGame_RecruitArmy.actionCreateNewArmy();
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 122 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 123 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 125 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("CreateNewArmy"), Colors.HOVER_GOLD));
/* 126 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Game_Calendar.IMG_MANPOWER, CFG.PADDING, 0));
/* 127 */             nElements.add(new MenuElement_HoverElement(nData));
/* 128 */             nData.clear();
/*     */             
/* 130 */             if (CFG.isDesktop()) {
/* 131 */               nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Shortcut") + ": ", CFG.FONT_REGULAR_SMALL, Colors.HOVER_LEFT));
/* 132 */               nData.add(new MenuElement_HoverElement_Type_Text("V", CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 133 */               nData.add(new MenuElement_HoverElement_Type_Image(Game_Calendar.IMG_MANPOWER, CFG.PADDING, 0));
/* 134 */               nElements.add(new MenuElement_HoverElement(nData));
/* 135 */               nData.clear();
/*     */             } 
/*     */             
/* 138 */             this.menuElementHover = new MenuElement_Hover(nElements, !CFG.isDesktop());
/*     */           }
/*     */         });
/*     */     
/* 142 */     menuElements.add(new ButtonStatsRectIMG_Active_Click(Game.lang.get("Back"), Game_Calendar.IMG_MANPOWER, buttonX, buttonY, rightW, buttonH, maxIconWidth, 0)
/*     */         {
/*     */           public void actionElement() {
/* 145 */             if (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_MERCENARIES_CHOOSE_PROVINCE) {
/* 146 */               Game.mapModes.setActiveViewID(Game.mapModes.MODE_DEFAULT);
/*     */             }
/*     */             
/* 149 */             Game.menuManager.setVisibleInGame_Armies(false);
/*     */             
/* 151 */             InGame.action3();
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 156 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 157 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 159 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("RecruitRegiments"), Colors.HOVER_GOLD));
/* 160 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Game_Calendar.IMG_MANPOWER, CFG.PADDING, 0));
/* 161 */             nElements.add(new MenuElement_HoverElement(nData));
/* 162 */             nData.clear();
/*     */             
/* 164 */             this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */           }
/*     */         });
/* 167 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/* 169 */     for (int z = 0; z < mercenaryArmies.size(); z++) {
/* 170 */       if (((MercenariesManager.MercenaryArmy)mercenaryArmies.get(z)).iUnitID.size() > 0) {
/* 171 */         int tTitleY = buttonY;
/* 172 */         buttonY += CFG.TEXT_HEIGHT + CFG.PADDING * 5;
/* 173 */         int extraX = Images.boxTitleBORDERWIDTH;
/*     */ 
/*     */         
/* 176 */         int fromCivID = Game.oR.nextInt(Game.getCivsSize() - 1) + 1;
/*     */         
/* 178 */         for (int a = 0; a < 5 && 
/* 179 */           DiplomacyManager.isAtWar(Game.player.iCivID, fromCivID); a++) {
/* 180 */           fromCivID = Game.oR.nextInt(Game.getCivsSize() - 1) + 1;
/*     */         }
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 186 */         if (DiplomacyManager.isAtWar(Game.player.iCivID, fromCivID)) {
/* 187 */           fromCivID = 0;
/*     */         }
/*     */         
/* 190 */         menuElements.add(new ButtonArmyNoGeneral2_Armies(Game.lang.get("NoGeneral"), Game.player.iCivID, buttonX + extraX, buttonY, "", fromCivID, -1)
/*     */             {
/*     */               public void actionElement() {}
/*     */ 
/*     */               
/*     */               public void buildElementHover() {
/* 196 */                 List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 197 */                 List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */                 
/* 199 */                 nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("NoGeneral"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 200 */                 nData.add(new MenuElement_HoverElement_Type_FlagTitle(this.iCivID, CFG.PADDING, 0));
/* 201 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 202 */                 nData.clear();
/*     */                 
/* 204 */                 this.menuElementHover = new MenuElement_Hover(nElements);
/*     */               }
/*     */ 
/*     */               
/*     */               protected void drawButtonBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 209 */                 super.drawButtonBG(oSB, iTranslateX, iTranslateY, isActive);
/*     */                 
/* 211 */                 oSB.setShader(Renderer.shaderAlpha);
/*     */                 
/* 213 */                 if (this.iCivID >= 0) {
/* 214 */                   Game.getCiv(this.iCivID).getFlag().getTexture().bind(1);
/*     */                 } else {
/* 216 */                   ImageManager.getImage(Images.randomCivilizationFlag).getTexture().bind(1);
/*     */                 } 
/* 218 */                 Gdx.gl.glActiveTexture(33984);
/*     */                 
/* 220 */                 ImageManager.getImage(Images.flagRect2Mask).draw(oSB, 
/* 221 */                     getPosX() + CFG.PADDING + iTranslateX, 
/* 222 */                     getPosY() + ImageManager.getImage(Images.generalFrameBattle).getHeight() - CFG.PADDING - ImageManager.getImage(Images.flagRect2Mask).getHeight() + iTranslateY, 
/* 223 */                     ImageManager.getImage(Images.flagRect2Mask).getWidth(), ImageManager.getImage(Images.flagRect2Mask).getHeight());
/*     */                 
/* 225 */                 oSB.flush();
/* 226 */                 oSB.setShader(Renderer.shaderDefault);
/*     */                 
/* 228 */                 ImageManager.getImage(Images.flagRect2).draw(oSB, getPosX() + CFG.PADDING + iTranslateX, getPosY() + ImageManager.getImage(Images.generalFrameBattle).getHeight() - CFG.PADDING - ImageManager.getImage(Images.flagRect2Mask).getHeight() + iTranslateY, ImageManager.getImage(Images.flagRect2Mask).getWidth(), ImageManager.getImage(Images.flagRect2Mask).getHeight());
/*     */               }
/*     */             });
/* 231 */         buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */         
/* 233 */         for (int k = 0, kSize = ((MercenariesManager.MercenaryArmy)mercenaryArmies.get(z)).iUnitID.size(); k < kSize; ) {
/* 234 */           int tUnits = ((Game_Ages.Data_Ages)Game.gameAges.lAges.get(Game_Calendar.CURRENT_AGEID)).REGIMENT_SIZE;
/* 235 */           int numOfRegiments = 1;
/*     */           
/* 237 */           for (int o = k + 1; o < kSize && 
/* 238 */             ((MercenariesManager.MercenaryArmy)mercenaryArmies.get(z)).iUnitID.get(k) == ((MercenariesManager.MercenaryArmy)mercenaryArmies.get(z)).iUnitID.get(o) && ((MercenariesManager.MercenaryArmy)mercenaryArmies
/* 239 */             .get(z)).iArmyID.get(k) == ((MercenariesManager.MercenaryArmy)mercenaryArmies.get(z)).iArmyID.get(o); o++) {
/* 240 */             k++;
/* 241 */             numOfRegiments++;
/* 242 */             tUnits += ((Game_Ages.Data_Ages)Game.gameAges.lAges.get(Game_Calendar.CURRENT_AGEID)).REGIMENT_SIZE;
/*     */           } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 250 */           if (buttonX + ButtonArmyBattle.getButtonWidth() < menuWidth - paddingLeft) {
/* 251 */             menuElements.add(new ButtonArmyBattle("" + tUnits, numOfRegiments, Game.player.iCivID, buttonX + extraX, buttonY, ((Integer)((MercenariesManager.MercenaryArmy)mercenaryArmies.get(z)).iUnitID.get(k)).intValue(), ((Integer)((MercenariesManager.MercenaryArmy)mercenaryArmies.get(z)).iArmyID.get(k)).intValue(), false));
/* 252 */             buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */ 
/*     */             
/*     */             k++;
/*     */           } 
/*     */         } 
/*     */         
/* 259 */         buttonY = ((MenuElement)menuElements.get(menuElements.size() - 1)).getPosY() + ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */         
/* 261 */         menuElements.add(new Text_Title_v2_TextLR(Game.lang.get("Mercenaries"), CFG.BUTTON_WIDTH / 4, Images.boxTitleBORDERWIDTH, tTitleY, menuWidth - Images.boxTitleBORDERWIDTH * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 4, CFG.getNumberWithSpaces("" + (((MercenariesManager.MercenaryArmy)mercenaryArmies.get(z)).iArmyID.size() * ((Game_Ages.Data_Ages)Game.gameAges.lAges.get(Game_Calendar.CURRENT_AGEID)).REGIMENT_SIZE))));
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
/* 276 */         buttonX = paddingLeft;
/*     */         
/* 278 */         buttonY = 0;
/*     */         
/* 280 */         for (int j = 0, m = menuElements.size(); j < m; j++) {
/* 281 */           if (buttonY < ((MenuElement)menuElements.get(j)).getPosY() + ((MenuElement)menuElements.get(j)).getHeight() + CFG.PADDING) {
/* 282 */             buttonY = ((MenuElement)menuElements.get(j)).getPosY() + ((MenuElement)menuElements.get(j)).getHeight() + CFG.PADDING;
/*     */           }
/*     */         } 
/*     */         
/* 286 */         menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang
/* 287 */               .get("HireMercenaries"), "", Images.mercenaries, buttonX, buttonY, (menuWidth - paddingLeft * 2 - CFG.PADDING) / 2, CFG.BUTTON_HEIGHT3, maxIconW)
/*     */             {
/*     */               int id;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */               
/*     */               public void setCurrent(int nCurrent) {
/* 296 */                 this.id = nCurrent;
/*     */               }
/*     */ 
/*     */               
/*     */               public void actionElement() {
/* 301 */                 if ((Game.getCiv(Game.player.iCivID)).fGold < ((MercenariesManager.MercenaryArmy)InGame_RecruitMercenaries.mercenaryArmies.get(this.id)).iCost) {
/* 302 */                   Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientGold") + ": ", CFG.getPrecision2(((MercenariesManager.MercenaryArmy)InGame_RecruitMercenaries.mercenaryArmies.get(this.id)).iCost, 1), Images.gold);
/*     */                 } else {
/*     */                   
/* 305 */                   boolean reset = (InGame_RecruitMercenaries.activeArmyID == this.id);
/* 306 */                   InGame_RecruitMercenaries.activeArmyID = this.id;
/*     */                   
/* 308 */                   if (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_MERCENARIES_CHOOSE_PROVINCE) {
/* 309 */                     if (reset) {
/* 310 */                       Game.mapModes.setActiveViewID(Game.mapModes.MODE_DEFAULT);
/*     */                     }
/*     */                   } else {
/*     */                     
/* 314 */                     Game.gameActiveProvince.resetLastActiveProvince();
/* 315 */                     Game.setActiveProvinceID(-1);
/* 316 */                     Game.menuManager.setVisibleInGame_ProvinceInfo(false);
/*     */                     
/* 318 */                     Game.mapModes.setActiveViewID(Game.mapModes.MODE_MERCENARIES_CHOOSE_PROVINCE);
/*     */                   } 
/*     */                 } 
/*     */               }
/*     */ 
/*     */               
/*     */               public void buildElementHover() {
/* 325 */                 List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 326 */                 List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */                 
/* 328 */                 nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("HireMercenaries"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 329 */                 nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.mercenaries, CFG.PADDING, 0));
/* 330 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 331 */                 nData.clear();
/*     */                 
/* 333 */                 nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Cost") + ": ", CFG.FONT_REGULAR_SMALL, Colors.HOVER_LEFT));
/* 334 */                 nData.add(new MenuElement_HoverElement_Type_Text(CFG.getNumberWithSpaces("" + ((MercenariesManager.MercenaryArmy)InGame_RecruitMercenaries.mercenaryArmies.get(this.id)).iCost), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 335 */                 nData.add(new MenuElement_HoverElement_Type_Image(Images.gold, CFG.PADDING, 0));
/* 336 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 337 */                 nData.clear();
/*     */                 
/* 339 */                 nData.add(new MenuElement_HoverElement_Type_Line());
/* 340 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 341 */                 nData.clear();
/*     */                 
/* 343 */                 nData.add(new MenuElement_HoverElement_Type_Text_Desc(Game.lang.get("ArmyWillBeRecruitedInstantly"), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 344 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 345 */                 nData.clear();
/*     */                 
/* 347 */                 this.menuElementHover = new MenuElement_Hover(nElements);
/*     */               }
/*     */             });
/*     */         
/* 351 */         ((MenuElement)menuElements.get(menuElements.size() - 1)).setCurrent(z);
/*     */         
/* 353 */         menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang
/* 354 */               .get("Cost") + ": ", 
/* 355 */               CFG.getNumberWithSpaces("" + ((MercenariesManager.MercenaryArmy)mercenaryArmies.get(z)).iCost), Images.gold, buttonX + CFG.PADDING + (menuWidth - paddingLeft * 2 - CFG.PADDING) / 2, buttonY, (menuWidth - paddingLeft * 2 - CFG.PADDING) / 2, CFG.BUTTON_HEIGHT3, maxIconW)
/*     */             {
/*     */               int id;
/*     */ 
/*     */ 
/*     */ 
/*     */               
/*     */               public void setCurrent(int nCurrent) {
/* 363 */                 this.id = nCurrent;
/*     */               }
/*     */ 
/*     */               
/*     */               public void actionElement() {
/* 368 */                 if ((Game.getCiv(Game.player.iCivID)).fGold < ((MercenariesManager.MercenaryArmy)InGame_RecruitMercenaries.mercenaryArmies.get(this.id)).iCost) {
/* 369 */                   Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientGold") + ": ", CFG.getPrecision2(((MercenariesManager.MercenaryArmy)InGame_RecruitMercenaries.mercenaryArmies.get(this.id)).iCost, 1), Images.gold);
/*     */                 } else {
/*     */                   
/* 372 */                   boolean reset = (InGame_RecruitMercenaries.activeArmyID == this.id);
/* 373 */                   InGame_RecruitMercenaries.activeArmyID = this.id;
/*     */                   
/* 375 */                   if (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_MERCENARIES_CHOOSE_PROVINCE) {
/* 376 */                     if (reset) {
/* 377 */                       Game.mapModes.setActiveViewID(Game.mapModes.MODE_DEFAULT);
/*     */                     }
/*     */                   } else {
/*     */                     
/* 381 */                     Game.gameActiveProvince.resetLastActiveProvince();
/* 382 */                     Game.setActiveProvinceID(-1);
/* 383 */                     Game.menuManager.setVisibleInGame_ProvinceInfo(false);
/*     */                     
/* 385 */                     Game.mapModes.setActiveViewID(Game.mapModes.MODE_MERCENARIES_CHOOSE_PROVINCE);
/*     */                   } 
/*     */                 } 
/*     */               }
/*     */ 
/*     */               
/*     */               public Color getColorBonus() {
/* 392 */                 return Colors.HOVER_GOLD;
/*     */               }
/*     */ 
/*     */ 
/*     */               
/*     */               public void buildElementHover() {
/* 398 */                 List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 399 */                 List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */                 
/* 401 */                 nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("HireMercenaries"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 402 */                 nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.mercenaries, CFG.PADDING, 0));
/* 403 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 404 */                 nData.clear();
/*     */                 
/* 406 */                 nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Cost") + ": ", CFG.FONT_REGULAR_SMALL, Colors.HOVER_LEFT));
/* 407 */                 nData.add(new MenuElement_HoverElement_Type_Text(CFG.getNumberWithSpaces("" + ((MercenariesManager.MercenaryArmy)InGame_RecruitMercenaries.mercenaryArmies.get(this.id)).iCost), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 408 */                 nData.add(new MenuElement_HoverElement_Type_Image(Images.gold, CFG.PADDING, 0));
/* 409 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 410 */                 nData.clear();
/*     */                 
/* 412 */                 nData.add(new MenuElement_HoverElement_Type_Line());
/* 413 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 414 */                 nData.clear();
/*     */                 
/* 416 */                 nData.add(new MenuElement_HoverElement_Type_Text_Desc(Game.lang.get("ArmyWillBeRecruitedInstantly"), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 417 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 418 */                 nData.clear();
/*     */                 
/* 420 */                 this.menuElementHover = new MenuElement_Hover(nElements);
/*     */               }
/*     */             });
/* 423 */         ((MenuElement)menuElements.get(menuElements.size() - 1)).setCurrent(z);
/*     */         
/* 425 */         buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */       } 
/*     */     } 
/*     */     
/* 429 */     buttonY = 0;
/*     */     
/* 431 */     for (int i = 0, iSize = menuElements.size(); i < iSize; i++) {
/* 432 */       if (buttonY < ((MenuElement)menuElements.get(i)).getPosY() + ((MenuElement)menuElements.get(i)).getHeight() + CFG.PADDING) {
/* 433 */         buttonY = ((MenuElement)menuElements.get(i)).getPosY() + ((MenuElement)menuElements.get(i)).getHeight() + CFG.PADDING;
/*     */       }
/*     */     } 
/*     */     
/* 437 */     int menuHeight = Math.min(buttonY, CFG.GAME_HEIGHT - menuY - CFG.PADDING * 3);
/*     */     
/* 439 */     menuElements.add(new Empty(0, 0, menuWidth, Math.max(buttonY, menuHeight)));
/*     */     
/* 441 */     initMenu((MenuTitle)new MenuTitleIMG(Game.lang.get("RecruitMercenaries"), false, false, Images.title500)
/*     */         {
/*     */           public long getTime() {
/* 444 */             return InGame_RecruitMercenaries.lTime;
/*     */           }
/*     */         }menuX, menuY, menuWidth, menuHeight, menuElements, false, true);
/*     */     
/* 448 */     this.drawScrollPositionAlways = false;
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 453 */     if (lTime + 60L >= CFG.currentTimeMillis) {
/* 454 */       iTranslateY = iTranslateY - CFG.BUTTON_HEIGHT + (int)(CFG.BUTTON_HEIGHT * (float)(CFG.currentTimeMillis - lTime) / 60.0F);
/*     */     }
/*     */     
/* 457 */     Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() - getTitle().getHeight() + iTranslateY, getWidth(), getHeight() + getTitle().getHeight() + CFG.PADDING);
/* 458 */     Renderer.drawMenusBox(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight() + CFG.PADDING, false, Images.insideTop500, Images.insideBot500);
/* 459 */     ImageManager.getImage(Images.rulerOver).draw2(oSB, getPosX() + getWidth() / 2 - ImageManager.getImage(Images.rulerOver).getWidth() / 2 + iTranslateX, getPosY() + iTranslateY, getWidth(), Math.min(getHeight(), ImageManager.getImage(Images.rulerOver).getHeight()));
/*     */     
/* 461 */     if ((Game.getCiv(Game.player.iCivID)).diplomacy.isAtWar()) {
/* 462 */       oSB.setColor(InGame_RecruitArmy.sparksColor);
/* 463 */       InGame_RecruitArmy.sparksAnimation.draw2(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), Images.sparkHeight, false, true);
/* 464 */       oSB.setColor(Color.WHITE);
/*     */     } 
/*     */     
/* 467 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setVisible(boolean visible) {
/* 472 */     super.setVisible(visible);
/* 473 */     lTime = CFG.currentTimeMillis;
/*     */     
/* 475 */     if (!visible && 
/* 476 */       Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_MERCENARIES_CHOOSE_PROVINCE) {
/* 477 */       Game.mapModes.setActiveViewID(Game.mapModes.MODE_DEFAULT);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void actionCloseMenu() {
/* 484 */     super.actionCloseMenu();
/*     */     
/* 486 */     if (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_MERCENARIES_CHOOSE_PROVINCE) {
/* 487 */       Game.mapModes.setActiveViewID(Game.mapModes.MODE_DEFAULT);
/*     */     }
/*     */   }
/*     */   
/*     */   public static final void confirm(int provinceID) {
/* 492 */     if (MercenariesManager.recruitMercenaries(Game.player.iCivID, provinceID, mercenaryArmies.get(activeArmyID))) {
/* 493 */       Game.menuManager.addToastGold(Game.lang.get("Done"), Images.v);
/*     */       
/* 495 */       Game.menuManager.setVisibleInGame_Armies(false);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusInGame\RecruitArmy\InGame_RecruitMercenaries.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */