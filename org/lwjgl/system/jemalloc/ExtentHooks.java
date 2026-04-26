/*     */ package org.lwjgl.system.jemalloc;
/*     */ 
/*     */ import java.nio.ByteBuffer;
/*     */ import javax.annotation.Nullable;
/*     */ import org.lwjgl.BufferUtils;
/*     */ import org.lwjgl.system.Checks;
/*     */ import org.lwjgl.system.MemoryStack;
/*     */ import org.lwjgl.system.MemoryUtil;
/*     */ import org.lwjgl.system.NativeResource;
/*     */ import org.lwjgl.system.NativeType;
/*     */ import org.lwjgl.system.Pointer;
/*     */ import org.lwjgl.system.Struct;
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
/*     */ @NativeType("struct extent_hooks_t")
/*     */ public class ExtentHooks
/*     */   extends Struct
/*     */   implements NativeResource
/*     */ {
/*     */   public static final int SIZEOF;
/*     */   public static final int ALIGNOF;
/*     */   public static final int ALLOC;
/*     */   public static final int DALLOC;
/*     */   public static final int DESTROY;
/*     */   public static final int COMMIT;
/*     */   public static final int DECOMMIT;
/*     */   public static final int PURGE_LAZY;
/*     */   public static final int PURGE_FORCED;
/*     */   public static final int SPLIT;
/*     */   public static final int MERGE;
/*     */   
/*     */   static {
/*  78 */     Struct.Layout layout = __struct(new Struct.Member[] {
/*  79 */           __member(POINTER_SIZE), 
/*  80 */           __member(POINTER_SIZE), 
/*  81 */           __member(POINTER_SIZE), 
/*  82 */           __member(POINTER_SIZE), 
/*  83 */           __member(POINTER_SIZE), 
/*  84 */           __member(POINTER_SIZE), 
/*  85 */           __member(POINTER_SIZE), 
/*  86 */           __member(POINTER_SIZE), 
/*  87 */           __member(POINTER_SIZE)
/*     */         });
/*     */     
/*  90 */     SIZEOF = layout.getSize();
/*  91 */     ALIGNOF = layout.getAlignment();
/*     */     
/*  93 */     ALLOC = layout.offsetof(0);
/*  94 */     DALLOC = layout.offsetof(1);
/*  95 */     DESTROY = layout.offsetof(2);
/*  96 */     COMMIT = layout.offsetof(3);
/*  97 */     DECOMMIT = layout.offsetof(4);
/*  98 */     PURGE_LAZY = layout.offsetof(5);
/*  99 */     PURGE_FORCED = layout.offsetof(6);
/* 100 */     SPLIT = layout.offsetof(7);
/* 101 */     MERGE = layout.offsetof(8);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ExtentHooks(ByteBuffer container) {
/* 111 */     super(MemoryUtil.memAddress(container), __checkContainer(container, SIZEOF));
/*     */   }
/*     */   
/*     */   public int sizeof() {
/* 115 */     return SIZEOF;
/*     */   }
/*     */   @NativeType("extent_alloc_t")
/*     */   public ExtentAlloc alloc() {
/* 119 */     return nalloc(address());
/*     */   } @Nullable
/*     */   @NativeType("extent_dalloc_t")
/*     */   public ExtentDalloc dalloc() {
/* 123 */     return ndalloc(address());
/*     */   } @Nullable
/*     */   @NativeType("extent_destroy_t")
/*     */   public ExtentDestroy destroy() {
/* 127 */     return ndestroy(address());
/*     */   } @Nullable
/*     */   @NativeType("extent_commit_t")
/*     */   public ExtentCommit commit() {
/* 131 */     return ncommit(address());
/*     */   } @Nullable
/*     */   @NativeType("extent_decommit_t")
/*     */   public ExtentDecommit decommit() {
/* 135 */     return ndecommit(address());
/*     */   } @Nullable
/*     */   @NativeType("extent_purge_t")
/*     */   public ExtentPurge purge_lazy() {
/* 139 */     return npurge_lazy(address());
/*     */   } @Nullable
/*     */   @NativeType("extent_purge_t")
/*     */   public ExtentPurge purge_forced() {
/* 143 */     return npurge_forced(address());
/*     */   } @Nullable
/*     */   @NativeType("extent_split_t")
/*     */   public ExtentSplit split() {
/* 147 */     return nsplit(address());
/*     */   } @Nullable
/*     */   @NativeType("extent_merge_t")
/*     */   public ExtentMerge merge() {
/* 151 */     return nmerge(address());
/*     */   }
/*     */   public ExtentHooks alloc(@NativeType("extent_alloc_t") ExtentAllocI value) {
/* 154 */     nalloc(address(), value); return this;
/*     */   } public ExtentHooks dalloc(@Nullable @NativeType("extent_dalloc_t") ExtentDallocI value) {
/* 156 */     ndalloc(address(), value); return this;
/*     */   } public ExtentHooks destroy(@Nullable @NativeType("extent_destroy_t") ExtentDestroyI value) {
/* 158 */     ndestroy(address(), value); return this;
/*     */   } public ExtentHooks commit(@Nullable @NativeType("extent_commit_t") ExtentCommitI value) {
/* 160 */     ncommit(address(), value); return this;
/*     */   } public ExtentHooks decommit(@Nullable @NativeType("extent_decommit_t") ExtentDecommitI value) {
/* 162 */     ndecommit(address(), value); return this;
/*     */   } public ExtentHooks purge_lazy(@Nullable @NativeType("extent_purge_t") ExtentPurgeI value) {
/* 164 */     npurge_lazy(address(), value); return this;
/*     */   } public ExtentHooks purge_forced(@Nullable @NativeType("extent_purge_t") ExtentPurgeI value) {
/* 166 */     npurge_forced(address(), value); return this;
/*     */   } public ExtentHooks split(@Nullable @NativeType("extent_split_t") ExtentSplitI value) {
/* 168 */     nsplit(address(), value); return this;
/*     */   } public ExtentHooks merge(@Nullable @NativeType("extent_merge_t") ExtentMergeI value) {
/* 170 */     nmerge(address(), value); return this;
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
/*     */   
/*     */   public ExtentHooks set(ExtentAllocI alloc, ExtentDallocI dalloc, ExtentDestroyI destroy, ExtentCommitI commit, ExtentDecommitI decommit, ExtentPurgeI purge_lazy, ExtentPurgeI purge_forced, ExtentSplitI split, ExtentMergeI merge) {
/* 184 */     alloc(alloc);
/* 185 */     dalloc(dalloc);
/* 186 */     destroy(destroy);
/* 187 */     commit(commit);
/* 188 */     decommit(decommit);
/* 189 */     purge_lazy(purge_lazy);
/* 190 */     purge_forced(purge_forced);
/* 191 */     split(split);
/* 192 */     merge(merge);
/*     */     
/* 194 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ExtentHooks set(ExtentHooks src) {
/* 205 */     MemoryUtil.memCopy(src.address(), address(), SIZEOF);
/* 206 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static ExtentHooks malloc() {
/* 213 */     return (ExtentHooks)wrap(ExtentHooks.class, MemoryUtil.nmemAllocChecked(SIZEOF));
/*     */   }
/*     */ 
/*     */   
/*     */   public static ExtentHooks calloc() {
/* 218 */     return (ExtentHooks)wrap(ExtentHooks.class, MemoryUtil.nmemCallocChecked(1L, SIZEOF));
/*     */   }
/*     */ 
/*     */   
/*     */   public static ExtentHooks create() {
/* 223 */     ByteBuffer container = BufferUtils.createByteBuffer(SIZEOF);
/* 224 */     return (ExtentHooks)wrap(ExtentHooks.class, MemoryUtil.memAddress(container), container);
/*     */   }
/*     */ 
/*     */   
/*     */   public static ExtentHooks create(long address) {
/* 229 */     return (ExtentHooks)wrap(ExtentHooks.class, address);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public static ExtentHooks createSafe(long address) {
/* 235 */     return (address == 0L) ? null : (ExtentHooks)wrap(ExtentHooks.class, address);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static ExtentHooks mallocStack() {
/* 242 */     return mallocStack(MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */   
/*     */   public static ExtentHooks callocStack() {
/* 247 */     return callocStack(MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static ExtentHooks mallocStack(MemoryStack stack) {
/* 256 */     return (ExtentHooks)wrap(ExtentHooks.class, stack.nmalloc(ALIGNOF, SIZEOF));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static ExtentHooks callocStack(MemoryStack stack) {
/* 265 */     return (ExtentHooks)wrap(ExtentHooks.class, stack.ncalloc(ALIGNOF, 1, SIZEOF));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static ExtentAlloc nalloc(long struct) {
/* 271 */     return ExtentAlloc.create(MemoryUtil.memGetAddress(struct + ALLOC));
/*     */   } @Nullable
/* 273 */   public static ExtentDalloc ndalloc(long struct) { return ExtentDalloc.createSafe(MemoryUtil.memGetAddress(struct + DALLOC)); }
/*     */   @Nullable
/* 275 */   public static ExtentDestroy ndestroy(long struct) { return ExtentDestroy.createSafe(MemoryUtil.memGetAddress(struct + DESTROY)); }
/*     */   @Nullable
/* 277 */   public static ExtentCommit ncommit(long struct) { return ExtentCommit.createSafe(MemoryUtil.memGetAddress(struct + COMMIT)); }
/*     */   @Nullable
/* 279 */   public static ExtentDecommit ndecommit(long struct) { return ExtentDecommit.createSafe(MemoryUtil.memGetAddress(struct + DECOMMIT)); }
/*     */   @Nullable
/* 281 */   public static ExtentPurge npurge_lazy(long struct) { return ExtentPurge.createSafe(MemoryUtil.memGetAddress(struct + PURGE_LAZY)); }
/*     */   @Nullable
/* 283 */   public static ExtentPurge npurge_forced(long struct) { return ExtentPurge.createSafe(MemoryUtil.memGetAddress(struct + PURGE_FORCED)); }
/*     */   @Nullable
/* 285 */   public static ExtentSplit nsplit(long struct) { return ExtentSplit.createSafe(MemoryUtil.memGetAddress(struct + SPLIT)); } @Nullable
/*     */   public static ExtentMerge nmerge(long struct) {
/* 287 */     return ExtentMerge.createSafe(MemoryUtil.memGetAddress(struct + MERGE));
/*     */   }
/*     */   public static void nalloc(long struct, ExtentAllocI value) {
/* 290 */     MemoryUtil.memPutAddress(struct + ALLOC, value.address());
/*     */   } public static void ndalloc(long struct, @Nullable ExtentDallocI value) {
/* 292 */     MemoryUtil.memPutAddress(struct + DALLOC, MemoryUtil.memAddressSafe((Pointer)value));
/*     */   } public static void ndestroy(long struct, @Nullable ExtentDestroyI value) {
/* 294 */     MemoryUtil.memPutAddress(struct + DESTROY, MemoryUtil.memAddressSafe((Pointer)value));
/*     */   } public static void ncommit(long struct, @Nullable ExtentCommitI value) {
/* 296 */     MemoryUtil.memPutAddress(struct + COMMIT, MemoryUtil.memAddressSafe((Pointer)value));
/*     */   } public static void ndecommit(long struct, @Nullable ExtentDecommitI value) {
/* 298 */     MemoryUtil.memPutAddress(struct + DECOMMIT, MemoryUtil.memAddressSafe((Pointer)value));
/*     */   } public static void npurge_lazy(long struct, @Nullable ExtentPurgeI value) {
/* 300 */     MemoryUtil.memPutAddress(struct + PURGE_LAZY, MemoryUtil.memAddressSafe((Pointer)value));
/*     */   } public static void npurge_forced(long struct, @Nullable ExtentPurgeI value) {
/* 302 */     MemoryUtil.memPutAddress(struct + PURGE_FORCED, MemoryUtil.memAddressSafe((Pointer)value));
/*     */   } public static void nsplit(long struct, @Nullable ExtentSplitI value) {
/* 304 */     MemoryUtil.memPutAddress(struct + SPLIT, MemoryUtil.memAddressSafe((Pointer)value));
/*     */   } public static void nmerge(long struct, @Nullable ExtentMergeI value) {
/* 306 */     MemoryUtil.memPutAddress(struct + MERGE, MemoryUtil.memAddressSafe((Pointer)value));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void validate(long struct) {
/* 314 */     Checks.check(MemoryUtil.memGetAddress(struct + ALLOC));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void validate(long array, int count) {
/* 324 */     for (int i = 0; i < count; i++)
/* 325 */       validate(array + Integer.toUnsignedLong(i) * SIZEOF); 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\system\jemalloc\ExtentHooks.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */