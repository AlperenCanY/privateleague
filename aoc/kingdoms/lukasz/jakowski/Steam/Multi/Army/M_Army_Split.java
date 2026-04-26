/*    */ package aoc.kingdoms.lukasz.jakowski.Steam.Multi.Army;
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
/*    */ public class M_Army_Split
/*    */ {
/*    */   public static void requestCommand(int provinceID, int civID, String key) {
/*    */     try {
/* 16 */       ByteBuffer buffer = ByteBuffer.allocateDirect(M_ReadPacket.BUFFER_SIZE);
/*    */       
/* 18 */       buffer.putInt(M_MessageType.ARMY_SPLIT_REQUEST.ordinal());
/*    */       
/* 20 */       buffer.putInt(provinceID);
/* 21 */       buffer.putInt(civID);
/* 22 */       M_Helper.writeStringToBuffer(buffer, key);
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
/* 34 */       int provinceID = buffer.getInt();
/* 35 */       int civID = buffer.getInt();
/* 36 */       String key = M_Helper.readStringFromBuffer(buffer);
/*    */       
/* 38 */       int armyID = Game.getProvince(provinceID).getArmyKeyID(key, civID);
/*    */       
/* 40 */       if (armyID >= 0) {
/* 41 */         Game.getProvince(provinceID).splitInHalf(armyID, false);
/*    */       }
/* 43 */     } catch (Exception ex) {
/* 44 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\Steam\Multi\Army\M_Army_Split.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */