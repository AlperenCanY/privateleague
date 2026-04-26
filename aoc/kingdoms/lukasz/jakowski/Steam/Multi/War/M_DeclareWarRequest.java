/*    */ package aoc.kingdoms.lukasz.jakowski.Steam.Multi.War;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_MessageType;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_ReadPacket;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.SteamMultiManager;
/*    */ import aoc.kingdoms.lukasz.map.diplomacy.DiplomacyManager;
/*    */ import java.nio.ByteBuffer;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class M_DeclareWarRequest
/*    */ {
/*    */   public static class M_DeclareWarRequestData
/*    */   {
/*    */     public int nAggressor;
/*    */     public int nDefender;
/* 20 */     public List<Integer> aggressors = new ArrayList<>();
/*    */ 
/*    */     
/*    */     public M_DeclareWarRequestData() {}
/*    */ 
/*    */     
/*    */     public M_DeclareWarRequestData(int nAggressor, int nDefender, List<Integer> aggressors) {
/* 27 */       this.nAggressor = nAggressor;
/* 28 */       this.nDefender = nDefender;
/*    */       
/* 30 */       this.aggressors = aggressors;
/*    */     }
/*    */   }
/*    */   
/*    */   public static void serializeDeclareWarRequest(M_DeclareWarRequestData warData) {
/*    */     try {
/* 36 */       ByteBuffer buffer = ByteBuffer.allocateDirect(M_ReadPacket.BUFFER_SIZE);
/*    */       
/* 38 */       buffer.putInt(M_MessageType.DIPLOMACY_DECLARE_WAR_REQUEST.ordinal());
/*    */       
/* 40 */       buffer.putInt(warData.nAggressor);
/* 41 */       buffer.putInt(warData.nDefender);
/*    */       
/* 43 */       buffer.putInt(warData.aggressors.size());
/* 44 */       for (int i = 0; i < warData.aggressors.size(); i++) {
/* 45 */         buffer.putInt(((Integer)warData.aggressors.get(i)).intValue());
/*    */       }
/*    */       
/* 48 */       buffer.flip();
/* 49 */       SteamMultiManager.sendDataToHost_Command(buffer);
/* 50 */     } catch (Exception ex) {
/* 51 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public static void readDeclareWarRequestData(ByteBuffer buffer) {
/*    */     try {
/* 58 */       M_DeclareWarRequestData warData = new M_DeclareWarRequestData();
/*    */       
/* 60 */       warData.nAggressor = buffer.getInt();
/* 61 */       warData.nDefender = buffer.getInt();
/*    */       
/* 63 */       int tSize = buffer.getInt();
/* 64 */       for (int i = 0; i < tSize; i++) {
/* 65 */         warData.aggressors.add(Integer.valueOf(buffer.getInt()));
/*    */       }
/*    */       
/* 68 */       DiplomacyManager.declareWar(warData.nAggressor, warData.nDefender, false, warData.aggressors);
/* 69 */     } catch (Exception e) {
/* 70 */       CFG.exceptionStack(e);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\Steam\Multi\War\M_DeclareWarRequest.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */