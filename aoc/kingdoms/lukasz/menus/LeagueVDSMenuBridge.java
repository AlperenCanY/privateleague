package aoc.kingdoms.lukasz.menus;

import aoc.kingdoms.lukasz.jakowski.Game;
import aoc.kingdoms.lukasz.jakowski.SaveLoad.LoadSaveFlow;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.SteamMultiManager;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.VDSClient;
import aoc.kingdoms.lukasz.menu.View;
import aoc.kingdoms.lukasz.menus.Multi.MultiGames;

public final class LeagueVDSMenuBridge {
  private LeagueVDSMenuBridge() {}

  public static void actionMultiplayer() {
    if (!VDSClient.isEnabled()) {
      MainMenu.actionMultiplayer();
      return;
    }

    LoadSaveFlow.clear();
    VDSClient.promptPlayerNameNow();
    SteamMultiManager.updatePlayerID();
    VDSClient.requestLobbyList();
    MultiGames.sSearch = "";
    Game.menuManager.setViewID(View.MULTIPLAYER);
  }

  public static void leaveLobbyBack() {
    if (VDSClient.isEnabled()) {
      VDSClient.leaveLobby();
      SteamMultiManager.resetLoadedSaveLinkState();
      SteamMultiManager.lobbyChat.clear();
      SteamMultiManager.lobbyData.lobbyID = null;
      SteamMultiManager.lobbyData.lobbyName = "";
      SteamMultiManager.lobbyData.lobbyMapID = "";
      SteamMultiManager.lobbyData.lobbyScenarioID = "";
      SteamMultiManager.lobbyData.saveKey = "";
      SteamMultiManager.lobbyData.password = "";
      SteamMultiManager.lobbyData.gameStarted = false;
      SteamMultiManager.lobbyData.lobbyPlayers = 0;
      SteamMultiManager.lobbyData.lobbyPlayersMax = 0;
      VDSClient.requestLobbyList();
      Game.menuManager.setViewID(View.MULTIPLAYER);
      return;
    }

    SteamMultiManager.steamMatchmaking.leaveLobby(SteamMultiManager.lobbyData.lobbyID);
    Game.menuManager.setViewID(View.MULTIPLAYER);
  }
}
