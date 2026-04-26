/*     */ package aoc.kingdoms.lukasz.menusInGame;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.map.WondersManager;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitle;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitleIMG;
/*     */ import aoc.kingdoms.lukasz.menu_element.Empty;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonWonder2;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonWonderProvince;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG_RulerTitle_General;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Court.InGame_CourtOptions2;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ public class InGame_Wonders
/*     */   extends Menu
/*     */ {
/*     */   protected static final int ANIMATION_TIME = 60;
/*  27 */   public static long lTime = 0L;
/*     */   
/*     */   public InGame_Wonders() {
/*  30 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  32 */     int paddingLeft = CFG.PADDING * 2 + Images.boxTitleBORDERWIDTH;
/*  33 */     int titleHeight = ImageManager.getImage(Images.title2).getHeight();
/*     */     
/*  35 */     int menuWidth = ImageManager.getImage(Images.insideTop).getWidth();
/*     */     
/*  37 */     int menuX = InGame_CourtOptions2.getOtherMenuPosX_2();
/*  38 */     int menuY = ImageManager.getImage(Images.flagBG).getHeight() + Renderer.boxBGExtraY + CFG.PADDING + ImageManager.getImage(Images.title1Red).getHeight();
/*     */     
/*  40 */     int buttonYPadding = CFG.PADDING * 2;
/*  41 */     int buttonY = buttonYPadding;
/*  42 */     int buttonX = paddingLeft;
/*     */     
/*  44 */     List<Integer> wondersL = new ArrayList<>();
/*  45 */     List<Integer> provinceID = new ArrayList<>();
/*  46 */     int iCivID = Game.player.iCivID;
/*     */     
/*  48 */     for (int i = 0; i < Game.getCiv(iCivID).getNumOfProvinces(); i++) {
/*  49 */       if ((Game.getProvince(Game.getCiv(iCivID).getProvinceID(i))).wonderID >= 0 && !Game.getProvince(Game.getCiv(iCivID).getProvinceID(i)).getWonderBuilt() && (Game.getProvince(Game.getCiv(iCivID).getProvinceID(i))).wonderConstruction == null) {
/*  50 */         wondersL.add(Integer.valueOf((Game.getProvince(Game.getCiv(iCivID).getProvinceID(i))).wonderID));
/*  51 */         provinceID.add(Integer.valueOf(Game.getCiv(iCivID).getProvinceID(i)));
/*     */       } 
/*     */     } 
/*     */     
/*  55 */     while (wondersL.size() > 0) {
/*  56 */       int toAddID = 0;
/*     */       
/*  58 */       for (int o = 1; o < wondersL.size(); o++) {
/*  59 */         if (CFG.compareAlphabetic_TwoString(((WondersManager.Wonders)WondersManager.wonders.get(((Integer)wondersL.get(o)).intValue())).Name, ((WondersManager.Wonders)WondersManager.wonders.get(((Integer)wondersL.get(toAddID)).intValue())).Name)) {
/*  60 */           toAddID = o;
/*     */         }
/*     */       } 
/*     */       
/*  64 */       buttonX = paddingLeft;
/*     */       
/*  66 */       menuElements.add(new ButtonWonder2(buttonX, buttonY + CFG.PADDING, ((Integer)wondersL.get(toAddID)).intValue(), ((Integer)provinceID.get(toAddID)).intValue())
/*     */           {
/*     */             public void actionElement() {
/*  69 */               Game.menuManager.setVisibleInGame_CurrentSituation(false);
/*     */               
/*  71 */               InGame_Wonder.iProvinceID = this.iProvinceID;
/*  72 */               Game.menuManager.rebuildInGame_Wonder();
/*     */             }
/*     */           });
/*  75 */       buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING * 2;
/*     */       
/*  77 */       menuElements.add(new Text_StaticBG_RulerTitle_General(((WondersManager.Wonders)WondersManager.wonders.get(((Integer)wondersL.get(toAddID)).intValue())).Name, buttonX, buttonY, menuWidth - buttonX - paddingLeft, ButtonWonder2.getButtonHeight(), ((Integer)provinceID.get(toAddID)).intValue(), ((Integer)wondersL.get(toAddID)).intValue())
/*     */           {
/*     */             public void buildElementHover() {
/*  80 */               this.menuElementHover = ButtonWonderProvince.getHoverWonder(this.iProvinceID, this.iCivID, false);
/*     */             }
/*     */ 
/*     */             
/*     */             public void actionElement() {
/*  85 */               Game.menuManager.setVisibleInGame_CurrentSituation(false);
/*     */               
/*  87 */               InGame_Wonder.iProvinceID = this.iProvinceID;
/*  88 */               Game.menuManager.rebuildInGame_Wonder();
/*     */             }
/*     */           });
/*     */ 
/*     */ 
/*     */       
/*  94 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING * 2;
/*     */       
/*  96 */       wondersL.remove(toAddID);
/*  97 */       provinceID.remove(toAddID);
/*     */     } 
/*     */ 
/*     */     
/* 101 */     int menuHeight = Math.min(buttonY, CFG.GAME_HEIGHT - menuY - CFG.PADDING * 3);
/*     */     
/* 103 */     menuElements.add(new Empty(0, 0, menuWidth, Math.max(buttonY, menuHeight)));
/*     */     
/* 105 */     initMenu((MenuTitle)new MenuTitleIMG("", false, false, Images.title1Red)
/*     */         {
/*     */           public long getTime() {
/* 108 */             return InGame_Wonders.lTime;
/*     */           }
/*     */         }menuX, menuY, menuWidth, menuHeight, menuElements, false, true);
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 115 */     if (lTime + 60L >= CFG.currentTimeMillis) {
/* 116 */       iTranslateX = iTranslateX - CFG.BUTTON_WIDTH + (int)(CFG.BUTTON_WIDTH * (float)(CFG.currentTimeMillis - lTime) / 60.0F);
/*     */     }
/*     */     
/* 119 */     Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() - getTitle().getHeight() + iTranslateY, getWidth(), getHeight() + getTitle().getHeight() + CFG.PADDING);
/* 120 */     Renderer.drawMenusBox(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight() + CFG.PADDING, false);
/* 121 */     ImageManager.getImage(Images.newGameOver).draw2(oSB, getPosX() + getWidth() / 2 - ImageManager.getImage(Images.newGameOver).getWidth() / 2 + iTranslateX, getPosY() + iTranslateY, getWidth(), Math.min(getHeight(), ImageManager.getImage(Images.newGameOver).getHeight()));
/*     */     
/* 123 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ 
/*     */   
/*     */   public void updateLanguage() {
/* 128 */     super.updateLanguage();
/*     */     
/* 130 */     getTitle().setText(Game.lang.get("Wonders"));
/*     */   }
/*     */ 
/*     */   
/*     */   public void setVisible(boolean visible) {
/* 135 */     super.setVisible(visible);
/* 136 */     lTime = CFG.currentTimeMillis;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusInGame\InGame_Wonders.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */