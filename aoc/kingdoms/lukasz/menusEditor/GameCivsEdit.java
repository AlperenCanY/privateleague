/*     */ package aoc.kingdoms.lukasz.menusEditor;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.FileManager;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Keyboard;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.map.RulersManager;
/*     */ import aoc.kingdoms.lukasz.menu.ColorPicker;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu.View;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitle;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonMain;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Button_TextBonus;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Line;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.Gdx;
/*     */ import com.badlogic.gdx.files.FileHandle;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import com.badlogic.gdx.utils.GdxRuntimeException;
/*     */ import com.badlogic.gdx.utils.Json;
/*     */ import com.badlogic.gdx.utils.JsonWriter;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class GameCivsEdit
/*     */   extends Menu
/*     */ {
/*  39 */   public static Game.LoadCivilizationData nCiv = new Game.LoadCivilizationData();
/*     */   
/*  41 */   private final String sCivTAG = "Civilization TAG";
/*  42 */   private String sCivName = "";
/*     */   
/*     */   public static View goBackTo;
/*     */   
/*     */   public GameCivsEdit() {
/*  47 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  49 */     int paddingLeft = CFG.PADDING * 2;
/*  50 */     int titleHeight = CFG.BUTTON_HEIGHT;
/*     */     
/*  52 */     int menuX = CFG.GAME_WIDTH / 10;
/*  53 */     int menuY = CFG.GAME_HEIGHT / 10;
/*     */     
/*  55 */     int buttonYPadding = CFG.PADDING * 2;
/*  56 */     int buttonY = buttonYPadding;
/*     */     
/*  58 */     int textPosX = CFG.PADDING * 4;
/*     */     
/*  60 */     this.sCivName = Game.lang.get("Name");
/*     */     
/*  62 */     if (nCiv.Name == null) {
/*  63 */       nCiv.Name = "";
/*     */     }
/*     */     
/*  66 */     menuElements.add(new ButtonMain(nCiv.Tag, 1, textPosX, paddingLeft, buttonY, CFG.LEFT_MENU_WIDTH - paddingLeft * 2, true)
/*     */         {
/*     */           public String getTextToDraw() {
/*  69 */             return "Civilization TAG: " + GameCivsEdit.nCiv.Tag + ((Keyboard.keyboardActionType == Keyboard.KeyboardActionType.GAMECIVS_EDIT) ? Keyboard.getKeyboardVerticalLine() : "");
/*     */           }
/*     */ 
/*     */           
/*     */           public void actionElement() {
/*  74 */             Game.keyboard.showKeyboard(Keyboard.KeyboardActionType.GAMECIVS_EDIT, GameCivsEdit.nCiv.Tag);
/*     */           }
/*     */ 
/*     */           
/*     */           public int getButtonBG() {
/*  79 */             return (Keyboard.keyboardMode && Keyboard.keyboardActionType == Keyboard.KeyboardActionType.GAMECIVS_EDIT) ? super.getButtonBG_Active() : super.getButtonBG();
/*     */           }
/*     */ 
/*     */           
/*     */           public int getButtonBG_Active() {
/*  84 */             return (Keyboard.keyboardMode && Keyboard.keyboardActionType == Keyboard.KeyboardActionType.GAMECIVS_EDIT) ? super.getButtonBG() : super.getButtonBG_Active();
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/*  89 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  90 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/*  92 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus("CIV_TAG: ", GameCivsEdit.nCiv.Tag, Images.council, CFG.FONT_REGULAR, CFG.FONT_REGULAR, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/*  93 */             nElements.add(new MenuElement_HoverElement(nData));
/*  94 */             nData.clear();
/*     */             
/*  96 */             nData.add(new MenuElement_HoverElement_Type_Line());
/*  97 */             nElements.add(new MenuElement_HoverElement(nData));
/*  98 */             nData.clear();
/*     */             
/* 100 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus("How to add flag:", "", Images.council, CFG.FONT_REGULAR, CFG.FONT_REGULAR, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 101 */             nElements.add(new MenuElement_HoverElement(nData));
/* 102 */             nData.clear();
/*     */             
/* 104 */             nData.add(new MenuElement_HoverElement_Type_Line());
/* 105 */             nElements.add(new MenuElement_HoverElement(nData));
/* 106 */             nData.clear();
/*     */             
/* 108 */             nData.add(new MenuElement_HoverElement_Type_Text("Go to:", CFG.FONT_REGULAR, Colors.HOVER_RIGHT));
/* 109 */             nElements.add(new MenuElement_HoverElement(nData));
/* 110 */             nData.clear();
/*     */             
/* 112 */             nData.add(new MenuElement_HoverElement_Type_Text("mods/GameCivs/gfx/flagsXH/", CFG.FONT_REGULAR, Colors.COLOR_BOX_GOLD));
/* 113 */             nElements.add(new MenuElement_HoverElement(nData));
/* 114 */             nData.clear();
/*     */             
/* 116 */             nData.add(new MenuElement_HoverElement_Type_Line());
/* 117 */             nElements.add(new MenuElement_HoverElement(nData));
/* 118 */             nData.clear();
/*     */             
/* 120 */             nData.add(new MenuElement_HoverElement_Type_Text("Add new Flag with created TAG of Civilization", CFG.FONT_REGULAR, Colors.HOVER_RIGHT));
/* 121 */             nElements.add(new MenuElement_HoverElement(nData));
/* 122 */             nData.clear();
/*     */             
/* 124 */             nData.add(new MenuElement_HoverElement_Type_Text("CIV_TAG.png", CFG.FONT_REGULAR, Colors.HOVER_RIGHT));
/* 125 */             nElements.add(new MenuElement_HoverElement(nData));
/* 126 */             nData.clear();
/*     */             
/* 128 */             nData.add(new MenuElement_HoverElement_Type_Line());
/* 129 */             nElements.add(new MenuElement_HoverElement(nData));
/* 130 */             nData.clear();
/*     */             
/* 132 */             nData.add(new MenuElement_HoverElement_Type_Text("Example: ", CFG.FONT_REGULAR, Colors.HOVER_RIGHT));
/* 133 */             nElements.add(new MenuElement_HoverElement(nData));
/* 134 */             nData.clear();
/*     */             
/* 136 */             nData.add(new MenuElement_HoverElement_Type_Text(GameCivsEdit.nCiv.Tag + ".png", CFG.FONT_REGULAR, Colors.COLOR_BOX_GOLD));
/* 137 */             nElements.add(new MenuElement_HoverElement(nData));
/* 138 */             nData.clear();
/*     */             
/* 140 */             nData.add(new MenuElement_HoverElement_Type_Line());
/* 141 */             nElements.add(new MenuElement_HoverElement(nData));
/* 142 */             nData.clear();
/*     */             
/* 144 */             nData.add(new MenuElement_HoverElement_Type_Text("Flag image dimensions: 154 px width x 100 px height", CFG.FONT_REGULAR, Colors.HOVER_RIGHT));
/* 145 */             nElements.add(new MenuElement_HoverElement(nData));
/* 146 */             nData.clear();
/*     */             
/* 148 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 151 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */     
/* 153 */     menuElements.add(new ButtonMain(nCiv.Name, 1, textPosX, paddingLeft, buttonY, CFG.LEFT_MENU_WIDTH - paddingLeft * 2, true)
/*     */         {
/*     */           public String getTextToDraw() {
/* 156 */             return GameCivsEdit.this.sCivName + ": " + GameCivsEdit.nCiv.Name + ((Keyboard.keyboardActionType == Keyboard.KeyboardActionType.GAMECIVS_EDIT_NAME) ? Keyboard.getKeyboardVerticalLine() : "");
/*     */           }
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 161 */             Game.keyboard.showKeyboard(Keyboard.KeyboardActionType.GAMECIVS_EDIT_NAME, GameCivsEdit.nCiv.Name);
/*     */           }
/*     */ 
/*     */           
/*     */           public int getButtonBG() {
/* 166 */             return (Keyboard.keyboardMode && Keyboard.keyboardActionType == Keyboard.KeyboardActionType.GAMECIVS_EDIT_NAME) ? super.getButtonBG_Active() : super.getButtonBG();
/*     */           }
/*     */ 
/*     */           
/*     */           public int getButtonBG_Active() {
/* 171 */             return (Keyboard.keyboardMode && Keyboard.keyboardActionType == Keyboard.KeyboardActionType.GAMECIVS_EDIT_NAME) ? super.getButtonBG() : super.getButtonBG_Active();
/*     */           }
/*     */         });
/* 174 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */     
/* 176 */     menuElements.add(new ButtonMain(null, 1, textPosX, paddingLeft, buttonY, CFG.LEFT_MENU_WIDTH - paddingLeft * 2, true)
/*     */         {
/*     */           public void updateLanguage() {
/* 179 */             setText(Game.lang.get("CivilizationColor"));
/*     */           }
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 184 */             if (Game.menuManager.getColorPicker().getVisible()) {
/* 185 */               Game.menuManager.getColorPicker().hideColorPicker();
/*     */             } else {
/*     */               
/* 188 */               Game.menuManager.getColorPicker().setActiveRGBColor(GameCivsEdit.nCiv.iR / 255.0F, GameCivsEdit.nCiv.iG / 255.0F, GameCivsEdit.nCiv.iB / 255.0F);
/* 189 */               Game.menuManager.getColorPicker().setVisible(true, ColorPicker.PickerAction.GAMECIVS_EDIT);
/*     */               
/* 191 */               Game.menuManager.getColorPicker().setPosX(GameCivsEdit.this.getPosX() + GameCivsEdit.this.getWidth() + CFG.PADDING * 4);
/* 192 */               Game.menuManager.getColorPicker().setPosY(GameCivsEdit.this.getPosY());
/*     */             } 
/*     */           }
/*     */ 
/*     */           
/*     */           protected void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 198 */             oSB.setColor(new Color(GameCivsEdit.nCiv.iR / 255.0F, GameCivsEdit.nCiv.iG / 255.0F, GameCivsEdit.nCiv.iB / 255.0F, 1.0F));
/* 199 */             Images.pix.draw(oSB, iTranslateX + getPosX() + getWidth() - CFG.CIV_FLAG_WIDTH - CFG.PADDING * 2, iTranslateY + getPosY() + getHeight() / 2 - CFG.CIV_FLAG_HEIGHT / 2, CFG.CIV_FLAG_WIDTH, CFG.CIV_FLAG_HEIGHT);
/* 200 */             oSB.setColor(Color.WHITE);
/*     */             
/* 202 */             super.drawText(oSB, iTranslateX, iTranslateY, isActive);
/*     */           }
/*     */         });
/* 205 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */     
/* 207 */     menuElements.add(new ButtonMain(null, 1, textPosX, paddingLeft, buttonY, CFG.LEFT_MENU_WIDTH - paddingLeft * 2, true)
/*     */         {
/*     */           public void updateLanguage() {
/* 210 */             setText(Game.lang.get("Religion") + ": ");
/*     */           }
/*     */ 
/*     */           
/*     */           public String getTextToDraw() {
/* 215 */             return super.getTextToDraw() + (Game.religionManager.getReligion(GameCivsEdit.nCiv.ReligionID)).Name;
/*     */           }
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 220 */             if (Game.menuManager.editorGameCivsEditReligion().getVisible()) {
/* 221 */               Game.menuManager.editorGameCivsEditReligion().setVisible(false);
/*     */             } else {
/*     */               
/* 224 */               Game.menuManager.editorGameCivsEditGroup().setVisible(false);
/* 225 */               Game.menuManager.editorGameCivsEditReligion().setVisible(!Game.menuManager.editorGameCivsEditReligion().getVisible());
/* 226 */               Game.menuManager.editorGameCivsEditReligion().setPosX(GameCivsEdit.this.getPosX() + GameCivsEdit.this.getWidth() + CFG.PADDING * 4);
/*     */             } 
/*     */           }
/*     */         });
/* 230 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */     
/* 232 */     menuElements.add(new ButtonMain(null, 1, textPosX, paddingLeft, buttonY, CFG.LEFT_MENU_WIDTH - paddingLeft * 2, true)
/*     */         {
/*     */           public void updateLanguage() {
/* 235 */             setText(Game.lang.get("Group") + ": ");
/*     */           }
/*     */ 
/*     */           
/*     */           public String getTextToDraw() {
/* 240 */             return super.getTextToDraw() + (String)RulersManager.groups.get(GameCivsEdit.nCiv.GroupID);
/*     */           }
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 245 */             if (Game.menuManager.editorGameCivsEditGroup().getVisible()) {
/* 246 */               Game.menuManager.editorGameCivsEditGroup().setVisible(false);
/*     */             } else {
/*     */               
/* 249 */               Game.menuManager.editorGameCivsEditReligion().setVisible(false);
/* 250 */               Game.menuManager.editorGameCivsEditGroup().setVisible(!Game.menuManager.editorGameCivsEditGroup().getVisible());
/* 251 */               Game.menuManager.editorGameCivsEditGroup().setPosX(GameCivsEdit.this.getPosX() + GameCivsEdit.this.getWidth() + CFG.PADDING * 4);
/*     */             } 
/*     */           }
/*     */         });
/* 255 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */     
/* 257 */     menuElements.add(new ButtonMain(nCiv.Wiki, 1, textPosX, paddingLeft, buttonY, CFG.LEFT_MENU_WIDTH - paddingLeft * 2, true)
/*     */         {
/*     */           public String getTextToDraw() {
/* 260 */             return "Wiki: " + GameCivsEdit.nCiv.Wiki + ((Keyboard.keyboardActionType == Keyboard.KeyboardActionType.GAMECIVS_EDIT_WIKI) ? Keyboard.getKeyboardVerticalLine() : "");
/*     */           }
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 265 */             Game.keyboard.showKeyboard(Keyboard.KeyboardActionType.GAMECIVS_EDIT_WIKI, GameCivsEdit.nCiv.Wiki);
/*     */           }
/*     */ 
/*     */           
/*     */           public int getButtonBG() {
/* 270 */             return (Keyboard.keyboardMode && Keyboard.keyboardActionType == Keyboard.KeyboardActionType.GAMECIVS_EDIT_WIKI) ? super.getButtonBG_Active() : super.getButtonBG();
/*     */           }
/*     */ 
/*     */           
/*     */           public int getButtonBG_Active() {
/* 275 */             return (Keyboard.keyboardMode && Keyboard.keyboardActionType == Keyboard.KeyboardActionType.GAMECIVS_EDIT_WIKI) ? super.getButtonBG() : super.getButtonBG_Active();
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 280 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 281 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 283 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Optional"), "", Images.wiki, CFG.FONT_REGULAR, CFG.FONT_REGULAR, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 284 */             nElements.add(new MenuElement_HoverElement(nData));
/* 285 */             nData.clear();
/*     */             
/* 287 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 290 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding + CFG.BUTTON_HEIGHT;
/*     */ 
/*     */     
/* 293 */     menuElements.add(new ButtonMain(null, 1, -1, paddingLeft, buttonY, CFG.LEFT_MENU_WIDTH - paddingLeft * 2, true)
/*     */         {
/*     */           public void updateLanguage() {
/* 296 */             setText(Game.lang.get("Save"));
/*     */           }
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 301 */             GameCivsEdit.this.save();
/* 302 */             Game.menuManager.setViewID(GameCivsEdit.goBackTo);
/*     */           }
/*     */ 
/*     */           
/*     */           public boolean getClickable() {
/* 307 */             return (GameCivsEdit.nCiv.Tag.length() > 0 && super.getClickable());
/*     */           }
/*     */         });
/* 310 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */     
/* 312 */     menuElements.add(new ButtonMain(null, 1, -1, paddingLeft, buttonY, CFG.LEFT_MENU_WIDTH - paddingLeft * 2, true)
/*     */         {
/*     */           public void updateLanguage() {
/* 315 */             setText(Game.lang.get("Back"));
/*     */           }
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 320 */             Game.menuManager.setViewID(GameCivsEdit.goBackTo);
/*     */           }
/*     */         });
/* 323 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */     
/* 325 */     initMenu(new MenuTitle("", 1.0F, titleHeight, true, true), menuX, titleHeight + menuY, CFG.LEFT_MENU_WIDTH, CFG.GAME_HEIGHT - titleHeight - menuY - CFG.PADDING * 2, menuElements, true);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 332 */     Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() - getTitle().getHeight() + iTranslateY, getWidth(), getHeight() + getTitle().getHeight() + CFG.PADDING);
/* 333 */     Renderer.drawEditorMenuBG(oSB, getPosX(), getPosY(), getWidth(), getHeight() + CFG.PADDING, iTranslateX, iTranslateY);
/* 334 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void updateLanguage() {
/* 341 */     super.updateLanguage();
/*     */     
/* 343 */     if (nCiv.Tag.length() > 0) {
/* 344 */       getTitle().setText(Game.lang.get("Edit") + ": " + Game.lang.getCiv(nCiv.Tag));
/*     */     } else {
/*     */       
/* 347 */       getTitle().setText(Game.lang.get("AddCivilization"));
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void actionElement(int nMenuElementID) {
/* 355 */     if (Game.menuManager.getColorPicker().getVisible() && nMenuElementID != 1) {
/* 356 */       Game.menuManager.getColorPicker().hideColorPicker();
/*     */     }
/*     */     
/* 359 */     if (Game.menuManager.editorGameCivsEditReligion().getVisible() && nMenuElementID != 2) {
/* 360 */       Game.menuManager.editorGameCivsEditReligion().setVisible(false);
/*     */     }
/*     */     
/* 363 */     if (Game.menuManager.editorGameCivsEditGroup().getVisible() && nMenuElementID != 3) {
/* 364 */       Game.menuManager.editorGameCivsEditGroup().setVisible(false);
/*     */     }
/*     */     
/* 367 */     super.actionElement(nMenuElementID);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void save() {
/* 373 */     Json json = new Json();
/* 374 */     json.setTypeName(null);
/* 375 */     json.setUsePrototypes(false);
/* 376 */     json.setIgnoreUnknownFields(true);
/* 377 */     json.setOutputType(JsonWriter.OutputType.json);
/*     */     
/* 379 */     if (CFG.isDesktop()) {
/* 380 */       FileHandle file = FileManager.getSaveType("mods/GameCivs/game/civilizations/" + nCiv.Tag + ".json");
/* 381 */       file.writeString(json.prettyPrint(nCiv), false);
/*     */     } else {
/*     */       
/* 384 */       FileHandle file = Gdx.files.local("game/civilizations/" + nCiv.Tag + ".json");
/* 385 */       file.writeString(json.prettyPrint(nCiv), false);
/*     */     } 
/*     */     
/* 388 */     saveCivsList();
/*     */   }
/*     */ 
/*     */   
/*     */   private final void saveCivsList() {
/*     */     try {
/*     */       FileHandle file;
/* 395 */       if (FileManager.IS_MAC && Gdx.files.external("game/Civilizations.txt").exists()) {
/* 396 */         file = Gdx.files.external("game/Civilizations.txt");
/*     */       } else {
/* 398 */         file = Gdx.files.internal("game/Civilizations.txt");
/*     */       } 
/*     */       
/* 401 */       String tempTags = file.readString();
/*     */       
/* 403 */       if (tempTags.indexOf(nCiv.Tag) < 0) {
/* 404 */         FileHandle fileSave = FileManager.getSaveType("game/Civilizations.txt");
/* 405 */         fileSave.writeString(tempTags + nCiv.Tag + ";", false);
/*     */       } else {
/*     */         
/* 408 */         String[] tempTagsSplited = tempTags.split(";");
/*     */         
/* 410 */         boolean tAdd = true;
/*     */         
/* 412 */         for (int i = 0, iSize = tempTagsSplited.length; i < iSize; i++) {
/* 413 */           if (tempTagsSplited[i].equals(nCiv.Tag)) {
/* 414 */             tAdd = false;
/*     */             
/*     */             break;
/*     */           } 
/*     */         } 
/* 419 */         if (tAdd) {
/* 420 */           FileHandle fileSave = FileManager.getSaveType("game/Civilizations.txt");
/* 421 */           fileSave.writeString(tempTags + nCiv.Tag + ";", false);
/*     */         } else {
/*     */           
/* 424 */           onBackPressed();
/*     */           return;
/*     */         } 
/*     */       } 
/* 428 */     } catch (GdxRuntimeException ex) {
/* 429 */       FileHandle fileSave = FileManager.getSaveType("game/Civilizations.txt");
/* 430 */       fileSave.writeString(nCiv.Tag + ";", false);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusEditor\GameCivsEdit.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */