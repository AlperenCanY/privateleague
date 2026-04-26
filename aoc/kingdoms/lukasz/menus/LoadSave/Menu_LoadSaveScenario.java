/*     */ package aoc.kingdoms.lukasz.menus.LoadSave;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu.View;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.menus.InitGame;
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
/*     */ public class Menu_LoadSaveScenario
/*     */   extends Menu
/*     */ {
/*  24 */   public int iStepID = 0;
/*  25 */   public int iNumOfSteps = 26;
/*     */   
/*  27 */   public static View goToMenu = View.NEW_GAME;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String loadingName;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Menu_LoadSaveScenario() {
/*  39 */     this.loadingName = "";
/*     */     this.iStepID = 0;
/*     */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     initMenu(null, 0, 0, CFG.GAME_WIDTH, CFG.GAME_HEIGHT, menuElements, true);
/*     */     setLoadText("Saving Scenario #1");
/*     */   } public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/*  45 */     loadAction();
/*  46 */     if (InitGame.background != null) {
/*  47 */       oSB.setColor(new Color(0.047058824F, 0.047058824F, 0.047058824F, 1.0F));
/*  48 */       Images.pix.draw(oSB, iTranslateX, iTranslateY, CFG.GAME_WIDTH, CFG.GAME_HEIGHT);
/*     */       
/*  50 */       oSB.setColor(new Color(1.0F, 1.0F, 1.0F, this.iStepID / this.iNumOfSteps * 0.25F));
/*  51 */       InitGame.background.draw(oSB, iTranslateX + (CFG.GAME_WIDTH - InitGame.backgroundWidth) / 2, iTranslateY + (CFG.GAME_HEIGHT - InitGame.backgroundHeight) / 2, InitGame.backgroundWidth, InitGame.backgroundHeight);
/*     */ 
/*     */       
/*  54 */       oSB.setColor(new Color(1.0F, 1.0F, 1.0F, 0.95F + this.iStepID / this.iNumOfSteps * 0.05F));
/*     */       
/*  56 */       oSB.setShader(Renderer.shaderAlpha);
/*     */       
/*  58 */       InitGame.background.getTexture().bind(1);
/*  59 */       Gdx.gl.glActiveTexture(33984);
/*     */       
/*  61 */       Images.gradientXY.draw(oSB, getPosX() + (CFG.GAME_WIDTH - InitGame.backgroundWidth) / 2 + iTranslateX, getPosY() + (CFG.GAME_HEIGHT - InitGame.backgroundHeight) / 2 + iTranslateY, InitGame.backgroundWidth, InitGame.backgroundHeight);
/*     */       
/*  63 */       oSB.flush();
/*  64 */       oSB.setShader(Renderer.shaderDefault);
/*     */       
/*  66 */       oSB.setColor(Color.WHITE);
/*     */     } 
/*     */     
/*  69 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.6F));
/*  70 */     ImageManager.getImage(Images.gradientVertical).draw(oSB, iTranslateX, iTranslateY, CFG.GAME_WIDTH, CFG.PADDING * 3);
/*  71 */     ImageManager.getImage(Images.gradientVertical).draw(oSB, iTranslateX, CFG.GAME_HEIGHT - CFG.PADDING * 3 + iTranslateY, CFG.GAME_WIDTH, CFG.PADDING * 3, false, true);
/*  72 */     oSB.setColor(Color.WHITE);
/*     */     
/*  74 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */     
/*  76 */     Renderer.drawLoading(oSB, iTranslateX, iTranslateY, 0.12F + 0.88F * this.iStepID / this.iNumOfSteps);
/*     */     
/*  78 */     Renderer.drawTextWithShadow(oSB, CFG.FONT_REGULAR_SMALL, this.loadingName, iTranslateX + CFG.PADDING * 4, iTranslateY + CFG.PADDING * 4, new Color(1.0F, 1.0F, 1.0F, 0.15F));
/*     */   }
/*     */   
/*     */   public void setLoadText(String sText) {
/*  82 */     this.loadingName = sText;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void loadAction() {
/*     */     try {
/*  89 */       if (this.iStepID == 0) {
/*  90 */         Game.mapScenarios.saveScenario_1();
/*     */         
/*  92 */         setLoadText("Saving Scenario #2");
/*     */       }
/*  94 */       else if (this.iStepID == 1) {
/*  95 */         Game.mapScenarios.saveScenario_2();
/*     */         
/*  97 */         setLoadText("Saving Scenario #3");
/*     */       }
/*  99 */       else if (this.iStepID == 2) {
/* 100 */         Game.mapScenarios.saveScenario_3();
/*     */         
/* 102 */         setLoadText("Saving Scenario #4");
/*     */       }
/* 104 */       else if (this.iStepID == 3) {
/* 105 */         Game.mapScenarios.saveScenario_4();
/*     */         
/* 107 */         setLoadText("Saving Scenario #5");
/*     */       }
/* 109 */       else if (this.iStepID == 4) {
/* 110 */         Game.mapScenarios.saveScenario_5();
/*     */         
/* 112 */         setLoadText("Saving Scenario #6");
/*     */       }
/* 114 */       else if (this.iStepID == 5) {
/* 115 */         Game.mapScenarios.saveScenario_6();
/*     */         
/* 117 */         setLoadText("Saving Scenario #7");
/*     */       }
/* 119 */       else if (this.iStepID == 6) {
/* 120 */         Game.mapScenarios.saveScenario_7();
/*     */         
/* 122 */         setLoadText("Saving Scenario #8");
/*     */       }
/* 124 */       else if (this.iStepID == 7) {
/* 125 */         Game.mapScenarios.saveScenario_8();
/*     */         
/* 127 */         setLoadText("Saving Scenario #9");
/*     */       }
/* 129 */       else if (this.iStepID == 8) {
/* 130 */         Game.mapScenarios.saveScenario_9();
/*     */         
/* 132 */         setLoadText("Saving Scenario #10");
/*     */       }
/* 134 */       else if (this.iStepID == 9) {
/* 135 */         Game.mapScenarios.saveScenario_10();
/*     */         
/* 137 */         setLoadText("Saving Scenario #11");
/*     */       }
/* 139 */       else if (this.iStepID == 10) {
/* 140 */         Game.mapScenarios.saveScenario_11();
/*     */         
/* 142 */         setLoadText("Saving Scenario #12");
/*     */       }
/* 144 */       else if (this.iStepID == 11) {
/* 145 */         Game.mapScenarios.saveScenario_12();
/*     */         
/* 147 */         setLoadText("Saving Scenario #13");
/*     */       }
/* 149 */       else if (this.iStepID == 12) {
/* 150 */         Game.mapScenarios.saveScenario_13();
/*     */         
/* 152 */         setLoadText("Saving Scenario #14");
/*     */       }
/* 154 */       else if (this.iStepID == 13) {
/* 155 */         Game.mapScenarios.saveScenario_14();
/*     */         
/* 157 */         setLoadText("Saving Scenario #15");
/*     */       }
/* 159 */       else if (this.iStepID == 14) {
/* 160 */         Game.mapScenarios.saveScenario_15();
/*     */         
/* 162 */         setLoadText("Saving Scenario #16");
/*     */       }
/* 164 */       else if (this.iStepID == 15) {
/* 165 */         Game.mapScenarios.saveScenario_16();
/*     */         
/* 167 */         setLoadText("Saving Scenario #17");
/*     */       }
/* 169 */       else if (this.iStepID == 16) {
/* 170 */         Game.mapScenarios.saveScenario_17();
/*     */         
/* 172 */         setLoadText("Saving Scenario #18");
/*     */       }
/* 174 */       else if (this.iStepID == 17) {
/* 175 */         Game.mapScenarios.saveScenario_18();
/*     */         
/* 177 */         setLoadText("Saving Scenario #19");
/*     */       }
/* 179 */       else if (this.iStepID == 18) {
/* 180 */         Game.mapScenarios.saveScenario_19();
/*     */         
/* 182 */         setLoadText("Saving Scenario #20");
/*     */       }
/* 184 */       else if (this.iStepID == 19) {
/* 185 */         Game.mapScenarios.saveScenario_20();
/*     */         
/* 187 */         setLoadText("Saving Scenario #21");
/*     */       }
/* 189 */       else if (this.iStepID == 20) {
/* 190 */         Game.mapScenarios.saveScenario_21();
/*     */         
/* 192 */         setLoadText("Saving Scenario #22");
/*     */       }
/* 194 */       else if (this.iStepID == 21) {
/* 195 */         Game.mapScenarios.saveScenario_22();
/*     */         
/* 197 */         setLoadText("Saving Scenario #23");
/*     */       }
/* 199 */       else if (this.iStepID == 22) {
/* 200 */         Game.mapScenarios.saveScenario_23();
/*     */         
/* 202 */         setLoadText("Saving Scenario #24");
/*     */       }
/* 204 */       else if (this.iStepID == 23) {
/* 205 */         Game.mapScenarios.saveScenario_24();
/*     */         
/* 207 */         setLoadText("Saving Scenario #25");
/*     */       }
/* 209 */       else if (this.iStepID == 24) {
/* 210 */         Game.mapScenarios.saveScenario_25();
/*     */         
/* 212 */         setLoadText("Saving Scenario #26");
/*     */       }
/* 214 */       else if (this.iStepID == 25) {
/*     */ 
/*     */         
/* 217 */         setLoadText("Saving Scenario #27");
/*     */       }
/* 219 */       else if (this.iStepID == 26) {
/* 220 */         Game.menuManager.setViewIDWithoutAnimation(goToMenu);
/*     */       } 
/* 222 */     } catch (Exception ex) {
/* 223 */       CFG.LOG("Saving Scenario: " + this.iStepID);
/* 224 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */     
/* 227 */     this.iStepID++;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menus\LoadSave\Menu_LoadSaveScenario.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */