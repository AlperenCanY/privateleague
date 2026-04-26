/*      */ package org.lwjgl.glfw;
/*      */ 
/*      */ import java.nio.ByteBuffer;
/*      */ import java.nio.DoubleBuffer;
/*      */ import java.nio.FloatBuffer;
/*      */ import java.nio.IntBuffer;
/*      */ import javax.annotation.Nullable;
/*      */ import org.lwjgl.PointerBuffer;
/*      */ import org.lwjgl.system.APIUtil;
/*      */ import org.lwjgl.system.Checks;
/*      */ import org.lwjgl.system.Configuration;
/*      */ import org.lwjgl.system.CustomBuffer;
/*      */ import org.lwjgl.system.FunctionProvider;
/*      */ import org.lwjgl.system.JNI;
/*      */ import org.lwjgl.system.Library;
/*      */ import org.lwjgl.system.MemoryStack;
/*      */ import org.lwjgl.system.MemoryUtil;
/*      */ import org.lwjgl.system.NativeType;
/*      */ import org.lwjgl.system.Platform;
/*      */ import org.lwjgl.system.Pointer;
/*      */ import org.lwjgl.system.SharedLibrary;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ public class GLFW
/*      */ {
/*      */   public static final int GLFW_VERSION_MAJOR = 3;
/*      */   public static final int GLFW_VERSION_MINOR = 4;
/*      */   public static final int GLFW_VERSION_REVISION = 0;
/*      */   public static final int GLFW_TRUE = 1;
/*      */   public static final int GLFW_FALSE = 0;
/*      */   public static final int GLFW_RELEASE = 0;
/*      */   public static final int GLFW_PRESS = 1;
/*      */   public static final int GLFW_REPEAT = 2;
/*      */   public static final int GLFW_HAT_CENTERED = 0;
/*      */   public static final int GLFW_HAT_UP = 1;
/*      */   public static final int GLFW_HAT_RIGHT = 2;
/*      */   public static final int GLFW_HAT_DOWN = 4;
/*      */   public static final int GLFW_HAT_LEFT = 8;
/*      */   public static final int GLFW_HAT_RIGHT_UP = 3;
/*      */   public static final int GLFW_HAT_RIGHT_DOWN = 6;
/*      */   public static final int GLFW_HAT_LEFT_UP = 9;
/*      */   public static final int GLFW_HAT_LEFT_DOWN = 12;
/*      */   public static final int GLFW_KEY_UNKNOWN = -1;
/*      */   public static final int GLFW_KEY_SPACE = 32;
/*      */   public static final int GLFW_KEY_APOSTROPHE = 39;
/*      */   public static final int GLFW_KEY_COMMA = 44;
/*      */   public static final int GLFW_KEY_MINUS = 45;
/*      */   public static final int GLFW_KEY_PERIOD = 46;
/*      */   public static final int GLFW_KEY_SLASH = 47;
/*      */   public static final int GLFW_KEY_0 = 48;
/*      */   public static final int GLFW_KEY_1 = 49;
/*      */   public static final int GLFW_KEY_2 = 50;
/*      */   public static final int GLFW_KEY_3 = 51;
/*      */   public static final int GLFW_KEY_4 = 52;
/*      */   public static final int GLFW_KEY_5 = 53;
/*      */   public static final int GLFW_KEY_6 = 54;
/*      */   public static final int GLFW_KEY_7 = 55;
/*      */   public static final int GLFW_KEY_8 = 56;
/*      */   public static final int GLFW_KEY_9 = 57;
/*      */   public static final int GLFW_KEY_SEMICOLON = 59;
/*      */   public static final int GLFW_KEY_EQUAL = 61;
/*      */   public static final int GLFW_KEY_A = 65;
/*      */   public static final int GLFW_KEY_B = 66;
/*      */   public static final int GLFW_KEY_C = 67;
/*      */   public static final int GLFW_KEY_D = 68;
/*      */   public static final int GLFW_KEY_E = 69;
/*      */   public static final int GLFW_KEY_F = 70;
/*      */   public static final int GLFW_KEY_G = 71;
/*      */   public static final int GLFW_KEY_H = 72;
/*      */   public static final int GLFW_KEY_I = 73;
/*      */   public static final int GLFW_KEY_J = 74;
/*      */   public static final int GLFW_KEY_K = 75;
/*      */   public static final int GLFW_KEY_L = 76;
/*      */   public static final int GLFW_KEY_M = 77;
/*      */   public static final int GLFW_KEY_N = 78;
/*      */   public static final int GLFW_KEY_O = 79;
/*      */   public static final int GLFW_KEY_P = 80;
/*      */   public static final int GLFW_KEY_Q = 81;
/*      */   public static final int GLFW_KEY_R = 82;
/*      */   public static final int GLFW_KEY_S = 83;
/*      */   public static final int GLFW_KEY_T = 84;
/*      */   public static final int GLFW_KEY_U = 85;
/*      */   public static final int GLFW_KEY_V = 86;
/*      */   public static final int GLFW_KEY_W = 87;
/*      */   public static final int GLFW_KEY_X = 88;
/*      */   public static final int GLFW_KEY_Y = 89;
/*      */   public static final int GLFW_KEY_Z = 90;
/*      */   public static final int GLFW_KEY_LEFT_BRACKET = 91;
/*      */   public static final int GLFW_KEY_BACKSLASH = 92;
/*      */   public static final int GLFW_KEY_RIGHT_BRACKET = 93;
/*      */   public static final int GLFW_KEY_GRAVE_ACCENT = 96;
/*      */   public static final int GLFW_KEY_WORLD_1 = 161;
/*      */   public static final int GLFW_KEY_WORLD_2 = 162;
/*      */   public static final int GLFW_KEY_ESCAPE = 256;
/*      */   public static final int GLFW_KEY_ENTER = 257;
/*      */   public static final int GLFW_KEY_TAB = 258;
/*      */   public static final int GLFW_KEY_BACKSPACE = 259;
/*      */   public static final int GLFW_KEY_INSERT = 260;
/*      */   public static final int GLFW_KEY_DELETE = 261;
/*      */   public static final int GLFW_KEY_RIGHT = 262;
/*      */   public static final int GLFW_KEY_LEFT = 263;
/*      */   public static final int GLFW_KEY_DOWN = 264;
/*      */   public static final int GLFW_KEY_UP = 265;
/*      */   public static final int GLFW_KEY_PAGE_UP = 266;
/*      */   public static final int GLFW_KEY_PAGE_DOWN = 267;
/*      */   public static final int GLFW_KEY_HOME = 268;
/*      */   public static final int GLFW_KEY_END = 269;
/*      */   public static final int GLFW_KEY_CAPS_LOCK = 280;
/*      */   public static final int GLFW_KEY_SCROLL_LOCK = 281;
/*      */   public static final int GLFW_KEY_NUM_LOCK = 282;
/*      */   public static final int GLFW_KEY_PRINT_SCREEN = 283;
/*      */   public static final int GLFW_KEY_PAUSE = 284;
/*      */   public static final int GLFW_KEY_F1 = 290;
/*      */   public static final int GLFW_KEY_F2 = 291;
/*      */   public static final int GLFW_KEY_F3 = 292;
/*      */   public static final int GLFW_KEY_F4 = 293;
/*      */   public static final int GLFW_KEY_F5 = 294;
/*      */   public static final int GLFW_KEY_F6 = 295;
/*      */   public static final int GLFW_KEY_F7 = 296;
/*      */   public static final int GLFW_KEY_F8 = 297;
/*      */   public static final int GLFW_KEY_F9 = 298;
/*      */   public static final int GLFW_KEY_F10 = 299;
/*      */   public static final int GLFW_KEY_F11 = 300;
/*      */   public static final int GLFW_KEY_F12 = 301;
/*      */   public static final int GLFW_KEY_F13 = 302;
/*      */   public static final int GLFW_KEY_F14 = 303;
/*      */   public static final int GLFW_KEY_F15 = 304;
/*      */   public static final int GLFW_KEY_F16 = 305;
/*      */   public static final int GLFW_KEY_F17 = 306;
/*      */   public static final int GLFW_KEY_F18 = 307;
/*      */   public static final int GLFW_KEY_F19 = 308;
/*      */   public static final int GLFW_KEY_F20 = 309;
/*      */   public static final int GLFW_KEY_F21 = 310;
/*      */   public static final int GLFW_KEY_F22 = 311;
/*      */   public static final int GLFW_KEY_F23 = 312;
/*      */   public static final int GLFW_KEY_F24 = 313;
/*      */   public static final int GLFW_KEY_F25 = 314;
/*      */   public static final int GLFW_KEY_KP_0 = 320;
/*      */   public static final int GLFW_KEY_KP_1 = 321;
/*      */   public static final int GLFW_KEY_KP_2 = 322;
/*      */   public static final int GLFW_KEY_KP_3 = 323;
/*      */   public static final int GLFW_KEY_KP_4 = 324;
/*      */   public static final int GLFW_KEY_KP_5 = 325;
/*      */   public static final int GLFW_KEY_KP_6 = 326;
/*      */   public static final int GLFW_KEY_KP_7 = 327;
/*      */   public static final int GLFW_KEY_KP_8 = 328;
/*      */   public static final int GLFW_KEY_KP_9 = 329;
/*      */   public static final int GLFW_KEY_KP_DECIMAL = 330;
/*      */   public static final int GLFW_KEY_KP_DIVIDE = 331;
/*      */   public static final int GLFW_KEY_KP_MULTIPLY = 332;
/*      */   public static final int GLFW_KEY_KP_SUBTRACT = 333;
/*      */   public static final int GLFW_KEY_KP_ADD = 334;
/*      */   public static final int GLFW_KEY_KP_ENTER = 335;
/*      */   public static final int GLFW_KEY_KP_EQUAL = 336;
/*      */   public static final int GLFW_KEY_LEFT_SHIFT = 340;
/*      */   public static final int GLFW_KEY_LEFT_CONTROL = 341;
/*      */   public static final int GLFW_KEY_LEFT_ALT = 342;
/*      */   public static final int GLFW_KEY_LEFT_SUPER = 343;
/*      */   public static final int GLFW_KEY_RIGHT_SHIFT = 344;
/*      */   public static final int GLFW_KEY_RIGHT_CONTROL = 345;
/*      */   public static final int GLFW_KEY_RIGHT_ALT = 346;
/*      */   public static final int GLFW_KEY_RIGHT_SUPER = 347;
/*      */   public static final int GLFW_KEY_MENU = 348;
/*      */   public static final int GLFW_KEY_LAST = 348;
/*      */   public static final int GLFW_MOD_SHIFT = 1;
/*      */   public static final int GLFW_MOD_CONTROL = 2;
/*      */   public static final int GLFW_MOD_ALT = 4;
/*      */   public static final int GLFW_MOD_SUPER = 8;
/*      */   public static final int GLFW_MOD_CAPS_LOCK = 16;
/*      */   public static final int GLFW_MOD_NUM_LOCK = 32;
/*      */   public static final int GLFW_MOUSE_BUTTON_1 = 0;
/*      */   public static final int GLFW_MOUSE_BUTTON_2 = 1;
/*      */   public static final int GLFW_MOUSE_BUTTON_3 = 2;
/*      */   public static final int GLFW_MOUSE_BUTTON_4 = 3;
/*      */   public static final int GLFW_MOUSE_BUTTON_5 = 4;
/*      */   public static final int GLFW_MOUSE_BUTTON_6 = 5;
/*      */   public static final int GLFW_MOUSE_BUTTON_7 = 6;
/*      */   public static final int GLFW_MOUSE_BUTTON_8 = 7;
/*      */   public static final int GLFW_MOUSE_BUTTON_LAST = 7;
/*      */   public static final int GLFW_MOUSE_BUTTON_LEFT = 0;
/*      */   public static final int GLFW_MOUSE_BUTTON_RIGHT = 1;
/*      */   public static final int GLFW_MOUSE_BUTTON_MIDDLE = 2;
/*      */   public static final int GLFW_JOYSTICK_1 = 0;
/*      */   public static final int GLFW_JOYSTICK_2 = 1;
/*      */   public static final int GLFW_JOYSTICK_3 = 2;
/*      */   public static final int GLFW_JOYSTICK_4 = 3;
/*      */   public static final int GLFW_JOYSTICK_5 = 4;
/*      */   public static final int GLFW_JOYSTICK_6 = 5;
/*      */   public static final int GLFW_JOYSTICK_7 = 6;
/*      */   public static final int GLFW_JOYSTICK_8 = 7;
/*      */   public static final int GLFW_JOYSTICK_9 = 8;
/*      */   public static final int GLFW_JOYSTICK_10 = 9;
/*      */   public static final int GLFW_JOYSTICK_11 = 10;
/*      */   public static final int GLFW_JOYSTICK_12 = 11;
/*      */   public static final int GLFW_JOYSTICK_13 = 12;
/*      */   public static final int GLFW_JOYSTICK_14 = 13;
/*      */   public static final int GLFW_JOYSTICK_15 = 14;
/*      */   public static final int GLFW_JOYSTICK_16 = 15;
/*      */   public static final int GLFW_JOYSTICK_LAST = 15;
/*      */   public static final int GLFW_GAMEPAD_BUTTON_A = 0;
/*      */   public static final int GLFW_GAMEPAD_BUTTON_B = 1;
/*      */   public static final int GLFW_GAMEPAD_BUTTON_X = 2;
/*      */   public static final int GLFW_GAMEPAD_BUTTON_Y = 3;
/*      */   public static final int GLFW_GAMEPAD_BUTTON_LEFT_BUMPER = 4;
/*      */   public static final int GLFW_GAMEPAD_BUTTON_RIGHT_BUMPER = 5;
/*      */   public static final int GLFW_GAMEPAD_BUTTON_BACK = 6;
/*      */   public static final int GLFW_GAMEPAD_BUTTON_START = 7;
/*      */   public static final int GLFW_GAMEPAD_BUTTON_GUIDE = 8;
/*      */   public static final int GLFW_GAMEPAD_BUTTON_LEFT_THUMB = 9;
/*      */   public static final int GLFW_GAMEPAD_BUTTON_RIGHT_THUMB = 10;
/*      */   public static final int GLFW_GAMEPAD_BUTTON_DPAD_UP = 11;
/*      */   public static final int GLFW_GAMEPAD_BUTTON_DPAD_RIGHT = 12;
/*      */   public static final int GLFW_GAMEPAD_BUTTON_DPAD_DOWN = 13;
/*      */   public static final int GLFW_GAMEPAD_BUTTON_DPAD_LEFT = 14;
/*      */   public static final int GLFW_GAMEPAD_BUTTON_LAST = 14;
/*      */   public static final int GLFW_GAMEPAD_BUTTON_CROSS = 0;
/*      */   public static final int GLFW_GAMEPAD_BUTTON_CIRCLE = 1;
/*      */   public static final int GLFW_GAMEPAD_BUTTON_SQUARE = 2;
/*      */   public static final int GLFW_GAMEPAD_BUTTON_TRIANGLE = 3;
/*      */   public static final int GLFW_GAMEPAD_AXIS_LEFT_X = 0;
/*      */   public static final int GLFW_GAMEPAD_AXIS_LEFT_Y = 1;
/*      */   public static final int GLFW_GAMEPAD_AXIS_RIGHT_X = 2;
/*      */   public static final int GLFW_GAMEPAD_AXIS_RIGHT_Y = 3;
/*      */   public static final int GLFW_GAMEPAD_AXIS_LEFT_TRIGGER = 4;
/*      */   public static final int GLFW_GAMEPAD_AXIS_RIGHT_TRIGGER = 5;
/*      */   public static final int GLFW_GAMEPAD_AXIS_LAST = 5;
/*      */   public static final int GLFW_NO_ERROR = 0;
/*      */   public static final int GLFW_NOT_INITIALIZED = 65537;
/*      */   public static final int GLFW_NO_CURRENT_CONTEXT = 65538;
/*      */   public static final int GLFW_INVALID_ENUM = 65539;
/*      */   public static final int GLFW_INVALID_VALUE = 65540;
/*      */   public static final int GLFW_OUT_OF_MEMORY = 65541;
/*      */   public static final int GLFW_API_UNAVAILABLE = 65542;
/*      */   public static final int GLFW_VERSION_UNAVAILABLE = 65543;
/*      */   public static final int GLFW_PLATFORM_ERROR = 65544;
/*      */   public static final int GLFW_FORMAT_UNAVAILABLE = 65545;
/*      */   public static final int GLFW_NO_WINDOW_CONTEXT = 65546;
/*      */   public static final int GLFW_FOCUSED = 131073;
/*      */   public static final int GLFW_ICONIFIED = 131074;
/*      */   public static final int GLFW_RESIZABLE = 131075;
/*      */   public static final int GLFW_VISIBLE = 131076;
/*      */   public static final int GLFW_DECORATED = 131077;
/*      */   public static final int GLFW_AUTO_ICONIFY = 131078;
/*      */   public static final int GLFW_FLOATING = 131079;
/*      */   public static final int GLFW_MAXIMIZED = 131080;
/*      */   public static final int GLFW_CENTER_CURSOR = 131081;
/*      */   public static final int GLFW_TRANSPARENT_FRAMEBUFFER = 131082;
/*      */   public static final int GLFW_HOVERED = 131083;
/*      */   public static final int GLFW_FOCUS_ON_SHOW = 131084;
/*      */   public static final int GLFW_CURSOR = 208897;
/*      */   public static final int GLFW_STICKY_KEYS = 208898;
/*      */   public static final int GLFW_STICKY_MOUSE_BUTTONS = 208899;
/*      */   public static final int GLFW_LOCK_KEY_MODS = 208900;
/*      */   public static final int GLFW_RAW_MOUSE_MOTION = 208901;
/*      */   public static final int GLFW_CURSOR_NORMAL = 212993;
/*      */   public static final int GLFW_CURSOR_HIDDEN = 212994;
/*      */   public static final int GLFW_CURSOR_DISABLED = 212995;
/*      */   public static final int GLFW_ARROW_CURSOR = 221185;
/*      */   public static final int GLFW_IBEAM_CURSOR = 221186;
/*      */   public static final int GLFW_CROSSHAIR_CURSOR = 221187;
/*      */   public static final int GLFW_HAND_CURSOR = 221188;
/*      */   public static final int GLFW_HRESIZE_CURSOR = 221189;
/*      */   public static final int GLFW_VRESIZE_CURSOR = 221190;
/*      */   public static final int GLFW_CONNECTED = 262145;
/*      */   public static final int GLFW_DISCONNECTED = 262146;
/*      */   public static final int GLFW_JOYSTICK_HAT_BUTTONS = 327681;
/*      */   public static final int GLFW_COCOA_CHDIR_RESOURCES = 331777;
/*      */   public static final int GLFW_COCOA_MENUBAR = 331778;
/*      */   public static final int GLFW_DONT_CARE = -1;
/*      */   public static final int GLFW_RED_BITS = 135169;
/*      */   public static final int GLFW_GREEN_BITS = 135170;
/*      */   public static final int GLFW_BLUE_BITS = 135171;
/*      */   public static final int GLFW_ALPHA_BITS = 135172;
/*      */   public static final int GLFW_DEPTH_BITS = 135173;
/*      */   public static final int GLFW_STENCIL_BITS = 135174;
/*      */   public static final int GLFW_ACCUM_RED_BITS = 135175;
/*      */   public static final int GLFW_ACCUM_GREEN_BITS = 135176;
/*      */   public static final int GLFW_ACCUM_BLUE_BITS = 135177;
/*      */   public static final int GLFW_ACCUM_ALPHA_BITS = 135178;
/*      */   public static final int GLFW_AUX_BUFFERS = 135179;
/*      */   public static final int GLFW_STEREO = 135180;
/*      */   public static final int GLFW_SAMPLES = 135181;
/*      */   public static final int GLFW_SRGB_CAPABLE = 135182;
/*      */   public static final int GLFW_REFRESH_RATE = 135183;
/*      */   public static final int GLFW_DOUBLEBUFFER = 135184;
/*      */   public static final int GLFW_CLIENT_API = 139265;
/*      */   public static final int GLFW_CONTEXT_VERSION_MAJOR = 139266;
/*      */   public static final int GLFW_CONTEXT_VERSION_MINOR = 139267;
/*      */   public static final int GLFW_CONTEXT_REVISION = 139268;
/*      */   public static final int GLFW_CONTEXT_ROBUSTNESS = 139269;
/*      */   public static final int GLFW_OPENGL_FORWARD_COMPAT = 139270;
/*      */   public static final int GLFW_OPENGL_DEBUG_CONTEXT = 139271;
/*      */   public static final int GLFW_OPENGL_PROFILE = 139272;
/*      */   public static final int GLFW_CONTEXT_RELEASE_BEHAVIOR = 139273;
/*      */   public static final int GLFW_CONTEXT_NO_ERROR = 139274;
/*      */   public static final int GLFW_CONTEXT_CREATION_API = 139275;
/*      */   public static final int GLFW_SCALE_TO_MONITOR = 139276;
/*      */   public static final int GLFW_COCOA_RETINA_FRAMEBUFFER = 143361;
/*      */   public static final int GLFW_COCOA_FRAME_NAME = 143362;
/*      */   public static final int GLFW_COCOA_GRAPHICS_SWITCHING = 143363;
/*      */   public static final int GLFW_X11_CLASS_NAME = 147457;
/*      */   public static final int GLFW_X11_INSTANCE_NAME = 147458;
/*      */   public static final int GLFW_NO_API = 0;
/*      */   public static final int GLFW_OPENGL_API = 196609;
/*      */   public static final int GLFW_OPENGL_ES_API = 196610;
/*      */   public static final int GLFW_NO_ROBUSTNESS = 0;
/*      */   public static final int GLFW_NO_RESET_NOTIFICATION = 200705;
/*      */   public static final int GLFW_LOSE_CONTEXT_ON_RESET = 200706;
/*      */   public static final int GLFW_OPENGL_ANY_PROFILE = 0;
/*      */   public static final int GLFW_OPENGL_CORE_PROFILE = 204801;
/*      */   public static final int GLFW_OPENGL_COMPAT_PROFILE = 204802;
/*      */   public static final int GLFW_ANY_RELEASE_BEHAVIOR = 0;
/*      */   public static final int GLFW_RELEASE_BEHAVIOR_FLUSH = 217089;
/*      */   public static final int GLFW_RELEASE_BEHAVIOR_NONE = 217090;
/*      */   public static final int GLFW_NATIVE_CONTEXT_API = 221185;
/*      */   public static final int GLFW_EGL_CONTEXT_API = 221186;
/*      */   public static final int GLFW_OSMESA_CONTEXT_API = 221187;
/*      */   
/*      */   protected GLFW() {
/*  671 */     throw new UnsupportedOperationException();
/*      */   }
/*      */   
/*  674 */   private static final SharedLibrary GLFW = Library.loadNative(GLFW.class, "org.lwjgl.glfw", (String)Configuration.GLFW_LIBRARY_NAME.get(Platform.mapLibraryNameBundled("glfw")), true);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final class Functions
/*      */   {
/*  683 */     public static final long Init = APIUtil.apiGetFunctionAddress((FunctionProvider)GLFW.GLFW, "glfwInit");
/*  684 */     public static final long Terminate = APIUtil.apiGetFunctionAddress((FunctionProvider)GLFW.GLFW, "glfwTerminate");
/*  685 */     public static final long InitHint = APIUtil.apiGetFunctionAddress((FunctionProvider)GLFW.GLFW, "glfwInitHint");
/*  686 */     public static final long GetVersion = APIUtil.apiGetFunctionAddress((FunctionProvider)GLFW.GLFW, "glfwGetVersion");
/*  687 */     public static final long GetVersionString = APIUtil.apiGetFunctionAddress((FunctionProvider)GLFW.GLFW, "glfwGetVersionString");
/*  688 */     public static final long GetError = APIUtil.apiGetFunctionAddress((FunctionProvider)GLFW.GLFW, "glfwGetError");
/*  689 */     public static final long SetErrorCallback = APIUtil.apiGetFunctionAddress((FunctionProvider)GLFW.GLFW, "glfwSetErrorCallback");
/*  690 */     public static final long GetMonitors = APIUtil.apiGetFunctionAddress((FunctionProvider)GLFW.GLFW, "glfwGetMonitors");
/*  691 */     public static final long GetPrimaryMonitor = APIUtil.apiGetFunctionAddress((FunctionProvider)GLFW.GLFW, "glfwGetPrimaryMonitor");
/*  692 */     public static final long GetMonitorPos = APIUtil.apiGetFunctionAddress((FunctionProvider)GLFW.GLFW, "glfwGetMonitorPos");
/*  693 */     public static final long GetMonitorWorkarea = APIUtil.apiGetFunctionAddress((FunctionProvider)GLFW.GLFW, "glfwGetMonitorWorkarea");
/*  694 */     public static final long GetMonitorPhysicalSize = APIUtil.apiGetFunctionAddress((FunctionProvider)GLFW.GLFW, "glfwGetMonitorPhysicalSize");
/*  695 */     public static final long GetMonitorContentScale = APIUtil.apiGetFunctionAddress((FunctionProvider)GLFW.GLFW, "glfwGetMonitorContentScale");
/*  696 */     public static final long GetMonitorName = APIUtil.apiGetFunctionAddress((FunctionProvider)GLFW.GLFW, "glfwGetMonitorName");
/*  697 */     public static final long SetMonitorUserPointer = APIUtil.apiGetFunctionAddress((FunctionProvider)GLFW.GLFW, "glfwSetMonitorUserPointer");
/*  698 */     public static final long GetMonitorUserPointer = APIUtil.apiGetFunctionAddress((FunctionProvider)GLFW.GLFW, "glfwGetMonitorUserPointer");
/*  699 */     public static final long SetMonitorCallback = APIUtil.apiGetFunctionAddress((FunctionProvider)GLFW.GLFW, "glfwSetMonitorCallback");
/*  700 */     public static final long GetVideoModes = APIUtil.apiGetFunctionAddress((FunctionProvider)GLFW.GLFW, "glfwGetVideoModes");
/*  701 */     public static final long GetVideoMode = APIUtil.apiGetFunctionAddress((FunctionProvider)GLFW.GLFW, "glfwGetVideoMode");
/*  702 */     public static final long SetGamma = APIUtil.apiGetFunctionAddress((FunctionProvider)GLFW.GLFW, "glfwSetGamma");
/*  703 */     public static final long GetGammaRamp = APIUtil.apiGetFunctionAddress((FunctionProvider)GLFW.GLFW, "glfwGetGammaRamp");
/*  704 */     public static final long SetGammaRamp = APIUtil.apiGetFunctionAddress((FunctionProvider)GLFW.GLFW, "glfwSetGammaRamp");
/*  705 */     public static final long DefaultWindowHints = APIUtil.apiGetFunctionAddress((FunctionProvider)GLFW.GLFW, "glfwDefaultWindowHints");
/*  706 */     public static final long WindowHint = APIUtil.apiGetFunctionAddress((FunctionProvider)GLFW.GLFW, "glfwWindowHint");
/*  707 */     public static final long WindowHintString = APIUtil.apiGetFunctionAddress((FunctionProvider)GLFW.GLFW, "glfwWindowHintString");
/*  708 */     public static final long CreateWindow = APIUtil.apiGetFunctionAddress((FunctionProvider)GLFW.GLFW, "glfwCreateWindow");
/*  709 */     public static final long DestroyWindow = APIUtil.apiGetFunctionAddress((FunctionProvider)GLFW.GLFW, "glfwDestroyWindow");
/*  710 */     public static final long WindowShouldClose = APIUtil.apiGetFunctionAddress((FunctionProvider)GLFW.GLFW, "glfwWindowShouldClose");
/*  711 */     public static final long SetWindowShouldClose = APIUtil.apiGetFunctionAddress((FunctionProvider)GLFW.GLFW, "glfwSetWindowShouldClose");
/*  712 */     public static final long SetWindowTitle = APIUtil.apiGetFunctionAddress((FunctionProvider)GLFW.GLFW, "glfwSetWindowTitle");
/*  713 */     public static final long SetWindowIcon = APIUtil.apiGetFunctionAddress((FunctionProvider)GLFW.GLFW, "glfwSetWindowIcon");
/*  714 */     public static final long GetWindowPos = APIUtil.apiGetFunctionAddress((FunctionProvider)GLFW.GLFW, "glfwGetWindowPos");
/*  715 */     public static final long SetWindowPos = APIUtil.apiGetFunctionAddress((FunctionProvider)GLFW.GLFW, "glfwSetWindowPos");
/*  716 */     public static final long GetWindowSize = APIUtil.apiGetFunctionAddress((FunctionProvider)GLFW.GLFW, "glfwGetWindowSize");
/*  717 */     public static final long SetWindowSizeLimits = APIUtil.apiGetFunctionAddress((FunctionProvider)GLFW.GLFW, "glfwSetWindowSizeLimits");
/*  718 */     public static final long SetWindowAspectRatio = APIUtil.apiGetFunctionAddress((FunctionProvider)GLFW.GLFW, "glfwSetWindowAspectRatio");
/*  719 */     public static final long SetWindowSize = APIUtil.apiGetFunctionAddress((FunctionProvider)GLFW.GLFW, "glfwSetWindowSize");
/*  720 */     public static final long GetFramebufferSize = APIUtil.apiGetFunctionAddress((FunctionProvider)GLFW.GLFW, "glfwGetFramebufferSize");
/*  721 */     public static final long GetWindowFrameSize = APIUtil.apiGetFunctionAddress((FunctionProvider)GLFW.GLFW, "glfwGetWindowFrameSize");
/*  722 */     public static final long GetWindowContentScale = APIUtil.apiGetFunctionAddress((FunctionProvider)GLFW.GLFW, "glfwGetWindowContentScale");
/*  723 */     public static final long GetWindowOpacity = APIUtil.apiGetFunctionAddress((FunctionProvider)GLFW.GLFW, "glfwGetWindowOpacity");
/*  724 */     public static final long SetWindowOpacity = APIUtil.apiGetFunctionAddress((FunctionProvider)GLFW.GLFW, "glfwSetWindowOpacity");
/*  725 */     public static final long IconifyWindow = APIUtil.apiGetFunctionAddress((FunctionProvider)GLFW.GLFW, "glfwIconifyWindow");
/*  726 */     public static final long RestoreWindow = APIUtil.apiGetFunctionAddress((FunctionProvider)GLFW.GLFW, "glfwRestoreWindow");
/*  727 */     public static final long MaximizeWindow = APIUtil.apiGetFunctionAddress((FunctionProvider)GLFW.GLFW, "glfwMaximizeWindow");
/*  728 */     public static final long ShowWindow = APIUtil.apiGetFunctionAddress((FunctionProvider)GLFW.GLFW, "glfwShowWindow");
/*  729 */     public static final long HideWindow = APIUtil.apiGetFunctionAddress((FunctionProvider)GLFW.GLFW, "glfwHideWindow");
/*  730 */     public static final long FocusWindow = APIUtil.apiGetFunctionAddress((FunctionProvider)GLFW.GLFW, "glfwFocusWindow");
/*  731 */     public static final long RequestWindowAttention = APIUtil.apiGetFunctionAddress((FunctionProvider)GLFW.GLFW, "glfwRequestWindowAttention");
/*  732 */     public static final long GetWindowMonitor = APIUtil.apiGetFunctionAddress((FunctionProvider)GLFW.GLFW, "glfwGetWindowMonitor");
/*  733 */     public static final long SetWindowMonitor = APIUtil.apiGetFunctionAddress((FunctionProvider)GLFW.GLFW, "glfwSetWindowMonitor");
/*  734 */     public static final long GetWindowAttrib = APIUtil.apiGetFunctionAddress((FunctionProvider)GLFW.GLFW, "glfwGetWindowAttrib");
/*  735 */     public static final long SetWindowAttrib = APIUtil.apiGetFunctionAddress((FunctionProvider)GLFW.GLFW, "glfwSetWindowAttrib");
/*  736 */     public static final long SetWindowUserPointer = APIUtil.apiGetFunctionAddress((FunctionProvider)GLFW.GLFW, "glfwSetWindowUserPointer");
/*  737 */     public static final long GetWindowUserPointer = APIUtil.apiGetFunctionAddress((FunctionProvider)GLFW.GLFW, "glfwGetWindowUserPointer");
/*  738 */     public static final long SetWindowPosCallback = APIUtil.apiGetFunctionAddress((FunctionProvider)GLFW.GLFW, "glfwSetWindowPosCallback");
/*  739 */     public static final long SetWindowSizeCallback = APIUtil.apiGetFunctionAddress((FunctionProvider)GLFW.GLFW, "glfwSetWindowSizeCallback");
/*  740 */     public static final long SetWindowCloseCallback = APIUtil.apiGetFunctionAddress((FunctionProvider)GLFW.GLFW, "glfwSetWindowCloseCallback");
/*  741 */     public static final long SetWindowRefreshCallback = APIUtil.apiGetFunctionAddress((FunctionProvider)GLFW.GLFW, "glfwSetWindowRefreshCallback");
/*  742 */     public static final long SetWindowFocusCallback = APIUtil.apiGetFunctionAddress((FunctionProvider)GLFW.GLFW, "glfwSetWindowFocusCallback");
/*  743 */     public static final long SetWindowIconifyCallback = APIUtil.apiGetFunctionAddress((FunctionProvider)GLFW.GLFW, "glfwSetWindowIconifyCallback");
/*  744 */     public static final long SetWindowMaximizeCallback = APIUtil.apiGetFunctionAddress((FunctionProvider)GLFW.GLFW, "glfwSetWindowMaximizeCallback");
/*  745 */     public static final long SetFramebufferSizeCallback = APIUtil.apiGetFunctionAddress((FunctionProvider)GLFW.GLFW, "glfwSetFramebufferSizeCallback");
/*  746 */     public static final long SetWindowContentScaleCallback = APIUtil.apiGetFunctionAddress((FunctionProvider)GLFW.GLFW, "glfwSetWindowContentScaleCallback");
/*  747 */     public static final long PollEvents = APIUtil.apiGetFunctionAddress((FunctionProvider)GLFW.GLFW, "glfwPollEvents");
/*  748 */     public static final long WaitEvents = APIUtil.apiGetFunctionAddress((FunctionProvider)GLFW.GLFW, "glfwWaitEvents");
/*  749 */     public static final long WaitEventsTimeout = APIUtil.apiGetFunctionAddress((FunctionProvider)GLFW.GLFW, "glfwWaitEventsTimeout");
/*  750 */     public static final long PostEmptyEvent = APIUtil.apiGetFunctionAddress((FunctionProvider)GLFW.GLFW, "glfwPostEmptyEvent");
/*  751 */     public static final long GetInputMode = APIUtil.apiGetFunctionAddress((FunctionProvider)GLFW.GLFW, "glfwGetInputMode");
/*  752 */     public static final long SetInputMode = APIUtil.apiGetFunctionAddress((FunctionProvider)GLFW.GLFW, "glfwSetInputMode");
/*  753 */     public static final long RawMouseMotionSupported = APIUtil.apiGetFunctionAddress((FunctionProvider)GLFW.GLFW, "glfwRawMouseMotionSupported");
/*  754 */     public static final long GetKeyName = APIUtil.apiGetFunctionAddress((FunctionProvider)GLFW.GLFW, "glfwGetKeyName");
/*  755 */     public static final long GetKeyScancode = APIUtil.apiGetFunctionAddress((FunctionProvider)GLFW.GLFW, "glfwGetKeyScancode");
/*  756 */     public static final long GetKey = APIUtil.apiGetFunctionAddress((FunctionProvider)GLFW.GLFW, "glfwGetKey");
/*  757 */     public static final long GetMouseButton = APIUtil.apiGetFunctionAddress((FunctionProvider)GLFW.GLFW, "glfwGetMouseButton");
/*  758 */     public static final long GetCursorPos = APIUtil.apiGetFunctionAddress((FunctionProvider)GLFW.GLFW, "glfwGetCursorPos");
/*  759 */     public static final long SetCursorPos = APIUtil.apiGetFunctionAddress((FunctionProvider)GLFW.GLFW, "glfwSetCursorPos");
/*  760 */     public static final long CreateCursor = APIUtil.apiGetFunctionAddress((FunctionProvider)GLFW.GLFW, "glfwCreateCursor");
/*  761 */     public static final long CreateStandardCursor = APIUtil.apiGetFunctionAddress((FunctionProvider)GLFW.GLFW, "glfwCreateStandardCursor");
/*  762 */     public static final long DestroyCursor = APIUtil.apiGetFunctionAddress((FunctionProvider)GLFW.GLFW, "glfwDestroyCursor");
/*  763 */     public static final long SetCursor = APIUtil.apiGetFunctionAddress((FunctionProvider)GLFW.GLFW, "glfwSetCursor");
/*  764 */     public static final long SetKeyCallback = APIUtil.apiGetFunctionAddress((FunctionProvider)GLFW.GLFW, "glfwSetKeyCallback");
/*  765 */     public static final long SetCharCallback = APIUtil.apiGetFunctionAddress((FunctionProvider)GLFW.GLFW, "glfwSetCharCallback");
/*  766 */     public static final long SetCharModsCallback = APIUtil.apiGetFunctionAddress((FunctionProvider)GLFW.GLFW, "glfwSetCharModsCallback");
/*  767 */     public static final long SetMouseButtonCallback = APIUtil.apiGetFunctionAddress((FunctionProvider)GLFW.GLFW, "glfwSetMouseButtonCallback");
/*  768 */     public static final long SetCursorPosCallback = APIUtil.apiGetFunctionAddress((FunctionProvider)GLFW.GLFW, "glfwSetCursorPosCallback");
/*  769 */     public static final long SetCursorEnterCallback = APIUtil.apiGetFunctionAddress((FunctionProvider)GLFW.GLFW, "glfwSetCursorEnterCallback");
/*  770 */     public static final long SetScrollCallback = APIUtil.apiGetFunctionAddress((FunctionProvider)GLFW.GLFW, "glfwSetScrollCallback");
/*  771 */     public static final long SetDropCallback = APIUtil.apiGetFunctionAddress((FunctionProvider)GLFW.GLFW, "glfwSetDropCallback");
/*  772 */     public static final long JoystickPresent = APIUtil.apiGetFunctionAddress((FunctionProvider)GLFW.GLFW, "glfwJoystickPresent");
/*  773 */     public static final long GetJoystickAxes = APIUtil.apiGetFunctionAddress((FunctionProvider)GLFW.GLFW, "glfwGetJoystickAxes");
/*  774 */     public static final long GetJoystickButtons = APIUtil.apiGetFunctionAddress((FunctionProvider)GLFW.GLFW, "glfwGetJoystickButtons");
/*  775 */     public static final long GetJoystickHats = APIUtil.apiGetFunctionAddress((FunctionProvider)GLFW.GLFW, "glfwGetJoystickHats");
/*  776 */     public static final long GetJoystickName = APIUtil.apiGetFunctionAddress((FunctionProvider)GLFW.GLFW, "glfwGetJoystickName");
/*  777 */     public static final long GetJoystickGUID = APIUtil.apiGetFunctionAddress((FunctionProvider)GLFW.GLFW, "glfwGetJoystickGUID");
/*  778 */     public static final long SetJoystickUserPointer = APIUtil.apiGetFunctionAddress((FunctionProvider)GLFW.GLFW, "glfwSetJoystickUserPointer");
/*  779 */     public static final long GetJoystickUserPointer = APIUtil.apiGetFunctionAddress((FunctionProvider)GLFW.GLFW, "glfwGetJoystickUserPointer");
/*  780 */     public static final long JoystickIsGamepad = APIUtil.apiGetFunctionAddress((FunctionProvider)GLFW.GLFW, "glfwJoystickIsGamepad");
/*  781 */     public static final long SetJoystickCallback = APIUtil.apiGetFunctionAddress((FunctionProvider)GLFW.GLFW, "glfwSetJoystickCallback");
/*  782 */     public static final long UpdateGamepadMappings = APIUtil.apiGetFunctionAddress((FunctionProvider)GLFW.GLFW, "glfwUpdateGamepadMappings");
/*  783 */     public static final long GetGamepadName = APIUtil.apiGetFunctionAddress((FunctionProvider)GLFW.GLFW, "glfwGetGamepadName");
/*  784 */     public static final long GetGamepadState = APIUtil.apiGetFunctionAddress((FunctionProvider)GLFW.GLFW, "glfwGetGamepadState");
/*  785 */     public static final long SetClipboardString = APIUtil.apiGetFunctionAddress((FunctionProvider)GLFW.GLFW, "glfwSetClipboardString");
/*  786 */     public static final long GetClipboardString = APIUtil.apiGetFunctionAddress((FunctionProvider)GLFW.GLFW, "glfwGetClipboardString");
/*  787 */     public static final long GetTime = APIUtil.apiGetFunctionAddress((FunctionProvider)GLFW.GLFW, "glfwGetTime");
/*  788 */     public static final long SetTime = APIUtil.apiGetFunctionAddress((FunctionProvider)GLFW.GLFW, "glfwSetTime");
/*  789 */     public static final long GetTimerValue = APIUtil.apiGetFunctionAddress((FunctionProvider)GLFW.GLFW, "glfwGetTimerValue");
/*  790 */     public static final long GetTimerFrequency = APIUtil.apiGetFunctionAddress((FunctionProvider)GLFW.GLFW, "glfwGetTimerFrequency");
/*  791 */     public static final long MakeContextCurrent = APIUtil.apiGetFunctionAddress((FunctionProvider)GLFW.GLFW, "glfwMakeContextCurrent");
/*  792 */     public static final long GetCurrentContext = APIUtil.apiGetFunctionAddress((FunctionProvider)GLFW.GLFW, "glfwGetCurrentContext");
/*  793 */     public static final long SwapBuffers = APIUtil.apiGetFunctionAddress((FunctionProvider)GLFW.GLFW, "glfwSwapBuffers");
/*  794 */     public static final long SwapInterval = APIUtil.apiGetFunctionAddress((FunctionProvider)GLFW.GLFW, "glfwSwapInterval");
/*  795 */     public static final long ExtensionSupported = APIUtil.apiGetFunctionAddress((FunctionProvider)GLFW.GLFW, "glfwExtensionSupported");
/*  796 */     public static final long GetProcAddress = APIUtil.apiGetFunctionAddress((FunctionProvider)GLFW.GLFW, "glfwGetProcAddress");
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static SharedLibrary getLibrary() {
/*  802 */     return GLFW;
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
/*      */   @NativeType("int")
/*      */   public static boolean glfwInit() {
/*  829 */     long __functionAddress = Functions.Init;
/*  830 */     return (JNI.invokeI(__functionAddress) != 0);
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
/*      */   public static void glfwTerminate() {
/*  854 */     long __functionAddress = Functions.Terminate;
/*  855 */     JNI.invokeV(__functionAddress);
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
/*      */   public static void glfwInitHint(int hint, int value) {
/*  882 */     long __functionAddress = Functions.InitHint;
/*  883 */     JNI.invokeV(hint, value, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void nglfwGetVersion(long major, long minor, long rev) {
/*  890 */     long __functionAddress = Functions.GetVersion;
/*  891 */     JNI.invokePPPV(major, minor, rev, __functionAddress);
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
/*      */   public static void glfwGetVersion(@Nullable @NativeType("int *") IntBuffer major, @Nullable @NativeType("int *") IntBuffer minor, @Nullable @NativeType("int *") IntBuffer rev) {
/*  914 */     if (Checks.CHECKS) {
/*  915 */       Checks.checkSafe(major, 1);
/*  916 */       Checks.checkSafe(minor, 1);
/*  917 */       Checks.checkSafe(rev, 1);
/*      */     } 
/*  919 */     nglfwGetVersion(MemoryUtil.memAddressSafe(major), MemoryUtil.memAddressSafe(minor), MemoryUtil.memAddressSafe(rev));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static long nglfwGetVersionString() {
/*  926 */     long __functionAddress = Functions.GetVersionString;
/*  927 */     return JNI.invokeP(__functionAddress);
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
/*      */   @NativeType("char const *")
/*      */   public static String glfwGetVersionString() {
/*  952 */     long __result = nglfwGetVersionString();
/*  953 */     return MemoryUtil.memASCII(__result);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static int nglfwGetError(long description) {
/*  960 */     long __functionAddress = Functions.GetError;
/*  961 */     return JNI.invokePI(description, __functionAddress);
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
/*      */   public static int glfwGetError(@Nullable @NativeType("char const **") PointerBuffer description) {
/*  986 */     if (Checks.CHECKS) {
/*  987 */       Checks.checkSafe((CustomBuffer)description, 1);
/*      */     }
/*  989 */     return nglfwGetError(MemoryUtil.memAddressSafe((Pointer)description));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static long nglfwSetErrorCallback(long cbfun) {
/*  996 */     long __functionAddress = Functions.SetErrorCallback;
/*  997 */     return JNI.invokePP(cbfun, __functionAddress);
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
/*      */   @Nullable
/*      */   @NativeType("GLFWerrorfun")
/*      */   public static GLFWErrorCallback glfwSetErrorCallback(@Nullable @NativeType("GLFWerrorfun") GLFWErrorCallbackI cbfun) {
/* 1029 */     return GLFWErrorCallback.createSafe(nglfwSetErrorCallback(MemoryUtil.memAddressSafe((Pointer)cbfun)));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static long nglfwGetMonitors(long count) {
/* 1040 */     long __functionAddress = Functions.GetMonitors;
/* 1041 */     return JNI.invokePP(count, __functionAddress);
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
/*      */   @Nullable
/*      */   @NativeType("GLFWmonitor **")
/*      */   public static PointerBuffer glfwGetMonitors() {
/* 1060 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/* 1061 */     IntBuffer count = stack.callocInt(1);
/*      */     try {
/* 1063 */       long __result = nglfwGetMonitors(MemoryUtil.memAddress(count));
/* 1064 */       return MemoryUtil.memPointerBufferSafe(__result, count.get(0));
/*      */     } finally {
/* 1066 */       stack.setPointer(stackPointer);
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
/*      */   @NativeType("GLFWmonitor *")
/*      */   public static long glfwGetPrimaryMonitor() {
/* 1085 */     long __functionAddress = Functions.GetPrimaryMonitor;
/* 1086 */     return JNI.invokeP(__functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void nglfwGetMonitorPos(long monitor, long xpos, long ypos) {
/* 1093 */     long __functionAddress = Functions.GetMonitorPos;
/* 1094 */     if (Checks.CHECKS) {
/* 1095 */       Checks.check(monitor);
/*      */     }
/* 1097 */     JNI.invokePPPV(monitor, xpos, ypos, __functionAddress);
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
/*      */   public static void glfwGetMonitorPos(@NativeType("GLFWmonitor *") long monitor, @Nullable @NativeType("int *") IntBuffer xpos, @Nullable @NativeType("int *") IntBuffer ypos) {
/* 1114 */     if (Checks.CHECKS) {
/* 1115 */       Checks.checkSafe(xpos, 1);
/* 1116 */       Checks.checkSafe(ypos, 1);
/*      */     } 
/* 1118 */     nglfwGetMonitorPos(monitor, MemoryUtil.memAddressSafe(xpos), MemoryUtil.memAddressSafe(ypos));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void nglfwGetMonitorWorkarea(long monitor, long xpos, long ypos, long width, long height) {
/* 1125 */     long __functionAddress = Functions.GetMonitorWorkarea;
/* 1126 */     if (Checks.CHECKS) {
/* 1127 */       Checks.check(monitor);
/*      */     }
/* 1129 */     JNI.invokePPPPPV(monitor, xpos, ypos, width, height, __functionAddress);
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
/*      */   public static void glfwGetMonitorWorkarea(@NativeType("GLFWmonitor *") long monitor, @Nullable @NativeType("int *") IntBuffer xpos, @Nullable @NativeType("int *") IntBuffer ypos, @Nullable @NativeType("int *") IntBuffer width, @Nullable @NativeType("int *") IntBuffer height) {
/* 1152 */     if (Checks.CHECKS) {
/* 1153 */       Checks.checkSafe(xpos, 1);
/* 1154 */       Checks.checkSafe(ypos, 1);
/* 1155 */       Checks.checkSafe(width, 1);
/* 1156 */       Checks.checkSafe(height, 1);
/*      */     } 
/* 1158 */     nglfwGetMonitorWorkarea(monitor, MemoryUtil.memAddressSafe(xpos), MemoryUtil.memAddressSafe(ypos), MemoryUtil.memAddressSafe(width), MemoryUtil.memAddressSafe(height));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void nglfwGetMonitorPhysicalSize(long monitor, long widthMM, long heightMM) {
/* 1165 */     long __functionAddress = Functions.GetMonitorPhysicalSize;
/* 1166 */     if (Checks.CHECKS) {
/* 1167 */       Checks.check(monitor);
/*      */     }
/* 1169 */     JNI.invokePPPV(monitor, widthMM, heightMM, __functionAddress);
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
/*      */   public static void glfwGetMonitorPhysicalSize(@NativeType("GLFWmonitor *") long monitor, @Nullable @NativeType("int *") IntBuffer widthMM, @Nullable @NativeType("int *") IntBuffer heightMM) {
/* 1195 */     if (Checks.CHECKS) {
/* 1196 */       Checks.checkSafe(widthMM, 1);
/* 1197 */       Checks.checkSafe(heightMM, 1);
/*      */     } 
/* 1199 */     nglfwGetMonitorPhysicalSize(monitor, MemoryUtil.memAddressSafe(widthMM), MemoryUtil.memAddressSafe(heightMM));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void nglfwGetMonitorContentScale(long monitor, long xscale, long yscale) {
/* 1206 */     long __functionAddress = Functions.GetMonitorContentScale;
/* 1207 */     if (Checks.CHECKS) {
/* 1208 */       Checks.check(monitor);
/*      */     }
/* 1210 */     JNI.invokePPPV(monitor, xscale, yscale, __functionAddress);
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
/*      */   public static void glfwGetMonitorContentScale(@NativeType("GLFWmonitor *") long monitor, @Nullable @NativeType("float *") FloatBuffer xscale, @Nullable @NativeType("float *") FloatBuffer yscale) {
/* 1233 */     if (Checks.CHECKS) {
/* 1234 */       Checks.checkSafe(xscale, 1);
/* 1235 */       Checks.checkSafe(yscale, 1);
/*      */     } 
/* 1237 */     nglfwGetMonitorContentScale(monitor, MemoryUtil.memAddressSafe(xscale), MemoryUtil.memAddressSafe(yscale));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static long nglfwGetMonitorName(long monitor) {
/* 1244 */     long __functionAddress = Functions.GetMonitorName;
/* 1245 */     if (Checks.CHECKS) {
/* 1246 */       Checks.check(monitor);
/*      */     }
/* 1248 */     return JNI.invokePP(monitor, __functionAddress);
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
/*      */   @Nullable
/*      */   @NativeType("char const *")
/*      */   public static String glfwGetMonitorName(@NativeType("GLFWmonitor *") long monitor) {
/* 1269 */     long __result = nglfwGetMonitorName(monitor);
/* 1270 */     return MemoryUtil.memUTF8Safe(__result);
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
/*      */   public static void glfwSetMonitorUserPointer(@NativeType("GLFWmonitor *") long monitor, @NativeType("void *") long pointer) {
/* 1291 */     long __functionAddress = Functions.SetMonitorUserPointer;
/* 1292 */     if (Checks.CHECKS) {
/* 1293 */       Checks.check(monitor);
/* 1294 */       Checks.check(pointer);
/*      */     } 
/* 1296 */     JNI.invokePPV(monitor, pointer, __functionAddress);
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
/*      */   @NativeType("void *")
/*      */   public static long glfwGetMonitorUserPointer(@NativeType("GLFWmonitor *") long monitor) {
/* 1316 */     long __functionAddress = Functions.GetMonitorUserPointer;
/* 1317 */     if (Checks.CHECKS) {
/* 1318 */       Checks.check(monitor);
/*      */     }
/* 1320 */     return JNI.invokePP(monitor, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static long nglfwSetMonitorCallback(long cbfun) {
/* 1327 */     long __functionAddress = Functions.SetMonitorCallback;
/* 1328 */     return JNI.invokePP(cbfun, __functionAddress);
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
/*      */   @Nullable
/*      */   @NativeType("GLFWmonitorfun")
/*      */   public static GLFWMonitorCallback glfwSetMonitorCallback(@Nullable @NativeType("GLFWmonitorfun") GLFWMonitorCallbackI cbfun) {
/* 1346 */     return GLFWMonitorCallback.createSafe(nglfwSetMonitorCallback(MemoryUtil.memAddressSafe((Pointer)cbfun)));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static long nglfwGetVideoModes(long monitor, long count) {
/* 1357 */     long __functionAddress = Functions.GetVideoModes;
/* 1358 */     if (Checks.CHECKS) {
/* 1359 */       Checks.check(monitor);
/*      */     }
/* 1361 */     return JNI.invokePPP(monitor, count, __functionAddress);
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
/*      */   @Nullable
/*      */   @NativeType("GLFWvidmode const *")
/*      */   public static GLFWVidMode.Buffer glfwGetVideoModes(@NativeType("GLFWmonitor *") long monitor) {
/* 1382 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/* 1383 */     IntBuffer count = stack.callocInt(1);
/*      */     try {
/* 1385 */       long __result = nglfwGetVideoModes(monitor, MemoryUtil.memAddress(count));
/* 1386 */       return GLFWVidMode.createSafe(__result, count.get(0));
/*      */     } finally {
/* 1388 */       stack.setPointer(stackPointer);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static long nglfwGetVideoMode(long monitor) {
/* 1396 */     long __functionAddress = Functions.GetVideoMode;
/* 1397 */     if (Checks.CHECKS) {
/* 1398 */       Checks.check(monitor);
/*      */     }
/* 1400 */     return JNI.invokePP(monitor, __functionAddress);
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
/*      */   @Nullable
/*      */   @NativeType("GLFWvidmode const *")
/*      */   public static GLFWVidMode glfwGetVideoMode(@NativeType("GLFWmonitor *") long monitor) {
/* 1421 */     long __result = nglfwGetVideoMode(monitor);
/* 1422 */     return GLFWVidMode.createSafe(__result);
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
/*      */   public static void glfwSetGamma(@NativeType("GLFWmonitor *") long monitor, float gamma) {
/* 1451 */     long __functionAddress = Functions.SetGamma;
/* 1452 */     if (Checks.CHECKS) {
/* 1453 */       Checks.check(monitor);
/*      */     }
/* 1455 */     JNI.invokePV(monitor, gamma, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static long nglfwGetGammaRamp(long monitor) {
/* 1462 */     long __functionAddress = Functions.GetGammaRamp;
/* 1463 */     if (Checks.CHECKS) {
/* 1464 */       Checks.check(monitor);
/*      */     }
/* 1466 */     return JNI.invokePP(monitor, __functionAddress);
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
/*      */   @Nullable
/*      */   @NativeType("GLFWgammaramp const *")
/*      */   public static GLFWGammaRamp glfwGetGammaRamp(@NativeType("GLFWmonitor *") long monitor) {
/* 1492 */     long __result = nglfwGetGammaRamp(monitor);
/* 1493 */     return GLFWGammaRamp.createSafe(__result);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void nglfwSetGammaRamp(long monitor, long ramp) {
/* 1500 */     long __functionAddress = Functions.SetGammaRamp;
/* 1501 */     if (Checks.CHECKS) {
/* 1502 */       Checks.check(monitor);
/* 1503 */       GLFWGammaRamp.validate(ramp);
/*      */     } 
/* 1505 */     JNI.invokePPV(monitor, ramp, __functionAddress);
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
/*      */   public static void glfwSetGammaRamp(@NativeType("GLFWmonitor *") long monitor, @NativeType("GLFWgammaramp const *") GLFWGammaRamp ramp) {
/* 1535 */     nglfwSetGammaRamp(monitor, ramp.address());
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
/*      */   public static void glfwDefaultWindowHints() {
/* 1548 */     long __functionAddress = Functions.DefaultWindowHints;
/* 1549 */     JNI.invokeV(__functionAddress);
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
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glfwWindowHint(int hint, int value) {
/* 1619 */     long __functionAddress = Functions.WindowHint;
/* 1620 */     JNI.invokeV(hint, value, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void nglfwWindowHintString(int hint, long value) {
/* 1627 */     long __functionAddress = Functions.WindowHintString;
/* 1628 */     JNI.invokePV(hint, value, __functionAddress);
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
/*      */   public static void glfwWindowHintString(int hint, @NativeType("char const *") ByteBuffer value) {
/* 1662 */     if (Checks.CHECKS) {
/* 1663 */       Checks.checkNT1(value);
/*      */     }
/* 1665 */     nglfwWindowHintString(hint, MemoryUtil.memAddress(value));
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
/*      */   public static void glfwWindowHintString(int hint, @NativeType("char const *") CharSequence value) {
/* 1699 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*      */     try {
/* 1701 */       stack.nUTF8(value, true);
/* 1702 */       long valueEncoded = stack.getPointerAddress();
/* 1703 */       nglfwWindowHintString(hint, valueEncoded);
/*      */     } finally {
/* 1705 */       stack.setPointer(stackPointer);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static long nglfwCreateWindow(int width, int height, long title, long monitor, long share) {
/* 1713 */     long __functionAddress = Functions.CreateWindow;
/* 1714 */     return JNI.invokePPPP(width, height, title, monitor, share, __functionAddress);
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
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("GLFWwindow *")
/*      */   public static long glfwCreateWindow(int width, int height, @NativeType("char const *") ByteBuffer title, @NativeType("GLFWmonitor *") long monitor, @NativeType("GLFWwindow *") long share) {
/* 1801 */     EventLoop.OffScreen.check();
/* 1802 */     if (Checks.CHECKS) {
/* 1803 */       Checks.checkNT1(title);
/*      */     }
/* 1805 */     return nglfwCreateWindow(width, height, MemoryUtil.memAddress(title), monitor, share);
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
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("GLFWwindow *")
/*      */   public static long glfwCreateWindow(int width, int height, @NativeType("char const *") CharSequence title, @NativeType("GLFWmonitor *") long monitor, @NativeType("GLFWwindow *") long share) {
/* 1892 */     EventLoop.OffScreen.check();
/* 1893 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*      */     try {
/* 1895 */       stack.nUTF8(title, true);
/* 1896 */       long titleEncoded = stack.getPointerAddress();
/* 1897 */       return nglfwCreateWindow(width, height, titleEncoded, monitor, share);
/*      */     } finally {
/* 1899 */       stack.setPointer(stackPointer);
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
/*      */   public static void glfwDestroyWindow(@NativeType("GLFWwindow *") long window) {
/* 1923 */     long __functionAddress = Functions.DestroyWindow;
/* 1924 */     JNI.invokePV(window, __functionAddress);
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
/*      */   @NativeType("int")
/*      */   public static boolean glfwWindowShouldClose(@NativeType("GLFWwindow *") long window) {
/* 1942 */     long __functionAddress = Functions.WindowShouldClose;
/* 1943 */     if (Checks.CHECKS) {
/* 1944 */       Checks.check(window);
/*      */     }
/* 1946 */     return (JNI.invokePI(window, __functionAddress) != 0);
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
/*      */   public static void glfwSetWindowShouldClose(@NativeType("GLFWwindow *") long window, @NativeType("int") boolean value) {
/* 1963 */     long __functionAddress = Functions.SetWindowShouldClose;
/* 1964 */     if (Checks.CHECKS) {
/* 1965 */       Checks.check(window);
/*      */     }
/* 1967 */     JNI.invokePV(window, value ? 1 : 0, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void nglfwSetWindowTitle(long window, long title) {
/* 1974 */     long __functionAddress = Functions.SetWindowTitle;
/* 1975 */     if (Checks.CHECKS) {
/* 1976 */       Checks.check(window);
/*      */     }
/* 1978 */     JNI.invokePPV(window, title, __functionAddress);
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
/*      */   public static void glfwSetWindowTitle(@NativeType("GLFWwindow *") long window, @NativeType("char const *") ByteBuffer title) {
/* 1994 */     if (Checks.CHECKS) {
/* 1995 */       Checks.checkNT1(title);
/*      */     }
/* 1997 */     nglfwSetWindowTitle(window, MemoryUtil.memAddress(title));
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
/*      */   public static void glfwSetWindowTitle(@NativeType("GLFWwindow *") long window, @NativeType("char const *") CharSequence title) {
/* 2013 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*      */     try {
/* 2015 */       stack.nUTF8(title, true);
/* 2016 */       long titleEncoded = stack.getPointerAddress();
/* 2017 */       nglfwSetWindowTitle(window, titleEncoded);
/*      */     } finally {
/* 2019 */       stack.setPointer(stackPointer);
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
/*      */   public static void nglfwSetWindowIcon(long window, int count, long images) {
/* 2031 */     long __functionAddress = Functions.SetWindowIcon;
/* 2032 */     if (Checks.CHECKS) {
/* 2033 */       Checks.check(window);
/* 2034 */       if (images != 0L) GLFWImage.validate(images, count); 
/*      */     } 
/* 2036 */     JNI.invokePPV(window, count, images, __functionAddress);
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
/*      */   public static void glfwSetWindowIcon(@NativeType("GLFWwindow *") long window, @Nullable @NativeType("GLFWimage const *") GLFWImage.Buffer images) {
/* 2068 */     nglfwSetWindowIcon(window, Checks.remainingSafe((CustomBuffer)images), MemoryUtil.memAddressSafe((Pointer)images));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void nglfwGetWindowPos(long window, long xpos, long ypos) {
/* 2075 */     long __functionAddress = Functions.GetWindowPos;
/* 2076 */     if (Checks.CHECKS) {
/* 2077 */       Checks.check(window);
/*      */     }
/* 2079 */     JNI.invokePPPV(window, xpos, ypos, __functionAddress);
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
/*      */   public static void glfwGetWindowPos(@NativeType("GLFWwindow *") long window, @Nullable @NativeType("int *") IntBuffer xpos, @Nullable @NativeType("int *") IntBuffer ypos) {
/* 2101 */     if (Checks.CHECKS) {
/* 2102 */       Checks.checkSafe(xpos, 1);
/* 2103 */       Checks.checkSafe(ypos, 1);
/*      */     } 
/* 2105 */     nglfwGetWindowPos(window, MemoryUtil.memAddressSafe(xpos), MemoryUtil.memAddressSafe(ypos));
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
/*      */   public static void glfwSetWindowPos(@NativeType("GLFWwindow *") long window, int xpos, int ypos) {
/* 2133 */     long __functionAddress = Functions.SetWindowPos;
/* 2134 */     if (Checks.CHECKS) {
/* 2135 */       Checks.check(window);
/*      */     }
/* 2137 */     JNI.invokePV(window, xpos, ypos, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void nglfwGetWindowSize(long window, long width, long height) {
/* 2144 */     long __functionAddress = Functions.GetWindowSize;
/* 2145 */     if (Checks.CHECKS) {
/* 2146 */       Checks.check(window);
/*      */     }
/* 2148 */     JNI.invokePPPV(window, width, height, __functionAddress);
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
/*      */   public static void glfwGetWindowSize(@NativeType("GLFWwindow *") long window, @Nullable @NativeType("int *") IntBuffer width, @Nullable @NativeType("int *") IntBuffer height) {
/* 2166 */     if (Checks.CHECKS) {
/* 2167 */       Checks.checkSafe(width, 1);
/* 2168 */       Checks.checkSafe(height, 1);
/*      */     } 
/* 2170 */     nglfwGetWindowSize(window, MemoryUtil.memAddressSafe(width), MemoryUtil.memAddressSafe(height));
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
/*      */   public static void glfwSetWindowSizeLimits(@NativeType("GLFWwindow *") long window, int minwidth, int minheight, int maxwidth, int maxheight) {
/* 2199 */     long __functionAddress = Functions.SetWindowSizeLimits;
/* 2200 */     if (Checks.CHECKS) {
/* 2201 */       Checks.check(window);
/*      */     }
/* 2203 */     JNI.invokePV(window, minwidth, minheight, maxwidth, maxheight, __functionAddress);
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
/*      */   public static void glfwSetWindowAspectRatio(@NativeType("GLFWwindow *") long window, int numer, int denom) {
/* 2233 */     long __functionAddress = Functions.SetWindowAspectRatio;
/* 2234 */     if (Checks.CHECKS) {
/* 2235 */       Checks.check(window);
/*      */     }
/* 2237 */     JNI.invokePV(window, numer, denom, __functionAddress);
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
/*      */   public static void glfwSetWindowSize(@NativeType("GLFWwindow *") long window, int width, int height) {
/* 2266 */     long __functionAddress = Functions.SetWindowSize;
/* 2267 */     if (Checks.CHECKS) {
/* 2268 */       Checks.check(window);
/*      */     }
/* 2270 */     JNI.invokePV(window, width, height, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void nglfwGetFramebufferSize(long window, long width, long height) {
/* 2277 */     long __functionAddress = Functions.GetFramebufferSize;
/* 2278 */     if (Checks.CHECKS) {
/* 2279 */       Checks.check(window);
/*      */     }
/* 2281 */     JNI.invokePPPV(window, width, height, __functionAddress);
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
/*      */   public static void glfwGetFramebufferSize(@NativeType("GLFWwindow *") long window, @Nullable @NativeType("int *") IntBuffer width, @Nullable @NativeType("int *") IntBuffer height) {
/* 2299 */     if (Checks.CHECKS) {
/* 2300 */       Checks.checkSafe(width, 1);
/* 2301 */       Checks.checkSafe(height, 1);
/*      */     } 
/* 2303 */     nglfwGetFramebufferSize(window, MemoryUtil.memAddressSafe(width), MemoryUtil.memAddressSafe(height));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void nglfwGetWindowFrameSize(long window, long left, long top, long right, long bottom) {
/* 2310 */     long __functionAddress = Functions.GetWindowFrameSize;
/* 2311 */     if (Checks.CHECKS) {
/* 2312 */       Checks.check(window);
/*      */     }
/* 2314 */     JNI.invokePPPPPV(window, left, top, right, bottom, __functionAddress);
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
/*      */   public static void glfwGetWindowFrameSize(@NativeType("GLFWwindow *") long window, @Nullable @NativeType("int *") IntBuffer left, @Nullable @NativeType("int *") IntBuffer top, @Nullable @NativeType("int *") IntBuffer right, @Nullable @NativeType("int *") IntBuffer bottom) {
/* 2338 */     if (Checks.CHECKS) {
/* 2339 */       Checks.checkSafe(left, 1);
/* 2340 */       Checks.checkSafe(top, 1);
/* 2341 */       Checks.checkSafe(right, 1);
/* 2342 */       Checks.checkSafe(bottom, 1);
/*      */     } 
/* 2344 */     nglfwGetWindowFrameSize(window, MemoryUtil.memAddressSafe(left), MemoryUtil.memAddressSafe(top), MemoryUtil.memAddressSafe(right), MemoryUtil.memAddressSafe(bottom));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void nglfwGetWindowContentScale(long window, long xscale, long yscale) {
/* 2351 */     long __functionAddress = Functions.GetWindowContentScale;
/* 2352 */     if (Checks.CHECKS) {
/* 2353 */       Checks.check(window);
/*      */     }
/* 2355 */     JNI.invokePPPV(window, xscale, yscale, __functionAddress);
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
/*      */   public static void glfwGetWindowContentScale(@NativeType("GLFWwindow *") long window, @Nullable @NativeType("float *") FloatBuffer xscale, @Nullable @NativeType("float *") FloatBuffer yscale) {
/* 2376 */     if (Checks.CHECKS) {
/* 2377 */       Checks.checkSafe(xscale, 1);
/* 2378 */       Checks.checkSafe(yscale, 1);
/*      */     } 
/* 2380 */     nglfwGetWindowContentScale(window, MemoryUtil.memAddressSafe(xscale), MemoryUtil.memAddressSafe(yscale));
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
/*      */   public static float glfwGetWindowOpacity(@NativeType("GLFWwindow *") long window) {
/* 2404 */     long __functionAddress = Functions.GetWindowOpacity;
/* 2405 */     if (Checks.CHECKS) {
/* 2406 */       Checks.check(window);
/*      */     }
/* 2408 */     return JNI.invokePF(window, __functionAddress);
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
/*      */   public static void glfwSetWindowOpacity(@NativeType("GLFWwindow *") long window, float opacity) {
/* 2432 */     long __functionAddress = Functions.SetWindowOpacity;
/* 2433 */     if (Checks.CHECKS) {
/* 2434 */       Checks.check(window);
/*      */     }
/* 2436 */     JNI.invokePV(window, opacity, __functionAddress);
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
/*      */   public static void glfwIconifyWindow(@NativeType("GLFWwindow *") long window) {
/* 2458 */     long __functionAddress = Functions.IconifyWindow;
/* 2459 */     if (Checks.CHECKS) {
/* 2460 */       Checks.check(window);
/*      */     }
/* 2462 */     JNI.invokePV(window, __functionAddress);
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
/*      */   public static void glfwRestoreWindow(@NativeType("GLFWwindow *") long window) {
/* 2479 */     long __functionAddress = Functions.RestoreWindow;
/* 2480 */     if (Checks.CHECKS) {
/* 2481 */       Checks.check(window);
/*      */     }
/* 2483 */     JNI.invokePV(window, __functionAddress);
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
/*      */   public static void glfwMaximizeWindow(@NativeType("GLFWwindow *") long window) {
/* 2500 */     long __functionAddress = Functions.MaximizeWindow;
/* 2501 */     if (Checks.CHECKS) {
/* 2502 */       Checks.check(window);
/*      */     }
/* 2504 */     JNI.invokePV(window, __functionAddress);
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
/*      */   public static void glfwShowWindow(@NativeType("GLFWwindow *") long window) {
/* 2522 */     long __functionAddress = Functions.ShowWindow;
/* 2523 */     EventLoop.OnScreen.check();
/* 2524 */     if (Checks.CHECKS) {
/* 2525 */       Checks.check(window);
/*      */     }
/* 2527 */     JNI.invokePV(window, __functionAddress);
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
/*      */   public static void glfwHideWindow(@NativeType("GLFWwindow *") long window) {
/* 2542 */     long __functionAddress = Functions.HideWindow;
/* 2543 */     if (Checks.CHECKS) {
/* 2544 */       Checks.check(window);
/*      */     }
/* 2546 */     JNI.invokePV(window, __functionAddress);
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
/*      */   public static void glfwFocusWindow(@NativeType("GLFWwindow *") long window) {
/* 2575 */     long __functionAddress = Functions.FocusWindow;
/* 2576 */     if (Checks.CHECKS) {
/* 2577 */       Checks.check(window);
/*      */     }
/* 2579 */     JNI.invokePV(window, __functionAddress);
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
/*      */   public static void glfwRequestWindowAttention(@NativeType("GLFWwindow *") long window) {
/* 2604 */     long __functionAddress = Functions.RequestWindowAttention;
/* 2605 */     if (Checks.CHECKS) {
/* 2606 */       Checks.check(window);
/*      */     }
/* 2608 */     JNI.invokePV(window, __functionAddress);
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
/*      */   @NativeType("GLFWmonitor *")
/*      */   public static long glfwGetWindowMonitor(@NativeType("GLFWwindow *") long window) {
/* 2626 */     long __functionAddress = Functions.GetWindowMonitor;
/* 2627 */     if (Checks.CHECKS) {
/* 2628 */       Checks.check(window);
/*      */     }
/* 2630 */     return JNI.invokePP(window, __functionAddress);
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
/*      */   public static void glfwSetWindowMonitor(@NativeType("GLFWwindow *") long window, @NativeType("GLFWmonitor *") long monitor, int xpos, int ypos, int width, int height, int refreshRate) {
/* 2670 */     long __functionAddress = Functions.SetWindowMonitor;
/* 2671 */     if (Checks.CHECKS) {
/* 2672 */       Checks.check(window);
/*      */     }
/* 2674 */     JNI.invokePPV(window, monitor, xpos, ypos, width, height, refreshRate, __functionAddress);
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
/*      */   public static int glfwGetWindowAttrib(@NativeType("GLFWwindow *") long window, int attrib) {
/* 2697 */     long __functionAddress = Functions.GetWindowAttrib;
/* 2698 */     if (Checks.CHECKS) {
/* 2699 */       Checks.check(window);
/*      */     }
/* 2701 */     return JNI.invokePI(window, attrib, __functionAddress);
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
/*      */   public static void glfwSetWindowAttrib(@NativeType("GLFWwindow *") long window, int attrib, int value) {
/* 2724 */     long __functionAddress = Functions.SetWindowAttrib;
/* 2725 */     if (Checks.CHECKS) {
/* 2726 */       Checks.check(window);
/*      */     }
/* 2728 */     JNI.invokePV(window, attrib, value, __functionAddress);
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
/*      */   public static void glfwSetWindowUserPointer(@NativeType("GLFWwindow *") long window, @NativeType("void *") long pointer) {
/* 2744 */     long __functionAddress = Functions.SetWindowUserPointer;
/* 2745 */     if (Checks.CHECKS) {
/* 2746 */       Checks.check(window);
/*      */     }
/* 2748 */     JNI.invokePPV(window, pointer, __functionAddress);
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
/*      */   @NativeType("void *")
/*      */   public static long glfwGetWindowUserPointer(@NativeType("GLFWwindow *") long window) {
/* 2764 */     long __functionAddress = Functions.GetWindowUserPointer;
/* 2765 */     if (Checks.CHECKS) {
/* 2766 */       Checks.check(window);
/*      */     }
/* 2768 */     return JNI.invokePP(window, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static long nglfwSetWindowPosCallback(long window, long cbfun) {
/* 2775 */     long __functionAddress = Functions.SetWindowPosCallback;
/* 2776 */     if (Checks.CHECKS) {
/* 2777 */       Checks.check(window);
/*      */     }
/* 2779 */     return JNI.invokePPP(window, cbfun, __functionAddress);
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
/*      */   @Nullable
/*      */   @NativeType("GLFWwindowposfun")
/*      */   public static GLFWWindowPosCallback glfwSetWindowPosCallback(@NativeType("GLFWwindow *") long window, @Nullable @NativeType("GLFWwindowposfun") GLFWWindowPosCallbackI cbfun) {
/* 2804 */     return GLFWWindowPosCallback.createSafe(nglfwSetWindowPosCallback(window, MemoryUtil.memAddressSafe((Pointer)cbfun)));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static long nglfwSetWindowSizeCallback(long window, long cbfun) {
/* 2811 */     long __functionAddress = Functions.SetWindowSizeCallback;
/* 2812 */     if (Checks.CHECKS) {
/* 2813 */       Checks.check(window);
/*      */     }
/* 2815 */     return JNI.invokePPP(window, cbfun, __functionAddress);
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
/*      */   @Nullable
/*      */   @NativeType("GLFWwindowsizefun")
/*      */   public static GLFWWindowSizeCallback glfwSetWindowSizeCallback(@NativeType("GLFWwindow *") long window, @Nullable @NativeType("GLFWwindowsizefun") GLFWWindowSizeCallbackI cbfun) {
/* 2835 */     return GLFWWindowSizeCallback.createSafe(nglfwSetWindowSizeCallback(window, MemoryUtil.memAddressSafe((Pointer)cbfun)));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static long nglfwSetWindowCloseCallback(long window, long cbfun) {
/* 2842 */     long __functionAddress = Functions.SetWindowCloseCallback;
/* 2843 */     if (Checks.CHECKS) {
/* 2844 */       Checks.check(window);
/*      */     }
/* 2846 */     return JNI.invokePPP(window, cbfun, __functionAddress);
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
/*      */   @Nullable
/*      */   @NativeType("GLFWwindowclosefun")
/*      */   public static GLFWWindowCloseCallback glfwSetWindowCloseCallback(@NativeType("GLFWwindow *") long window, @Nullable @NativeType("GLFWwindowclosefun") GLFWWindowCloseCallbackI cbfun) {
/* 2875 */     return GLFWWindowCloseCallback.createSafe(nglfwSetWindowCloseCallback(window, MemoryUtil.memAddressSafe((Pointer)cbfun)));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static long nglfwSetWindowRefreshCallback(long window, long cbfun) {
/* 2882 */     long __functionAddress = Functions.SetWindowRefreshCallback;
/* 2883 */     if (Checks.CHECKS) {
/* 2884 */       Checks.check(window);
/*      */     }
/* 2886 */     return JNI.invokePPP(window, cbfun, __functionAddress);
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
/*      */   @Nullable
/*      */   @NativeType("GLFWwindowrefreshfun")
/*      */   public static GLFWWindowRefreshCallback glfwSetWindowRefreshCallback(@NativeType("GLFWwindow *") long window, @Nullable @NativeType("GLFWwindowrefreshfun") GLFWWindowRefreshCallbackI cbfun) {
/* 2909 */     return GLFWWindowRefreshCallback.createSafe(nglfwSetWindowRefreshCallback(window, MemoryUtil.memAddressSafe((Pointer)cbfun)));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static long nglfwSetWindowFocusCallback(long window, long cbfun) {
/* 2916 */     long __functionAddress = Functions.SetWindowFocusCallback;
/* 2917 */     if (Checks.CHECKS) {
/* 2918 */       Checks.check(window);
/*      */     }
/* 2920 */     return JNI.invokePPP(window, cbfun, __functionAddress);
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
/*      */   @Nullable
/*      */   @NativeType("GLFWwindowfocusfun")
/*      */   public static GLFWWindowFocusCallback glfwSetWindowFocusCallback(@NativeType("GLFWwindow *") long window, @Nullable @NativeType("GLFWwindowfocusfun") GLFWWindowFocusCallbackI cbfun) {
/* 2942 */     return GLFWWindowFocusCallback.createSafe(nglfwSetWindowFocusCallback(window, MemoryUtil.memAddressSafe((Pointer)cbfun)));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static long nglfwSetWindowIconifyCallback(long window, long cbfun) {
/* 2949 */     long __functionAddress = Functions.SetWindowIconifyCallback;
/* 2950 */     if (Checks.CHECKS) {
/* 2951 */       Checks.check(window);
/*      */     }
/* 2953 */     return JNI.invokePPP(window, cbfun, __functionAddress);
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
/*      */   @Nullable
/*      */   @NativeType("GLFWwindowiconifyfun")
/*      */   public static GLFWWindowIconifyCallback glfwSetWindowIconifyCallback(@NativeType("GLFWwindow *") long window, @Nullable @NativeType("GLFWwindowiconifyfun") GLFWWindowIconifyCallbackI cbfun) {
/* 2972 */     return GLFWWindowIconifyCallback.createSafe(nglfwSetWindowIconifyCallback(window, MemoryUtil.memAddressSafe((Pointer)cbfun)));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static long nglfwSetWindowMaximizeCallback(long window, long cbfun) {
/* 2979 */     long __functionAddress = Functions.SetWindowMaximizeCallback;
/* 2980 */     if (Checks.CHECKS) {
/* 2981 */       Checks.check(window);
/*      */     }
/* 2983 */     return JNI.invokePPP(window, cbfun, __functionAddress);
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
/*      */   @Nullable
/*      */   @NativeType("GLFWwindowmaximizefun")
/*      */   public static GLFWWindowMaximizeCallback glfwSetWindowMaximizeCallback(@NativeType("GLFWwindow *") long window, @Nullable @NativeType("GLFWwindowmaximizefun") GLFWWindowMaximizeCallbackI cbfun) {
/* 3002 */     return GLFWWindowMaximizeCallback.createSafe(nglfwSetWindowMaximizeCallback(window, MemoryUtil.memAddressSafe((Pointer)cbfun)));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static long nglfwSetFramebufferSizeCallback(long window, long cbfun) {
/* 3009 */     long __functionAddress = Functions.SetFramebufferSizeCallback;
/* 3010 */     if (Checks.CHECKS) {
/* 3011 */       Checks.check(window);
/*      */     }
/* 3013 */     return JNI.invokePPP(window, cbfun, __functionAddress);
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
/*      */   @Nullable
/*      */   @NativeType("GLFWframebuffersizefun")
/*      */   public static GLFWFramebufferSizeCallback glfwSetFramebufferSizeCallback(@NativeType("GLFWwindow *") long window, @Nullable @NativeType("GLFWframebuffersizefun") GLFWFramebufferSizeCallbackI cbfun) {
/* 3032 */     return GLFWFramebufferSizeCallback.createSafe(nglfwSetFramebufferSizeCallback(window, MemoryUtil.memAddressSafe((Pointer)cbfun)));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static long nglfwSetWindowContentScaleCallback(long window, long cbfun) {
/* 3039 */     long __functionAddress = Functions.SetWindowContentScaleCallback;
/* 3040 */     if (Checks.CHECKS) {
/* 3041 */       Checks.check(window);
/*      */     }
/* 3043 */     return JNI.invokePPP(window, cbfun, __functionAddress);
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
/*      */   @Nullable
/*      */   @NativeType("GLFWwindowcontentscalefun")
/*      */   public static GLFWWindowContentScaleCallback glfwSetWindowContentScaleCallback(@NativeType("GLFWwindow *") long window, @Nullable @NativeType("GLFWwindowcontentscalefun") GLFWWindowContentScaleCallbackI cbfun) {
/* 3062 */     return GLFWWindowContentScaleCallback.createSafe(nglfwSetWindowContentScaleCallback(window, MemoryUtil.memAddressSafe((Pointer)cbfun)));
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
/*      */   public static void glfwPollEvents() {
/* 3092 */     long __functionAddress = Functions.PollEvents;
/* 3093 */     EventLoop.OnScreen.check();
/* 3094 */     JNI.invokeV(__functionAddress);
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
/*      */   public static void glfwWaitEvents() {
/* 3127 */     long __functionAddress = Functions.WaitEvents;
/* 3128 */     EventLoop.OnScreen.check();
/* 3129 */     JNI.invokeV(__functionAddress);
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
/*      */   public static void glfwWaitEventsTimeout(double timeout) {
/* 3165 */     long __functionAddress = Functions.WaitEventsTimeout;
/* 3166 */     EventLoop.OnScreen.check();
/* 3167 */     JNI.invokeV(timeout, __functionAddress);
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
/*      */   public static void glfwPostEmptyEvent() {
/* 3180 */     long __functionAddress = Functions.PostEmptyEvent;
/* 3181 */     JNI.invokeV(__functionAddress);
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
/*      */   public static int glfwGetInputMode(@NativeType("GLFWwindow *") long window, int mode) {
/* 3199 */     long __functionAddress = Functions.GetInputMode;
/* 3200 */     if (Checks.CHECKS) {
/* 3201 */       Checks.check(window);
/*      */     }
/* 3203 */     return JNI.invokePI(window, mode, __functionAddress);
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
/*      */   public static void glfwSetInputMode(@NativeType("GLFWwindow *") long window, int mode, int value) {
/* 3245 */     long __functionAddress = Functions.SetInputMode;
/* 3246 */     if (Checks.CHECKS) {
/* 3247 */       Checks.check(window);
/*      */     }
/* 3249 */     JNI.invokePV(window, mode, value, __functionAddress);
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
/*      */   @NativeType("int")
/*      */   public static boolean glfwRawMouseMotionSupported() {
/* 3272 */     long __functionAddress = Functions.RawMouseMotionSupported;
/* 3273 */     return (JNI.invokeI(__functionAddress) != 0);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static long nglfwGetKeyName(int key, int scancode) {
/* 3280 */     long __functionAddress = Functions.GetKeyName;
/* 3281 */     return JNI.invokeP(key, scancode, __functionAddress);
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
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @Nullable
/*      */   @NativeType("char const *")
/*      */   public static String glfwGetKeyName(int key, int scancode) {
/* 3341 */     long __result = nglfwGetKeyName(key, scancode);
/* 3342 */     return MemoryUtil.memUTF8Safe(__result);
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
/*      */   public static int glfwGetKeyScancode(int key) {
/* 3363 */     long __functionAddress = Functions.GetKeyScancode;
/* 3364 */     return JNI.invokeI(key, __functionAddress);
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
/*      */   public static int glfwGetKey(@NativeType("GLFWwindow *") long window, int key) {
/* 3398 */     long __functionAddress = Functions.GetKey;
/* 3399 */     if (Checks.CHECKS) {
/* 3400 */       Checks.check(window);
/*      */     }
/* 3402 */     return JNI.invokePI(window, key, __functionAddress);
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
/*      */   public static int glfwGetMouseButton(@NativeType("GLFWwindow *") long window, int button) {
/* 3424 */     long __functionAddress = Functions.GetMouseButton;
/* 3425 */     if (Checks.CHECKS) {
/* 3426 */       Checks.check(window);
/*      */     }
/* 3428 */     return JNI.invokePI(window, button, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void nglfwGetCursorPos(long window, long xpos, long ypos) {
/* 3435 */     long __functionAddress = Functions.GetCursorPos;
/* 3436 */     if (Checks.CHECKS) {
/* 3437 */       Checks.check(window);
/*      */     }
/* 3439 */     JNI.invokePPPV(window, xpos, ypos, __functionAddress);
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
/*      */   public static void glfwGetCursorPos(@NativeType("GLFWwindow *") long window, @Nullable @NativeType("double *") DoubleBuffer xpos, @Nullable @NativeType("double *") DoubleBuffer ypos) {
/* 3462 */     if (Checks.CHECKS) {
/* 3463 */       Checks.checkSafe(xpos, 1);
/* 3464 */       Checks.checkSafe(ypos, 1);
/*      */     } 
/* 3466 */     nglfwGetCursorPos(window, MemoryUtil.memAddressSafe(xpos), MemoryUtil.memAddressSafe(ypos));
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
/*      */   public static void glfwSetCursorPos(@NativeType("GLFWwindow *") long window, double xpos, double ypos) {
/* 3494 */     long __functionAddress = Functions.SetCursorPos;
/* 3495 */     if (Checks.CHECKS) {
/* 3496 */       Checks.check(window);
/*      */     }
/* 3498 */     JNI.invokePV(window, xpos, ypos, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static long nglfwCreateCursor(long image, int xhot, int yhot) {
/* 3505 */     long __functionAddress = Functions.CreateCursor;
/* 3506 */     if (Checks.CHECKS) {
/* 3507 */       GLFWImage.validate(image);
/*      */     }
/* 3509 */     return JNI.invokePP(image, xhot, yhot, __functionAddress);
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
/*      */   @NativeType("GLFWcursor *")
/*      */   public static long glfwCreateCursor(@NativeType("GLFWimage const *") GLFWImage image, int xhot, int yhot) {
/* 3539 */     return nglfwCreateCursor(image.address(), xhot, yhot);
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
/*      */   @NativeType("GLFWcursor *")
/*      */   public static long glfwCreateStandardCursor(int shape) {
/* 3557 */     long __functionAddress = Functions.CreateStandardCursor;
/* 3558 */     return JNI.invokeP(shape, __functionAddress);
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
/*      */   public static void glfwDestroyCursor(@NativeType("GLFWcursor *") long cursor) {
/* 3578 */     long __functionAddress = Functions.DestroyCursor;
/* 3579 */     if (Checks.CHECKS) {
/* 3580 */       Checks.check(cursor);
/*      */     }
/* 3582 */     JNI.invokePV(cursor, __functionAddress);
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
/*      */   public static void glfwSetCursor(@NativeType("GLFWwindow *") long window, @NativeType("GLFWcursor *") long cursor) {
/* 3601 */     long __functionAddress = Functions.SetCursor;
/* 3602 */     if (Checks.CHECKS) {
/* 3603 */       Checks.check(window);
/*      */     }
/* 3605 */     JNI.invokePPV(window, cursor, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static long nglfwSetKeyCallback(long window, long cbfun) {
/* 3612 */     long __functionAddress = Functions.SetKeyCallback;
/* 3613 */     if (Checks.CHECKS) {
/* 3614 */       Checks.check(window);
/*      */     }
/* 3616 */     return JNI.invokePPP(window, cbfun, __functionAddress);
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
/*      */   @Nullable
/*      */   @NativeType("GLFWkeyfun")
/*      */   public static GLFWKeyCallback glfwSetKeyCallback(@NativeType("GLFWwindow *") long window, @Nullable @NativeType("GLFWkeyfun") GLFWKeyCallbackI cbfun) {
/* 3646 */     return GLFWKeyCallback.createSafe(nglfwSetKeyCallback(window, MemoryUtil.memAddressSafe((Pointer)cbfun)));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static long nglfwSetCharCallback(long window, long cbfun) {
/* 3653 */     long __functionAddress = Functions.SetCharCallback;
/* 3654 */     if (Checks.CHECKS) {
/* 3655 */       Checks.check(window);
/*      */     }
/* 3657 */     return JNI.invokePPP(window, cbfun, __functionAddress);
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
/*      */   @Nullable
/*      */   @NativeType("GLFWcharfun")
/*      */   public static GLFWCharCallback glfwSetCharCallback(@NativeType("GLFWwindow *") long window, @Nullable @NativeType("GLFWcharfun") GLFWCharCallbackI cbfun) {
/* 3682 */     return GLFWCharCallback.createSafe(nglfwSetCharCallback(window, MemoryUtil.memAddressSafe((Pointer)cbfun)));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static long nglfwSetCharModsCallback(long window, long cbfun) {
/* 3689 */     long __functionAddress = Functions.SetCharModsCallback;
/* 3690 */     if (Checks.CHECKS) {
/* 3691 */       Checks.check(window);
/*      */     }
/* 3693 */     return JNI.invokePPP(window, cbfun, __functionAddress);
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
/*      */   @Nullable
/*      */   @NativeType("GLFWcharmodsfun")
/*      */   public static GLFWCharModsCallback glfwSetCharModsCallback(@NativeType("GLFWwindow *") long window, @Nullable @NativeType("GLFWcharmodsfun") GLFWCharModsCallbackI cbfun) {
/* 3719 */     return GLFWCharModsCallback.createSafe(nglfwSetCharModsCallback(window, MemoryUtil.memAddressSafe((Pointer)cbfun)));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static long nglfwSetMouseButtonCallback(long window, long cbfun) {
/* 3726 */     long __functionAddress = Functions.SetMouseButtonCallback;
/* 3727 */     if (Checks.CHECKS) {
/* 3728 */       Checks.check(window);
/*      */     }
/* 3730 */     return JNI.invokePPP(window, cbfun, __functionAddress);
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
/*      */   @Nullable
/*      */   @NativeType("GLFWmousebuttonfun")
/*      */   public static GLFWMouseButtonCallback glfwSetMouseButtonCallback(@NativeType("GLFWwindow *") long window, @Nullable @NativeType("GLFWmousebuttonfun") GLFWMouseButtonCallbackI cbfun) {
/* 3752 */     return GLFWMouseButtonCallback.createSafe(nglfwSetMouseButtonCallback(window, MemoryUtil.memAddressSafe((Pointer)cbfun)));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static long nglfwSetCursorPosCallback(long window, long cbfun) {
/* 3759 */     long __functionAddress = Functions.SetCursorPosCallback;
/* 3760 */     if (Checks.CHECKS) {
/* 3761 */       Checks.check(window);
/*      */     }
/* 3763 */     return JNI.invokePPP(window, cbfun, __functionAddress);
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
/*      */   @Nullable
/*      */   @NativeType("GLFWcursorposfun")
/*      */   public static GLFWCursorPosCallback glfwSetCursorPosCallback(@NativeType("GLFWwindow *") long window, @Nullable @NativeType("GLFWcursorposfun") GLFWCursorPosCallbackI cbfun) {
/* 3782 */     return GLFWCursorPosCallback.createSafe(nglfwSetCursorPosCallback(window, MemoryUtil.memAddressSafe((Pointer)cbfun)));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static long nglfwSetCursorEnterCallback(long window, long cbfun) {
/* 3789 */     long __functionAddress = Functions.SetCursorEnterCallback;
/* 3790 */     if (Checks.CHECKS) {
/* 3791 */       Checks.check(window);
/*      */     }
/* 3793 */     return JNI.invokePPP(window, cbfun, __functionAddress);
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
/*      */   @Nullable
/*      */   @NativeType("GLFWcursorenterfun")
/*      */   public static GLFWCursorEnterCallback glfwSetCursorEnterCallback(@NativeType("GLFWwindow *") long window, @Nullable @NativeType("GLFWcursorenterfun") GLFWCursorEnterCallbackI cbfun) {
/* 3811 */     return GLFWCursorEnterCallback.createSafe(nglfwSetCursorEnterCallback(window, MemoryUtil.memAddressSafe((Pointer)cbfun)));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static long nglfwSetScrollCallback(long window, long cbfun) {
/* 3818 */     long __functionAddress = Functions.SetScrollCallback;
/* 3819 */     if (Checks.CHECKS) {
/* 3820 */       Checks.check(window);
/*      */     }
/* 3822 */     return JNI.invokePPP(window, cbfun, __functionAddress);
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
/*      */   @Nullable
/*      */   @NativeType("GLFWscrollfun")
/*      */   public static GLFWScrollCallback glfwSetScrollCallback(@NativeType("GLFWwindow *") long window, @Nullable @NativeType("GLFWscrollfun") GLFWScrollCallbackI cbfun) {
/* 3842 */     return GLFWScrollCallback.createSafe(nglfwSetScrollCallback(window, MemoryUtil.memAddressSafe((Pointer)cbfun)));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static long nglfwSetDropCallback(long window, long cbfun) {
/* 3849 */     long __functionAddress = Functions.SetDropCallback;
/* 3850 */     if (Checks.CHECKS) {
/* 3851 */       Checks.check(window);
/*      */     }
/* 3853 */     return JNI.invokePPP(window, cbfun, __functionAddress);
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
/*      */   @Nullable
/*      */   @NativeType("GLFWdropfun")
/*      */   public static GLFWDropCallback glfwSetDropCallback(@NativeType("GLFWwindow *") long window, @Nullable @NativeType("GLFWdropfun") GLFWDropCallbackI cbfun) {
/* 3879 */     return GLFWDropCallback.createSafe(nglfwSetDropCallback(window, MemoryUtil.memAddressSafe((Pointer)cbfun)));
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
/*      */   @NativeType("int")
/*      */   public static boolean glfwJoystickPresent(int jid) {
/* 3897 */     long __functionAddress = Functions.JoystickPresent;
/* 3898 */     return (JNI.invokeI(jid, __functionAddress) != 0);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static long nglfwGetJoystickAxes(int jid, long count) {
/* 3909 */     long __functionAddress = Functions.GetJoystickAxes;
/* 3910 */     return JNI.invokePP(jid, count, __functionAddress);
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
/*      */   @Nullable
/*      */   @NativeType("float const *")
/*      */   public static FloatBuffer glfwGetJoystickAxes(int jid) {
/* 3933 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/* 3934 */     IntBuffer count = stack.callocInt(1);
/*      */     try {
/* 3936 */       long __result = nglfwGetJoystickAxes(jid, MemoryUtil.memAddress(count));
/* 3937 */       return MemoryUtil.memFloatBufferSafe(__result, count.get(0));
/*      */     } finally {
/* 3939 */       stack.setPointer(stackPointer);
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
/*      */   public static long nglfwGetJoystickButtons(int jid, long count) {
/* 3951 */     long __functionAddress = Functions.GetJoystickButtons;
/* 3952 */     return JNI.invokePP(jid, count, __functionAddress);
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
/*      */   @Nullable
/*      */   @NativeType("unsigned char const *")
/*      */   public static ByteBuffer glfwGetJoystickButtons(int jid) {
/* 3979 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/* 3980 */     IntBuffer count = stack.callocInt(1);
/*      */     try {
/* 3982 */       long __result = nglfwGetJoystickButtons(jid, MemoryUtil.memAddress(count));
/* 3983 */       return MemoryUtil.memByteBufferSafe(__result, count.get(0));
/*      */     } finally {
/* 3985 */       stack.setPointer(stackPointer);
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
/*      */   public static long nglfwGetJoystickHats(int jid, long count) {
/* 3997 */     long __functionAddress = Functions.GetJoystickHats;
/* 3998 */     return JNI.invokePP(jid, count, __functionAddress);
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
/*      */ 
/*      */ 
/*      */   
/*      */   @Nullable
/*      */   @NativeType("unsigned char const *")
/*      */   public static ByteBuffer glfwGetJoystickHats(int jid) {
/* 4048 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/* 4049 */     IntBuffer count = stack.callocInt(1);
/*      */     try {
/* 4051 */       long __result = nglfwGetJoystickHats(jid, MemoryUtil.memAddress(count));
/* 4052 */       return MemoryUtil.memByteBufferSafe(__result, count.get(0));
/*      */     } finally {
/* 4054 */       stack.setPointer(stackPointer);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static long nglfwGetJoystickName(int jid) {
/* 4062 */     long __functionAddress = Functions.GetJoystickName;
/* 4063 */     return JNI.invokeP(jid, __functionAddress);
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
/*      */   @Nullable
/*      */   @NativeType("char const *")
/*      */   public static String glfwGetJoystickName(int jid) {
/* 4086 */     long __result = nglfwGetJoystickName(jid);
/* 4087 */     return MemoryUtil.memUTF8Safe(__result);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static long nglfwGetJoystickGUID(int jid) {
/* 4094 */     long __functionAddress = Functions.GetJoystickGUID;
/* 4095 */     return JNI.invokeP(jid, __functionAddress);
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
/*      */   @Nullable
/*      */   @NativeType("char const *")
/*      */   public static String glfwGetJoystickGUID(int jid) {
/* 4125 */     long __result = nglfwGetJoystickGUID(jid);
/* 4126 */     return MemoryUtil.memUTF8Safe(__result);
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
/*      */   public static void glfwSetJoystickUserPointer(int jid, @NativeType("void *") long pointer) {
/* 4147 */     long __functionAddress = Functions.SetJoystickUserPointer;
/* 4148 */     if (Checks.CHECKS) {
/* 4149 */       Checks.check(pointer);
/*      */     }
/* 4151 */     JNI.invokePV(jid, pointer, __functionAddress);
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
/*      */   @NativeType("void *")
/*      */   public static long glfwGetJoystickUserPointer(int jid) {
/* 4171 */     long __functionAddress = Functions.GetJoystickUserPointer;
/* 4172 */     return JNI.invokeP(jid, __functionAddress);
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
/*      */   @NativeType("int")
/*      */   public static boolean glfwJoystickIsGamepad(int jid) {
/* 4193 */     long __functionAddress = Functions.JoystickIsGamepad;
/* 4194 */     return (JNI.invokeI(jid, __functionAddress) != 0);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static long nglfwSetJoystickCallback(long cbfun) {
/* 4201 */     long __functionAddress = Functions.SetJoystickCallback;
/* 4202 */     return JNI.invokePP(cbfun, __functionAddress);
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
/*      */   @Nullable
/*      */   @NativeType("GLFWjoystickfun")
/*      */   public static GLFWJoystickCallback glfwSetJoystickCallback(@Nullable @NativeType("GLFWjoystickfun") GLFWJoystickCallbackI cbfun) {
/* 4224 */     return GLFWJoystickCallback.createSafe(nglfwSetJoystickCallback(MemoryUtil.memAddressSafe((Pointer)cbfun)));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static int nglfwUpdateGamepadMappings(long string) {
/* 4231 */     long __functionAddress = Functions.UpdateGamepadMappings;
/* 4232 */     return JNI.invokePI(string, __functionAddress);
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
/*      */   @NativeType("int")
/*      */   public static boolean glfwUpdateGamepadMappings(@NativeType("char const *") ByteBuffer string) {
/* 4257 */     if (Checks.CHECKS) {
/* 4258 */       Checks.checkNT1(string);
/*      */     }
/* 4260 */     return (nglfwUpdateGamepadMappings(MemoryUtil.memAddress(string)) != 0);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static long nglfwGetGamepadName(int jid) {
/* 4267 */     long __functionAddress = Functions.GetGamepadName;
/* 4268 */     return JNI.invokeP(jid, __functionAddress);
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
/*      */   @Nullable
/*      */   @NativeType("char const *")
/*      */   public static String glfwGetGamepadName(int jid) {
/* 4291 */     long __result = nglfwGetGamepadName(jid);
/* 4292 */     return MemoryUtil.memUTF8Safe(__result);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static int nglfwGetGamepadState(int jid, long state) {
/* 4299 */     long __functionAddress = Functions.GetGamepadState;
/* 4300 */     return JNI.invokePI(jid, state, __functionAddress);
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
/*      */   @NativeType("int")
/*      */   public static boolean glfwGetGamepadState(int jid, @NativeType("GLFWgamepadstate *") GLFWGamepadState state) {
/* 4325 */     return (nglfwGetGamepadState(jid, state.address()) != 0);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void nglfwSetClipboardString(long window, long string) {
/* 4332 */     long __functionAddress = Functions.SetClipboardString;
/* 4333 */     JNI.invokePPV(window, string, __functionAddress);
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
/*      */   public static void glfwSetClipboardString(@NativeType("GLFWwindow *") long window, @NativeType("char const *") ByteBuffer string) {
/* 4353 */     if (Checks.CHECKS) {
/* 4354 */       Checks.checkNT1(string);
/*      */     }
/* 4356 */     nglfwSetClipboardString(window, MemoryUtil.memAddress(string));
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
/*      */   public static void glfwSetClipboardString(@NativeType("GLFWwindow *") long window, @NativeType("char const *") CharSequence string) {
/* 4376 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*      */     try {
/* 4378 */       stack.nUTF8(string, true);
/* 4379 */       long stringEncoded = stack.getPointerAddress();
/* 4380 */       nglfwSetClipboardString(window, stringEncoded);
/*      */     } finally {
/* 4382 */       stack.setPointer(stackPointer);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static long nglfwGetClipboardString(long window) {
/* 4390 */     long __functionAddress = Functions.GetClipboardString;
/* 4391 */     return JNI.invokePP(window, __functionAddress);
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
/*      */   @Nullable
/*      */   @NativeType("char const *")
/*      */   public static String glfwGetClipboardString(@NativeType("GLFWwindow *") long window) {
/* 4418 */     long __result = nglfwGetClipboardString(window);
/* 4419 */     return MemoryUtil.memUTF8Safe(__result);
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
/*      */   public static double glfwGetTime() {
/* 4438 */     long __functionAddress = Functions.GetTime;
/* 4439 */     return JNI.invokeD(__functionAddress);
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
/*      */   public static void glfwSetTime(double time) {
/* 4459 */     long __functionAddress = Functions.SetTime;
/* 4460 */     JNI.invokeV(time, __functionAddress);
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
/*      */   @NativeType("uint64_t")
/*      */   public static long glfwGetTimerValue() {
/* 4478 */     long __functionAddress = Functions.GetTimerValue;
/* 4479 */     return JNI.invokeJ(__functionAddress);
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
/*      */   @NativeType("uint64_t")
/*      */   public static long glfwGetTimerFrequency() {
/* 4495 */     long __functionAddress = Functions.GetTimerFrequency;
/* 4496 */     return JNI.invokeJ(__functionAddress);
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
/*      */   public static void glfwMakeContextCurrent(@NativeType("GLFWwindow *") long window) {
/* 4521 */     long __functionAddress = Functions.MakeContextCurrent;
/* 4522 */     JNI.invokePV(window, __functionAddress);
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
/*      */   @NativeType("GLFWwindow *")
/*      */   public static long glfwGetCurrentContext() {
/* 4538 */     long __functionAddress = Functions.GetCurrentContext;
/* 4539 */     return JNI.invokeP(__functionAddress);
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
/*      */   public static void glfwSwapBuffers(@NativeType("GLFWwindow *") long window) {
/* 4561 */     long __functionAddress = Functions.SwapBuffers;
/* 4562 */     if (Checks.CHECKS) {
/* 4563 */       Checks.check(window);
/*      */     }
/* 4565 */     JNI.invokePV(window, __functionAddress);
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
/*      */   public static void glfwSwapInterval(int interval) {
/* 4600 */     long __functionAddress = Functions.SwapInterval;
/* 4601 */     JNI.invokeV(interval, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static int nglfwExtensionSupported(long extension) {
/* 4608 */     long __functionAddress = Functions.ExtensionSupported;
/* 4609 */     return JNI.invokePI(extension, __functionAddress);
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
/*      */   @NativeType("int")
/*      */   public static boolean glfwExtensionSupported(@NativeType("char const *") ByteBuffer extension) {
/* 4634 */     if (Checks.CHECKS) {
/* 4635 */       Checks.checkNT1(extension);
/*      */     }
/* 4637 */     return (nglfwExtensionSupported(MemoryUtil.memAddress(extension)) != 0);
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
/*      */   @NativeType("int")
/*      */   public static boolean glfwExtensionSupported(@NativeType("char const *") CharSequence extension) {
/* 4662 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*      */     try {
/* 4664 */       stack.nASCII(extension, true);
/* 4665 */       long extensionEncoded = stack.getPointerAddress();
/* 4666 */       return (nglfwExtensionSupported(extensionEncoded) != 0);
/*      */     } finally {
/* 4668 */       stack.setPointer(stackPointer);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static long nglfwGetProcAddress(long procname) {
/* 4676 */     long __functionAddress = Functions.GetProcAddress;
/* 4677 */     return JNI.invokePP(procname, __functionAddress);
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
/*      */   @NativeType("GLFWglproc")
/*      */   public static long glfwGetProcAddress(@NativeType("char const *") ByteBuffer procname) {
/* 4706 */     if (Checks.CHECKS) {
/* 4707 */       Checks.checkNT1(procname);
/*      */     }
/* 4709 */     return nglfwGetProcAddress(MemoryUtil.memAddress(procname));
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
/*      */   @NativeType("GLFWglproc")
/*      */   public static long glfwGetProcAddress(@NativeType("char const *") CharSequence procname) {
/* 4738 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*      */     try {
/* 4740 */       stack.nASCII(procname, true);
/* 4741 */       long procnameEncoded = stack.getPointerAddress();
/* 4742 */       return nglfwGetProcAddress(procnameEncoded);
/*      */     } finally {
/* 4744 */       stack.setPointer(stackPointer);
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glfwGetVersion(@Nullable @NativeType("int *") int[] major, @Nullable @NativeType("int *") int[] minor, @Nullable @NativeType("int *") int[] rev) {
/* 4750 */     long __functionAddress = Functions.GetVersion;
/* 4751 */     if (Checks.CHECKS) {
/* 4752 */       Checks.checkSafe(major, 1);
/* 4753 */       Checks.checkSafe(minor, 1);
/* 4754 */       Checks.checkSafe(rev, 1);
/*      */     } 
/* 4756 */     JNI.invokePPPV(major, minor, rev, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glfwGetMonitorPos(@NativeType("GLFWmonitor *") long monitor, @Nullable @NativeType("int *") int[] xpos, @Nullable @NativeType("int *") int[] ypos) {
/* 4761 */     long __functionAddress = Functions.GetMonitorPos;
/* 4762 */     if (Checks.CHECKS) {
/* 4763 */       Checks.check(monitor);
/* 4764 */       Checks.checkSafe(xpos, 1);
/* 4765 */       Checks.checkSafe(ypos, 1);
/*      */     } 
/* 4767 */     JNI.invokePPPV(monitor, xpos, ypos, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glfwGetMonitorWorkarea(@NativeType("GLFWmonitor *") long monitor, @Nullable @NativeType("int *") int[] xpos, @Nullable @NativeType("int *") int[] ypos, @Nullable @NativeType("int *") int[] width, @Nullable @NativeType("int *") int[] height) {
/* 4772 */     long __functionAddress = Functions.GetMonitorWorkarea;
/* 4773 */     if (Checks.CHECKS) {
/* 4774 */       Checks.check(monitor);
/* 4775 */       Checks.checkSafe(xpos, 1);
/* 4776 */       Checks.checkSafe(ypos, 1);
/* 4777 */       Checks.checkSafe(width, 1);
/* 4778 */       Checks.checkSafe(height, 1);
/*      */     } 
/* 4780 */     JNI.invokePPPPPV(monitor, xpos, ypos, width, height, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glfwGetMonitorPhysicalSize(@NativeType("GLFWmonitor *") long monitor, @Nullable @NativeType("int *") int[] widthMM, @Nullable @NativeType("int *") int[] heightMM) {
/* 4785 */     long __functionAddress = Functions.GetMonitorPhysicalSize;
/* 4786 */     if (Checks.CHECKS) {
/* 4787 */       Checks.check(monitor);
/* 4788 */       Checks.checkSafe(widthMM, 1);
/* 4789 */       Checks.checkSafe(heightMM, 1);
/*      */     } 
/* 4791 */     JNI.invokePPPV(monitor, widthMM, heightMM, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glfwGetMonitorContentScale(@NativeType("GLFWmonitor *") long monitor, @Nullable @NativeType("float *") float[] xscale, @Nullable @NativeType("float *") float[] yscale) {
/* 4796 */     long __functionAddress = Functions.GetMonitorContentScale;
/* 4797 */     if (Checks.CHECKS) {
/* 4798 */       Checks.check(monitor);
/* 4799 */       Checks.checkSafe(xscale, 1);
/* 4800 */       Checks.checkSafe(yscale, 1);
/*      */     } 
/* 4802 */     JNI.invokePPPV(monitor, xscale, yscale, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glfwGetWindowPos(@NativeType("GLFWwindow *") long window, @Nullable @NativeType("int *") int[] xpos, @Nullable @NativeType("int *") int[] ypos) {
/* 4807 */     long __functionAddress = Functions.GetWindowPos;
/* 4808 */     if (Checks.CHECKS) {
/* 4809 */       Checks.check(window);
/* 4810 */       Checks.checkSafe(xpos, 1);
/* 4811 */       Checks.checkSafe(ypos, 1);
/*      */     } 
/* 4813 */     JNI.invokePPPV(window, xpos, ypos, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glfwGetWindowSize(@NativeType("GLFWwindow *") long window, @Nullable @NativeType("int *") int[] width, @Nullable @NativeType("int *") int[] height) {
/* 4818 */     long __functionAddress = Functions.GetWindowSize;
/* 4819 */     if (Checks.CHECKS) {
/* 4820 */       Checks.check(window);
/* 4821 */       Checks.checkSafe(width, 1);
/* 4822 */       Checks.checkSafe(height, 1);
/*      */     } 
/* 4824 */     JNI.invokePPPV(window, width, height, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glfwGetFramebufferSize(@NativeType("GLFWwindow *") long window, @Nullable @NativeType("int *") int[] width, @Nullable @NativeType("int *") int[] height) {
/* 4829 */     long __functionAddress = Functions.GetFramebufferSize;
/* 4830 */     if (Checks.CHECKS) {
/* 4831 */       Checks.check(window);
/* 4832 */       Checks.checkSafe(width, 1);
/* 4833 */       Checks.checkSafe(height, 1);
/*      */     } 
/* 4835 */     JNI.invokePPPV(window, width, height, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glfwGetWindowFrameSize(@NativeType("GLFWwindow *") long window, @Nullable @NativeType("int *") int[] left, @Nullable @NativeType("int *") int[] top, @Nullable @NativeType("int *") int[] right, @Nullable @NativeType("int *") int[] bottom) {
/* 4840 */     long __functionAddress = Functions.GetWindowFrameSize;
/* 4841 */     if (Checks.CHECKS) {
/* 4842 */       Checks.check(window);
/* 4843 */       Checks.checkSafe(left, 1);
/* 4844 */       Checks.checkSafe(top, 1);
/* 4845 */       Checks.checkSafe(right, 1);
/* 4846 */       Checks.checkSafe(bottom, 1);
/*      */     } 
/* 4848 */     JNI.invokePPPPPV(window, left, top, right, bottom, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glfwGetWindowContentScale(@NativeType("GLFWwindow *") long window, @Nullable @NativeType("float *") float[] xscale, @Nullable @NativeType("float *") float[] yscale) {
/* 4853 */     long __functionAddress = Functions.GetWindowContentScale;
/* 4854 */     if (Checks.CHECKS) {
/* 4855 */       Checks.check(window);
/* 4856 */       Checks.checkSafe(xscale, 1);
/* 4857 */       Checks.checkSafe(yscale, 1);
/*      */     } 
/* 4859 */     JNI.invokePPPV(window, xscale, yscale, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glfwGetCursorPos(@NativeType("GLFWwindow *") long window, @Nullable @NativeType("double *") double[] xpos, @Nullable @NativeType("double *") double[] ypos) {
/* 4864 */     long __functionAddress = Functions.GetCursorPos;
/* 4865 */     if (Checks.CHECKS) {
/* 4866 */       Checks.check(window);
/* 4867 */       Checks.checkSafe(xpos, 1);
/* 4868 */       Checks.checkSafe(ypos, 1);
/*      */     } 
/* 4870 */     JNI.invokePPPV(window, xpos, ypos, __functionAddress);
/*      */   }
/*      */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\glfw\GLFW.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */