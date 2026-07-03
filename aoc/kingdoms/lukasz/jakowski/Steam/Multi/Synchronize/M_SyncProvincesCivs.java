/*    */ package aoc.kingdoms.lukasz.jakowski.Steam.Multi.Synchronize;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_MessageType;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_ReadPacket;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.SteamMultiManager;
/*    */ import aoc.kingdoms.lukasz.map.province.ProvinceDraw;
/*    */ import java.nio.ByteBuffer;
/*    */ 
/*    */ 
/*    */ public class M_SyncProvincesCivs
/*    */ {
/*    */   private static void refreshProvinceOwnershipView() {
/* 15 */     Game.addSimpleTask(new Game.SimpleTask("Hotjoin_RebuildProvinceOwnership")
/*    */         {
/*    */           public void update() {
/* 18 */             Game.mapCities.updateCities();
/* 19 */             for (byte b = 1; b < Game.getCivsSize(); b++) {
/* 20 */               Game.mapCities.updateNameToNewTrueOwner_Civ(b, false);
/*    */             }
/* 22 */             ProvinceDraw.updateDrawProvinces();
/* 23 */             ProvinceDraw.updateDrawExtraDetails();
/* 24 */             Game.mapBG.requestToDisposeMinimap = true;
/* 25 */             Game.mapBG.updateActiveMapBGShader();
/*    */           }
/*    */         });
/*    */   }
/*    */   
/*    */   public static void serializeData() {
/*    */     try {
/* 32 */       ByteBuffer byteBuffer = ByteBuffer.allocateDirect(M_ReadPacket.BUFFER_SIZE_LARGE);
/* 33 */       byteBuffer.putInt(M_MessageType.SYNC_PROVINCES_CIVS.ordinal());
/*    */       
/* 35 */       for (byte b = 0; b < Game.getProvincesSize(); b++) {
/* 36 */         byteBuffer.putInt(Game.getProvince(b).getCivID());
/*    */       }
/*    */       
/* 39 */       byteBuffer.flip();
/* 40 */       SteamMultiManager.sendDataToPlayers_Large(byteBuffer);
/* 41 */     } catch (Exception exception) {
/* 42 */       CFG.exceptionStack(exception);
/*    */     } 
/*    */   }
/*    */   
/*    */   public static void readData(ByteBuffer paramByteBuffer) {
/*    */     try {
/* 48 */       byte b = 0;
/*    */       
/* 50 */       while (paramByteBuffer.remaining() >= 4) {
/* 51 */         int i = paramByteBuffer.getInt();
/*    */         
/* 53 */         Game.getProvince(b).setCivID_LoadScenario(i);
/*    */         
/* 55 */         b++;
/*    */       } 
/* 57 */       if (b > 0) {
/* 58 */         refreshProvinceOwnershipView();
/*    */       }
/* 60 */     } catch (Exception exception) {
/* 61 */       CFG.exceptionStack(exception);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Users\User\Desktop\privateleague\test74_multiplayer_ready_meeting_gold_20260612.jar!\aoc\kingdoms\lukasz\jakowski\Steam\Multi\Synchronize\M_SyncProvincesCivs.class
 * Java compiler version: 26 (70.0)
 * JD-Core Version:       1.1.3
 */