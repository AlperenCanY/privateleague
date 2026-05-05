package aoc.kingdoms.lukasz.league.canals;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class StrategicCanalSaveData {
  public String canalId = "";
  public int controllerCountryId = -1;
  public int lastControllerCountryId = -1;
  public String status = CanalStatus.Open.id;
  public List<Integer> blockedCountries = new ArrayList<Integer>();
  public HashMap<String, Float> activeModifiers = new HashMap<String, Float>();
  public HashMap<String, Integer> decisionCooldowns = new HashMap<String, Integer>();
  public int damagedUntilTurn = -1;
  public int repairProgress = 0;
  public float transitFeeMultiplier = 1.0F;
  public boolean militarized = false;
}
