/*     */ package aoc.kingdoms.lukasz.menu_element.button;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*     */ import aoc.kingdoms.lukasz.map.WondersManager;
/*     */ import aoc.kingdoms.lukasz.map.province.ProvinceDraw;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Image;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTemporaryLoad;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Line;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG_Clear;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Province.InGame_ProvinceInfo;
/*     */ import aoc.kingdoms.lukasz.textures.Image;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ public class ButtonWonderProvince
/*     */   extends Button
/*     */ {
/*  31 */   public static long lTimeAnimation = 0L;
/*  32 */   public static int animationState = 0;
/*     */   
/*     */   public static final int ANIMATION_T = 1000;
/*     */   public int wonderID;
/*     */   public int iProvinceID;
/*     */   
/*     */   public ButtonWonderProvince(int iPosX, int iPosY, int wonderID, int iProvinceID) {
/*  39 */     this.wonderID = wonderID;
/*  40 */     this.iProvinceID = iProvinceID;
/*     */     
/*  42 */     init((String)null, CFG.FONT_REGULAR_SMALL, this.iTextPositionX, iPosX, iPosY, getButtonWidth(), getButtonHeight(), true, true, false, false);
/*     */   }
/*     */ 
/*     */   
/*     */   public void drawButtonBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/*  47 */     ((Image)WondersManager.wonderImages.get(((WondersManager.Wonders)WondersManager.wonders.get(this.wonderID)).ImageID)).draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, ImageManager.getImage(Images.wonderFrame).getWidth(), ImageManager.getImage(Images.wonderFrame).getHeight());
/*     */     
/*  49 */     ImageManager.getImage(Images.wonderFrame).draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY);
/*  50 */     oSB.setColor(Color.WHITE);
/*     */ 
/*     */     
/*  53 */     if ((Game.getProvince(this.iProvinceID)).wonderConstruction != null) {
/*  54 */       float fUnderConstruction = (Game.getProvince(this.iProvinceID)).wonderConstruction.daysLeft / (Game.getProvince(this.iProvinceID)).wonderConstruction.investTime;
/*     */       
/*  56 */       if (fUnderConstruction < 0.0F) {
/*  57 */         fUnderConstruction = 0.0F;
/*     */       }
/*     */       
/*  60 */       oSB.setColor(new Color(ProvinceDraw.progressBarBG));
/*  61 */       ImageManager.getImage(Images.progressBarFrameMask).draw(oSB, getPosX() + getWidth() / 2 - ImageManager.getImage(Images.progressBarFrameMask).getWidth() / 2 + iTranslateX, getPosY() - CFG.PADDING + getHeight() - ImageManager.getImage(Images.progressBarFrame).getHeight() / 2 - ImageManager.getImage(Images.progressBarFrameMask).getHeight() / 2 + iTranslateY);
/*     */       
/*  63 */       oSB.setColor(new Color(ProvinceDraw.progressBar));
/*  64 */       ImageManager.getImage(Images.progressBarFrameMask).draw(oSB, getPosX() + getWidth() / 2 - ImageManager.getImage(Images.progressBarFrameMask).getWidth() / 2 + iTranslateX, getPosY() - CFG.PADDING + getHeight() - ImageManager.getImage(Images.progressBarFrame).getHeight() / 2 - ImageManager.getImage(Images.progressBarFrameMask).getHeight() / 2 + iTranslateY, (int)(ImageManager.getImage(Images.progressBarFrameMask).getWidth() * (1.0F - fUnderConstruction)), ImageManager.getImage(Images.progressBarFrameMask).getHeight());
/*     */       
/*  66 */       oSB.setColor(Color.WHITE);
/*  67 */       ImageManager.getImage(Images.progressBarFrame).draw(oSB, getPosX() + getWidth() / 2 - ImageManager.getImage(Images.progressBarFrame).getWidth() / 2 + iTranslateX, getPosY() - CFG.PADDING + getHeight() - ImageManager.getImage(Images.progressBarFrame).getHeight() + iTranslateY);
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  76 */     if (animationState >= 0) {
/*  77 */       if (animationState == 0) {
/*  78 */         float drawPerc = Math.min(1.0F * (float)(CFG.currentTimeMillis - lTimeAnimation) / 1000.0F, 1.0F);
/*     */         
/*  80 */         oSB.setColor(getColorLine());
/*  81 */         Images.line_32_off1.draw(oSB, getPosX() + CFG.PADDING + iTranslateX, getPosY() + 1 + iTranslateY, (int)((getWidth() - CFG.PADDING * 2) * drawPerc), 1);
/*  82 */         Images.line_32_off1.draw(oSB, getPosX() + CFG.PADDING + iTranslateX, getPosY() + getHeight() - 2 + iTranslateY, (int)((getWidth() - CFG.PADDING * 2) * drawPerc), 1);
/*     */         
/*  84 */         if (lTimeAnimation < CFG.currentTimeMillis - 1000L) {
/*  85 */           animationState++;
/*  86 */           lTimeAnimation = CFG.currentTimeMillis;
/*     */         } 
/*     */       } else {
/*     */         
/*  90 */         float drawPerc = Math.min(1.0F * (float)(CFG.currentTimeMillis - lTimeAnimation) / 1000.0F, 1.0F);
/*     */         
/*  92 */         oSB.setColor(getColorLine());
/*  93 */         Images.line_32_off1.draw(oSB, getPosX() + CFG.PADDING + (int)((getWidth() - CFG.PADDING * 2) * drawPerc) + iTranslateX, getPosY() + iTranslateY, getWidth() - CFG.PADDING * 2 - (int)((getWidth() - CFG.PADDING * 2) * drawPerc), 1);
/*  94 */         Images.line_32_off1.draw(oSB, getPosX() + CFG.PADDING + (int)((getWidth() - CFG.PADDING * 2) * drawPerc) + iTranslateX, getPosY() + getHeight() - 1 + iTranslateY, getWidth() - CFG.PADDING * 2 - (int)((getWidth() - CFG.PADDING * 2) * drawPerc), 1);
/*     */         
/*  96 */         if (lTimeAnimation < CFG.currentTimeMillis - 1000L) {
/*  97 */           animationState = 0;
/*  98 */           lTimeAnimation = CFG.currentTimeMillis;
/*     */         } 
/*     */       } 
/*     */       
/* 102 */       oSB.setColor(Color.WHITE);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {}
/*     */   
/*     */   public static int getButtonHeight() {
/* 110 */     return ImageManager.getImage(Images.wonderFrame).getHeight();
/*     */   }
/*     */   
/*     */   public static int getButtonWidth() {
/* 114 */     return ImageManager.getImage(Images.wonderFrame).getWidth();
/*     */   }
/*     */ 
/*     */   
/*     */   public void buildElementHover() {
/* 119 */     this.menuElementHover = getHoverWonder(this.iProvinceID, this.wonderID, true);
/*     */   }
/*     */   
/*     */   public static MenuElement_Hover getHoverWonder(int iProvinceID, int wonderID, boolean inProvinceInfo) {
/* 123 */     List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 124 */     List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */ 
/*     */     
/* 127 */     nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("Wonder") + ": ", CFG.FONT_BOLD));
/* 128 */     nData.add(new MenuElement_HoverElement_Type_TextTitle_BG_Clear(((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).Name, CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 129 */     nElements.add(new MenuElement_HoverElement(nData));
/* 130 */     nData.clear();
/*     */     
/* 132 */     nData.add(new MenuElement_HoverElement_Type_ImageTemporaryLoad("map/" + Game.map.getFile_ActiveMap_Path() + "wonders/" + "wondersImagesBig/" + CFG.getRescouresPath_Short() + ((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).ImageID + ".png"));
/* 133 */     nElements.add(new MenuElement_HoverElement(nData));
/* 134 */     nData.clear();
/*     */     
/* 136 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Province") + ": ", CFG.FONT_REGULAR_SMALL));
/* 137 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.getProvince(iProvinceID).getProvinceName(), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 138 */     nElements.add(new MenuElement_HoverElement(nData));
/* 139 */     nData.clear();
/*     */     
/* 141 */     if (Game.getProvince(iProvinceID).getWonderBuilt()) {
/* 142 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("WonderConstructed") + ": ", CFG.FONT_REGULAR_SMALL));
/* 143 */       nElements.add(new MenuElement_HoverElement(nData));
/* 144 */       nData.clear();
/*     */       
/* 146 */       nData.add(new MenuElement_HoverElement_Type_Line());
/* 147 */       nElements.add(new MenuElement_HoverElement(nData));
/* 148 */       nData.clear();
/*     */     }
/* 150 */     else if ((Game.getProvince(iProvinceID)).wonderConstruction != null) {
/* 151 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("ConstructionWillBeCompleted") + ": ", CFG.FONT_REGULAR_SMALL));
/* 152 */       nData.add(new MenuElement_HoverElement_Type_Text("" + Game_Calendar.getDate_ByTurnID(Game_Calendar.TURN_ID + (Game.getProvince(iProvinceID)).wonderConstruction.daysLeft), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 153 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.time, CFG.PADDING, 0));
/* 154 */       nElements.add(new MenuElement_HoverElement(nData));
/* 155 */       nData.clear();
/*     */       
/* 157 */       nData.add(new MenuElement_HoverElement_Type_Line());
/* 158 */       nElements.add(new MenuElement_HoverElement(nData));
/* 159 */       nData.clear();
/*     */     } 
/*     */     
/* 162 */     if (((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).MonthlyIncome != 0.0F) {
/* 163 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("MonthlyIncome") + ": ", CFG.FONT_REGULAR_SMALL));
/* 164 */       nData.add(new MenuElement_HoverElement_Type_Text("" + ((((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).MonthlyIncome > 0.0F) ? "+" : "") + CFG.getPrecision2(((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).MonthlyIncome, 100) + "", CFG.FONT_BOLD_SMALL, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 165 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.gold, CFG.PADDING, 0));
/* 166 */       nElements.add(new MenuElement_HoverElement(nData));
/* 167 */       nData.clear();
/*     */     } 
/*     */     
/* 170 */     if (((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).LocalTaxEfficiency != 0.0F) {
/* 171 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("LocalTaxEfficiency") + ": ", CFG.FONT_REGULAR_SMALL));
/* 172 */       nData.add(new MenuElement_HoverElement_Type_Text("" + ((((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).LocalTaxEfficiency > 0.0F) ? "+" : "") + CFG.getPrecision2(((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).LocalTaxEfficiency, 100) + "%", CFG.FONT_BOLD_SMALL, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 173 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.gold, CFG.PADDING, 0));
/* 174 */       nElements.add(new MenuElement_HoverElement(nData));
/* 175 */       nData.clear();
/*     */     } 
/*     */     
/* 178 */     if (((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).TaxEfficiency != 0.0F) {
/* 179 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("TaxEfficiency") + ": ", CFG.FONT_REGULAR_SMALL));
/* 180 */       nData.add(new MenuElement_HoverElement_Type_Text("" + ((((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).TaxEfficiency > 0.0F) ? "+" : "") + CFG.getPrecision2(((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).TaxEfficiency, 100) + "%", CFG.FONT_BOLD_SMALL, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 181 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.gold, CFG.PADDING, 0));
/* 182 */       nElements.add(new MenuElement_HoverElement(nData));
/* 183 */       nData.clear();
/*     */     } 
/*     */     
/* 186 */     if (((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).ProductionEfficiency != 0.0F) {
/* 187 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("ProductionEfficiency") + ": ", CFG.FONT_REGULAR_SMALL));
/* 188 */       nData.add(new MenuElement_HoverElement_Type_Text("" + ((((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).ProductionEfficiency > 0.0F) ? "+" : "") + CFG.getPrecision2(((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).ProductionEfficiency, 100) + "%", CFG.FONT_BOLD_SMALL, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 189 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.goods, CFG.PADDING, 0));
/* 190 */       nElements.add(new MenuElement_HoverElement(nData));
/* 191 */       nData.clear();
/*     */     } 
/*     */     
/* 194 */     if (((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).ProvinceMaintenance != 0.0F) {
/* 195 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("ProvinceMaintenance") + ": ", CFG.FONT_REGULAR_SMALL));
/* 196 */       nData.add(new MenuElement_HoverElement_Type_Text("" + ((((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).ProvinceMaintenance > 0.0F) ? "+" : "") + CFG.getPrecision2(((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).ProvinceMaintenance, 100) + "%", CFG.FONT_BOLD_SMALL, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 197 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.provinces, CFG.PADDING, 0));
/* 198 */       nElements.add(new MenuElement_HoverElement(nData));
/* 199 */       nData.clear();
/*     */     } 
/* 201 */     if (((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).BuildingsMaintenanceCost != 0.0F) {
/* 202 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("BuildingsMaintenanceCost") + ": ", CFG.FONT_REGULAR_SMALL));
/* 203 */       nData.add(new MenuElement_HoverElement_Type_Text("" + ((((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).BuildingsMaintenanceCost > 0.0F) ? "+" : "") + CFG.getPrecision2(((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).BuildingsMaintenanceCost * 100.0F, 100) + "%", CFG.FONT_BOLD_SMALL, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 204 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.buildings, CFG.PADDING, 0));
/* 205 */       nElements.add(new MenuElement_HoverElement(nData));
/* 206 */       nData.clear();
/*     */     } 
/*     */     
/* 209 */     if (((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).Economy != 0.0F) {
/* 210 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Economy") + ": ", CFG.FONT_REGULAR_SMALL));
/* 211 */       nData.add(new MenuElement_HoverElement_Type_Text("" + ((((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).Economy > 0.0F) ? "+" : "") + CFG.getPrecision2(((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).Economy, 100) + "", CFG.FONT_BOLD_SMALL, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 212 */       nData.add(new MenuElement_HoverElement_Type_Image(Game_Calendar.IMG_ECONOMY, CFG.PADDING, 0));
/* 213 */       nElements.add(new MenuElement_HoverElement(nData));
/* 214 */       nData.clear();
/*     */     } 
/*     */ 
/*     */     
/* 218 */     if (((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).GrowthRate != 0.0F) {
/* 219 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("GrowthRate") + ": ", CFG.FONT_REGULAR_SMALL));
/* 220 */       nData.add(new MenuElement_HoverElement_Type_Text("" + ((((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).GrowthRate > 0.0F) ? "+" : "") + CFG.getPrecision2(((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).GrowthRate, 100) + "%", CFG.FONT_BOLD_SMALL, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 221 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.populationGrowth, CFG.PADDING, 0));
/* 222 */       nElements.add(new MenuElement_HoverElement(nData));
/* 223 */       nData.clear();
/*     */     } 
/*     */     
/* 226 */     if (((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).Research != 0.0F) {
/* 227 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Research") + ": ", CFG.FONT_REGULAR_SMALL));
/* 228 */       nData.add(new MenuElement_HoverElement_Type_Text("" + ((((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).Research > 0.0F) ? "+" : "") + CFG.getPrecision2(((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).Research, 100) + "", CFG.FONT_BOLD_SMALL, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 229 */       nData.add(new MenuElement_HoverElement_Type_Image(Game_Calendar.IMG_TECHNOLOGY, CFG.PADDING, 0));
/* 230 */       nElements.add(new MenuElement_HoverElement(nData));
/* 231 */       nData.clear();
/*     */     } 
/*     */     
/* 234 */     if (((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).ResearchPoints != 0.0F) {
/* 235 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("ResearchPerMonth") + ": ", CFG.FONT_REGULAR_SMALL));
/* 236 */       nData.add(new MenuElement_HoverElement_Type_Text("" + ((((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).ResearchPoints > 0.0F) ? "+" : "") + CFG.getPrecision2(((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).ResearchPoints, 100) + "", CFG.FONT_BOLD_SMALL, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 237 */       nData.add(new MenuElement_HoverElement_Type_Image(Game_Calendar.IMG_TECHNOLOGY, CFG.PADDING, 0));
/* 238 */       nElements.add(new MenuElement_HoverElement(nData));
/* 239 */       nData.clear();
/*     */     } 
/*     */     
/* 242 */     if (((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).TechnologyCost != 0.0F) {
/* 243 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("TechnologyCost") + ": ", CFG.FONT_REGULAR_SMALL));
/* 244 */       nData.add(new MenuElement_HoverElement_Type_Text("" + ((((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).TechnologyCost > 0.0F) ? "+" : "") + CFG.getPrecision2(((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).TechnologyCost, 100) + "%", CFG.FONT_BOLD_SMALL, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 245 */       nData.add(new MenuElement_HoverElement_Type_Image(Game_Calendar.IMG_TECHNOLOGY, CFG.PADDING, 0));
/* 246 */       nElements.add(new MenuElement_HoverElement(nData));
/* 247 */       nData.clear();
/*     */     } 
/*     */     
/* 250 */     if (((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).MonthlyLegacy != 0.0F) {
/* 251 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("MonthlyLegacy") + ": ", CFG.FONT_REGULAR_SMALL));
/* 252 */       nData.add(new MenuElement_HoverElement_Type_Text("" + ((((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).MonthlyLegacy > 0.0F) ? "+" : "") + CFG.getPrecision2(((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).MonthlyLegacy, 100) + "", CFG.FONT_BOLD_SMALL, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 253 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.legacy, CFG.PADDING, 0));
/* 254 */       nElements.add(new MenuElement_HoverElement(nData));
/* 255 */       nData.clear();
/*     */     } 
/*     */     
/* 258 */     if (((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).ArmyMaintenance != 0.0F) {
/* 259 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("ArmyMaintenance") + ": ", CFG.FONT_REGULAR_SMALL));
/* 260 */       nData.add(new MenuElement_HoverElement_Type_Text("" + ((((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).ArmyMaintenance > 0.0F) ? "+" : "") + CFG.getPrecision2(((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).ArmyMaintenance, 100) + "%", CFG.FONT_BOLD_SMALL, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 261 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.armyMaintenance, CFG.PADDING, 0));
/* 262 */       nElements.add(new MenuElement_HoverElement(nData));
/* 263 */       nData.clear();
/*     */     } 
/*     */     
/* 266 */     if (((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).MaxManpower != 0.0F) {
/* 267 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("MaximumManpower") + ": ", CFG.FONT_REGULAR_SMALL));
/* 268 */       nData.add(new MenuElement_HoverElement_Type_Text("" + ((((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).MaxManpower > 0.0F) ? "+" : "") + CFG.getPrecision2(((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).MaxManpower, 100) + "", CFG.FONT_BOLD_SMALL, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 269 */       nData.add(new MenuElement_HoverElement_Type_Image(Game_Calendar.IMG_MANPOWER_UP, CFG.PADDING, 0));
/* 270 */       nElements.add(new MenuElement_HoverElement(nData));
/* 271 */       nData.clear();
/*     */     } 
/*     */     
/* 274 */     if (((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).ManpowerRecoverySpeed != 0.0F) {
/* 275 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("ManpowerRecoverySpeed") + ": ", CFG.FONT_REGULAR_SMALL));
/* 276 */       nData.add(new MenuElement_HoverElement_Type_Text("" + ((((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).ManpowerRecoverySpeed > 0.0F) ? "+" : "") + CFG.getPrecision2(((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).ManpowerRecoverySpeed * 100.0F, 100) + "%", CFG.FONT_BOLD_SMALL, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 277 */       nData.add(new MenuElement_HoverElement_Type_Image(Game_Calendar.IMG_MANPOWER_TIME, CFG.PADDING, 0));
/* 278 */       nElements.add(new MenuElement_HoverElement(nData));
/* 279 */       nData.clear();
/*     */     } 
/*     */ 
/*     */     
/* 283 */     if (((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).RecruitmentTime != 0.0F) {
/* 284 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("RecruitmentTime") + ": ", CFG.FONT_REGULAR_SMALL));
/* 285 */       nData.add(new MenuElement_HoverElement_Type_Text("" + ((((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).RecruitmentTime > 0.0F) ? "-" : "") + CFG.getPrecision2(((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).RecruitmentTime, 100) + "%", CFG.FONT_BOLD_SMALL, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 286 */       nData.add(new MenuElement_HoverElement_Type_Image(Game_Calendar.IMG_MANPOWER_TIME, CFG.PADDING, 0));
/* 287 */       nElements.add(new MenuElement_HoverElement(nData));
/* 288 */       nData.clear();
/*     */     } 
/*     */     
/* 291 */     if (((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).RecruitArmyCost != 0.0F) {
/* 292 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("ArmyRecruitmentCost") + ": ", CFG.FONT_REGULAR_SMALL));
/* 293 */       nData.add(new MenuElement_HoverElement_Type_Text("" + ((((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).RecruitArmyCost > 0.0F) ? "-" : "") + CFG.getPrecision2(((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).RecruitArmyCost, 100) + "%", CFG.FONT_BOLD_SMALL, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 294 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.gold, CFG.PADDING, 0));
/* 295 */       nElements.add(new MenuElement_HoverElement(nData));
/* 296 */       nData.clear();
/*     */     } 
/*     */     
/* 299 */     if (((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).RecruitArmyFirstLineCost != 0.0F) {
/* 300 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("FirstLineArmyRecruitmentCost") + ": ", CFG.FONT_REGULAR_SMALL));
/* 301 */       nData.add(new MenuElement_HoverElement_Type_Text("" + ((((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).RecruitArmyFirstLineCost > 0.0F) ? "-" : "") + CFG.getPrecision2(((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).RecruitArmyFirstLineCost, 100) + "%", CFG.FONT_BOLD_SMALL, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 302 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.gold, CFG.PADDING, 0));
/* 303 */       nElements.add(new MenuElement_HoverElement(nData));
/* 304 */       nData.clear();
/*     */     } 
/*     */     
/* 307 */     if (((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).RecruitArmySecondLineCost != 0.0F) {
/* 308 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("SecondLineArmyRecruitmentCost") + ": ", CFG.FONT_REGULAR_SMALL));
/* 309 */       nData.add(new MenuElement_HoverElement_Type_Text("" + ((((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).RecruitArmySecondLineCost > 0.0F) ? "-" : "") + CFG.getPrecision2(((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).RecruitArmySecondLineCost, 100) + "%", CFG.FONT_BOLD_SMALL, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 310 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.gold, CFG.PADDING, 0));
/* 311 */       nElements.add(new MenuElement_HoverElement(nData));
/* 312 */       nData.clear();
/*     */     } 
/*     */     
/* 315 */     if (((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).ConstructionCost != 0.0F) {
/* 316 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("ConstructionCost") + ": ", CFG.FONT_REGULAR_SMALL));
/* 317 */       nData.add(new MenuElement_HoverElement_Type_Text("" + ((((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).ConstructionCost > 0.0F) ? "-" : "") + CFG.getPrecision2(((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).ConstructionCost * 100.0F, 100) + "%", CFG.FONT_BOLD_SMALL, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 318 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.construction, CFG.PADDING, 0));
/* 319 */       nElements.add(new MenuElement_HoverElement(nData));
/* 320 */       nData.clear();
/*     */     } 
/*     */     
/* 323 */     if (((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).AdministrationBuildingsCost != 0.0F) {
/* 324 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("AdministrationBuildingsCost") + ": ", CFG.FONT_REGULAR_SMALL));
/* 325 */       nData.add(new MenuElement_HoverElement_Type_Text("" + ((((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).AdministrationBuildingsCost > 0.0F) ? "-" : "") + CFG.getPrecision2(((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).AdministrationBuildingsCost * 100.0F, 100) + "%", CFG.FONT_BOLD_SMALL, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 326 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.construction, CFG.PADDING, 0));
/* 327 */       nElements.add(new MenuElement_HoverElement(nData));
/* 328 */       nData.clear();
/*     */     } 
/*     */     
/* 331 */     if (((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).EconomyBuildingsCost != 0.0F) {
/* 332 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("EconomyBuildingsCost") + ": ", CFG.FONT_REGULAR_SMALL));
/* 333 */       nData.add(new MenuElement_HoverElement_Type_Text("" + ((((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).EconomyBuildingsCost > 0.0F) ? "-" : "") + CFG.getPrecision2(((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).EconomyBuildingsCost * 100.0F, 100) + "%", CFG.FONT_BOLD_SMALL, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 334 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.construction, CFG.PADDING, 0));
/* 335 */       nElements.add(new MenuElement_HoverElement(nData));
/* 336 */       nData.clear();
/*     */     } 
/*     */     
/* 339 */     if (((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).MilitaryBuildingsCost != 0.0F) {
/* 340 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("MilitaryBuildingsCost") + ": ", CFG.FONT_REGULAR_SMALL));
/* 341 */       nData.add(new MenuElement_HoverElement_Type_Text("" + ((((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).MilitaryBuildingsCost > 0.0F) ? "-" : "") + CFG.getPrecision2(((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).MilitaryBuildingsCost * 100.0F, 100) + "%", CFG.FONT_BOLD_SMALL, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 342 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.construction, CFG.PADDING, 0));
/* 343 */       nElements.add(new MenuElement_HoverElement(nData));
/* 344 */       nData.clear();
/*     */     } 
/*     */     
/* 347 */     if (((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).ConstructionTimeBonus != 0.0F) {
/* 348 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("ConstructionTime") + ": ", CFG.FONT_REGULAR_SMALL));
/* 349 */       nData.add(new MenuElement_HoverElement_Type_Text("" + ((((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).ConstructionTimeBonus > 0.0F) ? "-" : "") + CFG.getPrecision2(((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).ConstructionTimeBonus * 100.0F, 100) + "%", CFG.FONT_BOLD_SMALL, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 350 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.buildTime, CFG.PADDING, 0));
/* 351 */       nElements.add(new MenuElement_HoverElement(nData));
/* 352 */       nData.clear();
/*     */     } 
/*     */     
/* 355 */     if (((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).MaxInfrastructure != 0) {
/* 356 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("MaximumInfrastructureLevel") + ": ", CFG.FONT_REGULAR_SMALL));
/* 357 */       nData.add(new MenuElement_HoverElement_Type_Text("" + ((((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).MaxInfrastructure > 0) ? "+" : "") + ((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).MaxInfrastructure, CFG.FONT_BOLD_SMALL, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 358 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.infrastructure, CFG.PADDING, 0));
/* 359 */       nElements.add(new MenuElement_HoverElement(nData));
/* 360 */       nData.clear();
/*     */     } 
/*     */     
/* 363 */     if (((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).AdvisorMaxLevel != 0) {
/* 364 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("MaximumAdvisorSkillLevel") + ": ", CFG.FONT_REGULAR_SMALL));
/* 365 */       nData.add(new MenuElement_HoverElement_Type_Text("" + ((((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).AdvisorMaxLevel > 0) ? "+" : "") + ((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).AdvisorMaxLevel, CFG.FONT_BOLD_SMALL, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 366 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.skill, CFG.PADDING, 0));
/* 367 */       nElements.add(new MenuElement_HoverElement(nData));
/* 368 */       nData.clear();
/*     */     } 
/*     */     
/* 371 */     if (((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).AdvisorPoolSize != 0) {
/* 372 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("AdvisorPool") + ": ", CFG.FONT_REGULAR_SMALL));
/* 373 */       nData.add(new MenuElement_HoverElement_Type_Text("" + ((((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).AdvisorPoolSize > 0) ? "+" : "") + ((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).AdvisorPoolSize, CFG.FONT_BOLD_SMALL, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 374 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.council, CFG.PADDING, 0));
/* 375 */       nElements.add(new MenuElement_HoverElement(nData));
/* 376 */       nData.clear();
/*     */     } 
/*     */     
/* 379 */     if (((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).BuildingSlot != 0) {
/* 380 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("BuildingSlot") + ": ", CFG.FONT_REGULAR_SMALL));
/* 381 */       nData.add(new MenuElement_HoverElement_Type_Text("" + ((((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).BuildingSlot > 0) ? "+" : "") + ((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).BuildingSlot, CFG.FONT_BOLD_SMALL, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 382 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.build, CFG.PADDING, 0));
/* 383 */       nElements.add(new MenuElement_HoverElement(nData));
/* 384 */       nData.clear();
/*     */     } 
/*     */     
/* 387 */     if (((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).InvestInEconomyCost != 0.0F) {
/* 388 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("InvestInEconomyCost") + ": ", CFG.FONT_REGULAR_SMALL));
/* 389 */       nData.add(new MenuElement_HoverElement_Type_Text("" + ((((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).InvestInEconomyCost > 0.0F) ? "+" : "") + CFG.getPrecision2(((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).InvestInEconomyCost * 100.0F, 100) + "%", CFG.FONT_BOLD_SMALL, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 390 */       nData.add(new MenuElement_HoverElement_Type_Image(Game_Calendar.IMG_ECONOMY_UP, CFG.PADDING, 0));
/* 391 */       nElements.add(new MenuElement_HoverElement(nData));
/* 392 */       nData.clear();
/*     */     } 
/*     */     
/* 395 */     if (((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).IncreaseTaxEfficiencyCost != 0.0F) {
/* 396 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("IncreaseTaxEfficiencyCost") + ": ", CFG.FONT_REGULAR_SMALL));
/* 397 */       nData.add(new MenuElement_HoverElement_Type_Text("" + ((((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).IncreaseTaxEfficiencyCost > 0.0F) ? "+" : "") + CFG.getPrecision2(((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).IncreaseTaxEfficiencyCost * 100.0F, 100) + "%", CFG.FONT_BOLD_SMALL, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 398 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.taxUp, CFG.PADDING, 0));
/* 399 */       nElements.add(new MenuElement_HoverElement(nData));
/* 400 */       nData.clear();
/*     */     } 
/*     */     
/* 403 */     if (((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).IncreaseGrowthRateCost != 0.0F) {
/* 404 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("IncreaseGrowthRateCost") + ": ", CFG.FONT_REGULAR_SMALL));
/* 405 */       nData.add(new MenuElement_HoverElement_Type_Text("" + ((((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).IncreaseGrowthRateCost > 0.0F) ? "+" : "") + CFG.getPrecision2(((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).IncreaseGrowthRateCost * 100.0F, 100) + "%", CFG.FONT_BOLD_SMALL, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 406 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.populationGrowth, CFG.PADDING, 0));
/* 407 */       nElements.add(new MenuElement_HoverElement(nData));
/* 408 */       nData.clear();
/*     */     } 
/*     */     
/* 411 */     if (((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).DevelopInfrastructureCost != 0.0F) {
/* 412 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("DevelopInfrastructureCost") + ": ", CFG.FONT_REGULAR_SMALL));
/* 413 */       nData.add(new MenuElement_HoverElement_Type_Text("" + ((((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).DevelopInfrastructureCost > 0.0F) ? "+" : "") + CFG.getPrecision2(((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).DevelopInfrastructureCost * 100.0F, 100) + "%", CFG.FONT_BOLD_SMALL, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 414 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.infrastructureUp, CFG.PADDING, 0));
/* 415 */       nElements.add(new MenuElement_HoverElement(nData));
/* 416 */       nData.clear();
/*     */     } 
/*     */ 
/*     */     
/* 420 */     if (((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).IncreaseManpowerCost != 0.0F) {
/* 421 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("IncreaseManpowerCost") + ": ", CFG.FONT_REGULAR_SMALL));
/* 422 */       nData.add(new MenuElement_HoverElement_Type_Text("" + ((((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).IncreaseManpowerCost > 0.0F) ? "+" : "") + CFG.getPrecision2(((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).IncreaseManpowerCost, 100) + "%", CFG.FONT_BOLD_SMALL, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 423 */       nData.add(new MenuElement_HoverElement_Type_Image(Game_Calendar.IMG_MANPOWER_UP, CFG.PADDING, 0));
/* 424 */       nElements.add(new MenuElement_HoverElement(nData));
/* 425 */       nData.clear();
/*     */     } 
/*     */     
/* 428 */     if (((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).GeneralAttack != 0) {
/* 429 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("GeneralsAttack") + ": ", CFG.FONT_REGULAR_SMALL));
/* 430 */       nData.add(new MenuElement_HoverElement_Type_Text("" + ((((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).GeneralAttack > 0) ? "+" : "") + ((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).GeneralAttack, CFG.FONT_BOLD_SMALL, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 431 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.attack, CFG.PADDING, 0));
/* 432 */       nElements.add(new MenuElement_HoverElement(nData));
/* 433 */       nData.clear();
/*     */     } 
/*     */     
/* 436 */     if (((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).GeneralDefense != 0) {
/* 437 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("GeneralsDefense") + ": ", CFG.FONT_REGULAR_SMALL));
/* 438 */       nData.add(new MenuElement_HoverElement_Type_Text("" + ((((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).GeneralDefense > 0) ? "+" : "") + ((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).GeneralDefense, CFG.FONT_BOLD_SMALL, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 439 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.defense, CFG.PADDING, 0));
/* 440 */       nElements.add(new MenuElement_HoverElement(nData));
/* 441 */       nData.clear();
/*     */     } 
/*     */     
/* 444 */     if (((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).UnitsAttack != 0) {
/* 445 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("UnitsAttack") + ": ", CFG.FONT_REGULAR_SMALL));
/* 446 */       nData.add(new MenuElement_HoverElement_Type_Text("" + ((((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).UnitsAttack > 0) ? "+" : "") + ((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).UnitsAttack, CFG.FONT_BOLD_SMALL, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 447 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.attack, CFG.PADDING, 0));
/* 448 */       nElements.add(new MenuElement_HoverElement(nData));
/* 449 */       nData.clear();
/*     */     } 
/*     */     
/* 452 */     if (((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).UnitsDefense != 0) {
/* 453 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("UnitsDefense") + ": ", CFG.FONT_REGULAR_SMALL));
/* 454 */       nData.add(new MenuElement_HoverElement_Type_Text("" + ((((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).UnitsDefense > 0) ? "+" : "") + ((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).UnitsDefense, CFG.FONT_BOLD_SMALL, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 455 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.defense, CFG.PADDING, 0));
/* 456 */       nElements.add(new MenuElement_HoverElement(nData));
/* 457 */       nData.clear();
/*     */     } 
/*     */     
/* 460 */     if (((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).MaxMorale != 0.0F) {
/* 461 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("MaxMorale") + ": ", CFG.FONT_REGULAR_SMALL));
/* 462 */       nData.add(new MenuElement_HoverElement_Type_Text("" + ((((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).MaxMorale > 0.0F) ? "+" : "") + CFG.getPrecision2(((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).MaxMorale * 100.0F, 100) + "%", CFG.FONT_BOLD_SMALL, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 463 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.morale, CFG.PADDING, 0));
/* 464 */       nElements.add(new MenuElement_HoverElement(nData));
/* 465 */       nData.clear();
/*     */     } 
/*     */     
/* 468 */     if (((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).ArmyMovementSpeed != 0.0F) {
/* 469 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("ArmyMovementSpeed") + ": ", CFG.FONT_REGULAR_SMALL));
/* 470 */       nData.add(new MenuElement_HoverElement_Type_Text("" + ((((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).ArmyMovementSpeed > 0.0F) ? "+" : "") + CFG.getPrecision2(((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).ArmyMovementSpeed, 100) + "%", CFG.FONT_BOLD_SMALL, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 471 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.movementSpeed, CFG.PADDING, 0));
/* 472 */       nElements.add(new MenuElement_HoverElement(nData));
/* 473 */       nData.clear();
/*     */     } 
/*     */     
/* 476 */     if (((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).SiegeEffectiveness != 0.0F) {
/* 477 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("SiegeEffectiveness") + ": ", CFG.FONT_REGULAR_SMALL));
/* 478 */       nData.add(new MenuElement_HoverElement_Type_Text("" + ((((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).SiegeEffectiveness > 0.0F) ? "+" : "") + CFG.getPrecision2(((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).SiegeEffectiveness * 100.0F, 100) + "%", CFG.FONT_BOLD_SMALL, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 479 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.siege, CFG.PADDING, 0));
/* 480 */       nElements.add(new MenuElement_HoverElement(nData));
/* 481 */       nData.clear();
/*     */     } 
/*     */     
/* 484 */     if (((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).ImproveRelationsModifier != 0.0F) {
/* 485 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("ImproveRelationsModifier") + ": ", CFG.FONT_REGULAR_SMALL));
/* 486 */       nData.add(new MenuElement_HoverElement_Type_Text("" + ((((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).ImproveRelationsModifier > 0.0F) ? "+" : "") + CFG.getPrecision2(((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).ImproveRelationsModifier, 100) + "%", CFG.FONT_BOLD_SMALL, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 487 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.relations, CFG.PADDING, 0));
/* 488 */       nElements.add(new MenuElement_HoverElement(nData));
/* 489 */       nData.clear();
/*     */     } 
/*     */     
/* 492 */     if (((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).IncomeFromVassals != 0.0F) {
/* 493 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("IncomeFromVassals") + ": ", CFG.FONT_REGULAR_SMALL));
/* 494 */       nData.add(new MenuElement_HoverElement_Type_Text("" + ((((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).IncomeFromVassals > 0.0F) ? "+" : "") + CFG.getPrecision2(((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).IncomeFromVassals * 100.0F, 100) + "%", CFG.FONT_BOLD_SMALL, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 495 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.vassal, CFG.PADDING, 0));
/* 496 */       nElements.add(new MenuElement_HoverElement(nData));
/* 497 */       nData.clear();
/*     */     } 
/*     */     
/* 500 */     if (((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).MaxNumberOfLoans != 0) {
/* 501 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("MaximumNumberOfLoans") + ": ", CFG.FONT_REGULAR_SMALL));
/* 502 */       nData.add(new MenuElement_HoverElement_Type_Text("" + ((((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).MaxNumberOfLoans > 0) ? "+" : "") + ((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).MaxNumberOfLoans, CFG.FONT_BOLD_SMALL, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 503 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.loan, CFG.PADDING, 0));
/* 504 */       nElements.add(new MenuElement_HoverElement(nData));
/* 505 */       nData.clear();
/*     */     } 
/*     */     
/* 508 */     if (((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).LoanInterest != 0.0F) {
/* 509 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("LoanInterest") + ": ", CFG.FONT_REGULAR_SMALL));
/* 510 */       nData.add(new MenuElement_HoverElement_Type_Text("" + ((((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).LoanInterest > 0.0F) ? "-" : "") + CFG.getPrecision2(((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).LoanInterest, 100) + "%", CFG.FONT_BOLD_SMALL, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 511 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.loan, CFG.PADDING, 0));
/* 512 */       nElements.add(new MenuElement_HoverElement(nData));
/* 513 */       nData.clear();
/*     */     } 
/*     */     
/* 516 */     if (((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).DiplomacyPoints != 0.0F) {
/* 517 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("DiplomacyPoints") + ": ", CFG.FONT_REGULAR_SMALL));
/* 518 */       nData.add(new MenuElement_HoverElement_Type_Text("" + ((((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).DiplomacyPoints > 0.0F) ? "+" : "") + CFG.getPrecision2(((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).DiplomacyPoints * 100.0F, 100) + "%", CFG.FONT_BOLD_SMALL, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 519 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.diplomacy, CFG.PADDING, 0));
/* 520 */       nElements.add(new MenuElement_HoverElement(nData));
/* 521 */       nData.clear();
/*     */     } 
/*     */     
/* 524 */     if (((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).AggressiveExpansion != 0.0F) {
/* 525 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("AggressiveExpansion") + ": ", CFG.FONT_REGULAR_SMALL));
/* 526 */       nData.add(new MenuElement_HoverElement_Type_Text("" + ((((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).AggressiveExpansion > 0.0F) ? "-" : "") + CFG.getPrecision2(((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).AggressiveExpansion, 100) + "%", CFG.FONT_BOLD_SMALL, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 527 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.war, CFG.PADDING, 0));
/* 528 */       nElements.add(new MenuElement_HoverElement(nData));
/* 529 */       nData.clear();
/*     */     } 
/*     */     
/* 532 */     if (((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).RevolutionaryRisk != 0.0F) {
/* 533 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("RevolutionaryRisk") + ": ", CFG.FONT_REGULAR_SMALL));
/* 534 */       nData.add(new MenuElement_HoverElement_Type_Text("" + ((((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).RevolutionaryRisk > 0.0F) ? "-" : "") + CFG.getPrecision2(((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).RevolutionaryRisk, 100) + "%", CFG.FONT_BOLD_SMALL, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 535 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.revolutionRisk, CFG.PADDING, 0));
/* 536 */       nElements.add(new MenuElement_HoverElement(nData));
/* 537 */       nData.clear();
/*     */     } 
/*     */     
/* 540 */     if (((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).CoreCost != 0.0F) {
/* 541 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("CoreConstruction") + ": ", CFG.FONT_REGULAR_SMALL));
/* 542 */       nData.add(new MenuElement_HoverElement_Type_Text("" + ((((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).CoreCost > 0.0F) ? "+" : "") + CFG.getPrecision2(((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).CoreCost, 100) + "%", CFG.FONT_BOLD_SMALL, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 543 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.core, CFG.PADDING, 0));
/* 544 */       nElements.add(new MenuElement_HoverElement(nData));
/* 545 */       nData.clear();
/*     */     } 
/*     */     
/* 548 */     if (((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).AllCharactersLifeExpectancy != 0) {
/* 549 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("AllCharactersLifeExpectancy") + ": ", CFG.FONT_REGULAR_SMALL));
/* 550 */       nData.add(new MenuElement_HoverElement_Type_Text("" + ((((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).AllCharactersLifeExpectancy > 0) ? "+" : "") + Game.lang.get("YearsX", ((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).AllCharactersLifeExpectancy), CFG.FONT_BOLD_SMALL, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 551 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.council, CFG.PADDING, 0));
/* 552 */       nElements.add(new MenuElement_HoverElement(nData));
/* 553 */       nData.clear();
/*     */     } 
/*     */     
/* 556 */     if (((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).DefenseBonus != 0) {
/* 557 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Defense") + ": ", CFG.FONT_REGULAR_SMALL));
/* 558 */       nData.add(new MenuElement_HoverElement_Type_Text("" + ((((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).DefenseBonus > 0) ? "+" : "") + CFG.getPrecision2(((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).DefenseBonus, 100), CFG.FONT_BOLD_SMALL, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 559 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.defense, CFG.PADDING, 0));
/* 560 */       nElements.add(new MenuElement_HoverElement(nData));
/* 561 */       nData.clear();
/*     */     } 
/*     */     
/* 564 */     if (((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).FortLevel != 0) {
/* 565 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("DefenseLevel") + ": ", CFG.FONT_REGULAR_SMALL));
/* 566 */       nData.add(new MenuElement_HoverElement_Type_Text("" + ((((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).FortLevel > 0) ? "+" : "") + CFG.getPrecision2(((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).FortLevel, 100), CFG.FONT_BOLD_SMALL, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 567 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.fort, CFG.PADDING, 0));
/* 568 */       nElements.add(new MenuElement_HoverElement(nData));
/* 569 */       nData.clear();
/*     */     } 
/*     */     
/* 572 */     if (((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).FortDefense != 0) {
/* 573 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("ProvinceDefense") + ": ", CFG.FONT_REGULAR_SMALL));
/* 574 */       nData.add(new MenuElement_HoverElement_Type_Text("" + ((((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).FortDefense > 0) ? "+" : "") + CFG.getPrecision2(((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).FortDefense, 1), CFG.FONT_BOLD_SMALL, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 575 */       nData.add(new MenuElement_HoverElement_Type_Image(Game_Calendar.IMG_FORT_DEFENSE, CFG.PADDING, 0));
/* 576 */       nElements.add(new MenuElement_HoverElement(nData));
/* 577 */       nData.clear();
/*     */     } 
/*     */     
/* 580 */     if (((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).DiseaseDeathRate != 0.0F) {
/* 581 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("DiseasesDeathRate") + ": ", CFG.FONT_REGULAR_SMALL));
/* 582 */       nData.add(new MenuElement_HoverElement_Type_Text("" + ((((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).DiseaseDeathRate > 0.0F) ? "+" : "") + CFG.getPrecision2(((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).DiseaseDeathRate * 100.0F, 100) + "%", CFG.FONT_BOLD_SMALL, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 583 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.disease, CFG.PADDING, 0));
/* 584 */       nElements.add(new MenuElement_HoverElement(nData));
/* 585 */       nData.clear();
/*     */     } 
/*     */     
/* 588 */     if (((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).MaximumAmountOfGold != 0.0F) {
/* 589 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("MaximumAmountOfGold") + ": ", CFG.FONT_REGULAR_SMALL));
/* 590 */       nData.add(new MenuElement_HoverElement_Type_Text("" + ((((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).MaximumAmountOfGold > 0.0F) ? "+" : "") + CFG.getPrecision2(((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).MaximumAmountOfGold * 100.0F, 10) + "%", CFG.FONT_BOLD_SMALL, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 591 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.gold, CFG.PADDING, 0));
/* 592 */       nElements.add(new MenuElement_HoverElement(nData));
/* 593 */       nData.clear();
/*     */     } 
/*     */ 
/*     */     
/* 597 */     if (((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).Discipline != 0.0F) {
/* 598 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Discipline") + ": ", CFG.FONT_REGULAR_SMALL));
/* 599 */       nData.add(new MenuElement_HoverElement_Type_Text("" + ((((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).Discipline > 0.0F) ? "+" : "") + CFG.getPrecision2(((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).Discipline * 100.0F, 10) + "%", CFG.FONT_BOLD_SMALL, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 600 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.discipline, CFG.PADDING, 0));
/* 601 */       nElements.add(new MenuElement_HoverElement(nData));
/* 602 */       nData.clear();
/*     */     } 
/*     */     
/* 605 */     if (((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).RegimentsLimit != 0) {
/* 606 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("RegimentsLimit") + ": ", CFG.FONT_REGULAR_SMALL));
/* 607 */       nData.add(new MenuElement_HoverElement_Type_Text("" + ((((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).RegimentsLimit > 0) ? "+" : "") + CFG.getPrecision2(((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).RegimentsLimit, 1), CFG.FONT_BOLD_SMALL, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 608 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.regimentsLimit, CFG.PADDING, 0));
/* 609 */       nElements.add(new MenuElement_HoverElement(nData));
/* 610 */       nData.clear();
/*     */     } 
/*     */     
/* 613 */     if (((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).BattleWidth != 0) {
/* 614 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("BattleWidth") + ": ", CFG.FONT_REGULAR_SMALL));
/* 615 */       nData.add(new MenuElement_HoverElement_Type_Text("" + ((((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).BattleWidth > 0) ? "+" : "") + CFG.getPrecision2(((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).BattleWidth, 1), CFG.FONT_BOLD_SMALL, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 616 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.battleWidth, CFG.PADDING, 0));
/* 617 */       nElements.add(new MenuElement_HoverElement(nData));
/* 618 */       nData.clear();
/*     */     } 
/*     */     
/* 621 */     if (((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).ManpowerRecoveryFromADisbandedArmy != 0.0F) {
/* 622 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("ManpowerRecoveryFromADisbandedArmy") + ": ", CFG.FONT_REGULAR_SMALL));
/* 623 */       nData.add(new MenuElement_HoverElement_Type_Text("" + ((((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).ManpowerRecoveryFromADisbandedArmy > 0.0F) ? "+" : "") + CFG.getPrecision2(((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).ManpowerRecoveryFromADisbandedArmy * 100.0F, 10) + "%", CFG.FONT_BOLD_SMALL, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 624 */       nData.add(new MenuElement_HoverElement_Type_Image(Game_Calendar.IMG_MANPOWER_DISBAND, CFG.PADDING, 0));
/* 625 */       nElements.add(new MenuElement_HoverElement(nData));
/* 626 */       nData.clear();
/*     */     } 
/*     */     
/* 629 */     if (((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).Legacy != 0.0F) {
/* 630 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Legacy") + ": ", CFG.FONT_REGULAR_SMALL));
/* 631 */       nData.add(new MenuElement_HoverElement_Type_Text(((((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).Legacy > 0.0F) ? "+" : "") + CFG.getPrecision2(((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).Legacy, 10), CFG.FONT_BOLD_SMALL, (((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).Legacy > 0.0F) ? Colors.COLOR_TEXT_MODIFIER_POSITIVE : ((((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).Legacy < 0.0F) ? Colors.COLOR_TEXT_MODIFIER_NEGATIVE : Colors.HOVER_RIGHT)));
/* 632 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.legacy, CFG.PADDING, 0));
/* 633 */       nElements.add(new MenuElement_HoverElement(nData));
/* 634 */       nData.clear();
/*     */     } 
/*     */ 
/*     */     
/* 638 */     nData.add(new MenuElement_HoverElement_Type_Line());
/* 639 */     nElements.add(new MenuElement_HoverElement(nData));
/* 640 */     nData.clear();
/*     */     
/* 642 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Cost") + ": ", CFG.FONT_REGULAR_SMALL));
/* 643 */     nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(WondersManager.getWonderConstructionCost(iProvinceID, wonderID), 10), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 644 */     nData.add(new MenuElement_HoverElement_Type_Image(Images.gold, CFG.PADDING, 0));
/* 645 */     nElements.add(new MenuElement_HoverElement(nData));
/* 646 */     nData.clear();
/*     */     
/* 648 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("ConstructionTime") + ": ", CFG.FONT_REGULAR_SMALL));
/* 649 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("DaysX", ((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).ConstructionTime), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 650 */     nData.add(new MenuElement_HoverElement_Type_Image(Images.buildTime, CFG.PADDING, 0));
/* 651 */     nElements.add(new MenuElement_HoverElement(nData));
/* 652 */     nData.clear();
/*     */     
/* 654 */     if (((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).MaintenanceCost != 0.0F) {
/* 655 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("MaintenanceCost") + ": ", CFG.FONT_REGULAR_SMALL));
/* 656 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("XPerMonth", "" + CFG.getPrecision2(((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).MaintenanceCost, 100)), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 657 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.gold, CFG.PADDING, 0));
/* 658 */       nElements.add(new MenuElement_HoverElement(nData));
/* 659 */       nData.clear();
/*     */     } 
/*     */     
/* 662 */     if (inProvinceInfo) {
/* 663 */       return new MenuElement_Hover(nElements)
/*     */         {
/*     */           public int getMinPosX() {
/* 666 */             return InGame_ProvinceInfo.HOVER_POSX;
/*     */           }
/*     */ 
/*     */           
/*     */           public void draw(SpriteBatch oSB, int nPosX, int nPosY) {
/* 671 */             nPosY = InGame_ProvinceInfo.HOVER_POSY + (CFG.GAME_HEIGHT - InGame_ProvinceInfo.HOVER_POSY) / 2 - this.iHeight / 2;
/* 672 */             super.draw(oSB, nPosX, nPosY);
/*     */           }
/*     */         };
/*     */     }
/*     */     
/* 677 */     return new MenuElement_Hover(nElements);
/*     */   }
/*     */   
/* 680 */   private static final Color colorLine = new Color(0.5176471F, 0.43529412F, 0.25882354F, 0.55F);
/*     */   
/*     */   public static final Color getColorLine() {
/* 683 */     return colorLine;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getCurrent() {
/* 688 */     return this.iProvinceID;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\button\ButtonWonderProvince.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */