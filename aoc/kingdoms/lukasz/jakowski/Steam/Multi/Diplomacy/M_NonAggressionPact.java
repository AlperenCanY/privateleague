/*    */ package aoc.kingdoms.lukasz.jakowski.Steam.Multi.Diplomacy;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_MessageType;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_ReadPacket;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.SteamMultiManager;
/*    */ import aoc.kingdoms.lukasz.map.diplomacy.DiplomacyManager;
/*    */ import java.nio.ByteBuffer;
/*    */ import java.util.ArrayList;
/*    */ import java.util.Collections;
/*    */ import java.util.List;
/*    */ 
/*    */ public class M_NonAggressionPact {
/*    */   public static void requestCommand(int paramInt1, int paramInt2) {
/*    */     try {
/* 16 */       ByteBuffer byteBuffer = ByteBuffer.allocateDirect(12);
/*    */       
/* 18 */       byteBuffer.putInt(M_MessageType.DIPLOMACY_NON_AGGRESSION_PACT_REQUEST.ordinal());
/*    */       
/* 20 */       byteBuffer.putInt(paramInt1);
/* 21 */       byteBuffer.putInt(paramInt2);
/*    */       
/* 23 */       byteBuffer.flip();
/*    */       
/* 25 */       SteamMultiManager.sendDataToHost_Command(byteBuffer);
/* 26 */     } catch (Exception exception) {
/* 27 */       CFG.exceptionStack(exception);
/*    */     } 
/*    */   }
/*    */   
/*    */   public static void readRequestHost(ByteBuffer paramByteBuffer) {
/*    */     try {
/* 33 */       int i = paramByteBuffer.getInt();
/* 34 */       int j = paramByteBuffer.getInt();
/*    */       
/* 36 */       DiplomacyManager.offerNonAggressionPact(i, j, false);
/* 37 */     } catch (Exception exception) {
/* 38 */       CFG.exceptionStack(exception);
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/* 43 */   public static List<M_DiplomacyData> data = Collections.synchronizedList(new ArrayList<>());
/*    */   
/*    */   public static void serializeCommand_All() {
/*    */     try {
/* 47 */       if (!data.isEmpty()) {
/* 48 */         ByteBuffer byteBuffer = ByteBuffer.allocateDirect(M_ReadPacket.BUFFER_SIZE_COMMANDS_LARGE);
/*    */         
/* 50 */         byteBuffer.putInt(M_MessageType.DIPLOMACY_NON_AGGRESSION_PACT_COMMANDS.ordinal());
/*    */         
/* 52 */         byte b = 12;
/* 53 */         for (int i = data.size() - 1; i >= 0; i--) {
/* 54 */           if (byteBuffer.remaining() < b) {
/* 55 */             byteBuffer.flip();
/*    */             
/* 57 */             SteamMultiManager.sendDataToPlayers_CommandsLarge(byteBuffer);
/*    */             
/* 59 */             byteBuffer.clear();
/* 60 */             byteBuffer.putInt(M_MessageType.DIPLOMACY_NON_AGGRESSION_PACT_COMMANDS.ordinal());
/*    */           } 
/* 62 */           byteBuffer.putInt(((M_DiplomacyData)data.get(i)).fromCivID);
/* 63 */           byteBuffer.putInt(((M_DiplomacyData)data.get(i)).toCivID);
/* 64 */           byteBuffer.putInt(((M_DiplomacyData)data.get(i)).turnID);
/*    */           
/* 66 */           data.remove(i);
/*    */         } 
/*    */         
/* 69 */         if (byteBuffer.position() > 4) {
/* 70 */           byteBuffer.flip();
/* 71 */           SteamMultiManager.sendDataToPlayers_CommandsLarge(byteBuffer);
/*    */         } 
/*    */       } 
/* 74 */     } catch (Exception exception) {
/* 75 */       CFG.exceptionStack(exception);
/*    */     } 
/*    */   }
/*    */   
/*    */   public static void readCommand(ByteBuffer paramByteBuffer) {
/*    */     try {
/* 81 */       while (paramByteBuffer.remaining() >= 12) {
/* 82 */         int i = paramByteBuffer.getInt();
/* 83 */         int j = paramByteBuffer.getInt();
/* 84 */         int k = paramByteBuffer.getInt();
/*    */         
/* 86 */         DiplomacyManager.addNonAggressionPact(i, j, k, true);
/*    */       } 
/* 88 */     } catch (Exception exception) {
/* 89 */       CFG.exceptionStack(exception);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\Steam\Multi\Diplomacy\M_NonAggressionPact.class
 * Java compiler version: 23 (67.0)
 * JD-Core Version:       1.1.3
 */