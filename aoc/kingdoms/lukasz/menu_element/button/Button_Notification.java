/*     */ package aoc.kingdoms.lukasz.menu_element.button;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Player.Notification.Notification;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ 
/*     */ public class Button_Notification
/*     */   extends Button {
/*  15 */   public int ANIMATION_TIME = 350;
/*     */   
/*     */   public String sText2;
/*  18 */   public int iTextWidth2 = 0;
/*     */   
/*     */   public int imageID;
/*     */   
/*     */   public int iconWidth;
/*     */   
/*     */   public int iconHeight;
/*     */   public int notificationID;
/*     */   public long lTime;
/*  27 */   float fAlpha = 1.0F;
/*     */   
/*     */   public Button_Notification(String sText, String sText2, int nPosX, int nPosY, int nWidth, int nHeight, int imageID, int notificationID, long lTime) {
/*  30 */     super(sText, CFG.FONT_REGULAR_SMALL, -1, nPosX, nPosY, nWidth, nHeight, true);
/*     */     
/*  32 */     this.imageID = imageID;
/*  33 */     this.notificationID = notificationID;
/*  34 */     this.lTime = lTime;
/*     */     
/*  36 */     this.sText2 = sText2;
/*  37 */     Renderer.glyphLayout.setText(Renderer.fontMain.get(this.fontID), sText2);
/*  38 */     this.iTextWidth2 = (int)Renderer.glyphLayout.width;
/*     */     
/*  40 */     updateIcon();
/*     */     
/*  42 */     updateTextWidth();
/*     */   }
/*     */   
/*     */   public void updateTextWidth() {
/*  46 */     int tWMax = 0;
/*  47 */     while (this.iTextWidth > getWidth() - this.iTextWidth2 - CFG.PADDING * 7 - this.iconWidth && getText().length() > 5 && ++tWMax < 100) {
/*  48 */       setText(getText().substring(0, Math.max(1, getText().length() - 3)) + ".");
/*     */     }
/*     */   }
/*     */   
/*     */   public void updateIcon() {
/*  53 */     float iconScale = getImageScale(this.imageID) * 1.2F;
/*  54 */     this.iconWidth = (int)(ImageManager.getImage(this.imageID).getWidth() * iconScale);
/*  55 */     this.iconHeight = (int)(ImageManager.getImage(this.imageID).getHeight() * iconScale);
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {
/*  60 */     if (this.lTime + this.ANIMATION_TIME >= CFG.currentTimeMillis) {
/*  61 */       this.fAlpha = Math.min(1.0F, (float)(CFG.currentTimeMillis - this.lTime) / this.ANIMATION_TIME);
/*  62 */       iTranslateX = (int)(iTranslateX + CFG.BUTTON_WIDTH - CFG.BUTTON_WIDTH * this.fAlpha);
/*     */     } 
/*     */     
/*  65 */     super.draw(oSB, iTranslateX, iTranslateY, isActive, scrollableY);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void drawButtonBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/*  70 */     oSB.setColor(new Color(Colors.COLOR_NOTIFICATION_BG.r, Colors.COLOR_NOTIFICATION_BG.g, Colors.COLOR_NOTIFICATION_BG.b, ((getIsHovered() || isActive) ? 0.975F : 0.925F) * this.fAlpha));
/*  71 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), 1.0F);
/*  72 */     oSB.setColor(Color.WHITE);
/*     */     
/*  74 */     oSB.setColor(new Color(Colors.COLOR_NOTIFICATION_OVER.r, Colors.COLOR_NOTIFICATION_OVER.g, Colors.COLOR_NOTIFICATION_OVER.b, 0.3F * this.fAlpha));
/*  75 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight());
/*     */     
/*  77 */     oSB.setColor(new Color(Colors.COLOR_NOTIFICATION_OVER.r, Colors.COLOR_NOTIFICATION_OVER.g, Colors.COLOR_NOTIFICATION_OVER.b, 0.35F * this.fAlpha));
/*  78 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight());
/*     */     
/*  80 */     oSB.setColor(new Color(Colors.COLOR_NOTIFICATION_OVER.r, Colors.COLOR_NOTIFICATION_OVER.g, Colors.COLOR_NOTIFICATION_OVER.b, 0.3F * this.fAlpha));
/*  81 */     Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight());
/*     */ 
/*     */     
/*  84 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.25F * this.fAlpha));
/*  85 */     Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), CFG.PADDING * 2, false, true);
/*  86 */     Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - CFG.PADDING * 2 + iTranslateY, getWidth(), CFG.PADDING * 2);
/*     */     
/*  88 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.25F * this.fAlpha));
/*  89 */     Renderer.drawBox(oSB, Images.statsRectBGBorder, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), 1.0F);
/*     */     
/*  91 */     oSB.setColor(new Color(Colors.COLOR_NOTIFICATION_BG.r, Colors.COLOR_NOTIFICATION_BG.g, Colors.COLOR_NOTIFICATION_BG.b, 0.25F));
/*  92 */     Renderer.drawBox(oSB, Images.statsRectBGBorder, getPosX() - 1 + iTranslateX, getPosY() - 1 + iTranslateY, getWidth() + 2, getHeight() + 2, 1.0F);
/*     */ 
/*     */     
/*  95 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.5F * this.fAlpha));
/*  96 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - 1 + iTranslateY, getWidth(), 1);
/*  97 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), 1);
/*     */     
/*  99 */     oSB.setColor(new Color(Colors.COLOR_NOTIFICATION_OVER.r, Colors.COLOR_NOTIFICATION_OVER.g, Colors.COLOR_NOTIFICATION_OVER.b, 0.85F * this.fAlpha));
/* 100 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - 2 + iTranslateY, getWidth(), 1);
/* 101 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + 1 + iTranslateY, getWidth(), 1);
/*     */ 
/*     */     
/* 104 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.55F * this.fAlpha));
/* 105 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - 1 + iTranslateY, getWidth(), 1);
/* 106 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), 1);
/*     */     
/* 108 */     oSB.setColor(new Color(Colors.COLOR_NOTIFICATION_OVER.r, Colors.COLOR_NOTIFICATION_OVER.g, Colors.COLOR_NOTIFICATION_OVER.b, 0.9F * this.fAlpha));
/* 109 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - 2 + iTranslateY, getWidth(), 1);
/* 110 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + 1 + iTranslateY, getWidth(), 1);
/*     */     
/* 112 */     oSB.setColor(Color.WHITE);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 117 */     drawIcon(oSB, iTranslateX, iTranslateY, isActive);
/*     */     
/* 119 */     Renderer.drawText(oSB, this.fontID, getTextToDraw(), getPosX() + this.iconWidth + CFG.PADDING * 4 + iTranslateX, getPosY() + getHeight() / 2 - getTextHeight() / 2 + iTranslateY, getColor2(getColor(isActive)));
/* 120 */     Renderer.drawText(oSB, this.fontID, this.sText2, getPosX() + getWidth() - CFG.PADDING * 2 - this.iTextWidth2 + iTranslateX, getPosY() + getHeight() / 2 - getTextHeight() / 2 + iTranslateY, getColor2(getColor(isActive)));
/*     */   }
/*     */   
/*     */   protected void drawIcon(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 124 */     oSB.setColor(new Color(1.0F, 1.0F, 1.0F, this.fAlpha));
/* 125 */     ImageManager.getImage(this.imageID).draw(oSB, getPosX() + CFG.PADDING * 2 + iTranslateX, getPosY() + getHeight() / 2 - this.iconHeight / 2 + iTranslateY, this.iconWidth, this.iconHeight);
/* 126 */     oSB.setColor(Color.WHITE);
/*     */   }
/*     */ 
/*     */   
/*     */   protected Color getColor(boolean isActive) {
/* 131 */     return Colors.getColorButton(isActive, getIsHovered());
/*     */   }
/*     */   
/*     */   protected Color getColor2(Color outColor) {
/* 135 */     return new Color(outColor.r, outColor.g, outColor.b, this.fAlpha);
/*     */   }
/*     */   
/*     */   public float getImageScale(int iImageID) {
/* 139 */     return CFG.TEXT_HEIGHT / ImageManager.getImage(iImageID).getHeight();
/*     */   }
/*     */ 
/*     */   
/*     */   public void actionElement() {
/*     */     try {
/* 145 */       ((Notification)Game.player.lNotifications.get(this.notificationID)).onAction();
/*     */       
/* 147 */       Game.player.removeNotification(this.notificationID);
/* 148 */     } catch (Exception exception) {}
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void actionElementPPM() {
/* 155 */     Game.player.removeNotification(this.notificationID);
/*     */   }
/*     */ 
/*     */   
/*     */   public void buildElementHover() {
/*     */     try {
/* 161 */       this.menuElementHover = ((Notification)Game.player.lNotifications.get(this.notificationID)).buildMenuElementHover();
/* 162 */     } catch (Exception exception) {}
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\button\Button_Notification.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */