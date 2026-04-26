/*     */ package aoc.kingdoms.lukasz.menu_element;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.jakowski.Touch;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import com.badlogic.gdx.math.Rectangle;
/*     */ import com.badlogic.gdx.scenes.scene2d.utils.ScissorStack;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class Minimap
/*     */   extends MenuElement
/*     */ {
/*     */   private int iWindowPosX;
/*     */   private int iWindowPosY;
/*     */   private int iWidnowHeight;
/*  20 */   public static int minimapBoxBorder = 0;
/*     */   
/*  22 */   public final Color boxColor = new Color(0.0F, 0.0F, 0.0F, 1.0F);
/*     */ 
/*     */ 
/*     */   
/*     */   public Minimap(int nPosX, int nPosY) {
/*  27 */     this.typeOfElement = MenuElement_Type.MINIMAP;
/*     */     
/*  29 */     setPosX(nPosX);
/*  30 */     setPosY(nPosY);
/*     */     
/*  32 */     setWidth(Game.mapBG.iMinimapWidth);
/*  33 */     setHeight(Game.mapBG.iMinimapHeight);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {
/*     */     try {
/*  41 */       Game.mapBG.minimapOfCivilizations.draw(oSB, getPosX() + getPadding() + iTranslateX, getPosY() + getPadding() + iTranslateY, false, true);
/*  42 */     } catch (Exception ex) {
/*  43 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */     
/*     */     try {
/*  47 */       oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.2F));
/*  48 */       if (Game.mapBG.fMinimapScaled_Scale != 1.0F) {
/*  49 */         Rectangle clipBounds = new Rectangle((getPosX() + iTranslateX), (CFG.GAME_HEIGHT - getPosY() - iTranslateY), getWidth(), -getHeight());
/*  50 */         oSB.flush();
/*  51 */         ScissorStack.pushScissors(clipBounds);
/*     */         
/*  53 */         this.iWindowPosX = (int)(-(Game.mapCoords.getPosX() + Game.mapBG.iMinimapScaled_PosX) / Game.mapBG.getMinimapScaled_ScaleX() - ((Game.mapBG.minimapBelowZero && -Game.mapCoords.getPosX() > Game.mapBG.getWidth() - Game.mapBG.getWidth() / Game.mapBG.fMinimapScaled_Scale) ? (Game.mapBG.getWidth() / Game.mapBG.getMinimapScaled_ScaleX()) : 0.0F));
/*  54 */         this.iWindowPosY = (int)(-(Game.mapCoords.getPosY() + Game.mapBG.iMinimapScaled_PosY) / Game.mapBG.getMinimapScaled_ScaleY());
/*  55 */         this.iWidnowHeight = (int)((this.iWindowPosY + CFG.GAME_HEIGHT / Game.mapBG.getMinimapScaled_ScaleY() / Game.mapScale.getCurrentScale() > Game.mapBG.minimapOfCivilizations.getHeight()) ? (Game.mapBG.minimapOfCivilizations.getHeight() - this.iWindowPosY) : (CFG.GAME_HEIGHT / Game.mapBG.getMinimapScaled_ScaleY() / Game.mapScale.getCurrentScale()));
/*     */         
/*  57 */         Renderer.drawRect(oSB, 
/*  58 */             getPosX() + this.iWindowPosX - 1 + iTranslateX + getPadding(), 1 + 
/*  59 */             getPosY() + this.iWindowPosY - 1 + iTranslateY + getPadding(), 2 + 
/*  60 */             (int)((CFG.GAME_WIDTH / Game.mapBG.getMinimapScaled_ScaleX() / Game.mapScale.getCurrentScale() + this.iWindowPosX > Game.mapBG.minimapOfCivilizations.getWidth()) ? (Game.mapBG.minimapOfCivilizations.getWidth() - this.iWindowPosX) : (CFG.GAME_WIDTH / Game.mapBG.getMinimapScaled_ScaleX() / Game.mapScale.getCurrentScale())), this.iWidnowHeight + 2);
/*     */ 
/*     */         
/*  63 */         oSB.setColor(new Color(1.0F, 1.0F, 1.0F, 0.6F));
/*     */         
/*  65 */         Renderer.drawRect(oSB, 
/*  66 */             getPosX() + this.iWindowPosX + iTranslateX + getPadding(), 1 + 
/*  67 */             getPosY() + this.iWindowPosY + iTranslateY + getPadding(), 
/*  68 */             (int)((CFG.GAME_WIDTH / Game.mapBG.getMinimapScaled_ScaleX() / Game.mapScale.getCurrentScale() + this.iWindowPosX > Game.mapBG.minimapOfCivilizations.getWidth()) ? (Game.mapBG.minimapOfCivilizations.getWidth() - this.iWindowPosX) : (CFG.GAME_WIDTH / Game.mapBG.getMinimapScaled_ScaleX() / Game.mapScale.getCurrentScale())), this.iWidnowHeight);
/*     */ 
/*     */         
/*     */         try {
/*  72 */           oSB.flush();
/*  73 */           ScissorStack.popScissors();
/*  74 */         } catch (Exception ex) {
/*  75 */           CFG.exceptionStack(ex);
/*     */         } 
/*     */       } else {
/*     */         
/*  79 */         this.iWindowPosX = (int)(-Game.mapCoords.getPosX() / Game.mapBG.fMinimapScaleX);
/*  80 */         this.iWindowPosY = (int)((-Game.mapCoords.getPosY() / Game.mapBG.fMinimapScaleY < 0.0F) ? 0.0F : (-Game.mapCoords.getPosY() / Game.mapBG.fMinimapScaleY));
/*  81 */         this.iWidnowHeight = (int)((this.iWindowPosY + CFG.GAME_HEIGHT / Game.mapBG.fMinimapScaleY / Game.mapScale.getCurrentScale() > Game.mapBG.minimapOfCivilizations.getHeight()) ? (Game.mapBG.minimapOfCivilizations.getHeight() - this.iWindowPosY) : (CFG.GAME_HEIGHT / Game.mapBG.fMinimapScaleY / Game.mapScale.getCurrentScale()));
/*     */         
/*  83 */         Renderer.drawRect(oSB, 
/*  84 */             getPosX() + this.iWindowPosX - 1 + iTranslateX + getPadding(), 1 + 
/*  85 */             getPosY() + this.iWindowPosY - 1 + iTranslateY + getPadding(), 2 + 
/*  86 */             (int)((CFG.GAME_WIDTH / Game.mapBG.fMinimapScaleX / Game.mapScale.getCurrentScale() + this.iWindowPosX > Game.mapBG.minimapOfCivilizations.getWidth()) ? (Game.mapBG.minimapOfCivilizations.getWidth() - this.iWindowPosX) : (CFG.GAME_WIDTH / Game.mapBG.fMinimapScaleX / Game.mapScale.getCurrentScale())), this.iWidnowHeight + 2);
/*     */ 
/*     */         
/*  89 */         oSB.setColor(new Color(1.0F, 1.0F, 1.0F, 0.6F));
/*     */         
/*  91 */         Renderer.drawRect(oSB, 
/*  92 */             getPosX() + this.iWindowPosX + iTranslateX + getPadding(), 1 + 
/*  93 */             getPosY() + this.iWindowPosY + iTranslateY + getPadding(), 
/*  94 */             (int)((CFG.GAME_WIDTH / Game.mapBG.fMinimapScaleX / Game.mapScale.getCurrentScale() + this.iWindowPosX > Game.mapBG.minimapOfCivilizations.getWidth()) ? (Game.mapBG.minimapOfCivilizations.getWidth() - this.iWindowPosX) : (CFG.GAME_WIDTH / Game.mapBG.fMinimapScaleX / Game.mapScale.getCurrentScale())), this.iWidnowHeight);
/*     */ 
/*     */         
/*  97 */         if (Game.mapCoords.getSecondSideOfMap()) {
/*  98 */           oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.2F));
/*     */           
/* 100 */           Renderer.drawRect(oSB, 
/* 101 */               getPosX() + iTranslateX + getPadding(), 
/* 102 */               getPosY() + 1 + this.iWindowPosY + iTranslateY + getPadding(), 
/* 103 */               (int)Math.abs(CFG.GAME_WIDTH / Game.mapScale.getCurrentScale() / Game.mapBG.fMinimapScaleX - (Game.mapBG.getWidth() + Game.mapCoords.getPosX()) / Game.mapBG.fMinimapScaleX), this.iWidnowHeight);
/*     */ 
/*     */           
/* 106 */           oSB.setColor(new Color(1.0F, 1.0F, 1.0F, 0.6F));
/*     */           
/* 108 */           Renderer.drawRect(oSB, 
/* 109 */               getPosX() + iTranslateX + getPadding(), 
/* 110 */               getPosY() + 1 + this.iWindowPosY + iTranslateY + getPadding(), 
/* 111 */               (int)Math.abs(CFG.GAME_WIDTH / Game.mapScale.getCurrentScale() / Game.mapBG.fMinimapScaleX - (Game.mapBG.getWidth() + Game.mapCoords.getPosX()) / Game.mapBG.fMinimapScaleX), this.iWidnowHeight);
/*     */         } 
/*     */       } 
/*     */ 
/*     */       
/* 116 */       oSB.setColor(Color.WHITE);
/*     */       
/* 118 */       Game.mapBG.minimapOver.draw(oSB, getPosX() + getPadding() + iTranslateX, getPosY() + getPadding() + iTranslateY);
/* 119 */     } catch (Exception ex) {
/* 120 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static int getPadding() {
/* 125 */     return 0;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getWidth() {
/* 130 */     return Game.mapBG.iMinimapWidth + getPadding() * 2;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getHeight() {
/* 135 */     return Game.mapBG.iMinimapHeight + getPadding() * 2;
/*     */   }
/*     */ 
/*     */   
/*     */   public void actionElement() {
/* 140 */     super.actionElement();
/*     */     
/* 142 */     Game.mapCoords.centerToMinimapClick(Touch.getMousePosX() - getPosX() - getPadding(), Touch.getMousePosY() - getPosY() - getPadding());
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\Minimap.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */