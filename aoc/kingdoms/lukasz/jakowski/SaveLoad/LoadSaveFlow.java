package aoc.kingdoms.lukasz.jakowski.SaveLoad;

import aoc.kingdoms.lukasz.jakowski.Game;
import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.HotJoin.HotJoinManager;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.SteamMultiManager;
import aoc.kingdoms.lukasz.map.map.MapScale;
import aoc.kingdoms.lukasz.map.province.ProvinceDraw;
import aoc.kingdoms.lukasz.menu.View;
import aoc.kingdoms.lukasz.menus.MainMenu;

public class LoadSaveFlow {

  private enum RouteMode {
    NONE,
    LOCAL,
    MULTI_HOST,
    MULTI_JOIN,
    MULTI_RESUME
  }

  private static RouteMode routeMode = RouteMode.NONE;
  private static String saveKey = "";
  private static String lobbyNameHint = "";
  private static boolean loadedMultiplayerState = false;

  private static String normalize(String value) {
    return (value == null) ? "" : value;
  }

  public static void clear() {
    routeMode = RouteMode.NONE;
    saveKey = "";
    lobbyNameHint = "";
    loadedMultiplayerState = false;
    SteamMultiManager.resetLoadedSaveLinkState();
  }

  public static void beginLocal(String selectedSaveKey) {
    routeMode = RouteMode.LOCAL;
    saveKey = normalize(selectedSaveKey);
    lobbyNameHint = "";
    loadedMultiplayerState = false;
    LoadSavedGameManager.key = saveKey;
    SteamMultiManager.resetLoadedSaveLinkState();
  }

  public static void beginMultiplayerHost(String selectedSaveKey) {
    routeMode = RouteMode.MULTI_HOST;
    saveKey = normalize(selectedSaveKey);
    lobbyNameHint = "";
    loadedMultiplayerState = false;
    LoadSavedGameManager.key = saveKey;
    SteamMultiManager.resetLoadedSaveLinkState();
  }

  public static void beginMultiplayerJoin(String selectedSaveKey) {
    beginMultiplayerJoin(selectedSaveKey, selectedSaveKey);
  }

  public static void beginMultiplayerJoin(String selectedSaveKey, String selectedLobbyName) {
    routeMode = RouteMode.MULTI_JOIN;
    saveKey = normalize(selectedSaveKey);
    lobbyNameHint = normalize(selectedLobbyName);
    loadedMultiplayerState = false;
    LoadSavedGameManager.key = saveKey;
    SteamMultiManager.resetLoadedSaveLinkState();
  }

  public static void beginMultiplayerResume(String selectedSaveKey) {
    routeMode = RouteMode.MULTI_RESUME;
    saveKey = normalize(selectedSaveKey);
    lobbyNameHint = "";
    loadedMultiplayerState = true;
    LoadSavedGameManager.key = saveKey;
    SteamMultiManager.resetLoadedSaveLinkState();
  }

  public static boolean hasLoadedMultiplayerState() {
    return loadedMultiplayerState;
  }

  public static boolean matchesLoadedScenario(String scenarioTag) {
    return loadedMultiplayerState
      && scenarioTag != null
      && scenarioTag.equals(Game.mapScenarios.sActiveScenarioTag);
  }

  public static boolean needsScenarioReload(int scenarioID, String scenarioTag) {
    if (matchesLoadedScenario(scenarioTag)) {
      return false;
    }
    return (Game.scenarioID != scenarioID
      || Game_Calendar.TURN_ID != 1
      || Game.reloadScenario
      || MainMenu.canContinue);
  }

  private static void rebuildLoadedState() {
    Game.addSimpleTask(new Game.SimpleTask("LoadSaveFlow_RebuildState") {
          public void update() {
            Game.menuManager.rebuildInGame_Messages();
            Game.menuManager.rebuildInGame_Wars();
            Game.menuManager.rebuildInGame_Right();
            ProvinceDraw.updateDrawExtraDetails();
          }
        });
  }

  private static void syncScenarioIndex() {
    for (int i = 0; i < Game.mapScenarios.lScenarios_TagsList.size(); i++) {
      if (((String)Game.mapScenarios.lScenarios_TagsList.get(i)).equals(Game.mapScenarios.sActiveScenarioTag)) {
        Game.scenarioID = i;
        return;
      }
    }
  }

  public static void finishLoad() {
    syncScenarioIndex();
    Game.reloadScenario = false;
    Game.mapScale.definedScale = MapScale.defScales.definedScale_Default;
    Game.mapScale.setCurrentScale(1.0F);
    Game.mapBG.requestToDisposeMinimap = true;
    rebuildLoadedState();

    if (routeMode == RouteMode.MULTI_HOST) {
      loadedMultiplayerState = true;
      SteamMultiManager.prepareLoadedSaveHost(saveKey);
      Game.menuManager.setViewIDWithoutAnimation(View.MULTIPLAYER_CREATE_LOBBY);
    } else if (routeMode == RouteMode.MULTI_JOIN) {
      loadedMultiplayerState = true;
      SteamMultiManager.prepareLoadedSaveJoin(saveKey, lobbyNameHint);
      SteamMultiManager.updatePlayerID();
      SteamMultiManager.steamMatchmaking.requestLobbyList();
      Game.menuManager.setViewIDWithoutAnimation(View.MULTIPLAYER);
    } else if (routeMode == RouteMode.MULTI_RESUME) {
      loadedMultiplayerState = true;
      SteamMultiManager.lobbyData.gameStarted = true;
      SteamMultiManager.lobbyData.saveKey = saveKey;
      Game.menuManager.setViewIDWithoutAnimation(View.IN_GAME);
      Game.menuManager.setOrderOfMenu_InGame();
      HotJoinManager.completeLocalResume(saveKey);
    } else {
      loadedMultiplayerState = false;
      Game.menuManager.setViewIDWithoutAnimation(View.IN_GAME);
      Game.menuManager.setOrderOfMenu_InGame();
    }

    routeMode = RouteMode.NONE;
  }
}
