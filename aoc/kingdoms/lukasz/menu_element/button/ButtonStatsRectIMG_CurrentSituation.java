/*     */ package aoc.kingdoms.lukasz.menu_element.button;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Button_TextBonus;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Image;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Line;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text;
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
/*     */ public class ButtonStatsRectIMG_CurrentSituation
/*     */   extends Button
/*     */ {
/*     */   public int iconWidth;
/*     */   public int iconHeight;
/*     */   public int maxIconWidth;
/*  32 */   protected static long lTimeAnimation = 0L;
/*  33 */   protected static int animationState = 0;
/*     */   
/*     */   public ButtonStatsRectIMG_CurrentSituation(String sText, int imageID, int iPosX, int iPosY, int nWidth, int nHeight, int maxIconWidth) {
/*  36 */     init(sText, CFG.FONT_REGULAR_SMALL, 0, iPosX, iPosY, nWidth, nHeight, true, true, false, false);
/*     */     
/*  38 */     this.maxIconWidth = maxIconWidth;
/*     */     
/*  40 */     float iconScale = getImageScale(Images.currentSituation) * 1.3F;
/*  41 */     this.iconWidth = (int)(ImageManager.getImage(Images.currentSituation).getWidth() * iconScale);
/*  42 */     this.iconHeight = (int)(ImageManager.getImage(Images.currentSituation).getHeight() * iconScale);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void drawButtonBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/*  47 */     iTranslateX = getPosX() + iTranslateX;
/*  48 */     iTranslateY = getPosY() + iTranslateY;
/*     */     
/*  50 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_BG_BLUE.r, Colors.COLOR_GRADIENT_BG_BLUE.g, Colors.COLOR_GRADIENT_BG_BLUE.b, (getIsHovered() || isActive) ? 0.5F : 0.2F));
/*  51 */     Renderer.drawBox(oSB, Images.statsRectBG, iTranslateX, iTranslateY, getWidth(), getHeight(), 1.0F);
/*  52 */     oSB.setColor(Color.WHITE);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  58 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 0.65F));
/*  59 */     Images.gradientFull.draw(oSB, iTranslateX, iTranslateY, getWidth(), getHeight());
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  64 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 0.3F));
/*  65 */     Images.gradientXY.draw(oSB, iTranslateX, iTranslateY, getWidth(), getHeight());
/*     */ 
/*     */     
/*  68 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.25F));
/*  69 */     Images.gradientXY.draw(oSB, iTranslateX, iTranslateY, getWidth(), CFG.PADDING * 2, false, true);
/*  70 */     Images.gradientXY.draw(oSB, iTranslateX, iTranslateY + getHeight() - CFG.PADDING * 2, getWidth(), CFG.PADDING * 2);
/*     */     
/*  72 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.25F));
/*  73 */     Renderer.drawBox(oSB, Images.statsRectBGBorder, iTranslateX, iTranslateY, getWidth(), getHeight(), 1.0F);
/*     */     
/*  75 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.5F));
/*  76 */     Images.gradientFull.draw(oSB, iTranslateX, iTranslateY + getHeight() - 1, getWidth(), 1);
/*  77 */     Images.gradientFull.draw(oSB, iTranslateX, iTranslateY, getWidth(), 1);
/*     */     
/*  79 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 0.85F));
/*  80 */     Images.gradientFull.draw(oSB, iTranslateX, iTranslateY + getHeight() - 2, getWidth(), 1);
/*  81 */     Images.gradientFull.draw(oSB, iTranslateX, iTranslateY + 1, getWidth(), 1);
/*     */ 
/*     */     
/*  84 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.55F));
/*  85 */     Images.gradientFull.draw(oSB, iTranslateX, iTranslateY + getHeight() - 1, getWidth(), 1);
/*  86 */     Images.gradientFull.draw(oSB, iTranslateX, iTranslateY, getWidth(), 1);
/*     */     
/*  88 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 0.9F));
/*  89 */     Images.gradientFull.draw(oSB, iTranslateX, iTranslateY + getHeight() - 2, getWidth(), 1);
/*  90 */     Images.gradientFull.draw(oSB, iTranslateX, iTranslateY + 1, getWidth(), 1);
/*     */     
/*  92 */     if (getClickable() && getIsHovered() && animationState >= 0) {
/*  93 */       if (animationState == 0) {
/*  94 */         float drawPerc = Math.min(1.0F * (float)(CFG.currentTimeMillis - lTimeAnimation) / 1000.0F, 1.0F);
/*     */         
/*  96 */         oSB.setColor(ButtonGame.getColorLine());
/*  97 */         Images.line_32_off1.draw(oSB, iTranslateX + CFG.PADDING, iTranslateY + 1, (int)((getWidth() - CFG.PADDING * 2) * drawPerc), 1);
/*  98 */         Images.line_32_off1.draw(oSB, iTranslateX + CFG.PADDING, iTranslateY + getHeight() - 2, (int)((getWidth() - CFG.PADDING * 2) * drawPerc), 1);
/*     */         
/* 100 */         if (lTimeAnimation < CFG.currentTimeMillis - 1000L) {
/* 101 */           animationState++;
/* 102 */           lTimeAnimation = CFG.currentTimeMillis;
/*     */         } 
/*     */       } else {
/*     */         
/* 106 */         float drawPerc = Math.min(1.0F * (float)(CFG.currentTimeMillis - lTimeAnimation) / 1000.0F, 1.0F);
/*     */         
/* 108 */         oSB.setColor(ButtonGame.getColorLine());
/* 109 */         Images.line_32_off1.draw(oSB, iTranslateX + CFG.PADDING + (int)((getWidth() - CFG.PADDING * 2) * drawPerc), iTranslateY + 1, getWidth() - CFG.PADDING * 2 - (int)((getWidth() - CFG.PADDING * 2) * drawPerc), 1);
/* 110 */         Images.line_32_off1.draw(oSB, iTranslateX + CFG.PADDING + (int)((getWidth() - CFG.PADDING * 2) * drawPerc), iTranslateY + getHeight() - 2, getWidth() - CFG.PADDING * 2 - (int)((getWidth() - CFG.PADDING * 2) * drawPerc), 1);
/*     */         
/* 112 */         if (lTimeAnimation < CFG.currentTimeMillis - 1000L) {
/* 113 */           animationState = 0;
/* 114 */           lTimeAnimation = CFG.currentTimeMillis;
/*     */         } 
/*     */       } 
/*     */       
/* 118 */       oSB.setColor(Color.WHITE);
/*     */     } 
/*     */     
/* 121 */     oSB.setColor(Color.WHITE);
/*     */   }
/*     */   
/*     */   public static final float getBoxAlpha(boolean clickable, boolean isHovered, boolean isActive) {
/* 125 */     return clickable ? (isActive ? 0.85F : (isHovered ? 0.7F : 0.5F)) : 0.2F;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 130 */     ImageManager.getImage(Images.currentSituation).draw(oSB, getPosX() + CFG.PADDING + this.maxIconWidth / 2 - this.iconWidth / 2 + iTranslateX, getPosY() + (getHeight() - this.iconHeight) / 2 + iTranslateY, this.iconWidth, this.iconHeight);
/*     */     
/* 132 */     Renderer.drawTextWithShadow(oSB, this.fontID, getTextToDraw(), getPosX() + CFG.PADDING * 2 + this.maxIconWidth + (getWidth() - CFG.PADDING * 2 + this.maxIconWidth) / 2 - getTextWidth() / 2 + iTranslateX, getPosY() + getHeight() / 2 - this.iTextHeight / 2 + iTranslateY, getColor(isActive));
/*     */   }
/*     */   
/*     */   private final float getImageScale(int iImageID) {
/* 136 */     return CFG.TEXT_HEIGHT / ImageManager.getImage(iImageID).getHeight();
/*     */   }
/*     */ 
/*     */   
/*     */   protected Color getColor(boolean isActive) {
/* 141 */     return Colors.getColorButtonHover(isActive, getIsHovered());
/*     */   }
/*     */ 
/*     */   
/*     */   public String getTextToDraw() {
/* 146 */     if (this.iCurrent != Game.player.currSituation.currentSituationNum) {
/* 147 */       setText("" + Game.player.currSituation.currentSituationNum);
/* 148 */       this.iCurrent = Game.player.currSituation.currentSituationNum;
/*     */     } 
/*     */     
/* 151 */     return super.getTextToDraw();
/*     */   }
/*     */ 
/*     */   
/*     */   public void buildElementHover() {
/* 156 */     List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 157 */     List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */     
/* 159 */     nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("CurrentSituation"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 160 */     nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.currentSituation, CFG.PADDING, 0));
/* 161 */     nElements.add(new MenuElement_HoverElement(nData));
/* 162 */     nData.clear();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 169 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Messages") + ": ", "" + Game.player.currSituation.currentSituationNum, Images.currentSituation, CFG.FONT_REGULAR, CFG.FONT_BOLD, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 170 */     nElements.add(new MenuElement_HoverElement(nData));
/* 171 */     nData.clear();
/*     */     
/* 173 */     if (Game.player.currSituation.currentSituationNum > 0) {
/* 174 */       nData.add(new MenuElement_HoverElement_Type_Line());
/* 175 */       nElements.add(new MenuElement_HoverElement(nData));
/* 176 */       nData.clear();
/*     */       
/* 178 */       if (Game.player.currSituation.noActiveResearch) {
/* 179 */         nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("NoActiveResearch"), CFG.FONT_REGULAR_SMALL));
/* 180 */         nData.add(new MenuElement_HoverElement_Type_Image(Game_Calendar.IMG_TECHNOLOGY, CFG.PADDING, 0));
/* 181 */         nElements.add(new MenuElement_HoverElement(nData));
/* 182 */         nData.clear();
/*     */       } 
/*     */       
/* 185 */       if (Game.player.currSituation.maxAmountOfGold) {
/* 186 */         nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("MaximumAmountOfGold") + ": ", CFG.FONT_REGULAR_SMALL));
/* 187 */         nData.add(new MenuElement_HoverElement_Type_Text(CFG.getPrecision2((Game.getCiv(Game.player.iCivID)).fGold, 1) + " / " + CFG.getPrecision2(Game.getMaxAmountOfGold(Game.player.iCivID), 1), CFG.FONT_BOLD_SMALL, Colors.COLOR_TEXT_MODIFIER_NEGATIVE));
/* 188 */         nData.add(new MenuElement_HoverElement_Type_Image(Images.gold, CFG.PADDING, 0));
/* 189 */         nElements.add(new MenuElement_HoverElement(nData));
/* 190 */         nData.clear();
/*     */       } 
/*     */       
/* 193 */       if (Game.player.currSituation.missionCanBeUnlocked) {
/* 194 */         nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Missions") + ": " + Game.lang.get("Available"), CFG.FONT_REGULAR_SMALL));
/* 195 */         nData.add(new MenuElement_HoverElement_Type_Image(Images.missions, CFG.PADDING, 0));
/* 196 */         nElements.add(new MenuElement_HoverElement(nData));
/* 197 */         nData.clear();
/*     */       } 
/*     */       
/* 200 */       if (Game.player.currSituation.chooseRivals) {
/* 201 */         nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("ChooseYourRivals"), CFG.FONT_REGULAR_SMALL));
/* 202 */         nData.add(new MenuElement_HoverElement_Type_Image(Images.rivals, CFG.PADDING, 0));
/* 203 */         nElements.add(new MenuElement_HoverElement(nData));
/* 204 */         nData.clear();
/*     */       } 
/*     */       
/* 207 */       if (Game.player.currSituation.availableAdvantage) {
/* 208 */         nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("AdvantagePoints") + ": ", CFG.FONT_REGULAR_SMALL));
/* 209 */         nData.add(new MenuElement_HoverElement_Type_Text("" + Game.getCiv(Game.player.iCivID).getAdvantagePoints(), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 210 */         nData.add(new MenuElement_HoverElement_Type_Image(Images.advantages, CFG.PADDING, 0));
/* 211 */         nElements.add(new MenuElement_HoverElement(nData));
/* 212 */         nData.clear();
/*     */       } 
/*     */       
/* 215 */       if (Game.player.currSituation.newLawAvailable) {
/* 216 */         nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Law") + ": ", CFG.FONT_REGULAR_SMALL));
/* 217 */         nData.add(new MenuElement_HoverElement_Type_Text("" + Game.lang.get("Unlocked"), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 218 */         nData.add(new MenuElement_HoverElement_Type_Image(Images.law, CFG.PADDING, 0));
/* 219 */         nElements.add(new MenuElement_HoverElement(nData));
/* 220 */         nData.clear();
/*     */       } 
/*     */       
/* 223 */       if (Game.player.currSituation.highInflation) {
/* 224 */         nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("HighInflation") + ": ", CFG.FONT_REGULAR_SMALL));
/* 225 */         nData.add(new MenuElement_HoverElement_Type_Text(CFG.getPrecision2(Game.getCiv(Game.player.iCivID).getInflation() * 100.0F, 100) + "%", CFG.FONT_BOLD_SMALL, Colors.COLOR_TEXT_MODIFIER_NEGATIVE));
/* 226 */         nData.add(new MenuElement_HoverElement_Type_Image(Images.inflation, CFG.PADDING, 0));
/* 227 */         nElements.add(new MenuElement_HoverElement(nData));
/* 228 */         nData.clear();
/*     */       } 
/*     */       
/* 231 */       if (Game.player.currSituation.nonCoreProvinces) {
/* 232 */         nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("NonCoreProvince"), CFG.FONT_REGULAR_SMALL));
/* 233 */         nData.add(new MenuElement_HoverElement_Type_Image(Images.core, CFG.PADDING, 0));
/* 234 */         nElements.add(new MenuElement_HoverElement(nData));
/* 235 */         nData.clear();
/*     */       } 
/*     */       
/* 238 */       if (Game.player.currSituation.differentReligionProvinces) {
/* 239 */         nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("DifferentReligion"), CFG.FONT_REGULAR_SMALL));
/* 240 */         nData.add(new MenuElement_HoverElement_Type_Image(Images.religion, CFG.PADDING, 0));
/* 241 */         nElements.add(new MenuElement_HoverElement(nData));
/* 242 */         nData.clear();
/*     */       } 
/*     */       
/* 245 */       if (Game.player.currSituation.availableCivilizationLegacy) {
/* 246 */         nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("AvailableCivilizationLegacy"), CFG.FONT_REGULAR_SMALL));
/* 247 */         nData.add(new MenuElement_HoverElement_Type_Image(Images.legacy, CFG.PADDING, 0));
/* 248 */         nElements.add(new MenuElement_HoverElement(nData));
/* 249 */         nData.clear();
/*     */       } 
/*     */       
/* 252 */       if (Game.player.currSituation.noAdvisor > 0) {
/* 253 */         nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("NoAdvisor"), CFG.FONT_REGULAR_SMALL));
/* 254 */         nData.add(new MenuElement_HoverElement_Type_Image(Images.skill, CFG.PADDING, 0));
/* 255 */         nElements.add(new MenuElement_HoverElement(nData));
/* 256 */         nData.clear();
/*     */       } 
/*     */       
/* 259 */       if (Game.player.currSituation.promoteAdvisor > 0) {
/* 260 */         nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("PromoteAdvisor"), CFG.FONT_REGULAR_SMALL));
/* 261 */         nData.add(new MenuElement_HoverElement_Type_Image(Images.skill, CFG.PADDING, 0));
/* 262 */         nElements.add(new MenuElement_HoverElement(nData));
/* 263 */         nData.clear();
/*     */       } 
/*     */       
/* 266 */       if (Game.player.currSituation.lackOfGeneral) {
/* 267 */         nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("LackOfGeneral"), CFG.FONT_REGULAR_SMALL));
/* 268 */         nData.add(new MenuElement_HoverElement_Type_Image(Images.general, CFG.PADDING, 0));
/* 269 */         nElements.add(new MenuElement_HoverElement(nData));
/* 270 */         nData.clear();
/*     */       } 
/*     */       
/* 273 */       if (Game.player.currSituation.upgradeCapitalCity) {
/* 274 */         nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("UpgradeCapitalCity"), CFG.FONT_REGULAR_SMALL));
/* 275 */         nData.add(new MenuElement_HoverElement_Type_Image(Images.capital, CFG.PADDING, 0));
/* 276 */         nElements.add(new MenuElement_HoverElement(nData));
/* 277 */         nData.clear();
/*     */       } 
/*     */       
/* 280 */       if (Game.player.currSituation.upgradeSupremeCourt) {
/* 281 */         nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("UpgradeSupremeCourt"), CFG.FONT_REGULAR_SMALL));
/* 282 */         nData.add(new MenuElement_HoverElement_Type_Image(Images.stability, CFG.PADDING, 0));
/* 283 */         nElements.add(new MenuElement_HoverElement(nData));
/* 284 */         nData.clear();
/*     */       } 
/*     */       
/* 287 */       if (Game.player.currSituation.militaryAcademyCanBeUpgraded) {
/* 288 */         nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("UpgradeMilitaryAcademy"), CFG.FONT_REGULAR_SMALL));
/* 289 */         nData.add(new MenuElement_HoverElement_Type_Image(Game_Calendar.IMG_MANPOWER, CFG.PADDING, 0));
/* 290 */         nElements.add(new MenuElement_HoverElement(nData));
/* 291 */         nData.clear();
/*     */       } 
/*     */       
/* 294 */       if (Game.player.currSituation.militaryAcademyForGeneralsCanBeUpgraded) {
/* 295 */         nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("UpgradeMilitaryAcademyForGenerals"), CFG.FONT_REGULAR_SMALL));
/* 296 */         nData.add(new MenuElement_HoverElement_Type_Image(Images.general, CFG.PADDING, 0));
/* 297 */         nElements.add(new MenuElement_HoverElement(nData));
/* 298 */         nData.clear();
/*     */       } 
/*     */       
/* 301 */       if (Game.player.currSituation.upgradeNuclearReactor) {
/* 302 */         nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("UpgradeNuclearReactor"), CFG.FONT_REGULAR_SMALL));
/* 303 */         nData.add(new MenuElement_HoverElement_Type_Image(Images.nuke, CFG.PADDING, 0));
/* 304 */         nElements.add(new MenuElement_HoverElement(nData));
/* 305 */         nData.clear();
/*     */       } 
/*     */       
/* 308 */       if (Game.player.currSituation.wonderCanBeBuilt) {
/* 309 */         nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("AWonderCanBeBuilt"), CFG.FONT_REGULAR_SMALL));
/* 310 */         nData.add(new MenuElement_HoverElement_Type_Image(Images.mapModesWonders, CFG.PADDING, 0));
/* 311 */         nElements.add(new MenuElement_HoverElement(nData));
/* 312 */         nData.clear();
/*     */       } 
/*     */     } 
/*     */     
/* 316 */     if (CFG.isDesktop()) {
/* 317 */       nData.add(new MenuElement_HoverElement_Type_Line());
/* 318 */       nElements.add(new MenuElement_HoverElement(nData));
/* 319 */       nData.clear();
/*     */       
/* 321 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Shortcut") + ": ", CFG.FONT_REGULAR_SMALL, Colors.HOVER_LEFT));
/* 322 */       nData.add(new MenuElement_HoverElement_Type_Text("T", CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 323 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.currentSituation, CFG.PADDING, 0));
/* 324 */       nElements.add(new MenuElement_HoverElement(nData));
/* 325 */       nData.clear();
/*     */     } 
/*     */     
/* 328 */     this.menuElementHover = new MenuElement_Hover(nElements);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setIsHovered(boolean isHovered) {
/* 333 */     super.setIsHovered(isHovered);
/*     */     
/* 335 */     lTimeAnimation = CFG.currentTimeMillis;
/* 336 */     animationState = 0;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\button\ButtonStatsRectIMG_CurrentSituation.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */