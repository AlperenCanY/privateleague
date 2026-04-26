/*     */ package aoc.kingdoms.lukasz.jakowski.AI.Army;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_Players;
/*     */ import aoc.kingdoms.lukasz.map.province.Province;
/*     */ import aoc.kingdoms.lukasz.map.war.War;
/*     */ import aoc.kingdoms.lukasz.map.war.WarManager;
/*     */ 
/*     */ public class AI_BattleStart {
/*     */   public static void battleStarted(int battleID, int provinceID, int numOfProvincesToMove) {
/*     */     try {
/*  13 */       if (battleID < 0) {
/*     */         return;
/*     */       }
/*     */ 
/*     */       
/*  18 */       if ((Game.battleManager.getBattle(battleID)).attackingArmy.iCivID < 0 || (Game.battleManager.getBattle(battleID)).defendingArmy.iCivID < 0) {
/*     */         return;
/*     */       }
/*     */       
/*  22 */       String warKey = WarManager.getWarKey((Game.battleManager.getBattle(battleID)).attackingArmy.iCivID, (Game.battleManager.getBattle(battleID)).defendingArmy.iCivID);
/*     */       
/*  24 */       if (warKey == null) {
/*     */         return;
/*     */       }
/*     */       
/*  28 */       wasBattleStartRecursively(provinceID, numOfProvincesToMove);
/*  29 */       battleStarted_SeaProvinces_UpdateWas(provinceID);
/*     */       
/*  31 */       (Game.getProvince(provinceID)).wasBattleStart = true;
/*     */       
/*  33 */       moveArmiesRecursively(warKey, provinceID, provinceID, numOfProvincesToMove);
/*  34 */       battleStarted_SeaProvinces(warKey, provinceID);
/*  35 */     } catch (Exception ex) {
/*  36 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static void wasBattleStartRecursively(int currentProvinceID, int depth) {
/*  43 */     if (depth <= 0) {
/*     */       return;
/*     */     }
/*     */     
/*  47 */     Province currentProvince = Game.getProvince(currentProvinceID);
/*  48 */     for (int i = 0; i < currentProvince.getNeighboringProvincesSize(); i++) {
/*  49 */       int neighborID = currentProvince.getNeighboringProvinces(i);
/*  50 */       (Game.getProvince(neighborID)).wasBattleStart = false;
/*  51 */       wasBattleStartRecursively(neighborID, depth - 1);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void moveArmiesRecursively(String warKey, int originProvinceID, int currentProvinceID, int depth) {
/*  56 */     if (depth <= 0) {
/*     */       return;
/*     */     }
/*     */     
/*  60 */     Province currentProvince = Game.getProvince(currentProvinceID);
/*  61 */     for (int i = 0; i < currentProvince.getNeighboringProvincesSize(); i++) {
/*  62 */       int neighborID = currentProvince.getNeighboringProvinces(i);
/*  63 */       moveArmies(warKey, originProvinceID, neighborID);
/*  64 */       moveArmiesRecursively(warKey, originProvinceID, neighborID, depth - 1);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static void battleStarted_2(int battleID, int provinceID) {
/*     */     try {
/*  72 */       if (battleID < 0) {
/*     */         return;
/*     */       }
/*     */ 
/*     */       
/*  77 */       if ((Game.battleManager.getBattle(battleID)).attackingArmy.iCivID < 0 || (Game.battleManager.getBattle(battleID)).defendingArmy.iCivID < 0) {
/*     */         return;
/*     */       }
/*     */       
/*  81 */       String warKey = WarManager.getWarKey((Game.battleManager.getBattle(battleID)).attackingArmy.iCivID, (Game.battleManager.getBattle(battleID)).defendingArmy.iCivID);
/*     */       
/*  83 */       if (warKey == null) {
/*     */         return;
/*     */       }
/*     */       
/*     */       int a;
/*     */       
/*  89 */       for (a = 0; a < Game.getProvince(provinceID).getNeighboringProvincesSize(); a++) {
/*  90 */         int inProvinceID = Game.getProvince(provinceID).getNeighboringProvinces(a);
/*  91 */         (Game.getProvince(inProvinceID)).wasBattleStart = false;
/*     */         
/*  93 */         for (int b = 0; b < Game.getProvince(Game.getProvince(provinceID).getNeighboringProvinces(a)).getNeighboringProvincesSize(); b++) {
/*  94 */           inProvinceID = Game.getProvince(Game.getProvince(provinceID).getNeighboringProvinces(a)).getNeighboringProvinces(b);
/*  95 */           (Game.getProvince(inProvinceID)).wasBattleStart = false;
/*     */         } 
/*     */       } 
/*     */       
/*  99 */       (Game.getProvince(provinceID)).wasBattleStart = true;
/*     */       
/* 101 */       for (a = 0; a < Game.getProvince(provinceID).getNeighboringProvincesSize(); a++) {
/* 102 */         int inProvinceID = Game.getProvince(provinceID).getNeighboringProvinces(a);
/*     */         
/* 104 */         moveArmies(warKey, provinceID, inProvinceID);
/*     */         
/* 106 */         for (int b = 0; b < Game.getProvince(Game.getProvince(provinceID).getNeighboringProvinces(a)).getNeighboringProvincesSize(); b++) {
/* 107 */           inProvinceID = Game.getProvince(Game.getProvince(provinceID).getNeighboringProvinces(a)).getNeighboringProvinces(b);
/*     */           
/* 109 */           moveArmies(warKey, provinceID, inProvinceID);
/*     */         } 
/*     */       } 
/* 112 */     } catch (Exception ex) {
/* 113 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void battleStarted_1(int battleID, int provinceID) {
/*     */     try {
/* 119 */       if (battleID < 0) {
/*     */         return;
/*     */       }
/*     */ 
/*     */       
/* 124 */       if ((Game.battleManager.getBattle(battleID)).attackingArmy.iCivID < 0 || (Game.battleManager.getBattle(battleID)).defendingArmy.iCivID < 0) {
/*     */         return;
/*     */       }
/*     */       
/* 128 */       String warKey = WarManager.getWarKey((Game.battleManager.getBattle(battleID)).attackingArmy.iCivID, (Game.battleManager.getBattle(battleID)).defendingArmy.iCivID);
/*     */       
/* 130 */       if (warKey == null) {
/*     */         return;
/*     */       }
/*     */ 
/*     */ 
/*     */       
/* 136 */       for (int a = 0; a < Game.getProvince(provinceID).getNeighboringProvincesSize(); a++) {
/* 137 */         int inProvinceID = Game.getProvince(provinceID).getNeighboringProvinces(a);
/*     */         
/* 139 */         if (!Game.getProvinceData4(inProvinceID).isUnderSiege()) {
/* 140 */           moveArmies(warKey, provinceID, inProvinceID);
/*     */         }
/*     */       } 
/* 143 */     } catch (Exception ex) {
/* 144 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static void battleStarted_SeaProvinces_UpdateWas(int provinceID) {
/* 151 */     for (int i = 0; i < Game.getProvince(provinceID).getNeighboringSeaProvincesSize(); i++) {
/* 152 */       int inProvinceID = Game.getProvince(provinceID).getNeighboringSeaProvinces(i);
/*     */       
/* 154 */       (Game.getProvince(inProvinceID)).wasBattleStart = false;
/*     */       
/* 156 */       for (int j = 0; j < Game.getProvince(Game.getProvince(provinceID).getNeighboringSeaProvinces(i)).getNeighboringProvincesSize(); j++) {
/* 157 */         inProvinceID = Game.getProvince(Game.getProvince(provinceID).getNeighboringSeaProvinces(i)).getNeighboringProvinces(j);
/*     */         
/* 159 */         (Game.getProvince(inProvinceID)).wasBattleStart = false;
/*     */         
/* 161 */         for (int k = 0; k < Game.getProvince(Game.getProvince(Game.getProvince(provinceID).getNeighboringSeaProvinces(i)).getNeighboringProvinces(j)).getNeighboringProvincesSize(); k++) {
/* 162 */           inProvinceID = Game.getProvince(Game.getProvince(Game.getProvince(provinceID).getNeighboringSeaProvinces(i)).getNeighboringProvinces(j)).getNeighboringProvinces(k);
/*     */           
/* 164 */           (Game.getProvince(inProvinceID)).wasBattleStart = false;
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static void battleStarted_SeaProvinces(String warKey, int provinceID) {
/* 173 */     for (int i = 0; i < Game.getProvince(provinceID).getNeighboringSeaProvincesSize(); i++) {
/* 174 */       int inProvinceID = Game.getProvince(provinceID).getNeighboringSeaProvinces(i);
/*     */       
/* 176 */       moveArmies(warKey, provinceID, inProvinceID);
/*     */       
/* 178 */       for (int j = 0; j < Game.getProvince(Game.getProvince(provinceID).getNeighboringSeaProvinces(i)).getNeighboringProvincesSize(); j++) {
/* 179 */         inProvinceID = Game.getProvince(Game.getProvince(provinceID).getNeighboringSeaProvinces(i)).getNeighboringProvinces(j);
/*     */         
/* 181 */         moveArmies(warKey, provinceID, inProvinceID);
/*     */         
/* 183 */         for (int k = 0; k < Game.getProvince(Game.getProvince(Game.getProvince(provinceID).getNeighboringSeaProvinces(i)).getNeighboringProvinces(j)).getNeighboringProvincesSize(); k++) {
/* 184 */           inProvinceID = Game.getProvince(Game.getProvince(Game.getProvince(provinceID).getNeighboringSeaProvinces(i)).getNeighboringProvinces(j)).getNeighboringProvinces(k);
/*     */           
/* 186 */           moveArmies(warKey, provinceID, inProvinceID);
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static void moveArmies(String warKey, int battleProvinceID, int inProvinceID) {
/*     */     try {
/* 196 */       if (!(Game.getProvince(inProvinceID)).wasBattleStart) {
/* 197 */         (Game.getProvince(inProvinceID)).wasBattleStart = true;
/*     */         
/* 199 */         for (int i = 0; i < Game.getProvince(inProvinceID).getArmySize(); i++) {
/* 200 */           if (M_Players.isPlayer((Game.getProvince(inProvinceID).getArmy(i)).civID)) {
/*     */             continue;
/*     */           }
/*     */           
/* 204 */           if (!(Game.getProvince(inProvinceID).getArmy(i)).inBattle && !(Game.getProvince(inProvinceID).getArmy(i)).inRetreat && (
/* 205 */             (War)WarManager.lWars.get(warKey)).isInThisWar((Game.getProvince(inProvinceID).getArmy(i)).civID)) {
/* 206 */             if (Game.getProvinceData4(inProvinceID).isUnderSiege()) {
/* 207 */               if (Game.getProvince(inProvinceID).getSiegeProgress() >= Game.aiValuesArmies.BATTLE_START_DONT_MOVE_IF_SIEGE_OVER) {
/*     */                 continue;
/*     */               }
/*     */               
/* 211 */               if (Game.aiValuesArmies.BATTLE_START_DONT_MOVE_IF_SIEGE_IN_PROGRESS > Game.oR.nextInt(100)) {
/*     */                 continue;
/*     */               }
/*     */             } 
/*     */             
/* 216 */             if ((Game.getProvince(inProvinceID).getArmy(i)).fMorale > Game.aiValuesArmies.BATTLE_START_DONT_MOVE_IF_MORALE_BELOW)
/*     */             {
/*     */ 
/*     */               
/* 220 */               if ((Game.getCiv((Game.getProvince(inProvinceID).getArmy(i)).civID)).fManpower <= 1000.0D || Game.getProvince(inProvinceID).getArmy(i).getPercOfTotalUnits() >= Game.aiValuesArmies.BATTLE_START_DONT_MOVE_IF_ARMY_UNITS_BELOW_PERC)
/*     */               {
/*     */ 
/*     */                 
/* 224 */                 if (!(Game.getProvince(inProvinceID).getArmy(i)).inMovement || Game.aiValuesArmies.BATTLE_START_DONT_MOVE_IF_ARMY_IS_IN_MOVEMENT <= Game.oR.nextInt(100))
/*     */                 {
/*     */ 
/*     */                   
/* 228 */                   Game.getCiv((Game.getProvince(inProvinceID).getArmy(i)).civID).newMove(inProvinceID, battleProvinceID, (Game.getProvince(inProvinceID).getArmy(i)).key, 0, false); }  }  } 
/*     */           } 
/*     */           continue;
/*     */         } 
/*     */       } 
/* 233 */     } catch (Exception ex) {
/* 234 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\AI\Army\AI_BattleStart.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */