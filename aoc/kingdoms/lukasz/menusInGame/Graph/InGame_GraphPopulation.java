/*     */ package aoc.kingdoms.lukasz.menusInGame.Graph;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitle;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitleIMG_DoubleText;
/*     */ import aoc.kingdoms.lukasz.menu_element.Empty;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonIcon;
/*     */ import aoc.kingdoms.lukasz.menu_element.graph.Graph_Vertical;
/*     */ import aoc.kingdoms.lukasz.menu_element.graph.Graph_Vertical_Data_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Court.InGame_CourtOptions2;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Goods.InGame_Goods;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ public class InGame_GraphPopulation
/*     */   extends Menu
/*     */ {
/*     */   protected static final int ANIMATION_TIME = 60;
/*  36 */   public static long lTime = 0L;
/*     */   
/*  38 */   public static int activeModeID = 0;
/*     */   
/*     */   public InGame_GraphPopulation() {
/*  41 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  43 */     int paddingLeft = Images.boxTitleBORDERWIDTH + CFG.PADDING * 2;
/*     */     
/*  45 */     int menuWidth = ImageManager.getImage(Images.title928).getWidth();
/*     */     
/*  47 */     int menuX = InGame_CourtOptions2.getOtherMenuPosX_2();
/*  48 */     int menuY = ImageManager.getImage(Images.topStats).getHeight() + Renderer.boxBGExtraY + CFG.PADDING + ImageManager.getImage(Images.title1Red).getHeight();
/*     */     
/*  50 */     int buttonYPadding = CFG.PADDING * 2;
/*  51 */     int buttonY = buttonYPadding;
/*     */     
/*  53 */     int buttonX = Images.boxTitleBORDERWIDTH;
/*     */     
/*  55 */     int menuHeight = Math.min(CFG.GAME_HEIGHT - menuY * 2, menuWidth);
/*     */     
/*  57 */     InGame_Goods.inGoodsView = false;
/*     */     
/*  59 */     int statsH = ImageManager.getImage(Images.provinces).getHeight() + CFG.PADDING * 4;
/*  60 */     int typeW = (menuWidth - paddingLeft * 2 - CFG.PADDING * 5) / 6;
/*  61 */     int typeX = paddingLeft;
/*     */     
/*  63 */     menuElements.add(new ButtonIcon("", Images.population, typeX, buttonY, typeW, statsH)
/*     */         {
/*     */           public void actionElement() {
/*  66 */             InGame_GraphPopulation.activeModeID = 0;
/*  67 */             Game.menuManager.rebuildInGame_GraphPopulation();
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/*  72 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  73 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/*  75 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("Population"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/*  76 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.population, CFG.PADDING, 0));
/*  77 */             nElements.add(new MenuElement_HoverElement(nData));
/*  78 */             nData.clear();
/*     */             
/*  80 */             this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */           }
/*     */ 
/*     */           
/*     */           public boolean isActive() {
/*  85 */             return (InGame_GraphPopulation.activeModeID == 0);
/*     */           }
/*     */         });
/*  88 */     typeX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*  89 */     menuElements.add(new ButtonIcon("", Game_Calendar.IMG_ECONOMY, typeX, buttonY, typeW, statsH)
/*     */         {
/*     */           public void actionElement() {
/*  92 */             InGame_GraphPopulation.activeModeID = 1;
/*  93 */             Game.menuManager.rebuildInGame_GraphPopulation();
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/*  98 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  99 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 101 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("Economy"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 102 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Game_Calendar.IMG_ECONOMY, CFG.PADDING, 0));
/* 103 */             nElements.add(new MenuElement_HoverElement(nData));
/* 104 */             nData.clear();
/*     */             
/* 106 */             this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */           }
/*     */ 
/*     */           
/*     */           public boolean isActive() {
/* 111 */             return (InGame_GraphPopulation.activeModeID == 1);
/*     */           }
/*     */         });
/* 114 */     typeX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/* 115 */     menuElements.add(new ButtonIcon("", Images.buildings, typeX, buttonY, typeW, statsH)
/*     */         {
/*     */           public void actionElement() {
/* 118 */             InGame_GraphPopulation.activeModeID = 2;
/* 119 */             Game.menuManager.rebuildInGame_GraphPopulation();
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 124 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 125 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 127 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("ConstructedBuildings"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 128 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.buildings, CFG.PADDING, 0));
/* 129 */             nElements.add(new MenuElement_HoverElement(nData));
/* 130 */             nData.clear();
/*     */             
/* 132 */             this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */           }
/*     */ 
/*     */           
/*     */           public boolean isActive() {
/* 137 */             return (InGame_GraphPopulation.activeModeID == 2);
/*     */           }
/*     */         });
/* 140 */     typeX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/* 141 */     menuElements.add(new ButtonIcon("", Images.infrastructure, typeX, buttonY, typeW, statsH)
/*     */         {
/*     */           public void actionElement() {
/* 144 */             InGame_GraphPopulation.activeModeID = 3;
/* 145 */             Game.menuManager.rebuildInGame_GraphPopulation();
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 150 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 151 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 153 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("Infrastructure"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 154 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.infrastructure, CFG.PADDING, 0));
/* 155 */             nElements.add(new MenuElement_HoverElement(nData));
/* 156 */             nData.clear();
/*     */             
/* 158 */             this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */           }
/*     */ 
/*     */           
/*     */           public boolean isActive() {
/* 163 */             return (InGame_GraphPopulation.activeModeID == 3);
/*     */           }
/*     */         });
/* 166 */     typeX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/* 167 */     menuElements.add(new ButtonIcon("", Images.provinces, typeX, buttonY, typeW, statsH)
/*     */         {
/*     */           public void actionElement() {
/* 170 */             InGame_GraphPopulation.activeModeID = 4;
/* 171 */             Game.menuManager.rebuildInGame_GraphPopulation();
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 176 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 177 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 179 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("Provinces"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 180 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.provinces, CFG.PADDING, 0));
/* 181 */             nElements.add(new MenuElement_HoverElement(nData));
/* 182 */             nData.clear();
/*     */             
/* 184 */             this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */           }
/*     */ 
/*     */           
/*     */           public boolean isActive() {
/* 189 */             return (InGame_GraphPopulation.activeModeID == 4);
/*     */           }
/*     */         });
/* 192 */     typeX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/* 193 */     menuElements.add(new ButtonIcon("", Game_Calendar.IMG_TECHNOLOGY, typeX, buttonY, typeW, statsH)
/*     */         {
/*     */           public void actionElement() {
/* 196 */             InGame_GraphPopulation.activeModeID = 5;
/* 197 */             Game.menuManager.rebuildInGame_GraphPopulation();
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 202 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 203 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 205 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("UnlockedTechnologies"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 206 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Game_Calendar.IMG_TECHNOLOGY, CFG.PADDING, 0));
/* 207 */             nElements.add(new MenuElement_HoverElement(nData));
/* 208 */             nData.clear();
/*     */             
/* 210 */             this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */           }
/*     */ 
/*     */           
/*     */           public boolean isActive() {
/* 215 */             return (InGame_GraphPopulation.activeModeID == 5);
/*     */           }
/*     */         });
/*     */     
/* 219 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 224 */     if (activeModeID == 0) {
/*     */ 
/*     */       
/* 227 */       Graph_Vertical graphVertical = new Graph_Vertical(Graph_Vertical_Data_Type.CIVS_POPULATION, Game.lang.get("Civilizations"), Game.lang.get("Population"), paddingLeft, buttonY, menuWidth - paddingLeft * 2, menuHeight - buttonY - buttonYPadding, true)
/*     */         {
/*     */         
/*     */         };
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 235 */       menuElements.add(graphVertical);
/*     */     }
/* 237 */     else if (activeModeID == 1) {
/*     */ 
/*     */       
/* 240 */       Graph_Vertical graphVertical = new Graph_Vertical(Graph_Vertical_Data_Type.CIVS_ECONOMY, Game.lang.get("Civilizations"), Game.lang.get("Economy"), paddingLeft, buttonY, menuWidth - paddingLeft * 2, menuHeight - buttonY - buttonYPadding, true)
/*     */         {
/*     */         
/*     */         };
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 248 */       menuElements.add(graphVertical);
/*     */     }
/* 250 */     else if (activeModeID == 2) {
/*     */ 
/*     */       
/* 253 */       Graph_Vertical graphVertical = new Graph_Vertical(Graph_Vertical_Data_Type.CIVS_CONSTRUCTED_BUILDINGS, Game.lang.get("Civilizations"), Game.lang.get("ConstructedBuildings"), paddingLeft, buttonY, menuWidth - paddingLeft * 2, menuHeight - buttonY - buttonYPadding, true)
/*     */         {
/*     */         
/*     */         };
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 261 */       menuElements.add(graphVertical);
/*     */     }
/* 263 */     else if (activeModeID == 3) {
/*     */ 
/*     */       
/* 266 */       Graph_Vertical graphVertical = new Graph_Vertical(Graph_Vertical_Data_Type.CIVS_INFRASTRUCTURE, Game.lang.get("Civilizations"), Game.lang.get("Population"), paddingLeft, buttonY, menuWidth - paddingLeft * 2, menuHeight - buttonY - buttonYPadding, true)
/*     */         {
/*     */         
/*     */         };
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 274 */       menuElements.add(graphVertical);
/*     */     }
/* 276 */     else if (activeModeID == 4) {
/*     */ 
/*     */       
/* 279 */       Graph_Vertical graphVertical = new Graph_Vertical(Graph_Vertical_Data_Type.NUM_OF_PROVINCES_BY_CONTINENT, Game.lang.get("Civilizations"), Game.lang.get("Provinces"), paddingLeft, buttonY, menuWidth - paddingLeft * 2, menuHeight - buttonY - buttonYPadding, true)
/*     */         {
/*     */         
/*     */         };
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 287 */       menuElements.add(graphVertical);
/*     */     }
/* 289 */     else if (activeModeID == 5) {
/*     */ 
/*     */       
/* 292 */       Graph_Vertical graphVertical = new Graph_Vertical(Graph_Vertical_Data_Type.CIVS_UNLOCKED_TECHS, Game.lang.get("Civilizations"), Game.lang.get("Civilizations"), paddingLeft, buttonY, menuWidth - paddingLeft * 2, menuHeight - buttonY - buttonYPadding, true)
/*     */         {
/*     */         
/*     */         };
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 300 */       menuElements.add(graphVertical);
/*     */     }
/* 302 */     else if (activeModeID == 6) {
/*     */ 
/*     */       
/* 305 */       Graph_Vertical graphVertical = new Graph_Vertical(Graph_Vertical_Data_Type.CIVS_PRESTIGE, Game.lang.get("Civilizations"), Game.lang.get("Civilizations"), paddingLeft, buttonY, menuWidth - paddingLeft * 2, menuHeight - buttonY - buttonYPadding, true)
/*     */         {
/*     */         
/*     */         };
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 313 */       menuElements.add(graphVertical);
/*     */     }
/* 315 */     else if (activeModeID == 7) {
/*     */ 
/*     */       
/* 318 */       Graph_Vertical graphVertical = new Graph_Vertical(Graph_Vertical_Data_Type.CIVS_REGIMENTS_LIMIT, Game.lang.get("Civilizations"), Game.lang.get("Civilizations"), paddingLeft, buttonY, menuWidth - paddingLeft * 2, menuHeight - buttonY - buttonYPadding, true)
/*     */         {
/*     */         
/*     */         };
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 326 */       menuElements.add(graphVertical);
/*     */     } 
/*     */     
/* 329 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */ 
/*     */     
/* 332 */     menuElements.add(new Empty(0, 0, menuWidth, Math.max(buttonY, menuHeight)));
/*     */     
/* 334 */     initMenu((MenuTitle)new MenuTitleIMG_DoubleText(
/* 335 */           (activeModeID == 0) ? Game.lang.get("Population") : (
/* 336 */           (activeModeID == 1) ? Game.lang.get("Economy") : (
/* 337 */           (activeModeID == 2) ? Game.lang.get("ConstructedBuildings") : (
/* 338 */           (activeModeID == 3) ? Game.lang.get("Infrastructure") : (
/* 339 */           (activeModeID == 4) ? Game.lang.get("Provinces") : (
/* 340 */           (activeModeID == 5) ? Game.lang.get("UnlockedTechnologies") : (
/* 341 */           (activeModeID == 6) ? Game.lang.get("Prestige") : 
/* 342 */           Game.lang.get("RegimentsLimit"))))))), Game.lang
/*     */           
/* 344 */           .get("Year") + ": " + Game_Calendar.currentYear, false, false, Images.title928)
/*     */         {
/*     */           public long getTime() {
/* 347 */             return InGame_GraphPopulation.lTime;
/*     */           }
/*     */         }CFG.GAME_WIDTH / 2 - menuWidth / 2, menuY, menuWidth, menuHeight, menuElements, false, true);
/*     */     
/* 351 */     this.drawScrollPositionAlways = false;
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 356 */     float fA = 1.0F;
/* 357 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_BG.r, Colors.COLOR_GRADIENT_BG.g, Colors.COLOR_GRADIENT_BG.b, 0.2F * fA));
/*     */     
/* 359 */     Images.pix.draw2(oSB, iTranslateX, iTranslateY, CFG.GAME_WIDTH, CFG.GAME_HEIGHT);
/*     */ 
/*     */ 
/*     */     
/* 363 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_BG.r, Colors.COLOR_GRADIENT_BG.g, Colors.COLOR_GRADIENT_BG.b, 0.65F * fA));
/*     */     
/* 365 */     Images.gradientFull.draw(oSB, iTranslateX, iTranslateY, CFG.GAME_WIDTH, CFG.GAME_HEIGHT);
/*     */ 
/*     */ 
/*     */     
/* 369 */     oSB.setColor(Color.WHITE);
/*     */     
/* 371 */     Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() - getTitle().getHeight() + iTranslateY, getWidth(), getHeight() + getTitle().getHeight() + CFG.PADDING);
/* 372 */     Renderer.drawMenusBox(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight() + CFG.PADDING, false, Images.insideTop928, Images.insideBot928);
/*     */     
/* 374 */     oSB.setColor(Colors.COLOR_GRADIENT);
/* 375 */     Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), false, true);
/* 376 */     oSB.setColor(Color.WHITE);
/*     */     
/* 378 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setVisible(boolean visible) {
/* 383 */     super.setVisible(visible);
/* 384 */     lTime = CFG.currentTimeMillis;
/*     */   }
/*     */ 
/*     */   
/*     */   public void onHovered() {
/* 389 */     super.onHovered();
/* 390 */     Game.menuManager.setOrderOfMenu_InGameGoods();
/*     */   }
/*     */ 
/*     */   
/*     */   public void actionCloseMenu() {
/* 395 */     super.actionCloseMenu();
/* 396 */     Game.menuManager.setVisibleInGame_Goods(false);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusInGame\Graph\InGame_GraphPopulation.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */