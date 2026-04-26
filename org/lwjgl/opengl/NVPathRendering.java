/*      */ package org.lwjgl.opengl;
/*      */ 
/*      */ import java.nio.ByteBuffer;
/*      */ import java.nio.FloatBuffer;
/*      */ import java.nio.IntBuffer;
/*      */ import java.nio.ShortBuffer;
/*      */ import javax.annotation.Nullable;
/*      */ import org.lwjgl.system.Checks;
/*      */ import org.lwjgl.system.JNI;
/*      */ import org.lwjgl.system.MemoryStack;
/*      */ import org.lwjgl.system.MemoryUtil;
/*      */ import org.lwjgl.system.NativeType;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ public class NVPathRendering
/*      */ {
/*      */   public static final byte GL_CLOSE_PATH_NV = 0;
/*      */   public static final byte GL_MOVE_TO_NV = 2;
/*      */   public static final byte GL_RELATIVE_MOVE_TO_NV = 3;
/*      */   public static final byte GL_LINE_TO_NV = 4;
/*      */   public static final byte GL_RELATIVE_LINE_TO_NV = 5;
/*      */   public static final byte GL_HORIZONTAL_LINE_TO_NV = 6;
/*      */   public static final byte GL_RELATIVE_HORIZONTAL_LINE_TO_NV = 7;
/*      */   public static final byte GL_VERTICAL_LINE_TO_NV = 8;
/*      */   public static final byte GL_RELATIVE_VERTICAL_LINE_TO_NV = 9;
/*      */   public static final byte GL_QUADRATIC_CURVE_TO_NV = 10;
/*      */   public static final byte GL_RELATIVE_QUADRATIC_CURVE_TO_NV = 11;
/*      */   public static final byte GL_CUBIC_CURVE_TO_NV = 12;
/*      */   public static final byte GL_RELATIVE_CUBIC_CURVE_TO_NV = 13;
/*      */   public static final byte GL_SMOOTH_QUADRATIC_CURVE_TO_NV = 14;
/*      */   public static final byte GL_RELATIVE_SMOOTH_QUADRATIC_CURVE_TO_NV = 15;
/*      */   public static final byte GL_SMOOTH_CUBIC_CURVE_TO_NV = 16;
/*      */   public static final byte GL_RELATIVE_SMOOTH_CUBIC_CURVE_TO_NV = 17;
/*      */   public static final byte GL_SMALL_CCW_ARC_TO_NV = 18;
/*      */   public static final byte GL_RELATIVE_SMALL_CCW_ARC_TO_NV = 19;
/*      */   public static final byte GL_SMALL_CW_ARC_TO_NV = 20;
/*      */   public static final byte GL_RELATIVE_SMALL_CW_ARC_TO_NV = 21;
/*      */   public static final byte GL_LARGE_CCW_ARC_TO_NV = 22;
/*      */   public static final byte GL_RELATIVE_LARGE_CCW_ARC_TO_NV = 23;
/*      */   public static final byte GL_LARGE_CW_ARC_TO_NV = 24;
/*      */   public static final byte GL_RELATIVE_LARGE_CW_ARC_TO_NV = 25;
/*      */   public static final byte GL_CONIC_CURVE_TO_NV = 26;
/*      */   public static final byte GL_RELATIVE_CONIC_CURVE_TO_NV = 27;
/*      */   public static final byte GL_ROUNDED_RECT_NV = -24;
/*      */   public static final byte GL_RELATIVE_ROUNDED_RECT_NV = -23;
/*      */   public static final byte GL_ROUNDED_RECT2_NV = -22;
/*      */   public static final byte GL_RELATIVE_ROUNDED_RECT2_NV = -21;
/*      */   public static final byte GL_ROUNDED_RECT4_NV = -20;
/*      */   public static final byte GL_RELATIVE_ROUNDED_RECT4_NV = -19;
/*      */   public static final byte GL_ROUNDED_RECT8_NV = -18;
/*      */   public static final byte GL_RELATIVE_ROUNDED_RECT8_NV = -17;
/*      */   public static final byte GL_RESTART_PATH_NV = -16;
/*      */   public static final byte GL_DUP_FIRST_CUBIC_CURVE_TO_NV = -14;
/*      */   public static final byte GL_DUP_LAST_CUBIC_CURVE_TO_NV = -12;
/*      */   public static final byte GL_RECT_NV = -10;
/*      */   public static final byte GL_RELATIVE_RECT_NV = -9;
/*      */   public static final byte GL_CIRCULAR_CCW_ARC_TO_NV = -8;
/*      */   public static final byte GL_CIRCULAR_CW_ARC_TO_NV = -6;
/*      */   public static final byte GL_CIRCULAR_TANGENT_ARC_TO_NV = -4;
/*      */   public static final byte GL_ARC_TO_NV = -2;
/*      */   public static final byte GL_RELATIVE_ARC_TO_NV = -1;
/*      */   public static final int GL_PATH_FORMAT_SVG_NV = 36976;
/*      */   public static final int GL_PATH_FORMAT_PS_NV = 36977;
/*      */   public static final int GL_STANDARD_FONT_NAME_NV = 36978;
/*      */   public static final int GL_SYSTEM_FONT_NAME_NV = 36979;
/*      */   public static final int GL_FILE_NAME_NV = 36980;
/*      */   public static final int GL_STANDARD_FONT_FORMAT_NV = 37740;
/*      */   public static final int GL_SKIP_MISSING_GLYPH_NV = 37033;
/*      */   public static final int GL_USE_MISSING_GLYPH_NV = 37034;
/*      */   public static final int GL_FONT_GLYPHS_AVAILABLE_NV = 37736;
/*      */   public static final int GL_FONT_TARGET_UNAVAILABLE_NV = 37737;
/*      */   public static final int GL_FONT_UNAVAILABLE_NV = 37738;
/*      */   public static final int GL_FONT_UNINTELLIGIBLE_NV = 37739;
/*      */   public static final int GL_PATH_STROKE_WIDTH_NV = 36981;
/*      */   public static final int GL_PATH_INITIAL_END_CAP_NV = 36983;
/*      */   public static final int GL_PATH_TERMINAL_END_CAP_NV = 36984;
/*      */   public static final int GL_PATH_JOIN_STYLE_NV = 36985;
/*      */   public static final int GL_PATH_MITER_LIMIT_NV = 36986;
/*      */   public static final int GL_PATH_INITIAL_DASH_CAP_NV = 36988;
/*      */   public static final int GL_PATH_TERMINAL_DASH_CAP_NV = 36989;
/*      */   public static final int GL_PATH_DASH_OFFSET_NV = 36990;
/*      */   public static final int GL_PATH_CLIENT_LENGTH_NV = 36991;
/*      */   public static final int GL_PATH_DASH_OFFSET_RESET_NV = 37044;
/*      */   public static final int GL_PATH_FILL_MODE_NV = 36992;
/*      */   public static final int GL_PATH_FILL_MASK_NV = 36993;
/*      */   public static final int GL_PATH_FILL_COVER_MODE_NV = 36994;
/*      */   public static final int GL_PATH_STROKE_COVER_MODE_NV = 36995;
/*      */   public static final int GL_PATH_STROKE_MASK_NV = 36996;
/*      */   public static final int GL_PATH_STROKE_BOUND_NV = 36998;
/*      */   public static final int GL_PATH_END_CAPS_NV = 36982;
/*      */   public static final int GL_PATH_DASH_CAPS_NV = 36987;
/*      */   public static final int GL_COUNT_UP_NV = 37000;
/*      */   public static final int GL_COUNT_DOWN_NV = 37001;
/*      */   public static final int GL_PRIMARY_COLOR_NV = 34092;
/*      */   public static final int GL_SECONDARY_COLOR_NV = 34093;
/*      */   public static final int GL_PATH_OBJECT_BOUNDING_BOX_NV = 37002;
/*      */   public static final int GL_CONVEX_HULL_NV = 37003;
/*      */   public static final int GL_BOUNDING_BOX_NV = 37005;
/*      */   public static final int GL_TRANSLATE_X_NV = 37006;
/*      */   public static final int GL_TRANSLATE_Y_NV = 37007;
/*      */   public static final int GL_TRANSLATE_2D_NV = 37008;
/*      */   public static final int GL_TRANSLATE_3D_NV = 37009;
/*      */   public static final int GL_AFFINE_2D_NV = 37010;
/*      */   public static final int GL_AFFINE_3D_NV = 37012;
/*      */   public static final int GL_TRANSPOSE_AFFINE_2D_NV = 37014;
/*      */   public static final int GL_TRANSPOSE_AFFINE_3D_NV = 37016;
/*      */   public static final int GL_UTF8_NV = 37018;
/*      */   public static final int GL_UTF16_NV = 37019;
/*      */   public static final int GL_BOUNDING_BOX_OF_BOUNDING_BOXES_NV = 37020;
/*      */   public static final int GL_PATH_COMMAND_COUNT_NV = 37021;
/*      */   public static final int GL_PATH_COORD_COUNT_NV = 37022;
/*      */   public static final int GL_PATH_DASH_ARRAY_COUNT_NV = 37023;
/*      */   public static final int GL_PATH_COMPUTED_LENGTH_NV = 37024;
/*      */   public static final int GL_PATH_FILL_BOUNDING_BOX_NV = 37025;
/*      */   public static final int GL_PATH_STROKE_BOUNDING_BOX_NV = 37026;
/*      */   public static final int GL_SQUARE_NV = 37027;
/*      */   public static final int GL_ROUND_NV = 37028;
/*      */   public static final int GL_TRIANGULAR_NV = 37029;
/*      */   public static final int GL_BEVEL_NV = 37030;
/*      */   public static final int GL_MITER_REVERT_NV = 37031;
/*      */   public static final int GL_MITER_TRUNCATE_NV = 37032;
/*      */   public static final int GL_MOVE_TO_RESETS_NV = 37045;
/*      */   public static final int GL_MOVE_TO_CONTINUES_NV = 37046;
/*      */   public static final int GL_BOLD_BIT_NV = 1;
/*      */   public static final int GL_ITALIC_BIT_NV = 2;
/*      */   public static final int GL_PATH_ERROR_POSITION_NV = 37035;
/*      */   public static final int GL_PATH_FOG_GEN_MODE_NV = 37036;
/*      */   public static final int GL_PATH_STENCIL_FUNC_NV = 37047;
/*      */   public static final int GL_PATH_STENCIL_REF_NV = 37048;
/*      */   public static final int GL_PATH_STENCIL_VALUE_MASK_NV = 37049;
/*      */   public static final int GL_PATH_STENCIL_DEPTH_OFFSET_FACTOR_NV = 37053;
/*      */   public static final int GL_PATH_STENCIL_DEPTH_OFFSET_UNITS_NV = 37054;
/*      */   public static final int GL_PATH_COVER_DEPTH_FUNC_NV = 37055;
/*      */   public static final int GL_GLYPH_WIDTH_BIT_NV = 1;
/*      */   public static final int GL_GLYPH_HEIGHT_BIT_NV = 2;
/*      */   public static final int GL_GLYPH_HORIZONTAL_BEARING_X_BIT_NV = 4;
/*      */   public static final int GL_GLYPH_HORIZONTAL_BEARING_Y_BIT_NV = 8;
/*      */   public static final int GL_GLYPH_HORIZONTAL_BEARING_ADVANCE_BIT_NV = 16;
/*      */   public static final int GL_GLYPH_VERTICAL_BEARING_X_BIT_NV = 32;
/*      */   public static final int GL_GLYPH_VERTICAL_BEARING_Y_BIT_NV = 64;
/*      */   public static final int GL_GLYPH_VERTICAL_BEARING_ADVANCE_BIT_NV = 128;
/*      */   public static final int GL_GLYPH_HAS_KERNING_BIT_NV = 256;
/*      */   public static final int GL_FONT_X_MIN_BOUNDS_BIT_NV = 65536;
/*      */   public static final int GL_FONT_Y_MIN_BOUNDS_BIT_NV = 131072;
/*      */   public static final int GL_FONT_X_MAX_BOUNDS_BIT_NV = 262144;
/*      */   public static final int GL_FONT_Y_MAX_BOUNDS_BIT_NV = 524288;
/*      */   public static final int GL_FONT_UNITS_PER_EM_BIT_NV = 1048576;
/*      */   public static final int GL_FONT_ASCENDER_BIT_NV = 2097152;
/*      */   public static final int GL_FONT_DESCENDER_BIT_NV = 4194304;
/*      */   public static final int GL_FONT_HEIGHT_BIT_NV = 8388608;
/*      */   public static final int GL_FONT_MAX_ADVANCE_WIDTH_BIT_NV = 16777216;
/*      */   public static final int GL_FONT_MAX_ADVANCE_HEIGHT_BIT_NV = 33554432;
/*      */   public static final int GL_FONT_UNDERLINE_POSITION_BIT_NV = 67108864;
/*      */   public static final int GL_FONT_UNDERLINE_THICKNESS_BIT_NV = 134217728;
/*      */   public static final int GL_FONT_HAS_KERNING_BIT_NV = 268435456;
/*      */   public static final int GL_FONT_NUM_GLYPH_INDICES_BIT_NV = 536870912;
/*      */   public static final int GL_ACCUM_ADJACENT_PAIRS_NV = 37037;
/*      */   public static final int GL_ADJACENT_PAIRS_NV = 37038;
/*      */   public static final int GL_FIRST_TO_REST_NV = 37039;
/*      */   public static final int GL_PATH_GEN_MODE_NV = 37040;
/*      */   public static final int GL_PATH_GEN_COEFF_NV = 37041;
/*      */   public static final int GL_PATH_GEN_COLOR_FORMAT_NV = 37042;
/*      */   public static final int GL_PATH_GEN_COMPONENTS_NV = 37043;
/*      */   public static final int GL_FRAGMENT_INPUT_NV = 37741;
/*      */   public static final int GL_PATH_PROJECTION_NV = 5889;
/*      */   public static final int GL_PATH_MODELVIEW_NV = 5888;
/*      */   public static final int GL_PATH_MODELVIEW_STACK_DEPTH_NV = 2979;
/*      */   public static final int GL_PATH_MODELVIEW_MATRIX_NV = 2982;
/*      */   public static final int GL_PATH_MAX_MODELVIEW_STACK_DEPTH_NV = 3382;
/*      */   public static final int GL_PATH_TRANSPOSE_MODELVIEW_MATRIX_NV = 34019;
/*      */   public static final int GL_PATH_PROJECTION_STACK_DEPTH_NV = 2980;
/*      */   public static final int GL_PATH_PROJECTION_MATRIX_NV = 2983;
/*      */   public static final int GL_PATH_MAX_PROJECTION_STACK_DEPTH_NV = 3384;
/*      */   public static final int GL_PATH_TRANSPOSE_PROJECTION_MATRIX_NV = 34020;
/*      */   public static final int GL_2_BYTES_NV = 5127;
/*      */   public static final int GL_3_BYTES_NV = 5128;
/*      */   public static final int GL_4_BYTES_NV = 5129;
/*      */   public static final int GL_EYE_LINEAR_NV = 9216;
/*      */   public static final int GL_OBJECT_LINEAR_NV = 9217;
/*      */   public static final int GL_CONSTANT_NV = 34166;
/*      */   
/*      */   static {
/*  352 */     GL.initialize();
/*      */   }
/*      */   protected NVPathRendering() {
/*  355 */     throw new UnsupportedOperationException();
/*      */   }
/*      */   
/*      */   static boolean isAvailable(GLCapabilities caps) {
/*  359 */     return Checks.checkFunctions(new long[] { caps.glPathCommandsNV, caps.glPathCoordsNV, caps.glPathSubCommandsNV, caps.glPathSubCoordsNV, caps.glPathStringNV, caps.glPathGlyphsNV, caps.glPathGlyphRangeNV, caps.glCopyPathNV, caps.glInterpolatePathsNV, caps.glTransformPathNV, caps.glPathParameterivNV, caps.glPathParameteriNV, caps.glPathParameterfvNV, caps.glPathParameterfNV, caps.glPathDashArrayNV, caps.glGenPathsNV, caps.glDeletePathsNV, caps.glIsPathNV, caps.glPathStencilFuncNV, caps.glPathStencilDepthOffsetNV, caps.glStencilFillPathNV, caps.glStencilStrokePathNV, caps.glStencilFillPathInstancedNV, caps.glStencilStrokePathInstancedNV, caps.glPathCoverDepthFuncNV, caps.glCoverFillPathNV, caps.glCoverStrokePathNV, caps.glCoverFillPathInstancedNV, caps.glCoverStrokePathInstancedNV, caps.glGetPathParameterivNV, caps.glGetPathParameterfvNV, caps.glGetPathCommandsNV, caps.glGetPathCoordsNV, caps.glGetPathDashArrayNV, caps.glGetPathMetricsNV, caps.glGetPathMetricRangeNV, caps.glGetPathSpacingNV, caps.glIsPointInFillPathNV, caps.glIsPointInStrokePathNV, caps.glGetPathLengthNV, caps.glPointAlongPathNV });
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glPathCommandsNV(@NativeType("GLuint") int path, @NativeType("GLubyte const *") ByteBuffer commands, @NativeType("GLenum") int coordType, @NativeType("void const *") ByteBuffer coords) {
/*  378 */     nglPathCommandsNV(path, commands.remaining(), MemoryUtil.memAddress(commands), coords.remaining() >> GLChecks.typeToByteShift(coordType), coordType, MemoryUtil.memAddress(coords));
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glPathCommandsNV(@NativeType("GLuint") int path, @NativeType("GLubyte const *") ByteBuffer commands, @NativeType("GLenum") int coordType, @NativeType("void const *") ShortBuffer coords) {
/*  383 */     nglPathCommandsNV(path, commands.remaining(), MemoryUtil.memAddress(commands), (int)(coords.remaining() << 1L >> GLChecks.typeToByteShift(coordType)), coordType, MemoryUtil.memAddress(coords));
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glPathCommandsNV(@NativeType("GLuint") int path, @NativeType("GLubyte const *") ByteBuffer commands, @NativeType("GLenum") int coordType, @NativeType("void const *") FloatBuffer coords) {
/*  388 */     nglPathCommandsNV(path, commands.remaining(), MemoryUtil.memAddress(commands), (int)(coords.remaining() << 2L >> GLChecks.typeToByteShift(coordType)), coordType, MemoryUtil.memAddress(coords));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glPathCoordsNV(@NativeType("GLuint") int path, @NativeType("GLenum") int coordType, @NativeType("void const *") ByteBuffer coords) {
/*  398 */     nglPathCoordsNV(path, coords.remaining() >> GLChecks.typeToByteShift(coordType), coordType, MemoryUtil.memAddress(coords));
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glPathCoordsNV(@NativeType("GLuint") int path, @NativeType("GLenum") int coordType, @NativeType("void const *") ShortBuffer coords) {
/*  403 */     nglPathCoordsNV(path, (int)(coords.remaining() << 1L >> GLChecks.typeToByteShift(coordType)), coordType, MemoryUtil.memAddress(coords));
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glPathCoordsNV(@NativeType("GLuint") int path, @NativeType("GLenum") int coordType, @NativeType("void const *") FloatBuffer coords) {
/*  408 */     nglPathCoordsNV(path, (int)(coords.remaining() << 2L >> GLChecks.typeToByteShift(coordType)), coordType, MemoryUtil.memAddress(coords));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glPathSubCommandsNV(@NativeType("GLuint") int path, @NativeType("GLsizei") int commandStart, @NativeType("GLsizei") int commandsToDelete, @NativeType("GLubyte const *") ByteBuffer commands, @NativeType("GLenum") int coordType, @NativeType("void const *") ByteBuffer coords) {
/*  418 */     nglPathSubCommandsNV(path, commandStart, commandsToDelete, commands.remaining(), MemoryUtil.memAddress(commands), coords.remaining() >> GLChecks.typeToByteShift(coordType), coordType, MemoryUtil.memAddress(coords));
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glPathSubCommandsNV(@NativeType("GLuint") int path, @NativeType("GLsizei") int commandStart, @NativeType("GLsizei") int commandsToDelete, @NativeType("GLubyte const *") ByteBuffer commands, @NativeType("GLenum") int coordType, @NativeType("void const *") ShortBuffer coords) {
/*  423 */     nglPathSubCommandsNV(path, commandStart, commandsToDelete, commands.remaining(), MemoryUtil.memAddress(commands), (int)(coords.remaining() << 1L >> GLChecks.typeToByteShift(coordType)), coordType, MemoryUtil.memAddress(coords));
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glPathSubCommandsNV(@NativeType("GLuint") int path, @NativeType("GLsizei") int commandStart, @NativeType("GLsizei") int commandsToDelete, @NativeType("GLubyte const *") ByteBuffer commands, @NativeType("GLenum") int coordType, @NativeType("void const *") FloatBuffer coords) {
/*  428 */     nglPathSubCommandsNV(path, commandStart, commandsToDelete, commands.remaining(), MemoryUtil.memAddress(commands), (int)(coords.remaining() << 2L >> GLChecks.typeToByteShift(coordType)), coordType, MemoryUtil.memAddress(coords));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glPathSubCoordsNV(@NativeType("GLuint") int path, @NativeType("GLsizei") int coordStart, @NativeType("GLenum") int coordType, @NativeType("void const *") ByteBuffer coords) {
/*  438 */     nglPathSubCoordsNV(path, coordStart, coords.remaining() >> GLChecks.typeToByteShift(coordType), coordType, MemoryUtil.memAddress(coords));
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glPathSubCoordsNV(@NativeType("GLuint") int path, @NativeType("GLsizei") int coordStart, @NativeType("GLenum") int coordType, @NativeType("void const *") ShortBuffer coords) {
/*  443 */     nglPathSubCoordsNV(path, coordStart, (int)(coords.remaining() << 1L >> GLChecks.typeToByteShift(coordType)), coordType, MemoryUtil.memAddress(coords));
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glPathSubCoordsNV(@NativeType("GLuint") int path, @NativeType("GLsizei") int coordStart, @NativeType("GLenum") int coordType, @NativeType("void const *") FloatBuffer coords) {
/*  448 */     nglPathSubCoordsNV(path, coordStart, (int)(coords.remaining() << 2L >> GLChecks.typeToByteShift(coordType)), coordType, MemoryUtil.memAddress(coords));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glPathStringNV(@NativeType("GLuint") int path, @NativeType("GLenum") int format, @NativeType("void const *") ByteBuffer pathString) {
/*  458 */     nglPathStringNV(path, format, pathString.remaining(), MemoryUtil.memAddress(pathString));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glPathGlyphsNV(@NativeType("GLuint") int firstPathName, @NativeType("GLenum") int fontTarget, @NativeType("void const *") ByteBuffer fontName, @NativeType("GLbitfield") int fontStyle, @NativeType("GLenum") int type, @NativeType("void const *") ByteBuffer charcodes, @NativeType("GLenum") int handleMissingGlyphs, @NativeType("GLuint") int pathParameterTemplate, @NativeType("GLfloat") float emScale) {
/*  473 */     if (Checks.CHECKS) {
/*  474 */       Checks.checkNT1(fontName);
/*      */     }
/*  476 */     nglPathGlyphsNV(firstPathName, fontTarget, MemoryUtil.memAddress(fontName), fontStyle, charcodes.remaining() / charcodeTypeToBytes(type), type, MemoryUtil.memAddress(charcodes), handleMissingGlyphs, pathParameterTemplate, emScale);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glPathGlyphRangeNV(@NativeType("GLuint") int firstPathName, @NativeType("GLenum") int fontTarget, @NativeType("void const *") ByteBuffer fontName, @NativeType("GLbitfield") int fontStyle, @NativeType("GLuint") int firstGlyph, @NativeType("GLsizei") int numGlyphs, @NativeType("GLenum") int handleMissingGlyphs, @NativeType("GLuint") int pathParameterTemplate, @NativeType("GLfloat") float emScale) {
/*  490 */     if (Checks.CHECKS) {
/*  491 */       Checks.checkNT1(fontName);
/*      */     }
/*  493 */     nglPathGlyphRangeNV(firstPathName, fontTarget, MemoryUtil.memAddress(fontName), fontStyle, firstGlyph, numGlyphs, handleMissingGlyphs, pathParameterTemplate, emScale);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("GLenum")
/*      */   public static int glPathGlyphIndexArrayNV(@NativeType("GLuint") int firstPathName, @NativeType("GLenum") int fontTarget, @NativeType("void const *") ByteBuffer fontName, @NativeType("GLbitfield") int fontStyle, @NativeType("GLuint") int firstGlyphIndex, @NativeType("GLsizei") int numGlyphs, @NativeType("GLuint") int pathParameterTemplate, @NativeType("GLfloat") float emScale) {
/*  507 */     if (Checks.CHECKS) {
/*  508 */       Checks.checkNT1(fontName);
/*      */     }
/*  510 */     return nglPathGlyphIndexArrayNV(firstPathName, fontTarget, MemoryUtil.memAddress(fontName), fontStyle, firstGlyphIndex, numGlyphs, pathParameterTemplate, emScale);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("GLenum")
/*      */   public static int glPathMemoryGlyphIndexArrayNV(@NativeType("GLuint") int firstPathName, @NativeType("GLenum") int fontTarget, @NativeType("void const *") ByteBuffer fontData, @NativeType("GLsizei") int faceIndex, @NativeType("GLuint") int firstGlyphIndex, @NativeType("GLsizei") int numGlyphs, @NativeType("GLuint") int pathParameterTemplate, @NativeType("GLfloat") float emScale) {
/*  521 */     return nglPathMemoryGlyphIndexArrayNV(firstPathName, fontTarget, fontData.remaining(), MemoryUtil.memAddress(fontData), faceIndex, firstGlyphIndex, numGlyphs, pathParameterTemplate, emScale);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glWeightPathsNV(@NativeType("GLuint") int resultPath, @NativeType("GLuint const *") IntBuffer paths, @NativeType("GLfloat const *") FloatBuffer weights) {
/*  533 */     if (Checks.CHECKS) {
/*  534 */       Checks.check(weights, paths.remaining());
/*      */     }
/*  536 */     nglWeightPathsNV(resultPath, paths.remaining(), MemoryUtil.memAddress(paths), MemoryUtil.memAddress(weights));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glTransformPathNV(@NativeType("GLuint") int resultPath, @NativeType("GLuint") int srcPath, @NativeType("GLenum") int transformType, @NativeType("GLfloat const *") FloatBuffer transformValues) {
/*  550 */     if (Checks.CHECKS) {
/*  551 */       Checks.check(transformValues, transformTypeToElements(transformType));
/*      */     }
/*  553 */     nglTransformPathNV(resultPath, srcPath, transformType, MemoryUtil.memAddress(transformValues));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glPathParameterivNV(@NativeType("GLuint") int path, @NativeType("GLenum") int pname, @NativeType("GLint const *") IntBuffer value) {
/*  563 */     if (Checks.CHECKS) {
/*  564 */       Checks.check(value, 1);
/*      */     }
/*  566 */     nglPathParameterivNV(path, pname, MemoryUtil.memAddress(value));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glPathParameterfvNV(@NativeType("GLuint") int path, @NativeType("GLenum") int pname, @NativeType("GLfloat const *") FloatBuffer value) {
/*  581 */     if (Checks.CHECKS) {
/*  582 */       Checks.check(value, 1);
/*      */     }
/*  584 */     nglPathParameterfvNV(path, pname, MemoryUtil.memAddress(value));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glPathDashArrayNV(@NativeType("GLuint") int path, @NativeType("GLfloat const *") FloatBuffer dashArray) {
/*  597 */     nglPathDashArrayNV(path, dashArray.remaining(), MemoryUtil.memAddress(dashArray));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glStencilFillPathInstancedNV(@NativeType("GLenum") int pathNameType, @NativeType("void const *") ByteBuffer paths, @NativeType("GLuint") int pathBase, @NativeType("GLenum") int fillMode, @NativeType("GLuint") int mask, @NativeType("GLenum") int transformType, @NativeType("GLfloat const *") FloatBuffer transformValues) {
/*  642 */     int numPaths = paths.remaining() / pathNameTypeToBytes(pathNameType);
/*  643 */     if (Checks.CHECKS) {
/*  644 */       Checks.check(transformValues, numPaths * transformTypeToElements(transformType));
/*      */     }
/*  646 */     nglStencilFillPathInstancedNV(numPaths, pathNameType, MemoryUtil.memAddress(paths), pathBase, fillMode, mask, transformType, MemoryUtil.memAddress(transformValues));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glStencilStrokePathInstancedNV(@NativeType("GLenum") int pathNameType, @NativeType("void const *") ByteBuffer paths, @NativeType("GLuint") int pathBase, @NativeType("GLint") int reference, @NativeType("GLuint") int mask, @NativeType("GLenum") int transformType, @NativeType("GLfloat const *") FloatBuffer transformValues) {
/*  659 */     int numPaths = paths.remaining() / pathNameTypeToBytes(pathNameType);
/*  660 */     if (Checks.CHECKS) {
/*  661 */       Checks.check(transformValues, numPaths * transformTypeToElements(transformType));
/*      */     }
/*  663 */     nglStencilStrokePathInstancedNV(numPaths, pathNameType, MemoryUtil.memAddress(paths), pathBase, reference, mask, transformType, MemoryUtil.memAddress(transformValues));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glPathColorGenNV(@NativeType("GLenum") int color, @NativeType("GLenum") int genMode, @NativeType("GLenum") int colorFormat, @NativeType("GLfloat const *") FloatBuffer coeffs) {
/*  681 */     if (Checks.CHECKS) {
/*  682 */       Checks.check(coeffs, genModeToElements(genMode) * colorFormatToComponents(colorFormat));
/*      */     }
/*  684 */     nglPathColorGenNV(color, genMode, colorFormat, MemoryUtil.memAddress(coeffs));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glPathTexGenNV(@NativeType("GLenum") int texCoordSet, @NativeType("GLenum") int genMode, @NativeType("GLint") int components, @NativeType("GLfloat const *") FloatBuffer coeffs) {
/*  692 */     if (Checks.CHECKS) {
/*  693 */       Checks.check(coeffs, genModeToElements(genMode) * components);
/*      */     }
/*  695 */     nglPathTexGenNV(texCoordSet, genMode, components, MemoryUtil.memAddress(coeffs));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glCoverFillPathInstancedNV(@NativeType("GLenum") int pathNameType, @NativeType("void const *") ByteBuffer paths, @NativeType("GLuint") int pathBase, @NativeType("GLenum") int coverMode, @NativeType("GLenum") int transformType, @NativeType("GLfloat const *") FloatBuffer transformValues) {
/*  723 */     int numPaths = paths.remaining() / pathNameTypeToBytes(pathNameType);
/*  724 */     if (Checks.CHECKS) {
/*  725 */       Checks.check(transformValues, numPaths * transformTypeToElements(transformType));
/*      */     }
/*  727 */     nglCoverFillPathInstancedNV(numPaths, pathNameType, MemoryUtil.memAddress(paths), pathBase, coverMode, transformType, MemoryUtil.memAddress(transformValues));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glCoverStrokePathInstancedNV(@NativeType("GLenum") int pathNameType, @NativeType("void const *") ByteBuffer paths, @NativeType("GLuint") int pathBase, @NativeType("GLenum") int coverMode, @NativeType("GLenum") int transformType, @NativeType("GLfloat const *") FloatBuffer transformValues) {
/*  741 */     int numPaths = paths.remaining() / pathNameTypeToBytes(pathNameType);
/*  742 */     if (Checks.CHECKS) {
/*  743 */       Checks.check(transformValues, numPaths * transformTypeToElements(transformType));
/*      */     }
/*  745 */     nglCoverStrokePathInstancedNV(numPaths, pathNameType, MemoryUtil.memAddress(paths), pathBase, coverMode, transformType, MemoryUtil.memAddress(transformValues));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glStencilThenCoverFillPathInstancedNV(@NativeType("GLenum") int pathNameType, @NativeType("void const *") ByteBuffer paths, @NativeType("GLuint") int pathBase, @NativeType("GLenum") int fillMode, @NativeType("GLuint") int mask, @NativeType("GLenum") int coverMode, @NativeType("GLenum") int transformType, @NativeType("GLfloat const *") FloatBuffer transformValues) {
/*  773 */     int numPaths = paths.remaining() / pathNameTypeToBytes(pathNameType);
/*  774 */     if (Checks.CHECKS) {
/*  775 */       Checks.check(transformValues, numPaths * transformTypeToElements(transformType));
/*      */     }
/*  777 */     nglStencilThenCoverFillPathInstancedNV(numPaths, pathNameType, MemoryUtil.memAddress(paths), pathBase, fillMode, mask, coverMode, transformType, MemoryUtil.memAddress(transformValues));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glStencilThenCoverStrokePathInstancedNV(@NativeType("GLenum") int pathNameType, @NativeType("void const *") ByteBuffer paths, @NativeType("GLuint") int pathBase, @NativeType("GLint") int reference, @NativeType("GLuint") int mask, @NativeType("GLenum") int coverMode, @NativeType("GLenum") int transformType, @NativeType("GLfloat const *") FloatBuffer transformValues) {
/*  791 */     int numPaths = paths.remaining() / pathNameTypeToBytes(pathNameType);
/*  792 */     if (Checks.CHECKS) {
/*  793 */       Checks.check(transformValues, numPaths * transformTypeToElements(transformType));
/*      */     }
/*  795 */     nglStencilThenCoverStrokePathInstancedNV(numPaths, pathNameType, MemoryUtil.memAddress(paths), pathBase, reference, mask, coverMode, transformType, MemoryUtil.memAddress(transformValues));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("GLenum")
/*      */   public static int glPathGlyphIndexRangeNV(@NativeType("GLenum") int fontTarget, @NativeType("void const *") ByteBuffer fontName, @NativeType("GLbitfield") int fontStyle, @NativeType("GLuint") int pathParameterTemplate, @NativeType("GLfloat") float emScale, @NativeType("GLuint") int baseAndCount) {
/*  809 */     if (Checks.CHECKS) {
/*  810 */       Checks.checkNT1(fontName);
/*      */     }
/*  812 */     return nglPathGlyphIndexRangeNV(fontTarget, MemoryUtil.memAddress(fontName), fontStyle, pathParameterTemplate, emScale, baseAndCount);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glProgramPathFragmentInputGenNV(@NativeType("GLuint") int program, @NativeType("GLint") int location, @NativeType("GLenum") int genMode, @NativeType("GLint") int components, @NativeType("GLfloat const *") FloatBuffer coeffs) {
/*  820 */     if (Checks.CHECKS) {
/*  821 */       Checks.check(coeffs, genModeToElements(genMode) * components);
/*      */     }
/*  823 */     nglProgramPathFragmentInputGenNV(program, location, genMode, components, MemoryUtil.memAddress(coeffs));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glGetPathParameterivNV(@NativeType("GLuint") int path, @NativeType("GLenum") int pname, @NativeType("GLint *") IntBuffer value) {
/*  833 */     if (Checks.CHECKS) {
/*  834 */       Checks.check(value, 1);
/*      */     }
/*  836 */     nglGetPathParameterivNV(path, pname, MemoryUtil.memAddress(value));
/*      */   }
/*      */ 
/*      */   
/*      */   @NativeType("void")
/*      */   public static int glGetPathParameteriNV(@NativeType("GLuint") int path, @NativeType("GLenum") int pname) {
/*  842 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*      */     try {
/*  844 */       IntBuffer value = stack.callocInt(1);
/*  845 */       nglGetPathParameterivNV(path, pname, MemoryUtil.memAddress(value));
/*  846 */       return value.get(0);
/*      */     } finally {
/*  848 */       stack.setPointer(stackPointer);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glGetPathParameterfvNV(@NativeType("GLuint") int path, @NativeType("GLenum") int pname, @NativeType("GLfloat *") FloatBuffer value) {
/*  859 */     if (Checks.CHECKS) {
/*  860 */       Checks.check(value, 1);
/*      */     }
/*  862 */     nglGetPathParameterfvNV(path, pname, MemoryUtil.memAddress(value));
/*      */   }
/*      */ 
/*      */   
/*      */   @NativeType("void")
/*      */   public static float glGetPathParameterfNV(@NativeType("GLuint") int path, @NativeType("GLenum") int pname) {
/*  868 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*      */     try {
/*  870 */       FloatBuffer value = stack.callocFloat(1);
/*  871 */       nglGetPathParameterfvNV(path, pname, MemoryUtil.memAddress(value));
/*  872 */       return value.get(0);
/*      */     } finally {
/*  874 */       stack.setPointer(stackPointer);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glGetPathCommandsNV(@NativeType("GLuint") int path, @NativeType("GLubyte *") ByteBuffer commands) {
/*  883 */     if (Checks.CHECKS && 
/*  884 */       Checks.DEBUG) {
/*  885 */       Checks.check(commands, glGetPathParameteriNV(path, 37021));
/*      */     }
/*      */     
/*  888 */     nglGetPathCommandsNV(path, MemoryUtil.memAddress(commands));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glGetPathCoordsNV(@NativeType("GLuint") int path, @NativeType("GLfloat *") FloatBuffer coords) {
/*  896 */     if (Checks.CHECKS && 
/*  897 */       Checks.DEBUG) {
/*  898 */       Checks.check(coords, glGetPathParameteriNV(path, 37022));
/*      */     }
/*      */     
/*  901 */     nglGetPathCoordsNV(path, MemoryUtil.memAddress(coords));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glGetPathDashArrayNV(@NativeType("GLuint") int path, @NativeType("GLfloat *") FloatBuffer dashArray) {
/*  909 */     if (Checks.CHECKS && 
/*  910 */       Checks.DEBUG) {
/*  911 */       Checks.check(dashArray, glGetPathParameteriNV(path, 37023));
/*      */     }
/*      */     
/*  914 */     nglGetPathDashArrayNV(path, MemoryUtil.memAddress(dashArray));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glGetPathMetricsNV(@NativeType("GLbitfield") int metricQueryMask, @NativeType("GLenum") int pathNameType, @NativeType("void const *") ByteBuffer paths, @NativeType("GLuint") int pathBase, @NativeType("GLsizei") int stride, @NativeType("GLfloat *") FloatBuffer metrics) {
/*  927 */     int numPaths = paths.remaining() / pathNameTypeToBytes(pathNameType);
/*  928 */     if (Checks.CHECKS) {
/*  929 */       Checks.check(metrics, numPaths * ((stride == 0) ? Integer.bitCount(metricQueryMask) : (stride >> 2)));
/*      */     }
/*  931 */     nglGetPathMetricsNV(metricQueryMask, numPaths, pathNameType, MemoryUtil.memAddress(paths), pathBase, stride, MemoryUtil.memAddress(metrics));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glGetPathMetricRangeNV(@NativeType("GLbitfield") int metricQueryMask, @NativeType("GLuint") int firstPathName, @NativeType("GLsizei") int numPaths, @NativeType("GLsizei") int stride, @NativeType("GLfloat *") FloatBuffer metrics) {
/*  941 */     if (Checks.CHECKS) {
/*  942 */       Checks.check(metrics, numPaths * ((stride == 0) ? Integer.bitCount(metricQueryMask) : (stride >> 2)));
/*      */     }
/*  944 */     nglGetPathMetricRangeNV(metricQueryMask, firstPathName, numPaths, stride, MemoryUtil.memAddress(metrics));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glGetPathSpacingNV(@NativeType("GLenum") int pathListMode, @NativeType("GLenum") int pathNameType, @NativeType("void const *") ByteBuffer paths, @NativeType("GLuint") int pathBase, @NativeType("GLfloat") float advanceScale, @NativeType("GLfloat") float kerningScale, @NativeType("GLenum") int transformType, @NativeType("GLfloat *") FloatBuffer returnedSpacing) {
/*  958 */     int numPaths = paths.remaining() / pathNameTypeToBytes(pathNameType);
/*  959 */     if (Checks.CHECKS) {
/*  960 */       Checks.check(returnedSpacing, (numPaths - 1) * ((transformType == 37006) ? 1 : 2));
/*      */     }
/*  962 */     nglGetPathSpacingNV(pathListMode, numPaths, pathNameType, MemoryUtil.memAddress(paths), pathBase, advanceScale, kerningScale, transformType, MemoryUtil.memAddress(returnedSpacing));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glGetPathColorGenivNV(@NativeType("GLenum") int color, @NativeType("GLenum") int pname, @NativeType("GLint *") IntBuffer value) {
/*  975 */     if (Checks.CHECKS) {
/*  976 */       Checks.check(value, 1);
/*      */     }
/*  978 */     nglGetPathColorGenivNV(color, pname, MemoryUtil.memAddress(value));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("void")
/*      */   public static int glGetPathColorGeniNV(@NativeType("GLenum") int color, @NativeType("GLenum") int pname) {
/*  987 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*      */     try {
/*  989 */       IntBuffer value = stack.callocInt(1);
/*  990 */       nglGetPathColorGenivNV(color, pname, MemoryUtil.memAddress(value));
/*  991 */       return value.get(0);
/*      */     } finally {
/*  993 */       stack.setPointer(stackPointer);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glGetPathColorGenfvNV(@NativeType("GLenum") int color, @NativeType("GLenum") int pname, @NativeType("GLfloat *") FloatBuffer value) {
/* 1007 */     if (Checks.CHECKS) {
/* 1008 */       Checks.check(value, 1);
/*      */     }
/* 1010 */     nglGetPathColorGenfvNV(color, pname, MemoryUtil.memAddress(value));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("void")
/*      */   public static float glGetPathColorGenfNV(@NativeType("GLenum") int color, @NativeType("GLenum") int pname) {
/* 1019 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*      */     try {
/* 1021 */       FloatBuffer value = stack.callocFloat(1);
/* 1022 */       nglGetPathColorGenfvNV(color, pname, MemoryUtil.memAddress(value));
/* 1023 */       return value.get(0);
/*      */     } finally {
/* 1025 */       stack.setPointer(stackPointer);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glGetPathTexGenivNV(@NativeType("GLenum") int texCoordSet, @NativeType("GLenum") int pname, @NativeType("GLint *") IntBuffer value) {
/* 1036 */     if (Checks.CHECKS) {
/* 1037 */       Checks.check(value, 1);
/*      */     }
/* 1039 */     nglGetPathTexGenivNV(texCoordSet, pname, MemoryUtil.memAddress(value));
/*      */   }
/*      */ 
/*      */   
/*      */   @NativeType("void")
/*      */   public static int glGetPathTexGeniNV(@NativeType("GLenum") int texCoordSet, @NativeType("GLenum") int pname) {
/* 1045 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*      */     try {
/* 1047 */       IntBuffer value = stack.callocInt(1);
/* 1048 */       nglGetPathTexGenivNV(texCoordSet, pname, MemoryUtil.memAddress(value));
/* 1049 */       return value.get(0);
/*      */     } finally {
/* 1051 */       stack.setPointer(stackPointer);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glGetPathTexGenfvNV(@NativeType("GLenum") int texCoordSet, @NativeType("GLenum") int pname, @NativeType("GLfloat *") FloatBuffer value) {
/* 1062 */     if (Checks.CHECKS) {
/* 1063 */       Checks.check(value, 1);
/*      */     }
/* 1065 */     nglGetPathTexGenfvNV(texCoordSet, pname, MemoryUtil.memAddress(value));
/*      */   }
/*      */ 
/*      */   
/*      */   @NativeType("void")
/*      */   public static float glGetPathTexGenfNV(@NativeType("GLenum") int texCoordSet, @NativeType("GLenum") int pname) {
/* 1071 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*      */     try {
/* 1073 */       FloatBuffer value = stack.callocFloat(1);
/* 1074 */       nglGetPathTexGenfvNV(texCoordSet, pname, MemoryUtil.memAddress(value));
/* 1075 */       return value.get(0);
/*      */     } finally {
/* 1077 */       stack.setPointer(stackPointer);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("GLboolean")
/*      */   public static boolean glPointAlongPathNV(@NativeType("GLuint") int path, @NativeType("GLsizei") int startSegment, @NativeType("GLsizei") int numSegments, @NativeType("GLfloat") float distance, @Nullable @NativeType("GLfloat *") FloatBuffer x, @Nullable @NativeType("GLfloat *") FloatBuffer y, @Nullable @NativeType("GLfloat *") FloatBuffer tangentX, @Nullable @NativeType("GLfloat *") FloatBuffer tangentY) {
/* 1102 */     if (Checks.CHECKS) {
/* 1103 */       Checks.checkSafe(x, 1);
/* 1104 */       Checks.checkSafe(y, 1);
/* 1105 */       Checks.checkSafe(tangentX, 1);
/* 1106 */       Checks.checkSafe(tangentY, 1);
/*      */     } 
/* 1108 */     return nglPointAlongPathNV(path, startSegment, numSegments, distance, MemoryUtil.memAddressSafe(x), MemoryUtil.memAddressSafe(y), MemoryUtil.memAddressSafe(tangentX), MemoryUtil.memAddressSafe(tangentY));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glMatrixLoad3x2fNV(@NativeType("GLenum") int matrixMode, @NativeType("GLfloat const *") FloatBuffer m) {
/* 1118 */     if (Checks.CHECKS) {
/* 1119 */       Checks.check(m, 6);
/*      */     }
/* 1121 */     nglMatrixLoad3x2fNV(matrixMode, MemoryUtil.memAddress(m));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glMatrixLoad3x3fNV(@NativeType("GLenum") int matrixMode, @NativeType("GLfloat const *") FloatBuffer m) {
/* 1131 */     if (Checks.CHECKS) {
/* 1132 */       Checks.check(m, 9);
/*      */     }
/* 1134 */     nglMatrixLoad3x3fNV(matrixMode, MemoryUtil.memAddress(m));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glMatrixLoadTranspose3x3fNV(@NativeType("GLenum") int matrixMode, @NativeType("GLfloat const *") FloatBuffer m) {
/* 1144 */     if (Checks.CHECKS) {
/* 1145 */       Checks.check(m, 9);
/*      */     }
/* 1147 */     nglMatrixLoadTranspose3x3fNV(matrixMode, MemoryUtil.memAddress(m));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glMatrixMult3x2fNV(@NativeType("GLenum") int matrixMode, @NativeType("GLfloat const *") FloatBuffer m) {
/* 1157 */     if (Checks.CHECKS) {
/* 1158 */       Checks.check(m, 6);
/*      */     }
/* 1160 */     nglMatrixMult3x2fNV(matrixMode, MemoryUtil.memAddress(m));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glMatrixMult3x3fNV(@NativeType("GLenum") int matrixMode, @NativeType("GLfloat const *") FloatBuffer m) {
/* 1170 */     if (Checks.CHECKS) {
/* 1171 */       Checks.check(m, 9);
/*      */     }
/* 1173 */     nglMatrixMult3x3fNV(matrixMode, MemoryUtil.memAddress(m));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glMatrixMultTranspose3x3fNV(@NativeType("GLenum") int matrixMode, @NativeType("GLfloat const *") FloatBuffer m) {
/* 1183 */     if (Checks.CHECKS) {
/* 1184 */       Checks.check(m, 9);
/*      */     }
/* 1186 */     nglMatrixMultTranspose3x3fNV(matrixMode, MemoryUtil.memAddress(m));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glGetProgramResourcefvNV(@NativeType("GLuint") int program, @NativeType("GLenum") int programInterface, @NativeType("GLuint") int index, @NativeType("GLenum const *") IntBuffer props, @Nullable @NativeType("GLsizei *") IntBuffer length, @NativeType("GLfloat *") FloatBuffer params) {
/* 1194 */     if (Checks.CHECKS) {
/* 1195 */       Checks.checkSafe(length, 1);
/*      */     }
/* 1197 */     nglGetProgramResourcefvNV(program, programInterface, index, props.remaining(), MemoryUtil.memAddress(props), params.remaining(), MemoryUtil.memAddressSafe(length), MemoryUtil.memAddress(params));
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glPathCommandsNV(@NativeType("GLuint") int path, @NativeType("GLubyte const *") ByteBuffer commands, @NativeType("GLenum") int coordType, @NativeType("void const *") short[] coords) {
/* 1202 */     long __functionAddress = (GL.getICD()).glPathCommandsNV;
/* 1203 */     if (Checks.CHECKS) {
/* 1204 */       Checks.check(__functionAddress);
/*      */     }
/* 1206 */     JNI.callPPV(path, commands.remaining(), MemoryUtil.memAddress(commands), coords.length, coordType, coords, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glPathCommandsNV(@NativeType("GLuint") int path, @NativeType("GLubyte const *") ByteBuffer commands, @NativeType("GLenum") int coordType, @NativeType("void const *") float[] coords) {
/* 1211 */     long __functionAddress = (GL.getICD()).glPathCommandsNV;
/* 1212 */     if (Checks.CHECKS) {
/* 1213 */       Checks.check(__functionAddress);
/*      */     }
/* 1215 */     JNI.callPPV(path, commands.remaining(), MemoryUtil.memAddress(commands), coords.length, coordType, coords, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glPathCoordsNV(@NativeType("GLuint") int path, @NativeType("GLenum") int coordType, @NativeType("void const *") short[] coords) {
/* 1220 */     long __functionAddress = (GL.getICD()).glPathCoordsNV;
/* 1221 */     if (Checks.CHECKS) {
/* 1222 */       Checks.check(__functionAddress);
/*      */     }
/* 1224 */     JNI.callPV(path, coords.length, coordType, coords, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glPathCoordsNV(@NativeType("GLuint") int path, @NativeType("GLenum") int coordType, @NativeType("void const *") float[] coords) {
/* 1229 */     long __functionAddress = (GL.getICD()).glPathCoordsNV;
/* 1230 */     if (Checks.CHECKS) {
/* 1231 */       Checks.check(__functionAddress);
/*      */     }
/* 1233 */     JNI.callPV(path, coords.length, coordType, coords, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glPathSubCommandsNV(@NativeType("GLuint") int path, @NativeType("GLsizei") int commandStart, @NativeType("GLsizei") int commandsToDelete, @NativeType("GLubyte const *") ByteBuffer commands, @NativeType("GLenum") int coordType, @NativeType("void const *") short[] coords) {
/* 1238 */     long __functionAddress = (GL.getICD()).glPathSubCommandsNV;
/* 1239 */     if (Checks.CHECKS) {
/* 1240 */       Checks.check(__functionAddress);
/*      */     }
/* 1242 */     JNI.callPPV(path, commandStart, commandsToDelete, commands.remaining(), MemoryUtil.memAddress(commands), coords.length, coordType, coords, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glPathSubCommandsNV(@NativeType("GLuint") int path, @NativeType("GLsizei") int commandStart, @NativeType("GLsizei") int commandsToDelete, @NativeType("GLubyte const *") ByteBuffer commands, @NativeType("GLenum") int coordType, @NativeType("void const *") float[] coords) {
/* 1247 */     long __functionAddress = (GL.getICD()).glPathSubCommandsNV;
/* 1248 */     if (Checks.CHECKS) {
/* 1249 */       Checks.check(__functionAddress);
/*      */     }
/* 1251 */     JNI.callPPV(path, commandStart, commandsToDelete, commands.remaining(), MemoryUtil.memAddress(commands), coords.length, coordType, coords, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glPathSubCoordsNV(@NativeType("GLuint") int path, @NativeType("GLsizei") int coordStart, @NativeType("GLenum") int coordType, @NativeType("void const *") short[] coords) {
/* 1256 */     long __functionAddress = (GL.getICD()).glPathSubCoordsNV;
/* 1257 */     if (Checks.CHECKS) {
/* 1258 */       Checks.check(__functionAddress);
/*      */     }
/* 1260 */     JNI.callPV(path, coordStart, coords.length, coordType, coords, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glPathSubCoordsNV(@NativeType("GLuint") int path, @NativeType("GLsizei") int coordStart, @NativeType("GLenum") int coordType, @NativeType("void const *") float[] coords) {
/* 1265 */     long __functionAddress = (GL.getICD()).glPathSubCoordsNV;
/* 1266 */     if (Checks.CHECKS) {
/* 1267 */       Checks.check(__functionAddress);
/*      */     }
/* 1269 */     JNI.callPV(path, coordStart, coords.length, coordType, coords, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glWeightPathsNV(@NativeType("GLuint") int resultPath, @NativeType("GLuint const *") int[] paths, @NativeType("GLfloat const *") float[] weights) {
/* 1274 */     long __functionAddress = (GL.getICD()).glWeightPathsNV;
/* 1275 */     if (Checks.CHECKS) {
/* 1276 */       Checks.check(__functionAddress);
/* 1277 */       Checks.check(weights, paths.length);
/*      */     } 
/* 1279 */     JNI.callPPV(resultPath, paths.length, paths, weights, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glTransformPathNV(@NativeType("GLuint") int resultPath, @NativeType("GLuint") int srcPath, @NativeType("GLenum") int transformType, @NativeType("GLfloat const *") float[] transformValues) {
/* 1284 */     long __functionAddress = (GL.getICD()).glTransformPathNV;
/* 1285 */     if (Checks.CHECKS) {
/* 1286 */       Checks.check(__functionAddress);
/* 1287 */       Checks.check(transformValues, transformTypeToElements(transformType));
/*      */     } 
/* 1289 */     JNI.callPV(resultPath, srcPath, transformType, transformValues, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glPathParameterivNV(@NativeType("GLuint") int path, @NativeType("GLenum") int pname, @NativeType("GLint const *") int[] value) {
/* 1294 */     long __functionAddress = (GL.getICD()).glPathParameterivNV;
/* 1295 */     if (Checks.CHECKS) {
/* 1296 */       Checks.check(__functionAddress);
/* 1297 */       Checks.check(value, 1);
/*      */     } 
/* 1299 */     JNI.callPV(path, pname, value, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glPathParameterfvNV(@NativeType("GLuint") int path, @NativeType("GLenum") int pname, @NativeType("GLfloat const *") float[] value) {
/* 1304 */     long __functionAddress = (GL.getICD()).glPathParameterfvNV;
/* 1305 */     if (Checks.CHECKS) {
/* 1306 */       Checks.check(__functionAddress);
/* 1307 */       Checks.check(value, 1);
/*      */     } 
/* 1309 */     JNI.callPV(path, pname, value, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glPathDashArrayNV(@NativeType("GLuint") int path, @NativeType("GLfloat const *") float[] dashArray) {
/* 1314 */     long __functionAddress = (GL.getICD()).glPathDashArrayNV;
/* 1315 */     if (Checks.CHECKS) {
/* 1316 */       Checks.check(__functionAddress);
/*      */     }
/* 1318 */     JNI.callPV(path, dashArray.length, dashArray, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glStencilFillPathInstancedNV(@NativeType("GLenum") int pathNameType, @NativeType("void const *") ByteBuffer paths, @NativeType("GLuint") int pathBase, @NativeType("GLenum") int fillMode, @NativeType("GLuint") int mask, @NativeType("GLenum") int transformType, @NativeType("GLfloat const *") float[] transformValues) {
/* 1323 */     long __functionAddress = (GL.getICD()).glStencilFillPathInstancedNV;
/* 1324 */     int numPaths = paths.remaining() / pathNameTypeToBytes(pathNameType);
/* 1325 */     if (Checks.CHECKS) {
/* 1326 */       Checks.check(__functionAddress);
/* 1327 */       Checks.check(transformValues, numPaths * transformTypeToElements(transformType));
/*      */     } 
/* 1329 */     JNI.callPPV(numPaths, pathNameType, MemoryUtil.memAddress(paths), pathBase, fillMode, mask, transformType, transformValues, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glStencilStrokePathInstancedNV(@NativeType("GLenum") int pathNameType, @NativeType("void const *") ByteBuffer paths, @NativeType("GLuint") int pathBase, @NativeType("GLint") int reference, @NativeType("GLuint") int mask, @NativeType("GLenum") int transformType, @NativeType("GLfloat const *") float[] transformValues) {
/* 1334 */     long __functionAddress = (GL.getICD()).glStencilStrokePathInstancedNV;
/* 1335 */     int numPaths = paths.remaining() / pathNameTypeToBytes(pathNameType);
/* 1336 */     if (Checks.CHECKS) {
/* 1337 */       Checks.check(__functionAddress);
/* 1338 */       Checks.check(transformValues, numPaths * transformTypeToElements(transformType));
/*      */     } 
/* 1340 */     JNI.callPPV(numPaths, pathNameType, MemoryUtil.memAddress(paths), pathBase, reference, mask, transformType, transformValues, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glPathColorGenNV(@NativeType("GLenum") int color, @NativeType("GLenum") int genMode, @NativeType("GLenum") int colorFormat, @NativeType("GLfloat const *") float[] coeffs) {
/* 1345 */     long __functionAddress = (GL.getICD()).glPathColorGenNV;
/* 1346 */     if (Checks.CHECKS) {
/* 1347 */       Checks.check(__functionAddress);
/* 1348 */       Checks.check(coeffs, genModeToElements(genMode) * colorFormatToComponents(colorFormat));
/*      */     } 
/* 1350 */     JNI.callPV(color, genMode, colorFormat, coeffs, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glPathTexGenNV(@NativeType("GLenum") int texCoordSet, @NativeType("GLenum") int genMode, @NativeType("GLint") int components, @NativeType("GLfloat const *") float[] coeffs) {
/* 1355 */     long __functionAddress = (GL.getICD()).glPathTexGenNV;
/* 1356 */     if (Checks.CHECKS) {
/* 1357 */       Checks.check(__functionAddress);
/* 1358 */       Checks.check(coeffs, genModeToElements(genMode) * components);
/*      */     } 
/* 1360 */     JNI.callPV(texCoordSet, genMode, components, coeffs, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glCoverFillPathInstancedNV(@NativeType("GLenum") int pathNameType, @NativeType("void const *") ByteBuffer paths, @NativeType("GLuint") int pathBase, @NativeType("GLenum") int coverMode, @NativeType("GLenum") int transformType, @NativeType("GLfloat const *") float[] transformValues) {
/* 1365 */     long __functionAddress = (GL.getICD()).glCoverFillPathInstancedNV;
/* 1366 */     int numPaths = paths.remaining() / pathNameTypeToBytes(pathNameType);
/* 1367 */     if (Checks.CHECKS) {
/* 1368 */       Checks.check(__functionAddress);
/* 1369 */       Checks.check(transformValues, numPaths * transformTypeToElements(transformType));
/*      */     } 
/* 1371 */     JNI.callPPV(numPaths, pathNameType, MemoryUtil.memAddress(paths), pathBase, coverMode, transformType, transformValues, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glCoverStrokePathInstancedNV(@NativeType("GLenum") int pathNameType, @NativeType("void const *") ByteBuffer paths, @NativeType("GLuint") int pathBase, @NativeType("GLenum") int coverMode, @NativeType("GLenum") int transformType, @NativeType("GLfloat const *") float[] transformValues) {
/* 1376 */     long __functionAddress = (GL.getICD()).glCoverStrokePathInstancedNV;
/* 1377 */     int numPaths = paths.remaining() / pathNameTypeToBytes(pathNameType);
/* 1378 */     if (Checks.CHECKS) {
/* 1379 */       Checks.check(__functionAddress);
/* 1380 */       Checks.check(transformValues, numPaths * transformTypeToElements(transformType));
/*      */     } 
/* 1382 */     JNI.callPPV(numPaths, pathNameType, MemoryUtil.memAddress(paths), pathBase, coverMode, transformType, transformValues, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glStencilThenCoverFillPathInstancedNV(@NativeType("GLenum") int pathNameType, @NativeType("void const *") ByteBuffer paths, @NativeType("GLuint") int pathBase, @NativeType("GLenum") int fillMode, @NativeType("GLuint") int mask, @NativeType("GLenum") int coverMode, @NativeType("GLenum") int transformType, @NativeType("GLfloat const *") float[] transformValues) {
/* 1387 */     long __functionAddress = (GL.getICD()).glStencilThenCoverFillPathInstancedNV;
/* 1388 */     int numPaths = paths.remaining() / pathNameTypeToBytes(pathNameType);
/* 1389 */     if (Checks.CHECKS) {
/* 1390 */       Checks.check(__functionAddress);
/* 1391 */       Checks.check(transformValues, numPaths * transformTypeToElements(transformType));
/*      */     } 
/* 1393 */     JNI.callPPV(numPaths, pathNameType, MemoryUtil.memAddress(paths), pathBase, fillMode, mask, coverMode, transformType, transformValues, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glStencilThenCoverStrokePathInstancedNV(@NativeType("GLenum") int pathNameType, @NativeType("void const *") ByteBuffer paths, @NativeType("GLuint") int pathBase, @NativeType("GLint") int reference, @NativeType("GLuint") int mask, @NativeType("GLenum") int coverMode, @NativeType("GLenum") int transformType, @NativeType("GLfloat const *") float[] transformValues) {
/* 1398 */     long __functionAddress = (GL.getICD()).glStencilThenCoverStrokePathInstancedNV;
/* 1399 */     int numPaths = paths.remaining() / pathNameTypeToBytes(pathNameType);
/* 1400 */     if (Checks.CHECKS) {
/* 1401 */       Checks.check(__functionAddress);
/* 1402 */       Checks.check(transformValues, numPaths * transformTypeToElements(transformType));
/*      */     } 
/* 1404 */     JNI.callPPV(numPaths, pathNameType, MemoryUtil.memAddress(paths), pathBase, reference, mask, coverMode, transformType, transformValues, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glProgramPathFragmentInputGenNV(@NativeType("GLuint") int program, @NativeType("GLint") int location, @NativeType("GLenum") int genMode, @NativeType("GLint") int components, @NativeType("GLfloat const *") float[] coeffs) {
/* 1409 */     long __functionAddress = (GL.getICD()).glProgramPathFragmentInputGenNV;
/* 1410 */     if (Checks.CHECKS) {
/* 1411 */       Checks.check(__functionAddress);
/* 1412 */       Checks.check(coeffs, genModeToElements(genMode) * components);
/*      */     } 
/* 1414 */     JNI.callPV(program, location, genMode, components, coeffs, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glGetPathParameterivNV(@NativeType("GLuint") int path, @NativeType("GLenum") int pname, @NativeType("GLint *") int[] value) {
/* 1419 */     long __functionAddress = (GL.getICD()).glGetPathParameterivNV;
/* 1420 */     if (Checks.CHECKS) {
/* 1421 */       Checks.check(__functionAddress);
/* 1422 */       Checks.check(value, 1);
/*      */     } 
/* 1424 */     JNI.callPV(path, pname, value, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glGetPathParameterfvNV(@NativeType("GLuint") int path, @NativeType("GLenum") int pname, @NativeType("GLfloat *") float[] value) {
/* 1429 */     long __functionAddress = (GL.getICD()).glGetPathParameterfvNV;
/* 1430 */     if (Checks.CHECKS) {
/* 1431 */       Checks.check(__functionAddress);
/* 1432 */       Checks.check(value, 1);
/*      */     } 
/* 1434 */     JNI.callPV(path, pname, value, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glGetPathCoordsNV(@NativeType("GLuint") int path, @NativeType("GLfloat *") float[] coords) {
/* 1439 */     long __functionAddress = (GL.getICD()).glGetPathCoordsNV;
/* 1440 */     if (Checks.CHECKS) {
/* 1441 */       Checks.check(__functionAddress);
/* 1442 */       if (Checks.DEBUG) {
/* 1443 */         Checks.check(coords, glGetPathParameteriNV(path, 37022));
/*      */       }
/*      */     } 
/* 1446 */     JNI.callPV(path, coords, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glGetPathDashArrayNV(@NativeType("GLuint") int path, @NativeType("GLfloat *") float[] dashArray) {
/* 1451 */     long __functionAddress = (GL.getICD()).glGetPathDashArrayNV;
/* 1452 */     if (Checks.CHECKS) {
/* 1453 */       Checks.check(__functionAddress);
/* 1454 */       if (Checks.DEBUG) {
/* 1455 */         Checks.check(dashArray, glGetPathParameteriNV(path, 37023));
/*      */       }
/*      */     } 
/* 1458 */     JNI.callPV(path, dashArray, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glGetPathMetricsNV(@NativeType("GLbitfield") int metricQueryMask, @NativeType("GLenum") int pathNameType, @NativeType("void const *") ByteBuffer paths, @NativeType("GLuint") int pathBase, @NativeType("GLsizei") int stride, @NativeType("GLfloat *") float[] metrics) {
/* 1463 */     long __functionAddress = (GL.getICD()).glGetPathMetricsNV;
/* 1464 */     int numPaths = paths.remaining() / pathNameTypeToBytes(pathNameType);
/* 1465 */     if (Checks.CHECKS) {
/* 1466 */       Checks.check(__functionAddress);
/* 1467 */       Checks.check(metrics, numPaths * ((stride == 0) ? Integer.bitCount(metricQueryMask) : (stride >> 2)));
/*      */     } 
/* 1469 */     JNI.callPPV(metricQueryMask, numPaths, pathNameType, MemoryUtil.memAddress(paths), pathBase, stride, metrics, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glGetPathMetricRangeNV(@NativeType("GLbitfield") int metricQueryMask, @NativeType("GLuint") int firstPathName, @NativeType("GLsizei") int numPaths, @NativeType("GLsizei") int stride, @NativeType("GLfloat *") float[] metrics) {
/* 1474 */     long __functionAddress = (GL.getICD()).glGetPathMetricRangeNV;
/* 1475 */     if (Checks.CHECKS) {
/* 1476 */       Checks.check(__functionAddress);
/* 1477 */       Checks.check(metrics, numPaths * ((stride == 0) ? Integer.bitCount(metricQueryMask) : (stride >> 2)));
/*      */     } 
/* 1479 */     JNI.callPV(metricQueryMask, firstPathName, numPaths, stride, metrics, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glGetPathSpacingNV(@NativeType("GLenum") int pathListMode, @NativeType("GLenum") int pathNameType, @NativeType("void const *") ByteBuffer paths, @NativeType("GLuint") int pathBase, @NativeType("GLfloat") float advanceScale, @NativeType("GLfloat") float kerningScale, @NativeType("GLenum") int transformType, @NativeType("GLfloat *") float[] returnedSpacing) {
/* 1484 */     long __functionAddress = (GL.getICD()).glGetPathSpacingNV;
/* 1485 */     int numPaths = paths.remaining() / pathNameTypeToBytes(pathNameType);
/* 1486 */     if (Checks.CHECKS) {
/* 1487 */       Checks.check(__functionAddress);
/* 1488 */       Checks.check(returnedSpacing, (numPaths - 1) * ((transformType == 37006) ? 1 : 2));
/*      */     } 
/* 1490 */     JNI.callPPV(pathListMode, numPaths, pathNameType, MemoryUtil.memAddress(paths), pathBase, advanceScale, kerningScale, transformType, returnedSpacing, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glGetPathColorGenivNV(@NativeType("GLenum") int color, @NativeType("GLenum") int pname, @NativeType("GLint *") int[] value) {
/* 1495 */     long __functionAddress = (GL.getICD()).glGetPathColorGenivNV;
/* 1496 */     if (Checks.CHECKS) {
/* 1497 */       Checks.check(__functionAddress);
/* 1498 */       Checks.check(value, 1);
/*      */     } 
/* 1500 */     JNI.callPV(color, pname, value, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glGetPathColorGenfvNV(@NativeType("GLenum") int color, @NativeType("GLenum") int pname, @NativeType("GLfloat *") float[] value) {
/* 1505 */     long __functionAddress = (GL.getICD()).glGetPathColorGenfvNV;
/* 1506 */     if (Checks.CHECKS) {
/* 1507 */       Checks.check(__functionAddress);
/* 1508 */       Checks.check(value, 1);
/*      */     } 
/* 1510 */     JNI.callPV(color, pname, value, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glGetPathTexGenivNV(@NativeType("GLenum") int texCoordSet, @NativeType("GLenum") int pname, @NativeType("GLint *") int[] value) {
/* 1515 */     long __functionAddress = (GL.getICD()).glGetPathTexGenivNV;
/* 1516 */     if (Checks.CHECKS) {
/* 1517 */       Checks.check(__functionAddress);
/* 1518 */       Checks.check(value, 1);
/*      */     } 
/* 1520 */     JNI.callPV(texCoordSet, pname, value, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glGetPathTexGenfvNV(@NativeType("GLenum") int texCoordSet, @NativeType("GLenum") int pname, @NativeType("GLfloat *") float[] value) {
/* 1525 */     long __functionAddress = (GL.getICD()).glGetPathTexGenfvNV;
/* 1526 */     if (Checks.CHECKS) {
/* 1527 */       Checks.check(__functionAddress);
/* 1528 */       Checks.check(value, 1);
/*      */     } 
/* 1530 */     JNI.callPV(texCoordSet, pname, value, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   @NativeType("GLboolean")
/*      */   public static boolean glPointAlongPathNV(@NativeType("GLuint") int path, @NativeType("GLsizei") int startSegment, @NativeType("GLsizei") int numSegments, @NativeType("GLfloat") float distance, @Nullable @NativeType("GLfloat *") float[] x, @Nullable @NativeType("GLfloat *") float[] y, @Nullable @NativeType("GLfloat *") float[] tangentX, @Nullable @NativeType("GLfloat *") float[] tangentY) {
/* 1536 */     long __functionAddress = (GL.getICD()).glPointAlongPathNV;
/* 1537 */     if (Checks.CHECKS) {
/* 1538 */       Checks.check(__functionAddress);
/* 1539 */       Checks.checkSafe(x, 1);
/* 1540 */       Checks.checkSafe(y, 1);
/* 1541 */       Checks.checkSafe(tangentX, 1);
/* 1542 */       Checks.checkSafe(tangentY, 1);
/*      */     } 
/* 1544 */     return JNI.callPPPPZ(path, startSegment, numSegments, distance, x, y, tangentX, tangentY, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glMatrixLoad3x2fNV(@NativeType("GLenum") int matrixMode, @NativeType("GLfloat const *") float[] m) {
/* 1549 */     long __functionAddress = (GL.getICD()).glMatrixLoad3x2fNV;
/* 1550 */     if (Checks.CHECKS) {
/* 1551 */       Checks.check(__functionAddress);
/* 1552 */       Checks.check(m, 6);
/*      */     } 
/* 1554 */     JNI.callPV(matrixMode, m, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glMatrixLoad3x3fNV(@NativeType("GLenum") int matrixMode, @NativeType("GLfloat const *") float[] m) {
/* 1559 */     long __functionAddress = (GL.getICD()).glMatrixLoad3x3fNV;
/* 1560 */     if (Checks.CHECKS) {
/* 1561 */       Checks.check(__functionAddress);
/* 1562 */       Checks.check(m, 9);
/*      */     } 
/* 1564 */     JNI.callPV(matrixMode, m, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glMatrixLoadTranspose3x3fNV(@NativeType("GLenum") int matrixMode, @NativeType("GLfloat const *") float[] m) {
/* 1569 */     long __functionAddress = (GL.getICD()).glMatrixLoadTranspose3x3fNV;
/* 1570 */     if (Checks.CHECKS) {
/* 1571 */       Checks.check(__functionAddress);
/* 1572 */       Checks.check(m, 9);
/*      */     } 
/* 1574 */     JNI.callPV(matrixMode, m, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glMatrixMult3x2fNV(@NativeType("GLenum") int matrixMode, @NativeType("GLfloat const *") float[] m) {
/* 1579 */     long __functionAddress = (GL.getICD()).glMatrixMult3x2fNV;
/* 1580 */     if (Checks.CHECKS) {
/* 1581 */       Checks.check(__functionAddress);
/* 1582 */       Checks.check(m, 6);
/*      */     } 
/* 1584 */     JNI.callPV(matrixMode, m, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glMatrixMult3x3fNV(@NativeType("GLenum") int matrixMode, @NativeType("GLfloat const *") float[] m) {
/* 1589 */     long __functionAddress = (GL.getICD()).glMatrixMult3x3fNV;
/* 1590 */     if (Checks.CHECKS) {
/* 1591 */       Checks.check(__functionAddress);
/* 1592 */       Checks.check(m, 9);
/*      */     } 
/* 1594 */     JNI.callPV(matrixMode, m, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glMatrixMultTranspose3x3fNV(@NativeType("GLenum") int matrixMode, @NativeType("GLfloat const *") float[] m) {
/* 1599 */     long __functionAddress = (GL.getICD()).glMatrixMultTranspose3x3fNV;
/* 1600 */     if (Checks.CHECKS) {
/* 1601 */       Checks.check(__functionAddress);
/* 1602 */       Checks.check(m, 9);
/*      */     } 
/* 1604 */     JNI.callPV(matrixMode, m, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glGetProgramResourcefvNV(@NativeType("GLuint") int program, @NativeType("GLenum") int programInterface, @NativeType("GLuint") int index, @NativeType("GLenum const *") int[] props, @Nullable @NativeType("GLsizei *") int[] length, @NativeType("GLfloat *") float[] params) {
/* 1609 */     long __functionAddress = (GL.getICD()).glGetProgramResourcefvNV;
/* 1610 */     if (Checks.CHECKS) {
/* 1611 */       Checks.check(__functionAddress);
/* 1612 */       Checks.checkSafe(length, 1);
/*      */     } 
/* 1614 */     JNI.callPPPV(program, programInterface, index, props.length, props, params.length, length, params, __functionAddress);
/*      */   }
/*      */   
/*      */   private static int charcodeTypeToBytes(int type) {
/* 1618 */     switch (type) {
/*      */       case 5121:
/*      */       case 37018:
/* 1621 */         return 1;
/*      */       case 5123:
/*      */       case 5127:
/*      */       case 37019:
/* 1625 */         return 2;
/*      */       case 5128:
/* 1627 */         return 3;
/*      */       case 5125:
/*      */       case 5129:
/* 1630 */         return 4;
/*      */     } 
/* 1632 */     throw new IllegalArgumentException(String.format("Unsupported charcode type: 0x%X", new Object[] { Integer.valueOf(type) }));
/*      */   }
/*      */ 
/*      */   
/*      */   private static int pathNameTypeToBytes(int type) {
/* 1637 */     switch (type) {
/*      */       case 5120:
/*      */       case 5121:
/*      */       case 37018:
/* 1641 */         return 1;
/*      */       case 5122:
/*      */       case 5123:
/*      */       case 5127:
/*      */       case 37019:
/* 1646 */         return 2;
/*      */       case 5128:
/* 1648 */         return 3;
/*      */       case 5124:
/*      */       case 5125:
/*      */       case 5129:
/* 1652 */         return 4;
/*      */     } 
/* 1654 */     throw new IllegalArgumentException(String.format("Unsupported path name type: 0x%X", new Object[] { Integer.valueOf(type) }));
/*      */   }
/*      */ 
/*      */   
/*      */   private static int transformTypeToElements(int type) {
/* 1659 */     switch (type) {
/*      */       case 0:
/* 1661 */         return 0;
/*      */       case 37006:
/*      */       case 37007:
/* 1664 */         return 1;
/*      */       case 37008:
/* 1666 */         return 2;
/*      */       case 37009:
/* 1668 */         return 3;
/*      */       case 37010:
/*      */       case 37014:
/* 1671 */         return 6;
/*      */       case 37012:
/*      */       case 37016:
/* 1674 */         return 12;
/*      */     } 
/* 1676 */     throw new IllegalArgumentException(String.format("Unsupported transform type: 0x%X", new Object[] { Integer.valueOf(type) }));
/*      */   }
/*      */ 
/*      */   
/*      */   private static int colorFormatToComponents(int colorFormat) {
/* 1681 */     switch (colorFormat) {
/*      */       case 6406:
/*      */       case 6409:
/*      */       case 32841:
/* 1685 */         return 1;
/*      */       case 6410:
/* 1687 */         return 2;
/*      */       case 6407:
/* 1689 */         return 3;
/*      */       case 6408:
/* 1691 */         return 4;
/*      */     } 
/* 1693 */     throw new IllegalArgumentException(String.format("Unsupported colorFormat specified: 0x%X", new Object[] { Integer.valueOf(colorFormat) }));
/*      */   }
/*      */ 
/*      */   
/*      */   private static int genModeToElements(int genMode) {
/* 1698 */     switch (genMode) {
/*      */       case 0:
/* 1700 */         return 0;
/*      */       case 34166:
/* 1702 */         return 1;
/*      */       case 9217:
/*      */       case 37002:
/* 1705 */         return 3;
/*      */       case 9216:
/* 1707 */         return 4;
/*      */     } 
/* 1709 */     throw new IllegalArgumentException(String.format("Unsupported genMode specified: 0x%X", new Object[] { Integer.valueOf(genMode) }));
/*      */   }
/*      */   
/*      */   public static native void nglPathCommandsNV(int paramInt1, int paramInt2, long paramLong1, int paramInt3, int paramInt4, long paramLong2);
/*      */   
/*      */   public static native void nglPathCoordsNV(int paramInt1, int paramInt2, int paramInt3, long paramLong);
/*      */   
/*      */   public static native void nglPathSubCommandsNV(int paramInt1, int paramInt2, int paramInt3, int paramInt4, long paramLong1, int paramInt5, int paramInt6, long paramLong2);
/*      */   
/*      */   public static native void nglPathSubCoordsNV(int paramInt1, int paramInt2, int paramInt3, int paramInt4, long paramLong);
/*      */   
/*      */   public static native void nglPathStringNV(int paramInt1, int paramInt2, int paramInt3, long paramLong);
/*      */   
/*      */   public static native void nglPathGlyphsNV(int paramInt1, int paramInt2, long paramLong1, int paramInt3, int paramInt4, int paramInt5, long paramLong2, int paramInt6, int paramInt7, float paramFloat);
/*      */   
/*      */   public static native void nglPathGlyphRangeNV(int paramInt1, int paramInt2, long paramLong, int paramInt3, int paramInt4, int paramInt5, int paramInt6, int paramInt7, float paramFloat);
/*      */   
/*      */   public static native int nglPathGlyphIndexArrayNV(int paramInt1, int paramInt2, long paramLong, int paramInt3, int paramInt4, int paramInt5, int paramInt6, float paramFloat);
/*      */   
/*      */   public static native int nglPathMemoryGlyphIndexArrayNV(int paramInt1, int paramInt2, long paramLong1, long paramLong2, int paramInt3, int paramInt4, int paramInt5, int paramInt6, float paramFloat);
/*      */   
/*      */   public static native void glCopyPathNV(@NativeType("GLuint") int paramInt1, @NativeType("GLuint") int paramInt2);
/*      */   
/*      */   public static native void nglWeightPathsNV(int paramInt1, int paramInt2, long paramLong1, long paramLong2);
/*      */   
/*      */   public static native void glInterpolatePathsNV(@NativeType("GLuint") int paramInt1, @NativeType("GLuint") int paramInt2, @NativeType("GLuint") int paramInt3, @NativeType("GLfloat") float paramFloat);
/*      */   
/*      */   public static native void nglTransformPathNV(int paramInt1, int paramInt2, int paramInt3, long paramLong);
/*      */   
/*      */   public static native void nglPathParameterivNV(int paramInt1, int paramInt2, long paramLong);
/*      */   
/*      */   public static native void glPathParameteriNV(@NativeType("GLuint") int paramInt1, @NativeType("GLenum") int paramInt2, @NativeType("GLint") int paramInt3);
/*      */   
/*      */   public static native void nglPathParameterfvNV(int paramInt1, int paramInt2, long paramLong);
/*      */   
/*      */   public static native void glPathParameterfNV(@NativeType("GLuint") int paramInt1, @NativeType("GLenum") int paramInt2, @NativeType("GLfloat") float paramFloat);
/*      */   
/*      */   public static native void nglPathDashArrayNV(int paramInt1, int paramInt2, long paramLong);
/*      */   
/*      */   @NativeType("GLuint")
/*      */   public static native int glGenPathsNV(@NativeType("GLsizei") int paramInt);
/*      */   
/*      */   public static native void glDeletePathsNV(@NativeType("GLuint") int paramInt1, @NativeType("GLsizei") int paramInt2);
/*      */   
/*      */   @NativeType("GLboolean")
/*      */   public static native boolean glIsPathNV(@NativeType("GLuint") int paramInt);
/*      */   
/*      */   public static native void glPathStencilFuncNV(@NativeType("GLenum") int paramInt1, @NativeType("GLint") int paramInt2, @NativeType("GLuint") int paramInt3);
/*      */   
/*      */   public static native void glPathStencilDepthOffsetNV(@NativeType("GLfloat") float paramFloat1, @NativeType("GLfloat") float paramFloat2);
/*      */   
/*      */   public static native void glStencilFillPathNV(@NativeType("GLuint") int paramInt1, @NativeType("GLenum") int paramInt2, @NativeType("GLuint") int paramInt3);
/*      */   
/*      */   public static native void glStencilStrokePathNV(@NativeType("GLuint") int paramInt1, @NativeType("GLint") int paramInt2, @NativeType("GLuint") int paramInt3);
/*      */   
/*      */   public static native void nglStencilFillPathInstancedNV(int paramInt1, int paramInt2, long paramLong1, int paramInt3, int paramInt4, int paramInt5, int paramInt6, long paramLong2);
/*      */   
/*      */   public static native void nglStencilStrokePathInstancedNV(int paramInt1, int paramInt2, long paramLong1, int paramInt3, int paramInt4, int paramInt5, int paramInt6, long paramLong2);
/*      */   
/*      */   public static native void glPathCoverDepthFuncNV(@NativeType("GLenum") int paramInt);
/*      */   
/*      */   public static native void nglPathColorGenNV(int paramInt1, int paramInt2, int paramInt3, long paramLong);
/*      */   
/*      */   public static native void nglPathTexGenNV(int paramInt1, int paramInt2, int paramInt3, long paramLong);
/*      */   
/*      */   public static native void glPathFogGenNV(@NativeType("GLenum") int paramInt);
/*      */   
/*      */   public static native void glCoverFillPathNV(@NativeType("GLuint") int paramInt1, @NativeType("GLenum") int paramInt2);
/*      */   
/*      */   public static native void glCoverStrokePathNV(@NativeType("GLuint") int paramInt1, @NativeType("GLenum") int paramInt2);
/*      */   
/*      */   public static native void nglCoverFillPathInstancedNV(int paramInt1, int paramInt2, long paramLong1, int paramInt3, int paramInt4, int paramInt5, long paramLong2);
/*      */   
/*      */   public static native void nglCoverStrokePathInstancedNV(int paramInt1, int paramInt2, long paramLong1, int paramInt3, int paramInt4, int paramInt5, long paramLong2);
/*      */   
/*      */   public static native void glStencilThenCoverFillPathNV(@NativeType("GLuint") int paramInt1, @NativeType("GLenum") int paramInt2, @NativeType("GLuint") int paramInt3, @NativeType("GLenum") int paramInt4);
/*      */   
/*      */   public static native void glStencilThenCoverStrokePathNV(@NativeType("GLuint") int paramInt1, @NativeType("GLint") int paramInt2, @NativeType("GLuint") int paramInt3, @NativeType("GLenum") int paramInt4);
/*      */   
/*      */   public static native void nglStencilThenCoverFillPathInstancedNV(int paramInt1, int paramInt2, long paramLong1, int paramInt3, int paramInt4, int paramInt5, int paramInt6, int paramInt7, long paramLong2);
/*      */   
/*      */   public static native void nglStencilThenCoverStrokePathInstancedNV(int paramInt1, int paramInt2, long paramLong1, int paramInt3, int paramInt4, int paramInt5, int paramInt6, int paramInt7, long paramLong2);
/*      */   
/*      */   public static native int nglPathGlyphIndexRangeNV(int paramInt1, long paramLong, int paramInt2, int paramInt3, float paramFloat, int paramInt4);
/*      */   
/*      */   public static native void nglProgramPathFragmentInputGenNV(int paramInt1, int paramInt2, int paramInt3, int paramInt4, long paramLong);
/*      */   
/*      */   public static native void nglGetPathParameterivNV(int paramInt1, int paramInt2, long paramLong);
/*      */   
/*      */   public static native void nglGetPathParameterfvNV(int paramInt1, int paramInt2, long paramLong);
/*      */   
/*      */   public static native void nglGetPathCommandsNV(int paramInt, long paramLong);
/*      */   
/*      */   public static native void nglGetPathCoordsNV(int paramInt, long paramLong);
/*      */   
/*      */   public static native void nglGetPathDashArrayNV(int paramInt, long paramLong);
/*      */   
/*      */   public static native void nglGetPathMetricsNV(int paramInt1, int paramInt2, int paramInt3, long paramLong1, int paramInt4, int paramInt5, long paramLong2);
/*      */   
/*      */   public static native void nglGetPathMetricRangeNV(int paramInt1, int paramInt2, int paramInt3, int paramInt4, long paramLong);
/*      */   
/*      */   public static native void nglGetPathSpacingNV(int paramInt1, int paramInt2, int paramInt3, long paramLong1, int paramInt4, float paramFloat1, float paramFloat2, int paramInt5, long paramLong2);
/*      */   
/*      */   public static native void nglGetPathColorGenivNV(int paramInt1, int paramInt2, long paramLong);
/*      */   
/*      */   public static native void nglGetPathColorGenfvNV(int paramInt1, int paramInt2, long paramLong);
/*      */   
/*      */   public static native void nglGetPathTexGenivNV(int paramInt1, int paramInt2, long paramLong);
/*      */   
/*      */   public static native void nglGetPathTexGenfvNV(int paramInt1, int paramInt2, long paramLong);
/*      */   
/*      */   @NativeType("GLboolean")
/*      */   public static native boolean glIsPointInFillPathNV(@NativeType("GLuint") int paramInt1, @NativeType("GLuint") int paramInt2, @NativeType("GLfloat") float paramFloat1, @NativeType("GLfloat") float paramFloat2);
/*      */   
/*      */   @NativeType("GLboolean")
/*      */   public static native boolean glIsPointInStrokePathNV(@NativeType("GLuint") int paramInt, @NativeType("GLfloat") float paramFloat1, @NativeType("GLfloat") float paramFloat2);
/*      */   
/*      */   @NativeType("GLfloat")
/*      */   public static native float glGetPathLengthNV(@NativeType("GLuint") int paramInt1, @NativeType("GLsizei") int paramInt2, @NativeType("GLsizei") int paramInt3);
/*      */   
/*      */   public static native boolean nglPointAlongPathNV(int paramInt1, int paramInt2, int paramInt3, float paramFloat, long paramLong1, long paramLong2, long paramLong3, long paramLong4);
/*      */   
/*      */   public static native void nglMatrixLoad3x2fNV(int paramInt, long paramLong);
/*      */   
/*      */   public static native void nglMatrixLoad3x3fNV(int paramInt, long paramLong);
/*      */   
/*      */   public static native void nglMatrixLoadTranspose3x3fNV(int paramInt, long paramLong);
/*      */   
/*      */   public static native void nglMatrixMult3x2fNV(int paramInt, long paramLong);
/*      */   
/*      */   public static native void nglMatrixMult3x3fNV(int paramInt, long paramLong);
/*      */   
/*      */   public static native void nglMatrixMultTranspose3x3fNV(int paramInt, long paramLong);
/*      */   
/*      */   public static native void nglGetProgramResourcefvNV(int paramInt1, int paramInt2, int paramInt3, int paramInt4, long paramLong1, int paramInt5, long paramLong2, long paramLong3);
/*      */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\opengl\NVPathRendering.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */