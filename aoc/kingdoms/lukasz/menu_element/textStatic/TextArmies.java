/*     */ package aoc.kingdoms.lukasz.menu_element.textStatic;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.map.province.ProvinceTouchExtraAction;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.Button;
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
/*     */ public class TextArmies
/*     */   extends Button
/*     */ {
/*     */   public String key;
/*     */   public int iProvinceID;
/*     */   public int iCivID;
/*     */   public String sArmy;
/*     */   public int iArmyWidth;
/*     */   public int maxArmyPosX;
/*     */   
/*     */   public TextArmies(String sText, String sArmy, int nPosX, int nPosY, int nWidth, int nHeight, String key, int iCivID, int iProvinceID, int maxArmyPosX) {
/*  36 */     init(sText, CFG.FONT_REGULAR_SMALL, -1, nPosX, nPosY, nWidth, nHeight, true, true, false, false);
/*     */     
/*  38 */     this.sArmy = sArmy;
/*     */     
/*  40 */     Renderer.glyphLayout.setText(Renderer.fontMain.get(this.fontID), sArmy);
/*  41 */     this.iArmyWidth = (int)Renderer.glyphLayout.width;
/*     */     
/*  43 */     this.key = key;
/*  44 */     this.iProvinceID = iProvinceID;
/*  45 */     this.iCivID = iCivID;
/*  46 */     this.maxArmyPosX = maxArmyPosX;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void drawButtonBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {}
/*     */ 
/*     */   
/*     */   protected void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/*  54 */     oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, 0.5F));
/*  55 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), 1.0F);
/*     */     
/*  57 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 0.75F));
/*  58 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight());
/*     */     
/*  60 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 0.75F));
/*  61 */     Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight());
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  66 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_BG_BLUE.r, Colors.COLOR_GRADIENT_BG_BLUE.g, Colors.COLOR_GRADIENT_BG_BLUE.b, 0.2F));
/*  67 */     ImageManager.getImage(Images.gradientVertical).draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), CFG.PADDING);
/*  68 */     ImageManager.getImage(Images.gradientVertical).draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - CFG.PADDING + iTranslateY, getWidth(), CFG.PADDING, false, true);
/*     */     
/*  70 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_BG_BLUE.r, Colors.COLOR_GRADIENT_BG_BLUE.g, Colors.COLOR_GRADIENT_BG_BLUE.b, 0.7F));
/*  71 */     Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), CFG.PADDING, false, true);
/*  72 */     Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - CFG.PADDING + iTranslateY, getWidth(), CFG.PADDING);
/*     */ 
/*     */     
/*  75 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.3F));
/*  76 */     Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() + iTranslateY, getWidth(), CFG.PADDING, false, true);
/*  77 */     oSB.setColor(Color.WHITE);
/*     */     
/*  79 */     Renderer.drawText(oSB, this.fontID, getTextToDraw(), getPosX() + CFG.PADDING * 2 + iTranslateX, getPosY() + getHeight() / 2 - getTextHeight() / 2 + iTranslateY, getColor(isActive));
/*     */     
/*  81 */     Renderer.drawText(oSB, this.fontID, this.sArmy, getPosX() + Math.min(this.maxArmyPosX, getWidth()) - this.iArmyWidth - CFG.PADDING * 2 + iTranslateX, getPosY() + getHeight() / 2 - getTextHeight() / 2 + iTranslateY, getColor(isActive));
/*     */   }
/*     */   
/*     */   protected Color getColor(boolean isActive) {
/*  85 */     if (isActive) {
/*  86 */       return Colors.BUTTON_TEXT_ACTIVE;
/*     */     }
/*  88 */     if (getIsHovered()) {
/*  89 */       return Colors.BUTTON_TEXT_HOVERED;
/*     */     }
/*     */     
/*  92 */     return getClickable() ? Colors.BUTTON_TEXT : Colors.BUTTON_TEXT_DISABLED;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getCurrent() {
/*  97 */     return this.iProvinceID;
/*     */   }
/*     */ 
/*     */   
/*     */   public void actionElement() {
/* 102 */     int nArmyID = Game.getProvince(this.iProvinceID).getArmyKeyID(this.key);
/*     */     
/* 104 */     if (nArmyID < 0) {
/* 105 */       for (int i = 0; i < Game.getProvincesSize(); i++) {
/* 106 */         int outID = Game.getProvince(i).getArmyKeyID(this.key, this.iCivID);
/*     */         
/* 108 */         if (outID >= 0) {
/* 109 */           this.iProvinceID = i;
/* 110 */           nArmyID = outID;
/*     */           
/*     */           break;
/*     */         } 
/*     */       } 
/*     */     }
/* 116 */     if (nArmyID >= 0) {
/* 117 */       if (Game.activeArmySize == 1 && ((Game.HoveredArmy)Game.activeArmy.get(0)).key.equals((Game.getProvince(this.iProvinceID).getArmy(nArmyID)).key)) {
/* 118 */         Game.mapCoords.centerToProvinceID(this.iProvinceID);
/*     */ 
/*     */       
/*     */       }
/*     */       else {
/*     */ 
/*     */         
/* 125 */         Game.clearActiveArmy();
/*     */         
/* 127 */         Game.HoveredArmy nHA = new Game.HoveredArmy();
/*     */         
/* 129 */         nHA.key = (Game.getProvince(this.iProvinceID).getArmy(nArmyID)).key;
/* 130 */         nHA.iCivID = (Game.getProvince(this.iProvinceID).getArmy(nArmyID)).civID;
/* 131 */         nHA.iProvinceID = this.iProvinceID;
/* 132 */         nHA.iArmyID = nArmyID;
/*     */         
/* 134 */         Game.addActiveArmy(nHA);
/* 135 */         ProvinceTouchExtraAction.actionUp_SetActiveArmy();
/*     */       } 
/*     */       
/* 138 */       if (Game.menuManager.getVisibleInGame_Generals()) {
/* 139 */         Game.menuManager.setVisibleInGame_Generals(false);
/*     */       }
/*     */       
/* 142 */       if (Game.menuManager.getVisibleInGame_GeneralRecruit()) {
/* 143 */         Game.menuManager.setVisibleInGame_GeneralRecruit(false);
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void buildElementHover() {
/* 150 */     List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 151 */     List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */     
/* 153 */     nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("SelectArmy"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 154 */     nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Game_Calendar.IMG_MANPOWER, CFG.PADDING, 0));
/* 155 */     nElements.add(new MenuElement_HoverElement(nData));
/* 156 */     nData.clear();
/*     */     
/* 158 */     this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\textStatic\TextArmies.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */