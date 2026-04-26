/*    */ package aoc.kingdoms.lukasz.jakowski.Steam.Multi.General;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_Helper;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_MessageType;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_ReadPacket;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.SteamMultiManager;
/*    */ import java.nio.ByteBuffer;
/*    */ 
/*    */ 
/*    */ public class M_GeneralAssign
/*    */ {
/*    */   public static void serializeCommand(int provinceID, String armyKey, String generalKey, int civID) {
/*    */     try {
/* 16 */       ByteBuffer buffer = ByteBuffer.allocateDirect(M_ReadPacket.BUFFER_SIZE);
/*    */       
/* 18 */       buffer.putInt(M_MessageType.GENERAL_ASSIGN_COMMAND.ordinal());
/*    */       
/* 20 */       buffer.putInt(provinceID);
/* 21 */       M_Helper.writeStringToBuffer(buffer, armyKey);
/* 22 */       M_Helper.writeStringToBuffer(buffer, generalKey);
/* 23 */       buffer.putInt(civID);
/*    */       
/* 25 */       buffer.flip();
/*    */       
/* 27 */       SteamMultiManager.sendDataToPlayers_Command(buffer);
/* 28 */     } catch (Exception ex) {
/* 29 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */   
/*    */   public static void readCommand(ByteBuffer buffer) {
/*    */     try {
/* 35 */       int provinceID = buffer.getInt();
/* 36 */       String armyKey = M_Helper.readStringFromBuffer(buffer);
/* 37 */       String generalKey = M_Helper.readStringFromBuffer(buffer);
/* 38 */       int civID = buffer.getInt();
/*    */       
/* 40 */       Game.getCiv(civID).assignGeneralToArmy_Multi(provinceID, armyKey, generalKey, civID);
/* 41 */     } catch (Exception ex) {
/* 42 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\Steam\Multi\General\M_GeneralAssign.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */