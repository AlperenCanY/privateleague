/*     */ package aoc.kingdoms.lukasz.menu_element;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu.Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text;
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
/*     */ public class Toast
/*     */   implements Hover
/*     */ {
/*     */   public static final float TEXT_SCALE = 0.75F;
/*     */   private List<MenuElement_HoverElement> lElements;
/*  26 */   private int iElementsSize = 0;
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
/*  42 */   private int iTimeInView = 2500;
/*  43 */   private long lTime = 0L;
/*     */   
/*  45 */   private float fAlpha = 1.0F;
/*     */ 
/*     */ 
/*     */   
/*  49 */   public int iPosX = -1;
/*  50 */   public int iPosY = -1;
/*     */   
/*  52 */   public int iFontID = 0;
/*     */   
/*  54 */   public int iHeight = 0;
/*  55 */   public int iWidth = 0;
/*  56 */   public int iMaxWidth = 0;
/*     */   
/*  58 */   private int iWidthOver = 0;
/*  59 */   private int iScrollPosX = 0;
/*     */   
/*     */   private boolean backAnimation = true;
/*     */ 
/*     */   
/*     */   public Toast(String sText) {
/*  65 */     init(initText(sText), 2500, 0);
/*     */   }
/*     */   
/*     */   public Toast(String sText, int iFontID) {
/*  69 */     init(initText(sText), 2500, iFontID);
/*     */   }
/*     */   
/*     */   public Toast(String sText, Color nColor) {
/*  73 */     init(initText(sText, nColor), 2500, this.iFontID);
/*     */   }
/*     */   
/*     */   public Toast(String sText, int iFontID, int nTimeInView) {
/*  77 */     init(initText(sText), nTimeInView, iFontID);
/*     */   }
/*     */   
/*     */   public Toast(String sText, int iFontID, int nTimeInView, Color nColor) {
/*  81 */     init(initText(sText, nColor), nTimeInView, iFontID);
/*     */   }
/*     */   
/*     */   public Toast(String sText, int iFontID, int nTimeInView, Color nColor, int nPosX, int nPosY) {
/*  85 */     this.iPosX = nPosX;
/*  86 */     this.iPosY = nPosY;
/*  87 */     init(initText(sText, nColor), nTimeInView, iFontID);
/*     */   }
/*     */   
/*     */   public Toast(String sText, int iFontID, boolean visible) {
/*  91 */     init(initText(sText), 2500, iFontID);
/*  92 */     this.inView = visible;
/*     */   }
/*     */   
/*     */   public Toast(List<MenuElement_HoverElement> nElements) {
/*  96 */     init(nElements, 2500, 0);
/*     */   }
/*     */   
/*     */   public Toast(List<MenuElement_HoverElement> nElements, int iFontID) {
/* 100 */     init(nElements, 2500, iFontID);
/*     */   }
/*     */   
/*     */   public Toast(List<MenuElement_HoverElement> nElements, int iFontID, int nTimeInView) {
/* 104 */     init(nElements, nTimeInView, iFontID);
/*     */   }
/*     */   
/*     */   public Toast(List<MenuElement_HoverElement> nElements, int iFontID, int nTimeInView, int nPosX, int nPosY) {
/* 108 */     this.iPosX = nPosX;
/* 109 */     this.iPosY = nPosY;
/* 110 */     init(nElements, nTimeInView, iFontID);
/*     */   }
/*     */   
/*     */   private final List<MenuElement_HoverElement> initText(String sText) {
/* 114 */     List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 115 */     List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */     
/* 117 */     nData.add(new MenuElement_HoverElement_Type_Text(sText));
/* 118 */     nElements.add(new MenuElement_HoverElement(nData));
/* 119 */     nData.clear();
/*     */     
/* 121 */     return nElements;
/*     */   }
/*     */   
/*     */   private final List<MenuElement_HoverElement> initText(String sText, Color nColor) {
/* 125 */     List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 126 */     List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */     
/* 128 */     nData.add(new MenuElement_HoverElement_Type_Text(sText, nColor));
/* 129 */     nElements.add(new MenuElement_HoverElement(nData));
/* 130 */     nData.clear();
/*     */     
/* 132 */     return nElements;
/*     */   }
/*     */   
/*     */   private final void init(List<MenuElement_HoverElement> nElements, int nTimeInView, int iFontID) {
/* 136 */     this.lElements = nElements;
/* 137 */     this.iElementsSize = this.lElements.size();
/* 138 */     this.iWidth = 0;
/* 139 */     this.iFontID = iFontID;
/*     */     
/*     */     int i;
/* 142 */     for (i = 0; i < this.iElementsSize; i++) {
/* 143 */       if (((MenuElement_HoverElement)this.lElements.get(i)).getWidth() > CFG.GAME_WIDTH - CFG.PADDING * 2 && (
/* 144 */         (MenuElement_HoverElement)this.lElements.get(i)).getWidth() - CFG.GAME_WIDTH - CFG.PADDING * 2 > this.iWidthOver) {
/* 145 */         this.iWidthOver = ((MenuElement_HoverElement)this.lElements.get(i)).getWidth() - CFG.GAME_WIDTH - CFG.PADDING * 2;
/*     */       }
/*     */     } 
/*     */     
/* 149 */     if (this.iWidthOver > 0) {
/* 150 */       this.iScrollPosX = this.iWidthOver + CFG.PADDING * 10;
/* 151 */       this.lTime = CFG.currentTimeMillis;
/*     */     } 
/*     */     
/* 154 */     for (i = 0; i < this.iElementsSize; i++) {
/* 155 */       if (((MenuElement_HoverElement)this.lElements.get(i)).getWidth() > this.iWidth) {
/* 156 */         this.iWidth = ((MenuElement_HoverElement)this.lElements.get(i)).getWidth();
/* 157 */         this.iMaxWidth = ((MenuElement_HoverElement)this.lElements.get(i)).getWidth();
/*     */       } 
/*     */     } 
/*     */     
/* 161 */     this.iWidth += CFG.PADDING * 6;
/* 162 */     this.iHeight = CFG.TEXT_HEIGHT * this.iElementsSize + CFG.PADDING * (this.iElementsSize - 1) + CFG.PADDING * 4;
/*     */     
/* 164 */     this.inView = true;
/* 165 */     this.fAlpha = 1.0F;
/* 166 */     this.lTime = CFG.currentTimeMillis;
/*     */     
/* 168 */     this.iTimeInView = nTimeInView;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void draw(SpriteBatch oSB, int nPosX, int nPosY) {
/* 175 */     draw_Hover(oSB, nPosX, nPosY);
/*     */   }
/*     */ 
/*     */   
/*     */   public final void drawAlwaysOver(SpriteBatch oSB, int nPosX, int nPosY) {
/* 180 */     draw_Hover(oSB, nPosX, nPosY);
/*     */   }
/*     */ 
/*     */   
/*     */   public final void drawAlwaysOver_Mobile(SpriteBatch oSB, int nPosX, int nPosY) {
/* 185 */     draw_Hover(oSB, nPosX, nPosY);
/*     */   }
/*     */ 
/*     */   
/*     */   public final void drawAlwaysBelow(SpriteBatch oSB, int nPosX, int nPosY) {
/* 190 */     draw_Hover(oSB, nPosX, nPosY);
/*     */   }
/*     */   
/*     */   protected final int getScrollPosX() {
/* 194 */     if (this.iWidthOver > 0) {
/* 195 */       if (this.backAnimation) {
/* 196 */         if (this.lTime + 1500L < CFG.currentTimeMillis && 
/* 197 */           this.iScrollPosX-- < -CFG.PADDING) {
/* 198 */           this.backAnimation = !this.backAnimation;
/* 199 */           this.lTime = CFG.currentTimeMillis;
/*     */         
/*     */         }
/*     */       
/*     */       }
/* 204 */       else if (this.lTime + 1000L < CFG.currentTimeMillis && 
/* 205 */         this.iScrollPosX++ > this.iWidthOver + CFG.PADDING * 10) {
/* 206 */         this.backAnimation = !this.backAnimation;
/* 207 */         this.lTime = CFG.currentTimeMillis;
/*     */       } 
/*     */ 
/*     */ 
/*     */       
/* 212 */       return this.iScrollPosX;
/*     */     } 
/*     */     
/* 215 */     return 0;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void drawProvinceInfo(SpriteBatch oSB, int nPosX, int nPosY) {}
/*     */ 
/*     */ 
/*     */   
/*     */   public final void draw_Hover(SpriteBatch oSB, int nPosX, int nPosY) {
/* 225 */     int tempScrollX = getScrollPosX();
/*     */     
/* 227 */     if (this.iPosX != -1) {
/* 228 */       nPosX = this.iPosX;
/* 229 */       nPosY = this.iPosY;
/*     */       
/* 231 */       if (this.iPosX + this.iWidth > CFG.GAME_WIDTH) {
/* 232 */         this.iPosX = CFG.GAME_WIDTH - this.iWidth - CFG.PADDING * 2;
/*     */       }
/*     */     }
/*     */     else {
/*     */       
/* 237 */       nPosX = CFG.GAME_WIDTH / 2 - this.iWidth / 2;
/* 238 */       nPosY = CFG.GAME_HEIGHT - CFG.PADDING * 2 - this.iHeight - nPosY;
/*     */     } 
/*     */     
/* 241 */     if (this.lTime + this.iTimeInView < CFG.currentTimeMillis) {
/* 242 */       this.inView = false;
/*     */     }
/* 244 */     else if (this.lTime + (int)(this.iTimeInView * 0.4F) < CFG.currentTimeMillis) {
/* 245 */       this.fAlpha = Renderer.getColorStep(255, 0, (int)(CFG.currentTimeMillis - this.lTime - (int)(this.iTimeInView * 0.4F)), this.iTimeInView - (int)(this.iTimeInView * 0.4F));
/*     */       
/* 247 */       if (this.fAlpha < 0.0F) {
/* 248 */         this.fAlpha = 0.0F;
/*     */       }
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 255 */     oSB.setColor(new Color(1.0F, 1.0F, 1.0F, this.fAlpha));
/* 256 */     Renderer.drawBox(oSB, Images.buttonGame, nPosX + tempScrollX, nPosY, this.iWidth, this.iHeight, this.fAlpha);
/* 257 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT.r, Colors.COLOR_GRADIENT.g, Colors.COLOR_GRADIENT.b, 0.75F * this.fAlpha));
/* 258 */     Images.gradientXY.draw(oSB, nPosX + tempScrollX, nPosY + 2, this.iWidth, CFG.PADDING, false, true);
/* 259 */     Images.gradientXY.draw(oSB, nPosX + tempScrollX, nPosY + this.iHeight - 2 - CFG.PADDING, this.iWidth, CFG.PADDING);
/*     */ 
/*     */     
/* 262 */     oSB.setColor(new Color(1.0F, 1.0F, 1.0F, this.fAlpha));
/* 263 */     for (int i = 0; i < this.iElementsSize; i++) {
/* 264 */       ((MenuElement_HoverElement)this.lElements.get(i)).draw(oSB, nPosX + tempScrollX + CFG.PADDING * 3, nPosY + CFG.PADDING - CFG.PADDING / 2 + CFG.TEXT_HEIGHT * i + CFG.PADDING * i, this.fAlpha, this.iMaxWidth);
/*     */     }
/* 266 */     oSB.setColor(Color.WHITE);
/*     */   }
/*     */ 
/*     */   
/*     */   public final void draw_HoverWithoutAnimation(SpriteBatch oSB, int nPosX, int nPosY) {
/* 271 */     int tempScrollX = getScrollPosX();
/*     */     
/* 273 */     if (this.lTime + this.iTimeInView < CFG.currentTimeMillis) {
/* 274 */       this.inView = false;
/*     */     }
/* 276 */     else if (this.lTime + (int)(this.iTimeInView * 0.4F) < CFG.currentTimeMillis) {
/* 277 */       this.fAlpha = Renderer.getColorStep(255, 0, (int)(CFG.currentTimeMillis - this.lTime - (int)(this.iTimeInView * 0.4F)), this.iTimeInView - (int)(this.iTimeInView * 0.4F));
/*     */       
/* 279 */       if (this.fAlpha < 0.0F) {
/* 280 */         this.fAlpha = 0.0F;
/*     */       }
/*     */     } 
/*     */     
/* 284 */     if (nPosY + this.iHeight > CFG.GAME_HEIGHT - CFG.PADDING * 2) {
/* 285 */       nPosY = CFG.GAME_HEIGHT - CFG.PADDING * 2 - this.iHeight;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 291 */     oSB.setColor(new Color(1.0F, 1.0F, 1.0F, this.fAlpha));
/* 292 */     Renderer.drawBox(oSB, Images.buttonGame, nPosX + tempScrollX, nPosY, this.iWidth, this.iHeight, this.fAlpha);
/* 293 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT.r, Colors.COLOR_GRADIENT.g, Colors.COLOR_GRADIENT.b, 0.75F * this.fAlpha));
/* 294 */     Images.gradientXY.draw(oSB, nPosX + tempScrollX, nPosY + 2, this.iWidth, CFG.PADDING, false, true);
/* 295 */     Images.gradientXY.draw(oSB, nPosX + tempScrollX, nPosY + this.iHeight - 2 - CFG.PADDING, this.iWidth, CFG.PADDING);
/*     */     
/* 297 */     oSB.setColor(new Color(1.0F, 1.0F, 1.0F, 1.0F));
/* 298 */     Renderer.setFontScale(0.9F);
/* 299 */     for (int i = 0; i < this.iElementsSize; i++) {
/* 300 */       ((MenuElement_HoverElement)this.lElements.get(i)).draw(oSB, nPosX + tempScrollX + CFG.PADDING * 3, nPosY + CFG.PADDING + CFG.TEXT_HEIGHT * i + CFG.PADDING * i, this.fAlpha, this.iMaxWidth);
/*     */     }
/* 302 */     Renderer.resetFontScale();
/* 303 */     oSB.setColor(Color.WHITE);
/*     */   }
/*     */   
/*     */   public final void setInView(boolean inView) {
/* 307 */     this.inView = inView;
/*     */   }
/*     */   
/*     */   public final void setInView(String sText) {
/* 311 */     setInView(sText, 0);
/*     */   }
/*     */   
/*     */   public final void setInView(String sText, int fontID) {
/* 315 */     List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 316 */     List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */     
/* 318 */     nData.add(new MenuElement_HoverElement_Type_Text(sText));
/* 319 */     nElements.add(new MenuElement_HoverElement(nData));
/* 320 */     nData.clear();
/*     */     
/* 322 */     init(nElements, 2500, fontID);
/* 323 */     setInView(true);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi.jar!\aoc\kingdoms\lukasz\menu_element\Toast.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */