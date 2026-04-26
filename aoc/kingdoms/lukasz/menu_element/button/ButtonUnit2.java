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
/*     */ public class ButtonUnit2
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
/*  66 */   public int maxIconWidth = 0;
/*     */   
/*     */   public static int timeIconHeight;
/*     */   
/*     */   public static int goldIconWidth;
/*     */   public static int goldIconHeight;
/*     */   
/*     */   public ButtonUnit2(int unitTypeID, int armyID, int iPosX, int iPosY, int nWidth, boolean isClickable, boolean isResearched) {
/*  74 */     this.typeOfElement = MenuElement_Type.BUTTON;
/*     */     
/*  76 */     this.unitTypeID = unitTypeID;
/*  77 */     this.armyID = armyID;
/*     */     
/*  79 */     this.fontID = CFG.FONT_REGULAR;
/*     */     
/*  81 */     setPosX(iPosX);
/*  82 */     setPosY(iPosY);
/*  83 */     setWidth(nWidth);
/*  84 */     setHeight(ImageManager.getImage(Images.unitsFrame).getHeight() + getTitleHeight());
/*     */     
/*  86 */     setText(((ArmyManager.Data_Army)((ArrayList)ArmyManager.lArmy.get(unitTypeID)).get(armyID)).Name);
/*     */     
/*  88 */     this.sAttack = "" + ((ArmyManager.Data_Army)((ArrayList<ArmyManager.Data_Army>)ArmyManager.lArmy.get(unitTypeID)).get(armyID)).getAttack(Game.player.iCivID);
/*     */     
/*  90 */     Renderer.glyphLayout.setText(Renderer.fontMain.get(CFG.FONT_REGULAR), "999");
/*  91 */     this.iAttackWidth = (int)Renderer.glyphLayout.width;
/*     */     
/*  93 */     this.sDefense = "" + ((ArmyManager.Data_Army)((ArrayList<ArmyManager.Data_Army>)ArmyManager.lArmy.get(unitTypeID)).get(armyID)).getDefense(Game.player.iCivID);
/*     */     
/*  95 */     Renderer.glyphLayout.setText(Renderer.fontMain.get(CFG.FONT_REGULAR), "999");
/*  96 */     this.iDefenseWidth = (int)Renderer.glyphLayout.width;
/*     */     
/*  98 */     this.sRecruitmentTime = "" + ArmyManager.getRecruitmentTime(Game.player.iCivID, -1, unitTypeID, armyID);
/*     */     
/* 100 */     Renderer.glyphLayout.setText(Renderer.fontMain.get(CFG.FONT_REGULAR_SMALL), this.sRecruitmentTime);
/* 101 */     this.iRecruitmentTimeWidth = (int)Renderer.glyphLayout.width;
/* 102 */     this.iRecruitmentTimeHeight = (int)Renderer.glyphLayout.height;
/*     */     
/* 104 */     this.sSpeed = "" + ((ArmyManager.Data_Army)((ArrayList)ArmyManager.lArmy.get(unitTypeID)).get(armyID)).MovementSpeed;
/*     */     
/* 106 */     Renderer.glyphLayout.setText(Renderer.fontMain.get(CFG.FONT_REGULAR), this.sSpeed);
/* 107 */     this.iSpeedWidth = (int)Renderer.glyphLayout.width;
/* 108 */     this.iSpeedHeight = (int)Renderer.glyphLayout.height;
/*     */     
/* 110 */     this.sCost = "" + ArmyManager.getRecruitmentCost(Game.player.iCivID, -1, unitTypeID, armyID);
/*     */     
/* 112 */     Renderer.glyphLayout.setText(Renderer.fontMain.get(CFG.FONT_REGULAR_SMALL), this.sCost);
/* 113 */     this.iCostWidth = (int)Renderer.glyphLayout.width;
/* 114 */     this.iCostHeight = (int)Renderer.glyphLayout.height;
/*     */     
/* 116 */     this; iconScale = getImageScale(Images.attack);
/*     */     
/* 118 */     attackIconWidth = (int)(ImageManager.getImage(Images.attack).getWidth() * iconScale);
/* 119 */     attackIconHeight = (int)(ImageManager.getImage(Images.attack).getHeight() * iconScale);
/* 120 */     defenseIconWidth = (int)(ImageManager.getImage(Images.defense).getWidth() * iconScale);
/* 121 */     defenseIconHeight = (int)(ImageManager.getImage(Images.defense).getHeight() * iconScale);
/* 122 */     timeIconWidth = (int)(ImageManager.getImage(Images.time).getWidth() * iconScale);
/* 123 */     timeIconHeight = (int)(ImageManager.getImage(Images.time).getHeight() * iconScale);
/* 124 */     goldIconWidth = (int)(ImageManager.getImage(Images.gold).getWidth() * iconScale);
/* 125 */     goldIconHeight = (int)(ImageManager.getImage(Images.gold).getHeight() * iconScale);
/* 126 */     speedIconWidth = (int)(ImageManager.getImage(Images.movementSpeed).getWidth() * iconScale);
/* 127 */     speedIconHeight = (int)(ImageManager.getImage(Images.movementSpeed).getHeight() * iconScale);
/*     */     
/* 129 */     this.maxIconWidth = Math.max(timeIconWidth, Math.max(goldIconWidth, speedIconWidth));
/*     */     
/* 131 */     this; iconAttackDefenseMaxWidth = Math.max(attackIconWidth, defenseIconWidth);
/*     */     
/* 133 */     setClickable(isClickable);
/* 134 */     setVisible(true);
/*     */     
/* 136 */     if (isResearched) {
/* 137 */       this.colorBG = Colors.COLOR_GRADIENT_BG_BLUE;
/* 138 */       this.colorBGOver = Colors.COLOR_GRADIENT_OVER_BLUE;
/*     */     } else {
/* 140 */       this.colorBG = Colors.COLOR_GRADIENT_BG;
/* 141 */       this.colorBGOver = Colors.COLOR_GRADIENT_OVER;
/*     */     } 
/*     */     
/* 144 */     nWidth = nWidth - CFG.PADDING * 7 - timeIconWidth - goldIconWidth - this.iCostWidth - this.iRecruitmentTimeWidth;
/*     */     
/* 146 */     int tWMax = 0;
/* 147 */     while (this.iTextWidth > nWidth && getText().length() > 5 && ++tWMax < 100)
/* 148 */       setText(getText().substring(0, Math.max(1, getText().length() - 3)) + ".."); 
/*     */   }
/*     */   public static int speedIconWidth;
/*     */   public static int speedIconHeight;
/*     */   public Color colorBG;
/*     */   public Color colorBGOver;
/*     */   
/*     */   public final void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {
/* 156 */     drawButtonBG(oSB, iTranslateX, iTranslateY, isActive);
/* 157 */     drawText(oSB, iTranslateX, iTranslateY, isActive);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/* 162 */   public static final Color COLOR_STATS = new Color(0.039215688F, 0.05882353F, 0.09803922F, 0.6F);
/*     */   
/*     */   protected void drawButtonBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 165 */     if (getIsHovered() || isActive || (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_RECRUIT_ARMY && Game.armyRecruit.unitID == this.unitTypeID && Game.armyRecruit.armyID == this.armyID)) {
/* 166 */       Renderer.drawBoxCornerEmpty(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight());
/*     */     }
/*     */     
/* 169 */     int iY = getPosY() + getTitleHeight() + iTranslateY;
/* 170 */     int iH = getHeight() - getTitleHeight();
/*     */     
/* 172 */     oSB.setColor(new Color(this.colorBG.r, this.colorBG.g, this.colorBG.b, 0.4F));
/* 173 */     Images.pix.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight());
/* 174 */     Images.pix.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getTitleHeight());
/* 175 */     oSB.setColor(new Color(this.colorBG.r, this.colorBG.g, this.colorBG.b, 0.3F));
/* 176 */     ImageManager.getImage(Images.gradientHorizontal).draw(oSB, getPosX() + getInnerPosX() + iTranslateX, iY, getInnerWidth(), iH);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 183 */     oSB.setColor(new Color(COLOR_STATS.r, COLOR_STATS.g, COLOR_STATS.b, 0.4F));
/* 184 */     ImageManager.getImage(Images.gradientHorizontal).draw(oSB, getPosX() + getInnerPosX() + iTranslateX, iY, getInnerWidth(), iH);
/* 185 */     ImageManager.getImage(Images.gradientHorizontal).draw(oSB, getPosX() + getInnerPosX() + iTranslateX, iY, getInnerWidth(), 1);
/* 186 */     ImageManager.getImage(Images.gradientHorizontal).draw(oSB, getPosX() + getInnerPosX() + iTranslateX, getPosY() + getHeight() - 1 + iTranslateY, getInnerWidth(), 1);
/* 187 */     ImageManager.getImage(Images.gradientHorizontal).draw(oSB, getPosX() + getInnerPosX() + iTranslateX, iY + getTitleHeight() - 1, getInnerWidth(), 1);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 196 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.3F));
/* 197 */     ImageManager.getImage(Images.gradientVertical).draw(oSB, getPosX() + getInnerPosX() + iTranslateX, iY, getInnerWidth(), CFG.PADDING);
/* 198 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.2F));
/* 199 */     ImageManager.getImage(Images.gradientVertical).draw(oSB, getPosX() + getInnerPosX() + iTranslateX, getPosY() + getHeight() - CFG.PADDING + iTranslateY, getInnerWidth(), CFG.PADDING, false, true);
/*     */ 
/*     */     
/* 202 */     oSB.setColor(new Color(this.colorBGOver.r, this.colorBGOver.g, this.colorBGOver.b, 0.75F));
/* 203 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getTitleHeight());
/*     */     
/* 205 */     oSB.setColor(new Color(this.colorBGOver.r, this.colorBGOver.g, this.colorBGOver.b, 0.75F));
/* 206 */     Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getTitleHeight());
/* 207 */     oSB.setColor(new Color(this.colorBGOver.r, this.colorBGOver.g, this.colorBGOver.b, 1.0F));
/* 208 */     ImageManager.getImage(Images.gradientHorizontal).draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getTitleHeight());
/* 209 */     ImageManager.getImage(Images.gradientHorizontal).draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), 1);
/*     */     
/* 211 */     oSB.setColor(new Color(this.colorBG.r, this.colorBG.g, this.colorBG.b, 0.2F));
/* 212 */     ImageManager.getImage(Images.gradientVertical).draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), CFG.PADDING);
/* 213 */     ImageManager.getImage(Images.gradientVertical).draw(oSB, getPosX() + iTranslateX, getPosY() + getTitleHeight() - CFG.PADDING + iTranslateY, getWidth(), CFG.PADDING, false, true);
/*     */     
/* 215 */     oSB.setColor(new Color(this.colorBG.r, this.colorBG.g, this.colorBG.b, 0.7F));
/* 216 */     Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), CFG.PADDING, false, true);
/* 217 */     Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + getTitleHeight() - CFG.PADDING + iTranslateY, getWidth(), CFG.PADDING);
/*     */ 
/*     */     
/* 220 */     if (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_RECRUIT_ARMY && Game.armyRecruit.unitID == this.unitTypeID && Game.armyRecruit.armyID == this.armyID) {
/* 221 */       oSB.setColor(new Color(Colors.HOVER_POSITIVE.r, Colors.HOVER_POSITIVE.g, Colors.HOVER_POSITIVE.b, 0.15F));
/* 222 */       ImageManager.getImage(Images.gradientVertical).draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getTitleHeight(), false, true);
/* 223 */       Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getTitleHeight());
/*     */     } 
/*     */     
/* 226 */     oSB.setColor(Color.WHITE);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 232 */     ((Image)ArmyManager.armyImages.get(((ArmyManager.Data_Army)((ArrayList)ArmyManager.lArmy.get(this.unitTypeID)).get(this.armyID)).ImageID)).draw(oSB, getPosX() + iTranslateX, iY, ImageManager.getImage(Images.unitsFrame).getWidth(), ImageManager.getImage(Images.unitsFrame).getHeight());
/*     */     
/* 234 */     oSB.setColor(Color.WHITE);
/* 235 */     ImageManager.getImage(Images.unitsFrame).draw(oSB, getPosX() + iTranslateX, iY);
/*     */     
/* 237 */     if (isActive) {
/* 238 */       Renderer.drawBoxLineFrame(oSB, getPosX() + iTranslateX, iY, ImageManager.getImage(Images.unitsFrame).getWidth(), ImageManager.getImage(Images.unitsFrame).getHeight(), Colors.COLOR_BOX_ACTIVE);
/* 239 */     } else if (getIsHovered()) {
/* 240 */       Renderer.drawBoxLineFrame(oSB, getPosX() + iTranslateX, iY, ImageManager.getImage(Images.unitsFrame).getWidth(), ImageManager.getImage(Images.unitsFrame).getHeight(), Colors.COLOR_BOX_HOVER);
/*     */     } 
/*     */   }
/*     */   
/*     */   protected void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 245 */     Renderer.drawTextWithShadow(oSB, this.fontID, getText(), getPosX() + CFG.PADDING * 2 + iTranslateX, getPosY() + getTitleHeight() / 2 - getTextHeight() / 2 + iTranslateY, getColor(isActive));
/*     */     
/* 247 */     int centerY = getTitleHeight() + (getHeight() - getTitleHeight()) / 2;
/* 248 */     int timeY = getTitleHeight() / 2;
/*     */     
/* 250 */     ImageManager.getImage(Images.gold).draw(oSB, 
/* 251 */         getPosX() + getWidth() - CFG.PADDING * 2 - goldIconWidth + iTranslateX, 
/* 252 */         getPosY() + timeY - goldIconHeight / 2 + iTranslateY, goldIconWidth, goldIconHeight);
/*     */ 
/*     */     
/* 255 */     ImageManager.getImage(Images.time).draw(oSB, 
/* 256 */         getPosX() + getWidth() - CFG.PADDING * 5 - timeIconWidth - goldIconWidth - this.iCostWidth + iTranslateX, 
/* 257 */         getPosY() + timeY - timeIconHeight / 2 + iTranslateY, timeIconWidth, timeIconHeight);
/*     */ 
/*     */     
/* 260 */     Renderer.drawText(oSB, CFG.FONT_REGULAR_SMALL, this.sCost, getPosX() + getWidth() - CFG.PADDING * 3 - goldIconWidth - this.iCostWidth + iTranslateX, 
/* 261 */         getPosY() + timeY - this.iCostHeight / 2 + iTranslateY, Colors.HOVER_RIGHT2);
/*     */     
/* 263 */     Renderer.drawText(oSB, CFG.FONT_REGULAR_SMALL, this.sRecruitmentTime, getPosX() + getWidth() - CFG.PADDING * 6 - timeIconWidth - goldIconWidth - this.iCostWidth - this.iRecruitmentTimeWidth + iTranslateX, 
/* 264 */         getPosY() + timeY - this.iRecruitmentTimeHeight / 2 + iTranslateY, Colors.HOVER_RIGHT2);
/*     */     
/* 266 */     ImageManager.getImage(Images.movementSpeed).draw(oSB, 
/* 267 */         getPosX() + getInnerPosX() + CFG.PADDING * 10 + iconAttackDefenseMaxWidth + this.iAttackWidth + (iconAttackDefenseMaxWidth - defenseIconWidth) / 2 + iconAttackDefenseMaxWidth + this.iDefenseWidth + (iconAttackDefenseMaxWidth - speedIconWidth) / 2 + iTranslateX, 
/* 268 */         getPosY() + centerY - speedIconHeight / 2 + iTranslateY, speedIconWidth, speedIconHeight);
/*     */ 
/*     */     
/* 271 */     Renderer.drawText(oSB, CFG.FONT_REGULAR, this.sSpeed, 
/* 272 */         getPosX() + getInnerPosX() + CFG.PADDING * 12 + iconAttackDefenseMaxWidth + this.iAttackWidth + (iconAttackDefenseMaxWidth - defenseIconWidth) / 2 + iconAttackDefenseMaxWidth + this.iDefenseWidth + (iconAttackDefenseMaxWidth - speedIconWidth) / 2 + speedIconWidth + iTranslateX, 
/* 273 */         getPosY() + centerY - CFG.TEXT_HEIGHT / 2 + iTranslateY, Colors.HOVER_LEFT2);
/*     */     
/* 275 */     ImageManager.getImage(Images.attack).draw(oSB, 
/* 276 */         getPosX() + getInnerPosX() + CFG.PADDING * 4 + (iconAttackDefenseMaxWidth - attackIconWidth) / 2 + iTranslateX, 
/* 277 */         getPosY() + centerY - attackIconHeight / 2 + iTranslateY, attackIconWidth, attackIconHeight);
/*     */ 
/*     */     
/* 280 */     Renderer.drawText(oSB, CFG.FONT_REGULAR, this.sAttack, getPosX() + getInnerPosX() + CFG.PADDING * 6 + iconAttackDefenseMaxWidth + iTranslateX, 
/* 281 */         getPosY() + centerY - CFG.TEXT_HEIGHT / 2 + iTranslateY, Colors.HOVER_LEFT2);
/*     */     
/* 283 */     ImageManager.getImage(Images.defense).draw(oSB, 
/* 284 */         getPosX() + getInnerPosX() + CFG.PADDING * 7 + iconAttackDefenseMaxWidth + this.iAttackWidth + (iconAttackDefenseMaxWidth - defenseIconWidth) / 2 + iTranslateX, 
/* 285 */         getPosY() + centerY - attackIconHeight / 2 + iTranslateY, defenseIconWidth, defenseIconHeight);
/*     */ 
/*     */     
/* 288 */     Renderer.drawText(oSB, CFG.FONT_REGULAR, this.sDefense, getPosX() + getInnerPosX() + CFG.PADDING * 9 + iconAttackDefenseMaxWidth * 2 + this.iAttackWidth + iTranslateX, 
/* 289 */         getPosY() + centerY - CFG.TEXT_HEIGHT / 2 + iTranslateY, Colors.HOVER_LEFT2);
/*     */   }
/*     */   
/*     */   public int getTitleHeight() {
/* 293 */     return CFG.TEXT_HEIGHT + CFG.PADDING * 5;
/*     */   }
/*     */   
/*     */   protected Color getColor(boolean isActive) {
/* 297 */     return Colors.getColorTopStatsHover(isActive, getIsHovered());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setText(String sText) {
/* 304 */     this.sText = sText;
/*     */     
/* 306 */     Renderer.glyphLayout.setText(Renderer.fontMain.get(this.fontID), getText());
/* 307 */     this.iTextWidth = (int)Renderer.glyphLayout.width;
/* 308 */     this.iTextHeight = (int)Renderer.glyphLayout.height;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getTextHeight() {
/* 313 */     return this.iTextHeight;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getText() {
/* 318 */     return this.sText;
/*     */   }
/*     */   
/*     */   public int getInnerPosX() {
/* 322 */     return ImageManager.getImage(Images.unitsFrame).getWidth();
/*     */   }
/*     */   
/*     */   public int getInnerWidth() {
/* 326 */     return getWidth() - ImageManager.getImage(Images.unitsFrame).getWidth();
/*     */   }
/*     */   
/*     */   private final float getImageScale(int iImageID) {
/* 330 */     return CFG.TEXT_HEIGHT / ImageManager.getImage(iImageID).getHeight();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void buildElementHover() {
/* 336 */     List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 337 */     List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */     
/* 339 */     nData.add(new MenuElement_HoverElement_Type_TextTitle_BG_Center(((ArmyManager.Data_Army)((ArrayList)ArmyManager.lArmy.get(this.unitTypeID)).get(this.armyID)).Name, CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 340 */     nElements.add(new MenuElement_HoverElement(nData));
/* 341 */     nData.clear();
/*     */     
/* 343 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Attack") + ": ", "" + ((ArmyManager.Data_Army)((ArrayList<ArmyManager.Data_Army>)ArmyManager.lArmy.get(this.unitTypeID)).get(this.armyID)).getAttack(Game.player.iCivID), Images.attack, CFG.FONT_REGULAR_SMALL, Colors.HOVER_GOLD));
/* 344 */     nElements.add(new MenuElement_HoverElement(nData));
/* 345 */     nData.clear();
/*     */     
/* 347 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Defense") + ": ", "" + ((ArmyManager.Data_Army)((ArrayList<ArmyManager.Data_Army>)ArmyManager.lArmy.get(this.unitTypeID)).get(this.armyID)).getDefense(Game.player.iCivID), Images.defense, CFG.FONT_REGULAR_SMALL, Colors.HOVER_GOLD));
/* 348 */     nElements.add(new MenuElement_HoverElement(nData));
/* 349 */     nData.clear();
/*     */     
/* 351 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("MovementSpeed") + ": ", "" + ((ArmyManager.Data_Army)((ArrayList)ArmyManager.lArmy.get(this.unitTypeID)).get(this.armyID)).MovementSpeed, Images.movementSpeed, CFG.FONT_REGULAR_SMALL, Colors.HOVER_GOLD));
/* 352 */     nElements.add(new MenuElement_HoverElement(nData));
/* 353 */     nData.clear();
/*     */     
/* 355 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("AttackRange") + ": ", "" + ((ArmyManager.Data_Army)((ArrayList)ArmyManager.lArmy.get(this.unitTypeID)).get(this.armyID)).AttackRange, Images.attack, CFG.FONT_REGULAR_SMALL, Colors.HOVER_GOLD));
/* 356 */     nElements.add(new MenuElement_HoverElement(nData));
/* 357 */     nData.clear();
/*     */     
/* 359 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("SiegeAbility") + ": ", "" + CFG.getPrecision2(((ArmyManager.Data_Army)((ArrayList)ArmyManager.lArmy.get(this.unitTypeID)).get(this.armyID)).SiegeProgress, 100), Images.siege, CFG.FONT_REGULAR_SMALL, Colors.HOVER_GOLD));
/* 360 */     nElements.add(new MenuElement_HoverElement(nData));
/* 361 */     nData.clear();
/*     */     
/* 363 */     nData.add(new MenuElement_HoverElement_Type_Line());
/* 364 */     nElements.add(new MenuElement_HoverElement(nData));
/* 365 */     nData.clear();
/*     */     
/* 367 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("BattlePosition") + ": ", CFG.FONT_REGULAR_SMALL));
/* 368 */     nData.add(new MenuElement_HoverElement_Type_Text("" + ((((ArmyManager.Data_UnitTypes)ArmyManager.lUnitsTypes.get(this.unitTypeID)).Line == 0 || ((ArmyManager.Data_UnitTypes)ArmyManager.lUnitsTypes.get(this.unitTypeID)).Line == 1) ? Game.lang.get("FirstLine") : ((((ArmyManager.Data_UnitTypes)ArmyManager.lUnitsTypes.get(this.unitTypeID)).Line == 2) ? Game.lang.get("Support") : Game.lang.get("ThirdLine"))), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 369 */     nElements.add(new MenuElement_HoverElement(nData));
/* 370 */     nData.clear();
/*     */ 
/*     */     
/* 373 */     nData.add(new MenuElement_HoverElement_Type_Line());
/* 374 */     nElements.add(new MenuElement_HoverElement(nData));
/* 375 */     nData.clear();
/*     */     
/* 377 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Manpower") + ": ", CFG.FONT_REGULAR_SMALL));
/* 378 */     nData.add(new MenuElement_HoverElement_Type_Text("" + ((Game_Ages.Data_Ages)Game.gameAges.lAges.get(Game_Calendar.CURRENT_AGEID)).REGIMENT_SIZE, CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 379 */     nData.add(new MenuElement_HoverElement_Type_Image(Game_Calendar.IMG_MANPOWER, CFG.PADDING, 0));
/* 380 */     nElements.add(new MenuElement_HoverElement(nData));
/* 381 */     nData.clear();
/*     */     
/* 383 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("RecruitmentTime") + ": ", CFG.FONT_REGULAR_SMALL));
/* 384 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("XDays", ArmyManager.getRecruitmentTime(Game.player.iCivID, -1, this.unitTypeID, this.armyID)), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 385 */     nData.add(new MenuElement_HoverElement_Type_Image(Game_Calendar.IMG_MANPOWER_TIME, CFG.PADDING, 0));
/* 386 */     nElements.add(new MenuElement_HoverElement(nData));
/* 387 */     nData.clear();
/*     */     
/* 389 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("MaintenanceCost") + ": ", CFG.FONT_REGULAR_SMALL));
/* 390 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("XPerMonth", CFG.getPrecision2(((ArmyManager.Data_Army)((ArrayList)ArmyManager.lArmy.get(this.unitTypeID)).get(this.armyID)).MaintenanceCost, 100)), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 391 */     nData.add(new MenuElement_HoverElement_Type_Image(Images.armyMaintenance, CFG.PADDING, 0));
/* 392 */     nElements.add(new MenuElement_HoverElement(nData));
/* 393 */     nData.clear();
/*     */     
/* 395 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Cost") + ": ", CFG.FONT_REGULAR_SMALL));
/* 396 */     nData.add(new MenuElement_HoverElement_Type_Text("" + ArmyManager.getRecruitmentCost(Game.player.iCivID, -1, this.unitTypeID, this.armyID), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 397 */     nData.add(new MenuElement_HoverElement_Type_Image(Images.gold, CFG.PADDING, 0));
/* 398 */     nElements.add(new MenuElement_HoverElement(nData));
/* 399 */     nData.clear();
/*     */     
/* 401 */     if (((ArmyManager.Data_Army)((ArrayList)ArmyManager.lArmy.get(this.unitTypeID)).get(this.armyID)).RequiredTechID >= 0) {
/*     */       try {
/* 403 */         nData.add(new MenuElement_HoverElement_Type_Line());
/* 404 */         nElements.add(new MenuElement_HoverElement(nData));
/* 405 */         nData.clear();
/*     */         
/* 407 */         nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("RequiredTechnology") + ": ", CFG.FONT_REGULAR_SMALL));
/* 408 */         nData.add(new MenuElement_HoverElement_Type_Text("" + ((TechnologyTree.Technology)TechnologyTree.lTechnology.get(((ArmyManager.Data_Army)((ArrayList)ArmyManager.lArmy.get(this.unitTypeID)).get(this.armyID)).RequiredTechID)).Name, CFG.FONT_BOLD_SMALL, Colors.HOVER_RIGHT));
/* 409 */         nData.add(new MenuElement_HoverElement_Type_Image(Game_Calendar.IMG_TECHNOLOGY, CFG.PADDING, 0));
/* 410 */         nElements.add(new MenuElement_HoverElement(nData));
/* 411 */         nData.clear();
/* 412 */       } catch (Exception ex) {
/* 413 */         CFG.exceptionStack(ex);
/*     */       } 
/*     */     }
/*     */     
/* 417 */     this.menuElementHover = new MenuElement_Hover(nElements)
/*     */       {
/*     */         public int getMinPosX() {
/* 420 */           return InGame_RecruitArmy.HOVER_POSX;
/*     */         }
/*     */       };
/*     */   }
/*     */ 
/*     */   
/*     */   public int getValue1() {
/* 427 */     return this.unitTypeID;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getValue2() {
/* 432 */     return this.armyID;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\button\ButtonUnit2.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */