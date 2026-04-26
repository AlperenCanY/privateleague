/*     */ package aoc.kingdoms.lukasz.menusEditor;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.FlagsEditor.Flag_Division;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.menu.ColorPicker;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitle;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonGame;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonMain;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Button_TextBonus;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ public class CreateCiv_Flag
/*     */   extends Menu
/*     */ {
/*     */   public CreateCiv_Flag() {
/*  30 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  32 */     int paddingLeft = CFG.PADDING * 2;
/*  33 */     int titleHeight = CFG.BUTTON_HEIGHT;
/*     */     
/*  35 */     int menuX = CFG.GAME_WIDTH / 10;
/*  36 */     int menuY = CFG.GAME_HEIGHT / 10;
/*     */     
/*  38 */     int menuW = CFG.LEFT_MENU_WIDTH;
/*     */ 
/*     */     
/*  41 */     int buttonYPadding = CFG.PADDING * 2;
/*  42 */     int buttonY = buttonYPadding;
/*     */     
/*  44 */     int textPosX = CFG.PADDING * 4;
/*  45 */     int buttonH = 44 + CFG.PADDING * 2;
/*     */ 
/*     */     
/*  48 */     menuElements.add(new ButtonMain(Game.lang.get("Back"), 1, -1, paddingLeft, buttonY, menuW - paddingLeft * 2, true)
/*     */         {
/*     */           public void actionElement() {
/*  51 */             Game.menuManager.createCivFlag().setVisible(false);
/*     */           }
/*     */         });
/*  54 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  64 */     menuElements.add(new ButtonGame("<<", 1, -1, paddingLeft, buttonY, CFG.BUTTON_WIDTH, buttonH, true)
/*     */         {
/*     */           public void actionElement() {
/*  67 */             if (Game.menuManager.getColorPicker().getVisible()) {
/*  68 */               Game.menuManager.getColorPicker().hideColorPicker();
/*     */             }
/*     */             
/*  71 */             Game.flagManager.updateDivision(false);
/*  72 */             Game.menuManager.rebuildCreateCivFlag();
/*     */             
/*  74 */             Game.menuManager.addToastGold("ID: [" + Game.flagManager.flagEdit.iDivisionID + "/" + (Game.flagManager.lDivisions.size() - 1) + "]", Images.brush);
/*     */           }
/*     */         });
/*     */     
/*  78 */     menuElements.add(new ButtonGame("", 1, textPosX, paddingLeft + CFG.BUTTON_WIDTH, buttonY, menuW - paddingLeft * 2 - CFG.BUTTON_WIDTH * 2, buttonH, true)
/*     */         {
/*     */           public void actionElement() {
/*  81 */             if (Game.menuManager.getColorPicker().getVisible() && Game.flagManager.activeColorID == 0) {
/*  82 */               Game.menuManager.getColorPicker().hideColorPicker();
/*     */             } else {
/*     */               
/*  85 */               Game.flagManager.activeColorID = 0;
/*     */               
/*  87 */               Game.menuManager.getColorPicker().setActiveRGBColor(((Color)Game.flagManager.flagEdit.lDivisionColors.get(Game.flagManager.activeColorID)).r, ((Color)Game.flagManager.flagEdit.lDivisionColors.get(Game.flagManager.activeColorID)).g, ((Color)Game.flagManager.flagEdit.lDivisionColors.get(Game.flagManager.activeColorID)).b);
/*  88 */               Game.menuManager.getColorPicker().setVisible(true, ColorPicker.PickerAction.CREATE_CIV_DIVISION);
/*     */               
/*  90 */               Game.menuManager.getColorPicker().setPosX(CreateCiv_Flag.this.getPosX() + CreateCiv_Flag.this.getWidth() + CFG.PADDING * 4);
/*  91 */               Game.menuManager.getColorPicker().setPosY(getPosY());
/*     */             } 
/*     */           }
/*     */ 
/*     */           
/*     */           protected void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/*  97 */             Game.flagManager.drawDivision_FlagFrameSize(oSB, getPosX() + getWidth() / 2 - 34 + iTranslateX, getPosY() + getHeight() / 2 - 22 + iTranslateY);
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 102 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 103 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 105 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus("", "" + Game.lang.get("PickColor"), Images.pickerIcon, CFG.FONT_REGULAR, CFG.FONT_REGULAR, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 106 */             nElements.add(new MenuElement_HoverElement(nData));
/* 107 */             nData.clear();
/*     */             
/* 109 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/*     */ 
/*     */     
/* 114 */     menuElements.add(new ButtonGame(">>", 1, -1, menuW - paddingLeft - CFG.BUTTON_WIDTH, buttonY, CFG.BUTTON_WIDTH, buttonH, true)
/*     */         {
/*     */           public void actionElement() {
/* 117 */             if (Game.menuManager.getColorPicker().getVisible()) {
/* 118 */               Game.menuManager.getColorPicker().hideColorPicker();
/*     */             }
/*     */             
/* 121 */             Game.flagManager.updateDivision(true);
/* 122 */             Game.menuManager.rebuildCreateCivFlag();
/*     */             
/* 124 */             Game.menuManager.addToastGold("ID: [" + Game.flagManager.flagEdit.iDivisionID + "/" + (Game.flagManager.lDivisions.size() - 1) + "]", Images.brush);
/*     */           }
/*     */         });
/* 127 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */     int i;
/* 129 */     for (i = 1; i < ((Flag_Division)Game.flagManager.lDivisions.get(Game.flagManager.flagEdit.iDivisionID)).iLayers; i++) {
/* 130 */       menuElements.add(new ButtonGame("", 1, textPosX, paddingLeft, buttonY, menuW - paddingLeft * 2, buttonH, true)
/*     */           {
/*     */             int iCurrent;
/*     */             
/*     */             public void setCurrent(int nCurrent) {
/* 135 */               this.iCurrent = nCurrent;
/*     */             }
/*     */ 
/*     */             
/*     */             public int getCurrent() {
/* 140 */               return this.iCurrent;
/*     */             }
/*     */ 
/*     */             
/*     */             protected void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 145 */               Game.flagManager.drawDivision_FlagFrameSize(oSB, getPosX() + getWidth() / 2 - 34 + iTranslateX, getPosY() + getHeight() / 2 - 22 + iTranslateY, this.iCurrent);
/*     */             }
/*     */ 
/*     */             
/*     */             public void actionElement() {
/* 150 */               if (Game.menuManager.getColorPicker().getVisible() && Game.flagManager.activeColorID == getCurrent()) {
/* 151 */                 Game.menuManager.getColorPicker().hideColorPicker();
/*     */               } else {
/*     */                 
/* 154 */                 Game.flagManager.activeColorID = getCurrent();
/*     */                 
/* 156 */                 Game.menuManager.getColorPicker().setActiveRGBColor(((Color)Game.flagManager.flagEdit.lDivisionColors.get(Game.flagManager.activeColorID)).r, ((Color)Game.flagManager.flagEdit.lDivisionColors.get(Game.flagManager.activeColorID)).g, ((Color)Game.flagManager.flagEdit.lDivisionColors.get(Game.flagManager.activeColorID)).b);
/* 157 */                 Game.menuManager.getColorPicker().setVisible(true, ColorPicker.PickerAction.CREATE_CIV_DIVISION);
/*     */                 
/* 159 */                 Game.menuManager.getColorPicker().setPosX(CreateCiv_Flag.this.getPosX() + CreateCiv_Flag.this.getWidth() + CFG.PADDING * 4);
/* 160 */                 Game.menuManager.getColorPicker().setPosY(getPosY());
/*     */               } 
/*     */             }
/*     */ 
/*     */             
/*     */             public void buildElementHover() {
/* 166 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 167 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */               
/* 169 */               nData.add(new MenuElement_HoverElement_Type_Button_TextBonus("", "" + Game.lang.get("PickColor"), Images.pickerIcon, CFG.FONT_REGULAR, CFG.FONT_REGULAR, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 170 */               nElements.add(new MenuElement_HoverElement(nData));
/* 171 */               nData.clear();
/*     */               
/* 173 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*     */             }
/*     */           });
/* 176 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/* 177 */       ((MenuElement)menuElements.get(menuElements.size() - 1)).setCurrent(i);
/*     */     } 
/*     */     
/* 180 */     for (i = 0; i < Game.flagManager.flagEdit.lOverlays.size(); i++) {
/* 181 */       menuElements.add(new ButtonGame("", 1, textPosX, paddingLeft, buttonY, CFG.BUTTON_WIDTH, buttonH, true)
/*     */           {
/*     */             public void actionElement()
/*     */             {
/* 185 */               Game.menuManager.rebuildCreateCivFlag();
/*     */             }
/*     */ 
/*     */             
/*     */             protected void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 190 */               ImageManager.getImage(Images.pickerIcon).draw(oSB, getPosX() + getWidth() / 2 - ImageManager.getImage(Images.pickerIcon).getWidth() / 2 + iTranslateX, getPosY() + getHeight() / 2 - ImageManager.getImage(Images.pickerIcon).getHeight() / 2 + iTranslateY);
/*     */             }
/*     */ 
/*     */             
/*     */             public void buildElementHover() {
/* 195 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 196 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */               
/* 198 */               nData.add(new MenuElement_HoverElement_Type_Button_TextBonus("", "" + Game.lang.get("PickColor"), Images.pickerIcon, CFG.FONT_REGULAR, CFG.FONT_REGULAR, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 199 */               nElements.add(new MenuElement_HoverElement(nData));
/* 200 */               nData.clear();
/*     */               
/* 202 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*     */             }
/*     */           });
/*     */       
/* 206 */       menuElements.add(new ButtonGame("", 1, textPosX, paddingLeft + CFG.BUTTON_WIDTH, buttonY, menuW - paddingLeft * 2 - CFG.BUTTON_WIDTH * 3, buttonH, true)
/*     */           {
/*     */             public void actionElement() {}
/*     */ 
/*     */ 
/*     */ 
/*     */             
/*     */             protected void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 214 */               Game.flagManager.drawDivision_FlagFrameSize(oSB, getPosX() + getWidth() / 2 - 34 + iTranslateX, getPosY() + getHeight() / 2 - 22 + iTranslateY);
/* 215 */               Game.flagManager.drawOverlay_FlagFrameSize(oSB, getPosX() + getWidth() / 2 - 34 + iTranslateX, getPosY() + getHeight() / 2 - 22 + iTranslateY, this.iCurrent);
/*     */             }
/*     */           });
/*     */       
/* 219 */       menuElements.add(new ButtonGame("UP", 1, textPosX, menuW - paddingLeft - CFG.BUTTON_WIDTH * 2, buttonY, CFG.BUTTON_WIDTH, buttonH, true)
/*     */           {
/*     */             int iCurrent;
/*     */             
/*     */             public void setCurrent(int nCurrent) {
/* 224 */               this.iCurrent = nCurrent;
/*     */             }
/*     */ 
/*     */             
/*     */             public int getCurrent() {
/* 229 */               return this.iCurrent;
/*     */             }
/*     */ 
/*     */             
/*     */             public void actionElement() {
/* 234 */               Game.flagManager.moveOverlayUp(getCurrent());
/*     */               
/* 236 */               Game.menuManager.rebuildCreateCivFlag();
/*     */             }
/*     */ 
/*     */             
/*     */             public void buildElementHover() {
/* 241 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 242 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */               
/* 244 */               nData.add(new MenuElement_HoverElement_Type_Button_TextBonus("", "" + Game.lang.get("Up"), Images.upgrade, CFG.FONT_REGULAR, CFG.FONT_REGULAR, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 245 */               nElements.add(new MenuElement_HoverElement(nData));
/* 246 */               nData.clear();
/*     */               
/* 248 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*     */             }
/*     */           });
/* 251 */       ((MenuElement)menuElements.get(menuElements.size() - 1)).setCurrent(i);
/*     */       
/* 253 */       menuElements.add(new ButtonGame("X", 1, textPosX, menuW - paddingLeft - CFG.BUTTON_WIDTH, buttonY, CFG.BUTTON_WIDTH, buttonH, true)
/*     */           {
/*     */             int iCurrent;
/*     */             
/*     */             public void setCurrent(int nCurrent) {
/* 258 */               this.iCurrent = nCurrent;
/*     */             }
/*     */ 
/*     */             
/*     */             public int getCurrent() {
/* 263 */               return this.iCurrent;
/*     */             }
/*     */ 
/*     */             
/*     */             public void actionElement() {
/* 268 */               Game.flagManager.removeOverlay(getCurrent());
/* 269 */               Game.menuManager.rebuildCreateCivFlag();
/*     */             }
/*     */ 
/*     */             
/*     */             public void buildElementHover() {
/* 274 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 275 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */               
/* 277 */               nData.add(new MenuElement_HoverElement_Type_Button_TextBonus("", "" + Game.lang.get("Remove"), Images.x, CFG.FONT_REGULAR, CFG.FONT_REGULAR, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 278 */               nElements.add(new MenuElement_HoverElement(nData));
/* 279 */               nData.clear();
/*     */               
/* 281 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*     */             }
/*     */           });
/* 284 */       ((MenuElement)menuElements.get(menuElements.size() - 1)).setCurrent(i);
/* 285 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */     } 
/*     */     
/* 288 */     initMenu(new MenuTitle(Game.lang.get("CustomizeFlag"), 1.0F, titleHeight, true, true), menuX, titleHeight + menuY, CFG.LEFT_MENU_WIDTH, CFG.GAME_HEIGHT - titleHeight - menuY * 2, menuElements, false);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 295 */     Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() - getTitle().getHeight() + iTranslateY, getWidth(), getHeight() + getTitle().getHeight() + CFG.PADDING);
/* 296 */     Renderer.drawEditorMenuBG(oSB, getPosX(), getPosY(), getWidth(), getHeight() + CFG.PADDING, iTranslateX, iTranslateY);
/* 297 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusEditor\CreateCiv_Flag.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */