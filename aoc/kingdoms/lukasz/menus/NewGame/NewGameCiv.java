/*     */ package aoc.kingdoms.lukasz.menus.NewGame;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.FileManager;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Ages;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.map.RulersManager;
/*     */ import aoc.kingdoms.lukasz.map.civilization.CivilizationRanking;
/*     */ import aoc.kingdoms.lukasz.map.diplomacy.Diplomacy;
/*     */ import aoc.kingdoms.lukasz.map.diplomacy.Vassal;
/*     */ import aoc.kingdoms.lukasz.map.province.ProvinceBorderManager;
/*     */ import aoc.kingdoms.lukasz.menu.ColorPicker;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitle;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitleIMG;
/*     */ import aoc.kingdoms.lukasz.menu_element.Empty;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonFlag;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonFlag_Animation;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonFlag_Diplomacy;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonIdeology;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonIdeology2;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonReligion2;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonRuler;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonStatsRectIMG;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Button_TextBonus;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_FlagTitle;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Line;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.TextIcon2;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.TextIcon2_HorizontalSplit;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_Desc_SimpleNewGame;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_Title_v2Center;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.files.FileHandle;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ public class NewGameCiv
/*     */   extends Menu
/*     */ {
/*  55 */   public static int iActiveCivID = 0;
/*     */   
/*     */   public int flagX;
/*     */   
/*     */   public int flagY;
/*     */   
/*     */   public NewGameCiv() {
/*  62 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  64 */     int paddingLeft = Images.boxTitleBORDERWIDTH + CFG.PADDING * 2;
/*  65 */     int titleHeight = ImageManager.getImage(Images.title1Red).getHeight();
/*     */     
/*  67 */     int menuWidth = ImageManager.getImage(Images.insideTop).getWidth();
/*     */     
/*  69 */     int menuX = CFG.GAME_WIDTH - menuWidth - CFG.PADDING * 2;
/*  70 */     int menuY = CFG.GAME_HEIGHT / 10;
/*     */     
/*  72 */     int buttonYPadding = CFG.PADDING * 2;
/*  73 */     int buttonY = buttonYPadding;
/*     */     
/*  75 */     iActiveCivID = Game.player.iCivID;
/*     */     
/*  77 */     RulersManager.loadRulerIMG(iActiveCivID);
/*     */     
/*  79 */     menuElements.add(new ButtonRuler(iActiveCivID, menuWidth - ButtonRuler.getButtonWidth() - paddingLeft, buttonY));
/*  80 */     this.flagX = paddingLeft;
/*  81 */     this.flagY = buttonY;
/*  82 */     this.flagW = menuWidth - paddingLeft * 2 - CFG.PADDING - ButtonRuler.getButtonWidth();
/*     */ 
/*     */     
/*  85 */     buttonY += CFG.PADDING * 3;
/*     */     
/*  87 */     menuElements.add(new ButtonFlag_Animation((menuWidth - ButtonRuler.getButtonWidth() - Images.boxTitleBORDERWIDTH) / 2 - ButtonFlag.getButtonWidth() / 2, buttonY, true)
/*     */         {
/*     */           public int getFlagCivID() {
/*  90 */             return NewGameCiv.iActiveCivID;
/*     */           }
/*     */ 
/*     */           
/*     */           public void actionElement() {
/*  95 */             if (Game.menuManager.getColorPicker().getVisible()) {
/*  96 */               Game.menuManager.getColorPicker().hideColorPicker();
/*     */             } else {
/*     */               
/*  99 */               ColorPicker.ACTIVE_CIV_ID = NewGameCiv.iActiveCivID;
/*     */               
/* 101 */               Game.menuManager.getColorPicker().setActiveRGBColor(Game.getCiv(NewGameCiv.iActiveCivID).getR(), Game.getCiv(NewGameCiv.iActiveCivID).getG(), Game.getCiv(NewGameCiv.iActiveCivID).getB());
/* 102 */               Game.menuManager.getColorPicker().setVisible(true, ColorPicker.PickerAction.CIV_COLOR_NEWGAME);
/*     */               
/* 104 */               Game.menuManager.getColorPicker().setPosX(CFG.BUTTON_WIDTH);
/* 105 */               Game.menuManager.getColorPicker().setPosY(CFG.GAME_HEIGHT / 10);
/*     */             } 
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 111 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 112 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 114 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("ShowHideColorPicker"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 115 */             nData.add(new MenuElement_HoverElement_Type_FlagTitle(Game.player.iCivID, CFG.PADDING, 0));
/* 116 */             nElements.add(new MenuElement_HoverElement(nData));
/* 117 */             nData.clear();
/*     */             
/* 119 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */ 
/*     */           
/*     */           protected void drawButtonBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 124 */             oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, 0.5F));
/* 125 */             Renderer.drawBox(oSB, Images.statsRectBG, NewGameCiv.this.flagX + iTranslateX, NewGameCiv.this.flagY + iTranslateY, NewGameCiv.this.flagW, NewGameCiv.this.flagH, 1.0F);
/* 126 */             oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, 0.5F));
/* 127 */             Images.gradientXY.draw(oSB, NewGameCiv.this.flagX + iTranslateX, NewGameCiv.this.flagY + iTranslateY, NewGameCiv.this.flagW, NewGameCiv.this.flagH);
/* 128 */             oSB.setColor(Color.WHITE);
/*     */             
/* 130 */             oSB.setColor(new Color(Colors.COLOR_GRADIENT.r, Colors.COLOR_GRADIENT.g, Colors.COLOR_GRADIENT.b, 0.55F));
/* 131 */             Images.gradientXY.draw(oSB, NewGameCiv.this.flagX + iTranslateX, NewGameCiv.this.flagY + iTranslateY, NewGameCiv.this.flagW, NewGameCiv.this.flagH / 2, false, true);
/* 132 */             Images.gradientXY.draw(oSB, NewGameCiv.this.flagX + iTranslateX, NewGameCiv.this.flagY + NewGameCiv.this.flagH / 2 + iTranslateY, NewGameCiv.this.flagW, NewGameCiv.this.flagH / 2, false, false);
/*     */             
/* 134 */             Images.gradientFull.draw(oSB, NewGameCiv.this.flagX + iTranslateX, NewGameCiv.this.flagY + NewGameCiv.this.flagH - 2 + iTranslateY, NewGameCiv.this.flagW, 1);
/* 135 */             Images.gradientFull.draw(oSB, NewGameCiv.this.flagX + iTranslateX, NewGameCiv.this.flagY + 1 + iTranslateY, NewGameCiv.this.flagW, 1);
/* 136 */             oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.2F));
/* 137 */             Images.gradientFull.draw(oSB, NewGameCiv.this.flagX + iTranslateX, NewGameCiv.this.flagY + iTranslateY, NewGameCiv.this.flagW, 1);
/* 138 */             Images.gradientFull.draw(oSB, NewGameCiv.this.flagX + iTranslateX, NewGameCiv.this.flagY + NewGameCiv.this.flagH - 1 + iTranslateY, NewGameCiv.this.flagW, 1);
/* 139 */             oSB.setColor(Color.WHITE);
/*     */             
/* 141 */             if (getIsHovered()) {
/* 142 */               oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 1.0F));
/* 143 */               Renderer.drawBox(oSB, Images.statsRectBGBorder, NewGameCiv.this.flagX + iTranslateX, NewGameCiv.this.flagY + iTranslateY, NewGameCiv.this.flagW, NewGameCiv.this.flagH, 1.0F);
/* 144 */               oSB.setColor(Color.WHITE);
/*     */             } 
/*     */             
/* 147 */             super.drawButtonBG(oSB, iTranslateX, iTranslateY, isActive);
/*     */           }
/*     */         });
/*     */     
/* 151 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING * 3;
/* 152 */     this.flagH = buttonY - this.flagY - CFG.PADDING;
/*     */     
/* 154 */     ButtonIdeology.maxHeight = Math.max(Game.ideologiesManager.maxHeight, Game.religionManager.maxHeight);
/*     */     
/* 156 */     int tWidth = (menuWidth - ButtonRuler.getButtonWidth() - paddingLeft * 2) / 2 - CFG.PADDING;
/*     */     
/* 158 */     menuElements.add(new ButtonIdeology2(Game.getCiv(iActiveCivID).getIdeologyID(), paddingLeft, buttonY, tWidth, 
/*     */ 
/*     */           
/* 161 */           ButtonRuler.getButtonHeight() - buttonY + CFG.PADDING * 2));
/*     */     
/* 163 */     menuElements.add(new ButtonReligion2(Game.getCiv(iActiveCivID).getReligionID(), paddingLeft + CFG.PADDING + tWidth, buttonY, tWidth, 
/* 164 */           ButtonRuler.getButtonHeight() - buttonY + CFG.PADDING * 2));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 170 */     buttonY = ((MenuElement)menuElements.get(0)).getPosY() + ((MenuElement)menuElements.get(0)).getHeight() + CFG.PADDING;
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 175 */     int buttonX = paddingLeft;
/*     */ 
/*     */     
/* 178 */     tWidth = (menuWidth - paddingLeft * 2 - CFG.PADDING) / 2;
/*     */     
/* 180 */     menuElements.add(new ButtonStatsRectIMG("" + (Game.getCiv(iActiveCivID)).iCivRankPosition, 
/* 181 */           CivilizationRanking.getCivilizationRanking_IMG_STAR_CIVID(iActiveCivID), buttonX, buttonY, tWidth, CFG.TEXT_HEIGHT + CFG.PADDING * 5, 
/* 182 */           ImageManager.getImage(Images.vassal).getWidth() + CFG.PADDING * 2)
/*     */         {
/*     */           public void buildElementHover()
/*     */           {
/* 186 */             this.menuElementHover = CivilizationRanking.getHover_CivilizationRanking(NewGameCiv.iActiveCivID, false, false);
/*     */           }
/*     */         });
/*     */     
/* 190 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/* 191 */     menuElements.add(new ButtonStatsRectIMG(
/* 192 */           (Game.getCiv(iActiveCivID).getCapitalProvinceID() >= 0) ? Game.getProvince(Game.getCiv(iActiveCivID).getCapitalProvinceID()).getProvinceName() : "", Images.capital, buttonX, buttonY, tWidth, CFG.TEXT_HEIGHT + CFG.PADDING * 5, 
/* 193 */           ImageManager.getImage(Images.vassal).getWidth() + CFG.PADDING * 2)
/*     */         {
/*     */           public void buildElementHover() {
/* 196 */             if (Game.getCiv(NewGameCiv.iActiveCivID).getCapitalProvinceID() >= 0) {
/* 197 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 198 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */               
/* 200 */               nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Capital") + ": ", CFG.FONT_BOLD));
/* 201 */               nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.getProvince(Game.getCiv(NewGameCiv.iActiveCivID).getCapitalProvinceID()).getProvinceName(), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 202 */               nData.add(new MenuElement_HoverElement_Type_FlagTitle(NewGameCiv.iActiveCivID, CFG.PADDING, 0));
/* 203 */               nElements.add(new MenuElement_HoverElement(nData));
/* 204 */               nData.clear();
/*     */               
/* 206 */               nData.add(new MenuElement_HoverElement_Type_Line());
/* 207 */               nElements.add(new MenuElement_HoverElement(nData));
/* 208 */               nData.clear();
/*     */               
/* 210 */               nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Population") + ": ", "" + CFG.getNumberWithSpaces("" + Game.getProvince(Game.getCiv(NewGameCiv.iActiveCivID).getCapitalProvinceID()).getPopulationTotal()), Images.population, CFG.FONT_REGULAR, CFG.FONT_BOLD, Colors.HOVER_LEFT, Colors.COLOR_POPULATION));
/* 211 */               nElements.add(new MenuElement_HoverElement(nData));
/* 212 */               nData.clear();
/*     */               
/* 214 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*     */             } else {
/*     */               
/* 217 */               this.menuElementHover = null;
/*     */             } 
/*     */           }
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 223 */             if (Game.getCiv(NewGameCiv.iActiveCivID).getCapitalProvinceID() >= 0) {
/* 224 */               Game.mapCoords.centerToProvinceID(Game.getCiv(NewGameCiv.iActiveCivID).getCapitalProvinceID());
/*     */               
/* 226 */               Game.setActiveProvinceID(Game.getCiv(NewGameCiv.iActiveCivID).getCapitalProvinceID());
/* 227 */               ProvinceBorderManager.action.setProvinceID(Game.iActiveProvince);
/*     */             } 
/*     */           }
/*     */         });
/*     */     
/* 232 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/* 234 */     tWidth = (menuWidth - paddingLeft * 2 - CFG.PADDING * 3) / 4;
/* 235 */     buttonX = paddingLeft;
/* 236 */     int statsH = ImageManager.getImage(Images.provinces).getHeight() + CFG.TEXT_HEIGHT + CFG.PADDING * 6;
/*     */     
/* 238 */     menuElements.add(new TextIcon2("" + Game.getCiv(iActiveCivID).getNumOfProvinces(), Images.provinces, buttonX, buttonY, tWidth, statsH)
/*     */         {
/*     */           public void buildElementHover() {
/* 241 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 242 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 244 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Provinces") + ": ", "" + CFG.getNumberWithSpaces("" + Game.getCiv(NewGameCiv.iActiveCivID).getNumOfProvinces()), Images.provinces, CFG.FONT_REGULAR, CFG.FONT_BOLD, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 245 */             nElements.add(new MenuElement_HoverElement(nData));
/* 246 */             nData.clear();
/*     */             
/* 248 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 251 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */     
/* 253 */     menuElements.add(new TextIcon2(CFG.getShortNumber(Game.getCiv(iActiveCivID).getPopulationTotal()), Images.population, buttonX, buttonY, tWidth, statsH) {
/*     */           protected Color getColor(boolean isActive) {
/* 255 */             if (isActive) {
/* 256 */               return Colors.COLOR_POPULATION_ACTIVE;
/*     */             }
/* 258 */             if (getIsHovered()) {
/* 259 */               return Colors.COLOR_POPULATION_HOVER;
/*     */             }
/*     */             
/* 262 */             return getClickable() ? Colors.COLOR_POPULATION : Colors.BUTTON_TEXT_DISABLED;
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 267 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 268 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 270 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Population") + ": ", "" + CFG.getNumberWithSpaces("" + Game.getCiv(NewGameCiv.iActiveCivID).getPopulationTotal()), Images.population, CFG.FONT_REGULAR, CFG.FONT_BOLD, Colors.HOVER_LEFT, Colors.COLOR_POPULATION));
/* 271 */             nElements.add(new MenuElement_HoverElement(nData));
/* 272 */             nData.clear();
/*     */             
/* 274 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 277 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */     
/* 279 */     menuElements.add(new TextIcon2(CFG.getShortNumber((int)Game.getCiv(iActiveCivID).getEconomyTotal()), Game_Calendar.IMG_ECONOMY, buttonX, buttonY, tWidth, statsH)
/*     */         {
/*     */           public void buildElementHover() {
/* 282 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 283 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 285 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Economy") + ": ", "" + CFG.getNumberWithSpaces("" + CFG.getPrecision2(Game.getCiv(NewGameCiv.iActiveCivID).getEconomyTotal(), 1)), Game_Calendar.IMG_ECONOMY, CFG.FONT_REGULAR, CFG.FONT_BOLD, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 286 */             nElements.add(new MenuElement_HoverElement(nData));
/* 287 */             nData.clear();
/*     */             
/* 289 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 292 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */     
/* 294 */     menuElements.add(new TextIcon2("" + Game.getCiv(iActiveCivID).getResearchedTechnologies(), Game_Calendar.IMG_TECHNOLOGY, buttonX, buttonY, tWidth, statsH)
/*     */         {
/*     */           public void buildElementHover() {
/* 297 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 298 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 300 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("UnlockedTechnologies") + ": ", "" + CFG.getNumberWithSpaces("" + Game.getCiv(NewGameCiv.iActiveCivID).getResearchedTechnologies()), Game_Calendar.IMG_TECHNOLOGY, CFG.FONT_REGULAR, CFG.FONT_BOLD, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 301 */             nElements.add(new MenuElement_HoverElement(nData));
/* 302 */             nData.clear();
/*     */             
/* 304 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/*     */     
/* 308 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */ 
/*     */     
/* 311 */     String description = "";
/*     */     
/* 313 */     if (FileManager.loadFile("map/" + Game.map.getFile_ActiveMap_Path() + "scenarios/" + (String)Game.mapScenarios.lScenarios_TagsList.get(Game.scenarioID) + "/" + "descriptions/" + Game.getCiv(iActiveCivID).getCivTag() + ".txt").exists()) {
/* 314 */       FileHandle tempFileT = FileManager.loadFile("map/" + Game.map.getFile_ActiveMap_Path() + "scenarios/" + (String)Game.mapScenarios.lScenarios_TagsList.get(Game.scenarioID) + "/" + "descriptions/" + Game.getCiv(iActiveCivID).getCivTag() + ".txt");
/* 315 */       description = tempFileT.readString();
/*     */     }
/* 317 */     else if (FileManager.loadFile("map/" + Game.map.getFile_ActiveMap_Path() + "scenarios/" + (String)Game.mapScenarios.lScenarios_TagsList.get(Game.scenarioID) + "/" + "descriptions/" + (Game.getCiv(iActiveCivID)).realTag + ".txt").exists()) {
/* 318 */       FileHandle tempFileT = FileManager.loadFile("map/" + Game.map.getFile_ActiveMap_Path() + "scenarios/" + (String)Game.mapScenarios.lScenarios_TagsList.get(Game.scenarioID) + "/" + "descriptions/" + (Game.getCiv(iActiveCivID)).realTag + ".txt");
/* 319 */       description = tempFileT.readString();
/*     */     } 
/*     */     
/* 322 */     if (description.length() > 0) {
/* 323 */       menuElements.add(new Text_Desc_SimpleNewGame(description, paddingLeft, buttonY, menuWidth - paddingLeft * 2)
/*     */           {
/*     */             public void actionElement() {
/* 326 */               NewGameCiv.expandCivDesc = !NewGameCiv.expandCivDesc;
/* 327 */               Game.menuManager.rebuildNewGameCiv();
/*     */             }
/*     */           });
/* 330 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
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
/* 364 */     menuElements.add(new Text_Title_v2Center(Game.lang.get("Diplomacy"), -1, Images.boxTitleBORDERWIDTH, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 6));
/* 365 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight();
/*     */     
/* 367 */     int tempElementsBefore = menuElements.size();
/*     */ 
/*     */     
/* 370 */     int leftW = menuWidth - paddingLeft * 2 - ButtonFlag_Diplomacy.getButtonWidth() * 3 - CFG.PADDING * 2;
/* 371 */     int lineH = ImageManager.getImage(Images.flagDiplomacyOver).getHeight() + CFG.PADDING * 2;
/* 372 */     int maxIconW = ImageManager.getImage(Images.relations).getWidth() + CFG.PADDING * 2;
/* 373 */     int linesAdded = 0;
/*     */     
/* 375 */     paddingLeft = Images.boxTitleBORDERWIDTH;
/*     */     
/* 377 */     if (Game.getCiv(iActiveCivID).getPuppetOfCivID() != Game.getCiv(iActiveCivID).getCivID()) {
/* 378 */       buttonX = paddingLeft + leftW + CFG.PADDING;
/* 379 */       menuElements.add(new ButtonFlag_Diplomacy(Game.getCiv(iActiveCivID).getPuppetOfCivID(), paddingLeft + leftW + CFG.PADDING, buttonY + CFG.PADDING, true, true, false));
/* 380 */       menuElements.add(new TextIcon2_HorizontalSplit(Game.lang.get(Game_Ages.getLord()), Images.vassal, paddingLeft, buttonY, leftW, lineH, maxIconW, menuWidth - paddingLeft * 2));
/* 381 */       buttonY += lineH;
/*     */     } 
/*     */     
/* 384 */     if ((Game.getCiv(iActiveCivID)).diplomacy.iVassalsSize > 0) {
/* 385 */       buttonX = paddingLeft + leftW + CFG.PADDING;
/*     */       
/* 387 */       for (int i = 0; i < (Game.getCiv(iActiveCivID)).diplomacy.iVassalsSize; i++) {
/* 388 */         if (buttonX + ButtonFlag_Diplomacy.getButtonWidth() > menuWidth) {
/* 389 */           buttonX = paddingLeft + leftW + CFG.PADDING;
/* 390 */           buttonY += lineH;
/* 391 */           linesAdded++;
/*     */         } 
/*     */         
/* 394 */         menuElements.add(new ButtonFlag_Diplomacy(((Vassal)(Game.getCiv(iActiveCivID)).diplomacy.lVassals.get(i)).c, buttonX, buttonY + CFG.PADDING, true, true, true)
/*     */             {
/*     */               public void actionElement() {}
/*     */             });
/* 398 */         buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */       } 
/*     */       
/* 401 */       menuElements.add(new TextIcon2_HorizontalSplit(Game.lang.get(Game_Ages.getVassals()), Images.vassal, paddingLeft, buttonY - lineH * linesAdded, leftW, lineH * (linesAdded + 1), maxIconW, menuWidth - paddingLeft * 2));
/* 402 */       linesAdded = 0;
/* 403 */       buttonY += lineH;
/*     */     } 
/*     */     
/*     */     try {
/* 407 */       if ((Game.getCiv(iActiveCivID)).diplomacy.alliance.size() > 0) {
/* 408 */         buttonX = paddingLeft + leftW + CFG.PADDING;
/*     */         
/* 410 */         for (Diplomacy.DiplomacyData nData : (Game.getCiv(iActiveCivID)).diplomacy.alliance.values()) {
/* 411 */           if (buttonX + ButtonFlag_Diplomacy.getButtonWidth() > menuWidth) {
/* 412 */             buttonX = paddingLeft + leftW + CFG.PADDING;
/* 413 */             buttonY += lineH;
/* 414 */             linesAdded++;
/*     */           } 
/*     */           
/* 417 */           menuElements.add(new ButtonFlag_Diplomacy(nData.iCivID, buttonX, buttonY + CFG.PADDING, true)
/*     */               {
/*     */                 public void actionElement() {}
/*     */               });
/* 421 */           buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */         } 
/*     */         
/* 424 */         menuElements.add(new TextIcon2_HorizontalSplit(Game.lang.get("Alliance"), Images.alliance, paddingLeft, buttonY - lineH * linesAdded, leftW, lineH * (linesAdded + 1), maxIconW, menuWidth - paddingLeft * 2));
/*     */         
/* 426 */         linesAdded = 0;
/* 427 */         buttonY += Math.max(lineH, ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight());
/*     */       } 
/* 429 */     } catch (Exception ex) {
/* 430 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */     
/*     */     try {
/* 434 */       if ((Game.getCiv(iActiveCivID)).diplomacy.truce.size() > 0) {
/* 435 */         buttonX = paddingLeft + leftW + CFG.PADDING;
/*     */         
/* 437 */         for (Diplomacy.DiplomacyData nData : (Game.getCiv(iActiveCivID)).diplomacy.truce.values()) {
/* 438 */           if (buttonX + ButtonFlag_Diplomacy.getButtonWidth() > menuWidth) {
/* 439 */             buttonX = paddingLeft + leftW + CFG.PADDING;
/* 440 */             buttonY += lineH;
/* 441 */             linesAdded++;
/*     */           } 
/*     */           
/* 444 */           menuElements.add(new ButtonFlag_Diplomacy(nData.iCivID, buttonX, buttonY + CFG.PADDING, true)
/*     */               {
/*     */                 public void actionElement() {}
/*     */               });
/* 448 */           buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */         } 
/*     */         
/* 451 */         menuElements.add(new TextIcon2_HorizontalSplit(Game.lang.get("Truce"), Images.truce, paddingLeft, buttonY - lineH * linesAdded, leftW, lineH * (linesAdded + 1), maxIconW, menuWidth - paddingLeft * 2));
/*     */         
/* 453 */         linesAdded = 0;
/* 454 */         buttonY += Math.max(lineH, ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight());
/*     */       } 
/* 456 */     } catch (Exception ex) {
/* 457 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */     
/*     */     try {
/* 461 */       if ((Game.getCiv(iActiveCivID)).diplomacy.defensivePact.size() > 0) {
/* 462 */         buttonX = paddingLeft + leftW + CFG.PADDING;
/*     */         
/* 464 */         for (Diplomacy.DiplomacyData nData : (Game.getCiv(iActiveCivID)).diplomacy.defensivePact.values()) {
/* 465 */           if (buttonX + ButtonFlag_Diplomacy.getButtonWidth() > menuWidth) {
/* 466 */             buttonX = paddingLeft + leftW + CFG.PADDING;
/* 467 */             buttonY += lineH;
/* 468 */             linesAdded++;
/*     */           } 
/*     */           
/* 471 */           menuElements.add(new ButtonFlag_Diplomacy(nData.iCivID, buttonX, buttonY + CFG.PADDING, true)
/*     */               {
/*     */                 public void actionElement() {}
/*     */               });
/* 475 */           buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */         } 
/*     */         
/* 478 */         menuElements.add(new TextIcon2_HorizontalSplit(Game.lang.get("DefensivePact"), Images.defensivePact, paddingLeft, buttonY - lineH * linesAdded, leftW, lineH * (linesAdded + 1), maxIconW, menuWidth - paddingLeft * 2));
/*     */         
/* 480 */         linesAdded = 0;
/* 481 */         buttonY += Math.max(lineH, ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight());
/*     */       } 
/* 483 */     } catch (Exception ex) {
/* 484 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */     
/*     */     try {
/* 488 */       if ((Game.getCiv(iActiveCivID)).diplomacy.guarantee.size() > 0) {
/* 489 */         buttonX = paddingLeft + leftW + CFG.PADDING;
/*     */         
/* 491 */         for (Diplomacy.DiplomacyData nData : (Game.getCiv(iActiveCivID)).diplomacy.guarantee.values()) {
/* 492 */           if (buttonX + ButtonFlag_Diplomacy.getButtonWidth() > menuWidth) {
/* 493 */             buttonX = paddingLeft + leftW + CFG.PADDING;
/* 494 */             buttonY += lineH;
/* 495 */             linesAdded++;
/*     */           } 
/*     */           
/* 498 */           menuElements.add(new ButtonFlag_Diplomacy(nData.iCivID, buttonX, buttonY + CFG.PADDING, true)
/*     */               {
/*     */                 public void actionElement() {}
/*     */               });
/* 502 */           buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */         } 
/*     */         
/* 505 */         menuElements.add(new TextIcon2_HorizontalSplit(Game.lang.get("GuaranteeIndependence"), Images.guaranteeIndependence, paddingLeft, buttonY - lineH * linesAdded, leftW, lineH * (linesAdded + 1), maxIconW, menuWidth - paddingLeft * 2));
/*     */         
/* 507 */         linesAdded = 0;
/* 508 */         buttonY += Math.max(lineH, ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight());
/*     */       } 
/* 510 */     } catch (Exception ex) {
/* 511 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */     
/*     */     try {
/* 515 */       if ((Game.getCiv(iActiveCivID)).diplomacy.guaranteeByCivID.size() > 0) {
/* 516 */         buttonX = paddingLeft + leftW + CFG.PADDING;
/*     */         
/* 518 */         for (Diplomacy.DiplomacyData nData : (Game.getCiv(iActiveCivID)).diplomacy.guaranteeByCivID.values()) {
/* 519 */           if (buttonX + ButtonFlag_Diplomacy.getButtonWidth() > menuWidth) {
/* 520 */             buttonX = paddingLeft + leftW + CFG.PADDING;
/* 521 */             buttonY += lineH;
/* 522 */             linesAdded++;
/*     */           } 
/*     */           
/* 525 */           menuElements.add(new ButtonFlag_Diplomacy(nData.iCivID, buttonX, buttonY + CFG.PADDING, true)
/*     */               {
/*     */                 public void actionElement() {}
/*     */               });
/* 529 */           buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */         } 
/*     */         
/* 532 */         menuElements.add(new TextIcon2_HorizontalSplit(Game.lang.get("GuaranteeTheirIndependence"), Images.guaranteeIndependence, paddingLeft, buttonY - lineH * linesAdded, leftW, lineH * (linesAdded + 1), maxIconW, menuWidth - paddingLeft * 2));
/*     */         
/* 534 */         linesAdded = 0;
/* 535 */         buttonY += Math.max(lineH, ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight());
/*     */       } 
/* 537 */     } catch (Exception ex) {
/* 538 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */     
/*     */     try {
/* 542 */       if ((Game.getCiv(iActiveCivID)).diplomacy.nonAggressionPact.size() > 0) {
/* 543 */         buttonX = paddingLeft + leftW + CFG.PADDING;
/*     */         
/* 545 */         for (Diplomacy.DiplomacyData nData : (Game.getCiv(iActiveCivID)).diplomacy.nonAggressionPact.values()) {
/* 546 */           if (buttonX + ButtonFlag_Diplomacy.getButtonWidth() > menuWidth) {
/* 547 */             buttonX = paddingLeft + leftW + CFG.PADDING;
/* 548 */             buttonY += lineH;
/* 549 */             linesAdded++;
/*     */           } 
/*     */           
/* 552 */           menuElements.add(new ButtonFlag_Diplomacy(nData.iCivID, buttonX, buttonY + CFG.PADDING, true)
/*     */               {
/*     */                 public void actionElement() {}
/*     */               });
/* 556 */           buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */         } 
/*     */         
/* 559 */         menuElements.add(new TextIcon2_HorizontalSplit(Game.lang.get("NonAggressionPact").replace("-", " "), Images.nonAggression, paddingLeft, buttonY - lineH * linesAdded, leftW, lineH * (linesAdded + 1), maxIconW, menuWidth - paddingLeft * 2));
/*     */         
/* 561 */         linesAdded = 0;
/* 562 */         buttonY += Math.max(lineH, ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight());
/*     */       } 
/* 564 */     } catch (Exception ex) {
/* 565 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */     
/*     */     try {
/* 569 */       List<Integer> friendly = new ArrayList<>();
/*     */       int i;
/* 571 */       for (i = 1; i < Game.getCivsSize(); i++) {
/* 572 */         if ((Game.getCiv(i)).diplomacy.getRelation(iActiveCivID) >= GameValues.diplomacy.DIPLOMACY_RELATIONS_FRIENDLY) {
/* 573 */           friendly.add(Integer.valueOf(i));
/*     */         }
/*     */       } 
/*     */ 
/*     */       
/* 578 */       if (friendly.size() > 0) {
/* 579 */         buttonX = paddingLeft + leftW + CFG.PADDING;
/*     */         
/* 581 */         for (i = 0; i < GameValues.diplomacy.DIPLOMACY_FRIENDLY_LIMIT_IN_DIPLOMACY_VIEW && i < friendly.size(); i++) {
/* 582 */           int tBestID = 0;
/*     */           
/* 584 */           for (int j = friendly.size() - 1; j > 0; j--) {
/* 585 */             if ((Game.getCiv(((Integer)friendly.get(tBestID)).intValue())).diplomacy.getRelation(iActiveCivID) < (Game.getCiv(((Integer)friendly.get(j)).intValue())).diplomacy.getRelation(iActiveCivID)) {
/* 586 */               tBestID = j;
/*     */             }
/*     */           } 
/*     */           
/* 590 */           if (buttonX + ButtonFlag_Diplomacy.getButtonWidth() > menuWidth) {
/* 591 */             buttonX = paddingLeft + leftW + CFG.PADDING;
/* 592 */             buttonY += lineH;
/* 593 */             linesAdded++;
/*     */           } 
/*     */           
/* 596 */           menuElements.add(new ButtonFlag_Diplomacy(((Integer)friendly.get(tBestID)).intValue(), buttonX, buttonY + CFG.PADDING, true)
/*     */               {
/*     */                 public void actionElement() {}
/*     */               });
/* 600 */           buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */           
/* 602 */           friendly.remove(tBestID);
/*     */         } 
/*     */         
/* 605 */         menuElements.add(new TextIcon2_HorizontalSplit(Game.lang.get("FriendlyCivilizations"), Images.heart, paddingLeft, buttonY - lineH * linesAdded, leftW, lineH * (linesAdded + 1), maxIconW, menuWidth - paddingLeft * 2));
/*     */         
/* 607 */         linesAdded = 0;
/* 608 */         buttonY += Math.max(lineH, ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight());
/*     */       
/*     */       }
/*     */ 
/*     */     
/*     */     }
/* 614 */     catch (Exception ex) {
/* 615 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */     
/*     */     try {
/* 619 */       if ((Game.getCiv(iActiveCivID)).diplomacy.militaryAccess.size() > 0) {
/* 620 */         buttonX = paddingLeft + leftW + CFG.PADDING;
/*     */         
/* 622 */         for (Diplomacy.DiplomacyData nData : (Game.getCiv(iActiveCivID)).diplomacy.militaryAccess.values()) {
/* 623 */           if (buttonX + ButtonFlag_Diplomacy.getButtonWidth() > menuWidth) {
/* 624 */             buttonX = paddingLeft + leftW + CFG.PADDING;
/* 625 */             buttonY += lineH;
/* 626 */             linesAdded++;
/*     */           } 
/*     */           
/* 629 */           menuElements.add(new ButtonFlag_Diplomacy(nData.iCivID, buttonX, buttonY + CFG.PADDING, true)
/*     */               {
/*     */                 public void actionElement() {}
/*     */               });
/* 633 */           buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */         } 
/*     */         
/* 636 */         menuElements.add(new TextIcon2_HorizontalSplit(Game.lang.get("HaveMilitaryAccess"), Images.militaryAccess, paddingLeft, buttonY - lineH * linesAdded, leftW, lineH * (linesAdded + 1), maxIconW, menuWidth - paddingLeft * 2));
/*     */         
/* 638 */         linesAdded = 0;
/* 639 */         buttonY += Math.max(lineH, ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight());
/*     */       } 
/* 641 */     } catch (Exception ex) {
/* 642 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */     
/*     */     try {
/* 646 */       List<Integer> tMilitaryAccessGives = new ArrayList<>();
/*     */       int i;
/* 648 */       for (i = 1; i < Game.getCivsSize(); i++) {
/* 649 */         if (Game.getCiv(i).getNumOfProvinces() > 0 && 
/* 650 */           (Game.getCiv(i)).diplomacy.militaryAccess.containsKey(Integer.valueOf(iActiveCivID))) {
/* 651 */           tMilitaryAccessGives.add(Integer.valueOf(i));
/*     */         }
/*     */       } 
/*     */ 
/*     */       
/* 656 */       if (tMilitaryAccessGives.size() > 0) {
/* 657 */         buttonX = paddingLeft + leftW + CFG.PADDING;
/*     */         
/* 659 */         for (i = 0; i < tMilitaryAccessGives.size(); i++) {
/* 660 */           if (buttonX + ButtonFlag_Diplomacy.getButtonWidth() > menuWidth) {
/* 661 */             buttonX = paddingLeft + leftW + CFG.PADDING;
/* 662 */             buttonY += lineH;
/* 663 */             linesAdded++;
/*     */           } 
/*     */           
/* 666 */           menuElements.add(new ButtonFlag_Diplomacy(((Integer)tMilitaryAccessGives.get(i)).intValue(), buttonX, buttonY + CFG.PADDING, true)
/*     */               {
/*     */                 public void actionElement() {}
/*     */               });
/* 670 */           buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */         } 
/*     */         
/* 673 */         menuElements.add(new TextIcon2_HorizontalSplit(Game.lang.get("GivesMilitaryAccess"), Images.militaryAccess2, paddingLeft, buttonY - lineH * linesAdded, leftW, lineH * (linesAdded + 1), maxIconW, menuWidth - paddingLeft * 2));
/*     */         
/* 675 */         linesAdded = 0;
/* 676 */         buttonY += Math.max(lineH, ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight());
/*     */       } 
/* 678 */     } catch (Exception ex) {
/* 679 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */     
/* 682 */     if (tempElementsBefore == menuElements.size()) {
/* 683 */       buttonY += CFG.PADDING;
/* 684 */       menuElements.add(new Text_StaticBG("---", CFG.FONT_REGULAR, -1, paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.BUTTON_HEIGHT2));
/* 685 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     } 
/*     */     
/* 688 */     int menuHeight = Math.min(CFG.GAME_HEIGHT - ImageManager.getImage(Images.buttonPlay).getHeight() - CFG.PADDING * 3 - menuY - titleHeight, Math.min(buttonY, CFG.GAME_HEIGHT - menuY - CFG.PADDING * 3));
/*     */     
/* 690 */     menuElements.add(new Empty(0, 0, menuWidth, Math.max(buttonY, menuHeight)));
/*     */     
/* 692 */     initMenu((MenuTitle)new MenuTitleIMG("", true, false, Images.title1Red), menuX, titleHeight + menuY, menuWidth, menuHeight, menuElements, true, false);
/*     */     
/* 694 */     if (Game.menuManager.getColorPicker().getVisible()) {
/* 695 */       ColorPicker.ACTIVE_CIV_ID = iActiveCivID;
/* 696 */       Game.menuManager.getColorPicker().setActiveRGBColor(Game.getCiv(iActiveCivID).getR(), Game.getCiv(iActiveCivID).getG(), Game.getCiv(iActiveCivID).getB());
/*     */     } 
/*     */   }
/*     */   public int flagW; public int flagH; public static boolean expandCivDesc = false;
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 702 */     if (NewGame.lTime + 500L >= CFG.currentTimeMillis) {
/* 703 */       iTranslateX = iTranslateX + getWidth() - (int)(getWidth() * (float)(CFG.currentTimeMillis - NewGame.lTime) / 500.0F);
/*     */     }
/*     */ 
/*     */     
/* 707 */     Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() - getTitle().getHeight() + iTranslateY, getWidth(), getHeight() + getTitle().getHeight() + CFG.PADDING);
/* 708 */     Renderer.drawMenusBox(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight() + CFG.PADDING, false);
/* 709 */     ImageManager.getImage(Images.newGameOver).draw2(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), Math.min(getHeight(), ImageManager.getImage(Images.newGameOver).getHeight()));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 719 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ 
/*     */   
/*     */   public void updateLanguage() {
/* 724 */     super.updateLanguage();
/*     */     
/* 726 */     getTitle().setText(Game.getCiv(iActiveCivID).getCivName());
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menus\NewGame\NewGameCiv.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */