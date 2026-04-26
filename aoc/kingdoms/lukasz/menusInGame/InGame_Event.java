/*     */ package aoc.kingdoms.lukasz.menusInGame;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.events.Event;
/*     */ import aoc.kingdoms.lukasz.events.EventOption;
/*     */ import aoc.kingdoms.lukasz.events.EventsManager;
/*     */ import aoc.kingdoms.lukasz.events.outcome.EventOutcome;
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Missions.MissionTree;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.SteamAchievementsManager;
/*     */ import aoc.kingdoms.lukasz.map.ResourcesManager;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitle;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitleIMG_DoubleText;
/*     */ import aoc.kingdoms.lukasz.menu_element.Empty;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonGame_Value;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Image;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_Desc;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ public class InGame_Event extends Menu {
/*     */   protected static final int ANIMATION_TIME = 60;
/*  37 */   public static long lTime = 0L;
/*     */   
/*     */   public Event event;
/*     */   
/*  41 */   public static int eventType = 0;
/*  42 */   public static int eventID = 0;
/*     */   
/*  44 */   public int imgWidth = 1;
/*  45 */   public int imgHeight = 1;
/*     */   
/*     */   public InGame_Event(Event nEvent, int nEventType, int nEventID) {
/*  48 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  50 */     this.event = nEvent;
/*  51 */     this; eventType = nEventType;
/*  52 */     this; eventID = nEventID;
/*     */     
/*  54 */     int paddingLeft = CFG.PADDING * 2 + Images.boxTitleBORDERWIDTH;
/*  55 */     int titleHeight = ImageManager.getImage(Images.title600).getHeight();
/*     */     
/*  57 */     int menuWidth = ImageManager.getImage(Images.title600).getWidth();
/*     */     
/*  59 */     int menuX = CFG.BUTTON_WIDTH + Renderer.boxBGExtraY + CFG.PADDING;
/*  60 */     int menuY = ImageManager.getImage(Images.topStats).getHeight() + CFG.PADDING * 2 + ImageManager.getImage(Images.title600).getHeight();
/*     */     
/*  62 */     int buttonY = CFG.PADDING * 2;
/*  63 */     int buttonX = Images.boxTitleBORDERWIDTH;
/*     */     
/*  65 */     EventsManager.loadEventIMG(this.event.image);
/*     */     
/*     */     try {
/*  68 */       float fScale = (menuWidth - Images.boxTitleBORDERWIDTH * 2) / EventsManager.eventIMG.getWidth();
/*     */       
/*  70 */       this.imgWidth = menuWidth - Images.boxTitleBORDERWIDTH * 2;
/*  71 */       this.imgHeight = (int)(EventsManager.eventIMG.getHeight() * fScale);
/*     */       
/*  73 */       buttonY += this.imgHeight;
/*  74 */     } catch (Exception ex) {
/*  75 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */     
/*  78 */     if (eventType == 2 || eventType == 5) {
/*  79 */       String sResource = "";
/*  80 */       String sPriceChange = "";
/*     */       
/*     */       try {
/*  83 */         sResource = ResourcesManager.getResourceName(((EventOutcome)((EventOption)this.event.options.get(0)).outcome.get(0)).getValue1());
/*  84 */         sPriceChange = CFG.getPrecision2(((EventOutcome)((EventOption)this.event.options.get(0)).outcome.get(0)).getValue2(), 10);
/*  85 */       } catch (Exception ex) {
/*  86 */         CFG.exceptionStack(ex);
/*     */       } 
/*  88 */       menuElements.add(new Text_Desc(Game.lang.get(this.event.desc, sResource, sPriceChange), paddingLeft, buttonY, menuWidth - paddingLeft * 2));
/*     */     } else {
/*     */       
/*  91 */       menuElements.add(new Text_Desc(Game.lang.get(this.event.desc), paddingLeft, buttonY, menuWidth - paddingLeft * 2));
/*     */     } 
/*     */     
/*  94 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING * 2;
/*     */     int i;
/*  96 */     for (i = 0; i < this.event.options.size(); i++) {
/*  97 */       menuElements.add(new ButtonGame_Value(Game.lang.get(((EventOption)this.event.options.get(i)).name), CFG.FONT_REGULAR, -1, paddingLeft, buttonY, menuWidth - paddingLeft * 2, true, i)
/*     */           {
/*     */             public void actionElement() {
/* 100 */               Game.player.removeActiveEvent(InGame_Event.eventType, InGame_Event.eventID);
/*     */               
/* 102 */               if (InGame_Event.eventType == 999) {
/* 103 */                 MissionTree.takeMissionDecision(Game.player.iCivID, InGame_Event.eventID, getCurrent());
/*     */               }
/* 105 */               else if (InGame_Event.eventType == 1000) {
/* 106 */                 MissionTree.takeMissionDecision_Civ(Game.player.iCivID, InGame_Event.eventID, getCurrent());
/*     */                 
/* 108 */                 Game.player.currSituation.updateCurrentSituation();
/*     */               } else {
/*     */                 
/* 111 */                 EventsManager.takeEventDecision(Game.player.iCivID, InGame_Event.eventType, InGame_Event.eventID, getCurrent());
/*     */                 
/* 113 */                 Game.player.currSituation.updateCurrentSituation();
/*     */               } 
/*     */               
/* 116 */               Game.menuManager.rebuildInGame_Right();
/* 117 */               Game.menuManager.setVisibleInGame_Event(false);
/*     */               
/* 119 */               SteamAchievementsManager.unlockAchievement(SteamAchievementsManager.EVENT_RES);
/*     */             }
/*     */ 
/*     */             
/*     */             public void buildElementHover() {
/* 124 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 125 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */               
/* 127 */               nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(getText(), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 128 */               nElements.add(new MenuElement_HoverElement(nData));
/* 129 */               nData.clear();
/*     */               
/*     */               try {
/* 132 */                 for (int i = 0; i < ((EventOption)InGame_Event.this.event.options.get(getCurrent())).outcome.size(); i++) {
/* 133 */                   if (((EventOutcome)((EventOption)InGame_Event.this.event.options.get(getCurrent())).outcome.get(i)).getStringLeft() != null) {
/* 134 */                     nData.add(new MenuElement_HoverElement_Type_Text(((EventOutcome)((EventOption)InGame_Event.this.event.options.get(getCurrent())).outcome.get(i)).getStringLeft(), CFG.FONT_REGULAR_SMALL));
/*     */                     
/* 136 */                     if (((EventOutcome)((EventOption)InGame_Event.this.event.options.get(getCurrent())).outcome.get(i)).getStringRight() != null) {
/* 137 */                       nData.add(new MenuElement_HoverElement_Type_Text(((EventOutcome)((EventOption)InGame_Event.this.event.options.get(getCurrent())).outcome.get(i)).getStringRight(), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/*     */                     }
/*     */                     
/* 140 */                     if (((EventOutcome)((EventOption)InGame_Event.this.event.options.get(getCurrent())).outcome.get(i)).getImage() >= 0) {
/* 141 */                       nData.add(new MenuElement_HoverElement_Type_Image(((EventOutcome)((EventOption)InGame_Event.this.event.options.get(getCurrent())).outcome.get(i)).getImage(), CFG.PADDING, (((EventOutcome)((EventOption)InGame_Event.this.event.options.get(getCurrent())).outcome.get(i)).getStringRight2(((EventOption)InGame_Event.this.event.options.get(getCurrent())).bonus_duration) != null) ? CFG.PADDING : 0));
/*     */                     }
/*     */                     
/* 144 */                     if (((EventOutcome)((EventOption)InGame_Event.this.event.options.get(getCurrent())).outcome.get(i)).getStringRight2(((EventOption)InGame_Event.this.event.options.get(getCurrent())).bonus_duration) != null) {
/* 145 */                       nData.add(new MenuElement_HoverElement_Type_Text(((EventOutcome)((EventOption)InGame_Event.this.event.options.get(getCurrent())).outcome.get(i)).getStringRight2(((EventOption)InGame_Event.this.event.options.get(getCurrent())).bonus_duration), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT2));
/*     */                     }
/*     */                     
/* 148 */                     nElements.add(new MenuElement_HoverElement(nData));
/* 149 */                     nData.clear();
/*     */                   }
/*     */                 
/*     */                 } 
/* 153 */               } catch (Exception ex) {
/* 154 */                 CFG.exceptionStack(ex);
/*     */               } 
/*     */               
/* 157 */               this.menuElementHover = new MenuElement_Hover(nElements, (nElements.size() == 1));
/*     */             }
/*     */           });
/*     */       
/* 161 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     } 
/*     */     
/* 164 */     buttonY = 0;
/*     */     int iSize;
/* 166 */     for (i = 0, iSize = menuElements.size(); i < iSize; i++) {
/* 167 */       if (buttonY < ((MenuElement)menuElements.get(i)).getPosY() + ((MenuElement)menuElements.get(i)).getHeight() + CFG.PADDING * 2) {
/* 168 */         buttonY = ((MenuElement)menuElements.get(i)).getPosY() + ((MenuElement)menuElements.get(i)).getHeight() + CFG.PADDING * 2;
/*     */       }
/*     */     } 
/*     */     
/* 172 */     int tMenuHeight = Math.min(buttonY, CFG.GAME_HEIGHT - menuY - CFG.PADDING * 2);
/*     */     
/* 174 */     menuElements.add(new Empty(0, 0, menuWidth, Math.max(buttonY, tMenuHeight)));
/*     */     
/* 176 */     int inProvinceID = (Game.getCiv(Game.player.iCivID)).eventProvinceID;
/*     */     
/* 178 */     if (inProvinceID < 0 && Game.getCiv(Game.player.iCivID).getCapitalProvinceID() >= 0) {
/* 179 */       inProvinceID = Game.getCiv(Game.player.iCivID).getCapitalProvinceID();
/*     */     }
/* 181 */     else if (Game.getCiv(Game.player.iCivID).getNumOfProvinces() > 0) {
/* 182 */       inProvinceID = Game.getCiv(Game.player.iCivID).getProvinceID(Game.oR.nextInt(Game.getCiv(Game.player.iCivID).getNumOfProvinces()));
/*     */     } 
/*     */     
/* 185 */     inProvinceID = Math.max(0, inProvinceID);
/*     */     
/* 187 */     initMenu((MenuTitle)new MenuTitleIMG_DoubleText(Game.lang.get(this.event.title), Game.lang.get("EventInX", Game.getProvince(inProvinceID).getProvinceName()), true, false, Images.title600)
/*     */         {
/*     */           public long getTime() {
/* 190 */             return InGame_Event.lTime;
/*     */           }
/*     */         }CFG.GAME_WIDTH / 2 - menuWidth / 2, CFG.GAME_HEIGHT / 5, menuWidth, tMenuHeight, menuElements, false, true);
/*     */     
/* 194 */     this.drawScrollPositionAlways = false;
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 199 */     if (lTime + 60L >= CFG.currentTimeMillis) {
/* 200 */       iTranslateY = iTranslateY - CFG.BUTTON_HEIGHT + (int)(CFG.BUTTON_HEIGHT * (float)(CFG.currentTimeMillis - lTime) / 60.0F);
/*     */     }
/*     */     
/* 203 */     Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() - getTitle().getHeight() + iTranslateY, getWidth(), getHeight() + getTitle().getHeight() + CFG.PADDING);
/* 204 */     Renderer.drawMenusBox(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight() + CFG.PADDING, false, Images.insideTop600, Images.insideBot600);
/*     */     
/* 206 */     oSB.setColor(Color.WHITE);
/*     */     
/*     */     try {
/* 209 */       EventsManager.eventIMG.draw(oSB, getPosX() + Images.boxTitleBORDERWIDTH + iTranslateX, getPosY() + iTranslateY, this.imgWidth, this.imgHeight);
/* 210 */       Renderer.drawBox(oSB, Images.eventCorner, getPosX() + Images.boxTitleBORDERWIDTH + iTranslateX, getPosY() + iTranslateY, this.imgWidth, this.imgHeight, 1.0F);
/*     */       
/* 212 */       oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.5F));
/* 213 */       ImageManager.getImage(Images.gradientVertical).draw(oSB, getPosX() + Images.boxTitleBORDERWIDTH + iTranslateX, getPosY() + this.imgHeight + iTranslateY, this.imgWidth, CFG.PADDING * 2);
/* 214 */       Images.gradientXY.draw(oSB, getPosX() + Images.boxTitleBORDERWIDTH + iTranslateX, getPosY() + this.imgHeight + iTranslateY, this.imgWidth, CFG.PADDING * 2, false, true);
/*     */       
/* 216 */       oSB.setColor(Color.WHITE);
/* 217 */     } catch (Exception exception) {}
/*     */ 
/*     */ 
/*     */     
/* 221 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setVisible(boolean visible) {
/* 226 */     super.setVisible(visible);
/* 227 */     lTime = CFG.currentTimeMillis;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusInGame\InGame_Event.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */