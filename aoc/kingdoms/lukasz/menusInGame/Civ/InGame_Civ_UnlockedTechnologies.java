/*     */ package aoc.kingdoms.lukasz.menusInGame.Civ;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.map.technology.TechnologyTree;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitle;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitleIMG_FlagCenter;
/*     */ import aoc.kingdoms.lukasz.menu_element.Empty;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonStatsRectIMG_Active_Click;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonTechnology;
/*     */ import aoc.kingdoms.lukasz.menu_element.graph.Graph_Vertical;
/*     */ import aoc.kingdoms.lukasz.menu_element.graph.Graph_Vertical_Data_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Image;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.TextIcon2;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_TitleBlue;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_TitleBlueSort;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Court.InGame_CourtOptions2;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ public class InGame_Civ_UnlockedTechnologies
/*     */   extends Menu
/*     */ {
/*     */   protected static final int ANIMATION_TIME = 60;
/*  43 */   public static long lTime = 0L;
/*  44 */   public static long lTime2 = 0L;
/*     */   
/*  46 */   public static int iSortID = 0;
/*     */   
/*     */   public InGame_Civ_UnlockedTechnologies() {
/*  49 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  51 */     int paddingLeft = Images.boxTitleBORDERWIDTH + CFG.PADDING * 2;
/*     */     
/*  53 */     int menuWidth = ImageManager.getImage(Images.insideTop500).getWidth();
/*     */     
/*  55 */     int menuX = InGame_CourtOptions2.getOtherMenuPosX_2();
/*  56 */     int menuY = ImageManager.getImage(Images.flagBG).getHeight() + Renderer.boxBGExtraY + CFG.PADDING + ImageManager.getImage(Images.title1Red).getHeight();
/*     */     
/*  58 */     int buttonYPadding = CFG.PADDING * 2;
/*  59 */     int buttonX = CFG.PADDING + Images.boxTitleBORDERWIDTH;
/*  60 */     int buttonY = buttonYPadding;
/*     */     
/*  62 */     int buttonH = CFG.isDesktop() ? CFG.BUTTON_HEIGHT3 : CFG.BUTTON_HEIGHT2;
/*     */     
/*  64 */     if (Game.iActiveProvince >= 0 && Game.getProvince(Game.iActiveProvince).getCivID() > 0) {
/*  65 */       InGame_Civ.iActiveCivID = Game.getProvince(Game.iActiveProvince).getCivID();
/*     */     }
/*  67 */     else if (InGame_Civ.iActiveCivID <= 0) {
/*  68 */       InGame_Civ.iActiveCivID = Game.player.iCivID;
/*     */     } 
/*     */     
/*  71 */     int c0W = (int)((menuWidth - Images.boxTitleBORDERWIDTH * 2 - CFG.PADDING * 4) / 3.0F);
/*     */     
/*  73 */     menuElements.add(new ButtonStatsRectIMG_Active_Click(CFG.getNumberWithSpaces("" + Game.getCiv(InGame_Civ.iActiveCivID).getResearchedTechnologies()), Game_Calendar.IMG_TECHNOLOGY, buttonX, buttonY, c0W, buttonH, ImageManager.getImage(Game_Calendar.IMG_TECHNOLOGY).getWidth(), 0)
/*     */         {
/*     */           public void actionElement() {
/*  76 */             Game.menuManager.rebuildInGame_Civ();
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/*  81 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  82 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/*  84 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("OpenTheDiplomacyView"), Colors.HOVER_GOLD));
/*  85 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.diplomacy, CFG.PADDING, 0));
/*  86 */             nElements.add(new MenuElement_HoverElement(nData));
/*  87 */             nData.clear();
/*     */             
/*  89 */             nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("UnlockedTechnologies") + ": ", CFG.FONT_REGULAR_SMALL));
/*  90 */             nData.add(new MenuElement_HoverElement_Type_Text(CFG.getNumberWithSpaces("" + Game.getCiv(InGame_Civ.iActiveCivID).getResearchedTechnologies()), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/*  91 */             nData.add(new MenuElement_HoverElement_Type_Image(Game_Calendar.IMG_TECHNOLOGY, CFG.PADDING, 0));
/*  92 */             nElements.add(new MenuElement_HoverElement(nData));
/*  93 */             nData.clear();
/*     */             
/*  95 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/*  98 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */     
/* 100 */     float fGold = (Game.getCiv(InGame_Civ.iActiveCivID)).fResearchPerMonth;
/* 101 */     menuElements.add(new ButtonStatsRectIMG_Active_Click("" + CFG.getPrecision2(fGold, (fGold < 10.0F) ? 100 : ((fGold < 100.0F) ? 10 : 1)), Game_Calendar.IMG_TECHNOLOGY, buttonX, buttonY, c0W, buttonH, ImageManager.getImage(Game_Calendar.IMG_TECHNOLOGY).getWidth(), 0)
/*     */         {
/*     */           public void actionElement() {
/* 104 */             Game.menuManager.rebuildInGame_Civ();
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 109 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 110 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 112 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("OpenTheDiplomacyView"), Colors.HOVER_GOLD));
/* 113 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.diplomacy, CFG.PADDING, 0));
/* 114 */             nElements.add(new MenuElement_HoverElement(nData));
/* 115 */             nData.clear();
/*     */             
/* 117 */             nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("ResearchPerMonth") + ": ", CFG.FONT_REGULAR_SMALL));
/* 118 */             nData.add(new MenuElement_HoverElement_Type_Text(CFG.getPrecision2((Game.getCiv(InGame_Civ.iActiveCivID)).fResearchPerMonth, 100), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 119 */             nData.add(new MenuElement_HoverElement_Type_Image(Game_Calendar.IMG_TECHNOLOGY, CFG.PADDING, 0));
/* 120 */             nElements.add(new MenuElement_HoverElement(nData));
/* 121 */             nData.clear();
/*     */             
/* 123 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 126 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */     
/* 128 */     menuElements.add(new ButtonStatsRectIMG_Active_Click("" + (Game.getCiv(InGame_Civ.iActiveCivID)).iAdvantagesSize, Images.advantages, buttonX, buttonY, c0W, buttonH, ImageManager.getImage(Game_Calendar.IMG_TECHNOLOGY).getWidth(), 0)
/*     */         {
/*     */           public void actionElement() {
/* 131 */             Game.menuManager.rebuildInGame_Civ_UnlockedAdvantages();
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 136 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 137 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 139 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.getCiv(InGame_Civ.iActiveCivID).getCivName() + ": " + Game.lang.get("CivilizationAdvantages"), Colors.HOVER_GOLD));
/* 140 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.advantages, CFG.PADDING, 0));
/* 141 */             nElements.add(new MenuElement_HoverElement(nData));
/* 142 */             nData.clear();
/*     */             
/* 144 */             this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */           }
/*     */         });
/* 147 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */ 
/*     */ 
/*     */     
/* 151 */     Graph_Vertical graphVertical = new Graph_Vertical(Graph_Vertical_Data_Type.CIVS_UNLOCKED_TECHS, Game.lang.get("Civilizations"), Game.lang.get("Civilizations"), paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.BUTTON_HEIGHT * 3, true)
/*     */       {
/*     */       
/*     */       };
/*     */ 
/*     */ 
/*     */     
/* 158 */     menuElements.add(graphVertical);
/* 159 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/* 161 */     buttonX = Images.boxTitleBORDERWIDTH;
/*     */     
/* 163 */     int statW = menuWidth - paddingLeft * 2 - CFG.PADDING - ImageManager.getImage(Images.techGray).getWidth();
/* 164 */     int statWTitle = menuWidth - Images.boxTitleBORDERWIDTH * 2 - CFG.PADDING - ImageManager.getImage(Images.techGray).getWidth();
/*     */ 
/*     */     
/* 167 */     menuElements.add(new Text_TitleBlueSort((iSortID == 0 || iSortID == 1), (iSortID == 1), Game.lang.get("ResearchCost"), -1, buttonX, buttonY, statWTitle, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_BOLD_SMALL)
/*     */         {
/*     */           public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 173 */             if (InGame_Civ_UnlockedTechnologies.iSortID == 0) {
/* 174 */               InGame_Civ_UnlockedTechnologies.iSortID = 1;
/*     */             } else {
/* 176 */               InGame_Civ_UnlockedTechnologies.iSortID = 0;
/*     */             } 
/*     */             
/* 179 */             Game.menuManager.rebuildInGame_Civ_UnlockedTechnologies();
/* 180 */             InGame_Civ_UnlockedTechnologies.lTime = 0L;
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 185 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 186 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 188 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SortBy") + ": "));
/* 189 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Name"), Colors.HOVER_GOLD));
/* 190 */             nElements.add(new MenuElement_HoverElement(nData));
/* 191 */             nData.clear();
/*     */             
/* 193 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 196 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth();
/* 197 */     menuElements.add(new Text_TitleBlue(Game.lang.get("UnlockedTechnologies"), -1, buttonX, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2 - statWTitle, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_BOLD_SMALL)
/*     */         {
/*     */           public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*     */         });
/* 201 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */ 
/*     */     
/* 204 */     List<Integer> tTechnologies = new ArrayList<>();
/*     */     
/*     */     try {
/* 207 */       for (int i = 0, iSize = TechnologyTree.iTechnologySize; i < iSize; i++) {
/* 208 */         if (Game.getCiv(InGame_Civ.iActiveCivID).getTechResearched(i)) {
/* 209 */           tTechnologies.add(Integer.valueOf(i));
/*     */         }
/*     */       } 
/* 212 */     } catch (Exception ex) {
/* 213 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */     
/* 216 */     if (!tTechnologies.isEmpty()) {
/* 217 */       while (tTechnologies.size() > 0) {
/* 218 */         int toAddID = 0;
/*     */         
/* 220 */         if (iSortID == 0) {
/* 221 */           for (int o = 1; o < tTechnologies.size(); o++) {
/* 222 */             if (((TechnologyTree.Technology)TechnologyTree.lTechnology.get(((Integer)tTechnologies.get(toAddID)).intValue())).getResearchCost() < ((TechnologyTree.Technology)TechnologyTree.lTechnology.get(((Integer)tTechnologies.get(o)).intValue())).getResearchCost()) {
/* 223 */               toAddID = o;
/*     */             }
/*     */           }
/*     */         
/* 227 */         } else if (iSortID == 1) {
/* 228 */           for (int o = 1; o < tTechnologies.size(); o++) {
/* 229 */             if (((TechnologyTree.Technology)TechnologyTree.lTechnology.get(((Integer)tTechnologies.get(toAddID)).intValue())).getResearchCost() > ((TechnologyTree.Technology)TechnologyTree.lTechnology.get(((Integer)tTechnologies.get(o)).intValue())).getResearchCost()) {
/* 230 */               toAddID = o;
/*     */             }
/*     */           } 
/*     */         } 
/*     */         
/* 235 */         buttonX = paddingLeft;
/*     */         
/* 237 */         menuElements.add(new TextIcon2("" + CFG.getPrecision2(TechnologyTree.getResearchCost(((Integer)tTechnologies.get(toAddID)).intValue(), Game.player.iCivID), 10), Game_Calendar.IMG_TECHNOLOGY, buttonX, buttonY, statW, ImageManager.getImage(Images.techGray).getHeight())
/*     */             {
/*     */               public void buildElementHover() {
/* 240 */                 List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 241 */                 List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */                 
/* 243 */                 nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("ResearchCost") + ": ", CFG.FONT_BOLD));
/* 244 */                 nData.add(new MenuElement_HoverElement_Type_TextTitle(getText(), CFG.FONT_BOLD, Colors.COLOR_TEXT_RESEARCH));
/* 245 */                 nData.add(new MenuElement_HoverElement_Type_ImageTitle(Game_Calendar.IMG_TECHNOLOGY, CFG.PADDING, 0));
/* 246 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 247 */                 nData.clear();
/*     */                 
/* 249 */                 this.menuElementHover = new MenuElement_Hover(nElements);
/*     */               }
/*     */ 
/*     */               
/*     */               public int getTextH() {
/* 254 */                 return CFG.TEXT_HEIGHT + CFG.PADDING * 4;
/*     */               }
/*     */             });
/*     */         
/* 258 */         buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */         
/* 260 */         menuElements.add(new ButtonTechnology(Images.techResearched, ((Integer)tTechnologies.get(toAddID)).intValue(), buttonX, buttonY, false, Game.player.playerData.techQueue
/*     */               
/* 262 */               .getTechIsInQueue(((Integer)tTechnologies.get(toAddID)).intValue()))
/*     */             {
/*     */               public void actionElement() {}
/*     */             });
/*     */ 
/*     */         
/* 268 */         buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */ 
/*     */         
/* 271 */         tTechnologies.remove(toAddID);
/*     */       } 
/*     */     } else {
/*     */       
/* 275 */       menuElements.add(new Text_StaticBG(Game.lang.get("None"), CFG.FONT_REGULAR, -1, paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.BUTTON_HEIGHT2));
/* 276 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     } 
/*     */ 
/*     */     
/* 280 */     int menuHeight = Math.min(buttonY, CFG.GAME_HEIGHT - menuY - CFG.PADDING * 3);
/*     */     
/* 282 */     menuElements.add(new Empty(0, 0, menuWidth, Math.max(buttonY, menuHeight)));
/*     */     
/* 284 */     initMenu((MenuTitle)new MenuTitleIMG_FlagCenter(Game.getCiv(InGame_Civ.iActiveCivID).getCivName(), Game.lang.get("UnlockedTechnologies"), false, false, Images.title500)
/*     */         {
/*     */           public int getFlagCivID() {
/* 287 */             return InGame_Civ.iActiveCivID;
/*     */           }
/*     */ 
/*     */           
/*     */           public long getTime() {
/* 292 */             return InGame_Civ_UnlockedTechnologies.lTime2;
/*     */           }
/*     */         }menuX, menuY, menuWidth, menuHeight, menuElements, false, true);
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 299 */     if (lTime + 60L >= CFG.currentTimeMillis) {
/* 300 */       iTranslateX = iTranslateX - CFG.BUTTON_WIDTH + (int)(CFG.BUTTON_WIDTH * (float)(CFG.currentTimeMillis - lTime) / 60.0F);
/*     */     }
/*     */     
/* 303 */     Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() - getTitle().getHeight() + iTranslateY, getWidth(), getHeight() + getTitle().getHeight() + CFG.PADDING);
/* 304 */     Renderer.drawMenusBox(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight() + CFG.PADDING, false, Images.insideTop500, Images.insideBot500);
/* 305 */     ImageManager.getImage(Images.civInfoOver).draw2(oSB, getPosX() + getWidth() / 2 - ImageManager.getImage(Images.civInfoOver).getWidth() / 2 + iTranslateX, getPosY() + iTranslateY, getWidth(), Math.min(getHeight(), ImageManager.getImage(Images.civInfoOver).getHeight()));
/*     */     
/* 307 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setVisible(boolean visible) {
/* 312 */     super.setVisible(visible);
/* 313 */     lTime = CFG.currentTimeMillis;
/* 314 */     lTime2 = lTime;
/*     */   }
/*     */ 
/*     */   
/*     */   public void actionCloseMenu() {
/* 319 */     super.actionCloseMenu();
/* 320 */     InGame_Civ.actionOnClose();
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusInGame\Civ\InGame_Civ_UnlockedTechnologies.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */