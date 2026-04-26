/*    */ package aoc.kingdoms.lukasz.jakowski.AI.Army;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.map.battles.BattleManager;
/*    */ import aoc.kingdoms.lukasz.map.civilization.Civilization;
/*    */ 
/*    */ public class AI_Army_Composition
/*    */ {
/* 10 */   public int numFirstLine = 0;
/* 11 */   public int numFlank = 0;
/* 12 */   public int numSupport = 0;
/* 13 */   public int numSiege = 0;
/*    */   
/* 15 */   public int numOfRegiments = 0;
/*    */ 
/*    */ 
/*    */   
/*    */   public AI_Army_Composition() {}
/*    */ 
/*    */ 
/*    */   
/*    */   public AI_Army_Composition(AI_Army_Composition armyComposition) {
/* 24 */     this.numFirstLine = armyComposition.numFirstLine;
/* 25 */     this.numFlank = armyComposition.numFlank;
/* 26 */     this.numSupport = armyComposition.numSupport;
/* 27 */     this.numSiege = armyComposition.numSiege;
/*    */     
/* 29 */     updateNumOfRegiments();
/*    */   }
/*    */   
/*    */   public AI_Army_Composition(int civID, int numOfRegiments) {
/* 33 */     int numNotUsed = 0;
/*    */     
/* 35 */     Civilization civ = Game.getCiv(civID);
/*    */     
/* 37 */     int maxBattleWidth = BattleManager.getBattleWidth(civID);
/*    */     
/* 39 */     this.numSupport = Math.min(maxBattleWidth, numOfRegiments / 2);
/* 40 */     numOfRegiments -= this.numSupport;
/*    */     
/* 42 */     this.numFirstLine = (int)Math.ceil((numOfRegiments * civ.aiCiv.armies_FirstLine_Perc));
/* 43 */     this.numFlank = (int)(numOfRegiments * civ.aiCiv.armies_FlankLine_Perc);
/*    */     
/* 45 */     if (civ.unitsBest_FirstLineSize <= 0) {
/* 46 */       numNotUsed += this.numFirstLine;
/* 47 */       this.numFirstLine = 0;
/*    */     } 
/*    */     
/* 50 */     if (civ.unitsBest_FlankSize <= 0) {
/* 51 */       numNotUsed += this.numFlank;
/* 52 */       this.numFlank = 0;
/*    */     } 
/*    */     
/* 55 */     if (civ.unitsBest_SupportSize <= 0) {
/* 56 */       numNotUsed += this.numSupport;
/* 57 */       this.numSupport = 0;
/*    */     } 
/*    */     
/* 60 */     if (numNotUsed > 0) {
/* 61 */       if (civ.unitsBest_SupportSize > 0) {
/* 62 */         if (civ.unitsBest_FirstLineSize > 0) {
/* 63 */           this.numFirstLine = (int)(this.numFirstLine + Math.ceil((numNotUsed / 2.0F)));
/* 64 */           this.numSupport = (int)(this.numSupport + Math.floor((numNotUsed / 2.0F)));
/*    */         }
/* 66 */         else if (civ.unitsBest_FlankSize > 0) {
/* 67 */           this.numFlank = (int)(this.numFlank + Math.ceil((numNotUsed / 2.0F)));
/* 68 */           this.numSupport = (int)(this.numSupport + Math.floor((numNotUsed / 2.0F)));
/*    */         }
/*    */       
/* 71 */       } else if (civ.unitsBest_FirstLineSize > 0) {
/* 72 */         this.numFirstLine += numNotUsed;
/*    */       }
/* 74 */       else if (civ.unitsBest_FlankSize > 0) {
/* 75 */         this.numFlank += numNotUsed;
/*    */       } 
/*    */     }
/*    */     
/* 79 */     if (civ.unitsBest_SiegeSize > 0 && this.numSupport > civ.aiCiv.armies_SiegeWeaponPerSupportUnits) {
/* 80 */       this.numSiege = Math.min(this.numSupport / civ.aiCiv.armies_SiegeWeaponPerSupportUnits, civ.aiCiv.armies_SiegeWeapon_Max);
/* 81 */       this.numSupport -= this.numSiege;
/*    */     } 
/*    */     
/* 84 */     updateNumOfRegiments();
/*    */   }
/*    */   
/*    */   public void updateNumOfRegiments() {
/* 88 */     this.numOfRegiments = this.numFirstLine + this.numFlank + this.numSupport + this.numSiege;
/*    */   }
/*    */   
/*    */   public void LOG(String text) {
/* 92 */     CFG.LOG(text + ": " + this.numOfRegiments);
/* 93 */     CFG.LOG("numFirstLine: " + this.numFirstLine);
/* 94 */     CFG.LOG("numFlank: " + this.numFlank);
/* 95 */     CFG.LOG("numSupport: " + this.numSupport);
/* 96 */     CFG.LOG("numSiege: " + this.numSiege);
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\AI\Army\AI_Army_Composition.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */