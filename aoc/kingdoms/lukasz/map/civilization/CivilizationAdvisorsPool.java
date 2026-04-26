/*     */ package aoc.kingdoms.lukasz.map.civilization;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization.Advisor.M_AdvisorRecruit;
/*     */ import aoc.kingdoms.lukasz.map.advisors.Advisor;
/*     */ import aoc.kingdoms.lukasz.map.advisors.AdvisorManager;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ public class CivilizationAdvisorsPool
/*     */ {
/*  15 */   public List<Advisor> lAdvisors = new ArrayList<>();
/*  16 */   public int generateYear = -55000;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int iAdvisorType;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public CivilizationAdvisorsPool(int iAdvisorType) {
/*  29 */     this.iAdvisorType = iAdvisorType;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void generateAdvisors(int iCivID, String sIMG) {
/*  35 */     for (int i = this.lAdvisors.size(); i < getPoolOfAdvisors(iCivID); i++) {
/*     */       int advIMG;
/*  37 */       if (this.iAdvisorType == 3) {
/*  38 */         advIMG = Game.advisorManager.getRandomGeneralImage(iCivID);
/*     */       } else {
/*     */         
/*  41 */         advIMG = Game.advisorManager.getRandomImage(iCivID, this.iAdvisorType);
/*     */       } 
/*     */       
/*  44 */       this.lAdvisors.add(new Advisor(Game.generalManager
/*  45 */             .getGeneralRandomName(iCivID) + " " + Game.generalManager.getGeneralRandomSurname(iCivID), advIMG, Game_Calendar.currentYear - GameValues.advisors.ADVISOR_YEARS_OLD_MIN - Game.oR
/*     */             
/*  47 */             .nextInt(Math.max(1, GameValues.advisors.ADVISOR_YEARS_OLD_RANDOM)), sIMG));
/*     */ 
/*     */ 
/*     */       
/*  51 */       int advID = this.lAdvisors.size() - 1;
/*     */ 
/*     */       
/*  54 */       this.lAdvisors.set(advID, buildAdvisorBonuses(this.lAdvisors.get(advID), this.iAdvisorType));
/*     */     } 
/*     */   }
/*     */   
/*     */   public static final Advisor generateAdvisor_Random(int iCivID, int iAdvisorType) {
/*     */     int advIMG;
/*  60 */     if (iAdvisorType == 3) {
/*  61 */       advIMG = Game.advisorManager.getRandomGeneralImage(iCivID);
/*     */     } else {
/*     */       
/*  64 */       advIMG = Game.advisorManager.getRandomImage(iCivID, iAdvisorType);
/*     */     } 
/*     */     
/*  67 */     return buildAdvisorBonuses(new Advisor(Game.generalManager
/*  68 */           .getGeneralRandomName(iCivID) + " " + Game.generalManager.getGeneralRandomSurname(iCivID), advIMG, Game_Calendar.currentYear - GameValues.advisors.ADVISOR_YEARS_OLD_MIN - Game.oR
/*     */           
/*  70 */           .nextInt(Math.max(1, GameValues.advisors.ADVISOR_YEARS_OLD_RANDOM)), null), iAdvisorType);
/*     */   }
/*     */ 
/*     */   
/*     */   public static final Advisor buildAdvisorBonuses(Advisor advisor, int iAdvisorType) {
/*  75 */     int random = 0;
/*     */     
/*  77 */     if (iAdvisorType == 0)
/*     */     
/*     */     { 
/*  80 */       random = (Game.oR.nextInt(5000) + Game.oR.nextInt(2750)) % 4;
/*  81 */       switch (random) {
/*     */         case 0:
/*  83 */           advisor.TaxEfficiency = GameValues.advisors.ADVISOR_TAX_EFFICIENCY_MIN + Game.oR.nextInt((int)(GameValues.advisors.ADVISOR_TAX_EFFICIENCY_RANDOM * 100.0F)) / 100.0F;
/*     */           break;
/*     */         case 1:
/*  86 */           advisor.ProvinceMaintenance = -(GameValues.advisors.ADVISOR_PROVINCE_MAINTENANCE_MIN + Game.oR.nextInt((int)(GameValues.advisors.ADVISOR_PROVINCE_MAINTENANCE_RANDOM * 100.0F)) / 100.0F);
/*     */           break;
/*     */         case 2:
/*  89 */           advisor.AdministrationBuildingsCost = -(GameValues.advisors.ADVISOR_CONSTRUCTION_GROUP_COST_MIN + Game.oR.nextInt((int)(GameValues.advisors.ADVISOR_CONSTRUCTION_GROUP_COST_RANDOM * 10000.0F)) / 10000.0F);
/*     */           break;
/*     */         case 3:
/*  92 */           advisor.IncreaseGrowthRateCost = -(GameValues.advisors.ADVISOR_INCREASE_GROWTH_RATE_COST_MIN + Game.oR.nextInt((int)(GameValues.advisors.ADVISOR_INCREASE_GROWTH_RATE_COST_RANDOM * 10000.0F)) / 10000.0F);
/*     */           break;
/*     */         default:
/*  95 */           advisor.GrowthRate = GameValues.advisors.ADVISOR_GROWTH_RATE_MIN + Game.oR.nextInt((int)(GameValues.advisors.ADVISOR_GROWTH_RATE_RANDOM * 100.0F)) / 100.0F;
/*     */           break;
/*     */       } 
/*     */       
/*  99 */       random = (Game.oR.nextInt(5000) + Game.oR.nextInt(2750)) % 3;
/* 100 */       switch (random)
/*     */       { case 0:
/* 102 */           advisor.ConstructionTime = -(GameValues.advisors.ADVISOR_CONSTRUCTION_TIME_MIN + Game.oR.nextInt((int)(GameValues.advisors.ADVISOR_CONSTRUCTION_TIME_RANDOM * 10000.0F)) / 10000.0F);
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
/* 225 */           return advisor;case 1: advisor.IncreaseManpowerCost = -(GameValues.advisors.ADVISOR_INCREASE_MANPOWER_COST_MIN + Game.oR.nextInt((int)(GameValues.advisors.ADVISOR_INCREASE_MANPOWER_COST_RANDOM * 100.0F)) / 100.0F); return advisor; }  advisor.RecruitmentTime = -(GameValues.advisors.ADVISOR_RECRUITMENT_TIME_MIN + Game.oR.nextInt((int)(GameValues.advisors.ADVISOR_RECRUITMENT_TIME_RANDOM * 100.0F)) / 100.0F); } else if (iAdvisorType == 1) { random = (Game.oR.nextInt(5000) + Game.oR.nextInt(3500)) % 100; if (random > 97) { advisor.ConstructionCost = -(GameValues.advisors.ADVISOR_CONSTRUCTION_COST_MIN + Game.oR.nextInt((int)(GameValues.advisors.ADVISOR_CONSTRUCTION_COST_RANDOM * 100.0F)) / 100.0F); } else { random = (Game.oR.nextInt(5000) + Game.oR.nextInt(2750)) % 5; switch (random) { case 0: advisor.EconomyBuildingsCost = -(GameValues.advisors.ADVISOR_CONSTRUCTION_GROUP_COST_MIN + Game.oR.nextInt((int)(GameValues.advisors.ADVISOR_CONSTRUCTION_GROUP_COST_RANDOM * 10000.0F)) / 10000.0F); break;case 1: advisor.InvestInEconomyCost = -(GameValues.advisors.ADVISOR_INVEST_COST_MIN + Game.oR.nextInt((int)(GameValues.advisors.ADVISOR_INVEST_COST_RANDOM * 10000.0F)) / 10000.0F); break;case 2: advisor.IncreaseTaxEfficiencyCost = -(GameValues.advisors.ADVISOR_INCREASE_TAX_EFFICIENCY_COST_MIN + Game.oR.nextInt((int)(GameValues.advisors.ADVISOR_INCREASE_TAX_EFFICIENCY_COST_RANDOM * 10000.0F)) / 10000.0F); break;case 3: advisor.DevelopInfrastructureCost = -(GameValues.advisors.ADVISOR_DEVELOP_INFRASTRUCTURE_COST_MIN + Game.oR.nextInt((int)(GameValues.advisors.ADVISOR_DEVELOP_INFRASTRUCTURE_COST_RANDOM * 10000.0F)) / 10000.0F); break;default: advisor.ProductionEfficiency = GameValues.advisors.ADVISOR_PRODUCTION_EFFICIENCY_MIN + Game.oR.nextInt((int)(GameValues.advisors.ADVISOR_PRODUCTION_EFFICIENCY_RANDOM * 100.0F)) / 100.0F; break; }  }  random = (Game.oR.nextInt(5000) + Game.oR.nextInt(2750)) % 4; switch (random) { case 0: advisor.LoanInterest = -(GameValues.advisors.ADVISOR_LOAN_INTEREST_MIN + Game.oR.nextInt((int)(GameValues.advisors.ADVISOR_LOAN_INTEREST_RANDOM * 100.0F)) / 100.0F); return advisor;case 1: advisor.CoreCost = -(GameValues.advisors.ADVISOR_CORE_COST_MIN + Game.oR.nextInt((int)(GameValues.advisors.ADVISOR_CORE_COST_RANDOM * 100.0F)) / 100.0F); return advisor;case 2: advisor.IncomeProduction = GameValues.advisors.ADVISOR_INCOME_PRODUCTION_MIN + Game.oR.nextInt((int)(GameValues.advisors.ADVISOR_INCOME_PRODUCTION_RANDOM * 100.0F)) / 100.0F; return advisor; }  advisor.ReligionCost = -(GameValues.advisors.ADVISOR_CONVERT_RELIGION_COST_MIN + Game.oR.nextInt((int)(GameValues.advisors.ADVISOR_CONVERT_RELIGION_COST_RANDOM * 100.0F)) / 100.0F); } else if (iAdvisorType == 2) { random = (Game.oR.nextInt(5000) + Game.oR.nextInt(2750)) % 3; switch (random) { case 0: advisor.Research = GameValues.advisors.ADVISOR_RESEARCH_MIN + Game.oR.nextInt((int)(GameValues.advisors.ADVISOR_RESEARCH_RANDOM * 100.0F)) / 100.0F; break;case 1: advisor.MonthlyLegacy = GameValues.advisors.ADVISOR_LEGACY_MIN + Game.oR.nextInt((int)(GameValues.advisors.ADVISOR_LEGACY_RANDOM * 100.0F)) / 100.0F; break;default: advisor.Research = GameValues.advisors.ADVISOR_RESEARCH_MIN + Game.oR.nextInt((int)(GameValues.advisors.ADVISOR_RESEARCH_RANDOM2 * 100.0F)) / 100.0F; break; }  random = (Game.oR.nextInt(5000) + Game.oR.nextInt(2750)) % 4; switch (random) { case 0: advisor.UnitsAttack = (int)(GameValues.advisors.ADVISOR_UNITS_ATTACK_MIN + ((GameValues.advisors.ADVISOR_UNITS_ATTACK_RANDOM > 0.0F) ? (Game.oR.nextInt((int)GameValues.advisors.ADVISOR_UNITS_ATTACK_RANDOM * 100) / 100.0F) : 0.0F)); return advisor;case 1: advisor.UnitsDefense = (int)(GameValues.advisors.ADVISOR_UNITS_DEFENSE_MIN + ((GameValues.advisors.ADVISOR_UNITS_DEFENSE_RANDOM > 0.0F) ? (Game.oR.nextInt((int)GameValues.advisors.ADVISOR_UNITS_DEFENSE_RANDOM * 100) / 100.0F) : 0.0F)); return advisor;case 2: advisor.RegimentsLimit = (int)(GameValues.advisors.ADVISOR_REGIMENTS_LIMIT_MIN + ((GameValues.advisors.ADVISOR_REGIMENTS_LIMIT_RANDOM > 0.0F) ? (Game.oR.nextInt((int)GameValues.advisors.ADVISOR_REGIMENTS_LIMIT_RANDOM * 100) / 100.0F) : 0.0F)); return advisor; }  advisor.ImproveRelationsModifier = GameValues.advisors.ADVISOR_IMPROVE_RELATIONS_MIN + Game.oR.nextInt((int)(GameValues.advisors.ADVISOR_IMPROVE_RELATIONS_RANDOM * 100.0F)) / 100.0F; } else { random = (Game.oR.nextInt(5000) + Game.oR.nextInt(2750)) % 5; switch (random) { case 0: advisor.GeneralAttack = (int)(GameValues.advisors.ADVISOR_GENERAL_ATTACK_MIN + ((GameValues.advisors.ADVISOR_GENERAL_ATTACK_RANDOM > 0.0F) ? (Game.oR.nextInt((int)GameValues.advisors.ADVISOR_GENERAL_ATTACK_RANDOM * 100) / 100.0F) : 0.0F)); break;case 1: advisor.GeneralDefense = (int)(GameValues.advisors.ADVISOR_GENERAL_DEFENSE_MIN + ((GameValues.advisors.ADVISOR_GENERAL_DEFENSE_RANDOM > 0.0F) ? (Game.oR.nextInt((int)GameValues.advisors.ADVISOR_GENERAL_DEFENSE_RANDOM * 100) / 100.0F) : 0.0F)); break;case 2: advisor.RecruitArmyCost = -(GameValues.advisors.ADVISOR_RECRUIT_ARMY_COST_MIN + Game.oR.nextInt((int)(GameValues.advisors.ADVISOR_RECRUIT_ARMY_COST_RANDOM * 100.0F)) / 100.0F); break;case 3: advisor.MilitaryBuildingsCost = -(GameValues.advisors.ADVISOR_CONSTRUCTION_GROUP_COST_MIN + Game.oR.nextInt((int)(GameValues.advisors.ADVISOR_CONSTRUCTION_GROUP_COST_RANDOM * 10000.0F)) / 10000.0F); break;default: advisor.ArmyMaintenance = -(GameValues.advisors.ADVISOR_ARMY_MAINTENANCE_MIN + Game.oR.nextInt((int)(GameValues.advisors.ADVISOR_ARMY_MAINTENANCE_RANDOM * 100.0F)) / 100.0F); break; }  random = (Game.oR.nextInt(5000) + Game.oR.nextInt(2750)) % 3; switch (random) { case 0: advisor.MaxManpower = GameValues.advisors.ADVISOR_MAX_MANPOWER_MIN + Game.oR.nextInt((int)(GameValues.advisors.ADVISOR_MAX_MANPOWER_RANDOM + 1.0F)); return advisor;case 1: advisor.ArmyMovementSpeed = GameValues.advisors.ADVISOR_ARMY_MOVEMENT_SPEED_MIN + Game.oR.nextInt((int)(GameValues.advisors.ADVISOR_ARMY_MOVEMENT_SPEED_RANDOM * 100.0F)) / 100.0F; return advisor; }  advisor.SiegeEffectiveness = GameValues.advisors.ADVISOR_SIEGE_EFFECTIVENESS_MIN + Game.oR.nextInt((int)(GameValues.advisors.ADVISOR_SIEGE_EFFECTIVENESS_RANDOM * 10000.0F)) / 10000.0F; }  return advisor;
/*     */   }
/*     */   
/*     */   public final void updatePoolOfAdvisors(int iCivID) {
/* 229 */     if (this.lAdvisors.size() == 0) {
/* 230 */       generateAdvisors(iCivID, null);
/* 231 */       this.generateYear = Game_Calendar.currentYear;
/*     */     
/*     */     }
/* 234 */     else if (this.generateYear + GameValues.advisors.RECRUIT_ADVISOR_REGENERATE_YEARS <= Game_Calendar.currentYear) {
/* 235 */       this.lAdvisors.clear();
/*     */       
/* 237 */       generateAdvisors(iCivID, null);
/* 238 */       this.generateYear = Game_Calendar.currentYear;
/*     */     }
/* 240 */     else if (this.lAdvisors.size() < getPoolOfAdvisors(iCivID)) {
/* 241 */       generateAdvisors(iCivID, null);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public static void recruitAdvisor_Multi(int iCivID) {
/* 247 */     (Game.getCiv(iCivID)).fGold -= AdvisorManager.getRecruitGoldCost(iCivID);
/* 248 */     (Game.getCiv(iCivID)).fLegacy -= AdvisorManager.getRecruitCostLegacy(iCivID);
/*     */     
/* 250 */     (Game.getCiv(iCivID)).eventsData3.addRecruitedAdvisors(1);
/*     */     
/* 252 */     if (iCivID == Game.player.iCivID) {
/* 253 */       Game.stats.civStats.ra++;
/*     */     }
/*     */   }
/*     */   
/*     */   public final boolean recruitAdvisorID(int iCivID, int id) {
/* 258 */     if (id < this.lAdvisors.size()) {
/* 259 */       if ((Game.getCiv(iCivID)).fGold < AdvisorManager.getRecruitGoldCost(iCivID)) {
/* 260 */         return false;
/*     */       }
/*     */       
/* 263 */       if ((Game.getCiv(iCivID)).fLegacy < AdvisorManager.getRecruitCostLegacy(iCivID)) {
/* 264 */         return false;
/*     */       }
/*     */       
/* 267 */       (Game.getCiv(iCivID)).fGold -= AdvisorManager.getRecruitGoldCost(iCivID);
/* 268 */       (Game.getCiv(iCivID)).fLegacy -= AdvisorManager.getRecruitCostLegacy(iCivID);
/*     */       
/* 270 */       (Game.getCiv(iCivID)).eventsData3.addRecruitedAdvisors(1);
/*     */       
/* 272 */       if (iCivID == Game.player.iCivID) {
/* 273 */         Game.stats.civStats.ra++;
/*     */       }
/*     */       
/* 276 */       switch (this.iAdvisorType)
/*     */       { case 0:
/* 278 */           if ((Game.getCiv(iCivID)).advisorAdministration.sName != null) {
/* 279 */             AdvisorManager.updateCivBonuses((Game.getCiv(iCivID)).advisorAdministration, iCivID, -1);
/*     */           }
/* 281 */           (Game.getCiv(iCivID)).advisorAdministration = this.lAdvisors.get(id);
/* 282 */           AdvisorManager.updateCivBonuses((Game.getCiv(iCivID)).advisorAdministration, iCivID, 1);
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
/* 314 */           M_AdvisorRecruit.serializeData(iCivID, this.iAdvisorType, this.lAdvisors.get(id));
/*     */           
/* 316 */           this.lAdvisors.remove(id);
/* 317 */           generateAdvisors(iCivID, null);
/*     */           
/* 319 */           return true;case 1: if ((Game.getCiv(iCivID)).advisorEconomy.sName != null) AdvisorManager.updateCivBonuses((Game.getCiv(iCivID)).advisorEconomy, iCivID, -1);  (Game.getCiv(iCivID)).advisorEconomy = this.lAdvisors.get(id); AdvisorManager.updateCivBonuses((Game.getCiv(iCivID)).advisorEconomy, iCivID, 1); M_AdvisorRecruit.serializeData(iCivID, this.iAdvisorType, this.lAdvisors.get(id)); this.lAdvisors.remove(id); generateAdvisors(iCivID, null); return true;case 2: if ((Game.getCiv(iCivID)).advisorTechnology.sName != null) AdvisorManager.updateCivBonuses((Game.getCiv(iCivID)).advisorTechnology, iCivID, -1);  (Game.getCiv(iCivID)).advisorTechnology = this.lAdvisors.get(id); AdvisorManager.updateCivBonuses((Game.getCiv(iCivID)).advisorTechnology, iCivID, 1); M_AdvisorRecruit.serializeData(iCivID, this.iAdvisorType, this.lAdvisors.get(id)); this.lAdvisors.remove(id); generateAdvisors(iCivID, null); return true; }  if ((Game.getCiv(iCivID)).advisorMilitary.sName != null) AdvisorManager.updateCivBonuses((Game.getCiv(iCivID)).advisorMilitary, iCivID, -1);  (Game.getCiv(iCivID)).advisorMilitary = this.lAdvisors.get(id); AdvisorManager.updateCivBonuses((Game.getCiv(iCivID)).advisorMilitary, iCivID, 1); M_AdvisorRecruit.serializeData(iCivID, this.iAdvisorType, this.lAdvisors.get(id)); this.lAdvisors.remove(id); generateAdvisors(iCivID, null); return true;
/*     */     } 
/*     */     
/* 322 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public int getPoolOfAdvisors(int iCivID) {
/* 328 */     return GameValues.advisors.RECRUIT_ADVISOR_DEFAULT_POOL + (Game.getCiv(iCivID)).civBonuses.AdvisorPoolSize;
/*     */   }
/*     */   
/*     */   public void clearData() {
/* 332 */     this.lAdvisors.clear();
/* 333 */     this.generateYear = -55000;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\map\civilization\CivilizationAdvisorsPool.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */