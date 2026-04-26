/*    */ package aoc.kingdoms.lukasz.events.outcome;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ import java.util.List;
/*    */ 
/*    */ public class EventOutcome_AnnexProvincesFromCiv
/*    */   extends EventOutcome
/*    */ {
/*    */   public String sFromCivTAG;
/*    */   public List<Integer> lProvinces;
/*    */   
/*    */   public EventOutcome_AnnexProvincesFromCiv(String sFromCivTAG, List<Integer> nProvinces) {
/* 15 */     this.sFromCivTAG = sFromCivTAG;
/* 16 */     this.lProvinces = nProvinces;
/*    */     
/* 18 */     for (int i = this.lProvinces.size() - 1; i >= 0; i--) {
/* 19 */       if (((Integer)this.lProvinces.get(i)).intValue() < 0 || ((Integer)this.lProvinces.get(i)).intValue() >= Game.getProvincesSize()) {
/* 20 */         this.lProvinces.remove(i);
/*    */       }
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public void updateCiv(int iCivID, int bonus_duration) {
/*    */     try {
/* 28 */       int annexCivID = Game.getCivID(this.sFromCivTAG);
/*    */       
/* 30 */       for (int i = this.lProvinces.size() - 1; i >= 0; i--) {
/* 31 */         if (((Integer)this.lProvinces.get(i)).intValue() >= 0 && ((Integer)this.lProvinces.get(i)).intValue() < Game.getProvincesSize() && 
/* 32 */           Game.getProvince(((Integer)this.lProvinces.get(i)).intValue()).getCivID() != iCivID && Game.getProvince(((Integer)this.lProvinces.get(i)).intValue()).getCivID() == annexCivID) {
/* 33 */           Game.getProvince(((Integer)this.lProvinces.get(i)).intValue()).setCivID(iCivID);
/*    */         }
/*    */       } 
/*    */ 
/*    */       
/* 38 */       Game.gameThread.addCivUpdateTotalIncomePerMonth(iCivID);
/* 39 */       Game.gameThread.addCivUpdateTotalIncomePerMonth(annexCivID);
/* 40 */     } catch (Exception ex) {
/* 41 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public String getStringLeft() {
/* 47 */     return Game.lang.get("Annexation") + ": ";
/*    */   }
/*    */ 
/*    */   
/*    */   public String getStringRight() {
/* 52 */     String out = "";
/*    */     
/* 54 */     int annexCivID = Game.getCivID(this.sFromCivTAG);
/*    */     
/* 56 */     for (int i = 0; i < this.lProvinces.size(); i++) {
/* 57 */       if (((Integer)this.lProvinces.get(i)).intValue() >= 0 && ((Integer)this.lProvinces.get(i)).intValue() < Game.getProvincesSize() && 
/* 58 */         Game.getProvince(((Integer)this.lProvinces.get(i)).intValue()).getCivID() == annexCivID) {
/* 59 */         out = out + Game.getProvince(((Integer)this.lProvinces.get(i)).intValue()).getProvinceName() + ((i == this.lProvinces.size() - 1) ? "" : ", ");
/*    */       }
/*    */     } 
/*    */ 
/*    */     
/* 64 */     if (out.length() > 0) {
/* 65 */       return out;
/*    */     }
/*    */     
/* 68 */     return Game.lang.get("None");
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public int getImage() {
/* 74 */     return Images.provinces;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\events\outcome\EventOutcome_AnnexProvincesFromCiv.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */