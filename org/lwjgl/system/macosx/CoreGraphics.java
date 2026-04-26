/*     */ package org.lwjgl.system.macosx;
/*     */ 
/*     */ import java.nio.IntBuffer;
/*     */ import java.nio.ShortBuffer;
/*     */ import javax.annotation.Nullable;
/*     */ import org.lwjgl.CLongBuffer;
/*     */ import org.lwjgl.system.APIUtil;
/*     */ import org.lwjgl.system.Checks;
/*     */ import org.lwjgl.system.CustomBuffer;
/*     */ import org.lwjgl.system.FunctionProvider;
/*     */ import org.lwjgl.system.JNI;
/*     */ import org.lwjgl.system.Library;
/*     */ import org.lwjgl.system.MemoryUtil;
/*     */ import org.lwjgl.system.NativeType;
/*     */ import org.lwjgl.system.Pointer;
/*     */ import org.lwjgl.system.SharedLibrary;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class CoreGraphics
/*     */ {
/*     */   public static final int kCGErrorSuccess = 0;
/*     */   public static final int kCGErrorFailure = 1000;
/*     */   public static final int kCGErrorIllegalArgument = 1001;
/*     */   public static final int kCGErrorInvalidConnection = 1002;
/*     */   public static final int kCGErrorInvalidContext = 1003;
/*     */   public static final int kCGErrorCannotComplete = 1004;
/*     */   public static final int kCGErrorNotImplemented = 1006;
/*     */   public static final int kCGErrorRangeCheck = 1007;
/*     */   public static final int kCGErrorTypeCheck = 1008;
/*     */   public static final int kCGErrorInvalidOperation = 1010;
/*     */   public static final int kCGErrorNoneAvailable = 1011;
/*     */   public static final int kCGEventNull = 0;
/*     */   public static final int kCGEventLeftMouseDown = 1;
/*     */   public static final int kCGEventLeftMouseUp = 2;
/*     */   public static final int kCGEventRightMouseDown = 3;
/*     */   public static final int kCGEventRightMouseUp = 4;
/*     */   public static final int kCGEventMouseMoved = 5;
/*     */   public static final int kCGEventLeftMouseDragged = 6;
/*     */   public static final int kCGEventRightMouseDragged = 7;
/*     */   public static final int kCGEventKeyDown = 10;
/*     */   public static final int kCGEventKeyUp = 11;
/*     */   public static final int kCGEventFlagsChanged = 12;
/*     */   public static final int kCGEventScrollWheel = 22;
/*     */   public static final int kCGEventTabletPointer = 23;
/*     */   public static final int kCGEventTabletProximity = 24;
/*     */   public static final int kCGEventOtherMouseDown = 25;
/*     */   public static final int kCGEventOtherMouseUp = 26;
/*     */   public static final int kCGEventOtherMouseDragged = 27;
/*     */   public static final int kCGEventTapDisabledByTimeout = -2;
/*     */   public static final int kCGEventTapDisabledByUserInput = -1;
/*     */   public static final int kCGMouseButtonLeft = 0;
/*     */   public static final int kCGMouseButtonRight = 1;
/*     */   public static final int kCGMouseButtonCenter = 2;
/*     */   public static final int kCGHIDEventTap = 0;
/*     */   public static final int kCGSessionEventTap = 1;
/*     */   public static final int kCGAnnotatedSessionEventTap = 2;
/*     */   public static final int kCGScrollEventUnitPixel = 0;
/*     */   public static final int kCGScrollEventUnitLine = 1;
/*     */   public static final int kCGMouseEventNumber = 0;
/*     */   public static final int kCGMouseEventClickState = 1;
/*     */   public static final int kCGMouseEventPressure = 2;
/*     */   public static final int kCGMouseEventButtonNumber = 3;
/*     */   public static final int kCGMouseEventDeltaX = 4;
/*     */   public static final int kCGMouseEventDeltaY = 5;
/*     */   public static final int kCGMouseEventInstantMouser = 6;
/*     */   public static final int kCGMouseEventSubtype = 7;
/*     */   public static final int kCGKeyboardEventAutorepeat = 8;
/*     */   public static final int kCGKeyboardEventKeycode = 9;
/*     */   public static final int kCGKeyboardEventKeyboardType = 10;
/*     */   public static final int kCGScrollWheelEventDeltaAxis1 = 11;
/*     */   public static final int kCGScrollWheelEventDeltaAxis2 = 12;
/*     */   public static final int kCGScrollWheelEventDeltaAxis3 = 13;
/*     */   public static final int kCGScrollWheelEventFixedPtDeltaAxis1 = 93;
/*     */   public static final int kCGScrollWheelEventFixedPtDeltaAxis2 = 94;
/*     */   public static final int kCGScrollWheelEventFixedPtDeltaAxis3 = 95;
/*     */   public static final int kCGScrollWheelEventPointDeltaAxis1 = 96;
/*     */   public static final int kCGScrollWheelEventPointDeltaAxis2 = 97;
/*     */   public static final int kCGScrollWheelEventPointDeltaAxis3 = 98;
/*     */   public static final int kCGScrollWheelEventScrollPhase = 99;
/*     */   public static final int kCGScrollWheelEventScrollCount = 100;
/*     */   public static final int kCGScrollWheelEventMomentumPhase = 123;
/*     */   public static final int kCGScrollWheelEventInstantMouser = 14;
/*     */   public static final int kCGTabletEventPointX = 15;
/*     */   public static final int kCGTabletEventPointY = 16;
/*     */   public static final int kCGTabletEventPointZ = 17;
/*     */   public static final int kCGTabletEventPointButtons = 18;
/*     */   public static final int kCGTabletEventPointPressure = 19;
/*     */   public static final int kCGTabletEventTiltX = 20;
/*     */   public static final int kCGTabletEventTiltY = 21;
/*     */   public static final int kCGTabletEventRotation = 22;
/*     */   public static final int kCGTabletEventTangentialPressure = 23;
/*     */   public static final int kCGTabletEventDeviceID = 24;
/*     */   public static final int kCGTabletEventVendor1 = 25;
/*     */   public static final int kCGTabletEventVendor2 = 26;
/*     */   public static final int kCGTabletEventVendor3 = 27;
/*     */   public static final int kCGTabletProximityEventVendorID = 28;
/*     */   public static final int kCGTabletProximityEventTabletID = 29;
/*     */   public static final int kCGTabletProximityEventPointerID = 30;
/*     */   public static final int kCGTabletProximityEventDeviceID = 31;
/*     */   public static final int kCGTabletProximityEventSystemTabletID = 32;
/*     */   public static final int kCGTabletProximityEventVendorPointerType = 33;
/*     */   public static final int kCGTabletProximityEventVendorPointerSerialNumber = 34;
/*     */   public static final int kCGTabletProximityEventVendorUniqueID = 35;
/*     */   public static final int kCGTabletProximityEventCapabilityMask = 36;
/*     */   public static final int kCGTabletProximityEventPointerType = 37;
/*     */   public static final int kCGTabletProximityEventEnterProximity = 38;
/*     */   public static final int kCGEventTargetProcessSerialNumber = 39;
/*     */   public static final int kCGEventTargetUnixProcessID = 40;
/*     */   public static final int kCGEventSourceUnixProcessID = 41;
/*     */   public static final int kCGEventSourceUserData = 42;
/*     */   public static final int kCGEventSourceUserID = 43;
/*     */   public static final int kCGEventSourceGroupID = 44;
/*     */   public static final int kCGEventSourceStateID = 45;
/*     */   public static final int kCGScrollWheelEventIsContinuous = 88;
/*     */   public static final int kCGMouseEventWindowUnderMousePointer = 91;
/*     */   public static final int kCGMouseEventWindowUnderMousePointerThatCanHandleThisEvent = 92;
/*     */   public static final int kCGEventMouseSubtypeDefault = 0;
/*     */   public static final int kCGEventMouseSubtypeTabletPoint = 1;
/*     */   public static final int kCGEventMouseSubtypeTabletProximity = 2;
/*     */   
/*     */   protected CoreGraphics() {
/* 367 */     throw new UnsupportedOperationException();
/*     */   }
/*     */   
/* 370 */   private static final SharedLibrary COREGRAPHICS = Library.loadNative(CoreGraphics.class, "org.lwjgl", "/System/Library/Frameworks/CoreGraphics.framework");
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static final class Functions
/*     */   {
/* 379 */     public static final long EventGetTypeID = APIUtil.apiGetFunctionAddress((FunctionProvider)CoreGraphics.COREGRAPHICS, "CGEventGetTypeID");
/* 380 */     public static final long EventCreate = APIUtil.apiGetFunctionAddress((FunctionProvider)CoreGraphics.COREGRAPHICS, "CGEventCreate");
/* 381 */     public static final long EventCreateData = APIUtil.apiGetFunctionAddress((FunctionProvider)CoreGraphics.COREGRAPHICS, "CGEventCreateData");
/* 382 */     public static final long EventCreateFromData = APIUtil.apiGetFunctionAddress((FunctionProvider)CoreGraphics.COREGRAPHICS, "CGEventCreateFromData");
/* 383 */     public static final long EventCreateMouseEvent = APIUtil.apiGetFunctionAddress((FunctionProvider)CoreGraphics.COREGRAPHICS, "CGEventCreateMouseEvent");
/* 384 */     public static final long EventCreateKeyboardEvent = APIUtil.apiGetFunctionAddress((FunctionProvider)CoreGraphics.COREGRAPHICS, "CGEventCreateKeyboardEvent");
/* 385 */     public static final long EventCreateScrollWheelEvent = APIUtil.apiGetFunctionAddress((FunctionProvider)CoreGraphics.COREGRAPHICS, "CGEventCreateScrollWheelEvent");
/* 386 */     public static final long EventCreateScrollWheelEvent2 = CoreGraphics.COREGRAPHICS.getFunctionAddress("CGEventCreateScrollWheelEvent2");
/* 387 */     public static final long EventCreateCopy = APIUtil.apiGetFunctionAddress((FunctionProvider)CoreGraphics.COREGRAPHICS, "CGEventCreateCopy");
/* 388 */     public static final long EventCreateSourceFromEvent = APIUtil.apiGetFunctionAddress((FunctionProvider)CoreGraphics.COREGRAPHICS, "CGEventCreateSourceFromEvent");
/* 389 */     public static final long EventSetSource = APIUtil.apiGetFunctionAddress((FunctionProvider)CoreGraphics.COREGRAPHICS, "CGEventSetSource");
/* 390 */     public static final long EventGetType = APIUtil.apiGetFunctionAddress((FunctionProvider)CoreGraphics.COREGRAPHICS, "CGEventGetType");
/* 391 */     public static final long EventSetType = APIUtil.apiGetFunctionAddress((FunctionProvider)CoreGraphics.COREGRAPHICS, "CGEventSetType");
/* 392 */     public static final long EventGetTimestamp = APIUtil.apiGetFunctionAddress((FunctionProvider)CoreGraphics.COREGRAPHICS, "CGEventGetTimestamp");
/* 393 */     public static final long EventSetTimestamp = APIUtil.apiGetFunctionAddress((FunctionProvider)CoreGraphics.COREGRAPHICS, "CGEventSetTimestamp");
/* 394 */     public static final long EventGetLocation = APIUtil.apiGetFunctionAddress((FunctionProvider)CoreGraphics.COREGRAPHICS, "CGEventGetLocation");
/* 395 */     public static final long EventGetUnflippedLocation = APIUtil.apiGetFunctionAddress((FunctionProvider)CoreGraphics.COREGRAPHICS, "CGEventGetUnflippedLocation");
/* 396 */     public static final long EventSetLocation = APIUtil.apiGetFunctionAddress((FunctionProvider)CoreGraphics.COREGRAPHICS, "CGEventSetLocation");
/* 397 */     public static final long EventGetFlags = APIUtil.apiGetFunctionAddress((FunctionProvider)CoreGraphics.COREGRAPHICS, "CGEventGetFlags");
/* 398 */     public static final long EventSetFlags = APIUtil.apiGetFunctionAddress((FunctionProvider)CoreGraphics.COREGRAPHICS, "CGEventSetFlags");
/* 399 */     public static final long EventKeyboardGetUnicodeString = APIUtil.apiGetFunctionAddress((FunctionProvider)CoreGraphics.COREGRAPHICS, "CGEventKeyboardGetUnicodeString");
/* 400 */     public static final long EventKeyboardSetUnicodeString = APIUtil.apiGetFunctionAddress((FunctionProvider)CoreGraphics.COREGRAPHICS, "CGEventKeyboardSetUnicodeString");
/* 401 */     public static final long EventGetIntegerValueField = APIUtil.apiGetFunctionAddress((FunctionProvider)CoreGraphics.COREGRAPHICS, "CGEventGetIntegerValueField");
/* 402 */     public static final long EventSetIntegerValueField = APIUtil.apiGetFunctionAddress((FunctionProvider)CoreGraphics.COREGRAPHICS, "CGEventSetIntegerValueField");
/* 403 */     public static final long EventGetDoubleValueField = APIUtil.apiGetFunctionAddress((FunctionProvider)CoreGraphics.COREGRAPHICS, "CGEventGetDoubleValueField");
/* 404 */     public static final long EventSetDoubleValueField = APIUtil.apiGetFunctionAddress((FunctionProvider)CoreGraphics.COREGRAPHICS, "CGEventSetDoubleValueField");
/* 405 */     public static final long EventTapCreate = APIUtil.apiGetFunctionAddress((FunctionProvider)CoreGraphics.COREGRAPHICS, "CGEventTapCreate");
/* 406 */     public static final long EventTapCreateForPid = CoreGraphics.COREGRAPHICS.getFunctionAddress("CGEventTapCreateForPid");
/* 407 */     public static final long EventTapEnable = APIUtil.apiGetFunctionAddress((FunctionProvider)CoreGraphics.COREGRAPHICS, "CGEventTapEnable");
/* 408 */     public static final long EventTapIsEnabled = APIUtil.apiGetFunctionAddress((FunctionProvider)CoreGraphics.COREGRAPHICS, "CGEventTapIsEnabled");
/* 409 */     public static final long EventTapPostEvent = APIUtil.apiGetFunctionAddress((FunctionProvider)CoreGraphics.COREGRAPHICS, "CGEventTapPostEvent");
/* 410 */     public static final long EventPost = APIUtil.apiGetFunctionAddress((FunctionProvider)CoreGraphics.COREGRAPHICS, "CGEventPost");
/* 411 */     public static final long EventPostToPid = CoreGraphics.COREGRAPHICS.getFunctionAddress("CGEventPostToPid");
/* 412 */     public static final long GetEventTapList = APIUtil.apiGetFunctionAddress((FunctionProvider)CoreGraphics.COREGRAPHICS, "CGGetEventTapList");
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static SharedLibrary getLibrary() {
/* 418 */     return COREGRAPHICS;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @NativeType("CFTypeID")
/*     */   public static long CGEventGetTypeID() {
/* 426 */     long __functionAddress = Functions.EventGetTypeID;
/* 427 */     return JNI.invokeJ(__functionAddress);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @NativeType("CGEventRef")
/*     */   public static long CGEventCreate(@NativeType("CGEventSourceRef") long source) {
/* 435 */     long __functionAddress = Functions.EventCreate;
/* 436 */     return JNI.invokePP(source, __functionAddress);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @NativeType("CFDataRef")
/*     */   public static long CGEventCreateData(@NativeType("CFAllocatorRef") long allocator, @NativeType("CGEventRef") long event) {
/* 444 */     long __functionAddress = Functions.EventCreateData;
/* 445 */     return JNI.invokePPP(allocator, event, __functionAddress);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @NativeType("CGEventRef")
/*     */   public static long CGEventCreateFromData(@NativeType("CFAllocatorRef") long allocator, @NativeType("CFDataRef") long data) {
/* 453 */     long __functionAddress = Functions.EventCreateFromData;
/* 454 */     return JNI.invokePPP(allocator, data, __functionAddress);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static long nCGEventCreateMouseEvent(long source, int mouseType, long mouseCursorPosition, int mouseButton) {
/* 464 */     long __functionAddress = Functions.EventCreateMouseEvent;
/* 465 */     return nCGEventCreateMouseEvent(source, mouseType, mouseCursorPosition, mouseButton, __functionAddress);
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
/*     */   @NativeType("CGEventRef")
/*     */   public static long CGEventCreateMouseEvent(@NativeType("CGEventSourceRef") long source, @NativeType("CGEventType") int mouseType, CGPoint mouseCursorPosition, @NativeType("CGMouseButton") int mouseButton) {
/* 480 */     return nCGEventCreateMouseEvent(source, mouseType, mouseCursorPosition.address(), mouseButton);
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @NativeType("CGEventRef")
/*     */   public static long CGEventCreateKeyboardEvent(@NativeType("CGEventSourceRef") long source, @NativeType("CGKeyCode") short virtualKey, @NativeType("bool") boolean keyDown) {
/* 502 */     long __functionAddress = Functions.EventCreateKeyboardEvent;
/* 503 */     return JNI.invokePP(source, virtualKey, keyDown, __functionAddress);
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
/*     */ 
/*     */ 
/*     */   
/*     */   @NativeType("CGEventRef")
/*     */   public static long CGEventCreateScrollWheelEvent(@NativeType("CGEventSourceRef") long source, @NativeType("CGScrollEventUnit") int units, @NativeType("uint32_t") int wheelCount, @NativeType("int32_t") int wheel1) {
/* 521 */     long __functionAddress = Functions.EventCreateScrollWheelEvent;
/* 522 */     return JNI.invokePP(source, units, wheelCount, wheel1, __functionAddress);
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
/*     */   
/*     */   @NativeType("CGEventRef")
/*     */   public static long CGEventCreateScrollWheelEvent(@NativeType("CGEventSourceRef") long source, @NativeType("CGScrollEventUnit") int units, @NativeType("int32_t") int wheel1) {
/* 538 */     long __functionAddress = Functions.EventCreateScrollWheelEvent;
/* 539 */     return JNI.invokePP(source, units, 1, wheel1, __functionAddress);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @NativeType("CGEventRef")
/*     */   public static long CGEventCreateScrollWheelEvent2(@NativeType("CGEventSourceRef") long source, @NativeType("CGScrollEventUnit") int units, @NativeType("uint32_t") int wheelCount, @NativeType("int32_t") int wheel1, @NativeType("int32_t") int wheel2, @NativeType("int32_t") int wheel3) {
/* 551 */     long __functionAddress = Functions.EventCreateScrollWheelEvent2;
/* 552 */     if (Checks.CHECKS) {
/* 553 */       Checks.check(__functionAddress);
/*     */     }
/* 555 */     return JNI.invokePP(source, units, wheelCount, wheel1, wheel2, wheel3, __functionAddress);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @NativeType("CGEventRef")
/*     */   public static long CGEventCreateCopy(@NativeType("CGEventRef") long event) {
/* 563 */     long __functionAddress = Functions.EventCreateCopy;
/* 564 */     return JNI.invokePP(event, __functionAddress);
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
/*     */   @NativeType("CGEventSourceRef")
/*     */   public static long CGEventCreateSourceFromEvent(@NativeType("CGEventRef") long event) {
/* 579 */     long __functionAddress = Functions.EventCreateSourceFromEvent;
/* 580 */     return JNI.invokePP(event, __functionAddress);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void CGEventSetSource(@NativeType("CGEventRef") long event, @NativeType("CGEventSourceRef") long source) {
/* 587 */     long __functionAddress = Functions.EventSetSource;
/* 588 */     JNI.invokePPV(event, source, __functionAddress);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @NativeType("CGEventType")
/*     */   public static int CGEventGetType(@NativeType("CGEventRef") long event) {
/* 596 */     long __functionAddress = Functions.EventGetType;
/* 597 */     return JNI.invokePI(event, __functionAddress);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void CGEventSetType(@NativeType("CGEventRef") long event, @NativeType("CGEventType") int type) {
/* 604 */     long __functionAddress = Functions.EventSetType;
/* 605 */     JNI.invokePV(event, type, __functionAddress);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @NativeType("CGEventTimestamp")
/*     */   public static long CGEventGetTimestamp(@NativeType("CGEventRef") long event) {
/* 613 */     long __functionAddress = Functions.EventGetTimestamp;
/* 614 */     return JNI.invokePJ(event, __functionAddress);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void CGEventSetTimestamp(@NativeType("CGEventRef") long event, @NativeType("CGEventTimestamp") long timestamp) {
/* 621 */     long __functionAddress = Functions.EventSetTimestamp;
/* 622 */     JNI.invokePJV(event, timestamp, __functionAddress);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void nCGEventGetLocation(long event, long __result) {
/* 632 */     long __functionAddress = Functions.EventGetLocation;
/* 633 */     nCGEventGetLocation(event, __functionAddress, __result);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static CGPoint CGEventGetLocation(@NativeType("CGEventRef") long event, CGPoint __result) {
/* 642 */     nCGEventGetLocation(event, __result.address());
/* 643 */     return __result;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void nCGEventGetUnflippedLocation(long event, long __result) {
/* 653 */     long __functionAddress = Functions.EventGetUnflippedLocation;
/* 654 */     nCGEventGetUnflippedLocation(event, __functionAddress, __result);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static CGPoint CGEventGetUnflippedLocation(@NativeType("CGEventRef") long event, CGPoint __result) {
/* 663 */     nCGEventGetUnflippedLocation(event, __result.address());
/* 664 */     return __result;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void nCGEventSetLocation(long event, long location) {
/* 674 */     long __functionAddress = Functions.EventSetLocation;
/* 675 */     nCGEventSetLocation(event, location, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void CGEventSetLocation(@NativeType("CGEventRef") long event, CGPoint location) {
/* 680 */     nCGEventSetLocation(event, location.address());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @NativeType("CGEventFlags")
/*     */   public static long CGEventGetFlags(@NativeType("CGEventRef") long event) {
/* 692 */     long __functionAddress = Functions.EventGetFlags;
/* 693 */     return JNI.invokePJ(event, __functionAddress);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void CGEventSetFlags(@NativeType("CGEventRef") long event, @NativeType("CGEventFlags") long flags) {
/* 700 */     long __functionAddress = Functions.EventSetFlags;
/* 701 */     JNI.invokePJV(event, flags, __functionAddress);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void nCGEventKeyboardGetUnicodeString(long event, long maxStringLength, long actualStringLength, long unicodeString) {
/* 708 */     long __functionAddress = Functions.EventKeyboardGetUnicodeString;
/* 709 */     JNI.invokePNPPV(event, maxStringLength, actualStringLength, unicodeString, __functionAddress);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void CGEventKeyboardGetUnicodeString(@NativeType("CGEventRef") long event, @Nullable @NativeType("UniCharCount *") CLongBuffer actualStringLength, @Nullable @NativeType("UniChar *") ShortBuffer unicodeString) {
/* 719 */     if (Checks.CHECKS) {
/* 720 */       Checks.checkSafe((CustomBuffer)actualStringLength, 1);
/*     */     }
/* 722 */     nCGEventKeyboardGetUnicodeString(event, Checks.remainingSafe(unicodeString), MemoryUtil.memAddressSafe((Pointer)actualStringLength), MemoryUtil.memAddressSafe(unicodeString));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void nCGEventKeyboardSetUnicodeString(long event, long stringLength, long unicodeString) {
/* 729 */     long __functionAddress = Functions.EventKeyboardSetUnicodeString;
/* 730 */     JNI.invokePNPV(event, stringLength, unicodeString, __functionAddress);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void CGEventKeyboardSetUnicodeString(@NativeType("CGEventRef") long event, @NativeType("UniChar const *") ShortBuffer unicodeString) {
/* 741 */     nCGEventKeyboardSetUnicodeString(event, unicodeString.remaining(), MemoryUtil.memAddress(unicodeString));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @NativeType("int64_t")
/*     */   public static long CGEventGetIntegerValueField(@NativeType("CGEventRef") long event, @NativeType("CGEventField") int field) {
/* 749 */     long __functionAddress = Functions.EventGetIntegerValueField;
/* 750 */     return JNI.invokePJ(event, field, __functionAddress);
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
/*     */   
/*     */   public static void CGEventSetIntegerValueField(@NativeType("CGEventRef") long event, @NativeType("CGEventField") int field, @NativeType("int64_t") long value) {
/* 765 */     long __functionAddress = Functions.EventSetIntegerValueField;
/* 766 */     JNI.invokePJV(event, field, value, __functionAddress);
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
/*     */   public static double CGEventGetDoubleValueField(@NativeType("CGEventRef") long event, @NativeType("CGEventField") int field) {
/* 778 */     long __functionAddress = Functions.EventGetDoubleValueField;
/* 779 */     return JNI.invokePD(event, field, __functionAddress);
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
/*     */   
/*     */   public static void CGEventSetDoubleValueField(@NativeType("CGEventRef") long event, @NativeType("CGEventField") int field, double value) {
/* 794 */     long __functionAddress = Functions.EventSetDoubleValueField;
/* 795 */     JNI.invokePV(event, field, value, __functionAddress);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static long nCGEventTapCreate(int tap, int place, int options, long eventsOfInterest, long callback, long userInfo) {
/* 802 */     long __functionAddress = Functions.EventTapCreate;
/* 803 */     return JNI.invokeJPPP(tap, place, options, eventsOfInterest, callback, userInfo, __functionAddress);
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @NativeType("CFMachPortRef")
/*     */   public static long CGEventTapCreate(@NativeType("CGEventTapLocation") int tap, @NativeType("CGEventTapPlacement") int place, @NativeType("CGEventTapOptions") int options, @NativeType("CGEventMask") long eventsOfInterest, @NativeType("CGEventRef (*) (CGEventTapProxy, CGEventType, CGEventRef, void *)") CGEventTapCallBackI callback, @NativeType("void *") long userInfo) {
/* 836 */     return nCGEventTapCreate(tap, place, options, eventsOfInterest, callback.address(), userInfo);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static long nCGEventTapCreateForPid(long pid, int place, int options, long eventsOfInterest, long callback, long userInfo) {
/* 843 */     long __functionAddress = Functions.EventTapCreateForPid;
/* 844 */     if (Checks.CHECKS) {
/* 845 */       Checks.check(__functionAddress);
/* 846 */       Checks.check(pid);
/*     */     } 
/* 848 */     return JNI.invokePJPPP(pid, place, options, eventsOfInterest, callback, userInfo, __functionAddress);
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
/*     */   @NativeType("CFMachPortRef")
/*     */   public static long CGEventTapCreateForPid(@NativeType("pid_t") long pid, @NativeType("CGEventTapPlacement") int place, @NativeType("CGEventTapOptions") int options, @NativeType("CGEventMask") long eventsOfInterest, @NativeType("CGEventRef (*) (CGEventTapProxy, CGEventType, CGEventRef, void *)") CGEventTapCallBackI callback, @NativeType("void *") long userInfo) {
/* 861 */     return nCGEventTapCreateForPid(pid, place, options, eventsOfInterest, callback.address(), userInfo);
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
/*     */   public static void CGEventTapEnable(@NativeType("CFMachPortRef") long tap, @NativeType("bool") boolean enable) {
/* 874 */     long __functionAddress = Functions.EventTapEnable;
/* 875 */     if (Checks.CHECKS) {
/* 876 */       Checks.check(tap);
/*     */     }
/* 878 */     JNI.invokePV(tap, enable, __functionAddress);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @NativeType("bool")
/*     */   public static boolean CGEventTapIsEnabled(@NativeType("CFMachPortRef") long tap) {
/* 886 */     long __functionAddress = Functions.EventTapIsEnabled;
/* 887 */     if (Checks.CHECKS) {
/* 888 */       Checks.check(tap);
/*     */     }
/* 890 */     return JNI.invokePZ(tap, __functionAddress);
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
/*     */   public static void CGEventTapPostEvent(@NativeType("CGEventTapProxy") long proxy, @NativeType("CGEventRef") long event) {
/* 903 */     long __functionAddress = Functions.EventTapPostEvent;
/* 904 */     JNI.invokePPV(proxy, event, __functionAddress);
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
/*     */   
/*     */   public static void CGEventPost(@NativeType("CGEventTapLocation") int tap, @NativeType("CGEventRef") long event) {
/* 919 */     long __functionAddress = Functions.EventPost;
/* 920 */     if (Checks.CHECKS) {
/* 921 */       Checks.check(event);
/*     */     }
/* 923 */     JNI.invokePV(tap, event, __functionAddress);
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
/*     */ 
/*     */ 
/*     */   
/*     */   public static void CGEventPostToPid(@NativeType("pid_t") long pid, @NativeType("CGEventRef") long event) {
/* 940 */     long __functionAddress = Functions.EventPostToPid;
/* 941 */     if (Checks.CHECKS) {
/* 942 */       Checks.check(__functionAddress);
/* 943 */       Checks.check(pid);
/*     */     } 
/* 945 */     JNI.invokePPV(pid, event, __functionAddress);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static int nCGGetEventTapList(int maxNumberOfTaps, long tapList, long eventTapCount) {
/* 952 */     long __functionAddress = Functions.GetEventTapList;
/* 953 */     return JNI.invokePPI(maxNumberOfTaps, tapList, eventTapCount, __functionAddress);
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
/*     */ 
/*     */   
/*     */   @NativeType("CGError")
/*     */   public static int CGGetEventTapList(@Nullable @NativeType("CGEventTapInformation *") CGEventTapInformation.Buffer tapList, @Nullable @NativeType("uint32_t *") IntBuffer eventTapCount) {
/* 970 */     if (Checks.CHECKS) {
/* 971 */       Checks.checkSafe(eventTapCount, 1);
/*     */     }
/* 973 */     return nCGGetEventTapList(Checks.remainingSafe((CustomBuffer)tapList), MemoryUtil.memAddressSafe((Pointer)tapList), MemoryUtil.memAddressSafe(eventTapCount));
/*     */   }
/*     */ 
/*     */   
/*     */   public static void CGEventKeyboardGetUnicodeString(@NativeType("CGEventRef") long event, @Nullable @NativeType("UniCharCount *") CLongBuffer actualStringLength, @Nullable @NativeType("UniChar *") short[] unicodeString) {
/* 978 */     long __functionAddress = Functions.EventKeyboardGetUnicodeString;
/* 979 */     if (Checks.CHECKS) {
/* 980 */       Checks.checkSafe((CustomBuffer)actualStringLength, 1);
/*     */     }
/* 982 */     JNI.invokePNPPV(event, Checks.lengthSafe(unicodeString), MemoryUtil.memAddressSafe((Pointer)actualStringLength), unicodeString, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void CGEventKeyboardSetUnicodeString(@NativeType("CGEventRef") long event, @NativeType("UniChar const *") short[] unicodeString) {
/* 987 */     long __functionAddress = Functions.EventKeyboardSetUnicodeString;
/* 988 */     JNI.invokePNPV(event, unicodeString.length, unicodeString, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   @NativeType("CGError")
/*     */   public static int CGGetEventTapList(@Nullable @NativeType("CGEventTapInformation *") CGEventTapInformation.Buffer tapList, @Nullable @NativeType("uint32_t *") int[] eventTapCount) {
/* 994 */     long __functionAddress = Functions.GetEventTapList;
/* 995 */     if (Checks.CHECKS) {
/* 996 */       Checks.checkSafe(eventTapCount, 1);
/*     */     }
/* 998 */     return JNI.invokePPI(Checks.remainingSafe((CustomBuffer)tapList), MemoryUtil.memAddressSafe((Pointer)tapList), eventTapCount, __functionAddress);
/*     */   }
/*     */   
/*     */   public static native long nCGEventCreateMouseEvent(long paramLong1, int paramInt1, long paramLong2, int paramInt2, long paramLong3);
/*     */   
/*     */   public static native void nCGEventGetLocation(long paramLong1, long paramLong2, long paramLong3);
/*     */   
/*     */   public static native void nCGEventGetUnflippedLocation(long paramLong1, long paramLong2, long paramLong3);
/*     */   
/*     */   public static native void nCGEventSetLocation(long paramLong1, long paramLong2, long paramLong3);
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\system\macosx\CoreGraphics.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */