/*    */ package aoc.kingdoms.lukasz.events.outcome;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ 
/*    */ public class EventOutcome_SetCiv
/*    */   extends EventOutcome {
/*    */   public String value;
/*    */   
/*    */   public EventOutcome_SetCiv(String value) {
/* 12 */     this.value = value;
/*    */   }
/*    */ 
/*    */   
/*    */   public void updateCiv(int iCivID, int bonus_duration) {
/*    */     try {
/* 18 */       Game.getCiv(iCivID).setCivTag(this.value);
/*    */       
/* 20 */       Game.addSimpleTask(new Game.SimpleTask(this.value, iCivID)
/*    */           {
/*    */             public void update() {
/* 23 */               Game.LoadCivilizationData civData = Game.loadCivilization(this.taskKey);
/*    */               
/* 25 */               Game.getCiv(this.id).updateCivilizationTAG(this.taskKey, civData.iR, civData.iG, civData.iB);
/*    */             }
/*    */           });
/* 28 */     } catch (Exception ex) {
/* 29 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public String getStringLeft() {
/* 35 */     return Game.lang.get("FormCivilization") + ": ";
/*    */   }
/*    */ 
/*    */   
/*    */   public String getStringRight() {
/* 40 */     return Game.lang.getCiv(this.value);
/*    */   }
/*    */ 
/*    */   
/*    */   public int getImage() {
/* 45 */     return Images.government;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\events\outcome\EventOutcome_SetCiv.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */