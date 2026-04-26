/*     */ package aoc.kingdoms.lukasz.jakowski.Steam.Multi.Battle;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_Helper;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_MessageType;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_ReadPacket;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.SteamMultiManager;
/*     */ import aoc.kingdoms.lukasz.map.SiegeManager;
/*     */ import aoc.kingdoms.lukasz.map.army.ArmyDivision;
/*     */ import aoc.kingdoms.lukasz.map.army.ArmyRegiment;
/*     */ import aoc.kingdoms.lukasz.map.war.War;
/*     */ import aoc.kingdoms.lukasz.map.war.WarCivilization;
/*     */ import aoc.kingdoms.lukasz.map.war.WarManager;
/*     */ import java.nio.ByteBuffer;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ public class M_BattleResult
/*     */ {
/*     */   public static void serializeBattle(int provinceID, boolean armyCanBeDestroyed, List<String> attackerKeys, List<String> defendersKeys, int attackerCivID, int defenderCivID, List<Integer> outSummary) {
/*     */     try {
/*  24 */       ByteBuffer buffer = ByteBuffer.allocateDirect(M_ReadPacket.BUFFER_SIZE_LARGE);
/*     */       
/*  26 */       buffer.putInt(M_MessageType.BATTLE_RESULT.ordinal());
/*     */       
/*  28 */       buffer.putInt(provinceID);
/*     */       
/*  30 */       buffer.putInt(attackerCivID);
/*  31 */       buffer.putInt(defenderCivID);
/*     */       
/*     */       int i;
/*  34 */       for (i = 0; i < outSummary.size(); i++) {
/*  35 */         buffer.putInt(((Integer)outSummary.get(i)).intValue());
/*     */       }
/*     */       
/*  38 */       for (i = outSummary.size(); i < 3; i++) {
/*  39 */         buffer.putInt(0);
/*     */       }
/*     */       
/*  42 */       for (i = 0; i < attackerKeys.size(); i++) {
/*  43 */         int armyID = Game.getProvince(provinceID).getArmyKeyID(attackerKeys.get(i));
/*     */         
/*  45 */         serializeArmy(attackerKeys.get(i), provinceID, armyID);
/*     */       } 
/*     */       
/*  48 */       for (i = 0; i < defendersKeys.size(); i++) {
/*  49 */         int armyID = Game.getProvince(provinceID).getArmyKeyID(defendersKeys.get(i));
/*     */         
/*  51 */         serializeArmy(defendersKeys.get(i), provinceID, armyID);
/*     */       } 
/*     */       
/*  54 */       buffer.flip();
/*  55 */       SteamMultiManager.sendDataToPlayers_Large(buffer);
/*  56 */     } catch (Exception ex) {
/*  57 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void serializeArmy(String armyKey, int provinceID, int armyID) {
/*     */     try {
/*  63 */       ArmyDivision army = Game.getProvince(provinceID).getArmy_MultiNull(armyID);
/*     */ 
/*     */       
/*  66 */       ByteBuffer buffer = ByteBuffer.allocateDirect(M_ReadPacket.BUFFER_SIZE_LARGE);
/*     */       
/*  68 */       buffer.putInt(M_MessageType.BATTLE_RESULT_ARMY.ordinal());
/*     */       
/*  70 */       buffer.putInt(provinceID);
/*  71 */       M_Helper.writeStringToBuffer(buffer, armyKey);
/*     */       
/*  73 */       if (army == null) {
/*     */         
/*  75 */         M_Helper.putBoolean(buffer, true);
/*     */       }
/*     */       else {
/*     */         
/*  79 */         M_Helper.putBoolean(buffer, false);
/*     */         
/*  81 */         buffer.putInt(army.civID);
/*     */         
/*  83 */         buffer.putInt(army.iArmyRegimentSize);
/*  84 */         for (ArmyRegiment regiment : army.lArmyRegiment) {
/*  85 */           buffer.putInt(regiment.uID);
/*  86 */           buffer.putInt(regiment.aID);
/*  87 */           buffer.putInt(regiment.num);
/*  88 */           buffer.putFloat(regiment.mo);
/*     */         } 
/*     */       } 
/*     */       
/*  92 */       buffer.flip();
/*  93 */       SteamMultiManager.sendDataToPlayers_Large(buffer);
/*  94 */     } catch (Exception ex) {
/*  95 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void readBattleData(ByteBuffer buffer) {
/* 103 */     int provinceID = buffer.getInt();
/*     */     
/* 105 */     int attackerCivID = buffer.getInt();
/* 106 */     int defenderCivID = buffer.getInt();
/*     */     
/* 108 */     int attackersCausalities = buffer.getInt();
/* 109 */     int defendersCausalities = buffer.getInt();
/*     */     
/* 111 */     float warScore = buffer.getInt() / 10000.0F;
/*     */     
/*     */     try {
/* 114 */       String warKey = WarManager.getWarKey(attackerCivID, defenderCivID);
/*     */       
/* 116 */       if (warKey != null) {
/* 117 */         ((War)WarManager.lWars.get(warKey)).addWarScore_Just(warScore);
/* 118 */         ((War)WarManager.lWars.get(warKey)).warScoreFromBattles += warScore;
/*     */         
/* 120 */         ((War)WarManager.lWars.get(warKey)).addCasualties(((WarCivilization)((War)WarManager.lWars.get(warKey)).lAggressors.get(0)).iCivID, attackersCausalities);
/* 121 */         ((War)WarManager.lWars.get(warKey)).addCasualties(((WarCivilization)((War)WarManager.lWars.get(warKey)).lDefenders.get(0)).iCivID, defendersCausalities);
/*     */       } 
/* 123 */     } catch (Exception ex) {
/* 124 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */     
/*     */     try {
/* 128 */       int battleID = Game.battleManager.getBattleID(provinceID, attackerCivID, defenderCivID);
/*     */       
/* 130 */       if (battleID >= 0) {
/* 131 */         Game.battleManager.removeBattle(battleID);
/*     */         
/*     */         try {
/* 134 */           Game.getProvince(provinceID).updateIsUnderSiege();
/* 135 */           SiegeManager.checkForSiege(provinceID);
/* 136 */         } catch (Exception ex) {
/* 137 */           CFG.exceptionStack(ex);
/*     */         } 
/*     */       } else {
/*     */         
/* 141 */         CFG.LOG("!!! M_BattleResult !!! battleID < 0 !!! ### !!!, province: " + Game.getProvince(provinceID).getProvinceName());
/* 142 */         CFG.LOG("!!! M_BattleResult !!! battleID < 0 !!! ### !!!, province: " + Game.getProvince(provinceID).getProvinceName());
/*     */       } 
/* 144 */     } catch (Exception ex) {
/* 145 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */     
/* 148 */     Game.getProvince(provinceID).updateArmyPosY();
/*     */   }
/*     */   
/*     */   public static void readBattleData_Army(ByteBuffer buffer) {
/* 152 */     int provinceID = buffer.getInt();
/*     */     
/* 154 */     String armyKey = M_Helper.readStringFromBuffer(buffer);
/*     */     
/* 156 */     boolean armyDestroyed = M_Helper.readBoolean(buffer);
/*     */ 
/*     */ 
/*     */     
/* 160 */     if (armyDestroyed) {
/* 161 */       Game.getProvince(provinceID).armyDestroyed(armyKey);
/*     */     } else {
/*     */       
/* 164 */       int civID = buffer.getInt();
/*     */       
/* 166 */       int iArmyRegimentSize = buffer.getInt();
/* 167 */       List<ArmyRegiment> regiments = new ArrayList<>();
/*     */ 
/*     */       
/* 170 */       for (int j = 0; j < iArmyRegimentSize; j++) {
/* 171 */         int uID = buffer.getInt();
/* 172 */         int aID = buffer.getInt();
/* 173 */         int num = buffer.getInt();
/* 174 */         float moraleRegiment = buffer.getFloat();
/*     */         
/* 176 */         regiments.add(new ArmyRegiment(uID, aID, moraleRegiment, num));
/*     */       } 
/*     */       
/* 179 */       ArmyDivision armyDivision = Game.getProvince(provinceID).getArmy(armyKey, civID);
/*     */       
/* 181 */       if (armyDivision != null) {
/* 182 */         armyDivision.lArmyRegiment.clear();
/* 183 */         armyDivision.lArmyRegiment = regiments;
/* 184 */         armyDivision.iArmyRegimentSize = armyDivision.lArmyRegiment.size();
/*     */         
/* 186 */         armyDivision.updateMorale();
/* 187 */         armyDivision.updateArmy(true);
/*     */         
/* 189 */         armyDivision.inBattle = false;
/*     */         
/* 191 */         if (armyDivision.inMovement) {
/* 192 */           if (armyDivision.civID < 0) {
/* 193 */             Game.revolutionMoveUnits.updateMoveInBattle(armyDivision.key, armyDivision.inBattle);
/*     */           } else {
/*     */             
/* 196 */             Game.getCiv(armyDivision.civID).updateMoveInBattle(armyDivision.key, armyDivision.inBattle);
/*     */           } 
/*     */         }
/*     */       } else {
/*     */         
/* 201 */         CFG.LOG("!!! M_BattleResult readBattleData_Army !!! armyDivision IS NULL !!! ### !!! " + Game.getCiv(civID).getCivName() + ", province: " + Game.getProvince(provinceID).getProvinceName());
/* 202 */         CFG.LOG("!!! M_BattleResult readBattleData_Army !!! armyDivision IS NULL !!! ### !!! " + Game.getCiv(civID).getCivName() + ", province: " + Game.getProvince(provinceID).getProvinceName());
/*     */       } 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\Steam\Multi\Battle\M_BattleResult.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */