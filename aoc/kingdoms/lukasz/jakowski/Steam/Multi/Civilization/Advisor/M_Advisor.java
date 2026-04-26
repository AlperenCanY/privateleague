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
/*     */ import java.nio.ByteBuffer;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Collections;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ public class M_Advisor
/*     */ {
/*     */   public static class AdvisorsUpdate
/*     */   {
/*     */     public int civID;
/*     */     public int advisorTypeID;
/*     */     public Advisor advisor;
/*     */     
/*     */     public AdvisorsUpdate(int civID, int advisorTypeID, Advisor advisor) {
/*  26 */       this.civID = civID;
/*  27 */       this.advisorTypeID = advisorTypeID;
/*  28 */       this.advisor = advisor;
/*     */     }
/*     */   }
/*     */   
/*  32 */   public static List<AdvisorsUpdate> advisorsUpdates = Collections.synchronizedList(new ArrayList<>());
/*     */   
/*     */   public static void serializeAdvisors_All() {
/*     */     try {
/*  36 */       if (!advisorsUpdates.isEmpty()) {
/*  37 */         ByteBuffer buffer = ByteBuffer.allocateDirect(M_ReadPacket.BUFFER_SIZE_LARGE);
/*     */         
/*  39 */         buffer.putInt(M_MessageType.ADVISOR_RECRUIT_LARGE.ordinal());
/*     */         
/*  41 */         int advisorsCount = 0;
/*     */         
/*  43 */         for (int i = advisorsUpdates.size() - 1; i >= 0; i--) {
/*  44 */           ByteBuffer advisorBuffer = serializeAdvisor(((AdvisorsUpdate)advisorsUpdates.get(i)).civID, ((AdvisorsUpdate)advisorsUpdates.get(i)).advisorTypeID, ((AdvisorsUpdate)advisorsUpdates.get(i)).advisor);
/*     */           
/*  46 */           if (advisorBuffer != null) {
/*     */ 
/*     */ 
/*     */             
/*  50 */             if (buffer.position() + advisorBuffer.limit() >= buffer.capacity()) {
/*     */               
/*  52 */               buffer.flip();
/*  53 */               SteamMultiManager.sendDataToPlayers_Large(buffer);
/*     */ 
/*     */               
/*  56 */               advisorsCount = 0;
/*  57 */               buffer.clear();
/*  58 */               buffer.putInt(M_MessageType.ADVISOR_RECRUIT_LARGE.ordinal());
/*     */             } 
/*     */             
/*  61 */             buffer.put(advisorBuffer);
/*  62 */             advisorsCount++;
/*     */             
/*  64 */             advisorsUpdates.remove(i);
/*     */           } 
/*     */         } 
/*  67 */         if (advisorsCount > 0 && buffer.position() > 0) {
/*  68 */           buffer.flip();
/*  69 */           SteamMultiManager.sendDataToPlayers_Large(buffer);
/*     */         } 
/*     */       } 
/*  72 */     } catch (Exception ex) {
/*  73 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void serializeAdvisors_Synchronize() {
/*  81 */     ByteBuffer buffer = ByteBuffer.allocateDirect(M_ReadPacket.BUFFER_SIZE_LARGE);
/*     */ 
/*     */     
/*  84 */     buffer.putInt(M_MessageType.ADVISOR_LARGE.ordinal());
/*     */     
/*  86 */     int added = 0;
/*     */     
/*  88 */     for (int i = 1; i < Game.getCivsSize(); i++) {
/*  89 */       for (int j = 0; j < 4; j++) {
/*  90 */         ByteBuffer rulerBuffer = serializeAdvisor(i, j, AdvisorManager.getAdvisor(i, j));
/*     */         
/*  92 */         if (rulerBuffer != null) {
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*  97 */           if (buffer.position() + rulerBuffer.limit() >= buffer.capacity()) {
/*     */             
/*  99 */             buffer.flip();
/* 100 */             SteamMultiManager.sendDataToPlayers_Large(buffer);
/*     */ 
/*     */             
/* 103 */             added = 0;
/* 104 */             buffer.clear();
/* 105 */             buffer.putInt(M_MessageType.ADVISOR_LARGE.ordinal());
/*     */           } 
/*     */           
/* 108 */           buffer.put(rulerBuffer);
/* 109 */           added++;
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/* 114 */     if (added > 0 && buffer.position() > 0) {
/* 115 */       buffer.flip();
/* 116 */       SteamMultiManager.sendDataToPlayers_Large(buffer);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static ByteBuffer serializeAdvisor(int civID, int advisorType, Advisor advisor) {
/* 121 */     ByteBuffer buffer = ByteBuffer.allocateDirect(M_ReadPacket.BUFFER_SIZE);
/*     */     
/*     */     try {
/* 124 */       buffer.putInt(civID);
/* 125 */       buffer.putInt(advisorType);
/*     */       
/* 127 */       M_Helper.writeStringToBuffer(buffer, advisor.sName);
/*     */       
/* 129 */       buffer.putInt(advisor.iYearOfBirth);
/* 130 */       buffer.putInt(advisor.iMonthOfBirth);
/* 131 */       buffer.putInt(advisor.iDayOfBirth);
/*     */       
/* 133 */       M_Helper.writeStringToBuffer(buffer, advisor.sIMG);
/*     */       
/* 135 */       buffer.putInt(advisor.imageID);
/* 136 */       buffer.putInt(advisor.iLevel);
/*     */       
/* 138 */       int startPos = buffer.position();
/* 139 */       buffer.putInt(0);
/* 140 */       int fieldCount = 0;
/*     */       
/* 142 */       if (advisor.TaxEfficiency != 0.0F) {
/* 143 */         buffer.putInt(M_Advisor_List.TaxEfficiency.getId());
/* 144 */         buffer.putFloat(advisor.TaxEfficiency);
/* 145 */         fieldCount++;
/*     */       } 
/*     */       
/* 148 */       if (advisor.ProvinceMaintenance != 0.0F) {
/* 149 */         buffer.putInt(M_Advisor_List.ProvinceMaintenance.getId());
/* 150 */         buffer.putFloat(advisor.ProvinceMaintenance);
/* 151 */         fieldCount++;
/*     */       } 
/*     */       
/* 154 */       if (advisor.GrowthRate != 0.0F) {
/* 155 */         buffer.putInt(M_Advisor_List.GrowthRate.getId());
/* 156 */         buffer.putFloat(advisor.GrowthRate);
/* 157 */         fieldCount++;
/*     */       } 
/*     */       
/* 160 */       if (advisor.ProductionEfficiency != 0.0F) {
/* 161 */         buffer.putInt(M_Advisor_List.ProductionEfficiency.getId());
/* 162 */         buffer.putFloat(advisor.ProductionEfficiency);
/* 163 */         fieldCount++;
/*     */       } 
/*     */       
/* 166 */       if (advisor.IncomeProduction != 0.0F) {
/* 167 */         buffer.putInt(M_Advisor_List.IncomeProduction.getId());
/* 168 */         buffer.putFloat(advisor.IncomeProduction);
/* 169 */         fieldCount++;
/*     */       } 
/*     */       
/* 172 */       if (advisor.MonthlyLegacy != 0.0F) {
/* 173 */         buffer.putInt(M_Advisor_List.MonthlyLegacy.getId());
/* 174 */         buffer.putFloat(advisor.MonthlyLegacy);
/* 175 */         fieldCount++;
/*     */       } 
/*     */       
/* 178 */       if (advisor.MaxManpower != 0.0F) {
/* 179 */         buffer.putInt(M_Advisor_List.MaxManpower.getId());
/* 180 */         buffer.putFloat(advisor.MaxManpower);
/* 181 */         fieldCount++;
/*     */       } 
/*     */       
/* 184 */       if (advisor.ArmyMaintenance != 0.0F) {
/* 185 */         buffer.putInt(M_Advisor_List.ArmyMaintenance.getId());
/* 186 */         buffer.putFloat(advisor.ArmyMaintenance);
/* 187 */         fieldCount++;
/*     */       } 
/*     */       
/* 190 */       if (advisor.RecruitmentTime != 0.0F) {
/* 191 */         buffer.putInt(M_Advisor_List.RecruitmentTime.getId());
/* 192 */         buffer.putFloat(advisor.RecruitmentTime);
/* 193 */         fieldCount++;
/*     */       } 
/*     */       
/* 196 */       if (advisor.RecruitArmyCost != 0.0F) {
/* 197 */         buffer.putInt(M_Advisor_List.RecruitArmyCost.getId());
/* 198 */         buffer.putFloat(advisor.RecruitArmyCost);
/* 199 */         fieldCount++;
/*     */       } 
/*     */       
/* 202 */       if (advisor.Research != 0.0F) {
/* 203 */         buffer.putInt(M_Advisor_List.Research.getId());
/* 204 */         buffer.putFloat(advisor.Research);
/* 205 */         fieldCount++;
/*     */       } 
/*     */       
/* 208 */       if (advisor.ConstructionCost != 0.0F) {
/* 209 */         buffer.putInt(M_Advisor_List.ConstructionCost.getId());
/* 210 */         buffer.putFloat(advisor.ConstructionCost);
/* 211 */         fieldCount++;
/*     */       } 
/*     */       
/* 214 */       if (advisor.AdministrationBuildingsCost != 0.0F) {
/* 215 */         buffer.putInt(M_Advisor_List.AdministrationBuildingsCost.getId());
/* 216 */         buffer.putFloat(advisor.AdministrationBuildingsCost);
/* 217 */         fieldCount++;
/*     */       } 
/*     */       
/* 220 */       if (advisor.MilitaryBuildingsCost != 0.0F) {
/* 221 */         buffer.putInt(M_Advisor_List.MilitaryBuildingsCost.getId());
/* 222 */         buffer.putFloat(advisor.MilitaryBuildingsCost);
/* 223 */         fieldCount++;
/*     */       } 
/*     */       
/* 226 */       if (advisor.EconomyBuildingsCost != 0.0F) {
/* 227 */         buffer.putInt(M_Advisor_List.EconomyBuildingsCost.getId());
/* 228 */         buffer.putFloat(advisor.EconomyBuildingsCost);
/* 229 */         fieldCount++;
/*     */       } 
/*     */       
/* 232 */       if (advisor.ConstructionTime != 0.0F) {
/* 233 */         buffer.putInt(M_Advisor_List.ConstructionTime.getId());
/* 234 */         buffer.putFloat(advisor.ConstructionTime);
/* 235 */         fieldCount++;
/*     */       } 
/*     */       
/* 238 */       if (advisor.InvestInEconomyCost != 0.0F) {
/* 239 */         buffer.putInt(M_Advisor_List.InvestInEconomyCost.getId());
/* 240 */         buffer.putFloat(advisor.InvestInEconomyCost);
/* 241 */         fieldCount++;
/*     */       } 
/*     */       
/* 244 */       if (advisor.IncreaseManpowerCost != 0.0F) {
/* 245 */         buffer.putInt(M_Advisor_List.IncreaseManpowerCost.getId());
/* 246 */         buffer.putFloat(advisor.IncreaseManpowerCost);
/* 247 */         fieldCount++;
/*     */       } 
/*     */       
/* 250 */       if (advisor.IncreaseTaxEfficiencyCost != 0.0F) {
/* 251 */         buffer.putInt(M_Advisor_List.IncreaseTaxEfficiencyCost.getId());
/* 252 */         buffer.putFloat(advisor.IncreaseTaxEfficiencyCost);
/* 253 */         fieldCount++;
/*     */       } 
/*     */       
/* 256 */       if (advisor.IncreaseGrowthRateCost != 0.0F) {
/* 257 */         buffer.putInt(M_Advisor_List.IncreaseGrowthRateCost.getId());
/* 258 */         buffer.putFloat(advisor.IncreaseGrowthRateCost);
/* 259 */         fieldCount++;
/*     */       } 
/*     */       
/* 262 */       if (advisor.DevelopInfrastructureCost != 0.0F) {
/* 263 */         buffer.putInt(M_Advisor_List.DevelopInfrastructureCost.getId());
/* 264 */         buffer.putFloat(advisor.DevelopInfrastructureCost);
/* 265 */         fieldCount++;
/*     */       } 
/*     */       
/* 268 */       if (advisor.GeneralAttack != 0.0F) {
/* 269 */         buffer.putInt(M_Advisor_List.GeneralAttack.getId());
/* 270 */         buffer.putFloat(advisor.GeneralAttack);
/* 271 */         fieldCount++;
/*     */       } 
/*     */       
/* 274 */       if (advisor.GeneralDefense != 0.0F) {
/* 275 */         buffer.putInt(M_Advisor_List.GeneralDefense.getId());
/* 276 */         buffer.putFloat(advisor.GeneralDefense);
/* 277 */         fieldCount++;
/*     */       } 
/*     */       
/* 280 */       if (advisor.UnitsAttack != 0.0F) {
/* 281 */         buffer.putInt(M_Advisor_List.UnitsAttack.getId());
/* 282 */         buffer.putFloat(advisor.UnitsAttack);
/* 283 */         fieldCount++;
/*     */       } 
/*     */       
/* 286 */       if (advisor.UnitsDefense != 0.0F) {
/* 287 */         buffer.putInt(M_Advisor_List.UnitsDefense.getId());
/* 288 */         buffer.putFloat(advisor.UnitsDefense);
/* 289 */         fieldCount++;
/*     */       } 
/*     */       
/* 292 */       if (advisor.MaxMorale != 0.0F) {
/* 293 */         buffer.putInt(M_Advisor_List.MaxMorale.getId());
/* 294 */         buffer.putFloat(advisor.MaxMorale);
/* 295 */         fieldCount++;
/*     */       } 
/*     */       
/* 298 */       if (advisor.ArmyMovementSpeed != 0.0F) {
/* 299 */         buffer.putInt(M_Advisor_List.ArmyMovementSpeed.getId());
/* 300 */         buffer.putFloat(advisor.ArmyMovementSpeed);
/* 301 */         fieldCount++;
/*     */       } 
/*     */       
/* 304 */       if (advisor.SiegeEffectiveness != 0.0F) {
/* 305 */         buffer.putInt(M_Advisor_List.SiegeEffectiveness.getId());
/* 306 */         buffer.putFloat(advisor.SiegeEffectiveness);
/* 307 */         fieldCount++;
/*     */       } 
/*     */       
/* 310 */       if (advisor.ImproveRelationsModifier != 0.0F) {
/* 311 */         buffer.putInt(M_Advisor_List.ImproveRelationsModifier.getId());
/* 312 */         buffer.putFloat(advisor.ImproveRelationsModifier);
/* 313 */         fieldCount++;
/*     */       } 
/*     */       
/* 316 */       if (advisor.LoanInterest != 0.0F) {
/* 317 */         buffer.putInt(M_Advisor_List.LoanInterest.getId());
/* 318 */         buffer.putFloat(advisor.LoanInterest);
/* 319 */         fieldCount++;
/*     */       } 
/*     */       
/* 322 */       if (advisor.CoreCost != 0.0F) {
/* 323 */         buffer.putInt(M_Advisor_List.CoreCost.getId());
/* 324 */         buffer.putFloat(advisor.CoreCost);
/* 325 */         fieldCount++;
/*     */       } 
/*     */       
/* 328 */       if (advisor.ReligionCost != 0.0F) {
/* 329 */         buffer.putInt(M_Advisor_List.ReligionCost.getId());
/* 330 */         buffer.putFloat(advisor.ReligionCost);
/* 331 */         fieldCount++;
/*     */       } 
/*     */       
/* 334 */       if (advisor.RegimentsLimit != 0.0F) {
/* 335 */         buffer.putInt(M_Advisor_List.RegimentsLimit.getId());
/* 336 */         buffer.putInt(advisor.RegimentsLimit);
/* 337 */         fieldCount++;
/*     */       } 
/*     */       
/* 340 */       int endPos = buffer.position();
/* 341 */       buffer.position(startPos);
/* 342 */       buffer.putInt(fieldCount);
/*     */       
/* 344 */       buffer.limit(endPos);
/* 345 */       buffer.position(0);
/*     */       
/* 347 */       return buffer;
/* 348 */     } catch (Exception ex) {
/* 349 */       CFG.exceptionStack(ex);
/*     */       
/* 351 */       return null;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void readAdvisorsData_All(ByteBuffer buffer, boolean recruit) {
/*     */     try {
/* 361 */       while (buffer.hasRemaining()) {
/* 362 */         Advisor advisor = new Advisor();
/*     */         
/* 364 */         int civID = buffer.getInt();
/* 365 */         int advisorType = buffer.getInt();
/*     */         
/* 367 */         advisor.sName = M_Helper.readStringFromBuffer(buffer);
/*     */         
/* 369 */         advisor.iYearOfBirth = buffer.getInt();
/* 370 */         advisor.iMonthOfBirth = buffer.getInt();
/* 371 */         advisor.iDayOfBirth = buffer.getInt();
/*     */         
/* 373 */         advisor.sIMG = M_Helper.readStringFromBuffer(buffer);
/*     */         
/* 375 */         advisor.imageID = buffer.getInt();
/* 376 */         advisor.iLevel = buffer.getInt();
/*     */         
/* 378 */         int fieldCount = buffer.getInt();
/*     */         
/* 380 */         for (int i = 0; i < fieldCount; i++) {
/* 381 */           int fieldId = buffer.getInt();
/* 382 */           M_Advisor_List field = M_Advisor_List.fromId(fieldId);
/*     */           
/* 384 */           switch (field) {
/*     */             case TaxEfficiency:
/* 386 */               advisor.TaxEfficiency = buffer.getFloat();
/*     */               break;
/*     */             case ProvinceMaintenance:
/* 389 */               advisor.ProvinceMaintenance = buffer.getFloat();
/*     */               break;
/*     */             case GrowthRate:
/* 392 */               advisor.GrowthRate = buffer.getFloat();
/*     */               break;
/*     */             case ProductionEfficiency:
/* 395 */               advisor.ProductionEfficiency = buffer.getFloat();
/*     */               break;
/*     */             case IncomeProduction:
/* 398 */               advisor.IncomeProduction = buffer.getFloat();
/*     */               break;
/*     */             case MonthlyLegacy:
/* 401 */               advisor.MonthlyLegacy = buffer.getFloat();
/*     */               break;
/*     */             case MaxManpower:
/* 404 */               advisor.MaxManpower = buffer.getFloat();
/*     */               break;
/*     */             case ArmyMaintenance:
/* 407 */               advisor.ArmyMaintenance = buffer.getFloat();
/*     */               break;
/*     */             case RecruitmentTime:
/* 410 */               advisor.RecruitmentTime = buffer.getFloat();
/*     */               break;
/*     */             case RecruitArmyCost:
/* 413 */               advisor.RecruitArmyCost = buffer.getFloat();
/*     */               break;
/*     */             case Research:
/* 416 */               advisor.Research = buffer.getFloat();
/*     */               break;
/*     */             case ConstructionCost:
/* 419 */               advisor.ConstructionCost = buffer.getFloat();
/*     */               break;
/*     */             case AdministrationBuildingsCost:
/* 422 */               advisor.AdministrationBuildingsCost = buffer.getFloat();
/*     */               break;
/*     */             case MilitaryBuildingsCost:
/* 425 */               advisor.MilitaryBuildingsCost = buffer.getFloat();
/*     */               break;
/*     */             case EconomyBuildingsCost:
/* 428 */               advisor.EconomyBuildingsCost = buffer.getFloat();
/*     */               break;
/*     */             case ConstructionTime:
/* 431 */               advisor.ConstructionTime = buffer.getFloat();
/*     */               break;
/*     */             
/*     */             case InvestInEconomyCost:
/* 435 */               advisor.InvestInEconomyCost = buffer.getFloat();
/*     */               break;
/*     */             case IncreaseManpowerCost:
/* 438 */               advisor.IncreaseManpowerCost = buffer.getFloat();
/*     */               break;
/*     */             case IncreaseTaxEfficiencyCost:
/* 441 */               advisor.IncreaseTaxEfficiencyCost = buffer.getFloat();
/*     */               break;
/*     */             case IncreaseGrowthRateCost:
/* 444 */               advisor.IncreaseGrowthRateCost = buffer.getFloat();
/*     */               break;
/*     */             case DevelopInfrastructureCost:
/* 447 */               advisor.DevelopInfrastructureCost = buffer.getFloat();
/*     */               break;
/*     */             case GeneralAttack:
/* 450 */               advisor.GeneralAttack = buffer.getFloat();
/*     */               break;
/*     */             case GeneralDefense:
/* 453 */               advisor.GeneralDefense = buffer.getFloat();
/*     */               break;
/*     */             case UnitsAttack:
/* 456 */               advisor.UnitsAttack = buffer.getFloat();
/*     */               break;
/*     */             case UnitsDefense:
/* 459 */               advisor.UnitsDefense = buffer.getFloat();
/*     */               break;
/*     */             case MaxMorale:
/* 462 */               advisor.MaxMorale = buffer.getFloat();
/*     */               break;
/*     */             case ArmyMovementSpeed:
/* 465 */               advisor.ArmyMovementSpeed = buffer.getFloat();
/*     */               break;
/*     */             
/*     */             case SiegeEffectiveness:
/* 469 */               advisor.SiegeEffectiveness = buffer.getFloat();
/*     */               break;
/*     */             
/*     */             case ImproveRelationsModifier:
/* 473 */               advisor.ImproveRelationsModifier = buffer.getFloat();
/*     */               break;
/*     */             case LoanInterest:
/* 476 */               advisor.LoanInterest = buffer.getFloat();
/*     */               break;
/*     */             
/*     */             case CoreCost:
/* 480 */               advisor.CoreCost = buffer.getFloat();
/*     */               break;
/*     */             case ReligionCost:
/* 483 */               advisor.ReligionCost = buffer.getFloat();
/*     */               break;
/*     */             
/*     */             case RegimentsLimit:
/* 487 */               advisor.RegimentsLimit = buffer.getInt();
/*     */               break;
/*     */           } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/*     */         } 
/* 497 */         switch (advisorType) {
/*     */           case 0:
/* 499 */             AdvisorManager.updateCivBonuses((Game.getCiv(civID)).advisorAdministration, civID, -1);
/* 500 */             (Game.getCiv(civID)).advisorAdministration = advisor;
/* 501 */             AdvisorManager.updateCivBonuses((Game.getCiv(civID)).advisorAdministration, civID, 1);
/*     */             break;
/*     */           
/*     */           case 1:
/* 505 */             AdvisorManager.updateCivBonuses((Game.getCiv(civID)).advisorEconomy, civID, -1);
/* 506 */             (Game.getCiv(civID)).advisorEconomy = advisor;
/* 507 */             AdvisorManager.updateCivBonuses((Game.getCiv(civID)).advisorEconomy, civID, 1);
/*     */             break;
/*     */           
/*     */           case 2:
/* 511 */             AdvisorManager.updateCivBonuses((Game.getCiv(civID)).advisorTechnology, civID, -1);
/* 512 */             (Game.getCiv(civID)).advisorTechnology = advisor;
/* 513 */             AdvisorManager.updateCivBonuses((Game.getCiv(civID)).advisorTechnology, civID, 1);
/*     */             break;
/*     */           
/*     */           case 3:
/* 517 */             AdvisorManager.updateCivBonuses((Game.getCiv(civID)).advisorMilitary, civID, -1);
/* 518 */             (Game.getCiv(civID)).advisorMilitary = advisor;
/* 519 */             AdvisorManager.updateCivBonuses((Game.getCiv(civID)).advisorMilitary, civID, 1);
/*     */             break;
/*     */         } 
/*     */ 
/*     */         
/* 524 */         if (recruit) {
/* 525 */           (Game.getCiv(civID)).fGold -= AdvisorManager.getRecruitGoldCost(civID);
/* 526 */           (Game.getCiv(civID)).fLegacy -= AdvisorManager.getRecruitCostLegacy(civID);
/*     */         } 
/*     */       } 
/* 529 */     } catch (Exception ex) {
/* 530 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\Steam\Multi\Civilization\Advisor\M_Advisor.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */