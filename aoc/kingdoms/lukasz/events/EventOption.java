/*    */ package aoc.kingdoms.lukasz.events;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.events.outcome.EventOutcome;
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ public class EventOption
/*    */ {
/* 12 */   public String name = "";
/*    */   
/* 14 */   public int bonus_duration = 1;
/*    */   
/* 16 */   public float ai = 1.0F;
/*    */   
/* 18 */   public List<EventOutcome> outcome = new ArrayList<>();
/*    */   
/*    */   public final void executeOutcome() {
/*    */     try {
/* 22 */       for (int i = 0; i < this.outcome.size(); i++) {
/* 23 */         ((EventOutcome)this.outcome.get(i)).update();
/*    */       }
/* 25 */     } catch (Exception ex) {
/* 26 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */   
/*    */   public final void executeOutcome(int iCivID) {
/*    */     try {
/* 32 */       if ((Game.getCiv(iCivID)).eventProvinceID >= 0) {
/* 33 */         for (int j = 0; j < this.outcome.size(); j++) {
/* 34 */           ((EventOutcome)this.outcome.get(j)).updateProvince((Game.getCiv(iCivID)).eventProvinceID);
/*    */         }
/*    */       }
/*    */       
/* 38 */       for (int i = 0; i < this.outcome.size(); i++) {
/* 39 */         ((EventOutcome)this.outcome.get(i)).updateCiv(iCivID, this.bonus_duration);
/*    */       }
/* 41 */     } catch (Exception ex) {
/* 42 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\events\EventOption.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */