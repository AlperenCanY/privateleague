package aoc.kingdoms.lukasz.map;

import aoc.kingdoms.lukasz.jakowski.CFG;
import aoc.kingdoms.lukasz.jakowski.Game;
import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
import aoc.kingdoms.lukasz.map.civilization.CivilizationBonuses;

public final class LeaderPortraitSafe {
    private LeaderPortraitSafe() {
    }

    public static boolean ensureRuler(int civID) {
        try {
            if (civID < 0 || civID >= Game.getCivsSize() || Game.getCiv(civID) == null) {
                return false;
            }

            if (Game.getCiv(civID).ruler == null) {
                try {
                    RulersManager.loadRuler(civID, Game.getCiv(civID).getCivTag(), true);
                } catch (Throwable ex) {
                    CFG.exceptionStack(ex);
                }
            }

            if (Game.getCiv(civID).ruler == null) {
                Ruler fallback = new Ruler();
                fallback.Name = getFallbackName(civID);
                fallback.ImageID = "0";
                fallback.kingImage = true;
                fallback.BornDay = 1;
                fallback.BornMonth = 1;
                fallback.BornYear = Game_Calendar.currentYear - 40;
                fallback.isRandom = true;
                fallback.rulerBonuses = new CivilizationBonuses();
                Game.getCiv(civID).ruler = fallback;
            } else {
                Ruler ruler = Game.getCiv(civID).ruler;
                if (ruler.Name == null || ruler.Name.length() == 0) {
                    ruler.Name = getFallbackName(civID);
                }
                if (ruler.ImageID == null || ruler.ImageID.length() == 0) {
                    ruler.ImageID = "0";
                }
                if (ruler.BornDay <= 0) {
                    ruler.BornDay = 1;
                }
                if (ruler.BornMonth <= 0) {
                    ruler.BornMonth = 1;
                }
                if (ruler.BornYear == 0) {
                    ruler.BornYear = Game_Calendar.currentYear - 40;
                }
                if (ruler.rulerBonuses == null) {
                    ruler.rulerBonuses = new CivilizationBonuses();
                }
            }

            return Game.getCiv(civID).ruler != null;
        } catch (Throwable ex) {
            CFG.exceptionStack(ex);
            return false;
        }
    }

    public static String getRulerName(int civID) {
        try {
            if (ensureRuler(civID) && Game.getCiv(civID).ruler.Name != null) {
                return Game.getCiv(civID).ruler.Name;
            }
        } catch (Throwable ex) {
            CFG.exceptionStack(ex);
        }
        return getFallbackName(civID);
    }

    private static String getFallbackName(int civID) {
        try {
            String civName = Game.getCiv(civID).getCivName();
            if (civName != null && civName.length() > 0) {
                return civName;
            }
        } catch (Throwable ex) {
            CFG.exceptionStack(ex);
        }
        return "Leader";
    }
}
