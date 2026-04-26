/*      */ package aoc.kingdoms.lukasz.menusInGame.Court;
/*      */ 
/*      */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*      */ import aoc.kingdoms.lukasz.jakowski.FileManager;
/*      */ import aoc.kingdoms.lukasz.jakowski.Game;
/*      */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*      */ import aoc.kingdoms.lukasz.jakowski.Game_Ages;
/*      */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*      */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*      */ import aoc.kingdoms.lukasz.map.FormableCivManager;
/*      */ import aoc.kingdoms.lukasz.map.province.ProvinceBorderManager;
/*      */ import aoc.kingdoms.lukasz.menu.Colors;
/*      */ import aoc.kingdoms.lukasz.menu.Menu;
/*      */ import aoc.kingdoms.lukasz.menu.MenuManager;
/*      */ import aoc.kingdoms.lukasz.menu_element.Empty;
/*      */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*      */ import aoc.kingdoms.lukasz.menu_element.Status;
/*      */ import aoc.kingdoms.lukasz.menu_element.button.ButtonCurrentSituation;
/*      */ import aoc.kingdoms.lukasz.menu_element.button.ButtonFlag_Formable;
/*      */ import aoc.kingdoms.lukasz.menu_element.button.ButtonIdeology_Court;
/*      */ import aoc.kingdoms.lukasz.menu_element.button.ButtonReligion2;
/*      */ import aoc.kingdoms.lukasz.menu_element.button.ButtonStatsRectIMG;
/*      */ import aoc.kingdoms.lukasz.menu_element.button.ButtonStatsRectIMG_Active_Click;
/*      */ import aoc.kingdoms.lukasz.menu_element.button.ButtonStatsRectIMG_Bonuses;
/*      */ import aoc.kingdoms.lukasz.menu_element.button.ButtonStatsRect_Active;
/*      */ import aoc.kingdoms.lukasz.menu_element.button.Button_Capital;
/*      */ import aoc.kingdoms.lukasz.menu_element.button.Button_MilitaryAcademy;
/*      */ import aoc.kingdoms.lukasz.menu_element.button.Button_MilitaryAcademyForGenerals;
/*      */ import aoc.kingdoms.lukasz.menu_element.button.Button_SupremeCourt;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Button_TextBonus;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Empty;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Image;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageFull;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle_BG;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Line;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG_Center;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG_Clear;
/*      */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG;
/*      */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG_ID_FlagCiv_SpecialEmpty;
/*      */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG_RulerTitle;
/*      */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_Title_Diplomacy;
/*      */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_Title_v2;
/*      */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_Title_v2Center;
/*      */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_Title_v2_TextLR;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Budget.InGame_Budget;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Civ.InGame_Civ;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Diplomacy.InGame_FormCiv;
/*      */ import aoc.kingdoms.lukasz.menusInGame.InGame_Generals;
/*      */ import aoc.kingdoms.lukasz.menusInGame.InGame_MoveCapital_PopUp;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Info.InGame_Info;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Province.InGame_ProvinceInfo;
/*      */ import aoc.kingdoms.lukasz.menusInGame.RecruitArmy.InGame_RecruitArmy;
/*      */ import aoc.kingdoms.lukasz.textures.Image;
/*      */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*      */ import aoc.kingdoms.lukasz.textures.Images;
/*      */ import com.badlogic.gdx.graphics.Color;
/*      */ import com.badlogic.gdx.graphics.Texture;
/*      */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*      */ import java.util.ArrayList;
/*      */ import java.util.List;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ public class InGame_Court_Government
/*      */   extends Menu
/*      */ {
/*   78 */   public static List<Image> lFlags = new ArrayList<>();
/*      */   
/*      */   public static boolean reloadFlags = true;
/*   81 */   public static int modeID = 1;
/*      */   
/*      */   public InGame_Court_Government() {
/*   84 */     List<MenuElement> menuElements = new ArrayList<>();
/*      */     
/*   86 */     int paddingLeft = Images.boxTitleBORDERWIDTH + CFG.PADDING;
/*   87 */     int paddingLeft2 = Images.boxTitleBORDERWIDTH + CFG.PADDING * 2;
/*      */     
/*   89 */     int menuWidth = ImageManager.getImage(Images.insideTop500).getWidth();
/*      */ 
/*      */     
/*   92 */     int menuX = InGame_CourtOptions2.getOtherMenuPosX();
/*   93 */     int menuY = ImageManager.getImage(Images.flagBG).getHeight() + Renderer.boxBGExtraY + CFG.PADDING;
/*      */     
/*   95 */     int buttonYPadding = CFG.PADDING * 2;
/*   96 */     int buttonX = Images.boxTitleBORDERWIDTH;
/*   97 */     int buttonY = 0;
/*      */     
/*   99 */     int buttonH = CFG.isDesktop() ? CFG.BUTTON_HEIGHT3 : CFG.BUTTON_HEIGHT2;
/*  100 */     int statH = (Button_Capital.getButtonHeight() - CFG.PADDING * 2) / 3;
/*      */     
/*  102 */     int c0W = (int)((menuWidth - Images.boxTitleBORDERWIDTH * 2 - CFG.PADDING * 5) / 2.0F);
/*      */     
/*  104 */     int c1W = (int)(((menuWidth - Images.boxTitleBORDERWIDTH * 2 - CFG.PADDING * 5) * 3) / 5.0F);
/*  105 */     int c1W2 = menuWidth - Images.boxTitleBORDERWIDTH * 2 - CFG.PADDING * 5 - c1W;
/*      */     
/*  107 */     int maxIconW = ImageManager.getImage(Images.gold).getWidth();
/*      */     
/*  109 */     menuElements.add(new Text_Title_Diplomacy(Game.lang.get("Government"), Images.boxTitleBORDERWIDTH, buttonY, (menuWidth - Images.boxTitleBORDERWIDTH * 2) / 2, CFG.BUTTON_HEIGHT4, (modeID == 0))
/*      */         {
/*      */           public void actionElement() {
/*  112 */             if (InGame_Court_Government.modeID == 0) {
/*  113 */               InGame_Court_Government.modeID = 1;
/*      */             } else {
/*      */               
/*  116 */               InGame_Court_Government.modeID = 0;
/*      */             } 
/*      */             
/*  119 */             InGame_Court.iActiveCivID = Game.player.iCivID;
/*  120 */             Game.menuManager.rebuildInGame_Government_SavePos();
/*  121 */             Game.menuManager.setVisibleInGame_Court(true);
/*  122 */             InGame_Court.lTime = 0L;
/*      */             
/*  124 */             Game.setRegroupArmyMode(false);
/*      */           }
/*      */ 
/*      */           
/*      */           public void buildElementHover() {
/*  129 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  130 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */             
/*  132 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(getText(), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/*  133 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.government, CFG.PADDING, 0));
/*  134 */             nElements.add(new MenuElement_HoverElement(nData));
/*  135 */             nData.clear();
/*      */             
/*  137 */             this.menuElementHover = new MenuElement_Hover(nElements, true);
/*      */           }
/*      */ 
/*      */           
/*      */           public int getSFX() {
/*  142 */             return Game.soundsManager.getTab();
/*      */           }
/*      */         });
/*  145 */     menuElements.add(new Text_Title_Diplomacy(Game.lang.get("Capital"), Images.boxTitleBORDERWIDTH + (menuWidth - Images.boxTitleBORDERWIDTH * 2) / 2, buttonY, (menuWidth - Images.boxTitleBORDERWIDTH * 2) / 2, CFG.BUTTON_HEIGHT4, (modeID == 1))
/*      */         {
/*      */           public void actionElement() {
/*  148 */             if (InGame_Court_Government.modeID == 0) {
/*  149 */               InGame_Court_Government.modeID = 1;
/*      */             } else {
/*      */               
/*  152 */               InGame_Court_Government.modeID = 0;
/*      */             } 
/*      */             
/*  155 */             InGame_Court.iActiveCivID = Game.player.iCivID;
/*  156 */             Game.menuManager.rebuildInGame_Government_SavePos();
/*  157 */             Game.menuManager.setVisibleInGame_Court(true);
/*  158 */             InGame_Court.lTime = 0L;
/*      */             
/*  160 */             Game.setRegroupArmyMode(false);
/*      */           }
/*      */ 
/*      */           
/*      */           public void buildElementHover() {
/*  165 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  166 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */             
/*  168 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(getText(), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/*  169 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.capital, CFG.PADDING, 0));
/*  170 */             nElements.add(new MenuElement_HoverElement(nData));
/*  171 */             nData.clear();
/*      */             
/*  173 */             this.menuElementHover = new MenuElement_Hover(nElements, true);
/*      */           }
/*      */ 
/*      */           
/*      */           public int getSFX() {
/*  178 */             return Game.soundsManager.getTab();
/*      */           }
/*      */         });
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  188 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*  189 */     buttonX = paddingLeft;
/*      */     
/*  191 */     buttonX += Button_Capital.getButtonHeight() + CFG.PADDING;
/*      */     
/*  193 */     if (modeID == 0) {
/*  194 */       buttonY += CFG.PADDING;
/*  195 */       int buttonBGY = buttonY - CFG.PADDING;
/*      */       
/*  197 */       List<MenuElement> nElementsBonuses = Game.ideologiesManager.getMenuElements(Game.getCiv(Game.player.iCivID).getIdeologyID(), buttonX, buttonY, menuWidth - paddingLeft - buttonX, statH);
/*      */       int i;
/*  199 */       for (i = 0; i < nElementsBonuses.size(); i++) {
/*  200 */         if (i > 2) {
/*  201 */           ((MenuElement)nElementsBonuses.get(i)).setPosX(paddingLeft);
/*  202 */           ((MenuElement)nElementsBonuses.get(i)).setWidth(menuWidth - paddingLeft * 2);
/*      */         } 
/*      */         
/*  205 */         menuElements.add(nElementsBonuses.get(i));
/*      */       } 
/*      */       
/*  208 */       menuElements.add(new ButtonIdeology_Court(Game.getCiv(Game.player.iCivID).getIdeologyID(), paddingLeft, buttonY, 
/*      */             
/*  210 */             Button_Capital.getButtonHeight(), Button_Capital.getButtonHeight())
/*      */           {
/*      */             public void buildElementHover()
/*      */             {
/*  214 */               this.menuElementHover = Game.ideologiesManager.getHoverIdeology(Game.getCiv(Game.player.iCivID).getIdeologyID(), true, false);
/*      */             }
/*      */ 
/*      */             
/*      */             public void actionElement() {
/*  219 */               if (Game.menuManager.getVisibleInGame_PopUp() && MenuManager.IN_GAME_POP_UP_MENU_ID == 10) {
/*  220 */                 Game.menuManager.setVisibleInGame_PopUp(false);
/*      */               } else {
/*      */                 
/*  223 */                 Game.menuManager.rebuildInGame_ChangeIdeology();
/*      */               } 
/*      */             }
/*      */           });
/*      */       
/*  228 */       buttonY = 0; int iSize;
/*  229 */       for (i = 0, iSize = menuElements.size(); i < iSize; i++) {
/*  230 */         buttonY = Math.max(buttonY, ((MenuElement)menuElements.get(i)).getPosY() + ((MenuElement)menuElements.get(i)).getHeight());
/*      */       }
/*  232 */       buttonY += CFG.PADDING;
/*  233 */       buttonX = paddingLeft;
/*      */       
/*  235 */       menuElements.add(new Text_StaticBG_ID_FlagCiv_SpecialEmpty(CFG.PADDING + Images.boxTitleBORDERWIDTH, buttonBGY, menuWidth - (CFG.PADDING + Images.boxTitleBORDERWIDTH) * 2, buttonY - buttonBGY));
/*  236 */       buttonY += CFG.PADDING;
/*      */ 
/*      */ 
/*      */       
/*  240 */       menuElements.add(new Text_Title_v2_TextLR(Game.lang.get("Religion"), CFG.BUTTON_WIDTH / 4, Images.boxTitleBORDERWIDTH, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 4, ""));
/*  241 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */       
/*  243 */       buttonX = paddingLeft;
/*  244 */       buttonX += Button_Capital.getButtonHeight() + CFG.PADDING;
/*      */       
/*  246 */       buttonY += CFG.PADDING;
/*  247 */       buttonBGY = buttonY - CFG.PADDING;
/*      */       
/*  249 */       nElementsBonuses.clear();
/*  250 */       nElementsBonuses = Game.religionManager.getMenuElements(Game.getCiv(Game.player.iCivID).getReligionID(), buttonX, buttonY, menuWidth - paddingLeft - buttonX, statH);
/*      */       
/*  252 */       if (nElementsBonuses.isEmpty()) {
/*  253 */         menuElements.add(new Text_StaticBG(Game.lang.get("None"), CFG.FONT_REGULAR, -1, buttonX, buttonY, menuWidth - paddingLeft - buttonX, Button_Capital.getButtonHeight() * 3 / 5));
/*      */       }
/*  255 */       else if (nElementsBonuses.size() == 1) {
/*  256 */         ((MenuElement)nElementsBonuses.get(0)).setHeight(Button_Capital.getButtonHeight() * 3 / 5);
/*  257 */         menuElements.add(nElementsBonuses.get(0));
/*      */       } else {
/*      */         
/*  260 */         for (i = 0; i < nElementsBonuses.size(); i++) {
/*  261 */           if (i > 2) {
/*  262 */             ((MenuElement)nElementsBonuses.get(i)).setPosX(paddingLeft);
/*  263 */             ((MenuElement)nElementsBonuses.get(i)).setWidth(menuWidth - paddingLeft * 2);
/*      */           } 
/*      */           
/*  266 */           menuElements.add(nElementsBonuses.get(i));
/*      */         } 
/*      */       } 
/*      */       
/*  270 */       menuElements.add(new ButtonReligion2(Game.getCiv(Game.player.iCivID).getReligionID(), paddingLeft, buttonY, 
/*      */             
/*  272 */             Button_Capital.getButtonHeight(), Button_Capital.getButtonHeight() * 3 / 5)
/*      */           {
/*      */             public void actionElement()
/*      */             {
/*  276 */               if (Game.menuManager.getVisibleInGame_PopUp() && MenuManager.IN_GAME_POP_UP_MENU_ID == 49) {
/*  277 */                 Game.menuManager.setVisibleInGame_PopUp(false);
/*      */               } else {
/*      */                 
/*  280 */                 Game.menuManager.rebuildInGame_ChangeReligion();
/*      */               } 
/*      */             }
/*      */ 
/*      */             
/*      */             public void buildElementHover() {
/*  286 */               this.menuElementHover = Game.religionManager.getHoverReligion(this.religionID, Game.player.iCivID);
/*      */             }
/*      */           });
/*      */       
/*  290 */       buttonY = 0;
/*  291 */       for (i = 0, iSize = menuElements.size(); i < iSize; i++) {
/*  292 */         buttonY = Math.max(buttonY, ((MenuElement)menuElements.get(i)).getPosY() + ((MenuElement)menuElements.get(i)).getHeight());
/*      */       }
/*  294 */       buttonY += CFG.PADDING;
/*  295 */       buttonX = paddingLeft;
/*      */       
/*  297 */       menuElements.add(new Text_StaticBG_ID_FlagCiv_SpecialEmpty(CFG.PADDING + Images.boxTitleBORDERWIDTH, buttonBGY, menuWidth - (CFG.PADDING + Images.boxTitleBORDERWIDTH) * 2, buttonY - buttonBGY));
/*  298 */       buttonY += CFG.PADDING;
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  303 */       menuElements.add(new Text_Title_v2_TextLR(Game.lang.get("Stability"), CFG.BUTTON_WIDTH / 4, Images.boxTitleBORDERWIDTH, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 4, ""));
/*  304 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */       
/*  306 */       buttonX = paddingLeft;
/*      */ 
/*      */       
/*  309 */       menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang.get("CivilizationStability") + ": ", "" + CFG.getPrecision2((1.0F - (Game.getCiv(Game.player.iCivID)).civStability_LostFrom100) * 100.0F, 100) + "%", Images.civStability, buttonX, buttonY, menuWidth - paddingLeft * 2, buttonH, ImageManager.getImage(Images.capital).getWidth() + CFG.PADDING * 2) {
/*  310 */             float value = 0.0F;
/*      */ 
/*      */             
/*      */             public void setIsHovered(boolean isHovered) {
/*  314 */               super.setIsHovered(isHovered);
/*      */               
/*  316 */               if (CFG.isDesktop()) {
/*  317 */                 if (isHovered) {
/*  318 */                   if (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_DEFAULT) {
/*  319 */                     Game.mapModes.setActiveViewID(Game.mapModes.MODE_CIV_STABILITY_HOVER);
/*      */                   }
/*      */                 }
/*  322 */                 else if (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_CIV_STABILITY_HOVER) {
/*  323 */                   Game.mapModes.setActiveViewID(Game.mapModes.MODE_DEFAULT);
/*      */                 } 
/*      */               }
/*      */             }
/*      */             
/*      */             public void actionElement() {
/*      */               int i;
/*  330 */               for (i = 0; i < Game.getCiv(Game.player.iCivID).getNumOfProvinces(); i++) {
/*  331 */                 if (!(Game.getProvince(Game.getCiv(Game.player.iCivID).getProvinceID(i))).haveACore && (Game.getProvince(Game.getCiv(Game.player.iCivID).getProvinceID(i))).coreCreation == null) {
/*  332 */                   InGame_CourtOptions2.actionCores(InGame_CourtOptions2.idCores);
/*      */                   
/*      */                   return;
/*      */                 } 
/*      */               } 
/*  337 */               for (i = 0; i < Game.getCiv(Game.player.iCivID).getNumOfProvinces(); i++) {
/*  338 */                 if (Game.getProvince(Game.getCiv(Game.player.iCivID).getProvinceID(i)).getReligion() != Game.getCiv(Game.player.iCivID).getReligionID() && (Game.getProvince(Game.getCiv(Game.player.iCivID).getProvinceID(i))).religionConversion == null) {
/*  339 */                   InGame_CourtOptions2.actionReligion(InGame_CourtOptions2.idReligion);
/*      */                   return;
/*      */                 } 
/*      */               } 
/*      */             }
/*      */ 
/*      */             
/*      */             public void buildElementHover() {
/*  347 */               this.menuElementHover = InGame_Civ.getHover_CivStability(Game.player.iCivID);
/*      */             }
/*      */ 
/*      */             
/*      */             public Color getColorBonus() {
/*  352 */               if ((Game.getCiv(Game.player.iCivID)).civStability_LostFrom100 > 0.0F) {
/*  353 */                 return Colors.getColorNegative(false, getIsHovered());
/*      */               }
/*      */               
/*  356 */               return Colors.getColorPositive(false, getIsHovered());
/*      */             }
/*      */ 
/*      */             
/*      */             public String getTextToDraw() {
/*  361 */               if (this.value != (Game.getCiv(Game.player.iCivID)).civStability_LostFrom100) {
/*  362 */                 setText2("" + CFG.getPrecision2((1.0F - (Game.getCiv(Game.player.iCivID)).civStability_LostFrom100) * 100.0F, 100) + "%");
/*  363 */                 this.value = (Game.getCiv(Game.player.iCivID)).civStability_LostFrom100;
/*      */               } 
/*      */               
/*  366 */               return super.getTextToDraw();
/*      */             }
/*      */           });
/*  369 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */       
/*  371 */       menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang.get("WarWeariness") + ": ", "" + CFG.getPrecision2(Game.getCiv(Game.player.iCivID).getWarWeariness(), 100) + "%", Images.weariness, buttonX, buttonY, c1W, buttonH, ImageManager.getImage(Images.capital).getWidth() + CFG.PADDING * 2) {
/*  372 */             float value = 0.0F;
/*      */ 
/*      */ 
/*      */             
/*      */             public void actionElement() {}
/*      */ 
/*      */ 
/*      */             
/*      */             public void buildElementHover() {
/*  381 */               this.menuElementHover = InGame_Civ.getHover_WarWeariness(Game.player.iCivID, false);
/*      */             }
/*      */ 
/*      */             
/*      */             public Color getColorBonus() {
/*  386 */               if (Game.getCiv(Game.player.iCivID).getWarWeariness() < 0.01F) {
/*  387 */                 return Colors.getColorPositive(false, getIsHovered());
/*      */               }
/*      */               
/*  390 */               return Colors.getColorNegative(false, getIsHovered());
/*      */             }
/*      */ 
/*      */             
/*      */             public String getTextToDraw() {
/*  395 */               if (this.value != Game.getCiv(Game.player.iCivID).getWarWeariness()) {
/*  396 */                 setText2("" + CFG.getPrecision2(Game.getCiv(Game.player.iCivID).getWarWeariness(), 100) + "%");
/*  397 */                 this.value = Game.getCiv(Game.player.iCivID).getWarWeariness();
/*      */               } 
/*      */               
/*  400 */               return super.getTextToDraw();
/*      */             }
/*      */           });
/*  403 */       buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*      */       
/*  405 */       menuElements.add(new ButtonStatsRect_Active(Game.lang.get("Reduce"), buttonX, buttonY, c1W2, buttonH)
/*      */           {
/*      */             public void actionElement() {
/*  408 */               if ((Game.getCiv(Game.player.iCivID)).fLegacy < GameValues.warWeariness.WW_REDUCE_COST_LEGACY) {
/*  409 */                 Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientLegacy") + ": ", CFG.getPrecision2(GameValues.warWeariness.WW_REDUCE_COST_LEGACY, 100), Images.legacy);
/*      */               }
/*  411 */               else if ((Game.getCiv(Game.player.iCivID)).fGold < GameValues.warWeariness.WW_REDUCE_COST_GOLD) {
/*  412 */                 Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientGold") + ": ", CFG.getPrecision2(GameValues.warWeariness.WW_REDUCE_COST_GOLD, 100), Images.gold);
/*      */               }
/*  414 */               else if (Game.getCiv(Game.player.iCivID).getWarWeariness() < 0.01F) {
/*  415 */                 Game.menuManager.addToastInsufficient(Game.lang.get("WarWeariness") + ": ", CFG.getPrecision2(Game.getCiv(Game.player.iCivID).getWarWeariness(), 1) + "%", Images.weariness);
/*      */               
/*      */               }
/*  418 */               else if (Game.getCiv(Game.player.iCivID).reduceWarWeariness()) {
/*  419 */                 Game.menuManager.addToastGold(Game.lang.get("Done"), Images.v);
/*      */               } 
/*      */             }
/*      */ 
/*      */ 
/*      */             
/*      */             public void buildElementHover() {
/*  426 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  427 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */               
/*  429 */               nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("Reduce") + ": ", Colors.HOVER_GOLD));
/*  430 */               nData.add(new MenuElement_HoverElement_Type_TextTitle_BG_Clear(Game.lang.get("WarWeariness"), Colors.HOVER_GOLD));
/*  431 */               nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.weariness, CFG.PADDING, 0));
/*  432 */               nElements.add(new MenuElement_HoverElement(nData));
/*  433 */               nData.clear();
/*      */               
/*  435 */               nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("WarWeariness") + ": ", CFG.getPrecision2(GameValues.warWeariness.WW_REDUCE, 100), Images.weariness, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_POSITIVE));
/*  436 */               nElements.add(new MenuElement_HoverElement(nData));
/*  437 */               nData.clear();
/*      */               
/*  439 */               nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Gold") + ": ", CFG.getPrecision2(GameValues.warWeariness.WW_REDUCE_COST_GOLD, 100), Images.gold, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_NEGATIVE));
/*  440 */               nElements.add(new MenuElement_HoverElement(nData));
/*  441 */               nData.clear();
/*      */               
/*  443 */               nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Legacy") + ": ", CFG.getPrecision2(GameValues.warWeariness.WW_REDUCE_COST_LEGACY, 100), Images.legacy, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_NEGATIVE));
/*  444 */               nElements.add(new MenuElement_HoverElement(nData));
/*  445 */               nData.clear();
/*      */               
/*  447 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*      */             }
/*      */           });
/*  450 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */ 
/*      */       
/*  453 */       buttonX = paddingLeft;
/*      */       
/*  455 */       menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang.get("AggressiveExpansion") + ": ", "" + CFG.getPrecision2(Game.getCiv(Game.player.iCivID).getAggressiveExpansion(), 100), Images.aggressiveExpansion, buttonX, buttonY, menuWidth - paddingLeft * 2, buttonH, ImageManager.getImage(Images.capital).getWidth() + CFG.PADDING * 2) {
/*  456 */             float value = 0.0F;
/*      */ 
/*      */ 
/*      */             
/*      */             public void actionElement() {}
/*      */ 
/*      */ 
/*      */             
/*      */             public void buildElementHover() {
/*  465 */               this.menuElementHover = InGame_Civ.getHover_AggressiveExpansion(Game.player.iCivID, false);
/*      */             }
/*      */ 
/*      */             
/*      */             public Color getColorBonus() {
/*  470 */               if (Game.getCiv(Game.player.iCivID).getAggressiveExpansion() < 0.01F) {
/*  471 */                 return Colors.getColorPositive(false, getIsHovered());
/*      */               }
/*      */               
/*  474 */               return Colors.getColorNegative(false, getIsHovered());
/*      */             }
/*      */ 
/*      */             
/*      */             public String getTextToDraw() {
/*  479 */               if (this.value != Game.getCiv(Game.player.iCivID).getAggressiveExpansion()) {
/*  480 */                 setText2("" + CFG.getPrecision2(Game.getCiv(Game.player.iCivID).getAggressiveExpansion(), 100));
/*  481 */                 this.value = Game.getCiv(Game.player.iCivID).getAggressiveExpansion();
/*      */               } 
/*      */               
/*  484 */               return super.getTextToDraw();
/*      */             }
/*      */           });
/*  487 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*  488 */       buttonX = Images.boxTitleBORDERWIDTH;
/*      */       
/*  490 */       buttonX = paddingLeft;
/*      */       
/*  492 */       List<Integer> revolution = Game.revolutionManager.getRevolutionaryProvinces_Sorted(Game.player.iCivID);
/*      */       
/*  494 */       String revTextRight = ((revolution.size() > 0) ? ("" + revolution.size()) : "") + " / " + Game.getCiv(Game.player.iCivID).getNumOfProvinces();
/*      */       
/*  496 */       menuElements.add(new Text_Title_v2_TextLR(Game.lang.get("RevolutionaryMovements"), CFG.BUTTON_WIDTH / 4, Images.boxTitleBORDERWIDTH, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 4, revTextRight));
/*  497 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */       
/*  499 */       if (revolution.size() > 0) {
/*  500 */         for (int j = 0; j < revolution.size() && j < GameValues.rebels.GOVERNMENT_VIEW_PROVINCES_UNREST_LIMIT; j++) {
/*  501 */           menuElements.add(new ButtonCurrentSituation(Game.getProvince(((Integer)revolution.get(j)).intValue()).getProvinceName(), Images.revolutionRisk, paddingLeft, buttonY, menuWidth - paddingLeft * 2 - CFG.PADDING - CFG.BUTTON_WIDTH, CFG.BUTTON_HEIGHT3, ImageManager.getImage(Images.gold).getWidth() + CFG.PADDING * 4, true)
/*      */               {
/*      */                 int id;
/*      */                 
/*      */                 public void buildElementHover() {
/*  506 */                   this.menuElementHover = InGame_ProvinceInfo.getHoverUnrest(this.id, true, true);
/*      */                 }
/*      */ 
/*      */                 
/*      */                 public void setCurrent(int nCurrent) {
/*  511 */                   this.id = nCurrent;
/*      */                 }
/*      */ 
/*      */                 
/*      */                 public void actionElement() {
/*  516 */                   if (InGame_ProvinceInfo.actionUnrest(this.id)) {
/*  517 */                     Game.menuManager.rebuildInGame_Government_SavePos();
/*      */                     
/*  519 */                     if (Game.menuManager.getVisibleInGame_PopUp() && MenuManager.IN_GAME_POP_UP_MENU_ID == 45) {
/*  520 */                       Game.menuManager.setVisibleInGame_PopUp(false);
/*      */                     }
/*      */                   } 
/*      */                 }
/*      */ 
/*      */                 
/*      */                 public void actionElementPPM() {
/*  527 */                   Game.mapCoords.centerToProvinceID(this.id);
/*      */                 }
/*      */               });
/*  530 */           ((MenuElement)menuElements.get(menuElements.size() - 1)).setCurrent(((Integer)revolution.get(j)).intValue());
/*      */           
/*  532 */           menuElements.add(new ButtonStatsRect_Active("" + CFG.getPrecision2(Game.getProvince(((Integer)revolution.get(j)).intValue()).getRevulutionaryRisk(), 100) + "%", menuWidth - paddingLeft - CFG.BUTTON_WIDTH, buttonY, CFG.BUTTON_WIDTH, CFG.BUTTON_HEIGHT3, CFG.FONT_BOLD_SMALL) {
/*      */                 int id;
/*  534 */                 float lastValue = 0.0F;
/*      */ 
/*      */                 
/*      */                 public String getTextToDraw() {
/*  538 */                   if (Game.getProvince(this.id).getRevulutionaryRisk() != this.lastValue) {
/*  539 */                     this.lastValue = Game.getProvince(this.id).getRevulutionaryRisk();
/*  540 */                     setText("" + CFG.getPrecision2(this.lastValue, 100) + "%");
/*      */                   } 
/*      */                   
/*  543 */                   return super.getTextToDraw();
/*      */                 }
/*      */ 
/*      */                 
/*      */                 public void buildElementHover() {
/*  548 */                   this.menuElementHover = InGame_ProvinceInfo.getHoverUnrest(this.id, true, true);
/*      */                 }
/*      */ 
/*      */                 
/*      */                 public void setCurrent(int nCurrent) {
/*  553 */                   this.id = nCurrent;
/*      */                 }
/*      */ 
/*      */                 
/*      */                 protected Color getColor(boolean isActive) {
/*  558 */                   return Colors.getColorNegative(isActive, getIsHovered());
/*      */                 }
/*      */ 
/*      */                 
/*      */                 public void actionElement() {
/*  563 */                   if (InGame_ProvinceInfo.actionUnrest(this.id)) {
/*  564 */                     Game.menuManager.rebuildInGame_Government_SavePos();
/*      */                     
/*  566 */                     if (Game.menuManager.getVisibleInGame_PopUp() && MenuManager.IN_GAME_POP_UP_MENU_ID == 45) {
/*  567 */                       Game.menuManager.setVisibleInGame_PopUp(false);
/*      */                     }
/*      */                   } 
/*      */                 }
/*      */ 
/*      */                 
/*      */                 public void actionElementPPM() {
/*  574 */                   Game.mapCoords.centerToProvinceID(this.id);
/*      */                 }
/*      */               });
/*  577 */           ((MenuElement)menuElements.get(menuElements.size() - 1)).setCurrent(((Integer)revolution.get(j)).intValue());
/*      */           
/*  579 */           buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */         } 
/*      */         
/*  582 */         if (revolution.size() > 2) {
/*  583 */           menuElements.add(new Text_StaticBG(Game.lang.get("More") + ": " + (revolution.size() - 2), CFG.FONT_REGULAR, -1, paddingLeft, buttonY, menuWidth - paddingLeft * 2, buttonH)
/*      */               {
/*      */                 public void actionElement() {
/*  586 */                   if (Game.menuManager.getVisibleInGame_PopUp() && MenuManager.IN_GAME_POP_UP_MENU_ID == 45) {
/*  587 */                     Game.menuManager.setVisibleInGame_PopUp(false);
/*      */                   } else {
/*  589 */                     Game.menuManager.setVisibleInGame_Court(false);
/*  590 */                     Game.menuManager.rebuildInGame_Revolutions();
/*      */                   } 
/*      */                 }
/*      */               });
/*  594 */           buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */         } 
/*      */       } else {
/*      */         
/*  598 */         menuElements.add(new Text_StaticBG(Game.lang.get("None"), CFG.FONT_REGULAR, -1, paddingLeft, buttonY, menuWidth - paddingLeft * 2, buttonH));
/*  599 */         buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */       } 
/*      */       
/*      */       try {
/*  603 */         List<Integer> occupiedProvinceByRebels = new ArrayList<>();
/*      */         
/*  605 */         for (int j = 0; j < Game.getCiv(Game.player.iCivID).getNumOfProvinces(); j++) {
/*  606 */           if (Game.getProvinceData(Game.getCiv(Game.player.iCivID).getProvinceID(j)).getOccupiedByCivID() < 0) {
/*  607 */             occupiedProvinceByRebels.add(Integer.valueOf(Game.getCiv(Game.player.iCivID).getProvinceID(j)));
/*      */           }
/*      */         } 
/*      */         
/*  611 */         revTextRight = occupiedProvinceByRebels.size() + " / " + Game.getCiv(Game.player.iCivID).getNumOfProvinces();
/*      */         
/*  613 */         menuElements.add(new Text_Title_v2_TextLR(Game.lang.get("Rebels") + ": " + Game.lang.get("OccupiedProvinces"), CFG.BUTTON_WIDTH / 4, Images.boxTitleBORDERWIDTH, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 4, revTextRight));
/*  614 */         buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */         
/*  616 */         if (occupiedProvinceByRebels.size() > 0) {
/*  617 */           List<Integer> sortedByLiberation = new ArrayList<>();
/*      */           
/*  619 */           List<Integer> occupiedProvinceLiberation = new ArrayList<>(); int k;
/*  620 */           for (k = 0; k < occupiedProvinceByRebels.size(); k++) {
/*  621 */             occupiedProvinceLiberation.add(Integer.valueOf(Game.revolutionManager.declareIndependence_TurnsLeft(((Integer)occupiedProvinceByRebels.get(k)).intValue())));
/*      */           }
/*      */           
/*  624 */           while (occupiedProvinceByRebels.size() > 0 && sortedByLiberation.size() < GameValues.rebels.GOVERNMENT_VIEW_PROVINCES_OCCUPIED_LIMIT) {
/*  625 */             int bestID = 0;
/*      */             
/*  627 */             for (int n = 1, i1 = occupiedProvinceByRebels.size(); n < i1; n++) {
/*  628 */               if (((Integer)occupiedProvinceLiberation.get(bestID)).intValue() > ((Integer)occupiedProvinceLiberation.get(n)).intValue()) {
/*  629 */                 bestID = n;
/*      */               }
/*      */             } 
/*      */             
/*  633 */             sortedByLiberation.add(occupiedProvinceByRebels.get(bestID));
/*      */             
/*  635 */             occupiedProvinceByRebels.remove(bestID);
/*  636 */             occupiedProvinceLiberation.remove(bestID);
/*      */           } 
/*      */           int m;
/*  639 */           for (k = 0, m = sortedByLiberation.size(); k < m; k++) {
/*  640 */             menuElements.add(new ButtonCurrentSituation(Game.getProvince(((Integer)sortedByLiberation.get(k)).intValue()).getProvinceName(), Images.revolutionRisk, paddingLeft, buttonY, menuWidth - paddingLeft * 2 - CFG.PADDING - CFG.BUTTON_WIDTH, CFG.BUTTON_HEIGHT3, ImageManager.getImage(Images.gold).getWidth() + CFG.PADDING * 4, true)
/*      */                 {
/*      */                   int id;
/*      */                   
/*      */                   public void buildElementHover() {
/*  645 */                     this.menuElementHover = InGame_ProvinceInfo.getHoverProvince(this.id);
/*      */                   }
/*      */ 
/*      */                   
/*      */                   public void setCurrent(int nCurrent) {
/*  650 */                     this.id = nCurrent;
/*      */                   }
/*      */ 
/*      */                   
/*      */                   public void actionElement() {
/*  655 */                     Game.mapCoords.centerToProvinceID(this.id);
/*      */                   }
/*      */ 
/*      */                   
/*      */                   public void actionElementPPM() {
/*  660 */                     Game.mapCoords.centerToProvinceID(this.id);
/*      */                   }
/*      */                 });
/*  663 */             ((MenuElement)menuElements.get(menuElements.size() - 1)).setCurrent(((Integer)sortedByLiberation.get(k)).intValue());
/*      */             
/*  665 */             menuElements.add(new ButtonStatsRect_Active("" + Game.lang.get("DaysX", Game.revolutionManager.declareIndependence_TurnsLeft(((Integer)sortedByLiberation.get(k)).intValue())), menuWidth - paddingLeft - CFG.BUTTON_WIDTH, buttonY, CFG.BUTTON_WIDTH, CFG.BUTTON_HEIGHT3, CFG.FONT_BOLD_SMALL) {
/*      */                   int id;
/*  667 */                   int lastValue = 0;
/*      */ 
/*      */                   
/*      */                   public String getTextToDraw() {
/*  671 */                     if (Game.revolutionManager.declareIndependence_TurnsLeft(this.id) != this.lastValue) {
/*  672 */                       this.lastValue = Game.revolutionManager.declareIndependence_TurnsLeft(this.id);
/*      */                       
/*  674 */                       if (this.lastValue == 0) {
/*  675 */                         setText("---");
/*      */                       } else {
/*  677 */                         setText("" + Game.lang.get("DaysX", this.lastValue));
/*      */                       } 
/*      */                     } 
/*      */                     
/*  681 */                     return super.getTextToDraw();
/*      */                   }
/*      */ 
/*      */                   
/*      */                   public void buildElementHover() {
/*  686 */                     List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  687 */                     List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */                     
/*  689 */                     nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Liberation"), CFG.FONT_BOLD, Colors.HOVER_NEGATIVE));
/*  690 */                     nData.add(new MenuElement_HoverElement_Type_ImageTitle(Images.revolutionRisk, CFG.PADDING, 0));
/*  691 */                     nElements.add(new MenuElement_HoverElement(nData));
/*  692 */                     nData.clear();
/*      */                     
/*  694 */                     nData.add(new MenuElement_HoverElement_Type_Line());
/*  695 */                     nElements.add(new MenuElement_HoverElement(nData));
/*  696 */                     nData.clear();
/*      */                     
/*  698 */                     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("DaysX", Game.revolutionManager.declareIndependence_TurnsLeft(this.id)), CFG.FONT_REGULAR_SMALL, Colors.HOVER_LEFT));
/*  699 */                     nData.add(new MenuElement_HoverElement_Type_Image(Images.time, CFG.PADDING, 0));
/*  700 */                     nElements.add(new MenuElement_HoverElement(nData));
/*  701 */                     nData.clear();
/*      */                     
/*  703 */                     this.menuElementHover = new MenuElement_Hover(nElements);
/*      */                   }
/*      */ 
/*      */                   
/*      */                   public void setCurrent(int nCurrent) {
/*  708 */                     this.id = nCurrent;
/*      */                   }
/*      */ 
/*      */                   
/*      */                   protected Color getColor(boolean isActive) {
/*  713 */                     return Colors.getColorNegative(isActive, getIsHovered());
/*      */                   }
/*      */ 
/*      */                   
/*      */                   public void actionElement() {
/*  718 */                     Game.mapCoords.centerToProvinceID(this.id);
/*      */                   }
/*      */ 
/*      */                   
/*      */                   public void actionElementPPM() {
/*  723 */                     Game.mapCoords.centerToProvinceID(this.id);
/*      */                   }
/*      */                 });
/*  726 */             ((MenuElement)menuElements.get(menuElements.size() - 1)).setCurrent(((Integer)sortedByLiberation.get(k)).intValue());
/*      */             
/*  728 */             buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */           } 
/*      */         } else {
/*      */           
/*  732 */           menuElements.add(new Text_StaticBG(Game.lang.get("None"), CFG.FONT_REGULAR, -1, paddingLeft, buttonY, menuWidth - paddingLeft * 2, buttonH));
/*  733 */           buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */         } 
/*  735 */       } catch (Exception ex) {
/*  736 */         CFG.exceptionStack(ex);
/*      */       } 
/*      */ 
/*      */       
/*  740 */       menuElements.add(new Text_Title_v2Center(Game.lang.get("FormableCivilizations"), -1, Images.boxTitleBORDERWIDTH, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 6));
/*  741 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */       
/*  743 */       if ((Game.getCiv(Game.player.iCivID)).sTagsCanForm.size() > 0) {
/*  744 */         buttonX = paddingLeft2;
/*      */         
/*      */         try {
/*  747 */           for (int j = 0; j < (Game.getCiv(Game.player.iCivID)).sTagsCanForm.size(); j++) {
/*  748 */             buttonY += CFG.PADDING;
/*      */             
/*  750 */             menuElements.add(new ButtonFlag_Formable(j, buttonX, buttonY)
/*      */                 {
/*      */                   public void buildElementHover() {
/*  753 */                     this.menuElementHover = FormableCivManager.getHover(getCurrent());
/*      */                   }
/*      */ 
/*      */                   
/*      */                   public void actionElement() {
/*  758 */                     Game.menuManager.setVisibleInGame_Court(false);
/*      */                     
/*  760 */                     InGame_FormCiv.GO_BACK_TO_COURT = true;
/*      */                     
/*  762 */                     Game.menuManager.rebuildInGame_FormCiv(getCurrent());
/*  763 */                     Game.mapModes.setActiveViewID(Game.mapModes.MODE_FORM_CIV);
/*      */                   }
/*      */                 });
/*      */             
/*  767 */             buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*      */             
/*  769 */             int bHeight = (ButtonFlag_Formable.getButtonHeight() - CFG.PADDING) / 2;
/*      */ 
/*      */             
/*  772 */             menuElements.add(new Text_StaticBG_RulerTitle(Game.lang.getCiv((Game.getCiv(Game.player.iCivID)).sTagsCanForm.get(j)), buttonX, buttonY, menuWidth - buttonX - paddingLeft2, bHeight)
/*      */                 {
/*      */                   int id;
/*      */                   
/*      */                   public int getCurrent() {
/*  777 */                     return this.id;
/*      */                   }
/*      */ 
/*      */                   
/*      */                   public void setCurrent(int nCurrent) {
/*  782 */                     this.id = nCurrent;
/*      */                   }
/*      */ 
/*      */                   
/*      */                   public void actionElement() {
/*  787 */                     Game.menuManager.setVisibleInGame_Court(false);
/*      */                     
/*  789 */                     InGame_FormCiv.GO_BACK_TO_COURT = true;
/*      */                     
/*  791 */                     Game.menuManager.rebuildInGame_FormCiv(getCurrent());
/*  792 */                     Game.mapModes.setActiveViewID(Game.mapModes.MODE_FORM_CIV);
/*      */                   }
/*      */ 
/*      */                   
/*      */                   public void buildElementHover() {
/*  797 */                     this.menuElementHover = FormableCivManager.getHover(getCurrent());
/*      */                   }
/*      */                 });
/*  800 */             ((MenuElement)menuElements.get(menuElements.size() - 1)).setCurrent(j);
/*      */             
/*  802 */             menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang
/*  803 */                   .get("Provinces") + ": ", ((FormableCivManager.FormableCiv)Game.player.formableCivs
/*  804 */                   .get(j)).getControlledProvinces(Game.player.iCivID) + " / " + ((FormableCivManager.FormableCiv)Game.player.formableCivs.get(j)).getProvincesSize_WithoutNeutral(), Images.provinces, buttonX, buttonY + bHeight + CFG.PADDING, menuWidth - buttonX - paddingLeft2, bHeight, maxIconW)
/*      */                 {
/*      */                   int id;
/*      */ 
/*      */ 
/*      */ 
/*      */                   
/*      */                   public int getCurrent() {
/*  812 */                     return this.id;
/*      */                   }
/*      */ 
/*      */                   
/*      */                   public void setCurrent(int nCurrent) {
/*  817 */                     this.id = nCurrent;
/*      */                   }
/*      */ 
/*      */                   
/*      */                   public void actionElement() {
/*  822 */                     Game.menuManager.setVisibleInGame_Court(false);
/*      */                     
/*  824 */                     InGame_FormCiv.GO_BACK_TO_COURT = true;
/*      */                     
/*  826 */                     Game.menuManager.rebuildInGame_FormCiv(getCurrent());
/*  827 */                     Game.mapModes.setActiveViewID(Game.mapModes.MODE_FORM_CIV);
/*      */                   }
/*      */ 
/*      */                   
/*      */                   public void buildElementHover() {
/*  832 */                     this.menuElementHover = FormableCivManager.getHover(getCurrent());
/*      */                   }
/*      */ 
/*      */                   
/*      */                   public Color getColorBonus() {
/*  837 */                     return Colors.HOVER_GOLD;
/*      */                   }
/*      */                 });
/*  840 */             ((MenuElement)menuElements.get(menuElements.size() - 1)).setCurrent(j);
/*      */             
/*  842 */             buttonX = paddingLeft2;
/*  843 */             buttonY += ButtonFlag_Formable.getButtonHeight() + CFG.PADDING;
/*      */             
/*  845 */             menuElements.add(new Text_StaticBG_ID_FlagCiv_SpecialEmpty(paddingLeft, buttonY - ButtonFlag_Formable.getButtonHeight() + CFG.PADDING * 2, menuWidth - paddingLeft * 2, ButtonFlag_Formable.getButtonHeight() + CFG.PADDING * 2));
/*      */             
/*  847 */             buttonY += CFG.PADDING;
/*      */           } 
/*  849 */         } catch (Exception ex) {
/*  850 */           CFG.exceptionStack(ex);
/*      */         } 
/*      */         
/*  853 */         buttonX = paddingLeft;
/*      */       } else {
/*      */         
/*  856 */         menuElements.add(new Text_StaticBG(Game.lang.get("None"), CFG.FONT_REGULAR, -1, paddingLeft, buttonY, menuWidth - paddingLeft * 2, buttonH));
/*  857 */         buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */       } 
/*      */     } else {
/*      */       
/*  861 */       buttonX = paddingLeft;
/*      */       
/*  863 */       menuElements.add(new ButtonStatsRectIMG_Active_Click((Game.getCiv(Game.player.iCivID).getCapitalProvinceID() >= 0) ? Game.getProvince(Game.getCiv(Game.player.iCivID).getCapitalProvinceID()).getProvinceName() : "--", Images.capital, buttonX, buttonY, c0W, buttonH, ImageManager.getImage(Images.capital).getWidth(), 0)
/*      */           {
/*      */             public void actionElement() {
/*  866 */               if (Game.getCiv(Game.player.iCivID).getCapitalProvinceID() >= 0) {
/*  867 */                 if (Game.iActiveProvince == Game.getCiv(Game.player.iCivID).getCapitalProvinceID()) {
/*  868 */                   Game.menuManager.hideCourtCiv();
/*  869 */                   Game.menuManager.setVisibleInGame_Civ(false);
/*      */                   
/*  871 */                   Game.setActiveProvinceID(Game.getCiv(Game.player.iCivID).getCapitalProvinceID());
/*  872 */                   Game.menuManager.rebuildInGame_ProvinceInfo(true);
/*  873 */                   ProvinceBorderManager.action.setProvinceID(Game.iActiveProvince);
/*      */                 } else {
/*      */                   
/*  876 */                   Game.mapCoords.centerToProvinceID(Game.getCiv(Game.player.iCivID).getCapitalProvinceID());
/*      */                   
/*  878 */                   Game.setActiveProvinceID(Game.getCiv(Game.player.iCivID).getCapitalProvinceID());
/*  879 */                   ProvinceBorderManager.action.setProvinceID(Game.iActiveProvince);
/*      */                 } 
/*      */               }
/*      */             }
/*      */ 
/*      */             
/*      */             public void buildElementHover() {
/*  886 */               if (Game.getCiv(Game.player.iCivID).getCapitalProvinceID() >= 0) {
/*  887 */                 List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  888 */                 List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */                 
/*  890 */                 nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("Capital") + ": "));
/*  891 */                 nData.add(new MenuElement_HoverElement_Type_TextTitle_BG_Clear(Game.getProvince(Game.getCiv(Game.player.iCivID).getCapitalProvinceID()).getProvinceName(), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/*  892 */                 nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.capital, CFG.PADDING, 0));
/*  893 */                 nElements.add(new MenuElement_HoverElement(nData));
/*  894 */                 nData.clear();
/*      */                 
/*  896 */                 this.menuElementHover = new MenuElement_Hover(nElements, true);
/*      */               } else {
/*  898 */                 this.menuElementHover = null;
/*      */               } 
/*      */             }
/*      */           });
/*  902 */       buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*      */       
/*  904 */       menuElements.add(new ButtonStatsRect_Active(Game.lang.get("MoveCapital"), buttonX, buttonY, c0W, buttonH)
/*      */           {
/*      */             public void actionElement() {
/*  907 */               if (Game.mapModes.iActiveMapModeID != Game.mapModes.MODE_MOVE_CAPITAL) {
/*  908 */                 Game.menuManager.addToastGold(Game.lang.get("ChooseAProvince"), Images.provinces);
/*      */                 
/*  910 */                 InGame_MoveCapital_PopUp.toProvinceID = -1;
/*  911 */                 Game.mapModes.setActiveViewID(Game.mapModes.MODE_MOVE_CAPITAL);
/*      */               } else {
/*      */                 
/*  914 */                 Game.mapModes.setActiveViewID(Game.mapModes.MODE_DEFAULT);
/*      */               } 
/*      */             }
/*      */ 
/*      */             
/*      */             public void buildElementHover() {
/*  920 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  921 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */               
/*  923 */               nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("MoveCapital"), Colors.HOVER_GOLD));
/*  924 */               nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.capital, CFG.PADDING, 0));
/*  925 */               nElements.add(new MenuElement_HoverElement(nData));
/*  926 */               nData.clear();
/*      */               
/*  928 */               this.menuElementHover = new MenuElement_Hover(nElements, true);
/*      */             }
/*      */           });
/*  931 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */       
/*  933 */       Renderer.glyphLayout.setText(Renderer.fontMain.get(CFG.FONT_BOLD), Game.lang.get("Cost") + ": 99999");
/*  934 */       int tButtonRightW = (int)Renderer.glyphLayout.width + CFG.PADDING * 4 + ImageManager.getImage(Images.gold).getWidth();
/*  935 */       int tButtonH = CFG.TEXT_HEIGHT + CFG.PADDING * 4;
/*      */       
/*  937 */       menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang.get("Cost") + ": ", CFG.getPrecision2(Game.getCapital_Cost(Game.player.iCivID), 1), Images.gold, menuWidth - CFG.PADDING - tButtonRightW, buttonY + 1 + (int)Math.ceil(((CFG.TEXT_HEIGHT + CFG.PADDING * 6 - tButtonH) / 2.0F)), tButtonRightW, tButtonH, ImageManager.getImage(Images.gold).getWidth(), CFG.FONT_REGULAR_SMALL, CFG.FONT_REGULAR_SMALL) {
/*      */             public Color getColorBonus() {
/*  939 */               return Colors.HOVER_RIGHT;
/*      */             }
/*      */           });
/*  942 */       menuElements.add(new Text_Title_v2(Game.lang.get("CapitalCity"), CFG.FONT_BOLD, CFG.BUTTON_WIDTH / 4, Images.boxTitleBORDERWIDTH, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 6));
/*  943 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING * 2;
/*      */       
/*  945 */       int statsY = buttonY;
/*  946 */       int buttonBGY = buttonY - CFG.PADDING;
/*      */       
/*  948 */       buttonX = paddingLeft2;
/*      */       
/*  950 */       menuElements.add(new Button_Capital(paddingLeft2, buttonY)
/*      */           {
/*      */             public void actionElement() {
/*  953 */               if (Game.getCiv(Game.player.iCivID).getCapitalLevel() >= Game.getCapital_MaxLvl(Game.player.iCivID)) {
/*  954 */                 Game.menuManager.addToastInsufficient(Game.lang.get("MaximumLevel") + ": ", "" + Game.getCiv(Game.player.iCivID).getCapitalLevel() + " / " + Game.getCapital_MaxLvl(Game.player.iCivID), Images.capital);
/*      */               
/*      */               }
/*  957 */               else if (Game.menuManager.getVisibleInGame_PopUp() && MenuManager.IN_GAME_POP_UP_MENU_ID == 8) {
/*  958 */                 Game.menuManager.setVisibleInGame_PopUp(false);
/*      */               } else {
/*  960 */                 Game.menuManager.rebuildInGame_UpgradeCapital();
/*      */               } 
/*      */             }
/*      */           });
/*      */       
/*  965 */       buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*  966 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */       
/*  968 */       int statW = menuWidth - buttonX - paddingLeft2;
/*      */       
/*  970 */       menuElements.add(new Text_StaticBG_RulerTitle(Game.lang.get("Level") + ": " + Game.getCiv(Game.player.iCivID).getCapitalLevel() + " / " + Game.getCapital_MaxLvl(Game.player.iCivID), buttonX, statsY, statW, statH)
/*      */           {
/*      */             public void actionElement() {
/*  973 */               if (Game.getCiv(Game.player.iCivID).getCapitalLevel() >= Game.getCapital_MaxLvl(Game.player.iCivID)) {
/*  974 */                 Game.menuManager.addToastInsufficient(Game.lang.get("MaximumLevel") + ": ", "" + Game.getCiv(Game.player.iCivID).getCapitalLevel() + " / " + Game.getCapital_MaxLvl(Game.player.iCivID), Images.capital);
/*      */               
/*      */               }
/*  977 */               else if (Game.menuManager.getVisibleInGame_PopUp() && MenuManager.IN_GAME_POP_UP_MENU_ID == 8) {
/*  978 */                 Game.menuManager.setVisibleInGame_PopUp(false);
/*      */               } else {
/*  980 */                 Game.menuManager.rebuildInGame_UpgradeCapital();
/*      */               } 
/*      */             }
/*      */ 
/*      */ 
/*      */             
/*      */             public void buildElementHover() {
/*  987 */               this.menuElementHover = InGame_Court_Government.getHoverCapitalCity();
/*      */             }
/*      */           });
/*  990 */       statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */       
/*  992 */       menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang
/*  993 */             .get("MonthlyIncome") + ": ", (
/*  994 */             (Game.getCapital_Income(Game.player.iCivID) > 0.0F) ? "+" : "") + CFG.getPrecision2(Game.getCapital_Income(Game.player.iCivID), 100), Images.gold, buttonX, statsY, statW, statH, maxIconW)
/*      */           {
/*      */             
/*      */             public Color getColorBonus()
/*      */             {
/*  999 */               if (Game.getCiv(Game.player.iCivID).getCapitalLevel() == 0) {
/* 1000 */                 return Colors.getColorNeutral(getIsHovered(), getIsHovered());
/*      */               }
/* 1002 */               return super.getColorBonus();
/*      */             }
/*      */           });
/* 1005 */       statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */       
/* 1007 */       menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang
/* 1008 */             .get("MaximumResearch") + ": ", "" + 
/* 1009 */             CFG.getPrecision2(Game.getCapital_MaxResearch(Game.player.iCivID), 100), Game_Calendar.IMG_TECHNOLOGY, buttonX, statsY, statW, statH, maxIconW)
/*      */           {
/*      */             
/*      */             public Color getColorBonus()
/*      */             {
/* 1014 */               if (Game.getCiv(Game.player.iCivID).getCapitalLevel() == 0) {
/* 1015 */                 return Colors.getColorNeutral(getIsHovered(), getIsHovered());
/*      */               }
/* 1017 */               return super.getColorBonus();
/*      */             }
/*      */           });
/* 1020 */       statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */       
/* 1022 */       menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang
/* 1023 */             .get("ProvincesMaintenance") + ": ", "" + 
/* 1024 */             CFG.getPrecision2(Game.getCapital_ProvincesMaintenance(Game.player.iCivID) * 100.0F, 100) + "%", Images.provinces, paddingLeft, statsY, menuWidth - paddingLeft * 2, statH, maxIconW)
/*      */           {
/*      */             
/*      */             public Color getColorBonus()
/*      */             {
/* 1029 */               if (Game.getCiv(Game.player.iCivID).getCapitalLevel() == 0) {
/* 1030 */                 return Colors.getColorNeutral(getIsHovered(), getIsHovered());
/*      */               }
/* 1032 */               return super.getColorBonus();
/*      */             }
/*      */           });
/* 1035 */       statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */       
/* 1037 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING * 2;
/*      */       
/* 1039 */       menuElements.add(new Text_StaticBG_ID_FlagCiv_SpecialEmpty(paddingLeft, buttonBGY, menuWidth - paddingLeft * 2, buttonY - buttonBGY - CFG.PADDING));
/*      */ 
/*      */ 
/*      */       
/* 1043 */       buttonX = paddingLeft2;
/*      */       
/* 1045 */       menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang.get("Cost") + ": ", CFG.getPrecision2(Game.getMilitaryAcademy_Cost(Game.player.iCivID), 1), Images.gold, menuWidth - CFG.PADDING - tButtonRightW, buttonY + 1 + (int)Math.ceil(((CFG.TEXT_HEIGHT + CFG.PADDING * 6 - tButtonH) / 2.0F)), tButtonRightW, tButtonH, ImageManager.getImage(Images.gold).getWidth(), CFG.FONT_REGULAR_SMALL, CFG.FONT_REGULAR_SMALL) {
/*      */             public Color getColorBonus() {
/* 1047 */               return Colors.HOVER_RIGHT;
/*      */             }
/*      */           });
/* 1050 */       menuElements.add(new Text_Title_v2(Game.lang.get("MilitaryAcademy"), CFG.FONT_BOLD, CFG.BUTTON_WIDTH / 4, Images.boxTitleBORDERWIDTH, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 6));
/* 1051 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING * 2;
/*      */       
/* 1053 */       statsY = buttonY;
/* 1054 */       buttonBGY = buttonY - CFG.PADDING;
/*      */       
/* 1056 */       menuElements.add(new Button_MilitaryAcademy(paddingLeft2, buttonY)
/*      */           {
/*      */             public void actionElement() {
/* 1059 */               if (Game.getCiv(Game.player.iCivID).getMilitaryAcademyLevel() >= Game.getMilitaryAcademy_MaxLvl(Game.player.iCivID)) {
/* 1060 */                 Game.menuManager.addToastInsufficient(Game.lang.get("MaximumLevel") + ": ", "" + Game.getCiv(Game.player.iCivID).getMilitaryAcademyLevel() + " / " + Game.getMilitaryAcademy_MaxLvl(Game.player.iCivID), Game_Calendar.IMG_MANPOWER);
/*      */               
/*      */               }
/* 1063 */               else if (Game.menuManager.getVisibleInGame_PopUp() && MenuManager.IN_GAME_POP_UP_MENU_ID == 2) {
/* 1064 */                 Game.menuManager.setVisibleInGame_PopUp(false);
/*      */               } else {
/* 1066 */                 Game.menuManager.rebuildInGame_UpgradeMilitaryAcademy();
/*      */               } 
/*      */             }
/*      */           });
/*      */       
/* 1071 */       buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/* 1072 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */       
/* 1074 */       maxIconW = ImageManager.getImage(Images.gold).getWidth();
/* 1075 */       statW = menuWidth - buttonX - paddingLeft;
/* 1076 */       statH = (Button_MilitaryAcademy.getButtonHeight() - CFG.PADDING * 2) / 3;
/*      */       
/* 1078 */       menuElements.add(new Text_StaticBG_RulerTitle(Game.lang.get("Level") + ": " + Game.getCiv(Game.player.iCivID).getMilitaryAcademyLevel() + " / " + Game.getMilitaryAcademy_MaxLvl(Game.player.iCivID), buttonX, statsY, statW, statH)
/*      */           {
/*      */             public void actionElement() {
/* 1081 */               if (Game.getCiv(Game.player.iCivID).getMilitaryAcademyLevel() >= Game.getMilitaryAcademy_MaxLvl(Game.player.iCivID)) {
/* 1082 */                 Game.menuManager.addToastInsufficient(Game.lang.get("MaximumLevel") + ": ", "" + Game.getCiv(Game.player.iCivID).getMilitaryAcademyLevel() + " / " + Game.getMilitaryAcademy_MaxLvl(Game.player.iCivID), Game_Calendar.IMG_MANPOWER);
/*      */               
/*      */               }
/* 1085 */               else if (Game.menuManager.getVisibleInGame_PopUp() && MenuManager.IN_GAME_POP_UP_MENU_ID == 2) {
/* 1086 */                 Game.menuManager.setVisibleInGame_PopUp(false);
/*      */               } else {
/* 1088 */                 Game.menuManager.rebuildInGame_UpgradeMilitaryAcademy();
/*      */               } 
/*      */             }
/*      */ 
/*      */ 
/*      */             
/*      */             public void buildElementHover() {
/* 1095 */               this.menuElementHover = InGame_RecruitArmy.getHoverMilitaryAcademy();
/*      */             }
/*      */           });
/* 1098 */       statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */       
/* 1100 */       menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang
/* 1101 */             .get("UnitsAttack") + ": ", (
/* 1102 */             (Game.getMilitaryAcademy_Attack(Game.player.iCivID) > 0) ? "+" : "") + CFG.getPrecision2(Game.getMilitaryAcademy_Attack(Game.player.iCivID), 100), Images.attack, buttonX, statsY, statW, statH, maxIconW)
/*      */           {
/*      */             
/*      */             public Color getColorBonus()
/*      */             {
/* 1107 */               if (Game.getCiv(Game.player.iCivID).getMilitaryAcademyLevel() == 0) {
/* 1108 */                 return Colors.getColorNeutral(getIsHovered(), getIsHovered());
/*      */               }
/* 1110 */               return super.getColorBonus();
/*      */             }
/*      */           });
/* 1113 */       statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */       
/* 1115 */       menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang
/* 1116 */             .get("UnitsDefense") + ": ", (
/* 1117 */             (Game.getMilitaryAcademy_Defense(Game.player.iCivID) > 0) ? "+" : "") + CFG.getPrecision2(Game.getMilitaryAcademy_Defense(Game.player.iCivID), 100), Images.defense, buttonX, statsY, statW, statH, maxIconW)
/*      */           {
/*      */             
/*      */             public Color getColorBonus()
/*      */             {
/* 1122 */               if (Game.getCiv(Game.player.iCivID).getMilitaryAcademyLevel() == 0) {
/* 1123 */                 return Colors.getColorNeutral(getIsHovered(), getIsHovered());
/*      */               }
/* 1125 */               return super.getColorBonus();
/*      */             }
/*      */           });
/* 1128 */       statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */       
/* 1130 */       int iRegimentsLimitW = buttonX - CFG.PADDING * 2 + Images.boxTitleBORDERWIDTH - CFG.PADDING;
/*      */       
/* 1132 */       menuElements.add(new ButtonStatsRectIMG("" + (Game.getCiv(Game.player.iCivID)).iRegimentsLimit, Images.regimentsLimit, CFG.PADDING * 2 + Images.boxTitleBORDERWIDTH, buttonY, iRegimentsLimitW, statH, ImageManager.getImage(Game_Calendar.IMG_MANPOWER).getWidth())
/*      */           {
/*      */             protected Color getColor(boolean isActive) {
/* 1135 */               if (Game.getCiv(Game.player.iCivID).getArmyRegimentSize() + (Game.getCiv(Game.player.iCivID)).iArmyRecruitSize_Total > (Game.getCiv(Game.player.iCivID)).iRegimentsLimit) {
/* 1136 */                 return Colors.COLOR_TEXT_MODIFIER_NEGATIVE;
/*      */               }
/*      */               
/* 1139 */               return super.getColor(isActive);
/*      */             }
/*      */ 
/*      */             
/*      */             public void buildElementHover() {
/* 1144 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 1145 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */               
/* 1147 */               nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("RegimentsLimit") + ": "));
/* 1148 */               nData.add(new MenuElement_HoverElement_Type_TextTitle("" + (Game.getCiv(Game.player.iCivID)).iRegimentsLimit, CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 1149 */               nData.add(new MenuElement_HoverElement_Type_ImageTitle(Images.regimentsLimit, CFG.PADDING, 0));
/* 1150 */               nElements.add(new MenuElement_HoverElement(nData));
/* 1151 */               nData.clear();
/*      */               
/* 1153 */               nData.add(new MenuElement_HoverElement_Type_Line());
/* 1154 */               nElements.add(new MenuElement_HoverElement(nData));
/* 1155 */               nData.clear();
/*      */               
/* 1157 */               nData.add(new MenuElement_HoverElement_Type_Text(" = " + ((Game_Ages.Data_Ages)Game.gameAges.lAges.get(Game_Calendar.CURRENT_AGEID)).REGIMENTS_LIMIT_BASE_VALUE + " + " + Game.lang.get("LocalManpower") + " * " + CFG.getPrecision2(GameValues.army.REGIMENTS_LIMIT_MANPOWER_LEVEL, 100) + " + " + Game.lang.get("CivilizationBonuses"), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/* 1158 */               nElements.add(new MenuElement_HoverElement(nData));
/* 1159 */               nData.clear();
/*      */               
/* 1161 */               if (Game.player.iCivID != Game.getCiv(Game.player.iCivID).getPuppetOfCivID()) {
/* 1162 */                 nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Vassal") + ": " + CFG.getPrecision2(GameValues.army.REGIMENTS_LIMIT_VASSAL * 100.0F, 10) + "%", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/* 1163 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 1164 */                 nData.clear();
/*      */               } 
/*      */               
/* 1167 */               nData.add(new MenuElement_HoverElement_Type_Line());
/* 1168 */               nElements.add(new MenuElement_HoverElement(nData));
/* 1169 */               nData.clear();
/*      */               
/* 1171 */               nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("WhenTheMaximumRegimentLimitIsReachedArmyRecruitmentCostIncreasesBy") + ": ", CFG.FONT_REGULAR_SMALL));
/* 1172 */               nData.add(new MenuElement_HoverElement_Type_Text(CFG.getPrecision2(GameValues.army.REGIMENTS_LIMIT_RECRUIT_COST_OVER * 100.0F, 10) + "%", CFG.FONT_BOLD_SMALL, Colors.COLOR_TEXT_MODIFIER_NEGATIVE));
/* 1173 */               nData.add(new MenuElement_HoverElement_Type_Image(Images.gold, CFG.PADDING, 0));
/* 1174 */               nElements.add(new MenuElement_HoverElement(nData));
/* 1175 */               nData.clear();
/*      */ 
/*      */               
/* 1178 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*      */             }
/*      */           });
/*      */       
/* 1182 */       menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang
/* 1183 */             .get("RegimentsLimit") + ": ", (
/* 1184 */             (Game.getMilitaryAcademy_RegimentsLimit(Game.player.iCivID) > 0) ? "+" : "") + CFG.getPrecision2(Game.getMilitaryAcademy_RegimentsLimit(Game.player.iCivID), 1), Images.regimentsLimit, buttonX, statsY, statW, statH, maxIconW)
/*      */           {
/*      */             
/*      */             public Color getColorBonus()
/*      */             {
/* 1189 */               if (Game.getCiv(Game.player.iCivID).getMilitaryAcademyLevel() == 0) {
/* 1190 */                 return Colors.getColorNeutral(getIsHovered(), getIsHovered());
/*      */               }
/* 1192 */               return super.getColorBonus();
/*      */             }
/*      */           });
/* 1195 */       statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/* 1196 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING * 2;
/*      */       
/* 1198 */       menuElements.add(new Text_StaticBG_ID_FlagCiv_SpecialEmpty(paddingLeft, buttonBGY, menuWidth - paddingLeft * 2, buttonY - buttonBGY - CFG.PADDING));
/*      */       
/* 1200 */       buttonX = paddingLeft;
/*      */       
/* 1202 */       menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang.get("Cost") + ": ", CFG.getPrecision2(Game.getMilitaryAcademyForGenerals_Cost(Game.player.iCivID), 1), Images.gold, menuWidth - CFG.PADDING - tButtonRightW, buttonY + 1 + (int)Math.ceil(((CFG.TEXT_HEIGHT + CFG.PADDING * 6 - tButtonH) / 2.0F)), tButtonRightW, tButtonH, ImageManager.getImage(Images.gold).getWidth(), CFG.FONT_REGULAR_SMALL, CFG.FONT_REGULAR_SMALL) {
/*      */             public Color getColorBonus() {
/* 1204 */               return Colors.HOVER_RIGHT;
/*      */             }
/*      */           });
/* 1207 */       menuElements.add(new Text_Title_v2(Game.lang.get("MilitaryAcademyForGenerals"), CFG.FONT_BOLD, CFG.BUTTON_WIDTH / 4, Images.boxTitleBORDERWIDTH, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 6));
/* 1208 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING * 2;
/*      */       
/* 1210 */       statsY = buttonY;
/* 1211 */       buttonBGY = buttonY - CFG.PADDING;
/*      */       
/* 1213 */       menuElements.add(new Button_MilitaryAcademyForGenerals(paddingLeft, buttonY)
/*      */           {
/*      */             public void actionElement() {
/* 1216 */               if (Game.getCiv(Game.player.iCivID).getMilitaryAcademyForGeneralsLevel() >= Game.getMilitaryAcademyForGenerals_MaxLvl(Game.player.iCivID)) {
/* 1217 */                 Game.menuManager.addToastInsufficient(Game.lang.get("MaximumLevel") + ": ", "" + Game.getCiv(Game.player.iCivID).getMilitaryAcademyForGeneralsLevel() + " / " + Game.getMilitaryAcademyForGenerals_MaxLvl(Game.player.iCivID), Images.general);
/*      */               
/*      */               }
/* 1220 */               else if (Game.menuManager.getVisibleInGame_PopUp() && MenuManager.IN_GAME_POP_UP_MENU_ID == 3) {
/* 1221 */                 Game.menuManager.setVisibleInGame_PopUp(false);
/*      */               } else {
/* 1223 */                 Game.menuManager.rebuildInGame_UpgradeMilitaryAcademyForGenerals();
/*      */               } 
/*      */             }
/*      */           });
/*      */       
/* 1228 */       buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/* 1229 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */       
/* 1231 */       menuElements.add(new Text_StaticBG_RulerTitle(Game.lang.get("Level") + ": " + Game.getCiv(Game.player.iCivID).getMilitaryAcademyForGeneralsLevel() + " / " + Game.getMilitaryAcademyForGenerals_MaxLvl(Game.player.iCivID), buttonX, statsY, statW, statH)
/*      */           {
/*      */             public void actionElement() {
/* 1234 */               if (Game.getCiv(Game.player.iCivID).getMilitaryAcademyForGeneralsLevel() >= Game.getMilitaryAcademyForGenerals_MaxLvl(Game.player.iCivID)) {
/* 1235 */                 Game.menuManager.addToastInsufficient(Game.lang.get("MaximumLevel") + ": ", "" + Game.getCiv(Game.player.iCivID).getMilitaryAcademyForGeneralsLevel() + " / " + Game.getMilitaryAcademyForGenerals_MaxLvl(Game.player.iCivID), Images.general);
/*      */               
/*      */               }
/* 1238 */               else if (Game.menuManager.getVisibleInGame_PopUp() && MenuManager.IN_GAME_POP_UP_MENU_ID == 3) {
/* 1239 */                 Game.menuManager.setVisibleInGame_PopUp(false);
/*      */               } else {
/* 1241 */                 Game.menuManager.rebuildInGame_UpgradeMilitaryAcademyForGenerals();
/*      */               } 
/*      */             }
/*      */ 
/*      */ 
/*      */             
/*      */             public void buildElementHover() {
/* 1248 */               this.menuElementHover = InGame_Generals.getHoverMilitaryAcademyForGenerals();
/*      */             }
/*      */           });
/* 1251 */       statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */       
/* 1253 */       menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang
/* 1254 */             .get("GeneralsAttack") + ": ", (
/* 1255 */             (Game.getMilitaryAcademyForGenerals_GeneralAttack(Game.player.iCivID) > 0) ? "+" : "") + CFG.getPrecision2(Game.getMilitaryAcademyForGenerals_GeneralAttack(Game.player.iCivID), 100), Images.attack, buttonX, statsY, statW, statH, maxIconW)
/*      */           {
/*      */             
/*      */             public Color getColorBonus()
/*      */             {
/* 1260 */               if (Game.getCiv(Game.player.iCivID).getMilitaryAcademyForGeneralsLevel() == 0) {
/* 1261 */                 return Colors.getColorNeutral(getIsHovered(), getIsHovered());
/*      */               }
/* 1263 */               return super.getColorBonus();
/*      */             }
/*      */           });
/* 1266 */       statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */       
/* 1268 */       menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang
/* 1269 */             .get("GeneralsDefense") + ": ", (
/* 1270 */             (Game.getMilitaryAcademyForGenerals_GeneralDefense(Game.player.iCivID) > 0) ? "+" : "") + CFG.getPrecision2(Game.getMilitaryAcademyForGenerals_GeneralDefense(Game.player.iCivID), 100), Images.defense, buttonX, statsY, statW, statH, maxIconW)
/*      */           {
/*      */             
/*      */             public Color getColorBonus()
/*      */             {
/* 1275 */               if (Game.getCiv(Game.player.iCivID).getMilitaryAcademyForGeneralsLevel() == 0) {
/* 1276 */                 return Colors.getColorNeutral(getIsHovered(), getIsHovered());
/*      */               }
/* 1278 */               return super.getColorBonus();
/*      */             }
/*      */           });
/* 1281 */       statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */       
/* 1283 */       buttonY += CFG.PADDING;
/* 1284 */       menuElements.add(new Text_StaticBG_ID_FlagCiv_SpecialEmpty(paddingLeft, buttonBGY, menuWidth - paddingLeft * 2, buttonY - buttonBGY - CFG.PADDING));
/*      */       
/* 1286 */       buttonX = paddingLeft2;
/*      */ 
/*      */ 
/*      */       
/* 1290 */       menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang.get("Cost") + ": ", CFG.getPrecision2(Game.getSupremeCourt_Cost(Game.player.iCivID), 1), Images.gold, menuWidth - CFG.PADDING - tButtonRightW, buttonY + 1 + (int)Math.ceil(((CFG.TEXT_HEIGHT + CFG.PADDING * 6 - tButtonH) / 2.0F)), tButtonRightW, tButtonH, ImageManager.getImage(Images.gold).getWidth(), CFG.FONT_REGULAR_SMALL, CFG.FONT_REGULAR_SMALL) {
/*      */             public Color getColorBonus() {
/* 1292 */               return Colors.HOVER_RIGHT;
/*      */             }
/*      */           });
/* 1295 */       menuElements.add(new Text_Title_v2(Game.lang.get("SupremeCourt"), CFG.FONT_BOLD, CFG.BUTTON_WIDTH / 4, Images.boxTitleBORDERWIDTH, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 6));
/* 1296 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING * 2;
/*      */       
/* 1298 */       statsY = buttonY;
/* 1299 */       buttonBGY = buttonY - CFG.PADDING;
/*      */       
/* 1301 */       menuElements.add(new Button_SupremeCourt(paddingLeft2, buttonY)
/*      */           {
/*      */             public void actionElement() {
/* 1304 */               if (Game.getCiv(Game.player.iCivID).getSupremeCourtLevel() >= Game.getSupremeCourt_MaxLvl(Game.player.iCivID)) {
/* 1305 */                 Game.menuManager.addToastInsufficient(Game.lang.get("MaximumLevel") + ": ", "" + Game.getCiv(Game.player.iCivID).getSupremeCourtLevel() + " / " + Game.getSupremeCourt_MaxLvl(Game.player.iCivID), Images.stability);
/*      */               
/*      */               }
/* 1308 */               else if (Game.menuManager.getVisibleInGame_PopUp() && MenuManager.IN_GAME_POP_UP_MENU_ID == 4) {
/* 1309 */                 Game.menuManager.setVisibleInGame_PopUp(false);
/*      */               } else {
/*      */                 
/* 1312 */                 Game.menuManager.rebuildInGame_UpgradeSupremeCourt();
/*      */               } 
/*      */             }
/*      */           });
/*      */       
/* 1317 */       buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/* 1318 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */       
/* 1320 */       maxIconW = ImageManager.getImage(Images.gold).getWidth();
/* 1321 */       statW = menuWidth - buttonX - paddingLeft;
/* 1322 */       statH = (Button_SupremeCourt.getButtonHeight() - CFG.PADDING * 2) / 3;
/*      */       
/* 1324 */       menuElements.add(new Text_StaticBG_RulerTitle(Game.lang.get("Level") + ": " + Game.getCiv(Game.player.iCivID).getSupremeCourtLevel() + " / " + Game.getSupremeCourt_MaxLvl(Game.player.iCivID), buttonX, statsY, statW, statH)
/*      */           {
/*      */             public void actionElement() {
/* 1327 */               if (Game.getCiv(Game.player.iCivID).getSupremeCourtLevel() >= Game.getSupremeCourt_MaxLvl(Game.player.iCivID)) {
/* 1328 */                 Game.menuManager.addToastInsufficient(Game.lang.get("MaximumLevel") + ": ", "" + Game.getCiv(Game.player.iCivID).getSupremeCourtLevel() + " / " + Game.getSupremeCourt_MaxLvl(Game.player.iCivID), Images.stability);
/*      */               
/*      */               }
/* 1331 */               else if (Game.menuManager.getVisibleInGame_PopUp() && MenuManager.IN_GAME_POP_UP_MENU_ID == 4) {
/* 1332 */                 Game.menuManager.setVisibleInGame_PopUp(false);
/*      */               } else {
/* 1334 */                 Game.menuManager.rebuildInGame_UpgradeSupremeCourt();
/*      */               } 
/*      */             }
/*      */ 
/*      */ 
/*      */             
/*      */             public void buildElementHover() {
/* 1341 */               this.menuElementHover = InGame_Court_IncreaseTaxEfficiency.getHoverSupremeCourt();
/*      */             }
/*      */           });
/* 1344 */       statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */       
/* 1346 */       menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang
/* 1347 */             .get("Corruption") + ": ", "" + 
/* 1348 */             CFG.getPrecision2(Game.getCiv(Game.player.iCivID).getCorruption() * 100.0F, 100) + "%", Images.corruption, buttonX, statsY, statW, statH, maxIconW)
/*      */           {
/*      */             
/*      */             public Color getColorBonus()
/*      */             {
/* 1353 */               return (Game.getCiv(Game.player.iCivID).getCorruption() > 0.0F) ? Colors.COLOR_TEXT_MODIFIER_NEGATIVE : Colors.COLOR_TEXT_MODIFIER_NEUTRAL;
/*      */             }
/*      */ 
/*      */             
/*      */             public void actionElement() {
/* 1358 */               if (Game.getCiv(Game.player.iCivID).getSupremeCourtLevel() >= Game.getSupremeCourt_MaxLvl(Game.player.iCivID)) {
/* 1359 */                 Game.menuManager.addToastInsufficient(Game.lang.get("MaximumLevel") + ": ", "" + Game.getCiv(Game.player.iCivID).getSupremeCourtLevel() + " / " + Game.getSupremeCourt_MaxLvl(Game.player.iCivID), Images.stability);
/*      */               
/*      */               }
/* 1362 */               else if (Game.menuManager.getVisibleInGame_PopUp() && MenuManager.IN_GAME_POP_UP_MENU_ID == 4) {
/* 1363 */                 Game.menuManager.setVisibleInGame_PopUp(false);
/*      */               } else {
/* 1365 */                 Game.menuManager.rebuildInGame_UpgradeSupremeCourt();
/*      */               } 
/*      */             }
/*      */ 
/*      */ 
/*      */             
/*      */             public void buildElementHover() {
/* 1372 */               this.menuElementHover = InGame_Budget.getHoverCorruption();
/*      */             }
/*      */           });
/* 1375 */       statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */       
/* 1377 */       menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang
/* 1378 */             .get("CorruptionPerLevel") + ": ", "" + 
/* 1379 */             CFG.getPrecision2(GameValues.supremeCourt.SUPREME_COURT_CORRUPTION_REDUCTION_PER_LVL * 100.0F, 100) + "%", Images.corruption, buttonX, statsY, statW, statH, maxIconW));
/*      */ 
/*      */       
/* 1382 */       statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */       
/* 1384 */       buttonY += CFG.PADDING;
/* 1385 */       menuElements.add(new Text_StaticBG_ID_FlagCiv_SpecialEmpty(paddingLeft, buttonBGY, menuWidth - paddingLeft * 2, buttonY - buttonBGY - CFG.PADDING));
/*      */ 
/*      */ 
/*      */       
/* 1389 */       buttonX = paddingLeft;
/*      */     } 
/*      */     
/* 1392 */     menuY += InGame_CourtOptions.menuH;
/* 1393 */     int menuHeight = Math.min(buttonY, CFG.GAME_HEIGHT - menuY - CFG.PADDING * 3);
/*      */     
/* 1395 */     menuElements.add(new Empty(0, 0, menuWidth, Math.max(buttonY, menuHeight)));
/*      */     
/* 1397 */     initMenu(null, menuX, menuY, menuWidth, menuHeight, menuElements, false, false);
/*      */     
/* 1399 */     this.drawScrollPositionAlways = false;
/*      */     
/* 1401 */     Game.menuManager.setInGame_CivOptions_Title(Game.lang.get("Government"));
/*      */     
/* 1403 */     loadFormableFlags();
/*      */   }
/*      */ 
/*      */   
/*      */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 1408 */     if (InGame_Court.lTime + 60L >= CFG.currentTimeMillis) {
/* 1409 */       iTranslateX = iTranslateX - CFG.BUTTON_WIDTH + (int)(CFG.BUTTON_WIDTH * (float)(CFG.currentTimeMillis - InGame_Court.lTime) / 60.0F);
/*      */     }
/*      */     
/* 1412 */     Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() - InGame_CourtOptions.menuH + iTranslateY, getWidth(), getHeight() + InGame_CourtOptions.menuH + CFG.PADDING);
/* 1413 */     Renderer.drawMenusBox(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight() + CFG.PADDING, false, Images.insideTop500, Images.insideBot500);
/* 1414 */     ImageManager.getImage(Images.rulerOver).draw2(oSB, getPosX() + getWidth() / 2 - ImageManager.getImage(Images.rulerOver).getWidth() / 2 + iTranslateX, getPosY() + iTranslateY, getWidth(), Math.min(getHeight(), ImageManager.getImage(Images.rulerOver).getHeight()));
/*      */     
/* 1416 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*      */   }
/*      */ 
/*      */   
/*      */   public void setVisible(boolean visible) {
/* 1421 */     super.setVisible(visible);
/* 1422 */     InGame_Court.lTime = CFG.currentTimeMillis;
/* 1423 */     InGame_Court.lTime2 = CFG.currentTimeMillis;
/*      */   }
/*      */ 
/*      */   
/*      */   public void onHovered() {
/* 1428 */     super.onHovered();
/* 1429 */     Game.menuManager.setOrderOfMenu_InGameCourt();
/*      */   }
/*      */   
/*      */   public static MenuElement_Hover getHoverCapitalCity() {
/* 1433 */     return getHoverCapitalCity(true, Game.player.iCivID);
/*      */   }
/*      */   
/*      */   public static MenuElement_Hover getHoverCapitalCity(boolean showUpgrade, int iCivID) {
/* 1437 */     List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 1438 */     List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */     
/* 1440 */     nData.add(new MenuElement_HoverElement_Type_TextTitle_BG_Center(Game.lang.get("CapitalCity"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 1441 */     nElements.add(new MenuElement_HoverElement(nData));
/* 1442 */     nData.clear();
/*      */     
/* 1444 */     nData.add(new MenuElement_HoverElement_Type_ImageFull(((Integer)Images.buildingCapitalBig.get(Math.min(Game.getCiv(iCivID).getCapitalLevel(), GameValues.capital.CAPITAL_IMAGES - 1))).intValue(), 0, 0));
/* 1445 */     nElements.add(new MenuElement_HoverElement(nData));
/* 1446 */     nData.clear();
/*      */     
/* 1448 */     nData.add(new MenuElement_HoverElement_Type_Line());
/* 1449 */     nElements.add(new MenuElement_HoverElement(nData));
/* 1450 */     nData.clear();
/*      */     
/* 1452 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Level") + ": ", CFG.FONT_REGULAR_SMALL));
/* 1453 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.getCiv(iCivID).getCapitalLevel() + " / " + Game.getCapital_MaxLvl(iCivID), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 1454 */     nElements.add(new MenuElement_HoverElement(nData));
/* 1455 */     nData.clear();
/*      */     
/* 1457 */     nData.add(new MenuElement_HoverElement_Type_Line());
/* 1458 */     nElements.add(new MenuElement_HoverElement(nData));
/* 1459 */     nData.clear();
/*      */     
/* 1461 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("MonthlyIncome") + ": ", ((Game.getCapital_Income(iCivID) > 0.0F) ? "+" : "") + CFG.getPrecision2(Game.getCapital_Income(iCivID), 100), Images.gold, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, (Game.getCapital_Income(iCivID) > 0.0F) ? Colors.COLOR_TEXT_MODIFIER_POSITIVE : Colors.HOVER_RIGHT));
/* 1462 */     nElements.add(new MenuElement_HoverElement(nData));
/* 1463 */     nData.clear();
/*      */     
/* 1465 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("MaximumResearch") + ": ", ((Game.getCapital_MaxResearch(iCivID) > 0.0F) ? "+" : "") + CFG.getPrecision2(Game.getCapital_MaxResearch(iCivID), 100), Game_Calendar.IMG_TECHNOLOGY, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, (Game.getCapital_MaxResearch(iCivID) > 0.0F) ? Colors.COLOR_TEXT_MODIFIER_POSITIVE : Colors.HOVER_RIGHT));
/* 1466 */     nElements.add(new MenuElement_HoverElement(nData));
/* 1467 */     nData.clear();
/*      */     
/* 1469 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("ProvincesMaintenance") + ": ", ((Game.getCapital_ProvincesMaintenance(iCivID) > 0.0F) ? "+" : "") + CFG.getPrecision2(Game.getCapital_ProvincesMaintenance(iCivID) * 100.0F, 100) + "%", Images.provinces, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, (Game.getCapital_ProvincesMaintenance(iCivID) < 0.0F) ? Colors.COLOR_TEXT_MODIFIER_POSITIVE : Colors.HOVER_RIGHT));
/* 1470 */     nElements.add(new MenuElement_HoverElement(nData));
/* 1471 */     nData.clear();
/*      */     
/* 1473 */     if (showUpgrade) {
/* 1474 */       if (Game.getCiv(iCivID).getCapitalLevel() >= Game.getCapital_MaxLvl(iCivID)) {
/* 1475 */         nData.add(new MenuElement_HoverElement_Type_Line());
/* 1476 */         nElements.add(new MenuElement_HoverElement(nData));
/* 1477 */         nData.clear();
/*      */         
/* 1479 */         nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("MaximumLevel"), CFG.FONT_BOLD_SMALL));
/* 1480 */         nData.add(new MenuElement_HoverElement_Type_Image(Images.capital, CFG.PADDING, 0));
/* 1481 */         nElements.add(new MenuElement_HoverElement(nData));
/* 1482 */         nData.clear();
/*      */       } else {
/*      */         
/* 1485 */         nData.add(new MenuElement_HoverElement_Type_Empty());
/* 1486 */         nElements.add(new MenuElement_HoverElement(nData));
/* 1487 */         nData.clear();
/*      */         
/* 1489 */         nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("UpgradeCapitalCity"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 1490 */         nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.capital, CFG.PADDING, 0));
/* 1491 */         nElements.add(new MenuElement_HoverElement(nData));
/* 1492 */         nData.clear();
/*      */         
/* 1494 */         nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Cost") + ": ", CFG.FONT_REGULAR_SMALL));
/* 1495 */         nData.add(new MenuElement_HoverElement_Type_Text(CFG.getPrecision2(Game.getCapital_Cost(iCivID), 100), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 1496 */         nData.add(new MenuElement_HoverElement_Type_Image(Images.gold, CFG.PADDING, 0));
/* 1497 */         nElements.add(new MenuElement_HoverElement(nData));
/* 1498 */         nData.clear();
/*      */         
/* 1500 */         nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("MonthlyIncomePerLevel") + ": ", CFG.FONT_REGULAR_SMALL));
/* 1501 */         nData.add(new MenuElement_HoverElement_Type_Text("+" + CFG.getPrecision2(GameValues.capital.CAPITAL_INCOME_PER_LVL, 100), CFG.FONT_BOLD_SMALL, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 1502 */         nData.add(new MenuElement_HoverElement_Type_Image(Images.gold, CFG.PADDING, 0));
/* 1503 */         nElements.add(new MenuElement_HoverElement(nData));
/* 1504 */         nData.clear();
/*      */         
/* 1506 */         nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("MaximumResearch") + ": ", CFG.FONT_REGULAR_SMALL));
/* 1507 */         nData.add(new MenuElement_HoverElement_Type_Text("+" + CFG.getPrecision2(GameValues.capital.CAPITAL_MAX_RESEARCH_PER_LVL, 100), CFG.FONT_BOLD_SMALL, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 1508 */         nData.add(new MenuElement_HoverElement_Type_Image(Game_Calendar.IMG_TECHNOLOGY, CFG.PADDING, 0));
/* 1509 */         nElements.add(new MenuElement_HoverElement(nData));
/* 1510 */         nData.clear();
/*      */         
/* 1512 */         nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("ProvincesMaintenance") + ": ", CFG.FONT_REGULAR_SMALL));
/* 1513 */         nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(GameValues.capital.CAPITAL_PROVINCES_MAINTENANCE_COST_PER_LVL * 100.0F, 100) + "%", CFG.FONT_BOLD_SMALL, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 1514 */         nData.add(new MenuElement_HoverElement_Type_Image(Images.provinces, CFG.PADDING, 0));
/* 1515 */         nElements.add(new MenuElement_HoverElement(nData));
/* 1516 */         nData.clear();
/*      */       } 
/*      */     }
/*      */     
/* 1520 */     return new MenuElement_Hover(nElements);
/*      */   }
/*      */   
/*      */   public static final void upgradeCapital() {
/* 1524 */     if (Game.getCiv(Game.player.iCivID).getCapitalLevel() >= Game.getCapital_MaxLvl(Game.player.iCivID)) {
/* 1525 */       Game.menuManager.addToastInsufficient(Game.lang.get("MaximumLevel") + ": ", "" + Game.getCiv(Game.player.iCivID).getCapitalLevel() + " / " + Game.getCapital_MaxLvl(Game.player.iCivID), Images.capital);
/*      */     }
/* 1527 */     else if ((Game.getCiv(Game.player.iCivID)).fGold < Game.getCapital_Cost(Game.player.iCivID)) {
/* 1528 */       Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientGold") + ": ", CFG.getPrecision2(Game.getCapital_Cost(Game.player.iCivID), 100), Images.gold);
/*      */     
/*      */     }
/* 1531 */     else if (Game.getCiv(Game.player.iCivID).upgradeCapitalCity()) {
/* 1532 */       InGame_Info.iCivID = Game.player.iCivID;
/* 1533 */       InGame_Info.iCivID2 = 0;
/*      */       
/* 1535 */       Game.menuManager.rebuildInGame_Info(Game.lang.get("CapitalCity"), Game.lang.get("Level") + ": " + Game.getCiv(Game.player.iCivID).getCapitalLevel() + " / " + Game.getCapital_MaxLvl(Game.player.iCivID));
/* 1536 */       InGame_Info.imgID = Images.infoCrown;
/*      */       
/* 1538 */       Game.getCiv(Game.player.iCivID).updateTotalIncomePerMonth();
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public static final void loadFormableFlags() {
/* 1544 */     if (reloadFlags) {
/* 1545 */       int i; for (i = 0; i < lFlags.size(); i++) {
/* 1546 */         ((Image)lFlags.get(i)).dispose();
/*      */       }
/* 1548 */       lFlags.clear();
/*      */       
/* 1550 */       for (i = 0; i < (Game.getCiv(Game.player.iCivID)).sTagsCanForm.size(); i++) {
/* 1551 */         loadFlag((Game.getCiv(Game.player.iCivID)).sTagsCanForm.get(i));
/*      */       }
/*      */       
/* 1554 */       reloadFlags = false;
/*      */     } 
/*      */   }
/*      */   
/*      */   public static final void loadFlag(String civTag) {
/*      */     try {
/* 1560 */       if (FileManager.loadFile("gfx/flagsXH/" + civTag + ".png").exists()) {
/* 1561 */         lFlags.add(new Image(new Texture(FileManager.loadFile("gfx/flagsXH/" + civTag + ".png")), Texture.TextureFilter.Linear));
/*      */       }
/* 1563 */       else if (FileManager.loadFile("gfx/flagsXH/" + Game.ideologiesManager.getRealTag(civTag) + ".png").exists()) {
/* 1564 */         lFlags.add(new Image(new Texture(FileManager.loadFile("gfx/flagsXH/" + Game.ideologiesManager.getRealTag(civTag) + ".png")), Texture.TextureFilter.Linear));
/*      */       }
/* 1566 */       else if (FileManager.loadFile("gfx/flagsH/" + civTag + ".png").exists()) {
/* 1567 */         lFlags.add(new Image(new Texture(FileManager.loadFile("gfx/flagsH/" + civTag + ".png")), Texture.TextureFilter.Linear));
/*      */       }
/* 1569 */       else if (FileManager.loadFile("gfx/flagsH/" + Game.ideologiesManager.getRealTag(civTag) + ".png").exists()) {
/* 1570 */         lFlags.add(new Image(new Texture(FileManager.loadFile("gfx/flagsH/" + Game.ideologiesManager.getRealTag(civTag) + ".png")), Texture.TextureFilter.Linear));
/*      */       }
/* 1572 */       else if (FileManager.loadFile("gfx/flags/" + civTag + ".png").exists()) {
/* 1573 */         lFlags.add(new Image(new Texture(FileManager.loadFile("gfx/flags/" + civTag + ".png")), Texture.TextureFilter.Nearest));
/*      */       }
/* 1575 */       else if (FileManager.loadFile("gfx/flags/" + Game.ideologiesManager.getRealTag(civTag) + ".png").exists()) {
/* 1576 */         lFlags.add(new Image(new Texture(FileManager.loadFile("gfx/flags/" + Game.ideologiesManager.getRealTag(civTag) + ".png")), Texture.TextureFilter.Nearest));
/*      */       } else {
/*      */         
/* 1579 */         lFlags.add(new Image(new Texture(FileManager.loadFile("gfx/flagsXH/ran.png")), Texture.TextureFilter.Nearest));
/*      */       } 
/* 1581 */     } catch (Exception e) {
/* 1582 */       lFlags.add(new Image(new Texture(FileManager.loadFile("gfx/flags/ran.png")), Texture.TextureFilter.Nearest));
/*      */     } 
/*      */   }
/*      */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusInGame\Court\InGame_Court_Government.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */