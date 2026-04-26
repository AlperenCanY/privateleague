/*     */ package aoc.kingdoms.lukasz.map;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.FileManager;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*     */ import aoc.kingdoms.lukasz.jakowski.SaveLoad.LoadManager;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonStatsRectIMG_Bonuses_Right_Color;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Button_TextBonus;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Button_TextBonusReligion;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Image;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Line;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Religion;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text;
/*     */ import aoc.kingdoms.lukasz.textures.Image;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.files.FileHandle;
/*     */ import com.badlogic.gdx.utils.GdxRuntimeException;
/*     */ import com.badlogic.gdx.utils.Json;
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
/*     */ public class ReligionManager
/*     */ {
/*  41 */   public List<Religion> lReligions = null;
/*  42 */   public List<Image> religionImages = new ArrayList<>();
/*  43 */   private int iReligionsSize = 0;
/*     */   
/*  45 */   public int maxWidth = 0;
/*  46 */   public int maxHeight = 0;
/*     */ 
/*     */   
/*     */   public static class Religion
/*     */   {
/*     */     public String Name;
/*     */     
/*     */     public String Icon;
/*     */     
/*     */     public int ReligionGroupID;
/*     */     
/*     */     public float[] Color;
/*     */     
/*     */     public boolean Tribal = false;
/*     */     
/*     */     public float MonthlyIncome;
/*     */     
/*     */     public float TaxEfficiency;
/*     */     
/*     */     public float ProvinceMaintenance;
/*     */     
/*     */     public float ProductionEfficiency;
/*     */     
/*     */     public float MonthlyLegacy;
/*     */     
/*     */     public float MaxManpower;
/*     */     
/*     */     public float ArmyMaintenance;
/*     */     
/*     */     public float RecruitmentTime;
/*     */     
/*     */     public float ConstructionCost;
/*     */     
/*     */     public float AdministrationBuildingsCost;
/*     */     
/*     */     public float MilitaryBuildingsCost;
/*     */     
/*     */     public float EconomyBuildingsCost;
/*     */     
/*     */     public float ConstructionTime;
/*     */     
/*     */     public int BuildingSlot;
/*     */     
/*     */     public float InvestInEconomyCost;
/*     */     
/*     */     public float IncreaseManpowerCost;
/*     */     
/*     */     public float IncreaseTaxEfficiencyCost;
/*     */     public float DevelopInfrastructureCost;
/*     */     public float RecruitArmyCost;
/*     */     public int GeneralAttack;
/*     */     public int GeneralDefense;
/*     */     public int UnitsAttack;
/*     */     public int UnitsDefense;
/*     */     public float AdvisorCost;
/*     */     public float GeneralCost;
/*     */     public float CoreCost;
/*     */     public float ReligionCost;
/*     */     public int MaxNumberOfLoans;
/*     */   }
/*     */   
/*     */   public final void loadReligions() {
/* 108 */     if (this.lReligions != null) {
/* 109 */       this.lReligions.clear();
/*     */     }
/* 111 */     this.lReligions = new ArrayList<>();
/*     */     
/*     */     try {
/* 114 */       FileHandle fileList = FileManager.loadFile("game/Religions.json");
/*     */       
/* 116 */       String fileContent = fileList.readString();
/* 117 */       Json json = new Json();
/*     */       
/* 119 */       json.setElementType(LoadManager.ConfigJson.class, "Data", Religion.class);
/* 120 */       LoadManager.ConfigJson data = (LoadManager.ConfigJson)json.fromJson(LoadManager.ConfigJson.class, fileContent);
/*     */       
/* 122 */       for (Object e : data.Data) {
/* 123 */         Religion tempData = (Religion)e;
/*     */         
/* 125 */         tempData.Name = Game.lang.get(tempData.Name);
/*     */         
/* 127 */         this.lReligions.add(tempData);
/*     */       } 
/*     */       
/* 130 */       this.iReligionsSize = this.lReligions.size();
/*     */       
/* 132 */       for (int j = 0; j < this.iReligionsSize; j++) {
/* 133 */         ((Religion)this.lReligions.get(j)).Color[0] = ((Religion)this.lReligions.get(j)).Color[0] / 255.0F;
/* 134 */         ((Religion)this.lReligions.get(j)).Color[1] = ((Religion)this.lReligions.get(j)).Color[1] / 255.0F;
/* 135 */         ((Religion)this.lReligions.get(j)).Color[2] = ((Religion)this.lReligions.get(j)).Color[2] / 255.0F;
/*     */       } 
/*     */       
/* 138 */       data = null;
/* 139 */     } catch (GdxRuntimeException ex) {
/* 140 */       CFG.LOG((Throwable)ex);
/*     */     } 
/*     */     int i;
/* 143 */     for (i = 0; i < this.iReligionsSize; i++) {
/*     */       try {
/* 145 */         if (FileManager.loadFile("gfx/religion/" + CFG.getRescouresPath_Short() + ((Religion)this.lReligions.get(i)).Icon).exists()) {
/* 146 */           this.religionImages.add(new Image(ImageManager.loadTexture("gfx/religion/" + CFG.getRescouresPath_Short() + ((Religion)this.lReligions.get(i)).Icon)));
/*     */         } else {
/*     */           
/* 149 */           this.religionImages.add(new Image(ImageManager.loadTexture("gfx/religion/" + CFG.getRescouresPath_Short_H() + ((Religion)this.lReligions.get(i)).Icon)));
/*     */         } 
/* 151 */       } catch (GdxRuntimeException ex) {
/* 152 */         this.religionImages.add(new Image(ImageManager.loadTexture("gfx/religion/" + CFG.getRescouresPath_Short() + "notfound.png")));
/*     */       } 
/*     */     } 
/*     */     
/* 156 */     for (i = 0; i < this.iReligionsSize; i++) {
/* 157 */       if (((Image)this.religionImages.get(i)).getWidth() > this.maxWidth) {
/* 158 */         this.maxWidth = ((Image)this.religionImages.get(i)).getWidth();
/*     */       }
/*     */       
/* 161 */       if (((Image)this.religionImages.get(i)).getHeight() > this.maxHeight) {
/* 162 */         this.maxHeight = ((Image)this.religionImages.get(i)).getHeight();
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final int getReligionsSize() {
/* 170 */     return this.iReligionsSize;
/*     */   }
/*     */   
/*     */   public final Religion getReligion(int i) {
/* 174 */     return this.lReligions.get(i);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final int getReligionConversionCost(int iProvinceID) {
/* 180 */     return Math.max(1, 
/*     */ 
/*     */         
/* 183 */         (int)((GameValues.religion.DEFAULT_CONVERSION_COST + Game.getProvince(iProvinceID).getGrowthRateWithBonuses() * GameValues.religion.CONVERSION_COST_PER_GROWTH_RATE) * (1.0F + Game.getCiv(Game.getProvince(iProvinceID).getCivID()).getInflation() + Game.getCiv(Game.getProvince(iProvinceID).getCivID()).getWarWeariness() * GameValues.warWeariness.WW_CONVERSION_COST_PER_POINT + (Game.getCiv(Game.getProvince(iProvinceID).getCivID())).civBonuses.ReligionCost / 100.0F) * (((Game.religionManager.getReligion(Game.getProvince(iProvinceID).getReligion())).ReligionGroupID != (Game.religionManager.getReligion(Game.getCiv(Game.getProvince(iProvinceID).getCivID()).getReligionID())).ReligionGroupID) ? GameValues.religion.CONVERSION_COST_DIFFERENT_RELIGION_GROUP : 1.0F)));
/*     */   }
/*     */   
/*     */   public final int getReligionConversionTime(int iProvinceID) {
/* 187 */     return 
/* 188 */       (int)(GameValues.religion.DEFAULT_CONVERSION_TIME + Math.min(GameValues.religion.DEFAULT_CONVERSION_TIME_POPULATION_MIN, Game.getProvince(iProvinceID).getPopulationTotal() / GameValues.religion.DEFAULT_CONVERSION_TIME_POPULATION) * (((Game.religionManager.getReligion(Game.getProvince(iProvinceID).getReligion())).ReligionGroupID != (Game.religionManager.getReligion(Game.getCiv(Game.getProvince(iProvinceID).getCivID()).getReligionID())).ReligionGroupID) ? GameValues.religion.CONVERSION_TIME_DIFFERENT_RELIGION_GROUP : 1.0F));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void updateCivBonuses(int iCivID, int religionID, int mod, boolean initMode) {
/* 194 */     (Game.getCiv(iCivID)).civBonuses.MonthlyIncome += (getReligion(religionID)).MonthlyIncome * mod;
/*     */     
/* 196 */     (Game.getCiv(iCivID)).civBonuses.TaxEfficiency += (getReligion(religionID)).TaxEfficiency * mod;
/* 197 */     (Game.getCiv(iCivID)).civBonuses.ProductionEfficiency += (getReligion(religionID)).ProductionEfficiency * mod;
/* 198 */     (Game.getCiv(iCivID)).civBonuses.ProvinceMaintenance += (getReligion(religionID)).ProvinceMaintenance * mod;
/*     */     
/* 200 */     if ((getReligion(religionID)).MonthlyLegacy != 0.0F) {
/* 201 */       Game.gameThread.addCivUpdateLegacyPerMonth(iCivID);
/*     */     }
/* 203 */     (Game.getCiv(iCivID)).civBonuses.MonthlyLegacy += (getReligion(religionID)).MonthlyLegacy * mod;
/*     */     
/* 205 */     if ((getReligion(religionID)).MaxManpower != 0.0F) {
/* 206 */       Game.gameThreadTurns.addCivUpdateMaxManpower(iCivID);
/*     */     }
/* 208 */     (Game.getCiv(iCivID)).civBonuses.MaxManpower += (getReligion(religionID)).MaxManpower * mod;
/*     */     
/* 210 */     if ((getReligion(religionID)).ArmyMaintenance != 0.0F) {
/* 211 */       (Game.getCiv(iCivID)).civBonuses.ArmyMaintenance += (getReligion(religionID)).ArmyMaintenance * mod;
/*     */       
/* 213 */       Game.gameThread.addCivUpdateArmyMaintenance(iCivID);
/*     */     } 
/*     */     
/* 216 */     (Game.getCiv(iCivID)).civBonuses.RecruitmentTime += (getReligion(religionID)).RecruitmentTime * mod;
/*     */     
/* 218 */     (Game.getCiv(iCivID)).civBonuses.RecruitArmyCost += (getReligion(religionID)).RecruitArmyCost * mod;
/*     */     
/* 220 */     (Game.getCiv(iCivID)).civBonuses.ConstructionCost += (getReligion(religionID)).ConstructionCost * mod;
/* 221 */     (Game.getCiv(iCivID)).civBonuses.AdministrationBuildingsCost += (getReligion(religionID)).AdministrationBuildingsCost * mod;
/* 222 */     (Game.getCiv(iCivID)).civBonuses.EconomyBuildingsCost += (getReligion(religionID)).EconomyBuildingsCost * mod;
/* 223 */     (Game.getCiv(iCivID)).civBonuses.MilitaryBuildingsCost += (getReligion(religionID)).MilitaryBuildingsCost * mod;
/*     */     
/* 225 */     (Game.getCiv(iCivID)).civBonuses.ConstructionTime += (getReligion(religionID)).ConstructionTime * mod;
/*     */     
/* 227 */     (Game.getCiv(iCivID)).civBonuses.InvestInEconomyCost += (getReligion(religionID)).InvestInEconomyCost * mod;
/* 228 */     (Game.getCiv(iCivID)).civBonuses.IncreaseTaxEfficiencyCost += (getReligion(religionID)).IncreaseTaxEfficiencyCost * mod;
/* 229 */     (Game.getCiv(iCivID)).civBonuses.DevelopInfrastructureCost += (getReligion(religionID)).DevelopInfrastructureCost * mod;
/* 230 */     (Game.getCiv(iCivID)).civBonuses.IncreaseManpowerCost += (getReligion(religionID)).IncreaseManpowerCost * mod;
/*     */     
/* 232 */     (Game.getCiv(iCivID)).civBonuses.GeneralAttack += (getReligion(religionID)).GeneralAttack * mod;
/* 233 */     (Game.getCiv(iCivID)).civBonuses.GeneralDefense += (getReligion(religionID)).GeneralDefense * mod;
/*     */     
/* 235 */     (Game.getCiv(iCivID)).civBonuses.UnitsAttack += (getReligion(religionID)).UnitsAttack * mod;
/* 236 */     (Game.getCiv(iCivID)).civBonuses.UnitsDefense += (getReligion(religionID)).UnitsDefense * mod;
/* 237 */     (Game.getCiv(iCivID)).civBonuses.MaxNumberOfLoans += (getReligion(religionID)).MaxNumberOfLoans * mod;
/* 238 */     (Game.getCiv(iCivID)).civBonuses.BuildingSlot += (getReligion(religionID)).BuildingSlot * mod;
/* 239 */     (Game.getCiv(iCivID)).civBonuses.AdvisorCost += (getReligion(religionID)).AdvisorCost * mod;
/* 240 */     (Game.getCiv(iCivID)).civBonuses.GeneralCost += (getReligion(religionID)).GeneralCost * mod;
/* 241 */     (Game.getCiv(iCivID)).civBonuses.ReligionCost += (getReligion(religionID)).ReligionCost * mod;
/* 242 */     (Game.getCiv(iCivID)).civBonuses.CoreCost += (getReligion(religionID)).CoreCost * mod;
/*     */     
/* 244 */     if (!initMode) {
/* 245 */       Game.getCiv(iCivID).updateProvincesIncomeAndExpenses();
/*     */     }
/*     */   }
/*     */   
/*     */   public final List<MenuElement> getMenuElements(int religionID, int iX, int iY, int iW, int iH) {
/* 250 */     List<MenuElement> mElementsToSort = new ArrayList<>();
/*     */     
/* 252 */     int maxIconW = ImageManager.getImage(Images.gold).getWidth() + CFG.PADDING * 2;
/*     */     
/* 254 */     if ((getReligion(religionID)).MonthlyIncome != 0.0F) {
/* 255 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses_Right_Color(Game.lang
/* 256 */             .get("MonthlyIncome") + "", (
/* 257 */             ((getReligion(religionID)).MonthlyIncome > 0.0F) ? "+" : "") + CFG.getPrecision2((getReligion(religionID)).MonthlyIncome, 100), Images.gold, iX, 0, iW, iH, maxIconW, 
/*     */ 
/*     */             
/* 260 */             ((getReligion(religionID)).MonthlyIncome == 0.0F) ? Colors.HOVER_NEUTRAL : (((getReligion(religionID)).MonthlyIncome < 0.0F) ? Colors.HOVER_NEGATIVE : Colors.HOVER_POSITIVE)));
/*     */     }
/*     */     
/* 263 */     if ((getReligion(religionID)).TaxEfficiency != 0.0F) {
/* 264 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses_Right_Color(Game.lang
/* 265 */             .get("TaxEfficiency") + "", (
/* 266 */             ((getReligion(religionID)).TaxEfficiency > 0.0F) ? "+" : "") + CFG.getPrecision2((getReligion(religionID)).TaxEfficiency, 100) + "%", Images.tax, iX, 0, iW, iH, maxIconW, 
/*     */ 
/*     */             
/* 269 */             ((getReligion(religionID)).TaxEfficiency == 0.0F) ? Colors.HOVER_NEUTRAL : (((getReligion(religionID)).TaxEfficiency < 0.0F) ? Colors.HOVER_NEGATIVE : Colors.HOVER_POSITIVE)));
/*     */     }
/*     */     
/* 272 */     if ((getReligion(religionID)).ProvinceMaintenance != 0.0F) {
/* 273 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses_Right_Color(Game.lang
/* 274 */             .get("ProvinceMaintenance") + "", (
/* 275 */             ((getReligion(religionID)).ProvinceMaintenance > 0.0F) ? "+" : "") + CFG.getPrecision2((getReligion(religionID)).ProvinceMaintenance, 100) + "%", Images.gold, iX, 0, iW, iH, maxIconW, 
/*     */ 
/*     */             
/* 278 */             ((getReligion(religionID)).ProvinceMaintenance == 0.0F) ? Colors.HOVER_NEUTRAL : (((getReligion(religionID)).ProvinceMaintenance > 0.0F) ? Colors.HOVER_NEGATIVE : Colors.HOVER_POSITIVE)));
/*     */     }
/*     */     
/* 281 */     if ((getReligion(religionID)).ProductionEfficiency != 0.0F) {
/* 282 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses_Right_Color(Game.lang
/* 283 */             .get("ProductionEfficiency") + "", (
/* 284 */             ((getReligion(religionID)).ProductionEfficiency > 0.0F) ? "+" : "") + CFG.getPrecision2((getReligion(religionID)).ProductionEfficiency, 100) + "%", Images.goods, iX, 0, iW, iH, maxIconW, 
/*     */ 
/*     */             
/* 287 */             ((getReligion(religionID)).ProductionEfficiency == 0.0F) ? Colors.HOVER_NEUTRAL : (((getReligion(religionID)).ProductionEfficiency < 0.0F) ? Colors.HOVER_NEGATIVE : Colors.HOVER_POSITIVE)));
/*     */     }
/*     */     
/* 290 */     if ((getReligion(religionID)).MonthlyLegacy != 0.0F) {
/* 291 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses_Right_Color(Game.lang
/* 292 */             .get("MonthlyLegacy") + "", (
/* 293 */             ((getReligion(religionID)).MonthlyLegacy > 0.0F) ? "+" : "") + CFG.getPrecision2((getReligion(religionID)).MonthlyLegacy, 100), Images.legacy, iX, 0, iW, iH, maxIconW, 
/*     */ 
/*     */             
/* 296 */             ((getReligion(religionID)).MonthlyLegacy == 0.0F) ? Colors.HOVER_NEUTRAL : (((getReligion(religionID)).MonthlyLegacy < 0.0F) ? Colors.HOVER_NEGATIVE : Colors.HOVER_POSITIVE)));
/*     */     }
/*     */     
/* 299 */     if ((getReligion(religionID)).MaxManpower != 0.0F) {
/* 300 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses_Right_Color(Game.lang
/* 301 */             .get("MaximumManpower") + "", (
/* 302 */             ((getReligion(religionID)).MaxManpower > 0.0F) ? "+" : "") + (int)(getReligion(religionID)).MaxManpower, Game_Calendar.IMG_MANPOWER_UP, iX, 0, iW, iH, maxIconW, 
/*     */ 
/*     */             
/* 305 */             ((getReligion(religionID)).MaxManpower == 0.0F) ? Colors.HOVER_NEUTRAL : (((getReligion(religionID)).MaxManpower < 0.0F) ? Colors.HOVER_NEGATIVE : Colors.HOVER_POSITIVE)));
/*     */     }
/*     */     
/* 308 */     if ((getReligion(religionID)).ArmyMaintenance != 0.0F) {
/* 309 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses_Right_Color(Game.lang
/* 310 */             .get("ArmyMaintenance") + "", (
/* 311 */             ((getReligion(religionID)).ArmyMaintenance > 0.0F) ? "+" : "") + CFG.getPrecision2((getReligion(religionID)).ArmyMaintenance, 100) + "%", Images.armyMaintenance, iX, 0, iW, iH, maxIconW, 
/*     */ 
/*     */             
/* 314 */             ((getReligion(religionID)).ArmyMaintenance == 0.0F) ? Colors.HOVER_NEUTRAL : (((getReligion(religionID)).ArmyMaintenance > 0.0F) ? Colors.HOVER_NEGATIVE : Colors.HOVER_POSITIVE)));
/*     */     }
/*     */     
/* 317 */     if ((getReligion(religionID)).RecruitmentTime != 0.0F) {
/* 318 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses_Right_Color(Game.lang
/* 319 */             .get("RecruitmentTime") + "", (
/* 320 */             ((getReligion(religionID)).RecruitmentTime > 0.0F) ? "+" : "") + CFG.getPrecision2((getReligion(religionID)).RecruitmentTime, 100) + "%", Game_Calendar.IMG_MANPOWER_TIME, iX, 0, iW, iH, maxIconW, 
/*     */ 
/*     */             
/* 323 */             ((getReligion(religionID)).RecruitmentTime == 0.0F) ? Colors.HOVER_NEUTRAL : (((getReligion(religionID)).RecruitmentTime > 0.0F) ? Colors.HOVER_NEGATIVE : Colors.HOVER_POSITIVE)));
/*     */     }
/*     */     
/* 326 */     if ((getReligion(religionID)).ConstructionCost != 0.0F) {
/* 327 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses_Right_Color(Game.lang
/* 328 */             .get("ConstructionCost") + "", (
/* 329 */             ((getReligion(religionID)).ConstructionCost > 0.0F) ? "+" : "") + "" + CFG.getPrecision2((getReligion(religionID)).ConstructionCost * 100.0F, 100) + "%", Images.construction, iX, 0, iW, iH, maxIconW, 
/*     */ 
/*     */             
/* 332 */             ((getReligion(religionID)).ConstructionCost == 0.0F) ? Colors.HOVER_NEUTRAL : (((getReligion(religionID)).ConstructionCost > 0.0F) ? Colors.HOVER_NEGATIVE : Colors.HOVER_POSITIVE)));
/*     */     }
/* 334 */     if ((getReligion(religionID)).AdministrationBuildingsCost != 0.0F) {
/* 335 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses_Right_Color(Game.lang
/* 336 */             .get("AdministrationBuildingsCost") + "", (
/* 337 */             ((getReligion(religionID)).AdministrationBuildingsCost > 0.0F) ? "+" : "") + "" + CFG.getPrecision2((getReligion(religionID)).AdministrationBuildingsCost * 100.0F, 100) + "%", Images.construction, iX, 0, iW, iH, maxIconW, 
/*     */ 
/*     */             
/* 340 */             ((getReligion(religionID)).AdministrationBuildingsCost == 0.0F) ? Colors.HOVER_NEUTRAL : (((getReligion(religionID)).AdministrationBuildingsCost > 0.0F) ? Colors.HOVER_NEGATIVE : Colors.HOVER_POSITIVE)));
/*     */     }
/* 342 */     if ((getReligion(religionID)).EconomyBuildingsCost != 0.0F) {
/* 343 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses_Right_Color(Game.lang
/* 344 */             .get("EconomyBuildingsCost") + "", (
/* 345 */             ((getReligion(religionID)).EconomyBuildingsCost > 0.0F) ? "+" : "") + "" + CFG.getPrecision2((getReligion(religionID)).EconomyBuildingsCost * 100.0F, 100) + "%", Images.construction, iX, 0, iW, iH, maxIconW, 
/*     */ 
/*     */             
/* 348 */             ((getReligion(religionID)).EconomyBuildingsCost == 0.0F) ? Colors.HOVER_NEUTRAL : (((getReligion(religionID)).EconomyBuildingsCost > 0.0F) ? Colors.HOVER_NEGATIVE : Colors.HOVER_POSITIVE)));
/*     */     }
/* 350 */     if ((getReligion(religionID)).MilitaryBuildingsCost != 0.0F) {
/* 351 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses_Right_Color(Game.lang
/* 352 */             .get("MilitaryBuildingsCost") + "", (
/* 353 */             ((getReligion(religionID)).MilitaryBuildingsCost > 0.0F) ? "+" : "") + "" + CFG.getPrecision2((getReligion(religionID)).MilitaryBuildingsCost * 100.0F, 100) + "%", Images.construction, iX, 0, iW, iH, maxIconW, 
/*     */ 
/*     */             
/* 356 */             ((getReligion(religionID)).MilitaryBuildingsCost == 0.0F) ? Colors.HOVER_NEUTRAL : (((getReligion(religionID)).MilitaryBuildingsCost > 0.0F) ? Colors.HOVER_NEGATIVE : Colors.HOVER_POSITIVE)));
/*     */     }
/*     */     
/* 359 */     if ((getReligion(religionID)).ConstructionTime != 0.0F) {
/* 360 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses_Right_Color(Game.lang
/* 361 */             .get("ConstructionTime") + "", (
/* 362 */             ((getReligion(religionID)).ConstructionTime > 0.0F) ? "+" : "") + CFG.getPrecision2((getReligion(religionID)).ConstructionTime * 100.0F, 100) + "%", Images.buildTime, iX, 0, iW, iH, maxIconW, 
/*     */ 
/*     */             
/* 365 */             ((getReligion(religionID)).ConstructionTime == 0.0F) ? Colors.HOVER_NEUTRAL : (((getReligion(religionID)).ConstructionTime > 0.0F) ? Colors.HOVER_NEGATIVE : Colors.HOVER_POSITIVE)));
/*     */     }
/* 367 */     if ((getReligion(religionID)).BuildingSlot != 0) {
/* 368 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses_Right_Color(Game.lang
/* 369 */             .get("BuildingSlot") + "", (
/* 370 */             ((getReligion(religionID)).BuildingSlot > 0) ? "+" : "") + CFG.getPrecision2((getReligion(religionID)).BuildingSlot, 100), Images.build, iX, 0, iW, iH, maxIconW, 
/*     */ 
/*     */             
/* 373 */             ((getReligion(religionID)).BuildingSlot == 0) ? Colors.HOVER_NEUTRAL : (((getReligion(religionID)).BuildingSlot < 0) ? Colors.HOVER_NEGATIVE : Colors.HOVER_POSITIVE)));
/*     */     }
/*     */     
/* 376 */     if ((getReligion(religionID)).InvestInEconomyCost != 0.0F) {
/* 377 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses_Right_Color(Game.lang
/* 378 */             .get("InvestInEconomyCost") + "", "" + 
/* 379 */             CFG.getPrecision2((getReligion(religionID)).InvestInEconomyCost * 100.0F, 100) + "%", Game_Calendar.IMG_ECONOMY_UP, iX, 0, iW, iH, maxIconW, 
/*     */ 
/*     */             
/* 382 */             ((getReligion(religionID)).InvestInEconomyCost == 0.0F) ? Colors.HOVER_NEUTRAL : (((getReligion(religionID)).InvestInEconomyCost > 0.0F) ? Colors.HOVER_NEGATIVE : Colors.HOVER_POSITIVE)));
/*     */     }
/* 384 */     if ((getReligion(religionID)).IncreaseTaxEfficiencyCost != 0.0F) {
/* 385 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses_Right_Color(Game.lang
/* 386 */             .get("IncreaseTaxEfficiencyCost") + "", "" + 
/* 387 */             CFG.getPrecision2((getReligion(religionID)).IncreaseTaxEfficiencyCost * 100.0F, 100) + "%", Images.taxUp, iX, 0, iW, iH, maxIconW, 
/*     */ 
/*     */             
/* 390 */             ((getReligion(religionID)).IncreaseTaxEfficiencyCost == 0.0F) ? Colors.HOVER_NEUTRAL : (((getReligion(religionID)).IncreaseTaxEfficiencyCost > 0.0F) ? Colors.HOVER_NEGATIVE : Colors.HOVER_POSITIVE)));
/*     */     }
/* 392 */     if ((getReligion(religionID)).DevelopInfrastructureCost != 0.0F) {
/* 393 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses_Right_Color(Game.lang
/* 394 */             .get("DevelopInfrastructureCost") + "", "" + 
/* 395 */             CFG.getPrecision2((getReligion(religionID)).DevelopInfrastructureCost * 100.0F, 100) + "%", Images.infrastructureUp, iX, 0, iW, iH, maxIconW, 
/*     */ 
/*     */             
/* 398 */             ((getReligion(religionID)).DevelopInfrastructureCost == 0.0F) ? Colors.HOVER_NEUTRAL : (((getReligion(religionID)).DevelopInfrastructureCost > 0.0F) ? Colors.HOVER_NEGATIVE : Colors.HOVER_POSITIVE)));
/*     */     }
/* 400 */     if ((getReligion(religionID)).IncreaseManpowerCost != 0.0F) {
/* 401 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses_Right_Color(Game.lang
/* 402 */             .get("IncreaseManpowerCost") + "", "" + 
/* 403 */             CFG.getPrecision2((getReligion(religionID)).IncreaseManpowerCost, 100) + "%", Game_Calendar.IMG_MANPOWER, iX, 0, iW, iH, maxIconW, 
/*     */ 
/*     */             
/* 406 */             ((getReligion(religionID)).IncreaseManpowerCost == 0.0F) ? Colors.HOVER_NEUTRAL : (((getReligion(religionID)).IncreaseManpowerCost > 0.0F) ? Colors.HOVER_NEGATIVE : Colors.HOVER_POSITIVE)));
/*     */     }
/*     */     
/* 409 */     if ((getReligion(religionID)).RecruitArmyCost != 0.0F) {
/* 410 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses_Right_Color(Game.lang
/* 411 */             .get("ArmyRecruitmentCost") + "", "" + 
/* 412 */             CFG.getPrecision2((getReligion(religionID)).RecruitArmyCost, 100) + "%", Images.gold, iX, 0, iW, iH, maxIconW, 
/*     */ 
/*     */             
/* 415 */             ((getReligion(religionID)).RecruitArmyCost == 0.0F) ? Colors.HOVER_NEUTRAL : (((getReligion(religionID)).RecruitArmyCost > 0.0F) ? Colors.HOVER_NEGATIVE : Colors.HOVER_POSITIVE)));
/*     */     }
/*     */     
/* 418 */     if ((getReligion(religionID)).GeneralAttack != 0) {
/* 419 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses_Right_Color(Game.lang
/* 420 */             .get("GeneralsAttack") + "", (
/* 421 */             ((getReligion(religionID)).GeneralAttack > 0) ? "+" : "") + CFG.getPrecision2((getReligion(religionID)).GeneralAttack, 100), Images.attack, iX, 0, iW, iH, maxIconW, 
/*     */ 
/*     */             
/* 424 */             ((getReligion(religionID)).GeneralAttack == 0) ? Colors.HOVER_NEUTRAL : (((getReligion(religionID)).GeneralAttack < 0) ? Colors.HOVER_NEGATIVE : Colors.HOVER_POSITIVE)));
/*     */     }
/* 426 */     if ((getReligion(religionID)).GeneralDefense != 0) {
/* 427 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses_Right_Color(Game.lang
/* 428 */             .get("GeneralsDefense") + "", (
/* 429 */             ((getReligion(religionID)).GeneralDefense > 0) ? "+" : "") + CFG.getPrecision2((getReligion(religionID)).GeneralDefense, 100), Images.defense, iX, 0, iW, iH, maxIconW, 
/*     */ 
/*     */             
/* 432 */             ((getReligion(religionID)).GeneralDefense == 0) ? Colors.HOVER_NEUTRAL : (((getReligion(religionID)).GeneralDefense < 0) ? Colors.HOVER_NEGATIVE : Colors.HOVER_POSITIVE)));
/*     */     }
/* 434 */     if ((getReligion(religionID)).UnitsAttack != 0) {
/* 435 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses_Right_Color(Game.lang
/* 436 */             .get("UnitsAttack") + "", (
/* 437 */             ((getReligion(religionID)).UnitsAttack > 0) ? "+" : "") + CFG.getPrecision2((getReligion(religionID)).UnitsAttack, 100), Images.attack, iX, 0, iW, iH, maxIconW, 
/*     */ 
/*     */             
/* 440 */             ((getReligion(religionID)).UnitsAttack == 0) ? Colors.HOVER_NEUTRAL : (((getReligion(religionID)).UnitsAttack < 0) ? Colors.HOVER_NEGATIVE : Colors.HOVER_POSITIVE)));
/*     */     }
/* 442 */     if ((getReligion(religionID)).UnitsDefense != 0) {
/* 443 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses_Right_Color(Game.lang
/* 444 */             .get("UnitsDefense") + "", (
/* 445 */             ((getReligion(religionID)).UnitsDefense > 0) ? "+" : "") + CFG.getPrecision2((getReligion(religionID)).UnitsDefense, 100), Images.defense, iX, 0, iW, iH, maxIconW, 
/*     */ 
/*     */             
/* 448 */             ((getReligion(religionID)).UnitsDefense == 0) ? Colors.HOVER_NEUTRAL : (((getReligion(religionID)).UnitsDefense < 0) ? Colors.HOVER_NEGATIVE : Colors.HOVER_POSITIVE)));
/*     */     }
/*     */     
/* 451 */     if ((getReligion(religionID)).AdvisorCost != 0.0F) {
/* 452 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses_Right_Color(Game.lang
/* 453 */             .get("AdvisorCost") + "", (
/* 454 */             ((getReligion(religionID)).AdvisorCost > 0.0F) ? "+" : "") + CFG.getPrecision2((getReligion(religionID)).AdvisorCost * 100.0F, 100) + "%", Images.council, iX, 0, iW, iH, maxIconW, 
/*     */ 
/*     */             
/* 457 */             ((getReligion(religionID)).AdvisorCost == 0.0F) ? Colors.HOVER_NEUTRAL : (((getReligion(religionID)).AdvisorCost > 0.0F) ? Colors.HOVER_NEGATIVE : Colors.HOVER_POSITIVE)));
/*     */     }
/* 459 */     if ((getReligion(religionID)).GeneralCost != 0.0F) {
/* 460 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses_Right_Color(Game.lang
/* 461 */             .get("GeneralCost") + "", (
/* 462 */             ((getReligion(religionID)).GeneralCost > 0.0F) ? "+" : "") + CFG.getPrecision2((getReligion(religionID)).GeneralCost * 100.0F, 100) + "%", Images.general, iX, 0, iW, iH, maxIconW, 
/*     */ 
/*     */             
/* 465 */             ((getReligion(religionID)).GeneralCost == 0.0F) ? Colors.HOVER_NEUTRAL : (((getReligion(religionID)).GeneralCost > 0.0F) ? Colors.HOVER_NEGATIVE : Colors.HOVER_POSITIVE)));
/*     */     }
/*     */     
/* 468 */     if ((getReligion(religionID)).MaxNumberOfLoans != 0) {
/* 469 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses_Right_Color(Game.lang
/* 470 */             .get("MaximumNumberOfLoans") + "", (
/* 471 */             ((getReligion(religionID)).MaxNumberOfLoans > 0) ? "+" : "") + (getReligion(religionID)).MaxNumberOfLoans, Images.loan, iX, 0, iW, iH, maxIconW, 
/*     */ 
/*     */             
/* 474 */             ((getReligion(religionID)).MaxNumberOfLoans == 0) ? Colors.HOVER_NEUTRAL : (((getReligion(religionID)).MaxNumberOfLoans < 0) ? Colors.HOVER_NEGATIVE : Colors.HOVER_POSITIVE)));
/*     */     }
/*     */     
/* 477 */     if ((getReligion(religionID)).CoreCost != 0.0F) {
/* 478 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses_Right_Color(Game.lang
/* 479 */             .get("CoreConstruction") + "", (
/* 480 */             ((getReligion(religionID)).CoreCost > 0.0F) ? "+" : "") + CFG.getPrecision2((getReligion(religionID)).CoreCost, 100) + "%", Images.core, iX, 0, iW, iH, maxIconW, 
/*     */ 
/*     */             
/* 483 */             ((getReligion(religionID)).CoreCost == 0.0F) ? Colors.HOVER_NEUTRAL : (((getReligion(religionID)).CoreCost > 0.0F) ? Colors.HOVER_NEGATIVE : Colors.HOVER_POSITIVE)));
/*     */     }
/*     */     
/* 486 */     if ((getReligion(religionID)).ReligionCost != 0.0F) {
/* 487 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses_Right_Color(Game.lang
/* 488 */             .get("ReligionConversionCost") + "", (
/* 489 */             ((getReligion(religionID)).ReligionCost > 0.0F) ? "+" : "") + CFG.getPrecision2((getReligion(religionID)).ReligionCost, 100) + "%", Images.religion, iX, 0, iW, iH, maxIconW, 
/*     */ 
/*     */             
/* 492 */             ((getReligion(religionID)).ReligionCost == 0.0F) ? Colors.HOVER_NEUTRAL : (((getReligion(religionID)).ReligionCost > 0.0F) ? Colors.HOVER_NEGATIVE : Colors.HOVER_POSITIVE)));
/*     */     }
/*     */     
/* 495 */     List<MenuElement> elementsOut = new ArrayList<>();
/*     */ 
/*     */     
/* 498 */     while (mElementsToSort.size() > 0) {
/* 499 */       int addID = 0;
/*     */       
/* 501 */       for (int o = 1, oSize = mElementsToSort.size(); o < oSize; o++) {
/* 502 */         if (CFG.compareAlphabetic_TwoString(((MenuElement)mElementsToSort.get(addID)).getText(), ((MenuElement)mElementsToSort.get(o)).getText())) {
/* 503 */           addID = o;
/*     */         }
/*     */       } 
/*     */       
/* 507 */       elementsOut.add(mElementsToSort.get(addID));
/* 508 */       ((MenuElement)elementsOut.get(elementsOut.size() - 1)).setPosY(iY);
/* 509 */       iY += ((MenuElement)elementsOut.get(elementsOut.size() - 1)).getHeight() + CFG.PADDING;
/*     */       
/* 511 */       mElementsToSort.remove(addID);
/*     */     } 
/*     */     
/* 514 */     return elementsOut;
/*     */   }
/*     */   
/*     */   public MenuElement_Hover getHoverReligion(int religionID, int civID) {
/* 518 */     List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 519 */     List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */     
/* 521 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonusReligion(Game.lang.get("Religion") + ": ", (getReligion(religionID)).Name, religionID, CFG.FONT_BOLD, CFG.FONT_BOLD, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 522 */     nElements.add(new MenuElement_HoverElement(nData));
/* 523 */     nData.clear();
/*     */ 
/*     */ 
/*     */     
/* 527 */     nData.add(new MenuElement_HoverElement_Type_Line());
/* 528 */     nElements.add(new MenuElement_HoverElement(nData));
/* 529 */     nData.clear();
/*     */     
/* 531 */     int sizeBefore = nElements.size();
/*     */     
/* 533 */     if ((getReligion(religionID)).MonthlyIncome != 0.0F) {
/* 534 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("MonthlyIncome") + ": ", (((getReligion(religionID)).MonthlyIncome > 0.0F) ? "+" : "") + CFG.getPrecision2((getReligion(religionID)).MonthlyIncome, 100), Images.gold, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, ((getReligion(religionID)).MonthlyIncome > 0.0F) ? Colors.COLOR_TEXT_MODIFIER_POSITIVE : Colors.COLOR_TEXT_MODIFIER_NEGATIVE));
/* 535 */       nElements.add(new MenuElement_HoverElement(nData));
/* 536 */       nData.clear();
/*     */     } 
/*     */     
/* 539 */     if ((getReligion(religionID)).MonthlyLegacy != 0.0F) {
/* 540 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("MonthlyLegacy") + ": ", (((getReligion(religionID)).MonthlyLegacy > 0.0F) ? "+" : "") + CFG.getPrecision2((getReligion(religionID)).MonthlyLegacy, 100), Images.legacy, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, ((getReligion(religionID)).MonthlyLegacy > 0.0F) ? Colors.COLOR_TEXT_MODIFIER_POSITIVE : Colors.COLOR_TEXT_MODIFIER_NEGATIVE));
/* 541 */       nElements.add(new MenuElement_HoverElement(nData));
/* 542 */       nData.clear();
/*     */     } 
/*     */     
/* 545 */     if ((getReligion(religionID)).TaxEfficiency != 0.0F) {
/* 546 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("TaxEfficiency") + ": ", (((getReligion(religionID)).TaxEfficiency > 0.0F) ? "+" : "") + CFG.getPrecision2((getReligion(religionID)).TaxEfficiency, 100) + "%", Images.tax, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, ((getReligion(religionID)).TaxEfficiency > 0.0F) ? Colors.COLOR_TEXT_MODIFIER_POSITIVE : Colors.COLOR_TEXT_MODIFIER_NEGATIVE));
/* 547 */       nElements.add(new MenuElement_HoverElement(nData));
/* 548 */       nData.clear();
/*     */     } 
/*     */     
/* 551 */     if ((getReligion(religionID)).ProductionEfficiency != 0.0F) {
/* 552 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("ProductionEfficiency") + ": ", (((getReligion(religionID)).ProductionEfficiency > 0.0F) ? "+" : "") + CFG.getPrecision2((getReligion(religionID)).ProductionEfficiency, 100) + "%", Images.goods, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, ((getReligion(religionID)).ProductionEfficiency > 0.0F) ? Colors.COLOR_TEXT_MODIFIER_POSITIVE : Colors.COLOR_TEXT_MODIFIER_NEGATIVE));
/* 553 */       nElements.add(new MenuElement_HoverElement(nData));
/* 554 */       nData.clear();
/*     */     } 
/*     */     
/* 557 */     if ((getReligion(religionID)).ProvinceMaintenance != 0.0F) {
/* 558 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("ProvinceMaintenance") + ": ", (((getReligion(religionID)).ProvinceMaintenance > 0.0F) ? "+" : "") + CFG.getPrecision2((getReligion(religionID)).ProvinceMaintenance, 100) + "%", Images.gold, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, ((getReligion(religionID)).ProvinceMaintenance < 0.0F) ? Colors.COLOR_TEXT_MODIFIER_POSITIVE : Colors.COLOR_TEXT_MODIFIER_NEGATIVE));
/* 559 */       nElements.add(new MenuElement_HoverElement(nData));
/* 560 */       nData.clear();
/*     */     } 
/*     */     
/* 563 */     if ((getReligion(religionID)).InvestInEconomyCost != 0.0F) {
/* 564 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("InvestInEconomyCost") + ": ", (((getReligion(religionID)).InvestInEconomyCost > 0.0F) ? "+" : "") + CFG.getPrecision2((getReligion(religionID)).InvestInEconomyCost * 100.0F, 100) + "%", Game_Calendar.IMG_ECONOMY_UP, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, ((getReligion(religionID)).InvestInEconomyCost < 0.0F) ? Colors.COLOR_TEXT_MODIFIER_POSITIVE : Colors.COLOR_TEXT_MODIFIER_NEGATIVE));
/* 565 */       nElements.add(new MenuElement_HoverElement(nData));
/* 566 */       nData.clear();
/*     */     } 
/* 568 */     if ((getReligion(religionID)).IncreaseTaxEfficiencyCost != 0.0F) {
/* 569 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("IncreaseTaxEfficiencyCost") + ": ", (((getReligion(religionID)).IncreaseTaxEfficiencyCost > 0.0F) ? "+" : "") + CFG.getPrecision2((getReligion(religionID)).IncreaseTaxEfficiencyCost * 100.0F, 100) + "%", Images.taxUp, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, ((getReligion(religionID)).IncreaseTaxEfficiencyCost < 0.0F) ? Colors.COLOR_TEXT_MODIFIER_POSITIVE : Colors.COLOR_TEXT_MODIFIER_NEGATIVE));
/* 570 */       nElements.add(new MenuElement_HoverElement(nData));
/* 571 */       nData.clear();
/*     */     } 
/* 573 */     if ((getReligion(religionID)).DevelopInfrastructureCost != 0.0F) {
/* 574 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("DevelopInfrastructureCost") + ": ", (((getReligion(religionID)).DevelopInfrastructureCost > 0.0F) ? "+" : "") + CFG.getPrecision2((getReligion(religionID)).DevelopInfrastructureCost * 100.0F, 100) + "%", Images.infrastructureUp, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, ((getReligion(religionID)).DevelopInfrastructureCost < 0.0F) ? Colors.COLOR_TEXT_MODIFIER_POSITIVE : Colors.COLOR_TEXT_MODIFIER_NEGATIVE));
/* 575 */       nElements.add(new MenuElement_HoverElement(nData));
/* 576 */       nData.clear();
/*     */     } 
/* 578 */     if ((getReligion(religionID)).IncreaseManpowerCost != 0.0F) {
/* 579 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("IncreaseManpowerCost") + ": ", (((getReligion(religionID)).IncreaseManpowerCost > 0.0F) ? "+" : "") + CFG.getPrecision2((getReligion(religionID)).IncreaseManpowerCost, 100) + "%", Game_Calendar.IMG_MANPOWER_UP, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, ((getReligion(religionID)).IncreaseManpowerCost < 0.0F) ? Colors.COLOR_TEXT_MODIFIER_POSITIVE : Colors.COLOR_TEXT_MODIFIER_NEGATIVE));
/* 580 */       nElements.add(new MenuElement_HoverElement(nData));
/* 581 */       nData.clear();
/*     */     } 
/*     */     
/* 584 */     if ((getReligion(religionID)).ConstructionCost != 0.0F) {
/* 585 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("ConstructionCost") + ": ", (((getReligion(religionID)).ConstructionCost > 0.0F) ? "+" : "") + CFG.getPrecision2((getReligion(religionID)).ConstructionCost * 100.0F, 100) + "%", Images.construction, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, ((getReligion(religionID)).ConstructionCost * 100.0F < 0.0F) ? Colors.COLOR_TEXT_MODIFIER_POSITIVE : Colors.COLOR_TEXT_MODIFIER_NEGATIVE));
/* 586 */       nElements.add(new MenuElement_HoverElement(nData));
/* 587 */       nData.clear();
/*     */     } 
/* 589 */     if ((getReligion(religionID)).AdministrationBuildingsCost != 0.0F) {
/* 590 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("AdministrationBuildingsCost") + ": ", (((getReligion(religionID)).AdministrationBuildingsCost * 100.0F > 0.0F) ? "+" : "") + CFG.getPrecision2((getReligion(religionID)).AdministrationBuildingsCost * 100.0F, 100) + "%", Images.construction, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, ((getReligion(religionID)).AdministrationBuildingsCost * 100.0F < 0.0F) ? Colors.COLOR_TEXT_MODIFIER_POSITIVE : Colors.COLOR_TEXT_MODIFIER_NEGATIVE));
/* 591 */       nElements.add(new MenuElement_HoverElement(nData));
/* 592 */       nData.clear();
/*     */     } 
/* 594 */     if ((getReligion(religionID)).EconomyBuildingsCost != 0.0F) {
/* 595 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("EconomyBuildingsCost") + ": ", (((getReligion(religionID)).EconomyBuildingsCost * 100.0F > 0.0F) ? "+" : "") + CFG.getPrecision2((getReligion(religionID)).EconomyBuildingsCost * 100.0F, 100) + "%", Images.construction, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, ((getReligion(religionID)).EconomyBuildingsCost * 100.0F < 0.0F) ? Colors.COLOR_TEXT_MODIFIER_POSITIVE : Colors.COLOR_TEXT_MODIFIER_NEGATIVE));
/* 596 */       nElements.add(new MenuElement_HoverElement(nData));
/* 597 */       nData.clear();
/*     */     } 
/* 599 */     if ((getReligion(religionID)).MilitaryBuildingsCost != 0.0F) {
/* 600 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("MilitaryBuildingsCost") + ": ", (((getReligion(religionID)).MilitaryBuildingsCost * 100.0F > 0.0F) ? "+" : "") + CFG.getPrecision2((getReligion(religionID)).MilitaryBuildingsCost * 100.0F, 100) + "%", Images.construction, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, ((getReligion(religionID)).MilitaryBuildingsCost * 100.0F < 0.0F) ? Colors.COLOR_TEXT_MODIFIER_POSITIVE : Colors.COLOR_TEXT_MODIFIER_NEGATIVE));
/* 601 */       nElements.add(new MenuElement_HoverElement(nData));
/* 602 */       nData.clear();
/*     */     } 
/* 604 */     if ((getReligion(religionID)).ConstructionTime != 0.0F) {
/* 605 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("ConstructionTime") + ": ", (((getReligion(religionID)).ConstructionTime > 0.0F) ? "+" : "") + CFG.getPrecision2((getReligion(religionID)).ConstructionTime * 100.0F, 100) + "%", Images.buildTime, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, ((getReligion(religionID)).ConstructionTime < 0.0F) ? Colors.COLOR_TEXT_MODIFIER_POSITIVE : Colors.COLOR_TEXT_MODIFIER_NEGATIVE));
/* 606 */       nElements.add(new MenuElement_HoverElement(nData));
/* 607 */       nData.clear();
/*     */     } 
/* 609 */     if ((getReligion(religionID)).BuildingSlot != 0) {
/* 610 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("BuildingSlot") + ": ", (((getReligion(religionID)).BuildingSlot > 0) ? "+" : "") + CFG.getPrecision2((getReligion(religionID)).BuildingSlot, 100), Images.build, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, ((getReligion(religionID)).BuildingSlot > 0) ? Colors.COLOR_TEXT_MODIFIER_POSITIVE : Colors.COLOR_TEXT_MODIFIER_NEGATIVE));
/* 611 */       nElements.add(new MenuElement_HoverElement(nData));
/* 612 */       nData.clear();
/*     */     } 
/*     */     
/* 615 */     if ((getReligion(religionID)).MaxManpower != 0.0F) {
/* 616 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("MaximumManpower") + ": ", (((getReligion(religionID)).MaxManpower > 0.0F) ? "+" : "") + (int)(getReligion(religionID)).MaxManpower, Game_Calendar.IMG_MANPOWER_UP, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, ((getReligion(religionID)).MaxManpower > 0.0F) ? Colors.COLOR_TEXT_MODIFIER_POSITIVE : Colors.COLOR_TEXT_MODIFIER_NEGATIVE));
/* 617 */       nElements.add(new MenuElement_HoverElement(nData));
/* 618 */       nData.clear();
/*     */     } 
/*     */     
/* 621 */     if ((getReligion(religionID)).ArmyMaintenance != 0.0F) {
/* 622 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("ArmyMaintenance") + ": ", (((getReligion(religionID)).ArmyMaintenance > 0.0F) ? "+" : "") + CFG.getPrecision2((getReligion(religionID)).ArmyMaintenance, 100) + "%", Images.armyMaintenance, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, ((getReligion(religionID)).ArmyMaintenance < 0.0F) ? Colors.COLOR_TEXT_MODIFIER_POSITIVE : Colors.COLOR_TEXT_MODIFIER_NEGATIVE));
/* 623 */       nElements.add(new MenuElement_HoverElement(nData));
/* 624 */       nData.clear();
/*     */     } 
/* 626 */     if ((getReligion(religionID)).RecruitmentTime != 0.0F) {
/* 627 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("RecruitmentTime") + ": ", (((getReligion(religionID)).RecruitmentTime > 0.0F) ? "+" : "") + CFG.getPrecision2((getReligion(religionID)).RecruitmentTime, 100) + "%", Game_Calendar.IMG_MANPOWER_TIME, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, ((getReligion(religionID)).RecruitmentTime < 0.0F) ? Colors.COLOR_TEXT_MODIFIER_POSITIVE : Colors.COLOR_TEXT_MODIFIER_NEGATIVE));
/* 628 */       nElements.add(new MenuElement_HoverElement(nData));
/* 629 */       nData.clear();
/*     */     } 
/*     */     
/* 632 */     if ((getReligion(religionID)).RecruitArmyCost != 0.0F) {
/* 633 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("ArmyRecruitmentCost") + ": ", (((getReligion(religionID)).RecruitArmyCost > 0.0F) ? "+" : "") + CFG.getPrecision2((getReligion(religionID)).RecruitArmyCost, 100) + "%", Images.gold, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, ((getReligion(religionID)).RecruitArmyCost < 0.0F) ? Colors.COLOR_TEXT_MODIFIER_POSITIVE : Colors.COLOR_TEXT_MODIFIER_NEGATIVE));
/* 634 */       nElements.add(new MenuElement_HoverElement(nData));
/* 635 */       nData.clear();
/*     */     } 
/*     */     
/* 638 */     if ((getReligion(religionID)).GeneralAttack != 0) {
/* 639 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("GeneralsAttack") + ": ", (((getReligion(religionID)).GeneralAttack > 0) ? "+" : "") + CFG.getPrecision2((getReligion(religionID)).GeneralAttack, 1), Images.attack, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, ((getReligion(religionID)).GeneralAttack > 0) ? Colors.COLOR_TEXT_MODIFIER_POSITIVE : Colors.COLOR_TEXT_MODIFIER_NEGATIVE));
/* 640 */       nElements.add(new MenuElement_HoverElement(nData));
/* 641 */       nData.clear();
/*     */     } 
/* 643 */     if ((getReligion(religionID)).GeneralDefense != 0) {
/* 644 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("GeneralsDefense") + ": ", (((getReligion(religionID)).GeneralDefense > 0) ? "+" : "") + CFG.getPrecision2((getReligion(religionID)).GeneralDefense, 1), Images.defense, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, ((getReligion(religionID)).GeneralDefense > 0) ? Colors.COLOR_TEXT_MODIFIER_POSITIVE : Colors.COLOR_TEXT_MODIFIER_NEGATIVE));
/* 645 */       nElements.add(new MenuElement_HoverElement(nData));
/* 646 */       nData.clear();
/*     */     } 
/* 648 */     if ((getReligion(religionID)).UnitsAttack != 0) {
/* 649 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("UnitsAttack") + ": ", (((getReligion(religionID)).UnitsAttack > 0) ? "+" : "") + CFG.getPrecision2((getReligion(religionID)).UnitsAttack, 1), Images.attack, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, ((getReligion(religionID)).UnitsAttack > 0) ? Colors.COLOR_TEXT_MODIFIER_POSITIVE : Colors.COLOR_TEXT_MODIFIER_NEGATIVE));
/* 650 */       nElements.add(new MenuElement_HoverElement(nData));
/* 651 */       nData.clear();
/*     */     } 
/* 653 */     if ((getReligion(religionID)).UnitsDefense != 0) {
/* 654 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("UnitsDefense") + ": ", (((getReligion(religionID)).UnitsDefense > 0) ? "+" : "") + CFG.getPrecision2((getReligion(religionID)).UnitsDefense, 1), Images.defense, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, ((getReligion(religionID)).UnitsDefense > 0) ? Colors.COLOR_TEXT_MODIFIER_POSITIVE : Colors.COLOR_TEXT_MODIFIER_NEGATIVE));
/* 655 */       nElements.add(new MenuElement_HoverElement(nData));
/* 656 */       nData.clear();
/*     */     } 
/*     */     
/* 659 */     if ((getReligion(religionID)).AdvisorCost != 0.0F) {
/* 660 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("AdvisorCost") + ": ", (((getReligion(religionID)).AdvisorCost > 0.0F) ? "+" : "") + CFG.getPrecision2((getReligion(religionID)).AdvisorCost * 100.0F, 100) + "%", Images.council, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, ((getReligion(religionID)).AdvisorCost < 0.0F) ? Colors.COLOR_TEXT_MODIFIER_POSITIVE : Colors.COLOR_TEXT_MODIFIER_NEGATIVE));
/* 661 */       nElements.add(new MenuElement_HoverElement(nData));
/* 662 */       nData.clear();
/*     */     } 
/* 664 */     if ((getReligion(religionID)).GeneralCost != 0.0F) {
/* 665 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("GeneralCost") + ": ", (((getReligion(religionID)).GeneralCost > 0.0F) ? "+" : "") + CFG.getPrecision2((getReligion(religionID)).GeneralCost * 100.0F, 100) + "%", Images.general, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, ((getReligion(religionID)).GeneralCost < 0.0F) ? Colors.COLOR_TEXT_MODIFIER_POSITIVE : Colors.COLOR_TEXT_MODIFIER_NEGATIVE));
/* 666 */       nElements.add(new MenuElement_HoverElement(nData));
/* 667 */       nData.clear();
/*     */     } 
/*     */     
/* 670 */     if ((getReligion(religionID)).MaxNumberOfLoans != 0) {
/* 671 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("MaximumNumberOfLoans") + ": ", (((getReligion(religionID)).MaxNumberOfLoans > 0) ? "+" : "") + CFG.getPrecision2((getReligion(religionID)).MaxNumberOfLoans, 1), Images.loan, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, ((getReligion(religionID)).MaxNumberOfLoans > 0) ? Colors.COLOR_TEXT_MODIFIER_POSITIVE : Colors.COLOR_TEXT_MODIFIER_NEGATIVE));
/* 672 */       nElements.add(new MenuElement_HoverElement(nData));
/* 673 */       nData.clear();
/*     */     } 
/*     */     
/* 676 */     if ((getReligion(religionID)).CoreCost != 0.0F) {
/* 677 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("CoreConstruction") + ": ", (((getReligion(religionID)).CoreCost > 0.0F) ? "+" : "") + CFG.getPrecision2((getReligion(religionID)).CoreCost, 100) + "%", Images.core, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, ((getReligion(religionID)).CoreCost < 0.0F) ? Colors.COLOR_TEXT_MODIFIER_POSITIVE : Colors.COLOR_TEXT_MODIFIER_NEGATIVE));
/* 678 */       nElements.add(new MenuElement_HoverElement(nData));
/* 679 */       nData.clear();
/*     */     } 
/*     */     
/* 682 */     if ((getReligion(religionID)).ReligionCost != 0.0F) {
/* 683 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("ReligionConversionCost") + ": ", (((getReligion(religionID)).ReligionCost > 0.0F) ? "+" : "") + CFG.getPrecision2((getReligion(religionID)).ReligionCost, 100) + "%", Images.religion, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, ((getReligion(religionID)).ReligionCost < 0.0F) ? Colors.COLOR_TEXT_MODIFIER_POSITIVE : Colors.COLOR_TEXT_MODIFIER_NEGATIVE));
/* 684 */       nElements.add(new MenuElement_HoverElement(nData));
/* 685 */       nData.clear();
/*     */     } 
/*     */     
/* 688 */     if (civID > 0) {
/* 689 */       if (sizeBefore != nElements.size()) {
/* 690 */         nData.add(new MenuElement_HoverElement_Type_Line());
/* 691 */         nElements.add(new MenuElement_HoverElement(nData));
/* 692 */         nData.clear();
/*     */       } 
/*     */       
/* 695 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Population") + ": ", CFG.FONT_REGULAR_SMALL));
/* 696 */       nData.add(new MenuElement_HoverElement_Type_Text(CFG.getNumberWithSpaces("" + Game.getCiv(civID).getPopulationTotal()), CFG.FONT_BOLD_SMALL, Colors.COLOR_POPULATION));
/* 697 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.population, CFG.PADDING, 0));
/* 698 */       nElements.add(new MenuElement_HoverElement(nData));
/* 699 */       nData.clear();
/*     */       
/*     */       try {
/* 702 */         List<Integer> lReligionID = new ArrayList<>();
/* 703 */         List<Integer> religionPop = new ArrayList<>();
/*     */         int i;
/* 705 */         for (i = 0; i < Game.religionManager.getReligionsSize(); i++) {
/* 706 */           lReligionID.add(Integer.valueOf(i));
/* 707 */           religionPop.add(Integer.valueOf(0));
/*     */         } 
/*     */         
/* 710 */         for (i = 0; i < Game.getCiv(civID).getNumOfProvinces(); i++) {
/* 711 */           religionPop.set(Game.getProvince(Game.getCiv(civID).getProvinceID(i)).getReligion(), Integer.valueOf(((Integer)religionPop.get(Game.getProvince(Game.getCiv(civID).getProvinceID(i)).getReligion())).intValue() + Game.getProvince(Game.getCiv(civID).getProvinceID(i)).getPopulationTotal()));
/*     */         }
/*     */         
/* 714 */         nData.add(new MenuElement_HoverElement_Type_Line());
/* 715 */         nElements.add(new MenuElement_HoverElement(nData));
/* 716 */         nData.clear();
/*     */         
/* 718 */         for (i = religionPop.size() - 1; i >= 0; i--) {
/* 719 */           if (((Integer)religionPop.get(i)).intValue() <= 0) {
/* 720 */             religionPop.remove(i);
/* 721 */             lReligionID.remove(i);
/*     */           } 
/*     */         } 
/*     */         
/* 725 */         while (religionPop.size() > 0) {
/* 726 */           int bestID = 0;
/*     */           
/* 728 */           for (int j = 1; j < religionPop.size(); j++) {
/* 729 */             if (((Integer)religionPop.get(bestID)).intValue() < ((Integer)religionPop.get(j)).intValue()) {
/* 730 */               bestID = j;
/*     */             }
/*     */           } 
/*     */           
/* 734 */           nData.add(new MenuElement_HoverElement_Type_Text((Game.religionManager.getReligion(((Integer)lReligionID.get(bestID)).intValue())).Name + ": ", CFG.FONT_REGULAR_SMALL));
/* 735 */           nData.add(new MenuElement_HoverElement_Type_Text(CFG.getNumberWithSpaces("" + religionPop.get(bestID)), CFG.FONT_BOLD_SMALL, Colors.COLOR_POPULATION));
/* 736 */           nData.add(new MenuElement_HoverElement_Type_Image(Images.population, CFG.PADDING, 0));
/* 737 */           nData.add(new MenuElement_HoverElement_Type_Religion(((Integer)lReligionID.get(bestID)).intValue(), CFG.PADDING, CFG.PADDING));
/* 738 */           nData.add(new MenuElement_HoverElement_Type_Text(CFG.getPrecision2((float)(((Integer)religionPop.get(bestID)).intValue() / Game.getCiv(civID).getPopulationTotal()) * 100.0F, 100) + "%", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT2));
/* 739 */           nElements.add(new MenuElement_HoverElement(nData));
/* 740 */           nData.clear();
/*     */           
/* 742 */           lReligionID.remove(bestID);
/* 743 */           religionPop.remove(bestID);
/*     */         } 
/* 745 */       } catch (Exception ex) {
/* 746 */         CFG.exceptionStack(ex);
/*     */       } 
/*     */     } 
/*     */     
/* 750 */     return new MenuElement_Hover(nElements);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\map\ReligionManager.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */