/*     */ package aoc.kingdoms.lukasz.jakowski.AI.Army;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Army.M_Army_Add;
/*     */ import aoc.kingdoms.lukasz.map.army.ArmyDivision;
/*     */ import aoc.kingdoms.lukasz.map.army.ArmyManager;
/*     */ import aoc.kingdoms.lukasz.map.army.ArmyRegiment;
/*     */ import java.util.ArrayList;
/*     */ 
/*     */ public class AI_SplitArmy
/*     */ {
/*     */   public static String splitArmy(AI_Army_Composition newAmyComp, int provinceID, String armyKey) {
/*  13 */     ArmyDivision armyDivision = Game.getProvince(provinceID).getArmy(armyKey);
/*     */     
/*  15 */     if (armyDivision != null) {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*  21 */       ArmyDivision newArmy = new ArmyDivision(armyDivision.civID, provinceID, new ArrayList());
/*     */       
/*  23 */       if (newAmyComp.numFirstLine > 0) {
/*  24 */         for (int i = armyDivision.iArmyRegimentSize - 1; i >= 0; i--) {
/*  25 */           if (((ArmyManager.Data_UnitTypes)ArmyManager.lUnitsTypes.get(((ArmyRegiment)armyDivision.lArmyRegiment.get(i)).uID)).Line == 0) {
/*  26 */             newArmy.addRegiment(armyDivision.lArmyRegiment.get(i));
/*  27 */             armyDivision.removeRegiment(i);
/*     */             
/*  29 */             newAmyComp.numFirstLine--;
/*     */             
/*  31 */             if (newAmyComp.numFirstLine <= 0) {
/*     */               break;
/*     */             }
/*     */           } 
/*     */         } 
/*     */       }
/*     */       
/*  38 */       if (newAmyComp.numFlank > 0) {
/*  39 */         for (int i = armyDivision.iArmyRegimentSize - 1; i >= 0; i--) {
/*  40 */           if (((ArmyManager.Data_UnitTypes)ArmyManager.lUnitsTypes.get(((ArmyRegiment)armyDivision.lArmyRegiment.get(i)).uID)).Line == 1) {
/*  41 */             newArmy.addRegiment(armyDivision.lArmyRegiment.get(i));
/*  42 */             armyDivision.removeRegiment(i);
/*     */             
/*  44 */             newAmyComp.numFlank--;
/*     */             
/*  46 */             if (newAmyComp.numFlank <= 0) {
/*     */               break;
/*     */             }
/*     */           } 
/*     */         } 
/*     */       }
/*     */       
/*  53 */       if (newAmyComp.numSupport > 0) {
/*  54 */         for (int i = armyDivision.iArmyRegimentSize - 1; i >= 0; i--) {
/*  55 */           if (((ArmyManager.Data_UnitTypes)ArmyManager.lUnitsTypes.get(((ArmyRegiment)armyDivision.lArmyRegiment.get(i)).uID)).Line == 2 && 
/*  56 */             !((ArmyManager.Data_Army)((ArrayList)ArmyManager.lArmy.get(((ArmyRegiment)armyDivision.lArmyRegiment.get(i)).uID)).get(((ArmyRegiment)armyDivision.lArmyRegiment.get(i)).aID)).SiegeUnit && !((ArmyManager.Data_Army)((ArrayList)ArmyManager.lArmy.get(((ArmyRegiment)armyDivision.lArmyRegiment.get(i)).uID)).get(((ArmyRegiment)armyDivision.lArmyRegiment.get(i)).aID)).isSettler) {
/*  57 */             newArmy.addRegiment(armyDivision.lArmyRegiment.get(i));
/*  58 */             armyDivision.removeRegiment(i);
/*     */             
/*  60 */             newAmyComp.numSupport--;
/*     */             
/*  62 */             if (newAmyComp.numSupport <= 0) {
/*     */               break;
/*     */             }
/*     */           } 
/*     */         } 
/*     */       }
/*     */ 
/*     */       
/*  70 */       if (newAmyComp.numSiege > 0) {
/*  71 */         for (int i = armyDivision.iArmyRegimentSize - 1; i >= 0; i--) {
/*  72 */           if (((ArmyManager.Data_UnitTypes)ArmyManager.lUnitsTypes.get(((ArmyRegiment)armyDivision.lArmyRegiment.get(i)).uID)).Line == 2 && 
/*  73 */             ((ArmyManager.Data_Army)((ArrayList)ArmyManager.lArmy.get(((ArmyRegiment)armyDivision.lArmyRegiment.get(i)).uID)).get(((ArmyRegiment)armyDivision.lArmyRegiment.get(i)).aID)).SiegeUnit && !((ArmyManager.Data_Army)((ArrayList)ArmyManager.lArmy.get(((ArmyRegiment)armyDivision.lArmyRegiment.get(i)).uID)).get(((ArmyRegiment)armyDivision.lArmyRegiment.get(i)).aID)).isSettler) {
/*  74 */             newArmy.addRegiment(armyDivision.lArmyRegiment.get(i));
/*  75 */             armyDivision.removeRegiment(i);
/*     */             
/*  77 */             newAmyComp.numSiege--;
/*     */             
/*  79 */             if (newAmyComp.numSiege <= 0) {
/*     */               break;
/*     */             }
/*     */           } 
/*     */         } 
/*     */       }
/*     */ 
/*     */       
/*  87 */       if (newArmy.iArmyRegimentSize > 0) {
/*  88 */         int armyID = Game.getProvince(provinceID).getArmyKeyID(armyKey);
/*     */         
/*  90 */         if (armyID >= 0) {
/*  91 */           Game.getProvince(provinceID).updateRegiment(armyID, armyDivision.lArmyRegiment);
/*     */           
/*  93 */           ArmyDivision armyDivision1 = new ArmyDivision(armyDivision.civID, provinceID, newArmy.lArmyRegiment);
/*     */           
/*  95 */           M_Army_Add.serializeArmy(armyDivision1);
/*     */           
/*  97 */           return Game.getProvince(provinceID).addArmy(armyDivision1);
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/* 102 */     return null;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\AI\Army\AI_SplitArmy.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */