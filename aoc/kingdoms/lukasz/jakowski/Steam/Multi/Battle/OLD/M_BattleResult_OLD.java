/*     */ package aoc.kingdoms.lukasz.jakowski.Steam.Multi.Battle.OLD;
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
/*     */ import aoc.kingdoms.lukasz.map.battles.Battle;
/*     */ import java.nio.ByteBuffer;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class M_BattleResult_OLD
/*     */ {
/*     */   public static void serializeBattle(Battle battle, boolean armyCanBeDestroyed) {
/*     */     try {
/*  25 */       ByteBuffer buffer = ByteBuffer.allocateDirect(M_ReadPacket.BUFFER_SIZE_LARGE);
/*     */       
/*  27 */       buffer.putInt(M_MessageType.BATTLE_RESULT.ordinal());
/*     */       
/*  29 */       List<String> attackerKeys = battle.attackingArmy.getBattleArmiesKeys();
/*  30 */       List<String> defendersKeys = battle.defendingArmy.getBattleArmiesKeys();
/*     */       
/*  32 */       M_Helper.putBoolean(buffer, armyCanBeDestroyed);
/*  33 */       buffer.putInt(battle.provinceID);
/*  34 */       buffer.putInt(battle.roundID);
/*     */       
/*  36 */       buffer.putInt(attackerKeys.size()); int i;
/*  37 */       for (i = 0; i < attackerKeys.size(); i++) {
/*  38 */         int armyID = Game.getProvince(battle.provinceID).getArmyKeyID(attackerKeys.get(i));
/*     */         
/*  40 */         if (armyID >= 0) {
/*  41 */           ByteBuffer objBuffer = serializeArmy(Game.getProvince(battle.provinceID).getArmy(armyID));
/*     */           
/*  43 */           if (objBuffer != null)
/*     */           {
/*     */ 
/*     */             
/*  47 */             buffer.put(objBuffer);
/*     */           }
/*     */         } 
/*     */       } 
/*  51 */       buffer.putInt(defendersKeys.size());
/*  52 */       for (i = 0; i < defendersKeys.size(); i++) {
/*  53 */         int armyID = Game.getProvince(battle.provinceID).getArmyKeyID(defendersKeys.get(i));
/*     */         
/*  55 */         if (armyID >= 0) {
/*  56 */           ByteBuffer objBuffer = serializeArmy(Game.getProvince(battle.provinceID).getArmy(armyID));
/*     */           
/*  58 */           if (objBuffer != null)
/*     */           {
/*     */ 
/*     */             
/*  62 */             buffer.put(objBuffer);
/*     */           }
/*     */         } 
/*     */       } 
/*  66 */       buffer.flip();
/*  67 */       SteamMultiManager.sendDataToPlayers_Large(buffer);
/*  68 */     } catch (Exception ex) {
/*  69 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public static ByteBuffer serializeArmy(ArmyDivision army) {
/*     */     try {
/*  76 */       ByteBuffer buffer = ByteBuffer.allocateDirect(M_ReadPacket.BUFFER_SIZE_MEDIUM);
/*     */ 
/*     */       
/*  79 */       M_Helper.writeStringToBuffer(buffer, army.key);
/*  80 */       buffer.putInt(army.civID);
/*     */       
/*  82 */       buffer.putFloat(army.fMorale);
/*     */ 
/*     */       
/*  85 */       buffer.putInt(army.iArmyRegimentSize);
/*  86 */       for (ArmyRegiment regiment : army.lArmyRegiment) {
/*  87 */         buffer.putInt(regiment.uID);
/*  88 */         buffer.putInt(regiment.aID);
/*  89 */         buffer.putInt(regiment.num);
/*  90 */         buffer.putFloat(regiment.mo);
/*     */       } 
/*     */       
/*  93 */       buffer.limit(buffer.position());
/*  94 */       buffer.position(0);
/*     */       
/*  96 */       return buffer;
/*  97 */     } catch (Exception ex) {
/*  98 */       CFG.exceptionStack(ex);
/*  99 */       return null;
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public static void readBattleData(ByteBuffer buffer) {
/* 105 */     CFG.LOG("readBattleData: " + buffer.position() + ", limit: " + buffer.limit() + " buffer.hasRemaining(): " + buffer.hasRemaining());
/*     */     
/* 107 */     boolean armyCanBeDestroyed = M_Helper.readBoolean(buffer);
/* 108 */     int provinceID = buffer.getInt();
/* 109 */     int roundID = buffer.getInt();
/*     */     
/* 111 */     int attackerCivID = 0;
/* 112 */     int defenderCivID = 0;
/*     */     
/* 114 */     int attackersSize = buffer.getInt();
/* 115 */     for (int i = 0; i < attackersSize; i++) {
/* 116 */       String armyKey = M_Helper.readStringFromBuffer(buffer);
/* 117 */       int civID = buffer.getInt();
/* 118 */       float fMorale = buffer.getFloat();
/*     */       
/* 120 */       if (attackerCivID == 0) {
/* 121 */         attackerCivID = civID;
/*     */       }
/*     */ 
/*     */       
/* 125 */       int iArmyRegimentSize = buffer.getInt();
/* 126 */       List<ArmyRegiment> regiments = new ArrayList<>();
/* 127 */       for (int k = 0; k < iArmyRegimentSize; k++) {
/* 128 */         int uID = buffer.getInt();
/* 129 */         int aID = buffer.getInt();
/* 130 */         int num = buffer.getInt();
/* 131 */         float moraleRegiment = buffer.getFloat();
/*     */         
/* 133 */         ArmyRegiment armyRegiment = new ArmyRegiment(uID, aID);
/* 134 */         armyRegiment.mo = moraleRegiment;
/* 135 */         armyRegiment.num = num;
/*     */         
/* 137 */         regiments.add(armyRegiment);
/*     */       } 
/*     */       
/* 140 */       ArmyDivision armyDivision = Game.getProvince(provinceID).getArmy(armyKey, civID);
/*     */       
/* 142 */       if (armyDivision != null) {
/* 143 */         armyDivision.lArmyRegiment.clear();
/* 144 */         armyDivision.lArmyRegiment = regiments;
/* 145 */         armyDivision.iArmyRegimentSize = armyDivision.lArmyRegiment.size();
/*     */         
/* 147 */         armyDivision.fMorale = fMorale;
/* 148 */         armyDivision.updateArmy(true);
/*     */       } else {
/*     */         
/* 151 */         CFG.LOG("!!! readBattleData !!! armyDivision IS NULL !!! ### !!! " + Game.getCiv(civID).getCivName() + ", province: " + Game.getProvince(provinceID).getProvinceName());
/* 152 */         CFG.LOG("!!! readBattleData !!! armyDivision IS NULL !!! ### !!! " + Game.getCiv(civID).getCivName() + ", province: " + Game.getProvince(provinceID).getProvinceName());
/* 153 */         CFG.LOG("!!! readBattleData !!! armyDivision IS NULL !!! ### !!! " + Game.getCiv(civID).getCivName() + ", province: " + Game.getProvince(provinceID).getProvinceName());
/* 154 */         CFG.LOG("!!! readBattleData !!! armyDivision IS NULL !!! ### !!! " + Game.getCiv(civID).getCivName() + ", province: " + Game.getProvince(provinceID).getProvinceName());
/*     */       } 
/*     */     } 
/*     */     
/* 158 */     int defendersSize = buffer.getInt();
/* 159 */     for (int j = 0; j < defendersSize; j++) {
/* 160 */       String armyKey = M_Helper.readStringFromBuffer(buffer);
/* 161 */       int civID = buffer.getInt();
/* 162 */       float fMorale = buffer.getFloat();
/*     */       
/* 164 */       if (defenderCivID == 0) {
/* 165 */         defenderCivID = civID;
/*     */       }
/*     */ 
/*     */       
/* 169 */       int iArmyRegimentSize = buffer.getInt();
/* 170 */       List<ArmyRegiment> regiments = new ArrayList<>();
/* 171 */       for (int k = 0; k < iArmyRegimentSize; k++) {
/* 172 */         int uID = buffer.getInt();
/* 173 */         int aID = buffer.getInt();
/* 174 */         int num = buffer.getInt();
/* 175 */         float moraleRegiment = buffer.getFloat();
/*     */         
/* 177 */         ArmyRegiment armyRegiment = new ArmyRegiment(uID, aID);
/* 178 */         armyRegiment.mo = moraleRegiment;
/* 179 */         armyRegiment.num = num;
/*     */         
/* 181 */         regiments.add(armyRegiment);
/*     */       } 
/*     */       
/* 184 */       ArmyDivision armyDivision = Game.getProvince(provinceID).getArmy(armyKey, civID);
/*     */       
/* 186 */       if (armyDivision != null) {
/* 187 */         armyDivision.lArmyRegiment.clear();
/* 188 */         armyDivision.lArmyRegiment = regiments;
/* 189 */         armyDivision.iArmyRegimentSize = armyDivision.lArmyRegiment.size();
/*     */         
/* 191 */         armyDivision.fMorale = fMorale;
/* 192 */         armyDivision.updateArmy(true);
/*     */       } else {
/*     */         
/* 195 */         CFG.LOG("!!! readBattleData !!! armyDivision IS NULL !!! ### !!! " + Game.getCiv(civID).getCivName() + ", province: " + Game.getProvince(provinceID).getProvinceName());
/* 196 */         CFG.LOG("!!! readBattleData !!! armyDivision IS NULL !!! ### !!! " + Game.getCiv(civID).getCivName() + ", province: " + Game.getProvince(provinceID).getProvinceName());
/* 197 */         CFG.LOG("!!! readBattleData !!! armyDivision IS NULL !!! ### !!! " + Game.getCiv(civID).getCivName() + ", province: " + Game.getProvince(provinceID).getProvinceName());
/* 198 */         CFG.LOG("!!! readBattleData !!! armyDivision IS NULL !!! ### !!! " + Game.getCiv(civID).getCivName() + ", province: " + Game.getProvince(provinceID).getProvinceName());
/*     */       } 
/*     */     } 
/*     */     
/* 202 */     int battleID = Game.battleManager.getBattleID(provinceID, attackerCivID, defenderCivID);
/*     */     
/* 204 */     if (battleID >= 0) {
/* 205 */       (Game.battleManager.getBattle(battleID)).roundID = roundID;
/* 206 */       Game.battleManager.getBattle(battleID).updateBattle_Summary(armyCanBeDestroyed);
/*     */       
/*     */       try {
/* 209 */         Game.getProvince((Game.battleManager.getBattle(battleID)).provinceID).updateIsUnderSiege();
/* 210 */         SiegeManager.checkForSiege((Game.battleManager.getBattle(battleID)).provinceID);
/* 211 */       } catch (Exception ex) {
/* 212 */         CFG.exceptionStack(ex);
/*     */       } 
/*     */       
/* 215 */       Game.battleManager.removeBattle(battleID);
/*     */     } else {
/*     */       
/* 218 */       CFG.LOG("!!! readBattleData !!! battleID < 0 !!! ### !!!, province: " + Game.getProvince(provinceID).getProvinceName());
/* 219 */       CFG.LOG("!!! readBattleData !!! battleID < 0 !!! ### !!!, province: " + Game.getProvince(provinceID).getProvinceName());
/* 220 */       CFG.LOG("!!! readBattleData !!! battleID < 0 !!! ### !!!, province: " + Game.getProvince(provinceID).getProvinceName());
/* 221 */       CFG.LOG("!!! readBattleData !!! battleID < 0 !!! ### !!!, province: " + Game.getProvince(provinceID).getProvinceName());
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\Steam\Multi\Battle\OLD\M_BattleResult_OLD.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */