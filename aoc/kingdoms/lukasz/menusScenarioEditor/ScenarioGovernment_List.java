/*     */ package aoc.kingdoms.lukasz.menusScenarioEditor;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitle;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonMain;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ public class ScenarioGovernment_List
/*     */   extends Menu
/*     */ {
/*  21 */   public int iCivID = 0;
/*     */   
/*     */   public ScenarioGovernment_List() {
/*  24 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  26 */     int paddingLeft = CFG.PADDING * 2;
/*  27 */     int titleHeight = CFG.BUTTON_HEIGHT;
/*     */     
/*  29 */     int menuX = CFG.PADDING * 4;
/*  30 */     int menuY = CFG.BUTTON_HEIGHT + CFG.PADDING * 4 + Images.boxTitleBORDERWIDTH;
/*     */     
/*  32 */     int buttonYPadding = CFG.PADDING * 2;
/*  33 */     int buttonY = buttonYPadding;
/*     */     
/*  35 */     int menuWidth = ImageManager.getImage(Images.insideTop500).getWidth();
/*     */     
/*  37 */     int textPosX = CFG.PADDING * 4;
/*     */     
/*  39 */     if (Game.iActiveProvince >= 0) {
/*  40 */       this.iCivID = Game.getProvince(Game.iActiveProvince).getCivID();
/*     */     } else {
/*     */       
/*  43 */       this.iCivID = 0;
/*     */     } 
/*     */     
/*  46 */     menuElements.add(new ButtonMain(Game.lang.get("CapitalCity"), 1, CFG.PADDING * 2 + CFG.CIV_FLAG_WIDTH, paddingLeft, buttonY, menuWidth - paddingLeft * 2, true)
/*     */         {
/*     */           public String getTextToDraw() {
/*  49 */             return super.getTextToDraw() + ": " + (Game.getCiv(ScenarioGovernment_List.this.iCivID)).scenarioEditorData.CCL;
/*     */           }
/*     */         });
/*  52 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */     
/*  54 */     menuElements.add(new ButtonMain("+", 1, -1, paddingLeft + (menuWidth - paddingLeft * 2) / 2, buttonY, (menuWidth - paddingLeft * 2) / 2, true)
/*     */         {
/*     */           public void actionElement() {
/*  57 */             (Game.getCiv(ScenarioGovernment_List.this.iCivID)).scenarioEditorData.CCL++;
/*     */           }
/*     */         });
/*  60 */     menuElements.add(new ButtonMain("-", 1, -1, paddingLeft, buttonY, (menuWidth - paddingLeft * 2) / 2, true)
/*     */         {
/*     */           public void actionElement() {
/*  63 */             (Game.getCiv(ScenarioGovernment_List.this.iCivID)).scenarioEditorData.CCL = Math.max(0, (Game.getCiv(ScenarioGovernment_List.this.iCivID)).scenarioEditorData.CCL - 1);
/*     */           }
/*     */         });
/*  66 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding * 2;
/*     */ 
/*     */ 
/*     */     
/*  70 */     menuElements.add(new ButtonMain(Game.lang.get("MilitaryAcademy"), 1, CFG.PADDING * 2 + CFG.CIV_FLAG_WIDTH, paddingLeft, buttonY, menuWidth - paddingLeft * 2, true)
/*     */         {
/*     */           public String getTextToDraw() {
/*  73 */             return super.getTextToDraw() + ": " + (Game.getCiv(ScenarioGovernment_List.this.iCivID)).scenarioEditorData.MAL;
/*     */           }
/*     */         });
/*  76 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */     
/*  78 */     menuElements.add(new ButtonMain("+", 1, -1, paddingLeft + (menuWidth - paddingLeft * 2) / 2, buttonY, (menuWidth - paddingLeft * 2) / 2, true)
/*     */         {
/*     */           public void actionElement() {
/*  81 */             (Game.getCiv(ScenarioGovernment_List.this.iCivID)).scenarioEditorData.MAL++;
/*     */           }
/*     */         });
/*  84 */     menuElements.add(new ButtonMain("-", 1, -1, paddingLeft, buttonY, (menuWidth - paddingLeft * 2) / 2, true)
/*     */         {
/*     */           public void actionElement() {
/*  87 */             (Game.getCiv(ScenarioGovernment_List.this.iCivID)).scenarioEditorData.MAL = Math.max(0, (Game.getCiv(ScenarioGovernment_List.this.iCivID)).scenarioEditorData.MAL - 1);
/*     */           }
/*     */         });
/*  90 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding * 2;
/*     */ 
/*     */ 
/*     */     
/*  94 */     menuElements.add(new ButtonMain(Game.lang.get("MilitaryAcademyForGenerals"), 1, CFG.PADDING * 2 + CFG.CIV_FLAG_WIDTH, paddingLeft, buttonY, menuWidth - paddingLeft * 2, true)
/*     */         {
/*     */           public String getTextToDraw() {
/*  97 */             return super.getTextToDraw() + ": " + (Game.getCiv(ScenarioGovernment_List.this.iCivID)).scenarioEditorData.MAGL;
/*     */           }
/*     */         });
/* 100 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */     
/* 102 */     menuElements.add(new ButtonMain("+", 1, -1, paddingLeft + (menuWidth - paddingLeft * 2) / 2, buttonY, (menuWidth - paddingLeft * 2) / 2, true)
/*     */         {
/*     */           public void actionElement() {
/* 105 */             (Game.getCiv(ScenarioGovernment_List.this.iCivID)).scenarioEditorData.MAGL++;
/*     */           }
/*     */         });
/* 108 */     menuElements.add(new ButtonMain("-", 1, -1, paddingLeft, buttonY, (menuWidth - paddingLeft * 2) / 2, true)
/*     */         {
/*     */           public void actionElement() {
/* 111 */             (Game.getCiv(ScenarioGovernment_List.this.iCivID)).scenarioEditorData.MAGL = Math.max(0, (Game.getCiv(ScenarioGovernment_List.this.iCivID)).scenarioEditorData.MAGL - 1);
/*     */           }
/*     */         });
/* 114 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding * 2;
/*     */ 
/*     */ 
/*     */     
/* 118 */     menuElements.add(new ButtonMain(Game.lang.get("SupremeCourt"), 1, CFG.PADDING * 2 + CFG.CIV_FLAG_WIDTH, paddingLeft, buttonY, menuWidth - paddingLeft * 2, true)
/*     */         {
/*     */           public String getTextToDraw() {
/* 121 */             return super.getTextToDraw() + ": " + (Game.getCiv(ScenarioGovernment_List.this.iCivID)).scenarioEditorData.SCL;
/*     */           }
/*     */         });
/* 124 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */     
/* 126 */     menuElements.add(new ButtonMain("+", 1, -1, paddingLeft + (menuWidth - paddingLeft * 2) / 2, buttonY, (menuWidth - paddingLeft * 2) / 2, true)
/*     */         {
/*     */           public void actionElement() {
/* 129 */             (Game.getCiv(ScenarioGovernment_List.this.iCivID)).scenarioEditorData.SCL++;
/*     */           }
/*     */         });
/* 132 */     menuElements.add(new ButtonMain("-", 1, -1, paddingLeft, buttonY, (menuWidth - paddingLeft * 2) / 2, true)
/*     */         {
/*     */           public void actionElement() {
/* 135 */             (Game.getCiv(ScenarioGovernment_List.this.iCivID)).scenarioEditorData.SCL = Math.max(0, (Game.getCiv(ScenarioGovernment_List.this.iCivID)).scenarioEditorData.SCL - 1);
/*     */           }
/*     */         });
/* 138 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding * 2;
/*     */ 
/*     */ 
/*     */     
/* 142 */     menuElements.add(new ButtonMain(Game.lang.get("NuclearReactor"), 1, CFG.PADDING * 2 + CFG.CIV_FLAG_WIDTH, paddingLeft, buttonY, menuWidth - paddingLeft * 2, true)
/*     */         {
/*     */           public String getTextToDraw() {
/* 145 */             return super.getTextToDraw() + ": " + (Game.getCiv(ScenarioGovernment_List.this.iCivID)).scenarioEditorData.NRL;
/*     */           }
/*     */         });
/* 148 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */     
/* 150 */     menuElements.add(new ButtonMain("+", 1, -1, paddingLeft + (menuWidth - paddingLeft * 2) / 2, buttonY, (menuWidth - paddingLeft * 2) / 2, true)
/*     */         {
/*     */           public void actionElement() {
/* 153 */             (Game.getCiv(ScenarioGovernment_List.this.iCivID)).scenarioEditorData.NRL++;
/*     */           }
/*     */         });
/* 156 */     menuElements.add(new ButtonMain("-", 1, -1, paddingLeft, buttonY, (menuWidth - paddingLeft * 2) / 2, true)
/*     */         {
/*     */           public void actionElement() {
/* 159 */             (Game.getCiv(ScenarioGovernment_List.this.iCivID)).scenarioEditorData.NRL = Math.max(0, (Game.getCiv(ScenarioGovernment_List.this.iCivID)).scenarioEditorData.NRL - 1);
/*     */           }
/*     */         });
/* 162 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding * 2;
/*     */ 
/*     */     
/* 165 */     initMenu(new MenuTitle("", 1.0F, titleHeight, true, true), menuX, titleHeight + menuY, menuWidth, Math.min(buttonY, CFG.GAME_HEIGHT - titleHeight - menuY * 2), menuElements, (this.iCivID > 0));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void drawEditorMenuBG(SpriteBatch oSB, int iX, int iY, int iWidth, int iHeight, int iTranslateX, int iTranslateY) {
/* 171 */     Renderer.drawBoxCorner(oSB, iX + iTranslateX, iY - getTitle().getHeight() + iTranslateY, iWidth, iHeight + getTitle().getHeight() + CFG.PADDING);
/* 172 */     Renderer.drawBox_EDGE_TOP_LR(oSB, Images.mainBox, iX + iTranslateX, iY + iTranslateY, iWidth, iHeight + CFG.PADDING, true);
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 177 */     drawEditorMenuBG(oSB, getPosX(), getPosY(), getWidth(), getHeight(), iTranslateX, iTranslateY);
/* 178 */     beginClip(oSB, iTranslateX, iTranslateY, menuIsActive);
/* 179 */     drawMenu(oSB, iTranslateX, iTranslateY, menuIsActive);
/* 180 */     endClip(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void updateLanguage() {
/* 187 */     super.updateLanguage();
/* 188 */     getTitle().setText((Game.iActiveProvince >= 0) ? Game.getCiv(Game.getProvince(Game.iActiveProvince).getCivID()).getCivName() : Game.lang.get("None"));
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusScenarioEditor\ScenarioGovernment_List.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */