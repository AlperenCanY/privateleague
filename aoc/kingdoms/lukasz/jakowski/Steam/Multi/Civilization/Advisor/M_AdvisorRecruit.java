/*     */ package aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization.Advisor;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_Helper;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_MessageType;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_ReadPacket;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.SteamMultiManager;
/*     */ import aoc.kingdoms.lukasz.map.advisors.Advisor;
/*     */ import aoc.kingdoms.lukasz.map.advisors.AdvisorManager;
/*     */ import aoc.kingdoms.lukasz.map.civilization.CivilizationAdvisorsPool;
/*     */ import java.nio.ByteBuffer;
/*     */ 
/*     */ 
/*     */ public class M_AdvisorRecruit
/*     */ {
/*     */   public static void serializeData(int civID, int advisorType, Advisor advisor) {
/*     */     try {
/*  19 */       ByteBuffer buffer = ByteBuffer.allocateDirect(M_ReadPacket.BUFFER_SIZE);
/*     */       
/*  21 */       buffer.putInt(M_MessageType.ADVISOR_RECRUIT.ordinal());
/*     */       
/*  23 */       buffer.putInt(civID);
/*  24 */       buffer.putInt(advisorType);
/*     */       
/*  26 */       M_Helper.writeStringToBuffer(buffer, advisor.sName);
/*     */       
/*  28 */       buffer.putInt(advisor.iYearOfBirth);
/*  29 */       buffer.putInt(advisor.iMonthOfBirth);
/*  30 */       buffer.putInt(advisor.iDayOfBirth);
/*     */       
/*  32 */       M_Helper.writeStringToBuffer(buffer, advisor.sIMG);
/*     */       
/*  34 */       buffer.putInt(advisor.imageID);
/*  35 */       buffer.putInt(advisor.iLevel);
/*     */       
/*  37 */       int startPos = buffer.position();
/*  38 */       buffer.putInt(0);
/*  39 */       int fieldCount = 0;
/*     */       
/*  41 */       if (advisor.TaxEfficiency != 0.0F) {
/*  42 */         buffer.putInt(M_Advisor_List.TaxEfficiency.getId());
/*  43 */         buffer.putFloat(advisor.TaxEfficiency);
/*  44 */         fieldCount++;
/*     */       } 
/*     */       
/*  47 */       if (advisor.ProvinceMaintenance != 0.0F) {
/*  48 */         buffer.putInt(M_Advisor_List.ProvinceMaintenance.getId());
/*  49 */         buffer.putFloat(advisor.ProvinceMaintenance);
/*  50 */         fieldCount++;
/*     */       } 
/*     */       
/*  53 */       if (advisor.GrowthRate != 0.0F) {
/*  54 */         buffer.putInt(M_Advisor_List.GrowthRate.getId());
/*  55 */         buffer.putFloat(advisor.GrowthRate);
/*  56 */         fieldCount++;
/*     */       } 
/*     */       
/*  59 */       if (advisor.ProductionEfficiency != 0.0F) {
/*  60 */         buffer.putInt(M_Advisor_List.ProductionEfficiency.getId());
/*  61 */         buffer.putFloat(advisor.ProductionEfficiency);
/*  62 */         fieldCount++;
/*     */       } 
/*     */       
/*  65 */       if (advisor.IncomeProduction != 0.0F) {
/*  66 */         buffer.putInt(M_Advisor_List.IncomeProduction.getId());
/*  67 */         buffer.putFloat(advisor.IncomeProduction);
/*  68 */         fieldCount++;
/*     */       } 
/*     */       
/*  71 */       if (advisor.MonthlyLegacy != 0.0F) {
/*  72 */         buffer.putInt(M_Advisor_List.MonthlyLegacy.getId());
/*  73 */         buffer.putFloat(advisor.MonthlyLegacy);
/*  74 */         fieldCount++;
/*     */       } 
/*     */       
/*  77 */       if (advisor.MaxManpower != 0.0F) {
/*  78 */         buffer.putInt(M_Advisor_List.MaxManpower.getId());
/*  79 */         buffer.putFloat(advisor.MaxManpower);
/*  80 */         fieldCount++;
/*     */       } 
/*     */       
/*  83 */       if (advisor.ArmyMaintenance != 0.0F) {
/*  84 */         buffer.putInt(M_Advisor_List.ArmyMaintenance.getId());
/*  85 */         buffer.putFloat(advisor.ArmyMaintenance);
/*  86 */         fieldCount++;
/*     */       } 
/*     */       
/*  89 */       if (advisor.RecruitmentTime != 0.0F) {
/*  90 */         buffer.putInt(M_Advisor_List.RecruitmentTime.getId());
/*  91 */         buffer.putFloat(advisor.RecruitmentTime);
/*  92 */         fieldCount++;
/*     */       } 
/*     */       
/*  95 */       if (advisor.RecruitArmyCost != 0.0F) {
/*  96 */         buffer.putInt(M_Advisor_List.RecruitArmyCost.getId());
/*  97 */         buffer.putFloat(advisor.RecruitArmyCost);
/*  98 */         fieldCount++;
/*     */       } 
/*     */       
/* 101 */       if (advisor.Research != 0.0F) {
/* 102 */         buffer.putInt(M_Advisor_List.Research.getId());
/* 103 */         buffer.putFloat(advisor.Research);
/* 104 */         fieldCount++;
/*     */       } 
/*     */       
/* 107 */       if (advisor.ConstructionCost != 0.0F) {
/* 108 */         buffer.putInt(M_Advisor_List.ConstructionCost.getId());
/* 109 */         buffer.putFloat(advisor.ConstructionCost);
/* 110 */         fieldCount++;
/*     */       } 
/*     */       
/* 113 */       if (advisor.AdministrationBuildingsCost != 0.0F) {
/* 114 */         buffer.putInt(M_Advisor_List.AdministrationBuildingsCost.getId());
/* 115 */         buffer.putFloat(advisor.AdministrationBuildingsCost);
/* 116 */         fieldCount++;
/*     */       } 
/*     */       
/* 119 */       if (advisor.MilitaryBuildingsCost != 0.0F) {
/* 120 */         buffer.putInt(M_Advisor_List.MilitaryBuildingsCost.getId());
/* 121 */         buffer.putFloat(advisor.MilitaryBuildingsCost);
/* 122 */         fieldCount++;
/*     */       } 
/*     */       
/* 125 */       if (advisor.EconomyBuildingsCost != 0.0F) {
/* 126 */         buffer.putInt(M_Advisor_List.EconomyBuildingsCost.getId());
/* 127 */         buffer.putFloat(advisor.EconomyBuildingsCost);
/* 128 */         fieldCount++;
/*     */       } 
/*     */       
/* 131 */       if (advisor.ConstructionTime != 0.0F) {
/* 132 */         buffer.putInt(M_Advisor_List.ConstructionTime.getId());
/* 133 */         buffer.putFloat(advisor.ConstructionTime);
/* 134 */         fieldCount++;
/*     */       } 
/*     */       
/* 137 */       if (advisor.InvestInEconomyCost != 0.0F) {
/* 138 */         buffer.putInt(M_Advisor_List.InvestInEconomyCost.getId());
/* 139 */         buffer.putFloat(advisor.InvestInEconomyCost);
/* 140 */         fieldCount++;
/*     */       } 
/*     */       
/* 143 */       if (advisor.IncreaseManpowerCost != 0.0F) {
/* 144 */         buffer.putInt(M_Advisor_List.IncreaseManpowerCost.getId());
/* 145 */         buffer.putFloat(advisor.IncreaseManpowerCost);
/* 146 */         fieldCount++;
/*     */       } 
/*     */       
/* 149 */       if (advisor.IncreaseTaxEfficiencyCost != 0.0F) {
/* 150 */         buffer.putInt(M_Advisor_List.IncreaseTaxEfficiencyCost.getId());
/* 151 */         buffer.putFloat(advisor.IncreaseTaxEfficiencyCost);
/* 152 */         fieldCount++;
/*     */       } 
/*     */       
/* 155 */       if (advisor.IncreaseGrowthRateCost != 0.0F) {
/* 156 */         buffer.putInt(M_Advisor_List.IncreaseGrowthRateCost.getId());
/* 157 */         buffer.putFloat(advisor.IncreaseGrowthRateCost);
/* 158 */         fieldCount++;
/*     */       } 
/*     */       
/* 161 */       if (advisor.DevelopInfrastructureCost != 0.0F) {
/* 162 */         buffer.putInt(M_Advisor_List.DevelopInfrastructureCost.getId());
/* 163 */         buffer.putFloat(advisor.DevelopInfrastructureCost);
/* 164 */         fieldCount++;
/*     */       } 
/*     */       
/* 167 */       if (advisor.GeneralAttack != 0.0F) {
/* 168 */         buffer.putInt(M_Advisor_List.GeneralAttack.getId());
/* 169 */         buffer.putFloat(advisor.GeneralAttack);
/* 170 */         fieldCount++;
/*     */       } 
/*     */       
/* 173 */       if (advisor.GeneralDefense != 0.0F) {
/* 174 */         buffer.putInt(M_Advisor_List.GeneralDefense.getId());
/* 175 */         buffer.putFloat(advisor.GeneralDefense);
/* 176 */         fieldCount++;
/*     */       } 
/*     */       
/* 179 */       if (advisor.UnitsAttack != 0.0F) {
/* 180 */         buffer.putInt(M_Advisor_List.UnitsAttack.getId());
/* 181 */         buffer.putFloat(advisor.UnitsAttack);
/* 182 */         fieldCount++;
/*     */       } 
/*     */       
/* 185 */       if (advisor.UnitsDefense != 0.0F) {
/* 186 */         buffer.putInt(M_Advisor_List.UnitsDefense.getId());
/* 187 */         buffer.putFloat(advisor.UnitsDefense);
/* 188 */         fieldCount++;
/*     */       } 
/*     */       
/* 191 */       if (advisor.MaxMorale != 0.0F) {
/* 192 */         buffer.putInt(M_Advisor_List.MaxMorale.getId());
/* 193 */         buffer.putFloat(advisor.MaxMorale);
/* 194 */         fieldCount++;
/*     */       } 
/*     */       
/* 197 */       if (advisor.ArmyMovementSpeed != 0.0F) {
/* 198 */         buffer.putInt(M_Advisor_List.ArmyMovementSpeed.getId());
/* 199 */         buffer.putFloat(advisor.ArmyMovementSpeed);
/* 200 */         fieldCount++;
/*     */       } 
/*     */       
/* 203 */       if (advisor.SiegeEffectiveness != 0.0F) {
/* 204 */         buffer.putInt(M_Advisor_List.SiegeEffectiveness.getId());
/* 205 */         buffer.putFloat(advisor.SiegeEffectiveness);
/* 206 */         fieldCount++;
/*     */       } 
/*     */       
/* 209 */       if (advisor.ImproveRelationsModifier != 0.0F) {
/* 210 */         buffer.putInt(M_Advisor_List.ImproveRelationsModifier.getId());
/* 211 */         buffer.putFloat(advisor.ImproveRelationsModifier);
/* 212 */         fieldCount++;
/*     */       } 
/*     */       
/* 215 */       if (advisor.LoanInterest != 0.0F) {
/* 216 */         buffer.putInt(M_Advisor_List.LoanInterest.getId());
/* 217 */         buffer.putFloat(advisor.LoanInterest);
/* 218 */         fieldCount++;
/*     */       } 
/*     */       
/* 221 */       if (advisor.CoreCost != 0.0F) {
/* 222 */         buffer.putInt(M_Advisor_List.CoreCost.getId());
/* 223 */         buffer.putFloat(advisor.CoreCost);
/* 224 */         fieldCount++;
/*     */       } 
/*     */       
/* 227 */       if (advisor.ReligionCost != 0.0F) {
/* 228 */         buffer.putInt(M_Advisor_List.ReligionCost.getId());
/* 229 */         buffer.putFloat(advisor.ReligionCost);
/* 230 */         fieldCount++;
/*     */       } 
/*     */       
/* 233 */       if (advisor.RegimentsLimit != 0.0F) {
/* 234 */         buffer.putInt(M_Advisor_List.RegimentsLimit.getId());
/* 235 */         buffer.putInt(advisor.RegimentsLimit);
/* 236 */         fieldCount++;
/*     */       } 
/*     */       
/* 239 */       int endPos = buffer.position();
/* 240 */       buffer.position(startPos);
/* 241 */       buffer.putInt(fieldCount);
/* 242 */       buffer.position(endPos);
/*     */       
/* 244 */       buffer.flip();
/* 245 */       SteamMultiManager.sendDataToPlayers(buffer);
/* 246 */     } catch (Exception ex) {
/* 247 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static void readAdvisorData(ByteBuffer buffer) {
/*     */     try {
/* 255 */       Advisor advisor = new Advisor();
/*     */       
/* 257 */       int civID = buffer.getInt();
/* 258 */       int advisorType = buffer.getInt();
/*     */       
/* 260 */       advisor.sName = M_Helper.readStringFromBuffer(buffer);
/*     */       
/* 262 */       advisor.iYearOfBirth = buffer.getInt();
/* 263 */       advisor.iMonthOfBirth = buffer.getInt();
/* 264 */       advisor.iDayOfBirth = buffer.getInt();
/*     */       
/* 266 */       advisor.sIMG = M_Helper.readStringFromBuffer(buffer);
/*     */       
/* 268 */       advisor.imageID = buffer.getInt();
/* 269 */       advisor.iLevel = buffer.getInt();
/*     */       
/* 271 */       int fieldCount = buffer.getInt();
/*     */       
/* 273 */       for (int i = 0; i < fieldCount; i++) {
/* 274 */         int fieldId = buffer.getInt();
/* 275 */         M_Advisor_List field = M_Advisor_List.fromId(fieldId);
/*     */         
/* 277 */         switch (field) {
/*     */           case TaxEfficiency:
/* 279 */             advisor.TaxEfficiency = buffer.getFloat();
/*     */             break;
/*     */           case ProvinceMaintenance:
/* 282 */             advisor.ProvinceMaintenance = buffer.getFloat();
/*     */             break;
/*     */           case GrowthRate:
/* 285 */             advisor.GrowthRate = buffer.getFloat();
/*     */             break;
/*     */           case ProductionEfficiency:
/* 288 */             advisor.ProductionEfficiency = buffer.getFloat();
/*     */             break;
/*     */           case IncomeProduction:
/* 291 */             advisor.IncomeProduction = buffer.getFloat();
/*     */             break;
/*     */           case MonthlyLegacy:
/* 294 */             advisor.MonthlyLegacy = buffer.getFloat();
/*     */             break;
/*     */           case MaxManpower:
/* 297 */             advisor.MaxManpower = buffer.getFloat();
/*     */             break;
/*     */           case ArmyMaintenance:
/* 300 */             advisor.ArmyMaintenance = buffer.getFloat();
/*     */             break;
/*     */           case RecruitmentTime:
/* 303 */             advisor.RecruitmentTime = buffer.getFloat();
/*     */             break;
/*     */           case RecruitArmyCost:
/* 306 */             advisor.RecruitArmyCost = buffer.getFloat();
/*     */             break;
/*     */           case Research:
/* 309 */             advisor.Research = buffer.getFloat();
/*     */             break;
/*     */           case ConstructionCost:
/* 312 */             advisor.ConstructionCost = buffer.getFloat();
/*     */             break;
/*     */           case AdministrationBuildingsCost:
/* 315 */             advisor.AdministrationBuildingsCost = buffer.getFloat();
/*     */             break;
/*     */           case MilitaryBuildingsCost:
/* 318 */             advisor.MilitaryBuildingsCost = buffer.getFloat();
/*     */             break;
/*     */           case EconomyBuildingsCost:
/* 321 */             advisor.EconomyBuildingsCost = buffer.getFloat();
/*     */             break;
/*     */           case ConstructionTime:
/* 324 */             advisor.ConstructionTime = buffer.getFloat();
/*     */             break;
/*     */           
/*     */           case InvestInEconomyCost:
/* 328 */             advisor.InvestInEconomyCost = buffer.getFloat();
/*     */             break;
/*     */           case IncreaseManpowerCost:
/* 331 */             advisor.IncreaseManpowerCost = buffer.getFloat();
/*     */             break;
/*     */           case IncreaseTaxEfficiencyCost:
/* 334 */             advisor.IncreaseTaxEfficiencyCost = buffer.getFloat();
/*     */             break;
/*     */           case IncreaseGrowthRateCost:
/* 337 */             advisor.IncreaseGrowthRateCost = buffer.getFloat();
/*     */             break;
/*     */           case DevelopInfrastructureCost:
/* 340 */             advisor.DevelopInfrastructureCost = buffer.getFloat();
/*     */             break;
/*     */           case GeneralAttack:
/* 343 */             advisor.GeneralAttack = buffer.getFloat();
/*     */             break;
/*     */           case GeneralDefense:
/* 346 */             advisor.GeneralDefense = buffer.getFloat();
/*     */             break;
/*     */           case UnitsAttack:
/* 349 */             advisor.UnitsAttack = buffer.getFloat();
/*     */             break;
/*     */           case UnitsDefense:
/* 352 */             advisor.UnitsDefense = buffer.getFloat();
/*     */             break;
/*     */           case MaxMorale:
/* 355 */             advisor.MaxMorale = buffer.getFloat();
/*     */             break;
/*     */           case ArmyMovementSpeed:
/* 358 */             advisor.ArmyMovementSpeed = buffer.getFloat();
/*     */             break;
/*     */           
/*     */           case SiegeEffectiveness:
/* 362 */             advisor.SiegeEffectiveness = buffer.getFloat();
/*     */             break;
/*     */           
/*     */           case ImproveRelationsModifier:
/* 366 */             advisor.ImproveRelationsModifier = buffer.getFloat();
/*     */             break;
/*     */           case LoanInterest:
/* 369 */             advisor.LoanInterest = buffer.getFloat();
/*     */             break;
/*     */           
/*     */           case CoreCost:
/* 373 */             advisor.CoreCost = buffer.getFloat();
/*     */             break;
/*     */           case ReligionCost:
/* 376 */             advisor.ReligionCost = buffer.getFloat();
/*     */             break;
/*     */           
/*     */           case RegimentsLimit:
/* 380 */             advisor.RegimentsLimit = buffer.getInt();
/*     */             break;
/*     */         } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*     */       } 
/* 390 */       switch (advisorType) {
/*     */         case 0:
/* 392 */           AdvisorManager.updateCivBonuses((Game.getCiv(civID)).advisorAdministration, civID, -1);
/* 393 */           (Game.getCiv(civID)).advisorAdministration = advisor;
/* 394 */           AdvisorManager.updateCivBonuses((Game.getCiv(civID)).advisorAdministration, civID, 1);
/*     */           break;
/*     */         
/*     */         case 1:
/* 398 */           AdvisorManager.updateCivBonuses((Game.getCiv(civID)).advisorEconomy, civID, -1);
/* 399 */           (Game.getCiv(civID)).advisorEconomy = advisor;
/* 400 */           AdvisorManager.updateCivBonuses((Game.getCiv(civID)).advisorEconomy, civID, 1);
/*     */           break;
/*     */         
/*     */         case 2:
/* 404 */           AdvisorManager.updateCivBonuses((Game.getCiv(civID)).advisorTechnology, civID, -1);
/* 405 */           (Game.getCiv(civID)).advisorTechnology = advisor;
/* 406 */           AdvisorManager.updateCivBonuses((Game.getCiv(civID)).advisorTechnology, civID, 1);
/*     */           break;
/*     */         
/*     */         case 3:
/* 410 */           AdvisorManager.updateCivBonuses((Game.getCiv(civID)).advisorMilitary, civID, -1);
/* 411 */           (Game.getCiv(civID)).advisorMilitary = advisor;
/* 412 */           AdvisorManager.updateCivBonuses((Game.getCiv(civID)).advisorMilitary, civID, 1);
/*     */           break;
/*     */       } 
/*     */ 
/*     */       
/* 417 */       CivilizationAdvisorsPool.recruitAdvisor_Multi(civID);
/* 418 */     } catch (Exception ex) {
/* 419 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\Steam\Multi\Civilization\Advisor\M_AdvisorRecruit.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */