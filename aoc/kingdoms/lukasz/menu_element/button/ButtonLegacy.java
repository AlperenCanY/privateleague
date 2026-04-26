/*      */ package aoc.kingdoms.lukasz.menu_element.button;
/*      */ 
/*      */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*      */ import aoc.kingdoms.lukasz.jakowski.Game;
/*      */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*      */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*      */ import aoc.kingdoms.lukasz.map.LegacyManager;
/*      */ import aoc.kingdoms.lukasz.map.province.ProvinceDraw;
/*      */ import aoc.kingdoms.lukasz.menu.Colors;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Image;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Line;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG_Clear;
/*      */ import aoc.kingdoms.lukasz.menusInGame.InGame_Legacies;
/*      */ import aoc.kingdoms.lukasz.textures.Image;
/*      */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*      */ import aoc.kingdoms.lukasz.textures.Images;
/*      */ import com.badlogic.gdx.Gdx;
/*      */ import com.badlogic.gdx.graphics.Color;
/*      */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*      */ import java.util.ArrayList;
/*      */ import java.util.List;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ public class ButtonLegacy
/*      */   extends Button
/*      */ {
/*      */   public int legacyID;
/*      */   public int currentLvl;
/*      */   public String sUnlock;
/*      */   public int iUnlockWidth;
/*      */   
/*      */   public ButtonLegacy(int iPosX, int iPosY, int legacyID, int currentLvl) {
/*   40 */     this.legacyID = legacyID;
/*   41 */     this.currentLvl = currentLvl;
/*      */     
/*   43 */     init(Game.lang.get(((LegacyManager.Legacy)LegacyManager.legacies.get(legacyID)).Name), CFG.FONT_REGULAR_SMALL, -1, iPosX, iPosY, ((Image)LegacyManager.legacyImages.get(((LegacyManager.Legacy)LegacyManager.legacies.get(legacyID)).ImageID)).getWidth(), ((Image)LegacyManager.legacyImages.get(((LegacyManager.Legacy)LegacyManager.legacies.get(legacyID)).ImageID)).getHeight(), true, true, false, false);
/*      */     
/*   45 */     if (currentLvl + 1 < ((LegacyManager.Legacy)LegacyManager.legacies.get(legacyID)).CostLegacy.length) {
/*   46 */       this.sUnlock = Game.lang.get("Unlock");
/*      */     } else {
/*   48 */       this.sUnlock = Game.lang.get("Max");
/*      */     } 
/*      */     
/*   51 */     Renderer.glyphLayout.setText(Renderer.fontMain.get(this.fontID), this.sUnlock);
/*   52 */     this.iUnlockWidth = (int)Renderer.glyphLayout.width;
/*      */   }
/*      */ 
/*      */   
/*      */   protected void drawButtonBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/*   57 */     if (this.currentLvl == ((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).CostLegacy.length - 1) {
/*   58 */       ((Image)LegacyManager.legacyImages.get(((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).ImageID)).draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY);
/*      */     }
/*   60 */     else if (getIsHovered() || isActive) {
/*   61 */       ((Image)LegacyManager.legacyImages.get(((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).ImageID)).draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY);
/*      */     } else {
/*      */       
/*   64 */       oSB.setShader(Renderer.shaderBlackWhite);
/*   65 */       ((Image)LegacyManager.legacyImages.get(((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).ImageID)).draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY);
/*   66 */       oSB.setShader(Renderer.shaderDefault);
/*      */       
/*   68 */       if (this.currentLvl >= 0) {
/*   69 */         oSB.setColor(new Color(1.0F, 1.0F, 1.0F, 0.25F + 0.75F * (this.currentLvl + 1) / ((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).CostLegacy.length));
/*   70 */         ((Image)LegacyManager.legacyImages.get(((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).ImageID)).draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY);
/*   71 */         oSB.setColor(Color.WHITE);
/*      */       } 
/*      */     } 
/*      */     
/*   75 */     if (InGame_Legacies.bgAlpha < 1.0F) {
/*   76 */       oSB.setColor(new Color(1.0F, 1.0F, 1.0F, (1.0F - InGame_Legacies.bgAlpha) / 4.0F));
/*      */       
/*   78 */       oSB.setShader(Renderer.shaderAlpha);
/*      */       
/*   80 */       ((Image)LegacyManager.legacyImages.get(((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).ImageID)).getTexture().bind(1);
/*   81 */       Gdx.gl.glActiveTexture(33984);
/*      */       
/*   83 */       ImageManager.getImage(Images.gradientVertical).draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, ((Image)LegacyManager.legacyImages.get(((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).ImageID)).getWidth(), ((Image)LegacyManager.legacyImages.get(((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).ImageID)).getHeight(), false, true);
/*   84 */       Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, ((Image)LegacyManager.legacyImages.get(((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).ImageID)).getWidth(), ((Image)LegacyManager.legacyImages.get(((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).ImageID)).getHeight());
/*      */       
/*   86 */       oSB.flush();
/*   87 */       oSB.setShader(Renderer.shaderDefault);
/*      */     } 
/*      */     
/*   90 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.8F));
/*   91 */     ImageManager.getImage(Images.gradientVertical).draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() + iTranslateY, getWidth(), CFG.PADDING);
/*      */     
/*   93 */     oSB.setColor(Color.WHITE);
/*      */   }
/*      */ 
/*      */   
/*      */   protected void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/*   98 */     if (getIsHovered()) {
/*   99 */       oSB.setColor(new Color(1.0F, 1.0F, 1.0F, 0.5F));
/*  100 */       Renderer.drawBoxCornerAlpha(oSB, getPosX() - CFG.PADDING + getWidth() / 2 - this.iUnlockWidth / 2 + iTranslateX, getPosY() - CFG.PADDING * 3 + getHeight() - getTextHeight() + iTranslateY, this.iUnlockWidth + CFG.PADDING * 2, getTextHeight() + CFG.PADDING * 2);
/*  101 */       oSB.setColor(Color.WHITE);
/*      */       
/*  103 */       Renderer.drawTextWithShadow(oSB, this.fontID, this.sUnlock, getPosX() + getWidth() / 2 - this.iUnlockWidth / 2 + iTranslateX, getPosY() + getHeight() - getTextHeight() - CFG.PADDING * 2 + iTranslateY, Colors.COLOR_TEXT_MODIFIER_POSITIVE);
/*      */ 
/*      */       
/*  106 */       oSB.setColor(ProvinceDraw.progressBarBG);
/*  107 */       ImageManager.getImage(Images.levelMask).draw(oSB, getPosX() + CFG.PADDING + iTranslateX, getPosY() + getHeight() - CFG.PADDING - ImageManager.getImage(Images.levelFrame).getHeight() + iTranslateY);
/*      */       
/*  109 */       if (this.currentLvl >= 0) {
/*  110 */         oSB.setColor(ProvinceDraw.progressBar);
/*  111 */         ImageManager.getImage(Images.levelMask).draw2(oSB, getPosX() + CFG.PADDING + iTranslateX, getPosY() + getHeight() - CFG.PADDING - ImageManager.getImage(Images.levelFrame).getHeight() + iTranslateY, ImageManager.getImage(Images.levelMask).getWidth() * (this.currentLvl + 1) / ((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).CostLegacy.length, ImageManager.getImage(Images.levelMask).getHeight());
/*      */       } 
/*      */       
/*  114 */       oSB.setColor(Color.WHITE);
/*  115 */       ImageManager.getImage(Images.levelFrame).draw(oSB, getPosX() + CFG.PADDING + iTranslateX, getPosY() + getHeight() - CFG.PADDING - ImageManager.getImage(Images.levelFrame).getHeight() + iTranslateY);
/*      */ 
/*      */     
/*      */     }
/*      */     else {
/*      */ 
/*      */ 
/*      */       
/*  123 */       Renderer.drawTextWithShadow(oSB, this.fontID, getTextToDraw(), getPosX() + this.textPosition.getTextPosition() + iTranslateX, getPosY() + getHeight() - getTextHeight() - CFG.PADDING * 2 + iTranslateY, getColor(isActive));
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   protected Color getColor(boolean isActive) {
/*  129 */     return Colors.getColorTopStats4(isActive, getIsHovered());
/*      */   }
/*      */ 
/*      */   
/*      */   public int getCurrent() {
/*  134 */     return this.legacyID;
/*      */   }
/*      */ 
/*      */   
/*      */   public void buildElementHover() {
/*  139 */     List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  140 */     List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */     
/*  142 */     nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(getText(), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/*  143 */     nData.add(new MenuElement_HoverElement_Type_TextTitle_BG_Clear(" [" + Game.lang.get("Unlocked") + ": " + (this.currentLvl + 1) + "/" + ((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).CostLegacy.length + "]", CFG.FONT_REGULAR, Colors.HOVER_RIGHT2));
/*  144 */     nElements.add(new MenuElement_HoverElement(nData));
/*  145 */     nData.clear();
/*      */     
/*  147 */     if (((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).ConstructionCost != null) {
/*  148 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("ConstructionCost") + ": ", CFG.FONT_REGULAR_SMALL));
/*      */       
/*  150 */       for (int i = 0; i < ((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).ConstructionCost.length; i++) {
/*  151 */         nData.add(new MenuElement_HoverElement_Type_Text(
/*  152 */               (((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).ConstructionCost[i] == 0.0F) ? "-" : (
/*  153 */               "" + ((((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).ConstructionCost[i] > 0.0F) ? "+" : "") + CFG.getPrecision2(((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).ConstructionCost[i] * 100.0F, 10) + "%"), 
/*      */               
/*  155 */               (i == this.currentLvl) ? CFG.FONT_BOLD_SMALL : CFG.FONT_REGULAR_SMALL, (i == this.currentLvl) ? Colors.HOVER_POSITIVE : Colors.HOVER_RIGHT));
/*      */         
/*  157 */         if (i != ((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).ConstructionCost.length - 1) {
/*  158 */           nData.add(new MenuElement_HoverElement_Type_Text(" / ", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/*      */         }
/*      */       } 
/*  161 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.construction, CFG.PADDING, 0));
/*  162 */       nElements.add(new MenuElement_HoverElement(nData));
/*  163 */       nData.clear();
/*      */     } 
/*      */     
/*  166 */     if (((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).AdministrationBuildingsCost != null) {
/*  167 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("AdministrationBuildingsCost") + ": ", CFG.FONT_REGULAR_SMALL));
/*      */       
/*  169 */       for (int i = 0; i < ((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).AdministrationBuildingsCost.length; i++) {
/*  170 */         nData.add(new MenuElement_HoverElement_Type_Text(
/*  171 */               (((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).AdministrationBuildingsCost[i] == 0.0F) ? "-" : (
/*  172 */               "" + ((((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).AdministrationBuildingsCost[i] > 0.0F) ? "+" : "") + CFG.getPrecision2(((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).AdministrationBuildingsCost[i] * 100.0F, 10) + "%"), 
/*      */               
/*  174 */               (i == this.currentLvl) ? CFG.FONT_BOLD_SMALL : CFG.FONT_REGULAR_SMALL, (i == this.currentLvl) ? Colors.HOVER_POSITIVE : Colors.HOVER_RIGHT));
/*      */         
/*  176 */         if (i != ((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).AdministrationBuildingsCost.length - 1) {
/*  177 */           nData.add(new MenuElement_HoverElement_Type_Text(" / ", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/*      */         }
/*      */       } 
/*  180 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.construction, CFG.PADDING, 0));
/*  181 */       nElements.add(new MenuElement_HoverElement(nData));
/*  182 */       nData.clear();
/*      */     } 
/*      */     
/*  185 */     if (((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).MilitaryBuildingsCost != null) {
/*  186 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("MilitaryBuildingsCost") + ": ", CFG.FONT_REGULAR_SMALL));
/*      */       
/*  188 */       for (int i = 0; i < ((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).MilitaryBuildingsCost.length; i++) {
/*  189 */         nData.add(new MenuElement_HoverElement_Type_Text(
/*  190 */               (((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).MilitaryBuildingsCost[i] == 0.0F) ? "-" : (
/*  191 */               "" + ((((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).MilitaryBuildingsCost[i] > 0.0F) ? "+" : "") + CFG.getPrecision2(((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).MilitaryBuildingsCost[i] * 100.0F, 10) + "%"), 
/*      */               
/*  193 */               (i == this.currentLvl) ? CFG.FONT_BOLD_SMALL : CFG.FONT_REGULAR_SMALL, (i == this.currentLvl) ? Colors.HOVER_POSITIVE : Colors.HOVER_RIGHT));
/*      */         
/*  195 */         if (i != ((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).MilitaryBuildingsCost.length - 1) {
/*  196 */           nData.add(new MenuElement_HoverElement_Type_Text(" / ", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/*      */         }
/*      */       } 
/*  199 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.construction, CFG.PADDING, 0));
/*  200 */       nElements.add(new MenuElement_HoverElement(nData));
/*  201 */       nData.clear();
/*      */     } 
/*      */     
/*  204 */     if (((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).EconomyBuildingsCost != null) {
/*  205 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("EconomyBuildingsCost") + ": ", CFG.FONT_REGULAR_SMALL));
/*      */       
/*  207 */       for (int i = 0; i < ((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).EconomyBuildingsCost.length; i++) {
/*  208 */         nData.add(new MenuElement_HoverElement_Type_Text(
/*  209 */               (((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).EconomyBuildingsCost[i] == 0.0F) ? "-" : (
/*  210 */               "" + ((((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).EconomyBuildingsCost[i] > 0.0F) ? "+" : "") + CFG.getPrecision2(((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).EconomyBuildingsCost[i] * 100.0F, 10) + "%"), 
/*      */               
/*  212 */               (i == this.currentLvl) ? CFG.FONT_BOLD_SMALL : CFG.FONT_REGULAR_SMALL, (i == this.currentLvl) ? Colors.HOVER_POSITIVE : Colors.HOVER_RIGHT));
/*      */         
/*  214 */         if (i != ((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).EconomyBuildingsCost.length - 1) {
/*  215 */           nData.add(new MenuElement_HoverElement_Type_Text(" / ", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/*      */         }
/*      */       } 
/*  218 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.construction, CFG.PADDING, 0));
/*  219 */       nElements.add(new MenuElement_HoverElement(nData));
/*  220 */       nData.clear();
/*      */     } 
/*      */     
/*  223 */     if (((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).ConstructionTime != null) {
/*  224 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("ConstructionTime") + ": ", CFG.FONT_REGULAR_SMALL));
/*      */       
/*  226 */       for (int i = 0; i < ((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).ConstructionTime.length; i++) {
/*  227 */         nData.add(new MenuElement_HoverElement_Type_Text(
/*  228 */               (((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).ConstructionTime[i] == 0.0F) ? "-" : (
/*  229 */               "" + ((((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).ConstructionTime[i] > 0.0F) ? "+" : "") + CFG.getPrecision2(((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).ConstructionTime[i] * 100.0F, 10) + "%"), 
/*      */               
/*  231 */               (i == this.currentLvl) ? CFG.FONT_BOLD_SMALL : CFG.FONT_REGULAR_SMALL, (i == this.currentLvl) ? Colors.HOVER_POSITIVE : Colors.HOVER_RIGHT));
/*      */         
/*  233 */         if (i != ((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).ConstructionTime.length - 1) {
/*  234 */           nData.add(new MenuElement_HoverElement_Type_Text(" / ", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/*      */         }
/*      */       } 
/*  237 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.buildTime, CFG.PADDING, 0));
/*  238 */       nElements.add(new MenuElement_HoverElement(nData));
/*  239 */       nData.clear();
/*      */     } 
/*      */ 
/*      */     
/*  243 */     if (((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).WonderConstructionCost != null) {
/*  244 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("WonderConstructionCost") + ": ", CFG.FONT_REGULAR_SMALL));
/*      */       
/*  246 */       for (int i = 0; i < ((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).WonderConstructionCost.length; i++) {
/*  247 */         nData.add(new MenuElement_HoverElement_Type_Text(
/*  248 */               (((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).WonderConstructionCost[i] == 0.0F) ? "-" : (
/*  249 */               "" + ((((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).WonderConstructionCost[i] > 0.0F) ? "+" : "") + CFG.getPrecision2(((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).WonderConstructionCost[i] * 100.0F, 10) + "%"), 
/*      */               
/*  251 */               (i == this.currentLvl) ? CFG.FONT_BOLD_SMALL : CFG.FONT_REGULAR_SMALL, (i == this.currentLvl) ? Colors.HOVER_POSITIVE : Colors.HOVER_RIGHT));
/*      */         
/*  253 */         if (i != ((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).WonderConstructionCost.length - 1) {
/*  254 */           nData.add(new MenuElement_HoverElement_Type_Text(" / ", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/*      */         }
/*      */       } 
/*  257 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.mapModesWonders, CFG.PADDING, 0));
/*  258 */       nElements.add(new MenuElement_HoverElement(nData));
/*  259 */       nData.clear();
/*      */     } 
/*      */     
/*  262 */     if (((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).MaximumAmountOfGold != null) {
/*  263 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("MaximumAmountOfGold") + ": ", CFG.FONT_REGULAR_SMALL));
/*      */       
/*  265 */       for (int i = 0; i < ((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).MaximumAmountOfGold.length; i++) {
/*  266 */         nData.add(new MenuElement_HoverElement_Type_Text(
/*  267 */               (((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).MaximumAmountOfGold[i] == 0.0F) ? "-" : (
/*  268 */               "" + ((((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).MaximumAmountOfGold[i] > 0.0F) ? "+" : "") + CFG.getPrecision2(((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).MaximumAmountOfGold[i] * 100.0F, 10) + "%"), 
/*      */               
/*  270 */               (i == this.currentLvl) ? CFG.FONT_BOLD_SMALL : CFG.FONT_REGULAR_SMALL, (i == this.currentLvl) ? Colors.HOVER_POSITIVE : Colors.HOVER_RIGHT));
/*      */         
/*  272 */         if (i != ((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).MaximumAmountOfGold.length - 1) {
/*  273 */           nData.add(new MenuElement_HoverElement_Type_Text(" / ", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/*      */         }
/*      */       } 
/*  276 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.gold, CFG.PADDING, 0));
/*  277 */       nElements.add(new MenuElement_HoverElement(nData));
/*  278 */       nData.clear();
/*      */     } 
/*      */     
/*  281 */     if (((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).Loot != null) {
/*  282 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Loot") + ": ", CFG.FONT_REGULAR_SMALL));
/*      */       
/*  284 */       for (int i = 0; i < ((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).Loot.length; i++) {
/*  285 */         nData.add(new MenuElement_HoverElement_Type_Text(
/*  286 */               (((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).Loot[i] == 0.0F) ? "-" : (
/*  287 */               "" + ((((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).Loot[i] > 0.0F) ? "+" : "") + CFG.getPrecision2(((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).Loot[i] * 100.0F, 10) + "%"), 
/*      */               
/*  289 */               (i == this.currentLvl) ? CFG.FONT_BOLD_SMALL : CFG.FONT_REGULAR_SMALL, (i == this.currentLvl) ? Colors.HOVER_POSITIVE : Colors.HOVER_RIGHT));
/*      */         
/*  291 */         if (i != ((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).Loot.length - 1) {
/*  292 */           nData.add(new MenuElement_HoverElement_Type_Text(" / ", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/*      */         }
/*      */       } 
/*  295 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.loot, CFG.PADDING, 0));
/*  296 */       nElements.add(new MenuElement_HoverElement(nData));
/*  297 */       nData.clear();
/*      */     } 
/*      */     
/*  300 */     if (((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).TaxEfficiency != null) {
/*  301 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("TaxEfficiency") + ": ", CFG.FONT_REGULAR_SMALL));
/*      */       
/*  303 */       for (int i = 0; i < ((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).TaxEfficiency.length; i++) {
/*  304 */         nData.add(new MenuElement_HoverElement_Type_Text(
/*  305 */               (((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).TaxEfficiency[i] == 0.0F) ? "-" : (
/*  306 */               "" + ((((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).TaxEfficiency[i] > 0.0F) ? "+" : "") + CFG.getPrecision2(((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).TaxEfficiency[i], 10) + "%"), 
/*      */               
/*  308 */               (i == this.currentLvl) ? CFG.FONT_BOLD_SMALL : CFG.FONT_REGULAR_SMALL, (i == this.currentLvl) ? Colors.HOVER_POSITIVE : Colors.HOVER_RIGHT));
/*      */         
/*  310 */         if (i != ((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).TaxEfficiency.length - 1) {
/*  311 */           nData.add(new MenuElement_HoverElement_Type_Text(" / ", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/*      */         }
/*      */       } 
/*  314 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.tax, CFG.PADDING, 0));
/*  315 */       nElements.add(new MenuElement_HoverElement(nData));
/*  316 */       nData.clear();
/*      */     } 
/*      */ 
/*      */     
/*  320 */     if (((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).ProvinceMaintenance != null) {
/*  321 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("ProvinceMaintenance") + ": ", CFG.FONT_REGULAR_SMALL));
/*      */       
/*  323 */       for (int i = 0; i < ((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).ProvinceMaintenance.length; i++) {
/*  324 */         nData.add(new MenuElement_HoverElement_Type_Text(
/*  325 */               (((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).ProvinceMaintenance[i] == 0.0F) ? "-" : (
/*  326 */               "" + ((((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).ProvinceMaintenance[i] > 0.0F) ? "+" : "") + CFG.getPrecision2(((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).ProvinceMaintenance[i], 10) + "%"), 
/*      */               
/*  328 */               (i == this.currentLvl) ? CFG.FONT_BOLD_SMALL : CFG.FONT_REGULAR_SMALL, (i == this.currentLvl) ? Colors.HOVER_POSITIVE : Colors.HOVER_RIGHT));
/*      */         
/*  330 */         if (i != ((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).ProvinceMaintenance.length - 1) {
/*  331 */           nData.add(new MenuElement_HoverElement_Type_Text(" / ", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/*      */         }
/*      */       } 
/*  334 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.provinces, CFG.PADDING, 0));
/*  335 */       nElements.add(new MenuElement_HoverElement(nData));
/*  336 */       nData.clear();
/*      */     } 
/*  338 */     if (((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).BuildingsMaintenanceCost != null) {
/*  339 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("BuildingsMaintenanceCost") + ": ", CFG.FONT_REGULAR_SMALL));
/*      */       
/*  341 */       for (int i = 0; i < ((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).BuildingsMaintenanceCost.length; i++) {
/*  342 */         nData.add(new MenuElement_HoverElement_Type_Text(
/*  343 */               (((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).BuildingsMaintenanceCost[i] == 0.0F) ? "-" : (
/*  344 */               "" + ((((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).BuildingsMaintenanceCost[i] > 0.0F) ? "+" : "") + CFG.getPrecision2(((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).BuildingsMaintenanceCost[i] * 100.0F, 10) + "%"), 
/*      */               
/*  346 */               (i == this.currentLvl) ? CFG.FONT_BOLD_SMALL : CFG.FONT_REGULAR_SMALL, (i == this.currentLvl) ? Colors.HOVER_POSITIVE : Colors.HOVER_RIGHT));
/*      */         
/*  348 */         if (i != ((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).BuildingsMaintenanceCost.length - 1) {
/*  349 */           nData.add(new MenuElement_HoverElement_Type_Text(" / ", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/*      */         }
/*      */       } 
/*  352 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.buildings, CFG.PADDING, 0));
/*  353 */       nElements.add(new MenuElement_HoverElement(nData));
/*  354 */       nData.clear();
/*      */     } 
/*      */     
/*  357 */     if (((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).ManpowerRecoverySpeed != null) {
/*  358 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("ManpowerRecoverySpeed") + ": ", CFG.FONT_REGULAR_SMALL));
/*      */       
/*  360 */       for (int i = 0; i < ((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).ManpowerRecoverySpeed.length; i++) {
/*  361 */         nData.add(new MenuElement_HoverElement_Type_Text(
/*  362 */               (((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).ManpowerRecoverySpeed[i] == 0.0F) ? "-" : (
/*  363 */               "" + ((((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).ManpowerRecoverySpeed[i] > 0.0F) ? "+" : "") + CFG.getPrecision2(((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).ManpowerRecoverySpeed[i] * 100.0F, 10) + "%"), 
/*      */               
/*  365 */               (i == this.currentLvl) ? CFG.FONT_BOLD_SMALL : CFG.FONT_REGULAR_SMALL, (i == this.currentLvl) ? Colors.HOVER_POSITIVE : Colors.HOVER_RIGHT));
/*      */         
/*  367 */         if (i != ((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).ManpowerRecoverySpeed.length - 1) {
/*  368 */           nData.add(new MenuElement_HoverElement_Type_Text(" / ", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/*      */         }
/*      */       } 
/*  371 */       nData.add(new MenuElement_HoverElement_Type_Image(Game_Calendar.IMG_MANPOWER_TIME, CFG.PADDING, 0));
/*  372 */       nElements.add(new MenuElement_HoverElement(nData));
/*  373 */       nData.clear();
/*      */     } 
/*      */     
/*  376 */     if (((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).MaxManpower != null) {
/*  377 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("MaximumManpower") + ": ", CFG.FONT_REGULAR_SMALL));
/*      */       
/*  379 */       for (int i = 0; i < ((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).MaxManpower.length; i++) {
/*  380 */         nData.add(new MenuElement_HoverElement_Type_Text(
/*  381 */               (((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).MaxManpower[i] == 0) ? "-" : (
/*  382 */               "" + ((((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).MaxManpower[i] > 0) ? "+" : "") + CFG.getNumberWithSpaces("" + ((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).MaxManpower[i]) + ""), 
/*      */               
/*  384 */               (i == this.currentLvl) ? CFG.FONT_BOLD_SMALL : CFG.FONT_REGULAR_SMALL, (i == this.currentLvl) ? Colors.HOVER_POSITIVE : Colors.HOVER_RIGHT));
/*      */         
/*  386 */         if (i != ((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).MaxManpower.length - 1) {
/*  387 */           nData.add(new MenuElement_HoverElement_Type_Text(" / ", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/*      */         }
/*      */       } 
/*  390 */       nData.add(new MenuElement_HoverElement_Type_Image(Game_Calendar.IMG_MANPOWER_UP, CFG.PADDING, 0));
/*  391 */       nElements.add(new MenuElement_HoverElement(nData));
/*  392 */       nData.clear();
/*      */     } 
/*      */     
/*  395 */     if (((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).Research != null) {
/*  396 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Research") + ": ", CFG.FONT_REGULAR_SMALL));
/*      */       
/*  398 */       for (int i = 0; i < ((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).Research.length; i++) {
/*  399 */         nData.add(new MenuElement_HoverElement_Type_Text(
/*  400 */               (((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).Research[i] == 0.0F) ? "-" : (
/*  401 */               "" + ((((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).Research[i] > 0.0F) ? "+" : "") + CFG.getPrecision2(((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).Research[i], 10) + "%"), 
/*      */               
/*  403 */               (i == this.currentLvl) ? CFG.FONT_BOLD_SMALL : CFG.FONT_REGULAR_SMALL, (i == this.currentLvl) ? Colors.HOVER_POSITIVE : Colors.HOVER_RIGHT));
/*      */         
/*  405 */         if (i != ((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).Research.length - 1) {
/*  406 */           nData.add(new MenuElement_HoverElement_Type_Text(" / ", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/*      */         }
/*      */       } 
/*  409 */       nData.add(new MenuElement_HoverElement_Type_Image(Game_Calendar.IMG_TECHNOLOGY, CFG.PADDING, 0));
/*  410 */       nElements.add(new MenuElement_HoverElement(nData));
/*  411 */       nData.clear();
/*      */     } 
/*      */     
/*  414 */     if (((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).ResearchPoints != null) {
/*  415 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("ResearchPerMonth") + ": ", CFG.FONT_REGULAR_SMALL));
/*      */       
/*  417 */       for (int i = 0; i < ((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).ResearchPoints.length; i++) {
/*  418 */         nData.add(new MenuElement_HoverElement_Type_Text(
/*  419 */               (((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).ResearchPoints[i] == 0.0F) ? "-" : (
/*  420 */               "" + ((((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).ResearchPoints[i] > 0.0F) ? "+" : "") + CFG.getPrecision2(((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).ResearchPoints[i], 10)), 
/*      */               
/*  422 */               (i == this.currentLvl) ? CFG.FONT_BOLD_SMALL : CFG.FONT_REGULAR_SMALL, (i == this.currentLvl) ? Colors.HOVER_POSITIVE : Colors.HOVER_RIGHT));
/*      */         
/*  424 */         if (i != ((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).ResearchPoints.length - 1) {
/*  425 */           nData.add(new MenuElement_HoverElement_Type_Text(" / ", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/*      */         }
/*      */       } 
/*  428 */       nData.add(new MenuElement_HoverElement_Type_Image(Game_Calendar.IMG_TECHNOLOGY, CFG.PADDING, 0));
/*  429 */       nElements.add(new MenuElement_HoverElement(nData));
/*  430 */       nData.clear();
/*      */     } 
/*      */     
/*  433 */     if (((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).GrowthRate != null) {
/*  434 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("GrowthRate") + ": ", CFG.FONT_REGULAR_SMALL));
/*      */       
/*  436 */       for (int i = 0; i < ((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).GrowthRate.length; i++) {
/*  437 */         nData.add(new MenuElement_HoverElement_Type_Text(
/*  438 */               (((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).GrowthRate[i] == 0.0F) ? "-" : (
/*  439 */               "" + ((((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).GrowthRate[i] > 0.0F) ? "+" : "") + CFG.getPrecision2(((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).GrowthRate[i], 10) + "%"), 
/*      */               
/*  441 */               (i == this.currentLvl) ? CFG.FONT_BOLD_SMALL : CFG.FONT_REGULAR_SMALL, (i == this.currentLvl) ? Colors.HOVER_POSITIVE : Colors.HOVER_RIGHT));
/*      */         
/*  443 */         if (i != ((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).GrowthRate.length - 1) {
/*  444 */           nData.add(new MenuElement_HoverElement_Type_Text(" / ", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/*      */         }
/*      */       } 
/*  447 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.populationGrowth, CFG.PADDING, 0));
/*  448 */       nElements.add(new MenuElement_HoverElement(nData));
/*  449 */       nData.clear();
/*      */     } 
/*      */     
/*  452 */     if (((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).IncomeProduction != null) {
/*  453 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("IncomeProduction") + ": ", CFG.FONT_REGULAR_SMALL));
/*      */       
/*  455 */       for (int i = 0; i < ((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).IncomeProduction.length; i++) {
/*  456 */         nData.add(new MenuElement_HoverElement_Type_Text(
/*  457 */               (((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).IncomeProduction[i] == 0.0F) ? "-" : (
/*  458 */               "" + ((((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).IncomeProduction[i] > 0.0F) ? "+" : "") + CFG.getPrecision2(((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).IncomeProduction[i], 10) + "%"), 
/*      */               
/*  460 */               (i == this.currentLvl) ? CFG.FONT_BOLD_SMALL : CFG.FONT_REGULAR_SMALL, (i == this.currentLvl) ? Colors.HOVER_POSITIVE : Colors.HOVER_RIGHT));
/*      */         
/*  462 */         if (i != ((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).IncomeProduction.length - 1) {
/*  463 */           nData.add(new MenuElement_HoverElement_Type_Text(" / ", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/*      */         }
/*      */       } 
/*  466 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.goods, CFG.PADDING, 0));
/*  467 */       nElements.add(new MenuElement_HoverElement(nData));
/*  468 */       nData.clear();
/*      */     } 
/*      */     
/*  471 */     if (((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).InvestInEconomyCost != null) {
/*  472 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("InvestInEconomyCost") + ": ", CFG.FONT_REGULAR_SMALL));
/*      */       
/*  474 */       for (int i = 0; i < ((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).InvestInEconomyCost.length; i++) {
/*  475 */         nData.add(new MenuElement_HoverElement_Type_Text(
/*  476 */               (((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).InvestInEconomyCost[i] == 0.0F) ? "-" : (
/*  477 */               "" + ((((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).InvestInEconomyCost[i] > 0.0F) ? "+" : "") + CFG.getPrecision2(((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).InvestInEconomyCost[i] * 100.0F, 10) + "%"), 
/*      */               
/*  479 */               (i == this.currentLvl) ? CFG.FONT_BOLD_SMALL : CFG.FONT_REGULAR_SMALL, (i == this.currentLvl) ? Colors.HOVER_POSITIVE : Colors.HOVER_RIGHT));
/*      */         
/*  481 */         if (i != ((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).InvestInEconomyCost.length - 1) {
/*  482 */           nData.add(new MenuElement_HoverElement_Type_Text(" / ", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/*      */         }
/*      */       } 
/*  485 */       nData.add(new MenuElement_HoverElement_Type_Image(Game_Calendar.IMG_ECONOMY_UP, CFG.PADDING, 0));
/*  486 */       nElements.add(new MenuElement_HoverElement(nData));
/*  487 */       nData.clear();
/*      */     } 
/*      */     
/*  490 */     if (((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).IncreaseTaxEfficiencyCost != null) {
/*  491 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("IncreaseTaxEfficiencyCost") + ": ", CFG.FONT_REGULAR_SMALL));
/*      */       
/*  493 */       for (int i = 0; i < ((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).IncreaseTaxEfficiencyCost.length; i++) {
/*  494 */         nData.add(new MenuElement_HoverElement_Type_Text(
/*  495 */               (((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).IncreaseTaxEfficiencyCost[i] == 0.0F) ? "-" : (
/*  496 */               "" + ((((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).IncreaseTaxEfficiencyCost[i] > 0.0F) ? "+" : "") + CFG.getPrecision2(((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).IncreaseTaxEfficiencyCost[i] * 100.0F, 100) + "%"), 
/*      */               
/*  498 */               (i == this.currentLvl) ? CFG.FONT_BOLD_SMALL : CFG.FONT_REGULAR_SMALL, (i == this.currentLvl) ? Colors.HOVER_POSITIVE : Colors.HOVER_RIGHT));
/*      */         
/*  500 */         if (i != ((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).IncreaseTaxEfficiencyCost.length - 1) {
/*  501 */           nData.add(new MenuElement_HoverElement_Type_Text(" / ", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/*      */         }
/*      */       } 
/*  504 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.taxUp, CFG.PADDING, 0));
/*  505 */       nElements.add(new MenuElement_HoverElement(nData));
/*  506 */       nData.clear();
/*      */     } 
/*      */     
/*  509 */     if (((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).IncreaseGrowthRateCost != null) {
/*  510 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("IncreaseGrowthRateCost") + ": ", CFG.FONT_REGULAR_SMALL));
/*      */       
/*  512 */       for (int i = 0; i < ((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).IncreaseGrowthRateCost.length; i++) {
/*  513 */         nData.add(new MenuElement_HoverElement_Type_Text(
/*  514 */               (((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).IncreaseGrowthRateCost[i] == 0.0F) ? "-" : (
/*  515 */               "" + ((((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).IncreaseGrowthRateCost[i] > 0.0F) ? "+" : "") + CFG.getPrecision2(((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).IncreaseGrowthRateCost[i] * 100.0F, 100) + "%"), 
/*      */               
/*  517 */               (i == this.currentLvl) ? CFG.FONT_BOLD_SMALL : CFG.FONT_REGULAR_SMALL, (i == this.currentLvl) ? Colors.HOVER_POSITIVE : Colors.HOVER_RIGHT));
/*      */         
/*  519 */         if (i != ((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).IncreaseGrowthRateCost.length - 1) {
/*  520 */           nData.add(new MenuElement_HoverElement_Type_Text(" / ", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/*      */         }
/*      */       } 
/*  523 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.populationGrowth, CFG.PADDING, 0));
/*  524 */       nElements.add(new MenuElement_HoverElement(nData));
/*  525 */       nData.clear();
/*      */     } 
/*      */     
/*  528 */     if (((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).DevelopInfrastructureCost != null) {
/*  529 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("DevelopInfrastructureCost") + ": ", CFG.FONT_REGULAR_SMALL));
/*      */       
/*  531 */       for (int i = 0; i < ((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).DevelopInfrastructureCost.length; i++) {
/*  532 */         nData.add(new MenuElement_HoverElement_Type_Text(
/*  533 */               (((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).DevelopInfrastructureCost[i] == 0.0F) ? "-" : (
/*  534 */               "" + ((((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).DevelopInfrastructureCost[i] > 0.0F) ? "+" : "") + CFG.getPrecision2(((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).DevelopInfrastructureCost[i] * 100.0F, 100) + "%"), 
/*      */               
/*  536 */               (i == this.currentLvl) ? CFG.FONT_BOLD_SMALL : CFG.FONT_REGULAR_SMALL, (i == this.currentLvl) ? Colors.HOVER_POSITIVE : Colors.HOVER_RIGHT));
/*      */         
/*  538 */         if (i != ((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).DevelopInfrastructureCost.length - 1) {
/*  539 */           nData.add(new MenuElement_HoverElement_Type_Text(" / ", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/*      */         }
/*      */       } 
/*  542 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.infrastructureUp, CFG.PADDING, 0));
/*  543 */       nElements.add(new MenuElement_HoverElement(nData));
/*  544 */       nData.clear();
/*      */     } 
/*      */     
/*  547 */     if (((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).ProductionEfficiency != null) {
/*  548 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("ProductionEfficiency") + ": ", CFG.FONT_REGULAR_SMALL));
/*      */       
/*  550 */       for (int i = 0; i < ((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).ProductionEfficiency.length; i++) {
/*  551 */         nData.add(new MenuElement_HoverElement_Type_Text(
/*  552 */               (((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).ProductionEfficiency[i] == 0.0F) ? "-" : (
/*  553 */               "" + ((((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).ProductionEfficiency[i] > 0.0F) ? "+" : "") + CFG.getPrecision2(((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).ProductionEfficiency[i], 10) + "%"), 
/*      */               
/*  555 */               (i == this.currentLvl) ? CFG.FONT_BOLD_SMALL : CFG.FONT_REGULAR_SMALL, (i == this.currentLvl) ? Colors.HOVER_POSITIVE : Colors.HOVER_RIGHT));
/*      */         
/*  557 */         if (i != ((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).ProductionEfficiency.length - 1) {
/*  558 */           nData.add(new MenuElement_HoverElement_Type_Text(" / ", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/*      */         }
/*      */       } 
/*  561 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.goods, CFG.PADDING, 0));
/*  562 */       nElements.add(new MenuElement_HoverElement(nData));
/*  563 */       nData.clear();
/*      */     } 
/*      */     
/*  566 */     if (((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).GeneralAttack != null) {
/*  567 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("GeneralsAttack") + ": ", CFG.FONT_REGULAR_SMALL));
/*      */       
/*  569 */       for (int i = 0; i < ((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).GeneralAttack.length; i++) {
/*  570 */         nData.add(new MenuElement_HoverElement_Type_Text(
/*  571 */               (((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).GeneralAttack[i] == 0) ? "-" : (
/*  572 */               "" + ((((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).GeneralAttack[i] > 0) ? "+" : "") + CFG.getPrecision2(((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).GeneralAttack[i], 10)), 
/*      */               
/*  574 */               (i == this.currentLvl) ? CFG.FONT_BOLD_SMALL : CFG.FONT_REGULAR_SMALL, (i == this.currentLvl) ? Colors.HOVER_POSITIVE : Colors.HOVER_RIGHT));
/*      */         
/*  576 */         if (i != ((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).GeneralAttack.length - 1) {
/*  577 */           nData.add(new MenuElement_HoverElement_Type_Text(" / ", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/*      */         }
/*      */       } 
/*  580 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.attack, CFG.PADDING, 0));
/*  581 */       nElements.add(new MenuElement_HoverElement(nData));
/*  582 */       nData.clear();
/*      */     } 
/*      */     
/*  585 */     if (((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).GeneralDefense != null) {
/*  586 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("GeneralsDefense") + ": ", CFG.FONT_REGULAR_SMALL));
/*      */       
/*  588 */       for (int i = 0; i < ((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).GeneralDefense.length; i++) {
/*  589 */         nData.add(new MenuElement_HoverElement_Type_Text(
/*  590 */               (((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).GeneralDefense[i] == 0) ? "-" : (
/*  591 */               "" + ((((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).GeneralDefense[i] > 0) ? "+" : "") + CFG.getPrecision2(((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).GeneralDefense[i], 10)), 
/*      */               
/*  593 */               (i == this.currentLvl) ? CFG.FONT_BOLD_SMALL : CFG.FONT_REGULAR_SMALL, (i == this.currentLvl) ? Colors.HOVER_POSITIVE : Colors.HOVER_RIGHT));
/*      */         
/*  595 */         if (i != ((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).GeneralDefense.length - 1) {
/*  596 */           nData.add(new MenuElement_HoverElement_Type_Text(" / ", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/*      */         }
/*      */       } 
/*  599 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.defense, CFG.PADDING, 0));
/*  600 */       nElements.add(new MenuElement_HoverElement(nData));
/*  601 */       nData.clear();
/*      */     } 
/*      */     
/*  604 */     if (((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).RegimentsLimit != null) {
/*  605 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("RegimentsLimit") + ": ", CFG.FONT_REGULAR_SMALL));
/*      */       
/*  607 */       for (int i = 0; i < ((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).RegimentsLimit.length; i++) {
/*  608 */         nData.add(new MenuElement_HoverElement_Type_Text(
/*  609 */               (((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).RegimentsLimit[i] == 0) ? "-" : (
/*  610 */               "" + ((((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).RegimentsLimit[i] > 0) ? "+" : "") + CFG.getPrecision2(((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).RegimentsLimit[i], 1)), 
/*      */               
/*  612 */               (i == this.currentLvl) ? CFG.FONT_BOLD_SMALL : CFG.FONT_REGULAR_SMALL, (i == this.currentLvl) ? Colors.HOVER_POSITIVE : Colors.HOVER_RIGHT));
/*      */         
/*  614 */         if (i != ((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).RegimentsLimit.length - 1) {
/*  615 */           nData.add(new MenuElement_HoverElement_Type_Text(" / ", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/*      */         }
/*      */       } 
/*  618 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.regimentsLimit, CFG.PADDING, 0));
/*  619 */       nElements.add(new MenuElement_HoverElement(nData));
/*  620 */       nData.clear();
/*      */     } 
/*      */     
/*  623 */     if (((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).BattleWidth != null) {
/*  624 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("BattleWidth") + ": ", CFG.FONT_REGULAR_SMALL));
/*      */       
/*  626 */       for (int i = 0; i < ((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).BattleWidth.length; i++) {
/*  627 */         nData.add(new MenuElement_HoverElement_Type_Text(
/*  628 */               (((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).BattleWidth[i] == 0) ? "-" : (
/*  629 */               "" + ((((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).BattleWidth[i] > 0) ? "+" : "") + CFG.getPrecision2(((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).BattleWidth[i], 1)), 
/*      */               
/*  631 */               (i == this.currentLvl) ? CFG.FONT_BOLD_SMALL : CFG.FONT_REGULAR_SMALL, (i == this.currentLvl) ? Colors.HOVER_POSITIVE : Colors.HOVER_RIGHT));
/*      */         
/*  633 */         if (i != ((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).BattleWidth.length - 1) {
/*  634 */           nData.add(new MenuElement_HoverElement_Type_Text(" / ", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/*      */         }
/*      */       } 
/*  637 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.battleWidth, CFG.PADDING, 0));
/*  638 */       nElements.add(new MenuElement_HoverElement(nData));
/*  639 */       nData.clear();
/*      */     } 
/*      */     
/*  642 */     if (((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).AllCharactersLifeExpectancy != null) {
/*  643 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("AllCharactersLifeExpectancy") + ": ", CFG.FONT_REGULAR_SMALL));
/*      */       
/*  645 */       for (int i = 0; i < ((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).AllCharactersLifeExpectancy.length; i++) {
/*  646 */         nData.add(new MenuElement_HoverElement_Type_Text(
/*  647 */               (((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).AllCharactersLifeExpectancy[i] == 0) ? "-" : (
/*  648 */               "" + ((((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).AllCharactersLifeExpectancy[i] > 0) ? "+" : "") + Game.lang.get("YearsX", ((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).AllCharactersLifeExpectancy[i])), 
/*      */               
/*  650 */               (i == this.currentLvl) ? CFG.FONT_BOLD_SMALL : CFG.FONT_REGULAR_SMALL, (i == this.currentLvl) ? Colors.HOVER_POSITIVE : Colors.HOVER_RIGHT));
/*      */         
/*  652 */         if (i != ((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).AllCharactersLifeExpectancy.length - 1) {
/*  653 */           nData.add(new MenuElement_HoverElement_Type_Text(" / ", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/*      */         }
/*      */       } 
/*  656 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.council, CFG.PADDING, 0));
/*  657 */       nElements.add(new MenuElement_HoverElement(nData));
/*  658 */       nData.clear();
/*      */     } 
/*      */     
/*  661 */     if (((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).ManpowerRecoveryFromADisbandedArmy != null) {
/*  662 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("ManpowerRecoveryFromADisbandedArmy") + ": ", CFG.FONT_REGULAR_SMALL));
/*      */       
/*  664 */       for (int i = 0; i < ((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).ManpowerRecoveryFromADisbandedArmy.length; i++) {
/*  665 */         nData.add(new MenuElement_HoverElement_Type_Text(
/*  666 */               (((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).ManpowerRecoveryFromADisbandedArmy[i] == 0.0F) ? "-" : (
/*  667 */               "" + ((((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).ManpowerRecoveryFromADisbandedArmy[i] > 0.0F) ? "+" : "") + CFG.getPrecision2(((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).ManpowerRecoveryFromADisbandedArmy[i] * 100.0F, 10) + "%"), 
/*      */               
/*  669 */               (i == this.currentLvl) ? CFG.FONT_BOLD_SMALL : CFG.FONT_REGULAR_SMALL, (i == this.currentLvl) ? Colors.HOVER_POSITIVE : Colors.HOVER_RIGHT));
/*      */         
/*  671 */         if (i != ((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).ManpowerRecoveryFromADisbandedArmy.length - 1) {
/*  672 */           nData.add(new MenuElement_HoverElement_Type_Text(" / ", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/*      */         }
/*      */       } 
/*  675 */       nData.add(new MenuElement_HoverElement_Type_Image(Game_Calendar.IMG_MANPOWER_DISBAND, CFG.PADDING, 0));
/*  676 */       nElements.add(new MenuElement_HoverElement(nData));
/*  677 */       nData.clear();
/*      */     } 
/*      */     
/*  680 */     if (((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).Discipline != null) {
/*  681 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Discipline") + ": ", CFG.FONT_REGULAR_SMALL));
/*      */       
/*  683 */       for (int i = 0; i < ((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).Discipline.length; i++) {
/*  684 */         nData.add(new MenuElement_HoverElement_Type_Text(
/*  685 */               (((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).Discipline[i] == 0.0F) ? "-" : (
/*  686 */               "" + ((((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).Discipline[i] > 0.0F) ? "+" : "") + CFG.getPrecision2(((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).Discipline[i] * 100.0F, 10) + "%"), 
/*      */               
/*  688 */               (i == this.currentLvl) ? CFG.FONT_BOLD_SMALL : CFG.FONT_REGULAR_SMALL, (i == this.currentLvl) ? Colors.HOVER_POSITIVE : Colors.HOVER_RIGHT));
/*      */         
/*  690 */         if (i != ((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).Discipline.length - 1) {
/*  691 */           nData.add(new MenuElement_HoverElement_Type_Text(" / ", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/*      */         }
/*      */       } 
/*  694 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.discipline, CFG.PADDING, 0));
/*  695 */       nElements.add(new MenuElement_HoverElement(nData));
/*  696 */       nData.clear();
/*      */     } 
/*      */     
/*  699 */     if (((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).UnitsAttack != null) {
/*  700 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("UnitsAttack") + ": ", CFG.FONT_REGULAR_SMALL));
/*      */       
/*  702 */       for (int i = 0; i < ((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).UnitsAttack.length; i++) {
/*  703 */         nData.add(new MenuElement_HoverElement_Type_Text(
/*  704 */               (((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).UnitsAttack[i] == 0) ? "-" : (
/*  705 */               "" + ((((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).UnitsAttack[i] > 0) ? "+" : "") + CFG.getPrecision2(((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).UnitsAttack[i], 10)), 
/*      */               
/*  707 */               (i == this.currentLvl) ? CFG.FONT_BOLD_SMALL : CFG.FONT_REGULAR_SMALL, (i == this.currentLvl) ? Colors.HOVER_POSITIVE : Colors.HOVER_RIGHT));
/*      */         
/*  709 */         if (i != ((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).UnitsAttack.length - 1) {
/*  710 */           nData.add(new MenuElement_HoverElement_Type_Text(" / ", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/*      */         }
/*      */       } 
/*  713 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.attack, CFG.PADDING, 0));
/*  714 */       nElements.add(new MenuElement_HoverElement(nData));
/*  715 */       nData.clear();
/*      */     } 
/*      */     
/*  718 */     if (((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).UnitsDefense != null) {
/*  719 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("UnitsDefense") + ": ", CFG.FONT_REGULAR_SMALL));
/*      */       
/*  721 */       for (int i = 0; i < ((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).UnitsDefense.length; i++) {
/*  722 */         nData.add(new MenuElement_HoverElement_Type_Text(
/*  723 */               (((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).UnitsDefense[i] == 0) ? "-" : (
/*  724 */               "" + ((((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).UnitsDefense[i] > 0) ? "+" : "") + CFG.getPrecision2(((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).UnitsDefense[i], 10)), 
/*      */               
/*  726 */               (i == this.currentLvl) ? CFG.FONT_BOLD_SMALL : CFG.FONT_REGULAR_SMALL, (i == this.currentLvl) ? Colors.HOVER_POSITIVE : Colors.HOVER_RIGHT));
/*      */         
/*  728 */         if (i != ((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).UnitsDefense.length - 1) {
/*  729 */           nData.add(new MenuElement_HoverElement_Type_Text(" / ", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/*      */         }
/*      */       } 
/*  732 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.defense, CFG.PADDING, 0));
/*  733 */       nElements.add(new MenuElement_HoverElement(nData));
/*  734 */       nData.clear();
/*      */     } 
/*      */ 
/*      */     
/*  738 */     if (((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).MaxMorale != null) {
/*  739 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("MaxMorale") + ": ", CFG.FONT_REGULAR_SMALL));
/*      */       
/*  741 */       for (int i = 0; i < ((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).MaxMorale.length; i++) {
/*  742 */         nData.add(new MenuElement_HoverElement_Type_Text(
/*  743 */               (((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).MaxMorale[i] == 0.0F) ? "-" : (
/*  744 */               "" + ((((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).MaxMorale[i] > 0.0F) ? "+" : "") + CFG.getPrecision2(((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).MaxMorale[i] * 100.0F, 10) + "%"), 
/*      */               
/*  746 */               (i == this.currentLvl) ? CFG.FONT_BOLD_SMALL : CFG.FONT_REGULAR_SMALL, (i == this.currentLvl) ? Colors.HOVER_POSITIVE : Colors.HOVER_RIGHT));
/*      */         
/*  748 */         if (i != ((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).MaxMorale.length - 1) {
/*  749 */           nData.add(new MenuElement_HoverElement_Type_Text(" / ", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/*      */         }
/*      */       } 
/*  752 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.morale, CFG.PADDING, 0));
/*  753 */       nElements.add(new MenuElement_HoverElement(nData));
/*  754 */       nData.clear();
/*      */     } 
/*      */     
/*  757 */     if (((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).SiegeEffectiveness != null) {
/*  758 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("SiegeEffectiveness") + ": ", CFG.FONT_REGULAR_SMALL));
/*      */       
/*  760 */       for (int i = 0; i < ((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).SiegeEffectiveness.length; i++) {
/*  761 */         nData.add(new MenuElement_HoverElement_Type_Text(
/*  762 */               (((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).SiegeEffectiveness[i] == 0.0F) ? "-" : (
/*  763 */               "" + ((((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).SiegeEffectiveness[i] > 0.0F) ? "+" : "") + CFG.getPrecision2(((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).SiegeEffectiveness[i] * 100.0F, 10) + "%"), 
/*      */               
/*  765 */               (i == this.currentLvl) ? CFG.FONT_BOLD_SMALL : CFG.FONT_REGULAR_SMALL, (i == this.currentLvl) ? Colors.HOVER_POSITIVE : Colors.HOVER_RIGHT));
/*      */         
/*  767 */         if (i != ((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).SiegeEffectiveness.length - 1) {
/*  768 */           nData.add(new MenuElement_HoverElement_Type_Text(" / ", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/*      */         }
/*      */       } 
/*  771 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.siege, CFG.PADDING, 0));
/*  772 */       nElements.add(new MenuElement_HoverElement(nData));
/*  773 */       nData.clear();
/*      */     } 
/*      */     
/*  776 */     if (((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).ImproveRelationsModifier != null) {
/*  777 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("ImproveRelationsModifier") + ": ", CFG.FONT_REGULAR_SMALL));
/*      */       
/*  779 */       for (int i = 0; i < ((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).ImproveRelationsModifier.length; i++) {
/*  780 */         nData.add(new MenuElement_HoverElement_Type_Text(
/*  781 */               (((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).ImproveRelationsModifier[i] == 0.0F) ? "-" : (
/*  782 */               "" + ((((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).ImproveRelationsModifier[i] > 0.0F) ? "+" : "") + CFG.getPrecision2(((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).ImproveRelationsModifier[i], 10) + "%"), 
/*      */               
/*  784 */               (i == this.currentLvl) ? CFG.FONT_BOLD_SMALL : CFG.FONT_REGULAR_SMALL, (i == this.currentLvl) ? Colors.HOVER_POSITIVE : Colors.HOVER_RIGHT));
/*      */         
/*  786 */         if (i != ((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).ImproveRelationsModifier.length - 1) {
/*  787 */           nData.add(new MenuElement_HoverElement_Type_Text(" / ", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/*      */         }
/*      */       } 
/*  790 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.relations, CFG.PADDING, 0));
/*  791 */       nElements.add(new MenuElement_HoverElement(nData));
/*  792 */       nData.clear();
/*      */     } 
/*      */ 
/*      */ 
/*      */     
/*  797 */     if (((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).IncomeFromVassals != null) {
/*  798 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("IncomeFromVassals") + ": ", CFG.FONT_REGULAR_SMALL));
/*      */       
/*  800 */       for (int i = 0; i < ((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).IncomeFromVassals.length; i++) {
/*  801 */         nData.add(new MenuElement_HoverElement_Type_Text(
/*  802 */               (((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).IncomeFromVassals[i] == 0.0F) ? "-" : (
/*  803 */               "" + ((((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).IncomeFromVassals[i] > 0.0F) ? "+" : "") + CFG.getPrecision2(((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).IncomeFromVassals[i] * 100.0F, 10) + "%"), 
/*      */               
/*  805 */               (i == this.currentLvl) ? CFG.FONT_BOLD_SMALL : CFG.FONT_REGULAR_SMALL, (i == this.currentLvl) ? Colors.HOVER_POSITIVE : Colors.HOVER_RIGHT));
/*      */         
/*  807 */         if (i != ((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).IncomeFromVassals.length - 1) {
/*  808 */           nData.add(new MenuElement_HoverElement_Type_Text(" / ", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/*      */         }
/*      */       } 
/*  811 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.gold, CFG.PADDING, 0));
/*  812 */       nElements.add(new MenuElement_HoverElement(nData));
/*  813 */       nData.clear();
/*      */     } 
/*      */     
/*  816 */     if (((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).DiplomacyPoints != null) {
/*  817 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("DiplomacyPoints") + ": ", CFG.FONT_REGULAR_SMALL));
/*      */       
/*  819 */       for (int i = 0; i < ((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).DiplomacyPoints.length; i++) {
/*  820 */         nData.add(new MenuElement_HoverElement_Type_Text(
/*  821 */               (((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).DiplomacyPoints[i] == 0.0F) ? "-" : (
/*  822 */               "" + ((((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).DiplomacyPoints[i] > 0.0F) ? "+" : "") + CFG.getPrecision2(((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).DiplomacyPoints[i] * 100.0F, 10) + "%"), 
/*      */               
/*  824 */               (i == this.currentLvl) ? CFG.FONT_BOLD_SMALL : CFG.FONT_REGULAR_SMALL, (i == this.currentLvl) ? Colors.HOVER_POSITIVE : Colors.HOVER_RIGHT));
/*      */         
/*  826 */         if (i != ((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).DiplomacyPoints.length - 1) {
/*  827 */           nData.add(new MenuElement_HoverElement_Type_Text(" / ", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/*      */         }
/*      */       } 
/*  830 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.diplomacy, CFG.PADDING, 0));
/*  831 */       nElements.add(new MenuElement_HoverElement(nData));
/*  832 */       nData.clear();
/*      */     } 
/*      */     
/*  835 */     if (((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).LoanInterest != null) {
/*  836 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("LoanInterest") + ": ", CFG.FONT_REGULAR_SMALL));
/*      */       
/*  838 */       for (int i = 0; i < ((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).LoanInterest.length; i++) {
/*  839 */         nData.add(new MenuElement_HoverElement_Type_Text(
/*  840 */               (((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).LoanInterest[i] == 0.0F) ? "-" : (
/*  841 */               "" + ((((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).LoanInterest[i] > 0.0F) ? "+" : "") + CFG.getPrecision2(((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).LoanInterest[i], 10) + "%"), 
/*      */               
/*  843 */               (i == this.currentLvl) ? CFG.FONT_BOLD_SMALL : CFG.FONT_REGULAR_SMALL, (i == this.currentLvl) ? Colors.HOVER_POSITIVE : Colors.HOVER_RIGHT));
/*      */         
/*  845 */         if (i != ((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).LoanInterest.length - 1) {
/*  846 */           nData.add(new MenuElement_HoverElement_Type_Text(" / ", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/*      */         }
/*      */       } 
/*  849 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.loan, CFG.PADDING, 0));
/*  850 */       nElements.add(new MenuElement_HoverElement(nData));
/*  851 */       nData.clear();
/*      */     } 
/*      */     
/*  854 */     if (((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).MaxNumberOfLoans != null) {
/*  855 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("MaximumNumberOfLoans") + ": ", CFG.FONT_REGULAR_SMALL));
/*      */       
/*  857 */       for (int i = 0; i < ((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).MaxNumberOfLoans.length; i++) {
/*  858 */         nData.add(new MenuElement_HoverElement_Type_Text(
/*  859 */               (((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).MaxNumberOfLoans[i] == 0) ? "-" : (
/*  860 */               "" + ((((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).MaxNumberOfLoans[i] > 0) ? "+" : "") + CFG.getPrecision2(((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).MaxNumberOfLoans[i], 1)), 
/*      */               
/*  862 */               (i == this.currentLvl) ? CFG.FONT_BOLD_SMALL : CFG.FONT_REGULAR_SMALL, (i == this.currentLvl) ? Colors.HOVER_POSITIVE : Colors.HOVER_RIGHT));
/*      */         
/*  864 */         if (i != ((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).MaxNumberOfLoans.length - 1) {
/*  865 */           nData.add(new MenuElement_HoverElement_Type_Text(" / ", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/*      */         }
/*      */       } 
/*  868 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.loan, CFG.PADDING, 0));
/*  869 */       nElements.add(new MenuElement_HoverElement(nData));
/*  870 */       nData.clear();
/*      */     } 
/*      */     
/*  873 */     if (((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).MaxNumOfAlliances != null) {
/*  874 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("MaxNumOfAlliances") + ": ", CFG.FONT_REGULAR_SMALL));
/*      */       
/*  876 */       for (int i = 0; i < ((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).MaxNumOfAlliances.length; i++) {
/*  877 */         nData.add(new MenuElement_HoverElement_Type_Text(
/*  878 */               (((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).MaxNumOfAlliances[i] == 0) ? "-" : (
/*  879 */               "" + ((((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).MaxNumOfAlliances[i] > 0) ? "+" : "") + CFG.getPrecision2(((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).MaxNumOfAlliances[i], 1)), 
/*      */               
/*  881 */               (i == this.currentLvl) ? CFG.FONT_BOLD_SMALL : CFG.FONT_REGULAR_SMALL, (i == this.currentLvl) ? Colors.HOVER_POSITIVE : Colors.HOVER_RIGHT));
/*      */         
/*  883 */         if (i != ((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).MaxNumOfAlliances.length - 1) {
/*  884 */           nData.add(new MenuElement_HoverElement_Type_Text(" / ", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/*      */         }
/*      */       } 
/*  887 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.diplomacy, CFG.PADDING, 0));
/*  888 */       nElements.add(new MenuElement_HoverElement(nData));
/*  889 */       nData.clear();
/*      */     } 
/*      */     
/*  892 */     if (((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).AdvisorMaxLevel != null) {
/*  893 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("MaximumAdvisorSkillLevel") + ": ", CFG.FONT_REGULAR_SMALL));
/*      */       
/*  895 */       for (int i = 0; i < ((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).AdvisorMaxLevel.length; i++) {
/*  896 */         nData.add(new MenuElement_HoverElement_Type_Text(
/*  897 */               (((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).AdvisorMaxLevel[i] == 0) ? "-" : (
/*  898 */               "" + ((((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).AdvisorMaxLevel[i] > 0) ? "+" : "") + CFG.getPrecision2(((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).AdvisorMaxLevel[i], 1)), 
/*      */               
/*  900 */               (i == this.currentLvl) ? CFG.FONT_BOLD_SMALL : CFG.FONT_REGULAR_SMALL, (i == this.currentLvl) ? Colors.HOVER_POSITIVE : Colors.HOVER_RIGHT));
/*      */         
/*  902 */         if (i != ((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).AdvisorMaxLevel.length - 1) {
/*  903 */           nData.add(new MenuElement_HoverElement_Type_Text(" / ", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/*      */         }
/*      */       } 
/*  906 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.skill, CFG.PADDING, 0));
/*  907 */       nElements.add(new MenuElement_HoverElement(nData));
/*  908 */       nData.clear();
/*      */     } 
/*      */     
/*  911 */     if (((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).AdvisorPoolSize != null) {
/*  912 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("AdvisorPool") + ": ", CFG.FONT_REGULAR_SMALL));
/*      */       
/*  914 */       for (int i = 0; i < ((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).AdvisorPoolSize.length; i++) {
/*  915 */         nData.add(new MenuElement_HoverElement_Type_Text(
/*  916 */               (((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).AdvisorPoolSize[i] == 0) ? "-" : (
/*  917 */               "" + ((((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).AdvisorPoolSize[i] > 0) ? "+" : "") + CFG.getPrecision2(((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).AdvisorPoolSize[i], 1)), 
/*      */               
/*  919 */               (i == this.currentLvl) ? CFG.FONT_BOLD_SMALL : CFG.FONT_REGULAR_SMALL, (i == this.currentLvl) ? Colors.HOVER_POSITIVE : Colors.HOVER_RIGHT));
/*      */         
/*  921 */         if (i != ((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).AdvisorPoolSize.length - 1) {
/*  922 */           nData.add(new MenuElement_HoverElement_Type_Text(" / ", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/*      */         }
/*      */       } 
/*  925 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.council, CFG.PADDING, 0));
/*  926 */       nElements.add(new MenuElement_HoverElement(nData));
/*  927 */       nData.clear();
/*      */     } 
/*      */     
/*  930 */     if (((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).AdvisorCost != null) {
/*  931 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("AdvisorCost") + ": ", CFG.FONT_REGULAR_SMALL));
/*      */       
/*  933 */       for (int i = 0; i < ((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).AdvisorCost.length; i++) {
/*  934 */         nData.add(new MenuElement_HoverElement_Type_Text(
/*  935 */               (((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).AdvisorCost[i] == 0.0F) ? "-" : (
/*  936 */               "" + ((((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).AdvisorCost[i] > 0.0F) ? "+" : "") + CFG.getPrecision2(((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).AdvisorCost[i] * 100.0F, 10) + "%"), 
/*      */               
/*  938 */               (i == this.currentLvl) ? CFG.FONT_BOLD_SMALL : CFG.FONT_REGULAR_SMALL, (i == this.currentLvl) ? Colors.HOVER_POSITIVE : Colors.HOVER_RIGHT));
/*      */         
/*  940 */         if (i != ((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).AdvisorCost.length - 1) {
/*  941 */           nData.add(new MenuElement_HoverElement_Type_Text(" / ", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/*      */         }
/*      */       } 
/*  944 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.council, CFG.PADDING, 0));
/*  945 */       nElements.add(new MenuElement_HoverElement(nData));
/*  946 */       nData.clear();
/*      */     } 
/*      */     
/*  949 */     if (((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).MaximumLevelOfTheMilitaryAcademyForGenerals != null) {
/*  950 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("MaximumLevelOfTheMilitaryAcademyForGenerals") + ": ", CFG.FONT_REGULAR_SMALL));
/*      */       
/*  952 */       for (int i = 0; i < ((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).MaximumLevelOfTheMilitaryAcademyForGenerals.length; i++) {
/*  953 */         nData.add(new MenuElement_HoverElement_Type_Text(
/*  954 */               (((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).MaximumLevelOfTheMilitaryAcademyForGenerals[i] == 0) ? "-" : (
/*  955 */               "" + ((((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).MaximumLevelOfTheMilitaryAcademyForGenerals[i] > 0) ? "+" : "") + CFG.getPrecision2(((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).MaximumLevelOfTheMilitaryAcademyForGenerals[i], 1)), 
/*      */               
/*  957 */               (i == this.currentLvl) ? CFG.FONT_BOLD_SMALL : CFG.FONT_REGULAR_SMALL, (i == this.currentLvl) ? Colors.HOVER_POSITIVE : Colors.HOVER_RIGHT));
/*      */         
/*  959 */         if (i != ((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).MaximumLevelOfTheMilitaryAcademyForGenerals.length - 1) {
/*  960 */           nData.add(new MenuElement_HoverElement_Type_Text(" / ", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/*      */         }
/*      */       } 
/*  963 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.general, CFG.PADDING, 0));
/*  964 */       nElements.add(new MenuElement_HoverElement(nData));
/*  965 */       nData.clear();
/*      */     } 
/*      */     
/*  968 */     if (((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).MaximumLevelOfTheMilitaryAcademy != null) {
/*  969 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("MaximumLevelOfTheMilitaryAcademy") + ": ", CFG.FONT_REGULAR_SMALL));
/*      */       
/*  971 */       for (int i = 0; i < ((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).MaximumLevelOfTheMilitaryAcademy.length; i++) {
/*  972 */         nData.add(new MenuElement_HoverElement_Type_Text(
/*  973 */               (((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).MaximumLevelOfTheMilitaryAcademy[i] == 0) ? "-" : (
/*  974 */               "" + ((((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).MaximumLevelOfTheMilitaryAcademy[i] > 0) ? "+" : "") + CFG.getPrecision2(((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).MaximumLevelOfTheMilitaryAcademy[i], 10)), 
/*      */               
/*  976 */               (i == this.currentLvl) ? CFG.FONT_BOLD_SMALL : CFG.FONT_REGULAR_SMALL, (i == this.currentLvl) ? Colors.HOVER_POSITIVE : Colors.HOVER_RIGHT));
/*      */         
/*  978 */         if (i != ((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).MaximumLevelOfTheMilitaryAcademy.length - 1) {
/*  979 */           nData.add(new MenuElement_HoverElement_Type_Text(" / ", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/*      */         }
/*      */       } 
/*  982 */       nData.add(new MenuElement_HoverElement_Type_Image(Game_Calendar.IMG_MANPOWER, CFG.PADDING, 0));
/*  983 */       nElements.add(new MenuElement_HoverElement(nData));
/*  984 */       nData.clear();
/*      */     } 
/*      */     
/*  987 */     if (((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).MaximumLevelOfTheSupremeCourt != null) {
/*  988 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("MaximumLevelOfTheSupremeCourt") + ": ", CFG.FONT_REGULAR_SMALL));
/*      */       
/*  990 */       for (int i = 0; i < ((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).MaximumLevelOfTheSupremeCourt.length; i++) {
/*  991 */         nData.add(new MenuElement_HoverElement_Type_Text(
/*  992 */               (((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).MaximumLevelOfTheSupremeCourt[i] == 0) ? "-" : (
/*  993 */               "" + ((((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).MaximumLevelOfTheSupremeCourt[i] > 0) ? "+" : "") + CFG.getPrecision2(((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).MaximumLevelOfTheSupremeCourt[i], 10)), 
/*      */               
/*  995 */               (i == this.currentLvl) ? CFG.FONT_BOLD_SMALL : CFG.FONT_REGULAR_SMALL, (i == this.currentLvl) ? Colors.HOVER_POSITIVE : Colors.HOVER_RIGHT));
/*      */         
/*  997 */         if (i != ((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).MaximumLevelOfTheSupremeCourt.length - 1) {
/*  998 */           nData.add(new MenuElement_HoverElement_Type_Text(" / ", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/*      */         }
/*      */       } 
/* 1001 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.stability, CFG.PADDING, 0));
/* 1002 */       nElements.add(new MenuElement_HoverElement(nData));
/* 1003 */       nData.clear();
/*      */     } 
/*      */     
/* 1006 */     if (((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).MaximumLevelOfCapitalCity != null) {
/* 1007 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("MaximumLevelOfCapitalCity") + ": ", CFG.FONT_REGULAR_SMALL));
/*      */       
/* 1009 */       for (int i = 0; i < ((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).MaximumLevelOfCapitalCity.length; i++) {
/* 1010 */         nData.add(new MenuElement_HoverElement_Type_Text(
/* 1011 */               (((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).MaximumLevelOfCapitalCity[i] == 0) ? "-" : (
/* 1012 */               "" + ((((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).MaximumLevelOfCapitalCity[i] > 0) ? "+" : "") + CFG.getPrecision2(((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).MaximumLevelOfCapitalCity[i], 10)), 
/*      */               
/* 1014 */               (i == this.currentLvl) ? CFG.FONT_BOLD_SMALL : CFG.FONT_REGULAR_SMALL, (i == this.currentLvl) ? Colors.HOVER_POSITIVE : Colors.HOVER_RIGHT));
/*      */         
/* 1016 */         if (i != ((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).MaximumLevelOfCapitalCity.length - 1) {
/* 1017 */           nData.add(new MenuElement_HoverElement_Type_Text(" / ", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/*      */         }
/*      */       } 
/* 1020 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.capital, CFG.PADDING, 0));
/* 1021 */       nElements.add(new MenuElement_HoverElement(nData));
/* 1022 */       nData.clear();
/*      */     } 
/*      */     
/* 1025 */     if (((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).GeneralCost != null) {
/* 1026 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("GeneralCost") + ": ", CFG.FONT_REGULAR_SMALL));
/*      */       
/* 1028 */       for (int i = 0; i < ((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).GeneralCost.length; i++) {
/* 1029 */         nData.add(new MenuElement_HoverElement_Type_Text(
/* 1030 */               (((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).GeneralCost[i] == 0.0F) ? "-" : (
/* 1031 */               "" + ((((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).GeneralCost[i] > 0.0F) ? "+" : "") + CFG.getPrecision2(((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).GeneralCost[i] * 100.0F, 10) + "%"), 
/*      */               
/* 1033 */               (i == this.currentLvl) ? CFG.FONT_BOLD_SMALL : CFG.FONT_REGULAR_SMALL, (i == this.currentLvl) ? Colors.HOVER_POSITIVE : Colors.HOVER_RIGHT));
/*      */         
/* 1035 */         if (i != ((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).GeneralCost.length - 1) {
/* 1036 */           nData.add(new MenuElement_HoverElement_Type_Text(" / ", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/*      */         }
/*      */       } 
/* 1039 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.general, CFG.PADDING, 0));
/* 1040 */       nElements.add(new MenuElement_HoverElement(nData));
/* 1041 */       nData.clear();
/*      */     } 
/*      */     
/* 1044 */     if (((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).AggressiveExpansion != null) {
/* 1045 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("AggressiveExpansion") + ": ", CFG.FONT_REGULAR_SMALL));
/*      */       
/* 1047 */       for (int i = 0; i < ((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).AggressiveExpansion.length; i++) {
/* 1048 */         nData.add(new MenuElement_HoverElement_Type_Text(
/* 1049 */               (((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).AggressiveExpansion[i] == 0.0F) ? "-" : (
/* 1050 */               "" + ((((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).AggressiveExpansion[i] > 0.0F) ? "+" : "") + CFG.getPrecision2(((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).AggressiveExpansion[i], 10) + "%"), 
/*      */               
/* 1052 */               (i == this.currentLvl) ? CFG.FONT_BOLD_SMALL : CFG.FONT_REGULAR_SMALL, (i == this.currentLvl) ? Colors.HOVER_POSITIVE : Colors.HOVER_RIGHT));
/*      */         
/* 1054 */         if (i != ((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).AggressiveExpansion.length - 1) {
/* 1055 */           nData.add(new MenuElement_HoverElement_Type_Text(" / ", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/*      */         }
/*      */       } 
/* 1058 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.war, CFG.PADDING, 0));
/* 1059 */       nElements.add(new MenuElement_HoverElement(nData));
/* 1060 */       nData.clear();
/*      */     } 
/*      */ 
/*      */     
/* 1064 */     if (((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).DiseaseDeathRate != null) {
/* 1065 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("DiseasesDeathRate") + ": ", CFG.FONT_REGULAR_SMALL));
/*      */       
/* 1067 */       for (int i = 0; i < ((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).DiseaseDeathRate.length; i++) {
/* 1068 */         nData.add(new MenuElement_HoverElement_Type_Text(
/* 1069 */               (((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).DiseaseDeathRate[i] == 0.0F) ? "-" : (
/* 1070 */               "" + ((((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).DiseaseDeathRate[i] > 0.0F) ? "+" : "") + CFG.getPrecision2(((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).DiseaseDeathRate[i] * 100.0F, 10) + "%"), 
/*      */               
/* 1072 */               (i == this.currentLvl) ? CFG.FONT_BOLD_SMALL : CFG.FONT_REGULAR_SMALL, (i == this.currentLvl) ? Colors.HOVER_POSITIVE : Colors.HOVER_RIGHT));
/*      */         
/* 1074 */         if (i != ((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).DiseaseDeathRate.length - 1) {
/* 1075 */           nData.add(new MenuElement_HoverElement_Type_Text(" / ", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/*      */         }
/*      */       } 
/* 1078 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.disease, CFG.PADDING, 0));
/* 1079 */       nElements.add(new MenuElement_HoverElement(nData));
/* 1080 */       nData.clear();
/*      */     } 
/*      */     
/* 1083 */     if (((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).RecruitmentTime != null) {
/* 1084 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("RecruitmentTime") + ": ", CFG.FONT_REGULAR_SMALL));
/*      */       
/* 1086 */       for (int i = 0; i < ((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).RecruitmentTime.length; i++) {
/* 1087 */         nData.add(new MenuElement_HoverElement_Type_Text(
/* 1088 */               (((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).RecruitmentTime[i] == 0.0F) ? "-" : (
/* 1089 */               "" + ((((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).RecruitmentTime[i] > 0.0F) ? "+" : "") + CFG.getPrecision2(((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).RecruitmentTime[i], 10) + "%"), 
/*      */               
/* 1091 */               (i == this.currentLvl) ? CFG.FONT_BOLD_SMALL : CFG.FONT_REGULAR_SMALL, (i == this.currentLvl) ? Colors.HOVER_POSITIVE : Colors.HOVER_RIGHT));
/*      */         
/* 1093 */         if (i != ((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).RecruitmentTime.length - 1) {
/* 1094 */           nData.add(new MenuElement_HoverElement_Type_Text(" / ", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/*      */         }
/*      */       } 
/* 1097 */       nData.add(new MenuElement_HoverElement_Type_Image(Game_Calendar.IMG_MANPOWER_TIME, CFG.PADDING, 0));
/* 1098 */       nElements.add(new MenuElement_HoverElement(nData));
/* 1099 */       nData.clear();
/*      */     } 
/*      */     
/* 1102 */     if (((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).ArmyMovementSpeed != null) {
/* 1103 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("ArmyMovementSpeed") + ": ", CFG.FONT_REGULAR_SMALL));
/*      */       
/* 1105 */       for (int i = 0; i < ((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).ArmyMovementSpeed.length; i++) {
/* 1106 */         nData.add(new MenuElement_HoverElement_Type_Text(
/* 1107 */               (((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).ArmyMovementSpeed[i] == 0.0F) ? "-" : (
/* 1108 */               "" + ((((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).ArmyMovementSpeed[i] > 0.0F) ? "+" : "") + CFG.getPrecision2(((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).ArmyMovementSpeed[i], 10) + "%"), 
/*      */               
/* 1110 */               (i == this.currentLvl) ? CFG.FONT_BOLD_SMALL : CFG.FONT_REGULAR_SMALL, (i == this.currentLvl) ? Colors.HOVER_POSITIVE : Colors.HOVER_RIGHT));
/*      */         
/* 1112 */         if (i != ((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).ArmyMovementSpeed.length - 1) {
/* 1113 */           nData.add(new MenuElement_HoverElement_Type_Text(" / ", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/*      */         }
/*      */       } 
/* 1116 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.movementSpeed, CFG.PADDING, 0));
/* 1117 */       nElements.add(new MenuElement_HoverElement(nData));
/* 1118 */       nData.clear();
/*      */     } 
/*      */     
/* 1121 */     if (((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).BuildingSlot != null) {
/* 1122 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("AdditionalBuildingsInProvince") + ": ", CFG.FONT_REGULAR_SMALL));
/*      */       
/* 1124 */       for (int i = 0; i < ((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).BuildingSlot.length; i++) {
/* 1125 */         nData.add(new MenuElement_HoverElement_Type_Text(
/* 1126 */               (((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).BuildingSlot[i] == 0) ? "-" : (
/* 1127 */               "" + ((((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).BuildingSlot[i] > 0) ? "+" : "") + CFG.getPrecision2(((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).BuildingSlot[i], 1)), 
/*      */               
/* 1129 */               (i == this.currentLvl) ? CFG.FONT_BOLD_SMALL : CFG.FONT_REGULAR_SMALL, (i == this.currentLvl) ? Colors.HOVER_POSITIVE : Colors.HOVER_RIGHT));
/*      */         
/* 1131 */         if (i != ((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).BuildingSlot.length - 1) {
/* 1132 */           nData.add(new MenuElement_HoverElement_Type_Text(" / ", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/*      */         }
/*      */       } 
/* 1135 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.build, CFG.PADDING, 0));
/* 1136 */       nElements.add(new MenuElement_HoverElement(nData));
/* 1137 */       nData.clear();
/*      */     } 
/*      */     
/* 1140 */     if (((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).MaxInfrastructure != null) {
/* 1141 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("MaximumInfrastructureLevel") + ": ", CFG.FONT_REGULAR_SMALL));
/*      */       
/* 1143 */       for (int i = 0; i < ((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).MaxInfrastructure.length; i++) {
/* 1144 */         nData.add(new MenuElement_HoverElement_Type_Text(
/* 1145 */               (((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).MaxInfrastructure[i] == 0) ? "-" : (
/* 1146 */               "" + ((((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).MaxInfrastructure[i] > 0) ? "+" : "") + CFG.getPrecision2(((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).MaxInfrastructure[i], 10)), 
/*      */               
/* 1148 */               (i == this.currentLvl) ? CFG.FONT_BOLD_SMALL : CFG.FONT_REGULAR_SMALL, (i == this.currentLvl) ? Colors.HOVER_POSITIVE : Colors.HOVER_RIGHT));
/*      */         
/* 1150 */         if (i != ((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).MaxInfrastructure.length - 1) {
/* 1151 */           nData.add(new MenuElement_HoverElement_Type_Text(" / ", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/*      */         }
/*      */       } 
/* 1154 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.infrastructure, CFG.PADDING, 0));
/* 1155 */       nElements.add(new MenuElement_HoverElement(nData));
/* 1156 */       nData.clear();
/*      */     } 
/*      */ 
/*      */     
/* 1160 */     if (((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).Devastation != null) {
/* 1161 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Devastation") + ": ", CFG.FONT_REGULAR_SMALL));
/*      */       
/* 1163 */       for (int i = 0; i < ((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).Devastation.length; i++) {
/* 1164 */         nData.add(new MenuElement_HoverElement_Type_Text(
/* 1165 */               (((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).Devastation[i] == 0.0F) ? "-" : (
/* 1166 */               "" + ((((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).Devastation[i] > 0.0F) ? "+" : "") + CFG.getPrecision2(((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).Devastation[i] * 100.0F, 10) + "%"), 
/*      */               
/* 1168 */               (i == this.currentLvl) ? CFG.FONT_BOLD_SMALL : CFG.FONT_REGULAR_SMALL, (i == this.currentLvl) ? Colors.HOVER_POSITIVE : Colors.HOVER_RIGHT));
/*      */         
/* 1170 */         if (i != ((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).Devastation.length - 1) {
/* 1171 */           nData.add(new MenuElement_HoverElement_Type_Text(" / ", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/*      */         }
/*      */       } 
/* 1174 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.devastation, CFG.PADDING, 0));
/* 1175 */       nElements.add(new MenuElement_HoverElement(nData));
/* 1176 */       nData.clear();
/*      */     } 
/*      */ 
/*      */     
/* 1180 */     nData.add(new MenuElement_HoverElement_Type_Line());
/* 1181 */     nElements.add(new MenuElement_HoverElement(nData));
/* 1182 */     nData.clear();
/*      */     
/* 1184 */     if (this.currentLvl + 1 >= ((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).CostLegacy.length) {
/* 1185 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Max"), CFG.FONT_REGULAR_SMALL));
/* 1186 */       nElements.add(new MenuElement_HoverElement(nData));
/* 1187 */       nData.clear();
/*      */     } else {
/*      */       
/* 1190 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("LegacyPoints") + ": ", CFG.FONT_REGULAR_SMALL));
/* 1191 */       nData.add(new MenuElement_HoverElement_Type_Text("" + ((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).CostLegacy[this.currentLvl + 1], CFG.FONT_BOLD_SMALL, ((Game.getCiv(Game.player.iCivID)).fLegacy >= ((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).CostLegacy[this.currentLvl + 1]) ? Colors.HOVER_GOLD : Colors.COLOR_TEXT_MODIFIER_NEGATIVE));
/* 1192 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.legacy, CFG.PADDING, 0));
/* 1193 */       nElements.add(new MenuElement_HoverElement(nData));
/* 1194 */       nData.clear();
/*      */     } 
/*      */     
/* 1197 */     this.menuElementHover = new MenuElement_Hover(nElements);
/*      */   }
/*      */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\button\ButtonLegacy.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */