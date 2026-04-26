/*     */ package aoc.kingdoms.lukasz.menu_element.button;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Ages;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.map.army.ArmyManager;
/*     */ import aoc.kingdoms.lukasz.map.diplomacy.DiplomacyManager;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Button_TextBonus;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Empty;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Image;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Line;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG_Center;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text_Desc;
/*     */ import aoc.kingdoms.lukasz.textures.Image;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ButtonArmy
/*     */   extends Button
/*     */ {
/*     */   public String sTextName;
/*     */   public int iTextNameWidth;
/*     */   public int iCivID;
/*     */   public int numOfRegiments;
/*     */   public int iUnitTypeID;
/*     */   public int iArmyID;
/*     */   public int iAttackWidth;
/*     */   public int iDefenseWidth;
/*  47 */   public int iID = 0;
/*     */   
/*     */   public int iProvinceID;
/*     */   public float fPerc;
/*     */   
/*     */   public ButtonArmy(String nArmy, int numOfRegiments, int iCivID, int iPosX, int iPosY, int niUnitTypeID, int nArmyID, int iID, int iProvinceID) {
/*  53 */     init(CFG.getNumberWithSpaces(nArmy), CFG.FONT_REGULAR_SMALL, this.iTextPositionX, iPosX, iPosY, getButtonWidth(), getButtonHeight(), true, true, false, false);
/*     */     
/*  55 */     this.iUnitTypeID = niUnitTypeID;
/*  56 */     this.iArmyID = nArmyID;
/*  57 */     this.numOfRegiments = numOfRegiments;
/*  58 */     this.iCivID = iCivID;
/*  59 */     this.iProvinceID = iProvinceID;
/*     */     
/*  61 */     this.iID = iID;
/*     */     
/*  63 */     Renderer.glyphLayout.setText(Renderer.fontMain.get(CFG.FONT_REGULAR_SMALL), "" + ((ArmyManager.Data_Army)((ArrayList<ArmyManager.Data_Army>)ArmyManager.lArmy.get(this.iUnitTypeID)).get(this.iArmyID)).getAttack(iCivID));
/*  64 */     this.iAttackWidth = (int)Renderer.glyphLayout.width;
/*     */     
/*  66 */     Renderer.glyphLayout.setText(Renderer.fontMain.get(CFG.FONT_REGULAR_SMALL), "" + ((ArmyManager.Data_Army)((ArrayList<ArmyManager.Data_Army>)ArmyManager.lArmy.get(this.iUnitTypeID)).get(this.iArmyID)).getDefense(iCivID));
/*  67 */     this.iDefenseWidth = (int)Renderer.glyphLayout.width;
/*     */ 
/*     */     
/*  70 */     this.sTextName = ((ArmyManager.Data_Army)((ArrayList)ArmyManager.lArmy.get(this.iUnitTypeID)).get(this.iArmyID)).Name;
/*  71 */     Renderer.glyphLayout.setText(Renderer.fontMain.get(CFG.FONT_REGULAR_SMALL), this.sTextName);
/*  72 */     this.iTextNameWidth = (int)Renderer.glyphLayout.width;
/*     */     
/*  74 */     int tWMax = 0;
/*  75 */     while (this.iTextNameWidth > getWidth() && this.sTextName.length() > 5 && ++tWMax < 100) {
/*  76 */       this.sTextName = this.sTextName.substring(0, Math.max(1, this.sTextName.length() - 3)) + "..";
/*  77 */       Renderer.glyphLayout.setText(Renderer.fontMain.get(CFG.FONT_REGULAR_SMALL), this.sTextName);
/*  78 */       this.iTextNameWidth = (int)Renderer.glyphLayout.width;
/*     */     } 
/*     */   }
/*     */   
/*     */   public ButtonArmy(String nArmy, int numOfRegiments, int iCivID, int iPosX, int iPosY, int niUnitTypeID, int nArmyID, int iID, int iProvinceID, float fPerc) {
/*  83 */     init(CFG.getNumberWithSpaces(nArmy), CFG.FONT_REGULAR_SMALL, this.iTextPositionX, iPosX, iPosY, getButtonWidth(), getButtonHeight(), true, true, false, false);
/*     */     
/*  85 */     this.iUnitTypeID = niUnitTypeID;
/*  86 */     this.iArmyID = nArmyID;
/*  87 */     this.numOfRegiments = numOfRegiments;
/*  88 */     this.iCivID = iCivID;
/*  89 */     this.iProvinceID = iProvinceID;
/*     */     
/*  91 */     this.iID = iID;
/*     */     
/*  93 */     this.fPerc = Math.min(1.0F, fPerc);
/*     */     
/*  95 */     Renderer.glyphLayout.setText(Renderer.fontMain.get(CFG.FONT_REGULAR_SMALL), "" + ((ArmyManager.Data_Army)((ArrayList<ArmyManager.Data_Army>)ArmyManager.lArmy.get(this.iUnitTypeID)).get(this.iArmyID)).getAttack(iCivID));
/*  96 */     this.iAttackWidth = (int)Renderer.glyphLayout.width;
/*     */     
/*  98 */     Renderer.glyphLayout.setText(Renderer.fontMain.get(CFG.FONT_REGULAR_SMALL), "" + ((ArmyManager.Data_Army)((ArrayList<ArmyManager.Data_Army>)ArmyManager.lArmy.get(this.iUnitTypeID)).get(this.iArmyID)).getDefense(iCivID));
/*  99 */     this.iDefenseWidth = (int)Renderer.glyphLayout.width;
/*     */ 
/*     */     
/* 102 */     this.sTextName = ((ArmyManager.Data_Army)((ArrayList)ArmyManager.lArmy.get(this.iUnitTypeID)).get(this.iArmyID)).Name;
/* 103 */     Renderer.glyphLayout.setText(Renderer.fontMain.get(CFG.FONT_REGULAR_SMALL), this.sTextName);
/* 104 */     this.iTextNameWidth = (int)Renderer.glyphLayout.width;
/*     */     
/* 106 */     int tWMax = 0;
/* 107 */     while (this.iTextNameWidth > getWidth() && this.sTextName.length() > 5 && ++tWMax < 100) {
/* 108 */       this.sTextName = this.sTextName.substring(0, Math.max(1, this.sTextName.length() - 3)) + "..";
/* 109 */       Renderer.glyphLayout.setText(Renderer.fontMain.get(CFG.FONT_REGULAR_SMALL), this.sTextName);
/* 110 */       this.iTextNameWidth = (int)Renderer.glyphLayout.width;
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   protected void drawButtonBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 116 */     if (getIsHovered() || isActive) {
/* 117 */       Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, ImageManager.getImage(Images.unitsFrameSmall).getWidth(), ImageManager.getImage(Images.unitsFrameSmall).getHeight());
/*     */     }
/*     */     
/* 120 */     ((Image)ArmyManager.armyImages.get(((ArmyManager.Data_Army)((ArrayList)ArmyManager.lArmy.get(this.iUnitTypeID)).get(this.iArmyID)).ImageID)).draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, ImageManager.getImage(Images.unitsFrameSmall).getWidth(), ImageManager.getImage(Images.unitsFrameSmall).getHeight());
/*     */     
/* 122 */     if (this.iCivID == Game.player.iCivID && (getIsHovered() || isActive)) {
/* 123 */       ImageManager.getImage(Images.unitsPlus).draw(oSB, getPosX() + ImageManager.getImage(Images.unitsFrameSmall).getWidth() / 2 - ImageManager.getImage(Images.unitsPlus).getWidth() / 2 + iTranslateX, getPosY() + ImageManager.getImage(Images.unitsFrameSmall).getHeight() / 2 - ImageManager.getImage(Images.unitsPlus).getHeight() / 2 + iTranslateY);
/*     */     }
/*     */     
/* 126 */     ImageManager.getImage(Images.unitsFrameSmall).draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY);
/*     */     
/* 128 */     if (isActive) {
/* 129 */       Renderer.drawBoxLineFrame(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, ImageManager.getImage(Images.unitsFrameSmall).getWidth(), ImageManager.getImage(Images.unitsFrameSmall).getHeight(), Colors.COLOR_BOX_ACTIVE);
/* 130 */     } else if (getIsHovered()) {
/* 131 */       Renderer.drawBoxLineFrame(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, ImageManager.getImage(Images.unitsFrameSmall).getWidth(), ImageManager.getImage(Images.unitsFrameSmall).getHeight(), Colors.COLOR_BOX_HOVER);
/*     */     } 
/*     */     
/* 134 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.5F));
/* 135 */     ImageManager.getImage(Images.gradientVertical).draw(oSB, getPosX() + iTranslateX, getPosY() + ImageManager.getImage(Images.unitsFrameSmall).getHeight() + iTranslateY, getWidth(), getStatsHeight());
/* 136 */     Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + ImageManager.getImage(Images.unitsFrameSmall).getHeight() + iTranslateY, getWidth(), getStatsHeight(), false, true);
/*     */     
/* 138 */     if (this.fPerc >= 0.0F) {
/*     */ 
/*     */ 
/*     */       
/* 142 */       if (getIsHovered() || isActive) {
/* 143 */         oSB.setColor(new Color(Colors.COLOR_BOX_GOLD.r, Colors.COLOR_BOX_GOLD.g, Colors.COLOR_BOX_GOLD.b, 1.0F));
/*     */       } else {
/*     */         
/* 146 */         oSB.setColor(new Color(Colors.COLOR_BOX_GOLD.r, Colors.COLOR_BOX_GOLD.g, Colors.COLOR_BOX_GOLD.b, 0.8F));
/*     */       } 
/*     */       
/* 149 */       Images.pix.draw(oSB, getPosX() + iTranslateX + 1, getPosY() + iTranslateY + ImageManager.getImage(Images.unitsFrameSmall).getHeight(), (int)((getWidth() - 2) * this.fPerc), CFG.PADDING / 2);
/*     */       
/* 151 */       oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.5F));
/* 152 */       ImageManager.getImage(Images.gradientVertical).draw(oSB, getPosX() + iTranslateX + 1, getPosY() + iTranslateY + ImageManager.getImage(Images.unitsFrameSmall).getHeight(), getWidth() - 2, CFG.PADDING / 2);
/*     */     } 
/*     */     
/* 155 */     ImageManager.getImage(Images.gradientVertical).draw(oSB, getPosX() + iTranslateX, getPosY() + ImageManager.getImage(Images.unitsFrameSmall).getHeight() + iTranslateY, 1, getStatsHeight());
/* 156 */     ImageManager.getImage(Images.gradientVertical).draw(oSB, getPosX() + getWidth() - 1 + iTranslateX, getPosY() + ImageManager.getImage(Images.unitsFrameSmall).getHeight() + iTranslateY, 1, getStatsHeight());
/*     */     
/* 158 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.6F));
/* 159 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + ImageManager.getImage(Images.unitsFrameSmall).getHeight() - 2 - CFG.PADDING * 2 - CFG.TEXT_HEIGHT_SMALL + iTranslateY, this.iAttackWidth + CFG.PADDING * 2, CFG.PADDING * 2 + CFG.TEXT_HEIGHT_SMALL);
/* 160 */     Images.gradientFull.draw(oSB, getPosX() + getWidth() - CFG.PADDING * 2 - this.iDefenseWidth + iTranslateX, getPosY() + ImageManager.getImage(Images.unitsFrameSmall).getHeight() - 2 - CFG.PADDING * 2 - CFG.TEXT_HEIGHT_SMALL + iTranslateY, this.iDefenseWidth + CFG.PADDING * 2, CFG.PADDING * 2 + CFG.TEXT_HEIGHT_SMALL);
/* 161 */     oSB.setColor(Color.WHITE);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 172 */     Renderer.drawTextWithShadow(oSB, CFG.FONT_REGULAR_SMALL, this.sTextName, getPosX() + getWidth() / 2 - this.iTextNameWidth / 2 + iTranslateX, getPosY() + ImageManager.getImage(Images.unitsFrameSmall).getHeight() + CFG.PADDING + iTranslateY, getColor(isActive));
/* 173 */     Renderer.drawTextWithShadow(oSB, this.fontID, getTextToDraw(), getPosX() + getWidth() / 2 - getTextWidth() / 2 + iTranslateX, getPosY() + ImageManager.getImage(Images.unitsFrameSmall).getHeight() + CFG.PADDING * 2 + CFG.TEXT_HEIGHT_SMALL + iTranslateY, getColor(isActive));
/*     */     
/* 175 */     Renderer.drawText(oSB, CFG.FONT_REGULAR_SMALL, "" + ((ArmyManager.Data_Army)((ArrayList<ArmyManager.Data_Army>)ArmyManager.lArmy.get(this.iUnitTypeID)).get(this.iArmyID)).getAttack(this.iCivID), getPosX() + CFG.PADDING + iTranslateX, getPosY() + ImageManager.getImage(Images.unitsFrameSmall).getHeight() - 2 - CFG.TEXT_HEIGHT_SMALL - CFG.PADDING + iTranslateY, Colors.BUTTON_TEXT_HOVERED);
/* 176 */     Renderer.drawText(oSB, CFG.FONT_REGULAR_SMALL, "" + ((ArmyManager.Data_Army)((ArrayList<ArmyManager.Data_Army>)ArmyManager.lArmy.get(this.iUnitTypeID)).get(this.iArmyID)).getDefense(this.iCivID), getPosX() + getWidth() - CFG.PADDING - this.iDefenseWidth + iTranslateX, getPosY() + ImageManager.getImage(Images.unitsFrameSmall).getHeight() - 2 - CFG.TEXT_HEIGHT_SMALL - CFG.PADDING + iTranslateY, Colors.BUTTON_TEXT_HOVERED);
/*     */   }
/*     */ 
/*     */   
/*     */   public int getCurrent() {
/* 181 */     return this.iID;
/*     */   }
/*     */   
/*     */   public static int getStatsHeight() {
/* 185 */     return CFG.TEXT_HEIGHT_SMALL * 2 + CFG.PADDING * 3;
/*     */   }
/*     */   
/*     */   public static int getButtonHeight() {
/* 189 */     return ImageManager.getImage(Images.unitsFrameSmall).getHeight() + getStatsHeight();
/*     */   }
/*     */   
/*     */   public static int getButtonWidth() {
/* 193 */     return ImageManager.getImage(Images.unitsFrameSmall).getWidth();
/*     */   }
/*     */ 
/*     */   
/*     */   public void buildElementHover() {
/* 198 */     List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 199 */     List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */     
/* 201 */     nData.add(new MenuElement_HoverElement_Type_TextTitle_BG_Center(this.sTextName, CFG.FONT_BOLD, Colors.HOVER_GOLD));
/*     */     
/* 203 */     nElements.add(new MenuElement_HoverElement(nData));
/* 204 */     nData.clear();
/*     */     
/* 206 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Attack") + ": ", "" + ((ArmyManager.Data_Army)((ArrayList<ArmyManager.Data_Army>)ArmyManager.lArmy.get(this.iUnitTypeID)).get(this.iArmyID)).getAttack(this.iCivID), Images.attack, CFG.FONT_REGULAR_SMALL, Colors.HOVER_GOLD));
/* 207 */     nElements.add(new MenuElement_HoverElement(nData));
/* 208 */     nData.clear();
/*     */     
/* 210 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Defense") + ": ", "" + ((ArmyManager.Data_Army)((ArrayList<ArmyManager.Data_Army>)ArmyManager.lArmy.get(this.iUnitTypeID)).get(this.iArmyID)).getDefense(this.iCivID), Images.defense, CFG.FONT_REGULAR_SMALL, Colors.HOVER_GOLD));
/* 211 */     nElements.add(new MenuElement_HoverElement(nData));
/* 212 */     nData.clear();
/*     */     
/* 214 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("MovementSpeed") + ": ", "" + ((ArmyManager.Data_Army)((ArrayList)ArmyManager.lArmy.get(this.iUnitTypeID)).get(this.iArmyID)).MovementSpeed, Images.movementSpeed, CFG.FONT_REGULAR_SMALL, Colors.HOVER_GOLD));
/* 215 */     nElements.add(new MenuElement_HoverElement(nData));
/* 216 */     nData.clear();
/*     */     
/* 218 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("AttackRange") + ": ", "" + ((ArmyManager.Data_Army)((ArrayList)ArmyManager.lArmy.get(this.iUnitTypeID)).get(this.iArmyID)).AttackRange, Images.attack, CFG.FONT_REGULAR_SMALL, Colors.HOVER_GOLD));
/* 219 */     nElements.add(new MenuElement_HoverElement(nData));
/* 220 */     nData.clear();
/*     */     
/* 222 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("SiegeAbility") + ": ", "" + CFG.getPrecision2(((ArmyManager.Data_Army)((ArrayList)ArmyManager.lArmy.get(this.iUnitTypeID)).get(this.iArmyID)).SiegeProgress, 100), Images.siege, CFG.FONT_REGULAR_SMALL, Colors.HOVER_GOLD));
/* 223 */     nElements.add(new MenuElement_HoverElement(nData));
/* 224 */     nData.clear();
/*     */     
/* 226 */     nData.add(new MenuElement_HoverElement_Type_Line());
/* 227 */     nElements.add(new MenuElement_HoverElement(nData));
/* 228 */     nData.clear();
/*     */     
/* 230 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("BattlePosition") + ": ", CFG.FONT_REGULAR_SMALL));
/* 231 */     nData.add(new MenuElement_HoverElement_Type_Text("" + ((((ArmyManager.Data_UnitTypes)ArmyManager.lUnitsTypes.get(this.iUnitTypeID)).Line == 0 || ((ArmyManager.Data_UnitTypes)ArmyManager.lUnitsTypes.get(this.iUnitTypeID)).Line == 1) ? Game.lang.get("FirstLine") : ((((ArmyManager.Data_UnitTypes)ArmyManager.lUnitsTypes.get(this.iUnitTypeID)).Line == 2) ? Game.lang.get("Support") : Game.lang.get("ThirdLine"))), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 232 */     nElements.add(new MenuElement_HoverElement(nData));
/* 233 */     nData.clear();
/*     */     
/* 235 */     nData.add(new MenuElement_HoverElement_Type_Line());
/* 236 */     nElements.add(new MenuElement_HoverElement(nData));
/* 237 */     nData.clear();
/*     */     
/* 239 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Manpower") + ": ", CFG.FONT_REGULAR_SMALL));
/* 240 */     nData.add(new MenuElement_HoverElement_Type_Text("" + getText(), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 241 */     if (DiplomacyManager.isAlly(Game.player.iCivID, this.iCivID)) {
/* 242 */       nData.add(new MenuElement_HoverElement_Type_Text("/" + (((Game_Ages.Data_Ages)Game.gameAges.lAges.get(Game_Calendar.CURRENT_AGEID)).REGIMENT_SIZE * this.numOfRegiments), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT2));
/*     */     }
/* 244 */     nData.add(new MenuElement_HoverElement_Type_Image(Game_Calendar.IMG_MANPOWER, CFG.PADDING, 0));
/* 245 */     nElements.add(new MenuElement_HoverElement(nData));
/* 246 */     nData.clear();
/*     */     
/* 248 */     if (DiplomacyManager.isAlly(Game.player.iCivID, this.iCivID)) {
/* 249 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("MaintenanceCost") + ": ", CFG.FONT_REGULAR_SMALL));
/* 250 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("XPerMonth", "" + CFG.getPrecision2(((ArmyManager.Data_Army)((ArrayList)ArmyManager.lArmy.get(this.iUnitTypeID)).get(this.iArmyID)).MaintenanceCost * this.numOfRegiments, 100)), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 251 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.gold, CFG.PADDING, 0));
/* 252 */       nElements.add(new MenuElement_HoverElement(nData));
/* 253 */       nData.clear();
/*     */     } 
/*     */     
/* 256 */     if (this.iProvinceID >= 0 && this.iCivID == Game.player.iCivID) {
/* 257 */       nData.add(new MenuElement_HoverElement_Type_Empty());
/* 258 */       nElements.add(new MenuElement_HoverElement(nData));
/* 259 */       nData.clear();
/*     */       
/* 261 */       if (((ArmyManager.Data_Army)((ArrayList)ArmyManager.lArmy.get(this.iUnitTypeID)).get(this.iArmyID)).isSettler) {
/* 262 */         nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("EstablishSettlement"), CFG.FONT_BOLD, (Game.getProvince(this.iProvinceID).getCivID() == 0) ? Colors.HOVER_GOLD : Colors.COLOR_TEXT_MODIFIER_NEGATIVE));
/* 263 */         nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Game_Calendar.IMG_MANPOWER, CFG.PADDING, 0));
/* 264 */         nElements.add(new MenuElement_HoverElement(nData));
/* 265 */         nData.clear();
/*     */         
/* 267 */         nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("ProvinceMustBeUncolonized"), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT2));
/* 268 */         nElements.add(new MenuElement_HoverElement(nData));
/* 269 */         nData.clear();
/*     */         
/* 271 */         nData.add(new MenuElement_HoverElement_Type_Line());
/* 272 */         nElements.add(new MenuElement_HoverElement(nData));
/* 273 */         nData.clear();
/*     */         
/* 275 */         nData.add(new MenuElement_HoverElement_Type_Text_Desc(Game.lang.get("ThePopulationOfTheProvinceWillBeEqualToTheNumberOfSettlers"), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 276 */         nElements.add(new MenuElement_HoverElement(nData));
/* 277 */         nData.clear();
/*     */         
/* 279 */         nData.add(new MenuElement_HoverElement_Type_Line());
/* 280 */         nElements.add(new MenuElement_HoverElement(nData));
/* 281 */         nData.clear();
/*     */         
/* 283 */         nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("MaximumNumberOfSettlers") + ": ", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 284 */         nData.add(new MenuElement_HoverElement_Type_Text(CFG.getNumberWithSpaces("" + (((Game_Ages.Data_Ages)Game.gameAges.lAges.get(Game_Calendar.CURRENT_AGEID)).REGIMENT_SIZE * GameValues.colonization.COLONIZATION_MAX_SETTLERS)), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT2));
/* 285 */         nData.add(new MenuElement_HoverElement_Type_Image(Images.population, CFG.PADDING, 0));
/* 286 */         nElements.add(new MenuElement_HoverElement(nData));
/* 287 */         nData.clear();
/*     */       } else {
/*     */         
/* 290 */         nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("RecruitAndAssignToTheArmy"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 291 */         nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Game_Calendar.IMG_MANPOWER, CFG.PADDING, 0));
/* 292 */         nElements.add(new MenuElement_HoverElement(nData));
/* 293 */         nData.clear();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 299 */         this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */         
/*     */         return;
/*     */       } 
/*     */     } 
/* 304 */     this.menuElementHover = new MenuElement_Hover(nElements);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\button\ButtonArmy.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */