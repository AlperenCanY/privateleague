/*     */ package aoc.kingdoms.lukasz.jakowski.Steam.Multi;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization.Advisor.M_Advisor;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization.M_Ruler;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Synchronize.Diplomacy.M_SyncAlliance;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Synchronize.Diplomacy.M_SyncDefensivePacts;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Synchronize.Diplomacy.M_SyncGuarantee;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Synchronize.Diplomacy.M_SyncMilitaryAccess;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Synchronize.Diplomacy.M_SyncNonAggression;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Synchronize.Diplomacy.M_SyncRelations;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Synchronize.Diplomacy.M_SyncRivals;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Synchronize.Diplomacy.M_SyncTruces;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Synchronize.GameValues.M_GV_Advisors;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Synchronize.GameValues.M_GV_Generals;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Synchronize.M_GameState;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Synchronize.M_SyncArmies;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Synchronize.M_SyncBuildings;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Synchronize.M_SyncCivilizationsData;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Synchronize.M_SyncGeneralsNotAssigned;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Synchronize.M_SyncProvinces;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Synchronize.M_SyncProvincesCivs;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Synchronize.M_SyncProvincesCores;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Synchronize.M_SyncProvincesPopulation;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Synchronize.M_SyncTechnologiesInitGame;
/*     */ import aoc.kingdoms.lukasz.menus.NewGame.NewGame;
/*     */ import com.codedisaster.steamworks.SteamID;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class M_StartGame
/*     */ {
/*  33 */   public static String START_GAME = "START_F32J4DZuX5Q1IOfDGW";
/*  34 */   public static String KICK_FROM_LOBBY = "KICK_VG14FOVC27AXPNQ12";
/*  35 */   public static String HOTJOIN_RETURN_TO_LOBBY = "HOTJOIN_QV9P2L1N8M4R7T";
/*     */   
/*     */   private static void syncStartGameState() {
/*     */     M_SyncTechnologiesInitGame.serializeData();
/*     */     M_SyncProvincesCivs.serializeData();
/*     */     M_SyncProvinces.serializeProvinces();
/*     */     M_SyncProvincesCores.serializeData();
/*     */     M_SyncProvincesPopulation.serializeData();
/*     */     M_SyncBuildings.serializeData();
/*     */     M_SyncArmies.serializeArmies();
/*     */     M_GameState.serializeGameState();
/*     */     M_SyncCivilizationsData.serializeCivilizations_All();
/*     */     M_GV_Advisors.serializeData();
/*     */     M_GV_Generals.serializeData();
/*     */     M_SyncGeneralsNotAssigned.serializeData();
/*     */     M_Ruler.serializeRulers();
/*     */     M_Advisor.serializeAdvisors_Synchronize();
/*     */     M_SyncRelations.serializeData_All();
/*     */     M_SyncTruces.serializeData_All();
/*     */     M_SyncRivals.serializeData_All();
/*     */     M_SyncAlliance.serializeData_All();
/*     */     M_SyncNonAggression.serializeData_All();
/*     */     M_SyncDefensivePacts.serializeData_All();
/*     */     M_SyncGuarantee.serializeData_All();
/*     */     M_SyncMilitaryAccess.serializeData_All();
/*     */   }
/*     */   
/*     */   private static void forceStartPaused() {
/*     */     try {
/*     */       if (Game.gameThread != null) {
/*     */         Game.gameThread.play = false;
/*     */       }
/*     */     } catch (Exception exception) {}
/*     */   }
/*     */   
/*     */   public static void startGame(SteamID paramSteamID) {
/*     */     if (VDSClient.isEnabled()) {
/*     */       M_StartGame.startGameAll();
/*     */       SteamMultiManager.lobbyData.gameStarted = true;
/*     */       SteamMultiManager.lobbyData.password = aoc.kingdoms.lukasz.jakowski.CFG.extraRandomTag();
/*     */       VDSClient.updateLobbyState(SteamMultiManager.lobbyData.saveKey, SteamMultiManager.lobbyData.password, true, SteamMultiManager.lobbyData.coopEnabled, SteamMultiManager.lobbyData.FOG_OF_WAR, SteamMultiManager.lobbyData.difficulty);
/*     */       VDSClient.sendStartGame();
/*     */       SteamMultiManager.sendLobbyMessage3(paramSteamID, START_GAME);
/*     */       return;
/*     */     }
/*  38 */     SteamMultiManager.sendLobbyMessage(paramSteamID, "The game is about to start!");
/*  39 */     SteamMultiManager.sendLobbyMessage3(paramSteamID, START_GAME);
/*     */   }
/*     */   
/*     */   public static void startHotJoin(SteamID paramSteamID) {
/*  43 */     SteamMultiManager.sendLobbyMessage3(paramSteamID, HOTJOIN_RETURN_TO_LOBBY);
/*     */   }
/*     */   
/*     */   public static void startGameAll() {
/*  47 */     if (!SteamMultiManager.isHost()) {
/*  48 */       int b; for (b = 0; b < Game.getProvincesSize(); b++) {
/*  49 */         Game.getProvince(b).clearArmies();
/*     */       }
/*     */       
/*  52 */       for (b = 0; b < Game.getCivsSize(); b++) {
/*  53 */         Game.getCiv(b).clearGeneralsNotAssigned();
/*     */       }
/*     */     } 
/*     */     
/*  57 */     Game.FOG_OF_WAR = SteamMultiManager.lobbyData.FOG_OF_WAR;
/*  58 */     Game.difficultyID = SteamMultiManager.lobbyData.difficulty;
/*     */     
/*  60 */     NewGame.play();
/*     */     forceStartPaused();
/*     */     Game.addSimpleTask(new Game.SimpleTask("Multi_StartPaused")
/*     */         {
/*     */           public void update() {
/*     */             M_StartGame.forceStartPaused();
/*     */           }
/*     */         });
/*     */     
/*  62 */     if (SteamMultiManager.isHost())
/*     */     {
/*     */       
/*  65 */       Game.gameThreadUpdate.addSimpleTask(new Game.SimpleTask("Multi_StartGame_Sync")
/*     */           {
/*     */             public void update() {
/*     */               M_StartGame.forceStartPaused();
/*  68 */               M_SyncTechnologiesInitGame.serializeData();
/*     */               
/*  70 */               M_SyncProvincesCivs.serializeData();
/*     */               
/*  72 */               M_SyncProvinces.serializeProvinces();
/*  73 */               M_SyncProvincesCores.serializeData();
/*  74 */               M_SyncProvincesPopulation.serializeData();
/*  75 */               M_SyncBuildings.serializeData();
/*     */               
/*  77 */               M_SyncArmies.serializeArmies();
/*     */               
/*  79 */               M_GameState.serializeGameState();
/*     */ 
/*     */               
/*  82 */               M_SyncCivilizationsData.serializeCivilizations_All();
/*     */               
/*  84 */               M_GV_Advisors.serializeData();
/*  85 */               M_GV_Generals.serializeData();
/*     */               
/*  87 */               M_SyncGeneralsNotAssigned.serializeData();
/*     */               
/*  89 */               M_Ruler.serializeRulers();
/*     */               
/*  91 */               M_Advisor.serializeAdvisors_Synchronize();
/*     */               
/*  93 */               M_SyncRelations.serializeData_All();
/*  94 */               M_SyncTruces.serializeData_All();
/*  95 */               M_SyncRivals.serializeData_All();
/*  96 */               M_SyncAlliance.serializeData_All();
/*  97 */               M_SyncNonAggression.serializeData_All();
/*  98 */               M_SyncDefensivePacts.serializeData_All();
/*  99 */               M_SyncGuarantee.serializeData_All();
/* 100 */               M_SyncMilitaryAccess.serializeData_All();
/*     */             }
/*     */           });
/*     */       (new Thread(new Runnable()
/*     */           {
/*     */             public void run() {
/*     */               try {
/*     */                 Thread.sleep(2500L);
/*     */                 Game.gameThreadUpdate.addSimpleTask(new Game.SimpleTask("Multi_StartGame_Sync_Delayed")
/*     */                     {
/*     */                       public void update() {
/*     */                         if (SteamMultiManager.isHost()) {
/*     */                           M_StartGame.forceStartPaused();
/*     */                           M_StartGame.syncStartGameState();
/*     */                         }
/*     */                       }
/*     */                     });
/*     */               } catch (Exception exception) {}
/*     */             }
/*     */           }, "League-StartGame-DelayedSync")).start();
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\PC\Downloads\multi-hotjoin-client-consent-async2.jar!\aoc\kingdoms\lukasz\jakowski\Steam\Multi\M_StartGame.class
 * Java compiler version: 26 (70.0)
 * JD-Core Version:       1.1.3
 */
