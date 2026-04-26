/*     */ package aoc.kingdoms.lukasz.menusInGame.Court;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.map.LawsManager;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu.MenuManager;
/*     */ import aoc.kingdoms.lukasz.menu_element.Empty;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.Button_Law3;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG_ID_FlagCiv_SpecialEmpty;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_Title_v2_TextLR;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Laws.InGame_Laws;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class InGame_Court_Law
/*     */   extends Menu
/*     */ {
/*     */   public InGame_Court_Law() {
/*  28 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  30 */     int paddingLeft = Images.boxTitleBORDERWIDTH + CFG.PADDING;
/*     */     
/*  32 */     int menuWidth = ImageManager.getImage(Images.insideTop500).getWidth();
/*     */ 
/*     */     
/*  35 */     int menuX = InGame_CourtOptions2.getOtherMenuPosX();
/*  36 */     int menuY = ImageManager.getImage(Images.flagBG).getHeight() + Renderer.boxBGExtraY + CFG.PADDING;
/*     */     
/*  38 */     int buttonYPadding = CFG.PADDING * 2;
/*  39 */     int buttonX = paddingLeft;
/*  40 */     int buttonY = 0;
/*     */     
/*  42 */     for (int i = 0; i < LawsManager.iLawsSize; i++) {
/*  43 */       menuElements.add(new Text_Title_v2_TextLR(Game.lang.get(((LawsManager.Law)LawsManager.laws.get(i)).Title), CFG.FONT_BOLD, CFG.BUTTON_WIDTH / 4, Images.boxTitleBORDERWIDTH, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 6, (((Integer)(Game.getCiv(Game.player.iCivID)).laws.get(i)).intValue() + 1) + " / " + LawsManager.getAvailableLaws(Game.player.iCivID, i)));
/*  44 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */       
/*  46 */       int tempY = buttonY;
/*     */       
/*  48 */       menuElements.add(new Button_Law3(Game.lang.get(((LawsManager.Law)LawsManager.laws.get(i)).Law[((Integer)(Game.getCiv(Game.player.iCivID)).laws.get(i)).intValue()]), Game.lang.get((((LawsManager.Law)LawsManager.laws.get(i)).LawDesc != null) ? ((LawsManager.Law)LawsManager.laws.get(i)).LawDesc[((Integer)(Game.getCiv(Game.player.iCivID)).laws.get(i)).intValue()] : (((LawsManager.Law)LawsManager.laws.get(i)).Law[((Integer)(Game.getCiv(Game.player.iCivID)).laws.get(i)).intValue()] + ".d")), paddingLeft + CFG.PADDING, buttonY, menuWidth - paddingLeft * 2 - CFG.PADDING * 2, ((LawsManager.Law)LawsManager.laws.get(i)).ImageID[((Integer)(Game.getCiv(Game.player.iCivID)).laws.get(i)).intValue()], i, ((Integer)(Game.getCiv(Game.player.iCivID)).laws.get(i)).intValue())
/*     */           {
/*     */             public void actionElement() {
/*  51 */               if (Game.menuManager.getVisibleInGame_PopUp() && MenuManager.IN_GAME_POP_UP_MENU_ID == 23 && InGame_Laws.lawID == getValue1()) {
/*  52 */                 Game.menuManager.setVisibleInGame_PopUp(false);
/*     */               } else {
/*  54 */                 Game.menuManager.rebuildInGame_Laws(getValue1());
/*     */               } 
/*     */             }
/*     */           });
/*  58 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */       
/*  60 */       List<MenuElement> bonuses = LawsManager.getLawBonuses(i, ((Integer)(Game.getCiv(Game.player.iCivID)).laws.get(i)).intValue(), paddingLeft + CFG.PADDING, menuWidth);
/*     */       
/*  62 */       if (!bonuses.isEmpty()) {
/*  63 */         for (int a = 0; a < bonuses.size(); a++) {
/*  64 */           ((MenuElement)bonuses.get(a)).setPosY(buttonY);
/*  65 */           menuElements.add(bonuses.get(a));
/*     */           
/*  67 */           buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */         } 
/*     */         
/*  70 */         tempY = buttonY - tempY;
/*  71 */         menuElements.add(new Text_StaticBG_ID_FlagCiv_SpecialEmpty(paddingLeft, buttonY - tempY, menuWidth - paddingLeft * 2, tempY));
/*  72 */         buttonY += CFG.PADDING;
/*     */       } 
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  80 */     menuY += InGame_CourtOptions.menuH;
/*  81 */     int menuHeight = Math.min(buttonY, CFG.GAME_HEIGHT - menuY - CFG.PADDING * 3);
/*     */     
/*  83 */     menuElements.add(new Empty(0, 0, menuWidth, Math.max(buttonY, menuHeight)));
/*     */     
/*  85 */     initMenu(null, menuX, menuY, menuWidth, menuHeight, menuElements, false, false);
/*     */     
/*  87 */     this.drawScrollPositionAlways = false;
/*     */     
/*  89 */     Game.menuManager.setInGame_CivOptions_Title(Game.lang.get("Laws"));
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/*  94 */     if (InGame_Court.lTime + 60L >= CFG.currentTimeMillis) {
/*  95 */       iTranslateX = iTranslateX - CFG.BUTTON_WIDTH + (int)(CFG.BUTTON_WIDTH * (float)(CFG.currentTimeMillis - InGame_Court.lTime) / 60.0F);
/*     */     }
/*     */     
/*  98 */     Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() - InGame_CourtOptions.menuH + iTranslateY, getWidth(), getHeight() + InGame_CourtOptions.menuH + CFG.PADDING);
/*  99 */     Renderer.drawMenusBox(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight() + CFG.PADDING, false, Images.insideTop500, Images.insideBot500);
/* 100 */     ImageManager.getImage(Images.rulerOver).draw2(oSB, getPosX() + getWidth() / 2 - ImageManager.getImage(Images.rulerOver).getWidth() / 2 + iTranslateX, getPosY() + iTranslateY, getWidth(), Math.min(getHeight(), ImageManager.getImage(Images.rulerOver).getHeight()));
/*     */     
/* 102 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setVisible(boolean visible) {
/* 107 */     super.setVisible(visible);
/* 108 */     InGame_Court.lTime = CFG.currentTimeMillis;
/* 109 */     InGame_Court.lTime2 = CFG.currentTimeMillis;
/*     */   }
/*     */ 
/*     */   
/*     */   public void onHovered() {
/* 114 */     super.onHovered();
/* 115 */     Game.menuManager.setOrderOfMenu_InGameCourt();
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusInGame\Court\InGame_Court_Law.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */