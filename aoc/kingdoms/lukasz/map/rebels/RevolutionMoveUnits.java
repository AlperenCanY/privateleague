/*     */ package aoc.kingdoms.lukasz.map.rebels;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*     */ import aoc.kingdoms.lukasz.jakowski.SaveLoad.SaveGameManager;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.MoveUnits.M_MoveUnits_Cancel;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.MoveUnits.M_MoveUnits_Command_2;
/*     */ import aoc.kingdoms.lukasz.map.SiegeManager;
/*     */ import aoc.kingdoms.lukasz.map.moveUnits.MoveUnits;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class RevolutionMoveUnits
/*     */ {
/*  20 */   public List<MoveUnits> lMoveUnits = new ArrayList<>();
/*     */   
/*     */   public int iMoveUnitsSize;
/*     */ 
/*     */   
/*     */   public void clearData() {
/*  26 */     this.lMoveUnits.clear();
/*  27 */     this.iMoveUnitsSize = 0;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void removeAllRebelsArmiesMovingToCiv(int civID) {
/*  33 */     for (int i = this.lMoveUnits.size() - 1; i >= 0; i--) {
/*  34 */       if (Game.getProvince(((MoveUnits)this.lMoveUnits.get(i)).getToProvinceLastID()).getCivID() == civID) {
/*  35 */         Game.getProvince(((MoveUnits)this.lMoveUnits.get(i)).getFromProvinceID()).removeArmy(((MoveUnits)this.lMoveUnits.get(i)).key);
/*  36 */         Game.revolutionManager.removeArmyPosition(((MoveUnits)this.lMoveUnits.get(i)).getFromProvinceID(), ((MoveUnits)this.lMoveUnits.get(i)).key);
/*     */         
/*  38 */         this.lMoveUnits.remove(i);
/*  39 */         this.iMoveUnitsSize = this.lMoveUnits.size();
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void updateMoveInBattle(String key, boolean inBattle) {
/*     */     try {
/*  48 */       for (int i = 0; i < this.iMoveUnitsSize; i++) {
/*  49 */         if (((MoveUnits)this.lMoveUnits.get(i)).key.equals(key)) {
/*  50 */           ((MoveUnits)this.lMoveUnits.get(i)).inBattle = inBattle;
/*     */           
/*     */           return;
/*     */         } 
/*     */       } 
/*  55 */     } catch (Exception ex) {
/*  56 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */   
/*     */   public final boolean newMove(int fromProvinceID, int toProvinceID, String key, int extraArmyY, boolean retreat) {
/*     */     try {
/*  62 */       if (fromProvinceID == toProvinceID) {
/*  63 */         return false;
/*     */       }
/*     */       
/*  66 */       SiegeManager.checkForSiege(fromProvinceID);
/*     */       
/*  68 */       if (Game.getProvinceData4(fromProvinceID).isUnderSiege()) {
/*  69 */         int i = Game.getProvince(fromProvinceID).getArmyKeyID(key);
/*     */         
/*  71 */         if (i >= 0) {
/*  72 */           (Game.getProvince(fromProvinceID).getArmy(i)).inMovement = false;
/*  73 */           removeMove((Game.getProvince(fromProvinceID).getArmy(i)).key);
/*     */           
/*  75 */           M_MoveUnits_Cancel.serializeCommand((Game.getProvince(fromProvinceID).getArmy(i)).civID, (Game.getProvince(fromProvinceID).getArmy(i)).key);
/*     */         } 
/*     */         
/*  78 */         return true;
/*     */       } 
/*     */       
/*  81 */       int armyID = Game.getProvince(fromProvinceID).getArmyKeyID(key);
/*     */       
/*  83 */       if (armyID >= 0) {
/*  84 */         if ((Game.getProvince(fromProvinceID).getArmy(armyID)).inBattle && 
/*  85 */           Game.battleManager.isArmyInBattle(fromProvinceID, key)) {
/*  86 */           return false;
/*     */         }
/*     */ 
/*     */         
/*  90 */         int civID = (Game.getProvince(fromProvinceID).getArmy(armyID)).civID;
/*     */ 
/*     */ 
/*     */         
/*  94 */         MoveUnits nMoveUnits = new MoveUnits(civID, fromProvinceID, toProvinceID, key, extraArmyY, retreat, false);
/*     */         
/*  96 */         if (nMoveUnits.iRouteSize > 2 && 
/*  97 */           nMoveUnits.haveSeaProvince()) {
/*  98 */           MoveUnits nMoveUnitsLand = new MoveUnits(civID, fromProvinceID, toProvinceID, key, extraArmyY, retreat, true);
/*     */           
/* 100 */           if (nMoveUnitsLand.iRouteSize > 1 && 
/* 101 */             nMoveUnitsLand.getWidthTotal() < nMoveUnits.getWidthTotal()) {
/* 102 */             nMoveUnits = nMoveUnitsLand;
/* 103 */             nMoveUnitsLand = null;
/*     */           } 
/*     */         } 
/*     */ 
/*     */ 
/*     */         
/* 109 */         if (nMoveUnits.iRouteSize > 1) {
/* 110 */           for (int i = 0; i < this.iMoveUnitsSize; i++) {
/* 111 */             if (((MoveUnits)this.lMoveUnits.get(i)).key.equals(key)) {
/* 112 */               if (((MoveUnits)this.lMoveUnits.get(i)).inRetreat) {
/* 113 */                 return false;
/*     */               }
/*     */               
/* 116 */               if (((MoveUnits)this.lMoveUnits.get(i)).getToProvinceID() == nMoveUnits.getToProvinceID()) {
/* 117 */                 nMoveUnits.doneMovementProgressWidth = ((MoveUnits)this.lMoveUnits.get(i)).doneMovementProgressWidth;
/* 118 */                 nMoveUnits.movementProgressOverWidth = ((MoveUnits)this.lMoveUnits.get(i)).movementProgressOverWidth;
/* 119 */                 nMoveUnits.currentMovementProgressWidth = ((MoveUnits)this.lMoveUnits.get(i)).currentMovementProgressWidth;
/* 120 */                 nMoveUnits.lCurrentMovingTime = ((MoveUnits)this.lMoveUnits.get(i)).lCurrentMovingTime;
/* 121 */                 nMoveUnits.fCurrentMovingPercentage = ((MoveUnits)this.lMoveUnits.get(i)).fCurrentMovingPercentage;
/*     */                 
/* 123 */                 this.lMoveUnits.remove(i);
/* 124 */                 this.iMoveUnitsSize = this.lMoveUnits.size();
/*     */                 break;
/*     */               } 
/* 127 */               if (((MoveUnits)this.lMoveUnits.get(i)).getProgressPerc() >= GameValues.army.MOVE_UNITS_LOCKED_MOVE) {
/* 128 */                 nMoveUnits = new MoveUnits(civID, ((MoveUnits)this.lMoveUnits.get(i)).getToProvinceID(), toProvinceID, key, ((MoveUnits)this.lMoveUnits.get(i)).extraArmyY, ((MoveUnits)this.lMoveUnits.get(i)).getFromProvinceID());
/*     */                 
/* 130 */                 if (nMoveUnits.iRouteSize > 1) {
/* 131 */                   nMoveUnits.doneMovementProgressWidth = ((MoveUnits)this.lMoveUnits.get(i)).doneMovementProgressWidth;
/* 132 */                   nMoveUnits.movementProgressOverWidth = ((MoveUnits)this.lMoveUnits.get(i)).movementProgressOverWidth;
/* 133 */                   nMoveUnits.currentMovementProgressWidth = ((MoveUnits)this.lMoveUnits.get(i)).currentMovementProgressWidth;
/* 134 */                   nMoveUnits.lCurrentMovingTime = ((MoveUnits)this.lMoveUnits.get(i)).lCurrentMovingTime;
/* 135 */                   nMoveUnits.fCurrentMovingPercentage = ((MoveUnits)this.lMoveUnits.get(i)).fCurrentMovingPercentage;
/*     */                   
/* 137 */                   this.lMoveUnits.set(i, nMoveUnits);
/*     */                   
/* 139 */                   (Game.getProvince(fromProvinceID).getArmy(armyID)).inRetreat = retreat;
/* 140 */                   return true;
/*     */                 } 
/*     */                 
/* 143 */                 return false;
/*     */               } 
/*     */ 
/*     */               
/* 147 */               this.lMoveUnits.remove(i);
/* 148 */               this.iMoveUnitsSize = this.lMoveUnits.size();
/*     */ 
/*     */               
/*     */               break;
/*     */             } 
/*     */           } 
/*     */ 
/*     */           
/* 156 */           M_MoveUnits_Command_2.moveUnitsCommands.add(new M_MoveUnits_Command_2.MoveUnitsCommand((Game.getProvince(fromProvinceID).getArmy(armyID)).civID, nMoveUnits));
/*     */           
/* 158 */           this.lMoveUnits.add(nMoveUnits);
/* 159 */           this.iMoveUnitsSize = this.lMoveUnits.size();
/*     */           
/* 161 */           (Game.getProvince(fromProvinceID).getArmy(armyID)).inRetreat = retreat;
/* 162 */           Game.getProvince(fromProvinceID).getArmy(armyID).setInMovement(true);
/* 163 */           Game.getProvince(fromProvinceID).updateArmyPosY();
/*     */           
/* 165 */           Game.getProvince(fromProvinceID).updateIsUnderSiege();
/*     */           
/* 167 */           return true;
/*     */         } 
/*     */         
/* 170 */         return false;
/*     */       }
/*     */     
/* 173 */     } catch (Exception ex) {
/* 174 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */     
/* 177 */     return false;
/*     */   }
/*     */   
/*     */   public void addMove(M_MoveUnits_Command_2.MoveUnitsCommand moveUnitsCommand) {
/* 181 */     MoveUnits moveUnits = new MoveUnits(moveUnitsCommand);
/*     */     
/* 183 */     this.lMoveUnits.add(moveUnits);
/* 184 */     this.iMoveUnitsSize = this.lMoveUnits.size();
/*     */     
/* 186 */     int armyID = Game.getProvince(moveUnits.getFromProvinceID()).getArmyKeyID(moveUnits.key);
/*     */     
/* 188 */     if (armyID >= 0) {
/* 189 */       (Game.getProvince(moveUnits.getFromProvinceID()).getArmy(armyID)).inRetreat = moveUnitsCommand.inRetreat;
/* 190 */       Game.getProvince(moveUnits.getFromProvinceID()).getArmy(armyID).setInMovement(true);
/*     */     } 
/*     */     
/* 193 */     Game.getProvince(moveUnits.getFromProvinceID()).updateArmyPosY();
/* 194 */     Game.getProvince(moveUnits.getFromProvinceID()).updateIsUnderSiege();
/*     */   }
/*     */   
/*     */   public final void updateMoveUnits_Load(SaveGameManager.Save_Civ_MoveUnits civMoveUnits, boolean nInRetreat, boolean nInBattle) {
/* 198 */     for (int i = this.iMoveUnitsSize - 1; i >= 0; i--) {
/* 199 */       if (((MoveUnits)this.lMoveUnits.get(i)).key.equals(civMoveUnits.k)) {
/* 200 */         ((MoveUnits)this.lMoveUnits.get(i)).currentMovementProgressWidth = civMoveUnits.m;
/*     */         
/* 202 */         ((MoveUnits)this.lMoveUnits.get(i)).inRetreat = nInRetreat;
/* 203 */         ((MoveUnits)this.lMoveUnits.get(i)).inBattle = nInBattle;
/*     */         return;
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   public final boolean removeMove(String key) {
/* 210 */     for (int i = 0; i < this.iMoveUnitsSize; i++) {
/* 211 */       if (((MoveUnits)this.lMoveUnits.get(i)).key.equals(key)) {
/* 212 */         int tID = Game.getProvince(((MoveUnits)this.lMoveUnits.get(i)).getFromProvinceID()).getArmyKeyID(((MoveUnits)this.lMoveUnits.get(i)).key);
/*     */         
/* 214 */         if (tID >= 0) {
/* 215 */           Game.getProvince(((MoveUnits)this.lMoveUnits.get(i)).getFromProvinceID()).getArmy(tID).setInMovement(false);
/* 216 */           (Game.getProvince(((MoveUnits)this.lMoveUnits.get(i)).getFromProvinceID()).getArmy(tID)).iShiftX_Scaled = 0;
/* 217 */           (Game.getProvince(((MoveUnits)this.lMoveUnits.get(i)).getFromProvinceID()).getArmy(tID)).iShiftY_Scaled = 0;
/*     */         } 
/*     */         
/* 220 */         this.lMoveUnits.remove(i);
/* 221 */         this.iMoveUnitsSize = this.lMoveUnits.size();
/* 222 */         return true;
/*     */       } 
/*     */     } 
/*     */     
/* 226 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public final void removeMove(int i) {
/* 231 */     int tID = Game.getProvince(((MoveUnits)this.lMoveUnits.get(i)).getFromProvinceID()).getArmyKeyID(((MoveUnits)this.lMoveUnits.get(i)).key);
/*     */     
/* 233 */     if (tID >= 0) {
/* 234 */       Game.getProvince(((MoveUnits)this.lMoveUnits.get(i)).getFromProvinceID()).getArmy(tID).setInMovement(false);
/* 235 */       (Game.getProvince(((MoveUnits)this.lMoveUnits.get(i)).getFromProvinceID()).getArmy(tID)).inRetreat = false;
/* 236 */       (Game.getProvince(((MoveUnits)this.lMoveUnits.get(i)).getFromProvinceID()).getArmy(tID)).iShiftX_Scaled = 0;
/* 237 */       (Game.getProvince(((MoveUnits)this.lMoveUnits.get(i)).getFromProvinceID()).getArmy(tID)).iShiftY_Scaled = 0;
/*     */     } 
/*     */     
/* 240 */     this.lMoveUnits.remove(i);
/* 241 */     this.iMoveUnitsSize = this.lMoveUnits.size();
/*     */   }
/*     */   
/*     */   public boolean isArmyAlreadyMoving(int fromProvinceID, int toProvinceID) {
/* 245 */     for (int i = 0; i < this.iMoveUnitsSize; i++) {
/* 246 */       if (((MoveUnits)this.lMoveUnits.get(i)).getFromProvinceID() == fromProvinceID && ((MoveUnits)this.lMoveUnits.get(i)).getToProvinceLastID() == toProvinceID) {
/* 247 */         return true;
/*     */       }
/*     */     } 
/*     */     
/* 251 */     return false;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\map\rebels\RevolutionMoveUnits.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */