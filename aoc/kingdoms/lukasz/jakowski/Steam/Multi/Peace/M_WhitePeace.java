/*    */ package aoc.kingdoms.lukasz.jakowski.Steam.Multi.Peace;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_MessageType;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_ReadPacket;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.SteamMultiManager;
/*    */ import aoc.kingdoms.lukasz.map.war.WarManager;
/*    */ import aoc.kingdoms.lukasz.menusInGame.InGame_War;
/*    */ import java.nio.ByteBuffer;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class M_WhitePeace
/*    */ {
/*    */   public static void serializeCommand(int iCivID, int iCivID2, boolean isRequest) {
/*    */     try {
/* 19 */       ByteBuffer buffer = ByteBuffer.allocateDirect(M_ReadPacket.BUFFER_SIZE_LARGE);
/*    */       
/* 21 */       if (isRequest) {
/* 22 */         buffer.putInt(M_MessageType.PEACE_TREATY_WHITE_REQUEST.ordinal());
/*    */       } else {
/*    */         
/* 25 */         buffer.putInt(M_MessageType.PEACE_TREATY_WHITE_COMMAND.ordinal());
/*    */       } 
/*    */       
/* 28 */       buffer.putInt(Game.player.iCivID);
/*    */       
/* 30 */       buffer.putInt(iCivID);
/* 31 */       buffer.putInt(iCivID2);
/*    */       
/* 33 */       buffer.flip();
/* 34 */       if (isRequest) {
/* 35 */         SteamMultiManager.sendDataToHost_Large(buffer);
/*    */       } else {
/* 37 */         SteamMultiManager.sendDataToPlayers_CommandsLarge(buffer);
/*    */       } 
/* 39 */     } catch (Exception ex) {
/* 40 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */   
/*    */   public static void readCommand(ByteBuffer buffer, boolean isRequest) {
/*    */     try {
/* 46 */       int fromCivID = buffer.getInt();
/*    */       
/* 48 */       int iCivID = buffer.getInt();
/* 49 */       int iCivID2 = buffer.getInt();
/*    */       
/* 51 */       String warKey = WarManager.getWarKey(iCivID, iCivID2);
/*    */       M_PeaceTreaty.WarSides warSides = M_PeaceTreaty.captureWarSides(warKey);
/*    */       
/* 53 */       if (warKey != null) {
/* 54 */         if (isRequest) {
/* 55 */           InGame_War.whitePeace(warKey, false, fromCivID);
/*    */         } else {
/*    */           
/* 58 */           InGame_War.whitePeace(warKey, true, fromCivID);
/*    */         } 
/*    */         M_PeaceTreaty.cleanupEndedWarState(warKey, warSides);
/*    */         closePeaceMenuIfWarEnded(iCivID, iCivID2);
/*    */       } else {
/*    */         
/* 62 */         CFG.LOG("M_WhitePeace: WAR KEY IS NULL, WAR NOT FOUND !!! " + Game.getCiv(iCivID).getCivName() + " vs " + Game.getCiv(iCivID2).getCivName());
/*    */       }
/*    */     
/* 65 */     } catch (Exception ex) {
/* 66 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */   
/*    */   private static void closePeaceMenuIfWarEnded(int iCivID, int iCivID2) {
/*    */     try {
/*    */       if (WarManager.getWarKey(iCivID, iCivID2) != null) {
/*    */         return;
/*    */       }
/*    */       cleanupPeaceWarUi();
/*    */       Game.addSimpleTask(new Game.SimpleTask("Multi_WhitePeaceWarCleanup") {
/*    */         public void update() {
/*    */           M_WhitePeace.cleanupPeaceWarUi();
/*    */         }
/*    */       });
/*    */     } catch (Exception ex) {
/*    */       CFG.exceptionStack(ex);
/*    */     }
/*    */   }
/*    */   
/*    */   private static void cleanupPeaceWarUi() {
/*    */     try {
/*    */       if (Game.menuManager == null) {
/*    */         return;
/*    */       }
/*    */       if (Game.menuManager.getVisibleInGame_Peace()) {
/*    */         Game.menuManager.setVisibleInGame_Peace(false);
/*    */       }
/*    */       if (Game.menuManager.getVisibleInGame_War()) {
/*    */         Game.menuManager.setVisibleInGame_War(false);
/*    */       }
/*    */       Game.menuManager.rebuildInGame_Wars();
/*    */       Game.menuManager.rebuildInGame_Messages();
/*    */     } catch (Exception ex) {
/*    */       CFG.exceptionStack(ex);
/*    */     }
/*    */   }
/*    */ }


/* Location:              C:\Users\PC\Downloads\multi-hotjoin-client-consent-async2.jar!\aoc\kingdoms\lukasz\jakowski\Steam\Multi\Peace\M_WhitePeace.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */
