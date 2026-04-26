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
/*     */ public class ButtonUnit_02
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
/*     */   public ButtonUnit_02(int unitTypeID, int armyID, int iPosX, int iPosY, int nWidth, boolean isClickable) {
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
/*  83 */     setHeight(ImageManager.getImage(Images.unitsFrame).getHeight());
/*     */     
/*  85 */     setText(((ArmyManager.Data_Army)((ArrayList)ArmyManager.lArmy.get(unitTypeID)).get(armyID)).Name);
/*     */     
/*  87 */     this.sAttack = "" + ((ArmyManager.Data_Army)((ArrayList<ArmyManager.Data_Army>)ArmyManager.lArmy.get(unitTypeID)).get(armyID)).getAttack(Game.player.iCivID);
/*     */     
/*  89 */     Renderer.glyphLayout.setText(Renderer.fontMain.get(CFG.FONT_REGULAR), this.sAttack);
/*  90 */     this.iAttackWidth = (int)Renderer.glyphLayout.width;
/*     */     
/*  92 */     this.sDefense = "" + ((ArmyManager.Data_Army)((ArrayList<ArmyManager.Data_Army>)ArmyManager.lArmy.get(unitTypeID)).get(armyID)).getDefense(Game.player.iCivID);
/*     */     
/*  94 */     Renderer.glyphLayout.setText(Renderer.fontMain.get(CFG.FONT_REGULAR), this.sDefense);
/*  95 */     this.iDefenseWidth = (int)Renderer.glyphLayout.width;
/*     */     
/*  97 */     this.sRecruitmentTime = "" + ArmyManager.getRecruitmentTime(Game.player.iCivID, -1, unitTypeID, armyID);
/*     */     
/*  99 */     Renderer.glyphLayout.setText(Renderer.fontMain.get(CFG.FONT_REGULAR_SMALL), this.sRecruitmentTime);
/* 100 */     this.iRecruitmentTimeWidth = (int)Renderer.glyphLayout.width;
/* 101 */     this.iRecruitmentTimeHeight = (int)Renderer.glyphLayout.height;
/*     */     
/* 103 */     this.sSpeed = "" + ((ArmyManager.Data_Army)((ArrayList)ArmyManager.lArmy.get(unitTypeID)).get(armyID)).MovementSpeed;
/*     */     
/* 105 */     Renderer.glyphLayout.setText(Renderer.fontMain.get(CFG.FONT_REGULAR_SMALL), this.sSpeed);
/* 106 */     this.iSpeedWidth = (int)Renderer.glyphLayout.width;
/* 107 */     this.iSpeedHeight = (int)Renderer.glyphLayout.height;
/*     */     
/* 109 */     this.sCost = "" + ArmyManager.getRecruitmentCost(Game.player.iCivID, -1, unitTypeID, armyID);
/*     */     
/* 111 */     Renderer.glyphLayout.setText(Renderer.fontMain.get(CFG.FONT_REGULAR_SMALL), this.sCost);
/* 112 */     this.iCostWidth = (int)Renderer.glyphLayout.width;
/* 113 */     this.iCostHeight = (int)Renderer.glyphLayout.height;
/*     */     
/* 115 */     this.statH = (getHeight() - CFG.PADDING * 4) / 3;
/*     */     
/* 117 */     this; iconScale = Math.min(0.9F, getImageScale(Images.attack));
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
/* 132 */     this; iconAttackDefenseMaxWidth = Math.max(attackIconWidth, defenseIconWidth);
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
/*     */   protected void drawButtonBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 159 */     if (getIsHovered() || isActive || (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_RECRUIT_ARMY && Game.armyRecruit.unitID == this.unitTypeID && Game.armyRecruit.armyID == this.armyID)) {
/* 160 */       Renderer.drawBoxCornerEmpty(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight());
/*     */     }
/*     */     
/* 163 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_BG_BLUE.r, Colors.COLOR_GRADIENT_BG_BLUE.g, Colors.COLOR_GRADIENT_BG_BLUE.b, 0.4F));
/* 164 */     Images.pix.draw(oSB, getPosX() + getInnerPosX() + iTranslateX, getPosY() + iTranslateY, getInnerWidth(), getHeight());
/* 165 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_BG_BLUE.r, Colors.COLOR_GRADIENT_BG_BLUE.g, Colors.COLOR_GRADIENT_BG_BLUE.b, 0.3F));
/* 166 */     ImageManager.getImage(Images.gradientHorizontal).draw(oSB, getPosX() + getInnerPosX() + iTranslateX, getPosY() + iTranslateY, getInnerWidth(), getHeight());
/*     */ 
/*     */     
/* 169 */     oSB.setColor(new Color(COLOR_STATS.r, COLOR_STATS.g, COLOR_STATS.b, 0.4F));
/* 170 */     ImageManager.getImage(Images.gradientHorizontal).draw(oSB, getPosX() + getInnerPosX() + iTranslateX, getPosY() + iTranslateY, getInnerWidth(), getHeight());
/* 171 */     ImageManager.getImage(Images.gradientHorizontal).draw(oSB, getPosX() + getInnerPosX() + iTranslateX, getPosY() + iTranslateY, getInnerWidth(), 1);
/* 172 */     ImageManager.getImage(Images.gradientHorizontal).draw(oSB, getPosX() + getInnerPosX() + iTranslateX, getPosY() + getHeight() - 1 + iTranslateY, getInnerWidth(), 1);
/*     */     
/* 174 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_BG_BLUE.r, Colors.COLOR_GRADIENT_BG_BLUE.g, Colors.COLOR_GRADIENT_BG_BLUE.b, 0.5F));
/* 175 */     ImageManager.getImage(Images.gradientHorizontal).draw(oSB, getPosX() + getInnerPosX() + iTranslateX, getPosY() + iTranslateY, getInnerWidth(), 1);
/* 176 */     ImageManager.getImage(Images.gradientHorizontal).draw(oSB, getPosX() + getInnerPosX() + iTranslateX, getPosY() + getHeight() - 1 + iTranslateY, getInnerWidth(), 1);
/*     */     
/* 178 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.3F));
/* 179 */     ImageManager.getImage(Images.gradientVertical).draw(oSB, getPosX() + getInnerPosX() + iTranslateX, getPosY() + iTranslateY, getInnerWidth(), CFG.PADDING);
/* 180 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.2F));
/* 181 */     ImageManager.getImage(Images.gradientVertical).draw(oSB, getPosX() + getInnerPosX() + iTranslateX, getPosY() + getHeight() - CFG.PADDING + iTranslateY, getInnerWidth(), CFG.PADDING, false, true);
/*     */ 
/*     */     
/* 184 */     if (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_RECRUIT_ARMY && Game.armyRecruit.unitID == this.unitTypeID && Game.armyRecruit.armyID == this.armyID) {
/* 185 */       oSB.setColor(new Color(Colors.HOVER_POSITIVE.r, Colors.HOVER_POSITIVE.g, Colors.HOVER_POSITIVE.b, 0.15F));
/* 186 */       ImageManager.getImage(Images.gradientVertical).draw(oSB, getPosX() + getInnerPosX() + iTranslateX, getPosY() + iTranslateY, getInnerWidth(), getHeight(), false, true);
/*     */     } 
/*     */     
/* 189 */     oSB.setColor(Color.WHITE);
/*     */     
/* 191 */     if (!getClickable()) {
/* 192 */       oSB.setColor(1.0F, 1.0F, 1.0F, 0.45F);
/*     */     }
/*     */     
/* 195 */     ((Image)ArmyManager.armyImages.get(((ArmyManager.Data_Army)((ArrayList)ArmyManager.lArmy.get(this.unitTypeID)).get(this.armyID)).ImageID)).draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, ImageManager.getImage(Images.unitsFrame).getWidth(), ImageManager.getImage(Images.unitsFrame).getHeight());
/*     */     
/* 197 */     oSB.setColor(Color.WHITE);
/* 198 */     ImageManager.getImage(Images.unitsFrame).draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY);
/*     */     
/* 200 */     if (isActive) {
/* 201 */       Renderer.drawBoxLineFrame(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, ImageManager.getImage(Images.unitsFrame).getWidth(), ImageManager.getImage(Images.unitsFrame).getHeight(), Colors.COLOR_BOX_ACTIVE);
/* 202 */     } else if (getIsHovered()) {
/* 203 */       Renderer.drawBoxLineFrame(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, ImageManager.getImage(Images.unitsFrame).getWidth(), ImageManager.getImage(Images.unitsFrame).getHeight(), Colors.COLOR_BOX_HOVER);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 209 */     Renderer.drawTextWithShadow(oSB, this.fontID, getText(), getPosX() + ImageManager.getImage(Images.unitsFrame).getWidth() / 2 - this.iTextWidth / 2 + iTranslateX, getPosY() + getHeight() - this.iTextHeight - CFG.PADDING * 2 + iTranslateY, getColor(isActive));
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
/* 220 */     int centerY = getHeight() / 2;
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
/* 241 */     oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, 0.5F));
/* 242 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + getInnerPosX() + CFG.PADDING + iTranslateX, getPosY() + CFG.PADDING + iTranslateY, getInnerWidth() - CFG.PADDING * 2, this.statH, 1.0F);
/*     */     
/* 244 */     oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, 0.3F));
/* 245 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + getInnerPosX() + CFG.PADDING + iTranslateX, getPosY() + CFG.PADDING + iTranslateY, this.maxIconWidth + CFG.PADDING * 2, this.statH, 1.0F);
/*     */     
/* 247 */     oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, 0.5F));
/* 248 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + getInnerPosX() + CFG.PADDING + iTranslateX, getPosY() + CFG.PADDING * 2 + this.statH + iTranslateY, getInnerWidth() - CFG.PADDING * 2, this.statH, 1.0F);
/*     */     
/* 250 */     oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, 0.3F));
/* 251 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + getInnerPosX() + CFG.PADDING + iTranslateX, getPosY() + CFG.PADDING * 2 + this.statH + iTranslateY, this.maxIconWidth + CFG.PADDING * 2, this.statH, 1.0F);
/*     */     
/* 253 */     oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, 0.5F));
/* 254 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + getInnerPosX() + CFG.PADDING + iTranslateX, getPosY() + CFG.PADDING * 3 + this.statH * 2 + iTranslateY, getInnerWidth() - CFG.PADDING * 2, this.statH, 1.0F);
/*     */     
/* 256 */     oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, 0.3F));
/* 257 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + getInnerPosX() + CFG.PADDING + iTranslateX, getPosY() + CFG.PADDING * 3 + this.statH * 2 + iTranslateY, this.maxIconWidth + CFG.PADDING * 2, this.statH, 1.0F);
/*     */ 
/*     */     
/* 260 */     ImageManager.getImage(Images.attack).draw(oSB, 
/* 261 */         getPosX() + getInnerPosX() + CFG.PADDING * 2 + this.maxIconWidth / 2 - attackIconWidth / 2 + iTranslateX, 
/* 262 */         getPosY() + CFG.PADDING + this.statH / 2 - attackIconHeight / 2 + iTranslateY, attackIconWidth, attackIconHeight);
/*     */ 
/*     */     
/* 265 */     Renderer.drawText(oSB, CFG.FONT_REGULAR, this.sAttack, getPosX() + getInnerPosX() + CFG.PADDING * 2 + this.maxIconWidth + (getInnerWidth() - CFG.PADDING * 4 - this.maxIconWidth) / 2 - this.iAttackWidth / 2 + iTranslateX, 
/* 266 */         getPosY() + CFG.PADDING * 2 + this.statH / 2 - this.iCostHeight + iTranslateY, Colors.HOVER_LEFT2);
/*     */     
/* 268 */     ImageManager.getImage(Images.defense).draw(oSB, 
/* 269 */         getPosX() + getInnerPosX() + CFG.PADDING * 2 + this.maxIconWidth / 2 - defenseIconWidth / 2 + iTranslateX, 
/* 270 */         getPosY() + CFG.PADDING * 2 + this.statH + this.statH / 2 - defenseIconHeight / 2 + iTranslateY, defenseIconWidth, defenseIconHeight);
/*     */ 
/*     */     
/* 273 */     Renderer.drawText(oSB, CFG.FONT_REGULAR, this.sDefense, getPosX() + getInnerPosX() + CFG.PADDING * 2 + this.maxIconWidth + (getInnerWidth() - CFG.PADDING * 4 - this.maxIconWidth) / 2 - this.iDefenseWidth / 2 + iTranslateX, 
/* 274 */         getPosY() + CFG.PADDING * 3 + this.statH + this.statH / 2 - this.iCostHeight + iTranslateY, Colors.HOVER_LEFT2);
/*     */     
/* 276 */     ImageManager.getImage(Images.gold).draw(oSB, 
/* 277 */         getPosX() + getInnerPosX() + CFG.PADDING * 2 + this.maxIconWidth / 2 - goldIconWidth / 2 + iTranslateX, 
/* 278 */         getPosY() + CFG.PADDING * 3 + this.statH * 2 + this.statH / 2 - goldIconHeight / 2 + iTranslateY, goldIconWidth, goldIconHeight);
/*     */ 
/*     */     
/* 281 */     Renderer.drawText(oSB, CFG.FONT_REGULAR, this.sCost, getPosX() + getInnerPosX() + CFG.PADDING * 2 + this.maxIconWidth + (getInnerWidth() - CFG.PADDING * 4 - this.maxIconWidth) / 2 - this.iCostWidth / 2 + iTranslateX, 
/* 282 */         getPosY() + CFG.PADDING * 4 + this.statH * 2 + this.statH / 2 - this.iCostHeight + iTranslateY, Colors.HOVER_LEFT2);
/*     */   }
/*     */   
/*     */   public int getTitleHeight() {
/* 286 */     return CFG.TEXT_HEIGHT + CFG.PADDING * 4;
/*     */   }
/*     */   
/*     */   protected Color getColor(boolean isActive) {
/* 290 */     return Colors.getColorTopStats3(isActive, getIsHovered());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setText(String sText) {
/* 297 */     this.sText = sText;
/*     */     
/* 299 */     Renderer.glyphLayout.setText(Renderer.fontMain.get(this.fontID), getText());
/* 300 */     this.iTextWidth = (int)Renderer.glyphLayout.width;
/* 301 */     this.iTextHeight = (int)Renderer.glyphLayout.height;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getTextHeight() {
/* 306 */     return this.iTextHeight;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getText() {
/* 311 */     return this.sText;
/*     */   }
/*     */   
/*     */   public int getInnerPosX() {
/* 315 */     return ImageManager.getImage(Images.unitsFrame).getWidth();
/*     */   }
/*     */   
/*     */   public int getInnerWidth() {
/* 319 */     return getWidth() - ImageManager.getImage(Images.unitsFrame).getWidth();
/*     */   }
/*     */   
/*     */   private final float getImageScale(int iImageID) {
/* 323 */     return (this.statH - CFG.PADDING * 2) / ImageManager.getImage(iImageID).getHeight();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void buildElementHover() {
/* 329 */     List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 330 */     List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */     
/* 332 */     nData.add(new MenuElement_HoverElement_Type_TextTitle_BG_Center(((ArmyManager.Data_Army)((ArrayList)ArmyManager.lArmy.get(this.unitTypeID)).get(this.armyID)).Name, CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 333 */     nElements.add(new MenuElement_HoverElement(nData));
/* 334 */     nData.clear();
/*     */     
/* 336 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Attack") + ": ", "" + ((ArmyManager.Data_Army)((ArrayList<ArmyManager.Data_Army>)ArmyManager.lArmy.get(this.unitTypeID)).get(this.armyID)).getAttack(Game.player.iCivID), Images.attack, CFG.FONT_REGULAR_SMALL, Colors.HOVER_GOLD));
/* 337 */     nElements.add(new MenuElement_HoverElement(nData));
/* 338 */     nData.clear();
/*     */     
/* 340 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Defense") + ": ", "" + ((ArmyManager.Data_Army)((ArrayList<ArmyManager.Data_Army>)ArmyManager.lArmy.get(this.unitTypeID)).get(this.armyID)).getDefense(Game.player.iCivID), Images.defense, CFG.FONT_REGULAR_SMALL, Colors.HOVER_GOLD));
/* 341 */     nElements.add(new MenuElement_HoverElement(nData));
/* 342 */     nData.clear();
/*     */     
/* 344 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("MovementSpeed") + ": ", "" + ((ArmyManager.Data_Army)((ArrayList)ArmyManager.lArmy.get(this.unitTypeID)).get(this.armyID)).MovementSpeed, Images.movementSpeed, CFG.FONT_REGULAR_SMALL, Colors.HOVER_GOLD));
/* 345 */     nElements.add(new MenuElement_HoverElement(nData));
/* 346 */     nData.clear();
/*     */     
/* 348 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("AttackRange") + ": ", "" + ((ArmyManager.Data_Army)((ArrayList)ArmyManager.lArmy.get(this.unitTypeID)).get(this.armyID)).AttackRange, Images.attack, CFG.FONT_REGULAR_SMALL, Colors.HOVER_GOLD));
/* 349 */     nElements.add(new MenuElement_HoverElement(nData));
/* 350 */     nData.clear();
/*     */     
/* 352 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("SiegeAbility") + ": ", "" + CFG.getPrecision2(((ArmyManager.Data_Army)((ArrayList)ArmyManager.lArmy.get(this.unitTypeID)).get(this.armyID)).SiegeProgress, 100), Images.siege, CFG.FONT_REGULAR_SMALL, Colors.HOVER_GOLD));
/* 353 */     nElements.add(new MenuElement_HoverElement(nData));
/* 354 */     nData.clear();
/*     */     
/* 356 */     nData.add(new MenuElement_HoverElement_Type_Line());
/* 357 */     nElements.add(new MenuElement_HoverElement(nData));
/* 358 */     nData.clear();
/*     */     
/* 360 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("BattlePosition") + ": ", CFG.FONT_REGULAR_SMALL));
/* 361 */     nData.add(new MenuElement_HoverElement_Type_Text("" + ((((ArmyManager.Data_UnitTypes)ArmyManager.lUnitsTypes.get(this.unitTypeID)).Line == 0 || ((ArmyManager.Data_UnitTypes)ArmyManager.lUnitsTypes.get(this.unitTypeID)).Line == 1) ? Game.lang.get("FirstLine") : ((((ArmyManager.Data_UnitTypes)ArmyManager.lUnitsTypes.get(this.unitTypeID)).Line == 2) ? Game.lang.get("Support") : Game.lang.get("ThirdLine"))), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 362 */     nElements.add(new MenuElement_HoverElement(nData));
/* 363 */     nData.clear();
/*     */ 
/*     */     
/* 366 */     nData.add(new MenuElement_HoverElement_Type_Line());
/* 367 */     nElements.add(new MenuElement_HoverElement(nData));
/* 368 */     nData.clear();
/*     */     
/* 370 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Manpower") + ": ", CFG.FONT_REGULAR_SMALL));
/* 371 */     nData.add(new MenuElement_HoverElement_Type_Text("" + ((Game_Ages.Data_Ages)Game.gameAges.lAges.get(Game_Calendar.CURRENT_AGEID)).REGIMENT_SIZE, CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 372 */     nData.add(new MenuElement_HoverElement_Type_Image(Game_Calendar.IMG_MANPOWER, CFG.PADDING, 0));
/* 373 */     nElements.add(new MenuElement_HoverElement(nData));
/* 374 */     nData.clear();
/*     */     
/* 376 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("RecruitmentTime") + ": ", CFG.FONT_REGULAR_SMALL));
/* 377 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("XDays", ArmyManager.getRecruitmentTime(Game.player.iCivID, -1, this.unitTypeID, this.armyID)), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 378 */     nData.add(new MenuElement_HoverElement_Type_Image(Game_Calendar.IMG_MANPOWER_TIME, CFG.PADDING, 0));
/* 379 */     nElements.add(new MenuElement_HoverElement(nData));
/* 380 */     nData.clear();
/*     */     
/* 382 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("MaintenanceCost") + ": ", CFG.FONT_REGULAR_SMALL));
/* 383 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("XPerMonth", CFG.getPrecision2(((ArmyManager.Data_Army)((ArrayList)ArmyManager.lArmy.get(this.unitTypeID)).get(this.armyID)).MaintenanceCost, 100)), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 384 */     nData.add(new MenuElement_HoverElement_Type_Image(Images.armyMaintenance, CFG.PADDING, 0));
/* 385 */     nElements.add(new MenuElement_HoverElement(nData));
/* 386 */     nData.clear();
/*     */     
/* 388 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Cost") + ": ", CFG.FONT_REGULAR_SMALL));
/* 389 */     nData.add(new MenuElement_HoverElement_Type_Text("" + ArmyManager.getRecruitmentCost(Game.player.iCivID, -1, this.unitTypeID, this.armyID), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 390 */     nData.add(new MenuElement_HoverElement_Type_Image(Images.gold, CFG.PADDING, 0));
/* 391 */     nElements.add(new MenuElement_HoverElement(nData));
/* 392 */     nData.clear();
/*     */     
/* 394 */     if (((ArmyManager.Data_Army)((ArrayList)ArmyManager.lArmy.get(this.unitTypeID)).get(this.armyID)).RequiredTechID >= 0) {
/*     */       try {
/* 396 */         nData.add(new MenuElement_HoverElement_Type_Line());
/* 397 */         nElements.add(new MenuElement_HoverElement(nData));
/* 398 */         nData.clear();
/*     */         
/* 400 */         nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("RequiredTechnology") + ": ", CFG.FONT_REGULAR_SMALL));
/* 401 */         nData.add(new MenuElement_HoverElement_Type_Text("" + ((TechnologyTree.Technology)TechnologyTree.lTechnology.get(((ArmyManager.Data_Army)((ArrayList)ArmyManager.lArmy.get(this.unitTypeID)).get(this.armyID)).RequiredTechID)).Name, CFG.FONT_BOLD_SMALL, Colors.HOVER_RIGHT));
/* 402 */         nData.add(new MenuElement_HoverElement_Type_Image(Game_Calendar.IMG_TECHNOLOGY, CFG.PADDING, 0));
/* 403 */         nElements.add(new MenuElement_HoverElement(nData));
/* 404 */         nData.clear();
/* 405 */       } catch (Exception ex) {
/* 406 */         CFG.exceptionStack(ex);
/*     */       } 
/*     */     }
/*     */     
/* 410 */     this.menuElementHover = new MenuElement_Hover(nElements)
/*     */       {
/*     */         public int getMinPosX() {
/* 413 */           return InGame_RecruitArmy.HOVER_POSX;
/*     */         }
/*     */       };
/*     */   }
/*     */ 
/*     */   
/*     */   public int getValue1() {
/* 420 */     return this.unitTypeID;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getValue2() {
/* 425 */     return this.armyID;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\button\ButtonUnit_02.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */