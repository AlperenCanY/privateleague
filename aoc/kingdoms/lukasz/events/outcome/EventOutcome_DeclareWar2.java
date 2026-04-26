/*    */ package aoc.kingdoms.lukasz.events.outcome;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.map.diplomacy.DiplomacyManager;
/*    */ import aoc.kingdoms.lukasz.menusInGame.Info.InGame_Info;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ import java.util.ArrayList;
/*    */ 
/*    */ public class EventOutcome_DeclareWar2
/*    */   extends EventOutcome
/*    */ {
/*    */   public String byCivTAG;
/*    */   public String onCivTag;
/*    */   
/*    */   public EventOutcome_DeclareWar2(String byCivTAG, String onCivTag) {
/* 17 */     this.byCivTAG = byCivTAG;
/* 18 */     this.onCivTag = onCivTag;
/*    */   }
/*    */ 
/*    */   
/*    */   public void updateCiv(int iCivID, int bonus_duration) {
/*    */     try {
/* 24 */       int byCivID = Game.getCivID(this.byCivTAG);
/* 25 */       int onCivID = Game.getCivID(this.onCivTag);
/*    */       
/* 27 */       if (byCivID > 0 && onCivID > 0 && byCivID != onCivID && Game.getCiv(byCivID).getNumOfProvinces() > 0 && Game.getCiv(onCivID).getNumOfProvinces() > 0) {
/* 28 */         DiplomacyManager.declareWar(byCivID, onCivID, true, new ArrayList());
/*    */         
/* 30 */         if (onCivID == Game.player.iCivID) {
/* 31 */           InGame_Info.iCivID = onCivID;
/* 32 */           InGame_Info.iCivID2 = byCivID;
/*    */           
/* 34 */           Game.menuManager.rebuildInGame_Info(Game.lang.get("War"), Game.getCiv(byCivID).getCivName() + " - " + Game.getCiv(onCivID).getCivName());
/* 35 */           InGame_Info.imgID = Images.infoWar;
/*    */           
/* 37 */           Game.soundsManager.loadNextMusicWar();
/*    */           
/* 39 */           Game.menuManager.rebuildInGame_Wars();
/*    */         }
/* 41 */         else if (byCivID == Game.player.iCivID) {
/* 42 */           InGame_Info.iCivID = byCivID;
/* 43 */           InGame_Info.iCivID2 = onCivID;
/*    */           
/* 45 */           Game.menuManager.rebuildInGame_Info(Game.lang.get("War"), Game.getCiv(byCivID).getCivName() + " - " + Game.getCiv(onCivID).getCivName());
/* 46 */           InGame_Info.imgID = Images.infoWar;
/*    */           
/* 48 */           Game.soundsManager.loadNextMusicWar();
/*    */           
/* 50 */           Game.menuManager.rebuildInGame_Wars();
/*    */         } 
/*    */       } 
/* 53 */     } catch (Exception ex) {
/* 54 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public String getStringLeft() {
/* 60 */     int tID = Game.getCivID(this.byCivTAG);
/*    */     
/* 62 */     if (tID > 0) {
/* 63 */       return Game.getCiv(tID).getCivName() + ": " + Game.lang.get("DeclareWarOn") + ": ";
/*    */     }
/*    */     
/* 66 */     return Game.lang.get("DeclareWarOn") + ": ";
/*    */   }
/*    */ 
/*    */   
/*    */   public String getStringRight() {
/* 71 */     int tID = Game.getCivID(this.onCivTag);
/* 72 */     if (tID > 0) {
/* 73 */       return Game.getCiv(tID).getCivName();
/*    */     }
/*    */     
/* 76 */     return Game.lang.get("None");
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public int getImage() {
/* 82 */     return Images.war;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\events\outcome\EventOutcome_DeclareWar2.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */