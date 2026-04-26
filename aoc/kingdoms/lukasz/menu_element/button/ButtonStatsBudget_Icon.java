/*     */ package aoc.kingdoms.lukasz.menu_element.button;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Button_TextBonus;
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
/*     */ 
/*     */ public class ButtonStatsBudget_Icon
/*     */   extends Button
/*     */ {
/*     */   public int imageID;
/*     */   public int iconWidth;
/*     */   public int iconHeight;
/*     */   public int iLevel;
/*  31 */   protected static long lTimeAnimation = 0L;
/*  32 */   protected static int animationState = 0;
/*     */   protected static final int ANIMATION_T = 1000;
/*     */   
/*     */   public ButtonStatsBudget_Icon(int imageID, int iPosX, int iPosY, int nWidth, int nHeight, int iLevel) {
/*  36 */     init(this.sText, CFG.FONT_REGULAR_SMALL, 0, iPosX, iPosY, nWidth, nHeight, true, true, false, false);
/*     */     
/*  38 */     this.imageID = imageID;
/*  39 */     this.iLevel = iLevel;
/*     */     
/*  41 */     float iconScale = Math.min(1.0F, getImageScale(imageID));
/*  42 */     if (iLevel == 0) {
/*  43 */       iconScale *= 0.5F;
/*  44 */     } else if (iLevel == 1) {
/*  45 */       iconScale *= 0.75F;
/*     */     } 
/*     */     
/*  48 */     this.iconWidth = (int)(ImageManager.getImage(imageID).getWidth() * iconScale);
/*  49 */     this.iconHeight = (int)(ImageManager.getImage(imageID).getHeight() * iconScale);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void drawButtonBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/*  54 */     oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, getBoxAlpha(getClickable(), getIsHovered(), isActive)));
/*  55 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), 1.0F);
/*  56 */     oSB.setColor(Color.WHITE);
/*     */     
/*  58 */     if (getIsHovered()) {
/*  59 */       oSB.setColor(new Color(Colors.COLOR_GRADIENT.r, Colors.COLOR_GRADIENT.g, Colors.COLOR_GRADIENT.b, 1.0F));
/*  60 */       Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight());
/*     */     } 
/*     */     
/*  63 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT.r, Colors.COLOR_GRADIENT.g, Colors.COLOR_GRADIENT.b, 0.25F));
/*  64 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight());
/*     */     
/*  66 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT.r, Colors.COLOR_GRADIENT.g, Colors.COLOR_GRADIENT.b, 0.25F));
/*  67 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), 1);
/*  68 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - 1 + iTranslateY, getWidth(), 1);
/*  69 */     oSB.setColor(Color.WHITE);
/*     */ 
/*     */     
/*  72 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_BG_BLUE.r, Colors.COLOR_GRADIENT_BG_BLUE.g, Colors.COLOR_GRADIENT_BG_BLUE.b, 0.65F));
/*  73 */     Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), CFG.PADDING * 2, false, true);
/*  74 */     Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - CFG.PADDING * 2 + iTranslateY, getWidth(), CFG.PADDING * 2);
/*     */     
/*  76 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.65F));
/*  77 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + 1 + iTranslateY, getWidth(), 1);
/*  78 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - 2 + iTranslateY, getWidth(), 1);
/*     */     
/*  80 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 0.65F));
/*  81 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), 1);
/*  82 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - 1 + iTranslateY, getWidth(), 1);
/*  83 */     oSB.setColor(Color.WHITE);
/*     */     
/*  85 */     if (getClickable() && getIsHovered() && animationState >= 0) {
/*  86 */       if (animationState == 0) {
/*  87 */         float drawPerc = Math.min(1.0F * (float)(CFG.currentTimeMillis - lTimeAnimation) / 1000.0F, 1.0F);
/*     */         
/*  89 */         oSB.setColor(ButtonGame.getColorLine());
/*  90 */         Images.line_32_off1.draw(oSB, getPosX() + CFG.PADDING + iTranslateX, getPosY() + 1 + iTranslateY, (int)((getWidth() - CFG.PADDING * 2) * drawPerc), 1);
/*  91 */         Images.line_32_off1.draw(oSB, getPosX() + CFG.PADDING + iTranslateX, getPosY() + getHeight() - 2 + iTranslateY, (int)((getWidth() - CFG.PADDING * 2) * drawPerc), 1);
/*     */         
/*  93 */         if (lTimeAnimation < CFG.currentTimeMillis - 1000L) {
/*  94 */           animationState++;
/*  95 */           lTimeAnimation = CFG.currentTimeMillis;
/*     */         } 
/*     */       } else {
/*     */         
/*  99 */         float drawPerc = Math.min(1.0F * (float)(CFG.currentTimeMillis - lTimeAnimation) / 1000.0F, 1.0F);
/*     */         
/* 101 */         oSB.setColor(ButtonGame.getColorLine());
/* 102 */         Images.line_32_off1.draw(oSB, getPosX() + CFG.PADDING + (int)((getWidth() - CFG.PADDING * 2) * drawPerc) + iTranslateX, getPosY() + 1 + iTranslateY, getWidth() - CFG.PADDING * 2 - (int)((getWidth() - CFG.PADDING * 2) * drawPerc), 1);
/* 103 */         Images.line_32_off1.draw(oSB, getPosX() + CFG.PADDING + (int)((getWidth() - CFG.PADDING * 2) * drawPerc) + iTranslateX, getPosY() + getHeight() - 2 + iTranslateY, getWidth() - CFG.PADDING * 2 - (int)((getWidth() - CFG.PADDING * 2) * drawPerc), 1);
/*     */         
/* 105 */         if (lTimeAnimation < CFG.currentTimeMillis - 1000L) {
/* 106 */           animationState = 0;
/* 107 */           lTimeAnimation = CFG.currentTimeMillis;
/*     */         } 
/*     */       } 
/*     */       
/* 111 */       oSB.setColor(Color.WHITE);
/*     */     } 
/*     */     
/* 114 */     if (isLeveLActive()) {
/* 115 */       oSB.setColor(new Color(1.0F, 1.0F, 1.0F, 0.175F));
/* 116 */       ImageManager.getImage(Images.activeSort).draw(oSB, getPosX() + getWidth() / 2 - ImageManager.getImage(Images.activeSort).getWidth() / 2 + iTranslateX, getPosY() + getHeight() - ImageManager.getImage(Images.activeSort).getHeight() * 3 / 4 + iTranslateY, false, true);
/* 117 */       oSB.setColor(Color.WHITE);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static final float getBoxAlpha(boolean clickable, boolean isHovered, boolean isActive) {
/* 122 */     return clickable ? (isActive ? 0.85F : (isHovered ? 0.7F : 0.5F)) : 0.2F;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 127 */     oSB.setColor(1.0F, 1.0F, 1.0F, isLeveLActive() ? 1.0F : (getIsHovered() ? 0.65F : 0.15F));
/* 128 */     ImageManager.getImage(this.imageID).draw(oSB, getPosX() + getWidth() / 2 - this.iconWidth / 2 + iTranslateX, getPosY() + (getHeight() - this.iconHeight) / 2 + iTranslateY, this.iconWidth, this.iconHeight);
/* 129 */     oSB.setColor(Color.WHITE);
/*     */   }
/*     */   
/*     */   private final float getImageScale(int iImageID) {
/* 133 */     return (getHeight() - CFG.PADDING * 2) / ImageManager.getImage(iImageID).getHeight();
/*     */   }
/*     */   
/*     */   public boolean isLeveLActive() {
/* 137 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public void buildElementHover() {
/* 142 */     List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 143 */     List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */     
/* 145 */     if (this.iLevel == 0) {
/* 146 */       nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("LowTaxation"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 147 */       nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.gold, CFG.PADDING, 0));
/* 148 */       nElements.add(new MenuElement_HoverElement(nData));
/* 149 */       nData.clear();
/*     */       
/* 151 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("TaxEfficiency") + ": ", CFG.getPrecision2(GameValues.budget.TAXATION_LEVEL_EFFICIENCY[0] * 100.0F, 100) + "%", Images.tax, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.COLOR_TEXT_MODIFIER_NEGATIVE));
/* 152 */       nElements.add(new MenuElement_HoverElement(nData));
/* 153 */       nData.clear();
/*     */       
/* 155 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("MonthlyIncomeEconomy") + ": ", CFG.getPrecision2(GameValues.budget.TAXATION_LEVEL_INCOME_ECONOMY[0] * 100.0F, 100) + "%", Game_Calendar.IMG_ECONOMY, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.COLOR_TEXT_MODIFIER_NEGATIVE));
/* 156 */       nElements.add(new MenuElement_HoverElement(nData));
/* 157 */       nData.clear();
/*     */       
/* 159 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Research") + ": ", "+" + CFG.getPrecision2(GameValues.budget.TAXATION_LEVEL_RESEARCH[0] * 100.0F, 100) + "%", Game_Calendar.IMG_TECHNOLOGY, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 160 */       nElements.add(new MenuElement_HoverElement(nData));
/* 161 */       nData.clear();
/*     */       
/* 163 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("MonthlyLegacy") + ": ", "+" + CFG.getPrecision2(GameValues.budget.TAXATION_LEVEL_LEGACY[0] * 100.0F, 100) + "%", Images.legacy, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 164 */       nElements.add(new MenuElement_HoverElement(nData));
/* 165 */       nData.clear();
/*     */       
/* 167 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Unrest") + ": ", "" + Game.lang.get("XPerMonth", CFG.getPrecision2(GameValues.budget.TAXATION_LEVEL_UNREST_PER_MONTH[0], 100)), Images.revolutionRisk, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 168 */       nElements.add(new MenuElement_HoverElement(nData));
/* 169 */       nData.clear();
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
/*     */     }
/* 196 */     else if (this.iLevel == 1) {
/* 197 */       nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("DefaultTaxation"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 198 */       nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.gold, CFG.PADDING, 0));
/* 199 */       nElements.add(new MenuElement_HoverElement(nData));
/* 200 */       nData.clear();
/*     */       
/* 202 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("TaxEfficiency") + ": ", CFG.getPrecision2(GameValues.budget.TAXATION_LEVEL_EFFICIENCY[1] * 100.0F, 100) + "%", Images.tax, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.COLOR_TEXT_MODIFIER_NEUTRAL));
/* 203 */       nElements.add(new MenuElement_HoverElement(nData));
/* 204 */       nData.clear();
/*     */       
/* 206 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("MonthlyIncomeEconomy") + ": ", CFG.getPrecision2(GameValues.budget.TAXATION_LEVEL_INCOME_ECONOMY[1] * 100.0F, 100) + "%", Game_Calendar.IMG_ECONOMY, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.COLOR_TEXT_MODIFIER_NEUTRAL));
/* 207 */       nElements.add(new MenuElement_HoverElement(nData));
/* 208 */       nData.clear();
/*     */       
/* 210 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Unrest") + ": ", "" + Game.lang.get("XPerMonth", CFG.getPrecision2(GameValues.budget.TAXATION_LEVEL_UNREST_PER_MONTH[1], 100)), Images.revolutionRisk, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.COLOR_TEXT_MODIFIER_NEUTRAL));
/* 211 */       nElements.add(new MenuElement_HoverElement(nData));
/* 212 */       nData.clear();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     }
/*     */     else {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 227 */       nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("SevereTaxation"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 228 */       nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.gold, CFG.PADDING, 0));
/* 229 */       nElements.add(new MenuElement_HoverElement(nData));
/* 230 */       nData.clear();
/*     */       
/* 232 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("TaxEfficiency") + ": ", "+" + CFG.getPrecision2(GameValues.budget.TAXATION_LEVEL_EFFICIENCY[2] * 100.0F, 100) + "%", Images.tax, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 233 */       nElements.add(new MenuElement_HoverElement(nData));
/* 234 */       nData.clear();
/*     */       
/* 236 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("MonthlyIncomeEconomy") + ": ", "+" + CFG.getPrecision2(GameValues.budget.TAXATION_LEVEL_INCOME_ECONOMY[2] * 100.0F, 100) + "%", Game_Calendar.IMG_ECONOMY, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 237 */       nElements.add(new MenuElement_HoverElement(nData));
/* 238 */       nData.clear();
/*     */       
/* 240 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Research") + ": ", "" + CFG.getPrecision2(GameValues.budget.TAXATION_LEVEL_RESEARCH[2] * 100.0F, 100) + "%", Game_Calendar.IMG_TECHNOLOGY, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.COLOR_TEXT_MODIFIER_NEGATIVE));
/* 241 */       nElements.add(new MenuElement_HoverElement(nData));
/* 242 */       nData.clear();
/*     */       
/* 244 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("MonthlyLegacy") + ": ", "" + CFG.getPrecision2(GameValues.budget.TAXATION_LEVEL_LEGACY[2] * 100.0F, 100) + "%", Images.legacy, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.COLOR_TEXT_MODIFIER_NEGATIVE));
/* 245 */       nElements.add(new MenuElement_HoverElement(nData));
/* 246 */       nData.clear();
/*     */       
/* 248 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Unrest") + ": ", "" + Game.lang.get("XPerMonth", CFG.getPrecision2(GameValues.budget.TAXATION_LEVEL_UNREST_PER_MONTH[2], 100)), Images.revolutionRisk, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.COLOR_TEXT_MODIFIER_NEGATIVE));
/* 249 */       nElements.add(new MenuElement_HoverElement(nData));
/* 250 */       nData.clear();
/*     */     } 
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
/* 277 */     this.menuElementHover = new MenuElement_Hover(nElements);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setIsHovered(boolean isHovered) {
/* 282 */     super.setIsHovered(isHovered);
/*     */     
/* 284 */     lTimeAnimation = CFG.currentTimeMillis;
/* 285 */     animationState = 0;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\button\ButtonStatsBudget_Icon.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */