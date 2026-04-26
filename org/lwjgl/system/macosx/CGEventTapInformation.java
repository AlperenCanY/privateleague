/*     */ package org.lwjgl.system.macosx;
/*     */ 
/*     */ import java.nio.ByteBuffer;
/*     */ import javax.annotation.Nullable;
/*     */ import org.lwjgl.BufferUtils;
/*     */ import org.lwjgl.system.CustomBuffer;
/*     */ import org.lwjgl.system.MemoryStack;
/*     */ import org.lwjgl.system.MemoryUtil;
/*     */ import org.lwjgl.system.NativeResource;
/*     */ import org.lwjgl.system.NativeType;
/*     */ import org.lwjgl.system.Struct;
/*     */ import org.lwjgl.system.StructBuffer;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class CGEventTapInformation
/*     */   extends Struct
/*     */   implements NativeResource
/*     */ {
/*     */   public static final int SIZEOF;
/*     */   public static final int ALIGNOF;
/*     */   public static final int EVENTTAPID;
/*     */   public static final int TAPPOINT;
/*     */   public static final int OPTIONS;
/*     */   public static final int EVENTSOFINTEREST;
/*     */   public static final int TAPPINGPROCESS;
/*     */   public static final int PROCESSBEINGTAPPED;
/*     */   public static final int ENABLED;
/*     */   public static final int MINUSECLATENCY;
/*     */   public static final int AVGUSECLATENCY;
/*     */   public static final int MAXUSECLATENCY;
/*     */   
/*     */   static {
/*  73 */     Struct.Layout layout = __struct(new Struct.Member[] {
/*  74 */           __member(4), 
/*  75 */           __member(4), 
/*  76 */           __member(4), 
/*  77 */           __member(8), 
/*  78 */           __member(POINTER_SIZE), 
/*  79 */           __member(POINTER_SIZE), 
/*  80 */           __member(1), 
/*  81 */           __member(4), 
/*  82 */           __member(4), 
/*  83 */           __member(4)
/*     */         });
/*     */     
/*  86 */     SIZEOF = layout.getSize();
/*  87 */     ALIGNOF = layout.getAlignment();
/*     */     
/*  89 */     EVENTTAPID = layout.offsetof(0);
/*  90 */     TAPPOINT = layout.offsetof(1);
/*  91 */     OPTIONS = layout.offsetof(2);
/*  92 */     EVENTSOFINTEREST = layout.offsetof(3);
/*  93 */     TAPPINGPROCESS = layout.offsetof(4);
/*  94 */     PROCESSBEINGTAPPED = layout.offsetof(5);
/*  95 */     ENABLED = layout.offsetof(6);
/*  96 */     MINUSECLATENCY = layout.offsetof(7);
/*  97 */     AVGUSECLATENCY = layout.offsetof(8);
/*  98 */     MAXUSECLATENCY = layout.offsetof(9);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public CGEventTapInformation(ByteBuffer container) {
/* 108 */     super(MemoryUtil.memAddress(container), __checkContainer(container, SIZEOF));
/*     */   }
/*     */   
/*     */   public int sizeof() {
/* 112 */     return SIZEOF;
/*     */   }
/*     */   @NativeType("uint32_t")
/*     */   public int eventTapID() {
/* 116 */     return neventTapID(address());
/*     */   } @NativeType("CGEventTapLocation")
/*     */   public int tapPoint() {
/* 119 */     return ntapPoint(address());
/*     */   } @NativeType("CGEventTapOptions")
/*     */   public int options() {
/* 122 */     return noptions(address());
/*     */   } @NativeType("CGEventMask")
/*     */   public long eventsOfInterest() {
/* 125 */     return neventsOfInterest(address());
/*     */   } @NativeType("pid_t")
/*     */   public long tappingProcess() {
/* 128 */     return ntappingProcess(address());
/*     */   } @NativeType("pid_t")
/*     */   public long processBeingTapped() {
/* 131 */     return nprocessBeingTapped(address());
/*     */   } @NativeType("bool")
/*     */   public boolean enabled() {
/* 134 */     return nenabled(address());
/*     */   } public float minUsecLatency() {
/* 136 */     return nminUsecLatency(address());
/*     */   } public float avgUsecLatency() {
/* 138 */     return navgUsecLatency(address());
/*     */   } public float maxUsecLatency() {
/* 140 */     return nmaxUsecLatency(address());
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static CGEventTapInformation malloc() {
/* 146 */     return (CGEventTapInformation)wrap(CGEventTapInformation.class, MemoryUtil.nmemAllocChecked(SIZEOF));
/*     */   }
/*     */ 
/*     */   
/*     */   public static CGEventTapInformation calloc() {
/* 151 */     return (CGEventTapInformation)wrap(CGEventTapInformation.class, MemoryUtil.nmemCallocChecked(1L, SIZEOF));
/*     */   }
/*     */ 
/*     */   
/*     */   public static CGEventTapInformation create() {
/* 156 */     ByteBuffer container = BufferUtils.createByteBuffer(SIZEOF);
/* 157 */     return (CGEventTapInformation)wrap(CGEventTapInformation.class, MemoryUtil.memAddress(container), container);
/*     */   }
/*     */ 
/*     */   
/*     */   public static CGEventTapInformation create(long address) {
/* 162 */     return (CGEventTapInformation)wrap(CGEventTapInformation.class, address);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public static CGEventTapInformation createSafe(long address) {
/* 168 */     return (address == 0L) ? null : (CGEventTapInformation)wrap(CGEventTapInformation.class, address);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer malloc(int capacity) {
/* 177 */     return (Buffer)wrap(Buffer.class, MemoryUtil.nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer calloc(int capacity) {
/* 186 */     return (Buffer)wrap(Buffer.class, MemoryUtil.nmemCallocChecked(capacity, SIZEOF), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer create(int capacity) {
/* 195 */     ByteBuffer container = __create(capacity, SIZEOF);
/* 196 */     return (Buffer)wrap(Buffer.class, MemoryUtil.memAddress(container), capacity, container);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer create(long address, int capacity) {
/* 206 */     return (Buffer)wrap(Buffer.class, address, capacity);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public static Buffer createSafe(long address, int capacity) {
/* 212 */     return (address == 0L) ? null : (Buffer)wrap(Buffer.class, address, capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static CGEventTapInformation mallocStack() {
/* 219 */     return mallocStack(MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */   
/*     */   public static CGEventTapInformation callocStack() {
/* 224 */     return callocStack(MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static CGEventTapInformation mallocStack(MemoryStack stack) {
/* 233 */     return (CGEventTapInformation)wrap(CGEventTapInformation.class, stack.nmalloc(ALIGNOF, SIZEOF));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static CGEventTapInformation callocStack(MemoryStack stack) {
/* 242 */     return (CGEventTapInformation)wrap(CGEventTapInformation.class, stack.ncalloc(ALIGNOF, 1, SIZEOF));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer mallocStack(int capacity) {
/* 251 */     return mallocStack(capacity, MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer callocStack(int capacity) {
/* 260 */     return callocStack(capacity, MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer mallocStack(int capacity, MemoryStack stack) {
/* 270 */     return (Buffer)wrap(Buffer.class, stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer callocStack(int capacity, MemoryStack stack) {
/* 280 */     return (Buffer)wrap(Buffer.class, stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static int neventTapID(long struct) {
/* 286 */     return UNSAFE.getInt(null, struct + EVENTTAPID);
/*     */   } public static int ntapPoint(long struct) {
/* 288 */     return UNSAFE.getInt(null, struct + TAPPOINT);
/*     */   } public static int noptions(long struct) {
/* 290 */     return UNSAFE.getInt(null, struct + OPTIONS);
/*     */   } public static long neventsOfInterest(long struct) {
/* 292 */     return UNSAFE.getLong(null, struct + EVENTSOFINTEREST);
/*     */   } public static long ntappingProcess(long struct) {
/* 294 */     return MemoryUtil.memGetAddress(struct + TAPPINGPROCESS);
/*     */   } public static long nprocessBeingTapped(long struct) {
/* 296 */     return MemoryUtil.memGetAddress(struct + PROCESSBEINGTAPPED);
/*     */   } public static boolean nenabled(long struct) {
/* 298 */     return (UNSAFE.getByte(null, struct + ENABLED) != 0);
/*     */   } public static float nminUsecLatency(long struct) {
/* 300 */     return UNSAFE.getFloat(null, struct + MINUSECLATENCY);
/*     */   } public static float navgUsecLatency(long struct) {
/* 302 */     return UNSAFE.getFloat(null, struct + AVGUSECLATENCY);
/*     */   } public static float nmaxUsecLatency(long struct) {
/* 304 */     return UNSAFE.getFloat(null, struct + MAXUSECLATENCY);
/*     */   }
/*     */   
/*     */   public static class Buffer
/*     */     extends StructBuffer<CGEventTapInformation, Buffer>
/*     */     implements NativeResource
/*     */   {
/* 311 */     private static final CGEventTapInformation ELEMENT_FACTORY = CGEventTapInformation.create(-1L);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public Buffer(ByteBuffer container) {
/* 323 */       super(container, container.remaining() / CGEventTapInformation.SIZEOF);
/*     */     }
/*     */     
/*     */     public Buffer(long address, int cap) {
/* 327 */       super(address, null, -1, 0, cap, cap);
/*     */     }
/*     */     
/*     */     Buffer(long address, @Nullable ByteBuffer container, int mark, int pos, int lim, int cap) {
/* 331 */       super(address, container, mark, pos, lim, cap);
/*     */     }
/*     */ 
/*     */     
/*     */     protected Buffer self() {
/* 336 */       return this;
/*     */     }
/*     */ 
/*     */     
/*     */     protected CGEventTapInformation getElementFactory() {
/* 341 */       return ELEMENT_FACTORY;
/*     */     }
/*     */     
/*     */     @NativeType("uint32_t")
/*     */     public int eventTapID() {
/* 346 */       return CGEventTapInformation.neventTapID(address());
/*     */     } @NativeType("CGEventTapLocation")
/*     */     public int tapPoint() {
/* 349 */       return CGEventTapInformation.ntapPoint(address());
/*     */     } @NativeType("CGEventTapOptions")
/*     */     public int options() {
/* 352 */       return CGEventTapInformation.noptions(address());
/*     */     } @NativeType("CGEventMask")
/*     */     public long eventsOfInterest() {
/* 355 */       return CGEventTapInformation.neventsOfInterest(address());
/*     */     } @NativeType("pid_t")
/*     */     public long tappingProcess() {
/* 358 */       return CGEventTapInformation.ntappingProcess(address());
/*     */     } @NativeType("pid_t")
/*     */     public long processBeingTapped() {
/* 361 */       return CGEventTapInformation.nprocessBeingTapped(address());
/*     */     } @NativeType("bool")
/*     */     public boolean enabled() {
/* 364 */       return CGEventTapInformation.nenabled(address());
/*     */     } public float minUsecLatency() {
/* 366 */       return CGEventTapInformation.nminUsecLatency(address());
/*     */     } public float avgUsecLatency() {
/* 368 */       return CGEventTapInformation.navgUsecLatency(address());
/*     */     } public float maxUsecLatency() {
/* 370 */       return CGEventTapInformation.nmaxUsecLatency(address());
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\system\macosx\CGEventTapInformation.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */