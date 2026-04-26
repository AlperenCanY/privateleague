/*     */ package aoc.kingdoms.lukasz.menu_element.textStatic;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.Button;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Flag;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Image;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Line;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ public class TextFlags
/*     */   extends Button
/*     */ {
/*  26 */   public List<Integer> lCivID = new ArrayList<>();
/*  27 */   public int iCivsSize = 0;
/*     */   public int flagWidth;
/*     */   public int flagHeight;
/*     */   
/*     */   public TextFlags(String sText, List<Integer> tCivs, int nPosX, int nPosY, int nWidth, int nHeight) {
/*  32 */     init(sText, CFG.FONT_REGULAR_SMALL, -1, nPosX, nPosY, nWidth, nHeight, true, true, false, false);
/*     */     
/*  34 */     this.lCivID = tCivs;
/*  35 */     this.iCivsSize = this.lCivID.size();
/*     */     
/*  37 */     this.flagWidth = (int)(CFG.CIV_FLAG_WIDTH * getImageScale());
/*  38 */     this.flagHeight = (int)(CFG.CIV_FLAG_HEIGHT * getImageScale());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void drawButtonBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {}
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/*  51 */     oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, 0.5F));
/*  52 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), 1.0F);
/*  53 */     oSB.setColor(Color.WHITE);
/*     */     
/*  55 */     Renderer.drawText(oSB, this.fontID, getTextToDraw(), getPosX() + CFG.PADDING + iTranslateX, getPosY() + getHeight() / 2 - this.iTextHeight / 2 + iTranslateY, getColor(isActive));
/*     */     
/*  57 */     for (int i = 0; i < this.iCivsSize; i++) {
/*  58 */       if (getPosX() + (this.flagWidth + CFG.PADDING) * i + CFG.PADDING * 2 + getTextWidth() + this.flagWidth + 2 < getWidth()) {
/*     */         try {
/*  60 */           if (((Integer)this.lCivID.get(i)).intValue() >= 0) {
/*  61 */             Game.getCiv(((Integer)this.lCivID.get(i)).intValue()).getFlag().draw(oSB, getPosX() + (this.flagWidth + CFG.PADDING) * i + CFG.PADDING * 2 + getTextWidth() + iTranslateX, getPosY() + getHeight() / 2 - (int)(CFG.CIV_FLAG_HEIGHT * getImageScale() / 2.0F) + iTranslateY, this.flagWidth, this.flagHeight);
/*     */           } else {
/*     */             
/*  64 */             ImageManager.getImage(Images.rebelsFlag).draw(oSB, getPosX() + (this.flagWidth + CFG.PADDING) * i + CFG.PADDING * 2 + getTextWidth() + iTranslateX, getPosY() + getHeight() / 2 - (int)(CFG.CIV_FLAG_HEIGHT * getImageScale() / 2.0F) + iTranslateY, this.flagWidth, this.flagHeight);
/*     */           
/*     */           }
/*     */         
/*     */         }
/*  69 */         catch (IndexOutOfBoundsException e) {
/*  70 */           ImageManager.getImage(Images.randomCivilizationFlag).draw(oSB, getPosX() + (this.flagWidth + CFG.PADDING) * i + CFG.PADDING * 2 + getTextWidth() + iTranslateX, getPosY() + getHeight() / 2 - (int)(CFG.CIV_FLAG_HEIGHT * getImageScale() / 2.0F) + iTranslateY, this.flagWidth, this.flagHeight);
/*     */         } 
/*  72 */         ImageManager.getImage(Images.flag_rect).draw(oSB, getPosX() + (this.flagWidth + CFG.PADDING) * i + CFG.PADDING * 2 + getTextWidth() + iTranslateX, getPosY() + getHeight() / 2 - (int)(CFG.CIV_FLAG_HEIGHT * getImageScale() / 2.0F) + iTranslateY, this.flagWidth, this.flagHeight);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected Color getColor(boolean isActive) {
/*  80 */     return Colors.getColorTopStatsHover(isActive, getIsHovered());
/*     */   }
/*     */   
/*     */   private final float getImageScale() {
/*  84 */     return CFG.TEXT_HEIGHT / CFG.CIV_FLAG_HEIGHT;
/*     */   }
/*     */ 
/*     */   
/*     */   public void buildElementHover() {
/*  89 */     List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  90 */     List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */     
/*  92 */     nData.add(new MenuElement_HoverElement_Type_Text(getText(), Colors.HOVER_GOLD)); int i;
/*  93 */     for (i = 0; i < this.lCivID.size(); i++) {
/*  94 */       if (((Integer)this.lCivID.get(i)).intValue() < 0) {
/*  95 */         nData.add(new MenuElement_HoverElement_Type_Image(Images.rebelsFlag, CFG.PADDING, 0));
/*     */       } else {
/*  97 */         nData.add(new MenuElement_HoverElement_Type_Flag(((Integer)this.lCivID.get(i)).intValue(), CFG.PADDING, 0));
/*     */       } 
/*     */     } 
/* 100 */     nElements.add(new MenuElement_HoverElement(nData));
/* 101 */     nData.clear();
/*     */     
/* 103 */     nData.add(new MenuElement_HoverElement_Type_Line());
/* 104 */     nElements.add(new MenuElement_HoverElement(nData));
/* 105 */     nData.clear();
/*     */     
/* 107 */     for (i = 0; i < this.lCivID.size(); i++) {
/* 108 */       if (((Integer)this.lCivID.get(i)).intValue() < 0) {
/* 109 */         nData.add(new MenuElement_HoverElement_Type_Image(Images.rebelsFlag, 0, CFG.PADDING));
/* 110 */         nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Rebels")));
/*     */       } else {
/*     */         
/* 113 */         nData.add(new MenuElement_HoverElement_Type_Flag(((Integer)this.lCivID.get(i)).intValue(), 0, CFG.PADDING));
/* 114 */         nData.add(new MenuElement_HoverElement_Type_Text(Game.getCiv(((Integer)this.lCivID.get(i)).intValue()).getCivName()));
/*     */       } 
/*     */       
/* 117 */       nElements.add(new MenuElement_HoverElement(nData));
/* 118 */       nData.clear();
/*     */     } 
/*     */     
/* 121 */     this.menuElementHover = new MenuElement_Hover(nElements);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\textStatic\TextFlags.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */