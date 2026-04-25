/*     */ package aoc.kingdoms.lukasz.menusInGame.Court.ChangeGovernmentReligion;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitle;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitleIMG_FlagCenter2;
/*     */ import aoc.kingdoms.lukasz.menu_element.Empty;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonGame;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonReligion2;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.Button_Capital;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.Button_CapitalMove;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG_ID_FlagCiv_SpecialEmpty;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class InGame_ChangeReligion
/*     */   extends Menu
/*     */ {
/*     */   protected static final int ANIMATION_TIME = 60;
/*  30 */   public static long lTime = 0L;
/*     */   
/*     */   public InGame_ChangeReligion() {
/*  33 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  35 */     int paddingLeft = CFG.PADDING * 2 + Images.boxTitleBORDERWIDTH;
/*  36 */     int titleHeight = ImageManager.getImage(Images.title500).getHeight();
/*     */     
/*  38 */     int menuWidth = ImageManager.getImage(Images.title500).getWidth();
/*     */     
/*  40 */     int menuX = CFG.BUTTON_WIDTH + Renderer.boxBGExtraY + CFG.PADDING;
/*  41 */     int menuY = ImageManager.getImage(Images.topStats).getHeight() + CFG.PADDING * 2 + ImageManager.getImage(Images.title500).getHeight();
/*     */     
/*  43 */     int buttonY = CFG.PADDING;
/*  44 */     int buttonX = paddingLeft;
/*     */     
/*  46 */     int statH = (Button_CapitalMove.getButtonHeight() - CFG.PADDING * 2) / 3;
/*     */     
/*  48 */     int iconWidth = (int)Math.ceil((ImageManager.getImage(Images.gold).getWidth() * 1.5F));
/*  49 */     int costW = (menuWidth - paddingLeft * 2 - CFG.PADDING) / 2;
/*     */     
/*  51 */     menuElements.add(new ButtonGame(Game.lang.get("Close"), CFG.FONT_REGULAR, -1, paddingLeft, buttonY, menuWidth - paddingLeft * 2, true)
/*     */         {
/*     */           public void actionElement() {
/*  54 */             Game.menuManager.setVisibleInGame_PopUp(false);
/*     */           }
/*     */         });
/*  57 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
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
/*  73 */     for (int o = 0; o < Game.religionManager.getReligionsSize(); o++) {
/*     */       
/*  75 */       buttonX = paddingLeft;
/*  76 */       buttonX += Button_Capital.getButtonHeight() + CFG.PADDING;
/*     */       
/*  78 */       buttonY += CFG.PADDING;
/*  79 */       int buttonBGY = buttonY - CFG.PADDING;
/*     */       
/*  81 */       List<MenuElement> nElementsBonuses = Game.religionManager.getMenuElements(o, buttonX, buttonY, menuWidth - paddingLeft - buttonX, statH);
/*     */       
/*  83 */       if (nElementsBonuses.isEmpty()) {
/*  84 */         menuElements.add(new Text_StaticBG(Game.lang.get("None"), CFG.FONT_REGULAR, -1, buttonX, buttonY, menuWidth - paddingLeft - buttonX, Button_Capital.getButtonHeight() * 3 / 5));
/*     */       }
/*  86 */       else if (nElementsBonuses.size() == 1) {
/*  87 */         ((MenuElement)nElementsBonuses.get(0)).setHeight(Button_Capital.getButtonHeight() * 3 / 5);
/*  88 */         menuElements.add(nElementsBonuses.get(0));
/*     */       } else {
/*     */         
/*  91 */         for (int m = 0; m < nElementsBonuses.size(); m++) {
/*  92 */           if (m > 2) {
/*  93 */             ((MenuElement)nElementsBonuses.get(m)).setPosX(paddingLeft);
/*  94 */             ((MenuElement)nElementsBonuses.get(m)).setWidth(menuWidth - paddingLeft * 2);
/*     */           } 
/*     */           
/*  97 */           menuElements.add(nElementsBonuses.get(m));
/*     */         } 
/*     */       } 
/*     */       
/* 101 */       menuElements.add(new ButtonReligion2(o, paddingLeft, buttonY, 
/*     */             
/* 103 */             Button_Capital.getButtonHeight(), Button_Capital.getButtonHeight() * 3 / 5)
/*     */           {
/*     */             public void actionElement() {}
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
/*     */             public void buildElementHover() {
/* 124 */               this.menuElementHover = Game.religionManager.getHoverReligion(this.religionID, Game.player.iCivID);
/*     */             }
/*     */           });
/*     */       
/* 128 */       buttonY = 0;
/* 129 */       for (int j = 0, k = menuElements.size(); j < k; j++) {
/* 130 */         buttonY = Math.max(buttonY, ((MenuElement)menuElements.get(j)).getPosY() + ((MenuElement)menuElements.get(j)).getHeight());
/*     */       }
/* 132 */       buttonY += CFG.PADDING;
/* 133 */       buttonX = paddingLeft;
/*     */       
/* 135 */       menuElements.add(new Text_StaticBG_ID_FlagCiv_SpecialEmpty(CFG.PADDING + Images.boxTitleBORDERWIDTH, buttonBGY, menuWidth - (CFG.PADDING + Images.boxTitleBORDERWIDTH) * 2, buttonY - buttonBGY));
/* 136 */       buttonY += CFG.PADDING;
/*     */     } 
/*     */ 
/*     */     
/* 140 */     buttonY = 0;
/*     */     
/* 142 */     for (int i = 0, iSize = menuElements.size(); i < iSize; i++) {
/* 143 */       if (buttonY < ((MenuElement)menuElements.get(i)).getPosY() + ((MenuElement)menuElements.get(i)).getHeight() + CFG.PADDING * 2) {
/* 144 */         buttonY = ((MenuElement)menuElements.get(i)).getPosY() + ((MenuElement)menuElements.get(i)).getHeight() + CFG.PADDING * 2;
/*     */       }
/*     */     } 
/*     */     
/* 148 */     menuY = CFG.GAME_HEIGHT / 8;
/*     */     
/* 150 */     int tMenuHeight = Math.min(buttonY, CFG.GAME_HEIGHT - menuY * 2);
/*     */     
/* 152 */     menuElements.add(new Empty(0, 0, menuWidth, Math.max(buttonY, tMenuHeight)));
/*     */     
/* 154 */     initMenu((MenuTitle)new MenuTitleIMG_FlagCenter2(Game.getCiv(Game.player.iCivID).getCivName() + ": " + Game.lang.get("Religion"), true, false, Images.title500)
/*     */         {
/*     */           public long getTime() {
/* 157 */             return InGame_ChangeReligion.lTime;
/*     */           }
/*     */ 
/*     */           
/*     */           public int getFlagCivID() {
/* 162 */             return Game.player.iCivID;
/*     */           }
/*     */         }CFG.GAME_WIDTH / 2 - menuWidth / 2, menuY, menuWidth, tMenuHeight, menuElements, false, true);
/*     */     
/* 166 */     this.drawScrollPositionAlways = false;
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 171 */     if (lTime + 60L >= CFG.currentTimeMillis) {
/* 172 */       iTranslateY = iTranslateY - CFG.BUTTON_HEIGHT + (int)(CFG.BUTTON_HEIGHT * (float)(CFG.currentTimeMillis - lTime) / 60.0F);
/*     */     }
/*     */     
/* 175 */     Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() - getTitle().getHeight() + iTranslateY, getWidth(), getHeight() + getTitle().getHeight() + CFG.PADDING);
/* 176 */     Renderer.drawMenusBox(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight() + CFG.PADDING, false, Images.insideTop500, Images.insideBot500);
/* 177 */     ImageManager.getImage(Images.civInfoOver).draw2(oSB, getPosX() + getWidth() / 2 - ImageManager.getImage(Images.civInfoOver).getWidth() / 2 + iTranslateX, getPosY() + iTranslateY, getWidth(), Math.min(getHeight(), ImageManager.getImage(Images.civInfoOver).getHeight()));
/*     */     
/* 179 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setVisible(boolean visible) {
/* 184 */     super.setVisible(visible);
/* 185 */     lTime = CFG.currentTimeMillis;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi.jar!\aoc\kingdoms\lukasz\menusInGame\Court\ChangeGovernmentReligion\InGame_ChangeReligion.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */