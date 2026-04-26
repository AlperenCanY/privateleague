/*     */ package aoc.kingdoms.lukasz.menu;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.map.province.ProvinceDraw;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menusInGame.InGame;
/*     */ import aoc.kingdoms.lukasz.textures.Image;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import com.badlogic.gdx.utils.GdxRuntimeException;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class HoverManager
/*     */ {
/*  19 */   public int hoverActiveSliderMenuID = -1;
/*  20 */   public int hoverActiveMenuElementID = -1;
/*     */   
/*  22 */   public int hoverActiveMenuTitleID = -1;
/*     */   
/*     */   public boolean hoverActiveMenuTitleCloseHovered = false;
/*  25 */   public static long hoverTime = 0L;
/*     */   
/*  27 */   protected static long hoverMobileTime = 0L;
/*  28 */   public static int HOVER_MOBILE_TIME_VISIBLE = 25000;
/*     */   
/*  30 */   public List<Image> lHoverLoadedTemporaryImages = new ArrayList<>();
/*     */ 
/*     */ 
/*     */   
/*     */   public final void rebuildHoverAfterRebuildMenu() {
/*     */     try {
/*  36 */       if (this.hoverActiveSliderMenuID >= 0 && this.hoverActiveMenuElementID >= 0) {
/*  37 */         ((Menu)Game.menuManager.getActiveMenu().get(this.hoverActiveSliderMenuID)).getMenuElement(this.hoverActiveMenuElementID).setIsHovered(true);
/*  38 */         ((Menu)Game.menuManager.getActiveMenu().get(this.hoverActiveSliderMenuID)).getMenuElement(this.hoverActiveMenuElementID).buildElementHover();
/*     */       } 
/*  40 */     } catch (Exception exception) {}
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void updateHoveredFlag() {
/*     */     try {
/*  49 */       if (this.hoverActiveSliderMenuID >= 0 && this.hoverActiveMenuElementID >= 0) {
/*  50 */         if (((Menu)Game.menuManager.getActiveMenu().get(this.hoverActiveSliderMenuID)).getMenuElement(this.hoverActiveMenuElementID).getTypeOfElement() != MenuElement_Type.BUTTON_FLAG) {
/*  51 */           ProvinceDraw.drawProvincesCiv_HoveredFlagID = 0;
/*     */         }
/*     */       } else {
/*     */         
/*  55 */         ProvinceDraw.drawProvincesCiv_HoveredFlagID = 0;
/*     */       } 
/*  57 */     } catch (Exception ex) {
/*  58 */       ProvinceDraw.drawProvincesCiv_HoveredFlagID = 0;
/*  59 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void updateHoveredElement() {
/*  66 */     if (this.hoverActiveSliderMenuID >= 0 && this.hoverActiveMenuElementID >= 0) {
/*     */       try {
/*  68 */         if (((Menu)Game.menuManager.getActiveMenu().get(this.hoverActiveSliderMenuID)).getVisible() && ((Menu)Game.menuManager
/*  69 */           .getActiveMenu().get(this.hoverActiveSliderMenuID)).getMenuElement(this.hoverActiveMenuElementID).getTypeOfElement() != MenuElement_Type.TRANSPARENT_BACKGROUND)
/*     */         {
/*  71 */           ((Menu)Game.menuManager.getActiveMenu().get(this.hoverActiveSliderMenuID)).getMenuElement(this.hoverActiveMenuElementID).updateHovered();
/*     */         }
/*  73 */       } catch (Exception exception) {}
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final boolean actionMove_Hover(int nPosX, int nPosY, boolean updateHoveredElementAfterScrollingTheMenu) {
/*  82 */     if (Game.menuManager.getInGame() && InGame.ONLY_MAP_MODE) {
/*  83 */       return false;
/*     */     }
/*     */     
/*     */     try {
/*  87 */       if (Game.menuManager.dialogMenu.getVisible()) {
/*  88 */         resetHoverActive_Menu();
/*  89 */         return true;
/*     */       } 
/*     */       
/*  92 */       this.hoverActiveMenuTitleID = -1;
/*  93 */       this.hoverActiveMenuTitleCloseHovered = false;
/*     */       
/*  95 */       if (this.hoverActiveSliderMenuID >= 0 && this.hoverActiveMenuElementID >= 0) {
/*     */         try {
/*  97 */           if (((Menu)Game.menuManager.getActiveMenu().get(this.hoverActiveSliderMenuID)).getVisible() && ((Menu)Game.menuManager
/*  98 */             .getActiveMenu().get(this.hoverActiveSliderMenuID)).getMenuElement(this.hoverActiveMenuElementID).getTypeOfElement() != MenuElement_Type.TRANSPARENT_BACKGROUND) {
/*     */             
/* 100 */             if (((Menu)Game.menuManager.getActiveMenu().get(this.hoverActiveSliderMenuID)).getMenuElement(this.hoverActiveMenuElementID).getClickable() && nPosX >= ((Menu)Game.menuManager
/* 101 */               .getActiveMenu().get(this.hoverActiveSliderMenuID)).getMenuElement(this.hoverActiveMenuElementID).getPosX() + ((Menu)Game.menuManager.getActiveMenu().get(this.hoverActiveSliderMenuID)).getMenuPosX() && nPosX <= ((Menu)Game.menuManager
/* 102 */               .getActiveMenu().get(this.hoverActiveSliderMenuID)).getMenuElement(this.hoverActiveMenuElementID).getPosX() + ((Menu)Game.menuManager.getActiveMenu().get(this.hoverActiveSliderMenuID)).getMenuPosX() + ((Menu)Game.menuManager.getActiveMenu().get(this.hoverActiveSliderMenuID)).getMenuElement(this.hoverActiveMenuElementID).getWidth() && nPosY >= ((Menu)Game.menuManager
/* 103 */               .getActiveMenu().get(this.hoverActiveSliderMenuID)).getMenuElement(this.hoverActiveMenuElementID).getPosY() + ((Menu)Game.menuManager.getActiveMenu().get(this.hoverActiveSliderMenuID)).getMenuPosY() && nPosY <= ((Menu)Game.menuManager
/* 104 */               .getActiveMenu().get(this.hoverActiveSliderMenuID)).getMenuElement(this.hoverActiveMenuElementID).getPosY() + ((Menu)Game.menuManager.getActiveMenu().get(this.hoverActiveSliderMenuID)).getMenuElement(this.hoverActiveMenuElementID).getHeight() + ((Menu)Game.menuManager.getActiveMenu().get(this.hoverActiveSliderMenuID)).getMenuPosY())
/*     */             {
/* 106 */               return true;
/*     */             }
/*     */           } else {
/*     */             
/* 110 */             resetHoverActive_Menu();
/*     */           } 
/* 112 */         } catch (Exception ex) {
/* 113 */           resetHoverActive_Menu();
/*     */         } 
/*     */       }
/*     */ 
/*     */ 
/*     */       
/*     */       try {
/* 120 */         for (int i = 0; i < Game.menuManager.getActiveMenu().size(); i++) {
/* 121 */           if (((Menu)Game.menuManager.getActiveMenu().get(Game.menuManager.getActiveOrder(i))).getVisible()) {
/* 122 */             if (nPosX >= ((Menu)Game.menuManager.getActiveMenu().get(Game.menuManager.getActiveOrder(i))).getPosX() && nPosX <= ((Menu)Game.menuManager
/* 123 */               .getActiveMenu().get(Game.menuManager.getActiveOrder(i))).getPosX() + ((Menu)Game.menuManager.getActiveMenu().get(Game.menuManager.getActiveOrder(i))).getWidth() && nPosY >= ((Menu)Game.menuManager
/* 124 */               .getActiveMenu().get(Game.menuManager.getActiveOrder(i))).getPosY() && nPosY <= ((Menu)Game.menuManager
/* 125 */               .getActiveMenu().get(Game.menuManager.getActiveOrder(i))).getPosY() + ((Menu)Game.menuManager.getActiveMenu().get(Game.menuManager.getActiveOrder(i))).getHeight())
/*     */             {
/* 127 */               for (int j = 0; j < ((Menu)Game.menuManager.getActiveMenu().get(Game.menuManager.getActiveOrder(i))).getMenuElementsSize(); j++) {
/* 128 */                 if (((Menu)Game.menuManager.getActiveMenu().get(Game.menuManager.getActiveOrder(i))).getMenuElement(j).getVisible() && ((Menu)Game.menuManager.getActiveMenu().get(Game.menuManager.getActiveOrder(i))).getMenuElement(j).canBeHovered() && 
/* 129 */                   nPosX >= ((Menu)Game.menuManager.getActiveMenu().get(Game.menuManager.getActiveOrder(i))).getMenuElement(j).getPosX() + ((Menu)Game.menuManager.getActiveMenu().get(Game.menuManager.getActiveOrder(i))).getMenuPosX() && nPosX <= ((Menu)Game.menuManager
/* 130 */                   .getActiveMenu().get(Game.menuManager.getActiveOrder(i))).getMenuElement(j).getPosX() + ((Menu)Game.menuManager.getActiveMenu().get(Game.menuManager.getActiveOrder(i))).getMenuPosX() + ((Menu)Game.menuManager.getActiveMenu().get(Game.menuManager.getActiveOrder(i))).getMenuElement(j).getWidth() && nPosY >= ((Menu)Game.menuManager
/* 131 */                   .getActiveMenu().get(Game.menuManager.getActiveOrder(i))).getMenuElement(j).getPosY() + ((Menu)Game.menuManager.getActiveMenu().get(Game.menuManager.getActiveOrder(i))).getMenuPosY() && nPosY <= ((Menu)Game.menuManager
/* 132 */                   .getActiveMenu().get(Game.menuManager.getActiveOrder(i))).getMenuElement(j).getPosY() + ((Menu)Game.menuManager.getActiveMenu().get(Game.menuManager.getActiveOrder(i))).getMenuElement(j).getHeight() + ((Menu)Game.menuManager.getActiveMenu().get(Game.menuManager.getActiveOrder(i))).getMenuPosY()) {
/*     */                   
/* 134 */                   if (this.hoverActiveSliderMenuID != Game.menuManager.getActiveOrder(i) || this.hoverActiveMenuElementID != j) {
/* 135 */                     if (this.hoverActiveMenuElementID >= 0 && this.hoverActiveSliderMenuID >= 0) {
/* 136 */                       resetHoverActive_Menu();
/*     */                     } else {
/*     */                       
/* 139 */                       MenuElement_Hover.resetAnimation();
/*     */                     } 
/*     */                     
/* 142 */                     this.hoverActiveSliderMenuID = Game.menuManager.getActiveOrder(i);
/* 143 */                     this.hoverActiveMenuElementID = j;
/*     */                     
/* 145 */                     hoverTime = CFG.currentTimeMillis;
/*     */                     
/* 147 */                     ((Menu)Game.menuManager.getActiveMenu().get(this.hoverActiveSliderMenuID)).getMenuElement(this.hoverActiveMenuElementID).setIsHovered(true);
/* 148 */                     ((Menu)Game.menuManager.getActiveMenu().get(this.hoverActiveSliderMenuID)).getMenuElement(this.hoverActiveMenuElementID).buildElementHover();
/*     */                     
/* 150 */                     updateHoveredFlag();
/*     */                     
/* 152 */                     if (((Menu)Game.menuManager.getActiveMenu().get(this.hoverActiveSliderMenuID)).getMenuElement(this.hoverActiveMenuElementID).playSFX_Hovered())
/*     */                     {
/*     */                       
/* 155 */                       Game.soundsManager.playHover();
/*     */                     }
/*     */                   } 
/*     */                   
/* 159 */                   return true;
/*     */                 } 
/*     */               } 
/*     */ 
/*     */               
/* 164 */               if (((Menu)Game.menuManager.getActiveMenu().get(Game.menuManager.getActiveOrder(i))).getLockHoverOverMenuBackground())
/*     */               {
/* 166 */                 resetHoverActive_Menu();
/* 167 */                 return true;
/*     */               }
/*     */             
/*     */             }
/* 171 */             else if (((Menu)Game.menuManager.getActiveMenu().get(Game.menuManager.getActiveOrder(i))).getTitle() != null && 
/* 172 */               nPosX >= ((Menu)Game.menuManager.getActiveMenu().get(Game.menuManager.getActiveOrder(i))).getPosX() && nPosX <= ((Menu)Game.menuManager
/* 173 */               .getActiveMenu().get(Game.menuManager.getActiveOrder(i))).getPosX() + ((Menu)Game.menuManager.getActiveMenu().get(Game.menuManager.getActiveOrder(i))).getWidth() && nPosY >= ((Menu)Game.menuManager
/* 174 */               .getActiveMenu().get(Game.menuManager.getActiveOrder(i))).getPosY() - ((Menu)Game.menuManager.getActiveMenu().get(Game.menuManager.getActiveOrder(i))).getTitle().getHeight() && nPosY <= ((Menu)Game.menuManager
/* 175 */               .getActiveMenu().get(Game.menuManager.getActiveOrder(i))).getPosY())
/*     */             {
/* 177 */               if (((Menu)Game.menuManager.getActiveMenu().get(Game.menuManager.getActiveOrder(i))).getCloseable() && 
/* 178 */                 nPosX >= ((Menu)Game.menuManager.getActiveMenu().get(Game.menuManager.getActiveOrder(i))).menuClose.getCloseMenu_PosX() && nPosX <= ((Menu)Game.menuManager
/* 179 */                 .getActiveMenu().get(Game.menuManager.getActiveOrder(i))).menuClose.getCloseMenu_PosX() + ((Menu)Game.menuManager.getActiveMenu().get(Game.menuManager.getActiveOrder(i))).menuClose.getCloseMenu_Width() && 
/* 180 */                 nPosY >= ((Menu)Game.menuManager.getActiveMenu().get(Game.menuManager.getActiveOrder(i))).menuClose.getCloseMenu_PosY() && nPosY <= ((Menu)Game.menuManager
/* 181 */                 .getActiveMenu().get(Game.menuManager.getActiveOrder(i))).menuClose.getCloseMenu_PosY() + ((Menu)Game.menuManager.getActiveMenu().get(Game.menuManager.getActiveOrder(i))).menuClose.getCloseMenu_Height())
/*     */               {
/* 183 */                 this.hoverActiveMenuTitleCloseHovered = true;
/*     */               }
/*     */ 
/*     */ 
/*     */               
/* 188 */               resetHoverActive_Menu();
/*     */               
/* 190 */               this.hoverActiveMenuTitleID = Game.menuManager.getActiveOrder(i);
/* 191 */               return true;
/*     */             }
/*     */           
/*     */           }
/*     */         } 
/* 196 */       } catch (IndexOutOfBoundsException ex) {
/*     */         
/* 198 */         CFG.exceptionStack(ex);
/*     */       } 
/*     */ 
/*     */       
/* 202 */       resetHoverActive_Menu();
/* 203 */     } catch (GdxRuntimeException ex) {
/*     */       
/* 205 */       CFG.exceptionStack((Throwable)ex);
/*     */     }
/* 207 */     catch (NullPointerException ex) {
/*     */       
/* 209 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */ 
/*     */     
/* 213 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final int getHoveredMenuID_Scroll(int nPosX, int nPosY) {
/*     */     try {
/* 220 */       for (int i = 0; i < Game.menuManager.getActiveMenu().size(); i++) {
/* 221 */         if (((Menu)Game.menuManager.getActiveMenu().get(Game.menuManager.getActiveOrder(i))).getVisible()) {
/* 222 */           if (nPosX >= ((Menu)Game.menuManager.getActiveMenu().get(Game.menuManager.getActiveOrder(i))).getPosX() && nPosX <= ((Menu)Game.menuManager
/* 223 */             .getActiveMenu().get(Game.menuManager.getActiveOrder(i))).getPosX() + ((Menu)Game.menuManager.getActiveMenu().get(Game.menuManager.getActiveOrder(i))).getWidth() && nPosY >= ((Menu)Game.menuManager
/* 224 */             .getActiveMenu().get(Game.menuManager.getActiveOrder(i))).getPosY() && nPosY <= ((Menu)Game.menuManager
/* 225 */             .getActiveMenu().get(Game.menuManager.getActiveOrder(i))).getPosY() + ((Menu)Game.menuManager.getActiveMenu().get(Game.menuManager.getActiveOrder(i))).getHeight())
/*     */           {
/* 227 */             if (((Menu)Game.menuManager.getActiveMenu().get(Game.menuManager.getActiveOrder(i))).getScrollableX() || ((Menu)Game.menuManager.getActiveMenu().get(Game.menuManager.getActiveOrder(i))).getScrollableY()) {
/* 228 */               return Game.menuManager.getActiveOrder(i);
/*     */             
/*     */             }
/*     */           }
/* 232 */           else if (((Menu)Game.menuManager.getActiveMenu().get(Game.menuManager.getActiveOrder(i))).getTitle() != null && 
/* 233 */             nPosX >= ((Menu)Game.menuManager.getActiveMenu().get(Game.menuManager.getActiveOrder(i))).getPosX() && nPosX <= ((Menu)Game.menuManager
/* 234 */             .getActiveMenu().get(Game.menuManager.getActiveOrder(i))).getPosX() + ((Menu)Game.menuManager.getActiveMenu().get(Game.menuManager.getActiveOrder(i))).getWidth() && nPosY >= ((Menu)Game.menuManager
/* 235 */             .getActiveMenu().get(Game.menuManager.getActiveOrder(i))).getPosY() - ((Menu)Game.menuManager.getActiveMenu().get(Game.menuManager.getActiveOrder(i))).getTitle().getHeight() && nPosY <= ((Menu)Game.menuManager
/* 236 */             .getActiveMenu().get(Game.menuManager.getActiveOrder(i))).getPosY())
/*     */           {
/* 238 */             return -1;
/*     */           }
/*     */         
/*     */         }
/*     */       } 
/* 243 */     } catch (IndexOutOfBoundsException ex) {
/*     */       
/* 245 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */ 
/*     */     
/* 249 */     return -1;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void udpateMobile() {
/* 255 */     if (CFG.isAndroid && 
/* 256 */       getMenuElementHover_IsInView() && hoverMobileTime < CFG.currentTimeMillis - HOVER_MOBILE_TIME_VISIBLE) {
/* 257 */       resetHoverActive_Menu();
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public final void updateHoveredMenuElement_Hover(int nPosX, int nPosY) {
/*     */     try {
/* 264 */       if (this.hoverActiveSliderMenuID >= 0 && this.hoverActiveMenuElementID >= 0) {
/* 265 */         ((Menu)Game.menuManager.getActiveMenu().get(this.hoverActiveSliderMenuID)).getMenuElement(this.hoverActiveMenuElementID).updateHover(nPosX, nPosY, ((Menu)Game.menuManager.getActiveMenu().get(this.hoverActiveSliderMenuID)).getMenuPosX(), ((Menu)Game.menuManager.getActiveMenu().get(this.hoverActiveSliderMenuID)).getMenuPosY());
/*     */       }
/* 267 */     } catch (IndexOutOfBoundsException ex) {
/*     */       
/* 269 */       CFG.exceptionStack(ex);
/*     */     }
/* 271 */     catch (NullPointerException ex) {
/*     */       
/* 273 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   protected final void updateElementHover_Animation() {
/* 279 */     if (MenuElement_Hover.ANIMATION_ALPHA < 1.0F) {
/* 280 */       MenuElement_Hover.ANIMATION_ALPHA += (float)(CFG.currentTimeMillis - MenuElement_Hover.ANIMATION_TIME) / MenuElement_Hover.ANIMATION_INTERVAL;
/*     */       
/* 282 */       MenuElement_Hover.ANIMATION_PADDING = (CFG.PADDING * 2) - (CFG.PADDING * 2) * MenuElement_Hover.ANIMATION_ALPHA * 1.65F;
/*     */       
/* 284 */       if (MenuElement_Hover.ANIMATION_PADDING < 0.0F) {
/* 285 */         MenuElement_Hover.ANIMATION_PADDING = 0.0F;
/*     */       }
/*     */       
/* 288 */       if (MenuElement_Hover.ANIMATION_ALPHA > 1.0F) {
/* 289 */         MenuElement_Hover.ANIMATION_ALPHA = 1.0F;
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected final boolean isSomethingHovered() {
/*     */     try {
/* 298 */       return (this.hoverActiveMenuElementID >= 0 && this.hoverActiveSliderMenuID >= 0 && (((Menu)Game.menuManager.getActiveMenu().get(this.hoverActiveSliderMenuID)).getMenuElement(this.hoverActiveMenuElementID)).menuElementHover != null);
/* 299 */     } catch (IndexOutOfBoundsException ex) {
/* 300 */       return false;
/* 301 */     } catch (NullPointerException ex) {
/* 302 */       return false;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected final boolean getMenuElementHover_IsInView() {
/*     */     try {
/* 310 */       if (Game.hoverManager.hoverActiveSliderMenuID >= 0 && Game.hoverManager.hoverActiveMenuElementID >= 0 && !((Menu)Game.menuManager.getActiveMenu().get(Game.hoverManager.hoverActiveSliderMenuID)).getMenuElement(Game.hoverManager.hoverActiveMenuElementID).getMenuElement_Hover_IsNull()) {
/* 311 */         return true;
/*     */       }
/* 313 */     } catch (IndexOutOfBoundsException ex) {
/*     */       
/* 315 */       CFG.exceptionStack(ex);
/*     */     }
/* 317 */     catch (NullPointerException ex) {
/*     */       
/* 319 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */ 
/*     */     
/* 323 */     return false;
/*     */   }
/*     */   
/*     */   public final void resetHoverActive_Menu() {
/*     */     try {
/* 328 */       if (this.hoverActiveSliderMenuID >= 0 && this.hoverActiveMenuElementID >= 0) {
/* 329 */         ((Menu)Game.menuManager.getActiveMenu().get(this.hoverActiveSliderMenuID)).getMenuElement(this.hoverActiveMenuElementID).setIsHovered(false);
/* 330 */         ((Menu)Game.menuManager.getActiveMenu().get(this.hoverActiveSliderMenuID)).getMenuElement(this.hoverActiveMenuElementID).resetElementHover();
/*     */         
/* 332 */         this.hoverActiveSliderMenuID = -1;
/* 333 */         this.hoverActiveMenuElementID = -1;
/*     */         
/* 335 */         this.hoverActiveMenuTitleID = -1;
/*     */         
/* 337 */         updateHoveredFlag();
/*     */         
/* 339 */         for (int i = this.lHoverLoadedTemporaryImages.size() - 1; i >= 0; i--) {
/* 340 */           ((Image)this.lHoverLoadedTemporaryImages.get(i)).dispose();
/* 341 */           this.lHoverLoadedTemporaryImages.remove(i);
/*     */         } 
/*     */         
/*     */         return;
/*     */       } 
/* 346 */     } catch (Exception exception) {}
/*     */ 
/*     */ 
/*     */     
/* 350 */     this.hoverActiveSliderMenuID = -1;
/* 351 */     this.hoverActiveMenuElementID = -1;
/*     */     
/* 353 */     this.hoverActiveMenuTitleID = -1;
/*     */   }
/*     */   
/*     */   public final void resetHoverActive_Menu_Force() {
/* 357 */     this.hoverActiveSliderMenuID = -1;
/* 358 */     this.hoverActiveMenuElementID = -1;
/*     */     
/* 360 */     this.hoverActiveMenuTitleID = -1;
/*     */     
/* 362 */     updateHoveredFlag();
/*     */     
/*     */     try {
/* 365 */       for (int i = this.lHoverLoadedTemporaryImages.size() - 1; i >= 0; i--) {
/* 366 */         ((Image)this.lHoverLoadedTemporaryImages.get(i)).dispose();
/* 367 */         this.lHoverLoadedTemporaryImages.remove(i);
/*     */       } 
/* 369 */     } catch (Exception ex) {
/* 370 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */   
/*     */   public final int loadHoverLoadedTemporaryImage(String sFile) {
/*     */     try {
/* 376 */       this.lHoverLoadedTemporaryImages.add(new Image(ImageManager.loadTexture(sFile)));
/*     */       
/* 378 */       return Math.max(0, this.lHoverLoadedTemporaryImages.size() - 1);
/* 379 */     } catch (GdxRuntimeException ex) {
/* 380 */       this.lHoverLoadedTemporaryImages.add(new Image(ImageManager.loadTexture("gfx/imageNotFound.png")));
/*     */       
/* 382 */       return Math.max(0, this.lHoverLoadedTemporaryImages.size() - 1);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu\HoverManager.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */