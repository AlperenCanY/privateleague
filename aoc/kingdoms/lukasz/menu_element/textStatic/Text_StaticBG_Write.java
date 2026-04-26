/*     */ package aoc.kingdoms.lukasz.menu_element.textStatic;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonGame;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ 
/*     */ 
/*     */ public class Text_StaticBG_Write
/*     */   extends Text_Static
/*     */ {
/*  16 */   protected static long lTimeAnimation = 0L;
/*  17 */   protected static int animationState = 0;
/*     */   protected static final int ANIMATION_T = 4000;
/*     */   
/*     */   public Text_StaticBG_Write(String sText, int fontID, int iTextPositionX, int iPosX, int iPosY, int iWidth, int iHeight) {
/*  21 */     this.typeOfElement = MenuElement_Type.TEXT;
/*     */     
/*  23 */     this.fontID = fontID;
/*     */     
/*  25 */     this.iTextPositionX = iTextPositionX;
/*  26 */     setPosX(iPosX);
/*  27 */     setPosY(iPosY);
/*  28 */     setWidth(iWidth);
/*  29 */     setHeight(iHeight);
/*     */     
/*  31 */     setText(sText);
/*     */     
/*  33 */     updateTextPosition();
/*     */     
/*  35 */     int tWMax = 0;
/*  36 */     while (this.iTextWidth > getWidth() && getText().length() > 5 && ++tWMax < 100) {
/*  37 */       setText(getText().substring(0, Math.max(1, getText().length() - 3)) + "..");
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {
/*  43 */     oSB.setColor(new Color(Colors.COLOR_NOTIFICATION_BG.r, Colors.COLOR_NOTIFICATION_BG.g, Colors.COLOR_NOTIFICATION_BG.b, (getIsHovered() || isActive) ? 0.5F : 0.25F));
/*  44 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), 1.0F);
/*     */     
/*  46 */     oSB.setColor(new Color(Colors.COLOR_NOTIFICATION_OVER.r, Colors.COLOR_NOTIFICATION_OVER.g, Colors.COLOR_NOTIFICATION_OVER.b, 0.3F));
/*  47 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight());
/*     */     
/*  49 */     oSB.setColor(new Color(Colors.COLOR_NOTIFICATION_OVER.r, Colors.COLOR_NOTIFICATION_OVER.g, Colors.COLOR_NOTIFICATION_OVER.b, 0.35F));
/*  50 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight());
/*     */     
/*  52 */     oSB.setColor(new Color(Colors.COLOR_NOTIFICATION_OVER.r, Colors.COLOR_NOTIFICATION_OVER.g, Colors.COLOR_NOTIFICATION_OVER.b, 0.3F));
/*  53 */     Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight());
/*     */ 
/*     */     
/*  56 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.25F));
/*  57 */     Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), CFG.PADDING * 2, false, true);
/*  58 */     Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - CFG.PADDING * 2 + iTranslateY, getWidth(), CFG.PADDING * 2);
/*     */     
/*  60 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.25F));
/*  61 */     Renderer.drawBox(oSB, Images.statsRectBGBorder, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), 1.0F);
/*     */     
/*  63 */     oSB.setColor(new Color(Colors.COLOR_NOTIFICATION_BG.r, Colors.COLOR_NOTIFICATION_BG.g, Colors.COLOR_NOTIFICATION_BG.b, 0.25F));
/*  64 */     Renderer.drawBox(oSB, Images.statsRectBGBorder, getPosX() - 1 + iTranslateX, getPosY() - 1 + iTranslateY, getWidth() + 2, getHeight() + 2, 1.0F);
/*     */ 
/*     */     
/*  67 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.5F));
/*  68 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - 1 + iTranslateY, getWidth(), 1);
/*  69 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), 1);
/*     */     
/*  71 */     oSB.setColor(new Color(Colors.COLOR_NOTIFICATION_OVER.r, Colors.COLOR_NOTIFICATION_OVER.g, Colors.COLOR_NOTIFICATION_OVER.b, 0.85F));
/*  72 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - 2 + iTranslateY, getWidth(), 1);
/*  73 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + 1 + iTranslateY, getWidth(), 1);
/*     */ 
/*     */     
/*  76 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.55F));
/*  77 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - 1 + iTranslateY, getWidth(), 1);
/*  78 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), 1);
/*     */     
/*  80 */     oSB.setColor(new Color(Colors.COLOR_NOTIFICATION_OVER.r, Colors.COLOR_NOTIFICATION_OVER.g, Colors.COLOR_NOTIFICATION_OVER.b, 0.9F));
/*  81 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - 2 + iTranslateY, getWidth(), 1);
/*  82 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + 1 + iTranslateY, getWidth(), 1);
/*     */     
/*  84 */     oSB.setColor(Color.WHITE);
/*     */     
/*  86 */     if (getClickable() && getIsHovered() && animationState >= 0) {
/*  87 */       if (animationState == 0) {
/*  88 */         float drawPerc = Math.min(1.0F * (float)(CFG.currentTimeMillis - lTimeAnimation) / 4000.0F, 1.0F);
/*     */         
/*  90 */         oSB.setColor(ButtonGame.getColorLine());
/*  91 */         Images.line_32_off1.draw(oSB, getPosX() + CFG.PADDING + iTranslateX, getPosY() + 1 + iTranslateY, (int)((getWidth() - CFG.PADDING * 2) * drawPerc), 1);
/*  92 */         Images.line_32_off1.draw(oSB, getPosX() + CFG.PADDING + iTranslateX, getPosY() + getHeight() - 2 + iTranslateY, (int)((getWidth() - CFG.PADDING * 2) * drawPerc), 1);
/*     */         
/*  94 */         if (lTimeAnimation < CFG.currentTimeMillis - 4000L) {
/*  95 */           animationState++;
/*  96 */           lTimeAnimation = CFG.currentTimeMillis;
/*     */         } 
/*     */       } else {
/*     */         
/* 100 */         float drawPerc = Math.min(1.0F * (float)(CFG.currentTimeMillis - lTimeAnimation) / 4000.0F, 1.0F);
/*     */         
/* 102 */         oSB.setColor(ButtonGame.getColorLine());
/* 103 */         Images.line_32_off1.draw(oSB, getPosX() + CFG.PADDING + (int)((getWidth() - CFG.PADDING * 2) * drawPerc) + iTranslateX, getPosY() + 1 + iTranslateY, getWidth() - CFG.PADDING * 2 - (int)((getWidth() - CFG.PADDING * 2) * drawPerc), 1);
/* 104 */         Images.line_32_off1.draw(oSB, getPosX() + CFG.PADDING + (int)((getWidth() - CFG.PADDING * 2) * drawPerc) + iTranslateX, getPosY() + getHeight() - 2 + iTranslateY, getWidth() - CFG.PADDING * 2 - (int)((getWidth() - CFG.PADDING * 2) * drawPerc), 1);
/*     */         
/* 106 */         if (lTimeAnimation < CFG.currentTimeMillis - 4000L) {
/* 107 */           animationState = 0;
/* 108 */           lTimeAnimation = CFG.currentTimeMillis;
/*     */         } 
/*     */       } 
/*     */       
/* 112 */       oSB.setColor(Color.WHITE);
/*     */     } 
/*     */     
/* 115 */     Renderer.drawTextWithShadow(oSB, this.fontID, this.sText, getPosX() + this.textPosition.getTextPosition() + iTranslateX, getPosY() + (getHeight() - CFG.TEXT_HEIGHT) / 2 + iTranslateY, getColor(isActive));
/* 116 */     Renderer.drawTextWithShadow(oSB, this.fontID, getTextToDraw(), getPosX() + this.textPosition.getTextPosition() + getTextWidth() + iTranslateX, getPosY() + (getHeight() - CFG.TEXT_HEIGHT) / 2 + iTranslateY, Colors.BUTTON_TEXT_HOVERED);
/*     */   }
/*     */ 
/*     */   
/*     */   public String getTextToDraw() {
/* 121 */     return this.sText;
/*     */   }
/*     */   
/*     */   protected Color getColor(boolean isActive) {
/* 125 */     if (isActive) {
/* 126 */       return Colors.BUTTON_TEXT_ACTIVE;
/*     */     }
/* 128 */     if (getIsHovered()) {
/* 129 */       return Colors.BUTTON_TEXT_HOVERED;
/*     */     }
/*     */     
/* 132 */     return getClickable() ? Colors.BUTTON_TEXT : Colors.BUTTON_TEXT_DISABLED;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setIsHovered(boolean isHovered) {
/* 137 */     super.setIsHovered(isHovered);
/*     */     
/* 139 */     lTimeAnimation = CFG.currentTimeMillis;
/* 140 */     animationState = 0;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setText(String sText) {
/* 145 */     this.sText = sText;
/*     */     
/*     */     try {
/* 148 */       Renderer.glyphLayout.setText(Renderer.fontMain.get(this.fontID), sText);
/*     */       
/* 150 */       this.iTextWidth = (int)Renderer.glyphLayout.width;
/* 151 */       this.iTextHeight = (int)Renderer.glyphLayout.height;
/*     */       
/* 153 */       if (getHeight() < this.iTextHeight) {
/* 154 */         setHeight(this.iTextHeight);
/*     */       }
/* 156 */     } catch (Exception ex) {
/* 157 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\textStatic\Text_StaticBG_Write.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */