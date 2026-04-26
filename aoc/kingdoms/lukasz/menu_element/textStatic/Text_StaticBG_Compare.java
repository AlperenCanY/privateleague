/*     */ package aoc.kingdoms.lukasz.menu_element.textStatic;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Button_TextBonus;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Button_TextBonusFlag;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Civ.InGame_Civ_Compare;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class Text_StaticBG_Compare
/*     */   extends Text_StaticBG_ID
/*     */ {
/*     */   public String textLeft;
/*     */   public int iconLeft;
/*     */   public boolean left;
/*     */   
/*     */   public Text_StaticBG_Compare(boolean left, String textLeft, int iconLeft, String sText, int iPosX, int iPosY, int iWidth, int iHeight, boolean id) {
/*  29 */     super(sText, id ? CFG.FONT_BOLD_SMALL : CFG.FONT_REGULAR_SMALL, -1, iPosX, iPosY, iWidth, iHeight, id ? 1 : 0);
/*     */     
/*  31 */     this.left = left;
/*  32 */     this.textLeft = textLeft + ": ";
/*  33 */     this.iconLeft = iconLeft;
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {
/*  38 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_BG_BLUE.r, Colors.COLOR_GRADIENT_BG_BLUE.g, Colors.COLOR_GRADIENT_BG_BLUE.b, 0.5F));
/*  39 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), 1.0F);
/*  40 */     oSB.setColor(Color.WHITE);
/*     */     
/*  42 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_BG_BLUE.r, Colors.COLOR_GRADIENT_BG_BLUE.g, Colors.COLOR_GRADIENT_BG_BLUE.b, (getIsHovered() || isActive) ? 0.65F : 0.35F));
/*  43 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), 1.0F);
/*  44 */     oSB.setColor(Color.WHITE);
/*     */     
/*  46 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 0.3F));
/*  47 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight());
/*     */     
/*  49 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 0.35F));
/*  50 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight());
/*     */     
/*  52 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 0.3F));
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
/*  63 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.5F));
/*  64 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - 1 + iTranslateY, getWidth(), 1);
/*  65 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), 1);
/*     */     
/*  67 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 0.85F));
/*  68 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - 2 + iTranslateY, getWidth(), 1);
/*  69 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + 1 + iTranslateY, getWidth(), 1);
/*     */ 
/*     */     
/*  72 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.55F));
/*  73 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - 1 + iTranslateY, getWidth(), 1);
/*  74 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), 1);
/*     */     
/*  76 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 0.9F));
/*  77 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - 2 + iTranslateY, getWidth(), 1);
/*  78 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + 1 + iTranslateY, getWidth(), 1);
/*     */     
/*  80 */     oSB.setColor(Color.WHITE);
/*     */     
/*  82 */     drawText(oSB, iTranslateX, iTranslateY, isActive, scrollableY);
/*     */   }
/*     */   
/*     */   public void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {
/*  86 */     Renderer.drawText(oSB, this.fontID, this.sText, getPosX() + this.textPosition.getTextPosition() + iTranslateX, getPosY() + (getHeight() - CFG.TEXT_HEIGHT) / 2 + iTranslateY, getColor(isActive));
/*     */   }
/*     */ 
/*     */   
/*     */   protected Color getColor(boolean isActive) {
/*  91 */     if (this.id == 1) {
/*  92 */       return Colors.getColorPositive(isActive, getIsHovered());
/*     */     }
/*     */     
/*  95 */     return super.getColor(isActive);
/*     */   }
/*     */ 
/*     */   
/*     */   public void buildElementHover() {
/* 100 */     List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 101 */     List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */     
/* 103 */     if (this.left) {
/* 104 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonusFlag("", Game.getCiv(InGame_Civ_Compare.civLeft).getCivName(), InGame_Civ_Compare.civLeft, CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 105 */       nElements.add(new MenuElement_HoverElement(nData));
/* 106 */       nData.clear();
/*     */     } else {
/* 108 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonusFlag("", Game.getCiv(InGame_Civ_Compare.civRight).getCivName(), InGame_Civ_Compare.civRight, CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 109 */       nElements.add(new MenuElement_HoverElement(nData));
/* 110 */       nData.clear();
/*     */     } 
/*     */     
/* 113 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(this.textLeft, getText(), this.iconLeft, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 114 */     nElements.add(new MenuElement_HoverElement(nData));
/* 115 */     nData.clear();
/*     */     
/* 117 */     this.menuElementHover = new MenuElement_Hover(nElements);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\textStatic\Text_StaticBG_Compare.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */