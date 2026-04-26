/*     */ package aoc.kingdoms.lukasz.menusInGame.Technology;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.jakowski.SoundsManager;
/*     */ import aoc.kingdoms.lukasz.map.technology.TechnologyTree;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu.MenuManager;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitle;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitleIMG;
/*     */ import aoc.kingdoms.lukasz.menu_element.Empty;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonStatsRectIMG_Active_Click;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonTechnology;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Button_TextBonus;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Image;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Line;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text_Desc;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.TextIcon2;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_Desc3;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG_ID_FlagCiv_SpecialEmpty;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_Title_v2Center;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Court.InGame_CourtOptions2;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Court.InGame_Court_Government;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class InGame_TechnologyChoose
/*     */   extends Menu
/*     */ {
/*  54 */   public static int HOVER_POSX = 0;
/*     */   
/*     */   protected static final int ANIMATION_TIME = 60;
/*  57 */   public static long lTime = 0L;
/*     */   
/*     */   public static boolean IN_TECHNOLOGY_CHOOSE = true;
/*     */   
/*     */   public InGame_TechnologyChoose() {
/*  62 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  64 */     int paddingLeft = Images.boxTitleBORDERWIDTH + CFG.PADDING * 2;
/*  65 */     int titleHeight = ImageManager.getImage(Images.title2).getHeight();
/*     */     
/*  67 */     int menuWidth = ImageManager.getImage(Images.insideTop).getWidth();
/*     */     
/*  69 */     int menuX = InGame_CourtOptions2.getOtherMenuPosX_2();
/*  70 */     int menuY = ImageManager.getImage(Images.flagBG).getHeight() + Renderer.boxBGExtraY + CFG.PADDING + ImageManager.getImage(Images.title1Red).getHeight();
/*     */     
/*  72 */     int buttonYPadding = CFG.PADDING;
/*  73 */     int buttonY = buttonYPadding;
/*  74 */     int buttonH = CFG.isDesktop() ? CFG.BUTTON_HEIGHT2 : CFG.BUTTON_HEIGHT;
/*     */     
/*  76 */     IN_TECHNOLOGY_CHOOSE = true;
/*     */     
/*  78 */     menuElements.add(new ButtonStatsRectIMG_Active_Click(Game.lang.get("OpenTechnologyTree"), Game_Calendar.IMG_TECHNOLOGY, paddingLeft, buttonY, menuWidth - paddingLeft * 2, buttonH, ImageManager.getImage(Images.advantages).getWidth() + CFG.PADDING * 4, 0, 0L)
/*     */         {
/*     */           public int getSFX() {
/*  81 */             return SoundsManager.SOUND_CLICK_TOP;
/*     */           }
/*     */ 
/*     */           
/*     */           public void actionElement() {
/*  86 */             if (Game.menuManager.getVisibleInGame_TechnologyTree()) {
/*  87 */               Game.menuManager.setVisibleInGame_TechnologyTree(false);
/*     */             } else {
/*     */               
/*  90 */               Game.menuManager.setVisibleInGame_TechnologyChoose(false);
/*  91 */               InGame_TechnologyTree.centerToTechID = -1;
/*  92 */               Game.menuManager.rebuildInGame_TechnologyTree(false, true);
/*     */             } 
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/*  98 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  99 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 101 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("OpenTechnologyTree"), Colors.HOVER_GOLD));
/* 102 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Game_Calendar.IMG_TECHNOLOGY, CFG.PADDING, 0));
/* 103 */             nElements.add(new MenuElement_HoverElement(nData));
/* 104 */             nData.clear();
/*     */             
/* 106 */             this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */           }
/*     */         });
/* 109 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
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
/* 153 */     menuElements.add(new ButtonStatsRectIMG_Active_Click(Game.lang.get("CivilizationAdvantages"), Images.advantages, paddingLeft, buttonY, menuWidth - paddingLeft * 2, buttonH, ImageManager.getImage(Images.advantages).getWidth() + CFG.PADDING * 4, 0, 0L)
/*     */         {
/*     */           public void actionElement() {
/* 156 */             Game.menuManager.rebuildInGame_CivilizationAdvantages(Game.player.iCivID);
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 161 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 162 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 164 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("CivilizationAdvantages"), Colors.HOVER_GOLD));
/* 165 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.advantages, CFG.PADDING, 0));
/* 166 */             nElements.add(new MenuElement_HoverElement(nData));
/* 167 */             nData.clear();
/*     */ 
/*     */             
/* 170 */             nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Advantages") + ": ", CFG.FONT_REGULAR_SMALL));
/* 171 */             nData.add(new MenuElement_HoverElement_Type_Text("" + (Game.getCiv(Game.player.iCivID)).iAdvantagesSize, CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 172 */             nData.add(new MenuElement_HoverElement_Type_Image(Images.advantages, CFG.PADDING, 0));
/* 173 */             nElements.add(new MenuElement_HoverElement(nData));
/* 174 */             nData.clear();
/*     */             
/* 176 */             nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("AdvantagePoints") + ": ", CFG.FONT_REGULAR_SMALL));
/* 177 */             nData.add(new MenuElement_HoverElement_Type_Text("" + Game.getCiv(Game.player.iCivID).getAdvantagePoints(), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 178 */             nData.add(new MenuElement_HoverElement_Type_Image(Images.advantages, CFG.PADDING, 0));
/* 179 */             nElements.add(new MenuElement_HoverElement(nData));
/* 180 */             nData.clear();
/*     */             
/* 182 */             nData.add(new MenuElement_HoverElement_Type_Line());
/* 183 */             nElements.add(new MenuElement_HoverElement(nData));
/* 184 */             nData.clear();
/*     */             
/* 186 */             nData.add(new MenuElement_HoverElement_Type_Text_Desc(Game.lang.get("EachTimeYouUnlockATechnologyYouWillGainOneAdvantagePointThatYouCanExchangeForABonus"), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 187 */             nElements.add(new MenuElement_HoverElement(nData));
/* 188 */             nData.clear();
/*     */             
/* 190 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 193 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */     
/* 195 */     if (Game.getCiv(Game.player.iCivID).getAdvantagePoints() > 0) {
/* 196 */       menuElements.add(new ButtonStatsRectIMG_Active_Click(Game.lang.get("AdvantagePoints") + ": " + Game.getCiv(Game.player.iCivID).getAdvantagePoints(), Images.advantages, paddingLeft, buttonY, menuWidth - paddingLeft * 2, buttonH, ImageManager.getImage(Images.advantages).getWidth() + CFG.PADDING * 4, 0, 0L)
/*     */           {
/*     */             public void actionElement() {
/* 199 */               Game.menuManager.rebuildInGame_CivilizationAdvantages(Game.player.iCivID);
/*     */             }
/*     */ 
/*     */             
/*     */             protected Color getColor(boolean isActive) {
/* 204 */               if (isActive || getIsHovered()) {
/* 205 */                 return super.getColor(isActive);
/*     */               }
/*     */ 
/*     */               
/* 209 */               return Colors.HOVER_GOLD;
/*     */             }
/*     */ 
/*     */             
/*     */             public void buildElementHover() {
/* 214 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 215 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */               
/* 217 */               nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("CivilizationAdvantages"), Colors.HOVER_GOLD));
/* 218 */               nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.advantages, CFG.PADDING, 0));
/* 219 */               nElements.add(new MenuElement_HoverElement(nData));
/* 220 */               nData.clear();
/*     */ 
/*     */               
/* 223 */               nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Advantages") + ": ", CFG.FONT_REGULAR_SMALL));
/* 224 */               nData.add(new MenuElement_HoverElement_Type_Text("" + (Game.getCiv(Game.player.iCivID)).iAdvantagesSize, CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 225 */               nData.add(new MenuElement_HoverElement_Type_Image(Images.advantages, CFG.PADDING, 0));
/* 226 */               nElements.add(new MenuElement_HoverElement(nData));
/* 227 */               nData.clear();
/*     */               
/* 229 */               nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("AdvantagePoints") + ": ", CFG.FONT_REGULAR_SMALL));
/* 230 */               nData.add(new MenuElement_HoverElement_Type_Text("" + Game.getCiv(Game.player.iCivID).getAdvantagePoints(), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 231 */               nData.add(new MenuElement_HoverElement_Type_Image(Images.advantages, CFG.PADDING, 0));
/* 232 */               nElements.add(new MenuElement_HoverElement(nData));
/* 233 */               nData.clear();
/*     */               
/* 235 */               nData.add(new MenuElement_HoverElement_Type_Line());
/* 236 */               nElements.add(new MenuElement_HoverElement(nData));
/* 237 */               nData.clear();
/*     */               
/* 239 */               nData.add(new MenuElement_HoverElement_Type_Text_Desc(Game.lang.get("EachTimeYouUnlockATechnologyYouWillGainOneAdvantagePointThatYouCanExchangeForABonus"), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 240 */               nElements.add(new MenuElement_HoverElement(nData));
/* 241 */               nData.clear();
/*     */               
/* 243 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*     */             }
/*     */           });
/* 246 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */     } 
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
/* 264 */     menuElements.add(new Text_Title_v2Center(Game.lang.get("Research"), -1, CFG.FONT_BOLD, Images.boxTitleBORDERWIDTH, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 6)
/*     */         {
/*     */           public void buildElementHover() {
/* 267 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 268 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */ 
/*     */             
/* 271 */             nData.add(new MenuElement_HoverElement_Type_Text_Desc(Game.lang.get("AvailableResearch"), CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT));
/* 272 */             nElements.add(new MenuElement_HoverElement(nData));
/* 273 */             nData.clear();
/*     */             
/* 275 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 278 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */     
/* 280 */     int tempY = buttonY;
/* 281 */     buttonY += CFG.PADDING;
/*     */     
/* 283 */     menuElements.add(new ButtonStatsRectIMG_Active_Click(Game.lang.get("CapitalCity") + ": " + Game.getCiv(Game.player.iCivID).getCapitalLevel() + " / " + Game.getCapital_MaxLvl(Game.player.iCivID), Images.capital, paddingLeft + CFG.PADDING, buttonY, menuWidth - paddingLeft * 2 - CFG.PADDING * 2, CFG.BUTTON_HEIGHT3, ImageManager.getImage(Images.advantages).getWidth() + CFG.PADDING * 4, 0, CFG.FONT_REGULAR_SMALL)
/*     */         {
/*     */           public void actionElement() {
/* 286 */             if (Game.getCiv(Game.player.iCivID).getCapitalLevel() >= Game.getCapital_MaxLvl(Game.player.iCivID)) {
/* 287 */               Game.menuManager.addToastInsufficient(Game.lang.get("MaximumLevel") + ": ", "" + Game.getCiv(Game.player.iCivID).getCapitalLevel() + " / " + Game.getCapital_MaxLvl(Game.player.iCivID), Images.capital);
/*     */             
/*     */             }
/* 290 */             else if (Game.menuManager.getVisibleInGame_PopUp() && MenuManager.IN_GAME_POP_UP_MENU_ID == 8) {
/* 291 */               Game.menuManager.setVisibleInGame_PopUp(false);
/*     */             } else {
/* 293 */               Game.menuManager.rebuildInGame_UpgradeCapital();
/*     */             } 
/*     */           }
/*     */ 
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 300 */             this.menuElementHover = InGame_Court_Government.getHoverCapitalCity(true, Game.player.iCivID);
/*     */           }
/*     */         });
/* 303 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */     
/* 305 */     menuElements.add(new Text_Desc3(Game.lang.get("ResearchPerMonth") + ": +" + CFG.getPrecision2((Game.getCiv(Game.player.iCivID)).fResearchPerMonth, 100) + " / " + CFG.getPrecision2(TechnologyTree.getMaxResearch(Game.player.iCivID), 100), paddingLeft + CFG.PADDING, buttonY, menuWidth - paddingLeft * 2 - CFG.PADDING * 2, CFG.FONT_REGULAR_SMALL)
/*     */         {
/*     */           public void actionElement() {
/* 308 */             if (Game.getCiv(Game.player.iCivID).getCapitalLevel() >= Game.getCapital_MaxLvl(Game.player.iCivID)) {
/* 309 */               Game.menuManager.addToastInsufficient(Game.lang.get("MaximumLevel") + ": ", "" + Game.getCiv(Game.player.iCivID).getCapitalLevel() + " / " + Game.getCapital_MaxLvl(Game.player.iCivID), Images.capital);
/*     */             
/*     */             }
/* 312 */             else if (Game.menuManager.getVisibleInGame_PopUp() && MenuManager.IN_GAME_POP_UP_MENU_ID == 8) {
/* 313 */               Game.menuManager.setVisibleInGame_PopUp(false);
/*     */             } else {
/* 315 */               Game.menuManager.rebuildInGame_UpgradeCapital();
/*     */             } 
/*     */           }
/*     */ 
/*     */ 
/*     */           
/*     */           protected Color getColor(boolean isActive) {
/* 322 */             if ((Game.getCiv(Game.player.iCivID)).fResearchPerMonth >= TechnologyTree.getMaxResearch(Game.player.iCivID)) {
/* 323 */               return Colors.HOVER_NEGATIVE;
/*     */             }
/*     */             
/* 326 */             return super.getColor(isActive);
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 331 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 332 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 334 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("MonthlyChange") + ": ", "+" + CFG.getPrecision2((Game.getCiv(Game.player.iCivID)).fResearchPerMonth, 100) + " / " + CFG.getPrecision2(TechnologyTree.getMaxResearch(Game.player.iCivID), 100), Game_Calendar.IMG_TECHNOLOGY, CFG.FONT_REGULAR, CFG.FONT_BOLD, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 335 */             nElements.add(new MenuElement_HoverElement(nData));
/* 336 */             nData.clear();
/*     */             
/* 338 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("MaximumResearch") + ": ", CFG.getPrecision2(TechnologyTree.getMaxResearch(Game.player.iCivID), 100), Game_Calendar.IMG_TECHNOLOGY, CFG.FONT_REGULAR, CFG.FONT_BOLD, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 339 */             nElements.add(new MenuElement_HoverElement(nData));
/* 340 */             nData.clear();
/*     */             
/* 342 */             nData.add(new MenuElement_HoverElement_Type_Line());
/* 343 */             nElements.add(new MenuElement_HoverElement(nData));
/* 344 */             nData.clear();
/*     */             
/* 346 */             nData.add(new MenuElement_HoverElement_Type_Text_Desc(Game.lang.get("MaximumResearch") + " = " + CFG.getPrecision2(GameValues.research.MAX_RESEARCH_BASE, 100) + " + " + Game.lang.get("Capital") + ", " + Game.lang.get("GrowthRate") + " * " + CFG.getPrecision2(GameValues.research.MAX_RESEARCH_PER_GROWTH_RATE_IN_CAPITAL, 100) + " + " + Game.lang.get("CapitalCity") + ", " + Game.lang.get("Level") + " * " + CFG.getPrecision2(GameValues.capital.CAPITAL_MAX_RESEARCH_PER_LVL, 100), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/* 347 */             nElements.add(new MenuElement_HoverElement(nData));
/* 348 */             nData.clear();
/*     */             
/* 350 */             nData.add(new MenuElement_HoverElement_Type_Line());
/* 351 */             nElements.add(new MenuElement_HoverElement(nData));
/* 352 */             nData.clear();
/*     */             
/* 354 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("CapitalCity") + ": ", Game.getCiv(Game.player.iCivID).getCapitalLevel() + " / " + Game.getCapital_MaxLvl(Game.player.iCivID), Images.capital, CFG.FONT_REGULAR, CFG.FONT_BOLD, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 355 */             nElements.add(new MenuElement_HoverElement(nData));
/* 356 */             nData.clear();
/*     */             
/* 358 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 361 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/* 362 */     tempY = buttonY - tempY;
/* 363 */     menuElements.add(new Text_StaticBG_ID_FlagCiv_SpecialEmpty(paddingLeft, buttonY - tempY, menuWidth - paddingLeft * 2, tempY));
/* 364 */     buttonY += buttonYPadding;
/*     */ 
/*     */ 
/*     */     
/* 368 */     int buttonX = paddingLeft;
/* 369 */     int statW = menuWidth - paddingLeft * 2 - CFG.PADDING - ImageManager.getImage(Images.techGray).getWidth();
/*     */     
/* 371 */     int tAdded = 0;
/*     */     
/* 373 */     for (int i = 0; i < TechnologyTree.iTechnologySize; i++) {
/* 374 */       if (Game.getCiv(Game.player.iCivID).getAvailableToResearch(i)) {
/* 375 */         menuElements.add(new TextIcon2("" + CFG.getPrecision2(TechnologyTree.getResearchCost(i, Game.player.iCivID), 10), Game_Calendar.IMG_TECHNOLOGY, buttonX, buttonY, statW, ImageManager.getImage(Images.techGray).getHeight())
/*     */             {
/*     */               public void buildElementHover() {
/* 378 */                 List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 379 */                 List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */                 
/* 381 */                 nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("ResearchCost") + ": ", CFG.FONT_BOLD));
/* 382 */                 nData.add(new MenuElement_HoverElement_Type_TextTitle(getText(), CFG.FONT_BOLD, Colors.COLOR_TEXT_RESEARCH));
/* 383 */                 nData.add(new MenuElement_HoverElement_Type_ImageTitle(Game_Calendar.IMG_TECHNOLOGY, CFG.PADDING, 0));
/* 384 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 385 */                 nData.clear();
/*     */                 
/* 387 */                 this.menuElementHover = new MenuElement_Hover(nElements);
/*     */               }
/*     */ 
/*     */               
/*     */               public int getTextH() {
/* 392 */                 return CFG.TEXT_HEIGHT + CFG.PADDING * 4;
/*     */               }
/*     */             });
/*     */         
/* 396 */         buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */         
/* 398 */         menuElements.add(new ButtonTechnology(TechnologyTree.getTechBG(i, Game.player.iCivID), i, buttonX, buttonY, false, Game.player.playerData.techQueue
/*     */               
/* 400 */               .getTechIsInQueue(i)));
/*     */ 
/*     */         
/* 403 */         buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/* 404 */         buttonX = paddingLeft;
/*     */         
/* 406 */         tAdded++;
/*     */       } 
/*     */     } 
/*     */     
/* 410 */     if (tAdded == 0) {
/* 411 */       menuElements.add(new Text_StaticBG(Game.lang.get("None"), CFG.FONT_REGULAR, -1, paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.BUTTON_HEIGHT2));
/* 412 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     } 
/*     */     
/* 415 */     menuElements.add(new Text_Title_v2Center(Game.lang.get("More"), -1, CFG.FONT_BOLD, Images.boxTitleBORDERWIDTH, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 6));
/* 416 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */     
/* 418 */     menuElements.add(new ButtonStatsRectIMG_Active_Click(Game.lang.get("ListOfUnits"), Game_Calendar.IMG_MANPOWER, paddingLeft, buttonY, menuWidth - paddingLeft * 2, buttonH, ImageManager.getImage(Images.advantages).getWidth() + CFG.PADDING * 4, 0, 0L)
/*     */         {
/*     */           public int getSFX() {
/* 421 */             return SoundsManager.SOUND_CLICK_TOP;
/*     */           }
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 426 */             Game.menuManager.rebuildInGame_ListOfUnits();
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 431 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 432 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 434 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("ListOfUnits"), Colors.HOVER_GOLD));
/* 435 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Game_Calendar.IMG_MANPOWER, CFG.PADDING, 0));
/* 436 */             nElements.add(new MenuElement_HoverElement(nData));
/* 437 */             nData.clear();
/*     */             
/* 439 */             this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */           }
/*     */         });
/* 442 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */     
/* 444 */     menuElements.add(new ButtonStatsRectIMG_Active_Click(Game.lang.get("ListOfBuildings"), Images.buildings, paddingLeft, buttonY, menuWidth - paddingLeft * 2, buttonH, ImageManager.getImage(Images.advantages).getWidth() + CFG.PADDING * 4, 0, 0L)
/*     */         {
/*     */           public int getSFX() {
/* 447 */             return SoundsManager.SOUND_CLICK_TOP;
/*     */           }
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 452 */             Game.menuManager.rebuildInGame_ListOfBuildings();
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 457 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 458 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 460 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("ListOfBuildings"), Colors.HOVER_GOLD));
/* 461 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.buildings, CFG.PADDING, 0));
/* 462 */             nElements.add(new MenuElement_HoverElement(nData));
/* 463 */             nData.clear();
/*     */             
/* 465 */             this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */           }
/*     */         });
/* 468 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */ 
/*     */     
/* 471 */     int menuHeight = Math.min(buttonY, CFG.GAME_HEIGHT - menuY - CFG.PADDING * 3);
/*     */     
/* 473 */     menuElements.add(new Empty(0, 0, menuWidth, Math.max(buttonY, menuHeight)));
/*     */     
/* 475 */     HOVER_POSX = menuX + menuWidth + CFG.PADDING;
/*     */     
/* 477 */     initMenu((MenuTitle)new MenuTitleIMG(Game.lang.get("ChooseResearch"), false, false, Images.title1Red)
/*     */         {
/*     */           public long getTime() {
/* 480 */             return InGame_TechnologyChoose.lTime;
/*     */           }
/*     */         }menuX, menuY, menuWidth, menuHeight, menuElements, false, true);
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 487 */     if (lTime + 60L >= CFG.currentTimeMillis) {
/* 488 */       iTranslateX = iTranslateX - CFG.BUTTON_WIDTH + (int)(CFG.BUTTON_WIDTH * (float)(CFG.currentTimeMillis - lTime) / 60.0F);
/*     */     }
/*     */     
/* 491 */     Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() - getTitle().getHeight() + iTranslateY, getWidth(), getHeight() + getTitle().getHeight() + CFG.PADDING);
/* 492 */     Renderer.drawMenusBox(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight() + CFG.PADDING, false);
/* 493 */     ImageManager.getImage(Images.recruitArmyOver).draw2(oSB, getPosX() + getWidth() / 2 - ImageManager.getImage(Images.recruitArmyOver).getWidth() / 2 + iTranslateX, getPosY() + iTranslateY, getWidth(), Math.min(getHeight(), ImageManager.getImage(Images.recruitArmyOver).getHeight()));
/*     */     
/* 495 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setVisible(boolean visible) {
/* 500 */     super.setVisible(visible);
/* 501 */     lTime = CFG.currentTimeMillis;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusInGame\Technology\InGame_TechnologyChoose.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */