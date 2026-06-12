/*    */ package aoc.kingdoms.lukasz.events.outcome;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ 
/*    */ 
/*    */ public class EventOutcome_PlayMusic
/*    */   extends EventOutcome
/*    */ {
/*    */   public String fileName;
/*    */   
/*    */   public EventOutcome_PlayMusic(String fileName) {
/* 14 */     this.fileName = fileName;
/*    */   }
/*    */ 
/*    */   
/*    */   public void updateCiv(int iCivID, int bonus_duration) {
/*    */     try {
/* 20 */       Game.soundsManager.loadNextMusic(this.fileName);
/* 21 */     } catch (Exception ex) {
/* 22 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public String getStringLeft() {
/* 28 */     return Game.lang.get("Audio") + ": ";
/*    */   }
/*    */ 
/*    */   
/*    */   public String getStringRight() {
/* 33 */     return this.fileName;
/*    */   }
/*    */ 
/*    */   
/*    */   public String getStringRight2(int bonus_duration) {
/* 38 */     return "";
/*    */   }
/*    */ 
/*    */   
/*    */   public int getImage() {
/* 43 */     return Images.settings;
/*    */   }
/*    */ }


/* Location:              C:\Users\User\Desktop\privateleague\test74_multiplayer_ready_meeting_gold_20260612.jar!\aoc\kingdoms\lukasz\events\outcome\EventOutcome_PlayMusic.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */