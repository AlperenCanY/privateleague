package aoc.kingdoms.lukasz.league;

import aoc.kingdoms.lukasz.jakowski.CFG;
import aoc.kingdoms.lukasz.jakowski.FileManager;
import aoc.kingdoms.lukasz.jakowski.Game;
import aoc.kingdoms.lukasz.jakowski.SoundsManager;
import aoc.kingdoms.lukasz.menu.Colors;
import aoc.kingdoms.lukasz.menu_element.Toast;
import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Flag;
import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text;
import aoc.kingdoms.lukasz.textures.ImageManager;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.audio.Sound;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import java.util.ArrayList;

public class LeagueAssets {
   public static final int TOAST_FONT_ID = 7777;
   private static int meetingButtonImage = -1;
   private static int callNotificationImage = -1;
   private static Sound meetingSound = null;
   private static final String[] MEETING_MESSAGES = new String[]{"Mühim meseleleri müzakere etmek üzere sizi başkentimize bekliyoruz.", "Size reddedemeyeceğiniz bir teklif sunmak için görüşmeyi şart görüyorum.", "Aramızdaki meseleleri çözüme kavuşturmak maksadıyla görüşme talep ediyorum.", "İttifakımızın kaderini belirleyecek kararlar için yüz yüze gelmemiz elzemdir.", "Ortak tehditler kapıdayken, iki liderin buluşması bir zorunluluktur.", "Bu mesajı yanıtsız bırakmanızın sonuçlarını kimse istemez.", "Dört duvar arasında kalması gereken konular için özel bir görüşme talep ediyorum."};

   public LeagueAssets() {
   }

   public static boolean isLeagueToast(int var0) {
      return var0 == 7777;
   }

   public static String getMeetingTitle() {
      return "Görüşme Talep Et";
   }

   public static String getMeetingMessage(int var0) {
      return var0 >= 0 && var0 < MEETING_MESSAGES.length ? MEETING_MESSAGES[var0] : MEETING_MESSAGES[0];
   }

   public static int getMeetingMessagesSize() {
      return MEETING_MESSAGES.length;
   }

   public static int getMeetingButtonImage() {
      if (meetingButtonImage < 0) {
         meetingButtonImage = ImageManager.addImage("ui/league/gorusme.png");
      }

      return meetingButtonImage;
   }

   public static int getCallNotificationImage() {
      if (callNotificationImage < 0) {
         callNotificationImage = ImageManager.addImage("ui/league/cagirma.png");
      }

      return callNotificationImage;
   }

   public static void playMeetingSound() {
      try {
         if (meetingSound == null) {
            meetingSound = Gdx.audio.newSound(FileManager.loadFile("ui/league/gorusme.ogg"));
         }

         meetingSound.stop();
         meetingSound.play(SoundsManager.soundsVolume * SoundsManager.masterVolume);
      } catch (Exception var3) {
         try {
            Game.soundsManager.playSound(SoundsManager.EVENT_INFO);
         } catch (Exception var2) {
         }
      }

   }

   public static void showIncomingMeeting(int var0, int var1) {
      try {
         playMeetingSound();
         String var2 = getMeetingMessage(var1);
         ArrayList var3 = new ArrayList();
         ArrayList var4 = new ArrayList();
         String var5 = var2;
         String var6 = null;
         if (var2.length() > 46) {
            int var7 = var2.lastIndexOf(32, 46);
            if (var7 < 18) {
               var7 = 46;
            }

            var5 = var2.substring(0, var7).trim();
            var6 = var2.substring(var7).trim();
         }

         var4.add(new MenuElement_HoverElement_Type_Flag(var0, 0, CFG.PADDING * 2));
         var4.add(new MenuElement_HoverElement_Type_Text(var5, CFG.FONT_REGULAR, Colors.HOVER_LEFT));
         var3.add(new MenuElement_HoverElement(var4));
         var4 = new ArrayList();
         if (var6 != null && var6.length() > 0) {
            var4.add(new Spacer((int)((float)CFG.CIV_FLAG_WIDTH * (float)CFG.TEXT_HEIGHT / (float)CFG.CIV_FLAG_HEIGHT * 1.2F) + CFG.PADDING * 2, CFG.TEXT_HEIGHT + CFG.PADDING));
            var4.add(new MenuElement_HoverElement_Type_Text(var6, CFG.FONT_REGULAR, Colors.HOVER_LEFT));
            var3.add(new MenuElement_HoverElement(var4));
         }

         Game.menuManager.addToast(new Toast(var3, 7777, 6500));
      } catch (Exception var8) {
         CFG.exceptionStack(var8);
      }

   }

   public static class Spacer implements MenuElement_HoverElement_Type {
      private final int width;
      private final int height;

      public Spacer(int var1, int var2) {
         this.width = var1;
         this.height = var2;
      }

      public void draw(SpriteBatch var1, int var2, int var3, float var4, int var5) {
      }

      public int getWidth() {
         return this.width;
      }

      public int getHeight() {
         return this.height;
      }
   }
}
