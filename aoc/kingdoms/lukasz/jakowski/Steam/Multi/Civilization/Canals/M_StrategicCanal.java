package aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization.Canals;

import aoc.kingdoms.lukasz.jakowski.CFG;
import aoc.kingdoms.lukasz.jakowski.Game;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_Helper;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_MessageType;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.SteamMultiManager;
import aoc.kingdoms.lukasz.league.canals.CanalDecision;
import aoc.kingdoms.lukasz.league.canals.StrategicCanal;
import aoc.kingdoms.lukasz.league.canals.StrategicCanalDecisionService;
import aoc.kingdoms.lukasz.league.canals.StrategicCanalManager;
import aoc.kingdoms.lukasz.league.canals.StrategicCanalPopup;
import java.nio.ByteBuffer;

public class M_StrategicCanal {
  public static final int OP_EXECUTE_DECISION = 0;
  public static final int OP_ADJUST_FEE = 1;
  public static final int OP_SET_BLOCKED_COUNTRY = 2;
  public static final int OP_CLEAR_BLOCKED_COUNTRIES = 3;
  public static final int OP_BLOCK_ENEMY_COUNTRIES = 4;

  public static boolean executeDecision(int actorCountryId, String canalId, CanalDecision decision) {
    return applyOperation(actorCountryId, canalId, OP_EXECUTE_DECISION, 0.0F, -1, false, decision, false);
  }

  public static boolean adjustTransitFee(int actorCountryId, String canalId, float delta) {
    return applyOperation(actorCountryId, canalId, OP_ADJUST_FEE, delta, -1, false, null, false);
  }

  public static boolean setBlockedCountry(int actorCountryId, String canalId, int targetCountryId, boolean blocked) {
    return applyOperation(actorCountryId, canalId, OP_SET_BLOCKED_COUNTRY, 0.0F, targetCountryId, blocked, null, false);
  }

  public static boolean clearBlockedCountries(int actorCountryId, String canalId) {
    return applyOperation(actorCountryId, canalId, OP_CLEAR_BLOCKED_COUNTRIES, 0.0F, -1, false, null, false);
  }

  public static boolean blockEnemyCountries(int actorCountryId, String canalId) {
    return applyOperation(actorCountryId, canalId, OP_BLOCK_ENEMY_COUNTRIES, 0.0F, -1, false, null, false);
  }

  public static void readRequestHost(ByteBuffer buffer) {
    try {
      PacketData data = readPacket(buffer);
      applyOperation(data.actorCountryId, data.canalId, data.operation, data.delta, data.targetCountryId, data.blocked, data.decision, false);
    } catch (Exception ex) {
      CFG.exceptionStack(ex);
    }
  }

  public static void readCommand(ByteBuffer buffer) {
    try {
      PacketData data = readPacket(buffer);
      applyOperation(data.actorCountryId, data.canalId, data.operation, data.delta, data.targetCountryId, data.blocked, data.decision, true);
    } catch (Exception ex) {
      CFG.exceptionStack(ex);
    }
  }

  private static boolean applyOperation(int actorCountryId, String canalId, int operation, float delta, int targetCountryId, boolean blocked, CanalDecision decision, boolean fromCommand) {
    try {
      StrategicCanalManager.ensureLoaded();
      StrategicCanal canal = StrategicCanalManager.getCanal(canalId);
      if (canal == null) {
        return false;
      }
      if (!fromCommand && isMultiplayerActive()) {
        if (SteamMultiManager.isHost()) {
          boolean applied = applyLocal(actorCountryId, canal, operation, delta, targetCountryId, blocked, decision);
          if (applied) {
            serializeCommand(actorCountryId, canalId, operation, delta, targetCountryId, blocked, decision);
          }
          return applied;
        } 
        sendRequest(actorCountryId, canalId, operation, delta, targetCountryId, blocked, decision);
        return true;
      } 
      boolean appliedLocal = applyLocal(actorCountryId, canal, operation, delta, targetCountryId, blocked, decision);
      if (appliedLocal) {
        StrategicCanalPopup.refreshCurrent();
      }
      return appliedLocal;
    } catch (Exception ex) {
      CFG.exceptionStack(ex);
      return false;
    } 
  }

  private static boolean applyLocal(int actorCountryId, StrategicCanal canal, int operation, float delta, int targetCountryId, boolean blocked, CanalDecision decision) {
    switch (operation) {
      case OP_EXECUTE_DECISION:
        return StrategicCanalDecisionService.executeDecision(actorCountryId, canal, decision);
      case OP_ADJUST_FEE:
        return StrategicCanalDecisionService.adjustTransitFee(actorCountryId, canal, delta);
      case OP_SET_BLOCKED_COUNTRY:
        return StrategicCanalDecisionService.setCountryBlocked(actorCountryId, canal, targetCountryId, blocked);
      case OP_CLEAR_BLOCKED_COUNTRIES:
        return StrategicCanalDecisionService.clearBlockedCountries(actorCountryId, canal);
      case OP_BLOCK_ENEMY_COUNTRIES:
        return StrategicCanalDecisionService.blockEnemyCountries(actorCountryId, canal);
    } 
    return false;
  }

  private static void sendRequest(int actorCountryId, String canalId, int operation, float delta, int targetCountryId, boolean blocked, CanalDecision decision) {
    try {
      ByteBuffer buffer = buildBuffer(M_MessageType.STRATEGIC_CANAL_REQUEST, actorCountryId, canalId, operation, delta, targetCountryId, blocked, decision);
      SteamMultiManager.sendDataToHost_Command(buffer);
    } catch (Exception ex) {
      CFG.exceptionStack(ex);
    } 
  }

  private static void serializeCommand(int actorCountryId, String canalId, int operation, float delta, int targetCountryId, boolean blocked, CanalDecision decision) {
    try {
      ByteBuffer buffer = buildBuffer(M_MessageType.STRATEGIC_CANAL_COMMAND, actorCountryId, canalId, operation, delta, targetCountryId, blocked, decision);
      SteamMultiManager.sendDataToPlayers_Command(buffer);
    } catch (Exception ex) {
      CFG.exceptionStack(ex);
    } 
  }

  private static ByteBuffer buildBuffer(M_MessageType messageType, int actorCountryId, String canalId, int operation, float delta, int targetCountryId, boolean blocked, CanalDecision decision) {
    int stringSize = M_Helper.calculateStringSize(canalId);
    ByteBuffer buffer = ByteBuffer.allocateDirect(32 + stringSize);
    buffer.putInt(messageType.ordinal());
    buffer.putInt(actorCountryId);
    M_Helper.writeStringToBuffer(buffer, canalId);
    buffer.putInt(operation);
    buffer.putFloat(delta);
    buffer.putInt(targetCountryId);
    M_Helper.putBoolean(buffer, blocked);
    buffer.putInt((decision == null) ? -1 : decision.ordinal());
    buffer.flip();
    return buffer;
  }

  private static PacketData readPacket(ByteBuffer buffer) {
    PacketData data = new PacketData();
    data.actorCountryId = buffer.getInt();
    data.canalId = M_Helper.readStringFromBuffer(buffer);
    data.operation = buffer.getInt();
    data.delta = buffer.getFloat();
    data.targetCountryId = buffer.getInt();
    data.blocked = M_Helper.readBoolean(buffer);
    int decisionOrdinal = buffer.getInt();
    data.decision = (decisionOrdinal >= 0 && decisionOrdinal < CanalDecision.values().length) ? CanalDecision.values()[decisionOrdinal] : null;
    return data;
  }

  private static boolean isMultiplayerActive() {
    return (SteamMultiManager.lobbyData != null && SteamMultiManager.lobbyData.lobbyID != null && Game.player.iCivID > 0);
  }

  private static class PacketData {
    int actorCountryId;
    String canalId;
    int operation;
    float delta;
    int targetCountryId;
    boolean blocked;
    CanalDecision decision;
  }
}
