/*     */ package aoc.kingdoms.lukasz.menusScenarioEditor;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Ages;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.jakowski.SaveLoad.ExportScenarioAsMod;
/*     */ import aoc.kingdoms.lukasz.map.map.MapScenarios;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu.View;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitle;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonGame_Style_Value;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonMain;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.Button_PreviewSmall;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Image;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Line;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ScenarioPreview;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text_Desc;
/*     */ import aoc.kingdoms.lukasz.menus.LoadSave.Menu_LoadScenario;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ public class ScenariosList
/*     */   extends Menu
/*     */ {
/*     */   public ScenariosList() {
/*  38 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  40 */     int paddingLeft = CFG.PADDING * 2;
/*  41 */     int titleHeight = CFG.BUTTON_HEIGHT + CFG.BUTTON_HEIGHT / 2;
/*     */     
/*  43 */     int menuX = CFG.GAME_WIDTH / 10;
/*  44 */     int menuY = CFG.GAME_HEIGHT / 10;
/*     */     
/*  46 */     int buttonYPadding = CFG.PADDING * 2;
/*  47 */     int buttonY = buttonYPadding;
/*     */     
/*  49 */     int textPosX = CFG.PADDING * 4;
/*     */     
/*  51 */     menuElements.add(new ButtonMain(null, 1, -1, paddingLeft, buttonY, CFG.LEFT_MENU_WIDTH2 - paddingLeft * 2, true)
/*     */         {
/*     */           public void updateLanguage() {
/*  54 */             setText(Game.lang.get("Back"));
/*     */           }
/*     */ 
/*     */           
/*     */           public void actionElement() {
/*  59 */             Game.menuManager.setViewID(View.EDITOR);
/*     */           }
/*     */         });
/*  62 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */     
/*  64 */     menuElements.add(new ButtonMain(null, 1, -1, paddingLeft, buttonY, CFG.LEFT_MENU_WIDTH2 - paddingLeft * 2, true)
/*     */         {
/*     */           public void updateLanguage() {
/*  67 */             setText(Game.lang.get("CreateNewScenario"));
/*     */           }
/*     */ 
/*     */           
/*     */           public void actionElement() {
/*  72 */             Game.mapScenarios.createScenario();
/*  73 */             Game.mapBG.requestToDisposeMinimap = true;
/*     */             
/*  75 */             CFG.iCreateScenario_AssignProvinces_Civ = 0;
/*  76 */             Game.mapScenarios.loadReligions_JustBuild(true);
/*  77 */             Game.mapScenarios.scenarioEditor_isCampaign = false;
/*     */             
/*  79 */             Game.menuManager.setViewID(View.SCENARIO_WASTELAND_CONTINENTS);
/*     */           }
/*     */         });
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  87 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */     
/*  89 */     int leftW = (int)((CFG.LEFT_MENU_WIDTH2 - paddingLeft * 2 - CFG.PADDING) * 0.65F);
/*  90 */     int rightW = CFG.LEFT_MENU_WIDTH2 - paddingLeft * 2 - CFG.PADDING - leftW;
/*     */ 
/*     */     
/*  93 */     for (int i = 0; i < Game.mapScenarios.SCENARIOS_SIZE; i++) {
/*  94 */       menuElements.add(new Button_PreviewSmall(Game.lang
/*  95 */             .get(((MapScenarios.Details)Game.mapScenarios.details.get(i)).Name), "" + ((MapScenarios.Details)Game.mapScenarios.details
/*  96 */             .get(i)).Day + " " + Game_Calendar.getMonthName(((MapScenarios.Details)Game.mapScenarios.details.get(i)).Month) + " " + Game.gameAges.getYear(((MapScenarios.Details)Game.mapScenarios.details.get(i)).Year), paddingLeft, buttonY, leftW, CFG.BUTTON_HEIGHT, i)
/*     */           {
/*     */             public void actionElement()
/*     */             {
/* 100 */               ScenarioSettings.sAuthor = ((MapScenarios.Details)Game.mapScenarios.details.get(getCurrent())).Author;
/* 101 */               ScenarioSettings.sTag = Game.mapScenarios.lScenarios_TagsList.get(getCurrent());
/* 102 */               ScenarioSettings.sName = ((MapScenarios.Details)Game.mapScenarios.details.get(getCurrent())).Name;
/*     */               
/* 104 */               Game.scenarioID = getCurrent();
/* 105 */               CFG.iCreateScenario_AssignProvinces_Civ = 0;
/*     */               
/* 107 */               Menu_LoadScenario.editorMode = true;
/* 108 */               Menu_LoadScenario.goToMenu = View.SCENARIO_CIVILIZATIONS;
/* 109 */               Game.menuManager.setViewIDWithoutAnimation(View.LOAD_SCENARIO);
/*     */             }
/*     */           });
/*     */       
/* 113 */       menuElements.add(new ButtonGame_Style_Value(Game.lang.get("Generate") + ": " + Game.lang.get("Mod"), CFG.FONT_REGULAR_SMALL, -1, paddingLeft + leftW + CFG.PADDING, buttonY, rightW, CFG.BUTTON_HEIGHT, (CFG.isDesktop() && !((MapScenarios.Details)Game.mapScenarios.details.get(i)).Author.equals("Łukasz Jakowski") && !((MapScenarios.Details)Game.mapScenarios.details.get(i)).Author.equals("Lukasz Jakowski")), i)
/*     */           {
/*     */             public void actionElement() {
/* 116 */               ExportScenarioAsMod.exportScenario(Game.mapScenarios.lScenarios_TagsList.get(getCurrent()));
/*     */               
/* 118 */               Game.menuManager.setViewID(View.WORKSHOP);
/*     */               
/* 120 */               Game.menuManager.addToastGold(Game.lang.get("Done") + ": Now share the mod scenario to the Steam Workshop", Images.v);
/* 121 */               Game.menuManager.addToastGold(Game.lang.get("Done") + ": Now share the mod scenario to the Steam Workshop", Images.v);
/*     */             }
/*     */ 
/*     */             
/*     */             public void buildElementHover() {
/* 126 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 127 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */               
/* 129 */               nData.add(new MenuElement_HoverElement_Type_TextTitle_BG("Export the scenario as a mod to the Steam Workshop", Colors.HOVER_GOLD));
/* 130 */               nElements.add(new MenuElement_HoverElement(nData));
/* 131 */               nData.clear();
/*     */               
/* 133 */               nData.add(new MenuElement_HoverElement_Type_Text_Desc("The scenario will be automatically generated as a mod in the mods/ folder", CFG.FONT_REGULAR_SMALL, Colors.HOVER_LEFT));
/* 134 */               nElements.add(new MenuElement_HoverElement(nData));
/* 135 */               nData.clear();
/*     */               
/* 137 */               nData.add(new MenuElement_HoverElement_Type_Text_Desc("Exported mod won't include custom-made Civilizations if they are in the scenario!", CFG.FONT_REGULAR_SMALL, Colors.HOVER_IMPORTANT));
/* 138 */               nElements.add(new MenuElement_HoverElement(nData));
/* 139 */               nData.clear();
/*     */               
/* 141 */               if (!getClickable()) {
/* 142 */                 nData.add(new MenuElement_HoverElement_Type_Line());
/* 143 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 144 */                 nData.clear();
/*     */                 
/* 146 */                 nData.add(new MenuElement_HoverElement_Type_Text_Desc("You cannot export official, unchanged game scenarios made by the Author of the game.", CFG.FONT_REGULAR_SMALL, Colors.HOVER_NEGATIVE));
/* 147 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 148 */                 nData.clear();
/*     */                 
/* 150 */                 nData.add(new MenuElement_HoverElement_Type_Text_Desc("To export data as a mod, the author's name of the scenario must not be 'Łukasz Jakowski'.", CFG.FONT_REGULAR_SMALL, Colors.HOVER_NEGATIVE));
/* 151 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 152 */                 nData.clear();
/*     */                 
/* 154 */                 nData.add(new MenuElement_HoverElement_Type_Text_Desc("Change the author name of the scenario.", CFG.FONT_REGULAR_SMALL, Colors.HOVER_NEGATIVE));
/* 155 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 156 */                 nData.clear();
/*     */               } 
/*     */               
/* 159 */               nData.add(new MenuElement_HoverElement_Type_Line());
/* 160 */               nElements.add(new MenuElement_HoverElement(nData));
/* 161 */               nData.clear();
/*     */               
/* 163 */               nData.add(new MenuElement_HoverElement_Type_ScenarioPreview(getCurrent()));
/* 164 */               nElements.add(new MenuElement_HoverElement(nData));
/* 165 */               nData.clear();
/*     */               
/* 167 */               nData.add(new MenuElement_HoverElement_Type_Text(((MapScenarios.Details)Game.mapScenarios.details.get(getCurrent())).Day + " " + Game_Calendar.getMonthName(((MapScenarios.Details)Game.mapScenarios.details.get(getCurrent())).Month) + " " + ((MapScenarios.Details)Game.mapScenarios.details.get(getCurrent())).Year, CFG.FONT_REGULAR_SMALL, Colors.HOVER_TITLE_2));
/* 168 */               nData.add(new MenuElement_HoverElement_Type_Image(Images.time, CFG.PADDING, 0));
/* 169 */               nElements.add(new MenuElement_HoverElement(nData));
/* 170 */               nData.clear();
/*     */               
/* 172 */               nData.add(new MenuElement_HoverElement_Type_Text(((Game_Ages.Data_Ages)Game.gameAges.lAges.get(((MapScenarios.Details)Game.mapScenarios.details.get(getCurrent())).Age)).Name, CFG.FONT_REGULAR_SMALL));
/* 173 */               nElements.add(new MenuElement_HoverElement(nData));
/* 174 */               nData.clear();
/*     */               
/* 176 */               nData.add(new MenuElement_HoverElement_Type_Line());
/* 177 */               nElements.add(new MenuElement_HoverElement(nData));
/* 178 */               nData.clear();
/*     */               
/* 180 */               nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Civilizations") + ": ", CFG.FONT_REGULAR_SMALL));
/* 181 */               nData.add(new MenuElement_HoverElement_Type_Text("" + ((MapScenarios.Details)Game.mapScenarios.details.get(getCurrent())).Civs, CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 182 */               nElements.add(new MenuElement_HoverElement(nData));
/* 183 */               nData.clear();
/*     */               
/* 185 */               nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Author") + ": ", CFG.FONT_REGULAR_SMALL));
/* 186 */               nData.add(new MenuElement_HoverElement_Type_Text("" + ((MapScenarios.Details)Game.mapScenarios.details.get(getCurrent())).Author, CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 187 */               nElements.add(new MenuElement_HoverElement(nData));
/* 188 */               nData.clear();
/*     */               
/* 190 */               nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Tag") + ": ", CFG.FONT_REGULAR_SMALL));
/* 191 */               nData.add(new MenuElement_HoverElement_Type_Text("" + (String)Game.mapScenarios.lScenarios_TagsList.get(getCurrent()), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 192 */               nElements.add(new MenuElement_HoverElement(nData));
/* 193 */               nData.clear();
/*     */ 
/*     */               
/* 196 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*     */             }
/*     */           });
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
/* 223 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING * 2;
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 230 */     initMenu(new MenuTitle("", 1.0F, titleHeight, true, true), menuX, titleHeight + menuY, CFG.LEFT_MENU_WIDTH2, CFG.GAME_HEIGHT - titleHeight - menuY - CFG.PADDING * 2, menuElements, true, false);
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 235 */     Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() - getTitle().getHeight() + iTranslateY, getWidth(), getHeight() + getTitle().getHeight() + CFG.PADDING);
/* 236 */     Renderer.drawEditorMenuBG(oSB, getPosX(), getPosY(), getWidth(), getHeight() + CFG.PADDING, iTranslateX, iTranslateY);
/* 237 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ 
/*     */   
/*     */   public void updateLanguage() {
/* 242 */     super.updateLanguage();
/*     */     
/* 244 */     getTitle().setText(Game.lang.get("ScenarioEditor"));
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusScenarioEditor\ScenariosList.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */