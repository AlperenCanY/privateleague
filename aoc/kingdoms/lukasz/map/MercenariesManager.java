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
/*     */     public void addArmy(int param1Int1, int param1Int2) {
/*  24 */       this.iUnitID.add(Integer.valueOf(param1Int1));
/*  25 */       this.iArmyID.add(Integer.valueOf(param1Int2));
/*     */     }
/*     */     
/*     */     public void buildCost(int param1Int) {
/*  29 */       for (int i = this.iUnitID.size() - 1; i >= 0; i--) {
/*  30 */         this.iCost += ArmyManager.getRecruitmentCost(param1Int, -1, ((Integer)this.iUnitID.get(i)).intValue(), ((Integer)this.iArmyID.get(i)).intValue(), ArmyManager.getRecruitmentCost_Regiments(param1Int) + i);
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
/*     */     public BestArmy(int param1Int1, int param1Int2) {
/*  42 */       this.iUnitID = param1Int1;
/*  43 */       this.iArmyID = param1Int2;
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public static List<MercenaryArmy> getMercenaryArmies(int paramInt) {
/*  49 */     ArrayList<MercenaryArmy> arrayList = new ArrayList();
/*     */     
/*  51 */     int i = BattleManager.getBattleWidth(paramInt);
/*     */     
/*  53 */     if (i > 3) {
/*  54 */       for (byte b = 0; b < GameValues.army.MERCENARIES_LIMIT_TO_CHOOSE_FROM; b++) {
/*  55 */         ArrayList<BestArmy> arrayList1 = new ArrayList();
/*  56 */         MercenaryArmy mercenaryArmy = new MercenaryArmy();
/*     */         
/*  58 */         int j = (int)Math.max(2.0F, i * (b + 1.0F) / GameValues.army.MERCENARIES_LIMIT_TO_CHOOSE_FROM);
/*  59 */         int k = 0;
/*     */         
/*  61 */         ArrayList<MercenaryArmy> arrayList2 = new ArrayList();
/*     */         
/*     */         byte b1;
/*     */         
/*  65 */         for (b1 = 0; b1 < (Game.getCiv(paramInt)).unitsBest.size(); b1++) {
/*  66 */           if ((((ArmyManager.Data_UnitTypes)ArmyManager.lUnitsTypes.get(((TechnologyTree.Unit)(Game.getCiv(paramInt)).unitsBest.get(b1)).unitID)).Line == 0 || ((ArmyManager.Data_UnitTypes)ArmyManager.lUnitsTypes.get(((TechnologyTree.Unit)(Game.getCiv(paramInt)).unitsBest.get(b1)).unitID)).Line == 1) && 
/*  67 */             !((ArmyManager.Data_Army)((ArrayList)ArmyManager.lArmy.get(((TechnologyTree.Unit)(Game.getCiv(paramInt)).unitsBest.get(b1)).unitID)).get(((TechnologyTree.Unit)(Game.getCiv(paramInt)).unitsBest.get(b1)).armyID)).isSettler)
/*     */           {
/*  69 */             arrayList1.add(new BestArmy(((TechnologyTree.Unit)(Game.getCiv(paramInt)).unitsBest.get(b1)).unitID, ((TechnologyTree.Unit)(Game.getCiv(paramInt)).unitsBest.get(b1)).armyID));
/*     */           }
/*     */         } 
/*     */         
/*  73 */         if (arrayList1.size() > 0) {
/*  74 */           for (b1 = 0; b1 < arrayList1.size(); b1++) {
/*  75 */             arrayList2.add(new MercenaryArmy());
/*     */           }
/*     */           
/*  78 */           for (b1 = 0; b1 < j; b1++) {
/*  79 */             k = Game.oR.nextInt(arrayList1.size());
/*  80 */             ((MercenaryArmy)arrayList2.get(k)).addArmy(((BestArmy)arrayList1.get(k)).iUnitID, ((BestArmy)arrayList1.get(k)).iArmyID);
/*     */           } 
/*     */           
/*  83 */           for (b1 = 0; b1 < arrayList2.size(); b1++) {
/*  84 */             for (byte b2 = 0; b2 < ((MercenaryArmy)arrayList2.get(b1)).iUnitID.size(); b2++) {
/*  85 */               mercenaryArmy.addArmy(((Integer)((MercenaryArmy)arrayList2.get(b1)).iUnitID.get(b2)).intValue(), ((Integer)((MercenaryArmy)arrayList2.get(b1)).iArmyID.get(b2)).intValue());
/*     */             }
/*     */           } 
/*     */         } 
/*     */ 
/*     */         
/*  91 */         arrayList2.clear();
/*  92 */         arrayList1.clear();
/*     */ 
/*     */ 
/*     */         
/*  96 */         for (b1 = 0; b1 < (Game.getCiv(paramInt)).unitsBest.size(); b1++) {
/*  97 */           if (((ArmyManager.Data_UnitTypes)ArmyManager.lUnitsTypes.get(((TechnologyTree.Unit)(Game.getCiv(paramInt)).unitsBest.get(b1)).unitID)).Line == 2 && !((ArmyManager.Data_Army)((ArrayList)ArmyManager.lArmy.get(((TechnologyTree.Unit)(Game.getCiv(paramInt)).unitsBest.get(b1)).unitID)).get(((TechnologyTree.Unit)(Game.getCiv(paramInt)).unitsBest.get(b1)).armyID)).isSettler) {
/*  98 */             arrayList1.add(new BestArmy(((TechnologyTree.Unit)(Game.getCiv(paramInt)).unitsBest.get(b1)).unitID, ((TechnologyTree.Unit)(Game.getCiv(paramInt)).unitsBest.get(b1)).armyID));
/*     */           }
/*     */         } 
/*     */         
/* 102 */         if (arrayList1.size() > 0) {
/* 103 */           for (b1 = 0; b1 < arrayList1.size(); b1++) {
/* 104 */             arrayList2.add(new MercenaryArmy());
/*     */           }
/*     */           
/* 107 */           for (b1 = 0; b1 < j; b1++) {
/* 108 */             k = Game.oR.nextInt(arrayList1.size());
/* 109 */             ((MercenaryArmy)arrayList2.get(k)).addArmy(((BestArmy)arrayList1.get(k)).iUnitID, ((BestArmy)arrayList1.get(k)).iArmyID);
/*     */           } 
/*     */           
/* 112 */           for (b1 = 0; b1 < arrayList2.size(); b1++) {
/* 113 */             for (byte b2 = 0; b2 < ((MercenaryArmy)arrayList2.get(b1)).iUnitID.size(); b2++) {
/* 114 */               mercenaryArmy.addArmy(((Integer)((MercenaryArmy)arrayList2.get(b1)).iUnitID.get(b2)).intValue(), ((Integer)((MercenaryArmy)arrayList2.get(b1)).iArmyID.get(b2)).intValue());
/*     */             }
/*     */           } 
/*     */         } 
/*     */ 
/*     */         
/* 120 */         arrayList2.clear();
/* 121 */         arrayList1.clear();
/*     */         
/* 123 */         if (mercenaryArmy.iUnitID.size() > 0) {
/* 124 */           mercenaryArmy.buildCost(paramInt);
/* 125 */           arrayList.add(mercenaryArmy);
/*     */         } 
/*     */       } 
/*     */     }
/*     */     
/* 130 */     return arrayList;
/*     */   }
/*     */   
/*     */   public static final boolean recruitMercenaries(int paramInt1, int paramInt2, MercenaryArmy paramMercenaryArmy) {
/* 134 */     if ((Game.getCiv(paramInt1)).fGold < paramMercenaryArmy.iCost) {
/* 135 */       return false;
/*     */     }
/*     */     
/* 138 */     ArrayList<ArmyRegiment> arrayList = new ArrayList(); byte b; int i;
/* 139 */     for (b = 0, i = paramMercenaryArmy.iUnitID.size(); b < i; b++) {
/* 140 */       arrayList.add(new ArmyRegiment(((Integer)paramMercenaryArmy.iUnitID.get(b)).intValue(), ((Integer)paramMercenaryArmy.iArmyID.get(b)).intValue()));
/*     */     }
/*     */     
/* 143 */     ArmyDivision armyDivision = new ArmyDivision(paramInt1, paramInt2, arrayList);
/*     */     
/* 145 */     Game.getProvince(paramInt2).addArmy(armyDivision);
/* 146 */     (Game.getCiv(paramInt1)).fGold -= paramMercenaryArmy.iCost;
/*     */     
/* 148 */     M_Army_Add.serializeArmy(armyDivision);
/* 149 */     M_Gold.serializeCommand(paramInt1, -paramMercenaryArmy.iCost);
/*     */     
/* 151 */     Game.gameThread.addCivUpdateArmyMaintenance(paramInt1);
/* 152 */     return true;
/*     */   }
/*     */ }


/* Location:              C:\Users\User\Desktop\privateleague\test74_multiplayer_ready_meeting_gold_20260612.jar!\aoc\kingdoms\lukasz\map\MercenariesManager.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */