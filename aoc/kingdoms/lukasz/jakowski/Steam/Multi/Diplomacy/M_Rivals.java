/*    */ package aoc.kingdoms.lukasz.jakowski.Steam.Multi.Diplomacy;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_MessageType;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_ReadPacket;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.SteamMultiManager;
/*    */ import java.nio.ByteBuffer;
/*    */ import java.util.ArrayList;
/*    */ import java.util.Collections;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ public class M_Rivals
/*    */ {
/*    */   public static void requestCommand(int fromCivID, int toCivID) {
/*    */     try {
/* 18 */       ByteBuffer buffer = ByteBuffer.allocateDirect(12);
/*    */       
/* 20 */       buffer.putInt(M_MessageType.DIPLOMACY_RIVALS_REQUEST.ordinal());
/*    */       
/* 22 */       buffer.putInt(fromCivID);
/* 23 */       buffer.putInt(toCivID);
/*    */       
/* 25 */       buffer.flip();
/*    */       
/* 27 */       SteamMultiManager.sendDataToHost_Command(buffer);
/* 28 */     } catch (Exception ex) {
/* 29 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */   
/*    */   public static void readRequestHost(ByteBuffer buffer) {
/*    */     try {
/* 35 */       int fromCivID = buffer.getInt();
/* 36 */       int toCivID = buffer.getInt();
/*    */       
/* 38 */       (Game.getCiv(fromCivID)).diplomacy.addRival(fromCivID, toCivID);
/* 39 */     } catch (Exception ex) {
/* 40 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */ 
/*    */ 
/*    */   
/* 46 */   public static List<M_DiplomacyData> data = Collections.synchronizedList(new ArrayList<>());
/*    */   
/*    */   public static void serializeCommand_All() {
/*    */     try {
/* 50 */       if (!data.isEmpty()) {
/* 51 */         ByteBuffer buffer = ByteBuffer.allocateDirect(M_ReadPacket.BUFFER_SIZE_COMMANDS_LARGE);
/*    */         
/* 53 */         buffer.putInt(M_MessageType.DIPLOMACY_RIVALS_COMMANDS.ordinal());
/*    */         
/* 55 */         int entrySize = 12;
/* 56 */         for (int i = data.size() - 1; i >= 0; i--) {
/* 57 */           if (buffer.remaining() < entrySize) {
/* 58 */             buffer.flip();
/*    */             
/* 60 */             SteamMultiManager.sendDataToPlayers_CommandsLarge(buffer);
/*    */             
/* 62 */             buffer.clear();
/* 63 */             buffer.putInt(M_MessageType.DIPLOMACY_RIVALS_COMMANDS.ordinal());
/*    */           } 
/* 65 */           buffer.putInt(((M_DiplomacyData)data.get(i)).fromCivID);
/* 66 */           buffer.putInt(((M_DiplomacyData)data.get(i)).toCivID);
/* 67 */           buffer.putInt(((M_DiplomacyData)data.get(i)).turnID);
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
/* 85 */       while (buffer.remaining() >= 12) {
/* 86 */         int fromCivID = buffer.getInt();
/* 87 */         int toCivID = buffer.getInt();
/* 88 */         int turnID = buffer.getInt();
/*    */ 
/*    */         
/* 91 */         (Game.getCiv(fromCivID)).diplomacy.addRival(fromCivID, toCivID, turnID, true);
/*    */       } 
/* 93 */     } catch (Exception ex) {
/* 94 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\Steam\Multi\Diplomacy\M_Rivals.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */