/*     */ package aoc.kingdoms.lukasz.map.map;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.map.civilization.CivilizationRegionsManager;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ 
/*     */ public class MapCoords
/*     */ {
/*  11 */   private int iPosX = 0;
/*  12 */   private int iPosY = 0;
/*     */   
/*  14 */   private int iNewPosX = 0; private int iNewPosY = 0;
/*     */ 
/*     */   
/*     */   private boolean secondSideOfMap = false;
/*     */ 
/*     */   
/*  20 */   private int iSecondSideOfMap_TranslateX = 0;
/*     */ 
/*     */   
/*     */   public boolean disableMovingMap = false;
/*     */ 
/*     */   
/*     */   private int iMinPosY;
/*     */ 
/*     */   
/*     */   private int iMaxPosY;
/*     */ 
/*     */   
/*     */   private int iMinPosScaledY;
/*     */   
/*     */   private int iMaxPosScaledY;
/*     */   
/*     */   private int iMinPosScaledX;
/*     */   
/*     */   private boolean drawMapBorder = true;
/*     */   
/*     */   private WorldMap worldMap;
/*     */ 
/*     */   
/*     */   protected final void updateWorldMap() {
/*  44 */     if (Game.map.getMapWorldMap(Game.map.getActiveMapID())) {
/*  45 */       this.worldMap = new WorldMap()
/*     */         {
/*     */           public void updateSecondSideOfMap() {
/*  48 */             MapCoords.this.secondSideOfMap = (-MapCoords.this.iPosX + CFG.GAME_WIDTH / Game.mapScale.getCurrentScale() >= Game.mapBG.getWidth());
/*     */             
/*  50 */             if (MapCoords.this.secondSideOfMap) {
/*  51 */               MapCoords.this.iSecondSideOfMap_TranslateX = Game.mapBG.getWidth();
/*     */             } else {
/*  53 */               MapCoords.this.iSecondSideOfMap_TranslateX = 0;
/*     */             } 
/*     */           }
/*     */ 
/*     */           
/*     */           public void updateMapPosX() {
/*  59 */             if (Math.abs(MapCoords.this.iNewPosX) > Game.mapBG.getWidth()) {
/*  60 */               MapCoords.this.iPosX = Game.mapBG.getWidth() + MapCoords.this.iNewPosX;
/*  61 */               Game.mapTouchManager.setUpdateStartMovePosX(true);
/*  62 */             } else if (MapCoords.this.iNewPosX > 0) {
/*  63 */               MapCoords.this.iPosX = -Game.mapBG.getWidth() + MapCoords.this.iNewPosX;
/*  64 */               Game.mapTouchManager.setUpdateStartMovePosX(true);
/*     */             } else {
/*  66 */               MapCoords.this.iPosX = MapCoords.this.iNewPosX;
/*     */             } 
/*     */             
/*  69 */             MapCoords.this.checkPositionOfMapX();
/*  70 */             updateSecondSideOfMap();
/*     */           }
/*     */         };
/*     */     } else {
/*     */       
/*  75 */       this.worldMap = new WorldMap()
/*     */         {
/*     */           public void updateSecondSideOfMap() {
/*  78 */             MapCoords.this.secondSideOfMap = false;
/*  79 */             MapCoords.this.iSecondSideOfMap_TranslateX = 0;
/*     */           }
/*     */ 
/*     */           
/*     */           public void updateMapPosX() {
/*  84 */             if (Math.abs(MapCoords.this.iNewPosX) >= Game.mapBG.getWidth() - CFG.GAME_WIDTH / Game.mapScale.getCurrentScale() + MapCoords.this.iMinPosScaledX) {
/*  85 */               MapCoords.this.iPosX = (int)((-Game.mapBG.getWidth() - MapCoords.this.iMinPosScaledX) + CFG.GAME_WIDTH / Game.mapScale.getCurrentScale());
/*  86 */               Game.mapTouchManager.setUpdateStartMovePosX(true);
/*  87 */             } else if (MapCoords.this.iNewPosX >= MapCoords.this.iMinPosScaledX) {
/*  88 */               MapCoords.this.iPosX = MapCoords.this.iMinPosScaledX;
/*  89 */               Game.mapTouchManager.setUpdateStartMovePosX(true);
/*     */             } else {
/*  91 */               MapCoords.this.iPosX = MapCoords.this.iNewPosX;
/*     */             } 
/*     */             
/*  94 */             if (MapCoords.this.iPosX >= MapCoords.this.iMinPosScaledX) {
/*  95 */               MapCoords.this.iPosX = MapCoords.this.iNewPosX = MapCoords.this.iMinPosScaledX;
/*     */             }
/*     */             
/*  98 */             MapCoords.this.checkPositionOfMapX();
/*     */           }
/*     */         };
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void updateMapPosition() {
/* 107 */     if (this.iPosX != this.iNewPosX) {
/* 108 */       Game.setUpdateProvincesInView(true);
/* 109 */       CivilizationRegionsManager.updateRegionsInView = true;
/*     */       
/* 111 */       this.worldMap.updateMapPosX();
/*     */     } 
/*     */ 
/*     */     
/* 115 */     if (this.iPosY != this.iNewPosY) {
/* 116 */       Game.setUpdateProvincesInView(true);
/* 117 */       CivilizationRegionsManager.updateRegionsInView = true;
/*     */       
/* 119 */       if (this.iNewPosY > (int)((this.iMinPosY + this.iMinPosScaledY * Game.mapScale.getCurrentScale()) / Game.mapScale.getCurrentScale())) {
/* 120 */         this.iPosY = (int)((this.iMinPosY + this.iMinPosScaledY * Game.mapScale.getCurrentScale()) / Game.mapScale.getCurrentScale());
/* 121 */         Game.mapTouchManager.setUpdateStartMovePosY(true);
/*     */       }
/* 123 */       else if (-this.iNewPosY + CFG.GAME_HEIGHT / Game.mapScale.getCurrentScale() > Game.mapBG.getHeight() + (this.iMaxPosY + this.iMaxPosScaledY * Game.mapScale.getCurrentScale()) / Game.mapScale.getCurrentScale()) {
/* 124 */         this.iPosY = -((int)(Game.mapBG.getHeight() - CFG.GAME_HEIGHT / Game.mapScale.getCurrentScale() + (this.iMaxPosY + this.iMaxPosScaledY * Game.mapScale.getCurrentScale()) / Game.mapScale.getCurrentScale()));
/* 125 */         Game.mapTouchManager.setUpdateStartMovePosY(true);
/*     */       } else {
/*     */         
/* 128 */         this.iPosY = this.iNewPosY;
/*     */       } 
/*     */       
/* 131 */       checkPositionOfMapY();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected final void checkPositionOfMapX() {
/* 139 */     if (-this.iNewPosX > Game.mapBG.getWidth()) {
/* 140 */       this.iPosX %= Game.mapBG.getWidth();
/* 141 */       this.iNewPosX = this.iPosX;
/* 142 */     } else if (this.iPosX > 0) {
/* 143 */       this.iPosX %= Game.mapBG.getWidth();
/* 144 */       this.iNewPosX = this.iPosX;
/*     */     } 
/*     */   } private static interface WorldMap {
/*     */     void updateSecondSideOfMap();
/*     */     void updateMapPosX(); }
/*     */   protected final void checkPositionOfMapY() {
/* 150 */     if (-this.iPosY > Game.mapBG.getHeight() + Game.mapBG.mapBorder.OutsideTheMapMaxY_Below) {
/* 151 */       this.iPosY %= Game.mapBG.getHeight() + Game.mapBG.mapBorder.OutsideTheMapMaxY_Below;
/* 152 */       this.iNewPosY = this.iPosY;
/* 153 */     } else if (this.iPosY > (this.iMinPosY + this.iMinPosScaledY * Game.mapScale.getCurrentScale()) / Game.mapScale.getCurrentScale()) {
/* 154 */       this.iPosY = (int)((this.iMinPosY + this.iMinPosScaledY * Game.mapScale.getCurrentScale()) / Game.mapScale.getCurrentScale());
/* 155 */       this.iNewPosY = this.iPosY;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void updateMinMaxPosY() {
/* 181 */     this.iMinPosY = 0;
/* 182 */     this.iMaxPosY = 0;
/*     */ 
/*     */     
/* 185 */     if (this.drawMapBorder) {
/* 186 */       this.iMinPosScaledY = ImageManager.getImage(Images.map_border).getHeight() - Game.mapBG.mapBorder.ShadowY + Game.mapBG.mapBorder.OutsideTheMapMaxY_Over;
/* 187 */       this.iMaxPosScaledY = ImageManager.getImage(Images.map_border).getHeight() - Game.mapBG.mapBorder.ShadowY + Game.mapBG.mapBorder.OutsideTheMapMaxY_Below;
/*     */       
/* 189 */       if (!Game.map.getMapWorldMap(Game.map.getActiveMapID())) {
/* 190 */         this.iMinPosScaledX = ImageManager.getImage(Images.map_border).getHeight() - Game.mapBG.mapBorder.ShadowY;
/*     */       } else {
/*     */         
/* 193 */         this.iMinPosScaledX = 0;
/*     */       } 
/*     */     } else {
/*     */       
/* 197 */       this.iMinPosScaledY = 0;
/* 198 */       this.iMaxPosScaledY = 0;
/*     */       
/* 200 */       this.iMinPosScaledX = 0;
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public final void updateSecondSideOfMap() {
/* 206 */     this.worldMap.updateSecondSideOfMap();
/*     */   }
/*     */   
/*     */   public final void centerToProvinceID(int i) {
/*     */     try {
/* 211 */       Game.mapScroll.stopScrollingTheMap();
/* 212 */       Game.mapScroll.setScrollEvent(i);
/* 213 */     } catch (Exception exception) {}
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void centerToMinimapClick(int nX, int nY) {
/* 219 */     float tempScaleX = (Game.mapBG.iMinimapScaled_Width / Game.mapBG.iMinimapWidth);
/* 220 */     float tempScaleY = (Game.mapBG.iMinimapScaled_Height / Game.mapBG.iMinimapHeight);
/*     */     
/* 222 */     Game.mapScroll.stopScrollingTheMap();
/* 223 */     Game.mapScroll.setScrollEvent_ToPosition(Game.mapBG.iMinimapScaled_PosX + (int)(nX * tempScaleX), Game.mapBG.iMinimapScaled_PosY + (int)(nY * tempScaleY));
/*     */   }
/*     */   
/*     */   public final int getMinimapPosX(int nX) {
/* 227 */     float tempScaleX = (Game.mapBG.iMinimapScaled_Width / Game.mapBG.iMinimapWidth);
/*     */     
/* 229 */     return Game.mapBG.iMinimapScaled_PosX + (int)(nX * tempScaleX);
/*     */   }
/*     */   
/*     */   public final int getMinimapPosY(int nY) {
/* 233 */     float tempScaleY = (Game.mapBG.iMinimapScaled_Height / Game.mapBG.iMinimapHeight);
/*     */     
/* 235 */     return Game.mapBG.iMinimapScaled_PosY + (int)(nY * tempScaleY);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected final int getNewPosY() {
/* 242 */     return this.iNewPosY;
/*     */   }
/*     */   
/*     */   public final void setNewPosY(int iNewPosY) {
/* 246 */     this.iNewPosY = iNewPosY;
/*     */   }
/*     */   
/*     */   protected final int getNewPosX() {
/* 250 */     return this.iNewPosX;
/*     */   }
/*     */   
/*     */   public final void setNewPosX(int iNewPosX) {
/* 254 */     this.iNewPosX = iNewPosX;
/*     */   }
/*     */   
/*     */   public int getPosY() {
/* 258 */     return this.iPosY;
/*     */   }
/*     */   
/*     */   public void setPosY(int posY) {
/* 262 */     this.iPosY = posY;
/*     */   }
/*     */   
/*     */   public int getPosX() {
/* 266 */     return this.iPosX;
/*     */   }
/*     */   
/*     */   public void setPosX(int posX) {
/* 270 */     this.iPosX = posX;
/*     */   }
/*     */   
/*     */   public boolean getDisableMovingMap() {
/* 274 */     return this.disableMovingMap;
/*     */   }
/*     */   
/*     */   public void setDisableMovingMap(boolean disableMovingMap) {
/* 278 */     this.disableMovingMap = disableMovingMap;
/*     */   }
/*     */   
/*     */   public final boolean getSecondSideOfMap() {
/* 282 */     return this.secondSideOfMap;
/*     */   }
/*     */   
/*     */   public final int getSecondSideOfMap_MoveX() {
/* 286 */     return this.iSecondSideOfMap_TranslateX;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\map\map\MapCoords.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */