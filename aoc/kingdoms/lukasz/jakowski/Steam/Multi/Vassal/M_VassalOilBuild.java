/*    */ package aoc.kingdoms.lukasz.jakowski.Steam.Multi.Vassal;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_MessageType;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.SteamMultiManager;
/*    */ import aoc.kingdoms.lukasz.league.oil.LeagueOilManager;
/*    */ import java.nio.ByteBuffer;
/*    */ 
/*    */ public class M_VassalOilBuild {
/*    */   public static void requestCommand(int paramInt1, int paramInt2) {
/*    */     try {
/* 12 */       ByteBuffer byteBuffer = ByteBuffer.allocateDirect(12);
/* 13 */       byteBuffer.putInt(M_MessageType.LEAGUE_VASSAL_OIL_BUILD_REQUEST.ordinal());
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
/* 27 */       LeagueOilManager.buildOilBuildingForVassalHost(i, j);
/* 28 */     } catch (Exception exception) {
/* 29 */       CFG.exceptionStack(exception);
/*    */     } 
/*    */   }
/*    */   
/*    */   public static void serializeCommand(int paramInt1, int paramInt2, int paramInt3, int paramInt4, int paramInt5, float paramFloat1, float paramFloat2) {
/*    */     try {
/* 35 */       ByteBuffer byteBuffer = ByteBuffer.allocateDirect(32);
/* 36 */       byteBuffer.putInt(M_MessageType.LEAGUE_VASSAL_OIL_BUILD_COMMAND.ordinal());
/* 37 */       byteBuffer.putInt(paramInt1);
/* 38 */       byteBuffer.putInt(paramInt2);
/* 39 */       byteBuffer.putInt(paramInt3);
/* 40 */       byteBuffer.putInt(paramInt4);
/* 41 */       byteBuffer.putInt(paramInt5);
/* 42 */       byteBuffer.putFloat(paramFloat1);
/* 43 */       byteBuffer.putFloat(paramFloat2);
/* 44 */       byteBuffer.flip();
/* 45 */       SteamMultiManager.sendDataToPlayers_Command(byteBuffer);
/* 46 */     } catch (Exception exception) {
/* 47 */       CFG.exceptionStack(exception);
/*    */     } 
/*    */   }
/*    */   
/*    */   public static void readCommand(ByteBuffer paramByteBuffer) {
/*    */     try {
/* 53 */       int i = paramByteBuffer.getInt();
/* 54 */       int j = paramByteBuffer.getInt();
/* 55 */       int k = paramByteBuffer.getInt();
/* 56 */       int m = paramByteBuffer.getInt();
/* 57 */       int n = paramByteBuffer.getInt();
/* 58 */       float f1 = paramByteBuffer.getFloat();
/* 59 */       float f2 = paramByteBuffer.getFloat();
/* 60 */       LeagueOilManager.applyOilBuildingForVassalCommand(i, j, k, m, n, f1, f2);
/* 61 */     } catch (Exception exception) {
/* 62 */       CFG.exceptionStack(exception);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Users\User\Desktop\privateleague\test74_multiplayer_ready_meeting_gold_20260612.jar!\aoc\kingdoms\lukasz\jakowski\Steam\Multi\Vassal\M_VassalOilBuild.class
 * Java compiler version: 26 (70.0)
 * JD-Core Version:       1.1.3
 */