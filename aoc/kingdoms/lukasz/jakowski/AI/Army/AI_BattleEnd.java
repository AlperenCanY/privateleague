/*     */ package aoc.kingdoms.lukasz.jakowski.AI.Army;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_Players;
/*     */ import aoc.kingdoms.lukasz.map.diplomacy.DiplomacyManager;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class AI_BattleEnd
/*     */ {
/*     */   public static void battleEnded(int provinceID) {
/*     */     try {
/*  14 */       boolean isThereAnythingToMove = false;
/*     */       
/*  16 */       for (int i = 0; i < Game.getProvince(provinceID).getArmySize(); i++) {
/*  17 */         if (!(Game.getProvince(provinceID).getArmy(i)).inRetreat && !(Game.getProvince(provinceID).getArmy(i)).inBattle && !(Game.getProvince(provinceID).getArmy(i)).inMovement)
/*     */         {
/*  19 */           if ((Game.getProvince(provinceID).getArmy(i)).civID > 0 && !M_Players.isPlayer((Game.getProvince(provinceID).getArmy(i)).civID)) {
/*  20 */             isThereAnythingToMove = true;
/*     */             
/*     */             break;
/*     */           } 
/*     */         }
/*     */       } 
/*  26 */       if (!isThereAnythingToMove) {
/*     */         return;
/*     */       }
/*     */ 
/*     */ 
/*     */       
/*  32 */       (Game.getProvince(provinceID)).wasBattleEnded = true;
/*     */       int k;
/*  34 */       for (k = 0; k < Game.getProvince(provinceID).getNeighboringProvincesSize(); k++) {
/*  35 */         int inProvinceID = Game.getProvince(provinceID).getNeighboringProvinces(k);
/*     */         
/*  37 */         (Game.getProvince(inProvinceID)).wasBattleEnded = false;
/*     */         
/*  39 */         for (int b = 0; b < Game.getProvince(Game.getProvince(provinceID).getNeighboringProvinces(k)).getNeighboringProvincesSize(); b++) {
/*  40 */           inProvinceID = Game.getProvince(Game.getProvince(provinceID).getNeighboringProvinces(k)).getNeighboringProvinces(b);
/*     */           
/*  42 */           (Game.getProvince(inProvinceID)).wasBattleEnded = false;
/*     */         } 
/*     */       } 
/*     */       
/*  46 */       for (k = 0; k < Game.getProvince(provinceID).getNeighboringProvincesSize(); k++) {
/*  47 */         int inProvinceID = Game.getProvince(provinceID).getNeighboringProvinces(k);
/*     */         
/*  49 */         moveArmiesToBattle(provinceID, inProvinceID);
/*     */         
/*  51 */         for (int b = 0; b < Game.getProvince(Game.getProvince(provinceID).getNeighboringProvinces(k)).getNeighboringProvincesSize(); b++) {
/*  52 */           inProvinceID = Game.getProvince(Game.getProvince(provinceID).getNeighboringProvinces(k)).getNeighboringProvinces(b);
/*     */           
/*  54 */           moveArmiesToBattle(provinceID, inProvinceID);
/*     */         } 
/*     */       } 
/*     */       
/*  58 */       isThereAnythingToMove = false;
/*     */ 
/*     */       
/*  61 */       for (int j = 0; j < Game.getProvince(provinceID).getArmySize(); j++) {
/*  62 */         if (!(Game.getProvince(provinceID).getArmy(j)).inRetreat && !(Game.getProvince(provinceID).getArmy(j)).inBattle && !(Game.getProvince(provinceID).getArmy(j)).inMovement)
/*     */         {
/*  64 */           if ((Game.getProvince(provinceID).getArmy(j)).civID > 0 && !M_Players.isPlayer((Game.getProvince(provinceID).getArmy(j)).civID)) {
/*  65 */             isThereAnythingToMove = true;
/*     */             
/*     */             break;
/*     */           } 
/*     */         }
/*     */       } 
/*  71 */       if (!isThereAnythingToMove) {
/*     */         return;
/*     */       }
/*     */       
/*  75 */       for (int a = 0; a < Game.getProvince(provinceID).getNeighboringProvincesSize(); a++) {
/*  76 */         int inProvinceID = Game.getProvince(provinceID).getNeighboringProvinces(a);
/*     */         
/*  78 */         moveArmiesToEnemyArmy(provinceID, inProvinceID);
/*     */       } 
/*  80 */     } catch (Exception ex) {
/*  81 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static void moveArmiesToBattle(int fromProvinceID, int inProvinceID) {
/*     */     try {
/*  89 */       if (!(Game.getProvince(inProvinceID)).wasBattleEnded) {
/*  90 */         (Game.getProvince(inProvinceID)).wasBattleEnded = true;
/*     */         
/*  92 */         if (!Game.battleManager.isBattleInProvince(inProvinceID)) {
/*     */           return;
/*     */         }
/*     */         
/*  96 */         if (Game.getProvince(inProvinceID).getArmySize() > 0) {
/*  97 */           for (int i = 0; i < Game.getProvince(fromProvinceID).getArmySize(); i++) {
/*  98 */             if (!(Game.getProvince(fromProvinceID).getArmy(i)).inRetreat && !(Game.getProvince(fromProvinceID).getArmy(i)).inBattle && !(Game.getProvince(fromProvinceID).getArmy(i)).inMovement)
/*     */             {
/* 100 */               if ((Game.getProvince(fromProvinceID).getArmy(i)).civID > 0 && !M_Players.isPlayer((Game.getProvince(fromProvinceID).getArmy(i)).civID)) {
/* 101 */                 for (int j = 0; j < Game.getProvince(inProvinceID).getArmySize(); j++) {
/* 102 */                   if (DiplomacyManager.isAtWar((Game.getProvince(fromProvinceID).getArmy(i)).civID, (Game.getProvince(inProvinceID).getArmy(j)).civID))
/*     */                   {
/*     */                     
/* 105 */                     Game.getCiv((Game.getProvince(fromProvinceID).getArmy(i)).civID).newMove(fromProvinceID, inProvinceID, (Game.getProvince(fromProvinceID).getArmy(i)).key, 0, false);
/*     */                   }
/*     */                 } 
/*     */               }
/*     */             }
/*     */           } 
/*     */         }
/*     */       } 
/* 113 */     } catch (Exception ex) {
/* 114 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void moveArmiesToEnemyArmy(int fromProvinceID, int inProvinceID) {
/*     */     try {
/* 120 */       if (Game.getProvince(inProvinceID).getArmySize() > 0) {
/* 121 */         for (int i = 0; i < Game.getProvince(fromProvinceID).getArmySize(); i++) {
/* 122 */           if (!(Game.getProvince(fromProvinceID).getArmy(i)).inRetreat && !(Game.getProvince(fromProvinceID).getArmy(i)).inBattle && !(Game.getProvince(fromProvinceID).getArmy(i)).inMovement)
/*     */           {
/* 124 */             if ((Game.getProvince(fromProvinceID).getArmy(i)).civID > 0 && !M_Players.isPlayer((Game.getProvince(fromProvinceID).getArmy(i)).civID)) {
/* 125 */               for (int j = 0; j < Game.getProvince(inProvinceID).getArmySize(); j++) {
/* 126 */                 if (DiplomacyManager.isAtWar((Game.getProvince(fromProvinceID).getArmy(i)).civID, (Game.getProvince(inProvinceID).getArmy(j)).civID))
/*     */                 {
/*     */ 
/*     */                   
/* 130 */                   if ((Game.getProvince(fromProvinceID).getArmy(i)).iArmy > (Game.getProvince(inProvinceID).getArmy(j)).civID) {
/* 131 */                     Game.getCiv((Game.getProvince(fromProvinceID).getArmy(i)).civID).newMove(fromProvinceID, inProvinceID, (Game.getProvince(fromProvinceID).getArmy(i)).key, 0, false);
/*     */                   }
/*     */                 }
/*     */               } 
/*     */             }
/*     */           }
/*     */         } 
/*     */       }
/* 139 */     } catch (Exception ex) {
/* 140 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\AI\Army\AI_BattleEnd.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */