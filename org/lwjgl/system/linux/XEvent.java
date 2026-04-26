/*     */ package org.lwjgl.system.linux;
/*     */ 
/*     */ import java.nio.ByteBuffer;
/*     */ import javax.annotation.Nullable;
/*     */ import org.lwjgl.BufferUtils;
/*     */ import org.lwjgl.CLongBuffer;
/*     */ import org.lwjgl.system.Checks;
/*     */ import org.lwjgl.system.CustomBuffer;
/*     */ import org.lwjgl.system.MemoryStack;
/*     */ import org.lwjgl.system.MemoryUtil;
/*     */ import org.lwjgl.system.NativeResource;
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
/*     */ public class XEvent
/*     */   extends Struct
/*     */   implements NativeResource
/*     */ {
/*     */   public static final int SIZEOF;
/*     */   public static final int ALIGNOF;
/*     */   public static final int TYPE;
/*     */   public static final int XANY;
/*     */   public static final int XKEY;
/*     */   public static final int XBUTTON;
/*     */   public static final int XMOTION;
/*     */   public static final int XCROSSING;
/*     */   public static final int XFOCUS;
/*     */   public static final int XEXPOSE;
/*     */   public static final int XGRAPHICSEXPOSE;
/*     */   public static final int XNOEXPOSE;
/*     */   public static final int XVISIBILITY;
/*     */   public static final int XCREATEWINDOW;
/*     */   public static final int XDESTROYWINDOW;
/*     */   public static final int XUNMAP;
/*     */   public static final int XMAP;
/*     */   public static final int XMAPREQUEST;
/*     */   public static final int XREPARENT;
/*     */   public static final int XCONFIGURE;
/*     */   public static final int XGRAVITY;
/*     */   public static final int XRESIZEREQUEST;
/*     */   public static final int XCONFIGUREREQUEST;
/*     */   public static final int XCIRCULATE;
/*     */   public static final int XCIRCULATEREQUEST;
/*     */   public static final int XPROPERTY;
/*     */   public static final int XSELECTIONCLEAR;
/*     */   public static final int XSELECTIONREQUEST;
/*     */   public static final int XSELECTION;
/*     */   public static final int XCOLORMAP;
/*     */   public static final int XCLIENT;
/*     */   public static final int XMAPPING;
/*     */   public static final int XERROR;
/*     */   public static final int XKEYMAP;
/*     */   public static final int XGENERIC;
/*     */   public static final int XCOOKIE;
/*     */   public static final int PAD;
/*     */   
/*     */   static {
/* 110 */     Struct.Layout layout = __union(new Struct.Member[] { 
/* 111 */           __member(4), 
/* 112 */           __member(XAnyEvent.SIZEOF, XAnyEvent.ALIGNOF), 
/* 113 */           __member(XKeyEvent.SIZEOF, XKeyEvent.ALIGNOF), 
/* 114 */           __member(XButtonEvent.SIZEOF, XButtonEvent.ALIGNOF), 
/* 115 */           __member(XMotionEvent.SIZEOF, XMotionEvent.ALIGNOF), 
/* 116 */           __member(XCrossingEvent.SIZEOF, XCrossingEvent.ALIGNOF), 
/* 117 */           __member(XFocusChangeEvent.SIZEOF, XFocusChangeEvent.ALIGNOF), 
/* 118 */           __member(XExposeEvent.SIZEOF, XExposeEvent.ALIGNOF), 
/* 119 */           __member(XGraphicsExposeEvent.SIZEOF, XGraphicsExposeEvent.ALIGNOF), 
/* 120 */           __member(XNoExposeEvent.SIZEOF, XNoExposeEvent.ALIGNOF), 
/* 121 */           __member(XVisibilityEvent.SIZEOF, XVisibilityEvent.ALIGNOF), 
/* 122 */           __member(XCreateWindowEvent.SIZEOF, XCreateWindowEvent.ALIGNOF), 
/* 123 */           __member(XDestroyWindowEvent.SIZEOF, XDestroyWindowEvent.ALIGNOF), 
/* 124 */           __member(XUnmapEvent.SIZEOF, XUnmapEvent.ALIGNOF), 
/* 125 */           __member(XMapEvent.SIZEOF, XMapEvent.ALIGNOF), 
/* 126 */           __member(XMapRequestEvent.SIZEOF, XMapRequestEvent.ALIGNOF), 
/* 127 */           __member(XReparentEvent.SIZEOF, XReparentEvent.ALIGNOF), 
/* 128 */           __member(XConfigureEvent.SIZEOF, XConfigureEvent.ALIGNOF), 
/* 129 */           __member(XGravityEvent.SIZEOF, XGravityEvent.ALIGNOF), 
/* 130 */           __member(XResizeRequestEvent.SIZEOF, XResizeRequestEvent.ALIGNOF), 
/* 131 */           __member(XConfigureRequestEvent.SIZEOF, XConfigureRequestEvent.ALIGNOF), 
/* 132 */           __member(XCirculateEvent.SIZEOF, XCirculateEvent.ALIGNOF), 
/* 133 */           __member(XCirculateRequestEvent.SIZEOF, XCirculateRequestEvent.ALIGNOF), 
/* 134 */           __member(XPropertyEvent.SIZEOF, XPropertyEvent.ALIGNOF), 
/* 135 */           __member(XSelectionClearEvent.SIZEOF, XSelectionClearEvent.ALIGNOF), 
/* 136 */           __member(XSelectionRequestEvent.SIZEOF, XSelectionRequestEvent.ALIGNOF), 
/* 137 */           __member(XSelectionEvent.SIZEOF, XSelectionEvent.ALIGNOF), 
/* 138 */           __member(XColormapEvent.SIZEOF, XColormapEvent.ALIGNOF), 
/* 139 */           __member(XClientMessageEvent.SIZEOF, XClientMessageEvent.ALIGNOF), 
/* 140 */           __member(XMappingEvent.SIZEOF, XMappingEvent.ALIGNOF), 
/* 141 */           __member(XErrorEvent.SIZEOF, XErrorEvent.ALIGNOF), 
/* 142 */           __member(XKeymapEvent.SIZEOF, XKeymapEvent.ALIGNOF), 
/* 143 */           __member(XGenericEvent.SIZEOF, XGenericEvent.ALIGNOF), 
/* 144 */           __member(XGenericEventCookie.SIZEOF, XGenericEventCookie.ALIGNOF), 
/* 145 */           __array(CLONG_SIZE, 24) });
/*     */ 
/*     */     
/* 148 */     SIZEOF = layout.getSize();
/* 149 */     ALIGNOF = layout.getAlignment();
/*     */     
/* 151 */     TYPE = layout.offsetof(0);
/* 152 */     XANY = layout.offsetof(1);
/* 153 */     XKEY = layout.offsetof(2);
/* 154 */     XBUTTON = layout.offsetof(3);
/* 155 */     XMOTION = layout.offsetof(4);
/* 156 */     XCROSSING = layout.offsetof(5);
/* 157 */     XFOCUS = layout.offsetof(6);
/* 158 */     XEXPOSE = layout.offsetof(7);
/* 159 */     XGRAPHICSEXPOSE = layout.offsetof(8);
/* 160 */     XNOEXPOSE = layout.offsetof(9);
/* 161 */     XVISIBILITY = layout.offsetof(10);
/* 162 */     XCREATEWINDOW = layout.offsetof(11);
/* 163 */     XDESTROYWINDOW = layout.offsetof(12);
/* 164 */     XUNMAP = layout.offsetof(13);
/* 165 */     XMAP = layout.offsetof(14);
/* 166 */     XMAPREQUEST = layout.offsetof(15);
/* 167 */     XREPARENT = layout.offsetof(16);
/* 168 */     XCONFIGURE = layout.offsetof(17);
/* 169 */     XGRAVITY = layout.offsetof(18);
/* 170 */     XRESIZEREQUEST = layout.offsetof(19);
/* 171 */     XCONFIGUREREQUEST = layout.offsetof(20);
/* 172 */     XCIRCULATE = layout.offsetof(21);
/* 173 */     XCIRCULATEREQUEST = layout.offsetof(22);
/* 174 */     XPROPERTY = layout.offsetof(23);
/* 175 */     XSELECTIONCLEAR = layout.offsetof(24);
/* 176 */     XSELECTIONREQUEST = layout.offsetof(25);
/* 177 */     XSELECTION = layout.offsetof(26);
/* 178 */     XCOLORMAP = layout.offsetof(27);
/* 179 */     XCLIENT = layout.offsetof(28);
/* 180 */     XMAPPING = layout.offsetof(29);
/* 181 */     XERROR = layout.offsetof(30);
/* 182 */     XKEYMAP = layout.offsetof(31);
/* 183 */     XGENERIC = layout.offsetof(32);
/* 184 */     XCOOKIE = layout.offsetof(33);
/* 185 */     PAD = layout.offsetof(34);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public XEvent(ByteBuffer container) {
/* 195 */     super(MemoryUtil.memAddress(container), __checkContainer(container, SIZEOF));
/*     */   }
/*     */   
/*     */   public int sizeof() {
/* 199 */     return SIZEOF;
/*     */   }
/*     */   public int type() {
/* 202 */     return ntype(address());
/*     */   } public XAnyEvent xany() {
/* 204 */     return nxany(address());
/*     */   } public XKeyEvent xkey() {
/* 206 */     return nxkey(address());
/*     */   } public XButtonEvent xbutton() {
/* 208 */     return nxbutton(address());
/*     */   } public XMotionEvent xmotion() {
/* 210 */     return nxmotion(address());
/*     */   } public XCrossingEvent xcrossing() {
/* 212 */     return nxcrossing(address());
/*     */   } public XFocusChangeEvent xfocus() {
/* 214 */     return nxfocus(address());
/*     */   } public XExposeEvent xexpose() {
/* 216 */     return nxexpose(address());
/*     */   } public XGraphicsExposeEvent xgraphicsexpose() {
/* 218 */     return nxgraphicsexpose(address());
/*     */   } public XNoExposeEvent xnoexpose() {
/* 220 */     return nxnoexpose(address());
/*     */   } public XVisibilityEvent xvisibility() {
/* 222 */     return nxvisibility(address());
/*     */   } public XCreateWindowEvent xcreatewindow() {
/* 224 */     return nxcreatewindow(address());
/*     */   } public XDestroyWindowEvent xdestroywindow() {
/* 226 */     return nxdestroywindow(address());
/*     */   } public XUnmapEvent xunmap() {
/* 228 */     return nxunmap(address());
/*     */   } public XMapEvent xmap() {
/* 230 */     return nxmap(address());
/*     */   } public XMapRequestEvent xmaprequest() {
/* 232 */     return nxmaprequest(address());
/*     */   } public XReparentEvent xreparent() {
/* 234 */     return nxreparent(address());
/*     */   } public XConfigureEvent xconfigure() {
/* 236 */     return nxconfigure(address());
/*     */   } public XGravityEvent xgravity() {
/* 238 */     return nxgravity(address());
/*     */   } public XResizeRequestEvent xresizerequest() {
/* 240 */     return nxresizerequest(address());
/*     */   } public XConfigureRequestEvent xconfigurerequest() {
/* 242 */     return nxconfigurerequest(address());
/*     */   } public XCirculateEvent xcirculate() {
/* 244 */     return nxcirculate(address());
/*     */   } public XCirculateRequestEvent xcirculaterequest() {
/* 246 */     return nxcirculaterequest(address());
/*     */   } public XPropertyEvent xproperty() {
/* 248 */     return nxproperty(address());
/*     */   } public XSelectionClearEvent xselectionclear() {
/* 250 */     return nxselectionclear(address());
/*     */   } public XSelectionRequestEvent xselectionrequest() {
/* 252 */     return nxselectionrequest(address());
/*     */   } public XSelectionEvent xselection() {
/* 254 */     return nxselection(address());
/*     */   } public XColormapEvent xcolormap() {
/* 256 */     return nxcolormap(address());
/*     */   } public XClientMessageEvent xclient() {
/* 258 */     return nxclient(address());
/*     */   } public XMappingEvent xmapping() {
/* 260 */     return nxmapping(address());
/*     */   } public XErrorEvent xerror() {
/* 262 */     return nxerror(address());
/*     */   } public XKeymapEvent xkeymap() {
/* 264 */     return nxkeymap(address());
/*     */   } public XGenericEvent xgeneric() {
/* 266 */     return nxgeneric(address());
/*     */   } public XGenericEventCookie xcookie() {
/* 268 */     return nxcookie(address());
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static XEvent malloc() {
/* 274 */     return (XEvent)wrap(XEvent.class, MemoryUtil.nmemAllocChecked(SIZEOF));
/*     */   }
/*     */ 
/*     */   
/*     */   public static XEvent calloc() {
/* 279 */     return (XEvent)wrap(XEvent.class, MemoryUtil.nmemCallocChecked(1L, SIZEOF));
/*     */   }
/*     */ 
/*     */   
/*     */   public static XEvent create() {
/* 284 */     ByteBuffer container = BufferUtils.createByteBuffer(SIZEOF);
/* 285 */     return (XEvent)wrap(XEvent.class, MemoryUtil.memAddress(container), container);
/*     */   }
/*     */ 
/*     */   
/*     */   public static XEvent create(long address) {
/* 290 */     return (XEvent)wrap(XEvent.class, address);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public static XEvent createSafe(long address) {
/* 296 */     return (address == 0L) ? null : (XEvent)wrap(XEvent.class, address);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer malloc(int capacity) {
/* 305 */     return (Buffer)wrap(Buffer.class, MemoryUtil.nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer calloc(int capacity) {
/* 314 */     return (Buffer)wrap(Buffer.class, MemoryUtil.nmemCallocChecked(capacity, SIZEOF), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer create(int capacity) {
/* 323 */     ByteBuffer container = __create(capacity, SIZEOF);
/* 324 */     return (Buffer)wrap(Buffer.class, MemoryUtil.memAddress(container), capacity, container);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer create(long address, int capacity) {
/* 334 */     return (Buffer)wrap(Buffer.class, address, capacity);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public static Buffer createSafe(long address, int capacity) {
/* 340 */     return (address == 0L) ? null : (Buffer)wrap(Buffer.class, address, capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static XEvent mallocStack() {
/* 347 */     return mallocStack(MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */   
/*     */   public static XEvent callocStack() {
/* 352 */     return callocStack(MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static XEvent mallocStack(MemoryStack stack) {
/* 361 */     return (XEvent)wrap(XEvent.class, stack.nmalloc(ALIGNOF, SIZEOF));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static XEvent callocStack(MemoryStack stack) {
/* 370 */     return (XEvent)wrap(XEvent.class, stack.ncalloc(ALIGNOF, 1, SIZEOF));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer mallocStack(int capacity) {
/* 379 */     return mallocStack(capacity, MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer callocStack(int capacity) {
/* 388 */     return callocStack(capacity, MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer mallocStack(int capacity, MemoryStack stack) {
/* 398 */     return (Buffer)wrap(Buffer.class, stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer callocStack(int capacity, MemoryStack stack) {
/* 408 */     return (Buffer)wrap(Buffer.class, stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static int ntype(long struct) {
/* 414 */     return UNSAFE.getInt(null, struct + TYPE);
/*     */   } public static XAnyEvent nxany(long struct) {
/* 416 */     return XAnyEvent.create(struct + XANY);
/*     */   } public static XKeyEvent nxkey(long struct) {
/* 418 */     return XKeyEvent.create(struct + XKEY);
/*     */   } public static XButtonEvent nxbutton(long struct) {
/* 420 */     return XButtonEvent.create(struct + XBUTTON);
/*     */   } public static XMotionEvent nxmotion(long struct) {
/* 422 */     return XMotionEvent.create(struct + XMOTION);
/*     */   } public static XCrossingEvent nxcrossing(long struct) {
/* 424 */     return XCrossingEvent.create(struct + XCROSSING);
/*     */   } public static XFocusChangeEvent nxfocus(long struct) {
/* 426 */     return XFocusChangeEvent.create(struct + XFOCUS);
/*     */   } public static XExposeEvent nxexpose(long struct) {
/* 428 */     return XExposeEvent.create(struct + XEXPOSE);
/*     */   } public static XGraphicsExposeEvent nxgraphicsexpose(long struct) {
/* 430 */     return XGraphicsExposeEvent.create(struct + XGRAPHICSEXPOSE);
/*     */   } public static XNoExposeEvent nxnoexpose(long struct) {
/* 432 */     return XNoExposeEvent.create(struct + XNOEXPOSE);
/*     */   } public static XVisibilityEvent nxvisibility(long struct) {
/* 434 */     return XVisibilityEvent.create(struct + XVISIBILITY);
/*     */   } public static XCreateWindowEvent nxcreatewindow(long struct) {
/* 436 */     return XCreateWindowEvent.create(struct + XCREATEWINDOW);
/*     */   } public static XDestroyWindowEvent nxdestroywindow(long struct) {
/* 438 */     return XDestroyWindowEvent.create(struct + XDESTROYWINDOW);
/*     */   } public static XUnmapEvent nxunmap(long struct) {
/* 440 */     return XUnmapEvent.create(struct + XUNMAP);
/*     */   } public static XMapEvent nxmap(long struct) {
/* 442 */     return XMapEvent.create(struct + XMAP);
/*     */   } public static XMapRequestEvent nxmaprequest(long struct) {
/* 444 */     return XMapRequestEvent.create(struct + XMAPREQUEST);
/*     */   } public static XReparentEvent nxreparent(long struct) {
/* 446 */     return XReparentEvent.create(struct + XREPARENT);
/*     */   } public static XConfigureEvent nxconfigure(long struct) {
/* 448 */     return XConfigureEvent.create(struct + XCONFIGURE);
/*     */   } public static XGravityEvent nxgravity(long struct) {
/* 450 */     return XGravityEvent.create(struct + XGRAVITY);
/*     */   } public static XResizeRequestEvent nxresizerequest(long struct) {
/* 452 */     return XResizeRequestEvent.create(struct + XRESIZEREQUEST);
/*     */   } public static XConfigureRequestEvent nxconfigurerequest(long struct) {
/* 454 */     return XConfigureRequestEvent.create(struct + XCONFIGUREREQUEST);
/*     */   } public static XCirculateEvent nxcirculate(long struct) {
/* 456 */     return XCirculateEvent.create(struct + XCIRCULATE);
/*     */   } public static XCirculateRequestEvent nxcirculaterequest(long struct) {
/* 458 */     return XCirculateRequestEvent.create(struct + XCIRCULATEREQUEST);
/*     */   } public static XPropertyEvent nxproperty(long struct) {
/* 460 */     return XPropertyEvent.create(struct + XPROPERTY);
/*     */   } public static XSelectionClearEvent nxselectionclear(long struct) {
/* 462 */     return XSelectionClearEvent.create(struct + XSELECTIONCLEAR);
/*     */   } public static XSelectionRequestEvent nxselectionrequest(long struct) {
/* 464 */     return XSelectionRequestEvent.create(struct + XSELECTIONREQUEST);
/*     */   } public static XSelectionEvent nxselection(long struct) {
/* 466 */     return XSelectionEvent.create(struct + XSELECTION);
/*     */   } public static XColormapEvent nxcolormap(long struct) {
/* 468 */     return XColormapEvent.create(struct + XCOLORMAP);
/*     */   } public static XClientMessageEvent nxclient(long struct) {
/* 470 */     return XClientMessageEvent.create(struct + XCLIENT);
/*     */   } public static XMappingEvent nxmapping(long struct) {
/* 472 */     return XMappingEvent.create(struct + XMAPPING);
/*     */   } public static XErrorEvent nxerror(long struct) {
/* 474 */     return XErrorEvent.create(struct + XERROR);
/*     */   } public static XKeymapEvent nxkeymap(long struct) {
/* 476 */     return XKeymapEvent.create(struct + XKEYMAP);
/*     */   } public static XGenericEvent nxgeneric(long struct) {
/* 478 */     return XGenericEvent.create(struct + XGENERIC);
/*     */   }
/* 480 */   public static XGenericEventCookie nxcookie(long struct) { return XGenericEventCookie.create(struct + XCOOKIE); } public static CLongBuffer npad(long struct) {
/* 481 */     return MemoryUtil.memCLongBuffer(struct + PAD, 24);
/*     */   } public static long npad(long struct, int index) {
/* 483 */     return MemoryUtil.memGetCLong(struct + PAD + Checks.check(index, 24) * CLONG_SIZE);
/*     */   }
/*     */ 
/*     */   
/*     */   public static class Buffer
/*     */     extends StructBuffer<XEvent, Buffer>
/*     */     implements NativeResource
/*     */   {
/* 491 */     private static final XEvent ELEMENT_FACTORY = XEvent.create(-1L);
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
/* 503 */       super(container, container.remaining() / XEvent.SIZEOF);
/*     */     }
/*     */     
/*     */     public Buffer(long address, int cap) {
/* 507 */       super(address, null, -1, 0, cap, cap);
/*     */     }
/*     */     
/*     */     Buffer(long address, @Nullable ByteBuffer container, int mark, int pos, int lim, int cap) {
/* 511 */       super(address, container, mark, pos, lim, cap);
/*     */     }
/*     */ 
/*     */     
/*     */     protected Buffer self() {
/* 516 */       return this;
/*     */     }
/*     */ 
/*     */     
/*     */     protected XEvent getElementFactory() {
/* 521 */       return ELEMENT_FACTORY;
/*     */     }
/*     */     
/*     */     public int type() {
/* 525 */       return XEvent.ntype(address());
/*     */     } public XAnyEvent xany() {
/* 527 */       return XEvent.nxany(address());
/*     */     } public XKeyEvent xkey() {
/* 529 */       return XEvent.nxkey(address());
/*     */     } public XButtonEvent xbutton() {
/* 531 */       return XEvent.nxbutton(address());
/*     */     } public XMotionEvent xmotion() {
/* 533 */       return XEvent.nxmotion(address());
/*     */     } public XCrossingEvent xcrossing() {
/* 535 */       return XEvent.nxcrossing(address());
/*     */     } public XFocusChangeEvent xfocus() {
/* 537 */       return XEvent.nxfocus(address());
/*     */     } public XExposeEvent xexpose() {
/* 539 */       return XEvent.nxexpose(address());
/*     */     } public XGraphicsExposeEvent xgraphicsexpose() {
/* 541 */       return XEvent.nxgraphicsexpose(address());
/*     */     } public XNoExposeEvent xnoexpose() {
/* 543 */       return XEvent.nxnoexpose(address());
/*     */     } public XVisibilityEvent xvisibility() {
/* 545 */       return XEvent.nxvisibility(address());
/*     */     } public XCreateWindowEvent xcreatewindow() {
/* 547 */       return XEvent.nxcreatewindow(address());
/*     */     } public XDestroyWindowEvent xdestroywindow() {
/* 549 */       return XEvent.nxdestroywindow(address());
/*     */     } public XUnmapEvent xunmap() {
/* 551 */       return XEvent.nxunmap(address());
/*     */     } public XMapEvent xmap() {
/* 553 */       return XEvent.nxmap(address());
/*     */     } public XMapRequestEvent xmaprequest() {
/* 555 */       return XEvent.nxmaprequest(address());
/*     */     } public XReparentEvent xreparent() {
/* 557 */       return XEvent.nxreparent(address());
/*     */     } public XConfigureEvent xconfigure() {
/* 559 */       return XEvent.nxconfigure(address());
/*     */     } public XGravityEvent xgravity() {
/* 561 */       return XEvent.nxgravity(address());
/*     */     } public XResizeRequestEvent xresizerequest() {
/* 563 */       return XEvent.nxresizerequest(address());
/*     */     } public XConfigureRequestEvent xconfigurerequest() {
/* 565 */       return XEvent.nxconfigurerequest(address());
/*     */     } public XCirculateEvent xcirculate() {
/* 567 */       return XEvent.nxcirculate(address());
/*     */     } public XCirculateRequestEvent xcirculaterequest() {
/* 569 */       return XEvent.nxcirculaterequest(address());
/*     */     } public XPropertyEvent xproperty() {
/* 571 */       return XEvent.nxproperty(address());
/*     */     } public XSelectionClearEvent xselectionclear() {
/* 573 */       return XEvent.nxselectionclear(address());
/*     */     } public XSelectionRequestEvent xselectionrequest() {
/* 575 */       return XEvent.nxselectionrequest(address());
/*     */     } public XSelectionEvent xselection() {
/* 577 */       return XEvent.nxselection(address());
/*     */     } public XColormapEvent xcolormap() {
/* 579 */       return XEvent.nxcolormap(address());
/*     */     } public XClientMessageEvent xclient() {
/* 581 */       return XEvent.nxclient(address());
/*     */     } public XMappingEvent xmapping() {
/* 583 */       return XEvent.nxmapping(address());
/*     */     } public XErrorEvent xerror() {
/* 585 */       return XEvent.nxerror(address());
/*     */     } public XKeymapEvent xkeymap() {
/* 587 */       return XEvent.nxkeymap(address());
/*     */     } public XGenericEvent xgeneric() {
/* 589 */       return XEvent.nxgeneric(address());
/*     */     } public XGenericEventCookie xcookie() {
/* 591 */       return XEvent.nxcookie(address());
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\system\linux\XEvent.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */