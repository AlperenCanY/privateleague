/*    */ package aoc.kingdoms.lukasz.events.outcome;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.menusInGame.Info.InGame_Info;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ 
/*    */ public class EventOutcome_ChangeReligion
/*    */   extends EventOutcome {
/*    */   public int value;
/*    */   
/*    */   public EventOutcome_ChangeReligion(int value) {
/* 13 */     this.value = value;
/*    */   }
/*    */ 
/*    */   
/*    */   public void updateCiv(int iCivID, int bonus_duration) {
/*    */     try {
/* 19 */       if (this.value >= 0 && this.value < Game.religionManager.getReligionsSize()) {
/* 20 */         Game.getCiv(iCivID).setReligionID_UpdateBonuses(this.value);
/*    */         
/* 22 */         Game.getCiv(iCivID).updateProvincesIncomeAndExpenses();
/* 23 */         Game.gameThread.addCivUpdateTotalIncomePerMonth(iCivID);
/*    */         
/* 25 */         if (iCivID == Game.player.iCivID) {
/* 26 */           InGame_Info.iCivID = Game.player.iCivID;
/* 27 */           InGame_Info.iCivID2 = 0;
/*    */           
/* 29 */           Game.menuManager.rebuildInGame_Info(Game.lang.get("Religion"), (Game.religionManager.getReligion(this.value)).Name);
/* 30 */           InGame_Info.imgID = Images.infoCrown;
/*    */         } 
/*    */       } 
/* 33 */     } catch (Exception ex) {
/* 34 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public String getStringLeft() {
/* 40 */     return Game.lang.get("ConvertReligion") + ": ";
/*    */   }
/*    */ 
/*    */   
/*    */   public String getStringRight() {
/* 45 */     if (this.value >= 0 && this.value < Game.religionManager.getReligionsSize()) {
/* 46 */       return (Game.religionManager.getReligion(this.value)).Name;
/*    */     }
/*    */     
/* 49 */     return Game.lang.get("None");
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public int getImage() {
/* 55 */     return Images.religion;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\events\outcome\EventOutcome_ChangeReligion.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */