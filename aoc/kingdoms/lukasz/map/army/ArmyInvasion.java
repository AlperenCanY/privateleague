/*     */ package aoc.kingdoms.lukasz.map.army;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.map.diplomacy.DiplomacyManager;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ArmyInvasion
/*     */ {
/*     */   public String armyKey;
/*  14 */   public List<Integer> lProvinces = new ArrayList<>();
/*     */   
/*     */   public ArmyInvasion() {}
/*     */   
/*     */   public ArmyInvasion(int civID, String nKey, List<Integer> nProvinces) {
/*  19 */     this.armyKey = nKey;
/*  20 */     this.lProvinces = new ArrayList<>(nProvinces);
/*     */     
/*  22 */     invasionMoveArmy(civID);
/*     */   }
/*     */   
/*     */   public final boolean invasionMoveArmy(int civID) {
/*     */     try {
/*  27 */       Game.ArmyPos armyPos = Game.findArmy_FullCheck(civID, this.armyKey);
/*     */       
/*  29 */       if (armyPos == null) {
/*  30 */         return false;
/*     */       }
/*     */       
/*  33 */       for (int i = this.lProvinces.size() - 1; i >= 0; i--) {
/*  34 */         if (!Game.getProvince(((Integer)this.lProvinces.get(i)).intValue()).isOccupied() || Game.getCiv(Game.getProvince(((Integer)this.lProvinces.get(i)).intValue()).getCivID()).getPuppetOfCivID() != Game.player.iCivID)
/*     */         {
/*     */           
/*  37 */           if (Game.getProvince(((Integer)this.lProvinces.get(i)).intValue()).getCivID() == civID) {
/*  38 */             this.lProvinces.remove(i);
/*     */           }
/*  40 */           else if (!DiplomacyManager.isAtWar(civID, Game.getProvince(((Integer)this.lProvinces.get(i)).intValue()).getCivID())) {
/*  41 */             this.lProvinces.remove(i);
/*     */           }
/*  43 */           else if (((Integer)this.lProvinces.get(i)).intValue() == armyPos.iProvinceID) {
/*  44 */             this.lProvinces.remove(i);
/*     */           }
/*  46 */           else if (Game.getProvince(((Integer)this.lProvinces.get(i)).intValue()).isOccupied()) {
/*  47 */             this.lProvinces.remove(i);
/*     */           } 
/*     */         }
/*     */       } 
/*  51 */       if (this.lProvinces.size() == 0) {
/*  52 */         return false;
/*     */       }
/*     */       
/*  55 */       int bestID = 0;
/*  56 */       float distanceBest = Game.getDistanceFromProvinceToProvince(armyPos.iProvinceID, ((Integer)this.lProvinces.get(0)).intValue());
/*     */ 
/*     */       
/*  59 */       for (int j = 1, iSize = this.lProvinces.size(); j < iSize; j++) {
/*  60 */         float tempDistance = Game.getDistanceFromProvinceToProvince(armyPos.iProvinceID, ((Integer)this.lProvinces.get(j)).intValue());
/*     */         
/*  62 */         if (distanceBest > tempDistance) {
/*  63 */           bestID = j;
/*  64 */           distanceBest = tempDistance;
/*     */         } 
/*     */       } 
/*     */       
/*  68 */       bestID = ((Integer)this.lProvinces.get(bestID)).intValue();
/*     */       
/*  70 */       if (Game.getProvince(bestID).getFortLevel() == 0) {
/*  71 */         int bestScore = 0;
/*     */         
/*  73 */         List<Integer> extraID = new ArrayList<>();
/*  74 */         List<Integer> extraScore = new ArrayList<>();
/*     */         int k;
/*  76 */         for (k = 0; k < Game.getProvince(bestID).getNeighboringProvincesSize(); k++) {
/*  77 */           if (this.lProvinces.contains(Integer.valueOf(Game.getProvince(bestID).getNeighboringProvinces(k)))) {
/*  78 */             bestScore++;
/*     */             
/*  80 */             extraID.add(Integer.valueOf(Game.getProvince(bestID).getNeighboringProvinces(k)));
/*  81 */             int tExtraScore = 0;
/*     */             
/*  83 */             for (int m = 0; m < Game.getProvince(Game.getProvince(bestID).getNeighboringProvinces(k)).getNeighboringProvincesSize(); m++) {
/*  84 */               if (this.lProvinces.contains(Integer.valueOf(Game.getProvince(Game.getProvince(bestID).getNeighboringProvinces(k)).getNeighboringProvinces(m)))) {
/*  85 */                 tExtraScore++;
/*     */               }
/*     */             } 
/*     */             
/*  89 */             extraScore.add(Integer.valueOf(tExtraScore));
/*     */           } 
/*     */         } 
/*     */         
/*  93 */         for (k = extraID.size() - 1; k >= 0; k--) {
/*  94 */           if (((Integer)extraScore.get(k)).intValue() > bestScore) {
/*  95 */             bestID = ((Integer)extraID.get(k)).intValue();
/*     */           }
/*     */         } 
/*     */         
/*  99 */         extraID.clear();
/* 100 */         extraScore.clear();
/*     */       } 
/*     */       
/* 103 */       Game.getCiv(civID).newMove(armyPos.iProvinceID, bestID, this.armyKey, 0, false);
/*     */     }
/* 105 */     catch (Exception ex) {
/* 106 */       CFG.exceptionStack(ex);
/* 107 */       return false;
/*     */     } 
/*     */     
/* 110 */     return true;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\map\army\ArmyInvasion.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */