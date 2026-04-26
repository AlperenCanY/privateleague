/*    */ package aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_MessageType;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_ReadPacket;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.SteamMultiManager;
/*    */ import aoc.kingdoms.lukasz.map.LawsManager;
/*    */ import java.nio.ByteBuffer;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class M_Laws
/*    */ {
/*    */   public static void requestCommand(int civID, int lawID, int lawID2) {
/*    */     try {
/* 16 */       ByteBuffer buffer = ByteBuffer.allocateDirect(16);
/*    */       
/* 18 */       buffer.putInt(M_MessageType.CIV_LAW_REQUEST.ordinal());
/*    */       
/* 20 */       buffer.putInt(civID);
/* 21 */       buffer.putInt(lawID);
/* 22 */       buffer.putInt(lawID2);
/*    */       
/* 24 */       buffer.flip();
/*    */       
/* 26 */       SteamMultiManager.sendDataToHost_Command(buffer);
/* 27 */     } catch (Exception ex) {
/* 28 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */   
/*    */   public static void readRequestHost(ByteBuffer buffer) {
/*    */     try {
/* 34 */       int civID = buffer.getInt();
/* 35 */       int lawID = buffer.getInt();
/* 36 */       int lawID2 = buffer.getInt();
/*    */       
/* 38 */       LawsManager.adoptReform(civID, lawID, lawID2, false);
/* 39 */     } catch (Exception ex) {
/* 40 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public static void serializeCommand(int civID, int lawID, int lawID2) {
/*    */     try {
/* 48 */       ByteBuffer buffer = ByteBuffer.allocateDirect(M_ReadPacket.BUFFER_SIZE);
/*    */       
/* 50 */       buffer.putInt(M_MessageType.CIV_LAW_COMMAND.ordinal());
/*    */       
/* 52 */       buffer.putInt(civID);
/* 53 */       buffer.putInt(lawID);
/* 54 */       buffer.putInt(lawID2);
/*    */       
/* 56 */       buffer.flip();
/*    */       
/* 58 */       SteamMultiManager.sendDataToPlayers_Command(buffer);
/* 59 */     } catch (Exception ex) {
/* 60 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */   
/*    */   public static void readCommand(ByteBuffer buffer) {
/*    */     try {
/* 66 */       int civID = buffer.getInt();
/* 67 */       int lawID = buffer.getInt();
/* 68 */       int lawID2 = buffer.getInt();
/*    */       
/* 70 */       LawsManager.adoptReform(civID, lawID, lawID2, true);
/* 71 */     } catch (Exception ex) {
/* 72 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\Steam\Multi\Civilization\M_Laws.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */