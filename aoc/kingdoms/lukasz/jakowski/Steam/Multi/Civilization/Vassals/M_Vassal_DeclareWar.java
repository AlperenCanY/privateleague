/*    */ package aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization.Vassals;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_Helper;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_MessageType;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_ReadPacket;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.SteamMultiManager;
/*    */ import java.nio.ByteBuffer;
/*    */ 
/*    */ 
/*    */ public class M_Vassal_DeclareWar
/*    */ {
/*    */   public static void serializeCommand(int vassalCivID, boolean canDeclareWar, int civID) {
/*    */     try {
/* 16 */       ByteBuffer buffer = ByteBuffer.allocateDirect(M_ReadPacket.BUFFER_SIZE);
/*    */       
/* 18 */       buffer.putInt(M_MessageType.VASSAL_DECLARE_WAR_COMMAND.ordinal());
/*    */       
/* 20 */       buffer.putInt(vassalCivID);
/* 21 */       M_Helper.putBoolean(buffer, canDeclareWar);
/* 22 */       buffer.putInt(civID);
/*    */       
/* 24 */       buffer.flip();
/*    */       
/* 26 */       SteamMultiManager.sendDataToPlayers_Command(buffer);
/* 27 */     } catch (Exception ex) {
/* 28 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */   
/*    */   public static void readCommand(ByteBuffer buffer) {
/*    */     try {
/* 34 */       int vassalCivID = buffer.getInt();
/* 35 */       boolean canDeclareWar = M_Helper.readBoolean(buffer);
/* 36 */       int civID = buffer.getInt();
/*    */       
/* 38 */       (Game.getCiv(civID)).diplomacy.setVassal_CanDeclareWar(vassalCivID, canDeclareWar, civID, true);
/* 39 */     } catch (Exception ex) {
/* 40 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\Steam\Multi\Civilization\Vassals\M_Vassal_DeclareWar.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */