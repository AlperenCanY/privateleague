/*    */ package aoc.kingdoms.lukasz.menu_element.button;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.map.province.ProvinceTouchExtraAction;
/*    */ import aoc.kingdoms.lukasz.menusInGame.InGame_Generals;
/*    */ 
/*    */ public class ButtonArmyGeneral2_Armies
/*    */   extends ButtonArmyGeneral2
/*    */ {
/*    */   public String key;
/*    */   public int iProvinceID;
/*    */   public int iCivID;
/*    */   
/*    */   public ButtonArmyGeneral2_Armies(String sName, int iCivID, int iAttack, int iDefense, int iPosX, int iPosY, int imageID, int iDay, int iMonth, int iYear, String key, int nCivID, int iProvinceID, String sIMG, int combatExperience) {
/* 15 */     super(sName, iCivID, iAttack, iDefense, iPosX, iPosY, imageID, iDay, iMonth, iYear, sIMG, combatExperience);
/*    */     
/* 17 */     this.key = key;
/* 18 */     this.iProvinceID = iProvinceID;
/* 19 */     this.iCivID = nCivID;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void actionElement() {
/* 25 */     int nArmyID = Game.getProvince(this.iProvinceID).getArmyKeyID(this.key);
/*    */     
/* 27 */     if (nArmyID < 0) {
/* 28 */       for (int i = 0; i < Game.getProvincesSize(); i++) {
/* 29 */         int outID = Game.getProvince(i).getArmyKeyID(this.key, this.iCivID);
/*    */         
/* 31 */         if (outID >= 0) {
/* 32 */           this.iProvinceID = i;
/* 33 */           nArmyID = outID;
/*    */           
/*    */           break;
/*    */         } 
/*    */       } 
/*    */     }
/* 39 */     if (nArmyID >= 0) {
/* 40 */       if (!Game.getProvince(this.iProvinceID).getDrawProvince()) {
/* 41 */         Game.mapCoords.centerToProvinceID(this.iProvinceID);
/*    */       }
/*    */       
/* 44 */       Game.clearActiveArmy();
/*    */       
/* 46 */       Game.HoveredArmy nHA = new Game.HoveredArmy();
/*    */       
/* 48 */       nHA.key = (Game.getProvince(this.iProvinceID).getArmy(nArmyID)).key;
/* 49 */       nHA.iCivID = (Game.getProvince(this.iProvinceID).getArmy(nArmyID)).civID;
/* 50 */       nHA.iProvinceID = this.iProvinceID;
/* 51 */       nHA.iArmyID = nArmyID;
/*    */       
/* 53 */       Game.addActiveArmy(nHA);
/* 54 */       ProvinceTouchExtraAction.actionUp_SetActiveArmy();
/*    */       
/* 56 */       if (Game.menuManager.getVisibleInGame_Generals()) {
/* 57 */         if (InGame_Generals.assignProvinceID >= 0 && InGame_Generals.assignProvinceID != this.iProvinceID && !InGame_Generals.assignArmyKey.equals(this.key)) {
/* 58 */           int tDivID = Game.getProvince(this.iProvinceID).getArmyKeyID(this.key);
/*    */           
/* 60 */           if (tDivID >= 0) {
/* 61 */             InGame_Generals.assignProvinceID = this.iProvinceID;
/* 62 */             InGame_Generals.assignArmyKey = this.key;
/*    */           } else {
/*    */             
/* 65 */             InGame_Generals.assignProvinceID = -1;
/* 66 */             Game.menuManager.addToast_Error(Game.lang.get("ArmyNotFound"));
/*    */           } 
/*    */           
/* 69 */           Game.menuManager.setOrderInGame_Generals();
/*    */         } else {
/*    */           
/* 72 */           Game.menuManager.setVisibleInGame_Generals(false);
/*    */         } 
/*    */       } else {
/*    */         
/* 76 */         InGame_Generals.assignProvinceID = this.iProvinceID;
/* 77 */         InGame_Generals.assignArmyKey = this.key;
/*    */         
/* 79 */         InGame_Generals.backButton = false;
/* 80 */         Game.menuManager.rebuildInGame_Generals();
/* 81 */         Game.menuManager.setVisibleInGame_Generals(true);
/*    */       } 
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\button\ButtonArmyGeneral2_Armies.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */