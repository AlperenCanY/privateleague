/*     */ package aoc.kingdoms.lukasz.menusInGame;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.map.map.HappinessMapView;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitle;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitleIMG;
/*     */ import aoc.kingdoms.lukasz.menu_element.Empty;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonCurrentSituation;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonStatsRect_Active;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_TitleBlueSort;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Court.InGame_CourtOptions2;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Province.InGame_ProvinceInfo;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ public class InGame_Revolutions
/*     */   extends Menu
/*     */ {
/*     */   protected static final int ANIMATION_TIME = 60;
/*  31 */   public static long lTime = 0L;
/*     */   
/*     */   public InGame_Revolutions() {
/*  34 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  36 */     int paddingLeft = CFG.PADDING * 2 + Images.boxTitleBORDERWIDTH;
/*  37 */     int titleHeight = ImageManager.getImage(Images.title500).getHeight();
/*     */     
/*  39 */     int menuWidth = ImageManager.getImage(Images.title500).getWidth();
/*     */     
/*  41 */     int menuX = InGame_CourtOptions2.getOtherMenuPosX_2();
/*  42 */     int menuY = ImageManager.getImage(Images.flagBG).getHeight() + Renderer.boxBGExtraY + CFG.PADDING + ImageManager.getImage(Images.title1Red).getHeight();
/*     */     
/*  44 */     int buttonY = CFG.PADDING;
/*  45 */     int buttonX = Images.boxTitleBORDERWIDTH;
/*     */ 
/*     */     
/*  48 */     List<Integer> revolution = Game.getCiv(Game.player.iCivID).getProvinces();
/*     */     
/*  50 */     if (revolution.size() > 0) {
/*  51 */       buttonY = 0; menuElements.add(new InGame_Revolutions$7(this, "Tüm eyaletlere festival yap", Images.boxTitleBORDERWIDTH, buttonY, menuWidth + CFG.BUTTON_WIDTH - Images.boxTitleBORDERWIDTH * 2, CFG.BUTTON_HEIGHT3, CFG.FONT_BOLD_SMALL)); buttonY += CFG.BUTTON_HEIGHT3 + CFG.PADDING;
/*     */       
/*  53 */       int nx0 = menuWidth - paddingLeft * 2 - CFG.PADDING * 2 - CFG.BUTTON_WIDTH * 2 + paddingLeft - Images.boxTitleBORDERWIDTH + CFG.PADDING / 2;
/*  54 */       int nx1 = CFG.BUTTON_WIDTH + CFG.PADDING;
/*     */       
/*  56 */       menuElements.add(new Text_TitleBlueSort(false, false, Game.lang.get("Province"), -1, Images.boxTitleBORDERWIDTH, buttonY, nx0, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_BOLD_SMALL));
/*  57 */       menuElements.add(new Text_TitleBlueSort(false, false, Game.lang.get("Population"), -1, nx0, buttonY, nx1, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_BOLD_SMALL));
/*  58 */       menuElements.add(new Text_TitleBlueSort(true, false, "Altın", -1, menuWidth - paddingLeft, buttonY, CFG.BUTTON_WIDTH, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_BOLD_SMALL)); menuElements.add(new Text_TitleBlueSort(true, false, Game.lang.get("Mutluluk"), -1, nx0 + nx1, buttonY, menuWidth - nx0 + nx1 - Images.boxTitleBORDERWIDTH, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_BOLD_SMALL));
/*     */       
/*  60 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */       
/*  62 */       for (int i = 0; i < revolution.size(); i++) {
/*  63 */         menuElements.add(new ButtonCurrentSituation(Game.getProvince(((Integer)revolution.get(i)).intValue()).getProvinceName(), Images.revolutionRisk, paddingLeft, buttonY, menuWidth - paddingLeft * 2 - CFG.PADDING * 2 - CFG.BUTTON_WIDTH * 2, CFG.BUTTON_HEIGHT3, ImageManager.getImage(Images.gold).getWidth() + CFG.PADDING * 4, true)
/*     */             {
/*     */               int id;
/*     */               
/*     */               public void buildElementHover() {
/*  68 */                 this.menuElementHover = InGame_ProvinceInfo.getHoverUnrest(this.id, false, true);
/*     */               }
/*     */ 
/*     */               
/*     */               public void setCurrent(int nCurrent) {
/*  73 */                 this.id = nCurrent;
/*     */               }
/*     */ 
/*     */               
/*     */               public void actionElement() {
/*  78 */                 if (InGame_ProvinceInfo.actionUnrest(this.id)) {
/*  79 */                   Game.menuManager.rebuildInGame_Revolutions_SavePos();
/*     */                 }
/*     */               }
/*     */ 
/*     */               
/*     */               public void actionElementPPM() {
/*  85 */                 Game.mapCoords.centerToProvinceID(this.id);
/*     */               }
/*     */             });
/*  88 */         ((MenuElement)menuElements.get(menuElements.size() - 1)).setCurrent(((Integer)revolution.get(i)).intValue());
/*     */ 
/*     */         
/*  91 */         menuElements.add(new ButtonStatsRect_Active("" + CFG.getShortNumber(Game.getProvince(((Integer)revolution.get(i)).intValue()).getPopulationTotal()), menuWidth - paddingLeft - CFG.BUTTON_WIDTH * 2 - CFG.PADDING, buttonY, CFG.BUTTON_WIDTH, CFG.BUTTON_HEIGHT3, CFG.FONT_BOLD_SMALL)
/*     */             {
/*     */               int id;
/*     */               
/*     */               public void buildElementHover() {
/*  96 */                 this.menuElementHover = InGame_ProvinceInfo.getHoverPopulation(this.id, false);
/*     */               }
/*     */ 
/*     */               
/*     */               public void setCurrent(int nCurrent) {
/* 101 */                 this.id = nCurrent;
/*     */               }
/*     */ 
/*     */               
/*     */               protected Color getColor(boolean isActive) {
/* 106 */                 return Colors.getColorPopulation(isActive, getIsHovered());
/*     */               }
/*     */ 
/*     */               
/*     */               public void actionElementPPM() {
/* 111 */                 Game.mapCoords.centerToProvinceID(this.id);
/*     */               }
/*     */             });
/*     */         
/* 115 */         menuElements.add(new ButtonStatsRect_Active("" + CFG.getPrecision2(100.0F - Game.getProvince(((Integer)revolution.get(i)).intValue()).getRevulutionaryRisk(), 100) + "%", menuWidth - paddingLeft - CFG.BUTTON_WIDTH, buttonY, CFG.BUTTON_WIDTH, CFG.BUTTON_HEIGHT3, CFG.FONT_BOLD_SMALL) {
/*     */               int id;
/* 117 */               float lastValue = -1.0F;
/*     */ 
/*     */               
/*     */               public String getTextToDraw() {
/* 121 */                 if (100.0F - Game.getProvince(this.id).getRevulutionaryRisk() != this.lastValue) {
/* 122 */                   this.lastValue = 100.0F - Game.getProvince(this.id).getRevulutionaryRisk();
/* 123 */                   setText("" + CFG.getPrecision2(this.lastValue, 100) + "%");
/*     */                 } 
/*     */                 
/* 126 */                 return super.getTextToDraw();
/*     */               }
/*     */ 
/*     */               
/*     */               public void buildElementHover() {
/* 131 */                 this.menuElementHover = InGame_ProvinceInfo.getHoverUnrest(this.id, false, true);
/*     */               }
/*     */ 
/*     */               
/*     */               public void setCurrent(int nCurrent) {
/* 136 */                 this.id = nCurrent;
/*     */               }
/*     */ 
/*     */               
/*     */               protected Color getColor(boolean isActive) {
/* 141 */                 return Colors.getColorPositive(isActive, getIsHovered());
/*     */               }
/*     */ 
/*     */               
/*     */               public void actionElement() {
/* 146 */                 if (InGame_ProvinceInfo.actionUnrest(this.id)) {
/* 147 */                   Game.menuManager.rebuildInGame_Revolutions_SavePos();
/*     */                 }
/*     */               }
/*     */ 
/*     */               
/*     */               public void actionElementPPM() {
/* 153 */                 Game.mapCoords.centerToProvinceID(this.id);
/*     */               }
/*     */             });
/* 156 */         ((MenuElement)menuElements.get(menuElements.size() - 1)).setCurrent(((Integer)revolution.get(i)).intValue()); menuElements.add(new InGame_Revolutions$6(this, "", menuWidth - paddingLeft, buttonY, CFG.BUTTON_WIDTH, CFG.BUTTON_HEIGHT3, CFG.FONT_BOLD_SMALL)); ((MenuElement)menuElements.get(menuElements.size() - 1)).setCurrent(((Integer)revolution.get(i)).intValue());
/*     */         
/* 158 */         buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */       } 
/*     */     } else {
/*     */       
/* 162 */       menuElements.add(new Text_StaticBG(Game.lang.get("None"), CFG.FONT_REGULAR, -1, paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.BUTTON_HEIGHT)
/*     */           {
/*     */             public void actionElement() {
/* 165 */               Game.menuManager.setVisibleInGame_PopUp(false);
/*     */             }
/*     */           });
/* 168 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     } 
/*     */     
/* 171 */     int tMenuHeight = Math.min(buttonY, CFG.GAME_HEIGHT - menuY - CFG.PADDING * 2);
/*     */     
/* 173 */     menuElements.add(new Empty(0, 0, menuWidth, Math.max(buttonY, tMenuHeight)));
/*     */     
/* 175 */     initMenu((MenuTitle)new MenuTitleIMG(Game.lang.get("Mutluluk"), true, false, Images.title500)
/*     */         {
/*     */           public long getTime() {
/* 178 */             return InGame_Revolutions.lTime; }
/*     */         }menuX, menuY, menuWidth, tMenuHeight, menuElements, false, true);
/*     */     HappinessMapView.enable();
/*     */     setWidth(getWidth() + CFG.BUTTON_WIDTH);
/* 182 */     this.drawScrollPositionAlways = false;
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 187 */     if (lTime + 60L >= CFG.currentTimeMillis) {
/* 188 */       iTranslateX = iTranslateX - CFG.BUTTON_WIDTH + (int)(CFG.BUTTON_WIDTH * (float)(CFG.currentTimeMillis - lTime) / 60.0F);
/*     */     }
/*     */     
/* 191 */     Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() - getTitle().getHeight() + iTranslateY, getWidth(), getHeight() + getTitle().getHeight() + CFG.PADDING);
/* 192 */     Renderer.drawMenusBox(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight() + CFG.PADDING, false, Images.insideTop500, Images.insideBot500);
/* 193 */     ImageManager.getImage(Images.civInfoOver).draw2(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), Math.min(getHeight(), ImageManager.getImage(Images.civInfoOver).getHeight()));
/*     */     
/* 195 */     oSB.setColor(Color.WHITE);
/*     */     
/* 197 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setVisible(boolean visible) {
/* 202 */     super.setVisible(visible);
/* 203 */     lTime = CFG.currentTimeMillis;
/*     */   }
/*     */ }


/* Location:              C:\Users\User\Desktop\privateleague\test74_multiplayer_ready_meeting_gold_20260612.jar!\aoc\kingdoms\lukasz\menusInGame\InGame_Revolutions.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */