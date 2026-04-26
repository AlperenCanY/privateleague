/*     */ package aoc.kingdoms.lukasz.menu_element.textStatic;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.events.EventsManager;
/*     */ import aoc.kingdoms.lukasz.events.triggers.EventTrigger;
/*     */ import aoc.kingdoms.lukasz.events.triggers.EventTrigger_Value;
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Image;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Line;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text_Desc;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Title;
/*     */ import aoc.kingdoms.lukasz.textures.Image;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ public class Text_StaticBG_Mission
/*     */   extends Text_StaticBG_ID {
/*  27 */   public int missionImage = 0;
/*     */   
/*  29 */   public int eventType = 0;
/*     */   
/*     */   public Text_StaticBG_Mission(String sText, int fontID, int iTextPositionX, int iPosX, int iPosY, int iWidth, int eventType, int id, int missionImage) {
/*  32 */     super(sText, fontID, iTextPositionX, iPosX, iPosY, iWidth, ((Image)EventsManager.missionImages.get(missionImage)).getHeight(), id);
/*     */     
/*  34 */     this.eventType = eventType;
/*  35 */     this.missionImage = missionImage;
/*     */   }
/*     */   
/*     */   public void drawBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {
/*  39 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_BG_BLUE.r, Colors.COLOR_GRADIENT_BG_BLUE.g, Colors.COLOR_GRADIENT_BG_BLUE.b, 0.5F));
/*  40 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), 1.0F);
/*  41 */     oSB.setColor(Color.WHITE);
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {
/*  46 */     drawBG(oSB, iTranslateX, iTranslateY, isActive, scrollableY);
/*     */     
/*  48 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_BG_BLUE.r, Colors.COLOR_GRADIENT_BG_BLUE.g, Colors.COLOR_GRADIENT_BG_BLUE.b, (getIsHovered() || isActive) ? 0.65F : 0.35F));
/*  49 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), 1.0F);
/*  50 */     oSB.setColor(Color.WHITE);
/*     */     
/*  52 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 0.3F));
/*  53 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight());
/*     */     
/*  55 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 0.35F));
/*  56 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight());
/*     */     
/*  58 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 0.3F));
/*  59 */     Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight());
/*     */ 
/*     */     
/*  62 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.25F));
/*  63 */     Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), CFG.PADDING * 2, false, true);
/*  64 */     Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - CFG.PADDING * 2 + iTranslateY, getWidth(), CFG.PADDING * 2);
/*     */     
/*     */     try {
/*  67 */       oSB.setColor(Color.WHITE);
/*     */       
/*  69 */       ((Image)EventsManager.missionImages.get(this.missionImage)).draw(oSB, getPosX() + getWidth() - ((Image)EventsManager.missionImages.get(this.missionImage)).getWidth() + iTranslateX, getPosY() + iTranslateY);
/*  70 */     } catch (Exception ex) {
/*  71 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */     
/*  74 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.25F));
/*  75 */     Renderer.drawBox(oSB, Images.statsRectBGBorder, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), 1.0F);
/*     */     
/*  77 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.5F));
/*  78 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - 1 + iTranslateY, getWidth(), 1);
/*  79 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), 1);
/*     */     
/*  81 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 0.85F));
/*  82 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - 2 + iTranslateY, getWidth(), 1);
/*  83 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + 1 + iTranslateY, getWidth(), 1);
/*     */ 
/*     */     
/*  86 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.55F));
/*  87 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - 1 + iTranslateY, getWidth(), 1);
/*  88 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), 1);
/*     */     
/*  90 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 0.9F));
/*  91 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - 2 + iTranslateY, getWidth(), 1);
/*  92 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + 1 + iTranslateY, getWidth(), 1);
/*     */     
/*  94 */     oSB.setColor(Color.WHITE);
/*     */     
/*  96 */     Renderer.drawTextWithShadow(oSB, this.fontID, this.sText, getPosX() + this.textPosition.getTextPosition() + iTranslateX, getPosY() + (getHeight() - CFG.TEXT_HEIGHT) / 2 + iTranslateY, getColor(isActive));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected Color getColor(boolean isActive) {
/* 102 */     return Colors.getColorTopStats4(isActive, getIsHovered());
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void buildElementHover() {
/* 108 */     List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 109 */     List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */     
/* 111 */     nData.add(new MenuElement_HoverElement_Type_Title(Images.missions, "", getText(), Colors.HOVER_GOLD, Game.lang.get("Mission"), "", Colors.HOVER_RIGHT));
/* 112 */     nElements.add(new MenuElement_HoverElement(nData));
/* 113 */     nData.clear();
/*     */     
/* 115 */     String sInner = "- ";
/*     */     
/* 117 */     boolean addType = true;
/*     */     
/* 119 */     if ((EventsManager.getActiveEvent(this.id, this.eventType)).mission_desc.length() > 0) {
/* 120 */       nData.add(new MenuElement_HoverElement_Type_Text_Desc(Game.lang.get((EventsManager.getActiveEvent(this.id, this.eventType)).mission_desc), CFG.FONT_REGULAR_SMALL, Colors.HOVER_LEFT2));
/* 121 */       nElements.add(new MenuElement_HoverElement(nData));
/* 122 */       nData.clear();
/*     */       
/* 124 */       nData.add(new MenuElement_HoverElement_Type_Line());
/* 125 */       nElements.add(new MenuElement_HoverElement(nData));
/* 126 */       nData.clear();
/*     */     } 
/*     */     
/*     */     try {
/*     */       int i;
/* 131 */       for (i = 0; i < (EventsManager.getActiveEvent(this.id, this.eventType)).triggersAnd.size(); i++) {
/* 132 */         int j; for (j = 0; j < ((EventTrigger)(EventsManager.getActiveEvent(this.id, this.eventType)).triggersAnd.get(i)).triggersAnd.size(); j++) {
/* 133 */           if (((EventTrigger_Value)((EventTrigger)(EventsManager.getActiveEvent(this.id, this.eventType)).triggersAnd.get(i)).triggersAnd.get(j)).getText().length() > 0) {
/* 134 */             if (addType) {
/* 135 */               addType = false;
/*     */             }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */             
/* 142 */             nData.add(new MenuElement_HoverElement_Type_Text(sInner + ((EventTrigger_Value)((EventTrigger)(EventsManager.getActiveEvent(this.id, this.eventType)).triggersAnd.get(i)).triggersAnd.get(j)).getText(), CFG.FONT_REGULAR_SMALL));
/* 143 */             nData.add(new MenuElement_HoverElement_Type_Text("" + ((EventTrigger_Value)((EventTrigger)(EventsManager.getActiveEvent(this.id, this.eventType)).triggersAnd.get(i)).triggersAnd.get(j)).getText2(), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 144 */             nData.add(new MenuElement_HoverElement_Type_Text("" + ((EventTrigger_Value)((EventTrigger)(EventsManager.getActiveEvent(this.id, this.eventType)).triggersAnd.get(i)).triggersAnd.get(j)).getText3(), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT2));
/*     */             
/* 146 */             if (((EventTrigger_Value)((EventTrigger)(EventsManager.getActiveEvent(this.id, this.eventType)).triggersAnd.get(i)).triggersAnd.get(j)).getImage() > 0) {
/* 147 */               nData.add(new MenuElement_HoverElement_Type_Image(((EventTrigger_Value)((EventTrigger)(EventsManager.getActiveEvent(this.id, this.eventType)).triggersAnd.get(i)).triggersAnd.get(j)).getImage(), CFG.PADDING, 0));
/*     */             }
/* 149 */             nData.add(new MenuElement_HoverElement_Type_Text(" (" + Game.lang.get("and") + ")", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/* 150 */             nElements.add(new MenuElement_HoverElement(nData));
/* 151 */             nData.clear();
/*     */           } 
/*     */         } 
/*     */         
/* 155 */         for (j = 0; j < ((EventTrigger)(EventsManager.getActiveEvent(this.id, this.eventType)).triggersAnd.get(i)).triggersOr.size(); j++) {
/* 156 */           if (((EventTrigger_Value)((EventTrigger)(EventsManager.getActiveEvent(this.id, this.eventType)).triggersAnd.get(i)).triggersOr.get(j)).getText().length() > 0) {
/* 157 */             if (addType) {
/* 158 */               addType = false;
/*     */             }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */             
/* 165 */             nData.add(new MenuElement_HoverElement_Type_Text(sInner + ((EventTrigger_Value)((EventTrigger)(EventsManager.getActiveEvent(this.id, this.eventType)).triggersAnd.get(i)).triggersOr.get(j)).getText(), CFG.FONT_REGULAR_SMALL));
/* 166 */             nData.add(new MenuElement_HoverElement_Type_Text("" + ((EventTrigger_Value)((EventTrigger)(EventsManager.getActiveEvent(this.id, this.eventType)).triggersAnd.get(i)).triggersOr.get(j)).getText2(), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 167 */             nData.add(new MenuElement_HoverElement_Type_Text("" + ((EventTrigger_Value)((EventTrigger)(EventsManager.getActiveEvent(this.id, this.eventType)).triggersAnd.get(i)).triggersOr.get(j)).getText3(), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT2));
/*     */             
/* 169 */             if (((EventTrigger_Value)((EventTrigger)(EventsManager.getActiveEvent(this.id, this.eventType)).triggersAnd.get(i)).triggersOr.get(j)).getImage() > 0) {
/* 170 */               nData.add(new MenuElement_HoverElement_Type_Image(((EventTrigger_Value)((EventTrigger)(EventsManager.getActiveEvent(this.id, this.eventType)).triggersAnd.get(i)).triggersOr.get(j)).getImage(), CFG.PADDING, 0));
/*     */             }
/* 172 */             nData.add(new MenuElement_HoverElement_Type_Text(" (" + Game.lang.get("or") + ")", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/* 173 */             nElements.add(new MenuElement_HoverElement(nData));
/* 174 */             nData.clear();
/*     */           } 
/*     */         } 
/*     */         
/* 178 */         for (j = 0; j < ((EventTrigger)(EventsManager.getActiveEvent(this.id, this.eventType)).triggersAnd.get(i)).triggersAndNot.size(); j++) {
/* 179 */           if (((EventTrigger_Value)((EventTrigger)(EventsManager.getActiveEvent(this.id, this.eventType)).triggersAnd.get(i)).triggersAndNot.get(j)).getText().length() > 0) {
/* 180 */             if (addType) {
/* 181 */               addType = false;
/*     */             }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */             
/* 188 */             nData.add(new MenuElement_HoverElement_Type_Text(sInner + ((EventTrigger_Value)((EventTrigger)(EventsManager.getActiveEvent(this.id, this.eventType)).triggersAnd.get(i)).triggersAndNot.get(j)).getText(), CFG.FONT_REGULAR_SMALL));
/* 189 */             nData.add(new MenuElement_HoverElement_Type_Text("" + ((EventTrigger_Value)((EventTrigger)(EventsManager.getActiveEvent(this.id, this.eventType)).triggersAnd.get(i)).triggersAndNot.get(j)).getText2(), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 190 */             nData.add(new MenuElement_HoverElement_Type_Text("" + ((EventTrigger_Value)((EventTrigger)(EventsManager.getActiveEvent(this.id, this.eventType)).triggersAnd.get(i)).triggersAndNot.get(j)).getText3(), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT2));
/*     */             
/* 192 */             if (((EventTrigger_Value)((EventTrigger)(EventsManager.getActiveEvent(this.id, this.eventType)).triggersAnd.get(i)).triggersAndNot.get(j)).getImage() > 0) {
/* 193 */               nData.add(new MenuElement_HoverElement_Type_Image(((EventTrigger_Value)((EventTrigger)(EventsManager.getActiveEvent(this.id, this.eventType)).triggersAnd.get(i)).triggersAndNot.get(j)).getImage(), CFG.PADDING, 0));
/*     */             }
/* 195 */             nData.add(new MenuElement_HoverElement_Type_Text(" (" + Game.lang.get("andNot") + ")", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/* 196 */             nElements.add(new MenuElement_HoverElement(nData));
/* 197 */             nData.clear();
/*     */           } 
/*     */         } 
/*     */         
/* 201 */         for (j = 0; j < ((EventTrigger)(EventsManager.getActiveEvent(this.id, this.eventType)).triggersAnd.get(i)).triggersOrNot.size(); j++) {
/* 202 */           if (((EventTrigger_Value)((EventTrigger)(EventsManager.getActiveEvent(this.id, this.eventType)).triggersAnd.get(i)).triggersOrNot.get(j)).getText().length() > 0) {
/* 203 */             if (addType) {
/* 204 */               addType = false;
/*     */             }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */             
/* 211 */             nData.add(new MenuElement_HoverElement_Type_Text(sInner + ((EventTrigger_Value)((EventTrigger)(EventsManager.getActiveEvent(this.id, this.eventType)).triggersAnd.get(i)).triggersOrNot.get(j)).getText(), CFG.FONT_REGULAR_SMALL));
/* 212 */             nData.add(new MenuElement_HoverElement_Type_Text("" + ((EventTrigger_Value)((EventTrigger)(EventsManager.getActiveEvent(this.id, this.eventType)).triggersAnd.get(i)).triggersOrNot.get(j)).getText2(), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 213 */             nData.add(new MenuElement_HoverElement_Type_Text("" + ((EventTrigger_Value)((EventTrigger)(EventsManager.getActiveEvent(this.id, this.eventType)).triggersAnd.get(i)).triggersOrNot.get(j)).getText3(), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT2));
/*     */             
/* 215 */             if (((EventTrigger_Value)((EventTrigger)(EventsManager.getActiveEvent(this.id, this.eventType)).triggersAnd.get(i)).triggersOrNot.get(j)).getImage() > 0) {
/* 216 */               nData.add(new MenuElement_HoverElement_Type_Image(((EventTrigger_Value)((EventTrigger)(EventsManager.getActiveEvent(this.id, this.eventType)).triggersAnd.get(i)).triggersOrNot.get(j)).getImage(), CFG.PADDING, 0));
/*     */             }
/* 218 */             nData.add(new MenuElement_HoverElement_Type_Text(" (" + Game.lang.get("orNot") + ")", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/* 219 */             nElements.add(new MenuElement_HoverElement(nData));
/* 220 */             nData.clear();
/*     */           } 
/*     */         } 
/*     */       } 
/*     */       
/* 225 */       addType = true;
/* 226 */       for (i = 0; i < (EventsManager.getActiveEvent(this.id, this.eventType)).triggersAndNot.size(); i++) {
/* 227 */         int j; for (j = 0; j < ((EventTrigger)(EventsManager.getActiveEvent(this.id, this.eventType)).triggersAndNot.get(i)).triggersAnd.size(); j++) {
/* 228 */           if (((EventTrigger_Value)((EventTrigger)(EventsManager.getActiveEvent(this.id, this.eventType)).triggersAndNot.get(i)).triggersAnd.get(j)).getText().length() > 0) {
/* 229 */             if (addType) {
/* 230 */               addType = false;
/*     */               
/* 232 */               nData.add(new MenuElement_HoverElement_Type_Text("" + Game.lang.get("andNot"), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/* 233 */               nElements.add(new MenuElement_HoverElement(nData));
/* 234 */               nData.clear();
/*     */             } 
/*     */             
/* 237 */             nData.add(new MenuElement_HoverElement_Type_Text(sInner + ((EventTrigger_Value)((EventTrigger)(EventsManager.getActiveEvent(this.id, this.eventType)).triggersAndNot.get(i)).triggersAnd.get(j)).getText(), CFG.FONT_REGULAR_SMALL));
/* 238 */             nData.add(new MenuElement_HoverElement_Type_Text("" + ((EventTrigger_Value)((EventTrigger)(EventsManager.getActiveEvent(this.id, this.eventType)).triggersAndNot.get(i)).triggersAnd.get(j)).getText2(), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 239 */             nData.add(new MenuElement_HoverElement_Type_Text("" + ((EventTrigger_Value)((EventTrigger)(EventsManager.getActiveEvent(this.id, this.eventType)).triggersAndNot.get(i)).triggersAnd.get(j)).getText3(), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT2));
/*     */             
/* 241 */             if (((EventTrigger_Value)((EventTrigger)(EventsManager.getActiveEvent(this.id, this.eventType)).triggersAndNot.get(i)).triggersAnd.get(j)).getImage() > 0) {
/* 242 */               nData.add(new MenuElement_HoverElement_Type_Image(((EventTrigger_Value)((EventTrigger)(EventsManager.getActiveEvent(this.id, this.eventType)).triggersAndNot.get(i)).triggersAnd.get(j)).getImage(), CFG.PADDING, 0));
/*     */             }
/* 244 */             nData.add(new MenuElement_HoverElement_Type_Text(" (" + Game.lang.get("and") + ")", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/* 245 */             nElements.add(new MenuElement_HoverElement(nData));
/* 246 */             nData.clear();
/*     */           } 
/*     */         } 
/*     */         
/* 250 */         for (j = 0; j < ((EventTrigger)(EventsManager.getActiveEvent(this.id, this.eventType)).triggersAndNot.get(i)).triggersOr.size(); j++) {
/* 251 */           if (((EventTrigger_Value)((EventTrigger)(EventsManager.getActiveEvent(this.id, this.eventType)).triggersAndNot.get(i)).triggersOr.get(j)).getText().length() > 0) {
/* 252 */             if (addType) {
/* 253 */               addType = false;
/*     */               
/* 255 */               nData.add(new MenuElement_HoverElement_Type_Text("" + Game.lang.get("andNot"), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/* 256 */               nElements.add(new MenuElement_HoverElement(nData));
/* 257 */               nData.clear();
/*     */             } 
/*     */             
/* 260 */             nData.add(new MenuElement_HoverElement_Type_Text(sInner + ((EventTrigger_Value)((EventTrigger)(EventsManager.getActiveEvent(this.id, this.eventType)).triggersAndNot.get(i)).triggersOr.get(j)).getText(), CFG.FONT_REGULAR_SMALL));
/* 261 */             nData.add(new MenuElement_HoverElement_Type_Text("" + ((EventTrigger_Value)((EventTrigger)(EventsManager.getActiveEvent(this.id, this.eventType)).triggersAndNot.get(i)).triggersOr.get(j)).getText2(), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 262 */             nData.add(new MenuElement_HoverElement_Type_Text("" + ((EventTrigger_Value)((EventTrigger)(EventsManager.getActiveEvent(this.id, this.eventType)).triggersAndNot.get(i)).triggersOr.get(j)).getText3(), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT2));
/*     */             
/* 264 */             if (((EventTrigger_Value)((EventTrigger)(EventsManager.getActiveEvent(this.id, this.eventType)).triggersAndNot.get(i)).triggersOr.get(j)).getImage() > 0) {
/* 265 */               nData.add(new MenuElement_HoverElement_Type_Image(((EventTrigger_Value)((EventTrigger)(EventsManager.getActiveEvent(this.id, this.eventType)).triggersAndNot.get(i)).triggersOr.get(j)).getImage(), CFG.PADDING, 0));
/*     */             }
/* 267 */             nData.add(new MenuElement_HoverElement_Type_Text(" (" + Game.lang.get("or") + ")", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/* 268 */             nElements.add(new MenuElement_HoverElement(nData));
/* 269 */             nData.clear();
/*     */           } 
/*     */         } 
/*     */         
/* 273 */         for (j = 0; j < ((EventTrigger)(EventsManager.getActiveEvent(this.id, this.eventType)).triggersAndNot.get(i)).triggersAndNot.size(); j++) {
/* 274 */           if (((EventTrigger_Value)((EventTrigger)(EventsManager.getActiveEvent(this.id, this.eventType)).triggersAndNot.get(i)).triggersAndNot.get(j)).getText().length() > 0) {
/* 275 */             if (addType) {
/* 276 */               addType = false;
/*     */               
/* 278 */               nData.add(new MenuElement_HoverElement_Type_Text("" + Game.lang.get("andNot"), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/* 279 */               nElements.add(new MenuElement_HoverElement(nData));
/* 280 */               nData.clear();
/*     */             } 
/*     */             
/* 283 */             nData.add(new MenuElement_HoverElement_Type_Text(sInner + ((EventTrigger_Value)((EventTrigger)(EventsManager.getActiveEvent(this.id, this.eventType)).triggersAndNot.get(i)).triggersAndNot.get(j)).getText(), CFG.FONT_REGULAR_SMALL));
/* 284 */             nData.add(new MenuElement_HoverElement_Type_Text("" + ((EventTrigger_Value)((EventTrigger)(EventsManager.getActiveEvent(this.id, this.eventType)).triggersAndNot.get(i)).triggersAndNot.get(j)).getText2(), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 285 */             nData.add(new MenuElement_HoverElement_Type_Text("" + ((EventTrigger_Value)((EventTrigger)(EventsManager.getActiveEvent(this.id, this.eventType)).triggersAndNot.get(i)).triggersAndNot.get(j)).getText3(), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT2));
/*     */             
/* 287 */             if (((EventTrigger_Value)((EventTrigger)(EventsManager.getActiveEvent(this.id, this.eventType)).triggersAndNot.get(i)).triggersAndNot.get(j)).getImage() > 0) {
/* 288 */               nData.add(new MenuElement_HoverElement_Type_Image(((EventTrigger_Value)((EventTrigger)(EventsManager.getActiveEvent(this.id, this.eventType)).triggersAndNot.get(i)).triggersAndNot.get(j)).getImage(), CFG.PADDING, 0));
/*     */             }
/* 290 */             nData.add(new MenuElement_HoverElement_Type_Text(" (" + Game.lang.get("andNot") + ")", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/* 291 */             nElements.add(new MenuElement_HoverElement(nData));
/* 292 */             nData.clear();
/*     */           } 
/*     */         } 
/*     */         
/* 296 */         for (j = 0; j < ((EventTrigger)(EventsManager.getActiveEvent(this.id, this.eventType)).triggersAndNot.get(i)).triggersOrNot.size(); j++) {
/* 297 */           if (((EventTrigger_Value)((EventTrigger)(EventsManager.getActiveEvent(this.id, this.eventType)).triggersAndNot.get(i)).triggersOrNot.get(j)).getText().length() > 0) {
/* 298 */             if (addType) {
/* 299 */               addType = false;
/*     */               
/* 301 */               nData.add(new MenuElement_HoverElement_Type_Text("" + Game.lang.get("andNot"), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/* 302 */               nElements.add(new MenuElement_HoverElement(nData));
/* 303 */               nData.clear();
/*     */             } 
/*     */             
/* 306 */             nData.add(new MenuElement_HoverElement_Type_Text(sInner + ((EventTrigger_Value)((EventTrigger)(EventsManager.getActiveEvent(this.id, this.eventType)).triggersAndNot.get(i)).triggersOrNot.get(j)).getText(), CFG.FONT_REGULAR_SMALL));
/* 307 */             nData.add(new MenuElement_HoverElement_Type_Text("" + ((EventTrigger_Value)((EventTrigger)(EventsManager.getActiveEvent(this.id, this.eventType)).triggersAndNot.get(i)).triggersOrNot.get(j)).getText2(), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 308 */             nData.add(new MenuElement_HoverElement_Type_Text("" + ((EventTrigger_Value)((EventTrigger)(EventsManager.getActiveEvent(this.id, this.eventType)).triggersAndNot.get(i)).triggersOrNot.get(j)).getText3(), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT2));
/*     */             
/* 310 */             if (((EventTrigger_Value)((EventTrigger)(EventsManager.getActiveEvent(this.id, this.eventType)).triggersAndNot.get(i)).triggersOrNot.get(j)).getImage() > 0) {
/* 311 */               nData.add(new MenuElement_HoverElement_Type_Image(((EventTrigger_Value)((EventTrigger)(EventsManager.getActiveEvent(this.id, this.eventType)).triggersAndNot.get(i)).triggersOrNot.get(j)).getImage(), CFG.PADDING, 0));
/*     */             }
/* 313 */             nData.add(new MenuElement_HoverElement_Type_Text(" (" + Game.lang.get("orNot") + ")", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/* 314 */             nElements.add(new MenuElement_HoverElement(nData));
/* 315 */             nData.clear();
/*     */           } 
/*     */         } 
/*     */       } 
/*     */       
/* 320 */       addType = true;
/* 321 */       for (i = 0; i < (EventsManager.getActiveEvent(this.id, this.eventType)).triggersOr.size(); i++) {
/* 322 */         int j; for (j = 0; j < ((EventTrigger)(EventsManager.getActiveEvent(this.id, this.eventType)).triggersOr.get(i)).triggersAnd.size(); j++) {
/* 323 */           if (((EventTrigger_Value)((EventTrigger)(EventsManager.getActiveEvent(this.id, this.eventType)).triggersOr.get(i)).triggersAnd.get(j)).getText().length() > 0) {
/* 324 */             if (addType) {
/* 325 */               addType = false;
/*     */               
/* 327 */               nData.add(new MenuElement_HoverElement_Type_Text("" + Game.lang.get("or"), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/* 328 */               nElements.add(new MenuElement_HoverElement(nData));
/* 329 */               nData.clear();
/*     */             } 
/*     */             
/* 332 */             nData.add(new MenuElement_HoverElement_Type_Text(sInner + ((EventTrigger_Value)((EventTrigger)(EventsManager.getActiveEvent(this.id, this.eventType)).triggersOr.get(i)).triggersAnd.get(j)).getText(), CFG.FONT_REGULAR_SMALL));
/* 333 */             nData.add(new MenuElement_HoverElement_Type_Text("" + ((EventTrigger_Value)((EventTrigger)(EventsManager.getActiveEvent(this.id, this.eventType)).triggersOr.get(i)).triggersAnd.get(j)).getText2(), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 334 */             nData.add(new MenuElement_HoverElement_Type_Text("" + ((EventTrigger_Value)((EventTrigger)(EventsManager.getActiveEvent(this.id, this.eventType)).triggersOr.get(i)).triggersAnd.get(j)).getText3(), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT2));
/*     */             
/* 336 */             if (((EventTrigger_Value)((EventTrigger)(EventsManager.getActiveEvent(this.id, this.eventType)).triggersOr.get(i)).triggersAnd.get(j)).getImage() > 0) {
/* 337 */               nData.add(new MenuElement_HoverElement_Type_Image(((EventTrigger_Value)((EventTrigger)(EventsManager.getActiveEvent(this.id, this.eventType)).triggersOr.get(i)).triggersAnd.get(j)).getImage(), CFG.PADDING, 0));
/*     */             }
/* 339 */             nData.add(new MenuElement_HoverElement_Type_Text(" (" + Game.lang.get("and") + ")", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/* 340 */             nElements.add(new MenuElement_HoverElement(nData));
/* 341 */             nData.clear();
/*     */           } 
/*     */         } 
/*     */         
/* 345 */         for (j = 0; j < ((EventTrigger)(EventsManager.getActiveEvent(this.id, this.eventType)).triggersOr.get(i)).triggersOr.size(); j++) {
/* 346 */           if (((EventTrigger_Value)((EventTrigger)(EventsManager.getActiveEvent(this.id, this.eventType)).triggersOr.get(i)).triggersOr.get(j)).getText().length() > 0) {
/* 347 */             if (addType) {
/* 348 */               addType = false;
/*     */               
/* 350 */               nData.add(new MenuElement_HoverElement_Type_Text("" + Game.lang.get("or"), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/* 351 */               nElements.add(new MenuElement_HoverElement(nData));
/* 352 */               nData.clear();
/*     */             } 
/*     */             
/* 355 */             nData.add(new MenuElement_HoverElement_Type_Text(sInner + ((EventTrigger_Value)((EventTrigger)(EventsManager.getActiveEvent(this.id, this.eventType)).triggersOr.get(i)).triggersOr.get(j)).getText(), CFG.FONT_REGULAR_SMALL));
/* 356 */             nData.add(new MenuElement_HoverElement_Type_Text("" + ((EventTrigger_Value)((EventTrigger)(EventsManager.getActiveEvent(this.id, this.eventType)).triggersOr.get(i)).triggersOr.get(j)).getText2(), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 357 */             nData.add(new MenuElement_HoverElement_Type_Text("" + ((EventTrigger_Value)((EventTrigger)(EventsManager.getActiveEvent(this.id, this.eventType)).triggersOr.get(i)).triggersOr.get(j)).getText3(), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT2));
/*     */             
/* 359 */             if (((EventTrigger_Value)((EventTrigger)(EventsManager.getActiveEvent(this.id, this.eventType)).triggersOr.get(i)).triggersOr.get(j)).getImage() > 0) {
/* 360 */               nData.add(new MenuElement_HoverElement_Type_Image(((EventTrigger_Value)((EventTrigger)(EventsManager.getActiveEvent(this.id, this.eventType)).triggersOr.get(i)).triggersOr.get(j)).getImage(), CFG.PADDING, 0));
/*     */             }
/* 362 */             nData.add(new MenuElement_HoverElement_Type_Text(" (" + Game.lang.get("or") + ")", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/* 363 */             nElements.add(new MenuElement_HoverElement(nData));
/* 364 */             nData.clear();
/*     */           } 
/*     */         } 
/*     */         
/* 368 */         for (j = 0; j < ((EventTrigger)(EventsManager.getActiveEvent(this.id, this.eventType)).triggersOr.get(i)).triggersAndNot.size(); j++) {
/* 369 */           if (((EventTrigger_Value)((EventTrigger)(EventsManager.getActiveEvent(this.id, this.eventType)).triggersOr.get(i)).triggersAndNot.get(j)).getText().length() > 0) {
/* 370 */             if (addType) {
/* 371 */               addType = false;
/*     */               
/* 373 */               nData.add(new MenuElement_HoverElement_Type_Text("" + Game.lang.get("or"), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/* 374 */               nElements.add(new MenuElement_HoverElement(nData));
/* 375 */               nData.clear();
/*     */             } 
/*     */             
/* 378 */             nData.add(new MenuElement_HoverElement_Type_Text(sInner + ((EventTrigger_Value)((EventTrigger)(EventsManager.getActiveEvent(this.id, this.eventType)).triggersOr.get(i)).triggersAndNot.get(j)).getText(), CFG.FONT_REGULAR_SMALL));
/* 379 */             nData.add(new MenuElement_HoverElement_Type_Text("" + ((EventTrigger_Value)((EventTrigger)(EventsManager.getActiveEvent(this.id, this.eventType)).triggersOr.get(i)).triggersAndNot.get(j)).getText2(), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 380 */             nData.add(new MenuElement_HoverElement_Type_Text("" + ((EventTrigger_Value)((EventTrigger)(EventsManager.getActiveEvent(this.id, this.eventType)).triggersOr.get(i)).triggersAndNot.get(j)).getText3(), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT2));
/*     */             
/* 382 */             if (((EventTrigger_Value)((EventTrigger)(EventsManager.getActiveEvent(this.id, this.eventType)).triggersOr.get(i)).triggersAndNot.get(j)).getImage() > 0) {
/* 383 */               nData.add(new MenuElement_HoverElement_Type_Image(((EventTrigger_Value)((EventTrigger)(EventsManager.getActiveEvent(this.id, this.eventType)).triggersOr.get(i)).triggersAndNot.get(j)).getImage(), CFG.PADDING, 0));
/*     */             }
/* 385 */             nData.add(new MenuElement_HoverElement_Type_Text(" (" + Game.lang.get("andNot") + ")", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/* 386 */             nElements.add(new MenuElement_HoverElement(nData));
/* 387 */             nData.clear();
/*     */           } 
/*     */         } 
/*     */         
/* 391 */         for (j = 0; j < ((EventTrigger)(EventsManager.getActiveEvent(this.id, this.eventType)).triggersOr.get(i)).triggersOrNot.size(); j++) {
/* 392 */           if (((EventTrigger_Value)((EventTrigger)(EventsManager.getActiveEvent(this.id, this.eventType)).triggersOr.get(i)).triggersOrNot.get(j)).getText().length() > 0) {
/* 393 */             if (addType) {
/* 394 */               addType = false;
/*     */               
/* 396 */               nData.add(new MenuElement_HoverElement_Type_Text("" + Game.lang.get("or"), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/* 397 */               nElements.add(new MenuElement_HoverElement(nData));
/* 398 */               nData.clear();
/*     */             } 
/*     */             
/* 401 */             nData.add(new MenuElement_HoverElement_Type_Text(sInner + ((EventTrigger_Value)((EventTrigger)(EventsManager.getActiveEvent(this.id, this.eventType)).triggersOr.get(i)).triggersOrNot.get(j)).getText(), CFG.FONT_REGULAR_SMALL));
/* 402 */             nData.add(new MenuElement_HoverElement_Type_Text("" + ((EventTrigger_Value)((EventTrigger)(EventsManager.getActiveEvent(this.id, this.eventType)).triggersOr.get(i)).triggersOrNot.get(j)).getText2(), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 403 */             nData.add(new MenuElement_HoverElement_Type_Text("" + ((EventTrigger_Value)((EventTrigger)(EventsManager.getActiveEvent(this.id, this.eventType)).triggersOr.get(i)).triggersOrNot.get(j)).getText3(), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT2));
/*     */             
/* 405 */             if (((EventTrigger_Value)((EventTrigger)(EventsManager.getActiveEvent(this.id, this.eventType)).triggersOr.get(i)).triggersOrNot.get(j)).getImage() > 0) {
/* 406 */               nData.add(new MenuElement_HoverElement_Type_Image(((EventTrigger_Value)((EventTrigger)(EventsManager.getActiveEvent(this.id, this.eventType)).triggersOr.get(i)).triggersOrNot.get(j)).getImage(), CFG.PADDING, 0));
/*     */             }
/* 408 */             nData.add(new MenuElement_HoverElement_Type_Text(" (" + Game.lang.get("orNot") + ")", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/* 409 */             nElements.add(new MenuElement_HoverElement(nData));
/* 410 */             nData.clear();
/*     */           } 
/*     */         } 
/*     */       } 
/*     */       
/* 415 */       addType = true;
/* 416 */       for (i = 0; i < (EventsManager.getActiveEvent(this.id, this.eventType)).triggersOrNot.size(); i++) {
/* 417 */         int j; for (j = 0; j < ((EventTrigger)(EventsManager.getActiveEvent(this.id, this.eventType)).triggersOrNot.get(i)).triggersAnd.size(); j++) {
/* 418 */           if (((EventTrigger_Value)((EventTrigger)(EventsManager.getActiveEvent(this.id, this.eventType)).triggersOrNot.get(i)).triggersAnd.get(j)).getText().length() > 0) {
/* 419 */             if (addType) {
/* 420 */               addType = false;
/*     */               
/* 422 */               nData.add(new MenuElement_HoverElement_Type_Text("" + Game.lang.get("orNot"), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/* 423 */               nElements.add(new MenuElement_HoverElement(nData));
/* 424 */               nData.clear();
/*     */             } 
/*     */             
/* 427 */             nData.add(new MenuElement_HoverElement_Type_Text(sInner + ((EventTrigger_Value)((EventTrigger)(EventsManager.getActiveEvent(this.id, this.eventType)).triggersOrNot.get(i)).triggersAnd.get(j)).getText(), CFG.FONT_REGULAR_SMALL));
/* 428 */             nData.add(new MenuElement_HoverElement_Type_Text("" + ((EventTrigger_Value)((EventTrigger)(EventsManager.getActiveEvent(this.id, this.eventType)).triggersOrNot.get(i)).triggersAnd.get(j)).getText2(), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 429 */             nData.add(new MenuElement_HoverElement_Type_Text("" + ((EventTrigger_Value)((EventTrigger)(EventsManager.getActiveEvent(this.id, this.eventType)).triggersOrNot.get(i)).triggersAnd.get(j)).getText3(), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT2));
/*     */             
/* 431 */             if (((EventTrigger_Value)((EventTrigger)(EventsManager.getActiveEvent(this.id, this.eventType)).triggersOrNot.get(i)).triggersAnd.get(j)).getImage() > 0) {
/* 432 */               nData.add(new MenuElement_HoverElement_Type_Image(((EventTrigger_Value)((EventTrigger)(EventsManager.getActiveEvent(this.id, this.eventType)).triggersOrNot.get(i)).triggersAnd.get(j)).getImage(), CFG.PADDING, 0));
/*     */             }
/* 434 */             nData.add(new MenuElement_HoverElement_Type_Text(" (" + Game.lang.get("and") + ")", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/* 435 */             nElements.add(new MenuElement_HoverElement(nData));
/* 436 */             nData.clear();
/*     */           } 
/*     */         } 
/*     */         
/* 440 */         for (j = 0; j < ((EventTrigger)(EventsManager.getActiveEvent(this.id, this.eventType)).triggersOrNot.get(i)).triggersOr.size(); j++) {
/* 441 */           if (((EventTrigger_Value)((EventTrigger)(EventsManager.getActiveEvent(this.id, this.eventType)).triggersOrNot.get(i)).triggersOr.get(j)).getText().length() > 0) {
/* 442 */             if (addType) {
/* 443 */               addType = false;
/*     */               
/* 445 */               nData.add(new MenuElement_HoverElement_Type_Text("" + Game.lang.get("orNot"), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/* 446 */               nElements.add(new MenuElement_HoverElement(nData));
/* 447 */               nData.clear();
/*     */             } 
/*     */             
/* 450 */             nData.add(new MenuElement_HoverElement_Type_Text(sInner + ((EventTrigger_Value)((EventTrigger)(EventsManager.getActiveEvent(this.id, this.eventType)).triggersOrNot.get(i)).triggersOr.get(j)).getText(), CFG.FONT_REGULAR_SMALL));
/* 451 */             nData.add(new MenuElement_HoverElement_Type_Text("" + ((EventTrigger_Value)((EventTrigger)(EventsManager.getActiveEvent(this.id, this.eventType)).triggersOrNot.get(i)).triggersOr.get(j)).getText2(), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 452 */             nData.add(new MenuElement_HoverElement_Type_Text("" + ((EventTrigger_Value)((EventTrigger)(EventsManager.getActiveEvent(this.id, this.eventType)).triggersOrNot.get(i)).triggersOr.get(j)).getText3(), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT2));
/*     */             
/* 454 */             if (((EventTrigger_Value)((EventTrigger)(EventsManager.getActiveEvent(this.id, this.eventType)).triggersOrNot.get(i)).triggersOr.get(j)).getImage() > 0) {
/* 455 */               nData.add(new MenuElement_HoverElement_Type_Image(((EventTrigger_Value)((EventTrigger)(EventsManager.getActiveEvent(this.id, this.eventType)).triggersOrNot.get(i)).triggersOr.get(j)).getImage(), CFG.PADDING, 0));
/*     */             }
/* 457 */             nData.add(new MenuElement_HoverElement_Type_Text(" (" + Game.lang.get("or") + ")", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/* 458 */             nElements.add(new MenuElement_HoverElement(nData));
/* 459 */             nData.clear();
/*     */           } 
/*     */         } 
/*     */         
/* 463 */         for (j = 0; j < ((EventTrigger)(EventsManager.getActiveEvent(this.id, this.eventType)).triggersOrNot.get(i)).triggersAndNot.size(); j++) {
/* 464 */           if (((EventTrigger_Value)((EventTrigger)(EventsManager.getActiveEvent(this.id, this.eventType)).triggersOrNot.get(i)).triggersAndNot.get(j)).getText().length() > 0) {
/* 465 */             if (addType) {
/* 466 */               addType = false;
/*     */               
/* 468 */               nData.add(new MenuElement_HoverElement_Type_Text("" + Game.lang.get("orNot"), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/* 469 */               nElements.add(new MenuElement_HoverElement(nData));
/* 470 */               nData.clear();
/*     */             } 
/*     */             
/* 473 */             nData.add(new MenuElement_HoverElement_Type_Text(sInner + ((EventTrigger_Value)((EventTrigger)(EventsManager.getActiveEvent(this.id, this.eventType)).triggersOrNot.get(i)).triggersAndNot.get(j)).getText(), CFG.FONT_REGULAR_SMALL));
/* 474 */             nData.add(new MenuElement_HoverElement_Type_Text("" + ((EventTrigger_Value)((EventTrigger)(EventsManager.getActiveEvent(this.id, this.eventType)).triggersOrNot.get(i)).triggersAndNot.get(j)).getText2(), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 475 */             nData.add(new MenuElement_HoverElement_Type_Text("" + ((EventTrigger_Value)((EventTrigger)(EventsManager.getActiveEvent(this.id, this.eventType)).triggersOrNot.get(i)).triggersAndNot.get(j)).getText3(), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT2));
/*     */             
/* 477 */             if (((EventTrigger_Value)((EventTrigger)(EventsManager.getActiveEvent(this.id, this.eventType)).triggersOrNot.get(i)).triggersAndNot.get(j)).getImage() > 0) {
/* 478 */               nData.add(new MenuElement_HoverElement_Type_Image(((EventTrigger_Value)((EventTrigger)(EventsManager.getActiveEvent(this.id, this.eventType)).triggersOrNot.get(i)).triggersAndNot.get(j)).getImage(), CFG.PADDING, 0));
/*     */             }
/* 480 */             nData.add(new MenuElement_HoverElement_Type_Text(" (" + Game.lang.get("andNot") + ")", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/* 481 */             nElements.add(new MenuElement_HoverElement(nData));
/* 482 */             nData.clear();
/*     */           } 
/*     */         } 
/*     */         
/* 486 */         for (j = 0; j < ((EventTrigger)(EventsManager.getActiveEvent(this.id, this.eventType)).triggersOrNot.get(i)).triggersOrNot.size(); j++) {
/* 487 */           if (((EventTrigger_Value)((EventTrigger)(EventsManager.getActiveEvent(this.id, this.eventType)).triggersOrNot.get(i)).triggersOrNot.get(j)).getText().length() > 0) {
/* 488 */             if (addType) {
/* 489 */               addType = false;
/*     */               
/* 491 */               nData.add(new MenuElement_HoverElement_Type_Text("" + Game.lang.get("orNot"), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/* 492 */               nElements.add(new MenuElement_HoverElement(nData));
/* 493 */               nData.clear();
/*     */             } 
/*     */             
/* 496 */             nData.add(new MenuElement_HoverElement_Type_Text(sInner + ((EventTrigger_Value)((EventTrigger)(EventsManager.getActiveEvent(this.id, this.eventType)).triggersOrNot.get(i)).triggersOrNot.get(j)).getText(), CFG.FONT_REGULAR_SMALL));
/* 497 */             nData.add(new MenuElement_HoverElement_Type_Text("" + ((EventTrigger_Value)((EventTrigger)(EventsManager.getActiveEvent(this.id, this.eventType)).triggersOrNot.get(i)).triggersOrNot.get(j)).getText2(), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 498 */             nData.add(new MenuElement_HoverElement_Type_Text("" + ((EventTrigger_Value)((EventTrigger)(EventsManager.getActiveEvent(this.id, this.eventType)).triggersOrNot.get(i)).triggersOrNot.get(j)).getText3(), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT2));
/*     */             
/* 500 */             if (((EventTrigger_Value)((EventTrigger)(EventsManager.getActiveEvent(this.id, this.eventType)).triggersOrNot.get(i)).triggersOrNot.get(j)).getImage() > 0) {
/* 501 */               nData.add(new MenuElement_HoverElement_Type_Image(((EventTrigger_Value)((EventTrigger)(EventsManager.getActiveEvent(this.id, this.eventType)).triggersOrNot.get(i)).triggersOrNot.get(j)).getImage(), CFG.PADDING, 0));
/*     */             }
/* 503 */             nData.add(new MenuElement_HoverElement_Type_Text(" (" + Game.lang.get("orNot") + ")", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/* 504 */             nElements.add(new MenuElement_HoverElement(nData));
/* 505 */             nData.clear();
/*     */           } 
/*     */         } 
/*     */       } 
/* 509 */     } catch (Exception ex) {
/* 510 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */ 
/*     */     
/* 514 */     this.menuElementHover = new MenuElement_Hover(nElements);
/*     */   }
/*     */ 
/*     */   
/*     */   public int getValue1() {
/* 519 */     return this.eventType;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\textStatic\Text_StaticBG_Mission.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */