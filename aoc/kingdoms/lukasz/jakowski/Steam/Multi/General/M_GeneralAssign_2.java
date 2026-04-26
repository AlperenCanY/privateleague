/*    */ package aoc.kingdoms.lukasz.jakowski.Steam.Multi.General;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_Helper;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_MessageType;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_ReadPacket;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.SteamMultiManager;
/*    */ import aoc.kingdoms.lukasz.menu_element.button.ButtonArmyGeneral_Assign;
/*    */ import java.nio.ByteBuffer;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class M_GeneralAssign_2
/*    */ {
/*    */   public static void serializeCommand(int provinceID, String armyKey, String generalKey, int civID, boolean swapGenerals) {
/*    */     try {
/* 17 */       ByteBuffer buffer = ByteBuffer.allocateDirect(M_ReadPacket.BUFFER_SIZE);
/*    */       
/* 19 */       buffer.putInt(M_MessageType.GENERAL_ASSIGN_COMMAND_2.ordinal());
/*    */       
/* 21 */       buffer.putInt(provinceID);
/* 22 */       M_Helper.writeStringToBuffer(buffer, armyKey);
/* 23 */       M_Helper.writeStringToBuffer(buffer, generalKey);
/* 24 */       buffer.putInt(civID);
/*    */       
/* 26 */       M_Helper.putBoolean(buffer, swapGenerals);
/*    */       
/* 28 */       buffer.flip();
/*    */       
/* 30 */       SteamMultiManager.sendDataToPlayers_Command(buffer);
/* 31 */     } catch (Exception ex) {
/* 32 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */   
/*    */   public static void readCommand(ByteBuffer buffer) {
/*    */     try {
/* 38 */       int provinceID = buffer.getInt();
/* 39 */       String armyKey = M_Helper.readStringFromBuffer(buffer);
/* 40 */       String generalKey = M_Helper.readStringFromBuffer(buffer);
/* 41 */       int civID = buffer.getInt();
/*    */       
/* 43 */       boolean swapGenerals = M_Helper.readBoolean(buffer);
/*    */       
/* 45 */       ButtonArmyGeneral_Assign.assignGeneral(civID, generalKey, swapGenerals, provinceID, armyKey, true);
/* 46 */     } catch (Exception ex) {
/* 47 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\Steam\Multi\General\M_GeneralAssign_2.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */