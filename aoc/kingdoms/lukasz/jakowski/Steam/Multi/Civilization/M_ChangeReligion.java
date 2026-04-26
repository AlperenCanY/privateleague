/*    */ package aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_MessageType;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.SteamMultiManager;
/*    */ import java.nio.ByteBuffer;
/*    */ 
/*    */ public class M_ChangeReligion {
/*    */   public static void requestCommand(int paramInt1, int paramInt2) {
/*    */     try {
/* 13 */       ByteBuffer byteBuffer = ByteBuffer.allocateDirect(12);
/* 14 */       byteBuffer.putInt(M_MessageType.CHANGE_RELIGION_REQUEST.ordinal());
/* 15 */       byteBuffer.putInt(paramInt1);
/* 16 */       byteBuffer.putInt(paramInt2);
/* 17 */       byteBuffer.flip();
/* 18 */       SteamMultiManager.sendDataToHost_Command(byteBuffer);
/* 19 */     } catch (Exception exception) {
/* 20 */       CFG.exceptionStack(exception);
/*    */     } 
/*    */   }
/*    */   
/*    */   public static void readRequestHost(ByteBuffer paramByteBuffer) {
/*    */     try {
/* 26 */       int i = paramByteBuffer.getInt();
/* 27 */       int j = paramByteBuffer.getInt();
/* 28 */       changeReligion(i, j, false);
/* 29 */     } catch (Exception exception) {
/* 30 */       CFG.exceptionStack(exception);
/*    */     } 
/*    */   }
/*    */   
/*    */   public static void serializeCommand(int paramInt1, int paramInt2) {
/*    */     try {
/* 36 */       ByteBuffer byteBuffer = ByteBuffer.allocateDirect(12);
/* 37 */       byteBuffer.putInt(M_MessageType.CHANGE_RELIGION_COMMAND.ordinal());
/* 38 */       byteBuffer.putInt(paramInt1);
/* 39 */       byteBuffer.putInt(paramInt2);
/* 40 */       byteBuffer.flip();
/* 41 */       SteamMultiManager.sendDataToPlayers_Command(byteBuffer);
/* 42 */     } catch (Exception exception) {
/* 43 */       CFG.exceptionStack(exception);
/*    */     } 
/*    */   }
/*    */   
/*    */   public static void readCommand(ByteBuffer paramByteBuffer) {
/*    */     try {
/* 49 */       int i = paramByteBuffer.getInt();
/* 50 */       int j = paramByteBuffer.getInt();
/* 51 */       changeReligion(i, j, true);
/* 52 */     } catch (Exception exception) {
/* 53 */       CFG.exceptionStack(exception);
/*    */     } 
/*    */   }
/*    */   
/*    */   public static boolean changeReligion(int paramInt1, int paramInt2, boolean paramBoolean) {
/*    */     try {
/* 59 */       if (paramInt1 <= 0 || paramInt2 < 0) {
/* 60 */         return false;
/*    */       }
/* 62 */       if (Game.getCiv(paramInt1).getReligionID() == paramInt2) {
/* 63 */         return true;
/*    */       }
/* 65 */       if (!paramBoolean) {
/* 66 */         if ((Game.getCiv(paramInt1)).fGold < GameValues.religion.CHANGE_RELIGION_COST) {
/* 67 */           return false;
/*    */         }
/* 69 */         if ((Game.getCiv(paramInt1)).fLegacy < GameValues.religion.CHANGE_RELIGION_COST_LEGACY) {
/* 70 */           return false;
/*    */         }
/* 72 */         if (SteamMultiManager.isHost()) {
/* 73 */           serializeCommand(paramInt1, paramInt2);
/*    */         } else {
/* 75 */           requestCommand(paramInt1, paramInt2);
/* 76 */           return true;
/*    */         } 
/*    */       } 
/* 79 */       (Game.getCiv(paramInt1)).fGold -= GameValues.religion.CHANGE_RELIGION_COST;
/* 80 */       (Game.getCiv(paramInt1)).fLegacy -= GameValues.religion.CHANGE_RELIGION_COST_LEGACY;
/* 81 */       Game.getCiv(paramInt1).setReligionID_UpdateBonuses(paramInt2);
/* 82 */       Game.getCiv(paramInt1).updateCivStability();
/* 83 */       Game.gameThread.addCivUpdateTotalIncomePerMonth(paramInt1);
/* 84 */       return true;
/* 85 */     } catch (Exception exception) {
/* 86 */       CFG.exceptionStack(exception);
/* 87 */       return false;
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\Steam\Multi\Civilization\M_ChangeReligion.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */