/*     */ package aoc.kingdoms.lukasz.menusScenarioEditor;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.FileManager;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Keyboard;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.map.civilization.CivilizationRegionsManager;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonMain;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonMainDescripted;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonMainReverse;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ColorTitle;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Line;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle;
/*     */ import aoc.kingdoms.lukasz.menus.Dialog;
/*     */ import aoc.kingdoms.lukasz.menusEditor.GameCivs;
/*     */ import aoc.kingdoms.lukasz.textures.Image;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.Texture;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import com.badlogic.gdx.utils.GdxRuntimeException;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ScenarioCivilizationsList
/*     */   extends Menu
/*     */ {
/*     */   private String sCivsTag;
/*     */   private List<String> lCivsTags;
/*     */   private List<Image> lFlags;
/*     */   private List<Integer> lLoadedFlags_TagsIDs;
/*     */   
/*     */   public ScenarioCivilizationsList() {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: invokespecial <init> : ()V
/*     */     //   4: aload_0
/*     */     //   5: ldc ''
/*     */     //   7: putfield sCivsTag : Ljava/lang/String;
/*     */     //   10: aload_0
/*     */     //   11: aconst_null
/*     */     //   12: putfield lCivsTags : Ljava/util/List;
/*     */     //   15: aload_0
/*     */     //   16: new java/util/ArrayList
/*     */     //   19: dup
/*     */     //   20: invokespecial <init> : ()V
/*     */     //   23: putfield lFlags : Ljava/util/List;
/*     */     //   26: aload_0
/*     */     //   27: new java/util/ArrayList
/*     */     //   30: dup
/*     */     //   31: invokespecial <init> : ()V
/*     */     //   34: putfield lLoadedFlags_TagsIDs : Ljava/util/List;
/*     */     //   37: new java/util/ArrayList
/*     */     //   40: dup
/*     */     //   41: invokespecial <init> : ()V
/*     */     //   44: astore_1
/*     */     //   45: getstatic aoc/kingdoms/lukasz/jakowski/CFG.PADDING : I
/*     */     //   48: iconst_2
/*     */     //   49: imul
/*     */     //   50: istore_2
/*     */     //   51: getstatic aoc/kingdoms/lukasz/jakowski/CFG.BUTTON_HEIGHT : I
/*     */     //   54: getstatic aoc/kingdoms/lukasz/jakowski/CFG.BUTTON_HEIGHT : I
/*     */     //   57: iconst_2
/*     */     //   58: idiv
/*     */     //   59: iadd
/*     */     //   60: istore_3
/*     */     //   61: getstatic aoc/kingdoms/lukasz/jakowski/CFG.GAME_WIDTH : I
/*     */     //   64: getstatic aoc/kingdoms/lukasz/jakowski/CFG.LEFT_MENU_WIDTH : I
/*     */     //   67: isub
/*     */     //   68: getstatic aoc/kingdoms/lukasz/jakowski/CFG.PADDING : I
/*     */     //   71: iconst_4
/*     */     //   72: imul
/*     */     //   73: isub
/*     */     //   74: istore #4
/*     */     //   76: getstatic aoc/kingdoms/lukasz/jakowski/CFG.BUTTON_HEIGHT : I
/*     */     //   79: getstatic aoc/kingdoms/lukasz/jakowski/CFG.PADDING : I
/*     */     //   82: bipush #6
/*     */     //   84: imul
/*     */     //   85: iadd
/*     */     //   86: istore #5
/*     */     //   88: getstatic aoc/kingdoms/lukasz/jakowski/CFG.PADDING : I
/*     */     //   91: istore #6
/*     */     //   93: iload #6
/*     */     //   95: istore #7
/*     */     //   97: getstatic aoc/kingdoms/lukasz/jakowski/CFG.PADDING : I
/*     */     //   100: iconst_4
/*     */     //   101: imul
/*     */     //   102: istore #8
/*     */     //   104: aload_0
/*     */     //   105: new java/util/ArrayList
/*     */     //   108: dup
/*     */     //   109: invokespecial <init> : ()V
/*     */     //   112: putfield lCivsTags : Ljava/util/List;
/*     */     //   115: getstatic aoc/kingdoms/lukasz/jakowski/Game.iActiveProvince : I
/*     */     //   118: iflt -> 473
/*     */     //   121: getstatic aoc/kingdoms/lukasz/jakowski/Game.iActiveProvince : I
/*     */     //   124: invokestatic getProvince : (I)Laoc/kingdoms/lukasz/map/province/Province;
/*     */     //   127: invokevirtual getCivID : ()I
/*     */     //   130: ifle -> 473
/*     */     //   133: getstatic aoc/kingdoms/lukasz/jakowski/Game.iActiveProvince : I
/*     */     //   136: invokestatic getProvince : (I)Laoc/kingdoms/lukasz/map/province/Province;
/*     */     //   139: invokevirtual getCivID : ()I
/*     */     //   142: invokestatic getCiv : (I)Laoc/kingdoms/lukasz/map/civilization/Civilization;
/*     */     //   145: invokevirtual getCapitalProvinceID : ()I
/*     */     //   148: getstatic aoc/kingdoms/lukasz/jakowski/Game.iActiveProvince : I
/*     */     //   151: if_icmpne -> 473
/*     */     //   154: iconst_0
/*     */     //   155: putstatic aoc/kingdoms/lukasz/menusScenarioEditor/ScenarioCivilizations.listOfAllCivs : Z
/*     */     //   158: aload_0
/*     */     //   159: getstatic aoc/kingdoms/lukasz/jakowski/Game.ideologiesManager : Laoc/kingdoms/lukasz/map/IdeologiesManager;
/*     */     //   162: getstatic aoc/kingdoms/lukasz/jakowski/Game.iActiveProvince : I
/*     */     //   165: invokestatic getProvince : (I)Laoc/kingdoms/lukasz/map/province/Province;
/*     */     //   168: invokevirtual getCivID : ()I
/*     */     //   171: invokestatic getCiv : (I)Laoc/kingdoms/lukasz/map/civilization/Civilization;
/*     */     //   174: invokevirtual getCivTag : ()Ljava/lang/String;
/*     */     //   177: invokevirtual getRealTag : (Ljava/lang/String;)Ljava/lang/String;
/*     */     //   180: putfield sCivsTag : Ljava/lang/String;
/*     */     //   183: iconst_0
/*     */     //   184: istore #9
/*     */     //   186: iload #9
/*     */     //   188: getstatic aoc/kingdoms/lukasz/jakowski/Game.ideologiesManager : Laoc/kingdoms/lukasz/map/IdeologiesManager;
/*     */     //   191: invokevirtual getIdeologiesSize : ()I
/*     */     //   194: if_icmpge -> 470
/*     */     //   197: aload_1
/*     */     //   198: new aoc/kingdoms/lukasz/menusScenarioEditor/ScenarioCivilizationsList$1
/*     */     //   201: dup
/*     */     //   202: aload_0
/*     */     //   203: new java/lang/StringBuilder
/*     */     //   206: dup
/*     */     //   207: invokespecial <init> : ()V
/*     */     //   210: ldc ''
/*     */     //   212: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
/*     */     //   215: getstatic aoc/kingdoms/lukasz/jakowski/Game.lang : Laoc/kingdoms/lukasz/jakowski/LanguageManager;
/*     */     //   218: new java/lang/StringBuilder
/*     */     //   221: dup
/*     */     //   222: invokespecial <init> : ()V
/*     */     //   225: aload_0
/*     */     //   226: getfield sCivsTag : Ljava/lang/String;
/*     */     //   229: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
/*     */     //   232: getstatic aoc/kingdoms/lukasz/jakowski/Game.ideologiesManager : Laoc/kingdoms/lukasz/map/IdeologiesManager;
/*     */     //   235: iload #9
/*     */     //   237: invokevirtual getIdeology : (I)Laoc/kingdoms/lukasz/map/IdeologiesManager$Ideology;
/*     */     //   240: getfield Extra_Tag : Ljava/lang/String;
/*     */     //   243: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
/*     */     //   246: invokevirtual toString : ()Ljava/lang/String;
/*     */     //   249: invokevirtual getCiv : (Ljava/lang/String;)Ljava/lang/String;
/*     */     //   252: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
/*     */     //   255: invokevirtual toString : ()Ljava/lang/String;
/*     */     //   258: getstatic aoc/kingdoms/lukasz/jakowski/Game.ideologiesManager : Laoc/kingdoms/lukasz/map/IdeologiesManager;
/*     */     //   261: iload #9
/*     */     //   263: invokevirtual getIdeology : (I)Laoc/kingdoms/lukasz/map/IdeologiesManager$Ideology;
/*     */     //   266: getfield Name : Ljava/lang/String;
/*     */     //   269: iconst_1
/*     */     //   270: getstatic aoc/kingdoms/lukasz/jakowski/CFG.PADDING : I
/*     */     //   273: bipush #6
/*     */     //   275: imul
/*     */     //   276: getstatic aoc/kingdoms/lukasz/jakowski/CFG.CIV_FLAG_WIDTH : I
/*     */     //   279: iadd
/*     */     //   280: iload_2
/*     */     //   281: iload #7
/*     */     //   283: getstatic aoc/kingdoms/lukasz/jakowski/CFG.LEFT_MENU_WIDTH : I
/*     */     //   286: iload_2
/*     */     //   287: iconst_2
/*     */     //   288: imul
/*     */     //   289: isub
/*     */     //   290: iconst_1
/*     */     //   291: invokespecial <init> : (Laoc/kingdoms/lukasz/menusScenarioEditor/ScenarioCivilizationsList;Ljava/lang/String;Ljava/lang/String;IIIIIZ)V
/*     */     //   294: invokeinterface add : (Ljava/lang/Object;)Z
/*     */     //   299: pop
/*     */     //   300: iload #7
/*     */     //   302: aload_1
/*     */     //   303: aload_1
/*     */     //   304: invokeinterface size : ()I
/*     */     //   309: iconst_1
/*     */     //   310: isub
/*     */     //   311: invokeinterface get : (I)Ljava/lang/Object;
/*     */     //   316: checkcast aoc/kingdoms/lukasz/menu_element/MenuElement
/*     */     //   319: invokevirtual getHeight : ()I
/*     */     //   322: iload #6
/*     */     //   324: iadd
/*     */     //   325: iadd
/*     */     //   326: istore #7
/*     */     //   328: aload_0
/*     */     //   329: getfield lCivsTags : Ljava/util/List;
/*     */     //   332: new java/lang/StringBuilder
/*     */     //   335: dup
/*     */     //   336: invokespecial <init> : ()V
/*     */     //   339: aload_0
/*     */     //   340: getfield sCivsTag : Ljava/lang/String;
/*     */     //   343: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
/*     */     //   346: getstatic aoc/kingdoms/lukasz/jakowski/Game.ideologiesManager : Laoc/kingdoms/lukasz/map/IdeologiesManager;
/*     */     //   349: iload #9
/*     */     //   351: invokevirtual getIdeology : (I)Laoc/kingdoms/lukasz/map/IdeologiesManager$Ideology;
/*     */     //   354: getfield Extra_Tag : Ljava/lang/String;
/*     */     //   357: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
/*     */     //   360: invokevirtual toString : ()Ljava/lang/String;
/*     */     //   363: invokeinterface add : (Ljava/lang/Object;)Z
/*     */     //   368: pop
/*     */     //   369: aload_1
/*     */     //   370: aload_1
/*     */     //   371: invokeinterface size : ()I
/*     */     //   376: iconst_1
/*     */     //   377: isub
/*     */     //   378: invokeinterface get : (I)Ljava/lang/Object;
/*     */     //   383: checkcast aoc/kingdoms/lukasz/menu_element/MenuElement
/*     */     //   386: iload #9
/*     */     //   388: invokevirtual setCurrent : (I)V
/*     */     //   391: getstatic aoc/kingdoms/lukasz/jakowski/Game.iActiveProvince : I
/*     */     //   394: invokestatic getProvince : (I)Laoc/kingdoms/lukasz/map/province/Province;
/*     */     //   397: invokevirtual getCivID : ()I
/*     */     //   400: invokestatic getCiv : (I)Laoc/kingdoms/lukasz/map/civilization/Civilization;
/*     */     //   403: invokevirtual getCivTag : ()Ljava/lang/String;
/*     */     //   406: new java/lang/StringBuilder
/*     */     //   409: dup
/*     */     //   410: invokespecial <init> : ()V
/*     */     //   413: aload_0
/*     */     //   414: getfield sCivsTag : Ljava/lang/String;
/*     */     //   417: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
/*     */     //   420: getstatic aoc/kingdoms/lukasz/jakowski/Game.ideologiesManager : Laoc/kingdoms/lukasz/map/IdeologiesManager;
/*     */     //   423: iload #9
/*     */     //   425: invokevirtual getIdeology : (I)Laoc/kingdoms/lukasz/map/IdeologiesManager$Ideology;
/*     */     //   428: getfield Extra_Tag : Ljava/lang/String;
/*     */     //   431: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
/*     */     //   434: invokevirtual toString : ()Ljava/lang/String;
/*     */     //   437: invokevirtual equals : (Ljava/lang/Object;)Z
/*     */     //   440: ifeq -> 464
/*     */     //   443: aload_1
/*     */     //   444: aload_1
/*     */     //   445: invokeinterface size : ()I
/*     */     //   450: iconst_1
/*     */     //   451: isub
/*     */     //   452: invokeinterface get : (I)Ljava/lang/Object;
/*     */     //   457: checkcast aoc/kingdoms/lukasz/menu_element/MenuElement
/*     */     //   460: iconst_1
/*     */     //   461: invokevirtual setCheckboxState : (Z)V
/*     */     //   464: iinc #9, 1
/*     */     //   467: goto -> 186
/*     */     //   470: goto -> 1674
/*     */     //   473: iconst_1
/*     */     //   474: putstatic aoc/kingdoms/lukasz/menusScenarioEditor/ScenarioCivilizations.listOfAllCivs : Z
/*     */     //   477: getstatic aoc/kingdoms/lukasz/jakowski/Game.keyboard : Laoc/kingdoms/lukasz/jakowski/Keyboard;
/*     */     //   480: pop
/*     */     //   481: getstatic aoc/kingdoms/lukasz/jakowski/Keyboard.keyboardMode : Z
/*     */     //   484: ifeq -> 520
/*     */     //   487: aload_1
/*     */     //   488: new aoc/kingdoms/lukasz/menusScenarioEditor/ScenarioCivilizationsList$2
/*     */     //   491: dup
/*     */     //   492: aload_0
/*     */     //   493: ldc ''
/*     */     //   495: iconst_1
/*     */     //   496: iconst_m1
/*     */     //   497: iload_2
/*     */     //   498: iload #6
/*     */     //   500: getstatic aoc/kingdoms/lukasz/jakowski/CFG.LEFT_MENU_WIDTH : I
/*     */     //   503: iload_2
/*     */     //   504: iconst_2
/*     */     //   505: imul
/*     */     //   506: isub
/*     */     //   507: iconst_1
/*     */     //   508: invokespecial <init> : (Laoc/kingdoms/lukasz/menusScenarioEditor/ScenarioCivilizationsList;Ljava/lang/String;IIIIIZ)V
/*     */     //   511: invokeinterface add : (Ljava/lang/Object;)Z
/*     */     //   516: pop
/*     */     //   517: goto -> 550
/*     */     //   520: aload_1
/*     */     //   521: new aoc/kingdoms/lukasz/menusScenarioEditor/ScenarioCivilizationsList$3
/*     */     //   524: dup
/*     */     //   525: aload_0
/*     */     //   526: ldc ''
/*     */     //   528: iconst_1
/*     */     //   529: iconst_m1
/*     */     //   530: iload_2
/*     */     //   531: iload #6
/*     */     //   533: getstatic aoc/kingdoms/lukasz/jakowski/CFG.LEFT_MENU_WIDTH : I
/*     */     //   536: iload_2
/*     */     //   537: iconst_2
/*     */     //   538: imul
/*     */     //   539: isub
/*     */     //   540: iconst_1
/*     */     //   541: invokespecial <init> : (Laoc/kingdoms/lukasz/menusScenarioEditor/ScenarioCivilizationsList;Ljava/lang/String;IIIIIZ)V
/*     */     //   544: invokeinterface add : (Ljava/lang/Object;)Z
/*     */     //   549: pop
/*     */     //   550: iload #7
/*     */     //   552: aload_1
/*     */     //   553: aload_1
/*     */     //   554: invokeinterface size : ()I
/*     */     //   559: iconst_1
/*     */     //   560: isub
/*     */     //   561: invokeinterface get : (I)Ljava/lang/Object;
/*     */     //   566: checkcast aoc/kingdoms/lukasz/menu_element/MenuElement
/*     */     //   569: invokevirtual getHeight : ()I
/*     */     //   572: iload #6
/*     */     //   574: iadd
/*     */     //   575: iadd
/*     */     //   576: istore #7
/*     */     //   578: new java/util/ArrayList
/*     */     //   581: dup
/*     */     //   582: invokespecial <init> : ()V
/*     */     //   585: astore #9
/*     */     //   587: aconst_null
/*     */     //   588: astore #10
/*     */     //   590: ldc 'game/Civilizations.txt'
/*     */     //   592: invokestatic loadFile : (Ljava/lang/String;)Lcom/badlogic/gdx/files/FileHandle;
/*     */     //   595: astore #11
/*     */     //   597: aload #11
/*     */     //   599: invokevirtual readString : ()Ljava/lang/String;
/*     */     //   602: astore #12
/*     */     //   604: aload #12
/*     */     //   606: ldc ';'
/*     */     //   608: invokevirtual split : (Ljava/lang/String;)[Ljava/lang/String;
/*     */     //   611: astore #10
/*     */     //   613: iconst_0
/*     */     //   614: istore #13
/*     */     //   616: iload #13
/*     */     //   618: aload #10
/*     */     //   620: arraylength
/*     */     //   621: if_icmpge -> 643
/*     */     //   624: aload #9
/*     */     //   626: aload #10
/*     */     //   628: iload #13
/*     */     //   630: aaload
/*     */     //   631: invokeinterface add : (Ljava/lang/Object;)Z
/*     */     //   636: pop
/*     */     //   637: iinc #13, 1
/*     */     //   640: goto -> 616
/*     */     //   643: invokestatic isDesktop : ()Z
/*     */     //   646: ifeq -> 951
/*     */     //   649: iconst_0
/*     */     //   650: istore #14
/*     */     //   652: iload #14
/*     */     //   654: getstatic aoc/kingdoms/lukasz/jakowski/Steam/SteamManager.modsFoldersSize : I
/*     */     //   657: if_icmpge -> 825
/*     */     //   660: getstatic aoc/kingdoms/lukasz/jakowski/FileManager.IS_MAC : Z
/*     */     //   663: ifeq -> 718
/*     */     //   666: getstatic com/badlogic/gdx/Gdx.files : Lcom/badlogic/gdx/Files;
/*     */     //   669: new java/lang/StringBuilder
/*     */     //   672: dup
/*     */     //   673: invokespecial <init> : ()V
/*     */     //   676: getstatic aoc/kingdoms/lukasz/jakowski/Steam/SteamManager.modsFolders : Ljava/util/List;
/*     */     //   679: iload #14
/*     */     //   681: invokeinterface get : (I)Ljava/lang/Object;
/*     */     //   686: checkcast java/lang/String
/*     */     //   689: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
/*     */     //   692: ldc 'game/'
/*     */     //   694: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
/*     */     //   697: ldc 'civilizations/'
/*     */     //   699: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
/*     */     //   702: invokevirtual toString : ()Ljava/lang/String;
/*     */     //   705: invokeinterface external : (Ljava/lang/String;)Lcom/badlogic/gdx/files/FileHandle;
/*     */     //   710: invokevirtual list : ()[Lcom/badlogic/gdx/files/FileHandle;
/*     */     //   713: astore #13
/*     */     //   715: goto -> 767
/*     */     //   718: getstatic com/badlogic/gdx/Gdx.files : Lcom/badlogic/gdx/Files;
/*     */     //   721: new java/lang/StringBuilder
/*     */     //   724: dup
/*     */     //   725: invokespecial <init> : ()V
/*     */     //   728: getstatic aoc/kingdoms/lukasz/jakowski/Steam/SteamManager.modsFolders : Ljava/util/List;
/*     */     //   731: iload #14
/*     */     //   733: invokeinterface get : (I)Ljava/lang/Object;
/*     */     //   738: checkcast java/lang/String
/*     */     //   741: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
/*     */     //   744: ldc 'game/'
/*     */     //   746: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
/*     */     //   749: ldc 'civilizations/'
/*     */     //   751: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
/*     */     //   754: invokevirtual toString : ()Ljava/lang/String;
/*     */     //   757: invokeinterface internal : (Ljava/lang/String;)Lcom/badlogic/gdx/files/FileHandle;
/*     */     //   762: invokevirtual list : ()[Lcom/badlogic/gdx/files/FileHandle;
/*     */     //   765: astore #13
/*     */     //   767: aload #13
/*     */     //   769: astore #15
/*     */     //   771: aload #15
/*     */     //   773: arraylength
/*     */     //   774: istore #16
/*     */     //   776: iconst_0
/*     */     //   777: istore #17
/*     */     //   779: iload #17
/*     */     //   781: iload #16
/*     */     //   783: if_icmpge -> 819
/*     */     //   786: aload #15
/*     */     //   788: iload #17
/*     */     //   790: aaload
/*     */     //   791: astore #18
/*     */     //   793: aload #9
/*     */     //   795: aload #18
/*     */     //   797: invokevirtual name : ()Ljava/lang/String;
/*     */     //   800: ldc '.json'
/*     */     //   802: ldc ''
/*     */     //   804: invokevirtual replace : (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
/*     */     //   807: invokeinterface add : (Ljava/lang/Object;)Z
/*     */     //   812: pop
/*     */     //   813: iinc #17, 1
/*     */     //   816: goto -> 779
/*     */     //   819: iinc #14, 1
/*     */     //   822: goto -> 652
/*     */     //   825: iconst_0
/*     */     //   826: istore #14
/*     */     //   828: iload #14
/*     */     //   830: getstatic aoc/kingdoms/lukasz/jakowski/Steam/SteamManager.itemsInstalledSize : I
/*     */     //   833: if_icmpge -> 951
/*     */     //   836: getstatic com/badlogic/gdx/Gdx.files : Lcom/badlogic/gdx/Files;
/*     */     //   839: new java/lang/StringBuilder
/*     */     //   842: dup
/*     */     //   843: invokespecial <init> : ()V
/*     */     //   846: getstatic aoc/kingdoms/lukasz/jakowski/Steam/SteamManager.itemsInstalled : Ljava/util/List;
/*     */     //   849: iload #14
/*     */     //   851: invokeinterface get : (I)Ljava/lang/Object;
/*     */     //   856: checkcast com/codedisaster/steamworks/SteamUGC$ItemInstallInfo
/*     */     //   859: invokevirtual getFolder : ()Ljava/lang/String;
/*     */     //   862: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
/*     */     //   865: ldc '/'
/*     */     //   867: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
/*     */     //   870: ldc 'game/'
/*     */     //   872: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
/*     */     //   875: ldc 'civilizations/'
/*     */     //   877: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
/*     */     //   880: invokevirtual toString : ()Ljava/lang/String;
/*     */     //   883: invokeinterface absolute : (Ljava/lang/String;)Lcom/badlogic/gdx/files/FileHandle;
/*     */     //   888: invokevirtual list : ()[Lcom/badlogic/gdx/files/FileHandle;
/*     */     //   891: astore #13
/*     */     //   893: aload #13
/*     */     //   895: astore #15
/*     */     //   897: aload #15
/*     */     //   899: arraylength
/*     */     //   900: istore #16
/*     */     //   902: iconst_0
/*     */     //   903: istore #17
/*     */     //   905: iload #17
/*     */     //   907: iload #16
/*     */     //   909: if_icmpge -> 945
/*     */     //   912: aload #15
/*     */     //   914: iload #17
/*     */     //   916: aaload
/*     */     //   917: astore #18
/*     */     //   919: aload #9
/*     */     //   921: aload #18
/*     */     //   923: invokevirtual name : ()Ljava/lang/String;
/*     */     //   926: ldc '.json'
/*     */     //   928: ldc ''
/*     */     //   930: invokevirtual replace : (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
/*     */     //   933: invokeinterface add : (Ljava/lang/Object;)Z
/*     */     //   938: pop
/*     */     //   939: iinc #17, 1
/*     */     //   942: goto -> 905
/*     */     //   945: iinc #14, 1
/*     */     //   948: goto -> 828
/*     */     //   951: new java/util/ArrayList
/*     */     //   954: dup
/*     */     //   955: invokespecial <init> : ()V
/*     */     //   958: astore #13
/*     */     //   960: new java/util/ArrayList
/*     */     //   963: dup
/*     */     //   964: invokespecial <init> : ()V
/*     */     //   967: astore #14
/*     */     //   969: getstatic aoc/kingdoms/lukasz/menusEditor/GameCivs.sSearch : Ljava/lang/String;
/*     */     //   972: invokevirtual length : ()I
/*     */     //   975: ifle -> 1085
/*     */     //   978: iconst_0
/*     */     //   979: istore #15
/*     */     //   981: aload #9
/*     */     //   983: invokeinterface size : ()I
/*     */     //   988: istore #16
/*     */     //   990: iload #15
/*     */     //   992: iload #16
/*     */     //   994: if_icmpge -> 1082
/*     */     //   997: getstatic aoc/kingdoms/lukasz/jakowski/Game.lang : Laoc/kingdoms/lukasz/jakowski/LanguageManager;
/*     */     //   1000: aload #9
/*     */     //   1002: iload #15
/*     */     //   1004: invokeinterface get : (I)Ljava/lang/Object;
/*     */     //   1009: checkcast java/lang/String
/*     */     //   1012: invokevirtual getCiv : (Ljava/lang/String;)Ljava/lang/String;
/*     */     //   1015: invokevirtual toLowerCase : ()Ljava/lang/String;
/*     */     //   1018: getstatic aoc/kingdoms/lukasz/menusEditor/GameCivs.sSearch : Ljava/lang/String;
/*     */     //   1021: invokevirtual toLowerCase : ()Ljava/lang/String;
/*     */     //   1024: invokevirtual indexOf : (Ljava/lang/String;)I
/*     */     //   1027: iflt -> 1076
/*     */     //   1030: aload #13
/*     */     //   1032: getstatic aoc/kingdoms/lukasz/jakowski/Game.lang : Laoc/kingdoms/lukasz/jakowski/LanguageManager;
/*     */     //   1035: aload #9
/*     */     //   1037: iload #15
/*     */     //   1039: invokeinterface get : (I)Ljava/lang/Object;
/*     */     //   1044: checkcast java/lang/String
/*     */     //   1047: invokevirtual getCiv : (Ljava/lang/String;)Ljava/lang/String;
/*     */     //   1050: invokeinterface add : (Ljava/lang/Object;)Z
/*     */     //   1055: pop
/*     */     //   1056: aload #14
/*     */     //   1058: aload #9
/*     */     //   1060: iload #15
/*     */     //   1062: invokeinterface get : (I)Ljava/lang/Object;
/*     */     //   1067: checkcast java/lang/String
/*     */     //   1070: invokeinterface add : (Ljava/lang/Object;)Z
/*     */     //   1075: pop
/*     */     //   1076: iinc #15, 1
/*     */     //   1079: goto -> 990
/*     */     //   1082: goto -> 1156
/*     */     //   1085: iconst_0
/*     */     //   1086: istore #15
/*     */     //   1088: aload #9
/*     */     //   1090: invokeinterface size : ()I
/*     */     //   1095: istore #16
/*     */     //   1097: iload #15
/*     */     //   1099: iload #16
/*     */     //   1101: if_icmpge -> 1156
/*     */     //   1104: aload #13
/*     */     //   1106: getstatic aoc/kingdoms/lukasz/jakowski/Game.lang : Laoc/kingdoms/lukasz/jakowski/LanguageManager;
/*     */     //   1109: aload #9
/*     */     //   1111: iload #15
/*     */     //   1113: invokeinterface get : (I)Ljava/lang/Object;
/*     */     //   1118: checkcast java/lang/String
/*     */     //   1121: invokevirtual getCiv : (Ljava/lang/String;)Ljava/lang/String;
/*     */     //   1124: invokeinterface add : (Ljava/lang/Object;)Z
/*     */     //   1129: pop
/*     */     //   1130: aload #14
/*     */     //   1132: aload #9
/*     */     //   1134: iload #15
/*     */     //   1136: invokeinterface get : (I)Ljava/lang/Object;
/*     */     //   1141: checkcast java/lang/String
/*     */     //   1144: invokeinterface add : (Ljava/lang/Object;)Z
/*     */     //   1149: pop
/*     */     //   1150: iinc #15, 1
/*     */     //   1153: goto -> 1097
/*     */     //   1156: getstatic aoc/kingdoms/lukasz/jakowski/Game.iActiveProvince : I
/*     */     //   1159: iflt -> 1382
/*     */     //   1162: getstatic aoc/kingdoms/lukasz/jakowski/Game.iActiveProvince : I
/*     */     //   1165: invokestatic loadSuggestedCivs : (I)Ljava/util/List;
/*     */     //   1168: astore #15
/*     */     //   1170: iconst_0
/*     */     //   1171: istore #16
/*     */     //   1173: iload #16
/*     */     //   1175: aload #15
/*     */     //   1177: invokeinterface size : ()I
/*     */     //   1182: if_icmpge -> 1382
/*     */     //   1185: aload_1
/*     */     //   1186: new aoc/kingdoms/lukasz/menusScenarioEditor/ScenarioCivilizationsList$4
/*     */     //   1189: dup
/*     */     //   1190: aload_0
/*     */     //   1191: new java/lang/StringBuilder
/*     */     //   1194: dup
/*     */     //   1195: invokespecial <init> : ()V
/*     */     //   1198: getstatic aoc/kingdoms/lukasz/jakowski/Game.lang : Laoc/kingdoms/lukasz/jakowski/LanguageManager;
/*     */     //   1201: aload #15
/*     */     //   1203: iload #16
/*     */     //   1205: invokeinterface get : (I)Ljava/lang/Object;
/*     */     //   1210: checkcast java/lang/String
/*     */     //   1213: invokevirtual getCiv : (Ljava/lang/String;)Ljava/lang/String;
/*     */     //   1216: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
/*     */     //   1219: ldc_w ' ['
/*     */     //   1222: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
/*     */     //   1225: aload #15
/*     */     //   1227: iload #16
/*     */     //   1229: invokeinterface get : (I)Ljava/lang/Object;
/*     */     //   1234: checkcast java/lang/String
/*     */     //   1237: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
/*     */     //   1240: ldc_w ']'
/*     */     //   1243: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
/*     */     //   1246: invokevirtual toString : ()Ljava/lang/String;
/*     */     //   1249: iconst_1
/*     */     //   1250: getstatic aoc/kingdoms/lukasz/jakowski/CFG.PADDING : I
/*     */     //   1253: bipush #6
/*     */     //   1255: imul
/*     */     //   1256: getstatic aoc/kingdoms/lukasz/jakowski/CFG.CIV_FLAG_WIDTH : I
/*     */     //   1259: iadd
/*     */     //   1260: iload_2
/*     */     //   1261: iload #7
/*     */     //   1263: getstatic aoc/kingdoms/lukasz/jakowski/CFG.LEFT_MENU_WIDTH : I
/*     */     //   1266: iload_2
/*     */     //   1267: iconst_2
/*     */     //   1268: imul
/*     */     //   1269: isub
/*     */     //   1270: getstatic aoc/kingdoms/lukasz/jakowski/CFG.BUTTON_HEIGHT : I
/*     */     //   1273: isub
/*     */     //   1274: iconst_1
/*     */     //   1275: invokespecial <init> : (Laoc/kingdoms/lukasz/menusScenarioEditor/ScenarioCivilizationsList;Ljava/lang/String;IIIIIZ)V
/*     */     //   1278: invokeinterface add : (Ljava/lang/Object;)Z
/*     */     //   1283: pop
/*     */     //   1284: aload_1
/*     */     //   1285: new aoc/kingdoms/lukasz/menusScenarioEditor/ScenarioCivilizationsList$5
/*     */     //   1288: dup
/*     */     //   1289: aload_0
/*     */     //   1290: ldc ''
/*     */     //   1292: iconst_1
/*     */     //   1293: getstatic aoc/kingdoms/lukasz/jakowski/CFG.PADDING : I
/*     */     //   1296: iconst_2
/*     */     //   1297: imul
/*     */     //   1298: iload_2
/*     */     //   1299: getstatic aoc/kingdoms/lukasz/jakowski/CFG.LEFT_MENU_WIDTH : I
/*     */     //   1302: iadd
/*     */     //   1303: iload_2
/*     */     //   1304: iconst_2
/*     */     //   1305: imul
/*     */     //   1306: isub
/*     */     //   1307: getstatic aoc/kingdoms/lukasz/jakowski/CFG.BUTTON_HEIGHT : I
/*     */     //   1310: isub
/*     */     //   1311: iload #7
/*     */     //   1313: getstatic aoc/kingdoms/lukasz/jakowski/CFG.BUTTON_HEIGHT : I
/*     */     //   1316: iconst_1
/*     */     //   1317: invokespecial <init> : (Laoc/kingdoms/lukasz/menusScenarioEditor/ScenarioCivilizationsList;Ljava/lang/String;IIIIIZ)V
/*     */     //   1320: invokeinterface add : (Ljava/lang/Object;)Z
/*     */     //   1325: pop
/*     */     //   1326: iload #7
/*     */     //   1328: aload_1
/*     */     //   1329: aload_1
/*     */     //   1330: invokeinterface size : ()I
/*     */     //   1335: iconst_1
/*     */     //   1336: isub
/*     */     //   1337: invokeinterface get : (I)Ljava/lang/Object;
/*     */     //   1342: checkcast aoc/kingdoms/lukasz/menu_element/MenuElement
/*     */     //   1345: invokevirtual getHeight : ()I
/*     */     //   1348: iload #6
/*     */     //   1350: iadd
/*     */     //   1351: iadd
/*     */     //   1352: istore #7
/*     */     //   1354: aload_0
/*     */     //   1355: getfield lCivsTags : Ljava/util/List;
/*     */     //   1358: aload #15
/*     */     //   1360: iload #16
/*     */     //   1362: invokeinterface get : (I)Ljava/lang/Object;
/*     */     //   1367: checkcast java/lang/String
/*     */     //   1370: invokeinterface add : (Ljava/lang/Object;)Z
/*     */     //   1375: pop
/*     */     //   1376: iinc #16, 1
/*     */     //   1379: goto -> 1173
/*     */     //   1382: aload #13
/*     */     //   1384: invokeinterface size : ()I
/*     */     //   1389: ifle -> 1664
/*     */     //   1392: iconst_0
/*     */     //   1393: istore #15
/*     */     //   1395: iconst_1
/*     */     //   1396: istore #16
/*     */     //   1398: iload #16
/*     */     //   1400: aload #13
/*     */     //   1402: invokeinterface size : ()I
/*     */     //   1407: if_icmpge -> 1450
/*     */     //   1410: aload #13
/*     */     //   1412: iload #15
/*     */     //   1414: invokeinterface get : (I)Ljava/lang/Object;
/*     */     //   1419: checkcast java/lang/String
/*     */     //   1422: aload #13
/*     */     //   1424: iload #16
/*     */     //   1426: invokeinterface get : (I)Ljava/lang/Object;
/*     */     //   1431: checkcast java/lang/String
/*     */     //   1434: invokestatic compareAlphabetic_TwoString : (Ljava/lang/String;Ljava/lang/String;)Z
/*     */     //   1437: ifeq -> 1444
/*     */     //   1440: iload #16
/*     */     //   1442: istore #15
/*     */     //   1444: iinc #16, 1
/*     */     //   1447: goto -> 1398
/*     */     //   1450: aload_1
/*     */     //   1451: new aoc/kingdoms/lukasz/menusScenarioEditor/ScenarioCivilizationsList$6
/*     */     //   1454: dup
/*     */     //   1455: aload_0
/*     */     //   1456: new java/lang/StringBuilder
/*     */     //   1459: dup
/*     */     //   1460: invokespecial <init> : ()V
/*     */     //   1463: getstatic aoc/kingdoms/lukasz/jakowski/Game.lang : Laoc/kingdoms/lukasz/jakowski/LanguageManager;
/*     */     //   1466: aload #14
/*     */     //   1468: iload #15
/*     */     //   1470: invokeinterface get : (I)Ljava/lang/Object;
/*     */     //   1475: checkcast java/lang/String
/*     */     //   1478: invokevirtual getCiv : (Ljava/lang/String;)Ljava/lang/String;
/*     */     //   1481: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
/*     */     //   1484: ldc_w ' ['
/*     */     //   1487: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
/*     */     //   1490: aload #14
/*     */     //   1492: iload #15
/*     */     //   1494: invokeinterface get : (I)Ljava/lang/Object;
/*     */     //   1499: checkcast java/lang/String
/*     */     //   1502: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
/*     */     //   1505: ldc_w ']'
/*     */     //   1508: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
/*     */     //   1511: invokevirtual toString : ()Ljava/lang/String;
/*     */     //   1514: iconst_1
/*     */     //   1515: getstatic aoc/kingdoms/lukasz/jakowski/CFG.PADDING : I
/*     */     //   1518: bipush #6
/*     */     //   1520: imul
/*     */     //   1521: getstatic aoc/kingdoms/lukasz/jakowski/CFG.CIV_FLAG_WIDTH : I
/*     */     //   1524: iadd
/*     */     //   1525: iload_2
/*     */     //   1526: iload #7
/*     */     //   1528: getstatic aoc/kingdoms/lukasz/jakowski/CFG.LEFT_MENU_WIDTH : I
/*     */     //   1531: iload_2
/*     */     //   1532: iconst_2
/*     */     //   1533: imul
/*     */     //   1534: isub
/*     */     //   1535: getstatic aoc/kingdoms/lukasz/jakowski/CFG.BUTTON_HEIGHT : I
/*     */     //   1538: isub
/*     */     //   1539: iconst_1
/*     */     //   1540: invokespecial <init> : (Laoc/kingdoms/lukasz/menusScenarioEditor/ScenarioCivilizationsList;Ljava/lang/String;IIIIIZ)V
/*     */     //   1543: invokeinterface add : (Ljava/lang/Object;)Z
/*     */     //   1548: pop
/*     */     //   1549: aload_1
/*     */     //   1550: new aoc/kingdoms/lukasz/menusScenarioEditor/ScenarioCivilizationsList$7
/*     */     //   1553: dup
/*     */     //   1554: aload_0
/*     */     //   1555: ldc ''
/*     */     //   1557: iconst_1
/*     */     //   1558: getstatic aoc/kingdoms/lukasz/jakowski/CFG.PADDING : I
/*     */     //   1561: iconst_2
/*     */     //   1562: imul
/*     */     //   1563: iload_2
/*     */     //   1564: getstatic aoc/kingdoms/lukasz/jakowski/CFG.LEFT_MENU_WIDTH : I
/*     */     //   1567: iadd
/*     */     //   1568: iload_2
/*     */     //   1569: iconst_2
/*     */     //   1570: imul
/*     */     //   1571: isub
/*     */     //   1572: getstatic aoc/kingdoms/lukasz/jakowski/CFG.BUTTON_HEIGHT : I
/*     */     //   1575: isub
/*     */     //   1576: iload #7
/*     */     //   1578: getstatic aoc/kingdoms/lukasz/jakowski/CFG.BUTTON_HEIGHT : I
/*     */     //   1581: iconst_1
/*     */     //   1582: invokespecial <init> : (Laoc/kingdoms/lukasz/menusScenarioEditor/ScenarioCivilizationsList;Ljava/lang/String;IIIIIZ)V
/*     */     //   1585: invokeinterface add : (Ljava/lang/Object;)Z
/*     */     //   1590: pop
/*     */     //   1591: iload #7
/*     */     //   1593: aload_1
/*     */     //   1594: aload_1
/*     */     //   1595: invokeinterface size : ()I
/*     */     //   1600: iconst_1
/*     */     //   1601: isub
/*     */     //   1602: invokeinterface get : (I)Ljava/lang/Object;
/*     */     //   1607: checkcast aoc/kingdoms/lukasz/menu_element/MenuElement
/*     */     //   1610: invokevirtual getHeight : ()I
/*     */     //   1613: iload #6
/*     */     //   1615: iadd
/*     */     //   1616: iadd
/*     */     //   1617: istore #7
/*     */     //   1619: aload_0
/*     */     //   1620: getfield lCivsTags : Ljava/util/List;
/*     */     //   1623: aload #14
/*     */     //   1625: iload #15
/*     */     //   1627: invokeinterface get : (I)Ljava/lang/Object;
/*     */     //   1632: checkcast java/lang/String
/*     */     //   1635: invokeinterface add : (Ljava/lang/Object;)Z
/*     */     //   1640: pop
/*     */     //   1641: aload #13
/*     */     //   1643: iload #15
/*     */     //   1645: invokeinterface remove : (I)Ljava/lang/Object;
/*     */     //   1650: pop
/*     */     //   1651: aload #14
/*     */     //   1653: iload #15
/*     */     //   1655: invokeinterface remove : (I)Ljava/lang/Object;
/*     */     //   1660: pop
/*     */     //   1661: goto -> 1382
/*     */     //   1664: goto -> 1674
/*     */     //   1667: astore #15
/*     */     //   1669: aload #15
/*     */     //   1671: invokestatic exceptionStack : (Ljava/lang/Throwable;)V
/*     */     //   1674: aload_0
/*     */     //   1675: new aoc/kingdoms/lukasz/menu/menuTitle/MenuTitle
/*     */     //   1678: dup
/*     */     //   1679: ldc ''
/*     */     //   1681: fconst_1
/*     */     //   1682: iload_3
/*     */     //   1683: iconst_1
/*     */     //   1684: iconst_0
/*     */     //   1685: invokespecial <init> : (Ljava/lang/String;FIZZ)V
/*     */     //   1688: iload #4
/*     */     //   1690: iload_3
/*     */     //   1691: iload #5
/*     */     //   1693: iadd
/*     */     //   1694: getstatic aoc/kingdoms/lukasz/jakowski/CFG.LEFT_MENU_WIDTH : I
/*     */     //   1697: iload #7
/*     */     //   1699: getstatic aoc/kingdoms/lukasz/jakowski/CFG.GAME_HEIGHT : I
/*     */     //   1702: iload #5
/*     */     //   1704: isub
/*     */     //   1705: iload_3
/*     */     //   1706: isub
/*     */     //   1707: getstatic aoc/kingdoms/lukasz/jakowski/Game.mapBG : Laoc/kingdoms/lukasz/map/map/MapBG;
/*     */     //   1710: getfield minimapOfCivilizations : Laoc/kingdoms/lukasz/textures/Image;
/*     */     //   1713: invokevirtual getHeight : ()I
/*     */     //   1716: isub
/*     */     //   1717: invokestatic getPadding : ()I
/*     */     //   1720: iconst_2
/*     */     //   1721: imul
/*     */     //   1722: isub
/*     */     //   1723: getstatic aoc/kingdoms/lukasz/jakowski/CFG.TEXT_HEIGHT : I
/*     */     //   1726: isub
/*     */     //   1727: getstatic aoc/kingdoms/lukasz/jakowski/CFG.PADDING : I
/*     */     //   1730: bipush #7
/*     */     //   1732: imul
/*     */     //   1733: isub
/*     */     //   1734: invokestatic min : (II)I
/*     */     //   1737: aload_1
/*     */     //   1738: iconst_1
/*     */     //   1739: invokevirtual initMenu : (Laoc/kingdoms/lukasz/menu/menuTitle/MenuTitle;IIIILjava/util/List;Z)V
/*     */     //   1742: return
/*     */     // Line number table:
/*     */     //   Java source line number -> byte code offset
/*     */     //   #50	-> 0
/*     */     //   #44	-> 4
/*     */     //   #45	-> 10
/*     */     //   #47	-> 15
/*     */     //   #48	-> 26
/*     */     //   #51	-> 37
/*     */     //   #53	-> 45
/*     */     //   #54	-> 51
/*     */     //   #56	-> 61
/*     */     //   #57	-> 76
/*     */     //   #59	-> 88
/*     */     //   #60	-> 93
/*     */     //   #62	-> 97
/*     */     //   #64	-> 104
/*     */     //   #66	-> 115
/*     */     //   #67	-> 154
/*     */     //   #69	-> 158
/*     */     //   #71	-> 183
/*     */     //   #72	-> 197
/*     */     //   #107	-> 300
/*     */     //   #108	-> 328
/*     */     //   #110	-> 369
/*     */     //   #111	-> 391
/*     */     //   #112	-> 443
/*     */     //   #71	-> 464
/*     */     //   #117	-> 473
/*     */     //   #119	-> 477
/*     */     //   #120	-> 487
/*     */     //   #138	-> 520
/*     */     //   #150	-> 550
/*     */     //   #152	-> 578
/*     */     //   #154	-> 587
/*     */     //   #156	-> 590
/*     */     //   #157	-> 597
/*     */     //   #158	-> 604
/*     */     //   #160	-> 613
/*     */     //   #161	-> 624
/*     */     //   #160	-> 637
/*     */     //   #164	-> 643
/*     */     //   #166	-> 649
/*     */     //   #167	-> 660
/*     */     //   #168	-> 666
/*     */     //   #170	-> 718
/*     */     //   #173	-> 767
/*     */     //   #174	-> 793
/*     */     //   #173	-> 813
/*     */     //   #166	-> 819
/*     */     //   #178	-> 825
/*     */     //   #179	-> 836
/*     */     //   #181	-> 893
/*     */     //   #182	-> 919
/*     */     //   #181	-> 939
/*     */     //   #178	-> 945
/*     */     //   #187	-> 951
/*     */     //   #188	-> 960
/*     */     //   #190	-> 969
/*     */     //   #191	-> 978
/*     */     //   #192	-> 997
/*     */     //   #193	-> 1030
/*     */     //   #194	-> 1056
/*     */     //   #191	-> 1076
/*     */     //   #199	-> 1085
/*     */     //   #200	-> 1104
/*     */     //   #201	-> 1130
/*     */     //   #199	-> 1150
/*     */     //   #205	-> 1156
/*     */     //   #206	-> 1162
/*     */     //   #208	-> 1170
/*     */     //   #209	-> 1185
/*     */     //   #251	-> 1284
/*     */     //   #258	-> 1326
/*     */     //   #260	-> 1354
/*     */     //   #208	-> 1376
/*     */     //   #266	-> 1382
/*     */     //   #267	-> 1392
/*     */     //   #269	-> 1395
/*     */     //   #270	-> 1410
/*     */     //   #271	-> 1440
/*     */     //   #269	-> 1444
/*     */     //   #275	-> 1450
/*     */     //   #317	-> 1549
/*     */     //   #324	-> 1591
/*     */     //   #326	-> 1619
/*     */     //   #328	-> 1641
/*     */     //   #329	-> 1651
/*     */     //   #330	-> 1661
/*     */     //   #333	-> 1664
/*     */     //   #331	-> 1667
/*     */     //   #332	-> 1669
/*     */     //   #336	-> 1674
/*     */     //   #337	-> 1742
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   186	284	9	i	I
/*     */     //   616	27	13	i	I
/*     */     //   715	3	13	files	[Lcom/badlogic/gdx/files/FileHandle;
/*     */     //   793	20	18	file	Lcom/badlogic/gdx/files/FileHandle;
/*     */     //   767	58	13	files	[Lcom/badlogic/gdx/files/FileHandle;
/*     */     //   652	173	14	i	I
/*     */     //   919	20	18	file	Lcom/badlogic/gdx/files/FileHandle;
/*     */     //   893	58	13	files	[Lcom/badlogic/gdx/files/FileHandle;
/*     */     //   828	123	14	i	I
/*     */     //   981	101	15	i	I
/*     */     //   990	92	16	iSize	I
/*     */     //   1088	68	15	i	I
/*     */     //   1097	59	16	iSize	I
/*     */     //   1173	209	16	i	I
/*     */     //   1170	212	15	suggestedCivs	Ljava/util/List;
/*     */     //   1398	52	16	i	I
/*     */     //   1395	266	15	toAddID	I
/*     */     //   1669	5	15	ex	Ljava/lang/Exception;
/*     */     //   587	1087	9	tCivsTags	Ljava/util/List;
/*     */     //   590	1084	10	tagsSPLITED	[Ljava/lang/String;
/*     */     //   597	1077	11	tempFileT	Lcom/badlogic/gdx/files/FileHandle;
/*     */     //   604	1070	12	tempT	Ljava/lang/String;
/*     */     //   960	714	13	lTempNames	Ljava/util/List;
/*     */     //   969	705	14	lTempTags	Ljava/util/List;
/*     */     //   0	1743	0	this	Laoc/kingdoms/lukasz/menusScenarioEditor/ScenarioCivilizationsList;
/*     */     //   45	1698	1	menuElements	Ljava/util/List;
/*     */     //   51	1692	2	paddingLeft	I
/*     */     //   61	1682	3	titleHeight	I
/*     */     //   76	1667	4	menuX	I
/*     */     //   88	1655	5	menuY	I
/*     */     //   93	1650	6	buttonYPadding	I
/*     */     //   97	1646	7	buttonY	I
/*     */     //   104	1639	8	textPosX	I
/*     */     // Local variable type table:
/*     */     //   start	length	slot	name	signature
/*     */     //   1170	212	15	suggestedCivs	Ljava/util/List<Ljava/lang/String;>;
/*     */     //   587	1087	9	tCivsTags	Ljava/util/List<Ljava/lang/String;>;
/*     */     //   960	714	13	lTempNames	Ljava/util/List<Ljava/lang/String;>;
/*     */     //   969	705	14	lTempTags	Ljava/util/List<Ljava/lang/String;>;
/*     */     //   45	1698	1	menuElements	Ljava/util/List<Laoc/kingdoms/lukasz/menu_element/MenuElement;>;
/*     */     // Exception table:
/*     */     //   from	to	target	type
/*     */     //   1382	1664	1667	java/lang/Exception
/*     */   }
/*     */   
/*     */   public final void drawEditorMenuBG(SpriteBatch oSB, int iX, int iY, int iWidth, int iHeight, int iTranslateX, int iTranslateY) {
/* 342 */     Renderer.drawBoxCorner(oSB, iX + iTranslateX, iY - getTitle().getHeight() + iTranslateY, iWidth, iHeight + getTitle().getHeight() + CFG.PADDING);
/* 343 */     Renderer.drawBox_EDGE_TOP_LR(oSB, Images.mainBox, iX + iTranslateX, iY + iTranslateY, iWidth, iHeight + CFG.PADDING, true);
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 348 */     drawEditorMenuBG(oSB, getPosX(), getPosY(), getWidth(), getHeight(), iTranslateX, iTranslateY);
/* 349 */     beginClip(oSB, iTranslateX, iTranslateY, menuIsActive);
/* 350 */     drawMenu(oSB, iTranslateX, iTranslateY, menuIsActive);
/*     */     
/*     */     try {
/* 353 */       if (ScenarioCivilizations.listOfAllCivs) {
/* 354 */         for (int i = 1; i < getMenuElementsSize(); i += 2) {
/* 355 */           if (getMenuElement(i).getIsInView()) {
/* 356 */             ((Image)this.lFlags.get(getFlagID((i - 1) / 2))).draw(oSB, getPosX() + getMenuElement(i).getPosX() + CFG.PADDING * 3 + iTranslateX, getMenuElement(i).getPosY() + getMenuPosY() + getMenuElement(i).getHeight() / 2 - CFG.CIV_FLAG_HEIGHT / 2 + iTranslateY, CFG.CIV_FLAG_WIDTH, CFG.CIV_FLAG_HEIGHT);
/* 357 */             ImageManager.getImage(Images.flag_rect).draw(oSB, getPosX() + getMenuElement(i).getPosX() + CFG.PADDING * 3 + iTranslateX, getMenuElement(i).getPosY() + getMenuPosY() + getMenuElement(i).getHeight() / 2 - CFG.CIV_FLAG_HEIGHT / 2 + iTranslateY);
/*     */           } 
/*     */         } 
/*     */       } else {
/*     */         
/* 362 */         for (int i = 0; i < getMenuElementsSize(); i++) {
/* 363 */           if (getMenuElement(i).getIsInView()) {
/* 364 */             ((Image)this.lFlags.get(getFlagID(i))).draw(oSB, getPosX() + getMenuElement(i).getPosX() + CFG.PADDING * 3 + iTranslateX, getMenuElement(i).getPosY() + getMenuPosY() + getMenuElement(i).getHeight() / 2 - CFG.CIV_FLAG_HEIGHT / 2 + iTranslateY, CFG.CIV_FLAG_WIDTH, CFG.CIV_FLAG_HEIGHT);
/* 365 */             ImageManager.getImage(Images.flag_rect).draw(oSB, getPosX() + getMenuElement(i).getPosX() + CFG.PADDING * 3 + iTranslateX, getMenuElement(i).getPosY() + getMenuPosY() + getMenuElement(i).getHeight() / 2 - CFG.CIV_FLAG_HEIGHT / 2 + iTranslateY);
/*     */           } 
/*     */         } 
/*     */       } 
/* 369 */     } catch (IndexOutOfBoundsException indexOutOfBoundsException) {
/*     */     
/* 371 */     } catch (NullPointerException nullPointerException) {}
/*     */ 
/*     */ 
/*     */     
/* 375 */     endClip(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void updateLanguage() {
/* 382 */     super.updateLanguage();
/*     */     
/* 384 */     if (ScenarioCivilizations.listOfAllCivs) {
/* 385 */       getTitle().setText(Game.lang.get("AddCivilization") + " [" + this.lCivsTags.size() + "]");
/*     */     } else {
/*     */       
/* 388 */       getTitle().setText(Game.lang.get("Government") + " [" + this.sCivsTag + "]");
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void actionElement(int nMenuElementID) {
/* 394 */     if (ScenarioCivilizations.listOfAllCivs) {
/* 395 */       if (nMenuElementID == 0) {
/* 396 */         Game.keyboard.showKeyboard(Keyboard.KeyboardActionType.SEARCH_SCENARIO_CIVS, GameCivs.sSearch);
/* 397 */         Game.menuManager.rebuildScenarioCivilizationsList();
/*     */         
/* 399 */         super.actionElement(nMenuElementID);
/*     */ 
/*     */ 
/*     */       
/*     */       }
/* 404 */       else if (nMenuElementID % 2 == 1) {
/* 405 */         if (Game.iActiveProvince >= 0 && !Game.getProvince(Game.iActiveProvince).getSeaProvince() && Game.getProvince(Game.iActiveProvince).getWasteland() < 0 && 
/* 406 */           Game.addCivilization(this.lCivsTags.get((nMenuElementID - 1) / 2), Game.iActiveProvince, true, true, false, true, false)) {
/*     */           
/* 408 */           Game.updateProvinceBorder(Game.iActiveProvince);
/*     */           
/* 410 */           Game.updateProvincesInView = true;
/* 411 */           CivilizationRegionsManager.updateRegionsInView = true;
/*     */           
/* 413 */           CivilizationRegionsManager.buildCivilizationsRegion(Game.getCivsSize() - 1);
/*     */         } 
/*     */ 
/*     */         
/* 417 */         Game.hoverManager.resetHoverActive_Menu();
/* 418 */         Game.menuManager.rebuildScenarioCivilizationsList();
/*     */       } else {
/*     */         
/* 421 */         String tempCivTag = this.lCivsTags.get((nMenuElementID - 1) / 2);
/*     */         
/*     */         try {
/* 424 */           Game.LoadCivilizationData nCiv = Game.loadCivilization(tempCivTag);
/*     */           
/* 426 */           Dialog.GO_TO_LINK = "https://en.wikipedia.org/wiki/" + nCiv.Wiki;
/* 427 */           Dialog.setDialogType(Dialog.DialogType.GO_TO_LINK);
/* 428 */         } catch (GdxRuntimeException ex) {
/* 429 */           Game.menuManager.addToast_Error(Game.lang.get("NoData"));
/*     */         }
/*     */       
/*     */       }
/*     */     
/*     */     }
/* 435 */     else if (Game.iActiveProvince >= 0 && Game.getProvince(Game.iActiveProvince).getCivID() > 0) {
/* 436 */       Game.updateCivilizationIdeology(Game.getProvince(Game.iActiveProvince).getCivID(), this.sCivsTag + (Game.ideologiesManager.getIdeology(nMenuElementID)).Extra_Tag);
/*     */       
/* 438 */       Game.hoverManager.resetHoverActive_Menu();
/* 439 */       Game.menuManager.rebuildScenarioCivilizationsList();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void updateMenuElements_IsInView() {
/* 448 */     super.updateMenuElements_IsInView();
/*     */     
/* 450 */     if (ScenarioCivilizations.listOfAllCivs) {
/* 451 */       int tempRandomButton = 1;
/*     */ 
/*     */       
/* 454 */       for (int i = tempRandomButton; i < getMenuElementsSize(); i += 2) {
/* 455 */         int tempTagID = getIsLoaded(this.lCivsTags.get((i - tempRandomButton) / 2));
/*     */         
/* 457 */         if (getMenuElement(i).getIsInView()) {
/* 458 */           if (tempTagID < 0) {
/* 459 */             loadFlag((i - tempRandomButton) / 2);
/*     */           
/*     */           }
/*     */         }
/* 463 */         else if (tempTagID >= 0) {
/* 464 */           ((Image)this.lFlags.get(tempTagID)).getTexture().dispose();
/* 465 */           this.lFlags.set(tempTagID, null);
/* 466 */           this.lFlags.remove(tempTagID);
/* 467 */           this.lLoadedFlags_TagsIDs.remove(tempTagID);
/*     */         }
/*     */       
/*     */       }
/*     */     
/*     */     }
/*     */     else {
/*     */       
/* 475 */       for (int i = 0; i < getMenuElementsSize(); i++) {
/* 476 */         int tempTagID = getIsLoaded(this.lCivsTags.get(i));
/*     */         
/* 478 */         if (getMenuElement(i).getIsInView()) {
/* 479 */           if (tempTagID < 0) {
/* 480 */             loadFlag(i);
/*     */           
/*     */           }
/*     */         }
/* 484 */         else if (tempTagID >= 0) {
/* 485 */           ((Image)this.lFlags.get(tempTagID)).getTexture().dispose();
/* 486 */           this.lFlags.set(tempTagID, null);
/* 487 */           this.lFlags.remove(tempTagID);
/* 488 */           this.lLoadedFlags_TagsIDs.remove(tempTagID);
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private final int getIsLoaded(String nCivTag) {
/* 496 */     for (int i = 0; i < this.lLoadedFlags_TagsIDs.size(); i++) {
/* 497 */       if (((String)this.lCivsTags.get(((Integer)this.lLoadedFlags_TagsIDs.get(i)).intValue())).equals(nCivTag)) {
/* 498 */         return i;
/*     */       }
/*     */     } 
/*     */     
/* 502 */     return -1;
/*     */   }
/*     */   
/*     */   private final int getFlagID(int nCivTagID) {
/* 506 */     for (int i = 0; i < this.lLoadedFlags_TagsIDs.size(); i++) {
/* 507 */       if (((Integer)this.lLoadedFlags_TagsIDs.get(i)).intValue() == nCivTagID) {
/* 508 */         return i;
/*     */       }
/*     */     } 
/*     */     
/* 512 */     return 0;
/*     */   }
/*     */ 
/*     */   
/*     */   private final void loadFlag(int nCivTagID) {
/*     */     try {
/* 518 */       if (FileManager.loadFile("gfx/flags/" + (String)this.lCivsTags.get(nCivTagID) + ".png").exists()) {
/* 519 */         this.lFlags.add(new Image(new Texture(FileManager.loadFile("gfx/flags/" + (String)this.lCivsTags.get(nCivTagID) + ".png")), Texture.TextureFilter.Nearest));
/*     */       }
/* 521 */       else if (FileManager.loadFile("gfx/flags/" + Game.ideologiesManager.getRealTag(this.lCivsTags.get(nCivTagID)) + ".png").exists()) {
/* 522 */         this.lFlags.add(new Image(new Texture(FileManager.loadFile("gfx/flags/" + Game.ideologiesManager.getRealTag(this.lCivsTags.get(nCivTagID)) + ".png")), Texture.TextureFilter.Nearest));
/*     */       }
/* 524 */       else if (FileManager.loadFile("gfx/flagsXH/" + (String)this.lCivsTags.get(nCivTagID) + ".png").exists()) {
/* 525 */         this.lFlags.add(new Image(new Texture(FileManager.loadFile("gfx/flagsXH/" + (String)this.lCivsTags.get(nCivTagID) + ".png")), Texture.TextureFilter.Nearest));
/*     */       }
/* 527 */       else if (FileManager.loadFile("gfx/flagsXH/" + Game.ideologiesManager.getRealTag(this.lCivsTags.get(nCivTagID)) + ".png").exists()) {
/* 528 */         this.lFlags.add(new Image(new Texture(FileManager.loadFile("gfx/flagsXH/" + Game.ideologiesManager.getRealTag(this.lCivsTags.get(nCivTagID)) + ".png")), Texture.TextureFilter.Nearest));
/*     */       }
/* 530 */       else if (FileManager.loadFile("mods/GameCivs/gfx/flagsH/" + (String)this.lCivsTags.get(nCivTagID) + ".png").exists()) {
/* 531 */         this.lFlags.add(new Image(new Texture(FileManager.loadFile("mods/GameCivs/gfx/flagsH/" + (String)this.lCivsTags.get(nCivTagID) + ".png")), Texture.TextureFilter.Linear));
/*     */       }
/* 533 */       else if (FileManager.loadFile("mods/GameCivs/gfx/flagsH/" + Game.ideologiesManager.getRealTag(this.lCivsTags.get(nCivTagID)) + ".png").exists()) {
/* 534 */         this.lFlags.add(new Image(new Texture(FileManager.loadFile("mods/GameCivs/gfx/flagsH/" + Game.ideologiesManager.getRealTag(this.lCivsTags.get(nCivTagID)) + ".png")), Texture.TextureFilter.Linear));
/*     */       } else {
/*     */         
/* 537 */         this.lFlags.add(new Image(new Texture(FileManager.loadFile("gfx/flags/ran.png")), Texture.TextureFilter.Nearest));
/*     */       } 
/* 539 */     } catch (Exception ex) {
/* 540 */       this.lFlags.add(new Image(new Texture(FileManager.loadFile("gfx/flags/ran.png")), Texture.TextureFilter.Nearest));
/*     */     } 
/*     */     
/* 543 */     this.lLoadedFlags_TagsIDs.add(Integer.valueOf(nCivTagID));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setVisible(boolean visible) {
/* 549 */     super.setVisible(visible);
/*     */     
/* 551 */     if (!visible) {
/* 552 */       disposeData();
/*     */     }
/*     */   }
/*     */   
/*     */   public void disposeData() {
/* 557 */     for (int i = 0; i < this.lFlags.size(); i++) {
/* 558 */       ((Image)this.lFlags.get(i)).getTexture().dispose();
/*     */     }
/*     */     
/* 561 */     this.lFlags.clear();
/* 562 */     this.lLoadedFlags_TagsIDs.clear();
/* 563 */     this.lCivsTags.clear();
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusScenarioEditor\ScenarioCivilizationsList.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */