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
/*  22 */     public int inTurnID = 1;
/*     */     
/*     */     public PlayerCiv() {}
/*     */     
/*     */     public PlayerCiv(int civID, SteamID playerID) {
/*  27 */       this.civID = civID;
/*  28 */       this.playerID = playerID;
/*     */       
/*  30 */       this.inTurnID = M_Players.getTurnSeed();
/*     */     }
/*     */   }
/*     */   
/*     */   public static PlayerCiv getPlayerBySteamID(SteamID playerID) {
/*  35 */     for (int i = 0; i < players.size(); i++) {
/*  36 */       if (((PlayerCiv)players.get(i)).playerID.equals(playerID)) {
/*  37 */         return players.get(i);
/*     */       }
/*     */     } 
/*  40 */     return null;
/*     */   }
/*     */   
/*     */   public static PlayerCiv getPlayerBySteamIDString(String playerID) {
/*  44 */     for (int i = 0; i < players.size(); i++) {
/*  45 */       if (playerID.equals(((PlayerCiv)players.get(i)).playerID.toString())) {
/*  46 */         return players.get(i);
/*     */       }
/*     */     } 
/*  49 */     return null;
/*     */   }
/*     */   
/*     */   public static void updatePlayerTurn(SteamID playerID, int turnID) {
/*  53 */     PlayerCiv player = getPlayerBySteamID(playerID);
/*  54 */     if (player != null) {
/*  55 */       player.inTurnID = turnID;
/*     */     }
/*     */   }
/*     */   
/*     */   public static void updatePlayerTurn(String playerID, int turnID) {
/*  60 */     PlayerCiv player = getPlayerBySteamIDString(playerID);
/*  61 */     if (player != null) {
/*  62 */       player.inTurnID = turnID;
/*     */     }
/*     */   }
/*     */   
/*     */   public static void syncLocalTurnRecord() {
/*  67 */     updatePlayerTurn(SteamMultiManager.playerID, getTurnSeed());
/*     */   }
/*     */   
/*     */   public static void syncHostShadowTurn(int turnID) {
/*  71 */     if (SteamMultiManager.lobbyData == null || SteamMultiManager.lobbyData.lobbyID == null || SteamMultiManager.steamMatchmaking == null) {
/*     */       return;
/*     */     }
/*  74 */     try {
/*  75 */       SteamID hostID = SteamMultiManager.steamMatchmaking.getLobbyOwner(SteamMultiManager.lobbyData.lobbyID);
/*  76 */       updatePlayerTurn(hostID, turnID);
/*  77 */     } catch (Exception ex) {
/*  78 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void seedAllPlayerTurns(int turnID) {
/*  83 */     for (int i = 0; i < players.size(); i++) {
/*  84 */       if (((PlayerCiv)players.get(i)).inTurnID <= 0) {
/*  85 */         ((PlayerCiv)players.get(i)).inTurnID = turnID;
/*     */       }
/*     */     } 
/*     */   }
/*     */   
/*     */   public static String playerDate(int civID) {
/*  35 */     if (civID == Game.player.iCivID) {
/*  36 */       return "" + Game_Calendar.getCurrentDate();
/*     */     }
/*     */     
/*  39 */     for (int a = 0; a < players.size(); a++) {
/*  40 */       if (((PlayerCiv)players.get(a)).civID == civID) {
/*  41 */         return Game_Calendar.getDate_ByTurnID(((PlayerCiv)players.get(a)).inTurnID);
/*     */       }
/*     */     } 
/*     */     
/*  45 */     return "---";
/*     */   }
/*     */   
/*     */   private static void safeRebuildMultiLobby() {
/*     */     try {
/*     */       if (Game.menuManager.getInMultiLobby()) {
/*     */         Game.menuManager.rebuildMultiLobby();
/*     */       }
/*     */     } catch (Exception ex) {
/*     */       CFG.exceptionStack(ex);
/*     */     }
/*     */   }
/*     */   
/*     */   private static void safeRebuildNewGameCiv_MultiLobby() {
/*     */     try {
/*     */       if (Game.menuManager.getInMultiLobby()) {
/*     */         Game.addSimpleTask(new Game.SimpleTask("rebuildNewGameCiv_MultiLobby")
/*     */             {
/*     */               public void update() {
/*     */                 Game.menuManager.rebuildNewGameCiv_MultiLobby();
/*     */               }
/*     */             });
/*     */       }
/*     */     } catch (Exception ex) {
/*     */       CFG.exceptionStack(ex);
/*     */     }
/*     */   }
/*     */   
/*     */   public static boolean isPlayer(int civID) {
/*  49 */     for (int a = 0; a < players.size(); a++) {
/*  50 */       if (((PlayerCiv)players.get(a)).civID == civID) {
/*  51 */         return true;
/*     */       }
/*     */     } 
/*     */     
/*  55 */     return false;
/*     */   }
/*     */   
/*     */   public static boolean removePlayer(SteamID playerID) {
/*     */     try {
/*     */       for (int a = players.size() - 1; a >= 0; a--) {
/*     */         if (((PlayerCiv)players.get(a)).playerID.equals(playerID)) {
/*     */           players.remove(a);
/*     */           return true;
/*     */         } 
/*     */       } 
/*     */     } catch (Exception ex) {
/*     */       CFG.exceptionStack(ex);
/*     */     } 
/*     */     
/*     */     return false;
/*     */   }
/*     */   
/*     */   public static void updateHostCiv() {
/*     */     try {
/*  60 */       if (SteamMultiManager.lobbyData.gameStarted) {
/*     */         return;
/*     */       }
/*  63 */     } catch (Exception ex) {
/*  64 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */     
/*     */     try {
/*  68 */       for (int a = 0; a < players.size(); a++) {
/*  69 */         if (((PlayerCiv)players.get(a)).playerID.equals(SteamMultiManager.playerID)) {
/*  70 */           ((PlayerCiv)players.get(a)).civID = Game.player.iCivID;
/*  71 */           ((PlayerCiv)players.get(a)).inTurnID = getTurnSeed();
/*  71 */           updateCivToAll();
/*     */           
/*     */           return;
/*     */         } 
/*     */       } 
/*  76 */       players.add(new PlayerCiv(Game.player.iCivID, SteamMultiManager.playerID));
/*  77 */       updateCivToAll();
/*  78 */     } catch (Exception ex) {
/*  79 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void updateCivToHost() {
/*     */     try {
/*  85 */       ByteBuffer buffer = ByteBuffer.allocateDirect(M_ReadPacket.BUFFER_SIZE);
/*     */       
/*  87 */       buffer.putInt(M_MessageType.NEW_GAME_SELECT_CIV_TO_HOST.ordinal());
/*  88 */       buffer.putInt(Game.player.iCivID);
/*  89 */       M_Helper.writeStringToBuffer(buffer, SteamMultiManager.playerID.toString());
/*     */       
/*  91 */       buffer.flip();
/*     */       
/*  93 */       int numPlayers = SteamMultiManager.steamMatchmaking.getNumLobbyMembers(SteamMultiManager.lobbyData.lobbyID);
/*     */       
/*  95 */       for (int i = 0; i < numPlayers; i++) {
/*  96 */         SteamID playerID = SteamMultiManager.steamMatchmaking.getLobbyMemberByIndex(SteamMultiManager.lobbyData.lobbyID, i);
/*     */         
/*  98 */         if (SteamMultiManager.steamMatchmaking.getLobbyOwner(SteamMultiManager.lobbyData.lobbyID).equals(playerID)) {
/*     */           
/* 100 */           SteamMultiManager.steamNetworking.sendP2PPacket(playerID, buffer, SteamNetworking.P2PSend.Reliable, M_ReadPacket.channelMain);
/*     */           return;
/*     */         } 
/*     */       } 
/* 104 */     } catch (Exception ex) {
/* 105 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void readCivToHost(ByteBuffer buffer) {
/*     */     if (HotJoinManager.isInProgress()) {
/*     */       try {
/*     */         int civID = buffer.getInt();
/*     */         String sPlayerID = M_Helper.readStringFromBuffer(buffer);
/*     */         HotJoinManager.handleLobbyCountrySelectionRequest(civID, sPlayerID);
/*     */       } catch (Exception ex) {
/*     */         CFG.exceptionStack(ex);
/*     */       } 
/*     */       return;
/*     */     }
/*     */     try {
/* 111 */       if (SteamMultiManager.lobbyData.gameStarted) {
/*     */         return;
/*     */       }
/* 114 */     } catch (Exception ex) {
/* 115 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */     
/*     */     try {
/* 119 */       int civID = buffer.getInt();
/* 120 */       String sPlayerID = M_Helper.readStringFromBuffer(buffer);
/*     */ 
/*     */ 
/*     */       
/* 124 */       if (civID <= 0) {
/* 125 */         List<Integer> possibleCivs = new ArrayList<>();
/*     */         
/* 127 */         for (int j = 1; j < Game.getCivsSize(); j++) {
/* 128 */           if (Game.getCiv(j).getNumOfProvinces() > 0 && !isPlayer(j)) {
/* 129 */             possibleCivs.add(Integer.valueOf(j));
/*     */           }
/*     */         } 
/*     */         
/* 133 */         if (!possibleCivs.isEmpty()) {
/* 134 */           civID = ((Integer)possibleCivs.get(Game.oR.nextInt(possibleCivs.size()))).intValue();
/*     */         }
/*     */         else {
/*     */           
/* 138 */           civID = 0;
/*     */         } 
/*     */       } else {
/*     */         
/* 142 */         for (int j = 0; j < players.size(); j++) {
/* 143 */           if (((PlayerCiv)players.get(j)).civID == civID) {
/* 144 */             List<Integer> possibleCivs = new ArrayList<>();
/*     */             
/* 146 */             for (int k = 1; k < Game.getCivsSize(); k++) {
/* 147 */               if (Game.getCiv(k).getNumOfProvinces() > 0 && !isPlayer(k)) {
/* 148 */                 possibleCivs.add(Integer.valueOf(k));
/*     */               }
/*     */             } 
/*     */             
/* 152 */             if (!possibleCivs.isEmpty()) {
/* 153 */               civID = ((Integer)possibleCivs.get(Game.oR.nextInt(possibleCivs.size()))).intValue();
/*     */               
/*     */               break;
/*     */             } 
/* 157 */             civID = 0;
/*     */ 
/*     */             
/*     */             break;
/*     */           } 
/*     */         } 
/*     */       } 
/*     */       
/* 165 */       int numPlayers = SteamMultiManager.steamMatchmaking.getNumLobbyMembers(SteamMultiManager.lobbyData.lobbyID);
/*     */       
/* 167 */       for (int i = 0; i < numPlayers; i++) {
/* 168 */         SteamID playerID = SteamMultiManager.steamMatchmaking.getLobbyMemberByIndex(SteamMultiManager.lobbyData.lobbyID, i);
/*     */         
/* 170 */         if (sPlayerID.equals(playerID.toString())) {
/* 171 */           for (int a = 0; a < players.size(); a++) {
/* 172 */             if (((PlayerCiv)players.get(a)).playerID.equals(playerID)) {
/* 173 */               ((PlayerCiv)players.get(a)).civID = civID;
/* 174 */               ((PlayerCiv)players.get(a)).inTurnID = getTurnSeed();
/* 174 */               updateCivToAll();
/*     */               
/*     */               return;
/*     */             } 
/*     */           } 
/* 179 */           players.add(new PlayerCiv(civID, playerID));
/* 180 */           updateCivToAll();
/*     */           return;
/*     */         } 
/*     */       } 
/* 184 */     } catch (Exception ex) {
/* 185 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */     
/* 188 */     safeRebuildMultiLobby();
/*     */     
/* 190 */     safeRebuildNewGameCiv_MultiLobby();
/*     */   }
/*     */   
/*     */   public static void updateCivToAll() {
/*     */     try {
/* 200 */       ByteBuffer buffer = ByteBuffer.allocateDirect(M_ReadPacket.BUFFER_SIZE);
/*     */       
/* 202 */       buffer.putInt(M_MessageType.NEW_GAME_SELECT_CIV_TO_ALL.ordinal());
/*     */       
/* 204 */       for (int a = 0; a < players.size(); a++) {
/* 205 */         buffer.putInt(((PlayerCiv)players.get(a)).civID);
/* 206 */         M_Helper.writeStringToBuffer(buffer, ((PlayerCiv)players.get(a)).playerID.toString());
/*     */       } 
/*     */       
/* 209 */       buffer.flip();
/*     */       
/* 211 */       int numPlayers = SteamMultiManager.steamMatchmaking.getNumLobbyMembers(SteamMultiManager.lobbyData.lobbyID);
/*     */       
/* 213 */       for (int i = 0; i < numPlayers; i++) {
/* 214 */         SteamID playerID = SteamMultiManager.steamMatchmaking.getLobbyMemberByIndex(SteamMultiManager.lobbyData.lobbyID, i);
/*     */         
/* 216 */         if (!SteamMultiManager.isPlayer(playerID))
/*     */         {
/* 218 */           SteamMultiManager.steamNetworking.sendP2PPacket(playerID, buffer, SteamNetworking.P2PSend.Reliable, M_ReadPacket.channelMain);
/*     */         }
/*     */       } 
/* 221 */     } catch (Exception ex) {
/* 222 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */     
/* 225 */     safeRebuildMultiLobby();
/*     */     
/* 227 */     safeRebuildNewGameCiv_MultiLobby();
/*     */   }
/*     */   
/*     */   public static void readCivToAll(ByteBuffer buffer) {
/*     */     try {
/* 239 */       while (buffer.hasRemaining()) {
/* 240 */         int civID = buffer.getInt();
/* 241 */         String sPlayerID = M_Helper.readStringFromBuffer(buffer);
/*     */ 
/*     */ 
/*     */         
/* 245 */         int numPlayers = SteamMultiManager.steamMatchmaking.getNumLobbyMembers(SteamMultiManager.lobbyData.lobbyID);
/*     */         
/* 247 */         for (int i = 0; i < numPlayers; i++) {
/* 248 */           SteamID playerID = SteamMultiManager.steamMatchmaking.getLobbyMemberByIndex(SteamMultiManager.lobbyData.lobbyID, i);
/*     */           
/* 250 */           if (sPlayerID.equals(playerID.toString())) {
/* 251 */             boolean updated = false;
/*     */             
/* 253 */             for (int a = 0; a < players.size(); a++) {
/* 254 */               if (((PlayerCiv)players.get(a)).playerID.equals(playerID)) {
/* 255 */                 ((PlayerCiv)players.get(a)).civID = civID;
/* 256 */                 if (((PlayerCiv)players.get(a)).inTurnID <= 0) {
/* 257 */                   ((PlayerCiv)players.get(a)).inTurnID = getTurnSeed();
/*     */                 }
/*     */                 
/* 260 */                 if (playerID.equals(SteamMultiManager.playerID)) {
/* 261 */                   updatePlayerCivID(civID);
/*     */                 }
/* 263 */                 updated = true;
/*     */                 
/*     */                 break;
/*     */               } 
/*     */             } 
/* 265 */             if (!updated) {
/* 266 */               players.add(new PlayerCiv(civID, playerID));
/* 267 */               if (playerID.equals(SteamMultiManager.playerID)) {
/* 268 */                 updatePlayerCivID(civID);
/*     */               }
/*     */             } 
/*     */           } 
/*     */         } 
/*     */         
/* 274 */         safeRebuildMultiLobby();
/*     */       } 
/* 276 */     } catch (Exception ex) {
/* 277 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */     
/* 280 */     safeRebuildMultiLobby();
/*     */     
/* 282 */     safeRebuildNewGameCiv_MultiLobby();
/*     */   }
/*     */   
/*     */   public static void updatePlayerCivID(int civID) {
/* 291 */     boolean center = (Game.player.iCivID == 0);
/*     */     
/* 293 */     Game.player.iCivID = civID;
/*     */     
/* 295 */     if (center && Game.getCiv(Game.player.iCivID).getCapitalProvinceID() >= 0) {
/* 296 */       Game.mapCoords.centerToProvinceID(Game.getCiv(Game.player.iCivID).getCapitalProvinceID());
/*     */     }
/*     */     
/* 299 */     safeRebuildMultiLobby();
/*     */     
/* 301 */     safeRebuildNewGameCiv_MultiLobby();
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\Steam\Multi\M_Players.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */
