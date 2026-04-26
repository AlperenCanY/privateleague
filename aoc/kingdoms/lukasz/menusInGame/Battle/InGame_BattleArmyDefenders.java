/*     */ package aoc.kingdoms.lukasz.menusInGame.Battle;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.map.army.ArmyManager;
/*     */ import aoc.kingdoms.lukasz.map.battles.BattleRegiment;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonArmyBattle;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ public class InGame_BattleArmyDefenders
/*     */   extends Menu {
/*  17 */   public static int mPosX = 0;
/*  18 */   public static int mPosY = 0;
/*  19 */   public static int mWidth = 0;
/*     */   
/*     */   public class BattleStatsRegiments {
/*     */     int unitTypeID;
/*     */     int armyID;
/*     */     int numOfUnits;
/*     */     int numOfRegiments;
/*     */     int iCivID;
/*     */     
/*     */     public BattleStatsRegiments(int unitTypeID, int armyID, int numOfUnits, int iCivID) {
/*  29 */       this.unitTypeID = unitTypeID;
/*  30 */       this.armyID = armyID;
/*  31 */       this.numOfUnits = numOfUnits;
/*  32 */       this.numOfRegiments = 1;
/*  33 */       this.iCivID = iCivID;
/*     */     }
/*     */   }
/*     */   
/*  37 */   private List<BattleStatsRegiments> tRegiments = new ArrayList<>();
/*     */   
/*     */   public void addRegiment(int unitTypeID, int armyID, int numOfUnits, int iCivID) {
/*  40 */     for (int i = 0, iSize = this.tRegiments.size(); i < iSize; i++) {
/*  41 */       if (((BattleStatsRegiments)this.tRegiments.get(i)).unitTypeID == unitTypeID && ((BattleStatsRegiments)this.tRegiments.get(i)).armyID == armyID) {
/*  42 */         ((BattleStatsRegiments)this.tRegiments.get(i)).numOfUnits += numOfUnits;
/*  43 */         ((BattleStatsRegiments)this.tRegiments.get(i)).numOfRegiments++;
/*     */         
/*     */         return;
/*     */       } 
/*     */     } 
/*  48 */     this.tRegiments.add(new BattleStatsRegiments(unitTypeID, armyID, numOfUnits, iCivID));
/*     */   }
/*     */   
/*     */   public InGame_BattleArmyDefenders() {
/*  52 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  54 */     int buttonX = CFG.PADDING;
/*  55 */     int buttonY = 0;
/*     */     
/*  57 */     if (InGame_Battle.battleID >= 0) {
/*  58 */       int i, iSize; for (i = 0, iSize = (Game.battleManager.getBattle(InGame_Battle.battleID)).attackingArmy.firstLine.size(); i < iSize; i++) {
/*  59 */         if ((Game.battleManager.getBattle(InGame_Battle.battleID)).attackingArmy.firstLine.get(i) != null) {
/*  60 */           addRegiment(((BattleRegiment)(Game.battleManager.getBattle(InGame_Battle.battleID)).attackingArmy.firstLine.get(i)).aR.uID, ((BattleRegiment)(Game.battleManager.getBattle(InGame_Battle.battleID)).attackingArmy.firstLine.get(i)).aR.aID, ((BattleRegiment)(Game.battleManager.getBattle(InGame_Battle.battleID)).attackingArmy.firstLine.get(i)).aR.num, ((BattleRegiment)(Game.battleManager.getBattle(InGame_Battle.battleID)).attackingArmy.firstLine.get(i)).c);
/*     */         }
/*     */       } 
/*     */       
/*  64 */       for (i = 0, iSize = (Game.battleManager.getBattle(InGame_Battle.battleID)).attackingArmy.secondLine.size(); i < iSize; i++) {
/*  65 */         if ((Game.battleManager.getBattle(InGame_Battle.battleID)).attackingArmy.secondLine.get(i) != null) {
/*  66 */           addRegiment(((BattleRegiment)(Game.battleManager.getBattle(InGame_Battle.battleID)).attackingArmy.secondLine.get(i)).aR.uID, ((BattleRegiment)(Game.battleManager.getBattle(InGame_Battle.battleID)).attackingArmy.secondLine.get(i)).aR.aID, ((BattleRegiment)(Game.battleManager.getBattle(InGame_Battle.battleID)).attackingArmy.secondLine.get(i)).aR.num, ((BattleRegiment)(Game.battleManager.getBattle(InGame_Battle.battleID)).attackingArmy.secondLine.get(i)).c);
/*     */         }
/*     */       } 
/*     */       
/*  70 */       for (i = 0, iSize = (Game.battleManager.getBattle(InGame_Battle.battleID)).attackingArmy.reserveFirstLine.size(); i < iSize; i++) {
/*  71 */         addRegiment(((BattleRegiment)(Game.battleManager.getBattle(InGame_Battle.battleID)).attackingArmy.reserveFirstLine.get(i)).aR.uID, ((BattleRegiment)(Game.battleManager.getBattle(InGame_Battle.battleID)).attackingArmy.reserveFirstLine.get(i)).aR.aID, ((BattleRegiment)(Game.battleManager.getBattle(InGame_Battle.battleID)).attackingArmy.reserveFirstLine.get(i)).aR.num, ((BattleRegiment)(Game.battleManager.getBattle(InGame_Battle.battleID)).attackingArmy.reserveFirstLine.get(i)).c);
/*     */       }
/*     */       
/*  74 */       for (i = 0, iSize = (Game.battleManager.getBattle(InGame_Battle.battleID)).attackingArmy.reserveSecondLine.size(); i < iSize; i++) {
/*  75 */         addRegiment(((BattleRegiment)(Game.battleManager.getBattle(InGame_Battle.battleID)).attackingArmy.reserveSecondLine.get(i)).aR.uID, ((BattleRegiment)(Game.battleManager.getBattle(InGame_Battle.battleID)).attackingArmy.reserveSecondLine.get(i)).aR.aID, ((BattleRegiment)(Game.battleManager.getBattle(InGame_Battle.battleID)).attackingArmy.reserveSecondLine.get(i)).aR.num, ((BattleRegiment)(Game.battleManager.getBattle(InGame_Battle.battleID)).attackingArmy.reserveSecondLine.get(i)).c);
/*     */       }
/*     */       
/*  78 */       for (i = 0, iSize = (Game.battleManager.getBattle(InGame_Battle.battleID)).attackingArmy.defeated.size(); i < iSize; i++) {
/*  79 */         addRegiment(((BattleRegiment)(Game.battleManager.getBattle(InGame_Battle.battleID)).attackingArmy.defeated.get(i)).aR.uID, ((BattleRegiment)(Game.battleManager.getBattle(InGame_Battle.battleID)).attackingArmy.defeated.get(i)).aR.aID, ((BattleRegiment)(Game.battleManager.getBattle(InGame_Battle.battleID)).attackingArmy.defeated.get(i)).aR.num, ((BattleRegiment)(Game.battleManager.getBattle(InGame_Battle.battleID)).attackingArmy.defeated.get(i)).c);
/*     */       }
/*     */       
/*  82 */       List<Integer> tSorted = new ArrayList<>();
/*  83 */       List<Integer> tempReg = new ArrayList<>();
/*     */       
/*  85 */       for (int k = 0, m = this.tRegiments.size(); k < m; k++) {
/*  86 */         tempReg.add(Integer.valueOf(k));
/*     */       }
/*     */       
/*  89 */       while (tempReg.size() > 0) {
/*  90 */         int toAdd = 0;
/*     */         
/*  92 */         for (int n = 1, i1 = tempReg.size(); n < i1; n++) {
/*  93 */           if (((BattleStatsRegiments)this.tRegiments.get(((Integer)tempReg.get(toAdd)).intValue())).unitTypeID > ((BattleStatsRegiments)this.tRegiments.get(((Integer)tempReg.get(n)).intValue())).unitTypeID) {
/*  94 */             toAdd = n;
/*     */           }
/*  96 */           else if (((BattleStatsRegiments)this.tRegiments.get(((Integer)tempReg.get(toAdd)).intValue())).unitTypeID == ((BattleStatsRegiments)this.tRegiments.get(((Integer)tempReg.get(n)).intValue())).unitTypeID && ((BattleStatsRegiments)this.tRegiments.get(((Integer)tempReg.get(toAdd)).intValue())).armyID > ((BattleStatsRegiments)this.tRegiments.get(((Integer)tempReg.get(n)).intValue())).armyID) {
/*  97 */             toAdd = n;
/*     */           } 
/*     */         } 
/*     */         
/* 101 */         tSorted.add(tempReg.get(toAdd));
/* 102 */         tempReg.remove(toAdd);
/*     */       } 
/*     */       
/* 105 */       for (int j = 0; j < 3; j++) {
/* 106 */         for (int n = 0, i1 = this.tRegiments.size(); n < i1; n++) {
/* 107 */           if (((ArmyManager.Data_UnitTypes)ArmyManager.lUnitsTypes.get(((BattleStatsRegiments)this.tRegiments.get(((Integer)tSorted.get(n)).intValue())).unitTypeID)).Line == j) {
/* 108 */             menuElements.add(new ButtonArmyBattle("" + ((BattleStatsRegiments)this.tRegiments.get(((Integer)tSorted.get(n)).intValue())).numOfUnits, ((BattleStatsRegiments)this.tRegiments.get(((Integer)tSorted.get(n)).intValue())).numOfRegiments, ((BattleStatsRegiments)this.tRegiments.get(((Integer)tSorted.get(n)).intValue())).iCivID, buttonX, buttonY, ((BattleStatsRegiments)this.tRegiments.get(((Integer)tSorted.get(n)).intValue())).unitTypeID, ((BattleStatsRegiments)this.tRegiments.get(((Integer)tSorted.get(n)).intValue())).armyID, true));
/* 109 */             buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/* 115 */     initMenu(null, mPosX, mPosY, mWidth, 
/*     */ 
/*     */         
/* 118 */         ImageManager.getImage(Images.unitsFrameBattle).getHeight() + ButtonArmyBattle.getStatsHeight() + 1, menuElements, false);
/*     */     
/* 120 */     this.drawScrollPositionAlways = false;
/*     */   }
/*     */ 
/*     */   
/*     */   public void onHovered() {
/* 125 */     super.onHovered();
/*     */     
/* 127 */     Game.menuManager.setOrderOfMenu_InGameBattle();
/*     */   }
/*     */ 
/*     */   
/*     */   public int getMenuPosY() {
/* 132 */     return super.getMenuPosY() + InGame_Battle.nTranslateY;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getPosY() {
/* 137 */     return super.getPosY() + InGame_Battle.nTranslateY;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getPosX() {
/* 142 */     return super.getPosX() + InGame_Battle.nTranslateX;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getMenuPosX() {
/* 147 */     return super.getMenuPosX() + InGame_Battle.nTranslateX;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusInGame\Battle\InGame_BattleArmyDefenders.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */