/*    */ package aoc.kingdoms.lukasz.menu_element.button;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.menusInGame.InGame_Generals;
/*    */ 
/*    */ public class ButtonArmyNoGeneral2_Armies
/*    */   extends ButtonArmyNoGeneral2 {
/*    */   public String key;
/*    */   public int iProvinceID;
/*    */   public int iCivID;
/*    */   
/*    */   public ButtonArmyNoGeneral2_Armies(String sName, int iCivID, int iPosX, int iPosY, String key, int nCivID, int iProvinceID) {
/* 13 */     super(sName, iCivID, iPosX, iPosY, true);
/*    */     
/* 15 */     this.key = key;
/* 16 */     this.iProvinceID = iProvinceID;
/* 17 */     this.iCivID = nCivID;
/*    */   }
/*    */ 
/*    */   
/*    */   public void actionElement() {
/* 22 */     if (this.iProvinceID >= 0) {
/* 23 */       int nArmyID = Game.getProvince(this.iProvinceID).getArmyKeyID(this.key);
/*    */       
/* 25 */       if (nArmyID < 0) {
/* 26 */         for (int i = 0; i < Game.getProvincesSize(); i++) {
/* 27 */           int outID = Game.getProvince(i).getArmyKeyID(this.key, this.iCivID);
/*    */           
/* 29 */           if (outID >= 0) {
/* 30 */             this.iProvinceID = i;
/* 31 */             nArmyID = outID;
/*    */             
/*    */             break;
/*    */           } 
/*    */         } 
/*    */       }
/* 37 */       if (nArmyID >= 0) {
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */         
/* 44 */         Game.HoveredArmy nHA = new Game.HoveredArmy();
/*    */         
/* 46 */         nHA.key = (Game.getProvince(this.iProvinceID).getArmy(nArmyID)).key;
/* 47 */         nHA.iCivID = (Game.getProvince(this.iProvinceID).getArmy(nArmyID)).civID;
/* 48 */         nHA.iProvinceID = this.iProvinceID;
/* 49 */         nHA.iArmyID = nArmyID;
/*    */ 
/*    */ 
/*    */ 
/*    */         
/* 54 */         if (Game.menuManager.getVisibleInGame_Generals()) {
/* 55 */           if (InGame_Generals.assignProvinceID != this.iProvinceID && !InGame_Generals.assignArmyKey.equals(this.key)) {
/* 56 */             int tDivID = Game.getProvince(this.iProvinceID).getArmyKeyID(this.key);
/*    */             
/* 58 */             if (tDivID >= 0) {
/* 59 */               InGame_Generals.assignProvinceID = this.iProvinceID;
/* 60 */               InGame_Generals.assignArmyKey = this.key;
/*    */             } else {
/*    */               
/* 63 */               InGame_Generals.assignProvinceID = -1;
/* 64 */               Game.menuManager.addToast_Error(Game.lang.get("ArmyNotFound"));
/*    */             } 
/*    */             
/* 67 */             Game.menuManager.setOrderInGame_Generals();
/*    */           } else {
/*    */             
/* 70 */             Game.menuManager.setVisibleInGame_Generals(false);
/*    */           } 
/*    */         } else {
/*    */           
/* 74 */           InGame_Generals.assignProvinceID = this.iProvinceID;
/* 75 */           InGame_Generals.assignArmyKey = this.key;
/*    */           
/* 77 */           int armyID = Game.getProvince(this.iProvinceID).getArmyKeyID(this.key);
/*    */           
/* 79 */           if (Game.getCiv(Game.player.iCivID).getGeneralsNotAssignedSize() == 0 && (Game.getProvince(this.iProvinceID).getArmy(armyID)).civID == Game.player.iCivID) {
/* 80 */             if (Game.menuManager.getVisibleInGame_GeneralRecruit()) {
/* 81 */               Game.menuManager.setVisibleInGame_GeneralRecruit(false);
/*    */             } else {
/*    */               
/* 84 */               Game.menuManager.rebuildInGame_GeneralRecruit();
/*    */             } 
/*    */           } else {
/*    */             
/* 88 */             InGame_Generals.backButton = false;
/* 89 */             Game.menuManager.rebuildInGame_Generals();
/* 90 */             Game.menuManager.setVisibleInGame_Generals(true);
/*    */           } 
/*    */         } 
/*    */       } 
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\button\ButtonArmyNoGeneral2_Armies.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */