/*     */ package aoc.kingdoms.lukasz.menu_element;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.jakowski.Touch;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class MenuElement
/*     */ {
/*     */   protected MenuElement_Type typeOfElement;
/*     */   private int iPosX;
/*     */   private int iPosY;
/*     */   private int iWidth;
/*     */   private int iHeight;
/*     */   private boolean isClickable = true;
/*     */   private boolean isVisible = true;
/*     */   private boolean isInView = false;
/*     */   private boolean isHovered = false;
/*  27 */   protected int iCurrent = 0;
/*     */   
/*  29 */   protected int fontID = 0;
/*     */   
/*     */   public MenuElement_Hover menuElementHover;
/*     */ 
/*     */   
/*     */   public void buildElementHover() {}
/*     */   
/*     */   public void resetElementHover() {
/*  37 */     this.menuElementHover = null;
/*     */   }
/*     */   
/*     */   public void drawMenuElementHover(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/*  41 */     if (this.menuElementHover != null) {
/*  42 */       if (CFG.isAndroid) {
/*  43 */         this.menuElementHover.drawAlwaysOver_Mobile(oSB, Touch.getMousePosX(), Touch.getMousePosY() - Renderer.getHover_ExtraPosY());
/*     */       } else {
/*     */         
/*  46 */         this.menuElementHover.draw(oSB, Touch.getMousePosX() + Renderer.getHover_ExtraPosX(), Touch.getMousePosY() + Renderer.getHover_ExtraPosY());
/*     */       } 
/*     */     }
/*     */   }
/*     */   
/*     */   public boolean getMenuElement_Hover_IsNull() {
/*  52 */     return (this.menuElementHover == null);
/*     */   }
/*     */ 
/*     */   
/*     */   public void updateHover(int nPosX, int nPosY, int menuPosX, int menuPosY) {}
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY) {}
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*     */ 
/*     */   
/*     */   public void setText(String sText) {}
/*     */   
/*     */   public void setText2(String sText) {}
/*     */   
/*     */   public boolean getCheckboxState() {
/*  70 */     return false;
/*     */   }
/*     */   public void setCheckboxState(boolean checkboxState) {}
/*     */   public void setCurrent(int nCurrent) {
/*  74 */     this.iCurrent = nCurrent;
/*     */   } public void setMin(int iMin) {} public int getCurrent() {
/*  76 */     return this.iCurrent;
/*     */   }
/*     */   public void setMax(int iMax) {}
/*     */   public int getValue1() {
/*  80 */     return 0; } public int getValue2() {
/*  81 */     return 0;
/*     */   } public boolean getDescription() {
/*  83 */     return false;
/*     */   }
/*     */   public void setDescription(boolean isDescriptionActive) {}
/*  86 */   public boolean getMoveable() { return false; } public boolean getInStatisticsMode() {
/*  87 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setInStatisticsMode(boolean inStatisticsMode) {}
/*     */   
/*     */   public boolean getScrollable() {
/*  94 */     return false;
/*     */   } public void setScrollable(boolean scrollable) {}
/*     */   public int getScrollPosX() {
/*  97 */     return 0;
/*     */   } public void setScrollPosX(int scrollPosX) {} public int getScrollPosY() {
/*  99 */     return 0;
/*     */   }
/*     */   
/*     */   public void setScrollPosY(int scrollPosY) {}
/*     */   
/*     */   public void scrollTheMenu() {}
/*     */   
/*     */   public void scrollByWheel(int nScoll) {}
/*     */   
/*     */   public void stopScrolling() {}
/*     */   
/*     */   public void updateLanguage() {}
/*     */   
/*     */   public void actionElement() {}
/*     */   
/*     */   public void actionElementPPM() {}
/*     */   
/*     */   public void actionElement_ExtraAction() {}
/*     */   
/*     */   public void updateSlider(int nPosX) {}
/*     */   
/*     */   public final MenuElement_Type getTypeOfElement() {
/* 121 */     return this.typeOfElement;
/*     */   }
/*     */   
/*     */   public void setTypeOfElement(MenuElement_Type typeOfElement) {}
/*     */   
/*     */   public boolean getClickable() {
/* 127 */     return this.isClickable;
/*     */   }
/*     */   
/*     */   public final void setClickable(boolean isClickable) {
/* 131 */     this.isClickable = isClickable;
/*     */   }
/*     */   
/*     */   public boolean getVisible() {
/* 135 */     return this.isVisible;
/*     */   }
/*     */   
/*     */   public void setVisible(boolean isVisible) {
/* 139 */     this.isVisible = isVisible;
/*     */   }
/*     */   
/*     */   public int getPosX() {
/* 143 */     return this.iPosX;
/*     */   }
/*     */   
/*     */   public final void setPosX(int iPosX) {
/* 147 */     this.iPosX = iPosX;
/*     */   }
/*     */   
/*     */   public int getPosY() {
/* 151 */     return this.iPosY;
/*     */   }
/*     */   
/*     */   public final void setPosY(int iPosY) {
/* 155 */     this.iPosY = iPosY;
/*     */   }
/*     */   
/*     */   public int getWidth() {
/* 159 */     return this.iWidth;
/*     */   }
/*     */   
/*     */   public void setWidth(int iWidth) {
/* 163 */     this.iWidth = iWidth;
/*     */   }
/*     */   
/*     */   public int getHeight() {
/* 167 */     return this.iHeight;
/*     */   }
/*     */   
/*     */   public final void setHeight(int iHeight) {
/* 171 */     this.iHeight = iHeight;
/*     */   }
/*     */   
/*     */   public String getText() {
/* 175 */     return "";
/*     */   }
/*     */   
/*     */   public int getTextWidth() {
/* 179 */     return 0;
/*     */   }
/*     */   
/*     */   public int getTextHeight() {
/* 183 */     return 0;
/*     */   }
/*     */   
/*     */   public int getTextPos() {
/* 187 */     return 0;
/*     */   }
/*     */   
/*     */   public final boolean getIsInView() {
/* 191 */     return this.isInView;
/*     */   }
/*     */   
/*     */   public final void setIsInView(boolean isInView) {
/* 195 */     this.isInView = isInView;
/*     */   }
/*     */   
/*     */   public boolean getIsHovered() {
/* 199 */     return this.isHovered;
/*     */   }
/*     */   
/*     */   public void setIsHovered(boolean isHovered) {
/* 203 */     this.isHovered = isHovered;
/*     */   }
/*     */   
/*     */   public void updateHovered() {}
/*     */   
/*     */   public int getSFX() {
/* 209 */     return Game.soundsManager.getClickMain();
/*     */   }
/*     */   
/*     */   public boolean playSFX_Hovered() {
/* 213 */     return true;
/*     */   }
/*     */   
/*     */   public int getSFX_Hovered() {
/* 217 */     return Game.soundsManager.getClickMain();
/*     */   }
/*     */   
/*     */   public String getTextToDraw() {
/* 221 */     return "";
/*     */   }
/*     */   
/*     */   public void dispose() {}
/*     */   
/*     */   public boolean canBeHovered() {
/* 227 */     return true;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\MenuElement.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */