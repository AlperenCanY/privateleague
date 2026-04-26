/*     */ package aoc.kingdoms.lukasz.menu_element.textStatic;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonGame;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Title;
/*     */ import aoc.kingdoms.lukasz.menusInGame.InGame_Event;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class Text_StaticBG_Mission_Right
/*     */   extends Text_StaticBG_Mission
/*     */ {
/*  27 */   public static long lTimeAnimation = 0L;
/*  28 */   public static int animationState = 0;
/*     */   
/*     */   public static final int ANIMATION_T = 2000;
/*  31 */   public int iLastTurnID = -65151;
/*  32 */   public int iRespondTurnID = 0;
/*     */   
/*  34 */   public String sText2 = "";
/*  35 */   public int iText2Width = 0;
/*     */   
/*     */   public Text_StaticBG_Mission_Right(String sText, int fontID, int iTextPositionX, int iPosX, int iPosY, int iWidth, int eventType, int id, int missionImage, int iRespondTurnID) {
/*  38 */     super(sText, fontID, iTextPositionX, iPosX, iPosY, iWidth, eventType, id, missionImage);
/*     */     
/*  40 */     this.iRespondTurnID = iRespondTurnID;
/*     */     
/*  42 */     this.sText2 = Game.lang.get("DaysX", GameValues.events.EVENT_TIME_TO_RESPOND);
/*     */     
/*  44 */     Renderer.glyphLayout.setText(Renderer.fontMain.get(fontID), this.sText2);
/*  45 */     this.iText2Width = (int)Renderer.glyphLayout.width;
/*     */     
/*  47 */     int tWMax = 0;
/*  48 */     while (this.iTextWidth > getWidth() - this.textPosition.getTextPosition() * 2 - CFG.PADDING * 2 - this.iText2Width && getText().length() > 5 && ++tWMax < 100) {
/*  49 */       setText(getText().substring(0, Math.max(1, getText().length() - 3)) + ".");
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void drawBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {
/*  55 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_BG_BLUE.r, Colors.COLOR_GRADIENT_BG_BLUE.g, Colors.COLOR_GRADIENT_BG_BLUE.b, 1.0F));
/*  56 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), 1.0F);
/*  57 */     oSB.setColor(Color.WHITE);
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {
/*  62 */     super.draw(oSB, iTranslateX, iTranslateY, isActive, scrollableY);
/*     */     
/*  64 */     if (animationState >= 0) {
/*  65 */       if (animationState == 0) {
/*  66 */         float drawPerc = Math.min(1.0F * (float)(CFG.currentTimeMillis - lTimeAnimation) / 2000.0F, 1.0F);
/*     */         
/*  68 */         oSB.setColor(ButtonGame.getColorLine());
/*  69 */         Images.line_32_off1.draw(oSB, getPosX() + CFG.PADDING + iTranslateX, getPosY() + 1 + iTranslateY, (int)((getWidth() - CFG.PADDING * 2) * drawPerc), 1);
/*  70 */         Images.line_32_off1.draw(oSB, getPosX() + CFG.PADDING + iTranslateX, getPosY() + getHeight() - 2 + iTranslateY, (int)((getWidth() - CFG.PADDING * 2) * drawPerc), 1);
/*     */         
/*  72 */         oSB.setColor(new Color((ButtonGame.getColorLine()).r, (ButtonGame.getColorLine()).g, (ButtonGame.getColorLine()).b, 0.35F * Math.min(1.0F * (float)(CFG.currentTimeMillis - lTimeAnimation) / 2000.0F, 1.0F)));
/*  73 */         Renderer.drawBox(oSB, Images.statsRectBGBorder, getPosX() - 1 + iTranslateX, getPosY() - 1 + iTranslateY, getWidth() + 2, getHeight() + 2, 1.0F);
/*     */         
/*  75 */         if (lTimeAnimation < CFG.currentTimeMillis - 2000L) {
/*  76 */           animationState++;
/*  77 */           lTimeAnimation = CFG.currentTimeMillis;
/*     */         } 
/*     */       } else {
/*     */         
/*  81 */         float drawPerc = Math.min(1.0F * (float)(CFG.currentTimeMillis - lTimeAnimation) / 2000.0F, 1.0F);
/*     */         
/*  83 */         oSB.setColor(ButtonGame.getColorLine());
/*  84 */         Images.line_32_off1.draw(oSB, getPosX() + CFG.PADDING + (int)((getWidth() - CFG.PADDING * 2) * drawPerc) + iTranslateX, getPosY() + 1 + iTranslateY, getWidth() - CFG.PADDING * 2 - (int)((getWidth() - CFG.PADDING * 2) * drawPerc), 1);
/*  85 */         Images.line_32_off1.draw(oSB, getPosX() + CFG.PADDING + (int)((getWidth() - CFG.PADDING * 2) * drawPerc) + iTranslateX, getPosY() + getHeight() - 2 + iTranslateY, getWidth() - CFG.PADDING * 2 - (int)((getWidth() - CFG.PADDING * 2) * drawPerc), 1);
/*     */         
/*  87 */         oSB.setColor(new Color((ButtonGame.getColorLine()).r, (ButtonGame.getColorLine()).g, (ButtonGame.getColorLine()).b, 0.35F - 0.35F * Math.min(1.0F * (float)(CFG.currentTimeMillis - lTimeAnimation) / 2000.0F, 1.0F)));
/*  88 */         Renderer.drawBox(oSB, Images.statsRectBGBorder, getPosX() - 1 + iTranslateX, getPosY() - 1 + iTranslateY, getWidth() + 2, getHeight() + 2, 1.0F);
/*     */         
/*  90 */         if (lTimeAnimation < CFG.currentTimeMillis - 2000L) {
/*  91 */           animationState = 0;
/*  92 */           lTimeAnimation = CFG.currentTimeMillis;
/*     */         } 
/*     */       } 
/*     */       
/*  96 */       oSB.setColor(Color.WHITE);
/*     */     } 
/*     */     
/*     */     try {
/* 100 */       if (Game_Calendar.TURN_ID != this.iLastTurnID) {
/* 101 */         this.iLastTurnID = Game_Calendar.TURN_ID;
/*     */         
/* 103 */         this.sText2 = Game.lang.get("DaysX", this.iRespondTurnID - Game_Calendar.TURN_ID);
/*     */         
/* 105 */         Renderer.glyphLayout.setText(Renderer.fontMain.get(this.fontID), this.sText2);
/* 106 */         this.iText2Width = (int)Renderer.glyphLayout.width;
/*     */         
/* 108 */         if (this.iRespondTurnID - Game_Calendar.TURN_ID <= 0) {
/* 109 */           Game.addSimpleTask(new Game.SimpleTask("RebuildInGameRight", getCurrent())
/*     */               {
/*     */                 public void update() {
/* 112 */                   Game.menuManager.rebuildInGame_Right();
/*     */                   
/* 114 */                   if (Game.menuManager.getVisibleInGame_Event() && InGame_Event.eventID == this.id) {
/* 115 */                     Game.menuManager.setVisibleInGame_Event(false);
/*     */                   }
/*     */                 }
/*     */               });
/*     */         }
/*     */       } 
/*     */       
/* 122 */       Renderer.drawTextWithShadow(oSB, this.fontID, this.sText2, getPosX() + getWidth() - this.textPosition.getTextPosition() - this.iText2Width + iTranslateX, getPosY() + (getHeight() - CFG.TEXT_HEIGHT) / 2 + iTranslateY, Colors.getColorTopStats(isActive, getIsHovered()));
/* 123 */     } catch (Exception ex) {
/* 124 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void buildElementHover() {
/* 130 */     List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 131 */     List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */     
/* 133 */     nData.add(new MenuElement_HoverElement_Type_Title(Images.missions, "", getText(), Colors.HOVER_GOLD, Game.lang.get("Event"), "", Colors.HOVER_RIGHT));
/* 134 */     nElements.add(new MenuElement_HoverElement(nData));
/* 135 */     nData.clear();
/*     */     
/* 137 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("ClickToView"), CFG.FONT_BOLD_SMALL, Colors.HOVER_POSITIVE));
/* 138 */     nElements.add(new MenuElement_HoverElement(nData));
/* 139 */     nData.clear();
/*     */     
/* 141 */     this.menuElementHover = new MenuElement_Hover(nElements);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\textStatic\Text_StaticBG_Mission_Right.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */