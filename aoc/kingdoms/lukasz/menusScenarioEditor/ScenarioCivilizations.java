/*     */ package aoc.kingdoms.lukasz.menusScenarioEditor;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu.View;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.Minimap;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonMain;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_FlagTitle;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Line;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_Static;
/*     */ import aoc.kingdoms.lukasz.menus.Dialog;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ public class ScenarioCivilizations
/*     */   extends Menu
/*     */ {
/*     */   public static boolean listOfAllCivs = true;
/*     */   
/*     */   public ScenarioCivilizations() {
/*  35 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  37 */     menuElements.add(new Minimap(0, 0)
/*     */         {
/*     */           public int getPosX() {
/*  40 */             return CFG.GAME_WIDTH - getWidth();
/*     */           }
/*     */ 
/*     */           
/*     */           public int getPosY() {
/*  45 */             return CFG.GAME_HEIGHT - getHeight();
/*     */           }
/*     */         });
/*     */     
/*  49 */     menuElements.add(new Text_Static(Game.lang.get("ManageCivilizations"), CFG.PADDING, CFG.BUTTON_HEIGHT + CFG.PADDING * 3)
/*     */         {
/*     */           public int getPosX() {
/*  52 */             return CFG.GAME_WIDTH - CFG.PADDING * 4 - getTextWidth();
/*     */           }
/*     */ 
/*     */           
/*     */           public int getPosY() {
/*  57 */             return ScenarioCivilizations.this.getMenuElement(0).getPosY() - CFG.PADDING - getHeight();
/*     */           }
/*     */ 
/*     */           
/*     */           public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {
/*  62 */             Images.statsBG.draw2(oSB, getPosX() - CFG.PADDING * 3 + iTranslateX, getPosY() - CFG.PADDING * 2 + iTranslateY, Images.statsBG.getWidth(), getHeight() + CFG.PADDING * 4);
/*  63 */             Images.statsBG2.draw2(oSB, getPosX() - CFG.PADDING * 3 + Images.statsBG.getWidth() + iTranslateX, getPosY() - CFG.PADDING * 2 + iTranslateY, getWidth() + CFG.PADDING * 6 - Images.statsBG.getWidth(), getHeight() + CFG.PADDING * 4, true, false);
/*  64 */             super.draw(oSB, iTranslateX, iTranslateY, isActive, scrollableY);
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/*  69 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  70 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/*  72 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Help")));
/*  73 */             nElements.add(new MenuElement_HoverElement(nData));
/*  74 */             nData.clear();
/*     */             
/*  76 */             nData.add(new MenuElement_HoverElement_Type_Line());
/*  77 */             nElements.add(new MenuElement_HoverElement(nData));
/*  78 */             nData.clear();
/*     */             
/*  80 */             nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("ManageCivilizations"), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/*  81 */             nElements.add(new MenuElement_HoverElement(nData));
/*  82 */             nData.clear();
/*     */             
/*  84 */             nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("ClickAprovinceOnTheMapToAddOrRemoveCivilization"), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT2));
/*  85 */             nElements.add(new MenuElement_HoverElement(nData));
/*  86 */             nData.clear();
/*     */             
/*  88 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/*     */     
/*  92 */     menuElements.add(new ButtonMain(null, 1, -1, CFG.PADDING, CFG.PADDING, CFG.BUTTON_WIDTH * 2, true)
/*     */         {
/*     */           public void updateLanguage() {
/*  95 */             setText(Game.lang.get("Back"));
/*     */           }
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 100 */             Game.keyboard.hideKeyboard();
/* 101 */             Game.mapBG.requestToDisposeMinimap = true;
/* 102 */             Game.menuManager.setViewID(View.SCENARIO_WASTELAND);
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 107 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 108 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 110 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("CustomizeWasteland"), Colors.HOVER_GOLD));
/* 111 */             nElements.add(new MenuElement_HoverElement(nData));
/* 112 */             nData.clear();
/*     */             
/* 114 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/*     */     
/* 118 */     menuElements.add(new ButtonMain("", 1, -1, CFG.PADDING * 2 + CFG.BUTTON_WIDTH * 2, CFG.PADDING, CFG.BUTTON_WIDTH, true)
/*     */         {
/*     */           protected void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 121 */             oSB.setColor(Colors.getColorTopStats(isActive, getIsHovered()));
/* 122 */             ImageManager.getImage(Images.information).draw(oSB, getPosX() + getWidth() / 2 - ImageManager.getImage(Images.information).getWidth() / 2 + iTranslateX, getPosY() + getHeight() / 2 - ImageManager.getImage(Images.information).getHeight() / 2 + iTranslateY);
/* 123 */             oSB.setColor(Color.WHITE);
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 128 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 129 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 131 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Help")));
/* 132 */             nElements.add(new MenuElement_HoverElement(nData));
/* 133 */             nData.clear();
/*     */             
/* 135 */             nData.add(new MenuElement_HoverElement_Type_Line());
/* 136 */             nElements.add(new MenuElement_HoverElement(nData));
/* 137 */             nData.clear();
/*     */             
/* 139 */             nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("ManageCivilizations"), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 140 */             nElements.add(new MenuElement_HoverElement(nData));
/* 141 */             nData.clear();
/*     */             
/* 143 */             nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("ClickAprovinceOnTheMapToAddOrRemoveCivilization"), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT2));
/* 144 */             nElements.add(new MenuElement_HoverElement(nData));
/* 145 */             nData.clear();
/*     */             
/* 147 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/*     */     
/* 151 */     menuElements.add(new ButtonMain(null, 1, -1, CFG.GAME_WIDTH - CFG.BUTTON_WIDTH * 2 - CFG.PADDING, CFG.PADDING, CFG.BUTTON_WIDTH * 2, true)
/*     */         {
/*     */           public void updateLanguage() {
/* 154 */             setText(Game.lang.get("Next"));
/*     */           }
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 159 */             Game.keyboard.hideKeyboard();
/* 160 */             Game.mapBG.requestToDisposeMinimap = true;
/* 161 */             CFG.iCreateScenario_AssignProvinces_Civ = 0;
/* 162 */             Game.menuManager.setViewID(View.SCENARIO_ASSIGN);
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 167 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 168 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 170 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("AssignProvinces"), Colors.HOVER_GOLD));
/* 171 */             nElements.add(new MenuElement_HoverElement(nData));
/* 172 */             nData.clear();
/*     */             
/* 174 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/*     */ 
/*     */     
/* 179 */     menuElements.add(new ButtonMain(null, 1, -1, CFG.PADDING, CFG.GAME_HEIGHT - CFG.BUTTON_HEIGHT - CFG.PADDING, CFG.BUTTON_WIDTH * 2, true)
/*     */         {
/*     */           public void updateLanguage() {
/* 182 */             setText(Game.lang.get("Remove"));
/*     */           }
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 187 */             CFG.iCreateScenario_ActiveProvinceID = Game.iActiveProvince;
/* 188 */             Dialog.setDialogType(Dialog.DialogType.CREATE_SCENARIO_REMOVE_CIVILIZATION);
/*     */           }
/*     */ 
/*     */           
/*     */           public boolean getClickable() {
/* 193 */             return (Game.iActiveProvince >= 0 && Game.getProvince(Game.iActiveProvince).getCivID() > 0);
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/*     */             try {
/* 199 */               if (Game.iActiveProvince < 0 || Game.getProvince(Game.iActiveProvince).getCivID() <= 0) {
/* 200 */                 List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 201 */                 List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */                 
/* 203 */                 nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SelectProvince")));
/* 204 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 205 */                 nData.clear();
/*     */                 
/* 207 */                 this.menuElementHover = new MenuElement_Hover(nElements);
/*     */               } else {
/*     */                 
/* 210 */                 List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 211 */                 List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */                 
/* 213 */                 nData.add(new MenuElement_HoverElement_Type_FlagTitle(Game.getProvince(Game.iActiveProvince).getCivID()));
/* 214 */                 nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("RemoveCivilization") + ": "));
/* 215 */                 nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.getCiv(Game.getProvince(Game.iActiveProvince).getCivID()).getCivName(), Colors.HOVER_GOLD));
/* 216 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 217 */                 nData.clear();
/*     */                 
/* 219 */                 this.menuElementHover = new MenuElement_Hover(nElements);
/*     */               } 
/* 221 */             } catch (IndexOutOfBoundsException e) {
/* 222 */               this.menuElementHover = null;
/*     */             } 
/*     */           }
/*     */ 
/*     */           
/*     */           public int getTextWidth() {
/* 228 */             return super.getTextWidth() + CFG.PADDING + CFG.CIV_FLAG_WIDTH;
/*     */           }
/*     */ 
/*     */           
/*     */           public void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 233 */             if (!getClickable()) {
/* 234 */               oSB.setColor(new Color(1.0F, 1.0F, 1.0F, 0.7F));
/*     */             }
/* 236 */             Game.getCiv((Game.iActiveProvince >= 0) ? Game.getProvince(Game.iActiveProvince).getCivID() : 0).getFlag().draw(oSB, getPosX() + getWidth() / 2 - getTextWidth() / 2 + iTranslateX, getPosY() + getHeight() / 2 - CFG.CIV_FLAG_HEIGHT / 2 + iTranslateY, CFG.CIV_FLAG_WIDTH, CFG.CIV_FLAG_HEIGHT);
/* 237 */             ImageManager.getImage(Images.flag_rect).draw(oSB, getPosX() + getWidth() / 2 - getTextWidth() / 2 + iTranslateX, getPosY() + getHeight() / 2 - CFG.CIV_FLAG_HEIGHT / 2 + iTranslateY);
/* 238 */             oSB.setColor(Color.WHITE);
/* 239 */             super.drawText(oSB, CFG.CIV_FLAG_WIDTH + CFG.PADDING + iTranslateX, iTranslateY, isActive);
/*     */           }
/*     */         });
/*     */     
/* 243 */     menuElements.add(new ButtonMain(null, 1, -1, CFG.PADDING * 2 + CFG.BUTTON_WIDTH * 2, CFG.GAME_HEIGHT - CFG.BUTTON_HEIGHT - CFG.PADDING, CFG.BUTTON_WIDTH * 2, true)
/*     */         {
/*     */           public void updateLanguage() {
/* 246 */             setText(Game.lang.get("SetCapital"));
/*     */           }
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 251 */             if (Game.iActiveProvince >= 0 && Game.getProvince(Game.iActiveProvince).getCivID() > 0) {
/*     */               
/* 253 */               if (Game.getCiv(Game.getProvince(Game.iActiveProvince).getCivID()).getCapitalProvinceID() >= 0 && 
/* 254 */                 Game.getProvince(Game.getCiv(Game.getProvince(Game.iActiveProvince).getCivID()).getCapitalProvinceID()).getCivID() == Game.getProvince(Game.iActiveProvince).getCivID()) {
/* 255 */                 Game.getProvince(Game.getCiv(Game.getProvince(Game.iActiveProvince).getCivID()).getCapitalProvinceID()).setIsCapital(false);
/*     */               }
/*     */ 
/*     */               
/* 259 */               Game.getCiv(Game.getProvince(Game.iActiveProvince).getCivID()).setCapitalProvinceID(Game.iActiveProvince);
/* 260 */               Game.getProvince(Game.iActiveProvince).setIsCapital(true);
/* 261 */               Game.getProvince(Game.iActiveProvince).setDrawCities(true);
/*     */             } 
/*     */           }
/*     */ 
/*     */           
/*     */           public boolean getClickable() {
/* 267 */             return (Game.iActiveProvince >= 0 && Game.getProvince(Game.iActiveProvince).getCivID() > 0);
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/*     */             try {
/* 273 */               if (Game.iActiveProvince < 0 || Game.getProvince(Game.iActiveProvince).getCivID() <= 0) {
/* 274 */                 List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 275 */                 List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */                 
/* 277 */                 nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SelectProvince")));
/* 278 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 279 */                 nData.clear();
/*     */                 
/* 281 */                 this.menuElementHover = new MenuElement_Hover(nElements);
/*     */               } else {
/*     */                 
/* 284 */                 List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 285 */                 List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */                 
/* 287 */                 nData.add(new MenuElement_HoverElement_Type_FlagTitle(Game.getProvince(Game.iActiveProvince).getCivID()));
/* 288 */                 nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SetCapital") + ": "));
/* 289 */                 nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.getProvince(Game.iActiveProvince).getProvinceName(), Colors.HOVER_GOLD));
/* 290 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 291 */                 nData.clear();
/*     */                 
/* 293 */                 this.menuElementHover = new MenuElement_Hover(nElements);
/*     */               } 
/* 295 */             } catch (IndexOutOfBoundsException e) {
/* 296 */               this.menuElementHover = null;
/*     */             } 
/*     */           }
/*     */ 
/*     */           
/*     */           public int getTextWidth() {
/* 302 */             return super.getTextWidth() + CFG.PADDING + CFG.CIV_FLAG_WIDTH;
/*     */           }
/*     */ 
/*     */           
/*     */           public void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 307 */             if (!getClickable()) {
/* 308 */               oSB.setColor(new Color(1.0F, 1.0F, 1.0F, 0.7F));
/*     */             }
/* 310 */             Game.getCiv((Game.iActiveProvince >= 0) ? Game.getProvince(Game.iActiveProvince).getCivID() : 0).getFlag().draw(oSB, getPosX() + getWidth() / 2 - getTextWidth() / 2 + iTranslateX, getPosY() + getHeight() / 2 - CFG.CIV_FLAG_HEIGHT / 2 + iTranslateY, CFG.CIV_FLAG_WIDTH, CFG.CIV_FLAG_HEIGHT);
/* 311 */             ImageManager.getImage(Images.flag_rect).draw(oSB, getPosX() + getWidth() / 2 - getTextWidth() / 2 + iTranslateX, getPosY() + getHeight() / 2 - CFG.CIV_FLAG_HEIGHT / 2 + iTranslateY);
/* 312 */             oSB.setColor(Color.WHITE);
/* 313 */             super.drawText(oSB, CFG.CIV_FLAG_WIDTH + CFG.PADDING + iTranslateX, iTranslateY, isActive);
/*     */           }
/*     */         });
/*     */     
/* 317 */     initMenu(null, 0, 0, CFG.GAME_WIDTH, CFG.GAME_HEIGHT, menuElements, true);
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 322 */     ImageManager.getImage(Images.boxBIG).draw2(oSB, iTranslateX, iTranslateY, CFG.BUTTON_WIDTH * 3 + CFG.PADDING * 3 + Images.boxTitleBORDERWIDTH, CFG.BUTTON_HEIGHT + CFG.PADDING * 2 + Images.boxTitleBORDERWIDTH, true, true);
/* 323 */     ImageManager.getImage(Images.boxBIG).draw2(oSB, CFG.GAME_WIDTH - CFG.BUTTON_WIDTH * 2 - CFG.PADDING * 2 - Images.boxTitleBORDERWIDTH + iTranslateX, iTranslateY, CFG.BUTTON_WIDTH * 2 + CFG.PADDING * 2 + Images.boxTitleBORDERWIDTH, CFG.BUTTON_HEIGHT + CFG.PADDING * 2 + Images.boxTitleBORDERWIDTH, false, true);
/*     */     
/* 325 */     ImageManager.getImage(Images.boxBIG).draw2(oSB, iTranslateX, CFG.GAME_HEIGHT - CFG.BUTTON_HEIGHT + CFG.PADDING * 2 + Images.boxTitleBORDERWIDTH + iTranslateY, CFG.BUTTON_WIDTH * 4 + CFG.PADDING * 3 + Images.boxTitleBORDERWIDTH, CFG.BUTTON_HEIGHT + CFG.PADDING * 2 + Images.boxTitleBORDERWIDTH, true, false);
/*     */ 
/*     */     
/* 328 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */   
/*     */   public static void actionUpdateData() {
/* 332 */     if (listOfAllCivs) {
/* 333 */       if (Game.iActiveProvince >= 0 && Game.getProvince(Game.iActiveProvince).getCivID() > 0 && Game.getCiv(Game.getProvince(Game.iActiveProvince).getCivID()).getCapitalProvinceID() == Game.iActiveProvince) {
/* 334 */         Game.keyboard.hideKeyboard();
/* 335 */         Game.hoverManager.resetHoverActive_Menu();
/* 336 */         Game.menuManager.rebuildScenarioCivilizationsList();
/*     */       }
/* 338 */       else if (Game.iActiveProvince >= 0) {
/* 339 */         Game.menuManager.rebuildScenarioCivilizationsList();
/*     */       } 
/*     */     } else {
/*     */       
/* 343 */       Game.hoverManager.resetHoverActive_Menu();
/* 344 */       Game.menuManager.rebuildScenarioCivilizationsList();
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusScenarioEditor\ScenarioCivilizations.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */