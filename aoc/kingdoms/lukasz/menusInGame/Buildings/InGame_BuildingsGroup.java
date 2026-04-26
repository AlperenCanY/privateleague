/*     */ package aoc.kingdoms.lukasz.menusInGame.Buildings;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitle;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitleIMG_DoubleText;
/*     */ import aoc.kingdoms.lukasz.menu_element.Empty;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_FlagTitle;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_TitleBlue;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Court.InGame_CourtOptions2;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Province.InGame_ProvinceInfo;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ public class InGame_BuildingsGroup
/*     */   extends Menu
/*     */ {
/*  31 */   public static int menuX = 0;
/*  32 */   public static int menuY = 0;
/*  33 */   public static int menuHeight = 0;
/*  34 */   public static int mTranslateX = 0;
/*     */   
/*     */   protected static final int ANIMATION_TIME = 60;
/*  37 */   public static long lTime = 0L;
/*     */   
/*  39 */   public static int iProvinceID = 0;
/*     */   public static boolean isCapital = false;
/*     */   public int imgTitle;
/*     */   public int imgTop;
/*     */   public int imgBot;
/*     */   
/*     */   public InGame_BuildingsGroup() {
/*     */     int buttonWidth;
/*  47 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  49 */     int paddingLeft = CFG.PADDING * 2 + Images.boxTitleBORDERWIDTH;
/*  50 */     int titleHeight = ImageManager.getImage(Images.title2).getHeight();
/*     */ 
/*     */ 
/*     */     
/*  54 */     if ((Game.getProvince(iProvinceID)).isCapital && Game.getCiv(Game.getProvince(iProvinceID).getCivID()).getCapitalProvinceID() == iProvinceID) {
/*  55 */       this.imgTitle = Images.title928;
/*  56 */       this.imgTop = Images.insideTop928;
/*  57 */       this.imgBot = Images.insideBot928;
/*  58 */       isCapital = true;
/*     */       
/*  60 */       buttonWidth = (ImageManager.getImage(this.imgTitle).getWidth() - Images.boxTitleBORDERWIDTH * 2) / 4;
/*     */     } else {
/*  62 */       this.imgTitle = Images.title698;
/*  63 */       this.imgTop = Images.insideTop698;
/*  64 */       this.imgBot = Images.insideBot698;
/*  65 */       isCapital = false;
/*     */       
/*  67 */       buttonWidth = (ImageManager.getImage(this.imgTitle).getWidth() - Images.boxTitleBORDERWIDTH * 2) / 3;
/*     */     } 
/*     */     
/*  70 */     int menuWidth = ImageManager.getImage(this.imgTitle).getWidth();
/*     */     
/*  72 */     int tMenuX = InGame_CourtOptions2.getOtherMenuPosX_2();
/*     */     
/*  74 */     menuX = tMenuX + Images.boxTitleBORDERWIDTH;
/*  75 */     int tMenuY = ImageManager.getImage(Images.flagBG).getHeight() + Renderer.boxBGExtraY + CFG.PADDING + ImageManager.getImage(Images.title1Red).getHeight();
/*  76 */     menuY = tMenuY + getInnerTitleHeight();
/*     */     
/*  78 */     int buttonY = 0;
/*     */ 
/*     */ 
/*     */     
/*  82 */     menuElements.add(new Text_TitleBlue(Game.lang.get("Administration"), -1, Images.boxTitleBORDERWIDTH, 0, buttonWidth, getInnerTitleHeight())
/*     */         {
/*     */           protected Color getColor(boolean isActive) {
/*  85 */             return Colors.getColorTopStats3(isActive, getIsHovered());
/*     */           }
/*     */ 
/*     */           
/*     */           public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*     */         });
/*  91 */     menuElements.add(new Text_TitleBlue(Game.lang.get("Military"), -1, Images.boxTitleBORDERWIDTH + buttonWidth, 0, buttonWidth, getInnerTitleHeight())
/*     */         {
/*     */           protected Color getColor(boolean isActive) {
/*  94 */             return Colors.getColorTopStats3(isActive, getIsHovered());
/*     */           }
/*     */ 
/*     */           
/*     */           public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*     */         });
/* 100 */     menuElements.add(new Text_TitleBlue(Game.lang.get("Economy"), -1, Images.boxTitleBORDERWIDTH + buttonWidth * 2, 0, buttonWidth, getInnerTitleHeight())
/*     */         {
/*     */           protected Color getColor(boolean isActive) {
/* 103 */             return Colors.getColorTopStats3(isActive, getIsHovered());
/*     */           }
/*     */ 
/*     */ 
/*     */           
/*     */           public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*     */         });
/* 110 */     if (isCapital) {
/* 111 */       menuElements.add(new Text_TitleBlue(Game.lang.get("Capital"), -1, Images.boxTitleBORDERWIDTH + buttonWidth * 3, 0, buttonWidth, getInnerTitleHeight())
/*     */           {
/*     */             protected Color getColor(boolean isActive) {
/* 114 */               return Colors.getColorTopStats3(isActive, getIsHovered());
/*     */             }
/*     */ 
/*     */             
/*     */             public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*     */ 
/*     */             
/*     */             public void buildElementHover() {
/* 122 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 123 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */               
/* 125 */               nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("UniqueCapitalBuildings"), Colors.HOVER_GOLD));
/* 126 */               nData.add(new MenuElement_HoverElement_Type_FlagTitle(Game.player.iCivID, CFG.PADDING, 0));
/* 127 */               nElements.add(new MenuElement_HoverElement(nData));
/* 128 */               nData.clear();
/*     */ 
/*     */               
/* 131 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*     */             }
/*     */           });
/*     */     }
/*     */     
/* 136 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING * 2;
/*     */ 
/*     */     
/* 139 */     buttonY += (ImageManager.getImage(Images.buildingsFrame).getHeight() + CFG.PADDING * 4) * 6;
/*     */     
/* 141 */     int tMenuHeight = Math.min(buttonY, CFG.GAME_HEIGHT - tMenuY - CFG.GAME_HEIGHT - InGame_ProvinceInfo.menuPosY - CFG.PADDING * 3);
/*     */     
/* 143 */     if (!CFG.isDesktop()) {
/* 144 */       tMenuHeight = Math.min(buttonY, CFG.GAME_HEIGHT - tMenuY - CFG.PADDING * 2);
/*     */     }
/*     */     
/* 147 */     menuHeight = tMenuHeight - getInnerTitleHeight();
/*     */     
/* 149 */     menuElements.add(new Empty(0, 0, menuWidth, Math.min(tMenuY - 1, Math.max(buttonY, tMenuHeight))));
/*     */     
/* 151 */     initMenu((MenuTitle)new MenuTitleIMG_DoubleText(Game.lang.get("ConstructNewBuilding"), Game.getProvince(iProvinceID).getProvinceName(), false, false, this.imgTitle)
/*     */         {
/*     */           public long getTime() {
/* 154 */             return InGame_BuildingsGroup.lTime;
/*     */           }
/*     */ 
/*     */           
/*     */           public void onHovered() {
/* 159 */             Game.menuManager.setOrderOfMenu_InGameBuildings();
/*     */           }
/*     */ 
/*     */           
/*     */           public void action() {
/* 164 */             Game.menuManager.setOrderOfMenu_InGameBuildings();
/*     */           }
/*     */         }tMenuX, tMenuY, menuWidth, tMenuHeight, menuElements, false, true);
/*     */   }
/*     */   
/*     */   public int getInnerTitleHeight() {
/* 170 */     return CFG.TEXT_HEIGHT + CFG.PADDING * 6;
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 175 */     if (lTime + 60L >= CFG.currentTimeMillis) {
/* 176 */       iTranslateX = iTranslateX - CFG.BUTTON_WIDTH + (int)(CFG.BUTTON_WIDTH * (float)(CFG.currentTimeMillis - lTime) / 60.0F);
/*     */     }
/* 178 */     mTranslateX = iTranslateX;
/*     */     
/* 180 */     Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() - getTitle().getHeight() + iTranslateY, getWidth(), getHeight() + getTitle().getHeight() + CFG.PADDING);
/* 181 */     Renderer.drawMenusBox(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight() + CFG.PADDING, false, this.imgTop, this.imgBot);
/*     */ 
/*     */     
/* 184 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setVisible(boolean visible) {
/* 189 */     super.setVisible(visible);
/* 190 */     lTime = CFG.currentTimeMillis;
/*     */   }
/*     */ 
/*     */   
/*     */   public void onHovered() {
/* 195 */     super.onHovered();
/* 196 */     Game.menuManager.setOrderOfMenu_InGameBuildings();
/*     */   }
/*     */ 
/*     */   
/*     */   public void actionCloseMenu() {
/* 201 */     super.actionCloseMenu();
/* 202 */     Game.menuManager.setVisibleInGame_Buildings(false, false);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusInGame\Buildings\InGame_BuildingsGroup.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */