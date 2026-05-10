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
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Flag;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.Gdx;
/*     */ import com.badlogic.gdx.audio.Sound;
/*     */ import com.badlogic.gdx.graphics.Color;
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
/*     */   private static final int MEETING_LINE_WRAP = 72;
/*     */   
/*  26 */   private static final String[] MEETING_MESSAGES = new String[] { "Ülkeniz ile diplomatik bir görüşme gerçekleştirmek istiyoruz.", "İki devlet arasındaki ilişkileri geliştirmek adına toplantı talep ediyoruz.", "Önemli konuları görüşmek için temsilcilerinizle bir araya gelmek istiyoruz.", "Karşılıklı çıkarlarımız doğrultusunda diplomatik görüşme öneriyoruz.", "Yakın zamanda resmi bir toplantı düzenlemek istiyoruz.", "Bölgesel gelişmeler hakkında görüş alışverişi yapmak istiyoruz.", "Ülkelerimiz arasındaki iş birliğini artırmak amacıyla görüşme talep ediyoruz.", "Diplomatik ilişkiler konusunda müzakere yapmak istiyoruz.", "Barışçıl çözümler adına sizinle görüşmek istiyoruz.", "Hükümetiniz ile resmi temas kurmak adına toplantı talebinde bulunuyoruz." };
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
/*  89 */       ArrayList<MenuElement_HoverElement_Type> arrayList1 = new ArrayList();
/*  90 */       String str2 = str1;
/*  91 */       String str3 = null;
/*  92 */       if (str1.length() > MEETING_LINE_WRAP) {
/*  93 */         int i = str1.lastIndexOf(' ', MEETING_LINE_WRAP);
/*  94 */         if (i < 18) {
/*  95 */           i = MEETING_LINE_WRAP;
/*     */         }
/*  97 */         str2 = str1.substring(0, i).trim();
/*  98 */         str3 = str1.substring(i).trim();
/*     */       } 
/* 100 */       LargeMeetingFlag flagElement = new LargeMeetingFlag(paramInt1, 0, CFG.PADDING * 4);
/*     */       arrayList1.add(flagElement);
/* 101 */       arrayList1.add(new MeetingTextBlock(str2, str3, flagElement.getHeight()));
/* 102 */       arrayList.add(new MenuElement_HoverElement(arrayList1));
/* 109 */       Game.menuManager.addToast(new Toast(arrayList, 7777, 6500));
/* 110 */     } catch (Exception exception) {
/* 111 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static class MeetingTextBlock implements MenuElement_HoverElement_Type {
/*     */     private final String line1;
/*     */     private final String line2;
/*     */     private final int width;
/*     */     private final int height;
/*     */     
/*     */     public MeetingTextBlock(String line1, String line2, int minHeight) {
/*     */       this.line1 = line1;
/*     */       this.line2 = line2;
/*     */       Renderer.glyphLayout.setText(Renderer.fontMain.get(CFG.FONT_REGULAR), line1);
/*     */       int w1 = (int)Renderer.glyphLayout.width;
/*     */       int w2 = 0;
/*     */       if (line2 != null && line2.length() > 0) {
/*     */         Renderer.glyphLayout.setText(Renderer.fontMain.get(CFG.FONT_REGULAR), line2);
/*     */         w2 = (int)Renderer.glyphLayout.width;
/*     */       } 
/*     */       this.width = Math.max(w1, w2);
/*     */       this.height = Math.max(minHeight, (line2 != null && line2.length() > 0) ? (CFG.TEXT_HEIGHT * 2 + CFG.PADDING) : CFG.TEXT_HEIGHT);
/*     */     }
/*     */     
/*     */     public void draw(SpriteBatch oSB, int nPosX, int nPosY, float nAlpha, int iMaxWidth) {
/*     */       int textLinesHeight = (this.line2 != null && this.line2.length() > 0) ? (CFG.TEXT_HEIGHT * 2 + CFG.PADDING) : CFG.TEXT_HEIGHT;
/*     */       int y = nPosY + this.height / 2 - textLinesHeight / 2;
/*     */       Renderer.drawText(oSB, CFG.FONT_REGULAR, this.line1, nPosX, y, new Color(Colors.HOVER_LEFT.r, Colors.HOVER_LEFT.g, Colors.HOVER_LEFT.b, nAlpha));
/*     */       if (this.line2 != null && this.line2.length() > 0) {
/*     */         Renderer.drawText(oSB, CFG.FONT_REGULAR, this.line2, nPosX, y + CFG.TEXT_HEIGHT + CFG.PADDING, new Color(Colors.HOVER_LEFT.r, Colors.HOVER_LEFT.g, Colors.HOVER_LEFT.b, nAlpha));
/*     */       } 
/*     */     }
/*     */     
/*     */     public int getWidth() {
/*     */       return this.width;
/*     */     }
/*     */     
/*     */     public int getHeight() {
/*     */       return this.height;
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
/*     */     public LargeMeetingFlag(int civID, int offsetLeft, int offsetRight) {
/*     */       this.civID = civID;
/*     */       this.offsetLeft = offsetLeft;
/*     */       this.offsetRight = offsetRight;
/*     */       this.width = Math.max(CFG.CIV_FLAG_WIDTH * 4, CFG.TEXT_HEIGHT * 7);
/*     */       this.height = Math.max(CFG.CIV_FLAG_HEIGHT * 3, CFG.TEXT_HEIGHT * 3);
/*     */     }
/*     */     
/*     */     public void draw(SpriteBatch oSB, int nPosX, int nPosY, float nAlpha, int iMaxWidth) {
/*     */       int flagW = this.width;
/*     */       int flagH = this.height;
/*     */       int drawX = nPosX + this.offsetLeft;
/*     */       int drawY = nPosY - CFG.PADDING / 2;
/*     */       oSB.setColor(new Color(1.0F, 1.0F, 1.0F, nAlpha));
/*     */       try {
/*     */         if (this.civID >= 0) {
/*     */           Game.getCiv(this.civID).getFlag().draw(oSB, drawX, drawY, flagW, flagH);
/*     */         } else {
/*     */           ImageManager.getImage(Images.randomCivilizationFlag).draw(oSB, drawX, drawY, flagW, flagH);
/*     */         } 
/*     */       } catch (Exception ex) {
/*     */         ImageManager.getImage(Images.randomCivilizationFlag).draw(oSB, drawX, drawY, flagW, flagH);
/*     */       } 
/*     */       ImageManager.getImage(Images.flag_rect).draw(oSB, drawX, drawY, flagW, flagH);
/*     */     }
/*     */     
/*     */     public int getWidth() {
/*     */       return this.offsetLeft + this.width + this.offsetRight;
/*     */     }
/*     */     
/*     */     public int getHeight() {
/*     */       return this.height;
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
