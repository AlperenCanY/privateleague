/*     */ package aoc.kingdoms.lukasz.menu_element.button;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Ages;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.map.navy.NavalArmyManager;
/*     */ import aoc.kingdoms.lukasz.map.technology.TechnologyTree;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Button_TextBonus;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Image;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Line;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG_Center;
/*     */ import aoc.kingdoms.lukasz.menusInGame.RecruitArmy.InGame_RecruitNavy;
/*     */ import aoc.kingdoms.lukasz.textures.Image;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ public class ButtonNavalUnit3_3
/*     */   extends MenuElement
/*     */ {
/*     */   public int unitTypeID;
/*     */   public int armyID;
/*     */   public String sText;
/*  36 */   public int iTextWidth = 0;
/*  37 */   public int iTextHeight = 0;
/*     */   
/*     */   public String sRecruitmentTime;
/*     */   
/*     */   public int iRecruitmentTimeWidth;
/*     */   
/*     */   public int iRecruitmentTimeHeight;
/*     */   
/*     */   public String sSpeed;
/*     */   
/*     */   public int iSpeedWidth;
/*     */   
/*     */   public int iSpeedHeight;
/*     */   public String sAttack;
/*     */   public int iAttackWidth;
/*     */   public String sDefense;
/*     */   public int iDefenseWidth;
/*     */   public String sCost;
/*     */   public int iCostWidth;
/*     */   public int iCostHeight;
/*  57 */   public static float iconScale = 1.0F;
/*  58 */   public static int iconAttackDefenseMaxWidth = 0;
/*     */   
/*     */   public static int attackIconWidth;
/*     */   
/*     */   public static int attackIconHeight;
/*     */   public static int defenseIconWidth;
/*     */   public static int defenseIconHeight;
/*     */   public static int timeIconWidth;
/*  66 */   public int maxIconWidth = 0; public static int timeIconHeight; public static int goldIconWidth; public static int goldIconHeight;
/*     */   public static int speedIconWidth;
/*     */   public static int speedIconHeight;
/*     */   public Color colorBG;
/*     */   public Color colorMain;
/*     */   public Color colorOver;
/*  72 */   public int statW = 0;
/*     */ 
/*     */ 
/*     */   
/*     */   public ButtonNavalUnit3_3(int unitTypeID, int armyID, int iPosX, int iPosY, int nWidth, boolean isClickable, boolean isResearched) {
/*  77 */     this.typeOfElement = MenuElement_Type.BUTTON;
/*     */     
/*  79 */     this.unitTypeID = unitTypeID;
/*  80 */     this.armyID = armyID;
/*     */     
/*  82 */     this.fontID = CFG.FONT_BOLD;
/*     */     
/*  84 */     setPosX(iPosX);
/*  85 */     setPosY(iPosY);
/*  86 */     setWidth(nWidth);
/*  87 */     setHeight(ImageManager.getImage(Images.unitsFrame).getHeight() + getPaddingIMG() * 2);
/*     */     
/*  89 */     setText(((NavalArmyManager.Data_Army)((ArrayList)NavalArmyManager.lArmy.get(unitTypeID)).get(armyID)).Name);
/*     */     
/*  91 */     this.sAttack = "" + ((NavalArmyManager.Data_Army)((ArrayList<NavalArmyManager.Data_Army>)NavalArmyManager.lArmy.get(unitTypeID)).get(armyID)).getAttack(Game.player.iCivID);
/*     */     
/*  93 */     Renderer.glyphLayout.setText(Renderer.fontMain.get(CFG.FONT_REGULAR), this.sAttack);
/*  94 */     this.iAttackWidth = (int)Renderer.glyphLayout.width;
/*     */     
/*  96 */     this.sDefense = "" + ((NavalArmyManager.Data_Army)((ArrayList<NavalArmyManager.Data_Army>)NavalArmyManager.lArmy.get(unitTypeID)).get(armyID)).getDefense(Game.player.iCivID);
/*     */     
/*  98 */     Renderer.glyphLayout.setText(Renderer.fontMain.get(CFG.FONT_REGULAR), this.sDefense);
/*  99 */     this.iDefenseWidth = (int)Renderer.glyphLayout.width;
/*     */     
/* 101 */     this.sRecruitmentTime = "" + NavalArmyManager.getRecruitmentTime(Game.player.iCivID, -1, unitTypeID, armyID);
/*     */     
/* 103 */     Renderer.glyphLayout.setText(Renderer.fontMain.get(CFG.FONT_REGULAR_SMALL), this.sRecruitmentTime);
/* 104 */     this.iRecruitmentTimeWidth = (int)Renderer.glyphLayout.width;
/* 105 */     this.iRecruitmentTimeHeight = (int)Renderer.glyphLayout.height;
/*     */     
/* 107 */     this.sSpeed = "" + ((NavalArmyManager.Data_Army)((ArrayList)NavalArmyManager.lArmy.get(unitTypeID)).get(armyID)).MovementSpeed;
/*     */     
/* 109 */     Renderer.glyphLayout.setText(Renderer.fontMain.get(CFG.FONT_REGULAR), this.sSpeed);
/* 110 */     this.iSpeedWidth = (int)Renderer.glyphLayout.width;
/* 111 */     this.iSpeedHeight = (int)Renderer.glyphLayout.height;
/*     */     
/* 113 */     this.sCost = "" + NavalArmyManager.getRecruitmentCost(Game.player.iCivID, -1, unitTypeID, armyID);
/*     */     
/* 115 */     Renderer.glyphLayout.setText(Renderer.fontMain.get(CFG.FONT_REGULAR_SMALL), this.sCost);
/* 116 */     this.iCostWidth = (int)Renderer.glyphLayout.width;
/* 117 */     this.iCostHeight = (int)Renderer.glyphLayout.height;
/*     */     
/* 119 */     iconScale = getImageScale(Images.attack);
/*     */ 
/*     */     
/* 122 */     timeIconWidth = (int)(ImageManager.getImage(Images.time).getWidth() * iconScale);
/* 123 */     timeIconHeight = (int)(ImageManager.getImage(Images.time).getHeight() * iconScale);
/* 124 */     goldIconWidth = (int)(ImageManager.getImage(Images.gold).getWidth() * iconScale);
/* 125 */     goldIconHeight = (int)(ImageManager.getImage(Images.gold).getHeight() * iconScale);
/*     */     
/* 127 */     float iconScale2 = Math.min(0.9F, getImageScale2(Images.attack));
/*     */     
/* 129 */     speedIconWidth = (int)(ImageManager.getImage(Images.movementSpeed).getWidth() * iconScale2);
/* 130 */     speedIconHeight = (int)(ImageManager.getImage(Images.movementSpeed).getHeight() * iconScale2);
/* 131 */     attackIconWidth = (int)(ImageManager.getImage(Images.attack).getWidth() * iconScale2);
/* 132 */     attackIconHeight = (int)(ImageManager.getImage(Images.attack).getHeight() * iconScale2);
/* 133 */     defenseIconWidth = (int)(ImageManager.getImage(Images.defense).getWidth() * iconScale2);
/* 134 */     defenseIconHeight = (int)(ImageManager.getImage(Images.defense).getHeight() * iconScale2);
/*     */ 
/*     */     
/* 137 */     this.maxIconWidth = Math.max(timeIconWidth, Math.max(goldIconWidth, speedIconWidth));
/*     */     
/* 139 */     iconAttackDefenseMaxWidth = Math.max(attackIconWidth, defenseIconWidth);
/*     */     
/* 141 */     this.statW = (getInnerWidth() - CFG.PADDING * 4) / 3;
/*     */     
/* 143 */     setClickable(isClickable);
/* 144 */     setVisible(true);
/*     */     
/* 146 */     if (isResearched) {
/* 147 */       this.colorBG = Colors.COLOR_GRADIENT_BG_BLUE;
/* 148 */       this.colorMain = Colors.COLOR_NOTIFICATION_BG;
/* 149 */       this.colorOver = Colors.COLOR_NOTIFICATION_OVER;
/*     */     } else {
/* 151 */       this.colorBG = Colors.COLOR_GRADIENT_BG;
/* 152 */       this.colorMain = Colors.COLOR_NOTIFICATION_BG_RED;
/* 153 */       this.colorOver = Colors.COLOR_NOTIFICATION_OVER_RED;
/*     */     } 
/*     */     
/* 156 */     nWidth = ImageManager.getImage(Images.unitsFrame).getWidth() - CFG.PADDING * 2;
/*     */     
/* 158 */     int tWMax = 0;
/* 159 */     while (this.iTextWidth > nWidth && getText().length() > 5 && ++tWMax < 100) {
/* 160 */       setText(getText().substring(0, Math.max(1, getText().length() - 3)) + "..");
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {
/* 168 */     drawButtonBG(oSB, iTranslateX, iTranslateY, isActive);
/* 169 */     drawText(oSB, iTranslateX, iTranslateY, isActive);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/* 174 */   public static final Color COLOR_STATS = new Color(0.039215688F, 0.05882353F, 0.09803922F, 0.6F);
/*     */   
/*     */   public int getButtonWidth() {
/* 177 */     return ImageManager.getImage(Images.unitsFrame).getWidth();
/*     */   }
/*     */   
/*     */   public static int getPaddingIMG() {
/* 181 */     return CFG.PADDING;
/*     */   }
/*     */   
/*     */   public int getInnerPosX() {
/* 185 */     return getButtonWidth();
/*     */   }
/*     */   
/*     */   public int getInnerWidth() {
/* 189 */     return getWidth() - getButtonWidth();
/*     */   }
/*     */   
/*     */   public int getTitleHeight() {
/* 193 */     return CFG.TEXT_HEIGHT + CFG.PADDING * 5;
/*     */   }
/*     */   
/*     */   public int getTopH() {
/* 197 */     return ImageManager.getImage(Images.unitsFrame).getHeight() + getPaddingIMG() * 2;
/*     */   }
/*     */   
/*     */   protected void drawButtonBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 201 */     if (getIsHovered() || isActive || (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_RECRUIT_ARMY && Game.armyRecruit.unitID == this.unitTypeID && Game.armyRecruit.armyID == this.armyID)) {
/* 202 */       Renderer.drawBoxCornerEmpty(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight());
/*     */     }
/*     */     
/* 205 */     int iY = getPosY() + iTranslateY;
/*     */     
/* 207 */     oSB.setColor(new Color(this.colorMain.r, this.colorMain.g, this.colorMain.b, (getIsHovered() || isActive) ? 0.5F : 0.25F));
/* 208 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), 1.0F);
/*     */     
/* 210 */     oSB.setColor(new Color(this.colorBG.r, this.colorBG.g, this.colorBG.b, (getIsHovered() || isActive) ? 1.0F : 0.75F));
/* 211 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + iTranslateX, getPosY() + iTranslateY, getButtonWidth(), getTopH(), 1.0F);
/* 212 */     oSB.setColor(Color.WHITE);
/*     */     
/* 214 */     oSB.setColor(new Color(this.colorOver.r, this.colorOver.g, this.colorOver.b, 0.3F));
/* 215 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight());
/*     */     
/* 217 */     oSB.setColor(new Color(this.colorOver.r, this.colorOver.g, this.colorOver.b, 0.35F));
/* 218 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight());
/*     */     
/* 220 */     oSB.setColor(new Color(this.colorOver.r, this.colorOver.g, this.colorOver.b, 0.3F));
/* 221 */     Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight());
/*     */ 
/*     */     
/* 224 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.25F));
/* 225 */     Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), CFG.PADDING * 2, false, true);
/* 226 */     Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - CFG.PADDING * 2 + iTranslateY, getWidth(), CFG.PADDING * 2);
/*     */     
/* 228 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.25F));
/* 229 */     Renderer.drawBox(oSB, Images.statsRectBGBorder, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), 1.0F);
/*     */     
/* 231 */     oSB.setColor(new Color(this.colorMain.r, this.colorMain.g, this.colorMain.b, 0.25F));
/* 232 */     Renderer.drawBox(oSB, Images.statsRectBGBorder, getPosX() - 1 + iTranslateX, getPosY() - 1 + iTranslateY, getWidth() + 2, getHeight() + 2, 1.0F);
/*     */ 
/*     */     
/* 235 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.5F));
/* 236 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - 1 + iTranslateY, getWidth(), 1);
/* 237 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), 1);
/*     */     
/* 239 */     oSB.setColor(new Color(this.colorOver.r, this.colorOver.g, this.colorOver.b, 0.85F));
/* 240 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - 2 + iTranslateY, getWidth(), 1);
/* 241 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + 1 + iTranslateY, getWidth(), 1);
/*     */ 
/*     */     
/* 244 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.55F));
/* 245 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - 1 + iTranslateY, getWidth(), 1);
/* 246 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), 1);
/*     */     
/* 248 */     oSB.setColor(new Color(this.colorOver.r, this.colorOver.g, this.colorOver.b, 0.9F));
/* 249 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - 2 + iTranslateY, getWidth(), 1);
/* 250 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + 1 + iTranslateY, getWidth(), 1);
/*     */ 
/*     */     
/* 253 */     oSB.setColor(new Color(this.colorBG.r, this.colorBG.g, this.colorBG.b, (getIsHovered() || isActive) ? 0.5F : 0.3F));
/* 254 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + getInnerPosX() + CFG.PADDING + iTranslateX, getPosY() + CFG.PADDING + iTranslateY, getInnerWidth() - CFG.PADDING * 2, getTitleHeight() - CFG.PADDING, 1.0F);
/*     */     
/* 256 */     if (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_RECRUIT_ARMY && Game.armyRecruit.unitID == this.unitTypeID && Game.armyRecruit.armyID == this.armyID) {
/* 257 */       oSB.setColor(new Color(Colors.HOVER_POSITIVE.r, Colors.HOVER_POSITIVE.g, Colors.HOVER_POSITIVE.b, (getIsHovered() || isActive) ? 0.3F : 0.25F));
/* 258 */       Images.gradientFull.draw(oSB, getPosX() + getInnerPosX() + CFG.PADDING + iTranslateX, getPosY() + CFG.PADDING + iTranslateY, getInnerWidth() - CFG.PADDING * 2, getTitleHeight() - CFG.PADDING);
/* 259 */       Images.gradientXY.draw(oSB, getPosX() + getInnerPosX() + CFG.PADDING + iTranslateX, getPosY() + CFG.PADDING + iTranslateY, getInnerWidth() - CFG.PADDING * 2, getTitleHeight() - CFG.PADDING);
/*     */     } 
/*     */     
/* 262 */     oSB.setColor(Color.WHITE);
/*     */     
/* 264 */     NavalArmyManager.ensureImagesLoaded();
/*     */     
/* 264 */     ((Image)NavalArmyManager.armyImages.get(((NavalArmyManager.Data_Army)((ArrayList)NavalArmyManager.lArmy.get(this.unitTypeID)).get(this.armyID)).ImageID)).draw(oSB, getPosX() + iTranslateX, iY + getPaddingIMG(), ImageManager.getImage(Images.unitsFrame).getWidth(), ImageManager.getImage(Images.unitsFrame).getHeight());
/*     */     
/* 266 */     ImageManager.getImage(Images.unitsFrame).draw(oSB, getPosX() + iTranslateX, iY + getPaddingIMG());
/*     */     
/* 268 */     if (isActive) {
/* 269 */       Renderer.drawBoxLineFrame(oSB, getPosX() + iTranslateX, iY + getPaddingIMG(), ImageManager.getImage(Images.unitsFrame).getWidth(), ImageManager.getImage(Images.unitsFrame).getHeight(), Colors.COLOR_BOX_ACTIVE);
/* 270 */     } else if (getIsHovered()) {
/* 271 */       Renderer.drawBoxLineFrame(oSB, getPosX() + iTranslateX, iY + getPaddingIMG(), ImageManager.getImage(Images.unitsFrame).getWidth(), ImageManager.getImage(Images.unitsFrame).getHeight(), Colors.COLOR_BOX_HOVER);
/*     */     } 
/*     */   }
/*     */   
/*     */   protected void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 276 */     Renderer.drawTextWithShadow(oSB, this.fontID, getText(), getPosX() + ImageManager.getImage(Images.unitsFrame).getWidth() / 2 - this.iTextWidth / 2 + iTranslateX, getPosY() + getHeight() - getPaddingIMG() - this.iTextHeight - CFG.PADDING * 2 + iTranslateY, getColor(isActive));
/*     */     
/* 278 */     int centerY = getTitleHeight() + (getHeight() - getTitleHeight()) / 2;
/* 279 */     int timeY = CFG.PADDING + (getTitleHeight() - CFG.PADDING) / 2;
/*     */     
/* 281 */     ImageManager.getImage(Images.gold).draw(oSB, 
/* 282 */         getPosX() + getWidth() - CFG.PADDING * 3 - goldIconWidth + iTranslateX, 
/* 283 */         getPosY() + timeY - goldIconHeight / 2 + iTranslateY, goldIconWidth, goldIconHeight);
/*     */ 
/*     */     
/* 286 */     ImageManager.getImage(Images.time).draw(oSB, 
/* 287 */         getPosX() + getWidth() - CFG.PADDING * 6 - timeIconWidth - goldIconWidth - this.iCostWidth + iTranslateX, 
/* 288 */         getPosY() + timeY - timeIconHeight / 2 + iTranslateY, timeIconWidth, timeIconHeight);
/*     */ 
/*     */     
/* 291 */     Renderer.drawText(oSB, CFG.FONT_REGULAR_SMALL, this.sCost, getPosX() + getWidth() - CFG.PADDING * 4 - goldIconWidth - this.iCostWidth + iTranslateX, 
/* 292 */         getPosY() + timeY - this.iCostHeight / 2 + iTranslateY, Colors.HOVER_RIGHT2);
/*     */     
/* 294 */     Renderer.drawText(oSB, CFG.FONT_REGULAR_SMALL, this.sRecruitmentTime, getPosX() + getWidth() - CFG.PADDING * 7 - timeIconWidth - goldIconWidth - this.iCostWidth - this.iRecruitmentTimeWidth + iTranslateX, 
/* 295 */         getPosY() + timeY - this.iRecruitmentTimeHeight / 2 + iTranslateY, Colors.HOVER_RIGHT2);
/*     */ 
/*     */     
/* 298 */     int tH = getHeight() - getTitleHeight() - CFG.PADDING * 2;
/* 299 */     int textH = CFG.TEXT_HEIGHT + CFG.PADDING * 3;
/* 300 */     int tHInner = (tH - textH) / 2;
/*     */     
/* 302 */     oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, 0.5F));
/* 303 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + getInnerPosX() + CFG.PADDING + iTranslateX, getPosY() + getTitleHeight() + CFG.PADDING + iTranslateY, this.statW, tH, 1.0F);
/*     */     
/* 305 */     oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, 0.3F));
/* 306 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + getInnerPosX() + CFG.PADDING + iTranslateX, getPosY() + getHeight() - CFG.PADDING - textH + iTranslateY, this.statW, textH, 1.0F);
/*     */     
/* 308 */     oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, 0.5F));
/* 309 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + getInnerPosX() + CFG.PADDING * 2 + this.statW + iTranslateX, getPosY() + getTitleHeight() + CFG.PADDING + iTranslateY, this.statW, tH, 1.0F);
/*     */     
/* 311 */     oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, 0.3F));
/* 312 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + getInnerPosX() + CFG.PADDING * 2 + this.statW + iTranslateX, getPosY() + getHeight() - CFG.PADDING - textH + iTranslateY, this.statW, textH, 1.0F);
/*     */     
/* 314 */     oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, 0.5F));
/* 315 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + getInnerPosX() + CFG.PADDING * 3 + this.statW * 2 + iTranslateX, getPosY() + getTitleHeight() + CFG.PADDING + iTranslateY, this.statW, tH, 1.0F);
/*     */     
/* 317 */     oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, 0.3F));
/* 318 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + getInnerPosX() + CFG.PADDING * 3 + this.statW * 2 + iTranslateX, getPosY() + getHeight() - CFG.PADDING - textH + iTranslateY, this.statW, textH, 1.0F);
/*     */ 
/*     */ 
/*     */     
/* 322 */     ImageManager.getImage(Images.attack).draw(oSB, 
/* 323 */         getPosX() + getInnerPosX() + CFG.PADDING + this.statW / 2 - attackIconWidth / 2 + iTranslateX, 
/* 324 */         getPosY() + getTitleHeight() + CFG.PADDING + tHInner - attackIconHeight / 2 + iTranslateY, attackIconWidth, attackIconHeight);
/*     */ 
/*     */     
/* 327 */     Renderer.drawText(oSB, CFG.FONT_REGULAR, this.sAttack, getPosX() + getInnerPosX() + CFG.PADDING + this.statW / 2 - this.iAttackWidth / 2 + iTranslateX, 
/* 328 */         getPosY() + getHeight() - CFG.PADDING * 2 - CFG.PADDING / 2 - CFG.TEXT_HEIGHT / 2 - this.iSpeedHeight / 2 + iTranslateY, Colors.HOVER_LEFT2);
/*     */ 
/*     */     
/* 331 */     ImageManager.getImage(Images.defense).draw(oSB, 
/* 332 */         getPosX() + getInnerPosX() + CFG.PADDING * 2 + this.statW + this.statW / 2 - defenseIconWidth / 2 + iTranslateX, 
/* 333 */         getPosY() + getTitleHeight() + CFG.PADDING + tHInner - defenseIconHeight / 2 + iTranslateY, defenseIconWidth, defenseIconHeight);
/*     */ 
/*     */     
/* 336 */     Renderer.drawText(oSB, CFG.FONT_REGULAR, this.sDefense, getPosX() + getInnerPosX() + CFG.PADDING * 2 + this.statW + this.statW / 2 - this.iDefenseWidth / 2 + iTranslateX, 
/* 337 */         getPosY() + getHeight() - CFG.PADDING * 2 - CFG.PADDING / 2 - CFG.TEXT_HEIGHT / 2 - this.iSpeedHeight / 2 + iTranslateY, Colors.HOVER_LEFT2);
/*     */     
/* 339 */     ImageManager.getImage(Images.movementSpeed).draw(oSB, 
/* 340 */         getPosX() + getInnerPosX() + CFG.PADDING * 3 + this.statW * 2 + this.statW / 2 - speedIconWidth / 2 + iTranslateX, 
/* 341 */         getPosY() + getTitleHeight() + CFG.PADDING + tHInner - speedIconHeight / 2 + iTranslateY, speedIconWidth, speedIconHeight);
/*     */ 
/*     */     
/* 344 */     Renderer.drawText(oSB, CFG.FONT_REGULAR, this.sSpeed, 
/* 345 */         getPosX() + getInnerPosX() + CFG.PADDING * 3 + this.statW * 2 + this.statW / 2 - this.iSpeedWidth / 2 + iTranslateX, 
/* 346 */         getPosY() + getHeight() - CFG.PADDING * 2 - CFG.PADDING / 2 - CFG.TEXT_HEIGHT / 2 - this.iSpeedHeight / 2 + iTranslateY, Colors.HOVER_LEFT2);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected Color getColor(boolean isActive) {
/* 353 */     return Colors.getColorTopStatsHover(isActive, getIsHovered());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setText(String sText) {
/* 360 */     this.sText = sText;
/*     */     
/* 362 */     Renderer.glyphLayout.setText(Renderer.fontMain.get(this.fontID), getText());
/* 363 */     this.iTextWidth = (int)Renderer.glyphLayout.width;
/* 364 */     this.iTextHeight = (int)Renderer.glyphLayout.height;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getTextHeight() {
/* 369 */     return this.iTextHeight;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getText() {
/* 374 */     return this.sText;
/*     */   }
/*     */   
/*     */   private final float getImageScale(int iImageID) {
/* 378 */     return CFG.TEXT_HEIGHT / ImageManager.getImage(iImageID).getHeight();
/*     */   }
/*     */   
/*     */   public final float getImageScale2(int iImageID) {
/* 382 */     return (getHeight() - getTitleHeight() - CFG.PADDING * 5 - CFG.TEXT_HEIGHT) / ImageManager.getImage(iImageID).getHeight();
/*     */   }
/*     */ 
/*     */   
/*     */   public void buildElementHover() {
/* 387 */     List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 388 */     List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */     
/* 390 */     nData.add(new MenuElement_HoverElement_Type_TextTitle_BG_Center(((NavalArmyManager.Data_Army)((ArrayList)NavalArmyManager.lArmy.get(this.unitTypeID)).get(this.armyID)).Name, CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 391 */     nElements.add(new MenuElement_HoverElement(nData));
/* 392 */     nData.clear();
/*     */     
/* 394 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Attack") + ": ", "" + ((NavalArmyManager.Data_Army)((ArrayList<NavalArmyManager.Data_Army>)NavalArmyManager.lArmy.get(this.unitTypeID)).get(this.armyID)).getAttack(Game.player.iCivID), Images.attack, CFG.FONT_REGULAR_SMALL, Colors.HOVER_GOLD));
/* 395 */     nElements.add(new MenuElement_HoverElement(nData));
/* 396 */     nData.clear();
/*     */     
/* 398 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Defense") + ": ", "" + ((NavalArmyManager.Data_Army)((ArrayList<NavalArmyManager.Data_Army>)NavalArmyManager.lArmy.get(this.unitTypeID)).get(this.armyID)).getDefense(Game.player.iCivID), Images.defense, CFG.FONT_REGULAR_SMALL, Colors.HOVER_GOLD));
/* 399 */     nElements.add(new MenuElement_HoverElement(nData));
/* 400 */     nData.clear();
/*     */     
/* 402 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("MovementSpeed") + ": ", "" + ((NavalArmyManager.Data_Army)((ArrayList)NavalArmyManager.lArmy.get(this.unitTypeID)).get(this.armyID)).MovementSpeed, Images.movementSpeed, CFG.FONT_REGULAR_SMALL, Colors.HOVER_GOLD));
/* 403 */     nElements.add(new MenuElement_HoverElement(nData));
/* 404 */     nData.clear();
/*     */     
/* 406 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("AttackRange") + ": ", "" + ((NavalArmyManager.Data_Army)((ArrayList)NavalArmyManager.lArmy.get(this.unitTypeID)).get(this.armyID)).AttackRange, Images.attack, CFG.FONT_REGULAR_SMALL, Colors.HOVER_GOLD));
/* 407 */     nElements.add(new MenuElement_HoverElement(nData));
/* 408 */     nData.clear();
/*     */     
/* 410 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("SiegeAbility") + ": ", "" + CFG.getPrecision2(((NavalArmyManager.Data_Army)((ArrayList)NavalArmyManager.lArmy.get(this.unitTypeID)).get(this.armyID)).SiegeProgress, 100), Images.siege, CFG.FONT_REGULAR_SMALL, Colors.HOVER_GOLD));
/* 411 */     nElements.add(new MenuElement_HoverElement(nData));
/* 412 */     nData.clear();
/*     */     
/* 414 */     nData.add(new MenuElement_HoverElement_Type_Line());
/* 415 */     nElements.add(new MenuElement_HoverElement(nData));
/* 416 */     nData.clear();
/*     */     
/* 418 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("BattlePosition") + ": ", CFG.FONT_REGULAR_SMALL));
/* 419 */     nData.add(new MenuElement_HoverElement_Type_Text("" + ((((NavalArmyManager.Data_UnitTypes)NavalArmyManager.lUnitsTypes.get(this.unitTypeID)).Line == 0 || ((NavalArmyManager.Data_UnitTypes)NavalArmyManager.lUnitsTypes.get(this.unitTypeID)).Line == 1) ? Game.lang.get("FirstLine") : ((((NavalArmyManager.Data_UnitTypes)NavalArmyManager.lUnitsTypes.get(this.unitTypeID)).Line == 2) ? Game.lang.get("Support") : Game.lang.get("ThirdLine"))), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 420 */     nElements.add(new MenuElement_HoverElement(nData));
/* 421 */     nData.clear();
/*     */ 
/*     */     
/* 424 */     nData.add(new MenuElement_HoverElement_Type_Line());
/* 425 */     nElements.add(new MenuElement_HoverElement(nData));
/* 426 */     nData.clear();
/*     */     
/* 428 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Manpower") + ": ", CFG.FONT_REGULAR_SMALL));
/* 429 */     nData.add(new MenuElement_HoverElement_Type_Text("" + ((Game_Ages.Data_Ages)Game.gameAges.lAges.get(Game_Calendar.CURRENT_AGEID)).REGIMENT_SIZE, CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 430 */     nData.add(new MenuElement_HoverElement_Type_Image(Game_Calendar.IMG_MANPOWER, CFG.PADDING, 0));
/* 431 */     nElements.add(new MenuElement_HoverElement(nData));
/* 432 */     nData.clear();
/*     */     
/* 434 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("RecruitmentTime") + ": ", CFG.FONT_REGULAR_SMALL));
/* 435 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("XDays", NavalArmyManager.getRecruitmentTime(Game.player.iCivID, -1, this.unitTypeID, this.armyID)), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 436 */     nData.add(new MenuElement_HoverElement_Type_Image(Game_Calendar.IMG_MANPOWER_TIME, CFG.PADDING, 0));
/* 437 */     nElements.add(new MenuElement_HoverElement(nData));
/* 438 */     nData.clear();
/*     */     
/* 440 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("MaintenanceCost") + ": ", CFG.FONT_REGULAR_SMALL));
/* 441 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("XPerMonth", CFG.getPrecision2(((NavalArmyManager.Data_Army)((ArrayList)NavalArmyManager.lArmy.get(this.unitTypeID)).get(this.armyID)).MaintenanceCost, 100)), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 442 */     nData.add(new MenuElement_HoverElement_Type_Image(Images.armyMaintenance, CFG.PADDING, 0));
/* 443 */     nElements.add(new MenuElement_HoverElement(nData));
/* 444 */     nData.clear();
/*     */     
/* 446 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Cost") + ": ", CFG.FONT_REGULAR_SMALL));
/* 447 */     nData.add(new MenuElement_HoverElement_Type_Text("" + NavalArmyManager.getRecruitmentCost(Game.player.iCivID, -1, this.unitTypeID, this.armyID), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 448 */     nData.add(new MenuElement_HoverElement_Type_Image(Images.gold, CFG.PADDING, 0));
/* 449 */     nElements.add(new MenuElement_HoverElement(nData));
/* 450 */     nData.clear();
/*     */     
/* 452 */     if (((NavalArmyManager.Data_Army)((ArrayList)NavalArmyManager.lArmy.get(this.unitTypeID)).get(this.armyID)).RequiredTechID >= 0) {
/*     */       try {
/* 454 */         nData.add(new MenuElement_HoverElement_Type_Line());
/* 455 */         nElements.add(new MenuElement_HoverElement(nData));
/* 456 */         nData.clear();
/*     */         
/* 458 */         nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("RequiredTechnology") + ": ", CFG.FONT_REGULAR_SMALL));
/* 459 */         nData.add(new MenuElement_HoverElement_Type_Text("" + ((TechnologyTree.Technology)TechnologyTree.lTechnology.get(((NavalArmyManager.Data_Army)((ArrayList)NavalArmyManager.lArmy.get(this.unitTypeID)).get(this.armyID)).RequiredTechID)).Name, CFG.FONT_BOLD_SMALL, Colors.HOVER_RIGHT));
/* 460 */         nData.add(new MenuElement_HoverElement_Type_Image(Game_Calendar.IMG_TECHNOLOGY, CFG.PADDING, 0));
/* 461 */         nElements.add(new MenuElement_HoverElement(nData));
/* 462 */         nData.clear();
/* 463 */       } catch (Exception ex) {
/* 464 */         CFG.exceptionStack(ex);
/*     */       } 
/*     */     }
/*     */     
/* 468 */     this.menuElementHover = new MenuElement_Hover(nElements)
/*     */       {
/*     */         public int getMinPosX() {
/* 471 */           return InGame_RecruitNavy.HOVER_POSX;
/*     */         }
/*     */       };
/*     */   }
/*     */ 
/*     */   
/*     */   public int getValue1() {
/* 478 */     return this.unitTypeID;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getValue2() {
/* 483 */     return this.armyID;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\button\ButtonUnit3_3.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */
