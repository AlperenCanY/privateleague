/*     */ package aoc.kingdoms.lukasz.map.moveUnits.other;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.map.moveUnits.MoveUnits;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import com.badlogic.gdx.math.Vector2;
/*     */ import com.badlogic.gdx.utils.Array;
/*     */ import space.earlygrey.shapedrawer.JoinType;
/*     */ 
/*     */ public class MoveUnits_BiggestCities_Diplomacy
/*     */   extends MoveUnits_BiggestCities
/*     */ {
/*  17 */   public float widthPercentage = 1.0F;
/*     */   
/*     */   public MoveUnits_BiggestCities_Diplomacy(int nCivID, int iFromProvinceID, int iToProvinceID, Color nLineColor) {
/*  20 */     super(nCivID, iFromProvinceID, iToProvinceID);
/*     */     
/*  22 */     this.ColorLine = nLineColor;
/*  23 */     this.ColorLine2 = nLineColor;
/*     */   }
/*     */ 
/*     */   
/*     */   public void buildAnimation(boolean updateAnimation) {
/*  28 */     if (updateAnimation) {
/*  29 */       this.lMovingTime = CFG.currentTimeMillis;
/*  30 */       this.fMovingPercentage = 0.01F;
/*     */       
/*  32 */       this.littleAnimationMainLine = new MoveUnits.LittleAnimation()
/*     */         {
/*     */           public void update() {
/*  35 */             MoveUnits_BiggestCities_Diplomacy.this.fMovingPercentage += (float)(CFG.currentTimeMillis - MoveUnits_BiggestCities_Diplomacy.this.lMovingTime) / GameValues.inGame.DIPLOMACY_LINES_ANIMATION_DURATION;
/*  36 */             MoveUnits_BiggestCities_Diplomacy.this.lMovingTime = CFG.currentTimeMillis;
/*     */             
/*  38 */             if (MoveUnits_BiggestCities_Diplomacy.this.fMovingPercentage >= 1.0F) {
/*  39 */               MoveUnits_BiggestCities_Diplomacy.this.fMovingPercentage = 1.0F;
/*     */               
/*  41 */               MoveUnits_BiggestCities_Diplomacy.this.lMovingTime = CFG.currentTimeMillis;
/*     */               
/*  43 */               MoveUnits_BiggestCities_Diplomacy.this.littleAnimationMainLine = new MoveUnits.LittleAnimation()
/*     */                 {
/*     */                   public void update() {
/*  46 */                     MoveUnits_BiggestCities_Diplomacy.this.widthPercentage -= (float)(CFG.currentTimeMillis - MoveUnits_BiggestCities_Diplomacy.this.lMovingTime) / GameValues.inGame.DIPLOMACY_LINES_ANIMATION_DURATION;
/*  47 */                     MoveUnits_BiggestCities_Diplomacy.this.lMovingTime = CFG.currentTimeMillis;
/*     */                   }
/*     */                 };
/*     */             } 
/*     */           }
/*     */         };
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean draw2(SpriteBatch oSB, float nScale) {
/*     */     try {
/*  59 */       if (this.iRouteSize > 0) {
/*  60 */         Array<Vector2> nPath = new Array();
/*     */         
/*  62 */         if (Game.getProvince(((Integer)this.lRoute.get(0)).intValue()).getDrawProvince()) {
/*  63 */           for (int j = 0; j < (int)((this.iPrecision - 2) * this.fMovingPercentage); j++) {
/*  64 */             nPath.add(new Vector2(((this.vPoints[j]).x + Game.getProvince(((Integer)this.lRoute.get(0)).intValue()).getTranslateProvincePosX()) * nScale, ((this.vPoints[j]).y - Game.mapCoords
/*  65 */                   .getPosY()) * nScale));
/*     */           }
/*     */         } else {
/*     */           
/*  69 */           for (int j = 0; j < this.iPrecision; j++) {
/*  70 */             nPath.add(new Vector2(((this.vPoints[j]).x + Game.mapCoords.getPosX()) * nScale, ((this.vPoints[j]).y - Game.mapCoords
/*  71 */                   .getPosY()) * nScale));
/*     */           }
/*     */         } 
/*     */         
/*  75 */         if (this.fMovingPercentage < 0.99F) {
/*     */           
/*  77 */           Renderer.shapeDrawer.setColor(new Color(this.ColorLine.r, this.ColorLine.g, this.ColorLine.b, 0.55F));
/*     */         } else {
/*  79 */           Renderer.shapeDrawer.setColor(new Color(this.ColorLine2.r, this.ColorLine2.g, this.ColorLine2.b, 0.55F));
/*     */         } 
/*     */         
/*  82 */         Renderer.shapeDrawer.path((Iterable)nPath, 2.5F * (0.25F + 0.75F * this.fMovingPercentage) * this.widthPercentage * ((Game.mapScale.getCurrentScale() < 1.0F) ? Game.mapScale.getCurrentScale() : 1.0F), JoinType.SMOOTH, true);
/*     */ 
/*     */         
/*  85 */         if (this.fMovingPercentage > 0.99F && Game.getProvince(((Integer)this.lRoute.get(this.lRoute.size() - 1)).intValue()).getDrawProvince()) {
/*  86 */           Renderer.shapeDrawer.setColor(new Color(this.ColorLine2.r, this.ColorLine2.g, this.ColorLine2.b, 0.45F * this.widthPercentage));
/*     */           
/*  88 */           Renderer.shapeDrawer.filledCircle(((this.vPoints[this.vPoints.length - 1]).x + Game.getProvince(((Integer)this.lRoute.get(this.lRoute.size() - 1)).intValue()).getTranslateProvincePosX()) * nScale, ((this.vPoints[this.vPoints.length - 1]).y - Game.mapCoords
/*  89 */               .getPosY()) * nScale, 12.0F * nScale * this.fMovingPercentage * this.widthPercentage);
/*     */           
/*  91 */           Renderer.shapeDrawer.setColor(new Color(this.ColorLine2.r, this.ColorLine2.g, this.ColorLine2.b, 0.6F * this.widthPercentage));
/*     */           
/*  93 */           Renderer.shapeDrawer.circle(((this.vPoints[this.vPoints.length - 1]).x + Game.getProvince(((Integer)this.lRoute.get(this.lRoute.size() - 1)).intValue()).getTranslateProvincePosX()) * nScale, ((this.vPoints[this.vPoints.length - 1]).y - Game.mapCoords
/*  94 */               .getPosY()) * nScale, 16.0F * nScale * this.fMovingPercentage * this.widthPercentage, 2.0F * nScale);
/*     */         } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 102 */         if (this.widthPercentage < 0.05F) {
/* 103 */           return true;
/*     */         }
/*     */       } 
/* 106 */     } catch (Exception ex) {
/* 107 */       CFG.exceptionStack(ex);
/* 108 */       return true;
/*     */     } 
/*     */ 
/*     */     
/* 112 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getShiftPosXY() {
/* 117 */     return 0;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\map\moveUnits\other\MoveUnits_BiggestCities_Diplomacy.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */