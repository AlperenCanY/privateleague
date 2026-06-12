/*    */ package aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_Helper;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_MessageType;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.SteamMultiManager;
/*    */ import java.nio.ByteBuffer;
/*    */ 
/*    */ 
/*    */ public class M_ChangeGovernment
/*    */ {
/*    */   private static boolean isValidGovernmentCommand(int paramInt1, int paramInt2) {
/*    */     try {
/* 15 */       return (paramInt1 > 0 && paramInt1 < Game.getCivsSize() && paramInt2 >= 0 && paramInt2 < Game.ideologiesManager.getIdeologiesSize());
/* 16 */     } catch (Exception exception) {
/* 17 */       CFG.exceptionStack(exception);
/* 18 */       return false;
/*    */     } 
/*    */   }
/*    */   
/*    */   public static void requestCommand(int paramInt1, int paramInt2, boolean paramBoolean) {
/*    */     try {
/* 24 */       if (!isValidGovernmentCommand(paramInt1, paramInt2)) {
/*    */         return;
/*    */       }
/* 27 */       ByteBuffer byteBuffer = ByteBuffer.allocateDirect(16);
/*    */       
/* 29 */       byteBuffer.putInt(M_MessageType.CHANGE_GOVERNMENT_REQUEST.ordinal());
/*    */       
/* 31 */       byteBuffer.putInt(paramInt1);
/* 32 */       byteBuffer.putInt(paramInt2);
/* 33 */       M_Helper.putBoolean(byteBuffer, paramBoolean);
/*    */       
/* 35 */       byteBuffer.flip();
/*    */       
/* 37 */       SteamMultiManager.sendDataToHost_Command(byteBuffer);
/* 38 */     } catch (Exception exception) {
/* 39 */       CFG.exceptionStack(exception);
/*    */     } 
/*    */   }
/*    */   
/*    */   public static void readRequestHost(ByteBuffer paramByteBuffer) {
/*    */     try {
/* 45 */       if (paramByteBuffer.remaining() < 9) {
/*    */         return;
/*    */       }
/* 48 */       int i = paramByteBuffer.getInt();
/* 49 */       int j = paramByteBuffer.getInt();
/* 50 */       boolean bool = M_Helper.readBoolean(paramByteBuffer);
/*    */       
/* 52 */       if (!isValidGovernmentCommand(i, j)) {
/*    */         return;
/*    */       }
/* 55 */       Game.ideologiesManager.changeGovernmentType(i, j, bool, false);
/* 56 */     } catch (Exception exception) {
/* 57 */       CFG.exceptionStack(exception);
/*    */     } 
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public static void serializeCommand(int paramInt1, int paramInt2, boolean paramBoolean) {
/*    */     try {
/* 65 */       if (!isValidGovernmentCommand(paramInt1, paramInt2)) {
/*    */         return;
/*    */       }
/* 68 */       ByteBuffer byteBuffer = ByteBuffer.allocateDirect(16);
/*    */       
/* 70 */       byteBuffer.putInt(M_MessageType.CHANGE_GOVERNMENT_COMMAND.ordinal());
/*    */       
/* 72 */       byteBuffer.putInt(paramInt1);
/* 73 */       byteBuffer.putInt(paramInt2);
/* 74 */       M_Helper.putBoolean(byteBuffer, paramBoolean);
/*    */       
/* 76 */       byteBuffer.flip();
/*    */       
/* 78 */       SteamMultiManager.sendDataToPlayers_Command(byteBuffer);
/* 79 */     } catch (Exception exception) {
/* 80 */       CFG.exceptionStack(exception);
/*    */     } 
/*    */   }
/*    */   
/*    */   public static void readCommand(ByteBuffer paramByteBuffer) {
/*    */     try {
/* 86 */       if (paramByteBuffer.remaining() < 9) {
/*    */         return;
/*    */       }
/* 89 */       int i = paramByteBuffer.getInt();
/* 90 */       int j = paramByteBuffer.getInt();
/* 91 */       boolean bool = M_Helper.readBoolean(paramByteBuffer);
/*    */       
/* 93 */       if (!isValidGovernmentCommand(i, j)) {
/*    */         return;
/*    */       }
/* 96 */       Game.ideologiesManager.changeGovernmentType(i, j, bool, true);
/* 97 */     } catch (Exception exception) {
/* 98 */       CFG.exceptionStack(exception);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Users\User\Desktop\privateleague\test74_multiplayer_ready_meeting_gold_20260612.jar!\aoc\kingdoms\lukasz\jakowski\Steam\Multi\Civilization\M_ChangeGovernment.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */