/*     */ package aoc.kingdoms.lukasz.menu_element.button;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.map.plague.Plague;
/*     */ import aoc.kingdoms.lukasz.map.plague.PlagueManager;
/*     */ import aoc.kingdoms.lukasz.map.terrain.Terrain;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu.MenuManager;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Disease;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Flag;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Image;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Line;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Province.InGame_ProvinceInfo;
/*     */ import aoc.kingdoms.lukasz.textures.Image;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ public class ButtonTerrain
/*     */   extends Button {
/*     */   public int iProvinceID;
/*  34 */   public int lastValue = -997654;
/*     */   
/*     */   public String sName;
/*     */   
/*     */   public String sDeaths;
/*     */   
/*     */   public int iNameWidth;
/*     */   
/*     */   public int iNameHeight;
/*     */   
/*     */   public int iDeathsWidth;
/*     */   public int iDeathsHeight;
/*     */   public int boxW;
/*     */   public int boxW2;
/*     */   public int boxH;
/*     */   public int terrainID2;
/*     */   
/*     */   public final int getPlaguePadding() {
/*  52 */     return CFG.PADDING;
/*     */   }
/*     */   
/*     */   public final int getPlaguePaddingInner() {
/*  56 */     return CFG.PADDING;
/*     */   }
/*     */   
/*     */   public final int getPlaguePaddingInnerX() {
/*  60 */     return CFG.PADDING + CFG.PADDING / 2;
/*     */   }
/*     */   
/*     */   public ButtonTerrain(int iProvinceID, int iPosX, int iPosY) {
/*  64 */     this.iProvinceID = iProvinceID;
/*  65 */     this.fontID = CFG.FONT_REGULAR_SMALL;
/*  66 */     this.terrainID2 = iProvinceID % ((List)Game.terrainManager.terrainImages.get(Game.getProvince(iProvinceID).getTerrainID())).size();
/*     */     
/*  68 */     init(((Terrain)Game.terrainManager.terrains.get(Game.getProvince(iProvinceID).getTerrainID())).Name, this.fontID, this.iTextPositionX, iPosX, iPosY, ImageManager.getImage(Images.terrainFrame).getWidth(), ImageManager.getImage(Images.terrainFrame).getHeight(), true, true, false, false);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void drawButtonBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/*  73 */     ((Image)((List<Image>)Game.terrainManager.terrainImages.get(Game.getProvince(this.iProvinceID).getTerrainID())).get(this.terrainID2)).draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, ImageManager.getImage(Images.terrainFrame).getWidth(), ImageManager.getImage(Images.terrainFrame).getHeight());
/*     */     
/*  75 */     if (InGame_ProvinceInfo.provinceIMG != null) {
/*  76 */       InGame_ProvinceInfo.provinceIMG.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, ImageManager.getImage(Images.terrainFrame).getWidth(), ImageManager.getImage(Images.terrainFrame).getHeight());
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     try {
/*  83 */       if ((Game.getProvince(this.iProvinceID)).provincePlague != null) {
/*  84 */         if (this.lastValue != (Game.getProvince(this.iProvinceID)).provincePlague.deaths) {
/*  85 */           this.sName = ((Plague)PlagueManager.activePlagues.get((Game.getProvince(this.iProvinceID)).provincePlague.id)).sName;
/*  86 */           this.sDeaths = Game.lang.get("Deaths") + ": " + CFG.getNumberWithSpaces("" + (Game.getProvince(this.iProvinceID)).provincePlague.deaths);
/*     */           
/*  88 */           Renderer.glyphLayout.setText(Renderer.fontMain.get(this.fontID), this.sName);
/*     */           
/*  90 */           this.iNameWidth = (int)Renderer.glyphLayout.width;
/*  91 */           this.iNameHeight = (int)Renderer.glyphLayout.height;
/*     */           
/*  93 */           Renderer.glyphLayout.setText(Renderer.fontMain.get(this.fontID), this.sDeaths);
/*     */           
/*  95 */           this.iDeathsWidth = (int)Renderer.glyphLayout.width;
/*  96 */           this.iDeathsHeight = (int)Renderer.glyphLayout.height;
/*     */           
/*  98 */           this.boxW = ((Image)PlagueManager.plagueImagesBig.get(((Plague)PlagueManager.activePlagues.get((Game.getProvince(this.iProvinceID)).provincePlague.id)).iImageID)).getWidth() + getPlaguePaddingInnerX() * 4 + Math.max(this.iNameWidth, this.iDeathsWidth);
/*  99 */           this.boxW2 = ((Image)PlagueManager.plagueImagesBig.get(((Plague)PlagueManager.activePlagues.get((Game.getProvince(this.iProvinceID)).provincePlague.id)).iImageID)).getWidth() + getPlaguePaddingInnerX() * 2;
/* 100 */           this.boxH = getPlaguePaddingInner() * 2 + Math.max(((Image)PlagueManager.plagueImagesBig.get(((Plague)PlagueManager.activePlagues.get((Game.getProvince(this.iProvinceID)).provincePlague.id)).iImageID)).getHeight(), this.iDeathsHeight + this.iNameHeight + getPlaguePaddingInner());
/*     */         } 
/*     */ 
/*     */         
/* 104 */         oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, 0.5F));
/* 105 */         Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + getPlaguePadding() + iTranslateX, getPosY() + getPlaguePadding() + iTranslateY, this.boxW, this.boxH, 1.0F);
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 110 */         oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, 0.3F));
/* 111 */         Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + getPlaguePadding() + iTranslateX, getPosY() + getPlaguePadding() + iTranslateY, this.boxW2, this.boxH, 1.0F);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 119 */         oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, 0.25F));
/* 120 */         Images.gradientXY.draw(oSB, getPosX() + getPlaguePadding() + iTranslateX, getPosY() + this.boxH / 2 + getPlaguePadding() + iTranslateY, this.boxW, CFG.PADDING * 2);
/* 121 */         Images.gradientXY.draw(oSB, getPosX() + getPlaguePadding() + iTranslateX, getPosY() + getPlaguePadding() + iTranslateY, this.boxW, CFG.PADDING * 2, false, true);
/*     */         
/* 123 */         oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.45F));
/* 124 */         Images.gradientFull.draw(oSB, getPosX() + getPlaguePadding() + iTranslateX, getPosY() + getPlaguePadding() + iTranslateY, this.boxW, 1);
/* 125 */         Images.gradientFull.draw(oSB, getPosX() + getPlaguePadding() + iTranslateX, getPosY() + this.boxH - 1 + getPlaguePadding() + iTranslateY, this.boxW, 1);
/* 126 */         oSB.setColor(Color.WHITE);
/*     */ 
/*     */         
/* 129 */         ((Image)PlagueManager.plagueImagesBig.get(((Plague)PlagueManager.activePlagues.get((Game.getProvince(this.iProvinceID)).provincePlague.id)).iImageID)).draw(oSB, 
/* 130 */             getPosX() + getPlaguePadding() + getPlaguePaddingInnerX() + iTranslateX, 
/* 131 */             getPosY() + getPlaguePadding() + this.boxH / 2 - ((Image)PlagueManager.plagueImagesBig.get(((Plague)PlagueManager.activePlagues.get((Game.getProvince(this.iProvinceID)).provincePlague.id)).iImageID)).getHeight() / 2 + iTranslateY);
/*     */ 
/*     */ 
/*     */         
/* 135 */         Renderer.drawText(oSB, this.fontID, this.sName, 
/* 136 */             getPosX() + getPlaguePadding() + getPlaguePaddingInnerX() * 3 + iTranslateX + ((Image)PlagueManager.plagueImagesBig.get(((Plague)PlagueManager.activePlagues.get((Game.getProvince(this.iProvinceID)).provincePlague.id)).iImageID)).getWidth() + iTranslateX, 
/* 137 */             getPosY() + getPlaguePadding() + this.boxH / 2 - (this.iNameHeight + this.iDeathsHeight + getPlaguePaddingInnerX()) / 2 + iTranslateY, Colors.HOVER_IMPORTANT);
/*     */         
/* 139 */         Renderer.drawText(oSB, this.fontID, this.sDeaths, 
/* 140 */             getPosX() + getPlaguePadding() + getPlaguePaddingInnerX() * 3 + iTranslateX + ((Image)PlagueManager.plagueImagesBig.get(((Plague)PlagueManager.activePlagues.get((Game.getProvince(this.iProvinceID)).provincePlague.id)).iImageID)).getWidth() + iTranslateX, 
/* 141 */             getPosY() + getPlaguePadding() + this.boxH / 2 - (this.iNameHeight + this.iDeathsHeight + getPlaguePaddingInnerX()) / 2 + this.iNameHeight + getPlaguePaddingInnerX() + iTranslateY, Colors.HOVER_IMPORTANT);
/*     */       } else {
/*     */         
/* 144 */         this.lastValue = -997654;
/*     */       }
/*     */     
/*     */     }
/* 148 */     catch (Exception ex) {
/* 149 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */     
/* 152 */     oSB.setColor(new Color(Colors.HOVER_GOLD.r, Colors.HOVER_GOLD.g, Colors.HOVER_GOLD.b, 0.5F));
/* 153 */     MenuManager.sparksAnimation.draw2(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight());
/* 154 */     oSB.setColor(Color.WHITE);
/*     */     
/* 156 */     ImageManager.getImage(Images.terrainFrame).draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY);
/*     */     
/* 158 */     if (isActive) {
/* 159 */       Renderer.drawBoxLineFrame(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, ImageManager.getImage(Images.terrainFrame).getWidth(), ImageManager.getImage(Images.terrainFrame).getHeight(), Colors.COLOR_BOX_ACTIVE);
/* 160 */     } else if (getIsHovered()) {
/* 161 */       Renderer.drawBoxLineFrame(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, ImageManager.getImage(Images.terrainFrame).getWidth(), ImageManager.getImage(Images.terrainFrame).getHeight(), Colors.COLOR_BOX_HOVER);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   protected void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 167 */     oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, 0.5F));
/* 168 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + getWidth() - getTextWidth() - CFG.PADDING * 3 + iTranslateX, getPosY() + getHeight() - CFG.PADDING * 3 - getTextHeight() + iTranslateY, getTextWidth() + CFG.PADDING * 2, getTextHeight() + CFG.PADDING * 2, 1.0F);
/* 169 */     oSB.setColor(Color.WHITE);
/*     */     
/* 171 */     Renderer.drawText(oSB, this.fontID, getText(), getPosX() + getWidth() - CFG.PADDING * 2 - getTextWidth() + iTranslateX, getPosY() + getHeight() - getTextHeight() - CFG.PADDING * 2 + iTranslateY, Colors.HOVER_IMPORTANT);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void buildElementHover() {
/* 177 */     List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 178 */     List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */     
/* 180 */     nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Terrain") + ": ", CFG.FONT_BOLD));
/* 181 */     nData.add(new MenuElement_HoverElement_Type_TextTitle(((Terrain)Game.terrainManager.terrains.get(Game.getProvince(this.iProvinceID).getTerrainID())).Name, CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 182 */     nElements.add(new MenuElement_HoverElement(nData));
/* 183 */     nData.clear();
/*     */     
/* 185 */     nData.add(new MenuElement_HoverElement_Type_Line());
/* 186 */     nElements.add(new MenuElement_HoverElement(nData));
/* 187 */     nData.clear();
/*     */     
/* 189 */     int nTerrainID = Game.getProvince(this.iProvinceID).getTerrainID();
/*     */     
/* 191 */     if (((Terrain)Game.terrainManager.terrains.get(nTerrainID)).Defense != 0) {
/* 192 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("DefenseBonus") + ": ", CFG.FONT_REGULAR_SMALL));
/* 193 */       nData.add(new MenuElement_HoverElement_Type_Text("" + ((((Terrain)Game.terrainManager.terrains.get(nTerrainID)).Defense > 0) ? "+" : "") + ((Terrain)Game.terrainManager.terrains.get(nTerrainID)).Defense, (((Terrain)Game.terrainManager.terrains.get(nTerrainID)).Defense == 0) ? Colors.COLOR_TEXT_MODIFIER_NEUTRAL : ((((Terrain)Game.terrainManager.terrains.get(nTerrainID)).Defense > 0) ? Colors.COLOR_TEXT_MODIFIER_POSITIVE : Colors.COLOR_TEXT_MODIFIER_NEGATIVE)));
/* 194 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.defense, CFG.PADDING, 0));
/* 195 */       nElements.add(new MenuElement_HoverElement(nData));
/* 196 */       nData.clear();
/*     */     } 
/*     */     
/* 199 */     if (((Terrain)Game.terrainManager.terrains.get(nTerrainID)).MovementSpeed != 1.0D) {
/* 200 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("MovementSpeed") + ": ", CFG.FONT_REGULAR_SMALL));
/* 201 */       nData.add(new MenuElement_HoverElement_Type_Text("" + ((((Terrain)Game.terrainManager.terrains.get(nTerrainID)).MovementSpeed > 1.0D) ? "+" : "") + (int)((((Terrain)Game.terrainManager.terrains.get(nTerrainID)).MovementSpeed - 1.0F) * 100.0F) + "%", (((Terrain)Game.terrainManager.terrains.get(nTerrainID)).MovementSpeed == 1.0D) ? Colors.COLOR_TEXT_MODIFIER_NEUTRAL : ((((Terrain)Game.terrainManager.terrains.get(nTerrainID)).MovementSpeed > 1.0D) ? Colors.COLOR_TEXT_MODIFIER_POSITIVE : Colors.COLOR_TEXT_MODIFIER_NEGATIVE)));
/* 202 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.movementSpeed, CFG.PADDING, 0));
/* 203 */       nElements.add(new MenuElement_HoverElement(nData));
/* 204 */       nData.clear();
/*     */     } 
/*     */     
/* 207 */     if (((Terrain)Game.terrainManager.terrains.get(nTerrainID)).PopulationGrowth != 0) {
/* 208 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("PopulationGrowthModifier") + ": ", CFG.FONT_REGULAR_SMALL));
/* 209 */       nData.add(new MenuElement_HoverElement_Type_Text("" + ((((Terrain)Game.terrainManager.terrains.get(nTerrainID)).PopulationGrowth > 0) ? "+" : "") + ((Terrain)Game.terrainManager.terrains.get(nTerrainID)).PopulationGrowth + "%", (((Terrain)Game.terrainManager.terrains.get(nTerrainID)).PopulationGrowth == 0) ? Colors.COLOR_TEXT_MODIFIER_NEUTRAL : ((((Terrain)Game.terrainManager.terrains.get(nTerrainID)).PopulationGrowth > 0) ? Colors.COLOR_TEXT_MODIFIER_POSITIVE : Colors.COLOR_TEXT_MODIFIER_NEGATIVE)));
/* 210 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.populationGrowth, CFG.PADDING, 0));
/* 211 */       nElements.add(new MenuElement_HoverElement(nData));
/* 212 */       nData.clear();
/*     */     } 
/*     */     
/* 215 */     if (((Terrain)Game.terrainManager.terrains.get(nTerrainID)).IncreaseGrowthRateCost != 1.0F) {
/* 216 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("IncreaseGrowthRateCost") + ": ", CFG.FONT_REGULAR_SMALL));
/* 217 */       nData.add(new MenuElement_HoverElement_Type_Text("" + (int)(((Terrain)Game.terrainManager.terrains.get(nTerrainID)).IncreaseGrowthRateCost * 100.0F) + "%", (((Terrain)Game.terrainManager.terrains.get(nTerrainID)).IncreaseGrowthRateCost == 1.0F) ? Colors.COLOR_TEXT_MODIFIER_NEUTRAL : ((((Terrain)Game.terrainManager.terrains.get(nTerrainID)).IncreaseGrowthRateCost < 1.0F) ? Colors.COLOR_TEXT_MODIFIER_POSITIVE : Colors.COLOR_TEXT_MODIFIER_NEGATIVE)));
/* 218 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.populationGrowth, CFG.PADDING, 0));
/* 219 */       nElements.add(new MenuElement_HoverElement(nData));
/* 220 */       nData.clear();
/*     */     } 
/*     */     
/* 223 */     if (((Terrain)Game.terrainManager.terrains.get(nTerrainID)).BuildCost != 1.0D) {
/* 224 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("BuildCostModifier") + ": ", CFG.FONT_REGULAR_SMALL));
/* 225 */       nData.add(new MenuElement_HoverElement_Type_Text(((((Terrain)Game.terrainManager.terrains.get(nTerrainID)).BuildCost > 0.0F) ? "+" : "") + (int)((((Terrain)Game.terrainManager.terrains.get(nTerrainID)).BuildCost - 1.0F) * 100.0F) + "%", (((Terrain)Game.terrainManager.terrains.get(nTerrainID)).BuildCost == 0.0F) ? Colors.COLOR_TEXT_MODIFIER_NEUTRAL : ((((Terrain)Game.terrainManager.terrains.get(nTerrainID)).BuildCost < 0.0F) ? Colors.COLOR_TEXT_MODIFIER_POSITIVE : Colors.COLOR_TEXT_MODIFIER_NEGATIVE)));
/* 226 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.build, CFG.PADDING, 0));
/* 227 */       nElements.add(new MenuElement_HoverElement(nData));
/* 228 */       nData.clear();
/*     */     } 
/*     */     
/*     */     try {
/* 232 */       if ((Game.getProvince(this.iProvinceID)).provincePlague != null) {
/* 233 */         nData.add(new MenuElement_HoverElement_Type_Line());
/* 234 */         nElements.add(new MenuElement_HoverElement(nData));
/* 235 */         nData.clear();
/*     */         
/* 237 */         nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Plague") + ": ", CFG.FONT_BOLD));
/* 238 */         nData.add(new MenuElement_HoverElement_Type_Text("" + ((Plague)PlagueManager.activePlagues.get((Game.getProvince(this.iProvinceID)).provincePlague.id)).sName, CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 239 */         nData.add(new MenuElement_HoverElement_Type_Disease(((Plague)PlagueManager.activePlagues.get((Game.getProvince(this.iProvinceID)).provincePlague.id)).iImageID, CFG.PADDING, 0));
/* 240 */         nElements.add(new MenuElement_HoverElement(nData));
/* 241 */         nData.clear();
/*     */         
/* 243 */         nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Deaths") + ": ", CFG.FONT_REGULAR_SMALL));
/* 244 */         nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getNumberWithSpaces("" + (Game.getProvince(this.iProvinceID)).provincePlague.deaths), CFG.FONT_BOLD_SMALL, ((Game.getProvince(this.iProvinceID)).provincePlague.deaths > 0) ? Colors.COLOR_TEXT_MODIFIER_NEGATIVE : Colors.COLOR_TEXT_MODIFIER_NEUTRAL));
/* 245 */         nData.add(new MenuElement_HoverElement_Type_Image(Images.skull, CFG.PADDING, 0));
/* 246 */         nElements.add(new MenuElement_HoverElement(nData));
/* 247 */         nData.clear();
/*     */         
/* 249 */         nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Day") + ": ", CFG.FONT_REGULAR_SMALL));
/* 250 */         nData.add(new MenuElement_HoverElement_Type_Text("" + (Game_Calendar.TURN_ID - (Game.getProvince(this.iProvinceID)).provincePlague.sinceTurnID + 1), CFG.FONT_BOLD_SMALL, Colors.HOVER_RIGHT));
/* 251 */         nData.add(new MenuElement_HoverElement_Type_Image(Images.time, CFG.PADDING, 0));
/* 252 */         nElements.add(new MenuElement_HoverElement(nData));
/* 253 */         nData.clear();
/*     */       }
/*     */     
/*     */     }
/* 257 */     catch (Exception ex) {
/* 258 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */     
/* 261 */     nData.add(new MenuElement_HoverElement_Type_Line());
/* 262 */     nElements.add(new MenuElement_HoverElement(nData));
/* 263 */     nData.clear();
/*     */     
/* 265 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("TotalNumberOfAllDiseasesInProvince") + ": ", CFG.FONT_REGULAR_SMALL));
/* 266 */     nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getNumberWithSpaces("" + (Game.getProvinceData10(this.iProvinceID)).n), CFG.FONT_BOLD_SMALL, Colors.HOVER_RIGHT));
/* 267 */     nData.add(new MenuElement_HoverElement_Type_Image(Images.disease, CFG.PADDING, 0));
/* 268 */     nElements.add(new MenuElement_HoverElement(nData));
/* 269 */     nData.clear();
/*     */     
/* 271 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("TotalDeathsDueToDiseasesDuringTheGame") + ": ", CFG.FONT_REGULAR_SMALL));
/* 272 */     nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getNumberWithSpaces("" + (Game.getProvinceData10(this.iProvinceID)).d), CFG.FONT_BOLD_SMALL, ((Game.getProvinceData10(this.iProvinceID)).d > 0) ? Colors.COLOR_TEXT_MODIFIER_NEGATIVE : Colors.COLOR_TEXT_MODIFIER_NEUTRAL));
/* 273 */     nData.add(new MenuElement_HoverElement_Type_Image(Images.skull, CFG.PADDING, 0));
/* 274 */     nElements.add(new MenuElement_HoverElement(nData));
/* 275 */     nData.clear();
/*     */     
/* 277 */     nData.add(new MenuElement_HoverElement_Type_Line());
/* 278 */     nElements.add(new MenuElement_HoverElement(nData));
/* 279 */     nData.clear();
/*     */     
/* 281 */     if (Game.getCiv(Game.player.iCivID).getCapitalProvinceID() >= 0) {
/* 282 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("DistanceFromCapital") + ": ", CFG.FONT_REGULAR_SMALL));
/* 283 */       nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(Game.getDistanceFromAToB_Km(Game.getCiv(Game.player.iCivID).getCapitalProvinceID(), this.iProvinceID), 10) + " km", CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 284 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.capital, CFG.PADDING, 0));
/* 285 */       nData.add(new MenuElement_HoverElement_Type_Flag(Game.player.iCivID, CFG.PADDING, 0));
/* 286 */       nElements.add(new MenuElement_HoverElement(nData));
/* 287 */       nData.clear();
/*     */     } 
/*     */     
/* 290 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Infrastructure") + ": ", CFG.FONT_BOLD_SMALL));
/* 291 */     nData.add(new MenuElement_HoverElement_Type_Text("" + Game.getProvince(this.iProvinceID).getInfrastructure() + " / " + (Game.getProvince(this.iProvinceID)).iInfrastructureMax, CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 292 */     nData.add(new MenuElement_HoverElement_Type_Image(Images.infrastructure, CFG.PADDING, 0));
/* 293 */     nElements.add(new MenuElement_HoverElement(nData));
/* 294 */     nData.clear();
/*     */     
/* 296 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("DiseasesDeathRate") + ": ", CFG.FONT_REGULAR_SMALL));
/* 297 */     nData.add(new MenuElement_HoverElement_Type_Text(((Game.getProvince(this.iProvinceID).getInfrastructure() > 0) ? "+" : "") + CFG.getPrecision2(GameValues.infrastructure.INFRASTRUCTURE_DISEASE_DEATH_RATE_PER_LVL * 100.0F * Game.getProvince(this.iProvinceID).getInfrastructure(), 100) + "%", CFG.FONT_BOLD_SMALL, (Game.getProvince(this.iProvinceID).getInfrastructure() > 0) ? Colors.COLOR_TEXT_MODIFIER_POSITIVE : Colors.COLOR_TEXT_MODIFIER_NEUTRAL));
/* 298 */     nData.add(new MenuElement_HoverElement_Type_Image(Images.disease, CFG.PADDING, CFG.PADDING));
/* 299 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("PerLevel") + ": " + CFG.getPrecision2(GameValues.infrastructure.INFRASTRUCTURE_DISEASE_DEATH_RATE_PER_LVL * 100.0F, 100) + "%", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/* 300 */     nElements.add(new MenuElement_HoverElement(nData));
/* 301 */     nData.clear();
/*     */     
/* 303 */     this.menuElementHover = new MenuElement_Hover(nElements)
/*     */       {
/*     */         public int getMinPosX() {
/* 306 */           return InGame_ProvinceInfo.HOVER_POSX;
/*     */         }
/*     */ 
/*     */         
/*     */         public void draw(SpriteBatch oSB, int nPosX, int nPosY) {
/* 311 */           nPosY = InGame_ProvinceInfo.HOVER_POSY + (CFG.GAME_HEIGHT - InGame_ProvinceInfo.HOVER_POSY) / 2 - this.iHeight / 2;
/* 312 */           super.draw(oSB, nPosX, nPosY);
/*     */         }
/*     */       };
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\button\ButtonTerrain.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */