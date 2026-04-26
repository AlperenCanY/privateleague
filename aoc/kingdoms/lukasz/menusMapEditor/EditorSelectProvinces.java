/*     */ package aoc.kingdoms.lukasz.menusMapEditor;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.FileManager;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu.MenuManager;
/*     */ import aoc.kingdoms.lukasz.menu.View;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonMain;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.files.FileHandle;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class EditorSelectProvinces
/*     */   extends Menu
/*     */ {
/*  30 */   public static List<Integer> selectedProvinces = new ArrayList<>();
/*     */   
/*     */   public EditorSelectProvinces() {
/*  33 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  35 */     menuElements.add(new ButtonMain(null, 1, -1, CFG.PADDING, CFG.GAME_HEIGHT - CFG.BUTTON_HEIGHT - CFG.PADDING, CFG.BUTTON_WIDTH * 2, true)
/*     */         {
/*     */           public void updateLanguage() {
/*  38 */             setText(Game.lang.get("Save"));
/*     */           }
/*     */ 
/*     */           
/*     */           public void actionElement() {
/*  43 */             CFG.brushTool = false;
/*  44 */             Game.menuManager.setViewID(View.EDITOR);
/*  45 */             Game.menuManager.addToast(Game.lang.get("Saved"));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */             
/*  51 */             if (EditorSelectProvinces.selectedProvinces.size() > 0) {
/*  52 */               FileHandle fileSave = FileManager.getSaveType("selectedProvinces.txt");
/*     */               
/*  54 */               fileSave.writeString("", false);
/*     */               
/*  56 */               for (int i = 0; i < EditorSelectProvinces.selectedProvinces.size(); i++) {
/*  57 */                 fileSave.writeString((new StringBuilder()).append(EditorSelectProvinces.selectedProvinces.get(i)).append(";").toString(), true);
/*     */               }
/*     */             } 
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/*  64 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  65 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/*  67 */             nData.add(new MenuElement_HoverElement_Type_TextTitle("List of selected provinces will be saved in this file: ", CFG.FONT_REGULAR));
/*  68 */             nData.add(new MenuElement_HoverElement_Type_TextTitle("selectedProvinces.txt", CFG.FONT_BOLD, Colors.HOVER_GOLD));
/*  69 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle(Images.provinces, CFG.PADDING, 0));
/*  70 */             nElements.add(new MenuElement_HoverElement(nData));
/*  71 */             nData.clear();
/*     */             
/*  73 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/*     */     
/*  77 */     menuElements.add(new ButtonMain("", 1, -1, CFG.GAME_WIDTH - CFG.BUTTON_WIDTH * 2 - CFG.PADDING, CFG.PADDING, CFG.BUTTON_WIDTH * 2, true, false)
/*     */         {
/*     */           public void actionElement() {
/*  80 */             CFG.brushTool = !CFG.brushTool;
/*     */           }
/*     */ 
/*     */           
/*     */           public void updateLanguage() {
/*  85 */             setText(Game.lang.get("Brush"));
/*     */           }
/*     */ 
/*     */           
/*     */           public boolean getCheckboxState() {
/*  90 */             return CFG.brushTool;
/*     */           }
/*     */         });
/*     */     
/*  94 */     menuElements.add(new ButtonMain(null, 1, -1, CFG.PADDING * 2 + CFG.BUTTON_WIDTH * 2, CFG.GAME_HEIGHT - CFG.BUTTON_HEIGHT - CFG.PADDING, CFG.BUTTON_WIDTH * 2, true)
/*     */         {
/*     */           public void updateLanguage() {
/*  97 */             setText(Game.lang.get("Back"));
/*     */           }
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 102 */             CFG.brushTool = false;
/* 103 */             Game.menuManager.setViewID(View.EDITOR);
/*     */           }
/*     */         });
/* 106 */     menuElements.add(new ButtonMain("", 1, -1, CFG.GAME_WIDTH - CFG.BUTTON_WIDTH * 3 - CFG.PADDING * 2, CFG.PADDING, CFG.BUTTON_WIDTH, CFG.selectMode, false)
/*     */         {
/*     */           public void actionElement() {
/* 109 */             CFG.selectMode = !CFG.selectMode;
/*     */           }
/*     */ 
/*     */           
/*     */           public boolean getCheckboxState() {
/* 114 */             return CFG.selectMode;
/*     */           }
/*     */ 
/*     */           
/*     */           public void updateLanguage() {
/* 119 */             setText(Game.lang.get("Select"));
/*     */           }
/*     */         });
/* 122 */     menuElements.add(new ButtonMain("", 1, -1, CFG.GAME_WIDTH - CFG.BUTTON_WIDTH * 4 - CFG.PADDING * 3, CFG.PADDING, CFG.BUTTON_WIDTH, MenuManager.mapEditorDrawProvinces)
/*     */         {
/*     */           public void actionElement() {
/* 125 */             MenuManager.mapEditorDrawProvinces = !MenuManager.mapEditorDrawProvinces;
/*     */           }
/*     */ 
/*     */           
/*     */           public boolean getCheckboxState() {
/* 130 */             return MenuManager.mapEditorDrawProvinces;
/*     */           }
/*     */ 
/*     */           
/*     */           public void updateLanguage() {
/* 135 */             setText(Game.lang.get("Map"));
/*     */           }
/*     */         });
/*     */     
/* 139 */     initMenu(null, 0, 0, CFG.GAME_WIDTH, CFG.GAME_HEIGHT, menuElements, true);
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 144 */     Renderer.drawBox_EDGE_TOP_LR(oSB, Images.boxSimple, iTranslateX, iTranslateY + CFG.GAME_HEIGHT - CFG.BUTTON_HEIGHT - CFG.PADDING * 2, CFG.BUTTON_WIDTH * 4 + CFG.PADDING * 3, CFG.BUTTON_HEIGHT + CFG.PADDING * 2);
/* 145 */     Renderer.drawBox_EDGE_LorR(oSB, Images.boxSimple, CFG.GAME_WIDTH - CFG.BUTTON_WIDTH * 4 - CFG.PADDING * 4 + iTranslateX, iTranslateY, CFG.BUTTON_WIDTH * 4 + CFG.PADDING * 4, CFG.BUTTON_HEIGHT + CFG.PADDING * 2, false, true);
/*     */     
/* 147 */     drawEditorText(oSB, iTranslateX, iTranslateY);
/* 148 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void drawEditorText(SpriteBatch oSB, int iTranslateX, int iTranslateY) {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static final void addSelectedProvince(int id) {
/* 163 */     if (!selectedProvinces.contains(Integer.valueOf(id))) {
/* 164 */       selectedProvinces.add(Integer.valueOf(id));
/*     */     }
/*     */   }
/*     */   
/*     */   public static final void removeSelectedProvince(int id) {
/* 169 */     for (int i = 0; i < selectedProvinces.size(); i++) {
/* 170 */       if (((Integer)selectedProvinces.get(i)).intValue() == id)
/* 171 */         selectedProvinces.remove(i); 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusMapEditor\EditorSelectProvinces.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */