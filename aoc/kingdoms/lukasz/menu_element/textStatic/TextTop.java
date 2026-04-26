/*     */ package aoc.kingdoms.lukasz.menu_element.textStatic;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.SparksAnimation;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonGame;
/*     */ import aoc.kingdoms.lukasz.menus.MainMenu;
/*     */ import aoc.kingdoms.lukasz.menusInGame.InGame;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ 
/*     */ 
/*     */ public class TextTop
/*     */   extends MenuElement
/*     */ {
/*  22 */   public static final int EXTRA_WIDTH_BOX_PADDING = CFG.PADDING * 3;
/*     */   
/*  24 */   public String sText = null;
/*  25 */   public String sText2 = null;
/*     */   
/*  27 */   public int iTextWidth = -1;
/*  28 */   public int iTextHeight = -1;
/*     */   
/*     */   public int iTextPosX;
/*  31 */   public int fontID2 = 1;
/*  32 */   public int iTextWidth2 = -1;
/*  33 */   public int iTextHeight2 = -1;
/*     */   
/*     */   public int imageID;
/*     */   
/*     */   public int textPosY;
/*     */   
/*  39 */   protected static long lTimeAnimation = 0L;
/*  40 */   protected static int animationState = 0;
/*     */   
/*     */   public static final int ANIMATION_T = 1000;
/*  43 */   public SparksAnimation sparksAnimationTop = new SparksAnimation();
/*     */ 
/*     */ 
/*     */   
/*  47 */   public float lastValue = -997654.3F;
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
/*     */   public int WIDTH_LAST_TURN_UPDATE;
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
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {
/*  77 */     iTranslateX = getPosX() + iTranslateX;
/*  78 */     iTranslateY = getPosY() + iTranslateY;
/*     */     
/*  80 */     oSB.setColor(Colors.COLOR_GRADIENT_OVER_BLUE);
/*  81 */     (oSB.getColor()).a = 0.65F;
/*  82 */     Images.gradientFull.draw(oSB, iTranslateX, iTranslateY, getWidth(), getHeight());
/*     */     
/*  84 */     (oSB.getColor()).a = 0.3F;
/*  85 */     Images.gradientXY.draw(oSB, iTranslateX, iTranslateY, getWidth(), getHeight());
/*     */ 
/*     */     
/*  88 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.25F));
/*  89 */     Images.gradientXY.draw(oSB, iTranslateX, iTranslateY, getWidth(), CFG.PADDING * 2, false, true);
/*  90 */     Images.gradientXY.draw(oSB, iTranslateX, iTranslateY + getHeight() - CFG.PADDING * 2, getWidth(), CFG.PADDING * 2);
/*     */     
/*  92 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.25F));
/*  93 */     Renderer.drawBox(oSB, Images.statsRectBGBorder, iTranslateX, iTranslateY, getWidth(), getHeight(), 1.0F);
/*     */     
/*  95 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.5F));
/*  96 */     Images.gradientFull.draw(oSB, iTranslateX, iTranslateY + getHeight() - 1, getWidth(), 1);
/*  97 */     Images.gradientFull.draw(oSB, iTranslateX, iTranslateY, getWidth(), 1);
/*     */     
/*  99 */     oSB.setColor(Colors.COLOR_GRADIENT_OVER_BLUE);
/* 100 */     (oSB.getColor()).a = 0.85F;
/* 101 */     Images.gradientFull.draw(oSB, iTranslateX, iTranslateY + getHeight() - 2, getWidth(), 1);
/* 102 */     Images.gradientFull.draw(oSB, iTranslateX, iTranslateY + 1, getWidth(), 1);
/*     */ 
/*     */     
/* 105 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.55F));
/* 106 */     Images.gradientFull.draw(oSB, iTranslateX, iTranslateY + getHeight() - 1, getWidth(), 1);
/* 107 */     Images.gradientFull.draw(oSB, iTranslateX, iTranslateY, getWidth(), 1);
/*     */     
/* 109 */     oSB.setColor(Colors.COLOR_GRADIENT_OVER_BLUE);
/* 110 */     (oSB.getColor()).a = 0.9F;
/* 111 */     Images.gradientFull.draw(oSB, iTranslateX, iTranslateY + getHeight() - 2, getWidth(), 1);
/* 112 */     Images.gradientFull.draw(oSB, iTranslateX, iTranslateY + 1, getWidth(), 1);
/*     */     
/* 114 */     oSB.setColor(Color.WHITE);
/*     */     
/* 116 */     if (getIsHovered() || isActive || getIsActiveButton()) {
/* 117 */       oSB.setColor(new Color(Colors.COLOR_GRADIENT.r, Colors.COLOR_GRADIENT.g, Colors.COLOR_GRADIENT.b, 0.8F));
/* 118 */       Images.gradientXY.draw(oSB, iTranslateX, iTranslateY, getWidth(), getHeight());
/*     */       
/* 120 */       oSB.setColor(MainMenu.sparksColors);
/* 121 */       this.sparksAnimationTop.draw2(oSB, iTranslateX, iTranslateY, getWidth(), getHeight());
/*     */       
/* 123 */       oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 1.0F));
/* 124 */       Renderer.drawBox(oSB, Images.statsRectBGBorder, iTranslateX, iTranslateY, getWidth(), getHeight(), 1.0F);
/* 125 */       oSB.setColor(Color.WHITE);
/*     */     } 
/*     */ 
/*     */     
/* 129 */     if (getClickable() && getIsHovered() && animationState >= 0) {
/* 130 */       if (animationState == 0) {
/* 131 */         float drawPerc = Math.min(1.0F * (float)(CFG.currentTimeMillis - lTimeAnimation) / 1000.0F, 1.0F);
/*     */         
/* 133 */         oSB.setColor(ButtonGame.getColorLine());
/* 134 */         Images.line_32_off1.draw(oSB, iTranslateX + CFG.PADDING, iTranslateY + 1, (int)((getWidth() - CFG.PADDING * 2) * drawPerc), 1);
/* 135 */         Images.line_32_off1.draw(oSB, iTranslateX + CFG.PADDING, iTranslateY + getHeight() - 2, (int)((getWidth() - CFG.PADDING * 2) * drawPerc), 1);
/*     */         
/* 137 */         if (lTimeAnimation < CFG.currentTimeMillis - 1000L) {
/* 138 */           animationState++;
/* 139 */           lTimeAnimation = CFG.currentTimeMillis;
/*     */         } 
/*     */       } else {
/*     */         
/* 143 */         float drawPerc = Math.min(1.0F * (float)(CFG.currentTimeMillis - lTimeAnimation) / 1000.0F, 1.0F);
/*     */         
/* 145 */         oSB.setColor(ButtonGame.getColorLine());
/* 146 */         Images.line_32_off1.draw(oSB, iTranslateX + CFG.PADDING + (int)((getWidth() - CFG.PADDING * 2) * drawPerc), iTranslateY + 1, getWidth() - CFG.PADDING * 2 - (int)((getWidth() - CFG.PADDING * 2) * drawPerc), 1);
/* 147 */         Images.line_32_off1.draw(oSB, iTranslateX + CFG.PADDING + (int)((getWidth() - CFG.PADDING * 2) * drawPerc), iTranslateY + getHeight() - 2, getWidth() - CFG.PADDING * 2 - (int)((getWidth() - CFG.PADDING * 2) * drawPerc), 1);
/*     */         
/* 149 */         if (lTimeAnimation < CFG.currentTimeMillis - 1000L) {
/* 150 */           animationState = 0;
/* 151 */           lTimeAnimation = CFG.currentTimeMillis;
/*     */         } 
/*     */       } 
/*     */       
/* 155 */       oSB.setColor(Color.WHITE);
/*     */     } 
/*     */     
/* 158 */     ImageManager.getImage(getImageID()).draw(oSB, iTranslateX + EXTRA_WIDTH_BOX_PADDING, iTranslateY + (getHeight() - ImageManager.getImage(getImageID()).getHeight()) / 2);
/*     */     
/* 160 */     Renderer.drawTextWithShadow(oSB, this.fontID, getTextToDraw(), iTranslateX + this.iTextPosX, iTranslateY + this.textPosY, getColor(isActive));
/* 161 */     Renderer.drawTextWithShadow(oSB, this.fontID2, this.sText2, iTranslateX + this.iTextPosX, iTranslateY + this.textPosY + this.iTextHeight + CFG.PADDING, Colors.TEXT_TOP_BOT);
/*     */   }
/*     */   
/*     */   protected Color getColor(boolean isActive) {
/* 165 */     return Colors.getColorTopStats(isActive, getIsHovered());
/*     */   }
/*     */   
/*     */   protected Color getColor2(boolean isActive) {
/* 169 */     return getColor(isActive);
/*     */   }
/*     */   
/*     */   public int getImageID() {
/* 173 */     return this.imageID;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getTextToDraw() {
/* 181 */     return this.sText;
/*     */   }
/*     */ 
/*     */   
/*     */   public final String getText() {
/* 186 */     return this.sText;
/*     */   }
/*     */   
/* 189 */   public TextTop(int imageID, String sText, String sText2, int iPosX, int iPosY) { this.WIDTH_LAST_TURN_UPDATE = 0; this.typeOfElement = MenuElement_Type.TEXT; this.imageID = imageID; setPosX(iPosX); setPosY(iPosY); setHeight(InGame.topStatsHeight - CFG.PADDING * 2); setText(sText); setText2(sText2);
/*     */     this.iTextPosX = EXTRA_WIDTH_BOX_PADDING + ImageManager.getImage(imageID).getWidth() + CFG.PADDING * 2;
/*     */     this.fontID = CFG.FONT_REGULAR;
/*     */     this.fontID2 = CFG.FONT_REGULAR_SMALL;
/* 193 */     this.textPosY = (getHeight() - this.iTextHeight + this.iTextHeight2 + CFG.PADDING) / 2; } public void setText(String sText) { this.sText = sText;
/*     */     
/*     */     try {
/* 196 */       Renderer.glyphLayout.setText(Renderer.fontMain.get(this.fontID), sText);
/*     */       
/* 198 */       this.iTextWidth = (int)Renderer.glyphLayout.width;
/* 199 */       this.iTextHeight = (int)Renderer.glyphLayout.height;
/*     */       
/* 201 */       if (getWidth() < this.iTextWidth + extraWidth()) {
/* 202 */         setWidth(this.iTextWidth + extraWidth());
/*     */       }
/*     */       
/* 205 */       if (Game_Calendar.TURN_ID > this.WIDTH_LAST_TURN_UPDATE + 365) {
/* 206 */         setWidth(Math.max(this.iTextWidth, this.iTextWidth2) + extraWidth());
/* 207 */         this.WIDTH_LAST_TURN_UPDATE = Game_Calendar.TURN_ID;
/*     */       } 
/* 209 */     } catch (Exception ex) {
/* 210 */       CFG.exceptionStack(ex);
/*     */     }  }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setText2(String sText2) {
/* 216 */     this.sText2 = sText2;
/*     */     
/*     */     try {
/* 219 */       Renderer.glyphLayout.setText(Renderer.fontMain.get(this.fontID2), sText2);
/*     */       
/* 221 */       this.iTextWidth2 = (int)Renderer.glyphLayout.width;
/* 222 */       this.iTextHeight2 = (int)Renderer.glyphLayout.height;
/*     */       
/* 224 */       if (getWidth() < this.iTextWidth2 + extraWidth()) {
/* 225 */         setWidth(this.iTextWidth2 + extraWidth());
/*     */       }
/* 227 */     } catch (Exception ex) {
/* 228 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */   
/*     */   public final void setWidthOfButton() {
/* 233 */     setWidth(extraWidth());
/*     */   }
/*     */   
/*     */   public final int extraWidth() {
/* 237 */     return ImageManager.getImage(this.imageID).getWidth() + CFG.PADDING * 2 + EXTRA_WIDTH_BOX_PADDING * 2;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getTextWidth() {
/* 242 */     return this.iTextWidth;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getTextHeight() {
/* 247 */     return this.iTextHeight;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setIsHovered(boolean isHovered) {
/* 252 */     super.setIsHovered(isHovered);
/*     */     
/* 254 */     lTimeAnimation = CFG.currentTimeMillis;
/* 255 */     animationState = 0;
/*     */   }
/*     */   
/*     */   public boolean getIsActiveButton() {
/* 259 */     return false;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\textStatic\TextTop.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */