/*    */ package org.lwjgl.system.jemalloc;
/*    */ 
/*    */ import org.lwjgl.system.MemoryUtil;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class JEmallocAllocator
/*    */   implements MemoryUtil.MemoryAllocator
/*    */ {
/*    */   static {
/* 17 */     JEmalloc.getLibrary();
/*    */   }
/*    */   
/*    */   public long getMalloc() {
/* 21 */     return JEmalloc.Functions.malloc;
/*    */   }
/*    */   public long getCalloc() {
/* 24 */     return JEmalloc.Functions.calloc;
/*    */   }
/*    */   public long getRealloc() {
/* 27 */     return JEmalloc.Functions.realloc;
/*    */   }
/*    */   public long getFree() {
/* 30 */     return JEmalloc.Functions.free;
/*    */   }
/*    */   public long getAlignedAlloc() {
/* 33 */     return JEmalloc.Functions.aligned_alloc;
/*    */   }
/*    */   public long getAlignedFree() {
/* 36 */     return JEmalloc.Functions.free;
/*    */   }
/*    */   
/*    */   public long malloc(long size) {
/* 40 */     return JEmalloc.nje_malloc(size);
/*    */   }
/*    */ 
/*    */   
/*    */   public long calloc(long num, long size) {
/* 45 */     return JEmalloc.nje_calloc(num, size);
/*    */   }
/*    */ 
/*    */   
/*    */   public long realloc(long ptr, long size) {
/* 50 */     return JEmalloc.nje_realloc(ptr, size);
/*    */   }
/*    */ 
/*    */   
/*    */   public void free(long ptr) {
/* 55 */     JEmalloc.nje_free(ptr);
/*    */   }
/*    */ 
/*    */   
/*    */   public long aligned_alloc(long alignment, long size) {
/* 60 */     return JEmalloc.nje_aligned_alloc(alignment, size);
/*    */   }
/*    */ 
/*    */   
/*    */   public void aligned_free(long ptr) {
/* 65 */     JEmalloc.nje_free(ptr);
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\system\jemalloc\JEmallocAllocator.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */