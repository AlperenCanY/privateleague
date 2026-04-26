/*     */ package aoc.kingdoms.lukasz.map;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Army.M_Army_Add;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization.M_Gold;
/*     */ import aoc.kingdoms.lukasz.map.army.ArmyDivision;
/*     */ import aoc.kingdoms.lukasz.map.army.ArmyManager;
/*     */ import aoc.kingdoms.lukasz.map.army.ArmyRegiment;
/*     */ import aoc.kingdoms.lukasz.map.battles.BattleManager;
/*     */ import aoc.kingdoms.lukasz.map.technology.TechnologyTree;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ public class MercenariesManager
/*     */ {
/*     */   public static class MercenaryArmy {
/*  18 */     public List<Integer> iUnitID = new ArrayList<>();
/*  19 */     public List<Integer> iArmyID = new ArrayList<>();
/*     */     
/*     */     public int iCost;
/*     */     
/*     */     public void addArmy(int iUnitID, int iArmyID) {
/*  24 */       this.iUnitID.add(Integer.valueOf(iUnitID));
/*  25 */       this.iArmyID.add(Integer.valueOf(iArmyID));
/*     */     }
/*     */     
/*     */     public void buildCost(int civID) {
/*  29 */       for (int i = this.iUnitID.size() - 1; i >= 0; i--) {
/*  30 */         this.iCost += ArmyManager.getRecruitmentCost(civID, -1, ((Integer)this.iUnitID.get(i)).intValue(), ((Integer)this.iArmyID.get(i)).intValue(), ArmyManager.getRecruitmentCost_Regiments(civID) + i);
/*     */       }
/*     */       
/*  33 */       this.iCost = (int)(this.iCost * GameValues.army.MERCENARIES_COST_EXTRA_PER_REGIMENT);
/*     */     }
/*     */   }
/*     */   
/*     */   public static class BestArmy {
/*     */     public int iUnitID;
/*     */     public int iArmyID;
/*     */     
/*     */     public BestArmy(int iUnitID, int iArmyID) {
/*  42 */       this.iUnitID = iUnitID;
/*  43 */       this.iArmyID = iArmyID;
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public static List<MercenaryArmy> getMercenaryArmies(int civID) {
/*  49 */     List<MercenaryArmy> out = new ArrayList<>();
/*     */     
/*  51 */     int width = BattleManager.getBattleWidth(civID);
/*     */     
/*  53 */     if (width > 3) {
/*  54 */       for (int a = 0; a < GameValues.army.MERCENARIES_LIMIT_TO_CHOOSE_FROM; a++) {
/*  55 */         List<BestArmy> bestUnits = new ArrayList<>();
/*  56 */         MercenaryArmy mercenaryArmy = new MercenaryArmy();
/*     */         
/*  58 */         int limit = (int)Math.max(2.0F, width * (a + 1.0F) / GameValues.army.MERCENARIES_LIMIT_TO_CHOOSE_FROM);
/*  59 */         int random = 0;
/*     */         
/*  61 */         List<MercenaryArmy> tempMercenary = new ArrayList<>();
/*     */         
/*     */         int i;
/*     */         
/*  65 */         for (i = 0; i < (Game.getCiv(civID)).unitsBest.size(); i++) {
/*  66 */           if ((((ArmyManager.Data_UnitTypes)ArmyManager.lUnitsTypes.get(((TechnologyTree.Unit)(Game.getCiv(civID)).unitsBest.get(i)).unitID)).Line == 0 || ((ArmyManager.Data_UnitTypes)ArmyManager.lUnitsTypes.get(((TechnologyTree.Unit)(Game.getCiv(civID)).unitsBest.get(i)).unitID)).Line == 1) && 
/*  67 */             !((ArmyManager.Data_Army)((ArrayList)ArmyManager.lArmy.get(((TechnologyTree.Unit)(Game.getCiv(civID)).unitsBest.get(i)).unitID)).get(((TechnologyTree.Unit)(Game.getCiv(civID)).unitsBest.get(i)).armyID)).isSettler)
/*     */           {
/*  69 */             bestUnits.add(new BestArmy(((TechnologyTree.Unit)(Game.getCiv(civID)).unitsBest.get(i)).unitID, ((TechnologyTree.Unit)(Game.getCiv(civID)).unitsBest.get(i)).armyID));
/*     */           }
/*     */         } 
/*     */         
/*  73 */         if (bestUnits.size() > 0) {
/*  74 */           for (i = 0; i < bestUnits.size(); i++) {
/*  75 */             tempMercenary.add(new MercenaryArmy());
/*     */           }
/*     */           
/*  78 */           for (i = 0; i < limit; i++) {
/*  79 */             random = Game.oR.nextInt(bestUnits.size());
/*  80 */             ((MercenaryArmy)tempMercenary.get(random)).addArmy(((BestArmy)bestUnits.get(random)).iUnitID, ((BestArmy)bestUnits.get(random)).iArmyID);
/*     */           } 
/*     */           
/*  83 */           for (i = 0; i < tempMercenary.size(); i++) {
/*  84 */             for (int j = 0; j < ((MercenaryArmy)tempMercenary.get(i)).iUnitID.size(); j++) {
/*  85 */               mercenaryArmy.addArmy(((Integer)((MercenaryArmy)tempMercenary.get(i)).iUnitID.get(j)).intValue(), ((Integer)((MercenaryArmy)tempMercenary.get(i)).iArmyID.get(j)).intValue());
/*     */             }
/*     */           } 
/*     */         } 
/*     */ 
/*     */         
/*  91 */         tempMercenary.clear();
/*  92 */         bestUnits.clear();
/*     */ 
/*     */ 
/*     */         
/*  96 */         for (i = 0; i < (Game.getCiv(civID)).unitsBest.size(); i++) {
/*  97 */           if (((ArmyManager.Data_UnitTypes)ArmyManager.lUnitsTypes.get(((TechnologyTree.Unit)(Game.getCiv(civID)).unitsBest.get(i)).unitID)).Line == 2 && !((ArmyManager.Data_Army)((ArrayList)ArmyManager.lArmy.get(((TechnologyTree.Unit)(Game.getCiv(civID)).unitsBest.get(i)).unitID)).get(((TechnologyTree.Unit)(Game.getCiv(civID)).unitsBest.get(i)).armyID)).isSettler) {
/*  98 */             bestUnits.add(new BestArmy(((TechnologyTree.Unit)(Game.getCiv(civID)).unitsBest.get(i)).unitID, ((TechnologyTree.Unit)(Game.getCiv(civID)).unitsBest.get(i)).armyID));
/*     */           }
/*     */         } 
/*     */         
/* 102 */         if (bestUnits.size() > 0) {
/* 103 */           for (i = 0; i < bestUnits.size(); i++) {
/* 104 */             tempMercenary.add(new MercenaryArmy());
/*     */           }
/*     */           
/* 107 */           for (i = 0; i < limit; i++) {
/* 108 */             random = Game.oR.nextInt(bestUnits.size());
/* 109 */             ((MercenaryArmy)tempMercenary.get(random)).addArmy(((BestArmy)bestUnits.get(random)).iUnitID, ((BestArmy)bestUnits.get(random)).iArmyID);
/*     */           } 
/*     */           
/* 112 */           for (i = 0; i < tempMercenary.size(); i++) {
/* 113 */             for (int j = 0; j < ((MercenaryArmy)tempMercenary.get(i)).iUnitID.size(); j++) {
/* 114 */               mercenaryArmy.addArmy(((Integer)((MercenaryArmy)tempMercenary.get(i)).iUnitID.get(j)).intValue(), ((Integer)((MercenaryArmy)tempMercenary.get(i)).iArmyID.get(j)).intValue());
/*     */             }
/*     */           } 
/*     */         } 
/*     */ 
/*     */         
/* 120 */         tempMercenary.clear();
/* 121 */         bestUnits.clear();
/*     */         
/* 123 */         if (mercenaryArmy.iUnitID.size() > 0) {
/* 124 */           mercenaryArmy.buildCost(civID);
/* 125 */           out.add(mercenaryArmy);
/*     */         } 
/*     */       } 
/*     */     }
/*     */     
/* 130 */     return out;
/*     */   }
/*     */   
/*     */   public static final boolean recruitMercenaries(int civID, int provinceID, MercenaryArmy mercenaryArmy) {
/* 134 */     if ((Game.getCiv(civID)).fGold < mercenaryArmy.iCost) {
/* 135 */       return false;
/*     */     }
/*     */     
/* 138 */     List<ArmyRegiment> nArmyRegiment = new ArrayList<>();
/* 139 */     for (int i = 0, iSize = mercenaryArmy.iUnitID.size(); i < iSize; i++) {
/* 140 */       nArmyRegiment.add(new ArmyRegiment(((Integer)mercenaryArmy.iUnitID.get(i)).intValue(), ((Integer)mercenaryArmy.iArmyID.get(i)).intValue()));
/*     */     }
/*     */     
/* 143 */     ArmyDivision nArmyDivision = new ArmyDivision(civID, provinceID, nArmyRegiment);
/*     */     
/* 145 */     Game.getProvince(provinceID).addArmy(nArmyDivision);
/* 146 */     (Game.getCiv(civID)).fGold -= mercenaryArmy.iCost;
/*     */     
/* 148 */     M_Army_Add.serializeArmy(nArmyDivision);
/* 149 */     M_Gold.serializeCommand(civID, -mercenaryArmy.iCost);
/*     */     
/* 151 */     Game.gameThread.addCivUpdateArmyMaintenance(civID);
/* 152 */     return true;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\map\MercenariesManager.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */