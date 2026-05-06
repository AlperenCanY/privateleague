/*     */ package aoc.kingdoms.lukasz.menusInGame.Court;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_Players;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_StartGame;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.SteamMultiManager;
/*     */ import aoc.kingdoms.lukasz.map.civilization.CivilizationRanking;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu_element.Empty;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonGame2;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG_ID_FlagCiv_Religion;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG_ID_Special;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_Title_v2_TextLR;
/*     */ import aoc.kingdoms.lukasz.menus.Multi.MultiLobby;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import com.codedisaster.steamworks.SteamID;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class InGame_Court_Multi
/*     */   extends Menu
/*     */ {
/*     */   public InGame_Court_Multi() {
/*  37 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  39 */     int paddingLeft = Images.boxTitleBORDERWIDTH + CFG.PADDING;
/*     */     
/*  41 */     int menuWidth = ImageManager.getImage(Images.insideTop500).getWidth();
/*     */ 
/*     */     
/*  44 */     int menuX = InGame_CourtOptions2.getOtherMenuPosX();
/*  45 */     int menuY = ImageManager.getImage(Images.flagBG).getHeight() + Renderer.boxBGExtraY + CFG.PADDING;
/*     */     
/*  47 */     int buttonYPadding = CFG.PADDING * 2;
/*  48 */     int buttonX = paddingLeft;
/*  49 */     int buttonY = 0;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     try {
/*  58 */       if (SteamMultiManager.isHost()) {
/*  59 */         menuElements.add(new ButtonGame2("Hotjoin", CFG.FONT_REGULAR_SMALL, -1, paddingLeft, buttonY, menuWidth - paddingLeft * 2, true, CFG.BUTTON_HEIGHT3)
/*     */             {
/*     */               public void actionElement() {
/*  62 */                 SteamMultiManager.requestHotJoinSnapshot();
/*     */               }
/*     */             });
/*  65 */         buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */       }
/*  67 */       int buttonH = CFG.BUTTON_HEIGHT3;
/*     */       
/*  60 */       int numPlayers = SteamMultiManager.steamMatchmaking.getNumLobbyMembers(SteamMultiManager.lobbyData.lobbyID);
/*     */       
/*  62 */       for (int i = 0; i < numPlayers; i++) {
/*  63 */         SteamID playerID = SteamMultiManager.steamMatchmaking.getLobbyMemberByIndex(SteamMultiManager.lobbyData.lobbyID, i);
/*     */         
/*  65 */         int playerCivID = MultiLobby.getPlayerCivID(playerID);
/*     */         
/*  67 */         menuElements.add(new Text_Title_v2_TextLR(Game.lang.get("Player") + ": #" + (i + 1), CFG.FONT_BOLD, CFG.BUTTON_WIDTH / 4, Images.boxTitleBORDERWIDTH, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 6, SteamMultiManager.steamMatchmaking.getLobbyOwner(SteamMultiManager.lobbyData.lobbyID).equals(playerID) ? Game.lang.get("Host") : ""));
/*  68 */         buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */         
/*  70 */         menuElements.add(new Text_StaticBG_ID_FlagCiv_Religion(SteamMultiManager.steamFriends.getFriendPersonaName(playerID) + ": " + Game.getCiv(playerCivID).getCivName(), CFG.FONT_REGULAR_SMALL, CFG.PADDING * 2, paddingLeft, buttonY, menuWidth - paddingLeft * 2, buttonH, playerCivID)
/*     */             {
/*     */               
/*     */               public void actionElement()
/*     */               {
/*  75 */                 if (getCurrent() > 0 && Game.getCiv(getCurrent()).getCapitalProvinceID() >= 0) {
/*  76 */                   Game.mapCoords.centerToProvinceID(Game.getCiv(getCurrent()).getCapitalProvinceID());
/*     */                 }
/*     */                 
/*  79 */                 Game.menuManager.addToastGold(getText(), Images.council);
/*     */               }
/*     */ 
/*     */               
/*     */               public void buildElementHover() {
/*  84 */                 this.menuElementHover = CivilizationRanking.getHover_CivilizationRanking(getCurrent(), false, false);
/*     */               }
/*     */             });
/*  87 */         buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */         
/*  89 */         menuElements.add(new Text_StaticBG_ID_Special(Game.lang.get("Date") + ": ", CFG.FONT_REGULAR_SMALL, CFG.PADDING * 2, paddingLeft, buttonY, menuWidth - paddingLeft * 2, buttonH, playerCivID)
/*     */             {
/*     */               
/*     */               public String getTextToDraw()
/*     */               {
/*  94 */                 return super.getTextToDraw() + M_Players.playerDate(this.id);
/*     */               }
/*     */ 
/*     */               
/*     */               public void actionElement() {
/*  99 */                 if (getCurrent() > 0 && Game.getCiv(getCurrent()).getCapitalProvinceID() >= 0) {
/* 100 */                   Game.mapCoords.centerToProvinceID(Game.getCiv(getCurrent()).getCapitalProvinceID());
/*     */                 }
/*     */                 
/* 103 */                 Game.menuManager.addToastGold(getText(), Images.council);
/*     */               }
/*     */ 
/*     */               
/*     */               public void buildElementHover() {
/* 108 */                 this.menuElementHover = CivilizationRanking.getHover_CivilizationRanking(getCurrent(), false, false);
/*     */               }
/*     */             });
/* 111 */         buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */ 
/*     */         
/* 114 */         int btnW = (menuWidth - paddingLeft * 2 - CFG.PADDING) / 2;
/*     */         
/* 116 */         menuElements.add(new ButtonGame2(Game.lang.get("Synchronize"), CFG.FONT_REGULAR_SMALL, -1, paddingLeft, buttonY, btnW, !SteamMultiManager.isHost(), CFG.BUTTON_HEIGHT3)
/*     */             {
/*     */               public void actionElement() {}
/*     */             });
/*     */ 
/*     */         
/* 122 */         menuElements.add(new ButtonGame2(Game.lang.get("Kick"), CFG.FONT_REGULAR_SMALL, -1, paddingLeft + CFG.PADDING + btnW, buttonY, btnW, SteamMultiManager.isHost(), CFG.BUTTON_HEIGHT3) {
/* 123 */               int id = 0;
/*     */ 
/*     */               
/*     */               public void actionElement() {
/* 127 */                 if (((M_Players.PlayerCiv)M_Players.players.get(this.id)).civID != Game.player.iCivID) {
/* 128 */                   SteamMultiManager.kickPlayerID(this.id);
/*     */                 }
/*     */               }
/*     */ 
/*     */               
/*     */               public void setCurrent(int nCurrent) {
/* 134 */                 this.id = nCurrent;
/*     */               }
/*     */             });
/* 137 */         ((MenuElement)menuElements.get(menuElements.size() - 1)).setCurrent(i);
/*     */         
/* 139 */         buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */       } 
/* 141 */     } catch (Exception exception) {}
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
/* 153 */     menuY += InGame_CourtOptions.menuH;
/* 154 */     int menuHeight = Math.min(buttonY, CFG.GAME_HEIGHT - menuY - CFG.PADDING * 3);
/*     */     
/* 156 */     menuElements.add(new Empty(0, 0, menuWidth, Math.max(buttonY, menuHeight)));
/*     */     
/* 158 */     initMenu(null, menuX, menuY, menuWidth, menuHeight, menuElements, false, false);
/*     */     
/* 160 */     this.drawScrollPositionAlways = false;
/*     */     
/* 162 */     Game.menuManager.setInGame_CivOptions_Title(Game.lang.get("Multiplayer"));
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 167 */     if (InGame_Court.lTime + 60L >= CFG.currentTimeMillis) {
/* 168 */       iTranslateX = iTranslateX - CFG.BUTTON_WIDTH + (int)(CFG.BUTTON_WIDTH * (float)(CFG.currentTimeMillis - InGame_Court.lTime) / 60.0F);
/*     */     }
/*     */     
/* 171 */     Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() - InGame_CourtOptions.menuH + iTranslateY, getWidth(), getHeight() + InGame_CourtOptions.menuH + CFG.PADDING);
/* 172 */     Renderer.drawMenusBox(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight() + CFG.PADDING, false, Images.insideTop500, Images.insideBot500);
/* 173 */     ImageManager.getImage(Images.rulerOver).draw2(oSB, getPosX() + getWidth() / 2 - ImageManager.getImage(Images.rulerOver).getWidth() / 2 + iTranslateX, getPosY() + iTranslateY, getWidth(), Math.min(getHeight(), ImageManager.getImage(Images.rulerOver).getHeight()));
/*     */     
/* 175 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setVisible(boolean visible) {
/* 180 */     super.setVisible(visible);
/* 181 */     InGame_Court.lTime = CFG.currentTimeMillis;
/* 182 */     InGame_Court.lTime2 = CFG.currentTimeMillis;
/*     */   }
/*     */ 
/*     */   
/*     */   public void onHovered() {
/* 187 */     super.onHovered();
/* 188 */     Game.menuManager.setOrderOfMenu_InGameCourt();
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusInGame\Court\InGame_Court_Multi.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */
