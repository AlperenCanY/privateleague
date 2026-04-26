/*     */ package aoc.kingdoms.lukasz.jakowski.AI.Advisors;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization.Advisor.M_Advisor;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_Players;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.SteamMultiManager;
/*     */ import aoc.kingdoms.lukasz.map.advisors.Advisor;
/*     */ import aoc.kingdoms.lukasz.map.advisors.AdvisorManager;
/*     */ import aoc.kingdoms.lukasz.map.civilization.Civilization;
/*     */ import aoc.kingdoms.lukasz.map.civilization.CivilizationAdvisorsPool;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ public class AI_ManageAdvisors
/*     */ {
/*     */   public static void updateAdvisors() {
/*     */     try {
/*  22 */       int i = 1 + Game_Calendar.TURN_ID % GameValues.gameUpdateAI.GAME_UPDATE_AI_RECRUIT_ADVISORS;
/*     */       
/*  24 */       for (; i < Game.getCivsSize(); i += GameValues.gameUpdateAI.GAME_UPDATE_AI_RECRUIT_ADVISORS) {
/*  25 */         if (Game.getCiv(i).getNumOfProvinces() > 0 && !M_Players.isPlayer(i)) {
/*  26 */           updateAdvisors(i);
/*     */         }
/*     */       } 
/*  29 */     } catch (Exception ex) {
/*  30 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void updateAdvisors(int civID) {
/*  35 */     Civilization civ = Game.getCiv(civID);
/*     */     
/*  37 */     if (civ.fGold > GameValues.advisors.RECRUIT_ADVISOR_GOLD_COST && 
/*  38 */       civ.fLegacy > GameValues.advisors.RECRUIT_ADVISOR_LEGACY_COST) {
/*  39 */       List<Integer> toRecruit = new ArrayList<>();
/*     */       
/*  41 */       if (civ.advisorAdministration.sName == null) {
/*  42 */         toRecruit.add(Integer.valueOf(0));
/*     */       }
/*  44 */       if (civ.advisorEconomy.sName == null) {
/*  45 */         toRecruit.add(Integer.valueOf(1));
/*     */       }
/*  47 */       if (civ.advisorTechnology.sName == null) {
/*  48 */         toRecruit.add(Integer.valueOf(2));
/*     */       }
/*  50 */       if (civ.advisorMilitary.sName == null) {
/*  51 */         toRecruit.add(Integer.valueOf(3));
/*     */       }
/*     */       
/*  54 */       while (toRecruit.size() > 0) {
/*  55 */         int rand = Game.oR.nextInt(toRecruit.size());
/*     */         
/*  57 */         if (!recruitAdvisor(civID, ((Integer)toRecruit.get(rand)).intValue())) {
/*     */           break;
/*     */         }
/*     */         
/*  61 */         toRecruit.remove(rand);
/*     */       } 
/*     */       
/*  64 */       toRecruit.clear();
/*     */       
/*  66 */       if (civ.fGold > GameValues.advisors.ADVISOR_PROMOTE_COST_PER_LEVEL * 2.0F) {
/*  67 */         if (civ.advisorAdministration.iLevel < AdvisorManager.getAdvisorMaxLevel(civID)) {
/*  68 */           toRecruit.add(Integer.valueOf(0));
/*     */         }
/*  70 */         if (civ.advisorEconomy.iLevel < AdvisorManager.getAdvisorMaxLevel(civID)) {
/*  71 */           toRecruit.add(Integer.valueOf(1));
/*     */         }
/*  73 */         if (civ.advisorTechnology.iLevel < AdvisorManager.getAdvisorMaxLevel(civID)) {
/*  74 */           toRecruit.add(Integer.valueOf(2));
/*     */         }
/*  76 */         if (civ.advisorMilitary.iLevel < AdvisorManager.getAdvisorMaxLevel(civID)) {
/*  77 */           toRecruit.add(Integer.valueOf(3));
/*     */         }
/*     */ 
/*     */         
/*  81 */         while (toRecruit.size() > 0) {
/*  82 */           int rand = Game.oR.nextInt(toRecruit.size());
/*     */           
/*  84 */           if (AdvisorManager.promoteAdvisor(civID, ((Integer)toRecruit.get(rand)).intValue(), false)) {
/*  85 */             switch (((Integer)toRecruit.get(rand)).intValue()) {
/*     */               case 0:
/*  87 */                 if (civ.advisorAdministration.iLevel >= AdvisorManager.getAdvisorMaxLevel(civID)) {
/*  88 */                   toRecruit.remove(rand);
/*     */                 }
/*     */ 
/*     */               
/*     */               case 1:
/*  93 */                 if (civ.advisorEconomy.iLevel >= AdvisorManager.getAdvisorMaxLevel(civID)) {
/*  94 */                   toRecruit.remove(rand);
/*     */                 }
/*     */ 
/*     */               
/*     */               case 2:
/*  99 */                 if (civ.advisorTechnology.iLevel >= AdvisorManager.getAdvisorMaxLevel(civID)) {
/* 100 */                   toRecruit.remove(rand);
/*     */                 }
/*     */ 
/*     */               
/*     */               case 3:
/* 105 */                 if (civ.advisorMilitary.iLevel >= AdvisorManager.getAdvisorMaxLevel(civID)) {
/* 106 */                   toRecruit.remove(rand);
/*     */                 }
/*     */             } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*     */           }
/*     */         } 
/*     */       } 
/* 118 */       toRecruit.clear();
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public static boolean recruitAdvisor(int iCivID, int iAdvisorType) {
/* 124 */     if ((Game.getCiv(iCivID)).fGold < AdvisorManager.getRecruitGoldCost(iCivID)) {
/* 125 */       return false;
/*     */     }
/*     */     
/* 128 */     if ((Game.getCiv(iCivID)).fLegacy < AdvisorManager.getRecruitCostLegacy(iCivID)) {
/* 129 */       return false;
/*     */     }
/*     */     
/* 132 */     (Game.getCiv(iCivID)).fGold -= AdvisorManager.getRecruitGoldCost(iCivID);
/* 133 */     (Game.getCiv(iCivID)).fLegacy -= AdvisorManager.getRecruitCostLegacy(iCivID);
/*     */     
/* 135 */     (Game.getCiv(iCivID)).eventsData3.addRecruitedAdvisors(1);
/*     */     
/* 137 */     if (iCivID == Game.player.iCivID) {
/* 138 */       Game.stats.civStats.ra++;
/*     */     }
/*     */     
/* 141 */     Advisor advisorRecruited = CivilizationAdvisorsPool.generateAdvisor_Random(iCivID, iAdvisorType);
/*     */     
/* 143 */     switch (iAdvisorType) {
/*     */       case 0:
/* 145 */         (Game.getCiv(iCivID)).advisorAdministration = advisorRecruited;
/* 146 */         AdvisorManager.updateCivBonuses((Game.getCiv(iCivID)).advisorAdministration, iCivID, 1);
/*     */         break;
/*     */       
/*     */       case 1:
/* 150 */         (Game.getCiv(iCivID)).advisorEconomy = advisorRecruited;
/* 151 */         AdvisorManager.updateCivBonuses((Game.getCiv(iCivID)).advisorEconomy, iCivID, 1);
/*     */         break;
/*     */       
/*     */       case 2:
/* 155 */         (Game.getCiv(iCivID)).advisorTechnology = advisorRecruited;
/* 156 */         AdvisorManager.updateCivBonuses((Game.getCiv(iCivID)).advisorTechnology, iCivID, 1);
/*     */         break;
/*     */       
/*     */       default:
/* 160 */         (Game.getCiv(iCivID)).advisorMilitary = advisorRecruited;
/* 161 */         AdvisorManager.updateCivBonuses((Game.getCiv(iCivID)).advisorMilitary, iCivID, 1);
/*     */         break;
/*     */     } 
/*     */ 
/*     */     
/* 166 */     if (SteamMultiManager.isHost()) {
/* 167 */       M_Advisor.advisorsUpdates.add(new M_Advisor.AdvisorsUpdate(iCivID, iAdvisorType, advisorRecruited));
/*     */     }
/*     */     
/* 170 */     return true;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\AI\Advisors\AI_ManageAdvisors.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */