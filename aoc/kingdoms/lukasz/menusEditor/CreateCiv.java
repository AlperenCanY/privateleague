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
/*     */ 
/*     */ public class CreateCiv
/*     */   extends Menu
/*     */ {
/*  40 */   public static Game.LoadCivilizationData nCiv = new Game.LoadCivilizationData();
/*     */   
/*  42 */   private final String sCivTAG = "Civilization TAG";
/*  43 */   private String sCivName = "";
/*     */   
/*  45 */   public static View goBackTo = View.EDITOR;
/*     */   
/*     */   public static boolean saveFlag = false;
/*     */   
/*     */   public CreateCiv() {
/*  50 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  52 */     int paddingLeft = CFG.PADDING * 2;
/*  53 */     int titleHeight = CFG.BUTTON_HEIGHT;
/*     */     
/*  55 */     int menuX = CFG.GAME_WIDTH / 10;
/*  56 */     int menuY = CFG.GAME_HEIGHT / 10;
/*     */     
/*  58 */     int buttonYPadding = CFG.PADDING * 2;
/*  59 */     int buttonY = buttonYPadding;
/*     */     
/*  61 */     int textPosX = CFG.PADDING * 4;
/*     */     
/*  63 */     this.sCivName = Game.lang.get("Name");
/*     */     
/*  65 */     if (nCiv.Name == null) {
/*  66 */       nCiv.Name = "";
/*     */     }
/*     */     
/*  69 */     if (nCiv.Tag == null) {
/*  70 */       nCiv.Tag = "" + CFG.extraRandomTag2();
/*     */     }
/*     */     
/*  73 */     nCiv.iR = Game.oR.nextInt(255);
/*  74 */     nCiv.iG = Game.oR.nextInt(255);
/*  75 */     nCiv.iB = Game.oR.nextInt(255);
/*     */     
/*  77 */     buttonY += 44 + buttonYPadding;
/*     */     
/*  79 */     menuElements.add(new ButtonMain(nCiv.Tag, 1, textPosX, paddingLeft, buttonY, CFG.LEFT_MENU_WIDTH - paddingLeft * 2, true)
/*     */         {
/*     */           public String getTextToDraw() {
/*  82 */             return "Civilization TAG: " + CreateCiv.nCiv.Tag + ((Keyboard.keyboardActionType == Keyboard.KeyboardActionType.CREATE_CIV_EDIT) ? Keyboard.getKeyboardVerticalLine() : "");
/*     */           }
/*     */ 
/*     */           
/*     */           public void actionElement() {
/*  87 */             Game.keyboard.showKeyboard(Keyboard.KeyboardActionType.CREATE_CIV_EDIT, CreateCiv.nCiv.Tag);
/*     */           }
/*     */ 
/*     */           
/*     */           public int getButtonBG() {
/*  92 */             return (Keyboard.keyboardMode && Keyboard.keyboardActionType == Keyboard.KeyboardActionType.CREATE_CIV_EDIT) ? super.getButtonBG_Active() : super.getButtonBG();
/*     */           }
/*     */ 
/*     */           
/*     */           public int getButtonBG_Active() {
/*  97 */             return (Keyboard.keyboardMode && Keyboard.keyboardActionType == Keyboard.KeyboardActionType.CREATE_CIV_EDIT) ? super.getButtonBG() : super.getButtonBG_Active();
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 102 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 103 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 105 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus("CIV_TAG: ", CreateCiv.nCiv.Tag, Images.council, CFG.FONT_REGULAR, CFG.FONT_REGULAR, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 106 */             nElements.add(new MenuElement_HoverElement(nData));
/* 107 */             nData.clear();
/*     */             
/* 109 */             nData.add(new MenuElement_HoverElement_Type_Line());
/* 110 */             nElements.add(new MenuElement_HoverElement(nData));
/* 111 */             nData.clear();
/*     */             
/* 113 */             nData.add(new MenuElement_HoverElement_Type_Text("Must be unique! No spaces and special characters!", CFG.FONT_REGULAR, Colors.HOVER_RIGHT));
/* 114 */             nElements.add(new MenuElement_HoverElement(nData));
/* 115 */             nData.clear();
/*     */             
/* 117 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 120 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */     
/* 122 */     menuElements.add(new ButtonMain(nCiv.Name, 1, textPosX, paddingLeft, buttonY, CFG.LEFT_MENU_WIDTH - paddingLeft * 2, true)
/*     */         {
/*     */           public String getTextToDraw() {
/* 125 */             return CreateCiv.this.sCivName + ": " + CreateCiv.nCiv.Name + ((Keyboard.keyboardActionType == Keyboard.KeyboardActionType.CREATE_CIV_EDIT_NAME) ? Keyboard.getKeyboardVerticalLine() : "");
/*     */           }
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 130 */             Game.keyboard.showKeyboard(Keyboard.KeyboardActionType.CREATE_CIV_EDIT_NAME, CreateCiv.nCiv.Name);
/*     */           }
/*     */ 
/*     */           
/*     */           public int getButtonBG() {
/* 135 */             return (Keyboard.keyboardMode && Keyboard.keyboardActionType == Keyboard.KeyboardActionType.CREATE_CIV_EDIT_NAME) ? super.getButtonBG_Active() : super.getButtonBG();
/*     */           }
/*     */ 
/*     */           
/*     */           public int getButtonBG_Active() {
/* 140 */             return (Keyboard.keyboardMode && Keyboard.keyboardActionType == Keyboard.KeyboardActionType.CREATE_CIV_EDIT_NAME) ? super.getButtonBG() : super.getButtonBG_Active();
/*     */           }
/*     */         });
/* 143 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */     
/* 145 */     menuElements.add(new ButtonMain(Game.lang.get("CustomizeFlag"), 1, textPosX, paddingLeft, buttonY, CFG.LEFT_MENU_WIDTH - paddingLeft * 2, true)
/*     */         {
/*     */           public void actionElement() {
/* 148 */             if (Game.menuManager.createCivFlag().getVisible()) {
/* 149 */               Game.menuManager.createCivFlag().setVisible(false);
/*     */             } else {
/*     */               
/* 152 */               Game.menuManager.createCivReligion().setVisible(false);
/* 153 */               Game.menuManager.createCivGroup().setVisible(false);
/* 154 */               Game.menuManager.createCivFlag().setVisible(false);
/*     */               
/* 156 */               Game.menuManager.rebuildCreateCivFlag();
/* 157 */               Game.menuManager.createCivFlag().setPosX(CreateCiv.this.getPosX() + CreateCiv.this.getWidth() + CFG.PADDING * 4);
/*     */             } 
/*     */           }
/*     */         });
/* 161 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */     
/* 163 */     menuElements.add(new ButtonMain(null, 1, textPosX, paddingLeft, buttonY, CFG.LEFT_MENU_WIDTH - paddingLeft * 2, true)
/*     */         {
/*     */           public void updateLanguage() {
/* 166 */             setText(Game.lang.get("CivilizationColor"));
/*     */           }
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 171 */             if (Game.menuManager.getColorPicker().getVisible()) {
/* 172 */               Game.menuManager.getColorPicker().hideColorPicker();
/*     */             } else {
/*     */               
/* 175 */               Game.menuManager.getColorPicker().setActiveRGBColor(CreateCiv.nCiv.iR / 255.0F, CreateCiv.nCiv.iG / 255.0F, CreateCiv.nCiv.iB / 255.0F);
/* 176 */               Game.menuManager.getColorPicker().setVisible(true, ColorPicker.PickerAction.CREATE_CIV_EDIT);
/*     */               
/* 178 */               Game.menuManager.getColorPicker().setPosX(CreateCiv.this.getPosX() + CreateCiv.this.getWidth() + CFG.PADDING * 4);
/* 179 */               Game.menuManager.getColorPicker().setPosY(getPosY());
/*     */             } 
/*     */           }
/*     */ 
/*     */           
/*     */           protected void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 185 */             oSB.setColor(new Color(CreateCiv.nCiv.iR / 255.0F, CreateCiv.nCiv.iG / 255.0F, CreateCiv.nCiv.iB / 255.0F, 1.0F));
/* 186 */             Images.pix.draw(oSB, iTranslateX + getPosX() + getWidth() - CFG.CIV_FLAG_WIDTH - CFG.PADDING * 2, iTranslateY + getPosY() + getHeight() / 2 - CFG.CIV_FLAG_HEIGHT / 2, CFG.CIV_FLAG_WIDTH, CFG.CIV_FLAG_HEIGHT);
/* 187 */             oSB.setColor(Color.WHITE);
/*     */             
/* 189 */             super.drawText(oSB, iTranslateX, iTranslateY, isActive);
/*     */           }
/*     */         });
/* 192 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */     
/* 194 */     menuElements.add(new ButtonMain(null, 1, textPosX, paddingLeft, buttonY, CFG.LEFT_MENU_WIDTH - paddingLeft * 2, true)
/*     */         {
/*     */           public void updateLanguage() {
/* 197 */             setText(Game.lang.get("Religion") + ": ");
/*     */           }
/*     */ 
/*     */           
/*     */           public String getTextToDraw() {
/* 202 */             return super.getTextToDraw() + (Game.religionManager.getReligion(CreateCiv.nCiv.ReligionID)).Name;
/*     */           }
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 207 */             if (Game.menuManager.createCivReligion().getVisible()) {
/* 208 */               Game.menuManager.createCivReligion().setVisible(false);
/*     */             } else {
/*     */               
/* 211 */               Game.menuManager.createCivGroup().setVisible(false);
/* 212 */               Game.menuManager.createCivFlag().setVisible(false);
/* 213 */               Game.menuManager.createCivReligion().setVisible(!Game.menuManager.createCivReligion().getVisible());
/* 214 */               Game.menuManager.createCivReligion().setPosX(CreateCiv.this.getPosX() + CreateCiv.this.getWidth() + CFG.PADDING * 4);
/*     */             } 
/*     */           }
/*     */         });
/* 218 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */     
/* 220 */     menuElements.add(new ButtonMain(null, 1, textPosX, paddingLeft, buttonY, CFG.LEFT_MENU_WIDTH - paddingLeft * 2, true)
/*     */         {
/*     */           public void updateLanguage() {
/* 223 */             setText(Game.lang.get("Group") + ": ");
/*     */           }
/*     */ 
/*     */           
/*     */           public String getTextToDraw() {
/* 228 */             return super.getTextToDraw() + (String)RulersManager.groups.get(CreateCiv.nCiv.GroupID);
/*     */           }
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 233 */             if (Game.menuManager.createCivGroup().getVisible()) {
/* 234 */               Game.menuManager.createCivGroup().setVisible(false);
/*     */             } else {
/*     */               
/* 237 */               Game.menuManager.createCivReligion().setVisible(false);
/* 238 */               Game.menuManager.createCivFlag().setVisible(false);
/* 239 */               Game.menuManager.createCivGroup().setVisible(!Game.menuManager.createCivGroup().getVisible());
/* 240 */               Game.menuManager.createCivGroup().setPosX(CreateCiv.this.getPosX() + CreateCiv.this.getWidth() + CFG.PADDING * 4);
/*     */             } 
/*     */           }
/*     */         });
/* 244 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */ 
/*     */     
/* 247 */     menuElements.add(new ButtonMain(null, 1, -1, paddingLeft, buttonY, CFG.LEFT_MENU_WIDTH - paddingLeft * 2, true)
/*     */         {
/*     */           public void updateLanguage() {
/* 250 */             setText(Game.lang.get("Save"));
/*     */           }
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 255 */             CreateCiv.this.save();
/*     */             
/* 257 */             CreateCiv.saveFlag = true;
/*     */           }
/*     */ 
/*     */           
/*     */           public boolean getClickable() {
/* 262 */             return (CreateCiv.nCiv.Name.length() > 0 && super.getClickable());
/*     */           }
/*     */         });
/* 265 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */     
/* 267 */     menuElements.add(new ButtonMain(null, 1, -1, paddingLeft, buttonY, CFG.LEFT_MENU_WIDTH - paddingLeft * 2, true)
/*     */         {
/*     */           public void updateLanguage() {
/* 270 */             setText(Game.lang.get("Back"));
/*     */           }
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 275 */             Game.menuManager.setViewID(CreateCiv.goBackTo);
/*     */           }
/*     */         });
/* 278 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */     
/* 280 */     initMenu(new MenuTitle("", 1.0F, titleHeight, true, true), menuX, titleHeight + menuY, CFG.LEFT_MENU_WIDTH, CFG.GAME_HEIGHT - titleHeight - menuY - CFG.PADDING * 2, menuElements, true);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 287 */     Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() - getTitle().getHeight() + iTranslateY, getWidth(), getHeight() + getTitle().getHeight() + CFG.PADDING);
/* 288 */     Renderer.drawEditorMenuBG(oSB, getPosX(), getPosY(), getWidth(), getHeight() + CFG.PADDING, iTranslateX, iTranslateY);
/* 289 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */     
/* 291 */     Game.flagManager.drawFlag(oSB, getPosX() + getWidth() / 2 - 34 + iTranslateX, getPosY() + CFG.PADDING * 2 + iTranslateY);
/*     */   }
/*     */ 
/*     */   
/*     */   public void drawTitle(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 296 */     if (saveFlag) {
/* 297 */       Game.flagManager.saveFlagTexture(oSB);
/* 298 */       Game.menuManager.setViewIDWithoutAnimation(goBackTo);
/*     */     } else {
/*     */       
/* 301 */       super.drawTitle(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void updateLanguage() {
/* 309 */     super.updateLanguage();
/*     */     
/* 311 */     getTitle().setText(Game.lang.get("CreateNewCivilization"));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void actionElement(int nMenuElementID) {
/* 318 */     if (Game.menuManager.getColorPicker().getVisible() && nMenuElementID != 1) {
/* 319 */       Game.menuManager.getColorPicker().hideColorPicker();
/*     */     }
/*     */     
/* 322 */     if (Game.menuManager.createCivReligion().getVisible() && nMenuElementID != 2) {
/* 323 */       Game.menuManager.createCivReligion().setVisible(false);
/*     */     }
/*     */     
/* 326 */     if (Game.menuManager.createCivGroup().getVisible() && nMenuElementID != 3) {
/* 327 */       Game.menuManager.createCivGroup().setVisible(false);
/*     */     }
/*     */     
/* 330 */     super.actionElement(nMenuElementID);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void save() {
/* 336 */     Json json = new Json();
/* 337 */     json.setTypeName(null);
/* 338 */     json.setUsePrototypes(false);
/* 339 */     json.setIgnoreUnknownFields(true);
/* 340 */     json.setOutputType(JsonWriter.OutputType.json);
/*     */     
/* 342 */     if (CFG.isDesktop()) {
/* 343 */       FileHandle file = FileManager.getSaveType("mods/GameCivs/game/civilizations/" + nCiv.Tag + ".json");
/* 344 */       file.writeString(json.prettyPrint(nCiv), false);
/*     */     } else {
/*     */       
/* 347 */       FileHandle file = Gdx.files.local("game/civilizations/" + nCiv.Tag + ".json");
/* 348 */       file.writeString(json.prettyPrint(nCiv), false);
/*     */     } 
/*     */     
/* 351 */     saveCivsList();
/*     */   }
/*     */ 
/*     */   
/*     */   private final void saveCivsList() {
/*     */     try {
/*     */       FileHandle file;
/* 358 */       if (FileManager.IS_MAC && Gdx.files.external("game/Civilizations.txt").exists()) {
/* 359 */         file = Gdx.files.external("game/Civilizations.txt");
/*     */       } else {
/* 361 */         file = Gdx.files.internal("game/Civilizations.txt");
/*     */       } 
/*     */       
/* 364 */       String tempTags = file.readString();
/*     */       
/* 366 */       if (tempTags.indexOf(nCiv.Tag) < 0) {
/* 367 */         FileHandle fileSave = FileManager.getSaveType("game/Civilizations.txt");
/* 368 */         fileSave.writeString(tempTags + nCiv.Tag + ";", false);
/*     */       } else {
/*     */         
/* 371 */         String[] tempTagsSplited = tempTags.split(";");
/*     */         
/* 373 */         boolean tAdd = true;
/*     */         
/* 375 */         for (int i = 0, iSize = tempTagsSplited.length; i < iSize; i++) {
/* 376 */           if (tempTagsSplited[i].equals(nCiv.Tag)) {
/* 377 */             tAdd = false;
/*     */             
/*     */             break;
/*     */           } 
/*     */         } 
/* 382 */         if (tAdd) {
/* 383 */           FileHandle fileSave = FileManager.getSaveType("game/Civilizations.txt");
/* 384 */           fileSave.writeString(tempTags + nCiv.Tag + ";", false);
/*     */         } else {
/*     */           
/* 387 */           onBackPressed();
/*     */           return;
/*     */         } 
/*     */       } 
/* 391 */     } catch (GdxRuntimeException ex) {
/* 392 */       FileHandle fileSave = FileManager.getSaveType("game/Civilizations.txt");
/* 393 */       fileSave.writeString(nCiv.Tag + ";", false);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusEditor\CreateCiv.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */