/*     */ package aoc.kingdoms.lukasz.jakowski.Steam.Multi;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*     */ import aoc.kingdoms.lukasz.jakowski.Player.Notification.Notification;
/*     */ import aoc.kingdoms.lukasz.map.map.Map_Data;
/*     */ import aoc.kingdoms.lukasz.menu.View;
/*     */ import aoc.kingdoms.lukasz.menus.Multi.MultiLobbyCreate;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.codedisaster.steamworks.SteamID;
/*     */ import com.codedisaster.steamworks.SteamMatchmaking;
/*     */ import com.codedisaster.steamworks.SteamMatchmakingCallback;
/*     */ import com.codedisaster.steamworks.SteamResult;
/*     */ import java.nio.ByteBuffer;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ class null
/*     */   implements SteamMatchmakingCallback
/*     */ {
/*     */   public void onFavoritesListChanged(int paramInt1, int paramInt2, int paramInt3, int paramInt4, int paramInt5, boolean paramBoolean, int paramInt6) {}
/*     */   
/*     */   public void onLobbyInvite(SteamID paramSteamID1, SteamID paramSteamID2, long paramLong) {
/* 222 */     CFG.LOG("onLobbyInvite: , steamIDUser: " + String.valueOf(paramSteamID1) + ", steamIDLobby: " + String.valueOf(paramSteamID2) + ", gameID: " + paramLong);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void onLobbyEnter(SteamID paramSteamID, int paramInt, boolean paramBoolean, SteamMatchmaking.ChatRoomEnterResponse paramChatRoomEnterResponse) {
/* 229 */     CFG.LOG("onLobbyEnter: , steamIDLobby: " + String.valueOf(paramSteamID));
/*     */     
/* 231 */     if (paramChatRoomEnterResponse == SteamMatchmaking.ChatRoomEnterResponse.Success) {
/* 232 */       CFG.LOG(Game.lang.get("SuccessfullyJoinedLobbyWithID") + ": " + Game.lang.get("SuccessfullyJoinedLobbyWithID"));
/*     */ 
/*     */       
/* 235 */       SteamMultiManager.lobbyData.lobbyID = paramSteamID;
/* 236 */       SteamMultiManager.lobbyData.lobbyName = SteamMultiManager.steamMatchmaking.getLobbyData(SteamMultiManager.lobbyData.lobbyID, "name");
/* 237 */       SteamMultiManager.lobbyData.lobbyMapID = SteamMultiManager.steamMatchmaking.getLobbyData(SteamMultiManager.lobbyData.lobbyID, "map_id");
/* 238 */       SteamMultiManager.lobbyData.lobbyScenarioID = SteamMultiManager.steamMatchmaking.getLobbyData(SteamMultiManager.lobbyData.lobbyID, "scenario_id");
/* 239 */       SteamMultiManager.lobbyData.password = SteamMultiManager.steamMatchmaking.getLobbyData(SteamMultiManager.lobbyData.lobbyID, "password");
/* 240 */       SteamMultiManager.lobbyData.gameStarted = SteamMultiManager.steamMatchmaking.getLobbyData(SteamMultiManager.lobbyData.lobbyID, "game_started").equals("1");
/*     */       
/* 242 */       SteamMultiManager.lobbyData.FOG_OF_WAR = SteamMultiManager.steamMatchmaking.getLobbyData(SteamMultiManager.lobbyData.lobbyID, "fog").equals("1");
/*     */       
/*     */       try {
/* 245 */         SteamMultiManager.lobbyData.difficulty = Integer.parseInt(SteamMultiManager.steamMatchmaking.getLobbyData(SteamMultiManager.lobbyData.lobbyID, "difficulty"));
/* 246 */       } catch (Exception exception) {
/* 247 */         CFG.exceptionStack(exception);
/*     */       } 
/*     */       
/* 250 */       SteamMultiManager.lobbyData.lobbyPlayers = SteamMultiManager.steamMatchmaking.getNumLobbyMembers(SteamMultiManager.lobbyData.lobbyID);
/* 251 */       SteamMultiManager.lobbyData.lobbyPlayersMax = SteamMultiManager.steamMatchmaking.getLobbyMemberLimit(SteamMultiManager.lobbyData.lobbyID);
/*     */       
/* 253 */       CFG.LOG("onLobbyEnter: " + Game.lang.get("JoinedLobbyName") + ": " + SteamMultiManager.lobbyData.lobbyName);
/*     */       
/* 255 */       Game.menuManager.addToastGold(Game.lang.get("JoinedLobbyName") + ": " + Game.lang.get("JoinedLobbyName"), Images.v);
/*     */       
/* 257 */       SteamMultiManager.sendLobbyMessage2(SteamMultiManager.lobbyData.lobbyID, " " + Game.lang.get("HasEnteredTheLobby"));
/*     */       
/* 259 */       if (!SteamMultiManager.isHost()) {
/* 260 */         Game.player.iCivID = 0;
/* 261 */         M_Players.updateCivToHost();
/*     */       } 
/*     */     } else {
/*     */       
/* 265 */       CFG.LOG("onLobbyEnter: " + Game.lang.get("FailedToJoinLobby") + ". " + Game.lang.get("Error") + ": " + paramChatRoomEnterResponse.name());
/*     */       
/* 267 */       Game.menuManager.addToast_Error(Game.lang.get("FailedToJoinLobby") + " " + Game.lang.get("FailedToJoinLobby") + ": " + Game.lang.get("Error"), Images.x);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void onLobbyDataUpdate(SteamID paramSteamID1, SteamID paramSteamID2, boolean paramBoolean) {
/* 273 */     CFG.LOG("onLobbyDataUpdate, steamIDLobby: " + String.valueOf(paramSteamID1) + ", steamIDMember: " + String.valueOf(paramSteamID2) + ", success: " + paramBoolean);
/*     */     
/* 275 */     if (paramBoolean) {
/* 276 */       SteamMultiManager.lobbyData.lobbyID = paramSteamID1;
/* 277 */       SteamMultiManager.steamIDMember = paramSteamID2;
/*     */       
/*     */       try {
/* 280 */         if (Game.menuManager.getInMultiLobby()) {
/* 281 */           Game.menuManager.rebuildMultiLobby();
/*     */         }
/* 283 */       } catch (Exception exception) {
/* 284 */         CFG.exceptionStack(exception);
/*     */       } 
/*     */       
/* 287 */       SteamMultiManager.updateIsHost();
/* 288 */       SteamMultiManager.updatePlayerID();
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void onLobbyChatUpdate(SteamID paramSteamID1, SteamID paramSteamID2, SteamID paramSteamID3, SteamMatchmaking.ChatMemberStateChange paramChatMemberStateChange) {
/* 294 */     CFG.LOG("onLobbyChatUpdate, steamIDLobby: " + String.valueOf(paramSteamID1) + ", steamIDUserChanged: " + String.valueOf(paramSteamID2) + ", steamIDMakingChange: " + String.valueOf(paramSteamID3) + ", stateChange: " + paramChatMemberStateChange.name());
/*     */     
/* 296 */     if (paramChatMemberStateChange.equals(SteamMatchmaking.ChatMemberStateChange.Left)) {
/* 297 */       String str1 = SteamMultiManager.steamFriends.getFriendPersonaName(paramSteamID2);
/*     */       
/* 299 */       String str2 = str1 + ": " + str1;
/*     */       
/* 301 */       SteamMultiManager.addLobbyChatMessage(str2);
/* 302 */       if (Game.menuManager.getInMultiLobby()) {
/* 303 */         Game.menuManager.rebuildMultiLobby();
/*     */       }
/* 305 */       else if (Game.menuManager.getInGame() || Game.menuManager.getInGameLegacies()) {
/* 306 */         Game.player.addNotification(new Notification(Notification.Notification_Type.MULTI_CHAT, str2, Images.world, Game_Calendar.TURN_ID, Notification.Notification_BG.NEUTRAL_BG, 0));
/*     */       }
/*     */     
/* 309 */     } else if (paramChatMemberStateChange.equals(SteamMatchmaking.ChatMemberStateChange.Disconnected)) {
/* 310 */       String str1 = SteamMultiManager.steamFriends.getFriendPersonaName(paramSteamID2);
/*     */       
/* 312 */       String str2 = str1 + ": " + str1;
/*     */       
/* 314 */       SteamMultiManager.addLobbyChatMessage(str2);
/* 315 */       if (Game.menuManager.getInMultiLobby()) {
/* 316 */         Game.menuManager.rebuildMultiLobby();
/*     */       }
/* 318 */       else if (Game.menuManager.getInGame() || Game.menuManager.getInGameLegacies()) {
/* 319 */         Game.player.addNotification(new Notification(Notification.Notification_Type.MULTI_CHAT, str2, Images.world, Game_Calendar.TURN_ID, Notification.Notification_BG.NEUTRAL_BG, 0));
/*     */       }
/*     */     
/* 322 */     } else if (paramChatMemberStateChange.equals(SteamMatchmaking.ChatMemberStateChange.Kicked)) {
/* 323 */       String str1 = SteamMultiManager.steamFriends.getFriendPersonaName(paramSteamID2);
/*     */       
/* 325 */       String str2 = str1 + ": " + str1;
/*     */       
/* 327 */       SteamMultiManager.addLobbyChatMessage(str2);
/* 328 */       if (Game.menuManager.getInMultiLobby()) {
/* 329 */         Game.menuManager.rebuildMultiLobby();
/*     */       }
/* 331 */       else if (Game.menuManager.getInGame() || Game.menuManager.getInGameLegacies()) {
/* 332 */         Game.player.addNotification(new Notification(Notification.Notification_Type.MULTI_CHAT, str2, Images.world, Game_Calendar.TURN_ID, Notification.Notification_BG.NEUTRAL_BG, 0));
/*     */       }
/*     */     
/* 335 */     } else if (paramChatMemberStateChange.equals(SteamMatchmaking.ChatMemberStateChange.Banned)) {
/* 336 */       String str1 = SteamMultiManager.steamFriends.getFriendPersonaName(paramSteamID2);
/*     */       
/* 338 */       String str2 = str1 + ": " + str1;
/*     */       
/* 340 */       SteamMultiManager.addLobbyChatMessage(str2);
/* 341 */       if (Game.menuManager.getInMultiLobby()) {
/* 342 */         Game.menuManager.rebuildMultiLobby();
/*     */       }
/* 344 */       else if (Game.menuManager.getInGame() || Game.menuManager.getInGameLegacies()) {
/* 345 */         Game.player.addNotification(new Notification(Notification.Notification_Type.MULTI_CHAT, str2, Images.world, Game_Calendar.TURN_ID, Notification.Notification_BG.NEUTRAL_BG, 0));
/*     */       } 
/*     */     } 
/*     */     
/* 349 */     if (paramChatMemberStateChange.equals(SteamMatchmaking.ChatMemberStateChange.Entered) && 
/* 350 */       SteamMultiManager.isHost()) {
/* 351 */       ByteBuffer byteBuffer = ByteBuffer.allocateDirect(8);
/*     */       
/* 353 */       byteBuffer.putInt(M_MessageType.EMPTY.ordinal());
/* 354 */       byteBuffer.putInt(0);
/*     */       
/* 356 */       byteBuffer.flip();
/*     */       
/* 358 */       SteamMultiManager.sendDataToPlayers_Command(byteBuffer);
/*     */     } 
/*     */ 
/*     */     
/* 362 */     if (Game.menuManager.getInMultiLobby()) {
/* 363 */       Game.menuManager.rebuildMultiLobby();
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void onLobbyChatMessage(SteamID paramSteamID1, SteamID paramSteamID2, SteamMatchmaking.ChatEntryType paramChatEntryType, int paramInt) {
/*     */     try {
/* 370 */       if (paramChatEntryType == SteamMatchmaking.ChatEntryType.Entered) {
/* 371 */         String str = SteamMultiManager.steamFriends.getPersonaName();
/*     */         
/* 373 */         SteamMultiManager.addLobbyChatMessage(str + ": " + str);
/* 374 */         if (Game.menuManager.getInMultiLobby()) {
/* 375 */           Game.menuManager.rebuildMultiLobby();
/*     */         }
/*     */       } 
/*     */       
/* 379 */       if (paramChatEntryType == SteamMatchmaking.ChatEntryType.Disconnected) {
/* 380 */         String str = SteamMultiManager.steamFriends.getPersonaName();
/*     */         
/* 382 */         SteamMultiManager.addLobbyChatMessage(str + ": " + str);
/* 383 */         if (Game.menuManager.getInMultiLobby()) {
/* 384 */           Game.menuManager.rebuildMultiLobby();
/*     */         }
/*     */       } 
/*     */       
/* 388 */       if (paramChatEntryType == SteamMatchmaking.ChatEntryType.ChatMsg) {
/*     */         
/* 390 */         ByteBuffer byteBuffer = ByteBuffer.allocateDirect(4096);
/*     */ 
/*     */         
/* 393 */         SteamMatchmaking.ChatEntry chatEntry = new SteamMatchmaking.ChatEntry();
/*     */ 
/*     */         
/*     */         try {
/* 397 */           int i = SteamMultiManager.steamMatchmaking.getLobbyChatEntry(paramSteamID1, paramInt, chatEntry, byteBuffer);
/*     */           
/* 399 */           if (i > 0) {
/*     */             
/* 401 */             byte[] arrayOfByte = new byte[i];
/* 402 */             byteBuffer.get(arrayOfByte);
/*     */ 
/*     */             
/* 405 */             String str = new String(arrayOfByte);
/*     */ 
/*     */ 
/*     */ 
/*     */             
/* 410 */             if (Game.menuManager.getInMultiLobby() && str.indexOf(M_StartGame.START_GAME) >= 0) {
/* 411 */               M_StartGame.startGameAll();
/*     */               
/* 413 */               SteamMultiManager.lobbyData.password = CFG.extraRandomTag();
/* 414 */               SteamMultiManager.lobbyData.gameStarted = true;
/* 415 */               SteamMultiManager.steamMatchmaking.setLobbyData(paramSteamID1, "game_started", "1");
/* 416 */               SteamMultiManager.steamMatchmaking.setLobbyData(paramSteamID1, "password", SteamMultiManager.lobbyData.password);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */             
/*     */             }
/* 426 */             else if (Game.menuManager.getInMultiLobby()) {
/* 427 */               SteamMultiManager.addLobbyChatMessage(str);
/* 428 */               Game.menuManager.rebuildMultiLobby();
/*     */             } else {
/*     */               
/* 431 */               int j = 0;
/*     */               
/* 433 */               if (str.indexOf(";") > 0) {
/*     */                 try {
/* 435 */                   j = Integer.parseInt(str.substring(0, str.indexOf(';')));
/* 436 */                 } catch (Exception exception) {}
/*     */ 
/*     */ 
/*     */                 
/*     */                 try {
/* 441 */                   str = str.substring(str.indexOf(';') + 1, str.length());
/* 442 */                 } catch (Exception exception) {}
/*     */               } 
/*     */ 
/*     */ 
/*     */               
/* 447 */               if (Game.menuManager.getInGame() || Game.menuManager.getInGameLegacies()) {
/* 448 */                 Game.player.addNotification(new Notification(Notification.Notification_Type.MULTI_CHAT, str, Images.world, Game_Calendar.TURN_ID, Notification.Notification_BG.NEUTRAL_BG, j));
/*     */               }
/*     */             }
/*     */           
/*     */           } else {
/*     */             
/* 454 */             Game.menuManager.addToast_Error("No chat message retrieved or invalid chat ID.");
/*     */           } 
/* 456 */         } catch (Exception exception) {
/* 457 */           CFG.exceptionStack(exception);
/*     */         } 
/*     */       } else {
/*     */         
/* 461 */         Game.menuManager.addToast_Error("Received a non-chat message: " + String.valueOf(paramChatEntryType));
/*     */       } 
/* 463 */     } catch (Exception exception) {
/* 464 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void onLobbyGameCreated(SteamID paramSteamID1, SteamID paramSteamID2, int paramInt, short paramShort) {
/* 470 */     CFG.LOG("onLobbyGameCreated, steamIDLobby: " + String.valueOf(paramSteamID1) + ", steamIDGameServer: " + paramSteamID2.getAccountID() + ", IP: " + paramInt + ", Port: " + paramShort);
/*     */     
/* 472 */     String str = Game.lang.get("LobbyCreated") + ", LobbyID: " + Game.lang.get("LobbyCreated");
/*     */     
/* 474 */     SteamMultiManager.addLobbyChatMessage(str);
/* 475 */     if (Game.menuManager.getInMultiLobby()) {
/* 476 */       Game.menuManager.rebuildMultiLobby();
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void onLobbyMatchList(int paramInt) {
/* 482 */     CFG.LOG("onLobbyMatchList, lobbiesMatching: " + paramInt);
/*     */     
/*     */     try {
/* 485 */       SteamMultiManager.lobbiesList.clear();
/*     */       
/* 487 */       for (byte b = 0; b < paramInt; b++) {
/* 488 */         SteamMultiManager.Lobby_MultiData lobby_MultiData = new SteamMultiManager.Lobby_MultiData();
/*     */         
/* 490 */         lobby_MultiData.lobbyID = SteamMultiManager.steamMatchmaking.getLobbyByIndex(b);
/* 491 */         lobby_MultiData.lobbyName = SteamMultiManager.steamMatchmaking.getLobbyData(lobby_MultiData.lobbyID, "name");
/* 492 */         lobby_MultiData.lobbyMapID = SteamMultiManager.steamMatchmaking.getLobbyData(lobby_MultiData.lobbyID, "map_id");
/* 493 */         lobby_MultiData.lobbyScenarioID = SteamMultiManager.steamMatchmaking.getLobbyData(lobby_MultiData.lobbyID, "scenario_id");
/* 494 */         lobby_MultiData.password = SteamMultiManager.steamMatchmaking.getLobbyData(lobby_MultiData.lobbyID, "password");
/* 495 */         lobby_MultiData.gameStarted = SteamMultiManager.steamMatchmaking.getLobbyData(lobby_MultiData.lobbyID, "game_started").equals("1");
/*     */         
/* 497 */         lobby_MultiData.lobbyPlayers = SteamMultiManager.steamMatchmaking.getNumLobbyMembers(lobby_MultiData.lobbyID);
/* 498 */         lobby_MultiData.lobbyPlayersMax = SteamMultiManager.steamMatchmaking.getLobbyMemberLimit(lobby_MultiData.lobbyID);
/*     */         
/* 500 */         SteamMultiManager.lobbiesList.add(lobby_MultiData);
/*     */       } 
/*     */       
/* 503 */       if (Game.menuManager.getInMultiGames()) {
/* 504 */         Game.menuManager.setViewIDWithoutAnimation(View.MULTIPLAYER);
/*     */       }
/* 506 */     } catch (Exception exception) {
/* 507 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void onLobbyKicked(SteamID paramSteamID1, SteamID paramSteamID2, boolean paramBoolean) {
/* 513 */     CFG.LOG("onLobbyKicked, steamIDLobby: " + String.valueOf(paramSteamID1) + ", steamIDAdmin: " + String.valueOf(paramSteamID2) + ", kickedDueToDisconnect: " + paramBoolean);
/*     */     
/* 515 */     Game.menuManager.addToast_Error("KickedFromTheLobby", Images.x);
/*     */   }
/*     */ 
/*     */   
/*     */   public void onLobbyCreated(SteamResult paramSteamResult, SteamID paramSteamID) {
/* 520 */     CFG.LOG("onLobbyCreated, steamIDLobby: " + String.valueOf(paramSteamID) + ", result: " + paramSteamResult.name());
/*     */     
/* 522 */     Game.menuManager.addToastGold(Game.lang.get("Result") + ": " + Game.lang.get("Result"), Images.settings);
/*     */     
/* 524 */     if (paramSteamResult == SteamResult.OK) {
/* 525 */       SteamMultiManager.lobbyData.lobbyID = paramSteamID;
/*     */       
/* 527 */       SteamMultiManager.steamMatchmaking.setLobbyData(paramSteamID, "name", MultiLobbyCreate.sName);
/* 528 */       SteamMultiManager.steamMatchmaking.setLobbyData(paramSteamID, "map_id", ((Map_Data)Game.map.lMaps.get(Game.map.iActiveMapID)).Folder);
/* 529 */       SteamMultiManager.steamMatchmaking.setLobbyData(paramSteamID, "scenario_id", Game.mapScenarios.lScenarios_TagsList.get(Game.scenarioID));
/* 530 */       SteamMultiManager.steamMatchmaking.setLobbyData(paramSteamID, "password", MultiLobbyCreate.password);
/* 531 */       SteamMultiManager.steamMatchmaking.setLobbyData(paramSteamID, "game_started", "0");
/*     */ 
/*     */       
/* 534 */       SteamMultiManager.lobbyData.lobbyName = MultiLobbyCreate.sName;
/* 535 */       SteamMultiManager.lobbyData.lobbyMapID = ((Map_Data)Game.map.lMaps.get(Game.map.iActiveMapID)).Folder;
/* 536 */       SteamMultiManager.lobbyData.lobbyScenarioID = Game.mapScenarios.lScenarios_TagsList.get(Game.scenarioID);
/* 537 */       SteamMultiManager.lobbyData.password = MultiLobbyCreate.password;
/*     */       
/* 539 */       SteamMultiManager.steamMatchmaking.setLobbyData(paramSteamID, "fog", Game.FOG_OF_WAR ? "1" : "0");
/* 540 */       SteamMultiManager.steamMatchmaking.setLobbyData(paramSteamID, "difficulty", "" + Game.difficultyID);
/*     */ 
/*     */       
/* 543 */       M_Players.players.clear();
/* 544 */       M_Players.players.add(new M_Players.PlayerCiv(Game.player.iCivID, SteamMultiManager.playerID));
/*     */       
/* 546 */       M_Players.updateCivToAll();
/*     */     } else {
/*     */       
/* 549 */       Game.menuManager.addToast_Error(Game.lang.get("CreateLobby") + ": " + Game.lang.get("CreateLobby") + ": " + Game.lang.get("Result"), Images.x);
/* 550 */       Game.menuManager.setViewID(View.MULTIPLAYER);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void onFavoritesListAccountsUpdated(SteamResult paramSteamResult) {
/* 556 */     CFG.LOG("onFavoritesListAccountsUpdated, result: " + paramSteamResult.toString());
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\Steam\Multi\SteamMultiManager$3.class
 * Java compiler version: 23 (67.0)
 * JD-Core Version:       1.1.3
 */