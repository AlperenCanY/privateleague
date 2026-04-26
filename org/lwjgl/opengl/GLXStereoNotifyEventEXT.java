/*     */ package org.lwjgl.opengl;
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
/*     */ 
/*     */ 
/*     */ public class GLXStereoNotifyEventEXT
/*     */   extends Struct
/*     */ {
/*     */   public static final int SIZEOF;
/*     */   public static final int ALIGNOF;
/*     */   public static final int TYPE;
/*     */   public static final int SERIAL;
/*     */   public static final int SEND_EVENT;
/*     */   public static final int DISPLAY;
/*     */   public static final int EXTENSION;
/*     */   public static final int EVTYPE;
/*     */   public static final int WINDOW;
/*     */   public static final int STEREO_TREE;
/*     */   
/*     */   static {
/*  64 */     Struct.Layout layout = __struct(new Struct.Member[] {
/*  65 */           __member(4), 
/*  66 */           __member(CLONG_SIZE), 
/*  67 */           __member(4), 
/*  68 */           __member(POINTER_SIZE), 
/*  69 */           __member(4), 
/*  70 */           __member(4), 
/*  71 */           __member(POINTER_SIZE), 
/*  72 */           __member(4)
/*     */         });
/*     */     
/*  75 */     SIZEOF = layout.getSize();
/*  76 */     ALIGNOF = layout.getAlignment();
/*     */     
/*  78 */     TYPE = layout.offsetof(0);
/*  79 */     SERIAL = layout.offsetof(1);
/*  80 */     SEND_EVENT = layout.offsetof(2);
/*  81 */     DISPLAY = layout.offsetof(3);
/*  82 */     EXTENSION = layout.offsetof(4);
/*  83 */     EVTYPE = layout.offsetof(5);
/*  84 */     WINDOW = layout.offsetof(6);
/*  85 */     STEREO_TREE = layout.offsetof(7);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public GLXStereoNotifyEventEXT(ByteBuffer container) {
/*  95 */     super(MemoryUtil.memAddress(container), __checkContainer(container, SIZEOF));
/*     */   }
/*     */   
/*     */   public int sizeof() {
/*  99 */     return SIZEOF;
/*     */   }
/*     */   public int type() {
/* 102 */     return ntype(address());
/*     */   } @NativeType("unsigned long")
/*     */   public long serial() {
/* 105 */     return nserial(address());
/*     */   } @NativeType("Bool")
/*     */   public boolean send_event() {
/* 108 */     return (nsend_event(address()) != 0);
/*     */   } @NativeType("Display *")
/*     */   public long display() {
/* 111 */     return ndisplay(address());
/*     */   } public int extension() {
/* 113 */     return nextension(address());
/*     */   } public int evtype() {
/* 115 */     return nevtype(address());
/*     */   } @NativeType("GLXDrawable")
/*     */   public long window() {
/* 118 */     return nwindow(address());
/*     */   } @NativeType("Bool")
/*     */   public boolean stereo_tree() {
/* 121 */     return (nstereo_tree(address()) != 0);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static GLXStereoNotifyEventEXT create(long address) {
/* 127 */     return (GLXStereoNotifyEventEXT)wrap(GLXStereoNotifyEventEXT.class, address);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public static GLXStereoNotifyEventEXT createSafe(long address) {
/* 133 */     return (address == 0L) ? null : (GLXStereoNotifyEventEXT)wrap(GLXStereoNotifyEventEXT.class, address);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer create(long address, int capacity) {
/* 143 */     return (Buffer)wrap(Buffer.class, address, capacity);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public static Buffer createSafe(long address, int capacity) {
/* 149 */     return (address == 0L) ? null : (Buffer)wrap(Buffer.class, address, capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static int ntype(long struct) {
/* 155 */     return UNSAFE.getInt(null, struct + TYPE);
/*     */   } public static long nserial(long struct) {
/* 157 */     return MemoryUtil.memGetCLong(struct + SERIAL);
/*     */   } public static int nsend_event(long struct) {
/* 159 */     return UNSAFE.getInt(null, struct + SEND_EVENT);
/*     */   } public static long ndisplay(long struct) {
/* 161 */     return MemoryUtil.memGetAddress(struct + DISPLAY);
/*     */   } public static int nextension(long struct) {
/* 163 */     return UNSAFE.getInt(null, struct + EXTENSION);
/*     */   } public static int nevtype(long struct) {
/* 165 */     return UNSAFE.getInt(null, struct + EVTYPE);
/*     */   } public static long nwindow(long struct) {
/* 167 */     return MemoryUtil.memGetAddress(struct + WINDOW);
/*     */   } public static int nstereo_tree(long struct) {
/* 169 */     return UNSAFE.getInt(null, struct + STEREO_TREE);
/*     */   }
/*     */ 
/*     */   
/*     */   public static class Buffer
/*     */     extends StructBuffer<GLXStereoNotifyEventEXT, Buffer>
/*     */   {
/* 176 */     private static final GLXStereoNotifyEventEXT ELEMENT_FACTORY = GLXStereoNotifyEventEXT.create(-1L);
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
/* 188 */       super(container, container.remaining() / GLXStereoNotifyEventEXT.SIZEOF);
/*     */     }
/*     */     
/*     */     public Buffer(long address, int cap) {
/* 192 */       super(address, null, -1, 0, cap, cap);
/*     */     }
/*     */     
/*     */     Buffer(long address, @Nullable ByteBuffer container, int mark, int pos, int lim, int cap) {
/* 196 */       super(address, container, mark, pos, lim, cap);
/*     */     }
/*     */ 
/*     */     
/*     */     protected Buffer self() {
/* 201 */       return this;
/*     */     }
/*     */ 
/*     */     
/*     */     protected GLXStereoNotifyEventEXT getElementFactory() {
/* 206 */       return ELEMENT_FACTORY;
/*     */     }
/*     */     
/*     */     public int type() {
/* 210 */       return GLXStereoNotifyEventEXT.ntype(address());
/*     */     } @NativeType("unsigned long")
/*     */     public long serial() {
/* 213 */       return GLXStereoNotifyEventEXT.nserial(address());
/*     */     } @NativeType("Bool")
/*     */     public boolean send_event() {
/* 216 */       return (GLXStereoNotifyEventEXT.nsend_event(address()) != 0);
/*     */     } @NativeType("Display *")
/*     */     public long display() {
/* 219 */       return GLXStereoNotifyEventEXT.ndisplay(address());
/*     */     } public int extension() {
/* 221 */       return GLXStereoNotifyEventEXT.nextension(address());
/*     */     } public int evtype() {
/* 223 */       return GLXStereoNotifyEventEXT.nevtype(address());
/*     */     } @NativeType("GLXDrawable")
/*     */     public long window() {
/* 226 */       return GLXStereoNotifyEventEXT.nwindow(address());
/*     */     } @NativeType("Bool")
/*     */     public boolean stereo_tree() {
/* 229 */       return (GLXStereoNotifyEventEXT.nstereo_tree(address()) != 0);
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\opengl\GLXStereoNotifyEventEXT.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */