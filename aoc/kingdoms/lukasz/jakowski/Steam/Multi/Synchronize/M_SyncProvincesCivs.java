/*    */ package aoc.kingdoms.lukasz.jakowski.Steam.Multi.Synchronize;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_MessageType;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_ReadPacket;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.SteamMultiManager;
/*    */ import java.nio.ByteBuffer;
/*    */ 
/*    */ 
/*    */ public class M_SyncProvincesCivs
/*    */ {
/*    */   public static void serializeData() {
/*    */     try {
/* 15 */       ByteBuffer buffer = ByteBuffer.allocateDirect(M_ReadPacket.BUFFER_SIZE_LARGE);
/* 16 */       buffer.putInt(M_MessageType.SYNC_PROVINCES_CIVS.ordinal());
/*    */       
/* 18 */       for (int i = 0; i < Game.getProvincesSize(); i++) {
/* 19 */         buffer.putInt(Game.getProvince(i).getCivID());
/*    */       }
/*    */       
/* 22 */       buffer.flip();
/* 23 */       SteamMultiManager.sendDataToPlayers_Large(buffer);
/* 24 */     } catch (Exception ex) {
/* 25 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */   
/*    */   public static void readData(ByteBuffer buffer) {
/*    */     try {
/* 31 */       int provinceID = 0;
/*    */       
/* 33 */       while (buffer.remaining() >= 4) {
/* 34 */         int civID = buffer.getInt();
/*    */         
/* 36 */         Game.getProvince(provinceID).setCivID_LoadScenario(civID);
/*    */         
/* 38 */         provinceID++;
/*    */       } 
/* 40 */     } catch (Exception ex) {
/* 41 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\Steam\Multi\Synchronize\M_SyncProvincesCivs.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */