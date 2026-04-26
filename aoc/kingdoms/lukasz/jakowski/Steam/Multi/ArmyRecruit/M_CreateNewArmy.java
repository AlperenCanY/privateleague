/*    */ package aoc.kingdoms.lukasz.jakowski.Steam.Multi.ArmyRecruit;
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
/*    */ public class M_CreateNewArmy
/*    */ {
/*    */   public static void serializeCommand(int civID, int provinceID, String key) {
/*    */     try {
/* 16 */       ByteBuffer buffer = ByteBuffer.allocateDirect(M_ReadPacket.BUFFER_SIZE);
/*    */       
/* 18 */       buffer.putInt(M_MessageType.RECRUIT_CREATE_NEW_ARMY_COMMAND.ordinal());
/*    */       
/* 20 */       buffer.putInt(civID);
/* 21 */       buffer.putInt(provinceID);
/* 22 */       M_Helper.writeStringToBuffer(buffer, key);
/*    */       
/* 24 */       buffer.flip();
/*    */       
/* 26 */       SteamMultiManager.sendDataToPlayers_Command(buffer);
/* 27 */     } catch (Exception ex) {
/* 28 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */   
/*    */   public static void readCommand(ByteBuffer buffer) {
/*    */     try {
/* 34 */       int civID = buffer.getInt();
/* 35 */       int provinceID = buffer.getInt();
/* 36 */       String key = M_Helper.readStringFromBuffer(buffer);
/*    */       
/* 38 */       (Game.getCiv(civID)).lCreateNewArmy.put(key, Integer.valueOf(provinceID));
/* 39 */     } catch (Exception ex) {
/* 40 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\Steam\Multi\ArmyRecruit\M_CreateNewArmy.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */