/*    */ package aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization.Loan;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_MessageType;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.SteamMultiManager;
/*    */ import aoc.kingdoms.lukasz.menusInGame.Info.InGame_Info;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ import java.nio.ByteBuffer;
/*    */ 
/*    */ 
/*    */ public class M_LoanRepay
/*    */ {
/*    */   public static void requestCommand(int civID, int id) {
/*    */     try {
/* 16 */       ByteBuffer buffer = ByteBuffer.allocateDirect(12);
/*    */       
/* 18 */       buffer.putInt(M_MessageType.LOAN_REPAY_REQUEST.ordinal());
/*    */       
/* 20 */       buffer.putInt(civID);
/* 21 */       buffer.putInt(id);
/*    */       
/* 23 */       buffer.flip();
/*    */       
/* 25 */       SteamMultiManager.sendDataToHost_Command(buffer);
/* 26 */     } catch (Exception ex) {
/* 27 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */   
/*    */   public static void readRequestHost(ByteBuffer buffer) {
/*    */     try {
/* 33 */       int civID = buffer.getInt();
/* 34 */       int id = buffer.getInt();
/*    */       
/* 36 */       Game.getCiv(civID).repayLoan(id, false);
/* 37 */     } catch (Exception ex) {
/* 38 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public static void serializeCommand(int civID, int id) {
/*    */     try {
/* 46 */       ByteBuffer buffer = ByteBuffer.allocateDirect(12);
/*    */       
/* 48 */       buffer.putInt(M_MessageType.LOAN_REPAY_COMMAND.ordinal());
/*    */       
/* 50 */       buffer.putInt(civID);
/* 51 */       buffer.putInt(id);
/*    */       
/* 53 */       buffer.flip();
/*    */       
/* 55 */       SteamMultiManager.sendDataToPlayers_Command(buffer);
/* 56 */     } catch (Exception ex) {
/* 57 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */   
/*    */   public static void readCommand(ByteBuffer buffer) {
/*    */     try {
/* 63 */       int civID = buffer.getInt();
/* 64 */       int id = buffer.getInt();
/*    */       
/* 66 */       Game.getCiv(civID).repayLoan(id, true);
/*    */       
/*    */       try {
/* 69 */         if (civID == Game.player.iCivID) {
/* 70 */           InGame_Info.iCivID = Game.player.iCivID;
/* 71 */           InGame_Info.iCivID2 = 0;
/*    */           
/* 73 */           Game.menuManager.rebuildInGame_Info(Game.lang.get("LoanRepaid"), Game.lang.get("Loans") + ": " + CFG.getPrecision2((Game.getCiv(Game.player.iCivID)).iLoansSize, 100) + " / " + Game.getLoanMaxNumber(Game.player.iCivID));
/* 74 */           InGame_Info.imgID = Images.infoCrown;
/*    */           
/* 76 */           Game.getCiv(Game.player.iCivID).updateTotalIncomePerMonth();
/*    */         } 
/* 78 */       } catch (Exception exception) {}
/*    */     
/*    */     }
/* 81 */     catch (Exception ex) {
/* 82 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\Steam\Multi\Civilization\Loan\M_LoanRepay.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */