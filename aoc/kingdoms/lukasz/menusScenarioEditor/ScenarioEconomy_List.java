/*     */ package aoc.kingdoms.lukasz.menusScenarioEditor;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Keyboard;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.map.map.MapScenarios;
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
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_Title_Diplomacy;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ScenarioEconomy_List
/*     */   extends Menu
/*     */ {
/*     */   public String sDefault;
/*  36 */   public static ListMode listMode = ListMode.ECONOMY;
/*     */   
/*     */   public enum ListMode {
/*  39 */     ECONOMY,
/*  40 */     TAX_EFFICIENCY,
/*  41 */     MANPOWER,
/*  42 */     GOLD,
/*  43 */     LEGACY,
/*  44 */     NUKES,
/*  45 */     AI_AGGRESSIVENESS;
/*     */   }
/*     */   
/*  48 */   public static int modeID = 0;
/*     */   
/*     */   public ScenarioEconomy_List() {
/*  51 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  53 */     int paddingLeft = CFG.PADDING * 2;
/*  54 */     int titleHeight = CFG.BUTTON_HEIGHT;
/*     */     
/*  56 */     int menuX = CFG.PADDING * 4;
/*  57 */     int menuY = CFG.BUTTON_HEIGHT + CFG.PADDING * 4 + Images.boxTitleBORDERWIDTH;
/*     */     
/*  59 */     int buttonYPadding = CFG.PADDING * 2;
/*  60 */     int buttonY = 0;
/*     */     
/*  62 */     int menuWidth = ImageManager.getImage(Images.insideTop500).getWidth();
/*     */     
/*  64 */     int textPosX = CFG.PADDING * 4;
/*     */ 
/*     */     
/*  67 */     menuElements.add(new Text_Title_Diplomacy(Game.lang.get("Name"), Images.boxTitleBORDERWIDTH, buttonY, (menuWidth - Images.boxTitleBORDERWIDTH * 2) / 2, CFG.BUTTON_HEIGHT4, (modeID == 0))
/*     */         {
/*     */           public void actionElement() {
/*  70 */             if (ScenarioEconomy_List.modeID == 0) {
/*  71 */               ScenarioEconomy_List.modeID = 1;
/*     */             } else {
/*     */               
/*  74 */               ScenarioEconomy_List.modeID = 0;
/*     */             } 
/*     */             
/*  77 */             Game.menuManager.setViewIDWithoutAnimation(View.SCENARIO_ECONOMY);
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/*  82 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  83 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/*  85 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(getText(), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/*  86 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.council, CFG.PADDING, 0));
/*  87 */             nElements.add(new MenuElement_HoverElement(nData));
/*  88 */             nData.clear();
/*     */             
/*  90 */             this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */           }
/*     */ 
/*     */           
/*     */           public int getSFX() {
/*  95 */             return Game.soundsManager.getTab();
/*     */           }
/*     */         });
/*  98 */     menuElements.add(new Text_Title_Diplomacy((listMode == ListMode.MANPOWER) ? Game.lang.get("MaximumManpower") : Game.lang.get("Income"), Images.boxTitleBORDERWIDTH + (menuWidth - Images.boxTitleBORDERWIDTH * 2) / 2, buttonY, (menuWidth - Images.boxTitleBORDERWIDTH * 2) / 2, CFG.BUTTON_HEIGHT4, (modeID == 1))
/*     */         {
/*     */           public void actionElement() {
/* 101 */             if (ScenarioEconomy_List.modeID == 0) {
/* 102 */               ScenarioEconomy_List.modeID = 1;
/*     */             } else {
/*     */               
/* 105 */               ScenarioEconomy_List.modeID = 0;
/*     */             } 
/*     */             
/* 108 */             Game.menuManager.setViewIDWithoutAnimation(View.SCENARIO_ECONOMY);
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 113 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 114 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 116 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(getText(), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 117 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.outliner, CFG.PADDING, 0));
/* 118 */             nElements.add(new MenuElement_HoverElement(nData));
/* 119 */             nData.clear();
/*     */             
/* 121 */             this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */           }
/*     */ 
/*     */           
/*     */           public int getSFX() {
/* 126 */             return Game.soundsManager.getTab();
/*     */           }
/*     */         });
/*     */     
/* 130 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */ 
/*     */     
/* 133 */     ScenarioPopulation_List.iCivID = -1;
/* 134 */     this.sDefault = Game.lang.get("Default");
/*     */     
/* 136 */     List<Integer> tCivs = new ArrayList<>();
/*     */     
/* 138 */     for (int i = 0; i < Game.getCivsSize(); i++) {
/* 139 */       tCivs.add(Integer.valueOf(i));
/*     */     }
/*     */     
/* 142 */     while (tCivs.size() > 0) {
/* 143 */       int toAddID = 0;
/*     */       
/* 145 */       if (modeID == 0) {
/* 146 */         for (int j = 1, iSize = tCivs.size(); j < iSize; j++) {
/* 147 */           for (int k = 0; k < Math.min(Game.getCiv(((Integer)tCivs.get(toAddID)).intValue()).getCivName().length(), Game.getCiv(((Integer)tCivs.get(j)).intValue()).getCivName().length()); k++) {
/* 148 */             if (Game.getCiv(((Integer)tCivs.get(toAddID)).intValue()).getCivName().charAt(k) > Game.getCiv(((Integer)tCivs.get(j)).intValue()).getCivName().charAt(k)) {
/* 149 */               toAddID = j;
/*     */               break;
/*     */             } 
/* 152 */             if (Game.getCiv(((Integer)tCivs.get(toAddID)).intValue()).getCivName().charAt(k) < Game.getCiv(((Integer)tCivs.get(j)).intValue()).getCivName().charAt(k)) {
/*     */               break;
/*     */             }
/*     */           }
/*     */         
/*     */         }
/*     */       
/* 159 */       } else if (listMode == ListMode.MANPOWER) {
/* 160 */         for (int j = 1, iSize = tCivs.size(); j < iSize; j++) {
/* 161 */           if ((Game.getCiv(((Integer)tCivs.get(toAddID)).intValue())).fManpowerMax < (Game.getCiv(((Integer)tCivs.get(j)).intValue())).fManpowerMax) {
/* 162 */             toAddID = j;
/*     */           }
/*     */         } 
/*     */       } else {
/*     */         
/* 167 */         for (int j = 1, iSize = tCivs.size(); j < iSize; j++) {
/* 168 */           if ((Game.getCiv(((Integer)tCivs.get(toAddID)).intValue())).fTotalIncomePerMonth < (Game.getCiv(((Integer)tCivs.get(j)).intValue())).fTotalIncomePerMonth) {
/* 169 */             toAddID = j;
/*     */           }
/*     */         } 
/*     */       } 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 177 */       menuElements.add(new ButtonMain(Game.getCiv(((Integer)tCivs.get(toAddID)).intValue()).getCivName(), 1, CFG.PADDING * 2 + CFG.CIV_FLAG_WIDTH, paddingLeft, buttonY, menuWidth - paddingLeft * 2 - CFG.BUTTON_WIDTH, true)
/*     */           {
/*     */             public void actionElement() {
/* 180 */               if (ScenarioEconomy_List.listMode == ScenarioEconomy_List.ListMode.ECONOMY) {
/* 181 */                 ScenarioPopulation_List.iCivID = getCurrent();
/* 182 */                 ScenarioPopulation_List.sPopulation = "" + (Game.getCiv(getCurrent())).scenarioEditorData.Economy;
/*     */                 
/* 184 */                 Game.keyboard.showKeyboard(Keyboard.KeyboardActionType.SCENARIO_CIV_ECONOMY, ScenarioPopulation_List.sPopulation);
/*     */               }
/* 186 */               else if (ScenarioEconomy_List.listMode == ScenarioEconomy_List.ListMode.TAX_EFFICIENCY) {
/* 187 */                 ScenarioPopulation_List.iCivID = getCurrent();
/* 188 */                 ScenarioPopulation_List.sPopulation = "" + (Game.getCiv(getCurrent())).scenarioEditorData.TaxEff;
/*     */                 
/* 190 */                 Game.keyboard.showKeyboard(Keyboard.KeyboardActionType.SCENARIO_CIV_TAX_EFFICIENCY, ScenarioPopulation_List.sPopulation);
/*     */               }
/* 192 */               else if (ScenarioEconomy_List.listMode == ScenarioEconomy_List.ListMode.MANPOWER) {
/* 193 */                 ScenarioPopulation_List.iCivID = getCurrent();
/* 194 */                 ScenarioPopulation_List.sPopulation = "" + (Game.getCiv(getCurrent())).scenarioEditorData.Manpower;
/*     */                 
/* 196 */                 Game.keyboard.showKeyboard(Keyboard.KeyboardActionType.SCENARIO_CIV_MANPOWER, ScenarioPopulation_List.sPopulation);
/*     */               }
/* 198 */               else if (ScenarioEconomy_List.listMode == ScenarioEconomy_List.ListMode.GOLD) {
/* 199 */                 ScenarioPopulation_List.iCivID = getCurrent();
/* 200 */                 ScenarioPopulation_List.sPopulation = "" + (Game.getCiv(getCurrent())).scenarioEditorData.Gold;
/*     */                 
/* 202 */                 Game.keyboard.showKeyboard(Keyboard.KeyboardActionType.SCENARIO_CIV_GOLD, ScenarioPopulation_List.sPopulation);
/*     */               }
/* 204 */               else if (ScenarioEconomy_List.listMode == ScenarioEconomy_List.ListMode.LEGACY) {
/* 205 */                 ScenarioPopulation_List.iCivID = getCurrent();
/* 206 */                 ScenarioPopulation_List.sPopulation = "" + (Game.getCiv(getCurrent())).scenarioEditorData.Legacy;
/*     */                 
/* 208 */                 Game.keyboard.showKeyboard(Keyboard.KeyboardActionType.SCENARIO_CIV_LEGACY, ScenarioPopulation_List.sPopulation);
/*     */               }
/* 210 */               else if (ScenarioEconomy_List.listMode == ScenarioEconomy_List.ListMode.AI_AGGRESSIVENESS) {
/* 211 */                 ScenarioPopulation_List.iCivID = getCurrent();
/* 212 */                 ScenarioPopulation_List.sPopulation = "" + (Game.getCiv(getCurrent())).scenarioEditorData.v;
/*     */                 
/* 214 */                 Game.keyboard.showKeyboard(Keyboard.KeyboardActionType.SCENARIO_CIV_AI_AGGRESSIVENESS, ScenarioPopulation_List.sPopulation);
/*     */               }
/* 216 */               else if (ScenarioEconomy_List.listMode == ScenarioEconomy_List.ListMode.NUKES) {
/* 217 */                 ScenarioPopulation_List.iCivID = getCurrent();
/* 218 */                 ScenarioPopulation_List.sPopulation = "" + (Game.getCiv(getCurrent())).scenarioEditorData.Nukes;
/*     */                 
/* 220 */                 Game.keyboard.showKeyboard(Keyboard.KeyboardActionType.SCENARIO_CIV_NUKES, ScenarioPopulation_List.sPopulation);
/*     */               } 
/*     */             }
/*     */ 
/*     */             
/*     */             public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {
/* 226 */               super.draw(oSB, iTranslateX, iTranslateY, isActive, scrollableY);
/*     */               
/* 228 */               Game.getCiv(getCurrent()).getFlag().draw(oSB, getPosX() + CFG.PADDING + iTranslateX, getPosY() + getHeight() / 2 - CFG.CIV_FLAG_HEIGHT / 2 + iTranslateY, CFG.CIV_FLAG_WIDTH, CFG.CIV_FLAG_HEIGHT);
/* 229 */               ImageManager.getImage(Images.flag_rect).draw(oSB, getPosX() + getTextPos() / 2 - CFG.CIV_FLAG_WIDTH / 2 + iTranslateX, getPosY() + getHeight() / 2 - CFG.CIV_FLAG_HEIGHT / 2 + iTranslateY);
/*     */             }
/*     */ 
/*     */             
/*     */             public String getTextToDraw() {
/* 234 */               if (ScenarioEconomy_List.listMode == ScenarioEconomy_List.ListMode.ECONOMY) {
/* 235 */                 return super.getTextToDraw() + ": " + (((Game.getCiv(getCurrent())).scenarioEditorData.Economy == 0) ? ScenarioEconomy_List.this.sDefault : (String)Integer.valueOf((Game.getCiv(getCurrent())).scenarioEditorData.Economy));
/*     */               }
/* 237 */               if (ScenarioEconomy_List.listMode == ScenarioEconomy_List.ListMode.TAX_EFFICIENCY) {
/* 238 */                 return super.getTextToDraw() + ": " + (((Game.getCiv(getCurrent())).scenarioEditorData.TaxEff == 0) ? ScenarioEconomy_List.this.sDefault : (String)Integer.valueOf((Game.getCiv(getCurrent())).scenarioEditorData.TaxEff));
/*     */               }
/* 240 */               if (ScenarioEconomy_List.listMode == ScenarioEconomy_List.ListMode.MANPOWER) {
/* 241 */                 return super.getTextToDraw() + ": " + (((Game.getCiv(getCurrent())).scenarioEditorData.Manpower == 0) ? ScenarioEconomy_List.this.sDefault : (String)Integer.valueOf((Game.getCiv(getCurrent())).scenarioEditorData.Manpower));
/*     */               }
/* 243 */               if (ScenarioEconomy_List.listMode == ScenarioEconomy_List.ListMode.AI_AGGRESSIVENESS) {
/* 244 */                 return super.getTextToDraw() + ": " + (((Game.getCiv(getCurrent())).scenarioEditorData.v == 0) ? ScenarioEconomy_List.this.sDefault : (String)Integer.valueOf((Game.getCiv(getCurrent())).scenarioEditorData.v));
/*     */               }
/* 246 */               if (ScenarioEconomy_List.listMode == ScenarioEconomy_List.ListMode.GOLD) {
/* 247 */                 return super.getTextToDraw() + ": " + (((Game.getCiv(getCurrent())).scenarioEditorData.Gold == MapScenarios.DEFAULT_VALUE) ? ScenarioEconomy_List.this.sDefault : (String)Integer.valueOf((Game.getCiv(getCurrent())).scenarioEditorData.Gold));
/*     */               }
/* 249 */               if (ScenarioEconomy_List.listMode == ScenarioEconomy_List.ListMode.LEGACY) {
/* 250 */                 return super.getTextToDraw() + ": " + (((Game.getCiv(getCurrent())).scenarioEditorData.Legacy == MapScenarios.DEFAULT_VALUE) ? ScenarioEconomy_List.this.sDefault : (String)Integer.valueOf((Game.getCiv(getCurrent())).scenarioEditorData.Legacy));
/*     */               }
/* 252 */               if (ScenarioEconomy_List.listMode == ScenarioEconomy_List.ListMode.NUKES) {
/* 253 */                 return super.getTextToDraw() + ": " + (((Game.getCiv(getCurrent())).scenarioEditorData.Nukes == 0) ? ScenarioEconomy_List.this.sDefault : (String)Integer.valueOf((Game.getCiv(getCurrent())).scenarioEditorData.Nukes));
/*     */               }
/*     */               
/* 256 */               return super.getTextToDraw() + ": " + (((Game.getCiv(getCurrent())).scenarioEditorData.Economy == 0) ? ScenarioEconomy_List.this.sDefault : (String)Integer.valueOf((Game.getCiv(getCurrent())).scenarioEditorData.Economy));
/*     */             }
/*     */ 
/*     */             
/*     */             public boolean getIsHovered() {
/* 261 */               return (super.getIsHovered() || ScenarioPopulation_List.iCivID == getCurrent());
/*     */             }
/*     */           });
/* 264 */       ((MenuElement)menuElements.get(menuElements.size() - 1)).setCurrent(((Integer)tCivs.get(toAddID)).intValue());
/*     */       
/* 266 */       menuElements.add(new ButtonMain("" + ((listMode == ListMode.MANPOWER) ? CFG.getShortNumber((int)(Game.getCiv(((Integer)tCivs.get(toAddID)).intValue())).fManpowerMax) : CFG.getPrecision2((Game.getCiv(((Integer)tCivs.get(toAddID)).intValue())).fTotalIncomePerMonth, 10)), 1, -1, paddingLeft + menuWidth - paddingLeft * 2 - CFG.BUTTON_WIDTH, buttonY, CFG.BUTTON_WIDTH, true)
/*     */           {
/*     */             public void buildElementHover()
/*     */             {
/* 270 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 271 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */               
/* 273 */               if (ScenarioEconomy_List.listMode == ScenarioEconomy_List.ListMode.MANPOWER) {
/* 274 */                 nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("MaximumManpower") + ": ", CFG.FONT_BOLD));
/*     */               } else {
/*     */                 
/* 277 */                 nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("MonthlyIncome") + ": ", CFG.FONT_BOLD));
/*     */               } 
/*     */               
/* 280 */               nData.add(new MenuElement_HoverElement_Type_Text(getText(), CFG.FONT_BOLD));
/* 281 */               nElements.add(new MenuElement_HoverElement(nData));
/* 282 */               nData.clear();
/*     */               
/* 284 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*     */             }
/*     */           });
/*     */       
/* 288 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */       
/* 290 */       tCivs.remove(toAddID);
/*     */     } 
/*     */     
/* 293 */     initMenu(new MenuTitle("", 1.0F, titleHeight, true, true), menuX, titleHeight + menuY, menuWidth, Math.min(buttonY, CFG.GAME_HEIGHT - titleHeight - menuY * 2), menuElements, true);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void drawEditorMenuBG(SpriteBatch oSB, int iX, int iY, int iWidth, int iHeight, int iTranslateX, int iTranslateY) {
/* 299 */     Renderer.drawBoxCorner(oSB, iX + iTranslateX, iY - getTitle().getHeight() + iTranslateY, iWidth, iHeight + getTitle().getHeight() + CFG.PADDING);
/* 300 */     Renderer.drawBox_EDGE_TOP_LR(oSB, Images.mainBox, iX + iTranslateX, iY + iTranslateY, iWidth, iHeight + CFG.PADDING, true);
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 305 */     drawEditorMenuBG(oSB, getPosX(), getPosY(), getWidth(), getHeight(), iTranslateX, iTranslateY);
/* 306 */     beginClip(oSB, iTranslateX, iTranslateY, menuIsActive);
/* 307 */     drawMenu(oSB, iTranslateX, iTranslateY, menuIsActive);
/*     */     
/* 309 */     endClip(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void updateLanguage() {
/* 316 */     super.updateLanguage();
/*     */     
/* 318 */     if (listMode == ListMode.GOLD || listMode == ListMode.LEGACY) {
/* 319 */       getTitle().setText(Game.lang.get("Default") + ": " + MapScenarios.DEFAULT_VALUE);
/*     */     } else {
/*     */       
/* 322 */       getTitle().setText(Game.lang.get("Default") + ": 0");
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusScenarioEditor\ScenarioEconomy_List.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */