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
/*     */ public class ButtonMissionTreeCiv
/*     */   extends Button {
/*     */   public int iMissionID;
/*     */   public int iImageID;
/*     */   public boolean missionUnlocked;
/*     */   public boolean missionCanBeUnlocked;
/*     */   
/*     */   public ButtonMissionTreeCiv(int iMissionID, int iImageID, int iPosX, int iPosY, boolean missionUnlocked, boolean missionCanBeUnlocked) {
/*  39 */     init(iMissionID, iImageID, iPosX, iPosY);
/*     */     
/*  41 */     this.missionUnlocked = missionUnlocked;
/*  42 */     this.missionCanBeUnlocked = missionCanBeUnlocked;
/*     */   }
/*     */   
/*     */   public void init(int iMissionID, int iImageID, int iPosX, int iPosY) {
/*  46 */     this.iMissionID = iMissionID;
/*  47 */     this.iImageID = iImageID;
/*     */     
/*  49 */     this.fontID = CFG.FONT_REGULAR;
/*  50 */     init(((Mission)(Game.getCiv(Game.player.iCivID)).lMissions.get(iMissionID)).Name, this.fontID, this.iTextPositionX, iPosX, iPosY, MissionTree.iMissionWidth, MissionTree.iMissionHeight, true, true, false, false);
/*     */     
/*  52 */     int tWMax = 0;
/*  53 */     while (this.iTextWidth >= getWidth() - CFG.PADDING * 2 && getText().length() > 5 && ++tWMax < 100) {
/*  54 */       setText(getText().substring(0, Math.max(1, getText().length() - 3)) + ".");
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   protected void drawButtonBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/*  60 */     oSB.setShader(Renderer.shaderAlpha);
/*     */     
/*     */     try {
/*  63 */       ((Image)MissionTree.missionImagesCivs.get(this.iImageID)).getTexture().bind(1);
/*  64 */       Gdx.gl.glActiveTexture(33984);
/*     */       
/*  66 */       ImageManager.getImage(Images.missionMask).draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY);
/*  67 */     } catch (Exception ex) {
/*  68 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */     
/*  71 */     oSB.flush();
/*  72 */     oSB.setShader(Renderer.shaderDefault);
/*     */ 
/*     */     
/*  75 */     int nH = CFG.PADDING * 4 + getTextHeight();
/*     */     
/*  77 */     if (this.missionUnlocked) {
/*  78 */       oSB.setColor(new Color(Colors.COLOR_NOTIFICATION_BG_GREEN.r, Colors.COLOR_NOTIFICATION_BG_GREEN.g, Colors.COLOR_NOTIFICATION_BG_GREEN.b, 0.7F));
/*  79 */       Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - nH + iTranslateY, getWidth(), nH);
/*     */       
/*  81 */       oSB.setColor(new Color(Colors.COLOR_NOTIFICATION_OVER_GREEN.r, Colors.COLOR_NOTIFICATION_OVER_GREEN.g, Colors.COLOR_NOTIFICATION_OVER_GREEN.b, 0.5F));
/*  82 */       ImageManager.getImage(Images.gradientVertical).draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - nH + iTranslateY, getWidth(), nH, false, false);
/*     */       
/*  84 */       oSB.setColor(new Color(Colors.COLOR_NOTIFICATION_OVER_GREEN.r, Colors.COLOR_NOTIFICATION_OVER_GREEN.g, Colors.COLOR_NOTIFICATION_OVER_GREEN.b, 0.55F));
/*  85 */       Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - nH + iTranslateY, getWidth(), nH, false, false);
/*     */       
/*  87 */       Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - nH + iTranslateY, getWidth(), CFG.PADDING, false, false);
/*  88 */       Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - CFG.PADDING + iTranslateY, getWidth(), CFG.PADDING, false, true);
/*     */       
/*  90 */       oSB.setColor(new Color(Colors.COLOR_NOTIFICATION_BG_GREEN.r, Colors.COLOR_NOTIFICATION_BG_GREEN.g, Colors.COLOR_NOTIFICATION_BG_GREEN.b, 0.75F));
/*  91 */       Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - nH + iTranslateY, getWidth(), 1);
/*     */     } else {
/*     */       
/*  94 */       oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, 0.7F));
/*  95 */       Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - nH + iTranslateY, getWidth(), nH);
/*     */       
/*  97 */       oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, 0.5F));
/*  98 */       ImageManager.getImage(Images.gradientVertical).draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - nH + iTranslateY, getWidth(), nH, false, false);
/*     */       
/* 100 */       oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, 0.55F));
/* 101 */       Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - nH + iTranslateY, getWidth(), nH, false, false);
/*     */       
/* 103 */       Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - nH + iTranslateY, getWidth(), CFG.PADDING, false, false);
/* 104 */       Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - CFG.PADDING + iTranslateY, getWidth(), CFG.PADDING, false, true);
/*     */       
/* 106 */       oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.75F));
/* 107 */       Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - nH + iTranslateY, getWidth(), 1);
/*     */     } 
/*     */     
/* 110 */     oSB.setColor(new Color(1.0F, 1.0F, 1.0F, 0.2F));
/* 111 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - nH + 1 + iTranslateY, getWidth(), 1);
/*     */     
/* 113 */     oSB.setColor(Color.WHITE);
/*     */     
/* 115 */     ImageManager.getImage(Images.missionOver).draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY);
/* 116 */     oSB.setColor(Color.WHITE);
/*     */   }
/*     */   
/*     */   public int titleH() {
/* 120 */     return CFG.TEXT_HEIGHT + CFG.PADDING * 3;
/*     */   }
/*     */ 
/*     */   
/*     */   protected Color getColor(boolean isActive) {
/* 125 */     if (this.missionUnlocked) {
/* 126 */       return Colors.getColorPositive(isActive, getIsHovered());
/*     */     }
/* 128 */     if (this.missionCanBeUnlocked) {
/* 129 */       if (getIsHovered() || isActive) {
/* 130 */         return Colors.getColorTopStats2(isActive, getIsHovered());
/*     */       }
/*     */       
/* 133 */       return Colors.HOVER_GOLD;
/*     */     } 
/*     */ 
/*     */     
/* 137 */     return Colors.getColorTopStats2(isActive, getIsHovered());
/*     */   }
/*     */ 
/*     */   
/*     */   protected void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 142 */     Renderer.drawTextWithShadow(oSB, this.fontID, this.sText, getPosX() + getWidth() / 2 - getTextWidth() / 2 + iTranslateX, getPosY() + getHeight() - CFG.PADDING * 2 - getTextHeight() + iTranslateY, getColor(isActive));
/*     */   }
/*     */ 
/*     */   
/*     */   public void buildElementHover() {
/* 147 */     List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 148 */     List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */     
/* 150 */     nData.add(new MenuElement_HoverElement_Type_Title(Images.missions, "", ((Mission)(Game.getCiv(Game.player.iCivID)).lMissions.get(this.iMissionID)).Name, Colors.HOVER_GOLD, Game.lang.get("Mission") + (this.missionUnlocked ? (": " + Game.lang.get("Completed")) : ""), "", Colors.HOVER_RIGHT));
/* 151 */     nElements.add(new MenuElement_HoverElement(nData));
/* 152 */     nData.clear();
/*     */     
/* 154 */     String sInner = "- ";
/*     */     
/* 156 */     boolean addType = true;
/*     */     
/* 158 */     if (((Mission)(Game.getCiv(Game.player.iCivID)).lMissions.get(this.iMissionID)).event.desc.length() > 0) {
/* 159 */       nData.add(new MenuElement_HoverElement_Type_Text_Desc(Game.lang.get(((Mission)(Game.getCiv(Game.player.iCivID)).lMissions.get(this.iMissionID)).event.desc), CFG.FONT_REGULAR_SMALL, Colors.HOVER_LEFT2));
/* 160 */       nElements.add(new MenuElement_HoverElement(nData));
/* 161 */       nData.clear();
/*     */       
/* 163 */       nData.add(new MenuElement_HoverElement_Type_Line());
/* 164 */       nElements.add(new MenuElement_HoverElement(nData));
/* 165 */       nData.clear();
/*     */     } 
/*     */     
/*     */     try {
/*     */       int i;
/* 170 */       for (i = 0; i < ((Mission)(Game.getCiv(Game.player.iCivID)).lMissions.get(this.iMissionID)).event.triggersAnd.size(); i++) {
/* 171 */         int j; for (j = 0; j < ((EventTrigger)((Mission)(Game.getCiv(Game.player.iCivID)).lMissions.get(this.iMissionID)).event.triggersAnd.get(i)).triggersAnd.size(); j++) {
/* 172 */           if (((EventTrigger_Value)((EventTrigger)((Mission)(Game.getCiv(Game.player.iCivID)).lMissions.get(this.iMissionID)).event.triggersAnd.get(i)).triggersAnd.get(j)).getText().length() > 0) {
/* 173 */             if (addType) {
/* 174 */               addType = false;
/*     */             }
/*     */             
/* 177 */             nData.add(new MenuElement_HoverElement_Type_Text(sInner + ((EventTrigger_Value)((EventTrigger)((Mission)(Game.getCiv(Game.player.iCivID)).lMissions.get(this.iMissionID)).event.triggersAnd.get(i)).triggersAnd.get(j)).getText(), CFG.FONT_REGULAR_SMALL));
/* 178 */             nData.add(new MenuElement_HoverElement_Type_Text("" + ((EventTrigger_Value)((EventTrigger)((Mission)(Game.getCiv(Game.player.iCivID)).lMissions.get(this.iMissionID)).event.triggersAnd.get(i)).triggersAnd.get(j)).getText2(), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 179 */             nData.add(new MenuElement_HoverElement_Type_Text("" + ((EventTrigger_Value)((EventTrigger)((Mission)(Game.getCiv(Game.player.iCivID)).lMissions.get(this.iMissionID)).event.triggersAnd.get(i)).triggersAnd.get(j)).getText3(), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT2));
/*     */             
/* 181 */             if (((EventTrigger_Value)((EventTrigger)((Mission)(Game.getCiv(Game.player.iCivID)).lMissions.get(this.iMissionID)).event.triggersAnd.get(i)).triggersAnd.get(j)).getImage() > 0) {
/* 182 */               nData.add(new MenuElement_HoverElement_Type_Image(((EventTrigger_Value)((EventTrigger)((Mission)(Game.getCiv(Game.player.iCivID)).lMissions.get(this.iMissionID)).event.triggersAnd.get(i)).triggersAnd.get(j)).getImage(), CFG.PADDING, 0));
/*     */             }
/* 184 */             nData.add(new MenuElement_HoverElement_Type_Text(" (" + Game.lang.get("and") + ")", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/* 185 */             nElements.add(new MenuElement_HoverElement(nData));
/* 186 */             nData.clear();
/*     */           } 
/*     */         } 
/*     */         
/* 190 */         for (j = 0; j < ((EventTrigger)((Mission)(Game.getCiv(Game.player.iCivID)).lMissions.get(this.iMissionID)).event.triggersAnd.get(i)).triggersOr.size(); j++) {
/* 191 */           if (((EventTrigger_Value)((EventTrigger)((Mission)(Game.getCiv(Game.player.iCivID)).lMissions.get(this.iMissionID)).event.triggersAnd.get(i)).triggersOr.get(j)).getText().length() > 0) {
/* 192 */             if (addType) {
/* 193 */               addType = false;
/*     */             }
/*     */             
/* 196 */             nData.add(new MenuElement_HoverElement_Type_Text(sInner + ((EventTrigger_Value)((EventTrigger)((Mission)(Game.getCiv(Game.player.iCivID)).lMissions.get(this.iMissionID)).event.triggersAnd.get(i)).triggersOr.get(j)).getText(), CFG.FONT_REGULAR_SMALL));
/* 197 */             nData.add(new MenuElement_HoverElement_Type_Text("" + ((EventTrigger_Value)((EventTrigger)((Mission)(Game.getCiv(Game.player.iCivID)).lMissions.get(this.iMissionID)).event.triggersAnd.get(i)).triggersOr.get(j)).getText2(), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 198 */             nData.add(new MenuElement_HoverElement_Type_Text("" + ((EventTrigger_Value)((EventTrigger)((Mission)(Game.getCiv(Game.player.iCivID)).lMissions.get(this.iMissionID)).event.triggersAnd.get(i)).triggersOr.get(j)).getText3(), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT2));
/*     */             
/* 200 */             if (((EventTrigger_Value)((EventTrigger)((Mission)(Game.getCiv(Game.player.iCivID)).lMissions.get(this.iMissionID)).event.triggersAnd.get(i)).triggersOr.get(j)).getImage() > 0) {
/* 201 */               nData.add(new MenuElement_HoverElement_Type_Image(((EventTrigger_Value)((EventTrigger)((Mission)(Game.getCiv(Game.player.iCivID)).lMissions.get(this.iMissionID)).event.triggersAnd.get(i)).triggersOr.get(j)).getImage(), CFG.PADDING, 0));
/*     */             }
/* 203 */             nData.add(new MenuElement_HoverElement_Type_Text(" (" + Game.lang.get("or") + ")", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/* 204 */             nElements.add(new MenuElement_HoverElement(nData));
/* 205 */             nData.clear();
/*     */           } 
/*     */         } 
/*     */         
/* 209 */         for (j = 0; j < ((EventTrigger)((Mission)(Game.getCiv(Game.player.iCivID)).lMissions.get(this.iMissionID)).event.triggersAnd.get(i)).triggersAndNot.size(); j++) {
/* 210 */           if (((EventTrigger_Value)((EventTrigger)((Mission)(Game.getCiv(Game.player.iCivID)).lMissions.get(this.iMissionID)).event.triggersAnd.get(i)).triggersAndNot.get(j)).getText().length() > 0) {
/* 211 */             if (addType) {
/* 212 */               addType = false;
/*     */             }
/*     */             
/* 215 */             nData.add(new MenuElement_HoverElement_Type_Text(sInner + ((EventTrigger_Value)((EventTrigger)((Mission)(Game.getCiv(Game.player.iCivID)).lMissions.get(this.iMissionID)).event.triggersAnd.get(i)).triggersAndNot.get(j)).getText(), CFG.FONT_REGULAR_SMALL));
/* 216 */             nData.add(new MenuElement_HoverElement_Type_Text("" + ((EventTrigger_Value)((EventTrigger)((Mission)(Game.getCiv(Game.player.iCivID)).lMissions.get(this.iMissionID)).event.triggersAnd.get(i)).triggersAndNot.get(j)).getText2(), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 217 */             nData.add(new MenuElement_HoverElement_Type_Text("" + ((EventTrigger_Value)((EventTrigger)((Mission)(Game.getCiv(Game.player.iCivID)).lMissions.get(this.iMissionID)).event.triggersAnd.get(i)).triggersAndNot.get(j)).getText3(), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT2));
/*     */             
/* 219 */             if (((EventTrigger_Value)((EventTrigger)((Mission)(Game.getCiv(Game.player.iCivID)).lMissions.get(this.iMissionID)).event.triggersAnd.get(i)).triggersAndNot.get(j)).getImage() > 0) {
/* 220 */               nData.add(new MenuElement_HoverElement_Type_Image(((EventTrigger_Value)((EventTrigger)((Mission)(Game.getCiv(Game.player.iCivID)).lMissions.get(this.iMissionID)).event.triggersAnd.get(i)).triggersAndNot.get(j)).getImage(), CFG.PADDING, 0));
/*     */             }
/* 222 */             nData.add(new MenuElement_HoverElement_Type_Text(" (" + Game.lang.get("andNot") + ")", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/* 223 */             nElements.add(new MenuElement_HoverElement(nData));
/* 224 */             nData.clear();
/*     */           } 
/*     */         } 
/*     */         
/* 228 */         for (j = 0; j < ((EventTrigger)((Mission)(Game.getCiv(Game.player.iCivID)).lMissions.get(this.iMissionID)).event.triggersAnd.get(i)).triggersOrNot.size(); j++) {
/* 229 */           if (((EventTrigger_Value)((EventTrigger)((Mission)(Game.getCiv(Game.player.iCivID)).lMissions.get(this.iMissionID)).event.triggersAnd.get(i)).triggersOrNot.get(j)).getText().length() > 0) {
/* 230 */             if (addType) {
/* 231 */               addType = false;
/*     */             }
/*     */             
/* 234 */             nData.add(new MenuElement_HoverElement_Type_Text(sInner + ((EventTrigger_Value)((EventTrigger)((Mission)(Game.getCiv(Game.player.iCivID)).lMissions.get(this.iMissionID)).event.triggersAnd.get(i)).triggersOrNot.get(j)).getText(), CFG.FONT_REGULAR_SMALL));
/* 235 */             nData.add(new MenuElement_HoverElement_Type_Text("" + ((EventTrigger_Value)((EventTrigger)((Mission)(Game.getCiv(Game.player.iCivID)).lMissions.get(this.iMissionID)).event.triggersAnd.get(i)).triggersOrNot.get(j)).getText2(), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 236 */             nData.add(new MenuElement_HoverElement_Type_Text("" + ((EventTrigger_Value)((EventTrigger)((Mission)(Game.getCiv(Game.player.iCivID)).lMissions.get(this.iMissionID)).event.triggersAnd.get(i)).triggersOrNot.get(j)).getText3(), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT2));
/*     */             
/* 238 */             if (((EventTrigger_Value)((EventTrigger)((Mission)(Game.getCiv(Game.player.iCivID)).lMissions.get(this.iMissionID)).event.triggersAnd.get(i)).triggersOrNot.get(j)).getImage() > 0) {
/* 239 */               nData.add(new MenuElement_HoverElement_Type_Image(((EventTrigger_Value)((EventTrigger)((Mission)(Game.getCiv(Game.player.iCivID)).lMissions.get(this.iMissionID)).event.triggersAnd.get(i)).triggersOrNot.get(j)).getImage(), CFG.PADDING, 0));
/*     */             }
/* 241 */             nData.add(new MenuElement_HoverElement_Type_Text(" (" + Game.lang.get("orNot") + ")", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/* 242 */             nElements.add(new MenuElement_HoverElement(nData));
/* 243 */             nData.clear();
/*     */           } 
/*     */         } 
/*     */       } 
/*     */       
/* 248 */       addType = true;
/* 249 */       for (i = 0; i < ((Mission)(Game.getCiv(Game.player.iCivID)).lMissions.get(this.iMissionID)).event.triggersAndNot.size(); i++) {
/* 250 */         int j; for (j = 0; j < ((EventTrigger)((Mission)(Game.getCiv(Game.player.iCivID)).lMissions.get(this.iMissionID)).event.triggersAndNot.get(i)).triggersAnd.size(); j++) {
/* 251 */           if (((EventTrigger_Value)((EventTrigger)((Mission)(Game.getCiv(Game.player.iCivID)).lMissions.get(this.iMissionID)).event.triggersAndNot.get(i)).triggersAnd.get(j)).getText().length() > 0) {
/* 252 */             if (addType) {
/* 253 */               addType = false;
/*     */               
/* 255 */               nData.add(new MenuElement_HoverElement_Type_Text("" + Game.lang.get("andNot"), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/* 256 */               nElements.add(new MenuElement_HoverElement(nData));
/* 257 */               nData.clear();
/*     */             } 
/*     */             
/* 260 */             nData.add(new MenuElement_HoverElement_Type_Text(sInner + ((EventTrigger_Value)((EventTrigger)((Mission)(Game.getCiv(Game.player.iCivID)).lMissions.get(this.iMissionID)).event.triggersAndNot.get(i)).triggersAnd.get(j)).getText(), CFG.FONT_REGULAR_SMALL));
/* 261 */             nData.add(new MenuElement_HoverElement_Type_Text("" + ((EventTrigger_Value)((EventTrigger)((Mission)(Game.getCiv(Game.player.iCivID)).lMissions.get(this.iMissionID)).event.triggersAndNot.get(i)).triggersAnd.get(j)).getText2(), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 262 */             nData.add(new MenuElement_HoverElement_Type_Text("" + ((EventTrigger_Value)((EventTrigger)((Mission)(Game.getCiv(Game.player.iCivID)).lMissions.get(this.iMissionID)).event.triggersAndNot.get(i)).triggersAnd.get(j)).getText3(), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT2));
/*     */             
/* 264 */             if (((EventTrigger_Value)((EventTrigger)((Mission)(Game.getCiv(Game.player.iCivID)).lMissions.get(this.iMissionID)).event.triggersAndNot.get(i)).triggersAnd.get(j)).getImage() > 0) {
/* 265 */               nData.add(new MenuElement_HoverElement_Type_Image(((EventTrigger_Value)((EventTrigger)((Mission)(Game.getCiv(Game.player.iCivID)).lMissions.get(this.iMissionID)).event.triggersAndNot.get(i)).triggersAnd.get(j)).getImage(), CFG.PADDING, 0));
/*     */             }
/* 267 */             nData.add(new MenuElement_HoverElement_Type_Text(" (" + Game.lang.get("and") + ")", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/* 268 */             nElements.add(new MenuElement_HoverElement(nData));
/* 269 */             nData.clear();
/*     */           } 
/*     */         } 
/*     */         
/* 273 */         for (j = 0; j < ((EventTrigger)((Mission)(Game.getCiv(Game.player.iCivID)).lMissions.get(this.iMissionID)).event.triggersAndNot.get(i)).triggersOr.size(); j++) {
/* 274 */           if (((EventTrigger_Value)((EventTrigger)((Mission)(Game.getCiv(Game.player.iCivID)).lMissions.get(this.iMissionID)).event.triggersAndNot.get(i)).triggersOr.get(j)).getText().length() > 0) {
/* 275 */             if (addType) {
/* 276 */               addType = false;
/*     */               
/* 278 */               nData.add(new MenuElement_HoverElement_Type_Text("" + Game.lang.get("andNot"), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/* 279 */               nElements.add(new MenuElement_HoverElement(nData));
/* 280 */               nData.clear();
/*     */             } 
/*     */             
/* 283 */             nData.add(new MenuElement_HoverElement_Type_Text(sInner + ((EventTrigger_Value)((EventTrigger)((Mission)(Game.getCiv(Game.player.iCivID)).lMissions.get(this.iMissionID)).event.triggersAndNot.get(i)).triggersOr.get(j)).getText(), CFG.FONT_REGULAR_SMALL));
/* 284 */             nData.add(new MenuElement_HoverElement_Type_Text("" + ((EventTrigger_Value)((EventTrigger)((Mission)(Game.getCiv(Game.player.iCivID)).lMissions.get(this.iMissionID)).event.triggersAndNot.get(i)).triggersOr.get(j)).getText2(), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 285 */             nData.add(new MenuElement_HoverElement_Type_Text("" + ((EventTrigger_Value)((EventTrigger)((Mission)(Game.getCiv(Game.player.iCivID)).lMissions.get(this.iMissionID)).event.triggersAndNot.get(i)).triggersOr.get(j)).getText3(), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT2));
/*     */             
/* 287 */             if (((EventTrigger_Value)((EventTrigger)((Mission)(Game.getCiv(Game.player.iCivID)).lMissions.get(this.iMissionID)).event.triggersAndNot.get(i)).triggersOr.get(j)).getImage() > 0) {
/* 288 */               nData.add(new MenuElement_HoverElement_Type_Image(((EventTrigger_Value)((EventTrigger)((Mission)(Game.getCiv(Game.player.iCivID)).lMissions.get(this.iMissionID)).event.triggersAndNot.get(i)).triggersOr.get(j)).getImage(), CFG.PADDING, 0));
/*     */             }
/* 290 */             nData.add(new MenuElement_HoverElement_Type_Text(" (" + Game.lang.get("or") + ")", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/* 291 */             nElements.add(new MenuElement_HoverElement(nData));
/* 292 */             nData.clear();
/*     */           } 
/*     */         } 
/*     */         
/* 296 */         for (j = 0; j < ((EventTrigger)((Mission)(Game.getCiv(Game.player.iCivID)).lMissions.get(this.iMissionID)).event.triggersAndNot.get(i)).triggersAndNot.size(); j++) {
/* 297 */           if (((EventTrigger_Value)((EventTrigger)((Mission)(Game.getCiv(Game.player.iCivID)).lMissions.get(this.iMissionID)).event.triggersAndNot.get(i)).triggersAndNot.get(j)).getText().length() > 0) {
/* 298 */             if (addType) {
/* 299 */               addType = false;
/*     */               
/* 301 */               nData.add(new MenuElement_HoverElement_Type_Text("" + Game.lang.get("andNot"), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/* 302 */               nElements.add(new MenuElement_HoverElement(nData));
/* 303 */               nData.clear();
/*     */             } 
/*     */             
/* 306 */             nData.add(new MenuElement_HoverElement_Type_Text(sInner + ((EventTrigger_Value)((EventTrigger)((Mission)(Game.getCiv(Game.player.iCivID)).lMissions.get(this.iMissionID)).event.triggersAndNot.get(i)).triggersAndNot.get(j)).getText(), CFG.FONT_REGULAR_SMALL));
/* 307 */             nData.add(new MenuElement_HoverElement_Type_Text("" + ((EventTrigger_Value)((EventTrigger)((Mission)(Game.getCiv(Game.player.iCivID)).lMissions.get(this.iMissionID)).event.triggersAndNot.get(i)).triggersAndNot.get(j)).getText2(), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 308 */             nData.add(new MenuElement_HoverElement_Type_Text("" + ((EventTrigger_Value)((EventTrigger)((Mission)(Game.getCiv(Game.player.iCivID)).lMissions.get(this.iMissionID)).event.triggersAndNot.get(i)).triggersAndNot.get(j)).getText3(), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT2));
/*     */             
/* 310 */             if (((EventTrigger_Value)((EventTrigger)((Mission)(Game.getCiv(Game.player.iCivID)).lMissions.get(this.iMissionID)).event.triggersAndNot.get(i)).triggersAndNot.get(j)).getImage() > 0) {
/* 311 */               nData.add(new MenuElement_HoverElement_Type_Image(((EventTrigger_Value)((EventTrigger)((Mission)(Game.getCiv(Game.player.iCivID)).lMissions.get(this.iMissionID)).event.triggersAndNot.get(i)).triggersAndNot.get(j)).getImage(), CFG.PADDING, 0));
/*     */             }
/* 313 */             nData.add(new MenuElement_HoverElement_Type_Text(" (" + Game.lang.get("andNot") + ")", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/* 314 */             nElements.add(new MenuElement_HoverElement(nData));
/* 315 */             nData.clear();
/*     */           } 
/*     */         } 
/*     */         
/* 319 */         for (j = 0; j < ((EventTrigger)((Mission)(Game.getCiv(Game.player.iCivID)).lMissions.get(this.iMissionID)).event.triggersAndNot.get(i)).triggersOrNot.size(); j++) {
/* 320 */           if (((EventTrigger_Value)((EventTrigger)((Mission)(Game.getCiv(Game.player.iCivID)).lMissions.get(this.iMissionID)).event.triggersAndNot.get(i)).triggersOrNot.get(j)).getText().length() > 0) {
/* 321 */             if (addType) {
/* 322 */               addType = false;
/*     */               
/* 324 */               nData.add(new MenuElement_HoverElement_Type_Text("" + Game.lang.get("andNot"), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/* 325 */               nElements.add(new MenuElement_HoverElement(nData));
/* 326 */               nData.clear();
/*     */             } 
/*     */             
/* 329 */             nData.add(new MenuElement_HoverElement_Type_Text(sInner + ((EventTrigger_Value)((EventTrigger)((Mission)(Game.getCiv(Game.player.iCivID)).lMissions.get(this.iMissionID)).event.triggersAndNot.get(i)).triggersOrNot.get(j)).getText(), CFG.FONT_REGULAR_SMALL));
/* 330 */             nData.add(new MenuElement_HoverElement_Type_Text("" + ((EventTrigger_Value)((EventTrigger)((Mission)(Game.getCiv(Game.player.iCivID)).lMissions.get(this.iMissionID)).event.triggersAndNot.get(i)).triggersOrNot.get(j)).getText2(), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 331 */             nData.add(new MenuElement_HoverElement_Type_Text("" + ((EventTrigger_Value)((EventTrigger)((Mission)(Game.getCiv(Game.player.iCivID)).lMissions.get(this.iMissionID)).event.triggersAndNot.get(i)).triggersOrNot.get(j)).getText3(), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT2));
/*     */             
/* 333 */             if (((EventTrigger_Value)((EventTrigger)((Mission)(Game.getCiv(Game.player.iCivID)).lMissions.get(this.iMissionID)).event.triggersAndNot.get(i)).triggersOrNot.get(j)).getImage() > 0) {
/* 334 */               nData.add(new MenuElement_HoverElement_Type_Image(((EventTrigger_Value)((EventTrigger)((Mission)(Game.getCiv(Game.player.iCivID)).lMissions.get(this.iMissionID)).event.triggersAndNot.get(i)).triggersOrNot.get(j)).getImage(), CFG.PADDING, 0));
/*     */             }
/* 336 */             nData.add(new MenuElement_HoverElement_Type_Text(" (" + Game.lang.get("orNot") + ")", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/* 337 */             nElements.add(new MenuElement_HoverElement(nData));
/* 338 */             nData.clear();
/*     */           } 
/*     */         } 
/*     */       } 
/*     */       
/* 343 */       addType = true;
/* 344 */       for (i = 0; i < ((Mission)(Game.getCiv(Game.player.iCivID)).lMissions.get(this.iMissionID)).event.triggersOr.size(); i++) {
/* 345 */         int j; for (j = 0; j < ((EventTrigger)((Mission)(Game.getCiv(Game.player.iCivID)).lMissions.get(this.iMissionID)).event.triggersOr.get(i)).triggersAnd.size(); j++) {
/* 346 */           if (((EventTrigger_Value)((EventTrigger)((Mission)(Game.getCiv(Game.player.iCivID)).lMissions.get(this.iMissionID)).event.triggersOr.get(i)).triggersAnd.get(j)).getText().length() > 0) {
/* 347 */             if (addType) {
/* 348 */               addType = false;
/*     */               
/* 350 */               nData.add(new MenuElement_HoverElement_Type_Text("" + Game.lang.get("or"), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/* 351 */               nElements.add(new MenuElement_HoverElement(nData));
/* 352 */               nData.clear();
/*     */             } 
/*     */             
/* 355 */             nData.add(new MenuElement_HoverElement_Type_Text(sInner + ((EventTrigger_Value)((EventTrigger)((Mission)(Game.getCiv(Game.player.iCivID)).lMissions.get(this.iMissionID)).event.triggersOr.get(i)).triggersAnd.get(j)).getText(), CFG.FONT_REGULAR_SMALL));
/* 356 */             nData.add(new MenuElement_HoverElement_Type_Text("" + ((EventTrigger_Value)((EventTrigger)((Mission)(Game.getCiv(Game.player.iCivID)).lMissions.get(this.iMissionID)).event.triggersOr.get(i)).triggersAnd.get(j)).getText2(), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 357 */             nData.add(new MenuElement_HoverElement_Type_Text("" + ((EventTrigger_Value)((EventTrigger)((Mission)(Game.getCiv(Game.player.iCivID)).lMissions.get(this.iMissionID)).event.triggersOr.get(i)).triggersAnd.get(j)).getText3(), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT2));
/*     */             
/* 359 */             if (((EventTrigger_Value)((EventTrigger)((Mission)(Game.getCiv(Game.player.iCivID)).lMissions.get(this.iMissionID)).event.triggersOr.get(i)).triggersAnd.get(j)).getImage() > 0) {
/* 360 */               nData.add(new MenuElement_HoverElement_Type_Image(((EventTrigger_Value)((EventTrigger)((Mission)(Game.getCiv(Game.player.iCivID)).lMissions.get(this.iMissionID)).event.triggersOr.get(i)).triggersAnd.get(j)).getImage(), CFG.PADDING, 0));
/*     */             }
/* 362 */             nData.add(new MenuElement_HoverElement_Type_Text(" (" + Game.lang.get("and") + ")", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/* 363 */             nElements.add(new MenuElement_HoverElement(nData));
/* 364 */             nData.clear();
/*     */           } 
/*     */         } 
/*     */         
/* 368 */         for (j = 0; j < ((EventTrigger)((Mission)(Game.getCiv(Game.player.iCivID)).lMissions.get(this.iMissionID)).event.triggersOr.get(i)).triggersOr.size(); j++) {
/* 369 */           if (((EventTrigger_Value)((EventTrigger)((Mission)(Game.getCiv(Game.player.iCivID)).lMissions.get(this.iMissionID)).event.triggersOr.get(i)).triggersOr.get(j)).getText().length() > 0) {
/* 370 */             if (addType) {
/* 371 */               addType = false;
/*     */               
/* 373 */               nData.add(new MenuElement_HoverElement_Type_Text("" + Game.lang.get("or"), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/* 374 */               nElements.add(new MenuElement_HoverElement(nData));
/* 375 */               nData.clear();
/*     */             } 
/*     */             
/* 378 */             nData.add(new MenuElement_HoverElement_Type_Text(sInner + ((EventTrigger_Value)((EventTrigger)((Mission)(Game.getCiv(Game.player.iCivID)).lMissions.get(this.iMissionID)).event.triggersOr.get(i)).triggersOr.get(j)).getText(), CFG.FONT_REGULAR_SMALL));
/* 379 */             nData.add(new MenuElement_HoverElement_Type_Text("" + ((EventTrigger_Value)((EventTrigger)((Mission)(Game.getCiv(Game.player.iCivID)).lMissions.get(this.iMissionID)).event.triggersOr.get(i)).triggersOr.get(j)).getText2(), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 380 */             nData.add(new MenuElement_HoverElement_Type_Text("" + ((EventTrigger_Value)((EventTrigger)((Mission)(Game.getCiv(Game.player.iCivID)).lMissions.get(this.iMissionID)).event.triggersOr.get(i)).triggersOr.get(j)).getText3(), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT2));
/*     */             
/* 382 */             if (((EventTrigger_Value)((EventTrigger)((Mission)(Game.getCiv(Game.player.iCivID)).lMissions.get(this.iMissionID)).event.triggersOr.get(i)).triggersOr.get(j)).getImage() > 0) {
/* 383 */               nData.add(new MenuElement_HoverElement_Type_Image(((EventTrigger_Value)((EventTrigger)((Mission)(Game.getCiv(Game.player.iCivID)).lMissions.get(this.iMissionID)).event.triggersOr.get(i)).triggersOr.get(j)).getImage(), CFG.PADDING, 0));
/*     */             }
/* 385 */             nData.add(new MenuElement_HoverElement_Type_Text(" (" + Game.lang.get("or") + ")", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/* 386 */             nElements.add(new MenuElement_HoverElement(nData));
/* 387 */             nData.clear();
/*     */           } 
/*     */         } 
/*     */         
/* 391 */         for (j = 0; j < ((EventTrigger)((Mission)(Game.getCiv(Game.player.iCivID)).lMissions.get(this.iMissionID)).event.triggersOr.get(i)).triggersAndNot.size(); j++) {
/* 392 */           if (((EventTrigger_Value)((EventTrigger)((Mission)(Game.getCiv(Game.player.iCivID)).lMissions.get(this.iMissionID)).event.triggersOr.get(i)).triggersAndNot.get(j)).getText().length() > 0) {
/* 393 */             if (addType) {
/* 394 */               addType = false;
/*     */               
/* 396 */               nData.add(new MenuElement_HoverElement_Type_Text("" + Game.lang.get("or"), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/* 397 */               nElements.add(new MenuElement_HoverElement(nData));
/* 398 */               nData.clear();
/*     */             } 
/*     */             
/* 401 */             nData.add(new MenuElement_HoverElement_Type_Text(sInner + ((EventTrigger_Value)((EventTrigger)((Mission)(Game.getCiv(Game.player.iCivID)).lMissions.get(this.iMissionID)).event.triggersOr.get(i)).triggersAndNot.get(j)).getText(), CFG.FONT_REGULAR_SMALL));
/* 402 */             nData.add(new MenuElement_HoverElement_Type_Text("" + ((EventTrigger_Value)((EventTrigger)((Mission)(Game.getCiv(Game.player.iCivID)).lMissions.get(this.iMissionID)).event.triggersOr.get(i)).triggersAndNot.get(j)).getText2(), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 403 */             nData.add(new MenuElement_HoverElement_Type_Text("" + ((EventTrigger_Value)((EventTrigger)((Mission)(Game.getCiv(Game.player.iCivID)).lMissions.get(this.iMissionID)).event.triggersOr.get(i)).triggersAndNot.get(j)).getText3(), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT2));
/*     */             
/* 405 */             if (((EventTrigger_Value)((EventTrigger)((Mission)(Game.getCiv(Game.player.iCivID)).lMissions.get(this.iMissionID)).event.triggersOr.get(i)).triggersAndNot.get(j)).getImage() > 0) {
/* 406 */               nData.add(new MenuElement_HoverElement_Type_Image(((EventTrigger_Value)((EventTrigger)((Mission)(Game.getCiv(Game.player.iCivID)).lMissions.get(this.iMissionID)).event.triggersOr.get(i)).triggersAndNot.get(j)).getImage(), CFG.PADDING, 0));
/*     */             }
/* 408 */             nData.add(new MenuElement_HoverElement_Type_Text(" (" + Game.lang.get("andNot") + ")", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/* 409 */             nElements.add(new MenuElement_HoverElement(nData));
/* 410 */             nData.clear();
/*     */           } 
/*     */         } 
/*     */         
/* 414 */         for (j = 0; j < ((EventTrigger)((Mission)(Game.getCiv(Game.player.iCivID)).lMissions.get(this.iMissionID)).event.triggersOr.get(i)).triggersOrNot.size(); j++) {
/* 415 */           if (((EventTrigger_Value)((EventTrigger)((Mission)(Game.getCiv(Game.player.iCivID)).lMissions.get(this.iMissionID)).event.triggersOr.get(i)).triggersOrNot.get(j)).getText().length() > 0) {
/* 416 */             if (addType) {
/* 417 */               addType = false;
/*     */               
/* 419 */               nData.add(new MenuElement_HoverElement_Type_Text("" + Game.lang.get("or"), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/* 420 */               nElements.add(new MenuElement_HoverElement(nData));
/* 421 */               nData.clear();
/*     */             } 
/*     */             
/* 424 */             nData.add(new MenuElement_HoverElement_Type_Text(sInner + ((EventTrigger_Value)((EventTrigger)((Mission)(Game.getCiv(Game.player.iCivID)).lMissions.get(this.iMissionID)).event.triggersOr.get(i)).triggersOrNot.get(j)).getText(), CFG.FONT_REGULAR_SMALL));
/* 425 */             nData.add(new MenuElement_HoverElement_Type_Text("" + ((EventTrigger_Value)((EventTrigger)((Mission)(Game.getCiv(Game.player.iCivID)).lMissions.get(this.iMissionID)).event.triggersOr.get(i)).triggersOrNot.get(j)).getText2(), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 426 */             nData.add(new MenuElement_HoverElement_Type_Text("" + ((EventTrigger_Value)((EventTrigger)((Mission)(Game.getCiv(Game.player.iCivID)).lMissions.get(this.iMissionID)).event.triggersOr.get(i)).triggersOrNot.get(j)).getText3(), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT2));
/*     */             
/* 428 */             if (((EventTrigger_Value)((EventTrigger)((Mission)(Game.getCiv(Game.player.iCivID)).lMissions.get(this.iMissionID)).event.triggersOr.get(i)).triggersOrNot.get(j)).getImage() > 0) {
/* 429 */               nData.add(new MenuElement_HoverElement_Type_Image(((EventTrigger_Value)((EventTrigger)((Mission)(Game.getCiv(Game.player.iCivID)).lMissions.get(this.iMissionID)).event.triggersOr.get(i)).triggersOrNot.get(j)).getImage(), CFG.PADDING, 0));
/*     */             }
/* 431 */             nData.add(new MenuElement_HoverElement_Type_Text(" (" + Game.lang.get("orNot") + ")", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/* 432 */             nElements.add(new MenuElement_HoverElement(nData));
/* 433 */             nData.clear();
/*     */           } 
/*     */         } 
/*     */       } 
/*     */       
/* 438 */       addType = true;
/* 439 */       for (i = 0; i < ((Mission)(Game.getCiv(Game.player.iCivID)).lMissions.get(this.iMissionID)).event.triggersOrNot.size(); i++) {
/* 440 */         int j; for (j = 0; j < ((EventTrigger)((Mission)(Game.getCiv(Game.player.iCivID)).lMissions.get(this.iMissionID)).event.triggersOrNot.get(i)).triggersAnd.size(); j++) {
/* 441 */           if (((EventTrigger_Value)((EventTrigger)((Mission)(Game.getCiv(Game.player.iCivID)).lMissions.get(this.iMissionID)).event.triggersOrNot.get(i)).triggersAnd.get(j)).getText().length() > 0) {
/* 442 */             if (addType) {
/* 443 */               addType = false;
/*     */               
/* 445 */               nData.add(new MenuElement_HoverElement_Type_Text("" + Game.lang.get("orNot"), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/* 446 */               nElements.add(new MenuElement_HoverElement(nData));
/* 447 */               nData.clear();
/*     */             } 
/*     */             
/* 450 */             nData.add(new MenuElement_HoverElement_Type_Text(sInner + ((EventTrigger_Value)((EventTrigger)((Mission)(Game.getCiv(Game.player.iCivID)).lMissions.get(this.iMissionID)).event.triggersOrNot.get(i)).triggersAnd.get(j)).getText(), CFG.FONT_REGULAR_SMALL));
/* 451 */             nData.add(new MenuElement_HoverElement_Type_Text("" + ((EventTrigger_Value)((EventTrigger)((Mission)(Game.getCiv(Game.player.iCivID)).lMissions.get(this.iMissionID)).event.triggersOrNot.get(i)).triggersAnd.get(j)).getText2(), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 452 */             nData.add(new MenuElement_HoverElement_Type_Text("" + ((EventTrigger_Value)((EventTrigger)((Mission)(Game.getCiv(Game.player.iCivID)).lMissions.get(this.iMissionID)).event.triggersOrNot.get(i)).triggersAnd.get(j)).getText3(), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT2));
/*     */             
/* 454 */             if (((EventTrigger_Value)((EventTrigger)((Mission)(Game.getCiv(Game.player.iCivID)).lMissions.get(this.iMissionID)).event.triggersOrNot.get(i)).triggersAnd.get(j)).getImage() > 0) {
/* 455 */               nData.add(new MenuElement_HoverElement_Type_Image(((EventTrigger_Value)((EventTrigger)((Mission)(Game.getCiv(Game.player.iCivID)).lMissions.get(this.iMissionID)).event.triggersOrNot.get(i)).triggersAnd.get(j)).getImage(), CFG.PADDING, 0));
/*     */             }
/* 457 */             nData.add(new MenuElement_HoverElement_Type_Text(" (" + Game.lang.get("and") + ")", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/* 458 */             nElements.add(new MenuElement_HoverElement(nData));
/* 459 */             nData.clear();
/*     */           } 
/*     */         } 
/*     */         
/* 463 */         for (j = 0; j < ((EventTrigger)((Mission)(Game.getCiv(Game.player.iCivID)).lMissions.get(this.iMissionID)).event.triggersOrNot.get(i)).triggersOr.size(); j++) {
/* 464 */           if (((EventTrigger_Value)((EventTrigger)((Mission)(Game.getCiv(Game.player.iCivID)).lMissions.get(this.iMissionID)).event.triggersOrNot.get(i)).triggersOr.get(j)).getText().length() > 0) {
/* 465 */             if (addType) {
/* 466 */               addType = false;
/*     */               
/* 468 */               nData.add(new MenuElement_HoverElement_Type_Text("" + Game.lang.get("orNot"), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/* 469 */               nElements.add(new MenuElement_HoverElement(nData));
/* 470 */               nData.clear();
/*     */             } 
/*     */             
/* 473 */             nData.add(new MenuElement_HoverElement_Type_Text(sInner + ((EventTrigger_Value)((EventTrigger)((Mission)(Game.getCiv(Game.player.iCivID)).lMissions.get(this.iMissionID)).event.triggersOrNot.get(i)).triggersOr.get(j)).getText(), CFG.FONT_REGULAR_SMALL));
/* 474 */             nData.add(new MenuElement_HoverElement_Type_Text("" + ((EventTrigger_Value)((EventTrigger)((Mission)(Game.getCiv(Game.player.iCivID)).lMissions.get(this.iMissionID)).event.triggersOrNot.get(i)).triggersOr.get(j)).getText2(), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 475 */             nData.add(new MenuElement_HoverElement_Type_Text("" + ((EventTrigger_Value)((EventTrigger)((Mission)(Game.getCiv(Game.player.iCivID)).lMissions.get(this.iMissionID)).event.triggersOrNot.get(i)).triggersOr.get(j)).getText3(), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT2));
/*     */             
/* 477 */             if (((EventTrigger_Value)((EventTrigger)((Mission)(Game.getCiv(Game.player.iCivID)).lMissions.get(this.iMissionID)).event.triggersOrNot.get(i)).triggersOr.get(j)).getImage() > 0) {
/* 478 */               nData.add(new MenuElement_HoverElement_Type_Image(((EventTrigger_Value)((EventTrigger)((Mission)(Game.getCiv(Game.player.iCivID)).lMissions.get(this.iMissionID)).event.triggersOrNot.get(i)).triggersOr.get(j)).getImage(), CFG.PADDING, 0));
/*     */             }
/* 480 */             nData.add(new MenuElement_HoverElement_Type_Text(" (" + Game.lang.get("or") + ")", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/* 481 */             nElements.add(new MenuElement_HoverElement(nData));
/* 482 */             nData.clear();
/*     */           } 
/*     */         } 
/*     */         
/* 486 */         for (j = 0; j < ((EventTrigger)((Mission)(Game.getCiv(Game.player.iCivID)).lMissions.get(this.iMissionID)).event.triggersOrNot.get(i)).triggersAndNot.size(); j++) {
/* 487 */           if (((EventTrigger_Value)((EventTrigger)((Mission)(Game.getCiv(Game.player.iCivID)).lMissions.get(this.iMissionID)).event.triggersOrNot.get(i)).triggersAndNot.get(j)).getText().length() > 0) {
/* 488 */             if (addType) {
/* 489 */               addType = false;
/*     */               
/* 491 */               nData.add(new MenuElement_HoverElement_Type_Text("" + Game.lang.get("orNot"), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/* 492 */               nElements.add(new MenuElement_HoverElement(nData));
/* 493 */               nData.clear();
/*     */             } 
/*     */             
/* 496 */             nData.add(new MenuElement_HoverElement_Type_Text(sInner + ((EventTrigger_Value)((EventTrigger)((Mission)(Game.getCiv(Game.player.iCivID)).lMissions.get(this.iMissionID)).event.triggersOrNot.get(i)).triggersAndNot.get(j)).getText(), CFG.FONT_REGULAR_SMALL));
/* 497 */             nData.add(new MenuElement_HoverElement_Type_Text("" + ((EventTrigger_Value)((EventTrigger)((Mission)(Game.getCiv(Game.player.iCivID)).lMissions.get(this.iMissionID)).event.triggersOrNot.get(i)).triggersAndNot.get(j)).getText2(), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 498 */             nData.add(new MenuElement_HoverElement_Type_Text("" + ((EventTrigger_Value)((EventTrigger)((Mission)(Game.getCiv(Game.player.iCivID)).lMissions.get(this.iMissionID)).event.triggersOrNot.get(i)).triggersAndNot.get(j)).getText3(), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT2));
/*     */             
/* 500 */             if (((EventTrigger_Value)((EventTrigger)((Mission)(Game.getCiv(Game.player.iCivID)).lMissions.get(this.iMissionID)).event.triggersOrNot.get(i)).triggersAndNot.get(j)).getImage() > 0) {
/* 501 */               nData.add(new MenuElement_HoverElement_Type_Image(((EventTrigger_Value)((EventTrigger)((Mission)(Game.getCiv(Game.player.iCivID)).lMissions.get(this.iMissionID)).event.triggersOrNot.get(i)).triggersAndNot.get(j)).getImage(), CFG.PADDING, 0));
/*     */             }
/* 503 */             nData.add(new MenuElement_HoverElement_Type_Text(" (" + Game.lang.get("andNot") + ")", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/* 504 */             nElements.add(new MenuElement_HoverElement(nData));
/* 505 */             nData.clear();
/*     */           } 
/*     */         } 
/*     */         
/* 509 */         for (j = 0; j < ((EventTrigger)((Mission)(Game.getCiv(Game.player.iCivID)).lMissions.get(this.iMissionID)).event.triggersOrNot.get(i)).triggersOrNot.size(); j++) {
/* 510 */           if (((EventTrigger_Value)((EventTrigger)((Mission)(Game.getCiv(Game.player.iCivID)).lMissions.get(this.iMissionID)).event.triggersOrNot.get(i)).triggersOrNot.get(j)).getText().length() > 0) {
/* 511 */             if (addType) {
/* 512 */               addType = false;
/*     */               
/* 514 */               nData.add(new MenuElement_HoverElement_Type_Text("" + Game.lang.get("orNot"), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/* 515 */               nElements.add(new MenuElement_HoverElement(nData));
/* 516 */               nData.clear();
/*     */             } 
/*     */             
/* 519 */             nData.add(new MenuElement_HoverElement_Type_Text(sInner + ((EventTrigger_Value)((EventTrigger)((Mission)(Game.getCiv(Game.player.iCivID)).lMissions.get(this.iMissionID)).event.triggersOrNot.get(i)).triggersOrNot.get(j)).getText(), CFG.FONT_REGULAR_SMALL));
/* 520 */             nData.add(new MenuElement_HoverElement_Type_Text("" + ((EventTrigger_Value)((EventTrigger)((Mission)(Game.getCiv(Game.player.iCivID)).lMissions.get(this.iMissionID)).event.triggersOrNot.get(i)).triggersOrNot.get(j)).getText2(), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 521 */             nData.add(new MenuElement_HoverElement_Type_Text("" + ((EventTrigger_Value)((EventTrigger)((Mission)(Game.getCiv(Game.player.iCivID)).lMissions.get(this.iMissionID)).event.triggersOrNot.get(i)).triggersOrNot.get(j)).getText3(), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT2));
/*     */             
/* 523 */             if (((EventTrigger_Value)((EventTrigger)((Mission)(Game.getCiv(Game.player.iCivID)).lMissions.get(this.iMissionID)).event.triggersOrNot.get(i)).triggersOrNot.get(j)).getImage() > 0) {
/* 524 */               nData.add(new MenuElement_HoverElement_Type_Image(((EventTrigger_Value)((EventTrigger)((Mission)(Game.getCiv(Game.player.iCivID)).lMissions.get(this.iMissionID)).event.triggersOrNot.get(i)).triggersOrNot.get(j)).getImage(), CFG.PADDING, 0));
/*     */             }
/* 526 */             nData.add(new MenuElement_HoverElement_Type_Text(" (" + Game.lang.get("orNot") + ")", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/* 527 */             nElements.add(new MenuElement_HoverElement(nData));
/* 528 */             nData.clear();
/*     */           } 
/*     */         } 
/*     */       } 
/* 532 */     } catch (Exception ex) {
/* 533 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */     
/* 536 */     this.menuElementHover = new MenuElement_Hover(nElements);
/*     */   }
/*     */ 
/*     */   
/*     */   public int getSFX() {
/* 541 */     return SoundsManager.SOUND_CLICK_TOP;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getCurrent() {
/* 546 */     return this.iMissionID;
/*     */   }
/*     */ 
/*     */   
/*     */   public void actionElement() {
/* 551 */     if (MissionTree.canRunMission_Civ(Game.player.iCivID, this.iMissionID)) {
/* 552 */       InGame_Info.iCivID = Game.player.iCivID;
/* 553 */       InGame_Info.iCivID2 = 0;
/*     */       
/* 555 */       Game.menuManager.rebuildInGame_Info(((Mission)(Game.getCiv(Game.player.iCivID)).lMissions.get(this.iMissionID)).Name, Game.lang.get("Mission"));
/* 556 */       InGame_Info.imgID = Images.infoCrown;
/*     */       
/* 558 */       EventsManager.updateRandomProvinceID(Game.player.iCivID);
/*     */       
/* 560 */       Game.menuManager.setVisibleInGame_MissionTree(false);
/*     */       
/* 562 */       MissionTree.runMission_Civ(Game.player.iCivID, this.iMissionID);
/*     */     
/*     */     }
/* 565 */     else if (!MissionTree.canRunMission_PreviousMissions_Civ(Game.player.iCivID, this.iMissionID)) {
/* 566 */       Game.menuManager.addToast_Error(Game.lang.get("CompleteThePreviousMissionFirst"), Images.missions);
/*     */     
/*     */     }
/* 569 */     else if (MissionTree.haveUnlockedMission_Civ(Game.player.iCivID, this.iMissionID)) {
/* 570 */       Game.menuManager.addToast_Error(Game.lang.get("AlreadyUnlocked"), Images.missions);
/*     */     } else {
/*     */       
/* 573 */       Game.menuManager.addToast_Error(Game.lang.get("RequirementsNotMet"), Images.missions);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\button\ButtonMissionTreeCiv.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */