/*      */ package aoc.kingdoms.lukasz.menusInGame;
/*      */ 
/*      */ import aoc.kingdoms.lukasz.jakowski.AI.Advantages.AI_Advantages;
/*      */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*      */ import aoc.kingdoms.lukasz.jakowski.Game;
/*      */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*      */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*      */ import aoc.kingdoms.lukasz.jakowski.SoundsManager;
/*      */ import aoc.kingdoms.lukasz.map.AdvantagesManager;
/*      */ import aoc.kingdoms.lukasz.map.civilization.CivilizationLegacy;
/*      */ import aoc.kingdoms.lukasz.menu.Colors;
/*      */ import aoc.kingdoms.lukasz.menu.Menu;
/*      */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitle;
/*      */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitleIMG_FlagCenter;
/*      */ import aoc.kingdoms.lukasz.menu_element.Empty;
/*      */ import aoc.kingdoms.lukasz.menu_element.Empty_AdvantageBG;
/*      */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*      */ import aoc.kingdoms.lukasz.menu_element.Status;
/*      */ import aoc.kingdoms.lukasz.menu_element.button.ButtonStatsRectIMG_Active_Click;
/*      */ import aoc.kingdoms.lukasz.menu_element.button.Button_Advantage2;
/*      */ import aoc.kingdoms.lukasz.menu_element.button.Button_Advantage3;
/*      */ import aoc.kingdoms.lukasz.menu_element.button.Button_Advantage_Title;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle_BG;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG_Clear;
/*      */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG;
/*      */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_Title_v2Center;
/*      */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_Title_v2_TextLR;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Civ.InGame_Civ;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Court.InGame_CourtOptions2;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Info.InGame_Info;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Technology.InGame_TechnologyChoose;
/*      */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*      */ import aoc.kingdoms.lukasz.textures.Images;
/*      */ import com.badlogic.gdx.graphics.Color;
/*      */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*      */ import java.util.ArrayList;
/*      */ import java.util.List;
/*      */ 
/*      */ public class InGame_CivilizationAdvantages
/*      */   extends Menu {
/*      */   protected static final int ANIMATION_TIME = 60;
/*   48 */   public static long lTime = 0L;
/*   49 */   public static long lTime2 = 0L;
/*      */   
/*   51 */   public static int iMenuWidth = 0;
/*      */   
/*   53 */   public static int iActiveCivID = -1;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*   60 */   public static int iActiveSortID = -1;
/*      */   
/*      */   public InGame_CivilizationAdvantages(int nActiveCivID) {
/*   63 */     List<MenuElement> menuElements = new ArrayList<>();
/*      */     
/*   65 */     this; iActiveCivID = nActiveCivID;
/*      */     
/*   67 */     int paddingLeft = Images.boxTitleBORDERWIDTH + CFG.PADDING * 2;
/*   68 */     int paddingLeft2 = Images.boxTitleBORDERWIDTH + CFG.PADDING * 2;
/*   69 */     int titleHeight = ImageManager.getImage(Images.title500).getHeight();
/*      */     
/*   71 */     int menuWidth = ImageManager.getImage(Images.insideTop500).getWidth();
/*   72 */     iMenuWidth = menuWidth - Images.boxTitleBORDERWIDTH * 2;
/*      */     
/*   74 */     int menuX = InGame_CourtOptions2.getOtherMenuPosX_2();
/*   75 */     int menuY = ImageManager.getImage(Images.flagBG).getHeight() + Renderer.boxBGExtraY + CFG.PADDING + ImageManager.getImage(Images.title500).getHeight();
/*      */     
/*   77 */     int buttonYPadding = CFG.PADDING + CFG.PADDING / 2;
/*   78 */     int buttonY = 0;
/*   79 */     int buttonH = CFG.isDesktop() ? CFG.BUTTON_HEIGHT3 : CFG.BUTTON_HEIGHT2;
/*      */     
/*   81 */     InGame_TechnologyChoose.IN_TECHNOLOGY_CHOOSE = false;
/*      */     
/*   83 */     if (iActiveCivID == Game.player.iCivID) {
/*   84 */       menuElements.add(new Text_Title_v2Center(Game.lang.get("GroupsOfAdvantages"), -1, CFG.FONT_BOLD, Images.boxTitleBORDERWIDTH, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 6));
/*   85 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */       
/*   87 */       menuElements.add(new ButtonStatsRectIMG_Active_Click(Game.lang.get("Administrative"), Images.government, paddingLeft2, buttonY, (menuWidth - paddingLeft2 * 2 - CFG.PADDING) / 2, buttonH, ImageManager.getImage(Game_Calendar.IMG_MANPOWER).getWidth(), 0, (iActiveSortID == 0) ? CFG.FONT_BOLD_SMALL : CFG.FONT_REGULAR_SMALL)
/*      */           {
/*      */             public void actionElement() {
/*   90 */               InGame_CivilizationAdvantages.iActiveSortID = 0;
/*   91 */               Game.menuManager.rebuildInGame_CivilizationAdvantages(InGame_CivilizationAdvantages.iActiveCivID);
/*   92 */               InGame_CivilizationAdvantages.lTime = 0L;
/*      */             }
/*      */ 
/*      */             
/*      */             protected Color getColor(boolean isActive) {
/*   97 */               if (InGame_CivilizationAdvantages.iActiveSortID == 0) {
/*   98 */                 return Colors.HOVER_GOLD;
/*      */               }
/*      */               
/*  101 */               return super.getColor(isActive);
/*      */             }
/*      */ 
/*      */             
/*      */             public void buildElementHover() {
/*  106 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  107 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */               
/*  109 */               int tNum = 0;
/*  110 */               int haveNum = 0;
/*  111 */               for (int i = 0; i < AdvantagesManager.iAdvantagesSize; i++) {
/*  112 */                 if (0 == ((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).GroupID) {
/*      */ 
/*      */ 
/*      */                   
/*  116 */                   if (Game.getCiv(InGame_CivilizationAdvantages.iActiveCivID).haveAdvantage(i, 0)) {
/*  117 */                     haveNum++;
/*      */                   }
/*      */                   
/*  120 */                   if (Game.getCiv(InGame_CivilizationAdvantages.iActiveCivID).getTechResearched(((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).RequiredTechID) || Game.getCiv(InGame_CivilizationAdvantages.iActiveCivID).haveAdvantage(i, 0))
/*      */                   {
/*      */ 
/*      */                     
/*  124 */                     tNum++; } 
/*      */                 } 
/*      */               } 
/*  127 */               nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("AdministrativeAdvantages"), Colors.HOVER_GOLD));
/*  128 */               nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.government, CFG.PADDING, 0));
/*  129 */               nElements.add(new MenuElement_HoverElement(nData));
/*  130 */               nData.clear();
/*      */               
/*  132 */               nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Advantages") + ": "));
/*  133 */               nData.add(new MenuElement_HoverElement_Type_TextTitle("" + haveNum + " / " + tNum, Colors.HOVER_GOLD));
/*  134 */               nData.add(new MenuElement_HoverElement_Type_ImageTitle(Images.advantages, CFG.PADDING, 0));
/*  135 */               nElements.add(new MenuElement_HoverElement(nData));
/*  136 */               nData.clear();
/*      */               
/*  138 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*      */             }
/*      */           });
/*  141 */       menuElements.add(new ButtonStatsRectIMG_Active_Click(Game.lang.get("Economic"), Game_Calendar.IMG_ECONOMY, paddingLeft2 + (menuWidth - paddingLeft2 * 2 - CFG.PADDING) / 2 + CFG.PADDING, buttonY, (menuWidth - paddingLeft2 * 2 - CFG.PADDING) / 2, buttonH, ImageManager.getImage(Game_Calendar.IMG_MANPOWER).getWidth(), 0, (iActiveSortID == 1) ? CFG.FONT_BOLD_SMALL : CFG.FONT_REGULAR_SMALL)
/*      */           {
/*      */             public void actionElement() {
/*  144 */               InGame_CivilizationAdvantages.iActiveSortID = 1;
/*  145 */               Game.menuManager.rebuildInGame_CivilizationAdvantages(InGame_CivilizationAdvantages.iActiveCivID);
/*  146 */               InGame_CivilizationAdvantages.lTime = 0L;
/*      */             }
/*      */ 
/*      */             
/*      */             protected Color getColor(boolean isActive) {
/*  151 */               if (InGame_CivilizationAdvantages.iActiveSortID == 1) {
/*  152 */                 return Colors.HOVER_GOLD;
/*      */               }
/*      */               
/*  155 */               return super.getColor(isActive);
/*      */             }
/*      */ 
/*      */             
/*      */             public void buildElementHover() {
/*  160 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  161 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */               
/*  163 */               int tNum = 0;
/*  164 */               int haveNum = 0;
/*  165 */               for (int i = 0; i < AdvantagesManager.iAdvantagesSize; i++) {
/*  166 */                 if (1 == ((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).GroupID) {
/*      */ 
/*      */ 
/*      */                   
/*  170 */                   if (Game.getCiv(InGame_CivilizationAdvantages.iActiveCivID).haveAdvantage(i, 0)) {
/*  171 */                     haveNum++;
/*      */                   }
/*      */                   
/*  174 */                   if (Game.getCiv(InGame_CivilizationAdvantages.iActiveCivID).getTechResearched(((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).RequiredTechID) || Game.getCiv(InGame_CivilizationAdvantages.iActiveCivID).haveAdvantage(i, 0))
/*      */                   {
/*      */ 
/*      */                     
/*  178 */                     tNum++; } 
/*      */                 } 
/*      */               } 
/*  181 */               nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("EconomicAdvantages"), Colors.HOVER_GOLD));
/*  182 */               nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Game_Calendar.IMG_ECONOMY, CFG.PADDING, 0));
/*  183 */               nElements.add(new MenuElement_HoverElement(nData));
/*  184 */               nData.clear();
/*      */               
/*  186 */               nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Advantages") + ": "));
/*  187 */               nData.add(new MenuElement_HoverElement_Type_TextTitle("" + haveNum + " / " + tNum, Colors.HOVER_GOLD));
/*  188 */               nData.add(new MenuElement_HoverElement_Type_ImageTitle(Images.advantages, CFG.PADDING, 0));
/*  189 */               nElements.add(new MenuElement_HoverElement(nData));
/*  190 */               nData.clear();
/*      */               
/*  192 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*      */             }
/*      */           });
/*  195 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */       
/*  197 */       menuElements.add(new ButtonStatsRectIMG_Active_Click(Game.lang.get("Military"), Game_Calendar.IMG_MANPOWER, paddingLeft2, buttonY, (menuWidth - paddingLeft2 * 2 - CFG.PADDING) / 2, buttonH, ImageManager.getImage(Game_Calendar.IMG_MANPOWER).getWidth(), 0, (iActiveSortID == 2) ? CFG.FONT_BOLD_SMALL : CFG.FONT_REGULAR_SMALL)
/*      */           {
/*      */             public void actionElement() {
/*  200 */               InGame_CivilizationAdvantages.iActiveSortID = 2;
/*  201 */               Game.menuManager.rebuildInGame_CivilizationAdvantages(InGame_CivilizationAdvantages.iActiveCivID);
/*  202 */               InGame_CivilizationAdvantages.lTime = 0L;
/*      */             }
/*      */ 
/*      */             
/*      */             protected Color getColor(boolean isActive) {
/*  207 */               if (InGame_CivilizationAdvantages.iActiveSortID == 2) {
/*  208 */                 return Colors.HOVER_GOLD;
/*      */               }
/*      */               
/*  211 */               return super.getColor(isActive);
/*      */             }
/*      */ 
/*      */             
/*      */             public void buildElementHover() {
/*  216 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  217 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */               
/*  219 */               int tNum = 0;
/*  220 */               int haveNum = 0;
/*  221 */               for (int i = 0; i < AdvantagesManager.iAdvantagesSize; i++) {
/*  222 */                 if (2 == ((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).GroupID) {
/*      */ 
/*      */ 
/*      */                   
/*  226 */                   if (Game.getCiv(InGame_CivilizationAdvantages.iActiveCivID).haveAdvantage(i, 0)) {
/*  227 */                     haveNum++;
/*      */                   }
/*      */                   
/*  230 */                   if (Game.getCiv(InGame_CivilizationAdvantages.iActiveCivID).getTechResearched(((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).RequiredTechID) || Game.getCiv(InGame_CivilizationAdvantages.iActiveCivID).haveAdvantage(i, 0))
/*      */                   {
/*      */ 
/*      */                     
/*  234 */                     tNum++; } 
/*      */                 } 
/*      */               } 
/*  237 */               nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("MilitaryAdvantages"), Colors.HOVER_GOLD));
/*  238 */               nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Game_Calendar.IMG_MANPOWER, CFG.PADDING, 0));
/*  239 */               nElements.add(new MenuElement_HoverElement(nData));
/*  240 */               nData.clear();
/*      */               
/*  242 */               nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Advantages") + ": "));
/*  243 */               nData.add(new MenuElement_HoverElement_Type_TextTitle("" + haveNum + " / " + tNum, Colors.HOVER_GOLD));
/*  244 */               nData.add(new MenuElement_HoverElement_Type_ImageTitle(Images.advantages, CFG.PADDING, 0));
/*  245 */               nElements.add(new MenuElement_HoverElement(nData));
/*  246 */               nData.clear();
/*      */               
/*  248 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*      */             }
/*      */           });
/*  251 */       menuElements.add(new ButtonStatsRectIMG_Active_Click(Game.lang.get("All"), Images.advantages, paddingLeft2 + (menuWidth - paddingLeft2 * 2 - CFG.PADDING) / 2 + CFG.PADDING, buttonY, (menuWidth - paddingLeft2 * 2 - CFG.PADDING) / 2, buttonH, ImageManager.getImage(Game_Calendar.IMG_MANPOWER).getWidth(), 0, (iActiveSortID == -1) ? CFG.FONT_BOLD_SMALL : CFG.FONT_REGULAR_SMALL)
/*      */           {
/*      */             public void actionElement() {
/*  254 */               InGame_CivilizationAdvantages.iActiveSortID = -1;
/*  255 */               Game.menuManager.rebuildInGame_CivilizationAdvantages(InGame_CivilizationAdvantages.iActiveCivID);
/*  256 */               InGame_CivilizationAdvantages.lTime = 0L;
/*      */             }
/*      */ 
/*      */             
/*      */             protected Color getColor(boolean isActive) {
/*  261 */               if (InGame_CivilizationAdvantages.iActiveSortID == -1) {
/*  262 */                 return Colors.HOVER_GOLD;
/*      */               }
/*      */               
/*  265 */               return super.getColor(isActive);
/*      */             }
/*      */ 
/*      */             
/*      */             public void buildElementHover() {
/*  270 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  271 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */               
/*  273 */               int tNum = 0;
/*  274 */               int haveNum = 0;
/*  275 */               for (int i = 0; i < AdvantagesManager.iAdvantagesSize; i++) {
/*  276 */                 if (Game.getCiv(InGame_CivilizationAdvantages.iActiveCivID).haveAdvantage(i, 0)) {
/*  277 */                   haveNum++;
/*      */                 }
/*      */                 
/*  280 */                 if (Game.getCiv(InGame_CivilizationAdvantages.iActiveCivID).getTechResearched(((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).RequiredTechID) || Game.getCiv(InGame_CivilizationAdvantages.iActiveCivID).haveAdvantage(i, 0))
/*      */                 {
/*      */ 
/*      */                   
/*  284 */                   tNum++;
/*      */                 }
/*      */               } 
/*  287 */               nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("All"), Colors.HOVER_GOLD));
/*  288 */               nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.advantages, CFG.PADDING, 0));
/*  289 */               nElements.add(new MenuElement_HoverElement(nData));
/*  290 */               nData.clear();
/*      */               
/*  292 */               nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Advantages") + ": "));
/*  293 */               nData.add(new MenuElement_HoverElement_Type_TextTitle("" + haveNum + " / " + tNum, Colors.HOVER_GOLD));
/*  294 */               nData.add(new MenuElement_HoverElement_Type_ImageTitle(Images.advantages, CFG.PADDING, 0));
/*  295 */               nElements.add(new MenuElement_HoverElement(nData));
/*  296 */               nData.clear();
/*      */               
/*  298 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*      */             }
/*      */           });
/*  301 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */       
/*  303 */       if (Game.getCiv(Game.player.iCivID).getAdvantagePoints() > 0) {
/*  304 */         menuElements.add(new Text_Title_v2_TextLR(Game.lang.get("Advantages"), CFG.BUTTON_WIDTH / 4, Images.boxTitleBORDERWIDTH, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 4, ""));
/*  305 */         buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */         
/*  307 */         menuElements.add(new ButtonStatsRectIMG_Active_Click(Game.lang.get("UnlockAdvantage") + ": " + Game.lang.get("Random"), Images.advantages, paddingLeft2, buttonY, menuWidth - paddingLeft2 * 2, buttonH, ImageManager.getImage(Game_Calendar.IMG_MANPOWER).getWidth(), 0, (iActiveSortID == 0) ? CFG.FONT_BOLD_SMALL : CFG.FONT_REGULAR_SMALL)
/*      */             {
/*      */               public void actionElement() {
/*  310 */                 int aID = AI_Advantages.takeAdvantage_Player(Game.player.iCivID);
/*      */                 
/*  312 */                 if (aID >= 0) {
/*  313 */                   InGame_Info.iCivID = Game.player.iCivID;
/*  314 */                   InGame_Info.iCivID2 = 0;
/*      */                   
/*  316 */                   Game.menuManager.rebuildInGame_Info(Game.lang.get("CivilizationAdvantage"), AdvantagesManager.getAdvantageName(aID) + " - " + Game.lang.get("Unlocked"));
/*  317 */                   InGame_Info.imgID = Images.infoAdvantage;
/*      */                 } 
/*      */                 
/*  320 */                 Game.menuManager.rebuildInGame_CivilizationAdvantages_SavePos(Game.player.iCivID);
/*      */                 
/*  322 */                 InGame_CivilizationAdvantages.lTime = 0L;
/*      */               }
/*      */ 
/*      */               
/*      */               public void buildElementHover() {
/*  327 */                 List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  328 */                 List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */                 
/*  330 */                 nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("UnlockAdvantage") + ": ", CFG.FONT_BOLD, Colors.HOVER_LEFT));
/*  331 */                 nData.add(new MenuElement_HoverElement_Type_TextTitle_BG_Clear(Game.lang.get("Random"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/*  332 */                 nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.advantages, CFG.PADDING, 0));
/*  333 */                 nElements.add(new MenuElement_HoverElement(nData));
/*  334 */                 nData.clear();
/*      */                 
/*  336 */                 this.menuElementHover = new MenuElement_Hover(nElements, true);
/*      */               }
/*      */             });
/*  339 */         buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */       } 
/*      */     } else {
/*      */       
/*  343 */       buttonY += CFG.PADDING;
/*      */       
/*  345 */       menuElements.add(new ButtonStatsRectIMG_Active_Click(Game.lang.get("CivilizationAdvantages") + ": " + (Game.getCiv(iActiveCivID)).iAdvantagesSize, Images.advantages, paddingLeft2, buttonY, menuWidth - paddingLeft2 * 2, buttonH, ImageManager.getImage(Images.advantages).getWidth(), 0)
/*      */           {
/*      */             public void actionElement() {
/*  348 */               Game.menuManager.rebuildInGame_Civ_UnlockedTechnologies();
/*      */             }
/*      */ 
/*      */             
/*      */             public void buildElementHover() {
/*  353 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  354 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */               
/*  356 */               nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.getCiv(InGame_CivilizationAdvantages.iActiveCivID).getCivName() + ": " + Game.lang.get("UnlockedTechnologies"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/*  357 */               nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Game_Calendar.IMG_TECHNOLOGY, CFG.PADDING, 0));
/*  358 */               nElements.add(new MenuElement_HoverElement(nData));
/*  359 */               nData.clear();
/*      */               
/*  361 */               this.menuElementHover = new MenuElement_Hover(nElements, true);
/*      */             }
/*      */           });
/*  364 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */     } 
/*      */     
/*  367 */     int tTitleH = CFG.TEXT_HEIGHT + CFG.PADDING * 5;
/*  368 */     int startPosX = 0;
/*      */     
/*  370 */     List<List<MenuElement>> toSort = new ArrayList<>();
/*      */     
/*  372 */     for (int i = 0; i < AdvantagesManager.iAdvantagesSize; i++) {
/*  373 */       if (iActiveCivID == Game.player.iCivID) {
/*  374 */         if (iActiveSortID >= 0 && 
/*  375 */           iActiveSortID != ((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).GroupID) {
/*      */           continue;
/*      */         }
/*      */ 
/*      */         
/*  380 */         if (!Game.getCiv(iActiveCivID).getTechResearched(((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).RequiredTechID) && !Game.getCiv(iActiveCivID).haveAdvantage(i, 0))
/*      */         {
/*      */           continue;
/*      */         }
/*      */       }
/*  385 */       else if (!Game.getCiv(iActiveCivID).haveAdvantage(i, 0)) {
/*      */         continue;
/*      */       } 
/*      */ 
/*      */       
/*  390 */       startPosX = Math.max(CFG.PADDING * 2, menuWidth / 2 - (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).ImageID.length * Button_Advantage2.getButtonWidth() + CFG.PADDING * 2 * (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).ImageID.length - 1)) / 2);
/*      */       
/*  392 */       if (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).ConstructionCost != null) {
/*  393 */         List<MenuElement> tList = new ArrayList<>();
/*  394 */         tList.add(new Button_Advantage_Title(Game.getCiv(iActiveCivID).haveAdvantageMaxLvl(i), Game.lang
/*  395 */               .get("ConstructionCost") + "", Images.boxTitleBORDERWIDTH, 0, menuWidth - Images.boxTitleBORDERWIDTH * 2, tTitleH));
/*      */         
/*  397 */         for (int j = 0; j < ((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).ConstructionCost.length; j++) {
/*  398 */           tList.add(new Button_Advantage2(startPosX + j * Button_Advantage2.getButtonWidth() + CFG.PADDING * 2 * j, tTitleH + CFG.PADDING, i, j, Game.lang
/*  399 */                 .get("ConstructionCost"), "" + 
/*  400 */                 CFG.getPrecision2(((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).ConstructionCost[j] * 100.0F, 10) + "%", Images.construction)
/*      */               {
/*  402 */                 public void actionElement() { InGame_CivilizationAdvantages.this.actionUnlock(getValue1(), getValue2(), getTextToDraw()); } });
/*      */         } 
/*  404 */         tList.add(new Empty_AdvantageBG(menuWidth - Images.boxTitleBORDERWIDTH, tTitleH, Images.boxTitleBORDERWIDTH, Button_Advantage2.getButtonHeight() + CFG.PADDING * 2));
/*  405 */         toSort.add(tList);
/*      */       }
/*  407 */       else if (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).AdministrationBuildingsCost != null) {
/*  408 */         List<MenuElement> tList = new ArrayList<>();
/*  409 */         tList.add(new Button_Advantage_Title(Game.getCiv(iActiveCivID).haveAdvantageMaxLvl(i), Game.lang
/*  410 */               .get("AdministrationBuildingsCost") + "", Images.boxTitleBORDERWIDTH, 0, menuWidth - Images.boxTitleBORDERWIDTH * 2, tTitleH));
/*      */         
/*  412 */         for (int j = 0; j < ((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).AdministrationBuildingsCost.length; j++) {
/*  413 */           tList.add(new Button_Advantage2(startPosX + j * Button_Advantage2.getButtonWidth() + CFG.PADDING * 2 * j, tTitleH + CFG.PADDING, i, j, Game.lang
/*  414 */                 .get("AdministrationBuildingsCost"), "" + 
/*  415 */                 CFG.getPrecision2(((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).AdministrationBuildingsCost[j] * 100.0F, 10) + "%", Images.construction)
/*      */               {
/*  417 */                 public void actionElement() { InGame_CivilizationAdvantages.this.actionUnlock(getValue1(), getValue2(), getTextToDraw()); } });
/*      */         } 
/*  419 */         tList.add(new Empty_AdvantageBG(menuWidth - Images.boxTitleBORDERWIDTH, tTitleH, Images.boxTitleBORDERWIDTH, Button_Advantage2.getButtonHeight() + CFG.PADDING * 2));
/*  420 */         toSort.add(tList);
/*      */       }
/*  422 */       else if (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).MilitaryBuildingsCost != null) {
/*  423 */         List<MenuElement> tList = new ArrayList<>();
/*  424 */         tList.add(new Button_Advantage_Title(Game.getCiv(iActiveCivID).haveAdvantageMaxLvl(i), Game.lang
/*  425 */               .get("MilitaryBuildingsCost") + "", Images.boxTitleBORDERWIDTH, 0, menuWidth - Images.boxTitleBORDERWIDTH * 2, tTitleH));
/*      */         
/*  427 */         for (int j = 0; j < ((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).MilitaryBuildingsCost.length; j++) {
/*  428 */           tList.add(new Button_Advantage2(startPosX + j * Button_Advantage2.getButtonWidth() + CFG.PADDING * 2 * j, tTitleH + CFG.PADDING, i, j, Game.lang
/*  429 */                 .get("MilitaryBuildingsCost"), "" + 
/*  430 */                 CFG.getPrecision2(((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).MilitaryBuildingsCost[j] * 100.0F, 10) + "%", Images.construction)
/*      */               {
/*  432 */                 public void actionElement() { InGame_CivilizationAdvantages.this.actionUnlock(getValue1(), getValue2(), getTextToDraw()); } });
/*      */         } 
/*  434 */         tList.add(new Empty_AdvantageBG(menuWidth - Images.boxTitleBORDERWIDTH, tTitleH, Images.boxTitleBORDERWIDTH, Button_Advantage2.getButtonHeight() + CFG.PADDING * 2));
/*  435 */         toSort.add(tList);
/*      */       }
/*  437 */       else if (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).EconomyBuildingsCost != null) {
/*  438 */         List<MenuElement> tList = new ArrayList<>();
/*  439 */         tList.add(new Button_Advantage_Title(Game.getCiv(iActiveCivID).haveAdvantageMaxLvl(i), Game.lang
/*  440 */               .get("EconomyBuildingsCost") + "", Images.boxTitleBORDERWIDTH, 0, menuWidth - Images.boxTitleBORDERWIDTH * 2, tTitleH));
/*      */         
/*  442 */         for (int j = 0; j < ((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).EconomyBuildingsCost.length; j++) {
/*  443 */           tList.add(new Button_Advantage2(startPosX + j * Button_Advantage2.getButtonWidth() + CFG.PADDING * 2 * j, tTitleH + CFG.PADDING, i, j, Game.lang
/*  444 */                 .get("EconomyBuildingsCost"), "" + 
/*  445 */                 CFG.getPrecision2(((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).EconomyBuildingsCost[j] * 100.0F, 10) + "%", Images.construction)
/*      */               {
/*  447 */                 public void actionElement() { InGame_CivilizationAdvantages.this.actionUnlock(getValue1(), getValue2(), getTextToDraw()); } });
/*      */         } 
/*  449 */         tList.add(new Empty_AdvantageBG(menuWidth - Images.boxTitleBORDERWIDTH, tTitleH, Images.boxTitleBORDERWIDTH, Button_Advantage2.getButtonHeight() + CFG.PADDING * 2));
/*  450 */         toSort.add(tList);
/*      */       }
/*  452 */       else if (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).ConstructionTime != null) {
/*  453 */         List<MenuElement> tList = new ArrayList<>();
/*  454 */         tList.add(new Button_Advantage_Title(Game.getCiv(iActiveCivID).haveAdvantageMaxLvl(i), Game.lang
/*  455 */               .get("ConstructionTime") + "", Images.boxTitleBORDERWIDTH, 0, menuWidth - Images.boxTitleBORDERWIDTH * 2, tTitleH));
/*      */         
/*  457 */         for (int j = 0; j < ((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).ConstructionTime.length; j++) {
/*  458 */           tList.add(new Button_Advantage2(startPosX + j * Button_Advantage2.getButtonWidth() + CFG.PADDING * 2 * j, tTitleH + CFG.PADDING, i, j, Game.lang
/*  459 */                 .get("ConstructionTime"), "" + 
/*  460 */                 CFG.getPrecision2(((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).ConstructionTime[j] * 100.0F, 10) + "%", Images.buildTime)
/*      */               {
/*  462 */                 public void actionElement() { InGame_CivilizationAdvantages.this.actionUnlock(getValue1(), getValue2(), getTextToDraw()); } });
/*      */         } 
/*  464 */         tList.add(new Empty_AdvantageBG(menuWidth - Images.boxTitleBORDERWIDTH, tTitleH, Images.boxTitleBORDERWIDTH, Button_Advantage2.getButtonHeight() + CFG.PADDING * 2));
/*  465 */         toSort.add(tList);
/*      */       }
/*  467 */       else if (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).WonderConstructionCost != null) {
/*  468 */         List<MenuElement> tList = new ArrayList<>();
/*  469 */         tList.add(new Button_Advantage_Title(Game.getCiv(iActiveCivID).haveAdvantageMaxLvl(i), Game.lang
/*  470 */               .get("WonderConstructionCost") + "", Images.boxTitleBORDERWIDTH, 0, menuWidth - Images.boxTitleBORDERWIDTH * 2, tTitleH));
/*      */         
/*  472 */         for (int j = 0; j < ((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).WonderConstructionCost.length; j++) {
/*  473 */           tList.add(new Button_Advantage2(startPosX + j * Button_Advantage2.getButtonWidth() + CFG.PADDING * 2 * j, tTitleH + CFG.PADDING, i, j, Game.lang
/*  474 */                 .get("WonderConstructionCost"), "" + 
/*  475 */                 CFG.getPrecision2(((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).WonderConstructionCost[j] * 100.0F, 10) + "%", Images.mapModesWonders)
/*      */               {
/*  477 */                 public void actionElement() { InGame_CivilizationAdvantages.this.actionUnlock(getValue1(), getValue2(), getTextToDraw()); } });
/*      */         } 
/*  479 */         tList.add(new Empty_AdvantageBG(menuWidth - Images.boxTitleBORDERWIDTH, tTitleH, Images.boxTitleBORDERWIDTH, Button_Advantage2.getButtonHeight() + CFG.PADDING * 2));
/*  480 */         toSort.add(tList);
/*      */       }
/*  482 */       else if (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).TaxEfficiency != null) {
/*  483 */         List<MenuElement> tList = new ArrayList<>();
/*  484 */         tList.add(new Button_Advantage_Title(Game.getCiv(iActiveCivID).haveAdvantageMaxLvl(i), Game.lang
/*  485 */               .get("TaxEfficiency") + "", Images.boxTitleBORDERWIDTH, 0, menuWidth - Images.boxTitleBORDERWIDTH * 2, tTitleH));
/*      */         
/*  487 */         for (int j = 0; j < ((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).TaxEfficiency.length; j++) {
/*  488 */           tList.add(new Button_Advantage2(startPosX + j * Button_Advantage2.getButtonWidth() + CFG.PADDING * 2 * j, tTitleH + CFG.PADDING, i, j, Game.lang
/*  489 */                 .get("TaxEfficiency"), (
/*  490 */                 (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).TaxEfficiency[j] > 0.0F) ? "+" : "") + CFG.getPrecision2(((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).TaxEfficiency[j], 10) + "%", Images.tax)
/*      */               {
/*  492 */                 public void actionElement() { InGame_CivilizationAdvantages.this.actionUnlock(getValue1(), getValue2(), getTextToDraw()); } });
/*      */         } 
/*  494 */         tList.add(new Empty_AdvantageBG(menuWidth - Images.boxTitleBORDERWIDTH, tTitleH, Images.boxTitleBORDERWIDTH, Button_Advantage2.getButtonHeight() + CFG.PADDING * 2));
/*  495 */         toSort.add(tList);
/*      */       }
/*  497 */       else if (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).ProvinceMaintenance != null) {
/*  498 */         List<MenuElement> tList = new ArrayList<>();
/*  499 */         tList.add(new Button_Advantage_Title(Game.getCiv(iActiveCivID).haveAdvantageMaxLvl(i), Game.lang
/*  500 */               .get("ProvinceMaintenance") + "", Images.boxTitleBORDERWIDTH, 0, menuWidth - Images.boxTitleBORDERWIDTH * 2, tTitleH));
/*      */         
/*  502 */         for (int j = 0; j < ((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).ProvinceMaintenance.length; j++) {
/*  503 */           tList.add(new Button_Advantage2(startPosX + j * Button_Advantage2.getButtonWidth() + CFG.PADDING * 2 * j, tTitleH + CFG.PADDING, i, j, Game.lang
/*  504 */                 .get("ProvinceMaintenance"), (
/*  505 */                 (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).ProvinceMaintenance[j] > 0.0F) ? "+" : "") + CFG.getPrecision2(((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).ProvinceMaintenance[j], 10) + "%", Images.provinces)
/*      */               {
/*  507 */                 public void actionElement() { InGame_CivilizationAdvantages.this.actionUnlock(getValue1(), getValue2(), getTextToDraw()); } });
/*      */         } 
/*  509 */         tList.add(new Empty_AdvantageBG(menuWidth - Images.boxTitleBORDERWIDTH, tTitleH, Images.boxTitleBORDERWIDTH, Button_Advantage2.getButtonHeight() + CFG.PADDING * 2));
/*  510 */         toSort.add(tList);
/*      */       }
/*  512 */       else if (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).BuildingsMaintenanceCost != null) {
/*  513 */         List<MenuElement> tList = new ArrayList<>();
/*  514 */         tList.add(new Button_Advantage_Title(Game.getCiv(iActiveCivID).haveAdvantageMaxLvl(i), Game.lang
/*  515 */               .get("BuildingsMaintenanceCost") + "", Images.boxTitleBORDERWIDTH, 0, menuWidth - Images.boxTitleBORDERWIDTH * 2, tTitleH));
/*      */         
/*  517 */         for (int j = 0; j < ((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).BuildingsMaintenanceCost.length; j++) {
/*  518 */           tList.add(new Button_Advantage2(startPosX + j * Button_Advantage2.getButtonWidth() + CFG.PADDING * 2 * j, tTitleH + CFG.PADDING, i, j, Game.lang
/*  519 */                 .get("BuildingsMaintenanceCost"), (
/*  520 */                 (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).BuildingsMaintenanceCost[j] > 0.0F) ? "+" : "") + CFG.getPrecision2(((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).BuildingsMaintenanceCost[j] * 100.0F, 10) + "%", Images.buildings)
/*      */               {
/*  522 */                 public void actionElement() { InGame_CivilizationAdvantages.this.actionUnlock(getValue1(), getValue2(), getTextToDraw()); } });
/*      */         } 
/*  524 */         tList.add(new Empty_AdvantageBG(menuWidth - Images.boxTitleBORDERWIDTH, tTitleH, Images.boxTitleBORDERWIDTH, Button_Advantage2.getButtonHeight() + CFG.PADDING * 2));
/*  525 */         toSort.add(tList);
/*      */       }
/*  527 */       else if (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).ManpowerRecoverySpeed != null) {
/*  528 */         List<MenuElement> tList = new ArrayList<>();
/*  529 */         tList.add(new Button_Advantage_Title(Game.getCiv(iActiveCivID).haveAdvantageMaxLvl(i), Game.lang
/*  530 */               .get("ManpowerRecoverySpeed") + "", Images.boxTitleBORDERWIDTH, 0, menuWidth - Images.boxTitleBORDERWIDTH * 2, tTitleH));
/*      */         
/*  532 */         for (int j = 0; j < ((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).ManpowerRecoverySpeed.length; j++) {
/*  533 */           tList.add(new Button_Advantage2(startPosX + j * Button_Advantage2.getButtonWidth() + CFG.PADDING * 2 * j, tTitleH + CFG.PADDING, i, j, Game.lang
/*  534 */                 .get("ManpowerRecoverySpeed"), (
/*  535 */                 (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).ManpowerRecoverySpeed[j] > 0.0F) ? "+" : "") + CFG.getPrecision2(((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).ManpowerRecoverySpeed[j] * 100.0F, 10) + "%", Game_Calendar.IMG_MANPOWER_TIME)
/*      */               {
/*  537 */                 public void actionElement() { InGame_CivilizationAdvantages.this.actionUnlock(getValue1(), getValue2(), getTextToDraw()); } });
/*      */         } 
/*  539 */         tList.add(new Empty_AdvantageBG(menuWidth - Images.boxTitleBORDERWIDTH, tTitleH, Images.boxTitleBORDERWIDTH, Button_Advantage2.getButtonHeight() + CFG.PADDING * 2));
/*  540 */         toSort.add(tList);
/*      */       }
/*  542 */       else if (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).ArmyMoraleRecovery != null) {
/*  543 */         List<MenuElement> tList = new ArrayList<>();
/*  544 */         tList.add(new Button_Advantage_Title(Game.getCiv(iActiveCivID).haveAdvantageMaxLvl(i), Game.lang
/*  545 */               .get("ArmyMoraleRecovery") + "", Images.boxTitleBORDERWIDTH, 0, menuWidth - Images.boxTitleBORDERWIDTH * 2, tTitleH));
/*      */         
/*  547 */         for (int j = 0; j < ((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).ArmyMoraleRecovery.length; j++) {
/*  548 */           tList.add(new Button_Advantage2(startPosX + j * Button_Advantage2.getButtonWidth() + CFG.PADDING * 2 * j, tTitleH + CFG.PADDING, i, j, Game.lang
/*  549 */                 .get("ArmyMoraleRecovery"), (
/*  550 */                 (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).ArmyMoraleRecovery[j] > 0.0F) ? "+" : "") + CFG.getPrecision2(((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).ArmyMoraleRecovery[j] * 100.0F, 10) + "%", Images.morale)
/*      */               {
/*  552 */                 public void actionElement() { InGame_CivilizationAdvantages.this.actionUnlock(getValue1(), getValue2(), getTextToDraw()); } });
/*      */         } 
/*  554 */         tList.add(new Empty_AdvantageBG(menuWidth - Images.boxTitleBORDERWIDTH, tTitleH, Images.boxTitleBORDERWIDTH, Button_Advantage2.getButtonHeight() + CFG.PADDING * 2));
/*  555 */         toSort.add(tList);
/*      */       }
/*  557 */       else if (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).WarScoreCost != null) {
/*  558 */         List<MenuElement> tList = new ArrayList<>();
/*  559 */         tList.add(new Button_Advantage_Title(Game.getCiv(iActiveCivID).haveAdvantageMaxLvl(i), Game.lang
/*  560 */               .get("WarScoreCost") + "", Images.boxTitleBORDERWIDTH, 0, menuWidth - Images.boxTitleBORDERWIDTH * 2, tTitleH));
/*      */         
/*  562 */         for (int j = 0; j < ((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).WarScoreCost.length; j++) {
/*  563 */           tList.add(new Button_Advantage2(startPosX + j * Button_Advantage2.getButtonWidth() + CFG.PADDING * 2 * j, tTitleH + CFG.PADDING, i, j, Game.lang
/*  564 */                 .get("WarScoreCost"), (
/*  565 */                 (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).WarScoreCost[j] > 0.0F) ? "+" : "") + CFG.getPrecision2(((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).WarScoreCost[j] * 100.0F, 10) + "%", Images.victoryPoints)
/*      */               {
/*  567 */                 public void actionElement() { InGame_CivilizationAdvantages.this.actionUnlock(getValue1(), getValue2(), getTextToDraw()); } });
/*      */         } 
/*  569 */         tList.add(new Empty_AdvantageBG(menuWidth - Images.boxTitleBORDERWIDTH, tTitleH, Images.boxTitleBORDERWIDTH, Button_Advantage2.getButtonHeight() + CFG.PADDING * 2));
/*  570 */         toSort.add(tList);
/*      */       }
/*  572 */       else if (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).ReinforcementSpeed != null) {
/*  573 */         List<MenuElement> tList = new ArrayList<>();
/*  574 */         tList.add(new Button_Advantage_Title(Game.getCiv(iActiveCivID).haveAdvantageMaxLvl(i), Game.lang
/*  575 */               .get("ReinforcementSpeed") + "", Images.boxTitleBORDERWIDTH, 0, menuWidth - Images.boxTitleBORDERWIDTH * 2, tTitleH));
/*      */         
/*  577 */         for (int j = 0; j < ((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).ReinforcementSpeed.length; j++) {
/*  578 */           tList.add(new Button_Advantage2(startPosX + j * Button_Advantage2.getButtonWidth() + CFG.PADDING * 2 * j, tTitleH + CFG.PADDING, i, j, Game.lang
/*  579 */                 .get("ReinforcementSpeed"), (
/*  580 */                 (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).ReinforcementSpeed[j] > 0.0F) ? "+" : "") + CFG.getPrecision2(((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).ReinforcementSpeed[j] * 100.0F, 10) + "%", Game_Calendar.IMG_MANPOWER_TIME)
/*      */               {
/*  582 */                 public void actionElement() { InGame_CivilizationAdvantages.this.actionUnlock(getValue1(), getValue2(), getTextToDraw()); } });
/*      */         } 
/*  584 */         tList.add(new Empty_AdvantageBG(menuWidth - Images.boxTitleBORDERWIDTH, tTitleH, Images.boxTitleBORDERWIDTH, Button_Advantage2.getButtonHeight() + CFG.PADDING * 2));
/*  585 */         toSort.add(tList);
/*      */       }
/*  587 */       else if (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).MaxManpower != null) {
/*  588 */         List<MenuElement> tList = new ArrayList<>();
/*  589 */         tList.add(new Button_Advantage_Title(Game.getCiv(iActiveCivID).haveAdvantageMaxLvl(i), Game.lang
/*  590 */               .get("MaximumManpower") + "", Images.boxTitleBORDERWIDTH, 0, menuWidth - Images.boxTitleBORDERWIDTH * 2, tTitleH));
/*      */         
/*  592 */         for (int j = 0; j < ((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).MaxManpower.length; j++) {
/*  593 */           tList.add(new Button_Advantage2(startPosX + j * Button_Advantage2.getButtonWidth() + CFG.PADDING * 2 * j, tTitleH + CFG.PADDING, i, j, Game.lang
/*  594 */                 .get("MaximumManpower"), (
/*  595 */                 (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).MaxManpower[j] > 0) ? "+" : "") + CFG.getNumberWithSpaces("" + ((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).MaxManpower[j]), Game_Calendar.IMG_MANPOWER_UP)
/*      */               {
/*  597 */                 public void actionElement() { InGame_CivilizationAdvantages.this.actionUnlock(getValue1(), getValue2(), getTextToDraw()); } });
/*      */         } 
/*  599 */         tList.add(new Empty_AdvantageBG(menuWidth - Images.boxTitleBORDERWIDTH, tTitleH, Images.boxTitleBORDERWIDTH, Button_Advantage2.getButtonHeight() + CFG.PADDING * 2));
/*  600 */         toSort.add(tList);
/*      */       }
/*  602 */       else if (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).Research != null) {
/*  603 */         List<MenuElement> tList = new ArrayList<>();
/*  604 */         tList.add(new Button_Advantage_Title(Game.getCiv(iActiveCivID).haveAdvantageMaxLvl(i), Game.lang
/*  605 */               .get("Research") + "", Images.boxTitleBORDERWIDTH, 0, menuWidth - Images.boxTitleBORDERWIDTH * 2, tTitleH));
/*      */         
/*  607 */         for (int j = 0; j < ((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).Research.length; j++) {
/*  608 */           tList.add(new Button_Advantage2(startPosX + j * Button_Advantage2.getButtonWidth() + CFG.PADDING * 2 * j, tTitleH + CFG.PADDING, i, j, Game.lang
/*  609 */                 .get("Research"), (
/*  610 */                 (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).Research[j] > 0.0F) ? "+" : "") + CFG.getPrecision2(((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).Research[j], 10) + "%", Game_Calendar.IMG_TECHNOLOGY)
/*      */               {
/*  612 */                 public void actionElement() { InGame_CivilizationAdvantages.this.actionUnlock(getValue1(), getValue2(), getTextToDraw()); } });
/*      */         } 
/*  614 */         tList.add(new Empty_AdvantageBG(menuWidth - Images.boxTitleBORDERWIDTH, tTitleH, Images.boxTitleBORDERWIDTH, Button_Advantage2.getButtonHeight() + CFG.PADDING * 2));
/*  615 */         toSort.add(tList);
/*      */       }
/*  617 */       else if (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).ResearchPoints != null) {
/*  618 */         List<MenuElement> tList = new ArrayList<>();
/*  619 */         tList.add(new Button_Advantage_Title(Game.getCiv(iActiveCivID).haveAdvantageMaxLvl(i), Game.lang
/*  620 */               .get("ResearchPerMonth") + "", Images.boxTitleBORDERWIDTH, 0, menuWidth - Images.boxTitleBORDERWIDTH * 2, tTitleH));
/*      */         
/*  622 */         for (int j = 0; j < ((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).ResearchPoints.length; j++) {
/*  623 */           tList.add(new Button_Advantage2(startPosX + j * Button_Advantage2.getButtonWidth() + CFG.PADDING * 2 * j, tTitleH + CFG.PADDING, i, j, Game.lang
/*  624 */                 .get("ResearchPerMonth"), (
/*  625 */                 (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).ResearchPoints[j] > 0.0F) ? "+" : "") + CFG.getPrecision2(((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).ResearchPoints[j], 100), Game_Calendar.IMG_TECHNOLOGY)
/*      */               {
/*  627 */                 public void actionElement() { InGame_CivilizationAdvantages.this.actionUnlock(getValue1(), getValue2(), getTextToDraw()); } });
/*      */         } 
/*  629 */         tList.add(new Empty_AdvantageBG(menuWidth - Images.boxTitleBORDERWIDTH, tTitleH, Images.boxTitleBORDERWIDTH, Button_Advantage2.getButtonHeight() + CFG.PADDING * 2));
/*  630 */         toSort.add(tList);
/*      */       }
/*  632 */       else if (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).BuildingSlot != null) {
/*  633 */         List<MenuElement> tList = new ArrayList<>();
/*  634 */         tList.add(new Button_Advantage_Title(Game.getCiv(iActiveCivID).haveAdvantageMaxLvl(i), Game.lang
/*  635 */               .get("AdditionalBuildingsInProvince") + "", Images.boxTitleBORDERWIDTH, 0, menuWidth - Images.boxTitleBORDERWIDTH * 2, tTitleH));
/*      */         
/*  637 */         for (int j = 0; j < ((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).BuildingSlot.length; j++) {
/*  638 */           tList.add(new Button_Advantage2(startPosX + j * Button_Advantage2.getButtonWidth() + CFG.PADDING * 2 * j, tTitleH + CFG.PADDING, i, j, Game.lang
/*  639 */                 .get("AdditionalBuildingsInProvince"), (
/*  640 */                 (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).BuildingSlot[j] > 0) ? "+" : "") + CFG.getPrecision2(((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).BuildingSlot[j], 1), Images.build)
/*      */               {
/*  642 */                 public void actionElement() { InGame_CivilizationAdvantages.this.actionUnlock(getValue1(), getValue2(), getTextToDraw()); } });
/*      */         } 
/*  644 */         tList.add(new Empty_AdvantageBG(menuWidth - Images.boxTitleBORDERWIDTH, tTitleH, Images.boxTitleBORDERWIDTH, Button_Advantage2.getButtonHeight() + CFG.PADDING * 2));
/*  645 */         toSort.add(tList);
/*      */       }
/*  647 */       else if (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).MaxInfrastructure != null) {
/*  648 */         List<MenuElement> tList = new ArrayList<>();
/*  649 */         tList.add(new Button_Advantage_Title(Game.getCiv(iActiveCivID).haveAdvantageMaxLvl(i), Game.lang
/*  650 */               .get("MaximumInfrastructureLevel") + "", Images.boxTitleBORDERWIDTH, 0, menuWidth - Images.boxTitleBORDERWIDTH * 2, tTitleH));
/*      */         
/*  652 */         for (int j = 0; j < ((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).MaxInfrastructure.length; j++) {
/*  653 */           tList.add(new Button_Advantage2(startPosX + j * Button_Advantage2.getButtonWidth() + CFG.PADDING * 2 * j, tTitleH + CFG.PADDING, i, j, Game.lang
/*  654 */                 .get("MaximumInfrastructureLevel"), (
/*  655 */                 (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).MaxInfrastructure[j] > 0) ? "+" : "") + CFG.getPrecision2(((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).MaxInfrastructure[j], 1), Images.infrastructure)
/*      */               {
/*  657 */                 public void actionElement() { InGame_CivilizationAdvantages.this.actionUnlock(getValue1(), getValue2(), getTextToDraw()); } });
/*      */         } 
/*  659 */         tList.add(new Empty_AdvantageBG(menuWidth - Images.boxTitleBORDERWIDTH, tTitleH, Images.boxTitleBORDERWIDTH, Button_Advantage2.getButtonHeight() + CFG.PADDING * 2));
/*  660 */         toSort.add(tList);
/*      */       }
/*  662 */       else if (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).Devastation != null) {
/*  663 */         List<MenuElement> tList = new ArrayList<>();
/*  664 */         tList.add(new Button_Advantage_Title(Game.getCiv(iActiveCivID).haveAdvantageMaxLvl(i), Game.lang
/*  665 */               .get("Devastation") + "", Images.boxTitleBORDERWIDTH, 0, menuWidth - Images.boxTitleBORDERWIDTH * 2, tTitleH));
/*      */         
/*  667 */         for (int j = 0; j < ((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).Devastation.length; j++) {
/*  668 */           tList.add(new Button_Advantage2(startPosX + j * Button_Advantage2.getButtonWidth() + CFG.PADDING * 2 * j, tTitleH + CFG.PADDING, i, j, Game.lang
/*  669 */                 .get("Devastation"), (
/*  670 */                 (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).Devastation[j] > 0.0F) ? "+" : "") + CFG.getPrecision2(((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).Devastation[j] * 100.0F, 10) + "%", Images.devastation)
/*      */               {
/*  672 */                 public void actionElement() { InGame_CivilizationAdvantages.this.actionUnlock(getValue1(), getValue2(), getTextToDraw()); } });
/*      */         } 
/*  674 */         tList.add(new Empty_AdvantageBG(menuWidth - Images.boxTitleBORDERWIDTH, tTitleH, Images.boxTitleBORDERWIDTH, Button_Advantage2.getButtonHeight() + CFG.PADDING * 2));
/*  675 */         toSort.add(tList);
/*      */       }
/*  677 */       else if (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).GrowthRate != null) {
/*  678 */         List<MenuElement> tList = new ArrayList<>();
/*  679 */         tList.add(new Button_Advantage_Title(Game.getCiv(iActiveCivID).haveAdvantageMaxLvl(i), Game.lang
/*  680 */               .get("GrowthRate") + "", Images.boxTitleBORDERWIDTH, 0, menuWidth - Images.boxTitleBORDERWIDTH * 2, tTitleH));
/*      */         
/*  682 */         for (int j = 0; j < ((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).GrowthRate.length; j++) {
/*  683 */           tList.add(new Button_Advantage2(startPosX + j * Button_Advantage2.getButtonWidth() + CFG.PADDING * 2 * j, tTitleH + CFG.PADDING, i, j, Game.lang
/*  684 */                 .get("GrowthRate"), (
/*  685 */                 (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).GrowthRate[j] > 0.0F) ? "+" : "") + CFG.getPrecision2(((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).GrowthRate[j], 10) + "%", Images.populationGrowth)
/*      */               {
/*  687 */                 public void actionElement() { InGame_CivilizationAdvantages.this.actionUnlock(getValue1(), getValue2(), getTextToDraw()); } });
/*      */         } 
/*  689 */         tList.add(new Empty_AdvantageBG(menuWidth - Images.boxTitleBORDERWIDTH, tTitleH, Images.boxTitleBORDERWIDTH, Button_Advantage2.getButtonHeight() + CFG.PADDING * 2));
/*  690 */         toSort.add(tList);
/*      */       }
/*  692 */       else if (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).MonthlyIncome != null) {
/*  693 */         List<MenuElement> tList = new ArrayList<>();
/*  694 */         tList.add(new Button_Advantage_Title(Game.getCiv(iActiveCivID).haveAdvantageMaxLvl(i), Game.lang
/*  695 */               .get("MonthlyIncome") + "", Images.boxTitleBORDERWIDTH, 0, menuWidth - Images.boxTitleBORDERWIDTH * 2, tTitleH));
/*      */         
/*  697 */         for (int j = 0; j < ((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).MonthlyIncome.length; j++) {
/*  698 */           tList.add(new Button_Advantage2(startPosX + j * Button_Advantage2.getButtonWidth() + CFG.PADDING * 2 * j, tTitleH + CFG.PADDING, i, j, Game.lang
/*  699 */                 .get("MonthlyIncome"), (
/*  700 */                 (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).MonthlyIncome[j] > 0.0F) ? "+" : "") + CFG.getPrecision2(((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).MonthlyIncome[j], 100), Images.goldPositive)
/*      */               {
/*  702 */                 public void actionElement() { InGame_CivilizationAdvantages.this.actionUnlock(getValue1(), getValue2(), getTextToDraw()); } });
/*      */         } 
/*  704 */         tList.add(new Empty_AdvantageBG(menuWidth - Images.boxTitleBORDERWIDTH, tTitleH, Images.boxTitleBORDERWIDTH, Button_Advantage2.getButtonHeight() + CFG.PADDING * 2));
/*  705 */         toSort.add(tList);
/*      */       }
/*  707 */       else if (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).Gold != null) {
/*  708 */         List<MenuElement> tList = new ArrayList<>();
/*  709 */         tList.add(new Button_Advantage_Title(Game.getCiv(iActiveCivID).haveAdvantageMaxLvl(i), Game.lang
/*  710 */               .get("Gold") + "", Images.boxTitleBORDERWIDTH, 0, menuWidth - Images.boxTitleBORDERWIDTH * 2, tTitleH));
/*      */         
/*  712 */         for (int j = 0; j < ((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).Gold.length; j++) {
/*  713 */           tList.add(new Button_Advantage2(startPosX + j * Button_Advantage2.getButtonWidth() + CFG.PADDING * 2 * j, tTitleH + CFG.PADDING, i, j, Game.lang
/*  714 */                 .get("Gold"), (
/*  715 */                 (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).Gold[j] > 0.0F) ? "+" : "") + CFG.getPrecision2(((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).Gold[j], 100), Images.gold)
/*      */               {
/*  717 */                 public void actionElement() { InGame_CivilizationAdvantages.this.actionUnlock(getValue1(), getValue2(), getTextToDraw()); } });
/*      */         } 
/*  719 */         tList.add(new Empty_AdvantageBG(menuWidth - Images.boxTitleBORDERWIDTH, tTitleH, Images.boxTitleBORDERWIDTH, Button_Advantage2.getButtonHeight() + CFG.PADDING * 2));
/*  720 */         toSort.add(tList);
/*      */       }
/*  722 */       else if (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).MonthlyLegacy != null) {
/*  723 */         List<MenuElement> tList = new ArrayList<>();
/*  724 */         tList.add(new Button_Advantage_Title(Game.getCiv(iActiveCivID).haveAdvantageMaxLvl(i), Game.lang
/*  725 */               .get("MonthlyLegacy") + "", Images.boxTitleBORDERWIDTH, 0, menuWidth - Images.boxTitleBORDERWIDTH * 2, tTitleH));
/*      */         
/*  727 */         for (int j = 0; j < ((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).MonthlyLegacy.length; j++) {
/*  728 */           tList.add(new Button_Advantage2(startPosX + j * Button_Advantage2.getButtonWidth() + CFG.PADDING * 2 * j, tTitleH + CFG.PADDING, i, j, Game.lang
/*  729 */                 .get("MonthlyLegacy"), (
/*  730 */                 (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).MonthlyLegacy[j] > 0.0F) ? "+" : "") + CFG.getPrecision2(((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).MonthlyLegacy[j], 100), Images.legacy)
/*      */               {
/*  732 */                 public void actionElement() { InGame_CivilizationAdvantages.this.actionUnlock(getValue1(), getValue2(), getTextToDraw()); } });
/*      */         } 
/*  734 */         tList.add(new Empty_AdvantageBG(menuWidth - Images.boxTitleBORDERWIDTH, tTitleH, Images.boxTitleBORDERWIDTH, Button_Advantage2.getButtonHeight() + CFG.PADDING * 2));
/*  735 */         toSort.add(tList);
/*      */       }
/*  737 */       else if (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).IncomeProduction != null) {
/*  738 */         List<MenuElement> tList = new ArrayList<>();
/*  739 */         tList.add(new Button_Advantage_Title(Game.getCiv(iActiveCivID).haveAdvantageMaxLvl(i), Game.lang
/*  740 */               .get("IncomeProduction") + "", Images.boxTitleBORDERWIDTH, 0, menuWidth - Images.boxTitleBORDERWIDTH * 2, tTitleH));
/*      */         
/*  742 */         for (int j = 0; j < ((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).IncomeProduction.length; j++) {
/*  743 */           tList.add(new Button_Advantage2(startPosX + j * Button_Advantage2.getButtonWidth() + CFG.PADDING * 2 * j, tTitleH + CFG.PADDING, i, j, Game.lang
/*  744 */                 .get("IncomeProduction"), (
/*  745 */                 (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).IncomeProduction[j] > 0.0F) ? "+" : "") + CFG.getPrecision2(((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).IncomeProduction[j], 10) + "%", Images.goods)
/*      */               {
/*  747 */                 public void actionElement() { InGame_CivilizationAdvantages.this.actionUnlock(getValue1(), getValue2(), getTextToDraw()); } });
/*      */         } 
/*  749 */         tList.add(new Empty_AdvantageBG(menuWidth - Images.boxTitleBORDERWIDTH, tTitleH, Images.boxTitleBORDERWIDTH, Button_Advantage2.getButtonHeight() + CFG.PADDING * 2));
/*  750 */         toSort.add(tList);
/*      */       }
/*  752 */       else if (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).ProductionEfficiency != null) {
/*  753 */         List<MenuElement> tList = new ArrayList<>();
/*  754 */         tList.add(new Button_Advantage_Title(Game.getCiv(iActiveCivID).haveAdvantageMaxLvl(i), Game.lang
/*  755 */               .get("ProductionEfficiency") + "", Images.boxTitleBORDERWIDTH, 0, menuWidth - Images.boxTitleBORDERWIDTH * 2, tTitleH));
/*      */         
/*  757 */         for (int j = 0; j < ((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).ProductionEfficiency.length; j++) {
/*  758 */           tList.add(new Button_Advantage2(startPosX + j * Button_Advantage2.getButtonWidth() + CFG.PADDING * 2 * j, tTitleH + CFG.PADDING, i, j, Game.lang
/*  759 */                 .get("ProductionEfficiency"), (
/*  760 */                 (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).ProductionEfficiency[j] > 0.0F) ? "+" : "") + CFG.getPrecision2(((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).ProductionEfficiency[j], 10) + "%", Images.goods)
/*      */               {
/*  762 */                 public void actionElement() { InGame_CivilizationAdvantages.this.actionUnlock(getValue1(), getValue2(), getTextToDraw()); } });
/*      */         } 
/*  764 */         tList.add(new Empty_AdvantageBG(menuWidth - Images.boxTitleBORDERWIDTH, tTitleH, Images.boxTitleBORDERWIDTH, Button_Advantage2.getButtonHeight() + CFG.PADDING * 2));
/*  765 */         toSort.add(tList);
/*      */       }
/*  767 */       else if (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).InvestInEconomyCost != null) {
/*  768 */         List<MenuElement> tList = new ArrayList<>();
/*  769 */         tList.add(new Button_Advantage_Title(Game.getCiv(iActiveCivID).haveAdvantageMaxLvl(i), Game.lang
/*  770 */               .get("InvestInEconomyCost") + "", Images.boxTitleBORDERWIDTH, 0, menuWidth - Images.boxTitleBORDERWIDTH * 2, tTitleH));
/*      */         
/*  772 */         for (int j = 0; j < ((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).InvestInEconomyCost.length; j++) {
/*  773 */           tList.add(new Button_Advantage2(startPosX + j * Button_Advantage2.getButtonWidth() + CFG.PADDING * 2 * j, tTitleH + CFG.PADDING, i, j, Game.lang
/*  774 */                 .get("InvestInEconomyCost"), (
/*  775 */                 (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).InvestInEconomyCost[j] > 0.0F) ? "+" : "") + CFG.getPrecision2(((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).InvestInEconomyCost[j] * 100.0F, 10) + "%", Game_Calendar.IMG_ECONOMY_UP)
/*      */               {
/*  777 */                 public void actionElement() { InGame_CivilizationAdvantages.this.actionUnlock(getValue1(), getValue2(), getTextToDraw()); } });
/*      */         } 
/*  779 */         tList.add(new Empty_AdvantageBG(menuWidth - Images.boxTitleBORDERWIDTH, tTitleH, Images.boxTitleBORDERWIDTH, Button_Advantage2.getButtonHeight() + CFG.PADDING * 2));
/*  780 */         toSort.add(tList);
/*      */       }
/*  782 */       else if (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).IncreaseManpowerCost != null) {
/*  783 */         List<MenuElement> tList = new ArrayList<>();
/*  784 */         tList.add(new Button_Advantage_Title(Game.getCiv(iActiveCivID).haveAdvantageMaxLvl(i), Game.lang
/*  785 */               .get("IncreaseManpowerCost") + "", Images.boxTitleBORDERWIDTH, 0, menuWidth - Images.boxTitleBORDERWIDTH * 2, tTitleH));
/*      */         
/*  787 */         for (int j = 0; j < ((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).IncreaseManpowerCost.length; j++) {
/*  788 */           tList.add(new Button_Advantage2(startPosX + j * Button_Advantage2.getButtonWidth() + CFG.PADDING * 2 * j, tTitleH + CFG.PADDING, i, j, Game.lang
/*  789 */                 .get("IncreaseManpowerCost"), (
/*  790 */                 (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).IncreaseManpowerCost[j] > 0.0F) ? "+" : "") + CFG.getPrecision2(((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).IncreaseManpowerCost[j], 10) + "%", Game_Calendar.IMG_MANPOWER_UP)
/*      */               {
/*  792 */                 public void actionElement() { InGame_CivilizationAdvantages.this.actionUnlock(getValue1(), getValue2(), getTextToDraw()); } });
/*      */         } 
/*  794 */         tList.add(new Empty_AdvantageBG(menuWidth - Images.boxTitleBORDERWIDTH, tTitleH, Images.boxTitleBORDERWIDTH, Button_Advantage2.getButtonHeight() + CFG.PADDING * 2));
/*  795 */         toSort.add(tList);
/*      */       }
/*  797 */       else if (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).IncreaseTaxEfficiencyCost != null) {
/*  798 */         List<MenuElement> tList = new ArrayList<>();
/*  799 */         tList.add(new Button_Advantage_Title(Game.getCiv(iActiveCivID).haveAdvantageMaxLvl(i), Game.lang
/*  800 */               .get("IncreaseTaxEfficiencyCost") + "", Images.boxTitleBORDERWIDTH, 0, menuWidth - Images.boxTitleBORDERWIDTH * 2, tTitleH));
/*      */         
/*  802 */         for (int j = 0; j < ((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).IncreaseTaxEfficiencyCost.length; j++) {
/*  803 */           tList.add(new Button_Advantage2(startPosX + j * Button_Advantage2.getButtonWidth() + CFG.PADDING * 2 * j, tTitleH + CFG.PADDING, i, j, Game.lang
/*  804 */                 .get("IncreaseTaxEfficiencyCost"), (
/*  805 */                 (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).IncreaseTaxEfficiencyCost[j] > 0.0F) ? "+" : "") + CFG.getPrecision2(((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).IncreaseTaxEfficiencyCost[j] * 100.0F, 10) + "%", Images.taxUp)
/*      */               {
/*  807 */                 public void actionElement() { InGame_CivilizationAdvantages.this.actionUnlock(getValue1(), getValue2(), getTextToDraw()); } });
/*      */         } 
/*  809 */         tList.add(new Empty_AdvantageBG(menuWidth - Images.boxTitleBORDERWIDTH, tTitleH, Images.boxTitleBORDERWIDTH, Button_Advantage2.getButtonHeight() + CFG.PADDING * 2));
/*  810 */         toSort.add(tList);
/*      */       }
/*  812 */       else if (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).IncreaseGrowthRateCost != null) {
/*  813 */         List<MenuElement> tList = new ArrayList<>();
/*  814 */         tList.add(new Button_Advantage_Title(Game.getCiv(iActiveCivID).haveAdvantageMaxLvl(i), Game.lang
/*  815 */               .get("IncreaseGrowthRateCost") + "", Images.boxTitleBORDERWIDTH, 0, menuWidth - Images.boxTitleBORDERWIDTH * 2, tTitleH));
/*      */         
/*  817 */         for (int j = 0; j < ((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).IncreaseGrowthRateCost.length; j++) {
/*  818 */           tList.add(new Button_Advantage2(startPosX + j * Button_Advantage2.getButtonWidth() + CFG.PADDING * 2 * j, tTitleH + CFG.PADDING, i, j, Game.lang
/*  819 */                 .get("IncreaseGrowthRateCost"), (
/*  820 */                 (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).IncreaseGrowthRateCost[j] > 0.0F) ? "+" : "") + CFG.getPrecision2(((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).IncreaseGrowthRateCost[j] * 100.0F, 10) + "%", Images.populationUp)
/*      */               {
/*  822 */                 public void actionElement() { InGame_CivilizationAdvantages.this.actionUnlock(getValue1(), getValue2(), getTextToDraw()); } });
/*      */         } 
/*  824 */         tList.add(new Empty_AdvantageBG(menuWidth - Images.boxTitleBORDERWIDTH, tTitleH, Images.boxTitleBORDERWIDTH, Button_Advantage2.getButtonHeight() + CFG.PADDING * 2));
/*  825 */         toSort.add(tList);
/*      */       }
/*  827 */       else if (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).DevelopInfrastructureCost != null) {
/*  828 */         List<MenuElement> tList = new ArrayList<>();
/*  829 */         tList.add(new Button_Advantage_Title(Game.getCiv(iActiveCivID).haveAdvantageMaxLvl(i), Game.lang
/*  830 */               .get("DevelopInfrastructureCost") + "", Images.boxTitleBORDERWIDTH, 0, menuWidth - Images.boxTitleBORDERWIDTH * 2, tTitleH));
/*      */         
/*  832 */         for (int j = 0; j < ((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).DevelopInfrastructureCost.length; j++) {
/*  833 */           tList.add(new Button_Advantage2(startPosX + j * Button_Advantage2.getButtonWidth() + CFG.PADDING * 2 * j, tTitleH + CFG.PADDING, i, j, Game.lang
/*  834 */                 .get("DevelopInfrastructureCost"), (
/*  835 */                 (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).DevelopInfrastructureCost[j] > 0.0F) ? "+" : "") + CFG.getPrecision2(((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).DevelopInfrastructureCost[j] * 100.0F, 10) + "%", Images.infrastructureUp)
/*      */               {
/*  837 */                 public void actionElement() { InGame_CivilizationAdvantages.this.actionUnlock(getValue1(), getValue2(), getTextToDraw()); } });
/*      */         } 
/*  839 */         tList.add(new Empty_AdvantageBG(menuWidth - Images.boxTitleBORDERWIDTH, tTitleH, Images.boxTitleBORDERWIDTH, Button_Advantage2.getButtonHeight() + CFG.PADDING * 2));
/*  840 */         toSort.add(tList);
/*      */       }
/*  842 */       else if (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).GeneralAttack != null) {
/*  843 */         List<MenuElement> tList = new ArrayList<>();
/*  844 */         tList.add(new Button_Advantage_Title(Game.getCiv(iActiveCivID).haveAdvantageMaxLvl(i), Game.lang
/*  845 */               .get("GeneralsAttack") + "", Images.boxTitleBORDERWIDTH, 0, menuWidth - Images.boxTitleBORDERWIDTH * 2, tTitleH));
/*      */         
/*  847 */         for (int j = 0; j < ((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).GeneralAttack.length; j++) {
/*  848 */           tList.add(new Button_Advantage2(startPosX + j * Button_Advantage2.getButtonWidth() + CFG.PADDING * 2 * j, tTitleH + CFG.PADDING, i, j, Game.lang
/*  849 */                 .get("GeneralsAttack"), (
/*  850 */                 (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).GeneralAttack[j] > 0) ? "+" : "") + CFG.getPrecision2(((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).GeneralAttack[j], 1), Images.attack)
/*      */               {
/*  852 */                 public void actionElement() { InGame_CivilizationAdvantages.this.actionUnlock(getValue1(), getValue2(), getTextToDraw()); } });
/*      */         } 
/*  854 */         tList.add(new Empty_AdvantageBG(menuWidth - Images.boxTitleBORDERWIDTH, tTitleH, Images.boxTitleBORDERWIDTH, Button_Advantage2.getButtonHeight() + CFG.PADDING * 2));
/*  855 */         toSort.add(tList);
/*      */       }
/*  857 */       else if (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).GeneralDefense != null) {
/*  858 */         List<MenuElement> tList = new ArrayList<>();
/*  859 */         tList.add(new Button_Advantage_Title(Game.getCiv(iActiveCivID).haveAdvantageMaxLvl(i), Game.lang
/*  860 */               .get("GeneralsDefense") + "", Images.boxTitleBORDERWIDTH, 0, menuWidth - Images.boxTitleBORDERWIDTH * 2, tTitleH));
/*      */         
/*  862 */         for (int j = 0; j < ((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).GeneralDefense.length; j++) {
/*  863 */           tList.add(new Button_Advantage2(startPosX + j * Button_Advantage2.getButtonWidth() + CFG.PADDING * 2 * j, tTitleH + CFG.PADDING, i, j, Game.lang
/*  864 */                 .get("GeneralsDefense"), (
/*  865 */                 (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).GeneralDefense[j] > 0) ? "+" : "") + CFG.getPrecision2(((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).GeneralDefense[j], 1), Images.defense)
/*      */               {
/*  867 */                 public void actionElement() { InGame_CivilizationAdvantages.this.actionUnlock(getValue1(), getValue2(), getTextToDraw()); } });
/*      */         } 
/*  869 */         tList.add(new Empty_AdvantageBG(menuWidth - Images.boxTitleBORDERWIDTH, tTitleH, Images.boxTitleBORDERWIDTH, Button_Advantage2.getButtonHeight() + CFG.PADDING * 2));
/*  870 */         toSort.add(tList);
/*      */       }
/*  872 */       else if (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).UnitsAttack != null) {
/*  873 */         List<MenuElement> tList = new ArrayList<>();
/*  874 */         tList.add(new Button_Advantage_Title(Game.getCiv(iActiveCivID).haveAdvantageMaxLvl(i), Game.lang
/*  875 */               .get("UnitsAttack") + "", Images.boxTitleBORDERWIDTH, 0, menuWidth - Images.boxTitleBORDERWIDTH * 2, tTitleH));
/*      */         
/*  877 */         for (int j = 0; j < ((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).UnitsAttack.length; j++) {
/*  878 */           tList.add(new Button_Advantage2(startPosX + j * Button_Advantage2.getButtonWidth() + CFG.PADDING * 2 * j, tTitleH + CFG.PADDING, i, j, Game.lang
/*  879 */                 .get("UnitsAttack"), (
/*  880 */                 (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).UnitsAttack[j] > 0) ? "+" : "") + CFG.getPrecision2(((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).UnitsAttack[j], 1), Images.attack)
/*      */               {
/*  882 */                 public void actionElement() { InGame_CivilizationAdvantages.this.actionUnlock(getValue1(), getValue2(), getTextToDraw()); } });
/*      */         } 
/*  884 */         tList.add(new Empty_AdvantageBG(menuWidth - Images.boxTitleBORDERWIDTH, tTitleH, Images.boxTitleBORDERWIDTH, Button_Advantage2.getButtonHeight() + CFG.PADDING * 2));
/*  885 */         toSort.add(tList);
/*      */       }
/*  887 */       else if (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).UnitsDefense != null) {
/*  888 */         List<MenuElement> tList = new ArrayList<>();
/*  889 */         tList.add(new Button_Advantage_Title(Game.getCiv(iActiveCivID).haveAdvantageMaxLvl(i), Game.lang
/*  890 */               .get("UnitsDefense") + "", Images.boxTitleBORDERWIDTH, 0, menuWidth - Images.boxTitleBORDERWIDTH * 2, tTitleH));
/*      */         
/*  892 */         for (int j = 0; j < ((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).UnitsDefense.length; j++) {
/*  893 */           tList.add(new Button_Advantage2(startPosX + j * Button_Advantage2.getButtonWidth() + CFG.PADDING * 2 * j, tTitleH + CFG.PADDING, i, j, Game.lang
/*  894 */                 .get("UnitsDefense"), (
/*  895 */                 (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).UnitsDefense[j] > 0) ? "+" : "") + CFG.getPrecision2(((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).UnitsDefense[j], 1), Images.defense)
/*      */               {
/*  897 */                 public void actionElement() { InGame_CivilizationAdvantages.this.actionUnlock(getValue1(), getValue2(), getTextToDraw()); } });
/*      */         } 
/*  899 */         tList.add(new Empty_AdvantageBG(menuWidth - Images.boxTitleBORDERWIDTH, tTitleH, Images.boxTitleBORDERWIDTH, Button_Advantage2.getButtonHeight() + CFG.PADDING * 2));
/*  900 */         toSort.add(tList);
/*      */       }
/*  902 */       else if (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).MaxMorale != null) {
/*  903 */         List<MenuElement> tList = new ArrayList<>();
/*  904 */         tList.add(new Button_Advantage_Title(Game.getCiv(iActiveCivID).haveAdvantageMaxLvl(i), Game.lang
/*  905 */               .get("MaxMorale") + "", Images.boxTitleBORDERWIDTH, 0, menuWidth - Images.boxTitleBORDERWIDTH * 2, tTitleH));
/*      */         
/*  907 */         for (int j = 0; j < ((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).MaxMorale.length; j++) {
/*  908 */           tList.add(new Button_Advantage2(startPosX + j * Button_Advantage2.getButtonWidth() + CFG.PADDING * 2 * j, tTitleH + CFG.PADDING, i, j, Game.lang
/*  909 */                 .get("MaxMorale"), (
/*  910 */                 (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).MaxMorale[j] > 0.0F) ? "+" : "") + CFG.getPrecision2(((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).MaxMorale[j] * 100.0F, 10) + "%", Images.morale)
/*      */               {
/*  912 */                 public void actionElement() { InGame_CivilizationAdvantages.this.actionUnlock(getValue1(), getValue2(), getTextToDraw()); } });
/*      */         } 
/*  914 */         tList.add(new Empty_AdvantageBG(menuWidth - Images.boxTitleBORDERWIDTH, tTitleH, Images.boxTitleBORDERWIDTH, Button_Advantage2.getButtonHeight() + CFG.PADDING * 2));
/*  915 */         toSort.add(tList);
/*      */       }
/*  917 */       else if (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).ArmyMovementSpeed != null) {
/*  918 */         List<MenuElement> tList = new ArrayList<>();
/*  919 */         tList.add(new Button_Advantage_Title(Game.getCiv(iActiveCivID).haveAdvantageMaxLvl(i), Game.lang
/*  920 */               .get("ArmyMovementSpeed") + "", Images.boxTitleBORDERWIDTH, 0, menuWidth - Images.boxTitleBORDERWIDTH * 2, tTitleH));
/*      */         
/*  922 */         for (int j = 0; j < ((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).ArmyMovementSpeed.length; j++) {
/*  923 */           tList.add(new Button_Advantage2(startPosX + j * Button_Advantage2.getButtonWidth() + CFG.PADDING * 2 * j, tTitleH + CFG.PADDING, i, j, Game.lang
/*  924 */                 .get("ArmyMovementSpeed"), (
/*  925 */                 (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).ArmyMovementSpeed[j] > 0.0F) ? "+" : "") + CFG.getPrecision2(((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).ArmyMovementSpeed[j], 10) + "%", Images.movementSpeed)
/*      */               {
/*  927 */                 public void actionElement() { InGame_CivilizationAdvantages.this.actionUnlock(getValue1(), getValue2(), getTextToDraw()); } });
/*      */         } 
/*  929 */         tList.add(new Empty_AdvantageBG(menuWidth - Images.boxTitleBORDERWIDTH, tTitleH, Images.boxTitleBORDERWIDTH, Button_Advantage2.getButtonHeight() + CFG.PADDING * 2));
/*  930 */         toSort.add(tList);
/*      */       }
/*  932 */       else if (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).SiegeEffectiveness != null) {
/*  933 */         List<MenuElement> tList = new ArrayList<>();
/*  934 */         tList.add(new Button_Advantage_Title(Game.getCiv(iActiveCivID).haveAdvantageMaxLvl(i), Game.lang
/*  935 */               .get("SiegeEffectiveness") + "", Images.boxTitleBORDERWIDTH, 0, menuWidth - Images.boxTitleBORDERWIDTH * 2, tTitleH));
/*      */         
/*  937 */         for (int j = 0; j < ((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).SiegeEffectiveness.length; j++) {
/*  938 */           tList.add(new Button_Advantage2(startPosX + j * Button_Advantage2.getButtonWidth() + CFG.PADDING * 2 * j, tTitleH + CFG.PADDING, i, j, Game.lang
/*  939 */                 .get("SiegeEffectiveness"), (
/*  940 */                 (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).SiegeEffectiveness[j] > 0.0F) ? "+" : "") + CFG.getPrecision2(((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).SiegeEffectiveness[j] * 100.0F, 10) + "%", Images.siege)
/*      */               {
/*  942 */                 public void actionElement() { InGame_CivilizationAdvantages.this.actionUnlock(getValue1(), getValue2(), getTextToDraw()); } });
/*      */         } 
/*  944 */         tList.add(new Empty_AdvantageBG(menuWidth - Images.boxTitleBORDERWIDTH, tTitleH, Images.boxTitleBORDERWIDTH, Button_Advantage2.getButtonHeight() + CFG.PADDING * 2));
/*  945 */         toSort.add(tList);
/*      */       }
/*  947 */       else if (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).ImproveRelationsModifier != null) {
/*  948 */         List<MenuElement> tList = new ArrayList<>();
/*  949 */         tList.add(new Button_Advantage_Title(Game.getCiv(iActiveCivID).haveAdvantageMaxLvl(i), Game.lang
/*  950 */               .get("ImproveRelationsModifier") + "", Images.boxTitleBORDERWIDTH, 0, menuWidth - Images.boxTitleBORDERWIDTH * 2, tTitleH));
/*      */         
/*  952 */         for (int j = 0; j < ((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).ImproveRelationsModifier.length; j++) {
/*  953 */           tList.add(new Button_Advantage2(startPosX + j * Button_Advantage2.getButtonWidth() + CFG.PADDING * 2 * j, tTitleH + CFG.PADDING, i, j, Game.lang
/*  954 */                 .get("ImproveRelationsModifier"), (
/*  955 */                 (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).ImproveRelationsModifier[j] > 0.0F) ? "+" : "") + CFG.getPrecision2(((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).ImproveRelationsModifier[j], 10) + "%", Images.relations)
/*      */               {
/*  957 */                 public void actionElement() { InGame_CivilizationAdvantages.this.actionUnlock(getValue1(), getValue2(), getTextToDraw()); } });
/*      */         } 
/*  959 */         tList.add(new Empty_AdvantageBG(menuWidth - Images.boxTitleBORDERWIDTH, tTitleH, Images.boxTitleBORDERWIDTH, Button_Advantage2.getButtonHeight() + CFG.PADDING * 2));
/*  960 */         toSort.add(tList);
/*      */       }
/*  962 */       else if (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).IncomeFromVassals != null) {
/*  963 */         List<MenuElement> tList = new ArrayList<>();
/*  964 */         tList.add(new Button_Advantage_Title(Game.getCiv(iActiveCivID).haveAdvantageMaxLvl(i), Game.lang
/*  965 */               .get("IncomeFromVassals") + "", Images.boxTitleBORDERWIDTH, 0, menuWidth - Images.boxTitleBORDERWIDTH * 2, tTitleH));
/*      */         
/*  967 */         for (int j = 0; j < ((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).IncomeFromVassals.length; j++) {
/*  968 */           tList.add(new Button_Advantage2(startPosX + j * Button_Advantage2.getButtonWidth() + CFG.PADDING * 2 * j, tTitleH + CFG.PADDING, i, j, Game.lang
/*  969 */                 .get("IncomeFromVassals"), (
/*  970 */                 (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).IncomeFromVassals[j] > 0.0F) ? "+" : "") + CFG.getPrecision2(((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).IncomeFromVassals[j] * 100.0F, 10) + "%", Images.vassal)
/*      */               {
/*  972 */                 public void actionElement() { InGame_CivilizationAdvantages.this.actionUnlock(getValue1(), getValue2(), getTextToDraw()); } });
/*      */         } 
/*  974 */         tList.add(new Empty_AdvantageBG(menuWidth - Images.boxTitleBORDERWIDTH, tTitleH, Images.boxTitleBORDERWIDTH, Button_Advantage2.getButtonHeight() + CFG.PADDING * 2));
/*  975 */         toSort.add(tList);
/*      */       }
/*  977 */       else if (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).LoanInterest != null) {
/*  978 */         List<MenuElement> tList = new ArrayList<>();
/*  979 */         tList.add(new Button_Advantage_Title(Game.getCiv(iActiveCivID).haveAdvantageMaxLvl(i), Game.lang
/*  980 */               .get("LoanInterest") + "", Images.boxTitleBORDERWIDTH, 0, menuWidth - Images.boxTitleBORDERWIDTH * 2, tTitleH));
/*      */         
/*  982 */         for (int j = 0; j < ((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).LoanInterest.length; j++) {
/*  983 */           tList.add(new Button_Advantage2(startPosX + j * Button_Advantage2.getButtonWidth() + CFG.PADDING * 2 * j, tTitleH + CFG.PADDING, i, j, Game.lang
/*  984 */                 .get("LoanInterest"), (
/*  985 */                 (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).LoanInterest[j] > 0.0F) ? "+" : "") + CFG.getPrecision2(((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).LoanInterest[j], 10) + "%", Images.loan)
/*      */               {
/*  987 */                 public void actionElement() { InGame_CivilizationAdvantages.this.actionUnlock(getValue1(), getValue2(), getTextToDraw()); } });
/*      */         } 
/*  989 */         tList.add(new Empty_AdvantageBG(menuWidth - Images.boxTitleBORDERWIDTH, tTitleH, Images.boxTitleBORDERWIDTH, Button_Advantage2.getButtonHeight() + CFG.PADDING * 2));
/*  990 */         toSort.add(tList);
/*      */       }
/*  992 */       else if (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).DiplomacyPoints != null) {
/*  993 */         List<MenuElement> tList = new ArrayList<>();
/*  994 */         tList.add(new Button_Advantage_Title(Game.getCiv(iActiveCivID).haveAdvantageMaxLvl(i), Game.lang
/*  995 */               .get("DiplomacyPoints") + "", Images.boxTitleBORDERWIDTH, 0, menuWidth - Images.boxTitleBORDERWIDTH * 2, tTitleH));
/*      */         
/*  997 */         for (int j = 0; j < ((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).DiplomacyPoints.length; j++) {
/*  998 */           tList.add(new Button_Advantage2(startPosX + j * Button_Advantage2.getButtonWidth() + CFG.PADDING * 2 * j, tTitleH + CFG.PADDING, i, j, Game.lang
/*  999 */                 .get("DiplomacyPoints"), (
/* 1000 */                 (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).DiplomacyPoints[j] > 0.0F) ? "+" : "") + CFG.getPrecision2(((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).DiplomacyPoints[j] * 100.0F, 10) + "%", Images.diplomacy)
/*      */               {
/* 1002 */                 public void actionElement() { InGame_CivilizationAdvantages.this.actionUnlock(getValue1(), getValue2(), getTextToDraw()); } });
/*      */         } 
/* 1004 */         tList.add(new Empty_AdvantageBG(menuWidth - Images.boxTitleBORDERWIDTH, tTitleH, Images.boxTitleBORDERWIDTH, Button_Advantage2.getButtonHeight() + CFG.PADDING * 2));
/* 1005 */         toSort.add(tList);
/*      */       }
/* 1007 */       else if (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).RecruitmentTime != null) {
/* 1008 */         List<MenuElement> tList = new ArrayList<>();
/* 1009 */         tList.add(new Button_Advantage_Title(Game.getCiv(iActiveCivID).haveAdvantageMaxLvl(i), Game.lang
/* 1010 */               .get("RecruitmentTime") + "", Images.boxTitleBORDERWIDTH, 0, menuWidth - Images.boxTitleBORDERWIDTH * 2, tTitleH));
/*      */         
/* 1012 */         for (int j = 0; j < ((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).RecruitmentTime.length; j++) {
/* 1013 */           tList.add(new Button_Advantage2(startPosX + j * Button_Advantage2.getButtonWidth() + CFG.PADDING * 2 * j, tTitleH + CFG.PADDING, i, j, Game.lang
/* 1014 */                 .get("RecruitmentTime"), (
/* 1015 */                 (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).RecruitmentTime[j] > 0.0F) ? "+" : "") + CFG.getPrecision2(((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).RecruitmentTime[j], 10) + "%", Game_Calendar.IMG_MANPOWER_TIME)
/*      */               {
/* 1017 */                 public void actionElement() { InGame_CivilizationAdvantages.this.actionUnlock(getValue1(), getValue2(), getTextToDraw()); } });
/*      */         } 
/* 1019 */         tList.add(new Empty_AdvantageBG(menuWidth - Images.boxTitleBORDERWIDTH, tTitleH, Images.boxTitleBORDERWIDTH, Button_Advantage2.getButtonHeight() + CFG.PADDING * 2));
/* 1020 */         toSort.add(tList);
/*      */       }
/* 1022 */       else if (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).RecruitArmyCost != null) {
/* 1023 */         List<MenuElement> tList = new ArrayList<>();
/* 1024 */         tList.add(new Button_Advantage_Title(Game.getCiv(iActiveCivID).haveAdvantageMaxLvl(i), Game.lang
/* 1025 */               .get("ArmyRecruitmentCost") + "", Images.boxTitleBORDERWIDTH, 0, menuWidth - Images.boxTitleBORDERWIDTH * 2, tTitleH));
/*      */         
/* 1027 */         for (int j = 0; j < ((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).RecruitArmyCost.length; j++) {
/* 1028 */           tList.add(new Button_Advantage2(startPosX + j * Button_Advantage2.getButtonWidth() + CFG.PADDING * 2 * j, tTitleH + CFG.PADDING, i, j, Game.lang
/* 1029 */                 .get("ArmyRecruitmentCost"), (
/* 1030 */                 (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).RecruitArmyCost[j] > 0.0F) ? "+" : "") + CFG.getPrecision2(((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).RecruitArmyCost[j], 10) + "%", Images.gold)
/*      */               {
/* 1032 */                 public void actionElement() { InGame_CivilizationAdvantages.this.actionUnlock(getValue1(), getValue2(), getTextToDraw()); } });
/*      */         } 
/* 1034 */         tList.add(new Empty_AdvantageBG(menuWidth - Images.boxTitleBORDERWIDTH, tTitleH, Images.boxTitleBORDERWIDTH, Button_Advantage2.getButtonHeight() + CFG.PADDING * 2));
/* 1035 */         toSort.add(tList);
/*      */       }
/* 1037 */       else if (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).RecruitArmyFirstLineCost != null) {
/* 1038 */         List<MenuElement> tList = new ArrayList<>();
/* 1039 */         tList.add(new Button_Advantage_Title(Game.getCiv(iActiveCivID).haveAdvantageMaxLvl(i), Game.lang
/* 1040 */               .get("FirstLineArmyRecruitmentCost") + "", Images.boxTitleBORDERWIDTH, 0, menuWidth - Images.boxTitleBORDERWIDTH * 2, tTitleH));
/*      */         
/* 1042 */         for (int j = 0; j < ((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).RecruitArmyFirstLineCost.length; j++) {
/* 1043 */           tList.add(new Button_Advantage2(startPosX + j * Button_Advantage2.getButtonWidth() + CFG.PADDING * 2 * j, tTitleH + CFG.PADDING, i, j, Game.lang
/* 1044 */                 .get("FirstLineArmyRecruitmentCost"), (
/* 1045 */                 (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).RecruitArmyFirstLineCost[j] > 0.0F) ? "+" : "") + CFG.getPrecision2(((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).RecruitArmyFirstLineCost[j], 10) + "%", Images.gold)
/*      */               {
/* 1047 */                 public void actionElement() { InGame_CivilizationAdvantages.this.actionUnlock(getValue1(), getValue2(), getTextToDraw()); } });
/*      */         } 
/* 1049 */         tList.add(new Empty_AdvantageBG(menuWidth - Images.boxTitleBORDERWIDTH, tTitleH, Images.boxTitleBORDERWIDTH, Button_Advantage2.getButtonHeight() + CFG.PADDING * 2));
/* 1050 */         toSort.add(tList);
/*      */       }
/* 1052 */       else if (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).RecruitArmySecondLineCost != null) {
/* 1053 */         List<MenuElement> tList = new ArrayList<>();
/* 1054 */         tList.add(new Button_Advantage_Title(Game.getCiv(iActiveCivID).haveAdvantageMaxLvl(i), Game.lang
/* 1055 */               .get("SecondLineArmyRecruitmentCost") + "", Images.boxTitleBORDERWIDTH, 0, menuWidth - Images.boxTitleBORDERWIDTH * 2, tTitleH));
/*      */         
/* 1057 */         for (int j = 0; j < ((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).RecruitArmySecondLineCost.length; j++) {
/* 1058 */           tList.add(new Button_Advantage2(startPosX + j * Button_Advantage2.getButtonWidth() + CFG.PADDING * 2 * j, tTitleH + CFG.PADDING, i, j, Game.lang
/* 1059 */                 .get("SecondLineArmyRecruitmentCost"), (
/* 1060 */                 (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).RecruitArmySecondLineCost[j] > 0.0F) ? "+" : "") + CFG.getPrecision2(((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).RecruitArmySecondLineCost[j], 10) + "%", Images.gold)
/*      */               {
/* 1062 */                 public void actionElement() { InGame_CivilizationAdvantages.this.actionUnlock(getValue1(), getValue2(), getTextToDraw()); } });
/*      */         } 
/* 1064 */         tList.add(new Empty_AdvantageBG(menuWidth - Images.boxTitleBORDERWIDTH, tTitleH, Images.boxTitleBORDERWIDTH, Button_Advantage2.getButtonHeight() + CFG.PADDING * 2));
/* 1065 */         toSort.add(tList);
/*      */       }
/* 1067 */       else if (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).ArmyMaintenance != null) {
/* 1068 */         List<MenuElement> tList = new ArrayList<>();
/* 1069 */         tList.add(new Button_Advantage_Title(Game.getCiv(iActiveCivID).haveAdvantageMaxLvl(i), Game.lang
/* 1070 */               .get("ArmyMaintenance") + "", Images.boxTitleBORDERWIDTH, 0, menuWidth - Images.boxTitleBORDERWIDTH * 2, tTitleH));
/*      */         
/* 1072 */         for (int j = 0; j < ((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).ArmyMaintenance.length; j++) {
/* 1073 */           tList.add(new Button_Advantage2(startPosX + j * Button_Advantage2.getButtonWidth() + CFG.PADDING * 2 * j, tTitleH + CFG.PADDING, i, j, Game.lang
/* 1074 */                 .get("ArmyMaintenance"), (
/* 1075 */                 (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).ArmyMaintenance[j] > 0.0F) ? "+" : "") + CFG.getPrecision2(((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).ArmyMaintenance[j], 10) + "%", Images.armyMaintenance)
/*      */               {
/* 1077 */                 public void actionElement() { InGame_CivilizationAdvantages.this.actionUnlock(getValue1(), getValue2(), getTextToDraw()); } });
/*      */         } 
/* 1079 */         tList.add(new Empty_AdvantageBG(menuWidth - Images.boxTitleBORDERWIDTH, tTitleH, Images.boxTitleBORDERWIDTH, Button_Advantage2.getButtonHeight() + CFG.PADDING * 2));
/* 1080 */         toSort.add(tList);
/*      */       }
/* 1082 */       else if (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).CoreCost != null) {
/* 1083 */         List<MenuElement> tList = new ArrayList<>();
/* 1084 */         tList.add(new Button_Advantage_Title(Game.getCiv(iActiveCivID).haveAdvantageMaxLvl(i), Game.lang
/* 1085 */               .get("CoreConstruction") + "", Images.boxTitleBORDERWIDTH, 0, menuWidth - Images.boxTitleBORDERWIDTH * 2, tTitleH));
/*      */         
/* 1087 */         for (int j = 0; j < ((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).CoreCost.length; j++) {
/* 1088 */           tList.add(new Button_Advantage2(startPosX + j * Button_Advantage2.getButtonWidth() + CFG.PADDING * 2 * j, tTitleH + CFG.PADDING, i, j, Game.lang
/* 1089 */                 .get("CoreConstruction"), (
/* 1090 */                 (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).CoreCost[j] > 0.0F) ? "+" : "") + CFG.getPrecision2(((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).CoreCost[j], 10) + "%", Images.core)
/*      */               {
/* 1092 */                 public void actionElement() { InGame_CivilizationAdvantages.this.actionUnlock(getValue1(), getValue2(), getTextToDraw()); } });
/*      */         } 
/* 1094 */         tList.add(new Empty_AdvantageBG(menuWidth - Images.boxTitleBORDERWIDTH, tTitleH, Images.boxTitleBORDERWIDTH, Button_Advantage2.getButtonHeight() + CFG.PADDING * 2));
/* 1095 */         toSort.add(tList);
/*      */       }
/* 1097 */       else if (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).ReligionCost != null) {
/* 1098 */         List<MenuElement> tList = new ArrayList<>();
/* 1099 */         tList.add(new Button_Advantage_Title(Game.getCiv(iActiveCivID).haveAdvantageMaxLvl(i), Game.lang
/* 1100 */               .get("ReligionConversionCost") + "", Images.boxTitleBORDERWIDTH, 0, menuWidth - Images.boxTitleBORDERWIDTH * 2, tTitleH));
/*      */         
/* 1102 */         for (int j = 0; j < ((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).ReligionCost.length; j++) {
/* 1103 */           tList.add(new Button_Advantage2(startPosX + j * Button_Advantage2.getButtonWidth() + CFG.PADDING * 2 * j, tTitleH + CFG.PADDING, i, j, Game.lang
/* 1104 */                 .get("ReligionConversionCost"), (
/* 1105 */                 (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).ReligionCost[j] > 0.0F) ? "+" : "") + CFG.getPrecision2(((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).ReligionCost[j], 10) + "%", Images.religion)
/*      */               {
/* 1107 */                 public void actionElement() { InGame_CivilizationAdvantages.this.actionUnlock(getValue1(), getValue2(), getTextToDraw()); } });
/*      */         } 
/* 1109 */         tList.add(new Empty_AdvantageBG(menuWidth - Images.boxTitleBORDERWIDTH, tTitleH, Images.boxTitleBORDERWIDTH, Button_Advantage2.getButtonHeight() + CFG.PADDING * 2));
/* 1110 */         toSort.add(tList);
/*      */       }
/* 1112 */       else if (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).MaxNumOfAlliances != null) {
/* 1113 */         List<MenuElement> tList = new ArrayList<>();
/* 1114 */         tList.add(new Button_Advantage_Title(Game.getCiv(iActiveCivID).haveAdvantageMaxLvl(i), Game.lang
/* 1115 */               .get("MaxNumOfAlliances") + "", Images.boxTitleBORDERWIDTH, 0, menuWidth - Images.boxTitleBORDERWIDTH * 2, tTitleH));
/*      */         
/* 1117 */         for (int j = 0; j < ((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).MaxNumOfAlliances.length; j++) {
/* 1118 */           tList.add(new Button_Advantage2(startPosX + j * Button_Advantage2.getButtonWidth() + CFG.PADDING * 2 * j, tTitleH + CFG.PADDING, i, j, Game.lang
/* 1119 */                 .get("MaxNumOfAlliances"), (
/* 1120 */                 (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).MaxNumOfAlliances[j] > 0) ? "+" : "") + CFG.getPrecision2(((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).MaxNumOfAlliances[j], 1), Images.alliance)
/*      */               {
/* 1122 */                 public void actionElement() { InGame_CivilizationAdvantages.this.actionUnlock(getValue1(), getValue2(), getTextToDraw()); } });
/*      */         } 
/* 1124 */         tList.add(new Empty_AdvantageBG(menuWidth - Images.boxTitleBORDERWIDTH, tTitleH, Images.boxTitleBORDERWIDTH, Button_Advantage2.getButtonHeight() + CFG.PADDING * 2));
/* 1125 */         toSort.add(tList);
/*      */       }
/* 1127 */       else if (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).AdvisorMaxLevel != null) {
/* 1128 */         List<MenuElement> tList = new ArrayList<>();
/* 1129 */         tList.add(new Button_Advantage_Title(Game.getCiv(iActiveCivID).haveAdvantageMaxLvl(i), Game.lang
/* 1130 */               .get("MaximumAdvisorSkillLevel") + "", Images.boxTitleBORDERWIDTH, 0, menuWidth - Images.boxTitleBORDERWIDTH * 2, tTitleH));
/*      */         
/* 1132 */         for (int j = 0; j < ((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).AdvisorMaxLevel.length; j++) {
/* 1133 */           tList.add(new Button_Advantage2(startPosX + j * Button_Advantage2.getButtonWidth() + CFG.PADDING * 2 * j, tTitleH + CFG.PADDING, i, j, Game.lang
/* 1134 */                 .get("MaximumAdvisorSkillLevel"), (
/* 1135 */                 (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).AdvisorMaxLevel[j] > 0) ? "+" : "") + CFG.getPrecision2(((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).AdvisorMaxLevel[j], 1), Images.skill)
/*      */               {
/* 1137 */                 public void actionElement() { InGame_CivilizationAdvantages.this.actionUnlock(getValue1(), getValue2(), getTextToDraw()); } });
/*      */         } 
/* 1139 */         tList.add(new Empty_AdvantageBG(menuWidth - Images.boxTitleBORDERWIDTH, tTitleH, Images.boxTitleBORDERWIDTH, Button_Advantage2.getButtonHeight() + CFG.PADDING * 2));
/* 1140 */         toSort.add(tList);
/*      */       }
/* 1142 */       else if (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).AdvisorPoolSize != null) {
/* 1143 */         List<MenuElement> tList = new ArrayList<>();
/* 1144 */         tList.add(new Button_Advantage_Title(Game.getCiv(iActiveCivID).haveAdvantageMaxLvl(i), Game.lang
/* 1145 */               .get("AdvisorPool") + "", Images.boxTitleBORDERWIDTH, 0, menuWidth - Images.boxTitleBORDERWIDTH * 2, tTitleH));
/*      */         
/* 1147 */         for (int j = 0; j < ((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).AdvisorPoolSize.length; j++) {
/* 1148 */           tList.add(new Button_Advantage2(startPosX + j * Button_Advantage2.getButtonWidth() + CFG.PADDING * 2 * j, tTitleH + CFG.PADDING, i, j, Game.lang
/* 1149 */                 .get("AdvisorPool"), (
/* 1150 */                 (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).AdvisorPoolSize[j] > 0) ? "+" : "") + CFG.getPrecision2(((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).AdvisorPoolSize[j], 1), Images.council)
/*      */               {
/* 1152 */                 public void actionElement() { InGame_CivilizationAdvantages.this.actionUnlock(getValue1(), getValue2(), getTextToDraw()); } });
/*      */         } 
/* 1154 */         tList.add(new Empty_AdvantageBG(menuWidth - Images.boxTitleBORDERWIDTH, tTitleH, Images.boxTitleBORDERWIDTH, Button_Advantage2.getButtonHeight() + CFG.PADDING * 2));
/* 1155 */         toSort.add(tList);
/*      */       }
/* 1157 */       else if (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).MaxNumberOfLoans != null) {
/* 1158 */         List<MenuElement> tList = new ArrayList<>();
/* 1159 */         tList.add(new Button_Advantage_Title(Game.getCiv(iActiveCivID).haveAdvantageMaxLvl(i), Game.lang
/* 1160 */               .get("MaximumNumberOfLoans") + "", Images.boxTitleBORDERWIDTH, 0, menuWidth - Images.boxTitleBORDERWIDTH * 2, tTitleH));
/*      */         
/* 1162 */         for (int j = 0; j < ((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).MaxNumberOfLoans.length; j++) {
/* 1163 */           tList.add(new Button_Advantage2(startPosX + j * Button_Advantage2.getButtonWidth() + CFG.PADDING * 2 * j, tTitleH + CFG.PADDING, i, j, Game.lang
/* 1164 */                 .get("MaximumNumberOfLoans"), (
/* 1165 */                 (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).MaxNumberOfLoans[j] > 0) ? "+" : "") + CFG.getPrecision2(((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).MaxNumberOfLoans[j], 1), Images.loan)
/*      */               {
/* 1167 */                 public void actionElement() { InGame_CivilizationAdvantages.this.actionUnlock(getValue1(), getValue2(), getTextToDraw()); } });
/*      */         } 
/* 1169 */         tList.add(new Empty_AdvantageBG(menuWidth - Images.boxTitleBORDERWIDTH, tTitleH, Images.boxTitleBORDERWIDTH, Button_Advantage2.getButtonHeight() + CFG.PADDING * 2));
/* 1170 */         toSort.add(tList);
/*      */       }
/* 1172 */       else if (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).MaximumLevelOfTheMilitaryAcademyForGenerals != null) {
/* 1173 */         List<MenuElement> tList = new ArrayList<>();
/* 1174 */         tList.add(new Button_Advantage_Title(Game.getCiv(iActiveCivID).haveAdvantageMaxLvl(i), Game.lang
/* 1175 */               .get("MaximumLevelOfTheMilitaryAcademyForGenerals") + "", Images.boxTitleBORDERWIDTH, 0, menuWidth - Images.boxTitleBORDERWIDTH * 2, tTitleH));
/*      */         
/* 1177 */         for (int j = 0; j < ((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).MaximumLevelOfTheMilitaryAcademyForGenerals.length; j++) {
/* 1178 */           tList.add(new Button_Advantage2(startPosX + j * Button_Advantage2.getButtonWidth() + CFG.PADDING * 2 * j, tTitleH + CFG.PADDING, i, j, Game.lang
/* 1179 */                 .get("MaximumLevelOfTheMilitaryAcademyForGenerals"), (
/* 1180 */                 (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).MaximumLevelOfTheMilitaryAcademyForGenerals[j] > 0) ? "+" : "") + CFG.getPrecision2(((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).MaximumLevelOfTheMilitaryAcademyForGenerals[j], 1), Images.general)
/*      */               {
/* 1182 */                 public void actionElement() { InGame_CivilizationAdvantages.this.actionUnlock(getValue1(), getValue2(), getTextToDraw()); } });
/*      */         } 
/* 1184 */         tList.add(new Empty_AdvantageBG(menuWidth - Images.boxTitleBORDERWIDTH, tTitleH, Images.boxTitleBORDERWIDTH, Button_Advantage2.getButtonHeight() + CFG.PADDING * 2));
/* 1185 */         toSort.add(tList);
/*      */       }
/* 1187 */       else if (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).MaximumLevelOfTheMilitaryAcademy != null) {
/* 1188 */         List<MenuElement> tList = new ArrayList<>();
/* 1189 */         tList.add(new Button_Advantage_Title(Game.getCiv(iActiveCivID).haveAdvantageMaxLvl(i), Game.lang
/* 1190 */               .get("MaximumLevelOfTheMilitaryAcademy") + "", Images.boxTitleBORDERWIDTH, 0, menuWidth - Images.boxTitleBORDERWIDTH * 2, tTitleH));
/*      */         
/* 1192 */         for (int j = 0; j < ((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).MaximumLevelOfTheMilitaryAcademy.length; j++) {
/* 1193 */           tList.add(new Button_Advantage2(startPosX + j * Button_Advantage2.getButtonWidth() + CFG.PADDING * 2 * j, tTitleH + CFG.PADDING, i, j, Game.lang
/* 1194 */                 .get("MaximumLevelOfTheMilitaryAcademy"), (
/* 1195 */                 (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).MaximumLevelOfTheMilitaryAcademy[j] > 0) ? "+" : "") + CFG.getPrecision2(((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).MaximumLevelOfTheMilitaryAcademy[j], 1), Game_Calendar.IMG_MANPOWER)
/*      */               {
/* 1197 */                 public void actionElement() { InGame_CivilizationAdvantages.this.actionUnlock(getValue1(), getValue2(), getTextToDraw()); } });
/*      */         } 
/* 1199 */         tList.add(new Empty_AdvantageBG(menuWidth - Images.boxTitleBORDERWIDTH, tTitleH, Images.boxTitleBORDERWIDTH, Button_Advantage2.getButtonHeight() + CFG.PADDING * 2));
/* 1200 */         toSort.add(tList);
/*      */       }
/* 1202 */       else if (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).MaximumLevelOfTheSupremeCourt != null) {
/* 1203 */         List<MenuElement> tList = new ArrayList<>();
/* 1204 */         tList.add(new Button_Advantage_Title(Game.getCiv(iActiveCivID).haveAdvantageMaxLvl(i), Game.lang
/* 1205 */               .get("MaximumLevelOfTheSupremeCourt") + "", Images.boxTitleBORDERWIDTH, 0, menuWidth - Images.boxTitleBORDERWIDTH * 2, tTitleH));
/*      */         
/* 1207 */         for (int j = 0; j < ((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).MaximumLevelOfTheSupremeCourt.length; j++) {
/* 1208 */           tList.add(new Button_Advantage2(startPosX + j * Button_Advantage2.getButtonWidth() + CFG.PADDING * 2 * j, tTitleH + CFG.PADDING, i, j, Game.lang
/* 1209 */                 .get("MaximumLevelOfTheSupremeCourt"), (
/* 1210 */                 (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).MaximumLevelOfTheSupremeCourt[j] > 0) ? "+" : "") + CFG.getPrecision2(((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).MaximumLevelOfTheSupremeCourt[j], 1), Images.stability)
/*      */               {
/* 1212 */                 public void actionElement() { InGame_CivilizationAdvantages.this.actionUnlock(getValue1(), getValue2(), getTextToDraw()); } });
/*      */         } 
/* 1214 */         tList.add(new Empty_AdvantageBG(menuWidth - Images.boxTitleBORDERWIDTH, tTitleH, Images.boxTitleBORDERWIDTH, Button_Advantage2.getButtonHeight() + CFG.PADDING * 2));
/* 1215 */         toSort.add(tList);
/*      */       }
/* 1217 */       else if (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).MaximumLevelOfCapitalCity != null) {
/* 1218 */         List<MenuElement> tList = new ArrayList<>();
/* 1219 */         tList.add(new Button_Advantage_Title(Game.getCiv(iActiveCivID).haveAdvantageMaxLvl(i), Game.lang
/* 1220 */               .get("MaximumLevelOfCapitalCity") + "", Images.boxTitleBORDERWIDTH, 0, menuWidth - Images.boxTitleBORDERWIDTH * 2, tTitleH));
/*      */         
/* 1222 */         for (int j = 0; j < ((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).MaximumLevelOfCapitalCity.length; j++) {
/* 1223 */           tList.add(new Button_Advantage2(startPosX + j * Button_Advantage2.getButtonWidth() + CFG.PADDING * 2 * j, tTitleH + CFG.PADDING, i, j, Game.lang
/* 1224 */                 .get("MaximumLevelOfCapitalCity"), (
/* 1225 */                 (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).MaximumLevelOfCapitalCity[j] > 0) ? "+" : "") + CFG.getPrecision2(((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).MaximumLevelOfCapitalCity[j], 1), Images.capital)
/*      */               {
/* 1227 */                 public void actionElement() { InGame_CivilizationAdvantages.this.actionUnlock(getValue1(), getValue2(), getTextToDraw()); } });
/*      */         } 
/* 1229 */         tList.add(new Empty_AdvantageBG(menuWidth - Images.boxTitleBORDERWIDTH, tTitleH, Images.boxTitleBORDERWIDTH, Button_Advantage2.getButtonHeight() + CFG.PADDING * 2));
/* 1230 */         toSort.add(tList);
/*      */       }
/* 1232 */       else if (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).AggressiveExpansion != null) {
/* 1233 */         List<MenuElement> tList = new ArrayList<>();
/* 1234 */         tList.add(new Button_Advantage_Title(Game.getCiv(iActiveCivID).haveAdvantageMaxLvl(i), Game.lang
/* 1235 */               .get("AggressiveExpansion") + "", Images.boxTitleBORDERWIDTH, 0, menuWidth - Images.boxTitleBORDERWIDTH * 2, tTitleH));
/*      */         
/* 1237 */         for (int j = 0; j < ((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).AggressiveExpansion.length; j++) {
/* 1238 */           tList.add(new Button_Advantage2(startPosX + j * Button_Advantage2.getButtonWidth() + CFG.PADDING * 2 * j, tTitleH + CFG.PADDING, i, j, Game.lang
/* 1239 */                 .get("AggressiveExpansion"), (
/* 1240 */                 (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).AggressiveExpansion[j] > 0.0F) ? "+" : "") + CFG.getPrecision2(((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).AggressiveExpansion[j], 10) + "%", Images.war)
/*      */               {
/* 1242 */                 public void actionElement() { InGame_CivilizationAdvantages.this.actionUnlock(getValue1(), getValue2(), getTextToDraw()); } });
/*      */         } 
/* 1244 */         tList.add(new Empty_AdvantageBG(menuWidth - Images.boxTitleBORDERWIDTH, tTitleH, Images.boxTitleBORDERWIDTH, Button_Advantage2.getButtonHeight() + CFG.PADDING * 2));
/* 1245 */         toSort.add(tList);
/*      */       }
/* 1247 */       else if (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).DiseaseDeathRate != null) {
/* 1248 */         List<MenuElement> tList = new ArrayList<>();
/* 1249 */         tList.add(new Button_Advantage_Title(Game.getCiv(iActiveCivID).haveAdvantageMaxLvl(i), Game.lang
/* 1250 */               .get("DiseasesDeathRate") + "", Images.boxTitleBORDERWIDTH, 0, menuWidth - Images.boxTitleBORDERWIDTH * 2, tTitleH));
/*      */         
/* 1252 */         for (int j = 0; j < ((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).DiseaseDeathRate.length; j++) {
/* 1253 */           tList.add(new Button_Advantage2(startPosX + j * Button_Advantage2.getButtonWidth() + CFG.PADDING * 2 * j, tTitleH + CFG.PADDING, i, j, Game.lang
/* 1254 */                 .get("DiseasesDeathRate"), (
/* 1255 */                 (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).DiseaseDeathRate[j] > 0.0F) ? "+" : "") + CFG.getPrecision2(((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).DiseaseDeathRate[j] * 100.0F, 10) + "%", Images.disease)
/*      */               {
/* 1257 */                 public void actionElement() { InGame_CivilizationAdvantages.this.actionUnlock(getValue1(), getValue2(), getTextToDraw()); } });
/*      */         } 
/* 1259 */         tList.add(new Empty_AdvantageBG(menuWidth - Images.boxTitleBORDERWIDTH, tTitleH, Images.boxTitleBORDERWIDTH, Button_Advantage2.getButtonHeight() + CFG.PADDING * 2));
/* 1260 */         toSort.add(tList);
/*      */       }
/* 1262 */       else if (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).ManpowerRecoveryFromADisbandedArmy != null) {
/* 1263 */         List<MenuElement> tList = new ArrayList<>();
/* 1264 */         tList.add(new Button_Advantage_Title(Game.getCiv(iActiveCivID).haveAdvantageMaxLvl(i), Game.lang
/* 1265 */               .get("ManpowerRecoveryFromADisbandedArmy") + "", Images.boxTitleBORDERWIDTH, 0, menuWidth - Images.boxTitleBORDERWIDTH * 2, tTitleH));
/*      */         
/* 1267 */         for (int j = 0; j < ((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).ManpowerRecoveryFromADisbandedArmy.length; j++) {
/* 1268 */           tList.add(new Button_Advantage2(startPosX + j * Button_Advantage2.getButtonWidth() + CFG.PADDING * 2 * j, tTitleH + CFG.PADDING, i, j, Game.lang
/* 1269 */                 .get("ManpowerRecoveryFromADisbandedArmy"), (
/* 1270 */                 (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).ManpowerRecoveryFromADisbandedArmy[j] > 0.0F) ? "+" : "") + CFG.getPrecision2(((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).ManpowerRecoveryFromADisbandedArmy[j] * 100.0F, 10) + "%", Game_Calendar.IMG_MANPOWER_DISBAND)
/*      */               {
/* 1272 */                 public void actionElement() { InGame_CivilizationAdvantages.this.actionUnlock(getValue1(), getValue2(), getTextToDraw()); } });
/*      */         } 
/* 1274 */         tList.add(new Empty_AdvantageBG(menuWidth - Images.boxTitleBORDERWIDTH, tTitleH, Images.boxTitleBORDERWIDTH, Button_Advantage2.getButtonHeight() + CFG.PADDING * 2));
/* 1275 */         toSort.add(tList);
/*      */       }
/* 1277 */       else if (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).AdvisorCost != null) {
/* 1278 */         List<MenuElement> tList = new ArrayList<>();
/* 1279 */         tList.add(new Button_Advantage_Title(Game.getCiv(iActiveCivID).haveAdvantageMaxLvl(i), Game.lang
/* 1280 */               .get("AdvisorCost") + "", Images.boxTitleBORDERWIDTH, 0, menuWidth - Images.boxTitleBORDERWIDTH * 2, tTitleH));
/*      */         
/* 1282 */         for (int j = 0; j < ((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).AdvisorCost.length; j++) {
/* 1283 */           tList.add(new Button_Advantage2(startPosX + j * Button_Advantage2.getButtonWidth() + CFG.PADDING * 2 * j, tTitleH + CFG.PADDING, i, j, Game.lang
/* 1284 */                 .get("AdvisorCost"), (
/* 1285 */                 (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).AdvisorCost[j] > 0.0F) ? "+" : "") + CFG.getPrecision2(((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).AdvisorCost[j] * 100.0F, 10) + "%", Images.council)
/*      */               {
/* 1287 */                 public void actionElement() { InGame_CivilizationAdvantages.this.actionUnlock(getValue1(), getValue2(), getTextToDraw()); } });
/*      */         } 
/* 1289 */         tList.add(new Empty_AdvantageBG(menuWidth - Images.boxTitleBORDERWIDTH, tTitleH, Images.boxTitleBORDERWIDTH, Button_Advantage2.getButtonHeight() + CFG.PADDING * 2));
/* 1290 */         toSort.add(tList);
/*      */       }
/* 1292 */       else if (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).GeneralCost != null) {
/* 1293 */         List<MenuElement> tList = new ArrayList<>();
/* 1294 */         tList.add(new Button_Advantage_Title(Game.getCiv(iActiveCivID).haveAdvantageMaxLvl(i), Game.lang
/* 1295 */               .get("GeneralCost") + "", Images.boxTitleBORDERWIDTH, 0, menuWidth - Images.boxTitleBORDERWIDTH * 2, tTitleH));
/*      */         
/* 1297 */         for (int j = 0; j < ((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).GeneralCost.length; j++) {
/* 1298 */           tList.add(new Button_Advantage2(startPosX + j * Button_Advantage2.getButtonWidth() + CFG.PADDING * 2 * j, tTitleH + CFG.PADDING, i, j, Game.lang
/* 1299 */                 .get("GeneralCost"), (
/* 1300 */                 (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).GeneralCost[j] > 0.0F) ? "+" : "") + CFG.getPrecision2(((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).GeneralCost[j] * 100.0F, 10) + "%", Images.general)
/*      */               {
/* 1302 */                 public void actionElement() { InGame_CivilizationAdvantages.this.actionUnlock(getValue1(), getValue2(), getTextToDraw()); } });
/*      */         } 
/* 1304 */         tList.add(new Empty_AdvantageBG(menuWidth - Images.boxTitleBORDERWIDTH, tTitleH, Images.boxTitleBORDERWIDTH, Button_Advantage2.getButtonHeight() + CFG.PADDING * 2));
/* 1305 */         toSort.add(tList);
/*      */       }
/* 1307 */       else if (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).Discipline != null) {
/* 1308 */         List<MenuElement> tList = new ArrayList<>();
/* 1309 */         tList.add(new Button_Advantage_Title(Game.getCiv(iActiveCivID).haveAdvantageMaxLvl(i), Game.lang
/* 1310 */               .get("Discipline") + "", Images.boxTitleBORDERWIDTH, 0, menuWidth - Images.boxTitleBORDERWIDTH * 2, tTitleH));
/*      */         
/* 1312 */         for (int j = 0; j < ((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).Discipline.length; j++) {
/* 1313 */           tList.add(new Button_Advantage2(startPosX + j * Button_Advantage2.getButtonWidth() + CFG.PADDING * 2 * j, tTitleH + CFG.PADDING, i, j, Game.lang
/* 1314 */                 .get("Discipline"), (
/* 1315 */                 (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).Discipline[j] > 0.0F) ? "+" : "") + CFG.getPrecision2(((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).Discipline[j] * 100.0F, 10) + "%", Images.discipline)
/*      */               {
/* 1317 */                 public void actionElement() { InGame_CivilizationAdvantages.this.actionUnlock(getValue1(), getValue2(), getTextToDraw()); } });
/*      */         } 
/* 1319 */         tList.add(new Empty_AdvantageBG(menuWidth - Images.boxTitleBORDERWIDTH, tTitleH, Images.boxTitleBORDERWIDTH, Button_Advantage2.getButtonHeight() + CFG.PADDING * 2));
/* 1320 */         toSort.add(tList);
/*      */       }
/* 1322 */       else if (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).MaximumAmountOfGold != null) {
/* 1323 */         List<MenuElement> tList = new ArrayList<>();
/* 1324 */         tList.add(new Button_Advantage_Title(Game.getCiv(iActiveCivID).haveAdvantageMaxLvl(i), Game.lang
/* 1325 */               .get("MaximumAmountOfGold") + "", Images.boxTitleBORDERWIDTH, 0, menuWidth - Images.boxTitleBORDERWIDTH * 2, tTitleH));
/*      */         
/* 1327 */         for (int j = 0; j < ((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).MaximumAmountOfGold.length; j++) {
/* 1328 */           tList.add(new Button_Advantage2(startPosX + j * Button_Advantage2.getButtonWidth() + CFG.PADDING * 2 * j, tTitleH + CFG.PADDING, i, j, Game.lang
/* 1329 */                 .get("MaximumAmountOfGold"), (
/* 1330 */                 (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).MaximumAmountOfGold[j] > 0.0F) ? "+" : "") + CFG.getPrecision2(((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).MaximumAmountOfGold[j], 10), Images.gold)
/*      */               {
/* 1332 */                 public void actionElement() { InGame_CivilizationAdvantages.this.actionUnlock(getValue1(), getValue2(), getTextToDraw()); } });
/*      */         } 
/* 1334 */         tList.add(new Empty_AdvantageBG(menuWidth - Images.boxTitleBORDERWIDTH, tTitleH, Images.boxTitleBORDERWIDTH, Button_Advantage2.getButtonHeight() + CFG.PADDING * 2));
/* 1335 */         toSort.add(tList);
/*      */       }
/* 1337 */       else if (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).MaximumAmountOfGold_Percentage != null) {
/* 1338 */         List<MenuElement> tList = new ArrayList<>();
/* 1339 */         tList.add(new Button_Advantage_Title(Game.getCiv(iActiveCivID).haveAdvantageMaxLvl(i), Game.lang
/* 1340 */               .get("MaximumAmountOfGold") + "", Images.boxTitleBORDERWIDTH, 0, menuWidth - Images.boxTitleBORDERWIDTH * 2, tTitleH));
/*      */         
/* 1342 */         for (int j = 0; j < ((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).MaximumAmountOfGold_Percentage.length; j++) {
/* 1343 */           tList.add(new Button_Advantage2(startPosX + j * Button_Advantage2.getButtonWidth() + CFG.PADDING * 2 * j, tTitleH + CFG.PADDING, i, j, Game.lang
/* 1344 */                 .get("MaximumAmountOfGold"), (
/* 1345 */                 (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).MaximumAmountOfGold_Percentage[j] > 0.0F) ? "+" : "") + CFG.getPrecision2(((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).MaximumAmountOfGold_Percentage[j] * 100.0F, 10) + "%", Images.gold)
/*      */               {
/* 1347 */                 public void actionElement() { InGame_CivilizationAdvantages.this.actionUnlock(getValue1(), getValue2(), getTextToDraw()); } });
/*      */         } 
/* 1349 */         tList.add(new Empty_AdvantageBG(menuWidth - Images.boxTitleBORDERWIDTH, tTitleH, Images.boxTitleBORDERWIDTH, Button_Advantage2.getButtonHeight() + CFG.PADDING * 2));
/* 1350 */         toSort.add(tList);
/*      */       }
/* 1352 */       else if (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).Loot != null) {
/* 1353 */         List<MenuElement> tList = new ArrayList<>();
/* 1354 */         tList.add(new Button_Advantage_Title(Game.getCiv(iActiveCivID).haveAdvantageMaxLvl(i), Game.lang
/* 1355 */               .get("Loot") + "", Images.boxTitleBORDERWIDTH, 0, menuWidth - Images.boxTitleBORDERWIDTH * 2, tTitleH));
/*      */         
/* 1357 */         for (int j = 0; j < ((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).Loot.length; j++) {
/* 1358 */           tList.add(new Button_Advantage2(startPosX + j * Button_Advantage2.getButtonWidth() + CFG.PADDING * 2 * j, tTitleH + CFG.PADDING, i, j, Game.lang
/* 1359 */                 .get("Loot"), (
/* 1360 */                 (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).Loot[j] > 0.0F) ? "+" : "") + CFG.getPrecision2(((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).Loot[j] * 100.0F, 10) + "%", Images.loot)
/*      */               {
/* 1362 */                 public void actionElement() { InGame_CivilizationAdvantages.this.actionUnlock(getValue1(), getValue2(), getTextToDraw()); } });
/*      */         } 
/* 1364 */         tList.add(new Empty_AdvantageBG(menuWidth - Images.boxTitleBORDERWIDTH, tTitleH, Images.boxTitleBORDERWIDTH, Button_Advantage2.getButtonHeight() + CFG.PADDING * 2));
/* 1365 */         toSort.add(tList);
/*      */       }
/* 1367 */       else if (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).BattleWidth != null) {
/* 1368 */         List<MenuElement> tList = new ArrayList<>();
/* 1369 */         tList.add(new Button_Advantage_Title(Game.getCiv(iActiveCivID).haveAdvantageMaxLvl(i), Game.lang
/* 1370 */               .get("BattleWidth") + "", Images.boxTitleBORDERWIDTH, 0, menuWidth - Images.boxTitleBORDERWIDTH * 2, tTitleH));
/*      */         
/* 1372 */         for (int j = 0; j < ((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).BattleWidth.length; j++) {
/* 1373 */           tList.add(new Button_Advantage2(startPosX + j * Button_Advantage2.getButtonWidth() + CFG.PADDING * 2 * j, tTitleH + CFG.PADDING, i, j, Game.lang
/* 1374 */                 .get("BattleWidth"), (
/* 1375 */                 (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).BattleWidth[j] > 0) ? "+" : "") + CFG.getPrecision2(((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).BattleWidth[j], 1), Images.battleWidth)
/*      */               {
/* 1377 */                 public void actionElement() { InGame_CivilizationAdvantages.this.actionUnlock(getValue1(), getValue2(), getTextToDraw()); } });
/*      */         } 
/* 1379 */         tList.add(new Empty_AdvantageBG(menuWidth - Images.boxTitleBORDERWIDTH, tTitleH, Images.boxTitleBORDERWIDTH, Button_Advantage2.getButtonHeight() + CFG.PADDING * 2));
/* 1380 */         toSort.add(tList);
/*      */       }
/* 1382 */       else if (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).RegimentsLimit != null) {
/* 1383 */         List<MenuElement> tList = new ArrayList<>();
/* 1384 */         tList.add(new Button_Advantage_Title(Game.getCiv(iActiveCivID).haveAdvantageMaxLvl(i), Game.lang
/* 1385 */               .get("RegimentsLimit") + "", Images.boxTitleBORDERWIDTH, 0, menuWidth - Images.boxTitleBORDERWIDTH * 2, tTitleH));
/*      */         
/* 1387 */         for (int j = 0; j < ((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).RegimentsLimit.length; j++) {
/* 1388 */           tList.add(new Button_Advantage2(startPosX + j * Button_Advantage2.getButtonWidth() + CFG.PADDING * 2 * j, tTitleH + CFG.PADDING, i, j, Game.lang
/* 1389 */                 .get("RegimentsLimit"), (
/* 1390 */                 (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).RegimentsLimit[j] > 0) ? "+" : "") + CFG.getPrecision2(((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).RegimentsLimit[j], 1), Images.regimentsLimit)
/*      */               {
/* 1392 */                 public void actionElement() { InGame_CivilizationAdvantages.this.actionUnlock(getValue1(), getValue2(), getTextToDraw()); } });
/*      */         } 
/* 1394 */         tList.add(new Empty_AdvantageBG(menuWidth - Images.boxTitleBORDERWIDTH, tTitleH, Images.boxTitleBORDERWIDTH, Button_Advantage2.getButtonHeight() + CFG.PADDING * 2));
/* 1395 */         toSort.add(tList);
/*      */       }
/* 1397 */       else if (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).AllCharactersLifeExpectancy != null) {
/* 1398 */         List<MenuElement> tList = new ArrayList<>();
/* 1399 */         tList.add(new Button_Advantage_Title(Game.getCiv(iActiveCivID).haveAdvantageMaxLvl(i), Game.lang
/* 1400 */               .get("AllCharactersLifeExpectancy") + "", Images.boxTitleBORDERWIDTH, 0, menuWidth - Images.boxTitleBORDERWIDTH * 2, tTitleH));
/*      */         
/* 1402 */         for (int j = 0; j < ((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).AllCharactersLifeExpectancy.length; j++) {
/* 1403 */           tList.add(new Button_Advantage2(startPosX + j * Button_Advantage2.getButtonWidth() + CFG.PADDING * 2 * j, tTitleH + CFG.PADDING, i, j, Game.lang
/* 1404 */                 .get("AllCharactersLifeExpectancy"), (
/* 1405 */                 (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).AllCharactersLifeExpectancy[j] > 0) ? "+" : "") + Game.lang.get("YearsX", ((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).AllCharactersLifeExpectancy[j]), Images.council)
/*      */               {
/* 1407 */                 public void actionElement() { InGame_CivilizationAdvantages.this.actionUnlock(getValue1(), getValue2(), getTextToDraw()); } });
/*      */         } 
/* 1409 */         tList.add(new Empty_AdvantageBG(menuWidth - Images.boxTitleBORDERWIDTH, tTitleH, Images.boxTitleBORDERWIDTH, Button_Advantage2.getButtonHeight() + CFG.PADDING * 2));
/* 1410 */         toSort.add(tList);
/*      */       } 
/*      */       
/*      */       continue;
/*      */     } 
/*      */     
/* 1416 */     if (toSort.size() > 0) {
/* 1417 */       while (toSort.size() > 0) {
/* 1418 */         int bestID = 0;
/*      */         int j, iSize;
/* 1420 */         for (j = 1, iSize = toSort.size(); j < iSize; j++) {
/* 1421 */           if (CFG.compareAlphabetic_TwoString(((MenuElement)((List<MenuElement>)toSort.get(bestID)).get(0)).getText(), ((MenuElement)((List<MenuElement>)toSort.get(j)).get(0)).getText())) {
/* 1422 */             bestID = j;
/*      */           }
/*      */         } 
/*      */         
/* 1426 */         for (j = 0, iSize = ((List)toSort.get(bestID)).size(); j < iSize; j++) {
/* 1427 */           ((MenuElement)((List<MenuElement>)toSort.get(bestID)).get(j)).setPosY(buttonY + ((MenuElement)((List<MenuElement>)toSort.get(bestID)).get(j)).getPosY());
/* 1428 */           menuElements.add(((List<MenuElement>)toSort.get(bestID)).get(j));
/*      */         } 
/*      */         
/* 1431 */         buttonY += tTitleH + CFG.PADDING * 2 + Button_Advantage2.getButtonHeight() + buttonYPadding;
/* 1432 */         toSort.remove(bestID);
/*      */       } 
/*      */     } else {
/*      */       
/* 1436 */       menuElements.add(new Text_StaticBG(Game.lang.get("None"), CFG.FONT_REGULAR, -1, paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.BUTTON_HEIGHT2));
/* 1437 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */     } 
/*      */     
/* 1440 */     int menuHeight = Math.min(buttonY, CFG.GAME_HEIGHT - menuY - CFG.PADDING * 3);
/*      */     
/* 1442 */     menuElements.add(new Empty(0, 0, menuWidth, Math.max(buttonY, menuHeight)));
/*      */     
/* 1444 */     initMenu((MenuTitle)new MenuTitleIMG_FlagCenter(Game.lang.get("CivilizationAdvantages"), Game.lang.get("AdvantagePoints") + ": " + Game.getCiv(iActiveCivID).getAdvantagePoints(), false, false, Images.title500)
/*      */         {
/*      */           public long getTime() {
/* 1447 */             return InGame_CivilizationAdvantages.lTime2;
/*      */           }
/*      */ 
/*      */           
/*      */           public int getFlagCivID() {
/* 1452 */             return InGame_CivilizationAdvantages.iActiveCivID;
/*      */           }
/*      */         }menuX, menuY, menuWidth, menuHeight, menuElements, false, true);
/*      */     
/* 1456 */     this.drawScrollPositionAlways = false;
/*      */   }
/*      */ 
/*      */   
/*      */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 1461 */     if (lTime + 60L >= CFG.currentTimeMillis) {
/* 1462 */       iTranslateX = iTranslateX - CFG.BUTTON_WIDTH + (int)(CFG.BUTTON_WIDTH * (float)(CFG.currentTimeMillis - lTime) / 60.0F);
/*      */     }
/*      */     
/* 1465 */     Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() - getTitle().getHeight() + iTranslateY, getWidth(), getHeight() + getTitle().getHeight() + CFG.PADDING);
/* 1466 */     Renderer.drawMenusBox(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight() + CFG.PADDING, false, Images.insideTop500, Images.insideBot500);
/* 1467 */     ImageManager.getImage(Images.rulerOver).draw2(oSB, getPosX() + getWidth() / 2 - ImageManager.getImage(Images.rulerOver).getWidth() / 2 + iTranslateX, getPosY() + iTranslateY, getWidth(), Math.min(getHeight(), ImageManager.getImage(Images.rulerOver).getHeight()));
/*      */     
/* 1469 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*      */   }
/*      */ 
/*      */   
/*      */   public void setVisible(boolean visible) {
/* 1474 */     super.setVisible(visible);
/* 1475 */     lTime = CFG.currentTimeMillis;
/* 1476 */     lTime2 = CFG.currentTimeMillis;
/*      */   }
/*      */   
/*      */   public final void actionUnlock(int iAdvantage, int iLevel, String sBonus) {
/* 1480 */     if (iActiveCivID == Game.player.iCivID) {
/* 1481 */       if (Game.getCiv(iActiveCivID).haveAdvantage(iAdvantage, iLevel)) {
/* 1482 */         Game.menuManager.addToastGold(Game.lang.get("AlreadyUnlocked"), Images.advantages);
/* 1483 */         Game.soundsManager.playSound(Game.soundsManager.getClickMain());
/*      */       }
/* 1485 */       else if (Game.getCiv(iActiveCivID).getAdvantagePoints() <= 0) {
/* 1486 */         Game.menuManager.addToastInsufficient(Game.lang.get("AdvantagePoints") + ": ", "" + Game.getCiv(iActiveCivID).getAdvantagePoints(), Images.advantages);
/* 1487 */         Game.soundsManager.playSound(Game.soundsManager.getClickMain());
/*      */       }
/* 1489 */       else if (!Game.getCiv(iActiveCivID).canUnlockAdvantage(iAdvantage, iLevel)) {
/*      */         
/* 1491 */         if (iLevel > 0) {
/* 1492 */           actionUnlock(iAdvantage, iLevel - 1, sBonus);
/*      */         
/*      */         }
/*      */       }
/* 1496 */       else if (AdvantagesManager.unlockAdvantage(iActiveCivID, iAdvantage, iLevel)) {
/* 1497 */         Game.soundsManager.playSound((iLevel == 0) ? SoundsManager.SOUND_ADVANTAGE0 : ((iLevel == 1) ? SoundsManager.SOUND_ADVANTAGE1 : SoundsManager.SOUND_ADVANTAGE2));
/*      */         
/* 1499 */         InGame_Info.iCivID = iActiveCivID;
/* 1500 */         InGame_Info.iCivID2 = 0;
/*      */         
/* 1502 */         Game.menuManager.rebuildInGame_Info(Game.lang.get("CivilizationAdvantage"), sBonus + " - " + Game.lang.get("Unlocked"));
/* 1503 */         InGame_Info.imgID = Images.infoAdvantage;
/*      */         
/* 1505 */         Game.menuManager.rebuildInGame_CivilizationAdvantages_SavePos(iActiveCivID);
/* 1506 */         lTime = 0L;
/*      */       } else {
/*      */         
/* 1509 */         Game.menuManager.addToastGold(Game.lang.get("NotAvailable"), Images.advantages);
/* 1510 */         Game.soundsManager.playSound(Game.soundsManager.getClickMain());
/*      */       } 
/*      */     } else {
/*      */       
/* 1514 */       Game.soundsManager.playSound(Game.soundsManager.getClickMain());
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public static final List<MenuElement> getAdvantagesSmall(int iCivID) {
/* 1520 */     List<MenuElement> toSort = new ArrayList<>();
/*      */     
/* 1522 */     for (int i = 0; i < (Game.getCiv(iCivID)).iAdvantagesSize; i++) {
/* 1523 */       for (int j = 0; j < ((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).lvl + 1; j++) {
/*      */         
/* 1525 */         if (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).ConstructionCost != null) {
/* 1526 */           toSort.add(new Button_Advantage3(0, 0, ((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id, j, Game.lang
/* 1527 */                 .get("ConstructionCost"), "" + 
/* 1528 */                 CFG.getPrecision2(((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).ConstructionCost[j] * 100.0F, 10) + "%", Images.construction));
/*      */ 
/*      */         
/*      */         }
/* 1532 */         else if (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).AdministrationBuildingsCost != null) {
/* 1533 */           toSort.add(new Button_Advantage3(0, 0, ((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id, j, Game.lang
/* 1534 */                 .get("AdministrationBuildingsCost"), "" + 
/* 1535 */                 CFG.getPrecision2(((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).AdministrationBuildingsCost[j] * 100.0F, 10) + "%", Images.construction));
/*      */ 
/*      */         
/*      */         }
/* 1539 */         else if (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).MilitaryBuildingsCost != null) {
/* 1540 */           toSort.add(new Button_Advantage3(0, 0, ((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id, j, Game.lang
/* 1541 */                 .get("MilitaryBuildingsCost"), "" + 
/* 1542 */                 CFG.getPrecision2(((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).MilitaryBuildingsCost[j] * 100.0F, 10) + "%", Images.construction));
/*      */ 
/*      */         
/*      */         }
/* 1546 */         else if (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).EconomyBuildingsCost != null) {
/* 1547 */           toSort.add(new Button_Advantage3(0, 0, ((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id, j, Game.lang
/* 1548 */                 .get("EconomyBuildingsCost"), "" + 
/* 1549 */                 CFG.getPrecision2(((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).EconomyBuildingsCost[j] * 100.0F, 10) + "%", Images.construction));
/*      */ 
/*      */         
/*      */         }
/* 1553 */         else if (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).ConstructionTime != null) {
/* 1554 */           toSort.add(new Button_Advantage3(0, 0, ((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id, j, Game.lang
/* 1555 */                 .get("ConstructionTime"), "" + 
/* 1556 */                 CFG.getPrecision2(((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).ConstructionTime[j] * 100.0F, 10) + "%", Images.buildTime));
/*      */ 
/*      */         
/*      */         }
/* 1560 */         else if (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).WonderConstructionCost != null) {
/* 1561 */           toSort.add(new Button_Advantage3(0, 0, ((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id, j, Game.lang
/* 1562 */                 .get("WonderConstructionCost"), "" + 
/* 1563 */                 CFG.getPrecision2(((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).WonderConstructionCost[j] * 100.0F, 10) + "%", Images.mapModesWonders));
/*      */ 
/*      */         
/*      */         }
/* 1567 */         else if (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).TaxEfficiency != null) {
/* 1568 */           toSort.add(new Button_Advantage3(0, 0, ((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id, j, Game.lang
/* 1569 */                 .get("TaxEfficiency"), (
/* 1570 */                 (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).TaxEfficiency[j] > 0.0F) ? "+" : "") + CFG.getPrecision2(((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).TaxEfficiency[j], 10) + "%", Images.tax));
/*      */ 
/*      */         
/*      */         }
/* 1574 */         else if (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).ProvinceMaintenance != null) {
/* 1575 */           toSort.add(new Button_Advantage3(0, 0, ((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id, j, Game.lang
/* 1576 */                 .get("ProvinceMaintenance"), (
/* 1577 */                 (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).ProvinceMaintenance[j] > 0.0F) ? "+" : "") + CFG.getPrecision2(((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).ProvinceMaintenance[j], 10) + "%", Images.provinces));
/*      */ 
/*      */         
/*      */         }
/* 1581 */         else if (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).BuildingsMaintenanceCost != null) {
/* 1582 */           toSort.add(new Button_Advantage3(0, 0, ((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id, j, Game.lang
/* 1583 */                 .get("BuildingsMaintenanceCost"), (
/* 1584 */                 (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).BuildingsMaintenanceCost[j] > 0.0F) ? "+" : "") + CFG.getPrecision2(((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).BuildingsMaintenanceCost[j] * 100.0F, 10) + "%", Images.buildings));
/*      */ 
/*      */         
/*      */         }
/* 1588 */         else if (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).ManpowerRecoverySpeed != null) {
/* 1589 */           toSort.add(new Button_Advantage3(0, 0, ((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id, j, Game.lang
/* 1590 */                 .get("ManpowerRecoverySpeed"), (
/* 1591 */                 (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).ManpowerRecoverySpeed[j] > 0.0F) ? "+" : "") + CFG.getPrecision2(((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).ManpowerRecoverySpeed[j] * 100.0F, 10) + "%", Game_Calendar.IMG_MANPOWER_TIME));
/*      */ 
/*      */         
/*      */         }
/* 1595 */         else if (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).ArmyMoraleRecovery != null) {
/* 1596 */           toSort.add(new Button_Advantage3(0, 0, ((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id, j, Game.lang
/* 1597 */                 .get("ArmyMoraleRecovery"), (
/* 1598 */                 (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).ArmyMoraleRecovery[j] > 0.0F) ? "+" : "") + CFG.getPrecision2(((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).ArmyMoraleRecovery[j] * 100.0F, 10) + "%", Images.morale));
/*      */ 
/*      */         
/*      */         }
/* 1602 */         else if (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).WarScoreCost != null) {
/* 1603 */           toSort.add(new Button_Advantage3(0, 0, ((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id, j, Game.lang
/* 1604 */                 .get("WarScoreCost"), (
/* 1605 */                 (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).WarScoreCost[j] > 0.0F) ? "+" : "") + CFG.getPrecision2(((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).WarScoreCost[j] * 100.0F, 10) + "%", Images.victoryPoints));
/*      */ 
/*      */         
/*      */         }
/* 1609 */         else if (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).ReinforcementSpeed != null) {
/* 1610 */           toSort.add(new Button_Advantage3(0, 0, ((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id, j, Game.lang
/* 1611 */                 .get("ReinforcementSpeed"), (
/* 1612 */                 (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).ReinforcementSpeed[j] > 0.0F) ? "+" : "") + CFG.getPrecision2(((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).ReinforcementSpeed[j] * 100.0F, 10) + "%", Game_Calendar.IMG_MANPOWER_TIME));
/*      */ 
/*      */         
/*      */         }
/* 1616 */         else if (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).MaxManpower != null) {
/* 1617 */           toSort.add(new Button_Advantage3(0, 0, ((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id, j, Game.lang
/* 1618 */                 .get("MaximumManpower"), (
/* 1619 */                 (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).MaxManpower[j] > 0) ? "+" : "") + CFG.getNumberWithSpaces("" + ((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).MaxManpower[j]), Game_Calendar.IMG_MANPOWER_UP));
/*      */ 
/*      */         
/*      */         }
/* 1623 */         else if (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).Research != null) {
/* 1624 */           toSort.add(new Button_Advantage3(0, 0, ((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id, j, Game.lang
/* 1625 */                 .get("Research"), (
/* 1626 */                 (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).Research[j] > 0.0F) ? "+" : "") + CFG.getPrecision2(((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).Research[j], 10) + "%", Game_Calendar.IMG_TECHNOLOGY));
/*      */ 
/*      */         
/*      */         }
/* 1630 */         else if (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).ResearchPoints != null) {
/* 1631 */           toSort.add(new Button_Advantage3(0, 0, ((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id, j, Game.lang
/* 1632 */                 .get("ResearchPerMonth"), (
/* 1633 */                 (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).ResearchPoints[j] > 0.0F) ? "+" : "") + CFG.getPrecision2(((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).ResearchPoints[j], 100), Game_Calendar.IMG_TECHNOLOGY));
/*      */ 
/*      */         
/*      */         }
/* 1637 */         else if (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).BuildingSlot != null) {
/* 1638 */           toSort.add(new Button_Advantage3(0, 0, ((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id, j, Game.lang
/* 1639 */                 .get("AdditionalBuildingsInProvince"), (
/* 1640 */                 (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).BuildingSlot[j] > 0) ? "+" : "") + CFG.getPrecision2(((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).BuildingSlot[j], 1), Images.build));
/*      */ 
/*      */         
/*      */         }
/* 1644 */         else if (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).MaxInfrastructure != null) {
/* 1645 */           toSort.add(new Button_Advantage3(0, 0, ((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id, j, Game.lang
/* 1646 */                 .get("MaximumInfrastructureLevel"), (
/* 1647 */                 (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).MaxInfrastructure[j] > 0) ? "+" : "") + CFG.getPrecision2(((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).MaxInfrastructure[j], 1), Images.infrastructure));
/*      */ 
/*      */         
/*      */         }
/* 1651 */         else if (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).Devastation != null) {
/* 1652 */           toSort.add(new Button_Advantage3(0, 0, ((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id, j, Game.lang
/* 1653 */                 .get("Devastation"), (
/* 1654 */                 (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).Devastation[j] > 0.0F) ? "+" : "") + CFG.getPrecision2(((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).Devastation[j] * 100.0F, 10) + "%", Images.devastation));
/*      */ 
/*      */         
/*      */         }
/* 1658 */         else if (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).GrowthRate != null) {
/* 1659 */           toSort.add(new Button_Advantage3(0, 0, ((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id, j, Game.lang
/* 1660 */                 .get("GrowthRate"), (
/* 1661 */                 (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).GrowthRate[j] > 0.0F) ? "+" : "") + CFG.getPrecision2(((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).GrowthRate[j], 10) + "%", Images.populationGrowth));
/*      */ 
/*      */         
/*      */         }
/* 1665 */         else if (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).MonthlyIncome != null) {
/* 1666 */           toSort.add(new Button_Advantage3(0, 0, ((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id, j, Game.lang
/* 1667 */                 .get("MonthlyIncome"), (
/* 1668 */                 (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).MonthlyIncome[j] > 0.0F) ? "+" : "") + CFG.getPrecision2(((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).MonthlyIncome[j], 100), Images.goldPositive));
/*      */ 
/*      */         
/*      */         }
/* 1672 */         else if (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).Gold != null) {
/* 1673 */           toSort.add(new Button_Advantage3(0, 0, ((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id, j, Game.lang
/* 1674 */                 .get("Gold"), (
/* 1675 */                 (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).Gold[j] > 0.0F) ? "+" : "") + CFG.getPrecision2(((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).Gold[j], 100), Images.gold));
/*      */ 
/*      */         
/*      */         }
/* 1679 */         else if (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).MonthlyLegacy != null) {
/* 1680 */           toSort.add(new Button_Advantage3(0, 0, ((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id, j, Game.lang
/* 1681 */                 .get("MonthlyLegacy"), (
/* 1682 */                 (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).MonthlyLegacy[j] > 0.0F) ? "+" : "") + CFG.getPrecision2(((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).MonthlyLegacy[j], 100), Images.legacy));
/*      */ 
/*      */         
/*      */         }
/* 1686 */         else if (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).IncomeProduction != null) {
/* 1687 */           toSort.add(new Button_Advantage3(0, 0, ((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id, j, Game.lang
/* 1688 */                 .get("IncomeProduction"), (
/* 1689 */                 (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).IncomeProduction[j] > 0.0F) ? "+" : "") + CFG.getPrecision2(((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).IncomeProduction[j], 10) + "%", Images.goods));
/*      */ 
/*      */         
/*      */         }
/* 1693 */         else if (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).ProductionEfficiency != null) {
/* 1694 */           toSort.add(new Button_Advantage3(0, 0, ((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id, j, Game.lang
/* 1695 */                 .get("ProductionEfficiency"), (
/* 1696 */                 (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).ProductionEfficiency[j] > 0.0F) ? "+" : "") + CFG.getPrecision2(((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).ProductionEfficiency[j], 10) + "%", Images.goods));
/*      */ 
/*      */         
/*      */         }
/* 1700 */         else if (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).InvestInEconomyCost != null) {
/* 1701 */           toSort.add(new Button_Advantage3(0, 0, ((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id, j, Game.lang
/* 1702 */                 .get("InvestInEconomyCost"), (
/* 1703 */                 (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).InvestInEconomyCost[j] > 0.0F) ? "+" : "") + CFG.getPrecision2(((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).InvestInEconomyCost[j] * 100.0F, 10) + "%", Game_Calendar.IMG_ECONOMY_UP));
/*      */ 
/*      */         
/*      */         }
/* 1707 */         else if (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).IncreaseManpowerCost != null) {
/* 1708 */           toSort.add(new Button_Advantage3(0, 0, ((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id, j, Game.lang
/* 1709 */                 .get("IncreaseManpowerCost"), (
/* 1710 */                 (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).IncreaseManpowerCost[j] > 0.0F) ? "+" : "") + CFG.getPrecision2(((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).IncreaseManpowerCost[j], 10) + "%", Game_Calendar.IMG_MANPOWER_UP));
/*      */ 
/*      */         
/*      */         }
/* 1714 */         else if (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).IncreaseTaxEfficiencyCost != null) {
/* 1715 */           toSort.add(new Button_Advantage3(0, 0, ((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id, j, Game.lang
/* 1716 */                 .get("IncreaseTaxEfficiencyCost"), (
/* 1717 */                 (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).IncreaseTaxEfficiencyCost[j] > 0.0F) ? "+" : "") + CFG.getPrecision2(((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).IncreaseTaxEfficiencyCost[j] * 100.0F, 10) + "%", Images.taxUp));
/*      */ 
/*      */         
/*      */         }
/* 1721 */         else if (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).IncreaseGrowthRateCost != null) {
/* 1722 */           toSort.add(new Button_Advantage3(0, 0, ((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id, j, Game.lang
/* 1723 */                 .get("IncreaseGrowthRateCost"), (
/* 1724 */                 (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).IncreaseGrowthRateCost[j] > 0.0F) ? "+" : "") + CFG.getPrecision2(((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).IncreaseGrowthRateCost[j] * 100.0F, 10) + "%", Images.populationUp));
/*      */ 
/*      */         
/*      */         }
/* 1728 */         else if (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).DevelopInfrastructureCost != null) {
/* 1729 */           toSort.add(new Button_Advantage3(0, 0, ((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id, j, Game.lang
/* 1730 */                 .get("DevelopInfrastructureCost"), (
/* 1731 */                 (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).DevelopInfrastructureCost[j] > 0.0F) ? "+" : "") + CFG.getPrecision2(((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).DevelopInfrastructureCost[j] * 100.0F, 10) + "%", Images.infrastructure));
/*      */ 
/*      */         
/*      */         }
/* 1735 */         else if (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).GeneralAttack != null) {
/* 1736 */           toSort.add(new Button_Advantage3(0, 0, ((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id, j, Game.lang
/* 1737 */                 .get("GeneralsAttack"), (
/* 1738 */                 (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).GeneralAttack[j] > 0) ? "+" : "") + CFG.getPrecision2(((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).GeneralAttack[j], 1), Images.attack));
/*      */ 
/*      */         
/*      */         }
/* 1742 */         else if (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).GeneralDefense != null) {
/* 1743 */           toSort.add(new Button_Advantage3(0, 0, ((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id, j, Game.lang
/* 1744 */                 .get("GeneralsDefense"), (
/* 1745 */                 (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).GeneralDefense[j] > 0) ? "+" : "") + CFG.getPrecision2(((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).GeneralDefense[j], 1), Images.defense));
/*      */ 
/*      */         
/*      */         }
/* 1749 */         else if (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).UnitsAttack != null) {
/* 1750 */           toSort.add(new Button_Advantage3(0, 0, ((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id, j, Game.lang
/* 1751 */                 .get("UnitsAttack"), (
/* 1752 */                 (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).UnitsAttack[j] > 0) ? "+" : "") + CFG.getPrecision2(((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).UnitsAttack[j], 1), Images.attack));
/*      */ 
/*      */         
/*      */         }
/* 1756 */         else if (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).UnitsDefense != null) {
/* 1757 */           toSort.add(new Button_Advantage3(0, 0, ((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id, j, Game.lang
/* 1758 */                 .get("UnitsDefense"), (
/* 1759 */                 (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).UnitsDefense[j] > 0) ? "+" : "") + CFG.getPrecision2(((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).UnitsDefense[j], 1), Images.defense));
/*      */ 
/*      */         
/*      */         }
/* 1763 */         else if (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).MaxMorale != null) {
/* 1764 */           toSort.add(new Button_Advantage3(0, 0, ((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id, j, Game.lang
/* 1765 */                 .get("MaxMorale"), (
/* 1766 */                 (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).MaxMorale[j] > 0.0F) ? "+" : "") + CFG.getPrecision2(((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).MaxMorale[j] * 100.0F, 10) + "%", Images.morale));
/*      */ 
/*      */         
/*      */         }
/* 1770 */         else if (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).ArmyMovementSpeed != null) {
/* 1771 */           toSort.add(new Button_Advantage3(0, 0, ((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id, j, Game.lang
/* 1772 */                 .get("ArmyMovementSpeed"), (
/* 1773 */                 (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).ArmyMovementSpeed[j] > 0.0F) ? "+" : "") + CFG.getPrecision2(((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).ArmyMovementSpeed[j], 10) + "%", Images.movementSpeed));
/*      */ 
/*      */         
/*      */         }
/* 1777 */         else if (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).SiegeEffectiveness != null) {
/* 1778 */           toSort.add(new Button_Advantage3(0, 0, ((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id, j, Game.lang
/* 1779 */                 .get("SiegeEffectiveness"), (
/* 1780 */                 (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).SiegeEffectiveness[j] > 0.0F) ? "+" : "") + CFG.getPrecision2(((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).SiegeEffectiveness[j] * 100.0F, 10) + "%", Images.siege));
/*      */ 
/*      */         
/*      */         }
/* 1784 */         else if (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).ImproveRelationsModifier != null) {
/* 1785 */           toSort.add(new Button_Advantage3(0, 0, ((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id, j, Game.lang
/* 1786 */                 .get("ImproveRelationsModifier"), (
/* 1787 */                 (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).ImproveRelationsModifier[j] > 0.0F) ? "+" : "") + CFG.getPrecision2(((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).ImproveRelationsModifier[j], 10) + "%", Images.relations));
/*      */ 
/*      */         
/*      */         }
/* 1791 */         else if (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).IncomeFromVassals != null) {
/* 1792 */           toSort.add(new Button_Advantage3(0, 0, ((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id, j, Game.lang
/* 1793 */                 .get("IncomeFromVassals"), (
/* 1794 */                 (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).IncomeFromVassals[j] > 0.0F) ? "+" : "") + CFG.getPrecision2(((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).IncomeFromVassals[j] * 100.0F, 10) + "%", Images.vassal));
/*      */ 
/*      */         
/*      */         }
/* 1798 */         else if (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).LoanInterest != null) {
/* 1799 */           toSort.add(new Button_Advantage3(0, 0, ((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id, j, Game.lang
/* 1800 */                 .get("LoanInterest"), (
/* 1801 */                 (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).LoanInterest[j] > 0.0F) ? "+" : "") + CFG.getPrecision2(((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).LoanInterest[j], 10) + "%", Images.loan));
/*      */ 
/*      */         
/*      */         }
/* 1805 */         else if (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).DiplomacyPoints != null) {
/* 1806 */           toSort.add(new Button_Advantage3(0, 0, ((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id, j, Game.lang
/* 1807 */                 .get("DiplomacyPoints"), (
/* 1808 */                 (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).DiplomacyPoints[j] > 0.0F) ? "+" : "") + CFG.getPrecision2(((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).DiplomacyPoints[j] * 100.0F, 10) + "%", Images.diplomacy));
/*      */ 
/*      */         
/*      */         }
/* 1812 */         else if (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).RecruitmentTime != null) {
/* 1813 */           toSort.add(new Button_Advantage3(0, 0, ((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id, j, Game.lang
/* 1814 */                 .get("RecruitmentTime"), (
/* 1815 */                 (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).RecruitmentTime[j] > 0.0F) ? "+" : "") + CFG.getPrecision2(((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).RecruitmentTime[j], 10) + "%", Game_Calendar.IMG_MANPOWER_TIME));
/*      */ 
/*      */         
/*      */         }
/* 1819 */         else if (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).RecruitArmyCost != null) {
/* 1820 */           toSort.add(new Button_Advantage3(0, 0, ((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id, j, Game.lang
/* 1821 */                 .get("ArmyRecruitmentCost"), (
/* 1822 */                 (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).RecruitArmyCost[j] > 0.0F) ? "+" : "") + CFG.getPrecision2(((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).RecruitArmyCost[j], 10) + "%", Images.gold));
/*      */ 
/*      */         
/*      */         }
/* 1826 */         else if (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).RecruitArmyFirstLineCost != null) {
/* 1827 */           toSort.add(new Button_Advantage3(0, 0, ((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id, j, Game.lang
/* 1828 */                 .get("FirstLineArmyRecruitmentCost"), (
/* 1829 */                 (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).RecruitArmyFirstLineCost[j] > 0.0F) ? "+" : "") + CFG.getPrecision2(((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).RecruitArmyFirstLineCost[j], 10) + "%", Images.gold));
/*      */ 
/*      */         
/*      */         }
/* 1833 */         else if (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).RecruitArmySecondLineCost != null) {
/* 1834 */           toSort.add(new Button_Advantage3(0, 0, ((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id, j, Game.lang
/* 1835 */                 .get("SecondLineArmyRecruitmentCost"), (
/* 1836 */                 (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).RecruitArmySecondLineCost[j] > 0.0F) ? "+" : "") + CFG.getPrecision2(((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).RecruitArmySecondLineCost[j], 10) + "%", Images.gold));
/*      */ 
/*      */         
/*      */         }
/* 1840 */         else if (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).ArmyMaintenance != null) {
/* 1841 */           toSort.add(new Button_Advantage3(0, 0, ((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id, j, Game.lang
/* 1842 */                 .get("ArmyMaintenance"), (
/* 1843 */                 (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).ArmyMaintenance[j] > 0.0F) ? "+" : "") + CFG.getPrecision2(((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).ArmyMaintenance[j], 10) + "%", Images.armyMaintenance));
/*      */ 
/*      */         
/*      */         }
/* 1847 */         else if (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).CoreCost != null) {
/* 1848 */           toSort.add(new Button_Advantage3(0, 0, ((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id, j, Game.lang
/* 1849 */                 .get("CoreConstruction"), (
/* 1850 */                 (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).CoreCost[j] > 0.0F) ? "+" : "") + CFG.getPrecision2(((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).CoreCost[j], 10) + "%", Images.core));
/*      */ 
/*      */         
/*      */         }
/* 1854 */         else if (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).ReligionCost != null) {
/* 1855 */           toSort.add(new Button_Advantage3(0, 0, ((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id, j, Game.lang
/* 1856 */                 .get("ReligionConversionCost"), (
/* 1857 */                 (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).ReligionCost[j] > 0.0F) ? "+" : "") + CFG.getPrecision2(((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).ReligionCost[j], 10) + "%", Images.religion));
/*      */ 
/*      */         
/*      */         }
/* 1861 */         else if (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).MaxNumOfAlliances != null) {
/* 1862 */           toSort.add(new Button_Advantage3(0, 0, ((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id, j, Game.lang
/* 1863 */                 .get("MaxNumOfAlliances"), (
/* 1864 */                 (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).MaxNumOfAlliances[j] > 0) ? "+" : "") + CFG.getPrecision2(((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).MaxNumOfAlliances[j], 1), Images.alliance));
/*      */ 
/*      */         
/*      */         }
/* 1868 */         else if (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).AdvisorMaxLevel != null) {
/* 1869 */           toSort.add(new Button_Advantage3(0, 0, ((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id, j, Game.lang
/* 1870 */                 .get("MaximumAdvisorSkillLevel"), (
/* 1871 */                 (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).AdvisorMaxLevel[j] > 0) ? "+" : "") + CFG.getPrecision2(((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).AdvisorMaxLevel[j], 1), Images.skill));
/*      */ 
/*      */         
/*      */         }
/* 1875 */         else if (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).AdvisorPoolSize != null) {
/* 1876 */           toSort.add(new Button_Advantage3(0, 0, ((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id, j, Game.lang
/* 1877 */                 .get("AdvisorPool"), (
/* 1878 */                 (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).AdvisorPoolSize[j] > 0) ? "+" : "") + CFG.getPrecision2(((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).AdvisorPoolSize[j], 1), Images.council));
/*      */ 
/*      */         
/*      */         }
/* 1882 */         else if (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).MaxNumberOfLoans != null) {
/* 1883 */           toSort.add(new Button_Advantage3(0, 0, ((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id, j, Game.lang
/* 1884 */                 .get("MaximumNumberOfLoans"), (
/* 1885 */                 (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).MaxNumberOfLoans[j] > 0) ? "+" : "") + CFG.getPrecision2(((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).MaxNumberOfLoans[j], 1), Images.loan));
/*      */ 
/*      */         
/*      */         }
/* 1889 */         else if (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).MaximumLevelOfTheMilitaryAcademyForGenerals != null) {
/* 1890 */           toSort.add(new Button_Advantage3(0, 0, ((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id, j, Game.lang
/* 1891 */                 .get("MaximumLevelOfTheMilitaryAcademyForGenerals"), (
/* 1892 */                 (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).MaximumLevelOfTheMilitaryAcademyForGenerals[j] > 0) ? "+" : "") + CFG.getPrecision2(((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).MaximumLevelOfTheMilitaryAcademyForGenerals[j], 1), Images.general));
/*      */ 
/*      */         
/*      */         }
/* 1896 */         else if (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).MaximumLevelOfTheMilitaryAcademy != null) {
/* 1897 */           toSort.add(new Button_Advantage3(0, 0, ((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id, j, Game.lang
/* 1898 */                 .get("MaximumLevelOfTheMilitaryAcademy"), (
/* 1899 */                 (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).MaximumLevelOfTheMilitaryAcademy[j] > 0) ? "+" : "") + CFG.getPrecision2(((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).MaximumLevelOfTheMilitaryAcademy[j], 1), Game_Calendar.IMG_MANPOWER));
/*      */ 
/*      */         
/*      */         }
/* 1903 */         else if (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).MaximumLevelOfTheSupremeCourt != null) {
/* 1904 */           toSort.add(new Button_Advantage3(0, 0, ((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id, j, Game.lang
/* 1905 */                 .get("MaximumLevelOfTheSupremeCourt"), (
/* 1906 */                 (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).MaximumLevelOfTheSupremeCourt[j] > 0) ? "+" : "") + CFG.getPrecision2(((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).MaximumLevelOfTheSupremeCourt[j], 1), Images.stability));
/*      */ 
/*      */         
/*      */         }
/* 1910 */         else if (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).MaximumLevelOfCapitalCity != null) {
/* 1911 */           toSort.add(new Button_Advantage3(0, 0, ((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id, j, Game.lang
/* 1912 */                 .get("MaximumLevelOfCapitalCity"), (
/* 1913 */                 (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).MaximumLevelOfCapitalCity[j] > 0) ? "+" : "") + CFG.getPrecision2(((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).MaximumLevelOfCapitalCity[j], 1), Images.capital));
/*      */ 
/*      */         
/*      */         }
/* 1917 */         else if (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).AggressiveExpansion != null) {
/* 1918 */           toSort.add(new Button_Advantage3(0, 0, ((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id, j, Game.lang
/* 1919 */                 .get("AggressiveExpansion"), (
/* 1920 */                 (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).AggressiveExpansion[j] > 0.0F) ? "+" : "") + CFG.getPrecision2(((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).AggressiveExpansion[j], 10) + "%", Images.war));
/*      */ 
/*      */         
/*      */         }
/* 1924 */         else if (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).DiseaseDeathRate != null) {
/* 1925 */           toSort.add(new Button_Advantage3(0, 0, ((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id, j, Game.lang
/* 1926 */                 .get("DiseasesDeathRate"), (
/* 1927 */                 (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).DiseaseDeathRate[j] > 0.0F) ? "+" : "") + CFG.getPrecision2(((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).DiseaseDeathRate[j] * 100.0F, 10) + "%", Images.disease));
/*      */ 
/*      */         
/*      */         }
/* 1931 */         else if (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).ManpowerRecoveryFromADisbandedArmy != null) {
/* 1932 */           toSort.add(new Button_Advantage3(0, 0, ((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id, j, Game.lang
/* 1933 */                 .get("ManpowerRecoveryFromADisbandedArmy"), (
/* 1934 */                 (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).ManpowerRecoveryFromADisbandedArmy[j] > 0.0F) ? "+" : "") + CFG.getPrecision2(((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).ManpowerRecoveryFromADisbandedArmy[j] * 100.0F, 10) + "%", Game_Calendar.IMG_MANPOWER_DISBAND));
/*      */ 
/*      */         
/*      */         }
/* 1938 */         else if (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).AdvisorCost != null) {
/* 1939 */           toSort.add(new Button_Advantage3(0, 0, ((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id, j, Game.lang
/* 1940 */                 .get("AdvisorCost"), (
/* 1941 */                 (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).AdvisorCost[j] > 0.0F) ? "+" : "") + CFG.getPrecision2(((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).AdvisorCost[j] * 100.0F, 10) + "%", Images.council));
/*      */ 
/*      */         
/*      */         }
/* 1945 */         else if (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).GeneralCost != null) {
/* 1946 */           toSort.add(new Button_Advantage3(0, 0, ((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id, j, Game.lang
/* 1947 */                 .get("GeneralCost"), (
/* 1948 */                 (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).GeneralCost[j] > 0.0F) ? "+" : "") + CFG.getPrecision2(((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).GeneralCost[j] * 100.0F, 10) + "%", Images.general));
/*      */ 
/*      */         
/*      */         }
/* 1952 */         else if (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).Discipline != null) {
/* 1953 */           toSort.add(new Button_Advantage3(0, 0, ((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id, j, Game.lang
/* 1954 */                 .get("Discipline"), (
/* 1955 */                 (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).Discipline[j] > 0.0F) ? "+" : "") + CFG.getPrecision2(((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).Discipline[j] * 100.0F, 10) + "%", Images.discipline));
/*      */ 
/*      */         
/*      */         }
/* 1959 */         else if (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).MaximumAmountOfGold != null) {
/* 1960 */           toSort.add(new Button_Advantage3(0, 0, ((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id, j, Game.lang
/* 1961 */                 .get("MaximumAmountOfGold"), (
/* 1962 */                 (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).MaximumAmountOfGold[j] > 0.0F) ? "+" : "") + CFG.getPrecision2(((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).MaximumAmountOfGold[j], 10), Images.gold));
/*      */ 
/*      */         
/*      */         }
/* 1966 */         else if (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).MaximumAmountOfGold_Percentage != null) {
/* 1967 */           toSort.add(new Button_Advantage3(0, 0, ((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id, j, Game.lang
/* 1968 */                 .get("MaximumAmountOfGold"), (
/* 1969 */                 (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).MaximumAmountOfGold_Percentage[j] > 0.0F) ? "+" : "") + CFG.getPrecision2(((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).MaximumAmountOfGold_Percentage[j] * 100.0F, 10) + "%", Images.gold));
/*      */ 
/*      */         
/*      */         }
/* 1973 */         else if (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).Loot != null) {
/* 1974 */           toSort.add(new Button_Advantage3(0, 0, ((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id, j, Game.lang
/* 1975 */                 .get("Loot"), (
/* 1976 */                 (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).Loot[j] > 0.0F) ? "+" : "") + CFG.getPrecision2(((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).Loot[j] * 100.0F, 10) + "%", Images.loot));
/*      */ 
/*      */         
/*      */         }
/* 1980 */         else if (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).BattleWidth != null) {
/* 1981 */           toSort.add(new Button_Advantage3(0, 0, ((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id, j, Game.lang
/* 1982 */                 .get("BattleWidth"), (
/* 1983 */                 (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).BattleWidth[j] > 0) ? "+" : "") + CFG.getPrecision2(((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).BattleWidth[j], 1), Images.battleWidth));
/*      */ 
/*      */         
/*      */         }
/* 1987 */         else if (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).RegimentsLimit != null) {
/* 1988 */           toSort.add(new Button_Advantage3(0, 0, ((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id, j, Game.lang
/* 1989 */                 .get("RegimentsLimit"), (
/* 1990 */                 (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).RegimentsLimit[j] > 0) ? "+" : "") + CFG.getPrecision2(((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).RegimentsLimit[j], 1), Images.regimentsLimit));
/*      */ 
/*      */         
/*      */         }
/* 1994 */         else if (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).AllCharactersLifeExpectancy != null) {
/* 1995 */           toSort.add(new Button_Advantage3(0, 0, ((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id, j, Game.lang
/* 1996 */                 .get("AllCharactersLifeExpectancy"), (
/* 1997 */                 (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).AllCharactersLifeExpectancy[j] > 0) ? "+" : "") + Game.lang.get("YearsX", ((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((CivilizationLegacy)(Game.getCiv(iCivID)).lAdvantages.get(i)).id)).AllCharactersLifeExpectancy[j]), Images.council));
/*      */         } 
/*      */       } 
/*      */     } 
/*      */ 
/*      */ 
/*      */     
/* 2004 */     return toSort;
/*      */   }
/*      */ 
/*      */   
/*      */   public void actionCloseMenu() {
/* 2009 */     super.actionCloseMenu();
/* 2010 */     InGame_Civ.actionOnClose();
/*      */   }
/*      */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusInGame\InGame_CivilizationAdvantages.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */