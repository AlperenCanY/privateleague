/*    */ package aoc.kingdoms.lukasz.events.outcome;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.menusInGame.Info.InGame_Info;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ 
/*    */ public class EventOutcome_ChangeReligionCiv
/*    */   extends EventOutcome {
/*    */   public int value;
/*    */   public String civA;
/*    */   
/*    */   public EventOutcome_ChangeReligionCiv(int value, String civA) {
/* 14 */     this.value = value;
/* 15 */     this.civA = civA;
/*    */   }
/*    */ 
/*    */   
/*    */   public void updateCiv(int iCivID, int bonus_duration) {
/*    */     try {
/* 21 */       if (this.value >= 0 && this.value < Game.religionManager.getReligionsSize()) {
/* 22 */         int idA = Game.getCivID(this.civA);
/*    */         
/* 24 */         if (idA > 0) {
/* 25 */           Game.getCiv(idA).setReligionID_UpdateBonuses(this.value);
/*    */           
/* 27 */           Game.getCiv(idA).updateProvincesIncomeAndExpenses();
/* 28 */           Game.gameThread.addCivUpdateTotalIncomePerMonth(idA);
/*    */           
/* 30 */           if (idA == Game.player.iCivID) {
/* 31 */             InGame_Info.iCivID = Game.player.iCivID;
/* 32 */             InGame_Info.iCivID2 = 0;
/*    */             
/* 34 */             Game.menuManager.rebuildInGame_Info(Game.lang.get("Religion"), (Game.religionManager.getReligion(this.value)).Name);
/* 35 */             InGame_Info.imgID = Images.infoCrown;
/*    */           } 
/*    */         } 
/*    */       } 
/* 39 */     } catch (Exception ex) {
/* 40 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public String getStringLeft() {
/* 46 */     int idA = Game.getCivID(this.civA);
/*    */     
/* 48 */     if (idA > 0) {
/* 49 */       return Game.getCiv(idA).getCivName() + ", " + Game.lang.get("ConvertReligion") + ": ";
/*    */     }
/*    */     
/* 52 */     return " -- ";
/*    */   }
/*    */ 
/*    */   
/*    */   public String getStringRight() {
/* 57 */     if (this.value >= 0 && this.value < Game.religionManager.getReligionsSize()) {
/* 58 */       return (Game.religionManager.getReligion(this.value)).Name;
/*    */     }
/*    */     
/* 61 */     return Game.lang.get("None");
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public int getImage() {
/* 67 */     return Images.religion;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\events\outcome\EventOutcome_ChangeReligionCiv.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */