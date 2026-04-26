/*    */ package aoc.kingdoms.lukasz.jakowski.Steam.Multi;
/*    */ 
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
/*    */ import com.codedisaster.steamworks.SteamID;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class M_StartGame
/*    */ {
/* 32 */   public static String START_GAME = "START_F32J4DZuX5Q1IOfDGW";
/* 33 */   public static String KICK_FROM_LOBBY = "KICK_VG14FOVC27AXPNQ12";
/*    */   
/*    */   public static void startGame(SteamID steamIDLobby) {
/* 36 */     SteamMultiManager.sendLobbyMessage(steamIDLobby, "The game is about to start!");
/* 37 */     SteamMultiManager.sendLobbyMessage3(steamIDLobby, START_GAME);
/*    */   }
/*    */   
/*    */   public static void synchronizeAll() {
/*    */     if (!SteamMultiManager.isHost()) return;
/*    */     Game.gameThreadUpdate.addSimpleTask(new Game.SimpleTask("Multi_Manual_Sync")
/*    */         {
/*    */           public void update() {
/*    */             M_SyncTechnologiesInitGame.serializeData();
/*    */             M_SyncProvincesCivs.serializeData();
/*    */             M_SyncProvinces.serializeProvinces();
/*    */             M_SyncProvincesCores.serializeData();
/*    */             M_SyncProvincesPopulation.serializeData();
/*    */             M_SyncArmies.serializeArmies();
/*    */             M_GameState.serializeGameState();
/*    */             M_SyncCivilizationsData.serializeCivilizations_All();
/*    */             M_GV_Advisors.serializeData();
/*    */             M_GV_Generals.serializeData();
/*    */             M_SyncGeneralsNotAssigned.serializeData();
/*    */             M_Ruler.serializeRulers();
/*    */             M_Advisor.serializeAdvisors_Synchronize();
/*    */             M_SyncRelations.serializeData_All();
/*    */             M_SyncTruces.serializeData_All();
/*    */             M_SyncRivals.serializeData_All();
/*    */             M_SyncAlliance.serializeData_All();
/*    */             M_SyncNonAggression.serializeData_All();
/*    */             M_SyncDefensivePacts.serializeData_All();
/*    */             M_SyncGuarantee.serializeData_All();
/*    */             M_SyncMilitaryAccess.serializeData_All();
/*    */           }
/*    */         });
/*    */   }
/*    */   /*    */   public static void startGameAll() {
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