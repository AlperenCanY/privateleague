package aoc.kingdoms.lukasz.league.canals;

public enum CanalStatus {
  Open("open", "Acik"),
  ClosedToEnemies("closed_to_enemies", "Dusmanlara Kapali"),
  FullyClosed("fully_closed", "Tamamen Kapali"),
  Damaged("damaged", "Hasarli"),
  Contested("contested", "Catismali");

  public final String id;
  public final String trName;

  CanalStatus(String id, String trName) {
    this.id = id;
    this.trName = trName;
  }

  public static CanalStatus fromId(String value) {
    if (value != null) {
      for (CanalStatus status : values()) {
        if (status.id.equalsIgnoreCase(value)) {
          return status;
        }
      }
    }
    return Open;
  }
}
