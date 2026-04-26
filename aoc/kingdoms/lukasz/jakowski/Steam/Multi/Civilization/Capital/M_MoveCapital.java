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
/*    */ public class M_MoveCapital
/*    */ {
/*    */   public static void requestCommand(int civID, int provinceID) {
/*    */     try {
/* 18 */       ByteBuffer buffer = ByteBuffer.allocateDirect(12);
/*    */       
/* 20 */       buffer.putInt(M_MessageType.MOVE_CAPITAL_REQUEST.ordinal());
/*    */       
/* 22 */       buffer.putInt(civID);
/* 23 */       buffer.putInt(provinceID);
/*    */       
/* 25 */       buffer.flip();
/*    */       
/* 27 */       SteamMultiManager.sendDataToHost_Command(buffer);
/* 28 */     } catch (Exception ex) {
/* 29 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */   
/*    */   public static void readRequestHost(ByteBuffer buffer) {
/*    */     try {
/* 35 */       int civID = buffer.getInt();
/* 36 */       int toProvinceID = buffer.getInt();
/*    */       
/* 38 */       Game.getCiv(civID).moveCapital(toProvinceID, false);
/* 39 */     } catch (Exception ex) {
/* 40 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public static void serializeCommand(int civID, int toProvinceID) {
/*    */     try {
/* 48 */       ByteBuffer buffer = ByteBuffer.allocateDirect(12);
/*    */       
/* 50 */       buffer.putInt(M_MessageType.MOVE_CAPITAL_COMMAND.ordinal());
/*    */       
/* 52 */       buffer.putInt(civID);
/* 53 */       buffer.putInt(toProvinceID);
/*    */       
/* 55 */       buffer.flip();
/*    */       
/* 57 */       SteamMultiManager.sendDataToPlayers_Command(buffer);
/* 58 */     } catch (Exception ex) {
/* 59 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */   
/*    */   public static void readCommand(ByteBuffer buffer) {
/*    */     try {
/* 65 */       int civID = buffer.getInt();
/* 66 */       int toProvinceID = buffer.getInt();
/*    */       
/* 68 */       Game.getCiv(civID).moveCapital(toProvinceID, true);
/*    */       
/* 70 */       if (civID == Game.player.iCivID) {
/* 71 */         InGame_Info.iCivID = Game.player.iCivID;
/* 72 */         InGame_Info.iCivID2 = 0;
/*    */         
/* 74 */         Game.menuManager.rebuildInGame_Info(Game.lang.get("CapitalMoved"), Game.getProvince(Game.getCiv(Game.player.iCivID).getCapitalProvinceID()).getProvinceName());
/* 75 */         InGame_Info.imgID = Images.infoCrown;
/*    */         
/* 77 */         if (Game.menuManager.getVisibleInGame_Court() && InGame_CourtOptions.iActiveID == InGame_CourtOptions.iGovernmentID) {
/* 78 */           Game.menuManager.rebuildInGame_Government_SavePos();
/* 79 */           Game.menuManager.setVisibleInGame_Court(true);
/*    */           
/* 81 */           InGame_Court.lTime = 0L;
/*    */         } 
/*    */       } 
/* 84 */     } catch (Exception ex) {
/* 85 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\Steam\Multi\Civilization\Capital\M_MoveCapital.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */