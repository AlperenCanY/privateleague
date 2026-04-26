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
/*     */ public class InGame_BattleArmy
/*     */   extends Menu {
/*  17 */   public static int mPosX = 0;
/*  18 */   public static int mPosY = 0;
/*  19 */   public static int mWidth = 0;
/*     */   
/*     */   public class BattleStatsRegiments {
/*     */     public int unitTypeID;
/*     */     public int armyID;
/*     */     public int numOfUnits;
/*     */     public int numOfRegiments;
/*     */     public int iCivID;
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
/*     */   public InGame_BattleArmy() {
/*  52 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  54 */     int buttonX = CFG.PADDING;
/*  55 */     int buttonY = CFG.PADDING;
/*     */     
/*  57 */     if (InGame_Battle.battleID >= 0) {
/*  58 */       int i, iSize; for (i = 0, iSize = (Game.battleManager.getBattle(InGame_Battle.battleID)).defendingArmy.firstLine.size(); i < iSize; i++) {
/*  59 */         if ((Game.battleManager.getBattle(InGame_Battle.battleID)).defendingArmy.firstLine.get(i) != null) {
/*  60 */           addRegiment(((BattleRegiment)(Game.battleManager.getBattle(InGame_Battle.battleID)).defendingArmy.firstLine.get(i)).aR.uID, ((BattleRegiment)(Game.battleManager.getBattle(InGame_Battle.battleID)).defendingArmy.firstLine.get(i)).aR.aID, ((BattleRegiment)(Game.battleManager.getBattle(InGame_Battle.battleID)).defendingArmy.firstLine.get(i)).aR.num, ((BattleRegiment)(Game.battleManager.getBattle(InGame_Battle.battleID)).defendingArmy.firstLine.get(i)).c);
/*     */         }
/*     */       } 
/*     */       
/*  64 */       for (i = 0, iSize = (Game.battleManager.getBattle(InGame_Battle.battleID)).defendingArmy.secondLine.size(); i < iSize; i++) {
/*  65 */         if ((Game.battleManager.getBattle(InGame_Battle.battleID)).defendingArmy.secondLine.get(i) != null) {
/*  66 */           addRegiment(((BattleRegiment)(Game.battleManager.getBattle(InGame_Battle.battleID)).defendingArmy.secondLine.get(i)).aR.uID, ((BattleRegiment)(Game.battleManager.getBattle(InGame_Battle.battleID)).defendingArmy.secondLine.get(i)).aR.aID, ((BattleRegiment)(Game.battleManager.getBattle(InGame_Battle.battleID)).defendingArmy.secondLine.get(i)).aR.num, ((BattleRegiment)(Game.battleManager.getBattle(InGame_Battle.battleID)).defendingArmy.secondLine.get(i)).c);
/*     */         }
/*     */       } 
/*     */       
/*  70 */       for (i = 0, iSize = (Game.battleManager.getBattle(InGame_Battle.battleID)).defendingArmy.reserveFirstLine.size(); i < iSize; i++) {
/*  71 */         addRegiment(((BattleRegiment)(Game.battleManager.getBattle(InGame_Battle.battleID)).defendingArmy.reserveFirstLine.get(i)).aR.uID, ((BattleRegiment)(Game.battleManager.getBattle(InGame_Battle.battleID)).defendingArmy.reserveFirstLine.get(i)).aR.aID, ((BattleRegiment)(Game.battleManager.getBattle(InGame_Battle.battleID)).defendingArmy.reserveFirstLine.get(i)).aR.num, ((BattleRegiment)(Game.battleManager.getBattle(InGame_Battle.battleID)).defendingArmy.reserveFirstLine.get(i)).c);
/*     */       }
/*     */       
/*  74 */       for (i = 0, iSize = (Game.battleManager.getBattle(InGame_Battle.battleID)).defendingArmy.reserveSecondLine.size(); i < iSize; i++) {
/*  75 */         addRegiment(((BattleRegiment)(Game.battleManager.getBattle(InGame_Battle.battleID)).defendingArmy.reserveSecondLine.get(i)).aR.uID, ((BattleRegiment)(Game.battleManager.getBattle(InGame_Battle.battleID)).defendingArmy.reserveSecondLine.get(i)).aR.aID, ((BattleRegiment)(Game.battleManager.getBattle(InGame_Battle.battleID)).defendingArmy.reserveSecondLine.get(i)).aR.num, ((BattleRegiment)(Game.battleManager.getBattle(InGame_Battle.battleID)).defendingArmy.reserveSecondLine.get(i)).c);
/*     */       }
/*     */ 
/*     */       
/*  79 */       for (i = 0, iSize = (Game.battleManager.getBattle(InGame_Battle.battleID)).defendingArmy.defeated.size(); i < iSize; i++) {
/*  80 */         addRegiment(((BattleRegiment)(Game.battleManager.getBattle(InGame_Battle.battleID)).defendingArmy.defeated.get(i)).aR.uID, ((BattleRegiment)(Game.battleManager.getBattle(InGame_Battle.battleID)).defendingArmy.defeated.get(i)).aR.aID, ((BattleRegiment)(Game.battleManager.getBattle(InGame_Battle.battleID)).defendingArmy.defeated.get(i)).aR.num, ((BattleRegiment)(Game.battleManager.getBattle(InGame_Battle.battleID)).defendingArmy.defeated.get(i)).c);
/*     */       }
/*     */ 
/*     */       
/*  84 */       List<Integer> tSorted = new ArrayList<>();
/*  85 */       List<Integer> tempReg = new ArrayList<>();
/*     */       
/*  87 */       for (int k = 0, m = this.tRegiments.size(); k < m; k++) {
/*  88 */         tempReg.add(Integer.valueOf(k));
/*     */       }
/*     */       
/*  91 */       while (tempReg.size() > 0) {
/*  92 */         int toAdd = 0;
/*     */         
/*  94 */         for (int n = 1, i1 = tempReg.size(); n < i1; n++) {
/*  95 */           if (((BattleStatsRegiments)this.tRegiments.get(((Integer)tempReg.get(toAdd)).intValue())).unitTypeID > ((BattleStatsRegiments)this.tRegiments.get(((Integer)tempReg.get(n)).intValue())).unitTypeID) {
/*  96 */             toAdd = n;
/*     */           }
/*  98 */           else if (((BattleStatsRegiments)this.tRegiments.get(((Integer)tempReg.get(toAdd)).intValue())).unitTypeID == ((BattleStatsRegiments)this.tRegiments.get(((Integer)tempReg.get(n)).intValue())).unitTypeID && ((BattleStatsRegiments)this.tRegiments.get(((Integer)tempReg.get(toAdd)).intValue())).armyID > ((BattleStatsRegiments)this.tRegiments.get(((Integer)tempReg.get(n)).intValue())).armyID) {
/*  99 */             toAdd = n;
/*     */           } 
/*     */         } 
/*     */         
/* 103 */         tSorted.add(tempReg.get(toAdd));
/* 104 */         tempReg.remove(toAdd);
/*     */       } 
/*     */       
/* 107 */       for (int j = 0; j < 3; j++) {
/* 108 */         for (int n = 0, i1 = this.tRegiments.size(); n < i1; n++) {
/* 109 */           if (((ArmyManager.Data_UnitTypes)ArmyManager.lUnitsTypes.get(((BattleStatsRegiments)this.tRegiments.get(((Integer)tSorted.get(n)).intValue())).unitTypeID)).Line == j) {
/* 110 */             menuElements.add(new ButtonArmyBattle("" + ((BattleStatsRegiments)this.tRegiments.get(((Integer)tSorted.get(n)).intValue())).numOfUnits, ((BattleStatsRegiments)this.tRegiments.get(((Integer)tSorted.get(n)).intValue())).numOfRegiments, ((BattleStatsRegiments)this.tRegiments.get(((Integer)tSorted.get(n)).intValue())).iCivID, buttonX, buttonY, ((BattleStatsRegiments)this.tRegiments.get(((Integer)tSorted.get(n)).intValue())).unitTypeID, ((BattleStatsRegiments)this.tRegiments.get(((Integer)tSorted.get(n)).intValue())).armyID, true));
/* 111 */             buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/* 117 */     initMenu(null, mPosX, mPosY - CFG.PADDING, mWidth, 
/*     */ 
/*     */         
/* 120 */         ImageManager.getImage(Images.unitsFrameBattle).getHeight() + ButtonArmyBattle.getStatsHeight() + 1 + CFG.PADDING, menuElements, false);
/*     */     
/* 122 */     this.drawScrollPositionAlways = false;
/*     */   }
/*     */ 
/*     */   
/*     */   public void onHovered() {
/* 127 */     super.onHovered();
/*     */     
/* 129 */     Game.menuManager.setOrderOfMenu_InGameBattle();
/*     */   }
/*     */ 
/*     */   
/*     */   public int getMenuPosY() {
/* 134 */     return super.getMenuPosY() + InGame_Battle.nTranslateY;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getPosY() {
/* 139 */     return super.getPosY() + InGame_Battle.nTranslateY;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getPosX() {
/* 144 */     return super.getPosX() + InGame_Battle.nTranslateX;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getMenuPosX() {
/* 149 */     return super.getMenuPosX() + InGame_Battle.nTranslateX;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusInGame\Battle\InGame_BattleArmy.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */