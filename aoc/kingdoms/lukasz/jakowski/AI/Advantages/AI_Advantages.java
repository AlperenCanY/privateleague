/*     */ package aoc.kingdoms.lukasz.jakowski.AI.Advantages;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.map.AdvantagesManager;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ public class AI_Advantages
/*     */ {
/*     */   public static final void takeAdvantages(int civID) {
/*  12 */     if (Game.getCiv(civID).getAdvantagePoints() > 0) {
/*  13 */       for (int i = Game.getCiv(civID).getAdvantagePoints() - 1; i >= 0; i--) {
/*  14 */         if (!takeAdvantage(civID)) {
/*     */           return;
/*     */         }
/*     */       } 
/*     */     }
/*     */   }
/*     */   
/*     */   public static final boolean takeAdvantage(int civID) {
/*  22 */     List<Integer> possibleToUnlock = new ArrayList<>();
/*     */     
/*  24 */     int totalScore = 0;
/*     */     
/*  26 */     for (int i = 0; i < AdvantagesManager.iAdvantagesSize; i++) {
/*  27 */       if (Game.getCiv(civID).getTechResearched(((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).RequiredTechID) && 
/*  28 */         !Game.getCiv(civID).haveAdvantageMaxLvl(i)) {
/*  29 */         possibleToUnlock.add(Integer.valueOf(i));
/*     */         
/*  31 */         totalScore += ((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).AI;
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/*  36 */     if (possibleToUnlock.size() == 0) {
/*  37 */       return false;
/*     */     }
/*     */     
/*  40 */     if (totalScore <= 0) {
/*  41 */       AdvantagesManager.unlockAdvantage(civID, ((Integer)possibleToUnlock.get(Game.oR.nextInt(possibleToUnlock.size()))).intValue());
/*     */     } else {
/*     */       
/*  44 */       int select = Game.oR.nextInt(totalScore);
/*     */       
/*  46 */       for (int j = 0, cScore = 0, iSize = possibleToUnlock.size(); j < iSize; j++) {
/*  47 */         if (select < cScore + ((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((Integer)possibleToUnlock.get(j)).intValue())).AI) {
/*  48 */           AdvantagesManager.unlockAdvantage(civID, ((Integer)possibleToUnlock.get(j)).intValue());
/*  49 */           return true;
/*     */         } 
/*     */         
/*  52 */         cScore += ((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((Integer)possibleToUnlock.get(j)).intValue())).AI;
/*     */       } 
/*     */ 
/*     */       
/*  56 */       AdvantagesManager.unlockAdvantage(civID, ((Integer)possibleToUnlock.get(0)).intValue());
/*     */     } 
/*     */     
/*  59 */     return true;
/*     */   }
/*     */   
/*     */   public static final int takeAdvantage_Player(int civID) {
/*  63 */     List<Integer> possibleToUnlock = new ArrayList<>();
/*     */     
/*  65 */     int totalScore = 0;
/*     */     
/*  67 */     for (int i = 0; i < AdvantagesManager.iAdvantagesSize; i++) {
/*  68 */       if (Game.getCiv(civID).getTechResearched(((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).RequiredTechID) && 
/*  69 */         !Game.getCiv(civID).haveAdvantageMaxLvl(i)) {
/*  70 */         possibleToUnlock.add(Integer.valueOf(i));
/*     */         
/*  72 */         totalScore += ((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).AI;
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/*  77 */     if (possibleToUnlock.size() == 0) {
/*  78 */       return -1;
/*     */     }
/*     */     
/*  81 */     if (totalScore <= 0) {
/*  82 */       AdvantagesManager.unlockAdvantage(civID, ((Integer)possibleToUnlock.get(Game.oR.nextInt(possibleToUnlock.size()))).intValue());
/*     */     } else {
/*     */       
/*  85 */       int select = Game.oR.nextInt(totalScore);
/*     */       
/*  87 */       for (int j = 0, cScore = 0, iSize = possibleToUnlock.size(); j < iSize; j++) {
/*  88 */         if (select < cScore + ((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((Integer)possibleToUnlock.get(j)).intValue())).AI) {
/*  89 */           AdvantagesManager.unlockAdvantage(civID, ((Integer)possibleToUnlock.get(j)).intValue());
/*  90 */           return ((Integer)possibleToUnlock.get(j)).intValue();
/*     */         } 
/*     */         
/*  93 */         cScore += ((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((Integer)possibleToUnlock.get(j)).intValue())).AI;
/*     */       } 
/*     */ 
/*     */       
/*  97 */       AdvantagesManager.unlockAdvantage(civID, ((Integer)possibleToUnlock.get(0)).intValue());
/*  98 */       return ((Integer)possibleToUnlock.get(0)).intValue();
/*     */     } 
/*     */     
/* 101 */     return -1;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\AI\Advantages\AI_Advantages.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */