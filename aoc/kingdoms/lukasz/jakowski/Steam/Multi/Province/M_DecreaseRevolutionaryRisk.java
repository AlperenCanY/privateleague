/*    */ package aoc.kingdoms.lukasz.jakowski.Steam.Multi.Province;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_MessageType;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.SteamMultiManager;
/*    */ import aoc.kingdoms.lukasz.map.rebels.RevolutionManager;
/*    */ import java.nio.ByteBuffer;
/*    */ 
/*    */ 
/*    */ public class M_DecreaseRevolutionaryRisk
/*    */ {
/*    */   public static void requestCommand(int provinceID, float decreaseValue) {
/*    */     try {
/* 15 */       ByteBuffer buffer = ByteBuffer.allocateDirect(12);
/*    */       
/* 17 */       buffer.putInt(M_MessageType.PROVINCE_DECREASE_REVOLUTIONARY_RISK_REQUEST.ordinal());
/*    */       
/* 19 */       buffer.putInt(provinceID);
/*    */       
/* 21 */       buffer.flip();
/*    */       
/* 23 */       SteamMultiManager.sendDataToHost_Command(buffer);
/* 24 */     } catch (Exception ex) {
/* 25 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */   
/*    */   public static void readRequestHost(ByteBuffer buffer) {
/*    */     try {
/* 31 */       int provinceID = buffer.getInt();
/*    */       
/* 33 */       Game.revolutionManager.decreaseRevolutionaryRisk(Game.getProvince(provinceID).getCivID(), provinceID);
/* 34 */     } catch (Exception ex) {
/* 35 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public static void serializeCommand(int provinceID, float decreaseValue) {
/*    */     try {
/* 43 */       ByteBuffer buffer = ByteBuffer.allocateDirect(16);
/*    */       
/* 45 */       buffer.putInt(M_MessageType.PROVINCE_DECREASE_REVOLUTIONARY_RISK_COMMAND.ordinal());
/*    */       
/* 47 */       buffer.putInt(provinceID);
/* 48 */       buffer.putFloat(decreaseValue);
/*    */       
/* 50 */       buffer.flip();
/*    */       
/* 52 */       SteamMultiManager.sendDataToPlayers_Command(buffer);
/* 53 */     } catch (Exception ex) {
/* 54 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */   
/*    */   public static void readCommand(ByteBuffer buffer) {
/*    */     try {
/* 60 */       int provinceID = buffer.getInt();
/* 61 */       float decreaseValue = buffer.getFloat();
/*    */       
/* 63 */       RevolutionManager.decreaseRevolutionaryRisk_Multi(Game.getProvince(provinceID).getCivID(), provinceID, decreaseValue);
/* 64 */     } catch (Exception ex) {
/* 65 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\Steam\Multi\Province\M_DecreaseRevolutionaryRisk.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */