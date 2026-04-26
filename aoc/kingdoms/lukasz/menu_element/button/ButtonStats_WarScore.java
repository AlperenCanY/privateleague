/*     */ package aoc.kingdoms.lukasz.menu_element.button;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.map.war.War;
/*     */ import aoc.kingdoms.lukasz.map.war.WarManager;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ 
/*     */ public class ButtonStats_WarScore
/*     */   extends Button {
/*  17 */   public float fPerc = 0.35F;
/*     */   
/*     */   private int iAggressor;
/*     */   
/*     */   private int iDefender;
/*     */   public String sText2;
/*  23 */   public int iText2Width = 0;
/*     */   
/*  25 */   public int iLastTurnID = -91587566;
/*     */   
/*     */   public String key;
/*     */   
/*     */   public ButtonStats_WarScore(String sText, int iPosX, int iPosY, int nWidth, int nHeight, int iAggressor, int iDefender, String key) {
/*  30 */     init(sText, CFG.FONT_REGULAR_SMALL, 0, iPosX, iPosY, nWidth, nHeight, true, true, false, false);
/*  31 */     this.key = key;
/*     */     
/*  33 */     this.iAggressor = iAggressor;
/*  34 */     this.iDefender = iDefender;
/*     */     
/*  36 */     updateWarScoreText();
/*     */   }
/*     */ 
/*     */   
/*     */   protected void drawButtonBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/*  41 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_BG_BLUE.r, Colors.COLOR_GRADIENT_BG_BLUE.g, Colors.COLOR_GRADIENT_BG_BLUE.b, 0.5F));
/*  42 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), 1.0F);
/*  43 */     oSB.setColor(Color.WHITE);
/*     */     
/*  45 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_BG_BLUE.r, Colors.COLOR_GRADIENT_BG_BLUE.g, Colors.COLOR_GRADIENT_BG_BLUE.b, (getIsHovered() || isActive) ? 0.65F : 0.35F));
/*  46 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), 1.0F);
/*  47 */     oSB.setColor(Color.WHITE);
/*     */     
/*  49 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 0.3F));
/*  50 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight());
/*     */     
/*  52 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 0.35F));
/*  53 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight());
/*     */     
/*  55 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 0.3F));
/*  56 */     Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight());
/*     */ 
/*     */     
/*  59 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.25F));
/*  60 */     Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), CFG.PADDING * 2, false, true);
/*  61 */     Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - CFG.PADDING * 2 + iTranslateY, getWidth(), CFG.PADDING * 2);
/*     */ 
/*     */ 
/*     */     
/*  65 */     oSB.setColor(Game.getCiv(this.iAggressor).getColor(0.15F));
/*  66 */     ImageManager.getImage(Images.gradientXYVertical).draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, (int)(getWidth() * this.fPerc), getHeight(), true, false);
/*     */     
/*  68 */     oSB.setColor(Game.getCiv(this.iDefender).getColor(0.15F));
/*  69 */     ImageManager.getImage(Images.gradientXYVertical).draw(oSB, getPosX() + (int)(getWidth() * this.fPerc) + iTranslateX, getPosY() + iTranslateY, getWidth() - (int)(getWidth() * this.fPerc), getHeight());
/*     */ 
/*     */     
/*  72 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_BG_BLUE.r, Colors.COLOR_GRADIENT_BG_BLUE.g, Colors.COLOR_GRADIENT_BG_BLUE.b, 1.0F));
/*  73 */     Images.pix.draw(oSB, getPosX() + (int)(getWidth() * this.fPerc) + iTranslateX, getPosY() + iTranslateY, 1, getHeight());
/*     */     
/*  75 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 0.75F));
/*  76 */     ImageManager.getImage(Images.gradientXYVertical).draw(oSB, getPosX() + (int)(getWidth() * this.fPerc) + iTranslateX, getPosY() + iTranslateY, 1, getHeight() / 2);
/*  77 */     ImageManager.getImage(Images.gradientXYVertical).draw(oSB, getPosX() + (int)(getWidth() * this.fPerc) + iTranslateX, getPosY() + getHeight() / 2 + iTranslateY, 1, getHeight() / 2, false, true);
/*     */ 
/*     */     
/*  80 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.25F));
/*  81 */     Renderer.drawBox(oSB, Images.statsRectBGBorder, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), 1.0F);
/*     */     
/*  83 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.5F));
/*  84 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - 1 + iTranslateY, getWidth(), 1);
/*  85 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), 1);
/*     */     
/*  87 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 0.85F));
/*  88 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - 2 + iTranslateY, getWidth(), 1);
/*  89 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + 1 + iTranslateY, getWidth(), 1);
/*     */     
/*  91 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.55F));
/*  92 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - 1 + iTranslateY, getWidth(), 1);
/*  93 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), 1);
/*     */     
/*  95 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 0.9F));
/*  96 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - 2 + iTranslateY, getWidth(), 1);
/*  97 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + 1 + iTranslateY, getWidth(), 1);
/*     */     
/*  99 */     oSB.setColor(Color.WHITE);
/*     */   }
/*     */   
/*     */   public static final float getBoxAlpha(boolean clickable, boolean isHovered, boolean isActive) {
/* 103 */     return clickable ? (isActive ? 0.85F : (isHovered ? 0.7F : 0.5F)) : 0.2F;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 108 */     Renderer.drawTextWithShadow(oSB, this.fontID, getTextToDraw(), getPosX() + getWidth() / 2 - (getTextWidth() + this.iText2Width) / 2 + iTranslateX, getPosY() + getHeight() / 2 - this.iTextHeight / 2 + iTranslateY, getColor(isActive));
/* 109 */     Renderer.drawTextWithShadow(oSB, this.fontID, this.sText2, getPosX() + getWidth() / 2 - (getTextWidth() + this.iText2Width) / 2 + getTextWidth() + iTranslateX, getPosY() + getHeight() / 2 - this.iTextHeight / 2 + iTranslateY, Colors.HOVER_GOLD);
/*     */     
/* 111 */     updateWarScoreText();
/*     */   }
/*     */ 
/*     */   
/*     */   protected Color getColor(boolean isActive) {
/* 116 */     return Colors.getColorButtonHover(isActive, getIsHovered());
/*     */   }
/*     */   
/*     */   public final void updateWarScoreText() {
/* 120 */     if (this.iLastTurnID != Game_Calendar.TURN_ID && WarManager.lWars.containsKey(this.key)) {
/* 121 */       float lastValue2 = ((War)WarManager.lWars.get(this.key)).warScore * ((War)WarManager.lWars.get(this.key)).getWarScore_Side(this.iDefender);
/*     */       
/* 123 */       this.fPerc = 0.5F + 0.5F * Math.min(Math.max(lastValue2, -98.0F), 98.0F) / 100.0F;
/*     */       
/* 125 */       this.sText2 = CFG.getPrecision2(Math.max(-100.0F, Math.min(lastValue2, 100.0F)), 1) + "%";
/* 126 */       Renderer.glyphLayout.setText(Renderer.fontMain.get(CFG.FONT_REGULAR_SMALL), this.sText2);
/* 127 */       this.iText2Width = (int)Renderer.glyphLayout.width;
/*     */       
/* 129 */       this.iLastTurnID = Game_Calendar.TURN_ID;
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public int getCurrent() {
/* 135 */     return this.iDefender;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\button\ButtonStats_WarScore.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */