/*     */ package org.lwjgl.opengl;
/*     */ 
/*     */ import java.io.PrintStream;
/*     */ import javax.annotation.Nullable;
/*     */ import org.lwjgl.system.APIUtil;
/*     */ import org.lwjgl.system.Callback;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public final class GLUtil
/*     */ {
/*     */   @Nullable
/*     */   public static Callback setupDebugMessageCallback() {
/*  30 */     return setupDebugMessageCallback(APIUtil.DEBUG_STREAM);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public static Callback setupDebugMessageCallback(PrintStream stream) {
/*  41 */     GLCapabilities caps = GL.getCapabilities();
/*     */     
/*  43 */     if (caps.OpenGL43) {
/*  44 */       APIUtil.apiLog("[GL] Using OpenGL 4.3 for error logging.");
/*  45 */       GLDebugMessageCallback proc = GLDebugMessageCallback.create((source, type, id, severity, length, message, userParam) -> {
/*     */             stream.println("[LWJGL] OpenGL debug message");
/*     */             printDetail(stream, "ID", String.format("0x%X", new Object[] { Integer.valueOf(id) }));
/*     */             printDetail(stream, "Source", getDebugSource(source));
/*     */             printDetail(stream, "Type", getDebugType(type));
/*     */             printDetail(stream, "Severity", getDebugSeverity(severity));
/*     */             printDetail(stream, "Message", GLDebugMessageCallback.getMessage(length, message));
/*     */           });
/*  53 */       GL43C.glDebugMessageCallback(proc, 0L);
/*  54 */       if ((GL43C.glGetInteger(33310) & 0x2) == 0) {
/*  55 */         APIUtil.apiLog("[GL] Warning: A non-debug context may not produce any debug output.");
/*  56 */         GL43C.glEnable(37600);
/*     */       } 
/*  58 */       return proc;
/*     */     } 
/*     */     
/*  61 */     if (caps.GL_KHR_debug) {
/*  62 */       APIUtil.apiLog("[GL] Using KHR_debug for error logging.");
/*  63 */       GLDebugMessageCallback proc = GLDebugMessageCallback.create((source, type, id, severity, length, message, userParam) -> {
/*     */             stream.println("[LWJGL] OpenGL debug message");
/*     */             printDetail(stream, "ID", String.format("0x%X", new Object[] { Integer.valueOf(id) }));
/*     */             printDetail(stream, "Source", getDebugSource(source));
/*     */             printDetail(stream, "Type", getDebugType(type));
/*     */             printDetail(stream, "Severity", getDebugSeverity(severity));
/*     */             printDetail(stream, "Message", GLDebugMessageCallback.getMessage(length, message));
/*     */           });
/*  71 */       KHRDebug.glDebugMessageCallback(proc, 0L);
/*  72 */       if (caps.OpenGL30 && (GL43C.glGetInteger(33310) & 0x2) == 0) {
/*  73 */         APIUtil.apiLog("[GL] Warning: A non-debug context may not produce any debug output.");
/*  74 */         GL43C.glEnable(37600);
/*     */       } 
/*  76 */       return proc;
/*     */     } 
/*     */     
/*  79 */     if (caps.GL_ARB_debug_output) {
/*  80 */       APIUtil.apiLog("[GL] Using ARB_debug_output for error logging.");
/*  81 */       GLDebugMessageARBCallback proc = GLDebugMessageARBCallback.create((source, type, id, severity, length, message, userParam) -> {
/*     */             stream.println("[LWJGL] ARB_debug_output message");
/*     */             printDetail(stream, "ID", String.format("0x%X", new Object[] { Integer.valueOf(id) }));
/*     */             printDetail(stream, "Source", getSourceARB(source));
/*     */             printDetail(stream, "Type", getTypeARB(type));
/*     */             printDetail(stream, "Severity", getSeverityARB(severity));
/*     */             printDetail(stream, "Message", GLDebugMessageARBCallback.getMessage(length, message));
/*     */           });
/*  89 */       ARBDebugOutput.glDebugMessageCallbackARB(proc, 0L);
/*  90 */       return proc;
/*     */     } 
/*     */     
/*  93 */     if (caps.GL_AMD_debug_output) {
/*  94 */       APIUtil.apiLog("[GL] Using AMD_debug_output for error logging.");
/*  95 */       GLDebugMessageAMDCallback proc = GLDebugMessageAMDCallback.create((id, category, severity, length, message, userParam) -> {
/*     */             stream.println("[LWJGL] AMD_debug_output message");
/*     */             printDetail(stream, "ID", String.format("0x%X", new Object[] { Integer.valueOf(id) }));
/*     */             printDetail(stream, "Category", getCategoryAMD(category));
/*     */             printDetail(stream, "Severity", getSeverityAMD(severity));
/*     */             printDetail(stream, "Message", GLDebugMessageAMDCallback.getMessage(length, message));
/*     */           });
/* 102 */       AMDDebugOutput.glDebugMessageCallbackAMD(proc, 0L);
/* 103 */       return proc;
/*     */     } 
/*     */     
/* 106 */     APIUtil.apiLog("[GL] No debug output implementation is available.");
/* 107 */     return null;
/*     */   }
/*     */   
/*     */   private static void printDetail(PrintStream stream, String type, String message) {
/* 111 */     stream.printf("\t%s: %s\n", new Object[] { type, message });
/*     */   }
/*     */   
/*     */   private static String getDebugSource(int source) {
/* 115 */     switch (source) {
/*     */       case 33350:
/* 117 */         return "API";
/*     */       case 33351:
/* 119 */         return "WINDOW SYSTEM";
/*     */       case 33352:
/* 121 */         return "SHADER COMPILER";
/*     */       case 33353:
/* 123 */         return "THIRD PARTY";
/*     */       case 33354:
/* 125 */         return "APPLICATION";
/*     */       case 33355:
/* 127 */         return "OTHER";
/*     */     } 
/* 129 */     return APIUtil.apiUnknownToken(source);
/*     */   }
/*     */ 
/*     */   
/*     */   private static String getDebugType(int type) {
/* 134 */     switch (type) {
/*     */       case 33356:
/* 136 */         return "ERROR";
/*     */       case 33357:
/* 138 */         return "DEPRECATED BEHAVIOR";
/*     */       case 33358:
/* 140 */         return "UNDEFINED BEHAVIOR";
/*     */       case 33359:
/* 142 */         return "PORTABILITY";
/*     */       case 33360:
/* 144 */         return "PERFORMANCE";
/*     */       case 33361:
/* 146 */         return "OTHER";
/*     */       case 33384:
/* 148 */         return "MARKER";
/*     */     } 
/* 150 */     return APIUtil.apiUnknownToken(type);
/*     */   }
/*     */ 
/*     */   
/*     */   private static String getDebugSeverity(int severity) {
/* 155 */     switch (severity) {
/*     */       case 37190:
/* 157 */         return "HIGH";
/*     */       case 37191:
/* 159 */         return "MEDIUM";
/*     */       case 37192:
/* 161 */         return "LOW";
/*     */       case 33387:
/* 163 */         return "NOTIFICATION";
/*     */     } 
/* 165 */     return APIUtil.apiUnknownToken(severity);
/*     */   }
/*     */ 
/*     */   
/*     */   private static String getSourceARB(int source) {
/* 170 */     switch (source) {
/*     */       case 33350:
/* 172 */         return "API";
/*     */       case 33351:
/* 174 */         return "WINDOW SYSTEM";
/*     */       case 33352:
/* 176 */         return "SHADER COMPILER";
/*     */       case 33353:
/* 178 */         return "THIRD PARTY";
/*     */       case 33354:
/* 180 */         return "APPLICATION";
/*     */       case 33355:
/* 182 */         return "OTHER";
/*     */     } 
/* 184 */     return APIUtil.apiUnknownToken(source);
/*     */   }
/*     */ 
/*     */   
/*     */   private static String getTypeARB(int type) {
/* 189 */     switch (type) {
/*     */       case 33356:
/* 191 */         return "ERROR";
/*     */       case 33357:
/* 193 */         return "DEPRECATED BEHAVIOR";
/*     */       case 33358:
/* 195 */         return "UNDEFINED BEHAVIOR";
/*     */       case 33359:
/* 197 */         return "PORTABILITY";
/*     */       case 33360:
/* 199 */         return "PERFORMANCE";
/*     */       case 33361:
/* 201 */         return "OTHER";
/*     */     } 
/* 203 */     return APIUtil.apiUnknownToken(type);
/*     */   }
/*     */ 
/*     */   
/*     */   private static String getSeverityARB(int severity) {
/* 208 */     switch (severity) {
/*     */       case 37190:
/* 210 */         return "HIGH";
/*     */       case 37191:
/* 212 */         return "MEDIUM";
/*     */       case 37192:
/* 214 */         return "LOW";
/*     */     } 
/* 216 */     return APIUtil.apiUnknownToken(severity);
/*     */   }
/*     */ 
/*     */   
/*     */   private static String getCategoryAMD(int category) {
/* 221 */     switch (category) {
/*     */       case 37193:
/* 223 */         return "API ERROR";
/*     */       case 37194:
/* 225 */         return "WINDOW SYSTEM";
/*     */       case 37195:
/* 227 */         return "DEPRECATION";
/*     */       case 37196:
/* 229 */         return "UNDEFINED BEHAVIOR";
/*     */       case 37197:
/* 231 */         return "PERFORMANCE";
/*     */       case 37198:
/* 233 */         return "SHADER COMPILER";
/*     */       case 37199:
/* 235 */         return "APPLICATION";
/*     */       case 37200:
/* 237 */         return "OTHER";
/*     */     } 
/* 239 */     return APIUtil.apiUnknownToken(category);
/*     */   }
/*     */ 
/*     */   
/*     */   private static String getSeverityAMD(int severity) {
/* 244 */     switch (severity) {
/*     */       case 37190:
/* 246 */         return "HIGH";
/*     */       case 37191:
/* 248 */         return "MEDIUM";
/*     */       case 37192:
/* 250 */         return "LOW";
/*     */     } 
/* 252 */     return APIUtil.apiUnknownToken(severity);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\opengl\GLUtil.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */