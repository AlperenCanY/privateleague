package aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization;

import aoc.kingdoms.lukasz.jakowski.CFG;
import aoc.kingdoms.lukasz.jakowski.Game;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_Helper;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_MessageType;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.SteamMultiManager;
import aoc.kingdoms.lukasz.map.FormableCivManager;
import java.nio.ByteBuffer;

public class M_FormCiv {
   public M_FormCiv() {
   }

   public static void requestCommand(int var0, String var1) {
      try {
         ByteBuffer var2 = ByteBuffer.allocateDirect(8 + M_Helper.calculateStringSize(var1));
         var2.putInt(M_MessageType.FORM_CIV_REQUEST.ordinal());
         var2.putInt(var0);
         M_Helper.writeStringToBuffer(var2, var1);
         var2.flip();
         SteamMultiManager.sendDataToHost_Command(var2);
      } catch (Exception var3) {
         CFG.exceptionStack(var3);
      }

   }

   public static void readRequestHost(ByteBuffer var0) {
      try {
         int var1 = var0.getInt();
         String var2 = M_Helper.readStringFromBuffer(var0);
         queueFormCiv(var1, var2, false);
      } catch (Throwable var3) {
         CFG.exceptionStack(var3);
      }

   }

   public static void serializeCommand(int var0, String var1) {
      try {
         ByteBuffer var2 = ByteBuffer.allocateDirect(8 + M_Helper.calculateStringSize(var1));
         var2.putInt(M_MessageType.FORM_CIV_COMMAND.ordinal());
         var2.putInt(var0);
         M_Helper.writeStringToBuffer(var2, var1);
         var2.flip();
         SteamMultiManager.sendDataToPlayers_Command(var2);
      } catch (Exception var3) {
         CFG.exceptionStack(var3);
      }

   }

   public static void readCommand(ByteBuffer var0) {
      try {
         int var1 = var0.getInt();
         String var2 = M_Helper.readStringFromBuffer(var0);
         queueFormCiv(var1, var2, true);
      } catch (Throwable var3) {
         CFG.exceptionStack(var3);
      }

   }

   private static void queueFormCiv(final int var0, final String var1, final boolean var2) {
      try {
         Game.addSimpleTask_First(new Game.SimpleTask("leagueFormCiv" + var0 + var1 + var2 + CFG.extraRandomTag(), var0) {
            public void update() {
               try {
                  FormableCivManager.formCiv(var0, var1, var2);
               } catch (Throwable var2x) {
                  CFG.exceptionStack(var2x);
               }

            }
         });
      } catch (Throwable var4) {
         CFG.exceptionStack(var4);
      }

   }
}
