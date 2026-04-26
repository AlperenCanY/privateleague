/*    */ package aoc.kingdoms.lukasz.events.triggers;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.map.allianceHRE.Alliance;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ 
/*    */ public class EventTrigger_AllianceIsNotInAlliance extends EventTrigger_Value {
/*    */   public int value;
/*    */   
/*    */   public EventTrigger_AllianceIsNotInAlliance(int value) {
/* 11 */     this.value = value;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean outCondition(int iCivID, int iProvinceID) {
/* 16 */     if ((Game.getCiv(iCivID)).inAllianceSize > 0) {
/* 17 */       for (int i = 0; i < (Game.getCiv(iCivID)).inAllianceSize; i++) {
/* 18 */         if (((Integer)(Game.getCiv(iCivID)).inAlliance.get(i)).intValue() == this.value && ((Alliance)Game.alliancesSpecial.get(((Integer)(Game.getCiv(iCivID)).inAlliance.get(i)).intValue())).isInAlliance(iCivID)) {
/* 19 */           return false;
/*    */         }
/*    */       } 
/*    */     }
/*    */     
/* 24 */     return true;
/*    */   }
/*    */ 
/*    */   
/*    */   public String getText() {
/* 29 */     if (this.value < Game.alliancesSpecialSize) {
/* 30 */       return Game.lang.get(((Alliance)Game.alliancesSpecial.get(((Integer)(Game.getCiv(Game.player.iCivID)).inAlliance.get(this.value)).intValue())).Name_Alliance) + ": ";
/*    */     }
/*    */     
/* 33 */     return Game.lang.get("Alliance") + ": ";
/*    */   }
/*    */ 
/*    */   
/*    */   public String getText2() {
/* 38 */     return "" + Game.lang.get("Member") + ", " + Game.lang.get("NOT");
/*    */   }
/*    */ 
/*    */   
/*    */   public String getText3() {
/* 43 */     boolean state = false;
/*    */     
/* 45 */     if ((Game.getCiv(Game.player.iCivID)).inAllianceSize > 0) {
/* 46 */       for (int i = 0; i < (Game.getCiv(Game.player.iCivID)).inAllianceSize; i++) {
/* 47 */         if (((Integer)(Game.getCiv(Game.player.iCivID)).inAlliance.get(i)).intValue() == this.value && ((Alliance)Game.alliancesSpecial.get(((Integer)(Game.getCiv(Game.player.iCivID)).inAlliance.get(i)).intValue())).isInAlliance(Game.player.iCivID)) {
/* 48 */           state = true;
/*    */           
/*    */           break;
/*    */         } 
/*    */       } 
/*    */     }
/* 54 */     return " [" + Game.lang.get("Currently") + ": " + (!state ? 1 : 0) + "]";
/*    */   }
/*    */ 
/*    */   
/*    */   public int getImage() {
/* 59 */     return Images.alliance;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\events\triggers\EventTrigger_AllianceIsNotInAlliance.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */