/*    */ package aoc.kingdoms.lukasz.events.outcome;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.map.RulersManager;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class EventOutcome_KillRuler
/*    */   extends EventOutcome
/*    */ {
/*    */   public void updateCiv(int iCivID, int bonus_duration) {
/*    */     try {
/* 17 */       RulersManager.deathOfRuler(iCivID);
/* 18 */     } catch (Exception ex) {
/* 19 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public String getStringLeft() {
/* 25 */     return Game.lang.get("DeathOfALeader") + ": ";
/*    */   }
/*    */ 
/*    */   
/*    */   public String getStringRight() {
/* 30 */     return (Game.getCiv(Game.player.iCivID)).ruler.Name;
/*    */   }
/*    */ 
/*    */   
/*    */   public int getImage() {
/* 35 */     return Images.council;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\events\outcome\EventOutcome_KillRuler.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */