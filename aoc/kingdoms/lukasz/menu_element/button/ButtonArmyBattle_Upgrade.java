/*     */ package aoc.kingdoms.lukasz.menu_element.button;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Ages;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*     */ import aoc.kingdoms.lukasz.map.army.ArmyManager;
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
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG_Clear;
/*     */ import aoc.kingdoms.lukasz.menusInGame.InGame_Armies;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ public class ButtonArmyBattle_Upgrade
/*     */   extends ButtonArmyBattle
/*     */ {
/*     */   public String key;
/*     */   
/*     */   public ButtonArmyBattle_Upgrade(String nArmy, int numOfRegiments, int iCivID, int iPosX, int iPosY, int niUnitTypeID, int nArmyID, boolean inBattleView, String key) {
/*  35 */     super(nArmy, numOfRegiments, iCivID, iPosX, iPosY, niUnitTypeID, nArmyID, inBattleView);
/*     */     
/*  37 */     this.key = key;
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {
/*  42 */     super.draw(oSB, iTranslateX, iTranslateY, isActive, scrollableY);
/*     */     
/*  44 */     if (getIsHovered()) {
/*  45 */       oSB.setColor(Color.WHITE);
/*     */     } else {
/*  47 */       oSB.setColor(new Color(1.0F, 1.0F, 1.0F, 0.75F));
/*     */     } 
/*     */     
/*  50 */     ImageManager.getImage(Images.upgrade).draw(oSB, getPosX() + getWidth() / 2 - ImageManager.getImage(Images.upgrade).getWidth() / 2 + iTranslateX, getPosY() + ImageManager.getImage(Images.unitsFrameBattle).getHeight() / 2 - ImageManager.getImage(Images.upgrade).getHeight() / 2 + iTranslateY);
/*     */     
/*  52 */     oSB.setColor(Color.WHITE);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void actionElement() {
/*  58 */     Game.ArmyPos nArmyPos = Game.findArmy_FullCheck(Game.player.iCivID, this.key);
/*     */     
/*  60 */     if (nArmyPos != null) {
/*  61 */       if ((Game.getCiv(Game.player.iCivID)).fGold < ArmyManager.getUpgradeRegimentCost(Game.player.iCivID)) {
/*  62 */         Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientGold") + ": ", CFG.getPrecision2(ArmyManager.getUpgradeRegimentCost(Game.player.iCivID), 100), Images.gold);
/*     */       } else {
/*     */         
/*  65 */         ArmyManager.upgradeDivisionArmy(Game.player.iCivID, this.iUnitTypeID, this.iArmyID, nArmyPos.iProvinceID, nArmyPos.iID);
/*     */         
/*  67 */         Game.menuManager.addToastGold_Short(Game.lang.get("RegimentsUpgraded"), Images.upgrade);
/*     */         
/*  69 */         Game.menuManager.rebuildInGame_Armies(false, true);
/*  70 */         Game.menuManager.setVisibleInGame_Armies(true);
/*  71 */         InGame_Armies.lTime = 0L;
/*     */       } 
/*     */     } else {
/*     */       
/*  75 */       Game.menuManager.addToast_Error(Game.lang.get("ArmyNotFound"));
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void buildElementHover() {
/*  81 */     List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  82 */     List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */     
/*  84 */     nData.add(new MenuElement_HoverElement_Type_TextTitle_BG_Center(((ArmyManager.Data_Army)((ArrayList)ArmyManager.lArmy.get(this.iUnitTypeID)).get(this.iArmyID)).Name, CFG.FONT_BOLD, Colors.HOVER_GOLD));
/*     */     
/*  86 */     nElements.add(new MenuElement_HoverElement(nData));
/*  87 */     nData.clear();
/*     */     
/*  89 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Attack") + ": ", "" + ((ArmyManager.Data_Army)((ArrayList<ArmyManager.Data_Army>)ArmyManager.lArmy.get(this.iUnitTypeID)).get(this.iArmyID)).getAttack(this.iCivID), Images.attack, CFG.FONT_REGULAR_SMALL, Colors.HOVER_GOLD));
/*  90 */     nElements.add(new MenuElement_HoverElement(nData));
/*  91 */     nData.clear();
/*     */     
/*  93 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Defense") + ": ", "" + ((ArmyManager.Data_Army)((ArrayList<ArmyManager.Data_Army>)ArmyManager.lArmy.get(this.iUnitTypeID)).get(this.iArmyID)).getDefense(this.iCivID), Images.defense, CFG.FONT_REGULAR_SMALL, Colors.HOVER_GOLD));
/*  94 */     nElements.add(new MenuElement_HoverElement(nData));
/*  95 */     nData.clear();
/*     */     
/*  97 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("MovementSpeed") + ": ", "" + ((ArmyManager.Data_Army)((ArrayList)ArmyManager.lArmy.get(this.iUnitTypeID)).get(this.iArmyID)).MovementSpeed, Images.movementSpeed, CFG.FONT_REGULAR_SMALL, Colors.HOVER_GOLD));
/*  98 */     nElements.add(new MenuElement_HoverElement(nData));
/*  99 */     nData.clear();
/*     */     
/* 101 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("AttackRange") + ": ", "" + ((ArmyManager.Data_Army)((ArrayList)ArmyManager.lArmy.get(this.iUnitTypeID)).get(this.iArmyID)).AttackRange, Images.attack, CFG.FONT_REGULAR_SMALL, Colors.HOVER_GOLD));
/* 102 */     nElements.add(new MenuElement_HoverElement(nData));
/* 103 */     nData.clear();
/*     */     
/* 105 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("SiegeAbility") + ": ", "" + CFG.getPrecision2(((ArmyManager.Data_Army)((ArrayList)ArmyManager.lArmy.get(this.iUnitTypeID)).get(this.iArmyID)).SiegeProgress, 100), Images.siege, CFG.FONT_REGULAR_SMALL, Colors.HOVER_GOLD));
/* 106 */     nElements.add(new MenuElement_HoverElement(nData));
/* 107 */     nData.clear();
/*     */     
/* 109 */     nData.add(new MenuElement_HoverElement_Type_Line());
/* 110 */     nElements.add(new MenuElement_HoverElement(nData));
/* 111 */     nData.clear();
/*     */     
/* 113 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("BattlePosition") + ": ", CFG.FONT_REGULAR_SMALL));
/* 114 */     nData.add(new MenuElement_HoverElement_Type_Text("" + ((((ArmyManager.Data_UnitTypes)ArmyManager.lUnitsTypes.get(this.iUnitTypeID)).Line == 0 || ((ArmyManager.Data_UnitTypes)ArmyManager.lUnitsTypes.get(this.iUnitTypeID)).Line == 1) ? Game.lang.get("FirstLine") : ((((ArmyManager.Data_UnitTypes)ArmyManager.lUnitsTypes.get(this.iUnitTypeID)).Line == 2) ? Game.lang.get("Support") : Game.lang.get("ThirdLine"))), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 115 */     nElements.add(new MenuElement_HoverElement(nData));
/* 116 */     nData.clear();
/*     */     
/* 118 */     nData.add(new MenuElement_HoverElement_Type_Line());
/* 119 */     nElements.add(new MenuElement_HoverElement(nData));
/* 120 */     nData.clear();
/*     */     
/* 122 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Manpower") + ": ", CFG.FONT_REGULAR_SMALL));
/* 123 */     nData.add(new MenuElement_HoverElement_Type_Text("" + getText(), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 124 */     nData.add(new MenuElement_HoverElement_Type_Text("/" + (((Game_Ages.Data_Ages)Game.gameAges.lAges.get(Game_Calendar.CURRENT_AGEID)).REGIMENT_SIZE * this.numOfRegiments), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT2));
/* 125 */     nData.add(new MenuElement_HoverElement_Type_Image(Game_Calendar.IMG_MANPOWER, CFG.PADDING, 0));
/* 126 */     nElements.add(new MenuElement_HoverElement(nData));
/* 127 */     nData.clear();
/*     */     
/* 129 */     nData.add(new MenuElement_HoverElement_Type_Empty());
/* 130 */     nElements.add(new MenuElement_HoverElement(nData));
/* 131 */     nData.clear();
/*     */     
/* 133 */     int nArmyID = ArmyManager.getUpgradeMaxArmyID(Game.player.iCivID, this.iUnitTypeID, this.iArmyID);
/*     */     
/* 135 */     nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("Upgrade") + ": ", CFG.FONT_BOLD, Colors.HOVER_LEFT));
/* 136 */     nData.add(new MenuElement_HoverElement_Type_TextTitle_BG_Clear(((ArmyManager.Data_Army)((ArrayList)ArmyManager.lArmy.get(this.iUnitTypeID)).get(nArmyID)).Name, CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 137 */     nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.upgrade, CFG.PADDING, 0));
/* 138 */     nElements.add(new MenuElement_HoverElement(nData));
/* 139 */     nData.clear();
/*     */     
/* 141 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Attack") + ": ", CFG.FONT_REGULAR_SMALL));
/* 142 */     nData.add(new MenuElement_HoverElement_Type_Text("" + ((ArmyManager.Data_Army)((ArrayList<ArmyManager.Data_Army>)ArmyManager.lArmy.get(this.iUnitTypeID)).get(nArmyID)).getAttack(this.iCivID), CFG.FONT_BOLD_SMALL, Colors.HOVER_RIGHT));
/* 143 */     nData.add(new MenuElement_HoverElement_Type_Image(Images.attack, CFG.PADDING, 0));
/* 144 */     nElements.add(new MenuElement_HoverElement(nData));
/* 145 */     nData.clear();
/*     */     
/* 147 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Defense") + ": ", CFG.FONT_REGULAR_SMALL));
/* 148 */     nData.add(new MenuElement_HoverElement_Type_Text("" + ((ArmyManager.Data_Army)((ArrayList<ArmyManager.Data_Army>)ArmyManager.lArmy.get(this.iUnitTypeID)).get(nArmyID)).getDefense(this.iCivID), CFG.FONT_BOLD_SMALL, Colors.HOVER_RIGHT));
/* 149 */     nData.add(new MenuElement_HoverElement_Type_Image(Images.defense, CFG.PADDING, 0));
/* 150 */     nElements.add(new MenuElement_HoverElement(nData));
/* 151 */     nData.clear();
/*     */     
/* 153 */     nData.add(new MenuElement_HoverElement_Type_Line());
/* 154 */     nElements.add(new MenuElement_HoverElement(nData));
/* 155 */     nData.clear();
/*     */     
/* 157 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("NumberOfRegiments") + ": ", CFG.FONT_REGULAR_SMALL));
/* 158 */     nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(this.numOfRegiments, 1), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 159 */     nData.add(new MenuElement_HoverElement_Type_Image(Game_Calendar.IMG_MANPOWER, CFG.PADDING, 0));
/* 160 */     nElements.add(new MenuElement_HoverElement(nData));
/* 161 */     nData.clear();
/*     */     
/* 163 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Cost") + ": ", CFG.FONT_REGULAR_SMALL));
/* 164 */     nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(ArmyManager.getUpgradeRegimentCost(Game.player.iCivID) * this.numOfRegiments, 100), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 165 */     nData.add(new MenuElement_HoverElement_Type_Image(Images.gold, CFG.PADDING, 0));
/* 166 */     nElements.add(new MenuElement_HoverElement(nData));
/* 167 */     nData.clear();
/*     */     
/* 169 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("CostPerRegiment") + ": ", CFG.FONT_REGULAR_SMALL));
/* 170 */     nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(ArmyManager.getUpgradeRegimentCost(Game.player.iCivID), 100), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 171 */     nData.add(new MenuElement_HoverElement_Type_Image(Images.gold, CFG.PADDING, 0));
/* 172 */     nElements.add(new MenuElement_HoverElement(nData));
/* 173 */     nData.clear();
/*     */     
/* 175 */     this.menuElementHover = new MenuElement_Hover(nElements);
/*     */   }
/*     */ 
/*     */   
/*     */   public int getSFX() {
/* 180 */     return Game.soundsManager.getRecruitArmy();
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\button\ButtonArmyBattle_Upgrade.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */