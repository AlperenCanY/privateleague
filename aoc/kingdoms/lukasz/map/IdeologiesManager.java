/*     */ package aoc.kingdoms.lukasz.map;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.FileManager;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization.M_ChangeGovernment;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.SteamMultiManager;
/*     */ import aoc.kingdoms.lukasz.map.technology.TechnologyTree;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonStatsRectIMG_Bonuses_Right_Color;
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
/*     */ public class IdeologiesManager
/*     */ {
/*  43 */   public List<Ideology> lIdeologies = null;
/*  44 */   private int iIdeologiesSize = 0;
/*     */   
/*  46 */   public List<Image> ideologiesImages = new ArrayList<>();
/*  47 */   public int maxWidth = 0;
/*  48 */   public int maxHeight = 0;
/*     */ 
/*     */   
/*     */   public static class ConfigIdeologiesData
/*     */   {
/*     */     protected String Age_of_History;
/*     */     protected ArrayList Government;
/*     */   }
/*     */   
/*     */   public static class Ideology
/*     */   {
/*     */     public String Name;
/*     */     public String Extra_Tag;
/*     */     public int GOV_GROUP_ID;
/*  62 */     public String RulerTitle = "";
/*     */     
/*     */     public boolean RulerRoman;
/*     */     
/*     */     public boolean KingsImages = true;
/*     */     
/*     */     public float[] Color;
/*     */     
/*     */     public int REQUIRED_TECHNOLOGY;
/*     */     
/*     */     public boolean REVOLUTIONISTS = false;
/*     */     public boolean MUST_BE_CHANGED = false;
/*     */     public boolean TRIBAL = false;
/*     */     public boolean CITY_STATE = false;
/*     */     public float STARTING_ARMY;
/*  77 */     public int AI_PEACE_ORDER_CHANCE = 50;
/*  78 */     public int AI_PEACE_ORDER_CHANCE2 = 50;
/*     */     
/*  80 */     public int[] AI_PEACE_ORDER = new int[] { 0, 1, 2, 3, 4, 5, 6, 7, 8 };
/*  81 */     public int[] AI_PEACE_ORDER2 = new int[] { 0, 1, 2, 3, 4, 5, 6, 7, 8 };
/*     */     
/*  83 */     public int[] AI_BUILD_SCORE = new int[] { 70, 50, 40, 60, 40, 65, 60, 30, 40, 55, 50, 45, 30, 50, 40 };
/*  84 */     public int AI_BUILD_SCORE_TOTAL = 0;
/*     */     
/*  86 */     public int AI_BUILD_INVEST_IN_ECONOMY = 25;
/*  87 */     public int AI_BUILD_INCREASE_TAX_EFFICIENCY = 40;
/*  88 */     public int AI_BUILD_INCREASE_MANPOWER = 50;
/*  89 */     public int AI_BUILD_INCREASE_GROWTH_RATE = 60;
/*  90 */     public int AI_BUILD_DEVELOP_INFRASTRUCTURE = 67;
/*  91 */     public int AI_BUILD_BUILDING = 100;
/*     */     
/*  93 */     public int AI_EXTRA_AGGRESSIVENESS = 0;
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
/*     */     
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
/*     */   public final void loadIdeologies() {
/* 143 */     if (this.lIdeologies != null) {
/* 144 */       this.lIdeologies.clear();
/*     */     }
/* 146 */     this.lIdeologies = new ArrayList<>();
/*     */     
/*     */     try {
/* 149 */       FileHandle fileList = FileManager.loadFile("game/Governments.json");
/*     */       
/* 151 */       String fileContent = fileList.readString();
/* 152 */       Json json = new Json();
/*     */ 
/*     */       
/* 155 */       json.setElementType(ConfigIdeologiesData.class, "Government", Ideology.class);
/* 156 */       ConfigIdeologiesData data = new ConfigIdeologiesData();
/* 157 */       data = (ConfigIdeologiesData)json.fromJson(ConfigIdeologiesData.class, fileContent);
/*     */       
/* 159 */       for (Object e : data.Government) {
/* 160 */         Ideology tempIdeology = (Ideology)e;
/* 161 */         tempIdeology.Name = Game.lang.get(tempIdeology.Name);
/* 162 */         tempIdeology.RulerTitle = Game.lang.get(tempIdeology.RulerTitle);
/* 163 */         tempIdeology.Extra_Tag = (tempIdeology.Extra_Tag.length() > 0) ? ("_" + tempIdeology.Extra_Tag) : "";
/*     */         
/* 165 */         for (int k = tempIdeology.AI_BUILD_SCORE.length - 1; k >= 0; k--) {
/* 166 */           tempIdeology.AI_BUILD_SCORE_TOTAL += tempIdeology.AI_BUILD_SCORE[k];
/*     */         }
/*     */         
/* 169 */         this.lIdeologies.add(tempIdeology);
/*     */       } 
/*     */       
/* 172 */       this.iIdeologiesSize = this.lIdeologies.size();
/*     */       
/* 174 */       for (int j = 0; j < this.iIdeologiesSize; j++) {
/* 175 */         ((Ideology)this.lIdeologies.get(j)).Color[0] = ((Ideology)this.lIdeologies.get(j)).Color[0] / 255.0F;
/* 176 */         ((Ideology)this.lIdeologies.get(j)).Color[1] = ((Ideology)this.lIdeologies.get(j)).Color[1] / 255.0F;
/* 177 */         ((Ideology)this.lIdeologies.get(j)).Color[2] = ((Ideology)this.lIdeologies.get(j)).Color[2] / 255.0F;
/*     */       } 
/* 179 */     } catch (GdxRuntimeException gdxRuntimeException) {}
/*     */     
/*     */     int i;
/*     */     
/* 183 */     for (i = 0; i < this.iIdeologiesSize; i++) {
/*     */       try {
/* 185 */         if (FileManager.loadFile("gfx/government/" + CFG.getRescouresPath_Short() + "gov" + ((Ideology)this.lIdeologies.get(i)).Extra_Tag + ".png").exists()) {
/* 186 */           this.ideologiesImages.add(new Image(ImageManager.loadTexture("gfx/government/" + CFG.getRescouresPath_Short() + "gov" + ((Ideology)this.lIdeologies.get(i)).Extra_Tag + ".png")));
/*     */         } else {
/*     */           
/* 189 */           this.ideologiesImages.add(new Image(ImageManager.loadTexture("gfx/government/" + CFG.getRescouresPath_Short_H() + "gov" + ((Ideology)this.lIdeologies.get(i)).Extra_Tag + ".png")));
/*     */         } 
/* 191 */       } catch (GdxRuntimeException ex) {
/* 192 */         this.ideologiesImages.add(new Image(ImageManager.loadTexture("gfx/government/" + CFG.getRescouresPath_Short() + "gov.png")));
/*     */       } 
/*     */     } 
/*     */     
/* 196 */     for (i = 0; i < this.iIdeologiesSize; i++) {
/* 197 */       if (((Image)this.ideologiesImages.get(i)).getWidth() > this.maxWidth) {
/* 198 */         this.maxWidth = ((Image)this.ideologiesImages.get(i)).getWidth();
/*     */       }
/*     */       
/* 201 */       if (((Image)this.ideologiesImages.get(i)).getHeight() > this.maxHeight) {
/* 202 */         this.maxHeight = ((Image)this.ideologiesImages.get(i)).getHeight();
/*     */       }
/*     */     } 
/*     */   }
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
/*     */   public final String getRealTag(String sIn) {
/* 222 */     if (sIn.contains("_")) {
/* 223 */       return sIn.substring(0, sIn.indexOf('_'));
/*     */     }
/* 225 */     return sIn;
/*     */   }
/*     */   
/*     */   public final int getIdeologyID(String nCivTag) {
/* 229 */     if (nCivTag.lastIndexOf('_') > 0) {
/* 230 */       String trueTag = nCivTag.substring(0, nCivTag.lastIndexOf('_') + 2);
/*     */       
/* 232 */       for (int i = 0; i < this.iIdeologiesSize; i++) {
/*     */         try {
/* 234 */           if (trueTag.charAt(trueTag.length() - 1) == ((Ideology)this.lIdeologies.get(i)).Extra_Tag.charAt(1) || trueTag.charAt(trueTag.indexOf('_') + 1) == ((Ideology)this.lIdeologies.get(i)).Extra_Tag.charAt(1)) {
/* 235 */             return i;
/*     */           }
/* 237 */         } catch (StringIndexOutOfBoundsException ex) {}
/*     */       } 
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 243 */     return 0;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected boolean canBeAdded(int nCivID, int nIdeologyID) {
/* 250 */     String tTag = (Game.getCiv(nCivID)).realTag + ((Ideology)this.lIdeologies.get(nIdeologyID)).Extra_Tag;
/*     */     
/* 252 */     for (int i = 0; i < Game.getCivsSize(); i++) {
/* 253 */       if (Game.getCiv(i).getCivTag().equals(tTag)) {
/* 254 */         return false;
/*     */       }
/*     */     } 
/*     */     
/* 258 */     return true;
/*     */   }
/*     */   
/*     */   protected List<Boolean> canChangeToIdeology(int nCivID) {
/* 262 */     List<Boolean> out = new ArrayList<>();
/*     */     
/* 264 */     for (int i = 0; i < getIdeologiesSize(); i++) {
/* 265 */       if (i == Game.getCiv(nCivID).getIdeologyID()) {
/* 266 */         out.add(Boolean.valueOf(false));
/*     */       }
/* 268 */       else if (((Ideology)this.lIdeologies.get(i)).REQUIRED_TECHNOLOGY >= 0 && !Game.getCiv(nCivID).getTechResearched(((Ideology)this.lIdeologies.get(i)).REQUIRED_TECHNOLOGY)) {
/* 269 */         out.add(Boolean.valueOf(false));
/*     */       }
/* 271 */       else if (!canBeAdded(nCivID, i)) {
/* 272 */         out.add(Boolean.valueOf(false));
/*     */       }
/* 274 */       else if (((Ideology)this.lIdeologies.get(i)).REVOLUTIONISTS) {
/* 275 */         out.add(Boolean.valueOf(false));
/*     */       } else {
/*     */         
/* 278 */         out.add(Boolean.valueOf(true));
/*     */       } 
/*     */     } 
/*     */     
/* 282 */     return out;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final int getIdeologiesSize() {
/* 288 */     return this.iIdeologiesSize;
/*     */   }
/*     */   
/*     */   public final Ideology getIdeology(int i) {
/* 292 */     return this.lIdeologies.get(i);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void updateCivBonuses(int iCivID, int ideologyID, int mod, boolean initMode) {
/* 298 */     (Game.getCiv(iCivID)).civBonuses.MonthlyIncome += (getIdeology(ideologyID)).MonthlyIncome * mod;
/*     */     
/* 300 */     (Game.getCiv(iCivID)).civBonuses.TaxEfficiency += (getIdeology(ideologyID)).TaxEfficiency * mod;
/* 301 */     (Game.getCiv(iCivID)).civBonuses.ProductionEfficiency += (getIdeology(ideologyID)).ProductionEfficiency * mod;
/* 302 */     (Game.getCiv(iCivID)).civBonuses.ProvinceMaintenance += (getIdeology(ideologyID)).ProvinceMaintenance * mod;
/*     */     
/* 304 */     if ((getIdeology(ideologyID)).MonthlyLegacy != 0.0F) {
/* 305 */       Game.gameThread.addCivUpdateLegacyPerMonth(iCivID);
/*     */     }
/* 307 */     (Game.getCiv(iCivID)).civBonuses.MonthlyLegacy += (getIdeology(ideologyID)).MonthlyLegacy * mod;
/*     */     
/* 309 */     if ((getIdeology(ideologyID)).MaxManpower != 0.0F) {
/* 310 */       Game.gameThreadTurns.addCivUpdateMaxManpower(iCivID);
/*     */     }
/* 312 */     (Game.getCiv(iCivID)).civBonuses.MaxManpower += (getIdeology(ideologyID)).MaxManpower * mod;
/*     */     
/* 314 */     if ((getIdeology(ideologyID)).ArmyMaintenance != 0.0F) {
/* 315 */       (Game.getCiv(iCivID)).civBonuses.ArmyMaintenance += (getIdeology(ideologyID)).ArmyMaintenance * mod;
/*     */       
/* 317 */       Game.gameThread.addCivUpdateArmyMaintenance(iCivID);
/*     */     } 
/*     */     
/* 320 */     (Game.getCiv(iCivID)).civBonuses.RecruitmentTime += (getIdeology(ideologyID)).RecruitmentTime * mod;
/*     */     
/* 322 */     (Game.getCiv(iCivID)).civBonuses.RecruitArmyCost += (getIdeology(ideologyID)).RecruitArmyCost * mod;
/*     */     
/* 324 */     (Game.getCiv(iCivID)).civBonuses.ConstructionCost += (getIdeology(ideologyID)).ConstructionCost * mod;
/* 325 */     (Game.getCiv(iCivID)).civBonuses.AdministrationBuildingsCost += (getIdeology(ideologyID)).AdministrationBuildingsCost * mod;
/* 326 */     (Game.getCiv(iCivID)).civBonuses.EconomyBuildingsCost += (getIdeology(ideologyID)).EconomyBuildingsCost * mod;
/* 327 */     (Game.getCiv(iCivID)).civBonuses.MilitaryBuildingsCost += (getIdeology(ideologyID)).MilitaryBuildingsCost * mod;
/*     */     
/* 329 */     (Game.getCiv(iCivID)).civBonuses.ConstructionTime += (getIdeology(ideologyID)).ConstructionTime * mod;
/*     */     
/* 331 */     (Game.getCiv(iCivID)).civBonuses.InvestInEconomyCost += (getIdeology(ideologyID)).InvestInEconomyCost * mod;
/* 332 */     (Game.getCiv(iCivID)).civBonuses.IncreaseTaxEfficiencyCost += (getIdeology(ideologyID)).IncreaseTaxEfficiencyCost * mod;
/* 333 */     (Game.getCiv(iCivID)).civBonuses.DevelopInfrastructureCost += (getIdeology(ideologyID)).DevelopInfrastructureCost * mod;
/* 334 */     (Game.getCiv(iCivID)).civBonuses.IncreaseManpowerCost += (getIdeology(ideologyID)).IncreaseManpowerCost * mod;
/*     */     
/* 336 */     (Game.getCiv(iCivID)).civBonuses.GeneralAttack += (getIdeology(ideologyID)).GeneralAttack * mod;
/* 337 */     (Game.getCiv(iCivID)).civBonuses.GeneralDefense += (getIdeology(ideologyID)).GeneralDefense * mod;
/*     */     
/* 339 */     (Game.getCiv(iCivID)).civBonuses.UnitsAttack += (getIdeology(ideologyID)).UnitsAttack * mod;
/* 340 */     (Game.getCiv(iCivID)).civBonuses.UnitsDefense += (getIdeology(ideologyID)).UnitsDefense * mod;
/* 341 */     (Game.getCiv(iCivID)).civBonuses.MaxNumberOfLoans += (getIdeology(ideologyID)).MaxNumberOfLoans * mod;
/* 342 */     (Game.getCiv(iCivID)).civBonuses.BuildingSlot += (getIdeology(ideologyID)).BuildingSlot * mod;
/* 343 */     (Game.getCiv(iCivID)).civBonuses.AdvisorCost += (getIdeology(ideologyID)).AdvisorCost * mod;
/* 344 */     (Game.getCiv(iCivID)).civBonuses.GeneralCost += (getIdeology(ideologyID)).GeneralCost * mod;
/* 345 */     (Game.getCiv(iCivID)).civBonuses.ReligionCost += (getIdeology(ideologyID)).ReligionCost * mod;
/* 346 */     (Game.getCiv(iCivID)).civBonuses.CoreCost += (getIdeology(ideologyID)).CoreCost * mod;
/*     */     
/* 348 */     if (!initMode) {
/* 349 */       Game.getCiv(iCivID).updateProvincesIncomeAndExpenses();
/*     */     }
/*     */   }
/*     */   
/*     */   public final List<MenuElement> getMenuElements(int ideologyID, int iX, int iY, int iW, int iH) {
/* 354 */     List<MenuElement> mElementsToSort = new ArrayList<>();
/*     */     
/* 356 */     int maxIconW = ImageManager.getImage(Images.gold).getWidth() + CFG.PADDING * 2;
/*     */     
/* 358 */     if ((getIdeology(ideologyID)).MonthlyIncome != 0.0F) {
/* 359 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses_Right_Color(Game.lang
/* 360 */             .get("MonthlyIncome") + "", (
/* 361 */             ((getIdeology(ideologyID)).MonthlyIncome > 0.0F) ? "+" : "") + CFG.getPrecision2((getIdeology(ideologyID)).MonthlyIncome, 100), Images.gold, iX, 0, iW, iH, maxIconW, 
/*     */ 
/*     */             
/* 364 */             ((getIdeology(ideologyID)).MonthlyIncome == 0.0F) ? Colors.HOVER_NEUTRAL : (((getIdeology(ideologyID)).MonthlyIncome < 0.0F) ? Colors.HOVER_NEGATIVE : Colors.HOVER_POSITIVE)));
/*     */     }
/*     */     
/* 367 */     if ((getIdeology(ideologyID)).TaxEfficiency != 0.0F) {
/* 368 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses_Right_Color(Game.lang
/* 369 */             .get("TaxEfficiency") + "", (
/* 370 */             ((getIdeology(ideologyID)).TaxEfficiency > 0.0F) ? "+" : "") + CFG.getPrecision2((getIdeology(ideologyID)).TaxEfficiency, 100) + "%", Images.tax, iX, 0, iW, iH, maxIconW, 
/*     */ 
/*     */             
/* 373 */             ((getIdeology(ideologyID)).TaxEfficiency == 0.0F) ? Colors.HOVER_NEUTRAL : (((getIdeology(ideologyID)).TaxEfficiency < 0.0F) ? Colors.HOVER_NEGATIVE : Colors.HOVER_POSITIVE)));
/*     */     }
/*     */     
/* 376 */     if ((getIdeology(ideologyID)).ProvinceMaintenance != 0.0F) {
/* 377 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses_Right_Color(Game.lang
/* 378 */             .get("ProvinceMaintenance") + "", (
/* 379 */             ((getIdeology(ideologyID)).ProvinceMaintenance > 0.0F) ? "+" : "") + CFG.getPrecision2((getIdeology(ideologyID)).ProvinceMaintenance, 100) + "%", Images.gold, iX, 0, iW, iH, maxIconW, 
/*     */ 
/*     */             
/* 382 */             ((getIdeology(ideologyID)).ProvinceMaintenance == 0.0F) ? Colors.HOVER_NEUTRAL : (((getIdeology(ideologyID)).ProvinceMaintenance > 0.0F) ? Colors.HOVER_NEGATIVE : Colors.HOVER_POSITIVE)));
/*     */     }
/*     */     
/* 385 */     if ((getIdeology(ideologyID)).ProductionEfficiency != 0.0F) {
/* 386 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses_Right_Color(Game.lang
/* 387 */             .get("ProductionEfficiency") + "", (
/* 388 */             ((getIdeology(ideologyID)).ProductionEfficiency > 0.0F) ? "+" : "") + CFG.getPrecision2((getIdeology(ideologyID)).ProductionEfficiency, 100) + "%", Images.goods, iX, 0, iW, iH, maxIconW, 
/*     */ 
/*     */             
/* 391 */             ((getIdeology(ideologyID)).ProductionEfficiency == 0.0F) ? Colors.HOVER_NEUTRAL : (((getIdeology(ideologyID)).ProductionEfficiency < 0.0F) ? Colors.HOVER_NEGATIVE : Colors.HOVER_POSITIVE)));
/*     */     }
/*     */     
/* 394 */     if ((getIdeology(ideologyID)).MonthlyLegacy != 0.0F) {
/* 395 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses_Right_Color(Game.lang
/* 396 */             .get("MonthlyLegacy") + "", (
/* 397 */             ((getIdeology(ideologyID)).MonthlyLegacy > 0.0F) ? "+" : "") + CFG.getPrecision2((getIdeology(ideologyID)).MonthlyLegacy, 100), Images.legacy, iX, 0, iW, iH, maxIconW, 
/*     */ 
/*     */             
/* 400 */             ((getIdeology(ideologyID)).MonthlyLegacy == 0.0F) ? Colors.HOVER_NEUTRAL : (((getIdeology(ideologyID)).MonthlyLegacy < 0.0F) ? Colors.HOVER_NEGATIVE : Colors.HOVER_POSITIVE)));
/*     */     }
/*     */     
/* 403 */     if ((getIdeology(ideologyID)).MaxManpower != 0.0F) {
/* 404 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses_Right_Color(Game.lang
/* 405 */             .get("MaximumManpower") + "", (
/* 406 */             ((getIdeology(ideologyID)).MaxManpower > 0.0F) ? "+" : "") + (int)(getIdeology(ideologyID)).MaxManpower, Game_Calendar.IMG_MANPOWER_UP, iX, 0, iW, iH, maxIconW, 
/*     */ 
/*     */             
/* 409 */             ((getIdeology(ideologyID)).MaxManpower == 0.0F) ? Colors.HOVER_NEUTRAL : (((getIdeology(ideologyID)).MaxManpower < 0.0F) ? Colors.HOVER_NEGATIVE : Colors.HOVER_POSITIVE)));
/*     */     }
/*     */     
/* 412 */     if ((getIdeology(ideologyID)).ArmyMaintenance != 0.0F) {
/* 413 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses_Right_Color(Game.lang
/* 414 */             .get("ArmyMaintenance") + "", (
/* 415 */             ((getIdeology(ideologyID)).ArmyMaintenance > 0.0F) ? "+" : "") + CFG.getPrecision2((getIdeology(ideologyID)).ArmyMaintenance, 100) + "%", Images.armyMaintenance, iX, 0, iW, iH, maxIconW, 
/*     */ 
/*     */             
/* 418 */             ((getIdeology(ideologyID)).ArmyMaintenance == 0.0F) ? Colors.HOVER_NEUTRAL : (((getIdeology(ideologyID)).ArmyMaintenance > 0.0F) ? Colors.HOVER_NEGATIVE : Colors.HOVER_POSITIVE)));
/*     */     }
/*     */     
/* 421 */     if ((getIdeology(ideologyID)).RecruitmentTime != 0.0F) {
/* 422 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses_Right_Color(Game.lang
/* 423 */             .get("RecruitmentTime") + "", (
/* 424 */             ((getIdeology(ideologyID)).RecruitmentTime > 0.0F) ? "+" : "") + CFG.getPrecision2((getIdeology(ideologyID)).RecruitmentTime, 100) + "%", Game_Calendar.IMG_MANPOWER_TIME, iX, 0, iW, iH, maxIconW, 
/*     */ 
/*     */             
/* 427 */             ((getIdeology(ideologyID)).RecruitmentTime == 0.0F) ? Colors.HOVER_NEUTRAL : (((getIdeology(ideologyID)).RecruitmentTime > 0.0F) ? Colors.HOVER_NEGATIVE : Colors.HOVER_POSITIVE)));
/*     */     }
/*     */     
/* 430 */     if ((getIdeology(ideologyID)).ConstructionCost != 0.0F) {
/* 431 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses_Right_Color(Game.lang
/* 432 */             .get("ConstructionCost") + "", (
/* 433 */             ((getIdeology(ideologyID)).ConstructionCost > 0.0F) ? "+" : "") + "" + CFG.getPrecision2((getIdeology(ideologyID)).ConstructionCost * 100.0F, 100) + "%", Images.construction, iX, 0, iW, iH, maxIconW, 
/*     */ 
/*     */             
/* 436 */             ((getIdeology(ideologyID)).ConstructionCost == 0.0F) ? Colors.HOVER_NEUTRAL : (((getIdeology(ideologyID)).ConstructionCost > 0.0F) ? Colors.HOVER_NEGATIVE : Colors.HOVER_POSITIVE)));
/*     */     }
/* 438 */     if ((getIdeology(ideologyID)).AdministrationBuildingsCost != 0.0F) {
/* 439 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses_Right_Color(Game.lang
/* 440 */             .get("AdministrationBuildingsCost") + "", (
/* 441 */             ((getIdeology(ideologyID)).AdministrationBuildingsCost > 0.0F) ? "+" : "") + "" + CFG.getPrecision2((getIdeology(ideologyID)).AdministrationBuildingsCost * 100.0F, 100) + "%", Images.construction, iX, 0, iW, iH, maxIconW, 
/*     */ 
/*     */             
/* 444 */             ((getIdeology(ideologyID)).AdministrationBuildingsCost == 0.0F) ? Colors.HOVER_NEUTRAL : (((getIdeology(ideologyID)).AdministrationBuildingsCost > 0.0F) ? Colors.HOVER_NEGATIVE : Colors.HOVER_POSITIVE)));
/*     */     }
/* 446 */     if ((getIdeology(ideologyID)).EconomyBuildingsCost != 0.0F) {
/* 447 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses_Right_Color(Game.lang
/* 448 */             .get("EconomyBuildingsCost") + "", (
/* 449 */             ((getIdeology(ideologyID)).EconomyBuildingsCost > 0.0F) ? "+" : "") + "" + CFG.getPrecision2((getIdeology(ideologyID)).EconomyBuildingsCost * 100.0F, 100) + "%", Images.construction, iX, 0, iW, iH, maxIconW, 
/*     */ 
/*     */             
/* 452 */             ((getIdeology(ideologyID)).EconomyBuildingsCost == 0.0F) ? Colors.HOVER_NEUTRAL : (((getIdeology(ideologyID)).EconomyBuildingsCost > 0.0F) ? Colors.HOVER_NEGATIVE : Colors.HOVER_POSITIVE)));
/*     */     }
/* 454 */     if ((getIdeology(ideologyID)).MilitaryBuildingsCost != 0.0F) {
/* 455 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses_Right_Color(Game.lang
/* 456 */             .get("MilitaryBuildingsCost") + "", (
/* 457 */             ((getIdeology(ideologyID)).MilitaryBuildingsCost > 0.0F) ? "+" : "") + "" + CFG.getPrecision2((getIdeology(ideologyID)).MilitaryBuildingsCost * 100.0F, 100) + "%", Images.construction, iX, 0, iW, iH, maxIconW, 
/*     */ 
/*     */             
/* 460 */             ((getIdeology(ideologyID)).MilitaryBuildingsCost == 0.0F) ? Colors.HOVER_NEUTRAL : (((getIdeology(ideologyID)).MilitaryBuildingsCost > 0.0F) ? Colors.HOVER_NEGATIVE : Colors.HOVER_POSITIVE)));
/*     */     }
/*     */     
/* 463 */     if ((getIdeology(ideologyID)).ConstructionTime != 0.0F) {
/* 464 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses_Right_Color(Game.lang
/* 465 */             .get("ConstructionTime") + "", (
/* 466 */             ((getIdeology(ideologyID)).ConstructionTime > 0.0F) ? "+" : "") + CFG.getPrecision2((getIdeology(ideologyID)).ConstructionTime * 100.0F, 100) + "%", Images.buildTime, iX, 0, iW, iH, maxIconW, 
/*     */ 
/*     */             
/* 469 */             ((getIdeology(ideologyID)).ConstructionTime == 0.0F) ? Colors.HOVER_NEUTRAL : (((getIdeology(ideologyID)).ConstructionTime > 0.0F) ? Colors.HOVER_NEGATIVE : Colors.HOVER_POSITIVE)));
/*     */     }
/* 471 */     if ((getIdeology(ideologyID)).BuildingSlot != 0) {
/* 472 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses_Right_Color(Game.lang
/* 473 */             .get("BuildingSlot") + "", (
/* 474 */             ((getIdeology(ideologyID)).BuildingSlot > 0) ? "+" : "") + CFG.getPrecision2((getIdeology(ideologyID)).BuildingSlot, 100), Images.build, iX, 0, iW, iH, maxIconW, 
/*     */ 
/*     */             
/* 477 */             ((getIdeology(ideologyID)).BuildingSlot == 0) ? Colors.HOVER_NEUTRAL : (((getIdeology(ideologyID)).BuildingSlot < 0) ? Colors.HOVER_NEGATIVE : Colors.HOVER_POSITIVE)));
/*     */     }
/*     */     
/* 480 */     if ((getIdeology(ideologyID)).InvestInEconomyCost != 0.0F) {
/* 481 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses_Right_Color(Game.lang
/* 482 */             .get("InvestInEconomyCost") + "", "" + 
/* 483 */             CFG.getPrecision2((getIdeology(ideologyID)).InvestInEconomyCost * 100.0F, 100) + "%", Game_Calendar.IMG_ECONOMY_UP, iX, 0, iW, iH, maxIconW, 
/*     */ 
/*     */             
/* 486 */             ((getIdeology(ideologyID)).InvestInEconomyCost == 0.0F) ? Colors.HOVER_NEUTRAL : (((getIdeology(ideologyID)).InvestInEconomyCost > 0.0F) ? Colors.HOVER_NEGATIVE : Colors.HOVER_POSITIVE)));
/*     */     }
/* 488 */     if ((getIdeology(ideologyID)).IncreaseTaxEfficiencyCost != 0.0F) {
/* 489 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses_Right_Color(Game.lang
/* 490 */             .get("IncreaseTaxEfficiencyCost") + "", "" + 
/* 491 */             CFG.getPrecision2((getIdeology(ideologyID)).IncreaseTaxEfficiencyCost * 100.0F, 100) + "%", Images.taxUp, iX, 0, iW, iH, maxIconW, 
/*     */ 
/*     */             
/* 494 */             ((getIdeology(ideologyID)).IncreaseTaxEfficiencyCost == 0.0F) ? Colors.HOVER_NEUTRAL : (((getIdeology(ideologyID)).IncreaseTaxEfficiencyCost > 0.0F) ? Colors.HOVER_NEGATIVE : Colors.HOVER_POSITIVE)));
/*     */     }
/* 496 */     if ((getIdeology(ideologyID)).DevelopInfrastructureCost != 0.0F) {
/* 497 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses_Right_Color(Game.lang
/* 498 */             .get("DevelopInfrastructureCost") + "", "" + 
/* 499 */             CFG.getPrecision2((getIdeology(ideologyID)).DevelopInfrastructureCost * 100.0F, 100) + "%", Images.infrastructureUp, iX, 0, iW, iH, maxIconW, 
/*     */ 
/*     */             
/* 502 */             ((getIdeology(ideologyID)).DevelopInfrastructureCost == 0.0F) ? Colors.HOVER_NEUTRAL : (((getIdeology(ideologyID)).DevelopInfrastructureCost > 0.0F) ? Colors.HOVER_NEGATIVE : Colors.HOVER_POSITIVE)));
/*     */     }
/* 504 */     if ((getIdeology(ideologyID)).IncreaseManpowerCost != 0.0F) {
/* 505 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses_Right_Color(Game.lang
/* 506 */             .get("IncreaseManpowerCost") + "", "" + 
/* 507 */             CFG.getPrecision2((getIdeology(ideologyID)).IncreaseManpowerCost, 100) + "%", Game_Calendar.IMG_MANPOWER, iX, 0, iW, iH, maxIconW, 
/*     */ 
/*     */             
/* 510 */             ((getIdeology(ideologyID)).IncreaseManpowerCost == 0.0F) ? Colors.HOVER_NEUTRAL : (((getIdeology(ideologyID)).IncreaseManpowerCost > 0.0F) ? Colors.HOVER_NEGATIVE : Colors.HOVER_POSITIVE)));
/*     */     }
/*     */     
/* 513 */     if ((getIdeology(ideologyID)).RecruitArmyCost != 0.0F) {
/* 514 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses_Right_Color(Game.lang
/* 515 */             .get("ArmyRecruitmentCost") + "", "" + 
/* 516 */             CFG.getPrecision2((getIdeology(ideologyID)).RecruitArmyCost, 100) + "%", Images.gold, iX, 0, iW, iH, maxIconW, 
/*     */ 
/*     */             
/* 519 */             ((getIdeology(ideologyID)).RecruitArmyCost == 0.0F) ? Colors.HOVER_NEUTRAL : (((getIdeology(ideologyID)).RecruitArmyCost > 0.0F) ? Colors.HOVER_NEGATIVE : Colors.HOVER_POSITIVE)));
/*     */     }
/*     */     
/* 522 */     if ((getIdeology(ideologyID)).GeneralAttack != 0) {
/* 523 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses_Right_Color(Game.lang
/* 524 */             .get("GeneralsAttack") + "", (
/* 525 */             ((getIdeology(ideologyID)).GeneralAttack > 0) ? "+" : "") + CFG.getPrecision2((getIdeology(ideologyID)).GeneralAttack, 100), Images.attack, iX, 0, iW, iH, maxIconW, 
/*     */ 
/*     */             
/* 528 */             ((getIdeology(ideologyID)).GeneralAttack == 0) ? Colors.HOVER_NEUTRAL : (((getIdeology(ideologyID)).GeneralAttack < 0) ? Colors.HOVER_NEGATIVE : Colors.HOVER_POSITIVE)));
/*     */     }
/* 530 */     if ((getIdeology(ideologyID)).GeneralDefense != 0) {
/* 531 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses_Right_Color(Game.lang
/* 532 */             .get("GeneralsDefense") + "", (
/* 533 */             ((getIdeology(ideologyID)).GeneralDefense > 0) ? "+" : "") + CFG.getPrecision2((getIdeology(ideologyID)).GeneralDefense, 100), Images.defense, iX, 0, iW, iH, maxIconW, 
/*     */ 
/*     */             
/* 536 */             ((getIdeology(ideologyID)).GeneralDefense == 0) ? Colors.HOVER_NEUTRAL : (((getIdeology(ideologyID)).GeneralDefense < 0) ? Colors.HOVER_NEGATIVE : Colors.HOVER_POSITIVE)));
/*     */     }
/* 538 */     if ((getIdeology(ideologyID)).UnitsAttack != 0) {
/* 539 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses_Right_Color(Game.lang
/* 540 */             .get("UnitsAttack") + "", (
/* 541 */             ((getIdeology(ideologyID)).UnitsAttack > 0) ? "+" : "") + CFG.getPrecision2((getIdeology(ideologyID)).UnitsAttack, 100), Images.attack, iX, 0, iW, iH, maxIconW, 
/*     */ 
/*     */             
/* 544 */             ((getIdeology(ideologyID)).UnitsAttack == 0) ? Colors.HOVER_NEUTRAL : (((getIdeology(ideologyID)).UnitsAttack < 0) ? Colors.HOVER_NEGATIVE : Colors.HOVER_POSITIVE)));
/*     */     }
/* 546 */     if ((getIdeology(ideologyID)).UnitsDefense != 0) {
/* 547 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses_Right_Color(Game.lang
/* 548 */             .get("UnitsDefense") + "", (
/* 549 */             ((getIdeology(ideologyID)).UnitsDefense > 0) ? "+" : "") + CFG.getPrecision2((getIdeology(ideologyID)).UnitsDefense, 100), Images.defense, iX, 0, iW, iH, maxIconW, 
/*     */ 
/*     */             
/* 552 */             ((getIdeology(ideologyID)).UnitsDefense == 0) ? Colors.HOVER_NEUTRAL : (((getIdeology(ideologyID)).UnitsDefense < 0) ? Colors.HOVER_NEGATIVE : Colors.HOVER_POSITIVE)));
/*     */     }
/*     */     
/* 555 */     if ((getIdeology(ideologyID)).AdvisorCost != 0.0F) {
/* 556 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses_Right_Color(Game.lang
/* 557 */             .get("AdvisorCost") + "", (
/* 558 */             ((getIdeology(ideologyID)).AdvisorCost > 0.0F) ? "+" : "") + CFG.getPrecision2((getIdeology(ideologyID)).AdvisorCost * 100.0F, 100) + "%", Images.council, iX, 0, iW, iH, maxIconW, 
/*     */ 
/*     */             
/* 561 */             ((getIdeology(ideologyID)).AdvisorCost == 0.0F) ? Colors.HOVER_NEUTRAL : (((getIdeology(ideologyID)).AdvisorCost > 0.0F) ? Colors.HOVER_NEGATIVE : Colors.HOVER_POSITIVE)));
/*     */     }
/* 563 */     if ((getIdeology(ideologyID)).GeneralCost != 0.0F) {
/* 564 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses_Right_Color(Game.lang
/* 565 */             .get("GeneralCost") + "", (
/* 566 */             ((getIdeology(ideologyID)).GeneralCost > 0.0F) ? "+" : "") + CFG.getPrecision2((getIdeology(ideologyID)).GeneralCost * 100.0F, 100) + "%", Images.general, iX, 0, iW, iH, maxIconW, 
/*     */ 
/*     */             
/* 569 */             ((getIdeology(ideologyID)).GeneralCost == 0.0F) ? Colors.HOVER_NEUTRAL : (((getIdeology(ideologyID)).GeneralCost > 0.0F) ? Colors.HOVER_NEGATIVE : Colors.HOVER_POSITIVE)));
/*     */     }
/*     */     
/* 572 */     if ((getIdeology(ideologyID)).MaxNumberOfLoans != 0) {
/* 573 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses_Right_Color(Game.lang
/* 574 */             .get("MaximumNumberOfLoans") + "", (
/* 575 */             ((getIdeology(ideologyID)).MaxNumberOfLoans > 0) ? "+" : "") + (getIdeology(ideologyID)).MaxNumberOfLoans, Images.loan, iX, 0, iW, iH, maxIconW, 
/*     */ 
/*     */             
/* 578 */             ((getIdeology(ideologyID)).MaxNumberOfLoans == 0) ? Colors.HOVER_NEUTRAL : (((getIdeology(ideologyID)).MaxNumberOfLoans < 0) ? Colors.HOVER_NEGATIVE : Colors.HOVER_POSITIVE)));
/*     */     }
/*     */     
/* 581 */     if ((getIdeology(ideologyID)).CoreCost != 0.0F) {
/* 582 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses_Right_Color(Game.lang
/* 583 */             .get("CoreConstruction") + "", (
/* 584 */             ((getIdeology(ideologyID)).CoreCost > 0.0F) ? "+" : "") + CFG.getPrecision2((getIdeology(ideologyID)).CoreCost, 100) + "%", Images.core, iX, 0, iW, iH, maxIconW, 
/*     */ 
/*     */             
/* 587 */             ((getIdeology(ideologyID)).CoreCost == 0.0F) ? Colors.HOVER_NEUTRAL : (((getIdeology(ideologyID)).CoreCost > 0.0F) ? Colors.HOVER_NEGATIVE : Colors.HOVER_POSITIVE)));
/*     */     }
/*     */     
/* 590 */     if ((getIdeology(ideologyID)).ReligionCost != 0.0F) {
/* 591 */       mElementsToSort.add(new ButtonStatsRectIMG_Bonuses_Right_Color(Game.lang
/* 592 */             .get("ReligionConversionCost") + "", (
/* 593 */             ((getIdeology(ideologyID)).ReligionCost > 0.0F) ? "+" : "") + CFG.getPrecision2((getIdeology(ideologyID)).ReligionCost, 100) + "%", Images.religion, iX, 0, iW, iH, maxIconW, 
/*     */ 
/*     */             
/* 596 */             ((getIdeology(ideologyID)).ReligionCost == 0.0F) ? Colors.HOVER_NEUTRAL : (((getIdeology(ideologyID)).ReligionCost > 0.0F) ? Colors.HOVER_NEGATIVE : Colors.HOVER_POSITIVE)));
/*     */     }
/*     */     
/* 599 */     List<MenuElement> elementsOut = new ArrayList<>();
/*     */ 
/*     */     
/* 602 */     while (mElementsToSort.size() > 0) {
/* 603 */       int addID = 0;
/*     */       
/* 605 */       for (int o = 1, oSize = mElementsToSort.size(); o < oSize; o++) {
/* 606 */         if (CFG.compareAlphabetic_TwoString(((MenuElement)mElementsToSort.get(addID)).getText(), ((MenuElement)mElementsToSort.get(o)).getText())) {
/* 607 */           addID = o;
/*     */         }
/*     */       } 
/*     */       
/* 611 */       elementsOut.add(mElementsToSort.get(addID));
/* 612 */       ((MenuElement)elementsOut.get(elementsOut.size() - 1)).setPosY(iY);
/* 613 */       iY += ((MenuElement)elementsOut.get(elementsOut.size() - 1)).getHeight() + CFG.PADDING;
/*     */       
/* 615 */       mElementsToSort.remove(addID);
/*     */     } 
/*     */     
/* 618 */     return elementsOut;
/*     */   }
/*     */   
/*     */   public MenuElement_Hover getHoverIdeology(int ideologyID, boolean showChangeIdeology, boolean inChangeIdeology) {
/* 622 */     List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 623 */     List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */     
/* 625 */     if (inChangeIdeology) {
/* 626 */       nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("ChangeTypeOfGovernmentTo") + ": ", CFG.FONT_BOLD));
/* 627 */       nData.add(new MenuElement_HoverElement_Type_TextTitle_BG_Clear(((Ideology)this.lIdeologies.get(ideologyID)).Name, CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 628 */       nElements.add(new MenuElement_HoverElement(nData));
/* 629 */       nData.clear();
/*     */       
/* 631 */       if (((Ideology)this.lIdeologies.get(ideologyID)).REQUIRED_TECHNOLOGY >= 0) {
/* 632 */         nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("RequiredTechnology") + ": ", CFG.FONT_REGULAR_SMALL));
/* 633 */         nData.add(new MenuElement_HoverElement_Type_Text(((TechnologyTree.Technology)TechnologyTree.lTechnology.get(((Ideology)this.lIdeologies.get(ideologyID)).REQUIRED_TECHNOLOGY)).Name, CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 634 */         nData.add(new MenuElement_HoverElement_Type_Image(Game_Calendar.IMG_TECHNOLOGY, CFG.PADDING, 0));
/* 635 */         nElements.add(new MenuElement_HoverElement(nData));
/* 636 */         nData.clear();
/*     */       } 
/*     */       
/* 639 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Cost") + ": ", CFG.FONT_REGULAR_SMALL));
/* 640 */       nData.add(new MenuElement_HoverElement_Type_Text(CFG.getPrecision2(GameValues.government.CHANGE_GOVERNMENT_COST, 10), CFG.FONT_BOLD_SMALL, ((Game.getCiv(Game.player.iCivID)).fGold > GameValues.government.CHANGE_GOVERNMENT_COST) ? Colors.HOVER_RIGHT : Colors.COLOR_TEXT_MODIFIER_NEGATIVE));
/* 641 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.gold, CFG.PADDING, 0));
/* 642 */       nElements.add(new MenuElement_HoverElement(nData));
/* 643 */       nData.clear();
/*     */       
/* 645 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("LegacyPoints") + ": ", CFG.FONT_REGULAR_SMALL));
/* 646 */       nData.add(new MenuElement_HoverElement_Type_Text(CFG.getPrecision2(GameValues.government.CHANGE_GOVERNMENT_COST_LEGACY, 10), CFG.FONT_BOLD_SMALL, ((Game.getCiv(Game.player.iCivID)).fLegacy > GameValues.government.CHANGE_GOVERNMENT_COST_LEGACY) ? Colors.HOVER_RIGHT : Colors.COLOR_TEXT_MODIFIER_NEGATIVE));
/* 647 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.legacy, CFG.PADDING, 0));
/* 648 */       nElements.add(new MenuElement_HoverElement(nData));
/* 649 */       nData.clear();
/*     */       
/* 651 */       nData.add(new MenuElement_HoverElement_Type_Line());
/* 652 */       nElements.add(new MenuElement_HoverElement(nData));
/* 653 */       nData.clear();
/*     */     } else {
/*     */       
/* 656 */       nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Government") + ": ", CFG.FONT_BOLD));
/* 657 */       nData.add(new MenuElement_HoverElement_Type_TextTitle(((Ideology)this.lIdeologies.get(ideologyID)).Name, CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 658 */       nElements.add(new MenuElement_HoverElement(nData));
/* 659 */       nData.clear();
/*     */       
/* 661 */       nData.add(new MenuElement_HoverElement_Type_Line());
/* 662 */       nElements.add(new MenuElement_HoverElement(nData));
/* 663 */       nData.clear();
/*     */     } 
/*     */     
/* 666 */     if ((getIdeology(ideologyID)).MonthlyIncome != 0.0F) {
/* 667 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("MonthlyIncome") + ": ", (((getIdeology(ideologyID)).MonthlyIncome > 0.0F) ? "+" : "") + CFG.getPrecision2((getIdeology(ideologyID)).MonthlyIncome, 100), Images.gold, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, ((getIdeology(ideologyID)).MonthlyIncome > 0.0F) ? Colors.COLOR_TEXT_MODIFIER_POSITIVE : Colors.COLOR_TEXT_MODIFIER_NEGATIVE));
/* 668 */       nElements.add(new MenuElement_HoverElement(nData));
/* 669 */       nData.clear();
/*     */     } 
/*     */     
/* 672 */     if ((getIdeology(ideologyID)).MonthlyLegacy != 0.0F) {
/* 673 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("MonthlyLegacy") + ": ", (((getIdeology(ideologyID)).MonthlyLegacy > 0.0F) ? "+" : "") + CFG.getPrecision2((getIdeology(ideologyID)).MonthlyLegacy, 100), Images.legacy, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, ((getIdeology(ideologyID)).MonthlyLegacy > 0.0F) ? Colors.COLOR_TEXT_MODIFIER_POSITIVE : Colors.COLOR_TEXT_MODIFIER_NEGATIVE));
/* 674 */       nElements.add(new MenuElement_HoverElement(nData));
/* 675 */       nData.clear();
/*     */     } 
/*     */     
/* 678 */     if ((getIdeology(ideologyID)).TaxEfficiency != 0.0F) {
/* 679 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("TaxEfficiency") + ": ", (((getIdeology(ideologyID)).TaxEfficiency > 0.0F) ? "+" : "") + CFG.getPrecision2((getIdeology(ideologyID)).TaxEfficiency, 100) + "%", Images.tax, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, ((getIdeology(ideologyID)).TaxEfficiency > 0.0F) ? Colors.COLOR_TEXT_MODIFIER_POSITIVE : Colors.COLOR_TEXT_MODIFIER_NEGATIVE));
/* 680 */       nElements.add(new MenuElement_HoverElement(nData));
/* 681 */       nData.clear();
/*     */     } 
/*     */     
/* 684 */     if ((getIdeology(ideologyID)).ProductionEfficiency != 0.0F) {
/* 685 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("ProductionEfficiency") + ": ", (((getIdeology(ideologyID)).ProductionEfficiency > 0.0F) ? "+" : "") + CFG.getPrecision2((getIdeology(ideologyID)).ProductionEfficiency, 100) + "%", Images.goods, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, ((getIdeology(ideologyID)).ProductionEfficiency > 0.0F) ? Colors.COLOR_TEXT_MODIFIER_POSITIVE : Colors.COLOR_TEXT_MODIFIER_NEGATIVE));
/* 686 */       nElements.add(new MenuElement_HoverElement(nData));
/* 687 */       nData.clear();
/*     */     } 
/*     */     
/* 690 */     if ((getIdeology(ideologyID)).ProvinceMaintenance != 0.0F) {
/* 691 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("ProvinceMaintenance") + ": ", (((getIdeology(ideologyID)).ProvinceMaintenance > 0.0F) ? "+" : "") + CFG.getPrecision2((getIdeology(ideologyID)).ProvinceMaintenance, 100) + "%", Images.gold, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, ((getIdeology(ideologyID)).ProvinceMaintenance < 0.0F) ? Colors.COLOR_TEXT_MODIFIER_POSITIVE : Colors.COLOR_TEXT_MODIFIER_NEGATIVE));
/* 692 */       nElements.add(new MenuElement_HoverElement(nData));
/* 693 */       nData.clear();
/*     */     } 
/*     */     
/* 696 */     if ((getIdeology(ideologyID)).InvestInEconomyCost != 0.0F) {
/* 697 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("InvestInEconomyCost") + ": ", (((getIdeology(ideologyID)).InvestInEconomyCost > 0.0F) ? "+" : "") + CFG.getPrecision2((getIdeology(ideologyID)).InvestInEconomyCost * 100.0F, 100) + "%", Game_Calendar.IMG_ECONOMY_UP, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, ((getIdeology(ideologyID)).InvestInEconomyCost < 0.0F) ? Colors.COLOR_TEXT_MODIFIER_POSITIVE : Colors.COLOR_TEXT_MODIFIER_NEGATIVE));
/* 698 */       nElements.add(new MenuElement_HoverElement(nData));
/* 699 */       nData.clear();
/*     */     } 
/* 701 */     if ((getIdeology(ideologyID)).IncreaseTaxEfficiencyCost != 0.0F) {
/* 702 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("IncreaseTaxEfficiencyCost") + ": ", (((getIdeology(ideologyID)).IncreaseTaxEfficiencyCost > 0.0F) ? "+" : "") + CFG.getPrecision2((getIdeology(ideologyID)).IncreaseTaxEfficiencyCost * 100.0F, 100) + "%", Images.taxUp, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, ((getIdeology(ideologyID)).IncreaseTaxEfficiencyCost < 0.0F) ? Colors.COLOR_TEXT_MODIFIER_POSITIVE : Colors.COLOR_TEXT_MODIFIER_NEGATIVE));
/* 703 */       nElements.add(new MenuElement_HoverElement(nData));
/* 704 */       nData.clear();
/*     */     } 
/* 706 */     if ((getIdeology(ideologyID)).DevelopInfrastructureCost != 0.0F) {
/* 707 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("DevelopInfrastructureCost") + ": ", (((getIdeology(ideologyID)).DevelopInfrastructureCost > 0.0F) ? "+" : "") + CFG.getPrecision2((getIdeology(ideologyID)).DevelopInfrastructureCost * 100.0F, 100) + "%", Images.infrastructureUp, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, ((getIdeology(ideologyID)).DevelopInfrastructureCost < 0.0F) ? Colors.COLOR_TEXT_MODIFIER_POSITIVE : Colors.COLOR_TEXT_MODIFIER_NEGATIVE));
/* 708 */       nElements.add(new MenuElement_HoverElement(nData));
/* 709 */       nData.clear();
/*     */     } 
/* 711 */     if ((getIdeology(ideologyID)).IncreaseManpowerCost != 0.0F) {
/* 712 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("IncreaseManpowerCost") + ": ", (((getIdeology(ideologyID)).IncreaseManpowerCost > 0.0F) ? "+" : "") + CFG.getPrecision2((getIdeology(ideologyID)).IncreaseManpowerCost, 100) + "%", Game_Calendar.IMG_MANPOWER_UP, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, ((getIdeology(ideologyID)).IncreaseManpowerCost < 0.0F) ? Colors.COLOR_TEXT_MODIFIER_POSITIVE : Colors.COLOR_TEXT_MODIFIER_NEGATIVE));
/* 713 */       nElements.add(new MenuElement_HoverElement(nData));
/* 714 */       nData.clear();
/*     */     } 
/*     */     
/* 717 */     if ((getIdeology(ideologyID)).ConstructionCost != 0.0F) {
/* 718 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("ConstructionCost") + ": ", (((getIdeology(ideologyID)).ConstructionCost > 0.0F) ? "+" : "") + CFG.getPrecision2((getIdeology(ideologyID)).ConstructionCost * 100.0F, 100) + "%", Images.construction, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, ((getIdeology(ideologyID)).ConstructionCost * 100.0F < 0.0F) ? Colors.COLOR_TEXT_MODIFIER_POSITIVE : Colors.COLOR_TEXT_MODIFIER_NEGATIVE));
/* 719 */       nElements.add(new MenuElement_HoverElement(nData));
/* 720 */       nData.clear();
/*     */     } 
/* 722 */     if ((getIdeology(ideologyID)).AdministrationBuildingsCost != 0.0F) {
/* 723 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("AdministrationBuildingsCost") + ": ", (((getIdeology(ideologyID)).AdministrationBuildingsCost * 100.0F > 0.0F) ? "+" : "") + CFG.getPrecision2((getIdeology(ideologyID)).AdministrationBuildingsCost * 100.0F, 100) + "%", Images.construction, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, ((getIdeology(ideologyID)).AdministrationBuildingsCost * 100.0F < 0.0F) ? Colors.COLOR_TEXT_MODIFIER_POSITIVE : Colors.COLOR_TEXT_MODIFIER_NEGATIVE));
/* 724 */       nElements.add(new MenuElement_HoverElement(nData));
/* 725 */       nData.clear();
/*     */     } 
/* 727 */     if ((getIdeology(ideologyID)).EconomyBuildingsCost != 0.0F) {
/* 728 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("EconomyBuildingsCost") + ": ", (((getIdeology(ideologyID)).EconomyBuildingsCost * 100.0F > 0.0F) ? "+" : "") + CFG.getPrecision2((getIdeology(ideologyID)).EconomyBuildingsCost * 100.0F, 100) + "%", Images.construction, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, ((getIdeology(ideologyID)).EconomyBuildingsCost * 100.0F < 0.0F) ? Colors.COLOR_TEXT_MODIFIER_POSITIVE : Colors.COLOR_TEXT_MODIFIER_NEGATIVE));
/* 729 */       nElements.add(new MenuElement_HoverElement(nData));
/* 730 */       nData.clear();
/*     */     } 
/* 732 */     if ((getIdeology(ideologyID)).MilitaryBuildingsCost != 0.0F) {
/* 733 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("MilitaryBuildingsCost") + ": ", (((getIdeology(ideologyID)).MilitaryBuildingsCost * 100.0F > 0.0F) ? "+" : "") + CFG.getPrecision2((getIdeology(ideologyID)).MilitaryBuildingsCost * 100.0F, 100) + "%", Images.construction, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, ((getIdeology(ideologyID)).MilitaryBuildingsCost * 100.0F < 0.0F) ? Colors.COLOR_TEXT_MODIFIER_POSITIVE : Colors.COLOR_TEXT_MODIFIER_NEGATIVE));
/* 734 */       nElements.add(new MenuElement_HoverElement(nData));
/* 735 */       nData.clear();
/*     */     } 
/* 737 */     if ((getIdeology(ideologyID)).ConstructionTime != 0.0F) {
/* 738 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("ConstructionTime") + ": ", (((getIdeology(ideologyID)).ConstructionTime > 0.0F) ? "+" : "") + CFG.getPrecision2((getIdeology(ideologyID)).ConstructionTime * 100.0F, 100) + "%", Images.buildTime, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, ((getIdeology(ideologyID)).ConstructionTime < 0.0F) ? Colors.COLOR_TEXT_MODIFIER_POSITIVE : Colors.COLOR_TEXT_MODIFIER_NEGATIVE));
/* 739 */       nElements.add(new MenuElement_HoverElement(nData));
/* 740 */       nData.clear();
/*     */     } 
/* 742 */     if ((getIdeology(ideologyID)).BuildingSlot != 0) {
/* 743 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("BuildingSlot") + ": ", (((getIdeology(ideologyID)).BuildingSlot > 0) ? "+" : "") + CFG.getPrecision2((getIdeology(ideologyID)).BuildingSlot, 100), Images.build, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, ((getIdeology(ideologyID)).BuildingSlot > 0) ? Colors.COLOR_TEXT_MODIFIER_POSITIVE : Colors.COLOR_TEXT_MODIFIER_NEGATIVE));
/* 744 */       nElements.add(new MenuElement_HoverElement(nData));
/* 745 */       nData.clear();
/*     */     } 
/*     */     
/* 748 */     if ((getIdeology(ideologyID)).MaxManpower != 0.0F) {
/* 749 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("MaximumManpower") + ": ", (((getIdeology(ideologyID)).MaxManpower > 0.0F) ? "+" : "") + (int)(getIdeology(ideologyID)).MaxManpower, Game_Calendar.IMG_MANPOWER_UP, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, ((getIdeology(ideologyID)).MaxManpower > 0.0F) ? Colors.COLOR_TEXT_MODIFIER_POSITIVE : Colors.COLOR_TEXT_MODIFIER_NEGATIVE));
/* 750 */       nElements.add(new MenuElement_HoverElement(nData));
/* 751 */       nData.clear();
/*     */     } 
/*     */     
/* 754 */     if ((getIdeology(ideologyID)).ArmyMaintenance != 0.0F) {
/* 755 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("ArmyMaintenance") + ": ", (((getIdeology(ideologyID)).ArmyMaintenance > 0.0F) ? "+" : "") + CFG.getPrecision2((getIdeology(ideologyID)).ArmyMaintenance, 100) + "%", Images.armyMaintenance, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, ((getIdeology(ideologyID)).ArmyMaintenance < 0.0F) ? Colors.COLOR_TEXT_MODIFIER_POSITIVE : Colors.COLOR_TEXT_MODIFIER_NEGATIVE));
/* 756 */       nElements.add(new MenuElement_HoverElement(nData));
/* 757 */       nData.clear();
/*     */     } 
/* 759 */     if ((getIdeology(ideologyID)).RecruitmentTime != 0.0F) {
/* 760 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("RecruitmentTime") + ": ", (((getIdeology(ideologyID)).RecruitmentTime > 0.0F) ? "+" : "") + CFG.getPrecision2((getIdeology(ideologyID)).RecruitmentTime, 100) + "%", Game_Calendar.IMG_MANPOWER_TIME, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, ((getIdeology(ideologyID)).RecruitmentTime < 0.0F) ? Colors.COLOR_TEXT_MODIFIER_POSITIVE : Colors.COLOR_TEXT_MODIFIER_NEGATIVE));
/* 761 */       nElements.add(new MenuElement_HoverElement(nData));
/* 762 */       nData.clear();
/*     */     } 
/*     */     
/* 765 */     if ((getIdeology(ideologyID)).RecruitArmyCost != 0.0F) {
/* 766 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("ArmyRecruitmentCost") + ": ", (((getIdeology(ideologyID)).RecruitArmyCost > 0.0F) ? "+" : "") + CFG.getPrecision2((getIdeology(ideologyID)).RecruitArmyCost, 100) + "%", Images.gold, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, ((getIdeology(ideologyID)).RecruitArmyCost < 0.0F) ? Colors.COLOR_TEXT_MODIFIER_POSITIVE : Colors.COLOR_TEXT_MODIFIER_NEGATIVE));
/* 767 */       nElements.add(new MenuElement_HoverElement(nData));
/* 768 */       nData.clear();
/*     */     } 
/*     */     
/* 771 */     if ((getIdeology(ideologyID)).GeneralAttack != 0) {
/* 772 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("GeneralsAttack") + ": ", (((getIdeology(ideologyID)).GeneralAttack > 0) ? "+" : "") + CFG.getPrecision2((getIdeology(ideologyID)).GeneralAttack, 1), Images.attack, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, ((getIdeology(ideologyID)).GeneralAttack > 0) ? Colors.COLOR_TEXT_MODIFIER_POSITIVE : Colors.COLOR_TEXT_MODIFIER_NEGATIVE));
/* 773 */       nElements.add(new MenuElement_HoverElement(nData));
/* 774 */       nData.clear();
/*     */     } 
/* 776 */     if ((getIdeology(ideologyID)).GeneralDefense != 0) {
/* 777 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("GeneralsDefense") + ": ", (((getIdeology(ideologyID)).GeneralDefense > 0) ? "+" : "") + CFG.getPrecision2((getIdeology(ideologyID)).GeneralDefense, 1), Images.defense, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, ((getIdeology(ideologyID)).GeneralDefense > 0) ? Colors.COLOR_TEXT_MODIFIER_POSITIVE : Colors.COLOR_TEXT_MODIFIER_NEGATIVE));
/* 778 */       nElements.add(new MenuElement_HoverElement(nData));
/* 779 */       nData.clear();
/*     */     } 
/* 781 */     if ((getIdeology(ideologyID)).UnitsAttack != 0) {
/* 782 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("UnitsAttack") + ": ", (((getIdeology(ideologyID)).UnitsAttack > 0) ? "+" : "") + CFG.getPrecision2((getIdeology(ideologyID)).UnitsAttack, 1), Images.attack, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, ((getIdeology(ideologyID)).UnitsAttack > 0) ? Colors.COLOR_TEXT_MODIFIER_POSITIVE : Colors.COLOR_TEXT_MODIFIER_NEGATIVE));
/* 783 */       nElements.add(new MenuElement_HoverElement(nData));
/* 784 */       nData.clear();
/*     */     } 
/* 786 */     if ((getIdeology(ideologyID)).UnitsDefense != 0) {
/* 787 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("UnitsDefense") + ": ", (((getIdeology(ideologyID)).UnitsDefense > 0) ? "+" : "") + CFG.getPrecision2((getIdeology(ideologyID)).UnitsDefense, 1), Images.defense, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, ((getIdeology(ideologyID)).UnitsDefense > 0) ? Colors.COLOR_TEXT_MODIFIER_POSITIVE : Colors.COLOR_TEXT_MODIFIER_NEGATIVE));
/* 788 */       nElements.add(new MenuElement_HoverElement(nData));
/* 789 */       nData.clear();
/*     */     } 
/*     */     
/* 792 */     if ((getIdeology(ideologyID)).AdvisorCost != 0.0F) {
/* 793 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("AdvisorCost") + ": ", (((getIdeology(ideologyID)).AdvisorCost > 0.0F) ? "+" : "") + CFG.getPrecision2((getIdeology(ideologyID)).AdvisorCost * 100.0F, 100) + "%", Images.council, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, ((getIdeology(ideologyID)).AdvisorCost < 0.0F) ? Colors.COLOR_TEXT_MODIFIER_POSITIVE : Colors.COLOR_TEXT_MODIFIER_NEGATIVE));
/* 794 */       nElements.add(new MenuElement_HoverElement(nData));
/* 795 */       nData.clear();
/*     */     } 
/* 797 */     if ((getIdeology(ideologyID)).GeneralCost != 0.0F) {
/* 798 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("GeneralCost") + ": ", (((getIdeology(ideologyID)).GeneralCost > 0.0F) ? "+" : "") + CFG.getPrecision2((getIdeology(ideologyID)).GeneralCost * 100.0F, 100) + "%", Images.general, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, ((getIdeology(ideologyID)).GeneralCost < 0.0F) ? Colors.COLOR_TEXT_MODIFIER_POSITIVE : Colors.COLOR_TEXT_MODIFIER_NEGATIVE));
/* 799 */       nElements.add(new MenuElement_HoverElement(nData));
/* 800 */       nData.clear();
/*     */     } 
/*     */     
/* 803 */     if ((getIdeology(ideologyID)).MaxNumberOfLoans != 0) {
/* 804 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("MaximumNumberOfLoans") + ": ", (((getIdeology(ideologyID)).MaxNumberOfLoans > 0) ? "+" : "") + CFG.getPrecision2((getIdeology(ideologyID)).MaxNumberOfLoans, 1), Images.loan, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, ((getIdeology(ideologyID)).MaxNumberOfLoans > 0) ? Colors.COLOR_TEXT_MODIFIER_POSITIVE : Colors.COLOR_TEXT_MODIFIER_NEGATIVE));
/* 805 */       nElements.add(new MenuElement_HoverElement(nData));
/* 806 */       nData.clear();
/*     */     } 
/*     */     
/* 809 */     if ((getIdeology(ideologyID)).CoreCost != 0.0F) {
/* 810 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("CoreConstruction") + ": ", (((getIdeology(ideologyID)).CoreCost > 0.0F) ? "+" : "") + CFG.getPrecision2((getIdeology(ideologyID)).CoreCost, 100) + "%", Images.core, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, ((getIdeology(ideologyID)).CoreCost < 0.0F) ? Colors.COLOR_TEXT_MODIFIER_POSITIVE : Colors.COLOR_TEXT_MODIFIER_NEGATIVE));
/* 811 */       nElements.add(new MenuElement_HoverElement(nData));
/* 812 */       nData.clear();
/*     */     } 
/*     */     
/* 815 */     if ((getIdeology(ideologyID)).ReligionCost != 0.0F) {
/* 816 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("ReligionConversionCost") + ": ", (((getIdeology(ideologyID)).ReligionCost > 0.0F) ? "+" : "") + CFG.getPrecision2((getIdeology(ideologyID)).ReligionCost, 100) + "%", Images.religion, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, ((getIdeology(ideologyID)).ReligionCost < 0.0F) ? Colors.COLOR_TEXT_MODIFIER_POSITIVE : Colors.COLOR_TEXT_MODIFIER_NEGATIVE));
/* 817 */       nElements.add(new MenuElement_HoverElement(nData));
/* 818 */       nData.clear();
/*     */     } 
/*     */     
/* 821 */     if (showChangeIdeology) {
/* 822 */       nData.add(new MenuElement_HoverElement_Type_Empty());
/* 823 */       nElements.add(new MenuElement_HoverElement(nData));
/* 824 */       nData.clear();
/*     */       
/* 826 */       nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("ChangeTypeOfGovernment"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 827 */       nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.government, CFG.PADDING, 0));
/* 828 */       nElements.add(new MenuElement_HoverElement(nData));
/* 829 */       nData.clear();
/*     */       
/* 831 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Cost") + ": ", CFG.FONT_REGULAR_SMALL));
/* 832 */       nData.add(new MenuElement_HoverElement_Type_Text(CFG.getPrecision2(GameValues.government.CHANGE_GOVERNMENT_COST, 10), CFG.FONT_BOLD_SMALL, ((Game.getCiv(Game.player.iCivID)).fGold > GameValues.government.CHANGE_GOVERNMENT_COST) ? Colors.HOVER_RIGHT : Colors.COLOR_TEXT_MODIFIER_NEGATIVE));
/* 833 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.gold, CFG.PADDING, 0));
/* 834 */       nElements.add(new MenuElement_HoverElement(nData));
/* 835 */       nData.clear();
/*     */       
/* 837 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("LegacyPoints") + ": ", CFG.FONT_REGULAR_SMALL));
/* 838 */       nData.add(new MenuElement_HoverElement_Type_Text(CFG.getPrecision2(GameValues.government.CHANGE_GOVERNMENT_COST_LEGACY, 10), CFG.FONT_BOLD_SMALL, ((Game.getCiv(Game.player.iCivID)).fLegacy > GameValues.government.CHANGE_GOVERNMENT_COST_LEGACY) ? Colors.HOVER_RIGHT : Colors.COLOR_TEXT_MODIFIER_NEGATIVE));
/* 839 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.legacy, CFG.PADDING, 0));
/* 840 */       nElements.add(new MenuElement_HoverElement(nData));
/* 841 */       nData.clear();
/*     */     } 
/*     */     
/* 844 */     return new MenuElement_Hover(nElements);
/*     */   }
/*     */   
/*     */   public final boolean changeGovernmentType(int iCivID, int toIdeologyID, boolean free) {
/* 848 */     return changeGovernmentType(iCivID, toIdeologyID, free, false);
/*     */   }
/*     */   
/*     */   public final boolean changeGovernmentType(int iCivID, int toIdeologyID, boolean free, boolean fromMulti) {
/* 852 */     if (!fromMulti) {
/* 853 */       if (Game.getCiv(iCivID).getIdeologyID() == toIdeologyID) {
/* 854 */         return false;
/*     */       }
/* 856 */       if (!free && (Game.getCiv(iCivID)).fGold < GameValues.government.CHANGE_GOVERNMENT_COST) {
/* 857 */         return false;
/*     */       }
/* 859 */       if (!free && (Game.getCiv(iCivID)).fLegacy < GameValues.government.CHANGE_GOVERNMENT_COST_LEGACY) {
/* 860 */         return false;
/*     */       }
/* 862 */       if (!free && (Game.ideologiesManager.getIdeology(toIdeologyID)).REQUIRED_TECHNOLOGY >= 0 && !Game.getCiv(iCivID).getTechResearched((Game.ideologiesManager.getIdeology(toIdeologyID)).REQUIRED_TECHNOLOGY)) {
/* 863 */         return false;
/*     */       }
/*     */       
/* 866 */       if (SteamMultiManager.isHost()) {
/* 867 */         M_ChangeGovernment.serializeCommand(iCivID, toIdeologyID, free);
/*     */       } else {
/*     */         
/* 870 */         M_ChangeGovernment.requestCommand(iCivID, toIdeologyID, free);
/* 871 */         return true;
/*     */       } 
/*     */     } 
/*     */     
/* 875 */     Game.addSimpleTask(new Game.SimpleTask("changeGovernment" + Game.getCiv(iCivID).getCivName(), iCivID, toIdeologyID)
/*     */         {
/*     */           public void update() {
/* 878 */             IdeologiesManager.this.updateCivBonuses(this.id, Game.getCiv(this.id).getIdeologyID(), -1, true);
/* 879 */             Game.updateCivilizationIdeology_InGame(this.id, Game.ideologiesManager.getRealTag(Game.getCiv(this.id).getCivTag()) + (Game.ideologiesManager.getIdeology(this.id2)).Extra_Tag);
/*     */             
/* 881 */             IdeologiesManager.this.updateCivBonuses(this.id, Game.getCiv(this.id).getIdeologyID(), 1, false);
/*     */             
/* 883 */             RulersManager.loadRuler(this.id, Game.getCiv(this.id).getCivTag(), false);
/*     */             
/* 885 */             (Game.getCiv(this.id)).fGold -= GameValues.government.CHANGE_GOVERNMENT_COST;
/* 886 */             (Game.getCiv(this.id)).fLegacy -= GameValues.government.CHANGE_GOVERNMENT_COST_LEGACY;
/*     */             
/* 888 */             Game.getCiv(this.id).updateTotalIncomePerMonth();
/*     */           }
/*     */         });
/*     */     
/* 892 */     return true;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\map\IdeologiesManager.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */