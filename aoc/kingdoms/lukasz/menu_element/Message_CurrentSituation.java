/*     */ package aoc.kingdoms.lukasz.menu_element;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.Button;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Image;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Line;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG;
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
/*     */ public class Message_CurrentSituation
/*     */   extends Button
/*     */ {
/*  29 */   public int lastValue = -997654;
/*     */   
/*     */   public Message_CurrentSituation(int iPosX, int iPosY) {
/*  32 */     init("", CFG.FONT_REGULAR, this.iTextPositionX, iPosX, iPosY, ImageManager.getImage(Images.currentSituationBG).getWidth(), ImageManager.getImage(Images.currentSituationBG).getHeight(), true, true, false, false);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void drawButtonBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/*  37 */     ImageManager.getImage(Images.currentSituationBG).draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY);
/*     */     
/*  39 */     if (getIsHovered()) {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*  45 */       oSB.setColor(new Color(1.0F, 1.0F, 1.0F, 0.2F));
/*     */       
/*  47 */       oSB.setShader(Renderer.shaderAlpha);
/*     */       
/*  49 */       Images.gradientXY.getTexture().bind(1);
/*  50 */       Gdx.gl.glActiveTexture(33984);
/*     */       
/*  52 */       ImageManager.getImage(Images.currentSituationBG).draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY);
/*     */       
/*  54 */       oSB.flush();
/*  55 */       oSB.setShader(Renderer.shaderDefault);
/*     */       
/*  57 */       oSB.setColor(Color.WHITE);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   protected void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/*  63 */     Renderer.drawText(oSB, this.fontID, getTextToDraw(), getPosX() + getWidth() / 2 - this.iTextWidth / 2 + iTranslateX, getPosY() + getHeight() / 2 - this.iTextHeight / 2 + iTranslateY, getColor(isActive));
/*     */   }
/*     */ 
/*     */   
/*     */   protected Color getColor(boolean isActive) {
/*  68 */     if (isActive) {
/*  69 */       return Colors.TEXT_CURRENT_SITUATION_ACTIVE;
/*     */     }
/*  71 */     if (getIsHovered()) {
/*  72 */       return Colors.TEXT_CURRENT_SITUATION_HOVER;
/*     */     }
/*     */     
/*  75 */     return Colors.TEXT_CURRENT_SITUATION;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getTextToDraw() {
/*  80 */     if (this.lastValue != Game.player.currSituation.currentSituationNum) {
/*  81 */       setText("" + Game.player.currSituation.currentSituationNum);
/*  82 */       this.lastValue = Game.player.currSituation.currentSituationNum;
/*     */     } 
/*     */     
/*  85 */     return super.getTextToDraw();
/*     */   }
/*     */ 
/*     */   
/*     */   public void buildElementHover() {
/*  90 */     List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  91 */     List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */     
/*  93 */     nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("CurrentSituation"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/*  94 */     nElements.add(new MenuElement_HoverElement(nData));
/*  95 */     nData.clear();
/*     */     
/*  97 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Messages") + ": ", CFG.FONT_REGULAR_SMALL));
/*  98 */     nData.add(new MenuElement_HoverElement_Type_Text("" + Game.player.currSituation.currentSituationNum, CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/*  99 */     nElements.add(new MenuElement_HoverElement(nData));
/* 100 */     nData.clear();
/*     */     
/* 102 */     if (Game.player.currSituation.currentSituationNum > 0) {
/* 103 */       nData.add(new MenuElement_HoverElement_Type_Line());
/* 104 */       nElements.add(new MenuElement_HoverElement(nData));
/* 105 */       nData.clear();
/*     */       
/* 107 */       if (Game.player.currSituation.noActiveResearch) {
/* 108 */         nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("NoActiveResearch"), CFG.FONT_REGULAR_SMALL));
/* 109 */         nData.add(new MenuElement_HoverElement_Type_Image(Game_Calendar.IMG_TECHNOLOGY, CFG.PADDING, 0));
/* 110 */         nElements.add(new MenuElement_HoverElement(nData));
/* 111 */         nData.clear();
/*     */       } 
/*     */       
/* 114 */       if (Game.player.currSituation.maxAmountOfGold) {
/* 115 */         nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("MaximumAmountOfGold") + ": ", CFG.FONT_REGULAR_SMALL));
/* 116 */         nData.add(new MenuElement_HoverElement_Type_Text(CFG.getPrecision2((Game.getCiv(Game.player.iCivID)).fGold, 1) + " / " + CFG.getPrecision2(Game.getMaxAmountOfGold(Game.player.iCivID), 1), CFG.FONT_BOLD_SMALL, Colors.COLOR_TEXT_MODIFIER_NEGATIVE));
/* 117 */         nData.add(new MenuElement_HoverElement_Type_Image(Images.gold, CFG.PADDING, 0));
/* 118 */         nElements.add(new MenuElement_HoverElement(nData));
/* 119 */         nData.clear();
/*     */       } 
/*     */       
/* 122 */       if (Game.player.currSituation.missionCanBeUnlocked) {
/* 123 */         nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Missions") + ": " + Game.lang.get("Available"), CFG.FONT_REGULAR_SMALL));
/* 124 */         nData.add(new MenuElement_HoverElement_Type_Image(Images.missions, CFG.PADDING, 0));
/* 125 */         nElements.add(new MenuElement_HoverElement(nData));
/* 126 */         nData.clear();
/*     */       } 
/*     */       
/* 129 */       if (Game.player.currSituation.chooseRivals) {
/* 130 */         nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("ChooseYourRivals"), CFG.FONT_REGULAR_SMALL));
/* 131 */         nData.add(new MenuElement_HoverElement_Type_Image(Images.rivals, CFG.PADDING, 0));
/* 132 */         nElements.add(new MenuElement_HoverElement(nData));
/* 133 */         nData.clear();
/*     */       } 
/*     */       
/* 136 */       if (Game.player.currSituation.newLawAvailable) {
/* 137 */         nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Law") + ": ", CFG.FONT_REGULAR_SMALL));
/* 138 */         nData.add(new MenuElement_HoverElement_Type_Text("" + Game.lang.get("Unlocked"), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 139 */         nData.add(new MenuElement_HoverElement_Type_Image(Images.law, CFG.PADDING, 0));
/* 140 */         nElements.add(new MenuElement_HoverElement(nData));
/* 141 */         nData.clear();
/*     */       } 
/*     */       
/* 144 */       if (Game.player.currSituation.availableAdvantage) {
/* 145 */         nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("AdvantagePoints") + ": ", CFG.FONT_REGULAR_SMALL));
/* 146 */         nData.add(new MenuElement_HoverElement_Type_Text("" + Game.getCiv(Game.player.iCivID).getAdvantagePoints(), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 147 */         nData.add(new MenuElement_HoverElement_Type_Image(Images.advantages, CFG.PADDING, 0));
/* 148 */         nElements.add(new MenuElement_HoverElement(nData));
/* 149 */         nData.clear();
/*     */       } 
/*     */       
/* 152 */       if (Game.player.currSituation.highInflation) {
/* 153 */         nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("HighInflation") + ": ", CFG.FONT_REGULAR_SMALL));
/* 154 */         nData.add(new MenuElement_HoverElement_Type_Text(CFG.getPrecision2(Game.getCiv(Game.player.iCivID).getInflation() * 100.0F, 100) + "%", CFG.FONT_BOLD_SMALL, Colors.COLOR_TEXT_MODIFIER_NEGATIVE));
/* 155 */         nData.add(new MenuElement_HoverElement_Type_Image(Images.inflation, CFG.PADDING, 0));
/* 156 */         nElements.add(new MenuElement_HoverElement(nData));
/* 157 */         nData.clear();
/*     */       } 
/*     */       
/* 160 */       if (Game.player.currSituation.nonCoreProvinces) {
/* 161 */         nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("NonCoreProvince"), CFG.FONT_REGULAR_SMALL));
/* 162 */         nData.add(new MenuElement_HoverElement_Type_Image(Images.core, CFG.PADDING, 0));
/* 163 */         nElements.add(new MenuElement_HoverElement(nData));
/* 164 */         nData.clear();
/*     */       } 
/*     */       
/* 167 */       if (Game.player.currSituation.differentReligionProvinces) {
/* 168 */         nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("DifferentReligion"), CFG.FONT_REGULAR_SMALL));
/* 169 */         nData.add(new MenuElement_HoverElement_Type_Image(Images.religion, CFG.PADDING, 0));
/* 170 */         nElements.add(new MenuElement_HoverElement(nData));
/* 171 */         nData.clear();
/*     */       } 
/*     */       
/* 174 */       if (Game.player.currSituation.availableCivilizationLegacy) {
/* 175 */         nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("AvailableCivilizationLegacy"), CFG.FONT_REGULAR_SMALL));
/* 176 */         nData.add(new MenuElement_HoverElement_Type_Image(Images.legacy, CFG.PADDING, 0));
/* 177 */         nElements.add(new MenuElement_HoverElement(nData));
/* 178 */         nData.clear();
/*     */       } 
/*     */       
/* 181 */       if (Game.player.currSituation.noAdvisor > 0) {
/* 182 */         nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("NoAdvisor"), CFG.FONT_REGULAR_SMALL));
/* 183 */         nData.add(new MenuElement_HoverElement_Type_Image(Images.skill, CFG.PADDING, 0));
/* 184 */         nElements.add(new MenuElement_HoverElement(nData));
/* 185 */         nData.clear();
/*     */       } 
/*     */       
/* 188 */       if (Game.player.currSituation.promoteAdvisor > 0) {
/* 189 */         nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("PromoteAdvisor"), CFG.FONT_REGULAR_SMALL));
/* 190 */         nData.add(new MenuElement_HoverElement_Type_Image(Images.skill, CFG.PADDING, 0));
/* 191 */         nElements.add(new MenuElement_HoverElement(nData));
/* 192 */         nData.clear();
/*     */       } 
/*     */       
/* 195 */       if (Game.player.currSituation.lackOfGeneral) {
/* 196 */         nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("LackOfGeneral"), CFG.FONT_REGULAR_SMALL));
/* 197 */         nData.add(new MenuElement_HoverElement_Type_Image(Images.general, CFG.PADDING, 0));
/* 198 */         nElements.add(new MenuElement_HoverElement(nData));
/* 199 */         nData.clear();
/*     */       } 
/*     */       
/* 202 */       if (Game.player.currSituation.upgradeCapitalCity) {
/* 203 */         nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("UpgradeCapitalCity"), CFG.FONT_REGULAR_SMALL));
/* 204 */         nData.add(new MenuElement_HoverElement_Type_Image(Images.capital, CFG.PADDING, 0));
/* 205 */         nElements.add(new MenuElement_HoverElement(nData));
/* 206 */         nData.clear();
/*     */       } 
/*     */       
/* 209 */       if (Game.player.currSituation.upgradeSupremeCourt) {
/* 210 */         nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("UpgradeSupremeCourt"), CFG.FONT_REGULAR_SMALL));
/* 211 */         nData.add(new MenuElement_HoverElement_Type_Image(Images.stability, CFG.PADDING, 0));
/* 212 */         nElements.add(new MenuElement_HoverElement(nData));
/* 213 */         nData.clear();
/*     */       } 
/*     */       
/* 216 */       if (Game.player.currSituation.militaryAcademyCanBeUpgraded) {
/* 217 */         nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("UpgradeMilitaryAcademy"), CFG.FONT_REGULAR_SMALL));
/* 218 */         nData.add(new MenuElement_HoverElement_Type_Image(Game_Calendar.IMG_MANPOWER, CFG.PADDING, 0));
/* 219 */         nElements.add(new MenuElement_HoverElement(nData));
/* 220 */         nData.clear();
/*     */       } 
/*     */       
/* 223 */       if (Game.player.currSituation.militaryAcademyForGeneralsCanBeUpgraded) {
/* 224 */         nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("UpgradeMilitaryAcademyForGenerals"), CFG.FONT_REGULAR_SMALL));
/* 225 */         nData.add(new MenuElement_HoverElement_Type_Image(Images.general, CFG.PADDING, 0));
/* 226 */         nElements.add(new MenuElement_HoverElement(nData));
/* 227 */         nData.clear();
/*     */       } 
/*     */       
/* 230 */       if (Game.player.currSituation.upgradeNuclearReactor) {
/* 231 */         nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("UpgradeNuclearReactor"), CFG.FONT_REGULAR_SMALL));
/* 232 */         nData.add(new MenuElement_HoverElement_Type_Image(Images.nuke, CFG.PADDING, 0));
/* 233 */         nElements.add(new MenuElement_HoverElement(nData));
/* 234 */         nData.clear();
/*     */       } 
/*     */       
/* 237 */       if (Game.player.currSituation.wonderCanBeBuilt) {
/* 238 */         nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("AWonderCanBeBuilt"), CFG.FONT_REGULAR_SMALL));
/* 239 */         nData.add(new MenuElement_HoverElement_Type_Image(Images.mapModesWonders, CFG.PADDING, 0));
/* 240 */         nElements.add(new MenuElement_HoverElement(nData));
/* 241 */         nData.clear();
/*     */       } 
/*     */     } 
/*     */     
/* 245 */     this.menuElementHover = new MenuElement_Hover(nElements);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\Message_CurrentSituation.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */