package aoc.kingdoms.lukasz.league.canals;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class StrategicCanal {
  public String id = "";
  public String name = "";
  public String displayName = "";
  public String description = "";
  public String type = "canal";
  public List<Integer> requiredProvinceIds = new ArrayList<Integer>();
  public List<Integer> optionalProvinceIds = new ArrayList<Integer>();
  public int controllerCountryId = -1;
  public int lastControllerCountryId = -1;
  public float monthlyGoldBonus = 0.0F;
  public float monthlyPrestigeBonus = 0.0F;
  public float diplomacyPowerBonus = 0.0F;
  public float navalCapacityBonus = 0.0F;
  public float oilTransportBonus = 0.0F;
  public boolean canBeClosed = true;
  public boolean canChargeTransitFee = true;
  public List<String> allowedDecisions = new ArrayList<String>();
  public List<Integer> blockedCountries = new ArrayList<Integer>();
  public CanalStatus status = CanalStatus.Open;
  public HashMap<String, Integer> decisionCooldowns = new HashMap<String, Integer>();
  public HashMap<String, Float> activeModifiers = new HashMap<String, Float>();
  public int damagedUntilTurn = -1;
  public int repairProgress = 0;
  public float transitFeeMultiplier = 1.0F;
  public boolean militarized = false;

  public StrategicCanal() {}

  public StrategicCanal(StrategicCanalConfig config) {
    this.id = config.id;
    this.name = config.name;
    this.displayName = config.displayName;
    this.description = config.description;
    this.type = config.type;
    this.requiredProvinceIds = new ArrayList<Integer>(config.requiredProvinceIds);
    this.optionalProvinceIds = new ArrayList<Integer>(config.optionalProvinceIds);
    this.controllerCountryId = -1;
    this.lastControllerCountryId = -1;
    this.monthlyGoldBonus = config.monthlyGoldBonus;
    this.monthlyPrestigeBonus = config.monthlyPrestigeBonus;
    this.diplomacyPowerBonus = config.diplomacyPowerBonus;
    this.navalCapacityBonus = config.navalCapacityBonus;
    this.oilTransportBonus = config.oilTransportBonus;
    this.canBeClosed = config.canBeClosed;
    this.canChargeTransitFee = config.canChargeTransitFee;
    this.allowedDecisions = new ArrayList<String>(config.allowedDecisions);
    this.blockedCountries = new ArrayList<Integer>(config.blockedCountries);
    this.status = CanalStatus.fromId(config.status);
  }

  public boolean allowsDecision(CanalDecision decision) {
    return (decision != null && this.allowedDecisions.contains(decision.id));
  }

  public boolean isControlled() {
    return this.controllerCountryId > 0 && this.status != CanalStatus.Contested;
  }
}
