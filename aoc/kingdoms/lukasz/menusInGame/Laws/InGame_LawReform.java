/*     */ package aoc.kingdoms.lukasz.menusInGame.Laws;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.map.LawsManager;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitle;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitleIMG_FlagCenter;
/*     */ import aoc.kingdoms.lukasz.menu_element.Empty;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonGame;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.Button_Law3;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.TextBonus;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG_ID_FlagCiv_SpecialEmpty;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Court.InGame_Court;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Court.InGame_CourtOptions;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Info.InGame_Info;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ public class InGame_LawReform
/*     */   extends Menu
/*     */ {
/*  30 */   public static int lawID = 0;
/*  31 */   public static int lawID2 = 0;
/*     */   
/*     */   protected static final int ANIMATION_TIME = 60;
/*  34 */   public static long lTime = 0L;
/*     */   
/*     */   public InGame_LawReform(int nLawID, int lawID2) {
/*  37 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  39 */     this; lawID = nLawID;
/*  40 */     this; InGame_LawReform.lawID2 = lawID2;
/*     */     
/*  42 */     int paddingLeft = CFG.PADDING * 2 + Images.boxTitleBORDERWIDTH;
/*  43 */     int titleHeight = ImageManager.getImage(Images.title500).getHeight();
/*     */     
/*  45 */     int menuWidth = ImageManager.getImage(Images.title500).getWidth();
/*     */     
/*  47 */     int menuX = CFG.BUTTON_WIDTH + Renderer.boxBGExtraY + CFG.PADDING;
/*  48 */     int menuY = ImageManager.getImage(Images.flagBG).getHeight() + Renderer.boxBGExtraY + CFG.PADDING + ImageManager.getImage(Images.title1Red).getHeight();
/*     */     
/*  50 */     int buttonY = CFG.PADDING * 2;
/*  51 */     int buttonX = paddingLeft;
/*     */     
/*  53 */     int tempY = buttonY;
/*     */     
/*  55 */     menuElements.add(new Button_Law3(Game.lang.get(((LawsManager.Law)LawsManager.laws.get(lawID)).Law[lawID2]), Game.lang.get((((LawsManager.Law)LawsManager.laws.get(lawID)).LawDesc != null) ? ((LawsManager.Law)LawsManager.laws.get(lawID)).LawDesc[lawID2] : (((LawsManager.Law)LawsManager.laws.get(lawID)).Law[lawID2] + ".d")), paddingLeft + CFG.PADDING, buttonY, menuWidth - paddingLeft * 2 - CFG.PADDING * 2, ((LawsManager.Law)LawsManager.laws.get(lawID)).ImageID[lawID2], lawID, lawID2)
/*     */         {
/*     */           public void actionElement() {
/*  58 */             Game.menuManager.rebuildInGame_Laws(getValue1());
/*     */           }
/*     */         });
/*  61 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/*  63 */     List<MenuElement> bonuses = LawsManager.getLawBonuses(lawID, lawID2, paddingLeft + CFG.PADDING, menuWidth);
/*     */     
/*  65 */     if (!bonuses.isEmpty()) {
/*  66 */       for (int a = 0; a < bonuses.size(); a++) {
/*  67 */         ((MenuElement)bonuses.get(a)).setPosY(buttonY);
/*  68 */         menuElements.add(bonuses.get(a));
/*     */         
/*  70 */         buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */       } 
/*     */       
/*  73 */       tempY = buttonY - tempY;
/*  74 */       menuElements.add(new Text_StaticBG_ID_FlagCiv_SpecialEmpty(paddingLeft, buttonY - tempY, menuWidth - paddingLeft * 2, tempY));
/*  75 */       buttonY += CFG.PADDING;
/*     */     } 
/*     */     
/*  78 */     int iconWidth = (int)Math.ceil((ImageManager.getImage(Images.gold).getWidth() * 1.5F));
/*     */     
/*  80 */     menuElements.add(new TextBonus(Game.lang.get("Cost") + ": ", "" + 
/*  81 */           CFG.getPrecision2(GameValues.laws.LAW_ADAPT_REFORM_COST_GOLD, 100), Images.gold, paddingLeft, buttonY, (menuWidth - paddingLeft * 2 - CFG.PADDING / 2 * 2) / 2, CFG.TEXT_HEIGHT + CFG.PADDING * 5, iconWidth));
/*     */ 
/*     */     
/*  84 */     menuElements.add(new TextBonus(Game.lang.get("LegacyPoints") + ": ", "" + 
/*  85 */           CFG.getPrecision2(GameValues.laws.LAW_ADAPT_REFORM_COST_LEGACY_POINTS, 100), Images.legacy, paddingLeft + CFG.PADDING + (menuWidth - paddingLeft * 2 - CFG.PADDING / 2 * 2) / 2, buttonY, (menuWidth - paddingLeft * 2 - CFG.PADDING / 2 * 2) / 2, CFG.TEXT_HEIGHT + CFG.PADDING * 5, iconWidth));
/*     */ 
/*     */ 
/*     */     
/*  89 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING * 2;
/*     */ 
/*     */     
/*  92 */     menuElements.add(new ButtonGame(Game.lang.get("Cancel"), CFG.FONT_REGULAR, -1, paddingLeft, buttonY, (menuWidth - paddingLeft * 2 - CFG.PADDING / 2 * 2) / 2, true)
/*     */         {
/*     */           public void actionElement() {
/*  95 */             Game.menuManager.setVisibleInGame_PopUp(false);
/*     */           }
/*     */         });
/*  98 */     menuElements.add(new ButtonGame(Game.lang.get("AdoptReform"), CFG.FONT_REGULAR, -1, paddingLeft + CFG.PADDING + (menuWidth - paddingLeft * 2 - CFG.PADDING / 2 * 2) / 2, buttonY, (menuWidth - paddingLeft * 2 - CFG.PADDING / 2 * 2) / 2, true)
/*     */         {
/*     */           public void actionElement() {
/* 101 */             InGame_LawReform.confirm();
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 106 */             this.menuElementHover = LawsManager.getHover(InGame_LawReform.lawID, InGame_LawReform.lawID2);
/*     */           }
/*     */         });
/* 109 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING * 2;
/*     */ 
/*     */     
/* 112 */     int tMenuHeight = Math.min(buttonY, CFG.GAME_HEIGHT - menuY * 2);
/*     */     
/* 114 */     menuElements.add(new Empty(0, 0, menuWidth, Math.max(buttonY, tMenuHeight)));
/*     */     
/* 116 */     initMenu((MenuTitle)new MenuTitleIMG_FlagCenter(Game.lang.get(((LawsManager.Law)LawsManager.laws.get(lawID)).Title), Game.lang.get("Law"), true, false, Images.title500)
/*     */         {
/*     */           public long getTime() {
/* 119 */             return InGame_LawReform.lTime;
/*     */           }
/*     */ 
/*     */           
/*     */           public int getFlagCivID() {
/* 124 */             return Game.player.iCivID;
/*     */           }
/*     */         }CFG.GAME_WIDTH / 2 - menuWidth / 2, menuY, menuWidth, tMenuHeight, menuElements, false, true);
/*     */     
/* 128 */     this.drawScrollPositionAlways = false;
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 133 */     if (lTime + 60L >= CFG.currentTimeMillis) {
/* 134 */       iTranslateY = iTranslateY - CFG.BUTTON_HEIGHT + (int)(CFG.BUTTON_HEIGHT * (float)(CFG.currentTimeMillis - lTime) / 60.0F);
/*     */     }
/*     */     
/* 137 */     Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() - getTitle().getHeight() + iTranslateY, getWidth(), getHeight() + getTitle().getHeight() + CFG.PADDING);
/* 138 */     Renderer.drawMenusBox(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight() + CFG.PADDING, false, Images.insideTop500, Images.insideBot500);
/* 139 */     ImageManager.getImage(Images.civInfoOver).draw2(oSB, getPosX() + getWidth() / 2 - ImageManager.getImage(Images.civInfoOver).getWidth() / 2 + iTranslateX, getPosY() + iTranslateY, getWidth(), Math.min(getHeight(), ImageManager.getImage(Images.civInfoOver).getHeight()));
/*     */     
/* 141 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setVisible(boolean visible) {
/* 146 */     super.setVisible(visible);
/* 147 */     lTime = CFG.currentTimeMillis;
/*     */   }
/*     */   
/*     */   public static void confirm() {
/* 151 */     if ((Game.getCiv(Game.player.iCivID)).fGold < GameValues.laws.LAW_ADAPT_REFORM_COST_GOLD) {
/* 152 */       Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientGold") + ": ", CFG.getPrecision2(GameValues.laws.LAW_ADAPT_REFORM_COST_GOLD, 100), Images.gold);
/*     */     }
/* 154 */     else if ((Game.getCiv(Game.player.iCivID)).fLegacy < GameValues.laws.LAW_ADAPT_REFORM_COST_LEGACY_POINTS) {
/* 155 */       Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientLegacy") + ": ", CFG.getPrecision2(GameValues.laws.LAW_ADAPT_REFORM_COST_LEGACY_POINTS, 100), Images.legacy);
/*     */     
/*     */     }
/* 158 */     else if (LawsManager.adoptReform(Game.player.iCivID, lawID, lawID2)) {
/* 159 */       InGame_Info.iCivID = Game.player.iCivID;
/* 160 */       InGame_Info.iCivID2 = 0;
/*     */       
/* 162 */       Game.menuManager.rebuildInGame_Info(Game.lang.get("ReformAdopted"), Game.lang.get(((LawsManager.Law)LawsManager.laws.get(lawID)).Law[lawID2]));
/* 163 */       InGame_Info.imgID = Images.infoCrown;
/*     */       
/* 165 */       if (Game.menuManager.getVisibleInGame_Court() && InGame_CourtOptions.iActiveID == InGame_CourtOptions.iLawID) {
/* 166 */         Game.menuManager.rebuildInGame_LawsCourt();
/* 167 */         Game.menuManager.setVisibleInGame_Court(true);
/*     */         
/* 169 */         InGame_Court.lTime = 0L;
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 174 */     Game.menuManager.setVisibleInGame_PopUp(false);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusInGame\Laws\InGame_LawReform.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */