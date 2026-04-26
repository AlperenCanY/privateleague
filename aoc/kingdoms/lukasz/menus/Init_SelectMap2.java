/*     */ package aoc.kingdoms.lukasz.menus;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.map.map.Map_Data;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu.View;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitle;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonGame2;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_Desc_Simple;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class Init_SelectMap2
/*     */   extends Menu
/*     */ {
/*     */   public Init_SelectMap2() {
/*  28 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  30 */     int paddingLeft = CFG.PADDING * 2;
/*  31 */     int titleHeight = CFG.BUTTON_HEIGHT + CFG.BUTTON_HEIGHT / 2;
/*     */     
/*  33 */     int menuX = CFG.GAME_WIDTH / 10;
/*  34 */     int menuY = CFG.GAME_HEIGHT / 10;
/*     */     
/*  36 */     int buttonYPadding = CFG.PADDING * 2;
/*  37 */     int buttonY = buttonYPadding;
/*     */ 
/*     */ 
/*     */     
/*  41 */     menuElements.add(new ButtonGame2(Game.lang.get("MapDescM"), 0, -1, paddingLeft, buttonY, CFG.LEFT_MENU_WIDTH - paddingLeft * 2, true)
/*     */         {
/*     */           public void actionElement() {
/*  44 */             Game.map.setActiveMapID(0);
/*     */             
/*  46 */             Game.mapBG.iMapExtraScale = ((Map_Data)Game.map.lMaps.get(Game.map.getActiveMapID())).mapData.ExtraMapScale;
/*  47 */             Game.mapBG.iMapScale = (int)(((Map_Data)Game.map.lMaps.get(Game.map.getActiveMapID())).mapData.DefaultMapScale * Game.mapBG.iMapExtraScale);
/*     */             
/*  49 */             Game.menuManager.setViewIDWithoutAnimation(View.INIT_GAME_MENU);
/*     */           }
/*     */ 
/*     */           
/*     */           protected Color getColor(boolean isActive) {
/*  54 */             return Colors.getColorPositive(isActive, getIsHovered());
/*     */           }
/*     */         });
/*  57 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */     
/*  59 */     menuElements.add(new Text_Desc_Simple(Game.lang.get("MapDescM1"), paddingLeft, buttonY, CFG.LEFT_MENU_WIDTH - paddingLeft * 2, 0)
/*     */         {
/*     */           public void actionElement() {}
/*     */         });
/*     */ 
/*     */     
/*  65 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/*  67 */     menuElements.add(new Text_Desc_Simple(Game.lang.get("MapDescM2"), paddingLeft, buttonY, CFG.LEFT_MENU_WIDTH - paddingLeft * 2, 0)
/*     */         {
/*     */           public void actionElement() {}
/*     */         });
/*     */ 
/*     */     
/*  73 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/*  75 */     menuElements.add(new Text_Desc_Simple(Game.lang.get("MapDescM3"), paddingLeft, buttonY, CFG.LEFT_MENU_WIDTH - paddingLeft * 2, 0)
/*     */         {
/*     */           public void actionElement() {}
/*     */         });
/*     */ 
/*     */     
/*  81 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */ 
/*     */ 
/*     */     
/*  85 */     menuElements.add(new ButtonGame2(Game.lang.get("MapDescPC"), 0, -1, paddingLeft, buttonY, CFG.LEFT_MENU_WIDTH - paddingLeft * 2, true)
/*     */         {
/*     */           public void actionElement() {
/*  88 */             Game.map.setActiveMapID(1);
/*     */             
/*  90 */             Game.mapBG.iMapExtraScale = ((Map_Data)Game.map.lMaps.get(Game.map.getActiveMapID())).mapData.ExtraMapScale;
/*  91 */             Game.mapBG.iMapScale = (int)(((Map_Data)Game.map.lMaps.get(Game.map.getActiveMapID())).mapData.DefaultMapScale * Game.mapBG.iMapExtraScale);
/*     */             
/*  93 */             Game.menuManager.setViewIDWithoutAnimation(View.INIT_GAME_MENU);
/*     */           }
/*     */ 
/*     */           
/*     */           protected Color getColor(boolean isActive) {
/*  98 */             return Colors.getColorNegative(isActive, getIsHovered());
/*     */           }
/*     */         });
/* 101 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */     
/* 103 */     menuElements.add(new Text_Desc_Simple(Game.lang.get("MapDescPC1"), paddingLeft, buttonY, CFG.LEFT_MENU_WIDTH - paddingLeft * 2, 0)
/*     */         {
/*     */           public void actionElement() {}
/*     */         });
/*     */ 
/*     */     
/* 109 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/* 111 */     menuElements.add(new Text_Desc_Simple(Game.lang.get("MapDescPC2"), paddingLeft, buttonY, CFG.LEFT_MENU_WIDTH - paddingLeft * 2, 0)
/*     */         {
/*     */           public void actionElement() {}
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*     */           protected Color getColor(boolean isActive) {
/* 119 */             return Colors.getColorNegative(isActive, getIsHovered());
/*     */           }
/*     */         });
/* 122 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/* 124 */     menuElements.add(new Text_Desc_Simple(Game.lang.get("MapDescPC3"), paddingLeft, buttonY, CFG.LEFT_MENU_WIDTH - paddingLeft * 2, 0)
/*     */         {
/*     */           public void actionElement() {}
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*     */           protected Color getColor(boolean isActive) {
/* 132 */             return Colors.getColorNegative(isActive, getIsHovered());
/*     */           }
/*     */         });
/* 135 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */ 
/*     */ 
/*     */     
/* 139 */     initMenu(new MenuTitle(Game.lang.get("SelectMapType"), 1.0F, titleHeight, true, true), menuX, titleHeight + menuY, CFG.LEFT_MENU_WIDTH, Math.min(buttonY, CFG.GAME_HEIGHT - titleHeight - menuY * 2), menuElements, true, false);
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 144 */     oSB.setColor(new Color(0.047058824F, 0.047058824F, 0.047058824F, 1.0F));
/* 145 */     Images.pix.draw(oSB, iTranslateX, iTranslateY, CFG.GAME_WIDTH, CFG.GAME_HEIGHT);
/*     */     
/* 147 */     oSB.setColor(new Color(1.0F, 1.0F, 1.0F, 0.2F));
/* 148 */     InitGame.background.draw(oSB, iTranslateX + (CFG.GAME_WIDTH - InitGame.backgroundWidth) / 2, iTranslateY + (CFG.GAME_HEIGHT - InitGame.backgroundHeight) / 2, InitGame.backgroundWidth, InitGame.backgroundHeight);
/*     */     
/* 150 */     oSB.setColor(Color.WHITE);
/*     */     
/* 152 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.6F));
/* 153 */     ImageManager.getImage(Images.gradientVertical).draw(oSB, iTranslateX, iTranslateY, CFG.GAME_WIDTH, CFG.PADDING * 3);
/* 154 */     ImageManager.getImage(Images.gradientVertical).draw(oSB, iTranslateX, CFG.GAME_HEIGHT - CFG.PADDING * 3 + iTranslateY, CFG.GAME_WIDTH, CFG.PADDING * 3, false, true);
/* 155 */     oSB.setColor(Color.WHITE);
/*     */     
/* 157 */     Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() - getTitle().getHeight() + iTranslateY, getWidth(), getHeight() + getTitle().getHeight() + CFG.PADDING);
/* 158 */     Renderer.drawEditorMenuBG(oSB, getPosX(), getPosY(), getWidth(), getHeight() + CFG.PADDING, iTranslateX, iTranslateY);
/* 159 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menus\Init_SelectMap2.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */