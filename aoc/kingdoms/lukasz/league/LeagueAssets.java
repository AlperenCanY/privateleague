/*     */ package aoc.kingdoms.lukasz.league;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.FileManager;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.jakowski.SoundsManager;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu_element.Toast;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.Gdx;
/*     */ import com.badlogic.gdx.audio.Sound;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class LeagueAssets
/*     */ {
/*     */   public static final int TOAST_FONT_ID = 7777;
/*  25 */   private static int meetingButtonImage = -1;
/*  26 */   private static int callNotificationImage = -1;
/*  27 */   private static int oilBarImage = -1;
/*  28 */   private static Sound meetingSound = null;
/*     */   
/*     */   private static final int MEETING_LINE_WRAP = 72;
/*  31 */   private static final String[] MEETING_MESSAGES = new String[] { "Ülkeniz ile diplomatik bir görüşme gerçekleştirmek istiyoruz.", "İki devlet arasındaki ilişkileri geliştirmek adına toplantı talep ediyoruz.", "Önemli konuları görüşmek için temsilcilerinizle bir araya gelmek istiyoruz.", "Karşılıklı çıkarlarımız doğrultusunda diplomatik görüşme öneriyoruz.", "Yakın zamanda resmi bir toplantı düzenlemek istiyoruz.", "Bölgesel gelişmeler hakkında görüş alışverişi yapmak istiyoruz.", "Ülkelerimiz arasındaki iş birliğini artırmak amacıyla görüşme talep ediyoruz.", "Diplomatik ilişkiler konusunda müzakere yapmak istiyoruz.", "Barışçıl çözümler adına sizinle görüşmek istiyoruz.", "Hükümetiniz ile resmi temas kurmak adına toplantı talebinde bulunuyoruz." };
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
/*  42 */     return (paramInt == 7777);
/*     */   }
/*     */   
/*     */   public static String getMeetingTitle() {
/*  46 */     return "Görüşme Talep Et";
/*     */   }
/*     */   
/*     */   public static String getMeetingMessage(int paramInt) {
/*  50 */     if (paramInt < 0 || paramInt >= MEETING_MESSAGES.length) {
/*  51 */       return MEETING_MESSAGES[0];
/*     */     }
/*  53 */     return MEETING_MESSAGES[paramInt];
/*     */   }
/*     */   
/*     */   public static int getMeetingMessagesSize() {
/*  57 */     return MEETING_MESSAGES.length;
/*     */   }
/*     */   
/*     */   public static int getMeetingButtonImage() {
/*  61 */     if (meetingButtonImage < 0) {
/*  62 */       meetingButtonImage = ImageManager.addImage("ui/league/gorusme.png");
/*     */     }
/*  64 */     return meetingButtonImage;
/*     */   }
/*     */   
/*     */   public static int getCallNotificationImage() {
/*  68 */     if (callNotificationImage < 0) {
/*  69 */       callNotificationImage = ImageManager.addImage("ui/league/cagirma.png");
/*     */     }
/*  71 */     return callNotificationImage;
/*     */   }
/*     */   
/*     */   public static int getOilBarImage() {
/*  75 */     if (oilBarImage < 0) {
/*     */       try {
/*  77 */         oilBarImage = ImageManager.addImage("ui/league/oil_bar.png");
/*  78 */       } catch (Exception exception) {
/*  79 */         oilBarImage = Images.goods;
/*     */       } 
/*     */     }
/*  82 */     return oilBarImage;
/*     */   }
/*     */   
/*     */   public static void playMeetingSound() {
/*     */     try {
/*  87 */       if (meetingSound == null) {
/*  88 */         meetingSound = Gdx.audio.newSound(FileManager.loadFile("ui/league/gorusme.ogg"));
/*     */       }
/*  90 */       meetingSound.stop();
/*  91 */       meetingSound.play(SoundsManager.soundsVolume * SoundsManager.masterVolume);
/*  92 */     } catch (Exception exception) {
/*     */       try {
/*  94 */         Game.soundsManager.playSound(SoundsManager.EVENT_INFO);
/*  95 */       } catch (Exception exception1) {}
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public static void showIncomingMeeting(int paramInt1, int paramInt2) {
/* 101 */     showIncomingMeeting(paramInt1, paramInt2, null);
/*     */   }
/*     */   
/*     */   public static void showIncomingMeeting(int paramInt1, int paramInt2, String paramString) {
/*     */     try {
/* 106 */       playMeetingSound();
/* 107 */       String str1 = normalizeMeetingMessage(paramString);
/* 108 */       if (str1 == null || str1.length() == 0) {
/* 109 */         str1 = getMeetingMessage(paramInt2);
/*     */       }
/* 111 */       ArrayList<MenuElement_HoverElement> arrayList = new ArrayList();
/* 112 */       ArrayList<LargeMeetingFlag> arrayList1 = new ArrayList();
/* 113 */       String str2 = str1;
/* 114 */       String str3 = null;
/* 115 */       if (str1.length() > 72) {
/* 116 */         int i = str1.lastIndexOf(' ', 72);
/* 117 */         if (i < 18) {
/* 118 */           i = 72;
/*     */         }
/* 120 */         str2 = str1.substring(0, i).trim();
/* 121 */         str3 = str1.substring(i).trim();
/*     */       } 
/* 123 */       LargeMeetingFlag largeMeetingFlag = new LargeMeetingFlag(paramInt1, 0, CFG.PADDING * 4);
/* 124 */       arrayList1.add(largeMeetingFlag);
/* 125 */       arrayList1.add(new MeetingTextBlock(str2, str3, largeMeetingFlag.getHeight()));
/* 126 */       arrayList.add(new MenuElement_HoverElement(arrayList1));
/* 127 */       Game.menuManager.addToast(new Toast(arrayList, 7777, 6500));
/* 128 */     } catch (Exception exception) {
/* 129 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   private static String normalizeMeetingMessage(String paramString) {
/* 134 */     if (paramString == null) {
/* 135 */       return null;
/*     */     }
/* 137 */     String str = paramString.replace('\r', ' ').replace('\n', ' ').trim();
/* 138 */     while (str.indexOf("  ") >= 0) {
/* 139 */       str = str.replace("  ", " ");
/*     */     }
/* 141 */     if (str.length() > 160) {
/* 142 */       str = str.substring(0, 160).trim();
/*     */     }
/* 144 */     return str;
/*     */   }
/*     */   
/*     */   public static class MeetingTextBlock implements MenuElement_HoverElement_Type {
/*     */     private final String line1;
/*     */     private final String line2;
/*     */     private final int width;
/*     */     private final int height;
/*     */     
/*     */     public MeetingTextBlock(String param1String1, String param1String2, int param1Int) {
/* 154 */       this.line1 = param1String1;
/* 155 */       this.line2 = param1String2;
/* 156 */       Renderer.glyphLayout.setText(Renderer.fontMain.get(CFG.FONT_REGULAR), param1String1);
/* 157 */       int i = (int)Renderer.glyphLayout.width;
/* 158 */       int j = 0;
/* 159 */       if (param1String2 != null && param1String2.length() > 0) {
/* 160 */         Renderer.glyphLayout.setText(Renderer.fontMain.get(CFG.FONT_REGULAR), param1String2);
/* 161 */         j = (int)Renderer.glyphLayout.width;
/*     */       } 
/* 163 */       this.width = Math.max(i, j);
/* 164 */       this.height = Math.max(param1Int, (param1String2 != null && param1String2.length() > 0) ? (CFG.TEXT_HEIGHT * 2 + CFG.PADDING) : CFG.TEXT_HEIGHT);
/*     */     }
/*     */     
/*     */     public void draw(SpriteBatch param1SpriteBatch, int param1Int1, int param1Int2, float param1Float, int param1Int3) {
/* 168 */       int i = (this.line2 != null && this.line2.length() > 0) ? (CFG.TEXT_HEIGHT * 2 + CFG.PADDING) : CFG.TEXT_HEIGHT;
/* 169 */       int j = param1Int2 + this.height / 2 - i / 2;
/* 170 */       Renderer.drawText(param1SpriteBatch, CFG.FONT_REGULAR, this.line1, param1Int1, j, new Color(Colors.HOVER_LEFT.r, Colors.HOVER_LEFT.g, Colors.HOVER_LEFT.b, param1Float));
/* 171 */       if (this.line2 != null && this.line2.length() > 0) {
/* 172 */         Renderer.drawText(param1SpriteBatch, CFG.FONT_REGULAR, this.line2, param1Int1, j + CFG.TEXT_HEIGHT + CFG.PADDING, new Color(Colors.HOVER_LEFT.r, Colors.HOVER_LEFT.g, Colors.HOVER_LEFT.b, param1Float));
/*     */       }
/*     */     }
/*     */     
/*     */     public int getWidth() {
/* 177 */       return this.width;
/*     */     }
/*     */     
/*     */     public int getHeight() {
/* 181 */       return this.height;
/*     */     }
/*     */   }
/*     */   
/*     */   public static class LargeMeetingFlag implements MenuElement_HoverElement_Type {
/*     */     private final int civID;
/*     */     private final int offsetLeft;
/*     */     private final int offsetRight;
/*     */     private final int width;
/*     */     private final int height;
/*     */     
/*     */     public LargeMeetingFlag(int param1Int1, int param1Int2, int param1Int3) {
/* 193 */       this.civID = param1Int1;
/* 194 */       this.offsetLeft = param1Int2;
/* 195 */       this.offsetRight = param1Int3;
/* 196 */       this.width = Math.max(CFG.CIV_FLAG_WIDTH * 4, CFG.TEXT_HEIGHT * 7);
/* 197 */       this.height = Math.max(CFG.CIV_FLAG_HEIGHT * 3, CFG.TEXT_HEIGHT * 3);
/*     */     }
/*     */     
/*     */     public void draw(SpriteBatch param1SpriteBatch, int param1Int1, int param1Int2, float param1Float, int param1Int3) {
/* 201 */       int i = this.width;
/* 202 */       int j = this.height;
/* 203 */       int k = param1Int1 + this.offsetLeft;
/* 204 */       int m = param1Int2 - CFG.PADDING / 2;
/* 205 */       param1SpriteBatch.setColor(new Color(1.0F, 1.0F, 1.0F, param1Float));
/*     */       try {
/* 207 */         if (this.civID >= 0) {
/* 208 */           Game.getCiv(this.civID).getFlag().draw(param1SpriteBatch, k, m, i, j);
/*     */         } else {
/* 210 */           ImageManager.getImage(Images.randomCivilizationFlag).draw(param1SpriteBatch, k, m, i, j);
/*     */         } 
/* 212 */       } catch (Exception exception) {
/* 213 */         ImageManager.getImage(Images.randomCivilizationFlag).draw(param1SpriteBatch, k, m, i, j);
/*     */       } 
/* 215 */       ImageManager.getImage(Images.flag_rect).draw(param1SpriteBatch, k, m, i, j);
/*     */     }
/*     */     
/*     */     public int getWidth() {
/* 219 */       return this.offsetLeft + this.width + this.offsetRight;
/*     */     }
/*     */     
/*     */     public int getHeight() {
/* 223 */       return this.height;
/*     */     }
/*     */   }
/*     */   
/*     */   public static class Spacer implements MenuElement_HoverElement_Type {
/*     */     private final int width;
/*     */     private final int height;
/*     */     
/*     */     public Spacer(int param1Int1, int param1Int2) {
/* 232 */       this.width = param1Int1;
/* 233 */       this.height = param1Int2;
/*     */     }
/*     */ 
/*     */     
/*     */     public void draw(SpriteBatch param1SpriteBatch, int param1Int1, int param1Int2, float param1Float, int param1Int3) {}
/*     */     
/*     */     public int getWidth() {
/* 240 */       return this.width;
/*     */     }
/*     */     
/*     */     public int getHeight() {
/* 244 */       return this.height;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\User\Desktop\privateleague\test74_multiplayer_ready_meeting_gold_20260612.jar!\aoc\kingdoms\lukasz\league\LeagueAssets.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */