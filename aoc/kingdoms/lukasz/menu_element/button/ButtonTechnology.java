/*     */ package aoc.kingdoms.lukasz.menu_element.button;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.jakowski.SoundsManager;
/*     */ import aoc.kingdoms.lukasz.map.AdvantagesManager;
/*     */ import aoc.kingdoms.lukasz.map.BuildingsManager;
/*     */ import aoc.kingdoms.lukasz.map.LawsManager;
/*     */ import aoc.kingdoms.lukasz.map.army.ArmyManager;
/*     */ import aoc.kingdoms.lukasz.map.technology.TechnologyTree;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Button;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Button_TextBonus;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Button_TextBonusIdeology;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Button_Unit;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Image;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Line;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Title;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Technology.InGame_TechnologyChoose;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Technology.InGame_TechnologyTree;
/*     */ import aoc.kingdoms.lukasz.textures.Image;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.Gdx;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ButtonTechnology
/*     */   extends Button
/*     */ {
/*     */   public int iTechnologyID;
/*     */   public int iImageID;
/*     */   public int btnIMG;
/*     */   public String sCost;
/*     */   public int iCostWidth;
/*     */   public int iCostHeight;
/*  50 */   public String sQueue = null;
/*     */   
/*     */   public int iQueueWidth;
/*     */   
/*     */   public int iQueueHeight;
/*     */   
/*     */   public boolean inTechTree;
/*     */   public static int techIconWidth;
/*     */   public static int techIconHeight;
/*     */   public int iCivID;
/*  60 */   public List<Integer> ideologies = new ArrayList<>();
/*  61 */   public List<Integer> advantages = new ArrayList<>();
/*     */   
/*     */   public ButtonTechnology(int btnIMG, int iTechnologyID, int iPosX, int iPosY, boolean inTechTree, int iPosInQueue) {
/*  64 */     this.iCivID = Game.player.iCivID;
/*  65 */     init(btnIMG, iTechnologyID, iPosX, iPosY, inTechTree, iPosInQueue);
/*     */   }
/*     */   
/*     */   public ButtonTechnology(int btnIMG, int iTechnologyID, int iPosX, int iPosY, boolean inTechTree, int iPosInQueue, int iCivID) {
/*  69 */     this.iCivID = iCivID;
/*  70 */     init(btnIMG, iTechnologyID, iPosX, iPosY, inTechTree, iPosInQueue);
/*     */   }
/*     */   
/*     */   public void init(int btnIMG, int iTechnologyID, int iPosX, int iPosY, boolean inTechTree, int iPosInQueue) {
/*  74 */     this.iTechnologyID = iTechnologyID;
/*  75 */     this.btnIMG = btnIMG;
/*  76 */     this.iImageID = ((TechnologyTree.Technology)TechnologyTree.lTechnology.get(iTechnologyID)).ImageID;
/*     */     
/*  78 */     this.inTechTree = inTechTree;
/*     */     
/*  80 */     if (iPosInQueue >= 0) {
/*  81 */       this.sQueue = "" + (iPosInQueue + 1);
/*     */       
/*  83 */       Renderer.glyphLayout.setText(Renderer.fontMain.get(CFG.FONT_REGULAR_SMALL), this.sQueue);
/*  84 */       this.iQueueWidth = (int)Renderer.glyphLayout.width;
/*  85 */       this.iQueueHeight = (int)Renderer.glyphLayout.height;
/*     */     } 
/*     */     
/*  88 */     this.fontID = CFG.FONT_REGULAR;
/*  89 */     init(((TechnologyTree.Technology)TechnologyTree.lTechnology.get(iTechnologyID)).Name, this.fontID, this.iTextPositionX, iPosX, iPosY, TechnologyTree.iTechnologyWidth, TechnologyTree.iTechnologyHeight, true, true, false, false);
/*     */     
/*  91 */     this.sCost = "" + CFG.getPrecision2(TechnologyTree.getResearchCost(iTechnologyID, this.iCivID), 1);
/*     */     
/*  93 */     Renderer.glyphLayout.setText(Renderer.fontMain.get(CFG.FONT_REGULAR_SMALL), this.sCost);
/*  94 */     this.iCostWidth = (int)Renderer.glyphLayout.width;
/*  95 */     this.iCostHeight = (int)Renderer.glyphLayout.height;
/*     */     
/*  97 */     float iconScale = getImageScale(Game_Calendar.IMG_TECHNOLOGY);
/*     */     
/*  99 */     techIconWidth = (int)(ImageManager.getImage(Game_Calendar.IMG_TECHNOLOGY).getWidth() * iconScale);
/* 100 */     techIconHeight = (int)(ImageManager.getImage(Game_Calendar.IMG_TECHNOLOGY).getHeight() * iconScale);
/*     */     int i;
/* 102 */     for (i = 0; i < Game.ideologiesManager.getIdeologiesSize(); i++) {
/* 103 */       if ((Game.ideologiesManager.getIdeology(i)).REQUIRED_TECHNOLOGY == iTechnologyID) {
/* 104 */         this.ideologies.add(Integer.valueOf(i));
/*     */       }
/*     */     } 
/*     */     
/* 108 */     for (i = 0; i < AdvantagesManager.iAdvantagesSize; i++) {
/* 109 */       if (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(i)).RequiredTechID == iTechnologyID) {
/* 110 */         this.advantages.add(Integer.valueOf(i));
/*     */       }
/*     */     } 
/*     */ 
/*     */     
/* 115 */     if (inTechTree) {
/* 116 */       int tWMax = 0;
/* 117 */       while (this.iTextWidth >= getWidth() - CFG.PADDING * 5 - this.iCostWidth - techIconWidth && getText().length() > 5 && ++tWMax < 100) {
/* 118 */         setText(getText().substring(0, Math.max(1, getText().length() - 3)) + ".");
/*     */       }
/*     */     } else {
/*     */       
/* 122 */       int tWMax = 0;
/* 123 */       while (this.iTextWidth >= getWidth() - CFG.PADDING * 3 && getText().length() > 5 && ++tWMax < 100) {
/* 124 */         setText(getText().substring(0, Math.max(1, getText().length() - 3)) + ".");
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   protected void drawButtonBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 131 */     if (getIsHovered() || isActive) {
/* 132 */       Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight());
/*     */     }
/*     */     
/* 135 */     ImageManager.getImage(this.btnIMG).draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY);
/*     */     
/* 137 */     if (this.btnIMG == Images.techBlue || this.btnIMG == Images.techAvailable) {
/* 138 */       float fProgress = Game.getCiv(this.iCivID).getResearchProgress(this.iTechnologyID);
/*     */       
/* 140 */       if (fProgress > 0.0F) {
/* 141 */         ImageManager.getImage(Images.techResearched).draw2(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, (int)(ImageManager.getImage(Images.techResearched).getWidth() * fProgress), ImageManager.getImage(Images.techResearched).getHeight());
/*     */       }
/*     */     } 
/*     */     
/* 145 */     ((Image)TechnologyTree.technologyImages.get(this.iImageID)).draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY);
/*     */     
/* 147 */     if (getIsHovered()) {
/* 148 */       oSB.setColor(new Color(1.0F, 1.0F, 1.0F, 0.05F));
/* 149 */       ImageManager.getImage(Images.gradientFull2).draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, ImageManager.getImage(this.btnIMG).getWidth(), ImageManager.getImage(this.btnIMG).getHeight());
/* 150 */       Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, ImageManager.getImage(this.btnIMG).getWidth(), ImageManager.getImage(this.btnIMG).getHeight());
/* 151 */       oSB.setColor(Color.WHITE);
/*     */     } 
/*     */     
/* 154 */     if (this.btnIMG == Images.techResearched) {
/* 155 */       oSB.setColor(new Color(Colors.TECH_RESEARCHED.r, Colors.TECH_RESEARCHED.g, Colors.TECH_RESEARCHED.b, 0.8F));
/* 156 */       ImageManager.getImage(Images.techCorner).draw2(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth() - ImageManager.getImage(Images.techCorner).getWidth(), titleH());
/* 157 */       ImageManager.getImage(Images.techCorner).draw2(oSB, getPosX() + getWidth() - ImageManager.getImage(Images.techCorner).getWidth() + iTranslateX, getPosY() + iTranslateY, ImageManager.getImage(Images.techCorner).getWidth(), titleH(), true, false);
/*     */       
/* 159 */       oSB.setColor(new Color(Colors.TECH_RESEARCHED.r, Colors.TECH_RESEARCHED.g, Colors.TECH_RESEARCHED.b, 0.25F));
/* 160 */       oSB.setColor(new Color(Colors.COLOR_GRADIENT.r, Colors.COLOR_GRADIENT.g, Colors.COLOR_GRADIENT.b, 0.35F));
/* 161 */       Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), titleH());
/*     */       
/* 163 */       oSB.setColor(new Color(Colors.TECH_RESEARCHED2.r, Colors.TECH_RESEARCHED2.g, Colors.TECH_RESEARCHED2.b, 1.0F));
/* 164 */       Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), titleH());
/*     */ 
/*     */       
/* 167 */       oSB.setColor(new Color(Colors.TECH_RESEARCHED3.r, Colors.TECH_RESEARCHED3.g, Colors.TECH_RESEARCHED3.b, 0.8F));
/* 168 */       Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + titleH() + iTranslateY, getWidth(), CFG.PADDING, false, true);
/*     */       
/* 170 */       oSB.setColor(new Color(Colors.TECH_RESEARCHED.r, Colors.TECH_RESEARCHED.g, Colors.TECH_RESEARCHED.b, 1.0F));
/* 171 */       Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + titleH() + iTranslateY, getWidth(), 1);
/*     */     }
/* 173 */     else if (this.btnIMG == Images.techGray) {
/* 174 */       oSB.setColor(new Color(Colors.TECH_GRAY.r, Colors.TECH_GRAY.g, Colors.TECH_GRAY.b, 0.8F));
/* 175 */       ImageManager.getImage(Images.techCorner).draw2(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth() - ImageManager.getImage(Images.techCorner).getWidth(), titleH());
/* 176 */       ImageManager.getImage(Images.techCorner).draw2(oSB, getPosX() + getWidth() - ImageManager.getImage(Images.techCorner).getWidth() + iTranslateX, getPosY() + iTranslateY, ImageManager.getImage(Images.techCorner).getWidth(), titleH(), true, false);
/*     */       
/* 178 */       oSB.setColor(new Color(Colors.TECH_GRAY.r, Colors.TECH_GRAY.g, Colors.TECH_GRAY.b, 0.25F));
/* 179 */       oSB.setColor(new Color(Colors.COLOR_GRADIENT.r, Colors.COLOR_GRADIENT.g, Colors.COLOR_GRADIENT.b, 0.35F));
/* 180 */       Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), titleH());
/*     */       
/* 182 */       oSB.setColor(new Color(Colors.TECH_GRAY2.r, Colors.TECH_GRAY2.g, Colors.TECH_GRAY2.b, 1.0F));
/* 183 */       Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), titleH());
/*     */ 
/*     */       
/* 186 */       oSB.setColor(new Color(Colors.TECH_GRAY3.r, Colors.TECH_GRAY3.g, Colors.TECH_GRAY3.b, 0.8F));
/* 187 */       Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + titleH() + iTranslateY, getWidth(), CFG.PADDING, false, true);
/*     */       
/* 189 */       oSB.setColor(new Color(Colors.TECH_GRAY.r, Colors.TECH_GRAY.g, Colors.TECH_GRAY.b, 1.0F));
/* 190 */       Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + titleH() + iTranslateY, getWidth(), 1);
/*     */     }
/* 192 */     else if (this.btnIMG == Images.techBlue) {
/* 193 */       float fProgress = Game.getCiv(this.iCivID).getResearchProgress(this.iTechnologyID);
/*     */       
/* 195 */       if (fProgress >= 0.0F) {
/* 196 */         fProgress = Math.max(fProgress, 0.01F);
/*     */         
/* 198 */         Renderer.clipView_Start(oSB, getPosX() + (int)(getWidth() * fProgress) + iTranslateX, CFG.GAME_HEIGHT - getPosY() + iTranslateY, (int)(getWidth() - getWidth() * fProgress), -getHeight());
/*     */         
/* 200 */         oSB.setColor(new Color(Colors.TECH_BLUE.r, Colors.TECH_BLUE.g, Colors.TECH_BLUE.b, 0.8F));
/* 201 */         ImageManager.getImage(Images.techCorner).draw2(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth() - ImageManager.getImage(Images.techCorner).getWidth(), titleH());
/* 202 */         ImageManager.getImage(Images.techCorner).draw2(oSB, getPosX() + getWidth() - ImageManager.getImage(Images.techCorner).getWidth() + iTranslateX, getPosY() + iTranslateY, ImageManager.getImage(Images.techCorner).getWidth(), titleH(), true, false);
/*     */         
/* 204 */         oSB.setColor(new Color(Colors.TECH_BLUE.r, Colors.TECH_BLUE.g, Colors.TECH_BLUE.b, 0.25F));
/* 205 */         oSB.setColor(new Color(Colors.COLOR_GRADIENT.r, Colors.COLOR_GRADIENT.g, Colors.COLOR_GRADIENT.b, 0.35F));
/* 206 */         Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), titleH());
/*     */         
/* 208 */         oSB.setColor(new Color(Colors.TECH_BLUE2.r, Colors.TECH_BLUE2.g, Colors.TECH_BLUE2.b, 1.0F));
/* 209 */         Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), titleH());
/*     */ 
/*     */         
/* 212 */         oSB.setColor(new Color(Colors.TECH_BLUE3.r, Colors.TECH_BLUE3.g, Colors.TECH_BLUE3.b, 0.8F));
/* 213 */         Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + titleH() + iTranslateY, getWidth(), CFG.PADDING, false, true);
/*     */         
/* 215 */         oSB.setColor(new Color(Colors.TECH_BLUE.r, Colors.TECH_BLUE.g, Colors.TECH_BLUE.b, 1.0F));
/* 216 */         Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + titleH() + iTranslateY, getWidth(), 1);
/*     */         
/* 218 */         Renderer.clipView_End(oSB);
/*     */ 
/*     */         
/* 221 */         Renderer.clipView_Start(oSB, getPosX() + iTranslateX, CFG.GAME_HEIGHT - getPosY() + iTranslateY, (int)(getWidth() * fProgress), -getHeight());
/*     */         
/* 223 */         oSB.setColor(new Color(Colors.TECH_RESEARCHED.r, Colors.TECH_RESEARCHED.g, Colors.TECH_RESEARCHED.b, 0.8F));
/* 224 */         ImageManager.getImage(Images.techCorner).draw2(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth() - ImageManager.getImage(Images.techCorner).getWidth(), titleH());
/* 225 */         ImageManager.getImage(Images.techCorner).draw2(oSB, getPosX() + getWidth() - ImageManager.getImage(Images.techCorner).getWidth() + iTranslateX, getPosY() + iTranslateY, ImageManager.getImage(Images.techCorner).getWidth(), titleH(), true, false);
/*     */         
/* 227 */         oSB.setColor(new Color(Colors.TECH_RESEARCHED.r, Colors.TECH_RESEARCHED.g, Colors.TECH_RESEARCHED.b, 0.25F));
/* 228 */         oSB.setColor(new Color(Colors.COLOR_GRADIENT.r, Colors.COLOR_GRADIENT.g, Colors.COLOR_GRADIENT.b, 0.35F));
/* 229 */         Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), titleH());
/*     */         
/* 231 */         oSB.setColor(new Color(Colors.TECH_RESEARCHED2.r, Colors.TECH_RESEARCHED2.g, Colors.TECH_RESEARCHED2.b, 1.0F));
/* 232 */         Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), titleH());
/*     */ 
/*     */         
/* 235 */         oSB.setColor(new Color(Colors.TECH_RESEARCHED3.r, Colors.TECH_RESEARCHED3.g, Colors.TECH_RESEARCHED3.b, 0.8F));
/* 236 */         Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + titleH() + iTranslateY, getWidth(), CFG.PADDING, false, true);
/*     */         
/* 238 */         oSB.setColor(new Color(Colors.TECH_RESEARCHED.r, Colors.TECH_RESEARCHED.g, Colors.TECH_RESEARCHED.b, 1.0F));
/* 239 */         Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + titleH() + iTranslateY, getWidth(), 1);
/*     */         
/* 241 */         Renderer.clipView_End(oSB);
/*     */       } else {
/*     */         
/* 244 */         oSB.setColor(new Color(Colors.TECH_BLUE.r, Colors.TECH_BLUE.g, Colors.TECH_BLUE.b, 0.8F));
/* 245 */         ImageManager.getImage(Images.techCorner).draw2(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth() - ImageManager.getImage(Images.techCorner).getWidth(), titleH());
/* 246 */         ImageManager.getImage(Images.techCorner).draw2(oSB, getPosX() + getWidth() - ImageManager.getImage(Images.techCorner).getWidth() + iTranslateX, getPosY() + iTranslateY, ImageManager.getImage(Images.techCorner).getWidth(), titleH(), true, false);
/*     */         
/* 248 */         oSB.setColor(new Color(Colors.TECH_BLUE.r, Colors.TECH_BLUE.g, Colors.TECH_BLUE.b, 0.25F));
/* 249 */         oSB.setColor(new Color(Colors.COLOR_GRADIENT.r, Colors.COLOR_GRADIENT.g, Colors.COLOR_GRADIENT.b, 0.35F));
/* 250 */         Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), titleH());
/*     */         
/* 252 */         oSB.setColor(new Color(Colors.TECH_BLUE2.r, Colors.TECH_BLUE2.g, Colors.TECH_BLUE2.b, 1.0F));
/* 253 */         Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), titleH());
/*     */ 
/*     */         
/* 256 */         oSB.setColor(new Color(Colors.TECH_BLUE3.r, Colors.TECH_BLUE3.g, Colors.TECH_BLUE3.b, 0.8F));
/* 257 */         Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + titleH() + iTranslateY, getWidth(), CFG.PADDING, false, true);
/*     */         
/* 259 */         oSB.setColor(new Color(Colors.TECH_BLUE.r, Colors.TECH_BLUE.g, Colors.TECH_BLUE.b, 1.0F));
/* 260 */         Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + titleH() + iTranslateY, getWidth(), 1);
/*     */       } 
/*     */     } else {
/*     */       
/* 264 */       oSB.setColor(new Color(Colors.COLOR_GRADIENT_BG_BLUE.r, Colors.COLOR_GRADIENT_BG_BLUE.g, Colors.COLOR_GRADIENT_BG_BLUE.b, 0.8F));
/* 265 */       ImageManager.getImage(Images.techCorner).draw2(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth() - ImageManager.getImage(Images.techCorner).getWidth(), titleH());
/* 266 */       ImageManager.getImage(Images.techCorner).draw2(oSB, getPosX() + getWidth() - ImageManager.getImage(Images.techCorner).getWidth() + iTranslateX, getPosY() + iTranslateY, ImageManager.getImage(Images.techCorner).getWidth(), titleH(), true, false);
/*     */       
/* 268 */       oSB.setColor(new Color(Colors.COLOR_GRADIENT_BG_BLUE.r, Colors.COLOR_GRADIENT_BG_BLUE.g, Colors.COLOR_GRADIENT_BG_BLUE.b, 0.25F));
/* 269 */       oSB.setColor(new Color(Colors.COLOR_GRADIENT.r, Colors.COLOR_GRADIENT.g, Colors.COLOR_GRADIENT.b, 0.35F));
/* 270 */       Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), titleH());
/*     */       
/* 272 */       oSB.setColor(Colors.COLOR_GRADIENT);
/* 273 */       Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), titleH());
/*     */       
/* 275 */       oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 1.0F));
/* 276 */       Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + titleH() + iTranslateY, getWidth(), CFG.PADDING, false, true);
/*     */       
/* 278 */       oSB.setColor(new Color(Colors.COLOR_GRADIENT_BG_BLUE.r, Colors.COLOR_GRADIENT_BG_BLUE.g, Colors.COLOR_GRADIENT_BG_BLUE.b, 1.0F));
/* 279 */       Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + titleH() + iTranslateY, getWidth(), 1);
/*     */     } 
/*     */     
/* 282 */     oSB.setColor(Color.WHITE);
/*     */   }
/*     */   
/*     */   public int titleH() {
/* 286 */     return CFG.TEXT_HEIGHT + CFG.PADDING * 3;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 295 */     int innerX = CFG.PADDING * 2;
/*     */     
/* 297 */     if (((TechnologyTree.Technology)TechnologyTree.lTechnology.get(this.iTechnologyID)).UnlocksNukes && innerX + ImageManager.getImage(Images.techMask).getHeight() + CFG.PADDING <= getWidth()) {
/* 298 */       oSB.setShader(Renderer.shaderAlpha);
/*     */       
/* 300 */       ImageManager.getImage(Images.techNuke).getTexture().bind(1);
/* 301 */       Gdx.gl.glActiveTexture(33984);
/*     */       
/* 303 */       ImageManager.getImage(Images.techMaskSquare).draw(oSB, 
/* 304 */           getPosX() + innerX - (ImageManager.getImage(Images.techOver).getWidth() - ImageManager.getImage(Images.techMask).getHeight()) / 2 + iTranslateX, 
/* 305 */           getPosY() + titleH() + CFG.PADDING - (ImageManager.getImage(Images.techOver).getHeight() - ImageManager.getImage(Images.techMask).getHeight()) / 2 + iTranslateY);
/*     */       
/* 307 */       oSB.flush();
/* 308 */       oSB.setShader(Renderer.shaderDefault);
/*     */       
/* 310 */       ImageManager.getImage(Images.techOver).draw(oSB, 
/* 311 */           getPosX() + innerX - (ImageManager.getImage(Images.techOver).getWidth() - ImageManager.getImage(Images.techMask).getHeight()) / 2 + iTranslateX, 
/* 312 */           getPosY() + titleH() + CFG.PADDING - (ImageManager.getImage(Images.techOver).getHeight() - ImageManager.getImage(Images.techMask).getHeight()) / 2 + iTranslateY);
/*     */       
/* 314 */       innerX += ImageManager.getImage(Images.techMask).getHeight() + CFG.PADDING;
/*     */     } 
/*     */     
/* 317 */     if (((TechnologyTree.Technology)TechnologyTree.lTechnology.get(this.iTechnologyID)).UnlocksAccessToTheSea && innerX + ImageManager.getImage(Images.techMask).getHeight() + CFG.PADDING <= getWidth()) {
/* 318 */       oSB.setShader(Renderer.shaderAlpha);
/*     */       
/* 320 */       ImageManager.getImage(Images.techSea).getTexture().bind(1);
/* 321 */       Gdx.gl.glActiveTexture(33984);
/*     */       
/* 323 */       ImageManager.getImage(Images.techMaskSquare).draw(oSB, 
/* 324 */           getPosX() + innerX - (ImageManager.getImage(Images.techOver).getWidth() - ImageManager.getImage(Images.techMask).getHeight()) / 2 + iTranslateX, 
/* 325 */           getPosY() + titleH() + CFG.PADDING - (ImageManager.getImage(Images.techOver).getHeight() - ImageManager.getImage(Images.techMask).getHeight()) / 2 + iTranslateY);
/*     */       
/* 327 */       oSB.flush();
/* 328 */       oSB.setShader(Renderer.shaderDefault);
/*     */       
/* 330 */       ImageManager.getImage(Images.techOver).draw(oSB, 
/* 331 */           getPosX() + innerX - (ImageManager.getImage(Images.techOver).getWidth() - ImageManager.getImage(Images.techMask).getHeight()) / 2 + iTranslateX, 
/* 332 */           getPosY() + titleH() + CFG.PADDING - (ImageManager.getImage(Images.techOver).getHeight() - ImageManager.getImage(Images.techMask).getHeight()) / 2 + iTranslateY);
/*     */       
/* 334 */       innerX += ImageManager.getImage(Images.techMask).getHeight() + CFG.PADDING;
/*     */     } 
/*     */     
/* 337 */     if (((List)TechnologyTree.lTechUnlocksBuildings.get(this.iTechnologyID)).size() > 0) {
/* 338 */       for (int i = 0; i < ((List)TechnologyTree.lTechUnlocksBuildings.get(this.iTechnologyID)).size(); i++) {
/* 339 */         oSB.setShader(Renderer.shaderAlpha);
/*     */         
/* 341 */         ((Image)BuildingsManager.buildingImages.get(((BuildingsManager.Buildings)BuildingsManager.buildings.get(((TechnologyTree.Building)((List)TechnologyTree.lTechUnlocksBuildings.get(this.iTechnologyID)).get(i)).building)).ImageID[((TechnologyTree.Building)((List)TechnologyTree.lTechUnlocksBuildings.get(this.iTechnologyID)).get(i)).buildingID])).getTexture().bind(1);
/* 342 */         Gdx.gl.glActiveTexture(33984);
/*     */         
/* 344 */         ImageManager.getImage(Images.techMask).draw(oSB, 
/* 345 */             getPosX() + innerX - (ImageManager.getImage(Images.techMask).getWidth() - ImageManager.getImage(Images.techMask).getHeight()) / 2 + iTranslateX, 
/* 346 */             getPosY() + titleH() + CFG.PADDING + iTranslateY);
/*     */         
/* 348 */         oSB.flush();
/* 349 */         oSB.setShader(Renderer.shaderDefault);
/*     */         
/* 351 */         ImageManager.getImage(Images.techOver).draw(oSB, 
/* 352 */             getPosX() + innerX - (ImageManager.getImage(Images.techOver).getWidth() - ImageManager.getImage(Images.techMask).getHeight()) / 2 + iTranslateX, 
/* 353 */             getPosY() + titleH() + CFG.PADDING - (ImageManager.getImage(Images.techOver).getHeight() - ImageManager.getImage(Images.techMask).getHeight()) / 2 + iTranslateY);
/*     */         
/* 355 */         innerX += ImageManager.getImage(Images.techMask).getHeight() + CFG.PADDING;
/*     */         
/* 357 */         if (innerX + ImageManager.getImage(Images.techMask).getHeight() + CFG.PADDING >= getWidth()) {
/*     */           break;
/*     */         }
/*     */       } 
/*     */     }
/*     */     
/* 363 */     if (((List)TechnologyTree.lTechUnlocksUnits.get(this.iTechnologyID)).size() > 0 && innerX + ImageManager.getImage(Images.techMask).getHeight() + CFG.PADDING <= getWidth()) {
/* 364 */       for (int i = 0; i < ((List)TechnologyTree.lTechUnlocksUnits.get(this.iTechnologyID)).size(); i++) {
/* 365 */         oSB.setShader(Renderer.shaderAlpha);
/*     */         
/* 367 */         ((Image)ArmyManager.armyImages.get(((ArmyManager.Data_Army)((ArrayList)ArmyManager.lArmy.get(((TechnologyTree.Unit)((List)TechnologyTree.lTechUnlocksUnits.get(this.iTechnologyID)).get(i)).unitID)).get(((TechnologyTree.Unit)((List)TechnologyTree.lTechUnlocksUnits.get(this.iTechnologyID)).get(i)).armyID)).ImageID)).getTexture().bind(1);
/* 368 */         Gdx.gl.glActiveTexture(33984);
/*     */         
/* 370 */         ImageManager.getImage(Images.techMask).draw(oSB, 
/* 371 */             getPosX() + innerX - (ImageManager.getImage(Images.techMask).getWidth() - ImageManager.getImage(Images.techMask).getHeight()) / 2 + iTranslateX, 
/* 372 */             getPosY() + titleH() + CFG.PADDING + iTranslateY);
/*     */         
/* 374 */         oSB.flush();
/* 375 */         oSB.setShader(Renderer.shaderDefault);
/*     */         
/* 377 */         ImageManager.getImage(Images.techOver).draw(oSB, 
/* 378 */             getPosX() + innerX - (ImageManager.getImage(Images.techOver).getWidth() - ImageManager.getImage(Images.techMask).getHeight()) / 2 + iTranslateX, 
/* 379 */             getPosY() + titleH() + CFG.PADDING - (ImageManager.getImage(Images.techOver).getHeight() - ImageManager.getImage(Images.techMask).getHeight()) / 2 + iTranslateY);
/*     */         
/* 381 */         innerX += ImageManager.getImage(Images.techMask).getHeight() + CFG.PADDING;
/*     */         
/* 383 */         if (innerX + ImageManager.getImage(Images.techMask).getHeight() + CFG.PADDING >= getWidth()) {
/*     */           break;
/*     */         }
/*     */       } 
/*     */     }
/*     */     
/* 389 */     if (((List)TechnologyTree.lTechUnlocksLaws.get(this.iTechnologyID)).size() > 0 && innerX + ImageManager.getImage(Images.techMask).getHeight() + CFG.PADDING <= getWidth()) {
/* 390 */       for (int i = 0; i < ((List)TechnologyTree.lTechUnlocksLaws.get(this.iTechnologyID)).size(); i++) {
/* 391 */         oSB.setShader(Renderer.shaderAlpha);
/*     */         
/* 393 */         ((Image)LawsManager.lawsImages.get(((LawsManager.Law)LawsManager.laws.get(((TechnologyTree.LawTech)((List)TechnologyTree.lTechUnlocksLaws.get(this.iTechnologyID)).get(i)).law)).ImageID[((TechnologyTree.LawTech)((List)TechnologyTree.lTechUnlocksLaws.get(this.iTechnologyID)).get(i)).lawID])).getTexture().bind(1);
/* 394 */         Gdx.gl.glActiveTexture(33984);
/*     */         
/* 396 */         ImageManager.getImage(Images.techMaskSquare).draw(oSB, 
/* 397 */             getPosX() + innerX - (ImageManager.getImage(Images.techOver).getWidth() - ImageManager.getImage(Images.techMask).getHeight()) / 2 + iTranslateX, 
/* 398 */             getPosY() + titleH() + CFG.PADDING - (ImageManager.getImage(Images.techOver).getHeight() - ImageManager.getImage(Images.techMask).getHeight()) / 2 + iTranslateY);
/*     */         
/* 400 */         oSB.flush();
/* 401 */         oSB.setShader(Renderer.shaderDefault);
/*     */         
/* 403 */         ImageManager.getImage(Images.techOver).draw(oSB, 
/* 404 */             getPosX() + innerX - (ImageManager.getImage(Images.techOver).getWidth() - ImageManager.getImage(Images.techMask).getHeight()) / 2 + iTranslateX, 
/* 405 */             getPosY() + titleH() + CFG.PADDING - (ImageManager.getImage(Images.techOver).getHeight() - ImageManager.getImage(Images.techMask).getHeight()) / 2 + iTranslateY);
/*     */         
/* 407 */         innerX += ImageManager.getImage(Images.techMask).getHeight() + CFG.PADDING;
/*     */         
/* 409 */         if (innerX + ImageManager.getImage(Images.techMask).getHeight() + CFG.PADDING >= getWidth()) {
/*     */           break;
/*     */         }
/*     */       } 
/*     */     }
/*     */     
/* 415 */     if (this.ideologies.size() > 0 && innerX + ImageManager.getImage(Images.techMask).getHeight() + CFG.PADDING <= getWidth()) {
/* 416 */       for (int i = 0; i < this.ideologies.size(); i++) {
/* 417 */         if (innerX + ImageManager.getImage(Images.techMask).getHeight() + CFG.PADDING <= getWidth()) {
/* 418 */           oSB.setShader(Renderer.shaderAlpha);
/*     */           
/* 420 */           ImageManager.getImage(Images.techEmpty).getTexture().bind(1);
/* 421 */           Gdx.gl.glActiveTexture(33984);
/*     */           
/* 423 */           ImageManager.getImage(Images.techMaskSquare).draw(oSB, 
/* 424 */               getPosX() + innerX - (ImageManager.getImage(Images.techOver).getWidth() - ImageManager.getImage(Images.techMask).getHeight()) / 2 + iTranslateX, 
/* 425 */               getPosY() + titleH() + CFG.PADDING - (ImageManager.getImage(Images.techOver).getHeight() - ImageManager.getImage(Images.techMask).getHeight()) / 2 + iTranslateY);
/*     */           
/* 427 */           oSB.flush();
/* 428 */           oSB.setShader(Renderer.shaderDefault);
/*     */           
/* 430 */           ((Image)Game.ideologiesManager.ideologiesImages.get(((Integer)this.ideologies.get(i)).intValue())).draw(oSB, 
/* 431 */               getPosX() + innerX - (ImageManager.getImage(Images.techOver).getWidth() - ImageManager.getImage(Images.techMask).getHeight()) / 2 + ImageManager.getImage(Images.techOver).getWidth() / 2 - ((Image)Game.ideologiesManager.ideologiesImages.get(((Integer)this.ideologies.get(i)).intValue())).getWidth() / 2 + iTranslateX, 
/* 432 */               getPosY() + titleH() + CFG.PADDING - (ImageManager.getImage(Images.techOver).getHeight() - ImageManager.getImage(Images.techMask).getHeight()) / 2 + ImageManager.getImage(Images.techOver).getHeight() / 2 - ((Image)Game.ideologiesManager.ideologiesImages.get(((Integer)this.ideologies.get(i)).intValue())).getHeight() / 2 + iTranslateY);
/*     */           
/* 434 */           ImageManager.getImage(Images.techOver).draw(oSB, 
/* 435 */               getPosX() + innerX - (ImageManager.getImage(Images.techOver).getWidth() - ImageManager.getImage(Images.techMask).getHeight()) / 2 + iTranslateX, 
/* 436 */               getPosY() + titleH() + CFG.PADDING - (ImageManager.getImage(Images.techOver).getHeight() - ImageManager.getImage(Images.techMask).getHeight()) / 2 + iTranslateY);
/*     */           
/* 438 */           innerX += ImageManager.getImage(Images.techMask).getHeight() + CFG.PADDING;
/*     */         } 
/*     */       } 
/*     */     }
/*     */     
/* 443 */     if (((TechnologyTree.Technology)TechnologyTree.lTechnology.get(this.iTechnologyID)).MaximumLevelOfCapitalCity > 0 && innerX + ImageManager.getImage(Images.techMask).getHeight() + CFG.PADDING <= getWidth()) {
/* 444 */       oSB.setShader(Renderer.shaderAlpha);
/*     */       
/* 446 */       ImageManager.getImage(((Integer)Images.buildingCapital.get(Math.min(Game.getCiv(this.iCivID).getCapitalLevel(), GameValues.capital.CAPITAL_IMAGES - 1))).intValue()).getTexture().bind(1);
/* 447 */       Gdx.gl.glActiveTexture(33984);
/*     */       
/* 449 */       ImageManager.getImage(Images.techMaskSquare).draw(oSB, 
/* 450 */           getPosX() + innerX - (ImageManager.getImage(Images.techOver).getWidth() - ImageManager.getImage(Images.techMask).getHeight()) / 2 + iTranslateX, 
/* 451 */           getPosY() + titleH() + CFG.PADDING - (ImageManager.getImage(Images.techOver).getHeight() - ImageManager.getImage(Images.techMask).getHeight()) / 2 + iTranslateY);
/*     */       
/* 453 */       oSB.flush();
/* 454 */       oSB.setShader(Renderer.shaderDefault);
/*     */       
/* 456 */       ImageManager.getImage(Images.techOver).draw(oSB, 
/* 457 */           getPosX() + innerX - (ImageManager.getImage(Images.techOver).getWidth() - ImageManager.getImage(Images.techMask).getHeight()) / 2 + iTranslateX, 
/* 458 */           getPosY() + titleH() + CFG.PADDING - (ImageManager.getImage(Images.techOver).getHeight() - ImageManager.getImage(Images.techMask).getHeight()) / 2 + iTranslateY);
/*     */       
/* 460 */       innerX += ImageManager.getImage(Images.techMask).getHeight() + CFG.PADDING;
/*     */     } 
/*     */     
/* 463 */     if (((TechnologyTree.Technology)TechnologyTree.lTechnology.get(this.iTechnologyID)).MaximumLevelOfTheMilitaryAcademy > 0 && innerX + ImageManager.getImage(Images.techMask).getHeight() + CFG.PADDING <= getWidth()) {
/* 464 */       oSB.setShader(Renderer.shaderAlpha);
/*     */       
/* 466 */       ImageManager.getImage(Images.armyMilitaryAcademy).getTexture().bind(1);
/* 467 */       Gdx.gl.glActiveTexture(33984);
/*     */       
/* 469 */       ImageManager.getImage(Images.techMaskSquare).draw(oSB, 
/* 470 */           getPosX() + innerX - (ImageManager.getImage(Images.techOver).getWidth() - ImageManager.getImage(Images.techMask).getHeight()) / 2 + iTranslateX, 
/* 471 */           getPosY() + titleH() + CFG.PADDING - (ImageManager.getImage(Images.techOver).getHeight() - ImageManager.getImage(Images.techMask).getHeight()) / 2 + iTranslateY);
/*     */       
/* 473 */       oSB.flush();
/* 474 */       oSB.setShader(Renderer.shaderDefault);
/*     */       
/* 476 */       ImageManager.getImage(Images.techOver).draw(oSB, 
/* 477 */           getPosX() + innerX - (ImageManager.getImage(Images.techOver).getWidth() - ImageManager.getImage(Images.techMask).getHeight()) / 2 + iTranslateX, 
/* 478 */           getPosY() + titleH() + CFG.PADDING - (ImageManager.getImage(Images.techOver).getHeight() - ImageManager.getImage(Images.techMask).getHeight()) / 2 + iTranslateY);
/*     */       
/* 480 */       innerX += ImageManager.getImage(Images.techMask).getHeight() + CFG.PADDING;
/*     */     } 
/*     */     
/* 483 */     if (((TechnologyTree.Technology)TechnologyTree.lTechnology.get(this.iTechnologyID)).MaximumLevelOfTheMilitaryAcademyForGenerals > 0 && innerX + ImageManager.getImage(Images.techMask).getHeight() + CFG.PADDING <= getWidth()) {
/* 484 */       oSB.setShader(Renderer.shaderAlpha);
/*     */       
/* 486 */       ImageManager.getImage(Images.armyGeneralAcademy).getTexture().bind(1);
/* 487 */       Gdx.gl.glActiveTexture(33984);
/*     */       
/* 489 */       ImageManager.getImage(Images.techMaskSquare).draw(oSB, 
/* 490 */           getPosX() + innerX - (ImageManager.getImage(Images.techOver).getWidth() - ImageManager.getImage(Images.techMask).getHeight()) / 2 + iTranslateX, 
/* 491 */           getPosY() + titleH() + CFG.PADDING - (ImageManager.getImage(Images.techOver).getHeight() - ImageManager.getImage(Images.techMask).getHeight()) / 2 + iTranslateY);
/*     */       
/* 493 */       oSB.flush();
/* 494 */       oSB.setShader(Renderer.shaderDefault);
/*     */       
/* 496 */       ImageManager.getImage(Images.techOver).draw(oSB, 
/* 497 */           getPosX() + innerX - (ImageManager.getImage(Images.techOver).getWidth() - ImageManager.getImage(Images.techMask).getHeight()) / 2 + iTranslateX, 
/* 498 */           getPosY() + titleH() + CFG.PADDING - (ImageManager.getImage(Images.techOver).getHeight() - ImageManager.getImage(Images.techMask).getHeight()) / 2 + iTranslateY);
/*     */       
/* 500 */       innerX += ImageManager.getImage(Images.techMask).getHeight() + CFG.PADDING;
/*     */     } 
/*     */     
/* 503 */     if (((TechnologyTree.Technology)TechnologyTree.lTechnology.get(this.iTechnologyID)).BattleWidth > 0 && innerX + ImageManager.getImage(Images.techMask).getHeight() + CFG.PADDING <= getWidth()) {
/* 504 */       oSB.setShader(Renderer.shaderAlpha);
/*     */       
/* 506 */       ImageManager.getImage(Images.techBattleWidth).getTexture().bind(1);
/* 507 */       Gdx.gl.glActiveTexture(33984);
/*     */       
/* 509 */       ImageManager.getImage(Images.techMaskSquare).draw(oSB, 
/* 510 */           getPosX() + innerX - (ImageManager.getImage(Images.techOver).getWidth() - ImageManager.getImage(Images.techMask).getHeight()) / 2 + iTranslateX, 
/* 511 */           getPosY() + titleH() + CFG.PADDING - (ImageManager.getImage(Images.techOver).getHeight() - ImageManager.getImage(Images.techMask).getHeight()) / 2 + iTranslateY);
/*     */       
/* 513 */       oSB.flush();
/* 514 */       oSB.setShader(Renderer.shaderDefault);
/*     */       
/* 516 */       ImageManager.getImage(Images.techOver).draw(oSB, 
/* 517 */           getPosX() + innerX - (ImageManager.getImage(Images.techOver).getWidth() - ImageManager.getImage(Images.techMask).getHeight()) / 2 + iTranslateX, 
/* 518 */           getPosY() + titleH() + CFG.PADDING - (ImageManager.getImage(Images.techOver).getHeight() - ImageManager.getImage(Images.techMask).getHeight()) / 2 + iTranslateY);
/*     */       
/* 520 */       innerX += ImageManager.getImage(Images.techMask).getHeight() + CFG.PADDING;
/*     */     } 
/*     */     
/* 523 */     if (((TechnologyTree.Technology)TechnologyTree.lTechnology.get(this.iTechnologyID)).GeneralAttack > 0 && innerX + ImageManager.getImage(Images.techMask).getHeight() + CFG.PADDING <= getWidth()) {
/* 524 */       oSB.setShader(Renderer.shaderAlpha);
/*     */       
/* 526 */       ImageManager.getImage(Images.techGeneral).getTexture().bind(1);
/* 527 */       Gdx.gl.glActiveTexture(33984);
/*     */       
/* 529 */       ImageManager.getImage(Images.techMaskSquare).draw(oSB, 
/* 530 */           getPosX() + innerX - (ImageManager.getImage(Images.techOver).getWidth() - ImageManager.getImage(Images.techMask).getHeight()) / 2 + iTranslateX, 
/* 531 */           getPosY() + titleH() + CFG.PADDING - (ImageManager.getImage(Images.techOver).getHeight() - ImageManager.getImage(Images.techMask).getHeight()) / 2 + iTranslateY);
/*     */       
/* 533 */       oSB.flush();
/* 534 */       oSB.setShader(Renderer.shaderDefault);
/*     */       
/* 536 */       ImageManager.getImage(Images.techOver).draw(oSB, 
/* 537 */           getPosX() + innerX - (ImageManager.getImage(Images.techOver).getWidth() - ImageManager.getImage(Images.techMask).getHeight()) / 2 + iTranslateX, 
/* 538 */           getPosY() + titleH() + CFG.PADDING - (ImageManager.getImage(Images.techOver).getHeight() - ImageManager.getImage(Images.techMask).getHeight()) / 2 + iTranslateY);
/*     */       
/* 540 */       innerX += ImageManager.getImage(Images.techMask).getHeight() + CFG.PADDING;
/*     */     } 
/*     */     
/* 543 */     if (((TechnologyTree.Technology)TechnologyTree.lTechnology.get(this.iTechnologyID)).GeneralDefense > 0 && innerX + ImageManager.getImage(Images.techMask).getHeight() + CFG.PADDING <= getWidth()) {
/* 544 */       oSB.setShader(Renderer.shaderAlpha);
/*     */       
/* 546 */       ImageManager.getImage(Images.techGeneral).getTexture().bind(1);
/* 547 */       Gdx.gl.glActiveTexture(33984);
/*     */       
/* 549 */       ImageManager.getImage(Images.techMaskSquare).draw(oSB, 
/* 550 */           getPosX() + innerX - (ImageManager.getImage(Images.techOver).getWidth() - ImageManager.getImage(Images.techMask).getHeight()) / 2 + iTranslateX, 
/* 551 */           getPosY() + titleH() + CFG.PADDING - (ImageManager.getImage(Images.techOver).getHeight() - ImageManager.getImage(Images.techMask).getHeight()) / 2 + iTranslateY);
/*     */       
/* 553 */       oSB.flush();
/* 554 */       oSB.setShader(Renderer.shaderDefault);
/*     */       
/* 556 */       ImageManager.getImage(Images.techOver).draw(oSB, 
/* 557 */           getPosX() + innerX - (ImageManager.getImage(Images.techOver).getWidth() - ImageManager.getImage(Images.techMask).getHeight()) / 2 + iTranslateX, 
/* 558 */           getPosY() + titleH() + CFG.PADDING - (ImageManager.getImage(Images.techOver).getHeight() - ImageManager.getImage(Images.techMask).getHeight()) / 2 + iTranslateY);
/*     */       
/* 560 */       innerX += ImageManager.getImage(Images.techMask).getHeight() + CFG.PADDING;
/*     */     } 
/*     */     
/* 563 */     if (((TechnologyTree.Technology)TechnologyTree.lTechnology.get(this.iTechnologyID)).MaxMorale > 0 && innerX + ImageManager.getImage(Images.techMask).getHeight() + CFG.PADDING <= getWidth()) {
/* 564 */       oSB.setShader(Renderer.shaderAlpha);
/*     */       
/* 566 */       ImageManager.getImage(Images.techMorale).getTexture().bind(1);
/* 567 */       Gdx.gl.glActiveTexture(33984);
/*     */       
/* 569 */       ImageManager.getImage(Images.techMaskSquare).draw(oSB, 
/* 570 */           getPosX() + innerX - (ImageManager.getImage(Images.techOver).getWidth() - ImageManager.getImage(Images.techMask).getHeight()) / 2 + iTranslateX, 
/* 571 */           getPosY() + titleH() + CFG.PADDING - (ImageManager.getImage(Images.techOver).getHeight() - ImageManager.getImage(Images.techMask).getHeight()) / 2 + iTranslateY);
/*     */       
/* 573 */       oSB.flush();
/* 574 */       oSB.setShader(Renderer.shaderDefault);
/*     */       
/* 576 */       ImageManager.getImage(Images.techOver).draw(oSB, 
/* 577 */           getPosX() + innerX - (ImageManager.getImage(Images.techOver).getWidth() - ImageManager.getImage(Images.techMask).getHeight()) / 2 + iTranslateX, 
/* 578 */           getPosY() + titleH() + CFG.PADDING - (ImageManager.getImage(Images.techOver).getHeight() - ImageManager.getImage(Images.techMask).getHeight()) / 2 + iTranslateY);
/*     */       
/* 580 */       innerX += ImageManager.getImage(Images.techMask).getHeight() + CFG.PADDING;
/*     */     } 
/*     */     
/* 583 */     if (((TechnologyTree.Technology)TechnologyTree.lTechnology.get(this.iTechnologyID)).Discipline > 0 && innerX + ImageManager.getImage(Images.techMask).getHeight() + CFG.PADDING <= getWidth()) {
/* 584 */       oSB.setShader(Renderer.shaderAlpha);
/*     */       
/* 586 */       ImageManager.getImage(Images.techDiscipline).getTexture().bind(1);
/* 587 */       Gdx.gl.glActiveTexture(33984);
/*     */       
/* 589 */       ImageManager.getImage(Images.techMaskSquare).draw(oSB, 
/* 590 */           getPosX() + innerX - (ImageManager.getImage(Images.techOver).getWidth() - ImageManager.getImage(Images.techMask).getHeight()) / 2 + iTranslateX, 
/* 591 */           getPosY() + titleH() + CFG.PADDING - (ImageManager.getImage(Images.techOver).getHeight() - ImageManager.getImage(Images.techMask).getHeight()) / 2 + iTranslateY);
/*     */       
/* 593 */       oSB.flush();
/* 594 */       oSB.setShader(Renderer.shaderDefault);
/*     */       
/* 596 */       ImageManager.getImage(Images.techOver).draw(oSB, 
/* 597 */           getPosX() + innerX - (ImageManager.getImage(Images.techOver).getWidth() - ImageManager.getImage(Images.techMask).getHeight()) / 2 + iTranslateX, 
/* 598 */           getPosY() + titleH() + CFG.PADDING - (ImageManager.getImage(Images.techOver).getHeight() - ImageManager.getImage(Images.techMask).getHeight()) / 2 + iTranslateY);
/*     */       
/* 600 */       innerX += ImageManager.getImage(Images.techMask).getHeight() + CFG.PADDING;
/*     */     } 
/*     */     
/* 603 */     if (((TechnologyTree.Technology)TechnologyTree.lTechnology.get(this.iTechnologyID)).UnitsAttack > 0 && innerX + ImageManager.getImage(Images.techMask).getHeight() + CFG.PADDING <= getWidth()) {
/* 604 */       oSB.setShader(Renderer.shaderAlpha);
/*     */       
/* 606 */       ImageManager.getImage(Images.techAttack).getTexture().bind(1);
/* 607 */       Gdx.gl.glActiveTexture(33984);
/*     */       
/* 609 */       ImageManager.getImage(Images.techMaskSquare).draw(oSB, 
/* 610 */           getPosX() + innerX - (ImageManager.getImage(Images.techOver).getWidth() - ImageManager.getImage(Images.techMask).getHeight()) / 2 + iTranslateX, 
/* 611 */           getPosY() + titleH() + CFG.PADDING - (ImageManager.getImage(Images.techOver).getHeight() - ImageManager.getImage(Images.techMask).getHeight()) / 2 + iTranslateY);
/*     */       
/* 613 */       oSB.flush();
/* 614 */       oSB.setShader(Renderer.shaderDefault);
/*     */       
/* 616 */       ImageManager.getImage(Images.techOver).draw(oSB, 
/* 617 */           getPosX() + innerX - (ImageManager.getImage(Images.techOver).getWidth() - ImageManager.getImage(Images.techMask).getHeight()) / 2 + iTranslateX, 
/* 618 */           getPosY() + titleH() + CFG.PADDING - (ImageManager.getImage(Images.techOver).getHeight() - ImageManager.getImage(Images.techMask).getHeight()) / 2 + iTranslateY);
/*     */       
/* 620 */       innerX += ImageManager.getImage(Images.techMask).getHeight() + CFG.PADDING;
/*     */     } 
/*     */     
/* 623 */     if (((TechnologyTree.Technology)TechnologyTree.lTechnology.get(this.iTechnologyID)).UnitsDefense > 0 && innerX + ImageManager.getImage(Images.techMask).getHeight() + CFG.PADDING <= getWidth()) {
/* 624 */       oSB.setShader(Renderer.shaderAlpha);
/*     */       
/* 626 */       ImageManager.getImage(Images.techDefense).getTexture().bind(1);
/* 627 */       Gdx.gl.glActiveTexture(33984);
/*     */       
/* 629 */       ImageManager.getImage(Images.techMaskSquare).draw(oSB, 
/* 630 */           getPosX() + innerX - (ImageManager.getImage(Images.techOver).getWidth() - ImageManager.getImage(Images.techMask).getHeight()) / 2 + iTranslateX, 
/* 631 */           getPosY() + titleH() + CFG.PADDING - (ImageManager.getImage(Images.techOver).getHeight() - ImageManager.getImage(Images.techMask).getHeight()) / 2 + iTranslateY);
/*     */       
/* 633 */       oSB.flush();
/* 634 */       oSB.setShader(Renderer.shaderDefault);
/*     */       
/* 636 */       ImageManager.getImage(Images.techOver).draw(oSB, 
/* 637 */           getPosX() + innerX - (ImageManager.getImage(Images.techOver).getWidth() - ImageManager.getImage(Images.techMask).getHeight()) / 2 + iTranslateX, 
/* 638 */           getPosY() + titleH() + CFG.PADDING - (ImageManager.getImage(Images.techOver).getHeight() - ImageManager.getImage(Images.techMask).getHeight()) / 2 + iTranslateY);
/*     */       
/* 640 */       innerX += ImageManager.getImage(Images.techMask).getHeight() + CFG.PADDING;
/*     */     } 
/*     */     
/* 643 */     if (((TechnologyTree.Technology)TechnologyTree.lTechnology.get(this.iTechnologyID)).Legacy > 0 && innerX + ImageManager.getImage(Images.techMask).getHeight() + CFG.PADDING <= getWidth()) {
/* 644 */       oSB.setShader(Renderer.shaderAlpha);
/*     */       
/* 646 */       ImageManager.getImage(Images.techLegacy).getTexture().bind(1);
/* 647 */       Gdx.gl.glActiveTexture(33984);
/*     */       
/* 649 */       ImageManager.getImage(Images.techMaskSquare).draw(oSB, 
/* 650 */           getPosX() + innerX - (ImageManager.getImage(Images.techOver).getWidth() - ImageManager.getImage(Images.techMask).getHeight()) / 2 + iTranslateX, 
/* 651 */           getPosY() + titleH() + CFG.PADDING - (ImageManager.getImage(Images.techOver).getHeight() - ImageManager.getImage(Images.techMask).getHeight()) / 2 + iTranslateY);
/*     */       
/* 653 */       oSB.flush();
/* 654 */       oSB.setShader(Renderer.shaderDefault);
/*     */       
/* 656 */       ImageManager.getImage(Images.techOver).draw(oSB, 
/* 657 */           getPosX() + innerX - (ImageManager.getImage(Images.techOver).getWidth() - ImageManager.getImage(Images.techMask).getHeight()) / 2 + iTranslateX, 
/* 658 */           getPosY() + titleH() + CFG.PADDING - (ImageManager.getImage(Images.techOver).getHeight() - ImageManager.getImage(Images.techMask).getHeight()) / 2 + iTranslateY);
/*     */       
/* 660 */       innerX += ImageManager.getImage(Images.techMask).getHeight() + CFG.PADDING;
/*     */     } 
/*     */     
/* 663 */     if (this.advantages.size() > 0 && innerX + ImageManager.getImage(Images.techMask).getHeight() + CFG.PADDING <= getWidth()) {
/* 664 */       for (int i = 0; i < this.advantages.size(); i++) {
/* 665 */         if (innerX + ImageManager.getImage(Images.techMask).getHeight() + CFG.PADDING <= getWidth()) {
/* 666 */           oSB.setShader(Renderer.shaderAlpha);
/*     */           
/* 668 */           ((Image)AdvantagesManager.advantagesImages.get(((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(((Integer)this.advantages.get(i)).intValue())).ImageID[0])).getTexture().bind(1);
/* 669 */           Gdx.gl.glActiveTexture(33984);
/*     */           
/* 671 */           ImageManager.getImage(Images.techMaskSquare).draw(oSB, 
/* 672 */               getPosX() + innerX - (ImageManager.getImage(Images.techOver).getWidth() - ImageManager.getImage(Images.techMask).getHeight()) / 2 + iTranslateX, 
/* 673 */               getPosY() + titleH() + CFG.PADDING - (ImageManager.getImage(Images.techOver).getHeight() - ImageManager.getImage(Images.techMask).getHeight()) / 2 + iTranslateY);
/*     */           
/* 675 */           oSB.flush();
/* 676 */           oSB.setShader(Renderer.shaderDefault);
/*     */           
/* 678 */           ImageManager.getImage(Images.techOver).draw(oSB, 
/* 679 */               getPosX() + innerX - (ImageManager.getImage(Images.techOver).getWidth() - ImageManager.getImage(Images.techMask).getHeight()) / 2 + iTranslateX, 
/* 680 */               getPosY() + titleH() + CFG.PADDING - (ImageManager.getImage(Images.techOver).getHeight() - ImageManager.getImage(Images.techMask).getHeight()) / 2 + iTranslateY);
/*     */           
/* 682 */           innerX += ImageManager.getImage(Images.techMask).getHeight() + CFG.PADDING;
/*     */         } 
/*     */       } 
/*     */     }
/*     */     
/* 687 */     Renderer.drawTextWithShadow(oSB, this.fontID, getText(), getPosX() + CFG.PADDING * 2 + iTranslateX, getPosY() + CFG.PADDING + CFG.PADDING / 2 + iTranslateY, Colors.getColorTopStats2(isActive, getIsHovered()));
/*     */     
/* 689 */     if (this.inTechTree && this.btnIMG != Images.techResearched) {
/* 690 */       ImageManager.getImage(Game_Calendar.IMG_TECHNOLOGY).draw(oSB, getPosX() + getWidth() - techIconWidth - CFG.PADDING * 2 + iTranslateX, getPosY() + CFG.PADDING + CFG.PADDING / 2 + iTranslateY, techIconWidth, techIconHeight);
/*     */       
/* 692 */       Renderer.drawTextWithShadow(oSB, CFG.FONT_REGULAR_SMALL, this.sCost, getPosX() + getWidth() - CFG.PADDING * 3 - this.iCostWidth - techIconWidth + iTranslateX, getPosY() + CFG.PADDING + CFG.PADDING / 2 + iTranslateY, Colors.HOVER_RIGHT2);
/*     */     } 
/*     */     
/* 695 */     if (this.sQueue != null) {
/* 696 */       oSB.setColor(new Color(Colors.COLOR_GRADIENT_BG_BLUE.r, Colors.COLOR_GRADIENT_BG_BLUE.g, Colors.COLOR_GRADIENT_BG_BLUE.b, 0.5F));
/* 697 */       Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + getWidth() - this.iQueueWidth * 3 / 4 - CFG.PADDING * 2 + iTranslateX, getPosY() + getHeight() - this.iQueueHeight * 3 / 4 - CFG.PADDING + iTranslateY, this.iQueueWidth + CFG.PADDING * 4, this.iQueueHeight + CFG.PADDING * 2, 1.0F);
/*     */       
/* 699 */       oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 0.65F));
/* 700 */       Images.gradientFull.draw(oSB, getPosX() + getWidth() - this.iQueueWidth * 3 / 4 - CFG.PADDING * 2 + iTranslateX, getPosY() + getHeight() - this.iQueueHeight * 3 / 4 - CFG.PADDING + iTranslateY, this.iQueueWidth + CFG.PADDING * 4, this.iQueueHeight + CFG.PADDING * 2);
/* 701 */       Images.gradientXY.draw(oSB, getPosX() + getWidth() - this.iQueueWidth * 3 / 4 - CFG.PADDING * 2 + iTranslateX, getPosY() + getHeight() - this.iQueueHeight * 3 / 4 - CFG.PADDING + iTranslateY, this.iQueueWidth + CFG.PADDING * 4, this.iQueueHeight + CFG.PADDING * 2);
/*     */       
/* 703 */       oSB.setColor(Color.WHITE);
/*     */       
/* 705 */       Renderer.drawTextWithShadow(oSB, this.fontID, this.sQueue, getPosX() + getWidth() - this.iQueueWidth * 3 / 4 + iTranslateX, getPosY() + getHeight() - this.iQueueHeight * 3 / 4 + iTranslateY, Colors.getColorTopStats2(isActive, getIsHovered()));
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void buildElementHover() {
/* 711 */     List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 712 */     List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */     
/* 714 */     nData.add(new MenuElement_HoverElement_Type_Title(Game_Calendar.IMG_TECHNOLOGY, "", ((TechnologyTree.Technology)TechnologyTree.lTechnology.get(this.iTechnologyID)).Name, Colors.HOVER_GOLD, Game.lang.get("Unlocks"), "", Colors.HOVER_RIGHT));
/* 715 */     nElements.add(new MenuElement_HoverElement(nData));
/* 716 */     nData.clear();
/*     */     
/* 718 */     boolean addRequiredTech = false;
/*     */     
/* 720 */     if (((TechnologyTree.Technology)TechnologyTree.lTechnology.get(this.iTechnologyID)).RequiredTech >= 0 && !Game.getCiv(this.iCivID).getTechResearched(((TechnologyTree.Technology)TechnologyTree.lTechnology.get(this.iTechnologyID)).RequiredTech)) {
/* 721 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("RequiredTechnology") + ": ", CFG.FONT_REGULAR_SMALL));
/* 722 */       nData.add(new MenuElement_HoverElement_Type_Text(((TechnologyTree.Technology)TechnologyTree.lTechnology.get(((TechnologyTree.Technology)TechnologyTree.lTechnology.get(this.iTechnologyID)).RequiredTech)).Name, CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 723 */       nData.add(new MenuElement_HoverElement_Type_Image(Game_Calendar.IMG_TECHNOLOGY, CFG.PADDING, 0));
/* 724 */       nElements.add(new MenuElement_HoverElement(nData));
/* 725 */       nData.clear();
/*     */       
/* 727 */       addRequiredTech = true;
/*     */     } 
/*     */     
/* 730 */     if (((TechnologyTree.Technology)TechnologyTree.lTechnology.get(this.iTechnologyID)).RequiredTech2 >= 0 && !Game.getCiv(this.iCivID).getTechResearched(((TechnologyTree.Technology)TechnologyTree.lTechnology.get(this.iTechnologyID)).RequiredTech2)) {
/* 731 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("RequiredTechnology") + ": ", CFG.FONT_REGULAR_SMALL));
/* 732 */       nData.add(new MenuElement_HoverElement_Type_Text(((TechnologyTree.Technology)TechnologyTree.lTechnology.get(((TechnologyTree.Technology)TechnologyTree.lTechnology.get(this.iTechnologyID)).RequiredTech2)).Name, CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 733 */       nData.add(new MenuElement_HoverElement_Type_Image(Game_Calendar.IMG_TECHNOLOGY, CFG.PADDING, 0));
/* 734 */       nElements.add(new MenuElement_HoverElement(nData));
/* 735 */       nData.clear();
/*     */       
/* 737 */       addRequiredTech = true;
/*     */     } 
/*     */     
/* 740 */     if (addRequiredTech) {
/* 741 */       nData.add(new MenuElement_HoverElement_Type_Line());
/* 742 */       nElements.add(new MenuElement_HoverElement(nData));
/* 743 */       nData.clear();
/*     */     } 
/*     */     
/* 746 */     if (((TechnologyTree.Technology)TechnologyTree.lTechnology.get(this.iTechnologyID)).UnlocksNukes) {
/* 747 */       nData.add(new MenuElement_HoverElement_Type_Button(Game.lang.get("NuclearWeapons"), Images.nuke, CFG.FONT_REGULAR_SMALL));
/* 748 */       nElements.add(new MenuElement_HoverElement(nData));
/* 749 */       nData.clear();
/*     */     } 
/*     */     
/* 752 */     if (((TechnologyTree.Technology)TechnologyTree.lTechnology.get(this.iTechnologyID)).UnlocksAccessToTheSea) {
/* 753 */       nData.add(new MenuElement_HoverElement_Type_Button(Game.lang.get("AllowsYourArmyGoToTheSea"), Images.ship, CFG.FONT_REGULAR_SMALL));
/* 754 */       nElements.add(new MenuElement_HoverElement(nData));
/* 755 */       nData.clear();
/*     */     } 
/*     */     
/* 758 */     if (((TechnologyTree.Technology)TechnologyTree.lTechnology.get(this.iTechnologyID)).UnlocksColonization) {
/* 759 */       nData.add(new MenuElement_HoverElement_Type_Button(Game.lang.get("Colonization"), Images.population, CFG.FONT_REGULAR_SMALL));
/* 760 */       nElements.add(new MenuElement_HoverElement(nData));
/* 761 */       nData.clear();
/*     */     } 
/*     */     int i;
/* 764 */     for (i = 0; i < LawsManager.iLawsSize; i++) {
/* 765 */       for (int j = 0; j < ((LawsManager.Law)LawsManager.laws.get(i)).RequiredTechID.length; j++) {
/* 766 */         if (((LawsManager.Law)LawsManager.laws.get(i)).RequiredTechID[j] == this.iTechnologyID) {
/* 767 */           nData.add(new MenuElement_HoverElement_Type_Button(Game.lang.get(((LawsManager.Law)LawsManager.laws.get(i)).Law[j]), Images.law, CFG.FONT_REGULAR_SMALL));
/* 768 */           nElements.add(new MenuElement_HoverElement(nData));
/* 769 */           nData.clear();
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/* 774 */     if (((List)TechnologyTree.lTechUnlocksBuildings.get(this.iTechnologyID)).size() > 0) {
/* 775 */       for (i = 0; i < ((List)TechnologyTree.lTechUnlocksBuildings.get(this.iTechnologyID)).size(); i++) {
/* 776 */         nData.add(new MenuElement_HoverElement_Type_Button(((BuildingsManager.Buildings)BuildingsManager.buildings.get(((TechnologyTree.Building)((List)TechnologyTree.lTechUnlocksBuildings.get(this.iTechnologyID)).get(i)).building)).Name[((TechnologyTree.Building)((List)TechnologyTree.lTechUnlocksBuildings.get(this.iTechnologyID)).get(i)).buildingID], Images.build, CFG.FONT_REGULAR_SMALL));
/* 777 */         nElements.add(new MenuElement_HoverElement(nData));
/* 778 */         nData.clear();
/*     */       } 
/*     */     }
/*     */     
/* 782 */     for (i = 0; i < ArmyManager.iUnitsTypesSize; i++) {
/* 783 */       for (int j = 0; j < ((Integer)ArmyManager.lArmySize.get(i)).intValue(); j++) {
/* 784 */         if (((ArmyManager.Data_Army)((ArrayList)ArmyManager.lArmy.get(i)).get(j)).RequiredTechID == this.iTechnologyID) {
/* 785 */           nData.add(new MenuElement_HoverElement_Type_Button_Unit(((ArmyManager.Data_Army)((ArrayList)ArmyManager.lArmy.get(i)).get(j)).Name, Game_Calendar.IMG_MANPOWER, CFG.FONT_REGULAR_SMALL, "" + ((ArmyManager.Data_Army)((ArrayList<ArmyManager.Data_Army>)ArmyManager.lArmy.get(i)).get(j)).getAttack(this.iCivID), "" + ((ArmyManager.Data_Army)((ArrayList<ArmyManager.Data_Army>)ArmyManager.lArmy.get(i)).get(j)).getDefense(this.iCivID)));
/* 786 */           nElements.add(new MenuElement_HoverElement(nData));
/* 787 */           nData.clear();
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/* 792 */     if (((TechnologyTree.Technology)TechnologyTree.lTechnology.get(this.iTechnologyID)).BattleWidth != 0) {
/* 793 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("BattleWidth") + ": ", ((((TechnologyTree.Technology)TechnologyTree.lTechnology.get(this.iTechnologyID)).BattleWidth > 0) ? "+" : "") + ((TechnologyTree.Technology)TechnologyTree.lTechnology.get(this.iTechnologyID)).BattleWidth, Images.battleWidth, CFG.FONT_REGULAR_SMALL, Colors.HOVER_GOLD));
/* 794 */       nElements.add(new MenuElement_HoverElement(nData));
/* 795 */       nData.clear();
/*     */     } 
/*     */     
/* 798 */     if (((TechnologyTree.Technology)TechnologyTree.lTechnology.get(this.iTechnologyID)).UnitsAttack != 0) {
/* 799 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("UnitsAttack") + ": ", ((((TechnologyTree.Technology)TechnologyTree.lTechnology.get(this.iTechnologyID)).UnitsAttack > 0) ? "+" : "") + ((TechnologyTree.Technology)TechnologyTree.lTechnology.get(this.iTechnologyID)).UnitsAttack, Images.attack, CFG.FONT_REGULAR_SMALL, Colors.HOVER_GOLD));
/* 800 */       nElements.add(new MenuElement_HoverElement(nData));
/* 801 */       nData.clear();
/*     */     } 
/* 803 */     if (((TechnologyTree.Technology)TechnologyTree.lTechnology.get(this.iTechnologyID)).UnitsDefense != 0) {
/* 804 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("UnitsDefense") + ": ", ((((TechnologyTree.Technology)TechnologyTree.lTechnology.get(this.iTechnologyID)).UnitsDefense > 0) ? "+" : "") + ((TechnologyTree.Technology)TechnologyTree.lTechnology.get(this.iTechnologyID)).UnitsDefense, Images.defense, CFG.FONT_REGULAR_SMALL, Colors.HOVER_GOLD));
/* 805 */       nElements.add(new MenuElement_HoverElement(nData));
/* 806 */       nData.clear();
/*     */     } 
/*     */     
/* 809 */     if (((TechnologyTree.Technology)TechnologyTree.lTechnology.get(this.iTechnologyID)).GeneralAttack != 0) {
/* 810 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("GeneralsAttack") + ": ", ((((TechnologyTree.Technology)TechnologyTree.lTechnology.get(this.iTechnologyID)).GeneralAttack > 0) ? "+" : "") + ((TechnologyTree.Technology)TechnologyTree.lTechnology.get(this.iTechnologyID)).GeneralAttack, Images.attack, CFG.FONT_REGULAR_SMALL, Colors.HOVER_GOLD));
/* 811 */       nElements.add(new MenuElement_HoverElement(nData));
/* 812 */       nData.clear();
/*     */     } 
/* 814 */     if (((TechnologyTree.Technology)TechnologyTree.lTechnology.get(this.iTechnologyID)).GeneralDefense != 0) {
/* 815 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("GeneralsDefense") + ": ", ((((TechnologyTree.Technology)TechnologyTree.lTechnology.get(this.iTechnologyID)).GeneralDefense > 0) ? "+" : "") + ((TechnologyTree.Technology)TechnologyTree.lTechnology.get(this.iTechnologyID)).GeneralDefense, Images.defense, CFG.FONT_REGULAR_SMALL, Colors.HOVER_GOLD));
/* 816 */       nElements.add(new MenuElement_HoverElement(nData));
/* 817 */       nData.clear();
/*     */     } 
/*     */     
/* 820 */     if (((TechnologyTree.Technology)TechnologyTree.lTechnology.get(this.iTechnologyID)).MaxMorale != 0) {
/* 821 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("MaxMorale") + ": ", ((((TechnologyTree.Technology)TechnologyTree.lTechnology.get(this.iTechnologyID)).MaxMorale > 0) ? "+" : "") + ((TechnologyTree.Technology)TechnologyTree.lTechnology.get(this.iTechnologyID)).MaxMorale, Images.morale, CFG.FONT_REGULAR_SMALL, Colors.HOVER_GOLD));
/* 822 */       nElements.add(new MenuElement_HoverElement(nData));
/* 823 */       nData.clear();
/*     */     } 
/*     */     
/* 826 */     if (((TechnologyTree.Technology)TechnologyTree.lTechnology.get(this.iTechnologyID)).Discipline != 0) {
/* 827 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Discipline") + ": ", ((((TechnologyTree.Technology)TechnologyTree.lTechnology.get(this.iTechnologyID)).Discipline > 0) ? "+" : "") + ((TechnologyTree.Technology)TechnologyTree.lTechnology.get(this.iTechnologyID)).Discipline, Images.discipline, CFG.FONT_REGULAR_SMALL, Colors.HOVER_GOLD));
/* 828 */       nElements.add(new MenuElement_HoverElement(nData));
/* 829 */       nData.clear();
/*     */     } 
/*     */     
/* 832 */     if (((TechnologyTree.Technology)TechnologyTree.lTechnology.get(this.iTechnologyID)).MaximumLevelOfCapitalCity != 0) {
/* 833 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("MaximumLevelOfCapitalCity") + ": ", ((((TechnologyTree.Technology)TechnologyTree.lTechnology.get(this.iTechnologyID)).MaximumLevelOfCapitalCity > 0) ? "+" : "") + ((TechnologyTree.Technology)TechnologyTree.lTechnology.get(this.iTechnologyID)).MaximumLevelOfCapitalCity, Images.capital, CFG.FONT_REGULAR_SMALL, Colors.HOVER_GOLD));
/* 834 */       nElements.add(new MenuElement_HoverElement(nData));
/* 835 */       nData.clear();
/*     */     } 
/*     */     
/* 838 */     if (((TechnologyTree.Technology)TechnologyTree.lTechnology.get(this.iTechnologyID)).MaximumLevelOfTheMilitaryAcademy != 0) {
/* 839 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("MaximumLevelOfTheMilitaryAcademy") + ": ", ((((TechnologyTree.Technology)TechnologyTree.lTechnology.get(this.iTechnologyID)).MaximumLevelOfTheMilitaryAcademy > 0) ? "+" : "") + ((TechnologyTree.Technology)TechnologyTree.lTechnology.get(this.iTechnologyID)).MaximumLevelOfTheMilitaryAcademy, Game_Calendar.IMG_MANPOWER, CFG.FONT_REGULAR_SMALL, Colors.HOVER_GOLD));
/* 840 */       nElements.add(new MenuElement_HoverElement(nData));
/* 841 */       nData.clear();
/*     */     } 
/*     */     
/* 844 */     if (((TechnologyTree.Technology)TechnologyTree.lTechnology.get(this.iTechnologyID)).MaximumLevelOfTheMilitaryAcademyForGenerals != 0) {
/* 845 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("MaximumLevelOfTheMilitaryAcademyForGenerals") + ": ", ((((TechnologyTree.Technology)TechnologyTree.lTechnology.get(this.iTechnologyID)).MaximumLevelOfTheMilitaryAcademyForGenerals > 0) ? "+" : "") + ((TechnologyTree.Technology)TechnologyTree.lTechnology.get(this.iTechnologyID)).MaximumLevelOfTheMilitaryAcademyForGenerals, Images.general, CFG.FONT_REGULAR_SMALL, Colors.HOVER_GOLD));
/* 846 */       nElements.add(new MenuElement_HoverElement(nData));
/* 847 */       nData.clear();
/*     */     } 
/*     */     
/* 850 */     if (((TechnologyTree.Technology)TechnologyTree.lTechnology.get(this.iTechnologyID)).Legacy != 0) {
/* 851 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("LegacyPoints") + ": ", ((((TechnologyTree.Technology)TechnologyTree.lTechnology.get(this.iTechnologyID)).Legacy > 0) ? "+" : "") + ((TechnologyTree.Technology)TechnologyTree.lTechnology.get(this.iTechnologyID)).Legacy, Images.legacy, CFG.FONT_REGULAR_SMALL, Colors.HOVER_GOLD));
/* 852 */       nElements.add(new MenuElement_HoverElement(nData));
/* 853 */       nData.clear();
/*     */     } 
/*     */     
/* 856 */     if (((TechnologyTree.Technology)TechnologyTree.lTechnology.get(this.iTechnologyID)).Gold != 0) {
/* 857 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Gold") + ": ", ((((TechnologyTree.Technology)TechnologyTree.lTechnology.get(this.iTechnologyID)).Gold > 0) ? "+" : "") + ((TechnologyTree.Technology)TechnologyTree.lTechnology.get(this.iTechnologyID)).Gold, Images.gold, CFG.FONT_REGULAR_SMALL, Colors.HOVER_GOLD));
/* 858 */       nElements.add(new MenuElement_HoverElement(nData));
/* 859 */       nData.clear();
/*     */     } 
/*     */     
/* 862 */     for (i = 0; i < Game.ideologiesManager.getIdeologiesSize(); i++) {
/* 863 */       if ((Game.ideologiesManager.getIdeology(i)).REQUIRED_TECHNOLOGY == this.iTechnologyID) {
/* 864 */         nData.add(new MenuElement_HoverElement_Type_Button_TextBonusIdeology(Game.lang.get("Government") + ": ", (Game.ideologiesManager.getIdeology(i)).Name, i, CFG.FONT_REGULAR_SMALL, Colors.HOVER_GOLD));
/* 865 */         nElements.add(new MenuElement_HoverElement(nData));
/* 866 */         nData.clear();
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 871 */     for (i = 0; i < this.advantages.size(); i++) {
/* 872 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(AdvantagesManager.getAdvantageName(((Integer)this.advantages.get(i)).intValue()), "", Images.advantages, CFG.FONT_REGULAR_SMALL, Colors.HOVER_GOLD));
/* 873 */       nElements.add(new MenuElement_HoverElement(nData));
/* 874 */       nData.clear();
/*     */     } 
/*     */     
/* 877 */     if (CFG.debugMode) {
/* 878 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus("ID: ", "" + this.iTechnologyID, Game_Calendar.IMG_TECHNOLOGY, CFG.FONT_REGULAR_SMALL, Colors.HOVER_GOLD));
/* 879 */       nElements.add(new MenuElement_HoverElement(nData));
/* 880 */       nData.clear();
/*     */     } 
/*     */     
/* 883 */     if (this.iCivID == Game.player.iCivID && !Game.getCiv(this.iCivID).getTechResearched(this.iTechnologyID)) {
/* 884 */       nData.add(new MenuElement_HoverElement_Type_Line());
/* 885 */       nElements.add(new MenuElement_HoverElement(nData));
/* 886 */       nData.clear();
/*     */       
/* 888 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("ClickToStartResearching"), CFG.FONT_BOLD_SMALL, Colors.HOVER_POSITIVE));
/* 889 */       nElements.add(new MenuElement_HoverElement(nData));
/* 890 */       nData.clear();
/*     */     } 
/*     */     
/* 893 */     this.menuElementHover = new MenuElement_Hover(nElements);
/*     */   }
/*     */   
/*     */   private final float getImageScale(int iImageID) {
/* 897 */     return CFG.TEXT_HEIGHT / ImageManager.getImage(iImageID).getHeight();
/*     */   }
/*     */ 
/*     */   
/*     */   public void actionElement() {
/* 902 */     if (this.btnIMG == Images.techAvailable) {
/* 903 */       Game.player.playerData.techQueue.lTechQueue.clear();
/* 904 */       Game.getCiv(Game.player.iCivID).setActiveTechResearch(this.iTechnologyID);
/*     */       
/* 906 */       if (Game.menuManager.getVisibleInGame_TechnologyTree()) {
/* 907 */         Game.menuManager.rebuildInGame_TechnologyTree(true, false);
/* 908 */         InGame_TechnologyTree.lTime = 0L;
/*     */       } 
/*     */       
/* 911 */       if (Game.menuManager.getVisibleInGame_TechnologyChoose() && InGame_TechnologyChoose.IN_TECHNOLOGY_CHOOSE) {
/* 912 */         Game.menuManager.rebuildInGame_TechnologyChoose(true, false);
/* 913 */         InGame_TechnologyChoose.lTime = 0L;
/*     */       } 
/*     */       
/* 916 */       Game.player.currSituation.updateCurrentSituation();
/*     */     }
/* 918 */     else if (this.btnIMG == Images.techBlue) {
/* 919 */       Game.player.playerData.techQueue.lTechQueue.clear();
/*     */       
/* 921 */       if (Game.menuManager.getVisibleInGame_TechnologyTree()) {
/* 922 */         Game.menuManager.rebuildInGame_TechnologyTree(true, false);
/* 923 */         InGame_TechnologyTree.lTime = 0L;
/*     */       } 
/*     */       
/* 926 */       if (Game.menuManager.getVisibleInGame_TechnologyChoose() && InGame_TechnologyChoose.IN_TECHNOLOGY_CHOOSE) {
/* 927 */         Game.menuManager.rebuildInGame_TechnologyChoose(true, false);
/* 928 */         InGame_TechnologyChoose.lTime = 0L;
/*     */       }
/*     */     
/* 931 */     } else if (this.btnIMG == Images.techGray) {
/* 932 */       Game.player.playerData.techQueue.buildTechQueue(this.iTechnologyID);
/* 933 */       int nextTech = Game.player.playerData.techQueue.getTechQueue();
/*     */       
/* 935 */       if (nextTech >= 0) {
/* 936 */         Game.getCiv(Game.player.iCivID).setActiveTechResearch(nextTech);
/*     */       }
/*     */       
/* 939 */       if (Game.menuManager.getVisibleInGame_TechnologyTree()) {
/* 940 */         Game.menuManager.rebuildInGame_TechnologyTree(true, false);
/* 941 */         InGame_TechnologyTree.lTime = 0L;
/*     */       } 
/*     */       
/* 944 */       if (Game.menuManager.getVisibleInGame_TechnologyChoose() && InGame_TechnologyChoose.IN_TECHNOLOGY_CHOOSE) {
/* 945 */         Game.menuManager.rebuildInGame_TechnologyChoose(true, false);
/* 946 */         InGame_TechnologyChoose.lTime = 0L;
/*     */       } 
/*     */       
/* 949 */       Game.player.currSituation.updateCurrentSituation();
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public int getSFX() {
/* 955 */     return SoundsManager.SOUND_CLICK_TOP;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getCurrent() {
/* 960 */     return this.iTechnologyID;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\button\ButtonTechnology.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */