/*      */ package org.lwjgl.system.macosx;
/*      */ 
/*      */ import java.nio.ByteBuffer;
/*      */ import java.nio.IntBuffer;
/*      */ import javax.annotation.Nullable;
/*      */ import org.lwjgl.PointerBuffer;
/*      */ import org.lwjgl.system.APIUtil;
/*      */ import org.lwjgl.system.Checks;
/*      */ import org.lwjgl.system.CustomBuffer;
/*      */ import org.lwjgl.system.FunctionProvider;
/*      */ import org.lwjgl.system.JNI;
/*      */ import org.lwjgl.system.Library;
/*      */ import org.lwjgl.system.MemoryStack;
/*      */ import org.lwjgl.system.MemoryUtil;
/*      */ import org.lwjgl.system.NativeType;
/*      */ import org.lwjgl.system.Pointer;
/*      */ import org.lwjgl.system.SharedLibrary;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ public class ObjCRuntime
/*      */ {
/*      */   public static final long nil = 0L;
/*      */   public static final byte YES = 1;
/*      */   public static final byte NO = 0;
/*      */   public static final char _C_ID = '@';
/*      */   public static final char _C_CLASS = '#';
/*      */   public static final char _C_SEL = ':';
/*      */   public static final char _C_CHR = 'c';
/*      */   public static final char _C_UCHR = 'C';
/*      */   public static final char _C_SHT = 's';
/*      */   public static final char _C_USHT = 'S';
/*      */   public static final char _C_INT = 'i';
/*      */   public static final char _C_UINT = 'I';
/*      */   public static final char _C_LNG = 'l';
/*      */   public static final char _C_ULNG = 'L';
/*      */   public static final char _C_LNG_LNG = 'q';
/*      */   public static final char _C_ULNG_LNG = 'Q';
/*      */   public static final char _C_FLT = 'f';
/*      */   public static final char _C_DBL = 'd';
/*      */   public static final char _C_BFLD = 'b';
/*      */   public static final char _C_BOOL = 'B';
/*      */   public static final char _C_VOID = 'v';
/*      */   public static final char _C_UNDEF = '?';
/*      */   public static final char _C_PTR = '^';
/*      */   public static final char _C_CHARPTR = '*';
/*      */   public static final char _C_ATOM = '%';
/*      */   public static final char _C_ARY_B = '[';
/*      */   public static final char _C_ARY_E = ']';
/*      */   public static final char _C_UNION_B = '(';
/*      */   public static final char _C_UNION_E = ')';
/*      */   public static final char _C_STRUCT_B = '{';
/*      */   public static final char _C_STRUCT_E = '}';
/*      */   public static final char _C_VECTOR = '!';
/*      */   public static final char _C_CONST = 'r';
/*      */   public static final int OBJC_ASSOCIATION_ASSIGN = 0;
/*      */   public static final int OBJC_ASSOCIATION_RETAIN_NONATOMIC = 1;
/*      */   public static final int OBJC_ASSOCIATION_COPY_NONATOMIC = 3;
/*      */   public static final int OBJC_ASSOCIATION_RETAIN = 1401;
/*      */   public static final int OBJC_ASSOCIATION_COPY = 1403;
/*      */   
/*      */   protected ObjCRuntime() {
/*  100 */     throw new UnsupportedOperationException();
/*      */   }
/*      */   
/*  103 */   private static final SharedLibrary OBJC = Library.loadNative(ObjCRuntime.class, "org.lwjgl", "objc");
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final class Functions
/*      */   {
/*  112 */     public static final long object_copy = APIUtil.apiGetFunctionAddress((FunctionProvider)ObjCRuntime.OBJC, "object_copy");
/*  113 */     public static final long object_dispose = APIUtil.apiGetFunctionAddress((FunctionProvider)ObjCRuntime.OBJC, "object_dispose");
/*  114 */     public static final long object_getClass = APIUtil.apiGetFunctionAddress((FunctionProvider)ObjCRuntime.OBJC, "object_getClass");
/*  115 */     public static final long object_setClass = APIUtil.apiGetFunctionAddress((FunctionProvider)ObjCRuntime.OBJC, "object_setClass");
/*  116 */     public static final long object_getClassName = APIUtil.apiGetFunctionAddress((FunctionProvider)ObjCRuntime.OBJC, "object_getClassName");
/*  117 */     public static final long object_getIndexedIvars = APIUtil.apiGetFunctionAddress((FunctionProvider)ObjCRuntime.OBJC, "object_getIndexedIvars");
/*  118 */     public static final long object_getIvar = APIUtil.apiGetFunctionAddress((FunctionProvider)ObjCRuntime.OBJC, "object_getIvar");
/*  119 */     public static final long object_setIvar = APIUtil.apiGetFunctionAddress((FunctionProvider)ObjCRuntime.OBJC, "object_setIvar");
/*  120 */     public static final long object_setInstanceVariable = APIUtil.apiGetFunctionAddress((FunctionProvider)ObjCRuntime.OBJC, "object_setInstanceVariable");
/*  121 */     public static final long object_getInstanceVariable = APIUtil.apiGetFunctionAddress((FunctionProvider)ObjCRuntime.OBJC, "object_getInstanceVariable");
/*  122 */     public static final long objc_getClass = APIUtil.apiGetFunctionAddress((FunctionProvider)ObjCRuntime.OBJC, "objc_getClass");
/*  123 */     public static final long objc_getMetaClass = APIUtil.apiGetFunctionAddress((FunctionProvider)ObjCRuntime.OBJC, "objc_getMetaClass");
/*  124 */     public static final long objc_lookUpClass = APIUtil.apiGetFunctionAddress((FunctionProvider)ObjCRuntime.OBJC, "objc_lookUpClass");
/*  125 */     public static final long objc_getRequiredClass = APIUtil.apiGetFunctionAddress((FunctionProvider)ObjCRuntime.OBJC, "objc_getRequiredClass");
/*  126 */     public static final long objc_getClassList = APIUtil.apiGetFunctionAddress((FunctionProvider)ObjCRuntime.OBJC, "objc_getClassList");
/*  127 */     public static final long objc_copyClassList = APIUtil.apiGetFunctionAddress((FunctionProvider)ObjCRuntime.OBJC, "objc_copyClassList");
/*  128 */     public static final long class_getName = APIUtil.apiGetFunctionAddress((FunctionProvider)ObjCRuntime.OBJC, "class_getName");
/*  129 */     public static final long class_isMetaClass = APIUtil.apiGetFunctionAddress((FunctionProvider)ObjCRuntime.OBJC, "class_isMetaClass");
/*  130 */     public static final long class_getSuperclass = APIUtil.apiGetFunctionAddress((FunctionProvider)ObjCRuntime.OBJC, "class_getSuperclass");
/*  131 */     public static final long class_getVersion = APIUtil.apiGetFunctionAddress((FunctionProvider)ObjCRuntime.OBJC, "class_getVersion");
/*  132 */     public static final long class_setVersion = APIUtil.apiGetFunctionAddress((FunctionProvider)ObjCRuntime.OBJC, "class_setVersion");
/*  133 */     public static final long class_getInstanceSize = APIUtil.apiGetFunctionAddress((FunctionProvider)ObjCRuntime.OBJC, "class_getInstanceSize");
/*  134 */     public static final long class_getInstanceVariable = APIUtil.apiGetFunctionAddress((FunctionProvider)ObjCRuntime.OBJC, "class_getInstanceVariable");
/*  135 */     public static final long class_getClassVariable = APIUtil.apiGetFunctionAddress((FunctionProvider)ObjCRuntime.OBJC, "class_getClassVariable");
/*  136 */     public static final long class_copyIvarList = APIUtil.apiGetFunctionAddress((FunctionProvider)ObjCRuntime.OBJC, "class_copyIvarList");
/*  137 */     public static final long class_getInstanceMethod = APIUtil.apiGetFunctionAddress((FunctionProvider)ObjCRuntime.OBJC, "class_getInstanceMethod");
/*  138 */     public static final long class_getClassMethod = APIUtil.apiGetFunctionAddress((FunctionProvider)ObjCRuntime.OBJC, "class_getClassMethod");
/*  139 */     public static final long class_getMethodImplementation = APIUtil.apiGetFunctionAddress((FunctionProvider)ObjCRuntime.OBJC, "class_getMethodImplementation");
/*  140 */     public static final long class_respondsToSelector = APIUtil.apiGetFunctionAddress((FunctionProvider)ObjCRuntime.OBJC, "class_respondsToSelector");
/*  141 */     public static final long class_copyMethodList = APIUtil.apiGetFunctionAddress((FunctionProvider)ObjCRuntime.OBJC, "class_copyMethodList");
/*  142 */     public static final long class_conformsToProtocol = APIUtil.apiGetFunctionAddress((FunctionProvider)ObjCRuntime.OBJC, "class_conformsToProtocol");
/*  143 */     public static final long class_copyProtocolList = APIUtil.apiGetFunctionAddress((FunctionProvider)ObjCRuntime.OBJC, "class_copyProtocolList");
/*  144 */     public static final long class_getProperty = APIUtil.apiGetFunctionAddress((FunctionProvider)ObjCRuntime.OBJC, "class_getProperty");
/*  145 */     public static final long class_copyPropertyList = APIUtil.apiGetFunctionAddress((FunctionProvider)ObjCRuntime.OBJC, "class_copyPropertyList");
/*  146 */     public static final long class_getIvarLayout = APIUtil.apiGetFunctionAddress((FunctionProvider)ObjCRuntime.OBJC, "class_getIvarLayout");
/*  147 */     public static final long class_getWeakIvarLayout = APIUtil.apiGetFunctionAddress((FunctionProvider)ObjCRuntime.OBJC, "class_getWeakIvarLayout");
/*  148 */     public static final long class_addMethod = APIUtil.apiGetFunctionAddress((FunctionProvider)ObjCRuntime.OBJC, "class_addMethod");
/*  149 */     public static final long class_replaceMethod = APIUtil.apiGetFunctionAddress((FunctionProvider)ObjCRuntime.OBJC, "class_replaceMethod");
/*  150 */     public static final long class_addIvar = APIUtil.apiGetFunctionAddress((FunctionProvider)ObjCRuntime.OBJC, "class_addIvar");
/*  151 */     public static final long class_addProtocol = APIUtil.apiGetFunctionAddress((FunctionProvider)ObjCRuntime.OBJC, "class_addProtocol");
/*  152 */     public static final long class_addProperty = APIUtil.apiGetFunctionAddress((FunctionProvider)ObjCRuntime.OBJC, "class_addProperty");
/*  153 */     public static final long class_replaceProperty = APIUtil.apiGetFunctionAddress((FunctionProvider)ObjCRuntime.OBJC, "class_replaceProperty");
/*  154 */     public static final long class_setIvarLayout = APIUtil.apiGetFunctionAddress((FunctionProvider)ObjCRuntime.OBJC, "class_setIvarLayout");
/*  155 */     public static final long class_setWeakIvarLayout = APIUtil.apiGetFunctionAddress((FunctionProvider)ObjCRuntime.OBJC, "class_setWeakIvarLayout");
/*  156 */     public static final long class_createInstance = APIUtil.apiGetFunctionAddress((FunctionProvider)ObjCRuntime.OBJC, "class_createInstance");
/*  157 */     public static final long objc_constructInstance = APIUtil.apiGetFunctionAddress((FunctionProvider)ObjCRuntime.OBJC, "objc_constructInstance");
/*  158 */     public static final long objc_destructInstance = APIUtil.apiGetFunctionAddress((FunctionProvider)ObjCRuntime.OBJC, "objc_destructInstance");
/*  159 */     public static final long objc_allocateClassPair = APIUtil.apiGetFunctionAddress((FunctionProvider)ObjCRuntime.OBJC, "objc_allocateClassPair");
/*  160 */     public static final long objc_registerClassPair = APIUtil.apiGetFunctionAddress((FunctionProvider)ObjCRuntime.OBJC, "objc_registerClassPair");
/*  161 */     public static final long objc_disposeClassPair = APIUtil.apiGetFunctionAddress((FunctionProvider)ObjCRuntime.OBJC, "objc_disposeClassPair");
/*  162 */     public static final long method_getName = APIUtil.apiGetFunctionAddress((FunctionProvider)ObjCRuntime.OBJC, "method_getName");
/*  163 */     public static final long method_getImplementation = APIUtil.apiGetFunctionAddress((FunctionProvider)ObjCRuntime.OBJC, "method_getImplementation");
/*  164 */     public static final long method_getTypeEncoding = APIUtil.apiGetFunctionAddress((FunctionProvider)ObjCRuntime.OBJC, "method_getTypeEncoding");
/*  165 */     public static final long method_getNumberOfArguments = APIUtil.apiGetFunctionAddress((FunctionProvider)ObjCRuntime.OBJC, "method_getNumberOfArguments");
/*  166 */     public static final long method_copyReturnType = APIUtil.apiGetFunctionAddress((FunctionProvider)ObjCRuntime.OBJC, "method_copyReturnType");
/*  167 */     public static final long method_copyArgumentType = APIUtil.apiGetFunctionAddress((FunctionProvider)ObjCRuntime.OBJC, "method_copyArgumentType");
/*  168 */     public static final long method_getReturnType = APIUtil.apiGetFunctionAddress((FunctionProvider)ObjCRuntime.OBJC, "method_getReturnType");
/*  169 */     public static final long method_getArgumentType = APIUtil.apiGetFunctionAddress((FunctionProvider)ObjCRuntime.OBJC, "method_getArgumentType");
/*  170 */     public static final long method_setImplementation = APIUtil.apiGetFunctionAddress((FunctionProvider)ObjCRuntime.OBJC, "method_setImplementation");
/*  171 */     public static final long method_exchangeImplementations = APIUtil.apiGetFunctionAddress((FunctionProvider)ObjCRuntime.OBJC, "method_exchangeImplementations");
/*  172 */     public static final long ivar_getName = APIUtil.apiGetFunctionAddress((FunctionProvider)ObjCRuntime.OBJC, "ivar_getName");
/*  173 */     public static final long ivar_getTypeEncoding = APIUtil.apiGetFunctionAddress((FunctionProvider)ObjCRuntime.OBJC, "ivar_getTypeEncoding");
/*  174 */     public static final long ivar_getOffset = APIUtil.apiGetFunctionAddress((FunctionProvider)ObjCRuntime.OBJC, "ivar_getOffset");
/*  175 */     public static final long property_getName = APIUtil.apiGetFunctionAddress((FunctionProvider)ObjCRuntime.OBJC, "property_getName");
/*  176 */     public static final long property_getAttributes = APIUtil.apiGetFunctionAddress((FunctionProvider)ObjCRuntime.OBJC, "property_getAttributes");
/*  177 */     public static final long property_copyAttributeList = APIUtil.apiGetFunctionAddress((FunctionProvider)ObjCRuntime.OBJC, "property_copyAttributeList");
/*  178 */     public static final long property_copyAttributeValue = APIUtil.apiGetFunctionAddress((FunctionProvider)ObjCRuntime.OBJC, "property_copyAttributeValue");
/*  179 */     public static final long objc_getProtocol = APIUtil.apiGetFunctionAddress((FunctionProvider)ObjCRuntime.OBJC, "objc_getProtocol");
/*  180 */     public static final long objc_copyProtocolList = APIUtil.apiGetFunctionAddress((FunctionProvider)ObjCRuntime.OBJC, "objc_copyProtocolList");
/*  181 */     public static final long protocol_conformsToProtocol = APIUtil.apiGetFunctionAddress((FunctionProvider)ObjCRuntime.OBJC, "protocol_conformsToProtocol");
/*  182 */     public static final long protocol_isEqual = APIUtil.apiGetFunctionAddress((FunctionProvider)ObjCRuntime.OBJC, "protocol_isEqual");
/*  183 */     public static final long protocol_getName = APIUtil.apiGetFunctionAddress((FunctionProvider)ObjCRuntime.OBJC, "protocol_getName");
/*  184 */     public static final long protocol_getMethodDescription = APIUtil.apiGetFunctionAddress((FunctionProvider)ObjCRuntime.OBJC, "protocol_getMethodDescription");
/*  185 */     public static final long protocol_copyMethodDescriptionList = APIUtil.apiGetFunctionAddress((FunctionProvider)ObjCRuntime.OBJC, "protocol_copyMethodDescriptionList");
/*  186 */     public static final long protocol_getProperty = APIUtil.apiGetFunctionAddress((FunctionProvider)ObjCRuntime.OBJC, "protocol_getProperty");
/*  187 */     public static final long protocol_copyPropertyList = APIUtil.apiGetFunctionAddress((FunctionProvider)ObjCRuntime.OBJC, "protocol_copyPropertyList");
/*  188 */     public static final long protocol_copyProtocolList = APIUtil.apiGetFunctionAddress((FunctionProvider)ObjCRuntime.OBJC, "protocol_copyProtocolList");
/*  189 */     public static final long objc_allocateProtocol = APIUtil.apiGetFunctionAddress((FunctionProvider)ObjCRuntime.OBJC, "objc_allocateProtocol");
/*  190 */     public static final long objc_registerProtocol = APIUtil.apiGetFunctionAddress((FunctionProvider)ObjCRuntime.OBJC, "objc_registerProtocol");
/*  191 */     public static final long protocol_addMethodDescription = APIUtil.apiGetFunctionAddress((FunctionProvider)ObjCRuntime.OBJC, "protocol_addMethodDescription");
/*  192 */     public static final long protocol_addProtocol = APIUtil.apiGetFunctionAddress((FunctionProvider)ObjCRuntime.OBJC, "protocol_addProtocol");
/*  193 */     public static final long protocol_addProperty = APIUtil.apiGetFunctionAddress((FunctionProvider)ObjCRuntime.OBJC, "protocol_addProperty");
/*  194 */     public static final long objc_copyImageNames = APIUtil.apiGetFunctionAddress((FunctionProvider)ObjCRuntime.OBJC, "objc_copyImageNames");
/*  195 */     public static final long class_getImageName = APIUtil.apiGetFunctionAddress((FunctionProvider)ObjCRuntime.OBJC, "class_getImageName");
/*  196 */     public static final long objc_copyClassNamesForImage = APIUtil.apiGetFunctionAddress((FunctionProvider)ObjCRuntime.OBJC, "objc_copyClassNamesForImage");
/*  197 */     public static final long sel_getName = APIUtil.apiGetFunctionAddress((FunctionProvider)ObjCRuntime.OBJC, "sel_getName");
/*  198 */     public static final long sel_getUid = APIUtil.apiGetFunctionAddress((FunctionProvider)ObjCRuntime.OBJC, "sel_getUid");
/*  199 */     public static final long sel_registerName = APIUtil.apiGetFunctionAddress((FunctionProvider)ObjCRuntime.OBJC, "sel_registerName");
/*  200 */     public static final long sel_isEqual = APIUtil.apiGetFunctionAddress((FunctionProvider)ObjCRuntime.OBJC, "sel_isEqual");
/*  201 */     public static final long objc_enumerationMutation = APIUtil.apiGetFunctionAddress((FunctionProvider)ObjCRuntime.OBJC, "objc_enumerationMutation");
/*  202 */     public static final long objc_setEnumerationMutationHandler = APIUtil.apiGetFunctionAddress((FunctionProvider)ObjCRuntime.OBJC, "objc_setEnumerationMutationHandler");
/*  203 */     public static final long imp_implementationWithBlock = APIUtil.apiGetFunctionAddress((FunctionProvider)ObjCRuntime.OBJC, "imp_implementationWithBlock");
/*  204 */     public static final long imp_getBlock = APIUtil.apiGetFunctionAddress((FunctionProvider)ObjCRuntime.OBJC, "imp_getBlock");
/*  205 */     public static final long imp_removeBlock = APIUtil.apiGetFunctionAddress((FunctionProvider)ObjCRuntime.OBJC, "imp_removeBlock");
/*  206 */     public static final long objc_loadWeak = APIUtil.apiGetFunctionAddress((FunctionProvider)ObjCRuntime.OBJC, "objc_loadWeak");
/*  207 */     public static final long objc_storeWeak = APIUtil.apiGetFunctionAddress((FunctionProvider)ObjCRuntime.OBJC, "objc_storeWeak");
/*  208 */     public static final long objc_setAssociatedObject = APIUtil.apiGetFunctionAddress((FunctionProvider)ObjCRuntime.OBJC, "objc_setAssociatedObject");
/*  209 */     public static final long objc_getAssociatedObject = APIUtil.apiGetFunctionAddress((FunctionProvider)ObjCRuntime.OBJC, "objc_getAssociatedObject");
/*  210 */     public static final long objc_removeAssociatedObjects = APIUtil.apiGetFunctionAddress((FunctionProvider)ObjCRuntime.OBJC, "objc_removeAssociatedObjects");
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static SharedLibrary getLibrary() {
/*  216 */     return OBJC;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("id")
/*      */   public static long object_copy(@NativeType("id") long obj, @NativeType("size_t") long size) {
/*  231 */     long __functionAddress = Functions.object_copy;
/*  232 */     if (Checks.CHECKS) {
/*  233 */       Checks.check(obj);
/*      */     }
/*  235 */     return JNI.invokePPP(obj, size, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("id")
/*      */   public static long object_dispose(@NativeType("id") long obj) {
/*  249 */     long __functionAddress = Functions.object_dispose;
/*  250 */     if (Checks.CHECKS) {
/*  251 */       Checks.check(obj);
/*      */     }
/*  253 */     return JNI.invokePP(obj, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("Class")
/*      */   public static long object_getClass(@NativeType("id") long obj) {
/*  267 */     long __functionAddress = Functions.object_getClass;
/*  268 */     return JNI.invokePP(obj, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("Class")
/*      */   public static long object_setClass(@NativeType("id") long obj, @NativeType("Class") long cls) {
/*  283 */     long __functionAddress = Functions.object_setClass;
/*  284 */     if (Checks.CHECKS) {
/*  285 */       Checks.check(cls);
/*      */     }
/*  287 */     return JNI.invokePPP(obj, cls, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static long nobject_getClassName(long obj) {
/*  294 */     long __functionAddress = Functions.object_getClassName;
/*  295 */     return JNI.invokePP(obj, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @Nullable
/*      */   @NativeType("char const *")
/*      */   public static String object_getClassName(@NativeType("id") long obj) {
/*  308 */     long __result = nobject_getClassName(obj);
/*  309 */     return MemoryUtil.memUTF8Safe(__result);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("void *")
/*      */   public static long object_getIndexedIvars(@NativeType("id") long obj) {
/*  330 */     long __functionAddress = Functions.object_getIndexedIvars;
/*  331 */     if (Checks.CHECKS) {
/*  332 */       Checks.check(obj);
/*      */     }
/*  334 */     return JNI.invokePP(obj, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("id")
/*      */   public static long object_getIvar(@NativeType("id") long obj, @NativeType("Ivar") long ivar) {
/*  349 */     long __functionAddress = Functions.object_getIvar;
/*  350 */     if (Checks.CHECKS) {
/*  351 */       Checks.check(ivar);
/*      */     }
/*  353 */     return JNI.invokePPP(obj, ivar, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void object_setIvar(@NativeType("id") long obj, @NativeType("Ivar") long ivar, @NativeType("id") long value) {
/*  368 */     long __functionAddress = Functions.object_setIvar;
/*  369 */     if (Checks.CHECKS) {
/*  370 */       Checks.check(obj);
/*  371 */       Checks.check(ivar);
/*  372 */       Checks.check(value);
/*      */     } 
/*  374 */     JNI.invokePPPV(obj, ivar, value, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static long nobject_setInstanceVariable(long obj, long name, long value) {
/*  381 */     long __functionAddress = Functions.object_setInstanceVariable;
/*  382 */     if (Checks.CHECKS) {
/*  383 */       Checks.check(obj);
/*      */     }
/*  385 */     return JNI.invokePPPP(obj, name, value, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("Ivar")
/*      */   public static long object_setInstanceVariable(@NativeType("id") long obj, @NativeType("char const *") ByteBuffer name, @NativeType("void *") ByteBuffer value) {
/*  399 */     if (Checks.CHECKS) {
/*  400 */       Checks.checkNT1(name);
/*      */     }
/*  402 */     return nobject_setInstanceVariable(obj, MemoryUtil.memAddress(name), MemoryUtil.memAddress(value));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("Ivar")
/*      */   public static long object_setInstanceVariable(@NativeType("id") long obj, @NativeType("char const *") CharSequence name, @NativeType("void *") ByteBuffer value) {
/*  416 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*      */     try {
/*  418 */       stack.nUTF8(name, true);
/*  419 */       long nameEncoded = stack.getPointerAddress();
/*  420 */       return nobject_setInstanceVariable(obj, nameEncoded, MemoryUtil.memAddress(value));
/*      */     } finally {
/*  422 */       stack.setPointer(stackPointer);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static long nobject_getInstanceVariable(long obj, long name, long outValue) {
/*  430 */     long __functionAddress = Functions.object_getInstanceVariable;
/*  431 */     if (Checks.CHECKS) {
/*  432 */       Checks.check(obj);
/*      */     }
/*  434 */     return JNI.invokePPPP(obj, name, outValue, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("Ivar")
/*      */   public static long object_getInstanceVariable(@NativeType("id") long obj, @NativeType("char const *") ByteBuffer name, @NativeType("void **") PointerBuffer outValue) {
/*  448 */     if (Checks.CHECKS) {
/*  449 */       Checks.checkNT1(name);
/*  450 */       Checks.check((CustomBuffer)outValue, 1);
/*      */     } 
/*  452 */     return nobject_getInstanceVariable(obj, MemoryUtil.memAddress(name), MemoryUtil.memAddress((CustomBuffer)outValue));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("Ivar")
/*      */   public static long object_getInstanceVariable(@NativeType("id") long obj, @NativeType("char const *") CharSequence name, @NativeType("void **") PointerBuffer outValue) {
/*  466 */     if (Checks.CHECKS) {
/*  467 */       Checks.check((CustomBuffer)outValue, 1);
/*      */     }
/*  469 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*      */     try {
/*  471 */       stack.nUTF8(name, true);
/*  472 */       long nameEncoded = stack.getPointerAddress();
/*  473 */       return nobject_getInstanceVariable(obj, nameEncoded, MemoryUtil.memAddress((CustomBuffer)outValue));
/*      */     } finally {
/*  475 */       stack.setPointer(stackPointer);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static long nobjc_getClass(long name) {
/*  483 */     long __functionAddress = Functions.objc_getClass;
/*  484 */     return JNI.invokePP(name, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("Class")
/*      */   public static long objc_getClass(@NativeType("char const *") ByteBuffer name) {
/*  499 */     if (Checks.CHECKS) {
/*  500 */       Checks.checkNT1(name);
/*      */     }
/*  502 */     return nobjc_getClass(MemoryUtil.memAddress(name));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("Class")
/*      */   public static long objc_getClass(@NativeType("char const *") CharSequence name) {
/*  517 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*      */     try {
/*  519 */       stack.nUTF8(name, true);
/*  520 */       long nameEncoded = stack.getPointerAddress();
/*  521 */       return nobjc_getClass(nameEncoded);
/*      */     } finally {
/*  523 */       stack.setPointer(stackPointer);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static long nobjc_getMetaClass(long name) {
/*  531 */     long __functionAddress = Functions.objc_getMetaClass;
/*  532 */     return JNI.invokePP(name, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("Class")
/*      */   public static long objc_getMetaClass(@NativeType("char const *") ByteBuffer name) {
/*  548 */     if (Checks.CHECKS) {
/*  549 */       Checks.checkNT1(name);
/*      */     }
/*  551 */     return nobjc_getMetaClass(MemoryUtil.memAddress(name));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("Class")
/*      */   public static long objc_getMetaClass(@NativeType("char const *") CharSequence name) {
/*  567 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*      */     try {
/*  569 */       stack.nUTF8(name, true);
/*  570 */       long nameEncoded = stack.getPointerAddress();
/*  571 */       return nobjc_getMetaClass(nameEncoded);
/*      */     } finally {
/*  573 */       stack.setPointer(stackPointer);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static long nobjc_lookUpClass(long name) {
/*  581 */     long __functionAddress = Functions.objc_lookUpClass;
/*  582 */     return JNI.invokePP(name, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("Class")
/*      */   public static long objc_lookUpClass(@NativeType("char const *") ByteBuffer name) {
/*  597 */     if (Checks.CHECKS) {
/*  598 */       Checks.checkNT1(name);
/*      */     }
/*  600 */     return nobjc_lookUpClass(MemoryUtil.memAddress(name));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("Class")
/*      */   public static long objc_lookUpClass(@NativeType("char const *") CharSequence name) {
/*  615 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*      */     try {
/*  617 */       stack.nUTF8(name, true);
/*  618 */       long nameEncoded = stack.getPointerAddress();
/*  619 */       return nobjc_lookUpClass(nameEncoded);
/*      */     } finally {
/*  621 */       stack.setPointer(stackPointer);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static long nobjc_getRequiredClass(long name) {
/*  629 */     long __functionAddress = Functions.objc_getRequiredClass;
/*  630 */     return JNI.invokePP(name, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("Class")
/*      */   public static long objc_getRequiredClass(@NativeType("char const *") ByteBuffer name) {
/*  646 */     if (Checks.CHECKS) {
/*  647 */       Checks.checkNT1(name);
/*      */     }
/*  649 */     return nobjc_getRequiredClass(MemoryUtil.memAddress(name));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("Class")
/*      */   public static long objc_getRequiredClass(@NativeType("char const *") CharSequence name) {
/*  665 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*      */     try {
/*  667 */       stack.nUTF8(name, true);
/*  668 */       long nameEncoded = stack.getPointerAddress();
/*  669 */       return nobjc_getRequiredClass(nameEncoded);
/*      */     } finally {
/*  671 */       stack.setPointer(stackPointer);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static int nobjc_getClassList(long buffer, int bufferCount) {
/*  684 */     long __functionAddress = Functions.objc_getClassList;
/*  685 */     return JNI.invokePI(buffer, bufferCount, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static int objc_getClassList(@Nullable @NativeType("Class *") PointerBuffer buffer) {
/*  706 */     return nobjc_getClassList(MemoryUtil.memAddressSafe((Pointer)buffer), Checks.remainingSafe((CustomBuffer)buffer));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static long nobjc_copyClassList(long outCount) {
/*  717 */     long __functionAddress = Functions.objc_copyClassList;
/*  718 */     return JNI.invokePP(outCount, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @Nullable
/*      */   @NativeType("Class *")
/*      */   public static PointerBuffer objc_copyClassList() {
/*  729 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*  730 */     IntBuffer outCount = stack.callocInt(1);
/*      */     try {
/*  732 */       long __result = nobjc_copyClassList(MemoryUtil.memAddress(outCount));
/*  733 */       return MemoryUtil.memPointerBufferSafe(__result, outCount.get(0));
/*      */     } finally {
/*  735 */       stack.setPointer(stackPointer);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static long nclass_getName(long cls) {
/*  743 */     long __functionAddress = Functions.class_getName;
/*  744 */     return JNI.invokePP(cls, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @Nullable
/*      */   @NativeType("char const *")
/*      */   public static String class_getName(@NativeType("Class") long cls) {
/*  757 */     long __result = nclass_getName(cls);
/*  758 */     return MemoryUtil.memUTF8Safe(__result);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("BOOL")
/*      */   public static boolean class_isMetaClass(@NativeType("Class") long cls) {
/*  772 */     long __functionAddress = Functions.class_isMetaClass;
/*  773 */     return JNI.invokePZ(cls, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("Class")
/*      */   public static long class_getSuperclass(@NativeType("Class") long cls) {
/*  787 */     long __functionAddress = Functions.class_getSuperclass;
/*  788 */     return JNI.invokePP(cls, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static int class_getVersion(@NativeType("Class") long cls) {
/*  808 */     long __functionAddress = Functions.class_getVersion;
/*  809 */     if (Checks.CHECKS) {
/*  810 */       Checks.check(cls);
/*      */     }
/*  812 */     return JNI.invokePI(cls, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void class_setVersion(@NativeType("Class") long cls, int version) {
/*  831 */     long __functionAddress = Functions.class_setVersion;
/*  832 */     if (Checks.CHECKS) {
/*  833 */       Checks.check(cls);
/*      */     }
/*  835 */     JNI.invokePV(cls, version, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("size_t")
/*      */   public static long class_getInstanceSize(@NativeType("Class") long cls) {
/*  849 */     long __functionAddress = Functions.class_getInstanceSize;
/*  850 */     return JNI.invokePP(cls, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static long nclass_getInstanceVariable(long cls, long name) {
/*  857 */     long __functionAddress = Functions.class_getInstanceVariable;
/*  858 */     if (Checks.CHECKS) {
/*  859 */       Checks.check(cls);
/*      */     }
/*  861 */     return JNI.invokePPP(cls, name, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("Ivar")
/*      */   public static long class_getInstanceVariable(@NativeType("Class") long cls, @NativeType("char const *") ByteBuffer name) {
/*  874 */     if (Checks.CHECKS) {
/*  875 */       Checks.checkNT1(name);
/*      */     }
/*  877 */     return nclass_getInstanceVariable(cls, MemoryUtil.memAddress(name));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("Ivar")
/*      */   public static long class_getInstanceVariable(@NativeType("Class") long cls, @NativeType("char const *") CharSequence name) {
/*  890 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*      */     try {
/*  892 */       stack.nUTF8(name, true);
/*  893 */       long nameEncoded = stack.getPointerAddress();
/*  894 */       return nclass_getInstanceVariable(cls, nameEncoded);
/*      */     } finally {
/*  896 */       stack.setPointer(stackPointer);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static long nclass_getClassVariable(long cls, long name) {
/*  904 */     long __functionAddress = Functions.class_getClassVariable;
/*  905 */     if (Checks.CHECKS) {
/*  906 */       Checks.check(cls);
/*      */     }
/*  908 */     return JNI.invokePPP(cls, name, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("Ivar")
/*      */   public static long class_getClassVariable(@NativeType("Class") long cls, @NativeType("char const *") ByteBuffer name) {
/*  921 */     if (Checks.CHECKS) {
/*  922 */       Checks.checkNT1(name);
/*      */     }
/*  924 */     return nclass_getClassVariable(cls, MemoryUtil.memAddress(name));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("Ivar")
/*      */   public static long class_getClassVariable(@NativeType("Class") long cls, @NativeType("char const *") CharSequence name) {
/*  937 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*      */     try {
/*  939 */       stack.nUTF8(name, true);
/*  940 */       long nameEncoded = stack.getPointerAddress();
/*  941 */       return nclass_getClassVariable(cls, nameEncoded);
/*      */     } finally {
/*  943 */       stack.setPointer(stackPointer);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static long nclass_copyIvarList(long cls, long outCount) {
/*  955 */     long __functionAddress = Functions.class_copyIvarList;
/*  956 */     return JNI.invokePPP(cls, outCount, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @Nullable
/*      */   @NativeType("Ivar *")
/*      */   public static PointerBuffer class_copyIvarList(@NativeType("Class") long cls) {
/*  972 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*  973 */     IntBuffer outCount = stack.callocInt(1);
/*      */     try {
/*  975 */       long __result = nclass_copyIvarList(cls, MemoryUtil.memAddress(outCount));
/*  976 */       return MemoryUtil.memPointerBufferSafe(__result, outCount.get(0));
/*      */     } finally {
/*  978 */       stack.setPointer(stackPointer);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("Method")
/*      */   public static long class_getInstanceMethod(@NativeType("Class") long cls, @NativeType("SEL") long name) {
/*  997 */     long __functionAddress = Functions.class_getInstanceMethod;
/*  998 */     if (Checks.CHECKS) {
/*  999 */       Checks.check(cls);
/* 1000 */       Checks.check(name);
/*      */     } 
/* 1002 */     return JNI.invokePPP(cls, name, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("Method")
/*      */   public static long class_getClassMethod(@NativeType("Class") long cls, @NativeType("SEL") long name) {
/* 1020 */     long __functionAddress = Functions.class_getClassMethod;
/* 1021 */     if (Checks.CHECKS) {
/* 1022 */       Checks.check(cls);
/* 1023 */       Checks.check(name);
/*      */     } 
/* 1025 */     return JNI.invokePPP(cls, name, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("IMP")
/*      */   public static long class_getMethodImplementation(@NativeType("Class") long cls, @NativeType("SEL") long name) {
/* 1045 */     long __functionAddress = Functions.class_getMethodImplementation;
/* 1046 */     if (Checks.CHECKS) {
/* 1047 */       Checks.check(name);
/*      */     }
/* 1049 */     return JNI.invokePPP(cls, name, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("BOOL")
/*      */   public static boolean class_respondsToSelector(@NativeType("Class") long cls, @NativeType("SEL") long name) {
/* 1066 */     long __functionAddress = Functions.class_respondsToSelector;
/* 1067 */     if (Checks.CHECKS) {
/* 1068 */       Checks.check(cls);
/* 1069 */       Checks.check(name);
/*      */     } 
/* 1071 */     return JNI.invokePPZ(cls, name, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static long nclass_copyMethodList(long cls, long outCount) {
/* 1082 */     long __functionAddress = Functions.class_copyMethodList;
/* 1083 */     return JNI.invokePPP(cls, outCount, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @Nullable
/*      */   @NativeType("Method *")
/*      */   public static PointerBuffer class_copyMethodList(@NativeType("Class") long cls) {
/* 1099 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/* 1100 */     IntBuffer outCount = stack.callocInt(1);
/*      */     try {
/* 1102 */       long __result = nclass_copyMethodList(cls, MemoryUtil.memAddress(outCount));
/* 1103 */       return MemoryUtil.memPointerBufferSafe(__result, outCount.get(0));
/*      */     } finally {
/* 1105 */       stack.setPointer(stackPointer);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("BOOL")
/*      */   public static boolean class_conformsToProtocol(@NativeType("Class") long cls, @NativeType("Protocol *") long protocol) {
/* 1123 */     long __functionAddress = Functions.class_conformsToProtocol;
/* 1124 */     if (Checks.CHECKS) {
/* 1125 */       Checks.check(cls);
/* 1126 */       Checks.check(protocol);
/*      */     } 
/* 1128 */     return JNI.invokePPZ(cls, protocol, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static long nclass_copyProtocolList(long cls, long outCount) {
/* 1139 */     long __functionAddress = Functions.class_copyProtocolList;
/* 1140 */     return JNI.invokePPP(cls, outCount, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @Nullable
/*      */   @NativeType("Protocol **")
/*      */   public static PointerBuffer class_copyProtocolList(@NativeType("Class") long cls) {
/* 1156 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/* 1157 */     IntBuffer outCount = stack.callocInt(1);
/*      */     try {
/* 1159 */       long __result = nclass_copyProtocolList(cls, MemoryUtil.memAddress(outCount));
/* 1160 */       return MemoryUtil.memPointerBufferSafe(__result, outCount.get(0));
/*      */     } finally {
/* 1162 */       stack.setPointer(stackPointer);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static long nclass_getProperty(long cls, long name) {
/* 1170 */     long __functionAddress = Functions.class_getProperty;
/* 1171 */     return JNI.invokePPP(cls, name, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("objc_property_t")
/*      */   public static long class_getProperty(@NativeType("Class") long cls, @NativeType("char const *") ByteBuffer name) {
/* 1185 */     if (Checks.CHECKS) {
/* 1186 */       Checks.checkNT1(name);
/*      */     }
/* 1188 */     return nclass_getProperty(cls, MemoryUtil.memAddress(name));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("objc_property_t")
/*      */   public static long class_getProperty(@NativeType("Class") long cls, @NativeType("char const *") CharSequence name) {
/* 1202 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*      */     try {
/* 1204 */       stack.nUTF8(name, true);
/* 1205 */       long nameEncoded = stack.getPointerAddress();
/* 1206 */       return nclass_getProperty(cls, nameEncoded);
/*      */     } finally {
/* 1208 */       stack.setPointer(stackPointer);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static long nclass_copyPropertyList(long cls, long outCount) {
/* 1220 */     long __functionAddress = Functions.class_copyPropertyList;
/* 1221 */     return JNI.invokePPP(cls, outCount, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @Nullable
/*      */   @NativeType("objc_property_t *")
/*      */   public static PointerBuffer class_copyPropertyList(@NativeType("Class") long cls) {
/* 1237 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/* 1238 */     IntBuffer outCount = stack.callocInt(1);
/*      */     try {
/* 1240 */       long __result = nclass_copyPropertyList(cls, MemoryUtil.memAddress(outCount));
/* 1241 */       return MemoryUtil.memPointerBufferSafe(__result, outCount.get(0));
/*      */     } finally {
/* 1243 */       stack.setPointer(stackPointer);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static long nclass_getIvarLayout(long cls) {
/* 1251 */     long __functionAddress = Functions.class_getIvarLayout;
/* 1252 */     if (Checks.CHECKS) {
/* 1253 */       Checks.check(cls);
/*      */     }
/* 1255 */     return JNI.invokePP(cls, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @Nullable
/*      */   @NativeType("uint8_t const *")
/*      */   public static String class_getIvarLayout(@NativeType("Class") long cls) {
/* 1268 */     long __result = nclass_getIvarLayout(cls);
/* 1269 */     return MemoryUtil.memASCIISafe(__result);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static long nclass_getWeakIvarLayout(long cls) {
/* 1276 */     long __functionAddress = Functions.class_getWeakIvarLayout;
/* 1277 */     if (Checks.CHECKS) {
/* 1278 */       Checks.check(cls);
/*      */     }
/* 1280 */     return JNI.invokePP(cls, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @Nullable
/*      */   @NativeType("uint8_t const *")
/*      */   public static String class_getWeakIvarLayout(@NativeType("Class") long cls) {
/* 1293 */     long __result = nclass_getWeakIvarLayout(cls);
/* 1294 */     return MemoryUtil.memASCIISafe(__result);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean nclass_addMethod(long cls, long name, long imp, long types) {
/* 1301 */     long __functionAddress = Functions.class_addMethod;
/* 1302 */     if (Checks.CHECKS) {
/* 1303 */       Checks.check(cls);
/* 1304 */       Checks.check(name);
/* 1305 */       Checks.check(imp);
/*      */     } 
/* 1307 */     return JNI.invokePPPPZ(cls, name, imp, types, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("BOOL")
/*      */   public static boolean class_addMethod(@NativeType("Class") long cls, @NativeType("SEL") long name, @NativeType("IMP") long imp, @NativeType("char const *") ByteBuffer types) {
/* 1343 */     if (Checks.CHECKS) {
/* 1344 */       Checks.checkNT1(types);
/*      */     }
/* 1346 */     return nclass_addMethod(cls, name, imp, MemoryUtil.memAddress(types));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("BOOL")
/*      */   public static boolean class_addMethod(@NativeType("Class") long cls, @NativeType("SEL") long name, @NativeType("IMP") long imp, @NativeType("char const *") CharSequence types) {
/* 1382 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*      */     try {
/* 1384 */       stack.nUTF8(types, true);
/* 1385 */       long typesEncoded = stack.getPointerAddress();
/* 1386 */       return nclass_addMethod(cls, name, imp, typesEncoded);
/*      */     } finally {
/* 1388 */       stack.setPointer(stackPointer);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static long nclass_replaceMethod(long cls, long name, long imp, long types) {
/* 1396 */     long __functionAddress = Functions.class_replaceMethod;
/* 1397 */     if (Checks.CHECKS) {
/* 1398 */       Checks.check(cls);
/* 1399 */       Checks.check(name);
/* 1400 */       Checks.check(imp);
/*      */     } 
/* 1402 */     return JNI.invokePPPPP(cls, name, imp, types, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("IMP")
/*      */   public static long class_replaceMethod(@NativeType("Class") long cls, @NativeType("SEL") long name, @NativeType("IMP") long imp, @NativeType("char const *") ByteBuffer types) {
/* 1430 */     if (Checks.CHECKS) {
/* 1431 */       Checks.checkNT1(types);
/*      */     }
/* 1433 */     return nclass_replaceMethod(cls, name, imp, MemoryUtil.memAddress(types));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("IMP")
/*      */   public static long class_replaceMethod(@NativeType("Class") long cls, @NativeType("SEL") long name, @NativeType("IMP") long imp, @NativeType("char const *") CharSequence types) {
/* 1461 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*      */     try {
/* 1463 */       stack.nUTF8(types, true);
/* 1464 */       long typesEncoded = stack.getPointerAddress();
/* 1465 */       return nclass_replaceMethod(cls, name, imp, typesEncoded);
/*      */     } finally {
/* 1467 */       stack.setPointer(stackPointer);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean nclass_addIvar(long cls, long name, long size, byte alignment, long types) {
/* 1475 */     long __functionAddress = Functions.class_addIvar;
/* 1476 */     if (Checks.CHECKS) {
/* 1477 */       Checks.check(cls);
/*      */     }
/* 1479 */     return JNI.invokePPPPZ(cls, name, size, alignment, types, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("BOOL")
/*      */   public static boolean class_addIvar(@NativeType("Class") long cls, @NativeType("char const *") ByteBuffer name, @NativeType("size_t") long size, @NativeType("uint8_t") byte alignment, @NativeType("char const *") ByteBuffer types) {
/* 1497 */     if (Checks.CHECKS) {
/* 1498 */       Checks.checkNT1(name);
/* 1499 */       Checks.checkNT1(types);
/*      */     } 
/* 1501 */     return nclass_addIvar(cls, MemoryUtil.memAddress(name), size, alignment, MemoryUtil.memAddress(types));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("BOOL")
/*      */   public static boolean class_addIvar(@NativeType("Class") long cls, @NativeType("char const *") CharSequence name, @NativeType("size_t") long size, @NativeType("uint8_t") byte alignment, @NativeType("char const *") CharSequence types) {
/* 1519 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*      */     try {
/* 1521 */       stack.nUTF8(name, true);
/* 1522 */       long nameEncoded = stack.getPointerAddress();
/* 1523 */       stack.nUTF8(types, true);
/* 1524 */       long typesEncoded = stack.getPointerAddress();
/* 1525 */       return nclass_addIvar(cls, nameEncoded, size, alignment, typesEncoded);
/*      */     } finally {
/* 1527 */       stack.setPointer(stackPointer);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("BOOL")
/*      */   public static boolean class_addProtocol(@NativeType("Class") long cls, @NativeType("Protocol *") long protocol) {
/* 1543 */     long __functionAddress = Functions.class_addProtocol;
/* 1544 */     if (Checks.CHECKS) {
/* 1545 */       Checks.check(cls);
/* 1546 */       Checks.check(protocol);
/*      */     } 
/* 1548 */     return JNI.invokePPZ(cls, protocol, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean nclass_addProperty(long cls, long name, long attributes, int attributeCount) {
/* 1559 */     long __functionAddress = Functions.class_addProperty;
/* 1560 */     if (Checks.CHECKS) {
/* 1561 */       Checks.check(cls);
/* 1562 */       ObjCPropertyAttribute.validate(attributes, attributeCount);
/*      */     } 
/* 1564 */     return JNI.invokePPPZ(cls, name, attributes, attributeCount, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("BOOL")
/*      */   public static boolean class_addProperty(@NativeType("Class") long cls, @NativeType("char const *") ByteBuffer name, @NativeType("objc_property_attribute_t const *") ObjCPropertyAttribute.Buffer attributes) {
/* 1578 */     if (Checks.CHECKS) {
/* 1579 */       Checks.checkNT1(name);
/*      */     }
/* 1581 */     return nclass_addProperty(cls, MemoryUtil.memAddress(name), attributes.address(), attributes.remaining());
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("BOOL")
/*      */   public static boolean class_addProperty(@NativeType("Class") long cls, @NativeType("char const *") CharSequence name, @NativeType("objc_property_attribute_t const *") ObjCPropertyAttribute.Buffer attributes) {
/* 1595 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*      */     try {
/* 1597 */       stack.nUTF8(name, true);
/* 1598 */       long nameEncoded = stack.getPointerAddress();
/* 1599 */       return nclass_addProperty(cls, nameEncoded, attributes.address(), attributes.remaining());
/*      */     } finally {
/* 1601 */       stack.setPointer(stackPointer);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void nclass_replaceProperty(long cls, long name, long attributes, int attributeCount) {
/* 1613 */     long __functionAddress = Functions.class_replaceProperty;
/* 1614 */     if (Checks.CHECKS) {
/* 1615 */       Checks.check(cls);
/* 1616 */       ObjCPropertyAttribute.validate(attributes, attributeCount);
/*      */     } 
/* 1618 */     JNI.invokePPPV(cls, name, attributes, attributeCount, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void class_replaceProperty(@NativeType("Class") long cls, @NativeType("char const *") ByteBuffer name, @NativeType("objc_property_attribute_t const *") ObjCPropertyAttribute.Buffer attributes) {
/* 1629 */     if (Checks.CHECKS) {
/* 1630 */       Checks.checkNT1(name);
/*      */     }
/* 1632 */     nclass_replaceProperty(cls, MemoryUtil.memAddress(name), attributes.address(), attributes.remaining());
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void class_replaceProperty(@NativeType("Class") long cls, @NativeType("char const *") CharSequence name, @NativeType("objc_property_attribute_t const *") ObjCPropertyAttribute.Buffer attributes) {
/* 1643 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*      */     try {
/* 1645 */       stack.nUTF8(name, true);
/* 1646 */       long nameEncoded = stack.getPointerAddress();
/* 1647 */       nclass_replaceProperty(cls, nameEncoded, attributes.address(), attributes.remaining());
/*      */     } finally {
/* 1649 */       stack.setPointer(stackPointer);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void nclass_setIvarLayout(long cls, long layout) {
/* 1657 */     long __functionAddress = Functions.class_setIvarLayout;
/* 1658 */     if (Checks.CHECKS) {
/* 1659 */       Checks.check(cls);
/*      */     }
/* 1661 */     JNI.invokePPV(cls, layout, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void class_setIvarLayout(@NativeType("Class") long cls, @NativeType("uint8_t const *") ByteBuffer layout) {
/* 1671 */     if (Checks.CHECKS) {
/* 1672 */       Checks.checkNT1(layout);
/*      */     }
/* 1674 */     nclass_setIvarLayout(cls, MemoryUtil.memAddress(layout));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void class_setIvarLayout(@NativeType("Class") long cls, @NativeType("uint8_t const *") CharSequence layout) {
/* 1684 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*      */     try {
/* 1686 */       stack.nASCII(layout, true);
/* 1687 */       long layoutEncoded = stack.getPointerAddress();
/* 1688 */       nclass_setIvarLayout(cls, layoutEncoded);
/*      */     } finally {
/* 1690 */       stack.setPointer(stackPointer);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void nclass_setWeakIvarLayout(long cls, long layout) {
/* 1698 */     long __functionAddress = Functions.class_setWeakIvarLayout;
/* 1699 */     if (Checks.CHECKS) {
/* 1700 */       Checks.check(cls);
/*      */     }
/* 1702 */     JNI.invokePPV(cls, layout, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void class_setWeakIvarLayout(@NativeType("Class") long cls, @NativeType("uint8_t const *") ByteBuffer layout) {
/* 1712 */     if (Checks.CHECKS) {
/* 1713 */       Checks.checkNT1(layout);
/*      */     }
/* 1715 */     nclass_setWeakIvarLayout(cls, MemoryUtil.memAddress(layout));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void class_setWeakIvarLayout(@NativeType("Class") long cls, @NativeType("uint8_t const *") CharSequence layout) {
/* 1725 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*      */     try {
/* 1727 */       stack.nASCII(layout, true);
/* 1728 */       long layoutEncoded = stack.getPointerAddress();
/* 1729 */       nclass_setWeakIvarLayout(cls, layoutEncoded);
/*      */     } finally {
/* 1731 */       stack.setPointer(stackPointer);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("id")
/*      */   public static long class_createInstance(@NativeType("Class") long cls, @NativeType("size_t") long extraBytes) {
/* 1748 */     long __functionAddress = Functions.class_createInstance;
/* 1749 */     if (Checks.CHECKS) {
/* 1750 */       Checks.check(cls);
/*      */     }
/* 1752 */     return JNI.invokePPP(cls, extraBytes, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static long nobjc_constructInstance(long cls, long bytes) {
/* 1759 */     long __functionAddress = Functions.objc_constructInstance;
/* 1760 */     return JNI.invokePPP(cls, bytes, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("id")
/*      */   public static long objc_constructInstance(@NativeType("Class") long cls, @Nullable @NativeType("void *") ByteBuffer bytes) {
/* 1774 */     if (Checks.CHECKS && 
/* 1775 */       Checks.DEBUG) {
/* 1776 */       Checks.checkSafe(bytes, class_getInstanceSize(cls));
/*      */     }
/*      */     
/* 1779 */     return nobjc_constructInstance(cls, MemoryUtil.memAddressSafe(bytes));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("void *")
/*      */   public static long objc_destructInstance(@NativeType("id") long obj) {
/* 1798 */     long __functionAddress = Functions.objc_destructInstance;
/* 1799 */     if (Checks.CHECKS) {
/* 1800 */       Checks.check(obj);
/*      */     }
/* 1802 */     return JNI.invokePP(obj, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static long nobjc_allocateClassPair(long superclass, long name, long extraBytes) {
/* 1809 */     long __functionAddress = Functions.objc_allocateClassPair;
/* 1810 */     return JNI.invokePPPP(superclass, name, extraBytes, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("Class")
/*      */   public static long objc_allocateClassPair(@NativeType("Class") long superclass, @NativeType("char const *") ByteBuffer name, @NativeType("size_t") long extraBytes) {
/* 1831 */     if (Checks.CHECKS) {
/* 1832 */       Checks.checkNT1(name);
/*      */     }
/* 1834 */     return nobjc_allocateClassPair(superclass, MemoryUtil.memAddress(name), extraBytes);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("Class")
/*      */   public static long objc_allocateClassPair(@NativeType("Class") long superclass, @NativeType("char const *") CharSequence name, @NativeType("size_t") long extraBytes) {
/* 1855 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*      */     try {
/* 1857 */       stack.nUTF8(name, true);
/* 1858 */       long nameEncoded = stack.getPointerAddress();
/* 1859 */       return nobjc_allocateClassPair(superclass, nameEncoded, extraBytes);
/*      */     } finally {
/* 1861 */       stack.setPointer(stackPointer);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void objc_registerClassPair(@NativeType("Class") long cls) {
/* 1873 */     long __functionAddress = Functions.objc_registerClassPair;
/* 1874 */     if (Checks.CHECKS) {
/* 1875 */       Checks.check(cls);
/*      */     }
/* 1877 */     JNI.invokePV(cls, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void objc_disposeClassPair(@NativeType("Class") long cls) {
/* 1890 */     long __functionAddress = Functions.objc_disposeClassPair;
/* 1891 */     if (Checks.CHECKS) {
/* 1892 */       Checks.check(cls);
/*      */     }
/* 1894 */     JNI.invokePV(cls, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("SEL")
/*      */   public static long method_getName(@NativeType("Method") long m) {
/* 1910 */     long __functionAddress = Functions.method_getName;
/* 1911 */     if (Checks.CHECKS) {
/* 1912 */       Checks.check(m);
/*      */     }
/* 1914 */     return JNI.invokePP(m, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("IMP")
/*      */   public static long method_getImplementation(@NativeType("Method") long m) {
/* 1928 */     long __functionAddress = Functions.method_getImplementation;
/* 1929 */     if (Checks.CHECKS) {
/* 1930 */       Checks.check(m);
/*      */     }
/* 1932 */     return JNI.invokePP(m, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static long nmethod_getTypeEncoding(long m) {
/* 1939 */     long __functionAddress = Functions.method_getTypeEncoding;
/* 1940 */     if (Checks.CHECKS) {
/* 1941 */       Checks.check(m);
/*      */     }
/* 1943 */     return JNI.invokePP(m, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @Nullable
/*      */   @NativeType("char const *")
/*      */   public static String method_getTypeEncoding(@NativeType("Method") long m) {
/* 1956 */     long __result = nmethod_getTypeEncoding(m);
/* 1957 */     return MemoryUtil.memUTF8Safe(__result);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("unsigned int")
/*      */   public static int method_getNumberOfArguments(@NativeType("Method") long m) {
/* 1971 */     long __functionAddress = Functions.method_getNumberOfArguments;
/* 1972 */     if (Checks.CHECKS) {
/* 1973 */       Checks.check(m);
/*      */     }
/* 1975 */     return JNI.invokePI(m, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static long nmethod_copyReturnType(long m) {
/* 1982 */     long __functionAddress = Functions.method_copyReturnType;
/* 1983 */     if (Checks.CHECKS) {
/* 1984 */       Checks.check(m);
/*      */     }
/* 1986 */     return JNI.invokePP(m, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @Nullable
/*      */   @NativeType("char *")
/*      */   public static String method_copyReturnType(@NativeType("Method") long m) {
/* 1999 */     long __result = nmethod_copyReturnType(m);
/* 2000 */     return MemoryUtil.memUTF8Safe(__result);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static long nmethod_copyArgumentType(long m, int index) {
/* 2007 */     long __functionAddress = Functions.method_copyArgumentType;
/* 2008 */     if (Checks.CHECKS) {
/* 2009 */       Checks.check(m);
/*      */     }
/* 2011 */     return JNI.invokePP(m, index, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @Nullable
/*      */   @NativeType("char *")
/*      */   public static String method_copyArgumentType(@NativeType("Method") long m, @NativeType("unsigned int") int index) {
/* 2026 */     long __result = nmethod_copyArgumentType(m, index);
/* 2027 */     return MemoryUtil.memUTF8Safe(__result);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void nmethod_getReturnType(long m, long dst, long dst_len) {
/* 2038 */     long __functionAddress = Functions.method_getReturnType;
/* 2039 */     if (Checks.CHECKS) {
/* 2040 */       Checks.check(m);
/*      */     }
/* 2042 */     JNI.invokePPPV(m, dst, dst_len, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void method_getReturnType(@NativeType("Method") long m, @NativeType("char *") ByteBuffer dst) {
/* 2054 */     nmethod_getReturnType(m, MemoryUtil.memAddress(dst), dst.remaining());
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("void")
/*      */   public static String method_getReturnType(@NativeType("Method") long m, @NativeType("size_t") long dst_len) {
/* 2067 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*      */     try {
/* 2069 */       ByteBuffer dst = stack.malloc((int)dst_len);
/* 2070 */       nmethod_getReturnType(m, MemoryUtil.memAddress(dst), dst_len);
/* 2071 */       return MemoryUtil.memUTF8(MemoryUtil.memByteBufferNT1(MemoryUtil.memAddress(dst), (int)dst_len));
/*      */     } finally {
/* 2073 */       stack.setPointer(stackPointer);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void nmethod_getArgumentType(long m, int index, long dst, long dst_len) {
/* 2085 */     long __functionAddress = Functions.method_getArgumentType;
/* 2086 */     if (Checks.CHECKS) {
/* 2087 */       Checks.check(m);
/*      */     }
/* 2089 */     JNI.invokePPPV(m, index, dst, dst_len, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void method_getArgumentType(@NativeType("Method") long m, @NativeType("unsigned int") int index, @NativeType("char *") ByteBuffer dst) {
/* 2103 */     nmethod_getArgumentType(m, index, MemoryUtil.memAddress(dst), dst.remaining());
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("void")
/*      */   public static String method_getArgumentType(@NativeType("Method") long m, @NativeType("unsigned int") int index, @NativeType("size_t") long dst_len) {
/* 2118 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*      */     try {
/* 2120 */       ByteBuffer dst = stack.malloc((int)dst_len);
/* 2121 */       nmethod_getArgumentType(m, index, MemoryUtil.memAddress(dst), dst_len);
/* 2122 */       return MemoryUtil.memUTF8(MemoryUtil.memByteBufferNT1(MemoryUtil.memAddress(dst), (int)dst_len));
/*      */     } finally {
/* 2124 */       stack.setPointer(stackPointer);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("IMP")
/*      */   public static long method_setImplementation(@NativeType("Method") long m, @NativeType("IMP") long imp) {
/* 2140 */     long __functionAddress = Functions.method_setImplementation;
/* 2141 */     if (Checks.CHECKS) {
/* 2142 */       Checks.check(m);
/* 2143 */       Checks.check(imp);
/*      */     } 
/* 2145 */     return JNI.invokePPP(m, imp, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void method_exchangeImplementations(@NativeType("Method") long m1, @NativeType("Method") long m2) {
/* 2157 */     long __functionAddress = Functions.method_exchangeImplementations;
/* 2158 */     if (Checks.CHECKS) {
/* 2159 */       Checks.check(m1);
/* 2160 */       Checks.check(m2);
/*      */     } 
/* 2162 */     JNI.invokePPV(m1, m2, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static long nivar_getName(long v) {
/* 2169 */     long __functionAddress = Functions.ivar_getName;
/* 2170 */     if (Checks.CHECKS) {
/* 2171 */       Checks.check(v);
/*      */     }
/* 2173 */     return JNI.invokePP(v, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @Nullable
/*      */   @NativeType("char const *")
/*      */   public static String ivar_getName(@NativeType("Ivar") long v) {
/* 2186 */     long __result = nivar_getName(v);
/* 2187 */     return MemoryUtil.memUTF8Safe(__result);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static long nivar_getTypeEncoding(long v) {
/* 2194 */     long __functionAddress = Functions.ivar_getTypeEncoding;
/* 2195 */     if (Checks.CHECKS) {
/* 2196 */       Checks.check(v);
/*      */     }
/* 2198 */     return JNI.invokePP(v, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @Nullable
/*      */   @NativeType("char const *")
/*      */   public static String ivar_getTypeEncoding(@NativeType("Ivar") long v) {
/* 2211 */     long __result = nivar_getTypeEncoding(v);
/* 2212 */     return MemoryUtil.memUTF8Safe(__result);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("ptrdiff_t")
/*      */   public static long ivar_getOffset(@NativeType("Ivar") long v) {
/* 2229 */     long __functionAddress = Functions.ivar_getOffset;
/* 2230 */     if (Checks.CHECKS) {
/* 2231 */       Checks.check(v);
/*      */     }
/* 2233 */     return JNI.invokePP(v, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static long nproperty_getName(long property) {
/* 2240 */     long __functionAddress = Functions.property_getName;
/* 2241 */     if (Checks.CHECKS) {
/* 2242 */       Checks.check(property);
/*      */     }
/* 2244 */     return JNI.invokePP(property, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @Nullable
/*      */   @NativeType("char const *")
/*      */   public static String property_getName(@NativeType("objc_property_t") long property) {
/* 2257 */     long __result = nproperty_getName(property);
/* 2258 */     return MemoryUtil.memUTF8Safe(__result);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static long nproperty_getAttributes(long property) {
/* 2265 */     long __functionAddress = Functions.property_getAttributes;
/* 2266 */     if (Checks.CHECKS) {
/* 2267 */       Checks.check(property);
/*      */     }
/* 2269 */     return JNI.invokePP(property, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @Nullable
/*      */   @NativeType("char const *")
/*      */   public static String property_getAttributes(@NativeType("objc_property_t") long property) {
/* 2282 */     long __result = nproperty_getAttributes(property);
/* 2283 */     return MemoryUtil.memUTF8Safe(__result);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static long nproperty_copyAttributeList(long property, long outCount) {
/* 2294 */     long __functionAddress = Functions.property_copyAttributeList;
/* 2295 */     if (Checks.CHECKS) {
/* 2296 */       Checks.check(property);
/*      */     }
/* 2298 */     return JNI.invokePPP(property, outCount, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @Nullable
/*      */   @NativeType("objc_property_attribute_t *")
/*      */   public static ObjCPropertyAttribute.Buffer property_copyAttributeList(@NativeType("objc_property_t") long property) {
/* 2311 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/* 2312 */     IntBuffer outCount = stack.callocInt(1);
/*      */     try {
/* 2314 */       long __result = nproperty_copyAttributeList(property, MemoryUtil.memAddress(outCount));
/* 2315 */       return ObjCPropertyAttribute.createSafe(__result, outCount.get(0));
/*      */     } finally {
/* 2317 */       stack.setPointer(stackPointer);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static long nproperty_copyAttributeValue(long property, long attributeName) {
/* 2325 */     long __functionAddress = Functions.property_copyAttributeValue;
/* 2326 */     if (Checks.CHECKS) {
/* 2327 */       Checks.check(property);
/*      */     }
/* 2329 */     return JNI.invokePPP(property, attributeName, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @Nullable
/*      */   @NativeType("char *")
/*      */   public static String property_copyAttributeValue(@NativeType("objc_property_t") long property, @NativeType("char const *") ByteBuffer attributeName) {
/* 2344 */     if (Checks.CHECKS) {
/* 2345 */       Checks.checkNT1(attributeName);
/*      */     }
/* 2347 */     long __result = nproperty_copyAttributeValue(property, MemoryUtil.memAddress(attributeName));
/* 2348 */     return MemoryUtil.memUTF8Safe(__result);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @Nullable
/*      */   @NativeType("char *")
/*      */   public static String property_copyAttributeValue(@NativeType("objc_property_t") long property, @NativeType("char const *") CharSequence attributeName) {
/* 2363 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*      */     try {
/* 2365 */       stack.nUTF8(attributeName, true);
/* 2366 */       long attributeNameEncoded = stack.getPointerAddress();
/* 2367 */       long __result = nproperty_copyAttributeValue(property, attributeNameEncoded);
/* 2368 */       return MemoryUtil.memUTF8Safe(__result);
/*      */     } finally {
/* 2370 */       stack.setPointer(stackPointer);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static long nobjc_getProtocol(long name) {
/* 2378 */     long __functionAddress = Functions.objc_getProtocol;
/* 2379 */     return JNI.invokePP(name, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("Protocol *")
/*      */   public static long objc_getProtocol(@NativeType("char const *") ByteBuffer name) {
/* 2393 */     if (Checks.CHECKS) {
/* 2394 */       Checks.checkNT1(name);
/*      */     }
/* 2396 */     return nobjc_getProtocol(MemoryUtil.memAddress(name));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("Protocol *")
/*      */   public static long objc_getProtocol(@NativeType("char const *") CharSequence name) {
/* 2410 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*      */     try {
/* 2412 */       stack.nUTF8(name, true);
/* 2413 */       long nameEncoded = stack.getPointerAddress();
/* 2414 */       return nobjc_getProtocol(nameEncoded);
/*      */     } finally {
/* 2416 */       stack.setPointer(stackPointer);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static long nobjc_copyProtocolList(long outCount) {
/* 2428 */     long __functionAddress = Functions.objc_copyProtocolList;
/* 2429 */     return JNI.invokePP(outCount, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @Nullable
/*      */   @NativeType("Protocol **")
/*      */   public static PointerBuffer objc_copyProtocolList() {
/* 2441 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/* 2442 */     IntBuffer outCount = stack.callocInt(1);
/*      */     try {
/* 2444 */       long __result = nobjc_copyProtocolList(MemoryUtil.memAddress(outCount));
/* 2445 */       return MemoryUtil.memPointerBufferSafe(__result, outCount.get(0));
/*      */     } finally {
/* 2447 */       stack.setPointer(stackPointer);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("BOOL")
/*      */   public static boolean protocol_conformsToProtocol(@NativeType("Protocol *") long proto, @NativeType("Protocol *") long other) {
/* 2471 */     long __functionAddress = Functions.protocol_conformsToProtocol;
/* 2472 */     if (Checks.CHECKS) {
/* 2473 */       Checks.check(proto);
/* 2474 */       Checks.check(other);
/*      */     } 
/* 2476 */     return JNI.invokePPZ(proto, other, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("BOOL")
/*      */   public static boolean protocol_isEqual(@NativeType("Protocol *") long proto, @NativeType("Protocol *") long other) {
/* 2491 */     long __functionAddress = Functions.protocol_isEqual;
/* 2492 */     if (Checks.CHECKS) {
/* 2493 */       Checks.check(proto);
/* 2494 */       Checks.check(other);
/*      */     } 
/* 2496 */     return JNI.invokePPZ(proto, other, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static long nprotocol_getName(long p) {
/* 2503 */     long __functionAddress = Functions.protocol_getName;
/* 2504 */     if (Checks.CHECKS) {
/* 2505 */       Checks.check(p);
/*      */     }
/* 2507 */     return JNI.invokePP(p, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @Nullable
/*      */   @NativeType("char const *")
/*      */   public static String protocol_getName(@NativeType("Protocol *") long p) {
/* 2520 */     long __result = nprotocol_getName(p);
/* 2521 */     return MemoryUtil.memUTF8Safe(__result);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void nprotocol_getMethodDescription(long p, long aSel, boolean isRequiredMethod, boolean isInstanceMethod, long __result) {
/* 2531 */     long __functionAddress = Functions.protocol_getMethodDescription;
/* 2532 */     if (Checks.CHECKS) {
/* 2533 */       Checks.check(p);
/* 2534 */       Checks.check(aSel);
/*      */     } 
/* 2536 */     nprotocol_getMethodDescription(p, aSel, isRequiredMethod, isInstanceMethod, __functionAddress, __result);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("struct objc_method_description")
/*      */   public static ObjCMethodDescription protocol_getMethodDescription(@NativeType("Protocol *") long p, @NativeType("SEL") long aSel, @NativeType("BOOL") boolean isRequiredMethod, @NativeType("BOOL") boolean isInstanceMethod, @NativeType("struct objc_method_description") ObjCMethodDescription __result) {
/* 2553 */     nprotocol_getMethodDescription(p, aSel, isRequiredMethod, isInstanceMethod, __result.address());
/* 2554 */     return __result;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static long nprotocol_copyMethodDescriptionList(long p, boolean isRequiredMethod, boolean isInstanceMethod, long outCount) {
/* 2565 */     long __functionAddress = Functions.protocol_copyMethodDescriptionList;
/* 2566 */     if (Checks.CHECKS) {
/* 2567 */       Checks.check(p);
/*      */     }
/* 2569 */     return JNI.invokePPP(p, isRequiredMethod, isInstanceMethod, outCount, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @Nullable
/*      */   @NativeType("struct objc_method_description *")
/*      */   public static ObjCMethodDescription.Buffer protocol_copyMethodDescriptionList(@NativeType("Protocol *") long p, @NativeType("BOOL") boolean isRequiredMethod, @NativeType("BOOL") boolean isInstanceMethod) {
/* 2589 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/* 2590 */     IntBuffer outCount = stack.callocInt(1);
/*      */     try {
/* 2592 */       long __result = nprotocol_copyMethodDescriptionList(p, isRequiredMethod, isInstanceMethod, MemoryUtil.memAddress(outCount));
/* 2593 */       return ObjCMethodDescription.createSafe(__result, outCount.get(0));
/*      */     } finally {
/* 2595 */       stack.setPointer(stackPointer);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static long nprotocol_getProperty(long proto, long name, boolean isRequiredProperty, boolean isInstanceProperty) {
/* 2603 */     long __functionAddress = Functions.protocol_getProperty;
/* 2604 */     if (Checks.CHECKS) {
/* 2605 */       Checks.check(proto);
/*      */     }
/* 2607 */     return JNI.invokePPP(proto, name, isRequiredProperty, isInstanceProperty, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("objc_property_t")
/*      */   public static long protocol_getProperty(@NativeType("Protocol *") long proto, @NativeType("char const *") ByteBuffer name, @NativeType("BOOL") boolean isRequiredProperty, @NativeType("BOOL") boolean isInstanceProperty) {
/* 2623 */     if (Checks.CHECKS) {
/* 2624 */       Checks.checkNT1(name);
/*      */     }
/* 2626 */     return nprotocol_getProperty(proto, MemoryUtil.memAddress(name), isRequiredProperty, isInstanceProperty);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("objc_property_t")
/*      */   public static long protocol_getProperty(@NativeType("Protocol *") long proto, @NativeType("char const *") CharSequence name, @NativeType("BOOL") boolean isRequiredProperty, @NativeType("BOOL") boolean isInstanceProperty) {
/* 2642 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*      */     try {
/* 2644 */       stack.nUTF8(name, true);
/* 2645 */       long nameEncoded = stack.getPointerAddress();
/* 2646 */       return nprotocol_getProperty(proto, nameEncoded, isRequiredProperty, isInstanceProperty);
/*      */     } finally {
/* 2648 */       stack.setPointer(stackPointer);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static long nprotocol_copyPropertyList(long proto, long outCount) {
/* 2660 */     long __functionAddress = Functions.protocol_copyPropertyList;
/* 2661 */     if (Checks.CHECKS) {
/* 2662 */       Checks.check(proto);
/*      */     }
/* 2664 */     return JNI.invokePPP(proto, outCount, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @Nullable
/*      */   @NativeType("objc_property_t *")
/*      */   public static PointerBuffer protocol_copyPropertyList(@NativeType("Protocol *") long proto) {
/* 2680 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/* 2681 */     IntBuffer outCount = stack.callocInt(1);
/*      */     try {
/* 2683 */       long __result = nprotocol_copyPropertyList(proto, MemoryUtil.memAddress(outCount));
/* 2684 */       return MemoryUtil.memPointerBufferSafe(__result, outCount.get(0));
/*      */     } finally {
/* 2686 */       stack.setPointer(stackPointer);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static long nprotocol_copyProtocolList(long proto, long outCount) {
/* 2698 */     long __functionAddress = Functions.protocol_copyProtocolList;
/* 2699 */     if (Checks.CHECKS) {
/* 2700 */       Checks.check(proto);
/*      */     }
/* 2702 */     return JNI.invokePPP(proto, outCount, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @Nullable
/*      */   @NativeType("Protocol **")
/*      */   public static PointerBuffer protocol_copyProtocolList(@NativeType("Protocol *") long proto) {
/* 2718 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/* 2719 */     IntBuffer outCount = stack.callocInt(1);
/*      */     try {
/* 2721 */       long __result = nprotocol_copyProtocolList(proto, MemoryUtil.memAddress(outCount));
/* 2722 */       return MemoryUtil.memPointerBufferSafe(__result, outCount.get(0));
/*      */     } finally {
/* 2724 */       stack.setPointer(stackPointer);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static long nobjc_allocateProtocol(long name) {
/* 2732 */     long __functionAddress = Functions.objc_allocateProtocol;
/* 2733 */     return JNI.invokePP(name, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("Protocol *")
/*      */   public static long objc_allocateProtocol(@NativeType("char const *") ByteBuffer name) {
/* 2749 */     if (Checks.CHECKS) {
/* 2750 */       Checks.checkNT1(name);
/*      */     }
/* 2752 */     return nobjc_allocateProtocol(MemoryUtil.memAddress(name));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("Protocol *")
/*      */   public static long objc_allocateProtocol(@NativeType("char const *") CharSequence name) {
/* 2768 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*      */     try {
/* 2770 */       stack.nUTF8(name, true);
/* 2771 */       long nameEncoded = stack.getPointerAddress();
/* 2772 */       return nobjc_allocateProtocol(nameEncoded);
/*      */     } finally {
/* 2774 */       stack.setPointer(stackPointer);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void objc_registerProtocol(@NativeType("Protocol *") long proto) {
/* 2789 */     long __functionAddress = Functions.objc_registerProtocol;
/* 2790 */     if (Checks.CHECKS) {
/* 2791 */       Checks.check(proto);
/*      */     }
/* 2793 */     JNI.invokePV(proto, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void nprotocol_addMethodDescription(long proto, long name, long types, boolean isRequiredMethod, boolean isInstanceMethod) {
/* 2800 */     long __functionAddress = Functions.protocol_addMethodDescription;
/* 2801 */     if (Checks.CHECKS) {
/* 2802 */       Checks.check(proto);
/* 2803 */       Checks.check(name);
/*      */     } 
/* 2805 */     JNI.invokePPPV(proto, name, types, isRequiredMethod, isInstanceMethod, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void protocol_addMethodDescription(@NativeType("Protocol *") long proto, @NativeType("SEL") long name, @NativeType("char const *") ByteBuffer types, @NativeType("BOOL") boolean isRequiredMethod, @NativeType("BOOL") boolean isInstanceMethod) {
/* 2822 */     if (Checks.CHECKS) {
/* 2823 */       Checks.checkNT1(types);
/*      */     }
/* 2825 */     nprotocol_addMethodDescription(proto, name, MemoryUtil.memAddress(types), isRequiredMethod, isInstanceMethod);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void protocol_addMethodDescription(@NativeType("Protocol *") long proto, @NativeType("SEL") long name, @NativeType("char const *") CharSequence types, @NativeType("BOOL") boolean isRequiredMethod, @NativeType("BOOL") boolean isInstanceMethod) {
/* 2842 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*      */     try {
/* 2844 */       stack.nUTF8(types, true);
/* 2845 */       long typesEncoded = stack.getPointerAddress();
/* 2846 */       nprotocol_addMethodDescription(proto, name, typesEncoded, isRequiredMethod, isInstanceMethod);
/*      */     } finally {
/* 2848 */       stack.setPointer(stackPointer);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void protocol_addProtocol(@NativeType("Protocol *") long proto, @NativeType("Protocol *") long addition) {
/* 2864 */     long __functionAddress = Functions.protocol_addProtocol;
/* 2865 */     if (Checks.CHECKS) {
/* 2866 */       Checks.check(proto);
/* 2867 */       Checks.check(addition);
/*      */     } 
/* 2869 */     JNI.invokePPV(proto, addition, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void nprotocol_addProperty(long proto, long name, long attributes, int attributeCount, boolean isRequiredProperty, boolean isInstanceProperty) {
/* 2880 */     long __functionAddress = Functions.protocol_addProperty;
/* 2881 */     if (Checks.CHECKS) {
/* 2882 */       Checks.check(proto);
/* 2883 */       ObjCPropertyAttribute.validate(attributes, attributeCount);
/*      */     } 
/* 2885 */     JNI.invokePPPV(proto, name, attributes, attributeCount, isRequiredProperty, isInstanceProperty, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void protocol_addProperty(@NativeType("Protocol *") long proto, @NativeType("char const *") ByteBuffer name, @NativeType("objc_property_attribute_t const *") ObjCPropertyAttribute.Buffer attributes, @NativeType("BOOL") boolean isRequiredProperty, @NativeType("BOOL") boolean isInstanceProperty) {
/* 2903 */     if (Checks.CHECKS) {
/* 2904 */       Checks.checkNT1(name);
/*      */     }
/* 2906 */     nprotocol_addProperty(proto, MemoryUtil.memAddress(name), attributes.address(), attributes.remaining(), isRequiredProperty, isInstanceProperty);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void protocol_addProperty(@NativeType("Protocol *") long proto, @NativeType("char const *") CharSequence name, @NativeType("objc_property_attribute_t const *") ObjCPropertyAttribute.Buffer attributes, @NativeType("BOOL") boolean isRequiredProperty, @NativeType("BOOL") boolean isInstanceProperty) {
/* 2924 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*      */     try {
/* 2926 */       stack.nUTF8(name, true);
/* 2927 */       long nameEncoded = stack.getPointerAddress();
/* 2928 */       nprotocol_addProperty(proto, nameEncoded, attributes.address(), attributes.remaining(), isRequiredProperty, isInstanceProperty);
/*      */     } finally {
/* 2930 */       stack.setPointer(stackPointer);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static long nobjc_copyImageNames(long outCount) {
/* 2942 */     long __functionAddress = Functions.objc_copyImageNames;
/* 2943 */     return JNI.invokePP(outCount, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @Nullable
/*      */   @NativeType("char const **")
/*      */   public static PointerBuffer objc_copyImageNames() {
/* 2954 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/* 2955 */     IntBuffer outCount = stack.callocInt(1);
/*      */     try {
/* 2957 */       long __result = nobjc_copyImageNames(MemoryUtil.memAddress(outCount));
/* 2958 */       return MemoryUtil.memPointerBufferSafe(__result, outCount.get(0));
/*      */     } finally {
/* 2960 */       stack.setPointer(stackPointer);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static long nclass_getImageName(long cls) {
/* 2968 */     long __functionAddress = Functions.class_getImageName;
/* 2969 */     if (Checks.CHECKS) {
/* 2970 */       Checks.check(cls);
/*      */     }
/* 2972 */     return JNI.invokePP(cls, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @Nullable
/*      */   @NativeType("char const *")
/*      */   public static String class_getImageName(@NativeType("Class") long cls) {
/* 2985 */     long __result = nclass_getImageName(cls);
/* 2986 */     return MemoryUtil.memUTF8Safe(__result);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static long nobjc_copyClassNamesForImage(long image, long outCount) {
/* 2997 */     long __functionAddress = Functions.objc_copyClassNamesForImage;
/* 2998 */     return JNI.invokePPP(image, outCount, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @Nullable
/*      */   @NativeType("char const **")
/*      */   public static PointerBuffer objc_copyClassNamesForImage(@NativeType("char const *") ByteBuffer image) {
/* 3011 */     if (Checks.CHECKS) {
/* 3012 */       Checks.checkNT1(image);
/*      */     }
/* 3014 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/* 3015 */     IntBuffer outCount = stack.callocInt(1);
/*      */     try {
/* 3017 */       long __result = nobjc_copyClassNamesForImage(MemoryUtil.memAddress(image), MemoryUtil.memAddress(outCount));
/* 3018 */       return MemoryUtil.memPointerBufferSafe(__result, outCount.get(0));
/*      */     } finally {
/* 3020 */       stack.setPointer(stackPointer);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @Nullable
/*      */   @NativeType("char const **")
/*      */   public static PointerBuffer objc_copyClassNamesForImage(@NativeType("char const *") CharSequence image) {
/* 3034 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*      */     try {
/* 3036 */       IntBuffer outCount = stack.callocInt(1);
/* 3037 */       stack.nUTF8(image, true);
/* 3038 */       long imageEncoded = stack.getPointerAddress();
/* 3039 */       long __result = nobjc_copyClassNamesForImage(imageEncoded, MemoryUtil.memAddress(outCount));
/* 3040 */       return MemoryUtil.memPointerBufferSafe(__result, outCount.get(0));
/*      */     } finally {
/* 3042 */       stack.setPointer(stackPointer);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static long nsel_getName(long sel) {
/* 3050 */     long __functionAddress = Functions.sel_getName;
/* 3051 */     if (Checks.CHECKS) {
/* 3052 */       Checks.check(sel);
/*      */     }
/* 3054 */     return JNI.invokePP(sel, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @Nullable
/*      */   @NativeType("char const *")
/*      */   public static String sel_getName(@NativeType("SEL") long sel) {
/* 3067 */     long __result = nsel_getName(sel);
/* 3068 */     return MemoryUtil.memUTF8Safe(__result);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static long nsel_getUid(long str) {
/* 3075 */     long __functionAddress = Functions.sel_getUid;
/* 3076 */     return JNI.invokePP(str, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("SEL")
/*      */   public static long sel_getUid(@NativeType("char const *") ByteBuffer str) {
/* 3090 */     if (Checks.CHECKS) {
/* 3091 */       Checks.checkNT1(str);
/*      */     }
/* 3093 */     return nsel_getUid(MemoryUtil.memAddress(str));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("SEL")
/*      */   public static long sel_getUid(@NativeType("char const *") CharSequence str) {
/* 3107 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*      */     try {
/* 3109 */       stack.nUTF8(str, true);
/* 3110 */       long strEncoded = stack.getPointerAddress();
/* 3111 */       return nsel_getUid(strEncoded);
/*      */     } finally {
/* 3113 */       stack.setPointer(stackPointer);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static long nsel_registerName(long str) {
/* 3121 */     long __functionAddress = Functions.sel_registerName;
/* 3122 */     return JNI.invokePP(str, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("SEL")
/*      */   public static long sel_registerName(@NativeType("char const *") ByteBuffer str) {
/* 3137 */     if (Checks.CHECKS) {
/* 3138 */       Checks.checkNT1(str);
/*      */     }
/* 3140 */     return nsel_registerName(MemoryUtil.memAddress(str));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("SEL")
/*      */   public static long sel_registerName(@NativeType("char const *") CharSequence str) {
/* 3155 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*      */     try {
/* 3157 */       stack.nUTF8(str, true);
/* 3158 */       long strEncoded = stack.getPointerAddress();
/* 3159 */       return nsel_registerName(strEncoded);
/*      */     } finally {
/* 3161 */       stack.setPointer(stackPointer);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("BOOL")
/*      */   public static boolean sel_isEqual(@NativeType("SEL") long lhs, @NativeType("SEL") long rhs) {
/* 3179 */     long __functionAddress = Functions.sel_isEqual;
/* 3180 */     if (Checks.CHECKS) {
/* 3181 */       Checks.check(lhs);
/* 3182 */       Checks.check(rhs);
/*      */     } 
/* 3184 */     return JNI.invokePPZ(lhs, rhs, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void objc_enumerationMutation(@NativeType("id") long obj) {
/* 3199 */     long __functionAddress = Functions.objc_enumerationMutation;
/* 3200 */     if (Checks.CHECKS) {
/* 3201 */       Checks.check(obj);
/*      */     }
/* 3203 */     JNI.invokePV(obj, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void nobjc_setEnumerationMutationHandler(long handler) {
/* 3210 */     long __functionAddress = Functions.objc_setEnumerationMutationHandler;
/* 3211 */     JNI.invokePV(handler, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void objc_setEnumerationMutationHandler(@NativeType("EnumerationMutationHandler") EnumerationMutationHandlerI handler) {
/* 3220 */     nobjc_setEnumerationMutationHandler(handler.address());
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("IMP")
/*      */   public static long imp_implementationWithBlock(@NativeType("id") long block) {
/* 3235 */     long __functionAddress = Functions.imp_implementationWithBlock;
/* 3236 */     if (Checks.CHECKS) {
/* 3237 */       Checks.check(block);
/*      */     }
/* 3239 */     return JNI.invokePP(block, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("id")
/*      */   public static long imp_getBlock(@NativeType("IMP") long anImp) {
/* 3253 */     long __functionAddress = Functions.imp_getBlock;
/* 3254 */     if (Checks.CHECKS) {
/* 3255 */       Checks.check(anImp);
/*      */     }
/* 3257 */     return JNI.invokePP(anImp, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("BOOL")
/*      */   public static boolean imp_removeBlock(@NativeType("IMP") long anImp) {
/* 3272 */     long __functionAddress = Functions.imp_removeBlock;
/* 3273 */     if (Checks.CHECKS) {
/* 3274 */       Checks.check(anImp);
/*      */     }
/* 3276 */     return JNI.invokePZ(anImp, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static long nobjc_loadWeak(long location) {
/* 3283 */     long __functionAddress = Functions.objc_loadWeak;
/* 3284 */     return JNI.invokePP(location, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("id")
/*      */   public static long objc_loadWeak(@Nullable @NativeType("id *") PointerBuffer location) {
/* 3299 */     if (Checks.CHECKS) {
/* 3300 */       Checks.checkSafe((CustomBuffer)location, 1);
/*      */     }
/* 3302 */     return nobjc_loadWeak(MemoryUtil.memAddressSafe((Pointer)location));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static long nobjc_storeWeak(long location, long obj) {
/* 3309 */     long __functionAddress = Functions.objc_storeWeak;
/* 3310 */     if (Checks.CHECKS) {
/* 3311 */       Checks.check(obj);
/*      */     }
/* 3313 */     return JNI.invokePPP(location, obj, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("id")
/*      */   public static long objc_storeWeak(@NativeType("id *") PointerBuffer location, @NativeType("id") long obj) {
/* 3328 */     if (Checks.CHECKS) {
/* 3329 */       Checks.check((CustomBuffer)location, 1);
/*      */     }
/* 3331 */     return nobjc_storeWeak(MemoryUtil.memAddress((CustomBuffer)location), obj);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void objc_setAssociatedObject(@NativeType("id") long object, @NativeType("void const *") long key, @NativeType("id") long value, @NativeType("objc_AssociationPolicy") long policy) {
/* 3345 */     long __functionAddress = Functions.objc_setAssociatedObject;
/* 3346 */     if (Checks.CHECKS) {
/* 3347 */       Checks.check(object);
/* 3348 */       Checks.check(key);
/* 3349 */       Checks.check(value);
/*      */     } 
/* 3351 */     JNI.invokePPPPV(object, key, value, policy, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("id")
/*      */   public static long objc_getAssociatedObject(@NativeType("id") long object, @NativeType("void const *") long key) {
/* 3366 */     long __functionAddress = Functions.objc_getAssociatedObject;
/* 3367 */     if (Checks.CHECKS) {
/* 3368 */       Checks.check(object);
/* 3369 */       Checks.check(key);
/*      */     } 
/* 3371 */     return JNI.invokePPP(object, key, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void objc_removeAssociatedObjects(@NativeType("id") long object) {
/* 3386 */     long __functionAddress = Functions.objc_removeAssociatedObjects;
/* 3387 */     if (Checks.CHECKS) {
/* 3388 */       Checks.check(object);
/*      */     }
/* 3390 */     JNI.invokePV(object, __functionAddress);
/*      */   }
/*      */   
/*      */   public static native void nprotocol_getMethodDescription(long paramLong1, long paramLong2, boolean paramBoolean1, boolean paramBoolean2, long paramLong3, long paramLong4);
/*      */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\system\macosx\ObjCRuntime.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */