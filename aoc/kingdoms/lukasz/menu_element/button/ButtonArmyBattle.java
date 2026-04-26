/*     */ package aoc.kingdoms.lukasz.menu_element.button;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Ages;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.map.army.ArmyManager;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Button_TextBonus;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Image;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Line;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG_Center;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Battle.InGame_Battle;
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
/*     */ public class ButtonArmyBattle
/*     */   extends Button
/*     */ {
/*     */   public int iCivID;
/*     */   public int numOfRegiments;
/*     */   public int iUnitTypeID;
/*     */   public int iArmyID;
/*     */   public int iAttackWidth;
/*     */   public int iDefenseWidth;
/*  38 */   public int unitImgWidth = 0;
/*     */   
/*     */   public boolean inBattleView;
/*     */   
/*     */   public ButtonArmyBattle(String nArmy, int numOfRegiments, int iCivID, int iPosX, int iPosY, int niUnitTypeID, int nArmyID, boolean inBattleView) {
/*  43 */     init(CFG.getNumberWithSpaces(nArmy), CFG.FONT_REGULAR_SMALL, this.iTextPositionX, iPosX, iPosY, getButtonWidth(), getButtonHeight(), true, true, false, false);
/*     */     
/*  45 */     this.iUnitTypeID = niUnitTypeID;
/*  46 */     this.iArmyID = nArmyID;
/*  47 */     this.numOfRegiments = numOfRegiments;
/*  48 */     this.iCivID = iCivID;
/*  49 */     this.inBattleView = inBattleView;
/*     */     
/*  51 */     Renderer.glyphLayout.setText(Renderer.fontMain.get(CFG.FONT_REGULAR_SMALL), "" + ((ArmyManager.Data_Army)((ArrayList<ArmyManager.Data_Army>)ArmyManager.lArmy.get(this.iUnitTypeID)).get(this.iArmyID)).getAttack(iCivID));
/*  52 */     this.iAttackWidth = (int)Renderer.glyphLayout.width;
/*     */     
/*  54 */     Renderer.glyphLayout.setText(Renderer.fontMain.get(CFG.FONT_REGULAR_SMALL), "" + ((ArmyManager.Data_Army)((ArrayList<ArmyManager.Data_Army>)ArmyManager.lArmy.get(this.iUnitTypeID)).get(this.iArmyID)).getDefense(iCivID));
/*  55 */     this.iDefenseWidth = (int)Renderer.glyphLayout.width;
/*     */     
/*  57 */     this.unitImgWidth = (int)(((Image)ArmyManager.armyImages.get(((ArmyManager.Data_Army)((ArrayList)ArmyManager.lArmy.get(this.iUnitTypeID)).get(this.iArmyID)).ImageID)).getWidth() * ImageManager.getImage(Images.unitsFrameBattle).getHeight() / ((Image)ArmyManager.armyImages.get(((ArmyManager.Data_Army)((ArrayList)ArmyManager.lArmy.get(this.iUnitTypeID)).get(this.iArmyID)).ImageID)).getHeight());
/*     */   }
/*     */ 
/*     */   
/*     */   protected void drawButtonBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/*  62 */     if (getIsHovered() || isActive) {
/*  63 */       Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, ImageManager.getImage(Images.unitsFrameBattle).getWidth(), ImageManager.getImage(Images.unitsFrameBattle).getHeight());
/*     */     }
/*     */ 
/*     */     
/*     */     try {
/*  68 */       Renderer.clipViewPeek();
/*     */       
/*  70 */       Renderer.clipView_Start(oSB, getPosX() + iTranslateX, CFG.GAME_HEIGHT - getPosY() + iTranslateY, ImageManager.getImage(Images.unitsFrameBattle).getWidth(), -ImageManager.getImage(Images.unitsFrameBattle).getHeight());
/*  71 */       ((Image)ArmyManager.armyImages.get(((ArmyManager.Data_Army)((ArrayList)ArmyManager.lArmy.get(this.iUnitTypeID)).get(this.iArmyID)).ImageID)).draw(oSB, getPosX() - this.unitImgWidth / 2 + ImageManager.getImage(Images.unitsFrameBattle).getWidth() / 2 + iTranslateX, getPosY() + iTranslateY, this.unitImgWidth, ImageManager.getImage(Images.unitsFrameBattle).getHeight());
/*  72 */       Renderer.clipView_End(oSB);
/*     */       
/*  74 */       Renderer.clipViewPeek_Add(oSB);
/*  75 */     } catch (Exception ex) {
/*  76 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */     
/*  79 */     ImageManager.getImage(Images.unitsFrameBattle).draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY);
/*     */     
/*  81 */     if (isActive) {
/*  82 */       Renderer.drawBoxLineFrame(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, ImageManager.getImage(Images.unitsFrameBattle).getWidth(), ImageManager.getImage(Images.unitsFrameBattle).getHeight(), Colors.COLOR_BOX_ACTIVE);
/*  83 */     } else if (getIsHovered()) {
/*  84 */       Renderer.drawBoxLineFrame(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, ImageManager.getImage(Images.unitsFrameBattle).getWidth(), ImageManager.getImage(Images.unitsFrameBattle).getHeight(), Colors.COLOR_BOX_HOVER);
/*     */     } 
/*     */     
/*  87 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.5F));
/*  88 */     ImageManager.getImage(Images.gradientVertical).draw(oSB, getPosX() + iTranslateX, getPosY() + ImageManager.getImage(Images.unitsFrameBattle).getHeight() + iTranslateY, getWidth(), getStatsHeight());
/*  89 */     ImageManager.getImage(Images.gradientVertical).draw(oSB, getPosX() + iTranslateX, getPosY() + ImageManager.getImage(Images.unitsFrameBattle).getHeight() + iTranslateY, 1, getStatsHeight());
/*  90 */     ImageManager.getImage(Images.gradientVertical).draw(oSB, getPosX() + getWidth() - 1 + iTranslateX, getPosY() + ImageManager.getImage(Images.unitsFrameBattle).getHeight() + iTranslateY, 1, getStatsHeight());
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  96 */     oSB.setColor(Color.WHITE);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 101 */     Renderer.drawTextWithShadow(oSB, CFG.FONT_REGULAR_SMALL, getTextToDraw(), getPosX() + getWidth() / 2 - getTextWidth() / 2 + iTranslateX, getPosY() + ImageManager.getImage(Images.unitsFrameBattle).getHeight() + CFG.PADDING + iTranslateY, getColor(isActive));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static int getStatsHeight() {
/* 108 */     return CFG.TEXT_HEIGHT_SMALL + CFG.PADDING * 2;
/*     */   }
/*     */   
/*     */   public static int getButtonHeight() {
/* 112 */     return ImageManager.getImage(Images.unitsFrameBattle).getHeight() + getStatsHeight();
/*     */   }
/*     */   
/*     */   public static int getButtonWidth() {
/* 116 */     return ImageManager.getImage(Images.unitsFrameBattle).getWidth();
/*     */   }
/*     */ 
/*     */   
/*     */   public void buildElementHover() {
/* 121 */     List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 122 */     List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */     
/* 124 */     nData.add(new MenuElement_HoverElement_Type_TextTitle_BG_Center(((ArmyManager.Data_Army)((ArrayList)ArmyManager.lArmy.get(this.iUnitTypeID)).get(this.iArmyID)).Name, CFG.FONT_BOLD, Colors.HOVER_GOLD));
/*     */     
/* 126 */     nElements.add(new MenuElement_HoverElement(nData));
/* 127 */     nData.clear();
/*     */     
/* 129 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Attack") + ": ", "" + ((ArmyManager.Data_Army)((ArrayList<ArmyManager.Data_Army>)ArmyManager.lArmy.get(this.iUnitTypeID)).get(this.iArmyID)).getAttack(this.iCivID), Images.attack, CFG.FONT_REGULAR_SMALL, Colors.HOVER_GOLD));
/* 130 */     nElements.add(new MenuElement_HoverElement(nData));
/* 131 */     nData.clear();
/*     */     
/* 133 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Defense") + ": ", "" + ((ArmyManager.Data_Army)((ArrayList<ArmyManager.Data_Army>)ArmyManager.lArmy.get(this.iUnitTypeID)).get(this.iArmyID)).getDefense(this.iCivID), Images.defense, CFG.FONT_REGULAR_SMALL, Colors.HOVER_GOLD));
/* 134 */     nElements.add(new MenuElement_HoverElement(nData));
/* 135 */     nData.clear();
/*     */     
/* 137 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("MovementSpeed") + ": ", "" + ((ArmyManager.Data_Army)((ArrayList)ArmyManager.lArmy.get(this.iUnitTypeID)).get(this.iArmyID)).MovementSpeed, Images.movementSpeed, CFG.FONT_REGULAR_SMALL, Colors.HOVER_GOLD));
/* 138 */     nElements.add(new MenuElement_HoverElement(nData));
/* 139 */     nData.clear();
/*     */     
/* 141 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("AttackRange") + ": ", "" + ((ArmyManager.Data_Army)((ArrayList)ArmyManager.lArmy.get(this.iUnitTypeID)).get(this.iArmyID)).AttackRange, Images.attack, CFG.FONT_REGULAR_SMALL, Colors.HOVER_GOLD));
/* 142 */     nElements.add(new MenuElement_HoverElement(nData));
/* 143 */     nData.clear();
/*     */     
/* 145 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("SiegeAbility") + ": ", "" + CFG.getPrecision2(((ArmyManager.Data_Army)((ArrayList)ArmyManager.lArmy.get(this.iUnitTypeID)).get(this.iArmyID)).SiegeProgress, 100), Images.siege, CFG.FONT_REGULAR_SMALL, Colors.HOVER_GOLD));
/* 146 */     nElements.add(new MenuElement_HoverElement(nData));
/* 147 */     nData.clear();
/*     */     
/* 149 */     nData.add(new MenuElement_HoverElement_Type_Line());
/* 150 */     nElements.add(new MenuElement_HoverElement(nData));
/* 151 */     nData.clear();
/*     */     
/* 153 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("BattlePosition") + ": ", CFG.FONT_REGULAR_SMALL));
/* 154 */     nData.add(new MenuElement_HoverElement_Type_Text("" + ((((ArmyManager.Data_UnitTypes)ArmyManager.lUnitsTypes.get(this.iUnitTypeID)).Line == 0 || ((ArmyManager.Data_UnitTypes)ArmyManager.lUnitsTypes.get(this.iUnitTypeID)).Line == 1) ? Game.lang.get("FirstLine") : ((((ArmyManager.Data_UnitTypes)ArmyManager.lUnitsTypes.get(this.iUnitTypeID)).Line == 2) ? Game.lang.get("Support") : Game.lang.get("ThirdLine"))), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 155 */     nElements.add(new MenuElement_HoverElement(nData));
/* 156 */     nData.clear();
/*     */     
/* 158 */     nData.add(new MenuElement_HoverElement_Type_Line());
/* 159 */     nElements.add(new MenuElement_HoverElement(nData));
/* 160 */     nData.clear();
/*     */     
/* 162 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Manpower") + ": ", CFG.FONT_REGULAR_SMALL));
/* 163 */     nData.add(new MenuElement_HoverElement_Type_Text("" + getText(), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 164 */     nData.add(new MenuElement_HoverElement_Type_Text("/" + (((Game_Ages.Data_Ages)Game.gameAges.lAges.get(Game_Calendar.CURRENT_AGEID)).REGIMENT_SIZE * this.numOfRegiments), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT2));
/* 165 */     nData.add(new MenuElement_HoverElement_Type_Image(Game_Calendar.IMG_MANPOWER, CFG.PADDING, 0));
/* 166 */     nElements.add(new MenuElement_HoverElement(nData));
/* 167 */     nData.clear();
/*     */ 
/*     */     
/* 170 */     if (this.inBattleView) {
/* 171 */       this.menuElementHover = new MenuElement_Hover(nElements)
/*     */         {
/*     */           public int getMinPosX() {
/* 174 */             return InGame_Battle.HOVER_POSX;
/*     */           }
/*     */ 
/*     */           
/*     */           public void draw(SpriteBatch oSB, int nPosX, int nPosY) {
/* 179 */             nPosY = InGame_Battle.HOVER_POSY + (CFG.GAME_HEIGHT - InGame_Battle.HOVER_POSY) / 2 - this.iHeight / 2;
/* 180 */             super.draw(oSB, nPosX, nPosY);
/*     */           }
/*     */         };
/*     */     } else {
/*     */       
/* 185 */       this.menuElementHover = new MenuElement_Hover(nElements);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\button\ButtonArmyBattle.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */