/*      */ package org.lwjgl.openal;
/*      */ 
/*      */ import java.nio.ByteBuffer;
/*      */ import java.nio.DoubleBuffer;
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
/*      */ public class AL10
/*      */ {
/*      */   public static final int AL_INVALID = -1;
/*      */   public static final int AL_NONE = 0;
/*      */   public static final int AL_FALSE = 0;
/*      */   public static final int AL_TRUE = 1;
/*      */   public static final int AL_NO_ERROR = 0;
/*      */   public static final int AL_INVALID_NAME = 40961;
/*      */   public static final int AL_INVALID_ENUM = 40962;
/*      */   public static final int AL_INVALID_VALUE = 40963;
/*      */   public static final int AL_INVALID_OPERATION = 40964;
/*      */   public static final int AL_OUT_OF_MEMORY = 40965;
/*      */   public static final int AL_DOPPLER_FACTOR = 49152;
/*      */   public static final int AL_DISTANCE_MODEL = 53248;
/*      */   public static final int AL_VENDOR = 45057;
/*      */   public static final int AL_VERSION = 45058;
/*      */   public static final int AL_RENDERER = 45059;
/*      */   public static final int AL_EXTENSIONS = 45060;
/*      */   public static final int AL_INVERSE_DISTANCE = 53249;
/*      */   public static final int AL_INVERSE_DISTANCE_CLAMPED = 53250;
/*      */   public static final int AL_SOURCE_ABSOLUTE = 513;
/*      */   public static final int AL_SOURCE_RELATIVE = 514;
/*      */   public static final int AL_POSITION = 4100;
/*      */   public static final int AL_VELOCITY = 4102;
/*      */   public static final int AL_GAIN = 4106;
/*      */   public static final int AL_CONE_INNER_ANGLE = 4097;
/*      */   public static final int AL_CONE_OUTER_ANGLE = 4098;
/*      */   public static final int AL_PITCH = 4099;
/*      */   public static final int AL_DIRECTION = 4101;
/*      */   public static final int AL_LOOPING = 4103;
/*      */   public static final int AL_BUFFER = 4105;
/*      */   public static final int AL_SOURCE_STATE = 4112;
/*      */   public static final int AL_CONE_OUTER_GAIN = 4130;
/*      */   public static final int AL_SOURCE_TYPE = 4135;
/*      */   public static final int AL_INITIAL = 4113;
/*      */   public static final int AL_PLAYING = 4114;
/*      */   public static final int AL_PAUSED = 4115;
/*      */   public static final int AL_STOPPED = 4116;
/*      */   public static final int AL_ORIENTATION = 4111;
/*      */   public static final int AL_BUFFERS_QUEUED = 4117;
/*      */   public static final int AL_BUFFERS_PROCESSED = 4118;
/*      */   public static final int AL_MIN_GAIN = 4109;
/*      */   public static final int AL_MAX_GAIN = 4110;
/*      */   public static final int AL_REFERENCE_DISTANCE = 4128;
/*      */   public static final int AL_ROLLOFF_FACTOR = 4129;
/*      */   public static final int AL_MAX_DISTANCE = 4131;
/*      */   public static final int AL_FREQUENCY = 8193;
/*      */   public static final int AL_BITS = 8194;
/*      */   public static final int AL_CHANNELS = 8195;
/*      */   public static final int AL_SIZE = 8196;
/*      */   public static final int AL_FORMAT_MONO8 = 4352;
/*      */   public static final int AL_FORMAT_MONO16 = 4353;
/*      */   public static final int AL_FORMAT_STEREO8 = 4354;
/*      */   public static final int AL_FORMAT_STEREO16 = 4355;
/*      */   public static final int AL_UNUSED = 8208;
/*      */   public static final int AL_PENDING = 8209;
/*      */   public static final int AL_PROCESSED = 8210;
/*      */   
/*      */   protected AL10() {
/*  125 */     throw new UnsupportedOperationException();
/*      */   }
/*      */   
/*      */   static boolean isAvailable(ALCapabilities caps) {
/*  129 */     return Checks.checkFunctions(new long[] { caps.alGetError, caps.alEnable, caps.alDisable, caps.alIsEnabled, caps.alGetBoolean, caps.alGetInteger, caps.alGetFloat, caps.alGetDouble, caps.alGetBooleanv, caps.alGetIntegerv, caps.alGetFloatv, caps.alGetDoublev, caps.alGetString, caps.alDistanceModel, caps.alDopplerFactor, caps.alDopplerVelocity, caps.alListenerf, caps.alListeneri, caps.alListener3f, caps.alListenerfv, caps.alGetListenerf, caps.alGetListeneri, caps.alGetListener3f, caps.alGetListenerfv, caps.alGenSources, caps.alDeleteSources, caps.alIsSource, caps.alSourcef, caps.alSource3f, caps.alSourcefv, caps.alSourcei, caps.alGetSourcef, caps.alGetSource3f, caps.alGetSourcefv, caps.alGetSourcei, caps.alGetSourceiv, caps.alSourceQueueBuffers, caps.alSourceUnqueueBuffers, caps.alSourcePlay, caps.alSourcePause, caps.alSourceStop, caps.alSourceRewind, caps.alSourcePlayv, caps.alSourcePausev, caps.alSourceStopv, caps.alSourceRewindv, caps.alGenBuffers, caps.alDeleteBuffers, caps.alIsBuffer, caps.alGetBufferf, caps.alGetBufferi, caps.alBufferData, caps.alGetEnumValue, caps.alGetProcAddress, caps.alIsExtensionPresent });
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
/*      */   @NativeType("ALenum")
/*      */   public static int alGetError() {
/*  156 */     long __functionAddress = (AL.getICD()).alGetError;
/*  157 */     return JNI.invokeI(__functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("ALvoid")
/*      */   public static void alEnable(@NativeType("ALenum") int target) {
/*  169 */     long __functionAddress = (AL.getICD()).alEnable;
/*  170 */     JNI.invokeV(target, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("ALvoid")
/*      */   public static void alDisable(@NativeType("ALenum") int target) {
/*  182 */     long __functionAddress = (AL.getICD()).alDisable;
/*  183 */     JNI.invokeV(target, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("ALboolean")
/*      */   public static boolean alIsEnabled(@NativeType("ALenum") int target) {
/*  195 */     long __functionAddress = (AL.getICD()).alIsEnabled;
/*  196 */     return JNI.invokeZ(target, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("ALboolean")
/*      */   public static boolean alGetBoolean(@NativeType("ALenum") int paramName) {
/*  208 */     long __functionAddress = (AL.getICD()).alGetBoolean;
/*  209 */     return JNI.invokeZ(paramName, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("ALint")
/*      */   public static int alGetInteger(@NativeType("ALenum") int paramName) {
/*  221 */     long __functionAddress = (AL.getICD()).alGetInteger;
/*  222 */     return JNI.invokeI(paramName, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("ALfloat")
/*      */   public static float alGetFloat(@NativeType("ALenum") int paramName) {
/*  234 */     long __functionAddress = (AL.getICD()).alGetFloat;
/*  235 */     return JNI.invokeF(paramName, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("ALdouble")
/*      */   public static double alGetDouble(@NativeType("ALenum") int paramName) {
/*  247 */     long __functionAddress = (AL.getICD()).alGetDouble;
/*  248 */     return JNI.invokeD(paramName, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void nalGetBooleanv(int paramName, long dest) {
/*  255 */     long __functionAddress = (AL.getICD()).alGetBooleanv;
/*  256 */     JNI.invokePV(paramName, dest, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("ALvoid")
/*      */   public static void alGetBooleanv(@NativeType("ALenum") int paramName, @NativeType("ALboolean *") ByteBuffer dest) {
/*  267 */     if (Checks.CHECKS) {
/*  268 */       Checks.check(dest, 1);
/*      */     }
/*  270 */     nalGetBooleanv(paramName, MemoryUtil.memAddress(dest));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void nalGetIntegerv(int paramName, long dest) {
/*  277 */     long __functionAddress = (AL.getICD()).alGetIntegerv;
/*  278 */     JNI.invokePV(paramName, dest, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("ALvoid")
/*      */   public static void alGetIntegerv(@NativeType("ALenum") int paramName, @NativeType("ALint *") IntBuffer dest) {
/*  289 */     if (Checks.CHECKS) {
/*  290 */       Checks.check(dest, 1);
/*      */     }
/*  292 */     nalGetIntegerv(paramName, MemoryUtil.memAddress(dest));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void nalGetFloatv(int paramName, long dest) {
/*  299 */     long __functionAddress = (AL.getICD()).alGetFloatv;
/*  300 */     JNI.invokePV(paramName, dest, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("ALvoid")
/*      */   public static void alGetFloatv(@NativeType("ALenum") int paramName, @NativeType("ALfloat *") FloatBuffer dest) {
/*  311 */     if (Checks.CHECKS) {
/*  312 */       Checks.check(dest, 1);
/*      */     }
/*  314 */     nalGetFloatv(paramName, MemoryUtil.memAddress(dest));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void nalGetDoublev(int paramName, long dest) {
/*  321 */     long __functionAddress = (AL.getICD()).alGetDoublev;
/*  322 */     JNI.invokePV(paramName, dest, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("ALvoid")
/*      */   public static void alGetDoublev(@NativeType("ALenum") int paramName, @NativeType("ALdouble *") DoubleBuffer dest) {
/*  333 */     if (Checks.CHECKS) {
/*  334 */       Checks.check(dest, 1);
/*      */     }
/*  336 */     nalGetDoublev(paramName, MemoryUtil.memAddress(dest));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static long nalGetString(int paramName) {
/*  343 */     long __functionAddress = (AL.getICD()).alGetString;
/*  344 */     return JNI.invokeP(paramName, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @Nullable
/*      */   @NativeType("ALchar const *")
/*      */   public static String alGetString(@NativeType("ALenum") int paramName) {
/*  355 */     long __result = nalGetString(paramName);
/*  356 */     return MemoryUtil.memUTF8Safe(__result);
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
/*      */   @NativeType("ALvoid")
/*      */   public static void alDistanceModel(@NativeType("ALenum") int modelName) {
/*  378 */     long __functionAddress = (AL.getICD()).alDistanceModel;
/*  379 */     JNI.invokeV(modelName, __functionAddress);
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
/*      */   @NativeType("ALvoid")
/*      */   public static void alDopplerFactor(@NativeType("ALfloat") float dopplerFactor) {
/*  426 */     long __functionAddress = (AL.getICD()).alDopplerFactor;
/*  427 */     JNI.invokeV(dopplerFactor, __functionAddress);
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
/*      */   @NativeType("ALvoid")
/*      */   public static void alDopplerVelocity(@NativeType("ALfloat") float dopplerVelocity) {
/*  452 */     long __functionAddress = (AL.getICD()).alDopplerVelocity;
/*  453 */     JNI.invokeV(dopplerVelocity, __functionAddress);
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
/*      */   @NativeType("ALvoid")
/*      */   public static void alListenerf(@NativeType("ALenum") int paramName, @NativeType("ALfloat") float value) {
/*  466 */     long __functionAddress = (AL.getICD()).alListenerf;
/*  467 */     JNI.invokeV(paramName, value, __functionAddress);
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
/*      */   @NativeType("ALvoid")
/*      */   public static void alListeneri(@NativeType("ALenum") int paramName, @NativeType("ALint") int values) {
/*  480 */     long __functionAddress = (AL.getICD()).alListeneri;
/*  481 */     JNI.invokeV(paramName, values, __functionAddress);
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
/*      */   @NativeType("ALvoid")
/*      */   public static void alListener3f(@NativeType("ALenum") int paramName, @NativeType("ALfloat") float value1, @NativeType("ALfloat") float value2, @NativeType("ALfloat") float value3) {
/*  496 */     long __functionAddress = (AL.getICD()).alListener3f;
/*  497 */     JNI.invokeV(paramName, value1, value2, value3, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void nalListenerfv(int paramName, long values) {
/*  504 */     long __functionAddress = (AL.getICD()).alListenerfv;
/*  505 */     JNI.invokePV(paramName, values, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("ALvoid")
/*      */   public static void alListenerfv(@NativeType("ALenum") int paramName, @NativeType("ALfloat const *") FloatBuffer values) {
/*  516 */     if (Checks.CHECKS) {
/*  517 */       Checks.check(values, 1);
/*      */     }
/*  519 */     nalListenerfv(paramName, MemoryUtil.memAddress(values));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void nalGetListenerf(int paramName, long value) {
/*  526 */     long __functionAddress = (AL.getICD()).alGetListenerf;
/*  527 */     JNI.invokePV(paramName, value, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("ALvoid")
/*      */   public static void alGetListenerf(@NativeType("ALenum") int paramName, @NativeType("ALfloat *") FloatBuffer value) {
/*  538 */     if (Checks.CHECKS) {
/*  539 */       Checks.check(value, 1);
/*      */     }
/*  541 */     nalGetListenerf(paramName, MemoryUtil.memAddress(value));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("ALvoid")
/*      */   public static float alGetListenerf(@NativeType("ALenum") int paramName) {
/*  551 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*      */     try {
/*  553 */       FloatBuffer value = stack.callocFloat(1);
/*  554 */       nalGetListenerf(paramName, MemoryUtil.memAddress(value));
/*  555 */       return value.get(0);
/*      */     } finally {
/*  557 */       stack.setPointer(stackPointer);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void nalGetListeneri(int paramName, long value) {
/*  565 */     long __functionAddress = (AL.getICD()).alGetListeneri;
/*  566 */     JNI.invokePV(paramName, value, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("ALvoid")
/*      */   public static void alGetListeneri(@NativeType("ALenum") int paramName, @NativeType("ALint *") IntBuffer value) {
/*  577 */     if (Checks.CHECKS) {
/*  578 */       Checks.check(value, 1);
/*      */     }
/*  580 */     nalGetListeneri(paramName, MemoryUtil.memAddress(value));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("ALvoid")
/*      */   public static int alGetListeneri(@NativeType("ALenum") int paramName) {
/*  590 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*      */     try {
/*  592 */       IntBuffer value = stack.callocInt(1);
/*  593 */       nalGetListeneri(paramName, MemoryUtil.memAddress(value));
/*  594 */       return value.get(0);
/*      */     } finally {
/*  596 */       stack.setPointer(stackPointer);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void nalGetListener3f(int paramName, long value1, long value2, long value3) {
/*  604 */     long __functionAddress = (AL.getICD()).alGetListener3f;
/*  605 */     JNI.invokePPPV(paramName, value1, value2, value3, __functionAddress);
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
/*      */   @NativeType("ALvoid")
/*      */   public static void alGetListener3f(@NativeType("ALenum") int paramName, @NativeType("ALfloat *") FloatBuffer value1, @NativeType("ALfloat *") FloatBuffer value2, @NativeType("ALfloat *") FloatBuffer value3) {
/*  618 */     if (Checks.CHECKS) {
/*  619 */       Checks.check(value1, 1);
/*  620 */       Checks.check(value2, 1);
/*  621 */       Checks.check(value3, 1);
/*      */     } 
/*  623 */     nalGetListener3f(paramName, MemoryUtil.memAddress(value1), MemoryUtil.memAddress(value2), MemoryUtil.memAddress(value3));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void nalGetListenerfv(int paramName, long values) {
/*  630 */     long __functionAddress = (AL.getICD()).alGetListenerfv;
/*  631 */     JNI.invokePV(paramName, values, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("ALvoid")
/*      */   public static void alGetListenerfv(@NativeType("ALenum") int paramName, @NativeType("ALfloat *") FloatBuffer values) {
/*  642 */     if (Checks.CHECKS) {
/*  643 */       Checks.check(values, 1);
/*      */     }
/*  645 */     nalGetListenerfv(paramName, MemoryUtil.memAddress(values));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void nalGenSources(int n, long srcNames) {
/*  656 */     long __functionAddress = (AL.getICD()).alGenSources;
/*  657 */     JNI.invokePV(n, srcNames, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("ALvoid")
/*      */   public static void alGenSources(@NativeType("ALuint *") IntBuffer srcNames) {
/*  667 */     nalGenSources(srcNames.remaining(), MemoryUtil.memAddress(srcNames));
/*      */   }
/*      */ 
/*      */   
/*      */   @NativeType("ALvoid")
/*      */   public static int alGenSources() {
/*  673 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*      */     try {
/*  675 */       IntBuffer srcNames = stack.callocInt(1);
/*  676 */       nalGenSources(1, MemoryUtil.memAddress(srcNames));
/*  677 */       return srcNames.get(0);
/*      */     } finally {
/*  679 */       stack.setPointer(stackPointer);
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
/*      */   public static void nalDeleteSources(int n, long sources) {
/*  691 */     long __functionAddress = (AL.getICD()).alDeleteSources;
/*  692 */     JNI.invokePV(n, sources, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("ALvoid")
/*      */   public static void alDeleteSources(@NativeType("ALuint *") IntBuffer sources) {
/*  702 */     nalDeleteSources(sources.remaining(), MemoryUtil.memAddress(sources));
/*      */   }
/*      */ 
/*      */   
/*      */   @NativeType("ALvoid")
/*      */   public static void alDeleteSources(@NativeType("ALuint *") int source) {
/*  708 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*      */     try {
/*  710 */       IntBuffer sources = stack.ints(source);
/*  711 */       nalDeleteSources(1, MemoryUtil.memAddress(sources));
/*      */     } finally {
/*  713 */       stack.setPointer(stackPointer);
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
/*      */   @NativeType("ALboolean")
/*      */   public static boolean alIsSource(@NativeType("ALuint") int sourceName) {
/*  726 */     long __functionAddress = (AL.getICD()).alIsSource;
/*  727 */     return JNI.invokeZ(sourceName, __functionAddress);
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
/*      */   @NativeType("ALvoid")
/*      */   public static void alSourcef(@NativeType("ALuint") int source, @NativeType("ALenum") int param, @NativeType("ALfloat") float value) {
/*  741 */     long __functionAddress = (AL.getICD()).alSourcef;
/*  742 */     JNI.invokeV(source, param, value, __functionAddress);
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
/*      */   @NativeType("ALvoid")
/*      */   public static void alSource3f(@NativeType("ALuint") int source, @NativeType("ALenum") int param, @NativeType("ALfloat") float v1, @NativeType("ALfloat") float v2, @NativeType("ALfloat") float v3) {
/*  758 */     long __functionAddress = (AL.getICD()).alSource3f;
/*  759 */     JNI.invokeV(source, param, v1, v2, v3, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void nalSourcefv(int source, int param, long values) {
/*  766 */     long __functionAddress = (AL.getICD()).alSourcefv;
/*  767 */     JNI.invokePV(source, param, values, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("ALvoid")
/*      */   public static void alSourcefv(@NativeType("ALuint") int source, @NativeType("ALenum") int param, @NativeType("ALfloat const *") FloatBuffer values) {
/*  779 */     if (Checks.CHECKS) {
/*  780 */       Checks.check(values, 1);
/*      */     }
/*  782 */     nalSourcefv(source, param, MemoryUtil.memAddress(values));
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
/*      */   @NativeType("ALvoid")
/*      */   public static void alSourcei(@NativeType("ALuint") int source, @NativeType("ALenum") int param, @NativeType("ALint") int value) {
/*  796 */     long __functionAddress = (AL.getICD()).alSourcei;
/*  797 */     JNI.invokeV(source, param, value, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void nalGetSourcef(int source, int param, long value) {
/*  804 */     long __functionAddress = (AL.getICD()).alGetSourcef;
/*  805 */     JNI.invokePV(source, param, value, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("ALvoid")
/*      */   public static void alGetSourcef(@NativeType("ALuint") int source, @NativeType("ALenum") int param, @NativeType("ALfloat *") FloatBuffer value) {
/*  817 */     if (Checks.CHECKS) {
/*  818 */       Checks.check(value, 1);
/*      */     }
/*  820 */     nalGetSourcef(source, param, MemoryUtil.memAddress(value));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("ALvoid")
/*      */   public static float alGetSourcef(@NativeType("ALuint") int source, @NativeType("ALenum") int param) {
/*  831 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*      */     try {
/*  833 */       FloatBuffer value = stack.callocFloat(1);
/*  834 */       nalGetSourcef(source, param, MemoryUtil.memAddress(value));
/*  835 */       return value.get(0);
/*      */     } finally {
/*  837 */       stack.setPointer(stackPointer);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void nalGetSource3f(int source, int param, long v1, long v2, long v3) {
/*  845 */     long __functionAddress = (AL.getICD()).alGetSource3f;
/*  846 */     JNI.invokePPPV(source, param, v1, v2, v3, __functionAddress);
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
/*      */   @NativeType("ALvoid")
/*      */   public static void alGetSource3f(@NativeType("ALuint") int source, @NativeType("ALenum") int param, @NativeType("ALfloat *") FloatBuffer v1, @NativeType("ALfloat *") FloatBuffer v2, @NativeType("ALfloat *") FloatBuffer v3) {
/*  860 */     if (Checks.CHECKS) {
/*  861 */       Checks.check(v1, 1);
/*  862 */       Checks.check(v2, 1);
/*  863 */       Checks.check(v3, 1);
/*      */     } 
/*  865 */     nalGetSource3f(source, param, MemoryUtil.memAddress(v1), MemoryUtil.memAddress(v2), MemoryUtil.memAddress(v3));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void nalGetSourcefv(int source, int param, long values) {
/*  872 */     long __functionAddress = (AL.getICD()).alGetSourcefv;
/*  873 */     JNI.invokePV(source, param, values, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("ALvoid")
/*      */   public static void alGetSourcefv(@NativeType("ALuint") int source, @NativeType("ALenum") int param, @NativeType("ALfloat *") FloatBuffer values) {
/*  885 */     if (Checks.CHECKS) {
/*  886 */       Checks.check(values, 1);
/*      */     }
/*  888 */     nalGetSourcefv(source, param, MemoryUtil.memAddress(values));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void nalGetSourcei(int source, int param, long value) {
/*  895 */     long __functionAddress = (AL.getICD()).alGetSourcei;
/*  896 */     JNI.invokePV(source, param, value, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("ALvoid")
/*      */   public static void alGetSourcei(@NativeType("ALuint") int source, @NativeType("ALenum") int param, @NativeType("ALint *") IntBuffer value) {
/*  908 */     if (Checks.CHECKS) {
/*  909 */       Checks.check(value, 1);
/*      */     }
/*  911 */     nalGetSourcei(source, param, MemoryUtil.memAddress(value));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("ALvoid")
/*      */   public static int alGetSourcei(@NativeType("ALuint") int source, @NativeType("ALenum") int param) {
/*  922 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*      */     try {
/*  924 */       IntBuffer value = stack.callocInt(1);
/*  925 */       nalGetSourcei(source, param, MemoryUtil.memAddress(value));
/*  926 */       return value.get(0);
/*      */     } finally {
/*  928 */       stack.setPointer(stackPointer);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void nalGetSourceiv(int source, int param, long values) {
/*  936 */     long __functionAddress = (AL.getICD()).alGetSourceiv;
/*  937 */     JNI.invokePV(source, param, values, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("ALvoid")
/*      */   public static void alGetSourceiv(@NativeType("ALuint") int source, @NativeType("ALenum") int param, @NativeType("ALint *") IntBuffer values) {
/*  949 */     if (Checks.CHECKS) {
/*  950 */       Checks.check(values, 1);
/*      */     }
/*  952 */     nalGetSourceiv(source, param, MemoryUtil.memAddress(values));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void nalSourceQueueBuffers(int sourceName, int numBuffers, long bufferNames) {
/*  963 */     long __functionAddress = (AL.getICD()).alSourceQueueBuffers;
/*  964 */     JNI.invokePV(sourceName, numBuffers, bufferNames, __functionAddress);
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
/*      */   @NativeType("ALvoid")
/*      */   public static void alSourceQueueBuffers(@NativeType("ALuint") int sourceName, @NativeType("ALuint *") IntBuffer bufferNames) {
/*  979 */     nalSourceQueueBuffers(sourceName, bufferNames.remaining(), MemoryUtil.memAddress(bufferNames));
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
/*      */   @NativeType("ALvoid")
/*      */   public static void alSourceQueueBuffers(@NativeType("ALuint") int sourceName, @NativeType("ALuint *") int bufferName) {
/*  993 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*      */     try {
/*  995 */       IntBuffer bufferNames = stack.ints(bufferName);
/*  996 */       nalSourceQueueBuffers(sourceName, 1, MemoryUtil.memAddress(bufferNames));
/*      */     } finally {
/*  998 */       stack.setPointer(stackPointer);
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
/*      */   public static void nalSourceUnqueueBuffers(int sourceName, int numEntries, long bufferNames) {
/* 1010 */     long __functionAddress = (AL.getICD()).alSourceUnqueueBuffers;
/* 1011 */     JNI.invokePV(sourceName, numEntries, bufferNames, __functionAddress);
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
/*      */   @NativeType("ALvoid")
/*      */   public static void alSourceUnqueueBuffers(@NativeType("ALuint") int sourceName, @NativeType("ALuint *") IntBuffer bufferNames) {
/* 1027 */     nalSourceUnqueueBuffers(sourceName, bufferNames.remaining(), MemoryUtil.memAddress(bufferNames));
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
/*      */   @NativeType("ALvoid")
/*      */   public static int alSourceUnqueueBuffers(@NativeType("ALuint") int sourceName) {
/* 1042 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*      */     try {
/* 1044 */       IntBuffer bufferNames = stack.callocInt(1);
/* 1045 */       nalSourceUnqueueBuffers(sourceName, 1, MemoryUtil.memAddress(bufferNames));
/* 1046 */       return bufferNames.get(0);
/*      */     } finally {
/* 1048 */       stack.setPointer(stackPointer);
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
/*      */   @NativeType("ALvoid")
/*      */   public static void alSourcePlay(@NativeType("ALuint") int source) {
/* 1067 */     long __functionAddress = (AL.getICD()).alSourcePlay;
/* 1068 */     JNI.invokeV(source, __functionAddress);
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
/*      */   @NativeType("ALvoid")
/*      */   public static void alSourcePause(@NativeType("ALuint") int source) {
/* 1084 */     long __functionAddress = (AL.getICD()).alSourcePause;
/* 1085 */     JNI.invokeV(source, __functionAddress);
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
/*      */   @NativeType("ALvoid")
/*      */   public static void alSourceStop(@NativeType("ALuint") int source) {
/* 1101 */     long __functionAddress = (AL.getICD()).alSourceStop;
/* 1102 */     JNI.invokeV(source, __functionAddress);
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
/*      */   @NativeType("ALvoid")
/*      */   public static void alSourceRewind(@NativeType("ALuint") int source) {
/* 1119 */     long __functionAddress = (AL.getICD()).alSourceRewind;
/* 1120 */     JNI.invokeV(source, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void nalSourcePlayv(int n, long sources) {
/* 1131 */     long __functionAddress = (AL.getICD()).alSourcePlayv;
/* 1132 */     JNI.invokePV(n, sources, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("ALvoid")
/*      */   public static void alSourcePlayv(@NativeType("ALuint const *") IntBuffer sources) {
/* 1142 */     nalSourcePlayv(sources.remaining(), MemoryUtil.memAddress(sources));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void nalSourcePausev(int n, long sources) {
/* 1153 */     long __functionAddress = (AL.getICD()).alSourcePausev;
/* 1154 */     JNI.invokePV(n, sources, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("ALvoid")
/*      */   public static void alSourcePausev(@NativeType("ALuint const *") IntBuffer sources) {
/* 1164 */     nalSourcePausev(sources.remaining(), MemoryUtil.memAddress(sources));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void nalSourceStopv(int n, long sources) {
/* 1175 */     long __functionAddress = (AL.getICD()).alSourceStopv;
/* 1176 */     JNI.invokePV(n, sources, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("ALvoid")
/*      */   public static void alSourceStopv(@NativeType("ALuint const *") IntBuffer sources) {
/* 1186 */     nalSourceStopv(sources.remaining(), MemoryUtil.memAddress(sources));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void nalSourceRewindv(int n, long sources) {
/* 1197 */     long __functionAddress = (AL.getICD()).alSourceRewindv;
/* 1198 */     JNI.invokePV(n, sources, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("ALvoid")
/*      */   public static void alSourceRewindv(@NativeType("ALuint const *") IntBuffer sources) {
/* 1208 */     nalSourceRewindv(sources.remaining(), MemoryUtil.memAddress(sources));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void nalGenBuffers(int n, long bufferNames) {
/* 1219 */     long __functionAddress = (AL.getICD()).alGenBuffers;
/* 1220 */     JNI.invokePV(n, bufferNames, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("ALvoid")
/*      */   public static void alGenBuffers(@NativeType("ALuint *") IntBuffer bufferNames) {
/* 1230 */     nalGenBuffers(bufferNames.remaining(), MemoryUtil.memAddress(bufferNames));
/*      */   }
/*      */ 
/*      */   
/*      */   @NativeType("ALvoid")
/*      */   public static int alGenBuffers() {
/* 1236 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*      */     try {
/* 1238 */       IntBuffer bufferNames = stack.callocInt(1);
/* 1239 */       nalGenBuffers(1, MemoryUtil.memAddress(bufferNames));
/* 1240 */       return bufferNames.get(0);
/*      */     } finally {
/* 1242 */       stack.setPointer(stackPointer);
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
/*      */   public static void nalDeleteBuffers(int n, long bufferNames) {
/* 1254 */     long __functionAddress = (AL.getICD()).alDeleteBuffers;
/* 1255 */     JNI.invokePV(n, bufferNames, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("ALvoid")
/*      */   public static void alDeleteBuffers(@NativeType("ALuint const *") IntBuffer bufferNames) {
/* 1265 */     nalDeleteBuffers(bufferNames.remaining(), MemoryUtil.memAddress(bufferNames));
/*      */   }
/*      */ 
/*      */   
/*      */   @NativeType("ALvoid")
/*      */   public static void alDeleteBuffers(@NativeType("ALuint const *") int bufferName) {
/* 1271 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*      */     try {
/* 1273 */       IntBuffer bufferNames = stack.ints(bufferName);
/* 1274 */       nalDeleteBuffers(1, MemoryUtil.memAddress(bufferNames));
/*      */     } finally {
/* 1276 */       stack.setPointer(stackPointer);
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
/*      */   @NativeType("ALboolean")
/*      */   public static boolean alIsBuffer(@NativeType("ALuint") int bufferName) {
/* 1289 */     long __functionAddress = (AL.getICD()).alIsBuffer;
/* 1290 */     return JNI.invokeZ(bufferName, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void nalGetBufferf(int bufferName, int paramName, long value) {
/* 1297 */     long __functionAddress = (AL.getICD()).alGetBufferf;
/* 1298 */     JNI.invokePV(bufferName, paramName, value, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("ALvoid")
/*      */   public static void alGetBufferf(@NativeType("ALuint") int bufferName, @NativeType("ALenum") int paramName, @NativeType("ALfloat *") FloatBuffer value) {
/* 1310 */     if (Checks.CHECKS) {
/* 1311 */       Checks.check(value, 1);
/*      */     }
/* 1313 */     nalGetBufferf(bufferName, paramName, MemoryUtil.memAddress(value));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("ALvoid")
/*      */   public static float alGetBufferf(@NativeType("ALuint") int bufferName, @NativeType("ALenum") int paramName) {
/* 1324 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*      */     try {
/* 1326 */       FloatBuffer value = stack.callocFloat(1);
/* 1327 */       nalGetBufferf(bufferName, paramName, MemoryUtil.memAddress(value));
/* 1328 */       return value.get(0);
/*      */     } finally {
/* 1330 */       stack.setPointer(stackPointer);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void nalGetBufferi(int bufferName, int paramName, long value) {
/* 1338 */     long __functionAddress = (AL.getICD()).alGetBufferi;
/* 1339 */     JNI.invokePV(bufferName, paramName, value, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("ALvoid")
/*      */   public static void alGetBufferi(@NativeType("ALuint") int bufferName, @NativeType("ALenum") int paramName, @NativeType("ALint *") IntBuffer value) {
/* 1351 */     if (Checks.CHECKS) {
/* 1352 */       Checks.check(value, 1);
/*      */     }
/* 1354 */     nalGetBufferi(bufferName, paramName, MemoryUtil.memAddress(value));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("ALvoid")
/*      */   public static int alGetBufferi(@NativeType("ALuint") int bufferName, @NativeType("ALenum") int paramName) {
/* 1365 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*      */     try {
/* 1367 */       IntBuffer value = stack.callocInt(1);
/* 1368 */       nalGetBufferi(bufferName, paramName, MemoryUtil.memAddress(value));
/* 1369 */       return value.get(0);
/*      */     } finally {
/* 1371 */       stack.setPointer(stackPointer);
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
/*      */   public static void nalBufferData(int bufferName, int format, long data, int size, int frequency) {
/* 1383 */     long __functionAddress = (AL.getICD()).alBufferData;
/* 1384 */     JNI.invokePV(bufferName, format, data, size, frequency, __functionAddress);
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
/*      */   @NativeType("ALvoid")
/*      */   public static void alBufferData(@NativeType("ALuint") int bufferName, @NativeType("ALenum") int format, @NativeType("ALvoid const *") ByteBuffer data, @NativeType("ALsizei") int frequency) {
/* 1410 */     nalBufferData(bufferName, format, MemoryUtil.memAddress(data), data.remaining(), frequency);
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
/*      */   @NativeType("ALvoid")
/*      */   public static void alBufferData(@NativeType("ALuint") int bufferName, @NativeType("ALenum") int format, @NativeType("ALvoid const *") ShortBuffer data, @NativeType("ALsizei") int frequency) {
/* 1436 */     nalBufferData(bufferName, format, MemoryUtil.memAddress(data), data.remaining() << 1, frequency);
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
/*      */   @NativeType("ALvoid")
/*      */   public static void alBufferData(@NativeType("ALuint") int bufferName, @NativeType("ALenum") int format, @NativeType("ALvoid const *") IntBuffer data, @NativeType("ALsizei") int frequency) {
/* 1462 */     nalBufferData(bufferName, format, MemoryUtil.memAddress(data), data.remaining() << 2, frequency);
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
/*      */   @NativeType("ALvoid")
/*      */   public static void alBufferData(@NativeType("ALuint") int bufferName, @NativeType("ALenum") int format, @NativeType("ALvoid const *") FloatBuffer data, @NativeType("ALsizei") int frequency) {
/* 1488 */     nalBufferData(bufferName, format, MemoryUtil.memAddress(data), data.remaining() << 2, frequency);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static int nalGetEnumValue(long enumName) {
/* 1495 */     long __functionAddress = (AL.getICD()).alGetEnumValue;
/* 1496 */     return JNI.invokePI(enumName, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("ALuint")
/*      */   public static int alGetEnumValue(@NativeType("ALchar const *") ByteBuffer enumName) {
/* 1506 */     if (Checks.CHECKS) {
/* 1507 */       Checks.checkNT1(enumName);
/*      */     }
/* 1509 */     return nalGetEnumValue(MemoryUtil.memAddress(enumName));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("ALuint")
/*      */   public static int alGetEnumValue(@NativeType("ALchar const *") CharSequence enumName) {
/* 1519 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*      */     try {
/* 1521 */       stack.nASCII(enumName, true);
/* 1522 */       long enumNameEncoded = stack.getPointerAddress();
/* 1523 */       return nalGetEnumValue(enumNameEncoded);
/*      */     } finally {
/* 1525 */       stack.setPointer(stackPointer);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static long nalGetProcAddress(long funcName) {
/* 1533 */     long __functionAddress = (AL.getICD()).alGetProcAddress;
/* 1534 */     return JNI.invokePP(funcName, __functionAddress);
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
/*      */   public static long alGetProcAddress(@NativeType("ALchar const *") ByteBuffer funcName) {
/* 1550 */     if (Checks.CHECKS) {
/* 1551 */       Checks.checkNT1(funcName);
/*      */     }
/* 1553 */     return nalGetProcAddress(MemoryUtil.memAddress(funcName));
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
/*      */   public static long alGetProcAddress(@NativeType("ALchar const *") CharSequence funcName) {
/* 1569 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*      */     try {
/* 1571 */       stack.nASCII(funcName, true);
/* 1572 */       long funcNameEncoded = stack.getPointerAddress();
/* 1573 */       return nalGetProcAddress(funcNameEncoded);
/*      */     } finally {
/* 1575 */       stack.setPointer(stackPointer);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean nalIsExtensionPresent(long extName) {
/* 1583 */     long __functionAddress = (AL.getICD()).alIsExtensionPresent;
/* 1584 */     return JNI.invokePZ(extName, __functionAddress);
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
/*      */   @NativeType("ALCboolean")
/*      */   public static boolean alIsExtensionPresent(@NativeType("ALchar const *") ByteBuffer extName) {
/* 1597 */     if (Checks.CHECKS) {
/* 1598 */       Checks.checkNT1(extName);
/*      */     }
/* 1600 */     return nalIsExtensionPresent(MemoryUtil.memAddress(extName));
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
/*      */   @NativeType("ALCboolean")
/*      */   public static boolean alIsExtensionPresent(@NativeType("ALchar const *") CharSequence extName) {
/* 1613 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*      */     try {
/* 1615 */       stack.nASCII(extName, true);
/* 1616 */       long extNameEncoded = stack.getPointerAddress();
/* 1617 */       return nalIsExtensionPresent(extNameEncoded);
/*      */     } finally {
/* 1619 */       stack.setPointer(stackPointer);
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   @NativeType("ALvoid")
/*      */   public static void alGetIntegerv(@NativeType("ALenum") int paramName, @NativeType("ALint *") int[] dest) {
/* 1626 */     long __functionAddress = (AL.getICD()).alGetIntegerv;
/* 1627 */     if (Checks.CHECKS) {
/* 1628 */       Checks.check(dest, 1);
/*      */     }
/* 1630 */     JNI.invokePV(paramName, dest, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   @NativeType("ALvoid")
/*      */   public static void alGetFloatv(@NativeType("ALenum") int paramName, @NativeType("ALfloat *") float[] dest) {
/* 1636 */     long __functionAddress = (AL.getICD()).alGetFloatv;
/* 1637 */     if (Checks.CHECKS) {
/* 1638 */       Checks.check(dest, 1);
/*      */     }
/* 1640 */     JNI.invokePV(paramName, dest, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   @NativeType("ALvoid")
/*      */   public static void alGetDoublev(@NativeType("ALenum") int paramName, @NativeType("ALdouble *") double[] dest) {
/* 1646 */     long __functionAddress = (AL.getICD()).alGetDoublev;
/* 1647 */     if (Checks.CHECKS) {
/* 1648 */       Checks.check(dest, 1);
/*      */     }
/* 1650 */     JNI.invokePV(paramName, dest, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   @NativeType("ALvoid")
/*      */   public static void alListenerfv(@NativeType("ALenum") int paramName, @NativeType("ALfloat const *") float[] values) {
/* 1656 */     long __functionAddress = (AL.getICD()).alListenerfv;
/* 1657 */     if (Checks.CHECKS) {
/* 1658 */       Checks.check(values, 1);
/*      */     }
/* 1660 */     JNI.invokePV(paramName, values, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   @NativeType("ALvoid")
/*      */   public static void alGetListenerf(@NativeType("ALenum") int paramName, @NativeType("ALfloat *") float[] value) {
/* 1666 */     long __functionAddress = (AL.getICD()).alGetListenerf;
/* 1667 */     if (Checks.CHECKS) {
/* 1668 */       Checks.check(value, 1);
/*      */     }
/* 1670 */     JNI.invokePV(paramName, value, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   @NativeType("ALvoid")
/*      */   public static void alGetListeneri(@NativeType("ALenum") int paramName, @NativeType("ALint *") int[] value) {
/* 1676 */     long __functionAddress = (AL.getICD()).alGetListeneri;
/* 1677 */     if (Checks.CHECKS) {
/* 1678 */       Checks.check(value, 1);
/*      */     }
/* 1680 */     JNI.invokePV(paramName, value, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   @NativeType("ALvoid")
/*      */   public static void alGetListener3f(@NativeType("ALenum") int paramName, @NativeType("ALfloat *") float[] value1, @NativeType("ALfloat *") float[] value2, @NativeType("ALfloat *") float[] value3) {
/* 1686 */     long __functionAddress = (AL.getICD()).alGetListener3f;
/* 1687 */     if (Checks.CHECKS) {
/* 1688 */       Checks.check(value1, 1);
/* 1689 */       Checks.check(value2, 1);
/* 1690 */       Checks.check(value3, 1);
/*      */     } 
/* 1692 */     JNI.invokePPPV(paramName, value1, value2, value3, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   @NativeType("ALvoid")
/*      */   public static void alGetListenerfv(@NativeType("ALenum") int paramName, @NativeType("ALfloat *") float[] values) {
/* 1698 */     long __functionAddress = (AL.getICD()).alGetListenerfv;
/* 1699 */     if (Checks.CHECKS) {
/* 1700 */       Checks.check(values, 1);
/*      */     }
/* 1702 */     JNI.invokePV(paramName, values, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   @NativeType("ALvoid")
/*      */   public static void alGenSources(@NativeType("ALuint *") int[] srcNames) {
/* 1708 */     long __functionAddress = (AL.getICD()).alGenSources;
/* 1709 */     JNI.invokePV(srcNames.length, srcNames, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   @NativeType("ALvoid")
/*      */   public static void alDeleteSources(@NativeType("ALuint *") int[] sources) {
/* 1715 */     long __functionAddress = (AL.getICD()).alDeleteSources;
/* 1716 */     JNI.invokePV(sources.length, sources, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   @NativeType("ALvoid")
/*      */   public static void alSourcefv(@NativeType("ALuint") int source, @NativeType("ALenum") int param, @NativeType("ALfloat const *") float[] values) {
/* 1722 */     long __functionAddress = (AL.getICD()).alSourcefv;
/* 1723 */     if (Checks.CHECKS) {
/* 1724 */       Checks.check(values, 1);
/*      */     }
/* 1726 */     JNI.invokePV(source, param, values, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   @NativeType("ALvoid")
/*      */   public static void alGetSourcef(@NativeType("ALuint") int source, @NativeType("ALenum") int param, @NativeType("ALfloat *") float[] value) {
/* 1732 */     long __functionAddress = (AL.getICD()).alGetSourcef;
/* 1733 */     if (Checks.CHECKS) {
/* 1734 */       Checks.check(value, 1);
/*      */     }
/* 1736 */     JNI.invokePV(source, param, value, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   @NativeType("ALvoid")
/*      */   public static void alGetSource3f(@NativeType("ALuint") int source, @NativeType("ALenum") int param, @NativeType("ALfloat *") float[] v1, @NativeType("ALfloat *") float[] v2, @NativeType("ALfloat *") float[] v3) {
/* 1742 */     long __functionAddress = (AL.getICD()).alGetSource3f;
/* 1743 */     if (Checks.CHECKS) {
/* 1744 */       Checks.check(v1, 1);
/* 1745 */       Checks.check(v2, 1);
/* 1746 */       Checks.check(v3, 1);
/*      */     } 
/* 1748 */     JNI.invokePPPV(source, param, v1, v2, v3, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   @NativeType("ALvoid")
/*      */   public static void alGetSourcefv(@NativeType("ALuint") int source, @NativeType("ALenum") int param, @NativeType("ALfloat *") float[] values) {
/* 1754 */     long __functionAddress = (AL.getICD()).alGetSourcefv;
/* 1755 */     if (Checks.CHECKS) {
/* 1756 */       Checks.check(values, 1);
/*      */     }
/* 1758 */     JNI.invokePV(source, param, values, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   @NativeType("ALvoid")
/*      */   public static void alGetSourcei(@NativeType("ALuint") int source, @NativeType("ALenum") int param, @NativeType("ALint *") int[] value) {
/* 1764 */     long __functionAddress = (AL.getICD()).alGetSourcei;
/* 1765 */     if (Checks.CHECKS) {
/* 1766 */       Checks.check(value, 1);
/*      */     }
/* 1768 */     JNI.invokePV(source, param, value, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   @NativeType("ALvoid")
/*      */   public static void alGetSourceiv(@NativeType("ALuint") int source, @NativeType("ALenum") int param, @NativeType("ALint *") int[] values) {
/* 1774 */     long __functionAddress = (AL.getICD()).alGetSourceiv;
/* 1775 */     if (Checks.CHECKS) {
/* 1776 */       Checks.check(values, 1);
/*      */     }
/* 1778 */     JNI.invokePV(source, param, values, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   @NativeType("ALvoid")
/*      */   public static void alSourceQueueBuffers(@NativeType("ALuint") int sourceName, @NativeType("ALuint *") int[] bufferNames) {
/* 1784 */     long __functionAddress = (AL.getICD()).alSourceQueueBuffers;
/* 1785 */     JNI.invokePV(sourceName, bufferNames.length, bufferNames, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   @NativeType("ALvoid")
/*      */   public static void alSourceUnqueueBuffers(@NativeType("ALuint") int sourceName, @NativeType("ALuint *") int[] bufferNames) {
/* 1791 */     long __functionAddress = (AL.getICD()).alSourceUnqueueBuffers;
/* 1792 */     JNI.invokePV(sourceName, bufferNames.length, bufferNames, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   @NativeType("ALvoid")
/*      */   public static void alSourcePlayv(@NativeType("ALuint const *") int[] sources) {
/* 1798 */     long __functionAddress = (AL.getICD()).alSourcePlayv;
/* 1799 */     JNI.invokePV(sources.length, sources, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   @NativeType("ALvoid")
/*      */   public static void alSourcePausev(@NativeType("ALuint const *") int[] sources) {
/* 1805 */     long __functionAddress = (AL.getICD()).alSourcePausev;
/* 1806 */     JNI.invokePV(sources.length, sources, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   @NativeType("ALvoid")
/*      */   public static void alSourceStopv(@NativeType("ALuint const *") int[] sources) {
/* 1812 */     long __functionAddress = (AL.getICD()).alSourceStopv;
/* 1813 */     JNI.invokePV(sources.length, sources, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   @NativeType("ALvoid")
/*      */   public static void alSourceRewindv(@NativeType("ALuint const *") int[] sources) {
/* 1819 */     long __functionAddress = (AL.getICD()).alSourceRewindv;
/* 1820 */     JNI.invokePV(sources.length, sources, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   @NativeType("ALvoid")
/*      */   public static void alGenBuffers(@NativeType("ALuint *") int[] bufferNames) {
/* 1826 */     long __functionAddress = (AL.getICD()).alGenBuffers;
/* 1827 */     JNI.invokePV(bufferNames.length, bufferNames, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   @NativeType("ALvoid")
/*      */   public static void alDeleteBuffers(@NativeType("ALuint const *") int[] bufferNames) {
/* 1833 */     long __functionAddress = (AL.getICD()).alDeleteBuffers;
/* 1834 */     JNI.invokePV(bufferNames.length, bufferNames, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   @NativeType("ALvoid")
/*      */   public static void alGetBufferf(@NativeType("ALuint") int bufferName, @NativeType("ALenum") int paramName, @NativeType("ALfloat *") float[] value) {
/* 1840 */     long __functionAddress = (AL.getICD()).alGetBufferf;
/* 1841 */     if (Checks.CHECKS) {
/* 1842 */       Checks.check(value, 1);
/*      */     }
/* 1844 */     JNI.invokePV(bufferName, paramName, value, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   @NativeType("ALvoid")
/*      */   public static void alGetBufferi(@NativeType("ALuint") int bufferName, @NativeType("ALenum") int paramName, @NativeType("ALint *") int[] value) {
/* 1850 */     long __functionAddress = (AL.getICD()).alGetBufferi;
/* 1851 */     if (Checks.CHECKS) {
/* 1852 */       Checks.check(value, 1);
/*      */     }
/* 1854 */     JNI.invokePV(bufferName, paramName, value, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   @NativeType("ALvoid")
/*      */   public static void alBufferData(@NativeType("ALuint") int bufferName, @NativeType("ALenum") int format, @NativeType("ALvoid const *") short[] data, @NativeType("ALsizei") int frequency) {
/* 1860 */     long __functionAddress = (AL.getICD()).alBufferData;
/* 1861 */     JNI.invokePV(bufferName, format, data, data.length << 1, frequency, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   @NativeType("ALvoid")
/*      */   public static void alBufferData(@NativeType("ALuint") int bufferName, @NativeType("ALenum") int format, @NativeType("ALvoid const *") int[] data, @NativeType("ALsizei") int frequency) {
/* 1867 */     long __functionAddress = (AL.getICD()).alBufferData;
/* 1868 */     JNI.invokePV(bufferName, format, data, data.length << 2, frequency, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   @NativeType("ALvoid")
/*      */   public static void alBufferData(@NativeType("ALuint") int bufferName, @NativeType("ALenum") int format, @NativeType("ALvoid const *") float[] data, @NativeType("ALsizei") int frequency) {
/* 1874 */     long __functionAddress = (AL.getICD()).alBufferData;
/* 1875 */     JNI.invokePV(bufferName, format, data, data.length << 2, frequency, __functionAddress);
/*      */   }
/*      */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\openal\AL10.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */