/*     */ package aoc.kingdoms.lukasz.menu_element.button;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Ages;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Button_TextBonus;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Line;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Space;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ public class ButtonTopDate
/*     */   extends Button
/*     */ {
/*  28 */   public static int iMaxWidth = 0;
/*     */ 
/*     */ 
/*     */   
/*     */   public ButtonTopDate(String sText, int iPosY, int nHeight) {
/*  33 */     this.fontID = CFG.FONT_BOLD;
/*     */     
/*  35 */     setText(sText);
/*  36 */     updateMaxWidth();
/*     */     
/*  38 */     init(sText, this.fontID, this.iTextPositionX, 0, iPosY, getTextWidth() + getPaddingX() * 2 + ImageManager.getImage(Images.pause).getWidth() + CFG.PADDING * 2, nHeight, true, true, false, false);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void drawButtonBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/*  48 */     int tSpeedWidth = (int)(getWidth() * 0.9F - (CFG.PADDING * (Game.gameThread.playMaxSpeed - 1))) / Game.gameThread.playMaxSpeed;
/*  49 */     int tX = (int)(getWidth() * 0.9F - (tSpeedWidth * Game.gameThread.playMaxSpeed) - (CFG.PADDING * (Game.gameThread.playMaxSpeed - 1))) / 2;
/*     */     
/*  51 */     int tY = getPosY() + getHeight() - CFG.PADDING + iTranslateY;
/*  52 */     int tH = CFG.PADDING;
/*     */     
/*  54 */     if ((float)ANIMATION_TIME + ANIMATION_DURATION >= (float)CFG.currentTimeMillis) {
/*  55 */       int extra = Math.max(0, ImageManager.getImage(Images.topStats).getHeight() / 3 - (int)((ImageManager.getImage(Images.topStats).getHeight() / 3) * (float)(CFG.currentTimeMillis - ANIMATION_TIME) / ANIMATION_DURATION));
/*  56 */       tY -= extra;
/*  57 */       tH += extra;
/*     */       
/*  59 */       if ((float)(CFG.currentTimeMillis - ANIMATION_TIME) > ANIMATION_DURATION) {
/*  60 */         ANIMATION_TIME = 0L;
/*     */       }
/*     */     } 
/*     */     
/*  64 */     for (int i = 0; i < Game.gameThread.playSpeed; i++) {
/*  65 */       draw_Speed(oSB, tX + getPosX() + (int)(getWidth() * 0.05F) + (tSpeedWidth + CFG.PADDING) * i + iTranslateX, tY, tSpeedWidth, tH);
/*     */     }
/*     */     
/*  68 */     if (getIsHovered() || isActive) {
/*  69 */       oSB.setColor(new Color(Colors.HOVER_GOLD.r, Colors.HOVER_GOLD.g, Colors.HOVER_GOLD.b, 0.5F));
/*     */       
/*  71 */       Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), CFG.PADDING * 2, false, true);
/*  72 */       Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - CFG.PADDING * 2 + iTranslateY, getWidth(), CFG.PADDING * 2);
/*     */       
/*  74 */       oSB.setColor(Color.WHITE);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   protected void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/*  80 */     oSB.setColor(getColor(isActive));
/*  81 */     ImageManager.getImage(Game.gameThread.play ? Images.pause : Images.play).draw(oSB, getPosX() + getWidth() - getPaddingX() - ImageManager.getImage(Images.pause).getWidth() + iTranslateX, getPosY() + getHeight() / 2 - ImageManager.getImage(Images.pause).getHeight() / 2 + iTranslateY);
/*  82 */     oSB.setColor(Color.WHITE);
/*     */     
/*  84 */     setText(Game_Calendar.getCurrentDate());
/*  85 */     Renderer.drawTextWithShadow(oSB, this.fontID, getText(), getPosX() + getWidth() - getPaddingX() - ImageManager.getImage(Images.pause).getWidth() - CFG.PADDING * 2 - getTextWidth() + iTranslateX, getPosY() + getHeight() / 2 - getTextHeight() / 2 + iTranslateY, getColor(isActive));
/*     */   }
/*     */   
/*  88 */   protected static final Color COLOR_SPEED = new Color(0.27450982F, 0.039215688F, 0.11764706F, 1.0F);
/*     */   
/*  90 */   public static long ANIMATION_TIME = 0L;
/*  91 */   public static float ANIMATION_DURATION = 150.0F;
/*     */   
/*     */   protected static final void draw_Speed(SpriteBatch oSB, int nPosX, int nPosY, int nWidth, int nHeight) {
/*  94 */     oSB.setColor(new Color(COLOR_SPEED.r, COLOR_SPEED.g, COLOR_SPEED.b, 0.85F));
/*  95 */     Images.pix.draw(oSB, nPosX, nPosY, nWidth, nHeight);
/*     */     
/*  97 */     oSB.setColor(COLOR_SPEED);
/*  98 */     Images.gradientXY.draw(oSB, nPosX, nPosY + nHeight - nHeight / 2, nWidth, nHeight / 2, false, true);
/*  99 */     Images.gradientXY.draw(oSB, nPosX, nPosY, nWidth, nHeight / 2, false, false);
/*     */     
/* 101 */     ImageManager.getImage(Images.gradientXYVertical).draw(oSB, nPosX, nPosY, CFG.PADDING, nHeight);
/* 102 */     ImageManager.getImage(Images.gradientXYVertical).draw(oSB, nPosX + nWidth - CFG.PADDING, nPosY, CFG.PADDING, nHeight, true, false);
/* 103 */     oSB.setColor(Color.WHITE);
/*     */   }
/*     */   
/*     */   public static int getPaddingX() {
/* 107 */     return CFG.PADDING * 4;
/*     */   }
/*     */   
/*     */   public static int getPaddingY() {
/* 111 */     return CFG.PADDING;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getWidth() {
/* 116 */     return iMaxWidth + getPaddingX() * 2 + ImageManager.getImage(Images.pause).getWidth() + CFG.PADDING * 2;
/*     */   }
/*     */ 
/*     */   
/*     */   protected Color getColor(boolean isActive) {
/* 121 */     return Colors.getColorTopStats(isActive, getIsHovered());
/*     */   }
/*     */   
/*     */   public static Color getColorDate(boolean isActive, boolean isHovered, float fAlpha) {
/* 125 */     if (isActive)
/* 126 */       return new Color(Colors.COLOR_TOP_STATS_ACTIVE.r, Colors.COLOR_TOP_STATS_ACTIVE.g, Colors.COLOR_TOP_STATS_ACTIVE.b, fAlpha); 
/* 127 */     if (isHovered) {
/* 128 */       return new Color(Colors.COLOR_TOP_STATS_HOVER.r, Colors.COLOR_TOP_STATS_HOVER.g, Colors.COLOR_TOP_STATS_HOVER.b, fAlpha);
/*     */     }
/*     */     
/* 131 */     return new Color(Colors.COLOR_TOP_STATS.r, Colors.COLOR_TOP_STATS.g, Colors.COLOR_TOP_STATS.b, fAlpha);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static final void updateMaxWidth() {
/* 137 */     for (int i = 0; i < 12; i++) {
/* 138 */       updateMaxWidth(((Game.HOURS_PER_TURN < 24) ? "24:00, " : "") + "31 " + Game_Calendar.getMonthName(i) + " 2345");
/*     */     }
/*     */   }
/*     */   
/*     */   public static final void updateMaxWidth(String sText) {
/* 143 */     Renderer.glyphLayout.setText(Renderer.fontMain.get(CFG.FONT_BOLD), sText);
/* 144 */     iMaxWidth = 0;
/* 145 */     iMaxWidth = Math.max(iMaxWidth, (int)Renderer.glyphLayout.width);
/*     */   }
/*     */ 
/*     */   
/*     */   public void buildElementHover() {
/* 150 */     List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 151 */     List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 164 */     if (Game.gameThread.play) {
/* 165 */       nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("ClickToPauseTheGame"), Colors.HOVER_GOLD));
/*     */     } else {
/*     */       
/* 168 */       nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("ClickToUnpauseTheGame"), Colors.HOVER_GOLD));
/*     */     } 
/*     */     
/* 171 */     nElements.add(new MenuElement_HoverElement(nData));
/* 172 */     nData.clear();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 178 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Date") + ": ", "" + Game_Calendar.getCurrentDate(), Images.time, CFG.FONT_REGULAR, CFG.FONT_BOLD, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 179 */     nElements.add(new MenuElement_HoverElement(nData));
/* 180 */     nData.clear();
/*     */     
/* 182 */     if (Game_Calendar.TURN_ID != 1) {
/* 183 */       nData.add(new MenuElement_HoverElement_Type_Line());
/* 184 */       nElements.add(new MenuElement_HoverElement(nData));
/* 185 */       nData.clear();
/*     */       
/* 187 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("PlayingTime") + ": ", CFG.FONT_REGULAR_SMALL));
/* 188 */       nData.add(new MenuElement_HoverElement_Type_Text(Game_Calendar.getNumOfDates_ByTurnID(1), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 189 */       nElements.add(new MenuElement_HoverElement(nData));
/* 190 */       nData.clear();
/*     */     } 
/*     */     
/* 193 */     nData.add(new MenuElement_HoverElement_Type_Line());
/* 194 */     nElements.add(new MenuElement_HoverElement(nData));
/* 195 */     nData.clear();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 202 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus("", "" + ((Game_Ages.Data_Ages)Game.gameAges.lAges.get(Game_Calendar.CURRENT_AGEID)).Name, Images.time, CFG.FONT_REGULAR, CFG.FONT_BOLD, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 203 */     nElements.add(new MenuElement_HoverElement(nData));
/* 204 */     nData.clear();
/*     */     
/* 206 */     if (Game.gameAges.getAge_TurnDays(Game_Calendar.CURRENT_AGEID) > 1) {
/* 207 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("TurnsX", 1) + " = ", Game.lang.get("XDays", Game.gameAges.getAge_TurnDays(Game_Calendar.CURRENT_AGEID)), Images.time, CFG.FONT_REGULAR, CFG.FONT_BOLD, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 208 */       nElements.add(new MenuElement_HoverElement(nData));
/* 209 */       nData.clear();
/*     */     } 
/*     */     
/* 212 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Regiment") + ", " + Game.lang.get("Manpower") + ": ", "" + CFG.getNumberWithSpaces("" + ((Game_Ages.Data_Ages)Game.gameAges.lAges.get(Game_Calendar.CURRENT_AGEID)).REGIMENT_SIZE), Game_Calendar.IMG_MANPOWER, CFG.FONT_REGULAR, CFG.FONT_BOLD, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 213 */     nElements.add(new MenuElement_HoverElement(nData));
/* 214 */     nData.clear();
/*     */ 
/*     */ 
/*     */     
/* 218 */     if (CFG.isDesktop()) {
/* 219 */       nData.add(new MenuElement_HoverElement_Type_Space());
/* 220 */       nElements.add(new MenuElement_HoverElement(nData));
/* 221 */       nData.clear();
/*     */       
/* 223 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Shortcut") + ": ", CFG.FONT_REGULAR_SMALL));
/* 224 */       nData.add(new MenuElement_HoverElement_Type_Text("SPACE", CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 225 */       nElements.add(new MenuElement_HoverElement(nData));
/* 226 */       nData.clear();
/*     */     } 
/*     */ 
/*     */     
/* 230 */     this.menuElementHover = new MenuElement_Hover(nElements);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\button\ButtonTopDate.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */