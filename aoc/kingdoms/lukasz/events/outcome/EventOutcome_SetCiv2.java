/*    */ package aoc.kingdoms.lukasz.events.outcome;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ 
/*    */ public class EventOutcome_SetCiv2
/*    */   extends EventOutcome {
/*    */   public String fromCivTAG;
/*    */   public String toCivTag;
/*    */   
/*    */   public EventOutcome_SetCiv2(String fromCivTAG, String toCivTag) {
/* 13 */     this.fromCivTAG = fromCivTAG;
/* 14 */     this.toCivTag = toCivTag;
/*    */   }
/*    */ 
/*    */   
/*    */   public void updateCiv(int iCivID, int bonus_duration) {
/*    */     try {
/* 20 */       int fromCivID = Game.getCivID(this.fromCivTAG);
/*    */       
/* 22 */       if (fromCivID > 0) {
/* 23 */         Game.getCiv(fromCivID).setCivTag(this.toCivTag);
/*    */         
/* 25 */         Game.addSimpleTask(new Game.SimpleTask(this.toCivTag, fromCivID)
/*    */             {
/*    */               public void update() {
/* 28 */                 Game.LoadCivilizationData civData = Game.loadCivilization(this.taskKey);
/*    */                 
/* 30 */                 Game.getCiv(this.id).updateCivilizationTAG(this.taskKey, civData.iR, civData.iG, civData.iB);
/*    */               }
/*    */             });
/*    */       } 
/* 34 */     } catch (Exception ex) {
/* 35 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public String getStringLeft() {
/* 41 */     return Game.lang.getCiv(this.fromCivTAG) + " -> ";
/*    */   }
/*    */ 
/*    */   
/*    */   public String getStringRight() {
/* 46 */     return Game.lang.getCiv(this.toCivTag);
/*    */   }
/*    */ 
/*    */   
/*    */   public int getImage() {
/* 51 */     return Images.government;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\events\outcome\EventOutcome_SetCiv2.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */