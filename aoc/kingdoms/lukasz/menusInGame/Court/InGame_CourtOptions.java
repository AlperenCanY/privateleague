/*     */ package aoc.kingdoms.lukasz.menusInGame.Court;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitle;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitleIMG_FlagCenter2;
/*     */ import aoc.kingdoms.lukasz.menu_element.Empty;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class InGame_CourtOptions
/*     */   extends Menu
/*     */ {
/*     */   protected static final int ANIMATION_TIME = 60;
/*  26 */   public static int menuH = 0;
/*     */   
/*  28 */   public static int iActiveID = -7777;
/*  29 */   public static int buildID = 0;
/*     */   
/*  31 */   public static int iGovernmentID = 0;
/*  32 */   public static int iLawID = 0;
/*  33 */   public static int iMultiID = 0;
/*  34 */   public static int iSpyID = 0;
/*     */   
/*     */   public InGame_CourtOptions() {
/*  37 */     ArrayList<Empty> arrayList = new ArrayList();
/*     */     
/*  39 */     int i = CFG.PADDING;
/*     */     
/*  41 */     int j = ImageManager.getImage(Images.insideTop500).getWidth() - Images.boxTitleBORDERWIDTH * 2;
/*     */     
/*  43 */     int k = Images.boxTitleBORDERWIDTH + InGame_CourtOptions2.getOtherMenuPosX();
/*  44 */     int m = ImageManager.getImage(Images.flagBG).getHeight() + Renderer.boxBGExtraY + CFG.PADDING + ImageManager.getImage(Images.title1Red).getHeight();
/*     */     
/*  46 */     int n = CFG.PADDING * 2;
/*  47 */     int i1 = i;
/*  48 */     int i2 = 0;
/*     */     
/*  50 */     int i3 = CFG.BUTTON_HEIGHT2;
/*  51 */     int i4 = CFG.isDesktop() ? CFG.BUTTON_HEIGHT4 : CFG.BUTTON_HEIGHT2;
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
/* 764 */     arrayList.add(new Empty(0, 0, 1, 1));
/*     */ 
/*     */     
/* 767 */     i2 = ((MenuElement)arrayList.get(0)).getPosY() + ((MenuElement)arrayList.get(0)).getHeight();
/*     */     
/* 769 */     int i5 = i2 + 2;
/*     */     
/* 771 */     i5 = 0;
/*     */     
/* 773 */     menuH = i5 + ImageManager.getImage(Images.title500).getHeight();
/*     */     
/* 775 */     initMenu((MenuTitle)new MenuTitleIMG_FlagCenter2(Game.lang.get(GameValues.court.COUNCIL_NAME), false, false, Images.title500) {
/*     */           public int getFlagCivID() {
/* 777 */             return InGame_Court.iActiveCivID;
/*     */           }
/*     */ 
/*     */           
/*     */           public long getTime() {
/* 782 */             return InGame_Court.lTime2;
/*     */           }
/*     */ 
/*     */           
/*     */           public void draw(SpriteBatch oSB, int nPosX, int nPosY, int nWidth, Status titleStatus) {
/* 787 */             super.draw(oSB, nPosX - Images.boxTitleBORDERWIDTH, nPosY, nWidth + Images.boxTitleBORDERWIDTH * 2, titleStatus);
/*     */           }
/*     */ 
/*     */           
/*     */           public void action() {
/* 792 */             super.action();
/*     */             
/* 794 */             Game.menuManager.setOrderOfMenu_InGameCourt();
/*     */           }
/*     */         }k, m, j, i5, arrayList, false, true);
/*     */ 
/*     */     
/* 799 */     this.drawScrollPositionAlways = false;
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch paramSpriteBatch, int paramInt1, int paramInt2, boolean paramBoolean, Status paramStatus) {
/* 804 */     if (InGame_Court.lTime + 60L >= CFG.currentTimeMillis) {
/* 805 */       paramInt1 = paramInt1 - CFG.BUTTON_WIDTH + (int)(CFG.BUTTON_WIDTH * (float)(CFG.currentTimeMillis - InGame_Court.lTime) / 60.0F);
/*     */     }
/*     */     
/* 808 */     Renderer.drawMenusBoxTopOnly(paramSpriteBatch, getPosX() - Images.boxTitleBORDERWIDTH + paramInt1, getPosY() + paramInt2, getWidth() + Images.boxTitleBORDERWIDTH * 2, getHeight(), false, Images.insideTop500);
/*     */     
/* 810 */     paramSpriteBatch.setColor(Colors.COLOR_GRADIENT_OVER_BLUE);
/* 811 */     Images.gradientFull.draw(paramSpriteBatch, getPosX() + paramInt1, getPosY() + paramInt2, getWidth(), getHeight(), false, true);
/* 812 */     paramSpriteBatch.setColor(Color.WHITE);
/*     */     
/* 814 */     paramSpriteBatch.setColor(Colors.COLOR_GRADIENT_BG_BLUE);
/*     */     
/* 816 */     Images.gradientXY.draw(paramSpriteBatch, getPosX() + paramInt1, getPosY() + paramInt2, getWidth(), getHeight(), false, true);
/* 817 */     paramSpriteBatch.setColor(Color.WHITE);
/*     */     
/* 819 */     paramSpriteBatch.setColor(new Color(0.0F, 0.0F, 0.0F, 0.5F));
/* 820 */     Images.gradientXY.draw(paramSpriteBatch, getPosX() + paramInt1, getPosY() + paramInt2, getWidth(), CFG.PADDING * 2, false, true);
/* 821 */     Images.gradientXY.draw(paramSpriteBatch, getPosX() + paramInt1, getPosY() + getHeight() - CFG.PADDING * 2 - 1 + paramInt2, getWidth(), CFG.PADDING * 2);
/*     */     
/* 823 */     paramSpriteBatch.setColor(Colors.COLOR_GRADIENT_BG_BLUE);
/* 824 */     Images.pix.draw(paramSpriteBatch, getPosX() + paramInt1, getPosY() + getHeight() - 1 + paramInt2, getWidth(), 1);
/* 825 */     paramSpriteBatch.setColor(new Color(Colors.COLOR_BOX_FRAME.r, Colors.COLOR_BOX_FRAME.g, Colors.COLOR_BOX_FRAME.b, 0.35F));
/* 826 */     Images.pix.draw(paramSpriteBatch, getPosX() + paramInt1, getPosY() + getHeight() - 1 + paramInt2, getWidth(), 1);
/* 827 */     paramSpriteBatch.setColor(Colors.COLOR_BOX_FRAME);
/* 828 */     Images.gradientFull.draw(paramSpriteBatch, getPosX() + paramInt1, getPosY() + getHeight() - 1 + paramInt2, getWidth(), 1);
/* 829 */     paramSpriteBatch.setColor(Color.WHITE);
/*     */     
/* 831 */     ImageManager.getImage(Images.newGameOver).draw2(paramSpriteBatch, getPosX() + getWidth() / 2 - ImageManager.getImage(Images.newGameOver).getWidth() / 2 + paramInt1, getPosY() + paramInt2, getWidth(), Math.min(getHeight(), ImageManager.getImage(Images.newGameOver).getHeight()));
/*     */     
/* 833 */     super.draw(paramSpriteBatch, paramInt1, paramInt2, paramBoolean, paramStatus);
/*     */   }
/*     */ 
/*     */   
/*     */   public void onHovered() {
/* 838 */     super.onHovered();
/*     */     
/* 840 */     Game.menuManager.setOrderOfMenu_InGameCourt();
/*     */   }
/*     */ 
/*     */   
/*     */   public void actionCloseMenu() {
/* 845 */     super.actionCloseMenu();
/*     */     
/* 847 */     Game.menuManager.setVisibleInGame_Court(false);
/*     */   }
/*     */   
/*     */   public static void disableAllViews() {
/* 851 */     if (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_INVEST_IN_ECONOMY) {
/* 852 */       Game.mapModes.setActiveViewID(Game.mapModes.MODE_DEFAULT);
/*     */     }
/* 854 */     else if (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_DEVELOP_INFRASTRUCTURE) {
/* 855 */       Game.mapModes.setActiveViewID(Game.mapModes.MODE_DEFAULT);
/*     */     }
/* 857 */     else if (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_INCREASE_TAX_EFFICIENCY) {
/* 858 */       Game.mapModes.setActiveViewID(Game.mapModes.MODE_DEFAULT);
/*     */     }
/* 860 */     else if (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_INCREASE_MANPOWER) {
/* 861 */       Game.mapModes.setActiveViewID(Game.mapModes.MODE_DEFAULT);
/*     */     }
/* 863 */     else if (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_MOVE_CAPITAL) {
/* 864 */       Game.mapModes.setActiveViewID(Game.mapModes.MODE_DEFAULT);
/*     */     }
/* 866 */     else if (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_INCREASE_GROWTH_RATE) {
/* 867 */       Game.mapModes.setActiveViewID(Game.mapModes.MODE_DEFAULT);
/*     */     }
/* 869 */     else if (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_CONVERT_RELIGION) {
/* 870 */       Game.mapModes.setActiveViewID(Game.mapModes.MODE_DEFAULT);
/*     */     }
/* 872 */     else if (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_CORE) {
/* 873 */       Game.mapModes.setActiveViewID(Game.mapModes.MODE_DEFAULT);
/*     */     } 
/*     */     
/* 876 */     InGame_Court_Buildings2.oBuildingID = null;
/*     */   }
/*     */ 
/*     */   
/*     */   public void actionElement(int paramInt) {
/* 881 */     super.actionElement(paramInt);
/*     */     
/* 883 */     if (InGame_Court.iActiveCivID != Game.player.iCivID)
/* 884 */       InGame_Court.iActiveCivID = Game.player.iCivID; 
/*     */   }
/*     */ }


/* Location:              C:\Users\User\Desktop\privateleague\test74_multiplayer_ready_meeting_gold_20260612.jar!\aoc\kingdoms\lukasz\menusInGame\Court\InGame_CourtOptions.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */