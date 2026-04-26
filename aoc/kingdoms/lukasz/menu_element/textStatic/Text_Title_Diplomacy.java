/*     */ package aoc.kingdoms.lukasz.menu_element.textStatic;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.GlyphLayout_Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ public class Text_Title_Diplomacy
/*     */   extends Text_Static
/*     */ {
/*  24 */   protected static long lTimeAnimation = 0L;
/*  25 */   protected static int animationState = 0;
/*     */   
/*     */   protected static final int ANIMATION_T = 2000;
/*     */   public boolean isActiveButton;
/*     */   
/*     */   public Text_Title_Diplomacy(String sText, int iPosX, int iPosY, int iWidth, int iHeight, boolean isActiveButton) {
/*  31 */     this.typeOfElement = MenuElement_Type.TEXT;
/*     */     
/*  33 */     this.fontID = CFG.FONT_BOLD;
/*     */     
/*  35 */     this.isActiveButton = isActiveButton;
/*     */     
/*  37 */     this.iTextPositionX = -1;
/*  38 */     setPosX(iPosX);
/*  39 */     setPosY(iPosY);
/*  40 */     setWidth(iWidth);
/*  41 */     setHeight(iHeight);
/*     */     
/*  43 */     setText(sText);
/*     */     
/*  45 */     int tWMax = 0;
/*  46 */     while (this.iTextWidth > getWidth() && getText().length() > 5 && ++tWMax < 100) {
/*  47 */       setText(getText().substring(0, Math.max(1, getText().length() - 3)) + "..");
/*     */     }
/*     */     
/*  50 */     updateTextPosition();
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {
/*  55 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_BG_BLUE.r, Colors.COLOR_GRADIENT_BG_BLUE.g, Colors.COLOR_GRADIENT_BG_BLUE.b, 0.9F));
/*  56 */     Images.pix.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight());
/*     */     
/*  58 */     if (this.isActiveButton) {
/*  59 */       oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 0.55F));
/*  60 */       Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight());
/*     */       
/*  62 */       oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 0.95F));
/*  63 */       Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight());
/*     */     } else {
/*     */       
/*  66 */       oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 0.4F));
/*  67 */       Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight());
/*     */     } 
/*     */     
/*  70 */     if (getIsHovered()) {
/*  71 */       oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE3.r, Colors.COLOR_GRADIENT_OVER_BLUE3.g, Colors.COLOR_GRADIENT_OVER_BLUE3.b, 0.75F));
/*  72 */       Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight());
/*     */     } 
/*     */     
/*  75 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.2F));
/*  76 */     ImageManager.getImage(Images.gradientVertical).draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), CFG.PADDING * 2);
/*     */     
/*  78 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 1.0F));
/*  79 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + 1 + iTranslateY, getWidth(), 1);
/*  80 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - 2 + iTranslateY, getWidth(), 1);
/*     */     
/*  82 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 1.0F));
/*  83 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), 1);
/*  84 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - 1 + iTranslateY, getWidth(), 1);
/*     */     
/*  86 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.75F));
/*  87 */     ImageManager.getImage(Images.gradientVertical).draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() + iTranslateY, getWidth(), CFG.PADDING);
/*  88 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.1F));
/*  89 */     ImageManager.getImage(Images.gradientVertical).draw(oSB, getPosX() + iTranslateX, getPosY() - CFG.PADDING + iTranslateY, getWidth(), CFG.PADDING, false, true);
/*     */     
/*  91 */     if (animationState >= 0) {
/*  92 */       if (animationState == 0) {
/*  93 */         float drawPerc = Math.min(1.0F * (float)(CFG.currentTimeMillis - lTimeAnimation) / 2000.0F, 1.0F);
/*     */         
/*  95 */         oSB.setColor(new Color(1.0F, 1.0F, 1.0F, 0.125F));
/*  96 */         Images.line_32_off1.draw(oSB, getPosX() + iTranslateX - MenuElement_Hover.getDrawExtraXPos(), getPosY() + iTranslateY + getHeight() - 2, (int)((getWidth() + MenuElement_Hover.getDrawExtraXPos() * 2) * drawPerc), 1);
/*     */         
/*  98 */         if (lTimeAnimation < CFG.currentTimeMillis - 2000L) {
/*  99 */           animationState++;
/* 100 */           lTimeAnimation = CFG.currentTimeMillis;
/*     */         } 
/*     */       } else {
/*     */         
/* 104 */         float drawPerc = Math.min(1.0F * (float)(CFG.currentTimeMillis - lTimeAnimation) / 2000.0F, 1.0F);
/*     */         
/* 106 */         oSB.setColor(new Color(1.0F, 1.0F, 1.0F, 0.125F));
/* 107 */         Images.line_32_off1.draw(oSB, getPosX() + iTranslateX - MenuElement_Hover.getDrawExtraXPos() + (int)((getWidth() + MenuElement_Hover.getDrawExtraXPos() * 2) * drawPerc), getPosY() + iTranslateY + getHeight() - 2, getWidth() + MenuElement_Hover.getDrawExtraXPos() * 2 - (int)((getWidth() + MenuElement_Hover.getDrawExtraXPos() * 2) * drawPerc), 1);
/*     */         
/* 109 */         if (lTimeAnimation < CFG.currentTimeMillis - 2000L) {
/* 110 */           animationState = 0;
/* 111 */           lTimeAnimation = CFG.currentTimeMillis;
/*     */         } 
/*     */       } 
/*     */       
/* 115 */       oSB.setColor(Color.WHITE);
/*     */     } 
/*     */     
/* 118 */     oSB.setColor(Color.WHITE);
/*     */     
/* 120 */     Renderer.drawTextWithShadow(oSB, this.fontID, this.sText, getPosX() + this.textPosition.getTextPosition() + iTranslateX, getPosY() + (getHeight() - getTextHeight()) / 2 + iTranslateY, getColor(isActive));
/*     */   }
/*     */ 
/*     */   
/*     */   protected Color getColor(boolean isActive) {
/* 125 */     if (this.isActiveButton) {
/* 126 */       return Colors.getColorTopStats2(isActive, getIsHovered());
/*     */     }
/*     */     
/* 129 */     return Colors.getColorTopStats5(isActive, getIsHovered());
/*     */   }
/*     */ 
/*     */   
/*     */   public void buildElementHover() {
/* 134 */     List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 135 */     List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */     
/* 137 */     nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(getText(), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 138 */     nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.diplomacy, CFG.PADDING, 0));
/* 139 */     nElements.add(new MenuElement_HoverElement(nData));
/* 140 */     nData.clear();
/*     */     
/* 142 */     this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setText(String sText) {
/* 147 */     this.sText = sText;
/*     */     
/*     */     try {
/* 150 */       GlyphLayout_Game glyphLayout = new GlyphLayout_Game();
/*     */       
/* 152 */       glyphLayout.setText(Renderer.fontMain.get(this.fontID), sText);
/*     */       
/* 154 */       this.iTextWidth = (int)glyphLayout.width;
/* 155 */       this.iTextHeight = (int)glyphLayout.height;
/* 156 */     } catch (Exception ex) {
/* 157 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\textStatic\Text_Title_Diplomacy.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */