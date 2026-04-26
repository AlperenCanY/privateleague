/*     */ package aoc.kingdoms.lukasz.menusInGame.Province;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonGame;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonStatsRectIMG_Active_Click;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_Desc;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ public class InGame_ProvinceArmy_Invasion
/*     */   extends Menu
/*     */ {
/*     */   public InGame_ProvinceArmy_Invasion() {
/*  26 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  28 */     int buttonX = CFG.PADDING;
/*  29 */     int buttonY = CFG.PADDING;
/*     */     
/*  31 */     int generalPadding = CFG.PADDING * 3;
/*  32 */     int defaultXArmyPos = ImageManager.getImage(Images.generalFrame).getWidth() + generalPadding * 2;
/*     */     
/*  34 */     if (Game.invasionArmyMode) {
/*     */       try {
/*  36 */         int innerH = CFG.GAME_HEIGHT - InGame_ProvinceArmyUnits.mPosY - CFG.PADDING * 2;
/*  37 */         int innerW = InGame_ProvinceArmyUnits.mWidth - CFG.PADDING * 4;
/*     */         
/*  39 */         menuElements.add(new Text_Desc(Game.lang.get("OnlyProvincesBelongingToCivilizationsYouAreAtWarWithCanBeConquered"), buttonX, buttonY, innerW));
/*  40 */         buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*  41 */         innerH -= ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */         
/*  43 */         int buttonW = (innerW - CFG.PADDING) / 2;
/*  44 */         int buttonH = (innerH - CFG.PADDING) / 2;
/*  45 */         int buttonH2 = (innerH - CFG.PADDING * 2) / 3;
/*     */         
/*  47 */         menuElements.add(new ButtonStatsRectIMG_Active_Click(Game.lang.get("Brush"), Images.x, buttonX, buttonY, buttonW, buttonH2, ImageManager.getImage(Images.gold).getWidth(), 0, true)
/*     */             {
/*     */               public void actionElement() {
/*  50 */                 CFG.brushTool = !CFG.brushTool;
/*     */               }
/*     */ 
/*     */               
/*     */               public int getImageID() {
/*  55 */                 return CFG.brushTool ? Images.v : Images.x;
/*     */               }
/*     */             });
/*  58 */         menuElements.add(new ButtonStatsRectIMG_Active_Click(Game.lang.get("Undo"), Images.x, buttonX, buttonY + buttonH2 + CFG.PADDING, buttonW, buttonH2, ImageManager.getImage(Images.gold).getWidth(), 0, true)
/*     */             {
/*     */               public void actionElement() {
/*  61 */                 Game.invasionArmy_UndoProvince();
/*     */               }
/*     */             });
/*  64 */         menuElements.add(new ButtonStatsRectIMG_Active_Click(Game.lang.get("Clear"), Images.x, buttonX, buttonY + buttonH2 * 2 + CFG.PADDING * 2, buttonW, buttonH2, ImageManager.getImage(Images.gold).getWidth(), 0, true)
/*     */             {
/*     */               public void actionElement() {
/*  67 */                 Game.invasionArmy_Clear();
/*     */               }
/*     */             });
/*     */         
/*  71 */         menuElements.add(new ButtonGame(Game.lang.get("Confirm"), CFG.FONT_REGULAR, -1, buttonX + CFG.PADDING + buttonW, buttonY, buttonW, buttonH, true)
/*     */             {
/*     */               public void actionElement() {
/*  74 */                 InGame_ProvinceArmy_Invasion.confirm();
/*     */               }
/*     */ 
/*     */               
/*     */               public boolean getClickable() {
/*  79 */                 return (Game.invasionArmyProvincesSize > 0);
/*     */               }
/*     */ 
/*     */               
/*     */               public void buildElementHover() {
/*  84 */                 List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  85 */                 List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */                 
/*  87 */                 nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("LaunchInvasionOfProvinces"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/*  88 */                 nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.invasion, CFG.PADDING, 0));
/*  89 */                 nElements.add(new MenuElement_HoverElement(nData));
/*  90 */                 nData.clear();
/*     */                 
/*  92 */                 this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */               }
/*     */             });
/*  95 */         menuElements.add(new ButtonStatsRectIMG_Active_Click(Game.lang.get("Cancel"), Images.x, buttonX + CFG.PADDING + buttonW, buttonY + CFG.PADDING + buttonH, buttonW, buttonH, ImageManager.getImage(Images.gold).getWidth(), 0, true)
/*     */             {
/*     */               public void actionElement() {
/*  98 */                 Game.setInvasionArmyMode(false);
/*     */               }
/*     */             });
/*     */       }
/* 102 */       catch (Exception ex) {
/* 103 */         CFG.exceptionStack(ex);
/*     */       } 
/*     */     }
/*     */     
/* 107 */     buttonY = 0;
/*     */     
/* 109 */     for (int i = 0, iSize = menuElements.size(); i < iSize; i++) {
/* 110 */       if (buttonY < ((MenuElement)menuElements.get(i)).getPosY() + ((MenuElement)menuElements.get(i)).getHeight() + CFG.PADDING) {
/* 111 */         buttonY = ((MenuElement)menuElements.get(i)).getPosY() + ((MenuElement)menuElements.get(i)).getHeight() + CFG.PADDING;
/*     */       }
/*     */     } 
/*     */     
/* 115 */     int menuHeight = Math.max(CFG.PADDING, buttonY);
/*     */     
/* 117 */     initMenu(null, InGame_ProvinceArmyUnits.mPosX, InGame_ProvinceArmyUnits.mPosY, InGame_ProvinceArmyUnits.mWidth, menuHeight, menuElements, false);
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 122 */     this.drawScrollPositionAlways = false;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void onHovered() {
/* 128 */     super.onHovered();
/*     */     
/* 130 */     Game.menuManager.setOrderOfMenu_InGameProvinceArmy();
/*     */   }
/*     */ 
/*     */   
/*     */   public int getMenuPosY() {
/* 135 */     return super.getMenuPosY() + InGame_ProvinceArmy.nTranslateY;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getPosY() {
/* 140 */     return super.getPosY() + InGame_ProvinceArmy.nTranslateY + InGame_ProvinceArmy.chooseProvinceExtraY;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getPosX() {
/* 145 */     return super.getPosX() + InGame_ProvinceArmy.nTranslateX;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getMenuPosX() {
/* 150 */     return super.getMenuPosX() + InGame_ProvinceArmy.nTranslateX;
/*     */   }
/*     */   
/*     */   public static final void confirm() {
/* 154 */     if (Game.player.playerData.invasion.addInvasion(Game.player.iCivID)) {
/* 155 */       Game.menuManager.addToastGold(Game.lang.get("Done"), Game_Calendar.IMG_MANPOWER);
/* 156 */       Game.setInvasionArmyMode(false);
/*     */     } else {
/*     */       
/* 159 */       Game.menuManager.addToast_Error(Game.lang.get("ArmyNotFound"), Game_Calendar.IMG_MANPOWER);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusInGame\Province\InGame_ProvinceArmy_Invasion.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */