/*     */ package aoc.kingdoms.lukasz.menusMapEditor;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.FileManager;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.map.FormableCivManager;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu.View;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonMain;
/*     */ import aoc.kingdoms.lukasz.textures.Image;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.Texture;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import com.badlogic.gdx.utils.GdxRuntimeException;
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
/*     */ public class EditorMap_FormableCivFormable
/*     */   extends Menu
/*     */ {
/*     */   private String sCivsTag;
/*     */   private List<String> lCivsTags;
/*     */   private List<Image> lFlags;
/*     */   private List<Integer> lLoadedFlags_TagsIDs;
/*     */   
/*     */   public EditorMap_FormableCivFormable() {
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
/*     */     //   61: getstatic aoc/kingdoms/lukasz/jakowski/CFG.PADDING : I
/*     */     //   64: iconst_2
/*     */     //   65: imul
/*     */     //   66: istore #4
/*     */     //   68: getstatic aoc/kingdoms/lukasz/jakowski/CFG.PADDING : I
/*     */     //   71: iconst_2
/*     */     //   72: imul
/*     */     //   73: istore #5
/*     */     //   75: getstatic aoc/kingdoms/lukasz/jakowski/CFG.PADDING : I
/*     */     //   78: iconst_2
/*     */     //   79: imul
/*     */     //   80: istore #6
/*     */     //   82: iload #6
/*     */     //   84: istore #7
/*     */     //   86: getstatic aoc/kingdoms/lukasz/jakowski/CFG.PADDING : I
/*     */     //   89: iconst_4
/*     */     //   90: imul
/*     */     //   91: istore #8
/*     */     //   93: aload_0
/*     */     //   94: new java/util/ArrayList
/*     */     //   97: dup
/*     */     //   98: invokespecial <init> : ()V
/*     */     //   101: putfield lCivsTags : Ljava/util/List;
/*     */     //   104: iconst_1
/*     */     //   105: putstatic aoc/kingdoms/lukasz/menusScenarioEditor/ScenarioCivilizations.listOfAllCivs : Z
/*     */     //   108: ldc ''
/*     */     //   110: putstatic aoc/kingdoms/lukasz/menusEditor/GameCivs.sSearch : Ljava/lang/String;
/*     */     //   113: aload_1
/*     */     //   114: new aoc/kingdoms/lukasz/menusMapEditor/EditorMap_FormableCivFormable$1
/*     */     //   117: dup
/*     */     //   118: aload_0
/*     */     //   119: getstatic aoc/kingdoms/lukasz/jakowski/Game.lang : Laoc/kingdoms/lukasz/jakowski/LanguageManager;
/*     */     //   122: ldc 'SelectCivilization'
/*     */     //   124: invokevirtual get : (Ljava/lang/String;)Ljava/lang/String;
/*     */     //   127: iconst_1
/*     */     //   128: iconst_m1
/*     */     //   129: iload_2
/*     */     //   130: iload #6
/*     */     //   132: getstatic aoc/kingdoms/lukasz/jakowski/CFG.LEFT_MENU_WIDTH : I
/*     */     //   135: iload_2
/*     */     //   136: iconst_2
/*     */     //   137: imul
/*     */     //   138: isub
/*     */     //   139: iconst_1
/*     */     //   140: invokespecial <init> : (Laoc/kingdoms/lukasz/menusMapEditor/EditorMap_FormableCivFormable;Ljava/lang/String;IIIIIZ)V
/*     */     //   143: invokeinterface add : (Ljava/lang/Object;)Z
/*     */     //   148: pop
/*     */     //   149: iload #7
/*     */     //   151: aload_1
/*     */     //   152: aload_1
/*     */     //   153: invokeinterface size : ()I
/*     */     //   158: iconst_1
/*     */     //   159: isub
/*     */     //   160: invokeinterface get : (I)Ljava/lang/Object;
/*     */     //   165: checkcast aoc/kingdoms/lukasz/menu_element/MenuElement
/*     */     //   168: invokevirtual getHeight : ()I
/*     */     //   171: iload #6
/*     */     //   173: iadd
/*     */     //   174: iadd
/*     */     //   175: istore #7
/*     */     //   177: aload_1
/*     */     //   178: new aoc/kingdoms/lukasz/menusMapEditor/EditorMap_FormableCivFormable$2
/*     */     //   181: dup
/*     */     //   182: aload_0
/*     */     //   183: new java/lang/StringBuilder
/*     */     //   186: dup
/*     */     //   187: invokespecial <init> : ()V
/*     */     //   190: getstatic aoc/kingdoms/lukasz/jakowski/Game.lang : Laoc/kingdoms/lukasz/jakowski/LanguageManager;
/*     */     //   193: ldc 'Capital'
/*     */     //   195: invokevirtual get : (Ljava/lang/String;)Ljava/lang/String;
/*     */     //   198: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
/*     */     //   201: ldc ': '
/*     */     //   203: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
/*     */     //   206: getstatic aoc/kingdoms/lukasz/map/FormableCivManager.activeFormableCiv : Laoc/kingdoms/lukasz/map/FormableCivManager$FormableCiv;
/*     */     //   209: getfield CapitalProvinceID : I
/*     */     //   212: iflt -> 230
/*     */     //   215: getstatic aoc/kingdoms/lukasz/map/FormableCivManager.activeFormableCiv : Laoc/kingdoms/lukasz/map/FormableCivManager$FormableCiv;
/*     */     //   218: getfield CapitalProvinceID : I
/*     */     //   221: invokestatic getProvince : (I)Laoc/kingdoms/lukasz/map/province/Province;
/*     */     //   224: invokevirtual getProvinceName : ()Ljava/lang/String;
/*     */     //   227: goto -> 238
/*     */     //   230: getstatic aoc/kingdoms/lukasz/jakowski/Game.lang : Laoc/kingdoms/lukasz/jakowski/LanguageManager;
/*     */     //   233: ldc 'None'
/*     */     //   235: invokevirtual get : (Ljava/lang/String;)Ljava/lang/String;
/*     */     //   238: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
/*     */     //   241: invokevirtual toString : ()Ljava/lang/String;
/*     */     //   244: iconst_1
/*     */     //   245: iconst_m1
/*     */     //   246: iload_2
/*     */     //   247: iload #7
/*     */     //   249: getstatic aoc/kingdoms/lukasz/jakowski/CFG.LEFT_MENU_WIDTH : I
/*     */     //   252: iload_2
/*     */     //   253: iconst_2
/*     */     //   254: imul
/*     */     //   255: isub
/*     */     //   256: iconst_1
/*     */     //   257: invokespecial <init> : (Laoc/kingdoms/lukasz/menusMapEditor/EditorMap_FormableCivFormable;Ljava/lang/String;IIIIIZ)V
/*     */     //   260: invokeinterface add : (Ljava/lang/Object;)Z
/*     */     //   265: pop
/*     */     //   266: iload #7
/*     */     //   268: aload_1
/*     */     //   269: aload_1
/*     */     //   270: invokeinterface size : ()I
/*     */     //   275: iconst_1
/*     */     //   276: isub
/*     */     //   277: invokeinterface get : (I)Ljava/lang/Object;
/*     */     //   282: checkcast aoc/kingdoms/lukasz/menu_element/MenuElement
/*     */     //   285: invokevirtual getHeight : ()I
/*     */     //   288: iload #6
/*     */     //   290: iadd
/*     */     //   291: iadd
/*     */     //   292: istore #7
/*     */     //   294: new java/util/ArrayList
/*     */     //   297: dup
/*     */     //   298: invokespecial <init> : ()V
/*     */     //   301: astore #9
/*     */     //   303: new java/util/ArrayList
/*     */     //   306: dup
/*     */     //   307: invokespecial <init> : ()V
/*     */     //   310: astore #10
/*     */     //   312: getstatic aoc/kingdoms/lukasz/map/FormableCivManager.activeFormableCiv : Laoc/kingdoms/lukasz/map/FormableCivManager$FormableCiv;
/*     */     //   315: getfield FormableCivTag : Ljava/lang/String;
/*     */     //   318: ifnull -> 355
/*     */     //   321: aload #9
/*     */     //   323: getstatic aoc/kingdoms/lukasz/jakowski/Game.lang : Laoc/kingdoms/lukasz/jakowski/LanguageManager;
/*     */     //   326: getstatic aoc/kingdoms/lukasz/map/FormableCivManager.activeFormableCiv : Laoc/kingdoms/lukasz/map/FormableCivManager$FormableCiv;
/*     */     //   329: getfield FormableCivTag : Ljava/lang/String;
/*     */     //   332: invokevirtual getCiv : (Ljava/lang/String;)Ljava/lang/String;
/*     */     //   335: invokeinterface add : (Ljava/lang/Object;)Z
/*     */     //   340: pop
/*     */     //   341: aload #10
/*     */     //   343: getstatic aoc/kingdoms/lukasz/map/FormableCivManager.activeFormableCiv : Laoc/kingdoms/lukasz/map/FormableCivManager$FormableCiv;
/*     */     //   346: getfield FormableCivTag : Ljava/lang/String;
/*     */     //   349: invokeinterface add : (Ljava/lang/Object;)Z
/*     */     //   354: pop
/*     */     //   355: aload #9
/*     */     //   357: invokeinterface size : ()I
/*     */     //   362: ifle -> 635
/*     */     //   365: iconst_0
/*     */     //   366: istore #11
/*     */     //   368: iconst_1
/*     */     //   369: istore #12
/*     */     //   371: iload #12
/*     */     //   373: aload #9
/*     */     //   375: invokeinterface size : ()I
/*     */     //   380: if_icmpge -> 423
/*     */     //   383: aload #9
/*     */     //   385: iload #11
/*     */     //   387: invokeinterface get : (I)Ljava/lang/Object;
/*     */     //   392: checkcast java/lang/String
/*     */     //   395: aload #9
/*     */     //   397: iload #12
/*     */     //   399: invokeinterface get : (I)Ljava/lang/Object;
/*     */     //   404: checkcast java/lang/String
/*     */     //   407: invokestatic compareAlphabetic_TwoString : (Ljava/lang/String;Ljava/lang/String;)Z
/*     */     //   410: ifeq -> 417
/*     */     //   413: iload #12
/*     */     //   415: istore #11
/*     */     //   417: iinc #12, 1
/*     */     //   420: goto -> 371
/*     */     //   423: aload_1
/*     */     //   424: new aoc/kingdoms/lukasz/menusMapEditor/EditorMap_FormableCivFormable$3
/*     */     //   427: dup
/*     */     //   428: aload_0
/*     */     //   429: new java/lang/StringBuilder
/*     */     //   432: dup
/*     */     //   433: invokespecial <init> : ()V
/*     */     //   436: getstatic aoc/kingdoms/lukasz/jakowski/Game.lang : Laoc/kingdoms/lukasz/jakowski/LanguageManager;
/*     */     //   439: aload #10
/*     */     //   441: iload #11
/*     */     //   443: invokeinterface get : (I)Ljava/lang/Object;
/*     */     //   448: checkcast java/lang/String
/*     */     //   451: invokevirtual getCiv : (Ljava/lang/String;)Ljava/lang/String;
/*     */     //   454: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
/*     */     //   457: ldc ' ['
/*     */     //   459: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
/*     */     //   462: aload #10
/*     */     //   464: iload #11
/*     */     //   466: invokeinterface get : (I)Ljava/lang/Object;
/*     */     //   471: checkcast java/lang/String
/*     */     //   474: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
/*     */     //   477: ldc ']'
/*     */     //   479: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
/*     */     //   482: invokevirtual toString : ()Ljava/lang/String;
/*     */     //   485: iconst_1
/*     */     //   486: getstatic aoc/kingdoms/lukasz/jakowski/CFG.PADDING : I
/*     */     //   489: bipush #6
/*     */     //   491: imul
/*     */     //   492: getstatic aoc/kingdoms/lukasz/jakowski/CFG.CIV_FLAG_WIDTH : I
/*     */     //   495: iadd
/*     */     //   496: iload_2
/*     */     //   497: iload #7
/*     */     //   499: getstatic aoc/kingdoms/lukasz/jakowski/CFG.LEFT_MENU_WIDTH : I
/*     */     //   502: iload_2
/*     */     //   503: iconst_2
/*     */     //   504: imul
/*     */     //   505: isub
/*     */     //   506: getstatic aoc/kingdoms/lukasz/jakowski/CFG.BUTTON_HEIGHT : I
/*     */     //   509: isub
/*     */     //   510: iconst_1
/*     */     //   511: invokespecial <init> : (Laoc/kingdoms/lukasz/menusMapEditor/EditorMap_FormableCivFormable;Ljava/lang/String;IIIIIZ)V
/*     */     //   514: invokeinterface add : (Ljava/lang/Object;)Z
/*     */     //   519: pop
/*     */     //   520: aload_1
/*     */     //   521: new aoc/kingdoms/lukasz/menusMapEditor/EditorMap_FormableCivFormable$4
/*     */     //   524: dup
/*     */     //   525: aload_0
/*     */     //   526: ldc ''
/*     */     //   528: iconst_1
/*     */     //   529: getstatic aoc/kingdoms/lukasz/jakowski/CFG.PADDING : I
/*     */     //   532: iconst_2
/*     */     //   533: imul
/*     */     //   534: iload_2
/*     */     //   535: getstatic aoc/kingdoms/lukasz/jakowski/CFG.LEFT_MENU_WIDTH : I
/*     */     //   538: iadd
/*     */     //   539: iload_2
/*     */     //   540: iconst_2
/*     */     //   541: imul
/*     */     //   542: isub
/*     */     //   543: getstatic aoc/kingdoms/lukasz/jakowski/CFG.BUTTON_HEIGHT : I
/*     */     //   546: isub
/*     */     //   547: iload #7
/*     */     //   549: getstatic aoc/kingdoms/lukasz/jakowski/CFG.BUTTON_HEIGHT : I
/*     */     //   552: iconst_1
/*     */     //   553: invokespecial <init> : (Laoc/kingdoms/lukasz/menusMapEditor/EditorMap_FormableCivFormable;Ljava/lang/String;IIIIIZ)V
/*     */     //   556: invokeinterface add : (Ljava/lang/Object;)Z
/*     */     //   561: pop
/*     */     //   562: iload #7
/*     */     //   564: aload_1
/*     */     //   565: aload_1
/*     */     //   566: invokeinterface size : ()I
/*     */     //   571: iconst_1
/*     */     //   572: isub
/*     */     //   573: invokeinterface get : (I)Ljava/lang/Object;
/*     */     //   578: checkcast aoc/kingdoms/lukasz/menu_element/MenuElement
/*     */     //   581: invokevirtual getHeight : ()I
/*     */     //   584: iload #6
/*     */     //   586: iadd
/*     */     //   587: iadd
/*     */     //   588: istore #7
/*     */     //   590: aload_0
/*     */     //   591: getfield lCivsTags : Ljava/util/List;
/*     */     //   594: aload #10
/*     */     //   596: iload #11
/*     */     //   598: invokeinterface get : (I)Ljava/lang/Object;
/*     */     //   603: checkcast java/lang/String
/*     */     //   606: invokeinterface add : (Ljava/lang/Object;)Z
/*     */     //   611: pop
/*     */     //   612: aload #9
/*     */     //   614: iload #11
/*     */     //   616: invokeinterface remove : (I)Ljava/lang/Object;
/*     */     //   621: pop
/*     */     //   622: aload #10
/*     */     //   624: iload #11
/*     */     //   626: invokeinterface remove : (I)Ljava/lang/Object;
/*     */     //   631: pop
/*     */     //   632: goto -> 355
/*     */     //   635: goto -> 645
/*     */     //   638: astore #11
/*     */     //   640: aload #11
/*     */     //   642: invokestatic exceptionStack : (Ljava/lang/Throwable;)V
/*     */     //   645: aload_0
/*     */     //   646: new aoc/kingdoms/lukasz/menu/menuTitle/MenuTitle
/*     */     //   649: dup
/*     */     //   650: ldc ''
/*     */     //   652: fconst_1
/*     */     //   653: iload_3
/*     */     //   654: iconst_1
/*     */     //   655: iconst_0
/*     */     //   656: invokespecial <init> : (Ljava/lang/String;FIZZ)V
/*     */     //   659: iload #4
/*     */     //   661: iload_3
/*     */     //   662: iload #5
/*     */     //   664: iadd
/*     */     //   665: getstatic aoc/kingdoms/lukasz/jakowski/CFG.LEFT_MENU_WIDTH : I
/*     */     //   668: iload #7
/*     */     //   670: getstatic aoc/kingdoms/lukasz/jakowski/CFG.GAME_HEIGHT : I
/*     */     //   673: iload #5
/*     */     //   675: isub
/*     */     //   676: iload_3
/*     */     //   677: isub
/*     */     //   678: getstatic aoc/kingdoms/lukasz/jakowski/Game.mapBG : Laoc/kingdoms/lukasz/map/map/MapBG;
/*     */     //   681: getfield minimapOfCivilizations : Laoc/kingdoms/lukasz/textures/Image;
/*     */     //   684: invokevirtual getHeight : ()I
/*     */     //   687: isub
/*     */     //   688: invokestatic getPadding : ()I
/*     */     //   691: iconst_2
/*     */     //   692: imul
/*     */     //   693: isub
/*     */     //   694: getstatic aoc/kingdoms/lukasz/jakowski/CFG.TEXT_HEIGHT : I
/*     */     //   697: isub
/*     */     //   698: getstatic aoc/kingdoms/lukasz/jakowski/CFG.PADDING : I
/*     */     //   701: bipush #7
/*     */     //   703: imul
/*     */     //   704: isub
/*     */     //   705: invokestatic min : (II)I
/*     */     //   708: aload_1
/*     */     //   709: iconst_1
/*     */     //   710: invokevirtual initMenu : (Laoc/kingdoms/lukasz/menu/menuTitle/MenuTitle;IIIILjava/util/List;Z)V
/*     */     //   713: return
/*     */     // Line number table:
/*     */     //   Java source line number -> byte code offset
/*     */     //   #36	-> 0
/*     */     //   #30	-> 4
/*     */     //   #31	-> 10
/*     */     //   #33	-> 15
/*     */     //   #34	-> 26
/*     */     //   #37	-> 37
/*     */     //   #39	-> 45
/*     */     //   #40	-> 51
/*     */     //   #42	-> 61
/*     */     //   #43	-> 68
/*     */     //   #45	-> 75
/*     */     //   #46	-> 82
/*     */     //   #48	-> 86
/*     */     //   #50	-> 93
/*     */     //   #52	-> 104
/*     */     //   #53	-> 108
/*     */     //   #55	-> 113
/*     */     //   #62	-> 149
/*     */     //   #64	-> 177
/*     */     //   #75	-> 266
/*     */     //   #77	-> 294
/*     */     //   #78	-> 303
/*     */     //   #81	-> 312
/*     */     //   #82	-> 321
/*     */     //   #83	-> 341
/*     */     //   #87	-> 355
/*     */     //   #88	-> 365
/*     */     //   #90	-> 368
/*     */     //   #91	-> 383
/*     */     //   #92	-> 413
/*     */     //   #90	-> 417
/*     */     //   #96	-> 423
/*     */     //   #99	-> 520
/*     */     //   #106	-> 562
/*     */     //   #108	-> 590
/*     */     //   #110	-> 612
/*     */     //   #111	-> 622
/*     */     //   #112	-> 632
/*     */     //   #115	-> 635
/*     */     //   #113	-> 638
/*     */     //   #114	-> 640
/*     */     //   #119	-> 645
/*     */     //   #120	-> 713
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   371	52	12	i	I
/*     */     //   368	264	11	toAddID	I
/*     */     //   640	5	11	ex	Ljava/lang/Exception;
/*     */     //   0	714	0	this	Laoc/kingdoms/lukasz/menusMapEditor/EditorMap_FormableCivFormable;
/*     */     //   45	669	1	menuElements	Ljava/util/List;
/*     */     //   51	663	2	paddingLeft	I
/*     */     //   61	653	3	titleHeight	I
/*     */     //   68	646	4	menuX	I
/*     */     //   75	639	5	menuY	I
/*     */     //   82	632	6	buttonYPadding	I
/*     */     //   86	628	7	buttonY	I
/*     */     //   93	621	8	textPosX	I
/*     */     //   303	411	9	lTempNames	Ljava/util/List;
/*     */     //   312	402	10	lTempTags	Ljava/util/List;
/*     */     // Local variable type table:
/*     */     //   start	length	slot	name	signature
/*     */     //   45	669	1	menuElements	Ljava/util/List<Laoc/kingdoms/lukasz/menu_element/MenuElement;>;
/*     */     //   303	411	9	lTempNames	Ljava/util/List<Ljava/lang/String;>;
/*     */     //   312	402	10	lTempTags	Ljava/util/List<Ljava/lang/String;>;
/*     */     // Exception table:
/*     */     //   from	to	target	type
/*     */     //   355	635	638	java/lang/Exception
/*     */   }
/*     */   
/*     */   public final void drawEditorMenuBG(SpriteBatch oSB, int iX, int iY, int iWidth, int iHeight, int iTranslateX, int iTranslateY) {
/* 125 */     Renderer.drawBoxCorner(oSB, iX + iTranslateX, iY - getTitle().getHeight() + iTranslateY, iWidth, iHeight + getTitle().getHeight() + CFG.PADDING);
/* 126 */     Renderer.drawBox_EDGE_TOP_LR(oSB, Images.mainBox, iX + iTranslateX, iY + iTranslateY, iWidth, iHeight + CFG.PADDING, true);
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 131 */     drawEditorMenuBG(oSB, getPosX(), getPosY(), getWidth(), getHeight(), iTranslateX, iTranslateY);
/* 132 */     beginClip(oSB, iTranslateX, iTranslateY, menuIsActive);
/* 133 */     drawMenu(oSB, iTranslateX, iTranslateY, menuIsActive);
/*     */     
/*     */     try {
/* 136 */       for (int i = 2; i < getMenuElementsSize(); i += 2) {
/* 137 */         if (getMenuElement(i).getIsInView()) {
/* 138 */           ((Image)this.lFlags.get(getFlagID((i - 2) / 2))).draw(oSB, getPosX() + getMenuElement(i).getPosX() + CFG.PADDING * 3 + iTranslateX, getMenuElement(i).getPosY() + getMenuPosY() + getMenuElement(i).getHeight() / 2 - CFG.CIV_FLAG_HEIGHT / 2 + iTranslateY, CFG.CIV_FLAG_WIDTH, CFG.CIV_FLAG_HEIGHT);
/* 139 */           ImageManager.getImage(Images.flag_rect).draw(oSB, getPosX() + getMenuElement(i).getPosX() + CFG.PADDING * 3 + iTranslateX, getMenuElement(i).getPosY() + getMenuPosY() + getMenuElement(i).getHeight() / 2 - CFG.CIV_FLAG_HEIGHT / 2 + iTranslateY);
/*     */         } 
/*     */       } 
/* 142 */     } catch (Exception exception) {}
/*     */ 
/*     */ 
/*     */     
/* 146 */     endClip(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void updateLanguage() {
/* 153 */     super.updateLanguage();
/*     */     
/* 155 */     getTitle().setText(Game.lang.get("FormableCivilization"));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void updateMenuElements_IsInView() {
/* 162 */     super.updateMenuElements_IsInView();
/*     */     
/* 164 */     int tempRandomButton = 2;
/*     */ 
/*     */     
/* 167 */     for (int i = tempRandomButton; i < getMenuElementsSize(); i += 2) {
/* 168 */       int tempTagID = getIsLoaded(this.lCivsTags.get((i - tempRandomButton) / 2));
/*     */       
/* 170 */       if (getMenuElement(i).getIsInView()) {
/* 171 */         if (tempTagID < 0) {
/* 172 */           loadFlag((i - tempRandomButton) / 2);
/*     */         
/*     */         }
/*     */       }
/* 176 */       else if (tempTagID >= 0) {
/* 177 */         ((Image)this.lFlags.get(tempTagID)).getTexture().dispose();
/* 178 */         this.lFlags.set(tempTagID, null);
/* 179 */         this.lFlags.remove(tempTagID);
/* 180 */         this.lLoadedFlags_TagsIDs.remove(tempTagID);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private final int getIsLoaded(String nCivTag) {
/* 187 */     for (int i = 0; i < this.lLoadedFlags_TagsIDs.size(); i++) {
/* 188 */       if (((String)this.lCivsTags.get(((Integer)this.lLoadedFlags_TagsIDs.get(i)).intValue())).equals(nCivTag)) {
/* 189 */         return i;
/*     */       }
/*     */     } 
/*     */     
/* 193 */     return -1;
/*     */   }
/*     */   
/*     */   private final int getFlagID(int nCivTagID) {
/* 197 */     for (int i = 0; i < this.lLoadedFlags_TagsIDs.size(); i++) {
/* 198 */       if (((Integer)this.lLoadedFlags_TagsIDs.get(i)).intValue() == nCivTagID) {
/* 199 */         return i;
/*     */       }
/*     */     } 
/*     */     
/* 203 */     return 0;
/*     */   }
/*     */   
/*     */   private final void loadFlag(int nCivTagID) {
/*     */     try {
/*     */       try {
/*     */         try {
/* 210 */           this.lFlags.add(new Image(new Texture(FileManager.loadFile("gfx/flags/" + (String)this.lCivsTags.get(nCivTagID) + ".png")), Texture.TextureFilter.Nearest));
/* 211 */         } catch (GdxRuntimeException e) {
/* 212 */           this.lFlags.add(new Image(new Texture(FileManager.loadFile("gfx/flags/" + Game.ideologiesManager.getRealTag(this.lCivsTags.get(nCivTagID)) + ".png")), Texture.TextureFilter.Nearest));
/*     */         } 
/* 214 */       } catch (GdxRuntimeException ex) {
/*     */         try {
/* 216 */           this.lFlags.add(new Image(new Texture(FileManager.loadFile("gfx/flagsXH/" + (String)this.lCivsTags.get(nCivTagID) + ".png")), Texture.TextureFilter.Nearest));
/* 217 */         } catch (GdxRuntimeException e) {
/* 218 */           this.lFlags.add(new Image(new Texture(FileManager.loadFile("gfx/flagsXH/" + Game.ideologiesManager.getRealTag(this.lCivsTags.get(nCivTagID)) + ".png")), Texture.TextureFilter.Nearest));
/*     */         } 
/*     */       } 
/* 221 */     } catch (GdxRuntimeException e) {
/* 222 */       this.lFlags.add(new Image(new Texture(FileManager.loadFile("gfx/flags/ran.png")), Texture.TextureFilter.Nearest));
/*     */     } 
/* 224 */     this.lLoadedFlags_TagsIDs.add(Integer.valueOf(nCivTagID));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setVisible(boolean visible) {
/* 230 */     super.setVisible(visible);
/*     */     
/* 232 */     if (!visible) {
/* 233 */       disposeData();
/*     */     }
/*     */   }
/*     */   
/*     */   public void disposeData() {
/* 238 */     for (int i = 0; i < this.lFlags.size(); i++) {
/* 239 */       ((Image)this.lFlags.get(i)).getTexture().dispose();
/*     */     }
/*     */     
/* 242 */     this.lFlags.clear();
/* 243 */     this.lLoadedFlags_TagsIDs.clear();
/* 244 */     this.lCivsTags.clear();
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusMapEditor\EditorMap_FormableCivFormable.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */