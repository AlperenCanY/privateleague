/*     */ package aoc.kingdoms.lukasz.map.war;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_Players;
/*     */ import aoc.kingdoms.lukasz.map.PeaceTreaty;
/*     */ import aoc.kingdoms.lukasz.map.civilization.Civilization;
/*     */ import aoc.kingdoms.lukasz.map.diplomacy.DiplomacyManager;
/*     */ import aoc.kingdoms.lukasz.map.province.ProvinceBorderManager;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class War
/*     */ {
/*     */   public String key;
/*  20 */   public int iWarTurnID = 0;
/*  21 */   public int lastFight_TurnID = 0;
/*     */   
/*  23 */   public float warScore = 0.0F;
/*     */   
/*  25 */   public float warScoreFromBattles = 0.0F;
/*  26 */   public float warScoreFromOccupiedProvinces = 0.0F;
/*  27 */   public float tickingWarScore = 0.0F;
/*     */   
/*  29 */   public List<WarCivilization> lAggressors = new ArrayList<>();
/*  30 */   public List<WarCivilization> lDefenders = new ArrayList<>();
/*     */   
/*     */   public boolean conquerVassal = false;
/*     */   
/*     */   public boolean isCoalition = false;
/*     */ 
/*     */   
/*     */   public War() {}
/*     */   
/*     */   public War(int nAggressor, int nDefender, String tKey, boolean conquerVassal, boolean isCoalition) {
/*  40 */     this.key = tKey;
/*  41 */     this.iWarTurnID = Game_Calendar.TURN_ID;
/*  42 */     this.lastFight_TurnID = Game_Calendar.TURN_ID;
/*     */     
/*  44 */     this.warScore = 0.0F;
/*     */     
/*  46 */     this.conquerVassal = conquerVassal;
/*  47 */     this.isCoalition = isCoalition;
/*     */     
/*  49 */     addAggressor(nAggressor);
/*  50 */     addDefender(nDefender);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void updateWars_TickingWarScore() {
/*  56 */     float tTickingWarScore = (this.warScoreFromOccupiedProvinces + this.warScoreFromBattles) * GameValues.war.TICKING_WAR_SCORE_EACH_MONTH;
/*     */     
/*  58 */     if (tTickingWarScore > 0.0F) {
/*  59 */       tTickingWarScore *= 1.0F + Game.getCiv(((WarCivilization)this.lDefenders.get(0)).iCivID).getWarWeariness() / 100.0F;
/*     */     } else {
/*     */       
/*  62 */       tTickingWarScore *= 1.0F + Game.getCiv(((WarCivilization)this.lAggressors.get(0)).iCivID).getWarWeariness() / 100.0F;
/*     */     } 
/*     */     
/*  65 */     if (tTickingWarScore > 0.0F) {
/*  66 */       if (this.tickingWarScore + tTickingWarScore > GameValues.war.TICKING_WAR_SCORE_LIMIT) {
/*  67 */         tTickingWarScore = Math.max(0.0F, GameValues.war.TICKING_WAR_SCORE_LIMIT - this.tickingWarScore);
/*     */       
/*     */       }
/*     */     }
/*  71 */     else if (this.tickingWarScore + tTickingWarScore < -GameValues.war.TICKING_WAR_SCORE_LIMIT) {
/*  72 */       tTickingWarScore = -Math.max(0.0F, GameValues.war.TICKING_WAR_SCORE_LIMIT + this.tickingWarScore);
/*     */     } 
/*     */ 
/*     */     
/*  76 */     this.warScore += tTickingWarScore;
/*  77 */     this.tickingWarScore += tTickingWarScore;
/*     */     
/*  79 */     if (this.warScore > 0.0F && this.tickingWarScore < 0.0F) {
/*  80 */       this.warScore -= this.tickingWarScore;
/*  81 */       this.tickingWarScore = 0.0F;
/*     */     }
/*  83 */     else if (this.warScore < 0.0F && this.tickingWarScore > 0.0F) {
/*  84 */       this.warScore += this.tickingWarScore;
/*  85 */       this.tickingWarScore = 0.0F;
/*     */     } 
/*     */   }
/*     */   
/*     */   public final void updateWars_AllProvincesOccupied() {
/*  90 */     boolean allOccupied = true;
/*  91 */     Civilization civDef = Game.getCiv(((WarCivilization)this.lDefenders.get(0)).iCivID);
/*     */     
/*  93 */     for (int i = 0; i < civDef.getNumOfProvinces(); i++) {
/*  94 */       if (Game.getProvinceData(civDef.getProvinceID(i)).getOccupiedByCivID() == 0) {
/*  95 */         allOccupied = false;
/*     */         
/*     */         break;
/*     */       } 
/*     */     } 
/* 100 */     if (allOccupied) {
/* 101 */       this.tickingWarScore += GameValues.war.TICKING_WAR_SCORE_IF_ALL_PROVINCES_OCCUPIED;
/* 102 */       this.warScore += GameValues.war.TICKING_WAR_SCORE_IF_ALL_PROVINCES_OCCUPIED;
/*     */       
/*     */       return;
/*     */     } 
/* 106 */     allOccupied = true;
/* 107 */     Civilization civAgr = Game.getCiv(((WarCivilization)this.lAggressors.get(0)).iCivID);
/*     */     
/* 109 */     for (int j = 0; j < civAgr.getNumOfProvinces(); j++) {
/* 110 */       if (Game.getProvinceData(civAgr.getProvinceID(j)).getOccupiedByCivID() == 0) {
/* 111 */         allOccupied = false;
/*     */         
/*     */         break;
/*     */       } 
/*     */     } 
/* 116 */     if (allOccupied) {
/* 117 */       this.tickingWarScore -= GameValues.war.TICKING_WAR_SCORE_IF_ALL_PROVINCES_OCCUPIED;
/* 118 */       this.warScore -= GameValues.war.TICKING_WAR_SCORE_IF_ALL_PROVINCES_OCCUPIED;
/*     */       return;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void addWarScore(float nWarScore, int civA, int civB) {
/* 126 */     this.warScore += addWarScore_ValueToAdd(nWarScore, civA, civB);
/*     */   }
/*     */   
/*     */   public final void addWarScore_Just(float nWarScore) {
/* 130 */     this.warScore += nWarScore;
/*     */   }
/*     */   
/*     */   public final float addWarScore_ValueToAdd(float nWarScore, int civA, int civB) {
/* 134 */     if ((civA == ((WarCivilization)this.lAggressors.get(0)).iCivID && civB == ((WarCivilization)this.lDefenders.get(0)).iCivID) || (civB == ((WarCivilization)this.lAggressors.get(0)).iCivID && civA == ((WarCivilization)this.lDefenders.get(0)).iCivID)) {
/* 135 */       return nWarScore;
/*     */     }
/*     */ 
/*     */     
/* 139 */     return nWarScore * GameValues.war.WAR_SCORE_ALLIES;
/*     */   }
/*     */ 
/*     */   
/*     */   public final float addWarScore_ValueToAdd_Province(float nWarScore, int civA, int civB, int provinceID) {
/* 144 */     if ((civA == ((WarCivilization)this.lAggressors.get(0)).iCivID && civB == ((WarCivilization)this.lDefenders.get(0)).iCivID) || (civB == ((WarCivilization)this.lAggressors.get(0)).iCivID && civA == ((WarCivilization)this.lDefenders.get(0)).iCivID) || Game.getProvince(provinceID).getCivID() == ((WarCivilization)this.lDefenders.get(0)).iCivID || Game.getProvince(provinceID).getCivID() == ((WarCivilization)this.lAggressors.get(0)).iCivID) {
/* 145 */       return nWarScore;
/*     */     }
/*     */ 
/*     */     
/* 149 */     return nWarScore * GameValues.war.WAR_SCORE_ALLIES;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void loadSave_AddInWar() {
/*     */     int i;
/* 156 */     for (i = 0; i < this.lDefenders.size(); i++) {
/* 157 */       (Game.getCiv(((WarCivilization)this.lDefenders.get(i)).iCivID)).diplomacy.addWar(this.key, ((WarCivilization)this.lDefenders.get(i)).iCivID);
/*     */     }
/*     */     
/* 160 */     for (i = 0; i < this.lAggressors.size(); i++)
/* 161 */       (Game.getCiv(((WarCivilization)this.lAggressors.get(i)).iCivID)).diplomacy.addWar(this.key, ((WarCivilization)this.lAggressors.get(i)).iCivID); 
/*     */   }
/*     */   
/*     */   public final void addAggressor(int nCivID) {
/*     */     int i;
/* 166 */     for (i = 0; i < this.lDefenders.size(); i++) {
/* 167 */       if (((WarCivilization)this.lDefenders.get(i)).iCivID == nCivID) {
/*     */         return;
/*     */       }
/*     */     } 
/*     */     
/* 172 */     for (i = 0; i < this.lAggressors.size(); i++) {
/* 173 */       if (((WarCivilization)this.lAggressors.get(i)).iCivID == nCivID) {
/*     */         return;
/*     */       }
/*     */     } 
/*     */     
/* 178 */     this.lAggressors.add(new WarCivilization(nCivID));
/* 179 */     (Game.getCiv(nCivID)).diplomacy.addWar(this.key, nCivID);
/*     */     
/* 181 */     if (nCivID == Game.player.iCivID) {
/* 182 */       Game.player.playerStats.numOfWars++;
/* 183 */       Game.stats.civStats.nw++;
/*     */     } 
/*     */     
/* 186 */     (Game.getCiv(nCivID)).eventsData3.addNumOfWars(1);
/*     */     
/* 188 */     for (i = 0; i < this.lDefenders.size(); i++) {
/* 189 */       if (!DiplomacyManager.isAtWar(nCivID, ((WarCivilization)this.lDefenders.get(i)).iCivID)) {
/* 190 */         DiplomacyManager.declareWar_UpdateRelation(((WarCivilization)this.lDefenders.get(i)).iCivID, nCivID);
/*     */       }
/*     */     } 
/*     */     
/* 194 */     if (this.lAggressors.size() > 1 && 
/* 195 */       Game.getCiv(nCivID).getPuppetOfCivID() == ((WarCivilization)this.lAggressors.get(0)).iCivID && !DiplomacyManager.isAlly_AllianceCheck(Game.getCiv(nCivID).getPuppetOfCivID(), ((WarCivilization)this.lAggressors.get(0)).iCivID)) {
/* 196 */       (Game.getCiv(((WarCivilization)this.lAggressors.get(0)).iCivID)).diplomacy.setLibertyDesire_Change(nCivID, GameValues.vassal.LIBERTY_DESIRE_LORD_CALL_TO_WAR);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public final void removeAggressor(int nCivID) {
/* 202 */     for (int i = 0; i < this.lAggressors.size(); i++) {
/* 203 */       if (((WarCivilization)this.lAggressors.get(i)).iCivID == nCivID) {
/* 204 */         this.lAggressors.remove(i);
/*     */         return;
/*     */       } 
/*     */     } 
/*     */   }
/*     */   public final void addDefender(int nCivID) {
/*     */     int i;
/* 211 */     for (i = 0; i < this.lDefenders.size(); i++) {
/* 212 */       if (((WarCivilization)this.lDefenders.get(i)).iCivID == nCivID) {
/*     */         return;
/*     */       }
/*     */     } 
/*     */     
/* 217 */     for (i = 0; i < this.lAggressors.size(); i++) {
/* 218 */       if (((WarCivilization)this.lAggressors.get(i)).iCivID == nCivID) {
/*     */         return;
/*     */       }
/*     */     } 
/*     */     
/* 223 */     this.lDefenders.add(new WarCivilization(nCivID));
/* 224 */     (Game.getCiv(nCivID)).diplomacy.addWar(this.key, nCivID);
/*     */     
/* 226 */     if (nCivID == Game.player.iCivID) {
/* 227 */       Game.player.playerStats.numOfWars++;
/* 228 */       Game.stats.civStats.nw++;
/*     */     } 
/*     */     
/* 231 */     (Game.getCiv(nCivID)).eventsData3.addNumOfWars(1);
/*     */     
/* 233 */     for (i = 0; i < this.lAggressors.size(); i++) {
/* 234 */       if (!DiplomacyManager.isAtWar(nCivID, ((WarCivilization)this.lAggressors.get(i)).iCivID)) {
/* 235 */         DiplomacyManager.declareWar_UpdateRelation(((WarCivilization)this.lAggressors.get(i)).iCivID, nCivID);
/*     */       }
/*     */     } 
/*     */     
/* 239 */     if (this.lDefenders.size() > 1 && 
/* 240 */       Game.getCiv(nCivID).getPuppetOfCivID() == ((WarCivilization)this.lDefenders.get(0)).iCivID && !DiplomacyManager.isAlly_AllianceCheck(Game.getCiv(nCivID).getPuppetOfCivID(), ((WarCivilization)this.lDefenders.get(0)).iCivID)) {
/* 241 */       (Game.getCiv(((WarCivilization)this.lDefenders.get(0)).iCivID)).diplomacy.setLibertyDesire_Change(nCivID, GameValues.vassal.LIBERTY_DESIRE_LORD_CALL_TO_WAR);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public final void removeDefender(int nCivID) {
/* 247 */     for (int i = 0; i < this.lDefenders.size(); i++) {
/* 248 */       if (((WarCivilization)this.lDefenders.get(i)).iCivID == nCivID) {
/* 249 */         this.lDefenders.remove(i);
/*     */         return;
/*     */       } 
/*     */     } 
/*     */   }
/*     */   public final void removeCiv(int nCivID) {
/*     */     int i;
/* 256 */     for (i = 0; i < this.lDefenders.size(); i++) {
/* 257 */       if (((WarCivilization)this.lDefenders.get(i)).iCivID == nCivID) {
/* 258 */         this.lDefenders.remove(i);
/*     */         
/*     */         return;
/*     */       } 
/*     */     } 
/* 263 */     for (i = 0; i < this.lAggressors.size(); i++) {
/* 264 */       if (((WarCivilization)this.lAggressors.get(i)).iCivID == nCivID) {
/* 265 */         this.lAggressors.remove(i);
/*     */         return;
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final boolean isAggressor(int iCivID) {
/* 274 */     for (int i = 0; i < this.lAggressors.size(); i++) {
/* 275 */       if (((WarCivilization)this.lAggressors.get(i)).iCivID == iCivID) {
/* 276 */         return true;
/*     */       }
/*     */     } 
/*     */     
/* 280 */     return false;
/*     */   }
/*     */   
/*     */   public final boolean isDefender(int iCivID) {
/* 284 */     for (int i = 0; i < this.lDefenders.size(); i++) {
/* 285 */       if (((WarCivilization)this.lDefenders.get(i)).iCivID == iCivID) {
/* 286 */         return true;
/*     */       }
/*     */     } 
/*     */     
/* 290 */     return false;
/*     */   }
/*     */   
/*     */   public final boolean areInThisWar(int iCivA, int iCivB) {
/* 294 */     if (isAggressor(iCivA) && isDefender(iCivB)) {
/* 295 */       return true;
/*     */     }
/*     */     
/* 298 */     if (isAggressor(iCivB) && isDefender(iCivA)) {
/* 299 */       return true;
/*     */     }
/*     */     
/* 302 */     return false;
/*     */   }
/*     */   
/*     */   public final boolean isInThisWar(int iCivA) {
/* 306 */     if (isAggressor(iCivA) || isDefender(iCivA)) {
/* 307 */       return true;
/*     */     }
/*     */     
/* 310 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void peaceTreaty() {
/* 316 */     boolean updatePlayer = isInThisWar(Game.player.iCivID);
/*     */     
/* 318 */     (Game.getCiv(((WarCivilization)this.lDefenders.get(0)).iCivID)).diplomacy.addTruce(((WarCivilization)this.lAggressors.get(0)).iCivID, Game_Calendar.TURN_ID + GameValues.peace.PEACE_WAR_DAYS);
/* 319 */     (Game.getCiv(((WarCivilization)this.lAggressors.get(0)).iCivID)).diplomacy.addTruce(((WarCivilization)this.lDefenders.get(0)).iCivID, Game_Calendar.TURN_ID + GameValues.peace.PEACE_WAR_DAYS);
/*     */     int i;
/* 321 */     for (i = this.lAggressors.size() - 1; i > 0; i--) {
/* 322 */       (Game.getCiv(((WarCivilization)this.lDefenders.get(0)).iCivID)).diplomacy.addTruce(((WarCivilization)this.lAggressors.get(i)).iCivID, Game_Calendar.TURN_ID + GameValues.peace.PEACE_WAR_DAYS);
/* 323 */       (Game.getCiv(((WarCivilization)this.lAggressors.get(i)).iCivID)).diplomacy.addTruce(((WarCivilization)this.lDefenders.get(0)).iCivID, Game_Calendar.TURN_ID + GameValues.peace.PEACE_WAR_DAYS);
/*     */     } 
/*     */     
/* 326 */     for (i = this.lDefenders.size() - 1; i > 0; i--) {
/* 327 */       (Game.getCiv(((WarCivilization)this.lAggressors.get(0)).iCivID)).diplomacy.addTruce(((WarCivilization)this.lDefenders.get(i)).iCivID, Game_Calendar.TURN_ID + GameValues.peace.PEACE_WAR_DAYS);
/* 328 */       (Game.getCiv(((WarCivilization)this.lDefenders.get(i)).iCivID)).diplomacy.addTruce(((WarCivilization)this.lAggressors.get(0)).iCivID, Game_Calendar.TURN_ID + GameValues.peace.PEACE_WAR_DAYS);
/*     */     } 
/*     */     
/* 331 */     Game.battleManager.stopAllBattles_PeaceTreaty(this.key);
/*     */ 
/*     */     
/*     */     try {
/* 335 */       for (i = this.lAggressors.size() - 1; i >= 0; i--) {
/* 336 */         Civilization civ = Game.getCiv(((WarCivilization)this.lAggressors.get(i)).iCivID);
/*     */         
/* 338 */         if (!M_Players.isPlayer(civ.getCivID()))
/*     */         {
/*     */ 
/*     */           
/* 342 */           for (int j = civ.getMoveUnitsSize() - 1; j >= 0; j--) {
/* 343 */             int toCivID = Game.getProvince(civ.getMoveUnits(j).getToProvinceLastID()).getCivID();
/*     */             
/* 345 */             for (int k = this.lDefenders.size() - 1; k >= 0; k--) {
/* 346 */               if (((WarCivilization)this.lDefenders.get(k)).iCivID == toCivID) {
/* 347 */                 civ.removeMove(j);
/*     */                 break;
/*     */               } 
/*     */             } 
/*     */           } 
/*     */         }
/*     */       } 
/* 354 */       for (i = this.lDefenders.size() - 1; i >= 0; i--) {
/* 355 */         Civilization civ = Game.getCiv(((WarCivilization)this.lDefenders.get(i)).iCivID);
/*     */         
/* 357 */         if (!M_Players.isPlayer(civ.getCivID()))
/*     */         {
/*     */ 
/*     */           
/* 361 */           for (int j = civ.getMoveUnitsSize() - 1; j >= 0; j--) {
/* 362 */             int toCivID = Game.getProvince(civ.getMoveUnits(j).getToProvinceLastID()).getCivID();
/*     */             
/* 364 */             for (int k = this.lAggressors.size() - 1; k >= 0; k--) {
/* 365 */               if (((WarCivilization)this.lAggressors.get(k)).iCivID == toCivID) {
/* 366 */                 civ.removeMove(j);
/*     */                 break;
/*     */               } 
/*     */             } 
/*     */           }  } 
/*     */       } 
/* 372 */     } catch (Exception ex) {
/* 373 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */     
/* 376 */     for (i = this.lAggressors.size() - 1; i >= 0; i--) {
/* 377 */       for (int j = this.lDefenders.size() - 1; j >= 0; j--) {
/*     */         try {
/* 379 */           DiplomacyManager.declareWar_UpdateRelation_Peace(((WarCivilization)this.lAggressors.get(i)).iCivID, ((WarCivilization)this.lDefenders.get(j)).iCivID, this.key);
/*     */           
/* 381 */           retakeOccupiedProvinces(((WarCivilization)this.lAggressors.get(i)).iCivID, ((WarCivilization)this.lDefenders.get(j)).iCivID);
/* 382 */           retakeOccupiedProvinces(((WarCivilization)this.lDefenders.get(j)).iCivID, ((WarCivilization)this.lAggressors.get(i)).iCivID);
/*     */           
/* 384 */           if (((WarCivilization)this.lAggressors.get(i)).iCivID == Game.player.iCivID) {
/* 385 */             Game.getCiv(((WarCivilization)this.lDefenders.get(j)).iCivID).updateArmyImgID();
/*     */           }
/* 387 */           else if (((WarCivilization)this.lDefenders.get(j)).iCivID == Game.player.iCivID) {
/* 388 */             Game.getCiv(((WarCivilization)this.lAggressors.get(i)).iCivID).updateArmyImgID();
/*     */           } 
/* 390 */         } catch (Exception ex) {
/* 391 */           CFG.exceptionStack(ex);
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/* 396 */     for (i = this.lAggressors.size() - 1; i >= 0; i--) {
/* 397 */       if (Game.getCiv(((WarCivilization)this.lAggressors.get(i)).iCivID).getNumOfProvinces() <= 0) {
/* 398 */         Game.getCiv(((WarCivilization)this.lAggressors.get(i)).iCivID).removeAllArmies();
/*     */       }
/*     */       else {
/*     */         
/* 402 */         PeaceTreaty.moveAllArmiesToOwnTerritory(((WarCivilization)this.lAggressors.get(i)).iCivID);
/*     */         
/* 404 */         if (!M_Players.isPlayer(((WarCivilization)this.lAggressors.get(i)).iCivID) && !(Game.getCiv(((WarCivilization)this.lAggressors.get(i)).iCivID)).diplomacy.isAtWar()) {
/* 405 */           Game.gameThread.addAI_SimpleTask(new Game.SimpleTask("update_ReorganizeArmiesAtPeace" + ((WarCivilization)this.lAggressors.get(i)).iCivID, ((WarCivilization)this.lAggressors.get(i)).iCivID)
/*     */               {
/*     */                 public void update()
/*     */                 {
/* 409 */                   Game.aiManager.update_ReorganizeArmiesAtPeace(this.id);
/*     */                 }
/*     */               });
/*     */         }
/*     */       } 
/*     */     } 
/*     */     
/* 416 */     for (i = this.lDefenders.size() - 1; i >= 0; i--) {
/* 417 */       if (Game.getCiv(((WarCivilization)this.lDefenders.get(i)).iCivID).getNumOfProvinces() <= 0) {
/* 418 */         Game.getCiv(((WarCivilization)this.lDefenders.get(i)).iCivID).removeAllArmies();
/*     */       }
/*     */       else {
/*     */         
/* 422 */         PeaceTreaty.moveAllArmiesToOwnTerritory(((WarCivilization)this.lDefenders.get(i)).iCivID);
/*     */       } 
/*     */       
/* 425 */       if (!M_Players.isPlayer(((WarCivilization)this.lDefenders.get(i)).iCivID) && !(Game.getCiv(((WarCivilization)this.lDefenders.get(i)).iCivID)).diplomacy.isAtWar()) {
/* 426 */         Game.gameThread.addAI_SimpleTask(new Game.SimpleTask("update_ReorganizeArmiesAtPeace" + ((WarCivilization)this.lDefenders.get(i)).iCivID, ((WarCivilization)this.lDefenders.get(i)).iCivID)
/*     */             {
/*     */               public void update()
/*     */               {
/* 430 */                 Game.aiManager.update_ReorganizeArmiesAtPeace(this.id);
/*     */               }
/*     */             });
/*     */       }
/*     */     } 
/*     */     
/* 436 */     this.lAggressors.clear();
/* 437 */     this.lDefenders.clear();
/*     */     
/* 439 */     if (updatePlayer && 
/* 440 */       GameValues.provinceBorderWar.ENABLE_WAR_BORDER) {
/* 441 */       Game.addSimpleTask(new Game.SimpleTask("updateProvinceBorder")
/*     */           {
/*     */             public void update() {
/* 444 */               ProvinceBorderManager.updateProvinceBorder();
/*     */             }
/*     */           });
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public final void retakeOccupiedProvinces(int iCivA, int iCivB) {
/* 452 */     for (int i = 0; i < Game.getCiv(iCivA).getNumOfProvinces(); i++) {
/* 453 */       if (Game.getProvince(Game.getCiv(iCivA).getProvinceID(i)).isOccupied() && 
/* 454 */         Game.getProvinceData(Game.getCiv(iCivA).getProvinceID(i)).getOccupiedByCivID() == iCivB) {
/* 455 */         Game.getProvince(Game.getCiv(iCivA).getProvinceID(i)).retakeOccupiedProvince_Peace();
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void addCasualties(int iCivID, int iCasualties) {
/* 464 */     this.lastFight_TurnID = Game_Calendar.TURN_ID;
/*     */     int i;
/* 466 */     for (i = 0; i < this.lDefenders.size(); i++) {
/* 467 */       if (((WarCivilization)this.lDefenders.get(i)).iCivID == iCivID) {
/* 468 */         ((WarCivilization)this.lDefenders.get(i)).iCasualties += iCasualties;
/*     */         
/*     */         return;
/*     */       } 
/*     */     } 
/* 473 */     for (i = 0; i < this.lAggressors.size(); i++) {
/* 474 */       if (((WarCivilization)this.lAggressors.get(i)).iCivID == iCivID) {
/* 475 */         ((WarCivilization)this.lAggressors.get(i)).iCasualties += iCasualties;
/*     */         return;
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public int getWarScore_Side(int iCivID) {
/* 484 */     if (isAggressor(iCivID)) {
/* 485 */       return -1;
/*     */     }
/*     */     
/* 488 */     return 1;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final int getCasualties_Aggressors() {
/* 494 */     int out = 0;
/*     */     
/* 496 */     for (int i = 0; i < this.lAggressors.size(); i++) {
/* 497 */       out += ((WarCivilization)this.lAggressors.get(i)).iCasualties;
/*     */     }
/*     */     
/* 500 */     return out;
/*     */   }
/*     */   
/*     */   public final int getCasualties_Defenders() {
/* 504 */     int out = 0;
/*     */     
/* 506 */     for (int i = 0; i < this.lDefenders.size(); i++) {
/* 507 */       out += ((WarCivilization)this.lDefenders.get(i)).iCasualties;
/*     */     }
/*     */     
/* 510 */     return out;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isWarLeader(int civID) {
/* 516 */     return (((WarCivilization)this.lAggressors.get(0)).iCivID == civID || ((WarCivilization)this.lDefenders.get(0)).iCivID == civID);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void updateCapitalProvinceID() {
/*     */     try {
/* 523 */       for (int i = this.lDefenders.size() - 1; i >= 0; i--) {
/* 524 */         if (Game.getCiv(((WarCivilization)this.lDefenders.get(i)).iCivID).getCapitalProvinceID() < 0) {
/* 525 */           Game.getCiv(((WarCivilization)this.lDefenders.get(i)).iCivID).moveCapital_ToLargestProvince();
/*     */         }
/* 527 */         else if (Game.getProvince(Game.getCiv(((WarCivilization)this.lDefenders.get(i)).iCivID).getCapitalProvinceID()).getCivID() != ((WarCivilization)this.lDefenders.get(i)).iCivID) {
/* 528 */           Game.getCiv(((WarCivilization)this.lDefenders.get(i)).iCivID).moveCapital_ToLargestProvince();
/*     */         } 
/*     */       } 
/* 531 */     } catch (Exception ex) {
/* 532 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */     
/*     */     try {
/* 536 */       for (int i = this.lAggressors.size() - 1; i >= 0; i--) {
/* 537 */         if (Game.getCiv(((WarCivilization)this.lAggressors.get(i)).iCivID).getCapitalProvinceID() < 0) {
/* 538 */           Game.getCiv(((WarCivilization)this.lAggressors.get(i)).iCivID).moveCapital_ToLargestProvince();
/*     */         }
/* 540 */         else if (Game.getProvince(Game.getCiv(((WarCivilization)this.lAggressors.get(i)).iCivID).getCapitalProvinceID()).getCivID() != ((WarCivilization)this.lAggressors.get(i)).iCivID) {
/* 541 */           Game.getCiv(((WarCivilization)this.lAggressors.get(i)).iCivID).moveCapital_ToLargestProvince();
/*     */         } 
/*     */       } 
/* 544 */     } catch (Exception ex) {
/* 545 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\map\war\War.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */