/*     */ package aoc.kingdoms.lukasz.menu;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitle;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class Menu
/*     */ {
/*  20 */   private List<MenuElement> menuElements = new ArrayList<>();
/*     */   
/*     */   private int iMenuElementsSize;
/*     */   
/*     */   private int iPosX;
/*     */   
/*     */   private int iPosY;
/*     */   
/*     */   private int iWidth;
/*     */   
/*     */   private int iHeight;
/*     */   
/*     */   private boolean visible = true;
/*     */   
/*  34 */   private MenuTitle menuTitle = null;
/*     */ 
/*     */   
/*     */   private boolean lockHoverOverMenuBackground = false;
/*     */ 
/*     */   
/*     */   public MenuClose menuClose;
/*     */   
/*     */   private boolean closeable = false;
/*     */   
/*     */   private int iMenuPosX;
/*     */   
/*     */   private int iNewMenuPositionX;
/*     */   
/*     */   private int iMaxSliderPositionX;
/*     */ 
/*     */   
/*     */   public void initCloseMenu() {
/*  52 */     this.menuClose = new MenuClose()
/*     */       {
/*     */         public int getCloseMenu_PosX() {
/*  55 */           return Menu.this.getPosX() + Menu.this.getWidth() - getCloseMenu_Width();
/*     */         }
/*     */ 
/*     */         
/*     */         public int getCloseMenu_PosY() {
/*  60 */           if (Menu.this.menuTitle != null) {
/*  61 */             return Menu.this.getPosY() - Menu.this.menuTitle.getHeight();
/*     */           }
/*     */           
/*  64 */           return Menu.this.getPosY();
/*     */         }
/*     */ 
/*     */         
/*     */         public int getCloseMenu_Width() {
/*  69 */           return ImageManager.getImage(Images.btn_close).getWidth();
/*     */         }
/*     */ 
/*     */         
/*     */         public int getCloseMenu_Height() {
/*  74 */           return ImageManager.getImage(Images.btn_close).getHeight();
/*     */         }
/*     */       };
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private boolean scrollableX = false;
/*     */ 
/*     */ 
/*     */   
/*     */   private int iMenuPosY;
/*     */ 
/*     */   
/*     */   private int iNewMenuPositionY;
/*     */ 
/*     */   
/*     */   protected int iMaxSliderPositionY;
/*     */ 
/*     */   
/*     */   private boolean scrollableY = false;
/*     */ 
/*     */   
/*     */   private boolean scrollModeY = false;
/*     */ 
/*     */   
/* 101 */   private int iScrollPosY = -1; private int iScrollPosY2 = -1;
/*     */   
/* 103 */   private float fScrollNewMenuPosY = 0.0F;
/*     */ 
/*     */   
/*     */   private boolean scrollModeX = false;
/*     */   
/* 108 */   private int iScrollPosX = -1; private int iScrollPosX2 = -1;
/*     */   
/* 110 */   private float fScrollNewMenuPosX = 0.0F;
/*     */ 
/*     */ 
/*     */   
/*     */   protected final void initMenu(MenuTitle menuTitle, int iPosX, int iPosY, int iWidth, int iHeight, List<MenuElement> menuElements) {
/* 115 */     initMenu(menuTitle, iPosX, iPosY, iWidth, iHeight, menuElements, true, false, false, false);
/*     */   }
/*     */   
/*     */   protected final void initMenu(MenuTitle menuTitle, int iPosX, int iPosY, int iWidth, int iHeight, List<MenuElement> menuElements, boolean visible) {
/* 119 */     initMenu(menuTitle, iPosX, iPosY, iWidth, iHeight, menuElements, visible, false, false, false);
/*     */   }
/*     */   
/*     */   protected final void initMenu(MenuTitle menuTitle, int iPosX, int iPosY, int iWidth, int iHeight, List<MenuElement> menuElements, boolean visible, boolean closeable) {
/* 123 */     initMenu(menuTitle, iPosX, iPosY, iWidth, iHeight, menuElements, visible, false, closeable, false);
/*     */   }
/*     */   
/*     */   protected final void initMenuWithBackButton(MenuTitle menuTitle, int iPosX, int iPosY, int iWidth, int iHeight, List<MenuElement> menuElements) {
/* 127 */     initMenu(menuTitle, iPosX, iPosY, iWidth, iHeight, menuElements, true, true, false, false);
/*     */   }
/*     */   
/*     */   protected final void initMenuWithBackButton(MenuTitle menuTitle, int iPosX, int iPosY, int iWidth, int iHeight, List<MenuElement> menuElements, boolean closeable) {
/* 131 */     initMenu(menuTitle, iPosX, iPosY, iWidth, iHeight, menuElements, true, true, closeable, false);
/*     */   }
/*     */   
/*     */   protected final void initMenuWithBackButton(MenuTitle menuTitle, int iPosX, int iPosY, int iWidth, int iHeight, List<MenuElement> menuElements, boolean visible, boolean closeable) {
/* 135 */     initMenu(menuTitle, iPosX, iPosY, iWidth, iHeight, menuElements, visible, true, closeable, false);
/*     */   }
/*     */   
/*     */   protected final void initMenuWithBackButton(MenuTitle menuTitle, int iPosX, int iPosY, int iWidth, int iHeight, List<MenuElement> menuElements, boolean visible, boolean closeable, boolean lockHoverOverMenuBackground) {
/* 139 */     initMenu(menuTitle, iPosX, iPosY, iWidth, iHeight, menuElements, visible, true, closeable, lockHoverOverMenuBackground);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected final void initMenu(MenuTitle menuTitle, int iPosX, int iPosY, int iWidth, int iHeight, List<MenuElement> menuElements, boolean visible, boolean initWithBackButton, boolean closeable, boolean lockHoverOverMenuBackground) {
/* 145 */     this.iPosX = this.iMenuPosX = this.iNewMenuPositionX = iPosX;
/* 146 */     this.iPosY = this.iMenuPosY = this.iNewMenuPositionY = iPosY;
/* 147 */     this.iWidth = iWidth;
/* 148 */     this.iHeight = iHeight;
/*     */     
/* 150 */     this.closeable = closeable;
/* 151 */     this.visible = visible;
/*     */     
/* 153 */     this.lockHoverOverMenuBackground = lockHoverOverMenuBackground;
/*     */     
/* 155 */     this.menuTitle = menuTitle;
/* 156 */     this.iMenuElementsSize = menuElements.size();
/*     */     
/* 158 */     if (initWithBackButton) {
/* 159 */       int tempMaxY = 0;
/*     */       
/* 161 */       for (int i = 0; i < this.iMenuElementsSize; i++) {
/* 162 */         if (((MenuElement)menuElements.get(i)).getPosY() + ((MenuElement)menuElements.get(i)).getHeight() > tempMaxY) {
/* 163 */           tempMaxY = ((MenuElement)menuElements.get(i)).getPosY() + ((MenuElement)menuElements.get(i)).getHeight();
/*     */         }
/*     */       } 
/*     */       
/* 167 */       ((MenuElement)menuElements.get(0)).setPosY(tempMaxY + CFG.PADDING);
/*     */       
/* 169 */       if (tempMaxY > iHeight - CFG.PADDING - ((MenuElement)menuElements.get(0)).getHeight()) {
/* 170 */         ((MenuElement)menuElements.get(0)).setPosY(tempMaxY + CFG.PADDING);
/*     */       } else {
/* 172 */         ((MenuElement)menuElements.get(0)).setPosY(iHeight - ((MenuElement)menuElements.get(0)).getHeight());
/*     */       } 
/*     */     } 
/*     */     
/* 176 */     this.menuElements = menuElements;
/*     */     
/* 178 */     if (closeable) {
/* 179 */       initCloseMenu();
/*     */     }
/*     */     
/* 182 */     updateScrollable();
/* 183 */     updateMenuElements_IsInView();
/*     */     
/* 185 */     updateLanguage();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void updateScrollable() {
/* 191 */     this.iMaxSliderPositionY = this.iMaxSliderPositionX = 0;
/*     */     
/* 193 */     for (int i = 0; i < this.iMenuElementsSize; i++) {
/* 194 */       if (((MenuElement)this.menuElements.get(i)).getPosY() + ((MenuElement)this.menuElements.get(i)).getHeight() > this.iMaxSliderPositionY) {
/* 195 */         this.iMaxSliderPositionY = ((MenuElement)this.menuElements.get(i)).getPosY() + ((MenuElement)this.menuElements.get(i)).getHeight();
/*     */       }
/*     */       
/* 198 */       if (((MenuElement)this.menuElements.get(i)).getPosX() + ((MenuElement)this.menuElements.get(i)).getWidth() > this.iMaxSliderPositionX) {
/* 199 */         this.iMaxSliderPositionX = ((MenuElement)this.menuElements.get(i)).getPosX() + ((MenuElement)this.menuElements.get(i)).getWidth();
/*     */       }
/*     */     } 
/*     */     
/* 203 */     this.scrollableX = (this.iMaxSliderPositionX > getWidth());
/* 204 */     this.scrollableY = (this.iMaxSliderPositionY > this.iHeight);
/*     */     
/* 206 */     if (this.scrollableY) {
/* 207 */       updateMenuPosY(this.iPosY);
/*     */     }
/* 209 */     if (this.scrollableX) {
/* 210 */       updateMenuPosX(this.iPosX);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void updateLanguage() {
/*     */     try {
/* 218 */       for (int i = 0; i < getMenuElementsSize(); i++) {
/* 219 */         getMenuElement(i).updateLanguage();
/*     */       }
/* 221 */     } catch (Exception ex) {
/* 222 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */   
/* 226 */   public final float SCROLL_MENU_UPDATE = 0.97F;
/*     */   
/*     */   public void update() {
/* 229 */     if (this.scrollModeY) {
/* 230 */       if (Math.abs(this.fScrollNewMenuPosY) > 1.0F) {
/* 231 */         updateMenuPosY(this.iMenuPosY + (int)this.fScrollNewMenuPosY);
/* 232 */         this.fScrollNewMenuPosY *= 0.97F;
/*     */       } else {
/* 234 */         this.scrollModeY = false;
/*     */       } 
/*     */     }
/*     */     
/* 238 */     if (this.scrollModeX) {
/* 239 */       if (Math.abs(this.fScrollNewMenuPosX) > 1.0F) {
/* 240 */         updateMenuPosX(this.iMenuPosX + (int)this.fScrollNewMenuPosX);
/* 241 */         this.fScrollNewMenuPosX *= 0.97F;
/*     */       } else {
/* 243 */         this.scrollModeX = false;
/*     */       } 
/*     */     }
/*     */     
/* 247 */     boolean updateMenuElementsInView = false;
/*     */     
/* 249 */     if (this.scrollableX && this.iNewMenuPositionX != this.iMenuPosX) {
/* 250 */       this.iMenuPosX = this.iNewMenuPositionX;
/*     */       
/* 252 */       updateMenuElementsInView = true;
/*     */     } 
/*     */     
/* 255 */     if (this.iNewMenuPositionY != this.iMenuPosY) {
/* 256 */       this.iMenuPosY = this.iNewMenuPositionY;
/*     */       
/* 258 */       updateMenuElementsInView = true;
/*     */     } 
/*     */ 
/*     */     
/* 262 */     if (updateMenuElementsInView) {
/* 263 */       updateMenuElements_IsInView();
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void extraAction() {}
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 272 */     drawView(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */   
/*     */   private void drawView(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 276 */     beginClip(oSB, iTranslateX, iTranslateY, menuIsActive);
/* 277 */     drawMenu(oSB, iTranslateX, iTranslateY, menuIsActive);
/* 278 */     endClip(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */   
/*     */   public void beginClip(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive) {
/* 282 */     drawBackgroundMode(oSB, menuIsActive);
/*     */     
/* 284 */     Renderer.clipView_Start(oSB, getPosX() + iTranslateX, CFG.GAME_HEIGHT - getPosY() - iTranslateY, getWidth(), -getHeight());
/*     */   }
/*     */   
/*     */   public void drawMenu(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive) {
/* 288 */     drawMenuElements(oSB, iTranslateX, iTranslateY, menuIsActive);
/*     */     
/* 290 */     drawMenu_Scroll(oSB, iTranslateX, iTranslateY, menuIsActive);
/*     */   }
/*     */   
/*     */   public void drawMenu_Scroll(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive) {
/* 294 */     drawScrollPositionX(oSB, iTranslateX, iTranslateY, menuIsActive);
/* 295 */     drawScrollPositionY(oSB, iTranslateX, iTranslateY, menuIsActive);
/*     */   }
/*     */   
/*     */   public void endClip(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 299 */     Renderer.clipView_End(oSB);
/*     */     
/* 301 */     drawTitle(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */     
/* 303 */     if (getCloseable()) {
/* 304 */       drawCloseButton(oSB, iTranslateX, iTranslateY, menuIsActive, (titleStatus == Status.CLOSE_HOVERED));
/*     */     }
/*     */   }
/*     */   
/*     */   public void drawHover(SpriteBatch oSB, int iTranslateX, int iTranslateY, int nMenuElementID) {
/*     */     try {
/* 310 */       getMenuElement(nMenuElementID).drawMenuElementHover(oSB, getMenuPosX() + iTranslateX, getMenuPosY() + iTranslateY, getMenuElementIsActive(true, Game.menuManager.getActiveMenuElementID()));
/* 311 */     } catch (Exception exception) {}
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean drawScrollPositionAlways = true;
/*     */   
/*     */   public boolean drawScrollPositionAlways2 = true;
/*     */   
/* 320 */   public int scrollExtraPosX = 0;
/*     */   
/* 322 */   private final Color COLOR_SCROLL_POSITION = new Color(0.039215688F, 0.039215688F, 0.078431375F, 0.4F);
/* 323 */   private final Color COLOR_SCROLL_POSITION_INVIEW = new Color(0.50980395F, 0.42352942F, 0.23529412F, 0.2F);
/* 324 */   private final Color COLOR_SCROLL_POSITION_INVIEW_ACTIVE = new Color(0.50980395F, 0.47058824F, 0.27450982F, 0.6F);
/*     */   
/*     */   public void drawScrollPositionY(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive) {
/*     */     try {
/* 328 */       if (this.drawScrollPositionAlways2 && this.scrollableY && getHeight() < this.iMaxSliderPositionY) {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 334 */         if (Game.menuManager.getMenu_MoveInnerElements()) {
/* 335 */           oSB.setColor(this.COLOR_SCROLL_POSITION_INVIEW_ACTIVE);
/*     */         } else {
/* 337 */           oSB.setColor(this.COLOR_SCROLL_POSITION_INVIEW);
/*     */         } 
/*     */         
/* 340 */         ImageManager.getImage(Images.scroll_position_active).draw2(oSB, 
/* 341 */             getPosX() + this.scrollExtraPosX + getWidth() - Images.boxTitleBORDERWIDTH - Images.boxTitleBORDERWIDTH - 1 + iTranslateX, 
/* 342 */             getPosY() + (getHeight() - 100 * getHeight() / this.iMaxSliderPositionY * getHeight() / 100) * (getPosY() - getMenuPosY()) / (this.iMaxSliderPositionY - getHeight()) + iTranslateY, Images.boxTitleBORDERWIDTH, 
/*     */             
/* 344 */             getHeight() * 100 / this.iMaxSliderPositionY * getHeight() / 100 - ImageManager.getImage(Images.scroll_position_active).getHeight());
/*     */         
/* 346 */         ImageManager.getImage(Images.scroll_position_active).draw(oSB, 
/* 347 */             getPosX() + this.scrollExtraPosX + getWidth() - Images.boxTitleBORDERWIDTH - Images.boxTitleBORDERWIDTH - 1 + iTranslateX, 
/* 348 */             getPosY() + (getHeight() - 100 * getHeight() / this.iMaxSliderPositionY * getHeight() / 100) * (getPosY() - getMenuPosY()) / (this.iMaxSliderPositionY - getHeight()) + getHeight() * 100 / this.iMaxSliderPositionY * getHeight() / 100 - ImageManager.getImage(Images.scroll_position_active).getHeight() + iTranslateY, Images.boxTitleBORDERWIDTH, 
/* 349 */             ImageManager.getImage(Images.scroll_position_active).getHeight(), false, true);
/*     */ 
/*     */         
/* 352 */         ImageManager.getImage(Images.gradientXYVertical).draw2(oSB, 
/* 353 */             getPosX() + this.scrollExtraPosX + getWidth() - Images.boxTitleBORDERWIDTH - Images.boxTitleBORDERWIDTH - 1 + iTranslateX, 
/* 354 */             getPosY() + (getHeight() - 100 * getHeight() / this.iMaxSliderPositionY * getHeight() / 100) * (getPosY() - getMenuPosY()) / (this.iMaxSliderPositionY - getHeight()) + iTranslateY, Images.boxTitleBORDERWIDTH, 
/*     */             
/* 356 */             getHeight() * 100 / this.iMaxSliderPositionY * getHeight() / 100, true, false);
/*     */         
/* 358 */         oSB.setColor(Color.WHITE);
/*     */       } 
/* 360 */     } catch (Exception ex) {
/* 361 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */   
/*     */   public void drawScrollPositionX(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive) {
/*     */     try {
/* 367 */       if ((this.drawScrollPositionAlways || menuIsActive) && this.scrollableX && getWidth() < this.iMaxSliderPositionX) {
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 372 */         if (Game.menuManager.getMenu_MoveInnerElements()) {
/* 373 */           oSB.setColor(this.COLOR_SCROLL_POSITION_INVIEW_ACTIVE);
/*     */         } else {
/* 375 */           oSB.setColor(this.COLOR_SCROLL_POSITION_INVIEW);
/*     */         } 
/*     */         
/* 378 */         ImageManager.getImage(Images.scroll_position_active).draw2(oSB, 
/* 379 */             getPosX() + (getWidth() - 100 * getWidth() / this.iMaxSliderPositionX * getWidth() / 100) * (getPosX() - getMenuPosX()) / (this.iMaxSliderPositionX - getWidth()) + iTranslateX, 
/* 380 */             getPosY() + getHeight() - CFG.PADDING * 2 + 1 - getWidth() * 100 / this.iMaxSliderPositionX * getWidth() / 100 - ImageManager.getImage(Images.scroll_position_active).getHeight() + iTranslateY, 
/* 381 */             ImageManager.getImage(Images.scroll_position_active).getWidth(), 
/* 382 */             getWidth() * 100 / this.iMaxSliderPositionX * getWidth() / 100 - ImageManager.getImage(Images.scroll_position_active).getHeight(), -90.0F, false, true);
/*     */ 
/*     */         
/* 385 */         ImageManager.getImage(Images.scroll_position_active).draw2(oSB, 
/* 386 */             getPosX() + (getWidth() - 100 * getWidth() / this.iMaxSliderPositionX * getWidth() / 100) * (getPosX() - getMenuPosX()) / (this.iMaxSliderPositionX - getWidth()) + getWidth() * 100 / this.iMaxSliderPositionX * getWidth() / 100 - ImageManager.getImage(Images.scroll_position_active).getHeight() + iTranslateX, 
/* 387 */             getPosY() + getHeight() - CFG.PADDING * 2 + 1 - ImageManager.getImage(Images.scroll_position_active).getHeight() + iTranslateY, 
/* 388 */             ImageManager.getImage(Images.scroll_position_active).getWidth(), 
/* 389 */             ImageManager.getImage(Images.scroll_position_active).getHeight(), -90.0F);
/*     */ 
/*     */         
/* 392 */         oSB.setColor(Color.WHITE);
/*     */       } 
/* 394 */     } catch (Exception exception) {}
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void drawMenuElements(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive) {
/*     */     try {
/* 403 */       for (int i = this.iMenuElementsSize - 1; i >= 0; i--) {
/*     */         try {
/* 405 */           if (((MenuElement)this.menuElements.get(i)).getVisible())
/*     */           {
/* 407 */             if (((MenuElement)this.menuElements.get(i)).getIsInView()) {
/* 408 */               ((MenuElement)this.menuElements.get(i)).draw(oSB, getMenuPosX() + iTranslateX, getMenuPosY() + iTranslateY, getMenuElementIsActive(menuIsActive, i), this.scrollableY);
/*     */             }
/*     */           }
/* 411 */         } catch (Exception ex) {
/* 412 */           CFG.exceptionStack(ex);
/*     */         } 
/*     */       } 
/* 415 */     } catch (Exception ex) {
/* 416 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */   
/*     */   public void updateMenuElements_IsInView() {
/* 421 */     for (int i = 0; i < this.iMenuElementsSize; i++) {
/* 422 */       ((MenuElement)this.menuElements.get(i)).setIsInView((getMenuElementIsInView_Y(i) && getMenuElementIsInView_X(i)));
/*     */     }
/*     */   }
/*     */   
/*     */   public void updateMenuElements_IsInView_X() {
/* 427 */     for (int i = 0; i < this.iMenuElementsSize; i++) {
/* 428 */       ((MenuElement)this.menuElements.get(i)).setIsInView(getMenuElementIsInView_X(i));
/*     */     }
/*     */   }
/*     */   
/*     */   private final boolean getMenuElementIsInView_Y(int i) {
/* 433 */     return ((((MenuElement)this.menuElements
/* 434 */       .get(i)).getPosY() + getMenuPosY() > getPosY() && ((MenuElement)this.menuElements
/* 435 */       .get(i)).getPosY() + getMenuPosY() < getPosY() + getHeight()) || (((MenuElement)this.menuElements
/* 436 */       .get(i)).getPosY() + ((MenuElement)this.menuElements.get(i)).getHeight() + getMenuPosY() > getPosY() && ((MenuElement)this.menuElements
/* 437 */       .get(i)).getPosY() + ((MenuElement)this.menuElements.get(i)).getHeight() + getMenuPosY() < getPosY() + getHeight()) || (((MenuElement)this.menuElements
/*     */       
/* 439 */       .get(i)).getPosY() + getMenuPosY() <= getPosY() && ((MenuElement)this.menuElements.get(i)).getPosY() + ((MenuElement)this.menuElements.get(i)).getHeight() + getMenuPosY() >= getPosY() + getHeight()));
/*     */   }
/*     */   
/*     */   private final boolean getMenuElementIsInView_X(int i) {
/* 443 */     return ((((MenuElement)this.menuElements
/* 444 */       .get(i)).getPosX() + getMenuPosX() >= getPosX() && ((MenuElement)this.menuElements.get(i)).getPosX() + getMenuPosX() < getPosX() + getWidth()) || (((MenuElement)this.menuElements
/* 445 */       .get(i)).getPosX() + ((MenuElement)this.menuElements.get(i)).getWidth() + getMenuPosX() > getPosX() && ((MenuElement)this.menuElements.get(i)).getPosX() + ((MenuElement)this.menuElements.get(i)).getWidth() + getMenuPosX() <= getPosX() + getWidth()) || (
/*     */       
/* 447 */       getPosX() > ((MenuElement)this.menuElements.get(i)).getPosX() + getMenuPosX() && getPosX() < ((MenuElement)this.menuElements.get(i)).getPosX() + ((MenuElement)this.menuElements.get(i)).getWidth() + getMenuPosX()));
/*     */   }
/*     */   
/*     */   public boolean getMenuElementIsActive(boolean menuIsActive, int i) {
/* 451 */     return menuIsActive ? ((i == Game.menuManager.getActiveMenuElementID())) : false;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void drawTitle(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 457 */     if (this.menuTitle != null) {
/* 458 */       this.menuTitle.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), titleStatus);
/*     */     }
/*     */     
/* 461 */     if (menuIsActive) {
/* 462 */       if (Game.menuManager.getMenuResizeMode()) {
/* 463 */         drawMenuBorder(oSB);
/* 464 */         drawMenuResizeRect(oSB);
/* 465 */       } else if (Game.menuManager.getMoveMenu_ByTitleMode()) {
/* 466 */         drawMenuBorder(oSB);
/*     */       } 
/*     */     }
/*     */   }
/*     */   
/*     */   public final void drawMenuBorder(SpriteBatch oSB) {
/* 472 */     oSB.setColor(0.196F, 0.196F, 0.196F, 1.0F);
/* 473 */     Images.pix.draw(oSB, getPosX(), getPosY(), 1, getHeight());
/* 474 */     Images.pix.draw(oSB, getPosX() + getWidth() - 1, getPosY(), 1, getHeight());
/* 475 */     Images.pix.draw(oSB, getPosX(), getPosY(), getWidth(), -1);
/* 476 */     Images.pix.draw(oSB, getPosX(), getPosY() + getHeight() - 1, getWidth(), -1);
/* 477 */     oSB.setColor(Color.WHITE);
/*     */   }
/*     */   
/*     */   public final void drawMenuResizeRect(SpriteBatch oSB) {
/* 481 */     oSB.setColor(0.196F, 0.196F, 0.196F, 0.95F);
/* 482 */     if (Game.menuManager.getMenuResizeLEFT()) {
/* 483 */       Images.pix.draw(oSB, getPosX(), getPosY() + getHeight() - CFG.PADDING * CFG.PADDING, CFG.PADDING * CFG.PADDING, CFG.PADDING * CFG.PADDING);
/*     */       
/* 485 */       oSB.setColor(new Color(1.0F, 1.0F, 1.0F, 0.35F));
/* 486 */       ImageManager.getImage(Images.pickerEdge).draw(oSB, getPosX(), getPosY() + getHeight() - ImageManager.getImage(Images.pickerEdge).getHeight(), ImageManager.getImage(Images.pickerEdge).getWidth(), ImageManager.getImage(Images.pickerEdge).getHeight(), true, false);
/*     */     } else {
/* 488 */       Images.pix.draw(oSB, getPosX() + getWidth() - 1 - CFG.PADDING * CFG.PADDING, getPosY() + getHeight() - CFG.PADDING * CFG.PADDING, CFG.PADDING * CFG.PADDING, CFG.PADDING * CFG.PADDING);
/*     */       
/* 490 */       oSB.setColor(new Color(1.0F, 1.0F, 1.0F, 0.35F));
/* 491 */       ImageManager.getImage(Images.pickerEdge).draw(oSB, getPosX() + getWidth() - ImageManager.getImage(Images.pickerEdge).getWidth(), getPosY() + getHeight() - ImageManager.getImage(Images.pickerEdge).getHeight(), ImageManager.getImage(Images.pickerEdge).getWidth(), ImageManager.getImage(Images.pickerEdge).getHeight(), false, false);
/*     */     } 
/* 493 */     oSB.setColor(Color.WHITE);
/*     */   }
/*     */   
/*     */   public final void drawBackgroundMode(SpriteBatch oSB, boolean menuIsActive) {
/* 497 */     if (menuIsActive && (Game.menuManager.getMenuResizeMode() || Game.menuManager.getMoveMenu_ByTitleMode())) {
/* 498 */       oSB.setColor(new Color(0.1F, 0.1F, 0.1F, 0.05F));
/* 499 */       ImageManager.getImage(Images.patt).draw2(oSB, 0, -ImageManager.getImage(Images.patt).getHeight(), CFG.GAME_WIDTH, CFG.GAME_HEIGHT);
/* 500 */       oSB.setColor(Color.WHITE);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void drawCloseButton(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, boolean isHovered) {
/* 507 */     if (Game.menuManager.getCloseMenuMode() && menuIsActive) {
/* 508 */       ImageManager.getImage(Images.btnh_close).draw(oSB, this.menuClose
/* 509 */           .getCloseMenu_PosX() + iTranslateX, this.menuClose
/* 510 */           .getCloseMenu_PosY() + iTranslateY);
/*     */     }
/* 512 */     else if (isHovered) {
/* 513 */       oSB.setColor(new Color(1.0F, 0.0F, 0.0F, 0.425F));
/*     */       
/* 515 */       ImageManager.getImage(Images.btnh_close).draw(oSB, this.menuClose
/* 516 */           .getCloseMenu_PosX() + iTranslateX, this.menuClose
/* 517 */           .getCloseMenu_PosY() + iTranslateY);
/*     */       
/* 519 */       oSB.setColor(Color.WHITE);
/*     */     } else {
/*     */       
/* 522 */       ImageManager.getImage(Images.btn_close).draw(oSB, this.menuClose
/* 523 */           .getCloseMenu_PosX() + iTranslateX, this.menuClose
/* 524 */           .getCloseMenu_PosY() + iTranslateY);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void actionElement(int nMenuElementID) {
/*     */     try {
/* 532 */       getMenuElement(nMenuElementID).actionElement();
/* 533 */     } catch (Exception ex) {
/* 534 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */   
/*     */   public void actionElementPPM(int nMenuElementID) {
/*     */     try {
/* 540 */       getMenuElement(nMenuElementID).actionElementPPM();
/* 541 */     } catch (Exception ex) {
/* 542 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */   
/*     */   public void onBackPressed() {}
/*     */   
/*     */   public void onMenuPressed() {}
/*     */   
/*     */   public void actionCloseMenu() {
/* 551 */     setVisible(false);
/* 552 */     actionCloseMenu_Sound();
/*     */   }
/*     */   
/*     */   public void actionCloseMenu_Sound() {
/* 556 */     Game.soundsManager.playSound(Game.soundsManager.getClickMain());
/*     */   }
/*     */ 
/*     */   
/*     */   public void onHovered() {}
/*     */ 
/*     */   
/*     */   public final void updateMenuPosX(int nMenuPosX) {
/*     */     try {
/* 565 */       if (nMenuPosX > getPosX()) {
/* 566 */         this.iNewMenuPositionX = getPosX();
/* 567 */         Game.menuManager.setUpdateSliderMenuPosX(true);
/* 568 */       } else if (nMenuPosX < getWidth() + getPosX() - this.iMaxSliderPositionX) {
/* 569 */         this.iNewMenuPositionX = getWidth() + getPosX() - this.iMaxSliderPositionX;
/* 570 */         Game.menuManager.setUpdateSliderMenuPosX(true);
/*     */       } else {
/* 572 */         this.iNewMenuPositionX = nMenuPosX;
/*     */       } 
/* 574 */     } catch (Exception exception) {}
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void updateMenuPosY(int nMenuPosY) {
/*     */     try {
/* 581 */       if (!this.scrollableY) {
/* 582 */         this.iNewMenuPositionY = getPosY();
/* 583 */         Game.menuManager.setUpdateSliderMenuPosY(false);
/*     */         
/* 585 */         this.scrollModeY = false;
/*     */         
/*     */         return;
/*     */       } 
/* 589 */       if (nMenuPosY > getPosY()) {
/* 590 */         this.iNewMenuPositionY = getPosY();
/* 591 */         Game.menuManager.setUpdateSliderMenuPosY(true);
/*     */         
/* 593 */         this.scrollModeY = false;
/*     */       }
/* 595 */       else if (nMenuPosY < getHeight() + getPosY() - this.iMaxSliderPositionY) {
/* 596 */         this.iNewMenuPositionY = getHeight() + getPosY() - this.iMaxSliderPositionY;
/* 597 */         Game.menuManager.setUpdateSliderMenuPosY(true);
/*     */         
/* 599 */         this.scrollModeY = false;
/*     */       } else {
/*     */         
/* 602 */         this.iNewMenuPositionY = nMenuPosY;
/*     */       } 
/* 604 */     } catch (Exception exception) {}
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void scrollTheMenu() {
/* 610 */     if (this.scrollableY && 
/* 611 */       this.iScrollPosY > 0 && this.iScrollPosY2 > 0 && 
/* 612 */       Math.abs(this.iScrollPosY - this.iScrollPosY2) > 3.0F * CFG.DENSITY) {
/* 613 */       this.fScrollNewMenuPosY = (this.iScrollPosY - this.iScrollPosY2) * 1.45F;
/* 614 */       this.scrollModeY = true;
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 619 */     if (this.scrollableX && 
/* 620 */       this.iScrollPosX > 0 && this.iScrollPosX2 > 0 && 
/* 621 */       Math.abs(this.iScrollPosX - this.iScrollPosX2) > 3) {
/* 622 */       this.fScrollNewMenuPosX = (this.iScrollPosX - this.iScrollPosX2) * 1.45F;
/* 623 */       this.scrollModeX = true;
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 628 */     resetScrollINFO();
/*     */   }
/*     */   
/*     */   private final void resetScrollINFO() {
/* 632 */     this.iScrollPosY = this.iScrollPosY2 = this.iScrollPosX = this.iScrollPosX2 = -1;
/*     */   }
/*     */   
/*     */   public final void stopScrolling() {
/* 636 */     resetScrollINFO();
/* 637 */     this.scrollModeY = this.scrollModeX = false;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void updatedButtonsWidth(int iStartPosX, int iMinWidth) {
/* 643 */     for (int i = 0; i < getMenuElementsSize(); i++) {
/* 644 */       iStartPosX += updateButtonWidth(i, iStartPosX, iMinWidth) + CFG.PADDING;
/*     */     }
/*     */     
/* 647 */     updateScrollable();
/*     */   }
/*     */   
/*     */   public final void updatedButtonsWidth_Padding(int iStartPosX, int iMinWidth, int iPadding) {
/* 651 */     for (int i = 0; i < getMenuElementsSize(); i++) {
/* 652 */       iStartPosX += updateButtonWidth(i, iStartPosX, iMinWidth) + iPadding;
/*     */     }
/*     */     
/* 655 */     updateScrollable();
/*     */   }
/*     */   
/*     */   public final void updatedButtonsWidthFromToID(int iStartButtonID, int iEndButtonID, int iStartPosX, int iMinWidth) {
/* 659 */     for (int i = iStartButtonID; i < iEndButtonID; i++) {
/* 660 */       iStartPosX += updateButtonWidth(i, iStartPosX, iMinWidth) + CFG.PADDING;
/*     */     }
/*     */     
/* 663 */     updateScrollable();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final int updateButtonWidth(int iButtonID, int iStartPosX, int iMinWidth) {
/* 673 */     if (getMenuElement(iButtonID).getTextWidth() + CFG.PADDING * 4 > iMinWidth) {
/* 674 */       getMenuElement(iButtonID).setWidth(getMenuElement(iButtonID).getTextWidth() + CFG.PADDING * 4);
/*     */     } else {
/* 676 */       getMenuElement(iButtonID).setWidth(iMinWidth);
/*     */     } 
/*     */     
/* 679 */     getMenuElement(iButtonID).setPosX(iStartPosX);
/*     */     
/* 681 */     updateScrollable();
/*     */     
/* 683 */     return getMenuElement(iButtonID).getWidth();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final int getMenuElementsSize() {
/* 690 */     return this.iMenuElementsSize;
/*     */   }
/*     */   
/*     */   public final MenuElement getMenuElement(int iID) {
/* 694 */     return this.menuElements.get(iID);
/*     */   }
/*     */   
/*     */   public final void setMenuElement(int iID, MenuElement nMenuElement) {
/* 698 */     this.menuElements.set(iID, null);
/* 699 */     this.menuElements.set(iID, nMenuElement);
/*     */   }
/*     */   
/*     */   public int getPosX() {
/* 703 */     return this.iPosX;
/*     */   }
/*     */   
/*     */   public void setPosX(int iPosX) {
/* 707 */     this.iPosX = iPosX;
/* 708 */     this.iMenuPosX = iPosX;
/* 709 */     updateMenuPosX(this.iMenuPosX);
/*     */   }
/*     */   
/*     */   public void setPosX_Just(int iPosX) {
/* 713 */     this.iPosX = iPosX;
/*     */   }
/*     */   
/*     */   public final void setPosX_Force(int iPosX) {
/* 717 */     this.iPosX = iPosX;
/* 718 */     this.iMenuPosX = iPosX;
/* 719 */     this.iNewMenuPositionX = iPosX;
/* 720 */     Game.menuManager.setUpdateSliderMenuPosX(false);
/*     */   }
/*     */   
/*     */   public int getPosY() {
/* 724 */     return this.iPosY;
/*     */   }
/*     */   
/*     */   public void setPosY(int iPosY) {
/* 728 */     this.iPosY = iPosY;
/* 729 */     this.iMenuPosY = iPosY;
/* 730 */     updateMenuPosY(this.iMenuPosY);
/*     */   }
/*     */   
/*     */   public void setPosY_Just(int iPosY) {
/* 734 */     this.iPosY = iPosY;
/*     */   }
/*     */   
/*     */   public int getWidth() {
/* 738 */     return this.iWidth;
/*     */   }
/*     */   
/*     */   public boolean setWidth(int iWidth) {
/* 742 */     if (iWidth < CFG.GAME_WIDTH) {
/* 743 */       if (iWidth < getMinWidth()) {
/* 744 */         this.iWidth = getMinWidth();
/*     */       } else {
/* 746 */         this.iWidth = iWidth;
/*     */         
/* 748 */         return true;
/*     */       } 
/*     */     } else {
/*     */       
/* 752 */       this.iWidth = CFG.GAME_WIDTH;
/* 753 */       return true;
/*     */     } 
/*     */     
/* 756 */     return false;
/*     */   }
/*     */   
/*     */   public boolean setWidth_Resize(int iWidth) {
/* 760 */     if (iWidth < CFG.GAME_WIDTH) {
/* 761 */       if (iWidth < getMinWidth()) {
/* 762 */         iWidth = getMinWidth();
/* 763 */         setPosX(getPosX() + this.iWidth - iWidth);
/*     */         
/* 765 */         this.iWidth = iWidth;
/* 766 */         return false;
/*     */       } 
/* 768 */       setPosX(getPosX() + this.iWidth - iWidth);
/* 769 */       this.iWidth = iWidth;
/* 770 */       return true;
/*     */     } 
/*     */ 
/*     */     
/* 774 */     setPosX(getPosX() + this.iWidth - iWidth);
/* 775 */     this.iWidth = CFG.GAME_WIDTH;
/* 776 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public final int getMinWidth() {
/*     */     try {
/* 782 */       return CFG.BUTTON_HEIGHT;
/* 783 */     } catch (Exception ex) {
/* 784 */       return CFG.BUTTON_HEIGHT;
/*     */     } 
/*     */   }
/*     */   
/*     */   public int getHeight() {
/* 789 */     return this.iHeight;
/*     */   }
/*     */   
/*     */   public void setHeight(int iHeight) {
/* 793 */     this.iHeight = iHeight;
/*     */     
/* 795 */     if (iHeight < getMinHeight()) {
/* 796 */       this.iHeight = getMinHeight();
/*     */     }
/*     */     
/* 799 */     if (iHeight + getPosY() + ((this.menuTitle != null) ? this.menuTitle.getHeight() : 0) >= CFG.GAME_HEIGHT) {
/* 800 */       this.iHeight = CFG.GAME_HEIGHT - getPosY() + ((this.menuTitle != null) ? this.menuTitle.getHeight() : 0);
/*     */     }
/*     */     
/* 803 */     updateScrollable();
/*     */   }
/*     */   
/*     */   public final int getMinHeight() {
/* 807 */     return CFG.PADDING + CFG.BUTTON_HEIGHT;
/*     */   }
/*     */   
/*     */   public final MenuTitle getTitle() {
/* 811 */     return this.menuTitle;
/*     */   }
/*     */   
/*     */   public final boolean getScrollableY() {
/* 815 */     return this.scrollableY;
/*     */   }
/*     */   
/*     */   public final void setMenuPosY(int iMenuPosY) {
/* 819 */     updateMenuPosY(iMenuPosY);
/*     */   }
/*     */   
/*     */   public int getMenuPosY() {
/* 823 */     return this.iMenuPosY;
/*     */   }
/*     */   
/*     */   public final int getNewMenuPosY() {
/* 827 */     return this.iNewMenuPositionY;
/*     */   }
/*     */   
/*     */   public final int getNewMenuPosX() {
/* 831 */     return this.iNewMenuPositionX;
/*     */   }
/*     */   
/*     */   public final boolean getScrollableX() {
/* 835 */     return this.scrollableX;
/*     */   }
/*     */   
/*     */   public final void setMenuPosX(int iMenuPosX) {
/* 839 */     updateMenuPosX(iMenuPosX);
/*     */   }
/*     */   
/*     */   public int getMenuPosX() {
/* 843 */     return this.iMenuPosX;
/*     */   }
/*     */   
/*     */   public boolean getVisible() {
/* 847 */     return this.visible;
/*     */   }
/*     */   
/*     */   public void setVisible(boolean visible) {
/* 851 */     this.visible = visible;
/*     */   }
/*     */   
/*     */   public final boolean getCloseable() {
/* 855 */     return this.closeable;
/*     */   }
/*     */   
/*     */   public final boolean getMoveable() {
/* 859 */     return (this.menuTitle == null) ? false : this.menuTitle.getMoveable();
/*     */   }
/*     */   
/*     */   public final boolean getResizable() {
/* 863 */     return (this.menuTitle == null) ? false : this.menuTitle.getResizable();
/*     */   }
/*     */   
/*     */   public final void setScrollPosY(int iScrollPosY) {
/* 867 */     this.iScrollPosY2 = this.iScrollPosY;
/* 868 */     this.iScrollPosY = iScrollPosY;
/*     */   }
/*     */   
/*     */   public final int getScrollPosY() {
/* 872 */     return this.iScrollPosY;
/*     */   }
/*     */   
/*     */   public final void setScrollPosX(int iScrollPosX) {
/* 876 */     this.iScrollPosX2 = this.iScrollPosX;
/* 877 */     this.iScrollPosX = iScrollPosX;
/*     */   }
/*     */   
/*     */   public final boolean getScrollModeY() {
/* 881 */     return this.scrollModeY;
/*     */   }
/*     */   
/*     */   public final boolean getLockHoverOverMenuBackground() {
/* 885 */     return this.lockHoverOverMenuBackground;
/*     */   }
/*     */   public void disableButtons() {}
/*     */   
/*     */   public void closeMenu() {}
/*     */   
/*     */   public void dispose() {
/* 892 */     for (int i = 0; i < getMenuElementsSize(); i++)
/* 893 */       getMenuElement(i).dispose(); 
/*     */   }
/*     */   
/*     */   static interface MenuClose {
/*     */     int getCloseMenu_PosX();
/*     */     
/*     */     int getCloseMenu_PosY();
/*     */     
/*     */     int getCloseMenu_Width();
/*     */     
/*     */     int getCloseMenu_Height();
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu\Menu.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */