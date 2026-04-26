/*     */ package org.lwjgl.system;
/*     */ 
/*     */ import java.nio.ByteBuffer;
/*     */ import java.nio.ByteOrder;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import javax.annotation.Nullable;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public abstract class Struct
/*     */   extends Pointer.Default
/*     */ {
/*  19 */   protected static final int DEFAULT_PACK_ALIGNMENT = (Platform.get() == Platform.WINDOWS) ? 8 : 1073741824; protected static final int DEFAULT_ALIGN_AS = 0;
/*     */   private static final long CONTAINER;
/*     */   @Nullable
/*     */   private ByteBuffer container;
/*     */   
/*     */   static {
/*  25 */     Library.initialize();
/*     */     
/*     */     try {
/*  28 */       CONTAINER = UNSAFE.objectFieldOffset(Struct.class.getDeclaredField("container"));
/*  29 */     } catch (Throwable t) {
/*  30 */       throw new UnsupportedOperationException(t);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected Struct(long address, @Nullable ByteBuffer container) {
/*  39 */     super(address);
/*  40 */     this.container = container;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void clear() {
/*  48 */     MemoryUtil.memSet(address(), 0, sizeof());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void free() {
/*  57 */     MemoryUtil.nmemFree(address());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isNull(int memberOffset) {
/*  70 */     if (Checks.DEBUG) {
/*  71 */       checkMemberOffset(memberOffset);
/*     */     }
/*  73 */     return (MemoryUtil.memGetAddress(address() + memberOffset) == 0L);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected static <T extends Struct> T wrap(Class<T> clazz, long address) {
/*     */     Struct struct;
/*     */     try {
/*  82 */       struct = (Struct)UNSAFE.allocateInstance(clazz);
/*  83 */     } catch (InstantiationException e) {
/*  84 */       throw new UnsupportedOperationException(e);
/*     */     } 
/*     */     
/*  87 */     UNSAFE.putLong(struct, ADDRESS, address);
/*     */     
/*  89 */     return (T)struct;
/*     */   }
/*     */ 
/*     */   
/*     */   protected static <T extends Struct> T wrap(Class<T> clazz, long address, ByteBuffer container) {
/*     */     Struct struct;
/*     */     try {
/*  96 */       struct = (Struct)UNSAFE.allocateInstance(clazz);
/*  97 */     } catch (InstantiationException e) {
/*  98 */       throw new UnsupportedOperationException(e);
/*     */     } 
/*     */     
/* 101 */     UNSAFE.putLong(struct, ADDRESS, address);
/* 102 */     UNSAFE.putObject(struct, CONTAINER, container);
/*     */     
/* 104 */     return (T)struct;
/*     */   }
/*     */ 
/*     */   
/*     */   <T extends Struct> T wrap(long address, int index, @Nullable ByteBuffer container) {
/*     */     Struct struct;
/*     */     try {
/* 111 */       struct = (Struct)UNSAFE.allocateInstance(getClass());
/* 112 */     } catch (InstantiationException e) {
/* 113 */       throw new UnsupportedOperationException(e);
/*     */     } 
/*     */     
/* 116 */     UNSAFE.putLong(struct, ADDRESS, address + Integer.toUnsignedLong(index) * sizeof());
/* 117 */     UNSAFE.putObject(struct, CONTAINER, container);
/*     */     
/* 119 */     return (T)struct;
/*     */   }
/*     */   
/*     */   private void checkMemberOffset(int memberOffset) {
/* 123 */     if (memberOffset < 0 || sizeof() - memberOffset < POINTER_SIZE) {
/* 124 */       throw new IllegalArgumentException("Invalid member offset.");
/*     */     }
/*     */   }
/*     */   
/*     */   protected static ByteBuffer __checkContainer(ByteBuffer container, int sizeof) {
/* 129 */     if (Checks.CHECKS) {
/* 130 */       Checks.check(container, sizeof);
/*     */     }
/* 132 */     return container;
/*     */   }
/*     */   
/*     */   private static long getBytes(int elements, int elementSize) {
/* 136 */     return (elements & 0xFFFFFFFFL) * elementSize;
/*     */   }
/*     */   
/*     */   protected static long __checkMalloc(int elements, int elementSize) {
/* 140 */     long bytes = (elements & 0xFFFFFFFFL) * elementSize;
/* 141 */     if (Checks.DEBUG) {
/* 142 */       if (elements < 0) {
/* 143 */         throw new IllegalArgumentException("Invalid number of elements");
/*     */       }
/* 145 */       if (BITS32 && 4294967295L < bytes) {
/* 146 */         throw new IllegalArgumentException("The request allocation is too large");
/*     */       }
/*     */     } 
/* 149 */     return bytes;
/*     */   }
/*     */   
/*     */   protected static ByteBuffer __create(int elements, int elementSize) {
/* 153 */     APIUtil.apiCheckAllocation(elements, getBytes(elements, elementSize), 2147483647L);
/* 154 */     return ByteBuffer.allocateDirect(elements * elementSize).order(ByteOrder.nativeOrder());
/*     */   }
/*     */ 
/*     */   
/*     */   protected static class Member
/*     */   {
/*     */     final int size;
/*     */     
/*     */     final int alignment;
/*     */     final boolean forcedAlignment;
/*     */     int offset;
/*     */     
/*     */     Member(int size, int alignment, boolean forcedAlignment) {
/* 167 */       this.size = size;
/* 168 */       this.alignment = alignment;
/* 169 */       this.forcedAlignment = forcedAlignment;
/*     */     }
/*     */     
/*     */     public int getSize() {
/* 173 */       return this.size;
/*     */     }
/*     */     
/*     */     public int getAlignment() {
/* 177 */       return this.alignment;
/*     */     }
/*     */     
/*     */     public int getAlignment(int packAlignment) {
/* 181 */       return this.forcedAlignment ? this.alignment : Math.min(this.alignment, packAlignment);
/*     */     }
/*     */   }
/*     */   
/*     */   protected static class Layout extends Member {
/*     */     final Struct.Member[] members;
/*     */     
/*     */     Layout(int size, int alignment, boolean forceAlignment, Struct.Member[] members) {
/* 189 */       super(size, alignment, forceAlignment);
/* 190 */       this.members = members;
/*     */     }
/*     */     
/*     */     public int offsetof(int member) {
/* 194 */       return (this.members[member]).offset;
/*     */     }
/*     */   }
/*     */   
/*     */   protected static Member __padding(int size, boolean condition) {
/* 199 */     return __member(condition ? size : 0, 1);
/*     */   }
/*     */   
/*     */   protected static Member __member(int size) {
/* 203 */     return __member(size, size);
/*     */   }
/*     */   
/*     */   protected static Member __member(int size, int alignment) {
/* 207 */     return __member(size, alignment, false);
/*     */   }
/*     */   
/*     */   protected static Member __member(int size, int alignment, boolean forceAlignment) {
/* 211 */     return new Member(size, alignment, forceAlignment);
/*     */   }
/*     */   
/*     */   protected static Member __array(int size, int length) {
/* 215 */     return __array(size, size, length);
/*     */   }
/*     */   protected static Member __array(int size, int alignment, int length) {
/* 218 */     return new Member(size * length, alignment, false);
/*     */   }
/*     */   protected static Member __array(int size, int alignment, boolean forceAlignment, int length) {
/* 221 */     return new Member(size * length, alignment, forceAlignment);
/*     */   }
/*     */   protected static Layout __union(Member... members) {
/* 224 */     return __union(DEFAULT_PACK_ALIGNMENT, 0, members);
/*     */   } protected static Layout __union(int packAlignment, int alignas, Member... members) {
/* 226 */     List<Member> union = new ArrayList<>(members.length);
/*     */     
/* 228 */     int size = 0;
/* 229 */     int alignment = alignas;
/* 230 */     for (Member m : members) {
/* 231 */       size = Math.max(size, m.size);
/* 232 */       alignment = Math.max(alignment, m.getAlignment(packAlignment));
/*     */       
/* 234 */       m.offset = 0;
/* 235 */       union.add(m);
/* 236 */       if (m instanceof Layout) {
/* 237 */         addNestedMembers(m, union, 0);
/*     */       }
/*     */     } 
/*     */     
/* 241 */     return new Layout(size, alignment, (alignas != 0), union.<Member>toArray(new Member[0]));
/*     */   }
/*     */   protected static Layout __struct(Member... members) {
/* 244 */     return __struct(DEFAULT_PACK_ALIGNMENT, 0, members);
/*     */   } protected static Layout __struct(int packAlignment, int alignas, Member... members) {
/* 246 */     List<Member> struct = new ArrayList<>(members.length);
/*     */     
/* 248 */     int size = 0;
/* 249 */     int alignment = alignas;
/* 250 */     for (Member m : members) {
/* 251 */       int memberAlignment = m.getAlignment(packAlignment);
/*     */       
/* 253 */       m.offset = align(size, memberAlignment);
/*     */       
/* 255 */       size = m.offset + m.size;
/* 256 */       alignment = Math.max(alignment, memberAlignment);
/*     */       
/* 258 */       struct.add(m);
/* 259 */       if (m instanceof Layout) {
/* 260 */         addNestedMembers(m, struct, m.offset);
/*     */       }
/*     */     } 
/*     */ 
/*     */     
/* 265 */     size = align(size, alignment);
/*     */     
/* 267 */     return new Layout(size, alignment, (alignas != 0), struct.<Member>toArray(new Member[0]));
/*     */   }
/*     */   
/*     */   private static void addNestedMembers(Member nested, List<Member> members, int offset) {
/* 271 */     Layout layout = (Layout)nested;
/*     */     
/* 273 */     for (Member m : layout.members) {
/* 274 */       m.offset += offset;
/* 275 */       members.add(m);
/*     */     } 
/*     */   }
/*     */   
/*     */   private static int align(int offset, int alignment) {
/* 280 */     return (offset - 1 | alignment - 1) + 1;
/*     */   }
/*     */   
/*     */   public abstract int sizeof();
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\system\Struct.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */