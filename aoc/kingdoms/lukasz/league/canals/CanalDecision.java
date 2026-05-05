package aoc.kingdoms.lukasz.league.canals;

public enum CanalDecision {
  IncreaseTransitFee("increase_transit_fee", "Gecis Ucretini Artir"),
  CloseToEnemies("close_to_enemies", "Dusmanlara Kapat"),
  OpenCanal("open_canal", "Kanali Ac"),
  MilitarizeCanalZone("militarize_canal_zone", "Kanal Bolgesini Askerilestir"),
  RepairCanal("repair_canal", "Kanali Tamir Et");

  public final String id;
  public final String trName;

  CanalDecision(String id, String trName) {
    this.id = id;
    this.trName = trName;
  }

  public static CanalDecision fromId(String value) {
    if (value != null) {
      for (CanalDecision decision : values()) {
        if (decision.id.equalsIgnoreCase(value)) {
          return decision;
        }
      }
    }
    return null;
  }
}
