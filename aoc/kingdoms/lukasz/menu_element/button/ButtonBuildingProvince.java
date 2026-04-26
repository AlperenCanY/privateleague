/*     */ package aoc.kingdoms.lukasz.menu_element.button;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*     */ import aoc.kingdoms.lukasz.map.BuildingsManager;
/*     */ import aoc.kingdoms.lukasz.map.province.ProvinceDraw;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Button_TextBonus;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Empty;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Image;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Line;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG_Clear;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Province.InGame_ProvinceInfo;
/*     */ import aoc.kingdoms.lukasz.textures.Image;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ public class ButtonBuildingProvince
/*     */   extends Button
/*     */ {
/*     */   public int building;
/*     */   public int buildingID;
/*     */   public boolean underConstruction;
/*     */   
/*     */   public ButtonBuildingProvince(int iPosX, int iPosY, int building, int buildingID, boolean underConstruction) {
/*  39 */     init((String)null, CFG.FONT_REGULAR_SMALL, this.iTextPositionX, iPosX, iPosY, getButtonWidth(), getButtonHeight(), true, true, false, false);
/*     */     
/*  41 */     this.building = building;
/*  42 */     this.buildingID = buildingID;
/*     */     
/*  44 */     this.underConstruction = underConstruction;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void drawButtonBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/*     */     try {
/*  50 */       ((Image)BuildingsManager.buildingImages.get(((BuildingsManager.Buildings)BuildingsManager.buildings.get(this.building)).ImageID[this.buildingID])).draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, ImageManager.getImage(Images.buildingsFrameSmall).getWidth(), ImageManager.getImage(Images.buildingsFrameSmall).getHeight());
/*  51 */     } catch (Exception exception) {}
/*     */ 
/*     */ 
/*     */     
/*  55 */     ImageManager.getImage(Images.buildingsFrameSmall).draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY);
/*     */     
/*  57 */     if (this.underConstruction) {
/*  58 */       float fUnderConstruction = Game.getProvince(InGame_ProvinceInfo.iProvinceID).underConstruction(this.building, this.buildingID);
/*     */       
/*  60 */       if (fUnderConstruction < 0.0F) {
/*  61 */         this.underConstruction = false;
/*  62 */         fUnderConstruction = 0.0F;
/*     */       } 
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
/*  85 */       oSB.setColor(new Color(ProvinceDraw.progressBarBG));
/*  86 */       ImageManager.getImage(Images.progressBarFrameMask).draw(oSB, getPosX() + getWidth() / 2 - ImageManager.getImage(Images.progressBarFrameMask).getWidth() / 2 + iTranslateX, getPosY() - CFG.PADDING + getHeight() - ImageManager.getImage(Images.progressBarFrame).getHeight() / 2 - ImageManager.getImage(Images.progressBarFrameMask).getHeight() / 2 + iTranslateY);
/*     */       
/*  88 */       oSB.setColor(new Color(ProvinceDraw.progressBar));
/*  89 */       ImageManager.getImage(Images.progressBarFrameMask).draw(oSB, getPosX() + getWidth() / 2 - ImageManager.getImage(Images.progressBarFrameMask).getWidth() / 2 + iTranslateX, getPosY() - CFG.PADDING + getHeight() - ImageManager.getImage(Images.progressBarFrame).getHeight() / 2 - ImageManager.getImage(Images.progressBarFrameMask).getHeight() / 2 + iTranslateY, (int)(ImageManager.getImage(Images.progressBarFrameMask).getWidth() * (1.0F - fUnderConstruction)), ImageManager.getImage(Images.progressBarFrameMask).getHeight());
/*     */       
/*  91 */       oSB.setColor(Color.WHITE);
/*  92 */       ImageManager.getImage(Images.progressBarFrame).draw(oSB, getPosX() + getWidth() / 2 - ImageManager.getImage(Images.progressBarFrame).getWidth() / 2 + iTranslateX, getPosY() - CFG.PADDING + getHeight() - ImageManager.getImage(Images.progressBarFrame).getHeight() + iTranslateY);
/*     */     } 
/*     */     
/*  95 */     oSB.setColor(Color.WHITE);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {}
/*     */   
/*     */   public static int getButtonHeight() {
/* 102 */     return ImageManager.getImage(Images.buildingsFrameSmall).getHeight();
/*     */   }
/*     */   
/*     */   public static int getButtonWidth() {
/* 106 */     return ImageManager.getImage(Images.buildingsFrameSmall).getWidth();
/*     */   }
/*     */ 
/*     */   
/*     */   public void actionElement() {
/* 111 */     if (Game.getProvince(InGame_ProvinceInfo.iProvinceID).getCivID() == Game.player.iCivID && 
/* 112 */       Game.getProvince(InGame_ProvinceInfo.iProvinceID).isUnderConstruction(this.building, this.buildingID)) {
/* 113 */       Game.getProvince(InGame_ProvinceInfo.iProvinceID).cancelBuildingConstruction(Game.getProvince(InGame_ProvinceInfo.iProvinceID).getCivID(), this.building, this.buildingID);
/* 114 */       Game.menuManager.rebuildInGame_ProvinceInfo(false);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void buildElementHover() {
/* 121 */     this.menuElementHover = getHoverBuilding(this.building, this.buildingID, this.underConstruction, false);
/*     */   }
/*     */   
/*     */   public static MenuElement_Hover getHoverBuilding(int building, int buildingID, boolean underConstruction, boolean addBuild) {
/* 125 */     List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 126 */     List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */     
/* 128 */     if (Game.getProvince(InGame_ProvinceInfo.iProvinceID).getCivID() == Game.player.iCivID && Game.getProvince(InGame_ProvinceInfo.iProvinceID).isUnderConstruction(building, buildingID)) {
/* 129 */       nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("ClickToCancel"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 130 */       nElements.add(new MenuElement_HoverElement(nData));
/* 131 */       nData.clear();
/*     */     } 
/*     */     
/* 134 */     nData.add(new MenuElement_HoverElement_Type_TextTitle(((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).Name[buildingID], CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 135 */     nElements.add(new MenuElement_HoverElement(nData));
/* 136 */     nData.clear();
/*     */     
/* 138 */     nData.add(new MenuElement_HoverElement_Type_Line());
/* 139 */     nElements.add(new MenuElement_HoverElement(nData));
/* 140 */     nData.clear();
/*     */     
/* 142 */     if (underConstruction) {
/* 143 */       int constructionID = Game.getProvince(InGame_ProvinceInfo.iProvinceID).getConstructionID(building, buildingID);
/*     */       
/* 145 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("ConstructionWillBeCompleted") + ": ", CFG.FONT_REGULAR_SMALL));
/* 146 */       nData.add(new MenuElement_HoverElement_Type_Text("" + Game_Calendar.getDate_ByTurnID(Game_Calendar.TURN_ID + Game.getProvince(InGame_ProvinceInfo.iProvinceID).getBuildingsConstruction(constructionID).getConstructionTimeLeft()), CFG.FONT_REGULAR_SMALL, Colors.HOVER_IMPORTANT));
/* 147 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.time, CFG.PADDING, 0));
/* 148 */       nElements.add(new MenuElement_HoverElement(nData));
/* 149 */       nData.clear();
/*     */       
/* 151 */       nData.add(new MenuElement_HoverElement_Type_Line());
/* 152 */       nElements.add(new MenuElement_HoverElement(nData));
/* 153 */       nData.clear();
/*     */     } 
/*     */     
/* 156 */     if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).MonthlyIncome != null && ((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).MonthlyIncome[buildingID] != 0.0F) {
/* 157 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("MonthlyIncome") + ": ", ((((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).MonthlyIncome[buildingID] > 0.0F) ? "+" : "") + CFG.getPrecision2(((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).MonthlyIncome[buildingID], 100), Images.gold, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 158 */       nElements.add(new MenuElement_HoverElement(nData));
/* 159 */       nData.clear();
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 168 */     if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).TaxEfficiency != null && ((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).TaxEfficiency[buildingID] != 0.0F) {
/* 169 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("TaxEfficiency") + ": ", "" + ((((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).TaxEfficiency[buildingID] > 0.0F) ? "+" : "") + CFG.getPrecision2(((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).TaxEfficiency[buildingID], 100) + "%", Images.tax, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 170 */       nElements.add(new MenuElement_HoverElement(nData));
/* 171 */       nData.clear();
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 180 */     if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).LocalTaxEfficiency != null && ((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).LocalTaxEfficiency[buildingID] != 0.0F) {
/* 181 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("LocalTaxEfficiency") + ": ", "" + ((((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).LocalTaxEfficiency[buildingID] > 0.0F) ? "+" : "") + CFG.getPrecision2(((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).LocalTaxEfficiency[buildingID], 100) + "%", Images.tax, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 182 */       nElements.add(new MenuElement_HoverElement(nData));
/* 183 */       nData.clear();
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 192 */     if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).MaxInfrastructure != null && ((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).MaxInfrastructure[buildingID] != 0) {
/* 193 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("MaximumInfrastructureLevel") + ": ", "" + ((((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).MaxInfrastructure[buildingID] > 0) ? "+" : "") + ((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).MaxInfrastructure[buildingID], Images.infrastructure, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 194 */       nElements.add(new MenuElement_HoverElement(nData));
/* 195 */       nData.clear();
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 204 */     if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).BuildingSlots != null && ((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).BuildingSlots[buildingID] != 0) {
/* 205 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("BuildingSlots") + ": ", "" + ((((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).BuildingSlots[buildingID] > 0) ? "+" : "") + ((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).BuildingSlots[buildingID], Images.build, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 206 */       nElements.add(new MenuElement_HoverElement(nData));
/* 207 */       nData.clear();
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 216 */     if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).IncomeProduction != null && ((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).IncomeProduction[buildingID] != 0.0F) {
/* 217 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("IncomeProduction") + ": ", "" + ((((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).IncomeProduction[buildingID] > 0.0F) ? "+" : "") + CFG.getPrecision2(((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).IncomeProduction[buildingID], 100) + "%", Images.goods, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 218 */       nElements.add(new MenuElement_HoverElement(nData));
/* 219 */       nData.clear();
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 228 */     if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).ProductionEfficiency != null && ((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).ProductionEfficiency[buildingID] != 0.0F) {
/* 229 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("ProductionEfficiency") + ": ", "" + ((((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).ProductionEfficiency[buildingID] > 0.0F) ? "+" : "") + CFG.getPrecision2(((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).ProductionEfficiency[buildingID], 100) + "%", Images.goods, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 230 */       nElements.add(new MenuElement_HoverElement(nData));
/* 231 */       nData.clear();
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 240 */     if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).ProvinceMaintenance != null && ((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).ProvinceMaintenance[buildingID] != 0.0F) {
/* 241 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("ProvinceMaintenance") + ": ", "" + ((((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).ProvinceMaintenance[buildingID] > 0.0F) ? "+" : "") + CFG.getPrecision2(((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).ProvinceMaintenance[buildingID], 100) + "%", Images.gold, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 242 */       nElements.add(new MenuElement_HoverElement(nData));
/* 243 */       nData.clear();
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 252 */     if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).Economy != null && ((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).Economy[buildingID] != 0.0F) {
/* 253 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Economy") + ": ", "" + ((((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).Economy[buildingID] > 0.0F) ? "+" : "") + CFG.getPrecision2(((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).Economy[buildingID], 100) + "", Game_Calendar.IMG_ECONOMY, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 254 */       nElements.add(new MenuElement_HoverElement(nData));
/* 255 */       nData.clear();
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 264 */     if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).ConstructionCost != null && ((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).ConstructionCost[buildingID] != 0) {
/* 265 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("ConstructionCost") + ": ", "" + ((((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).ConstructionCost[buildingID] > 0) ? "+" : "") + CFG.getPrecision2((((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).ConstructionCost[buildingID] * 100), 100) + "%", Images.construction, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 266 */       nElements.add(new MenuElement_HoverElement(nData));
/* 267 */       nData.clear();
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 276 */     if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).ConstructionTimeBonus != null && ((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).ConstructionTimeBonus[buildingID] != 0) {
/* 277 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("ConstructionTime") + ": ", "" + ((((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).ConstructionTimeBonus[buildingID] > 0) ? "+" : "") + CFG.getPrecision2((((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).ConstructionTimeBonus[buildingID] * 100), 100) + "%", Images.buildTime, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 278 */       nElements.add(new MenuElement_HoverElement(nData));
/* 279 */       nData.clear();
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 288 */     if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).LocalGrowthRate != null && ((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).LocalGrowthRate[buildingID] != 0.0F) {
/* 289 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("LocalGrowthRate") + ": ", "" + ((((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).LocalGrowthRate[buildingID] > 0.0F) ? "+" : "") + CFG.getPrecision2(((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).LocalGrowthRate[buildingID], 100) + "%", Images.populationGrowth, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 290 */       nElements.add(new MenuElement_HoverElement(nData));
/* 291 */       nData.clear();
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 300 */     if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).InvestInEconomyCost != null && ((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).InvestInEconomyCost[buildingID] != 0.0F) {
/* 301 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("InvestInEconomyCost") + ": ", "" + ((((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).InvestInEconomyCost[buildingID] > 0.0F) ? "+" : "") + CFG.getPrecision2(((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).InvestInEconomyCost[buildingID] * 100.0F, 100) + "%", Game_Calendar.IMG_ECONOMY_UP, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 302 */       nElements.add(new MenuElement_HoverElement(nData));
/* 303 */       nData.clear();
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 312 */     if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).IncreaseGrowthRateCost != null && ((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).IncreaseGrowthRateCost[buildingID] != 0.0F) {
/* 313 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("IncreaseGrowthRateCost") + ": ", "" + ((((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).IncreaseGrowthRateCost[buildingID] > 0.0F) ? "+" : "") + CFG.getPrecision2(((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).IncreaseGrowthRateCost[buildingID] * 100.0F, 100) + "%", Images.populationUp, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 314 */       nElements.add(new MenuElement_HoverElement(nData));
/* 315 */       nData.clear();
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 324 */     if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).DevelopInfrastructureCost != null && ((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).DevelopInfrastructureCost[buildingID] != 0.0F) {
/* 325 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("DevelopInfrastructureCost") + ": ", "" + ((((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).DevelopInfrastructureCost[buildingID] > 0.0F) ? "+" : "") + CFG.getPrecision2(((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).DevelopInfrastructureCost[buildingID] * 100.0F, 100) + "%", Images.infrastructureUp, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 326 */       nElements.add(new MenuElement_HoverElement(nData));
/* 327 */       nData.clear();
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 336 */     if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).IncreaseManpowerCost != null && ((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).IncreaseManpowerCost[buildingID] != 0.0F) {
/* 337 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("IncreaseManpowerCost") + ": ", "" + ((((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).IncreaseManpowerCost[buildingID] > 0.0F) ? "+" : "") + CFG.getPrecision2(((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).IncreaseManpowerCost[buildingID] * 100.0F, 100) + "%", Game_Calendar.IMG_MANPOWER_UP, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 338 */       nElements.add(new MenuElement_HoverElement(nData));
/* 339 */       nData.clear();
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 348 */     if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).IncreaseTaxEfficiencyCost != null && ((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).IncreaseTaxEfficiencyCost[buildingID] != 0.0F) {
/* 349 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("IncreaseTaxEfficiencyCost") + ": ", "" + ((((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).IncreaseTaxEfficiencyCost[buildingID] > 0.0F) ? "+" : "") + CFG.getPrecision2(((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).IncreaseTaxEfficiencyCost[buildingID] * 100.0F, 100) + "%", Images.taxUp, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 350 */       nElements.add(new MenuElement_HoverElement(nData));
/* 351 */       nData.clear();
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 360 */     if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).ResearchPoints != null && ((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).ResearchPoints[buildingID] != 0.0F) {
/* 361 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("ResearchPerMonth") + ": ", "" + ((((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).ResearchPoints[buildingID] > 0.0F) ? "+" : "") + CFG.getPrecision2(((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).ResearchPoints[buildingID], 100), Game_Calendar.IMG_TECHNOLOGY, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 362 */       nElements.add(new MenuElement_HoverElement(nData));
/* 363 */       nData.clear();
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 372 */     if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).MonthlyLegacy != null && ((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).MonthlyLegacy[buildingID] != 0.0F) {
/* 373 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("MonthlyLegacy") + ": ", "" + ((((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).MonthlyLegacy[buildingID] > 0.0F) ? "+" : "") + CFG.getPrecision2(((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).MonthlyLegacy[buildingID], 100) + "", Images.legacy, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 374 */       nElements.add(new MenuElement_HoverElement(nData));
/* 375 */       nData.clear();
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 384 */     if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).MaximumManpower != null && ((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).MaximumManpower[buildingID] != 0) {
/* 385 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("MaximumManpower") + ": ", "" + ((((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).MaximumManpower[buildingID] > 0) ? "+" : "") + CFG.getPrecision2(((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).MaximumManpower[buildingID], 1) + "", Game_Calendar.IMG_MANPOWER_UP, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 386 */       nElements.add(new MenuElement_HoverElement(nData));
/* 387 */       nData.clear();
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 396 */     if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).LocalManpower != null && ((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).LocalManpower[buildingID] != 0.0F) {
/* 397 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("LocalManpower") + ": ", "" + ((((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).LocalManpower[buildingID] > 0.0F) ? "+" : "") + CFG.getPrecision2(((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).LocalManpower[buildingID] * 100.0F, 1) + "%", Game_Calendar.IMG_MANPOWER_UP, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 398 */       nElements.add(new MenuElement_HoverElement(nData));
/* 399 */       nData.clear();
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 408 */     if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).RecruitArmyCostInProvince != null && ((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).RecruitArmyCostInProvince[buildingID] != 0.0F) {
/* 409 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("ArmyRecruitmentCostInProvince") + ": ", "" + ((((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).RecruitArmyCostInProvince[buildingID] > 0.0F) ? "+" : "") + CFG.getPrecision2(((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).RecruitArmyCostInProvince[buildingID], 100) + "%", Images.gold, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 410 */       nElements.add(new MenuElement_HoverElement(nData));
/* 411 */       nData.clear();
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 420 */     if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).DefenseBonus != null && ((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).DefenseBonus[buildingID] != 0) {
/* 421 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("DefenseBonus") + ": ", "" + ((((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).DefenseBonus[buildingID] > 0) ? "+" : "") + CFG.getPrecision2(((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).DefenseBonus[buildingID], 100), Images.defense, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 422 */       nElements.add(new MenuElement_HoverElement(nData));
/* 423 */       nData.clear();
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 432 */     if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).FortLevel != null && ((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).FortLevel[buildingID] != 0) {
/* 433 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("DefenseLevel") + ": ", "" + ((((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).FortLevel[buildingID] > 0) ? "+" : "") + CFG.getPrecision2(((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).FortLevel[buildingID], 100), Images.fort, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 434 */       nElements.add(new MenuElement_HoverElement(nData));
/* 435 */       nData.clear();
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 444 */     if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).FortDefense != null && ((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).FortDefense[buildingID] != 0) {
/* 445 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("ProvinceDefense") + ": ", "" + ((((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).FortDefense[buildingID] > 0) ? "+" : "") + CFG.getPrecision2(((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).FortDefense[buildingID], 1), Game_Calendar.IMG_FORT_DEFENSE, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 446 */       nElements.add(new MenuElement_HoverElement(nData));
/* 447 */       nData.clear();
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 456 */     if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).ArmyMovementSpeed != null && ((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).ArmyMovementSpeed[buildingID] != 0.0F) {
/* 457 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("ArmyMovementSpeed") + ": ", "" + ((((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).ArmyMovementSpeed[buildingID] > 0.0F) ? "+" : "") + CFG.getPrecision2(((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).ArmyMovementSpeed[buildingID] * 100.0F, 100) + "%", Images.movementSpeed, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 458 */       nElements.add(new MenuElement_HoverElement(nData));
/* 459 */       nData.clear();
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 468 */     if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).CasualtiesNuclearAttacks != null && ((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).CasualtiesNuclearAttacks[buildingID] != 0.0F) {
/* 469 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("CasualtiesFromNuclearAttacks") + ": ", "" + ((((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).CasualtiesNuclearAttacks[buildingID] > 0.0F) ? "+" : "") + CFG.getPrecision2(((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).CasualtiesNuclearAttacks[buildingID] * 100.0F, 100) + "%", Images.nuke, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 470 */       nElements.add(new MenuElement_HoverElement(nData));
/* 471 */       nData.clear();
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 480 */     if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).DiseaseDeathRate != null && ((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).DiseaseDeathRate[buildingID] != 0.0F) {
/* 481 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("DiseasesDeathRate") + ": ", "" + ((((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).DiseaseDeathRate[buildingID] > 0.0F) ? "+" : "") + CFG.getPrecision2(((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).DiseaseDeathRate[buildingID] * 100.0F, 100) + "%", Images.disease, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 482 */       nElements.add(new MenuElement_HoverElement(nData));
/* 483 */       nData.clear();
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 492 */     if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).MaintenanceCost[buildingID] != 0.0F) {
/* 493 */       nData.add(new MenuElement_HoverElement_Type_Line());
/* 494 */       nElements.add(new MenuElement_HoverElement(nData));
/* 495 */       nData.clear();
/*     */       
/* 497 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("MaintenanceCost") + ": ", Game.lang.get("XPerMonth", "" + CFG.getPrecision2(((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).MaintenanceCost[buildingID], 1000)), Images.gold, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.COLOR_TEXT_MODIFIER_NEGATIVE));
/* 498 */       nElements.add(new MenuElement_HoverElement(nData));
/* 499 */       nData.clear();
/*     */     } 
/*     */     
/* 502 */     if (addBuild) {
/* 503 */       nData.add(new MenuElement_HoverElement_Type_Empty());
/* 504 */       nElements.add(new MenuElement_HoverElement(nData));
/* 505 */       nData.clear();
/*     */       
/* 507 */       nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("ConstructNewBuilding") + ": ", CFG.FONT_BOLD_SMALL));
/* 508 */       nData.add(new MenuElement_HoverElement_Type_TextTitle_BG_Clear(Game.getProvince(InGame_ProvinceInfo.iProvinceID).getProvinceName(), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 509 */       nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.build, CFG.PADDING, 0));
/* 510 */       nElements.add(new MenuElement_HoverElement(nData));
/* 511 */       nData.clear();
/*     */       
/* 513 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("BuildingSlots") + ": ", CFG.FONT_REGULAR_SMALL));
/* 514 */       nData.add(new MenuElement_HoverElement_Type_Text("" + Game.getProvince(InGame_ProvinceInfo.iProvinceID).getUsedBuildingsSlots() + " / " + (Game.getProvince(InGame_ProvinceInfo.iProvinceID)).iBuildingsLimit, CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 515 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.build, CFG.PADDING, 0));
/* 516 */       nElements.add(new MenuElement_HoverElement(nData));
/* 517 */       nData.clear();
/*     */     } 
/*     */     
/* 520 */     return new MenuElement_Hover(nElements)
/*     */       {
/*     */         public int getMinPosX() {
/* 523 */           return InGame_ProvinceInfo.HOVER_POSX;
/*     */         }
/*     */ 
/*     */         
/*     */         public void draw(SpriteBatch oSB, int nPosX, int nPosY) {
/* 528 */           nPosY = InGame_ProvinceInfo.HOVER_POSY + (CFG.GAME_HEIGHT - InGame_ProvinceInfo.HOVER_POSY) / 2 - this.iHeight / 2;
/* 529 */           super.draw(oSB, nPosX, nPosY);
/*     */         }
/*     */       };
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\button\ButtonBuildingProvince.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */