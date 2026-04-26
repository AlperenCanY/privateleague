/*     */ package aoc.kingdoms.lukasz.map.map;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ 
/*     */ 
/*     */ public class MapScroll
/*     */ {
/*     */   protected static final float SCROLL_SLOW = 0.97F;
/*     */   private boolean scrollingTheMap = false;
/*     */   private int iScrollPosX;
/*     */   private int iScrollPosY;
/*  13 */   private int iScrollPosX2 = -1; private int iScrollPosY2 = -1;
/*     */ 
/*     */   
/*     */   private float fScrollNewPosX;
/*     */   
/*     */   private float fScrollNewPosY;
/*     */   
/*  20 */   private long moveMapTime = 0L;
/*     */ 
/*     */   
/*     */   private boolean moveMapDirection = false;
/*     */ 
/*     */   
/*  26 */   private int iStepID = 0;
/*     */ 
/*     */   
/*     */   private int iScrollEvent_PosX;
/*     */   
/*     */   private int iScrollEvent_PosY;
/*     */   
/*     */   private boolean scrollEvent = false;
/*     */   
/*     */   private ReverseDirection reverseDirectionX;
/*     */   
/*     */   private ReverseDirection reverseDirectionY;
/*     */   
/*     */   private static final int MAX_SCROLLING_SPEED = 500;
/*     */ 
/*     */   
/*     */   public MapScroll() {
/*  43 */     this.reverseDirectionX = null;
/*  44 */     this.reverseDirectionY = null;
/*     */     buildReverseDirectionX();
/*     */     buildReverseDirectionY(); } protected final void buildReverseDirectionX() {
/*  47 */     if (CFG.reverseDirectionX) {
/*  48 */       this.reverseDirectionX = new ReverseDirection()
/*     */         {
/*     */           public int getNewPos(int nPosX) {
/*  51 */             return Game.mapCoords.getNewPosX() + nPosX;
/*     */           }
/*     */         };
/*     */     } else {
/*  55 */       this.reverseDirectionX = new ReverseDirection()
/*     */         {
/*     */           public int getNewPos(int nPosX) {
/*  58 */             return Game.mapCoords.getNewPosX() - nPosX;
/*     */           }
/*     */         };
/*     */     } 
/*     */   } private static interface ReverseDirection {
/*     */     int getNewPos(int param1Int); }
/*     */   protected final void buildReverseDirectionY() {
/*  65 */     if (CFG.reverseDirectionY) {
/*  66 */       this.reverseDirectionY = new ReverseDirection()
/*     */         {
/*     */           public int getNewPos(int nPosY) {
/*  69 */             return Game.mapCoords.getNewPosY() + nPosY;
/*     */           }
/*     */         };
/*     */     } else {
/*  73 */       this.reverseDirectionY = new ReverseDirection()
/*     */         {
/*     */           public int getNewPos(int nPosY) {
/*  76 */             return Game.mapCoords.getNewPosY() - nPosY;
/*     */           }
/*     */         };
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected final void update() {
/*  85 */     if (this.scrollEvent) {
/*  86 */       if (this.iStepID < 14) {
/*  87 */         Game.mapCoords.setNewPosX(Game.mapCoords.getPosX() - (int)changeAnimationPos(this.iStepID, this.iScrollEvent_PosX));
/*  88 */         Game.mapCoords.setNewPosY(Game.mapCoords.getPosY() - (int)changeAnimationPos(this.iStepID++, this.iScrollEvent_PosY));
/*     */         
/*  90 */         if (this.iStepID == 14) {
/*  91 */           this.moveMapTime = CFG.currentTimeMillis;
/*  92 */           this.scrollEvent = false;
/*     */         }
/*     */       
/*     */       } 
/*  96 */     } else if (this.scrollingTheMap && !Game.mapCoords.disableMovingMap) {
/*  97 */       if (Math.abs(this.fScrollNewPosX) > 1.0F || Math.abs(this.fScrollNewPosY) > 1.0F) {
/*  98 */         if (Math.abs(this.fScrollNewPosX) > 1.0F) {
/*  99 */           Game.mapCoords.setNewPosX(this.reverseDirectionX.getNewPos((int)this.fScrollNewPosX));
/* 100 */           this.fScrollNewPosX *= 0.97F;
/*     */         } 
/* 102 */         if (Math.abs(this.fScrollNewPosY) > 1.0F) {
/* 103 */           Game.mapCoords.setNewPosY(this.reverseDirectionY.getNewPos((int)this.fScrollNewPosY));
/* 104 */           this.fScrollNewPosY *= 0.97F;
/*     */         } 
/*     */       } else {
/*     */         
/* 108 */         stopScrollingTheMap();
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   protected static final float changeAnimationPos(int animationStepID, int nWidth) {
/* 114 */     switch (animationStepID) { case 0: case 1: case 12:
/*     */       case 13:
/* 116 */         return nWidth * 2.5F / 100.0F;
/*     */       case 2: case 3: case 10: case 11:
/* 118 */         return nWidth * 5.0F / 100.0F;
/*     */       case 4: case 5: case 8: case 9:
/* 120 */         return nWidth * 10.0F / 100.0F;
/*     */       case 6: case 7:
/* 122 */         return nWidth * 15.0F / 100.0F; }
/*     */ 
/*     */     
/* 125 */     return 0.0F;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected final void startScrollingTheMap() {
/* 133 */     if (!CFG.brushTool && (this.iScrollPosX2 >= 0 || this.iScrollPosY2 >= 0)) {
/* 134 */       if (Math.abs(this.iScrollPosX - this.iScrollPosX2) > (CFG.isDesktop() ? (CFG.PADDING * 2.0F) : 4.0F) * CFG.DENSITY) {
/* 135 */         this.fScrollNewPosX = (this.iScrollPosX - this.iScrollPosX2) * 1.2F * (CFG.reverseDirectionX ? true : -1);
/* 136 */         this.scrollingTheMap = true;
/*     */       } 
/*     */       
/* 139 */       if (Math.abs(this.iScrollPosY - this.iScrollPosY2) > (CFG.isDesktop() ? (CFG.PADDING * 2.0F) : 4.0F) * CFG.DENSITY) {
/* 140 */         this.fScrollNewPosY = (this.iScrollPosY - this.iScrollPosY2) * 1.2F * (CFG.reverseDirectionY ? true : -1);
/* 141 */         this.scrollingTheMap = true;
/*     */       } 
/*     */       
/* 144 */       if (Game.mapScale.getCurrentScale() > 1.0F) {
/* 145 */         this.fScrollNewPosX = Math.max(-500.0F, Math.min(500.0F, this.fScrollNewPosX) / Game.mapScale.getCurrentScale());
/* 146 */         this.fScrollNewPosY = Math.max(-500.0F, Math.min(500.0F, this.fScrollNewPosY) / Game.mapScale.getCurrentScale());
/*     */       } else {
/*     */         
/* 149 */         this.fScrollNewPosX = Math.max(-500.0F, Math.min(500.0F, this.fScrollNewPosX));
/* 150 */         this.fScrollNewPosY = Math.max(-500.0F, Math.min(500.0F, this.fScrollNewPosY));
/*     */       } 
/*     */     } 
/*     */     
/* 154 */     if (this.iScrollPosX != this.iScrollPosX2) {
/* 155 */       updateMoveMapDirection((this.iScrollPosX > this.iScrollPosX2));
/*     */     }
/* 157 */     resetScrollInfo();
/*     */   }
/*     */   
/*     */   public final void stopScrollingTheMap() {
/* 161 */     this.scrollingTheMap = false;
/* 162 */     this.scrollEvent = false;
/*     */     
/* 164 */     resetScrollInfo();
/*     */   }
/*     */   
/*     */   protected final void updateMoveMapDirection(boolean moveMapDirection) {
/* 168 */     this.moveMapDirection = moveMapDirection;
/* 169 */     this.moveMapTime = 0L;
/*     */   }
/*     */   
/*     */   public final void resetScrollInfo() {
/* 173 */     this.iScrollPosX = this.iScrollPosY = this.iScrollPosX2 = this.iScrollPosY2 = -1;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected final void setScrollEvent(int nProvinceID) {
/* 179 */     setScrollEvent_Pos((int)((Game.mapCoords.getPosX() + Game.getProvince(nProvinceID).getCenterX()) - CFG.GAME_WIDTH / Game.mapScale.getCurrentScale() / 2.0F), 
/* 180 */         (int)((Game.mapCoords.getPosY() + Game.getProvince(nProvinceID).getCenterY()) - CFG.GAME_HEIGHT / Game.mapScale.getCurrentScale() / 2.0F));
/*     */   }
/*     */   
/*     */   protected final void setScrollEvent_ToPosition(int nPosX, int nPosY) {
/* 184 */     setScrollEvent_Pos((int)((Game.mapCoords.getPosX() + nPosX) - CFG.GAME_WIDTH / Game.mapScale.getCurrentScale() / 2.0F), 
/* 185 */         (int)((Game.mapCoords.getPosY() + nPosY) - CFG.GAME_HEIGHT / Game.mapScale.getCurrentScale() / 2.0F));
/*     */   }
/*     */   
/*     */   private final void setScrollEvent_Pos(int nPosX, int nPosY) {
/* 189 */     if (this.scrollEvent) {
/*     */       return;
/*     */     }
/*     */     
/* 193 */     this.scrollEvent = true;
/*     */     
/* 195 */     this.iStepID = 0;
/*     */     
/* 197 */     this.iScrollEvent_PosX = nPosX;
/* 198 */     this.iScrollEvent_PosY = nPosY;
/*     */     
/* 200 */     this.moveMapTime = CFG.currentTimeMillis + 208L;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void setScrollPos(int nPosX, int nPosY) {
/* 207 */     this.iScrollPosX2 = this.iScrollPosX;
/* 208 */     this.iScrollPosY2 = this.iScrollPosY;
/*     */     
/* 210 */     this.iScrollPosX = nPosX;
/* 211 */     this.iScrollPosY = nPosY;
/*     */   }
/*     */   
/*     */   protected boolean getScrollingTheMap() {
/* 215 */     return this.scrollingTheMap;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\map\map\MapScroll.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */