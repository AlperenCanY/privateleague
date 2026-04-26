/*    */ package aoc.kingdoms.lukasz.events.outcome;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*    */ import aoc.kingdoms.lukasz.menusInGame.Info.InGame_Info;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ 
/*    */ public class EventOutcome_ChangeIdeology
/*    */   extends EventOutcome {
/*    */   public int value;
/*    */   
/*    */   public EventOutcome_ChangeIdeology(int value) {
/* 14 */     this.value = value;
/*    */   }
/*    */ 
/*    */   
/*    */   public void updateCiv(int iCivID, int bonus_duration) {
/*    */     try {
/* 20 */       if (this.value >= 0 && this.value < Game.ideologiesManager.getIdeologiesSize() && Game.ideologiesManager.changeGovernmentType(iCivID, this.value, true)) {
/* 21 */         (Game.getCiv(iCivID)).fGold += GameValues.government.CHANGE_GOVERNMENT_COST;
/* 22 */         (Game.getCiv(iCivID)).fLegacy += GameValues.government.CHANGE_GOVERNMENT_COST_LEGACY;
/*    */         
/* 24 */         if (iCivID == Game.player.iCivID) {
/* 25 */           InGame_Info.iCivID = Game.player.iCivID;
/* 26 */           InGame_Info.iCivID2 = 0;
/*    */           
/* 28 */           Game.menuManager.rebuildInGame_Info(Game.lang.get("Government"), (Game.ideologiesManager.getIdeology(this.value)).Name);
/* 29 */           InGame_Info.imgID = Images.infoCrown;
/*    */         } 
/*    */       } 
/* 32 */     } catch (Exception ex) {
/* 33 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public String getStringLeft() {
/* 39 */     return Game.lang.get("ChangeIdeology") + ": ";
/*    */   }
/*    */ 
/*    */   
/*    */   public String getStringRight() {
/* 44 */     if (this.value >= 0 && this.value < Game.ideologiesManager.getIdeologiesSize()) {
/* 45 */       return (Game.ideologiesManager.getIdeology(this.value)).Name;
/*    */     }
/*    */     
/* 48 */     return Game.lang.get("None");
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public int getImage() {
/* 54 */     return Images.council;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\events\outcome\EventOutcome_ChangeIdeology.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */