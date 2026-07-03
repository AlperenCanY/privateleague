/*     */ package aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization.Capital;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.RendererGame;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_MessageType;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.SteamMultiManager;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.SteamAchievementsManager;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Info.InGame_Info;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import java.io.FileWriter;
/*     */ import java.io.PrintWriter;
/*     */ import java.nio.ByteBuffer;
/*     */ import java.text.SimpleDateFormat;
/*     */ import java.util.Date;
/*     */ import java.util.HashSet;
/*     */ import java.util.Set;
/*     */ 
/*     */ public class M_DropAtomicBomb {
/*  21 */   private static final Set<String> locallyAppliedRequests = new HashSet<>();
/*  22 */   private static final Set<String> appliedCommands = new HashSet<>();
/*     */   
/*     */   public static void requestCommand(int paramInt1, int paramInt2) {
/*     */     try {
/*  26 */       log("requestCommand enter civID=" + paramInt1 + ", provinceID=" + paramInt2 + ", nukes=" + safeNukes(paramInt1));
/*  27 */       if (paramInt1 < 0 || paramInt1 >= Game.getCivsSize() || paramInt2 < 0 || paramInt2 >= Game.getProvincesSize()) {
/*  28 */         log("requestCommand reject invalid ids civID=" + paramInt1 + ", provinceID=" + paramInt2);
/*     */         return;
/*     */       } 
/*  31 */       if (Game.getCiv(paramInt1).getNukes() <= 0) {
/*  32 */         log("requestCommand reject no nukes civID=" + paramInt1);
/*     */         return;
/*     */       } 
/*  35 */       if (SteamMultiManager.isHost) {
/*  36 */         log("requestCommand host direct readRequestHost civID=" + paramInt1 + ", provinceID=" + paramInt2);
/*  37 */         ByteBuffer byteBuffer1 = ByteBuffer.allocateDirect(8);
/*  38 */         byteBuffer1.putInt(paramInt1);
/*  39 */         byteBuffer1.putInt(paramInt2);
/*  40 */         byteBuffer1.flip();
/*  41 */         readRequestHost(byteBuffer1);
/*     */         return;
/*     */       } 
/*  44 */       ByteBuffer byteBuffer = ByteBuffer.allocateDirect(12);
/*  45 */       byteBuffer.putInt(M_MessageType.DROP_ATOMIC_BOMB_REQUEST.ordinal());
/*  46 */       byteBuffer.putInt(paramInt1);
/*  47 */       byteBuffer.putInt(paramInt2);
/*  48 */       byteBuffer.flip();
/*  49 */       log("requestCommand nonhost sendDataToHost_Command civID=" + paramInt1 + ", provinceID=" + paramInt2);
/*  50 */       SteamMultiManager.sendDataToHost_Command(byteBuffer);
/*  51 */       applyLocalRequest(paramInt1, paramInt2);
/*  52 */     } catch (Exception exception) {
/*  53 */       log("requestCommand exception " + String.valueOf(exception));
/*  54 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void readRequestHost(ByteBuffer paramByteBuffer) {
/*     */     try {
/*  60 */       int i = paramByteBuffer.getInt();
/*  61 */       int j = paramByteBuffer.getInt();
/*  62 */       log("readRequestHost enter civID=" + i + ", provinceID=" + j + ", nukesBefore=" + safeNukes(i));
/*  63 */       if (i < 0 || i >= Game.getCivsSize() || j < 0 || j >= Game.getProvincesSize()) {
/*  64 */         log("readRequestHost reject invalid ids civID=" + i + ", provinceID=" + j);
/*     */         return;
/*     */       } 
/*  67 */       if (Game.getCiv(i).getNukes() <= 0) {
/*  68 */         log("readRequestHost reject no nukes civID=" + i);
/*     */         return;
/*     */       } 
/*  71 */       int k = Game.getCiv(i).getNukes();
/*  72 */       Game.dropAtomicBomb(i, j);
/*  73 */       if (Game.getCiv(i).getNukes() < k) {
/*  74 */         log("readRequestHost drop ok civID=" + i + ", provinceID=" + j + ", nukesAfter=" + safeNukes(i));
/*  75 */         serializeCommand(i, j, Game.getCiv(i).getNukes());
/*     */       } else {
/*  77 */         log("readRequestHost drop failed civID=" + i + ", provinceID=" + j + ", nukesAfter=" + safeNukes(i));
/*     */       } 
/*  79 */     } catch (Exception exception) {
/*  80 */       log("readRequestHost exception " + String.valueOf(exception));
/*  81 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void serializeCommand(int paramInt1, int paramInt2, int paramInt3) {
/*     */     try {
/*  87 */       log("serializeCommand send normal+large civID=" + paramInt1 + ", provinceID=" + paramInt2 + ", nukesLeft=" + paramInt3);
/*  88 */       SteamMultiManager.sendDataToPlayers_Command(buildCommandBuffer(paramInt1, paramInt2, paramInt3));
/*  89 */       SteamMultiManager.sendDataToPlayers_CommandsLarge(buildCommandBuffer(paramInt1, paramInt2, paramInt3));
/*  90 */       log("serializeCommand sent civID=" + paramInt1 + ", provinceID=" + paramInt2 + ", nukesLeft=" + paramInt3);
/*  91 */     } catch (Exception exception) {
/*  92 */       log("serializeCommand exception " + String.valueOf(exception));
/*  93 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void readCommand(ByteBuffer paramByteBuffer) {
/*     */     try {
/*  99 */       int i = paramByteBuffer.getInt();
/* 100 */       int j = paramByteBuffer.getInt();
/* 101 */       int k = paramByteBuffer.getInt();
/* 102 */       String str = getRequestKey(i, j);
/* 103 */       log("readCommand enter civID=" + i + ", provinceID=" + j + ", nukesLeft=" + k + ", key=" + str + ", nukesBefore=" + safeNukes(i));
/* 104 */       if (locallyAppliedRequests.remove(str)) {
/* 105 */         appliedCommands.add(str);
/* 106 */         Game.getCiv(i).setNukes(Math.max(0, k));
/* 107 */         rebuildNukesMenuIfVisible();
/* 108 */         log("readCommand local-confirm only civID=" + i + ", provinceID=" + j + ", nukesAfter=" + safeNukes(i));
/*     */         return;
/*     */       } 
/* 111 */       if (!appliedCommands.add(str)) {
/* 112 */         Game.getCiv(i).setNukes(Math.max(0, k));
/* 113 */         rebuildNukesMenuIfVisible();
/* 114 */         log("readCommand duplicate only civID=" + i + ", provinceID=" + j + ", nukesAfter=" + safeNukes(i));
/*     */         return;
/*     */       } 
/* 117 */       applyAtomicBomb(i, j, k);
/* 118 */       log("readCommand applied civID=" + i + ", provinceID=" + j + ", nukesAfter=" + safeNukes(i));
/* 119 */     } catch (Exception exception) {
/* 120 */       log("readCommand exception " + String.valueOf(exception));
/* 121 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   private static void applyLocalRequest(int paramInt1, int paramInt2) {
/*     */     try {
/* 127 */       String str = getRequestKey(paramInt1, paramInt2);
/* 128 */       log("applyLocalRequest enter civID=" + paramInt1 + ", provinceID=" + paramInt2 + ", key=" + str + ", nukesBefore=" + safeNukes(paramInt1));
/* 129 */       int i = Game.getCiv(paramInt1).getNukes();
/* 130 */       Game.dropAtomicBomb(paramInt1, paramInt2);
/* 131 */       if (Game.getCiv(paramInt1).getNukes() < i) {
/* 132 */         locallyAppliedRequests.add(str);
/* 133 */         rebuildNukesMenuIfVisible();
/* 134 */         log("applyLocalRequest drop ok civID=" + paramInt1 + ", provinceID=" + paramInt2 + ", nukesAfter=" + safeNukes(paramInt1));
/*     */       } else {
/* 136 */         log("applyLocalRequest drop failed civID=" + paramInt1 + ", provinceID=" + paramInt2 + ", nukesAfter=" + safeNukes(paramInt1));
/*     */       } 
/* 138 */     } catch (Exception exception) {
/* 139 */       log("applyLocalRequest exception " + String.valueOf(exception));
/* 140 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   private static void applyAtomicBomb(int paramInt1, int paramInt2, int paramInt3) {
/* 145 */     log("applyAtomicBomb enter civID=" + paramInt1 + ", provinceID=" + paramInt2 + ", nukesLeft=" + paramInt3 + ", nukesBefore=" + safeNukes(paramInt1));
/* 146 */     Game.getCiv(paramInt1).setNukes(Math.max(0, paramInt3));
/*     */     
/* 148 */     int i = Game.getProvince(paramInt2).atomicBombDropped();
/* 149 */     log("applyAtomicBomb province atomicBombDropped casualties=" + i + ", provinceOwner=" + Game.getProvince(paramInt2).getCivID());
/*     */     
/* 151 */     if (paramInt1 == Game.player.iCivID || Game.getProvince(paramInt2).getCivID() == Game.player.iCivID) {
/* 152 */       InGame_Info.iCivID = paramInt1;
/* 153 */       InGame_Info.iCivID2 = Game.getProvince(paramInt2).getCivID();
/* 154 */       Game.menuManager.rebuildInGame_Info(Game.lang
/* 155 */           .get("AtomicBombing") + ": " + Game.lang.get("AtomicBombing"), Game.lang
/* 156 */           .get("Casualties") + ": " + Game.lang.get("Casualties"));
/* 157 */       InGame_Info.imgID = Images.infoAtomic;
/*     */       
/* 159 */       if (paramInt1 == Game.player.iCivID) {
/* 160 */         SteamAchievementsManager.unlockAchievement(SteamAchievementsManager.DROP_NUKE);
/*     */       }
/*     */     } 
/*     */     
/* 164 */     RendererGame.addNuke(paramInt2);
/* 165 */     rebuildNukesMenuIfVisible();
/* 166 */     log("applyAtomicBomb done civID=" + paramInt1 + ", provinceID=" + paramInt2 + ", nukesAfter=" + safeNukes(paramInt1));
/*     */   }
/*     */   
/*     */   private static String getRequestKey(int paramInt1, int paramInt2) {
/* 170 */     return "" + paramInt1 + ":" + paramInt1 + ":" + paramInt2;
/*     */   }
/*     */   
/*     */   private static ByteBuffer buildCommandBuffer(int paramInt1, int paramInt2, int paramInt3) {
/* 174 */     ByteBuffer byteBuffer = ByteBuffer.allocateDirect(16);
/* 175 */     byteBuffer.putInt(M_MessageType.DROP_ATOMIC_BOMB_COMMAND.ordinal());
/* 176 */     byteBuffer.putInt(paramInt1);
/* 177 */     byteBuffer.putInt(paramInt2);
/* 178 */     byteBuffer.putInt(paramInt3);
/* 179 */     byteBuffer.flip();
/* 180 */     return byteBuffer;
/*     */   }
/*     */   
/*     */   private static void rebuildNukesMenuIfVisible() {
/*     */     try {
/* 185 */       if (Game.menuManager.getVisibleInGame_Nukes()) {
/* 186 */         Game.menuManager.rebuildInGame_Nukes();
/* 187 */         log("rebuildNukesMenuIfVisible rebuilt");
/*     */       } else {
/* 189 */         log("rebuildNukesMenuIfVisible skipped not visible");
/*     */       } 
/* 191 */     } catch (Exception exception) {
/* 192 */       log("rebuildNukesMenuIfVisible exception " + String.valueOf(exception));
/* 193 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   private static int safeNukes(int paramInt) {
/*     */     try {
/* 199 */       if (paramInt < 0 || paramInt >= Game.getCivsSize()) {
/* 200 */         return -9999;
/*     */       }
/* 202 */       return Game.getCiv(paramInt).getNukes();
/* 203 */     } catch (Exception exception) {
/* 204 */       return -9998;
/*     */     } 
/*     */   }
/*     */   
/*     */   private static void log(String paramString) {
/* 209 */     PrintWriter printWriter = null;
/*     */     
/* 211 */     try { printWriter = new PrintWriter(new FileWriter("aoh3_multi_nuke_debug.log", true));
/* 212 */       printWriter.println((new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS")).format(new Date()) + " [host=" + (new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS")).format(new Date()) + ", player=" + SteamMultiManager.isHost + ", turn=" + Game.player.iCivID + "] " + Game_Calendar.TURN_ID);
/*     */ 
/*     */       
/*     */        }
/*     */     
/* 217 */     catch (Exception exception)
/*     */     
/*     */     { try {
/* 220 */         if (printWriter != null) {
/* 221 */           printWriter.close();
/*     */         }
/* 223 */       } catch (Exception exception1) {} } finally { try { if (printWriter != null) printWriter.close();  } catch (Exception exception) {} }
/*     */   
/*     */   }
/*     */ }


/* Location:              C:\Users\User\Desktop\privateleague\test74_multiplayer_ready_meeting_gold_20260612.jar!\aoc\kingdoms\lukasz\jakowski\Steam\Multi\Civilization\Capital\M_DropAtomicBomb.class
 * Java compiler version: 26 (70.0)
 * JD-Core Version:       1.1.3
 */