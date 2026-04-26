/*    */ package aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization.Capital;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_MessageType;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.SteamMultiManager;
/*    */ import aoc.kingdoms.lukasz.menusInGame.Court.InGame_Court;
/*    */ import aoc.kingdoms.lukasz.menusInGame.Court.InGame_CourtOptions;
/*    */ import aoc.kingdoms.lukasz.menusInGame.Info.InGame_Info;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ import java.nio.ByteBuffer;
/*    */ 
/*    */ 
/*    */ public class M_UpgradeMilitaryAcademyForGenerals
/*    */ {
/*    */   public static void requestCommand(int civID) {
/*    */     try {
/* 18 */       ByteBuffer buffer = ByteBuffer.allocateDirect(8);
/*    */       
/* 20 */       buffer.putInt(M_MessageType.UPGRADE_MILITARY_ACADEMY_GENERALS_REQUEST.ordinal());
/*    */       
/* 22 */       buffer.putInt(civID);
/*    */       
/* 24 */       buffer.flip();
/*    */       
/* 26 */       SteamMultiManager.sendDataToHost_Command(buffer);
/* 27 */     } catch (Exception ex) {
/* 28 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */   
/*    */   public static void readRequestHost(ByteBuffer buffer) {
/*    */     try {
/* 34 */       int civID = buffer.getInt();
/*    */       
/* 36 */       Game.getCiv(civID).upgradeMilitaryAcademyForGenerals(false);
/* 37 */     } catch (Exception ex) {
/* 38 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static void serializeCommand(int civID) {
/*    */     try {
/* 47 */       ByteBuffer buffer = ByteBuffer.allocateDirect(8);
/*    */       
/* 49 */       buffer.putInt(M_MessageType.UPGRADE_MILITARY_ACADEMY_GENERALS_COMMAND.ordinal());
/*    */       
/* 51 */       buffer.putInt(civID);
/*    */       
/* 53 */       buffer.flip();
/*    */       
/* 55 */       SteamMultiManager.sendDataToPlayers_Command(buffer);
/* 56 */     } catch (Exception ex) {
/* 57 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */   
/*    */   public static void readCommand(ByteBuffer buffer) {
/*    */     try {
/* 63 */       int civID = buffer.getInt();
/*    */       
/* 65 */       Game.getCiv(civID).upgradeMilitaryAcademyForGenerals(true);
/*    */       
/* 67 */       if (civID == Game.player.iCivID) {
/* 68 */         InGame_Info.iCivID = Game.player.iCivID;
/* 69 */         InGame_Info.iCivID2 = 0;
/*    */         
/* 71 */         Game.menuManager.rebuildInGame_Info(Game.lang.get("MilitaryAcademyForGenerals"), Game.lang.get("Level") + ": " + Game.getCiv(Game.player.iCivID).getMilitaryAcademyForGeneralsLevel() + " / " + Game.getMilitaryAcademyForGenerals_MaxLvl(Game.player.iCivID));
/* 72 */         InGame_Info.imgID = Images.infoGeneral;
/*    */         
/* 74 */         Game.getCiv(Game.player.iCivID).updateTotalIncomePerMonth();
/*    */         
/* 76 */         if (Game.menuManager.getVisibleInGame_Court() && InGame_CourtOptions.iActiveID == InGame_CourtOptions.iGovernmentID) {
/* 77 */           Game.menuManager.rebuildInGame_Government_SavePos();
/* 78 */           Game.menuManager.setVisibleInGame_Court(true);
/*    */           
/* 80 */           InGame_Court.lTime = 0L;
/*    */         } 
/*    */       } 
/* 83 */     } catch (Exception ex) {
/* 84 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\Steam\Multi\Civilization\Capital\M_UpgradeMilitaryAcademyForGenerals.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */