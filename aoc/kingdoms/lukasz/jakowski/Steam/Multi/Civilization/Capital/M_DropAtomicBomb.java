/*    */ package aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization.Capital;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.jakowski.Renderer.RendererGame;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_MessageType;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.SteamMultiManager;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.SteamAchievementsManager;
/*    */ import aoc.kingdoms.lukasz.menusInGame.Info.InGame_Info;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ import java.nio.ByteBuffer;
/*    */ 
/*    */ public class M_DropAtomicBomb {
/*    */   public static void requestCommand(int paramInt1, int paramInt2) {
/*    */     try {
/* 16 */       ByteBuffer byteBuffer = ByteBuffer.allocateDirect(12);
/* 17 */       byteBuffer.putInt(M_MessageType.DROP_ATOMIC_BOMB_REQUEST.ordinal());
/* 18 */       byteBuffer.putInt(paramInt1);
/* 19 */       byteBuffer.putInt(paramInt2);
/* 20 */       byteBuffer.flip();
/* 21 */       SteamMultiManager.sendDataToHost_Command(byteBuffer);
/* 22 */     } catch (Exception exception) {
/* 23 */       CFG.exceptionStack(exception);
/*    */     } 
/*    */   }
/*    */   
/*    */   public static void readRequestHost(ByteBuffer paramByteBuffer) {
/*    */     try {
/* 29 */       int i = paramByteBuffer.getInt();
/* 30 */       int j = paramByteBuffer.getInt();
/* 31 */       if (Game.dropAtomicBomb(i, j) == -1) {
/* 32 */         serializeCommand(i, j);
/*    */       }
/* 34 */     } catch (Exception exception) {
/* 35 */       CFG.exceptionStack(exception);
/*    */     } 
/*    */   }
/*    */   
/*    */   public static void serializeCommand(int paramInt1, int paramInt2) {
/*    */     try {
/* 41 */       ByteBuffer byteBuffer = ByteBuffer.allocateDirect(12);
/* 42 */       byteBuffer.putInt(M_MessageType.DROP_ATOMIC_BOMB_COMMAND.ordinal());
/* 43 */       byteBuffer.putInt(paramInt1);
/* 44 */       byteBuffer.putInt(paramInt2);
/* 45 */       byteBuffer.flip();
/* 46 */       SteamMultiManager.sendDataToPlayers_Command(byteBuffer);
/* 47 */     } catch (Exception exception) {
/* 48 */       CFG.exceptionStack(exception);
/*    */     } 
/*    */   }
/*    */   
/*    */   public static void readCommand(ByteBuffer paramByteBuffer) {
/*    */     try {
/* 54 */       int i = paramByteBuffer.getInt();
/* 55 */       int j = paramByteBuffer.getInt();
/* 56 */       applyAtomicBomb(i, j);
/* 57 */     } catch (Exception exception) {
/* 58 */       CFG.exceptionStack(exception);
/*    */     } 
/*    */   }
/*    */   
/*    */   private static void applyAtomicBomb(int paramInt1, int paramInt2) {
/* 63 */     if (Game.getCiv(paramInt1).getNukes() > 0) {
/* 64 */       Game.getCiv(paramInt1).setNukes(Game.getCiv(paramInt1).getNukes() - 1);
/*    */     }
/*    */     
/* 67 */     int i = Game.getProvince(paramInt2).atomicBombDropped();
/*    */     
/* 69 */     if (paramInt1 == Game.player.iCivID || Game.getProvince(paramInt2).getCivID() == Game.player.iCivID) {
/* 70 */       InGame_Info.iCivID = paramInt1;
/* 71 */       InGame_Info.iCivID2 = Game.getProvince(paramInt2).getCivID();
/* 72 */       Game.menuManager.rebuildInGame_Info(Game.lang
/* 73 */           .get("AtomicBombing") + ": " + Game.getProvince(paramInt2).getProvinceName(), Game.lang
/* 74 */           .get("Casualties") + ": " + CFG.getNumberWithSpaces("" + CFG.getPrecision2(i, 1)));
/* 75 */       InGame_Info.imgID = Images.infoAtomic;
/*    */       
/* 77 */       if (paramInt1 == Game.player.iCivID) {
/* 78 */         SteamAchievementsManager.unlockAchievement(SteamAchievementsManager.DROP_NUKE);
/*    */       }
/*    */     } 
/*    */     
/* 82 */     RendererGame.addNuke(paramInt2);
/*    */   }
/*    */ }


/* Location:              C:\Users\PC\Downloads\Test16.jar!\aoc\kingdoms\lukasz\jakowski\Steam\Multi\Civilization\Capital\M_DropAtomicBomb.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */