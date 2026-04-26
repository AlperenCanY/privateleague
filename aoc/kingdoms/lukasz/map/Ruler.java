/*     */ package aoc.kingdoms.lukasz.map;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*     */ import aoc.kingdoms.lukasz.jakowski.SaveLoad.SaveGameManager;
/*     */ import aoc.kingdoms.lukasz.map.civilization.CivilizationBonuses;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class Ruler
/*     */ {
/*     */   public String Name;
/*     */   public String ImageID;
/*     */   public boolean kingImage;
/*     */   public int BornDay;
/*     */   public int BornMonth;
/*     */   public int BornYear;
/*     */   public boolean isRandom = false;
/*     */   public CivilizationBonuses rulerBonuses;
/*     */   
/*     */   public Ruler() {}
/*     */   
/*     */   public Ruler(int iCivID, String Name, String ImageID, int BornDay, int BornMonth, int BornYear, int ReignYear, boolean isRandom, boolean kingImage) {
/*  29 */     this.Name = Name;
/*  30 */     this.ImageID = "" + ImageID;
/*  31 */     this.kingImage = kingImage;
/*     */     
/*  33 */     this.BornDay = Math.max(1, BornDay);
/*  34 */     this.BornMonth = BornMonth;
/*  35 */     this.BornYear = BornYear;
/*     */     
/*  37 */     this.isRandom = isRandom;
/*     */     
/*  39 */     initRulerBonuses(iCivID);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Ruler(SaveGameManager.Save_Civ_Ruler saveRuler) {
/*  46 */     this.Name = saveRuler.n;
/*  47 */     this.ImageID = "" + saveRuler.a;
/*  48 */     this.kingImage = saveRuler.k;
/*     */     
/*  50 */     this.BornDay = saveRuler.d;
/*  51 */     this.BornMonth = saveRuler.m;
/*  52 */     this.BornYear = saveRuler.y;
/*     */     
/*  54 */     this.isRandom = saveRuler.r;
/*     */   }
/*     */   
/*     */   public final void initRulerBonuses_Load(int iCivID, CivilizationBonuses bonuses) {
/*  58 */     this.rulerBonuses = bonuses;
/*     */     
/*  60 */     updateCivBonuses(iCivID, 1);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private final void initRulerBonuses(int iCivID) {
/*  66 */     this.rulerBonuses = new CivilizationBonuses();
/*     */     
/*  68 */     int iRandom = Game.oR.nextInt(11);
/*     */ 
/*     */     
/*  71 */     switch (iRandom) {
/*     */       case 0:
/*  73 */         this.rulerBonuses.MonthlyIncome = GameValues.court.RULER_MONTHLY_INCOME_MIN + Game.oR.nextInt((int)(GameValues.court.RULER_MONTHLY_INCOME_RANDOM * 100.0F)) / 100.0F;
/*     */         
/*  75 */         if (this.rulerBonuses.MonthlyIncome == 0.0F) {
/*  76 */           this.rulerBonuses.MonthlyIncome = 0.01F;
/*     */         }
/*     */         break;
/*     */       case 1:
/*  80 */         this.rulerBonuses.TaxEfficiency = GameValues.court.RULER_TAX_EFFICIENCY_MIN + Game.oR.nextInt((int)(GameValues.court.RULER_TAX_EFFICIENCY_RANDOM * 100.0F)) / 100.0F;
/*     */         break;
/*     */       case 2:
/*  83 */         this.rulerBonuses.ProductionEfficiency = GameValues.court.RULER_PRODUCTION_EFFICIENCY_MIN + Game.oR.nextInt((int)(GameValues.court.RULER_PRODUCTION_EFFICIENCY_RANDOM * 100.0F)) / 100.0F;
/*     */         break;
/*     */       case 3:
/*  86 */         this.rulerBonuses.IncreaseGrowthRateCost = -GameValues.court.RULER_INCREASE_GROWTH_RATE_COST_MIN - Game.oR.nextInt((int)(GameValues.court.RULER_INCREASE_GROWTH_RATE_COST_RANDOM * 10000.0F)) / 10000.0F;
/*     */         break;
/*     */       case 4:
/*  89 */         this.rulerBonuses.ConstructionCost = -GameValues.court.RULER_CONSTRUCTION_COST_MIN - Game.oR.nextInt((int)(GameValues.court.RULER_CONSTRUCTION_COST_RANDOM * 10000.0F)) / 10000.0F;
/*     */         break;
/*     */       case 5:
/*  92 */         this.rulerBonuses.InvestInEconomyCost = -GameValues.court.RULER_INVEST_COST_MIN - Game.oR.nextInt((int)(GameValues.court.RULER_INVEST_COST_RANDOM * 10000.0F)) / 10000.0F;
/*     */         break;
/*     */       case 6:
/*  95 */         this.rulerBonuses.IncreaseTaxEfficiencyCost = -GameValues.court.RULER_INCREASE_TAX_EFFICIENCY_COST_MIN - Game.oR.nextInt((int)(GameValues.court.RULER_INCREASE_TAX_EFFICIENCY_COST_RANDOM * 10000.0F)) / 10000.0F;
/*     */         break;
/*     */       case 7:
/*  98 */         this.rulerBonuses.DevelopInfrastructureCost = -GameValues.court.RULER_DEVELOP_INFRASTRUCTURE_COST_MIN - Game.oR.nextInt((int)(GameValues.court.RULER_DEVELOP_INFRASTRUCTURE_COST_RANDOM * 10000.0F)) / 10000.0F;
/*     */         break;
/*     */       case 8:
/* 101 */         this.rulerBonuses.Devastation = GameValues.court.RULER_DEVASTATION_MIN + Game.oR.nextInt((int)(GameValues.court.RULER_DEVASTATION_RANDOM * 10000.0F)) / 10000.0F;
/*     */         break;
/*     */       case 9:
/* 104 */         this.rulerBonuses.IncreaseManpowerCost = -GameValues.court.RULER_INCREASE_MANPOWER_COST_MIN - Game.oR.nextInt((int)(GameValues.court.RULER_INCREASE_MANPOWER_COST_RANDOM * 100.0F)) / 100.0F;
/*     */         break;
/*     */       default:
/* 107 */         this.rulerBonuses.ProvinceMaintenance = -GameValues.court.RULER_PROVINCE_MAINTENANCE_MIN - Game.oR.nextInt((int)(GameValues.court.RULER_PROVINCE_MAINTENANCE_RANDOM * 100.0F)) / 100.0F;
/*     */         break;
/*     */     } 
/*     */ 
/*     */     
/* 112 */     iRandom = Game.oR.nextInt(7);
/*     */     
/* 114 */     switch (iRandom) {
/*     */       case 0:
/* 116 */         this.rulerBonuses.MaxManpower = GameValues.court.RULER_MAX_MANPOWER_MIN + Game.oR.nextInt((int)(GameValues.court.RULER_MAX_MANPOWER_RANDOM * 100.0F)) / 100.0F;
/*     */         break;
/*     */       case 1:
/* 119 */         this.rulerBonuses.RecruitmentTime = -GameValues.court.RULER_RECRUITMENT_TIME_MIN - Game.oR.nextInt((int)(GameValues.court.RULER_RECRUITMENT_TIME_RANDOM * 100.0F)) / 100.0F;
/*     */         break;
/*     */       case 2:
/* 122 */         this.rulerBonuses.ResearchPoints = GameValues.court.RULER_RESEARCH_MIN + Game.oR.nextInt((int)(GameValues.court.RULER_RESEARCH_RANDOM * 100.0F)) / 100.0F;
/*     */         break;
/*     */       case 3:
/* 125 */         this.rulerBonuses.GeneralCost = -GameValues.court.RULER_GENERAL_COST_MIN - Game.oR.nextInt((int)(GameValues.court.RULER_GENERAL_COST_RANDOM * 10000.0F)) / 10000.0F;
/*     */         break;
/*     */       case 4:
/* 128 */         this.rulerBonuses.ImproveRelationsModifier = GameValues.court.RULER_IMPROVE_RELATIONS_MIN + Game.oR.nextInt((int)(GameValues.court.RULER_IMPROVE_RELATIONS_RANDOM * 100.0F)) / 100.0F;
/*     */         break;
/*     */       case 5:
/* 131 */         this.rulerBonuses.LoanInterest = -GameValues.court.RULER_LOAN_INTEREST_MIN - Game.oR.nextInt((int)(GameValues.court.RULER_LOAN_INTEREST_RANDOM * 100.0F)) / 100.0F;
/*     */         break;
/*     */       default:
/* 134 */         this.rulerBonuses.MonthlyLegacy = GameValues.court.RULER_MONTHLY_LEGACY_MIN + Game.oR.nextInt((int)(GameValues.court.RULER_MONTHLY_LEGACY_RANDOM * 100.0F)) / 100.0F;
/*     */         break;
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 140 */     if (Game.oR.nextInt(100) < GameValues.court.RULER_THIRD_BONUS_CHANCE) {
/* 141 */       iRandom = Game.oR.nextInt(4);
/*     */       
/* 143 */       switch (iRandom) {
/*     */         case 0:
/* 145 */           this.rulerBonuses.UnitsAttack = GameValues.court.RULER_UNITS_ATTACK_MIN + Game.oR.nextInt(GameValues.court.RULER_UNITS_ATTACK_RANDOM);
/*     */           break;
/*     */         case 1:
/* 148 */           this.rulerBonuses.UnitsDefense = GameValues.court.RULER_UNITS_DEFENSE_MIN + Game.oR.nextInt(GameValues.court.RULER_UNITS_DEFENSE_RANDOM);
/*     */           break;
/*     */         case 2:
/* 151 */           this.rulerBonuses.GeneralAttack = GameValues.court.RULER_GENERALS_ATTACK_MIN + Game.oR.nextInt(GameValues.court.RULER_GENERALS_ATTACK_RANDOM);
/*     */           break;
/*     */         default:
/* 154 */           this.rulerBonuses.GeneralDefense = GameValues.court.RULER_GENERALS_DEFENSE_MIN + Game.oR.nextInt(GameValues.court.RULER_GENERALS_DEFENSE_RANDOM);
/*     */           break;
/*     */       } 
/*     */ 
/*     */     
/*     */     } 
/* 160 */     updateCivBonuses(iCivID, 1);
/*     */   }
/*     */   
/*     */   public final void updateCivBonuses(int iCivID, int mod) {
/* 164 */     Game.getCiv(iCivID).updateCivilizationBonuses_Temporary(this.rulerBonuses, mod);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\map\Ruler.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */