/*     */ package org.lwjgl.system.macosx;
/*     */ 
/*     */ import java.nio.ByteBuffer;
/*     */ import javax.annotation.Nullable;
/*     */ import org.lwjgl.BufferUtils;
/*     */ import org.lwjgl.system.Checks;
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
/*     */ @NativeType("struct objc_property_attribute_t")
/*     */ public class ObjCPropertyAttribute
/*     */   extends Struct
/*     */   implements NativeResource
/*     */ {
/*     */   public static final int SIZEOF;
/*     */   public static final int ALIGNOF;
/*     */   public static final int NAME;
/*     */   public static final int VALUE;
/*     */   
/*     */   static {
/*  52 */     Struct.Layout layout = __struct(new Struct.Member[] {
/*  53 */           __member(POINTER_SIZE), 
/*  54 */           __member(POINTER_SIZE)
/*     */         });
/*     */     
/*  57 */     SIZEOF = layout.getSize();
/*  58 */     ALIGNOF = layout.getAlignment();
/*     */     
/*  60 */     NAME = layout.offsetof(0);
/*  61 */     VALUE = layout.offsetof(1);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ObjCPropertyAttribute(ByteBuffer container) {
/*  71 */     super(MemoryUtil.memAddress(container), __checkContainer(container, SIZEOF));
/*     */   }
/*     */   
/*     */   public int sizeof() {
/*  75 */     return SIZEOF;
/*     */   }
/*     */   @NativeType("char *")
/*     */   public ByteBuffer name() {
/*  79 */     return nname(address());
/*     */   } @NativeType("char *")
/*     */   public String nameString() {
/*  82 */     return nnameString(address());
/*     */   } @NativeType("char *")
/*     */   public ByteBuffer value() {
/*  85 */     return nvalue(address());
/*     */   } @NativeType("char *")
/*     */   public String valueString() {
/*  88 */     return nvalueString(address());
/*     */   }
/*     */   public ObjCPropertyAttribute name(@NativeType("char *") ByteBuffer value) {
/*  91 */     nname(address(), value); return this;
/*     */   } public ObjCPropertyAttribute value(@NativeType("char *") ByteBuffer value) {
/*  93 */     nvalue(address(), value); return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ObjCPropertyAttribute set(ByteBuffer name, ByteBuffer value) {
/* 100 */     name(name);
/* 101 */     value(value);
/*     */     
/* 103 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ObjCPropertyAttribute set(ObjCPropertyAttribute src) {
/* 114 */     MemoryUtil.memCopy(src.address(), address(), SIZEOF);
/* 115 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static ObjCPropertyAttribute malloc() {
/* 122 */     return (ObjCPropertyAttribute)wrap(ObjCPropertyAttribute.class, MemoryUtil.nmemAllocChecked(SIZEOF));
/*     */   }
/*     */ 
/*     */   
/*     */   public static ObjCPropertyAttribute calloc() {
/* 127 */     return (ObjCPropertyAttribute)wrap(ObjCPropertyAttribute.class, MemoryUtil.nmemCallocChecked(1L, SIZEOF));
/*     */   }
/*     */ 
/*     */   
/*     */   public static ObjCPropertyAttribute create() {
/* 132 */     ByteBuffer container = BufferUtils.createByteBuffer(SIZEOF);
/* 133 */     return (ObjCPropertyAttribute)wrap(ObjCPropertyAttribute.class, MemoryUtil.memAddress(container), container);
/*     */   }
/*     */ 
/*     */   
/*     */   public static ObjCPropertyAttribute create(long address) {
/* 138 */     return (ObjCPropertyAttribute)wrap(ObjCPropertyAttribute.class, address);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public static ObjCPropertyAttribute createSafe(long address) {
/* 144 */     return (address == 0L) ? null : (ObjCPropertyAttribute)wrap(ObjCPropertyAttribute.class, address);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer malloc(int capacity) {
/* 153 */     return (Buffer)wrap(Buffer.class, MemoryUtil.nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer calloc(int capacity) {
/* 162 */     return (Buffer)wrap(Buffer.class, MemoryUtil.nmemCallocChecked(capacity, SIZEOF), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer create(int capacity) {
/* 171 */     ByteBuffer container = __create(capacity, SIZEOF);
/* 172 */     return (Buffer)wrap(Buffer.class, MemoryUtil.memAddress(container), capacity, container);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer create(long address, int capacity) {
/* 182 */     return (Buffer)wrap(Buffer.class, address, capacity);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public static Buffer createSafe(long address, int capacity) {
/* 188 */     return (address == 0L) ? null : (Buffer)wrap(Buffer.class, address, capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static ObjCPropertyAttribute mallocStack() {
/* 195 */     return mallocStack(MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */   
/*     */   public static ObjCPropertyAttribute callocStack() {
/* 200 */     return callocStack(MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static ObjCPropertyAttribute mallocStack(MemoryStack stack) {
/* 209 */     return (ObjCPropertyAttribute)wrap(ObjCPropertyAttribute.class, stack.nmalloc(ALIGNOF, SIZEOF));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static ObjCPropertyAttribute callocStack(MemoryStack stack) {
/* 218 */     return (ObjCPropertyAttribute)wrap(ObjCPropertyAttribute.class, stack.ncalloc(ALIGNOF, 1, SIZEOF));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer mallocStack(int capacity) {
/* 227 */     return mallocStack(capacity, MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer callocStack(int capacity) {
/* 236 */     return callocStack(capacity, MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer mallocStack(int capacity, MemoryStack stack) {
/* 246 */     return (Buffer)wrap(Buffer.class, stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer callocStack(int capacity, MemoryStack stack) {
/* 256 */     return (Buffer)wrap(Buffer.class, stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static ByteBuffer nname(long struct) {
/* 262 */     return MemoryUtil.memByteBufferNT1(MemoryUtil.memGetAddress(struct + NAME));
/*     */   } public static String nnameString(long struct) {
/* 264 */     return MemoryUtil.memUTF8(MemoryUtil.memGetAddress(struct + NAME));
/*     */   } public static ByteBuffer nvalue(long struct) {
/* 266 */     return MemoryUtil.memByteBufferNT1(MemoryUtil.memGetAddress(struct + VALUE));
/*     */   } public static String nvalueString(long struct) {
/* 268 */     return MemoryUtil.memUTF8(MemoryUtil.memGetAddress(struct + VALUE));
/*     */   }
/*     */   
/*     */   public static void nname(long struct, ByteBuffer value) {
/* 272 */     if (Checks.CHECKS) Checks.checkNT1(value); 
/* 273 */     MemoryUtil.memPutAddress(struct + NAME, MemoryUtil.memAddress(value));
/*     */   }
/*     */   
/*     */   public static void nvalue(long struct, ByteBuffer value) {
/* 277 */     if (Checks.CHECKS) Checks.checkNT1(value); 
/* 278 */     MemoryUtil.memPutAddress(struct + VALUE, MemoryUtil.memAddress(value));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void validate(long struct) {
/* 287 */     Checks.check(MemoryUtil.memGetAddress(struct + NAME));
/* 288 */     Checks.check(MemoryUtil.memGetAddress(struct + VALUE));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void validate(long array, int count) {
/* 298 */     for (int i = 0; i < count; i++) {
/* 299 */       validate(array + Integer.toUnsignedLong(i) * SIZEOF);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public static class Buffer
/*     */     extends StructBuffer<ObjCPropertyAttribute, Buffer>
/*     */     implements NativeResource
/*     */   {
/* 308 */     private static final ObjCPropertyAttribute ELEMENT_FACTORY = ObjCPropertyAttribute.create(-1L);
/*     */ 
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
/* 320 */       super(container, container.remaining() / ObjCPropertyAttribute.SIZEOF);
/*     */     }
/*     */     
/*     */     public Buffer(long address, int cap) {
/* 324 */       super(address, null, -1, 0, cap, cap);
/*     */     }
/*     */     
/*     */     Buffer(long address, @Nullable ByteBuffer container, int mark, int pos, int lim, int cap) {
/* 328 */       super(address, container, mark, pos, lim, cap);
/*     */     }
/*     */ 
/*     */     
/*     */     protected Buffer self() {
/* 333 */       return this;
/*     */     }
/*     */ 
/*     */     
/*     */     protected ObjCPropertyAttribute getElementFactory() {
/* 338 */       return ELEMENT_FACTORY;
/*     */     }
/*     */     
/*     */     @NativeType("char *")
/*     */     public ByteBuffer name() {
/* 343 */       return ObjCPropertyAttribute.nname(address());
/*     */     } @NativeType("char *")
/*     */     public String nameString() {
/* 346 */       return ObjCPropertyAttribute.nnameString(address());
/*     */     } @NativeType("char *")
/*     */     public ByteBuffer value() {
/* 349 */       return ObjCPropertyAttribute.nvalue(address());
/*     */     } @NativeType("char *")
/*     */     public String valueString() {
/* 352 */       return ObjCPropertyAttribute.nvalueString(address());
/*     */     }
/*     */     public Buffer name(@NativeType("char *") ByteBuffer value) {
/* 355 */       ObjCPropertyAttribute.nname(address(), value); return this;
/*     */     } public Buffer value(@NativeType("char *") ByteBuffer value) {
/* 357 */       ObjCPropertyAttribute.nvalue(address(), value); return this;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\system\macosx\ObjCPropertyAttribute.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */