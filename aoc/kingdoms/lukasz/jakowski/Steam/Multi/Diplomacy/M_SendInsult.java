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
/*    */ 
/*    */ 
/*    */ public class M_SendInsult
/*    */ {
/*    */   public static void requestCommand(int fromCivID, int toCivID) {
/*    */     try {
/* 19 */       ByteBuffer buffer = ByteBuffer.allocateDirect(12);
/*    */       
/* 21 */       buffer.putInt(M_MessageType.DIPLOMACY_SEND_INSULT_REQUEST.ordinal());
/*    */       
/* 23 */       buffer.putInt(fromCivID);
/* 24 */       buffer.putInt(toCivID);
/*    */       
/* 26 */       buffer.flip();
/*    */       
/* 28 */       SteamMultiManager.sendDataToHost_Command(buffer);
/* 29 */     } catch (Exception ex) {
/* 30 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */   
/*    */   public static void readRequestHost(ByteBuffer buffer) {
/*    */     try {
/* 36 */       int fromCivID = buffer.getInt();
/* 37 */       int toCivID = buffer.getInt();
/*    */       
/* 39 */       DiplomacyManager.sendInsult(fromCivID, toCivID, false);
/* 40 */     } catch (Exception ex) {
/* 41 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */ 
/*    */ 
/*    */   
/* 47 */   public static List<M_DiplomacyData2> data = Collections.synchronizedList(new ArrayList<>());
/*    */   
/*    */   public static void serializeCommand_All() {
/*    */     try {
/* 51 */       if (!data.isEmpty()) {
/* 52 */         ByteBuffer buffer = ByteBuffer.allocateDirect(M_ReadPacket.BUFFER_SIZE_COMMANDS_LARGE);
/*    */         
/* 54 */         buffer.putInt(M_MessageType.DIPLOMACY_SEND_INSULT_COMMANDS.ordinal());
/*    */         
/* 56 */         int entrySize = 8;
/* 57 */         for (int i = data.size() - 1; i >= 0; i--) {
/* 58 */           if (buffer.remaining() < entrySize) {
/* 59 */             buffer.flip();
/*    */             
/* 61 */             SteamMultiManager.sendDataToPlayers_CommandsLarge(buffer);
/*    */             
/* 63 */             buffer.clear();
/* 64 */             buffer.putInt(M_MessageType.DIPLOMACY_SEND_INSULT_COMMANDS.ordinal());
/*    */           } 
/* 66 */           buffer.putInt(((M_DiplomacyData2)data.get(i)).fromCivID);
/* 67 */           buffer.putInt(((M_DiplomacyData2)data.get(i)).toCivID);
/*    */           
/* 69 */           data.remove(i);
/*    */         } 
/*    */ 
/*    */         
/* 73 */         if (buffer.position() > 4) {
/* 74 */           buffer.flip();
/* 75 */           SteamMultiManager.sendDataToPlayers_CommandsLarge(buffer);
/*    */         } 
/*    */       } 
/* 78 */     } catch (Exception ex) {
/* 79 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */   
/*    */   public static void readCommand(ByteBuffer buffer) {
/*    */     try {
/* 85 */       while (buffer.remaining() >= 8) {
/* 86 */         int fromCivID = buffer.getInt();
/* 87 */         int toCivID = buffer.getInt();
/*    */         
/* 89 */         DiplomacyManager.sendInsult(fromCivID, toCivID, true);
/*    */       } 
/* 91 */     } catch (Exception ex) {
/* 92 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\Steam\Multi\Diplomacy\M_SendInsult.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */