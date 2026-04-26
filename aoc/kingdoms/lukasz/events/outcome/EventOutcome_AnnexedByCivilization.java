/*    */ package aoc.kingdoms.lukasz.events.outcome;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.menusInGame.Info.InGame_Info;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ 
/*    */ public class EventOutcome_AnnexedByCivilization
/*    */   extends EventOutcome {
/* 10 */   public String annexedByCivTag = "";
/*    */   
/*    */   public EventOutcome_AnnexedByCivilization(String annexCivTag) {
/* 13 */     this.annexedByCivTag = annexCivTag;
/*    */   }
/*    */ 
/*    */   
/*    */   public void updateCiv(int iCivID, int bonus_duration) {
/* 18 */     int annexCivID = Game.getCivID(this.annexedByCivTag);
/*    */     
/* 20 */     if (annexCivID != iCivID && annexCivID > 0 && iCivID > 0) {
/* 21 */       for (int i = Game.getCiv(iCivID).getNumOfProvinces() - 1; i >= 0; i--) {
/*    */         try {
/* 23 */           int pID = Game.getCiv(iCivID).getProvinceID(i);
/*    */           
/* 25 */           Game.getProvince(pID).setCivID(annexCivID);
/*    */           
/* 27 */           Game.getProvince(pID).removeArmyCivID(iCivID);
/* 28 */           Game.getProvince(pID).addCore(annexCivID);
/* 29 */         } catch (Exception ex) {
/* 30 */           CFG.exceptionStack(ex);
/*    */         } 
/*    */       } 
/*    */       
/* 34 */       Game.gameThread.addCivUpdateTotalIncomePerMonth(annexCivID);
/* 35 */       Game.gameThread.addCivUpdateTotalIncomePerMonth(iCivID);
/*    */       
/* 37 */       if (annexCivID == Game.player.iCivID) {
/* 38 */         InGame_Info.iCivID = annexCivID;
/* 39 */         InGame_Info.iCivID2 = iCivID;
/*    */         
/* 41 */         Game.menuManager.rebuildInGame_Info(Game.lang.get("AcceptedOurUltimatum"), Game.getCiv(annexCivID).getCivName() + " - " + Game.getCiv(iCivID).getCivName());
/* 42 */         InGame_Info.imgID = Images.infoDiplomacy;
/*    */       } 
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public String getStringLeft() {
/* 49 */     return Game.lang.getCiv(this.annexedByCivTag) + ", " + Game.lang.get("Annexation") + ": ";
/*    */   }
/*    */ 
/*    */   
/*    */   public String getStringRight() {
/* 54 */     return Game.getCiv(Game.player.iCivID).getCivName();
/*    */   }
/*    */ 
/*    */   
/*    */   public int getImage() {
/* 59 */     return Images.provinces;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\events\outcome\EventOutcome_AnnexedByCivilization.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */