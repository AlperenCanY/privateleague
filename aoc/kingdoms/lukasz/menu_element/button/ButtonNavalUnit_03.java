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
/*     */ public class ButtonNavalUnit_03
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
/*  66 */   public int maxIconWidth = 0; public static int timeIconHeight; public static int goldIconWidth; public static int goldIconHeight; public static int speedIconWidth;
/*     */   public static int speedIconHeight;
/*  68 */   public int statH = 0;
/*     */ 
/*     */ 
/*     */   
/*     */   public ButtonNavalUnit_03(int unitTypeID, int armyID, int iPosX, int iPosY, int nWidth, boolean isClickable) {
/*  73 */     this.typeOfElement = MenuElement_Type.BUTTON;
/*     */     
/*  75 */     this.unitTypeID = unitTypeID;
/*  76 */     this.armyID = armyID;
/*     */     
/*  78 */     this.fontID = CFG.FONT_BOLD;
/*     */     
/*  80 */     setPosX(iPosX);
/*  81 */     setPosY(iPosY);
/*  82 */     setWidth(nWidth);
/*  83 */     setHeight(ImageManager.getImage(Images.unitsFrame).getHeight() + getPaddingIMG() * 2);
/*     */     
/*  85 */     setText(((NavalArmyManager.Data_Army)((ArrayList)NavalArmyManager.lArmy.get(unitTypeID)).get(armyID)).Name);
/*     */     
/*  87 */     this.sAttack = "" + ((NavalArmyManager.Data_Army)((ArrayList<NavalArmyManager.Data_Army>)NavalArmyManager.lArmy.get(unitTypeID)).get(armyID)).getAttack(Game.player.iCivID);
/*     */     
/*  89 */     Renderer.glyphLayout.setText(Renderer.fontMain.get(CFG.FONT_REGULAR), this.sAttack);
/*  90 */     this.iAttackWidth = (int)Renderer.glyphLayout.width;
/*     */     
/*  92 */     this.sDefense = "" + ((NavalArmyManager.Data_Army)((ArrayList<NavalArmyManager.Data_Army>)NavalArmyManager.lArmy.get(unitTypeID)).get(armyID)).getDefense(Game.player.iCivID);
/*     */     
/*  94 */     Renderer.glyphLayout.setText(Renderer.fontMain.get(CFG.FONT_REGULAR), this.sDefense);
/*  95 */     this.iDefenseWidth = (int)Renderer.glyphLayout.width;
/*     */     
/*  97 */     this.sRecruitmentTime = "" + NavalArmyManager.getRecruitmentTime(Game.player.iCivID, -1, unitTypeID, armyID);
/*     */     
/*  99 */     Renderer.glyphLayout.setText(Renderer.fontMain.get(CFG.FONT_REGULAR_SMALL), this.sRecruitmentTime);
/* 100 */     this.iRecruitmentTimeWidth = (int)Renderer.glyphLayout.width;
/* 101 */     this.iRecruitmentTimeHeight = (int)Renderer.glyphLayout.height;
/*     */     
/* 103 */     this.sSpeed = "" + ((NavalArmyManager.Data_Army)((ArrayList)NavalArmyManager.lArmy.get(unitTypeID)).get(armyID)).MovementSpeed;
/*     */     
/* 105 */     Renderer.glyphLayout.setText(Renderer.fontMain.get(CFG.FONT_REGULAR_SMALL), this.sSpeed);
/* 106 */     this.iSpeedWidth = (int)Renderer.glyphLayout.width;
/* 107 */     this.iSpeedHeight = (int)Renderer.glyphLayout.height;
/*     */     
/* 109 */     this.sCost = "" + NavalArmyManager.getRecruitmentCost(Game.player.iCivID, -1, unitTypeID, armyID);
/*     */     
/* 111 */     Renderer.glyphLayout.setText(Renderer.fontMain.get(CFG.FONT_REGULAR_SMALL), this.sCost);
/* 112 */     this.iCostWidth = (int)Renderer.glyphLayout.width;
/* 113 */     this.iCostHeight = (int)Renderer.glyphLayout.height;
/*     */     
/* 115 */     this.statH = (getHeight() - CFG.PADDING * 4) / 3;
/*     */     
/* 117 */     iconScale = Math.min(0.9F, getImageScale(Images.attack));
/*     */     
/* 119 */     attackIconWidth = (int)(ImageManager.getImage(Images.attack).getWidth() * iconScale);
/* 120 */     attackIconHeight = (int)(ImageManager.getImage(Images.attack).getHeight() * iconScale);
/* 121 */     defenseIconWidth = (int)(ImageManager.getImage(Images.defense).getWidth() * iconScale);
/* 122 */     defenseIconHeight = (int)(ImageManager.getImage(Images.defense).getHeight() * iconScale);
/* 123 */     timeIconWidth = (int)(ImageManager.getImage(Images.time).getWidth() * iconScale);
/* 124 */     timeIconHeight = (int)(ImageManager.getImage(Images.time).getHeight() * iconScale);
/* 125 */     goldIconWidth = (int)(ImageManager.getImage(Images.gold).getWidth() * iconScale);
/* 126 */     goldIconHeight = (int)(ImageManager.getImage(Images.gold).getHeight() * iconScale);
/* 127 */     speedIconWidth = (int)(ImageManager.getImage(Images.movementSpeed).getWidth() * iconScale);
/* 128 */     speedIconHeight = (int)(ImageManager.getImage(Images.movementSpeed).getHeight() * iconScale);
/*     */     
/* 130 */     this.maxIconWidth = Math.max(attackIconWidth, Math.max(goldIconWidth, defenseIconWidth));
/*     */     
/* 132 */     iconAttackDefenseMaxWidth = Math.max(attackIconWidth, defenseIconWidth);
/*     */     
/* 134 */     setClickable(isClickable);
/* 135 */     setVisible(true);
/*     */ 
/*     */     
/* 138 */     nWidth = ImageManager.getImage(Images.unitsFrame).getWidth() - CFG.PADDING * 2;
/*     */     
/* 140 */     int tWMax = 0;
/* 141 */     while (this.iTextWidth > nWidth && getText().length() > 5 && ++tWMax < 100) {
/* 142 */       setText(getText().substring(0, Math.max(1, getText().length() - 3)) + "..");
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {
/* 150 */     drawButtonBG(oSB, iTranslateX, iTranslateY, isActive);
/* 151 */     drawText(oSB, iTranslateX, iTranslateY, isActive);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/* 156 */   public static final Color COLOR_STATS = new Color(0.039215688F, 0.05882353F, 0.09803922F, 0.6F);
/*     */   
/*     */   public static int getTopH() {
/* 159 */     return ImageManager.getImage(Images.unitsFrame).getHeight() + getPaddingIMG() * 2;
/*     */   }
/*     */   
/*     */   public static int getPaddingIMG() {
/* 163 */     return CFG.PADDING;
/*     */   }
/*     */   
/*     */   protected void drawButtonBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 167 */     if (getIsHovered() || isActive || (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_RECRUIT_ARMY && Game.armyRecruit.unitID == this.unitTypeID && Game.armyRecruit.armyID == this.armyID)) {
/* 168 */       Renderer.drawBoxCornerEmpty(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight());
/*     */       
/* 170 */       oSB.setColor(new Color(Colors.COLOR_NOTIFICATION_BG.r, Colors.COLOR_NOTIFICATION_BG.g, Colors.COLOR_NOTIFICATION_BG.b, (getIsHovered() || isActive) ? 0.5F : 0.25F));
/* 171 */       Images.pix.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight());
/*     */     } else {
/*     */       
/* 174 */       oSB.setColor(new Color(Colors.COLOR_NOTIFICATION_BG.r, Colors.COLOR_NOTIFICATION_BG.g, Colors.COLOR_NOTIFICATION_BG.b, (getIsHovered() || isActive) ? 0.5F : 0.25F));
/* 175 */       Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), 1.0F);
/*     */     } 
/*     */ 
/*     */     
/* 179 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_BG_BLUE.r, Colors.COLOR_GRADIENT_BG_BLUE.g, Colors.COLOR_GRADIENT_BG_BLUE.b, (getIsHovered() || isActive) ? 1.0F : 0.75F));
/* 180 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + iTranslateX, getPosY() + iTranslateY, ImageManager.getImage(Images.unitsFrame).getWidth(), getTopH(), 1.0F);
/* 181 */     oSB.setColor(Color.WHITE);
/*     */     
/* 183 */     oSB.setColor(new Color(Colors.COLOR_NOTIFICATION_OVER.r, Colors.COLOR_NOTIFICATION_OVER.g, Colors.COLOR_NOTIFICATION_OVER.b, 0.3F));
/* 184 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight());
/*     */     
/* 186 */     oSB.setColor(new Color(Colors.COLOR_NOTIFICATION_OVER.r, Colors.COLOR_NOTIFICATION_OVER.g, Colors.COLOR_NOTIFICATION_OVER.b, 0.35F));
/* 187 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight());
/*     */     
/* 189 */     oSB.setColor(new Color(Colors.COLOR_NOTIFICATION_OVER.r, Colors.COLOR_NOTIFICATION_OVER.g, Colors.COLOR_NOTIFICATION_OVER.b, 0.3F));
/* 190 */     Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight());
/*     */ 
/*     */     
/* 193 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.25F));
/* 194 */     Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), CFG.PADDING * 2, false, true);
/* 195 */     Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - CFG.PADDING * 2 + iTranslateY, getWidth(), CFG.PADDING * 2);
/*     */     
/* 197 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.25F));
/* 198 */     Renderer.drawBox(oSB, Images.statsRectBGBorder, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), 1.0F);
/*     */     
/* 200 */     oSB.setColor(new Color(Colors.COLOR_NOTIFICATION_BG.r, Colors.COLOR_NOTIFICATION_BG.g, Colors.COLOR_NOTIFICATION_BG.b, 0.25F));
/* 201 */     Renderer.drawBox(oSB, Images.statsRectBGBorder, getPosX() - 1 + iTranslateX, getPosY() - 1 + iTranslateY, getWidth() + 2, getHeight() + 2, 1.0F);
/*     */ 
/*     */     
/* 204 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.5F));
/* 205 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - 1 + iTranslateY, getWidth(), 1);
/* 206 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), 1);
/*     */     
/* 208 */     oSB.setColor(new Color(Colors.COLOR_NOTIFICATION_OVER.r, Colors.COLOR_NOTIFICATION_OVER.g, Colors.COLOR_NOTIFICATION_OVER.b, 0.85F));
/* 209 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - 2 + iTranslateY, getWidth(), 1);
/* 210 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + 1 + iTranslateY, getWidth(), 1);
/*     */ 
/*     */     
/* 213 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.55F));
/* 214 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - 1 + iTranslateY, getWidth(), 1);
/* 215 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), 1);
/*     */     
/* 217 */     oSB.setColor(new Color(Colors.COLOR_NOTIFICATION_OVER.r, Colors.COLOR_NOTIFICATION_OVER.g, Colors.COLOR_NOTIFICATION_OVER.b, 0.9F));
/* 218 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - 2 + iTranslateY, getWidth(), 1);
/* 219 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + 1 + iTranslateY, getWidth(), 1);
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
/*     */ 
/*     */     
/* 247 */     oSB.setColor(Color.WHITE);
/*     */     
/* 249 */     if (!getClickable()) {
/* 250 */       oSB.setColor(1.0F, 1.0F, 1.0F, 0.45F);
/*     */     }
/*     */     
/* 253 */     NavalArmyManager.ensureImagesLoaded();
/*     */     
/* 253 */     ((Image)NavalArmyManager.armyImages.get(((NavalArmyManager.Data_Army)((ArrayList)NavalArmyManager.lArmy.get(this.unitTypeID)).get(this.armyID)).ImageID)).draw(oSB, getPosX() + iTranslateX, getPosY() + getPaddingIMG() + iTranslateY, ImageManager.getImage(Images.unitsFrame).getWidth(), ImageManager.getImage(Images.unitsFrame).getHeight());
/*     */     
/* 255 */     oSB.setColor(Color.WHITE);
/* 256 */     ImageManager.getImage(Images.unitsFrame).draw(oSB, getPosX() + iTranslateX, getPosY() + getPaddingIMG() + iTranslateY);
/*     */     
/* 258 */     if (isActive) {
/* 259 */       Renderer.drawBoxLineFrame(oSB, getPosX() + iTranslateX, getPosY() + getPaddingIMG() + iTranslateY, ImageManager.getImage(Images.unitsFrame).getWidth(), ImageManager.getImage(Images.unitsFrame).getHeight(), Colors.COLOR_BOX_ACTIVE);
/* 260 */     } else if (getIsHovered()) {
/* 261 */       Renderer.drawBoxLineFrame(oSB, getPosX() + iTranslateX, getPosY() + getPaddingIMG() + iTranslateY, ImageManager.getImage(Images.unitsFrame).getWidth(), ImageManager.getImage(Images.unitsFrame).getHeight(), Colors.COLOR_BOX_HOVER);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 267 */     Renderer.drawTextWithShadow(oSB, this.fontID, getText(), getPosX() + ImageManager.getImage(Images.unitsFrame).getWidth() / 2 - this.iTextWidth / 2 - getPaddingIMG() + iTranslateX, getPosY() + getHeight() - this.iTextHeight - CFG.PADDING * 2 + iTranslateY, getColor(isActive));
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
/* 278 */     int centerY = getHeight() / 2;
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
/* 299 */     oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, 0.5F));
/* 300 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + getInnerPosX() + CFG.PADDING + iTranslateX, getPosY() + CFG.PADDING + iTranslateY, getInnerWidth() - CFG.PADDING * 2, this.statH, 1.0F);
/*     */     
/* 302 */     oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, 0.3F));
/* 303 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + getInnerPosX() + CFG.PADDING + iTranslateX, getPosY() + CFG.PADDING + iTranslateY, this.maxIconWidth + CFG.PADDING * 2, this.statH, 1.0F);
/*     */     
/* 305 */     oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, 0.5F));
/* 306 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + getInnerPosX() + CFG.PADDING + iTranslateX, getPosY() + CFG.PADDING * 2 + this.statH + iTranslateY, getInnerWidth() - CFG.PADDING * 2, this.statH, 1.0F);
/*     */     
/* 308 */     oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, 0.3F));
/* 309 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + getInnerPosX() + CFG.PADDING + iTranslateX, getPosY() + CFG.PADDING * 2 + this.statH + iTranslateY, this.maxIconWidth + CFG.PADDING * 2, this.statH, 1.0F);
/*     */     
/* 311 */     oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, 0.5F));
/* 312 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + getInnerPosX() + CFG.PADDING + iTranslateX, getPosY() + CFG.PADDING * 3 + this.statH * 2 + iTranslateY, getInnerWidth() - CFG.PADDING * 2, this.statH, 1.0F);
/*     */     
/* 314 */     oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, 0.3F));
/* 315 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + getInnerPosX() + CFG.PADDING + iTranslateX, getPosY() + CFG.PADDING * 3 + this.statH * 2 + iTranslateY, this.maxIconWidth + CFG.PADDING * 2, this.statH, 1.0F);
/*     */ 
/*     */     
/* 318 */     ImageManager.getImage(Images.attack).draw(oSB, 
/* 319 */         getPosX() + getInnerPosX() + CFG.PADDING * 2 + this.maxIconWidth / 2 - attackIconWidth / 2 + iTranslateX, 
/* 320 */         getPosY() + CFG.PADDING + this.statH / 2 - attackIconHeight / 2 + iTranslateY, attackIconWidth, attackIconHeight);
/*     */ 
/*     */     
/* 323 */     Renderer.drawText(oSB, CFG.FONT_REGULAR, this.sAttack, getPosX() + getInnerPosX() + CFG.PADDING * 2 + this.maxIconWidth + (getInnerWidth() - CFG.PADDING * 4 - this.maxIconWidth) / 2 - this.iAttackWidth / 2 + iTranslateX, 
/* 324 */         getPosY() + CFG.PADDING * 2 + this.statH / 2 - this.iCostHeight + iTranslateY, Colors.HOVER_LEFT2);
/*     */     
/* 326 */     ImageManager.getImage(Images.defense).draw(oSB, 
/* 327 */         getPosX() + getInnerPosX() + CFG.PADDING * 2 + this.maxIconWidth / 2 - defenseIconWidth / 2 + iTranslateX, 
/* 328 */         getPosY() + CFG.PADDING * 2 + this.statH + this.statH / 2 - defenseIconHeight / 2 + iTranslateY, defenseIconWidth, defenseIconHeight);
/*     */ 
/*     */     
/* 331 */     Renderer.drawText(oSB, CFG.FONT_REGULAR, this.sDefense, getPosX() + getInnerPosX() + CFG.PADDING * 2 + this.maxIconWidth + (getInnerWidth() - CFG.PADDING * 4 - this.maxIconWidth) / 2 - this.iDefenseWidth / 2 + iTranslateX, 
/* 332 */         getPosY() + CFG.PADDING * 3 + this.statH + this.statH / 2 - this.iCostHeight + iTranslateY, Colors.HOVER_LEFT2);
/*     */     
/* 334 */     ImageManager.getImage(Images.gold).draw(oSB, 
/* 335 */         getPosX() + getInnerPosX() + CFG.PADDING * 2 + this.maxIconWidth / 2 - goldIconWidth / 2 + iTranslateX, 
/* 336 */         getPosY() + CFG.PADDING * 3 + this.statH * 2 + this.statH / 2 - goldIconHeight / 2 + iTranslateY, goldIconWidth, goldIconHeight);
/*     */ 
/*     */     
/* 339 */     Renderer.drawText(oSB, CFG.FONT_REGULAR, this.sCost, getPosX() + getInnerPosX() + CFG.PADDING * 2 + this.maxIconWidth + (getInnerWidth() - CFG.PADDING * 4 - this.maxIconWidth) / 2 - this.iCostWidth / 2 + iTranslateX, 
/* 340 */         getPosY() + CFG.PADDING * 4 + this.statH * 2 + this.statH / 2 - this.iCostHeight + iTranslateY, Colors.HOVER_LEFT2);
/*     */   }
/*     */   
/*     */   public int getTitleHeight() {
/* 344 */     return CFG.TEXT_HEIGHT + CFG.PADDING * 4;
/*     */   }
/*     */   
/*     */   protected Color getColor(boolean isActive) {
/* 348 */     return Colors.getColorTopStats3(isActive, getIsHovered());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setText(String sText) {
/* 355 */     this.sText = sText;
/*     */     
/* 357 */     Renderer.glyphLayout.setText(Renderer.fontMain.get(this.fontID), getText());
/* 358 */     this.iTextWidth = (int)Renderer.glyphLayout.width;
/* 359 */     this.iTextHeight = (int)Renderer.glyphLayout.height;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getTextHeight() {
/* 364 */     return this.iTextHeight;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getText() {
/* 369 */     return this.sText;
/*     */   }
/*     */   
/*     */   public int getInnerPosX() {
/* 373 */     return ImageManager.getImage(Images.unitsFrame).getWidth();
/*     */   }
/*     */   
/*     */   public int getInnerWidth() {
/* 377 */     return getWidth() - ImageManager.getImage(Images.unitsFrame).getWidth();
/*     */   }
/*     */   
/*     */   private final float getImageScale(int iImageID) {
/* 381 */     return (this.statH - CFG.PADDING * 2) / ImageManager.getImage(iImageID).getHeight();
/*     */   }
/*     */ 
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


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\button\ButtonUnit_03.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */
