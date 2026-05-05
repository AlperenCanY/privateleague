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
/*    */   public static void serializeCommand(int paramInt1, boolean paramBoolean, int paramInt2) {
/*    */     try {
/* 15 */       ByteBuffer byteBuffer = ByteBuffer.allocateDirect(M_ReadPacket.BUFFER_SIZE);
/*    */       
/* 17 */       byteBuffer.putInt(M_MessageType.VASSAL_OIL_TRANSFER_COMMAND.ordinal());
/*    */       
/* 19 */       byteBuffer.putInt(paramInt1);
/* 20 */       M_Helper.putBoolean(byteBuffer, paramBoolean);
/* 21 */       byteBuffer.putInt(paramInt2);
/*    */       
/* 23 */       byteBuffer.flip();
/*    */       
/* 25 */       SteamMultiManager.sendDataToPlayers_Command(byteBuffer);
/* 26 */     } catch (Exception exception) {
/* 27 */       CFG.exceptionStack(exception);
/*    */     } 
/*    */   }
/*    */   
/*    */   public static void readCommand(ByteBuffer paramByteBuffer) {
/*    */     try {
/* 33 */       int i = paramByteBuffer.getInt();
/* 34 */       boolean bool = M_Helper.readBoolean(paramByteBuffer);
/* 35 */       int j = paramByteBuffer.getInt();
/*    */       
/* 37 */       (Game.getCiv(j)).diplomacy.setVassal_TransferOil(i, bool, j, true);
/* 38 */     } catch (Exception exception) {
/* 39 */       CFG.exceptionStack(exception);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Users\PC\Downloads\Test16.jar!\aoc\kingdoms\lukasz\jakowski\Steam\Multi\Civilization\Vassals\M_Vassal_OilTransfer.class
 * Java compiler version: 26 (70.0)
 * JD-Core Version:       1.1.3
 */