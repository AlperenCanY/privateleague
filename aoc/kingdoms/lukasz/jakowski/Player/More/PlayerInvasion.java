/*    */ package aoc.kingdoms.lukasz.jakowski.Player.More;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.map.army.ArmyInvasion;
/*    */ import aoc.kingdoms.lukasz.menusInGame.Province.InGame_ProvinceArmy;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ public class PlayerInvasion
/*    */ {
/* 12 */   public List<ArmyInvasion> invasions = new ArrayList<>();
/* 13 */   public int invasionsSize = 0;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public final boolean addInvasion(int iCivID) {
/* 20 */     if (Game.invasionArmyProvincesSize == 0) {
/* 21 */       return false;
/*    */     }
/*    */     
/* 24 */     if (InGame_ProvinceArmy.sActiveKEY == null) {
/* 25 */       return false;
/*    */     }
/*    */     
/* 28 */     if (Game.findArmy_FullCheck(iCivID, InGame_ProvinceArmy.sActiveKEY) == null) {
/* 29 */       return false;
/*    */     }
/*    */     
/* 32 */     for (int i = 0; i < this.invasionsSize; i++) {
/* 33 */       if (((ArmyInvasion)this.invasions.get(i)).armyKey.equals(InGame_ProvinceArmy.sActiveKEY)) {
/* 34 */         ((ArmyInvasion)this.invasions.get(i)).lProvinces = Game.invasionArmyProvinces;
/* 35 */         return false;
/*    */       } 
/*    */     } 
/*    */     
/* 39 */     this.invasions.add(new ArmyInvasion(iCivID, InGame_ProvinceArmy.sActiveKEY, Game.invasionArmyProvinces));
/* 40 */     this.invasionsSize = this.invasions.size();
/*    */ 
/*    */     
/* 43 */     return true;
/*    */   }
/*    */   
/*    */   public final boolean removeInvasion(String armyKey) {
/* 47 */     for (int i = 0; i < this.invasionsSize; i++) {
/* 48 */       if (((ArmyInvasion)this.invasions.get(i)).armyKey.equals(armyKey)) {
/* 49 */         this.invasions.remove(i);
/* 50 */         this.invasionsSize = this.invasions.size();
/* 51 */         return true;
/*    */       } 
/*    */     } 
/*    */     
/* 55 */     return false;
/*    */   }
/*    */   
/*    */   public final boolean haveInvasionPlan(String armyKey) {
/* 59 */     for (int i = 0; i < this.invasionsSize; i++) {
/* 60 */       if (((ArmyInvasion)this.invasions.get(i)).armyKey.equals(armyKey)) {
/* 61 */         return true;
/*    */       }
/*    */     } 
/*    */     
/* 65 */     return false;
/*    */   }
/*    */   
/*    */   public final boolean transferInvasion(String fromArmyKey, String toArmyKey) {
/* 69 */     if (fromArmyKey == null || toArmyKey == null || fromArmyKey.equals(toArmyKey)) {
/* 70 */       return false;
/*    */     }
/*    */     
/* 73 */     for (int i = 0; i < this.invasionsSize; i++) {
/* 74 */       if (((ArmyInvasion)this.invasions.get(i)).armyKey.equals(fromArmyKey)) {
/* 75 */         ((ArmyInvasion)this.invasions.get(i)).armyKey = toArmyKey;
/* 76 */         return true;
/*    */       } 
/*    */     } 
/*    */     
/* 80 */     return false;
/*    */   }
/*    */   
/*    */   public final int getInvasionPlan_NumOfProvinces(String armyKey) {
/* 69 */     for (int i = 0; i < this.invasionsSize; i++) {
/* 70 */       if (((ArmyInvasion)this.invasions.get(i)).armyKey.equals(armyKey)) {
/* 71 */         return ((ArmyInvasion)this.invasions.get(i)).lProvinces.size();
/*    */       }
/*    */     } 
/*    */     
/* 75 */     return 0;
/*    */   }
/*    */   
/*    */   public final boolean moveInvasion(String armyKey) {
/* 79 */     for (int i = 0; i < this.invasionsSize; i++) {
/* 80 */       if (((ArmyInvasion)this.invasions.get(i)).armyKey.equals(armyKey)) {
/* 81 */         if (!((ArmyInvasion)this.invasions.get(i)).invasionMoveArmy(Game.player.iCivID)) {
/* 82 */           this.invasions.remove(i);
/* 83 */           this.invasionsSize = this.invasions.size();
/*    */         } 
/* 85 */         return true;
/*    */       } 
/*    */     } 
/*    */     
/* 89 */     return false;
/*    */   }
/*    */   
/*    */   public final void clearInvasions() {
/* 93 */     this.invasions.clear();
/* 94 */     this.invasionsSize = 0;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\Player\More\PlayerInvasion.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */
