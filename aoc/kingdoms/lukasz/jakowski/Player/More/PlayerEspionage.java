/*    */ package aoc.kingdoms.lukasz.jakowski.Player.More;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*    */ import aoc.kingdoms.lukasz.map.diplomacy.DiplomacyEspionageMission;
/*    */ import aoc.kingdoms.lukasz.map.diplomacy.DiplomacyManager;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ public class PlayerEspionage
/*    */ {
/* 13 */   public List<DiplomacyEspionageMission> espionageMissions = new ArrayList<>();
/* 14 */   public int iEspionageMissionsSize = 0;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public final void addEspionageMission(int iCivID) {
/* 21 */     for (int i = 0; i < this.iEspionageMissionsSize; i++) {
/* 22 */       if (((DiplomacyEspionageMission)this.espionageMissions.get(i)).iCivID == iCivID) {
/*    */         return;
/*    */       }
/*    */     } 
/*    */     
/* 27 */     this.espionageMissions.add(new DiplomacyEspionageMission(iCivID, Game_Calendar.TURN_ID + DiplomacyManager.sendSpyTime(Game.player.iCivID, iCivID)));
/* 28 */     this.iEspionageMissionsSize = this.espionageMissions.size();
/*    */   }
/*    */ 
/*    */   
/*    */   public final void removeExpiredEspionageMissions() {
/* 33 */     if (this.iEspionageMissionsSize > 0) {
/* 34 */       for (int i = this.iEspionageMissionsSize - 1; i >= 0; i--) {
/* 35 */         if (((DiplomacyEspionageMission)this.espionageMissions.get(i)).iReportExpiresTurnID <= Game_Calendar.TURN_ID) {
/* 36 */           this.espionageMissions.remove(i);
/*    */         }
/*    */       } 
/*    */       
/* 40 */       this.iEspionageMissionsSize = this.espionageMissions.size();
/*    */     } 
/*    */   }
/*    */   
/*    */   public final void removeEspionageMission(int iRemoveCivID) {
/* 45 */     for (int i = 0; i < this.iEspionageMissionsSize; i++) {
/* 46 */       if (((DiplomacyEspionageMission)this.espionageMissions.get(i)).iCivID == iRemoveCivID) {
/* 47 */         this.espionageMissions.remove(i);
/*    */         return;
/*    */       } 
/*    */     } 
/*    */   }
/*    */   
/*    */   public final boolean espionageMission_IsAdded(int iCivID) {
/* 54 */     for (int i = 0; i < this.iEspionageMissionsSize; i++) {
/* 55 */       if (((DiplomacyEspionageMission)this.espionageMissions.get(i)).iCivID == iCivID) {
/* 56 */         return true;
/*    */       }
/*    */     } 
/*    */     
/* 60 */     return false;
/*    */   }
/*    */   
/*    */   public final int espionageMission_ReportEndTurn(int iCivID) {
/* 64 */     for (int i = 0; i < this.iEspionageMissionsSize; i++) {
/* 65 */       if (((DiplomacyEspionageMission)this.espionageMissions.get(i)).iCivID == iCivID) {
/* 66 */         return ((DiplomacyEspionageMission)this.espionageMissions.get(i)).iReportExpiresTurnID;
/*    */       }
/*    */     } 
/*    */     
/* 70 */     return 0;
/*    */   }
/*    */   
/*    */   public final void clearEspionageMissions() {
/* 74 */     this.espionageMissions.clear();
/* 75 */     this.iEspionageMissionsSize = 0;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\Player\More\PlayerEspionage.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */