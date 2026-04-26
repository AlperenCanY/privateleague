/*    */ package aoc.kingdoms.lukasz.events.outcome;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game_Ages;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*    */ import aoc.kingdoms.lukasz.map.army.ArmyDivision;
/*    */ import aoc.kingdoms.lukasz.map.army.ArmyRegiment;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ 
/*    */ public class EventOutcome_AddArmy
/*    */   extends EventOutcome {
/* 14 */   public List<Integer> unitID = new ArrayList<>();
/* 15 */   public List<Integer> armyID = new ArrayList<>();
/*    */   
/*    */   public EventOutcome_AddArmy(List<Integer> unitID, List<Integer> armyID) {
/* 18 */     this.unitID = unitID;
/* 19 */     this.armyID = armyID;
/*    */   }
/*    */ 
/*    */   
/*    */   public void updateCiv(int iCivID, int bonus_duration) {
/*    */     try {
/* 25 */       if (Game.getCiv(iCivID).getCapitalProvinceID() >= 0 && Game.getProvince(Game.getCiv(iCivID).getCapitalProvinceID()).getCivID() == iCivID && this.armyID.size() > 0 && this.unitID.size() > 0) {
/* 26 */         List<ArmyRegiment> armyRegiments = new ArrayList<>();
/*    */         
/* 28 */         for (int i = Math.min(this.armyID.size(), this.unitID.size()) - 1; i >= 0; i--) {
/* 29 */           armyRegiments.add(new ArmyRegiment(((Integer)this.unitID.get(i)).intValue(), ((Integer)this.armyID.get(i)).intValue()));
/*    */         }
/*    */         
/* 32 */         ArmyDivision armyDivision = new ArmyDivision(iCivID, Game.getCiv(iCivID).getCapitalProvinceID(), armyRegiments);
/*    */         
/* 34 */         Game.getProvince(Game.getCiv(iCivID).getCapitalProvinceID()).addArmy(armyDivision);
/*    */       } 
/* 36 */     } catch (Exception ex) {
/* 37 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public String getStringLeft() {
/* 43 */     if (Game.getCiv(Game.player.iCivID).getCapitalProvinceID() >= 0 && Game.getProvince(Game.getCiv(Game.player.iCivID).getCapitalProvinceID()).getCivID() == Game.player.iCivID) {
/* 44 */       return Game.getProvince(Game.getCiv(Game.player.iCivID).getCapitalProvinceID()).getProvinceName() + ", " + Game.lang.get("Army") + ": ";
/*    */     }
/*    */     
/* 47 */     return Game.lang.get("Army") + ": ";
/*    */   }
/*    */ 
/*    */   
/*    */   public String getStringRight() {
/* 52 */     return "" + CFG.getNumberWithSpaces("" + (this.unitID.size() * ((Game_Ages.Data_Ages)Game.gameAges.lAges.get(Game_Calendar.CURRENT_AGEID)).REGIMENT_SIZE));
/*    */   }
/*    */ 
/*    */   
/*    */   public int getImage() {
/* 57 */     return Game_Calendar.IMG_MANPOWER;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\events\outcome\EventOutcome_AddArmy.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */