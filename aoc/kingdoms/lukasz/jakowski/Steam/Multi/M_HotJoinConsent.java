/*     */ package aoc.kingdoms.lukasz.jakowski.Steam.Multi;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.menu.View;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.codedisaster.steamworks.SteamID;
/*     */ import java.util.Collections;
/*     */ import java.util.HashSet;
/*     */ import java.util.Set;
/*     */ import javax.swing.JOptionPane;
/*     */ 
/*     */ public class M_HotJoinConsent {
/*     */   private static final String PREFIX = "[LR_HOTJOIN_CONSENT]";
/*     */   private static final String REQ = "[LR_HOTJOIN_CONSENT]REQ;";
/*     */   private static final String RES = "[LR_HOTJOIN_CONSENT]RES;";
/*  17 */   private static volatile String activeSession = "";
/*  18 */   private static final Set<String> waiting = Collections.synchronizedSet(new HashSet<>());
/*  19 */   private static final Set<String> declined = Collections.synchronizedSet(new HashSet<>());
/*  20 */   private static volatile int pendingResponses = 0;
/*     */   
/*     */   public static void startHostGate() {
/*     */     try {
/*  24 */       if (!SteamMultiManager.isHost() || SteamMultiManager.steamMatchmaking == null || SteamMultiManager.lobbyData == null || SteamMultiManager.lobbyData.lobbyID == null) {
/*     */         return;
/*     */       }
/*     */       
/*  28 */       activeSession = String.valueOf(System.currentTimeMillis());
/*  29 */       waiting.clear();
/*  30 */       declined.clear();
/*  31 */       pendingResponses = 0;
/*  32 */       SteamID steamID1 = SteamMultiManager.lobbyData.lobbyID;
/*  33 */       SteamID steamID2 = SteamMultiManager.steamMatchmaking.getLobbyOwner(steamID1);
/*  34 */       int i = SteamMultiManager.steamMatchmaking.getNumLobbyMembers(steamID1);
/*  35 */       for (byte b = 0; b < i; b++) {
/*  36 */         SteamID steamID = SteamMultiManager.steamMatchmaking.getLobbyMemberByIndex(steamID1, b);
/*  37 */         if (steamID != null && steamID2 != null && !steamID.equals(steamID2)) {
/*  38 */           waiting.add(steamID.toString());
/*  39 */           pendingResponses++;
/*     */         } 
/*     */       } 
/*  42 */       if (pendingResponses <= 0) {
/*  43 */         SteamMultiManager.requestHotJoinSnapshot();
/*     */         return;
/*     */       } 
/*  46 */       SteamMultiManager.sendLobbyMessage3(steamID1, "[LR_HOTJOIN_CONSENT]REQ;" + activeSession);
/*  47 */       Game.menuManager.addToastGold("Hotjoin onayi bekleniyor", Images.world);
/*  48 */       (new Thread(new Runnable()
/*     */           {
/*     */             public void run() {
/*  51 */               M_HotJoinConsent.waitForEveryoneThenStart();
/*     */             }
/*  53 */           },  "LR-Hotjoin-Consent-Wait")).start();
/*  54 */     } catch (Exception exception) {
/*  55 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static boolean handleHiddenLobbyCommand(String paramString) {
/*     */     try {
/*  61 */       if (paramString == null || !paramString.startsWith("[LR_HOTJOIN_CONSENT]")) {
/*  62 */         return SteamMultiManager.handleHiddenLobbyCommand(paramString);
/*     */       }
/*  64 */       if (paramString.startsWith("[LR_HOTJOIN_CONSENT]REQ;")) {
/*  65 */         handleRequest(paramString.substring("[LR_HOTJOIN_CONSENT]REQ;".length()));
/*  66 */         return true;
/*     */       } 
/*  68 */       if (paramString.startsWith("[LR_HOTJOIN_CONSENT]RES;")) {
/*  69 */         handleResponse(paramString.substring("[LR_HOTJOIN_CONSENT]RES;".length()));
/*  70 */         return true;
/*     */       } 
/*  72 */       return true;
/*  73 */     } catch (Exception exception) {
/*  74 */       CFG.exceptionStack(exception);
/*  75 */       return true;
/*     */     } 
/*     */   }
/*     */   
/*     */   private static void handleRequest(final String session) {
/*  80 */     if (SteamMultiManager.isHost())
/*  81 */       return;  (new Thread(new Runnable()
/*     */         {
/*     */           public void run() {
/*  84 */             boolean bool = M_HotJoinConsent.showConsentDialog();
/*  85 */             M_HotJoinConsent.sendResponse(session, bool);
/*  86 */             if (!bool) {
/*  87 */               M_HotJoinConsent.leaveLobby();
/*     */             }
/*     */           }
/*  90 */         }"LR-Hotjoin-Consent-Dialog")).start();
/*     */   }
/*     */   
/*     */   private static boolean showConsentDialog() {
/*  94 */     String str = "Transfer edilen dosyaların içeriği tamamen host kullanıcısının sorumluluğundadır.\n\nMod ekibimiz bu dosyaları gerçek zamanlı olarak denetleme yetkisine sahip değildir.";
/*     */     
/*  96 */     Object[] arrayOfObject = { "Kabul ediyorum", "Kabul etmiyorum" };
/*  97 */     int i = JOptionPane.showOptionDialog(null, str, "Hotjoin Dosya Transferi", 0, 2, null, arrayOfObject, arrayOfObject[1]);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 106 */     return (i == 0);
/*     */   }
/*     */   
/*     */   private static void sendResponse(String paramString, boolean paramBoolean) {
/*     */     try {
/* 111 */       if (SteamMultiManager.steamMatchmaking == null || SteamMultiManager.lobbyData == null || SteamMultiManager.lobbyData.lobbyID == null) {
/*     */         return;
/*     */       }
/*     */       
/* 115 */       SteamID steamID = SteamMultiManager.steamID;
/* 116 */       if ((steamID == null || !steamID.isValid()) && SteamMultiManager.steamUser != null) {
/* 117 */         steamID = SteamMultiManager.steamUser.getSteamID();
/*     */       }
/* 119 */       if (steamID == null || !steamID.isValid())
/* 120 */         return;  String str = paramBoolean ? "YES" : "NO";
/* 121 */       SteamMultiManager.sendLobbyMessage3(SteamMultiManager.lobbyData.lobbyID, "[LR_HOTJOIN_CONSENT]RES;" + paramString + ";" + steamID
/*     */           
/* 123 */           .toString() + ";" + str);
/* 124 */     } catch (Exception exception) {
/* 125 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   private static void handleResponse(String paramString) {
/* 130 */     if (!SteamMultiManager.isHost())
/* 131 */       return;  String[] arrayOfString = paramString.split(";");
/* 132 */     if (arrayOfString.length < 3 || !arrayOfString[0].equals(activeSession))
/* 133 */       return;  String str1 = arrayOfString[1];
/* 134 */     String str2 = arrayOfString[2];
/* 135 */     if ("NO".equals(str2)) {
/* 136 */       declined.add(str1);
/*     */     }
/* 138 */     waiting.remove(str1);
/* 139 */     if (pendingResponses > 0) {
/* 140 */       pendingResponses--;
/*     */     }
/*     */   }
/*     */   
/*     */   private static void waitForEveryoneThenStart() {
/*     */     try {
/* 146 */       while (pendingResponses > 0) {
/* 147 */         Thread.sleep(250L);
/*     */       }
/* 149 */       if (!declined.isEmpty()) {
/* 150 */         Thread.sleep(750L);
/*     */       }
/* 152 */       SteamMultiManager.requestHotJoinSnapshot();
/* 153 */     } catch (Exception exception) {
/* 154 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   private static void leaveLobby() {
/*     */     try {
/* 160 */       if (SteamMultiManager.steamMatchmaking != null && SteamMultiManager.lobbyData != null && SteamMultiManager.lobbyData.lobbyID != null)
/*     */       {
/* 162 */         SteamMultiManager.steamMatchmaking.leaveLobby(SteamMultiManager.lobbyData.lobbyID);
/*     */       }
/* 164 */       if (Game.menuManager != null) {
/* 165 */         Game.menuManager.setViewID(View.MULTIPLAYER);
/*     */       }
/* 167 */     } catch (Exception exception) {
/* 168 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Users\User\Desktop\privateleague\test74_multiplayer_ready_meeting_gold_20260612.jar!\aoc\kingdoms\lukasz\jakowski\Steam\Multi\M_HotJoinConsent.class
 * Java compiler version: 26 (70.0)
 * JD-Core Version:       1.1.3
 */