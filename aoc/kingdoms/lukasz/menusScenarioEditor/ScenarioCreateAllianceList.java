/*     */ package aoc.kingdoms.lukasz.menusScenarioEditor;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Keyboard;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.map.allianceHRE.Alliance;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitle;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonGame;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG_ID_FlagCiv;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG_Write;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_Title_v2Center;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ScenarioCreateAllianceList
/*     */   extends Menu
/*     */ {
/*     */   public static Alliance editAlliance;
/*  34 */   public static String sMessageName = "";
/*     */   
/*  36 */   public static String sMessageLeader = "";
/*  37 */   public static String sMessageFirstTier = "";
/*  38 */   public static String sMessageRest = "";
/*  39 */   public static String sMessageFlag = "";
/*     */   
/*     */   public ScenarioCreateAllianceList() {
/*  42 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  44 */     int paddingLeft = CFG.PADDING * 2;
/*  45 */     int titleHeight = CFG.BUTTON_HEIGHT;
/*     */     
/*  47 */     int menuX = CFG.PADDING * 4;
/*  48 */     int menuY = CFG.BUTTON_HEIGHT + CFG.PADDING * 4 + Images.boxTitleBORDERWIDTH;
/*     */     
/*  50 */     int buttonYPadding = CFG.PADDING * 2;
/*  51 */     int buttonY = 0;
/*     */     
/*  53 */     int menuWidth = ImageManager.getImage(Images.insideTop500).getWidth();
/*     */     
/*  55 */     sMessageName = editAlliance.Name_Alliance;
/*  56 */     sMessageLeader = editAlliance.Name_Leader;
/*  57 */     sMessageFirstTier = editAlliance.Name_FirstTier;
/*  58 */     sMessageRest = editAlliance.Name_Rest;
/*  59 */     sMessageFlag = editAlliance.FlagTag;
/*     */     
/*  61 */     menuElements.add(new Text_Title_v2Center(Game.lang.get("AllianceName"), -1, Images.boxTitleBORDERWIDTH, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 6));
/*  62 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/*  64 */     menuElements.add(new Text_StaticBG_Write(Game.lang.get("Name") + ": ", CFG.FONT_REGULAR_SMALL, CFG.PADDING * 2, paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.BUTTON_HEIGHT2)
/*     */         {
/*     */           public String getTextToDraw() {
/*  67 */             return ScenarioCreateAllianceList.sMessageName + ((Keyboard.keyboardActionType == Keyboard.KeyboardActionType.SCENARIO_CREATE_ALLIANCE_NAME) ? Keyboard.getKeyboardVerticalLine() : "");
/*     */           }
/*     */ 
/*     */           
/*     */           public void actionElement() {
/*  72 */             Game.keyboard.showKeyboard(Keyboard.KeyboardActionType.SCENARIO_CREATE_ALLIANCE_NAME, ScenarioCreateAllianceList.sMessageName);
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/*  77 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  78 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/*  80 */             nData.add(new MenuElement_HoverElement_Type_TextTitle("Name of the Alliance", CFG.FONT_BOLD, Colors.HOVER_GOLD));
/*  81 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle(Images.alliance, CFG.PADDING, 0));
/*  82 */             nElements.add(new MenuElement_HoverElement(nData));
/*  83 */             nData.clear();
/*     */             
/*  85 */             nData.add(new MenuElement_HoverElement_Type_TextTitle("Example: ", CFG.FONT_BOLD, Colors.HOVER_LEFT));
/*  86 */             nData.add(new MenuElement_HoverElement_Type_TextTitle("Holy Roman Empire", CFG.FONT_BOLD, Colors.HOVER_GOLD));
/*  87 */             nElements.add(new MenuElement_HoverElement(nData));
/*  88 */             nData.clear();
/*     */             
/*  90 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/*  93 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/*  95 */     menuElements.add(new Text_StaticBG_Write(Game.lang.get("Flag") + ", " + Game.lang.get("Tag") + ": ", CFG.FONT_REGULAR_SMALL, CFG.PADDING * 2, paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.BUTTON_HEIGHT2)
/*     */         {
/*     */           public String getTextToDraw() {
/*  98 */             return ScenarioCreateAllianceList.sMessageFlag + ((Keyboard.keyboardActionType == Keyboard.KeyboardActionType.SCENARIO_CREATE_ALLIANCE_FLAG) ? Keyboard.getKeyboardVerticalLine() : "");
/*     */           }
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 103 */             Game.keyboard.showKeyboard(Keyboard.KeyboardActionType.SCENARIO_CREATE_ALLIANCE_FLAG, ScenarioCreateAllianceList.sMessageFlag);
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 108 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 109 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 111 */             nData.add(new MenuElement_HoverElement_Type_TextTitle("Flag of the Alliance", CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 112 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle(Images.alliance, CFG.PADDING, 0));
/* 113 */             nElements.add(new MenuElement_HoverElement(nData));
/* 114 */             nData.clear();
/*     */             
/* 116 */             nData.add(new MenuElement_HoverElement_Type_TextTitle("Path: ", CFG.FONT_BOLD, Colors.HOVER_LEFT));
/* 117 */             nData.add(new MenuElement_HoverElement_Type_TextTitle("gfx/flagsXH/" + ScenarioCreateAllianceList.sMessageFlag + ".png", CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 118 */             nElements.add(new MenuElement_HoverElement(nData));
/* 119 */             nData.clear();
/*     */             
/* 121 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 124 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/* 126 */     menuElements.add(new ButtonGame("Type of the Alliance: " + editAlliance.getTypeOfAlliance_Name(), paddingLeft, buttonY, menuWidth - paddingLeft * 2 - CFG.BUTTON_WIDTH - CFG.PADDING, CFG.BUTTON_HEIGHT)
/*     */         {
/*     */           public void actionElement() {}
/*     */         });
/*     */     
/* 131 */     menuElements.add(new ButtonGame(">>", paddingLeft + menuWidth - paddingLeft * 2 - CFG.BUTTON_WIDTH - CFG.PADDING + CFG.PADDING, buttonY, CFG.BUTTON_WIDTH, CFG.BUTTON_HEIGHT)
/*     */         {
/*     */           public void actionElement() {
/* 134 */             ScenarioCreateAllianceList.editAlliance.incTypeOfAlliance();
/* 135 */             Game.menuManager.rebuildInGame_ScenarioEditorCreateAlliance_Edit_SavePos();
/*     */           }
/*     */         });
/* 138 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/* 140 */     menuElements.add(new Text_Title_v2Center(Game.lang.get("Leader"), -1, Images.boxTitleBORDERWIDTH, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 6));
/* 141 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/* 143 */     menuElements.add(new Text_StaticBG_Write(Game.lang.get("Name") + ": ", CFG.FONT_REGULAR_SMALL, CFG.PADDING * 2, paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.BUTTON_HEIGHT2)
/*     */         {
/*     */           public String getTextToDraw() {
/* 146 */             return ScenarioCreateAllianceList.sMessageLeader + ((Keyboard.keyboardActionType == Keyboard.KeyboardActionType.SCENARIO_CREATE_ALLIANCE_LEADER) ? Keyboard.getKeyboardVerticalLine() : "");
/*     */           }
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 151 */             Game.keyboard.showKeyboard(Keyboard.KeyboardActionType.SCENARIO_CREATE_ALLIANCE_LEADER, ScenarioCreateAllianceList.sMessageLeader);
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 156 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 157 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 159 */             nData.add(new MenuElement_HoverElement_Type_TextTitle("Name of the Leader", CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 160 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle(Images.alliance, CFG.PADDING, 0));
/* 161 */             nElements.add(new MenuElement_HoverElement(nData));
/* 162 */             nData.clear();
/*     */             
/* 164 */             nData.add(new MenuElement_HoverElement_Type_TextTitle("Example: ", CFG.FONT_BOLD, Colors.HOVER_LEFT));
/* 165 */             nData.add(new MenuElement_HoverElement_Type_TextTitle("Emperor", CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 166 */             nElements.add(new MenuElement_HoverElement(nData));
/* 167 */             nData.clear();
/*     */             
/* 169 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 172 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/* 174 */     menuElements.add(new Text_StaticBG_ID_FlagCiv((editAlliance.iLeaderCivID == 0) ? Game.lang.get("SelectCivilization") : Game.getCiv(editAlliance.iLeaderCivID).getCivName(), CFG.FONT_REGULAR_SMALL, CFG.PADDING * 2, paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.BUTTON_HEIGHT4, editAlliance.iLeaderCivID)
/*     */         {
/*     */           public void actionElement() {
/* 177 */             if (Game.iActiveProvince >= 0 && Game.getProvince(Game.iActiveProvince).getCivID() > 0) {
/* 178 */               ScenarioCreateAllianceList.editAlliance.setLeader(Game.getProvince(Game.iActiveProvince).getCivID());
/*     */               
/* 180 */               this.id = ScenarioCreateAllianceList.editAlliance.iLeaderCivID;
/* 181 */               setText((ScenarioCreateAllianceList.editAlliance.iLeaderCivID == 0) ? Game.lang.get("SelectCivilization") : Game.getCiv(ScenarioCreateAllianceList.editAlliance.iLeaderCivID).getCivName());
/*     */             } 
/*     */           }
/*     */ 
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 188 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 189 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 191 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SelectProvince"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 192 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle(Images.provinces, CFG.PADDING, 0));
/* 193 */             nElements.add(new MenuElement_HoverElement(nData));
/* 194 */             nData.clear();
/*     */             
/* 196 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 199 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */ 
/*     */ 
/*     */     
/* 203 */     menuElements.add(new Text_Title_v2Center(Game.lang.get("Electors"), -1, Images.boxTitleBORDERWIDTH, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 6));
/* 204 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/* 206 */     menuElements.add(new Text_StaticBG_Write(Game.lang.get("Name") + ": ", CFG.FONT_REGULAR_SMALL, CFG.PADDING * 2, paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.BUTTON_HEIGHT2)
/*     */         {
/*     */           public String getTextToDraw() {
/* 209 */             return ScenarioCreateAllianceList.sMessageFirstTier + ((Keyboard.keyboardActionType == Keyboard.KeyboardActionType.SCENARIO_CREATE_ALLIANCE_FIRST_TIER) ? Keyboard.getKeyboardVerticalLine() : "");
/*     */           }
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 214 */             Game.keyboard.showKeyboard(Keyboard.KeyboardActionType.SCENARIO_CREATE_ALLIANCE_FIRST_TIER, ScenarioCreateAllianceList.sMessageFirstTier);
/*     */           }
/*     */         });
/* 217 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/* 219 */     menuElements.add(new ButtonGame(Game.lang.get("AddCivilization"), paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.BUTTON_HEIGHT)
/*     */         {
/*     */           public void actionElement() {
/* 222 */             if (Game.iActiveProvince >= 0 && Game.getProvince(Game.iActiveProvince).getCivID() > 0) {
/* 223 */               ScenarioCreateAllianceList.editAlliance.addFirstTier(Game.getProvince(Game.iActiveProvince).getCivID());
/*     */               
/* 225 */               Game.menuManager.rebuildInGame_ScenarioEditorCreateAlliance_Edit_SavePos();
/*     */             } 
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 231 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 232 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 234 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SelectProvince"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 235 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle(Images.provinces, CFG.PADDING, 0));
/* 236 */             nElements.add(new MenuElement_HoverElement(nData));
/* 237 */             nData.clear();
/*     */             
/* 239 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 242 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     int i;
/* 244 */     for (i = 0; i < editAlliance.firstTier.size(); i++) {
/* 245 */       menuElements.add(new Text_StaticBG_ID_FlagCiv(Game.getCiv(((Integer)editAlliance.firstTier.get(i)).intValue()).getCivName(), CFG.FONT_REGULAR_SMALL, CFG.PADDING * 2, paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.BUTTON_HEIGHT4, ((Integer)editAlliance.firstTier.get(i)).intValue())
/*     */           {
/*     */             public String getTextToDraw() {
/* 248 */               return ScenarioCreateAllianceList.sMessageFirstTier + ": " + this.sText;
/*     */             }
/*     */ 
/*     */             
/*     */             public void actionElement() {
/* 253 */               ScenarioCreateAllianceList.editAlliance.removeFirstTier(getCurrent());
/*     */               
/* 255 */               Game.menuManager.addToastGold(Game.lang.get("Removed"), Images.v);
/*     */               
/* 257 */               Game.menuManager.rebuildInGame_ScenarioEditorCreateAlliance_Edit_SavePos();
/*     */             }
/*     */ 
/*     */             
/*     */             public void buildElementHover() {
/* 262 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 263 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */               
/* 265 */               nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Remove"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 266 */               nData.add(new MenuElement_HoverElement_Type_ImageTitle(Images.x, CFG.PADDING, 0));
/* 267 */               nElements.add(new MenuElement_HoverElement(nData));
/* 268 */               nData.clear();
/*     */               
/* 270 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*     */             }
/*     */           });
/* 273 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 281 */     menuElements.add(new Text_Title_v2Center(Game.lang.get("Princes"), -1, Images.boxTitleBORDERWIDTH, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 6));
/* 282 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/* 284 */     menuElements.add(new Text_StaticBG_Write(Game.lang.get("Name") + ": ", CFG.FONT_REGULAR_SMALL, CFG.PADDING * 2, paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.BUTTON_HEIGHT2)
/*     */         {
/*     */           public String getTextToDraw()
/*     */           {
/* 288 */             return ScenarioCreateAllianceList.sMessageRest + ((Keyboard.keyboardActionType == Keyboard.KeyboardActionType.SCENARIO_CREATE_ALLIANCE_REST) ? Keyboard.getKeyboardVerticalLine() : "");
/*     */           }
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 293 */             Game.keyboard.showKeyboard(Keyboard.KeyboardActionType.SCENARIO_CREATE_ALLIANCE_REST, ScenarioCreateAllianceList.sMessageRest);
/*     */           }
/*     */         });
/* 296 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/* 298 */     menuElements.add(new ButtonGame(Game.lang.get("AddCivilization"), paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.BUTTON_HEIGHT)
/*     */         {
/*     */           public void actionElement() {
/* 301 */             if (Game.iActiveProvince >= 0 && Game.getProvince(Game.iActiveProvince).getCivID() > 0) {
/* 302 */               ScenarioCreateAllianceList.editAlliance.addSecondTier(Game.getProvince(Game.iActiveProvince).getCivID());
/*     */               
/* 304 */               Game.menuManager.rebuildInGame_ScenarioEditorCreateAlliance_Edit_SavePos();
/*     */             } 
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 310 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 311 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 313 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SelectProvince"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 314 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle(Images.provinces, CFG.PADDING, 0));
/* 315 */             nElements.add(new MenuElement_HoverElement(nData));
/* 316 */             nData.clear();
/*     */             
/* 318 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 321 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */ 
/*     */     
/* 324 */     for (i = 0; i < editAlliance.secondTier.size(); i++) {
/* 325 */       menuElements.add(new Text_StaticBG_ID_FlagCiv(Game.getCiv(((Integer)editAlliance.secondTier.get(i)).intValue()).getCivName(), CFG.FONT_REGULAR_SMALL, CFG.PADDING * 2, paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.BUTTON_HEIGHT4, ((Integer)editAlliance.secondTier.get(i)).intValue())
/*     */           {
/*     */             public String getTextToDraw() {
/* 328 */               return ScenarioCreateAllianceList.sMessageRest + ": " + this.sText;
/*     */             }
/*     */ 
/*     */             
/*     */             public void actionElement() {
/* 333 */               ScenarioCreateAllianceList.editAlliance.removeSecondTier(getCurrent());
/*     */               
/* 335 */               Game.menuManager.addToastGold(Game.lang.get("Removed"), Images.v);
/*     */               
/* 337 */               Game.menuManager.rebuildInGame_ScenarioEditorCreateAlliance_Edit_SavePos();
/*     */             }
/*     */ 
/*     */             
/*     */             public void buildElementHover() {
/* 342 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 343 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */               
/* 345 */               nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Remove"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 346 */               nData.add(new MenuElement_HoverElement_Type_ImageTitle(Images.x, CFG.PADDING, 0));
/* 347 */               nElements.add(new MenuElement_HoverElement(nData));
/* 348 */               nData.clear();
/*     */               
/* 350 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*     */             }
/*     */           });
/* 353 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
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
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 384 */     initMenu(new MenuTitle("", 1.0F, titleHeight, true, true), menuX, titleHeight + menuY, menuWidth, Math.min(buttonY, CFG.GAME_HEIGHT - titleHeight - menuY * 2), menuElements, true);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void drawEditorMenuBG(SpriteBatch oSB, int iX, int iY, int iWidth, int iHeight, int iTranslateX, int iTranslateY) {
/* 390 */     Renderer.drawBoxCorner(oSB, iX + iTranslateX, iY - getTitle().getHeight() + iTranslateY, iWidth, iHeight + getTitle().getHeight() + CFG.PADDING);
/* 391 */     Renderer.drawBox_EDGE_TOP_LR(oSB, Images.mainBox, iX + iTranslateX, iY + iTranslateY, iWidth, iHeight + CFG.PADDING, true);
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 396 */     drawEditorMenuBG(oSB, getPosX(), getPosY(), getWidth(), getHeight(), iTranslateX, iTranslateY);
/* 397 */     beginClip(oSB, iTranslateX, iTranslateY, menuIsActive);
/* 398 */     drawMenu(oSB, iTranslateX, iTranslateY, menuIsActive);
/* 399 */     endClip(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void updateLanguage() {
/* 406 */     super.updateLanguage();
/* 407 */     getTitle().setText(Game.lang.get("CreateAlliance"));
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusScenarioEditor\ScenarioCreateAllianceList.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */