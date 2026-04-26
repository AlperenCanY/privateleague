/*     */ package aoc.kingdoms.lukasz.menu;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.map.map.MapModeManager;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Right.InGame_Right;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ 
/*     */ 
/*     */ public class Colors
/*     */ {
/*  11 */   public static Color COLOR_TITLE = new Color(0.70980394F, 0.17254902F, 0.1254902F, 1.0F);
/*     */   
/*  13 */   public static Color COLOR_GRADIENT_TITLE_BLUE = new Color(0.105882354F, 0.16078432F, 0.2901961F, 0.775F);
/*     */   
/*  15 */   public static Color COLOR_BOX_HOVER = new Color(0.3529412F, 0.27450982F, 0.33333334F, 1.0F);
/*  16 */   public static Color COLOR_BOX_ACTIVE = new Color(0.5686275F, 0.47058824F, 0.5294118F, 1.0F);
/*     */   
/*  18 */   public static Color COLOR_STATS_RECT_BG = new Color(0.078431375F, 0.039215688F, 0.09803922F, 1.0F);
/*  19 */   public static Color COLOR_STATS_RECT_BG_RED = new Color(0.13725491F, 0.078431375F, 0.09803922F, 1.0F);
/*  20 */   public static Color COLOR_STATS_RECT_BG_RED_OVER = new Color(0.09803922F, 0.05882353F, 0.078431375F, 1.0F);
/*     */   
/*  22 */   public static Color COLOR_GRADIENT_OVER_BG_RED = new Color(0.14117648F, 0.07450981F, 0.09411765F, 1.0F);
/*  23 */   public static Color COLOR_GRADIENT_OVER_BG_RED_OVER = new Color(0.21960784F, 0.09411765F, 0.10980392F, 1.0F);
/*     */   
/*  25 */   public static Color COLOR_GRAY = new Color(0.13725491F, 0.14117648F, 0.16470589F, 1.0F);
/*  26 */   public static Color COLOR_GRAY2 = new Color(0.09803922F, 0.11764706F, 0.18039216F, 1.0F);
/*     */   
/*  28 */   public static Color COLOR_GRADIENT_OVER_BLUE = new Color(0.078431375F, 0.13725491F, 0.1764706F, 0.75F);
/*  29 */   public static Color COLOR_GRADIENT_OVER_BLUE2 = new Color(0.039215688F, 0.09803922F, 0.13725491F, 0.75F);
/*  30 */   public static Color COLOR_GRADIENT_OVER_BLUE3 = new Color(0.11764706F, 0.19607843F, 0.29411766F, 0.75F);
/*  31 */   public static Color COLOR_GRADIENT_BG_BLUE = new Color(0.039215688F, 0.05882353F, 0.11764706F, 0.75F);
/*     */   
/*  33 */   public static Color COLOR_GRADIENT_OVER_GREEN = new Color(0.13725491F, 0.21568628F, 0.15686275F, 0.75F);
/*  34 */   public static Color COLOR_GRADIENT_BG_GREEN = new Color(0.078431375F, 0.11764706F, 0.09803922F, 0.75F);
/*     */   
/*  36 */   public static Color COLOR_GRADIENT_OVER_INFO = new Color(0.078431375F, 0.13725491F, 0.1764706F, 0.75F);
/*  37 */   public static Color COLOR_GRADIENT_BG_INFO = new Color(0.039215688F, 0.05882353F, 0.11764706F, 0.75F);
/*     */   
/*  39 */   public static Color COLOR_GRADIENT_OVER = new Color(0.16862746F, 0.08627451F, 0.10980392F, 0.75F);
/*  40 */   public static Color COLOR_GRADIENT_BG = new Color(0.09019608F, 0.047058824F, 0.05882353F, 0.75F);
/*     */   
/*  42 */   public static Color COLOR_UNKNOWN = new Color(0.0F, 0.0F, 0.0F, 1.0F);
/*  43 */   public static Color COLOR_BOX_FRAME = new Color(0.50980395F, 0.42352942F, 0.23529412F, 1.0F);
/*  44 */   public static Color COLOR_BOX_FRAME2 = new Color(0.77254903F, 0.6117647F, 0.2627451F, 1.0F);
/*     */   
/*  46 */   public static Color COLOR_BOX_GOLD = new Color(0.5686275F, 0.49019608F, 0.2901961F, 1.0F);
/*  47 */   public static Color COLOR_LOGO = new Color(0.69803923F, 0.54901963F, 0.23529412F, 1.0F);
/*     */   
/*  49 */   public static Color COLOR_TEXT_TITLE = new Color(0.9607843F, 0.9607843F, 0.88235295F, 1.0F);
/*  50 */   public static Color COLOR_TEXT_DESC = new Color(0.7647059F, 0.7647059F, 0.7254902F, 1.0F);
/*  51 */   public static Color COLOR_TEXT_DESC_RIGHT = new Color(0.64705884F, 0.64705884F, 0.60784316F, 1.0F);
/*     */   
/*  53 */   public static Color COLOR_TEXT_GOLD = new Color(0.7647059F, 0.5686275F, 0.1764706F, 1.0F);
/*     */   
/*  55 */   public static Color COLOR_TEXT_RESEARCH = new Color(0.4F, 0.6F, 0.8F, 1.0F);
/*     */   
/*  57 */   public static Color COLOR_TEXT_POSITIVE = new Color(0.27450982F, 0.50980395F, 0.23529412F, 1.0F);
/*  58 */   public static Color COLOR_TEXT_NEGATIVE = new Color(0.9607843F, 0.29411766F, 0.29411766F, 1.0F);
/*     */ 
/*     */ 
/*     */   
/*  62 */   public static Color BUTTON_BUILDING_COLORS_STATS = new Color(0.039215688F, 0.05882353F, 0.09803922F, 0.6F);
/*     */ 
/*     */ 
/*     */   
/*  66 */   public static Color COLOR_NOTIFICATION_BG = new Color(0.039215688F, 0.05882353F, 0.11764706F, 0.75F);
/*  67 */   public static Color COLOR_NOTIFICATION_OVER = new Color(0.13725491F, 0.15686275F, 0.21568628F, 0.75F);
/*     */   
/*  69 */   public static Color COLOR_NOTIFICATION_BG_GREEN = new Color(0.078431375F, 0.11764706F, 0.09803922F, 0.75F);
/*  70 */   public static Color COLOR_NOTIFICATION_OVER_GREEN = new Color(0.13725491F, 0.21568628F, 0.15686275F, 0.75F);
/*     */   
/*  72 */   public static Color COLOR_NOTIFICATION_BG_RED = new Color(0.14117648F, 0.07450981F, 0.09411765F, 1.0F);
/*  73 */   public static Color COLOR_NOTIFICATION_OVER_RED = new Color(0.27450982F, 0.10980392F, 0.10980392F, 0.75F);
/*     */ 
/*     */ 
/*     */   
/*  77 */   public static Color HOVER_TITLE = new Color(0.9764706F, 0.99215686F, 1.0F, 1.0F);
/*  78 */   public static Color HOVER_TITLE_2 = new Color(0.972549F, 0.92941177F, 0.8980392F, 1.0F);
/*     */   
/*  80 */   public static Color HOVER_IMPORTANT = new Color(0.98039216F, 0.98039216F, 0.84313726F, 1.0F);
/*     */   
/*  82 */   public static Color HOVER_LEFT = new Color(0.92156863F, 0.92156863F, 0.88235295F, 1.0F);
/*  83 */   public static Color HOVER_LEFT2 = new Color(0.7647059F, 0.7647059F, 0.7647059F, 1.0F);
/*  84 */   public static Color HOVER_RIGHT = new Color(0.6862745F, 0.6862745F, 0.6862745F, 1.0F);
/*  85 */   public static Color HOVER_RIGHT2 = new Color(0.5294118F, 0.5294118F, 0.5294118F, 1.0F);
/*  86 */   public static Color HOVER_RIGHT3 = new Color(0.33333334F, 0.33333334F, 0.33333334F, 1.0F);
/*     */   
/*  88 */   public static Color HOVER_GOLD = new Color(0.8039216F, 0.6666667F, 0.27450982F, 1.0F);
/*  89 */   public static Color HOVER_YELLOW = new Color(0.8627451F, 0.9019608F, 0.54901963F, 1.0F);
/*     */   
/*  91 */   public static Color HOVER_POSITIVE = new Color(0.27450982F, 0.50980395F, 0.23529412F, 1.0F);
/*  92 */   public static Color HOVER_NEGATIVE = new Color(0.70980394F, 0.17254902F, 0.1254902F, 1.0F);
/*  93 */   public static Color HOVER_NEUTRAL = new Color(0.8235294F, 0.8235294F, 0.78431374F, 1.0F);
/*     */   
/*  95 */   public static Color HOVER_ATTACK = new Color(0.70980394F, 0.17254902F, 0.1254902F, 1.0F);
/*  96 */   public static Color HOVER_DEFENSE = new Color(0.05882353F, 0.49019608F, 0.6666667F, 1.0F);
/*     */   
/*  98 */   public static Color HOVER_LINE1 = new Color(0.06666667F, 0.07450981F, 0.09019608F, 1.0F);
/*  99 */   public static Color HOVER_LINE2 = new Color(0.16862746F, 0.1764706F, 0.1882353F, 1.0F);
/*     */ 
/*     */ 
/*     */   
/* 103 */   public static Color COLOR_TOP_STATS2 = new Color(0.92156863F, 0.9411765F, 0.8627451F, 1.0F);
/* 104 */   public static Color COLOR_TOP_STATS3 = new Color(0.8627451F, 0.84313726F, 0.74509805F, 1.0F);
/* 105 */   public static Color COLOR_TOP_STATS4 = new Color(0.9019608F, 0.8627451F, 0.7254902F, 1.0F);
/* 106 */   public static Color COLOR_TOP_STATS5 = new Color(0.78431374F, 0.7647059F, 0.6666667F, 1.0F);
/*     */   
/* 108 */   public static Color COLOR_TOP_STATS = new Color(0.98039216F, 0.99607843F, 0.9411765F, 1.0F);
/* 109 */   public static Color COLOR_TOP_STATS_HOVER = new Color(0.84313726F, 0.84313726F, 0.7647059F, 1.0F);
/* 110 */   public static Color COLOR_TOP_STATS_ACTIVE = new Color(0.7254902F, 0.7254902F, 0.627451F, 1.0F);
/*     */   
/* 112 */   public static Color COLOR_TOP_STATS_RIGHT = new Color(0.627451F, 0.50980395F, 0.29411766F, 1.0F);
/* 113 */   public static Color COLOR_TOP_STATS_RIGHT_HOVER = new Color(0.84313726F, 0.84313726F, 0.7647059F, 1.0F);
/* 114 */   public static Color COLOR_TOP_STATS_RIGHT_ACTIVE = new Color(0.7254902F, 0.7254902F, 0.627451F, 1.0F);
/*     */   
/* 116 */   public static Color COLOR_TEXT_MODIFIER_POSITIVE = new Color(0.27450982F, 0.50980395F, 0.23529412F, 1.0F);
/* 117 */   public static Color COLOR_TEXT_MODIFIER_POSITIVE_HOVER = new Color(0.27450982F, 0.47058824F, 0.19607843F, 1.0F);
/* 118 */   public static Color COLOR_TEXT_MODIFIER_POSITIVE_ACTIVE = new Color(0.23529412F, 0.43137255F, 0.19607843F, 1.0F);
/*     */   
/* 120 */   public static Color COLOR_TEXT_MODIFIER_NEUTRAL = new Color(0.8235294F, 0.8235294F, 0.78431374F, 1.0F);
/* 121 */   public static Color COLOR_TEXT_MODIFIER_NEUTRAL_HOVER = new Color(0.8627451F, 0.8627451F, 0.78431374F, 1.0F);
/* 122 */   public static Color COLOR_TEXT_MODIFIER_NEUTRAL_ACTIVE = new Color(0.9019608F, 0.9019608F, 0.8627451F, 1.0F);
/*     */   
/* 124 */   public static Color COLOR_TEXT_MODIFIER_NEGATIVE = new Color(0.70980394F, 0.17254902F, 0.1254902F, 1.0F);
/* 125 */   public static Color COLOR_TEXT_MODIFIER_NEGATIVE_HOVER = new Color(0.70980394F, 0.17254902F, 0.1254902F, 1.0F);
/* 126 */   public static Color COLOR_TEXT_MODIFIER_NEGATIVE_ACTIVE = new Color(0.6509804F, 0.14117648F, 0.09411765F, 1.0F);
/*     */   
/* 128 */   public static Color COLOR_INFO_BOX = new Color(0.13725491F, 0.15686275F, 0.1764706F, 1.0F);
/*     */   
/* 130 */   public static Color COLOR_INFO_BOX2 = new Color(0.8509804F, 0.7607843F, 0.59607846F, 1.0F);
/* 131 */   public static Color COLOR_INFO_BOX2_BOT = new Color(0.47058824F, 0.4117647F, 0.37254903F, 1.0F);
/*     */ 
/*     */ 
/*     */   
/* 135 */   public static Color COLOR_INGAME_GOLD = new Color(0.87058824F, 0.85882354F, 0.12941177F, 1.0F);
/* 136 */   public static Color COLOR_INGAME_GOLD_HOVER = new Color(0.75686276F, 0.75686276F, 0.0F, 1.0F);
/* 137 */   public static Color COLOR_INGAME_GOLD_ACTIVE = new Color(0.6901961F, 0.6901961F, 0.0F, 1.0F);
/*     */   
/* 139 */   public static Color COLOR_POPULATION = new Color(0.392F, 0.533F, 0.251F, 1.0F);
/* 140 */   public static Color COLOR_POPULATION_HOVER = new Color(0.595F, 0.743F, 0.427F, 1.0F);
/* 141 */   public static Color COLOR_POPULATION_ACTIVE = new Color(0.4F, 0.51F, 0.3F, 1.0F);
/*     */   
/* 143 */   public static Color COLOR_TEXT_ECONOMY = new Color(0.776F, 0.518F, 0.227F, 1.0F);
/* 144 */   public static Color COLOR_TEXT_ECONOMY_HOVER = new Color(0.708F, 0.448F, 0.173F, 1.0F);
/* 145 */   public static Color COLOR_TEXT_ECONOMY_ACTIVE = new Color(0.552F, 0.36F, 0.141F, 1.0F);
/*     */ 
/*     */ 
/*     */   
/* 149 */   public static Color COLOR_GRADIENT = new Color(0.09803922F, 0.15686275F, 0.23529412F, 1.0F);
/* 150 */   public static Color COLOR_GRADIENT_HOVER = new Color(0.19607843F, 0.13725491F, 0.11764706F, 1.0F);
/*     */   
/* 152 */   public static Color TEXT_TOP_BOT = new Color(0.3529412F, 0.3529412F, 0.3529412F, 1.0F);
/*     */ 
/*     */ 
/*     */   
/* 156 */   public static Color TEXT_CURRENT_SITUATION = new Color(0.1254902F, 0.1254902F, 0.1254902F, 1.0F);
/* 157 */   public static Color TEXT_CURRENT_SITUATION_HOVER = new Color(0.1764706F, 0.1764706F, 0.1764706F, 1.0F);
/* 158 */   public static Color TEXT_CURRENT_SITUATION_ACTIVE = new Color(0.23529412F, 0.23529412F, 0.23529412F, 1.0F);
/*     */   
/* 160 */   public static Color BUTTON_TEXT = new Color(0.58F, 0.55F, 0.55F, 1.0F);
/* 161 */   public static Color BUTTON_TEXT_BRIGHT = new Color(0.675F, 0.65F, 0.65F, 1.0F);
/* 162 */   public static Color BUTTON_TEXT_BRIGHT2 = new Color(0.8F, 0.75F, 0.75F, 1.0F);
/* 163 */   public static Color BUTTON_TEXT_ACTIVE = new Color(0.98F, 0.98F, 0.843F, 1.0F);
/* 164 */   public static Color BUTTON_TEXT_HOVERED = new Color(0.705F, 0.705F, 0.647F, 1.0F);
/* 165 */   public static Color BUTTON_TEXT_DISABLED = new Color(0.49F, 0.49F, 0.49F, 0.5F);
/*     */   
/* 167 */   public static Color BUTTON_TEXT_DESC_SIMPLE = new Color(0.5686275F, 0.54901963F, 0.5294118F, 1.0F);
/*     */   
/* 169 */   public static Color BUTTON_TEXT2 = new Color(0.9F, 0.9F, 0.865F, 1.0F);
/* 170 */   public static Color BUTTON_TEXT_ACTIVE2 = new Color(0.92F, 0.92F, 0.85F, 1.0F);
/* 171 */   public static Color BUTTON_TEXT_HOVERED2 = new Color(0.75F, 0.75F, 0.7F, 1.0F);
/*     */   
/* 173 */   public static Color COLOR_TEXT_PIE_CHART_STATS = new Color(0.8F, 0.8F, 0.8F, 1.0F);
/*     */   
/* 175 */   public static Color COLOR_SLIDER_LEFT_BG = new Color(0.11764706F, 0.13725491F, 0.23529412F, 1.0F);
/* 176 */   public static Color COLOR_SLIDER_RIGHT_BG = new Color(0.98039216F, 0.98039216F, 0.98039216F, 1.0F);
/*     */ 
/*     */ 
/*     */   
/* 180 */   public static Color COLOR_COLOR_PICKER_RGB_BG = new Color(0.047058824F, 0.0627451F, 0.078431375F, 0.55F);
/*     */   
/* 182 */   public static Color COLOR_LOADING_SPLIT_ACTIVE = new Color(0.96862745F, 0.76862746F, 0.41960785F, 0.65F);
/* 183 */   public static Color COLOR_LOADING_SPLIT = new Color(0.77254903F, 0.6117647F, 0.2627451F, 0.35F);
/*     */ 
/*     */ 
/*     */   
/* 187 */   public static Color TECH_RESEARCHED = new Color(0.50980395F, 0.39215687F, 0.13725491F, 1.0F);
/* 188 */   public static Color TECH_RESEARCHED2 = new Color(0.78431374F, 0.627451F, 0.2627451F, 1.0F);
/* 189 */   public static Color TECH_RESEARCHED3 = new Color(0.6627451F, 0.5137255F, 0.1882353F, 1.0F);
/*     */   
/* 191 */   public static Color TECH_BLUE = new Color(0.09411765F, 0.16862746F, 0.23529412F, 1.0F);
/* 192 */   public static Color TECH_BLUE2 = new Color(0.078431375F, 0.3137255F, 0.49019608F, 1.0F);
/* 193 */   public static Color TECH_BLUE3 = new Color(0.105882354F, 0.22352941F, 0.30980393F, 1.0F);
/*     */   
/* 195 */   public static Color TECH_GRAY = new Color(0.13725491F, 0.13725491F, 0.13725491F, 1.0F);
/* 196 */   public static Color TECH_GRAY2 = new Color(0.28235295F, 0.28235295F, 0.28235295F, 1.0F);
/* 197 */   public static Color TECH_GRAY3 = new Color(0.21568628F, 0.21568628F, 0.21568628F, 1.0F);
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Color getColorButtonHover(boolean isActive, boolean isHovered) {
/* 203 */     if (isActive)
/* 204 */       return BUTTON_TEXT_ACTIVE; 
/* 205 */     if (isHovered) {
/* 206 */       return BUTTON_TEXT_HOVERED;
/*     */     }
/*     */     
/* 209 */     return BUTTON_TEXT_BRIGHT;
/*     */   }
/*     */   
/*     */   public static Color getColorButton(boolean isActive, boolean isHovered) {
/* 213 */     if (isActive) {
/* 214 */       return BUTTON_TEXT_ACTIVE;
/*     */     }
/* 216 */     if (isHovered) {
/* 217 */       return BUTTON_TEXT_HOVERED;
/*     */     }
/*     */     
/* 220 */     return BUTTON_TEXT;
/*     */   }
/*     */   
/*     */   public static Color getColorButtonHover2(boolean isActive, boolean isHovered) {
/* 224 */     if (isActive)
/* 225 */       return BUTTON_TEXT_ACTIVE; 
/* 226 */     if (isHovered) {
/* 227 */       return BUTTON_TEXT_HOVERED;
/*     */     }
/*     */     
/* 230 */     return BUTTON_TEXT_BRIGHT2;
/*     */   }
/*     */   
/*     */   public static Color getColorTopStats(boolean isActive, boolean isHovered) {
/* 234 */     if (isActive)
/* 235 */       return COLOR_TOP_STATS_ACTIVE; 
/* 236 */     if (isHovered) {
/* 237 */       return COLOR_TOP_STATS_HOVER;
/*     */     }
/*     */     
/* 240 */     return COLOR_TOP_STATS;
/*     */   }
/*     */   
/*     */   public static Color getColorTopStats_Outliner(boolean isActive, boolean isHovered) {
/* 244 */     if (isActive)
/* 245 */       return COLOR_TOP_STATS_ACTIVE; 
/* 246 */     if (isHovered) {
/* 247 */       return COLOR_TOP_STATS_HOVER;
/*     */     }
/*     */     
/* 250 */     if (InGame_Right.outlinerInView) {
/* 251 */       return COLOR_TOP_STATS;
/*     */     }
/*     */     
/* 254 */     return new Color(COLOR_TOP_STATS.r, COLOR_TOP_STATS.g, COLOR_TOP_STATS.b, 0.25F);
/*     */   }
/*     */   
/*     */   public static Color getColorTopStatsRight(boolean isActive, boolean isHovered) {
/* 258 */     if (isActive)
/* 259 */       return COLOR_TOP_STATS_RIGHT_ACTIVE; 
/* 260 */     if (isHovered) {
/* 261 */       return COLOR_TOP_STATS_RIGHT_HOVER;
/*     */     }
/*     */     
/* 264 */     return COLOR_TOP_STATS_RIGHT;
/*     */   }
/*     */   
/*     */   public static Color getColorTopStatsHover(boolean isActive, boolean isHovered) {
/* 268 */     if (isActive)
/* 269 */       return COLOR_TOP_STATS_ACTIVE; 
/* 270 */     if (isHovered) {
/* 271 */       return COLOR_TOP_STATS;
/*     */     }
/*     */     
/* 274 */     return COLOR_TOP_STATS_HOVER;
/*     */   }
/*     */   
/*     */   public static Color getColorTopStats2(boolean isActive, boolean isHovered) {
/* 278 */     if (isActive)
/* 279 */       return COLOR_TOP_STATS_ACTIVE; 
/* 280 */     if (isHovered) {
/* 281 */       return COLOR_TOP_STATS_HOVER;
/*     */     }
/*     */     
/* 284 */     return COLOR_TOP_STATS2;
/*     */   }
/*     */   
/*     */   public static Color getColorTopStats3(boolean isActive, boolean isHovered) {
/* 288 */     if (isActive)
/* 289 */       return COLOR_TOP_STATS_ACTIVE; 
/* 290 */     if (isHovered) {
/* 291 */       return COLOR_TOP_STATS_HOVER;
/*     */     }
/*     */     
/* 294 */     return COLOR_TOP_STATS3;
/*     */   }
/*     */   
/*     */   public static Color getColorTopStats4(boolean isActive, boolean isHovered) {
/* 298 */     if (isActive)
/* 299 */       return COLOR_TOP_STATS_ACTIVE; 
/* 300 */     if (isHovered) {
/* 301 */       return COLOR_TOP_STATS_HOVER;
/*     */     }
/*     */     
/* 304 */     return COLOR_TOP_STATS4;
/*     */   }
/*     */   
/*     */   public static Color getColorTopStats5(boolean isActive, boolean isHovered) {
/* 308 */     if (isActive)
/* 309 */       return COLOR_TOP_STATS_ACTIVE; 
/* 310 */     if (isHovered) {
/* 311 */       return COLOR_TOP_STATS_HOVER;
/*     */     }
/*     */     
/* 314 */     return BUTTON_TEXT;
/*     */   }
/*     */   
/*     */   public static Color getColorNeutral(boolean isActive, boolean isHovered) {
/* 318 */     if (isActive)
/* 319 */       return COLOR_TEXT_MODIFIER_NEUTRAL_ACTIVE; 
/* 320 */     if (isHovered) {
/* 321 */       return COLOR_TEXT_MODIFIER_NEUTRAL_HOVER;
/*     */     }
/*     */     
/* 324 */     return COLOR_TEXT_MODIFIER_NEUTRAL;
/*     */   }
/*     */   
/*     */   public static Color getColorPositive(boolean isActive, boolean isHovered) {
/* 328 */     if (isActive)
/* 329 */       return COLOR_TEXT_MODIFIER_POSITIVE_ACTIVE; 
/* 330 */     if (isHovered) {
/* 331 */       return COLOR_TEXT_MODIFIER_POSITIVE_HOVER;
/*     */     }
/*     */     
/* 334 */     return COLOR_TEXT_MODIFIER_POSITIVE;
/*     */   }
/*     */   
/*     */   public static Color getColorPopulation(boolean isActive, boolean isHovered) {
/* 338 */     if (isActive)
/* 339 */       return COLOR_POPULATION_ACTIVE; 
/* 340 */     if (isHovered) {
/* 341 */       return COLOR_POPULATION_HOVER;
/*     */     }
/*     */     
/* 344 */     return COLOR_POPULATION;
/*     */   }
/*     */   
/*     */   public static Color getColorEconomy(boolean isActive, boolean isHovered) {
/* 348 */     if (isActive)
/* 349 */       return COLOR_TEXT_ECONOMY_ACTIVE; 
/* 350 */     if (isHovered) {
/* 351 */       return COLOR_TEXT_ECONOMY_HOVER;
/*     */     }
/*     */     
/* 354 */     return COLOR_TEXT_ECONOMY;
/*     */   }
/*     */   
/*     */   public static Color getColorNegative(boolean isActive, boolean isHovered) {
/* 358 */     if (isActive)
/* 359 */       return COLOR_TEXT_MODIFIER_NEGATIVE_ACTIVE; 
/* 360 */     if (isHovered) {
/* 361 */       return COLOR_TEXT_MODIFIER_NEGATIVE_HOVER;
/*     */     }
/*     */     
/* 364 */     return COLOR_TEXT_MODIFIER_NEGATIVE;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/* 369 */   public static float PROVINCE_ALPHA_POPULATION = 0.5F;
/*     */   
/* 371 */   public static Color[] COLOR_POPULATION_VIEW = new Color[] { new Color(0.8627451F, 0.93333334F, 0.78039217F, PROVINCE_ALPHA_POPULATION), new Color(0.8F, 0.92941177F, 0.7372549F, PROVINCE_ALPHA_POPULATION), new Color(0.6901961F, 0.89411765F, 0.59607846F, PROVINCE_ALPHA_POPULATION), new Color(0.6117647F, 0.8666667F, 0.49019608F, PROVINCE_ALPHA_POPULATION), new Color(0.5647059F, 0.87058824F, 0.3137255F, PROVINCE_ALPHA_POPULATION), new Color(0.41568628F, 0.7921569F, 0.23529412F, PROVINCE_ALPHA_POPULATION), new Color(0.37254903F, 0.7294118F, 0.19607843F, PROVINCE_ALPHA_POPULATION), new Color(0.30588236F, 0.6039216F, 0.16078432F, PROVINCE_ALPHA_POPULATION), new Color(0.2509804F, 0.49019608F, 0.13333334F, PROVINCE_ALPHA_POPULATION), new Color(0.20392157F, 0.4F, 0.10980392F, PROVINCE_ALPHA_POPULATION), new Color(0.14509805F, 0.28627452F, 0.078431375F, PROVINCE_ALPHA_POPULATION) };
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Color getPopulationColor(int nData, float nAlpha) {
/* 386 */     return CFG.getColorStep(COLOR_POPULATION_VIEW[3], COLOR_POPULATION_VIEW[8], 
/*     */         
/* 388 */         Math.min(nData, 99) % 100, 100, nAlpha);
/*     */   }
/*     */   
/*     */   public static Color getWhiteBlackColor(int nData, float nAlpha) {
/* 392 */     return CFG.getColorStep(Color.WHITE, Color.BLUE, 
/*     */         
/* 394 */         Math.min(nData, 99) % 100, 100, nAlpha);
/*     */   }
/*     */   
/* 397 */   public static Color[] COLOR_ECONOMY = new Color[] { new Color(1.0F, 0.92156863F, 0.8F, PROVINCE_ALPHA_POPULATION), new Color(1.0F, 0.83137256F, 0.65882355F, PROVINCE_ALPHA_POPULATION), new Color(1.0F, 0.77254903F, 0.56078434F, PROVINCE_ALPHA_POPULATION), new Color(1.0F, 0.7294118F, 0.47843137F, PROVINCE_ALPHA_POPULATION), new Color(1.0F, 0.63529414F, 0.3254902F, PROVINCE_ALPHA_POPULATION), new Color(0.96862745F, 0.54509807F, 0.19215687F, PROVINCE_ALPHA_POPULATION), new Color(0.9411765F, 0.4627451F, 0.019607844F, PROVINCE_ALPHA_POPULATION), new Color(0.88235295F, 0.3882353F, 0.0627451F, PROVINCE_ALPHA_POPULATION), new Color(0.7921569F, 0.24313726F, 0.02745098F, PROVINCE_ALPHA_POPULATION), new Color(0.7137255F, 0.09803922F, 0.015686275F, PROVINCE_ALPHA_POPULATION), new Color(0.654902F, 0.08627451F, 0.011764706F, PROVINCE_ALPHA_POPULATION) };
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Color getEconomyColor(int nData, float nAlpha) {
/* 412 */     return CFG.getColorStep(COLOR_ECONOMY[2], COLOR_ECONOMY[6], 
/*     */         
/* 414 */         Math.min(nData, 99) % 100, 100, nAlpha);
/*     */   }
/*     */   
/* 417 */   public static Color[] COLOR_PROVINCE_INCOME = new Color[] { new Color(0.9882353F, 0.93333334F, 0.49411765F, PROVINCE_ALPHA_POPULATION), new Color(0.77254903F, 0.5176471F, 0.14509805F, PROVINCE_ALPHA_POPULATION) };
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Color getProvinceIncomeColor(int nData, float nAlpha) {
/* 423 */     return CFG.getColorStep(COLOR_PROVINCE_INCOME[0], COLOR_PROVINCE_INCOME[1], 
/*     */         
/* 425 */         Math.min(99, nData) % 100, 100, nAlpha);
/*     */   }
/*     */   
/* 428 */   public static Color[] COLOR_PROVINCE_INFRASTRUCTURE = new Color[] { new Color(0.8509804F, 0.7372549F, 0.5686275F, PROVINCE_ALPHA_POPULATION), new Color(0.42745098F, 0.40392157F, 0.14117648F, PROVINCE_ALPHA_POPULATION) };
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Color getProvinceInfrastructureColor(int nData, float nAlpha) {
/* 434 */     return CFG.getColorStep(COLOR_PROVINCE_INFRASTRUCTURE[0], COLOR_PROVINCE_INFRASTRUCTURE[1], 
/*     */         
/* 436 */         Math.min(99, nData) % 100, 100, nAlpha);
/*     */   }
/*     */   
/* 439 */   public static Color[] COLOR_PROVINCE_PROVINCE_VALUE = new Color[] { new Color(0.8509804F, 0.7372549F, 0.5686275F, PROVINCE_ALPHA_POPULATION), new Color(0.23137255F, 0.3254902F, 0.19607843F, PROVINCE_ALPHA_POPULATION) };
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Color getProvinceProvinceValueColor(int nData, float nAlpha) {
/* 445 */     return CFG.getColorStep(COLOR_PROVINCE_PROVINCE_VALUE[0], COLOR_PROVINCE_PROVINCE_VALUE[1], 
/*     */         
/* 447 */         Math.min(99, nData) % 100, 100, nAlpha);
/*     */   }
/*     */   
/* 450 */   public static Color[] COLOR_PROVINCE_RED = new Color[] { new Color(0.81960785F, 0.7137255F, 0.6862745F, PROVINCE_ALPHA_POPULATION), new Color(0.7058824F, 0.1764706F, 0.11764706F, PROVINCE_ALPHA_POPULATION) };
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Color getProvinceRedColor(int nData, float nAlpha) {
/* 456 */     return CFG.getColorStep(COLOR_PROVINCE_RED[0], COLOR_PROVINCE_RED[1], 
/*     */         
/* 458 */         Math.min(99, nData) % 100, 100, nAlpha);
/*     */   }
/*     */   
/* 461 */   public static Color[] COLOR_PROVINCE_MANPOWER = new Color[] { new Color(0.7058824F, 0.74509805F, 0.78431374F, PROVINCE_ALPHA_POPULATION), new Color(0.11764706F, 0.15686275F, 0.27450982F, PROVINCE_ALPHA_POPULATION) };
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Color getProvinceManpowerColor(int nData, float nAlpha) {
/* 467 */     return CFG.getColorStep(COLOR_PROVINCE_MANPOWER[0], COLOR_PROVINCE_MANPOWER[1], 
/*     */         
/* 469 */         Math.min(99, nData) % 100, 100, nAlpha);
/*     */   }
/*     */   
/* 472 */   public static Color[] COLOR_PROVINCE_DEVASTATION = new Color[] { new Color(1.0F, 0.9019608F, 0.4509804F, PROVINCE_ALPHA_POPULATION), new Color(0.9411765F, 0.23529412F, 0.039215688F, PROVINCE_ALPHA_POPULATION) };
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Color getProvinceTaxColor(int nData, float nAlpha) {
/* 478 */     return CFG.getColorStep(COLOR_PROVINCE_TAX[0], COLOR_PROVINCE_TAX[1], 
/*     */         
/* 480 */         Math.min(99, nData) % 100, 100, nAlpha);
/*     */   }
/*     */   
/* 483 */   public static Color[] COLOR_PROVINCE_TAX = new Color[] { new Color(0.91764706F, 0.8F, 0.3764706F, PROVINCE_ALPHA_POPULATION), new Color(0.6862745F, 0.5254902F, 0.19215687F, PROVINCE_ALPHA_POPULATION) };
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Color getProvinceEconomyColor(int nData, float nAlpha) {
/* 489 */     return CFG.getColorStep(COLOR_PROVINCE_ECONOMY[0], COLOR_PROVINCE_ECONOMY[1], 
/*     */         
/* 491 */         Math.min(99, nData) % 100, 100, nAlpha);
/*     */   }
/*     */   
/* 494 */   public static Color[] COLOR_PROVINCE_ECONOMY = new Color[] { new Color(1.0F, 0.83137256F, 0.65882355F, PROVINCE_ALPHA_POPULATION), new Color(0.7921569F, 0.24313726F, 0.02745098F, PROVINCE_ALPHA_POPULATION) };
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Color getProvinceFortColor(int nData, float nAlpha) {
/* 500 */     return CFG.getColorStep(COLOR_PROVINCE_FORT[0], COLOR_PROVINCE_FORT[1], 
/*     */         
/* 502 */         Math.min(99, nData) % 100, 100, nAlpha);
/*     */   }
/*     */   
/* 505 */   public static Color COLOR_PROVINCE_DEFENSE = new Color(0.28235295F, 0.36078432F, 0.36078432F, PROVINCE_ALPHA_POPULATION);
/*     */   
/* 507 */   public static Color[] COLOR_PROVINCE_FORT = new Color[] { new Color(0.8235294F, 0.8235294F, 0.78431374F, PROVINCE_ALPHA_POPULATION), new Color(0.28235295F, 0.36078432F, 0.36078432F, PROVINCE_ALPHA_POPULATION) };
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Color getProvinceDevastationColor(int nData, float nAlpha) {
/* 513 */     if (nData == 0) {
/* 514 */       return new Color(MapModeManager.PROVINCE_GRAY.r, MapModeManager.PROVINCE_GRAY.g, MapModeManager.PROVINCE_GRAY.b, nAlpha);
/*     */     }
/*     */     
/* 517 */     return CFG.getColorStep(COLOR_PROVINCE_DEVASTATION[0], COLOR_PROVINCE_DEVASTATION[1], 
/*     */         
/* 519 */         Math.min(99, nData) % 100, 100, nAlpha);
/*     */   }
/*     */   
/* 522 */   public static Color[] COLOR_PROVINCE_LOOT = new Color[] { new Color(0.972549F, 0.96862745F, 0.7647059F, PROVINCE_ALPHA_POPULATION), new Color(0.92156863F, 0.41960785F, 0.08235294F, PROVINCE_ALPHA_POPULATION) };
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Color getProvinceLootColor(int nData, float nAlpha) {
/* 528 */     if (nData == 0) {
/* 529 */       return new Color(MapModeManager.PROVINCE_GRAY.r, MapModeManager.PROVINCE_GRAY.g, MapModeManager.PROVINCE_GRAY.b, nAlpha);
/*     */     }
/*     */     
/* 532 */     return CFG.getColorStep(COLOR_PROVINCE_LOOT[0], COLOR_PROVINCE_LOOT[1], 
/*     */         
/* 534 */         Math.min(99, nData) % 100, 100, nAlpha);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu\Colors.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */