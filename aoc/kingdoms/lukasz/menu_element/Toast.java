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
/* 117 */     ArrayList<aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type> arrayList1 = new ArrayList();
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
/* 128 */     ArrayList<aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type> arrayList1 = new ArrayList();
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
/* 144 */     for (b = 0; b < this.iElementsSize; b++) {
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
/* 156 */     for (b = 0; b < this.iElementsSize; b++) {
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
/*     */         int contentHeight = 0;
/*     */         for (b = 0; b < this.iElementsSize; b++) {
/*     */           contentHeight += ((MenuElement_HoverElement)this.lElements.get(b)).getHeight();
/*     */           if (b + 1 < this.iElementsSize) {
/*     */             contentHeight += CFG.PADDING;
/*     */           }
/*     */         }
/* 173 */         int i = LeagueAssets.getCallNotificationImage();
/* 174 */         this.iWidth = Math.max(this.iWidth + CFG.PADDING * 10, ImageManager.getImage(i).getWidth() * 3);
/* 175 */         this.iHeight = Math.max(contentHeight + CFG.PADDING * 4, ImageManager.getImage(i).getHeight() * 2);
/* 176 */       } catch (Exception exception) {}
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void draw(SpriteBatch paramSpriteBatch, int paramInt1, int paramInt2) {
/* 184 */     draw_Hover(paramSpriteBatch, paramInt1, paramInt2);
/*     */   }
/*     */ 
/*     */   
/*     */   public final void drawAlwaysOver(SpriteBatch paramSpriteBatch, int paramInt1, int paramInt2) {
/* 189 */     draw_Hover(paramSpriteBatch, paramInt1, paramInt2);
/*     */   }
/*     */ 
/*     */   
/*     */   public final void drawAlwaysOver_Mobile(SpriteBatch paramSpriteBatch, int paramInt1, int paramInt2) {
/* 194 */     draw_Hover(paramSpriteBatch, paramInt1, paramInt2);
/*     */   }
/*     */ 
/*     */   
/*     */   public final void drawAlwaysBelow(SpriteBatch paramSpriteBatch, int paramInt1, int paramInt2) {
/* 199 */     draw_Hover(paramSpriteBatch, paramInt1, paramInt2);
/*     */   }
/*     */   
/*     */   protected final int getScrollPosX() {
/* 203 */     if (this.iWidthOver > 0) {
/* 204 */       if (this.backAnimation) {
/* 205 */         if (this.lTime + 1500L < CFG.currentTimeMillis && this.iScrollPosX-- < -CFG.PADDING)
/*     */         {
/* 207 */           this.backAnimation = !this.backAnimation;
/* 208 */           this.lTime = CFG.currentTimeMillis;
/*     */         
/*     */         }
/*     */       
/*     */       }
/* 213 */       else if (this.lTime + 1000L < CFG.currentTimeMillis && this.iScrollPosX++ > this.iWidthOver + CFG.PADDING * 10) {
/*     */         
/* 215 */         this.backAnimation = !this.backAnimation;
/* 216 */         this.lTime = CFG.currentTimeMillis;
/*     */       } 
/*     */ 
/*     */ 
/*     */       
/* 221 */       return this.iScrollPosX;
/*     */     } 
/*     */     
/* 224 */     return 0;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void drawProvinceInfo(SpriteBatch paramSpriteBatch, int paramInt1, int paramInt2) {}
/*     */ 
/*     */ 
/*     */   
/*     */   public final void draw_Hover(SpriteBatch paramSpriteBatch, int paramInt1, int paramInt2) {
/* 234 */     int i = getScrollPosX();
/*     */     
/* 236 */     if (this.iPosX != -1) {
/* 237 */       paramInt1 = this.iPosX;
/* 238 */       paramInt2 = this.iPosY;
/*     */       
/* 240 */       if (this.iPosX + this.iWidth > CFG.GAME_WIDTH) {
/* 241 */         this.iPosX = CFG.GAME_WIDTH - this.iWidth - CFG.PADDING * 2;
/*     */       }
/*     */     }
/*     */     else {
/*     */       
/* 246 */       paramInt1 = CFG.GAME_WIDTH / 2 - this.iWidth / 2;
/* 247 */       paramInt2 = CFG.GAME_HEIGHT - CFG.PADDING * 2 - this.iHeight - paramInt2;
/*     */     } 
/*     */     
/* 250 */     if (this.lTime + this.iTimeInView < CFG.currentTimeMillis) {
/* 251 */       this.inView = false;
/*     */     }
/* 253 */     else if (this.lTime + (int)(this.iTimeInView * 0.4F) < CFG.currentTimeMillis) {
/* 254 */       this.fAlpha = Renderer.getColorStep(255, 0, (int)(CFG.currentTimeMillis - this.lTime - (int)(this.iTimeInView * 0.4F)), this.iTimeInView - (int)(this.iTimeInView * 0.4F));
/*     */       
/* 256 */       if (this.fAlpha < 0.0F) {
/* 257 */         this.fAlpha = 0.0F;
/*     */       }
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 264 */     paramSpriteBatch.setColor(new Color(1.0F, 1.0F, 1.0F, this.fAlpha));
/* 265 */     if (LeagueAssets.isLeagueToast(this.iFontID)) {
/*     */       try {
/* 267 */         ImageManager.getImage(LeagueAssets.getCallNotificationImage()).draw(paramSpriteBatch, paramInt1 + i, paramInt2, this.iWidth, this.iHeight);
/* 268 */       } catch (Exception exception) {
/* 269 */         Renderer.drawBox(paramSpriteBatch, Images.buttonGame, paramInt1 + i, paramInt2, this.iWidth, this.iHeight, this.fAlpha);
/*     */       } 
/*     */     } else {
/* 272 */       Renderer.drawBox(paramSpriteBatch, Images.buttonGame, paramInt1 + i, paramInt2, this.iWidth, this.iHeight, this.fAlpha);
/* 273 */       paramSpriteBatch.setColor(new Color(Colors.COLOR_GRADIENT.r, Colors.COLOR_GRADIENT.g, Colors.COLOR_GRADIENT.b, 0.75F * this.fAlpha));
/* 274 */       Images.gradientXY.draw(paramSpriteBatch, paramInt1 + i, paramInt2 + 2, this.iWidth, CFG.PADDING, false, true);
/* 275 */       Images.gradientXY.draw(paramSpriteBatch, paramInt1 + i, paramInt2 + this.iHeight - 2 - CFG.PADDING, this.iWidth, CFG.PADDING);
/*     */     } 
/*     */ 
/*     */     
/* 279 */     paramSpriteBatch.setColor(new Color(1.0F, 1.0F, 1.0F, this.fAlpha));
/* 280 */     int j = paramInt2 + CFG.PADDING - CFG.PADDING / 2;
/* 281 */     if (LeagueAssets.isLeagueToast(this.iFontID)) {
/* 282 */       int contentHeight = 0;
/*     */       for (byte c = 0; c < this.iElementsSize; c++) {
/*     */         contentHeight += ((MenuElement_HoverElement)this.lElements.get(c)).getHeight();
/*     */         if (c + 1 < this.iElementsSize) {
/*     */           contentHeight += CFG.PADDING;
/*     */         }
/*     */       }
/*     */       j = paramInt2 + this.iHeight / 2 - contentHeight / 2;
/*     */     }
/* 284 */     int leagueY = j;
/*     */     for (byte b = 0; b < this.iElementsSize; b++) {
/* 285 */       if (LeagueAssets.isLeagueToast(this.iFontID)) {
/*     */         ((MenuElement_HoverElement)this.lElements.get(b)).draw(paramSpriteBatch, paramInt1 + i + this.iWidth / 20, leagueY, this.fAlpha, this.iMaxWidth);
/*     */         leagueY += ((MenuElement_HoverElement)this.lElements.get(b)).getHeight() + CFG.PADDING;
/*     */       } else {
/*     */         ((MenuElement_HoverElement)this.lElements.get(b)).draw(paramSpriteBatch, paramInt1 + i + CFG.PADDING * 3, j + CFG.TEXT_HEIGHT * b + CFG.PADDING * b, this.fAlpha, this.iMaxWidth);
/*     */       }
/*     */     }
/* 287 */     paramSpriteBatch.setColor(Color.WHITE);
/*     */   }
/*     */ 
/*     */   
/*     */   public final void draw_HoverWithoutAnimation(SpriteBatch paramSpriteBatch, int paramInt1, int paramInt2) {
/* 292 */     int i = getScrollPosX();
/*     */     
/* 294 */     if (this.lTime + this.iTimeInView < CFG.currentTimeMillis) {
/* 295 */       this.inView = false;
/*     */     }
/* 297 */     else if (this.lTime + (int)(this.iTimeInView * 0.4F) < CFG.currentTimeMillis) {
/* 298 */       this.fAlpha = Renderer.getColorStep(255, 0, (int)(CFG.currentTimeMillis - this.lTime - (int)(this.iTimeInView * 0.4F)), this.iTimeInView - (int)(this.iTimeInView * 0.4F));
/*     */       
/* 300 */       if (this.fAlpha < 0.0F) {
/* 301 */         this.fAlpha = 0.0F;
/*     */       }
/*     */     } 
/*     */     
/* 305 */     if (paramInt2 + this.iHeight > CFG.GAME_HEIGHT - CFG.PADDING * 2) {
/* 306 */       paramInt2 = CFG.GAME_HEIGHT - CFG.PADDING * 2 - this.iHeight;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 312 */     paramSpriteBatch.setColor(new Color(1.0F, 1.0F, 1.0F, this.fAlpha));
/* 313 */     Renderer.drawBox(paramSpriteBatch, Images.buttonGame, paramInt1 + i, paramInt2, this.iWidth, this.iHeight, this.fAlpha);
/* 314 */     paramSpriteBatch.setColor(new Color(Colors.COLOR_GRADIENT.r, Colors.COLOR_GRADIENT.g, Colors.COLOR_GRADIENT.b, 0.75F * this.fAlpha));
/* 315 */     Images.gradientXY.draw(paramSpriteBatch, paramInt1 + i, paramInt2 + 2, this.iWidth, CFG.PADDING, false, true);
/* 316 */     Images.gradientXY.draw(paramSpriteBatch, paramInt1 + i, paramInt2 + this.iHeight - 2 - CFG.PADDING, this.iWidth, CFG.PADDING);
/*     */     
/* 318 */     paramSpriteBatch.setColor(new Color(1.0F, 1.0F, 1.0F, 1.0F));
/* 319 */     Renderer.setFontScale(0.9F);
/* 320 */     for (byte b = 0; b < this.iElementsSize; b++) {
/* 321 */       ((MenuElement_HoverElement)this.lElements.get(b)).draw(paramSpriteBatch, paramInt1 + i + CFG.PADDING * 3, paramInt2 + CFG.PADDING + CFG.TEXT_HEIGHT * b + CFG.PADDING * b, this.fAlpha, this.iMaxWidth);
/*     */     }
/* 323 */     Renderer.resetFontScale();
/* 324 */     paramSpriteBatch.setColor(Color.WHITE);
/*     */   }
/*     */   
/*     */   public final void setInView(boolean paramBoolean) {
/* 328 */     this.inView = paramBoolean;
/*     */   }
/*     */   
/*     */   public final void setInView(String paramString) {
/* 332 */     setInView(paramString, 0);
/*     */   }
/*     */   
/*     */   public final void setInView(String paramString, int paramInt) {
/* 336 */     ArrayList<MenuElement_HoverElement> arrayList = new ArrayList();
/* 337 */     ArrayList<aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type> arrayList1 = new ArrayList();
/*     */     
/* 339 */     arrayList1.add(new MenuElement_HoverElement_Type_Text(paramString));
/* 340 */     arrayList.add(new MenuElement_HoverElement(arrayList1));
/* 341 */     arrayList1.clear();
/*     */     
/* 343 */     init(arrayList, 2500, paramInt);
/* 344 */     setInView(true);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\Toast.class
 * Java compiler version: 23 (67.0)
 * JD-Core Version:       1.1.3
 */
