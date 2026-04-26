/*     */ package aoc.kingdoms.lukasz.menusScenarioEditor;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.map.allianceHRE.Alliance;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu.View;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitle;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonGame;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonGame_Style_Value;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ public class ScenarioCreateAlliance_AlliancesList
/*     */   extends Menu
/*     */ {
/*     */   public ScenarioCreateAlliance_AlliancesList() {
/*  25 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  27 */     int paddingLeft = CFG.PADDING * 2;
/*  28 */     int titleHeight = CFG.BUTTON_HEIGHT;
/*     */     
/*  30 */     int menuX = CFG.PADDING * 4;
/*  31 */     int menuY = CFG.BUTTON_HEIGHT + CFG.PADDING * 4 + Images.boxTitleBORDERWIDTH;
/*     */     
/*  33 */     int buttonYPadding = CFG.PADDING * 2;
/*  34 */     int buttonY = CFG.PADDING;
/*     */     
/*  36 */     int menuWidth = ImageManager.getImage(Images.insideTop500).getWidth();
/*     */ 
/*     */     
/*  39 */     menuElements.add(new ButtonGame(Game.lang.get("CreateAlliance"), paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.BUTTON_HEIGHT)
/*     */         {
/*     */           public void actionElement() {
/*  42 */             ScenarioCreateAllianceList.editAlliance = new Alliance();
/*     */             
/*  44 */             Game.menuManager.setViewID(View.SCENARIO_CREATE_ALLIANCE_EDIT);
/*     */           }
/*     */         });
/*  47 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/*  49 */     for (int i = 0; i < Game.alliancesSpecial.size(); i++) {
/*  50 */       menuElements.add(new ButtonGame_Style_Value(((Alliance)Game.alliancesSpecial.get(i)).Name_Alliance, CFG.FONT_REGULAR, CFG.PADDING * 4, paddingLeft, buttonY, menuWidth - paddingLeft * 2 - CFG.BUTTON_WIDTH - CFG.PADDING, true, i)
/*     */           {
/*     */             public void actionElement() {
/*  53 */               ScenarioCreateAllianceList.editAlliance = Game.alliancesSpecial.get(getCurrent());
/*  54 */               Game.menuManager.setViewID(View.SCENARIO_CREATE_ALLIANCE_EDIT);
/*     */             }
/*     */           });
/*     */       
/*  58 */       menuElements.add(new ButtonGame_Style_Value(Game.lang.get("Remove"), CFG.FONT_REGULAR, -1, paddingLeft + menuWidth - paddingLeft * 2 - CFG.BUTTON_WIDTH - CFG.PADDING + CFG.PADDING, buttonY, CFG.BUTTON_WIDTH, true, i)
/*     */           {
/*     */             public void actionElement() {
/*  61 */               Game.removeAllianceSpecial(getCurrent());
/*  62 */               Game.menuManager.setViewID(View.SCENARIO_CREATE_ALLIANCE);
/*     */             }
/*     */           });
/*  65 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     } 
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
/*  92 */     initMenu(new MenuTitle("", 1.0F, titleHeight, true, true), menuX, titleHeight + menuY, menuWidth, Math.min(buttonY, CFG.GAME_HEIGHT - titleHeight - menuY * 2), menuElements, true);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void drawEditorMenuBG(SpriteBatch oSB, int iX, int iY, int iWidth, int iHeight, int iTranslateX, int iTranslateY) {
/*  98 */     Renderer.drawBoxCorner(oSB, iX + iTranslateX, iY - getTitle().getHeight() + iTranslateY, iWidth, iHeight + getTitle().getHeight() + CFG.PADDING);
/*  99 */     Renderer.drawBox_EDGE_TOP_LR(oSB, Images.mainBox, iX + iTranslateX, iY + iTranslateY, iWidth, iHeight + CFG.PADDING, true);
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 104 */     drawEditorMenuBG(oSB, getPosX(), getPosY(), getWidth(), getHeight(), iTranslateX, iTranslateY);
/* 105 */     beginClip(oSB, iTranslateX, iTranslateY, menuIsActive);
/* 106 */     drawMenu(oSB, iTranslateX, iTranslateY, menuIsActive);
/* 107 */     endClip(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void updateLanguage() {
/* 114 */     super.updateLanguage();
/* 115 */     getTitle().setText(Game.lang.get("Alliances"));
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusScenarioEditor\ScenarioCreateAlliance_AlliancesList.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */