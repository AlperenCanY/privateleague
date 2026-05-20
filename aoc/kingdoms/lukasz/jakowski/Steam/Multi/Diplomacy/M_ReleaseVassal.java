package aoc.kingdoms.lukasz.jakowski.Steam.Multi.Diplomacy;

import aoc.kingdoms.lukasz.jakowski.CFG;
import aoc.kingdoms.lukasz.jakowski.Game;
import aoc.kingdoms.lukasz.jakowski.GameValues;
import aoc.kingdoms.lukasz.jakowski.Game_Ages;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_MessageType;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.SteamMultiManager;
import aoc.kingdoms.lukasz.map.civilization.CivilizationRanking;
import aoc.kingdoms.lukasz.menusInGame.InGame;
import aoc.kingdoms.lukasz.menusInGame.InGame_ReleaseAVassal;
import aoc.kingdoms.lukasz.menusInGame.Info.InGame_Info;
import aoc.kingdoms.lukasz.textures.Images;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

public class M_ReleaseVassal {
  public static final int OP_CODE = -881002;

  private static boolean isNetworkGame() {
    return (SteamMultiManager.lobbyData != null && SteamMultiManager.lobbyData.lobbyID != null && SteamMultiManager.lobbyData.gameStarted);
  }

  public static boolean applyReleaseVassal(InGame_ReleaseAVassal.ReleaseVassalData data, boolean fromNetwork) {
    try {
      boolean networkGame = isNetworkGame();
      if (!fromNetwork && !networkGame) {
        return false;
      }
      if (data == null) {
        return networkGame;
      }
      int[] provinces = new int[data.lProvinces.size()];
      for (int i = 0; i < data.lProvinces.size(); i++) {
        provinces[i] = ((Integer)data.lProvinces.get(i)).intValue();
      }
      return applyReleaseVassal(data.iLordID, data.iCivID, provinces, data.changeGovernment, data.changeReligion, data.liberateVassal, fromNetwork);
    } catch (Exception exception) {
      CFG.exceptionStack(exception);
      return false;
    }
  }

  public static boolean applyReleaseVassal(int lordCivID, int vassalCivID, int[] provinces, boolean changeGovernment, boolean changeReligion, boolean liberateVassal, boolean fromNetwork) {
    try {
      boolean networkGame = isNetworkGame();
      if (!fromNetwork && !networkGame) {
        return false;
      }
      provinces = sanitizeProvinces(lordCivID, provinces);
      if (!canReleaseVassal(lordCivID, vassalCivID, provinces)) {
        if (!fromNetwork && networkGame) {
          Game.menuManager.addToast_Error(Game.lang.get("Provinces") + ": 0", Images.provinces);
          return true;
        }
        return false;
      }
      if (!fromNetwork && networkGame) {
        if (SteamMultiManager.isHost()) {
          serializeCommand(lordCivID, vassalCivID, provinces, changeGovernment, changeReligion, liberateVassal);
        } else {
          requestCommand(lordCivID, vassalCivID, provinces, changeGovernment, changeReligion, liberateVassal);
          return true;
        }
      }
      return applyReleaseVassalCommand(lordCivID, vassalCivID, provinces, changeGovernment, changeReligion, liberateVassal);
    } catch (Exception exception) {
      CFG.exceptionStack(exception);
      return false;
    }
  }

  public static void requestCommand(int lordCivID, int vassalCivID, int[] provinces, boolean changeGovernment, boolean changeReligion, boolean liberateVassal) {
    writeCommand(M_MessageType.DIPLOMACY_ANNEX_VASSAL_REQUEST, lordCivID, vassalCivID, provinces, changeGovernment, changeReligion, liberateVassal, true);
  }

  public static void serializeCommand(int lordCivID, int vassalCivID, int[] provinces, boolean changeGovernment, boolean changeReligion, boolean liberateVassal) {
    writeCommand(M_MessageType.DIPLOMACY_ANNEX_VASSAL_COMMAND, lordCivID, vassalCivID, provinces, changeGovernment, changeReligion, liberateVassal, false);
  }

  private static void writeCommand(M_MessageType messageType, int lordCivID, int vassalCivID, int[] provinces, boolean changeGovernment, boolean changeReligion, boolean liberateVassal, boolean toHost) {
    try {
      int count = (provinces == null) ? 0 : provinces.length;
      ByteBuffer byteBuffer = ByteBuffer.allocateDirect(4 * (8 + count));
      byteBuffer.putInt(messageType.ordinal());
      byteBuffer.putInt(OP_CODE);
      byteBuffer.putInt(lordCivID);
      byteBuffer.putInt(vassalCivID);
      byteBuffer.putInt(changeGovernment ? 1 : 0);
      byteBuffer.putInt(changeReligion ? 1 : 0);
      byteBuffer.putInt(liberateVassal ? 1 : 0);
      byteBuffer.putInt(count);
      for (int i = 0; i < count; i++) {
        byteBuffer.putInt(provinces[i]);
      }
      byteBuffer.flip();
      if (toHost) {
        SteamMultiManager.sendDataToHost_Command(byteBuffer);
      } else {
        SteamMultiManager.sendDataToPlayers_Command(byteBuffer);
      }
    } catch (Exception exception) {
      CFG.exceptionStack(exception);
    }
  }

  public static void readRequestHostTail(ByteBuffer byteBuffer) {
    try {
      PacketData data = readPacketTail(byteBuffer);
      applyReleaseVassal(data.lordCivID, data.vassalCivID, data.provinces, data.changeGovernment, data.changeReligion, data.liberateVassal, false);
    } catch (Exception exception) {
      CFG.exceptionStack(exception);
    }
  }

  public static void readCommandTail(ByteBuffer byteBuffer) {
    try {
      PacketData data = readPacketTail(byteBuffer);
      applyReleaseVassalCommand(data.lordCivID, data.vassalCivID, data.provinces, data.changeGovernment, data.changeReligion, data.liberateVassal, false);
    } catch (Exception exception) {
      CFG.exceptionStack(exception);
    }
  }

  private static PacketData readPacketTail(ByteBuffer byteBuffer) {
    PacketData data = new PacketData();
    data.lordCivID = byteBuffer.getInt();
    data.vassalCivID = byteBuffer.getInt();
    data.changeGovernment = (byteBuffer.getInt() == 1);
    data.changeReligion = (byteBuffer.getInt() == 1);
    data.liberateVassal = (byteBuffer.getInt() == 1);
    int count = Math.max(0, byteBuffer.getInt());
    count = Math.min(count, byteBuffer.remaining() / 4);
    data.provinces = new int[count];
    for (int i = 0; i < count; i++) {
      data.provinces[i] = byteBuffer.getInt();
    }
    return data;
  }

  private static int[] sanitizeProvinces(int lordCivID, int[] provinces) {
    if (provinces == null || provinces.length == 0) {
      return new int[0];
    }
    List<Integer> out = new ArrayList<>();
    for (int i = 0; i < provinces.length; i++) {
      int provinceID = provinces[i];
      try {
        if (provinceID >= 0 && Game.getProvince(provinceID).getCivID() == lordCivID && !out.contains(Integer.valueOf(provinceID))) {
          out.add(Integer.valueOf(provinceID));
        }
      } catch (Exception exception) {
        CFG.exceptionStack(exception);
      }
    }
    int[] sanitized = new int[out.size()];
    for (int i = 0; i < out.size(); i++) {
      sanitized[i] = ((Integer)out.get(i)).intValue();
    }
    return sanitized;
  }

  private static boolean canReleaseVassal(int lordCivID, int vassalCivID, int[] provinces) {
    return (lordCivID > 0 && vassalCivID > 0 && lordCivID != vassalCivID && provinces != null && provinces.length > 0 && Game.getCiv(vassalCivID).getNumOfProvinces() == 0);
  }

  public static boolean applyReleaseVassalCommand(final int lordCivID, final int vassalCivID, int[] provinces, boolean changeGovernment, boolean changeReligion, boolean liberateVassal) {
    return applyReleaseVassalCommand(lordCivID, vassalCivID, provinces, changeGovernment, changeReligion, liberateVassal, true);
  }

  public static boolean applyReleaseVassalCommand(final int lordCivID, final int vassalCivID, int[] provinces, boolean changeGovernment, boolean changeReligion, boolean liberateVassal, boolean updateUI) {
    try {
      if (!canReleaseVassal(lordCivID, vassalCivID, provinces)) {
        return false;
      }
      for (int i = provinces.length - 1; i >= 0; i--) {
        int provinceID = provinces[i];
        if (provinceID >= 0 && Game.getProvince(provinceID).getCivID() == lordCivID) {
          Game.getProvince(provinceID).setCivID(vassalCivID);
        }
      }
      Game.getCiv(vassalCivID).setPuppetOfCivID(liberateVassal ? vassalCivID : lordCivID);
      if (Game.getCiv(vassalCivID).fGold < 25.0F) {
        Game.getCiv(vassalCivID).fGold = 25.0F;
      }
      if (Game.getCiv(vassalCivID).fLegacy < 25.0F) {
        Game.getCiv(vassalCivID).fLegacy = 25.0F;
      }
      if (Game.getCiv(vassalCivID).fDiplomacy < 25.0F) {
        Game.getCiv(vassalCivID).fDiplomacy = 25.0F;
      }
      try {
        for (int i = 0; i < Game.getCiv(lordCivID).lTechResearched.size(); i++) {
          if (((Boolean)Game.getCiv(lordCivID).lTechResearched.get(i)).booleanValue() && !Game.getCiv(vassalCivID).getTechResearched(i)) {
            Game.getCiv(lordCivID).addTechnology(i, true);
          }
        }
      } catch (Exception exception) {}
      if (changeReligion && Game.getCiv(vassalCivID).getReligionID() != Game.getCiv(lordCivID).getReligionID()) {
        Game.getCiv(vassalCivID).setReligionID_UpdateBonuses(Game.getCiv(lordCivID).getReligionID());
      }
      if (changeGovernment && Game.getCiv(vassalCivID).getIdeologyID() != Game.getCiv(lordCivID).getIdeologyID()) {
        Game.addSimpleTask(new Game.SimpleTask("changeGovernmentType" + vassalCivID + "_" + Game.getCiv(lordCivID).getIdeologyID(), vassalCivID, Game.getCiv(lordCivID).getIdeologyID()) {
          public void update() {
            Game.ideologiesManager.changeGovernmentType(this.id, this.id2, true);
            Game.getCiv(this.id).fGold += GameValues.government.CHANGE_GOVERNMENT_COST;
            Game.getCiv(this.id).fLegacy += GameValues.government.CHANGE_GOVERNMENT_COST_LEGACY;
          }
        });
      }
      if (Game.getCiv(vassalCivID).getCapitalProvinceID() < 0 || Game.getProvince(Game.getCiv(vassalCivID).getCapitalProvinceID()).getCivID() != vassalCivID) {
        Game.getCiv(vassalCivID).moveCapital_ToLargestProvince();
      } else if (Game.getCiv(vassalCivID).getCapitalProvinceID() >= 0 && Game.getProvince(Game.getCiv(vassalCivID).getCapitalProvinceID()).getCivID() == vassalCivID) {
        Game.getProvince(Game.getCiv(vassalCivID).getCapitalProvinceID()).setIsCapital(true);
      }
      CivilizationRanking.buildCivilizationRanking();
      if (updateUI && (lordCivID == Game.player.iCivID || vassalCivID == Game.player.iCivID)) {
        InGame_Info.iCivID = lordCivID;
        InGame_Info.iCivID2 = vassalCivID;
        Game.menuManager.rebuildInGame_Info(liberateVassal ? Game.lang.get("Liberation") : Game.lang.get(Game_Ages.getVassal()), Game.getCiv(vassalCivID).getCivName());
        InGame_Info.imgID = Images.infoCrown;
        Game.menuManager.setVisibleInGame_CurrentSituation(false);
        if (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_RELEASE_VASSAL) {
          Game.mapModes.setActiveViewID(Game.mapModes.MODE_DEFAULT);
        }
        if (!Game.menuManager.getVisibleInGame_Court()) {
          InGame.action1();
        }
      }
      return true;
    } catch (Exception exception) {
      CFG.exceptionStack(exception);
      return false;
    }
  }

  private static class PacketData {
    int lordCivID;
    int vassalCivID;
    int[] provinces;
    boolean changeGovernment;
    boolean changeReligion;
    boolean liberateVassal;
  }
}
