/*    */ package aoc.kingdoms.lukasz.jakowski.Steam.Multi.Province;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_MessageType;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.SteamMultiManager;
/*    */ import java.nio.ByteBuffer;
/*    */ 
/*    */ 
/*    */ public class M_BuildBuildingCancel
/*    */ {
/*    */   public static void serializeCommand(int provinceID, int building, int buildingID) {
/*    */     try {
/* 14 */       ByteBuffer buffer = ByteBuffer.allocateDirect(16);
/*    */       
/* 16 */       buffer.putInt(M_MessageType.PROVINCE_BUILD_BUILDING_CANCEL_COMMAND.ordinal());
/*    */       
/* 18 */       buffer.putInt(provinceID);
/* 19 */       buffer.putInt(building);
/* 20 */       buffer.putInt(buildingID);
/*    */       
/* 22 */       buffer.flip();
/*    */       
/* 24 */       SteamMultiManager.sendDataToPlayers_Command(buffer);
/* 25 */     } catch (Exception ex) {
/* 26 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */   
/*    */   public static void readCommand(ByteBuffer buffer) {
/*    */     try {
/* 32 */       int provinceID = buffer.getInt();
/* 33 */       int building = buffer.getInt();
/* 34 */       int buildingID = buffer.getInt();
/*    */       
/* 36 */       int[] normalized = M_BuildBuilding.normalizeBuildingData(provinceID, building, buildingID);
/* 37 */       if (normalized != null) {
/* 38 */         Game.getProvince(provinceID).cancelBuildingConstruction(Game.getProvince(provinceID).getCivID(), normalized[0], normalized[1], true);
/*    */       }
/* 37 */     } catch (Exception ex) {
/* 38 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\Steam\Multi\Province\M_BuildBuildingCancel.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */