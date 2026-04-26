/*    */ package aoc.kingdoms.lukasz.events.outcome;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*    */ import aoc.kingdoms.lukasz.menusInGame.Info.InGame_Info;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ 
/*    */ public class EventOutcome_ChangeIdeologyCiv
/*    */   extends EventOutcome {
/*    */   public int value;
/*    */   public String civA;
/*    */   
/*    */   public EventOutcome_ChangeIdeologyCiv(int value, String civA) {
/* 15 */     this.value = value;
/* 16 */     this.civA = civA;
/*    */   }
/*    */ 
/*    */   
/*    */   public void updateCiv(int iCivID, int bonus_duration) {
/*    */     try {
/* 22 */       if (this.value >= 0 && this.value < Game.ideologiesManager.getIdeologiesSize()) {
/* 23 */         int idA = Game.getCivID(this.civA);
/*    */         
/* 25 */         if (idA > 0 && Game.ideologiesManager.changeGovernmentType(idA, this.value, true)) {
/* 26 */           (Game.getCiv(idA)).fGold += GameValues.government.CHANGE_GOVERNMENT_COST;
/* 27 */           (Game.getCiv(idA)).fLegacy += GameValues.government.CHANGE_GOVERNMENT_COST_LEGACY;
/*    */           
/* 29 */           if (idA == Game.player.iCivID) {
/* 30 */             InGame_Info.iCivID = Game.player.iCivID;
/* 31 */             InGame_Info.iCivID2 = 0;
/*    */             
/* 33 */             Game.menuManager.rebuildInGame_Info(Game.lang.get("Government"), (Game.ideologiesManager.getIdeology(this.value)).Name);
/* 34 */             InGame_Info.imgID = Images.infoCrown;
/*    */           } 
/*    */         } 
/*    */       } 
/* 38 */     } catch (Exception ex) {
/* 39 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public String getStringLeft() {
/* 45 */     int idA = Game.getCivID(this.civA);
/*    */     
/* 47 */     if (idA > 0) {
/* 48 */       return Game.getCiv(idA).getCivName() + ", " + Game.lang.get("ChangeIdeology") + ": ";
/*    */     }
/*    */     
/* 51 */     return " -- ";
/*    */   }
/*    */ 
/*    */   
/*    */   public String getStringRight() {
/* 56 */     if (this.value >= 0 && this.value < Game.ideologiesManager.getIdeologiesSize()) {
/* 57 */       return (Game.ideologiesManager.getIdeology(this.value)).Name;
/*    */     }
/*    */     
/* 60 */     return Game.lang.get("None");
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public int getImage() {
/* 66 */     return Images.council;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\events\outcome\EventOutcome_ChangeIdeologyCiv.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */