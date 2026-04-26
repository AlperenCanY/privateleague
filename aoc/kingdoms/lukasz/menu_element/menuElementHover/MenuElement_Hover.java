/*     */ package aoc.kingdoms.lukasz.menu_element.menuElementHover;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.menu.Hover;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class MenuElement_Hover
/*     */   implements Hover
/*     */ {
/*     */   public static final float TEXT_SCALE = 0.9F;
/*     */   private List<MenuElement_HoverElement> lElements;
/*  21 */   private int iElementsSize = 0;
/*     */ 
/*     */ 
/*     */   
/*  25 */   public static int DRAW_EXTRA_TIME = 2500;
/*  26 */   public static long lTimeDrawExtra = 0L;
/*     */   
/*     */   public boolean haveDrawExtraElement = false;
/*     */   
/*     */   public long INIT_TIME;
/*     */   
/*     */   public static long ANIMATION_TIME;
/*     */   
/*     */   public static float ANIMATION_ALPHA;
/*     */   
/*     */   public static float ANIMATION_PADDING;
/*  37 */   public static int ANIMATION_INTERVAL = 2450;
/*     */   
/*  39 */   public int iFontID = 0;
/*     */   
/*     */   public static final void resetAnimation() {
/*  42 */     ANIMATION_TIME = CFG.currentTimeMillis;
/*  43 */     ANIMATION_ALPHA = 0.0225F;
/*  44 */     ANIMATION_PADDING = CFG.PADDING;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*  49 */   public int iHeight = 0;
/*  50 */   public int iHeight2 = 0;
/*  51 */   public int iHeightDrawExtra = 0;
/*  52 */   private int iWidth = 0;
/*  53 */   private int iMaxWidth = 0;
/*     */   
/*  55 */   private int iWidthOver = 0;
/*  56 */   private int iScrollPosX = 0;
/*     */   private boolean backAnimation = true;
/*  58 */   private long lTime = 0L;
/*     */ 
/*     */ 
/*     */   
/*     */   public MenuElement_Hover(List<MenuElement_HoverElement> nElements) {
/*  63 */     init(nElements, 0, false);
/*     */   }
/*     */   
/*     */   public MenuElement_Hover(List<MenuElement_HoverElement> nElements, boolean titleBGLast) {
/*  67 */     init(nElements, 0, titleBGLast);
/*     */   }
/*     */   
/*     */   public MenuElement_Hover(List<MenuElement_HoverElement> nElements, int iFontID) {
/*  71 */     init(nElements, iFontID, false);
/*     */   }
/*     */   
/*     */   private final void init(List<MenuElement_HoverElement> nElements, int iFontID, boolean titleBGLast) {
/*  75 */     this.lElements = nElements;
/*  76 */     this.iElementsSize = this.lElements.size();
/*  77 */     this.iWidth = 0;
/*  78 */     this.iFontID = iFontID;
/*     */     
/*     */     int i;
/*  81 */     for (i = 0; i < this.iElementsSize; i++) {
/*  82 */       if (((MenuElement_HoverElement)this.lElements.get(i)).getWidth() > CFG.GAME_WIDTH - CFG.PADDING * 2 && (
/*  83 */         (MenuElement_HoverElement)this.lElements.get(i)).getWidth() - CFG.GAME_WIDTH - CFG.PADDING * 2 > this.iWidthOver) {
/*  84 */         this.iWidthOver = ((MenuElement_HoverElement)this.lElements.get(i)).getWidth() - CFG.GAME_WIDTH - CFG.PADDING * 2;
/*     */       }
/*     */ 
/*     */       
/*  88 */       if (!((MenuElement_HoverElement)this.lElements.get(i)).drawElement) {
/*  89 */         this.haveDrawExtraElement = true;
/*     */       }
/*     */     } 
/*  92 */     if (this.iWidthOver > 0) {
/*  93 */       this.iScrollPosX = this.iWidthOver + CFG.PADDING * 10;
/*  94 */       this.lTime = CFG.currentTimeMillis;
/*     */     } 
/*     */     
/*  97 */     for (i = 0; i < this.iElementsSize; i++) {
/*  98 */       if (((MenuElement_HoverElement)this.lElements.get(i)).getWidth() > this.iWidth) {
/*  99 */         this.iWidth = ((MenuElement_HoverElement)this.lElements.get(i)).getWidth();
/* 100 */         this.iMaxWidth = ((MenuElement_HoverElement)this.lElements.get(i)).getWidth();
/*     */       } 
/*     */     } 
/*     */     
/* 104 */     this.iWidth += getDrawExtraXPos() * 2;
/* 105 */     this.iHeight2 = 0;
/* 106 */     this.iHeightDrawExtra = CFG.PADDING * (this.iElementsSize - 1) + CFG.PADDING * 6;
/* 107 */     int numElements = 0;
/*     */     
/* 109 */     for (int j = 0; j < this.iElementsSize; j++) {
/* 110 */       this.iHeightDrawExtra += ((MenuElement_HoverElement)this.lElements.get(j)).getHeight();
/*     */       
/* 112 */       if (((MenuElement_HoverElement)this.lElements.get(j)).drawElement) {
/* 113 */         this.iHeight2 += ((MenuElement_HoverElement)this.lElements.get(j)).getHeight();
/* 114 */         numElements++;
/*     */       } 
/*     */     } 
/*     */     
/* 118 */     if (titleBGLast) {
/* 119 */       this.iHeight2 -= CFG.PADDING * 2;
/* 120 */       this.iHeightDrawExtra -= CFG.PADDING * 2;
/*     */     } 
/*     */     
/* 123 */     this.iHeight2 += CFG.PADDING * numElements + CFG.PADDING * 5;
/*     */     
/* 125 */     this.iHeight = this.iHeight2;
/*     */     
/* 127 */     lTimeDrawExtra = CFG.currentTimeMillis;
/* 128 */     this.INIT_TIME = CFG.currentTimeMillis;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void updateHeight() {
/* 134 */     this.iHeight = (CFG.currentTimeMillis - lTimeDrawExtra >= DRAW_EXTRA_TIME) ? this.iHeightDrawExtra : this.iHeight2;
/*     */   }
/*     */   
/*     */   public boolean initHide() {
/* 138 */     return (this.INIT_TIME + GameValues.notifications.HOVER_HIDE_TIME > CFG.currentTimeMillis);
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int nPosX, int nPosY) {
/* 143 */     if (initHide() && Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_DEFAULT) {
/*     */       return;
/*     */     }
/*     */     
/* 147 */     updateHeight();
/*     */     
/* 149 */     nPosX = Math.max(getMinPosX(), nPosX);
/*     */     
/* 151 */     nPosX = (int)(nPosX + ANIMATION_PADDING);
/* 152 */     if (nPosX + this.iWidth > CFG.GAME_WIDTH - CFG.PADDING) {
/* 153 */       nPosX = CFG.GAME_WIDTH - this.iWidth - CFG.PADDING;
/*     */     }
/* 155 */     if (nPosY < 0) {
/* 156 */       nPosY = CFG.PADDING;
/*     */     }
/* 158 */     else if (nPosY + this.iHeight > CFG.GAME_HEIGHT) {
/* 159 */       nPosY = CFG.GAME_HEIGHT - this.iHeight - CFG.PADDING;
/*     */     } 
/*     */     
/* 162 */     draw_Hover(oSB, nPosX, nPosY);
/*     */   }
/*     */ 
/*     */   
/*     */   public final void drawAlwaysOver(SpriteBatch oSB, int nPosX, int nPosY) {
/* 167 */     if (initHide()) {
/*     */       return;
/*     */     }
/*     */     
/* 171 */     updateHeight();
/*     */     
/* 173 */     nPosX = (int)(nPosX + ANIMATION_PADDING);
/* 174 */     nPosX += CFG.PADDING;
/* 175 */     nPosY = nPosY - this.iHeight - CFG.PADDING;
/*     */     
/* 177 */     if (nPosX + this.iWidth > CFG.GAME_WIDTH - CFG.PADDING) {
/* 178 */       nPosX = CFG.GAME_WIDTH - this.iWidth - CFG.PADDING;
/*     */     }
/*     */     
/* 181 */     if (nPosY < 0) {
/* 182 */       nPosY = CFG.PADDING;
/*     */     }
/* 184 */     else if (nPosY + this.iHeight > CFG.GAME_HEIGHT) {
/* 185 */       nPosY = CFG.GAME_HEIGHT - this.iHeight - CFG.PADDING;
/*     */     } 
/*     */     
/* 188 */     draw_Hover(oSB, nPosX, nPosY);
/*     */   }
/*     */ 
/*     */   
/*     */   public final void drawAlwaysOver_Mobile(SpriteBatch oSB, int nPosX, int nPosY) {
/* 193 */     updateHeight();
/*     */     
/* 195 */     nPosX = (int)(nPosX + ANIMATION_PADDING);
/* 196 */     nPosX -= this.iWidth / 4;
/* 197 */     nPosY = nPosY - this.iHeight - CFG.PADDING * 4;
/*     */     
/* 199 */     if (nPosX < CFG.PADDING) {
/* 200 */       nPosX = CFG.PADDING;
/*     */     }
/*     */     
/* 203 */     if (nPosX + this.iWidth > CFG.GAME_WIDTH - CFG.PADDING) {
/* 204 */       nPosX = CFG.GAME_WIDTH - this.iWidth - CFG.PADDING;
/*     */     }
/*     */     
/* 207 */     if (nPosY < 0) {
/* 208 */       nPosY = CFG.PADDING;
/*     */     }
/* 210 */     else if (nPosY + this.iHeight > CFG.GAME_HEIGHT) {
/* 211 */       nPosY = CFG.GAME_HEIGHT - this.iHeight - CFG.PADDING;
/*     */     } 
/*     */     
/* 214 */     draw_Hover(oSB, nPosX, nPosY);
/*     */   }
/*     */ 
/*     */   
/*     */   public final void drawAlwaysBelow(SpriteBatch oSB, int nPosX, int nPosY) {
/* 219 */     updateHeight();
/*     */     
/* 221 */     nPosX = (int)(nPosX + ANIMATION_PADDING);
/* 222 */     nPosX += CFG.PADDING;
/* 223 */     nPosY += CFG.PADDING;
/*     */     
/* 225 */     if (nPosX + this.iWidth > CFG.GAME_WIDTH - CFG.PADDING) {
/* 226 */       nPosX = CFG.GAME_WIDTH - this.iWidth - CFG.PADDING;
/*     */     }
/*     */     
/* 229 */     if (nPosY < 0) {
/* 230 */       nPosY = CFG.PADDING;
/*     */     }
/* 232 */     else if (nPosY + this.iHeight > CFG.GAME_HEIGHT) {
/* 233 */       nPosY = CFG.GAME_HEIGHT - this.iHeight - CFG.PADDING;
/*     */     } 
/*     */     
/* 236 */     draw_Hover(oSB, nPosX, nPosY);
/*     */   }
/*     */   
/*     */   protected final int getScrollPosX() {
/* 240 */     if (this.iWidthOver > 0) {
/* 241 */       if (this.backAnimation) {
/* 242 */         if (this.lTime + 1500L < CFG.currentTimeMillis && 
/* 243 */           this.iScrollPosX-- < -CFG.PADDING) {
/* 244 */           this.backAnimation = !this.backAnimation;
/* 245 */           this.lTime = CFG.currentTimeMillis;
/*     */         
/*     */         }
/*     */       
/*     */       }
/* 250 */       else if (this.lTime + 1000L < CFG.currentTimeMillis && 
/* 251 */         this.iScrollPosX++ > this.iWidthOver + CFG.PADDING * 10) {
/* 252 */         this.backAnimation = !this.backAnimation;
/* 253 */         this.lTime = CFG.currentTimeMillis;
/*     */       } 
/*     */ 
/*     */ 
/*     */       
/* 258 */       return this.iScrollPosX;
/*     */     } 
/*     */     
/* 261 */     return 0;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void drawProvinceInfo(SpriteBatch oSB, int nPosX, int nPosY) {
/* 269 */     if (initHide()) {
/*     */       return;
/*     */     }
/*     */     
/* 273 */     nPosX = (int)(nPosX + ANIMATION_PADDING);
/*     */     
/* 275 */     draw_Hover(oSB, nPosX, nPosY);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static final int getDrawExtraXPos() {
/* 281 */     return CFG.PADDING * 3;
/*     */   }
/*     */   
/* 284 */   public static Color colorGradient = new Color(0.078431375F, 0.078431375F, 0.1254902F, 0.45F);
/* 285 */   public static Color colorGradientLoading = new Color(0.13725491F, 0.19607843F, 0.25490198F, 1.0F);
/*     */ 
/*     */   
/*     */   public final void draw_Hover(SpriteBatch oSB, int nPosX, int nPosY) {
/* 289 */     int tempScrollX = getScrollPosX();
/* 290 */     boolean drawExtra = (CFG.currentTimeMillis - lTimeDrawExtra >= DRAW_EXTRA_TIME);
/*     */     
/* 292 */     if (drawExtra) {
/* 293 */       oSB.setColor(new Color(1.0F, 1.0F, 1.0F, 0.975F * ANIMATION_ALPHA));
/* 294 */       Renderer.drawBoxHover(oSB, nPosX + tempScrollX, nPosY, this.iWidth, this.iHeightDrawExtra, ANIMATION_ALPHA);
/*     */       
/* 296 */       oSB.setColor(new Color(colorGradient.r, colorGradient.g, colorGradient.b, colorGradient.a * ANIMATION_ALPHA));
/* 297 */       Images.gradientXY.draw(oSB, nPosX + tempScrollX, nPosY + this.iHeightDrawExtra / 2, this.iWidth, this.iHeightDrawExtra - this.iHeightDrawExtra / 2 - 2, false, false);
/*     */       
/* 299 */       if (this.haveDrawExtraElement) {
/* 300 */         oSB.setColor(new Color(colorGradientLoading.r, colorGradientLoading.g, colorGradientLoading.b, colorGradientLoading.a * ANIMATION_ALPHA));
/* 301 */         ImageManager.getImage(Images.gradientVertical).draw(oSB, nPosX + tempScrollX, nPosY + this.iHeightDrawExtra - CFG.PADDING, (int)(this.iWidth * Math.min((float)(CFG.currentTimeMillis - lTimeDrawExtra) / DRAW_EXTRA_TIME, 1.0F)), CFG.PADDING, false, true);
/* 302 */         Images.gradientXY.draw(oSB, nPosX + tempScrollX, nPosY + this.iHeightDrawExtra - CFG.PADDING * 2, (int)(this.iWidth * Math.min((float)(CFG.currentTimeMillis - lTimeDrawExtra) / DRAW_EXTRA_TIME, 1.0F)), CFG.PADDING * 2, false, false);
/* 303 */         oSB.setColor(new Color(1.0F, 1.0F, 1.0F, 0.1F * ANIMATION_ALPHA));
/* 304 */         Images.gradientFull.draw(oSB, nPosX + tempScrollX, nPosY + this.iHeightDrawExtra - 1, (int)(this.iWidth * Math.min((float)(CFG.currentTimeMillis - lTimeDrawExtra) / DRAW_EXTRA_TIME, 1.0F)), 1, false, false);
/*     */       } 
/* 306 */       oSB.setColor(Color.WHITE);
/*     */     } else {
/*     */       
/* 309 */       oSB.setColor(new Color(1.0F, 1.0F, 1.0F, 0.975F * ANIMATION_ALPHA));
/* 310 */       Renderer.drawBoxHover(oSB, nPosX + tempScrollX, nPosY, this.iWidth, this.iHeight, ANIMATION_ALPHA);
/*     */       
/* 312 */       oSB.setColor(new Color(colorGradient.r, colorGradient.g, colorGradient.b, colorGradient.a * ANIMATION_ALPHA));
/* 313 */       Images.gradientXY.draw(oSB, nPosX + tempScrollX, nPosY + this.iHeight / 2, this.iWidth, this.iHeight - this.iHeight / 2 - 2, false, false);
/*     */       
/* 315 */       if (this.haveDrawExtraElement) {
/* 316 */         oSB.setColor(new Color(colorGradientLoading.r, colorGradientLoading.g, colorGradientLoading.b, colorGradientLoading.a * ANIMATION_ALPHA));
/* 317 */         ImageManager.getImage(Images.gradientVertical).draw(oSB, nPosX + tempScrollX, nPosY + this.iHeight - CFG.PADDING, (int)(this.iWidth * Math.min((float)(CFG.currentTimeMillis - lTimeDrawExtra) / DRAW_EXTRA_TIME, 1.0F)), CFG.PADDING, false, true);
/* 318 */         Images.gradientXY.draw(oSB, nPosX + tempScrollX, nPosY + this.iHeight - CFG.PADDING * 2, (int)(this.iWidth * Math.min((float)(CFG.currentTimeMillis - lTimeDrawExtra) / DRAW_EXTRA_TIME, 1.0F)), CFG.PADDING * 2, false, false);
/* 319 */         oSB.setColor(new Color(1.0F, 1.0F, 1.0F, 0.1F * ANIMATION_ALPHA));
/* 320 */         Images.gradientFull.draw(oSB, nPosX + tempScrollX, nPosY + this.iHeight - 1, (int)(this.iWidth * Math.min((float)(CFG.currentTimeMillis - lTimeDrawExtra) / DRAW_EXTRA_TIME, 1.0F)), 1, false, false);
/*     */       } 
/*     */       
/* 323 */       oSB.setColor(Color.WHITE);
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 330 */     oSB.setColor(new Color(1.0F, 1.0F, 1.0F, ANIMATION_ALPHA));
/* 331 */     draw_HoverWithoutAnimation(oSB, nPosX, nPosY, tempScrollX, ANIMATION_ALPHA, drawExtra);
/* 332 */     oSB.setColor(Color.WHITE);
/*     */   }
/*     */ 
/*     */   
/*     */   public final void draw_HoverWithoutAnimation(SpriteBatch oSB, int nPosX, int nPosY) {
/* 337 */     int tempScrollX = getScrollPosX();
/* 338 */     boolean drawExtra = (CFG.currentTimeMillis - lTimeDrawExtra >= DRAW_EXTRA_TIME);
/*     */     
/* 340 */     if (drawExtra) {
/* 341 */       if (nPosY + this.iHeightDrawExtra > CFG.GAME_HEIGHT - CFG.PADDING * 2) {
/* 342 */         nPosY = CFG.GAME_HEIGHT - CFG.PADDING * 2 - this.iHeightDrawExtra;
/*     */       }
/*     */       
/* 345 */       oSB.setColor(new Color(1.0F, 1.0F, 1.0F, 0.975F));
/* 346 */       Renderer.drawBoxHover(oSB, nPosX + tempScrollX, nPosY, this.iWidth, this.iHeightDrawExtra, 1.0F);
/*     */       
/* 348 */       oSB.setColor(colorGradient);
/* 349 */       Images.gradientXY.draw(oSB, nPosX + tempScrollX, nPosY + this.iHeightDrawExtra / 2, this.iWidth, this.iHeightDrawExtra - this.iHeightDrawExtra / 2 - 2, false, false);
/*     */       
/* 351 */       if (this.haveDrawExtraElement) {
/* 352 */         oSB.setColor(new Color(colorGradientLoading.r, colorGradientLoading.g, colorGradientLoading.b, colorGradientLoading.a));
/* 353 */         ImageManager.getImage(Images.gradientVertical).draw(oSB, nPosX + tempScrollX, nPosY + this.iHeightDrawExtra - CFG.PADDING, (int)(this.iWidth * Math.min((float)(CFG.currentTimeMillis - lTimeDrawExtra) / DRAW_EXTRA_TIME, 1.0F)), CFG.PADDING, false, true);
/* 354 */         Images.gradientXY.draw(oSB, nPosX + tempScrollX, nPosY + this.iHeightDrawExtra - CFG.PADDING * 2, (int)(this.iWidth * Math.min((float)(CFG.currentTimeMillis - lTimeDrawExtra) / DRAW_EXTRA_TIME, 1.0F)), CFG.PADDING * 2, false, false);
/* 355 */         oSB.setColor(new Color(1.0F, 1.0F, 1.0F, 0.1F));
/* 356 */         Images.gradientFull.draw(oSB, nPosX + tempScrollX, nPosY + this.iHeightDrawExtra - 1, (int)(this.iWidth * Math.min((float)(CFG.currentTimeMillis - lTimeDrawExtra) / DRAW_EXTRA_TIME, 1.0F)), 1, false, false);
/*     */       } 
/* 358 */       oSB.setColor(Color.WHITE);
/*     */     } else {
/*     */       
/* 361 */       if (nPosY + this.iHeight > CFG.GAME_HEIGHT - CFG.PADDING * 2) {
/* 362 */         nPosY = CFG.GAME_HEIGHT - CFG.PADDING * 2 - this.iHeight;
/*     */       }
/*     */       
/* 365 */       oSB.setColor(new Color(1.0F, 1.0F, 1.0F, 0.975F));
/* 366 */       Renderer.drawBoxHover(oSB, nPosX + tempScrollX, nPosY, this.iWidth, this.iHeight, 1.0F);
/*     */       
/* 368 */       oSB.setColor(colorGradient);
/* 369 */       Images.gradientXY.draw(oSB, nPosX + tempScrollX, nPosY + this.iHeight / 2, this.iWidth, this.iHeight - this.iHeight / 2 - 2, false, false);
/*     */       
/* 371 */       if (this.haveDrawExtraElement) {
/* 372 */         oSB.setColor(new Color(colorGradientLoading.r, colorGradientLoading.g, colorGradientLoading.b, colorGradientLoading.a));
/* 373 */         ImageManager.getImage(Images.gradientVertical).draw(oSB, nPosX + tempScrollX, nPosY + this.iHeight - CFG.PADDING, (int)(this.iWidth * Math.min((float)(CFG.currentTimeMillis - lTimeDrawExtra) / DRAW_EXTRA_TIME, 1.0F)), CFG.PADDING, false, true);
/* 374 */         Images.gradientXY.draw(oSB, nPosX + tempScrollX, nPosY + this.iHeight - CFG.PADDING * 2, (int)(this.iWidth * Math.min((float)(CFG.currentTimeMillis - lTimeDrawExtra) / DRAW_EXTRA_TIME, 1.0F)), CFG.PADDING * 2, false, false);
/* 375 */         oSB.setColor(new Color(1.0F, 1.0F, 1.0F, 0.1F));
/* 376 */         Images.gradientFull.draw(oSB, nPosX + tempScrollX, nPosY + this.iHeight - 1, (int)(this.iWidth * Math.min((float)(CFG.currentTimeMillis - lTimeDrawExtra) / DRAW_EXTRA_TIME, 1.0F)), 1, false, false);
/*     */       } 
/* 378 */       oSB.setColor(Color.WHITE);
/*     */     } 
/*     */     
/* 381 */     oSB.setColor(new Color(1.0F, 1.0F, 1.0F, 1.0F));
/* 382 */     draw_HoverWithoutAnimation(oSB, nPosX, nPosY, tempScrollX, 1.0F, drawExtra);
/* 383 */     oSB.setColor(Color.WHITE);
/*     */   }
/*     */   
/*     */   public final void draw_HoverWithoutAnimation(SpriteBatch oSB, int nPosX, int nPosY, int tempScrollX, float fAlpha, boolean drawExtra) {
/* 387 */     for (int i = 0, tempPosY = 0; i < this.iElementsSize; i++) {
/* 388 */       if (drawExtra || ((MenuElement_HoverElement)this.lElements.get(i)).drawElement) {
/* 389 */         ((MenuElement_HoverElement)this.lElements.get(i)).draw(oSB, nPosX + tempScrollX + getDrawExtraXPos(), nPosY + CFG.PADDING * 2 + tempPosY, fAlpha, this.iMaxWidth);
/*     */         
/* 391 */         tempPosY += ((MenuElement_HoverElement)this.lElements.get(i)).getHeight() + CFG.PADDING;
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   public int getMinPosX() {
/* 397 */     return 0;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\menuElementHover\MenuElement_Hover.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */