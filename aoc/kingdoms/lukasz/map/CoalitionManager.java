/*     */ package aoc.kingdoms.lukasz.map;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_Players;
/*     */ import aoc.kingdoms.lukasz.jakowski.zOther.Point_XY;
/*     */ import aoc.kingdoms.lukasz.map.civilization.Civilization;
/*     */ import aoc.kingdoms.lukasz.map.civilization.CivilizationsNeighbors;
/*     */ import aoc.kingdoms.lukasz.map.diplomacy.DiplomacyManager;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ public class CoalitionManager
/*     */ {
/*     */   public static final void updateCreateCoalition() {
/*  18 */     for (int i = 1 + Game_Calendar.TURN_ID % GameValues.gameUpdate.GAME_UPDATE_COALITION; i < Game.getCivsSize(); i += GameValues.gameUpdate.GAME_UPDATE_COALITION) {
/*  19 */       if (Game.getCiv(i).getNumOfProvinces() > 0) {
/*     */         try {
/*  21 */           updateCreateCoalition(i);
/*  22 */         } catch (Exception ex) {
/*  23 */           CFG.exceptionStack(ex);
/*     */         } 
/*     */       }
/*     */     } 
/*     */   }
/*     */   
/*     */   public static final void updateCreateCoalition(int civID) {
/*  30 */     if (Game.getCiv(civID).getAggressiveExpansion() > GameValues.aggressiveExpansion.START_COALITION_IF_AE_OVER) {
/*  31 */       if (civID == Game.player.iCivID) {
/*  32 */         if (Game.difficultyID >= GameValues.difficulty.NORMAL_ID) {
/*  33 */           createCoalition(civID);
/*     */         }
/*     */       } else {
/*     */         
/*  37 */         createCoalition(civID);
/*     */       } 
/*     */     }
/*     */   }
/*     */   
/*     */   public static void createCoalition(int againstCivID) {
/*  43 */     List<Integer> possibleCivs = new ArrayList<>();
/*  44 */     List<Point_XY> militaryAccess = new ArrayList<>();
/*     */     
/*  46 */     Civilization civ = Game.getCiv(againstCivID);
/*     */     
/*  48 */     int numOfRegiments = 0;
/*     */     
/*  50 */     for (int i = 0; i < civ.civNeighbors.civsSize; i++) {
/*  51 */       int neighbor = ((CivilizationsNeighbors.CivNeighbor)civ.civNeighbors.civs.get(i)).civID;
/*     */       
/*  53 */       if (!DiplomacyManager.isAlly(againstCivID, neighbor) && !(Game.getCiv(againstCivID)).diplomacy.haveDefensivePact(neighbor) && !DiplomacyManager.isAtWar(againstCivID, neighbor) && 
/*  54 */         !possibleCivs.contains(Integer.valueOf(neighbor))) {
/*  55 */         possibleCivs.add(Integer.valueOf(neighbor));
/*  56 */         numOfRegiments += (Game.getCiv(neighbor)).iRegiments;
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/*  61 */     if (!possibleCivs.isEmpty()) {
/*     */       
/*  63 */       List<Integer> alliesDefenders = DiplomacyManager.declareWar_AlliesDefender(againstCivID, ((Integer)possibleCivs.get(0)).intValue());
/*     */       
/*  65 */       int regimentsB = (Game.getCiv(againstCivID)).iRegiments;
/*     */       
/*     */       try {
/*  68 */         for (int j = alliesDefenders.size() - 1; j >= 0; j--) {
/*  69 */           regimentsB += Game.getCiv(((Integer)alliesDefenders.get(j)).intValue()).getArmyRegimentSize();
/*     */         }
/*  71 */       } catch (Exception ex) {
/*  72 */         CFG.exceptionStack(ex);
/*     */       } 
/*     */ 
/*     */       
/*  76 */       if (numOfRegiments < regimentsB * GameValues.aggressiveExpansion.COALITION_ARMY_OVER_PERC) {
/*  77 */         for (int j = 0; j < civ.civNeighbors.civsSize; j++) {
/*  78 */           int neighbor = ((CivilizationsNeighbors.CivNeighbor)civ.civNeighbors.civs.get(j)).civID;
/*     */           
/*  80 */           for (int k = 0; k < (Game.getCiv(neighbor)).civNeighbors.civsSize; k++) {
/*  81 */             if (!DiplomacyManager.isAlly(againstCivID, ((CivilizationsNeighbors.CivNeighbor)(Game.getCiv(neighbor)).civNeighbors.civs.get(k)).civID) && !(Game.getCiv(againstCivID)).diplomacy.haveDefensivePact(((CivilizationsNeighbors.CivNeighbor)(Game.getCiv(neighbor)).civNeighbors.civs.get(k)).civID) && !DiplomacyManager.isAtWar(againstCivID, ((CivilizationsNeighbors.CivNeighbor)(Game.getCiv(neighbor)).civNeighbors.civs.get(k)).civID) && 
/*  82 */               againstCivID != ((CivilizationsNeighbors.CivNeighbor)(Game.getCiv(neighbor)).civNeighbors.civs.get(k)).civID && !possibleCivs.contains((Game.getCiv(neighbor)).civNeighbors.civs.get(k))) {
/*  83 */               possibleCivs.add(Integer.valueOf(((CivilizationsNeighbors.CivNeighbor)(Game.getCiv(neighbor)).civNeighbors.civs.get(k)).civID));
/*     */               
/*  85 */               numOfRegiments += (Game.getCiv(((CivilizationsNeighbors.CivNeighbor)(Game.getCiv(neighbor)).civNeighbors.civs.get(k)).civID)).iRegiments;
/*     */               
/*  87 */               militaryAccess.add(new Point_XY(((CivilizationsNeighbors.CivNeighbor)(Game.getCiv(neighbor)).civNeighbors.civs.get(k)).civID, neighbor));
/*     */               
/*  89 */               if (numOfRegiments > regimentsB * GameValues.aggressiveExpansion.COALITION_ARMY_OVER_PERC) {
/*  90 */                 j = civ.civNeighbors.civsSize;
/*     */                 
/*     */                 break;
/*     */               } 
/*     */             } 
/*     */           } 
/*     */         } 
/*     */       }
/*     */       
/*  99 */       if (numOfRegiments > regimentsB) {
/* 100 */         int bestID = 0;
/*     */         
/* 102 */         if (M_Players.isPlayer(((Integer)possibleCivs.get(bestID)).intValue())) {
/* 103 */           if (possibleCivs.size() == 1) {
/*     */             return;
/*     */           }
/*     */           
/* 107 */           bestID = 1;
/*     */         } 
/*     */         
/*     */         int j;
/* 111 */         for (j = 1; j < possibleCivs.size(); j++) {
/* 112 */           if ((Game.getCiv(((Integer)possibleCivs.get(bestID)).intValue())).iRegiments < (Game.getCiv(((Integer)possibleCivs.get(j)).intValue())).iRegiments && !M_Players.isPlayer(((Integer)possibleCivs.get(j)).intValue())) {
/* 113 */             bestID = j;
/*     */           }
/*     */         } 
/*     */         
/* 117 */         if (DiplomacyManager.declareWar(((Integer)possibleCivs.get(bestID)).intValue(), againstCivID, false, possibleCivs, true)) {
/* 118 */           Game.getCiv(againstCivID).setAggressiveExpansion(Game.getCiv(againstCivID).getAggressiveExpansion() * GameValues.aggressiveExpansion.COALITION_STARTED_REDUCE_AGGRESSIVE_EXPANSION);
/*     */           
/* 120 */           for (j = militaryAccess.size() - 1; j >= 0; j--)
/* 121 */             DiplomacyManager.addMilitaryAccess(((Point_XY)militaryAccess.get(j)).getPosX(), ((Point_XY)militaryAccess.get(j)).getPosY()); 
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\map\CoalitionManager.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */