/*    */ package aoc.kingdoms.lukasz.events.outcome;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game_Ages;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ 
/*    */ public class EventOutcome_Vassalize extends EventOutcome {
/*    */   public String lordCivTag;
/*    */   public String vassalCivTag;
/*    */   
/*    */   public EventOutcome_Vassalize(String lordCivTag, String vassalCivTag) {
/* 13 */     this.lordCivTag = lordCivTag;
/* 14 */     this.vassalCivTag = vassalCivTag;
/*    */   }
/*    */ 
/*    */   
/*    */   public void updateCiv(int iCivID, int bonus_duration) {
/*    */     try {
/* 20 */       int lordCivID = Game.getCivID(this.lordCivTag);
/* 21 */       int vassalCivID = Game.getCivID(this.vassalCivTag);
/*    */       
/* 23 */       if (lordCivID > 0 && vassalCivID > 0) {
/* 24 */         Game.getCiv(vassalCivID).setPuppetOfCivID(lordCivID);
/*    */       }
/* 26 */     } catch (Exception ex) {
/* 27 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public String getStringLeft() {
/* 33 */     int lordCivID = Game.getCivID(this.lordCivTag);
/*    */     
/* 35 */     if (lordCivID > 0) {
/* 36 */       return Game.getCiv(lordCivID).getCivName() + ": ";
/*    */     }
/*    */     
/* 39 */     return "";
/*    */   }
/*    */ 
/*    */   
/*    */   public String getStringRight() {
/* 44 */     int vassalCivID = Game.getCivID(this.vassalCivTag);
/*    */     
/* 46 */     return Game.lang.get(Game_Ages.getVassal()) + ((vassalCivID > 0) ? (": " + Game.getCiv(vassalCivID).getCivName()) : "?");
/*    */   }
/*    */ 
/*    */   
/*    */   public int getImage() {
/* 51 */     return Images.vassal;
/*    */   }
/*    */ }


/* Location:              C:\Users\User\Desktop\privateleague\test74_multiplayer_ready_meeting_gold_20260612.jar!\aoc\kingdoms\lukasz\events\outcome\EventOutcome_Vassalize.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */