package aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization;

import aoc.kingdoms.lukasz.jakowski.CFG;
import aoc.kingdoms.lukasz.jakowski.Game;
import aoc.kingdoms.lukasz.jakowski.GameValues;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_MessageType;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.SteamMultiManager;
import aoc.kingdoms.lukasz.map.civilization.Civilization;
import java.nio.ByteBuffer;

public class M_ChangeReligion {
   public M_ChangeReligion() {
   }

   public static void requestCommand(int var0, int var1) {
      try {
         ByteBuffer var2 = ByteBuffer.allocateDirect(12);
         var2.putInt(M_MessageType.CHANGE_RELIGION_REQUEST.ordinal());
         var2.putInt(var0);
         var2.putInt(var1);
         var2.flip();
         SteamMultiManager.sendDataToHost_Command(var2);
      } catch (Exception var3) {
         CFG.exceptionStack(var3);
      }

   }

   public static void readRequestHost(ByteBuffer var0) {
      try {
         int var1 = var0.getInt();
         int var2 = var0.getInt();
         changeReligion(var1, var2, false);
      } catch (Exception var3) {
         CFG.exceptionStack(var3);
      }

   }

   public static void serializeCommand(int var0, int var1) {
      try {
         ByteBuffer var2 = ByteBuffer.allocateDirect(12);
         var2.putInt(M_MessageType.CHANGE_RELIGION_COMMAND.ordinal());
         var2.putInt(var0);
         var2.putInt(var1);
         var2.flip();
         SteamMultiManager.sendDataToPlayers_Command(var2);
      } catch (Exception var3) {
         CFG.exceptionStack(var3);
      }

   }

   public static void readCommand(ByteBuffer var0) {
      try {
         int var1 = var0.getInt();
         int var2 = var0.getInt();
         changeReligion(var1, var2, true);
      } catch (Exception var3) {
         CFG.exceptionStack(var3);
      }

   }

   public static boolean changeReligion(int var0, int var1, boolean var2) {
      try {
         if (var0 > 0 && var1 >= 0) {
            if (Game.getCiv(var0).getReligionID() == var1) {
               return true;
            } else {
               if (!var2) {
                  if (Game.getCiv(var0).fGold < GameValues.religion.CHANGE_RELIGION_COST) {
                     return false;
                  }

                  if (Game.getCiv(var0).fLegacy < GameValues.religion.CHANGE_RELIGION_COST_LEGACY) {
                     return false;
                  }

                  if (!SteamMultiManager.isHost()) {
                     requestCommand(var0, var1);
                     return true;
                  }

                  serializeCommand(var0, var1);
               }

               Civilization var10000 = Game.getCiv(var0);
               var10000.fGold -= GameValues.religion.CHANGE_RELIGION_COST;
               var10000 = Game.getCiv(var0);
               var10000.fLegacy -= GameValues.religion.CHANGE_RELIGION_COST_LEGACY;
               Game.getCiv(var0).setReligionID_UpdateBonuses(var1);
               Game.getCiv(var0).updateCivStability();
               Game.gameThread.addCivUpdateTotalIncomePerMonth(var0);
               return true;
            }
         } else {
            return false;
         }
      } catch (Exception var4) {
         CFG.exceptionStack(var4);
         return false;
      }
   }
}
