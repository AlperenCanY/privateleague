/*     */ package aoc.kingdoms.lukasz.menusInGame;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.jakowski.SoundsManager;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitle;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitleIMG;
/*     */ import aoc.kingdoms.lukasz.menu_element.Empty;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.Slider;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonStatsRect_Active;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonStatsRect_Active_Value;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ public class InGame_Audio
/*     */   extends Menu
/*     */ {
/*     */   protected static final int ANIMATION_TIME = 60;
/*  33 */   public static long lTime = 0L;
/*     */   
/*     */   public InGame_Audio() {
/*  36 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  38 */     int paddingLeft = CFG.PADDING * 2 + Images.boxTitleBORDERWIDTH;
/*  39 */     int titleHeight = ImageManager.getImage(Images.title500).getHeight();
/*     */     
/*  41 */     int menuWidth = ImageManager.getImage(Images.title500).getWidth();
/*     */     
/*  43 */     int menuX = CFG.BUTTON_WIDTH + Renderer.boxBGExtraY + CFG.PADDING;
/*  44 */     int menuY = ImageManager.getImage(Images.topStats).getHeight() + CFG.PADDING * 2 + ImageManager.getImage(Images.title500).getHeight();
/*     */     
/*  46 */     int buttonY = CFG.PADDING;
/*  47 */     int buttonX = paddingLeft;
/*     */ 
/*     */     
/*  50 */     menuElements.add(new Slider(Game.lang.get("MasterVolume") + ": ", paddingLeft, buttonY, menuWidth - paddingLeft * 2 - CFG.PADDING - CFG.BUTTON_WIDTH, CFG.BUTTON_HEIGHT4, 0, 100, (int)(SoundsManager.masterVolume * 100.0F))
/*     */         {
/*     */           public void actionElement() {
/*  53 */             Game.settingsManager.VOLUME_MASTER = getCurrent() / 100.0F;
/*  54 */             Game.soundsManager.setMasterVolume(getCurrent() / 100.0F);
/*     */           }
/*     */ 
/*     */           
/*     */           public String getDrawText() {
/*  59 */             return super.getDrawText() + "%";
/*     */           }
/*     */         });
/*  62 */     menuElements.add(new ButtonStatsRect_Active(">>", buttonX + menuWidth - paddingLeft * 2 - CFG.BUTTON_WIDTH, buttonY, CFG.BUTTON_WIDTH, CFG.BUTTON_HEIGHT4)
/*     */         {
/*     */           public void actionElement() {
/*  65 */             Game.soundsManager.loadNextMusic();
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/*  70 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  71 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/*  73 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("Next"), Colors.HOVER_GOLD));
/*  74 */             nElements.add(new MenuElement_HoverElement(nData));
/*  75 */             nData.clear();
/*     */             
/*  77 */             nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("NowPlaying") + ": ", CFG.FONT_REGULAR_SMALL));
/*  78 */             nData.add(new MenuElement_HoverElement_Type_Text(Game.soundsManager.getCurrentMusicTittle(), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/*  79 */             nElements.add(new MenuElement_HoverElement(nData));
/*  80 */             nData.clear();
/*     */             
/*  82 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/*  85 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/*  87 */     menuElements.add(new Slider(Game.lang.get("MusicVolume") + ": ", paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.BUTTON_HEIGHT4, 0, 100, (int)(SoundsManager.musicVolume * 100.0F))
/*     */         {
/*     */           public void actionElement() {
/*  90 */             Game.settingsManager.VOLUME_MUSIC = getCurrent() / 100.0F;
/*  91 */             Game.soundsManager.setMusicVolume(getCurrent() / 100.0F);
/*     */           }
/*     */ 
/*     */           
/*     */           public String getDrawText() {
/*  96 */             return super.getDrawText() + "%";
/*     */           }
/*     */         });
/*  99 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/* 101 */     menuElements.add(new Slider(Game.lang.get("AmbienceVolume") + ": ", paddingLeft, buttonY, (menuWidth - paddingLeft * 2 - CFG.PADDING) / 2, CFG.BUTTON_HEIGHT4, 0, 100, (int)(SoundsManager.ambienceVolume * 100.0F))
/*     */         {
/*     */           public void actionElement() {
/* 104 */             Game.settingsManager.VOLUME_AMBIENCE = getCurrent() / 100.0F;
/* 105 */             Game.soundsManager.setAmbienceVolume(getCurrent() / 100.0F);
/*     */           }
/*     */ 
/*     */           
/*     */           public String getDrawText() {
/* 110 */             return super.getDrawText() + "%";
/*     */           }
/*     */         });
/* 113 */     menuElements.add(new Slider(Game.lang.get("EffectVolume") + ": ", paddingLeft + (menuWidth - paddingLeft * 2 - CFG.PADDING) / 2 + CFG.PADDING, buttonY, (menuWidth - paddingLeft * 2 - CFG.PADDING) / 2, CFG.BUTTON_HEIGHT4, 0, 100, (int)(SoundsManager.soundsVolume * 100.0F))
/*     */         {
/*     */           public void actionElement() {
/* 116 */             Game.settingsManager.VOLUME_SOUNDS = getCurrent() / 100.0F;
/* 117 */             Game.soundsManager.setSoundsVolume(getCurrent() / 100.0F);
/*     */           }
/*     */ 
/*     */           
/*     */           public String getDrawText() {
/* 122 */             return super.getDrawText() + "%";
/*     */           }
/*     */         });
/* 125 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/*     */     int i;
/*     */     
/* 129 */     for (i = 0; i < Game.soundsManager.lTitles.size(); i++) {
/* 130 */       menuElements.add(new ButtonStatsRect_Active_Value(((String)Game.soundsManager.lTitles.get(i)).replace("_", " "), paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.BUTTON_HEIGHT4, i)
/*     */           {
/*     */             public void actionElement() {
/* 133 */               Game.soundsManager.loadNextMusic(Game.soundsManager.lTitles.get(getCurrent()), getCurrent());
/*     */             }
/*     */ 
/*     */             
/*     */             protected Color getColor(boolean isActive) {
/* 138 */               return (getCurrent() == Game.soundsManager.iCurrentMusicID) ? Colors.HOVER_GOLD : super.getColor(isActive);
/*     */             }
/*     */           });
/* 141 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 148 */     buttonY = 0;
/*     */     int iSize;
/* 150 */     for (i = 0, iSize = menuElements.size(); i < iSize; i++) {
/* 151 */       if (buttonY < ((MenuElement)menuElements.get(i)).getPosY() + ((MenuElement)menuElements.get(i)).getHeight() + CFG.PADDING * 2) {
/* 152 */         buttonY = ((MenuElement)menuElements.get(i)).getPosY() + ((MenuElement)menuElements.get(i)).getHeight() + CFG.PADDING * 2;
/*     */       }
/*     */     } 
/*     */     
/* 156 */     int tMenuHeight = Math.min(buttonY, CFG.GAME_HEIGHT - menuY - CFG.PADDING * 2);
/*     */     
/* 158 */     menuElements.add(new Empty(0, 0, menuWidth, Math.max(buttonY, tMenuHeight)));
/*     */     
/* 160 */     initMenu((MenuTitle)new MenuTitleIMG(Game.lang.get("Audio"), true, false, Images.title500)
/*     */         {
/*     */           public long getTime() {
/* 163 */             return InGame_Audio.lTime;
/*     */           }
/*     */         }CFG.GAME_WIDTH - menuWidth - CFG.GAME_HEIGHT / 8, CFG.GAME_HEIGHT / 8, menuWidth, tMenuHeight, menuElements, false, true);
/*     */     
/* 167 */     this.drawScrollPositionAlways = false;
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 172 */     if (lTime + 60L >= CFG.currentTimeMillis) {
/* 173 */       iTranslateY = iTranslateY - CFG.BUTTON_HEIGHT + (int)(CFG.BUTTON_HEIGHT * (float)(CFG.currentTimeMillis - lTime) / 60.0F);
/*     */     }
/*     */     
/* 176 */     Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() - getTitle().getHeight() + iTranslateY, getWidth(), getHeight() + getTitle().getHeight() + CFG.PADDING);
/* 177 */     Renderer.drawMenusBox(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight() + CFG.PADDING, false, Images.insideTop500, Images.insideBot500);
/*     */     
/* 179 */     ImageManager.getImage(Images.rulerOver).draw2(oSB, getPosX() + getWidth() / 2 - ImageManager.getImage(Images.rulerOver).getWidth() / 2 + iTranslateX, getPosY() + iTranslateY, getWidth(), Math.min(getHeight(), ImageManager.getImage(Images.rulerOver).getHeight()));
/*     */ 
/*     */ 
/*     */     
/* 183 */     oSB.setColor(Color.WHITE);
/*     */     
/* 185 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setVisible(boolean visible) {
/* 190 */     super.setVisible(visible);
/* 191 */     lTime = CFG.currentTimeMillis;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusInGame\InGame_Audio.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */