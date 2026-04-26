/*    */ package aoc.kingdoms.lukasz.jakowski.Steam.Multi.Rebels;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_MessageType;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_ReadPacket;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.SteamMultiManager;
/*    */ import java.nio.ByteBuffer;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ public class M_RebelsStart
/*    */ {
/*    */   public static void serializeCommand(int civID, List<Integer> spawnProvinces) {
/*    */     try {
/* 17 */       ByteBuffer buffer = ByteBuffer.allocateDirect(M_ReadPacket.BUFFER_SIZE_MEDIUM);
/*    */       
/* 19 */       buffer.putInt(M_MessageType.REBELS_START.ordinal());
/*    */       
/* 21 */       buffer.putInt(civID);
/*    */       
/* 23 */       buffer.putInt(spawnProvinces.size());
/* 24 */       for (int i = 0; i < spawnProvinces.size(); i++) {
/* 25 */         buffer.putInt(((Integer)spawnProvinces.get(i)).intValue());
/*    */       }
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
/* 38 */       int civID = buffer.getInt();
/*    */       
/* 40 */       List<Integer> spawnProvinces = new ArrayList<>();
/*    */       
/* 42 */       int neighProvincesSize = buffer.getInt();
/* 43 */       for (int i = 0; i < neighProvincesSize; i++) {
/* 44 */         spawnProvinces.add(Integer.valueOf(buffer.getInt()));
/*    */       }
/*    */       
/* 47 */       Game.revolutionManager.spawnRevolution_Start(civID, spawnProvinces, true);
/* 48 */     } catch (Exception ex) {
/* 49 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\Steam\Multi\Rebels\M_RebelsStart.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */