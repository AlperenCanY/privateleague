package aoc.kingdoms.lukasz.map.map;

import aoc.kingdoms.lukasz.jakowski.CFG;
import aoc.kingdoms.lukasz.jakowski.Game;
import aoc.kingdoms.lukasz.jakowski.GameValues;
import aoc.kingdoms.lukasz.map.province.ProvinceDraw;
import aoc.kingdoms.lukasz.map.war.War;
import aoc.kingdoms.lukasz.map.war.WarCivilization;
import aoc.kingdoms.lukasz.map.war.WarManager;

public final class PeaceViewHelper {
  private PeaceViewHelper() {}

  public static void updatePeaceView(String nKey) {
    for (int i = 0; i < Game.getCivsSize(); i++) {
      Game.getCiv(i).warView_ParticipatesInWar = false;
    }

    try {
      if (!WarManager.lWars.containsKey(nKey)) {
        return;
      }

      War war = (War)WarManager.lWars.get(nKey);
      if (war.isDefender(Game.player.iCivID)) {
        for (int i = 1; i < Game.getCivsSize(); i++) {
          if (war.isAggressor(i)) {
            Game.getCiv(i).warView_ParticipatesInWar = true;
            if (GameValues.peace.PEACE_TAKE_PROVINCES_FROM_ALLIES) {
              Game.getCiv(i).warView_IsAggressor = !war.isAggressor(i);
            } else {
              Game.getCiv(i).warView_IsAggressor = (((WarCivilization)war.lAggressors.get(0)).iCivID != i);
            }
          } else if (war.isDefender(i)) {
            Game.getCiv(i).warView_ParticipatesInWar = true;
            Game.getCiv(i).warView_IsAggressor = true;
          }
        }
      } else {
        for (int i = 1; i < Game.getCivsSize(); i++) {
          if (war.isAggressor(i)) {
            Game.getCiv(i).warView_ParticipatesInWar = true;
            Game.getCiv(i).warView_IsAggressor = true;
          } else if (war.isDefender(i)) {
            Game.getCiv(i).warView_ParticipatesInWar = true;
            if (GameValues.peace.PEACE_TAKE_PROVINCES_FROM_ALLIES) {
              Game.getCiv(i).warView_IsAggressor = !war.isDefender(i);
            } else {
              Game.getCiv(i).warView_IsAggressor = (((WarCivilization)war.lDefenders.get(0)).iCivID != i);
            }
          }
        }
      }

      for (int i = 0; i < Game.getProvincesSize(); i++) {
        if (Game.getProvince(i).getCivID() > 0 &&
            Game.getCiv(Game.getProvince(i).getCivID()).warView_ParticipatesInWar &&
            !Game.getCiv(Game.getProvince(i).getCivID()).warView_IsAggressor) {
          Game.getProvince(i).peaceTreatyIsToTake = true;
        }
      }
    } catch (Exception ex) {
      CFG.exceptionStack(ex);
      ProvinceDraw.clearBiggestCities();
    }
  }
}
