/*    */ package aoc.kingdoms.lukasz.map.civilization.data;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ public class Civilization_ArmiesWithoutGenerals
/*    */ {
/* 10 */   public List<String> keys = new ArrayList<>();
/* 11 */   public int keysSize = 0;
/*    */ 
/*    */ 
/*    */   
/*    */   public final void addArmyKey(String armyKey) {
/* 16 */     if (this.keys.contains(armyKey)) {
/*    */       return;
/*    */     }
/*    */     
/* 20 */     this.keys.add(armyKey);
/* 21 */     this.keysSize = this.keys.size();
/*    */   }
/*    */   
/*    */   public final void removeArmyKey(String armyKey) {
/*    */     try {
/* 26 */       for (int i = 0; i < this.keysSize; i++) {
/* 27 */         if (((String)this.keys.get(i)).equals(armyKey)) {
/* 28 */           this.keys.remove(i);
/* 29 */           this.keysSize = this.keys.size();
/*    */           return;
/*    */         } 
/*    */       } 
/* 33 */     } catch (Exception exception) {}
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public final void buildArmiesWithoutGenerals(int civID) {
/* 41 */     for (int i = 0; i < (Game.getCiv(civID)).iArmyPositionSize; i++) {
/* 42 */       for (int a = 0; a < Game.getProvince(Game.getCiv(civID).getArmyPosition(i)).getArmySize(); a++) {
/* 43 */         if ((Game.getProvince(Game.getCiv(civID).getArmyPosition(i)).getArmy(a)).civID == civID && 
/* 44 */           (Game.getProvince(Game.getCiv(civID).getArmyPosition(i)).getArmy(a)).armyGeneral == null)
/* 45 */           addArmyKey((Game.getProvince(Game.getCiv(civID).getArmyPosition(i)).getArmy(a)).key); 
/*    */       } 
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\map\civilization\data\Civilization_ArmiesWithoutGenerals.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */