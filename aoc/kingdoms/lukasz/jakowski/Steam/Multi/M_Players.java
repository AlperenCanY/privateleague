/*     */ package aoc.kingdoms.lukasz.jakowski.Steam.Multi;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.HotJoin.HotJoinManager;
/*     */ import com.codedisaster.steamworks.SteamID;
/*     */ import com.codedisaster.steamworks.SteamNetworking;
/*     */ import java.nio.ByteBuffer;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class M_Players
/*     */ {
/*  17 */   public static List<PlayerCiv> players = new ArrayList<>();
/*     */   
/*     */   public static int getTurnSeed() {
/*  20 */     return Math.max(Game_Calendar.TURN_ID, Game_Calendar.TURN_ID_HOST);
/*     */   }
/*     */   
/*     */   public static class PlayerCiv
/*     */   {
/*     */     public int civID;
/*     */     public SteamID playerID;
/*  27 */     public int inTurnID = 1;
/*     */     
/*     */     public PlayerCiv() {}
/*     */     
/*     */     public PlayerCiv(int param1Int, SteamID param1SteamID) {
/*  32 */       this.civID = param1Int;
/*  33 */       this.playerID = param1SteamID;
/*     */       
/*  35 */       this.inTurnID = M_Players.getTurnSeed();
/*     */     }
/*     */   }
/*     */   
/*     */   public static PlayerCiv getPlayerBySteamID(SteamID paramSteamID) {
/*  40 */     for (byte b = 0; b < players.size(); b++) {
/*  41 */       if (((PlayerCiv)players.get(b)).playerID.equals(paramSteamID)) {
/*  42 */         return players.get(b);
/*     */       }
/*     */     } 
/*  45 */     return null;
/*     */   }
/*     */   
/*     */   public static PlayerCiv getPlayerBySteamIDString(String paramString) {
/*  49 */     for (byte b = 0; b < players.size(); b++) {
/*  50 */       if (paramString.equals(((PlayerCiv)players.get(b)).playerID.toString())) {
/*  51 */         return players.get(b);
/*     */       }
/*     */     } 
/*  54 */     return null;
/*     */   }
/*     */   
/*     */   public static void updatePlayerTurn(SteamID paramSteamID, int paramInt) {
/*  58 */     PlayerCiv playerCiv = getPlayerBySteamID(paramSteamID);
/*  59 */     if (playerCiv != null) {
/*  60 */       playerCiv.inTurnID = paramInt;
/*     */     }
/*     */   }
/*     */   
/*     */   public static void updatePlayerTurn(String paramString, int paramInt) {
/*  65 */     PlayerCiv playerCiv = getPlayerBySteamIDString(paramString);
/*  66 */     if (playerCiv != null) {
/*  67 */       playerCiv.inTurnID = paramInt;
/*     */     }
/*     */   }
/*     */   
/*     */   public static void syncLocalTurnRecord() {
/*  72 */     updatePlayerTurn(SteamMultiManager.playerID, getTurnSeed());
/*     */   }
/*     */   
/*     */   public static void syncHostShadowTurn(int paramInt) {
/*  76 */     if (SteamMultiManager.lobbyData == null || SteamMultiManager.lobbyData.lobbyID == null || SteamMultiManager.steamMatchmaking == null) {
/*     */       return;
/*     */     }
/*     */     try {
/*  80 */       SteamID steamID = SteamMultiManager.steamMatchmaking.getLobbyOwner(SteamMultiManager.lobbyData.lobbyID);
/*  81 */       updatePlayerTurn(steamID, paramInt);
/*  82 */     } catch (Exception exception) {
/*  83 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void seedAllPlayerTurns(int paramInt) {
/*  88 */     for (byte b = 0; b < players.size(); b++) {
/*  89 */       if (((PlayerCiv)players.get(b)).inTurnID <= 0) {
/*  90 */         ((PlayerCiv)players.get(b)).inTurnID = paramInt;
/*     */       }
/*     */     } 
/*     */   }
/*     */   
/*     */   public static String playerDate(int paramInt) {
/*  96 */     if (paramInt == Game.player.iCivID) {
/*  97 */       return "" + Game_Calendar.getCurrentDate();
/*     */     }
/*     */     
/* 100 */     for (byte b = 0; b < players.size(); b++) {
/* 101 */       if (((PlayerCiv)players.get(b)).civID == paramInt) {
/* 102 */         return Game_Calendar.getDate_ByTurnID(((PlayerCiv)players.get(b)).inTurnID);
/*     */       }
/*     */     } 
/*     */     
/* 106 */     return "---";
/*     */   }
/*     */   
/*     */   private static void safeRebuildMultiLobby() {
/*     */     try {
/* 111 */       if (Game.menuManager.getInMultiLobby()) {
/* 112 */         Game.menuManager.rebuildMultiLobby();
/*     */       }
/* 114 */     } catch (Exception exception) {
/* 115 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   private static void safeRebuildNewGameCiv_MultiLobby() {
/*     */     try {
/* 121 */       if (Game.menuManager.getInMultiLobby()) {
/* 122 */         Game.addSimpleTask(new Game.SimpleTask("rebuildNewGameCiv_MultiLobby")
/*     */             {
/*     */               public void update() {
/* 125 */                 Game.menuManager.rebuildNewGameCiv_MultiLobby();
/*     */               }
/*     */             });
/*     */       }
/* 129 */     } catch (Exception exception) {
/* 130 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static boolean isPlayer(int paramInt) {
/* 135 */     for (byte b = 0; b < players.size(); b++) {
/* 136 */       if (((PlayerCiv)players.get(b)).civID == paramInt) {
/* 137 */         return true;
/*     */       }
/*     */     } 
/*     */     
/* 141 */     return false;
/*     */   }
/*     */   
/*     */   public static boolean removePlayer(SteamID paramSteamID) {
/*     */     try {
/* 146 */       for (int i = players.size() - 1; i >= 0; i--) {
/* 147 */         if (((PlayerCiv)players.get(i)).playerID.equals(paramSteamID)) {
/* 148 */           players.remove(i);
/* 149 */           return true;
/*     */         } 
/*     */       } 
/* 152 */     } catch (Exception exception) {
/* 153 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */     
/* 156 */     return false;
/*     */   }
/*     */   
/*     */   public static void updateHostCiv() {
/*     */     try {
/* 161 */       if (SteamMultiManager.lobbyData.gameStarted) {
/*     */         return;
/*     */       }
/* 164 */     } catch (Exception exception) {
/* 165 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */     
/*     */     try {
/* 169 */       for (byte b = 0; b < players.size(); b++) {
/* 170 */         if (((PlayerCiv)players.get(b)).playerID.equals(SteamMultiManager.playerID)) {
/* 171 */           ((PlayerCiv)players.get(b)).civID = Game.player.iCivID;
/* 172 */           ((PlayerCiv)players.get(b)).inTurnID = getTurnSeed();
/* 173 */           updateCivToAll();
/*     */           
/*     */           return;
/*     */         } 
/*     */       } 
/* 178 */       players.add(new PlayerCiv(Game.player.iCivID, SteamMultiManager.playerID));
/* 179 */       updateCivToAll();
/* 180 */     } catch (Exception exception) {
/* 181 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void updateCivToHost() {
/*     */     try {
/* 187 */       ByteBuffer byteBuffer = ByteBuffer.allocateDirect(M_ReadPacket.BUFFER_SIZE);
/*     */       
/* 189 */       byteBuffer.putInt(M_MessageType.NEW_GAME_SELECT_CIV_TO_HOST.ordinal());
/* 190 */       byteBuffer.putInt(Game.player.iCivID);
/* 191 */       M_Helper.writeStringToBuffer(byteBuffer, SteamMultiManager.playerID.toString());
/*     */       
/* 193 */       byteBuffer.flip();
/*     */       
/* 195 */       int i = SteamMultiManager.steamMatchmaking.getNumLobbyMembers(SteamMultiManager.lobbyData.lobbyID);
/*     */       
/* 197 */       for (byte b = 0; b < i; b++) {
/* 198 */         SteamID steamID = SteamMultiManager.steamMatchmaking.getLobbyMemberByIndex(SteamMultiManager.lobbyData.lobbyID, b);
/*     */         
/* 200 */         if (SteamMultiManager.steamMatchmaking.getLobbyOwner(SteamMultiManager.lobbyData.lobbyID).equals(steamID)) {
/*     */           
/* 202 */           SteamMultiManager.steamNetworking.sendP2PPacket(steamID, byteBuffer, SteamNetworking.P2PSend.Reliable, M_ReadPacket.channelMain);
/*     */           return;
/*     */         } 
/*     */       } 
/* 206 */     } catch (Exception exception) {
/* 207 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void readCivToHost(ByteBuffer paramByteBuffer) {
/* 212 */     if (HotJoinManager.isInProgress()) {
/*     */       try {
/* 214 */         int i = paramByteBuffer.getInt();
/* 215 */         String str = M_Helper.readStringFromBuffer(paramByteBuffer);
/* 216 */         HotJoinManager.handleLobbyCountrySelectionRequest(i, str);
/* 217 */       } catch (Exception exception) {
/* 218 */         CFG.exceptionStack(exception);
/*     */       } 
/*     */       return;
/*     */     } 
/*     */     try {
/* 223 */       if (SteamMultiManager.lobbyData.gameStarted) {
/*     */         return;
/*     */       }
/* 226 */     } catch (Exception exception) {
/* 227 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */     
/*     */     try {
/* 231 */       int i = paramByteBuffer.getInt();
/* 232 */       String str = M_Helper.readStringFromBuffer(paramByteBuffer);
/*     */ 
/*     */ 
/*     */       
/* 236 */       if (i <= 0) {
/* 237 */         ArrayList<Integer> arrayList = new ArrayList();
/*     */         
/* 239 */         for (byte b1 = 1; b1 < Game.getCivsSize(); b1++) {
/* 240 */           if (Game.getCiv(b1).getNumOfProvinces() > 0 && !isPlayer(b1)) {
/* 241 */             arrayList.add(Integer.valueOf(b1));
/*     */           }
/*     */         } 
/*     */         
/* 245 */         if (!arrayList.isEmpty()) {
/* 246 */           i = ((Integer)arrayList.get(Game.oR.nextInt(arrayList.size()))).intValue();
/*     */         }
/*     */         else {
/*     */           
/* 250 */           i = 0;
/*     */         } 
/*     */       } else {
/*     */         
/* 254 */         for (byte b1 = 0; b1 < players.size(); b1++) {
/* 255 */           if (((PlayerCiv)players.get(b1)).civID == i) {
/* 256 */             ArrayList<Integer> arrayList = new ArrayList();
/*     */             
/* 258 */             for (byte b2 = 1; b2 < Game.getCivsSize(); b2++) {
/* 259 */               if (Game.getCiv(b2).getNumOfProvinces() > 0 && !isPlayer(b2)) {
/* 260 */                 arrayList.add(Integer.valueOf(b2));
/*     */               }
/*     */             } 
/*     */             
/* 264 */             if (!arrayList.isEmpty()) {
/* 265 */               i = ((Integer)arrayList.get(Game.oR.nextInt(arrayList.size()))).intValue();
/*     */               
/*     */               break;
/*     */             } 
/* 269 */             i = 0;
/*     */ 
/*     */             
/*     */             break;
/*     */           } 
/*     */         } 
/*     */       } 
/*     */       
/* 277 */       int j = SteamMultiManager.steamMatchmaking.getNumLobbyMembers(SteamMultiManager.lobbyData.lobbyID);
/*     */       
/* 279 */       for (byte b = 0; b < j; b++) {
/* 280 */         SteamID steamID = SteamMultiManager.steamMatchmaking.getLobbyMemberByIndex(SteamMultiManager.lobbyData.lobbyID, b);
/*     */         
/* 282 */         if (str.equals(steamID.toString())) {
/* 283 */           for (byte b1 = 0; b1 < players.size(); b1++) {
/* 284 */             if (((PlayerCiv)players.get(b1)).playerID.equals(steamID)) {
/* 285 */               ((PlayerCiv)players.get(b1)).civID = i;
/* 286 */               ((PlayerCiv)players.get(b1)).inTurnID = getTurnSeed();
/* 287 */               updateCivToAll();
/*     */               
/*     */               return;
/*     */             } 
/*     */           } 
/* 292 */           players.add(new PlayerCiv(i, steamID));
/* 293 */           updateCivToAll();
/*     */           return;
/*     */         } 
/*     */       } 
/* 297 */     } catch (Exception exception) {
/* 298 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */     
/* 301 */     safeRebuildMultiLobby();
/*     */     
/* 303 */     safeRebuildNewGameCiv_MultiLobby();
/*     */   }
/*     */   
/*     */   public static void updateCivToAll() {
/*     */     try {
/* 308 */       ByteBuffer byteBuffer = ByteBuffer.allocateDirect(M_ReadPacket.BUFFER_SIZE);
/*     */       
/* 310 */       byteBuffer.putInt(M_MessageType.NEW_GAME_SELECT_CIV_TO_ALL.ordinal());
/*     */       int i;
/* 312 */       for (i = 0; i < players.size(); i++) {
/* 313 */         byteBuffer.putInt(((PlayerCiv)players.get(i)).civID);
/* 314 */         M_Helper.writeStringToBuffer(byteBuffer, ((PlayerCiv)players.get(i)).playerID.toString());
/*     */       } 
/*     */       
/* 317 */       byteBuffer.flip();
/*     */       
/* 319 */       i = SteamMultiManager.steamMatchmaking.getNumLobbyMembers(SteamMultiManager.lobbyData.lobbyID);
/*     */       
/* 321 */       for (byte b = 0; b < i; b++) {
/* 322 */         SteamID steamID = SteamMultiManager.steamMatchmaking.getLobbyMemberByIndex(SteamMultiManager.lobbyData.lobbyID, b);
/*     */         
/* 324 */         if (!SteamMultiManager.isPlayer(steamID))
/*     */         {
/* 326 */           SteamMultiManager.steamNetworking.sendP2PPacket(steamID, byteBuffer, SteamNetworking.P2PSend.Reliable, M_ReadPacket.channelMain);
/*     */         }
/*     */       } 
/* 329 */     } catch (Exception exception) {
/* 330 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */     
/* 333 */     safeRebuildMultiLobby();
/*     */     
/* 335 */     safeRebuildNewGameCiv_MultiLobby();
/*     */   }
/*     */   
/*     */   public static void readCivToAll(ByteBuffer paramByteBuffer) {
/*     */     try {
/* 340 */       while (paramByteBuffer.hasRemaining()) {
/* 341 */         int i = paramByteBuffer.getInt();
/* 342 */         String str = M_Helper.readStringFromBuffer(paramByteBuffer);
/*     */ 
/*     */ 
/*     */         
/* 346 */         int j = SteamMultiManager.steamMatchmaking.getNumLobbyMembers(SteamMultiManager.lobbyData.lobbyID);
/*     */         
/* 348 */         for (byte b = 0; b < j; b++) {
/* 349 */           SteamID steamID = SteamMultiManager.steamMatchmaking.getLobbyMemberByIndex(SteamMultiManager.lobbyData.lobbyID, b);
/*     */           
/* 351 */           if (str.equals(steamID.toString())) {
/* 352 */             boolean bool = false;
/*     */             
/* 354 */             for (byte b1 = 0; b1 < players.size(); b1++) {
/* 355 */               if (((PlayerCiv)players.get(b1)).playerID.equals(steamID)) {
/* 356 */                 ((PlayerCiv)players.get(b1)).civID = i;
/* 357 */                 if (((PlayerCiv)players.get(b1)).inTurnID <= 0) {
/* 358 */                   ((PlayerCiv)players.get(b1)).inTurnID = getTurnSeed();
/*     */                 }
/*     */                 
/* 361 */                 if (steamID.equals(SteamMultiManager.playerID)) {
/* 362 */                   updatePlayerCivID(i);
/*     */                 }
/* 364 */                 bool = true;
/*     */                 
/*     */                 break;
/*     */               } 
/*     */             } 
/* 369 */             if (!bool) {
/* 370 */               players.add(new PlayerCiv(i, steamID));
/* 371 */               if (steamID.equals(SteamMultiManager.playerID)) {
/* 372 */                 updatePlayerCivID(i);
/*     */               }
/*     */             } 
/*     */           } 
/*     */         } 
/*     */         
/* 378 */         safeRebuildMultiLobby();
/*     */       } 
/* 380 */     } catch (Exception exception) {
/* 381 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */     
/* 384 */     safeRebuildMultiLobby();
/*     */     
/* 386 */     safeRebuildNewGameCiv_MultiLobby();
/*     */   }
/*     */   
/*     */   public static void updatePlayerCivID(int paramInt) {
/* 390 */     boolean bool = (Game.player.iCivID == 0) ? true : false;
/*     */     
/* 392 */     Game.player.iCivID = paramInt;
/*     */     
/* 394 */     if (bool && Game.getCiv(Game.player.iCivID).getCapitalProvinceID() >= 0) {
/* 395 */       Game.mapCoords.centerToProvinceID(Game.getCiv(Game.player.iCivID).getCapitalProvinceID());
/*     */     }
/*     */     
/* 398 */     safeRebuildMultiLobby();
/*     */     
/* 400 */     safeRebuildNewGameCiv_MultiLobby();
/*     */   }
/*     */ }


/* Location:              C:\Users\PC\Downloads\Test16.jar!\aoc\kingdoms\lukasz\jakowski\Steam\Multi\M_Players.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */