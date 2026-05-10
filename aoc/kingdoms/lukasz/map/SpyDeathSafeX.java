package aoc.kingdoms.lukasz.map;

import aoc.kingdoms.lukasz.jakowski.CFG;
import aoc.kingdoms.lukasz.jakowski.Game;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization.M_Ruler;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.SteamMultiManager;

public final class SpyDeathSafeX {
    private SpyDeathSafeX() {
    }

    public static void deathOfRuler(final int civID) {
        try {
            Game.addSimpleTask(new Game.SimpleTask("spyDeathOfRuler" + civID, civID) {
                @Override
                public void update() {
                    try {
                        RulersManager.deathOfRuler(this.id);
                        Game.addSimpleTask(new Game.SimpleTask("spySyncRuler" + this.id, this.id) {
                            @Override
                            public void update() {
                                try {
                                    LeaderPortraitSafe.ensureRuler(this.id);
                                    if (SteamMultiManager.isHost()) {
                                        M_Ruler.serializeData(this.id, Game.getCiv(this.id).ruler);
                                    }
                                } catch (Throwable ex) {
                                    CFG.exceptionStack(ex);
                                }
                            }
                        });
                    } catch (Throwable ex) {
                        CFG.exceptionStack(ex);
                    }
                }
            });
        } catch (Throwable ex) {
            CFG.exceptionStack(ex);
        }
    }
}
