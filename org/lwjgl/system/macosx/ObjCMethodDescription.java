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
/*     */ @NativeType("struct objc_method_description")
/*     */ public class ObjCMethodDescription
/*     */   extends Struct
/*     */   implements NativeResource
/*     */ {
/*     */   public static final int SIZEOF;
/*     */   public static final int ALIGNOF;
/*     */   public static final int NAME;
/*     */   public static final int TYPES;
/*     */   
/*     */   static {
/*  51 */     Struct.Layout layout = __struct(new Struct.Member[] {
/*  52 */           __member(POINTER_SIZE), 
/*  53 */           __member(POINTER_SIZE)
/*     */         });
/*     */     
/*  56 */     SIZEOF = layout.getSize();
/*  57 */     ALIGNOF = layout.getAlignment();
/*     */     
/*  59 */     NAME = layout.offsetof(0);
/*  60 */     TYPES = layout.offsetof(1);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ObjCMethodDescription(ByteBuffer container) {
/*  70 */     super(MemoryUtil.memAddress(container), __checkContainer(container, SIZEOF));
/*     */   }
/*     */   
/*     */   public int sizeof() {
/*  74 */     return SIZEOF;
/*     */   }
/*     */   @NativeType("SEL")
/*     */   public long name() {
/*  78 */     return nname(address());
/*     */   } @NativeType("char *")
/*     */   public ByteBuffer types() {
/*  81 */     return ntypes(address());
/*     */   } @NativeType("char *")
/*     */   public String typesString() {
/*  84 */     return ntypesString(address());
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static ObjCMethodDescription malloc() {
/*  90 */     return (ObjCMethodDescription)wrap(ObjCMethodDescription.class, MemoryUtil.nmemAllocChecked(SIZEOF));
/*     */   }
/*     */ 
/*     */   
/*     */   public static ObjCMethodDescription calloc() {
/*  95 */     return (ObjCMethodDescription)wrap(ObjCMethodDescription.class, MemoryUtil.nmemCallocChecked(1L, SIZEOF));
/*     */   }
/*     */ 
/*     */   
/*     */   public static ObjCMethodDescription create() {
/* 100 */     ByteBuffer container = BufferUtils.createByteBuffer(SIZEOF);
/* 101 */     return (ObjCMethodDescription)wrap(ObjCMethodDescription.class, MemoryUtil.memAddress(container), container);
/*     */   }
/*     */ 
/*     */   
/*     */   public static ObjCMethodDescription create(long address) {
/* 106 */     return (ObjCMethodDescription)wrap(ObjCMethodDescription.class, address);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public static ObjCMethodDescription createSafe(long address) {
/* 112 */     return (address == 0L) ? null : (ObjCMethodDescription)wrap(ObjCMethodDescription.class, address);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer malloc(int capacity) {
/* 121 */     return (Buffer)wrap(Buffer.class, MemoryUtil.nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer calloc(int capacity) {
/* 130 */     return (Buffer)wrap(Buffer.class, MemoryUtil.nmemCallocChecked(capacity, SIZEOF), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer create(int capacity) {
/* 139 */     ByteBuffer container = __create(capacity, SIZEOF);
/* 140 */     return (Buffer)wrap(Buffer.class, MemoryUtil.memAddress(container), capacity, container);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer create(long address, int capacity) {
/* 150 */     return (Buffer)wrap(Buffer.class, address, capacity);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public static Buffer createSafe(long address, int capacity) {
/* 156 */     return (address == 0L) ? null : (Buffer)wrap(Buffer.class, address, capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static ObjCMethodDescription mallocStack() {
/* 163 */     return mallocStack(MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */   
/*     */   public static ObjCMethodDescription callocStack() {
/* 168 */     return callocStack(MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static ObjCMethodDescription mallocStack(MemoryStack stack) {
/* 177 */     return (ObjCMethodDescription)wrap(ObjCMethodDescription.class, stack.nmalloc(ALIGNOF, SIZEOF));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static ObjCMethodDescription callocStack(MemoryStack stack) {
/* 186 */     return (ObjCMethodDescription)wrap(ObjCMethodDescription.class, stack.ncalloc(ALIGNOF, 1, SIZEOF));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer mallocStack(int capacity) {
/* 195 */     return mallocStack(capacity, MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer callocStack(int capacity) {
/* 204 */     return callocStack(capacity, MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer mallocStack(int capacity, MemoryStack stack) {
/* 214 */     return (Buffer)wrap(Buffer.class, stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer callocStack(int capacity, MemoryStack stack) {
/* 224 */     return (Buffer)wrap(Buffer.class, stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static long nname(long struct) {
/* 230 */     return MemoryUtil.memGetAddress(struct + NAME);
/*     */   } public static ByteBuffer ntypes(long struct) {
/* 232 */     return MemoryUtil.memByteBufferNT1(MemoryUtil.memGetAddress(struct + TYPES));
/*     */   } public static String ntypesString(long struct) {
/* 234 */     return MemoryUtil.memUTF8(MemoryUtil.memGetAddress(struct + TYPES));
/*     */   }
/*     */   
/*     */   public static class Buffer
/*     */     extends StructBuffer<ObjCMethodDescription, Buffer>
/*     */     implements NativeResource
/*     */   {
/* 241 */     private static final ObjCMethodDescription ELEMENT_FACTORY = ObjCMethodDescription.create(-1L);
/*     */ 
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
/* 253 */       super(container, container.remaining() / ObjCMethodDescription.SIZEOF);
/*     */     }
/*     */     
/*     */     public Buffer(long address, int cap) {
/* 257 */       super(address, null, -1, 0, cap, cap);
/*     */     }
/*     */     
/*     */     Buffer(long address, @Nullable ByteBuffer container, int mark, int pos, int lim, int cap) {
/* 261 */       super(address, container, mark, pos, lim, cap);
/*     */     }
/*     */ 
/*     */     
/*     */     protected Buffer self() {
/* 266 */       return this;
/*     */     }
/*     */ 
/*     */     
/*     */     protected ObjCMethodDescription getElementFactory() {
/* 271 */       return ELEMENT_FACTORY;
/*     */     }
/*     */     
/*     */     @NativeType("SEL")
/*     */     public long name() {
/* 276 */       return ObjCMethodDescription.nname(address());
/*     */     } @NativeType("char *")
/*     */     public ByteBuffer types() {
/* 279 */       return ObjCMethodDescription.ntypes(address());
/*     */     } @NativeType("char *")
/*     */     public String typesString() {
/* 282 */       return ObjCMethodDescription.ntypesString(address());
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\system\macosx\ObjCMethodDescription.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */