/*     */ package aoc.kingdoms.lukasz.menusInGame.Technology;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.SparksAnimation;
/*     */ import aoc.kingdoms.lukasz.map.technology.TechnologyTree;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitle;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitleTechTree;
/*     */ import aoc.kingdoms.lukasz.menu_element.Empty;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonTechnology;
/*     */ import aoc.kingdoms.lukasz.menus.InitGame;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.Gdx;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import com.badlogic.gdx.math.Vector2;
/*     */ import com.badlogic.gdx.utils.Array;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import space.earlygrey.shapedrawer.JoinType;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class InGame_TechnologyTree
/*     */   extends Menu
/*     */ {
/*  35 */   public static SparksAnimation sparksAnimation = new SparksAnimation();
/*     */   
/*     */   protected static final int ANIMATION_TIME = 60;
/*  38 */   public static long lTime = 0L;
/*     */   
/*  40 */   public int iMapPosY = 0;
/*     */   
/*  42 */   public List<TechLine> lines = new ArrayList<>();
/*  43 */   public int iLinesSize = 0;
/*     */   
/*  45 */   public static int centerToTechID = -1;
/*     */   
/*     */   public InGame_TechnologyTree() {
/*  48 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  50 */     int paddingLeft = CFG.PADDING * 2;
/*  51 */     int paddingTop = CFG.PADDING * 4;
/*     */     
/*  53 */     int titleHeight = ImageManager.getImage(Images.titleTechTree).getHeight();
/*     */     
/*  55 */     int menuWidth = CFG.GAME_WIDTH;
/*     */     
/*  57 */     int menuX = CFG.BUTTON_WIDTH + Renderer.boxBGExtraY + CFG.PADDING;
/*  58 */     int menuY = ImageManager.getImage(Images.topStats).getHeight() + CFG.PADDING * 2 + ImageManager.getImage(Images.title928).getHeight();
/*     */     
/*  60 */     int buttonY = paddingTop;
/*  61 */     int buttonX = paddingLeft;
/*     */     
/*  63 */     int centerToPosX = 0;
/*     */     int i;
/*  65 */     for (i = 0; i < TechnologyTree.iTechnologySize; i++) {
/*  66 */       menuElements.add(new ButtonTechnology(TechnologyTree.getTechBG(i, Game.player.iCivID), i, 100 + (TechnologyTree.iTechnologyWidth + 100) * ((TechnologyTree.Technology)TechnologyTree.lTechnology
/*  67 */             .get(i)).TreeColumn, 15 + (TechnologyTree.iTechnologyHeight + 15) * ((TechnologyTree.Technology)TechnologyTree.lTechnology
/*  68 */             .get(i)).TreeRow, true, Game.player.playerData.techQueue
/*  69 */             .getTechIsInQueue(i)));
/*     */       
/*  71 */       if (centerToTechID >= 0) {
/*  72 */         if (i == centerToTechID) {
/*  73 */           centerToPosX = Math.max(centerToPosX, ((MenuElement)menuElements.get(menuElements.size() - 1)).getPosX());
/*     */         
/*     */         }
/*     */       }
/*  77 */       else if (Game.getCiv(Game.player.iCivID).getTechResearched(i)) {
/*  78 */         centerToPosX = Math.max(centerToPosX, ((MenuElement)menuElements.get(menuElements.size() - 1)).getPosX());
/*     */       } 
/*     */ 
/*     */       
/*  82 */       if (((TechnologyTree.Technology)TechnologyTree.lTechnology.get(i)).RequiredTech >= 0) {
/*  83 */         this.lines.add(new TechLine(i, 100 + TechnologyTree.iTechnologyWidth / 2 + (TechnologyTree.iTechnologyWidth + 100) * ((TechnologyTree.Technology)TechnologyTree.lTechnology
/*  84 */               .get(((TechnologyTree.Technology)TechnologyTree.lTechnology.get(i)).RequiredTech)).TreeColumn, 15 + TechnologyTree.iTechnologyHeight / 2 + (TechnologyTree.iTechnologyHeight + 15) * ((TechnologyTree.Technology)TechnologyTree.lTechnology
/*  85 */               .get(((TechnologyTree.Technology)TechnologyTree.lTechnology.get(i)).RequiredTech)).TreeRow, 100 + TechnologyTree.iTechnologyWidth / 2 + (TechnologyTree.iTechnologyWidth + 100) * ((TechnologyTree.Technology)TechnologyTree.lTechnology
/*     */               
/*  87 */               .get(i)).TreeColumn, 15 + TechnologyTree.iTechnologyHeight / 2 + (TechnologyTree.iTechnologyHeight + 15) * ((TechnologyTree.Technology)TechnologyTree.lTechnology
/*  88 */               .get(i)).TreeRow, 
/*  89 */               Game.getCiv(Game.player.iCivID).getTechResearched(i)));
/*     */       }
/*     */       
/*  92 */       if (((TechnologyTree.Technology)TechnologyTree.lTechnology.get(i)).RequiredTech2 >= 0) {
/*  93 */         this.lines.add(new TechLine(i, 100 + TechnologyTree.iTechnologyWidth / 2 + (TechnologyTree.iTechnologyWidth + 100) * ((TechnologyTree.Technology)TechnologyTree.lTechnology
/*  94 */               .get(((TechnologyTree.Technology)TechnologyTree.lTechnology.get(i)).RequiredTech2)).TreeColumn, 15 + TechnologyTree.iTechnologyHeight / 2 + (TechnologyTree.iTechnologyHeight + 15) * ((TechnologyTree.Technology)TechnologyTree.lTechnology
/*  95 */               .get(((TechnologyTree.Technology)TechnologyTree.lTechnology.get(i)).RequiredTech2)).TreeRow, 100 + TechnologyTree.iTechnologyWidth / 2 + (TechnologyTree.iTechnologyWidth + 100) * ((TechnologyTree.Technology)TechnologyTree.lTechnology
/*     */               
/*  97 */               .get(i)).TreeColumn, 15 + TechnologyTree.iTechnologyHeight / 2 + (TechnologyTree.iTechnologyHeight + 15) * ((TechnologyTree.Technology)TechnologyTree.lTechnology
/*  98 */               .get(i)).TreeRow, 
/*  99 */               Game.getCiv(Game.player.iCivID).getTechResearched(i)));
/*     */       }
/*     */     } 
/*     */     
/* 103 */     buttonY = 0;
/*     */     int iSize;
/* 105 */     for (i = 0, iSize = menuElements.size(); i < iSize; i++) {
/* 106 */       if (buttonY < ((MenuElement)menuElements.get(i)).getPosY() + ((MenuElement)menuElements.get(i)).getHeight() + CFG.PADDING) {
/* 107 */         buttonY = ((MenuElement)menuElements.get(i)).getPosY() + ((MenuElement)menuElements.get(i)).getHeight() + CFG.PADDING;
/*     */       }
/*     */     } 
/*     */     
/* 111 */     int tMenuHeight = Math.min(buttonY, CFG.GAME_HEIGHT - menuY - CFG.PADDING * 2);
/*     */     
/* 113 */     int tMaxX = 0;
/* 114 */     for (int j = 0, k = menuElements.size(); j < k; j++) {
/* 115 */       if (((MenuElement)menuElements.get(j)).getPosX() + ((MenuElement)menuElements.get(j)).getWidth() > tMaxX) {
/* 116 */         tMaxX = ((MenuElement)menuElements.get(j)).getPosX() + ((MenuElement)menuElements.get(j)).getWidth();
/*     */       }
/*     */     } 
/*     */     
/* 120 */     tMaxX += 100;
/*     */     
/* 122 */     menuElements.add(new Empty(0, 0, tMaxX, buttonY));
/*     */ 
/*     */ 
/*     */     
/* 126 */     buttonY = (int)Math.max(buttonY, (TechnologyTree.iTechnologyHeight + 15) * (GameValues.inGame.TECH_TREE_NUM_OF_ROWS + 0.25F) + (paddingTop * 2));
/*     */ 
/*     */ 
/*     */     
/* 130 */     initMenu((MenuTitle)new MenuTitleTechTree(Game.lang.get("TechnologyTree"), titleHeight, false, false)
/*     */         {
/*     */           public long getTime() {
/* 133 */             return InGame_TechnologyTree.lTime;
/*     */           }
/*     */         }0, CFG.GAME_HEIGHT / 2 - tMenuHeight / 2, menuWidth, tMenuHeight, menuElements, false, true);
/*     */     
/* 137 */     this.iMapPosY = (int)(Math.max(0, Game.mapBG.iHeightOfMapTech - CFG.GAME_HEIGHT) * Game.oR.nextInt(100) / 100.0F);
/* 138 */     this.iLinesSize = this.lines.size();
/*     */     
/* 140 */     if (centerToPosX != 0) {
/* 141 */       setMenuPosX(-centerToPosX + CFG.GAME_WIDTH / 4);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 147 */     float fA = 1.0F;
/* 148 */     if (lTime + 60L >= CFG.currentTimeMillis) {
/* 149 */       fA = (float)(CFG.currentTimeMillis - lTime) / 60.0F;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 157 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_BG.r, Colors.COLOR_GRADIENT_BG.g, Colors.COLOR_GRADIENT_BG.b, 0.6F * fA));
/* 158 */     ImageManager.getImage(Images.gradientVertical).draw(oSB, iTranslateX, 
/* 159 */         getPosY() - getTitle().getHeight() - CFG.BUTTON_HEIGHT2 / 2 + iTranslateY, CFG.GAME_WIDTH, CFG.BUTTON_HEIGHT2 / 2, false, true);
/*     */ 
/*     */     
/* 162 */     ImageManager.getImage(Images.gradientVertical).draw(oSB, iTranslateX, 
/* 163 */         getPosY() + getHeight() + iTranslateY, CFG.GAME_WIDTH, CFG.BUTTON_HEIGHT2 / 2);
/*     */ 
/*     */     
/* 166 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_BG.r, Colors.COLOR_GRADIENT_BG.g, Colors.COLOR_GRADIENT_BG.b, 0.3F * fA));
/* 167 */     Images.gradientXY.draw(oSB, iTranslateX, 
/* 168 */         getPosY() - getTitle().getHeight() - CFG.BUTTON_HEIGHT2 / 2 + iTranslateY, CFG.GAME_WIDTH, CFG.BUTTON_HEIGHT2 / 2);
/*     */ 
/*     */     
/* 171 */     Images.gradientXY.draw(oSB, iTranslateX, 
/* 172 */         getPosY() + getHeight() + iTranslateY, CFG.GAME_WIDTH, CFG.BUTTON_HEIGHT2 / 2, false, true);
/*     */ 
/*     */     
/* 175 */     oSB.setColor(Color.WHITE);
/*     */     
/* 177 */     if (lTime + 60L >= CFG.currentTimeMillis) {
/* 178 */       iTranslateY = iTranslateY - CFG.BUTTON_HEIGHT + (int)(CFG.BUTTON_HEIGHT * (float)(CFG.currentTimeMillis - lTime) / 60.0F);
/*     */     }
/*     */     
/* 181 */     Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() - getTitle().getHeight() + iTranslateY, getWidth(), getHeight() + getTitle().getHeight() + CFG.PADDING);
/* 182 */     ImageManager.getImage(Images.insideTechTree).draw2(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight() + CFG.PADDING, false, true);
/*     */ 
/*     */     
/* 185 */     Renderer.clipView_Start(oSB, getPosX() + iTranslateX, CFG.GAME_HEIGHT - 
/* 186 */         getPosY() + iTranslateY, 
/* 187 */         getWidth(), -getHeight());
/*     */     
/* 189 */     Renderer.setShaderWater(oSB);
/* 190 */     ImageManager.getImage(Images.waves).draw2(oSB, 0, 0, CFG.GAME_WIDTH, CFG.GAME_HEIGHT, -getMenuPosX(), -getMenuPosY());
/* 191 */     Renderer.setShaderDefault(oSB);
/*     */     
/* 193 */     if ((Game.map.getActiveMap_MapData()).mapData.BackgroundZoomOut_Enable) {
/* 194 */       oSB.setColor(new Color(1.0F, 1.0F, 1.0F, 0.15F));
/*     */       
/* 196 */       Game.mapBG.drawMapBG2_TechTree(oSB, getPosX() + getMenuPosX() + iTranslateX, getPosY() + iTranslateY);
/* 197 */       oSB.setColor(Color.WHITE);
/*     */     } else {
/*     */       
/* 200 */       oSB.setColor(new Color(1.0F, 1.0F, 1.0F, 0.25F));
/*     */       
/* 202 */       oSB.setShader(Renderer.shaderAlpha);
/*     */       
/* 204 */       InitGame.background.getTexture().bind(1);
/* 205 */       Gdx.gl.glActiveTexture(33984);
/*     */       
/* 207 */       Images.gradientFull.draw(oSB, (CFG.GAME_WIDTH - InitGame.backgroundWidth) / 2 + iTranslateX, (CFG.GAME_HEIGHT - InitGame.backgroundHeight) / 2 + iTranslateY, InitGame.backgroundWidth, InitGame.backgroundHeight);
/*     */       
/* 209 */       Images.gradientXY.draw(oSB, (CFG.GAME_WIDTH - InitGame.backgroundWidth) / 2 + iTranslateX, (CFG.GAME_HEIGHT - InitGame.backgroundHeight) / 2 + iTranslateY, InitGame.backgroundWidth, InitGame.backgroundHeight);
/*     */       
/* 211 */       oSB.flush();
/* 212 */       oSB.setShader(Renderer.shaderDefault);
/* 213 */       oSB.setColor(Color.WHITE);
/*     */     } 
/*     */     
/* 216 */     Renderer.clipView_End(oSB);
/*     */     
/* 218 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_BG_BLUE.r, Colors.COLOR_GRADIENT_BG_BLUE.g, Colors.COLOR_GRADIENT_BG_BLUE.b, 0.25F));
/* 219 */     Images.pix.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight() - 1);
/*     */     
/* 221 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_BG_BLUE.r, Colors.COLOR_GRADIENT_BG_BLUE.g, Colors.COLOR_GRADIENT_BG_BLUE.b, 1.0F));
/* 222 */     ImageManager.getImage(Images.gradientVertical).draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight() - 1, false, true);
/*     */     
/* 224 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_BG_BLUE.r, Colors.COLOR_GRADIENT_BG_BLUE.g, Colors.COLOR_GRADIENT_BG_BLUE.b, 0.35F));
/* 225 */     Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight() - 1);
/*     */     
/* 227 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.5F));
/* 228 */     ImageManager.getImage(Images.gradientVertical).draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), CFG.PADDING * 4);
/* 229 */     Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), CFG.PADDING * 4, false, true);
/*     */     
/* 231 */     oSB.setColor(new Color(1.0F, 1.0F, 1.0F, 0.15F));
/* 232 */     sparksAnimation.draw2(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - Images.sparkHeight + iTranslateY, getWidth(), Images.sparkHeight);
/* 233 */     oSB.setColor(Color.WHITE);
/*     */ 
/*     */ 
/*     */     
/* 237 */     for (int i = 0; i < this.iLinesSize; i++) {
/* 238 */       ((TechLine)this.lines.get(i)).lPointsX.get(0);
/*     */       
/* 240 */       for (int j = 0, jSize = ((TechLine)this.lines.get(i)).lPointsX.size(); j < jSize; j++) {
/* 241 */         ((Vector2)((TechLine)this.lines.get(i)).nPath.get(j)).x = (getPosX() + getMenuPosX() + iTranslateX + ((Integer)((TechLine)this.lines.get(i)).lPointsX.get(j)).intValue());
/* 242 */         ((Vector2)((TechLine)this.lines.get(i)).nPath.get(j)).y = -(getMenuPosY() + iTranslateY + ((Integer)((TechLine)this.lines.get(i)).lPointsY.get(j)).intValue());
/*     */       } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 249 */       Renderer.shapeDrawer.setColor(new Color(0.0F, 0.0F, 0.0F, 0.5F));
/* 250 */       Renderer.shapeDrawer.path((Iterable)(this.lines.get(i)).nPath, 3.0F, JoinType.SMOOTH, true);
/*     */ 
/*     */       
/* 253 */       if (((TechLine)this.lines.get(i)).researched) {
/* 254 */         Renderer.shapeDrawer.setColor(new Color(0.39215687F, 0.33333334F, 0.19607843F, 1.0F));
/*     */       } else {
/* 256 */         Renderer.shapeDrawer.setColor(new Color(0.3137255F, 0.3137255F, 0.3137255F, 1.0F));
/*     */       } 
/* 258 */       Renderer.shapeDrawer.path((Iterable)(this.lines.get(i)).nPath, 1.0F, JoinType.SMOOTH, true);
/*     */     } 
/*     */     
/* 261 */     Renderer.oSBBorder.end();
/* 262 */     Renderer.oSBBorder.begin();
/*     */     
/* 264 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setVisible(boolean visible) {
/* 269 */     super.setVisible(visible);
/* 270 */     lTime = CFG.currentTimeMillis;
/*     */   }
/*     */ 
/*     */   
/*     */   public class TechLine
/*     */   {
/*     */     public boolean researched = false;
/*     */     public int iTechID;
/* 278 */     private Array<Vector2> nPath = new Array();
/*     */     
/* 280 */     public List<Integer> lPointsX = new ArrayList<>();
/* 281 */     public List<Integer> lPointsY = new ArrayList<>();
/*     */     
/*     */     public TechLine(int iTechID, int iX, int iY, int iX2, int iY2, boolean researched) {
/* 284 */       this.iTechID = iTechID;
/* 285 */       this.researched = researched;
/*     */       
/* 287 */       this.lPointsX.add(Integer.valueOf(iX));
/* 288 */       this.lPointsY.add(Integer.valueOf(iY));
/*     */       
/* 290 */       if (iY != iY2) {
/* 291 */         int mod = (iY > iY2) ? -1 : 1;
/*     */         
/* 293 */         this.lPointsX.add(Integer.valueOf(iX2 - TechnologyTree.iTechnologyWidth / 2 - 50 - 8));
/* 294 */         this.lPointsY.add(Integer.valueOf(iY));
/*     */         
/* 296 */         this.lPointsX.add(Integer.valueOf(iX2 - TechnologyTree.iTechnologyWidth / 2 - 50 - 6));
/* 297 */         this.lPointsY.add(Integer.valueOf(iY + 1 * mod));
/*     */         
/* 299 */         this.lPointsX.add(Integer.valueOf(iX2 - TechnologyTree.iTechnologyWidth / 2 - 50 - 4));
/* 300 */         this.lPointsY.add(Integer.valueOf(iY + 2 * mod));
/*     */         
/* 302 */         this.lPointsX.add(Integer.valueOf(iX2 - TechnologyTree.iTechnologyWidth / 2 - 50 - 2));
/* 303 */         this.lPointsY.add(Integer.valueOf(iY + 4 * mod));
/*     */         
/* 305 */         this.lPointsX.add(Integer.valueOf(iX2 - TechnologyTree.iTechnologyWidth / 2 - 50 - 1));
/* 306 */         this.lPointsY.add(Integer.valueOf(iY + 6 * mod));
/*     */         
/* 308 */         this.lPointsX.add(Integer.valueOf(iX2 - TechnologyTree.iTechnologyWidth / 2 - 50));
/* 309 */         this.lPointsY.add(Integer.valueOf(iY + 8 * mod));
/*     */ 
/*     */         
/* 312 */         this.lPointsX.add(Integer.valueOf(iX2 - TechnologyTree.iTechnologyWidth / 2 - 50));
/* 313 */         this.lPointsY.add(Integer.valueOf(iY2 - 8 * mod));
/*     */         
/* 315 */         this.lPointsX.add(Integer.valueOf(iX2 - TechnologyTree.iTechnologyWidth / 2 - 50 + 1));
/* 316 */         this.lPointsY.add(Integer.valueOf(iY2 - 6 * mod));
/*     */         
/* 318 */         this.lPointsX.add(Integer.valueOf(iX2 - TechnologyTree.iTechnologyWidth / 2 - 50 + 2));
/* 319 */         this.lPointsY.add(Integer.valueOf(iY2 - 4 * mod));
/*     */         
/* 321 */         this.lPointsX.add(Integer.valueOf(iX2 - TechnologyTree.iTechnologyWidth / 2 - 50 + 4));
/* 322 */         this.lPointsY.add(Integer.valueOf(iY2 - 2 * mod));
/*     */         
/* 324 */         this.lPointsX.add(Integer.valueOf(iX2 - TechnologyTree.iTechnologyWidth / 2 - 50 + 6));
/* 325 */         this.lPointsY.add(Integer.valueOf(iY2 - 1 * mod));
/*     */         
/* 327 */         this.lPointsX.add(Integer.valueOf(iX2 - TechnologyTree.iTechnologyWidth / 2 - 50 + 8));
/* 328 */         this.lPointsY.add(Integer.valueOf(iY2));
/*     */       } 
/*     */       
/* 331 */       this.lPointsX.add(Integer.valueOf(iX2));
/* 332 */       this.lPointsY.add(Integer.valueOf(iY2));
/*     */       
/* 334 */       for (int i = this.lPointsX.size() - 1; i >= 0; i--) {
/* 335 */         this.nPath.add(new Vector2(0.0F, 0.0F));
/*     */       }
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void onHovered() {
/* 342 */     super.onHovered();
/* 343 */     Game.menuManager.setOrderOfMenu_TechnologyTree();
/*     */   }
/*     */ 
/*     */   
/*     */   public void actionCloseMenu() {
/* 348 */     super.actionCloseMenu();
/* 349 */     Game.menuManager.setVisibleInGame_TechnologyTree(false);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusInGame\Technology\InGame_TechnologyTree.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */