/*    */ package aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization.Vassals;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_MessageType;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.SteamMultiManager;
/*    */ import aoc.kingdoms.lukasz.league.puppet.LeagueVassalManager;
/*    */ import java.nio.ByteBuffer;
/*    */ 
/*    */ public class M_Vassal_Annex {
/*    */   public static void requestCommand(int paramInt1, int paramInt2) {
/*    */     try {
/* 12 */       ByteBuffer byteBuffer = ByteBuffer.allocateDirect(12);
/* 13 */       byteBuffer.putInt(M_MessageType.VASSAL_ANNEX_REQUEST.ordinal());
/* 14 */       byteBuffer.putInt(paramInt1);
/* 15 */       byteBuffer.putInt(paramInt2);
/* 16 */       byteBuffer.flip();
/* 17 */       SteamMultiManager.sendDataToHost_Command(byteBuffer);
/* 18 */     } catch (Exception exception) {
/* 19 */       CFG.exceptionStack(exception);
/*    */     } 
/*    */   }
/*    */   
/*    */   public static void readRequestHost(ByteBuffer paramByteBuffer) {
/*    */     try {
/* 25 */       int i = paramByteBuffer.getInt();
/* 26 */       int j = paramByteBuffer.getInt();
/* 27 */       applyAnnex(i, j, false);
/* 28 */     } catch (Exception exception) {
/* 29 */       CFG.exceptionStack(exception);
/*    */     } 
/*    */   }
/*    */   
/*    */   public static void serializeCommand(int paramInt1, int paramInt2) {
/*    */     try {
/* 35 */       ByteBuffer byteBuffer = ByteBuffer.allocateDirect(12);
/* 36 */       byteBuffer.putInt(M_MessageType.VASSAL_ANNEX_COMMAND.ordinal());
/* 37 */       byteBuffer.putInt(paramInt1);
/* 38 */       byteBuffer.putInt(paramInt2);
/* 39 */       byteBuffer.flip();
/* 40 */       SteamMultiManager.sendDataToPlayers_Command(byteBuffer);
/* 41 */     } catch (Exception exception) {
/* 42 */       CFG.exceptionStack(exception);
/*    */     } 
/*    */   }
/*    */   
/*    */   public static void readCommand(ByteBuffer paramByteBuffer) {
/*    */     try {
/* 48 */       int i = paramByteBuffer.getInt();
/* 49 */       int j = paramByteBuffer.getInt();
/* 50 */       LeagueVassalManager.annexVassalLocal(i, j);
/* 51 */     } catch (Exception exception) {
/* 52 */       CFG.exceptionStack(exception);
/*    */     } 
/*    */   }
/*    */   
/*    */   public static boolean applyAnnex(int paramInt1, int paramInt2, boolean paramBoolean) {
/*    */     try {
/* 58 */       if (!paramBoolean) {
/* 59 */         if (SteamMultiManager.isHost()) {
/* 60 */           serializeCommand(paramInt1, paramInt2);
/*    */         } else {
/* 62 */           requestCommand(paramInt1, paramInt2);
/* 63 */           return true;
/*    */         } 
/*    */       }
/* 66 */       return LeagueVassalManager.annexVassalLocal(paramInt1, paramInt2);
/* 67 */     } catch (Exception exception) {
/* 68 */       CFG.exceptionStack(exception);
/* 69 */       return false;
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Users\PC\Downloads\Test16.jar!\aoc\kingdoms\lukasz\jakowski\Steam\Multi\Civilization\Vassals\M_Vassal_Annex.class
 * Java compiler version: 26 (70.0)
 * JD-Core Version:       1.1.3
 */