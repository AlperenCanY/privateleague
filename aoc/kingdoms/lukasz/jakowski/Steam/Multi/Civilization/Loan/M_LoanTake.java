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
/*    */ public class M_LoanTake
/*    */ {
/*    */   public static void requestCommand(int civID) {
/*    */     try {
/* 16 */       ByteBuffer buffer = ByteBuffer.allocateDirect(8);
/*    */       
/* 18 */       buffer.putInt(M_MessageType.LOAN_TAKE_REQUEST.ordinal());
/*    */       
/* 20 */       buffer.putInt(civID);
/*    */       
/* 22 */       buffer.flip();
/*    */       
/* 24 */       SteamMultiManager.sendDataToHost_Command(buffer);
/* 25 */     } catch (Exception ex) {
/* 26 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */   
/*    */   public static void readRequestHost(ByteBuffer buffer) {
/*    */     try {
/* 32 */       int civID = buffer.getInt();
/*    */       
/* 34 */       Game.getCiv(civID).takeLoan(false);
/* 35 */     } catch (Exception ex) {
/* 36 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public static void serializeCommand(int civID) {
/*    */     try {
/* 44 */       ByteBuffer buffer = ByteBuffer.allocateDirect(8);
/*    */       
/* 46 */       buffer.putInt(M_MessageType.LOAN_TAKE_COMMAND.ordinal());
/*    */       
/* 48 */       buffer.putInt(civID);
/*    */       
/* 50 */       buffer.flip();
/*    */       
/* 52 */       SteamMultiManager.sendDataToPlayers_Command(buffer);
/* 53 */     } catch (Exception ex) {
/* 54 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */   
/*    */   public static void readCommand(ByteBuffer buffer) {
/*    */     try {
/* 60 */       int civID = buffer.getInt();
/*    */       
/* 62 */       Game.getCiv(civID).takeLoan(true);
/*    */       
/*    */       try {
/* 65 */         if (civID == Game.player.iCivID) {
/* 66 */           InGame_Info.iCivID = Game.player.iCivID;
/* 67 */           InGame_Info.iCivID2 = 0;
/*    */           
/* 69 */           Game.menuManager.rebuildInGame_Info(Game.lang.get("ALoanHasBeenTaken"), Game.lang.get("Loans") + ": " + CFG.getPrecision2((Game.getCiv(Game.player.iCivID)).iLoansSize, 100) + " / " + Game.getLoanMaxNumber(Game.player.iCivID));
/* 70 */           InGame_Info.imgID = Images.infoCrown;
/*    */           
/* 72 */           Game.player.currSituation.updateCurrentSituation();
/*    */         } 
/* 74 */       } catch (Exception exception) {}
/*    */     
/*    */     }
/* 77 */     catch (Exception ex) {
/* 78 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\Steam\Multi\Civilization\Loan\M_LoanTake.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */