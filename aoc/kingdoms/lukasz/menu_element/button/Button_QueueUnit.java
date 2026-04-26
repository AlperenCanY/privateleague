/*     */ package aoc.kingdoms.lukasz.menu_element.button;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.map.army.ArmyManager;
/*     */ import aoc.kingdoms.lukasz.map.army.ArmyRecruit;
/*     */ import aoc.kingdoms.lukasz.map.province.ProvinceDraw;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Button_TextBonus;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Flag;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Line;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG_Center;
/*     */ import aoc.kingdoms.lukasz.textures.Image;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.Gdx;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class Button_QueueUnit
/*     */   extends Button
/*     */ {
/*     */   public ArmyRecruit armyRecruit;
/*     */   
/*     */   public Button_QueueUnit(int nPosX, int nPosY, ArmyRecruit armyRecruit) {
/*  37 */     init((String)null, CFG.FONT_BOLD_SMALL, -1, nPosX, nPosY, ImageManager.getImage(Images.unitsFrameMap).getWidth(), ImageManager.getImage(Images.unitsFrameMap).getHeight(), true, true, false, false);
/*  38 */     this.armyRecruit = armyRecruit;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void drawButtonBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/*  43 */     Image progressBarFrame = ImageManager.getImage(Images.progressBarFrame);
/*  44 */     Image progressBarFrameMask = ImageManager.getImage(Images.progressBarFrameMask);
/*  45 */     Image unitsFrameMap = ImageManager.getImage(Images.unitsFrameMap);
/*     */     
/*  47 */     oSB.setShader(Renderer.shaderAlpha);
/*     */     
/*  49 */     ((Image)ArmyManager.armyImages.get(((ArmyManager.Data_Army)((ArrayList)ArmyManager.lArmy.get(this.armyRecruit.unitID)).get(this.armyRecruit.armyID)).ImageID)).getTexture().bind(1);
/*  50 */     Gdx.gl.glActiveTexture(33984);
/*     */     
/*  52 */     ImageManager.getImage(Images.unitsFrameMapMask).draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY);
/*  53 */     oSB.flush();
/*  54 */     oSB.setShader(Renderer.shaderDefault);
/*     */     
/*  56 */     unitsFrameMap.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY);
/*     */     
/*  58 */     int tCenterX = (progressBarFrame.getWidth() - progressBarFrameMask.getWidth()) / 2;
/*  59 */     int tCenterY = (progressBarFrame.getHeight() - progressBarFrameMask.getHeight()) / 2;
/*     */     
/*  61 */     oSB.setColor(new Color(ProvinceDraw.progressBarBG));
/*  62 */     progressBarFrameMask.draw(oSB, 
/*  63 */         getPosX() + iTranslateX + tCenterX, 
/*  64 */         getPosY() + iTranslateY + unitsFrameMap.getHeight() - progressBarFrame.getHeight() + tCenterY);
/*     */     
/*  66 */     oSB.setColor(ProvinceDraw.progressBar);
/*  67 */     progressBarFrameMask.draw(oSB, 
/*  68 */         getPosX() + iTranslateX + tCenterX, 
/*  69 */         getPosY() + iTranslateY + unitsFrameMap.getHeight() - progressBarFrame.getHeight() + tCenterY, 
/*  70 */         (int)Math.max(1.0F, progressBarFrameMask.getWidth() * (((ArmyManager.Data_Army)((ArrayList)ArmyManager.lArmy.get(this.armyRecruit.unitID)).get(this.armyRecruit.armyID)).RecruitmentTime - this.armyRecruit.timeLeft) / ((ArmyManager.Data_Army)((ArrayList)ArmyManager.lArmy.get(this.armyRecruit.unitID)).get(this.armyRecruit.armyID)).RecruitmentTime), progressBarFrameMask
/*  71 */         .getHeight());
/*     */     
/*  73 */     oSB.setColor(Color.WHITE);
/*     */     
/*  75 */     progressBarFrame.draw(oSB, 
/*  76 */         getPosX() + iTranslateX + unitsFrameMap.getWidth() / 2 - progressBarFrame.getWidth() / 2, 
/*  77 */         getPosY() + iTranslateY + unitsFrameMap.getHeight() - progressBarFrame.getHeight());
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {}
/*     */ 
/*     */ 
/*     */   
/*     */   public void actionElement() {
/*  87 */     Game.mapCoords.centerToProvinceID(this.armyRecruit.provinceID);
/*     */   }
/*     */ 
/*     */   
/*     */   public void actionElementPPM() {
/*  92 */     Game.getCiv(Game.player.iCivID).cancelRecruitArmy(this.armyRecruit.provinceID);
/*     */   }
/*     */ 
/*     */   
/*     */   public void buildElementHover() {
/*  97 */     List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  98 */     List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */     
/* 100 */     nData.add(new MenuElement_HoverElement_Type_TextTitle_BG_Center(((ArmyManager.Data_Army)((ArrayList)ArmyManager.lArmy.get(this.armyRecruit.unitID)).get(this.armyRecruit.armyID)).Name, CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 101 */     nElements.add(new MenuElement_HoverElement(nData));
/* 102 */     nData.clear();
/*     */     
/* 104 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Attack") + ": ", "" + ((ArmyManager.Data_Army)((ArrayList<ArmyManager.Data_Army>)ArmyManager.lArmy.get(this.armyRecruit.unitID)).get(this.armyRecruit.armyID)).getAttack(Game.player.iCivID), Images.attack, CFG.FONT_REGULAR_SMALL, Colors.HOVER_GOLD));
/* 105 */     nElements.add(new MenuElement_HoverElement(nData));
/* 106 */     nData.clear();
/*     */     
/* 108 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Defense") + ": ", "" + ((ArmyManager.Data_Army)((ArrayList<ArmyManager.Data_Army>)ArmyManager.lArmy.get(this.armyRecruit.unitID)).get(this.armyRecruit.armyID)).getDefense(Game.player.iCivID), Images.defense, CFG.FONT_REGULAR_SMALL, Colors.HOVER_GOLD));
/* 109 */     nElements.add(new MenuElement_HoverElement(nData));
/* 110 */     nData.clear();
/*     */     
/* 112 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("MovementSpeed") + ": ", "" + ((ArmyManager.Data_Army)((ArrayList)ArmyManager.lArmy.get(this.armyRecruit.unitID)).get(this.armyRecruit.armyID)).MovementSpeed, Images.movementSpeed, CFG.FONT_REGULAR_SMALL, Colors.HOVER_GOLD));
/* 113 */     nElements.add(new MenuElement_HoverElement(nData));
/* 114 */     nData.clear();
/*     */     
/* 116 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("AttackRange") + ": ", "" + ((ArmyManager.Data_Army)((ArrayList)ArmyManager.lArmy.get(this.armyRecruit.unitID)).get(this.armyRecruit.armyID)).AttackRange, Images.attack, CFG.FONT_REGULAR_SMALL, Colors.HOVER_GOLD));
/* 117 */     nElements.add(new MenuElement_HoverElement(nData));
/* 118 */     nData.clear();
/*     */     
/* 120 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("SiegeAbility") + ": ", "" + CFG.getPrecision2(((ArmyManager.Data_Army)((ArrayList)ArmyManager.lArmy.get(this.armyRecruit.unitID)).get(this.armyRecruit.armyID)).SiegeProgress, 100), Images.siege, CFG.FONT_REGULAR_SMALL, Colors.HOVER_GOLD));
/* 121 */     nElements.add(new MenuElement_HoverElement(nData));
/* 122 */     nData.clear();
/*     */     
/* 124 */     nData.add(new MenuElement_HoverElement_Type_Line());
/* 125 */     nElements.add(new MenuElement_HoverElement(nData));
/* 126 */     nData.clear();
/*     */     
/* 128 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("BattlePosition") + ": ", CFG.FONT_REGULAR_SMALL));
/* 129 */     nData.add(new MenuElement_HoverElement_Type_Text("" + ((((ArmyManager.Data_UnitTypes)ArmyManager.lUnitsTypes.get(this.armyRecruit.unitID)).Line == 0 || ((ArmyManager.Data_UnitTypes)ArmyManager.lUnitsTypes.get(this.armyRecruit.unitID)).Line == 1) ? Game.lang.get("FirstLine") : ((((ArmyManager.Data_UnitTypes)ArmyManager.lUnitsTypes.get(this.armyRecruit.unitID)).Line == 2) ? Game.lang.get("Support") : Game.lang.get("ThirdLine"))), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 130 */     nElements.add(new MenuElement_HoverElement(nData));
/* 131 */     nData.clear();
/*     */     
/* 133 */     nData.add(new MenuElement_HoverElement_Type_Line());
/* 134 */     nElements.add(new MenuElement_HoverElement(nData));
/* 135 */     nData.clear();
/*     */     
/* 137 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.getProvince(this.armyRecruit.provinceID).getProvinceName(), Colors.HOVER_GOLD));
/* 138 */     nData.add(new MenuElement_HoverElement_Type_Flag(Game.getProvince(this.armyRecruit.provinceID).getCivID(), CFG.PADDING, 0));
/* 139 */     nElements.add(new MenuElement_HoverElement(nData));
/* 140 */     nData.clear();
/*     */     
/* 142 */     this.menuElementHover = new MenuElement_Hover(nElements);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\button\Button_QueueUnit.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */