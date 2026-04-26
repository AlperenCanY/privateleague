/*     */ package aoc.kingdoms.lukasz.jakowski.AI;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*     */ import aoc.kingdoms.lukasz.jakowski.Player.MessageTypes.PMessage;
/*     */ import aoc.kingdoms.lukasz.jakowski.Player.MessageTypes.PMessageTruce;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_Players;
/*     */ import aoc.kingdoms.lukasz.map.PeaceTreaty;
/*     */ import aoc.kingdoms.lukasz.map.civilization.Civilization;
/*     */ import aoc.kingdoms.lukasz.map.diplomacy.Vassal;
/*     */ import aoc.kingdoms.lukasz.map.province.Province;
/*     */ import aoc.kingdoms.lukasz.map.war.War;
/*     */ import aoc.kingdoms.lukasz.map.war.WarManager;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ public class AI_PeaceTreaty {
/*     */   public static void peaceTreaty(String warKey, int civID, int lostID) {
/*  21 */     if (M_Players.isPlayer(civID)) {
/*     */       return;
/*     */     }
/*     */     
/*  25 */     PeaceTreaty peaceTreaty = new PeaceTreaty(civID, warKey, false);
/*     */     
/*  27 */     boolean conquerVassal = false;
/*  28 */     boolean isCoalition = false;
/*     */     
/*     */     try {
/*  31 */       War war = (War)WarManager.lWars.get(warKey);
/*     */       
/*  33 */       conquerVassal = war.conquerVassal;
/*  34 */       isCoalition = war.isCoalition;
/*  35 */     } catch (Exception ex) {
/*  36 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */     
/*     */     try {
/*  40 */       List<Integer> provinceToTake = new ArrayList<>();
/*     */       
/*  42 */       Civilization civ = Game.getCiv(civID);
/*  43 */       Civilization civLost = Game.getCiv(lostID);
/*     */       
/*  45 */       for (int i = 0; i < civLost.getNumOfProvinces(); i++) {
/*  46 */         provinceToTake.add(Integer.valueOf(civLost.getProvinceID(i)));
/*  47 */         buildProvinceScore(civID, civLost.getProvinceID(i), lostID);
/*     */       } 
/*     */ 
/*     */       
/*  51 */       int[] order = (Game.oR.nextInt((Game.ideologiesManager.getIdeology(civ.getIdeologyID())).AI_PEACE_ORDER_CHANCE + (Game.ideologiesManager.getIdeology(civ.getIdeologyID())).AI_PEACE_ORDER_CHANCE2) < (Game.ideologiesManager.getIdeology(civ.getIdeologyID())).AI_PEACE_ORDER_CHANCE) ? (Game.ideologiesManager.getIdeology(civ.getIdeologyID())).AI_PEACE_ORDER : (Game.ideologiesManager.getIdeology(civ.getIdeologyID())).AI_PEACE_ORDER2;
/*     */       
/*  53 */       if (isCoalition) {
/*  54 */         order = GameValues.peace.AI_PEACE_DEMAND_COALITION;
/*     */       
/*     */       }
/*  57 */       else if (conquerVassal) {
/*  58 */         order = GameValues.peace.AI_PEACE_DEMAND_ANNEX_VASSAL_PEACE_ORDER;
/*     */       
/*     */       }
/*  61 */       else if (M_Players.isPlayer(lostID) && GameValues.peace.AI_PEACE_DEMAND_VASSALIZE_PLAYER && 
/*  62 */         !Game.player.playerData.wasVassalized) {
/*     */         
/*  64 */         if (civLost.getPuppetOfCivID() != civID && 
/*  65 */           peaceTreaty.fScore >= peaceTreaty.getScore_DemandVassalization()) {
/*  66 */           Game.player.playerData.wasVassalized = true;
/*     */           
/*  68 */           order = GameValues.peace.AI_PEACE_DEMAND_VASSALIZE_PLAYER_PEACE_ORDER;
/*     */         } 
/*     */       } 
/*     */ 
/*     */ 
/*     */       
/*  74 */       for (int a = 0; a < order.length; a++) {
/*  75 */         int j; List<Integer> liberateCivs; int k; switch (order[a]) {
/*     */           case 0:
/*  77 */             while (peaceTreaty.fScore > 0.0F && provinceToTake.size() > 0) {
/*  78 */               int bestID = 0;
/*     */               
/*  80 */               for (int m = provinceToTake.size() - 1; m >= 0; m--) {
/*  81 */                 if ((Game.getProvince(((Integer)provinceToTake.get(bestID)).intValue())).aiPeaceScore < (Game.getProvince(((Integer)provinceToTake.get(m)).intValue())).aiPeaceScore) {
/*  82 */                   bestID = m;
/*     */                 }
/*     */               } 
/*     */               
/*  86 */               if (peaceTreaty.addProvince(((Integer)provinceToTake.get(bestID)).intValue())) {
/*  87 */                 (Game.getProvince(((Integer)provinceToTake.get(bestID)).intValue())).aiPeaceCivID = civID;
/*     */                 
/*  89 */                 for (int n = 0; n < Game.getProvince(((Integer)provinceToTake.get(bestID)).intValue()).getNeighboringProvincesSize(); n++) {
/*  90 */                   buildProvinceScore(civID, Game.getProvince(((Integer)provinceToTake.get(bestID)).intValue()).getNeighboringProvinces(n), lostID);
/*     */                 }
/*     */                 
/*  93 */                 provinceToTake.remove(bestID);
/*     */               } 
/*     */             } 
/*     */             break;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*     */           case 1:
/* 103 */             if (peaceTreaty.fScore >= peaceTreaty.getScore_DemandVassalization()) {
/* 104 */               peaceTreaty.demandVassalization();
/*     */             }
/*     */             break;
/*     */           
/*     */           case 2:
/* 109 */             if (civLost.diplomacy.iVassalsSize > 0) {
/*     */               try {
/* 111 */                 List<Integer> possibleVassals = new ArrayList<>();
/*     */                 
/* 113 */                 for (int m = 0; m < civLost.diplomacy.iVassalsSize; m++) {
/* 114 */                   possibleVassals.add(Integer.valueOf(((Vassal)civLost.diplomacy.lVassals.get(m)).c));
/*     */                 }
/*     */                 
/* 117 */                 while (possibleVassals.size() > 0) {
/* 118 */                   int bestID = 0;
/* 119 */                   float bestDistance = Game.getDistanceFromProvinceToProvince(civ.getCapitalProvinceID(), Game.getCiv(((Integer)possibleVassals.get(bestID)).intValue()).getCapitalProvinceID());
/*     */                   
/* 121 */                   for (int n = possibleVassals.size() - 1; n > 0; n--) {
/* 122 */                     if (bestDistance > Game.getDistanceFromProvinceToProvince(civ.getCapitalProvinceID(), Game.getCiv(((Integer)possibleVassals.get(n)).intValue()).getCapitalProvinceID())) {
/* 123 */                       bestDistance = Game.getDistanceFromProvinceToProvince(civ.getCapitalProvinceID(), Game.getCiv(((Integer)possibleVassals.get(n)).intValue()).getCapitalProvinceID());
/* 124 */                       bestID = n;
/*     */                     } 
/*     */                   } 
/*     */                   
/* 128 */                   peaceTreaty.demandSubjectTransfer(((Integer)possibleVassals.get(bestID)).intValue());
/* 129 */                   possibleVassals.remove(bestID);
/*     */                 } 
/*     */                 
/* 132 */                 possibleVassals.clear();
/* 133 */               } catch (Exception ex) {
/* 134 */                 CFG.exceptionStack(ex);
/*     */               } 
/*     */             }
/*     */             break;
/*     */           
/*     */           case 3:
/* 140 */             if (civ.getReligionID() != civLost.getReligionID() && 
/* 141 */               peaceTreaty.fScore >= peaceTreaty.getScore_DemandReligionConversion()) {
/* 142 */               peaceTreaty.demandReligionConversion();
/*     */             }
/*     */             break;
/*     */ 
/*     */           
/*     */           case 4:
/* 148 */             if (civ.getIdeologyID() != civLost.getIdeologyID() && 
/* 149 */               peaceTreaty.fScore >= peaceTreaty.getScore_DemandGovernmentChange()) {
/* 150 */               peaceTreaty.demandGovernmentChange();
/*     */             }
/*     */             break;
/*     */ 
/*     */           
/*     */           case 5:
/* 156 */             for (j = 0; j < GameValues.peace.PEACE_GOLD_MAX && 
/* 157 */               peaceTreaty.demandGold(); j++);
/*     */             break;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*     */           case 6:
/* 165 */             liberateCivs = PeaceTreaty.getCivsPossibleToLiberate(lostID);
/*     */             
/* 167 */             for (k = 0; k < liberateCivs.size(); k++) {
/* 168 */               peaceTreaty.demandLiberateCiv(lostID, ((Integer)liberateCivs.get(k)).intValue());
/*     */             }
/*     */             break;
/*     */           
/*     */           case 7:
/* 173 */             if (peaceTreaty.fScore >= peaceTreaty.getScore_DemandWarReparations()) {
/* 174 */               peaceTreaty.demandWarReparations();
/*     */             }
/*     */             break;
/*     */ 
/*     */           
/*     */           case 8:
/* 180 */             if (peaceTreaty.fScore >= peaceTreaty.getScore_DemandHumiliate()) {
/* 181 */               peaceTreaty.demandHumiliate();
/*     */             }
/*     */             break;
/*     */           
/*     */           case 9:
/* 186 */             peaceTreaty.demandReturnProvinces = true;
/*     */             break;
/*     */         } 
/*     */ 
/*     */       
/*     */       } 
/* 192 */       order = null;
/* 193 */     } catch (Exception ex) {
/* 194 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */     
/* 197 */     peaceTreaty.enforceDemands(false);
/*     */     
/* 199 */     if (lostID == Game.player.iCivID) {
/* 200 */       Game.player.addMessage((PMessage)new PMessageTruce(civID, Game_Calendar.TURN_ID + GameValues.diplomacy.DIPLOMACY_MESSAGE_DAYS, peaceTreaty));
/*     */     }
/*     */   }
/*     */   
/*     */   public static void buildProvinceScore(int civID, int provinceID, int lostID) {
/* 205 */     Province province = Game.getProvince(provinceID);
/*     */     
/* 207 */     province.aiPeaceScore = 0;
/*     */     
/* 209 */     int neighboringPerc = 0;
/* 210 */     float neighboringPerc_Total = 0.0F;
/*     */     
/* 212 */     for (int i = 0; i < province.getNeighboringProvincesSize(); i++) {
/* 213 */       if (Game.getProvince(province.getNeighboringProvinces(i)).getWasteland() < 0) {
/* 214 */         if ((Game.getProvince(province.getNeighboringProvinces(i))).aiPeaceCivID == civID || (Game.getProvince(province.getNeighboringProvinces(i))).aiPeaceCivID == Game.getProvince(province.getNeighboringProvinces(i)).getCivID()) {
/* 215 */           neighboringPerc_Total++;
/*     */         }
/*     */         
/* 218 */         if ((Game.getProvince(province.getNeighboringProvinces(i))).aiPeaceCivID == lostID) {
/* 219 */           province.aiPeaceScore = (int)(province.aiPeaceScore + GameValues.peace.AI_PEACE_DEMAND_PROVINCE_NEIGHBORING_LOSER_SCORE);
/*     */         }
/*     */         
/* 222 */         if ((Game.getProvince(province.getNeighboringProvinces(i))).aiPeaceCivID == civID) {
/* 223 */           province.aiPeaceScore = (int)(province.aiPeaceScore + GameValues.peace.AI_PEACE_DEMAND_PROVINCE_NEIGHBORING_WINNER_SCORE);
/* 224 */           neighboringPerc++;
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/* 229 */     if (neighboringPerc_Total > 0.0F) {
/* 230 */       province.aiPeaceScore = (int)(province.aiPeaceScore + GameValues.peace.AI_PEACE_DEMAND_PROVINCE_NEIGHBORING_WINNER_PERC * neighboringPerc / neighboringPerc_Total);
/*     */     }
/*     */     
/* 233 */     if (province.accessToMainSea) {
/* 234 */       province.aiPeaceScore = (int)(province.aiPeaceScore + GameValues.peace.AI_PEACE_DEMAND_PROVINCE_NEIGHBORING_SEA);
/*     */       
/* 236 */       boolean extraSeaPoints = false;
/*     */       
/* 238 */       for (int j = 0; j < province.getNeighboringProvincesSize(); j++) {
/* 239 */         if (Game.getProvince(province.getNeighboringProvinces(j)).getWasteland() < 0 && 
/* 240 */           (Game.getProvince(province.getNeighboringProvinces(j))).aiPeaceCivID != province.getCivID()) {
/* 241 */           extraSeaPoints = true;
/*     */           
/*     */           break;
/*     */         } 
/*     */       } 
/*     */       
/* 247 */       if (extraSeaPoints) {
/* 248 */         province.aiPeaceScore = (int)(province.aiPeaceScore + GameValues.peace.AI_PEACE_DEMAND_PROVINCE_NEIGHBORING_SEA_BEGIN);
/*     */       }
/*     */     } 
/*     */     
/* 252 */     province.aiPeaceScore += (int)(GameValues.peace.AI_PEACE_DEMAND_PROVINCE_DISTANCE * Math.max(0.0F, 1.0F - Game.getDistance_PercOfMax(Game.getCiv(civID).getCapitalProvinceID(), provinceID)));
/*     */   }
/*     */   
/*     */   public static int buildProvinceScore_Player(List<Integer> aiPeaceCivID, int civID, int provinceID) {
/* 256 */     int out = 0;
/*     */     
/* 258 */     int neighboringPerc = 0;
/* 259 */     float neighboringPerc_Total = 0.0F;
/*     */     
/* 261 */     for (int i = 0; i < Game.getProvince(provinceID).getNeighboringProvincesSize(); i++) {
/* 262 */       if (Game.getProvince(Game.getProvince(provinceID).getNeighboringProvinces(i)).getWasteland() < 0) {
/* 263 */         if (((Integer)aiPeaceCivID.get(Game.getProvince(provinceID).getNeighboringProvinces(i))).intValue() == civID || ((Integer)aiPeaceCivID.get(Game.getProvince(provinceID).getNeighboringProvinces(i))).intValue() == Game.getProvince(Game.getProvince(provinceID).getNeighboringProvinces(i)).getCivID()) {
/* 264 */           neighboringPerc_Total++;
/*     */         }
/*     */         
/* 267 */         if (((Integer)aiPeaceCivID.get(Game.getProvince(provinceID).getNeighboringProvinces(i))).intValue() == civID) {
/* 268 */           out = (int)(out + GameValues.peace.AI_PEACE_DEMAND_PROVINCE_NEIGHBORING_WINNER_SCORE);
/* 269 */           neighboringPerc++;
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/* 274 */     if (neighboringPerc_Total > 0.0F) {
/* 275 */       out = (int)(out + GameValues.peace.AI_PEACE_DEMAND_PROVINCE_NEIGHBORING_WINNER_PERC * neighboringPerc / neighboringPerc_Total);
/*     */     }
/*     */     
/* 278 */     if ((Game.getProvince(provinceID)).accessToMainSea) {
/* 279 */       out = (int)(out + GameValues.peace.AI_PEACE_DEMAND_PROVINCE_NEIGHBORING_SEA);
/*     */     }
/*     */     
/* 282 */     out += (int)(GameValues.peace.AI_PEACE_DEMAND_PROVINCE_DISTANCE * Math.max(0.0F, 1.0F - Game.getDistance_PercOfMax(Game.getCiv(civID).getCapitalProvinceID(), provinceID)));
/*     */     
/* 284 */     return out;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\AI\AI_PeaceTreaty.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */