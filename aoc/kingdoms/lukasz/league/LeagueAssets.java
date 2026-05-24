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
/*  28 */   private static int gifLeaderImage = -1;
/*  29 */   private static Sound meetingSound = null;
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
/*     */   public static int getGifLeaderImage() {
/*     */     if (gifLeaderImage < 0) {
/*     */       try {
/*     */         gifLeaderImage = ImageManager.addImage("ui/league/giflogo.png");
/*     */       } catch (Exception exception) {
/*     */         gifLeaderImage = Images.infoCrown;
/*     */       }
/*     */     }
/*     */     return gifLeaderImage;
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
/*     */     try {
/* 102 */       playMeetingSound();
/* 103 */       String str1 = getMeetingMessage(paramInt2);
/* 104 */       ArrayList<MenuElement_HoverElement> arrayList = new ArrayList();
/* 105 */       ArrayList<MenuElement_HoverElement_Type> arrayList1 = new ArrayList();
/* 106 */       String str2 = str1;
/* 107 */       String str3 = null;
/* 108 */       if (str1.length() > 72) {
/* 109 */         int i = str1.lastIndexOf(' ', 72);
/* 110 */         if (i < 18) {
/* 111 */           i = 72;
/*     */         }
/* 113 */         str2 = str1.substring(0, i).trim();
/* 114 */         str3 = str1.substring(i).trim();
/*     */       } 
/* 116 */       LargeMeetingFlag largeMeetingFlag = new LargeMeetingFlag(paramInt1, 0, CFG.PADDING * 4);
/* 117 */       arrayList1.add(largeMeetingFlag);
/* 118 */       arrayList1.add(new MeetingTextBlock(str2, str3, largeMeetingFlag.getHeight()));
/* 119 */       arrayList.add(new MenuElement_HoverElement(arrayList1));
/* 120 */       Game.menuManager.addToast(new Toast(arrayList, 7777, 6500));
/* 121 */     } catch (Exception exception) {
/* 122 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static class MeetingTextBlock implements MenuElement_HoverElement_Type {
/*     */     private final String line1;
/*     */     private final String line2;
/*     */     private final int width;
/*     */     private final int height;
/*     */     
/*     */     public MeetingTextBlock(String param1String1, String param1String2, int param1Int) {
/* 133 */       this.line1 = param1String1;
/* 134 */       this.line2 = param1String2;
/* 135 */       Renderer.glyphLayout.setText(Renderer.fontMain.get(CFG.FONT_REGULAR), param1String1);
/* 136 */       int i = (int)Renderer.glyphLayout.width;
/* 137 */       int j = 0;
/* 138 */       if (param1String2 != null && param1String2.length() > 0) {
/* 139 */         Renderer.glyphLayout.setText(Renderer.fontMain.get(CFG.FONT_REGULAR), param1String2);
/* 140 */         j = (int)Renderer.glyphLayout.width;
/*     */       } 
/* 142 */       this.width = Math.max(i, j);
/* 143 */       this.height = Math.max(param1Int, (param1String2 != null && param1String2.length() > 0) ? (CFG.TEXT_HEIGHT * 2 + CFG.PADDING) : CFG.TEXT_HEIGHT);
/*     */     }
/*     */     
/*     */     public void draw(SpriteBatch param1SpriteBatch, int param1Int1, int param1Int2, float param1Float, int param1Int3) {
/* 147 */       int i = (this.line2 != null && this.line2.length() > 0) ? (CFG.TEXT_HEIGHT * 2 + CFG.PADDING) : CFG.TEXT_HEIGHT;
/* 148 */       int j = param1Int2 + this.height / 2 - i / 2;
/* 149 */       Renderer.drawText(param1SpriteBatch, CFG.FONT_REGULAR, this.line1, param1Int1, j, new Color(Colors.HOVER_LEFT.r, Colors.HOVER_LEFT.g, Colors.HOVER_LEFT.b, param1Float));
/* 150 */       if (this.line2 != null && this.line2.length() > 0) {
/* 151 */         Renderer.drawText(param1SpriteBatch, CFG.FONT_REGULAR, this.line2, param1Int1, j + CFG.TEXT_HEIGHT + CFG.PADDING, new Color(Colors.HOVER_LEFT.r, Colors.HOVER_LEFT.g, Colors.HOVER_LEFT.b, param1Float));
/*     */       }
/*     */     }
/*     */     
/*     */     public int getWidth() {
/* 156 */       return this.width;
/*     */     }
/*     */     
/*     */     public int getHeight() {
/* 160 */       return this.height;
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
/* 172 */       this.civID = param1Int1;
/* 173 */       this.offsetLeft = param1Int2;
/* 174 */       this.offsetRight = param1Int3;
/* 175 */       this.width = Math.max(CFG.CIV_FLAG_WIDTH * 4, CFG.TEXT_HEIGHT * 7);
/* 176 */       this.height = Math.max(CFG.CIV_FLAG_HEIGHT * 3, CFG.TEXT_HEIGHT * 3);
/*     */     }
/*     */     
/*     */     public void draw(SpriteBatch param1SpriteBatch, int param1Int1, int param1Int2, float param1Float, int param1Int3) {
/* 180 */       int i = this.width;
/* 181 */       int j = this.height;
/* 182 */       int k = param1Int1 + this.offsetLeft;
/* 183 */       int m = param1Int2 - CFG.PADDING / 2;
/* 184 */       param1SpriteBatch.setColor(new Color(1.0F, 1.0F, 1.0F, param1Float));
/*     */       try {
/* 186 */         if (this.civID >= 0) {
/* 187 */           Game.getCiv(this.civID).getFlag().draw(param1SpriteBatch, k, m, i, j);
/*     */         } else {
/* 189 */           ImageManager.getImage(Images.randomCivilizationFlag).draw(param1SpriteBatch, k, m, i, j);
/*     */         } 
/* 191 */       } catch (Exception exception) {
/* 192 */         ImageManager.getImage(Images.randomCivilizationFlag).draw(param1SpriteBatch, k, m, i, j);
/*     */       } 
/* 194 */       ImageManager.getImage(Images.flag_rect).draw(param1SpriteBatch, k, m, i, j);
/*     */     }
/*     */     
/*     */     public int getWidth() {
/* 198 */       return this.offsetLeft + this.width + this.offsetRight;
/*     */     }
/*     */     
/*     */     public int getHeight() {
/* 202 */       return this.height;
/*     */     }
/*     */   }
/*     */   
/*     */   public static class Spacer implements MenuElement_HoverElement_Type {
/*     */     private final int width;
/*     */     private final int height;
/*     */     
/*     */     public Spacer(int param1Int1, int param1Int2) {
/* 211 */       this.width = param1Int1;
/* 212 */       this.height = param1Int2;
/*     */     }
/*     */ 
/*     */     
/*     */     public void draw(SpriteBatch param1SpriteBatch, int param1Int1, int param1Int2, float param1Float, int param1Int3) {}
/*     */     
/*     */     public int getWidth() {
/* 219 */       return this.width;
/*     */     }
/*     */     
/*     */     public int getHeight() {
/* 223 */       return this.height;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\PC\Downloads\multi-hotjoin-client-consent-async2.jar!\aoc\kingdoms\lukasz\league\LeagueAssets.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */
