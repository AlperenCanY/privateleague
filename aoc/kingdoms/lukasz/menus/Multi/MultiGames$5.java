package aoc.kingdoms.lukasz.menus.Multi;

import aoc.kingdoms.lukasz.jakowski.Game;
import aoc.kingdoms.lukasz.jakowski.SaveLoad.LoadSaveFlow;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.SteamMultiManager;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.VDSClient;
import aoc.kingdoms.lukasz.menu.View;
import aoc.kingdoms.lukasz.menu_element.button.Button_PreviewSmall_Multi;
import aoc.kingdoms.lukasz.menus.LoadSave.Menu_LoadScenario;
import aoc.kingdoms.lukasz.textures.Images;

class MultiGames$5 extends Button_PreviewSmall_Multi {
  final MultiGames this$0;

  MultiGames$5(MultiGames multiGames, String text, String text2, int x, int y, int width, int height, int scenarioID, String text3, int current, boolean gameStarted) {
    super(text, text2, x, y, width, height, scenarioID, text3, current, gameStarted);
    this.this$0 = multiGames;
  }

  public void actionElement() {
    try {
      SteamMultiManager.lobbyChat.clear();
      SteamMultiManager.Lobby_MultiData lobby = (SteamMultiManager.Lobby_MultiData)SteamMultiManager.lobbiesList.get(getCurrent());
      if (lobby.saveKey != null && lobby.saveKey.length() > 0) {
        SteamMultiManager.beginHotJoinJoin(lobby);
        return;
      }
      if (lobby.password != null && lobby.password.length() > 0) {
        MultiPassword.lobbyID = getCurrent();
        Game.menuManager.setViewID(View.MULTIPLAYER_PASSWORD);
        return;
      }
      joinLobby(lobby, "");
    } catch (Exception exception) {
      Game.menuManager.addToast_Error(Game.lang.get("Error"), Images.x);
    }
  }

  static void joinLobby(SteamMultiManager.Lobby_MultiData lobby, String password) {
    int scenarioIndex = findScenarioIndex(lobby.lobbyScenarioID);
    if (scenarioIndex < 0) {
      Game.menuManager.addToast_Error(Game.lang.get("Scenario") + ": " + Game.lang.get("NotFound"), Images.x);
      return;
    }
    if (lobby.gameStarted) {
      Game.menuManager.addToast_Error(Game.lang.get("GamesStarted"), Images.x);
      VDSClient.requestLobbyList();
      return;
    }
    boolean needsScenarioReload = LoadSaveFlow.needsScenarioReload(scenarioIndex, lobby.lobbyScenarioID);
    applyLobbyScenario(scenarioIndex, lobby.lobbyScenarioID);
    if (needsScenarioReload) {
      Game.reloadScenario = true;
      Menu_LoadScenario.editorMode = false;
      Menu_LoadScenario.goToMenu = View.MULTIPLAYER_LOBBY;
      VDSClient.joinLobby(lobby.lobbyID, password);
      SteamMultiManager.updateIsHost();
      Game.menuManager.setViewIDWithoutAnimation(View.LOAD_SCENARIO);
    } else {
      VDSClient.joinLobby(lobby.lobbyID, password);
      SteamMultiManager.updateIsHost();
      Game.menuManager.setViewID(View.MULTIPLAYER_LOBBY);
    }
  }

  private static int findScenarioIndex(String scenarioTag) {
    for (int i = 0; i < Game.mapScenarios.lScenarios_TagsList.size(); i++) {
      if (((String)Game.mapScenarios.lScenarios_TagsList.get(i)).equals(scenarioTag)) {
        return i;
      }
    }
    return -1;
  }

  private static void applyLobbyScenario(int scenarioIndex, String scenarioTag) {
    Game.scenarioID = scenarioIndex;
    if (scenarioTag != null && scenarioTag.length() > 0) {
      Game.mapScenarios.sActiveScenarioTag = scenarioTag;
    } else if (scenarioIndex >= 0 && scenarioIndex < Game.mapScenarios.lScenarios_TagsList.size()) {
      Game.mapScenarios.sActiveScenarioTag = (String)Game.mapScenarios.lScenarios_TagsList.get(scenarioIndex);
    }
  }
}
