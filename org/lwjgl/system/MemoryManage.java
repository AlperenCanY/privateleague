/*     */ package org.lwjgl.system;
/*     */ 
/*     */ import java.util.Arrays;
/*     */ import java.util.HashMap;
/*     */ import java.util.Map;
/*     */ import java.util.concurrent.ConcurrentHashMap;
/*     */ import java.util.concurrent.ConcurrentMap;
/*     */ import java.util.concurrent.atomic.AtomicLong;
/*     */ import javax.annotation.Nullable;
/*     */ import org.lwjgl.system.dyncall.DynCallback;
/*     */ import org.lwjgl.system.libc.LibCStdlib;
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
/*     */ final class MemoryManage
/*     */ {
/*     */   static MemoryUtil.MemoryAllocator getInstance() {
/*  26 */     Object allocator = Configuration.MEMORY_ALLOCATOR.get();
/*  27 */     if (allocator instanceof MemoryUtil.MemoryAllocator) {
/*  28 */       return (MemoryUtil.MemoryAllocator)allocator;
/*     */     }
/*     */     
/*  31 */     if (!"system".equals(allocator)) {
/*     */       String className;
/*  33 */       if (allocator == null || "jemalloc".equals(allocator)) {
/*  34 */         className = "org.lwjgl.system.jemalloc.JEmallocAllocator";
/*  35 */       } else if ("rpmalloc".equals(allocator)) {
/*  36 */         className = "org.lwjgl.system.rpmalloc.RPmallocAllocator";
/*     */       } else {
/*  38 */         className = allocator.toString();
/*     */       } 
/*     */       
/*     */       try {
/*  42 */         Class<?> allocatorClass = Class.forName(className);
/*  43 */         return allocatorClass.getConstructor(new Class[0]).newInstance(new Object[0]);
/*  44 */       } catch (Throwable t) {
/*  45 */         if (Checks.DEBUG && allocator != null) {
/*  46 */           t.printStackTrace(APIUtil.DEBUG_STREAM);
/*     */         }
/*  48 */         APIUtil.apiLog(String.format("Warning: Failed to instantiate memory allocator: %s. Using the system default.", new Object[] { className }));
/*     */       } 
/*     */     } 
/*     */     
/*  52 */     return new StdlibAllocator();
/*     */   }
/*     */   
/*     */   private static class StdlibAllocator implements MemoryUtil.MemoryAllocator {
/*     */     private StdlibAllocator() {}
/*     */     
/*  58 */     public long getMalloc() { return MemoryAccessJNI.malloc; }
/*  59 */     public long getCalloc() { return MemoryAccessJNI.calloc; }
/*  60 */     public long getRealloc() { return MemoryAccessJNI.realloc; }
/*  61 */     public long getFree() { return MemoryAccessJNI.free; }
/*  62 */     public long getAlignedAlloc() { return MemoryAccessJNI.aligned_alloc; } public long getAlignedFree() {
/*  63 */       return MemoryAccessJNI.aligned_free;
/*     */     }
/*  65 */     public long malloc(long size) { return LibCStdlib.nmalloc(size); }
/*  66 */     public long calloc(long num, long size) { return LibCStdlib.ncalloc(num, size); }
/*  67 */     public long realloc(long ptr, long size) { return LibCStdlib.nrealloc(ptr, size); }
/*  68 */     public void free(long ptr) { LibCStdlib.nfree(ptr); }
/*  69 */     public long aligned_alloc(long alignment, long size) { return LibCStdlib.naligned_alloc(alignment, size); } public void aligned_free(long ptr) {
/*  70 */       LibCStdlib.naligned_free(ptr);
/*     */     }
/*     */   }
/*     */   
/*     */   static class DebugAllocator
/*     */     implements MemoryUtil.MemoryAllocator
/*     */   {
/*  77 */     private static final ConcurrentMap<Long, Allocation> ALLOCATIONS = new ConcurrentHashMap<>();
/*  78 */     private static final ConcurrentMap<Long, String> THREADS = new ConcurrentHashMap<>();
/*     */     
/*     */     private final MemoryUtil.MemoryAllocator allocator;
/*     */     
/*     */     private final long[] callbacks;
/*     */     
/*     */     DebugAllocator(MemoryUtil.MemoryAllocator allocator) {
/*  85 */       this.allocator = allocator;
/*     */       
/*  87 */       this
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 144 */         .callbacks = new long[] { (new CallbackI.P() { public String getSignature() { return "(p)p"; } public long callback(long args) { long size = DynCallback.dcbArgPointer(args); return MemoryManage.DebugAllocator.this.malloc(size); } }).address(), (new CallbackI.P() { public String getSignature() { return "(pp)p"; } public long callback(long args) { long num = DynCallback.dcbArgPointer(args); long size = DynCallback.dcbArgPointer(args); return MemoryManage.DebugAllocator.this.calloc(num, size); } }).address(), (new CallbackI.P() { public String getSignature() { return "(pp)p"; } public long callback(long args) { long ptr = DynCallback.dcbArgPointer(args); long size = DynCallback.dcbArgPointer(args); return MemoryManage.DebugAllocator.this.realloc(ptr, size); } }).address(), (new CallbackI.V() { public String getSignature() { return "(p)v"; } public void callback(long args) { long ptr = DynCallback.dcbArgPointer(args); MemoryManage.DebugAllocator.this.free(ptr); } }).address(), (new CallbackI.P() { public String getSignature() { return "(pp)p"; } public long callback(long args) { long alignment = DynCallback.dcbArgPointer(args); long size = DynCallback.dcbArgPointer(args); return MemoryManage.DebugAllocator.this.aligned_alloc(alignment, size); } }).address(), (new CallbackI.V() { public String getSignature() { return "(p)v"; } public void callback(long args) { long ptr = DynCallback.dcbArgPointer(args); MemoryManage.DebugAllocator.this.aligned_free(ptr); } }).address() };
/*     */ 
/*     */       
/* 147 */       Runtime.getRuntime().addShutdownHook(new Thread(() -> {
/*     */               for (long callback : this.callbacks) {
/*     */                 Callback.free(callback);
/*     */               }
/*     */               if (ALLOCATIONS.isEmpty()) {
/*     */                 return;
/*     */               }
/*     */               for (Map.Entry<Long, Allocation> entry : ALLOCATIONS.entrySet()) {
/*     */                 Long address = entry.getKey();
/*     */                 Allocation allocation = entry.getValue();
/*     */                 APIUtil.DEBUG_STREAM.format("[LWJGL] %d bytes leaked, thread %d (%s), address: 0x%s\n", new Object[] { Long.valueOf(allocation.size), Long.valueOf(allocation.threadId), THREADS.get(Long.valueOf(allocation.threadId)), Long.toHexString(address.longValue()).toUpperCase() });
/*     */                 for (Object el : allocation.stackTrace) {
/*     */                   APIUtil.DEBUG_STREAM.format("\tat %s\n", new Object[] { el.toString() });
/*     */                 } 
/*     */               } 
/*     */             }));
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public long getMalloc() {
/* 174 */       return this.callbacks[0];
/* 175 */     } public long getCalloc() { return this.callbacks[1]; }
/* 176 */     public long getRealloc() { return this.callbacks[2]; }
/* 177 */     public long getFree() { return this.callbacks[3]; }
/* 178 */     public long getAlignedAlloc() { return this.callbacks[4]; } public long getAlignedFree() {
/* 179 */       return this.callbacks[5];
/*     */     }
/*     */     public long malloc(long size) {
/* 182 */       return track(this.allocator.malloc(size), size);
/*     */     }
/*     */ 
/*     */     
/*     */     public long calloc(long num, long size) {
/* 187 */       return track(this.allocator.calloc(num, size), num * size);
/*     */     }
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
/*     */     public long realloc(long ptr, long size) {
/* 205 */       long oldSize = untrack(ptr);
/*     */       
/* 207 */       long address = this.allocator.realloc(ptr, size);
/*     */       
/* 209 */       if (address != 0L) {
/* 210 */         track(address, size);
/* 211 */       } else if (size != 0L) {
/* 212 */         track(ptr, oldSize);
/*     */       } 
/*     */       
/* 215 */       return address;
/*     */     }
/*     */ 
/*     */     
/*     */     public void free(long ptr) {
/* 220 */       untrack(ptr);
/* 221 */       this.allocator.free(ptr);
/*     */     }
/*     */ 
/*     */     
/*     */     public long aligned_alloc(long alignment, long size) {
/* 226 */       return track(this.allocator.aligned_alloc(alignment, size), size);
/*     */     }
/*     */ 
/*     */     
/*     */     public void aligned_free(long ptr) {
/* 231 */       untrack(ptr);
/* 232 */       this.allocator.aligned_free(ptr);
/*     */     }
/*     */     
/*     */     static long track(long address, long size) {
/* 236 */       if (address != 0L) {
/* 237 */         Thread t = Thread.currentThread();
/* 238 */         Long threadId = Long.valueOf(t.getId());
/* 239 */         if (!THREADS.containsKey(threadId)) {
/* 240 */           THREADS.put(threadId, t.getName());
/*     */         }
/*     */         
/* 243 */         Allocation allocation = ALLOCATIONS.put(Long.valueOf(address), new Allocation(StackWalkUtil.stackWalkGetTrace(), size));
/* 244 */         if (allocation != null) {
/* 245 */           throw new IllegalStateException("The memory address specified is already being tracked: 0x" + Long.toHexString(address).toUpperCase());
/*     */         }
/*     */       } 
/*     */       
/* 249 */       return address;
/*     */     }
/*     */     
/*     */     static long untrack(long address) {
/* 253 */       if (address == 0L) {
/* 254 */         return 0L;
/*     */       }
/*     */       
/* 257 */       Allocation allocation = ALLOCATIONS.remove(Long.valueOf(address));
/* 258 */       if (allocation == null) {
/* 259 */         throw new IllegalStateException("The memory address specified is not being tracked: 0x" + Long.toHexString(address).toUpperCase());
/*     */       }
/*     */       
/* 262 */       return allocation.size;
/*     */     }
/*     */ 
/*     */     
/*     */     private static class Allocation
/*     */     {
/*     */       private final Object[] stackTrace;
/*     */       
/*     */       @Nullable
/*     */       private StackTraceElement[] elements;
/*     */       final long size;
/*     */       final long threadId;
/*     */       
/*     */       Allocation(Object[] stackTrace, long size) {
/* 276 */         this.stackTrace = stackTrace;
/* 277 */         this.size = size;
/* 278 */         this.threadId = Thread.currentThread().getId();
/*     */       }
/*     */       
/*     */       private StackTraceElement[] getElements() {
/* 282 */         if (this.elements == null) {
/* 283 */           this.elements = StackWalkUtil.stackWalkArray(this.stackTrace);
/*     */         }
/*     */         
/* 286 */         return this.elements;
/*     */       }
/*     */ 
/*     */       
/*     */       public boolean equals(Object o) {
/* 291 */         if (this == o) {
/* 292 */           return true;
/*     */         }
/* 294 */         if (o == null || getClass() != o.getClass()) {
/* 295 */           return false;
/*     */         }
/*     */         
/* 298 */         Allocation that = (Allocation)o;
/*     */         
/* 300 */         return Arrays.equals((Object[])getElements(), (Object[])that.getElements());
/*     */       }
/*     */ 
/*     */       
/*     */       public int hashCode() {
/* 305 */         return Arrays.hashCode((Object[])getElements());
/*     */       }
/*     */     }
/*     */ 
/*     */     
/*     */     static void report(MemoryUtil.MemoryAllocationReport report) {
/* 311 */       for (Map.Entry<Long, Allocation> entry : ALLOCATIONS.entrySet()) {
/* 312 */         Allocation allocation = entry.getValue();
/* 313 */         report.invoke(((Long)entry.getKey()).longValue(), allocation.size, allocation.threadId, THREADS.get(Long.valueOf(allocation.threadId)), allocation.getElements());
/*     */       } 
/*     */     }
/*     */     
/*     */     private static <T> void aggregate(T t, long size, Map<T, AtomicLong> map) {
/* 318 */       AtomicLong node = map.computeIfAbsent(t, k -> new AtomicLong());
/* 319 */       node.set(node.get() + size);
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     static void report(MemoryUtil.MemoryAllocationReport report, MemoryUtil.MemoryAllocationReport.Aggregate groupByStackTrace, boolean groupByThread) {
/*     */       long total;
/*     */       Map<StackTraceElement, AtomicLong> mapMethod;
/*     */       Map<Allocation, AtomicLong> mapStackTrace;
/* 328 */       switch (groupByStackTrace) {
/*     */         case ALL:
/* 330 */           if (groupByThread) {
/* 331 */             Map<Long, AtomicLong> mapThread = new HashMap<>();
/* 332 */             for (Allocation allocation : ALLOCATIONS.values()) {
/* 333 */               aggregate(Long.valueOf(allocation.threadId), allocation.size, mapThread);
/*     */             }
/* 335 */             for (Map.Entry<Long, AtomicLong> entry : mapThread.entrySet())
/* 336 */               report.invoke(0L, ((AtomicLong)entry.getValue()).get(), ((Long)entry.getKey()).longValue(), THREADS.get(entry.getKey()), (StackTraceElement[])null); 
/*     */             break;
/*     */           } 
/* 339 */           total = 0L;
/* 340 */           for (Allocation allocation : ALLOCATIONS.values()) {
/* 341 */             total += allocation.size;
/*     */           }
/* 343 */           report.invoke(0L, total, 0L, null, (StackTraceElement[])null);
/*     */           break;
/*     */ 
/*     */         
/*     */         case GROUP_BY_METHOD:
/* 348 */           if (groupByThread) {
/* 349 */             Map<Long, Map<StackTraceElement, AtomicLong>> mapThreadMethod = new HashMap<>();
/* 350 */             for (Allocation allocation : ALLOCATIONS.values()) {
/* 351 */               Map<StackTraceElement, AtomicLong> map = mapThreadMethod.computeIfAbsent(Long.valueOf(allocation.threadId), k -> new HashMap<>());
/* 352 */               aggregate(allocation.getElements()[0], allocation.size, map);
/*     */             } 
/*     */             
/* 355 */             for (Map.Entry<Long, Map<StackTraceElement, AtomicLong>> tms : mapThreadMethod.entrySet()) {
/* 356 */               long threadId = ((Long)tms.getKey()).longValue();
/* 357 */               Map<StackTraceElement, AtomicLong> mapmapMethod = tms.getValue();
/*     */               
/* 359 */               for (Map.Entry<StackTraceElement, AtomicLong> ms : mapmapMethod.entrySet()) {
/* 360 */                 report.invoke(0L, ((AtomicLong)ms.getValue()).get(), threadId, THREADS.get(Long.valueOf(threadId)), new StackTraceElement[] { ms.getKey() });
/*     */               } 
/*     */             }  break;
/*     */           } 
/* 364 */           mapMethod = new HashMap<>();
/* 365 */           for (Allocation allocation : ALLOCATIONS.values()) {
/* 366 */             aggregate(allocation.getElements()[0], allocation.size, mapMethod);
/*     */           }
/* 368 */           for (Map.Entry<StackTraceElement, AtomicLong> ms : mapMethod.entrySet()) {
/* 369 */             report.invoke(0L, ((AtomicLong)ms.getValue()).get(), 0L, null, new StackTraceElement[] { ms.getKey() });
/*     */           } 
/*     */           break;
/*     */ 
/*     */         
/*     */         case GROUP_BY_STACKTRACE:
/* 375 */           if (groupByThread) {
/* 376 */             Map<Long, Map<Allocation, AtomicLong>> mapThreadStackTrace = new HashMap<>();
/* 377 */             for (Allocation allocation : ALLOCATIONS.values()) {
/* 378 */               Map<Allocation, AtomicLong> map = mapThreadStackTrace.computeIfAbsent(Long.valueOf(allocation.threadId), k -> new HashMap<>());
/* 379 */               aggregate(allocation, allocation.size, map);
/*     */             } 
/*     */             
/* 382 */             for (Map.Entry<Long, Map<Allocation, AtomicLong>> tss : mapThreadStackTrace.entrySet()) {
/* 383 */               long threadId = ((Long)tss.getKey()).longValue();
/* 384 */               Map<Allocation, AtomicLong> map = tss.getValue();
/*     */               
/* 386 */               for (Map.Entry<Allocation, AtomicLong> ss : map.entrySet())
/* 387 */                 report.invoke(0L, ((AtomicLong)ss.getValue()).get(), threadId, THREADS.get(Long.valueOf(threadId)), ((Allocation)ss.getKey()).getElements()); 
/*     */             } 
/*     */             break;
/*     */           } 
/* 391 */           mapStackTrace = new HashMap<>();
/* 392 */           for (Allocation allocation : ALLOCATIONS.values()) {
/* 393 */             aggregate(allocation, allocation.size, mapStackTrace);
/*     */           }
/* 395 */           for (Map.Entry<Allocation, AtomicLong> ss : mapStackTrace.entrySet())
/* 396 */             report.invoke(0L, ((AtomicLong)ss.getValue()).get(), 0L, null, ((Allocation)ss.getKey()).getElements()); 
/*     */           break;
/*     */       } 
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\system\MemoryManage.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */