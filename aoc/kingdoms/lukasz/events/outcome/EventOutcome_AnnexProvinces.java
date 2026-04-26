/*    */ package aoc.kingdoms.lukasz.events.outcome;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ import java.util.List;
/*    */ 
/*    */ public class EventOutcome_AnnexProvinces
/*    */   extends EventOutcome
/*    */ {
/*    */   public List<Integer> lProvinces;
/*    */   
/*    */   public EventOutcome_AnnexProvinces(List<Integer> nProvinces) {
/* 14 */     this.lProvinces = nProvinces;
/*    */     
/* 16 */     for (int i = this.lProvinces.size() - 1; i >= 0; i--) {
/* 17 */       if (((Integer)this.lProvinces.get(i)).intValue() < 0 || ((Integer)this.lProvinces.get(i)).intValue() >= Game.getProvincesSize()) {
/* 18 */         this.lProvinces.remove(i);
/*    */       }
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public void updateCiv(int iCivID, int bonus_duration) {
/*    */     try {
/* 26 */       for (int i = this.lProvinces.size() - 1; i >= 0; i--) {
/* 27 */         if (((Integer)this.lProvinces.get(i)).intValue() >= 0 && ((Integer)this.lProvinces.get(i)).intValue() < Game.getProvincesSize() && 
/* 28 */           Game.getProvince(((Integer)this.lProvinces.get(i)).intValue()).getCivID() != iCivID) {
/* 29 */           Game.getProvince(((Integer)this.lProvinces.get(i)).intValue()).setCivID(iCivID);
/*    */         }
/*    */       } 
/*    */ 
/*    */       
/* 34 */       Game.gameThread.addCivUpdateTotalIncomePerMonth(iCivID);
/* 35 */     } catch (Exception ex) {
/* 36 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public String getStringLeft() {
/* 42 */     return Game.lang.get("Annexation") + ": ";
/*    */   }
/*    */ 
/*    */   
/*    */   public String getStringRight() {
/* 47 */     String out = "";
/*    */     
/* 49 */     for (int i = 0; i < this.lProvinces.size(); i++) {
/* 50 */       if (((Integer)this.lProvinces.get(i)).intValue() >= 0 && ((Integer)this.lProvinces.get(i)).intValue() < Game.getProvincesSize()) {
/* 51 */         out = out + Game.getProvince(((Integer)this.lProvinces.get(i)).intValue()).getProvinceName() + ((i == this.lProvinces.size() - 1) ? "" : ", ");
/*    */       }
/*    */     } 
/*    */     
/* 55 */     if (out.length() > 0) {
/* 56 */       return out;
/*    */     }
/*    */     
/* 59 */     return Game.lang.get("None");
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public int getImage() {
/* 65 */     return Images.provinces;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\events\outcome\EventOutcome_AnnexProvinces.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */