/*     */ package aoc.kingdoms.lukasz.menu_element.textStatic;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.map.diplomacy.DiplomacyManager;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement_Type;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Civ.InGame_Civ;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ 
/*     */ 
/*     */ public class Text_Static_Opinion
/*     */   extends Text_Static
/*     */ {
/*  19 */   public float lastValue = -945878.5F;
/*     */   public boolean textMode = false;
/*     */   
/*     */   public Text_Static_Opinion(String sText, int fontID, int iTextPositionX, int iPosX, int iPosY, int iWidth, int iHeight, int nCurrent, boolean textMode) {
/*  23 */     this.typeOfElement = MenuElement_Type.TEXT;
/*     */     
/*  25 */     this.textMode = textMode;
/*     */     
/*  27 */     this.fontID = fontID;
/*  28 */     this.iCurrent = nCurrent;
/*     */     
/*  30 */     this.lastValue = (Game.getCiv(InGame_Civ.iActiveCivID)).diplomacy.getRelation(Game.player.iCivID);
/*     */     
/*  32 */     this.iTextPositionX = iTextPositionX;
/*  33 */     setPosX(iPosX);
/*  34 */     setPosY(iPosY);
/*  35 */     setWidth(iWidth);
/*  36 */     setHeight(iHeight);
/*     */     
/*  38 */     setText(sText);
/*     */     
/*  40 */     this.iCurrent = nCurrent;
/*     */     
/*  42 */     updateTextPosition();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {
/*  50 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 0.3F));
/*  51 */     Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), false, true);
/*     */     
/*  53 */     oSB.setColor(Color.WHITE);
/*     */     
/*  55 */     Renderer.drawText(oSB, this.fontID, getTextToDraw(), getPosX() + this.textPosition.getTextPosition() + iTranslateX, getPosY() + (getHeight() - CFG.TEXT_HEIGHT) / 2 + iTranslateY, getColor(isActive));
/*     */   }
/*     */ 
/*     */   
/*     */   protected Color getColor(boolean isActive) {
/*  60 */     if (this.iCurrent >= GameValues.diplomacy.DIPLOMACY_RELATION_NEUTRAL) {
/*  61 */       if (isActive)
/*  62 */         return Colors.COLOR_TEXT_MODIFIER_POSITIVE_ACTIVE; 
/*  63 */       if (isActive) {
/*  64 */         return Colors.COLOR_TEXT_MODIFIER_POSITIVE_HOVER;
/*     */       }
/*  66 */       return Colors.COLOR_TEXT_MODIFIER_POSITIVE;
/*     */     } 
/*     */     
/*  69 */     if (this.iCurrent < GameValues.diplomacy.DIPLOMACY_RELATION_DETACHED) {
/*  70 */       if (isActive)
/*  71 */         return Colors.COLOR_TEXT_MODIFIER_NEGATIVE_ACTIVE; 
/*  72 */       if (isActive) {
/*  73 */         return Colors.COLOR_TEXT_MODIFIER_NEGATIVE_HOVER;
/*     */       }
/*  75 */       return Colors.COLOR_TEXT_MODIFIER_NEGATIVE;
/*     */     } 
/*     */ 
/*     */     
/*  79 */     return super.getColor(isActive);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public String getTextToDraw() {
/*     */     try {
/*  86 */       if (this.lastValue != (Game.getCiv(InGame_Civ.iActiveCivID)).diplomacy.getRelation(Game.player.iCivID)) {
/*  87 */         this.lastValue = (Game.getCiv(InGame_Civ.iActiveCivID)).diplomacy.getRelation(Game.player.iCivID);
/*  88 */         this.iCurrent = (int)this.lastValue;
/*     */         
/*  90 */         if (this.textMode) {
/*  91 */           setText(DiplomacyManager.getOpinion_String(this.iCurrent));
/*     */         } else {
/*  93 */           setText(((this.iCurrent > 0) ? "+" : "") + CFG.getPrecision2(this.lastValue, 1));
/*     */         } 
/*     */       } 
/*  96 */     } catch (Exception ex) {
/*  97 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */     
/* 100 */     return this.sText;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\textStatic\Text_Static_Opinion.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */