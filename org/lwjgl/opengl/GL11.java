/*       */ package org.lwjgl.opengl;
/*       */ 
/*       */ import java.nio.ByteBuffer;
/*       */ import java.nio.DoubleBuffer;
/*       */ import java.nio.FloatBuffer;
/*       */ import java.nio.IntBuffer;
/*       */ import java.nio.ShortBuffer;
/*       */ import java.util.Set;
/*       */ import javax.annotation.Nullable;
/*       */ import org.lwjgl.PointerBuffer;
/*       */ import org.lwjgl.system.Checks;
/*       */ import org.lwjgl.system.JNI;
/*       */ import org.lwjgl.system.MemoryStack;
/*       */ import org.lwjgl.system.MemoryUtil;
/*       */ import org.lwjgl.system.NativeType;
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ public class GL11
/*       */ {
/*       */   public static final int GL_ACCUM = 256;
/*       */   public static final int GL_LOAD = 257;
/*       */   public static final int GL_RETURN = 258;
/*       */   public static final int GL_MULT = 259;
/*       */   public static final int GL_ADD = 260;
/*       */   public static final int GL_NEVER = 512;
/*       */   public static final int GL_LESS = 513;
/*       */   public static final int GL_EQUAL = 514;
/*       */   public static final int GL_LEQUAL = 515;
/*       */   public static final int GL_GREATER = 516;
/*       */   public static final int GL_NOTEQUAL = 517;
/*       */   public static final int GL_GEQUAL = 518;
/*       */   public static final int GL_ALWAYS = 519;
/*       */   public static final int GL_CURRENT_BIT = 1;
/*       */   public static final int GL_POINT_BIT = 2;
/*       */   public static final int GL_LINE_BIT = 4;
/*       */   public static final int GL_POLYGON_BIT = 8;
/*       */   public static final int GL_POLYGON_STIPPLE_BIT = 16;
/*       */   public static final int GL_PIXEL_MODE_BIT = 32;
/*       */   public static final int GL_LIGHTING_BIT = 64;
/*       */   public static final int GL_FOG_BIT = 128;
/*       */   public static final int GL_DEPTH_BUFFER_BIT = 256;
/*       */   public static final int GL_ACCUM_BUFFER_BIT = 512;
/*       */   public static final int GL_STENCIL_BUFFER_BIT = 1024;
/*       */   public static final int GL_VIEWPORT_BIT = 2048;
/*       */   public static final int GL_TRANSFORM_BIT = 4096;
/*       */   public static final int GL_ENABLE_BIT = 8192;
/*       */   public static final int GL_COLOR_BUFFER_BIT = 16384;
/*       */   public static final int GL_HINT_BIT = 32768;
/*       */   public static final int GL_EVAL_BIT = 65536;
/*       */   public static final int GL_LIST_BIT = 131072;
/*       */   public static final int GL_TEXTURE_BIT = 262144;
/*       */   public static final int GL_SCISSOR_BIT = 524288;
/*       */   public static final int GL_ALL_ATTRIB_BITS = 1048575;
/*       */   public static final int GL_POINTS = 0;
/*       */   public static final int GL_LINES = 1;
/*       */   public static final int GL_LINE_LOOP = 2;
/*       */   public static final int GL_LINE_STRIP = 3;
/*       */   public static final int GL_TRIANGLES = 4;
/*       */   public static final int GL_TRIANGLE_STRIP = 5;
/*       */   public static final int GL_TRIANGLE_FAN = 6;
/*       */   public static final int GL_QUADS = 7;
/*       */   public static final int GL_QUAD_STRIP = 8;
/*       */   public static final int GL_POLYGON = 9;
/*       */   public static final int GL_ZERO = 0;
/*       */   public static final int GL_ONE = 1;
/*       */   public static final int GL_SRC_COLOR = 768;
/*       */   public static final int GL_ONE_MINUS_SRC_COLOR = 769;
/*       */   public static final int GL_SRC_ALPHA = 770;
/*       */   public static final int GL_ONE_MINUS_SRC_ALPHA = 771;
/*       */   public static final int GL_DST_ALPHA = 772;
/*       */   public static final int GL_ONE_MINUS_DST_ALPHA = 773;
/*       */   public static final int GL_DST_COLOR = 774;
/*       */   public static final int GL_ONE_MINUS_DST_COLOR = 775;
/*       */   public static final int GL_SRC_ALPHA_SATURATE = 776;
/*       */   public static final int GL_TRUE = 1;
/*       */   public static final int GL_FALSE = 0;
/*       */   public static final int GL_CLIP_PLANE0 = 12288;
/*       */   public static final int GL_CLIP_PLANE1 = 12289;
/*       */   public static final int GL_CLIP_PLANE2 = 12290;
/*       */   public static final int GL_CLIP_PLANE3 = 12291;
/*       */   public static final int GL_CLIP_PLANE4 = 12292;
/*       */   public static final int GL_CLIP_PLANE5 = 12293;
/*       */   public static final int GL_BYTE = 5120;
/*       */   public static final int GL_UNSIGNED_BYTE = 5121;
/*       */   public static final int GL_SHORT = 5122;
/*       */   public static final int GL_UNSIGNED_SHORT = 5123;
/*       */   public static final int GL_INT = 5124;
/*       */   public static final int GL_UNSIGNED_INT = 5125;
/*       */   public static final int GL_FLOAT = 5126;
/*       */   public static final int GL_2_BYTES = 5127;
/*       */   public static final int GL_3_BYTES = 5128;
/*       */   public static final int GL_4_BYTES = 5129;
/*       */   public static final int GL_DOUBLE = 5130;
/*       */   public static final int GL_NONE = 0;
/*       */   public static final int GL_FRONT_LEFT = 1024;
/*       */   public static final int GL_FRONT_RIGHT = 1025;
/*       */   public static final int GL_BACK_LEFT = 1026;
/*       */   public static final int GL_BACK_RIGHT = 1027;
/*       */   public static final int GL_FRONT = 1028;
/*       */   public static final int GL_BACK = 1029;
/*       */   public static final int GL_LEFT = 1030;
/*       */   public static final int GL_RIGHT = 1031;
/*       */   public static final int GL_FRONT_AND_BACK = 1032;
/*       */   public static final int GL_AUX0 = 1033;
/*       */   public static final int GL_AUX1 = 1034;
/*       */   public static final int GL_AUX2 = 1035;
/*       */   public static final int GL_AUX3 = 1036;
/*       */   public static final int GL_NO_ERROR = 0;
/*       */   public static final int GL_INVALID_ENUM = 1280;
/*       */   public static final int GL_INVALID_VALUE = 1281;
/*       */   public static final int GL_INVALID_OPERATION = 1282;
/*       */   public static final int GL_STACK_OVERFLOW = 1283;
/*       */   public static final int GL_STACK_UNDERFLOW = 1284;
/*       */   public static final int GL_OUT_OF_MEMORY = 1285;
/*       */   public static final int GL_2D = 1536;
/*       */   public static final int GL_3D = 1537;
/*       */   public static final int GL_3D_COLOR = 1538;
/*       */   public static final int GL_3D_COLOR_TEXTURE = 1539;
/*       */   public static final int GL_4D_COLOR_TEXTURE = 1540;
/*       */   public static final int GL_PASS_THROUGH_TOKEN = 1792;
/*       */   public static final int GL_POINT_TOKEN = 1793;
/*       */   public static final int GL_LINE_TOKEN = 1794;
/*       */   public static final int GL_POLYGON_TOKEN = 1795;
/*       */   public static final int GL_BITMAP_TOKEN = 1796;
/*       */   public static final int GL_DRAW_PIXEL_TOKEN = 1797;
/*       */   public static final int GL_COPY_PIXEL_TOKEN = 1798;
/*       */   public static final int GL_LINE_RESET_TOKEN = 1799;
/*       */   public static final int GL_EXP = 2048;
/*       */   public static final int GL_EXP2 = 2049;
/*       */   public static final int GL_CW = 2304;
/*       */   public static final int GL_CCW = 2305;
/*       */   public static final int GL_COEFF = 2560;
/*       */   public static final int GL_ORDER = 2561;
/*       */   public static final int GL_DOMAIN = 2562;
/*       */   public static final int GL_CURRENT_COLOR = 2816;
/*       */   public static final int GL_CURRENT_INDEX = 2817;
/*       */   public static final int GL_CURRENT_NORMAL = 2818;
/*       */   public static final int GL_CURRENT_TEXTURE_COORDS = 2819;
/*       */   public static final int GL_CURRENT_RASTER_COLOR = 2820;
/*       */   public static final int GL_CURRENT_RASTER_INDEX = 2821;
/*       */   public static final int GL_CURRENT_RASTER_TEXTURE_COORDS = 2822;
/*       */   public static final int GL_CURRENT_RASTER_POSITION = 2823;
/*       */   public static final int GL_CURRENT_RASTER_POSITION_VALID = 2824;
/*       */   public static final int GL_CURRENT_RASTER_DISTANCE = 2825;
/*       */   public static final int GL_POINT_SMOOTH = 2832;
/*       */   public static final int GL_POINT_SIZE = 2833;
/*       */   public static final int GL_POINT_SIZE_RANGE = 2834;
/*       */   public static final int GL_POINT_SIZE_GRANULARITY = 2835;
/*       */   public static final int GL_LINE_SMOOTH = 2848;
/*       */   public static final int GL_LINE_WIDTH = 2849;
/*       */   public static final int GL_LINE_WIDTH_RANGE = 2850;
/*       */   public static final int GL_LINE_WIDTH_GRANULARITY = 2851;
/*       */   public static final int GL_LINE_STIPPLE = 2852;
/*       */   public static final int GL_LINE_STIPPLE_PATTERN = 2853;
/*       */   public static final int GL_LINE_STIPPLE_REPEAT = 2854;
/*       */   public static final int GL_LIST_MODE = 2864;
/*       */   public static final int GL_MAX_LIST_NESTING = 2865;
/*       */   public static final int GL_LIST_BASE = 2866;
/*       */   public static final int GL_LIST_INDEX = 2867;
/*       */   public static final int GL_POLYGON_MODE = 2880;
/*       */   public static final int GL_POLYGON_SMOOTH = 2881;
/*       */   public static final int GL_POLYGON_STIPPLE = 2882;
/*       */   public static final int GL_EDGE_FLAG = 2883;
/*       */   public static final int GL_CULL_FACE = 2884;
/*       */   public static final int GL_CULL_FACE_MODE = 2885;
/*       */   public static final int GL_FRONT_FACE = 2886;
/*       */   public static final int GL_LIGHTING = 2896;
/*       */   public static final int GL_LIGHT_MODEL_LOCAL_VIEWER = 2897;
/*       */   public static final int GL_LIGHT_MODEL_TWO_SIDE = 2898;
/*       */   public static final int GL_LIGHT_MODEL_AMBIENT = 2899;
/*       */   public static final int GL_SHADE_MODEL = 2900;
/*       */   public static final int GL_COLOR_MATERIAL_FACE = 2901;
/*       */   public static final int GL_COLOR_MATERIAL_PARAMETER = 2902;
/*       */   public static final int GL_COLOR_MATERIAL = 2903;
/*       */   public static final int GL_FOG = 2912;
/*       */   public static final int GL_FOG_INDEX = 2913;
/*       */   public static final int GL_FOG_DENSITY = 2914;
/*       */   public static final int GL_FOG_START = 2915;
/*       */   public static final int GL_FOG_END = 2916;
/*       */   public static final int GL_FOG_MODE = 2917;
/*       */   public static final int GL_FOG_COLOR = 2918;
/*       */   public static final int GL_DEPTH_RANGE = 2928;
/*       */   public static final int GL_DEPTH_TEST = 2929;
/*       */   public static final int GL_DEPTH_WRITEMASK = 2930;
/*       */   public static final int GL_DEPTH_CLEAR_VALUE = 2931;
/*       */   public static final int GL_DEPTH_FUNC = 2932;
/*       */   public static final int GL_ACCUM_CLEAR_VALUE = 2944;
/*       */   public static final int GL_STENCIL_TEST = 2960;
/*       */   public static final int GL_STENCIL_CLEAR_VALUE = 2961;
/*       */   public static final int GL_STENCIL_FUNC = 2962;
/*       */   public static final int GL_STENCIL_VALUE_MASK = 2963;
/*       */   public static final int GL_STENCIL_FAIL = 2964;
/*       */   public static final int GL_STENCIL_PASS_DEPTH_FAIL = 2965;
/*       */   public static final int GL_STENCIL_PASS_DEPTH_PASS = 2966;
/*       */   public static final int GL_STENCIL_REF = 2967;
/*       */   public static final int GL_STENCIL_WRITEMASK = 2968;
/*       */   public static final int GL_MATRIX_MODE = 2976;
/*       */   public static final int GL_NORMALIZE = 2977;
/*       */   public static final int GL_VIEWPORT = 2978;
/*       */   public static final int GL_MODELVIEW_STACK_DEPTH = 2979;
/*       */   public static final int GL_PROJECTION_STACK_DEPTH = 2980;
/*       */   public static final int GL_TEXTURE_STACK_DEPTH = 2981;
/*       */   public static final int GL_MODELVIEW_MATRIX = 2982;
/*       */   public static final int GL_PROJECTION_MATRIX = 2983;
/*       */   public static final int GL_TEXTURE_MATRIX = 2984;
/*       */   public static final int GL_ATTRIB_STACK_DEPTH = 2992;
/*       */   public static final int GL_CLIENT_ATTRIB_STACK_DEPTH = 2993;
/*       */   public static final int GL_ALPHA_TEST = 3008;
/*       */   public static final int GL_ALPHA_TEST_FUNC = 3009;
/*       */   public static final int GL_ALPHA_TEST_REF = 3010;
/*       */   public static final int GL_DITHER = 3024;
/*       */   public static final int GL_BLEND_DST = 3040;
/*       */   public static final int GL_BLEND_SRC = 3041;
/*       */   public static final int GL_BLEND = 3042;
/*       */   public static final int GL_LOGIC_OP_MODE = 3056;
/*       */   public static final int GL_INDEX_LOGIC_OP = 3057;
/*       */   public static final int GL_LOGIC_OP = 3057;
/*       */   public static final int GL_COLOR_LOGIC_OP = 3058;
/*       */   public static final int GL_AUX_BUFFERS = 3072;
/*       */   public static final int GL_DRAW_BUFFER = 3073;
/*       */   public static final int GL_READ_BUFFER = 3074;
/*       */   public static final int GL_SCISSOR_BOX = 3088;
/*       */   public static final int GL_SCISSOR_TEST = 3089;
/*       */   public static final int GL_INDEX_CLEAR_VALUE = 3104;
/*       */   public static final int GL_INDEX_WRITEMASK = 3105;
/*       */   public static final int GL_COLOR_CLEAR_VALUE = 3106;
/*       */   public static final int GL_COLOR_WRITEMASK = 3107;
/*       */   public static final int GL_INDEX_MODE = 3120;
/*       */   public static final int GL_RGBA_MODE = 3121;
/*       */   public static final int GL_DOUBLEBUFFER = 3122;
/*       */   public static final int GL_STEREO = 3123;
/*       */   public static final int GL_RENDER_MODE = 3136;
/*       */   public static final int GL_PERSPECTIVE_CORRECTION_HINT = 3152;
/*       */   public static final int GL_POINT_SMOOTH_HINT = 3153;
/*       */   public static final int GL_LINE_SMOOTH_HINT = 3154;
/*       */   public static final int GL_POLYGON_SMOOTH_HINT = 3155;
/*       */   public static final int GL_FOG_HINT = 3156;
/*       */   public static final int GL_TEXTURE_GEN_S = 3168;
/*       */   public static final int GL_TEXTURE_GEN_T = 3169;
/*       */   public static final int GL_TEXTURE_GEN_R = 3170;
/*       */   public static final int GL_TEXTURE_GEN_Q = 3171;
/*       */   public static final int GL_PIXEL_MAP_I_TO_I = 3184;
/*       */   public static final int GL_PIXEL_MAP_S_TO_S = 3185;
/*       */   public static final int GL_PIXEL_MAP_I_TO_R = 3186;
/*       */   public static final int GL_PIXEL_MAP_I_TO_G = 3187;
/*       */   public static final int GL_PIXEL_MAP_I_TO_B = 3188;
/*       */   public static final int GL_PIXEL_MAP_I_TO_A = 3189;
/*       */   public static final int GL_PIXEL_MAP_R_TO_R = 3190;
/*       */   public static final int GL_PIXEL_MAP_G_TO_G = 3191;
/*       */   public static final int GL_PIXEL_MAP_B_TO_B = 3192;
/*       */   public static final int GL_PIXEL_MAP_A_TO_A = 3193;
/*       */   public static final int GL_PIXEL_MAP_I_TO_I_SIZE = 3248;
/*       */   public static final int GL_PIXEL_MAP_S_TO_S_SIZE = 3249;
/*       */   public static final int GL_PIXEL_MAP_I_TO_R_SIZE = 3250;
/*       */   public static final int GL_PIXEL_MAP_I_TO_G_SIZE = 3251;
/*       */   public static final int GL_PIXEL_MAP_I_TO_B_SIZE = 3252;
/*       */   public static final int GL_PIXEL_MAP_I_TO_A_SIZE = 3253;
/*       */   public static final int GL_PIXEL_MAP_R_TO_R_SIZE = 3254;
/*       */   public static final int GL_PIXEL_MAP_G_TO_G_SIZE = 3255;
/*       */   public static final int GL_PIXEL_MAP_B_TO_B_SIZE = 3256;
/*       */   public static final int GL_PIXEL_MAP_A_TO_A_SIZE = 3257;
/*       */   public static final int GL_UNPACK_SWAP_BYTES = 3312;
/*       */   public static final int GL_UNPACK_LSB_FIRST = 3313;
/*       */   public static final int GL_UNPACK_ROW_LENGTH = 3314;
/*       */   public static final int GL_UNPACK_SKIP_ROWS = 3315;
/*       */   public static final int GL_UNPACK_SKIP_PIXELS = 3316;
/*       */   public static final int GL_UNPACK_ALIGNMENT = 3317;
/*       */   public static final int GL_PACK_SWAP_BYTES = 3328;
/*       */   public static final int GL_PACK_LSB_FIRST = 3329;
/*       */   public static final int GL_PACK_ROW_LENGTH = 3330;
/*       */   public static final int GL_PACK_SKIP_ROWS = 3331;
/*       */   public static final int GL_PACK_SKIP_PIXELS = 3332;
/*       */   public static final int GL_PACK_ALIGNMENT = 3333;
/*       */   public static final int GL_MAP_COLOR = 3344;
/*       */   public static final int GL_MAP_STENCIL = 3345;
/*       */   public static final int GL_INDEX_SHIFT = 3346;
/*       */   public static final int GL_INDEX_OFFSET = 3347;
/*       */   public static final int GL_RED_SCALE = 3348;
/*       */   public static final int GL_RED_BIAS = 3349;
/*       */   public static final int GL_ZOOM_X = 3350;
/*       */   public static final int GL_ZOOM_Y = 3351;
/*       */   public static final int GL_GREEN_SCALE = 3352;
/*       */   public static final int GL_GREEN_BIAS = 3353;
/*       */   public static final int GL_BLUE_SCALE = 3354;
/*       */   public static final int GL_BLUE_BIAS = 3355;
/*       */   public static final int GL_ALPHA_SCALE = 3356;
/*       */   public static final int GL_ALPHA_BIAS = 3357;
/*       */   public static final int GL_DEPTH_SCALE = 3358;
/*       */   public static final int GL_DEPTH_BIAS = 3359;
/*       */   public static final int GL_MAX_EVAL_ORDER = 3376;
/*       */   public static final int GL_MAX_LIGHTS = 3377;
/*       */   public static final int GL_MAX_CLIP_PLANES = 3378;
/*       */   public static final int GL_MAX_TEXTURE_SIZE = 3379;
/*       */   public static final int GL_MAX_PIXEL_MAP_TABLE = 3380;
/*       */   public static final int GL_MAX_ATTRIB_STACK_DEPTH = 3381;
/*       */   public static final int GL_MAX_MODELVIEW_STACK_DEPTH = 3382;
/*       */   public static final int GL_MAX_NAME_STACK_DEPTH = 3383;
/*       */   public static final int GL_MAX_PROJECTION_STACK_DEPTH = 3384;
/*       */   public static final int GL_MAX_TEXTURE_STACK_DEPTH = 3385;
/*       */   public static final int GL_MAX_VIEWPORT_DIMS = 3386;
/*       */   public static final int GL_MAX_CLIENT_ATTRIB_STACK_DEPTH = 3387;
/*       */   public static final int GL_SUBPIXEL_BITS = 3408;
/*       */   public static final int GL_INDEX_BITS = 3409;
/*       */   public static final int GL_RED_BITS = 3410;
/*       */   public static final int GL_GREEN_BITS = 3411;
/*       */   public static final int GL_BLUE_BITS = 3412;
/*       */   public static final int GL_ALPHA_BITS = 3413;
/*       */   public static final int GL_DEPTH_BITS = 3414;
/*       */   public static final int GL_STENCIL_BITS = 3415;
/*       */   public static final int GL_ACCUM_RED_BITS = 3416;
/*       */   public static final int GL_ACCUM_GREEN_BITS = 3417;
/*       */   public static final int GL_ACCUM_BLUE_BITS = 3418;
/*       */   public static final int GL_ACCUM_ALPHA_BITS = 3419;
/*       */   public static final int GL_NAME_STACK_DEPTH = 3440;
/*       */   public static final int GL_AUTO_NORMAL = 3456;
/*       */   public static final int GL_MAP1_COLOR_4 = 3472;
/*       */   public static final int GL_MAP1_INDEX = 3473;
/*       */   public static final int GL_MAP1_NORMAL = 3474;
/*       */   public static final int GL_MAP1_TEXTURE_COORD_1 = 3475;
/*       */   public static final int GL_MAP1_TEXTURE_COORD_2 = 3476;
/*       */   public static final int GL_MAP1_TEXTURE_COORD_3 = 3477;
/*       */   public static final int GL_MAP1_TEXTURE_COORD_4 = 3478;
/*       */   public static final int GL_MAP1_VERTEX_3 = 3479;
/*       */   public static final int GL_MAP1_VERTEX_4 = 3480;
/*       */   public static final int GL_MAP2_COLOR_4 = 3504;
/*       */   public static final int GL_MAP2_INDEX = 3505;
/*       */   public static final int GL_MAP2_NORMAL = 3506;
/*       */   public static final int GL_MAP2_TEXTURE_COORD_1 = 3507;
/*       */   public static final int GL_MAP2_TEXTURE_COORD_2 = 3508;
/*       */   public static final int GL_MAP2_TEXTURE_COORD_3 = 3509;
/*       */   public static final int GL_MAP2_TEXTURE_COORD_4 = 3510;
/*       */   public static final int GL_MAP2_VERTEX_3 = 3511;
/*       */   public static final int GL_MAP2_VERTEX_4 = 3512;
/*       */   public static final int GL_MAP1_GRID_DOMAIN = 3536;
/*       */   public static final int GL_MAP1_GRID_SEGMENTS = 3537;
/*       */   public static final int GL_MAP2_GRID_DOMAIN = 3538;
/*       */   public static final int GL_MAP2_GRID_SEGMENTS = 3539;
/*       */   public static final int GL_TEXTURE_1D = 3552;
/*       */   public static final int GL_TEXTURE_2D = 3553;
/*       */   public static final int GL_FEEDBACK_BUFFER_POINTER = 3568;
/*       */   public static final int GL_FEEDBACK_BUFFER_SIZE = 3569;
/*       */   public static final int GL_FEEDBACK_BUFFER_TYPE = 3570;
/*       */   public static final int GL_SELECTION_BUFFER_POINTER = 3571;
/*       */   public static final int GL_SELECTION_BUFFER_SIZE = 3572;
/*       */   public static final int GL_TEXTURE_WIDTH = 4096;
/*       */   public static final int GL_TEXTURE_HEIGHT = 4097;
/*       */   public static final int GL_TEXTURE_INTERNAL_FORMAT = 4099;
/*       */   public static final int GL_TEXTURE_COMPONENTS = 4099;
/*       */   public static final int GL_TEXTURE_BORDER_COLOR = 4100;
/*       */   public static final int GL_TEXTURE_BORDER = 4101;
/*       */   public static final int GL_DONT_CARE = 4352;
/*       */   public static final int GL_FASTEST = 4353;
/*       */   public static final int GL_NICEST = 4354;
/*       */   public static final int GL_LIGHT0 = 16384;
/*       */   public static final int GL_LIGHT1 = 16385;
/*       */   public static final int GL_LIGHT2 = 16386;
/*       */   public static final int GL_LIGHT3 = 16387;
/*       */   public static final int GL_LIGHT4 = 16388;
/*       */   public static final int GL_LIGHT5 = 16389;
/*       */   public static final int GL_LIGHT6 = 16390;
/*       */   public static final int GL_LIGHT7 = 16391;
/*       */   public static final int GL_AMBIENT = 4608;
/*       */   public static final int GL_DIFFUSE = 4609;
/*       */   public static final int GL_SPECULAR = 4610;
/*       */   public static final int GL_POSITION = 4611;
/*       */   public static final int GL_SPOT_DIRECTION = 4612;
/*       */   public static final int GL_SPOT_EXPONENT = 4613;
/*       */   public static final int GL_SPOT_CUTOFF = 4614;
/*       */   public static final int GL_CONSTANT_ATTENUATION = 4615;
/*       */   public static final int GL_LINEAR_ATTENUATION = 4616;
/*       */   public static final int GL_QUADRATIC_ATTENUATION = 4617;
/*       */   public static final int GL_COMPILE = 4864;
/*       */   public static final int GL_COMPILE_AND_EXECUTE = 4865;
/*       */   public static final int GL_CLEAR = 5376;
/*       */   public static final int GL_AND = 5377;
/*       */   public static final int GL_AND_REVERSE = 5378;
/*       */   public static final int GL_COPY = 5379;
/*       */   public static final int GL_AND_INVERTED = 5380;
/*       */   public static final int GL_NOOP = 5381;
/*       */   public static final int GL_XOR = 5382;
/*       */   public static final int GL_OR = 5383;
/*       */   public static final int GL_NOR = 5384;
/*       */   public static final int GL_EQUIV = 5385;
/*       */   public static final int GL_INVERT = 5386;
/*       */   public static final int GL_OR_REVERSE = 5387;
/*       */   public static final int GL_COPY_INVERTED = 5388;
/*       */   public static final int GL_OR_INVERTED = 5389;
/*       */   public static final int GL_NAND = 5390;
/*       */   public static final int GL_SET = 5391;
/*       */   public static final int GL_EMISSION = 5632;
/*       */   public static final int GL_SHININESS = 5633;
/*       */   public static final int GL_AMBIENT_AND_DIFFUSE = 5634;
/*       */   public static final int GL_COLOR_INDEXES = 5635;
/*       */   public static final int GL_MODELVIEW = 5888;
/*       */   public static final int GL_PROJECTION = 5889;
/*       */   public static final int GL_TEXTURE = 5890;
/*       */   public static final int GL_COLOR = 6144;
/*       */   public static final int GL_DEPTH = 6145;
/*       */   public static final int GL_STENCIL = 6146;
/*       */   public static final int GL_COLOR_INDEX = 6400;
/*       */   public static final int GL_STENCIL_INDEX = 6401;
/*       */   public static final int GL_DEPTH_COMPONENT = 6402;
/*       */   public static final int GL_RED = 6403;
/*       */   public static final int GL_GREEN = 6404;
/*       */   public static final int GL_BLUE = 6405;
/*       */   public static final int GL_ALPHA = 6406;
/*       */   public static final int GL_RGB = 6407;
/*       */   public static final int GL_RGBA = 6408;
/*       */   public static final int GL_LUMINANCE = 6409;
/*       */   public static final int GL_LUMINANCE_ALPHA = 6410;
/*       */   public static final int GL_BITMAP = 6656;
/*       */   public static final int GL_POINT = 6912;
/*       */   public static final int GL_LINE = 6913;
/*       */   public static final int GL_FILL = 6914;
/*       */   public static final int GL_RENDER = 7168;
/*       */   public static final int GL_FEEDBACK = 7169;
/*       */   public static final int GL_SELECT = 7170;
/*       */   public static final int GL_FLAT = 7424;
/*       */   public static final int GL_SMOOTH = 7425;
/*       */   public static final int GL_KEEP = 7680;
/*       */   public static final int GL_REPLACE = 7681;
/*       */   public static final int GL_INCR = 7682;
/*       */   public static final int GL_DECR = 7683;
/*       */   public static final int GL_VENDOR = 7936;
/*       */   public static final int GL_RENDERER = 7937;
/*       */   public static final int GL_VERSION = 7938;
/*       */   public static final int GL_EXTENSIONS = 7939;
/*       */   public static final int GL_S = 8192;
/*       */   public static final int GL_T = 8193;
/*       */   public static final int GL_R = 8194;
/*       */   public static final int GL_Q = 8195;
/*       */   public static final int GL_MODULATE = 8448;
/*       */   public static final int GL_DECAL = 8449;
/*       */   public static final int GL_TEXTURE_ENV_MODE = 8704;
/*       */   public static final int GL_TEXTURE_ENV_COLOR = 8705;
/*       */   public static final int GL_TEXTURE_ENV = 8960;
/*       */   public static final int GL_EYE_LINEAR = 9216;
/*       */   public static final int GL_OBJECT_LINEAR = 9217;
/*       */   public static final int GL_SPHERE_MAP = 9218;
/*       */   public static final int GL_TEXTURE_GEN_MODE = 9472;
/*       */   public static final int GL_OBJECT_PLANE = 9473;
/*       */   public static final int GL_EYE_PLANE = 9474;
/*       */   public static final int GL_NEAREST = 9728;
/*       */   public static final int GL_LINEAR = 9729;
/*       */   public static final int GL_NEAREST_MIPMAP_NEAREST = 9984;
/*       */   public static final int GL_LINEAR_MIPMAP_NEAREST = 9985;
/*       */   public static final int GL_NEAREST_MIPMAP_LINEAR = 9986;
/*       */   public static final int GL_LINEAR_MIPMAP_LINEAR = 9987;
/*       */   public static final int GL_TEXTURE_MAG_FILTER = 10240;
/*       */   public static final int GL_TEXTURE_MIN_FILTER = 10241;
/*       */   public static final int GL_TEXTURE_WRAP_S = 10242;
/*       */   public static final int GL_TEXTURE_WRAP_T = 10243;
/*       */   public static final int GL_CLAMP = 10496;
/*       */   public static final int GL_REPEAT = 10497;
/*       */   public static final int GL_CLIENT_PIXEL_STORE_BIT = 1;
/*       */   public static final int GL_CLIENT_VERTEX_ARRAY_BIT = 2;
/*       */   public static final int GL_CLIENT_ALL_ATTRIB_BITS = -1;
/*       */   public static final int GL_POLYGON_OFFSET_FACTOR = 32824;
/*       */   public static final int GL_POLYGON_OFFSET_UNITS = 10752;
/*       */   public static final int GL_POLYGON_OFFSET_POINT = 10753;
/*       */   public static final int GL_POLYGON_OFFSET_LINE = 10754;
/*       */   public static final int GL_POLYGON_OFFSET_FILL = 32823;
/*       */   public static final int GL_ALPHA4 = 32827;
/*       */   public static final int GL_ALPHA8 = 32828;
/*       */   public static final int GL_ALPHA12 = 32829;
/*       */   public static final int GL_ALPHA16 = 32830;
/*       */   public static final int GL_LUMINANCE4 = 32831;
/*       */   public static final int GL_LUMINANCE8 = 32832;
/*       */   public static final int GL_LUMINANCE12 = 32833;
/*       */   public static final int GL_LUMINANCE16 = 32834;
/*       */   public static final int GL_LUMINANCE4_ALPHA4 = 32835;
/*       */   public static final int GL_LUMINANCE6_ALPHA2 = 32836;
/*       */   public static final int GL_LUMINANCE8_ALPHA8 = 32837;
/*       */   public static final int GL_LUMINANCE12_ALPHA4 = 32838;
/*       */   public static final int GL_LUMINANCE12_ALPHA12 = 32839;
/*       */   public static final int GL_LUMINANCE16_ALPHA16 = 32840;
/*       */   public static final int GL_INTENSITY = 32841;
/*       */   public static final int GL_INTENSITY4 = 32842;
/*       */   public static final int GL_INTENSITY8 = 32843;
/*       */   public static final int GL_INTENSITY12 = 32844;
/*       */   public static final int GL_INTENSITY16 = 32845;
/*       */   public static final int GL_R3_G3_B2 = 10768;
/*       */   public static final int GL_RGB4 = 32847;
/*       */   public static final int GL_RGB5 = 32848;
/*       */   public static final int GL_RGB8 = 32849;
/*       */   public static final int GL_RGB10 = 32850;
/*       */   public static final int GL_RGB12 = 32851;
/*       */   public static final int GL_RGB16 = 32852;
/*       */   public static final int GL_RGBA2 = 32853;
/*       */   public static final int GL_RGBA4 = 32854;
/*       */   public static final int GL_RGB5_A1 = 32855;
/*       */   public static final int GL_RGBA8 = 32856;
/*       */   public static final int GL_RGB10_A2 = 32857;
/*       */   public static final int GL_RGBA12 = 32858;
/*       */   public static final int GL_RGBA16 = 32859;
/*       */   public static final int GL_TEXTURE_RED_SIZE = 32860;
/*       */   public static final int GL_TEXTURE_GREEN_SIZE = 32861;
/*       */   public static final int GL_TEXTURE_BLUE_SIZE = 32862;
/*       */   public static final int GL_TEXTURE_ALPHA_SIZE = 32863;
/*       */   public static final int GL_TEXTURE_LUMINANCE_SIZE = 32864;
/*       */   public static final int GL_TEXTURE_INTENSITY_SIZE = 32865;
/*       */   public static final int GL_PROXY_TEXTURE_1D = 32867;
/*       */   public static final int GL_PROXY_TEXTURE_2D = 32868;
/*       */   public static final int GL_TEXTURE_PRIORITY = 32870;
/*       */   public static final int GL_TEXTURE_RESIDENT = 32871;
/*       */   public static final int GL_TEXTURE_BINDING_1D = 32872;
/*       */   public static final int GL_TEXTURE_BINDING_2D = 32873;
/*       */   public static final int GL_VERTEX_ARRAY = 32884;
/*       */   public static final int GL_NORMAL_ARRAY = 32885;
/*       */   public static final int GL_COLOR_ARRAY = 32886;
/*       */   public static final int GL_INDEX_ARRAY = 32887;
/*       */   public static final int GL_TEXTURE_COORD_ARRAY = 32888;
/*       */   public static final int GL_EDGE_FLAG_ARRAY = 32889;
/*       */   public static final int GL_VERTEX_ARRAY_SIZE = 32890;
/*       */   public static final int GL_VERTEX_ARRAY_TYPE = 32891;
/*       */   public static final int GL_VERTEX_ARRAY_STRIDE = 32892;
/*       */   public static final int GL_NORMAL_ARRAY_TYPE = 32894;
/*       */   public static final int GL_NORMAL_ARRAY_STRIDE = 32895;
/*       */   public static final int GL_COLOR_ARRAY_SIZE = 32897;
/*       */   public static final int GL_COLOR_ARRAY_TYPE = 32898;
/*       */   public static final int GL_COLOR_ARRAY_STRIDE = 32899;
/*       */   public static final int GL_INDEX_ARRAY_TYPE = 32901;
/*       */   public static final int GL_INDEX_ARRAY_STRIDE = 32902;
/*       */   public static final int GL_TEXTURE_COORD_ARRAY_SIZE = 32904;
/*       */   public static final int GL_TEXTURE_COORD_ARRAY_TYPE = 32905;
/*       */   public static final int GL_TEXTURE_COORD_ARRAY_STRIDE = 32906;
/*       */   public static final int GL_EDGE_FLAG_ARRAY_STRIDE = 32908;
/*       */   public static final int GL_VERTEX_ARRAY_POINTER = 32910;
/*       */   public static final int GL_NORMAL_ARRAY_POINTER = 32911;
/*       */   public static final int GL_COLOR_ARRAY_POINTER = 32912;
/*       */   public static final int GL_INDEX_ARRAY_POINTER = 32913;
/*       */   public static final int GL_TEXTURE_COORD_ARRAY_POINTER = 32914;
/*       */   public static final int GL_EDGE_FLAG_ARRAY_POINTER = 32915;
/*       */   public static final int GL_V2F = 10784;
/*       */   public static final int GL_V3F = 10785;
/*       */   public static final int GL_C4UB_V2F = 10786;
/*       */   public static final int GL_C4UB_V3F = 10787;
/*       */   public static final int GL_C3F_V3F = 10788;
/*       */   public static final int GL_N3F_V3F = 10789;
/*       */   public static final int GL_C4F_N3F_V3F = 10790;
/*       */   public static final int GL_T2F_V3F = 10791;
/*       */   public static final int GL_T4F_V4F = 10792;
/*       */   public static final int GL_T2F_C4UB_V3F = 10793;
/*       */   public static final int GL_T2F_C3F_V3F = 10794;
/*       */   public static final int GL_T2F_N3F_V3F = 10795;
/*       */   public static final int GL_T2F_C4F_N3F_V3F = 10796;
/*       */   public static final int GL_T4F_C4F_N3F_V4F = 10797;
/*       */   
/*       */   static {
/*   708 */     GL.initialize();
/*       */   }
/*       */   protected GL11() {
/*   711 */     throw new UnsupportedOperationException();
/*       */   }
/*       */   
/*       */   static boolean isAvailable(GLCapabilities caps, Set<String> ext, boolean fc) {
/*   715 */     if (fc || Checks.checkFunctions(new long[] { caps.glAccum, caps.glAlphaFunc, caps.glAreTexturesResident, caps.glArrayElement, caps.glBegin, caps.glBitmap, caps.glCallList, caps.glCallLists, caps.glClearAccum, caps.glClearIndex, caps.glClipPlane, caps.glColor3b, caps.glColor3s, caps.glColor3i, caps.glColor3f, caps.glColor3d, caps.glColor3ub, caps.glColor3us, caps.glColor3ui, caps.glColor3bv, caps.glColor3sv, caps.glColor3iv, caps.glColor3fv, caps.glColor3dv, caps.glColor3ubv, caps.glColor3usv, caps.glColor3uiv, caps.glColor4b, caps.glColor4s, caps.glColor4i, caps.glColor4f, caps.glColor4d, caps.glColor4ub, caps.glColor4us, caps.glColor4ui, caps.glColor4bv, caps.glColor4sv, caps.glColor4iv, caps.glColor4fv, caps.glColor4dv, caps.glColor4ubv, caps.glColor4usv, caps.glColor4uiv, caps.glColorMaterial, caps.glColorPointer, caps.glCopyPixels, caps.glDeleteLists, caps.glDrawPixels, caps.glEdgeFlag, caps.glEdgeFlagv, caps.glEdgeFlagPointer, caps.glEnd, caps.glEvalCoord1f, caps.glEvalCoord1fv, caps.glEvalCoord1d, caps.glEvalCoord1dv, caps.glEvalCoord2f, caps.glEvalCoord2fv, caps.glEvalCoord2d, caps.glEvalCoord2dv, caps.glEvalMesh1, caps.glEvalMesh2, caps.glEvalPoint1, caps.glEvalPoint2, caps.glFeedbackBuffer, caps.glFogi, caps.glFogiv, caps.glFogf, caps.glFogfv, caps.glGenLists, caps.glGetClipPlane, caps.glGetLightiv, caps.glGetLightfv, caps.glGetMapiv, caps.glGetMapfv, caps.glGetMapdv, caps.glGetMaterialiv, caps.glGetMaterialfv, caps.glGetPixelMapfv, caps.glGetPixelMapusv, caps.glGetPixelMapuiv, caps.glGetPolygonStipple, caps.glGetTexEnviv, caps.glGetTexEnvfv, caps.glGetTexGeniv, caps.glGetTexGenfv, caps.glGetTexGendv, caps.glIndexi, caps.glIndexub, caps.glIndexs, caps.glIndexf, caps.glIndexd, caps.glIndexiv, caps.glIndexubv, caps.glIndexsv, caps.glIndexfv, caps.glIndexdv, caps.glIndexMask, caps.glIndexPointer, caps.glInitNames, caps.glInterleavedArrays, caps.glIsList, caps.glLightModeli, caps.glLightModelf, caps.glLightModeliv, caps.glLightModelfv, caps.glLighti, caps.glLightf, caps.glLightiv, caps.glLightfv, caps.glLineStipple, caps.glListBase, caps.glLoadMatrixf, caps.glLoadMatrixd, caps.glLoadIdentity, caps.glLoadName, caps.glMap1f, caps.glMap1d, caps.glMap2f, caps.glMap2d, caps.glMapGrid1f, caps.glMapGrid1d, caps.glMapGrid2f, caps.glMapGrid2d, caps.glMateriali, caps.glMaterialf, caps.glMaterialiv, caps.glMaterialfv, caps.glMatrixMode, caps.glMultMatrixf, caps.glMultMatrixd, caps.glFrustum, caps.glNewList, caps.glEndList, caps.glNormal3f, caps.glNormal3b, caps.glNormal3s, caps.glNormal3i, caps.glNormal3d, caps.glNormal3fv, caps.glNormal3bv, caps.glNormal3sv, caps.glNormal3iv, caps.glNormal3dv, caps.glNormalPointer, caps.glOrtho, caps.glPassThrough, caps.glPixelMapfv, caps.glPixelMapusv, caps.glPixelMapuiv, caps.glPixelTransferi, caps.glPixelTransferf, caps.glPixelZoom, caps.glPolygonStipple, caps.glPushAttrib, caps.glPushClientAttrib, caps.glPopAttrib, caps.glPopClientAttrib, caps.glPopMatrix, caps.glPopName, caps.glPrioritizeTextures, caps.glPushMatrix, caps.glPushName, caps.glRasterPos2i, caps.glRasterPos2s, caps.glRasterPos2f, caps.glRasterPos2d, caps.glRasterPos2iv, caps.glRasterPos2sv, caps.glRasterPos2fv, caps.glRasterPos2dv, caps.glRasterPos3i, caps.glRasterPos3s, caps.glRasterPos3f, caps.glRasterPos3d, caps.glRasterPos3iv, caps.glRasterPos3sv, caps.glRasterPos3fv, caps.glRasterPos3dv, caps.glRasterPos4i, caps.glRasterPos4s, caps.glRasterPos4f, caps.glRasterPos4d, caps.glRasterPos4iv, caps.glRasterPos4sv, caps.glRasterPos4fv, caps.glRasterPos4dv, caps.glRecti, caps.glRects, caps.glRectf, caps.glRectd, caps.glRectiv, caps.glRectsv, caps.glRectfv, caps.glRectdv, caps.glRenderMode, caps.glRotatef, caps.glRotated, caps.glScalef, caps.glScaled, caps.glSelectBuffer, caps.glShadeModel, caps.glTexCoord1f, caps.glTexCoord1s, caps.glTexCoord1i, caps.glTexCoord1d, caps.glTexCoord1fv, caps.glTexCoord1sv, caps.glTexCoord1iv, caps.glTexCoord1dv, caps.glTexCoord2f, caps.glTexCoord2s, caps.glTexCoord2i, caps.glTexCoord2d, caps.glTexCoord2fv, caps.glTexCoord2sv, caps.glTexCoord2iv, caps.glTexCoord2dv, caps.glTexCoord3f, caps.glTexCoord3s, caps.glTexCoord3i, caps.glTexCoord3d, caps.glTexCoord3fv, caps.glTexCoord3sv, caps.glTexCoord3iv, caps.glTexCoord3dv, caps.glTexCoord4f, caps.glTexCoord4s, caps.glTexCoord4i, caps.glTexCoord4d, caps.glTexCoord4fv, caps.glTexCoord4sv, caps.glTexCoord4iv, caps.glTexCoord4dv, caps.glTexCoordPointer, caps.glTexEnvi, caps.glTexEnviv, caps.glTexEnvf, caps.glTexEnvfv, caps.glTexGeni, caps.glTexGeniv, caps.glTexGenf, caps.glTexGenfv, caps.glTexGend, caps.glTexGendv, caps.glTranslatef, caps.glTranslated, caps.glVertex2f, caps.glVertex2s, caps.glVertex2i, caps.glVertex2d, caps.glVertex2fv, caps.glVertex2sv, caps.glVertex2iv, caps.glVertex2dv, caps.glVertex3f, caps.glVertex3s, caps.glVertex3i, caps.glVertex3d, caps.glVertex3fv, caps.glVertex3sv, caps.glVertex3iv, caps.glVertex3dv, caps.glVertex4f, caps.glVertex4s, caps.glVertex4i, caps.glVertex4d, caps.glVertex4fv, caps.glVertex4sv, caps.glVertex4iv, caps.glVertex4dv, caps.glVertexPointer
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */         
/*       */         }))
/*       */     {
/*   752 */       if (Checks.checkFunctions(new long[] {
/*       */             
/*       */             caps.glEnable, caps.glDisable, caps.glBindTexture, caps.glBlendFunc, caps.glClear, caps.glClearColor, caps.glClearDepth, caps.glClearStencil, caps.glColorMask, caps.glCullFace, 
/*   755 */             caps.glDepthFunc, caps.glDepthMask, caps.glDepthRange, ext.contains("GL_NV_vertex_buffer_unified_memory") ? caps.glDisableClientState : -1L, caps.glDrawArrays, caps.glDrawBuffer, caps.glDrawElements, 
/*   756 */             ext.contains("GL_NV_vertex_buffer_unified_memory") ? caps.glEnableClientState : -1L, caps.glFinish, caps.glFlush, caps.glFrontFace, caps.glGenTextures, caps.glDeleteTextures, caps.glGetBooleanv, caps.glGetFloatv, caps.glGetIntegerv, caps.glGetDoublev, caps.glGetError, caps.glGetPointerv, caps.glGetString, caps.glGetTexImage, caps.glGetTexLevelParameteriv, caps.glGetTexLevelParameterfv, caps.glGetTexParameteriv, caps.glGetTexParameterfv, caps.glHint, caps.glIsEnabled, caps.glIsTexture, caps.glLineWidth, caps.glLogicOp, caps.glPixelStorei, caps.glPixelStoref, caps.glPointSize, caps.glPolygonMode, caps.glPolygonOffset, caps.glReadBuffer, caps.glReadPixels, caps.glScissor, caps.glStencilFunc, caps.glStencilMask, caps.glStencilOp, caps.glTexImage1D, caps.glTexImage2D, caps.glCopyTexImage1D, caps.glCopyTexImage2D, caps.glCopyTexSubImage1D, caps.glCopyTexSubImage2D, caps.glTexParameteri, caps.glTexParameteriv, caps.glTexParameterf, caps.glTexParameterfv, caps.glTexSubImage1D, caps.glTexSubImage2D, caps.glViewport
/*       */           }));
/*       */     }
/*       */     return false;
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glEnable(@NativeType("GLenum") int target) {
/*   777 */     GL11C.glEnable(target);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glDisable(@NativeType("GLenum") int target) {
/*   790 */     GL11C.glDisable(target);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   @NativeType("GLboolean")
/*       */   public static boolean glAreTexturesResident(@NativeType("GLuint const *") IntBuffer textures, @NativeType("GLboolean *") ByteBuffer residences) {
/*   841 */     if (Checks.CHECKS) {
/*   842 */       Checks.check(residences, textures.remaining());
/*       */     }
/*   844 */     return nglAreTexturesResident(textures.remaining(), MemoryUtil.memAddress(textures), MemoryUtil.memAddress(residences));
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   @NativeType("GLboolean")
/*       */   public static boolean glAreTexturesResident(@NativeType("GLuint const *") int texture, @NativeType("GLboolean *") ByteBuffer residences) {
/*   858 */     if (Checks.CHECKS) {
/*   859 */       Checks.check(residences, 1);
/*       */     }
/*   861 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*       */     try {
/*   863 */       IntBuffer textures = stack.ints(texture);
/*   864 */       return nglAreTexturesResident(1, MemoryUtil.memAddress(textures), MemoryUtil.memAddress(residences));
/*       */     } finally {
/*   866 */       stack.setPointer(stackPointer);
/*       */     } 
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glBindTexture(@NativeType("GLenum") int target, @NativeType("GLuint") int texture) {
/*   907 */     GL11C.glBindTexture(target, texture);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glBitmap(@NativeType("GLsizei") int w, @NativeType("GLsizei") int h, @NativeType("GLfloat") float xOrig, @NativeType("GLfloat") float yOrig, @NativeType("GLfloat") float xInc, @NativeType("GLfloat") float yInc, @Nullable @NativeType("GLubyte const *") ByteBuffer data) {
/*   930 */     if (Checks.CHECKS) {
/*   931 */       Checks.checkSafe(data, (w + 7 >> 3) * h);
/*       */     }
/*   933 */     nglBitmap(w, h, xOrig, yOrig, xInc, yInc, MemoryUtil.memAddressSafe(data));
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glBitmap(@NativeType("GLsizei") int w, @NativeType("GLsizei") int h, @NativeType("GLfloat") float xOrig, @NativeType("GLfloat") float yOrig, @NativeType("GLfloat") float xInc, @NativeType("GLfloat") float yInc, @Nullable @NativeType("GLubyte const *") long data) {
/*   951 */     nglBitmap(w, h, xOrig, yOrig, xInc, yInc, data);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glBlendFunc(@NativeType("GLenum") int sfactor, @NativeType("GLenum") int dfactor) {
/*   965 */     GL11C.glBlendFunc(sfactor, dfactor);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glCallLists(@NativeType("GLenum") int type, @NativeType("void const *") ByteBuffer lists) {
/*   998 */     nglCallLists(lists.remaining() / GLChecks.typeToBytes(type), type, MemoryUtil.memAddress(lists));
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glCallLists(@NativeType("void const *") ByteBuffer lists) {
/*  1009 */     nglCallLists(lists.remaining(), 5121, MemoryUtil.memAddress(lists));
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glCallLists(@NativeType("void const *") ShortBuffer lists) {
/*  1020 */     nglCallLists(lists.remaining(), 5123, MemoryUtil.memAddress(lists));
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glCallLists(@NativeType("void const *") IntBuffer lists) {
/*  1031 */     nglCallLists(lists.remaining(), 5125, MemoryUtil.memAddress(lists));
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glClear(@NativeType("GLbitfield") int mask) {
/*  1045 */     GL11C.glClear(mask);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glClearColor(@NativeType("GLfloat") float red, @NativeType("GLfloat") float green, @NativeType("GLfloat") float blue, @NativeType("GLfloat") float alpha) {
/*  1075 */     GL11C.glClearColor(red, green, blue, alpha);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glClearDepth(@NativeType("GLdouble") double depth) {
/*  1089 */     GL11C.glClearDepth(depth);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glClearStencil(@NativeType("GLint") int s) {
/*  1115 */     GL11C.glClearStencil(s);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glClipPlane(@NativeType("GLenum") int plane, @NativeType("GLdouble const *") DoubleBuffer equation) {
/*  1136 */     if (Checks.CHECKS) {
/*  1137 */       Checks.check(equation, 4);
/*       */     }
/*  1139 */     nglClipPlane(plane, MemoryUtil.memAddress(equation));
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glColor3bv(@NativeType("GLbyte const *") ByteBuffer v) {
/*  1259 */     if (Checks.CHECKS) {
/*  1260 */       Checks.check(v, 3);
/*       */     }
/*  1262 */     nglColor3bv(MemoryUtil.memAddress(v));
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glColor3sv(@NativeType("GLshort const *") ShortBuffer v) {
/*  1278 */     if (Checks.CHECKS) {
/*  1279 */       Checks.check(v, 3);
/*       */     }
/*  1281 */     nglColor3sv(MemoryUtil.memAddress(v));
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glColor3iv(@NativeType("GLint const *") IntBuffer v) {
/*  1297 */     if (Checks.CHECKS) {
/*  1298 */       Checks.check(v, 3);
/*       */     }
/*  1300 */     nglColor3iv(MemoryUtil.memAddress(v));
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glColor3fv(@NativeType("GLfloat const *") FloatBuffer v) {
/*  1316 */     if (Checks.CHECKS) {
/*  1317 */       Checks.check(v, 3);
/*       */     }
/*  1319 */     nglColor3fv(MemoryUtil.memAddress(v));
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glColor3dv(@NativeType("GLdouble const *") DoubleBuffer v) {
/*  1335 */     if (Checks.CHECKS) {
/*  1336 */       Checks.check(v, 3);
/*       */     }
/*  1338 */     nglColor3dv(MemoryUtil.memAddress(v));
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glColor3ubv(@NativeType("GLubyte const *") ByteBuffer v) {
/*  1354 */     if (Checks.CHECKS) {
/*  1355 */       Checks.check(v, 3);
/*       */     }
/*  1357 */     nglColor3ubv(MemoryUtil.memAddress(v));
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glColor3usv(@NativeType("GLushort const *") ShortBuffer v) {
/*  1373 */     if (Checks.CHECKS) {
/*  1374 */       Checks.check(v, 3);
/*       */     }
/*  1376 */     nglColor3usv(MemoryUtil.memAddress(v));
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glColor3uiv(@NativeType("GLuint const *") IntBuffer v) {
/*  1392 */     if (Checks.CHECKS) {
/*  1393 */       Checks.check(v, 3);
/*       */     }
/*  1395 */     nglColor3uiv(MemoryUtil.memAddress(v));
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glColor4bv(@NativeType("GLbyte const *") ByteBuffer v) {
/*  1523 */     if (Checks.CHECKS) {
/*  1524 */       Checks.check(v, 4);
/*       */     }
/*  1526 */     nglColor4bv(MemoryUtil.memAddress(v));
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glColor4sv(@NativeType("GLshort const *") ShortBuffer v) {
/*  1542 */     if (Checks.CHECKS) {
/*  1543 */       Checks.check(v, 4);
/*       */     }
/*  1545 */     nglColor4sv(MemoryUtil.memAddress(v));
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glColor4iv(@NativeType("GLint const *") IntBuffer v) {
/*  1561 */     if (Checks.CHECKS) {
/*  1562 */       Checks.check(v, 4);
/*       */     }
/*  1564 */     nglColor4iv(MemoryUtil.memAddress(v));
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glColor4fv(@NativeType("GLfloat const *") FloatBuffer v) {
/*  1580 */     if (Checks.CHECKS) {
/*  1581 */       Checks.check(v, 4);
/*       */     }
/*  1583 */     nglColor4fv(MemoryUtil.memAddress(v));
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glColor4dv(@NativeType("GLdouble const *") DoubleBuffer v) {
/*  1599 */     if (Checks.CHECKS) {
/*  1600 */       Checks.check(v, 4);
/*       */     }
/*  1602 */     nglColor4dv(MemoryUtil.memAddress(v));
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glColor4ubv(@NativeType("GLubyte const *") ByteBuffer v) {
/*  1618 */     if (Checks.CHECKS) {
/*  1619 */       Checks.check(v, 4);
/*       */     }
/*  1621 */     nglColor4ubv(MemoryUtil.memAddress(v));
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glColor4usv(@NativeType("GLushort const *") ShortBuffer v) {
/*  1637 */     if (Checks.CHECKS) {
/*  1638 */       Checks.check(v, 4);
/*       */     }
/*  1640 */     nglColor4usv(MemoryUtil.memAddress(v));
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glColor4uiv(@NativeType("GLuint const *") IntBuffer v) {
/*  1656 */     if (Checks.CHECKS) {
/*  1657 */       Checks.check(v, 4);
/*       */     }
/*  1659 */     nglColor4uiv(MemoryUtil.memAddress(v));
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glColorMask(@NativeType("GLboolean") boolean red, @NativeType("GLboolean") boolean green, @NativeType("GLboolean") boolean blue, @NativeType("GLboolean") boolean alpha) {
/*  1675 */     GL11C.glColorMask(red, green, blue, alpha);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glColorPointer(@NativeType("GLint") int size, @NativeType("GLenum") int type, @NativeType("GLsizei") int stride, @NativeType("void const *") ByteBuffer pointer) {
/*  1708 */     nglColorPointer(size, type, stride, MemoryUtil.memAddress(pointer));
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glColorPointer(@NativeType("GLint") int size, @NativeType("GLenum") int type, @NativeType("GLsizei") int stride, @NativeType("void const *") long pointer) {
/*  1722 */     nglColorPointer(size, type, stride, pointer);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glColorPointer(@NativeType("GLint") int size, @NativeType("GLenum") int type, @NativeType("GLsizei") int stride, @NativeType("void const *") ShortBuffer pointer) {
/*  1736 */     nglColorPointer(size, type, stride, MemoryUtil.memAddress(pointer));
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glColorPointer(@NativeType("GLint") int size, @NativeType("GLenum") int type, @NativeType("GLsizei") int stride, @NativeType("void const *") IntBuffer pointer) {
/*  1750 */     nglColorPointer(size, type, stride, MemoryUtil.memAddress(pointer));
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glColorPointer(@NativeType("GLint") int size, @NativeType("GLenum") int type, @NativeType("GLsizei") int stride, @NativeType("void const *") FloatBuffer pointer) {
/*  1764 */     nglColorPointer(size, type, stride, MemoryUtil.memAddress(pointer));
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glCullFace(@NativeType("GLenum") int mode) {
/*  1794 */     GL11C.glCullFace(mode);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glDepthFunc(@NativeType("GLenum") int func) {
/*  1820 */     GL11C.glDepthFunc(func);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glDepthMask(@NativeType("GLboolean") boolean flag) {
/*  1833 */     GL11C.glDepthMask(flag);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glDepthRange(@NativeType("GLdouble") double zNear, @NativeType("GLdouble") double zFar) {
/*  1847 */     GL11C.glDepthRange(zNear, zFar);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glDrawArrays(@NativeType("GLenum") int mode, @NativeType("GLint") int first, @NativeType("GLsizei") int count) {
/*  1879 */     GL11C.glDrawArrays(mode, first, count);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glDrawBuffer(@NativeType("GLenum") int buf) {
/*  1895 */     GL11C.glDrawBuffer(buf);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void nglDrawElements(int mode, int count, int type, long indices) {
/*  1907 */     GL11C.nglDrawElements(mode, count, type, indices);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glDrawElements(@NativeType("GLenum") int mode, @NativeType("GLsizei") int count, @NativeType("GLenum") int type, @NativeType("void const *") long indices) {
/*  1923 */     GL11C.glDrawElements(mode, count, type, indices);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glDrawElements(@NativeType("GLenum") int mode, @NativeType("GLenum") int type, @NativeType("void const *") ByteBuffer indices) {
/*  1938 */     GL11C.glDrawElements(mode, type, indices);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glDrawElements(@NativeType("GLenum") int mode, @NativeType("void const *") ByteBuffer indices) {
/*  1952 */     GL11C.glDrawElements(mode, indices);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glDrawElements(@NativeType("GLenum") int mode, @NativeType("void const *") ShortBuffer indices) {
/*  1966 */     GL11C.glDrawElements(mode, indices);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glDrawElements(@NativeType("GLenum") int mode, @NativeType("void const *") IntBuffer indices) {
/*  1980 */     GL11C.glDrawElements(mode, indices);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glDrawPixels(@NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void const *") ByteBuffer pixels) {
/*  2000 */     nglDrawPixels(width, height, format, type, MemoryUtil.memAddress(pixels));
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glDrawPixels(@NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void const *") long pixels) {
/*  2015 */     nglDrawPixels(width, height, format, type, pixels);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glDrawPixels(@NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void const *") ShortBuffer pixels) {
/*  2030 */     nglDrawPixels(width, height, format, type, MemoryUtil.memAddress(pixels));
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glDrawPixels(@NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void const *") IntBuffer pixels) {
/*  2045 */     nglDrawPixels(width, height, format, type, MemoryUtil.memAddress(pixels));
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glDrawPixels(@NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void const *") FloatBuffer pixels) {
/*  2060 */     nglDrawPixels(width, height, format, type, MemoryUtil.memAddress(pixels));
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glEdgeFlagv(@NativeType("GLboolean const *") ByteBuffer flag) {
/*  2093 */     if (Checks.CHECKS) {
/*  2094 */       Checks.check(flag, 1);
/*       */     }
/*  2096 */     nglEdgeFlagv(MemoryUtil.memAddress(flag));
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glEdgeFlagPointer(@NativeType("GLsizei") int stride, @NativeType("GLboolean const *") ByteBuffer pointer) {
/*  2113 */     nglEdgeFlagPointer(stride, MemoryUtil.memAddress(pointer));
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glEdgeFlagPointer(@NativeType("GLsizei") int stride, @NativeType("GLboolean const *") long pointer) {
/*  2125 */     nglEdgeFlagPointer(stride, pointer);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glEvalCoord1fv(@NativeType("GLfloat const *") FloatBuffer u) {
/*  2174 */     if (Checks.CHECKS) {
/*  2175 */       Checks.check(u, 1);
/*       */     }
/*  2177 */     nglEvalCoord1fv(MemoryUtil.memAddress(u));
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glEvalCoord1dv(@NativeType("GLdouble const *") DoubleBuffer u) {
/*  2204 */     if (Checks.CHECKS) {
/*  2205 */       Checks.check(u, 1);
/*       */     }
/*  2207 */     nglEvalCoord1dv(MemoryUtil.memAddress(u));
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glEvalCoord2fv(@NativeType("GLfloat const *") FloatBuffer u) {
/*  2235 */     if (Checks.CHECKS) {
/*  2236 */       Checks.check(u, 2);
/*       */     }
/*  2238 */     nglEvalCoord2fv(MemoryUtil.memAddress(u));
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glEvalCoord2dv(@NativeType("GLdouble const *") DoubleBuffer u) {
/*  2266 */     if (Checks.CHECKS) {
/*  2267 */       Checks.check(u, 2);
/*       */     }
/*  2269 */     nglEvalCoord2dv(MemoryUtil.memAddress(u));
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glFeedbackBuffer(@NativeType("GLenum") int type, @NativeType("GLfloat *") FloatBuffer buffer) {
/*  2341 */     nglFeedbackBuffer(buffer.remaining(), type, MemoryUtil.memAddress(buffer));
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glFinish() {
/*  2353 */     GL11C.glFinish();
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glFlush() {
/*  2364 */     GL11C.glFlush();
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glFogiv(@NativeType("GLenum") int pname, @NativeType("GLint const *") IntBuffer params) {
/*  2393 */     if (Checks.CHECKS) {
/*  2394 */       Checks.check(params, 1);
/*       */     }
/*  2396 */     nglFogiv(pname, MemoryUtil.memAddress(params));
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glFogfv(@NativeType("GLenum") int pname, @NativeType("GLfloat const *") FloatBuffer params) {
/*  2425 */     if (Checks.CHECKS) {
/*  2426 */       Checks.check(params, 1);
/*       */     }
/*  2428 */     nglFogfv(pname, MemoryUtil.memAddress(params));
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glFrontFace(@NativeType("GLenum") int dir) {
/*  2443 */     GL11C.glFrontFace(dir);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void nglGenTextures(int n, long textures) {
/*  2469 */     GL11C.nglGenTextures(n, textures);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glGenTextures(@NativeType("GLuint *") IntBuffer textures) {
/*  2481 */     GL11C.glGenTextures(textures);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   @NativeType("void")
/*       */   public static int glGenTextures() {
/*  2492 */     return GL11C.glGenTextures();
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void nglDeleteTextures(int n, long textures) {
/*  2503 */     GL11C.nglDeleteTextures(n, textures);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glDeleteTextures(@NativeType("GLuint const *") IntBuffer textures) {
/*  2520 */     GL11C.glDeleteTextures(textures);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glDeleteTextures(@NativeType("GLuint const *") int texture) {
/*  2535 */     GL11C.glDeleteTextures(texture);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glGetClipPlane(@NativeType("GLenum") int plane, @NativeType("GLdouble *") DoubleBuffer equation) {
/*  2553 */     if (Checks.CHECKS) {
/*  2554 */       Checks.check(equation, 4);
/*       */     }
/*  2556 */     nglGetClipPlane(plane, MemoryUtil.memAddress(equation));
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void nglGetBooleanv(int pname, long params) {
/*  2563 */     GL11C.nglGetBooleanv(pname, params);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glGetBooleanv(@NativeType("GLenum") int pname, @NativeType("GLboolean *") ByteBuffer params) {
/*  2579 */     GL11C.glGetBooleanv(pname, params);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   @NativeType("void")
/*       */   public static boolean glGetBoolean(@NativeType("GLenum") int pname) {
/*  2595 */     return GL11C.glGetBoolean(pname);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void nglGetFloatv(int pname, long params) {
/*  2602 */     GL11C.nglGetFloatv(pname, params);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glGetFloatv(@NativeType("GLenum") int pname, @NativeType("GLfloat *") FloatBuffer params) {
/*  2618 */     GL11C.glGetFloatv(pname, params);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   @NativeType("void")
/*       */   public static float glGetFloat(@NativeType("GLenum") int pname) {
/*  2634 */     return GL11C.glGetFloat(pname);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void nglGetIntegerv(int pname, long params) {
/*  2641 */     GL11C.nglGetIntegerv(pname, params);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glGetIntegerv(@NativeType("GLenum") int pname, @NativeType("GLint *") IntBuffer params) {
/*  2657 */     GL11C.glGetIntegerv(pname, params);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   @NativeType("void")
/*       */   public static int glGetInteger(@NativeType("GLenum") int pname) {
/*  2673 */     return GL11C.glGetInteger(pname);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void nglGetDoublev(int pname, long params) {
/*  2680 */     GL11C.nglGetDoublev(pname, params);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glGetDoublev(@NativeType("GLenum") int pname, @NativeType("GLdouble *") DoubleBuffer params) {
/*  2696 */     GL11C.glGetDoublev(pname, params);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   @NativeType("void")
/*       */   public static double glGetDouble(@NativeType("GLenum") int pname) {
/*  2712 */     return GL11C.glGetDouble(pname);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   @NativeType("GLenum")
/*       */   public static int glGetError() {
/*  2729 */     return GL11C.glGetError();
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glGetLightiv(@NativeType("GLenum") int light, @NativeType("GLenum") int pname, @NativeType("GLint *") IntBuffer data) {
/*  2747 */     if (Checks.CHECKS) {
/*  2748 */       Checks.check(data, 4);
/*       */     }
/*  2750 */     nglGetLightiv(light, pname, MemoryUtil.memAddress(data));
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   @NativeType("void")
/*       */   public static int glGetLighti(@NativeType("GLenum") int light, @NativeType("GLenum") int pname) {
/*  2763 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*       */     try {
/*  2765 */       IntBuffer data = stack.callocInt(1);
/*  2766 */       nglGetLightiv(light, pname, MemoryUtil.memAddress(data));
/*  2767 */       return data.get(0);
/*       */     } finally {
/*  2769 */       stack.setPointer(stackPointer);
/*       */     } 
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glGetLightfv(@NativeType("GLenum") int light, @NativeType("GLenum") int pname, @NativeType("GLfloat *") FloatBuffer data) {
/*  2788 */     if (Checks.CHECKS) {
/*  2789 */       Checks.check(data, 4);
/*       */     }
/*  2791 */     nglGetLightfv(light, pname, MemoryUtil.memAddress(data));
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   @NativeType("void")
/*       */   public static float glGetLightf(@NativeType("GLenum") int light, @NativeType("GLenum") int pname) {
/*  2804 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*       */     try {
/*  2806 */       FloatBuffer data = stack.callocFloat(1);
/*  2807 */       nglGetLightfv(light, pname, MemoryUtil.memAddress(data));
/*  2808 */       return data.get(0);
/*       */     } finally {
/*  2810 */       stack.setPointer(stackPointer);
/*       */     } 
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glGetMapiv(@NativeType("GLenum") int target, @NativeType("GLenum") int query, @NativeType("GLint *") IntBuffer data) {
/*  2829 */     if (Checks.CHECKS) {
/*  2830 */       Checks.check(data, 4);
/*       */     }
/*  2832 */     nglGetMapiv(target, query, MemoryUtil.memAddress(data));
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   @NativeType("void")
/*       */   public static int glGetMapi(@NativeType("GLenum") int target, @NativeType("GLenum") int query) {
/*  2845 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*       */     try {
/*  2847 */       IntBuffer data = stack.callocInt(1);
/*  2848 */       nglGetMapiv(target, query, MemoryUtil.memAddress(data));
/*  2849 */       return data.get(0);
/*       */     } finally {
/*  2851 */       stack.setPointer(stackPointer);
/*       */     } 
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glGetMapfv(@NativeType("GLenum") int target, @NativeType("GLenum") int query, @NativeType("GLfloat *") FloatBuffer data) {
/*  2870 */     if (Checks.CHECKS) {
/*  2871 */       Checks.check(data, 4);
/*       */     }
/*  2873 */     nglGetMapfv(target, query, MemoryUtil.memAddress(data));
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   @NativeType("void")
/*       */   public static float glGetMapf(@NativeType("GLenum") int target, @NativeType("GLenum") int query) {
/*  2886 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*       */     try {
/*  2888 */       FloatBuffer data = stack.callocFloat(1);
/*  2889 */       nglGetMapfv(target, query, MemoryUtil.memAddress(data));
/*  2890 */       return data.get(0);
/*       */     } finally {
/*  2892 */       stack.setPointer(stackPointer);
/*       */     } 
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glGetMapdv(@NativeType("GLenum") int target, @NativeType("GLenum") int query, @NativeType("GLdouble *") DoubleBuffer data) {
/*  2911 */     if (Checks.CHECKS) {
/*  2912 */       Checks.check(data, 4);
/*       */     }
/*  2914 */     nglGetMapdv(target, query, MemoryUtil.memAddress(data));
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   @NativeType("void")
/*       */   public static double glGetMapd(@NativeType("GLenum") int target, @NativeType("GLenum") int query) {
/*  2927 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*       */     try {
/*  2929 */       DoubleBuffer data = stack.callocDouble(1);
/*  2930 */       nglGetMapdv(target, query, MemoryUtil.memAddress(data));
/*  2931 */       return data.get(0);
/*       */     } finally {
/*  2933 */       stack.setPointer(stackPointer);
/*       */     } 
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glGetMaterialiv(@NativeType("GLenum") int face, @NativeType("GLenum") int pname, @NativeType("GLint *") IntBuffer data) {
/*  2952 */     if (Checks.CHECKS) {
/*  2953 */       Checks.check(data, 1);
/*       */     }
/*  2955 */     nglGetMaterialiv(face, pname, MemoryUtil.memAddress(data));
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glGetMaterialfv(@NativeType("GLenum") int face, @NativeType("GLenum") int pname, @NativeType("GLfloat *") FloatBuffer data) {
/*  2973 */     if (Checks.CHECKS) {
/*  2974 */       Checks.check(data, 1);
/*       */     }
/*  2976 */     nglGetMaterialfv(face, pname, MemoryUtil.memAddress(data));
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glGetPixelMapfv(@NativeType("GLenum") int map, @NativeType("GLfloat *") FloatBuffer data) {
/*  2993 */     if (Checks.CHECKS) {
/*  2994 */       Checks.check(data, 32);
/*       */     }
/*  2996 */     nglGetPixelMapfv(map, MemoryUtil.memAddress(data));
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glGetPixelMapfv(@NativeType("GLenum") int map, @NativeType("GLfloat *") long data) {
/*  3008 */     nglGetPixelMapfv(map, data);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glGetPixelMapusv(@NativeType("GLenum") int map, @NativeType("GLushort *") ShortBuffer data) {
/*  3025 */     if (Checks.CHECKS) {
/*  3026 */       Checks.check(data, 32);
/*       */     }
/*  3028 */     nglGetPixelMapusv(map, MemoryUtil.memAddress(data));
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glGetPixelMapusv(@NativeType("GLenum") int map, @NativeType("GLushort *") long data) {
/*  3040 */     nglGetPixelMapusv(map, data);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glGetPixelMapuiv(@NativeType("GLenum") int map, @NativeType("GLuint *") IntBuffer data) {
/*  3057 */     if (Checks.CHECKS) {
/*  3058 */       Checks.check(data, 32);
/*       */     }
/*  3060 */     nglGetPixelMapuiv(map, MemoryUtil.memAddress(data));
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glGetPixelMapuiv(@NativeType("GLenum") int map, @NativeType("GLuint *") long data) {
/*  3072 */     nglGetPixelMapuiv(map, data);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void nglGetPointerv(int pname, long params) {
/*  3079 */     GL11C.nglGetPointerv(pname, params);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glGetPointerv(@NativeType("GLenum") int pname, @NativeType("void **") PointerBuffer params) {
/*  3091 */     GL11C.glGetPointerv(pname, params);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   @NativeType("void")
/*       */   public static long glGetPointer(@NativeType("GLenum") int pname) {
/*  3103 */     return GL11C.glGetPointer(pname);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glGetPolygonStipple(@NativeType("void *") ByteBuffer pattern) {
/*  3119 */     if (Checks.CHECKS) {
/*  3120 */       Checks.check(pattern, 128);
/*       */     }
/*  3122 */     nglGetPolygonStipple(MemoryUtil.memAddress(pattern));
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glGetPolygonStipple(@NativeType("void *") long pattern) {
/*  3133 */     nglGetPolygonStipple(pattern);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static long nglGetString(int name) {
/*  3140 */     return GL11C.nglGetString(name);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   @Nullable
/*       */   @NativeType("GLubyte const *")
/*       */   public static String glGetString(@NativeType("GLenum") int name) {
/*  3153 */     return GL11C.glGetString(name);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glGetTexEnviv(@NativeType("GLenum") int env, @NativeType("GLenum") int pname, @NativeType("GLint *") IntBuffer data) {
/*  3171 */     if (Checks.CHECKS) {
/*  3172 */       Checks.check(data, 1);
/*       */     }
/*  3174 */     nglGetTexEnviv(env, pname, MemoryUtil.memAddress(data));
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   @NativeType("void")
/*       */   public static int glGetTexEnvi(@NativeType("GLenum") int env, @NativeType("GLenum") int pname) {
/*  3187 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*       */     try {
/*  3189 */       IntBuffer data = stack.callocInt(1);
/*  3190 */       nglGetTexEnviv(env, pname, MemoryUtil.memAddress(data));
/*  3191 */       return data.get(0);
/*       */     } finally {
/*  3193 */       stack.setPointer(stackPointer);
/*       */     } 
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glGetTexEnvfv(@NativeType("GLenum") int env, @NativeType("GLenum") int pname, @NativeType("GLfloat *") FloatBuffer data) {
/*  3212 */     if (Checks.CHECKS) {
/*  3213 */       Checks.check(data, 1);
/*       */     }
/*  3215 */     nglGetTexEnvfv(env, pname, MemoryUtil.memAddress(data));
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   @NativeType("void")
/*       */   public static float glGetTexEnvf(@NativeType("GLenum") int env, @NativeType("GLenum") int pname) {
/*  3228 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*       */     try {
/*  3230 */       FloatBuffer data = stack.callocFloat(1);
/*  3231 */       nglGetTexEnvfv(env, pname, MemoryUtil.memAddress(data));
/*  3232 */       return data.get(0);
/*       */     } finally {
/*  3234 */       stack.setPointer(stackPointer);
/*       */     } 
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glGetTexGeniv(@NativeType("GLenum") int coord, @NativeType("GLenum") int pname, @NativeType("GLint *") IntBuffer data) {
/*  3253 */     if (Checks.CHECKS) {
/*  3254 */       Checks.check(data, 1);
/*       */     }
/*  3256 */     nglGetTexGeniv(coord, pname, MemoryUtil.memAddress(data));
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   @NativeType("void")
/*       */   public static int glGetTexGeni(@NativeType("GLenum") int coord, @NativeType("GLenum") int pname) {
/*  3269 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*       */     try {
/*  3271 */       IntBuffer data = stack.callocInt(1);
/*  3272 */       nglGetTexGeniv(coord, pname, MemoryUtil.memAddress(data));
/*  3273 */       return data.get(0);
/*       */     } finally {
/*  3275 */       stack.setPointer(stackPointer);
/*       */     } 
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glGetTexGenfv(@NativeType("GLenum") int coord, @NativeType("GLenum") int pname, @NativeType("GLfloat *") FloatBuffer data) {
/*  3294 */     if (Checks.CHECKS) {
/*  3295 */       Checks.check(data, 4);
/*       */     }
/*  3297 */     nglGetTexGenfv(coord, pname, MemoryUtil.memAddress(data));
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   @NativeType("void")
/*       */   public static float glGetTexGenf(@NativeType("GLenum") int coord, @NativeType("GLenum") int pname) {
/*  3310 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*       */     try {
/*  3312 */       FloatBuffer data = stack.callocFloat(1);
/*  3313 */       nglGetTexGenfv(coord, pname, MemoryUtil.memAddress(data));
/*  3314 */       return data.get(0);
/*       */     } finally {
/*  3316 */       stack.setPointer(stackPointer);
/*       */     } 
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glGetTexGendv(@NativeType("GLenum") int coord, @NativeType("GLenum") int pname, @NativeType("GLdouble *") DoubleBuffer data) {
/*  3335 */     if (Checks.CHECKS) {
/*  3336 */       Checks.check(data, 4);
/*       */     }
/*  3338 */     nglGetTexGendv(coord, pname, MemoryUtil.memAddress(data));
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   @NativeType("void")
/*       */   public static double glGetTexGend(@NativeType("GLenum") int coord, @NativeType("GLenum") int pname) {
/*  3351 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*       */     try {
/*  3353 */       DoubleBuffer data = stack.callocDouble(1);
/*  3354 */       nglGetTexGendv(coord, pname, MemoryUtil.memAddress(data));
/*  3355 */       return data.get(0);
/*       */     } finally {
/*  3357 */       stack.setPointer(stackPointer);
/*       */     } 
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void nglGetTexImage(int tex, int level, int format, int type, long pixels) {
/*  3365 */     GL11C.nglGetTexImage(tex, level, format, type, pixels);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glGetTexImage(@NativeType("GLenum") int tex, @NativeType("GLint") int level, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void *") ByteBuffer pixels) {
/*  3380 */     GL11C.glGetTexImage(tex, level, format, type, pixels);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glGetTexImage(@NativeType("GLenum") int tex, @NativeType("GLint") int level, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void *") long pixels) {
/*  3395 */     GL11C.glGetTexImage(tex, level, format, type, pixels);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glGetTexImage(@NativeType("GLenum") int tex, @NativeType("GLint") int level, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void *") ShortBuffer pixels) {
/*  3410 */     GL11C.glGetTexImage(tex, level, format, type, pixels);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glGetTexImage(@NativeType("GLenum") int tex, @NativeType("GLint") int level, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void *") IntBuffer pixels) {
/*  3425 */     GL11C.glGetTexImage(tex, level, format, type, pixels);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glGetTexImage(@NativeType("GLenum") int tex, @NativeType("GLint") int level, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void *") FloatBuffer pixels) {
/*  3440 */     GL11C.glGetTexImage(tex, level, format, type, pixels);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glGetTexImage(@NativeType("GLenum") int tex, @NativeType("GLint") int level, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void *") DoubleBuffer pixels) {
/*  3455 */     GL11C.glGetTexImage(tex, level, format, type, pixels);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void nglGetTexLevelParameteriv(int target, int level, int pname, long params) {
/*  3462 */     GL11C.nglGetTexLevelParameteriv(target, level, pname, params);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glGetTexLevelParameteriv(@NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLenum") int pname, @NativeType("GLint *") IntBuffer params) {
/*  3476 */     GL11C.glGetTexLevelParameteriv(target, level, pname, params);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   @NativeType("void")
/*       */   public static int glGetTexLevelParameteri(@NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLenum") int pname) {
/*  3490 */     return GL11C.glGetTexLevelParameteri(target, level, pname);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void nglGetTexLevelParameterfv(int target, int level, int pname, long params) {
/*  3497 */     GL11C.nglGetTexLevelParameterfv(target, level, pname, params);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glGetTexLevelParameterfv(@NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLenum") int pname, @NativeType("GLfloat *") FloatBuffer params) {
/*  3511 */     GL11C.glGetTexLevelParameterfv(target, level, pname, params);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   @NativeType("void")
/*       */   public static float glGetTexLevelParameterf(@NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLenum") int pname) {
/*  3525 */     return GL11C.glGetTexLevelParameterf(target, level, pname);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void nglGetTexParameteriv(int target, int pname, long params) {
/*  3532 */     GL11C.nglGetTexParameteriv(target, pname, params);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glGetTexParameteriv(@NativeType("GLenum") int target, @NativeType("GLenum") int pname, @NativeType("GLint *") IntBuffer params) {
/*  3545 */     GL11C.glGetTexParameteriv(target, pname, params);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   @NativeType("void")
/*       */   public static int glGetTexParameteri(@NativeType("GLenum") int target, @NativeType("GLenum") int pname) {
/*  3558 */     return GL11C.glGetTexParameteri(target, pname);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void nglGetTexParameterfv(int target, int pname, long params) {
/*  3565 */     GL11C.nglGetTexParameterfv(target, pname, params);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glGetTexParameterfv(@NativeType("GLenum") int target, @NativeType("GLenum") int pname, @NativeType("GLfloat *") FloatBuffer params) {
/*  3578 */     GL11C.glGetTexParameterfv(target, pname, params);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   @NativeType("void")
/*       */   public static float glGetTexParameterf(@NativeType("GLenum") int target, @NativeType("GLenum") int pname) {
/*  3591 */     return GL11C.glGetTexParameterf(target, pname);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glHint(@NativeType("GLenum") int target, @NativeType("GLenum") int hint) {
/*  3606 */     GL11C.glHint(target, hint);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glIndexiv(@NativeType("GLint const *") IntBuffer index) {
/*  3677 */     if (Checks.CHECKS) {
/*  3678 */       Checks.check(index, 1);
/*       */     }
/*  3680 */     nglIndexiv(MemoryUtil.memAddress(index));
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glIndexubv(@NativeType("GLubyte const *") ByteBuffer index) {
/*  3696 */     if (Checks.CHECKS) {
/*  3697 */       Checks.check(index, 1);
/*       */     }
/*  3699 */     nglIndexubv(MemoryUtil.memAddress(index));
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glIndexsv(@NativeType("GLshort const *") ShortBuffer index) {
/*  3715 */     if (Checks.CHECKS) {
/*  3716 */       Checks.check(index, 1);
/*       */     }
/*  3718 */     nglIndexsv(MemoryUtil.memAddress(index));
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glIndexfv(@NativeType("GLfloat const *") FloatBuffer index) {
/*  3734 */     if (Checks.CHECKS) {
/*  3735 */       Checks.check(index, 1);
/*       */     }
/*  3737 */     nglIndexfv(MemoryUtil.memAddress(index));
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glIndexdv(@NativeType("GLdouble const *") DoubleBuffer index) {
/*  3753 */     if (Checks.CHECKS) {
/*  3754 */       Checks.check(index, 1);
/*       */     }
/*  3756 */     nglIndexdv(MemoryUtil.memAddress(index));
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glIndexPointer(@NativeType("GLenum") int type, @NativeType("GLsizei") int stride, @NativeType("void const *") ByteBuffer pointer) {
/*  3791 */     nglIndexPointer(type, stride, MemoryUtil.memAddress(pointer));
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glIndexPointer(@NativeType("GLenum") int type, @NativeType("GLsizei") int stride, @NativeType("void const *") long pointer) {
/*  3804 */     nglIndexPointer(type, stride, pointer);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glIndexPointer(@NativeType("GLsizei") int stride, @NativeType("void const *") ByteBuffer pointer) {
/*  3816 */     nglIndexPointer(5121, stride, MemoryUtil.memAddress(pointer));
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glIndexPointer(@NativeType("GLsizei") int stride, @NativeType("void const *") ShortBuffer pointer) {
/*  3828 */     nglIndexPointer(5122, stride, MemoryUtil.memAddress(pointer));
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glIndexPointer(@NativeType("GLsizei") int stride, @NativeType("void const *") IntBuffer pointer) {
/*  3840 */     nglIndexPointer(5124, stride, MemoryUtil.memAddress(pointer));
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glInterleavedArrays(@NativeType("GLenum") int format, @NativeType("GLsizei") int stride, @NativeType("void const *") ByteBuffer pointer) {
/*  3867 */     nglInterleavedArrays(format, stride, MemoryUtil.memAddress(pointer));
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glInterleavedArrays(@NativeType("GLenum") int format, @NativeType("GLsizei") int stride, @NativeType("void const *") long pointer) {
/*  3880 */     nglInterleavedArrays(format, stride, pointer);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glInterleavedArrays(@NativeType("GLenum") int format, @NativeType("GLsizei") int stride, @NativeType("void const *") ShortBuffer pointer) {
/*  3893 */     nglInterleavedArrays(format, stride, MemoryUtil.memAddress(pointer));
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glInterleavedArrays(@NativeType("GLenum") int format, @NativeType("GLsizei") int stride, @NativeType("void const *") IntBuffer pointer) {
/*  3906 */     nglInterleavedArrays(format, stride, MemoryUtil.memAddress(pointer));
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glInterleavedArrays(@NativeType("GLenum") int format, @NativeType("GLsizei") int stride, @NativeType("void const *") FloatBuffer pointer) {
/*  3919 */     nglInterleavedArrays(format, stride, MemoryUtil.memAddress(pointer));
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glInterleavedArrays(@NativeType("GLenum") int format, @NativeType("GLsizei") int stride, @NativeType("void const *") DoubleBuffer pointer) {
/*  3932 */     nglInterleavedArrays(format, stride, MemoryUtil.memAddress(pointer));
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   @NativeType("GLboolean")
/*       */   public static boolean glIsEnabled(@NativeType("GLenum") int cap) {
/*  3946 */     return GL11C.glIsEnabled(cap);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   @NativeType("GLboolean")
/*       */   public static boolean glIsTexture(@NativeType("GLuint") int texture) {
/*  3972 */     return GL11C.glIsTexture(texture);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glLightModeliv(@NativeType("GLenum") int pname, @NativeType("GLint const *") IntBuffer params) {
/*  4013 */     if (Checks.CHECKS) {
/*  4014 */       Checks.check(params, 4);
/*       */     }
/*  4016 */     nglLightModeliv(pname, MemoryUtil.memAddress(params));
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glLightModelfv(@NativeType("GLenum") int pname, @NativeType("GLfloat const *") FloatBuffer params) {
/*  4033 */     if (Checks.CHECKS) {
/*  4034 */       Checks.check(params, 4);
/*       */     }
/*  4036 */     nglLightModelfv(pname, MemoryUtil.memAddress(params));
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glLightiv(@NativeType("GLenum") int light, @NativeType("GLenum") int pname, @NativeType("GLint const *") IntBuffer params) {
/*  4080 */     if (Checks.CHECKS) {
/*  4081 */       Checks.check(params, 4);
/*       */     }
/*  4083 */     nglLightiv(light, pname, MemoryUtil.memAddress(params));
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glLightfv(@NativeType("GLenum") int light, @NativeType("GLenum") int pname, @NativeType("GLfloat const *") FloatBuffer params) {
/*  4101 */     if (Checks.CHECKS) {
/*  4102 */       Checks.check(params, 4);
/*       */     }
/*  4104 */     nglLightfv(light, pname, MemoryUtil.memAddress(params));
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glLineWidth(@NativeType("GLfloat") float width) {
/*  4131 */     GL11C.glLineWidth(width);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glLoadMatrixf(@NativeType("GLfloat const *") FloatBuffer m) {
/*  4170 */     if (Checks.CHECKS) {
/*  4171 */       Checks.check(m, 16);
/*       */     }
/*  4173 */     nglLoadMatrixf(MemoryUtil.memAddress(m));
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glLoadMatrixd(@NativeType("GLdouble const *") DoubleBuffer m) {
/*  4189 */     if (Checks.CHECKS) {
/*  4190 */       Checks.check(m, 16);
/*       */     }
/*  4192 */     nglLoadMatrixd(MemoryUtil.memAddress(m));
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glLogicOp(@NativeType("GLenum") int op) {
/*  4234 */     GL11C.glLogicOp(op);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glMap1f(@NativeType("GLenum") int target, @NativeType("GLfloat") float u1, @NativeType("GLfloat") float u2, @NativeType("GLint") int stride, @NativeType("GLint") int order, @NativeType("GLfloat const *") FloatBuffer points) {
/*  4256 */     if (Checks.CHECKS) {
/*  4257 */       Checks.check(points, order * stride);
/*       */     }
/*  4259 */     nglMap1f(target, u1, u2, stride, order, MemoryUtil.memAddress(points));
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glMap1d(@NativeType("GLenum") int target, @NativeType("GLdouble") double u1, @NativeType("GLdouble") double u2, @NativeType("GLint") int stride, @NativeType("GLint") int order, @NativeType("GLdouble const *") DoubleBuffer points) {
/*  4280 */     if (Checks.CHECKS) {
/*  4281 */       Checks.check(points, stride * order);
/*       */     }
/*  4283 */     nglMap1d(target, u1, u2, stride, order, MemoryUtil.memAddress(points));
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glMap2f(@NativeType("GLenum") int target, @NativeType("GLfloat") float u1, @NativeType("GLfloat") float u2, @NativeType("GLint") int ustride, @NativeType("GLint") int uorder, @NativeType("GLfloat") float v1, @NativeType("GLfloat") float v2, @NativeType("GLint") int vstride, @NativeType("GLint") int vorder, @NativeType("GLfloat const *") FloatBuffer points) {
/*  4308 */     if (Checks.CHECKS) {
/*  4309 */       Checks.check(points, ustride * uorder * vstride * vorder);
/*       */     }
/*  4311 */     nglMap2f(target, u1, u2, ustride, uorder, v1, v2, vstride, vorder, MemoryUtil.memAddress(points));
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glMap2d(@NativeType("GLenum") int target, @NativeType("GLdouble") double u1, @NativeType("GLdouble") double u2, @NativeType("GLint") int ustride, @NativeType("GLint") int uorder, @NativeType("GLdouble") double v1, @NativeType("GLdouble") double v2, @NativeType("GLint") int vstride, @NativeType("GLint") int vorder, @NativeType("GLdouble const *") DoubleBuffer points) {
/*  4336 */     if (Checks.CHECKS) {
/*  4337 */       Checks.check(points, ustride * uorder * vstride * vorder);
/*       */     }
/*  4339 */     nglMap2d(target, u1, u2, ustride, uorder, v1, v2, vstride, vorder, MemoryUtil.memAddress(points));
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glMaterialiv(@NativeType("GLenum") int face, @NativeType("GLenum") int pname, @NativeType("GLint const *") IntBuffer params) {
/*  4441 */     if (Checks.CHECKS) {
/*  4442 */       Checks.check(params, 4);
/*       */     }
/*  4444 */     nglMaterialiv(face, pname, MemoryUtil.memAddress(params));
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glMaterialfv(@NativeType("GLenum") int face, @NativeType("GLenum") int pname, @NativeType("GLfloat const *") FloatBuffer params) {
/*  4462 */     if (Checks.CHECKS) {
/*  4463 */       Checks.check(params, 4);
/*       */     }
/*  4465 */     nglMaterialfv(face, pname, MemoryUtil.memAddress(params));
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glMultMatrixf(@NativeType("GLfloat const *") FloatBuffer m) {
/*  4492 */     if (Checks.CHECKS) {
/*  4493 */       Checks.check(m, 16);
/*       */     }
/*  4495 */     nglMultMatrixf(MemoryUtil.memAddress(m));
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glMultMatrixd(@NativeType("GLdouble const *") DoubleBuffer m) {
/*  4511 */     if (Checks.CHECKS) {
/*  4512 */       Checks.check(m, 16);
/*       */     }
/*  4514 */     nglMultMatrixd(MemoryUtil.memAddress(m));
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glNormal3fv(@NativeType("GLfloat const *") FloatBuffer v) {
/*  4645 */     if (Checks.CHECKS) {
/*  4646 */       Checks.check(v, 3);
/*       */     }
/*  4648 */     nglNormal3fv(MemoryUtil.memAddress(v));
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glNormal3bv(@NativeType("GLbyte const *") ByteBuffer v) {
/*  4664 */     if (Checks.CHECKS) {
/*  4665 */       Checks.check(v, 3);
/*       */     }
/*  4667 */     nglNormal3bv(MemoryUtil.memAddress(v));
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glNormal3sv(@NativeType("GLshort const *") ShortBuffer v) {
/*  4683 */     if (Checks.CHECKS) {
/*  4684 */       Checks.check(v, 3);
/*       */     }
/*  4686 */     nglNormal3sv(MemoryUtil.memAddress(v));
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glNormal3iv(@NativeType("GLint const *") IntBuffer v) {
/*  4702 */     if (Checks.CHECKS) {
/*  4703 */       Checks.check(v, 3);
/*       */     }
/*  4705 */     nglNormal3iv(MemoryUtil.memAddress(v));
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glNormal3dv(@NativeType("GLdouble const *") DoubleBuffer v) {
/*  4721 */     if (Checks.CHECKS) {
/*  4722 */       Checks.check(v, 3);
/*       */     }
/*  4724 */     nglNormal3dv(MemoryUtil.memAddress(v));
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glNormalPointer(@NativeType("GLenum") int type, @NativeType("GLsizei") int stride, @NativeType("void const *") ByteBuffer pointer) {
/*  4742 */     nglNormalPointer(type, stride, MemoryUtil.memAddress(pointer));
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glNormalPointer(@NativeType("GLenum") int type, @NativeType("GLsizei") int stride, @NativeType("void const *") long pointer) {
/*  4755 */     nglNormalPointer(type, stride, pointer);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glNormalPointer(@NativeType("GLenum") int type, @NativeType("GLsizei") int stride, @NativeType("void const *") ShortBuffer pointer) {
/*  4768 */     nglNormalPointer(type, stride, MemoryUtil.memAddress(pointer));
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glNormalPointer(@NativeType("GLenum") int type, @NativeType("GLsizei") int stride, @NativeType("void const *") IntBuffer pointer) {
/*  4781 */     nglNormalPointer(type, stride, MemoryUtil.memAddress(pointer));
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glNormalPointer(@NativeType("GLenum") int type, @NativeType("GLsizei") int stride, @NativeType("void const *") FloatBuffer pointer) {
/*  4794 */     nglNormalPointer(type, stride, MemoryUtil.memAddress(pointer));
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glPixelMapfv(@NativeType("GLenum") int map, @NativeType("GLsizei") int size, @NativeType("GLfloat const *") long values) {
/*  4857 */     nglPixelMapfv(map, size, values);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glPixelMapfv(@NativeType("GLenum") int map, @NativeType("GLfloat const *") FloatBuffer values) {
/*  4869 */     nglPixelMapfv(map, values.remaining(), MemoryUtil.memAddress(values));
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glPixelMapusv(@NativeType("GLenum") int map, @NativeType("GLsizei") int size, @NativeType("GLushort const *") long values) {
/*  4891 */     nglPixelMapusv(map, size, values);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glPixelMapusv(@NativeType("GLenum") int map, @NativeType("GLushort const *") ShortBuffer values) {
/*  4903 */     nglPixelMapusv(map, values.remaining(), MemoryUtil.memAddress(values));
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glPixelMapuiv(@NativeType("GLenum") int map, @NativeType("GLsizei") int size, @NativeType("GLuint const *") long values) {
/*  4925 */     nglPixelMapuiv(map, size, values);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glPixelMapuiv(@NativeType("GLenum") int map, @NativeType("GLuint const *") IntBuffer values) {
/*  4937 */     nglPixelMapuiv(map, values.remaining(), MemoryUtil.memAddress(values));
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glPixelStorei(@NativeType("GLenum") int pname, @NativeType("GLint") int param) {
/*  4951 */     GL11C.glPixelStorei(pname, param);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glPixelStoref(@NativeType("GLenum") int pname, @NativeType("GLfloat") float param) {
/*  4965 */     GL11C.glPixelStoref(pname, param);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glPointSize(@NativeType("GLfloat") float size) {
/*  5022 */     GL11C.glPointSize(size);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glPolygonMode(@NativeType("GLenum") int face, @NativeType("GLenum") int mode) {
/*  5040 */     GL11C.glPolygonMode(face, mode);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glPolygonOffset(@NativeType("GLfloat") float factor, @NativeType("GLfloat") float units) {
/*  5058 */     GL11C.glPolygonOffset(factor, units);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glPolygonStipple(@NativeType("GLubyte const *") ByteBuffer pattern) {
/*  5081 */     if (Checks.CHECKS) {
/*  5082 */       Checks.check(pattern, 128);
/*       */     }
/*  5084 */     nglPolygonStipple(MemoryUtil.memAddress(pattern));
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glPolygonStipple(@NativeType("GLubyte const *") long pattern) {
/*  5102 */     nglPolygonStipple(pattern);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glPrioritizeTextures(@NativeType("GLuint const *") IntBuffer textures, @NativeType("GLfloat const *") FloatBuffer priorities) {
/*  5196 */     if (Checks.CHECKS) {
/*  5197 */       Checks.check(priorities, textures.remaining());
/*       */     }
/*  5199 */     nglPrioritizeTextures(textures.remaining(), MemoryUtil.memAddress(textures), MemoryUtil.memAddress(priorities));
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glRasterPos2iv(@NativeType("GLint const *") IntBuffer coords) {
/*  5289 */     if (Checks.CHECKS) {
/*  5290 */       Checks.check(coords, 2);
/*       */     }
/*  5292 */     nglRasterPos2iv(MemoryUtil.memAddress(coords));
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glRasterPos2sv(@NativeType("GLshort const *") ShortBuffer coords) {
/*  5308 */     if (Checks.CHECKS) {
/*  5309 */       Checks.check(coords, 2);
/*       */     }
/*  5311 */     nglRasterPos2sv(MemoryUtil.memAddress(coords));
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glRasterPos2fv(@NativeType("GLfloat const *") FloatBuffer coords) {
/*  5327 */     if (Checks.CHECKS) {
/*  5328 */       Checks.check(coords, 2);
/*       */     }
/*  5330 */     nglRasterPos2fv(MemoryUtil.memAddress(coords));
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glRasterPos2dv(@NativeType("GLdouble const *") DoubleBuffer coords) {
/*  5346 */     if (Checks.CHECKS) {
/*  5347 */       Checks.check(coords, 2);
/*       */     }
/*  5349 */     nglRasterPos2dv(MemoryUtil.memAddress(coords));
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glRasterPos3iv(@NativeType("GLint const *") IntBuffer coords) {
/*  5417 */     if (Checks.CHECKS) {
/*  5418 */       Checks.check(coords, 3);
/*       */     }
/*  5420 */     nglRasterPos3iv(MemoryUtil.memAddress(coords));
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glRasterPos3sv(@NativeType("GLshort const *") ShortBuffer coords) {
/*  5436 */     if (Checks.CHECKS) {
/*  5437 */       Checks.check(coords, 3);
/*       */     }
/*  5439 */     nglRasterPos3sv(MemoryUtil.memAddress(coords));
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glRasterPos3fv(@NativeType("GLfloat const *") FloatBuffer coords) {
/*  5455 */     if (Checks.CHECKS) {
/*  5456 */       Checks.check(coords, 3);
/*       */     }
/*  5458 */     nglRasterPos3fv(MemoryUtil.memAddress(coords));
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glRasterPos3dv(@NativeType("GLdouble const *") DoubleBuffer coords) {
/*  5474 */     if (Checks.CHECKS) {
/*  5475 */       Checks.check(coords, 3);
/*       */     }
/*  5477 */     nglRasterPos3dv(MemoryUtil.memAddress(coords));
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glRasterPos4iv(@NativeType("GLint const *") IntBuffer coords) {
/*  5549 */     if (Checks.CHECKS) {
/*  5550 */       Checks.check(coords, 4);
/*       */     }
/*  5552 */     nglRasterPos4iv(MemoryUtil.memAddress(coords));
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glRasterPos4sv(@NativeType("GLshort const *") ShortBuffer coords) {
/*  5568 */     if (Checks.CHECKS) {
/*  5569 */       Checks.check(coords, 4);
/*       */     }
/*  5571 */     nglRasterPos4sv(MemoryUtil.memAddress(coords));
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glRasterPos4fv(@NativeType("GLfloat const *") FloatBuffer coords) {
/*  5587 */     if (Checks.CHECKS) {
/*  5588 */       Checks.check(coords, 4);
/*       */     }
/*  5590 */     nglRasterPos4fv(MemoryUtil.memAddress(coords));
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glRasterPos4dv(@NativeType("GLdouble const *") DoubleBuffer coords) {
/*  5606 */     if (Checks.CHECKS) {
/*  5607 */       Checks.check(coords, 4);
/*       */     }
/*  5609 */     nglRasterPos4dv(MemoryUtil.memAddress(coords));
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glReadBuffer(@NativeType("GLenum") int src) {
/*  5625 */     GL11C.glReadBuffer(src);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void nglReadPixels(int x, int y, int width, int height, int format, int type, long pixels) {
/*  5632 */     GL11C.nglReadPixels(x, y, width, height, format, type, pixels);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glReadPixels(@NativeType("GLint") int x, @NativeType("GLint") int y, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void *") ByteBuffer pixels) {
/*  5653 */     GL11C.glReadPixels(x, y, width, height, format, type, pixels);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glReadPixels(@NativeType("GLint") int x, @NativeType("GLint") int y, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void *") long pixels) {
/*  5674 */     GL11C.glReadPixels(x, y, width, height, format, type, pixels);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glReadPixels(@NativeType("GLint") int x, @NativeType("GLint") int y, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void *") ShortBuffer pixels) {
/*  5695 */     GL11C.glReadPixels(x, y, width, height, format, type, pixels);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glReadPixels(@NativeType("GLint") int x, @NativeType("GLint") int y, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void *") IntBuffer pixels) {
/*  5716 */     GL11C.glReadPixels(x, y, width, height, format, type, pixels);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glReadPixels(@NativeType("GLint") int x, @NativeType("GLint") int y, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void *") FloatBuffer pixels) {
/*  5737 */     GL11C.glReadPixels(x, y, width, height, format, type, pixels);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glRectiv(@NativeType("GLint const *") IntBuffer v1, @NativeType("GLint const *") IntBuffer v2) {
/*  5823 */     if (Checks.CHECKS) {
/*  5824 */       Checks.check(v1, 2);
/*  5825 */       Checks.check(v2, 2);
/*       */     } 
/*  5827 */     nglRectiv(MemoryUtil.memAddress(v1), MemoryUtil.memAddress(v2));
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glRectsv(@NativeType("GLshort const *") ShortBuffer v1, @NativeType("GLshort const *") ShortBuffer v2) {
/*  5844 */     if (Checks.CHECKS) {
/*  5845 */       Checks.check(v1, 2);
/*  5846 */       Checks.check(v2, 2);
/*       */     } 
/*  5848 */     nglRectsv(MemoryUtil.memAddress(v1), MemoryUtil.memAddress(v2));
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glRectfv(@NativeType("GLfloat const *") FloatBuffer v1, @NativeType("GLfloat const *") FloatBuffer v2) {
/*  5865 */     if (Checks.CHECKS) {
/*  5866 */       Checks.check(v1, 2);
/*  5867 */       Checks.check(v2, 2);
/*       */     } 
/*  5869 */     nglRectfv(MemoryUtil.memAddress(v1), MemoryUtil.memAddress(v2));
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glRectdv(@NativeType("GLdouble const *") DoubleBuffer v1, @NativeType("GLdouble const *") DoubleBuffer v2) {
/*  5886 */     if (Checks.CHECKS) {
/*  5887 */       Checks.check(v1, 2);
/*  5888 */       Checks.check(v2, 2);
/*       */     } 
/*  5890 */     nglRectdv(MemoryUtil.memAddress(v1), MemoryUtil.memAddress(v2));
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glScissor(@NativeType("GLint") int x, @NativeType("GLint") int y, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height) {
/*  6005 */     GL11C.glScissor(x, y, width, height);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glSelectBuffer(@NativeType("GLuint *") IntBuffer buffer) {
/*  6025 */     nglSelectBuffer(buffer.remaining(), MemoryUtil.memAddress(buffer));
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glStencilFunc(@NativeType("GLenum") int func, @NativeType("GLint") int ref, @NativeType("GLuint") int mask) {
/*  6060 */     GL11C.glStencilFunc(func, ref, mask);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glStencilMask(@NativeType("GLuint") int mask) {
/*  6076 */     GL11C.glStencilMask(mask);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glStencilOp(@NativeType("GLenum") int sfail, @NativeType("GLenum") int dpfail, @NativeType("GLenum") int dppass) {
/*  6099 */     GL11C.glStencilOp(sfail, dpfail, dppass);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glTexCoord1fv(@NativeType("GLfloat const *") FloatBuffer v) {
/*  6159 */     if (Checks.CHECKS) {
/*  6160 */       Checks.check(v, 1);
/*       */     }
/*  6162 */     nglTexCoord1fv(MemoryUtil.memAddress(v));
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glTexCoord1sv(@NativeType("GLshort const *") ShortBuffer v) {
/*  6178 */     if (Checks.CHECKS) {
/*  6179 */       Checks.check(v, 1);
/*       */     }
/*  6181 */     nglTexCoord1sv(MemoryUtil.memAddress(v));
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glTexCoord1iv(@NativeType("GLint const *") IntBuffer v) {
/*  6197 */     if (Checks.CHECKS) {
/*  6198 */       Checks.check(v, 1);
/*       */     }
/*  6200 */     nglTexCoord1iv(MemoryUtil.memAddress(v));
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glTexCoord1dv(@NativeType("GLdouble const *") DoubleBuffer v) {
/*  6216 */     if (Checks.CHECKS) {
/*  6217 */       Checks.check(v, 1);
/*       */     }
/*  6219 */     nglTexCoord1dv(MemoryUtil.memAddress(v));
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glTexCoord2fv(@NativeType("GLfloat const *") FloatBuffer v) {
/*  6283 */     if (Checks.CHECKS) {
/*  6284 */       Checks.check(v, 2);
/*       */     }
/*  6286 */     nglTexCoord2fv(MemoryUtil.memAddress(v));
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glTexCoord2sv(@NativeType("GLshort const *") ShortBuffer v) {
/*  6302 */     if (Checks.CHECKS) {
/*  6303 */       Checks.check(v, 2);
/*       */     }
/*  6305 */     nglTexCoord2sv(MemoryUtil.memAddress(v));
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glTexCoord2iv(@NativeType("GLint const *") IntBuffer v) {
/*  6321 */     if (Checks.CHECKS) {
/*  6322 */       Checks.check(v, 2);
/*       */     }
/*  6324 */     nglTexCoord2iv(MemoryUtil.memAddress(v));
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glTexCoord2dv(@NativeType("GLdouble const *") DoubleBuffer v) {
/*  6340 */     if (Checks.CHECKS) {
/*  6341 */       Checks.check(v, 2);
/*       */     }
/*  6343 */     nglTexCoord2dv(MemoryUtil.memAddress(v));
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glTexCoord3fv(@NativeType("GLfloat const *") FloatBuffer v) {
/*  6411 */     if (Checks.CHECKS) {
/*  6412 */       Checks.check(v, 3);
/*       */     }
/*  6414 */     nglTexCoord3fv(MemoryUtil.memAddress(v));
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glTexCoord3sv(@NativeType("GLshort const *") ShortBuffer v) {
/*  6430 */     if (Checks.CHECKS) {
/*  6431 */       Checks.check(v, 3);
/*       */     }
/*  6433 */     nglTexCoord3sv(MemoryUtil.memAddress(v));
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glTexCoord3iv(@NativeType("GLint const *") IntBuffer v) {
/*  6449 */     if (Checks.CHECKS) {
/*  6450 */       Checks.check(v, 3);
/*       */     }
/*  6452 */     nglTexCoord3iv(MemoryUtil.memAddress(v));
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glTexCoord3dv(@NativeType("GLdouble const *") DoubleBuffer v) {
/*  6468 */     if (Checks.CHECKS) {
/*  6469 */       Checks.check(v, 3);
/*       */     }
/*  6471 */     nglTexCoord3dv(MemoryUtil.memAddress(v));
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glTexCoord4fv(@NativeType("GLfloat const *") FloatBuffer v) {
/*  6543 */     if (Checks.CHECKS) {
/*  6544 */       Checks.check(v, 4);
/*       */     }
/*  6546 */     nglTexCoord4fv(MemoryUtil.memAddress(v));
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glTexCoord4sv(@NativeType("GLshort const *") ShortBuffer v) {
/*  6562 */     if (Checks.CHECKS) {
/*  6563 */       Checks.check(v, 4);
/*       */     }
/*  6565 */     nglTexCoord4sv(MemoryUtil.memAddress(v));
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glTexCoord4iv(@NativeType("GLint const *") IntBuffer v) {
/*  6581 */     if (Checks.CHECKS) {
/*  6582 */       Checks.check(v, 4);
/*       */     }
/*  6584 */     nglTexCoord4iv(MemoryUtil.memAddress(v));
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glTexCoord4dv(@NativeType("GLdouble const *") DoubleBuffer v) {
/*  6600 */     if (Checks.CHECKS) {
/*  6601 */       Checks.check(v, 4);
/*       */     }
/*  6603 */     nglTexCoord4dv(MemoryUtil.memAddress(v));
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glTexCoordPointer(@NativeType("GLint") int size, @NativeType("GLenum") int type, @NativeType("GLsizei") int stride, @NativeType("void const *") ByteBuffer pointer) {
/*  6622 */     nglTexCoordPointer(size, type, stride, MemoryUtil.memAddress(pointer));
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glTexCoordPointer(@NativeType("GLint") int size, @NativeType("GLenum") int type, @NativeType("GLsizei") int stride, @NativeType("void const *") long pointer) {
/*  6636 */     nglTexCoordPointer(size, type, stride, pointer);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glTexCoordPointer(@NativeType("GLint") int size, @NativeType("GLenum") int type, @NativeType("GLsizei") int stride, @NativeType("void const *") ShortBuffer pointer) {
/*  6650 */     nglTexCoordPointer(size, type, stride, MemoryUtil.memAddress(pointer));
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glTexCoordPointer(@NativeType("GLint") int size, @NativeType("GLenum") int type, @NativeType("GLsizei") int stride, @NativeType("void const *") IntBuffer pointer) {
/*  6664 */     nglTexCoordPointer(size, type, stride, MemoryUtil.memAddress(pointer));
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glTexCoordPointer(@NativeType("GLint") int size, @NativeType("GLenum") int type, @NativeType("GLsizei") int stride, @NativeType("void const *") FloatBuffer pointer) {
/*  6678 */     nglTexCoordPointer(size, type, stride, MemoryUtil.memAddress(pointer));
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glTexEnviv(@NativeType("GLenum") int target, @NativeType("GLenum") int pname, @NativeType("GLint const *") IntBuffer params) {
/*  6710 */     if (Checks.CHECKS) {
/*  6711 */       Checks.check(params, 4);
/*       */     }
/*  6713 */     nglTexEnviv(target, pname, MemoryUtil.memAddress(params));
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glTexEnvfv(@NativeType("GLenum") int target, @NativeType("GLenum") int pname, @NativeType("GLfloat const *") FloatBuffer params) {
/*  6744 */     if (Checks.CHECKS) {
/*  6745 */       Checks.check(params, 4);
/*       */     }
/*  6747 */     nglTexEnvfv(target, pname, MemoryUtil.memAddress(params));
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glTexGeniv(@NativeType("GLenum") int coord, @NativeType("GLenum") int pname, @NativeType("GLint const *") IntBuffer params) {
/*  6786 */     if (Checks.CHECKS) {
/*  6787 */       Checks.check(params, 4);
/*       */     }
/*  6789 */     nglTexGeniv(coord, pname, MemoryUtil.memAddress(params));
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glTexGenfv(@NativeType("GLenum") int coord, @NativeType("GLenum") int pname, @NativeType("GLfloat const *") FloatBuffer params) {
/*  6820 */     if (Checks.CHECKS) {
/*  6821 */       Checks.check(params, 4);
/*       */     }
/*  6823 */     nglTexGenfv(coord, pname, MemoryUtil.memAddress(params));
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glTexGendv(@NativeType("GLenum") int coord, @NativeType("GLenum") int pname, @NativeType("GLdouble const *") DoubleBuffer params) {
/*  6854 */     if (Checks.CHECKS) {
/*  6855 */       Checks.check(params, 4);
/*       */     }
/*  6857 */     nglTexGendv(coord, pname, MemoryUtil.memAddress(params));
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void nglTexImage1D(int target, int level, int internalformat, int width, int border, int format, int type, long pixels) {
/*  6864 */     GL11C.nglTexImage1D(target, level, internalformat, width, border, format, type, pixels);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glTexImage1D(@NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int internalformat, @NativeType("GLsizei") int width, @NativeType("GLint") int border, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @Nullable @NativeType("void const *") ByteBuffer pixels) {
/*  6882 */     GL11C.glTexImage1D(target, level, internalformat, width, border, format, type, pixels);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glTexImage1D(@NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int internalformat, @NativeType("GLsizei") int width, @NativeType("GLint") int border, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @Nullable @NativeType("void const *") long pixels) {
/*  6900 */     GL11C.glTexImage1D(target, level, internalformat, width, border, format, type, pixels);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glTexImage1D(@NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int internalformat, @NativeType("GLsizei") int width, @NativeType("GLint") int border, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @Nullable @NativeType("void const *") ShortBuffer pixels) {
/*  6918 */     GL11C.glTexImage1D(target, level, internalformat, width, border, format, type, pixels);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glTexImage1D(@NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int internalformat, @NativeType("GLsizei") int width, @NativeType("GLint") int border, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @Nullable @NativeType("void const *") IntBuffer pixels) {
/*  6936 */     GL11C.glTexImage1D(target, level, internalformat, width, border, format, type, pixels);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glTexImage1D(@NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int internalformat, @NativeType("GLsizei") int width, @NativeType("GLint") int border, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @Nullable @NativeType("void const *") FloatBuffer pixels) {
/*  6954 */     GL11C.glTexImage1D(target, level, internalformat, width, border, format, type, pixels);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glTexImage1D(@NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int internalformat, @NativeType("GLsizei") int width, @NativeType("GLint") int border, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @Nullable @NativeType("void const *") DoubleBuffer pixels) {
/*  6972 */     GL11C.glTexImage1D(target, level, internalformat, width, border, format, type, pixels);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void nglTexImage2D(int target, int level, int internalformat, int width, int height, int border, int format, int type, long pixels) {
/*  6979 */     GL11C.nglTexImage2D(target, level, internalformat, width, height, border, format, type, pixels);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glTexImage2D(@NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int internalformat, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLint") int border, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @Nullable @NativeType("void const *") ByteBuffer pixels) {
/*  6998 */     GL11C.glTexImage2D(target, level, internalformat, width, height, border, format, type, pixels);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glTexImage2D(@NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int internalformat, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLint") int border, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @Nullable @NativeType("void const *") long pixels) {
/*  7017 */     GL11C.glTexImage2D(target, level, internalformat, width, height, border, format, type, pixels);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glTexImage2D(@NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int internalformat, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLint") int border, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @Nullable @NativeType("void const *") ShortBuffer pixels) {
/*  7036 */     GL11C.glTexImage2D(target, level, internalformat, width, height, border, format, type, pixels);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glTexImage2D(@NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int internalformat, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLint") int border, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @Nullable @NativeType("void const *") IntBuffer pixels) {
/*  7055 */     GL11C.glTexImage2D(target, level, internalformat, width, height, border, format, type, pixels);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glTexImage2D(@NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int internalformat, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLint") int border, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @Nullable @NativeType("void const *") FloatBuffer pixels) {
/*  7074 */     GL11C.glTexImage2D(target, level, internalformat, width, height, border, format, type, pixels);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glTexImage2D(@NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int internalformat, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLint") int border, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @Nullable @NativeType("void const *") DoubleBuffer pixels) {
/*  7093 */     GL11C.glTexImage2D(target, level, internalformat, width, height, border, format, type, pixels);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glCopyTexImage1D(@NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLenum") int internalFormat, @NativeType("GLint") int x, @NativeType("GLint") int y, @NativeType("GLsizei") int width, @NativeType("GLint") int border) {
/*  7116 */     GL11C.glCopyTexImage1D(target, level, internalFormat, x, y, width, border);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glCopyTexImage2D(@NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLenum") int internalFormat, @NativeType("GLint") int x, @NativeType("GLint") int y, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLint") int border) {
/*  7150 */     GL11C.glCopyTexImage2D(target, level, internalFormat, x, y, width, height, border);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glCopyTexSubImage1D(@NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int xoffset, @NativeType("GLint") int x, @NativeType("GLint") int y, @NativeType("GLsizei") int width) {
/*  7170 */     GL11C.glCopyTexSubImage1D(target, level, xoffset, x, y, width);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glCopyTexSubImage2D(@NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int xoffset, @NativeType("GLint") int yoffset, @NativeType("GLint") int x, @NativeType("GLint") int y, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height) {
/*  7192 */     GL11C.glCopyTexSubImage2D(target, level, xoffset, yoffset, x, y, width, height);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glTexParameteri(@NativeType("GLenum") int target, @NativeType("GLenum") int pname, @NativeType("GLint") int param) {
/*  7207 */     GL11C.glTexParameteri(target, pname, param);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void nglTexParameteriv(int target, int pname, long params) {
/*  7214 */     GL11C.nglTexParameteriv(target, pname, params);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glTexParameteriv(@NativeType("GLenum") int target, @NativeType("GLenum") int pname, @NativeType("GLint const *") IntBuffer params) {
/*  7227 */     GL11C.glTexParameteriv(target, pname, params);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glTexParameterf(@NativeType("GLenum") int target, @NativeType("GLenum") int pname, @NativeType("GLfloat") float param) {
/*  7242 */     GL11C.glTexParameterf(target, pname, param);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void nglTexParameterfv(int target, int pname, long params) {
/*  7249 */     GL11C.nglTexParameterfv(target, pname, params);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glTexParameterfv(@NativeType("GLenum") int target, @NativeType("GLenum") int pname, @NativeType("GLfloat const *") FloatBuffer params) {
/*  7262 */     GL11C.glTexParameterfv(target, pname, params);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void nglTexSubImage1D(int target, int level, int xoffset, int width, int format, int type, long pixels) {
/*  7269 */     GL11C.nglTexSubImage1D(target, level, xoffset, width, format, type, pixels);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glTexSubImage1D(@NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int xoffset, @NativeType("GLsizei") int width, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void const *") ByteBuffer pixels) {
/*  7286 */     GL11C.glTexSubImage1D(target, level, xoffset, width, format, type, pixels);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glTexSubImage1D(@NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int xoffset, @NativeType("GLsizei") int width, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void const *") long pixels) {
/*  7303 */     GL11C.glTexSubImage1D(target, level, xoffset, width, format, type, pixels);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glTexSubImage1D(@NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int xoffset, @NativeType("GLsizei") int width, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void const *") ShortBuffer pixels) {
/*  7320 */     GL11C.glTexSubImage1D(target, level, xoffset, width, format, type, pixels);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glTexSubImage1D(@NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int xoffset, @NativeType("GLsizei") int width, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void const *") IntBuffer pixels) {
/*  7337 */     GL11C.glTexSubImage1D(target, level, xoffset, width, format, type, pixels);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glTexSubImage1D(@NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int xoffset, @NativeType("GLsizei") int width, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void const *") FloatBuffer pixels) {
/*  7354 */     GL11C.glTexSubImage1D(target, level, xoffset, width, format, type, pixels);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glTexSubImage1D(@NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int xoffset, @NativeType("GLsizei") int width, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void const *") DoubleBuffer pixels) {
/*  7371 */     GL11C.glTexSubImage1D(target, level, xoffset, width, format, type, pixels);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void nglTexSubImage2D(int target, int level, int xoffset, int yoffset, int width, int height, int format, int type, long pixels) {
/*  7378 */     GL11C.nglTexSubImage2D(target, level, xoffset, yoffset, width, height, format, type, pixels);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glTexSubImage2D(@NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int xoffset, @NativeType("GLint") int yoffset, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void const *") ByteBuffer pixels) {
/*  7398 */     GL11C.glTexSubImage2D(target, level, xoffset, yoffset, width, height, format, type, pixels);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glTexSubImage2D(@NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int xoffset, @NativeType("GLint") int yoffset, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void const *") long pixels) {
/*  7418 */     GL11C.glTexSubImage2D(target, level, xoffset, yoffset, width, height, format, type, pixels);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glTexSubImage2D(@NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int xoffset, @NativeType("GLint") int yoffset, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void const *") ShortBuffer pixels) {
/*  7438 */     GL11C.glTexSubImage2D(target, level, xoffset, yoffset, width, height, format, type, pixels);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glTexSubImage2D(@NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int xoffset, @NativeType("GLint") int yoffset, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void const *") IntBuffer pixels) {
/*  7458 */     GL11C.glTexSubImage2D(target, level, xoffset, yoffset, width, height, format, type, pixels);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glTexSubImage2D(@NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int xoffset, @NativeType("GLint") int yoffset, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void const *") FloatBuffer pixels) {
/*  7478 */     GL11C.glTexSubImage2D(target, level, xoffset, yoffset, width, height, format, type, pixels);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glTexSubImage2D(@NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int xoffset, @NativeType("GLint") int yoffset, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void const *") DoubleBuffer pixels) {
/*  7498 */     GL11C.glTexSubImage2D(target, level, xoffset, yoffset, width, height, format, type, pixels);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glVertex2fv(@NativeType("GLfloat const *") FloatBuffer coords) {
/*  7598 */     if (Checks.CHECKS) {
/*  7599 */       Checks.check(coords, 2);
/*       */     }
/*  7601 */     nglVertex2fv(MemoryUtil.memAddress(coords));
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glVertex2sv(@NativeType("GLshort const *") ShortBuffer coords) {
/*  7617 */     if (Checks.CHECKS) {
/*  7618 */       Checks.check(coords, 2);
/*       */     }
/*  7620 */     nglVertex2sv(MemoryUtil.memAddress(coords));
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glVertex2iv(@NativeType("GLint const *") IntBuffer coords) {
/*  7636 */     if (Checks.CHECKS) {
/*  7637 */       Checks.check(coords, 2);
/*       */     }
/*  7639 */     nglVertex2iv(MemoryUtil.memAddress(coords));
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glVertex2dv(@NativeType("GLdouble const *") DoubleBuffer coords) {
/*  7655 */     if (Checks.CHECKS) {
/*  7656 */       Checks.check(coords, 2);
/*       */     }
/*  7658 */     nglVertex2dv(MemoryUtil.memAddress(coords));
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glVertex3fv(@NativeType("GLfloat const *") FloatBuffer coords) {
/*  7727 */     if (Checks.CHECKS) {
/*  7728 */       Checks.check(coords, 3);
/*       */     }
/*  7730 */     nglVertex3fv(MemoryUtil.memAddress(coords));
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glVertex3sv(@NativeType("GLshort const *") ShortBuffer coords) {
/*  7746 */     if (Checks.CHECKS) {
/*  7747 */       Checks.check(coords, 3);
/*       */     }
/*  7749 */     nglVertex3sv(MemoryUtil.memAddress(coords));
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glVertex3iv(@NativeType("GLint const *") IntBuffer coords) {
/*  7765 */     if (Checks.CHECKS) {
/*  7766 */       Checks.check(coords, 3);
/*       */     }
/*  7768 */     nglVertex3iv(MemoryUtil.memAddress(coords));
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glVertex3dv(@NativeType("GLdouble const *") DoubleBuffer coords) {
/*  7784 */     if (Checks.CHECKS) {
/*  7785 */       Checks.check(coords, 3);
/*       */     }
/*  7787 */     nglVertex3dv(MemoryUtil.memAddress(coords));
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glVertex4fv(@NativeType("GLfloat const *") FloatBuffer coords) {
/*  7859 */     if (Checks.CHECKS) {
/*  7860 */       Checks.check(coords, 4);
/*       */     }
/*  7862 */     nglVertex4fv(MemoryUtil.memAddress(coords));
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glVertex4sv(@NativeType("GLshort const *") ShortBuffer coords) {
/*  7878 */     if (Checks.CHECKS) {
/*  7879 */       Checks.check(coords, 4);
/*       */     }
/*  7881 */     nglVertex4sv(MemoryUtil.memAddress(coords));
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glVertex4iv(@NativeType("GLint const *") IntBuffer coords) {
/*  7897 */     if (Checks.CHECKS) {
/*  7898 */       Checks.check(coords, 4);
/*       */     }
/*  7900 */     nglVertex4iv(MemoryUtil.memAddress(coords));
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glVertex4dv(@NativeType("GLdouble const *") DoubleBuffer coords) {
/*  7916 */     if (Checks.CHECKS) {
/*  7917 */       Checks.check(coords, 4);
/*       */     }
/*  7919 */     nglVertex4dv(MemoryUtil.memAddress(coords));
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glVertexPointer(@NativeType("GLint") int size, @NativeType("GLenum") int type, @NativeType("GLsizei") int stride, @NativeType("void const *") ByteBuffer pointer) {
/*  7938 */     nglVertexPointer(size, type, stride, MemoryUtil.memAddress(pointer));
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glVertexPointer(@NativeType("GLint") int size, @NativeType("GLenum") int type, @NativeType("GLsizei") int stride, @NativeType("void const *") long pointer) {
/*  7952 */     nglVertexPointer(size, type, stride, pointer);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glVertexPointer(@NativeType("GLint") int size, @NativeType("GLenum") int type, @NativeType("GLsizei") int stride, @NativeType("void const *") ShortBuffer pointer) {
/*  7966 */     nglVertexPointer(size, type, stride, MemoryUtil.memAddress(pointer));
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glVertexPointer(@NativeType("GLint") int size, @NativeType("GLenum") int type, @NativeType("GLsizei") int stride, @NativeType("void const *") IntBuffer pointer) {
/*  7980 */     nglVertexPointer(size, type, stride, MemoryUtil.memAddress(pointer));
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glVertexPointer(@NativeType("GLint") int size, @NativeType("GLenum") int type, @NativeType("GLsizei") int stride, @NativeType("void const *") FloatBuffer pointer) {
/*  7994 */     nglVertexPointer(size, type, stride, MemoryUtil.memAddress(pointer));
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glViewport(@NativeType("GLint") int x, @NativeType("GLint") int y, @NativeType("GLsizei") int w, @NativeType("GLsizei") int h) {
/*  8021 */     GL11C.glViewport(x, y, w, h);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   @NativeType("GLboolean")
/*       */   public static boolean glAreTexturesResident(@NativeType("GLuint const *") int[] textures, @NativeType("GLboolean *") ByteBuffer residences) {
/*  8031 */     long __functionAddress = (GL.getICD()).glAreTexturesResident;
/*  8032 */     if (Checks.CHECKS) {
/*  8033 */       Checks.check(__functionAddress);
/*  8034 */       Checks.check(residences, textures.length);
/*       */     } 
/*  8036 */     return JNI.callPPZ(textures.length, textures, MemoryUtil.memAddress(residences), __functionAddress);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glClipPlane(@NativeType("GLenum") int plane, @NativeType("GLdouble const *") double[] equation) {
/*  8045 */     long __functionAddress = (GL.getICD()).glClipPlane;
/*  8046 */     if (Checks.CHECKS) {
/*  8047 */       Checks.check(__functionAddress);
/*  8048 */       Checks.check(equation, 4);
/*       */     } 
/*  8050 */     JNI.callPV(plane, equation, __functionAddress);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glColor3sv(@NativeType("GLshort const *") short[] v) {
/*  8059 */     long __functionAddress = (GL.getICD()).glColor3sv;
/*  8060 */     if (Checks.CHECKS) {
/*  8061 */       Checks.check(__functionAddress);
/*  8062 */       Checks.check(v, 3);
/*       */     } 
/*  8064 */     JNI.callPV(v, __functionAddress);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glColor3iv(@NativeType("GLint const *") int[] v) {
/*  8073 */     long __functionAddress = (GL.getICD()).glColor3iv;
/*  8074 */     if (Checks.CHECKS) {
/*  8075 */       Checks.check(__functionAddress);
/*  8076 */       Checks.check(v, 3);
/*       */     } 
/*  8078 */     JNI.callPV(v, __functionAddress);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glColor3fv(@NativeType("GLfloat const *") float[] v) {
/*  8087 */     long __functionAddress = (GL.getICD()).glColor3fv;
/*  8088 */     if (Checks.CHECKS) {
/*  8089 */       Checks.check(__functionAddress);
/*  8090 */       Checks.check(v, 3);
/*       */     } 
/*  8092 */     JNI.callPV(v, __functionAddress);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glColor3dv(@NativeType("GLdouble const *") double[] v) {
/*  8101 */     long __functionAddress = (GL.getICD()).glColor3dv;
/*  8102 */     if (Checks.CHECKS) {
/*  8103 */       Checks.check(__functionAddress);
/*  8104 */       Checks.check(v, 3);
/*       */     } 
/*  8106 */     JNI.callPV(v, __functionAddress);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glColor3usv(@NativeType("GLushort const *") short[] v) {
/*  8115 */     long __functionAddress = (GL.getICD()).glColor3usv;
/*  8116 */     if (Checks.CHECKS) {
/*  8117 */       Checks.check(__functionAddress);
/*  8118 */       Checks.check(v, 3);
/*       */     } 
/*  8120 */     JNI.callPV(v, __functionAddress);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glColor3uiv(@NativeType("GLuint const *") int[] v) {
/*  8129 */     long __functionAddress = (GL.getICD()).glColor3uiv;
/*  8130 */     if (Checks.CHECKS) {
/*  8131 */       Checks.check(__functionAddress);
/*  8132 */       Checks.check(v, 3);
/*       */     } 
/*  8134 */     JNI.callPV(v, __functionAddress);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glColor4sv(@NativeType("GLshort const *") short[] v) {
/*  8143 */     long __functionAddress = (GL.getICD()).glColor4sv;
/*  8144 */     if (Checks.CHECKS) {
/*  8145 */       Checks.check(__functionAddress);
/*  8146 */       Checks.check(v, 4);
/*       */     } 
/*  8148 */     JNI.callPV(v, __functionAddress);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glColor4iv(@NativeType("GLint const *") int[] v) {
/*  8157 */     long __functionAddress = (GL.getICD()).glColor4iv;
/*  8158 */     if (Checks.CHECKS) {
/*  8159 */       Checks.check(__functionAddress);
/*  8160 */       Checks.check(v, 4);
/*       */     } 
/*  8162 */     JNI.callPV(v, __functionAddress);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glColor4fv(@NativeType("GLfloat const *") float[] v) {
/*  8171 */     long __functionAddress = (GL.getICD()).glColor4fv;
/*  8172 */     if (Checks.CHECKS) {
/*  8173 */       Checks.check(__functionAddress);
/*  8174 */       Checks.check(v, 4);
/*       */     } 
/*  8176 */     JNI.callPV(v, __functionAddress);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glColor4dv(@NativeType("GLdouble const *") double[] v) {
/*  8185 */     long __functionAddress = (GL.getICD()).glColor4dv;
/*  8186 */     if (Checks.CHECKS) {
/*  8187 */       Checks.check(__functionAddress);
/*  8188 */       Checks.check(v, 4);
/*       */     } 
/*  8190 */     JNI.callPV(v, __functionAddress);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glColor4usv(@NativeType("GLushort const *") short[] v) {
/*  8199 */     long __functionAddress = (GL.getICD()).glColor4usv;
/*  8200 */     if (Checks.CHECKS) {
/*  8201 */       Checks.check(__functionAddress);
/*  8202 */       Checks.check(v, 4);
/*       */     } 
/*  8204 */     JNI.callPV(v, __functionAddress);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glColor4uiv(@NativeType("GLuint const *") int[] v) {
/*  8213 */     long __functionAddress = (GL.getICD()).glColor4uiv;
/*  8214 */     if (Checks.CHECKS) {
/*  8215 */       Checks.check(__functionAddress);
/*  8216 */       Checks.check(v, 4);
/*       */     } 
/*  8218 */     JNI.callPV(v, __functionAddress);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glDrawPixels(@NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void const *") short[] pixels) {
/*  8227 */     long __functionAddress = (GL.getICD()).glDrawPixels;
/*  8228 */     if (Checks.CHECKS) {
/*  8229 */       Checks.check(__functionAddress);
/*       */     }
/*  8231 */     JNI.callPV(width, height, format, type, pixels, __functionAddress);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glDrawPixels(@NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void const *") int[] pixels) {
/*  8240 */     long __functionAddress = (GL.getICD()).glDrawPixels;
/*  8241 */     if (Checks.CHECKS) {
/*  8242 */       Checks.check(__functionAddress);
/*       */     }
/*  8244 */     JNI.callPV(width, height, format, type, pixels, __functionAddress);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glDrawPixels(@NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void const *") float[] pixels) {
/*  8253 */     long __functionAddress = (GL.getICD()).glDrawPixels;
/*  8254 */     if (Checks.CHECKS) {
/*  8255 */       Checks.check(__functionAddress);
/*       */     }
/*  8257 */     JNI.callPV(width, height, format, type, pixels, __functionAddress);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glEvalCoord1fv(@NativeType("GLfloat const *") float[] u) {
/*  8266 */     long __functionAddress = (GL.getICD()).glEvalCoord1fv;
/*  8267 */     if (Checks.CHECKS) {
/*  8268 */       Checks.check(__functionAddress);
/*  8269 */       Checks.check(u, 1);
/*       */     } 
/*  8271 */     JNI.callPV(u, __functionAddress);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glEvalCoord1dv(@NativeType("GLdouble const *") double[] u) {
/*  8280 */     long __functionAddress = (GL.getICD()).glEvalCoord1dv;
/*  8281 */     if (Checks.CHECKS) {
/*  8282 */       Checks.check(__functionAddress);
/*  8283 */       Checks.check(u, 1);
/*       */     } 
/*  8285 */     JNI.callPV(u, __functionAddress);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glEvalCoord2fv(@NativeType("GLfloat const *") float[] u) {
/*  8294 */     long __functionAddress = (GL.getICD()).glEvalCoord2fv;
/*  8295 */     if (Checks.CHECKS) {
/*  8296 */       Checks.check(__functionAddress);
/*  8297 */       Checks.check(u, 2);
/*       */     } 
/*  8299 */     JNI.callPV(u, __functionAddress);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glEvalCoord2dv(@NativeType("GLdouble const *") double[] u) {
/*  8308 */     long __functionAddress = (GL.getICD()).glEvalCoord2dv;
/*  8309 */     if (Checks.CHECKS) {
/*  8310 */       Checks.check(__functionAddress);
/*  8311 */       Checks.check(u, 2);
/*       */     } 
/*  8313 */     JNI.callPV(u, __functionAddress);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glFeedbackBuffer(@NativeType("GLenum") int type, @NativeType("GLfloat *") float[] buffer) {
/*  8322 */     long __functionAddress = (GL.getICD()).glFeedbackBuffer;
/*  8323 */     if (Checks.CHECKS) {
/*  8324 */       Checks.check(__functionAddress);
/*       */     }
/*  8326 */     JNI.callPV(buffer.length, type, buffer, __functionAddress);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glFogiv(@NativeType("GLenum") int pname, @NativeType("GLint const *") int[] params) {
/*  8335 */     long __functionAddress = (GL.getICD()).glFogiv;
/*  8336 */     if (Checks.CHECKS) {
/*  8337 */       Checks.check(__functionAddress);
/*  8338 */       Checks.check(params, 1);
/*       */     } 
/*  8340 */     JNI.callPV(pname, params, __functionAddress);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glFogfv(@NativeType("GLenum") int pname, @NativeType("GLfloat const *") float[] params) {
/*  8349 */     long __functionAddress = (GL.getICD()).glFogfv;
/*  8350 */     if (Checks.CHECKS) {
/*  8351 */       Checks.check(__functionAddress);
/*  8352 */       Checks.check(params, 1);
/*       */     } 
/*  8354 */     JNI.callPV(pname, params, __functionAddress);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glGenTextures(@NativeType("GLuint *") int[] textures) {
/*  8363 */     GL11C.glGenTextures(textures);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glDeleteTextures(@NativeType("GLuint const *") int[] textures) {
/*  8372 */     GL11C.glDeleteTextures(textures);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glGetClipPlane(@NativeType("GLenum") int plane, @NativeType("GLdouble *") double[] equation) {
/*  8381 */     long __functionAddress = (GL.getICD()).glGetClipPlane;
/*  8382 */     if (Checks.CHECKS) {
/*  8383 */       Checks.check(__functionAddress);
/*  8384 */       Checks.check(equation, 4);
/*       */     } 
/*  8386 */     JNI.callPV(plane, equation, __functionAddress);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glGetFloatv(@NativeType("GLenum") int pname, @NativeType("GLfloat *") float[] params) {
/*  8395 */     GL11C.glGetFloatv(pname, params);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glGetIntegerv(@NativeType("GLenum") int pname, @NativeType("GLint *") int[] params) {
/*  8404 */     GL11C.glGetIntegerv(pname, params);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glGetDoublev(@NativeType("GLenum") int pname, @NativeType("GLdouble *") double[] params) {
/*  8413 */     GL11C.glGetDoublev(pname, params);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glGetLightiv(@NativeType("GLenum") int light, @NativeType("GLenum") int pname, @NativeType("GLint *") int[] data) {
/*  8422 */     long __functionAddress = (GL.getICD()).glGetLightiv;
/*  8423 */     if (Checks.CHECKS) {
/*  8424 */       Checks.check(__functionAddress);
/*  8425 */       Checks.check(data, 4);
/*       */     } 
/*  8427 */     JNI.callPV(light, pname, data, __functionAddress);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glGetLightfv(@NativeType("GLenum") int light, @NativeType("GLenum") int pname, @NativeType("GLfloat *") float[] data) {
/*  8436 */     long __functionAddress = (GL.getICD()).glGetLightfv;
/*  8437 */     if (Checks.CHECKS) {
/*  8438 */       Checks.check(__functionAddress);
/*  8439 */       Checks.check(data, 4);
/*       */     } 
/*  8441 */     JNI.callPV(light, pname, data, __functionAddress);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glGetMapiv(@NativeType("GLenum") int target, @NativeType("GLenum") int query, @NativeType("GLint *") int[] data) {
/*  8450 */     long __functionAddress = (GL.getICD()).glGetMapiv;
/*  8451 */     if (Checks.CHECKS) {
/*  8452 */       Checks.check(__functionAddress);
/*  8453 */       Checks.check(data, 4);
/*       */     } 
/*  8455 */     JNI.callPV(target, query, data, __functionAddress);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glGetMapfv(@NativeType("GLenum") int target, @NativeType("GLenum") int query, @NativeType("GLfloat *") float[] data) {
/*  8464 */     long __functionAddress = (GL.getICD()).glGetMapfv;
/*  8465 */     if (Checks.CHECKS) {
/*  8466 */       Checks.check(__functionAddress);
/*  8467 */       Checks.check(data, 4);
/*       */     } 
/*  8469 */     JNI.callPV(target, query, data, __functionAddress);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glGetMapdv(@NativeType("GLenum") int target, @NativeType("GLenum") int query, @NativeType("GLdouble *") double[] data) {
/*  8478 */     long __functionAddress = (GL.getICD()).glGetMapdv;
/*  8479 */     if (Checks.CHECKS) {
/*  8480 */       Checks.check(__functionAddress);
/*  8481 */       Checks.check(data, 4);
/*       */     } 
/*  8483 */     JNI.callPV(target, query, data, __functionAddress);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glGetMaterialiv(@NativeType("GLenum") int face, @NativeType("GLenum") int pname, @NativeType("GLint *") int[] data) {
/*  8492 */     long __functionAddress = (GL.getICD()).glGetMaterialiv;
/*  8493 */     if (Checks.CHECKS) {
/*  8494 */       Checks.check(__functionAddress);
/*  8495 */       Checks.check(data, 1);
/*       */     } 
/*  8497 */     JNI.callPV(face, pname, data, __functionAddress);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glGetMaterialfv(@NativeType("GLenum") int face, @NativeType("GLenum") int pname, @NativeType("GLfloat *") float[] data) {
/*  8506 */     long __functionAddress = (GL.getICD()).glGetMaterialfv;
/*  8507 */     if (Checks.CHECKS) {
/*  8508 */       Checks.check(__functionAddress);
/*  8509 */       Checks.check(data, 1);
/*       */     } 
/*  8511 */     JNI.callPV(face, pname, data, __functionAddress);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glGetPixelMapfv(@NativeType("GLenum") int map, @NativeType("GLfloat *") float[] data) {
/*  8520 */     long __functionAddress = (GL.getICD()).glGetPixelMapfv;
/*  8521 */     if (Checks.CHECKS) {
/*  8522 */       Checks.check(__functionAddress);
/*  8523 */       Checks.check(data, 32);
/*       */     } 
/*  8525 */     JNI.callPV(map, data, __functionAddress);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glGetPixelMapusv(@NativeType("GLenum") int map, @NativeType("GLushort *") short[] data) {
/*  8534 */     long __functionAddress = (GL.getICD()).glGetPixelMapusv;
/*  8535 */     if (Checks.CHECKS) {
/*  8536 */       Checks.check(__functionAddress);
/*  8537 */       Checks.check(data, 32);
/*       */     } 
/*  8539 */     JNI.callPV(map, data, __functionAddress);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glGetPixelMapuiv(@NativeType("GLenum") int map, @NativeType("GLuint *") int[] data) {
/*  8548 */     long __functionAddress = (GL.getICD()).glGetPixelMapuiv;
/*  8549 */     if (Checks.CHECKS) {
/*  8550 */       Checks.check(__functionAddress);
/*  8551 */       Checks.check(data, 32);
/*       */     } 
/*  8553 */     JNI.callPV(map, data, __functionAddress);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glGetTexEnviv(@NativeType("GLenum") int env, @NativeType("GLenum") int pname, @NativeType("GLint *") int[] data) {
/*  8562 */     long __functionAddress = (GL.getICD()).glGetTexEnviv;
/*  8563 */     if (Checks.CHECKS) {
/*  8564 */       Checks.check(__functionAddress);
/*  8565 */       Checks.check(data, 1);
/*       */     } 
/*  8567 */     JNI.callPV(env, pname, data, __functionAddress);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glGetTexEnvfv(@NativeType("GLenum") int env, @NativeType("GLenum") int pname, @NativeType("GLfloat *") float[] data) {
/*  8576 */     long __functionAddress = (GL.getICD()).glGetTexEnvfv;
/*  8577 */     if (Checks.CHECKS) {
/*  8578 */       Checks.check(__functionAddress);
/*  8579 */       Checks.check(data, 1);
/*       */     } 
/*  8581 */     JNI.callPV(env, pname, data, __functionAddress);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glGetTexGeniv(@NativeType("GLenum") int coord, @NativeType("GLenum") int pname, @NativeType("GLint *") int[] data) {
/*  8590 */     long __functionAddress = (GL.getICD()).glGetTexGeniv;
/*  8591 */     if (Checks.CHECKS) {
/*  8592 */       Checks.check(__functionAddress);
/*  8593 */       Checks.check(data, 1);
/*       */     } 
/*  8595 */     JNI.callPV(coord, pname, data, __functionAddress);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glGetTexGenfv(@NativeType("GLenum") int coord, @NativeType("GLenum") int pname, @NativeType("GLfloat *") float[] data) {
/*  8604 */     long __functionAddress = (GL.getICD()).glGetTexGenfv;
/*  8605 */     if (Checks.CHECKS) {
/*  8606 */       Checks.check(__functionAddress);
/*  8607 */       Checks.check(data, 4);
/*       */     } 
/*  8609 */     JNI.callPV(coord, pname, data, __functionAddress);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glGetTexGendv(@NativeType("GLenum") int coord, @NativeType("GLenum") int pname, @NativeType("GLdouble *") double[] data) {
/*  8618 */     long __functionAddress = (GL.getICD()).glGetTexGendv;
/*  8619 */     if (Checks.CHECKS) {
/*  8620 */       Checks.check(__functionAddress);
/*  8621 */       Checks.check(data, 4);
/*       */     } 
/*  8623 */     JNI.callPV(coord, pname, data, __functionAddress);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glGetTexImage(@NativeType("GLenum") int tex, @NativeType("GLint") int level, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void *") short[] pixels) {
/*  8632 */     GL11C.glGetTexImage(tex, level, format, type, pixels);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glGetTexImage(@NativeType("GLenum") int tex, @NativeType("GLint") int level, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void *") int[] pixels) {
/*  8641 */     GL11C.glGetTexImage(tex, level, format, type, pixels);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glGetTexImage(@NativeType("GLenum") int tex, @NativeType("GLint") int level, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void *") float[] pixels) {
/*  8650 */     GL11C.glGetTexImage(tex, level, format, type, pixels);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glGetTexImage(@NativeType("GLenum") int tex, @NativeType("GLint") int level, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void *") double[] pixels) {
/*  8659 */     GL11C.glGetTexImage(tex, level, format, type, pixels);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glGetTexLevelParameteriv(@NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLenum") int pname, @NativeType("GLint *") int[] params) {
/*  8668 */     GL11C.glGetTexLevelParameteriv(target, level, pname, params);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glGetTexLevelParameterfv(@NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLenum") int pname, @NativeType("GLfloat *") float[] params) {
/*  8677 */     GL11C.glGetTexLevelParameterfv(target, level, pname, params);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glGetTexParameteriv(@NativeType("GLenum") int target, @NativeType("GLenum") int pname, @NativeType("GLint *") int[] params) {
/*  8686 */     GL11C.glGetTexParameteriv(target, pname, params);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glGetTexParameterfv(@NativeType("GLenum") int target, @NativeType("GLenum") int pname, @NativeType("GLfloat *") float[] params) {
/*  8695 */     GL11C.glGetTexParameterfv(target, pname, params);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glIndexiv(@NativeType("GLint const *") int[] index) {
/*  8704 */     long __functionAddress = (GL.getICD()).glIndexiv;
/*  8705 */     if (Checks.CHECKS) {
/*  8706 */       Checks.check(__functionAddress);
/*  8707 */       Checks.check(index, 1);
/*       */     } 
/*  8709 */     JNI.callPV(index, __functionAddress);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glIndexsv(@NativeType("GLshort const *") short[] index) {
/*  8718 */     long __functionAddress = (GL.getICD()).glIndexsv;
/*  8719 */     if (Checks.CHECKS) {
/*  8720 */       Checks.check(__functionAddress);
/*  8721 */       Checks.check(index, 1);
/*       */     } 
/*  8723 */     JNI.callPV(index, __functionAddress);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glIndexfv(@NativeType("GLfloat const *") float[] index) {
/*  8732 */     long __functionAddress = (GL.getICD()).glIndexfv;
/*  8733 */     if (Checks.CHECKS) {
/*  8734 */       Checks.check(__functionAddress);
/*  8735 */       Checks.check(index, 1);
/*       */     } 
/*  8737 */     JNI.callPV(index, __functionAddress);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glIndexdv(@NativeType("GLdouble const *") double[] index) {
/*  8746 */     long __functionAddress = (GL.getICD()).glIndexdv;
/*  8747 */     if (Checks.CHECKS) {
/*  8748 */       Checks.check(__functionAddress);
/*  8749 */       Checks.check(index, 1);
/*       */     } 
/*  8751 */     JNI.callPV(index, __functionAddress);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glInterleavedArrays(@NativeType("GLenum") int format, @NativeType("GLsizei") int stride, @NativeType("void const *") short[] pointer) {
/*  8760 */     long __functionAddress = (GL.getICD()).glInterleavedArrays;
/*  8761 */     if (Checks.CHECKS) {
/*  8762 */       Checks.check(__functionAddress);
/*       */     }
/*  8764 */     JNI.callPV(format, stride, pointer, __functionAddress);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glInterleavedArrays(@NativeType("GLenum") int format, @NativeType("GLsizei") int stride, @NativeType("void const *") int[] pointer) {
/*  8773 */     long __functionAddress = (GL.getICD()).glInterleavedArrays;
/*  8774 */     if (Checks.CHECKS) {
/*  8775 */       Checks.check(__functionAddress);
/*       */     }
/*  8777 */     JNI.callPV(format, stride, pointer, __functionAddress);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glInterleavedArrays(@NativeType("GLenum") int format, @NativeType("GLsizei") int stride, @NativeType("void const *") float[] pointer) {
/*  8786 */     long __functionAddress = (GL.getICD()).glInterleavedArrays;
/*  8787 */     if (Checks.CHECKS) {
/*  8788 */       Checks.check(__functionAddress);
/*       */     }
/*  8790 */     JNI.callPV(format, stride, pointer, __functionAddress);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glInterleavedArrays(@NativeType("GLenum") int format, @NativeType("GLsizei") int stride, @NativeType("void const *") double[] pointer) {
/*  8799 */     long __functionAddress = (GL.getICD()).glInterleavedArrays;
/*  8800 */     if (Checks.CHECKS) {
/*  8801 */       Checks.check(__functionAddress);
/*       */     }
/*  8803 */     JNI.callPV(format, stride, pointer, __functionAddress);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glLightModeliv(@NativeType("GLenum") int pname, @NativeType("GLint const *") int[] params) {
/*  8812 */     long __functionAddress = (GL.getICD()).glLightModeliv;
/*  8813 */     if (Checks.CHECKS) {
/*  8814 */       Checks.check(__functionAddress);
/*  8815 */       Checks.check(params, 4);
/*       */     } 
/*  8817 */     JNI.callPV(pname, params, __functionAddress);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glLightModelfv(@NativeType("GLenum") int pname, @NativeType("GLfloat const *") float[] params) {
/*  8826 */     long __functionAddress = (GL.getICD()).glLightModelfv;
/*  8827 */     if (Checks.CHECKS) {
/*  8828 */       Checks.check(__functionAddress);
/*  8829 */       Checks.check(params, 4);
/*       */     } 
/*  8831 */     JNI.callPV(pname, params, __functionAddress);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glLightiv(@NativeType("GLenum") int light, @NativeType("GLenum") int pname, @NativeType("GLint const *") int[] params) {
/*  8840 */     long __functionAddress = (GL.getICD()).glLightiv;
/*  8841 */     if (Checks.CHECKS) {
/*  8842 */       Checks.check(__functionAddress);
/*  8843 */       Checks.check(params, 4);
/*       */     } 
/*  8845 */     JNI.callPV(light, pname, params, __functionAddress);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glLightfv(@NativeType("GLenum") int light, @NativeType("GLenum") int pname, @NativeType("GLfloat const *") float[] params) {
/*  8854 */     long __functionAddress = (GL.getICD()).glLightfv;
/*  8855 */     if (Checks.CHECKS) {
/*  8856 */       Checks.check(__functionAddress);
/*  8857 */       Checks.check(params, 4);
/*       */     } 
/*  8859 */     JNI.callPV(light, pname, params, __functionAddress);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glLoadMatrixf(@NativeType("GLfloat const *") float[] m) {
/*  8868 */     long __functionAddress = (GL.getICD()).glLoadMatrixf;
/*  8869 */     if (Checks.CHECKS) {
/*  8870 */       Checks.check(__functionAddress);
/*  8871 */       Checks.check(m, 16);
/*       */     } 
/*  8873 */     JNI.callPV(m, __functionAddress);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glLoadMatrixd(@NativeType("GLdouble const *") double[] m) {
/*  8882 */     long __functionAddress = (GL.getICD()).glLoadMatrixd;
/*  8883 */     if (Checks.CHECKS) {
/*  8884 */       Checks.check(__functionAddress);
/*  8885 */       Checks.check(m, 16);
/*       */     } 
/*  8887 */     JNI.callPV(m, __functionAddress);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glMap1f(@NativeType("GLenum") int target, @NativeType("GLfloat") float u1, @NativeType("GLfloat") float u2, @NativeType("GLint") int stride, @NativeType("GLint") int order, @NativeType("GLfloat const *") float[] points) {
/*  8896 */     long __functionAddress = (GL.getICD()).glMap1f;
/*  8897 */     if (Checks.CHECKS) {
/*  8898 */       Checks.check(__functionAddress);
/*  8899 */       Checks.check(points, order * stride);
/*       */     } 
/*  8901 */     JNI.callPV(target, u1, u2, stride, order, points, __functionAddress);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glMap1d(@NativeType("GLenum") int target, @NativeType("GLdouble") double u1, @NativeType("GLdouble") double u2, @NativeType("GLint") int stride, @NativeType("GLint") int order, @NativeType("GLdouble const *") double[] points) {
/*  8910 */     long __functionAddress = (GL.getICD()).glMap1d;
/*  8911 */     if (Checks.CHECKS) {
/*  8912 */       Checks.check(__functionAddress);
/*  8913 */       Checks.check(points, stride * order);
/*       */     } 
/*  8915 */     JNI.callPV(target, u1, u2, stride, order, points, __functionAddress);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glMap2f(@NativeType("GLenum") int target, @NativeType("GLfloat") float u1, @NativeType("GLfloat") float u2, @NativeType("GLint") int ustride, @NativeType("GLint") int uorder, @NativeType("GLfloat") float v1, @NativeType("GLfloat") float v2, @NativeType("GLint") int vstride, @NativeType("GLint") int vorder, @NativeType("GLfloat const *") float[] points) {
/*  8924 */     long __functionAddress = (GL.getICD()).glMap2f;
/*  8925 */     if (Checks.CHECKS) {
/*  8926 */       Checks.check(__functionAddress);
/*  8927 */       Checks.check(points, ustride * uorder * vstride * vorder);
/*       */     } 
/*  8929 */     JNI.callPV(target, u1, u2, ustride, uorder, v1, v2, vstride, vorder, points, __functionAddress);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glMap2d(@NativeType("GLenum") int target, @NativeType("GLdouble") double u1, @NativeType("GLdouble") double u2, @NativeType("GLint") int ustride, @NativeType("GLint") int uorder, @NativeType("GLdouble") double v1, @NativeType("GLdouble") double v2, @NativeType("GLint") int vstride, @NativeType("GLint") int vorder, @NativeType("GLdouble const *") double[] points) {
/*  8938 */     long __functionAddress = (GL.getICD()).glMap2d;
/*  8939 */     if (Checks.CHECKS) {
/*  8940 */       Checks.check(__functionAddress);
/*  8941 */       Checks.check(points, ustride * uorder * vstride * vorder);
/*       */     } 
/*  8943 */     JNI.callPV(target, u1, u2, ustride, uorder, v1, v2, vstride, vorder, points, __functionAddress);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glMaterialiv(@NativeType("GLenum") int face, @NativeType("GLenum") int pname, @NativeType("GLint const *") int[] params) {
/*  8952 */     long __functionAddress = (GL.getICD()).glMaterialiv;
/*  8953 */     if (Checks.CHECKS) {
/*  8954 */       Checks.check(__functionAddress);
/*  8955 */       Checks.check(params, 4);
/*       */     } 
/*  8957 */     JNI.callPV(face, pname, params, __functionAddress);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glMaterialfv(@NativeType("GLenum") int face, @NativeType("GLenum") int pname, @NativeType("GLfloat const *") float[] params) {
/*  8966 */     long __functionAddress = (GL.getICD()).glMaterialfv;
/*  8967 */     if (Checks.CHECKS) {
/*  8968 */       Checks.check(__functionAddress);
/*  8969 */       Checks.check(params, 4);
/*       */     } 
/*  8971 */     JNI.callPV(face, pname, params, __functionAddress);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glMultMatrixf(@NativeType("GLfloat const *") float[] m) {
/*  8980 */     long __functionAddress = (GL.getICD()).glMultMatrixf;
/*  8981 */     if (Checks.CHECKS) {
/*  8982 */       Checks.check(__functionAddress);
/*  8983 */       Checks.check(m, 16);
/*       */     } 
/*  8985 */     JNI.callPV(m, __functionAddress);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glMultMatrixd(@NativeType("GLdouble const *") double[] m) {
/*  8994 */     long __functionAddress = (GL.getICD()).glMultMatrixd;
/*  8995 */     if (Checks.CHECKS) {
/*  8996 */       Checks.check(__functionAddress);
/*  8997 */       Checks.check(m, 16);
/*       */     } 
/*  8999 */     JNI.callPV(m, __functionAddress);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glNormal3fv(@NativeType("GLfloat const *") float[] v) {
/*  9008 */     long __functionAddress = (GL.getICD()).glNormal3fv;
/*  9009 */     if (Checks.CHECKS) {
/*  9010 */       Checks.check(__functionAddress);
/*  9011 */       Checks.check(v, 3);
/*       */     } 
/*  9013 */     JNI.callPV(v, __functionAddress);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glNormal3sv(@NativeType("GLshort const *") short[] v) {
/*  9022 */     long __functionAddress = (GL.getICD()).glNormal3sv;
/*  9023 */     if (Checks.CHECKS) {
/*  9024 */       Checks.check(__functionAddress);
/*  9025 */       Checks.check(v, 3);
/*       */     } 
/*  9027 */     JNI.callPV(v, __functionAddress);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glNormal3iv(@NativeType("GLint const *") int[] v) {
/*  9036 */     long __functionAddress = (GL.getICD()).glNormal3iv;
/*  9037 */     if (Checks.CHECKS) {
/*  9038 */       Checks.check(__functionAddress);
/*  9039 */       Checks.check(v, 3);
/*       */     } 
/*  9041 */     JNI.callPV(v, __functionAddress);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glNormal3dv(@NativeType("GLdouble const *") double[] v) {
/*  9050 */     long __functionAddress = (GL.getICD()).glNormal3dv;
/*  9051 */     if (Checks.CHECKS) {
/*  9052 */       Checks.check(__functionAddress);
/*  9053 */       Checks.check(v, 3);
/*       */     } 
/*  9055 */     JNI.callPV(v, __functionAddress);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glPixelMapfv(@NativeType("GLenum") int map, @NativeType("GLfloat const *") float[] values) {
/*  9064 */     long __functionAddress = (GL.getICD()).glPixelMapfv;
/*  9065 */     if (Checks.CHECKS) {
/*  9066 */       Checks.check(__functionAddress);
/*       */     }
/*  9068 */     JNI.callPV(map, values.length, values, __functionAddress);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glPixelMapusv(@NativeType("GLenum") int map, @NativeType("GLushort const *") short[] values) {
/*  9077 */     long __functionAddress = (GL.getICD()).glPixelMapusv;
/*  9078 */     if (Checks.CHECKS) {
/*  9079 */       Checks.check(__functionAddress);
/*       */     }
/*  9081 */     JNI.callPV(map, values.length, values, __functionAddress);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glPixelMapuiv(@NativeType("GLenum") int map, @NativeType("GLuint const *") int[] values) {
/*  9090 */     long __functionAddress = (GL.getICD()).glPixelMapuiv;
/*  9091 */     if (Checks.CHECKS) {
/*  9092 */       Checks.check(__functionAddress);
/*       */     }
/*  9094 */     JNI.callPV(map, values.length, values, __functionAddress);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glPrioritizeTextures(@NativeType("GLuint const *") int[] textures, @NativeType("GLfloat const *") float[] priorities) {
/*  9103 */     long __functionAddress = (GL.getICD()).glPrioritizeTextures;
/*  9104 */     if (Checks.CHECKS) {
/*  9105 */       Checks.check(__functionAddress);
/*  9106 */       Checks.check(priorities, textures.length);
/*       */     } 
/*  9108 */     JNI.callPPV(textures.length, textures, priorities, __functionAddress);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glRasterPos2iv(@NativeType("GLint const *") int[] coords) {
/*  9117 */     long __functionAddress = (GL.getICD()).glRasterPos2iv;
/*  9118 */     if (Checks.CHECKS) {
/*  9119 */       Checks.check(__functionAddress);
/*  9120 */       Checks.check(coords, 2);
/*       */     } 
/*  9122 */     JNI.callPV(coords, __functionAddress);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glRasterPos2sv(@NativeType("GLshort const *") short[] coords) {
/*  9131 */     long __functionAddress = (GL.getICD()).glRasterPos2sv;
/*  9132 */     if (Checks.CHECKS) {
/*  9133 */       Checks.check(__functionAddress);
/*  9134 */       Checks.check(coords, 2);
/*       */     } 
/*  9136 */     JNI.callPV(coords, __functionAddress);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glRasterPos2fv(@NativeType("GLfloat const *") float[] coords) {
/*  9145 */     long __functionAddress = (GL.getICD()).glRasterPos2fv;
/*  9146 */     if (Checks.CHECKS) {
/*  9147 */       Checks.check(__functionAddress);
/*  9148 */       Checks.check(coords, 2);
/*       */     } 
/*  9150 */     JNI.callPV(coords, __functionAddress);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glRasterPos2dv(@NativeType("GLdouble const *") double[] coords) {
/*  9159 */     long __functionAddress = (GL.getICD()).glRasterPos2dv;
/*  9160 */     if (Checks.CHECKS) {
/*  9161 */       Checks.check(__functionAddress);
/*  9162 */       Checks.check(coords, 2);
/*       */     } 
/*  9164 */     JNI.callPV(coords, __functionAddress);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glRasterPos3iv(@NativeType("GLint const *") int[] coords) {
/*  9173 */     long __functionAddress = (GL.getICD()).glRasterPos3iv;
/*  9174 */     if (Checks.CHECKS) {
/*  9175 */       Checks.check(__functionAddress);
/*  9176 */       Checks.check(coords, 3);
/*       */     } 
/*  9178 */     JNI.callPV(coords, __functionAddress);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glRasterPos3sv(@NativeType("GLshort const *") short[] coords) {
/*  9187 */     long __functionAddress = (GL.getICD()).glRasterPos3sv;
/*  9188 */     if (Checks.CHECKS) {
/*  9189 */       Checks.check(__functionAddress);
/*  9190 */       Checks.check(coords, 3);
/*       */     } 
/*  9192 */     JNI.callPV(coords, __functionAddress);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glRasterPos3fv(@NativeType("GLfloat const *") float[] coords) {
/*  9201 */     long __functionAddress = (GL.getICD()).glRasterPos3fv;
/*  9202 */     if (Checks.CHECKS) {
/*  9203 */       Checks.check(__functionAddress);
/*  9204 */       Checks.check(coords, 3);
/*       */     } 
/*  9206 */     JNI.callPV(coords, __functionAddress);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glRasterPos3dv(@NativeType("GLdouble const *") double[] coords) {
/*  9215 */     long __functionAddress = (GL.getICD()).glRasterPos3dv;
/*  9216 */     if (Checks.CHECKS) {
/*  9217 */       Checks.check(__functionAddress);
/*  9218 */       Checks.check(coords, 3);
/*       */     } 
/*  9220 */     JNI.callPV(coords, __functionAddress);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glRasterPos4iv(@NativeType("GLint const *") int[] coords) {
/*  9229 */     long __functionAddress = (GL.getICD()).glRasterPos4iv;
/*  9230 */     if (Checks.CHECKS) {
/*  9231 */       Checks.check(__functionAddress);
/*  9232 */       Checks.check(coords, 4);
/*       */     } 
/*  9234 */     JNI.callPV(coords, __functionAddress);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glRasterPos4sv(@NativeType("GLshort const *") short[] coords) {
/*  9243 */     long __functionAddress = (GL.getICD()).glRasterPos4sv;
/*  9244 */     if (Checks.CHECKS) {
/*  9245 */       Checks.check(__functionAddress);
/*  9246 */       Checks.check(coords, 4);
/*       */     } 
/*  9248 */     JNI.callPV(coords, __functionAddress);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glRasterPos4fv(@NativeType("GLfloat const *") float[] coords) {
/*  9257 */     long __functionAddress = (GL.getICD()).glRasterPos4fv;
/*  9258 */     if (Checks.CHECKS) {
/*  9259 */       Checks.check(__functionAddress);
/*  9260 */       Checks.check(coords, 4);
/*       */     } 
/*  9262 */     JNI.callPV(coords, __functionAddress);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glRasterPos4dv(@NativeType("GLdouble const *") double[] coords) {
/*  9271 */     long __functionAddress = (GL.getICD()).glRasterPos4dv;
/*  9272 */     if (Checks.CHECKS) {
/*  9273 */       Checks.check(__functionAddress);
/*  9274 */       Checks.check(coords, 4);
/*       */     } 
/*  9276 */     JNI.callPV(coords, __functionAddress);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glReadPixels(@NativeType("GLint") int x, @NativeType("GLint") int y, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void *") short[] pixels) {
/*  9285 */     GL11C.glReadPixels(x, y, width, height, format, type, pixels);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glReadPixels(@NativeType("GLint") int x, @NativeType("GLint") int y, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void *") int[] pixels) {
/*  9294 */     GL11C.glReadPixels(x, y, width, height, format, type, pixels);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glReadPixels(@NativeType("GLint") int x, @NativeType("GLint") int y, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void *") float[] pixels) {
/*  9303 */     GL11C.glReadPixels(x, y, width, height, format, type, pixels);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glRectiv(@NativeType("GLint const *") int[] v1, @NativeType("GLint const *") int[] v2) {
/*  9312 */     long __functionAddress = (GL.getICD()).glRectiv;
/*  9313 */     if (Checks.CHECKS) {
/*  9314 */       Checks.check(__functionAddress);
/*  9315 */       Checks.check(v1, 2);
/*  9316 */       Checks.check(v2, 2);
/*       */     } 
/*  9318 */     JNI.callPPV(v1, v2, __functionAddress);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glRectsv(@NativeType("GLshort const *") short[] v1, @NativeType("GLshort const *") short[] v2) {
/*  9327 */     long __functionAddress = (GL.getICD()).glRectsv;
/*  9328 */     if (Checks.CHECKS) {
/*  9329 */       Checks.check(__functionAddress);
/*  9330 */       Checks.check(v1, 2);
/*  9331 */       Checks.check(v2, 2);
/*       */     } 
/*  9333 */     JNI.callPPV(v1, v2, __functionAddress);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glRectfv(@NativeType("GLfloat const *") float[] v1, @NativeType("GLfloat const *") float[] v2) {
/*  9342 */     long __functionAddress = (GL.getICD()).glRectfv;
/*  9343 */     if (Checks.CHECKS) {
/*  9344 */       Checks.check(__functionAddress);
/*  9345 */       Checks.check(v1, 2);
/*  9346 */       Checks.check(v2, 2);
/*       */     } 
/*  9348 */     JNI.callPPV(v1, v2, __functionAddress);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glRectdv(@NativeType("GLdouble const *") double[] v1, @NativeType("GLdouble const *") double[] v2) {
/*  9357 */     long __functionAddress = (GL.getICD()).glRectdv;
/*  9358 */     if (Checks.CHECKS) {
/*  9359 */       Checks.check(__functionAddress);
/*  9360 */       Checks.check(v1, 2);
/*  9361 */       Checks.check(v2, 2);
/*       */     } 
/*  9363 */     JNI.callPPV(v1, v2, __functionAddress);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glSelectBuffer(@NativeType("GLuint *") int[] buffer) {
/*  9372 */     long __functionAddress = (GL.getICD()).glSelectBuffer;
/*  9373 */     if (Checks.CHECKS) {
/*  9374 */       Checks.check(__functionAddress);
/*       */     }
/*  9376 */     JNI.callPV(buffer.length, buffer, __functionAddress);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glTexCoord1fv(@NativeType("GLfloat const *") float[] v) {
/*  9385 */     long __functionAddress = (GL.getICD()).glTexCoord1fv;
/*  9386 */     if (Checks.CHECKS) {
/*  9387 */       Checks.check(__functionAddress);
/*  9388 */       Checks.check(v, 1);
/*       */     } 
/*  9390 */     JNI.callPV(v, __functionAddress);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glTexCoord1sv(@NativeType("GLshort const *") short[] v) {
/*  9399 */     long __functionAddress = (GL.getICD()).glTexCoord1sv;
/*  9400 */     if (Checks.CHECKS) {
/*  9401 */       Checks.check(__functionAddress);
/*  9402 */       Checks.check(v, 1);
/*       */     } 
/*  9404 */     JNI.callPV(v, __functionAddress);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glTexCoord1iv(@NativeType("GLint const *") int[] v) {
/*  9413 */     long __functionAddress = (GL.getICD()).glTexCoord1iv;
/*  9414 */     if (Checks.CHECKS) {
/*  9415 */       Checks.check(__functionAddress);
/*  9416 */       Checks.check(v, 1);
/*       */     } 
/*  9418 */     JNI.callPV(v, __functionAddress);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glTexCoord1dv(@NativeType("GLdouble const *") double[] v) {
/*  9427 */     long __functionAddress = (GL.getICD()).glTexCoord1dv;
/*  9428 */     if (Checks.CHECKS) {
/*  9429 */       Checks.check(__functionAddress);
/*  9430 */       Checks.check(v, 1);
/*       */     } 
/*  9432 */     JNI.callPV(v, __functionAddress);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glTexCoord2fv(@NativeType("GLfloat const *") float[] v) {
/*  9441 */     long __functionAddress = (GL.getICD()).glTexCoord2fv;
/*  9442 */     if (Checks.CHECKS) {
/*  9443 */       Checks.check(__functionAddress);
/*  9444 */       Checks.check(v, 2);
/*       */     } 
/*  9446 */     JNI.callPV(v, __functionAddress);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glTexCoord2sv(@NativeType("GLshort const *") short[] v) {
/*  9455 */     long __functionAddress = (GL.getICD()).glTexCoord2sv;
/*  9456 */     if (Checks.CHECKS) {
/*  9457 */       Checks.check(__functionAddress);
/*  9458 */       Checks.check(v, 2);
/*       */     } 
/*  9460 */     JNI.callPV(v, __functionAddress);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glTexCoord2iv(@NativeType("GLint const *") int[] v) {
/*  9469 */     long __functionAddress = (GL.getICD()).glTexCoord2iv;
/*  9470 */     if (Checks.CHECKS) {
/*  9471 */       Checks.check(__functionAddress);
/*  9472 */       Checks.check(v, 2);
/*       */     } 
/*  9474 */     JNI.callPV(v, __functionAddress);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glTexCoord2dv(@NativeType("GLdouble const *") double[] v) {
/*  9483 */     long __functionAddress = (GL.getICD()).glTexCoord2dv;
/*  9484 */     if (Checks.CHECKS) {
/*  9485 */       Checks.check(__functionAddress);
/*  9486 */       Checks.check(v, 2);
/*       */     } 
/*  9488 */     JNI.callPV(v, __functionAddress);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glTexCoord3fv(@NativeType("GLfloat const *") float[] v) {
/*  9497 */     long __functionAddress = (GL.getICD()).glTexCoord3fv;
/*  9498 */     if (Checks.CHECKS) {
/*  9499 */       Checks.check(__functionAddress);
/*  9500 */       Checks.check(v, 3);
/*       */     } 
/*  9502 */     JNI.callPV(v, __functionAddress);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glTexCoord3sv(@NativeType("GLshort const *") short[] v) {
/*  9511 */     long __functionAddress = (GL.getICD()).glTexCoord3sv;
/*  9512 */     if (Checks.CHECKS) {
/*  9513 */       Checks.check(__functionAddress);
/*  9514 */       Checks.check(v, 3);
/*       */     } 
/*  9516 */     JNI.callPV(v, __functionAddress);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glTexCoord3iv(@NativeType("GLint const *") int[] v) {
/*  9525 */     long __functionAddress = (GL.getICD()).glTexCoord3iv;
/*  9526 */     if (Checks.CHECKS) {
/*  9527 */       Checks.check(__functionAddress);
/*  9528 */       Checks.check(v, 3);
/*       */     } 
/*  9530 */     JNI.callPV(v, __functionAddress);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glTexCoord3dv(@NativeType("GLdouble const *") double[] v) {
/*  9539 */     long __functionAddress = (GL.getICD()).glTexCoord3dv;
/*  9540 */     if (Checks.CHECKS) {
/*  9541 */       Checks.check(__functionAddress);
/*  9542 */       Checks.check(v, 3);
/*       */     } 
/*  9544 */     JNI.callPV(v, __functionAddress);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glTexCoord4fv(@NativeType("GLfloat const *") float[] v) {
/*  9553 */     long __functionAddress = (GL.getICD()).glTexCoord4fv;
/*  9554 */     if (Checks.CHECKS) {
/*  9555 */       Checks.check(__functionAddress);
/*  9556 */       Checks.check(v, 4);
/*       */     } 
/*  9558 */     JNI.callPV(v, __functionAddress);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glTexCoord4sv(@NativeType("GLshort const *") short[] v) {
/*  9567 */     long __functionAddress = (GL.getICD()).glTexCoord4sv;
/*  9568 */     if (Checks.CHECKS) {
/*  9569 */       Checks.check(__functionAddress);
/*  9570 */       Checks.check(v, 4);
/*       */     } 
/*  9572 */     JNI.callPV(v, __functionAddress);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glTexCoord4iv(@NativeType("GLint const *") int[] v) {
/*  9581 */     long __functionAddress = (GL.getICD()).glTexCoord4iv;
/*  9582 */     if (Checks.CHECKS) {
/*  9583 */       Checks.check(__functionAddress);
/*  9584 */       Checks.check(v, 4);
/*       */     } 
/*  9586 */     JNI.callPV(v, __functionAddress);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glTexCoord4dv(@NativeType("GLdouble const *") double[] v) {
/*  9595 */     long __functionAddress = (GL.getICD()).glTexCoord4dv;
/*  9596 */     if (Checks.CHECKS) {
/*  9597 */       Checks.check(__functionAddress);
/*  9598 */       Checks.check(v, 4);
/*       */     } 
/*  9600 */     JNI.callPV(v, __functionAddress);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glTexEnviv(@NativeType("GLenum") int target, @NativeType("GLenum") int pname, @NativeType("GLint const *") int[] params) {
/*  9609 */     long __functionAddress = (GL.getICD()).glTexEnviv;
/*  9610 */     if (Checks.CHECKS) {
/*  9611 */       Checks.check(__functionAddress);
/*  9612 */       Checks.check(params, 4);
/*       */     } 
/*  9614 */     JNI.callPV(target, pname, params, __functionAddress);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glTexEnvfv(@NativeType("GLenum") int target, @NativeType("GLenum") int pname, @NativeType("GLfloat const *") float[] params) {
/*  9623 */     long __functionAddress = (GL.getICD()).glTexEnvfv;
/*  9624 */     if (Checks.CHECKS) {
/*  9625 */       Checks.check(__functionAddress);
/*  9626 */       Checks.check(params, 4);
/*       */     } 
/*  9628 */     JNI.callPV(target, pname, params, __functionAddress);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glTexGeniv(@NativeType("GLenum") int coord, @NativeType("GLenum") int pname, @NativeType("GLint const *") int[] params) {
/*  9637 */     long __functionAddress = (GL.getICD()).glTexGeniv;
/*  9638 */     if (Checks.CHECKS) {
/*  9639 */       Checks.check(__functionAddress);
/*  9640 */       Checks.check(params, 4);
/*       */     } 
/*  9642 */     JNI.callPV(coord, pname, params, __functionAddress);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glTexGenfv(@NativeType("GLenum") int coord, @NativeType("GLenum") int pname, @NativeType("GLfloat const *") float[] params) {
/*  9651 */     long __functionAddress = (GL.getICD()).glTexGenfv;
/*  9652 */     if (Checks.CHECKS) {
/*  9653 */       Checks.check(__functionAddress);
/*  9654 */       Checks.check(params, 4);
/*       */     } 
/*  9656 */     JNI.callPV(coord, pname, params, __functionAddress);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glTexGendv(@NativeType("GLenum") int coord, @NativeType("GLenum") int pname, @NativeType("GLdouble const *") double[] params) {
/*  9665 */     long __functionAddress = (GL.getICD()).glTexGendv;
/*  9666 */     if (Checks.CHECKS) {
/*  9667 */       Checks.check(__functionAddress);
/*  9668 */       Checks.check(params, 4);
/*       */     } 
/*  9670 */     JNI.callPV(coord, pname, params, __functionAddress);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glTexImage1D(@NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int internalformat, @NativeType("GLsizei") int width, @NativeType("GLint") int border, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @Nullable @NativeType("void const *") short[] pixels) {
/*  9679 */     GL11C.glTexImage1D(target, level, internalformat, width, border, format, type, pixels);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glTexImage1D(@NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int internalformat, @NativeType("GLsizei") int width, @NativeType("GLint") int border, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @Nullable @NativeType("void const *") int[] pixels) {
/*  9688 */     GL11C.glTexImage1D(target, level, internalformat, width, border, format, type, pixels);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glTexImage1D(@NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int internalformat, @NativeType("GLsizei") int width, @NativeType("GLint") int border, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @Nullable @NativeType("void const *") float[] pixels) {
/*  9697 */     GL11C.glTexImage1D(target, level, internalformat, width, border, format, type, pixels);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glTexImage1D(@NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int internalformat, @NativeType("GLsizei") int width, @NativeType("GLint") int border, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @Nullable @NativeType("void const *") double[] pixels) {
/*  9706 */     GL11C.glTexImage1D(target, level, internalformat, width, border, format, type, pixels);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glTexImage2D(@NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int internalformat, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLint") int border, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @Nullable @NativeType("void const *") short[] pixels) {
/*  9715 */     GL11C.glTexImage2D(target, level, internalformat, width, height, border, format, type, pixels);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glTexImage2D(@NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int internalformat, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLint") int border, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @Nullable @NativeType("void const *") int[] pixels) {
/*  9724 */     GL11C.glTexImage2D(target, level, internalformat, width, height, border, format, type, pixels);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glTexImage2D(@NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int internalformat, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLint") int border, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @Nullable @NativeType("void const *") float[] pixels) {
/*  9733 */     GL11C.glTexImage2D(target, level, internalformat, width, height, border, format, type, pixels);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glTexImage2D(@NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int internalformat, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLint") int border, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @Nullable @NativeType("void const *") double[] pixels) {
/*  9742 */     GL11C.glTexImage2D(target, level, internalformat, width, height, border, format, type, pixels);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glTexParameteriv(@NativeType("GLenum") int target, @NativeType("GLenum") int pname, @NativeType("GLint const *") int[] params) {
/*  9751 */     GL11C.glTexParameteriv(target, pname, params);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glTexParameterfv(@NativeType("GLenum") int target, @NativeType("GLenum") int pname, @NativeType("GLfloat const *") float[] params) {
/*  9760 */     GL11C.glTexParameterfv(target, pname, params);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glTexSubImage1D(@NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int xoffset, @NativeType("GLsizei") int width, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void const *") short[] pixels) {
/*  9769 */     GL11C.glTexSubImage1D(target, level, xoffset, width, format, type, pixels);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glTexSubImage1D(@NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int xoffset, @NativeType("GLsizei") int width, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void const *") int[] pixels) {
/*  9778 */     GL11C.glTexSubImage1D(target, level, xoffset, width, format, type, pixels);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glTexSubImage1D(@NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int xoffset, @NativeType("GLsizei") int width, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void const *") float[] pixels) {
/*  9787 */     GL11C.glTexSubImage1D(target, level, xoffset, width, format, type, pixels);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glTexSubImage1D(@NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int xoffset, @NativeType("GLsizei") int width, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void const *") double[] pixels) {
/*  9796 */     GL11C.glTexSubImage1D(target, level, xoffset, width, format, type, pixels);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glTexSubImage2D(@NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int xoffset, @NativeType("GLint") int yoffset, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void const *") short[] pixels) {
/*  9805 */     GL11C.glTexSubImage2D(target, level, xoffset, yoffset, width, height, format, type, pixels);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glTexSubImage2D(@NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int xoffset, @NativeType("GLint") int yoffset, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void const *") int[] pixels) {
/*  9814 */     GL11C.glTexSubImage2D(target, level, xoffset, yoffset, width, height, format, type, pixels);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glTexSubImage2D(@NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int xoffset, @NativeType("GLint") int yoffset, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void const *") float[] pixels) {
/*  9823 */     GL11C.glTexSubImage2D(target, level, xoffset, yoffset, width, height, format, type, pixels);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glTexSubImage2D(@NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int xoffset, @NativeType("GLint") int yoffset, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void const *") double[] pixels) {
/*  9832 */     GL11C.glTexSubImage2D(target, level, xoffset, yoffset, width, height, format, type, pixels);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glVertex2fv(@NativeType("GLfloat const *") float[] coords) {
/*  9841 */     long __functionAddress = (GL.getICD()).glVertex2fv;
/*  9842 */     if (Checks.CHECKS) {
/*  9843 */       Checks.check(__functionAddress);
/*  9844 */       Checks.check(coords, 2);
/*       */     } 
/*  9846 */     JNI.callPV(coords, __functionAddress);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glVertex2sv(@NativeType("GLshort const *") short[] coords) {
/*  9855 */     long __functionAddress = (GL.getICD()).glVertex2sv;
/*  9856 */     if (Checks.CHECKS) {
/*  9857 */       Checks.check(__functionAddress);
/*  9858 */       Checks.check(coords, 2);
/*       */     } 
/*  9860 */     JNI.callPV(coords, __functionAddress);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glVertex2iv(@NativeType("GLint const *") int[] coords) {
/*  9869 */     long __functionAddress = (GL.getICD()).glVertex2iv;
/*  9870 */     if (Checks.CHECKS) {
/*  9871 */       Checks.check(__functionAddress);
/*  9872 */       Checks.check(coords, 2);
/*       */     } 
/*  9874 */     JNI.callPV(coords, __functionAddress);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glVertex2dv(@NativeType("GLdouble const *") double[] coords) {
/*  9883 */     long __functionAddress = (GL.getICD()).glVertex2dv;
/*  9884 */     if (Checks.CHECKS) {
/*  9885 */       Checks.check(__functionAddress);
/*  9886 */       Checks.check(coords, 2);
/*       */     } 
/*  9888 */     JNI.callPV(coords, __functionAddress);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glVertex3fv(@NativeType("GLfloat const *") float[] coords) {
/*  9897 */     long __functionAddress = (GL.getICD()).glVertex3fv;
/*  9898 */     if (Checks.CHECKS) {
/*  9899 */       Checks.check(__functionAddress);
/*  9900 */       Checks.check(coords, 3);
/*       */     } 
/*  9902 */     JNI.callPV(coords, __functionAddress);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glVertex3sv(@NativeType("GLshort const *") short[] coords) {
/*  9911 */     long __functionAddress = (GL.getICD()).glVertex3sv;
/*  9912 */     if (Checks.CHECKS) {
/*  9913 */       Checks.check(__functionAddress);
/*  9914 */       Checks.check(coords, 3);
/*       */     } 
/*  9916 */     JNI.callPV(coords, __functionAddress);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glVertex3iv(@NativeType("GLint const *") int[] coords) {
/*  9925 */     long __functionAddress = (GL.getICD()).glVertex3iv;
/*  9926 */     if (Checks.CHECKS) {
/*  9927 */       Checks.check(__functionAddress);
/*  9928 */       Checks.check(coords, 3);
/*       */     } 
/*  9930 */     JNI.callPV(coords, __functionAddress);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glVertex3dv(@NativeType("GLdouble const *") double[] coords) {
/*  9939 */     long __functionAddress = (GL.getICD()).glVertex3dv;
/*  9940 */     if (Checks.CHECKS) {
/*  9941 */       Checks.check(__functionAddress);
/*  9942 */       Checks.check(coords, 3);
/*       */     } 
/*  9944 */     JNI.callPV(coords, __functionAddress);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glVertex4fv(@NativeType("GLfloat const *") float[] coords) {
/*  9953 */     long __functionAddress = (GL.getICD()).glVertex4fv;
/*  9954 */     if (Checks.CHECKS) {
/*  9955 */       Checks.check(__functionAddress);
/*  9956 */       Checks.check(coords, 4);
/*       */     } 
/*  9958 */     JNI.callPV(coords, __functionAddress);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glVertex4sv(@NativeType("GLshort const *") short[] coords) {
/*  9967 */     long __functionAddress = (GL.getICD()).glVertex4sv;
/*  9968 */     if (Checks.CHECKS) {
/*  9969 */       Checks.check(__functionAddress);
/*  9970 */       Checks.check(coords, 4);
/*       */     } 
/*  9972 */     JNI.callPV(coords, __functionAddress);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glVertex4iv(@NativeType("GLint const *") int[] coords) {
/*  9981 */     long __functionAddress = (GL.getICD()).glVertex4iv;
/*  9982 */     if (Checks.CHECKS) {
/*  9983 */       Checks.check(__functionAddress);
/*  9984 */       Checks.check(coords, 4);
/*       */     } 
/*  9986 */     JNI.callPV(coords, __functionAddress);
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void glVertex4dv(@NativeType("GLdouble const *") double[] coords) {
/*  9995 */     long __functionAddress = (GL.getICD()).glVertex4dv;
/*  9996 */     if (Checks.CHECKS) {
/*  9997 */       Checks.check(__functionAddress);
/*  9998 */       Checks.check(coords, 4);
/*       */     } 
/* 10000 */     JNI.callPV(coords, __functionAddress);
/*       */   }
/*       */   
/*       */   public static native void glAccum(@NativeType("GLenum") int paramInt, @NativeType("GLfloat") float paramFloat);
/*       */   
/*       */   public static native void glAlphaFunc(@NativeType("GLenum") int paramInt, @NativeType("GLfloat") float paramFloat);
/*       */   
/*       */   public static native boolean nglAreTexturesResident(int paramInt, long paramLong1, long paramLong2);
/*       */   
/*       */   public static native void glArrayElement(@NativeType("GLint") int paramInt);
/*       */   
/*       */   public static native void glBegin(@NativeType("GLenum") int paramInt);
/*       */   
/*       */   public static native void nglBitmap(int paramInt1, int paramInt2, float paramFloat1, float paramFloat2, float paramFloat3, float paramFloat4, long paramLong);
/*       */   
/*       */   public static native void glCallList(@NativeType("GLuint") int paramInt);
/*       */   
/*       */   public static native void nglCallLists(int paramInt1, int paramInt2, long paramLong);
/*       */   
/*       */   public static native void glClearAccum(@NativeType("GLfloat") float paramFloat1, @NativeType("GLfloat") float paramFloat2, @NativeType("GLfloat") float paramFloat3, @NativeType("GLfloat") float paramFloat4);
/*       */   
/*       */   public static native void glClearIndex(@NativeType("GLfloat") float paramFloat);
/*       */   
/*       */   public static native void nglClipPlane(int paramInt, long paramLong);
/*       */   
/*       */   public static native void glColor3b(@NativeType("GLbyte") byte paramByte1, @NativeType("GLbyte") byte paramByte2, @NativeType("GLbyte") byte paramByte3);
/*       */   
/*       */   public static native void glColor3s(@NativeType("GLshort") short paramShort1, @NativeType("GLshort") short paramShort2, @NativeType("GLshort") short paramShort3);
/*       */   
/*       */   public static native void glColor3i(@NativeType("GLint") int paramInt1, @NativeType("GLint") int paramInt2, @NativeType("GLint") int paramInt3);
/*       */   
/*       */   public static native void glColor3f(@NativeType("GLfloat") float paramFloat1, @NativeType("GLfloat") float paramFloat2, @NativeType("GLfloat") float paramFloat3);
/*       */   
/*       */   public static native void glColor3d(@NativeType("GLdouble") double paramDouble1, @NativeType("GLdouble") double paramDouble2, @NativeType("GLdouble") double paramDouble3);
/*       */   
/*       */   public static native void glColor3ub(@NativeType("GLubyte") byte paramByte1, @NativeType("GLubyte") byte paramByte2, @NativeType("GLubyte") byte paramByte3);
/*       */   
/*       */   public static native void glColor3us(@NativeType("GLushort") short paramShort1, @NativeType("GLushort") short paramShort2, @NativeType("GLushort") short paramShort3);
/*       */   
/*       */   public static native void glColor3ui(@NativeType("GLint") int paramInt1, @NativeType("GLint") int paramInt2, @NativeType("GLint") int paramInt3);
/*       */   
/*       */   public static native void nglColor3bv(long paramLong);
/*       */   
/*       */   public static native void nglColor3sv(long paramLong);
/*       */   
/*       */   public static native void nglColor3iv(long paramLong);
/*       */   
/*       */   public static native void nglColor3fv(long paramLong);
/*       */   
/*       */   public static native void nglColor3dv(long paramLong);
/*       */   
/*       */   public static native void nglColor3ubv(long paramLong);
/*       */   
/*       */   public static native void nglColor3usv(long paramLong);
/*       */   
/*       */   public static native void nglColor3uiv(long paramLong);
/*       */   
/*       */   public static native void glColor4b(@NativeType("GLbyte") byte paramByte1, @NativeType("GLbyte") byte paramByte2, @NativeType("GLbyte") byte paramByte3, @NativeType("GLbyte") byte paramByte4);
/*       */   
/*       */   public static native void glColor4s(@NativeType("GLshort") short paramShort1, @NativeType("GLshort") short paramShort2, @NativeType("GLshort") short paramShort3, @NativeType("GLshort") short paramShort4);
/*       */   
/*       */   public static native void glColor4i(@NativeType("GLint") int paramInt1, @NativeType("GLint") int paramInt2, @NativeType("GLint") int paramInt3, @NativeType("GLint") int paramInt4);
/*       */   
/*       */   public static native void glColor4f(@NativeType("GLfloat") float paramFloat1, @NativeType("GLfloat") float paramFloat2, @NativeType("GLfloat") float paramFloat3, @NativeType("GLfloat") float paramFloat4);
/*       */   
/*       */   public static native void glColor4d(@NativeType("GLdouble") double paramDouble1, @NativeType("GLdouble") double paramDouble2, @NativeType("GLdouble") double paramDouble3, @NativeType("GLdouble") double paramDouble4);
/*       */   
/*       */   public static native void glColor4ub(@NativeType("GLubyte") byte paramByte1, @NativeType("GLubyte") byte paramByte2, @NativeType("GLubyte") byte paramByte3, @NativeType("GLubyte") byte paramByte4);
/*       */   
/*       */   public static native void glColor4us(@NativeType("GLushort") short paramShort1, @NativeType("GLushort") short paramShort2, @NativeType("GLushort") short paramShort3, @NativeType("GLushort") short paramShort4);
/*       */   
/*       */   public static native void glColor4ui(@NativeType("GLint") int paramInt1, @NativeType("GLint") int paramInt2, @NativeType("GLint") int paramInt3, @NativeType("GLint") int paramInt4);
/*       */   
/*       */   public static native void nglColor4bv(long paramLong);
/*       */   
/*       */   public static native void nglColor4sv(long paramLong);
/*       */   
/*       */   public static native void nglColor4iv(long paramLong);
/*       */   
/*       */   public static native void nglColor4fv(long paramLong);
/*       */   
/*       */   public static native void nglColor4dv(long paramLong);
/*       */   
/*       */   public static native void nglColor4ubv(long paramLong);
/*       */   
/*       */   public static native void nglColor4usv(long paramLong);
/*       */   
/*       */   public static native void nglColor4uiv(long paramLong);
/*       */   
/*       */   public static native void glColorMaterial(@NativeType("GLenum") int paramInt1, @NativeType("GLenum") int paramInt2);
/*       */   
/*       */   public static native void nglColorPointer(int paramInt1, int paramInt2, int paramInt3, long paramLong);
/*       */   
/*       */   public static native void glCopyPixels(@NativeType("GLint") int paramInt1, @NativeType("GLint") int paramInt2, @NativeType("GLsizei") int paramInt3, @NativeType("GLsizei") int paramInt4, @NativeType("GLenum") int paramInt5);
/*       */   
/*       */   public static native void glDeleteLists(@NativeType("GLuint") int paramInt1, @NativeType("GLsizei") int paramInt2);
/*       */   
/*       */   public static native void glDisableClientState(@NativeType("GLenum") int paramInt);
/*       */   
/*       */   public static native void nglDrawPixels(int paramInt1, int paramInt2, int paramInt3, int paramInt4, long paramLong);
/*       */   
/*       */   public static native void glEdgeFlag(@NativeType("GLboolean") boolean paramBoolean);
/*       */   
/*       */   public static native void nglEdgeFlagv(long paramLong);
/*       */   
/*       */   public static native void nglEdgeFlagPointer(int paramInt, long paramLong);
/*       */   
/*       */   public static native void glEnableClientState(@NativeType("GLenum") int paramInt);
/*       */   
/*       */   public static native void glEnd();
/*       */   
/*       */   public static native void glEvalCoord1f(@NativeType("GLfloat") float paramFloat);
/*       */   
/*       */   public static native void nglEvalCoord1fv(long paramLong);
/*       */   
/*       */   public static native void glEvalCoord1d(@NativeType("GLdouble") double paramDouble);
/*       */   
/*       */   public static native void nglEvalCoord1dv(long paramLong);
/*       */   
/*       */   public static native void glEvalCoord2f(@NativeType("GLfloat") float paramFloat1, @NativeType("GLfloat") float paramFloat2);
/*       */   
/*       */   public static native void nglEvalCoord2fv(long paramLong);
/*       */   
/*       */   public static native void glEvalCoord2d(@NativeType("GLdouble") double paramDouble1, @NativeType("GLdouble") double paramDouble2);
/*       */   
/*       */   public static native void nglEvalCoord2dv(long paramLong);
/*       */   
/*       */   public static native void glEvalMesh1(@NativeType("GLenum") int paramInt1, @NativeType("GLint") int paramInt2, @NativeType("GLint") int paramInt3);
/*       */   
/*       */   public static native void glEvalMesh2(@NativeType("GLenum") int paramInt1, @NativeType("GLint") int paramInt2, @NativeType("GLint") int paramInt3, @NativeType("GLint") int paramInt4, @NativeType("GLint") int paramInt5);
/*       */   
/*       */   public static native void glEvalPoint1(@NativeType("GLint") int paramInt);
/*       */   
/*       */   public static native void glEvalPoint2(@NativeType("GLint") int paramInt1, @NativeType("GLint") int paramInt2);
/*       */   
/*       */   public static native void nglFeedbackBuffer(int paramInt1, int paramInt2, long paramLong);
/*       */   
/*       */   public static native void glFogi(@NativeType("GLenum") int paramInt1, @NativeType("GLint") int paramInt2);
/*       */   
/*       */   public static native void nglFogiv(int paramInt, long paramLong);
/*       */   
/*       */   public static native void glFogf(@NativeType("GLenum") int paramInt, @NativeType("GLfloat") float paramFloat);
/*       */   
/*       */   public static native void nglFogfv(int paramInt, long paramLong);
/*       */   
/*       */   @NativeType("GLuint")
/*       */   public static native int glGenLists(@NativeType("GLsizei") int paramInt);
/*       */   
/*       */   public static native void nglGetClipPlane(int paramInt, long paramLong);
/*       */   
/*       */   public static native void nglGetLightiv(int paramInt1, int paramInt2, long paramLong);
/*       */   
/*       */   public static native void nglGetLightfv(int paramInt1, int paramInt2, long paramLong);
/*       */   
/*       */   public static native void nglGetMapiv(int paramInt1, int paramInt2, long paramLong);
/*       */   
/*       */   public static native void nglGetMapfv(int paramInt1, int paramInt2, long paramLong);
/*       */   
/*       */   public static native void nglGetMapdv(int paramInt1, int paramInt2, long paramLong);
/*       */   
/*       */   public static native void nglGetMaterialiv(int paramInt1, int paramInt2, long paramLong);
/*       */   
/*       */   public static native void nglGetMaterialfv(int paramInt1, int paramInt2, long paramLong);
/*       */   
/*       */   public static native void nglGetPixelMapfv(int paramInt, long paramLong);
/*       */   
/*       */   public static native void nglGetPixelMapusv(int paramInt, long paramLong);
/*       */   
/*       */   public static native void nglGetPixelMapuiv(int paramInt, long paramLong);
/*       */   
/*       */   public static native void nglGetPolygonStipple(long paramLong);
/*       */   
/*       */   public static native void nglGetTexEnviv(int paramInt1, int paramInt2, long paramLong);
/*       */   
/*       */   public static native void nglGetTexEnvfv(int paramInt1, int paramInt2, long paramLong);
/*       */   
/*       */   public static native void nglGetTexGeniv(int paramInt1, int paramInt2, long paramLong);
/*       */   
/*       */   public static native void nglGetTexGenfv(int paramInt1, int paramInt2, long paramLong);
/*       */   
/*       */   public static native void nglGetTexGendv(int paramInt1, int paramInt2, long paramLong);
/*       */   
/*       */   public static native void glIndexi(@NativeType("GLint") int paramInt);
/*       */   
/*       */   public static native void glIndexub(@NativeType("GLubyte") byte paramByte);
/*       */   
/*       */   public static native void glIndexs(@NativeType("GLshort") short paramShort);
/*       */   
/*       */   public static native void glIndexf(@NativeType("GLfloat") float paramFloat);
/*       */   
/*       */   public static native void glIndexd(@NativeType("GLdouble") double paramDouble);
/*       */   
/*       */   public static native void nglIndexiv(long paramLong);
/*       */   
/*       */   public static native void nglIndexubv(long paramLong);
/*       */   
/*       */   public static native void nglIndexsv(long paramLong);
/*       */   
/*       */   public static native void nglIndexfv(long paramLong);
/*       */   
/*       */   public static native void nglIndexdv(long paramLong);
/*       */   
/*       */   public static native void glIndexMask(@NativeType("GLuint") int paramInt);
/*       */   
/*       */   public static native void nglIndexPointer(int paramInt1, int paramInt2, long paramLong);
/*       */   
/*       */   public static native void glInitNames();
/*       */   
/*       */   public static native void nglInterleavedArrays(int paramInt1, int paramInt2, long paramLong);
/*       */   
/*       */   @NativeType("GLboolean")
/*       */   public static native boolean glIsList(@NativeType("GLuint") int paramInt);
/*       */   
/*       */   public static native void glLightModeli(@NativeType("GLenum") int paramInt1, @NativeType("GLint") int paramInt2);
/*       */   
/*       */   public static native void glLightModelf(@NativeType("GLenum") int paramInt, @NativeType("GLfloat") float paramFloat);
/*       */   
/*       */   public static native void nglLightModeliv(int paramInt, long paramLong);
/*       */   
/*       */   public static native void nglLightModelfv(int paramInt, long paramLong);
/*       */   
/*       */   public static native void glLighti(@NativeType("GLenum") int paramInt1, @NativeType("GLenum") int paramInt2, @NativeType("GLint") int paramInt3);
/*       */   
/*       */   public static native void glLightf(@NativeType("GLenum") int paramInt1, @NativeType("GLenum") int paramInt2, @NativeType("GLfloat") float paramFloat);
/*       */   
/*       */   public static native void nglLightiv(int paramInt1, int paramInt2, long paramLong);
/*       */   
/*       */   public static native void nglLightfv(int paramInt1, int paramInt2, long paramLong);
/*       */   
/*       */   public static native void glLineStipple(@NativeType("GLint") int paramInt, @NativeType("GLushort") short paramShort);
/*       */   
/*       */   public static native void glListBase(@NativeType("GLuint") int paramInt);
/*       */   
/*       */   public static native void nglLoadMatrixf(long paramLong);
/*       */   
/*       */   public static native void nglLoadMatrixd(long paramLong);
/*       */   
/*       */   public static native void glLoadIdentity();
/*       */   
/*       */   public static native void glLoadName(@NativeType("GLuint") int paramInt);
/*       */   
/*       */   public static native void nglMap1f(int paramInt1, float paramFloat1, float paramFloat2, int paramInt2, int paramInt3, long paramLong);
/*       */   
/*       */   public static native void nglMap1d(int paramInt1, double paramDouble1, double paramDouble2, int paramInt2, int paramInt3, long paramLong);
/*       */   
/*       */   public static native void nglMap2f(int paramInt1, float paramFloat1, float paramFloat2, int paramInt2, int paramInt3, float paramFloat3, float paramFloat4, int paramInt4, int paramInt5, long paramLong);
/*       */   
/*       */   public static native void nglMap2d(int paramInt1, double paramDouble1, double paramDouble2, int paramInt2, int paramInt3, double paramDouble3, double paramDouble4, int paramInt4, int paramInt5, long paramLong);
/*       */   
/*       */   public static native void glMapGrid1f(@NativeType("GLint") int paramInt, @NativeType("GLfloat") float paramFloat1, @NativeType("GLfloat") float paramFloat2);
/*       */   
/*       */   public static native void glMapGrid1d(@NativeType("GLint") int paramInt, @NativeType("GLdouble") double paramDouble1, @NativeType("GLdouble") double paramDouble2);
/*       */   
/*       */   public static native void glMapGrid2f(@NativeType("GLint") int paramInt1, @NativeType("GLfloat") float paramFloat1, @NativeType("GLfloat") float paramFloat2, @NativeType("GLint") int paramInt2, @NativeType("GLfloat") float paramFloat3, @NativeType("GLfloat") float paramFloat4);
/*       */   
/*       */   public static native void glMapGrid2d(@NativeType("GLint") int paramInt1, @NativeType("GLdouble") double paramDouble1, @NativeType("GLdouble") double paramDouble2, @NativeType("GLint") int paramInt2, @NativeType("GLdouble") double paramDouble3, @NativeType("GLdouble") double paramDouble4);
/*       */   
/*       */   public static native void glMateriali(@NativeType("GLenum") int paramInt1, @NativeType("GLenum") int paramInt2, @NativeType("GLint") int paramInt3);
/*       */   
/*       */   public static native void glMaterialf(@NativeType("GLenum") int paramInt1, @NativeType("GLenum") int paramInt2, @NativeType("GLfloat") float paramFloat);
/*       */   
/*       */   public static native void nglMaterialiv(int paramInt1, int paramInt2, long paramLong);
/*       */   
/*       */   public static native void nglMaterialfv(int paramInt1, int paramInt2, long paramLong);
/*       */   
/*       */   public static native void glMatrixMode(@NativeType("GLenum") int paramInt);
/*       */   
/*       */   public static native void nglMultMatrixf(long paramLong);
/*       */   
/*       */   public static native void nglMultMatrixd(long paramLong);
/*       */   
/*       */   public static native void glFrustum(@NativeType("GLdouble") double paramDouble1, @NativeType("GLdouble") double paramDouble2, @NativeType("GLdouble") double paramDouble3, @NativeType("GLdouble") double paramDouble4, @NativeType("GLdouble") double paramDouble5, @NativeType("GLdouble") double paramDouble6);
/*       */   
/*       */   public static native void glNewList(@NativeType("GLuint") int paramInt1, @NativeType("GLenum") int paramInt2);
/*       */   
/*       */   public static native void glEndList();
/*       */   
/*       */   public static native void glNormal3f(@NativeType("GLfloat") float paramFloat1, @NativeType("GLfloat") float paramFloat2, @NativeType("GLfloat") float paramFloat3);
/*       */   
/*       */   public static native void glNormal3b(@NativeType("GLbyte") byte paramByte1, @NativeType("GLbyte") byte paramByte2, @NativeType("GLbyte") byte paramByte3);
/*       */   
/*       */   public static native void glNormal3s(@NativeType("GLshort") short paramShort1, @NativeType("GLshort") short paramShort2, @NativeType("GLshort") short paramShort3);
/*       */   
/*       */   public static native void glNormal3i(@NativeType("GLint") int paramInt1, @NativeType("GLint") int paramInt2, @NativeType("GLint") int paramInt3);
/*       */   
/*       */   public static native void glNormal3d(@NativeType("GLdouble") double paramDouble1, @NativeType("GLdouble") double paramDouble2, @NativeType("GLdouble") double paramDouble3);
/*       */   
/*       */   public static native void nglNormal3fv(long paramLong);
/*       */   
/*       */   public static native void nglNormal3bv(long paramLong);
/*       */   
/*       */   public static native void nglNormal3sv(long paramLong);
/*       */   
/*       */   public static native void nglNormal3iv(long paramLong);
/*       */   
/*       */   public static native void nglNormal3dv(long paramLong);
/*       */   
/*       */   public static native void nglNormalPointer(int paramInt1, int paramInt2, long paramLong);
/*       */   
/*       */   public static native void glOrtho(@NativeType("GLdouble") double paramDouble1, @NativeType("GLdouble") double paramDouble2, @NativeType("GLdouble") double paramDouble3, @NativeType("GLdouble") double paramDouble4, @NativeType("GLdouble") double paramDouble5, @NativeType("GLdouble") double paramDouble6);
/*       */   
/*       */   public static native void glPassThrough(@NativeType("GLfloat") float paramFloat);
/*       */   
/*       */   public static native void nglPixelMapfv(int paramInt1, int paramInt2, long paramLong);
/*       */   
/*       */   public static native void nglPixelMapusv(int paramInt1, int paramInt2, long paramLong);
/*       */   
/*       */   public static native void nglPixelMapuiv(int paramInt1, int paramInt2, long paramLong);
/*       */   
/*       */   public static native void glPixelTransferi(@NativeType("GLenum") int paramInt1, @NativeType("GLint") int paramInt2);
/*       */   
/*       */   public static native void glPixelTransferf(@NativeType("GLenum") int paramInt, @NativeType("GLfloat") float paramFloat);
/*       */   
/*       */   public static native void glPixelZoom(@NativeType("GLfloat") float paramFloat1, @NativeType("GLfloat") float paramFloat2);
/*       */   
/*       */   public static native void nglPolygonStipple(long paramLong);
/*       */   
/*       */   public static native void glPushAttrib(@NativeType("GLbitfield") int paramInt);
/*       */   
/*       */   public static native void glPushClientAttrib(@NativeType("GLbitfield") int paramInt);
/*       */   
/*       */   public static native void glPopAttrib();
/*       */   
/*       */   public static native void glPopClientAttrib();
/*       */   
/*       */   public static native void glPopMatrix();
/*       */   
/*       */   public static native void glPopName();
/*       */   
/*       */   public static native void nglPrioritizeTextures(int paramInt, long paramLong1, long paramLong2);
/*       */   
/*       */   public static native void glPushMatrix();
/*       */   
/*       */   public static native void glPushName(@NativeType("GLuint") int paramInt);
/*       */   
/*       */   public static native void glRasterPos2i(@NativeType("GLint") int paramInt1, @NativeType("GLint") int paramInt2);
/*       */   
/*       */   public static native void glRasterPos2s(@NativeType("GLshort") short paramShort1, @NativeType("GLshort") short paramShort2);
/*       */   
/*       */   public static native void glRasterPos2f(@NativeType("GLfloat") float paramFloat1, @NativeType("GLfloat") float paramFloat2);
/*       */   
/*       */   public static native void glRasterPos2d(@NativeType("GLdouble") double paramDouble1, @NativeType("GLdouble") double paramDouble2);
/*       */   
/*       */   public static native void nglRasterPos2iv(long paramLong);
/*       */   
/*       */   public static native void nglRasterPos2sv(long paramLong);
/*       */   
/*       */   public static native void nglRasterPos2fv(long paramLong);
/*       */   
/*       */   public static native void nglRasterPos2dv(long paramLong);
/*       */   
/*       */   public static native void glRasterPos3i(@NativeType("GLint") int paramInt1, @NativeType("GLint") int paramInt2, @NativeType("GLint") int paramInt3);
/*       */   
/*       */   public static native void glRasterPos3s(@NativeType("GLshort") short paramShort1, @NativeType("GLshort") short paramShort2, @NativeType("GLshort") short paramShort3);
/*       */   
/*       */   public static native void glRasterPos3f(@NativeType("GLfloat") float paramFloat1, @NativeType("GLfloat") float paramFloat2, @NativeType("GLfloat") float paramFloat3);
/*       */   
/*       */   public static native void glRasterPos3d(@NativeType("GLdouble") double paramDouble1, @NativeType("GLdouble") double paramDouble2, @NativeType("GLdouble") double paramDouble3);
/*       */   
/*       */   public static native void nglRasterPos3iv(long paramLong);
/*       */   
/*       */   public static native void nglRasterPos3sv(long paramLong);
/*       */   
/*       */   public static native void nglRasterPos3fv(long paramLong);
/*       */   
/*       */   public static native void nglRasterPos3dv(long paramLong);
/*       */   
/*       */   public static native void glRasterPos4i(@NativeType("GLint") int paramInt1, @NativeType("GLint") int paramInt2, @NativeType("GLint") int paramInt3, @NativeType("GLint") int paramInt4);
/*       */   
/*       */   public static native void glRasterPos4s(@NativeType("GLshort") short paramShort1, @NativeType("GLshort") short paramShort2, @NativeType("GLshort") short paramShort3, @NativeType("GLshort") short paramShort4);
/*       */   
/*       */   public static native void glRasterPos4f(@NativeType("GLfloat") float paramFloat1, @NativeType("GLfloat") float paramFloat2, @NativeType("GLfloat") float paramFloat3, @NativeType("GLfloat") float paramFloat4);
/*       */   
/*       */   public static native void glRasterPos4d(@NativeType("GLdouble") double paramDouble1, @NativeType("GLdouble") double paramDouble2, @NativeType("GLdouble") double paramDouble3, @NativeType("GLdouble") double paramDouble4);
/*       */   
/*       */   public static native void nglRasterPos4iv(long paramLong);
/*       */   
/*       */   public static native void nglRasterPos4sv(long paramLong);
/*       */   
/*       */   public static native void nglRasterPos4fv(long paramLong);
/*       */   
/*       */   public static native void nglRasterPos4dv(long paramLong);
/*       */   
/*       */   public static native void glRecti(@NativeType("GLint") int paramInt1, @NativeType("GLint") int paramInt2, @NativeType("GLint") int paramInt3, @NativeType("GLint") int paramInt4);
/*       */   
/*       */   public static native void glRects(@NativeType("GLshort") short paramShort1, @NativeType("GLshort") short paramShort2, @NativeType("GLshort") short paramShort3, @NativeType("GLshort") short paramShort4);
/*       */   
/*       */   public static native void glRectf(@NativeType("GLfloat") float paramFloat1, @NativeType("GLfloat") float paramFloat2, @NativeType("GLfloat") float paramFloat3, @NativeType("GLfloat") float paramFloat4);
/*       */   
/*       */   public static native void glRectd(@NativeType("GLdouble") double paramDouble1, @NativeType("GLdouble") double paramDouble2, @NativeType("GLdouble") double paramDouble3, @NativeType("GLdouble") double paramDouble4);
/*       */   
/*       */   public static native void nglRectiv(long paramLong1, long paramLong2);
/*       */   
/*       */   public static native void nglRectsv(long paramLong1, long paramLong2);
/*       */   
/*       */   public static native void nglRectfv(long paramLong1, long paramLong2);
/*       */   
/*       */   public static native void nglRectdv(long paramLong1, long paramLong2);
/*       */   
/*       */   @NativeType("GLint")
/*       */   public static native int glRenderMode(@NativeType("GLenum") int paramInt);
/*       */   
/*       */   public static native void glRotatef(@NativeType("GLfloat") float paramFloat1, @NativeType("GLfloat") float paramFloat2, @NativeType("GLfloat") float paramFloat3, @NativeType("GLfloat") float paramFloat4);
/*       */   
/*       */   public static native void glRotated(@NativeType("GLdouble") double paramDouble1, @NativeType("GLdouble") double paramDouble2, @NativeType("GLdouble") double paramDouble3, @NativeType("GLdouble") double paramDouble4);
/*       */   
/*       */   public static native void glScalef(@NativeType("GLfloat") float paramFloat1, @NativeType("GLfloat") float paramFloat2, @NativeType("GLfloat") float paramFloat3);
/*       */   
/*       */   public static native void glScaled(@NativeType("GLdouble") double paramDouble1, @NativeType("GLdouble") double paramDouble2, @NativeType("GLdouble") double paramDouble3);
/*       */   
/*       */   public static native void nglSelectBuffer(int paramInt, long paramLong);
/*       */   
/*       */   public static native void glShadeModel(@NativeType("GLenum") int paramInt);
/*       */   
/*       */   public static native void glTexCoord1f(@NativeType("GLfloat") float paramFloat);
/*       */   
/*       */   public static native void glTexCoord1s(@NativeType("GLshort") short paramShort);
/*       */   
/*       */   public static native void glTexCoord1i(@NativeType("GLint") int paramInt);
/*       */   
/*       */   public static native void glTexCoord1d(@NativeType("GLdouble") double paramDouble);
/*       */   
/*       */   public static native void nglTexCoord1fv(long paramLong);
/*       */   
/*       */   public static native void nglTexCoord1sv(long paramLong);
/*       */   
/*       */   public static native void nglTexCoord1iv(long paramLong);
/*       */   
/*       */   public static native void nglTexCoord1dv(long paramLong);
/*       */   
/*       */   public static native void glTexCoord2f(@NativeType("GLfloat") float paramFloat1, @NativeType("GLfloat") float paramFloat2);
/*       */   
/*       */   public static native void glTexCoord2s(@NativeType("GLshort") short paramShort1, @NativeType("GLshort") short paramShort2);
/*       */   
/*       */   public static native void glTexCoord2i(@NativeType("GLint") int paramInt1, @NativeType("GLint") int paramInt2);
/*       */   
/*       */   public static native void glTexCoord2d(@NativeType("GLdouble") double paramDouble1, @NativeType("GLdouble") double paramDouble2);
/*       */   
/*       */   public static native void nglTexCoord2fv(long paramLong);
/*       */   
/*       */   public static native void nglTexCoord2sv(long paramLong);
/*       */   
/*       */   public static native void nglTexCoord2iv(long paramLong);
/*       */   
/*       */   public static native void nglTexCoord2dv(long paramLong);
/*       */   
/*       */   public static native void glTexCoord3f(@NativeType("GLfloat") float paramFloat1, @NativeType("GLfloat") float paramFloat2, @NativeType("GLfloat") float paramFloat3);
/*       */   
/*       */   public static native void glTexCoord3s(@NativeType("GLshort") short paramShort1, @NativeType("GLshort") short paramShort2, @NativeType("GLshort") short paramShort3);
/*       */   
/*       */   public static native void glTexCoord3i(@NativeType("GLint") int paramInt1, @NativeType("GLint") int paramInt2, @NativeType("GLint") int paramInt3);
/*       */   
/*       */   public static native void glTexCoord3d(@NativeType("GLdouble") double paramDouble1, @NativeType("GLdouble") double paramDouble2, @NativeType("GLdouble") double paramDouble3);
/*       */   
/*       */   public static native void nglTexCoord3fv(long paramLong);
/*       */   
/*       */   public static native void nglTexCoord3sv(long paramLong);
/*       */   
/*       */   public static native void nglTexCoord3iv(long paramLong);
/*       */   
/*       */   public static native void nglTexCoord3dv(long paramLong);
/*       */   
/*       */   public static native void glTexCoord4f(@NativeType("GLfloat") float paramFloat1, @NativeType("GLfloat") float paramFloat2, @NativeType("GLfloat") float paramFloat3, @NativeType("GLfloat") float paramFloat4);
/*       */   
/*       */   public static native void glTexCoord4s(@NativeType("GLshort") short paramShort1, @NativeType("GLshort") short paramShort2, @NativeType("GLshort") short paramShort3, @NativeType("GLshort") short paramShort4);
/*       */   
/*       */   public static native void glTexCoord4i(@NativeType("GLint") int paramInt1, @NativeType("GLint") int paramInt2, @NativeType("GLint") int paramInt3, @NativeType("GLint") int paramInt4);
/*       */   
/*       */   public static native void glTexCoord4d(@NativeType("GLdouble") double paramDouble1, @NativeType("GLdouble") double paramDouble2, @NativeType("GLdouble") double paramDouble3, @NativeType("GLdouble") double paramDouble4);
/*       */   
/*       */   public static native void nglTexCoord4fv(long paramLong);
/*       */   
/*       */   public static native void nglTexCoord4sv(long paramLong);
/*       */   
/*       */   public static native void nglTexCoord4iv(long paramLong);
/*       */   
/*       */   public static native void nglTexCoord4dv(long paramLong);
/*       */   
/*       */   public static native void nglTexCoordPointer(int paramInt1, int paramInt2, int paramInt3, long paramLong);
/*       */   
/*       */   public static native void glTexEnvi(@NativeType("GLenum") int paramInt1, @NativeType("GLenum") int paramInt2, @NativeType("GLint") int paramInt3);
/*       */   
/*       */   public static native void nglTexEnviv(int paramInt1, int paramInt2, long paramLong);
/*       */   
/*       */   public static native void glTexEnvf(@NativeType("GLenum") int paramInt1, @NativeType("GLenum") int paramInt2, @NativeType("GLfloat") float paramFloat);
/*       */   
/*       */   public static native void nglTexEnvfv(int paramInt1, int paramInt2, long paramLong);
/*       */   
/*       */   public static native void glTexGeni(@NativeType("GLenum") int paramInt1, @NativeType("GLenum") int paramInt2, @NativeType("GLint") int paramInt3);
/*       */   
/*       */   public static native void nglTexGeniv(int paramInt1, int paramInt2, long paramLong);
/*       */   
/*       */   public static native void glTexGenf(@NativeType("GLenum") int paramInt1, @NativeType("GLenum") int paramInt2, @NativeType("GLfloat") float paramFloat);
/*       */   
/*       */   public static native void nglTexGenfv(int paramInt1, int paramInt2, long paramLong);
/*       */   
/*       */   public static native void glTexGend(@NativeType("GLenum") int paramInt1, @NativeType("GLenum") int paramInt2, @NativeType("GLdouble") double paramDouble);
/*       */   
/*       */   public static native void nglTexGendv(int paramInt1, int paramInt2, long paramLong);
/*       */   
/*       */   public static native void glTranslatef(@NativeType("GLfloat") float paramFloat1, @NativeType("GLfloat") float paramFloat2, @NativeType("GLfloat") float paramFloat3);
/*       */   
/*       */   public static native void glTranslated(@NativeType("GLdouble") double paramDouble1, @NativeType("GLdouble") double paramDouble2, @NativeType("GLdouble") double paramDouble3);
/*       */   
/*       */   public static native void glVertex2f(@NativeType("GLfloat") float paramFloat1, @NativeType("GLfloat") float paramFloat2);
/*       */   
/*       */   public static native void glVertex2s(@NativeType("GLshort") short paramShort1, @NativeType("GLshort") short paramShort2);
/*       */   
/*       */   public static native void glVertex2i(@NativeType("GLint") int paramInt1, @NativeType("GLint") int paramInt2);
/*       */   
/*       */   public static native void glVertex2d(@NativeType("GLdouble") double paramDouble1, @NativeType("GLdouble") double paramDouble2);
/*       */   
/*       */   public static native void nglVertex2fv(long paramLong);
/*       */   
/*       */   public static native void nglVertex2sv(long paramLong);
/*       */   
/*       */   public static native void nglVertex2iv(long paramLong);
/*       */   
/*       */   public static native void nglVertex2dv(long paramLong);
/*       */   
/*       */   public static native void glVertex3f(@NativeType("GLfloat") float paramFloat1, @NativeType("GLfloat") float paramFloat2, @NativeType("GLfloat") float paramFloat3);
/*       */   
/*       */   public static native void glVertex3s(@NativeType("GLshort") short paramShort1, @NativeType("GLshort") short paramShort2, @NativeType("GLshort") short paramShort3);
/*       */   
/*       */   public static native void glVertex3i(@NativeType("GLint") int paramInt1, @NativeType("GLint") int paramInt2, @NativeType("GLint") int paramInt3);
/*       */   
/*       */   public static native void glVertex3d(@NativeType("GLdouble") double paramDouble1, @NativeType("GLdouble") double paramDouble2, @NativeType("GLdouble") double paramDouble3);
/*       */   
/*       */   public static native void nglVertex3fv(long paramLong);
/*       */   
/*       */   public static native void nglVertex3sv(long paramLong);
/*       */   
/*       */   public static native void nglVertex3iv(long paramLong);
/*       */   
/*       */   public static native void nglVertex3dv(long paramLong);
/*       */   
/*       */   public static native void glVertex4f(@NativeType("GLfloat") float paramFloat1, @NativeType("GLfloat") float paramFloat2, @NativeType("GLfloat") float paramFloat3, @NativeType("GLfloat") float paramFloat4);
/*       */   
/*       */   public static native void glVertex4s(@NativeType("GLshort") short paramShort1, @NativeType("GLshort") short paramShort2, @NativeType("GLshort") short paramShort3, @NativeType("GLshort") short paramShort4);
/*       */   
/*       */   public static native void glVertex4i(@NativeType("GLint") int paramInt1, @NativeType("GLint") int paramInt2, @NativeType("GLint") int paramInt3, @NativeType("GLint") int paramInt4);
/*       */   
/*       */   public static native void glVertex4d(@NativeType("GLdouble") double paramDouble1, @NativeType("GLdouble") double paramDouble2, @NativeType("GLdouble") double paramDouble3, @NativeType("GLdouble") double paramDouble4);
/*       */   
/*       */   public static native void nglVertex4fv(long paramLong);
/*       */   
/*       */   public static native void nglVertex4sv(long paramLong);
/*       */   
/*       */   public static native void nglVertex4iv(long paramLong);
/*       */   
/*       */   public static native void nglVertex4dv(long paramLong);
/*       */   
/*       */   public static native void nglVertexPointer(int paramInt1, int paramInt2, int paramInt3, long paramLong);
/*       */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\opengl\GL11.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */