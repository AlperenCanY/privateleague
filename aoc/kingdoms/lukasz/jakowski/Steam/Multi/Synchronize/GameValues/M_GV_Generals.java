/*    */ package aoc.kingdoms.lukasz.jakowski.Steam.Multi.Synchronize.GameValues;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_MessageType;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_ReadPacket;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.SteamMultiManager;
/*    */ import java.nio.ByteBuffer;
/*    */ 
/*    */ 
/*    */ public class M_GV_Generals
/*    */ {
/*    */   public static void serializeData() {
/*    */     try {
/* 15 */       ByteBuffer buffer = ByteBuffer.allocateDirect(M_ReadPacket.BUFFER_SIZE);
/*    */       
/* 17 */       buffer.putInt(M_MessageType.SYNC_GV_GENERALS.ordinal());
/*    */       
/* 19 */       buffer.putInt(GameValues.generals.RECRUIT_GENERAL_GOLD_COST);
/* 20 */       buffer.putInt(GameValues.generals.RECRUIT_GENERAL_LEGACY_COST);
/*    */       
/* 22 */       buffer.putInt(GameValues.generals.GENERAL_ATTACK_BASE_VALUE);
/* 23 */       buffer.putInt(GameValues.generals.GENERAL_ATTACK_RANDOM);
/* 24 */       buffer.putInt(GameValues.generals.GENERAL_ATTACK_RANDOM2);
/*    */       
/* 26 */       buffer.putInt(GameValues.generals.GENERAL_DEFENSE_BASE_VALUE);
/* 27 */       buffer.putInt(GameValues.generals.GENERAL_DEFENSE_RANDOM);
/* 28 */       buffer.putInt(GameValues.generals.GENERAL_DEFENSE_RANDOM2);
/*    */       
/* 30 */       buffer.putInt(GameValues.generals.GENERAL_YEARS_OLD_MIN);
/* 31 */       buffer.putInt(GameValues.generals.GENERAL_YEARS_OLD_RANDOM);
/*    */       
/* 33 */       buffer.putInt(GameValues.generals.GENERALS_DEFAULT_POOL_SIZE);
/* 34 */       buffer.putInt(GameValues.generals.GENERALS_REGENERATE_YEARS);
/*    */       
/* 36 */       buffer.flip();
/*    */       
/* 38 */       SteamMultiManager.sendDataToPlayers(buffer);
/* 39 */     } catch (Exception ex) {
/* 40 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */   
/*    */   public static void readData(ByteBuffer buffer) {
/*    */     try {
/* 46 */       GameValues.generals.RECRUIT_GENERAL_GOLD_COST = buffer.getInt();
/* 47 */       GameValues.generals.RECRUIT_GENERAL_LEGACY_COST = buffer.getInt();
/*    */       
/* 49 */       GameValues.generals.GENERAL_ATTACK_BASE_VALUE = buffer.getInt();
/* 50 */       GameValues.generals.GENERAL_ATTACK_RANDOM = buffer.getInt();
/* 51 */       GameValues.generals.GENERAL_ATTACK_RANDOM2 = buffer.getInt();
/*    */       
/* 53 */       GameValues.generals.GENERAL_DEFENSE_BASE_VALUE = buffer.getInt();
/* 54 */       GameValues.generals.GENERAL_DEFENSE_RANDOM = buffer.getInt();
/* 55 */       GameValues.generals.GENERAL_DEFENSE_RANDOM2 = buffer.getInt();
/*    */       
/* 57 */       GameValues.generals.GENERAL_YEARS_OLD_MIN = buffer.getInt();
/* 58 */       GameValues.generals.GENERAL_YEARS_OLD_RANDOM = buffer.getInt();
/*    */       
/* 60 */       GameValues.generals.GENERALS_DEFAULT_POOL_SIZE = buffer.getInt();
/* 61 */       GameValues.generals.GENERALS_REGENERATE_YEARS = buffer.getInt();
/* 62 */     } catch (Exception ex) {
/* 63 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\Steam\Multi\Synchronize\GameValues\M_GV_Generals.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */