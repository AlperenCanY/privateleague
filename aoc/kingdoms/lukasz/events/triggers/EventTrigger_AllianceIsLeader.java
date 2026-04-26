/*    */ package aoc.kingdoms.lukasz.events.triggers;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.map.allianceHRE.Alliance;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class EventTrigger_AllianceIsLeader
/*    */   extends EventTrigger_Value
/*    */ {
/*    */   public boolean outCondition(int iCivID, int iProvinceID) {
/* 13 */     if ((Game.getCiv(iCivID)).inAllianceSize > 0) {
/* 14 */       for (int i = 0; i < (Game.getCiv(iCivID)).inAllianceSize; i++) {
/* 15 */         if (((Alliance)Game.alliancesSpecial.get(((Integer)(Game.getCiv(iCivID)).inAlliance.get(i)).intValue())).iLeaderCivID == iCivID) {
/* 16 */           return true;
/*    */         }
/*    */       } 
/*    */     }
/*    */     
/* 21 */     return false;
/*    */   }
/*    */ 
/*    */   
/*    */   public String getText() {
/* 26 */     if ((Game.getCiv(Game.player.iCivID)).inAllianceSize > 0) {
/* 27 */       int i = 0; if (i < (Game.getCiv(Game.player.iCivID)).inAllianceSize) {
/* 28 */         return Game.lang.get(((Alliance)Game.alliancesSpecial.get(((Integer)(Game.getCiv(Game.player.iCivID)).inAlliance.get(i)).intValue())).Name_Alliance) + ": ";
/*    */       }
/*    */     } 
/*    */     
/* 32 */     return Game.lang.get("Alliance") + ": ";
/*    */   }
/*    */ 
/*    */   
/*    */   public String getText2() {
/* 37 */     return "" + Game.lang.get("Leader");
/*    */   }
/*    */ 
/*    */   
/*    */   public String getText3() {
/* 42 */     boolean state = false;
/*    */     
/* 44 */     if ((Game.getCiv(Game.player.iCivID)).inAllianceSize > 0) {
/* 45 */       for (int i = 0; i < (Game.getCiv(Game.player.iCivID)).inAllianceSize; i++) {
/* 46 */         if (((Alliance)Game.alliancesSpecial.get(((Integer)(Game.getCiv(Game.player.iCivID)).inAlliance.get(i)).intValue())).iLeaderCivID == Game.player.iCivID) {
/* 47 */           state = true;
/*    */           
/*    */           break;
/*    */         } 
/*    */       } 
/*    */     }
/* 53 */     return " [" + Game.lang.get("Currently") + ": " + state + "]";
/*    */   }
/*    */ 
/*    */   
/*    */   public int getImage() {
/* 58 */     return Images.alliance;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\events\triggers\EventTrigger_AllianceIsLeader.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */