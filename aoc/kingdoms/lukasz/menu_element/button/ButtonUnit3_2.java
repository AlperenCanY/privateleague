/*     */ package aoc.kingdoms.lukasz.menu_element.button;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Ages;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.map.army.ArmyManager;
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
/*     */ import aoc.kingdoms.lukasz.menusInGame.RecruitArmy.InGame_RecruitArmy;
/*     */ import aoc.kingdoms.lukasz.textures.Image;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ public class ButtonUnit3_2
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
/*     */   public Color colorBGOver;
/*  71 */   public int statW = 0;
/*     */ 
/*     */ 
/*     */   
/*     */   public ButtonUnit3_2(int unitTypeID, int armyID, int iPosX, int iPosY, int nWidth, boolean isClickable, boolean isResearched) {
/*  76 */     this.typeOfElement = MenuElement_Type.BUTTON;
/*     */     
/*  78 */     this.unitTypeID = unitTypeID;
/*  79 */     this.armyID = armyID;
/*     */     
/*  81 */     this.fontID = CFG.FONT_BOLD;
/*     */     
/*  83 */     setPosX(iPosX);
/*  84 */     setPosY(iPosY);
/*  85 */     setWidth(nWidth);
/*  86 */     setHeight(ImageManager.getImage(Images.unitsFrame).getHeight());
/*     */     
/*  88 */     setText(((ArmyManager.Data_Army)((ArrayList)ArmyManager.lArmy.get(unitTypeID)).get(armyID)).Name);
/*     */     
/*  90 */     this.sAttack = "" + ((ArmyManager.Data_Army)((ArrayList<ArmyManager.Data_Army>)ArmyManager.lArmy.get(unitTypeID)).get(armyID)).getAttack(Game.player.iCivID);
/*     */     
/*  92 */     Renderer.glyphLayout.setText(Renderer.fontMain.get(CFG.FONT_REGULAR), this.sAttack);
/*  93 */     this.iAttackWidth = (int)Renderer.glyphLayout.width;
/*     */     
/*  95 */     this.sDefense = "" + ((ArmyManager.Data_Army)((ArrayList<ArmyManager.Data_Army>)ArmyManager.lArmy.get(unitTypeID)).get(armyID)).getDefense(Game.player.iCivID);
/*     */     
/*  97 */     Renderer.glyphLayout.setText(Renderer.fontMain.get(CFG.FONT_REGULAR), this.sDefense);
/*  98 */     this.iDefenseWidth = (int)Renderer.glyphLayout.width;
/*     */     
/* 100 */     this.sRecruitmentTime = "" + ArmyManager.getRecruitmentTime(Game.player.iCivID, -1, unitTypeID, armyID);
/*     */     
/* 102 */     Renderer.glyphLayout.setText(Renderer.fontMain.get(CFG.FONT_REGULAR_SMALL), this.sRecruitmentTime);
/* 103 */     this.iRecruitmentTimeWidth = (int)Renderer.glyphLayout.width;
/* 104 */     this.iRecruitmentTimeHeight = (int)Renderer.glyphLayout.height;
/*     */     
/* 106 */     this.sSpeed = "" + ((ArmyManager.Data_Army)((ArrayList)ArmyManager.lArmy.get(unitTypeID)).get(armyID)).MovementSpeed;
/*     */     
/* 108 */     Renderer.glyphLayout.setText(Renderer.fontMain.get(CFG.FONT_REGULAR), this.sSpeed);
/* 109 */     this.iSpeedWidth = (int)Renderer.glyphLayout.width;
/* 110 */     this.iSpeedHeight = (int)Renderer.glyphLayout.height;
/*     */     
/* 112 */     this.sCost = "" + ArmyManager.getRecruitmentCost(Game.player.iCivID, -1, unitTypeID, armyID);
/*     */     
/* 114 */     Renderer.glyphLayout.setText(Renderer.fontMain.get(CFG.FONT_REGULAR_SMALL), this.sCost);
/* 115 */     this.iCostWidth = (int)Renderer.glyphLayout.width;
/* 116 */     this.iCostHeight = (int)Renderer.glyphLayout.height;
/*     */     
/* 118 */     this; iconScale = getImageScale(Images.attack);
/*     */ 
/*     */     
/* 121 */     timeIconWidth = (int)(ImageManager.getImage(Images.time).getWidth() * iconScale);
/* 122 */     timeIconHeight = (int)(ImageManager.getImage(Images.time).getHeight() * iconScale);
/* 123 */     goldIconWidth = (int)(ImageManager.getImage(Images.gold).getWidth() * iconScale);
/* 124 */     goldIconHeight = (int)(ImageManager.getImage(Images.gold).getHeight() * iconScale);
/*     */     
/* 126 */     float iconScale2 = Math.min(0.9F, getImageScale2(Images.attack));
/*     */     
/* 128 */     speedIconWidth = (int)(ImageManager.getImage(Images.movementSpeed).getWidth() * iconScale2);
/* 129 */     speedIconHeight = (int)(ImageManager.getImage(Images.movementSpeed).getHeight() * iconScale2);
/* 130 */     attackIconWidth = (int)(ImageManager.getImage(Images.attack).getWidth() * iconScale2);
/* 131 */     attackIconHeight = (int)(ImageManager.getImage(Images.attack).getHeight() * iconScale2);
/* 132 */     defenseIconWidth = (int)(ImageManager.getImage(Images.defense).getWidth() * iconScale2);
/* 133 */     defenseIconHeight = (int)(ImageManager.getImage(Images.defense).getHeight() * iconScale2);
/*     */ 
/*     */     
/* 136 */     this.maxIconWidth = Math.max(timeIconWidth, Math.max(goldIconWidth, speedIconWidth));
/*     */     
/* 138 */     this; iconAttackDefenseMaxWidth = Math.max(attackIconWidth, defenseIconWidth);
/*     */     
/* 140 */     this.statW = (getInnerWidth() - CFG.PADDING * 4) / 3;
/*     */     
/* 142 */     setClickable(isClickable);
/* 143 */     setVisible(true);
/*     */     
/* 145 */     if (isResearched) {
/* 146 */       this.colorBG = Colors.COLOR_GRADIENT_BG_BLUE;
/* 147 */       this.colorBGOver = Colors.COLOR_GRADIENT_OVER_BLUE;
/*     */     } else {
/* 149 */       this.colorBG = Colors.COLOR_GRADIENT_BG;
/* 150 */       this.colorBGOver = Colors.COLOR_GRADIENT_OVER;
/*     */     } 
/*     */     
/* 153 */     nWidth = ImageManager.getImage(Images.unitsFrame).getWidth() - CFG.PADDING * 2;
/*     */     
/* 155 */     int tWMax = 0;
/* 156 */     while (this.iTextWidth > nWidth && getText().length() > 5 && ++tWMax < 100) {
/* 157 */       setText(getText().substring(0, Math.max(1, getText().length() - 3)) + "..");
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {
/* 165 */     drawButtonBG(oSB, iTranslateX, iTranslateY, isActive);
/* 166 */     drawText(oSB, iTranslateX, iTranslateY, isActive);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/* 171 */   public static final Color COLOR_STATS = new Color(0.039215688F, 0.05882353F, 0.09803922F, 0.6F);
/*     */   
/*     */   protected void drawButtonBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 174 */     if (getIsHovered() || isActive || (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_RECRUIT_ARMY && Game.armyRecruit.unitID == this.unitTypeID && Game.armyRecruit.armyID == this.armyID)) {
/* 175 */       Renderer.drawBoxCornerEmpty(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight());
/*     */     }
/*     */     
/* 178 */     int iY = getPosY() + iTranslateY;
/* 179 */     int iH = getHeight();
/*     */     
/* 181 */     oSB.setColor(new Color(this.colorBG.r, this.colorBG.g, this.colorBG.b, 0.4F));
/* 182 */     Images.pix.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight());
/* 183 */     Images.pix.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getTitleHeight());
/* 184 */     oSB.setColor(new Color(this.colorBG.r, this.colorBG.g, this.colorBG.b, 0.3F));
/* 185 */     ImageManager.getImage(Images.gradientHorizontal).draw(oSB, getPosX() + getInnerPosX() + iTranslateX, iY, getInnerWidth(), iH);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 192 */     oSB.setColor(new Color(COLOR_STATS.r, COLOR_STATS.g, COLOR_STATS.b, 0.4F));
/* 193 */     ImageManager.getImage(Images.gradientHorizontal).draw(oSB, getPosX() + getInnerPosX() + iTranslateX, iY, getInnerWidth(), iH);
/* 194 */     ImageManager.getImage(Images.gradientHorizontal).draw(oSB, getPosX() + getInnerPosX() + iTranslateX, iY, getInnerWidth(), 1);
/* 195 */     ImageManager.getImage(Images.gradientHorizontal).draw(oSB, getPosX() + getInnerPosX() + iTranslateX, getPosY() + getHeight() - 1 + iTranslateY, getInnerWidth(), 1);
/* 196 */     ImageManager.getImage(Images.gradientHorizontal).draw(oSB, getPosX() + getInnerPosX() + iTranslateX, iY + getTitleHeight() - 1, getInnerWidth(), 1);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 205 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.3F));
/* 206 */     ImageManager.getImage(Images.gradientVertical).draw(oSB, getPosX() + getInnerPosX() + iTranslateX, iY, getInnerWidth(), CFG.PADDING);
/* 207 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.2F));
/* 208 */     ImageManager.getImage(Images.gradientVertical).draw(oSB, getPosX() + getInnerPosX() + iTranslateX, getPosY() + getHeight() - CFG.PADDING + iTranslateY, getInnerWidth(), CFG.PADDING, false, true);
/*     */ 
/*     */     
/* 211 */     oSB.setColor(new Color(this.colorBGOver.r, this.colorBGOver.g, this.colorBGOver.b, 0.75F));
/* 212 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getTitleHeight());
/*     */     
/* 214 */     oSB.setColor(new Color(this.colorBGOver.r, this.colorBGOver.g, this.colorBGOver.b, 0.75F));
/* 215 */     Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getTitleHeight());
/* 216 */     oSB.setColor(new Color(this.colorBGOver.r, this.colorBGOver.g, this.colorBGOver.b, 1.0F));
/* 217 */     ImageManager.getImage(Images.gradientHorizontal).draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getTitleHeight());
/* 218 */     ImageManager.getImage(Images.gradientHorizontal).draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), 1);
/*     */     
/* 220 */     oSB.setColor(new Color(this.colorBG.r, this.colorBG.g, this.colorBG.b, 0.2F));
/* 221 */     ImageManager.getImage(Images.gradientVertical).draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), CFG.PADDING);
/* 222 */     ImageManager.getImage(Images.gradientVertical).draw(oSB, getPosX() + iTranslateX, getPosY() + getTitleHeight() - CFG.PADDING + iTranslateY, getWidth(), CFG.PADDING, false, true);
/*     */     
/* 224 */     oSB.setColor(new Color(this.colorBG.r, this.colorBG.g, this.colorBG.b, 0.7F));
/* 225 */     Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), CFG.PADDING, false, true);
/* 226 */     Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + getTitleHeight() - CFG.PADDING + iTranslateY, getWidth(), CFG.PADDING);
/*     */ 
/*     */     
/* 229 */     if (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_RECRUIT_ARMY && Game.armyRecruit.unitID == this.unitTypeID && Game.armyRecruit.armyID == this.armyID) {
/* 230 */       oSB.setColor(new Color(Colors.HOVER_POSITIVE.r, Colors.HOVER_POSITIVE.g, Colors.HOVER_POSITIVE.b, 0.15F));
/* 231 */       ImageManager.getImage(Images.gradientVertical).draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getTitleHeight(), false, true);
/* 232 */       Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getTitleHeight());
/*     */     } 
/*     */     
/* 235 */     oSB.setColor(Color.WHITE);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 241 */     ((Image)ArmyManager.armyImages.get(((ArmyManager.Data_Army)((ArrayList)ArmyManager.lArmy.get(this.unitTypeID)).get(this.armyID)).ImageID)).draw(oSB, getPosX() + iTranslateX, iY, ImageManager.getImage(Images.unitsFrame).getWidth(), ImageManager.getImage(Images.unitsFrame).getHeight());
/*     */     
/* 243 */     oSB.setColor(Color.WHITE);
/* 244 */     ImageManager.getImage(Images.unitsFrame).draw(oSB, getPosX() + iTranslateX, iY);
/*     */     
/* 246 */     if (isActive) {
/* 247 */       Renderer.drawBoxLineFrame(oSB, getPosX() + iTranslateX, iY, ImageManager.getImage(Images.unitsFrame).getWidth(), ImageManager.getImage(Images.unitsFrame).getHeight(), Colors.COLOR_BOX_ACTIVE);
/* 248 */     } else if (getIsHovered()) {
/* 249 */       Renderer.drawBoxLineFrame(oSB, getPosX() + iTranslateX, iY, ImageManager.getImage(Images.unitsFrame).getWidth(), ImageManager.getImage(Images.unitsFrame).getHeight(), Colors.COLOR_BOX_HOVER);
/*     */     } 
/*     */   }
/*     */   
/*     */   protected void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 254 */     Renderer.drawTextWithShadow(oSB, this.fontID, getText(), getPosX() + ImageManager.getImage(Images.unitsFrame).getWidth() / 2 - this.iTextWidth / 2 + iTranslateX, getPosY() + getHeight() - this.iTextHeight - CFG.PADDING * 2 + iTranslateY, getColor(isActive));
/*     */     
/* 256 */     int centerY = getTitleHeight() + (getHeight() - getTitleHeight()) / 2;
/* 257 */     int timeY = getTitleHeight() / 2;
/*     */     
/* 259 */     ImageManager.getImage(Images.gold).draw(oSB, 
/* 260 */         getPosX() + getWidth() - CFG.PADDING * 2 - goldIconWidth + iTranslateX, 
/* 261 */         getPosY() + timeY - goldIconHeight / 2 + iTranslateY, goldIconWidth, goldIconHeight);
/*     */ 
/*     */     
/* 264 */     ImageManager.getImage(Images.time).draw(oSB, 
/* 265 */         getPosX() + getWidth() - CFG.PADDING * 5 - timeIconWidth - goldIconWidth - this.iCostWidth + iTranslateX, 
/* 266 */         getPosY() + timeY - timeIconHeight / 2 + iTranslateY, timeIconWidth, timeIconHeight);
/*     */ 
/*     */     
/* 269 */     Renderer.drawText(oSB, CFG.FONT_REGULAR_SMALL, this.sCost, getPosX() + getWidth() - CFG.PADDING * 3 - goldIconWidth - this.iCostWidth + iTranslateX, 
/* 270 */         getPosY() + timeY - this.iCostHeight / 2 + iTranslateY, Colors.HOVER_RIGHT2);
/*     */     
/* 272 */     Renderer.drawText(oSB, CFG.FONT_REGULAR_SMALL, this.sRecruitmentTime, getPosX() + getWidth() - CFG.PADDING * 6 - timeIconWidth - goldIconWidth - this.iCostWidth - this.iRecruitmentTimeWidth + iTranslateX, 
/* 273 */         getPosY() + timeY - this.iRecruitmentTimeHeight / 2 + iTranslateY, Colors.HOVER_RIGHT2);
/*     */ 
/*     */     
/* 276 */     int tH = getHeight() - getTitleHeight() - CFG.PADDING * 2;
/* 277 */     int textH = CFG.TEXT_HEIGHT + CFG.PADDING * 3;
/* 278 */     int tHInner = (tH - textH) / 2;
/*     */     
/* 280 */     oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, 0.5F));
/* 281 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + getInnerPosX() + CFG.PADDING + iTranslateX, getPosY() + getTitleHeight() + CFG.PADDING + iTranslateY, this.statW, tH, 1.0F);
/*     */     
/* 283 */     oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, 0.3F));
/* 284 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + getInnerPosX() + CFG.PADDING + iTranslateX, getPosY() + getHeight() - CFG.PADDING - textH + iTranslateY, this.statW, textH, 1.0F);
/*     */     
/* 286 */     oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, 0.5F));
/* 287 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + getInnerPosX() + CFG.PADDING * 2 + this.statW + iTranslateX, getPosY() + getTitleHeight() + CFG.PADDING + iTranslateY, this.statW, tH, 1.0F);
/*     */     
/* 289 */     oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, 0.3F));
/* 290 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + getInnerPosX() + CFG.PADDING * 2 + this.statW + iTranslateX, getPosY() + getHeight() - CFG.PADDING - textH + iTranslateY, this.statW, textH, 1.0F);
/*     */     
/* 292 */     oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, 0.5F));
/* 293 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + getInnerPosX() + CFG.PADDING * 3 + this.statW * 2 + iTranslateX, getPosY() + getTitleHeight() + CFG.PADDING + iTranslateY, this.statW, tH, 1.0F);
/*     */     
/* 295 */     oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, 0.3F));
/* 296 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + getInnerPosX() + CFG.PADDING * 3 + this.statW * 2 + iTranslateX, getPosY() + getHeight() - CFG.PADDING - textH + iTranslateY, this.statW, textH, 1.0F);
/*     */ 
/*     */ 
/*     */     
/* 300 */     ImageManager.getImage(Images.attack).draw(oSB, 
/* 301 */         getPosX() + getInnerPosX() + CFG.PADDING + this.statW / 2 - attackIconWidth / 2 + iTranslateX, 
/* 302 */         getPosY() + getTitleHeight() + CFG.PADDING + tHInner - attackIconHeight / 2 + iTranslateY, attackIconWidth, attackIconHeight);
/*     */ 
/*     */     
/* 305 */     Renderer.drawText(oSB, CFG.FONT_REGULAR, this.sAttack, getPosX() + getInnerPosX() + CFG.PADDING + this.statW / 2 - this.iAttackWidth / 2 + iTranslateX, 
/* 306 */         getPosY() + getHeight() - CFG.PADDING * 2 - CFG.PADDING / 2 - CFG.TEXT_HEIGHT / 2 - this.iSpeedHeight / 2 + iTranslateY, Colors.HOVER_LEFT2);
/*     */ 
/*     */     
/* 309 */     ImageManager.getImage(Images.defense).draw(oSB, 
/* 310 */         getPosX() + getInnerPosX() + CFG.PADDING * 2 + this.statW + this.statW / 2 - defenseIconWidth / 2 + iTranslateX, 
/* 311 */         getPosY() + getTitleHeight() + CFG.PADDING + tHInner - defenseIconHeight / 2 + iTranslateY, defenseIconWidth, defenseIconHeight);
/*     */ 
/*     */     
/* 314 */     Renderer.drawText(oSB, CFG.FONT_REGULAR, this.sDefense, getPosX() + getInnerPosX() + CFG.PADDING * 2 + this.statW + this.statW / 2 - this.iDefenseWidth / 2 + iTranslateX, 
/* 315 */         getPosY() + getHeight() - CFG.PADDING * 2 - CFG.PADDING / 2 - CFG.TEXT_HEIGHT / 2 - this.iSpeedHeight / 2 + iTranslateY, Colors.HOVER_LEFT2);
/*     */     
/* 317 */     ImageManager.getImage(Images.movementSpeed).draw(oSB, 
/* 318 */         getPosX() + getInnerPosX() + CFG.PADDING * 3 + this.statW * 2 + this.statW / 2 - speedIconWidth / 2 + iTranslateX, 
/* 319 */         getPosY() + getTitleHeight() + CFG.PADDING + tHInner - speedIconHeight / 2 + iTranslateY, speedIconWidth, speedIconHeight);
/*     */ 
/*     */     
/* 322 */     Renderer.drawText(oSB, CFG.FONT_REGULAR, this.sSpeed, 
/* 323 */         getPosX() + getInnerPosX() + CFG.PADDING * 3 + this.statW * 2 + this.statW / 2 - this.iSpeedWidth / 2 + iTranslateX, 
/* 324 */         getPosY() + getHeight() - CFG.PADDING * 2 - CFG.PADDING / 2 - CFG.TEXT_HEIGHT / 2 - this.iSpeedHeight / 2 + iTranslateY, Colors.HOVER_LEFT2);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getTitleHeight() {
/* 331 */     return CFG.TEXT_HEIGHT + CFG.PADDING * 5;
/*     */   }
/*     */   
/*     */   protected Color getColor(boolean isActive) {
/* 335 */     return Colors.getColorTopStatsHover(isActive, getIsHovered());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setText(String sText) {
/* 342 */     this.sText = sText;
/*     */     
/* 344 */     Renderer.glyphLayout.setText(Renderer.fontMain.get(this.fontID), getText());
/* 345 */     this.iTextWidth = (int)Renderer.glyphLayout.width;
/* 346 */     this.iTextHeight = (int)Renderer.glyphLayout.height;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getTextHeight() {
/* 351 */     return this.iTextHeight;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getText() {
/* 356 */     return this.sText;
/*     */   }
/*     */   
/*     */   public int getInnerPosX() {
/* 360 */     return ImageManager.getImage(Images.unitsFrame).getWidth();
/*     */   }
/*     */   
/*     */   public int getInnerWidth() {
/* 364 */     return getWidth() - ImageManager.getImage(Images.unitsFrame).getWidth();
/*     */   }
/*     */   
/*     */   private final float getImageScale(int iImageID) {
/* 368 */     return CFG.TEXT_HEIGHT / ImageManager.getImage(iImageID).getHeight();
/*     */   }
/*     */   
/*     */   public final float getImageScale2(int iImageID) {
/* 372 */     return (getHeight() - getTitleHeight() - CFG.PADDING * 5 - CFG.TEXT_HEIGHT) / ImageManager.getImage(iImageID).getHeight();
/*     */   }
/*     */ 
/*     */   
/*     */   public void buildElementHover() {
/* 377 */     List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 378 */     List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */     
/* 380 */     nData.add(new MenuElement_HoverElement_Type_TextTitle_BG_Center(((ArmyManager.Data_Army)((ArrayList)ArmyManager.lArmy.get(this.unitTypeID)).get(this.armyID)).Name, CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 381 */     nElements.add(new MenuElement_HoverElement(nData));
/* 382 */     nData.clear();
/*     */     
/* 384 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Attack") + ": ", "" + ((ArmyManager.Data_Army)((ArrayList<ArmyManager.Data_Army>)ArmyManager.lArmy.get(this.unitTypeID)).get(this.armyID)).getAttack(Game.player.iCivID), Images.attack, CFG.FONT_REGULAR_SMALL, Colors.HOVER_GOLD));
/* 385 */     nElements.add(new MenuElement_HoverElement(nData));
/* 386 */     nData.clear();
/*     */     
/* 388 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Defense") + ": ", "" + ((ArmyManager.Data_Army)((ArrayList<ArmyManager.Data_Army>)ArmyManager.lArmy.get(this.unitTypeID)).get(this.armyID)).getDefense(Game.player.iCivID), Images.defense, CFG.FONT_REGULAR_SMALL, Colors.HOVER_GOLD));
/* 389 */     nElements.add(new MenuElement_HoverElement(nData));
/* 390 */     nData.clear();
/*     */     
/* 392 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("MovementSpeed") + ": ", "" + ((ArmyManager.Data_Army)((ArrayList)ArmyManager.lArmy.get(this.unitTypeID)).get(this.armyID)).MovementSpeed, Images.movementSpeed, CFG.FONT_REGULAR_SMALL, Colors.HOVER_GOLD));
/* 393 */     nElements.add(new MenuElement_HoverElement(nData));
/* 394 */     nData.clear();
/*     */     
/* 396 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("AttackRange") + ": ", "" + ((ArmyManager.Data_Army)((ArrayList)ArmyManager.lArmy.get(this.unitTypeID)).get(this.armyID)).AttackRange, Images.attack, CFG.FONT_REGULAR_SMALL, Colors.HOVER_GOLD));
/* 397 */     nElements.add(new MenuElement_HoverElement(nData));
/* 398 */     nData.clear();
/*     */     
/* 400 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("SiegeAbility") + ": ", "" + CFG.getPrecision2(((ArmyManager.Data_Army)((ArrayList)ArmyManager.lArmy.get(this.unitTypeID)).get(this.armyID)).SiegeProgress, 100), Images.siege, CFG.FONT_REGULAR_SMALL, Colors.HOVER_GOLD));
/* 401 */     nElements.add(new MenuElement_HoverElement(nData));
/* 402 */     nData.clear();
/*     */     
/* 404 */     nData.add(new MenuElement_HoverElement_Type_Line());
/* 405 */     nElements.add(new MenuElement_HoverElement(nData));
/* 406 */     nData.clear();
/*     */     
/* 408 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("BattlePosition") + ": ", CFG.FONT_REGULAR_SMALL));
/* 409 */     nData.add(new MenuElement_HoverElement_Type_Text("" + ((((ArmyManager.Data_UnitTypes)ArmyManager.lUnitsTypes.get(this.unitTypeID)).Line == 0 || ((ArmyManager.Data_UnitTypes)ArmyManager.lUnitsTypes.get(this.unitTypeID)).Line == 1) ? Game.lang.get("FirstLine") : ((((ArmyManager.Data_UnitTypes)ArmyManager.lUnitsTypes.get(this.unitTypeID)).Line == 2) ? Game.lang.get("Support") : Game.lang.get("ThirdLine"))), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 410 */     nElements.add(new MenuElement_HoverElement(nData));
/* 411 */     nData.clear();
/*     */ 
/*     */     
/* 414 */     nData.add(new MenuElement_HoverElement_Type_Line());
/* 415 */     nElements.add(new MenuElement_HoverElement(nData));
/* 416 */     nData.clear();
/*     */     
/* 418 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Manpower") + ": ", CFG.FONT_REGULAR_SMALL));
/* 419 */     nData.add(new MenuElement_HoverElement_Type_Text("" + ((Game_Ages.Data_Ages)Game.gameAges.lAges.get(Game_Calendar.CURRENT_AGEID)).REGIMENT_SIZE, CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 420 */     nData.add(new MenuElement_HoverElement_Type_Image(Game_Calendar.IMG_MANPOWER, CFG.PADDING, 0));
/* 421 */     nElements.add(new MenuElement_HoverElement(nData));
/* 422 */     nData.clear();
/*     */     
/* 424 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("RecruitmentTime") + ": ", CFG.FONT_REGULAR_SMALL));
/* 425 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("XDays", ArmyManager.getRecruitmentTime(Game.player.iCivID, -1, this.unitTypeID, this.armyID)), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 426 */     nData.add(new MenuElement_HoverElement_Type_Image(Game_Calendar.IMG_MANPOWER_TIME, CFG.PADDING, 0));
/* 427 */     nElements.add(new MenuElement_HoverElement(nData));
/* 428 */     nData.clear();
/*     */     
/* 430 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("MaintenanceCost") + ": ", CFG.FONT_REGULAR_SMALL));
/* 431 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("XPerMonth", CFG.getPrecision2(((ArmyManager.Data_Army)((ArrayList)ArmyManager.lArmy.get(this.unitTypeID)).get(this.armyID)).MaintenanceCost, 100)), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 432 */     nData.add(new MenuElement_HoverElement_Type_Image(Images.armyMaintenance, CFG.PADDING, 0));
/* 433 */     nElements.add(new MenuElement_HoverElement(nData));
/* 434 */     nData.clear();
/*     */     
/* 436 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Cost") + ": ", CFG.FONT_REGULAR_SMALL));
/* 437 */     nData.add(new MenuElement_HoverElement_Type_Text("" + ArmyManager.getRecruitmentCost(Game.player.iCivID, -1, this.unitTypeID, this.armyID), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 438 */     nData.add(new MenuElement_HoverElement_Type_Image(Images.gold, CFG.PADDING, 0));
/* 439 */     nElements.add(new MenuElement_HoverElement(nData));
/* 440 */     nData.clear();
/*     */     
/* 442 */     if (((ArmyManager.Data_Army)((ArrayList)ArmyManager.lArmy.get(this.unitTypeID)).get(this.armyID)).RequiredTechID >= 0) {
/*     */       try {
/* 444 */         nData.add(new MenuElement_HoverElement_Type_Line());
/* 445 */         nElements.add(new MenuElement_HoverElement(nData));
/* 446 */         nData.clear();
/*     */         
/* 448 */         nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("RequiredTechnology") + ": ", CFG.FONT_REGULAR_SMALL));
/* 449 */         nData.add(new MenuElement_HoverElement_Type_Text("" + ((TechnologyTree.Technology)TechnologyTree.lTechnology.get(((ArmyManager.Data_Army)((ArrayList)ArmyManager.lArmy.get(this.unitTypeID)).get(this.armyID)).RequiredTechID)).Name, CFG.FONT_BOLD_SMALL, Colors.HOVER_RIGHT));
/* 450 */         nData.add(new MenuElement_HoverElement_Type_Image(Game_Calendar.IMG_TECHNOLOGY, CFG.PADDING, 0));
/* 451 */         nElements.add(new MenuElement_HoverElement(nData));
/* 452 */         nData.clear();
/* 453 */       } catch (Exception ex) {
/* 454 */         CFG.exceptionStack(ex);
/*     */       } 
/*     */     }
/*     */     
/* 458 */     this.menuElementHover = new MenuElement_Hover(nElements)
/*     */       {
/*     */         public int getMinPosX() {
/* 461 */           return InGame_RecruitArmy.HOVER_POSX;
/*     */         }
/*     */       };
/*     */   }
/*     */ 
/*     */   
/*     */   public int getValue1() {
/* 468 */     return this.unitTypeID;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getValue2() {
/* 473 */     return this.armyID;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\button\ButtonUnit3_2.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */