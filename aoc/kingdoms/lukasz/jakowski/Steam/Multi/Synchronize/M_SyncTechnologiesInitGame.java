/*    */ package aoc.kingdoms.lukasz.jakowski.Steam.Multi.Synchronize;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_MessageType;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_ReadPacket;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.SteamMultiManager;
/*    */ import aoc.kingdoms.lukasz.map.map.MapScenarios;
/*    */ import java.nio.ByteBuffer;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class M_SyncTechnologiesInitGame
/*    */ {
/*    */   public static void serializeData() {
/*    */     try {
/* 18 */       ByteBuffer buffer = ByteBuffer.allocateDirect(M_ReadPacket.BUFFER_SIZE_LARGE);
/* 19 */       buffer.putInt(M_MessageType.SYNC_CIVILIZATIONS_TECHNOLOGIES_INIT_GAME.ordinal());
/*    */       
/* 21 */       for (int i = 1; i < Game.getCivsSize(); i++) {
/* 22 */         int techID = -1;
/*    */         
/* 24 */         if ((Game.getCiv(i)).scenarioEditorData.TechnologyID != MapScenarios.DEFAULT_VALUE) {
/* 25 */           if ((Game.getCiv(i)).scenarioEditorData.TechnologyID >= 0) {
/* 26 */             techID = (Game.getCiv(i)).scenarioEditorData.TechnologyID;
/*    */           }
/* 28 */           else if (((MapScenarios.Details)Game.mapScenarios.details.get(Game.scenarioID)).CivDefault_Technology >= 0) {
/* 29 */             techID = ((MapScenarios.Details)Game.mapScenarios.details.get(Game.scenarioID)).CivDefault_Technology;
/*    */           }
/*    */         
/*    */         }
/* 33 */         else if (((MapScenarios.Details)Game.mapScenarios.details.get(Game.scenarioID)).CivDefault_Technology >= 0) {
/* 34 */           techID = ((MapScenarios.Details)Game.mapScenarios.details.get(Game.scenarioID)).CivDefault_Technology;
/*    */         } 
/*    */ 
/*    */         
/* 38 */         buffer.putInt(techID);
/*    */       } 
/*    */       
/* 41 */       buffer.flip();
/* 42 */       SteamMultiManager.sendDataToPlayers_Large(buffer);
/* 43 */     } catch (Exception ex) {
/* 44 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */   
/*    */   public static void readData(ByteBuffer buffer) {
/*    */     try {
/* 50 */       int civID = 1;
/*    */       
/* 52 */       while (buffer.hasRemaining()) {
/* 53 */         int techID = buffer.getInt();
/*    */         
/* 55 */         Game.getCiv(civID).buildTechTree_SyncInitGame(techID);
/*    */         
/* 57 */         civID++;
/*    */       } 
/* 59 */     } catch (Exception ex) {
/* 60 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\Steam\Multi\Synchronize\M_SyncTechnologiesInitGame.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */