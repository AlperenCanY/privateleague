package aoc.kingdoms.lukasz.league.organization;

import aoc.kingdoms.lukasz.jakowski.CFG;
import aoc.kingdoms.lukasz.jakowski.Game;
import aoc.kingdoms.lukasz.map.allianceHRE.Alliance;
import aoc.kingdoms.lukasz.map.civilization.Civilization;
import aoc.kingdoms.lukasz.textures.Images;
import java.util.List;

public class LeagueOrganizationManager {
  public static boolean createOrganization(int leaderCivID) {
    return createOrganizationWithMembers(leaderCivID, null);
  }

  public static boolean createOrganizationWithMembers(int leaderCivID, List<Integer> invitedMembers) {
    try {
      if (leaderCivID <= 0 || Game.getCiv(leaderCivID).getNumOfProvinces() <= 0) {
        Game.menuManager.addToast_Error("Te\u015fkilat kurulamad\u0131", Images.x);
        return false;
      }
      if (isInAnyOrganization(leaderCivID)) {
        Game.menuManager.addToast_Error("Bu \u00fclke zaten bir te\u015fkilatta", Images.x);
        return false;
      }
      Civilization leader = Game.getCiv(leaderCivID);
      Alliance alliance = new Alliance();
      alliance.Name_Alliance = buildUniqueName("Te\u015fkilat - " + leader.getCivName());
      alliance.Name_Leader = "Lider";
      alliance.Name_FirstTier = "\u00dcyeler";
      alliance.Name_Rest = "Adaylar";
      alliance.FlagTag = leader.getCivTag();
      alliance.iLeaderCivID = leaderCivID;
      alliance.typeOfAlliance = 1;
      if (invitedMembers != null) {
        for (int i = 0; i < invitedMembers.size(); i++) {
          int civID = invitedMembers.get(i).intValue();
          if (civID > 0 && civID != leaderCivID && Game.getCiv(civID).getNumOfProvinces() > 0 && !isInAnyOrganization(civID)) {
            alliance.addFirstTier(civID);
          }
        }
      }
      Game.addAllianceSpecial(alliance);
      Game.alliancesSpecialSize = Game.alliancesSpecial.size();
      Game.menuManager.addToastGold("Te\u015fkilat kuruldu: " + alliance.Name_Alliance, Images.alliance);
      try {
        Game.gameThread.addCivUpdateTotalIncomePerMonth(leaderCivID);
        Game.gameThreadTurns.addCivUpdateMaxManpower(leaderCivID);
        leader.updateRegimentsLimit();
      } catch (Exception ignored) {
      }
      return true;
    } catch (Exception exception) {
      CFG.exceptionStack(exception);
      Game.menuManager.addToast_Error("Te\u015fkilat kurulamad\u0131", Images.x);
      return false;
    }
  }

  private static boolean isInAnyOrganization(int civID) {
    for (int i = 0; i < Game.alliancesSpecial.size(); i++) {
      if (((Alliance)Game.alliancesSpecial.get(i)).isInAlliance(civID)) {
        return true;
      }
    }
    return false;
  }

  private static String buildUniqueName(String baseName) {
    String name = baseName;
    int index = 2;
    while (exists(name)) {
      name = baseName + " " + index;
      index++;
    }
    return name;
  }

  private static boolean exists(String name) {
    for (int i = 0; i < Game.alliancesSpecial.size(); i++) {
      if (((Alliance)Game.alliancesSpecial.get(i)).Name_Alliance.equals(name)) {
        return true;
      }
    }
    return false;
  }
}