/*    */ package aoc.kingdoms.lukasz.jakowski.Steam.Multi.Province;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_MessageType;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.SteamMultiManager;
/*    */ import java.nio.ByteBuffer;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class M_BuildingDestroy
/*    */ {
/*    */   public static void requestCommand(int provinceID, int building, int buildingID) {
/*    */     try {
/* 19 */       ByteBuffer buffer = ByteBuffer.allocateDirect(16);
/*    */       
/* 21 */       buffer.putInt(M_MessageType.PROVINCE_BUILDING_DESTROY_REQUEST.ordinal());
/*    */       
/* 23 */       buffer.putInt(provinceID);
/* 24 */       buffer.putInt(building);
/* 25 */       buffer.putInt(buildingID);
/*    */       
/* 27 */       buffer.flip();
/*    */       
/* 29 */       SteamMultiManager.sendDataToHost_Command(buffer);
/* 30 */     } catch (Exception ex) {
/* 31 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */   
/*    */   public static void readRequestHost(ByteBuffer buffer) {
/*    */     try {
/* 37 */       int provinceID = buffer.getInt();
/*    */       
/* 39 */       int building = buffer.getInt();
/* 40 */       int buildingID = buffer.getInt();
/*    */       
/* 42 */       Game.getProvince(provinceID).destroyBuilding(building, buildingID);
/* 43 */     } catch (Exception ex) {
/* 44 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public static void serializeCommand(int provinceID, int building, int buildingID) {
/*    */     try {
/* 52 */       ByteBuffer buffer = ByteBuffer.allocateDirect(16);
/*    */       
/* 54 */       buffer.putInt(M_MessageType.PROVINCE_BUILDING_DESTROY_COMMANDS.ordinal());
/*    */       
/* 56 */       buffer.putInt(provinceID);
/* 57 */       buffer.putInt(building);
/* 58 */       buffer.putInt(buildingID);
/*    */       
/* 60 */       buffer.flip();
/*    */       
/* 62 */       SteamMultiManager.sendDataToPlayers_Command(buffer);
/* 63 */     } catch (Exception ex) {
/* 64 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */   
/*    */   public static void readCommand(ByteBuffer buffer) {
/*    */     try {
/* 70 */       int provinceID = buffer.getInt();
/* 71 */       int building = buffer.getInt();
/* 72 */       int buildingID = buffer.getInt();
/*    */       
/* 74 */       Game.getProvince(provinceID).destroyBuilding(building, buildingID, true);
/* 75 */     } catch (Exception ex) {
/* 76 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\Steam\Multi\Province\M_BuildingDestroy.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */