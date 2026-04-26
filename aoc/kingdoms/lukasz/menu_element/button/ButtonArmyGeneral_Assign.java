/*     */ package aoc.kingdoms.lukasz.menu_element.button;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.FileManager;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.General.M_GeneralAssign_2;
/*     */ import aoc.kingdoms.lukasz.map.GeneralManager;
/*     */ import aoc.kingdoms.lukasz.map.army.ArmyGeneral;
/*     */ import aoc.kingdoms.lukasz.map.province.ProvinceDraw;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Button_TextBonus;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Empty;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_FlagCiv_Title;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Image;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text_Desc;
/*     */ import aoc.kingdoms.lukasz.menusInGame.InGame_Armies;
/*     */ import aoc.kingdoms.lukasz.menusInGame.InGame_Generals;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Province.InGame_ProvinceArmy;
/*     */ import aoc.kingdoms.lukasz.textures.Image;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.Texture;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ButtonArmyGeneral_Assign
/*     */   extends Button
/*     */ {
/*     */   public int iCivID;
/*     */   public int imageID;
/*     */   public String sAttack;
/*     */   public int iAttackWidth;
/*     */   public String sDefense;
/*     */   public int iDefenseWidth;
/*  52 */   public static float iconScale = 1.0F;
/*     */   
/*     */   public static int attackIconWidth;
/*     */   
/*     */   public static int attackIconHeight;
/*     */   
/*     */   public static int defenseIconWidth;
/*  59 */   public int statH = 0; public static int defenseIconHeight;
/*     */   public int iDay;
/*     */   public int iMonth;
/*     */   public int iYear;
/*     */   public boolean recruitMode;
/*     */   public Image generalImage;
/*     */   public String generalKey;
/*     */   public float combatExperience;
/*     */   
/*     */   public ButtonArmyGeneral_Assign(int iPosX, int iPosY, int iWidth, String sName, int iCivID, int iAttack, int iDefense, int imageID, int iDay, int iMonth, int iYear, boolean recruitMode, String generalKey, String sIMG, int combatExperience) {
/*  69 */     init(sName, CFG.FONT_REGULAR_SMALL, this.iTextPositionX, iPosX, iPosY, Math.max(ImageManager.getImage(Images.generalFrame).getWidth(), iWidth), getButtonHeight(), true, true, false, false);
/*     */     
/*  71 */     this.iCivID = iCivID;
/*     */     
/*  73 */     this.iDay = iDay;
/*  74 */     this.iMonth = iMonth;
/*  75 */     this.iYear = iYear;
/*     */     
/*  77 */     this.imageID = imageID;
/*     */     
/*  79 */     this.sAttack = "" + iAttack;
/*  80 */     this.sDefense = "" + iDefense;
/*     */     
/*  82 */     this.combatExperience = Math.min(1.0F, Math.max(0.0F, combatExperience / GameValues.generals.COMBAT_EXPERIENCE_MAX));
/*     */     
/*  84 */     this.recruitMode = recruitMode;
/*     */     
/*  86 */     this.generalKey = generalKey;
/*     */     
/*  88 */     this.statH = (ImageManager.getImage(Images.generalFrame).getHeight() - CFG.PADDING * 3) / 2;
/*     */     
/*  90 */     Renderer.glyphLayout.setText(Renderer.fontMain.get(CFG.FONT_REGULAR), this.sAttack);
/*  91 */     this.iAttackWidth = (int)Renderer.glyphLayout.width;
/*     */     
/*  93 */     Renderer.glyphLayout.setText(Renderer.fontMain.get(CFG.FONT_REGULAR), this.sDefense);
/*  94 */     this.iDefenseWidth = (int)Renderer.glyphLayout.width;
/*     */     
/*  96 */     this; iconScale = getImageScale(Images.attack);
/*     */     
/*  98 */     attackIconWidth = (int)(ImageManager.getImage(Images.attack).getWidth() * iconScale);
/*  99 */     attackIconHeight = (int)(ImageManager.getImage(Images.attack).getHeight() * iconScale);
/* 100 */     defenseIconWidth = (int)(ImageManager.getImage(Images.defense).getWidth() * iconScale);
/* 101 */     defenseIconHeight = (int)(ImageManager.getImage(Images.defense).getHeight() * iconScale);
/*     */     
/* 103 */     int tWMax = 0;
/* 104 */     while (this.iTextWidth > getWidth() && getText().length() > 5 && ++tWMax < 100) {
/* 105 */       setText(getText().substring(0, Math.max(1, getText().length() - 3)) + "..");
/*     */     }
/*     */     
/*     */     try {
/* 109 */       if (sIMG != null) {
/* 110 */         if (FileManager.loadFile("game/characters/" + CFG.getRescouresPath_Short() + sIMG + ".png").exists()) {
/* 111 */           this.generalImage = new Image(ImageManager.loadTexture_RGB888("game/characters/" + CFG.getRescouresPath_Short() + sIMG + ".png"), Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge);
/*     */         }
/* 113 */         else if (FileManager.loadFile("game/characters/" + CFG.getRescouresPath_Short_H() + sIMG + ".png").exists()) {
/* 114 */           this.generalImage = new Image(ImageManager.loadTexture_RGB888("game/characters/" + CFG.getRescouresPath_Short_H() + sIMG + ".png"), Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge);
/*     */         } 
/*     */       }
/*     */       
/* 118 */       if (this.generalImage == null) {
/* 119 */         if (FileManager.loadFile("game/generals/" + GeneralManager.getGeneralsImgPath(iCivID) + CFG.getRescouresPath_Short() + (Game.getCiv(iCivID)).iGroupID + "/" + imageID + ".png").exists()) {
/* 120 */           this.generalImage = new Image(ImageManager.loadTexture_RGB888("game/generals/" + GeneralManager.getGeneralsImgPath(iCivID) + CFG.getRescouresPath_Short() + (Game.getCiv(iCivID)).iGroupID + "/" + imageID + ".png"), Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge);
/*     */         } else {
/* 122 */           this.generalImage = new Image(ImageManager.loadTexture_RGB888("game/generals/" + GeneralManager.getGeneralsImgPath(iCivID) + CFG.getRescouresPath_Short() + (Game.getCiv(iCivID)).iGroupID + "/0.png"), Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge);
/*     */         } 
/*     */       }
/* 125 */     } catch (Exception ex) {
/* 126 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   protected void drawButtonBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 132 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_BG_BLUE.r, Colors.COLOR_GRADIENT_BG_BLUE.g, Colors.COLOR_GRADIENT_BG_BLUE.b, 0.65F));
/* 133 */     Images.pix.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), ImageManager.getImage(Images.generalFrame).getHeight());
/*     */     
/* 135 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 0.5F));
/* 136 */     ImageManager.getImage(Images.gradientHorizontal).draw(oSB, getPosX() + getInnerPosX() + iTranslateX, getPosY() + iTranslateY, getInnerWidth(), ImageManager.getImage(Images.generalFrame).getHeight());
/* 137 */     ImageManager.getImage(Images.gradientXYVertical).draw(oSB, getPosX() + getInnerPosX() + iTranslateX, getPosY() + iTranslateY, getInnerWidth(), ImageManager.getImage(Images.generalFrame).getHeight());
/*     */     
/* 139 */     oSB.setColor(new Color(Colors.BUTTON_BUILDING_COLORS_STATS.r, Colors.BUTTON_BUILDING_COLORS_STATS.g, Colors.BUTTON_BUILDING_COLORS_STATS.b, 0.65F));
/* 140 */     ImageManager.getImage(Images.gradientHorizontal).draw(oSB, getPosX() + getInnerPosX() + iTranslateX, getPosY() + iTranslateY, getInnerWidth(), 1);
/* 141 */     ImageManager.getImage(Images.gradientHorizontal).draw(oSB, getPosX() + getInnerPosX() + iTranslateX, getPosY() + ImageManager.getImage(Images.generalFrame).getHeight() - 1 + iTranslateY, getInnerWidth(), 1);
/*     */ 
/*     */     
/* 144 */     oSB.setColor(Color.WHITE);
/*     */     
/* 146 */     if (getIsHovered() || isActive) {
/* 147 */       Renderer.drawBoxCornerEmpty(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), ImageManager.getImage(Images.generalFrame).getHeight());
/*     */     }
/*     */     
/*     */     try {
/* 151 */       this.generalImage.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, ImageManager.getImage(Images.generalFrame).getWidth(), ImageManager.getImage(Images.generalFrame).getHeight());
/* 152 */     } catch (Exception exception) {}
/*     */ 
/*     */ 
/*     */     
/* 156 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.25F));
/* 157 */     Images.pix.draw(oSB, getPosX() + iTranslateX, getPosY() + ImageManager.getImage(Images.generalFrame).getHeight() - CFG.PADDING + iTranslateY, ImageManager.getImage(Images.generalFrame).getWidth(), CFG.PADDING);
/*     */     
/* 159 */     if (getIsHovered() || isActive) {
/* 160 */       oSB.setColor(ProvinceDraw.progressBar);
/*     */     } else {
/* 162 */       oSB.setColor(Colors.COLOR_BOX_GOLD);
/*     */     } 
/* 164 */     Images.pix.draw(oSB, getPosX() + iTranslateX, getPosY() + ImageManager.getImage(Images.generalFrame).getHeight() - CFG.PADDING + iTranslateY, (int)(ImageManager.getImage(Images.generalFrame).getWidth() * this.combatExperience), CFG.PADDING);
/*     */     
/* 166 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.75F));
/* 167 */     Images.pix.draw(oSB, getPosX() + iTranslateX, getPosY() + ImageManager.getImage(Images.generalFrame).getHeight() - CFG.PADDING + iTranslateY, ImageManager.getImage(Images.generalFrame).getWidth(), 1);
/*     */     
/* 169 */     oSB.setColor(Color.WHITE);
/*     */     
/* 171 */     ImageManager.getImage(Images.generalFrame).draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY);
/*     */     
/* 173 */     if (getIsHovered() || isActive) {
/* 174 */       oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 1.0F));
/* 175 */       Renderer.drawBox(oSB, Images.statsRectBGBorder, getPosX() + iTranslateX, getPosY() + iTranslateY, ImageManager.getImage(Images.generalFrame).getWidth(), ImageManager.getImage(Images.generalFrame).getHeight(), 1.0F);
/* 176 */       oSB.setColor(Color.WHITE);
/*     */     } 
/*     */     
/* 179 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.5F));
/* 180 */     ImageManager.getImage(Images.gradientVertical).draw(oSB, getPosX() + iTranslateX, getPosY() + ImageManager.getImage(Images.generalFrame).getHeight() + iTranslateY, getWidth(), getStatsHeight());
/* 181 */     Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + ImageManager.getImage(Images.generalFrame).getHeight() + iTranslateY, getWidth(), getStatsHeight(), false, true);
/* 182 */     ImageManager.getImage(Images.gradientVertical).draw(oSB, getPosX() + iTranslateX, getPosY() + ImageManager.getImage(Images.generalFrame).getHeight() + iTranslateY, 1, getStatsHeight());
/* 183 */     ImageManager.getImage(Images.gradientVertical).draw(oSB, getPosX() + getWidth() - 1 + iTranslateX, getPosY() + ImageManager.getImage(Images.generalFrame).getHeight() + iTranslateY, 1, getStatsHeight());
/* 184 */     oSB.setColor(Color.WHITE);
/*     */     
/* 186 */     drawStats(oSB, iTranslateX, iTranslateY, isActive);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 191 */     Renderer.drawTextWithShadow(oSB, this.fontID, getTextToDraw(), getPosX() + getWidth() / 2 - getTextWidth() / 2 + iTranslateX, getPosY() + ImageManager.getImage(Images.generalFrame).getHeight() + CFG.PADDING * 2 + iTranslateY, getColor(isActive));
/*     */   }
/*     */   
/*     */   public final void drawStats(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 195 */     oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, 0.5F));
/* 196 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + getInnerPosX() + CFG.PADDING + iTranslateX, getPosY() + CFG.PADDING + iTranslateY, getInnerWidth() - CFG.PADDING * 2, this.statH, 1.0F);
/*     */     
/* 198 */     oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, 0.3F));
/* 199 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + getInnerPosX() + CFG.PADDING + iTranslateX, getPosY() + CFG.PADDING + this.statH - CFG.TEXT_HEIGHT + CFG.PADDING * 2 + iTranslateY, getInnerWidth() - CFG.PADDING * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 2, 1.0F);
/*     */ 
/*     */     
/* 202 */     oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, 0.5F));
/* 203 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + getInnerPosX() + CFG.PADDING + iTranslateX, getPosY() + CFG.PADDING * 2 + this.statH + iTranslateY, getInnerWidth() - CFG.PADDING * 2, this.statH, 1.0F);
/*     */     
/* 205 */     oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, 0.3F));
/* 206 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + getInnerPosX() + CFG.PADDING + iTranslateX, getPosY() + CFG.PADDING * 2 + this.statH * 2 - CFG.TEXT_HEIGHT + CFG.PADDING * 2 + iTranslateY, getInnerWidth() - CFG.PADDING * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 2, 1.0F);
/*     */ 
/*     */     
/* 209 */     ImageManager.getImage(Images.attack).draw(oSB, 
/* 210 */         getPosX() + getInnerPosX() + getInnerWidth() / 2 - attackIconWidth / 2 + iTranslateX, 
/* 211 */         getPosY() + CFG.PADDING + (this.statH - CFG.TEXT_HEIGHT - CFG.PADDING * 2) / 2 - attackIconHeight / 2 + iTranslateY, attackIconWidth, attackIconHeight);
/*     */     
/* 213 */     Renderer.drawTextWithShadow(oSB, CFG.FONT_REGULAR, this.sAttack, getPosX() + getInnerPosX() + getInnerWidth() / 2 - this.iAttackWidth / 2 + iTranslateX, getPosY() + CFG.PADDING + this.statH - CFG.TEXT_HEIGHT - CFG.PADDING + iTranslateY, Colors.BUTTON_TEXT_HOVERED);
/*     */ 
/*     */     
/* 216 */     ImageManager.getImage(Images.defense).draw(oSB, 
/* 217 */         getPosX() + getInnerPosX() + getInnerWidth() / 2 - defenseIconWidth / 2 + iTranslateX, 
/* 218 */         getPosY() + CFG.PADDING + (this.statH - CFG.TEXT_HEIGHT - CFG.PADDING * 2) / 2 - defenseIconHeight / 2 + CFG.PADDING + this.statH + iTranslateY, defenseIconWidth, defenseIconHeight);
/*     */     
/* 220 */     Renderer.drawTextWithShadow(oSB, CFG.FONT_REGULAR, this.sDefense, getPosX() + getInnerPosX() + getInnerWidth() / 2 - this.iDefenseWidth / 2 + iTranslateX, getPosY() + CFG.PADDING + this.statH - CFG.TEXT_HEIGHT - CFG.PADDING + CFG.PADDING + this.statH + iTranslateY, Colors.BUTTON_TEXT_HOVERED);
/*     */   }
/*     */ 
/*     */   
/*     */   public static int getStatsHeight() {
/* 225 */     return CFG.TEXT_HEIGHT_SMALL + CFG.PADDING * 4;
/*     */   }
/*     */   
/*     */   public static int getButtonHeight() {
/* 229 */     return ImageManager.getImage(Images.generalFrame).getHeight() + getStatsHeight();
/*     */   }
/*     */   
/*     */   private final float getImageScale(int iImageID) {
/* 233 */     return (this.statH - CFG.TEXT_HEIGHT - CFG.PADDING * 4) / ImageManager.getImage(iImageID).getHeight();
/*     */   }
/*     */   
/*     */   public int getInnerPosX() {
/* 237 */     return ImageManager.getImage(Images.generalFrame).getWidth();
/*     */   }
/*     */   
/*     */   public int getInnerWidth() {
/* 241 */     return getWidth() - ImageManager.getImage(Images.generalFrame).getWidth();
/*     */   }
/*     */ 
/*     */   
/*     */   public void buildElementHover() {
/* 246 */     List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 247 */     List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */     
/* 249 */     nData.add(new MenuElement_HoverElement_Type_FlagCiv_Title(this.iCivID, getText()));
/* 250 */     nElements.add(new MenuElement_HoverElement(nData));
/* 251 */     nData.clear();
/*     */     
/* 253 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Attack") + ": ", this.sAttack, Images.attack, CFG.FONT_REGULAR_SMALL, Colors.HOVER_GOLD));
/* 254 */     nElements.add(new MenuElement_HoverElement(nData));
/* 255 */     nData.clear();
/*     */     
/* 257 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Defense") + ": ", this.sDefense, Images.defense, CFG.FONT_REGULAR_SMALL, Colors.HOVER_GOLD));
/* 258 */     nElements.add(new MenuElement_HoverElement(nData));
/* 259 */     nData.clear();
/*     */     
/* 261 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("CombatExperience") + ": ", CFG.getNumberWithSpaces("" + (int)(this.combatExperience * GameValues.generals.COMBAT_EXPERIENCE_MAX)) + " / " + GameValues.generals.COMBAT_EXPERIENCE_MAX, Images.general, CFG.FONT_REGULAR_SMALL, Colors.HOVER_GOLD));
/* 262 */     nElements.add(new MenuElement_HoverElement(nData));
/* 263 */     nData.clear();
/*     */     
/* 265 */     nData.add(new MenuElement_HoverElement_Type_Text_Desc(Game.lang.get("CombatExperienceDesc"), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 266 */     nElements.add(new MenuElement_HoverElement(nData, false));
/* 267 */     nData.clear();
/*     */     
/* 269 */     nData.add(new MenuElement_HoverElement_Type_Empty());
/* 270 */     nElements.add(new MenuElement_HoverElement(nData));
/* 271 */     nData.clear();
/*     */     
/* 273 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("DateOfBirth") + ": ", CFG.FONT_REGULAR_SMALL));
/* 274 */     nData.add(new MenuElement_HoverElement_Type_Text("" + this.iDay + " " + Game_Calendar.getMonthName(this.iMonth) + " " + this.iYear, CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 275 */     nElements.add(new MenuElement_HoverElement(nData));
/* 276 */     nData.clear();
/*     */     
/* 278 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("XYearsOld", Math.min(99, Game_Calendar.currentYear - this.iYear)), CFG.FONT_REGULAR_SMALL, Colors.HOVER_LEFT));
/* 279 */     nData.add(new MenuElement_HoverElement_Type_Image(Images.time, CFG.PADDING, 0));
/* 280 */     nElements.add(new MenuElement_HoverElement(nData));
/* 281 */     nData.clear();
/*     */     
/* 283 */     if (!this.recruitMode && this.iCivID == Game.player.iCivID && Game.menuManager.getVisibleInGame_ProvinceArmy()) {
/* 284 */       nData.add(new MenuElement_HoverElement_Type_Empty());
/* 285 */       nElements.add(new MenuElement_HoverElement(nData));
/* 286 */       nData.clear();
/*     */       
/* 288 */       nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("AssignGeneralToThisUnit"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 289 */       nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Game_Calendar.IMG_MANPOWER, CFG.PADDING, 0));
/* 290 */       nElements.add(new MenuElement_HoverElement(nData));
/* 291 */       nData.clear();
/*     */       
/* 293 */       this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */     } else {
/*     */       
/* 296 */       this.menuElementHover = new MenuElement_Hover(nElements);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void dispose() {
/* 303 */     if (this.generalImage != null) {
/* 304 */       this.generalImage.dispose();
/* 305 */       this.generalImage = null;
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void actionElement() {
/* 311 */     assignGeneral(this.iCivID, this.generalKey, true);
/*     */   }
/*     */   
/*     */   public static final void assignGeneral(int iCivID, String generalKey, boolean swapGenerals) {
/* 315 */     if (Game.menuManager.getVisibleInGame_ProvinceArmy() && InGame_ProvinceArmy.iCivFlagID == Game.player.iCivID) {
/* 316 */       InGame_Generals.assignProvinceID = InGame_ProvinceArmy.iProvinceID;
/* 317 */       InGame_Generals.assignArmyKey = InGame_ProvinceArmy.sActiveKEY;
/*     */     } 
/*     */     
/* 320 */     assignGeneral(iCivID, generalKey, swapGenerals, InGame_Generals.assignProvinceID, InGame_Generals.assignArmyKey, false);
/*     */   }
/*     */   
/*     */   public static final void assignGeneral(int iCivID, String generalKey, boolean swapGenerals, int provinceID, String armyKey, boolean fromMulti) {
/* 324 */     if (generalKey != null && provinceID >= 0) {
/* 325 */       int nArmyID = Game.getProvince(provinceID).getArmyKeyID(armyKey);
/*     */       
/* 327 */       if (nArmyID < 0) {
/* 328 */         for (int i = 0; i < Game.getProvincesSize(); i++) {
/* 329 */           int outID = Game.getProvince(i).getArmyKeyID(armyKey, iCivID);
/*     */           
/* 331 */           if (outID >= 0) {
/* 332 */             provinceID = i;
/* 333 */             nArmyID = outID;
/*     */             
/*     */             break;
/*     */           } 
/*     */         } 
/*     */       }
/* 339 */       if (nArmyID >= 0 && 
/* 340 */         (Game.getProvince(provinceID).getArmy(nArmyID)).civID == iCivID) {
/* 341 */         if (!swapGenerals && (Game.getProvince(provinceID).getArmy(nArmyID)).armyGeneral != null) {
/*     */           return;
/*     */         }
/*     */         
/* 345 */         if ((Game.getProvince(provinceID).getArmy(nArmyID)).armyGeneral != null) {
/*     */           
/* 347 */           if ((Game.getProvince(provinceID).getArmy(nArmyID)).armyGeneral.key.equals(generalKey)) {
/* 348 */             Game.getCiv(iCivID).addGeneral((Game.getProvince(provinceID).getArmy(nArmyID)).armyGeneral);
/* 349 */             Game.getProvince(provinceID).getArmy(nArmyID).setArmyGeneral(null);
/*     */             
/* 351 */             if (!fromMulti) {
/* 352 */               M_GeneralAssign_2.serializeCommand(provinceID, armyKey, generalKey, iCivID, swapGenerals);
/*     */             }
/*     */             
/* 355 */             if (Game.player.iCivID == iCivID) {
/* 356 */               rebuildMenus();
/*     */             }
/*     */             
/*     */             return;
/*     */           } 
/*     */           
/* 362 */           for (int i = 0; i < (Game.getCiv(iCivID)).iArmyPositionSize; i++) {
/* 363 */             for (int j = 0; j < Game.getProvince(Game.getCiv(iCivID).getArmyPosition(i)).getArmySize(); j++) {
/* 364 */               if ((Game.getProvince(Game.getCiv(iCivID).getArmyPosition(i)).getArmy(j)).civID == iCivID && 
/* 365 */                 (Game.getProvince(Game.getCiv(iCivID).getArmyPosition(i)).getArmy(j)).armyGeneral != null && (Game.getProvince(Game.getCiv(iCivID).getArmyPosition(i)).getArmy(j)).armyGeneral.key.equals(generalKey)) {
/*     */                 
/* 367 */                 ArmyGeneral tempArmyGeneral = (Game.getProvince(provinceID).getArmy(nArmyID)).armyGeneral;
/* 368 */                 Game.getProvince(provinceID).getArmy(nArmyID).setArmyGeneral((Game.getProvince(Game.getCiv(iCivID).getArmyPosition(i)).getArmy(j)).armyGeneral);
/* 369 */                 Game.getProvince(Game.getCiv(iCivID).getArmyPosition(i)).getArmy(j).setArmyGeneral(tempArmyGeneral);
/*     */                 
/* 371 */                 if (!fromMulti) {
/* 372 */                   M_GeneralAssign_2.serializeCommand(provinceID, armyKey, generalKey, iCivID, swapGenerals);
/*     */                 }
/*     */                 
/* 375 */                 if (Game.player.iCivID == iCivID) {
/* 376 */                   rebuildMenus();
/*     */                 }
/*     */ 
/*     */                 
/*     */                 return;
/*     */               } 
/*     */             } 
/*     */           } 
/*     */         } 
/*     */         
/* 386 */         if (!Game.getCiv(iCivID).assignGeneralToArmy(provinceID, nArmyID, generalKey, fromMulti))
/*     */         {
/*     */           
/* 389 */           for (int i = 0; i < (Game.getCiv(iCivID)).iArmyPositionSize; i++) {
/* 390 */             for (int j = 0; j < Game.getProvince(Game.getCiv(iCivID).getArmyPosition(i)).getArmySize(); j++) {
/* 391 */               if ((Game.getProvince(Game.getCiv(iCivID).getArmyPosition(i)).getArmy(j)).civID == iCivID && 
/* 392 */                 (Game.getProvince(Game.getCiv(iCivID).getArmyPosition(i)).getArmy(j)).armyGeneral != null && (Game.getProvince(Game.getCiv(iCivID).getArmyPosition(i)).getArmy(j)).armyGeneral.key.equals(generalKey)) {
/*     */                 
/* 394 */                 ArmyGeneral tempArmyGeneral = (Game.getProvince(provinceID).getArmy(nArmyID)).armyGeneral;
/* 395 */                 Game.getProvince(provinceID).getArmy(nArmyID).setArmyGeneral((Game.getProvince(Game.getCiv(iCivID).getArmyPosition(i)).getArmy(j)).armyGeneral);
/* 396 */                 Game.getProvince(Game.getCiv(iCivID).getArmyPosition(i)).getArmy(j).setArmyGeneral(tempArmyGeneral);
/*     */                 
/* 398 */                 if (Game.player.iCivID == iCivID) {
/* 399 */                   rebuildMenus();
/*     */                 }
/*     */                 
/*     */                 return;
/*     */               } 
/*     */             } 
/*     */           } 
/*     */         }
/*     */         
/* 408 */         if (Game.player.iCivID == iCivID) {
/* 409 */           rebuildMenus();
/*     */         }
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static final void rebuildMenus() {
/* 423 */     Game.menuManager.setVisibleInGame_Generals(false);
/*     */     
/* 425 */     if (Game.menuManager.getVisibleInGame_ProvinceArmy()) {
/* 426 */       Game.menuManager.rebuildInGame_ProvinceArmy(true, true);
/*     */     }
/*     */     
/* 429 */     if (Game.menuManager.getVisibleInGame_Armies()) {
/* 430 */       Game.menuManager.rebuildInGame_Armies(false, true);
/* 431 */       Game.menuManager.setVisibleInGame_Armies(true);
/* 432 */       InGame_Armies.lTime = 0L;
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\button\ButtonArmyGeneral_Assign.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */