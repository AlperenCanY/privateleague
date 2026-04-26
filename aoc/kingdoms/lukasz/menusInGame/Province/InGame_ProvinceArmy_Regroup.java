/*     */ package aoc.kingdoms.lukasz.menusInGame.Province;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonGame;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonStatsRectIMG_Active_Click;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_Desc;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ public class InGame_ProvinceArmy_Regroup
/*     */   extends Menu
/*     */ {
/*     */   public InGame_ProvinceArmy_Regroup() {
/*  19 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  21 */     int buttonX = CFG.PADDING;
/*  22 */     int buttonY = CFG.PADDING;
/*     */     
/*  24 */     int generalPadding = CFG.PADDING * 3;
/*  25 */     int defaultXArmyPos = ImageManager.getImage(Images.generalFrame).getWidth() + generalPadding * 2;
/*     */     
/*  27 */     if (Game.regroupArmyMode) {
/*     */       try {
/*  29 */         int innerH = CFG.GAME_HEIGHT - InGame_ProvinceArmyUnits.mPosY - CFG.PADDING * 2;
/*  30 */         int innerW = InGame_ProvinceArmyUnits.mWidth - CFG.PADDING * 4;
/*     */         
/*  32 */         menuElements.add(new Text_Desc(Game.lang.get("SelectProvincesToWhichYouWantToMoveArmies"), buttonX, buttonY, innerW));
/*  33 */         buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*  34 */         innerH -= ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */         
/*  36 */         int buttonW = (innerW - CFG.PADDING) / 2;
/*  37 */         int buttonH = (innerH - CFG.PADDING) / 2;
/*  38 */         int buttonH2 = (innerH - CFG.PADDING * 2) / 3;
/*     */         
/*  40 */         menuElements.add(new ButtonStatsRectIMG_Active_Click(Game.lang.get("Brush"), Images.x, buttonX, buttonY, buttonW, buttonH2, ImageManager.getImage(Images.gold).getWidth(), 0, true)
/*     */             {
/*     */               public void actionElement() {
/*  43 */                 CFG.brushTool = !CFG.brushTool;
/*     */               }
/*     */ 
/*     */               
/*     */               public int getImageID() {
/*  48 */                 return CFG.brushTool ? Images.v : Images.x;
/*     */               }
/*     */             });
/*  51 */         menuElements.add(new ButtonStatsRectIMG_Active_Click(Game.lang.get("Undo"), Images.x, buttonX, buttonY + buttonH2 + CFG.PADDING, buttonW, buttonH2, ImageManager.getImage(Images.gold).getWidth(), 0, true)
/*     */             {
/*     */               public void actionElement() {
/*  54 */                 Game.regroupArmy_UndoProvince();
/*     */               }
/*     */             });
/*  57 */         menuElements.add(new ButtonStatsRectIMG_Active_Click(Game.lang.get("Clear"), Images.x, buttonX, buttonY + buttonH2 * 2 + CFG.PADDING * 2, buttonW, buttonH2, ImageManager.getImage(Images.gold).getWidth(), 0, true)
/*     */             {
/*     */               public void actionElement() {
/*  60 */                 Game.regroupArmy_Clear();
/*     */               }
/*     */             });
/*     */ 
/*     */         
/*  65 */         menuElements.add(new ButtonGame(Game.lang.get("Confirm"), CFG.FONT_REGULAR, -1, buttonX + CFG.PADDING + buttonW, buttonY, buttonW, buttonH, true)
/*     */             {
/*     */               public void actionElement() {
/*  68 */                 InGame_ProvinceArmy_Regroup.confirm();
/*     */               }
/*     */ 
/*     */               
/*     */               public boolean getClickable() {
/*  73 */                 return (Game.iRegroupArmyProvincesSize > 0);
/*     */               }
/*     */             });
/*  76 */         menuElements.add(new ButtonStatsRectIMG_Active_Click(Game.lang.get("Cancel"), Images.x, buttonX + CFG.PADDING + buttonW, buttonY + CFG.PADDING + buttonH, buttonW, buttonH, ImageManager.getImage(Images.gold).getWidth(), 0, true)
/*     */             {
/*     */               public void actionElement() {
/*  79 */                 Game.setRegroupArmyMode(false);
/*     */               }
/*     */             });
/*     */ 
/*     */       
/*     */       }
/*  85 */       catch (Exception ex) {
/*  86 */         CFG.exceptionStack(ex);
/*     */       } 
/*     */     }
/*     */     
/*  90 */     buttonY = 0;
/*     */     
/*  92 */     for (int i = 0, iSize = menuElements.size(); i < iSize; i++) {
/*  93 */       if (buttonY < ((MenuElement)menuElements.get(i)).getPosY() + ((MenuElement)menuElements.get(i)).getHeight() + CFG.PADDING) {
/*  94 */         buttonY = ((MenuElement)menuElements.get(i)).getPosY() + ((MenuElement)menuElements.get(i)).getHeight() + CFG.PADDING;
/*     */       }
/*     */     } 
/*     */     
/*  98 */     int menuHeight = Math.max(CFG.PADDING, buttonY);
/*     */     
/* 100 */     initMenu(null, InGame_ProvinceArmyUnits.mPosX, InGame_ProvinceArmyUnits.mPosY, InGame_ProvinceArmyUnits.mWidth, menuHeight, menuElements, false);
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 105 */     this.drawScrollPositionAlways = false;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void onHovered() {
/* 111 */     super.onHovered();
/*     */     
/* 113 */     Game.menuManager.setOrderOfMenu_InGameProvinceArmy();
/*     */   }
/*     */ 
/*     */   
/*     */   public int getMenuPosY() {
/* 118 */     return super.getMenuPosY() + InGame_ProvinceArmy.nTranslateY;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getPosY() {
/* 123 */     return super.getPosY() + InGame_ProvinceArmy.nTranslateY + InGame_ProvinceArmy.chooseProvinceExtraY;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getPosX() {
/* 128 */     return super.getPosX() + InGame_ProvinceArmy.nTranslateX;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getMenuPosX() {
/* 133 */     return super.getMenuPosX() + InGame_ProvinceArmy.nTranslateX;
/*     */   }
/*     */   
/*     */   public static final void confirm() {
/* 137 */     Game.regroupArmy_Move();
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusInGame\Province\InGame_ProvinceArmy_Regroup.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */