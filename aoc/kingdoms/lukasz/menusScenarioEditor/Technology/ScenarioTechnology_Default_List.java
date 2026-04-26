/*     */ package aoc.kingdoms.lukasz.menusScenarioEditor.Technology;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.map.map.MapScenarios;
/*     */ import aoc.kingdoms.lukasz.map.technology.TechnologyTree;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitle;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitleIMG;
/*     */ import aoc.kingdoms.lukasz.menu_element.Empty;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonMain;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonTechnology;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.TextIcon2;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_Title_v2Center;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ public class ScenarioTechnology_Default_List
/*     */   extends Menu
/*     */ {
/*     */   public ScenarioTechnology_Default_List() {
/*  35 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  37 */     int paddingLeft = Images.boxTitleBORDERWIDTH + CFG.PADDING * 2;
/*  38 */     int titleHeight = ImageManager.getImage(Images.title2).getHeight();
/*     */     
/*  40 */     int menuWidth = ImageManager.getImage(Images.insideTop).getWidth();
/*     */     
/*  42 */     int menuX = CFG.PADDING * 2;
/*  43 */     int menuY = CFG.BUTTON_HEIGHT + CFG.PADDING * 4 + ImageManager.getImage(Images.title1Red).getHeight();
/*     */     
/*  45 */     int buttonYPadding = CFG.PADDING;
/*  46 */     int buttonY = 0;
/*  47 */     int buttonH = CFG.isDesktop() ? CFG.BUTTON_HEIGHT2 : CFG.BUTTON_HEIGHT;
/*     */     
/*  49 */     menuElements.add(new Text_Title_v2Center(Game.lang.get("Technologies"), -1, CFG.FONT_BOLD, Images.boxTitleBORDERWIDTH, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 6));
/*  50 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */     
/*  52 */     int buttonX = paddingLeft;
/*  53 */     int statW = menuWidth - paddingLeft * 2 - CFG.PADDING - ImageManager.getImage(Images.techGray).getWidth();
/*     */     
/*  55 */     menuElements.add(new ButtonMain(null, 1, -1, paddingLeft, buttonY, menuWidth - paddingLeft * 2, true)
/*     */         {
/*     */           public void updateLanguage() {
/*  58 */             setText(Game.lang.get("Technology") + ": " + Game.lang.get("None"));
/*     */           }
/*     */ 
/*     */           
/*     */           public void actionElement() {
/*  63 */             MapScenarios.scenarioEditorDetails.CivDefault_Technology = -1;
/*  64 */             ScenarioTechnology_Default_List.this.updateLanguage();
/*     */           }
/*     */         });
/*  67 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */     
/*  69 */     for (int i = 0; i < TechnologyTree.iTechnologySize; i++) {
/*  70 */       menuElements.add(new TextIcon2("" + CFG.getPrecision2(TechnologyTree.getResearchCost(i, Game.player.iCivID), 10), Game_Calendar.IMG_TECHNOLOGY, buttonX, buttonY, statW, ImageManager.getImage(Images.techGray).getHeight())
/*     */           {
/*     */             public void buildElementHover() {
/*  73 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  74 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */               
/*  76 */               nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("ResearchCost") + ": ", CFG.FONT_BOLD));
/*  77 */               nData.add(new MenuElement_HoverElement_Type_TextTitle(getText(), CFG.FONT_BOLD, Colors.COLOR_TEXT_RESEARCH));
/*  78 */               nData.add(new MenuElement_HoverElement_Type_ImageTitle(Game_Calendar.IMG_TECHNOLOGY, CFG.PADDING, 0));
/*  79 */               nElements.add(new MenuElement_HoverElement(nData));
/*  80 */               nData.clear();
/*     */               
/*  82 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*     */             }
/*     */ 
/*     */             
/*     */             public int getTextH() {
/*  87 */               return CFG.TEXT_HEIGHT + CFG.PADDING * 4;
/*     */             }
/*     */           });
/*     */       
/*  91 */       buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */       
/*  93 */       menuElements.add(new ButtonTechnology(Images.techGray, i, buttonX, buttonY, false, i - 1)
/*     */           {
/*     */ 
/*     */             
/*     */             public void actionElement()
/*     */             {
/*  99 */               MapScenarios.scenarioEditorDetails.CivDefault_Technology = getCurrent();
/* 100 */               ScenarioTechnology_Default_List.this.updateLanguage();
/*     */             }
/*     */ 
/*     */             
/*     */             protected void drawButtonBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 105 */               if (getCurrent() == MapScenarios.scenarioEditorDetails.CivDefault_Technology) {
/* 106 */                 this.btnIMG = Images.techResearched;
/*     */               } else {
/* 108 */                 this.btnIMG = Images.techGray;
/*     */               } 
/*     */               
/* 111 */               super.drawButtonBG(oSB, iTranslateX, iTranslateY, isActive);
/*     */             }
/*     */           });
/*     */ 
/*     */       
/* 116 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/* 117 */       buttonX = paddingLeft;
/*     */     } 
/*     */     
/* 120 */     int menuHeight = Math.min(buttonY, CFG.GAME_HEIGHT - menuY - CFG.PADDING * 3);
/*     */     
/* 122 */     menuElements.add(new Empty(0, 0, menuWidth, Math.max(buttonY, menuHeight)));
/*     */     
/* 124 */     initMenu((MenuTitle)new MenuTitleIMG("", false, false, Images.title1Red), menuX, menuY, menuWidth, menuHeight, menuElements, true, true);
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 129 */     Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() - getTitle().getHeight() + iTranslateY, getWidth(), getHeight() + getTitle().getHeight() + CFG.PADDING);
/* 130 */     Renderer.drawMenusBox(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight() + CFG.PADDING, false);
/* 131 */     ImageManager.getImage(Images.recruitArmyOver).draw2(oSB, getPosX() + getWidth() / 2 - ImageManager.getImage(Images.recruitArmyOver).getWidth() / 2 + iTranslateX, getPosY() + iTranslateY, getWidth(), Math.min(getHeight(), ImageManager.getImage(Images.recruitArmyOver).getHeight()));
/*     */     
/* 133 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ 
/*     */   
/*     */   public void updateLanguage() {
/* 138 */     super.updateLanguage();
/*     */     
/* 140 */     getTitle().setText(Game.lang.get("Default") + ": " + Game.lang.get("Technology") + ": " + (
/* 141 */         (MapScenarios.scenarioEditorDetails.CivDefault_Technology < 0) ? Game.lang.get("None") : ((TechnologyTree.Technology)TechnologyTree.lTechnology.get(MapScenarios.scenarioEditorDetails.CivDefault_Technology)).Name) + " [" + MapScenarios.scenarioEditorDetails.CivDefault_Technology + "]");
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusScenarioEditor\Technology\ScenarioTechnology_Default_List.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */