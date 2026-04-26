/*     */ package org.lwjgl.system.windows;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class DEVMODE
/*     */   extends Struct
/*     */   implements NativeResource
/*     */ {
/*     */   public static final int SIZEOF;
/*     */   public static final int ALIGNOF;
/*     */   public static final int DMDEVICENAME;
/*     */   public static final int DMSPECVERSION;
/*     */   public static final int DMDRIVERVERSION;
/*     */   public static final int DMSIZE;
/*     */   public static final int DMDRIVEREXTRA;
/*     */   public static final int DMFIELDS;
/*     */   public static final int DMORIENTATION;
/*     */   public static final int DMPAPERSIZE;
/*     */   public static final int DMPAPERLENGTH;
/*     */   public static final int DMPAPERWIDTH;
/*     */   public static final int DMSCALE;
/*     */   public static final int DMCOPIES;
/*     */   public static final int DMDEFAULTSOURCE;
/*     */   public static final int DMPRINTQUALITY;
/*     */   public static final int DMPOSITION;
/*     */   public static final int DMDISPLAYORIENTATION;
/*     */   public static final int DMDISPLAYFIXEDOUTPUT;
/*     */   public static final int DMCOLOR;
/*     */   public static final int DMDUPLEX;
/*     */   public static final int DMYRESOLUTION;
/*     */   public static final int DMTTOPTION;
/*     */   public static final int DMCOLLATE;
/*     */   public static final int DMFORMNAME;
/*     */   public static final int DMLOGPIXELS;
/*     */   public static final int DMBITSPERPEL;
/*     */   public static final int DMPELSWIDTH;
/*     */   public static final int DMPELSHEIGHT;
/*     */   public static final int DMDISPLAYFLAGS;
/*     */   public static final int DMNUP;
/*     */   public static final int DMDISPLAYFREQUENCY;
/*     */   public static final int DMICMMETHOD;
/*     */   public static final int DMICMINTENT;
/*     */   public static final int DMMEDIATYPE;
/*     */   public static final int DMDITHERTYPE;
/*     */   public static final int DMRESERVED1;
/*     */   public static final int DMRESERVED2;
/*     */   public static final int DMPANNINGWIDTH;
/*     */   public static final int DMPANNINGHEIGHT;
/*     */   
/*     */   static {
/* 212 */     Struct.Layout layout = __struct(new Struct.Member[] { 
/* 213 */           __array(2, 32), 
/* 214 */           __member(2), 
/* 215 */           __member(2), 
/* 216 */           __member(2), 
/* 217 */           __member(2), 
/* 218 */           __member(4), 
/* 219 */           (Struct.Member)__union(new Struct.Member[] {
/* 220 */               (Struct.Member)__struct(new Struct.Member[] {
/* 221 */                   __member(2), 
/* 222 */                   __member(2), 
/* 223 */                   __member(2), 
/* 224 */                   __member(2), 
/* 225 */                   __member(2), 
/* 226 */                   __member(2), 
/* 227 */                   __member(2), 
/* 228 */                   __member(2)
/*     */                 
/* 230 */                 }), (Struct.Member)__struct(new Struct.Member[] {
/* 231 */                   __member(POINTL.SIZEOF, POINTL.ALIGNOF), 
/* 232 */                   __member(4), 
/* 233 */                   __member(4)
/*     */                 
/*     */                 })
/* 236 */             }), __member(2), 
/* 237 */           __member(2), 
/* 238 */           __member(2), 
/* 239 */           __member(2), 
/* 240 */           __member(2), 
/* 241 */           __array(2, 32), 
/* 242 */           __member(2), 
/* 243 */           __member(4), 
/* 244 */           __member(4), 
/* 245 */           __member(4), 
/* 246 */           (Struct.Member)__union(new Struct.Member[] {
/* 247 */               __member(4), 
/* 248 */               __member(4)
/*     */             
/* 250 */             }), __member(4), 
/* 251 */           __member(4), 
/* 252 */           __member(4), 
/* 253 */           __member(4), 
/* 254 */           __member(4), 
/* 255 */           __member(4), 
/* 256 */           __member(4), 
/* 257 */           __member(4), 
/* 258 */           __member(4) });
/*     */ 
/*     */     
/* 261 */     SIZEOF = layout.getSize();
/* 262 */     ALIGNOF = layout.getAlignment();
/*     */     
/* 264 */     DMDEVICENAME = layout.offsetof(0);
/* 265 */     DMSPECVERSION = layout.offsetof(1);
/* 266 */     DMDRIVERVERSION = layout.offsetof(2);
/* 267 */     DMSIZE = layout.offsetof(3);
/* 268 */     DMDRIVEREXTRA = layout.offsetof(4);
/* 269 */     DMFIELDS = layout.offsetof(5);
/* 270 */     DMORIENTATION = layout.offsetof(8);
/* 271 */     DMPAPERSIZE = layout.offsetof(9);
/* 272 */     DMPAPERLENGTH = layout.offsetof(10);
/* 273 */     DMPAPERWIDTH = layout.offsetof(11);
/* 274 */     DMSCALE = layout.offsetof(12);
/* 275 */     DMCOPIES = layout.offsetof(13);
/* 276 */     DMDEFAULTSOURCE = layout.offsetof(14);
/* 277 */     DMPRINTQUALITY = layout.offsetof(15);
/* 278 */     DMPOSITION = layout.offsetof(17);
/* 279 */     DMDISPLAYORIENTATION = layout.offsetof(18);
/* 280 */     DMDISPLAYFIXEDOUTPUT = layout.offsetof(19);
/* 281 */     DMCOLOR = layout.offsetof(20);
/* 282 */     DMDUPLEX = layout.offsetof(21);
/* 283 */     DMYRESOLUTION = layout.offsetof(22);
/* 284 */     DMTTOPTION = layout.offsetof(23);
/* 285 */     DMCOLLATE = layout.offsetof(24);
/* 286 */     DMFORMNAME = layout.offsetof(25);
/* 287 */     DMLOGPIXELS = layout.offsetof(26);
/* 288 */     DMBITSPERPEL = layout.offsetof(27);
/* 289 */     DMPELSWIDTH = layout.offsetof(28);
/* 290 */     DMPELSHEIGHT = layout.offsetof(29);
/* 291 */     DMDISPLAYFLAGS = layout.offsetof(31);
/* 292 */     DMNUP = layout.offsetof(32);
/* 293 */     DMDISPLAYFREQUENCY = layout.offsetof(33);
/* 294 */     DMICMMETHOD = layout.offsetof(34);
/* 295 */     DMICMINTENT = layout.offsetof(35);
/* 296 */     DMMEDIATYPE = layout.offsetof(36);
/* 297 */     DMDITHERTYPE = layout.offsetof(37);
/* 298 */     DMRESERVED1 = layout.offsetof(38);
/* 299 */     DMRESERVED2 = layout.offsetof(39);
/* 300 */     DMPANNINGWIDTH = layout.offsetof(40);
/* 301 */     DMPANNINGHEIGHT = layout.offsetof(41);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public DEVMODE(ByteBuffer container) {
/* 311 */     super(MemoryUtil.memAddress(container), __checkContainer(container, SIZEOF));
/*     */   }
/*     */   
/*     */   public int sizeof() {
/* 315 */     return SIZEOF;
/*     */   }
/*     */   @NativeType("TCHAR[32]")
/*     */   public ByteBuffer dmDeviceName() {
/* 319 */     return ndmDeviceName(address());
/*     */   } @NativeType("TCHAR[32]")
/*     */   public String dmDeviceNameString() {
/* 322 */     return ndmDeviceNameString(address());
/*     */   } @NativeType("WORD")
/*     */   public short dmSpecVersion() {
/* 325 */     return ndmSpecVersion(address());
/*     */   } @NativeType("WORD")
/*     */   public short dmDriverVersion() {
/* 328 */     return ndmDriverVersion(address());
/*     */   } @NativeType("WORD")
/*     */   public short dmSize() {
/* 331 */     return ndmSize(address());
/*     */   } @NativeType("WORD")
/*     */   public short dmDriverExtra() {
/* 334 */     return ndmDriverExtra(address());
/*     */   } @NativeType("DWORD")
/*     */   public int dmFields() {
/* 337 */     return ndmFields(address());
/*     */   } public short dmOrientation() {
/* 339 */     return ndmOrientation(address());
/*     */   } public short dmPaperSize() {
/* 341 */     return ndmPaperSize(address());
/*     */   } public short dmPaperLength() {
/* 343 */     return ndmPaperLength(address());
/*     */   } public short dmPaperWidth() {
/* 345 */     return ndmPaperWidth(address());
/*     */   } public short dmScale() {
/* 347 */     return ndmScale(address());
/*     */   } public short dmCopies() {
/* 349 */     return ndmCopies(address());
/*     */   } public short dmDefaultSource() {
/* 351 */     return ndmDefaultSource(address());
/*     */   } public short dmPrintQuality() {
/* 353 */     return ndmPrintQuality(address());
/*     */   } public POINTL dmPosition() {
/* 355 */     return ndmPosition(address());
/*     */   } @NativeType("DWORD")
/*     */   public int dmDisplayOrientation() {
/* 358 */     return ndmDisplayOrientation(address());
/*     */   } @NativeType("DWORD")
/*     */   public int dmDisplayFixedOutput() {
/* 361 */     return ndmDisplayFixedOutput(address());
/*     */   } public short dmColor() {
/* 363 */     return ndmColor(address());
/*     */   } public short dmDuplex() {
/* 365 */     return ndmDuplex(address());
/*     */   } public short dmYResolution() {
/* 367 */     return ndmYResolution(address());
/*     */   } public short dmTTOption() {
/* 369 */     return ndmTTOption(address());
/*     */   } public short dmCollate() {
/* 371 */     return ndmCollate(address());
/*     */   } @NativeType("TCHAR[32]")
/*     */   public ByteBuffer dmFormName() {
/* 374 */     return ndmFormName(address());
/*     */   } @NativeType("TCHAR[32]")
/*     */   public String dmFormNameString() {
/* 377 */     return ndmFormNameString(address());
/*     */   } @NativeType("WORD")
/*     */   public short dmLogPixels() {
/* 380 */     return ndmLogPixels(address());
/*     */   } @NativeType("DWORD")
/*     */   public int dmBitsPerPel() {
/* 383 */     return ndmBitsPerPel(address());
/*     */   } @NativeType("DWORD")
/*     */   public int dmPelsWidth() {
/* 386 */     return ndmPelsWidth(address());
/*     */   } @NativeType("DWORD")
/*     */   public int dmPelsHeight() {
/* 389 */     return ndmPelsHeight(address());
/*     */   } @NativeType("DWORD")
/*     */   public int dmDisplayFlags() {
/* 392 */     return ndmDisplayFlags(address());
/*     */   } @NativeType("DWORD")
/*     */   public int dmNup() {
/* 395 */     return ndmNup(address());
/*     */   } @NativeType("DWORD")
/*     */   public int dmDisplayFrequency() {
/* 398 */     return ndmDisplayFrequency(address());
/*     */   } @NativeType("DWORD")
/*     */   public int dmICMMethod() {
/* 401 */     return ndmICMMethod(address());
/*     */   } @NativeType("DWORD")
/*     */   public int dmICMIntent() {
/* 404 */     return ndmICMIntent(address());
/*     */   } @NativeType("DWORD")
/*     */   public int dmMediaType() {
/* 407 */     return ndmMediaType(address());
/*     */   } @NativeType("DWORD")
/*     */   public int dmDitherType() {
/* 410 */     return ndmDitherType(address());
/*     */   } @NativeType("DWORD")
/*     */   public int dmReserved1() {
/* 413 */     return ndmReserved1(address());
/*     */   } @NativeType("DWORD")
/*     */   public int dmReserved2() {
/* 416 */     return ndmReserved2(address());
/*     */   } @NativeType("DWORD")
/*     */   public int dmPanningWidth() {
/* 419 */     return ndmPanningWidth(address());
/*     */   } @NativeType("DWORD")
/*     */   public int dmPanningHeight() {
/* 422 */     return ndmPanningHeight(address());
/*     */   }
/*     */   public DEVMODE dmSpecVersion(@NativeType("WORD") short value) {
/* 425 */     ndmSpecVersion(address(), value); return this;
/*     */   } public DEVMODE dmSize(@NativeType("WORD") short value) {
/* 427 */     ndmSize(address(), value); return this;
/*     */   } public DEVMODE dmDriverExtra(@NativeType("WORD") short value) {
/* 429 */     ndmDriverExtra(address(), value); return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public DEVMODE set(DEVMODE src) {
/* 439 */     MemoryUtil.memCopy(src.address(), address(), SIZEOF);
/* 440 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static DEVMODE malloc() {
/* 447 */     return (DEVMODE)wrap(DEVMODE.class, MemoryUtil.nmemAllocChecked(SIZEOF));
/*     */   }
/*     */ 
/*     */   
/*     */   public static DEVMODE calloc() {
/* 452 */     return (DEVMODE)wrap(DEVMODE.class, MemoryUtil.nmemCallocChecked(1L, SIZEOF));
/*     */   }
/*     */ 
/*     */   
/*     */   public static DEVMODE create() {
/* 457 */     ByteBuffer container = BufferUtils.createByteBuffer(SIZEOF);
/* 458 */     return (DEVMODE)wrap(DEVMODE.class, MemoryUtil.memAddress(container), container);
/*     */   }
/*     */ 
/*     */   
/*     */   public static DEVMODE create(long address) {
/* 463 */     return (DEVMODE)wrap(DEVMODE.class, address);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public static DEVMODE createSafe(long address) {
/* 469 */     return (address == 0L) ? null : (DEVMODE)wrap(DEVMODE.class, address);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer malloc(int capacity) {
/* 478 */     return (Buffer)wrap(Buffer.class, MemoryUtil.nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer calloc(int capacity) {
/* 487 */     return (Buffer)wrap(Buffer.class, MemoryUtil.nmemCallocChecked(capacity, SIZEOF), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer create(int capacity) {
/* 496 */     ByteBuffer container = __create(capacity, SIZEOF);
/* 497 */     return (Buffer)wrap(Buffer.class, MemoryUtil.memAddress(container), capacity, container);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer create(long address, int capacity) {
/* 507 */     return (Buffer)wrap(Buffer.class, address, capacity);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public static Buffer createSafe(long address, int capacity) {
/* 513 */     return (address == 0L) ? null : (Buffer)wrap(Buffer.class, address, capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static DEVMODE mallocStack() {
/* 520 */     return mallocStack(MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */   
/*     */   public static DEVMODE callocStack() {
/* 525 */     return callocStack(MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static DEVMODE mallocStack(MemoryStack stack) {
/* 534 */     return (DEVMODE)wrap(DEVMODE.class, stack.nmalloc(ALIGNOF, SIZEOF));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static DEVMODE callocStack(MemoryStack stack) {
/* 543 */     return (DEVMODE)wrap(DEVMODE.class, stack.ncalloc(ALIGNOF, 1, SIZEOF));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer mallocStack(int capacity) {
/* 552 */     return mallocStack(capacity, MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer callocStack(int capacity) {
/* 561 */     return callocStack(capacity, MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer mallocStack(int capacity, MemoryStack stack) {
/* 571 */     return (Buffer)wrap(Buffer.class, stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer callocStack(int capacity, MemoryStack stack) {
/* 581 */     return (Buffer)wrap(Buffer.class, stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static ByteBuffer ndmDeviceName(long struct) {
/* 587 */     return MemoryUtil.memByteBuffer(struct + DMDEVICENAME, 64);
/*     */   } public static String ndmDeviceNameString(long struct) {
/* 589 */     return MemoryUtil.memUTF16(struct + DMDEVICENAME);
/*     */   } public static short ndmSpecVersion(long struct) {
/* 591 */     return UNSAFE.getShort(null, struct + DMSPECVERSION);
/*     */   } public static short ndmDriverVersion(long struct) {
/* 593 */     return UNSAFE.getShort(null, struct + DMDRIVERVERSION);
/*     */   } public static short ndmSize(long struct) {
/* 595 */     return UNSAFE.getShort(null, struct + DMSIZE);
/*     */   } public static short ndmDriverExtra(long struct) {
/* 597 */     return UNSAFE.getShort(null, struct + DMDRIVEREXTRA);
/*     */   } public static int ndmFields(long struct) {
/* 599 */     return UNSAFE.getInt(null, struct + DMFIELDS);
/*     */   } public static short ndmOrientation(long struct) {
/* 601 */     return UNSAFE.getShort(null, struct + DMORIENTATION);
/*     */   } public static short ndmPaperSize(long struct) {
/* 603 */     return UNSAFE.getShort(null, struct + DMPAPERSIZE);
/*     */   } public static short ndmPaperLength(long struct) {
/* 605 */     return UNSAFE.getShort(null, struct + DMPAPERLENGTH);
/*     */   } public static short ndmPaperWidth(long struct) {
/* 607 */     return UNSAFE.getShort(null, struct + DMPAPERWIDTH);
/*     */   } public static short ndmScale(long struct) {
/* 609 */     return UNSAFE.getShort(null, struct + DMSCALE);
/*     */   } public static short ndmCopies(long struct) {
/* 611 */     return UNSAFE.getShort(null, struct + DMCOPIES);
/*     */   } public static short ndmDefaultSource(long struct) {
/* 613 */     return UNSAFE.getShort(null, struct + DMDEFAULTSOURCE);
/*     */   } public static short ndmPrintQuality(long struct) {
/* 615 */     return UNSAFE.getShort(null, struct + DMPRINTQUALITY);
/*     */   } public static POINTL ndmPosition(long struct) {
/* 617 */     return POINTL.create(struct + DMPOSITION);
/*     */   } public static int ndmDisplayOrientation(long struct) {
/* 619 */     return UNSAFE.getInt(null, struct + DMDISPLAYORIENTATION);
/*     */   } public static int ndmDisplayFixedOutput(long struct) {
/* 621 */     return UNSAFE.getInt(null, struct + DMDISPLAYFIXEDOUTPUT);
/*     */   } public static short ndmColor(long struct) {
/* 623 */     return UNSAFE.getShort(null, struct + DMCOLOR);
/*     */   } public static short ndmDuplex(long struct) {
/* 625 */     return UNSAFE.getShort(null, struct + DMDUPLEX);
/*     */   } public static short ndmYResolution(long struct) {
/* 627 */     return UNSAFE.getShort(null, struct + DMYRESOLUTION);
/*     */   } public static short ndmTTOption(long struct) {
/* 629 */     return UNSAFE.getShort(null, struct + DMTTOPTION);
/*     */   } public static short ndmCollate(long struct) {
/* 631 */     return UNSAFE.getShort(null, struct + DMCOLLATE);
/*     */   } public static ByteBuffer ndmFormName(long struct) {
/* 633 */     return MemoryUtil.memByteBuffer(struct + DMFORMNAME, 64);
/*     */   } public static String ndmFormNameString(long struct) {
/* 635 */     return MemoryUtil.memUTF16(struct + DMFORMNAME);
/*     */   } public static short ndmLogPixels(long struct) {
/* 637 */     return UNSAFE.getShort(null, struct + DMLOGPIXELS);
/*     */   } public static int ndmBitsPerPel(long struct) {
/* 639 */     return UNSAFE.getInt(null, struct + DMBITSPERPEL);
/*     */   } public static int ndmPelsWidth(long struct) {
/* 641 */     return UNSAFE.getInt(null, struct + DMPELSWIDTH);
/*     */   } public static int ndmPelsHeight(long struct) {
/* 643 */     return UNSAFE.getInt(null, struct + DMPELSHEIGHT);
/*     */   } public static int ndmDisplayFlags(long struct) {
/* 645 */     return UNSAFE.getInt(null, struct + DMDISPLAYFLAGS);
/*     */   } public static int ndmNup(long struct) {
/* 647 */     return UNSAFE.getInt(null, struct + DMNUP);
/*     */   } public static int ndmDisplayFrequency(long struct) {
/* 649 */     return UNSAFE.getInt(null, struct + DMDISPLAYFREQUENCY);
/*     */   } public static int ndmICMMethod(long struct) {
/* 651 */     return UNSAFE.getInt(null, struct + DMICMMETHOD);
/*     */   } public static int ndmICMIntent(long struct) {
/* 653 */     return UNSAFE.getInt(null, struct + DMICMINTENT);
/*     */   } public static int ndmMediaType(long struct) {
/* 655 */     return UNSAFE.getInt(null, struct + DMMEDIATYPE);
/*     */   } public static int ndmDitherType(long struct) {
/* 657 */     return UNSAFE.getInt(null, struct + DMDITHERTYPE);
/*     */   } public static int ndmReserved1(long struct) {
/* 659 */     return UNSAFE.getInt(null, struct + DMRESERVED1);
/*     */   } public static int ndmReserved2(long struct) {
/* 661 */     return UNSAFE.getInt(null, struct + DMRESERVED2);
/*     */   } public static int ndmPanningWidth(long struct) {
/* 663 */     return UNSAFE.getInt(null, struct + DMPANNINGWIDTH);
/*     */   } public static int ndmPanningHeight(long struct) {
/* 665 */     return UNSAFE.getInt(null, struct + DMPANNINGHEIGHT);
/*     */   }
/*     */   public static void ndmSpecVersion(long struct, short value) {
/* 668 */     UNSAFE.putShort(null, struct + DMSPECVERSION, value);
/*     */   } public static void ndmSize(long struct, short value) {
/* 670 */     UNSAFE.putShort(null, struct + DMSIZE, value);
/*     */   } public static void ndmDriverExtra(long struct, short value) {
/* 672 */     UNSAFE.putShort(null, struct + DMDRIVEREXTRA, value);
/*     */   }
/*     */   
/*     */   public static class Buffer
/*     */     extends StructBuffer<DEVMODE, Buffer>
/*     */     implements NativeResource
/*     */   {
/* 679 */     private static final DEVMODE ELEMENT_FACTORY = DEVMODE.create(-1L);
/*     */ 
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
/* 691 */       super(container, container.remaining() / DEVMODE.SIZEOF);
/*     */     }
/*     */     
/*     */     public Buffer(long address, int cap) {
/* 695 */       super(address, null, -1, 0, cap, cap);
/*     */     }
/*     */     
/*     */     Buffer(long address, @Nullable ByteBuffer container, int mark, int pos, int lim, int cap) {
/* 699 */       super(address, container, mark, pos, lim, cap);
/*     */     }
/*     */ 
/*     */     
/*     */     protected Buffer self() {
/* 704 */       return this;
/*     */     }
/*     */ 
/*     */     
/*     */     protected DEVMODE getElementFactory() {
/* 709 */       return ELEMENT_FACTORY;
/*     */     }
/*     */     
/*     */     @NativeType("TCHAR[32]")
/*     */     public ByteBuffer dmDeviceName() {
/* 714 */       return DEVMODE.ndmDeviceName(address());
/*     */     } @NativeType("TCHAR[32]")
/*     */     public String dmDeviceNameString() {
/* 717 */       return DEVMODE.ndmDeviceNameString(address());
/*     */     } @NativeType("WORD")
/*     */     public short dmSpecVersion() {
/* 720 */       return DEVMODE.ndmSpecVersion(address());
/*     */     } @NativeType("WORD")
/*     */     public short dmDriverVersion() {
/* 723 */       return DEVMODE.ndmDriverVersion(address());
/*     */     } @NativeType("WORD")
/*     */     public short dmSize() {
/* 726 */       return DEVMODE.ndmSize(address());
/*     */     } @NativeType("WORD")
/*     */     public short dmDriverExtra() {
/* 729 */       return DEVMODE.ndmDriverExtra(address());
/*     */     } @NativeType("DWORD")
/*     */     public int dmFields() {
/* 732 */       return DEVMODE.ndmFields(address());
/*     */     } public short dmOrientation() {
/* 734 */       return DEVMODE.ndmOrientation(address());
/*     */     } public short dmPaperSize() {
/* 736 */       return DEVMODE.ndmPaperSize(address());
/*     */     } public short dmPaperLength() {
/* 738 */       return DEVMODE.ndmPaperLength(address());
/*     */     } public short dmPaperWidth() {
/* 740 */       return DEVMODE.ndmPaperWidth(address());
/*     */     } public short dmScale() {
/* 742 */       return DEVMODE.ndmScale(address());
/*     */     } public short dmCopies() {
/* 744 */       return DEVMODE.ndmCopies(address());
/*     */     } public short dmDefaultSource() {
/* 746 */       return DEVMODE.ndmDefaultSource(address());
/*     */     } public short dmPrintQuality() {
/* 748 */       return DEVMODE.ndmPrintQuality(address());
/*     */     } public POINTL dmPosition() {
/* 750 */       return DEVMODE.ndmPosition(address());
/*     */     } @NativeType("DWORD")
/*     */     public int dmDisplayOrientation() {
/* 753 */       return DEVMODE.ndmDisplayOrientation(address());
/*     */     } @NativeType("DWORD")
/*     */     public int dmDisplayFixedOutput() {
/* 756 */       return DEVMODE.ndmDisplayFixedOutput(address());
/*     */     } public short dmColor() {
/* 758 */       return DEVMODE.ndmColor(address());
/*     */     } public short dmDuplex() {
/* 760 */       return DEVMODE.ndmDuplex(address());
/*     */     } public short dmYResolution() {
/* 762 */       return DEVMODE.ndmYResolution(address());
/*     */     } public short dmTTOption() {
/* 764 */       return DEVMODE.ndmTTOption(address());
/*     */     } public short dmCollate() {
/* 766 */       return DEVMODE.ndmCollate(address());
/*     */     } @NativeType("TCHAR[32]")
/*     */     public ByteBuffer dmFormName() {
/* 769 */       return DEVMODE.ndmFormName(address());
/*     */     } @NativeType("TCHAR[32]")
/*     */     public String dmFormNameString() {
/* 772 */       return DEVMODE.ndmFormNameString(address());
/*     */     } @NativeType("WORD")
/*     */     public short dmLogPixels() {
/* 775 */       return DEVMODE.ndmLogPixels(address());
/*     */     } @NativeType("DWORD")
/*     */     public int dmBitsPerPel() {
/* 778 */       return DEVMODE.ndmBitsPerPel(address());
/*     */     } @NativeType("DWORD")
/*     */     public int dmPelsWidth() {
/* 781 */       return DEVMODE.ndmPelsWidth(address());
/*     */     } @NativeType("DWORD")
/*     */     public int dmPelsHeight() {
/* 784 */       return DEVMODE.ndmPelsHeight(address());
/*     */     } @NativeType("DWORD")
/*     */     public int dmDisplayFlags() {
/* 787 */       return DEVMODE.ndmDisplayFlags(address());
/*     */     } @NativeType("DWORD")
/*     */     public int dmNup() {
/* 790 */       return DEVMODE.ndmNup(address());
/*     */     } @NativeType("DWORD")
/*     */     public int dmDisplayFrequency() {
/* 793 */       return DEVMODE.ndmDisplayFrequency(address());
/*     */     } @NativeType("DWORD")
/*     */     public int dmICMMethod() {
/* 796 */       return DEVMODE.ndmICMMethod(address());
/*     */     } @NativeType("DWORD")
/*     */     public int dmICMIntent() {
/* 799 */       return DEVMODE.ndmICMIntent(address());
/*     */     } @NativeType("DWORD")
/*     */     public int dmMediaType() {
/* 802 */       return DEVMODE.ndmMediaType(address());
/*     */     } @NativeType("DWORD")
/*     */     public int dmDitherType() {
/* 805 */       return DEVMODE.ndmDitherType(address());
/*     */     } @NativeType("DWORD")
/*     */     public int dmReserved1() {
/* 808 */       return DEVMODE.ndmReserved1(address());
/*     */     } @NativeType("DWORD")
/*     */     public int dmReserved2() {
/* 811 */       return DEVMODE.ndmReserved2(address());
/*     */     } @NativeType("DWORD")
/*     */     public int dmPanningWidth() {
/* 814 */       return DEVMODE.ndmPanningWidth(address());
/*     */     } @NativeType("DWORD")
/*     */     public int dmPanningHeight() {
/* 817 */       return DEVMODE.ndmPanningHeight(address());
/*     */     }
/*     */     public Buffer dmSpecVersion(@NativeType("WORD") short value) {
/* 820 */       DEVMODE.ndmSpecVersion(address(), value); return this;
/*     */     } public Buffer dmSize(@NativeType("WORD") short value) {
/* 822 */       DEVMODE.ndmSize(address(), value); return this;
/*     */     } public Buffer dmDriverExtra(@NativeType("WORD") short value) {
/* 824 */       DEVMODE.ndmDriverExtra(address(), value); return this;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\system\windows\DEVMODE.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */