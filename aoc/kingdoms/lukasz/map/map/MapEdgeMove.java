/*     */ package aoc.kingdoms.lukasz.map.map;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ 
/*     */ public class MapEdgeMove
/*     */ {
/*   8 */   public int MAP_MOVE_KEYBOARD = 0;
/*     */   
/*     */   public boolean MAP_MOVE_LEFT = false;
/*     */   
/*     */   public boolean MAP_MOVE_RIGHT = false;
/*     */   public boolean MAP_MOVE_TOP = false;
/*     */   public boolean MAP_MOVE_BOT = false;
/*  15 */   private static int PADDING_EDGE_MOVE = 10;
/*  16 */   private static int MAX_MOVE_SPEED = 45;
/*     */   
/*     */   public static final int DEFAULT_SCROLL_MAP = 30;
/*  19 */   public float iScroll_MAP = 30.0F;
/*  20 */   public float fScroll_XorY_Perc = 0.0F;
/*  21 */   public long lScrollTime_MAP = 0L;
/*     */   
/*  23 */   private long lScrollResetTime = 0L;
/*  24 */   private static int SCROLL_RESET_TIME = 350;
/*     */ 
/*     */ 
/*     */   
/*  28 */   public static final int DEFAULT_SCROLL = PADDING_EDGE_MOVE;
/*  29 */   private int iScroll = DEFAULT_SCROLL;
/*  30 */   private long lScrollTime = 0L;
/*     */ 
/*     */ 
/*     */   
/*  34 */   private int iMousePosX = 100;
/*  35 */   private int iMousePosY = 100;
/*     */   
/*  37 */   private int extraTime = 125;
/*     */   
/*     */   public final void MouseMoved_EdgeMove(int screenX, int screenY) {
/*  40 */     if (CFG.isDesktop && this.MAP_MOVE_KEYBOARD == 0) {
/*  41 */       this.iMousePosX = screenX;
/*  42 */       this.iMousePosY = screenY;
/*     */       
/*  44 */       if (Game.settingsManager.ENABLE_EDGE_SCROLL) {
/*  45 */         if (screenX < PADDING_EDGE_MOVE) {
/*  46 */           if (!this.MAP_MOVE_LEFT) {
/*  47 */             this.MAP_MOVE_LEFT = true;
/*  48 */             this.MAP_MOVE_RIGHT = false;
/*     */             
/*  50 */             resetScrollMap();
/*  51 */             Game.mapScroll.stopScrollingTheMap();
/*     */             
/*  53 */             this.MAP_MOVE_KEYBOARD = 0;
/*     */           } 
/*     */         } else {
/*     */           
/*  57 */           this.MAP_MOVE_LEFT = false;
/*     */         } 
/*     */         
/*  60 */         if (screenX > CFG.GAME_WIDTH - PADDING_EDGE_MOVE) {
/*  61 */           if (!this.MAP_MOVE_RIGHT) {
/*  62 */             this.MAP_MOVE_RIGHT = true;
/*  63 */             this.MAP_MOVE_LEFT = false;
/*     */             
/*  65 */             resetScrollMap();
/*  66 */             Game.mapScroll.stopScrollingTheMap();
/*     */             
/*  68 */             this.MAP_MOVE_KEYBOARD = 0;
/*     */           } 
/*     */         } else {
/*     */           
/*  72 */           this.MAP_MOVE_RIGHT = false;
/*     */         } 
/*     */         
/*  75 */         if (screenY < PADDING_EDGE_MOVE) {
/*  76 */           if (!this.MAP_MOVE_TOP) {
/*  77 */             this.MAP_MOVE_TOP = true;
/*  78 */             this.MAP_MOVE_BOT = false;
/*     */             
/*  80 */             resetScrollMap();
/*  81 */             Game.mapScroll.stopScrollingTheMap();
/*     */             
/*  83 */             this.MAP_MOVE_KEYBOARD = 0;
/*     */           } 
/*     */         } else {
/*     */           
/*  87 */           this.MAP_MOVE_TOP = false;
/*     */         } 
/*     */         
/*  90 */         if (screenY > CFG.GAME_HEIGHT - PADDING_EDGE_MOVE) {
/*  91 */           if (!this.MAP_MOVE_BOT) {
/*  92 */             this.MAP_MOVE_BOT = true;
/*  93 */             this.MAP_MOVE_TOP = false;
/*     */             
/*  95 */             resetScrollMap();
/*  96 */             Game.mapScroll.stopScrollingTheMap();
/*     */             
/*  98 */             this.MAP_MOVE_KEYBOARD = 0;
/*     */           } 
/*     */         } else {
/*     */           
/* 102 */           this.MAP_MOVE_BOT = false;
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   private final void resetScrollMap() {
/* 109 */     if (this.lScrollResetTime + SCROLL_RESET_TIME < CFG.currentTimeMillis) {
/* 110 */       this.lScrollTime_MAP = CFG.currentTimeMillis + this.extraTime;
/* 111 */       this.iScroll_MAP = DEFAULT_SCROLL;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void updateMoveMap() {
/*     */     try {
/* 119 */       if (this.MAP_MOVE_KEYBOARD > 0) {
/* 120 */         if (this.MAP_MOVE_LEFT) {
/* 121 */           updateScroll_MapX();
/* 122 */           Game.mapCoords.setNewPosX(Game.mapCoords.getPosX() + (int)this.iScroll_MAP);
/*     */         }
/* 124 */         else if (this.MAP_MOVE_RIGHT) {
/* 125 */           updateScroll_MapX();
/* 126 */           Game.mapCoords.setNewPosX(Game.mapCoords.getPosX() - (int)this.iScroll_MAP);
/*     */         } 
/*     */         
/* 129 */         if (this.MAP_MOVE_TOP) {
/* 130 */           updateScroll_MapY();
/* 131 */           Game.mapCoords.setNewPosY(Game.mapCoords.getPosY() + (int)this.iScroll_MAP);
/*     */         }
/* 133 */         else if (this.MAP_MOVE_BOT) {
/* 134 */           updateScroll_MapY();
/* 135 */           Game.mapCoords.setNewPosY(Game.mapCoords.getPosY() - (int)this.iScroll_MAP);
/*     */         }
/*     */       
/*     */       }
/* 139 */       else if (this.MAP_MOVE_LEFT) {
/* 140 */         updateScroll_MapX();
/* 141 */         Game.mapCoords.setNewPosX(Game.mapCoords.getPosX() + (int)this.iScroll_MAP);
/*     */         
/* 143 */         Game.mapCoords.setNewPosY((int)(Game.mapCoords.getPosY() - (int)this.iScroll_MAP * this.fScroll_XorY_Perc));
/*     */       }
/* 145 */       else if (this.MAP_MOVE_RIGHT) {
/* 146 */         updateScroll_MapX();
/* 147 */         Game.mapCoords.setNewPosX(Game.mapCoords.getPosX() - (int)this.iScroll_MAP);
/*     */         
/* 149 */         Game.mapCoords.setNewPosY((int)(Game.mapCoords.getPosY() - (int)this.iScroll_MAP * this.fScroll_XorY_Perc));
/*     */       
/*     */       }
/* 152 */       else if (this.MAP_MOVE_TOP) {
/* 153 */         updateScroll_MapY();
/* 154 */         Game.mapCoords.setNewPosY(Game.mapCoords.getPosY() + (int)this.iScroll_MAP);
/*     */         
/* 156 */         Game.mapCoords.setNewPosX((int)(Game.mapCoords.getPosX() - (int)this.iScroll_MAP * this.fScroll_XorY_Perc));
/*     */       }
/* 158 */       else if (this.MAP_MOVE_BOT) {
/* 159 */         updateScroll_MapY();
/* 160 */         Game.mapCoords.setNewPosY(Game.mapCoords.getPosY() - (int)this.iScroll_MAP);
/*     */         
/* 162 */         Game.mapCoords.setNewPosX((int)(Game.mapCoords.getPosX() - (int)this.iScroll_MAP * this.fScroll_XorY_Perc));
/*     */       }
/*     */     
/* 165 */     } catch (IndexOutOfBoundsException ex) {
/* 166 */       CFG.LOG(ex);
/* 167 */     } catch (NullPointerException ex) {
/* 168 */       CFG.LOG(ex);
/* 169 */     } catch (ArithmeticException ex) {
/* 170 */       CFG.LOG(ex);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/* 176 */   private final int NEXT_SCROLL_TIME = 10;
/*     */   
/*     */   private final void updateScroll_MapX() {
/* 179 */     if (this.iMousePosY > CFG.GAME_HEIGHT / 2) {
/* 180 */       this.fScroll_XorY_Perc = (this.iMousePosY - CFG.GAME_HEIGHT / 2.0F) / CFG.GAME_HEIGHT / 2.0F;
/*     */     } else {
/*     */       
/* 183 */       this.fScroll_XorY_Perc = -(1.0F - this.iMousePosY / CFG.GAME_HEIGHT / 2.0F);
/*     */     } 
/*     */     
/* 186 */     this.lScrollResetTime = CFG.currentTimeMillis;
/*     */     
/* 188 */     if (this.lScrollTime_MAP + 10L < CFG.currentTimeMillis) {
/* 189 */       this.lScrollTime_MAP = CFG.currentTimeMillis;
/*     */       
/* 191 */       if (Game.mapScale.getCurrentScale() < 1.0F) {
/* 192 */         this.iScroll_MAP += this.iScroll_MAP * (0.13F + 1.0F - Game.mapScale.getCurrentScale());
/*     */       } else {
/* 194 */         this.iScroll_MAP += this.iScroll_MAP * 0.13F / Game.mapScale.getCurrentScale();
/*     */       } 
/*     */ 
/*     */       
/* 198 */       if (this.iScroll_MAP > getMaxMoveSpeed()) {
/* 199 */         this.iScroll_MAP = getMaxMoveSpeed();
/*     */       }
/*     */     } 
/*     */   }
/*     */   
/*     */   private final void updateScroll_MapY() {
/* 205 */     if (this.iMousePosX > CFG.GAME_WIDTH / 2) {
/* 206 */       this.fScroll_XorY_Perc = (this.iMousePosX - CFG.GAME_WIDTH / 2.0F) / CFG.GAME_WIDTH / 2.0F;
/*     */     } else {
/*     */       
/* 209 */       this.fScroll_XorY_Perc = -(1.0F - this.iMousePosX / CFG.GAME_WIDTH / 2.0F);
/*     */     } 
/*     */     
/* 212 */     this.lScrollResetTime = CFG.currentTimeMillis;
/*     */     
/* 214 */     if (this.lScrollTime_MAP + 10L < CFG.currentTimeMillis) {
/* 215 */       this.lScrollTime_MAP = CFG.currentTimeMillis;
/* 216 */       this.iScroll_MAP += this.iScroll_MAP * (0.2F + ((Game.mapScale.getCurrentScale() < 1.0F) ? (1.0F - Game.mapScale.getCurrentScale()) : 0.0F));
/*     */       
/* 218 */       if (this.iScroll_MAP > getMaxMoveSpeed()) {
/* 219 */         this.iScroll_MAP = getMaxMoveSpeed();
/*     */       }
/*     */     } 
/*     */   }
/*     */   
/*     */   private final int getMaxMoveSpeed() {
/* 225 */     if (Game.mapScale.getCurrentScale() < 1.0F) {
/* 226 */       return (int)(MAX_MOVE_SPEED * (1.0F + (1.0F - Game.mapScale.getCurrentScale()) * 2.0F));
/*     */     }
/*     */     
/* 229 */     return (int)(MAX_MOVE_SPEED * (1.0F - 0.75F * Game.mapScale.getCurrentScale() / MapScale.defScales.definedScales[0]));
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\map\map\MapEdgeMove.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */