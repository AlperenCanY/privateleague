package aoc.kingdoms.lukasz.jakowski.Steam.Multi.Diplomacy;

import aoc.kingdoms.lukasz.jakowski.CFG;
import aoc.kingdoms.lukasz.jakowski.Game;
import aoc.kingdoms.lukasz.jakowski.GameValues;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_MessageType;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.SteamMultiManager;
import aoc.kingdoms.lukasz.map.civilization.Civilization;
import aoc.kingdoms.lukasz.textures.Images;
import java.nio.ByteBuffer;

public class M_SellProvince {
   public M_SellProvince() {
   }

   public static void requestCommand(int var0, int var1, int var2) {
      try {
         ByteBuffer var3 = ByteBuffer.allocateDirect(16);
         var3.putInt(M_MessageType.DIPLOMACY_SELL_PROVINCE_REQUEST.ordinal());
         var3.putInt(var0);
         var3.putInt(var1);
         var3.putInt(var2);
         var3.flip();
         SteamMultiManager.sendDataToHost_Command(var3);
      } catch (Exception var4) {
         CFG.exceptionStack(var4);
      }

   }

   public static void readRequestHost(ByteBuffer var0) {
      try {
         int var1 = var0.getInt();
         int var2 = var0.getInt();
         int var3 = var0.getInt();
         applySellProvince(var1, var2, var3, false);
      } catch (Exception var4) {
         CFG.exceptionStack(var4);
      }

   }

   public static void serializeCommand(int var0, int var1, int var2, float var3) {
      try {
         ByteBuffer var4 = ByteBuffer.allocateDirect(20);
         var4.putInt(M_MessageType.DIPLOMACY_SELL_PROVINCE_COMMAND.ordinal());
         var4.putInt(var0);
         var4.putInt(var1);
         var4.putInt(var2);
         var4.putFloat(var3);
         var4.flip();
         SteamMultiManager.sendDataToPlayers_Command(var4);
      } catch (Exception var5) {
         CFG.exceptionStack(var5);
      }

   }

   public static void readCommand(ByteBuffer var0) {
      try {
         int var1 = var0.getInt();
         int var2 = var0.getInt();
         int var3 = var0.getInt();
         float var4 = var0.getFloat();
         applySellProvinceCommand(var1, var2, var3, var4);
      } catch (Exception var5) {
         CFG.exceptionStack(var5);
      }

   }

   public static boolean applySellProvince(int var0, int var1, int var2, boolean var3) {
      try {
         if (var0 > 0 && var1 > 0 && var0 != var1 && var2 >= 0) {
            if (!var3) {
               if (Game.getProvince(var2).getCivID() != var0) {
                  return false;
               } else if (var2 == Game.getCiv(var0).getCapitalProvinceID()) {
                  if (var0 == Game.player.iCivID) {
                     Game.menuManager.addToast_Error(Game.lang.get("CapitalCity"), Images.capital);
                  }

                  return false;
               } else {
                  float var4 = getSellProvinceGold(var2);
                  if (Game.getCiv(var1).fGold < var4) {
                     if (var0 == Game.player.iCivID) {
                        Game.menuManager.addToast_Error(Game.lang.get("InsufficientGold") + ": " + CFG.getPrecision2(var4, 100), Images.gold);
                     }

                     return false;
                  } else if (SteamMultiManager.isHost()) {
                     serializeCommand(var0, var1, var2, var4);
                     return applySellProvinceCommand(var0, var1, var2, var4);
                  } else {
                     requestCommand(var0, var1, var2);
                     return true;
                  }
               }
            } else {
               return applySellProvinceCommand(var0, var1, var2, getSellProvinceGold(var2));
            }
         } else {
            return false;
         }
      } catch (Exception var5) {
         CFG.exceptionStack(var5);
         return false;
      }
   }

   private static float getSellProvinceGold(int var0) {
      return Game.getProvince(var0).fProvinceValue * GameValues.diplomacy.SELL_PROVINCE_GOLD_PER_PROVINCE_VALUE;
   }

   private static boolean applySellProvinceCommand(int var0, int var1, int var2, float var3) {
      try {
         if (var0 > 0 && var1 > 0 && var0 != var1 && var2 >= 0) {
            if (Game.getProvince(var2).getCivID() == var1) {
               return true;
            } else {
               boolean var4 = Game.getCiv(var1).getNumOfProvinces() == 0;
               Civilization var10000 = Game.getCiv(var1);
               var10000.fGold -= var3;
               Game.getProvince(var2).setCivID(var1);

               try {
                  if (var4 || Game.getCiv(var1).getCapitalProvinceID() == var2 || Game.getCiv(var1).getCapitalProvinceID() < 0 || Game.getProvince(Game.getCiv(var1).getCapitalProvinceID()).getCivID() != var1) {
                     Game.getCiv(var1).moveCapital_ToLargestProvince();
                  }
               } catch (Exception var6) {
               }

               var10000 = Game.getCiv(var0);
               var10000.fGold += var3;
               if (var0 == Game.player.iCivID || var1 == Game.player.iCivID) {
                  Game.player.fog.updateFogOfWar(var2);
               }

               return true;
            }
         } else {
            return false;
         }
      } catch (Exception var7) {
         CFG.exceptionStack(var7);
         return false;
      }
   }
}
