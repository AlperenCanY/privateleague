package aoc.kingdoms.lukasz.jakowski.Steam.Multi.Synchronize;

import aoc.kingdoms.lukasz.jakowski.CFG;
import aoc.kingdoms.lukasz.jakowski.Game;
import aoc.kingdoms.lukasz.jakowski.GameValues;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_MessageType;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_ReadPacket;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.SteamMultiManager;
import aoc.kingdoms.lukasz.map.civilization.Civilization;
import aoc.kingdoms.lukasz.map.technology.TechnologyResearch;
import aoc.kingdoms.lukasz.map.technology.TechnologyTree;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

public class M_SyncTechnologiesInitGame {
    private static final int FULL_SYNC_MAGIC = 1280463944;
    private static final int FULL_SYNC_VERSION = 1;

    public static void serializeData() {
        try {
            int techSize = Math.max(0, TechnologyTree.iTechnologySize);
            int techBytes = (techSize + 7) / 8;
            ByteBuffer buffer = newBuffer(techSize);

            for (int civID = 1; civID < Game.getCivsSize(); civID++) {
                Civilization civ = Game.getCiv(civID);
                int researchCount = getValidResearchCount(civ, techSize);
                int civBytes = 24 + techBytes + researchCount * 8;

                if (buffer.position() > 16 && buffer.remaining() < civBytes) {
                    sendBuffer(buffer);
                    buffer = newBuffer(techSize);
                }

                buffer.putInt(civID);
                buffer.putFloat(finite(civ.fLegacy));
                buffer.putInt(civ.getResearchLevel());
                buffer.putInt(civ.getActiveTechResearch());
                buffer.putInt(techBytes);
                writeTechBits(buffer, civ, techSize, techBytes);
                buffer.putInt(researchCount);
                writeResearching(buffer, civ, techSize);
            }

            sendBuffer(buffer);
        } catch (Exception ex) {
            CFG.exceptionStack(ex);
        }
    }

    public static void readData(ByteBuffer buffer) {
        try {
            if (!buffer.hasRemaining()) return;

            int first = buffer.getInt();
            if (first != FULL_SYNC_MAGIC) {
                readLegacyInitFormat(first, buffer);
                return;
            }

            int version = buffer.getInt();
            int hostTechSize = buffer.getInt();
            if (version != FULL_SYNC_VERSION || hostTechSize < 0 || hostTechSize > 4096) return;

            while (buffer.remaining() >= 24) {
                int civID = buffer.getInt();
                float legacy = buffer.getFloat();
                int researchLevel = buffer.getInt();
                int activeTech = buffer.getInt();
                int techBytes = buffer.getInt();
                if (techBytes < 0 || techBytes > 1024 || buffer.remaining() < techBytes + 4) return;

                byte[] techBits = new byte[techBytes];
                buffer.get(techBits);

                int researchCount = buffer.getInt();
                if (researchCount < 0 || researchCount > 4096 || buffer.remaining() < researchCount * 8) return;

                List<TechnologyResearch> researching = new ArrayList<>();
                for (int i = 0; i < researchCount; i++) {
                    researching.add(new TechnologyResearch(buffer.getInt(), finite(buffer.getFloat())));
                }

                applyFullState(civID, legacy, researchLevel, activeTech, hostTechSize, techBits, researching);
            }
        } catch (Exception ex) {
            CFG.exceptionStack(ex);
        }
    }

    private static ByteBuffer newBuffer(int techSize) {
        ByteBuffer buffer = ByteBuffer.allocateDirect(M_ReadPacket.BUFFER_SIZE_LARGE);
        buffer.putInt(M_MessageType.SYNC_CIVILIZATIONS_TECHNOLOGIES_INIT_GAME.ordinal());
        buffer.putInt(FULL_SYNC_MAGIC);
        buffer.putInt(FULL_SYNC_VERSION);
        buffer.putInt(techSize);
        return buffer;
    }

    private static void sendBuffer(ByteBuffer buffer) {
        if (buffer.position() <= 16) return;
        buffer.flip();
        SteamMultiManager.sendDataToPlayers_Large(buffer);
    }

    private static void readLegacyInitFormat(int firstTechID, ByteBuffer buffer) {
        int civID = 1;
        Game.getCiv(civID++).buildTechTree_SyncInitGame(firstTechID);
        while (buffer.hasRemaining()) {
            Game.getCiv(civID++).buildTechTree_SyncInitGame(buffer.getInt());
        }
    }

    private static int getValidResearchCount(Civilization civ, int techSize) {
        int count = 0;
        for (int i = 0; i < civ.lResearching.size(); i++) {
            TechnologyResearch research = (TechnologyResearch)civ.lResearching.get(i);
            if (research != null && research.iTechID >= 0 && research.iTechID < techSize) {
                count++;
            }
        }
        return count;
    }

    private static void writeResearching(ByteBuffer buffer, Civilization civ, int techSize) {
        for (int i = 0; i < civ.lResearching.size(); i++) {
            TechnologyResearch research = (TechnologyResearch)civ.lResearching.get(i);
            if (research != null && research.iTechID >= 0 && research.iTechID < techSize) {
                buffer.putInt(research.iTechID);
                buffer.putFloat(finite(research.fProgress));
            }
        }
    }

    private static void writeTechBits(ByteBuffer buffer, Civilization civ, int techSize, int techBytes) {
        byte[] bits = new byte[techBytes];
        for (int techID = 0; techID < techSize && techID < civ.lTechResearched.size(); techID++) {
            if (((Boolean)civ.lTechResearched.get(techID)).booleanValue()) {
                bits[techID >> 3] = (byte)(bits[techID >> 3] | (1 << (techID & 7)));
            }
        }
        buffer.put(bits);
    }

    private static void applyFullState(int civID, float legacy, int researchLevel, int activeTech, int hostTechSize, byte[] techBits, List<TechnologyResearch> researching) {
        if (civID < 0 || civID >= Game.getCivsSize()) return;

        Civilization civ = Game.getCiv(civID);
        int localTechSize = Math.max(0, TechnologyTree.iTechnologySize);
        ensureTechListSize(civ, localTechSize);

        int techLimit = Math.min(localTechSize, hostTechSize);
        for (int techID = 0; techID < localTechSize; techID++) {
            boolean researched = techID < techLimit && isBitSet(techBits, techID);
            civ.lTechResearched.set(techID, Boolean.valueOf(researched));
        }

        civ.lResearching.clear();
        for (int i = 0; i < researching.size(); i++) {
            TechnologyResearch research = researching.get(i);
            if (research.iTechID >= 0 && research.iTechID < localTechSize) {
                float progress = Math.max(0.0F, finite(research.fProgress));
                float cost = TechnologyTree.getResearchCost(research.iTechID, civID);
                boolean repeatable = ((TechnologyTree.Technology)TechnologyTree.lTechnology.get(research.iTechID)).Repeatable;

                if (progress >= cost && !repeatable) {
                    civ.lTechResearched.set(research.iTechID, Boolean.valueOf(true));
                } else {
                    civ.lResearching.add(new TechnologyResearch(research.iTechID, progress));
                }
            }
        }

        if (activeTech < 0 || activeTech >= localTechSize || (civ.getTechResearched(activeTech) && !((TechnologyTree.Technology)TechnologyTree.lTechnology.get(activeTech)).Repeatable)) {
            civ.civData4.e = -1;
        } else {
            civ.civData4.e = activeTech;
        }

        civ.fLegacy = finite(legacy);
        civ.setResearchLevel(clampResearchLevel(researchLevel));
        civ.updateResearchPerMonth();
        civ.updateLegacyPerMonth();
        civ.updateTotalIncomePerMonth();
    }

    private static void ensureTechListSize(Civilization civ, int techSize) {
        while (civ.lTechResearched.size() < techSize) {
            civ.lTechResearched.add(Boolean.valueOf(false));
        }
        while (civ.lTechResearched.size() > techSize) {
            civ.lTechResearched.remove(civ.lTechResearched.size() - 1);
        }
    }

    private static boolean isBitSet(byte[] bits, int bit) {
        int index = bit >> 3;
        return index >= 0 && index < bits.length && (bits[index] & (1 << (bit & 7))) != 0;
    }

    private static int clampResearchLevel(int level) {
        int max = 2;
        try {
            if (GameValues.budget != null && GameValues.budget.RESEARCH_LEVEL_RESEARCH != null && GameValues.budget.RESEARCH_LEVEL_RESEARCH.length > 0) {
                max = GameValues.budget.RESEARCH_LEVEL_RESEARCH.length - 1;
            }
        } catch (Exception ignored) {}
        return Math.max(0, Math.min(max, level));
    }

    private static float finite(float value) {
        return (Float.isNaN(value) || Float.isInfinite(value)) ? 0.0F : value;
    }
}
