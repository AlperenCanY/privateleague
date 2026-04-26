/*     */ package org.lwjgl.system.linux;
/*     */ 
/*     */ import java.nio.ByteBuffer;
/*     */ import javax.annotation.Nullable;
/*     */ import org.lwjgl.system.CustomBuffer;
/*     */ import org.lwjgl.system.MemoryUtil;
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
/*     */ public class XTimeCoord
/*     */   extends Struct
/*     */ {
/*     */   public static final int SIZEOF;
/*     */   public static final int ALIGNOF;
/*     */   public static final int TIME;
/*     */   public static final int X;
/*     */   public static final int Y;
/*     */   
/*     */   static {
/*  49 */     Struct.Layout layout = __struct(new Struct.Member[] {
/*  50 */           __member(CLONG_SIZE), 
/*  51 */           __member(2), 
/*  52 */           __member(2)
/*     */         });
/*     */     
/*  55 */     SIZEOF = layout.getSize();
/*  56 */     ALIGNOF = layout.getAlignment();
/*     */     
/*  58 */     TIME = layout.offsetof(0);
/*  59 */     X = layout.offsetof(1);
/*  60 */     Y = layout.offsetof(2);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public XTimeCoord(ByteBuffer container) {
/*  70 */     super(MemoryUtil.memAddress(container), __checkContainer(container, SIZEOF));
/*     */   }
/*     */   
/*     */   public int sizeof() {
/*  74 */     return SIZEOF;
/*     */   }
/*     */   @NativeType("Time")
/*     */   public long time() {
/*  78 */     return ntime(address());
/*     */   } public short x() {
/*  80 */     return nx(address());
/*     */   } public short y() {
/*  82 */     return ny(address());
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static XTimeCoord create(long address) {
/*  88 */     return (XTimeCoord)wrap(XTimeCoord.class, address);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public static XTimeCoord createSafe(long address) {
/*  94 */     return (address == 0L) ? null : (XTimeCoord)wrap(XTimeCoord.class, address);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer create(long address, int capacity) {
/* 104 */     return (Buffer)wrap(Buffer.class, address, capacity);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public static Buffer createSafe(long address, int capacity) {
/* 110 */     return (address == 0L) ? null : (Buffer)wrap(Buffer.class, address, capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static long ntime(long struct) {
/* 116 */     return MemoryUtil.memGetCLong(struct + TIME);
/*     */   } public static short nx(long struct) {
/* 118 */     return UNSAFE.getShort(null, struct + X);
/*     */   } public static short ny(long struct) {
/* 120 */     return UNSAFE.getShort(null, struct + Y);
/*     */   }
/*     */ 
/*     */   
/*     */   public static class Buffer
/*     */     extends StructBuffer<XTimeCoord, Buffer>
/*     */   {
/* 127 */     private static final XTimeCoord ELEMENT_FACTORY = XTimeCoord.create(-1L);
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
/* 139 */       super(container, container.remaining() / XTimeCoord.SIZEOF);
/*     */     }
/*     */     
/*     */     public Buffer(long address, int cap) {
/* 143 */       super(address, null, -1, 0, cap, cap);
/*     */     }
/*     */     
/*     */     Buffer(long address, @Nullable ByteBuffer container, int mark, int pos, int lim, int cap) {
/* 147 */       super(address, container, mark, pos, lim, cap);
/*     */     }
/*     */ 
/*     */     
/*     */     protected Buffer self() {
/* 152 */       return this;
/*     */     }
/*     */ 
/*     */     
/*     */     protected XTimeCoord getElementFactory() {
/* 157 */       return ELEMENT_FACTORY;
/*     */     }
/*     */     
/*     */     @NativeType("Time")
/*     */     public long time() {
/* 162 */       return XTimeCoord.ntime(address());
/*     */     } public short x() {
/* 164 */       return XTimeCoord.nx(address());
/*     */     } public short y() {
/* 166 */       return XTimeCoord.ny(address());
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\system\linux\XTimeCoord.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */