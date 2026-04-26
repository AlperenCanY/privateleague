/*    */ package aoc.kingdoms.lukasz.events.outcome;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*    */ import aoc.kingdoms.lukasz.map.Ruler;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ 
/*    */ 
/*    */ public class EventOutcome_AddRuler
/*    */   extends EventOutcome
/*    */ {
/*    */   public String sName;
/*    */   public String sSurname;
/*    */   public String imageID;
/*    */   public int BornDay;
/*    */   public int BornMonth;
/*    */   public int BornYear;
/*    */   
/*    */   public EventOutcome_AddRuler(String sName, String sSurname, String imageID, int BornDay, int BornMonth, int BornYear) {
/* 22 */     this.sName = sName;
/* 23 */     this.sSurname = sSurname;
/* 24 */     this.imageID = imageID;
/*    */     
/* 26 */     this.BornDay = BornDay;
/* 27 */     this.BornMonth = BornMonth;
/* 28 */     this.BornYear = BornYear;
/*    */   }
/*    */ 
/*    */   
/*    */   public void updateCiv(int iCivID, int bonus_duration) {
/*    */     try {
/* 34 */       int nBornYear = this.BornYear;
/*    */       
/* 36 */       if (Game_Calendar.currentYear - nBornYear < 10 || Game_Calendar.currentYear - nBornYear > 99) {
/* 37 */         nBornYear = Game_Calendar.currentYear - GameValues.generals.GENERAL_YEARS_OLD_MIN - Game.oR.nextInt(GameValues.generals.GENERAL_YEARS_OLD_RANDOM);
/*    */       }
/*    */       
/* 40 */       (Game.getCiv(iCivID)).ruler = new Ruler(iCivID, this.sName + " " + this.sSurname, "" + this.imageID, this.BornDay, this.BornMonth, nBornYear, Game_Calendar.currentYear, false, false);
/* 41 */     } catch (Exception ex) {
/* 42 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public String getStringLeft() {
/* 48 */     return Game.lang.get("Ruler") + ": ";
/*    */   }
/*    */ 
/*    */   
/*    */   public String getStringRight() {
/* 53 */     return "" + this.sName + "  " + this.sSurname;
/*    */   }
/*    */ 
/*    */   
/*    */   public int getImage() {
/* 58 */     return Images.council;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\events\outcome\EventOutcome_AddRuler.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */