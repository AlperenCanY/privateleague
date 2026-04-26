package aoc.kingdoms.lukasz.jakowski.Steam.Multi.Diplomacy;

import aoc.kingdoms.lukasz.jakowski.CFG;
import aoc.kingdoms.lukasz.jakowski.Game;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_MessageType;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.SteamMultiManager;
import aoc.kingdoms.lukasz.league.LeagueAssets;
import java.nio.ByteBuffer;

public class M_MeetingRequest {
   public M_MeetingRequest() {
   }

   public static void requestCommand(int var0, int var1, int var2) {
      try {
         ByteBuffer var3 = ByteBuffer.allocateDirect(16);
         var3.putInt(M_MessageType.DIPLOMACY_MEETING_REQUEST.ordinal());
         var3.putInt(var0);
         var3.putInt(var1);
         var3.putInt(var2);
         var3.flip();
         SteamMultiManager.sendDataToHost_Command(var3);
      } catch (Throwable var4) {
         CFG.exceptionStack(var4);
      }

   }

   public static void readRequestHost(ByteBuffer var0) {
      try {
         int var1 = var0.getInt();
         int var2 = var0.getInt();
         int var3 = var0.getInt();
         deliverCommand(var1, var2, var3);
      } catch (Throwable var4) {
         CFG.exceptionStack(var4);
      }

   }

   public static boolean sendMeetingRequest(int var0, int var1, int var2) {
      try {
         if (var0 > 0 && var1 > 0 && var0 != var1) {
            if (SteamMultiManager.isHost()) {
               deliverCommand(var0, var1, var2);
            } else {
               requestCommand(var0, var1, var2);
            }

            return true;
         } else {
            return false;
         }
      } catch (Throwable var4) {
         CFG.exceptionStack(var4);
         return false;
      }
   }

   private static void deliverCommand(int var0, int var1, int var2) {
      serializeCommand(var0, var1, var2);
      if (var1 == Game.player.iCivID) {
         queueIncomingMeeting(var0, var2);
      }

   }

   public static void serializeCommand(int var0, int var1, int var2) {
      try {
         ByteBuffer var3 = ByteBuffer.allocateDirect(16);
         var3.putInt(M_MessageType.DIPLOMACY_MEETING_COMMAND.ordinal());
         var3.putInt(var0);
         var3.putInt(var1);
         var3.putInt(var2);
         var3.flip();
         SteamMultiManager.sendDataToPlayers_Command(var3);
      } catch (Throwable var4) {
         CFG.exceptionStack(var4);
      }

   }

   public static void readCommand(ByteBuffer var0) {
      try {
         int var1 = var0.getInt();
         int var2 = var0.getInt();
         int var3 = var0.getInt();
         if (var2 == Game.player.iCivID) {
            queueIncomingMeeting(var1, var3);
         }
      } catch (Throwable var4) {
         CFG.exceptionStack(var4);
      }

   }

   private static void queueIncomingMeeting(final int var0, final int var1) {
      try {
         Game.addSimpleTask_First(new Game.SimpleTask("leagueMeeting" + var0 + "_" + var1 + "_" + CFG.extraRandomTag(), var0) {
            public void update() {
               try {
                  LeagueAssets.showIncomingMeeting(var0, var1);
               } catch (Throwable var2) {
                  CFG.exceptionStack(var2);
               }

            }
         });
      } catch (Throwable var3) {
         CFG.exceptionStack(var3);
      }

   }
}
