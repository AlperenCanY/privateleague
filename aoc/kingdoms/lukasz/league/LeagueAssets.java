/*     */ package aoc.kingdoms.lukasz.league;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.FileManager;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.SoundsManager;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu_element.Toast;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Flag;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.Gdx;
/*     */ import com.badlogic.gdx.audio.Sound;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ 
/*     */ public class LeagueAssets
/*     */ {
/*     */   public static final int TOAST_FONT_ID = 7777;
/*  22 */   private static int meetingButtonImage = -1;
/*  23 */   private static int callNotificationImage = -1;
/*  24 */   private static int oilBarImage = -1;
/*  25 */   private static Sound meetingSound = null;
/*     */   
/*  26 */   private static final String[] MEETING_MESSAGES = new String[] { "Mühim meseleleri müzakere etmek üzere sizi başkentimize bekliyoruz.", "Size reddedemeyeceğiniz bir teklif sunmak için görüşmeyi şart görüyorum.", "Aramızdaki meseleleri çözüme kavuşturmak maksadıyla görüşme talep ediyorum.", "İttifakımızın kaderini belirleyecek kararlar için yüz yüze gelmemiz elzemdir.", "Ortak tehditler kapıdayken, iki liderin buluşması bir zorunluluktur.", "Bu mesajı yanıtsız bırakmanızın sonuçlarını kimse istemez.", "Dört duvar arasında kalması gereken konular için özel bir görüşme talep ediyorum." };
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static boolean isLeagueToast(int paramInt) {
/*  37 */     return (paramInt == 7777);
/*     */   }
/*     */   
/*     */   public static String getMeetingTitle() {
/*  41 */     return "Görüşme Talep Et";
/*     */   }
/*     */   
/*     */   public static String getMeetingMessage(int paramInt) {
/*  45 */     if (paramInt < 0 || paramInt >= MEETING_MESSAGES.length) {
/*  46 */       return MEETING_MESSAGES[0];
/*     */     }
/*  48 */     return MEETING_MESSAGES[paramInt];
/*     */   }
/*     */   
/*     */   public static int getMeetingMessagesSize() {
/*  52 */     return MEETING_MESSAGES.length;
/*     */   }
/*     */   
/*     */   public static int getMeetingButtonImage() {
/*  56 */     if (meetingButtonImage < 0) {
/*  57 */       meetingButtonImage = ImageManager.addImage("ui/league/gorusme.png");
/*     */     }
/*  59 */     return meetingButtonImage;
/*     */   }
/*     */   
/*     */   public static int getCallNotificationImage() {
/*  63 */     if (callNotificationImage < 0) {
/*  64 */       callNotificationImage = ImageManager.addImage("ui/league/cagirma.png");
/*     */     }
/*  66 */     return callNotificationImage;
/*     */   }
/*     */   
/*     */   public static int getOilBarImage() {
/*  70 */     if (oilBarImage < 0) {
/*     */       try {
/*  72 */         oilBarImage = ImageManager.addImage("ui/league/oil_bar.png");
/*  73 */       } catch (Exception exception) {
/*  74 */         oilBarImage = Images.goods;
/*     */       } 
/*     */     }
/*  77 */     return oilBarImage;
/*     */   }
/*     */   
/*     */   public static void playMeetingSound() {
/*     */     try {
/*  71 */       if (meetingSound == null) {
/*  72 */         meetingSound = Gdx.audio.newSound(FileManager.loadFile("ui/league/gorusme.ogg"));
/*     */       }
/*  74 */       meetingSound.stop();
/*  75 */       meetingSound.play(SoundsManager.soundsVolume * SoundsManager.masterVolume);
/*  76 */     } catch (Exception exception) {
/*     */       try {
/*  78 */         Game.soundsManager.playSound(SoundsManager.EVENT_INFO);
/*  79 */       } catch (Exception exception1) {}
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public static void showIncomingMeeting(int paramInt1, int paramInt2) {
/*     */     try {
/*  86 */       playMeetingSound();
/*  87 */       String str1 = getMeetingMessage(paramInt2);
/*  88 */       ArrayList<MenuElement_HoverElement> arrayList = new ArrayList();
/*  89 */       ArrayList<MenuElement_HoverElement_Type_Flag> arrayList1 = new ArrayList();
/*  90 */       String str2 = str1;
/*  91 */       String str3 = null;
/*  92 */       if (str1.length() > 46) {
/*  93 */         int i = str1.lastIndexOf(' ', 46);
/*  94 */         if (i < 18) {
/*  95 */           i = 46;
/*     */         }
/*  97 */         str2 = str1.substring(0, i).trim();
/*  98 */         str3 = str1.substring(i).trim();
/*     */       } 
/* 100 */       arrayList1.add(new MenuElement_HoverElement_Type_Flag(paramInt1, 0, CFG.PADDING * 2));
/* 101 */       arrayList1.add(new MenuElement_HoverElement_Type_Text(str2, CFG.FONT_REGULAR, Colors.HOVER_LEFT));
/* 102 */       arrayList.add(new MenuElement_HoverElement(arrayList1));
/* 103 */       arrayList1 = new ArrayList<>();
/* 104 */       if (str3 != null && str3.length() > 0) {
/* 105 */         arrayList1.add(new Spacer((int)(CFG.CIV_FLAG_WIDTH * CFG.TEXT_HEIGHT / CFG.CIV_FLAG_HEIGHT * 1.2F) + CFG.PADDING * 2, CFG.TEXT_HEIGHT + CFG.PADDING));
/* 106 */         arrayList1.add(new MenuElement_HoverElement_Type_Text(str3, CFG.FONT_REGULAR, Colors.HOVER_LEFT));
/* 107 */         arrayList.add(new MenuElement_HoverElement(arrayList1));
/*     */       } 
/* 109 */       Game.menuManager.addToast(new Toast(arrayList, 7777, 6500));
/* 110 */     } catch (Exception exception) {
/* 111 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static class Spacer implements MenuElement_HoverElement_Type {
/*     */     private final int width;
/*     */     private final int height;
/*     */     
/*     */     public Spacer(int param1Int1, int param1Int2) {
/* 120 */       this.width = param1Int1;
/* 121 */       this.height = param1Int2;
/*     */     }
/*     */ 
/*     */     
/*     */     public void draw(SpriteBatch param1SpriteBatch, int param1Int1, int param1Int2, float param1Float, int param1Int3) {}
/*     */     
/*     */     public int getWidth() {
/* 128 */       return this.width;
/*     */     }
/*     */     
/*     */     public int getHeight() {
/* 132 */       return this.height;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\league\LeagueAssets.class
 * Java compiler version: 23 (67.0)
 * JD-Core Version:       1.1.3
 */
