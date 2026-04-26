/*     */ package aoc.kingdoms.lukasz.jakowski.AI.Diplomacy;
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Ages;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_Players;
/*     */ import aoc.kingdoms.lukasz.map.civilization.Civilization;
/*     */ import aoc.kingdoms.lukasz.map.civilization.CivilizationsNeighbors;
/*     */ import aoc.kingdoms.lukasz.map.diplomacy.DiplomacyManager;
/*     */ import aoc.kingdoms.lukasz.map.map.Continents;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ public class AI_PrepareForWar {
/*     */   public static final void prepareForWar() {
/*     */     try {
/*  18 */       int i = 1 + Game_Calendar.TURN_ID % GameValues.gameUpdateAI.GAME_UPDATE_AI_PREPARE_FOR_WAR;
/*     */       
/*  20 */       for (; i < Game.getCivsSize(); i += GameValues.gameUpdateAI.GAME_UPDATE_AI_PREPARE_FOR_WAR) {
/*  21 */         if (Game.getCiv(i).getNumOfProvinces() > 0 && !M_Players.isPlayer(i)) {
/*  22 */           prepareForWar(i, 0);
/*     */         }
/*     */       } 
/*  25 */     } catch (Exception ex) {
/*  26 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static final void prepareForWar(int civID, int extraWarChance) {
/*     */     try {
/*  32 */       Civilization civ = Game.getCiv(civID);
/*     */       
/*  34 */       if (civ.fGold < Game.aiValuesDiplomacy.AI_PREPARE_FOR_WAR_ONLY_IF_GOLD_OVER) {
/*  35 */         civ.aiCivDiplomacy.clearPrepareForWar();
/*     */         
/*     */         return;
/*     */       } 
/*  39 */       if (civ.civStability_LostFrom100 > Game.aiValuesDiplomacy.AI_PREPARE_FOR_WAR_ONLY_IF_CIV_STABILITY_IS_BELOW_100) {
/*     */         return;
/*     */       }
/*     */       
/*  43 */       if (civ.getAggressiveExpansion() > Game.aiValuesDiplomacy.AI_PREPARE_FOR_WAR_ONLY_IF_AE_IS_BELOW) {
/*     */         return;
/*     */       }
/*     */       
/*  47 */       if (civ.fManpower / civ.fManpowerMax < Game.aiValuesDiplomacy.AI_PREPARE_FOR_WAR_ONLY_IF_MANPOWER_PERC_OVER) {
/*     */         return;
/*     */       }
/*     */       
/*  51 */       if (civ.getPuppetOfCivID() != civID && 
/*  52 */         !(Game.getCiv(civ.getPuppetOfCivID())).diplomacy.getVassal_CanDeclareWar(civID)) {
/*     */         return;
/*     */       }
/*     */ 
/*     */       
/*  57 */       if (civ.diplomacy.isAtWar()) {
/*     */         return;
/*     */       }
/*     */       
/*  61 */       if (!civ.aiCivDiplomacy.w.isEmpty()) {
/*     */         return;
/*     */       }
/*     */       
/*  65 */       if (Game.oR.nextInt(Game.aiValuesDiplomacy.AI_PREPARE_FOR_WAR_RANDOM_MAX) > Game.aiValuesDiplomacy.AI_PREPARE_FOR_WAR_CHANCE + Game.getCiv(civID).getExtraAggressiveness() + (Game.ideologiesManager.getIdeology(civ.getIdeologyID())).AI_EXTRA_AGGRESSIVENESS + GameValues.civRank.CIV_RANK_AI_EXTRA_AGGRESSIVENESS[(Game.getCiv(civID)).iCivRankID] + Game.aiAggressivnes + extraWarChance) {
/*     */         return;
/*     */       }
/*     */       
/*  69 */       List<Integer> possibleCivs = new ArrayList<>();
/*     */ 
/*     */       
/*  72 */       if (Game.aiValuesDiplomacy.AI_PREPARE_FOR_WAR_PRIORITIZE_TRIBAL && Game.oR.nextInt(100) < Game.aiValuesDiplomacy.AI_PREPARE_FOR_WAR_PRIORITIZE_NEIGBORS_TRIBAL_CHANCE && 
/*  73 */         !(Game.ideologiesManager.getIdeology(civ.getIdeologyID())).TRIBAL && !(Game.religionManager.getReligion(civ.getReligionID())).Tribal)
/*     */       {
/*  75 */         for (int i = 0; i < civ.civNeighbors.civsSize; i++) {
/*  76 */           if (((Game.ideologiesManager.getIdeology(Game.getCiv(((CivilizationsNeighbors.CivNeighbor)civ.civNeighbors.civs.get(i)).civID).getIdeologyID())).TRIBAL || (Game.religionManager.getReligion(Game.getCiv(((CivilizationsNeighbors.CivNeighbor)civ.civNeighbors.civs.get(i)).civID).getReligionID())).Tribal) && 
/*  77 */             Game.getCiv(((CivilizationsNeighbors.CivNeighbor)civ.civNeighbors.civs.get(i)).civID).getNumOfProvinces() > 0 && !isCivAlly(civID, ((CivilizationsNeighbors.CivNeighbor)civ.civNeighbors.civs.get(i)).civID) && 
/*  78 */             civ.getResearchedTechnologies() > Game.getCiv(((CivilizationsNeighbors.CivNeighbor)civ.civNeighbors.civs.get(i)).civID).getResearchedTechnologies() && civ.getNumOfProvinces() > Game.getCiv(((CivilizationsNeighbors.CivNeighbor)civ.civNeighbors.civs.get(i)).civID).getNumOfProvinces()) {
/*  79 */             possibleCivs.add(Integer.valueOf(((CivilizationsNeighbors.CivNeighbor)civ.civNeighbors.civs.get(i)).civID));
/*     */           }
/*     */         } 
/*     */       }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*  88 */       if (possibleCivs.isEmpty() && civ.iCivRankPosition < Game.aiValuesDiplomacy.AI_PREPARE_FOR_WAR_CONQUER_TRIBAL_TOP_RANK_CIVS && civ.haveAccessSea && Game.oR.nextInt(100) < Game.aiValuesDiplomacy.AI_PREPARE_FOR_WAR_CONQUER_TRIBAL_TOP_RANK_CIVS_CHANCE) {
/*  89 */         List<CivDistance> distance = new ArrayList<>();
/*     */         int i;
/*  91 */         for (i = 1; i < civID; i++) {
/*  92 */           if (Game.getCiv(i).getNumOfProvinces() > 0 && (
/*  93 */             (Game.ideologiesManager.getIdeology(Game.getCiv(i).getIdeologyID())).TRIBAL || (Game.religionManager.getReligion(Game.getCiv(i).getReligionID())).Tribal)) {
/*  94 */             distance.add(new CivDistance(i, 
/*  95 */                   Game.getManhattanDistance_PercOfMax(civ.getCapitalProvinceID(), Game.getCiv(i).getCapitalProvinceID()) * (
/*  96 */                   ((Continents.Continent)Game.continents.lContinents.get(Game.getProvince(Game.getCiv(i).getCapitalProvinceID()).getContinent())).prioritizeColonization ? Game.aiValuesDiplomacy.AI_PREPARE_FOR_WAR_CONQUER_TRIBAL_PRIORITIZE_CONTINENT_MODIFIER : 1.0F)));
/*     */           }
/*     */         } 
/*     */ 
/*     */ 
/*     */         
/* 102 */         for (i = civID + 1; i < Game.getCivsSize(); i++) {
/* 103 */           if (Game.getCiv(i).getNumOfProvinces() > 0 && (
/* 104 */             (Game.ideologiesManager.getIdeology(Game.getCiv(i).getIdeologyID())).TRIBAL || (Game.religionManager.getReligion(Game.getCiv(i).getReligionID())).Tribal)) {
/* 105 */             distance.add(new CivDistance(i, 
/* 106 */                   Game.getManhattanDistance_PercOfMax(civ.getCapitalProvinceID(), Game.getCiv(i).getCapitalProvinceID()) * (
/* 107 */                   ((Continents.Continent)Game.continents.lContinents.get(Game.getProvince(Game.getCiv(i).getCapitalProvinceID()).getContinent())).prioritizeColonization ? Game.aiValuesDiplomacy.AI_PREPARE_FOR_WAR_CONQUER_TRIBAL_PRIORITIZE_CONTINENT_MODIFIER : 1.0F)));
/*     */           }
/*     */         } 
/*     */ 
/*     */ 
/*     */         
/* 113 */         for (i = 0; !distance.isEmpty() && i < Game.aiValuesDiplomacy.AI_PREPARE_FOR_WAR_CONQUER_TRIBAL_LIMIT; i++) {
/* 114 */           int bestID = 0;
/*     */           
/* 116 */           for (int j = 1, jSize = distance.size(); j < jSize; j++) {
/* 117 */             if (((CivDistance)distance.get(bestID)).distance > ((CivDistance)distance.get(j)).distance) {
/* 118 */               bestID = j;
/*     */             }
/*     */           } 
/*     */           
/* 122 */           if (!isCivAlly(civID, ((CivDistance)distance.get(bestID)).civID)) {
/* 123 */             possibleCivs.add(Integer.valueOf(((CivDistance)distance.get(bestID)).civID));
/*     */           } else {
/*     */             
/* 126 */             i--;
/*     */           } 
/*     */           
/* 129 */           distance.remove(bestID);
/*     */         } 
/*     */       } 
/*     */       
/* 133 */       if (possibleCivs.isEmpty()) {
/* 134 */         boolean conquerVassal = false;
/*     */         
/* 136 */         if (civ.diplomacy.iVassalsSize > 0 && civ.diplomacy.iVassalsSize > ((Game_Ages.Data_Ages)Game.gameAges.lAges.get(Game_Calendar.CURRENT_AGEID)).AI_CONQUER_OWN_VASSALS_IF_OVER && Game.oR.nextInt(100) < Game.aiValuesDiplomacy.AI_CONQUER_OWN_VASSALS_CHANCE) {
/* 137 */           for (int i = 0; i < civ.civNeighbors.civsSize; i++) {
/*     */             
/* 139 */             if (Game.getCiv(((CivilizationsNeighbors.CivNeighbor)civ.civNeighbors.civs.get(i)).civID).getPuppetOfCivID() == civID && !isCivAlly(civID, ((CivilizationsNeighbors.CivNeighbor)civ.civNeighbors.civs.get(i)).civID)) {
/* 140 */               possibleCivs.add(Integer.valueOf(((CivilizationsNeighbors.CivNeighbor)civ.civNeighbors.civs.get(i)).civID));
/*     */               
/* 142 */               conquerVassal = true;
/*     */             } 
/*     */           } 
/*     */         }
/*     */         
/* 147 */         if (!conquerVassal && 
/* 148 */           civ.civNeighbors.civsSize > 0) {
/* 149 */           for (int i = 0; i < civ.civNeighbors.civsSize; i++) {
/*     */             
/* 151 */             if (Game.getCiv(((CivilizationsNeighbors.CivNeighbor)civ.civNeighbors.civs.get(i)).civID).getPuppetOfCivID() == civID) {
/* 152 */               if (Game.oR.nextInt(100) < Game.aiValuesDiplomacy.AI_PREPARE_FOR_WAR_AGAINST_OWN_VASSAL_CHANCE && !isCivAlly(civID, ((CivilizationsNeighbors.CivNeighbor)civ.civNeighbors.civs.get(i)).civID)) {
/* 153 */                 possibleCivs.add(Integer.valueOf(((CivilizationsNeighbors.CivNeighbor)civ.civNeighbors.civs.get(i)).civID));
/*     */               } else {
/*     */                 
/* 156 */                 for (int j = 0; j < (Game.getCiv(((CivilizationsNeighbors.CivNeighbor)civ.civNeighbors.civs.get(i)).civID)).civNeighbors.civsSize; j++) {
/* 157 */                   if (((CivilizationsNeighbors.CivNeighbor)(Game.getCiv(((CivilizationsNeighbors.CivNeighbor)civ.civNeighbors.civs.get(i)).civID)).civNeighbors.civs.get(j)).civID != civID && 
/* 158 */                     !isCivAlly(civID, ((CivilizationsNeighbors.CivNeighbor)(Game.getCiv(((CivilizationsNeighbors.CivNeighbor)civ.civNeighbors.civs.get(i)).civID)).civNeighbors.civs.get(j)).civID) && 
/* 159 */                     !possibleCivs.contains(Integer.valueOf(((CivilizationsNeighbors.CivNeighbor)(Game.getCiv(((CivilizationsNeighbors.CivNeighbor)civ.civNeighbors.civs.get(i)).civID)).civNeighbors.civs.get(j)).civID))) {
/* 160 */                     possibleCivs.add(Integer.valueOf(((CivilizationsNeighbors.CivNeighbor)(Game.getCiv(((CivilizationsNeighbors.CivNeighbor)civ.civNeighbors.civs.get(i)).civID)).civNeighbors.civs.get(j)).civID));
/*     */                   }
/*     */                 }
/*     */               
/*     */               }
/*     */             
/*     */             }
/* 167 */             else if (!isCivAlly(civID, ((CivilizationsNeighbors.CivNeighbor)civ.civNeighbors.civs.get(i)).civID) && 
/* 168 */               !possibleCivs.contains(Integer.valueOf(((CivilizationsNeighbors.CivNeighbor)civ.civNeighbors.civs.get(i)).civID))) {
/* 169 */               possibleCivs.add(Integer.valueOf(((CivilizationsNeighbors.CivNeighbor)civ.civNeighbors.civs.get(i)).civID));
/*     */             } 
/*     */           } 
/*     */         }
/*     */       } 
/*     */ 
/*     */ 
/*     */       
/* 177 */       if (possibleCivs.isEmpty() && Game.oR.nextInt(100) < Game.aiValuesDiplomacy.AI_PREPARE_FOR_WAR_CLOSEST_CIV_CHANCE) {
/* 178 */         List<CivDistance> distance = new ArrayList<>();
/*     */         int i;
/* 180 */         for (i = 1; i < civID; i++) {
/* 181 */           if (Game.getCiv(i).getNumOfProvinces() > 0) {
/* 182 */             distance.add(new CivDistance(i, Game.getManhattanDistance_PercOfMax(civ.getCapitalProvinceID(), Game.getCiv(i).getCapitalProvinceID())));
/*     */           }
/*     */         } 
/*     */         
/* 186 */         for (i = civID + 1; i < Game.getCivsSize(); i++) {
/* 187 */           if (Game.getCiv(i).getNumOfProvinces() > 0) {
/* 188 */             distance.add(new CivDistance(i, Game.getManhattanDistance_PercOfMax(civ.getCapitalProvinceID(), Game.getCiv(i).getCapitalProvinceID())));
/*     */           }
/*     */         } 
/*     */         
/* 192 */         for (i = 0; !distance.isEmpty() && i < Game.aiValuesDiplomacy.AI_PREPARE_FOR_WAR_CLOSEST_CIV_CIVS_LIMIT; i++) {
/* 193 */           int bestID = 0;
/*     */           
/* 195 */           for (int j = 1, jSize = distance.size(); j < jSize; j++) {
/* 196 */             if (((CivDistance)distance.get(bestID)).distance > ((CivDistance)distance.get(j)).distance) {
/* 197 */               bestID = j;
/*     */             }
/*     */           } 
/*     */           
/* 201 */           if (!isCivAlly(civID, ((CivDistance)distance.get(bestID)).civID)) {
/* 202 */             possibleCivs.add(Integer.valueOf(((CivDistance)distance.get(bestID)).civID));
/*     */           } else {
/*     */             
/* 205 */             i--;
/*     */           } 
/*     */           
/* 208 */           distance.remove(bestID);
/*     */         } 
/*     */       } 
/*     */ 
/*     */ 
/*     */       
/* 214 */       if (!possibleCivs.isEmpty()) {
/* 215 */         for (int a = 0; a < Game.aiValuesDiplomacy.AI_PREPARE_FOR_WAR_CHECK_LIMIT && !possibleCivs.isEmpty() && 
/* 216 */           !civ.diplomacy.isAtWar(); a++) {
/*     */ 
/*     */ 
/*     */           
/* 220 */           int bestID = 0;
/* 221 */           int rand = Game.oR.nextInt(Game.aiValuesDiplomacy.AI_PREPARE_FOR_WAR_CHOOSE_WEAKEST_RANDOM_NUMBER);
/*     */           
/* 223 */           if (rand < Game.aiValuesDiplomacy.AI_PREPARE_FOR_WAR_CHOOSE_WEAKEST_CLOSEST_CIV_ALL_PROVINCES_CHANCE) {
/* 224 */             List<Float> distance = new ArrayList<>();
/* 225 */             int capitalProvinceID = Game.getCiv(civID).getCapitalProvinceID();
/*     */             int c;
/* 227 */             for (c = 0; c < possibleCivs.size(); c++) {
/* 228 */               float provincesDistance = 0.0F;
/*     */               
/* 230 */               Civilization civDistance = Game.getCiv(((Integer)possibleCivs.get(c)).intValue());
/*     */               
/* 232 */               for (int j = 0; j < civDistance.getNumOfProvinces(); j++) {
/* 233 */                 provincesDistance += Game.getManhattanDistance(capitalProvinceID, civDistance.getProvinceID(j));
/*     */               }
/*     */               
/* 236 */               distance.add(Float.valueOf(provincesDistance / civDistance.getNumOfProvinces()));
/*     */             } 
/*     */             
/* 239 */             for (c = 1; c < possibleCivs.size(); c++) {
/* 240 */               if (((Float)distance.get(bestID)).floatValue() > ((Float)distance.get(c)).floatValue()) {
/* 241 */                 bestID = c;
/*     */               }
/*     */             }
/*     */           
/* 245 */           } else if (rand < Game.aiValuesDiplomacy.AI_PREPARE_FOR_WAR_CHOOSE_WEAKEST_CLOSEST_CIV_CAPITAL_CHANCE) {
/* 246 */             float distance = Game.getManhattanDistance_PercOfMax(civ.getCapitalProvinceID(), Game.getCiv(((Integer)possibleCivs.get(bestID)).intValue()).getCapitalProvinceID());
/*     */             
/* 248 */             for (int c = 1; c < possibleCivs.size(); c++) {
/* 249 */               if (distance > Game.getManhattanDistance_PercOfMax(civ.getCapitalProvinceID(), Game.getCiv(((Integer)possibleCivs.get(c)).intValue()).getCapitalProvinceID())) {
/* 250 */                 distance = Game.getManhattanDistance_PercOfMax(civ.getCapitalProvinceID(), Game.getCiv(((Integer)possibleCivs.get(c)).intValue()).getCapitalProvinceID());
/* 251 */                 bestID = c;
/*     */               }
/*     */             
/*     */             } 
/* 255 */           } else if (rand < Game.aiValuesDiplomacy.AI_PREPARE_FOR_WAR_CHOOSE_WEAKEST_CIV_PROVINCES_CHANCE) {
/* 256 */             for (int c = 1; c < possibleCivs.size(); c++) {
/* 257 */               if (Game.getCiv(((Integer)possibleCivs.get(bestID)).intValue()).getNumOfProvinces() + Game.getCiv(Game.getCiv(((Integer)possibleCivs.get(bestID)).intValue()).getPuppetOfCivID()).getNumOfProvinces() > Game.getCiv(Game.getCiv(((Integer)possibleCivs.get(c)).intValue()).getPuppetOfCivID()).getNumOfProvinces() + Game.getCiv(((Integer)possibleCivs.get(c)).intValue()).getNumOfProvinces()) {
/* 258 */                 bestID = c;
/*     */               }
/*     */             }
/*     */           
/* 262 */           } else if (rand < Game.aiValuesDiplomacy.AI_PREPARE_FOR_WAR_CHOOSE_WEAKEST_CIV_MANPOWER_MAX_CHANCE) {
/* 263 */             for (int c = 1; c < possibleCivs.size(); c++) {
/* 264 */               if ((Game.getCiv(((Integer)possibleCivs.get(bestID)).intValue())).fManpowerMax + (Game.getCiv(Game.getCiv(((Integer)possibleCivs.get(bestID)).intValue()).getPuppetOfCivID())).fManpowerMax > (Game.getCiv(Game.getCiv(((Integer)possibleCivs.get(c)).intValue()).getPuppetOfCivID())).fManpowerMax + (Game.getCiv(((Integer)possibleCivs.get(c)).intValue())).fManpowerMax) {
/* 265 */                 bestID = c;
/*     */               }
/*     */             }
/*     */           
/* 269 */           } else if (rand < Game.aiValuesDiplomacy.AI_PREPARE_FOR_WAR_CHOOSE_WEAKEST_CIV_REGIMENTS_CHANCE) {
/* 270 */             for (int c = 1; c < possibleCivs.size(); c++) {
/* 271 */               if ((Game.getCiv(((Integer)possibleCivs.get(bestID)).intValue())).iRegiments + (Game.getCiv(Game.getCiv(((Integer)possibleCivs.get(bestID)).intValue()).getPuppetOfCivID())).iRegiments > (Game.getCiv(Game.getCiv(((Integer)possibleCivs.get(c)).intValue()).getPuppetOfCivID())).iRegiments + (Game.getCiv(((Integer)possibleCivs.get(c)).intValue())).iRegiments) {
/* 272 */                 bestID = c;
/*     */               }
/*     */             } 
/*     */           } else {
/*     */             
/* 277 */             bestID = Game.oR.nextInt(possibleCivs.size());
/*     */           } 
/*     */ 
/*     */           
/* 281 */           int onCivID = ((Integer)possibleCivs.get(bestID)).intValue();
/*     */           
/* 283 */           if ((Game.getCiv(civID)).diplomacy.haveNonAggressionPact(onCivID)) {
/* 284 */             civ.diplomacy.addDamageRelations(civID, onCivID);
/* 285 */             possibleCivs.remove(bestID);
/*     */ 
/*     */           
/*     */           }
/* 289 */           else if (!AI_DeclareWar.checkRegiments_ForWar(civID, onCivID)) {
/*     */ 
/*     */             
/* 292 */             possibleCivs.remove(bestID);
/*     */           }
/*     */           else {
/*     */             
/* 296 */             if (civ.diplomacy.getRelation(onCivID) <= GameValues.war.RELATIONS_TO_DECLARE_WAR && Game.oR.nextInt(100) < Game.aiValuesDiplomacy.AI_PREPARE_FOR_WAR_DECLARE_WAR_IMMEDIATELY_IF_POSSIBLE_CHANCE && 
/* 297 */               AI_DeclareWar.declareWar(civID, onCivID)) {
/* 298 */               civ.updateMilitaryLevel(Math.max(GameValues.war.AI_AT_WAR_MIN_MILITARY_LEVEL, Game.getCiv(civID).getMilitaryLevel()));
/* 299 */               possibleCivs.clear();
/*     */               
/*     */               return;
/*     */             } 
/*     */             
/* 304 */             if (civ.diplomacy.getRelation(onCivID) > GameValues.war.RELATIONS_TO_DECLARE_WAR * Game.aiValuesDiplomacy.AI_PREPARE_FOR_WAR_DECREASE_RELATIONS_MODIFIER) {
/* 305 */               civ.diplomacy.addDamageRelations(civID, onCivID);
/*     */             }
/*     */             
/* 308 */             if ((civ.diplomacy.getRelation(onCivID) > Game.aiValuesDiplomacy.AI_PREPARE_FOR_WAR_SEND_INSULT_IF_RELATIONS_OVER || Game.oR.nextInt(100) < Game.aiValuesDiplomacy.AI_PREPARE_FOR_WAR_SEND_INSULT_IF_RELATIONS_OVER_RANDOM_CHANCE) && 
/* 309 */               Game.oR.nextInt(100) < Game.aiValuesDiplomacy.AI_PREPARE_FOR_WAR_SEND_INSULT_CHANCE) {
/* 310 */               DiplomacyManager.sendInsult(civID, onCivID);
/*     */             }
/*     */ 
/*     */             
/* 314 */             if (civ.aiCivDiplomacy.addPrepareForWar(onCivID)) {
/* 315 */               Game.gameThread.addAI_SimpleTask(new Game.SimpleTask("update_ReorganizeArmiesAtPeace" + civID, civID)
/*     */                   {
/*     */                     public void update() {
/* 318 */                       Game.aiManager.update_ReorganizeArmiesAtPeace(this.id);
/*     */                     }
/*     */                   });
/*     */             }
/* 322 */             civ.updateMilitaryLevel(Math.max(GameValues.war.AI_AT_WAR_MIN_MILITARY_LEVEL, Game.getCiv(civID).getMilitaryLevel()));
/*     */             
/* 324 */             if (civ.aiCivDiplomacy.w.size() >= Game.aiValuesDiplomacy.AI_PREPARE_FOR_WAR_CIVS_LIMIT) {
/*     */               break;
/*     */             }
/*     */           } 
/*     */         } 
/*     */       }
/*     */       
/* 331 */       possibleCivs.clear();
/* 332 */     } catch (Exception ex) {
/* 333 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static boolean isCivAlly(int civID, int civB) {
/* 338 */     return (DiplomacyManager.isAlly_AllianceCheck(civID, civB) || 
/* 339 */       (Game.getCiv(civID)).diplomacy.haveNonAggressionPact(civB) || (Game.getCiv(civB)).diplomacy.haveNonAggressionPact(civID) || 
/* 340 */       (Game.getCiv(civID)).diplomacy.haveDefensivePact(civB) || (Game.getCiv(civB)).diplomacy.haveDefensivePact(civID));
/*     */   }
/*     */   
/*     */   public static List<Integer> getClosestCivs(int civID, int limit) {
/* 344 */     List<CivDistance> civs = new ArrayList<>();
/*     */     
/* 346 */     for (int i = 1; i < Game.getCivsSize(); i++) {
/* 347 */       if (Game.getCiv(i).getNumOfProvinces() > 0 && !DiplomacyManager.isAlly(civID, i)) {
/* 348 */         civs.add(new CivDistance(i, Game.getManhattanDistance(Game.getCiv(civID).getCapitalProvinceID(), Game.getCiv(i).getCapitalProvinceID())));
/*     */       }
/*     */     } 
/*     */     
/* 352 */     List<Integer> out = new ArrayList<>();
/*     */     
/* 354 */     while (!civs.isEmpty() && out.size() < limit) {
/* 355 */       int bestID = 0;
/*     */       
/* 357 */       for (int j = civs.size() - 1; j > 0; j--) {
/* 358 */         if (((CivDistance)civs.get(bestID)).distance > ((CivDistance)civs.get(j)).distance) {
/* 359 */           bestID = j;
/*     */         }
/*     */       } 
/*     */       
/* 363 */       out.add(Integer.valueOf(((CivDistance)civs.get(bestID)).civID));
/* 364 */       civs.remove(bestID);
/*     */     } 
/*     */     
/* 367 */     return out;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static void buildScoreManpower(int civID, int civB) {
/* 373 */     if (Game.getCiv(civB).getNumOfProvinces() > 0) {
/* 374 */       (Game.getCiv(civB)).aiScore = (float)((Game.getCiv(civID)).fManpowerMax / (Game.getCiv(civB)).fManpowerMax);
/*     */     } else {
/*     */       
/* 377 */       (Game.getCiv(civB)).aiScore = 999876.0F;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static boolean differentGovernment(int civA, int civB) {
/* 384 */     return (Game.getCiv(civA).getIdeologyID() != Game.getCiv(civB).getIdeologyID());
/*     */   }
/*     */   
/*     */   public static boolean differentReligion(int civA, int civB) {
/* 388 */     return (Game.getCiv(civA).getReligionID() != Game.getCiv(civB).getReligionID());
/*     */   }
/*     */ 
/*     */   
/*     */   public static class CivDistance
/*     */   {
/*     */     public int civID;
/*     */     public float distance;
/*     */     
/*     */     public CivDistance(int civID, float distance) {
/* 398 */       this.civID = civID;
/* 399 */       this.distance = distance;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\AI\Diplomacy\AI_PrepareForWar.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */