/*     */ package aoc.kingdoms.lukasz.menusInGame.Civ;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Ages;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.map.ResourcesManager;
/*     */ import aoc.kingdoms.lukasz.map.battles.BattleManager;
/*     */ import aoc.kingdoms.lukasz.map.civilization.CivilizationRanking;
/*     */ import aoc.kingdoms.lukasz.map.province.ProvinceBorderManager;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitle;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitleIMG_DoubleText;
/*     */ import aoc.kingdoms.lukasz.menu_element.Empty;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonFlag_Diplomacy;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonIdeology2;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonReligion2;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonResource2;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonStatsRectIMG;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonStatsRectIMG_Rank_Ranking;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Button_TextBonus;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Button_TextBonusResource;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_FlagCiv_Title;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.TextIcon2_Horizontal;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.TextIcon_Diplomacy;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG_Compare;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_Static_ID;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_Title_v2_TextLR;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Court.InGame_CourtOptions2;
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
/*     */ public class InGame_Civ_Compare
/*     */   extends Menu
/*     */ {
/*     */   protected static final int ANIMATION_TIME = 60;
/*  72 */   public static long lTime = 0L;
/*  73 */   public static long lTime2 = 0L;
/*     */   
/*  75 */   public static int civLeft = 0;
/*  76 */   public static int civRight = 0;
/*     */   
/*  78 */   public static int civLeft_Rank = -1;
/*  79 */   public static int civRight_Rank = -1;
/*     */   
/*     */   public InGame_Civ_Compare() {
/*  82 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  84 */     int paddingLeft = Images.boxTitleBORDERWIDTH + CFG.PADDING;
/*     */     
/*  86 */     int menuWidth = ImageManager.getImage(Images.insideTop500).getWidth();
/*     */     
/*  88 */     int menuX = InGame_CourtOptions2.getOtherMenuPosX_2();
/*  89 */     int menuY = ImageManager.getImage(Images.flagBG).getHeight() + Renderer.boxBGExtraY + CFG.PADDING + ImageManager.getImage(Images.title1Red).getHeight();
/*     */     
/*  91 */     int buttonYPadding = CFG.PADDING;
/*  92 */     int buttonX = CFG.PADDING + Images.boxTitleBORDERWIDTH;
/*  93 */     int buttonY = buttonYPadding;
/*     */     
/*  95 */     int buttonH = CFG.BUTTON_HEIGHT3;
/*  96 */     int buttonW = (menuWidth - paddingLeft * 2 - CFG.PADDING) / 2;
/*  97 */     int maxIconW = ImageManager.getImage(Images.gold).getWidth() + CFG.PADDING * 2;
/*  98 */     int rightPosX = paddingLeft + CFG.PADDING + buttonW;
/*     */     
/* 100 */     int rightW = (buttonW - CFG.PADDING) / 2;
/* 101 */     int rightPosX2 = rightPosX + CFG.PADDING + rightW;
/*     */ 
/*     */     
/* 104 */     int maxWidth = ImageManager.getImage(Images.compareBig).getWidth() + CFG.PADDING * 4;
/*     */     
/* 106 */     int tempTitlePaddingY = CFG.PADDING;
/* 107 */     int tempTitleH = ImageManager.getImage(Images.flagDiplomacyOver).getHeight() + tempTitlePaddingY * 2;
/* 108 */     int tempTextW = menuWidth / 2 - paddingLeft - CFG.PADDING * 2 - maxWidth / 2 - ImageManager.getImage(Images.flagDiplomacyOver).getWidth();
/*     */     
/* 110 */     menuElements.add(new ButtonFlag_Diplomacy(civLeft, menuWidth / 2 - maxWidth / 2 - CFG.PADDING * 2 - ImageManager.getImage(Images.flagDiplomacyOver).getWidth(), buttonY + tempTitlePaddingY, true));
/* 111 */     menuElements.add(new ButtonFlag_Diplomacy(civRight, menuWidth / 2 + maxWidth / 2 + CFG.PADDING * 2, buttonY + tempTitlePaddingY, true));
/*     */     
/* 113 */     menuElements.add(new Text_Static_ID(civRight, Game.getCiv(civRight).getCivName(), CFG.FONT_REGULAR, -1, menuWidth / 2 + maxWidth / 2 + CFG.PADDING * 2 + ImageManager.getImage(Images.flagDiplomacyOver).getWidth(), buttonY, tempTextW, tempTitleH));
/* 114 */     menuElements.add(new Text_Static_ID(civLeft, Game.getCiv(civLeft).getCivName(), CFG.FONT_REGULAR, -1, paddingLeft, buttonY, tempTextW, tempTitleH));
/*     */     
/* 116 */     menuElements.add(new TextIcon_Diplomacy(Images.compareBig, paddingLeft, buttonY, menuWidth - paddingLeft * 2, tempTitleH, maxWidth)
/*     */         {
/*     */           public Color getColorBar() {
/* 119 */             return Colors.TECH_BLUE;
/*     */           }
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 124 */             Game.menuManager.rebuildInGame_Civ();
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 129 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 130 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 132 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("OpenTheDiplomacyView"), Colors.HOVER_GOLD));
/* 133 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.diplomacy, CFG.PADDING, 0));
/* 134 */             nElements.add(new MenuElement_HoverElement(nData));
/* 135 */             nData.clear();
/*     */             
/* 137 */             this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */           }
/*     */         });
/* 140 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/* 142 */     int buttonH2 = (int)(buttonH * 1.25F);
/*     */     
/* 144 */     int buttonTopW = (menuWidth - paddingLeft * 2 - CFG.PADDING * 3) / 4;
/*     */     
/* 146 */     menuElements.add(new ButtonIdeology2(Game.getCiv(civLeft).getIdeologyID(), paddingLeft, buttonY, buttonTopW, buttonH2));
/* 147 */     menuElements.add(new ButtonReligion2(Game.getCiv(civLeft).getReligionID(), buttonX + CFG.PADDING + buttonTopW, buttonY, buttonTopW, buttonH2));
/*     */     
/* 149 */     menuElements.add(new ButtonReligion2(Game.getCiv(civRight).getReligionID(), buttonX + (CFG.PADDING + buttonTopW) * 2, buttonY, buttonTopW, buttonH2));
/* 150 */     menuElements.add(new ButtonIdeology2(Game.getCiv(civRight).getIdeologyID(), buttonX + (CFG.PADDING + buttonTopW) * 3, buttonY, buttonTopW, buttonH2));
/*     */     
/* 152 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/* 154 */     menuElements.add(new Text_Title_v2_TextLR(Game.lang.get("Ranking"), CFG.BUTTON_WIDTH / 4, Images.boxTitleBORDERWIDTH, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 4, ""));
/* 155 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/* 157 */     menuElements.add(new ButtonStatsRectIMG(Game.lang
/* 158 */           .get("Ranking"), Images.rankGold, paddingLeft, buttonY, buttonW, buttonH, maxIconW));
/*     */ 
/*     */ 
/*     */     
/* 162 */     menuElements.add(new ButtonStatsRectIMG_Rank_Ranking("" + (Game.getCiv(civLeft)).iCivRankPosition, CivilizationRanking.getCivilizationRanking_IMG_STAR_CIVID(civLeft), rightPosX, buttonY, rightW, buttonH, ImageManager.getImage(Images.rankGold).getWidth()));
/* 163 */     menuElements.add(new ButtonStatsRectIMG_Rank_Ranking("" + (Game.getCiv(civRight)).iCivRankPosition, CivilizationRanking.getCivilizationRanking_IMG_STAR_CIVID(civRight), rightPosX2, buttonY, rightW, buttonH, ImageManager.getImage(Images.rankGold).getWidth()));
/* 164 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/* 166 */     menuElements.add(new ButtonStatsRectIMG(Game.lang
/* 167 */           .get("Prestige"), Images.rankSilver, paddingLeft, buttonY, buttonW, buttonH, maxIconW));
/*     */ 
/*     */     
/* 170 */     menuElements.add(new Text_StaticBG_Compare(true, Game.lang.get("Prestige"), Images.rankSilver, "" + CFG.getNumberWithSpaces("" + (int)Math.ceil((Game.getCiv(civLeft)).iCivRankScore)), rightPosX, buttonY, rightW, buttonH, ((Game.getCiv(civLeft)).iCivRankScore > (Game.getCiv(civRight)).iCivRankScore)));
/* 171 */     menuElements.add(new Text_StaticBG_Compare(false, Game.lang.get("Prestige"), Images.rankSilver, "" + CFG.getNumberWithSpaces("" + (int)Math.ceil((Game.getCiv(civRight)).iCivRankScore)), rightPosX2, buttonY, rightW, buttonH, ((Game.getCiv(civLeft)).iCivRankScore < (Game.getCiv(civRight)).iCivRankScore)));
/* 172 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/* 174 */     menuElements.add(new Text_Title_v2_TextLR(Game.lang.get("Provinces"), CFG.BUTTON_WIDTH / 4, Images.boxTitleBORDERWIDTH, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 4, ""));
/* 175 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/* 177 */     menuElements.add(new ButtonStatsRectIMG(Game.lang
/* 178 */           .get("Provinces"), Images.provinces, paddingLeft, buttonY, buttonW, buttonH, maxIconW));
/*     */     
/* 180 */     menuElements.add(new Text_StaticBG_Compare(true, Game.lang.get("Provinces"), Images.provinces, "" + CFG.getNumberWithSpaces("" + Game.getCiv(civLeft).getNumOfProvinces()), rightPosX, buttonY, rightW, buttonH, (Game.getCiv(civLeft).getNumOfProvinces() > Game.getCiv(civRight).getNumOfProvinces())));
/* 181 */     menuElements.add(new Text_StaticBG_Compare(false, Game.lang.get("Provinces"), Images.provinces, "" + CFG.getNumberWithSpaces("" + Game.getCiv(civRight).getNumOfProvinces()), rightPosX2, buttonY, rightW, buttonH, (Game.getCiv(civLeft).getNumOfProvinces() < Game.getCiv(civRight).getNumOfProvinces())));
/* 182 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/* 184 */     long popLeft = Game.getCiv(civLeft).getPopulationTotal();
/* 185 */     long popRight = Game.getCiv(civRight).getPopulationTotal();
/*     */     
/* 187 */     menuElements.add(new ButtonStatsRectIMG(Game.lang
/* 188 */           .get("Population"), Images.population, paddingLeft, buttonY, buttonW, buttonH, maxIconW));
/*     */     
/* 190 */     if (popLeft > 999999999L) {
/* 191 */       menuElements.add(new Text_StaticBG_Compare(true, Game.lang.get("Population"), Images.population, "" + CFG.getShortNumber(popLeft), rightPosX, buttonY, rightW, buttonH, (popLeft > popRight)));
/* 192 */       menuElements.add(new Text_StaticBG_Compare(false, Game.lang.get("Population"), Images.population, "" + CFG.getShortNumber(popRight), rightPosX2, buttonY, rightW, buttonH, (popLeft < popRight)));
/*     */     } else {
/*     */       
/* 195 */       menuElements.add(new Text_StaticBG_Compare(true, Game.lang.get("Population"), Images.population, "" + CFG.getNumberWithSpaces("" + popLeft), rightPosX, buttonY, rightW, buttonH, (popLeft > popRight)));
/* 196 */       menuElements.add(new Text_StaticBG_Compare(false, Game.lang.get("Population"), Images.population, "" + CFG.getNumberWithSpaces("" + popRight), rightPosX2, buttonY, rightW, buttonH, (popLeft < popRight)));
/*     */     } 
/* 198 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */ 
/*     */     
/* 201 */     menuElements.add(new ButtonStatsRectIMG(Game.lang
/* 202 */           .get("Economy"), Game_Calendar.IMG_ECONOMY, paddingLeft, buttonY, buttonW, buttonH, maxIconW));
/*     */     
/* 204 */     menuElements.add(new Text_StaticBG_Compare(true, Game.lang.get("Economy"), Game_Calendar.IMG_ECONOMY, "" + CFG.getNumberWithSpaces("" + (int)Math.ceil(Game.getCiv(civLeft).getEconomyTotal())), rightPosX, buttonY, rightW, buttonH, (Game.getCiv(civLeft).getEconomyTotal() > Game.getCiv(civRight).getEconomyTotal())));
/* 205 */     menuElements.add(new Text_StaticBG_Compare(false, Game.lang.get("Economy"), Game_Calendar.IMG_ECONOMY, "" + CFG.getNumberWithSpaces("" + (int)Math.ceil(Game.getCiv(civRight).getEconomyTotal())), rightPosX2, buttonY, rightW, buttonH, (Game.getCiv(civLeft).getEconomyTotal() < Game.getCiv(civRight).getEconomyTotal())));
/* 206 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/* 208 */     menuElements.add(new ButtonStatsRectIMG(Game.lang
/* 209 */           .get("Infrastructure"), Images.infrastructure, paddingLeft, buttonY, buttonW, buttonH, maxIconW));
/*     */     
/* 211 */     menuElements.add(new Text_StaticBG_Compare(true, Game.lang.get("Infrastructure"), Images.infrastructure, "" + CFG.getNumberWithSpaces("" + Game.getCiv(civLeft).getInfrastructure()), rightPosX, buttonY, rightW, buttonH, (Game.getCiv(civLeft).getInfrastructure() > Game.getCiv(civRight).getInfrastructure())));
/* 212 */     menuElements.add(new Text_StaticBG_Compare(false, Game.lang.get("Infrastructure"), Images.infrastructure, "" + CFG.getNumberWithSpaces("" + Game.getCiv(civRight).getInfrastructure()), rightPosX2, buttonY, rightW, buttonH, (Game.getCiv(civLeft).getInfrastructure() < Game.getCiv(civRight).getInfrastructure())));
/* 213 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */ 
/*     */     
/* 216 */     menuElements.add(new ButtonStatsRectIMG(Game.lang
/* 217 */           .get("ConstructedBuildings"), Images.buildings, paddingLeft, buttonY, buttonW, buttonH, maxIconW));
/*     */     
/* 219 */     menuElements.add(new Text_StaticBG_Compare(true, Game.lang.get("ConstructedBuildings"), Images.buildings, "" + CFG.getNumberWithSpaces("" + Game.getCiv(civLeft).getConstructedBuildings()), rightPosX, buttonY, rightW, buttonH, (Game.getCiv(civLeft).getConstructedBuildings() > Game.getCiv(civRight).getConstructedBuildings())));
/* 220 */     menuElements.add(new Text_StaticBG_Compare(false, Game.lang.get("ConstructedBuildings"), Images.buildings, "" + CFG.getNumberWithSpaces("" + Game.getCiv(civRight).getConstructedBuildings()), rightPosX2, buttonY, rightW, buttonH, (Game.getCiv(civLeft).getConstructedBuildings() < Game.getCiv(civRight).getConstructedBuildings())));
/* 221 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */ 
/*     */     
/* 224 */     menuElements.add(new ButtonResource2(ResourcesManager.getLargestGoodsProducedByCiv(civLeft), buttonX, buttonY, buttonW, buttonH2)
/*     */         {
/*     */           public void buildElementHover() {
/* 227 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 228 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 230 */             nData.add(new MenuElement_HoverElement_Type_FlagCiv_Title(InGame_Civ_Compare.civLeft, Game.lang.get("ProducedGoods")));
/* 231 */             nElements.add(new MenuElement_HoverElement(nData));
/* 232 */             nData.clear();
/*     */             
/* 234 */             List<Float> goodsProduced = new ArrayList<>();
/*     */             
/* 236 */             for (int i = 0; i < ResourcesManager.iResourcesSize; i++) {
/* 237 */               goodsProduced.add(Float.valueOf(0.0F));
/*     */             }
/*     */             
/* 240 */             int bestResourceID = -1;
/*     */             
/* 242 */             for (int j = 0; j < Game.getCiv(InGame_Civ_Compare.civLeft).getNumOfProvinces(); j++) {
/* 243 */               if (Game.getProvince(Game.getCiv(InGame_Civ_Compare.civLeft).getProvinceID(j)).getResourceID() >= 0) {
/* 244 */                 goodsProduced.set(Game.getProvince(Game.getCiv(InGame_Civ_Compare.civLeft).getProvinceID(j)).getResourceID(), Float.valueOf(((Float)goodsProduced.get(Game.getProvince(Game.getCiv(InGame_Civ_Compare.civLeft).getProvinceID(j)).getResourceID())).floatValue() + ResourcesManager.getProducedGoods(Game.getCiv(InGame_Civ_Compare.civLeft).getProvinceID(j))));
/* 245 */                 bestResourceID = Game.getProvince(Game.getCiv(InGame_Civ_Compare.civLeft).getProvinceID(j)).getResourceID();
/*     */               } 
/*     */             } 
/*     */             
/* 249 */             if (bestResourceID >= 0) {
/* 250 */               int numAdded = 0;
/*     */               
/* 252 */               while (numAdded++ < 6) {
/* 253 */                 for (int k = 0; k < ResourcesManager.iResourcesSize; k++) {
/* 254 */                   if (((Float)goodsProduced.get(bestResourceID)).floatValue() < ((Float)goodsProduced.get(k)).floatValue()) {
/* 255 */                     bestResourceID = k;
/*     */                   }
/*     */                 } 
/*     */                 
/* 259 */                 if (((Float)goodsProduced.get(bestResourceID)).floatValue() > 0.0F) {
/* 260 */                   nData.add(new MenuElement_HoverElement_Type_Button_TextBonusResource(ResourcesManager.getResourceName(bestResourceID) + ": ", CFG.getPrecision2(((Float)goodsProduced.get(bestResourceID)).floatValue(), 10), bestResourceID, CFG.FONT_BOLD_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 261 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 262 */                   nData.clear();
/*     */                   
/* 264 */                   goodsProduced.set(bestResourceID, Float.valueOf(0.0F));
/*     */                 
/*     */                 }
/*     */ 
/*     */               
/*     */               }
/*     */             
/*     */             }
/*     */             else {
/*     */               
/* 274 */               nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("None"), "", Images.resourceNone, CFG.FONT_BOLD_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 275 */               nElements.add(new MenuElement_HoverElement(nData));
/* 276 */               nData.clear();
/*     */             } 
/*     */             
/* 279 */             goodsProduced.clear();
/*     */             
/* 281 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 284 */     menuElements.add(new ButtonResource2(ResourcesManager.getLargestGoodsProducedByCiv(civRight), buttonX + CFG.PADDING + buttonW, buttonY, buttonW, buttonH2)
/*     */         {
/*     */           public void buildElementHover() {
/* 287 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 288 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 290 */             nData.add(new MenuElement_HoverElement_Type_FlagCiv_Title(InGame_Civ_Compare.civRight, Game.lang.get("ProducedGoods")));
/* 291 */             nElements.add(new MenuElement_HoverElement(nData));
/* 292 */             nData.clear();
/*     */             
/* 294 */             List<Float> goodsProduced = new ArrayList<>();
/*     */             
/* 296 */             for (int i = 0; i < ResourcesManager.iResourcesSize; i++) {
/* 297 */               goodsProduced.add(Float.valueOf(0.0F));
/*     */             }
/*     */             
/* 300 */             int bestResourceID = -1;
/*     */             
/* 302 */             for (int j = 0; j < Game.getCiv(InGame_Civ_Compare.civRight).getNumOfProvinces(); j++) {
/* 303 */               if (Game.getProvince(Game.getCiv(InGame_Civ_Compare.civRight).getProvinceID(j)).getResourceID() >= 0) {
/* 304 */                 goodsProduced.set(Game.getProvince(Game.getCiv(InGame_Civ_Compare.civRight).getProvinceID(j)).getResourceID(), Float.valueOf(((Float)goodsProduced.get(Game.getProvince(Game.getCiv(InGame_Civ_Compare.civRight).getProvinceID(j)).getResourceID())).floatValue() + ResourcesManager.getProducedGoods(Game.getCiv(InGame_Civ_Compare.civRight).getProvinceID(j))));
/* 305 */                 bestResourceID = Game.getProvince(Game.getCiv(InGame_Civ_Compare.civRight).getProvinceID(j)).getResourceID();
/*     */               } 
/*     */             } 
/*     */             
/* 309 */             if (bestResourceID >= 0) {
/* 310 */               int numAdded = 0;
/*     */               
/* 312 */               while (numAdded++ < 6) {
/* 313 */                 for (int k = 0; k < ResourcesManager.iResourcesSize; k++) {
/* 314 */                   if (((Float)goodsProduced.get(bestResourceID)).floatValue() < ((Float)goodsProduced.get(k)).floatValue()) {
/* 315 */                     bestResourceID = k;
/*     */                   }
/*     */                 } 
/*     */                 
/* 319 */                 if (((Float)goodsProduced.get(bestResourceID)).floatValue() > 0.0F) {
/* 320 */                   nData.add(new MenuElement_HoverElement_Type_Button_TextBonusResource(ResourcesManager.getResourceName(bestResourceID) + ": ", CFG.getPrecision2(((Float)goodsProduced.get(bestResourceID)).floatValue(), 10), bestResourceID, CFG.FONT_BOLD_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 321 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 322 */                   nData.clear();
/*     */                   
/* 324 */                   goodsProduced.set(bestResourceID, Float.valueOf(0.0F));
/*     */                 
/*     */                 }
/*     */ 
/*     */               
/*     */               }
/*     */             
/*     */             }
/*     */             else {
/*     */               
/* 334 */               nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("None"), "", Images.resourceNone, CFG.FONT_BOLD_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 335 */               nElements.add(new MenuElement_HoverElement(nData));
/* 336 */               nData.clear();
/*     */             } 
/*     */             
/* 339 */             goodsProduced.clear();
/*     */             
/* 341 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 344 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */ 
/*     */     
/* 347 */     menuElements.add(new Text_Title_v2_TextLR(Game.lang.get("Civilization"), CFG.BUTTON_WIDTH / 4, Images.boxTitleBORDERWIDTH, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 4, ""));
/* 348 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/* 350 */     menuElements.add(new ButtonStatsRectIMG(Game.lang
/* 351 */           .get("UnlockedTechnologies"), Game_Calendar.IMG_TECHNOLOGY, paddingLeft, buttonY, buttonW, buttonH, maxIconW));
/*     */     
/* 353 */     menuElements.add(new Text_StaticBG_Compare(true, Game.lang.get("UnlockedTechnologies"), Game_Calendar.IMG_TECHNOLOGY, "" + CFG.getNumberWithSpaces("" + Game.getCiv(civLeft).getResearchedTechnologies()), rightPosX, buttonY, rightW, buttonH, (Game.getCiv(civLeft).getResearchedTechnologies() > Game.getCiv(civRight).getResearchedTechnologies())));
/* 354 */     menuElements.add(new Text_StaticBG_Compare(false, Game.lang.get("UnlockedTechnologies"), Game_Calendar.IMG_TECHNOLOGY, "" + CFG.getNumberWithSpaces("" + Game.getCiv(civRight).getResearchedTechnologies()), rightPosX2, buttonY, rightW, buttonH, (Game.getCiv(civLeft).getResearchedTechnologies() < Game.getCiv(civRight).getResearchedTechnologies())));
/* 355 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/* 357 */     menuElements.add(new ButtonStatsRectIMG(Game.lang
/* 358 */           .get("UnlockedLegacy"), Images.legacy, paddingLeft, buttonY, buttonW, buttonH, maxIconW));
/*     */     
/* 360 */     menuElements.add(new Text_StaticBG_Compare(true, Game.lang.get("UnlockedLegacy"), Images.legacy, "" + CFG.getNumberWithSpaces("" + Game.getCiv(civLeft).getLegaciesUnlocked()), rightPosX, buttonY, rightW, buttonH, (Game.getCiv(civLeft).getLegaciesUnlocked() > Game.getCiv(civRight).getLegaciesUnlocked())));
/* 361 */     menuElements.add(new Text_StaticBG_Compare(false, Game.lang.get("UnlockedLegacy"), Images.legacy, "" + CFG.getNumberWithSpaces("" + Game.getCiv(civRight).getLegaciesUnlocked()), rightPosX2, buttonY, rightW, buttonH, (Game.getCiv(civLeft).getLegaciesUnlocked() < Game.getCiv(civRight).getLegaciesUnlocked())));
/* 362 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/* 364 */     menuElements.add(new ButtonStatsRectIMG(Game.lang
/* 365 */           .get("CivilizationAdvantages"), Images.advantages, paddingLeft, buttonY, buttonW, buttonH, maxIconW));
/*     */     
/* 367 */     menuElements.add(new Text_StaticBG_Compare(true, Game.lang.get("CivilizationAdvantages"), Images.advantages, "" + CFG.getNumberWithSpaces("" + (Game.getCiv(civLeft)).iAdvantagesSize), rightPosX, buttonY, rightW, buttonH, ((Game.getCiv(civLeft)).iAdvantagesSize > (Game.getCiv(civRight)).iAdvantagesSize)));
/* 368 */     menuElements.add(new Text_StaticBG_Compare(false, Game.lang.get("CivilizationAdvantages"), Images.advantages, "" + CFG.getNumberWithSpaces("" + (Game.getCiv(civRight)).iAdvantagesSize), rightPosX2, buttonY, rightW, buttonH, ((Game.getCiv(civLeft)).iAdvantagesSize < (Game.getCiv(civRight)).iAdvantagesSize)));
/* 369 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/* 371 */     menuElements.add(new ButtonStatsRectIMG(
/* 372 */           Game_Ages.getVassals(), Images.vassal, paddingLeft, buttonY, buttonW, buttonH, maxIconW));
/*     */     
/* 374 */     menuElements.add(new Text_StaticBG_Compare(true, Game.lang.get(Game_Ages.getVassals()), Images.vassal, "" + CFG.getNumberWithSpaces("" + (Game.getCiv(civLeft)).diplomacy.iVassalsSize), rightPosX, buttonY, rightW, buttonH, ((Game.getCiv(civLeft)).diplomacy.iVassalsSize > (Game.getCiv(civRight)).diplomacy.iVassalsSize)));
/* 375 */     menuElements.add(new Text_StaticBG_Compare(false, Game.lang.get(Game_Ages.getVassals()), Images.vassal, "" + CFG.getNumberWithSpaces("" + (Game.getCiv(civRight)).diplomacy.iVassalsSize), rightPosX2, buttonY, rightW, buttonH, ((Game.getCiv(civLeft)).diplomacy.iVassalsSize < (Game.getCiv(civRight)).diplomacy.iVassalsSize)));
/* 376 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */ 
/*     */ 
/*     */     
/* 380 */     menuElements.add(new Text_Title_v2_TextLR(Game.lang.get("Military"), CFG.BUTTON_WIDTH / 4, Images.boxTitleBORDERWIDTH, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 4, ""));
/* 381 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/* 383 */     menuElements.add(new ButtonStatsRectIMG(Game.lang
/* 384 */           .get("MaximumManpower"), Game_Calendar.IMG_MANPOWER, paddingLeft, buttonY, buttonW, buttonH, maxIconW));
/*     */     
/* 386 */     menuElements.add(new Text_StaticBG_Compare(true, Game.lang.get("MaximumManpower"), Game_Calendar.IMG_MANPOWER, "" + CFG.getNumberWithSpaces("" + (int)(Game.getCiv(civLeft)).fManpowerMax), rightPosX, buttonY, rightW, buttonH, ((Game.getCiv(civLeft)).fManpowerMax > (Game.getCiv(civRight)).fManpowerMax)));
/* 387 */     menuElements.add(new Text_StaticBG_Compare(false, Game.lang.get("MaximumManpower"), Game_Calendar.IMG_MANPOWER, "" + CFG.getNumberWithSpaces("" + (int)(Game.getCiv(civRight)).fManpowerMax), rightPosX2, buttonY, rightW, buttonH, ((Game.getCiv(civLeft)).fManpowerMax < (Game.getCiv(civRight)).fManpowerMax)));
/* 388 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */ 
/*     */     
/* 391 */     menuElements.add(new ButtonStatsRectIMG(Game.lang
/* 392 */           .get("RegimentsLimit"), Images.regimentsLimit, paddingLeft, buttonY, buttonW, buttonH, maxIconW));
/*     */     
/* 394 */     menuElements.add(new Text_StaticBG_Compare(true, Game.lang.get("RegimentsLimit"), Images.regimentsLimit, "" + CFG.getNumberWithSpaces("" + (Game.getCiv(civLeft)).iRegimentsLimit), rightPosX, buttonY, rightW, buttonH, ((Game.getCiv(civLeft)).iRegimentsLimit > (Game.getCiv(civRight)).iRegimentsLimit)));
/* 395 */     menuElements.add(new Text_StaticBG_Compare(false, Game.lang.get("RegimentsLimit"), Images.regimentsLimit, "" + CFG.getNumberWithSpaces("" + (Game.getCiv(civRight)).iRegimentsLimit), rightPosX2, buttonY, rightW, buttonH, ((Game.getCiv(civLeft)).iRegimentsLimit < (Game.getCiv(civRight)).iRegimentsLimit)));
/* 396 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/* 398 */     menuElements.add(new ButtonStatsRectIMG(Game.lang
/* 399 */           .get("Discipline"), Images.discipline, paddingLeft, buttonY, buttonW, buttonH, maxIconW));
/*     */     
/* 401 */     menuElements.add(new Text_StaticBG_Compare(true, Game.lang.get("Discipline"), Images.discipline, "" + (int)((Game.getCiv(civLeft)).civBonuses.Discipline * 100.0F) + "%", rightPosX, buttonY, rightW, buttonH, ((Game.getCiv(civLeft)).civBonuses.Discipline > (Game.getCiv(civRight)).civBonuses.Discipline)));
/* 402 */     menuElements.add(new Text_StaticBG_Compare(false, Game.lang.get("Discipline"), Images.discipline, "" + (int)((Game.getCiv(civRight)).civBonuses.Discipline * 100.0F) + "%", rightPosX2, buttonY, rightW, buttonH, ((Game.getCiv(civLeft)).civBonuses.Discipline < (Game.getCiv(civRight)).civBonuses.Discipline)));
/* 403 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/* 405 */     menuElements.add(new ButtonStatsRectIMG(Game.lang
/* 406 */           .get("BattleWidth"), Images.battleWidth, paddingLeft, buttonY, buttonW, buttonH, maxIconW));
/*     */     
/* 408 */     menuElements.add(new Text_StaticBG_Compare(true, Game.lang.get("BattleWidth"), Images.battleWidth, "" + CFG.getNumberWithSpaces("" + BattleManager.getBattleWidth(civLeft)), rightPosX, buttonY, rightW, buttonH, (BattleManager.getBattleWidth(civLeft) > BattleManager.getBattleWidth(civRight))));
/* 409 */     menuElements.add(new Text_StaticBG_Compare(false, Game.lang.get("BattleWidth"), Images.battleWidth, "" + CFG.getNumberWithSpaces("" + BattleManager.getBattleWidth(civRight)), rightPosX2, buttonY, rightW, buttonH, (BattleManager.getBattleWidth(civLeft) < BattleManager.getBattleWidth(civRight))));
/* 410 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/* 412 */     menuElements.add(new ButtonStatsRectIMG(Game.lang
/* 413 */           .get("AggressiveExpansion"), Images.aggressiveExpansion, paddingLeft, buttonY, buttonW, buttonH, maxIconW));
/*     */     
/* 415 */     menuElements.add(new Text_StaticBG_Compare(true, Game.lang.get("AggressiveExpansion"), Images.aggressiveExpansion, "" + (int)Game.getCiv(civLeft).getAggressiveExpansion(), rightPosX, buttonY, rightW, buttonH, (Game.getCiv(civLeft).getAggressiveExpansion() < Game.getCiv(civRight).getAggressiveExpansion())));
/* 416 */     menuElements.add(new Text_StaticBG_Compare(false, Game.lang.get("AggressiveExpansion"), Images.aggressiveExpansion, "" + (int)Game.getCiv(civRight).getAggressiveExpansion(), rightPosX2, buttonY, rightW, buttonH, (Game.getCiv(civLeft).getAggressiveExpansion() > Game.getCiv(civRight).getAggressiveExpansion())));
/* 417 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/* 419 */     menuElements.add(new ButtonStatsRectIMG(Game.lang
/* 420 */           .get("WarWeariness"), Images.weariness, paddingLeft, buttonY, buttonW, buttonH, maxIconW));
/*     */     
/* 422 */     menuElements.add(new Text_StaticBG_Compare(true, Game.lang.get("WarWeariness"), Images.weariness, "" + (int)Game.getCiv(civLeft).getWarWeariness(), rightPosX, buttonY, rightW, buttonH, (Game.getCiv(civLeft).getWarWeariness() < Game.getCiv(civRight).getWarWeariness())));
/* 423 */     menuElements.add(new Text_StaticBG_Compare(false, Game.lang.get("WarWeariness"), Images.weariness, "" + (int)Game.getCiv(civRight).getWarWeariness(), rightPosX2, buttonY, rightW, buttonH, (Game.getCiv(civLeft).getWarWeariness() > Game.getCiv(civRight).getWarWeariness())));
/* 424 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */ 
/*     */     
/* 427 */     menuElements.add(new Text_Title_v2_TextLR(Game.lang.get("Capital"), CFG.BUTTON_WIDTH / 4, Images.boxTitleBORDERWIDTH, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 4, ""));
/* 428 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/* 430 */     menuElements.add(new TextIcon2_Horizontal((Game.getCiv(civLeft).getCapitalProvinceID() >= 0) ? Game.getProvince(Game.getCiv(civLeft).getCapitalProvinceID()).getProvinceName() : "", Images.capital, paddingLeft, buttonY, buttonW, buttonH, maxIconW)
/*     */         {
/*     */           public void actionElement() {
/* 433 */             if (Game.getCiv(InGame_Civ_Compare.civLeft).getCapitalProvinceID() >= 0) {
/* 434 */               if (Game.iActiveProvince == Game.getCiv(InGame_Civ_Compare.civLeft).getCapitalProvinceID()) {
/* 435 */                 Game.menuManager.hideCourtCiv();
/* 436 */                 Game.menuManager.setVisibleInGame_Civ(false);
/*     */                 
/* 438 */                 Game.setActiveProvinceID(Game.getCiv(InGame_Civ_Compare.civLeft).getCapitalProvinceID());
/* 439 */                 Game.menuManager.rebuildInGame_ProvinceInfo(true);
/* 440 */                 ProvinceBorderManager.action.setProvinceID(Game.iActiveProvince);
/*     */               } else {
/*     */                 
/* 443 */                 Game.mapCoords.centerToProvinceID(Game.getCiv(InGame_Civ_Compare.civLeft).getCapitalProvinceID());
/*     */                 
/* 445 */                 Game.setActiveProvinceID(Game.getCiv(InGame_Civ_Compare.civLeft).getCapitalProvinceID());
/* 446 */                 ProvinceBorderManager.action.setProvinceID(Game.iActiveProvince);
/*     */               } 
/*     */             }
/*     */           }
/*     */ 
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 454 */             if (Game.getCiv(InGame_Civ_Compare.civLeft).getCapitalProvinceID() >= 0) {
/* 455 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 456 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */               
/* 458 */               nData.add(new MenuElement_HoverElement_Type_FlagCiv_Title(InGame_Civ_Compare.civLeft, Game.lang.get("Capital") + ": " + Game.getProvince(Game.getCiv(InGame_Civ_Compare.civLeft).getCapitalProvinceID()).getProvinceName()));
/* 459 */               nElements.add(new MenuElement_HoverElement(nData));
/* 460 */               nData.clear();
/*     */               
/* 462 */               nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Population") + ": ", CFG.getNumberWithSpaces("" + Game.getProvince(Game.getCiv(InGame_Civ_Compare.civLeft).getCapitalProvinceID()).getPopulationTotal()), Images.population, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.COLOR_POPULATION));
/* 463 */               nElements.add(new MenuElement_HoverElement(nData));
/* 464 */               nData.clear();
/*     */               
/* 466 */               nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Economy") + ": ", CFG.getPrecision2(Game.getProvince(Game.getCiv(InGame_Civ_Compare.civLeft).getCapitalProvinceID()).getEconomyWithBonuses(), 10), Game_Calendar.IMG_ECONOMY, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 467 */               nElements.add(new MenuElement_HoverElement(nData));
/* 468 */               nData.clear();
/*     */               
/* 470 */               nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Income") + ": ", CFG.getPrecision2(Game.getProvince(Game.getCiv(InGame_Civ_Compare.civLeft).getCapitalProvinceID()).getProvinceIncome() - (Game.getProvince(Game.getCiv(InGame_Civ_Compare.civLeft).getCapitalProvinceID())).fProvinceMaintenance, 100), Images.gold, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 471 */               nElements.add(new MenuElement_HoverElement(nData));
/* 472 */               nData.clear();
/*     */               
/* 474 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*     */             } else {
/*     */               
/* 477 */               this.menuElementHover = null;
/*     */             } 
/*     */           }
/*     */         });
/* 481 */     menuElements.add(new TextIcon2_Horizontal((Game.getCiv(civRight).getCapitalProvinceID() >= 0) ? Game.getProvince(Game.getCiv(civRight).getCapitalProvinceID()).getProvinceName() : "", Images.capital, paddingLeft + buttonW + CFG.PADDING, buttonY, buttonW, buttonH, maxIconW)
/*     */         {
/*     */           public void actionElement() {
/* 484 */             if (Game.getCiv(InGame_Civ_Compare.civRight).getCapitalProvinceID() >= 0) {
/* 485 */               if (Game.iActiveProvince == Game.getCiv(InGame_Civ_Compare.civRight).getCapitalProvinceID()) {
/* 486 */                 Game.menuManager.hideCourtCiv();
/* 487 */                 Game.menuManager.setVisibleInGame_Civ(false);
/*     */                 
/* 489 */                 Game.setActiveProvinceID(Game.getCiv(InGame_Civ_Compare.civRight).getCapitalProvinceID());
/* 490 */                 Game.menuManager.rebuildInGame_ProvinceInfo(true);
/* 491 */                 ProvinceBorderManager.action.setProvinceID(Game.iActiveProvince);
/*     */               } else {
/*     */                 
/* 494 */                 Game.mapCoords.centerToProvinceID(Game.getCiv(InGame_Civ_Compare.civRight).getCapitalProvinceID());
/*     */                 
/* 496 */                 Game.setActiveProvinceID(Game.getCiv(InGame_Civ_Compare.civRight).getCapitalProvinceID());
/* 497 */                 ProvinceBorderManager.action.setProvinceID(Game.iActiveProvince);
/*     */               } 
/*     */             }
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 504 */             if (Game.getCiv(InGame_Civ_Compare.civRight).getCapitalProvinceID() >= 0) {
/* 505 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 506 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */               
/* 508 */               nData.add(new MenuElement_HoverElement_Type_FlagCiv_Title(InGame_Civ_Compare.civRight, Game.lang.get("Capital") + ": " + Game.getProvince(Game.getCiv(InGame_Civ_Compare.civRight).getCapitalProvinceID()).getProvinceName()));
/* 509 */               nElements.add(new MenuElement_HoverElement(nData));
/* 510 */               nData.clear();
/*     */               
/* 512 */               nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Population") + ": ", CFG.getNumberWithSpaces("" + Game.getProvince(Game.getCiv(InGame_Civ_Compare.civRight).getCapitalProvinceID()).getPopulationTotal()), Images.population, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.COLOR_POPULATION));
/* 513 */               nElements.add(new MenuElement_HoverElement(nData));
/* 514 */               nData.clear();
/*     */               
/* 516 */               nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Economy") + ": ", CFG.getPrecision2(Game.getProvince(Game.getCiv(InGame_Civ_Compare.civRight).getCapitalProvinceID()).getEconomyWithBonuses(), 10), Game_Calendar.IMG_ECONOMY, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 517 */               nElements.add(new MenuElement_HoverElement(nData));
/* 518 */               nData.clear();
/*     */               
/* 520 */               nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Income") + ": ", CFG.getPrecision2(Game.getProvince(Game.getCiv(InGame_Civ_Compare.civRight).getCapitalProvinceID()).getProvinceIncome() - (Game.getProvince(Game.getCiv(InGame_Civ_Compare.civRight).getCapitalProvinceID())).fProvinceMaintenance, 100), Images.gold, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 521 */               nElements.add(new MenuElement_HoverElement(nData));
/* 522 */               nData.clear();
/*     */               
/* 524 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*     */             } else {
/*     */               
/* 527 */               this.menuElementHover = null;
/*     */             } 
/*     */           }
/*     */         });
/* 531 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/* 533 */     menuElements.add(new ButtonStatsRectIMG(Game.lang
/* 534 */           .get("CapitalCity"), Images.capital, paddingLeft, buttonY, buttonW, buttonH, maxIconW));
/*     */     
/* 536 */     menuElements.add(new Text_StaticBG_Compare(true, Game.lang.get("CapitalCity"), Images.capital, "" + CFG.getNumberWithSpaces("" + Game.getCiv(civLeft).getCapitalLevel()), rightPosX, buttonY, rightW, buttonH, (Game.getCiv(civLeft).getCapitalLevel() > Game.getCiv(civRight).getCapitalLevel())));
/* 537 */     menuElements.add(new Text_StaticBG_Compare(false, Game.lang.get("CapitalCity"), Images.capital, "" + CFG.getNumberWithSpaces("" + Game.getCiv(civRight).getCapitalLevel()), rightPosX2, buttonY, rightW, buttonH, (Game.getCiv(civLeft).getCapitalLevel() < Game.getCiv(civRight).getCapitalLevel())));
/* 538 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/* 540 */     menuElements.add(new ButtonStatsRectIMG(Game.lang
/* 541 */           .get("MilitaryAcademy"), Game_Calendar.IMG_MANPOWER, paddingLeft, buttonY, buttonW, buttonH, maxIconW));
/*     */     
/* 543 */     menuElements.add(new Text_StaticBG_Compare(true, Game.lang.get("MilitaryAcademy"), Game_Calendar.IMG_MANPOWER, "" + CFG.getNumberWithSpaces("" + Game.getCiv(civLeft).getMilitaryAcademyLevel()), rightPosX, buttonY, rightW, buttonH, (Game.getCiv(civLeft).getMilitaryAcademyLevel() > Game.getCiv(civRight).getMilitaryAcademyLevel())));
/* 544 */     menuElements.add(new Text_StaticBG_Compare(false, Game.lang.get("MilitaryAcademy"), Game_Calendar.IMG_MANPOWER, "" + CFG.getNumberWithSpaces("" + Game.getCiv(civRight).getMilitaryAcademyLevel()), rightPosX2, buttonY, rightW, buttonH, (Game.getCiv(civLeft).getMilitaryAcademyLevel() < Game.getCiv(civRight).getMilitaryAcademyLevel())));
/* 545 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/* 547 */     menuElements.add(new ButtonStatsRectIMG(Game.lang
/* 548 */           .get("MilitaryAcademyForGenerals"), Images.general, paddingLeft, buttonY, buttonW, buttonH, maxIconW));
/*     */     
/* 550 */     menuElements.add(new Text_StaticBG_Compare(true, Game.lang.get("MilitaryAcademyForGenerals"), Images.general, "" + CFG.getNumberWithSpaces("" + Game.getCiv(civLeft).getMilitaryAcademyForGeneralsLevel()), rightPosX, buttonY, rightW, buttonH, (Game.getCiv(civLeft).getMilitaryAcademyForGeneralsLevel() > Game.getCiv(civRight).getMilitaryAcademyForGeneralsLevel())));
/* 551 */     menuElements.add(new Text_StaticBG_Compare(false, Game.lang.get("MilitaryAcademyForGenerals"), Images.general, "" + CFG.getNumberWithSpaces("" + Game.getCiv(civRight).getMilitaryAcademyForGeneralsLevel()), rightPosX2, buttonY, rightW, buttonH, (Game.getCiv(civLeft).getMilitaryAcademyForGeneralsLevel() < Game.getCiv(civRight).getMilitaryAcademyForGeneralsLevel())));
/* 552 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/* 554 */     menuElements.add(new ButtonStatsRectIMG(Game.lang
/* 555 */           .get("SupremeCourt"), Images.stability, paddingLeft, buttonY, buttonW, buttonH, maxIconW));
/*     */     
/* 557 */     menuElements.add(new Text_StaticBG_Compare(true, Game.lang.get("SupremeCourt"), Images.stability, "" + CFG.getNumberWithSpaces("" + Game.getCiv(civLeft).getSupremeCourtLevel()), rightPosX, buttonY, rightW, buttonH, (Game.getCiv(civLeft).getSupremeCourtLevel() > Game.getCiv(civRight).getSupremeCourtLevel())));
/* 558 */     menuElements.add(new Text_StaticBG_Compare(false, Game.lang.get("SupremeCourt"), Images.stability, "" + CFG.getNumberWithSpaces("" + Game.getCiv(civRight).getSupremeCourtLevel()), rightPosX2, buttonY, rightW, buttonH, (Game.getCiv(civLeft).getSupremeCourtLevel() < Game.getCiv(civRight).getSupremeCourtLevel())));
/* 559 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/* 561 */     if ((Game.getCiv(civLeft)).canBuildNuke || (Game.getCiv(civRight)).canBuildNuke) {
/* 562 */       menuElements.add(new ButtonStatsRectIMG(Game.lang
/* 563 */             .get("NuclearReactor"), Images.nuke, paddingLeft, buttonY, buttonW, buttonH, maxIconW));
/*     */       
/* 565 */       menuElements.add(new Text_StaticBG_Compare(true, Game.lang.get("NuclearReactor"), Images.nuke, "" + CFG.getNumberWithSpaces("" + Game.getCiv(civLeft).getNuclearReactorLevel()), rightPosX, buttonY, rightW, buttonH, (Game.getCiv(civLeft).getNuclearReactorLevel() > Game.getCiv(civRight).getNuclearReactorLevel())));
/* 566 */       menuElements.add(new Text_StaticBG_Compare(false, Game.lang.get("NuclearReactor"), Images.nuke, "" + CFG.getNumberWithSpaces("" + Game.getCiv(civRight).getNuclearReactorLevel()), rightPosX2, buttonY, rightW, buttonH, (Game.getCiv(civLeft).getNuclearReactorLevel() < Game.getCiv(civRight).getNuclearReactorLevel())));
/* 567 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     } 
/*     */     
/* 570 */     int menuHeight = Math.min(buttonY, CFG.GAME_HEIGHT - menuY - CFG.PADDING * 3);
/*     */     
/* 572 */     menuElements.add(new Empty(0, 0, menuWidth, Math.max(buttonY, menuHeight)));
/*     */     
/* 574 */     initMenu((MenuTitle)new MenuTitleIMG_DoubleText(Game.lang.get("CompareCivilizations"), Game.getCiv(civLeft).getCivName() + " - " + Game.getCiv(civRight).getCivName(), false, false, Images.title500)
/*     */         {
/*     */           public long getTime() {
/* 577 */             return InGame_Civ_Compare.lTime2;
/*     */           }
/*     */         }menuX, menuY, menuWidth, menuHeight, menuElements, false, true);
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 584 */     if (lTime + 60L >= CFG.currentTimeMillis) {
/* 585 */       iTranslateX = iTranslateX - CFG.BUTTON_WIDTH + (int)(CFG.BUTTON_WIDTH * (float)(CFG.currentTimeMillis - lTime) / 60.0F);
/*     */     }
/*     */     
/* 588 */     Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() - getTitle().getHeight() + iTranslateY, getWidth(), getHeight() + getTitle().getHeight() + CFG.PADDING);
/* 589 */     Renderer.drawMenusBox(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight() + CFG.PADDING, false, Images.insideTop500, Images.insideBot500);
/* 590 */     ImageManager.getImage(Images.civInfoOver).draw2(oSB, getPosX() + getWidth() / 2 - ImageManager.getImage(Images.civInfoOver).getWidth() / 2 + iTranslateX, getPosY() + iTranslateY, getWidth(), Math.min(getHeight(), ImageManager.getImage(Images.civInfoOver).getHeight()));
/*     */     
/* 592 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setVisible(boolean visible) {
/* 597 */     super.setVisible(visible);
/* 598 */     lTime = CFG.currentTimeMillis;
/* 599 */     lTime2 = lTime;
/*     */   }
/*     */ 
/*     */   
/*     */   public void actionCloseMenu() {
/* 604 */     super.actionCloseMenu();
/* 605 */     InGame_Civ.actionOnClose();
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusInGame\Civ\InGame_Civ_Compare.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */