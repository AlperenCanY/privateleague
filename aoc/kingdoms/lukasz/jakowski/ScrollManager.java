/*     */ package aoc.kingdoms.lukasz.jakowski;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ 
/*     */ public class ScrollManager
/*     */ {
/*     */   private static final int DEFAULT_SCROLL = 15;
/*   8 */   private static int iScroll = 15;
/*   9 */   private static long lScrollTime = 0L;
/*     */   
/*     */   public static final boolean scrolled(int amount) {
/*     */     try {
/*  13 */       int isAnyScrollableMenuHovered = Game.hoverManager.getHoveredMenuID_Scroll(Touch.getMousePosX(), Touch.getMousePosY());
/*     */       
/*  15 */       if (getIsScrollable_Hovered_MenuElement()) {
/*  16 */         updateScroll();
/*  17 */         scrollHoveredMenuElement(-iScroll * amount);
/*     */       }
/*  19 */       else if (isAnyScrollableMenuHovered >= 0) {
/*  20 */         if (getIsScrollableY_MenuHovered(isAnyScrollableMenuHovered)) {
/*  21 */           updateScroll();
/*  22 */           scrollHoveredMenu_Y(isAnyScrollableMenuHovered, -iScroll * amount);
/*     */         }
/*  24 */         else if (getIsScrollableX_MenuHovered(isAnyScrollableMenuHovered)) {
/*  25 */           updateScroll();
/*  26 */           scrollHoveredMenu_X(isAnyScrollableMenuHovered, -iScroll * amount);
/*     */ 
/*     */ 
/*     */ 
/*     */         
/*     */         }
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*     */       }
/*  37 */       else if (Game.hoverManager.hoverActiveSliderMenuID < 0 && Game.hoverManager.hoverActiveMenuElementID < 0) {
/*  38 */         Game.mapTouchManager.Scroll(amount);
/*     */       } 
/*     */ 
/*     */       
/*  42 */       Game.soundsManager.playHover();
/*  43 */     } catch (Exception ex) {
/*  44 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */     
/*  47 */     return true;
/*     */   }
/*     */   
/*     */   protected static final void updateScroll() {
/*  51 */     if (lScrollTime + 50L > CFG.currentTimeMillis) {
/*  52 */       lScrollTime = CFG.currentTimeMillis;
/*  53 */       iScroll += (int)(iScroll * 1.2F);
/*     */       
/*  55 */       if (iScroll > 75) {
/*  56 */         iScroll = 75;
/*     */       }
/*     */     } else {
/*     */       
/*  60 */       lScrollTime = CFG.currentTimeMillis;
/*  61 */       iScroll = 15;
/*     */     } 
/*     */   }
/*     */   
/*     */   protected static final void updateHoveredMenuElement_Hover(int nPosX, int nPosY) {
/*     */     try {
/*  67 */       if (Game.hoverManager.hoverActiveSliderMenuID >= 0 && Game.hoverManager.hoverActiveMenuElementID >= 0) {
/*  68 */         ((Menu)Game.menuManager.getActiveMenu().get(Game.hoverManager.hoverActiveSliderMenuID)).getMenuElement(Game.hoverManager.hoverActiveMenuElementID).updateHover(nPosX, nPosY, ((Menu)Game.menuManager.getActiveMenu().get(Game.hoverManager.hoverActiveSliderMenuID)).getMenuPosX(), ((Menu)Game.menuManager.getActiveMenu().get(Game.hoverManager.hoverActiveSliderMenuID)).getMenuPosY());
/*     */       }
/*  70 */     } catch (IndexOutOfBoundsException ex) {
/*     */       
/*  72 */       CFG.exceptionStack(ex);
/*     */     }
/*  74 */     catch (NullPointerException ex) {
/*     */       
/*  76 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected static final boolean getIsScrollableX_MenuHovered(int menuID) {
/*     */     try {
/*  86 */       return ((Menu)Game.menuManager.getActiveMenu().get(menuID)).getScrollableX();
/*  87 */     } catch (IndexOutOfBoundsException ex) {
/*  88 */       return false;
/*  89 */     } catch (NullPointerException ex) {
/*  90 */       return false;
/*     */     } 
/*     */   }
/*     */   
/*     */   protected static final void scrollHoveredMenu_X(int menuID, int nChange) {
/*     */     try {
/*  96 */       ((Menu)Game.menuManager.getActiveMenu().get(menuID)).stopScrolling();
/*  97 */       ((Menu)Game.menuManager.getActiveMenu().get(menuID)).updateMenuPosX(((Menu)Game.menuManager.getActiveMenu().get(menuID)).getNewMenuPosX() + nChange);
/*     */       
/*  99 */       Game.hoverManager.actionMove_Hover(Touch.getMousePosX(), Touch.getMousePosY(), true);
/* 100 */     } catch (IndexOutOfBoundsException ex) {
/*     */       
/* 102 */       CFG.exceptionStack(ex);
/*     */     }
/* 104 */     catch (NullPointerException ex) {
/*     */       
/* 106 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   protected static final boolean getIsScrollableY_MenuHovered(int menuID) {
/*     */     try {
/* 113 */       return ((Menu)Game.menuManager.getActiveMenu().get(menuID)).getScrollableY();
/* 114 */     } catch (IndexOutOfBoundsException ex) {
/* 115 */       return false;
/* 116 */     } catch (NullPointerException ex) {
/* 117 */       return false;
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   protected static final void scrollHoveredMenu_Y(int menuID, int nChange) {
/*     */     try {
/* 124 */       ((Menu)Game.menuManager.getActiveMenu().get(menuID)).stopScrolling();
/* 125 */       ((Menu)Game.menuManager.getActiveMenu().get(menuID)).updateMenuPosY(((Menu)Game.menuManager.getActiveMenu().get(menuID)).getNewMenuPosY() + nChange);
/*     */       
/* 127 */       Game.hoverManager.actionMove_Hover(Touch.getMousePosX(), Touch.getMousePosY(), true);
/* 128 */     } catch (IndexOutOfBoundsException ex) {
/*     */       
/* 130 */       CFG.exceptionStack(ex);
/*     */     }
/* 132 */     catch (NullPointerException ex) {
/*     */       
/* 134 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected static final boolean getIsScrollable_Hovered_MenuElement() {
/*     */     try {
/* 144 */       return ((Menu)Game.menuManager.getActiveMenu().get(Game.hoverManager.hoverActiveSliderMenuID)).getMenuElement(Game.hoverManager.hoverActiveMenuElementID).getScrollable();
/* 145 */     } catch (IndexOutOfBoundsException ex) {
/* 146 */       return false;
/* 147 */     } catch (NullPointerException ex) {
/* 148 */       return false;
/*     */     } 
/*     */   }
/*     */   
/*     */   protected static final void scrollHoveredMenuElement(int nChange) {
/*     */     try {
/* 154 */       ((Menu)Game.menuManager.getActiveMenu().get(Game.hoverManager.hoverActiveSliderMenuID)).getMenuElement(Game.hoverManager.hoverActiveMenuElementID).scrollByWheel(nChange);
/* 155 */     } catch (Exception ex) {
/* 156 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\ScrollManager.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */