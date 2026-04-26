/*     */ package aoc.kingdoms.lukasz.menusInGame;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*     */ import aoc.kingdoms.lukasz.jakowski.Missions.Mission;
/*     */ import aoc.kingdoms.lukasz.jakowski.Missions.MissionTree;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.SparksAnimation;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitle;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitleTechTree;
/*     */ import aoc.kingdoms.lukasz.menu_element.Empty;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonMissionTree;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonMissionTreeCiv;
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
/*     */ public class InGame_MissionTree
/*     */   extends Menu
/*     */ {
/*  36 */   public static SparksAnimation sparksAnimation = new SparksAnimation();
/*     */   
/*     */   protected static final int ANIMATION_TIME = 60;
/*  39 */   public static long lTime = 0L;
/*     */   
/*  41 */   public int iMapPosY = 0;
/*     */   
/*  43 */   public List<TechLine> lines = new ArrayList<>();
/*  44 */   public int iLinesSize = 0;
/*     */   
/*     */   public InGame_MissionTree() {
/*  47 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  49 */     int paddingLeft = CFG.PADDING * 2;
/*  50 */     int paddingTop = CFG.PADDING * 4;
/*     */     
/*  52 */     int titleHeight = ImageManager.getImage(Images.titleTechTree).getHeight();
/*     */     
/*  54 */     int menuWidth = CFG.GAME_WIDTH;
/*     */     
/*  56 */     int menuX = CFG.BUTTON_WIDTH + Renderer.boxBGExtraY + CFG.PADDING;
/*  57 */     int menuY = ImageManager.getImage(Images.topStats).getHeight() + CFG.PADDING * 2 + ImageManager.getImage(Images.title928).getHeight();
/*     */     
/*  59 */     int buttonY = paddingTop;
/*  60 */     int buttonX = paddingLeft;
/*     */     
/*  62 */     int centerToPosX = 0;
/*     */     
/*  64 */     if ((Game.getCiv(Game.player.iCivID)).iMissionsSize > 0) {
/*  65 */       for (int m = 0; m < (Game.getCiv(Game.player.iCivID)).iMissionsSize; m++) {
/*  66 */         boolean missionUnlocked = MissionTree.haveUnlockedMission_Civ(Game.player.iCivID, m);
/*  67 */         boolean missionCanBeUnlocked = MissionTree.canRunMission_Civ(Game.player.iCivID, m);
/*     */         
/*  69 */         menuElements.add(new ButtonMissionTreeCiv(m, ((Mission)(Game.getCiv(Game.player.iCivID)).lMissions.get(m)).ImageID, 100 + (MissionTree.iMissionWidth + 100) * 
/*  70 */               ((Mission)(Game.getCiv(Game.player.iCivID)).lMissions.get(m)).TreeColumn, 15 + (MissionTree.iMissionHeight + 15) * 
/*  71 */               ((Mission)(Game.getCiv(Game.player.iCivID)).lMissions.get(m)).TreeRow, missionUnlocked, missionCanBeUnlocked));
/*     */         
/*  73 */         if (((Mission)(Game.getCiv(Game.player.iCivID)).lMissions.get(m)).RequiredMission >= 0) {
/*  74 */           this.lines.add(new TechLine(m, 100 + MissionTree.iMissionWidth / 2 + (MissionTree.iMissionWidth + 100) * 
/*  75 */                 ((Mission)(Game.getCiv(Game.player.iCivID)).lMissions.get(((Mission)(Game.getCiv(Game.player.iCivID)).lMissions.get(m)).RequiredMission)).TreeColumn, 15 + MissionTree.iMissionHeight / 2 + (MissionTree.iMissionHeight + 15) * 
/*  76 */                 ((Mission)(Game.getCiv(Game.player.iCivID)).lMissions.get(((Mission)(Game.getCiv(Game.player.iCivID)).lMissions.get(m)).RequiredMission)).TreeRow, 100 + MissionTree.iMissionWidth / 2 + (MissionTree.iMissionWidth + 100) * 
/*     */                 
/*  78 */                 ((Mission)(Game.getCiv(Game.player.iCivID)).lMissions.get(m)).TreeColumn, 15 + MissionTree.iMissionHeight / 2 + (MissionTree.iMissionHeight + 15) * 
/*  79 */                 ((Mission)(Game.getCiv(Game.player.iCivID)).lMissions.get(m)).TreeRow, missionUnlocked));
/*     */         }
/*     */ 
/*     */         
/*  83 */         if (((Mission)(Game.getCiv(Game.player.iCivID)).lMissions.get(m)).RequiredMission2 >= 0) {
/*  84 */           this.lines.add(new TechLine(m, 100 + MissionTree.iMissionWidth / 2 + (MissionTree.iMissionWidth + 100) * 
/*  85 */                 ((Mission)(Game.getCiv(Game.player.iCivID)).lMissions.get(((Mission)(Game.getCiv(Game.player.iCivID)).lMissions.get(m)).RequiredMission2)).TreeColumn, 15 + MissionTree.iMissionHeight / 2 + (MissionTree.iMissionHeight + 15) * 
/*  86 */                 ((Mission)(Game.getCiv(Game.player.iCivID)).lMissions.get(((Mission)(Game.getCiv(Game.player.iCivID)).lMissions.get(m)).RequiredMission2)).TreeRow, 100 + MissionTree.iMissionWidth / 2 + (MissionTree.iMissionWidth + 100) * 
/*     */                 
/*  88 */                 ((Mission)(Game.getCiv(Game.player.iCivID)).lMissions.get(m)).TreeColumn, 15 + MissionTree.iMissionHeight / 2 + (MissionTree.iMissionHeight + 15) * 
/*  89 */                 ((Mission)(Game.getCiv(Game.player.iCivID)).lMissions.get(m)).TreeRow, missionUnlocked));
/*     */         }
/*     */       }
/*     */     
/*     */     } else {
/*     */       
/*  95 */       for (int m = 0; m < MissionTree.iMissionsSize; m++) {
/*  96 */         boolean missionUnlocked = MissionTree.haveUnlockedMission(Game.player.iCivID, m);
/*  97 */         boolean missionCanBeUnlocked = MissionTree.canRunMission(Game.player.iCivID, m);
/*     */         
/*  99 */         menuElements.add(new ButtonMissionTree(m, ((Mission)MissionTree.lMissions.get(m)).ImageID, 100 + (MissionTree.iMissionWidth + 100) * ((Mission)MissionTree.lMissions
/* 100 */               .get(m)).TreeColumn, 15 + (MissionTree.iMissionHeight + 15) * ((Mission)MissionTree.lMissions
/* 101 */               .get(m)).TreeRow, missionUnlocked, missionCanBeUnlocked));
/*     */         
/* 103 */         if (((Mission)MissionTree.lMissions.get(m)).RequiredMission >= 0) {
/* 104 */           this.lines.add(new TechLine(m, 100 + MissionTree.iMissionWidth / 2 + (MissionTree.iMissionWidth + 100) * ((Mission)MissionTree.lMissions
/* 105 */                 .get(((Mission)MissionTree.lMissions.get(m)).RequiredMission)).TreeColumn, 15 + MissionTree.iMissionHeight / 2 + (MissionTree.iMissionHeight + 15) * ((Mission)MissionTree.lMissions
/* 106 */                 .get(((Mission)MissionTree.lMissions.get(m)).RequiredMission)).TreeRow, 100 + MissionTree.iMissionWidth / 2 + (MissionTree.iMissionWidth + 100) * ((Mission)MissionTree.lMissions
/*     */                 
/* 108 */                 .get(m)).TreeColumn, 15 + MissionTree.iMissionHeight / 2 + (MissionTree.iMissionHeight + 15) * ((Mission)MissionTree.lMissions
/* 109 */                 .get(m)).TreeRow, missionUnlocked));
/*     */         }
/*     */ 
/*     */         
/* 113 */         if (((Mission)MissionTree.lMissions.get(m)).RequiredMission2 >= 0) {
/* 114 */           this.lines.add(new TechLine(m, 100 + MissionTree.iMissionWidth / 2 + (MissionTree.iMissionWidth + 100) * ((Mission)MissionTree.lMissions
/* 115 */                 .get(((Mission)MissionTree.lMissions.get(m)).RequiredMission2)).TreeColumn, 15 + MissionTree.iMissionHeight / 2 + (MissionTree.iMissionHeight + 15) * ((Mission)MissionTree.lMissions
/* 116 */                 .get(((Mission)MissionTree.lMissions.get(m)).RequiredMission2)).TreeRow, 100 + MissionTree.iMissionWidth / 2 + (MissionTree.iMissionWidth + 100) * ((Mission)MissionTree.lMissions
/*     */                 
/* 118 */                 .get(m)).TreeColumn, 15 + MissionTree.iMissionHeight / 2 + (MissionTree.iMissionHeight + 15) * ((Mission)MissionTree.lMissions
/* 119 */                 .get(m)).TreeRow, missionUnlocked));
/*     */         }
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 125 */     buttonY = 0;
/*     */     
/* 127 */     for (int i = 0, iSize = menuElements.size(); i < iSize; i++) {
/* 128 */       if (buttonY < ((MenuElement)menuElements.get(i)).getPosY() + ((MenuElement)menuElements.get(i)).getHeight() + CFG.PADDING) {
/* 129 */         buttonY = ((MenuElement)menuElements.get(i)).getPosY() + ((MenuElement)menuElements.get(i)).getHeight() + CFG.PADDING;
/*     */       }
/*     */     } 
/*     */     
/* 133 */     int tMenuHeight = Math.min(buttonY, CFG.GAME_HEIGHT - menuY - CFG.PADDING * 2);
/*     */     
/* 135 */     int tMaxX = 0;
/* 136 */     for (int j = 0, k = menuElements.size(); j < k; j++) {
/* 137 */       if (((MenuElement)menuElements.get(j)).getPosX() + ((MenuElement)menuElements.get(j)).getWidth() > tMaxX) {
/* 138 */         tMaxX = ((MenuElement)menuElements.get(j)).getPosX() + ((MenuElement)menuElements.get(j)).getWidth();
/*     */       }
/*     */     } 
/*     */     
/* 142 */     tMaxX += 100;
/*     */     
/* 144 */     menuElements.add(new Empty(0, 0, tMaxX, buttonY));
/*     */     
/* 146 */     buttonY = (int)Math.max(buttonY, (MissionTree.iMissionHeight + 15) * (GameValues.inGame.TECH_TREE_NUM_OF_ROWS + 0.25F) + (paddingTop * 2));
/*     */     
/* 148 */     initMenu((MenuTitle)new MenuTitleTechTree(Game.getCiv(Game.player.iCivID).getCivName() + ": " + Game.lang.get("Missions"), titleHeight, false, false)
/*     */         {
/*     */           public long getTime() {
/* 151 */             return InGame_MissionTree.lTime;
/*     */           }
/*     */ 
/*     */           
/*     */           public void draw(SpriteBatch oSB, int nPosX, int nPosY, int nWidth, Status titleStatus) {
/* 156 */             draw2(oSB, nPosX, nPosY, nWidth, titleStatus);
/*     */           }
/*     */         }0, CFG.GAME_HEIGHT / 2 - tMenuHeight / 2, menuWidth, tMenuHeight, menuElements, false, true);
/*     */     
/* 160 */     this.iMapPosY = (int)(Math.max(0, Game.mapBG.iHeightOfMapTech - CFG.GAME_HEIGHT) * Game.oR.nextInt(100) / 100.0F);
/* 161 */     this.iLinesSize = this.lines.size();
/*     */     
/* 163 */     if (centerToPosX != 0) {
/* 164 */       setMenuPosX(-centerToPosX + CFG.GAME_WIDTH / 4);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 170 */     float fA = 1.0F;
/* 171 */     if (lTime + 60L >= CFG.currentTimeMillis) {
/* 172 */       fA = (float)(CFG.currentTimeMillis - lTime) / 60.0F;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 180 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_BG.r, Colors.COLOR_GRADIENT_BG.g, Colors.COLOR_GRADIENT_BG.b, 0.6F * fA));
/* 181 */     ImageManager.getImage(Images.gradientVertical).draw(oSB, iTranslateX, 
/* 182 */         getPosY() - getTitle().getHeight() - CFG.BUTTON_HEIGHT2 / 2 + iTranslateY, CFG.GAME_WIDTH, CFG.BUTTON_HEIGHT2 / 2, false, true);
/*     */ 
/*     */     
/* 185 */     ImageManager.getImage(Images.gradientVertical).draw(oSB, iTranslateX, 
/* 186 */         getPosY() + getHeight() + iTranslateY, CFG.GAME_WIDTH, CFG.BUTTON_HEIGHT2 / 2);
/*     */ 
/*     */     
/* 189 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_BG.r, Colors.COLOR_GRADIENT_BG.g, Colors.COLOR_GRADIENT_BG.b, 0.3F * fA));
/* 190 */     Images.gradientXY.draw(oSB, iTranslateX, 
/* 191 */         getPosY() - getTitle().getHeight() - CFG.BUTTON_HEIGHT2 / 2 + iTranslateY, CFG.GAME_WIDTH, CFG.BUTTON_HEIGHT2 / 2);
/*     */ 
/*     */     
/* 194 */     Images.gradientXY.draw(oSB, iTranslateX, 
/* 195 */         getPosY() + getHeight() + iTranslateY, CFG.GAME_WIDTH, CFG.BUTTON_HEIGHT2 / 2, false, true);
/*     */ 
/*     */     
/* 198 */     oSB.setColor(Color.WHITE);
/*     */     
/* 200 */     if (lTime + 60L >= CFG.currentTimeMillis) {
/* 201 */       iTranslateY = iTranslateY - CFG.BUTTON_HEIGHT + (int)(CFG.BUTTON_HEIGHT * (float)(CFG.currentTimeMillis - lTime) / 60.0F);
/*     */     }
/*     */     
/* 204 */     Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() - getTitle().getHeight() + iTranslateY, getWidth(), getHeight() + getTitle().getHeight() + CFG.PADDING);
/* 205 */     ImageManager.getImage(Images.insideTechTree).draw2(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight() + CFG.PADDING, false, true);
/*     */ 
/*     */     
/* 208 */     Renderer.clipView_Start(oSB, getPosX() + iTranslateX, CFG.GAME_HEIGHT - 
/* 209 */         getPosY() + iTranslateY, 
/* 210 */         getWidth(), -getHeight());
/*     */     
/* 212 */     Renderer.setShaderWater(oSB);
/* 213 */     ImageManager.getImage(Images.waves).draw2(oSB, 0, 0, CFG.GAME_WIDTH, CFG.GAME_HEIGHT, -getMenuPosX(), -getMenuPosY());
/* 214 */     Renderer.setShaderDefault(oSB);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 223 */     oSB.setColor(new Color(1.0F, 1.0F, 1.0F, 0.25F));
/*     */     
/* 225 */     oSB.setShader(Renderer.shaderAlpha);
/*     */     
/* 227 */     InitGame.background.getTexture().bind(1);
/* 228 */     Gdx.gl.glActiveTexture(33984);
/*     */     
/* 230 */     Images.gradientFull.draw(oSB, (CFG.GAME_WIDTH - InitGame.backgroundWidth) / 2 + iTranslateX, (CFG.GAME_HEIGHT - InitGame.backgroundHeight) / 2 + iTranslateY, InitGame.backgroundWidth, InitGame.backgroundHeight);
/*     */     
/* 232 */     Images.gradientXY.draw(oSB, (CFG.GAME_WIDTH - InitGame.backgroundWidth) / 2 + iTranslateX, (CFG.GAME_HEIGHT - InitGame.backgroundHeight) / 2 + iTranslateY, InitGame.backgroundWidth, InitGame.backgroundHeight);
/*     */     
/* 234 */     oSB.flush();
/* 235 */     oSB.setShader(Renderer.shaderDefault);
/* 236 */     oSB.setColor(Color.WHITE);
/*     */     
/* 238 */     Renderer.clipView_End(oSB);
/*     */     
/* 240 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_BG_BLUE.r, Colors.COLOR_GRADIENT_BG_BLUE.g, Colors.COLOR_GRADIENT_BG_BLUE.b, 0.25F));
/* 241 */     Images.pix.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight() - 1);
/*     */     
/* 243 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_BG_BLUE.r, Colors.COLOR_GRADIENT_BG_BLUE.g, Colors.COLOR_GRADIENT_BG_BLUE.b, 1.0F));
/* 244 */     ImageManager.getImage(Images.gradientVertical).draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight() - 1, false, true);
/*     */     
/* 246 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_BG_BLUE.r, Colors.COLOR_GRADIENT_BG_BLUE.g, Colors.COLOR_GRADIENT_BG_BLUE.b, 0.35F));
/* 247 */     Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight() - 1);
/*     */     
/* 249 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.5F));
/* 250 */     ImageManager.getImage(Images.gradientVertical).draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), CFG.PADDING * 4);
/* 251 */     Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), CFG.PADDING * 4, false, true);
/*     */     
/* 253 */     oSB.setColor(new Color(1.0F, 1.0F, 1.0F, 0.15F));
/* 254 */     sparksAnimation.draw2(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - Images.sparkHeight + iTranslateY, getWidth(), Images.sparkHeight);
/* 255 */     oSB.setColor(Color.WHITE);
/*     */ 
/*     */ 
/*     */     
/* 259 */     for (int i = 0; i < this.iLinesSize; i++) {
/* 260 */       ((TechLine)this.lines.get(i)).lPointsX.get(0);
/*     */       
/* 262 */       for (int j = 0, jSize = ((TechLine)this.lines.get(i)).lPointsX.size(); j < jSize; j++) {
/* 263 */         ((Vector2)((TechLine)this.lines.get(i)).nPath.get(j)).x = (getPosX() + getMenuPosX() + iTranslateX + ((Integer)((TechLine)this.lines.get(i)).lPointsX.get(j)).intValue());
/* 264 */         ((Vector2)((TechLine)this.lines.get(i)).nPath.get(j)).y = -(getMenuPosY() + iTranslateY + ((Integer)((TechLine)this.lines.get(i)).lPointsY.get(j)).intValue());
/*     */       } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 271 */       Renderer.shapeDrawer.setColor(new Color(0.0F, 0.0F, 0.0F, 0.5F));
/* 272 */       Renderer.shapeDrawer.path((Iterable)(this.lines.get(i)).nPath, 3.0F, JoinType.SMOOTH, true);
/*     */ 
/*     */       
/* 275 */       if (((TechLine)this.lines.get(i)).unlocked) {
/* 276 */         Renderer.shapeDrawer.setColor(new Color(0.39215687F, 0.33333334F, 0.19607843F, 1.0F));
/*     */       } else {
/* 278 */         Renderer.shapeDrawer.setColor(new Color(0.3137255F, 0.3137255F, 0.3137255F, 1.0F));
/*     */       } 
/* 280 */       Renderer.shapeDrawer.path((Iterable)(this.lines.get(i)).nPath, 1.0F, JoinType.SMOOTH, true);
/*     */     } 
/*     */     
/* 283 */     Renderer.oSBBorder.end();
/* 284 */     Renderer.oSBBorder.begin();
/*     */     
/* 286 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setVisible(boolean visible) {
/* 291 */     super.setVisible(visible);
/* 292 */     lTime = CFG.currentTimeMillis;
/*     */   }
/*     */ 
/*     */   
/*     */   public class TechLine
/*     */   {
/*     */     public boolean unlocked = false;
/*     */     public int iMissionID;
/* 300 */     private Array<Vector2> nPath = new Array();
/*     */     
/* 302 */     public List<Integer> lPointsX = new ArrayList<>();
/* 303 */     public List<Integer> lPointsY = new ArrayList<>();
/*     */     
/*     */     public TechLine(int iMissionID, int iX, int iY, int iX2, int iY2, boolean unlocked) {
/* 306 */       this.iMissionID = iMissionID;
/* 307 */       this.unlocked = unlocked;
/*     */       
/* 309 */       this.lPointsX.add(Integer.valueOf(iX));
/* 310 */       this.lPointsY.add(Integer.valueOf(iY));
/*     */       
/* 312 */       if (iY != iY2) {
/* 313 */         int mod = (iY > iY2) ? -1 : 1;
/*     */         
/* 315 */         this.lPointsX.add(Integer.valueOf(iX2 - MissionTree.iMissionWidth / 2 - 50 - 8));
/* 316 */         this.lPointsY.add(Integer.valueOf(iY));
/*     */         
/* 318 */         this.lPointsX.add(Integer.valueOf(iX2 - MissionTree.iMissionWidth / 2 - 50 - 6));
/* 319 */         this.lPointsY.add(Integer.valueOf(iY + 1 * mod));
/*     */         
/* 321 */         this.lPointsX.add(Integer.valueOf(iX2 - MissionTree.iMissionWidth / 2 - 50 - 4));
/* 322 */         this.lPointsY.add(Integer.valueOf(iY + 2 * mod));
/*     */         
/* 324 */         this.lPointsX.add(Integer.valueOf(iX2 - MissionTree.iMissionWidth / 2 - 50 - 2));
/* 325 */         this.lPointsY.add(Integer.valueOf(iY + 4 * mod));
/*     */         
/* 327 */         this.lPointsX.add(Integer.valueOf(iX2 - MissionTree.iMissionWidth / 2 - 50 - 1));
/* 328 */         this.lPointsY.add(Integer.valueOf(iY + 6 * mod));
/*     */         
/* 330 */         this.lPointsX.add(Integer.valueOf(iX2 - MissionTree.iMissionWidth / 2 - 50));
/* 331 */         this.lPointsY.add(Integer.valueOf(iY + 8 * mod));
/*     */ 
/*     */         
/* 334 */         this.lPointsX.add(Integer.valueOf(iX2 - MissionTree.iMissionWidth / 2 - 50));
/* 335 */         this.lPointsY.add(Integer.valueOf(iY2 - 8 * mod));
/*     */         
/* 337 */         this.lPointsX.add(Integer.valueOf(iX2 - MissionTree.iMissionWidth / 2 - 50 + 1));
/* 338 */         this.lPointsY.add(Integer.valueOf(iY2 - 6 * mod));
/*     */         
/* 340 */         this.lPointsX.add(Integer.valueOf(iX2 - MissionTree.iMissionWidth / 2 - 50 + 2));
/* 341 */         this.lPointsY.add(Integer.valueOf(iY2 - 4 * mod));
/*     */         
/* 343 */         this.lPointsX.add(Integer.valueOf(iX2 - MissionTree.iMissionWidth / 2 - 50 + 4));
/* 344 */         this.lPointsY.add(Integer.valueOf(iY2 - 2 * mod));
/*     */         
/* 346 */         this.lPointsX.add(Integer.valueOf(iX2 - MissionTree.iMissionWidth / 2 - 50 + 6));
/* 347 */         this.lPointsY.add(Integer.valueOf(iY2 - 1 * mod));
/*     */         
/* 349 */         this.lPointsX.add(Integer.valueOf(iX2 - MissionTree.iMissionWidth / 2 - 50 + 8));
/* 350 */         this.lPointsY.add(Integer.valueOf(iY2));
/*     */       } 
/*     */       
/* 353 */       this.lPointsX.add(Integer.valueOf(iX2));
/* 354 */       this.lPointsY.add(Integer.valueOf(iY2));
/*     */       
/* 356 */       for (int i = this.lPointsX.size() - 1; i >= 0; i--) {
/* 357 */         this.nPath.add(new Vector2(0.0F, 0.0F));
/*     */       }
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void onHovered() {
/* 364 */     super.onHovered();
/* 365 */     Game.menuManager.setOrderOfMenu_TechnologyTree();
/*     */   }
/*     */ 
/*     */   
/*     */   public void actionCloseMenu() {
/* 370 */     super.actionCloseMenu();
/* 371 */     Game.menuManager.setVisibleInGame_TechnologyTree(false);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusInGame\InGame_MissionTree.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */