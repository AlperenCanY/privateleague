/*    */ package org.lwjgl.openal;
/*    */ 
/*    */ import javax.annotation.Nullable;
/*    */ import org.lwjgl.system.Checks;
/*    */ import org.lwjgl.system.JNI;
/*    */ import org.lwjgl.system.MemoryUtil;
/*    */ import org.lwjgl.system.NativeType;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class SOFTSourceResampler
/*    */ {
/*    */   public static final int AL_NUM_RESAMPLERS_SOFT = 4624;
/*    */   public static final int AL_DEFAULT_RESAMPLER_SOFT = 4625;
/*    */   public static final int AL_SOURCE_RESAMPLER_SOFT = 4626;
/*    */   public static final int AL_RESAMPLER_NAME_SOFT = 4627;
/*    */   
/*    */   protected SOFTSourceResampler() {
/* 38 */     throw new UnsupportedOperationException();
/*    */   }
/*    */   
/*    */   static boolean isAvailable(ALCapabilities caps) {
/* 42 */     return Checks.checkFunctions(new long[] { caps.alGetStringiSOFT });
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static long nalGetStringiSOFT(int pname, int index) {
/* 50 */     long __functionAddress = (AL.getICD()).alGetStringiSOFT;
/* 51 */     if (Checks.CHECKS) {
/* 52 */       Checks.check(__functionAddress);
/*    */     }
/* 54 */     return JNI.invokeP(pname, index, __functionAddress);
/*    */   }
/*    */   
/*    */   @Nullable
/*    */   @NativeType("ALchar const *")
/*    */   public static String alGetStringiSOFT(@NativeType("ALenum") int pname, @NativeType("ALsizei") int index) {
/* 60 */     long __result = nalGetStringiSOFT(pname, index);
/* 61 */     return MemoryUtil.memUTF8Safe(__result);
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\openal\SOFTSourceResampler.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */