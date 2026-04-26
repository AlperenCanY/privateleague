/*     */ package aoc.kingdoms.lukasz.menu_element.button;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.map.province.ProvinceBorderManager;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ButtonFlag2_CivName_Random
/*     */   extends Button
/*     */ {
/*     */   public ButtonFlag2_CivName_Random(int iPosX, int iPosY, boolean isClickable) {
/*  34 */     init(Game.lang.get("Random"), CFG.FONT_REGULAR_SMALL, -1, iPosX, iPosY, Math.max(CFG.BUTTON_WIDTH, ImageManager.getImage(Images.flagOverDefault).getHeight()), ImageManager.getImage(Images.flagOverDefault).getHeight() + CFG.TEXT_HEIGHT + CFG.PADDING * 2, isClickable, true, false, false);
/*     */     
/*  36 */     int tWMax = 0;
/*  37 */     while (this.iTextWidth >= getWidth() - ((this.iTextPositionX > 0) ? this.iTextPositionX : 0) - CFG.PADDING && getText().length() > 5 && ++tWMax < 100) {
/*  38 */       setText(getText().substring(0, Math.max(1, getText().length() - 3)) + ".");
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void drawButtonBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/*     */     int nY, nH;
/*  47 */     if (getIsHovered() || isActive) {
/*  48 */       nY = getPosY();
/*  49 */       nH = getHeight();
/*     */     } else {
/*     */       
/*  52 */       nY = getPosY() + CFG.TEXT_HEIGHT + CFG.PADDING * 2;
/*  53 */       nH = getHeight() - CFG.TEXT_HEIGHT - CFG.PADDING * 2;
/*     */     } 
/*     */     
/*  56 */     oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, getBoxAlpha(getClickable(), getIsHovered(), isActive)));
/*  57 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + iTranslateX, nY + iTranslateY, getWidth(), nH, 1.0F);
/*  58 */     oSB.setColor(Color.WHITE);
/*     */     
/*  60 */     ImageManager.getImage(Images.dice).draw(oSB, 
/*  61 */         getPosX() + iTranslateX + (getWidth() - ImageManager.getImage(Images.dice).getWidth()) / 2, nY + iTranslateY + (
/*  62 */         ImageManager.getImage(Images.flagOverDefault).getHeight() - ImageManager.getImage(Images.dice).getHeight()) / 2);
/*     */     
/*  64 */     if (getIsHovered() || isActive) {
/*  65 */       Renderer.drawText(oSB, this.fontID, this.sText, getPosX() + this.textPosition.getTextPosition() + iTranslateX, getPosY() + ImageManager.getImage(Images.flagOverDefault).getHeight() + (CFG.TEXT_HEIGHT + CFG.PADDING * 2) / 2 - getTextHeight() / 2 + iTranslateY, getColor(isActive));
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   protected void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {}
/*     */   
/*     */   public static final float getBoxAlpha(boolean clickable, boolean isHovered, boolean isActive) {
/*  73 */     return clickable ? (isActive ? 0.85F : (isHovered ? 0.7F : 0.5F)) : 0.2F;
/*     */   }
/*     */ 
/*     */   
/*     */   public void buildElementHover() {
/*  78 */     List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  79 */     List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */     
/*  81 */     nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("RandomCivilization"), Colors.HOVER_GOLD));
/*  82 */     nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.dice, CFG.PADDING, 0));
/*  83 */     nElements.add(new MenuElement_HoverElement(nData));
/*  84 */     nData.clear();
/*     */     
/*  86 */     this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */   }
/*     */ 
/*     */   
/*     */   public void actionElement() {
/*     */     try {
/*  92 */       List<Integer> civs = new ArrayList<>();
/*     */       
/*  94 */       for (int i = 0; i < Game.getCivsSize(); i++) {
/*  95 */         if (Game.getCiv(i).getNumOfProvinces() > 0) {
/*  96 */           civs.add(Integer.valueOf(i));
/*     */         }
/*     */       } 
/*     */       
/* 100 */       if (!civs.isEmpty()) {
/* 101 */         int civID = ((Integer)civs.get(Game.oR.nextInt(civs.size()))).intValue();
/*     */         
/* 103 */         if (Game.player.iCivID != civID) {
/* 104 */           Game.player.iCivID = civID;
/*     */           
/* 106 */           Game.menuManager.rebuildNewGameCiv();
/*     */           
/* 108 */           if (Game.getCiv(Game.player.iCivID).getCapitalProvinceID() >= 0) {
/* 109 */             Game.mapCoords.centerToProvinceID(Game.getCiv(Game.player.iCivID).getCapitalProvinceID());
/*     */             
/* 111 */             Game.setActiveProvinceID(Game.getCiv(Game.player.iCivID).getCapitalProvinceID());
/* 112 */             ProvinceBorderManager.action.setProvinceID(Game.iActiveProvince);
/*     */             
/* 114 */             Game.menuManager.addToastGold(Game.getCiv(Game.player.iCivID).getCivName(), Images.dice);
/*     */           } 
/*     */         } 
/*     */       } 
/* 118 */     } catch (Exception ex) {
/* 119 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\button\ButtonFlag2_CivName_Random.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */