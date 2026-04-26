/*    */ package aoc.kingdoms.lukasz.jakowski.Steam.Multi.Occupied;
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
/*    */ public class M_OccupyRetake
/*    */ {
/*    */   public static void serializeCommand(int provinceID, List<Integer> neighProvinces) {
/*    */     try {
/* 17 */       ByteBuffer buffer = ByteBuffer.allocateDirect(M_ReadPacket.BUFFER_SIZE_MEDIUM);
/*    */       
/* 19 */       buffer.putInt(M_MessageType.PROVINCE_OCCUPIED_RETAKE_COMMAND.ordinal());
/*    */       
/* 21 */       buffer.putInt(provinceID);
/*    */       
/* 23 */       buffer.putInt(neighProvinces.size());
/* 24 */       for (int i = 0; i < neighProvinces.size(); i++) {
/* 25 */         buffer.putInt(((Integer)neighProvinces.get(i)).intValue());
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
/* 38 */       int provinceID = buffer.getInt();
/*    */       
/* 40 */       List<Integer> neighProvinces = new ArrayList<>();
/*    */       
/* 42 */       int neighProvincesSize = buffer.getInt();
/* 43 */       for (int i = 0; i < neighProvincesSize; i++) {
/* 44 */         neighProvinces.add(Integer.valueOf(buffer.getInt()));
/*    */       }
/*    */       
/* 47 */       Game.getProvince(provinceID).retakeOccupiedProvince_Multi(neighProvinces);
/* 48 */     } catch (Exception ex) {
/* 49 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\Steam\Multi\Occupied\M_OccupyRetake.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */