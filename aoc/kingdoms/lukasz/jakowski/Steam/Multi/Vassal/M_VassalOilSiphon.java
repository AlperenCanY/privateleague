/*    */ package aoc.kingdoms.lukasz.jakowski.Steam.Multi.Vassal;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_MessageType;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.SteamMultiManager;
/*    */ import aoc.kingdoms.lukasz.league.oil.LeagueOilManager;
/*    */ import java.nio.ByteBuffer;
/*    */ 
/*    */ public class M_VassalOilSiphon {
/*    */   public static void requestCommand(int paramInt1, int paramInt2) {
/*    */     try {
/* 12 */       ByteBuffer byteBuffer = ByteBuffer.allocateDirect(12);
/* 13 */       byteBuffer.putInt(M_MessageType.LEAGUE_VASSAL_OIL_SIPHON_REQUEST.ordinal());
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
/* 27 */       boolean bool = LeagueOilManager.toggleOilSiphon(i, j);
/* 28 */       serializeCommand(i, j, bool);
/* 29 */     } catch (Exception exception) {
/* 30 */       CFG.exceptionStack(exception);
/*    */     } 
/*    */   }
/*    */   
/*    */   public static void serializeCommand(int paramInt1, int paramInt2, boolean paramBoolean) {
/*    */     try {
/* 36 */       ByteBuffer byteBuffer = ByteBuffer.allocateDirect(16);
/* 37 */       byteBuffer.putInt(M_MessageType.LEAGUE_VASSAL_OIL_SIPHON_COMMAND.ordinal());
/* 38 */       byteBuffer.putInt(paramInt1);
/* 39 */       byteBuffer.putInt(paramInt2);
/* 40 */       byteBuffer.putInt(paramBoolean ? 1 : 0);
/* 41 */       byteBuffer.flip();
/* 42 */       SteamMultiManager.sendDataToPlayers_Command(byteBuffer);
/* 43 */     } catch (Exception exception) {
/* 44 */       CFG.exceptionStack(exception);
/*    */     } 
/*    */   }
/*    */   
/*    */   public static void readCommand(ByteBuffer paramByteBuffer) {
/*    */     try {
/* 50 */       int i = paramByteBuffer.getInt();
/* 51 */       int j = paramByteBuffer.getInt();
/* 52 */       boolean bool = (paramByteBuffer.getInt() == 1) ? true : false;
/* 53 */       LeagueOilManager.setOilSiphonActive(i, j, bool);
/* 54 */     } catch (Exception exception) {
/* 55 */       CFG.exceptionStack(exception);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Users\User\Desktop\privateleague\test74_multiplayer_ready_meeting_gold_20260612.jar!\aoc\kingdoms\lukasz\jakowski\Steam\Multi\Vassal\M_VassalOilSiphon.class
 * Java compiler version: 26 (70.0)
 * JD-Core Version:       1.1.3
 */