/*     */ package aoc.kingdoms.lukasz.menu_element;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu.MenuManager;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.Button;
/*     */ import aoc.kingdoms.lukasz.menus.MainMenu;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Court.InGame_CourtOptions;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Court.InGame_CourtOptions2;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class IconCourt
/*     */   extends Button
/*     */ {
/*     */   public int imageID;
/*     */   public int id;
/*     */   public int widthDraw;
/*     */   
/*     */   public IconCourt(String sText, int imageID, int nPosX, int nPosY, int nWidth, int nHeight, int id, int widthDraw) {
/*  27 */     this.imageID = imageID;
/*  28 */     this.id = id;
/*  29 */     this.widthDraw = widthDraw;
/*     */     
/*  31 */     init(sText, CFG.FONT_REGULAR_SMALL, 0, nPosX, nPosY, nWidth, nHeight, true, true, false, false);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void drawButtonBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/*  36 */     int posX = getPosX() + iTranslateX + Game.settingsManager.IN_GAME_LEFT_PADDING_EXTRA;
/*  37 */     int posY = getPosY() + iTranslateY;
/*     */     
/*  39 */     if (InGame_CourtOptions2.isOptionHovered) {
/*  40 */       int extraX = 0;
/*  41 */       float perc = 1.0F;
/*     */       
/*  43 */       if (InGame_CourtOptions2.TEXT_TIME + InGame_CourtOptions2.TEXT_ANIMATION_TIME >= CFG.currentTimeMillis) {
/*  44 */         perc = (float)(CFG.currentTimeMillis - InGame_CourtOptions2.TEXT_TIME) / InGame_CourtOptions2.TEXT_ANIMATION_TIME;
/*  45 */         extraX = -InGame_CourtOptions2.textMaxWidth + (int)(InGame_CourtOptions2.textMaxWidth * perc);
/*     */       } 
/*     */       
/*  48 */       posX += extraX + 1 + this.widthDraw;
/*     */       
/*  50 */       oSB.setColor(new Color(Colors.COLOR_GRADIENT_BG_BLUE.r, Colors.COLOR_GRADIENT_BG_BLUE.g, Colors.COLOR_GRADIENT_BG_BLUE.b, 1.0F * perc));
/*  51 */       ImageManager.getImage(Images.gradientHorizontal).draw(oSB, posX, posY, InGame_CourtOptions2.textMaxWidth, getHeight() + 1);
/*     */       
/*  53 */       oSB.setColor(new Color(Colors.COLOR_GRADIENT_BG_BLUE.r, Colors.COLOR_GRADIENT_BG_BLUE.g, Colors.COLOR_GRADIENT_BG_BLUE.b, 0.9F * perc));
/*  54 */       ImageManager.getImage(Images.gradientHorizontal).draw(oSB, posX, posY, InGame_CourtOptions2.textMaxWidth, getHeight() + 1);
/*     */       
/*  56 */       oSB.setColor(new Color(Colors.COLOR_GRADIENT_BG_BLUE.r, Colors.COLOR_GRADIENT_BG_BLUE.g, Colors.COLOR_GRADIENT_BG_BLUE.b, 0.75F * perc));
/*  57 */       Images.gradientFull.draw(oSB, posX, posY, InGame_CourtOptions2.textMaxWidth, getHeight() + 1);
/*     */       
/*  59 */       oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE3.r, Colors.COLOR_GRADIENT_OVER_BLUE3.g, Colors.COLOR_GRADIENT_OVER_BLUE3.b, 0.15F * perc));
/*  60 */       ImageManager.getImage(Images.gradientXYVertical).draw(oSB, posX, posY, getTextWidth(), getHeight() + 1);
/*     */       
/*  62 */       oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.45F * perc));
/*  63 */       ImageManager.getImage(Images.gradientHorizontal).draw(oSB, posX, posY + 1, InGame_CourtOptions2.textMaxWidth, 1);
/*  64 */       ImageManager.getImage(Images.gradientHorizontal).draw(oSB, posX, posY + getHeight() + 1 - 2, InGame_CourtOptions2.textMaxWidth, 1);
/*     */       
/*  66 */       posX -= this.widthDraw;
/*     */       
/*  68 */       oSB.setColor(Color.WHITE);
/*     */       
/*  70 */       if (extraX != 0) {
/*  71 */         Color nColor = getColor(isActive);
/*  72 */         nColor = new Color(nColor.r, nColor.g, nColor.b, Math.min(1.0F, nColor.a * perc));
/*     */         
/*  74 */         Renderer.drawText(oSB, this.fontID, getTextToDraw(), posX + super.getWidth() + CFG.PADDING, posY + getHeight() / 2 - this.iTextHeight / 2, nColor);
/*     */       } else {
/*     */         
/*  77 */         Renderer.drawTextWithShadow(oSB, this.fontID, getTextToDraw(), posX + super.getWidth() + CFG.PADDING, posY + getHeight() / 2 - this.iTextHeight / 2, getColor(isActive));
/*     */       } 
/*     */       
/*  80 */       posX -= extraX + 1;
/*     */     } 
/*     */     
/*  83 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 0.4F));
/*  84 */     Images.gradientXY.draw(oSB, posX, posY, this.widthDraw, getHeight());
/*     */     
/*  86 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.45F));
/*     */     
/*  88 */     Images.gradientFull.draw(oSB, posX, posY, this.widthDraw, 1);
/*  89 */     Images.gradientFull.draw(oSB, posX, posY + getHeight() - 1, this.widthDraw, 1);
/*     */     
/*  91 */     oSB.setColor(Color.WHITE);
/*     */     
/*  93 */     if (InGame_CourtOptions.iActiveID == this.id) {
/*  94 */       oSB.setColor(new Color(Colors.COLOR_GRADIENT.r, Colors.COLOR_GRADIENT.g, Colors.COLOR_GRADIENT.b, 1.0F));
/*  95 */       ImageManager.getImage(Images.gradientXYVertical).draw(oSB, posX, posY, this.widthDraw, getHeight());
/*  96 */       ImageManager.getImage(Images.gradientXYVertical).draw(oSB, posX, posY + getHeight() / 2, this.widthDraw, getHeight() / 2);
/*     */     } 
/*     */     
/*  99 */     if (getIsHovered() || isActive) {
/* 100 */       oSB.setColor(new Color(Colors.COLOR_GRADIENT.r, Colors.COLOR_GRADIENT.g, Colors.COLOR_GRADIENT.b, 0.65F));
/* 101 */       ImageManager.getImage(Images.gradientXYVertical).draw(oSB, posX, posY, this.widthDraw, getHeight());
/*     */     } 
/*     */     
/* 104 */     if (InGame_CourtOptions.iActiveID == this.id) {
/* 105 */       oSB.setColor(MainMenu.sparksColors);
/* 106 */       MenuManager.sparksAnimationSidebarActive.draw2(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight());
/*     */     }
/* 108 */     else if (getIsHovered() || isActive) {
/* 109 */       oSB.setColor(MainMenu.sparksColors);
/* 110 */       MenuManager.sparksAnimationSidebar.draw2(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight());
/*     */     } 
/*     */     
/* 113 */     oSB.setColor(Color.WHITE);
/*     */   }
/*     */   
/*     */   public static Color getColor_gradientXY() {
/* 117 */     return new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 0.7F);
/*     */   }
/*     */   
/*     */   public static Color getColor_gradientFull() {
/* 121 */     return new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 0.45F);
/*     */   }
/*     */ 
/*     */   
/*     */   protected Color getColor(boolean isActive) {
/* 126 */     if (InGame_CourtOptions.iActiveID == this.id) {
/* 127 */       return Colors.HOVER_GOLD;
/*     */     }
/*     */     
/* 130 */     return super.getColor(isActive);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 135 */     if (getIsHovered() || isActive) {
/* 136 */       int imgW = (int)(ImageManager.getImage(getImageID()).getWidth() * 1.1F);
/* 137 */       int imgH = (int)(ImageManager.getImage(getImageID()).getHeight() * 1.1F);
/*     */       
/* 139 */       ImageManager.getImage(getImageID()).draw(oSB, getPosX() + iTranslateX + this.widthDraw / 2 - imgW / 2, getPosY() + iTranslateY + getHeight() / 2 - imgH / 2, imgW, imgH);
/*     */     } else {
/*     */       
/* 142 */       ImageManager.getImage(getImageID()).draw(oSB, getPosX() + iTranslateX + this.widthDraw / 2 - ImageManager.getImage(getImageID()).getWidth() / 2, getPosY() + iTranslateY + getHeight() / 2 - ImageManager.getImage(getImageID()).getHeight() / 2);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getWidth() {
/* 168 */     if (InGame_CourtOptions2.isOptionHovered) {
/* 169 */       return super.getWidth() + InGame_CourtOptions2.textMaxWidth / 2;
/*     */     }
/*     */     
/* 172 */     return super.getWidth();
/*     */   }
/*     */   
/*     */   public int getImageID() {
/* 176 */     return this.imageID;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getCurrent() {
/* 181 */     return this.id;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\IconCourt.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */