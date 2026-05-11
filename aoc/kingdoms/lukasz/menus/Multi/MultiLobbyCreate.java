/*     */ package aoc.kingdoms.lukasz.menus.Multi;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.FileManager;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Keyboard;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.SteamMultiManager;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu.View;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitle;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitleIMG;
/*     */ import aoc.kingdoms.lukasz.menu_element.Empty;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonGame;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonMain;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_Title_v2_TextLR;
/*     */ import aoc.kingdoms.lukasz.menus.InitGame;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.Gdx;
/*     */ import com.badlogic.gdx.files.FileHandle;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class MultiLobbyCreate
/*     */   extends Menu
/*     */ {
/*     */   protected static final int ANIMATION_TIME = 60;
/*  38 */   public static long lTime = 0L;
/*     */   
/*  40 */   public static String sName = "";
/*     */   public static boolean visibilityType = true;
/*  42 */   public static int players = 4;
/*     */   
/*  44 */   public static String password = "";
/*     */   
/*     */   public MultiLobbyCreate(boolean rebuildName) {
/*  47 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  49 */     int paddingLeft = CFG.PADDING * 2 + Images.boxTitleBORDERWIDTH;
/*  50 */     int titleHeight = ImageManager.getImage(Images.title500).getHeight();
/*     */     
/*  52 */     int menuWidth = ImageManager.getImage(Images.insideTop500).getWidth();
/*     */     
/*  54 */     int menuX = CFG.PADDING * 2;
/*  55 */     int menuY = ImageManager.getImage(Images.flagBG).getHeight() + Renderer.boxBGExtraY + CFG.PADDING + ImageManager.getImage(Images.title500).getHeight();
/*     */     
/*  57 */     int buttonY = CFG.PADDING * 2;
/*     */     
/*  59 */     int textPosX = CFG.PADDING * 4;
/*     */     
/*  61 */     menuElements.add(new ButtonGame(Game.lang.get("Back"), CFG.FONT_REGULAR, -1, paddingLeft, buttonY, menuWidth - paddingLeft * 2, true)
/*     */         {
/*     */           public void actionElement() {
/*  64 */             Game.menuManager.setViewID(View.MULTIPLAYER);
/*     */           }
/*     */         });
/*  67 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/*  69 */     FileHandle tempFileT = FileManager.loadFile("game/random/RandomProvinceNames.txt");
/*  70 */     String[] tempSplit = tempFileT.readString().split("\n");
/*     */     
/*  72 */     if (sName.length() == 0 || rebuildName) {
/*  73 */       sName = tempSplit[Game.oR.nextInt(tempSplit.length)];
/*     */     }
/*     */     
/*  76 */     menuElements.add(new Text_Title_v2_TextLR(Game.lang.get("Settings"), CFG.BUTTON_WIDTH / 4, Images.boxTitleBORDERWIDTH, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 4, ""));
/*  77 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */ 
/*     */     
/*  80 */     menuElements.add(new ButtonMain(Game.lang.get("Name") + ": ", 1, textPosX, paddingLeft, buttonY, menuWidth - paddingLeft * 2, true)
/*     */         {
/*     */           public String getTextToDraw() {
/*  83 */             return super.getTextToDraw() + MultiLobbyCreate.sName + ((Keyboard.keyboardActionType == Keyboard.KeyboardActionType.LOBBY_NAME) ? Keyboard.getKeyboardVerticalLine() : "");
/*     */           }
/*     */ 
/*     */           
/*     */           public void actionElement() {
/*  88 */             Game.keyboard.showKeyboard(Keyboard.KeyboardActionType.LOBBY_NAME, MultiLobbyCreate.sName);
/*     */           }
/*     */         });
/*  91 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/*  93 */     menuElements.add(new ButtonMain("<<", 1, -1, paddingLeft, buttonY, CFG.BUTTON_WIDTH, true)
/*     */         {
/*     */           public void actionElement() {
/*  96 */             MultiLobbyCreate.visibilityType = !MultiLobbyCreate.visibilityType;
/*     */             if (MultiLobbyCreate.visibilityType) {
/*     */               MultiLobbyCreate.password = "";
/*     */             }
/*  97 */             Game.menuManager.rebuildMultiCreateLobby();
/*     */           }
/*     */         });
/*     */     
/* 101 */     menuElements.add(new ButtonMain(">>", 1, -1, menuWidth - paddingLeft - CFG.BUTTON_WIDTH, buttonY, CFG.BUTTON_WIDTH, true)
/*     */         {
/*     */           public void actionElement() {
/* 104 */             MultiLobbyCreate.visibilityType = !MultiLobbyCreate.visibilityType;
/*     */             if (MultiLobbyCreate.visibilityType) {
/*     */               MultiLobbyCreate.password = "";
/*     */             }
/* 105 */             Game.menuManager.rebuildMultiCreateLobby();
/*     */           }
/*     */         });
/*     */     
/* 109 */     menuElements.add(new ButtonMain(Game.lang.get("Type") + ": ", 1, textPosX, paddingLeft + CFG.BUTTON_WIDTH, buttonY, menuWidth - paddingLeft * 2 - CFG.BUTTON_WIDTH * 2, true)
/*     */         {
/*     */           public String getTextToDraw() {
/* 112 */             return super.getTextToDraw() + (MultiLobbyCreate.visibilityType ? Game.lang.get("Public") : Game.lang.get("Private"));
/*     */           }
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 117 */             Game.menuManager.rebuildMultiCreateLobby();
/*     */           }
/*     */         });
/* 120 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/* 122 */     if (!visibilityType) {
/* 123 */       menuElements.add(new ButtonMain(Game.lang.get("Password") + ": ", 1, textPosX, paddingLeft, buttonY, menuWidth - paddingLeft * 2, true)
/*     */           {
/*     */             public String getTextToDraw() {
/* 126 */               return super.getTextToDraw() + MultiLobbyCreate.password + ((Keyboard.keyboardActionType == Keyboard.KeyboardActionType.MULTI_CREATE_LOBBY_PASSWORD) ? Keyboard.getKeyboardVerticalLine() : "");
/*     */             }
/*     */ 
/*     */             
/*     */             public void actionElement() {
/* 131 */               Game.keyboard.showKeyboard(Keyboard.KeyboardActionType.MULTI_CREATE_LOBBY_PASSWORD, MultiLobbyCreate.password);
/*     */             }
/*     */           });
/* 134 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     } 
/*     */     
/* 137 */     menuElements.add(new ButtonMain("<<", 1, -1, paddingLeft, buttonY, CFG.BUTTON_WIDTH, true)
/*     */         {
/*     */           public void actionElement() {
/* 140 */             MultiLobbyCreate.players = Math.max(MultiLobbyCreate.players - 1, 2);
/*     */           }
/*     */         });
/*     */     
/* 144 */     menuElements.add(new ButtonMain(">>", 1, -1, menuWidth - paddingLeft - CFG.BUTTON_WIDTH, buttonY, CFG.BUTTON_WIDTH, true)
/*     */         {
/*     */           public void actionElement() {
/* 147 */             MultiLobbyCreate.players = Math.min(MultiLobbyCreate.players + 1, 64);
/*     */           }
/*     */         });
/*     */     
/* 151 */     menuElements.add(new ButtonMain(Game.lang.get("Players") + ": ", 1, textPosX, paddingLeft + CFG.BUTTON_WIDTH, buttonY, menuWidth - paddingLeft * 2 - CFG.BUTTON_WIDTH * 2, true)
/*     */         {
/*     */           public String getTextToDraw() {
/* 154 */             return super.getTextToDraw() + MultiLobbyCreate.players;
/*     */           }
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*     */           public void actionElement() {}
/*     */         });
/* 162 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 167 */     menuElements.add(new ButtonMain(Game.lang.get("Fogofwar") + ": ", 1, textPosX, paddingLeft, buttonY, menuWidth - paddingLeft * 2, true)
/*     */         {
/*     */           public String getTextToDraw() {
/* 170 */             return super.getTextToDraw() + (Game.FOG_OF_WAR ? Game.lang.get("On") : Game.lang.get("Off"));
/*     */           }
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 175 */             Game.FOG_OF_WAR = !Game.FOG_OF_WAR;
/*     */           }
/*     */         });
/* 178 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 193 */     menuElements.add(new ButtonGame(Game.lang.get("CreateLobby"), CFG.FONT_REGULAR, -1, paddingLeft, buttonY, menuWidth - paddingLeft * 2, true)
/*     */         {
/*     */           public void actionElement() {
/* 196 */             if (MultiLobbyCreate.sName.length() <= 0) {
/* 197 */               Game.menuManager.addToast_Error(Game.lang.get("Name"), Images.x);
/*     */             } else {
/*     */               
/*     */               if (MultiLobbyCreate.visibilityType) {
/*     */                 MultiLobbyCreate.password = "";
/*     */               }
/* 200 */               SteamMultiManager.createLobby();
/* 201 */               Game.menuManager.setViewID(View.MULTIPLAYER_LOBBY);
/*     */             } 
/*     */           }
/*     */         });
/* 205 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/* 207 */     buttonY = 0;
/*     */     
/* 209 */     for (int i = 0, iSize = menuElements.size(); i < iSize; i++) {
/* 210 */       if (buttonY < ((MenuElement)menuElements.get(i)).getPosY() + ((MenuElement)menuElements.get(i)).getHeight() + CFG.PADDING * 2) {
/* 211 */         buttonY = ((MenuElement)menuElements.get(i)).getPosY() + ((MenuElement)menuElements.get(i)).getHeight() + CFG.PADDING * 2;
/*     */       }
/*     */     } 
/*     */     
/* 215 */     buttonY = Math.max(buttonY, CFG.BUTTON_HEIGHT + CFG.BUTTON_HEIGHT * 4);
/*     */     
/* 217 */     int menuHeight = Math.min(buttonY, CFG.GAME_HEIGHT - menuY - CFG.PADDING * 3);
/*     */     
/* 219 */     menuElements.add(new Empty(0, 0, menuWidth, Math.max(buttonY, menuHeight)));
/*     */     
/* 221 */     initMenu((MenuTitle)new MenuTitleIMG(Game.lang.get("Multiplayer") + " - " + Game.lang.get("CreateLobby"), true, false, Images.title500)
/*     */         {
/*     */           public long getTime() {
/* 224 */             return MultiLobbyCreate.lTime;
/*     */           }
/*     */         }, CFG.GAME_WIDTH / 10, menuY, menuWidth, menuHeight, menuElements, true, false);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 233 */     oSB.setColor(new Color(0.050980393F, 0.08627451F, 0.13333334F, 1.0F));
/* 234 */     InitGame.background.draw(oSB, iTranslateX + (CFG.GAME_WIDTH - InitGame.backgroundWidth) / 2, iTranslateY + (CFG.GAME_HEIGHT - InitGame.backgroundHeight) / 2, InitGame.backgroundWidth, InitGame.backgroundHeight);
/* 235 */     oSB.setColor(Color.WHITE);
/*     */     
/* 237 */     oSB.setShader(Renderer.shaderAlpha);
/*     */     
/* 239 */     InitGame.background.getTexture().bind(1);
/* 240 */     Gdx.gl.glActiveTexture(33984);
/*     */     
/* 242 */     ImageManager.getImage(Images.gradientHorizontal2).draw(oSB, (CFG.GAME_WIDTH - InitGame.backgroundWidth) / 2 + iTranslateX, (CFG.GAME_HEIGHT - InitGame.backgroundHeight) / 2 + iTranslateY, InitGame.backgroundWidth, InitGame.backgroundHeight);
/*     */     
/* 244 */     oSB.flush();
/* 245 */     oSB.setShader(Renderer.shaderDefault);
/*     */ 
/*     */     
/* 248 */     if (lTime + 60L >= CFG.currentTimeMillis) {
/* 249 */       iTranslateX = iTranslateX - CFG.BUTTON_WIDTH + (int)((CFG.BUTTON_WIDTH * 4 / 5) * (float)(CFG.currentTimeMillis - lTime) / 60.0F);
/*     */     }
/*     */     
/* 252 */     Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() - getTitle().getHeight() + iTranslateY, getWidth(), getHeight() + getTitle().getHeight() + CFG.PADDING);
/* 253 */     Renderer.drawMenusBox(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight() + CFG.PADDING, false, Images.insideTop500, Images.insideBot500);
/* 254 */     ImageManager.getImage(Images.newGameOver).draw2(oSB, getPosX() + getWidth() / 2 - ImageManager.getImage(Images.newGameOver).getWidth() / 2 + iTranslateX, getPosY() + iTranslateY, getWidth(), Math.min(getHeight(), ImageManager.getImage(Images.newGameOver).getHeight()));
/*     */     
/* 256 */     oSB.setColor(Color.WHITE);
/*     */     
/* 258 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setVisible(boolean visible) {
/* 264 */     super.setVisible(visible);
/* 265 */     lTime = CFG.currentTimeMillis;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menus\Multi\MultiLobbyCreate.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */
