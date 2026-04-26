/*    */ package aoc.kingdoms.lukasz.events.outcome;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ 
/*    */ 
/*    */ public class EventOutcome_AnnexCivilization
/*    */   extends EventOutcome
/*    */ {
/* 11 */   public String annexCivTag = "";
/*    */   
/*    */   public EventOutcome_AnnexCivilization(String annexCivTag) {
/* 14 */     this.annexCivTag = annexCivTag;
/*    */   }
/*    */ 
/*    */   
/*    */   public void updateCiv(int iCivID, int bonus_duration) {
/* 19 */     int annexCivID = Game.getCivID(this.annexCivTag);
/*    */     
/* 21 */     if (annexCivID != iCivID && annexCivID > 0) {
/* 22 */       for (int i = Game.getCiv(annexCivID).getNumOfProvinces() - 1; i >= 0; i--) {
/*    */         try {
/* 24 */           int pID = Game.getCiv(annexCivID).getProvinceID(i);
/*    */           
/* 26 */           Game.getProvince(pID).setCivID(iCivID);
/*    */           
/* 28 */           Game.getProvince(pID).removeArmyCivID(annexCivID);
/* 29 */           Game.getProvince(pID).addCore(iCivID);
/* 30 */         } catch (Exception ex) {
/* 31 */           CFG.exceptionStack(ex);
/*    */         } 
/*    */       } 
/*    */     }
/*    */   }
/*    */ 
/*    */   
/*    */   public String getStringLeft() {
/* 39 */     return Game.lang.get("Annexation") + ": ";
/*    */   }
/*    */ 
/*    */   
/*    */   public String getStringRight() {
/* 44 */     int annexCivID = Game.getCivID(this.annexCivTag);
/*    */     
/* 46 */     if (annexCivID > 0 && Game.getCiv(annexCivID).getNumOfProvinces() > 0) {
/* 47 */       return Game.getCiv(annexCivID).getCivName();
/*    */     }
/*    */     
/* 50 */     return Game.lang.get("None");
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public int getImage() {
/* 56 */     return Images.provinces;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\events\outcome\EventOutcome_AnnexCivilization.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */