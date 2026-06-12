/*     */ package aoc.kingdoms.lukasz.menu_element;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.league.LeagueAssets;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu.Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class Toast
/*     */   implements Hover
/*     */ {
/*     */   public static final float TEXT_SCALE = 0.75F;
/*     */   private List<MenuElement_HoverElement> lElements;
/*  28 */   private int iElementsSize = 0;
/*     */   
/*     */   public static final int TIME_INVIEW_VERY_SHORT = 1000;
/*     */   
/*     */   public static final int TIME_INVIEW_SHORT = 1750;
/*     */   
/*     */   public static final int TIME_INVIEW_STANDARD = 2500;
/*     */   
/*     */   public static final int TIME_INVIEW_LONG = 3500;
/*     */   
/*     */   public static final int TIME_INVIEW_VERY_LONG = 6000;
/*     */   
/*     */   public static final int TIME_INVIEW_VERY_VERY_LONG = 10000;
/*     */   
/*     */   private static final float TIME_START_OPACITY_PERCENTAGE = 0.4F;
/*     */   public boolean inView = false;
/*  44 */   private int iTimeInView = 2500;
/*  45 */   private long lTime = 0L;
/*     */   
/*  47 */   private float fAlpha = 1.0F;
/*     */ 
/*     */ 
/*     */   
/*  51 */   public int iPosX = -1;
/*  52 */   public int iPosY = -1;
/*     */   
/*  54 */   public int iFontID = 0;
/*     */   
/*  56 */   public int iHeight = 0;
/*  57 */   public int iWidth = 0;
/*  58 */   public int iMaxWidth = 0;
/*     */   
/*  60 */   private int iWidthOver = 0;
/*  61 */   private int iScrollPosX = 0;
/*     */   
/*     */   private boolean backAnimation = true;
/*     */ 
/*     */   
/*     */   public Toast(String paramString) {
/*  67 */     init(initText(paramString), 2500, 0);
/*     */   }
/*     */   
/*     */   public Toast(String paramString, int paramInt) {
/*  71 */     init(initText(paramString), 2500, paramInt);
/*     */   }
/*     */   
/*     */   public Toast(String paramString, Color paramColor) {
/*  75 */     init(initText(paramString, paramColor), 2500, this.iFontID);
/*     */   }
/*     */   
/*     */   public Toast(String paramString, int paramInt1, int paramInt2) {
/*  79 */     init(initText(paramString), paramInt2, paramInt1);
/*     */   }
/*     */   
/*     */   public Toast(String paramString, int paramInt1, int paramInt2, Color paramColor) {
/*  83 */     init(initText(paramString, paramColor), paramInt2, paramInt1);
/*     */   }
/*     */   
/*     */   public Toast(String paramString, int paramInt1, int paramInt2, Color paramColor, int paramInt3, int paramInt4) {
/*  87 */     this.iPosX = paramInt3;
/*  88 */     this.iPosY = paramInt4;
/*  89 */     init(initText(paramString, paramColor), paramInt2, paramInt1);
/*     */   }
/*     */   
/*     */   public Toast(String paramString, int paramInt, boolean paramBoolean) {
/*  93 */     init(initText(paramString), 2500, paramInt);
/*  94 */     this.inView = paramBoolean;
/*     */   }
/*     */   
/*     */   public Toast(List<MenuElement_HoverElement> paramList) {
/*  98 */     init(paramList, 2500, 0);
/*     */   }
/*     */   
/*     */   public Toast(List<MenuElement_HoverElement> paramList, int paramInt) {
/* 102 */     init(paramList, 2500, paramInt);
/*     */   }
/*     */   
/*     */   public Toast(List<MenuElement_HoverElement> paramList, int paramInt1, int paramInt2) {
/* 106 */     init(paramList, paramInt2, paramInt1);
/*     */   }
/*     */   
/*     */   public Toast(List<MenuElement_HoverElement> paramList, int paramInt1, int paramInt2, int paramInt3, int paramInt4) {
/* 110 */     this.iPosX = paramInt3;
/* 111 */     this.iPosY = paramInt4;
/* 112 */     init(paramList, paramInt2, paramInt1);
/*     */   }
/*     */   
/*     */   private final List<MenuElement_HoverElement> initText(String paramString) {
/* 116 */     ArrayList<MenuElement_HoverElement> arrayList = new ArrayList();
/* 117 */     ArrayList<MenuElement_HoverElement_Type_Text> arrayList1 = new ArrayList();
/*     */     
/* 119 */     arrayList1.add(new MenuElement_HoverElement_Type_Text(paramString));
/* 120 */     arrayList.add(new MenuElement_HoverElement(arrayList1));
/* 121 */     arrayList1.clear();
/*     */     
/* 123 */     return arrayList;
/*     */   }
/*     */   
/*     */   private final List<MenuElement_HoverElement> initText(String paramString, Color paramColor) {
/* 127 */     ArrayList<MenuElement_HoverElement> arrayList = new ArrayList();
/* 128 */     ArrayList<MenuElement_HoverElement_Type_Text> arrayList1 = new ArrayList();
/*     */     
/* 130 */     arrayList1.add(new MenuElement_HoverElement_Type_Text(paramString, paramColor));
/* 131 */     arrayList.add(new MenuElement_HoverElement(arrayList1));
/* 132 */     arrayList1.clear();
/*     */     
/* 134 */     return arrayList;
/*     */   }
/*     */   
/*     */   private final void init(List<MenuElement_HoverElement> paramList, int paramInt1, int paramInt2) {
/* 138 */     this.lElements = paramList;
/* 139 */     this.iElementsSize = this.lElements.size();
/* 140 */     this.iWidth = 0;
/* 141 */     this.iFontID = paramInt2;
/*     */     
/*     */     byte b;
/* 144 */     for (b = 0; b < this.iElementsSize; b = (byte)(b + 1)) {
/* 145 */       if (((MenuElement_HoverElement)this.lElements.get(b)).getWidth() > CFG.GAME_WIDTH - CFG.PADDING * 2 && ((MenuElement_HoverElement)this.lElements
/* 146 */         .get(b)).getWidth() - CFG.GAME_WIDTH - CFG.PADDING * 2 > this.iWidthOver) {
/* 147 */         this.iWidthOver = ((MenuElement_HoverElement)this.lElements.get(b)).getWidth() - CFG.GAME_WIDTH - CFG.PADDING * 2;
/*     */       }
/*     */     } 
/*     */     
/* 151 */     if (this.iWidthOver > 0) {
/* 152 */       this.iScrollPosX = this.iWidthOver + CFG.PADDING * 10;
/* 153 */       this.lTime = CFG.currentTimeMillis;
/*     */     } 
/*     */     
/* 156 */     for (b = 0; b < this.iElementsSize; b = (byte)(b + 1)) {
/* 157 */       if (((MenuElement_HoverElement)this.lElements.get(b)).getWidth() > this.iWidth) {
/* 158 */         this.iWidth = ((MenuElement_HoverElement)this.lElements.get(b)).getWidth();
/* 159 */         this.iMaxWidth = ((MenuElement_HoverElement)this.lElements.get(b)).getWidth();
/*     */       } 
/*     */     } 
/*     */     
/* 163 */     this.iWidth += CFG.PADDING * 6;
/* 164 */     this.iHeight = CFG.TEXT_HEIGHT * this.iElementsSize + CFG.PADDING * (this.iElementsSize - 1) + CFG.PADDING * 4;
/*     */     
/* 166 */     this.inView = true;
/* 167 */     this.fAlpha = 1.0F;
/* 168 */     this.lTime = CFG.currentTimeMillis;
/*     */     
/* 170 */     this.iTimeInView = paramInt1;
/* 171 */     if (LeagueAssets.isLeagueToast(this.iFontID)) {
/*     */       try {
/* 173 */         int i = 0;
/* 174 */         for (b = 0; b < this.iElementsSize; b = (byte)(b + 1)) {
/* 175 */           i += ((MenuElement_HoverElement)this.lElements.get(b)).getHeight();
/* 176 */           if (b + 1 < this.iElementsSize) {
/* 177 */             i += CFG.PADDING;
/*     */           }
/*     */         } 
/* 180 */         int j = LeagueAssets.getCallNotificationImage();
/* 181 */         this.iWidth = Math.max(this.iWidth + CFG.PADDING * 10, ImageManager.getImage(j).getWidth() * 3);
/* 182 */         this.iHeight = Math.max(i + CFG.PADDING * 4, ImageManager.getImage(j).getHeight() * 2);
/* 183 */       } catch (Exception exception) {}
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void draw(SpriteBatch paramSpriteBatch, int paramInt1, int paramInt2) {
/* 191 */     draw_Hover(paramSpriteBatch, paramInt1, paramInt2);
/*     */   }
/*     */ 
/*     */   
/*     */   public final void drawAlwaysOver(SpriteBatch paramSpriteBatch, int paramInt1, int paramInt2) {
/* 196 */     draw_Hover(paramSpriteBatch, paramInt1, paramInt2);
/*     */   }
/*     */ 
/*     */   
/*     */   public final void drawAlwaysOver_Mobile(SpriteBatch paramSpriteBatch, int paramInt1, int paramInt2) {
/* 201 */     draw_Hover(paramSpriteBatch, paramInt1, paramInt2);
/*     */   }
/*     */ 
/*     */   
/*     */   public final void drawAlwaysBelow(SpriteBatch paramSpriteBatch, int paramInt1, int paramInt2) {
/* 206 */     draw_Hover(paramSpriteBatch, paramInt1, paramInt2);
/*     */   }
/*     */   
/*     */   protected final int getScrollPosX() {
/* 210 */     if (this.iWidthOver > 0) {
/* 211 */       if (this.backAnimation) {
/* 212 */         if (this.lTime + 1500L < CFG.currentTimeMillis && this.iScrollPosX-- < -CFG.PADDING)
/*     */         {
/* 214 */           this.backAnimation = !this.backAnimation;
/* 215 */           this.lTime = CFG.currentTimeMillis;
/*     */         
/*     */         }
/*     */       
/*     */       }
/* 220 */       else if (this.lTime + 1000L < CFG.currentTimeMillis && this.iScrollPosX++ > this.iWidthOver + CFG.PADDING * 10) {
/*     */         
/* 222 */         this.backAnimation = !this.backAnimation;
/* 223 */         this.lTime = CFG.currentTimeMillis;
/*     */       } 
/*     */ 
/*     */ 
/*     */       
/* 228 */       return this.iScrollPosX;
/*     */     } 
/*     */     
/* 231 */     return 0;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void drawProvinceInfo(SpriteBatch paramSpriteBatch, int paramInt1, int paramInt2) {}
/*     */ 
/*     */ 
/*     */   
/*     */   public final void draw_Hover(SpriteBatch paramSpriteBatch, int paramInt1, int paramInt2) {
/* 241 */     int i = getScrollPosX();
/*     */     
/* 243 */     if (this.iPosX != -1) {
/* 244 */       paramInt1 = this.iPosX;
/* 245 */       paramInt2 = this.iPosY;
/*     */       
/* 247 */       if (this.iPosX + this.iWidth > CFG.GAME_WIDTH) {
/* 248 */         this.iPosX = CFG.GAME_WIDTH - this.iWidth - CFG.PADDING * 2;
/*     */       }
/*     */     }
/*     */     else {
/*     */       
/* 253 */       paramInt1 = CFG.GAME_WIDTH / 2 - this.iWidth / 2;
/* 254 */       paramInt2 = CFG.GAME_HEIGHT - CFG.PADDING * 2 - this.iHeight - paramInt2;
/*     */     } 
/*     */     
/* 257 */     if (this.lTime + this.iTimeInView < CFG.currentTimeMillis) {
/* 258 */       this.inView = false;
/*     */     }
/* 260 */     else if (this.lTime + (int)(this.iTimeInView * 0.4F) < CFG.currentTimeMillis) {
/* 261 */       this.fAlpha = Renderer.getColorStep(255, 0, (int)(CFG.currentTimeMillis - this.lTime - (int)(this.iTimeInView * 0.4F)), this.iTimeInView - (int)(this.iTimeInView * 0.4F));
/*     */       
/* 263 */       if (this.fAlpha < 0.0F) {
/* 264 */         this.fAlpha = 0.0F;
/*     */       }
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 271 */     paramSpriteBatch.setColor(new Color(1.0F, 1.0F, 1.0F, this.fAlpha));
/* 272 */     if (LeagueAssets.isLeagueToast(this.iFontID)) {
/*     */       try {
/* 274 */         ImageManager.getImage(LeagueAssets.getCallNotificationImage()).draw(paramSpriteBatch, paramInt1 + i, paramInt2, this.iWidth, this.iHeight);
/* 275 */       } catch (Exception exception) {
/* 276 */         Renderer.drawBox(paramSpriteBatch, Images.buttonGame, paramInt1 + i, paramInt2, this.iWidth, this.iHeight, this.fAlpha);
/*     */       } 
/*     */     } else {
/* 279 */       Renderer.drawBox(paramSpriteBatch, Images.buttonGame, paramInt1 + i, paramInt2, this.iWidth, this.iHeight, this.fAlpha);
/* 280 */       paramSpriteBatch.setColor(new Color(Colors.COLOR_GRADIENT.r, Colors.COLOR_GRADIENT.g, Colors.COLOR_GRADIENT.b, 0.75F * this.fAlpha));
/* 281 */       Images.gradientXY.draw(paramSpriteBatch, paramInt1 + i, paramInt2 + 2, this.iWidth, CFG.PADDING, false, true);
/* 282 */       Images.gradientXY.draw(paramSpriteBatch, paramInt1 + i, paramInt2 + this.iHeight - 2 - CFG.PADDING, this.iWidth, CFG.PADDING);
/*     */     } 
/*     */ 
/*     */     
/* 286 */     paramSpriteBatch.setColor(new Color(1.0F, 1.0F, 1.0F, this.fAlpha));
/* 287 */     int j = paramInt2 + CFG.PADDING - CFG.PADDING / 2;
/* 288 */     if (LeagueAssets.isLeagueToast(this.iFontID)) {
/* 289 */       int m = 0; byte b1;
/* 290 */       for (b1 = 0; b1 < this.iElementsSize; b1 = (byte)(b1 + 1)) {
/* 291 */         m += ((MenuElement_HoverElement)this.lElements.get(b1)).getHeight();
/* 292 */         if (b1 + 1 < this.iElementsSize) {
/* 293 */           m += CFG.PADDING;
/*     */         }
/*     */       } 
/* 296 */       j = paramInt2 + this.iHeight / 2 - m / 2;
/*     */     } 
/* 298 */     int k = j; byte b;
/* 299 */     for (b = 0; b < this.iElementsSize; b = (byte)(b + 1)) {
/* 300 */       if (LeagueAssets.isLeagueToast(this.iFontID)) {
/* 301 */         ((MenuElement_HoverElement)this.lElements.get(b)).draw(paramSpriteBatch, paramInt1 + i + this.iWidth / 20, k, this.fAlpha, this.iMaxWidth);
/* 302 */         k += ((MenuElement_HoverElement)this.lElements.get(b)).getHeight() + CFG.PADDING;
/*     */       } else {
/* 304 */         ((MenuElement_HoverElement)this.lElements.get(b)).draw(paramSpriteBatch, paramInt1 + i + CFG.PADDING * 3, j + CFG.TEXT_HEIGHT * b + CFG.PADDING * b, this.fAlpha, this.iMaxWidth);
/*     */       } 
/*     */     } 
/* 307 */     paramSpriteBatch.setColor(Color.WHITE);
/*     */   }
/*     */ 
/*     */   
/*     */   public final void draw_HoverWithoutAnimation(SpriteBatch paramSpriteBatch, int paramInt1, int paramInt2) {
/* 312 */     int i = getScrollPosX();
/*     */     
/* 314 */     if (this.lTime + this.iTimeInView < CFG.currentTimeMillis) {
/* 315 */       this.inView = false;
/*     */     }
/* 317 */     else if (this.lTime + (int)(this.iTimeInView * 0.4F) < CFG.currentTimeMillis) {
/* 318 */       this.fAlpha = Renderer.getColorStep(255, 0, (int)(CFG.currentTimeMillis - this.lTime - (int)(this.iTimeInView * 0.4F)), this.iTimeInView - (int)(this.iTimeInView * 0.4F));
/*     */       
/* 320 */       if (this.fAlpha < 0.0F) {
/* 321 */         this.fAlpha = 0.0F;
/*     */       }
/*     */     } 
/*     */     
/* 325 */     if (paramInt2 + this.iHeight > CFG.GAME_HEIGHT - CFG.PADDING * 2) {
/* 326 */       paramInt2 = CFG.GAME_HEIGHT - CFG.PADDING * 2 - this.iHeight;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 332 */     paramSpriteBatch.setColor(new Color(1.0F, 1.0F, 1.0F, this.fAlpha));
/* 333 */     Renderer.drawBox(paramSpriteBatch, Images.buttonGame, paramInt1 + i, paramInt2, this.iWidth, this.iHeight, this.fAlpha);
/* 334 */     paramSpriteBatch.setColor(new Color(Colors.COLOR_GRADIENT.r, Colors.COLOR_GRADIENT.g, Colors.COLOR_GRADIENT.b, 0.75F * this.fAlpha));
/* 335 */     Images.gradientXY.draw(paramSpriteBatch, paramInt1 + i, paramInt2 + 2, this.iWidth, CFG.PADDING, false, true);
/* 336 */     Images.gradientXY.draw(paramSpriteBatch, paramInt1 + i, paramInt2 + this.iHeight - 2 - CFG.PADDING, this.iWidth, CFG.PADDING);
/*     */     
/* 338 */     paramSpriteBatch.setColor(new Color(1.0F, 1.0F, 1.0F, 1.0F));
/* 339 */     Renderer.setFontScale(0.9F); byte b;
/* 340 */     for (b = 0; b < this.iElementsSize; b = (byte)(b + 1)) {
/* 341 */       ((MenuElement_HoverElement)this.lElements.get(b)).draw(paramSpriteBatch, paramInt1 + i + CFG.PADDING * 3, paramInt2 + CFG.PADDING + CFG.TEXT_HEIGHT * b + CFG.PADDING * b, this.fAlpha, this.iMaxWidth);
/*     */     }
/* 343 */     Renderer.resetFontScale();
/* 344 */     paramSpriteBatch.setColor(Color.WHITE);
/*     */   }
/*     */   
/*     */   public final void setInView(boolean paramBoolean) {
/* 348 */     this.inView = paramBoolean;
/*     */   }
/*     */   
/*     */   public final void setInView(String paramString) {
/* 352 */     setInView(paramString, 0);
/*     */   }
/*     */   
/*     */   public final void setInView(String paramString, int paramInt) {
/* 356 */     ArrayList<MenuElement_HoverElement> arrayList = new ArrayList();
/* 357 */     ArrayList<MenuElement_HoverElement_Type_Text> arrayList1 = new ArrayList();
/*     */     
/* 359 */     arrayList1.add(new MenuElement_HoverElement_Type_Text(paramString));
/* 360 */     arrayList.add(new MenuElement_HoverElement(arrayList1));
/* 361 */     arrayList1.clear();
/*     */     
/* 363 */     init(arrayList, 2500, paramInt);
/* 364 */     setInView(true);
/*     */   }
/*     */ }


/* Location:              C:\Users\User\Desktop\privateleague\test74_multiplayer_ready_meeting_gold_20260612.jar!\aoc\kingdoms\lukasz\menu_element\Toast.class
 * Java compiler version: 23 (67.0)
 * JD-Core Version:       1.1.3
 */