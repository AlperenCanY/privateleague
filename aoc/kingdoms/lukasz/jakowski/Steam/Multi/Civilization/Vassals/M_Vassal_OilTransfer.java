/*    */ package aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization.Vassals;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_Helper;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_MessageType;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_ReadPacket;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.SteamMultiManager;
/*    */ import java.nio.ByteBuffer;
/*    */ 
/*    */ public class M_Vassal_OilTransfer
/*    */ {
/*    */   public static void serializeCommand(int vassalCivID, boolean transferOil, int civID) {
/*    */     try {
/* 15 */       ByteBuffer buffer = ByteBuffer.allocateDirect(M_ReadPacket.BUFFER_SIZE);
/*    */       
/* 17 */       buffer.putInt(M_MessageType.VASSAL_OIL_TRANSFER_COMMAND.ordinal());
/*    */       
/* 19 */       buffer.putInt(vassalCivID);
/* 20 */       M_Helper.putBoolean(buffer, transferOil);
/* 21 */       buffer.putInt(civID);
/*    */       
/* 23 */       buffer.flip();
/*    */       
/* 25 */       SteamMultiManager.sendDataToPlayers_Command(buffer);
/* 26 */     } catch (Exception ex) {
/* 27 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */   
/*    */   public static void readCommand(ByteBuffer buffer) {
/*    */     try {
/* 33 */       int vassalCivID = buffer.getInt();
/* 34 */       boolean transferOil = M_Helper.readBoolean(buffer);
/* 35 */       int civID = buffer.getInt();
/*    */       
/* 37 */       (Game.getCiv(civID)).diplomacy.setVassal_TransferOil(vassalCivID, transferOil, civID, true);
/* 38 */     } catch (Exception ex) {
/* 39 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */ }
