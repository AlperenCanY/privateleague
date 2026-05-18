package aoc.kingdoms.lukasz.jakowski.Steam.Multi;

import com.codedisaster.steamworks.SteamAPICall;
import com.codedisaster.steamworks.SteamFriends;
import com.codedisaster.steamworks.SteamFriendsCallback;
import com.codedisaster.steamworks.SteamID;
import java.lang.reflect.Field;
import sun.misc.Unsafe;

public class VDSFriends extends SteamFriends {
  public VDSFriends() {
    super((SteamFriendsCallback)null);
  }

  public static SteamFriends createProxy() {
    try {
      Field field = Unsafe.class.getDeclaredField("theUnsafe");
      field.setAccessible(true);
      return (SteamFriends)((Unsafe)field.get(null)).allocateInstance(VDSFriends.class);
    } catch (Throwable ignored) {
      try {
        return new VDSFriends();
      } catch (Throwable ignoredAgain) {
        return null;
      }
    }
  }

  public String getPersonaName() {
    return VDSClient.getPlayerName();
  }

  public SteamAPICall setPersonaName(String name) {
    return null;
  }

  public String getFriendPersonaName(SteamID steamID) {
    return VDSClient.getLobbyMemberName(steamID);
  }

  public boolean requestUserInformation(SteamID steamID, boolean requireNameOnly) {
    return true;
  }

  public int getSmallFriendAvatar(SteamID steamID) {
    return 0;
  }

  public int getMediumFriendAvatar(SteamID steamID) {
    return 0;
  }

  public int getLargeFriendAvatar(SteamID steamID) {
    return 0;
  }

  public void dispose() {}
}
