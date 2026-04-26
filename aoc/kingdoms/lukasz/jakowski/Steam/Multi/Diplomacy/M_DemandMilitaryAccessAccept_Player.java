/*    */ package aoc.kingdoms.lukasz.jakowski.Steam.Multi.Diplomacy;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_MessageType;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.SteamMultiManager;
/*    */ import aoc.kingdoms.lukasz.map.diplomacy.DiplomacyManager;
/*    */ import java.nio.ByteBuffer;
/*    */ 
/*    */ public class M_DemandMilitaryAccessAccept_Player {
/*    */   public static void serializeCommand(int paramInt1, int paramInt2) {
/*    */     try {
/* 12 */       ByteBuffer byteBuffer = ByteBuffer.allocateDirect(12);
/*    */       
/* 14 */       byteBuffer.putInt(M_MessageType.DIPLOMACY_DEMAND_MILITARY_ACCESS_ACCEPT_PLAYER.ordinal());
/*    */       
/* 16 */       byteBuffer.putInt(paramInt1);
/* 17 */       byteBuffer.putInt(paramInt2);
/*    */       
/* 19 */       byteBuffer.flip();
/*    */       
/* 21 */       SteamMultiManager.sendDataToPlayers_Command(byteBuffer);
/* 22 */     } catch (Exception exception) {
/* 23 */       CFG.exceptionStack(exception);
/*    */     } 
/*    */   }
/*    */   
/*    */   public static void readCommand(ByteBuffer paramByteBuffer) {
/*    */     try {
/* 29 */       int i = paramByteBuffer.getInt();
/* 30 */       int j = paramByteBuffer.getInt();
/*    */       
/* 32 */       DiplomacyManager.acceptDemandMilitaryAccess(i, j, true);
/* 33 */     } catch (Exception exception) {
/* 34 */       CFG.exceptionStack(exception);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\Steam\Multi\Diplomacy\M_DemandMilitaryAccessAccept_Player.class
 * Java compiler version: 23 (67.0)
 * JD-Core Version:       1.1.3
 */