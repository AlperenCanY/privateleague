/*     */ package aoc.kingdoms.lukasz.units;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.zOther.XY;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ 
/*     */ 
/*     */ public class Unit
/*     */ {
/*  13 */   private int iHP = 1;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private float fPosX;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private float fPosY;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  30 */   private int iDirection = 0;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  35 */   private int currentFrameID = 0;
/*     */ 
/*     */   
/*     */   private long ANIMATION_LAST_UPDATE_TIME;
/*     */   
/*  40 */   public Path movePath = null;
/*     */ 
/*     */ 
/*     */   
/*     */   public Unit(int nPosX, int nPosY) {
/*  45 */     this.fPosX = nPosX;
/*  46 */     this.fPosY = nPosY;
/*  47 */     this.iHP = getUnitType().getMaxHP();
/*     */     
/*  49 */     this.ANIMATION_LAST_UPDATE_TIME = CFG.currentTimeMillis;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public UnitType getUnitType() {
/*  56 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void update() {
/*  62 */     updatePath();
/*     */     
/*  64 */     if (CFG.currentTimeMillis > this.ANIMATION_LAST_UPDATE_TIME + (currentAnimation()).ANIMATION_FRAME_TIME) {
/*  65 */       if (++this.currentFrameID >= currentAnimation().getNumOfFrames()) {
/*  66 */         this.currentFrameID = 0;
/*     */       }
/*     */       
/*  69 */       this.ANIMATION_LAST_UPDATE_TIME = CFG.currentTimeMillis;
/*     */     } 
/*     */   }
/*     */   
/*     */   protected final void updatePath() {
/*  74 */     if (this.movePath != null) {
/*  75 */       if (((XY)this.movePath.pathPoints.get(0)).X > getPosX()) {
/*  76 */         if (((XY)this.movePath.pathPoints.get(0)).Y < getPosY()) {
/*  77 */           setDirection(5);
/*     */           return;
/*     */         } 
/*  80 */         if (((XY)this.movePath.pathPoints.get(0)).Y > getPosY()) {
/*  81 */           setDirection(7);
/*     */           
/*     */           return;
/*     */         } 
/*  85 */         setDirection(6);
/*     */         
/*     */         return;
/*     */       } 
/*  89 */       if (((XY)this.movePath.pathPoints.get(0)).X < getPosX()) {
/*  90 */         if (((XY)this.movePath.pathPoints.get(0)).Y < getPosY()) {
/*  91 */           setDirection(3);
/*     */           return;
/*     */         } 
/*  94 */         if (((XY)this.movePath.pathPoints.get(0)).Y > getPosY()) {
/*  95 */           setDirection(1);
/*     */           
/*     */           return;
/*     */         } 
/*  99 */         setDirection(2);
/*     */         
/*     */         return;
/*     */       } 
/*     */       
/* 104 */       if (((XY)this.movePath.pathPoints.get(0)).Y > getPosY()) {
/* 105 */         if (((XY)this.movePath.pathPoints.get(0)).X > getPosX()) {
/* 106 */           setDirection(7);
/*     */           return;
/*     */         } 
/* 109 */         if (((XY)this.movePath.pathPoints.get(0)).X < getPosX()) {
/* 110 */           setDirection(1);
/*     */           
/*     */           return;
/*     */         } 
/* 114 */         setDirection(0);
/*     */         
/*     */         return;
/*     */       } 
/*     */       
/* 119 */       if (((XY)this.movePath.pathPoints.get(0)).Y < getPosY()) {
/* 120 */         if (((XY)this.movePath.pathPoints.get(0)).X > getPosX()) {
/* 121 */           setDirection(5);
/*     */           return;
/*     */         } 
/* 124 */         if (((XY)this.movePath.pathPoints.get(0)).X < getPosX()) {
/* 125 */           setDirection(3);
/*     */           
/*     */           return;
/*     */         } 
/* 129 */         setDirection(4);
/*     */ 
/*     */         
/*     */         return;
/*     */       } 
/*     */     } 
/*     */     
/* 136 */     this.movePath = null;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void drawUnit(SpriteBatch oSB) {
/* 142 */     drawHitBoxes(oSB);
/* 143 */     drawHP(oSB);
/*     */     
/* 145 */     currentAnimation().drawFrame(oSB, getPosX(), getPosY(), this.iDirection, this.currentFrameID);
/*     */   }
/*     */   
/*     */   public final void drawHitBoxes(SpriteBatch oSB) {
/* 149 */     currentAnimation().drawFrameHitboxes(oSB, getPosX(), getPosY());
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void drawHP(SpriteBatch oSB) {
/* 155 */     oSB.setColor(Color.WHITE);
/* 156 */     Images.pix.draw(oSB, getPosX() + Game.mapCoords.getPosX() - getHP_Width() / 2, getPosY() + Game.mapCoords.getPosY() - getHP_Height() - CFG.PADDING * 2, getHP_Width(), CFG.PADDING);
/*     */     
/* 158 */     oSB.setColor(Color.GREEN);
/* 159 */     Images.pix.draw(oSB, getPosX() + Game.mapCoords.getPosX() - getHP_Width() / 2, getPosY() + Game.mapCoords.getPosY() - getHP_Height() - CFG.PADDING * 2, (int)(getHP_Width() * 0.68F), CFG.PADDING);
/* 160 */     oSB.setColor(Color.WHITE);
/*     */   }
/*     */   
/*     */   public final int getHP_Width() {
/* 164 */     return (currentAnimation()).hitbox.getWidth();
/*     */   }
/*     */   
/*     */   public final int getHP_Height() {
/* 168 */     return (currentAnimation()).hitbox.getHeight();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Animation_Unit currentAnimation() {
/* 174 */     if (this.movePath != null) {
/* 175 */       return getUnitType().getAnimation_Walk();
/*     */     }
/*     */     
/* 178 */     return getUnitType().getAnimation_Idle(0);
/*     */   }
/*     */   
/*     */   public final void resetAnimation() {
/* 182 */     this.currentFrameID = 0;
/* 183 */     this.ANIMATION_LAST_UPDATE_TIME = CFG.currentTimeMillis;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final int getPosX() {
/* 189 */     return (int)this.fPosX;
/*     */   }
/*     */   
/*     */   public final int getPosY() {
/* 193 */     return (int)this.fPosY;
/*     */   }
/*     */   
/*     */   public final void setPosX(int nPosX) {
/* 197 */     this.fPosX = nPosX;
/*     */   }
/*     */   
/*     */   public final void setPosY(int nPosY) {
/* 201 */     this.fPosY = nPosY;
/*     */   }
/*     */   
/*     */   public final void movePosX(float nChange) {
/* 205 */     this.fPosX += nChange * Game.deltaTime;
/*     */   }
/*     */   
/*     */   public final void movePosY(float nChange) {
/* 209 */     this.fPosY += nChange * Game.deltaTime;
/*     */   }
/*     */   
/*     */   public final void setDirection(int iDirection) {
/* 213 */     if (this.iDirection != iDirection) {
/* 214 */       this.iDirection = iDirection;
/* 215 */       resetAnimation();
/*     */     } 
/*     */   }
/*     */   
/*     */   public final int getDirection() {
/* 220 */     return this.iDirection;
/*     */   }
/*     */   
/*     */   public final float getSpeed() {
/* 224 */     return getUnitType().getUnitSpeed();
/*     */   }
/*     */   
/*     */   public final int getHP() {
/* 228 */     return this.iHP;
/*     */   }
/*     */   
/*     */   public final void setHP(int iHP) {
/* 232 */     this.iHP = iHP;
/*     */   }
/*     */   
/*     */   public int getMaxHP() {
/* 236 */     return getUnitType().getMaxHP();
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukas\\units\Unit.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */