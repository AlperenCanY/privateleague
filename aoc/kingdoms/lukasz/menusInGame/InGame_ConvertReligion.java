/*     */ package aoc.kingdoms.lukasz.menusInGame;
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
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonGame;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonReligion2;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonStatsBudget;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ReligionTitle;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ public class InGame_ConvertReligion
/*     */   extends Menu
/*     */ {
/*     */   protected static final int ANIMATION_TIME = 60;
/*  33 */   public static long lTime = 0L;
/*     */   
/*  35 */   public static int iProvinceID = 0;
/*     */   
/*     */   public InGame_ConvertReligion() {
/*  38 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  40 */     int paddingLeft = CFG.PADDING * 2 + Images.boxTitleBORDERWIDTH;
/*  41 */     int titleHeight = ImageManager.getImage(Images.title500).getHeight();
/*     */     
/*  43 */     int menuWidth = ImageManager.getImage(Images.title500).getWidth();
/*     */     
/*  45 */     int menuX = CFG.BUTTON_WIDTH + Renderer.boxBGExtraY + CFG.PADDING;
/*  46 */     int menuY = ImageManager.getImage(Images.topStats).getHeight() + CFG.PADDING * 2 + ImageManager.getImage(Images.title500).getHeight();
/*     */     
/*  48 */     int buttonY = CFG.PADDING * 2;
/*  49 */     int buttonX = Images.boxTitleBORDERWIDTH;
/*     */     
/*  51 */     int tIconMaxW = ImageManager.getImage(Images.gold).getWidth() + CFG.PADDING * 4 + CFG.PADDING / 2;
/*  52 */     int tButtonH = CFG.TEXT_HEIGHT + CFG.PADDING * 4;
/*     */     
/*  54 */     menuElements.add(new ButtonReligion2(Game.getProvince(iProvinceID).getReligion(), paddingLeft, buttonY, (menuWidth - paddingLeft * 2 - CFG.PADDING) / 2, CFG.BUTTON_HEIGHT + CFG.BUTTON_HEIGHT / 4));
/*  55 */     menuElements.add(new ButtonReligion2(Game.getCiv(Game.player.iCivID).getReligionID(), paddingLeft + (menuWidth - paddingLeft * 2 - CFG.PADDING) / 2 + CFG.PADDING, buttonY, (menuWidth - paddingLeft * 2 - CFG.PADDING) / 2, CFG.BUTTON_HEIGHT + CFG.BUTTON_HEIGHT / 4));
/*  56 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/*  58 */     menuElements.add(new ButtonStatsBudget(Game.lang.get("Cost") + ": " + Game.religionManager.getReligionConversionCost(iProvinceID), Images.gold, paddingLeft, buttonY, menuWidth - paddingLeft * 2, tButtonH, tIconMaxW, false));
/*  59 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/*  61 */     menuElements.add(new ButtonStatsBudget(Game.lang.get("ReligionConversionTime") + ": " + Game.lang.get("XDays", Game.religionManager.getReligionConversionTime(iProvinceID)), Images.time, paddingLeft, buttonY, menuWidth - paddingLeft * 2, tButtonH, tIconMaxW, false));
/*  62 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING * 2;
/*     */     
/*  64 */     menuElements.add(new ButtonGame(Game.lang.get("Cancel"), CFG.FONT_REGULAR, -1, paddingLeft, buttonY, (menuWidth - paddingLeft * 2 - CFG.PADDING) / 2, true)
/*     */         {
/*     */           public void actionElement() {
/*  67 */             Game.menuManager.setVisibleInGame_PopUp(false);
/*     */           }
/*     */         });
/*  70 */     menuElements.add(new ButtonGame(Game.lang.get("Confirm"), CFG.FONT_REGULAR, -1, paddingLeft + CFG.PADDING + (menuWidth - paddingLeft * 2 - CFG.PADDING) / 2, buttonY, (menuWidth - paddingLeft * 2 - CFG.PADDING) / 2, true)
/*     */         {
/*     */           public void actionElement() {
/*  73 */             InGame_ConvertReligion.confirm();
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/*  78 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  79 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/*  81 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("ConvertReligion"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/*  82 */             nElements.add(new MenuElement_HoverElement(nData));
/*  83 */             nData.clear();
/*     */             
/*  85 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Religion") + ": ", CFG.FONT_BOLD));
/*  86 */             nData.add(new MenuElement_HoverElement_Type_TextTitle("" + (Game.religionManager.getReligion(Game.getCiv(Game.player.iCivID).getReligionID())).Name, CFG.FONT_BOLD, Colors.HOVER_GOLD));
/*  87 */             nData.add(new MenuElement_HoverElement_Type_ReligionTitle(Game.getCiv(Game.player.iCivID).getReligionID(), CFG.PADDING, 0));
/*  88 */             nElements.add(new MenuElement_HoverElement(nData));
/*  89 */             nData.clear();
/*     */             
/*  91 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/*  94 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */ 
/*     */     
/*  97 */     buttonY = 0;
/*     */     
/*  99 */     for (int i = 0, iSize = menuElements.size(); i < iSize; i++) {
/* 100 */       if (buttonY < ((MenuElement)menuElements.get(i)).getPosY() + ((MenuElement)menuElements.get(i)).getHeight() + CFG.PADDING * 2) {
/* 101 */         buttonY = ((MenuElement)menuElements.get(i)).getPosY() + ((MenuElement)menuElements.get(i)).getHeight() + CFG.PADDING * 2;
/*     */       }
/*     */     } 
/*     */     
/* 105 */     int tMenuHeight = Math.min(buttonY, CFG.GAME_HEIGHT - menuY - CFG.PADDING * 2);
/*     */     
/* 107 */     menuElements.add(new Empty(0, 0, menuWidth, Math.max(buttonY, tMenuHeight)));
/*     */     
/* 109 */     initMenu((MenuTitle)new MenuTitleIMG_DoubleText(Game.lang.get("ConvertReligion"), Game.getProvince(iProvinceID).getProvinceName(), true, false, Images.title500)
/*     */         {
/*     */           public long getTime() {
/* 112 */             return InGame_ConvertReligion.lTime;
/*     */           }
/*     */         }CFG.GAME_WIDTH / 2 - menuWidth / 2, CFG.GAME_HEIGHT / 4, menuWidth, tMenuHeight, menuElements, false, true);
/*     */     
/* 116 */     this.drawScrollPositionAlways = false;
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 121 */     if (lTime + 60L >= CFG.currentTimeMillis) {
/* 122 */       iTranslateY = iTranslateY - CFG.BUTTON_HEIGHT + (int)(CFG.BUTTON_HEIGHT * (float)(CFG.currentTimeMillis - lTime) / 60.0F);
/*     */     }
/*     */     
/* 125 */     Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() - getTitle().getHeight() + iTranslateY, getWidth(), getHeight() + getTitle().getHeight() + CFG.PADDING);
/* 126 */     Renderer.drawMenusBox(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight() + CFG.PADDING, false, Images.insideTop500, Images.insideBot500);
/*     */ 
/*     */     
/* 129 */     oSB.setColor(Colors.COLOR_GRADIENT);
/* 130 */     Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), false, true);
/* 131 */     oSB.setColor(Color.WHITE);
/*     */     
/* 133 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setVisible(boolean visible) {
/* 138 */     super.setVisible(visible);
/* 139 */     lTime = CFG.currentTimeMillis;
/*     */   }
/*     */   
/*     */   public static final void confirm() {
/* 143 */     if ((Game.getCiv(Game.player.iCivID)).fGold < Game.religionManager.getReligionConversionCost(iProvinceID)) {
/* 144 */       Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientGold") + ": ", "" + CFG.getPrecision2(Game.religionManager.getReligionConversionCost(iProvinceID), 10), Images.gold);
/*     */       
/*     */       return;
/*     */     } 
/* 148 */     Game.getProvince(iProvinceID).addReligionConversion();
/* 149 */     Game.menuManager.setVisibleInGame_PopUp(false);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusInGame\InGame_ConvertReligion.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */