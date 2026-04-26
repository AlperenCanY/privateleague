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
/*  30 */       this.inTurnID = Game_Calendar.TURN_ID;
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
/* 188 */     Game.menuManager.rebuildMultiLobby();
/*     */     
/* 190 */     Game.addSimpleTask(new Game.SimpleTask("rebuildNewGameCiv_MultiLobby")
/*     */         {
/*     */           public void update() {
/* 193 */             Game.menuManager.rebuildNewGameCiv_MultiLobby();
/*     */           }
/*     */         });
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
/* 225 */     Game.menuManager.rebuildMultiLobby();
/*     */     
/* 227 */     if (Game.menuManager.getInMultiLobby()) {
/* 228 */       Game.addSimpleTask(new Game.SimpleTask("rebuildNewGameCiv_MultiLobby")
/*     */           {
/*     */             public void update() {
/* 231 */               Game.menuManager.rebuildNewGameCiv_MultiLobby();
/*     */             }
/*     */           });
/*     */     }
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
/*     */                 
/* 257 */                 if (playerID.equals(SteamMultiManager.playerID)) {
/* 258 */                   updatePlayerCivID(civID);
/*     */                 }
/* 260 */                 updated = true;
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
/* 274 */         Game.menuManager.rebuildMultiLobby();
/*     */       } 
/* 276 */     } catch (Exception ex) {
/* 277 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */     
/* 280 */     Game.menuManager.rebuildMultiLobby();
/*     */     
/* 282 */     Game.addSimpleTask(new Game.SimpleTask("rebuildNewGameCiv_MultiLobby")
/*     */         {
/*     */           public void update() {
/* 285 */             Game.menuManager.rebuildNewGameCiv_MultiLobby();
/*     */           }
/*     */         });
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
/* 299 */     Game.menuManager.rebuildMultiLobby();
/*     */     
/* 301 */     Game.addSimpleTask(new Game.SimpleTask("rebuildNewGameCiv_MultiLobby")
/*     */         {
/*     */           public void update() {
/* 304 */             Game.menuManager.rebuildNewGameCiv_MultiLobby();
/*     */           }
/*     */         });
/*     */   }
/*     */   public static int removePlayer(SteamID playerID) {
/*     */     try {
/*     */       for (int i = players.size() - 1; i >= 0; i--) {
/*     */         if (((PlayerCiv)players.get(i)).playerID.toString().equals(playerID.toString())) {
/*     */           int civID = ((PlayerCiv)players.get(i)).civID;
/*     */           players.remove(i);
/*     */           return civID;
/*     */         }
/*     */       }
/*     */     } catch (Exception ex) {
/*     */       CFG.exceptionStack(ex);
/*     */     }
/*     */     return 0;
/*     */   }
/*     */   
/*     */   public static void rebuildLobbyPlayersOnly() {
/*     */     try {
/*     */       for (int i = players.size() - 1; i >= 0; i--) {
/*     */         boolean found = false;
/*     */         int numPlayers = SteamMultiManager.steamMatchmaking.getNumLobbyMembers(SteamMultiManager.lobbyData.lobbyID);
/*     */         for (int j = 0; j < numPlayers; j++) {
/*     */           SteamID playerID = SteamMultiManager.steamMatchmaking.getLobbyMemberByIndex(SteamMultiManager.lobbyData.lobbyID, j);
/*     */           if (((PlayerCiv)players.get(i)).playerID.toString().equals(playerID.toString())) {
/*     */             found = true;
/*     */             break;
/*     */           }
/*     */         }
/*     */         if (!found) players.remove(i);
/*     */       }
/*     */     } catch (Exception ex) {
/*     */       CFG.exceptionStack(ex);
/*     */     }
/*     */   }/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\Steam\Multi\M_Players.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */