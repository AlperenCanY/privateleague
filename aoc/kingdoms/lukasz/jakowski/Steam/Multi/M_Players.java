/*     */ package aoc.kingdoms.lukasz.jakowski.Steam.Multi;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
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
/*  16 */   public static List<PlayerCiv> players = new ArrayList<>();
/*     */   
/*     */   public static int getTurnSeed() {
/*  19 */     return Math.max(Game_Calendar.TURN_ID, Game_Calendar.TURN_ID_HOST);
/*     */   }
/*     */   
/*     */   public static class PlayerCiv
/*     */   {
/*     */     public int civID;
/*     */     public SteamID playerID;
/*  26 */     public int inTurnID = 1;
/*     */     
/*     */     public PlayerCiv() {}
/*     */     
/*     */     public PlayerCiv(int param1Int, SteamID param1SteamID) {
/*  31 */       this.civID = param1Int;
/*  32 */       this.playerID = param1SteamID;
/*     */       
/*  34 */       this.inTurnID = M_Players.getTurnSeed();
/*     */     }
/*     */   }
/*     */   
/*     */   public static PlayerCiv getPlayerBySteamID(SteamID paramSteamID) {
/*  39 */     for (byte b = 0; b < players.size(); b++) {
/*  40 */       if (((PlayerCiv)players.get(b)).playerID.equals(paramSteamID)) {
/*  41 */         return players.get(b);
/*     */       }
/*     */     } 
/*  44 */     return null;
/*     */   }
/*     */   
/*     */   public static PlayerCiv getPlayerBySteamIDString(String paramString) {
/*  48 */     for (byte b = 0; b < players.size(); b++) {
/*  49 */       if (paramString.equals(((PlayerCiv)players.get(b)).playerID.toString())) {
/*  50 */         return players.get(b);
/*     */       }
/*     */     } 
/*  53 */     return null;
/*     */   }
/*     */   
/*     */   public static void updatePlayerTurn(SteamID paramSteamID, int paramInt) {
/*  57 */     PlayerCiv playerCiv = getPlayerBySteamID(paramSteamID);
/*  58 */     if (playerCiv != null) {
/*  59 */       playerCiv.inTurnID = paramInt;
/*     */     }
/*     */   }
/*     */   
/*     */   public static void updatePlayerTurn(String paramString, int paramInt) {
/*  64 */     PlayerCiv playerCiv = getPlayerBySteamIDString(paramString);
/*  65 */     if (playerCiv != null) {
/*  66 */       playerCiv.inTurnID = paramInt;
/*     */     }
/*     */   }
/*     */   
/*     */   public static void syncLocalTurnRecord() {
/*  71 */     updatePlayerTurn(SteamMultiManager.playerID, getTurnSeed());
/*     */   }
/*     */   
/*     */   public static void syncHostShadowTurn(int paramInt) {
/*  75 */     if (SteamMultiManager.lobbyData == null || SteamMultiManager.lobbyData.lobbyID == null || SteamMultiManager.steamMatchmaking == null) {
/*     */       return;
/*     */     }
/*     */     try {
/*  79 */       SteamID steamID = SteamMultiManager.steamMatchmaking.getLobbyOwner(SteamMultiManager.lobbyData.lobbyID);
/*  80 */       updatePlayerTurn(steamID, paramInt);
/*  81 */     } catch (Exception exception) {
/*  82 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void seedAllPlayerTurns(int paramInt) {
/*  87 */     for (byte b = 0; b < players.size(); b++) {
/*  88 */       if (((PlayerCiv)players.get(b)).inTurnID <= 0) {
/*  89 */         ((PlayerCiv)players.get(b)).inTurnID = paramInt;
/*     */       }
/*     */     } 
/*     */   }
/*     */   
/*     */   public static String playerDate(int paramInt) {
/*  95 */     if (paramInt == Game.player.iCivID) {
/*  96 */       return "" + Game_Calendar.getCurrentDate();
/*     */     }
/*     */     
/*  99 */     for (byte b = 0; b < players.size(); b++) {
/* 100 */       if (((PlayerCiv)players.get(b)).civID == paramInt) {
/* 101 */         return Game_Calendar.getDate_ByTurnID(((PlayerCiv)players.get(b)).inTurnID);
/*     */       }
/*     */     } 
/*     */     
/* 105 */     return "---";
/*     */   }
/*     */   
/*     */   public static boolean isPlayer(int paramInt) {
/* 109 */     for (byte b = 0; b < players.size(); b++) {
/* 110 */       if (((PlayerCiv)players.get(b)).civID == paramInt) {
/* 111 */         return true;
/*     */       }
/*     */     } 
/*     */     
/* 115 */     return false;
/*     */   }
/*     */   
/*     */   public static boolean removePlayer(SteamID paramSteamID) {
/*     */     try {
/* 120 */       for (int i = players.size() - 1; i >= 0; i--) {
/* 121 */         if (((PlayerCiv)players.get(i)).playerID.equals(paramSteamID)) {
/* 122 */           players.remove(i);
/* 123 */           return true;
/*     */         } 
/*     */       } 
/* 126 */     } catch (Exception exception) {
/* 127 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */     
/* 130 */     return false;
/*     */   }
/*     */   
/*     */   public static void updateHostCiv() {
/*     */     try {
/* 135 */       if (SteamMultiManager.lobbyData.gameStarted) {
/*     */         return;
/*     */       }
/* 138 */     } catch (Exception exception) {
/* 139 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */     
/*     */     try {
/* 143 */       for (byte b = 0; b < players.size(); b++) {
/* 144 */         if (((PlayerCiv)players.get(b)).playerID.equals(SteamMultiManager.playerID)) {
/* 145 */           ((PlayerCiv)players.get(b)).civID = Game.player.iCivID;
/* 146 */           ((PlayerCiv)players.get(b)).inTurnID = getTurnSeed();
/* 147 */           updateCivToAll();
/*     */           
/*     */           return;
/*     */         } 
/*     */       } 
/* 152 */       players.add(new PlayerCiv(Game.player.iCivID, SteamMultiManager.playerID));
/* 153 */       updateCivToAll();
/* 154 */     } catch (Exception exception) {
/* 155 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void updateCivToHost() {
/*     */     try {
/* 161 */       ByteBuffer byteBuffer = ByteBuffer.allocateDirect(M_ReadPacket.BUFFER_SIZE);
/*     */       
/* 163 */       byteBuffer.putInt(M_MessageType.NEW_GAME_SELECT_CIV_TO_HOST.ordinal());
/* 164 */       byteBuffer.putInt(Game.player.iCivID);
/* 165 */       M_Helper.writeStringToBuffer(byteBuffer, SteamMultiManager.playerID.toString());
/*     */       
/* 167 */       byteBuffer.flip();
/*     */       
/* 169 */       int i = SteamMultiManager.steamMatchmaking.getNumLobbyMembers(SteamMultiManager.lobbyData.lobbyID);
/*     */       
/* 171 */       for (byte b = 0; b < i; b++) {
/* 172 */         SteamID steamID = SteamMultiManager.steamMatchmaking.getLobbyMemberByIndex(SteamMultiManager.lobbyData.lobbyID, b);
/*     */         
/* 174 */         if (SteamMultiManager.steamMatchmaking.getLobbyOwner(SteamMultiManager.lobbyData.lobbyID).equals(steamID)) {
/*     */           
/* 176 */           SteamMultiManager.steamNetworking.sendP2PPacket(steamID, byteBuffer, SteamNetworking.P2PSend.Reliable, M_ReadPacket.channelMain);
/*     */           return;
/*     */         } 
/*     */       } 
/* 180 */     } catch (Exception exception) {
/* 181 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void readCivToHost(ByteBuffer paramByteBuffer) {
/*     */     try {
/* 187 */       if (SteamMultiManager.lobbyData.gameStarted) {
/*     */         return;
/*     */       }
/* 190 */     } catch (Exception exception) {
/* 191 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */     
/*     */     try {
/* 195 */       int i = paramByteBuffer.getInt();
/* 196 */       String str = M_Helper.readStringFromBuffer(paramByteBuffer);
/*     */ 
/*     */ 
/*     */       
/* 200 */       if (i <= 0) {
/* 201 */         ArrayList<Integer> arrayList = new ArrayList();
/*     */         
/* 203 */         for (byte b1 = 1; b1 < Game.getCivsSize(); b1++) {
/* 204 */           if (Game.getCiv(b1).getNumOfProvinces() > 0 && (SteamMultiManager.isCoopEnabled() || !isPlayer(b1))) {
/* 205 */             arrayList.add(Integer.valueOf(b1));
/*     */           }
/*     */         } 
/*     */         
/* 209 */         if (!arrayList.isEmpty()) {
/* 210 */           i = ((Integer)arrayList.get(Game.oR.nextInt(arrayList.size()))).intValue();
/*     */         }
/*     */         else {
/*     */           
/* 214 */           i = 0;
/*     */         } 
/* 216 */       } else if (!SteamMultiManager.isCoopEnabled()) {
/*     */         
/* 218 */         for (byte b1 = 0; b1 < players.size(); b1++) {
/* 219 */           if (((PlayerCiv)players.get(b1)).civID == i) {
/* 220 */             ArrayList<Integer> arrayList = new ArrayList();
/*     */             
/* 222 */             for (byte b2 = 1; b2 < Game.getCivsSize(); b2++) {
/* 223 */               if (Game.getCiv(b2).getNumOfProvinces() > 0 && !isPlayer(b2)) {
/* 224 */                 arrayList.add(Integer.valueOf(b2));
/*     */               }
/*     */             } 
/*     */             
/* 228 */             if (!arrayList.isEmpty()) {
/* 229 */               i = ((Integer)arrayList.get(Game.oR.nextInt(arrayList.size()))).intValue();
/*     */               
/*     */               break;
/*     */             } 
/* 233 */             i = 0;
/*     */ 
/*     */             
/*     */             break;
/*     */           } 
/*     */         } 
/*     */       } 
/*     */       
/* 241 */       int j = SteamMultiManager.steamMatchmaking.getNumLobbyMembers(SteamMultiManager.lobbyData.lobbyID);
/*     */       
/* 243 */       for (byte b = 0; b < j; b++) {
/* 244 */         SteamID steamID = SteamMultiManager.steamMatchmaking.getLobbyMemberByIndex(SteamMultiManager.lobbyData.lobbyID, b);
/*     */         
/* 246 */         if (str.equals(steamID.toString())) {
/* 247 */           for (byte b1 = 0; b1 < players.size(); b1++) {
/* 248 */             if (((PlayerCiv)players.get(b1)).playerID.equals(steamID)) {
/* 249 */               ((PlayerCiv)players.get(b1)).civID = i;
/* 250 */               ((PlayerCiv)players.get(b1)).inTurnID = getTurnSeed();
/* 251 */               updateCivToAll();
/*     */               
/*     */               return;
/*     */             } 
/*     */           } 
/* 256 */           players.add(new PlayerCiv(i, steamID));
/* 257 */           updateCivToAll();
/*     */           return;
/*     */         } 
/*     */       } 
/* 261 */     } catch (Exception exception) {
/* 262 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */     
/* 265 */     Game.menuManager.rebuildMultiLobby();
/*     */     
/* 267 */     Game.addSimpleTask(new Game.SimpleTask("rebuildNewGameCiv_MultiLobby")
/*     */         {
/*     */           public void update() {
/* 270 */             Game.menuManager.rebuildNewGameCiv_MultiLobby();
/*     */           }
/*     */         });
/*     */   }
/*     */   
/*     */   public static void updateCivToAll() {
/*     */     try {
/* 277 */       ByteBuffer byteBuffer = ByteBuffer.allocateDirect(M_ReadPacket.BUFFER_SIZE);
/*     */       
/* 279 */       byteBuffer.putInt(M_MessageType.NEW_GAME_SELECT_CIV_TO_ALL.ordinal());
/*     */       int i;
/* 281 */       for (i = 0; i < players.size(); i++) {
/* 282 */         byteBuffer.putInt(((PlayerCiv)players.get(i)).civID);
/* 283 */         M_Helper.writeStringToBuffer(byteBuffer, ((PlayerCiv)players.get(i)).playerID.toString());
/*     */       } 
/*     */       
/* 286 */       byteBuffer.flip();
/*     */       
/* 288 */       i = SteamMultiManager.steamMatchmaking.getNumLobbyMembers(SteamMultiManager.lobbyData.lobbyID);
/*     */       
/* 290 */       for (byte b = 0; b < i; b++) {
/* 291 */         SteamID steamID = SteamMultiManager.steamMatchmaking.getLobbyMemberByIndex(SteamMultiManager.lobbyData.lobbyID, b);
/*     */         
/* 293 */         if (!SteamMultiManager.isPlayer(steamID))
/*     */         {
/* 295 */           SteamMultiManager.steamNetworking.sendP2PPacket(steamID, byteBuffer, SteamNetworking.P2PSend.Reliable, M_ReadPacket.channelMain);
/*     */         }
/*     */       } 
/* 298 */     } catch (Exception exception) {
/* 299 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */     
/* 302 */     Game.menuManager.rebuildMultiLobby();
/*     */     
/* 304 */     if (Game.menuManager.getInMultiLobby()) {
/* 305 */       Game.addSimpleTask(new Game.SimpleTask("rebuildNewGameCiv_MultiLobby")
/*     */           {
/*     */             public void update() {
/* 308 */               Game.menuManager.rebuildNewGameCiv_MultiLobby();
/*     */             }
/*     */           });
/*     */     }
/*     */   }
/*     */   
/*     */   public static void readCivToAll(ByteBuffer paramByteBuffer) {
/*     */     try {
/* 316 */       while (paramByteBuffer.hasRemaining()) {
/* 317 */         int i = paramByteBuffer.getInt();
/* 318 */         String str = M_Helper.readStringFromBuffer(paramByteBuffer);
/*     */ 
/*     */ 
/*     */         
/* 322 */         int j = SteamMultiManager.steamMatchmaking.getNumLobbyMembers(SteamMultiManager.lobbyData.lobbyID);
/*     */         
/* 324 */         for (byte b = 0; b < j; b++) {
/* 325 */           SteamID steamID = SteamMultiManager.steamMatchmaking.getLobbyMemberByIndex(SteamMultiManager.lobbyData.lobbyID, b);
/*     */           
/* 327 */           if (str.equals(steamID.toString())) {
/* 328 */             boolean bool = false;
/*     */             
/* 330 */             for (byte b1 = 0; b1 < players.size(); b1++) {
/* 331 */               if (((PlayerCiv)players.get(b1)).playerID.equals(steamID)) {
/* 332 */                 ((PlayerCiv)players.get(b1)).civID = i;
/* 333 */                 if (((PlayerCiv)players.get(b1)).inTurnID <= 0) {
/* 334 */                   ((PlayerCiv)players.get(b1)).inTurnID = getTurnSeed();
/*     */                 }
/*     */                 
/* 337 */                 if (steamID.equals(SteamMultiManager.playerID)) {
/* 338 */                   updatePlayerCivID(i);
/*     */                 }
/* 340 */                 bool = true;
/*     */                 
/*     */                 break;
/*     */               } 
/*     */             } 
/* 345 */             if (!bool) {
/* 346 */               players.add(new PlayerCiv(i, steamID));
/* 347 */               if (steamID.equals(SteamMultiManager.playerID)) {
/* 348 */                 updatePlayerCivID(i);
/*     */               }
/*     */             } 
/*     */           } 
/*     */         } 
/*     */         
/* 354 */         Game.menuManager.rebuildMultiLobby();
/*     */       } 
/* 356 */     } catch (Exception exception) {
/* 357 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */     
/* 360 */     Game.menuManager.rebuildMultiLobby();
/*     */     
/* 362 */     Game.addSimpleTask(new Game.SimpleTask("rebuildNewGameCiv_MultiLobby")
/*     */         {
/*     */           public void update() {
/* 365 */             Game.menuManager.rebuildNewGameCiv_MultiLobby();
/*     */           }
/*     */         });
/*     */   }
/*     */   
/*     */   public static void updatePlayerCivID(int paramInt) {
/* 371 */     boolean bool = (Game.player.iCivID == 0) ? true : false;
/*     */     
/* 373 */     Game.player.iCivID = paramInt;
/*     */     
/* 375 */     if (bool && Game.getCiv(Game.player.iCivID).getCapitalProvinceID() >= 0) {
/* 376 */       Game.mapCoords.centerToProvinceID(Game.getCiv(Game.player.iCivID).getCapitalProvinceID());
/*     */     }
/*     */     
/* 379 */     Game.menuManager.rebuildMultiLobby();
/*     */     
/* 381 */     Game.addSimpleTask(new Game.SimpleTask("rebuildNewGameCiv_MultiLobby")
/*     */         {
/*     */           public void update() {
/* 384 */             Game.menuManager.rebuildNewGameCiv_MultiLobby();
/*     */           }
/*     */         });
/*     */   }
/*     */ }


/* Location:              C:\Users\User\Desktop\privateleague\test74_multiplayer_ready_meeting_gold_20260612.jar!\aoc\kingdoms\lukasz\jakowski\Steam\Multi\M_Players.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */