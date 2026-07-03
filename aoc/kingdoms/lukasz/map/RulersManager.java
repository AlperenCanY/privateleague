/*     */ package aoc.kingdoms.lukasz.map;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.FileManager;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Ages;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*     */ import aoc.kingdoms.lukasz.jakowski.Player.Notification.Notification;
/*     */ import aoc.kingdoms.lukasz.jakowski.RomanNumber;
/*     */ import aoc.kingdoms.lukasz.map.allianceHRE.Alliance;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Court.InGame_Court;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Court.InGame_CourtOptions;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Court.InGame_CourtOptions2;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Info.InGame_Info;
/*     */ import aoc.kingdoms.lukasz.textures.Image;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.files.FileHandle;
/*     */ import com.badlogic.gdx.graphics.Texture;
/*     */ import com.badlogic.gdx.utils.GdxRuntimeException;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class RulersManager
/*     */ {
/*  29 */   public static Image rulerIMG = null;
/*     */   
/*  31 */   public static Image rulerIMG_DiplomacyLeft = null;
/*  32 */   public static Image rulerIMG_DiplomacyRight = null;
/*     */   
/*     */   public static void loadRulerIMG(int iCivID) {
/*  35 */     if (rulerIMG != null) {
/*  36 */       rulerIMG.dispose();
/*  37 */       rulerIMG = null;
/*     */     } 
/*     */     
/*  40 */     rulerIMG = loadRulerImage(iCivID);
/*     */   }
/*     */   
/*     */   public static void loadRulerIMG_DiplomacyLeft(int iCivID) {
/*  44 */     if (rulerIMG_DiplomacyLeft != null) {
/*  45 */       rulerIMG_DiplomacyLeft.dispose();
/*  46 */       rulerIMG_DiplomacyLeft = null;
/*     */     } 
/*     */     
/*  49 */     rulerIMG_DiplomacyLeft = loadRulerImage(iCivID);
/*     */   }
/*     */   
/*     */   public static void loadRulerIMG_DiplomacyRight(int iCivID) {
/*  53 */     if (rulerIMG_DiplomacyRight != null) {
/*  54 */       rulerIMG_DiplomacyRight.dispose();
/*  55 */       rulerIMG_DiplomacyRight = null;
/*     */     } 
/*     */     
/*  58 */     rulerIMG_DiplomacyRight = loadRulerImage(iCivID);
/*     */   }
/*     */   
/*     */   public static Image loadRulerImage(int iCivID) {
/*     */     try {
/*  63 */       if ((Game.getCiv(iCivID)).ruler == null) {
/*  64 */         loadRuler(iCivID, Game.getCiv(iCivID).getCivTag(), false);
/*     */       }
/*     */       
/*  67 */       if ((Game.getCiv(iCivID)).ruler.isRandom) {
/*  68 */         if ((Game.getCiv(iCivID)).ruler.kingImage) {
/*  69 */           if (FileManager.loadFile("game/rulersRandom/rulersImages/" + CFG.getRescouresPath_Short() + (Game.getCiv(iCivID)).iGroupID + "/" + (Game.getCiv(iCivID)).ruler.ImageID + ".png").exists()) {
/*  70 */             return new Image(ImageManager.loadTexture_RGB888("game/rulersRandom/rulersImages/" + CFG.getRescouresPath_Short() + (Game.getCiv(iCivID)).iGroupID + "/" + (Game.getCiv(iCivID)).ruler.ImageID + ".png"), Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge);
/*     */           }
/*     */           
/*  73 */           return new Image(ImageManager.loadTexture_RGB888("game/rulersRandom/rulersImages/" + CFG.getRescouresPath_Short_H() + (Game.getCiv(iCivID)).iGroupID + "/" + (Game.getCiv(iCivID)).ruler.ImageID + ".png"), Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge);
/*     */         } 
/*     */ 
/*     */         
/*  77 */         if (FileManager.loadFile("game/rulersRandom/rulersImages2/" + CFG.getRescouresPath_Short() + (Game.getCiv(iCivID)).iGroupID + "/" + (Game.getCiv(iCivID)).ruler.ImageID + ".png").exists()) {
/*  78 */           return new Image(ImageManager.loadTexture_RGB888("game/rulersRandom/rulersImages2/" + CFG.getRescouresPath_Short() + (Game.getCiv(iCivID)).iGroupID + "/" + (Game.getCiv(iCivID)).ruler.ImageID + ".png"), Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge);
/*     */         }
/*     */         
/*  81 */         return new Image(ImageManager.loadTexture_RGB888("game/rulersRandom/rulersImages2/" + CFG.getRescouresPath_Short_H() + (Game.getCiv(iCivID)).iGroupID + "/" + (Game.getCiv(iCivID)).ruler.ImageID + ".png"), Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge);
/*     */       } 
/*     */ 
/*     */ 
/*     */       
/*  86 */       if (FileManager.loadFile("game/rulers/rulersImages/" + CFG.getRescouresPath_Short() + (Game.getCiv(iCivID)).ruler.ImageID + ".png").exists()) {
/*  87 */         return new Image(ImageManager.loadTexture_RGB888("game/rulers/rulersImages/" + CFG.getRescouresPath_Short() + (Game.getCiv(iCivID)).ruler.ImageID + ".png"), Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge);
/*     */       }
/*  89 */       if (FileManager.loadFile("game/rulers/rulersImages/" + CFG.getRescouresPath_Short_H() + (Game.getCiv(iCivID)).ruler.ImageID + ".png").exists()) {
/*  90 */         return new Image(ImageManager.loadTexture_RGB888("game/rulers/rulersImages/" + CFG.getRescouresPath_Short_H() + (Game.getCiv(iCivID)).ruler.ImageID + ".png"), Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge);
/*     */       }
/*     */       
/*     */       try {
/*  94 */         if (!((Game_Ages.Data_Ages)Game.gameAges.lAges.get(Game_Calendar.CURRENT_AGEID)).ENABLE_NON_KINGS_IMG && !((Game_Ages.Data_Ages)Game.gameAges.lAges.get(Game_Calendar.CURRENT_AGEID)).FORCE_NON_KINGS_IMG) {
/*  95 */           if (FileManager.loadFile("game/rulersRandom/rulersImages/" + CFG.getRescouresPath_Short() + (Game.getCiv(iCivID)).iGroupID + "/" + (Math.abs((Game.getCiv(iCivID)).ruler.BornYear) % ((Integer)NUM_OF_RANDOM_RULERS.get((Game.getCiv(iCivID)).iGroupID)).intValue()) + ".png").exists()) {
/*  96 */             return new Image(ImageManager.loadTexture_RGB888("game/rulersRandom/rulersImages/" + CFG.getRescouresPath_Short() + (Game.getCiv(iCivID)).iGroupID + "/" + (Math.abs((Game.getCiv(iCivID)).ruler.BornYear) % ((Integer)NUM_OF_RANDOM_RULERS.get((Game.getCiv(iCivID)).iGroupID)).intValue()) + ".png"), Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge);
/*     */           }
/*     */           
/*  99 */           return new Image(ImageManager.loadTexture_RGB888("game/rulersRandom/rulersImages/" + CFG.getRescouresPath_Short_H() + (Game.getCiv(iCivID)).iGroupID + "/" + (Math.abs((Game.getCiv(iCivID)).ruler.BornYear) % ((Integer)NUM_OF_RANDOM_RULERS.get((Game.getCiv(iCivID)).iGroupID)).intValue()) + ".png"), Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge);
/*     */         } 
/*     */ 
/*     */         
/* 103 */         if (FileManager.loadFile("game/rulersRandom/rulersImages2/" + CFG.getRescouresPath_Short() + (Game.getCiv(iCivID)).iGroupID + "/" + (Math.abs((Game.getCiv(iCivID)).ruler.BornYear) % ((Integer)NUM_OF_RANDOM_RULERS_2.get((Game.getCiv(iCivID)).iGroupID)).intValue()) + ".png").exists()) {
/* 104 */           return new Image(ImageManager.loadTexture_RGB888("game/rulersRandom/rulersImages2/" + CFG.getRescouresPath_Short() + (Game.getCiv(iCivID)).iGroupID + "/" + (Math.abs((Game.getCiv(iCivID)).ruler.BornYear) % ((Integer)NUM_OF_RANDOM_RULERS_2.get((Game.getCiv(iCivID)).iGroupID)).intValue()) + ".png"), Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge);
/*     */         }
/*     */         
/* 107 */         return new Image(ImageManager.loadTexture_RGB888("game/rulersRandom/rulersImages2/" + CFG.getRescouresPath_Short_H() + (Game.getCiv(iCivID)).iGroupID + "/" + (Math.abs((Game.getCiv(iCivID)).ruler.BornYear) % ((Integer)NUM_OF_RANDOM_RULERS_2.get((Game.getCiv(iCivID)).iGroupID)).intValue()) + ".png"), Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge);
/*     */       
/*     */       }
/* 110 */       catch (Exception ex) {
/* 111 */         CFG.exceptionStack(ex);
/*     */ 
/*     */ 
/*     */         
/* 115 */         return new Image(ImageManager.loadTexture_RGB888("game/rulersRandom/rulersImages/" + CFG.getRescouresPath_Short() + "0/0.png"), Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge);
/*     */       } 
/* 117 */     } catch (Exception ex) {
/* 118 */       return new Image(ImageManager.loadTexture_RGB888("game/rulersRandom/rulersImages/" + CFG.getRescouresPath_Short() + "0/0.png"), Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/* 124 */   public static List<List<String>> defaultRandomNames = new ArrayList<>();
/*     */   
/* 126 */   public static List<Integer> NUM_OF_RANDOM_RULERS = new ArrayList<>();
/* 127 */   public static List<Integer> nextRulerIMG = new ArrayList<>();
/*     */   
/* 129 */   public static List<Integer> NUM_OF_RANDOM_RULERS_2 = new ArrayList<>();
/* 130 */   public static List<Integer> nextRulerIMG_2 = new ArrayList<>();
/*     */   
/* 132 */   public static List<String> groups = new ArrayList<>();
/* 133 */   public static int iGroupsSize = 0;
/*     */   
/*     */   public static final void initRandomRulers() {
/* 136 */     int numOfGroups = 0;
/*     */     
/*     */     try {
/* 139 */       FileHandle tempFileT = FileManager.loadFile("game/groups/civsGroups.txt");
/* 140 */       String[] tText = tempFileT.readString().split(";");
/*     */       
/* 142 */       numOfGroups = tText.length;
/*     */       
/* 144 */       for (int j = 0; j < numOfGroups; j++) {
/* 145 */         groups.add(tText[j]);
/*     */       }
/*     */       
/* 148 */       iGroupsSize = groups.size();
/* 149 */     } catch (GdxRuntimeException ex) {
/* 150 */       CFG.exceptionStack((Throwable)ex);
/*     */     } 
/*     */     
/*     */     int i;
/* 154 */     for (i = 0; i < iGroupsSize; i++) {
/* 155 */       FileHandle tempFileT = FileManager.loadFile("game/rulersRandom/" + (String)groups.get(i) + ".txt");
/* 156 */       String[] tNames = tempFileT.readString().split(";");
/*     */       
/* 158 */       List<String> tLNames = new ArrayList<>();
/*     */       
/* 160 */       for (int j = 0, jSize = tNames.length; j < jSize; j++) {
/* 161 */         tLNames.add(tNames[j]);
/*     */       }
/*     */       
/* 164 */       defaultRandomNames.add(tLNames);
/*     */     } 
/*     */ 
/*     */     
/*     */     try {
/* 169 */       for (i = 0; i < iGroupsSize; i++) {
/* 170 */         FileHandle tempFileT2 = FileManager.loadFile("game/rulersRandom/rulersImages/" + CFG.getRescouresPath_Short() + i + "/numOfImages.txt");
/* 171 */         NUM_OF_RANDOM_RULERS.add(Integer.valueOf(Integer.parseInt(tempFileT2.readString())));
/*     */       } 
/*     */       int iSize;
/* 174 */       for (i = 0, iSize = NUM_OF_RANDOM_RULERS.size(); i < iSize; i++) {
/* 175 */         nextRulerIMG.add(Integer.valueOf(Game.oR.nextInt(((Integer)NUM_OF_RANDOM_RULERS.get(i)).intValue())));
/*     */       }
/* 177 */     } catch (GdxRuntimeException ex) {
/* 178 */       CFG.exceptionStack((Throwable)ex);
/*     */     } 
/*     */     
/*     */     try {
/* 182 */       for (i = 0; i < iGroupsSize; i++) {
/* 183 */         FileHandle tempFileT2 = FileManager.loadFile("game/rulersRandom/rulersImages2/" + CFG.getRescouresPath_Short() + i + "/numOfImages.txt");
/* 184 */         NUM_OF_RANDOM_RULERS_2.add(Integer.valueOf(Integer.parseInt(tempFileT2.readString())));
/*     */       } 
/*     */       int iSize;
/* 187 */       for (i = 0, iSize = NUM_OF_RANDOM_RULERS_2.size(); i < iSize; i++) {
/* 188 */         nextRulerIMG_2.add(Integer.valueOf(Game.oR.nextInt(((Integer)NUM_OF_RANDOM_RULERS_2.get(i)).intValue())));
/*     */       }
/* 190 */     } catch (GdxRuntimeException ex) {
/* 191 */       CFG.exceptionStack((Throwable)ex);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public static class ConfigRulersData
/*     */   {
/*     */     public String Age_of_History;
/*     */     
/*     */     public ArrayList Rulers;
/*     */   }
/*     */ 
/*     */   
/*     */   public static class Rulers
/*     */   {
/*     */     public String Name;
/*     */     
/*     */     public String ImageID;
/*     */     public int BornDay;
/*     */     public int BornMonth;
/*     */     public int BornYear;
/*     */     public int ReignYear;
/*     */   }
/*     */   
/*     */   public static final void loadRulers(int startID, int endID) {
/* 216 */     for (int i = startID; i < endID; i++) {
/*     */       try {
/* 218 */         loadRuler(i, Game.getCiv(i).getCivTag(), false);
/* 219 */       } catch (Exception ex) {
/* 220 */         CFG.exceptionStack(ex);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static final boolean characterDies(int iCivID, int iBornYear) {
/* 228 */     int chanceID = Math.max(0, Math.min(10, (Game_Calendar.currentYear - iBornYear - (Game.getCiv(iCivID)).civBonuses.AllCharactersLifeExpectancy - ((Game_Ages.Data_Ages)Game.gameAges.lAges.get(Game_Calendar.CURRENT_AGEID)).CHARACTERS_EXTRA_LIFE_EXPECTANCY) / 10 / Game.gameAges.getAge_TurnDays(Game_Calendar.CURRENT_AGEID)));
/*     */     
/* 230 */     if (Game.oR.nextInt(10000) < GameValues.advisors.CHANCE_OF_DEATH[chanceID] + (GameValues.advisors.CHANCE_OF_DEATH[chanceID + 1] - GameValues.advisors.CHANCE_OF_DEATH[chanceID]) * ((Game_Calendar.currentYear - iBornYear) % 10) / 10.0F) {
/* 231 */       return true;
/*     */     }
/*     */     
/* 234 */     return false;
/*     */   }
/*     */   
/*     */   public static final void update_ChanceOfDeathOfRuler(int iCivID) {
/*     */     try {
/* 239 */       if (characterDies(iCivID, (Game.getCiv(iCivID)).ruler.BornYear)) {
/* 240 */         deathOfRuler(iCivID);
/*     */       }
/* 242 */     } catch (Exception ex) {
/* 243 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static final void deathOfRuler(int iCivID) {
/* 250 */     HappinessLeaderDeath.apply(SYNTHETIC_LOCAL_VARIABLE_0); if (SYNTHETIC_LOCAL_VARIABLE_0 == Game.player.iCivID) {
/* 251 */       Game.player.addNotification(new Notification(Notification.Notification_Type.LEADER_DIED, Game.lang.get("DeathOfALeader") + ": " + (Game.getCiv(SYNTHETIC_LOCAL_VARIABLE_0)).ruler.Name, Images.council, Game_Calendar.TURN_ID, Notification.Notification_BG.RED, Game.player.iCivID));
/*     */ 
/*     */       
/* 254 */       InGame_Info.iCivID = Game.player.iCivID;
/* 255 */       InGame_Info.iCivID2 = 0;
/*     */       
/* 257 */       Game.menuManager.rebuildInGame_Info(Game.lang.get("DeathOfALeader"), (Game.getCiv(SYNTHETIC_LOCAL_VARIABLE_0)).ruler.Name);
/* 258 */       InGame_Info.imgID = Images.infoCrown;
/*     */       
/* 260 */       Game.addSimpleTask(new Game.SimpleTask("rebuildCourt")
/*     */           {
/*     */             public void update() {
/* 263 */               if (Game.menuManager.getVisibleInGame_Court() && InGame_CourtOptions.iActiveID == InGame_CourtOptions2.idCourt) {
/* 264 */                 Game.menuManager.rebuildInGame_CourtSavePos();
/* 265 */                 Game.menuManager.setVisibleInGame_Court(true);
/* 266 */                 InGame_Court.lTime = 0L;
/*     */               } 
/*     */             }
/*     */           });
/*     */     } 
/*     */     
/* 272 */     for (int i = 0; i < (Game.getCiv(SYNTHETIC_LOCAL_VARIABLE_0)).inAllianceSize; i++) {
/* 273 */       if (((Alliance)Game.alliancesSpecial.get(((Integer)(Game.getCiv(SYNTHETIC_LOCAL_VARIABLE_0)).inAlliance.get(i)).intValue())).iLeaderCivID == SYNTHETIC_LOCAL_VARIABLE_0 && 
/* 274 */         ((Alliance)Game.alliancesSpecial.get(((Integer)(Game.getCiv(SYNTHETIC_LOCAL_VARIABLE_0)).inAlliance.get(i)).intValue())).typeOfAlliance == 0) {
/* 275 */         ((Alliance)Game.alliancesSpecial.get(((Integer)(Game.getCiv(SYNTHETIC_LOCAL_VARIABLE_0)).inAlliance.get(i)).intValue())).elections();
/*     */       }
/*     */     } 
/*     */ 
/*     */     
/* 280 */     Game.addSimpleTask(new Game.SimpleTask("deathOfRuler" + SYNTHETIC_LOCAL_VARIABLE_0, SYNTHETIC_LOCAL_VARIABLE_0)
/*     */         {
/*     */           public void update() {
/* 283 */             (Game.getCiv(this.id)).ruler.updateCivBonuses(this.id, -1);
/* 284 */             RulersManager.loadRuler(this.id, Game.getCiv(this.id).getCivTag(), true);
/*     */           }
/*     */         });
/*     */   }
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
/*     */   public static final void loadRuler(int iCivID, String sCivTAG, boolean random) {
/*     */     // Byte code:
/*     */     //   0: iload_2
/*     */     //   1: ifne -> 704
/*     */     //   4: aconst_null
/*     */     //   5: astore_3
/*     */     //   6: new java/lang/StringBuilder
/*     */     //   9: dup
/*     */     //   10: invokespecial <init> : ()V
/*     */     //   13: ldc_w 'game/rulers/'
/*     */     //   16: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
/*     */     //   19: aload_1
/*     */     //   20: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
/*     */     //   23: ldc_w '.json'
/*     */     //   26: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
/*     */     //   29: invokevirtual toString : ()Ljava/lang/String;
/*     */     //   32: invokestatic loadFile : (Ljava/lang/String;)Lcom/badlogic/gdx/files/FileHandle;
/*     */     //   35: invokevirtual exists : ()Z
/*     */     //   38: ifeq -> 74
/*     */     //   41: new java/lang/StringBuilder
/*     */     //   44: dup
/*     */     //   45: invokespecial <init> : ()V
/*     */     //   48: ldc_w 'game/rulers/'
/*     */     //   51: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
/*     */     //   54: aload_1
/*     */     //   55: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
/*     */     //   58: ldc_w '.json'
/*     */     //   61: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
/*     */     //   64: invokevirtual toString : ()Ljava/lang/String;
/*     */     //   67: invokestatic loadFile : (Ljava/lang/String;)Lcom/badlogic/gdx/files/FileHandle;
/*     */     //   70: astore_3
/*     */     //   71: goto -> 304
/*     */     //   74: new java/lang/StringBuilder
/*     */     //   77: dup
/*     */     //   78: invokespecial <init> : ()V
/*     */     //   81: ldc_w 'game/rulers/'
/*     */     //   84: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
/*     */     //   87: iload_0
/*     */     //   88: invokestatic getCiv : (I)Laoc/kingdoms/lukasz/map/civilization/Civilization;
/*     */     //   91: getfield realTag : Ljava/lang/String;
/*     */     //   94: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
/*     */     //   97: ldc_w '.json'
/*     */     //   100: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
/*     */     //   103: invokevirtual toString : ()Ljava/lang/String;
/*     */     //   106: invokestatic loadFile : (Ljava/lang/String;)Lcom/badlogic/gdx/files/FileHandle;
/*     */     //   109: invokevirtual exists : ()Z
/*     */     //   112: ifeq -> 154
/*     */     //   115: new java/lang/StringBuilder
/*     */     //   118: dup
/*     */     //   119: invokespecial <init> : ()V
/*     */     //   122: ldc_w 'game/rulers/'
/*     */     //   125: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
/*     */     //   128: iload_0
/*     */     //   129: invokestatic getCiv : (I)Laoc/kingdoms/lukasz/map/civilization/Civilization;
/*     */     //   132: getfield realTag : Ljava/lang/String;
/*     */     //   135: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
/*     */     //   138: ldc_w '.json'
/*     */     //   141: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
/*     */     //   144: invokevirtual toString : ()Ljava/lang/String;
/*     */     //   147: invokestatic loadFile : (Ljava/lang/String;)Lcom/badlogic/gdx/files/FileHandle;
/*     */     //   150: astore_3
/*     */     //   151: goto -> 304
/*     */     //   154: new java/lang/StringBuilder
/*     */     //   157: dup
/*     */     //   158: invokespecial <init> : ()V
/*     */     //   161: ldc_w 'game/rulers/link/'
/*     */     //   164: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
/*     */     //   167: iload_0
/*     */     //   168: invokestatic getCiv : (I)Laoc/kingdoms/lukasz/map/civilization/Civilization;
/*     */     //   171: getfield realTag : Ljava/lang/String;
/*     */     //   174: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
/*     */     //   177: ldc '.txt'
/*     */     //   179: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
/*     */     //   182: invokevirtual toString : ()Ljava/lang/String;
/*     */     //   185: invokestatic loadFile : (Ljava/lang/String;)Lcom/badlogic/gdx/files/FileHandle;
/*     */     //   188: invokevirtual exists : ()Z
/*     */     //   191: ifeq -> 304
/*     */     //   194: new java/lang/StringBuilder
/*     */     //   197: dup
/*     */     //   198: invokespecial <init> : ()V
/*     */     //   201: ldc_w 'game/rulers/link/'
/*     */     //   204: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
/*     */     //   207: iload_0
/*     */     //   208: invokestatic getCiv : (I)Laoc/kingdoms/lukasz/map/civilization/Civilization;
/*     */     //   211: getfield realTag : Ljava/lang/String;
/*     */     //   214: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
/*     */     //   217: ldc '.txt'
/*     */     //   219: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
/*     */     //   222: invokevirtual toString : ()Ljava/lang/String;
/*     */     //   225: invokestatic loadFile : (Ljava/lang/String;)Lcom/badlogic/gdx/files/FileHandle;
/*     */     //   228: astore #4
/*     */     //   230: aload #4
/*     */     //   232: invokevirtual readString : ()Ljava/lang/String;
/*     */     //   235: astore #5
/*     */     //   237: new java/lang/StringBuilder
/*     */     //   240: dup
/*     */     //   241: invokespecial <init> : ()V
/*     */     //   244: ldc_w 'game/rulers/'
/*     */     //   247: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
/*     */     //   250: aload #5
/*     */     //   252: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
/*     */     //   255: ldc_w '.json'
/*     */     //   258: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
/*     */     //   261: invokevirtual toString : ()Ljava/lang/String;
/*     */     //   264: invokestatic loadFile : (Ljava/lang/String;)Lcom/badlogic/gdx/files/FileHandle;
/*     */     //   267: invokevirtual exists : ()Z
/*     */     //   270: ifeq -> 304
/*     */     //   273: new java/lang/StringBuilder
/*     */     //   276: dup
/*     */     //   277: invokespecial <init> : ()V
/*     */     //   280: ldc_w 'game/rulers/'
/*     */     //   283: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
/*     */     //   286: aload #5
/*     */     //   288: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
/*     */     //   291: ldc_w '.json'
/*     */     //   294: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
/*     */     //   297: invokevirtual toString : ()Ljava/lang/String;
/*     */     //   300: invokestatic loadFile : (Ljava/lang/String;)Lcom/badlogic/gdx/files/FileHandle;
/*     */     //   303: astore_3
/*     */     //   304: aload_3
/*     */     //   305: ifnull -> 704
/*     */     //   308: aload_3
/*     */     //   309: invokevirtual readString : ()Ljava/lang/String;
/*     */     //   312: astore #4
/*     */     //   314: new com/badlogic/gdx/utils/Json
/*     */     //   317: dup
/*     */     //   318: invokespecial <init> : ()V
/*     */     //   321: astore #5
/*     */     //   323: aload #5
/*     */     //   325: ldc_w aoc/kingdoms/lukasz/map/RulersManager$ConfigRulersData
/*     */     //   328: ldc_w 'Rulers'
/*     */     //   331: ldc_w aoc/kingdoms/lukasz/map/RulersManager$Rulers
/*     */     //   334: invokevirtual setElementType : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)V
/*     */     //   337: aload #5
/*     */     //   339: ldc_w aoc/kingdoms/lukasz/map/RulersManager$ConfigRulersData
/*     */     //   342: aload #4
/*     */     //   344: invokevirtual fromJson : (Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Object;
/*     */     //   347: checkcast aoc/kingdoms/lukasz/map/RulersManager$ConfigRulersData
/*     */     //   350: astore #6
/*     */     //   352: new java/util/ArrayList
/*     */     //   355: dup
/*     */     //   356: invokespecial <init> : ()V
/*     */     //   359: astore #7
/*     */     //   361: iconst_0
/*     */     //   362: istore #8
/*     */     //   364: aload #6
/*     */     //   366: getfield Rulers : Ljava/util/ArrayList;
/*     */     //   369: invokevirtual iterator : ()Ljava/util/Iterator;
/*     */     //   372: astore #9
/*     */     //   374: aload #9
/*     */     //   376: invokeinterface hasNext : ()Z
/*     */     //   381: ifeq -> 412
/*     */     //   384: aload #9
/*     */     //   386: invokeinterface next : ()Ljava/lang/Object;
/*     */     //   391: astore #10
/*     */     //   393: aload #7
/*     */     //   395: aload #10
/*     */     //   397: checkcast aoc/kingdoms/lukasz/map/RulersManager$Rulers
/*     */     //   400: invokeinterface add : (Ljava/lang/Object;)Z
/*     */     //   405: pop
/*     */     //   406: iinc #8, 1
/*     */     //   409: goto -> 374
/*     */     //   412: aload #7
/*     */     //   414: invokeinterface isEmpty : ()Z
/*     */     //   419: ifne -> 704
/*     */     //   422: iconst_0
/*     */     //   423: istore #9
/*     */     //   425: aload #7
/*     */     //   427: iload #9
/*     */     //   429: invokeinterface get : (I)Ljava/lang/Object;
/*     */     //   434: checkcast aoc/kingdoms/lukasz/map/RulersManager$Rulers
/*     */     //   437: getfield ReignYear : I
/*     */     //   440: getstatic aoc/kingdoms/lukasz/jakowski/Game_Calendar.currentYear : I
/*     */     //   443: if_icmpge -> 491
/*     */     //   446: iload #8
/*     */     //   448: iconst_1
/*     */     //   449: isub
/*     */     //   450: istore #10
/*     */     //   452: iload #10
/*     */     //   454: ifle -> 491
/*     */     //   457: aload #7
/*     */     //   459: iload #10
/*     */     //   461: invokeinterface get : (I)Ljava/lang/Object;
/*     */     //   466: checkcast aoc/kingdoms/lukasz/map/RulersManager$Rulers
/*     */     //   469: getfield ReignYear : I
/*     */     //   472: getstatic aoc/kingdoms/lukasz/jakowski/Game_Calendar.currentYear : I
/*     */     //   475: if_icmpgt -> 485
/*     */     //   478: iload #10
/*     */     //   480: istore #9
/*     */     //   482: goto -> 491
/*     */     //   485: iinc #10, -1
/*     */     //   488: goto -> 452
/*     */     //   491: aload #7
/*     */     //   493: iload #9
/*     */     //   495: invokeinterface get : (I)Ljava/lang/Object;
/*     */     //   500: checkcast aoc/kingdoms/lukasz/map/RulersManager$Rulers
/*     */     //   503: getfield ReignYear : I
/*     */     //   506: getstatic aoc/kingdoms/lukasz/jakowski/Game_Calendar.currentYear : I
/*     */     //   509: if_icmpgt -> 694
/*     */     //   512: aload #7
/*     */     //   514: iload #9
/*     */     //   516: invokeinterface get : (I)Ljava/lang/Object;
/*     */     //   521: checkcast aoc/kingdoms/lukasz/map/RulersManager$Rulers
/*     */     //   524: getfield BornYear : I
/*     */     //   527: getstatic aoc/kingdoms/lukasz/jakowski/Game_Calendar.currentYear : I
/*     */     //   530: bipush #96
/*     */     //   532: isub
/*     */     //   533: if_icmple -> 694
/*     */     //   536: aload #7
/*     */     //   538: iload #9
/*     */     //   540: invokeinterface get : (I)Ljava/lang/Object;
/*     */     //   545: checkcast aoc/kingdoms/lukasz/map/RulersManager$Rulers
/*     */     //   548: getfield BornYear : I
/*     */     //   551: getstatic aoc/kingdoms/lukasz/jakowski/Game_Calendar.currentYear : I
/*     */     //   554: if_icmpge -> 694
/*     */     //   557: iload_0
/*     */     //   558: invokestatic getCiv : (I)Laoc/kingdoms/lukasz/map/civilization/Civilization;
/*     */     //   561: new aoc/kingdoms/lukasz/map/Ruler
/*     */     //   564: dup
/*     */     //   565: iload_0
/*     */     //   566: aload #7
/*     */     //   568: iload #9
/*     */     //   570: invokeinterface get : (I)Ljava/lang/Object;
/*     */     //   575: checkcast aoc/kingdoms/lukasz/map/RulersManager$Rulers
/*     */     //   578: getfield Name : Ljava/lang/String;
/*     */     //   581: new java/lang/StringBuilder
/*     */     //   584: dup
/*     */     //   585: invokespecial <init> : ()V
/*     */     //   588: ldc_w ''
/*     */     //   591: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
/*     */     //   594: aload #7
/*     */     //   596: iload #9
/*     */     //   598: invokeinterface get : (I)Ljava/lang/Object;
/*     */     //   603: checkcast aoc/kingdoms/lukasz/map/RulersManager$Rulers
/*     */     //   606: getfield ImageID : Ljava/lang/String;
/*     */     //   609: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
/*     */     //   612: invokevirtual toString : ()Ljava/lang/String;
/*     */     //   615: aload #7
/*     */     //   617: iload #9
/*     */     //   619: invokeinterface get : (I)Ljava/lang/Object;
/*     */     //   624: checkcast aoc/kingdoms/lukasz/map/RulersManager$Rulers
/*     */     //   627: getfield BornDay : I
/*     */     //   630: aload #7
/*     */     //   632: iload #9
/*     */     //   634: invokeinterface get : (I)Ljava/lang/Object;
/*     */     //   639: checkcast aoc/kingdoms/lukasz/map/RulersManager$Rulers
/*     */     //   642: getfield BornMonth : I
/*     */     //   645: aload #7
/*     */     //   647: iload #9
/*     */     //   649: invokeinterface get : (I)Ljava/lang/Object;
/*     */     //   654: checkcast aoc/kingdoms/lukasz/map/RulersManager$Rulers
/*     */     //   657: getfield BornYear : I
/*     */     //   660: aload #7
/*     */     //   662: iload #9
/*     */     //   664: invokeinterface get : (I)Ljava/lang/Object;
/*     */     //   669: checkcast aoc/kingdoms/lukasz/map/RulersManager$Rulers
/*     */     //   672: getfield ReignYear : I
/*     */     //   675: iconst_0
/*     */     //   676: iconst_0
/*     */     //   677: invokespecial <init> : (ILjava/lang/String;Ljava/lang/String;IIIIZZ)V
/*     */     //   680: putfield ruler : Laoc/kingdoms/lukasz/map/Ruler;
/*     */     //   683: aload #7
/*     */     //   685: invokeinterface clear : ()V
/*     */     //   690: aconst_null
/*     */     //   691: astore #7
/*     */     //   693: return
/*     */     //   694: aload #7
/*     */     //   696: invokeinterface clear : ()V
/*     */     //   701: aconst_null
/*     */     //   702: astore #7
/*     */     //   704: goto -> 741
/*     */     //   707: astore_3
/*     */     //   708: new java/lang/StringBuilder
/*     */     //   711: dup
/*     */     //   712: invokespecial <init> : ()V
/*     */     //   715: ldc_w 'ERROR, CIV TAG: '
/*     */     //   718: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
/*     */     //   721: iload_0
/*     */     //   722: invokestatic getCiv : (I)Laoc/kingdoms/lukasz/map/civilization/Civilization;
/*     */     //   725: invokevirtual getCivTag : ()Ljava/lang/String;
/*     */     //   728: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
/*     */     //   731: invokevirtual toString : ()Ljava/lang/String;
/*     */     //   734: invokestatic LOG : (Ljava/lang/String;)V
/*     */     //   737: aload_3
/*     */     //   738: invokestatic exceptionStack : (Ljava/lang/Throwable;)V
/*     */     //   741: getstatic aoc/kingdoms/lukasz/jakowski/Game.oR : Ljava/util/Random;
/*     */     //   744: bipush #12
/*     */     //   746: invokevirtual nextInt : (I)I
/*     */     //   749: istore_3
/*     */     //   750: getstatic aoc/kingdoms/lukasz/jakowski/Game.ideologiesManager : Laoc/kingdoms/lukasz/map/IdeologiesManager;
/*     */     //   753: iload_0
/*     */     //   754: invokestatic getCiv : (I)Laoc/kingdoms/lukasz/map/civilization/Civilization;
/*     */     //   757: invokevirtual getIdeologyID : ()I
/*     */     //   760: invokevirtual getIdeology : (I)Laoc/kingdoms/lukasz/map/IdeologiesManager$Ideology;
/*     */     //   763: getfield KingsImages : Z
/*     */     //   766: ifne -> 792
/*     */     //   769: getstatic aoc/kingdoms/lukasz/jakowski/Game.gameAges : Laoc/kingdoms/lukasz/jakowski/Game_Ages;
/*     */     //   772: getfield lAges : Ljava/util/List;
/*     */     //   775: getstatic aoc/kingdoms/lukasz/jakowski/Game_Calendar.CURRENT_AGEID : I
/*     */     //   778: invokeinterface get : (I)Ljava/lang/Object;
/*     */     //   783: checkcast aoc/kingdoms/lukasz/jakowski/Game_Ages$Data_Ages
/*     */     //   786: getfield ENABLE_NON_KINGS_IMG : Z
/*     */     //   789: ifne -> 986
/*     */     //   792: getstatic aoc/kingdoms/lukasz/jakowski/Game.gameAges : Laoc/kingdoms/lukasz/jakowski/Game_Ages;
/*     */     //   795: getfield lAges : Ljava/util/List;
/*     */     //   798: getstatic aoc/kingdoms/lukasz/jakowski/Game_Calendar.CURRENT_AGEID : I
/*     */     //   801: invokeinterface get : (I)Ljava/lang/Object;
/*     */     //   806: checkcast aoc/kingdoms/lukasz/jakowski/Game_Ages$Data_Ages
/*     */     //   809: getfield FORCE_NON_KINGS_IMG : Z
/*     */     //   812: ifne -> 986
/*     */     //   815: iload_0
/*     */     //   816: invokestatic getCiv : (I)Laoc/kingdoms/lukasz/map/civilization/Civilization;
/*     */     //   819: new aoc/kingdoms/lukasz/map/Ruler
/*     */     //   822: dup
/*     */     //   823: iload_0
/*     */     //   824: iload_0
/*     */     //   825: aload_1
/*     */     //   826: invokestatic getRulerRandomName : (ILjava/lang/String;)Ljava/lang/String;
/*     */     //   829: new java/lang/StringBuilder
/*     */     //   832: dup
/*     */     //   833: invokespecial <init> : ()V
/*     */     //   836: ldc_w ''
/*     */     //   839: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
/*     */     //   842: getstatic aoc/kingdoms/lukasz/map/RulersManager.nextRulerIMG : Ljava/util/List;
/*     */     //   845: iload_0
/*     */     //   846: invokestatic getCiv : (I)Laoc/kingdoms/lukasz/map/civilization/Civilization;
/*     */     //   849: getfield iGroupID : I
/*     */     //   852: invokeinterface get : (I)Ljava/lang/Object;
/*     */     //   857: invokevirtual append : (Ljava/lang/Object;)Ljava/lang/StringBuilder;
/*     */     //   860: invokevirtual toString : ()Ljava/lang/String;
/*     */     //   863: getstatic aoc/kingdoms/lukasz/jakowski/Game.oR : Ljava/util/Random;
/*     */     //   866: iload_3
/*     */     //   867: invokestatic getNumOfDaysInMonth : (I)I
/*     */     //   870: invokevirtual nextInt : (I)I
/*     */     //   873: iload_3
/*     */     //   874: getstatic aoc/kingdoms/lukasz/jakowski/Game_Calendar.currentYear : I
/*     */     //   877: getstatic aoc/kingdoms/lukasz/jakowski/GameValues.court : Laoc/kingdoms/lukasz/jakowski/GameValues$GameValue_Court;
/*     */     //   880: getfield RULER_YEARS_OLD_MIN : I
/*     */     //   883: isub
/*     */     //   884: getstatic aoc/kingdoms/lukasz/jakowski/Game.oR : Ljava/util/Random;
/*     */     //   887: getstatic aoc/kingdoms/lukasz/jakowski/GameValues.court : Laoc/kingdoms/lukasz/jakowski/GameValues$GameValue_Court;
/*     */     //   890: getfield RULER_YEARS_OLD_RANDOM : I
/*     */     //   893: invokevirtual nextInt : (I)I
/*     */     //   896: isub
/*     */     //   897: getstatic aoc/kingdoms/lukasz/jakowski/Game_Calendar.currentYear : I
/*     */     //   900: iconst_1
/*     */     //   901: iconst_1
/*     */     //   902: invokespecial <init> : (ILjava/lang/String;Ljava/lang/String;IIIIZZ)V
/*     */     //   905: putfield ruler : Laoc/kingdoms/lukasz/map/Ruler;
/*     */     //   908: getstatic aoc/kingdoms/lukasz/map/RulersManager.nextRulerIMG : Ljava/util/List;
/*     */     //   911: iload_0
/*     */     //   912: invokestatic getCiv : (I)Laoc/kingdoms/lukasz/map/civilization/Civilization;
/*     */     //   915: getfield iGroupID : I
/*     */     //   918: invokeinterface get : (I)Ljava/lang/Object;
/*     */     //   923: checkcast java/lang/Integer
/*     */     //   926: invokevirtual intValue : ()I
/*     */     //   929: iconst_1
/*     */     //   930: iadd
/*     */     //   931: istore #4
/*     */     //   933: iload #4
/*     */     //   935: getstatic aoc/kingdoms/lukasz/map/RulersManager.NUM_OF_RANDOM_RULERS : Ljava/util/List;
/*     */     //   938: iload_0
/*     */     //   939: invokestatic getCiv : (I)Laoc/kingdoms/lukasz/map/civilization/Civilization;
/*     */     //   942: getfield iGroupID : I
/*     */     //   945: invokeinterface get : (I)Ljava/lang/Object;
/*     */     //   950: checkcast java/lang/Integer
/*     */     //   953: invokevirtual intValue : ()I
/*     */     //   956: if_icmplt -> 962
/*     */     //   959: iconst_0
/*     */     //   960: istore #4
/*     */     //   962: getstatic aoc/kingdoms/lukasz/map/RulersManager.nextRulerIMG : Ljava/util/List;
/*     */     //   965: iload_0
/*     */     //   966: invokestatic getCiv : (I)Laoc/kingdoms/lukasz/map/civilization/Civilization;
/*     */     //   969: getfield iGroupID : I
/*     */     //   972: iload #4
/*     */     //   974: invokestatic valueOf : (I)Ljava/lang/Integer;
/*     */     //   977: invokeinterface set : (ILjava/lang/Object;)Ljava/lang/Object;
/*     */     //   982: pop
/*     */     //   983: goto -> 1154
/*     */     //   986: iload_0
/*     */     //   987: invokestatic getCiv : (I)Laoc/kingdoms/lukasz/map/civilization/Civilization;
/*     */     //   990: new aoc/kingdoms/lukasz/map/Ruler
/*     */     //   993: dup
/*     */     //   994: iload_0
/*     */     //   995: iload_0
/*     */     //   996: aload_1
/*     */     //   997: invokestatic getRulerRandomName : (ILjava/lang/String;)Ljava/lang/String;
/*     */     //   1000: new java/lang/StringBuilder
/*     */     //   1003: dup
/*     */     //   1004: invokespecial <init> : ()V
/*     */     //   1007: ldc_w ''
/*     */     //   1010: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
/*     */     //   1013: getstatic aoc/kingdoms/lukasz/map/RulersManager.nextRulerIMG_2 : Ljava/util/List;
/*     */     //   1016: iload_0
/*     */     //   1017: invokestatic getCiv : (I)Laoc/kingdoms/lukasz/map/civilization/Civilization;
/*     */     //   1020: getfield iGroupID : I
/*     */     //   1023: invokeinterface get : (I)Ljava/lang/Object;
/*     */     //   1028: invokevirtual append : (Ljava/lang/Object;)Ljava/lang/StringBuilder;
/*     */     //   1031: invokevirtual toString : ()Ljava/lang/String;
/*     */     //   1034: getstatic aoc/kingdoms/lukasz/jakowski/Game.oR : Ljava/util/Random;
/*     */     //   1037: iload_3
/*     */     //   1038: invokestatic getNumOfDaysInMonth : (I)I
/*     */     //   1041: invokevirtual nextInt : (I)I
/*     */     //   1044: iload_3
/*     */     //   1045: getstatic aoc/kingdoms/lukasz/jakowski/Game_Calendar.currentYear : I
/*     */     //   1048: getstatic aoc/kingdoms/lukasz/jakowski/GameValues.court : Laoc/kingdoms/lukasz/jakowski/GameValues$GameValue_Court;
/*     */     //   1051: getfield RULER_YEARS_OLD_MIN : I
/*     */     //   1054: isub
/*     */     //   1055: getstatic aoc/kingdoms/lukasz/jakowski/Game.oR : Ljava/util/Random;
/*     */     //   1058: getstatic aoc/kingdoms/lukasz/jakowski/GameValues.court : Laoc/kingdoms/lukasz/jakowski/GameValues$GameValue_Court;
/*     */     //   1061: getfield RULER_YEARS_OLD_RANDOM : I
/*     */     //   1064: invokevirtual nextInt : (I)I
/*     */     //   1067: isub
/*     */     //   1068: getstatic aoc/kingdoms/lukasz/jakowski/Game_Calendar.currentYear : I
/*     */     //   1071: iconst_1
/*     */     //   1072: iconst_0
/*     */     //   1073: invokespecial <init> : (ILjava/lang/String;Ljava/lang/String;IIIIZZ)V
/*     */     //   1076: putfield ruler : Laoc/kingdoms/lukasz/map/Ruler;
/*     */     //   1079: getstatic aoc/kingdoms/lukasz/map/RulersManager.nextRulerIMG_2 : Ljava/util/List;
/*     */     //   1082: iload_0
/*     */     //   1083: invokestatic getCiv : (I)Laoc/kingdoms/lukasz/map/civilization/Civilization;
/*     */     //   1086: getfield iGroupID : I
/*     */     //   1089: invokeinterface get : (I)Ljava/lang/Object;
/*     */     //   1094: checkcast java/lang/Integer
/*     */     //   1097: invokevirtual intValue : ()I
/*     */     //   1100: iconst_1
/*     */     //   1101: iadd
/*     */     //   1102: istore #4
/*     */     //   1104: iload #4
/*     */     //   1106: getstatic aoc/kingdoms/lukasz/map/RulersManager.NUM_OF_RANDOM_RULERS_2 : Ljava/util/List;
/*     */     //   1109: iload_0
/*     */     //   1110: invokestatic getCiv : (I)Laoc/kingdoms/lukasz/map/civilization/Civilization;
/*     */     //   1113: getfield iGroupID : I
/*     */     //   1116: invokeinterface get : (I)Ljava/lang/Object;
/*     */     //   1121: checkcast java/lang/Integer
/*     */     //   1124: invokevirtual intValue : ()I
/*     */     //   1127: if_icmplt -> 1133
/*     */     //   1130: iconst_0
/*     */     //   1131: istore #4
/*     */     //   1133: getstatic aoc/kingdoms/lukasz/map/RulersManager.nextRulerIMG_2 : Ljava/util/List;
/*     */     //   1136: iload_0
/*     */     //   1137: invokestatic getCiv : (I)Laoc/kingdoms/lukasz/map/civilization/Civilization;
/*     */     //   1140: getfield iGroupID : I
/*     */     //   1143: iload #4
/*     */     //   1145: invokestatic valueOf : (I)Ljava/lang/Integer;
/*     */     //   1148: invokeinterface set : (ILjava/lang/Object;)Ljava/lang/Object;
/*     */     //   1153: pop
/*     */     //   1154: goto -> 1191
/*     */     //   1157: astore_3
/*     */     //   1158: new java/lang/StringBuilder
/*     */     //   1161: dup
/*     */     //   1162: invokespecial <init> : ()V
/*     */     //   1165: ldc_w 'ERROR, CIV TAG: '
/*     */     //   1168: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
/*     */     //   1171: iload_0
/*     */     //   1172: invokestatic getCiv : (I)Laoc/kingdoms/lukasz/map/civilization/Civilization;
/*     */     //   1175: invokevirtual getCivTag : ()Ljava/lang/String;
/*     */     //   1178: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
/*     */     //   1181: invokevirtual toString : ()Ljava/lang/String;
/*     */     //   1184: invokestatic LOG : (Ljava/lang/String;)V
/*     */     //   1187: aload_3
/*     */     //   1188: invokestatic exceptionStack : (Ljava/lang/Throwable;)V
/*     */     //   1191: return
/*     */     // Line number table:
/*     */     //   Java source line number -> byte code offset
/*     */     //   #294	-> 0
/*     */     //   #295	-> 4
/*     */     //   #297	-> 6
/*     */     //   #298	-> 41
/*     */     //   #300	-> 74
/*     */     //   #301	-> 115
/*     */     //   #303	-> 154
/*     */     //   #304	-> 194
/*     */     //   #305	-> 230
/*     */     //   #307	-> 237
/*     */     //   #308	-> 273
/*     */     //   #312	-> 304
/*     */     //   #313	-> 308
/*     */     //   #314	-> 314
/*     */     //   #316	-> 323
/*     */     //   #317	-> 337
/*     */     //   #319	-> 352
/*     */     //   #321	-> 361
/*     */     //   #323	-> 364
/*     */     //   #324	-> 393
/*     */     //   #325	-> 406
/*     */     //   #326	-> 409
/*     */     //   #328	-> 412
/*     */     //   #329	-> 422
/*     */     //   #331	-> 425
/*     */     //   #332	-> 446
/*     */     //   #333	-> 457
/*     */     //   #334	-> 478
/*     */     //   #335	-> 482
/*     */     //   #332	-> 485
/*     */     //   #342	-> 491
/*     */     //   #343	-> 557
/*     */     //   #345	-> 683
/*     */     //   #346	-> 690
/*     */     //   #348	-> 693
/*     */     //   #351	-> 694
/*     */     //   #352	-> 701
/*     */     //   #359	-> 704
/*     */     //   #356	-> 707
/*     */     //   #357	-> 708
/*     */     //   #358	-> 737
/*     */     //   #361	-> 741
/*     */     //   #364	-> 750
/*     */     //   #365	-> 815
/*     */     //   #366	-> 826
/*     */     //   #367	-> 846
/*     */     //   #369	-> 867
/*     */     //   #372	-> 908
/*     */     //   #374	-> 933
/*     */     //   #375	-> 959
/*     */     //   #378	-> 962
/*     */     //   #379	-> 983
/*     */     //   #381	-> 986
/*     */     //   #382	-> 997
/*     */     //   #383	-> 1017
/*     */     //   #385	-> 1038
/*     */     //   #388	-> 1079
/*     */     //   #390	-> 1104
/*     */     //   #391	-> 1130
/*     */     //   #394	-> 1133
/*     */     //   #399	-> 1154
/*     */     //   #396	-> 1157
/*     */     //   #397	-> 1158
/*     */     //   #398	-> 1187
/*     */     //   #400	-> 1191
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   230	74	4	tempFileT	Lcom/badlogic/gdx/files/FileHandle;
/*     */     //   237	67	5	tempFileName	Ljava/lang/String;
/*     */     //   393	16	10	e	Ljava/lang/Object;
/*     */     //   452	39	10	i	I
/*     */     //   425	279	9	bestID	I
/*     */     //   314	390	4	fileContent	Ljava/lang/String;
/*     */     //   323	381	5	json	Lcom/badlogic/gdx/utils/Json;
/*     */     //   352	352	6	data	Laoc/kingdoms/lukasz/map/RulersManager$ConfigRulersData;
/*     */     //   361	343	7	tempRulers	Ljava/util/List;
/*     */     //   364	340	8	tRulersSize	I
/*     */     //   6	698	3	fileList	Lcom/badlogic/gdx/files/FileHandle;
/*     */     //   708	33	3	ex	Ljava/lang/Exception;
/*     */     //   933	50	4	nextIMG	I
/*     */     //   1104	50	4	nextIMG	I
/*     */     //   750	404	3	nMonth	I
/*     */     //   1158	33	3	ex	Ljava/lang/Exception;
/*     */     //   0	1192	0	iCivID	I
/*     */     //   0	1192	1	sCivTAG	Ljava/lang/String;
/*     */     //   0	1192	2	random	Z
/*     */     // Local variable type table:
/*     */     //   start	length	slot	name	signature
/*     */     //   361	343	7	tempRulers	Ljava/util/List<Laoc/kingdoms/lukasz/map/RulersManager$Rulers;>;
/*     */     // Exception table:
/*     */     //   from	to	target	type
/*     */     //   0	693	707	java/lang/Exception
/*     */     //   0	693	1157	java/lang/Exception
/*     */     //   694	704	707	java/lang/Exception
/*     */     //   694	1154	1157	java/lang/Exception
/*     */   }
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
/*     */   public static String getRulerRandomName(int iCivID, String sCivTAG) {
/* 403 */     sCivTAG = (Game.getCiv(iCivID)).realTag;
/*     */     
/* 405 */     if ((Game.ideologiesManager.getIdeology(Game.getCiv(iCivID).getIdeologyID())).RulerRoman) {
/* 406 */       if (FileManager.loadFile("game/rulersRandom/" + sCivTAG + ".txt").exists()) {
/* 407 */         FileHandle fileList = FileManager.loadFile("game/rulersRandom/" + sCivTAG + ".txt");
/*     */         
/* 409 */         String[] tSplit = fileList.readString().split(";");
/*     */         
/* 411 */         if (tSplit.length > 0) {
/* 412 */           return tSplit[Game.oR.nextInt(tSplit.length)] + " " + RomanNumber.getRoman(1 + Game.oR.nextInt(Math.max(1, GameValues.court.RULER_ROMAN_NUMBER_MAX_RANDOM)));
/*     */         }
/*     */       } else {
/*     */         
/* 416 */         FileHandle fileList = FileManager.loadFile("game/rulersRandom/link/" + sCivTAG + ".txt");
/* 417 */         sCivTAG = fileList.readString();
/*     */         
/* 419 */         if (FileManager.loadFile("game/rulersRandom/link/" + sCivTAG + ".txt").exists() && FileManager.loadFile("game/rulersRandom/" + sCivTAG + ".txt").exists()) {
/* 420 */           FileHandle fileList2 = FileManager.loadFile("game/rulersRandom/" + sCivTAG + ".txt");
/*     */           
/* 422 */           String[] tSplit = fileList2.readString().split(";");
/*     */           
/* 424 */           if (tSplit.length > 0) {
/* 425 */             return tSplit[Game.oR.nextInt(tSplit.length)] + " " + RomanNumber.getRoman(1 + Game.oR.nextInt(Math.max(1, GameValues.court.RULER_ROMAN_NUMBER_MAX_RANDOM)));
/*     */           }
/*     */         } 
/*     */       } 
/*     */       
/* 430 */       return Game.generalManager.getGeneralRandomName(iCivID) + " " + RomanNumber.getRoman(1 + Game.oR.nextInt(9));
/*     */     } 
/*     */ 
/*     */     
/* 434 */     return Game.generalManager.getGeneralRandomName(iCivID) + " " + Game.generalManager.getGeneralRandomSurname(iCivID);
/*     */   }
/*     */ }


/* Location:              C:\Users\User\Desktop\privateleague\test74_multiplayer_ready_meeting_gold_20260612.jar!\aoc\kingdoms\lukasz\map\RulersManager.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */