/*     */ package aoc.kingdoms.lukasz.map.province;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.jakowski.setting.SettingsProvince;
/*     */ import aoc.kingdoms.lukasz.map.diplomacy.DiplomacyManager;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import com.badlogic.gdx.math.Vector2;
/*     */ import com.badlogic.gdx.utils.Array;
/*     */ import com.badlogic.gdx.utils.GdxRuntimeException;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import space.earlygrey.shapedrawer.JoinType;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ProvinceBorder
/*     */ {
/*  29 */   private List<ProvinceBorderLine> provinceBorderLine = new ArrayList<>();
/*  30 */   private Array<Vector2> nPath = new Array();
/*     */   
/*     */   private int iProvinceBorderLineSize;
/*     */   
/*  34 */   private int iLineWidth = 0;
/*     */   
/*     */   public int withProvinceID;
/*     */   
/*     */   private boolean civilizationBorder = false;
/*     */   
/*     */   private boolean wastelandBorder = false;
/*     */   
/*     */   public boolean isLocked = false;
/*     */   
/*     */   public static final float PROVINCE_BORDER_INTERVAL = 425.0F;
/*     */   
/*  46 */   public long animationTime = 0L;
/*     */ 
/*     */   
/*     */   private int pathLastPointX;
/*     */   
/*     */   private int pathLastPointY;
/*     */   
/*  53 */   public List<Integer> lPointsX = new ArrayList<>();
/*  54 */   public List<Integer> lPointsY = new ArrayList<>();
/*     */   public DrawProvinceBorder drawProvinceBorder;
/*     */   public static DrawCivBorder drawCivBorder;
/*     */   public static DrawCivBorder drawCivBorderWar;
/*     */   
/*     */   public ProvinceBorder(int nWithProvinceID, List<Integer> nPointsX, List<Integer> nPointsY) {
/*  60 */     this.withProvinceID = nWithProvinceID;
/*     */     
/*  62 */     if (nPointsX.size() > 0) {
/*  63 */       this.pathLastPointX = ((Integer)nPointsX.get(nPointsX.size() - 1)).intValue() * Game.mapBG.iMapScale;
/*  64 */       this.pathLastPointY = ((Integer)nPointsY.get(nPointsY.size() - 1)).intValue() * Game.mapBG.iMapScale;
/*     */     } 
/*     */     int i, iSize;
/*  67 */     for (i = 0, iSize = nPointsX.size() - 1; i < iSize; i++) {
/*  68 */       this.provinceBorderLine.add(new ProvinceBorderLine(((Integer)nPointsX
/*  69 */             .get(i)).intValue() * Game.mapBG.iMapScale, ((Integer)nPointsY
/*  70 */             .get(i)).intValue() * Game.mapBG.iMapScale, ((Integer)nPointsX
/*  71 */             .get(i + 1)).intValue() * Game.mapBG.iMapScale, ((Integer)nPointsY
/*  72 */             .get(i + 1)).intValue() * Game.mapBG.iMapScale));
/*     */     }
/*     */     
/*  75 */     for (i = 0, iSize = nPointsX.size(); i < iSize; i++) {
/*  76 */       this.lPointsX.add(nPointsX.get(i));
/*  77 */       this.lPointsY.add(nPointsY.get(i));
/*     */     } 
/*     */     
/*  80 */     this.iProvinceBorderLineSize = this.provinceBorderLine.size();
/*     */     
/*  82 */     for (i = 0; i < this.iProvinceBorderLineSize; i++) {
/*  83 */       this.iLineWidth += ((ProvinceBorderLine)this.provinceBorderLine.get(i)).getWidth();
/*     */     }
/*     */ 
/*     */     
/*  87 */     for (i = 0; i < this.iProvinceBorderLineSize; i++) {
/*  88 */       this.nPath.add(new Vector2(((ProvinceBorderLine)this.provinceBorderLine.get(i)).getPosX(), -((ProvinceBorderLine)this.provinceBorderLine.get(i)).getPosY()));
/*     */     }
/*  90 */     this.nPath.add(new Vector2(this.pathLastPointX, -this.pathLastPointY));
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
/*     */ 
/*     */ 
/*     */   
/*     */   public final void updateDrawProvinceBorder(int nProvinceID) {
/*     */     try {
/* 119 */       if (this.isLocked) {
/*     */         return;
/*     */       }
/*     */       
/* 123 */       if (this.wastelandBorder) {
/* 124 */         if (this.civilizationBorder) {
/* 125 */           if (Game.mapScale.getCurrentScale() >= Game.DRAW_INNER_BORDERS) {
/* 126 */             if (Game.settingsManager.SETTINGS_PROVINCE_BORDER == 1) {
/* 127 */               this.drawProvinceBorder = new DrawProvinceBorder()
/*     */                 {
/*     */                   public void draw(SpriteBatch oSB, int nTranslateProvincePosX, JoinType joinType, float lineWidth) {
/* 130 */                     oSB.setColor(CFG.COLOR_PROVINCE_STRAIGHT);
/* 131 */                     ProvinceBorder.this.drawStraightBorder(oSB, nTranslateProvincePosX);
/*     */                   }
/*     */                 };
/*     */             } else {
/*     */               
/* 136 */               this.drawProvinceBorder = new DrawProvinceBorder()
/*     */                 {
/*     */                   public void draw(SpriteBatch oSB, int nTranslateProvincePosX, JoinType joinType, float lineWidth) {
/* 139 */                     ProvinceBorder.this.drawStraightBorder_Shape(nTranslateProvincePosX, joinType, lineWidth);
/*     */                   }
/*     */                 };
/*     */ 
/*     */             
/*     */             }
/*     */ 
/*     */ 
/*     */           
/*     */           }
/* 149 */           else if (Game.mapScale.getCurrentScale() > SettingsProvince.value.DRAW_BORDERS) {
/* 150 */             this.drawProvinceBorder = new DrawProvinceBorder()
/*     */               {
/*     */                 public void draw(SpriteBatch oSB, int nTranslateProvincePosX, JoinType joinType, float lineWidth) {
/* 153 */                   ProvinceBorder.this.drawStraightBorder_Shape2(nTranslateProvincePosX, joinType, lineWidth);
/*     */                 }
/*     */               };
/*     */           } else {
/*     */             
/* 158 */             this.drawProvinceBorder = new DrawProvinceBorder()
/*     */               {
/*     */ 
/*     */ 
/*     */                 
/*     */                 public void draw(SpriteBatch oSB, int nTranslateProvincePosX, JoinType joinType, float lineWidth) {}
/*     */               };
/*     */           } 
/*     */         } else {
/* 167 */           this.drawProvinceBorder = new DrawProvinceBorder()
/*     */             {
/*     */               public void draw(SpriteBatch oSB, int nTranslateProvincePosX, JoinType joinType, float lineWidth) {
/* 170 */                 oSB.setColor(CFG.COLOR_PROVINCE_STRAIGHT);
/* 171 */                 ProvinceBorder.this.drawStraightBorder(oSB, nTranslateProvincePosX);
/*     */               }
/*     */             };
/*     */         }
/*     */       
/* 176 */       } else if (this.civilizationBorder) {
/* 177 */         if (Game.mapScale.getCurrentScale() >= Game.DRAW_INNER_BORDERS) {
/* 178 */           if (Game.settingsManager.SETTINGS_PROVINCE_BORDER == 1) {
/* 179 */             this.drawProvinceBorder = new DrawProvinceBorder()
/*     */               {
/*     */                 public void draw(SpriteBatch oSB, int nTranslateProvincePosX, JoinType joinType, float lineWidth) {
/* 182 */                   oSB.setColor(CFG.COLOR_PROVINCE_STRAIGHT);
/* 183 */                   ProvinceBorder.this.drawStraightBorder(oSB, nTranslateProvincePosX);
/*     */                 }
/*     */               };
/*     */           
/*     */           }
/* 188 */           else if (GameValues.provinceBorderWar.ENABLE_WAR_BORDER && (DiplomacyManager.isAtWar(Game.player.iCivID, Game.getProvince(nProvinceID).getCivID()) || DiplomacyManager.isAtWar(Game.player.iCivID, Game.getProvince(this.withProvinceID).getCivID()))) {
/* 189 */             this.drawProvinceBorder = new DrawProvinceBorder()
/*     */               {
/*     */                 public void draw(SpriteBatch oSB, int nTranslateProvincePosX, JoinType joinType, float lineWidth) {
/* 192 */                   ProvinceBorder.this.drawStraightBorder_ShapeWar(nTranslateProvincePosX, joinType, lineWidth);
/*     */                 }
/*     */               };
/*     */           } else {
/*     */             
/* 197 */             this.drawProvinceBorder = new DrawProvinceBorder()
/*     */               {
/*     */                 public void draw(SpriteBatch oSB, int nTranslateProvincePosX, JoinType joinType, float lineWidth) {
/* 200 */                   ProvinceBorder.this.drawStraightBorder_Shape(nTranslateProvincePosX, joinType, lineWidth);
/*     */                 }
/*     */               };
/*     */           }
/*     */         
/*     */         }
/* 206 */         else if (Game.mapScale.getCurrentScale() > SettingsProvince.value.DRAW_BORDERS) {
/* 207 */           this.drawProvinceBorder = new DrawProvinceBorder()
/*     */             {
/*     */               public void draw(SpriteBatch oSB, int nTranslateProvincePosX, JoinType joinType, float lineWidth) {
/* 210 */                 ProvinceBorder.this.drawStraightBorder_Shape2(nTranslateProvincePosX, joinType, lineWidth);
/*     */               }
/*     */             };
/*     */         } else {
/*     */           
/* 215 */           this.drawProvinceBorder = new DrawProvinceBorder()
/*     */             {
/*     */ 
/*     */ 
/*     */ 
/*     */               
/*     */               public void draw(SpriteBatch oSB, int nTranslateProvincePosX, JoinType joinType, float lineWidth) {}
/*     */             };
/*     */         } 
/* 224 */       } else if (Game.getProvince(nProvinceID).getWasteland() >= 0) {
/* 225 */         this.drawProvinceBorder = new DrawProvinceBorder()
/*     */           {
/*     */ 
/*     */ 
/*     */ 
/*     */             
/*     */             public void draw(SpriteBatch oSB, int nTranslateProvincePosX, JoinType joinType, float lineWidth) {}
/*     */           };
/* 233 */       } else if (Game.mapScale.getCurrentScale() >= Game.DRAW_INNER_BORDERS) {
/* 234 */         this.animationTime = CFG.currentTimeMillis;
/*     */         
/* 236 */         if (Game.getProvince(nProvinceID).getSeaProvince() || Game.getProvince(this.withProvinceID).getSeaProvince()) {
/* 237 */           if (Game.getProvince(nProvinceID).getSeaProvince() && Game.getProvince(this.withProvinceID).getSeaProvince()) {
/* 238 */             this.drawProvinceBorder = new DrawProvinceBorder()
/*     */               {
/*     */                 public void draw(SpriteBatch oSB, int nTranslateProvincePosX, JoinType joinType, float lineWidth) {
/* 241 */                   float tempPerc = (float)(CFG.currentTimeMillis - ProvinceBorder.this.animationTime) / 425.0F;
/*     */                   
/* 243 */                   if (tempPerc >= 1.0F) {
/* 244 */                     oSB.setColor(CFG.COLOR_PROVINCE_SEABYSEA);
/* 245 */                     ProvinceBorder.this.drawStraightBorder(oSB, nTranslateProvincePosX);
/*     */ 
/*     */                     
/* 248 */                     ProvinceBorder.this.drawProvinceBorder = new ProvinceBorder.DrawProvinceBorder()
/*     */                       {
/*     */                         public void draw(SpriteBatch oSB, int nTranslateProvincePosX, JoinType joinType, float lineWidth) {
/* 251 */                           oSB.setColor(CFG.COLOR_PROVINCE_SEABYSEA);
/* 252 */                           ProvinceBorder.this.drawStraightBorder(oSB, nTranslateProvincePosX);
/*     */                         }
/*     */                       };
/*     */                   }
/*     */                   else {
/*     */                     
/* 258 */                     oSB.setColor(CFG.COLOR_PROVINCE_SEABYSEA);
/* 259 */                     ProvinceBorder.this.drawStraightBorder_Percentage(oSB, nTranslateProvincePosX, tempPerc);
/*     */                   }
/*     */                 
/*     */                 }
/*     */               };
/*     */           }
/*     */           else {
/*     */             
/* 267 */             this.drawProvinceBorder = new DrawProvinceBorder()
/*     */               {
/*     */ 
/*     */ 
/*     */                 
/*     */                 public void draw(SpriteBatch oSB, int nTranslateProvincePosX, JoinType joinType, float lineWidth) {}
/*     */               };
/*     */           } 
/*     */         } else {
/* 276 */           this.drawProvinceBorder = new DrawProvinceBorder()
/*     */             {
/*     */               public void draw(SpriteBatch oSB, int nTranslateProvincePosX, JoinType joinType, float lineWidth) {
/* 279 */                 oSB.setColor(CFG.COLOR_PROVINCE_DASHED);
/*     */                 
/* 281 */                 float tempPerc = (float)(CFG.currentTimeMillis - ProvinceBorder.this.animationTime) / 425.0F;
/*     */                 
/* 283 */                 if (tempPerc >= 1.0F) {
/* 284 */                   ProvinceBorder.this.drawDashedBorder_Percentage(oSB, nTranslateProvincePosX, 1.0F);
/*     */                   
/* 286 */                   ProvinceBorder.this.drawProvinceBorder = new ProvinceBorder.DrawProvinceBorder()
/*     */                     {
/*     */                       public void draw(SpriteBatch oSB, int nTranslateProvincePosX, JoinType joinType, float lineWidth) {
/* 289 */                         oSB.setColor(CFG.COLOR_PROVINCE_DASHED);
/* 290 */                         ProvinceBorder.this.drawInnerBorder(oSB, nTranslateProvincePosX);
/*     */                       }
/*     */                     };
/*     */                 
/*     */                 }
/*     */                 else {
/*     */                   
/* 297 */                   ProvinceBorder.this.drawDashedBorder_Percentage(oSB, nTranslateProvincePosX, tempPerc);
/*     */                 } 
/*     */               }
/*     */             };
/*     */         } 
/*     */       } else {
/*     */         
/* 304 */         this.animationTime = CFG.currentTimeMillis;
/*     */         
/* 306 */         if (Game.getProvince(nProvinceID).getSeaProvince() || Game.getProvince(this.withProvinceID).getSeaProvince()) {
/* 307 */           if (Game.getProvince(nProvinceID).getSeaProvince() && Game.getProvince(this.withProvinceID).getSeaProvince()) {
/* 308 */             this.drawProvinceBorder = new DrawProvinceBorder()
/*     */               {
/*     */                 public void draw(SpriteBatch oSB, int nTranslateProvincePosX, JoinType joinType, float lineWidth) {
/* 311 */                   float tempPerc = (float)(CFG.currentTimeMillis - ProvinceBorder.this.animationTime) / 425.0F;
/*     */                   
/* 313 */                   if (tempPerc >= 1.0F) {
/* 314 */                     ProvinceBorder.this.drawProvinceBorder = new ProvinceBorder.DrawProvinceBorder()
/*     */                       {
/*     */ 
/*     */ 
/*     */                         
/*     */                         public void draw(SpriteBatch oSB, int nTranslateProvincePosX, JoinType joinType, float lineWidth) {}
/*     */                       };
/*     */                   } else {
/* 322 */                     oSB.setColor(CFG.COLOR_PROVINCE_SEABYSEA);
/* 323 */                     ProvinceBorder.this.drawStraightBorder(oSB, nTranslateProvincePosX);
/*     */                   }
/*     */                 
/*     */                 }
/*     */               };
/*     */           }
/*     */           else {
/*     */             
/* 331 */             this.drawProvinceBorder = new DrawProvinceBorder()
/*     */               {
/*     */ 
/*     */ 
/*     */                 
/*     */                 public void draw(SpriteBatch oSB, int nTranslateProvincePosX, JoinType joinType, float lineWidth) {}
/*     */               };
/*     */           } 
/*     */         } else {
/* 340 */           this.drawProvinceBorder = new DrawProvinceBorder()
/*     */             {
/*     */               public void draw(SpriteBatch oSB, int nTranslateProvincePosX, JoinType joinType, float lineWidth) {
/* 343 */                 oSB.setColor(CFG.COLOR_PROVINCE_DASHED);
/*     */                 
/* 345 */                 float tempPerc = (float)(CFG.currentTimeMillis - ProvinceBorder.this.animationTime) / 425.0F;
/*     */                 
/* 347 */                 if (tempPerc >= 1.0F) {
/* 348 */                   ProvinceBorder.this.drawDashedBorder_Percentage(oSB, nTranslateProvincePosX, 0.0F);
/*     */                   
/* 350 */                   ProvinceBorder.this.drawProvinceBorder = new ProvinceBorder.DrawProvinceBorder()
/*     */                     {
/*     */ 
/*     */ 
/*     */                       
/*     */                       public void draw(SpriteBatch oSB, int nTranslateProvincePosX, JoinType joinType, float lineWidth) {}
/*     */                     };
/*     */                 } else {
/* 358 */                   ProvinceBorder.this.drawDashedBorder_Percentage(oSB, nTranslateProvincePosX, 1.0F - tempPerc);
/*     */                 }
/*     */               
/*     */               }
/*     */             };
/*     */         }
/*     */       
/*     */       } 
/* 366 */     } catch (GdxRuntimeException ex) {
/* 367 */       CFG.exceptionStack((Throwable)ex);
/*     */     } 
/*     */   }
/*     */   
/*     */   public final void updateDrawProvinceBorder_ActiveProvince() {
/* 372 */     this.isLocked = true;
/*     */     
/* 374 */     this.drawProvinceBorder = new DrawProvinceBorder()
/*     */       {
/*     */         public void draw(SpriteBatch oSB, int nTranslateProvincePosX, JoinType joinType, float lineWidth) {
/* 377 */           if (Game.mapScale.getCurrentScale() >= Game.DRAW_INNER_BORDERS) {
/*     */             
/* 379 */             if (ProvinceBorder.this.getIsCivilizationBorder() || ProvinceBorder.this.getIsWastelandBorder()) {
/* 380 */               ProvinceBorder.this.drawStraightBorder_Shape(nTranslateProvincePosX, joinType, lineWidth);
/* 381 */               Renderer.oSBBorder.end();
/* 382 */               Renderer.oSBBorder.begin();
/*     */             } 
/*     */             
/* 385 */             oSB.setColor(new Color(CFG.COLOR_PROVINCE_ACTIVE_PROVINCE_BORDER.r, CFG.COLOR_PROVINCE_ACTIVE_PROVINCE_BORDER.g, CFG.COLOR_PROVINCE_ACTIVE_PROVINCE_BORDER.b, Game.activeProvince_Animation_Data.getBorderAlpha() / 255.0F));
/* 386 */             ProvinceBorder.this.drawDashedBorder(oSB, ProvinceBorderManager.iLineOffset, nTranslateProvincePosX);
/*     */           
/*     */           }
/* 389 */           else if (ProvinceBorder.this.getIsCivilizationBorder() || ProvinceBorder.this.getIsWastelandBorder()) {
/* 390 */             if (Game.mapScale.getCurrentScale() >= Game.DRAW_INNER_BORDERS) {
/* 391 */               ProvinceBorder.this.drawStraightBorder_Shape(nTranslateProvincePosX, joinType, lineWidth);
/*     */             } else {
/*     */               
/* 394 */               ProvinceBorder.this.drawStraightBorder_Shape2(nTranslateProvincePosX, joinType, lineWidth);
/*     */             } 
/*     */           } 
/*     */         }
/*     */       };
/*     */   }
/*     */ 
/*     */   
/*     */   public final void updateDrawProvinceBorder_ActiveCivilizationBorder() {
/* 403 */     this.isLocked = true;
/*     */     
/* 405 */     this.drawProvinceBorder = new DrawProvinceBorder()
/*     */       {
/*     */         public void draw(SpriteBatch oSB, int nTranslateProvincePosX, JoinType joinType, float lineWidth) {
/* 408 */           oSB.setColor(CFG.COLOR_PROVINCE_ACTIVE_PROVINCE_BORDER);
/* 409 */           ProvinceBorder.this.drawStraightBorder_Shape(nTranslateProvincePosX, joinType, lineWidth, CFG.COLOR_PROVINCE_ACTIVE_PROVINCE_BORDER, CFG.COLOR_PROVINCE_ACTIVE_PROVINCE_BORDER2);
/*     */         }
/*     */       };
/*     */   } public static interface DrawProvinceBorder {
/*     */     void draw(SpriteBatch param1SpriteBatch, int param1Int, JoinType param1JoinType, float param1Float); }
/*     */   public final void updateDrawProvinceBorder_RelationUp() {
/* 415 */     this.isLocked = true;
/*     */     
/* 417 */     this.drawProvinceBorder = new DrawProvinceBorder()
/*     */       {
/*     */         public void draw(SpriteBatch oSB, int nTranslateProvincePosX, JoinType joinType, float lineWidth) {
/* 420 */           oSB.setColor(Colors.HOVER_POSITIVE);
/* 421 */           ProvinceBorder.this.drawStraightBorder_Shape(nTranslateProvincePosX, joinType, lineWidth, Colors.HOVER_POSITIVE, new Color(Colors.HOVER_POSITIVE.r, Colors.HOVER_POSITIVE.g, Colors.HOVER_POSITIVE.b, CFG.COLOR_PROVINCE_ACTIVE_PROVINCE_BORDER2.a));
/*     */         }
/*     */       };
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
/*     */   public static final void updateDrawCivBorder() {
/* 436 */     if (Game.settingsManager.SETTINGS_PROVINCE_BORDER == 0) {
/* 437 */       drawCivBorder = new DrawCivBorder()
/*     */         {
/*     */           public void drawCivBorder(int nTranslateProvincePosX, JoinType joinType, float lineWidth, Color nColor, Color nColor2, Array<Vector2> nPath, float offsetX, float offsetY) {}
/*     */         };
/*     */ 
/*     */ 
/*     */       
/* 444 */       drawCivBorderWar = new DrawCivBorder()
/*     */         {
/*     */ 
/*     */ 
/*     */           
/*     */           public void drawCivBorder(int nTranslateProvincePosX, JoinType joinType, float lineWidth, Color nColor, Color nColor2, Array<Vector2> nPath, float offsetX, float offsetY) {}
/*     */         };
/* 451 */     } else if (Game.settingsManager.SETTINGS_PROVINCE_BORDER == 1) {
/* 452 */       drawCivBorder = new DrawCivBorder()
/*     */         {
/*     */           public void drawCivBorder(int nTranslateProvincePosX, JoinType joinType, float lineWidth, Color nColor, Color nColor2, Array<Vector2> nPath, float offsetX, float offsetY) {}
/*     */         };
/*     */ 
/*     */ 
/*     */       
/* 459 */       drawCivBorderWar = new DrawCivBorder()
/*     */         {
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*     */           public void drawCivBorder(int nTranslateProvincePosX, JoinType joinType, float lineWidth, Color nColor, Color nColor2, Array<Vector2> nPath, float offsetX, float offsetY) {}
/*     */         };
/* 467 */     } else if (SettingsProvince.value.ENABLE_DOUBLE_BORDER && Game.settingsManager.DOUBLE_BORDER) {
/* 468 */       drawCivBorder = new DrawCivBorder()
/*     */         {
/*     */           public void drawCivBorder(int nTranslateProvincePosX, JoinType joinType, float lineWidth, Color nColor, Color nColor2, Array<Vector2> nPath, float offsetX, float offsetY) {
/* 471 */             Renderer.shapeDrawer.path2_Double((Iterable)nPath, lineWidth, joinType, true, offsetX, offsetY, ProvinceDraw.joinType_Shadow, ProvinceBorder.pathProvinceBorderExtraWidth, nColor, nColor2);
/*     */           }
/*     */         };
/*     */       
/* 475 */       drawCivBorderWar = new DrawCivBorder()
/*     */         {
/*     */           public void drawCivBorder(int nTranslateProvincePosX, JoinType joinType, float lineWidth, Color nColor, Color nColor2, Array<Vector2> nPath, float offsetX, float offsetY) {
/* 478 */             Renderer.shapeDrawer.path2_Double((Iterable)nPath, lineWidth, joinType, true, nTranslateProvincePosX, ProvinceBorder.mapCordsPosY, ProvinceDraw.joinType_Shadow, ProvinceBorder.pathProvinceBorderExtraWidth, CFG.COLOR_PROVINCE_STRAIGHT_WAR_ACTIVE, CFG.COLOR_PROVINCE_STRAIGHT2_WAR);
/*     */           }
/*     */         };
/*     */     } else {
/*     */       
/* 483 */       drawCivBorder = new DrawCivBorder()
/*     */         {
/*     */           public void drawCivBorder(int nTranslateProvincePosX, JoinType joinType, float lineWidth, Color nColor, Color nColor2, Array<Vector2> nPath, float offsetX, float offsetY) {
/* 486 */             Renderer.shapeDrawer.setColor(nColor);
/* 487 */             Renderer.shapeDrawer.path2((Iterable)nPath, ProvinceBorder.pathProvinceBorderExtraWidth2, joinType, true, offsetX, offsetY);
/*     */           }
/*     */         };
/*     */       
/* 491 */       drawCivBorderWar = new DrawCivBorder()
/*     */         {
/*     */           public void drawCivBorder(int nTranslateProvincePosX, JoinType joinType, float lineWidth, Color nColor, Color nColor2, Array<Vector2> nPath, float offsetX, float offsetY) {
/* 494 */             Renderer.shapeDrawer.setColor(CFG.COLOR_PROVINCE_STRAIGHT_WAR_ACTIVE);
/* 495 */             Renderer.shapeDrawer.path2((Iterable)nPath, ProvinceBorder.pathProvinceBorderExtraWidth2, joinType, true, offsetX, offsetY);
/*     */           }
/*     */         };
/*     */     } 
/*     */   }
/*     */   
/*     */   public static interface DrawCivBorder {
/*     */     void drawCivBorder(int param1Int, JoinType param1JoinType, float param1Float1, Color param1Color1, Color param1Color2, Array<Vector2> param1Array, float param1Float2, float param1Float3); }
/*     */   
/* 504 */   public static int mapCordsPosY = 0;
/* 505 */   public static float pathProvinceBorderExtraWidth = 1.0F;
/* 506 */   public static float pathProvinceBorderExtraWidth2 = 1.0F;
/*     */ 
/*     */   
/*     */   public final void drawStraightBorder_Shape(int nTranslateProvincePosX, JoinType joinType, float lineWidth, Color nColor, Color nColor2) {
/* 510 */     drawCivBorder.drawCivBorder(nTranslateProvincePosX, joinType, lineWidth, nColor, nColor2, this.nPath, nTranslateProvincePosX, mapCordsPosY);
/*     */   }
/*     */   
/*     */   public final void drawStraightBorder_Shape2(int nTranslateProvincePosX, JoinType joinType, float lineWidth, Color nColor) {
/* 514 */     Renderer.shapeDrawer.setColor(new Color(nColor.r, nColor.g, nColor.b, nColor.a));
/* 515 */     Renderer.shapeDrawer.path2((Iterable)this.nPath, lineWidth, joinType, true, nTranslateProvincePosX, mapCordsPosY);
/*     */     
/* 517 */     Renderer.shapeDrawer.setColor(nColor);
/* 518 */     Renderer.shapeDrawer.path((Iterable)this.nPath, pathProvinceBorderExtraWidth2, joinType, true);
/*     */   }
/*     */   
/*     */   public final void drawStraightBorder_Shape(int nTranslateProvincePosX, JoinType joinType, float lineWidth) {
/* 522 */     drawCivBorder.drawCivBorder(nTranslateProvincePosX, joinType, lineWidth, CFG.COLOR_PROVINCE_STRAIGHT, CFG.COLOR_PROVINCE_STRAIGHT2, this.nPath, nTranslateProvincePosX, mapCordsPosY);
/*     */   }
/*     */   
/*     */   public final void drawStraightBorder_ShapeWar(int nTranslateProvincePosX, JoinType joinType, float lineWidth) {
/* 526 */     drawCivBorderWar.drawCivBorder(nTranslateProvincePosX, joinType, lineWidth, CFG.COLOR_PROVINCE_STRAIGHT, CFG.COLOR_PROVINCE_STRAIGHT2, this.nPath, nTranslateProvincePosX, mapCordsPosY);
/*     */   }
/*     */   
/*     */   public final void drawStraightBorder_Shape2(int nTranslateProvincePosX, JoinType joinType, float lineWidth) {
/* 530 */     Renderer.shapeDrawer.setColor(CFG.COLOR_PROVINCE_STRAIGHT);
/* 531 */     Renderer.shapeDrawer.path2((Iterable)this.nPath, pathProvinceBorderExtraWidth2, ProvinceDraw.joinType_Shadow, true, nTranslateProvincePosX, mapCordsPosY);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void drawStraightBorder_Shape_Sea(int nTranslateProvincePosX, JoinType joinType, float lineWidth) {
/* 538 */     Renderer.shapeDrawer.setColor(new Color(CFG.COLOR_PROVINCE_SEABYSEA.r, CFG.COLOR_PROVINCE_SEABYSEA.g, CFG.COLOR_PROVINCE_SEABYSEA.b, 0.05F));
/* 539 */     Renderer.shapeDrawer.path2((Iterable)this.nPath, lineWidth, joinType, true, nTranslateProvincePosX, mapCordsPosY);
/*     */   }
/*     */   
/*     */   public final void drawStraightBorder_Shape_Sea(int nTranslateProvincePosX, JoinType joinType, float lineWidth, float fPercentage) {
/* 543 */     Renderer.shapeDrawer.setColor(new Color(CFG.COLOR_PROVINCE_SEABYSEA.r, CFG.COLOR_PROVINCE_SEABYSEA.g, CFG.COLOR_PROVINCE_SEABYSEA.b, 0.05F * fPercentage));
/* 544 */     Renderer.shapeDrawer.path2((Iterable)this.nPath, lineWidth, joinType, true, nTranslateProvincePosX, mapCordsPosY);
/*     */   }
/*     */   
/*     */   public final void drawStraightBorder_Shape_ActiveProvince(int nTranslateProvincePosX, JoinType joinType, float lineWidth) {
/* 548 */     Renderer.shapeDrawer.setColor(new Color(0.0F, 0.0F, 0.0F, 0.3F));
/* 549 */     Renderer.shapeDrawer.path2((Iterable)this.nPath, pathProvinceBorderExtraWidth, ProvinceDraw.joinType_Shadow, true, nTranslateProvincePosX, mapCordsPosY);
/*     */   }
/*     */   
/*     */   public final void drawStraightBorder(SpriteBatch oSB, int nTranslateProvincePosX) {
/* 553 */     for (int i = 0; i < this.iProvinceBorderLineSize; i++) {
/* 554 */       ProvinceBorderLine borderLine = this.provinceBorderLine.get(i);
/*     */       
/* 556 */       Images.pix.draw2(oSB, nTranslateProvincePosX + borderLine.getPosX(), Game.mapCoords.getPosY() + borderLine.getPosY(), borderLine.getWidth(), 1, borderLine.getAngle());
/*     */     } 
/*     */   }
/*     */   
/*     */   protected final void drawStraightBorder_Percentage(SpriteBatch oSB, int nTranslateProvincePosX, float fPercent) {
/* 561 */     int lineWidth = (int)(this.iLineWidth * fPercent);
/*     */     
/* 563 */     for (int i = 0, currentWidth = 0; i < this.iProvinceBorderLineSize && currentWidth <= lineWidth; i++) {
/* 564 */       ProvinceBorderLine borderLine = this.provinceBorderLine.get(i);
/*     */       
/* 566 */       Images.pix.draw2(oSB, nTranslateProvincePosX + borderLine.getPosX(), Game.mapCoords.getPosY() + borderLine.getPosY(), borderLine.getWidth(), 1, borderLine.getAngle(), currentWidth);
/*     */       
/* 568 */       currentWidth += borderLine.getWidth();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void drawInnerBorder_Shape(int nTranslateProvincePosX) {}
/*     */ 
/*     */   
/*     */   public final void drawInnerBorder(SpriteBatch oSB, int nTranslateProvincePosX) {
/* 578 */     drawDashedBorder(oSB, 0, nTranslateProvincePosX);
/*     */   }
/*     */   
/*     */   public final void drawDashedBorder(SpriteBatch oSB, int offsetX, int nTranslateProvincePosX) {
/* 582 */     for (int i = 0; i < this.iProvinceBorderLineSize; i++) {
/* 583 */       ProvinceBorderLine borderLine = this.provinceBorderLine.get(i);
/*     */       
/* 585 */       Images.imgLine_32.draw2(oSB, nTranslateProvincePosX + borderLine.getPosX(), Game.mapCoords.getPosY() + borderLine.getPosY(), borderLine.getWidth(), 1, borderLine.getAngle(), offsetX);
/*     */       
/* 587 */       offsetX += borderLine.getWidth();
/*     */     } 
/*     */   }
/*     */   
/*     */   protected final void drawDashedBorder_Percentage(SpriteBatch oSB, int nTranslateProvincePosX, float fPercent) {
/* 592 */     int lineWidth = (int)(this.iLineWidth * fPercent);
/*     */     
/* 594 */     for (int i = 0, currentWidth = 0; i < this.iProvinceBorderLineSize && currentWidth <= lineWidth; i++) {
/* 595 */       ProvinceBorderLine borderLine = this.provinceBorderLine.get(i);
/*     */       
/* 597 */       Images.imgLine_32.draw2(oSB, nTranslateProvincePosX + borderLine.getPosX(), Game.mapCoords.getPosY() + borderLine.getPosY(), borderLine.getWidth(), 1, borderLine.getAngle(), currentWidth);
/*     */       
/* 599 */       currentWidth += borderLine.getWidth();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final int getWithProvinceID() {
/* 606 */     return this.withProvinceID;
/*     */   }
/*     */   
/*     */   public final boolean getIsWastelandBorder() {
/* 610 */     return this.wastelandBorder;
/*     */   }
/*     */   
/*     */   public final boolean getIsCivilizationBorder() {
/* 614 */     return this.civilizationBorder;
/*     */   }
/*     */   
/*     */   public final void setIsCivilizationBorder(boolean civilizationBorder, int iProvinceID) {
/* 618 */     this.civilizationBorder = civilizationBorder;
/*     */     
/* 620 */     updateDrawProvinceBorder(iProvinceID);
/*     */   }
/*     */   
/*     */   public final void setIsCivilizationBorder_Just(boolean civilizationBorder, int iProvinceID) {
/* 624 */     this.civilizationBorder = civilizationBorder;
/*     */   }
/*     */   
/*     */   protected final void setIsWastelandBorder(boolean wastelandBorder, int iProvinceID) {
/* 628 */     this.wastelandBorder = wastelandBorder;
/*     */     
/* 630 */     updateDrawProvinceBorder(iProvinceID);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\map\province\ProvinceBorder.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */