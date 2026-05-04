package aoc.kingdoms.lukasz.league.canals;

import aoc.kingdoms.lukasz.jakowski.CFG;
import aoc.kingdoms.lukasz.jakowski.FileManager;
import aoc.kingdoms.lukasz.jakowski.Game;
import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
import aoc.kingdoms.lukasz.map.civilization.Civilization;
import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.utils.Json;
import java.util.Arrays;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class StrategicCanalManager {
  private static final String CONFIG_PATH = "Data/StrategicCanals/strategic_canals.json";
  private static final String EXTERNAL_CONFIG_PATH = "game/Data/StrategicCanals/strategic_canals.json";
  private static final HashMap<String, StrategicCanal> CANAL_BY_ID = new HashMap<String, StrategicCanal>();
  private static final List<StrategicCanal> CANALS = new ArrayList<StrategicCanal>();
  private static boolean initialized = false;

  private StrategicCanalManager() {}

  public static void LoadCanalsFromConfig() {
    CANALS.clear();
    CANAL_BY_ID.clear();
    Json json = new Json();
    ArrayList<StrategicCanalConfig> configs = tryLoadConfigs(json, FileManager.getSaveType(EXTERNAL_CONFIG_PATH));
    if (configs == null || configs.isEmpty()) {
      configs = tryLoadConfigs(json, FileManager.loadFile(CONFIG_PATH));
    }
    if (configs == null || configs.isEmpty()) {
      configs = buildDefaultConfigs();
    }
    try {
      for (int i = 0; i < configs.size(); i++) {
        StrategicCanal canal = new StrategicCanal((StrategicCanalConfig)configs.get(i));
        CANALS.add(canal);
        CANAL_BY_ID.put(canal.id, canal);
      }
      initialized = true;
      UpdateCanalControllers();
    } catch (Exception ex) {
      CFG.exceptionStack(ex);
      initialized = true;
    }
  }

  public static void ensureLoaded() {
    if (!initialized) {
      LoadCanalsFromConfig();
    }
  }

  public static List<StrategicCanal> getCanals() {
    ensureLoaded();
    return CANALS;
  }

  public static StrategicCanal getCanal(String canalId) {
    ensureLoaded();
    return (StrategicCanal)CANAL_BY_ID.get(canalId);
  }

  public static StrategicCanal getCanalByProvince(int provinceId) {
    ensureLoaded();
    for (int i = 0; i < CANALS.size(); i++) {
      StrategicCanal canal = (StrategicCanal)CANALS.get(i);
      if (canal.requiredProvinceIds.contains(Integer.valueOf(provinceId)) || canal.optionalProvinceIds.contains(Integer.valueOf(provinceId))) {
        return canal;
      }
    }
    return null;
  }

  public static StrategicCanal getControlledCanalByProvince(int provinceId, int civId) {
    UpdateCanalControllers();
    StrategicCanal canal = getCanalByProvince(provinceId);
    if (canal == null) {
      return null;
    }
    return (canal.controllerCountryId == civId && canal.status != CanalStatus.Contested) ? canal : null;
  }

  public static StrategicCanal getVisibleCanalByProvince(int provinceId, int civId) {
    UpdateCanalControllers();
    StrategicCanal canal = getCanalByProvince(provinceId);
    if (canal == null || civId <= 0 || provinceId < 0 || provinceId >= Game.getProvincesSize()) {
      return null;
    }
    if (canal.controllerCountryId == civId && canal.status != CanalStatus.Contested) {
      return canal;
    }
    return (Game.getProvince(provinceId) != null && Game.getProvince(provinceId).getCivID() == civId) ? canal : null;
  }

  public static boolean canPlayerOpenProvinceCanal(int provinceId, int civId) {
    return (getControlledCanalByProvince(provinceId, civId) != null);
  }

  public static List<StrategicCanal> getCanalsControlledBy(int civId) {
    ensureLoaded();
    List<StrategicCanal> out = new ArrayList<StrategicCanal>();
    for (int i = 0; i < CANALS.size(); i++) {
      StrategicCanal canal = (StrategicCanal)CANALS.get(i);
      if (canal.controllerCountryId == civId) {
        out.add(canal);
      }
    }
    return out;
  }

  public static boolean hasControlledCanal(int civId) {
    return !getCanalsControlledBy(civId).isEmpty();
  }

  public static String getControllerName(StrategicCanal canal) {
    if (canal == null || canal.controllerCountryId <= 0 || canal.controllerCountryId >= Game.getCivsSize()) {
      return "Tarafsiz";
    }
    return Game.getCiv(canal.controllerCountryId).getCivName();
  }

  public static String getStatusText(StrategicCanal canal) {
    return (canal == null || canal.status == null) ? CanalStatus.Contested.trName : canal.status.trName;
  }

  public static String getMonthlyIncomeText(StrategicCanal canal) {
    return "+" + CFG.getPrecision2(StrategicCanalBonusService.getAdjustedMonthlyGold(canal), 10);
  }

  public static int getControllerFlagCivID(StrategicCanal canal) {
    return (canal != null && canal.controllerCountryId > 0 && canal.controllerCountryId < Game.getCivsSize()) ? canal.controllerCountryId : Game.player.iCivID;
  }

  public static void UpdateCanalControllers() {
    ensureLoaded();
    for (int i = 0; i < CANALS.size(); i++) {
      StrategicCanal canal = (StrategicCanal)CANALS.get(i);
      int oldController = canal.controllerCountryId;
      int resolvedController = StrategicCanalControllerService.resolveController(canal);
      canal.lastControllerCountryId = oldController;
      if (resolvedController > 0) {
        canal.controllerCountryId = resolvedController;
        if (canal.status == CanalStatus.Contested) {
          canal.status = CanalStatus.Open;
        }
      } else {
        canal.controllerCountryId = -1;
        canal.status = CanalStatus.Contested;
      }
      if (oldController != canal.controllerCountryId) {
        handleOwnershipChange(canal, oldController, canal.controllerCountryId);
      }
    }
  }

  public static void recalculateCanal(String canalId, boolean keepController) {
    StrategicCanal canal = getCanal(canalId);
    if (canal == null) {
      return;
    }
    if (!keepController) {
      UpdateCanalControllers();
    }
    if (canal.status == CanalStatus.Damaged && canal.repairProgress <= 0 && canal.damagedUntilTurn > 0 && Game_Calendar.TURN_ID >= canal.damagedUntilTurn) {
      canal.status = CanalStatus.Open;
      canal.damagedUntilTurn = -1;
    }
  }

  public static void MonthlyTick() {
    ensureLoaded();
    UpdateCanalControllers();
    for (int i = 0; i < CANALS.size(); i++) {
      StrategicCanal canal = (StrategicCanal)CANALS.get(i);
      StrategicCanalDecisionService.monthlyCooldownTick(canal);
      tickRepair(canal);
      if (canal.controllerCountryId > 0 && canal.status != CanalStatus.Contested) {
        Civilization civ = Game.getCiv(canal.controllerCountryId);
        StrategicCanalBonusService.removeBonuses(civ, canal);
        StrategicCanalBonusService.applyBonuses(civ, canal);
        StrategicCanalAIService.EvaluateCanalDecisions(canal.controllerCountryId, canal);
      } else {
        canal.activeModifiers.clear();
      }
    }
    StrategicCanalEventService.TryTriggerCanalEvents();
  }

  public static ArrayList<StrategicCanalSaveData> buildSaveData() {
    ensureLoaded();
    ArrayList<StrategicCanalSaveData> out = new ArrayList<StrategicCanalSaveData>();
    for (int i = 0; i < CANALS.size(); i++) {
      StrategicCanal canal = (StrategicCanal)CANALS.get(i);
      StrategicCanalSaveData data = new StrategicCanalSaveData();
      data.canalId = canal.id;
      data.controllerCountryId = canal.controllerCountryId;
      data.lastControllerCountryId = canal.lastControllerCountryId;
      data.status = canal.status.id;
      data.blockedCountries = new ArrayList<Integer>(canal.blockedCountries);
      data.activeModifiers = new HashMap<String, Float>(canal.activeModifiers);
      data.decisionCooldowns = new HashMap<String, Integer>(canal.decisionCooldowns);
      data.damagedUntilTurn = canal.damagedUntilTurn;
      data.repairProgress = canal.repairProgress;
      data.transitFeeMultiplier = canal.transitFeeMultiplier;
      data.militarized = canal.militarized;
      out.add(data);
    }
    return out;
  }

  public static void restoreSaveData(List<StrategicCanalSaveData> dataList) {
    ensureLoaded();
    if (dataList == null) {
      UpdateCanalControllers();
      return;
    }
    for (int i = 0; i < dataList.size(); i++) {
      StrategicCanalSaveData data = (StrategicCanalSaveData)dataList.get(i);
      StrategicCanal canal = getCanal(data.canalId);
      if (canal == null) {
        continue;
      }
      canal.controllerCountryId = data.controllerCountryId;
      canal.lastControllerCountryId = data.lastControllerCountryId;
      canal.status = CanalStatus.fromId(data.status);
      canal.blockedCountries = new ArrayList<Integer>(data.blockedCountries);
      canal.activeModifiers = new HashMap<String, Float>(data.activeModifiers);
      canal.decisionCooldowns = new HashMap<String, Integer>(data.decisionCooldowns);
      canal.damagedUntilTurn = data.damagedUntilTurn;
      canal.repairProgress = data.repairProgress;
      canal.transitFeeMultiplier = (data.transitFeeMultiplier <= 0.0F) ? 1.0F : data.transitFeeMultiplier;
      canal.militarized = data.militarized;
    }
    UpdateCanalControllers();
  }

  private static void tickRepair(StrategicCanal canal) {
    if (canal.status != CanalStatus.Damaged || canal.repairProgress <= 0) {
      return;
    }
    canal.repairProgress--;
    if (canal.repairProgress <= 0) {
      canal.status = CanalStatus.Open;
      canal.damagedUntilTurn = -1;
      if (Game.player.iCivID == canal.controllerCountryId) {
        Game.menuManager.addToastPositive("Kanal", "yeniden acildi.", aoc.kingdoms.lukasz.textures.Images.diplomacy);
      }
    }
  }

  private static void handleOwnershipChange(StrategicCanal canal, int oldController, int newController) {
    if (oldController > 0) {
      StrategicCanalBonusService.removeBonuses(Game.getCiv(oldController), canal);
    }
  }

  private static ArrayList<StrategicCanalConfig> buildDefaultConfigs() {
    ArrayList<StrategicCanalConfig> out = new ArrayList<StrategicCanalConfig>();

    StrategicCanalConfig suez = new StrategicCanalConfig();
    suez.id = "suez_canal";
    suez.name = "Suez Canal";
    suez.displayName = "Suveys Kanali";
    suez.description = "Akdeniz ile Kizildeniz arasindaki stratejik gecis noktasi.";
    suez.requiredProvinceIds.add(Integer.valueOf(2683));
    suez.monthlyGoldBonus = 250.0F;
    suez.monthlyPrestigeBonus = 2.0F;
    suez.diplomacyPowerBonus = 5.0F;
    suez.navalCapacityBonus = 0.05F;
    suez.oilTransportBonus = 0.10F;
    suez.allowedDecisions.add(CanalDecision.IncreaseTransitFee.id);
    suez.allowedDecisions.add(CanalDecision.CloseToEnemies.id);
    suez.allowedDecisions.add(CanalDecision.OpenCanal.id);
    suez.allowedDecisions.add(CanalDecision.MilitarizeCanalZone.id);
    suez.allowedDecisions.add(CanalDecision.RepairCanal.id);
    out.add(suez);

    StrategicCanalConfig panama = new StrategicCanalConfig();
    panama.id = "panama_canal";
    panama.name = "Panama Canal";
    panama.displayName = "Panama Kanali";
    panama.description = "Atlantik ve Pasifik arasindaki stratejik gecis noktasi.";
    panama.requiredProvinceIds.add(Integer.valueOf(-1));
    panama.monthlyGoldBonus = 220.0F;
    panama.monthlyPrestigeBonus = 2.0F;
    panama.diplomacyPowerBonus = 4.0F;
    panama.navalCapacityBonus = 0.05F;
    panama.oilTransportBonus = 0.05F;
    panama.allowedDecisions.add(CanalDecision.IncreaseTransitFee.id);
    panama.allowedDecisions.add(CanalDecision.CloseToEnemies.id);
    panama.allowedDecisions.add(CanalDecision.OpenCanal.id);
    panama.allowedDecisions.add(CanalDecision.MilitarizeCanalZone.id);
    panama.allowedDecisions.add(CanalDecision.RepairCanal.id);
    out.add(panama);

    StrategicCanalConfig istanbul = new StrategicCanalConfig();
    istanbul.id = "istanbul_straits";
    istanbul.name = "Turkish Straits";
    istanbul.displayName = "Turk Bogazlari";
    istanbul.description = "Karadeniz ile Marmara ve Ege hattini baglayan stratejik gecis sistemi.";
    istanbul.type = "strait";
    istanbul.requiredProvinceIds.add(Integer.valueOf(1127));
    istanbul.requiredProvinceIds.add(Integer.valueOf(1116));
    istanbul.requiredProvinceIds.add(Integer.valueOf(1114));
    istanbul.requiredProvinceIds.add(Integer.valueOf(12131));
    istanbul.monthlyGoldBonus = 180.0F;
    istanbul.monthlyPrestigeBonus = 2.0F;
    istanbul.diplomacyPowerBonus = 6.0F;
    istanbul.navalCapacityBonus = 0.03F;
    istanbul.oilTransportBonus = 0.05F;
    istanbul.allowedDecisions.add(CanalDecision.IncreaseTransitFee.id);
    istanbul.allowedDecisions.add(CanalDecision.CloseToEnemies.id);
    istanbul.allowedDecisions.add(CanalDecision.OpenCanal.id);
    istanbul.allowedDecisions.add(CanalDecision.MilitarizeCanalZone.id);
    istanbul.allowedDecisions.add(CanalDecision.RepairCanal.id);
    out.add(istanbul);

    StrategicCanalConfig canakkale = new StrategicCanalConfig();
    canakkale.id = "canakkale_strait";
    canakkale.name = "Dardanelles Strait";
    canakkale.displayName = "Canakkale Bogazi";
    canakkale.description = "Ege Denizi ile Marmara Denizi arasindaki stratejik bogaz hatti.";
    canakkale.type = "strait";
    canakkale.requiredProvinceIds.add(Integer.valueOf(1085));
    canakkale.requiredProvinceIds.add(Integer.valueOf(2206));
    canakkale.monthlyGoldBonus = 170.0F;
    canakkale.monthlyPrestigeBonus = 2.0F;
    canakkale.diplomacyPowerBonus = 6.0F;
    canakkale.navalCapacityBonus = 0.03F;
    canakkale.oilTransportBonus = 0.04F;
    canakkale.allowedDecisions.add(CanalDecision.IncreaseTransitFee.id);
    canakkale.allowedDecisions.add(CanalDecision.CloseToEnemies.id);
    canakkale.allowedDecisions.add(CanalDecision.OpenCanal.id);
    canakkale.allowedDecisions.add(CanalDecision.MilitarizeCanalZone.id);
    canakkale.allowedDecisions.add(CanalDecision.RepairCanal.id);
    out.add(canakkale);

    StrategicCanalConfig hormuz = new StrategicCanalConfig();
    hormuz.id = "hormuz_strait";
    hormuz.name = "Strait of Hormuz";
    hormuz.displayName = "Hurmuz Bogazi";
    hormuz.description = "Basra Korfezi cikisini kontrol eden kritik enerji gecis hatti.";
    hormuz.type = "strait";
    hormuz.requiredProvinceIds.add(Integer.valueOf(13887));
    hormuz.requiredProvinceIds.add(Integer.valueOf(12285));
    hormuz.monthlyGoldBonus = 240.0F;
    hormuz.monthlyPrestigeBonus = 2.0F;
    hormuz.diplomacyPowerBonus = 7.0F;
    hormuz.navalCapacityBonus = 0.03F;
    hormuz.oilTransportBonus = 0.12F;
    hormuz.allowedDecisions.add(CanalDecision.IncreaseTransitFee.id);
    hormuz.allowedDecisions.add(CanalDecision.CloseToEnemies.id);
    hormuz.allowedDecisions.add(CanalDecision.OpenCanal.id);
    hormuz.allowedDecisions.add(CanalDecision.MilitarizeCanalZone.id);
    hormuz.allowedDecisions.add(CanalDecision.RepairCanal.id);
    out.add(hormuz);

    StrategicCanalConfig gibraltar = new StrategicCanalConfig();
    gibraltar.id = "gibraltar_strait";
    gibraltar.name = "Strait of Gibraltar";
    gibraltar.displayName = "Cebelitarik Bogazi";
    gibraltar.description = "Atlantik Okyanusu ile Akdeniz arasindaki stratejik gecis hatti.";
    gibraltar.type = "strait";
    gibraltar.requiredProvinceIds.add(Integer.valueOf(85));
    gibraltar.requiredProvinceIds.add(Integer.valueOf(10021));
    gibraltar.monthlyGoldBonus = 210.0F;
    gibraltar.monthlyPrestigeBonus = 2.0F;
    gibraltar.diplomacyPowerBonus = 6.0F;
    gibraltar.navalCapacityBonus = 0.04F;
    gibraltar.oilTransportBonus = 0.05F;
    gibraltar.allowedDecisions.add(CanalDecision.IncreaseTransitFee.id);
    gibraltar.allowedDecisions.add(CanalDecision.CloseToEnemies.id);
    gibraltar.allowedDecisions.add(CanalDecision.OpenCanal.id);
    gibraltar.allowedDecisions.add(CanalDecision.MilitarizeCanalZone.id);
    gibraltar.allowedDecisions.add(CanalDecision.RepairCanal.id);
    out.add(gibraltar);

    return out;
  }

  private static ArrayList<StrategicCanalConfig> tryLoadConfigs(Json json, FileHandle handle) {
    try {
      if (handle == null || !handle.exists()) {
        return null;
      }
      String raw = handle.readString("UTF-8");
      StrategicCanalConfig[] configsArray = (StrategicCanalConfig[])json.fromJson(StrategicCanalConfig[].class, raw);
      if (configsArray != null && configsArray.length > 0) {
        ArrayList<StrategicCanalConfig> parsedArray = new ArrayList<StrategicCanalConfig>(Arrays.asList(configsArray));
        if (isUsableConfigList(parsedArray)) {
          return parsedArray;
        }
      }
      ArrayList<StrategicCanalConfig> parsedList = (ArrayList<StrategicCanalConfig>)json.fromJson(ArrayList.class, StrategicCanalConfig.class, raw);
      if (isUsableConfigList(parsedList)) {
        return parsedList;
      }
      return parseConfigsFallback(raw);
    } catch (Exception ex) {
      try {
        String raw = handle.readString("UTF-8");
        ArrayList<StrategicCanalConfig> fallback = parseConfigsFallback(raw);
        if (isUsableConfigList(fallback)) {
          return fallback;
        }
      } catch (Exception ignored) {}
      CFG.exceptionStack(ex);
      return null;
    }
  }

  private static boolean isUsableConfigList(List<StrategicCanalConfig> configs) {
    if (configs == null || configs.isEmpty()) {
      return false;
    }
    for (int i = 0; i < configs.size(); i++) {
      StrategicCanalConfig config = (StrategicCanalConfig)configs.get(i);
      if (config != null && config.id != null && config.id.length() > 0 && config.requiredProvinceIds != null) {
        return true;
      }
    }
    return false;
  }

  private static ArrayList<StrategicCanalConfig> parseConfigsFallback(String raw) {
    ArrayList<StrategicCanalConfig> out = new ArrayList<StrategicCanalConfig>();
    if (raw == null || raw.length() == 0) {
      return out;
    }
    List<String> objects = splitJsonObjects(raw);
    for (int i = 0; i < objects.size(); i++) {
      StrategicCanalConfig config = parseSingleConfig((String)objects.get(i));
      if (config != null && config.id != null && config.id.length() > 0) {
        out.add(config);
      }
    }
    return out;
  }

  private static List<String> splitJsonObjects(String raw) {
    ArrayList<String> objects = new ArrayList<String>();
    int depth = 0;
    int start = -1;
    boolean inString = false;
    boolean escaped = false;
    for (int i = 0; i < raw.length(); i++) {
      char c = raw.charAt(i);
      if (escaped) {
        escaped = false;
        continue;
      }
      if (c == '\\') {
        escaped = true;
        continue;
      }
      if (c == '"') {
        inString = !inString;
        continue;
      }
      if (inString) {
        continue;
      }
      if (c == '{') {
        if (depth == 0) {
          start = i;
        }
        depth++;
      } else if (c == '}') {
        depth--;
        if (depth == 0 && start >= 0) {
          objects.add(raw.substring(start, i + 1));
          start = -1;
        }
      }
    }
    return objects;
  }

  private static StrategicCanalConfig parseSingleConfig(String objectRaw) {
    if (objectRaw == null || objectRaw.length() == 0) {
      return null;
    }
    StrategicCanalConfig config = new StrategicCanalConfig();
    config.id = parseStringValue(objectRaw, "id", config.id);
    config.name = parseStringValue(objectRaw, "name", config.name);
    config.displayName = parseStringValue(objectRaw, "displayName", config.displayName);
    config.description = parseStringValue(objectRaw, "description", config.description);
    config.type = parseStringValue(objectRaw, "type", config.type);
    config.requiredProvinceIds = parseIntArrayValue(objectRaw, "requiredProvinceIds");
    config.optionalProvinceIds = parseIntArrayValue(objectRaw, "optionalProvinceIds");
    config.monthlyGoldBonus = parseFloatValue(objectRaw, "monthlyGoldBonus", config.monthlyGoldBonus);
    config.monthlyPrestigeBonus = parseFloatValue(objectRaw, "monthlyPrestigeBonus", config.monthlyPrestigeBonus);
    config.diplomacyPowerBonus = parseFloatValue(objectRaw, "diplomacyPowerBonus", config.diplomacyPowerBonus);
    config.navalCapacityBonus = parseFloatValue(objectRaw, "navalCapacityBonus", config.navalCapacityBonus);
    config.oilTransportBonus = parseFloatValue(objectRaw, "oilTransportBonus", config.oilTransportBonus);
    config.canBeClosed = parseBooleanValue(objectRaw, "canBeClosed", config.canBeClosed);
    config.canChargeTransitFee = parseBooleanValue(objectRaw, "canChargeTransitFee", config.canChargeTransitFee);
    config.allowedDecisions = parseStringArrayValue(objectRaw, "allowedDecisions");
    config.blockedCountries = parseIntArrayValue(objectRaw, "blockedCountries");
    config.status = parseStringValue(objectRaw, "status", config.status);
    return config;
  }

  private static String parseStringValue(String raw, String key, String defaultValue) {
    Matcher matcher = Pattern.compile("\"" + Pattern.quote(key) + "\"\\s*:\\s*\"([^\"]*)\"").matcher(raw);
    return matcher.find() ? matcher.group(1) : defaultValue;
  }

  private static float parseFloatValue(String raw, String key, float defaultValue) {
    Matcher matcher = Pattern.compile("\"" + Pattern.quote(key) + "\"\\s*:\\s*(-?[0-9]+(?:\\.[0-9]+)?)").matcher(raw);
    if (!matcher.find()) {
      return defaultValue;
    }
    try {
      return Float.parseFloat(matcher.group(1));
    } catch (Exception ex) {
      return defaultValue;
    }
  }

  private static boolean parseBooleanValue(String raw, String key, boolean defaultValue) {
    Matcher matcher = Pattern.compile("\"" + Pattern.quote(key) + "\"\\s*:\\s*(true|false)").matcher(raw);
    return matcher.find() ? Boolean.parseBoolean(matcher.group(1)) : defaultValue;
  }

  private static ArrayList<Integer> parseIntArrayValue(String raw, String key) {
    ArrayList<Integer> out = new ArrayList<Integer>();
    Matcher matcher = Pattern.compile("\"" + Pattern.quote(key) + "\"\\s*:\\s*\\[(.*?)\\]", Pattern.DOTALL).matcher(raw);
    if (!matcher.find()) {
      return out;
    }
    String[] values = matcher.group(1).split(",");
    for (int i = 0; i < values.length; i++) {
      String value = values[i].trim();
      if (value.length() == 0) {
        continue;
      }
      try {
        out.add(Integer.valueOf(Integer.parseInt(value)));
      } catch (Exception ex) {}
    }
    return out;
  }

  private static ArrayList<String> parseStringArrayValue(String raw, String key) {
    ArrayList<String> out = new ArrayList<String>();
    Matcher matcher = Pattern.compile("\"" + Pattern.quote(key) + "\"\\s*:\\s*\\[(.*?)\\]", Pattern.DOTALL).matcher(raw);
    if (!matcher.find()) {
      return out;
    }
    Matcher valueMatcher = Pattern.compile("\"([^\"]*)\"").matcher(matcher.group(1));
    while (valueMatcher.find()) {
      out.add(valueMatcher.group(1));
    }
    return out;
  }
}
