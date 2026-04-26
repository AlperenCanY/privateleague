/*     */ package aoc.kingdoms.lukasz.menusInGame.Buildings;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.map.BuildingsManager;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitle;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitleIMG_FlagCenter;
/*     */ import aoc.kingdoms.lukasz.menu_element.Empty;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonBuilding_Special;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonGame;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG_Clear;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_Desc2_Special;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Court.InGame_Court;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Province.InGame_ProvinceBonuses;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Province.InGame_ProvinceInfo;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ public class InGame_Destroy
/*     */   extends Menu
/*     */ {
/*     */   protected static final int ANIMATION_TIME = 60;
/*  37 */   public static long lTime = 0L;
/*     */   
/*  39 */   public static int iProvinceID = 0;
/*  40 */   public static int building = 0;
/*  41 */   public static int buildingID = 0;
/*     */   
/*     */   public InGame_Destroy() {
/*  44 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  46 */     int paddingLeft = CFG.PADDING * 2 + Images.boxTitleBORDERWIDTH;
/*  47 */     int titleHeight = ImageManager.getImage(Images.title500).getHeight();
/*     */     
/*  49 */     int menuWidth = ImageManager.getImage(Images.insideTop500).getWidth();
/*     */     
/*  51 */     int menuX = CFG.PADDING * 2;
/*  52 */     int menuY = ImageManager.getImage(Images.flagBG).getHeight() + Renderer.boxBGExtraY + CFG.PADDING + ImageManager.getImage(Images.title500).getHeight();
/*     */     
/*  54 */     int buttonYPadding = CFG.PADDING * 2;
/*  55 */     int buttonY = buttonYPadding;
/*     */     
/*  57 */     int buttonX = paddingLeft;
/*     */     
/*  59 */     menuElements.add(new ButtonBuilding_Special(true, building, buildingID, paddingLeft, buttonY, menuWidth - paddingLeft * 2, true, false, "", false));
/*  60 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/*  62 */     menuElements.add(new Text_Desc2_Special(Game.lang.get(((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).NameDesc[buildingID]), paddingLeft, buttonY, menuWidth - paddingLeft * 2));
/*  63 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/*  65 */     menuElements.add(new ButtonGame(Game.lang.get("Cancel"), CFG.FONT_REGULAR, -1, paddingLeft, buttonY, (menuWidth - paddingLeft * 2 - CFG.PADDING) / 2, true)
/*     */         {
/*     */           public void actionElement() {
/*  68 */             Game.menuManager.setVisibleInGame_PopUp(false);
/*     */           }
/*     */         });
/*  71 */     menuElements.add(new ButtonGame(Game.lang.get("Confirm"), CFG.FONT_REGULAR, -1, paddingLeft + CFG.PADDING + (menuWidth - paddingLeft * 2 - CFG.PADDING) / 2, buttonY, (menuWidth - paddingLeft * 2 - CFG.PADDING) / 2, true)
/*     */         {
/*     */           public void actionElement() {
/*  74 */             InGame_Destroy.confirm();
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/*  79 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  80 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/*  82 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("Destroy") + ": ", CFG.FONT_BOLD));
/*  83 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG_Clear(((BuildingsManager.Buildings)BuildingsManager.buildings.get(InGame_Destroy.building)).Name[InGame_Destroy.buildingID], CFG.FONT_BOLD, Colors.HOVER_GOLD));
/*  84 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.build, CFG.PADDING, 0));
/*  85 */             nElements.add(new MenuElement_HoverElement(nData));
/*  86 */             nData.clear();
/*     */             
/*  88 */             nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Province") + ": ", CFG.FONT_REGULAR_SMALL));
/*  89 */             nData.add(new MenuElement_HoverElement_Type_Text(Game.getProvince(InGame_Destroy.iProvinceID).getProvinceName(), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/*  90 */             nElements.add(new MenuElement_HoverElement(nData));
/*  91 */             nData.clear();
/*     */             
/*  93 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/*  96 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/*  98 */     buttonY = 0;
/*     */     
/* 100 */     for (int i = 0, iSize = menuElements.size(); i < iSize; i++) {
/* 101 */       if (buttonY < ((MenuElement)menuElements.get(i)).getPosY() + ((MenuElement)menuElements.get(i)).getHeight() + CFG.PADDING * 2) {
/* 102 */         buttonY = ((MenuElement)menuElements.get(i)).getPosY() + ((MenuElement)menuElements.get(i)).getHeight() + CFG.PADDING * 2;
/*     */       }
/*     */     } 
/*     */     
/* 106 */     int menuHeight = Math.min(buttonY, CFG.GAME_HEIGHT - menuY - CFG.PADDING * 3);
/*     */     
/* 108 */     menuElements.add(new Empty(0, 0, menuWidth, Math.max(buttonY, menuHeight)));
/*     */     
/* 110 */     initMenu((MenuTitle)new MenuTitleIMG_FlagCenter(Game.lang.get("DestroyBuilding"), ((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).Name[buildingID], false, false, Images.title500)
/*     */         {
/*     */           public int getFlagCivID() {
/* 113 */             return Game.getProvince(InGame_Destroy.iProvinceID).getCivID();
/*     */           }
/*     */ 
/*     */           
/*     */           public long getTime() {
/* 118 */             return InGame_Destroy.lTime;
/*     */           }
/*     */         }CFG.GAME_WIDTH / 2 - menuWidth / 2, CFG.GAME_HEIGHT / 4, menuWidth, menuHeight, menuElements, false, true);
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 125 */     if (lTime + 60L >= CFG.currentTimeMillis) {
/* 126 */       iTranslateY = iTranslateY - CFG.BUTTON_HEIGHT * 2 / 5 + (int)((CFG.BUTTON_HEIGHT * 2 / 5) * (float)(CFG.currentTimeMillis - lTime) / 60.0F);
/*     */     }
/*     */     
/* 129 */     Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() - getTitle().getHeight() + iTranslateY, getWidth(), getHeight() + getTitle().getHeight() + CFG.PADDING);
/* 130 */     Renderer.drawMenusBox(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight() + CFG.PADDING, false, Images.insideTop500, Images.insideBot500);
/* 131 */     ImageManager.getImage(Images.civInfoOver).draw2(oSB, getPosX() + getWidth() / 2 - ImageManager.getImage(Images.civInfoOver).getWidth() / 2 + iTranslateX, getPosY() + iTranslateY, getWidth(), Math.min(getHeight(), ImageManager.getImage(Images.civInfoOver).getHeight()));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 137 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setVisible(boolean visible) {
/* 142 */     super.setVisible(visible);
/* 143 */     lTime = CFG.currentTimeMillis;
/*     */   }
/*     */   
/*     */   public static void confirm() {
/* 147 */     if (Game.getProvince(iProvinceID).getCivID() == Game.player.iCivID) {
/* 148 */       if (!Game.getProvince(iProvinceID).isOccupied()) {
/* 149 */         Game.getProvince(iProvinceID).destroyBuilding(building, buildingID);
/*     */         
/* 151 */         if (Game.menuManager.getVisibleInGame_ProvinceInfo() && InGame_ProvinceInfo.iProvinceID == iProvinceID) {
/* 152 */           Game.menuManager.rebuildInGame_ProvinceInfo(false);
/*     */         }
/*     */         
/* 155 */         if (Game.menuManager.getVisibleInGame_Buildings() && InGame_BuildingsGroup.iProvinceID == iProvinceID) {
/* 156 */           Game.menuManager.rebuildInGame_Buildings(false);
/*     */         }
/*     */         
/* 159 */         if (Game.menuManager.getVisibleInGame_ProvinceBonuses()) {
/* 160 */           Game.menuManager.rebuildInGame_ProvinceBonuses();
/* 161 */           Game.menuManager.setVisibleInGame_ProvinceBonuses(true, false);
/* 162 */           InGame_ProvinceBonuses.lTime = 0L;
/*     */         } 
/*     */         
/* 165 */         if (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_BUILDING) {
/* 166 */           Game.menuManager.rebuildInGame_Build();
/* 167 */           Game.menuManager.setVisibleInGame_Court(true);
/* 168 */           InGame_Court.lTime = 0L;
/*     */         } 
/*     */       } else {
/*     */         
/* 172 */         Game.menuManager.addToast_Error(Game.lang.get("OccupiedProvince"), Images.provinces);
/*     */       } 
/*     */     }
/*     */     
/* 176 */     Game.menuManager.setVisibleInGame_PopUp(false);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusInGame\Buildings\InGame_Destroy.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */