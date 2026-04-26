/*     */ package aoc.kingdoms.lukasz.menu_element.textStatic;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonGame;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class Text_StaticBG_Advisor_Skill
/*     */   extends Text_Static
/*     */ {
/*  24 */   protected static long lTimeAnimation = 0L;
/*  25 */   protected static int animationState = 0;
/*     */   protected static final int ANIMATION_T = 1000;
/*     */   
/*     */   public Text_StaticBG_Advisor_Skill(String sText, int iPosX, int iPosY, int iWidth, int iHeight) {
/*  29 */     this.typeOfElement = MenuElement_Type.TEXT;
/*     */     
/*  31 */     this.fontID = CFG.FONT_REGULAR_SMALL;
/*  32 */     this.iTextPositionX = -1;
/*  33 */     setPosX(iPosX);
/*  34 */     setPosY(iPosY);
/*  35 */     setWidth(iWidth);
/*  36 */     setHeight(iHeight);
/*     */     
/*  38 */     setText(sText);
/*     */     
/*  40 */     if (getWidth() < CFG.PADDING * 4 + getTextWidth()) {
/*  41 */       setWidth(CFG.PADDING * 4 + getTextWidth());
/*     */     }
/*     */     
/*  44 */     updateTextPosition();
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {
/*  49 */     oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, 0.5F));
/*  50 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), 1.0F);
/*     */     
/*  52 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 0.5F));
/*  53 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), 1.0F);
/*  54 */     oSB.setColor(Color.WHITE);
/*     */     
/*  56 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT.r, Colors.COLOR_GRADIENT.g, Colors.COLOR_GRADIENT.b, 0.4F));
/*  57 */     Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight() / 2, false, true);
/*  58 */     Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() / 2 + iTranslateY, getWidth(), getHeight() / 2, false, false);
/*     */     
/*  60 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - 2 + iTranslateY, getWidth(), 1);
/*  61 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + 1 + iTranslateY, getWidth(), 1);
/*  62 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.2F));
/*  63 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), 1);
/*  64 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - 1 + iTranslateY, getWidth(), 1);
/*  65 */     oSB.setColor(Color.WHITE);
/*     */     
/*  67 */     if (getClickable() && getIsHovered() && animationState >= 0) {
/*  68 */       if (animationState == 0) {
/*  69 */         float drawPerc = Math.min(1.0F * (float)(CFG.currentTimeMillis - lTimeAnimation) / 1000.0F, 1.0F);
/*     */         
/*  71 */         oSB.setColor(ButtonGame.getColorLine());
/*  72 */         Images.line_32_off1.draw(oSB, getPosX() + CFG.PADDING + iTranslateX, getPosY() + 1 + iTranslateY, (int)((getWidth() - CFG.PADDING * 2) * drawPerc), 1);
/*  73 */         Images.line_32_off1.draw(oSB, getPosX() + CFG.PADDING + iTranslateX, getPosY() + getHeight() - 2 + iTranslateY, (int)((getWidth() - CFG.PADDING * 2) * drawPerc), 1);
/*     */         
/*  75 */         if (lTimeAnimation < CFG.currentTimeMillis - 1000L) {
/*  76 */           animationState++;
/*  77 */           lTimeAnimation = CFG.currentTimeMillis;
/*     */         } 
/*     */       } else {
/*     */         
/*  81 */         float drawPerc = Math.min(1.0F * (float)(CFG.currentTimeMillis - lTimeAnimation) / 1000.0F, 1.0F);
/*     */         
/*  83 */         oSB.setColor(ButtonGame.getColorLine());
/*  84 */         Images.line_32_off1.draw(oSB, getPosX() + CFG.PADDING + (int)((getWidth() - CFG.PADDING * 2) * drawPerc) + iTranslateX, getPosY() + 1 + iTranslateY, getWidth() - CFG.PADDING * 2 - (int)((getWidth() - CFG.PADDING * 2) * drawPerc), 1);
/*  85 */         Images.line_32_off1.draw(oSB, getPosX() + CFG.PADDING + (int)((getWidth() - CFG.PADDING * 2) * drawPerc) + iTranslateX, getPosY() + getHeight() - 2 + iTranslateY, getWidth() - CFG.PADDING * 2 - (int)((getWidth() - CFG.PADDING * 2) * drawPerc), 1);
/*     */         
/*  87 */         if (lTimeAnimation < CFG.currentTimeMillis - 1000L) {
/*  88 */           animationState = 0;
/*  89 */           lTimeAnimation = CFG.currentTimeMillis;
/*     */         } 
/*     */       } 
/*     */       
/*  93 */       oSB.setColor(Color.WHITE);
/*     */     } 
/*     */     
/*  96 */     Renderer.drawTextWithShadow(oSB, this.fontID, this.sText, getPosX() + this.textPosition.getTextPosition() + iTranslateX, getPosY() + getHeight() / 2 - getTextHeight() / 2 + iTranslateY, getColor(isActive));
/*     */   }
/*     */ 
/*     */   
/*     */   public void setText(String sText) {
/* 101 */     this.sText = sText;
/*     */     
/*     */     try {
/* 104 */       Renderer.glyphLayout.setText(Renderer.fontMain.get(this.fontID), sText);
/*     */       
/* 106 */       this.iTextWidth = (int)Renderer.glyphLayout.width;
/* 107 */       this.iTextHeight = (int)Renderer.glyphLayout.height;
/*     */       
/* 109 */       if (getHeight() < this.iTextHeight) {
/* 110 */         setHeight(this.iTextHeight);
/*     */       }
/* 112 */     } catch (Exception ex) {
/* 113 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void buildElementHover() {
/* 119 */     List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 120 */     List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */     
/* 122 */     nData.add(new MenuElement_HoverElement_Type_TextTitle(getText(), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 123 */     nElements.add(new MenuElement_HoverElement(nData));
/* 124 */     nData.clear();
/*     */     
/* 126 */     this.menuElementHover = new MenuElement_Hover(nElements);
/*     */   }
/*     */   
/*     */   protected Color getColor(boolean isActive) {
/* 130 */     return Colors.getColorButtonHover(isActive, getIsHovered());
/*     */   }
/*     */   
/*     */   protected Color getColor2(boolean isActive) {
/* 134 */     return Colors.getColorButtonHover(isActive, getIsHovered());
/*     */   }
/*     */ 
/*     */   
/*     */   public void setIsHovered(boolean isHovered) {
/* 139 */     super.setIsHovered(isHovered);
/*     */     
/* 141 */     lTimeAnimation = CFG.currentTimeMillis;
/* 142 */     animationState = 0;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\textStatic\Text_StaticBG_Advisor_Skill.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */