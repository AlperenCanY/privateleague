/*    */ package aoc.kingdoms.lukasz.jakowski.AI.Technology;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.map.technology.TechnologyTree;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ public class AI_SelectTechnology
/*    */ {
/*    */   public static void selectTechnology(int civID) {
/* 12 */     List<Integer> possibleResearch = new ArrayList<>();
/*    */     
/* 14 */     for (int i = 0; i < TechnologyTree.iTechnologySize; i++) {
/* 15 */       if (Game.getCiv(civID).getAvailableToResearch(i)) {
/* 16 */         possibleResearch.add(Integer.valueOf(i));
/*    */       }
/*    */     } 
/*    */     
/* 20 */     if (possibleResearch.size() == 0) {
/*    */       return;
/*    */     }
/* 23 */     if (possibleResearch.size() == 1) {
/* 24 */       Game.getCiv(civID).setActiveTechResearch(((Integer)possibleResearch.get(0)).intValue());
/* 25 */       (Game.getCiv(civID)).iAlternativeTechResearch = -1;
/*    */       
/*    */       return;
/*    */     } 
/* 29 */     int totalScore = 0;
/*    */     
/* 31 */     for (int j = possibleResearch.size() - 1; j >= 0; j--) {
/* 32 */       totalScore += ((TechnologyTree.Technology)TechnologyTree.lTechnology.get(((Integer)possibleResearch.get(j)).intValue())).AI;
/*    */     }
/*    */     
/* 35 */     if (totalScore <= 0) {
/* 36 */       Game.getCiv(civID).setActiveTechResearch(((Integer)possibleResearch.get(0)).intValue());
/* 37 */       (Game.getCiv(civID)).iAlternativeTechResearch = -1;
/*    */       
/*    */       return;
/*    */     } 
/* 41 */     int select = Game.oR.nextInt(totalScore);
/*    */     
/* 43 */     for (int k = 0, cScore = 0; k < possibleResearch.size(); k++) {
/* 44 */       if (select < cScore + ((TechnologyTree.Technology)TechnologyTree.lTechnology.get(((Integer)possibleResearch.get(k)).intValue())).AI) {
/* 45 */         Game.getCiv(civID).setActiveTechResearch(((Integer)possibleResearch.get(k)).intValue());
/* 46 */         (Game.getCiv(civID)).iAlternativeTechResearch = -1;
/*    */         
/*    */         return;
/*    */       } 
/* 50 */       cScore += ((TechnologyTree.Technology)TechnologyTree.lTechnology.get(((Integer)possibleResearch.get(k)).intValue())).AI;
/*    */     } 
/*    */ 
/*    */ 
/*    */     
/* 55 */     Game.getCiv(civID).setActiveTechResearch(((Integer)possibleResearch.get(0)).intValue());
/* 56 */     (Game.getCiv(civID)).iAlternativeTechResearch = -1;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\AI\Technology\AI_SelectTechnology.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */