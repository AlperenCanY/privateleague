/*    */ package aoc.kingdoms.lukasz.events.outcome;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.CharactersManager;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ 
/*    */ public class EventOutcome_AddGeneral_CharacterAttackDefense
/*    */   extends EventOutcome {
/*    */   public String sGeneral;
/*    */   public int Attack;
/*    */   public int Defense;
/*    */   
/*    */   public EventOutcome_AddGeneral_CharacterAttackDefense(String sGeneral, int Attack, int Defense) {
/* 15 */     this.sGeneral = sGeneral;
/* 16 */     this.Attack = Attack;
/* 17 */     this.Defense = Defense;
/*    */   }
/*    */ 
/*    */   
/*    */   public void updateCiv(int iCivID, int bonus_duration) {
/*    */     try {
/* 23 */       CharactersManager.loadGeneral(iCivID, this.sGeneral, this.Attack, this.Defense);
/* 24 */     } catch (Exception ex) {
/* 25 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public String getStringLeft() {
/* 31 */     return Game.lang.get("RecruitGeneral") + ": ";
/*    */   }
/*    */ 
/*    */   
/*    */   public String getStringRight() {
/* 36 */     return "" + this.sGeneral;
/*    */   }
/*    */ 
/*    */   
/*    */   public int getImage() {
/* 41 */     return Images.general;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\events\outcome\EventOutcome_AddGeneral_CharacterAttackDefense.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */