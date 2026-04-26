/*     */ package org.lwjgl.glfw;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ @NativeType("struct GLFWvidmode")
/*     */ public class GLFWVidMode
/*     */   extends Struct
/*     */ {
/*     */   public static final int SIZEOF;
/*     */   public static final int ALIGNOF;
/*     */   public static final int WIDTH;
/*     */   public static final int HEIGHT;
/*     */   public static final int REDBITS;
/*     */   public static final int GREENBITS;
/*     */   public static final int BLUEBITS;
/*     */   public static final int REFRESHRATE;
/*     */   
/*     */   static {
/*  61 */     Struct.Layout layout = __struct(new Struct.Member[] {
/*  62 */           __member(4), 
/*  63 */           __member(4), 
/*  64 */           __member(4), 
/*  65 */           __member(4), 
/*  66 */           __member(4), 
/*  67 */           __member(4)
/*     */         });
/*     */     
/*  70 */     SIZEOF = layout.getSize();
/*  71 */     ALIGNOF = layout.getAlignment();
/*     */     
/*  73 */     WIDTH = layout.offsetof(0);
/*  74 */     HEIGHT = layout.offsetof(1);
/*  75 */     REDBITS = layout.offsetof(2);
/*  76 */     GREENBITS = layout.offsetof(3);
/*  77 */     BLUEBITS = layout.offsetof(4);
/*  78 */     REFRESHRATE = layout.offsetof(5);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public GLFWVidMode(ByteBuffer container) {
/*  88 */     super(MemoryUtil.memAddress(container), __checkContainer(container, SIZEOF));
/*     */   }
/*     */   
/*     */   public int sizeof() {
/*  92 */     return SIZEOF;
/*     */   }
/*     */   public int width() {
/*  95 */     return nwidth(address());
/*     */   } public int height() {
/*  97 */     return nheight(address());
/*     */   } public int redBits() {
/*  99 */     return nredBits(address());
/*     */   } public int greenBits() {
/* 101 */     return ngreenBits(address());
/*     */   } public int blueBits() {
/* 103 */     return nblueBits(address());
/*     */   } public int refreshRate() {
/* 105 */     return nrefreshRate(address());
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static GLFWVidMode create(long address) {
/* 111 */     return (GLFWVidMode)wrap(GLFWVidMode.class, address);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public static GLFWVidMode createSafe(long address) {
/* 117 */     return (address == 0L) ? null : (GLFWVidMode)wrap(GLFWVidMode.class, address);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer create(long address, int capacity) {
/* 127 */     return (Buffer)wrap(Buffer.class, address, capacity);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public static Buffer createSafe(long address, int capacity) {
/* 133 */     return (address == 0L) ? null : (Buffer)wrap(Buffer.class, address, capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static int nwidth(long struct) {
/* 139 */     return UNSAFE.getInt(null, struct + WIDTH);
/*     */   } public static int nheight(long struct) {
/* 141 */     return UNSAFE.getInt(null, struct + HEIGHT);
/*     */   } public static int nredBits(long struct) {
/* 143 */     return UNSAFE.getInt(null, struct + REDBITS);
/*     */   } public static int ngreenBits(long struct) {
/* 145 */     return UNSAFE.getInt(null, struct + GREENBITS);
/*     */   } public static int nblueBits(long struct) {
/* 147 */     return UNSAFE.getInt(null, struct + BLUEBITS);
/*     */   } public static int nrefreshRate(long struct) {
/* 149 */     return UNSAFE.getInt(null, struct + REFRESHRATE);
/*     */   }
/*     */ 
/*     */   
/*     */   public static class Buffer
/*     */     extends StructBuffer<GLFWVidMode, Buffer>
/*     */   {
/* 156 */     private static final GLFWVidMode ELEMENT_FACTORY = GLFWVidMode.create(-1L);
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
/* 168 */       super(container, container.remaining() / GLFWVidMode.SIZEOF);
/*     */     }
/*     */     
/*     */     public Buffer(long address, int cap) {
/* 172 */       super(address, null, -1, 0, cap, cap);
/*     */     }
/*     */     
/*     */     Buffer(long address, @Nullable ByteBuffer container, int mark, int pos, int lim, int cap) {
/* 176 */       super(address, container, mark, pos, lim, cap);
/*     */     }
/*     */ 
/*     */     
/*     */     protected Buffer self() {
/* 181 */       return this;
/*     */     }
/*     */ 
/*     */     
/*     */     protected GLFWVidMode getElementFactory() {
/* 186 */       return ELEMENT_FACTORY;
/*     */     }
/*     */     
/*     */     public int width() {
/* 190 */       return GLFWVidMode.nwidth(address());
/*     */     } public int height() {
/* 192 */       return GLFWVidMode.nheight(address());
/*     */     } public int redBits() {
/* 194 */       return GLFWVidMode.nredBits(address());
/*     */     } public int greenBits() {
/* 196 */       return GLFWVidMode.ngreenBits(address());
/*     */     } public int blueBits() {
/* 198 */       return GLFWVidMode.nblueBits(address());
/*     */     } public int refreshRate() {
/* 200 */       return GLFWVidMode.nrefreshRate(address());
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\glfw\GLFWVidMode.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */