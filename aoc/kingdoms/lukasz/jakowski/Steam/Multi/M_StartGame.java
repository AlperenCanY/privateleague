/*    */ package aoc.kingdoms.lukasz.jakowski.Steam.Multi;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization.Advisor.M_Advisor;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization.M_Ruler;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Synchronize.Diplomacy.M_SyncAlliance;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Synchronize.Diplomacy.M_SyncDefensivePacts;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Synchronize.Diplomacy.M_SyncGuarantee;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Synchronize.Diplomacy.M_SyncMilitaryAccess;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Synchronize.Diplomacy.M_SyncNonAggression;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Synchronize.Diplomacy.M_SyncRelations;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Synchronize.Diplomacy.M_SyncRivals;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Synchronize.Diplomacy.M_SyncTruces;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Synchronize.GameValues.M_GV_Advisors;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Synchronize.GameValues.M_GV_Generals;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Synchronize.M_GameState;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Synchronize.M_SyncArmies;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Synchronize.M_SyncCivilizationsData;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Synchronize.M_SyncGeneralsNotAssigned;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Synchronize.M_SyncProvinces;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Synchronize.M_SyncProvincesCivs;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Synchronize.M_SyncProvincesCores;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Synchronize.M_SyncProvincesPopulation;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Synchronize.M_SyncTechnologiesInitGame;
/*    */ import aoc.kingdoms.lukasz.menus.NewGame.NewGame;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ import com.codedisaster.steamworks.SteamID;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class M_StartGame
/*    */ {
/* 32 */   public static String START_GAME = "START_F32J4DZuX5Q1IOfDGW";
/* 33 */   public static String KICK_FROM_LOBBY = "KICK_VG14FOVC27AXPNQ12";
/*    */   private static boolean startInProgress = false;
/*    */   
/*    */   public static void startGame(SteamID steamIDLobby) {
/*    */     if (startInProgress) {
/*    */       CFG.LOG("[MultiStart] Start ignored, already in progress.");
/*    */       return;
/*    */     }
/*    */     if (!ensureLocalPlayerReady()) {
/*    */       Game.menuManager.addToast_Error("Oyunu baslatmak icin once gecerli bir ulke sec.", Images.x);
/*    */       CFG.LOG("[MultiStart] Start blocked, invalid local civ: " + Game.player.iCivID);
/*    */       return;
/*    */     }
/*    */     CFG.LOG("[MultiStart] Start requested. civ=" + Game.player.iCivID + ", players=" + M_Players.players.size());
/* 36 */     SteamMultiManager.sendLobbyMessage(steamIDLobby, "The game is about to start!");
/* 37 */     SteamMultiManager.sendLobbyMessage3(steamIDLobby, START_GAME);
/*    */   }
/*    */   
/*    */   public static void startGameAllFromLobby(final SteamID steamIDLobby) {
/*    */     if (startInProgress) {
/*    */       CFG.LOG("[MultiStart] START_GAME ignored, already in progress.");
/*    */       return;
/*    */     }
/*    */     startInProgress = true;
/*    */     Game.addSimpleTask(new Game.SimpleTask("Multi_StartGame_FromLobby")
/*    */         {
/*    */           public void update() {
/*    */             M_StartGame.startGameAllSafe(steamIDLobby);
/*    */           }
/*    */         });
/*    */   }
/*    */   
/*    */   public static boolean isStartInProgress() {
/*    */     return startInProgress;
/*    */   }
/*    */   
/*    */   private static void startGameAllSafe(SteamID steamIDLobby) {
/*    */     try {
/*    */       if (!ensureLocalPlayerReady()) {
/*    */         startInProgress = false;
/*    */         Game.menuManager.addToast_Error("Baslatma iptal: gecerli ulke yok.", Images.x);
/*    */         CFG.LOG("[MultiStart] Start cancelled, invalid local civ.");
/*    */         return;
/*    */       }
/*    */       CFG.LOG("[MultiStart] Starting game. host=" + SteamMultiManager.isHost() + ", civ=" + Game.player.iCivID + ", lobby=" + String.valueOf(steamIDLobby));
/*    */       Game.SPECTATOR_MODE = false;
/*    */       CFG.LOG("[MultiStart] Spectator mode forced off before NewGame.play. civ=" + Game.player.iCivID);
/*    */       SteamMultiManager.lobbyData.gameStarted = false;
/*    */       CFG.LOG("[MultiStart] NewGame.play begin");
/*    */       startGameAll();
/*    */       CFG.LOG("[MultiStart] NewGame.play returned");
/*    */       SteamMultiManager.lobbyData.password = CFG.extraRandomTag();
/*    */       SteamMultiManager.lobbyData.gameStarted = true;
/*    */       if (SteamMultiManager.steamMatchmaking != null && steamIDLobby != null) {
/*    */         SteamMultiManager.steamMatchmaking.setLobbyData(steamIDLobby, "game_started", "1");
/*    */         SteamMultiManager.steamMatchmaking.setLobbyData(steamIDLobby, "password", SteamMultiManager.lobbyData.password);
/*    */       }
/*    */       DesyncDetector.markGameStarted();
/*    */       CFG.LOG("[MultiStart] Game start finished.");
/*    */     } catch (Throwable ex) {
/*    */       startInProgress = false;
/*    */       SteamMultiManager.lobbyData.gameStarted = false;
/*    */       CFG.exceptionStack(ex);
/*    */       try {
/*    */         Game.menuManager.addToast_Error("Baslatma hatasi, lobby korunuyor.", Images.x);
/*    */       } catch (Exception ignored) {}
/*    */     }
/*    */   }
/*    */   
/*    */   private static boolean ensureLocalPlayerReady() {
/*    */     try {
/*    */       int civID = Game.player.iCivID;
/*    */       if (!isValidPlayableCiv(civID)) {
/*    */         for (int i = 0; i < M_Players.players.size(); i++) {
/*    */           M_Players.PlayerCiv player = M_Players.players.get(i);
/*    */           if (player != null && player.playerID != null && player.playerID.equals(SteamMultiManager.playerID) && isValidPlayableCiv(player.civID)) {
/*    */             civID = player.civID;
/*    */             break;
/*    */           }
/*    */         }
/*    */       }
/*    */       if (!isValidPlayableCiv(civID)) {
/*    */         for (int i = 1; i < Game.getCivsSize(); i++) {
/*    */           if (isValidPlayableCiv(i) && !M_Players.isPlayer(i)) {
/*    */             civID = i;
/*    */             break;
/*    */           }
/*    */         }
/*    */       }
/*    */       if (!isValidPlayableCiv(civID)) {
/*    */         return false;
/*    */       }
/*    */       Game.player.iCivID = civID;
/*    */       Game.SPECTATOR_MODE = false;
/*    */       upsertLocalPlayer(civID);
/*    */       return true;
/*    */     } catch (Throwable ex) {
/*    */       CFG.exceptionStack(ex);
/*    */       return false;
/*    */     }
/*    */   }
/*    */   
/*    */   private static boolean isValidPlayableCiv(int civID) {
/*    */     try {
/*    */       return civID > 0 && civID < Game.getCivsSize() && Game.getCiv(civID).getNumOfProvinces() > 0 && Game.getCiv(civID).getCapitalProvinceID() >= 0;
/*    */     } catch (Throwable ex) {}
/*    */     return false;
/*    */   }
/*    */   
/*    */   private static void upsertLocalPlayer(int civID) {
/*    */     for (int i = 0; i < M_Players.players.size(); i++) {
/*    */       M_Players.PlayerCiv player = M_Players.players.get(i);
/*    */       if (player != null && player.playerID != null && player.playerID.equals(SteamMultiManager.playerID)) {
/*    */         player.civID = civID;
/*    */         player.inTurnID = M_Players.getTurnSeed();
/*    */         return;
/*    */       }
/*    */     }
/*    */     M_Players.players.add(new M_Players.PlayerCiv(civID, SteamMultiManager.playerID));
/*    */   }
/*    */   
/*    */   public static void startGameAll() {
/* 41 */     if (!SteamMultiManager.isHost()) {
/* 42 */       int i; for (i = 0; i < Game.getProvincesSize(); i++) {
/* 43 */         Game.getProvince(i).clearArmies();
/*    */       }
/*    */       
/* 46 */       for (i = 0; i < Game.getCivsSize(); i++) {
/* 47 */         Game.getCiv(i).clearGeneralsNotAssigned();
/*    */       }
/*    */     } 
/*    */     
/* 51 */     Game.FOG_OF_WAR = SteamMultiManager.lobbyData.FOG_OF_WAR;
/* 52 */     Game.difficultyID = SteamMultiManager.lobbyData.difficulty;
/*    */     
/* 54 */     NewGame.play();
/*    */     
/* 56 */     if (SteamMultiManager.isHost())
/*    */     {
/*    */       
/* 59 */       Game.gameThreadUpdate.addSimpleTask(new Game.SimpleTask("Multi_StartGame_Sync")
/*    */           {
/*    */             public void update() {
/* 62 */               M_SyncTechnologiesInitGame.serializeData();
/*    */               
/* 64 */               M_SyncProvincesCivs.serializeData();
/*    */               
/* 66 */               M_SyncProvinces.serializeProvinces();
/* 67 */               M_SyncProvincesCores.serializeData();
/* 68 */               M_SyncProvincesPopulation.serializeData();
/*    */               
/* 70 */               M_SyncArmies.serializeArmies();
/*    */               
/* 72 */               M_GameState.serializeGameState();
/*    */ 
/*    */               
/* 75 */               M_SyncCivilizationsData.serializeCivilizations_All();
/*    */               
/* 77 */               M_GV_Advisors.serializeData();
/* 78 */               M_GV_Generals.serializeData();
/*    */               
/* 80 */               M_SyncGeneralsNotAssigned.serializeData();
/*    */               
/* 82 */               M_Ruler.serializeRulers();
/*    */               
/* 84 */               M_Advisor.serializeAdvisors_Synchronize();
/*    */               
/* 86 */               M_SyncRelations.serializeData_All();
/* 87 */               M_SyncTruces.serializeData_All();
/* 88 */               M_SyncRivals.serializeData_All();
/* 89 */               M_SyncAlliance.serializeData_All();
/* 90 */               M_SyncNonAggression.serializeData_All();
/* 91 */               M_SyncDefensivePacts.serializeData_All();
/* 92 */               M_SyncGuarantee.serializeData_All();
/* 93 */               M_SyncMilitaryAccess.serializeData_All();
/*    */             }
/*    */           });
/*    */     }
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\Steam\Multi\M_StartGame.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */
