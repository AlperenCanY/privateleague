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
/*     */ public class ButtonUnit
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
/*     */   public int iSpeedHeight;
/*     */   public String sAttack;
/*     */   public int iAttackWidth;
/*     */   public String sCost;
/*     */   public int iCostWidth;
/*     */   public int iCostHeight;
/*  54 */   public static float iconScale = 1.0F;
/*  55 */   public static int iconAttackDefenseMaxWidth = 0;
/*     */   
/*     */   public static int attackIconWidth;
/*     */   
/*     */   public static int attackIconHeight;
/*     */   public static int defenseIconWidth;
/*     */   public static int defenseIconHeight;
/*     */   public static int timeIconWidth;
/*  63 */   public int maxIconWidth = 0; public static int timeIconHeight; public static int goldIconWidth; public static int goldIconHeight;
/*     */   public static int speedIconWidth;
/*     */   public static int speedIconHeight;
/*     */   
/*     */   public ButtonUnit(int unitTypeID, int armyID, int iPosX, int iPosY, int nWidth, boolean isClickable) {
/*  68 */     this.typeOfElement = MenuElement_Type.BUTTON;
/*     */     
/*  70 */     this.unitTypeID = unitTypeID;
/*  71 */     this.armyID = armyID;
/*     */     
/*  73 */     this.fontID = CFG.FONT_REGULAR;
/*     */     
/*  75 */     setPosX(iPosX);
/*  76 */     setPosY(iPosY);
/*  77 */     setWidth(nWidth);
/*  78 */     setHeight(ImageManager.getImage(Images.unitsFrame).getHeight());
/*     */     
/*  80 */     setText(((ArmyManager.Data_Army)((ArrayList)ArmyManager.lArmy.get(unitTypeID)).get(armyID)).Name);
/*     */     
/*  82 */     this.sAttack = "" + ((ArmyManager.Data_Army)((ArrayList<ArmyManager.Data_Army>)ArmyManager.lArmy.get(unitTypeID)).get(armyID)).getAttack(Game.player.iCivID);
/*     */     
/*  84 */     Renderer.glyphLayout.setText(Renderer.fontMain.get(CFG.FONT_REGULAR), "999");
/*  85 */     this.iAttackWidth = (int)Renderer.glyphLayout.width;
/*     */     
/*  87 */     this.sRecruitmentTime = "" + ArmyManager.getRecruitmentTime(Game.player.iCivID, -1, unitTypeID, armyID);
/*     */     
/*  89 */     Renderer.glyphLayout.setText(Renderer.fontMain.get(CFG.FONT_REGULAR_SMALL), this.sRecruitmentTime);
/*  90 */     this.iRecruitmentTimeWidth = (int)Renderer.glyphLayout.width;
/*  91 */     this.iRecruitmentTimeHeight = (int)Renderer.glyphLayout.height;
/*     */     
/*  93 */     this.sSpeed = "" + ((ArmyManager.Data_Army)((ArrayList)ArmyManager.lArmy.get(unitTypeID)).get(armyID)).MovementSpeed;
/*     */     
/*  95 */     Renderer.glyphLayout.setText(Renderer.fontMain.get(CFG.FONT_REGULAR_SMALL), this.sSpeed);
/*  96 */     this.iSpeedWidth = (int)Renderer.glyphLayout.width;
/*  97 */     this.iSpeedHeight = (int)Renderer.glyphLayout.height;
/*     */     
/*  99 */     this.sCost = "" + ArmyManager.getRecruitmentCost(Game.player.iCivID, -1, unitTypeID, armyID);
/*     */     
/* 101 */     Renderer.glyphLayout.setText(Renderer.fontMain.get(CFG.FONT_REGULAR_SMALL), this.sCost);
/* 102 */     this.iCostWidth = (int)Renderer.glyphLayout.width;
/* 103 */     this.iCostHeight = (int)Renderer.glyphLayout.height;
/*     */     
/* 105 */     this; iconScale = getImageScale(Images.attack);
/*     */     
/* 107 */     attackIconWidth = (int)(ImageManager.getImage(Images.attack).getWidth() * iconScale);
/* 108 */     attackIconHeight = (int)(ImageManager.getImage(Images.attack).getHeight() * iconScale);
/* 109 */     defenseIconWidth = (int)(ImageManager.getImage(Images.defense).getWidth() * iconScale);
/* 110 */     defenseIconHeight = (int)(ImageManager.getImage(Images.defense).getHeight() * iconScale);
/* 111 */     timeIconWidth = (int)(ImageManager.getImage(Images.time).getWidth() * iconScale);
/* 112 */     timeIconHeight = (int)(ImageManager.getImage(Images.time).getHeight() * iconScale);
/* 113 */     goldIconWidth = (int)(ImageManager.getImage(Images.gold).getWidth() * iconScale);
/* 114 */     goldIconHeight = (int)(ImageManager.getImage(Images.gold).getHeight() * iconScale);
/* 115 */     speedIconWidth = (int)(ImageManager.getImage(Images.movementSpeed).getWidth() * iconScale);
/* 116 */     speedIconHeight = (int)(ImageManager.getImage(Images.movementSpeed).getHeight() * iconScale);
/*     */     
/* 118 */     this.maxIconWidth = Math.max(timeIconWidth, Math.max(goldIconWidth, speedIconWidth));
/*     */     
/* 120 */     this; iconAttackDefenseMaxWidth = Math.max(attackIconWidth, defenseIconWidth);
/*     */     
/* 122 */     setClickable(isClickable);
/* 123 */     setVisible(true);
/*     */ 
/*     */     
/* 126 */     nWidth = nWidth - ImageManager.getImage(Images.unitsFrame).getWidth() - CFG.PADDING * 4;
/*     */     
/* 128 */     int tWMax = 0;
/* 129 */     while (this.iTextWidth > nWidth && getText().length() > 5 && ++tWMax < 100) {
/* 130 */       setText(getText().substring(0, Math.max(1, getText().length() - 3)) + "..");
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {
/* 138 */     drawButtonBG(oSB, iTranslateX, iTranslateY, isActive);
/* 139 */     drawText(oSB, iTranslateX, iTranslateY, isActive);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/* 144 */   public static final Color COLOR_STATS = new Color(0.039215688F, 0.05882353F, 0.09803922F, 0.6F);
/*     */   
/*     */   protected void drawButtonBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 147 */     if (getIsHovered() || isActive || (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_RECRUIT_ARMY && Game.armyRecruit.unitID == this.unitTypeID && Game.armyRecruit.armyID == this.armyID)) {
/* 148 */       Renderer.drawBoxCornerEmpty(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight());
/*     */     }
/*     */     
/* 151 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_BG_BLUE.r, Colors.COLOR_GRADIENT_BG_BLUE.g, Colors.COLOR_GRADIENT_BG_BLUE.b, 0.4F));
/* 152 */     Images.pix.draw(oSB, getPosX() + getInnerPosX() + iTranslateX, getPosY() + iTranslateY, getInnerWidth(), getHeight());
/* 153 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_BG_BLUE.r, Colors.COLOR_GRADIENT_BG_BLUE.g, Colors.COLOR_GRADIENT_BG_BLUE.b, 0.3F));
/* 154 */     ImageManager.getImage(Images.gradientHorizontal).draw(oSB, getPosX() + getInnerPosX() + iTranslateX, getPosY() + iTranslateY, getInnerWidth(), getHeight());
/*     */     
/* 156 */     oSB.setColor(new Color(COLOR_STATS.r, COLOR_STATS.g, COLOR_STATS.b, 0.6F));
/* 157 */     Images.pix.draw(oSB, getPosX() + getInnerPosX() + iTranslateX, getPosY() + iTranslateY, getInnerWidth(), getTitleHeight());
/* 158 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 0.6F));
/* 159 */     ImageManager.getImage(Images.gradientHorizontal).draw(oSB, getPosX() + getInnerPosX() + iTranslateX, getPosY() + iTranslateY, getInnerWidth(), getTitleHeight());
/*     */     
/* 161 */     oSB.setColor(new Color(COLOR_STATS.r, COLOR_STATS.g, COLOR_STATS.b, 0.4F));
/* 162 */     ImageManager.getImage(Images.gradientHorizontal).draw(oSB, getPosX() + getInnerPosX() + iTranslateX, getPosY() + iTranslateY, getInnerWidth(), getHeight());
/* 163 */     ImageManager.getImage(Images.gradientHorizontal).draw(oSB, getPosX() + getInnerPosX() + iTranslateX, getPosY() + iTranslateY, getInnerWidth(), 1);
/* 164 */     ImageManager.getImage(Images.gradientHorizontal).draw(oSB, getPosX() + getInnerPosX() + iTranslateX, getPosY() + getHeight() - 1 + iTranslateY, getInnerWidth(), 1);
/* 165 */     ImageManager.getImage(Images.gradientHorizontal).draw(oSB, getPosX() + getInnerPosX() + iTranslateX, getPosY() + getTitleHeight() - 1 + iTranslateY, getInnerWidth(), 1);
/*     */     
/* 167 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 0.8F));
/* 168 */     ImageManager.getImage(Images.gradientVertical).draw(oSB, getPosX() + getInnerPosX() + iTranslateX, getPosY() + iTranslateY, getInnerWidth(), getTitleHeight(), false, true);
/*     */     
/* 170 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_BG_BLUE.r, Colors.COLOR_GRADIENT_BG_BLUE.g, Colors.COLOR_GRADIENT_BG_BLUE.b, 0.5F));
/* 171 */     ImageManager.getImage(Images.gradientHorizontal).draw(oSB, getPosX() + getInnerPosX() + iTranslateX, getPosY() + iTranslateY, getInnerWidth(), 1);
/* 172 */     ImageManager.getImage(Images.gradientHorizontal).draw(oSB, getPosX() + getInnerPosX() + iTranslateX, getPosY() + getTitleHeight() - 1 + iTranslateY, getInnerWidth(), 1);
/*     */     
/* 174 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.3F));
/* 175 */     ImageManager.getImage(Images.gradientVertical).draw(oSB, getPosX() + getInnerPosX() + iTranslateX, getPosY() + getTitleHeight() + iTranslateY, getInnerWidth(), CFG.PADDING);
/* 176 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.2F));
/* 177 */     ImageManager.getImage(Images.gradientVertical).draw(oSB, getPosX() + getInnerPosX() + iTranslateX, getPosY() + getHeight() - CFG.PADDING + iTranslateY, getInnerWidth(), CFG.PADDING, false, true);
/*     */ 
/*     */     
/* 180 */     if (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_RECRUIT_ARMY && Game.armyRecruit.unitID == this.unitTypeID && Game.armyRecruit.armyID == this.armyID) {
/* 181 */       oSB.setColor(new Color(Colors.HOVER_POSITIVE.r, Colors.HOVER_POSITIVE.g, Colors.HOVER_POSITIVE.b, 0.15F));
/* 182 */       ImageManager.getImage(Images.gradientVertical).draw(oSB, getPosX() + getInnerPosX() + iTranslateX, getPosY() + iTranslateY, getInnerWidth(), getTitleHeight(), false, true);
/*     */     } 
/*     */     
/* 185 */     oSB.setColor(Color.WHITE);
/*     */     
/* 187 */     if (!getClickable()) {
/* 188 */       oSB.setColor(1.0F, 1.0F, 1.0F, 0.45F);
/*     */     }
/*     */     
/* 191 */     ((Image)ArmyManager.armyImages.get(((ArmyManager.Data_Army)((ArrayList)ArmyManager.lArmy.get(this.unitTypeID)).get(this.armyID)).ImageID)).draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, ImageManager.getImage(Images.unitsFrame).getWidth(), ImageManager.getImage(Images.unitsFrame).getHeight());
/*     */     
/* 193 */     oSB.setColor(Color.WHITE);
/* 194 */     ImageManager.getImage(Images.unitsFrame).draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY);
/*     */     
/* 196 */     if (isActive) {
/* 197 */       Renderer.drawBoxLineFrame(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, ImageManager.getImage(Images.unitsFrame).getWidth(), ImageManager.getImage(Images.unitsFrame).getHeight(), Colors.COLOR_BOX_ACTIVE);
/* 198 */     } else if (getIsHovered()) {
/* 199 */       Renderer.drawBoxLineFrame(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, ImageManager.getImage(Images.unitsFrame).getWidth(), ImageManager.getImage(Images.unitsFrame).getHeight(), Colors.COLOR_BOX_HOVER);
/*     */     } 
/*     */   }
/*     */   
/*     */   public void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 204 */     Renderer.drawTextWithShadow(oSB, this.fontID, getText(), getPosX() + getInnerPosX() + CFG.PADDING * 2 + iTranslateX, getPosY() + getTitleHeight() / 2 - getTextHeight() / 2 + iTranslateY, getColor(isActive));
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
/* 215 */     int centerY = CFG.TEXT_HEIGHT + CFG.PADDING * 4 + (getHeight() - CFG.TEXT_HEIGHT - CFG.PADDING * 4) / 2;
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
/* 235 */     ImageManager.getImage(Images.attack).draw(oSB, 
/* 236 */         getPosX() + getInnerPosX() + CFG.PADDING * 4 + (iconAttackDefenseMaxWidth - attackIconWidth) / 2 + iTranslateX, 
/* 237 */         getPosY() + centerY - attackIconHeight / 2 + iTranslateY, attackIconWidth, attackIconHeight);
/*     */ 
/*     */     
/* 240 */     Renderer.drawText(oSB, CFG.FONT_REGULAR, this.sAttack, getPosX() + getInnerPosX() + CFG.PADDING * 6 + iconAttackDefenseMaxWidth + iTranslateX, 
/* 241 */         getPosY() + centerY - CFG.TEXT_HEIGHT / 2 + iTranslateY, Colors.HOVER_LEFT2);
/*     */     
/* 243 */     ImageManager.getImage(Images.defense).draw(oSB, 
/* 244 */         getPosX() + getInnerPosX() + CFG.PADDING * 7 + iconAttackDefenseMaxWidth + this.iAttackWidth + (iconAttackDefenseMaxWidth - defenseIconWidth) / 2 + iTranslateX, 
/* 245 */         getPosY() + centerY - attackIconHeight / 2 + iTranslateY, defenseIconWidth, defenseIconHeight);
/*     */ 
/*     */     
/* 248 */     Renderer.drawText(oSB, CFG.FONT_REGULAR, "" + ((ArmyManager.Data_Army)((ArrayList<ArmyManager.Data_Army>)ArmyManager.lArmy.get(this.unitTypeID)).get(this.armyID)).getDefense(Game.player.iCivID), getPosX() + getInnerPosX() + CFG.PADDING * 9 + iconAttackDefenseMaxWidth * 2 + this.iAttackWidth + iTranslateX, 
/* 249 */         getPosY() + centerY - CFG.TEXT_HEIGHT / 2 + iTranslateY, Colors.HOVER_LEFT2);
/*     */   }
/*     */   
/*     */   public int getTitleHeight() {
/* 253 */     return CFG.TEXT_HEIGHT + CFG.PADDING * 4;
/*     */   }
/*     */   
/*     */   protected Color getColor(boolean isActive) {
/* 257 */     return Colors.getColorTopStatsHover(isActive, getIsHovered());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setText(String sText) {
/* 264 */     this.sText = sText;
/*     */     
/* 266 */     Renderer.glyphLayout.setText(Renderer.fontMain.get(this.fontID), getText());
/* 267 */     this.iTextWidth = (int)Renderer.glyphLayout.width;
/* 268 */     this.iTextHeight = (int)Renderer.glyphLayout.height;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getTextHeight() {
/* 273 */     return this.iTextHeight;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getText() {
/* 278 */     return this.sText;
/*     */   }
/*     */   
/*     */   public int getInnerPosX() {
/* 282 */     return ImageManager.getImage(Images.unitsFrame).getWidth();
/*     */   }
/*     */   
/*     */   public int getInnerWidth() {
/* 286 */     return getWidth() - ImageManager.getImage(Images.unitsFrame).getWidth();
/*     */   }
/*     */   
/*     */   private final float getImageScale(int iImageID) {
/* 290 */     return CFG.TEXT_HEIGHT / ImageManager.getImage(iImageID).getHeight();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void buildElementHover() {
/* 296 */     List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 297 */     List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */     
/* 299 */     nData.add(new MenuElement_HoverElement_Type_TextTitle_BG_Center(((ArmyManager.Data_Army)((ArrayList)ArmyManager.lArmy.get(this.unitTypeID)).get(this.armyID)).Name, CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 300 */     nElements.add(new MenuElement_HoverElement(nData));
/* 301 */     nData.clear();
/*     */     
/* 303 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Attack") + ": ", "" + ((ArmyManager.Data_Army)((ArrayList<ArmyManager.Data_Army>)ArmyManager.lArmy.get(this.unitTypeID)).get(this.armyID)).getAttack(Game.player.iCivID), Images.attack, CFG.FONT_REGULAR_SMALL, Colors.HOVER_GOLD));
/* 304 */     nElements.add(new MenuElement_HoverElement(nData));
/* 305 */     nData.clear();
/*     */     
/* 307 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Defense") + ": ", "" + ((ArmyManager.Data_Army)((ArrayList<ArmyManager.Data_Army>)ArmyManager.lArmy.get(this.unitTypeID)).get(this.armyID)).getDefense(Game.player.iCivID), Images.defense, CFG.FONT_REGULAR_SMALL, Colors.HOVER_GOLD));
/* 308 */     nElements.add(new MenuElement_HoverElement(nData));
/* 309 */     nData.clear();
/*     */     
/* 311 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("MovementSpeed") + ": ", "" + ((ArmyManager.Data_Army)((ArrayList)ArmyManager.lArmy.get(this.unitTypeID)).get(this.armyID)).MovementSpeed, Images.movementSpeed, CFG.FONT_REGULAR_SMALL, Colors.HOVER_GOLD));
/* 312 */     nElements.add(new MenuElement_HoverElement(nData));
/* 313 */     nData.clear();
/*     */     
/* 315 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("AttackRange") + ": ", "" + ((ArmyManager.Data_Army)((ArrayList)ArmyManager.lArmy.get(this.unitTypeID)).get(this.armyID)).AttackRange, Images.attack, CFG.FONT_REGULAR_SMALL, Colors.HOVER_GOLD));
/* 316 */     nElements.add(new MenuElement_HoverElement(nData));
/* 317 */     nData.clear();
/*     */     
/* 319 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("SiegeAbility") + ": ", "" + CFG.getPrecision2(((ArmyManager.Data_Army)((ArrayList)ArmyManager.lArmy.get(this.unitTypeID)).get(this.armyID)).SiegeProgress, 100), Images.siege, CFG.FONT_REGULAR_SMALL, Colors.HOVER_GOLD));
/* 320 */     nElements.add(new MenuElement_HoverElement(nData));
/* 321 */     nData.clear();
/*     */     
/* 323 */     nData.add(new MenuElement_HoverElement_Type_Line());
/* 324 */     nElements.add(new MenuElement_HoverElement(nData));
/* 325 */     nData.clear();
/*     */     
/* 327 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Attack") + ": ", CFG.FONT_REGULAR_SMALL));
/* 328 */     nData.add(new MenuElement_HoverElement_Type_Text("" + ((ArmyManager.Data_Army)((ArrayList<ArmyManager.Data_Army>)ArmyManager.lArmy.get(this.unitTypeID)).get(this.armyID)).getAttack(Game.player.iCivID), CFG.FONT_BOLD_SMALL, Colors.HOVER_RIGHT));
/* 329 */     nData.add(new MenuElement_HoverElement_Type_Image(Images.attack, CFG.PADDING, 0));
/* 330 */     nElements.add(new MenuElement_HoverElement(nData));
/* 331 */     nData.clear();
/*     */     
/* 333 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Defense") + ": ", CFG.FONT_REGULAR_SMALL));
/* 334 */     nData.add(new MenuElement_HoverElement_Type_Text("" + ((ArmyManager.Data_Army)((ArrayList<ArmyManager.Data_Army>)ArmyManager.lArmy.get(this.unitTypeID)).get(this.armyID)).getDefense(Game.player.iCivID), CFG.FONT_BOLD_SMALL, Colors.HOVER_RIGHT));
/* 335 */     nData.add(new MenuElement_HoverElement_Type_Image(Images.defense, CFG.PADDING, 0));
/* 336 */     nElements.add(new MenuElement_HoverElement(nData));
/* 337 */     nData.clear();
/*     */     
/* 339 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("MovementSpeed") + ": ", CFG.FONT_REGULAR_SMALL));
/* 340 */     nData.add(new MenuElement_HoverElement_Type_Text("" + ((ArmyManager.Data_Army)((ArrayList)ArmyManager.lArmy.get(this.unitTypeID)).get(this.armyID)).MovementSpeed, CFG.FONT_BOLD_SMALL, Colors.HOVER_RIGHT));
/* 341 */     nData.add(new MenuElement_HoverElement_Type_Image(Images.movementSpeed, CFG.PADDING, 0));
/* 342 */     nElements.add(new MenuElement_HoverElement(nData));
/* 343 */     nData.clear();
/*     */     
/* 345 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("AttackRange") + ": ", CFG.FONT_REGULAR_SMALL));
/* 346 */     nData.add(new MenuElement_HoverElement_Type_Text("" + ((ArmyManager.Data_Army)((ArrayList)ArmyManager.lArmy.get(this.unitTypeID)).get(this.armyID)).AttackRange, CFG.FONT_BOLD_SMALL, Colors.HOVER_RIGHT));
/* 347 */     nElements.add(new MenuElement_HoverElement(nData));
/* 348 */     nData.clear();
/*     */     
/* 350 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("SiegeAbility") + ": ", CFG.FONT_REGULAR_SMALL));
/* 351 */     nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(((ArmyManager.Data_Army)((ArrayList)ArmyManager.lArmy.get(this.unitTypeID)).get(this.armyID)).SiegeProgress, 100), CFG.FONT_BOLD_SMALL, Colors.HOVER_RIGHT));
/* 352 */     nData.add(new MenuElement_HoverElement_Type_Image(Images.siege, CFG.PADDING, 0));
/* 353 */     nElements.add(new MenuElement_HoverElement(nData));
/* 354 */     nData.clear();
/*     */     
/* 356 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("BattlePosition") + ": ", CFG.FONT_REGULAR_SMALL));
/* 357 */     nData.add(new MenuElement_HoverElement_Type_Text("" + ((((ArmyManager.Data_UnitTypes)ArmyManager.lUnitsTypes.get(this.unitTypeID)).Line == 0 || ((ArmyManager.Data_UnitTypes)ArmyManager.lUnitsTypes.get(this.unitTypeID)).Line == 1) ? Game.lang.get("FirstLine") : ((((ArmyManager.Data_UnitTypes)ArmyManager.lUnitsTypes.get(this.unitTypeID)).Line == 2) ? Game.lang.get("Support") : Game.lang.get("ThirdLine"))), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 358 */     nElements.add(new MenuElement_HoverElement(nData));
/* 359 */     nData.clear();
/*     */ 
/*     */     
/* 362 */     nData.add(new MenuElement_HoverElement_Type_Line());
/* 363 */     nElements.add(new MenuElement_HoverElement(nData));
/* 364 */     nData.clear();
/*     */     
/* 366 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Manpower") + ": ", CFG.FONT_REGULAR_SMALL));
/* 367 */     nData.add(new MenuElement_HoverElement_Type_Text("" + ((Game_Ages.Data_Ages)Game.gameAges.lAges.get(Game_Calendar.CURRENT_AGEID)).REGIMENT_SIZE, CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 368 */     nData.add(new MenuElement_HoverElement_Type_Image(Game_Calendar.IMG_MANPOWER, CFG.PADDING, 0));
/* 369 */     nElements.add(new MenuElement_HoverElement(nData));
/* 370 */     nData.clear();
/*     */     
/* 372 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("RecruitmentTime") + ": ", CFG.FONT_REGULAR_SMALL));
/* 373 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("XDays", ArmyManager.getRecruitmentTime(Game.player.iCivID, -1, this.unitTypeID, this.armyID)), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 374 */     nData.add(new MenuElement_HoverElement_Type_Image(Game_Calendar.IMG_MANPOWER_TIME, CFG.PADDING, 0));
/* 375 */     nElements.add(new MenuElement_HoverElement(nData));
/* 376 */     nData.clear();
/*     */     
/* 378 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("MaintenanceCost") + ": ", CFG.FONT_REGULAR_SMALL));
/* 379 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("XPerMonth", CFG.getPrecision2(((ArmyManager.Data_Army)((ArrayList)ArmyManager.lArmy.get(this.unitTypeID)).get(this.armyID)).MaintenanceCost, 100)), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 380 */     nData.add(new MenuElement_HoverElement_Type_Image(Images.armyMaintenance, CFG.PADDING, 0));
/* 381 */     nElements.add(new MenuElement_HoverElement(nData));
/* 382 */     nData.clear();
/*     */     
/* 384 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Cost") + ": ", CFG.FONT_REGULAR_SMALL));
/* 385 */     nData.add(new MenuElement_HoverElement_Type_Text("" + ArmyManager.getRecruitmentCost(Game.player.iCivID, -1, this.unitTypeID, this.armyID), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 386 */     nData.add(new MenuElement_HoverElement_Type_Image(Images.gold, CFG.PADDING, 0));
/* 387 */     nElements.add(new MenuElement_HoverElement(nData));
/* 388 */     nData.clear();
/*     */     
/* 390 */     if (((ArmyManager.Data_Army)((ArrayList)ArmyManager.lArmy.get(this.unitTypeID)).get(this.armyID)).RequiredTechID >= 0) {
/*     */       try {
/* 392 */         nData.add(new MenuElement_HoverElement_Type_Line());
/* 393 */         nElements.add(new MenuElement_HoverElement(nData));
/* 394 */         nData.clear();
/*     */         
/* 396 */         nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("RequiredTechnology") + ": ", CFG.FONT_REGULAR_SMALL));
/* 397 */         nData.add(new MenuElement_HoverElement_Type_Text("" + ((TechnologyTree.Technology)TechnologyTree.lTechnology.get(((ArmyManager.Data_Army)((ArrayList)ArmyManager.lArmy.get(this.unitTypeID)).get(this.armyID)).RequiredTechID)).Name, CFG.FONT_BOLD_SMALL, Colors.HOVER_RIGHT));
/* 398 */         nData.add(new MenuElement_HoverElement_Type_Image(Game_Calendar.IMG_TECHNOLOGY, CFG.PADDING, 0));
/* 399 */         nElements.add(new MenuElement_HoverElement(nData));
/* 400 */         nData.clear();
/* 401 */       } catch (Exception ex) {
/* 402 */         CFG.exceptionStack(ex);
/*     */       } 
/*     */     }
/*     */     
/* 406 */     this.menuElementHover = new MenuElement_Hover(nElements)
/*     */       {
/*     */         public int getMinPosX() {
/* 409 */           return InGame_RecruitArmy.HOVER_POSX;
/*     */         }
/*     */       };
/*     */   }
/*     */ 
/*     */   
/*     */   public int getValue1() {
/* 416 */     return this.unitTypeID;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getValue2() {
/* 421 */     return this.armyID;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\button\ButtonUnit.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */