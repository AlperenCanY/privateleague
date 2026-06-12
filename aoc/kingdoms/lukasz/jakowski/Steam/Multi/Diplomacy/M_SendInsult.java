/*    */ package aoc.kingdoms.lukasz.jakowski.Steam.Multi.Diplomacy;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_MessageType;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_ReadPacket;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.SteamMultiManager;
/*    */ import aoc.kingdoms.lukasz.map.diplomacy.DiplomacyManager;
/*    */ import aoc.kingdoms.lukasz.menusInGame.Diplomacy.InGame_SendSpy;
/*    */ import java.nio.ByteBuffer;
/*    */ import java.util.ArrayList;
/*    */ import java.util.Collections;
/*    */ import java.util.List;
/*    */ 
/*    */ public class M_SendInsult {
/* 15 */   public static List<M_DiplomacyData2> data = Collections.synchronizedList(new ArrayList<>());
/*    */   
/*    */   public static void requestCommand(int paramInt1, int paramInt2) {
/*    */     try {
/* 19 */       ByteBuffer byteBuffer = ByteBuffer.allocateDirect(12);
/* 20 */       byteBuffer.putInt(M_MessageType.DIPLOMACY_SEND_INSULT_REQUEST.ordinal());
/* 21 */       byteBuffer.putInt(paramInt1);
/* 22 */       byteBuffer.putInt(paramInt2);
/* 23 */       byteBuffer.flip();
/* 24 */       SteamMultiManager.sendDataToHost_Command(byteBuffer);
/* 25 */     } catch (Exception exception) {
/* 26 */       CFG.exceptionStack(exception);
/*    */     } 
/*    */   }
/*    */   
/*    */   public static void readRequestHost(ByteBuffer paramByteBuffer) {
/*    */     try {
/* 32 */       int i = paramByteBuffer.getInt();
/* 33 */       if (InGame_SendSpy.isSpyActionRequestMagic(i)) {
/* 34 */         InGame_SendSpy.readSpyActionRequestHost(paramByteBuffer);
/*    */         return;
/*    */       } 
/* 37 */       if (InGame_SendSpy.isSpyBodyguardRequestMagic(i)) {
/* 38 */         InGame_SendSpy.readBodyguardPurchaseRequestHost(paramByteBuffer);
/*    */         return;
/*    */       } 
/* 41 */       if (InGame_SendSpy.isSpyAgencyRequestMagic(i)) {
/* 42 */         InGame_SendSpy.readAgencyPurchaseRequestHost(paramByteBuffer);
/*    */         return;
/*    */       } 
/* 45 */       int j = paramByteBuffer.getInt();
/* 46 */       DiplomacyManager.sendInsult(i, j, false);
/* 47 */     } catch (Exception exception) {
/* 48 */       CFG.exceptionStack(exception);
/*    */     } 
/*    */   }
/*    */   
/*    */   public static void serializeCommand_All() {
/*    */     try {
/* 54 */       if (!data.isEmpty()) {
/* 55 */         ByteBuffer byteBuffer = ByteBuffer.allocateDirect(M_ReadPacket.BUFFER_SIZE_COMMANDS_LARGE);
/* 56 */         byteBuffer.putInt(M_MessageType.DIPLOMACY_SEND_INSULT_COMMANDS.ordinal());
/* 57 */         byte b = 8;
/* 58 */         for (int i = data.size() - 1; i >= 0; i--) {
/* 59 */           if (byteBuffer.remaining() < b) {
/* 60 */             byteBuffer.flip();
/* 61 */             SteamMultiManager.sendDataToPlayers_CommandsLarge(byteBuffer);
/* 62 */             byteBuffer.clear();
/* 63 */             byteBuffer.putInt(M_MessageType.DIPLOMACY_SEND_INSULT_COMMANDS.ordinal());
/*    */           } 
/* 65 */           byteBuffer.putInt(((M_DiplomacyData2)data.get(i)).fromCivID);
/* 66 */           byteBuffer.putInt(((M_DiplomacyData2)data.get(i)).toCivID);
/* 67 */           data.remove(i);
/*    */         } 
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
/* 81 */       while (paramByteBuffer.remaining() >= 8) {
/* 82 */         int i = paramByteBuffer.getInt();
/* 83 */         int j = paramByteBuffer.getInt();
/* 84 */         if (InGame_SendSpy.isSpyNotificationCommandMagic(i)) {
/* 85 */           InGame_SendSpy.readSpyNotificationCommand(j);
/*    */           continue;
/*    */         } 
/* 88 */         if (InGame_SendSpy.isSpyAgencyReportCommandMagic(i) && paramByteBuffer.remaining() >= 20) {
/* 89 */           InGame_SendSpy.readAgencyReportCommand(paramByteBuffer, j);
/*    */           continue;
/*    */         } 
/* 92 */         DiplomacyManager.sendInsult(i, j, true);
/*    */       } 
/* 94 */     } catch (Exception exception) {
/* 95 */       CFG.exceptionStack(exception);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Users\User\Desktop\privateleague\test74_multiplayer_ready_meeting_gold_20260612.jar!\aoc\kingdoms\lukasz\jakowski\Steam\Multi\Diplomacy\M_SendInsult.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */