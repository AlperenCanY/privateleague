/*    */ package aoc.kingdoms.lukasz.events.outcome;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.map.diplomacy.DiplomacyManager;
/*    */ import aoc.kingdoms.lukasz.menusInGame.Info.InGame_Info;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ import java.util.ArrayList;
/*    */ 
/*    */ public class EventOutcome_DeclareWar
/*    */   extends EventOutcome
/*    */ {
/*    */   public String value;
/*    */   
/*    */   public EventOutcome_DeclareWar(String value) {
/* 16 */     this.value = value;
/*    */   }
/*    */ 
/*    */   
/*    */   public void updateCiv(int iCivID, int bonus_duration) {
/*    */     try {
/* 22 */       int tID = Game.getCivID(this.value);
/*    */       
/* 24 */       if (tID > 0 && iCivID != tID && Game.getCiv(tID).getNumOfProvinces() > 0) {
/* 25 */         DiplomacyManager.declareWar(iCivID, tID, true, new ArrayList());
/*    */         
/* 27 */         if (iCivID == Game.player.iCivID) {
/* 28 */           InGame_Info.iCivID = iCivID;
/* 29 */           InGame_Info.iCivID2 = tID;
/*    */           
/* 31 */           Game.menuManager.rebuildInGame_Info(Game.lang.get("War"), Game.getCiv(Game.player.iCivID).getCivName() + " - " + Game.getCiv(tID).getCivName());
/* 32 */           InGame_Info.imgID = Images.infoWar;
/*    */           
/* 34 */           Game.soundsManager.loadNextMusicWar();
/*    */           
/* 36 */           Game.menuManager.rebuildInGame_Wars();
/*    */         } 
/*    */       } 
/* 39 */     } catch (Exception ex) {
/* 40 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public String getStringLeft() {
/* 46 */     return Game.lang.get("DeclareWarOn") + ": ";
/*    */   }
/*    */ 
/*    */   
/*    */   public String getStringRight() {
/* 51 */     int tID = Game.getCivID(this.value);
/* 52 */     if (tID > 0) {
/* 53 */       return Game.getCiv(tID).getCivName();
/*    */     }
/*    */     
/* 56 */     return Game.lang.get("None");
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public int getImage() {
/* 62 */     return Images.war;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\events\outcome\EventOutcome_DeclareWar.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */