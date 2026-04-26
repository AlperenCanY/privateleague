/*     */ package aoc.kingdoms.lukasz.menus;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.FileManager;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.SteamPublishThread;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu.View;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitle;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonCurrentSituation_Value;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonMain;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Button_TextBonus;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Line;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text_Desc;
/*     */ import aoc.kingdoms.lukasz.menus.LoadSave.Menu_Load_Workshop;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.Gdx;
/*     */ import com.badlogic.gdx.files.FileHandle;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ public class WorkshopMenu
/*     */   extends Menu
/*     */ {
/*  35 */   public static List<String> lMods = new ArrayList<>();
/*     */   public WorkshopMenu() {
/*     */     FileHandle[] files;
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
/*  49 */     lMods.clear();
/*     */     
/*  51 */     menuElements.add(new ButtonMain(Game.lang.get("Back"), 1, -1, paddingLeft, CFG.PADDING, CFG.LEFT_MENU_WIDTH2 - paddingLeft * 2, true)
/*     */         {
/*     */           public void actionElement() {
/*  54 */             Renderer.drawArmyInProvince = true;
/*  55 */             Game.menuManager.setViewID(View.EDITOR);
/*     */           }
/*     */         });
/*  58 */     buttonY += ((MenuElement)menuElements.get(0)).getHeight() + buttonYPadding;
/*     */ 
/*     */ 
/*     */     
/*  62 */     if (FileManager.IS_MAC) {
/*  63 */       files = Gdx.files.external("mods/").list();
/*     */     } else {
/*  65 */       files = Gdx.files.local("mods/").list();
/*     */     } 
/*     */     
/*  68 */     for (FileHandle file : files) {
/*  69 */       lMods.add(file.name());
/*     */     }
/*     */ 
/*     */     
/*  73 */     for (int i = 0; i < lMods.size(); i++) {
/*  74 */       if (!((String)lMods.get(i)).equals("GameCivs")) {
/*     */ 
/*     */ 
/*     */         
/*  78 */         menuElements.add(new ButtonCurrentSituation_Value(lMods.get(i), Images.technology2, paddingLeft, buttonY, CFG.LEFT_MENU_WIDTH2 - paddingLeft * 2, CFG.BUTTON_HEIGHT, ImageManager.getImage(Images.gold).getWidth() + CFG.PADDING * 4, true, i)
/*     */             {
/*     */               public void actionElement() {
/*  81 */                 if (Gdx.files.internal("mods/" + (String)WorkshopMenu.lMods.get(getCurrent()) + "/mod.txt").exists() || (FileManager.IS_MAC && Gdx.files.external("mods/" + (String)WorkshopMenu.lMods.get(getCurrent()) + "/mod.txt").exists())) {
/*  82 */                   Menu_Load_Workshop.uploaded = false;
/*  83 */                   Game.menuManager.setViewIDWithoutAnimation(View.LOAD_WORKSHOP_PUBLISH);
/*     */                   
/*  85 */                   SteamPublishThread.key = WorkshopMenu.lMods.get(getCurrent());
/*     */                   
/*  87 */                   SteamPublishThread nSteamPublish = new SteamPublishThread();
/*  88 */                   nSteamPublish.start();
/*     */                 } else {
/*     */                   
/*  91 */                   Game.menuManager.addToast_Error(Game.lang.get("MissingFile") + ": mods/" + (String)WorkshopMenu.lMods.get(getCurrent()) + "/mod.txt", Images.x);
/*     */                 } 
/*     */               }
/*     */ 
/*     */               
/*     */               public void buildElementHover() {
/*  97 */                 List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  98 */                 List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */                 
/* 100 */                 nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Publish"), "", Images.technology2, CFG.FONT_REGULAR, CFG.FONT_REGULAR, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 101 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 102 */                 nData.clear();
/*     */                 
/* 104 */                 nData.add(new MenuElement_HoverElement_Type_Line());
/* 105 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 106 */                 nData.clear();
/*     */                 
/* 108 */                 nData.add(new MenuElement_HoverElement_Type_Text_Desc(Game.lang.get("AfterClickingTheGameFreezesAndAllFilesAreTransferredJustWait"), CFG.FONT_REGULAR, Colors.HOVER_RIGHT));
/* 109 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 110 */                 nData.clear();
/*     */                 
/* 112 */                 this.menuElementHover = new MenuElement_Hover(nElements);
/*     */               }
/*     */             });
/* 115 */         buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */       } 
/*     */     } 
/*     */     
/* 119 */     initMenu(new MenuTitle("", 1.0F, titleHeight, true, true), menuX, titleHeight + menuY, CFG.LEFT_MENU_WIDTH2, CFG.GAME_HEIGHT - titleHeight - menuY - CFG.PADDING * 2, menuElements, true, false);
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 124 */     Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() - getTitle().getHeight() + iTranslateY, getWidth(), getHeight() + getTitle().getHeight() + CFG.PADDING);
/* 125 */     Renderer.drawEditorMenuBG(oSB, getPosX(), getPosY(), getWidth(), getHeight() + CFG.PADDING, iTranslateX, iTranslateY);
/* 126 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ 
/*     */   
/*     */   public void updateLanguage() {
/* 131 */     super.updateLanguage();
/*     */     
/* 133 */     getTitle().setText(Game.lang.get("SubmitYourModsToTheSteamWorkshop"));
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menus\WorkshopMenu.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */