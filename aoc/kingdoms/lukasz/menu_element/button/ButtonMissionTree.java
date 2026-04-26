/*     */ package aoc.kingdoms.lukasz.menu_element.button;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.events.EventsManager;
/*     */ import aoc.kingdoms.lukasz.events.triggers.EventTrigger;
/*     */ import aoc.kingdoms.lukasz.events.triggers.EventTrigger_Value;
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Missions.Mission;
/*     */ import aoc.kingdoms.lukasz.jakowski.Missions.MissionTree;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.jakowski.SoundsManager;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Image;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Line;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text_Desc;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Title;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Info.InGame_Info;
/*     */ import aoc.kingdoms.lukasz.textures.Image;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.Gdx;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ public class ButtonMissionTree
/*     */   extends Button
/*     */ {
/*     */   public int iMissionID;
/*     */   public int iImageID;
/*     */   public boolean missionUnlocked;
/*     */   public boolean missionCanBeUnlocked;
/*     */   
/*     */   public ButtonMissionTree(int iMissionID, int iImageID, int iPosX, int iPosY, boolean missionUnlocked, boolean missionCanBeUnlocked) {
/*  40 */     init(iMissionID, iImageID, iPosX, iPosY);
/*     */     
/*  42 */     this.missionUnlocked = missionUnlocked;
/*  43 */     this.missionCanBeUnlocked = missionCanBeUnlocked;
/*     */   }
/*     */   
/*     */   public void init(int iMissionID, int iImageID, int iPosX, int iPosY) {
/*  47 */     this.iMissionID = iMissionID;
/*  48 */     this.iImageID = iImageID;
/*     */     
/*  50 */     this.fontID = CFG.FONT_REGULAR;
/*  51 */     init(((Mission)MissionTree.lMissions.get(iMissionID)).Name, this.fontID, this.iTextPositionX, iPosX, iPosY, MissionTree.iMissionWidth, MissionTree.iMissionHeight, true, true, false, false);
/*     */     
/*  53 */     int tWMax = 0;
/*  54 */     while (this.iTextWidth >= getWidth() - CFG.PADDING * 2 && getText().length() > 5 && ++tWMax < 100) {
/*  55 */       setText(getText().substring(0, Math.max(1, getText().length() - 3)) + ".");
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   protected void drawButtonBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/*  61 */     oSB.setShader(Renderer.shaderAlpha);
/*     */     
/*  63 */     ((Image)MissionTree.missionImages.get(this.iImageID)).getTexture().bind(1);
/*  64 */     Gdx.gl.glActiveTexture(33984);
/*     */     
/*  66 */     ImageManager.getImage(Images.missionMask).draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY);
/*     */     
/*  68 */     oSB.flush();
/*  69 */     oSB.setShader(Renderer.shaderDefault);
/*     */ 
/*     */     
/*  72 */     int nH = CFG.PADDING * 4 + getTextHeight();
/*     */     
/*  74 */     if (this.missionUnlocked) {
/*  75 */       oSB.setColor(new Color(Colors.COLOR_NOTIFICATION_BG_GREEN.r, Colors.COLOR_NOTIFICATION_BG_GREEN.g, Colors.COLOR_NOTIFICATION_BG_GREEN.b, 0.7F));
/*  76 */       Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - nH + iTranslateY, getWidth(), nH);
/*     */       
/*  78 */       oSB.setColor(new Color(Colors.COLOR_NOTIFICATION_OVER_GREEN.r, Colors.COLOR_NOTIFICATION_OVER_GREEN.g, Colors.COLOR_NOTIFICATION_OVER_GREEN.b, 0.5F));
/*  79 */       ImageManager.getImage(Images.gradientVertical).draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - nH + iTranslateY, getWidth(), nH, false, false);
/*     */       
/*  81 */       oSB.setColor(new Color(Colors.COLOR_NOTIFICATION_OVER_GREEN.r, Colors.COLOR_NOTIFICATION_OVER_GREEN.g, Colors.COLOR_NOTIFICATION_OVER_GREEN.b, 0.55F));
/*  82 */       Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - nH + iTranslateY, getWidth(), nH, false, false);
/*     */       
/*  84 */       Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - nH + iTranslateY, getWidth(), CFG.PADDING, false, false);
/*  85 */       Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - CFG.PADDING + iTranslateY, getWidth(), CFG.PADDING, false, true);
/*     */       
/*  87 */       oSB.setColor(new Color(Colors.COLOR_NOTIFICATION_BG_GREEN.r, Colors.COLOR_NOTIFICATION_BG_GREEN.g, Colors.COLOR_NOTIFICATION_BG_GREEN.b, 0.75F));
/*  88 */       Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - nH + iTranslateY, getWidth(), 1);
/*     */     } else {
/*     */       
/*  91 */       oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, 0.7F));
/*  92 */       Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - nH + iTranslateY, getWidth(), nH);
/*     */       
/*  94 */       oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, 0.5F));
/*  95 */       ImageManager.getImage(Images.gradientVertical).draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - nH + iTranslateY, getWidth(), nH, false, false);
/*     */       
/*  97 */       oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, 0.55F));
/*  98 */       Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - nH + iTranslateY, getWidth(), nH, false, false);
/*     */       
/* 100 */       Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - nH + iTranslateY, getWidth(), CFG.PADDING, false, false);
/* 101 */       Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - CFG.PADDING + iTranslateY, getWidth(), CFG.PADDING, false, true);
/*     */       
/* 103 */       oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.75F));
/* 104 */       Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - nH + iTranslateY, getWidth(), 1);
/*     */     } 
/*     */     
/* 107 */     oSB.setColor(new Color(1.0F, 1.0F, 1.0F, 0.2F));
/* 108 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - nH + 1 + iTranslateY, getWidth(), 1);
/*     */ 
/*     */     
/* 111 */     oSB.setColor(Color.WHITE);
/*     */     
/* 113 */     ImageManager.getImage(Images.missionOver).draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY);
/* 114 */     oSB.setColor(Color.WHITE);
/*     */   }
/*     */   
/*     */   public int titleH() {
/* 118 */     return CFG.TEXT_HEIGHT + CFG.PADDING * 3;
/*     */   }
/*     */ 
/*     */   
/*     */   protected Color getColor(boolean isActive) {
/* 123 */     if (this.missionUnlocked) {
/* 124 */       return Colors.getColorPositive(isActive, getIsHovered());
/*     */     }
/* 126 */     if (this.missionCanBeUnlocked) {
/* 127 */       if (getIsHovered() || isActive) {
/* 128 */         return Colors.getColorTopStats2(isActive, getIsHovered());
/*     */       }
/*     */       
/* 131 */       return Colors.HOVER_GOLD;
/*     */     } 
/*     */ 
/*     */     
/* 135 */     return Colors.getColorTopStats2(isActive, getIsHovered());
/*     */   }
/*     */ 
/*     */   
/*     */   protected void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 140 */     Renderer.drawTextWithShadow(oSB, this.fontID, this.sText, getPosX() + getWidth() / 2 - getTextWidth() / 2 + iTranslateX, getPosY() + getHeight() - CFG.PADDING * 2 - getTextHeight() + iTranslateY, getColor(isActive));
/*     */   }
/*     */ 
/*     */   
/*     */   public void buildElementHover() {
/* 145 */     List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 146 */     List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */     
/* 148 */     nData.add(new MenuElement_HoverElement_Type_Title(Images.missions, "", ((Mission)MissionTree.lMissions.get(this.iMissionID)).Name, Colors.HOVER_GOLD, Game.lang.get("Mission") + (this.missionUnlocked ? (": " + Game.lang.get("Completed")) : ""), "", Colors.HOVER_RIGHT));
/* 149 */     nElements.add(new MenuElement_HoverElement(nData));
/* 150 */     nData.clear();
/*     */     
/* 152 */     String sInner = "- ";
/*     */     
/* 154 */     boolean addType = true;
/*     */     
/* 156 */     if (((Mission)MissionTree.lMissions.get(this.iMissionID)).event.desc.length() > 0) {
/* 157 */       nData.add(new MenuElement_HoverElement_Type_Text_Desc(Game.lang.get(((Mission)MissionTree.lMissions.get(this.iMissionID)).event.desc), CFG.FONT_REGULAR_SMALL, Colors.HOVER_LEFT2));
/* 158 */       nElements.add(new MenuElement_HoverElement(nData));
/* 159 */       nData.clear();
/*     */       
/* 161 */       nData.add(new MenuElement_HoverElement_Type_Line());
/* 162 */       nElements.add(new MenuElement_HoverElement(nData));
/* 163 */       nData.clear();
/*     */     } 
/*     */     
/*     */     try {
/*     */       int i;
/* 168 */       for (i = 0; i < ((Mission)MissionTree.lMissions.get(this.iMissionID)).event.triggersAnd.size(); i++) {
/* 169 */         int j; for (j = 0; j < ((EventTrigger)((Mission)MissionTree.lMissions.get(this.iMissionID)).event.triggersAnd.get(i)).triggersAnd.size(); j++) {
/* 170 */           if (((EventTrigger_Value)((EventTrigger)((Mission)MissionTree.lMissions.get(this.iMissionID)).event.triggersAnd.get(i)).triggersAnd.get(j)).getText().length() > 0) {
/* 171 */             if (addType) {
/* 172 */               addType = false;
/*     */             }
/*     */             
/* 175 */             nData.add(new MenuElement_HoverElement_Type_Text(sInner + ((EventTrigger_Value)((EventTrigger)((Mission)MissionTree.lMissions.get(this.iMissionID)).event.triggersAnd.get(i)).triggersAnd.get(j)).getText(), CFG.FONT_REGULAR_SMALL));
/* 176 */             nData.add(new MenuElement_HoverElement_Type_Text("" + ((EventTrigger_Value)((EventTrigger)((Mission)MissionTree.lMissions.get(this.iMissionID)).event.triggersAnd.get(i)).triggersAnd.get(j)).getText2(), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 177 */             nData.add(new MenuElement_HoverElement_Type_Text("" + ((EventTrigger_Value)((EventTrigger)((Mission)MissionTree.lMissions.get(this.iMissionID)).event.triggersAnd.get(i)).triggersAnd.get(j)).getText3(), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT2));
/*     */             
/* 179 */             if (((EventTrigger_Value)((EventTrigger)((Mission)MissionTree.lMissions.get(this.iMissionID)).event.triggersAnd.get(i)).triggersAnd.get(j)).getImage() > 0) {
/* 180 */               nData.add(new MenuElement_HoverElement_Type_Image(((EventTrigger_Value)((EventTrigger)((Mission)MissionTree.lMissions.get(this.iMissionID)).event.triggersAnd.get(i)).triggersAnd.get(j)).getImage(), CFG.PADDING, 0));
/*     */             }
/* 182 */             nData.add(new MenuElement_HoverElement_Type_Text(" (" + Game.lang.get("and") + ")", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/* 183 */             nElements.add(new MenuElement_HoverElement(nData));
/* 184 */             nData.clear();
/*     */           } 
/*     */         } 
/*     */         
/* 188 */         for (j = 0; j < ((EventTrigger)((Mission)MissionTree.lMissions.get(this.iMissionID)).event.triggersAnd.get(i)).triggersOr.size(); j++) {
/* 189 */           if (((EventTrigger_Value)((EventTrigger)((Mission)MissionTree.lMissions.get(this.iMissionID)).event.triggersAnd.get(i)).triggersOr.get(j)).getText().length() > 0) {
/* 190 */             if (addType) {
/* 191 */               addType = false;
/*     */             }
/*     */             
/* 194 */             nData.add(new MenuElement_HoverElement_Type_Text(sInner + ((EventTrigger_Value)((EventTrigger)((Mission)MissionTree.lMissions.get(this.iMissionID)).event.triggersAnd.get(i)).triggersOr.get(j)).getText(), CFG.FONT_REGULAR_SMALL));
/* 195 */             nData.add(new MenuElement_HoverElement_Type_Text("" + ((EventTrigger_Value)((EventTrigger)((Mission)MissionTree.lMissions.get(this.iMissionID)).event.triggersAnd.get(i)).triggersOr.get(j)).getText2(), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 196 */             nData.add(new MenuElement_HoverElement_Type_Text("" + ((EventTrigger_Value)((EventTrigger)((Mission)MissionTree.lMissions.get(this.iMissionID)).event.triggersAnd.get(i)).triggersOr.get(j)).getText3(), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT2));
/*     */             
/* 198 */             if (((EventTrigger_Value)((EventTrigger)((Mission)MissionTree.lMissions.get(this.iMissionID)).event.triggersAnd.get(i)).triggersOr.get(j)).getImage() > 0) {
/* 199 */               nData.add(new MenuElement_HoverElement_Type_Image(((EventTrigger_Value)((EventTrigger)((Mission)MissionTree.lMissions.get(this.iMissionID)).event.triggersAnd.get(i)).triggersOr.get(j)).getImage(), CFG.PADDING, 0));
/*     */             }
/* 201 */             nData.add(new MenuElement_HoverElement_Type_Text(" (" + Game.lang.get("or") + ")", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/* 202 */             nElements.add(new MenuElement_HoverElement(nData));
/* 203 */             nData.clear();
/*     */           } 
/*     */         } 
/*     */         
/* 207 */         for (j = 0; j < ((EventTrigger)((Mission)MissionTree.lMissions.get(this.iMissionID)).event.triggersAnd.get(i)).triggersAndNot.size(); j++) {
/* 208 */           if (((EventTrigger_Value)((EventTrigger)((Mission)MissionTree.lMissions.get(this.iMissionID)).event.triggersAnd.get(i)).triggersAndNot.get(j)).getText().length() > 0) {
/* 209 */             if (addType) {
/* 210 */               addType = false;
/*     */             }
/*     */             
/* 213 */             nData.add(new MenuElement_HoverElement_Type_Text(sInner + ((EventTrigger_Value)((EventTrigger)((Mission)MissionTree.lMissions.get(this.iMissionID)).event.triggersAnd.get(i)).triggersAndNot.get(j)).getText(), CFG.FONT_REGULAR_SMALL));
/* 214 */             nData.add(new MenuElement_HoverElement_Type_Text("" + ((EventTrigger_Value)((EventTrigger)((Mission)MissionTree.lMissions.get(this.iMissionID)).event.triggersAnd.get(i)).triggersAndNot.get(j)).getText2(), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 215 */             nData.add(new MenuElement_HoverElement_Type_Text("" + ((EventTrigger_Value)((EventTrigger)((Mission)MissionTree.lMissions.get(this.iMissionID)).event.triggersAnd.get(i)).triggersAndNot.get(j)).getText3(), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT2));
/*     */             
/* 217 */             if (((EventTrigger_Value)((EventTrigger)((Mission)MissionTree.lMissions.get(this.iMissionID)).event.triggersAnd.get(i)).triggersAndNot.get(j)).getImage() > 0) {
/* 218 */               nData.add(new MenuElement_HoverElement_Type_Image(((EventTrigger_Value)((EventTrigger)((Mission)MissionTree.lMissions.get(this.iMissionID)).event.triggersAnd.get(i)).triggersAndNot.get(j)).getImage(), CFG.PADDING, 0));
/*     */             }
/* 220 */             nData.add(new MenuElement_HoverElement_Type_Text(" (" + Game.lang.get("andNot") + ")", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/* 221 */             nElements.add(new MenuElement_HoverElement(nData));
/* 222 */             nData.clear();
/*     */           } 
/*     */         } 
/*     */         
/* 226 */         for (j = 0; j < ((EventTrigger)((Mission)MissionTree.lMissions.get(this.iMissionID)).event.triggersAnd.get(i)).triggersOrNot.size(); j++) {
/* 227 */           if (((EventTrigger_Value)((EventTrigger)((Mission)MissionTree.lMissions.get(this.iMissionID)).event.triggersAnd.get(i)).triggersOrNot.get(j)).getText().length() > 0) {
/* 228 */             if (addType) {
/* 229 */               addType = false;
/*     */             }
/*     */             
/* 232 */             nData.add(new MenuElement_HoverElement_Type_Text(sInner + ((EventTrigger_Value)((EventTrigger)((Mission)MissionTree.lMissions.get(this.iMissionID)).event.triggersAnd.get(i)).triggersOrNot.get(j)).getText(), CFG.FONT_REGULAR_SMALL));
/* 233 */             nData.add(new MenuElement_HoverElement_Type_Text("" + ((EventTrigger_Value)((EventTrigger)((Mission)MissionTree.lMissions.get(this.iMissionID)).event.triggersAnd.get(i)).triggersOrNot.get(j)).getText2(), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 234 */             nData.add(new MenuElement_HoverElement_Type_Text("" + ((EventTrigger_Value)((EventTrigger)((Mission)MissionTree.lMissions.get(this.iMissionID)).event.triggersAnd.get(i)).triggersOrNot.get(j)).getText3(), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT2));
/*     */             
/* 236 */             if (((EventTrigger_Value)((EventTrigger)((Mission)MissionTree.lMissions.get(this.iMissionID)).event.triggersAnd.get(i)).triggersOrNot.get(j)).getImage() > 0) {
/* 237 */               nData.add(new MenuElement_HoverElement_Type_Image(((EventTrigger_Value)((EventTrigger)((Mission)MissionTree.lMissions.get(this.iMissionID)).event.triggersAnd.get(i)).triggersOrNot.get(j)).getImage(), CFG.PADDING, 0));
/*     */             }
/* 239 */             nData.add(new MenuElement_HoverElement_Type_Text(" (" + Game.lang.get("orNot") + ")", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/* 240 */             nElements.add(new MenuElement_HoverElement(nData));
/* 241 */             nData.clear();
/*     */           } 
/*     */         } 
/*     */       } 
/*     */       
/* 246 */       addType = true;
/* 247 */       for (i = 0; i < ((Mission)MissionTree.lMissions.get(this.iMissionID)).event.triggersAndNot.size(); i++) {
/* 248 */         int j; for (j = 0; j < ((EventTrigger)((Mission)MissionTree.lMissions.get(this.iMissionID)).event.triggersAndNot.get(i)).triggersAnd.size(); j++) {
/* 249 */           if (((EventTrigger_Value)((EventTrigger)((Mission)MissionTree.lMissions.get(this.iMissionID)).event.triggersAndNot.get(i)).triggersAnd.get(j)).getText().length() > 0) {
/* 250 */             if (addType) {
/* 251 */               addType = false;
/*     */               
/* 253 */               nData.add(new MenuElement_HoverElement_Type_Text("" + Game.lang.get("andNot"), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/* 254 */               nElements.add(new MenuElement_HoverElement(nData));
/* 255 */               nData.clear();
/*     */             } 
/*     */             
/* 258 */             nData.add(new MenuElement_HoverElement_Type_Text(sInner + ((EventTrigger_Value)((EventTrigger)((Mission)MissionTree.lMissions.get(this.iMissionID)).event.triggersAndNot.get(i)).triggersAnd.get(j)).getText(), CFG.FONT_REGULAR_SMALL));
/* 259 */             nData.add(new MenuElement_HoverElement_Type_Text("" + ((EventTrigger_Value)((EventTrigger)((Mission)MissionTree.lMissions.get(this.iMissionID)).event.triggersAndNot.get(i)).triggersAnd.get(j)).getText2(), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 260 */             nData.add(new MenuElement_HoverElement_Type_Text("" + ((EventTrigger_Value)((EventTrigger)((Mission)MissionTree.lMissions.get(this.iMissionID)).event.triggersAndNot.get(i)).triggersAnd.get(j)).getText3(), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT2));
/*     */             
/* 262 */             if (((EventTrigger_Value)((EventTrigger)((Mission)MissionTree.lMissions.get(this.iMissionID)).event.triggersAndNot.get(i)).triggersAnd.get(j)).getImage() > 0) {
/* 263 */               nData.add(new MenuElement_HoverElement_Type_Image(((EventTrigger_Value)((EventTrigger)((Mission)MissionTree.lMissions.get(this.iMissionID)).event.triggersAndNot.get(i)).triggersAnd.get(j)).getImage(), CFG.PADDING, 0));
/*     */             }
/* 265 */             nData.add(new MenuElement_HoverElement_Type_Text(" (" + Game.lang.get("and") + ")", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/* 266 */             nElements.add(new MenuElement_HoverElement(nData));
/* 267 */             nData.clear();
/*     */           } 
/*     */         } 
/*     */         
/* 271 */         for (j = 0; j < ((EventTrigger)((Mission)MissionTree.lMissions.get(this.iMissionID)).event.triggersAndNot.get(i)).triggersOr.size(); j++) {
/* 272 */           if (((EventTrigger_Value)((EventTrigger)((Mission)MissionTree.lMissions.get(this.iMissionID)).event.triggersAndNot.get(i)).triggersOr.get(j)).getText().length() > 0) {
/* 273 */             if (addType) {
/* 274 */               addType = false;
/*     */               
/* 276 */               nData.add(new MenuElement_HoverElement_Type_Text("" + Game.lang.get("andNot"), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/* 277 */               nElements.add(new MenuElement_HoverElement(nData));
/* 278 */               nData.clear();
/*     */             } 
/*     */             
/* 281 */             nData.add(new MenuElement_HoverElement_Type_Text(sInner + ((EventTrigger_Value)((EventTrigger)((Mission)MissionTree.lMissions.get(this.iMissionID)).event.triggersAndNot.get(i)).triggersOr.get(j)).getText(), CFG.FONT_REGULAR_SMALL));
/* 282 */             nData.add(new MenuElement_HoverElement_Type_Text("" + ((EventTrigger_Value)((EventTrigger)((Mission)MissionTree.lMissions.get(this.iMissionID)).event.triggersAndNot.get(i)).triggersOr.get(j)).getText2(), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 283 */             nData.add(new MenuElement_HoverElement_Type_Text("" + ((EventTrigger_Value)((EventTrigger)((Mission)MissionTree.lMissions.get(this.iMissionID)).event.triggersAndNot.get(i)).triggersOr.get(j)).getText3(), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT2));
/*     */             
/* 285 */             if (((EventTrigger_Value)((EventTrigger)((Mission)MissionTree.lMissions.get(this.iMissionID)).event.triggersAndNot.get(i)).triggersOr.get(j)).getImage() > 0) {
/* 286 */               nData.add(new MenuElement_HoverElement_Type_Image(((EventTrigger_Value)((EventTrigger)((Mission)MissionTree.lMissions.get(this.iMissionID)).event.triggersAndNot.get(i)).triggersOr.get(j)).getImage(), CFG.PADDING, 0));
/*     */             }
/* 288 */             nData.add(new MenuElement_HoverElement_Type_Text(" (" + Game.lang.get("or") + ")", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/* 289 */             nElements.add(new MenuElement_HoverElement(nData));
/* 290 */             nData.clear();
/*     */           } 
/*     */         } 
/*     */         
/* 294 */         for (j = 0; j < ((EventTrigger)((Mission)MissionTree.lMissions.get(this.iMissionID)).event.triggersAndNot.get(i)).triggersAndNot.size(); j++) {
/* 295 */           if (((EventTrigger_Value)((EventTrigger)((Mission)MissionTree.lMissions.get(this.iMissionID)).event.triggersAndNot.get(i)).triggersAndNot.get(j)).getText().length() > 0) {
/* 296 */             if (addType) {
/* 297 */               addType = false;
/*     */               
/* 299 */               nData.add(new MenuElement_HoverElement_Type_Text("" + Game.lang.get("andNot"), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/* 300 */               nElements.add(new MenuElement_HoverElement(nData));
/* 301 */               nData.clear();
/*     */             } 
/*     */             
/* 304 */             nData.add(new MenuElement_HoverElement_Type_Text(sInner + ((EventTrigger_Value)((EventTrigger)((Mission)MissionTree.lMissions.get(this.iMissionID)).event.triggersAndNot.get(i)).triggersAndNot.get(j)).getText(), CFG.FONT_REGULAR_SMALL));
/* 305 */             nData.add(new MenuElement_HoverElement_Type_Text("" + ((EventTrigger_Value)((EventTrigger)((Mission)MissionTree.lMissions.get(this.iMissionID)).event.triggersAndNot.get(i)).triggersAndNot.get(j)).getText2(), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 306 */             nData.add(new MenuElement_HoverElement_Type_Text("" + ((EventTrigger_Value)((EventTrigger)((Mission)MissionTree.lMissions.get(this.iMissionID)).event.triggersAndNot.get(i)).triggersAndNot.get(j)).getText3(), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT2));
/*     */             
/* 308 */             if (((EventTrigger_Value)((EventTrigger)((Mission)MissionTree.lMissions.get(this.iMissionID)).event.triggersAndNot.get(i)).triggersAndNot.get(j)).getImage() > 0) {
/* 309 */               nData.add(new MenuElement_HoverElement_Type_Image(((EventTrigger_Value)((EventTrigger)((Mission)MissionTree.lMissions.get(this.iMissionID)).event.triggersAndNot.get(i)).triggersAndNot.get(j)).getImage(), CFG.PADDING, 0));
/*     */             }
/* 311 */             nData.add(new MenuElement_HoverElement_Type_Text(" (" + Game.lang.get("andNot") + ")", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/* 312 */             nElements.add(new MenuElement_HoverElement(nData));
/* 313 */             nData.clear();
/*     */           } 
/*     */         } 
/*     */         
/* 317 */         for (j = 0; j < ((EventTrigger)((Mission)MissionTree.lMissions.get(this.iMissionID)).event.triggersAndNot.get(i)).triggersOrNot.size(); j++) {
/* 318 */           if (((EventTrigger_Value)((EventTrigger)((Mission)MissionTree.lMissions.get(this.iMissionID)).event.triggersAndNot.get(i)).triggersOrNot.get(j)).getText().length() > 0) {
/* 319 */             if (addType) {
/* 320 */               addType = false;
/*     */               
/* 322 */               nData.add(new MenuElement_HoverElement_Type_Text("" + Game.lang.get("andNot"), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/* 323 */               nElements.add(new MenuElement_HoverElement(nData));
/* 324 */               nData.clear();
/*     */             } 
/*     */             
/* 327 */             nData.add(new MenuElement_HoverElement_Type_Text(sInner + ((EventTrigger_Value)((EventTrigger)((Mission)MissionTree.lMissions.get(this.iMissionID)).event.triggersAndNot.get(i)).triggersOrNot.get(j)).getText(), CFG.FONT_REGULAR_SMALL));
/* 328 */             nData.add(new MenuElement_HoverElement_Type_Text("" + ((EventTrigger_Value)((EventTrigger)((Mission)MissionTree.lMissions.get(this.iMissionID)).event.triggersAndNot.get(i)).triggersOrNot.get(j)).getText2(), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 329 */             nData.add(new MenuElement_HoverElement_Type_Text("" + ((EventTrigger_Value)((EventTrigger)((Mission)MissionTree.lMissions.get(this.iMissionID)).event.triggersAndNot.get(i)).triggersOrNot.get(j)).getText3(), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT2));
/*     */             
/* 331 */             if (((EventTrigger_Value)((EventTrigger)((Mission)MissionTree.lMissions.get(this.iMissionID)).event.triggersAndNot.get(i)).triggersOrNot.get(j)).getImage() > 0) {
/* 332 */               nData.add(new MenuElement_HoverElement_Type_Image(((EventTrigger_Value)((EventTrigger)((Mission)MissionTree.lMissions.get(this.iMissionID)).event.triggersAndNot.get(i)).triggersOrNot.get(j)).getImage(), CFG.PADDING, 0));
/*     */             }
/* 334 */             nData.add(new MenuElement_HoverElement_Type_Text(" (" + Game.lang.get("orNot") + ")", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/* 335 */             nElements.add(new MenuElement_HoverElement(nData));
/* 336 */             nData.clear();
/*     */           } 
/*     */         } 
/*     */       } 
/*     */       
/* 341 */       addType = true;
/* 342 */       for (i = 0; i < ((Mission)MissionTree.lMissions.get(this.iMissionID)).event.triggersOr.size(); i++) {
/* 343 */         int j; for (j = 0; j < ((EventTrigger)((Mission)MissionTree.lMissions.get(this.iMissionID)).event.triggersOr.get(i)).triggersAnd.size(); j++) {
/* 344 */           if (((EventTrigger_Value)((EventTrigger)((Mission)MissionTree.lMissions.get(this.iMissionID)).event.triggersOr.get(i)).triggersAnd.get(j)).getText().length() > 0) {
/* 345 */             if (addType) {
/* 346 */               addType = false;
/*     */               
/* 348 */               nData.add(new MenuElement_HoverElement_Type_Text("" + Game.lang.get("or"), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/* 349 */               nElements.add(new MenuElement_HoverElement(nData));
/* 350 */               nData.clear();
/*     */             } 
/*     */             
/* 353 */             nData.add(new MenuElement_HoverElement_Type_Text(sInner + ((EventTrigger_Value)((EventTrigger)((Mission)MissionTree.lMissions.get(this.iMissionID)).event.triggersOr.get(i)).triggersAnd.get(j)).getText(), CFG.FONT_REGULAR_SMALL));
/* 354 */             nData.add(new MenuElement_HoverElement_Type_Text("" + ((EventTrigger_Value)((EventTrigger)((Mission)MissionTree.lMissions.get(this.iMissionID)).event.triggersOr.get(i)).triggersAnd.get(j)).getText2(), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 355 */             nData.add(new MenuElement_HoverElement_Type_Text("" + ((EventTrigger_Value)((EventTrigger)((Mission)MissionTree.lMissions.get(this.iMissionID)).event.triggersOr.get(i)).triggersAnd.get(j)).getText3(), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT2));
/*     */             
/* 357 */             if (((EventTrigger_Value)((EventTrigger)((Mission)MissionTree.lMissions.get(this.iMissionID)).event.triggersOr.get(i)).triggersAnd.get(j)).getImage() > 0) {
/* 358 */               nData.add(new MenuElement_HoverElement_Type_Image(((EventTrigger_Value)((EventTrigger)((Mission)MissionTree.lMissions.get(this.iMissionID)).event.triggersOr.get(i)).triggersAnd.get(j)).getImage(), CFG.PADDING, 0));
/*     */             }
/* 360 */             nData.add(new MenuElement_HoverElement_Type_Text(" (" + Game.lang.get("and") + ")", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/* 361 */             nElements.add(new MenuElement_HoverElement(nData));
/* 362 */             nData.clear();
/*     */           } 
/*     */         } 
/*     */         
/* 366 */         for (j = 0; j < ((EventTrigger)((Mission)MissionTree.lMissions.get(this.iMissionID)).event.triggersOr.get(i)).triggersOr.size(); j++) {
/* 367 */           if (((EventTrigger_Value)((EventTrigger)((Mission)MissionTree.lMissions.get(this.iMissionID)).event.triggersOr.get(i)).triggersOr.get(j)).getText().length() > 0) {
/* 368 */             if (addType) {
/* 369 */               addType = false;
/*     */               
/* 371 */               nData.add(new MenuElement_HoverElement_Type_Text("" + Game.lang.get("or"), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/* 372 */               nElements.add(new MenuElement_HoverElement(nData));
/* 373 */               nData.clear();
/*     */             } 
/*     */             
/* 376 */             nData.add(new MenuElement_HoverElement_Type_Text(sInner + ((EventTrigger_Value)((EventTrigger)((Mission)MissionTree.lMissions.get(this.iMissionID)).event.triggersOr.get(i)).triggersOr.get(j)).getText(), CFG.FONT_REGULAR_SMALL));
/* 377 */             nData.add(new MenuElement_HoverElement_Type_Text("" + ((EventTrigger_Value)((EventTrigger)((Mission)MissionTree.lMissions.get(this.iMissionID)).event.triggersOr.get(i)).triggersOr.get(j)).getText2(), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 378 */             nData.add(new MenuElement_HoverElement_Type_Text("" + ((EventTrigger_Value)((EventTrigger)((Mission)MissionTree.lMissions.get(this.iMissionID)).event.triggersOr.get(i)).triggersOr.get(j)).getText3(), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT2));
/*     */             
/* 380 */             if (((EventTrigger_Value)((EventTrigger)((Mission)MissionTree.lMissions.get(this.iMissionID)).event.triggersOr.get(i)).triggersOr.get(j)).getImage() > 0) {
/* 381 */               nData.add(new MenuElement_HoverElement_Type_Image(((EventTrigger_Value)((EventTrigger)((Mission)MissionTree.lMissions.get(this.iMissionID)).event.triggersOr.get(i)).triggersOr.get(j)).getImage(), CFG.PADDING, 0));
/*     */             }
/* 383 */             nData.add(new MenuElement_HoverElement_Type_Text(" (" + Game.lang.get("or") + ")", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/* 384 */             nElements.add(new MenuElement_HoverElement(nData));
/* 385 */             nData.clear();
/*     */           } 
/*     */         } 
/*     */         
/* 389 */         for (j = 0; j < ((EventTrigger)((Mission)MissionTree.lMissions.get(this.iMissionID)).event.triggersOr.get(i)).triggersAndNot.size(); j++) {
/* 390 */           if (((EventTrigger_Value)((EventTrigger)((Mission)MissionTree.lMissions.get(this.iMissionID)).event.triggersOr.get(i)).triggersAndNot.get(j)).getText().length() > 0) {
/* 391 */             if (addType) {
/* 392 */               addType = false;
/*     */               
/* 394 */               nData.add(new MenuElement_HoverElement_Type_Text("" + Game.lang.get("or"), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/* 395 */               nElements.add(new MenuElement_HoverElement(nData));
/* 396 */               nData.clear();
/*     */             } 
/*     */             
/* 399 */             nData.add(new MenuElement_HoverElement_Type_Text(sInner + ((EventTrigger_Value)((EventTrigger)((Mission)MissionTree.lMissions.get(this.iMissionID)).event.triggersOr.get(i)).triggersAndNot.get(j)).getText(), CFG.FONT_REGULAR_SMALL));
/* 400 */             nData.add(new MenuElement_HoverElement_Type_Text("" + ((EventTrigger_Value)((EventTrigger)((Mission)MissionTree.lMissions.get(this.iMissionID)).event.triggersOr.get(i)).triggersAndNot.get(j)).getText2(), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 401 */             nData.add(new MenuElement_HoverElement_Type_Text("" + ((EventTrigger_Value)((EventTrigger)((Mission)MissionTree.lMissions.get(this.iMissionID)).event.triggersOr.get(i)).triggersAndNot.get(j)).getText3(), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT2));
/*     */             
/* 403 */             if (((EventTrigger_Value)((EventTrigger)((Mission)MissionTree.lMissions.get(this.iMissionID)).event.triggersOr.get(i)).triggersAndNot.get(j)).getImage() > 0) {
/* 404 */               nData.add(new MenuElement_HoverElement_Type_Image(((EventTrigger_Value)((EventTrigger)((Mission)MissionTree.lMissions.get(this.iMissionID)).event.triggersOr.get(i)).triggersAndNot.get(j)).getImage(), CFG.PADDING, 0));
/*     */             }
/* 406 */             nData.add(new MenuElement_HoverElement_Type_Text(" (" + Game.lang.get("andNot") + ")", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/* 407 */             nElements.add(new MenuElement_HoverElement(nData));
/* 408 */             nData.clear();
/*     */           } 
/*     */         } 
/*     */         
/* 412 */         for (j = 0; j < ((EventTrigger)((Mission)MissionTree.lMissions.get(this.iMissionID)).event.triggersOr.get(i)).triggersOrNot.size(); j++) {
/* 413 */           if (((EventTrigger_Value)((EventTrigger)((Mission)MissionTree.lMissions.get(this.iMissionID)).event.triggersOr.get(i)).triggersOrNot.get(j)).getText().length() > 0) {
/* 414 */             if (addType) {
/* 415 */               addType = false;
/*     */               
/* 417 */               nData.add(new MenuElement_HoverElement_Type_Text("" + Game.lang.get("or"), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/* 418 */               nElements.add(new MenuElement_HoverElement(nData));
/* 419 */               nData.clear();
/*     */             } 
/*     */             
/* 422 */             nData.add(new MenuElement_HoverElement_Type_Text(sInner + ((EventTrigger_Value)((EventTrigger)((Mission)MissionTree.lMissions.get(this.iMissionID)).event.triggersOr.get(i)).triggersOrNot.get(j)).getText(), CFG.FONT_REGULAR_SMALL));
/* 423 */             nData.add(new MenuElement_HoverElement_Type_Text("" + ((EventTrigger_Value)((EventTrigger)((Mission)MissionTree.lMissions.get(this.iMissionID)).event.triggersOr.get(i)).triggersOrNot.get(j)).getText2(), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 424 */             nData.add(new MenuElement_HoverElement_Type_Text("" + ((EventTrigger_Value)((EventTrigger)((Mission)MissionTree.lMissions.get(this.iMissionID)).event.triggersOr.get(i)).triggersOrNot.get(j)).getText3(), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT2));
/*     */             
/* 426 */             if (((EventTrigger_Value)((EventTrigger)((Mission)MissionTree.lMissions.get(this.iMissionID)).event.triggersOr.get(i)).triggersOrNot.get(j)).getImage() > 0) {
/* 427 */               nData.add(new MenuElement_HoverElement_Type_Image(((EventTrigger_Value)((EventTrigger)((Mission)MissionTree.lMissions.get(this.iMissionID)).event.triggersOr.get(i)).triggersOrNot.get(j)).getImage(), CFG.PADDING, 0));
/*     */             }
/* 429 */             nData.add(new MenuElement_HoverElement_Type_Text(" (" + Game.lang.get("orNot") + ")", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/* 430 */             nElements.add(new MenuElement_HoverElement(nData));
/* 431 */             nData.clear();
/*     */           } 
/*     */         } 
/*     */       } 
/*     */       
/* 436 */       addType = true;
/* 437 */       for (i = 0; i < ((Mission)MissionTree.lMissions.get(this.iMissionID)).event.triggersOrNot.size(); i++) {
/* 438 */         int j; for (j = 0; j < ((EventTrigger)((Mission)MissionTree.lMissions.get(this.iMissionID)).event.triggersOrNot.get(i)).triggersAnd.size(); j++) {
/* 439 */           if (((EventTrigger_Value)((EventTrigger)((Mission)MissionTree.lMissions.get(this.iMissionID)).event.triggersOrNot.get(i)).triggersAnd.get(j)).getText().length() > 0) {
/* 440 */             if (addType) {
/* 441 */               addType = false;
/*     */               
/* 443 */               nData.add(new MenuElement_HoverElement_Type_Text("" + Game.lang.get("orNot"), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/* 444 */               nElements.add(new MenuElement_HoverElement(nData));
/* 445 */               nData.clear();
/*     */             } 
/*     */             
/* 448 */             nData.add(new MenuElement_HoverElement_Type_Text(sInner + ((EventTrigger_Value)((EventTrigger)((Mission)MissionTree.lMissions.get(this.iMissionID)).event.triggersOrNot.get(i)).triggersAnd.get(j)).getText(), CFG.FONT_REGULAR_SMALL));
/* 449 */             nData.add(new MenuElement_HoverElement_Type_Text("" + ((EventTrigger_Value)((EventTrigger)((Mission)MissionTree.lMissions.get(this.iMissionID)).event.triggersOrNot.get(i)).triggersAnd.get(j)).getText2(), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 450 */             nData.add(new MenuElement_HoverElement_Type_Text("" + ((EventTrigger_Value)((EventTrigger)((Mission)MissionTree.lMissions.get(this.iMissionID)).event.triggersOrNot.get(i)).triggersAnd.get(j)).getText3(), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT2));
/*     */             
/* 452 */             if (((EventTrigger_Value)((EventTrigger)((Mission)MissionTree.lMissions.get(this.iMissionID)).event.triggersOrNot.get(i)).triggersAnd.get(j)).getImage() > 0) {
/* 453 */               nData.add(new MenuElement_HoverElement_Type_Image(((EventTrigger_Value)((EventTrigger)((Mission)MissionTree.lMissions.get(this.iMissionID)).event.triggersOrNot.get(i)).triggersAnd.get(j)).getImage(), CFG.PADDING, 0));
/*     */             }
/* 455 */             nData.add(new MenuElement_HoverElement_Type_Text(" (" + Game.lang.get("and") + ")", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/* 456 */             nElements.add(new MenuElement_HoverElement(nData));
/* 457 */             nData.clear();
/*     */           } 
/*     */         } 
/*     */         
/* 461 */         for (j = 0; j < ((EventTrigger)((Mission)MissionTree.lMissions.get(this.iMissionID)).event.triggersOrNot.get(i)).triggersOr.size(); j++) {
/* 462 */           if (((EventTrigger_Value)((EventTrigger)((Mission)MissionTree.lMissions.get(this.iMissionID)).event.triggersOrNot.get(i)).triggersOr.get(j)).getText().length() > 0) {
/* 463 */             if (addType) {
/* 464 */               addType = false;
/*     */               
/* 466 */               nData.add(new MenuElement_HoverElement_Type_Text("" + Game.lang.get("orNot"), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/* 467 */               nElements.add(new MenuElement_HoverElement(nData));
/* 468 */               nData.clear();
/*     */             } 
/*     */             
/* 471 */             nData.add(new MenuElement_HoverElement_Type_Text(sInner + ((EventTrigger_Value)((EventTrigger)((Mission)MissionTree.lMissions.get(this.iMissionID)).event.triggersOrNot.get(i)).triggersOr.get(j)).getText(), CFG.FONT_REGULAR_SMALL));
/* 472 */             nData.add(new MenuElement_HoverElement_Type_Text("" + ((EventTrigger_Value)((EventTrigger)((Mission)MissionTree.lMissions.get(this.iMissionID)).event.triggersOrNot.get(i)).triggersOr.get(j)).getText2(), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 473 */             nData.add(new MenuElement_HoverElement_Type_Text("" + ((EventTrigger_Value)((EventTrigger)((Mission)MissionTree.lMissions.get(this.iMissionID)).event.triggersOrNot.get(i)).triggersOr.get(j)).getText3(), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT2));
/*     */             
/* 475 */             if (((EventTrigger_Value)((EventTrigger)((Mission)MissionTree.lMissions.get(this.iMissionID)).event.triggersOrNot.get(i)).triggersOr.get(j)).getImage() > 0) {
/* 476 */               nData.add(new MenuElement_HoverElement_Type_Image(((EventTrigger_Value)((EventTrigger)((Mission)MissionTree.lMissions.get(this.iMissionID)).event.triggersOrNot.get(i)).triggersOr.get(j)).getImage(), CFG.PADDING, 0));
/*     */             }
/* 478 */             nData.add(new MenuElement_HoverElement_Type_Text(" (" + Game.lang.get("or") + ")", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/* 479 */             nElements.add(new MenuElement_HoverElement(nData));
/* 480 */             nData.clear();
/*     */           } 
/*     */         } 
/*     */         
/* 484 */         for (j = 0; j < ((EventTrigger)((Mission)MissionTree.lMissions.get(this.iMissionID)).event.triggersOrNot.get(i)).triggersAndNot.size(); j++) {
/* 485 */           if (((EventTrigger_Value)((EventTrigger)((Mission)MissionTree.lMissions.get(this.iMissionID)).event.triggersOrNot.get(i)).triggersAndNot.get(j)).getText().length() > 0) {
/* 486 */             if (addType) {
/* 487 */               addType = false;
/*     */               
/* 489 */               nData.add(new MenuElement_HoverElement_Type_Text("" + Game.lang.get("orNot"), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/* 490 */               nElements.add(new MenuElement_HoverElement(nData));
/* 491 */               nData.clear();
/*     */             } 
/*     */             
/* 494 */             nData.add(new MenuElement_HoverElement_Type_Text(sInner + ((EventTrigger_Value)((EventTrigger)((Mission)MissionTree.lMissions.get(this.iMissionID)).event.triggersOrNot.get(i)).triggersAndNot.get(j)).getText(), CFG.FONT_REGULAR_SMALL));
/* 495 */             nData.add(new MenuElement_HoverElement_Type_Text("" + ((EventTrigger_Value)((EventTrigger)((Mission)MissionTree.lMissions.get(this.iMissionID)).event.triggersOrNot.get(i)).triggersAndNot.get(j)).getText2(), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 496 */             nData.add(new MenuElement_HoverElement_Type_Text("" + ((EventTrigger_Value)((EventTrigger)((Mission)MissionTree.lMissions.get(this.iMissionID)).event.triggersOrNot.get(i)).triggersAndNot.get(j)).getText3(), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT2));
/*     */             
/* 498 */             if (((EventTrigger_Value)((EventTrigger)((Mission)MissionTree.lMissions.get(this.iMissionID)).event.triggersOrNot.get(i)).triggersAndNot.get(j)).getImage() > 0) {
/* 499 */               nData.add(new MenuElement_HoverElement_Type_Image(((EventTrigger_Value)((EventTrigger)((Mission)MissionTree.lMissions.get(this.iMissionID)).event.triggersOrNot.get(i)).triggersAndNot.get(j)).getImage(), CFG.PADDING, 0));
/*     */             }
/* 501 */             nData.add(new MenuElement_HoverElement_Type_Text(" (" + Game.lang.get("andNot") + ")", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/* 502 */             nElements.add(new MenuElement_HoverElement(nData));
/* 503 */             nData.clear();
/*     */           } 
/*     */         } 
/*     */         
/* 507 */         for (j = 0; j < ((EventTrigger)((Mission)MissionTree.lMissions.get(this.iMissionID)).event.triggersOrNot.get(i)).triggersOrNot.size(); j++) {
/* 508 */           if (((EventTrigger_Value)((EventTrigger)((Mission)MissionTree.lMissions.get(this.iMissionID)).event.triggersOrNot.get(i)).triggersOrNot.get(j)).getText().length() > 0) {
/* 509 */             if (addType) {
/* 510 */               addType = false;
/*     */               
/* 512 */               nData.add(new MenuElement_HoverElement_Type_Text("" + Game.lang.get("orNot"), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/* 513 */               nElements.add(new MenuElement_HoverElement(nData));
/* 514 */               nData.clear();
/*     */             } 
/*     */             
/* 517 */             nData.add(new MenuElement_HoverElement_Type_Text(sInner + ((EventTrigger_Value)((EventTrigger)((Mission)MissionTree.lMissions.get(this.iMissionID)).event.triggersOrNot.get(i)).triggersOrNot.get(j)).getText(), CFG.FONT_REGULAR_SMALL));
/* 518 */             nData.add(new MenuElement_HoverElement_Type_Text("" + ((EventTrigger_Value)((EventTrigger)((Mission)MissionTree.lMissions.get(this.iMissionID)).event.triggersOrNot.get(i)).triggersOrNot.get(j)).getText2(), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 519 */             nData.add(new MenuElement_HoverElement_Type_Text("" + ((EventTrigger_Value)((EventTrigger)((Mission)MissionTree.lMissions.get(this.iMissionID)).event.triggersOrNot.get(i)).triggersOrNot.get(j)).getText3(), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT2));
/*     */             
/* 521 */             if (((EventTrigger_Value)((EventTrigger)((Mission)MissionTree.lMissions.get(this.iMissionID)).event.triggersOrNot.get(i)).triggersOrNot.get(j)).getImage() > 0) {
/* 522 */               nData.add(new MenuElement_HoverElement_Type_Image(((EventTrigger_Value)((EventTrigger)((Mission)MissionTree.lMissions.get(this.iMissionID)).event.triggersOrNot.get(i)).triggersOrNot.get(j)).getImage(), CFG.PADDING, 0));
/*     */             }
/* 524 */             nData.add(new MenuElement_HoverElement_Type_Text(" (" + Game.lang.get("orNot") + ")", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/* 525 */             nElements.add(new MenuElement_HoverElement(nData));
/* 526 */             nData.clear();
/*     */           } 
/*     */         } 
/*     */       } 
/* 530 */     } catch (Exception ex) {
/* 531 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */     
/* 534 */     this.menuElementHover = new MenuElement_Hover(nElements);
/*     */   }
/*     */ 
/*     */   
/*     */   public int getSFX() {
/* 539 */     return SoundsManager.SOUND_CLICK_TOP;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getCurrent() {
/* 544 */     return this.iMissionID;
/*     */   }
/*     */ 
/*     */   
/*     */   public void actionElement() {
/* 549 */     if (MissionTree.canRunMission(Game.player.iCivID, this.iMissionID)) {
/* 550 */       InGame_Info.iCivID = Game.player.iCivID;
/* 551 */       InGame_Info.iCivID2 = 0;
/*     */       
/* 553 */       Game.menuManager.rebuildInGame_Info(((Mission)MissionTree.lMissions.get(this.iMissionID)).Name, Game.lang.get("Mission"));
/* 554 */       InGame_Info.imgID = Images.infoCrown;
/*     */       
/* 556 */       Game.menuManager.setVisibleInGame_MissionTree(false);
/*     */       
/* 558 */       EventsManager.updateRandomProvinceID(Game.player.iCivID);
/*     */       
/* 560 */       MissionTree.runMission(Game.player.iCivID, this.iMissionID);
/*     */     
/*     */     }
/* 563 */     else if (!MissionTree.canRunMission_PreviousMissions(Game.player.iCivID, this.iMissionID)) {
/* 564 */       Game.menuManager.addToast_Error(Game.lang.get("CompleteThePreviousMissionFirst"), Images.missions);
/*     */     
/*     */     }
/* 567 */     else if (MissionTree.haveUnlockedMission(Game.player.iCivID, this.iMissionID)) {
/* 568 */       Game.menuManager.addToast_Error(Game.lang.get("AlreadyUnlocked"), Images.missions);
/*     */     } else {
/*     */       
/* 571 */       Game.menuManager.addToast_Error(Game.lang.get("RequirementsNotMet"), Images.missions);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\button\ButtonMissionTree.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */