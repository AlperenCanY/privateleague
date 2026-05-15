/*     */ package aoc.kingdoms.lukasz.jakowski.Steam.Multi;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*     */ import aoc.kingdoms.lukasz.jakowski.Player.Notification.Notification;
/*     */ import aoc.kingdoms.lukasz.map.map.Map_Data;
/*     */ import aoc.kingdoms.lukasz.menu.View;
/*     */ import aoc.kingdoms.lukasz.menus.Multi.MultiGames;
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
/* 247 */     CFG.LOG("onLobbyInvite: , steamIDUser: " + String.valueOf(paramSteamID1) + ", steamIDLobby: " + String.valueOf(paramSteamID2) + ", gameID: " + paramLong);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void onLobbyEnter(SteamID paramSteamID, int paramInt, boolean paramBoolean, SteamMatchmaking.ChatRoomEnterResponse paramChatRoomEnterResponse) {
/* 254 */     CFG.LOG("onLobbyEnter: , steamIDLobby: " + String.valueOf(paramSteamID));
/*     */     
/* 256 */     if (paramChatRoomEnterResponse == SteamMatchmaking.ChatRoomEnterResponse.Success) {
/* 257 */       CFG.LOG(Game.lang.get("SuccessfullyJoinedLobbyWithID") + ": " + Game.lang.get("SuccessfullyJoinedLobbyWithID"));
/*     */ 
/*     */       
/* 260 */       SteamMultiManager.refreshLobbyData(paramSteamID);
/*     */       
/* 262 */       CFG.LOG("onLobbyEnter: " + Game.lang.get("JoinedLobbyName") + ": " + SteamMultiManager.lobbyData.lobbyName);
/*     */       
/* 264 */       Game.menuManager.addToastGold(Game.lang.get("JoinedLobbyName") + ": " + Game.lang.get("JoinedLobbyName"), Images.v);
/*     */       
/* 266 */       SteamMultiManager.sendLobbyMessage2(SteamMultiManager.lobbyData.lobbyID, " " + Game.lang.get("HasEnteredTheLobby"));
/*     */       
/* 268 */       if (!SteamMultiManager.isHost()) {
/* 269 */         Game.player.iCivID = 0;
/* 270 */         M_Players.updateCivToHost();
/* 271 */         if (SteamMultiManager.hotJoinJoinRequestPending && SteamMultiManager.lobbyData.saveKey != null && SteamMultiManager.lobbyData.saveKey.length() > 0) {
/* 272 */           SteamMultiManager.hotJoinJoinRequestPending = false;
/* 273 */           M_HotJoinSnapshot.requestSnapshot(SteamMultiManager.lobbyData.saveKey);
/*     */         } 
/*     */       } 
/*     */     } else {
/*     */       
/* 278 */       CFG.LOG("onLobbyEnter: " + Game.lang.get("FailedToJoinLobby") + ". " + Game.lang.get("Error") + ": " + paramChatRoomEnterResponse.name());
/*     */       
/* 280 */       Game.menuManager.addToast_Error(Game.lang.get("FailedToJoinLobby") + " " + Game.lang.get("FailedToJoinLobby") + ": " + Game.lang.get("FailedToJoinLobby"), Images.x);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void onLobbyDataUpdate(SteamID paramSteamID1, SteamID paramSteamID2, boolean paramBoolean) {
/* 286 */     CFG.LOG("onLobbyDataUpdate, steamIDLobby: " + String.valueOf(paramSteamID1) + ", steamIDMember: " + String.valueOf(paramSteamID2) + ", success: " + paramBoolean);
/*     */     
/* 288 */     if (paramBoolean) {
/* 289 */       SteamMultiManager.refreshLobbyData(paramSteamID1);
/* 290 */       SteamMultiManager.steamIDMember = paramSteamID2;
/*     */       
/*     */       try {
/* 293 */         if (Game.menuManager.getInMultiLobby()) {
/* 294 */           Game.menuManager.rebuildMultiLobby();
/* 295 */           Game.menuManager.rebuildNewGameCiv_MultiLobby();
/*     */         } 
/* 297 */       } catch (Exception exception) {
/* 298 */         CFG.exceptionStack(exception);
/*     */       } 
/*     */       
/* 301 */       SteamMultiManager.updateIsHost();
/* 302 */       SteamMultiManager.updatePlayerID();
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void onLobbyChatUpdate(SteamID paramSteamID1, SteamID paramSteamID2, SteamID paramSteamID3, SteamMatchmaking.ChatMemberStateChange paramChatMemberStateChange) {
/* 308 */     CFG.LOG("onLobbyChatUpdate, steamIDLobby: " + String.valueOf(paramSteamID1) + ", steamIDUserChanged: " + String.valueOf(paramSteamID2) + ", steamIDMakingChange: " + String.valueOf(paramSteamID3) + ", stateChange: " + paramChatMemberStateChange.name());
/*     */     
/* 310 */     if (paramChatMemberStateChange.equals(SteamMatchmaking.ChatMemberStateChange.Left)) {
/* 311 */       String str1 = SteamMultiManager.steamFriends.getFriendPersonaName(paramSteamID2);
/*     */       
/* 313 */       String str2 = str1 + ": " + str1;
/*     */       
/* 315 */       SteamMultiManager.addLobbyChatMessage(str2);
/* 316 */       if (Game.menuManager.getInMultiLobby()) {
/* 317 */         Game.menuManager.rebuildMultiLobby();
/*     */       }
/* 319 */       else if (Game.menuManager.getInGame() || Game.menuManager.getInGameLegacies()) {
/* 320 */         Game.player.addNotification(new Notification(Notification.Notification_Type.MULTI_CHAT, str2, Images.world, Game_Calendar.TURN_ID, Notification.Notification_BG.NEUTRAL_BG, 0));
/*     */       }
/*     */     
/* 323 */     } else if (paramChatMemberStateChange.equals(SteamMatchmaking.ChatMemberStateChange.Disconnected)) {
/* 324 */       String str1 = SteamMultiManager.steamFriends.getFriendPersonaName(paramSteamID2);
/*     */       
/* 326 */       String str2 = str1 + ": " + str1;
/*     */       
/* 328 */       SteamMultiManager.addLobbyChatMessage(str2);
/* 329 */       if (Game.menuManager.getInMultiLobby()) {
/* 330 */         Game.menuManager.rebuildMultiLobby();
/*     */       }
/* 332 */       else if (Game.menuManager.getInGame() || Game.menuManager.getInGameLegacies()) {
/* 333 */         Game.player.addNotification(new Notification(Notification.Notification_Type.MULTI_CHAT, str2, Images.world, Game_Calendar.TURN_ID, Notification.Notification_BG.NEUTRAL_BG, 0));
/*     */       }
/*     */     
/* 336 */     } else if (paramChatMemberStateChange.equals(SteamMatchmaking.ChatMemberStateChange.Kicked)) {
/* 337 */       String str1 = SteamMultiManager.steamFriends.getFriendPersonaName(paramSteamID2);
/*     */       
/* 339 */       String str2 = str1 + ": " + str1;
/*     */       
/* 341 */       SteamMultiManager.addLobbyChatMessage(str2);
/* 342 */       if (Game.menuManager.getInMultiLobby()) {
/* 343 */         Game.menuManager.rebuildMultiLobby();
/*     */       }
/* 345 */       else if (Game.menuManager.getInGame() || Game.menuManager.getInGameLegacies()) {
/* 346 */         Game.player.addNotification(new Notification(Notification.Notification_Type.MULTI_CHAT, str2, Images.world, Game_Calendar.TURN_ID, Notification.Notification_BG.NEUTRAL_BG, 0));
/*     */       }
/*     */     
/* 349 */     } else if (paramChatMemberStateChange.equals(SteamMatchmaking.ChatMemberStateChange.Banned)) {
/* 350 */       String str1 = SteamMultiManager.steamFriends.getFriendPersonaName(paramSteamID2);
/*     */       
/* 352 */       String str2 = str1 + ": " + str1;
/*     */       
/* 354 */       SteamMultiManager.addLobbyChatMessage(str2);
/* 355 */       if (Game.menuManager.getInMultiLobby()) {
/* 356 */         Game.menuManager.rebuildMultiLobby();
/*     */       }
/* 358 */       else if (Game.menuManager.getInGame() || Game.menuManager.getInGameLegacies()) {
/* 359 */         Game.player.addNotification(new Notification(Notification.Notification_Type.MULTI_CHAT, str2, Images.world, Game_Calendar.TURN_ID, Notification.Notification_BG.NEUTRAL_BG, 0));
/*     */       } 
/*     */     } 
/*     */     
/* 363 */     if (paramChatMemberStateChange.equals(SteamMatchmaking.ChatMemberStateChange.Left) || paramChatMemberStateChange.equals(SteamMatchmaking.ChatMemberStateChange.Disconnected) || paramChatMemberStateChange.equals(SteamMatchmaking.ChatMemberStateChange.Kicked) || paramChatMemberStateChange.equals(SteamMatchmaking.ChatMemberStateChange.Banned)) {
/* 364 */       SteamMultiManager.handleLobbyMemberLeft(paramSteamID2);
/*     */     }
/*     */     
/* 367 */     if (paramChatMemberStateChange.equals(SteamMatchmaking.ChatMemberStateChange.Entered) && 
/* 368 */       SteamMultiManager.isHost()) {
/* 369 */       ByteBuffer byteBuffer = ByteBuffer.allocateDirect(8);
/*     */       
/* 371 */       byteBuffer.putInt(M_MessageType.EMPTY.ordinal());
/* 372 */       byteBuffer.putInt(0);
/*     */       
/* 374 */       byteBuffer.flip();
/*     */       
/* 376 */       SteamMultiManager.sendDataToPlayers_Command(byteBuffer);
/*     */     } 
/*     */ 
/*     */     
/* 380 */     if (Game.menuManager.getInMultiLobby()) {
/* 381 */       Game.menuManager.rebuildMultiLobby();
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void onLobbyChatMessage(SteamID paramSteamID1, SteamID paramSteamID2, SteamMatchmaking.ChatEntryType paramChatEntryType, int paramInt) {
/*     */     try {
/* 388 */       if (paramChatEntryType == SteamMatchmaking.ChatEntryType.Entered) {
/* 389 */         String str = SteamMultiManager.steamFriends.getPersonaName();
/*     */         
/* 391 */         SteamMultiManager.addLobbyChatMessage(str + ": " + str);
/* 392 */         if (Game.menuManager.getInMultiLobby()) {
/* 393 */           Game.menuManager.rebuildMultiLobby();
/*     */         }
/*     */       } 
/*     */       
/* 397 */       if (paramChatEntryType == SteamMatchmaking.ChatEntryType.Disconnected) {
/* 398 */         String str = SteamMultiManager.steamFriends.getPersonaName();
/*     */         
/* 400 */         SteamMultiManager.addLobbyChatMessage(str + ": " + str);
/* 401 */         if (Game.menuManager.getInMultiLobby()) {
/* 402 */           Game.menuManager.rebuildMultiLobby();
/*     */         }
/*     */       } 
/*     */       
/* 406 */       if (paramChatEntryType == SteamMatchmaking.ChatEntryType.ChatMsg) {
/*     */         
/* 408 */         ByteBuffer byteBuffer = ByteBuffer.allocateDirect(4096);
/*     */ 
/*     */         
/* 411 */         SteamMatchmaking.ChatEntry chatEntry = new SteamMatchmaking.ChatEntry();
/*     */ 
/*     */         
/*     */         try {
/* 415 */           int i = SteamMultiManager.steamMatchmaking.getLobbyChatEntry(paramSteamID1, paramInt, chatEntry, byteBuffer);
/*     */           
/* 417 */           if (i > 0) {
/*     */             
/* 419 */             byte[] arrayOfByte = new byte[i];
/* 420 */             byteBuffer.get(arrayOfByte);
/*     */ 
/*     */             
/* 423 */             String str = new String(arrayOfByte);
/*     */ 
/*     */ 
/*     */ 
/*     */             
/* 428 */             if (SteamMultiManager.handleHiddenLobbyCommand(str)) {
/*     */               return;
/*     */             }
/* 431 */             if (str.indexOf(M_StartGame.HOTJOIN_RETURN_TO_LOBBY) >= 0) {
/* 432 */               if (Game.player.iCivID > 0) {
/* 433 */                 SteamMultiManager.hotJoinReturnLocalCivID = Game.player.iCivID;
/*     */               }
/* 435 */               SteamMultiManager.enterHotJoinLobbyState();
/*     */               return;
/*     */             } 
/* 438 */             if (Game.menuManager.getInMultiLobby() && str.indexOf(M_StartGame.START_GAME) >= 0) {
/* 439 */               M_StartGame.startGameAll();
/*     */               
/* 441 */               SteamMultiManager.lobbyData.password = CFG.extraRandomTag();
/* 442 */               SteamMultiManager.lobbyData.gameStarted = true;
/* 443 */               SteamMultiManager.steamMatchmaking.setLobbyData(paramSteamID1, "game_started", "1");
/* 444 */               SteamMultiManager.steamMatchmaking.setLobbyData(paramSteamID1, "password", SteamMultiManager.lobbyData.password);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */             
/*     */             }
/* 454 */             else if (Game.menuManager.getInMultiLobby()) {
/* 455 */               SteamMultiManager.addLobbyChatMessage(str);
/* 456 */               Game.menuManager.rebuildMultiLobby();
/*     */             } else {
/*     */               
/* 459 */               int j = 0;
/*     */               
/* 461 */               if (str.indexOf(";") > 0) {
/*     */                 try {
/* 463 */                   j = Integer.parseInt(str.substring(0, str.indexOf(';')));
/* 464 */                 } catch (Exception exception) {}
/*     */ 
/*     */ 
/*     */                 
/*     */                 try {
/* 469 */                   str = str.substring(str.indexOf(';') + 1, str.length());
/* 470 */                 } catch (Exception exception) {}
/*     */               } 
/*     */ 
/*     */ 
/*     */               
/* 475 */               if (Game.menuManager.getInGame() || Game.menuManager.getInGameLegacies()) {
/* 476 */                 Game.player.addNotification(new Notification(Notification.Notification_Type.MULTI_CHAT, str, Images.world, Game_Calendar.TURN_ID, Notification.Notification_BG.NEUTRAL_BG, j));
/*     */               }
/*     */             }
/*     */           
/*     */           } else {
/*     */             
/* 482 */             Game.menuManager.addToast_Error("No chat message retrieved or invalid chat ID.");
/*     */           } 
/* 484 */         } catch (Exception exception) {
/* 485 */           CFG.exceptionStack(exception);
/*     */         } 
/*     */       } else {
/*     */         
/* 489 */         Game.menuManager.addToast_Error("Received a non-chat message: " + String.valueOf(paramChatEntryType));
/*     */       } 
/* 491 */     } catch (Exception exception) {
/* 492 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void onLobbyGameCreated(SteamID paramSteamID1, SteamID paramSteamID2, int paramInt, short paramShort) {
/* 498 */     CFG.LOG("onLobbyGameCreated, steamIDLobby: " + String.valueOf(paramSteamID1) + ", steamIDGameServer: " + paramSteamID2.getAccountID() + ", IP: " + paramInt + ", Port: " + paramShort);
/*     */     
/* 500 */     String str = Game.lang.get("LobbyCreated") + ", LobbyID: " + Game.lang.get("LobbyCreated");
/*     */     
/* 502 */     SteamMultiManager.addLobbyChatMessage(str);
/* 503 */     if (Game.menuManager.getInMultiLobby()) {
/* 504 */       Game.menuManager.rebuildMultiLobby();
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void onLobbyMatchList(int paramInt) {
/* 510 */     CFG.LOG("onLobbyMatchList, lobbiesMatching: " + paramInt);
/*     */     
/*     */     try {
/* 513 */       SteamMultiManager.lobbiesList.clear();
/*     */       
/* 515 */       for (byte b = 0; b < paramInt; b = (byte)(b + 1)) {
/* 516 */         SteamMultiManager.Lobby_MultiData lobby_MultiData = new SteamMultiManager.Lobby_MultiData();
/*     */         
/* 518 */         lobby_MultiData.lobbyID = SteamMultiManager.steamMatchmaking.getLobbyByIndex(b);
/* 519 */         lobby_MultiData.lobbyName = SteamMultiManager.steamMatchmaking.getLobbyData(lobby_MultiData.lobbyID, "name");
/* 520 */         lobby_MultiData.lobbyMapID = SteamMultiManager.steamMatchmaking.getLobbyData(lobby_MultiData.lobbyID, "map_id");
/* 521 */         lobby_MultiData.lobbyScenarioID = SteamMultiManager.steamMatchmaking.getLobbyData(lobby_MultiData.lobbyID, "scenario_id");
/* 522 */         lobby_MultiData.saveKey = SteamMultiManager.steamMatchmaking.getLobbyData(lobby_MultiData.lobbyID, "save_key");
/* 523 */         lobby_MultiData.password = SteamMultiManager.steamMatchmaking.getLobbyData(lobby_MultiData.lobbyID, "password");
/* 524 */         lobby_MultiData.gameStarted = SteamMultiManager.steamMatchmaking.getLobbyData(lobby_MultiData.lobbyID, "game_started").equals("1");
/* 525 */         lobby_MultiData.coopEnabled = SteamMultiManager.steamMatchmaking.getLobbyData(lobby_MultiData.lobbyID, "coop_enabled").equals("1");
/*     */         
/* 527 */         lobby_MultiData.lobbyPlayers = SteamMultiManager.steamMatchmaking.getNumLobbyMembers(lobby_MultiData.lobbyID);
/* 528 */         lobby_MultiData.lobbyPlayersMax = SteamMultiManager.steamMatchmaking.getLobbyMemberLimit(lobby_MultiData.lobbyID);
/*     */         
/* 530 */         SteamMultiManager.lobbiesList.add(lobby_MultiData);
/*     */       } 
/*     */       
/* 533 */       if (SteamMultiManager.pendingJoinSaveKey.length() > 0) {
/* 534 */         if (!SteamMultiManager.tryJoinPendingSaveLobby()) {
/* 535 */           MultiGames.sSearch = SteamMultiManager.pendingJoinLobbyName;
/* 536 */           if (Game.menuManager.getInMultiGames()) {
/* 537 */             Game.menuManager.setViewIDWithoutAnimation(View.MULTIPLAYER);
/*     */           }
/*     */         } 
/* 540 */       } else if (Game.menuManager.getInMultiGames()) {
/* 541 */         Game.menuManager.setViewIDWithoutAnimation(View.MULTIPLAYER);
/*     */       } 
/* 543 */     } catch (Exception exception) {
/* 544 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void onLobbyKicked(SteamID paramSteamID1, SteamID paramSteamID2, boolean paramBoolean) {
/* 550 */     CFG.LOG("onLobbyKicked, steamIDLobby: " + String.valueOf(paramSteamID1) + ", steamIDAdmin: " + String.valueOf(paramSteamID2) + ", kickedDueToDisconnect: " + paramBoolean);
/*     */     
/* 552 */     Game.menuManager.addToast_Error("KickedFromTheLobby", Images.x);
/*     */   }
/*     */ 
/*     */   
/*     */   public void onLobbyCreated(SteamResult paramSteamResult, SteamID paramSteamID) {
/* 557 */     CFG.LOG("onLobbyCreated, steamIDLobby: " + String.valueOf(paramSteamID) + ", result: " + paramSteamResult.name());
/*     */     
/* 559 */     Game.menuManager.addToastGold(Game.lang.get("Result") + ": " + Game.lang.get("Result"), Images.settings);
/*     */     
/* 561 */     if (paramSteamResult == SteamResult.OK) {
/* 562 */       SteamMultiManager.lobbyData.lobbyID = paramSteamID;
/*     */       
/* 564 */       String str = MultiLobbyCreate.visibilityType ? "" : MultiLobbyCreate.password;
/* 565 */       SteamMultiManager.steamMatchmaking.setLobbyData(paramSteamID, "name", MultiLobbyCreate.sName);
/* 566 */       SteamMultiManager.steamMatchmaking.setLobbyData(paramSteamID, "map_id", ((Map_Data)Game.map.lMaps.get(Game.map.iActiveMapID)).Folder);
/* 567 */       SteamMultiManager.steamMatchmaking.setLobbyData(paramSteamID, "scenario_id", Game.mapScenarios.lScenarios_TagsList.get(Game.scenarioID));
/* 568 */       SteamMultiManager.steamMatchmaking.setLobbyData(paramSteamID, "password", str);
/* 569 */       SteamMultiManager.steamMatchmaking.setLobbyData(paramSteamID, "game_started", "0");
/* 570 */       SteamMultiManager.steamMatchmaking.setLobbyData(paramSteamID, "save_key", (SteamMultiManager.loadedSaveHostKey == null) ? "" : SteamMultiManager.loadedSaveHostKey);
/* 571 */       SteamMultiManager.steamMatchmaking.setLobbyData(paramSteamID, "password_joinable", str);
/* 572 */       SteamMultiManager.steamMatchmaking.setLobbyData(paramSteamID, "coop_enabled", "0");
/*     */ 
/*     */       
/* 575 */       SteamMultiManager.lobbyData.lobbyName = MultiLobbyCreate.sName;
/* 576 */       SteamMultiManager.lobbyData.lobbyMapID = ((Map_Data)Game.map.lMaps.get(Game.map.iActiveMapID)).Folder;
/* 577 */       SteamMultiManager.lobbyData.lobbyScenarioID = Game.mapScenarios.lScenarios_TagsList.get(Game.scenarioID);
/* 578 */       SteamMultiManager.lobbyData.saveKey = (SteamMultiManager.loadedSaveHostKey == null) ? "" : SteamMultiManager.loadedSaveHostKey;
/* 579 */       SteamMultiManager.lobbyData.password = str;
/* 580 */       SteamMultiManager.lobbyData.coopEnabled = false;
/*     */       
/* 582 */       SteamMultiManager.steamMatchmaking.setLobbyData(paramSteamID, "fog", Game.FOG_OF_WAR ? "1" : "0");
/* 583 */       SteamMultiManager.steamMatchmaking.setLobbyData(paramSteamID, "difficulty", "" + Game.difficultyID);
/* 584 */       SteamMultiManager.loadedSaveHostKey = "";
/*     */ 
/*     */       
/* 587 */       M_Players.players.clear();
/* 588 */       M_Players.players.add(new M_Players.PlayerCiv(Game.player.iCivID, SteamMultiManager.playerID));
/*     */       
/* 590 */       M_Players.updateCivToAll();
/*     */     } else {
/*     */       
/* 593 */       Game.menuManager.addToast_Error(Game.lang.get("CreateLobby") + ": " + Game.lang.get("CreateLobby") + ": " + Game.lang.get("CreateLobby"), Images.x);
/* 594 */       Game.menuManager.setViewID(View.MULTIPLAYER);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void onFavoritesListAccountsUpdated(SteamResult paramSteamResult) {
/* 600 */     CFG.LOG("onFavoritesListAccountsUpdated, result: " + paramSteamResult.toString());
/*     */   }
/*     */ }


/* Location:              C:\Users\PC\Downloads\multi-hotjoin-client-consent-async2.jar!\aoc\kingdoms\lukasz\jakowski\Steam\Multi\SteamMultiManager$3.class
 * Java compiler version: 26 (70.0)
 * JD-Core Version:       1.1.3
 */