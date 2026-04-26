/*     */ package aoc.kingdoms.lukasz.map.map.Ship;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*     */ import aoc.kingdoms.lukasz.textures.Image;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class Ship2
/*     */ {
/*     */   public static final int IMG_WH = 32;
/*     */   public float posX;
/*     */   public float posY;
/*     */   public int angle;
/*     */   public int shipLineID;
/*     */   public int shipIMGID;
/*     */   public float speed;
/*  25 */   public float currentWidth = 0.0F;
/*     */   
/*  27 */   public int tID = 0;
/*     */   
/*     */   public boolean movingBack = false;
/*     */   
/*     */   public boolean isInView;
/*     */   
/*     */   public boolean remove = false;
/*     */   
/*     */   public Ship2(int nShipLineID) {
/*  36 */     this.shipLineID = nShipLineID;
/*     */     
/*  38 */     randomize();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void randomize() {
/*  44 */     this.shipIMGID = Game.oR.nextInt(GameValues.ships.SHIP_IMAGES);
/*  45 */     this.speed = GameValues.ships.SHIP_SPEED_MIN + Game.oR.nextInt(GameValues.ships.SHIP_SPEED_RANDOM) / 100.0F;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void update() {
/*  51 */     this.currentWidth += this.speed;
/*     */     
/*  53 */     if (this.movingBack) {
/*  54 */       if (this.currentWidth >= ((Integer)((ShipLine)ShipManager.shipLines.get(this.shipLineID)).width.get(this.tID - 1)).intValue()) {
/*  55 */         if (--this.tID < 1) {
/*  56 */           this.tID = 0;
/*  57 */           this.movingBack = false;
/*  58 */           randomize();
/*  59 */           this.currentWidth = 0.0F;
/*  60 */           this.remove = true;
/*     */           
/*     */           return;
/*     */         } 
/*  64 */         this.currentWidth -= ((Integer)((ShipLine)ShipManager.shipLines.get(this.shipLineID)).width.get(this.tID)).intValue();
/*     */       } 
/*     */       
/*  67 */       this.posX = (((ShipLine)ShipManager.shipLines.get(this.shipLineID)).vPoints[this.tID]).x + ((((ShipLine)ShipManager.shipLines.get(this.shipLineID)).vPoints[this.tID - 1]).x - (((ShipLine)ShipManager.shipLines.get(this.shipLineID)).vPoints[this.tID]).x) * this.currentWidth / ((Integer)((ShipLine)ShipManager.shipLines.get(this.shipLineID)).width.get(this.tID)).intValue();
/*  68 */       this.posY = (((ShipLine)ShipManager.shipLines.get(this.shipLineID)).vPoints[this.tID]).y + ((((ShipLine)ShipManager.shipLines.get(this.shipLineID)).vPoints[this.tID - 1]).y - (((ShipLine)ShipManager.shipLines.get(this.shipLineID)).vPoints[this.tID]).y) * this.currentWidth / ((Integer)((ShipLine)ShipManager.shipLines.get(this.shipLineID)).width.get(this.tID)).intValue();
/*     */       
/*  70 */       updateIsInView();
/*     */       
/*  72 */       if (this.isInView) {
/*  73 */         this.angle = (int)Math.abs(360.0D + Math.atan2(((((ShipLine)ShipManager.shipLines.get(this.shipLineID)).vPoints[this.tID]).y - (((ShipLine)ShipManager.shipLines.get(this.shipLineID)).vPoints[this.tID - 1]).y), (-(((ShipLine)ShipManager.shipLines.get(this.shipLineID)).vPoints[this.tID]).x + (((ShipLine)ShipManager.shipLines.get(this.shipLineID)).vPoints[this.tID - 1]).x)) * 180.0D / Math.PI) % 360;
/*     */       }
/*     */     } else {
/*     */       
/*  77 */       if (this.currentWidth >= ((Integer)((ShipLine)ShipManager.shipLines.get(this.shipLineID)).width.get(this.tID)).intValue()) {
/*  78 */         if (++this.tID > GameValues.ships.SHIP_LINE_PRECISION - 2) {
/*  79 */           this.tID = GameValues.ships.SHIP_LINE_PRECISION - 1;
/*  80 */           this.movingBack = true;
/*  81 */           randomize();
/*  82 */           this.currentWidth = 0.0F;
/*  83 */           this.remove = true;
/*     */           
/*     */           return;
/*     */         } 
/*  87 */         this.currentWidth -= ((Integer)((ShipLine)ShipManager.shipLines.get(this.shipLineID)).width.get(this.tID)).intValue();
/*     */       } 
/*     */       
/*  90 */       this.posX = (((ShipLine)ShipManager.shipLines.get(this.shipLineID)).vPoints[this.tID]).x + ((((ShipLine)ShipManager.shipLines.get(this.shipLineID)).vPoints[this.tID + 1]).x - (((ShipLine)ShipManager.shipLines.get(this.shipLineID)).vPoints[this.tID]).x) * this.currentWidth / ((Integer)((ShipLine)ShipManager.shipLines.get(this.shipLineID)).width.get(this.tID)).intValue();
/*  91 */       this.posY = (((ShipLine)ShipManager.shipLines.get(this.shipLineID)).vPoints[this.tID]).y + ((((ShipLine)ShipManager.shipLines.get(this.shipLineID)).vPoints[this.tID + 1]).y - (((ShipLine)ShipManager.shipLines.get(this.shipLineID)).vPoints[this.tID]).y) * this.currentWidth / ((Integer)((ShipLine)ShipManager.shipLines.get(this.shipLineID)).width.get(this.tID)).intValue();
/*     */       
/*  93 */       updateIsInView();
/*     */       
/*  95 */       if (this.isInView) {
/*  96 */         this.angle = (int)Math.abs(360.0D + Math.atan2(((((ShipLine)ShipManager.shipLines.get(this.shipLineID)).vPoints[this.tID]).y - (((ShipLine)ShipManager.shipLines.get(this.shipLineID)).vPoints[this.tID + 1]).y), (-(((ShipLine)ShipManager.shipLines.get(this.shipLineID)).vPoints[this.tID]).x + (((ShipLine)ShipManager.shipLines.get(this.shipLineID)).vPoints[this.tID + 1]).x)) * 180.0D / Math.PI) % 360;
/*     */       }
/*     */     } 
/*     */   }
/*     */   
/*     */   public void drawCurrentScale(SpriteBatch oSB, int ageGroup) {
/* 102 */     if (this.isInView) {
/* 103 */       ((Image)((List<Image>)ShipManager.shipImg.get(ageGroup)).get(this.shipIMGID)).draw2(oSB, 
/* 104 */           (int)(this.posX + Game.mapCoords.getPosX()) + CFG.rotateXMoveUnits[this.angle], 
/* 105 */           (int)(this.posY + Game.mapCoords.getPosY()) + CFG.rotateYMoveUnits[this.angle], 32, 32, this.angle, true, false);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int ageGroup) {
/* 113 */     if (this.isInView) {
/* 114 */       ((Image)((List<Image>)ShipManager.shipImg.get(ageGroup)).get(this.shipIMGID)).draw2(oSB, 
/* 115 */           (int)((this.posX + Game.mapCoords.getPosX()) * Game.mapScale.getCurrentScale()) + CFG.rotateXMoveUnits[this.angle], 
/* 116 */           (int)((this.posY + Game.mapCoords.getPosY()) * Game.mapScale.getCurrentScale()) + CFG.rotateYMoveUnits[this.angle], 32, 32, this.angle, true, false);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void updateIsInView() {
/* 126 */     if (inViewY() && 
/* 127 */       inViewX()) {
/* 128 */       this.isInView = true;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*     */       return;
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 141 */     this.isInView = false;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final boolean inViewY() {
/* 147 */     return ((Game.inViewY_CordsY_Height + 32) >= this.posY && (Game.inViewY_CordsY - 32) <= this.posY + 32.0F);
/*     */   }
/*     */ 
/*     */   
/*     */   public final boolean inViewX() {
/* 152 */     return ((Game.inViewX_CordsX_Width + 32) >= this.posX && (Game.inViewX_CordsX - 32) <= this.posX + 32.0F);
/*     */   }
/*     */ 
/*     */   
/*     */   public final boolean inViewX2() {
/* 157 */     return ((Game.inViewX_CordsX_Width + 32) >= this.posX + Game.mapBG.getWidth() && (Game.inViewX_CordsX - 32) <= this.posX + Game.mapBG
/* 158 */       .getWidth() + 32.0F);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\map\map\Ship\Ship2.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */