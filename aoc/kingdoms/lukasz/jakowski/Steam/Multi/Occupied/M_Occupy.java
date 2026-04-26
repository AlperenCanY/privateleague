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
/*    */ public class M_Occupy
/*    */ {
/*    */   public static void serializeCommand(int provinceID, int byCivID, List<Integer> neighProvinces) {
/*    */     try {
/* 17 */       ByteBuffer buffer = ByteBuffer.allocateDirect(M_ReadPacket.BUFFER_SIZE_MEDIUM);
/*    */       
/* 19 */       buffer.putInt(M_MessageType.PROVINCE_OCCUPIED_COMMAND.ordinal());
/*    */       
/* 21 */       buffer.putInt(provinceID);
/* 22 */       buffer.putInt(byCivID);
/*    */       
/* 24 */       buffer.putInt(neighProvinces.size());
/* 25 */       for (int i = 0; i < neighProvinces.size(); i++) {
/* 26 */         buffer.putInt(((Integer)neighProvinces.get(i)).intValue());
/*    */       }
/*    */       
/* 29 */       buffer.flip();
/*    */       
/* 31 */       SteamMultiManager.sendDataToPlayers_Command(buffer);
/* 32 */     } catch (Exception ex) {
/* 33 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */   
/*    */   public static void readCommand(ByteBuffer buffer) {
/*    */     try {
/* 39 */       int provinceID = buffer.getInt();
/* 40 */       int byCivID = buffer.getInt();
/*    */       
/* 42 */       List<Integer> neighProvinces = new ArrayList<>();
/*    */       
/* 44 */       int neighProvincesSize = buffer.getInt();
/* 45 */       for (int i = 0; i < neighProvincesSize; i++) {
/* 46 */         neighProvinces.add(Integer.valueOf(buffer.getInt()));
/*    */       }
/*    */       
/* 49 */       Game.getProvince(provinceID).occupyProvince_Multi(byCivID, neighProvinces);
/* 50 */     } catch (Exception ex) {
/* 51 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\Steam\Multi\Occupied\M_Occupy.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */