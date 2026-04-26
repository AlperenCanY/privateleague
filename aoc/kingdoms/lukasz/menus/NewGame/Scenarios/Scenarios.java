/*     */ package aoc.kingdoms.lukasz.menus.NewGame.Scenarios;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.FileManager;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.map.map.MapScale;
/*     */ import aoc.kingdoms.lukasz.map.map.MapScenarios;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu.MenuManager;
/*     */ import aoc.kingdoms.lukasz.menu.View;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonFlag2_CivName_Random;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonPlay;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonStatsRectIMG_Bonuses;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_DescScenarios;
/*     */ import aoc.kingdoms.lukasz.menus.InitGame;
/*     */ import aoc.kingdoms.lukasz.menus.LoadSave.Menu_LoadScenario;
/*     */ import aoc.kingdoms.lukasz.menus.MainMenu;
/*     */ import aoc.kingdoms.lukasz.menus.NewGame.NewGame;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.Gdx;
/*     */ import com.badlogic.gdx.files.FileHandle;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class Scenarios
/*     */   extends Menu
/*     */ {
/*  43 */   private int iXPos = 0;
/*  44 */   private int iYPos = 0;
/*  45 */   private int iWidth = 480;
/*  46 */   private int iHeight = 480;
/*     */   
/*  48 */   public static int activeDescID = 0;
/*  49 */   public static int currentActiveDescID = 0;
/*     */   
/*     */   public static boolean SCENARIOS_DEFAULT_MODE = true;
/*     */   
/*     */   public Scenarios() {
/*  54 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  56 */     int paddingTopBot = CFG.PADDING * 2 + CFG.PADDING / 2;
/*     */     
/*  58 */     this.iXPos = CFG.GAME_WIDTH / 10;
/*  59 */     this.iWidth = Math.max(CFG.LEFT_MENU_WIDTH, Math.min(this.iWidth, CFG.GAME_WIDTH / 4));
/*  60 */     this.iHeight = paddingTopBot * 3 + paddingTopBot / 2 + (CFG.BUTTON_HEIGHT + CFG.PADDING * 2) * 6;
/*     */     
/*  62 */     this.iYPos = (int)(0.5F * (CFG.GAME_HEIGHT - this.iHeight - ImageManager.getImage(Images.mainTitle).getHeight()));
/*     */     
/*  64 */     menuElements.add(new ButtonPlay("", 1, -1, CFG.GAME_WIDTH - ImageManager.getImage(Images.buttonPlay).getWidth(), CFG.GAME_HEIGHT - ImageManager.getImage(Images.buttonPlay).getHeight(), false)
/*     */         {
/*     */           public void actionElement() {
/*  67 */             if (Game.reloadScenario || MainMenu.canContinue) {
/*  68 */               Game.reloadScenario = false;
/*     */               
/*  70 */               Menu_LoadScenario.editorMode = false;
/*  71 */               Menu_LoadScenario.goToMenu = View.CLOUDS_MENU;
/*  72 */               Game.menuManager.setViewIDWithoutAnimation(View.LOAD_SCENARIO);
/*     */             } else {
/*     */               
/*  75 */               Game.mapScale.definedScale = MapScale.defScales.definedScale_Default;
/*  76 */               Game.mapScale.setCurrentScale(1.0F);
/*  77 */               NewGame.setRandomCiv();
/*  78 */               Game.menuManager.setViewIDWithoutAnimation(View.CLOUDS_MENU);
/*     */             } 
/*     */           }
/*     */ 
/*     */           
/*     */           public void updateLanguage() {
/*  84 */             setText(Game.lang.get("PLAY"));
/*     */           }
/*     */         });
/*     */ 
/*     */     
/*  89 */     menuElements.add(new ButtonPlay("", 1, -1, 0, CFG.GAME_HEIGHT - ImageManager.getImage(Images.buttonPlay).getHeight(), true)
/*     */         {
/*     */           public void actionElement() {
/*  92 */             Game.menuManager.setViewID(View.MAINMENU);
/*     */           }
/*     */ 
/*     */           
/*     */           public void updateLanguage() {
/*  97 */             setText(Game.lang.get("Back"));
/*     */           }
/*     */         });
/*     */ 
/*     */     
/* 102 */     menuElements.add(new Text_DescScenarios(Game.lang.get("1440Desc1") + " " + Game.lang.get("1440Desc2") + " " + Game.lang.get("1440Desc3"), CFG.BUTTON_HEIGHT, 150, CFG.GAME_WIDTH - CFG.BUTTON_HEIGHT * 2)
/*     */         {
/*     */           public boolean getClickable() {
/* 105 */             return false;
/*     */           }
/*     */ 
/*     */           
/*     */           public int getPosY() {
/* 110 */             return ScenariosList_NewGame.iYPos / 2 - getHeight() / 2;
/*     */           }
/*     */ 
/*     */           
/*     */           protected Color getColor(boolean isActive) {
/* 115 */             return Colors.HOVER_RIGHT2;
/*     */           }
/*     */         });
/*     */     
/* 119 */     menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang
/* 120 */           .get("Scenarios"), "", Images.outliner, CFG.PADDING, CFG.GAME_HEIGHT - 
/*     */ 
/*     */           
/* 123 */           ImageManager.getImage(Images.buttonPlay).getHeight() - CFG.PADDING * 2 - CFG.BUTTON_HEIGHT3, ImageManager.getImage(Images.buttonPlay).getWidth() * 3 / 4, CFG.BUTTON_HEIGHT3, ImageManager.getImage(Images.time).getWidth())
/*     */         {
/*     */           public void actionElement()
/*     */           {
/* 127 */             Scenarios.SCENARIOS_DEFAULT_MODE = !Scenarios.SCENARIOS_DEFAULT_MODE;
/* 128 */             Game.menuManager.setViewIDWithoutAnimation(View.SCENARIOS);
/*     */           }
/*     */         });
/*     */     
/* 132 */     menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang
/* 133 */           .get("Campaign"), "", Images.outliner, CFG.PADDING, CFG.GAME_HEIGHT - 
/*     */ 
/*     */           
/* 136 */           ImageManager.getImage(Images.buttonPlay).getHeight() - CFG.PADDING * 2 - CFG.BUTTON_HEIGHT3 - CFG.PADDING - CFG.BUTTON_HEIGHT3, ImageManager.getImage(Images.buttonPlay).getWidth() * 3 / 4, CFG.BUTTON_HEIGHT3, ImageManager.getImage(Images.time).getWidth())
/*     */         {
/*     */           public void actionElement()
/*     */           {
/* 140 */             Game.menuManager.setViewID(View.SCENARIOS_CAMPAIGN);
/* 141 */             Game.menuManager.setOrderOfMenu_Scenarios();
/*     */           }
/*     */         });
/*     */     
/* 145 */     menuElements.add(new ButtonFlag2_CivName_Random(CFG.PADDING, CFG.GAME_HEIGHT - ImageManager.getImage(Images.buttonPlay).getHeight() - CFG.PADDING * 4 - CFG.BUTTON_HEIGHT3 * 2 - ImageManager.getImage(Images.flagOverDefault).getHeight() + CFG.TEXT_HEIGHT + CFG.PADDING * 2, true)
/*     */         {
/*     */           public void actionElement() {
/* 148 */             MapScenarios.loadRandomScenario();
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 153 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 154 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 156 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("RandomScenario"), Colors.HOVER_GOLD));
/* 157 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.dice, CFG.PADDING, 0));
/* 158 */             nElements.add(new MenuElement_HoverElement(nData));
/* 159 */             nData.clear();
/*     */             
/* 161 */             this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */           }
/*     */         });
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 172 */     initMenu(null, 0, 0, CFG.GAME_WIDTH, CFG.GAME_HEIGHT, menuElements, true);
/*     */     
/* 174 */     updateDesc();
/*     */   }
/*     */   
/*     */   public void updateDesc() {
/* 178 */     if (!SCENARIOS_DEFAULT_MODE) {
/* 179 */       getMenuElement(2).setText("");
/*     */       
/*     */       return;
/*     */     } 
/* 183 */     if (currentActiveDescID != activeDescID) {
/* 184 */       String sDesc = "";
/*     */       
/* 186 */       if (FileManager.loadFile("map/" + Game.map.getFile_ActiveMap_Path() + "scenarios/" + (String)Game.mapScenarios.lScenarios_TagsList.get(activeDescID) + "/" + "Desc.txt").exists()) {
/* 187 */         FileHandle tempFileT = FileManager.loadFile("map/" + Game.map.getFile_ActiveMap_Path() + "scenarios/" + (String)Game.mapScenarios.lScenarios_TagsList.get(activeDescID) + "/" + "Desc.txt");
/* 188 */         String tempT = tempFileT.readString();
/* 189 */         String[] sSplit = tempT.split(";");
/*     */         
/* 191 */         for (int i = 0; i < sSplit.length; i++) {
/* 192 */           sDesc = sDesc + Game.lang.get(sSplit[i]) + ((i == sSplit.length - 1) ? "" : " ");
/*     */         }
/*     */       } 
/*     */       
/* 196 */       currentActiveDescID = activeDescID;
/*     */       
/* 198 */       getMenuElement(2).setText(sDesc);
/*     */     } 
/*     */   }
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
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 221 */     updateDesc();
/*     */     
/* 223 */     oSB.setColor(new Color(0.050980393F, 0.08627451F, 0.13333334F, 1.0F));
/* 224 */     InitGame.background.draw(oSB, iTranslateX + (CFG.GAME_WIDTH - InitGame.backgroundWidth) / 2, iTranslateY + (CFG.GAME_HEIGHT - InitGame.backgroundHeight) / 2, InitGame.backgroundWidth, InitGame.backgroundHeight);
/* 225 */     oSB.setColor(Color.WHITE);
/*     */     
/* 227 */     oSB.setShader(Renderer.shaderAlpha);
/*     */     
/* 229 */     InitGame.background.getTexture().bind(1);
/* 230 */     Gdx.gl.glActiveTexture(33984);
/*     */     
/* 232 */     Images.gradientXY.draw(oSB, getPosX() + (CFG.GAME_WIDTH - InitGame.backgroundWidth) / 2 + iTranslateX, getPosY() + (CFG.GAME_HEIGHT - InitGame.backgroundHeight) / 2 + iTranslateY, InitGame.backgroundWidth, InitGame.backgroundHeight);
/*     */     
/* 234 */     oSB.flush();
/* 235 */     oSB.setShader(Renderer.shaderDefault);
/*     */     
/* 237 */     oSB.setColor(MainMenu.sparksColors);
/* 238 */     MenuManager.sparksAnimation.draw2(oSB, iTranslateX, CFG.GAME_HEIGHT - Images.sparkHeight + iTranslateY, CFG.GAME_WIDTH, Images.sparkHeight);
/* 239 */     MenuManager.sparksAnimationHover.draw2(oSB, iTranslateX, iTranslateY, CFG.GAME_WIDTH, Images.sparkHeight, false, true);
/* 240 */     oSB.setColor(Color.WHITE);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 249 */     oSB.setColor(Color.WHITE);
/*     */     
/* 251 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ 
/*     */   
/*     */   public void onHovered() {
/* 256 */     super.onHovered();
/*     */     
/* 258 */     Game.menuManager.setOrderOfMenu_Scenarios();
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menus\NewGame\Scenarios\Scenarios.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */