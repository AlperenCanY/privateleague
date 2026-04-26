/*      */ package org.lwjgl.opengl;
/*      */ 
/*      */ import java.util.Set;
/*      */ import org.lwjgl.PointerBuffer;
/*      */ import org.lwjgl.system.APIUtil;
/*      */ import org.lwjgl.system.FunctionProvider;
/*      */ import org.lwjgl.system.ThreadLocalUtil;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ public final class GLCapabilities
/*      */ {
/*      */   public final long glAccum;
/*      */   public final long glAlphaFunc;
/*      */   public final long glAreTexturesResident;
/*      */   public final long glArrayElement;
/*      */   public final long glBegin;
/*      */   public final long glBitmap;
/*      */   public final long glCallList;
/*      */   public final long glCallLists;
/*      */   public final long glClearAccum;
/*      */   public final long glClearIndex;
/*      */   public final long glClipPlane;
/*      */   public final long glColor3b;
/*      */   public final long glColor3s;
/*      */   public final long glColor3i;
/*      */   public final long glColor3f;
/*      */   public final long glColor3d;
/*      */   public final long glColor3ub;
/*      */   public final long glColor3us;
/*      */   public final long glColor3ui;
/*      */   public final long glColor3bv;
/*      */   public final long glColor3sv;
/*      */   public final long glColor3iv;
/*      */   public final long glColor3fv;
/*      */   public final long glColor3dv;
/*      */   public final long glColor3ubv;
/*      */   public final long glColor3usv;
/*      */   public final long glColor3uiv;
/*      */   public final long glColor4b;
/*      */   public final long glColor4s;
/*      */   public final long glColor4i;
/*      */   public final long glColor4f;
/*      */   public final long glColor4d;
/*      */   public final long glColor4ub;
/*      */   public final long glColor4us;
/*      */   public final long glColor4ui;
/*      */   public final long glColor4bv;
/*      */   public final long glColor4sv;
/*      */   public final long glColor4iv;
/*      */   public final long glColor4fv;
/*      */   public final long glColor4dv;
/*      */   public final long glColor4ubv;
/*      */   public final long glColor4usv;
/*      */   public final long glColor4uiv;
/*      */   public final long glColorMaterial;
/*      */   public final long glColorPointer;
/*      */   public final long glCopyPixels;
/*      */   public final long glDeleteLists;
/*      */   public final long glDisableClientState;
/*      */   public final long glDrawPixels;
/*      */   public final long glEdgeFlag;
/*      */   public final long glEdgeFlagv;
/*      */   public final long glEdgeFlagPointer;
/*      */   public final long glEnableClientState;
/*      */   public final long glEnd;
/*      */   public final long glEvalCoord1f;
/*      */   public final long glEvalCoord1fv;
/*      */   public final long glEvalCoord1d;
/*      */   public final long glEvalCoord1dv;
/*      */   public final long glEvalCoord2f;
/*      */   public final long glEvalCoord2fv;
/*      */   public final long glEvalCoord2d;
/*      */   public final long glEvalCoord2dv;
/*      */   public final long glEvalMesh1;
/*      */   public final long glEvalMesh2;
/*      */   public final long glEvalPoint1;
/*      */   public final long glEvalPoint2;
/*      */   public final long glFeedbackBuffer;
/*      */   public final long glFogi;
/*      */   public final long glFogiv;
/*      */   public final long glFogf;
/*      */   public final long glFogfv;
/*      */   public final long glGenLists;
/*      */   public final long glGetClipPlane;
/*      */   public final long glGetLightiv;
/*      */   public final long glGetLightfv;
/*      */   public final long glGetMapiv;
/*      */   public final long glGetMapfv;
/*      */   public final long glGetMapdv;
/*      */   public final long glGetMaterialiv;
/*      */   public final long glGetMaterialfv;
/*      */   public final long glGetPixelMapfv;
/*      */   public final long glGetPixelMapusv;
/*      */   public final long glGetPixelMapuiv;
/*      */   public final long glGetPolygonStipple;
/*      */   public final long glGetTexEnviv;
/*      */   public final long glGetTexEnvfv;
/*      */   public final long glGetTexGeniv;
/*      */   public final long glGetTexGenfv;
/*      */   public final long glGetTexGendv;
/*      */   public final long glIndexi;
/*      */   public final long glIndexub;
/*      */   public final long glIndexs;
/*      */   public final long glIndexf;
/*      */   public final long glIndexd;
/*      */   public final long glIndexiv;
/*      */   public final long glIndexubv;
/*      */   public final long glIndexsv;
/*      */   public final long glIndexfv;
/*      */   public final long glIndexdv;
/*      */   public final long glIndexMask;
/*      */   public final long glIndexPointer;
/*      */   public final long glInitNames;
/*      */   public final long glInterleavedArrays;
/*      */   public final long glIsList;
/*      */   public final long glLightModeli;
/*      */   public final long glLightModelf;
/*      */   public final long glLightModeliv;
/*      */   public final long glLightModelfv;
/*      */   public final long glLighti;
/*      */   public final long glLightf;
/*      */   public final long glLightiv;
/*      */   public final long glLightfv;
/*      */   public final long glLineStipple;
/*      */   public final long glListBase;
/*      */   public final long glLoadMatrixf;
/*      */   public final long glLoadMatrixd;
/*      */   public final long glLoadIdentity;
/*      */   public final long glLoadName;
/*      */   public final long glMap1f;
/*      */   public final long glMap1d;
/*      */   public final long glMap2f;
/*      */   public final long glMap2d;
/*      */   public final long glMapGrid1f;
/*      */   public final long glMapGrid1d;
/*      */   public final long glMapGrid2f;
/*      */   public final long glMapGrid2d;
/*      */   public final long glMateriali;
/*      */   public final long glMaterialf;
/*      */   public final long glMaterialiv;
/*      */   public final long glMaterialfv;
/*      */   public final long glMatrixMode;
/*      */   public final long glMultMatrixf;
/*      */   public final long glMultMatrixd;
/*      */   public final long glFrustum;
/*      */   public final long glNewList;
/*      */   public final long glEndList;
/*      */   public final long glNormal3f;
/*      */   public final long glNormal3b;
/*      */   public final long glNormal3s;
/*      */   public final long glNormal3i;
/*      */   public final long glNormal3d;
/*      */   public final long glNormal3fv;
/*      */   public final long glNormal3bv;
/*      */   public final long glNormal3sv;
/*      */   public final long glNormal3iv;
/*      */   public final long glNormal3dv;
/*      */   public final long glNormalPointer;
/*      */   public final long glOrtho;
/*      */   public final long glPassThrough;
/*      */   public final long glPixelMapfv;
/*      */   public final long glPixelMapusv;
/*      */   public final long glPixelMapuiv;
/*      */   public final long glPixelTransferi;
/*      */   public final long glPixelTransferf;
/*      */   public final long glPixelZoom;
/*      */   public final long glPolygonStipple;
/*      */   public final long glPushAttrib;
/*      */   public final long glPushClientAttrib;
/*      */   public final long glPopAttrib;
/*      */   public final long glPopClientAttrib;
/*      */   public final long glPopMatrix;
/*      */   public final long glPopName;
/*      */   public final long glPrioritizeTextures;
/*      */   public final long glPushMatrix;
/*      */   public final long glPushName;
/*      */   public final long glRasterPos2i;
/*      */   public final long glRasterPos2s;
/*      */   public final long glRasterPos2f;
/*      */   public final long glRasterPos2d;
/*      */   public final long glRasterPos2iv;
/*      */   public final long glRasterPos2sv;
/*      */   public final long glRasterPos2fv;
/*      */   public final long glRasterPos2dv;
/*      */   public final long glRasterPos3i;
/*      */   public final long glRasterPos3s;
/*      */   public final long glRasterPos3f;
/*      */   public final long glRasterPos3d;
/*      */   public final long glRasterPos3iv;
/*      */   public final long glRasterPos3sv;
/*      */   public final long glRasterPos3fv;
/*      */   public final long glRasterPos3dv;
/*      */   public final long glRasterPos4i;
/*      */   public final long glRasterPos4s;
/*      */   public final long glRasterPos4f;
/*      */   public final long glRasterPos4d;
/*      */   public final long glRasterPos4iv;
/*      */   public final long glRasterPos4sv;
/*      */   public final long glRasterPos4fv;
/*      */   public final long glRasterPos4dv;
/*      */   public final long glRecti;
/*      */   public final long glRects;
/*      */   public final long glRectf;
/*      */   public final long glRectd;
/*      */   public final long glRectiv;
/*      */   public final long glRectsv;
/*      */   public final long glRectfv;
/*      */   public final long glRectdv;
/*      */   public final long glRenderMode;
/*      */   public final long glRotatef;
/*      */   public final long glRotated;
/*      */   public final long glScalef;
/*      */   public final long glScaled;
/*      */   public final long glSelectBuffer;
/*      */   public final long glShadeModel;
/*      */   public final long glTexCoord1f;
/*      */   public final long glTexCoord1s;
/*      */   public final long glTexCoord1i;
/*      */   public final long glTexCoord1d;
/*      */   public final long glTexCoord1fv;
/*      */   public final long glTexCoord1sv;
/*      */   public final long glTexCoord1iv;
/*      */   public final long glTexCoord1dv;
/*      */   public final long glTexCoord2f;
/*      */   public final long glTexCoord2s;
/*      */   public final long glTexCoord2i;
/*      */   public final long glTexCoord2d;
/*      */   public final long glTexCoord2fv;
/*      */   public final long glTexCoord2sv;
/*      */   public final long glTexCoord2iv;
/*      */   public final long glTexCoord2dv;
/*      */   public final long glTexCoord3f;
/*      */   public final long glTexCoord3s;
/*      */   public final long glTexCoord3i;
/*      */   public final long glTexCoord3d;
/*      */   public final long glTexCoord3fv;
/*      */   public final long glTexCoord3sv;
/*      */   public final long glTexCoord3iv;
/*      */   public final long glTexCoord3dv;
/*      */   public final long glTexCoord4f;
/*      */   public final long glTexCoord4s;
/*      */   public final long glTexCoord4i;
/*      */   public final long glTexCoord4d;
/*      */   public final long glTexCoord4fv;
/*      */   public final long glTexCoord4sv;
/*      */   public final long glTexCoord4iv;
/*      */   public final long glTexCoord4dv;
/*      */   public final long glTexCoordPointer;
/*      */   public final long glTexEnvi;
/*      */   public final long glTexEnviv;
/*      */   public final long glTexEnvf;
/*      */   public final long glTexEnvfv;
/*      */   public final long glTexGeni;
/*      */   public final long glTexGeniv;
/*      */   public final long glTexGenf;
/*      */   public final long glTexGenfv;
/*      */   public final long glTexGend;
/*      */   public final long glTexGendv;
/*      */   public final long glTranslatef;
/*      */   public final long glTranslated;
/*      */   public final long glVertex2f;
/*      */   public final long glVertex2s;
/*      */   public final long glVertex2i;
/*      */   public final long glVertex2d;
/*      */   public final long glVertex2fv;
/*      */   public final long glVertex2sv;
/*      */   public final long glVertex2iv;
/*      */   public final long glVertex2dv;
/*      */   public final long glVertex3f;
/*      */   public final long glVertex3s;
/*      */   public final long glVertex3i;
/*      */   public final long glVertex3d;
/*      */   public final long glVertex3fv;
/*      */   public final long glVertex3sv;
/*      */   public final long glVertex3iv;
/*      */   public final long glVertex3dv;
/*      */   public final long glVertex4f;
/*      */   public final long glVertex4s;
/*      */   public final long glVertex4i;
/*      */   public final long glVertex4d;
/*      */   public final long glVertex4fv;
/*      */   public final long glVertex4sv;
/*      */   public final long glVertex4iv;
/*      */   public final long glVertex4dv;
/*      */   public final long glVertexPointer;
/*      */   public final long glEnable;
/*      */   public final long glDisable;
/*      */   public final long glBindTexture;
/*      */   public final long glBlendFunc;
/*      */   public final long glClear;
/*      */   public final long glClearColor;
/*      */   public final long glClearDepth;
/*      */   public final long glClearStencil;
/*      */   public final long glColorMask;
/*      */   public final long glCullFace;
/*      */   public final long glDepthFunc;
/*      */   public final long glDepthMask;
/*      */   public final long glDepthRange;
/*      */   public final long glDrawArrays;
/*      */   public final long glDrawBuffer;
/*      */   public final long glDrawElements;
/*      */   public final long glFinish;
/*      */   public final long glFlush;
/*      */   public final long glFrontFace;
/*      */   public final long glGenTextures;
/*      */   public final long glDeleteTextures;
/*      */   public final long glGetBooleanv;
/*      */   public final long glGetFloatv;
/*      */   public final long glGetIntegerv;
/*      */   public final long glGetDoublev;
/*      */   public final long glGetError;
/*      */   public final long glGetPointerv;
/*      */   public final long glGetString;
/*      */   public final long glGetTexImage;
/*      */   public final long glGetTexLevelParameteriv;
/*      */   public final long glGetTexLevelParameterfv;
/*      */   public final long glGetTexParameteriv;
/*      */   public final long glGetTexParameterfv;
/*      */   public final long glHint;
/*      */   public final long glIsEnabled;
/*      */   public final long glIsTexture;
/*      */   public final long glLineWidth;
/*      */   public final long glLogicOp;
/*      */   public final long glPixelStorei;
/*      */   public final long glPixelStoref;
/*      */   public final long glPointSize;
/*      */   public final long glPolygonMode;
/*      */   public final long glPolygonOffset;
/*      */   public final long glReadBuffer;
/*      */   public final long glReadPixels;
/*      */   public final long glScissor;
/*      */   public final long glStencilFunc;
/*      */   public final long glStencilMask;
/*      */   public final long glStencilOp;
/*      */   public final long glTexImage1D;
/*      */   public final long glTexImage2D;
/*      */   public final long glCopyTexImage1D;
/*      */   public final long glCopyTexImage2D;
/*      */   public final long glCopyTexSubImage1D;
/*      */   public final long glCopyTexSubImage2D;
/*      */   public final long glTexParameteri;
/*      */   public final long glTexParameteriv;
/*      */   public final long glTexParameterf;
/*      */   public final long glTexParameterfv;
/*      */   public final long glTexSubImage1D;
/*      */   public final long glTexSubImage2D;
/*      */   public final long glViewport;
/*      */   public final long glTexImage3D;
/*      */   public final long glTexSubImage3D;
/*      */   public final long glCopyTexSubImage3D;
/*      */   public final long glDrawRangeElements;
/*      */   public final long glClientActiveTexture;
/*      */   public final long glMultiTexCoord1f;
/*      */   public final long glMultiTexCoord1s;
/*      */   public final long glMultiTexCoord1i;
/*      */   public final long glMultiTexCoord1d;
/*      */   public final long glMultiTexCoord1fv;
/*      */   public final long glMultiTexCoord1sv;
/*      */   public final long glMultiTexCoord1iv;
/*      */   public final long glMultiTexCoord1dv;
/*      */   public final long glMultiTexCoord2f;
/*      */   public final long glMultiTexCoord2s;
/*      */   public final long glMultiTexCoord2i;
/*      */   public final long glMultiTexCoord2d;
/*      */   public final long glMultiTexCoord2fv;
/*      */   public final long glMultiTexCoord2sv;
/*      */   public final long glMultiTexCoord2iv;
/*      */   public final long glMultiTexCoord2dv;
/*      */   public final long glMultiTexCoord3f;
/*      */   public final long glMultiTexCoord3s;
/*      */   public final long glMultiTexCoord3i;
/*      */   public final long glMultiTexCoord3d;
/*      */   public final long glMultiTexCoord3fv;
/*      */   public final long glMultiTexCoord3sv;
/*      */   public final long glMultiTexCoord3iv;
/*      */   public final long glMultiTexCoord3dv;
/*      */   public final long glMultiTexCoord4f;
/*      */   public final long glMultiTexCoord4s;
/*      */   public final long glMultiTexCoord4i;
/*      */   public final long glMultiTexCoord4d;
/*      */   public final long glMultiTexCoord4fv;
/*      */   public final long glMultiTexCoord4sv;
/*      */   public final long glMultiTexCoord4iv;
/*      */   public final long glMultiTexCoord4dv;
/*      */   public final long glLoadTransposeMatrixf;
/*      */   public final long glLoadTransposeMatrixd;
/*      */   public final long glMultTransposeMatrixf;
/*      */   public final long glMultTransposeMatrixd;
/*      */   public final long glCompressedTexImage3D;
/*      */   public final long glCompressedTexImage2D;
/*      */   public final long glCompressedTexImage1D;
/*      */   public final long glCompressedTexSubImage3D;
/*      */   public final long glCompressedTexSubImage2D;
/*      */   public final long glCompressedTexSubImage1D;
/*      */   public final long glGetCompressedTexImage;
/*      */   public final long glSampleCoverage;
/*      */   public final long glActiveTexture;
/*      */   public final long glFogCoordf;
/*      */   public final long glFogCoordd;
/*      */   public final long glFogCoordfv;
/*      */   public final long glFogCoorddv;
/*      */   public final long glFogCoordPointer;
/*      */   public final long glSecondaryColor3b;
/*      */   public final long glSecondaryColor3s;
/*      */   public final long glSecondaryColor3i;
/*      */   public final long glSecondaryColor3f;
/*      */   public final long glSecondaryColor3d;
/*      */   public final long glSecondaryColor3ub;
/*      */   public final long glSecondaryColor3us;
/*      */   public final long glSecondaryColor3ui;
/*      */   public final long glSecondaryColor3bv;
/*      */   public final long glSecondaryColor3sv;
/*      */   public final long glSecondaryColor3iv;
/*      */   public final long glSecondaryColor3fv;
/*      */   public final long glSecondaryColor3dv;
/*      */   public final long glSecondaryColor3ubv;
/*      */   public final long glSecondaryColor3usv;
/*      */   public final long glSecondaryColor3uiv;
/*      */   public final long glSecondaryColorPointer;
/*      */   public final long glWindowPos2i;
/*      */   public final long glWindowPos2s;
/*      */   public final long glWindowPos2f;
/*      */   public final long glWindowPos2d;
/*      */   public final long glWindowPos2iv;
/*      */   public final long glWindowPos2sv;
/*      */   public final long glWindowPos2fv;
/*      */   public final long glWindowPos2dv;
/*      */   public final long glWindowPos3i;
/*      */   public final long glWindowPos3s;
/*      */   public final long glWindowPos3f;
/*      */   public final long glWindowPos3d;
/*      */   public final long glWindowPos3iv;
/*      */   public final long glWindowPos3sv;
/*      */   public final long glWindowPos3fv;
/*      */   public final long glWindowPos3dv;
/*      */   public final long glBlendColor;
/*      */   public final long glBlendEquation;
/*      */   public final long glMultiDrawArrays;
/*      */   public final long glMultiDrawElements;
/*      */   public final long glPointParameterf;
/*      */   public final long glPointParameteri;
/*      */   public final long glPointParameterfv;
/*      */   public final long glPointParameteriv;
/*      */   public final long glBlendFuncSeparate;
/*      */   public final long glBindBuffer;
/*      */   public final long glDeleteBuffers;
/*      */   public final long glGenBuffers;
/*      */   public final long glIsBuffer;
/*      */   public final long glBufferData;
/*      */   public final long glBufferSubData;
/*      */   public final long glGetBufferSubData;
/*      */   public final long glMapBuffer;
/*      */   public final long glUnmapBuffer;
/*      */   public final long glGetBufferParameteriv;
/*      */   public final long glGetBufferPointerv;
/*      */   public final long glGenQueries;
/*      */   public final long glDeleteQueries;
/*      */   public final long glIsQuery;
/*      */   public final long glBeginQuery;
/*      */   public final long glEndQuery;
/*      */   public final long glGetQueryiv;
/*      */   public final long glGetQueryObjectiv;
/*      */   public final long glGetQueryObjectuiv;
/*      */   public final long glCreateProgram;
/*      */   public final long glDeleteProgram;
/*      */   public final long glIsProgram;
/*      */   public final long glCreateShader;
/*      */   public final long glDeleteShader;
/*      */   public final long glIsShader;
/*      */   public final long glAttachShader;
/*      */   public final long glDetachShader;
/*      */   public final long glShaderSource;
/*      */   public final long glCompileShader;
/*      */   public final long glLinkProgram;
/*      */   public final long glUseProgram;
/*      */   public final long glValidateProgram;
/*      */   public final long glUniform1f;
/*      */   public final long glUniform2f;
/*      */   public final long glUniform3f;
/*      */   public final long glUniform4f;
/*      */   public final long glUniform1i;
/*      */   public final long glUniform2i;
/*      */   public final long glUniform3i;
/*      */   public final long glUniform4i;
/*      */   public final long glUniform1fv;
/*      */   public final long glUniform2fv;
/*      */   public final long glUniform3fv;
/*      */   public final long glUniform4fv;
/*      */   public final long glUniform1iv;
/*      */   public final long glUniform2iv;
/*      */   public final long glUniform3iv;
/*      */   public final long glUniform4iv;
/*      */   public final long glUniformMatrix2fv;
/*      */   public final long glUniformMatrix3fv;
/*      */   public final long glUniformMatrix4fv;
/*      */   public final long glGetShaderiv;
/*      */   public final long glGetProgramiv;
/*      */   public final long glGetShaderInfoLog;
/*      */   public final long glGetProgramInfoLog;
/*      */   public final long glGetAttachedShaders;
/*      */   public final long glGetUniformLocation;
/*      */   public final long glGetActiveUniform;
/*      */   public final long glGetUniformfv;
/*      */   public final long glGetUniformiv;
/*      */   public final long glGetShaderSource;
/*      */   public final long glVertexAttrib1f;
/*      */   public final long glVertexAttrib1s;
/*      */   public final long glVertexAttrib1d;
/*      */   public final long glVertexAttrib2f;
/*      */   public final long glVertexAttrib2s;
/*      */   public final long glVertexAttrib2d;
/*      */   public final long glVertexAttrib3f;
/*      */   public final long glVertexAttrib3s;
/*      */   public final long glVertexAttrib3d;
/*      */   public final long glVertexAttrib4f;
/*      */   public final long glVertexAttrib4s;
/*      */   public final long glVertexAttrib4d;
/*      */   public final long glVertexAttrib4Nub;
/*      */   public final long glVertexAttrib1fv;
/*      */   public final long glVertexAttrib1sv;
/*      */   public final long glVertexAttrib1dv;
/*      */   public final long glVertexAttrib2fv;
/*      */   public final long glVertexAttrib2sv;
/*      */   public final long glVertexAttrib2dv;
/*      */   public final long glVertexAttrib3fv;
/*      */   public final long glVertexAttrib3sv;
/*      */   public final long glVertexAttrib3dv;
/*      */   public final long glVertexAttrib4fv;
/*      */   public final long glVertexAttrib4sv;
/*      */   public final long glVertexAttrib4dv;
/*      */   public final long glVertexAttrib4iv;
/*      */   public final long glVertexAttrib4bv;
/*      */   public final long glVertexAttrib4ubv;
/*      */   public final long glVertexAttrib4usv;
/*      */   public final long glVertexAttrib4uiv;
/*      */   public final long glVertexAttrib4Nbv;
/*      */   public final long glVertexAttrib4Nsv;
/*      */   public final long glVertexAttrib4Niv;
/*      */   public final long glVertexAttrib4Nubv;
/*      */   public final long glVertexAttrib4Nusv;
/*      */   public final long glVertexAttrib4Nuiv;
/*      */   public final long glVertexAttribPointer;
/*      */   public final long glEnableVertexAttribArray;
/*      */   public final long glDisableVertexAttribArray;
/*      */   public final long glBindAttribLocation;
/*      */   public final long glGetActiveAttrib;
/*      */   public final long glGetAttribLocation;
/*      */   public final long glGetVertexAttribiv;
/*      */   public final long glGetVertexAttribfv;
/*      */   public final long glGetVertexAttribdv;
/*      */   public final long glGetVertexAttribPointerv;
/*      */   public final long glDrawBuffers;
/*      */   public final long glBlendEquationSeparate;
/*      */   public final long glStencilOpSeparate;
/*      */   public final long glStencilFuncSeparate;
/*      */   public final long glStencilMaskSeparate;
/*      */   public final long glUniformMatrix2x3fv;
/*      */   public final long glUniformMatrix3x2fv;
/*      */   public final long glUniformMatrix2x4fv;
/*      */   public final long glUniformMatrix4x2fv;
/*      */   public final long glUniformMatrix3x4fv;
/*      */   public final long glUniformMatrix4x3fv;
/*      */   public final long glGetStringi;
/*      */   public final long glClearBufferiv;
/*      */   public final long glClearBufferuiv;
/*      */   public final long glClearBufferfv;
/*      */   public final long glClearBufferfi;
/*      */   public final long glVertexAttribI1i;
/*      */   public final long glVertexAttribI2i;
/*      */   public final long glVertexAttribI3i;
/*      */   public final long glVertexAttribI4i;
/*      */   public final long glVertexAttribI1ui;
/*      */   public final long glVertexAttribI2ui;
/*      */   public final long glVertexAttribI3ui;
/*      */   public final long glVertexAttribI4ui;
/*      */   public final long glVertexAttribI1iv;
/*      */   public final long glVertexAttribI2iv;
/*      */   public final long glVertexAttribI3iv;
/*      */   public final long glVertexAttribI4iv;
/*      */   public final long glVertexAttribI1uiv;
/*      */   public final long glVertexAttribI2uiv;
/*      */   public final long glVertexAttribI3uiv;
/*      */   public final long glVertexAttribI4uiv;
/*      */   public final long glVertexAttribI4bv;
/*      */   public final long glVertexAttribI4sv;
/*      */   public final long glVertexAttribI4ubv;
/*      */   public final long glVertexAttribI4usv;
/*      */   public final long glVertexAttribIPointer;
/*      */   public final long glGetVertexAttribIiv;
/*      */   public final long glGetVertexAttribIuiv;
/*      */   public final long glUniform1ui;
/*      */   public final long glUniform2ui;
/*      */   public final long glUniform3ui;
/*      */   public final long glUniform4ui;
/*      */   public final long glUniform1uiv;
/*      */   public final long glUniform2uiv;
/*      */   public final long glUniform3uiv;
/*      */   public final long glUniform4uiv;
/*      */   public final long glGetUniformuiv;
/*      */   public final long glBindFragDataLocation;
/*      */   public final long glGetFragDataLocation;
/*      */   public final long glBeginConditionalRender;
/*      */   public final long glEndConditionalRender;
/*      */   public final long glMapBufferRange;
/*      */   public final long glFlushMappedBufferRange;
/*      */   public final long glClampColor;
/*      */   public final long glIsRenderbuffer;
/*      */   public final long glBindRenderbuffer;
/*      */   public final long glDeleteRenderbuffers;
/*      */   public final long glGenRenderbuffers;
/*      */   public final long glRenderbufferStorage;
/*      */   public final long glRenderbufferStorageMultisample;
/*      */   public final long glGetRenderbufferParameteriv;
/*      */   public final long glIsFramebuffer;
/*      */   public final long glBindFramebuffer;
/*      */   public final long glDeleteFramebuffers;
/*      */   public final long glGenFramebuffers;
/*      */   public final long glCheckFramebufferStatus;
/*      */   public final long glFramebufferTexture1D;
/*      */   public final long glFramebufferTexture2D;
/*      */   public final long glFramebufferTexture3D;
/*      */   public final long glFramebufferTextureLayer;
/*      */   public final long glFramebufferRenderbuffer;
/*      */   public final long glGetFramebufferAttachmentParameteriv;
/*      */   public final long glBlitFramebuffer;
/*      */   public final long glGenerateMipmap;
/*      */   public final long glTexParameterIiv;
/*      */   public final long glTexParameterIuiv;
/*      */   public final long glGetTexParameterIiv;
/*      */   public final long glGetTexParameterIuiv;
/*      */   public final long glColorMaski;
/*      */   public final long glGetBooleani_v;
/*      */   public final long glGetIntegeri_v;
/*      */   public final long glEnablei;
/*      */   public final long glDisablei;
/*      */   public final long glIsEnabledi;
/*      */   public final long glBindBufferRange;
/*      */   public final long glBindBufferBase;
/*      */   public final long glBeginTransformFeedback;
/*      */   public final long glEndTransformFeedback;
/*      */   public final long glTransformFeedbackVaryings;
/*      */   public final long glGetTransformFeedbackVarying;
/*      */   public final long glBindVertexArray;
/*      */   public final long glDeleteVertexArrays;
/*      */   public final long glGenVertexArrays;
/*      */   public final long glIsVertexArray;
/*      */   public final long glDrawArraysInstanced;
/*      */   public final long glDrawElementsInstanced;
/*      */   public final long glCopyBufferSubData;
/*      */   public final long glPrimitiveRestartIndex;
/*      */   public final long glTexBuffer;
/*      */   public final long glGetUniformIndices;
/*      */   public final long glGetActiveUniformsiv;
/*      */   public final long glGetActiveUniformName;
/*      */   public final long glGetUniformBlockIndex;
/*      */   public final long glGetActiveUniformBlockiv;
/*      */   public final long glGetActiveUniformBlockName;
/*      */   public final long glUniformBlockBinding;
/*      */   public final long glGetBufferParameteri64v;
/*      */   public final long glDrawElementsBaseVertex;
/*      */   public final long glDrawRangeElementsBaseVertex;
/*      */   public final long glDrawElementsInstancedBaseVertex;
/*      */   public final long glMultiDrawElementsBaseVertex;
/*      */   public final long glProvokingVertex;
/*      */   public final long glTexImage2DMultisample;
/*      */   public final long glTexImage3DMultisample;
/*      */   public final long glGetMultisamplefv;
/*      */   public final long glSampleMaski;
/*      */   public final long glFramebufferTexture;
/*      */   public final long glFenceSync;
/*      */   public final long glIsSync;
/*      */   public final long glDeleteSync;
/*      */   public final long glClientWaitSync;
/*      */   public final long glWaitSync;
/*      */   public final long glGetInteger64v;
/*      */   public final long glGetInteger64i_v;
/*      */   public final long glGetSynciv;
/*      */   public final long glVertexP2ui;
/*      */   public final long glVertexP3ui;
/*      */   public final long glVertexP4ui;
/*      */   public final long glVertexP2uiv;
/*      */   public final long glVertexP3uiv;
/*      */   public final long glVertexP4uiv;
/*      */   public final long glTexCoordP1ui;
/*      */   public final long glTexCoordP2ui;
/*      */   public final long glTexCoordP3ui;
/*      */   public final long glTexCoordP4ui;
/*      */   public final long glTexCoordP1uiv;
/*      */   public final long glTexCoordP2uiv;
/*      */   public final long glTexCoordP3uiv;
/*      */   public final long glTexCoordP4uiv;
/*      */   public final long glMultiTexCoordP1ui;
/*      */   public final long glMultiTexCoordP2ui;
/*      */   public final long glMultiTexCoordP3ui;
/*      */   public final long glMultiTexCoordP4ui;
/*      */   public final long glMultiTexCoordP1uiv;
/*      */   public final long glMultiTexCoordP2uiv;
/*      */   public final long glMultiTexCoordP3uiv;
/*      */   public final long glMultiTexCoordP4uiv;
/*      */   public final long glNormalP3ui;
/*      */   public final long glNormalP3uiv;
/*      */   public final long glColorP3ui;
/*      */   public final long glColorP4ui;
/*      */   public final long glColorP3uiv;
/*      */   public final long glColorP4uiv;
/*      */   public final long glSecondaryColorP3ui;
/*      */   public final long glSecondaryColorP3uiv;
/*      */   public final long glBindFragDataLocationIndexed;
/*      */   public final long glGetFragDataIndex;
/*      */   public final long glGenSamplers;
/*      */   public final long glDeleteSamplers;
/*      */   public final long glIsSampler;
/*      */   public final long glBindSampler;
/*      */   public final long glSamplerParameteri;
/*      */   public final long glSamplerParameterf;
/*      */   public final long glSamplerParameteriv;
/*      */   public final long glSamplerParameterfv;
/*      */   public final long glSamplerParameterIiv;
/*      */   public final long glSamplerParameterIuiv;
/*      */   public final long glGetSamplerParameteriv;
/*      */   public final long glGetSamplerParameterfv;
/*      */   public final long glGetSamplerParameterIiv;
/*      */   public final long glGetSamplerParameterIuiv;
/*      */   public final long glQueryCounter;
/*      */   public final long glGetQueryObjecti64v;
/*      */   public final long glGetQueryObjectui64v;
/*      */   public final long glVertexAttribDivisor;
/*      */   public final long glVertexAttribP1ui;
/*      */   public final long glVertexAttribP2ui;
/*      */   public final long glVertexAttribP3ui;
/*      */   public final long glVertexAttribP4ui;
/*      */   public final long glVertexAttribP1uiv;
/*      */   public final long glVertexAttribP2uiv;
/*      */   public final long glVertexAttribP3uiv;
/*      */   public final long glVertexAttribP4uiv;
/*      */   public final long glBlendEquationi;
/*      */   public final long glBlendEquationSeparatei;
/*      */   public final long glBlendFunci;
/*      */   public final long glBlendFuncSeparatei;
/*      */   public final long glDrawArraysIndirect;
/*      */   public final long glDrawElementsIndirect;
/*      */   public final long glUniform1d;
/*      */   public final long glUniform2d;
/*      */   public final long glUniform3d;
/*      */   public final long glUniform4d;
/*      */   public final long glUniform1dv;
/*      */   public final long glUniform2dv;
/*      */   public final long glUniform3dv;
/*      */   public final long glUniform4dv;
/*      */   public final long glUniformMatrix2dv;
/*      */   public final long glUniformMatrix3dv;
/*      */   public final long glUniformMatrix4dv;
/*      */   public final long glUniformMatrix2x3dv;
/*      */   public final long glUniformMatrix2x4dv;
/*      */   public final long glUniformMatrix3x2dv;
/*      */   public final long glUniformMatrix3x4dv;
/*      */   public final long glUniformMatrix4x2dv;
/*      */   public final long glUniformMatrix4x3dv;
/*      */   public final long glGetUniformdv;
/*      */   public final long glMinSampleShading;
/*      */   public final long glGetSubroutineUniformLocation;
/*      */   public final long glGetSubroutineIndex;
/*      */   public final long glGetActiveSubroutineUniformiv;
/*      */   public final long glGetActiveSubroutineUniformName;
/*      */   public final long glGetActiveSubroutineName;
/*      */   public final long glUniformSubroutinesuiv;
/*      */   public final long glGetUniformSubroutineuiv;
/*      */   public final long glGetProgramStageiv;
/*      */   public final long glPatchParameteri;
/*      */   public final long glPatchParameterfv;
/*      */   public final long glBindTransformFeedback;
/*      */   public final long glDeleteTransformFeedbacks;
/*      */   public final long glGenTransformFeedbacks;
/*      */   public final long glIsTransformFeedback;
/*      */   public final long glPauseTransformFeedback;
/*      */   public final long glResumeTransformFeedback;
/*      */   public final long glDrawTransformFeedback;
/*      */   public final long glDrawTransformFeedbackStream;
/*      */   public final long glBeginQueryIndexed;
/*      */   public final long glEndQueryIndexed;
/*      */   public final long glGetQueryIndexediv;
/*      */   public final long glReleaseShaderCompiler;
/*      */   public final long glShaderBinary;
/*      */   public final long glGetShaderPrecisionFormat;
/*      */   public final long glDepthRangef;
/*      */   public final long glClearDepthf;
/*      */   public final long glGetProgramBinary;
/*      */   public final long glProgramBinary;
/*      */   public final long glProgramParameteri;
/*      */   public final long glUseProgramStages;
/*      */   public final long glActiveShaderProgram;
/*      */   public final long glCreateShaderProgramv;
/*      */   public final long glBindProgramPipeline;
/*      */   public final long glDeleteProgramPipelines;
/*      */   public final long glGenProgramPipelines;
/*      */   public final long glIsProgramPipeline;
/*      */   public final long glGetProgramPipelineiv;
/*      */   public final long glProgramUniform1i;
/*      */   public final long glProgramUniform2i;
/*      */   public final long glProgramUniform3i;
/*      */   public final long glProgramUniform4i;
/*      */   public final long glProgramUniform1ui;
/*      */   public final long glProgramUniform2ui;
/*      */   public final long glProgramUniform3ui;
/*      */   public final long glProgramUniform4ui;
/*      */   public final long glProgramUniform1f;
/*      */   public final long glProgramUniform2f;
/*      */   public final long glProgramUniform3f;
/*      */   public final long glProgramUniform4f;
/*      */   public final long glProgramUniform1d;
/*      */   public final long glProgramUniform2d;
/*      */   public final long glProgramUniform3d;
/*      */   public final long glProgramUniform4d;
/*      */   public final long glProgramUniform1iv;
/*      */   public final long glProgramUniform2iv;
/*      */   public final long glProgramUniform3iv;
/*      */   public final long glProgramUniform4iv;
/*      */   public final long glProgramUniform1uiv;
/*      */   public final long glProgramUniform2uiv;
/*      */   public final long glProgramUniform3uiv;
/*      */   public final long glProgramUniform4uiv;
/*      */   public final long glProgramUniform1fv;
/*      */   public final long glProgramUniform2fv;
/*      */   public final long glProgramUniform3fv;
/*      */   public final long glProgramUniform4fv;
/*      */   public final long glProgramUniform1dv;
/*      */   public final long glProgramUniform2dv;
/*      */   public final long glProgramUniform3dv;
/*      */   public final long glProgramUniform4dv;
/*      */   public final long glProgramUniformMatrix2fv;
/*      */   public final long glProgramUniformMatrix3fv;
/*      */   public final long glProgramUniformMatrix4fv;
/*      */   public final long glProgramUniformMatrix2dv;
/*      */   public final long glProgramUniformMatrix3dv;
/*      */   public final long glProgramUniformMatrix4dv;
/*      */   public final long glProgramUniformMatrix2x3fv;
/*      */   public final long glProgramUniformMatrix3x2fv;
/*      */   public final long glProgramUniformMatrix2x4fv;
/*      */   public final long glProgramUniformMatrix4x2fv;
/*      */   public final long glProgramUniformMatrix3x4fv;
/*      */   public final long glProgramUniformMatrix4x3fv;
/*      */   public final long glProgramUniformMatrix2x3dv;
/*      */   public final long glProgramUniformMatrix3x2dv;
/*      */   public final long glProgramUniformMatrix2x4dv;
/*      */   public final long glProgramUniformMatrix4x2dv;
/*      */   public final long glProgramUniformMatrix3x4dv;
/*      */   public final long glProgramUniformMatrix4x3dv;
/*      */   public final long glValidateProgramPipeline;
/*      */   public final long glGetProgramPipelineInfoLog;
/*      */   public final long glVertexAttribL1d;
/*      */   public final long glVertexAttribL2d;
/*      */   public final long glVertexAttribL3d;
/*      */   public final long glVertexAttribL4d;
/*      */   public final long glVertexAttribL1dv;
/*      */   public final long glVertexAttribL2dv;
/*      */   public final long glVertexAttribL3dv;
/*      */   public final long glVertexAttribL4dv;
/*      */   public final long glVertexAttribLPointer;
/*      */   public final long glGetVertexAttribLdv;
/*      */   public final long glViewportArrayv;
/*      */   public final long glViewportIndexedf;
/*      */   public final long glViewportIndexedfv;
/*      */   public final long glScissorArrayv;
/*      */   public final long glScissorIndexed;
/*      */   public final long glScissorIndexedv;
/*      */   public final long glDepthRangeArrayv;
/*      */   public final long glDepthRangeIndexed;
/*      */   public final long glGetFloati_v;
/*      */   public final long glGetDoublei_v;
/*      */   public final long glGetActiveAtomicCounterBufferiv;
/*      */   public final long glTexStorage1D;
/*      */   public final long glTexStorage2D;
/*      */   public final long glTexStorage3D;
/*      */   public final long glDrawTransformFeedbackInstanced;
/*      */   public final long glDrawTransformFeedbackStreamInstanced;
/*      */   public final long glDrawArraysInstancedBaseInstance;
/*      */   public final long glDrawElementsInstancedBaseInstance;
/*      */   public final long glDrawElementsInstancedBaseVertexBaseInstance;
/*      */   public final long glBindImageTexture;
/*      */   public final long glMemoryBarrier;
/*      */   public final long glGetInternalformativ;
/*      */   public final long glClearBufferData;
/*      */   public final long glClearBufferSubData;
/*      */   public final long glDispatchCompute;
/*      */   public final long glDispatchComputeIndirect;
/*      */   public final long glCopyImageSubData;
/*      */   public final long glDebugMessageControl;
/*      */   public final long glDebugMessageInsert;
/*      */   public final long glDebugMessageCallback;
/*      */   public final long glGetDebugMessageLog;
/*      */   public final long glPushDebugGroup;
/*      */   public final long glPopDebugGroup;
/*      */   public final long glObjectLabel;
/*      */   public final long glGetObjectLabel;
/*      */   public final long glObjectPtrLabel;
/*      */   public final long glGetObjectPtrLabel;
/*      */   public final long glFramebufferParameteri;
/*      */   public final long glGetFramebufferParameteriv;
/*      */   public final long glGetInternalformati64v;
/*      */   public final long glInvalidateTexSubImage;
/*      */   public final long glInvalidateTexImage;
/*      */   public final long glInvalidateBufferSubData;
/*      */   public final long glInvalidateBufferData;
/*      */   public final long glInvalidateFramebuffer;
/*      */   public final long glInvalidateSubFramebuffer;
/*      */   public final long glMultiDrawArraysIndirect;
/*      */   public final long glMultiDrawElementsIndirect;
/*      */   public final long glGetProgramInterfaceiv;
/*      */   public final long glGetProgramResourceIndex;
/*      */   public final long glGetProgramResourceName;
/*      */   public final long glGetProgramResourceiv;
/*      */   public final long glGetProgramResourceLocation;
/*      */   public final long glGetProgramResourceLocationIndex;
/*      */   public final long glShaderStorageBlockBinding;
/*      */   public final long glTexBufferRange;
/*      */   public final long glTexStorage2DMultisample;
/*      */   public final long glTexStorage3DMultisample;
/*      */   public final long glTextureView;
/*      */   public final long glBindVertexBuffer;
/*      */   public final long glVertexAttribFormat;
/*      */   public final long glVertexAttribIFormat;
/*      */   public final long glVertexAttribLFormat;
/*      */   public final long glVertexAttribBinding;
/*      */   public final long glVertexBindingDivisor;
/*      */   public final long glBufferStorage;
/*      */   public final long glClearTexSubImage;
/*      */   public final long glClearTexImage;
/*      */   public final long glBindBuffersBase;
/*      */   public final long glBindBuffersRange;
/*      */   public final long glBindTextures;
/*      */   public final long glBindSamplers;
/*      */   public final long glBindImageTextures;
/*      */   public final long glBindVertexBuffers;
/*      */   public final long glGetnMapdv;
/*      */   public final long glGetnMapfv;
/*      */   public final long glGetnMapiv;
/*      */   public final long glGetnPixelMapfv;
/*      */   public final long glGetnPixelMapuiv;
/*      */   public final long glGetnPixelMapusv;
/*      */   public final long glGetnPolygonStipple;
/*      */   public final long glGetnColorTable;
/*      */   public final long glGetnConvolutionFilter;
/*      */   public final long glGetnSeparableFilter;
/*      */   public final long glGetnHistogram;
/*      */   public final long glGetnMinmax;
/*      */   public final long glClipControl;
/*      */   public final long glCreateTransformFeedbacks;
/*      */   public final long glTransformFeedbackBufferBase;
/*      */   public final long glTransformFeedbackBufferRange;
/*      */   public final long glGetTransformFeedbackiv;
/*      */   public final long glGetTransformFeedbacki_v;
/*      */   public final long glGetTransformFeedbacki64_v;
/*      */   public final long glCreateBuffers;
/*      */   public final long glNamedBufferStorage;
/*      */   public final long glNamedBufferData;
/*      */   public final long glNamedBufferSubData;
/*      */   public final long glCopyNamedBufferSubData;
/*      */   public final long glClearNamedBufferData;
/*      */   public final long glClearNamedBufferSubData;
/*      */   public final long glMapNamedBuffer;
/*      */   public final long glMapNamedBufferRange;
/*      */   public final long glUnmapNamedBuffer;
/*      */   public final long glFlushMappedNamedBufferRange;
/*      */   public final long glGetNamedBufferParameteriv;
/*      */   public final long glGetNamedBufferParameteri64v;
/*      */   public final long glGetNamedBufferPointerv;
/*      */   public final long glGetNamedBufferSubData;
/*      */   public final long glCreateFramebuffers;
/*      */   public final long glNamedFramebufferRenderbuffer;
/*      */   public final long glNamedFramebufferParameteri;
/*      */   public final long glNamedFramebufferTexture;
/*      */   public final long glNamedFramebufferTextureLayer;
/*      */   public final long glNamedFramebufferDrawBuffer;
/*      */   public final long glNamedFramebufferDrawBuffers;
/*      */   public final long glNamedFramebufferReadBuffer;
/*      */   public final long glInvalidateNamedFramebufferData;
/*      */   public final long glInvalidateNamedFramebufferSubData;
/*      */   public final long glClearNamedFramebufferiv;
/*      */   public final long glClearNamedFramebufferuiv;
/*      */   public final long glClearNamedFramebufferfv;
/*      */   public final long glClearNamedFramebufferfi;
/*      */   public final long glBlitNamedFramebuffer;
/*      */   public final long glCheckNamedFramebufferStatus;
/*      */   public final long glGetNamedFramebufferParameteriv;
/*      */   public final long glGetNamedFramebufferAttachmentParameteriv;
/*      */   public final long glCreateRenderbuffers;
/*      */   public final long glNamedRenderbufferStorage;
/*      */   public final long glNamedRenderbufferStorageMultisample;
/*      */   public final long glGetNamedRenderbufferParameteriv;
/*      */   public final long glCreateTextures;
/*      */   public final long glTextureBuffer;
/*      */   public final long glTextureBufferRange;
/*      */   public final long glTextureStorage1D;
/*      */   public final long glTextureStorage2D;
/*      */   public final long glTextureStorage3D;
/*      */   public final long glTextureStorage2DMultisample;
/*      */   public final long glTextureStorage3DMultisample;
/*      */   public final long glTextureSubImage1D;
/*      */   public final long glTextureSubImage2D;
/*      */   public final long glTextureSubImage3D;
/*      */   public final long glCompressedTextureSubImage1D;
/*      */   public final long glCompressedTextureSubImage2D;
/*      */   public final long glCompressedTextureSubImage3D;
/*      */   public final long glCopyTextureSubImage1D;
/*      */   public final long glCopyTextureSubImage2D;
/*      */   public final long glCopyTextureSubImage3D;
/*      */   public final long glTextureParameterf;
/*      */   public final long glTextureParameterfv;
/*      */   public final long glTextureParameteri;
/*      */   public final long glTextureParameterIiv;
/*      */   public final long glTextureParameterIuiv;
/*      */   public final long glTextureParameteriv;
/*      */   public final long glGenerateTextureMipmap;
/*      */   public final long glBindTextureUnit;
/*      */   public final long glGetTextureImage;
/*      */   public final long glGetCompressedTextureImage;
/*      */   public final long glGetTextureLevelParameterfv;
/*      */   public final long glGetTextureLevelParameteriv;
/*      */   public final long glGetTextureParameterfv;
/*      */   public final long glGetTextureParameterIiv;
/*      */   public final long glGetTextureParameterIuiv;
/*      */   public final long glGetTextureParameteriv;
/*      */   public final long glCreateVertexArrays;
/*      */   public final long glDisableVertexArrayAttrib;
/*      */   public final long glEnableVertexArrayAttrib;
/*      */   public final long glVertexArrayElementBuffer;
/*      */   public final long glVertexArrayVertexBuffer;
/*      */   public final long glVertexArrayVertexBuffers;
/*      */   public final long glVertexArrayAttribFormat;
/*      */   public final long glVertexArrayAttribIFormat;
/*      */   public final long glVertexArrayAttribLFormat;
/*      */   public final long glVertexArrayAttribBinding;
/*      */   public final long glVertexArrayBindingDivisor;
/*      */   public final long glGetVertexArrayiv;
/*      */   public final long glGetVertexArrayIndexediv;
/*      */   public final long glGetVertexArrayIndexed64iv;
/*      */   public final long glCreateSamplers;
/*      */   public final long glCreateProgramPipelines;
/*      */   public final long glCreateQueries;
/*      */   public final long glGetQueryBufferObjectiv;
/*      */   public final long glGetQueryBufferObjectuiv;
/*      */   public final long glGetQueryBufferObjecti64v;
/*      */   public final long glGetQueryBufferObjectui64v;
/*      */   public final long glMemoryBarrierByRegion;
/*      */   public final long glGetTextureSubImage;
/*      */   public final long glGetCompressedTextureSubImage;
/*      */   public final long glTextureBarrier;
/*      */   public final long glGetGraphicsResetStatus;
/*      */   public final long glGetnTexImage;
/*      */   public final long glReadnPixels;
/*      */   public final long glGetnCompressedTexImage;
/*      */   public final long glGetnUniformfv;
/*      */   public final long glGetnUniformdv;
/*      */   public final long glGetnUniformiv;
/*      */   public final long glGetnUniformuiv;
/*      */   public final long glMultiDrawArraysIndirectCount;
/*      */   public final long glMultiDrawElementsIndirectCount;
/*      */   public final long glPolygonOffsetClamp;
/*      */   public final long glSpecializeShader;
/*      */   public final long glDebugMessageEnableAMD;
/*      */   public final long glDebugMessageInsertAMD;
/*      */   public final long glDebugMessageCallbackAMD;
/*      */   public final long glGetDebugMessageLogAMD;
/*      */   public final long glBlendFuncIndexedAMD;
/*      */   public final long glBlendFuncSeparateIndexedAMD;
/*      */   public final long glBlendEquationIndexedAMD;
/*      */   public final long glBlendEquationSeparateIndexedAMD;
/*      */   public final long glRenderbufferStorageMultisampleAdvancedAMD;
/*      */   public final long glNamedRenderbufferStorageMultisampleAdvancedAMD;
/*      */   public final long glVertexAttribParameteriAMD;
/*      */   public final long glQueryObjectParameteruiAMD;
/*      */   public final long glGetPerfMonitorGroupsAMD;
/*      */   public final long glGetPerfMonitorCountersAMD;
/*      */   public final long glGetPerfMonitorGroupStringAMD;
/*      */   public final long glGetPerfMonitorCounterStringAMD;
/*      */   public final long glGetPerfMonitorCounterInfoAMD;
/*      */   public final long glGenPerfMonitorsAMD;
/*      */   public final long glDeletePerfMonitorsAMD;
/*      */   public final long glSelectPerfMonitorCountersAMD;
/*      */   public final long glBeginPerfMonitorAMD;
/*      */   public final long glEndPerfMonitorAMD;
/*      */   public final long glGetPerfMonitorCounterDataAMD;
/*      */   public final long glSetMultisamplefvAMD;
/*      */   public final long glTexStorageSparseAMD;
/*      */   public final long glTextureStorageSparseAMD;
/*      */   public final long glStencilOpValueAMD;
/*      */   public final long glTessellationFactorAMD;
/*      */   public final long glTessellationModeAMD;
/*      */   public final long glGetTextureHandleARB;
/*      */   public final long glGetTextureSamplerHandleARB;
/*      */   public final long glMakeTextureHandleResidentARB;
/*      */   public final long glMakeTextureHandleNonResidentARB;
/*      */   public final long glGetImageHandleARB;
/*      */   public final long glMakeImageHandleResidentARB;
/*      */   public final long glMakeImageHandleNonResidentARB;
/*      */   public final long glUniformHandleui64ARB;
/*      */   public final long glUniformHandleui64vARB;
/*      */   public final long glProgramUniformHandleui64ARB;
/*      */   public final long glProgramUniformHandleui64vARB;
/*      */   public final long glIsTextureHandleResidentARB;
/*      */   public final long glIsImageHandleResidentARB;
/*      */   public final long glVertexAttribL1ui64ARB;
/*      */   public final long glVertexAttribL1ui64vARB;
/*      */   public final long glGetVertexAttribLui64vARB;
/*      */   public final long glNamedBufferStorageEXT;
/*      */   public final long glCreateSyncFromCLeventARB;
/*      */   public final long glClearNamedBufferDataEXT;
/*      */   public final long glClearNamedBufferSubDataEXT;
/*      */   public final long glClampColorARB;
/*      */   public final long glDispatchComputeGroupSizeARB;
/*      */   public final long glDebugMessageControlARB;
/*      */   public final long glDebugMessageInsertARB;
/*      */   public final long glDebugMessageCallbackARB;
/*      */   public final long glGetDebugMessageLogARB;
/*      */   public final long glDrawBuffersARB;
/*      */   public final long glBlendEquationiARB;
/*      */   public final long glBlendEquationSeparateiARB;
/*      */   public final long glBlendFunciARB;
/*      */   public final long glBlendFuncSeparateiARB;
/*      */   public final long glDrawArraysInstancedARB;
/*      */   public final long glDrawElementsInstancedARB;
/*      */   public final long glPrimitiveBoundingBoxARB;
/*      */   public final long glNamedFramebufferParameteriEXT;
/*      */   public final long glGetNamedFramebufferParameterivEXT;
/*      */   public final long glProgramParameteriARB;
/*      */   public final long glFramebufferTextureARB;
/*      */   public final long glFramebufferTextureLayerARB;
/*      */   public final long glFramebufferTextureFaceARB;
/*      */   public final long glSpecializeShaderARB;
/*      */   public final long glProgramUniform1dEXT;
/*      */   public final long glProgramUniform2dEXT;
/*      */   public final long glProgramUniform3dEXT;
/*      */   public final long glProgramUniform4dEXT;
/*      */   public final long glProgramUniform1dvEXT;
/*      */   public final long glProgramUniform2dvEXT;
/*      */   public final long glProgramUniform3dvEXT;
/*      */   public final long glProgramUniform4dvEXT;
/*      */   public final long glProgramUniformMatrix2dvEXT;
/*      */   public final long glProgramUniformMatrix3dvEXT;
/*      */   public final long glProgramUniformMatrix4dvEXT;
/*      */   public final long glProgramUniformMatrix2x3dvEXT;
/*      */   public final long glProgramUniformMatrix2x4dvEXT;
/*      */   public final long glProgramUniformMatrix3x2dvEXT;
/*      */   public final long glProgramUniformMatrix3x4dvEXT;
/*      */   public final long glProgramUniformMatrix4x2dvEXT;
/*      */   public final long glProgramUniformMatrix4x3dvEXT;
/*      */   public final long glUniform1i64ARB;
/*      */   public final long glUniform1i64vARB;
/*      */   public final long glProgramUniform1i64ARB;
/*      */   public final long glProgramUniform1i64vARB;
/*      */   public final long glUniform2i64ARB;
/*      */   public final long glUniform2i64vARB;
/*      */   public final long glProgramUniform2i64ARB;
/*      */   public final long glProgramUniform2i64vARB;
/*      */   public final long glUniform3i64ARB;
/*      */   public final long glUniform3i64vARB;
/*      */   public final long glProgramUniform3i64ARB;
/*      */   public final long glProgramUniform3i64vARB;
/*      */   public final long glUniform4i64ARB;
/*      */   public final long glUniform4i64vARB;
/*      */   public final long glProgramUniform4i64ARB;
/*      */   public final long glProgramUniform4i64vARB;
/*      */   public final long glUniform1ui64ARB;
/*      */   public final long glUniform1ui64vARB;
/*      */   public final long glProgramUniform1ui64ARB;
/*      */   public final long glProgramUniform1ui64vARB;
/*      */   public final long glUniform2ui64ARB;
/*      */   public final long glUniform2ui64vARB;
/*      */   public final long glProgramUniform2ui64ARB;
/*      */   public final long glProgramUniform2ui64vARB;
/*      */   public final long glUniform3ui64ARB;
/*      */   public final long glUniform3ui64vARB;
/*      */   public final long glProgramUniform3ui64ARB;
/*      */   public final long glProgramUniform3ui64vARB;
/*      */   public final long glUniform4ui64ARB;
/*      */   public final long glUniform4ui64vARB;
/*      */   public final long glProgramUniform4ui64ARB;
/*      */   public final long glProgramUniform4ui64vARB;
/*      */   public final long glGetUniformi64vARB;
/*      */   public final long glGetUniformui64vARB;
/*      */   public final long glGetnUniformi64vARB;
/*      */   public final long glGetnUniformui64vARB;
/*      */   public final long glColorTable;
/*      */   public final long glCopyColorTable;
/*      */   public final long glColorTableParameteriv;
/*      */   public final long glColorTableParameterfv;
/*      */   public final long glGetColorTable;
/*      */   public final long glGetColorTableParameteriv;
/*      */   public final long glGetColorTableParameterfv;
/*      */   public final long glColorSubTable;
/*      */   public final long glCopyColorSubTable;
/*      */   public final long glConvolutionFilter1D;
/*      */   public final long glConvolutionFilter2D;
/*      */   public final long glCopyConvolutionFilter1D;
/*      */   public final long glCopyConvolutionFilter2D;
/*      */   public final long glGetConvolutionFilter;
/*      */   public final long glSeparableFilter2D;
/*      */   public final long glGetSeparableFilter;
/*      */   public final long glConvolutionParameteri;
/*      */   public final long glConvolutionParameteriv;
/*      */   public final long glConvolutionParameterf;
/*      */   public final long glConvolutionParameterfv;
/*      */   public final long glGetConvolutionParameteriv;
/*      */   public final long glGetConvolutionParameterfv;
/*      */   public final long glHistogram;
/*      */   public final long glResetHistogram;
/*      */   public final long glGetHistogram;
/*      */   public final long glGetHistogramParameteriv;
/*      */   public final long glGetHistogramParameterfv;
/*      */   public final long glMinmax;
/*      */   public final long glResetMinmax;
/*      */   public final long glGetMinmax;
/*      */   public final long glGetMinmaxParameteriv;
/*      */   public final long glGetMinmaxParameterfv;
/*      */   public final long glMultiDrawArraysIndirectCountARB;
/*      */   public final long glMultiDrawElementsIndirectCountARB;
/*      */   public final long glVertexAttribDivisorARB;
/*      */   public final long glVertexArrayVertexAttribDivisorEXT;
/*      */   public final long glCurrentPaletteMatrixARB;
/*      */   public final long glMatrixIndexuivARB;
/*      */   public final long glMatrixIndexubvARB;
/*      */   public final long glMatrixIndexusvARB;
/*      */   public final long glMatrixIndexPointerARB;
/*      */   public final long glSampleCoverageARB;
/*      */   public final long glActiveTextureARB;
/*      */   public final long glClientActiveTextureARB;
/*      */   public final long glMultiTexCoord1fARB;
/*      */   public final long glMultiTexCoord1sARB;
/*      */   public final long glMultiTexCoord1iARB;
/*      */   public final long glMultiTexCoord1dARB;
/*      */   public final long glMultiTexCoord1fvARB;
/*      */   public final long glMultiTexCoord1svARB;
/*      */   public final long glMultiTexCoord1ivARB;
/*      */   public final long glMultiTexCoord1dvARB;
/*      */   public final long glMultiTexCoord2fARB;
/*      */   public final long glMultiTexCoord2sARB;
/*      */   public final long glMultiTexCoord2iARB;
/*      */   public final long glMultiTexCoord2dARB;
/*      */   public final long glMultiTexCoord2fvARB;
/*      */   public final long glMultiTexCoord2svARB;
/*      */   public final long glMultiTexCoord2ivARB;
/*      */   public final long glMultiTexCoord2dvARB;
/*      */   public final long glMultiTexCoord3fARB;
/*      */   public final long glMultiTexCoord3sARB;
/*      */   public final long glMultiTexCoord3iARB;
/*      */   public final long glMultiTexCoord3dARB;
/*      */   public final long glMultiTexCoord3fvARB;
/*      */   public final long glMultiTexCoord3svARB;
/*      */   public final long glMultiTexCoord3ivARB;
/*      */   public final long glMultiTexCoord3dvARB;
/*      */   public final long glMultiTexCoord4fARB;
/*      */   public final long glMultiTexCoord4sARB;
/*      */   public final long glMultiTexCoord4iARB;
/*      */   public final long glMultiTexCoord4dARB;
/*      */   public final long glMultiTexCoord4fvARB;
/*      */   public final long glMultiTexCoord4svARB;
/*      */   public final long glMultiTexCoord4ivARB;
/*      */   public final long glMultiTexCoord4dvARB;
/*      */   public final long glGenQueriesARB;
/*      */   public final long glDeleteQueriesARB;
/*      */   public final long glIsQueryARB;
/*      */   public final long glBeginQueryARB;
/*      */   public final long glEndQueryARB;
/*      */   public final long glGetQueryivARB;
/*      */   public final long glGetQueryObjectivARB;
/*      */   public final long glGetQueryObjectuivARB;
/*      */   public final long glMaxShaderCompilerThreadsARB;
/*      */   public final long glPointParameterfARB;
/*      */   public final long glPointParameterfvARB;
/*      */   public final long glGetGraphicsResetStatusARB;
/*      */   public final long glGetnMapdvARB;
/*      */   public final long glGetnMapfvARB;
/*      */   public final long glGetnMapivARB;
/*      */   public final long glGetnPixelMapfvARB;
/*      */   public final long glGetnPixelMapuivARB;
/*      */   public final long glGetnPixelMapusvARB;
/*      */   public final long glGetnPolygonStippleARB;
/*      */   public final long glGetnTexImageARB;
/*      */   public final long glReadnPixelsARB;
/*      */   public final long glGetnColorTableARB;
/*      */   public final long glGetnConvolutionFilterARB;
/*      */   public final long glGetnSeparableFilterARB;
/*      */   public final long glGetnHistogramARB;
/*      */   public final long glGetnMinmaxARB;
/*      */   public final long glGetnCompressedTexImageARB;
/*      */   public final long glGetnUniformfvARB;
/*      */   public final long glGetnUniformivARB;
/*      */   public final long glGetnUniformuivARB;
/*      */   public final long glGetnUniformdvARB;
/*      */   public final long glFramebufferSampleLocationsfvARB;
/*      */   public final long glNamedFramebufferSampleLocationsfvARB;
/*      */   public final long glEvaluateDepthValuesARB;
/*      */   public final long glMinSampleShadingARB;
/*      */   public final long glDeleteObjectARB;
/*      */   public final long glGetHandleARB;
/*      */   public final long glDetachObjectARB;
/*      */   public final long glCreateShaderObjectARB;
/*      */   public final long glShaderSourceARB;
/*      */   public final long glCompileShaderARB;
/*      */   public final long glCreateProgramObjectARB;
/*      */   public final long glAttachObjectARB;
/*      */   public final long glLinkProgramARB;
/*      */   public final long glUseProgramObjectARB;
/*      */   public final long glValidateProgramARB;
/*      */   public final long glUniform1fARB;
/*      */   public final long glUniform2fARB;
/*      */   public final long glUniform3fARB;
/*      */   public final long glUniform4fARB;
/*      */   public final long glUniform1iARB;
/*      */   public final long glUniform2iARB;
/*      */   public final long glUniform3iARB;
/*      */   public final long glUniform4iARB;
/*      */   public final long glUniform1fvARB;
/*      */   public final long glUniform2fvARB;
/*      */   public final long glUniform3fvARB;
/*      */   public final long glUniform4fvARB;
/*      */   public final long glUniform1ivARB;
/*      */   public final long glUniform2ivARB;
/*      */   public final long glUniform3ivARB;
/*      */   public final long glUniform4ivARB;
/*      */   public final long glUniformMatrix2fvARB;
/*      */   public final long glUniformMatrix3fvARB;
/*      */   public final long glUniformMatrix4fvARB;
/*      */   public final long glGetObjectParameterfvARB;
/*      */   public final long glGetObjectParameterivARB;
/*      */   public final long glGetInfoLogARB;
/*      */   public final long glGetAttachedObjectsARB;
/*      */   public final long glGetUniformLocationARB;
/*      */   public final long glGetActiveUniformARB;
/*      */   public final long glGetUniformfvARB;
/*      */   public final long glGetUniformivARB;
/*      */   public final long glGetShaderSourceARB;
/*      */   public final long glNamedStringARB;
/*      */   public final long glDeleteNamedStringARB;
/*      */   public final long glCompileShaderIncludeARB;
/*      */   public final long glIsNamedStringARB;
/*      */   public final long glGetNamedStringARB;
/*      */   public final long glGetNamedStringivARB;
/*      */   public final long glBufferPageCommitmentARB;
/*      */   public final long glNamedBufferPageCommitmentEXT;
/*      */   public final long glNamedBufferPageCommitmentARB;
/*      */   public final long glTexPageCommitmentARB;
/*      */   public final long glTexturePageCommitmentEXT;
/*      */   public final long glTexBufferARB;
/*      */   public final long glTextureBufferRangeEXT;
/*      */   public final long glCompressedTexImage3DARB;
/*      */   public final long glCompressedTexImage2DARB;
/*      */   public final long glCompressedTexImage1DARB;
/*      */   public final long glCompressedTexSubImage3DARB;
/*      */   public final long glCompressedTexSubImage2DARB;
/*      */   public final long glCompressedTexSubImage1DARB;
/*      */   public final long glGetCompressedTexImageARB;
/*      */   public final long glTextureStorage1DEXT;
/*      */   public final long glTextureStorage2DEXT;
/*      */   public final long glTextureStorage3DEXT;
/*      */   public final long glTextureStorage2DMultisampleEXT;
/*      */   public final long glTextureStorage3DMultisampleEXT;
/*      */   public final long glLoadTransposeMatrixfARB;
/*      */   public final long glLoadTransposeMatrixdARB;
/*      */   public final long glMultTransposeMatrixfARB;
/*      */   public final long glMultTransposeMatrixdARB;
/*      */   public final long glVertexArrayVertexAttribLOffsetEXT;
/*      */   public final long glVertexArrayBindVertexBufferEXT;
/*      */   public final long glVertexArrayVertexAttribFormatEXT;
/*      */   public final long glVertexArrayVertexAttribIFormatEXT;
/*      */   public final long glVertexArrayVertexAttribLFormatEXT;
/*      */   public final long glVertexArrayVertexAttribBindingEXT;
/*      */   public final long glVertexArrayVertexBindingDivisorEXT;
/*      */   public final long glWeightfvARB;
/*      */   public final long glWeightbvARB;
/*      */   public final long glWeightubvARB;
/*      */   public final long glWeightsvARB;
/*      */   public final long glWeightusvARB;
/*      */   public final long glWeightivARB;
/*      */   public final long glWeightuivARB;
/*      */   public final long glWeightdvARB;
/*      */   public final long glWeightPointerARB;
/*      */   public final long glVertexBlendARB;
/*      */   public final long glBindBufferARB;
/*      */   public final long glDeleteBuffersARB;
/*      */   public final long glGenBuffersARB;
/*      */   public final long glIsBufferARB;
/*      */   public final long glBufferDataARB;
/*      */   public final long glBufferSubDataARB;
/*      */   public final long glGetBufferSubDataARB;
/*      */   public final long glMapBufferARB;
/*      */   public final long glUnmapBufferARB;
/*      */   public final long glGetBufferParameterivARB;
/*      */   public final long glGetBufferPointervARB;
/*      */   public final long glProgramStringARB;
/*      */   public final long glBindProgramARB;
/*      */   public final long glDeleteProgramsARB;
/*      */   public final long glGenProgramsARB;
/*      */   public final long glProgramEnvParameter4dARB;
/*      */   public final long glProgramEnvParameter4dvARB;
/*      */   public final long glProgramEnvParameter4fARB;
/*      */   public final long glProgramEnvParameter4fvARB;
/*      */   public final long glProgramLocalParameter4dARB;
/*      */   public final long glProgramLocalParameter4dvARB;
/*      */   public final long glProgramLocalParameter4fARB;
/*      */   public final long glProgramLocalParameter4fvARB;
/*      */   public final long glGetProgramEnvParameterfvARB;
/*      */   public final long glGetProgramEnvParameterdvARB;
/*      */   public final long glGetProgramLocalParameterfvARB;
/*      */   public final long glGetProgramLocalParameterdvARB;
/*      */   public final long glGetProgramivARB;
/*      */   public final long glGetProgramStringARB;
/*      */   public final long glIsProgramARB;
/*      */   public final long glVertexAttrib1fARB;
/*      */   public final long glVertexAttrib1sARB;
/*      */   public final long glVertexAttrib1dARB;
/*      */   public final long glVertexAttrib2fARB;
/*      */   public final long glVertexAttrib2sARB;
/*      */   public final long glVertexAttrib2dARB;
/*      */   public final long glVertexAttrib3fARB;
/*      */   public final long glVertexAttrib3sARB;
/*      */   public final long glVertexAttrib3dARB;
/*      */   public final long glVertexAttrib4fARB;
/*      */   public final long glVertexAttrib4sARB;
/*      */   public final long glVertexAttrib4dARB;
/*      */   public final long glVertexAttrib4NubARB;
/*      */   public final long glVertexAttrib1fvARB;
/*      */   public final long glVertexAttrib1svARB;
/*      */   public final long glVertexAttrib1dvARB;
/*      */   public final long glVertexAttrib2fvARB;
/*      */   public final long glVertexAttrib2svARB;
/*      */   public final long glVertexAttrib2dvARB;
/*      */   public final long glVertexAttrib3fvARB;
/*      */   public final long glVertexAttrib3svARB;
/*      */   public final long glVertexAttrib3dvARB;
/*      */   public final long glVertexAttrib4fvARB;
/*      */   public final long glVertexAttrib4svARB;
/*      */   public final long glVertexAttrib4dvARB;
/*      */   public final long glVertexAttrib4ivARB;
/*      */   public final long glVertexAttrib4bvARB;
/*      */   public final long glVertexAttrib4ubvARB;
/*      */   public final long glVertexAttrib4usvARB;
/*      */   public final long glVertexAttrib4uivARB;
/*      */   public final long glVertexAttrib4NbvARB;
/*      */   public final long glVertexAttrib4NsvARB;
/*      */   public final long glVertexAttrib4NivARB;
/*      */   public final long glVertexAttrib4NubvARB;
/*      */   public final long glVertexAttrib4NusvARB;
/*      */   public final long glVertexAttrib4NuivARB;
/*      */   public final long glVertexAttribPointerARB;
/*      */   public final long glEnableVertexAttribArrayARB;
/*      */   public final long glDisableVertexAttribArrayARB;
/*      */   public final long glBindAttribLocationARB;
/*      */   public final long glGetActiveAttribARB;
/*      */   public final long glGetAttribLocationARB;
/*      */   public final long glGetVertexAttribivARB;
/*      */   public final long glGetVertexAttribfvARB;
/*      */   public final long glGetVertexAttribdvARB;
/*      */   public final long glGetVertexAttribPointervARB;
/*      */   public final long glWindowPos2iARB;
/*      */   public final long glWindowPos2sARB;
/*      */   public final long glWindowPos2fARB;
/*      */   public final long glWindowPos2dARB;
/*      */   public final long glWindowPos2ivARB;
/*      */   public final long glWindowPos2svARB;
/*      */   public final long glWindowPos2fvARB;
/*      */   public final long glWindowPos2dvARB;
/*      */   public final long glWindowPos3iARB;
/*      */   public final long glWindowPos3sARB;
/*      */   public final long glWindowPos3fARB;
/*      */   public final long glWindowPos3dARB;
/*      */   public final long glWindowPos3ivARB;
/*      */   public final long glWindowPos3svARB;
/*      */   public final long glWindowPos3fvARB;
/*      */   public final long glWindowPos3dvARB;
/*      */   public final long glUniformBufferEXT;
/*      */   public final long glGetUniformBufferSizeEXT;
/*      */   public final long glGetUniformOffsetEXT;
/*      */   public final long glBlendColorEXT;
/*      */   public final long glBlendEquationSeparateEXT;
/*      */   public final long glBlendFuncSeparateEXT;
/*      */   public final long glBlendEquationEXT;
/*      */   public final long glLockArraysEXT;
/*      */   public final long glUnlockArraysEXT;
/*      */   public final long glLabelObjectEXT;
/*      */   public final long glGetObjectLabelEXT;
/*      */   public final long glInsertEventMarkerEXT;
/*      */   public final long glPushGroupMarkerEXT;
/*      */   public final long glPopGroupMarkerEXT;
/*      */   public final long glDepthBoundsEXT;
/*      */   public final long glClientAttribDefaultEXT;
/*      */   public final long glPushClientAttribDefaultEXT;
/*      */   public final long glMatrixLoadfEXT;
/*      */   public final long glMatrixLoaddEXT;
/*      */   public final long glMatrixMultfEXT;
/*      */   public final long glMatrixMultdEXT;
/*      */   public final long glMatrixLoadIdentityEXT;
/*      */   public final long glMatrixRotatefEXT;
/*      */   public final long glMatrixRotatedEXT;
/*      */   public final long glMatrixScalefEXT;
/*      */   public final long glMatrixScaledEXT;
/*      */   public final long glMatrixTranslatefEXT;
/*      */   public final long glMatrixTranslatedEXT;
/*      */   public final long glMatrixOrthoEXT;
/*      */   public final long glMatrixFrustumEXT;
/*      */   public final long glMatrixPushEXT;
/*      */   public final long glMatrixPopEXT;
/*      */   public final long glTextureParameteriEXT;
/*      */   public final long glTextureParameterivEXT;
/*      */   public final long glTextureParameterfEXT;
/*      */   public final long glTextureParameterfvEXT;
/*      */   public final long glTextureImage1DEXT;
/*      */   public final long glTextureImage2DEXT;
/*      */   public final long glTextureSubImage1DEXT;
/*      */   public final long glTextureSubImage2DEXT;
/*      */   public final long glCopyTextureImage1DEXT;
/*      */   public final long glCopyTextureImage2DEXT;
/*      */   public final long glCopyTextureSubImage1DEXT;
/*      */   public final long glCopyTextureSubImage2DEXT;
/*      */   public final long glGetTextureImageEXT;
/*      */   public final long glGetTextureParameterfvEXT;
/*      */   public final long glGetTextureParameterivEXT;
/*      */   public final long glGetTextureLevelParameterfvEXT;
/*      */   public final long glGetTextureLevelParameterivEXT;
/*      */   public final long glTextureImage3DEXT;
/*      */   public final long glTextureSubImage3DEXT;
/*      */   public final long glCopyTextureSubImage3DEXT;
/*      */   public final long glBindMultiTextureEXT;
/*      */   public final long glMultiTexCoordPointerEXT;
/*      */   public final long glMultiTexEnvfEXT;
/*      */   public final long glMultiTexEnvfvEXT;
/*      */   public final long glMultiTexEnviEXT;
/*      */   public final long glMultiTexEnvivEXT;
/*      */   public final long glMultiTexGendEXT;
/*      */   public final long glMultiTexGendvEXT;
/*      */   public final long glMultiTexGenfEXT;
/*      */   public final long glMultiTexGenfvEXT;
/*      */   public final long glMultiTexGeniEXT;
/*      */   public final long glMultiTexGenivEXT;
/*      */   public final long glGetMultiTexEnvfvEXT;
/*      */   public final long glGetMultiTexEnvivEXT;
/*      */   public final long glGetMultiTexGendvEXT;
/*      */   public final long glGetMultiTexGenfvEXT;
/*      */   public final long glGetMultiTexGenivEXT;
/*      */   public final long glMultiTexParameteriEXT;
/*      */   public final long glMultiTexParameterivEXT;
/*      */   public final long glMultiTexParameterfEXT;
/*      */   public final long glMultiTexParameterfvEXT;
/*      */   public final long glMultiTexImage1DEXT;
/*      */   public final long glMultiTexImage2DEXT;
/*      */   public final long glMultiTexSubImage1DEXT;
/*      */   public final long glMultiTexSubImage2DEXT;
/*      */   public final long glCopyMultiTexImage1DEXT;
/*      */   public final long glCopyMultiTexImage2DEXT;
/*      */   public final long glCopyMultiTexSubImage1DEXT;
/*      */   public final long glCopyMultiTexSubImage2DEXT;
/*      */   public final long glGetMultiTexImageEXT;
/*      */   public final long glGetMultiTexParameterfvEXT;
/*      */   public final long glGetMultiTexParameterivEXT;
/*      */   public final long glGetMultiTexLevelParameterfvEXT;
/*      */   public final long glGetMultiTexLevelParameterivEXT;
/*      */   public final long glMultiTexImage3DEXT;
/*      */   public final long glMultiTexSubImage3DEXT;
/*      */   public final long glCopyMultiTexSubImage3DEXT;
/*      */   public final long glEnableClientStateIndexedEXT;
/*      */   public final long glDisableClientStateIndexedEXT;
/*      */   public final long glEnableClientStateiEXT;
/*      */   public final long glDisableClientStateiEXT;
/*      */   public final long glGetFloatIndexedvEXT;
/*      */   public final long glGetDoubleIndexedvEXT;
/*      */   public final long glGetPointerIndexedvEXT;
/*      */   public final long glGetFloati_vEXT;
/*      */   public final long glGetDoublei_vEXT;
/*      */   public final long glGetPointeri_vEXT;
/*      */   public final long glNamedProgramStringEXT;
/*      */   public final long glNamedProgramLocalParameter4dEXT;
/*      */   public final long glNamedProgramLocalParameter4dvEXT;
/*      */   public final long glNamedProgramLocalParameter4fEXT;
/*      */   public final long glNamedProgramLocalParameter4fvEXT;
/*      */   public final long glGetNamedProgramLocalParameterdvEXT;
/*      */   public final long glGetNamedProgramLocalParameterfvEXT;
/*      */   public final long glGetNamedProgramivEXT;
/*      */   public final long glGetNamedProgramStringEXT;
/*      */   public final long glCompressedTextureImage3DEXT;
/*      */   public final long glCompressedTextureImage2DEXT;
/*      */   public final long glCompressedTextureImage1DEXT;
/*      */   public final long glCompressedTextureSubImage3DEXT;
/*      */   public final long glCompressedTextureSubImage2DEXT;
/*      */   public final long glCompressedTextureSubImage1DEXT;
/*      */   public final long glGetCompressedTextureImageEXT;
/*      */   public final long glCompressedMultiTexImage3DEXT;
/*      */   public final long glCompressedMultiTexImage2DEXT;
/*      */   public final long glCompressedMultiTexImage1DEXT;
/*      */   public final long glCompressedMultiTexSubImage3DEXT;
/*      */   public final long glCompressedMultiTexSubImage2DEXT;
/*      */   public final long glCompressedMultiTexSubImage1DEXT;
/*      */   public final long glGetCompressedMultiTexImageEXT;
/*      */   public final long glMatrixLoadTransposefEXT;
/*      */   public final long glMatrixLoadTransposedEXT;
/*      */   public final long glMatrixMultTransposefEXT;
/*      */   public final long glMatrixMultTransposedEXT;
/*      */   public final long glNamedBufferDataEXT;
/*      */   public final long glNamedBufferSubDataEXT;
/*      */   public final long glMapNamedBufferEXT;
/*      */   public final long glUnmapNamedBufferEXT;
/*      */   public final long glGetNamedBufferParameterivEXT;
/*      */   public final long glGetNamedBufferSubDataEXT;
/*      */   public final long glProgramUniform1fEXT;
/*      */   public final long glProgramUniform2fEXT;
/*      */   public final long glProgramUniform3fEXT;
/*      */   public final long glProgramUniform4fEXT;
/*      */   public final long glProgramUniform1iEXT;
/*      */   public final long glProgramUniform2iEXT;
/*      */   public final long glProgramUniform3iEXT;
/*      */   public final long glProgramUniform4iEXT;
/*      */   public final long glProgramUniform1fvEXT;
/*      */   public final long glProgramUniform2fvEXT;
/*      */   public final long glProgramUniform3fvEXT;
/*      */   public final long glProgramUniform4fvEXT;
/*      */   public final long glProgramUniform1ivEXT;
/*      */   public final long glProgramUniform2ivEXT;
/*      */   public final long glProgramUniform3ivEXT;
/*      */   public final long glProgramUniform4ivEXT;
/*      */   public final long glProgramUniformMatrix2fvEXT;
/*      */   public final long glProgramUniformMatrix3fvEXT;
/*      */   public final long glProgramUniformMatrix4fvEXT;
/*      */   public final long glProgramUniformMatrix2x3fvEXT;
/*      */   public final long glProgramUniformMatrix3x2fvEXT;
/*      */   public final long glProgramUniformMatrix2x4fvEXT;
/*      */   public final long glProgramUniformMatrix4x2fvEXT;
/*      */   public final long glProgramUniformMatrix3x4fvEXT;
/*      */   public final long glProgramUniformMatrix4x3fvEXT;
/*      */   public final long glTextureBufferEXT;
/*      */   public final long glMultiTexBufferEXT;
/*      */   public final long glTextureParameterIivEXT;
/*      */   public final long glTextureParameterIuivEXT;
/*      */   public final long glGetTextureParameterIivEXT;
/*      */   public final long glGetTextureParameterIuivEXT;
/*      */   public final long glMultiTexParameterIivEXT;
/*      */   public final long glMultiTexParameterIuivEXT;
/*      */   public final long glGetMultiTexParameterIivEXT;
/*      */   public final long glGetMultiTexParameterIuivEXT;
/*      */   public final long glProgramUniform1uiEXT;
/*      */   public final long glProgramUniform2uiEXT;
/*      */   public final long glProgramUniform3uiEXT;
/*      */   public final long glProgramUniform4uiEXT;
/*      */   public final long glProgramUniform1uivEXT;
/*      */   public final long glProgramUniform2uivEXT;
/*      */   public final long glProgramUniform3uivEXT;
/*      */   public final long glProgramUniform4uivEXT;
/*      */   public final long glNamedProgramLocalParameters4fvEXT;
/*      */   public final long glNamedProgramLocalParameterI4iEXT;
/*      */   public final long glNamedProgramLocalParameterI4ivEXT;
/*      */   public final long glNamedProgramLocalParametersI4ivEXT;
/*      */   public final long glNamedProgramLocalParameterI4uiEXT;
/*      */   public final long glNamedProgramLocalParameterI4uivEXT;
/*      */   public final long glNamedProgramLocalParametersI4uivEXT;
/*      */   public final long glGetNamedProgramLocalParameterIivEXT;
/*      */   public final long glGetNamedProgramLocalParameterIuivEXT;
/*      */   public final long glNamedRenderbufferStorageEXT;
/*      */   public final long glGetNamedRenderbufferParameterivEXT;
/*      */   public final long glNamedRenderbufferStorageMultisampleEXT;
/*      */   public final long glNamedRenderbufferStorageMultisampleCoverageEXT;
/*      */   public final long glCheckNamedFramebufferStatusEXT;
/*      */   public final long glNamedFramebufferTexture1DEXT;
/*      */   public final long glNamedFramebufferTexture2DEXT;
/*      */   public final long glNamedFramebufferTexture3DEXT;
/*      */   public final long glNamedFramebufferRenderbufferEXT;
/*      */   public final long glGetNamedFramebufferAttachmentParameterivEXT;
/*      */   public final long glGenerateTextureMipmapEXT;
/*      */   public final long glGenerateMultiTexMipmapEXT;
/*      */   public final long glFramebufferDrawBufferEXT;
/*      */   public final long glFramebufferDrawBuffersEXT;
/*      */   public final long glFramebufferReadBufferEXT;
/*      */   public final long glGetFramebufferParameterivEXT;
/*      */   public final long glNamedCopyBufferSubDataEXT;
/*      */   public final long glNamedFramebufferTextureEXT;
/*      */   public final long glNamedFramebufferTextureLayerEXT;
/*      */   public final long glNamedFramebufferTextureFaceEXT;
/*      */   public final long glTextureRenderbufferEXT;
/*      */   public final long glMultiTexRenderbufferEXT;
/*      */   public final long glVertexArrayVertexOffsetEXT;
/*      */   public final long glVertexArrayColorOffsetEXT;
/*      */   public final long glVertexArrayEdgeFlagOffsetEXT;
/*      */   public final long glVertexArrayIndexOffsetEXT;
/*      */   public final long glVertexArrayNormalOffsetEXT;
/*      */   public final long glVertexArrayTexCoordOffsetEXT;
/*      */   public final long glVertexArrayMultiTexCoordOffsetEXT;
/*      */   public final long glVertexArrayFogCoordOffsetEXT;
/*      */   public final long glVertexArraySecondaryColorOffsetEXT;
/*      */   public final long glVertexArrayVertexAttribOffsetEXT;
/*      */   public final long glVertexArrayVertexAttribIOffsetEXT;
/*      */   public final long glEnableVertexArrayEXT;
/*      */   public final long glDisableVertexArrayEXT;
/*      */   public final long glEnableVertexArrayAttribEXT;
/*      */   public final long glDisableVertexArrayAttribEXT;
/*      */   public final long glGetVertexArrayIntegervEXT;
/*      */   public final long glGetVertexArrayPointervEXT;
/*      */   public final long glGetVertexArrayIntegeri_vEXT;
/*      */   public final long glGetVertexArrayPointeri_vEXT;
/*      */   public final long glMapNamedBufferRangeEXT;
/*      */   public final long glFlushMappedNamedBufferRangeEXT;
/*      */   public final long glColorMaskIndexedEXT;
/*      */   public final long glGetBooleanIndexedvEXT;
/*      */   public final long glGetIntegerIndexedvEXT;
/*      */   public final long glEnableIndexedEXT;
/*      */   public final long glDisableIndexedEXT;
/*      */   public final long glIsEnabledIndexedEXT;
/*      */   public final long glDrawArraysInstancedEXT;
/*      */   public final long glDrawElementsInstancedEXT;
/*      */   public final long glEGLImageTargetTexStorageEXT;
/*      */   public final long glEGLImageTargetTextureStorageEXT;
/*      */   public final long glBufferStorageExternalEXT;
/*      */   public final long glNamedBufferStorageExternalEXT;
/*      */   public final long glBlitFramebufferEXT;
/*      */   public final long glRenderbufferStorageMultisampleEXT;
/*      */   public final long glIsRenderbufferEXT;
/*      */   public final long glBindRenderbufferEXT;
/*      */   public final long glDeleteRenderbuffersEXT;
/*      */   public final long glGenRenderbuffersEXT;
/*      */   public final long glRenderbufferStorageEXT;
/*      */   public final long glGetRenderbufferParameterivEXT;
/*      */   public final long glIsFramebufferEXT;
/*      */   public final long glBindFramebufferEXT;
/*      */   public final long glDeleteFramebuffersEXT;
/*      */   public final long glGenFramebuffersEXT;
/*      */   public final long glCheckFramebufferStatusEXT;
/*      */   public final long glFramebufferTexture1DEXT;
/*      */   public final long glFramebufferTexture2DEXT;
/*      */   public final long glFramebufferTexture3DEXT;
/*      */   public final long glFramebufferRenderbufferEXT;
/*      */   public final long glGetFramebufferAttachmentParameterivEXT;
/*      */   public final long glGenerateMipmapEXT;
/*      */   public final long glProgramParameteriEXT;
/*      */   public final long glFramebufferTextureEXT;
/*      */   public final long glFramebufferTextureFaceEXT;
/*      */   public final long glProgramEnvParameters4fvEXT;
/*      */   public final long glProgramLocalParameters4fvEXT;
/*      */   public final long glVertexAttribI1iEXT;
/*      */   public final long glVertexAttribI2iEXT;
/*      */   public final long glVertexAttribI3iEXT;
/*      */   public final long glVertexAttribI4iEXT;
/*      */   public final long glVertexAttribI1uiEXT;
/*      */   public final long glVertexAttribI2uiEXT;
/*      */   public final long glVertexAttribI3uiEXT;
/*      */   public final long glVertexAttribI4uiEXT;
/*      */   public final long glVertexAttribI1ivEXT;
/*      */   public final long glVertexAttribI2ivEXT;
/*      */   public final long glVertexAttribI3ivEXT;
/*      */   public final long glVertexAttribI4ivEXT;
/*      */   public final long glVertexAttribI1uivEXT;
/*      */   public final long glVertexAttribI2uivEXT;
/*      */   public final long glVertexAttribI3uivEXT;
/*      */   public final long glVertexAttribI4uivEXT;
/*      */   public final long glVertexAttribI4bvEXT;
/*      */   public final long glVertexAttribI4svEXT;
/*      */   public final long glVertexAttribI4ubvEXT;
/*      */   public final long glVertexAttribI4usvEXT;
/*      */   public final long glVertexAttribIPointerEXT;
/*      */   public final long glGetVertexAttribIivEXT;
/*      */   public final long glGetVertexAttribIuivEXT;
/*      */   public final long glGetUniformuivEXT;
/*      */   public final long glBindFragDataLocationEXT;
/*      */   public final long glGetFragDataLocationEXT;
/*      */   public final long glUniform1uiEXT;
/*      */   public final long glUniform2uiEXT;
/*      */   public final long glUniform3uiEXT;
/*      */   public final long glUniform4uiEXT;
/*      */   public final long glUniform1uivEXT;
/*      */   public final long glUniform2uivEXT;
/*      */   public final long glUniform3uivEXT;
/*      */   public final long glUniform4uivEXT;
/*      */   public final long glGetUnsignedBytevEXT;
/*      */   public final long glGetUnsignedBytei_vEXT;
/*      */   public final long glDeleteMemoryObjectsEXT;
/*      */   public final long glIsMemoryObjectEXT;
/*      */   public final long glCreateMemoryObjectsEXT;
/*      */   public final long glMemoryObjectParameterivEXT;
/*      */   public final long glGetMemoryObjectParameterivEXT;
/*      */   public final long glTexStorageMem2DEXT;
/*      */   public final long glTexStorageMem2DMultisampleEXT;
/*      */   public final long glTexStorageMem3DEXT;
/*      */   public final long glTexStorageMem3DMultisampleEXT;
/*      */   public final long glBufferStorageMemEXT;
/*      */   public final long glTextureStorageMem2DEXT;
/*      */   public final long glTextureStorageMem2DMultisampleEXT;
/*      */   public final long glTextureStorageMem3DEXT;
/*      */   public final long glTextureStorageMem3DMultisampleEXT;
/*      */   public final long glNamedBufferStorageMemEXT;
/*      */   public final long glTexStorageMem1DEXT;
/*      */   public final long glTextureStorageMem1DEXT;
/*      */   public final long glImportMemoryFdEXT;
/*      */   public final long glImportMemoryWin32HandleEXT;
/*      */   public final long glImportMemoryWin32NameEXT;
/*      */   public final long glPointParameterfEXT;
/*      */   public final long glPointParameterfvEXT;
/*      */   public final long glPolygonOffsetClampEXT;
/*      */   public final long glProvokingVertexEXT;
/*      */   public final long glRasterSamplesEXT;
/*      */   public final long glSecondaryColor3bEXT;
/*      */   public final long glSecondaryColor3sEXT;
/*      */   public final long glSecondaryColor3iEXT;
/*      */   public final long glSecondaryColor3fEXT;
/*      */   public final long glSecondaryColor3dEXT;
/*      */   public final long glSecondaryColor3ubEXT;
/*      */   public final long glSecondaryColor3usEXT;
/*      */   public final long glSecondaryColor3uiEXT;
/*      */   public final long glSecondaryColor3bvEXT;
/*      */   public final long glSecondaryColor3svEXT;
/*      */   public final long glSecondaryColor3ivEXT;
/*      */   public final long glSecondaryColor3fvEXT;
/*      */   public final long glSecondaryColor3dvEXT;
/*      */   public final long glSecondaryColor3ubvEXT;
/*      */   public final long glSecondaryColor3usvEXT;
/*      */   public final long glSecondaryColor3uivEXT;
/*      */   public final long glSecondaryColorPointerEXT;
/*      */   public final long glGenSemaphoresEXT;
/*      */   public final long glDeleteSemaphoresEXT;
/*      */   public final long glIsSemaphoreEXT;
/*      */   public final long glSemaphoreParameterui64vEXT;
/*      */   public final long glGetSemaphoreParameterui64vEXT;
/*      */   public final long glWaitSemaphoreEXT;
/*      */   public final long glSignalSemaphoreEXT;
/*      */   public final long glImportSemaphoreFdEXT;
/*      */   public final long glImportSemaphoreWin32HandleEXT;
/*      */   public final long glImportSemaphoreWin32NameEXT;
/*      */   public final long glUseShaderProgramEXT;
/*      */   public final long glActiveProgramEXT;
/*      */   public final long glCreateShaderProgramEXT;
/*      */   public final long glFramebufferFetchBarrierEXT;
/*      */   public final long glBindImageTextureEXT;
/*      */   public final long glMemoryBarrierEXT;
/*      */   public final long glStencilClearTagEXT;
/*      */   public final long glActiveStencilFaceEXT;
/*      */   public final long glFramebufferTextureLayerEXT;
/*      */   public final long glTexBufferEXT;
/*      */   public final long glClearColorIiEXT;
/*      */   public final long glClearColorIuiEXT;
/*      */   public final long glTexParameterIivEXT;
/*      */   public final long glTexParameterIuivEXT;
/*      */   public final long glGetTexParameterIivEXT;
/*      */   public final long glGetTexParameterIuivEXT;
/*      */   public final long glGetQueryObjecti64vEXT;
/*      */   public final long glGetQueryObjectui64vEXT;
/*      */   public final long glBindBufferRangeEXT;
/*      */   public final long glBindBufferOffsetEXT;
/*      */   public final long glBindBufferBaseEXT;
/*      */   public final long glBeginTransformFeedbackEXT;
/*      */   public final long glEndTransformFeedbackEXT;
/*      */   public final long glTransformFeedbackVaryingsEXT;
/*      */   public final long glGetTransformFeedbackVaryingEXT;
/*      */   public final long glVertexAttribL1dEXT;
/*      */   public final long glVertexAttribL2dEXT;
/*      */   public final long glVertexAttribL3dEXT;
/*      */   public final long glVertexAttribL4dEXT;
/*      */   public final long glVertexAttribL1dvEXT;
/*      */   public final long glVertexAttribL2dvEXT;
/*      */   public final long glVertexAttribL3dvEXT;
/*      */   public final long glVertexAttribL4dvEXT;
/*      */   public final long glVertexAttribLPointerEXT;
/*      */   public final long glGetVertexAttribLdvEXT;
/*      */   public final long glAcquireKeyedMutexWin32EXT;
/*      */   public final long glReleaseKeyedMutexWin32EXT;
/*      */   public final long glWindowRectanglesEXT;
/*      */   public final long glImportSyncEXT;
/*      */   public final long glFrameTerminatorGREMEDY;
/*      */   public final long glStringMarkerGREMEDY;
/*      */   public final long glApplyFramebufferAttachmentCMAAINTEL;
/*      */   public final long glSyncTextureINTEL;
/*      */   public final long glUnmapTexture2DINTEL;
/*      */   public final long glMapTexture2DINTEL;
/*      */   public final long glBeginPerfQueryINTEL;
/*      */   public final long glCreatePerfQueryINTEL;
/*      */   public final long glDeletePerfQueryINTEL;
/*      */   public final long glEndPerfQueryINTEL;
/*      */   public final long glGetFirstPerfQueryIdINTEL;
/*      */   public final long glGetNextPerfQueryIdINTEL;
/*      */   public final long glGetPerfCounterInfoINTEL;
/*      */   public final long glGetPerfQueryDataINTEL;
/*      */   public final long glGetPerfQueryIdByNameINTEL;
/*      */   public final long glGetPerfQueryInfoINTEL;
/*      */   public final long glBlendBarrierKHR;
/*      */   public final long glMaxShaderCompilerThreadsKHR;
/*      */   public final long glAlphaToCoverageDitherControlNV;
/*      */   public final long glMultiDrawArraysIndirectBindlessNV;
/*      */   public final long glMultiDrawElementsIndirectBindlessNV;
/*      */   public final long glMultiDrawArraysIndirectBindlessCountNV;
/*      */   public final long glMultiDrawElementsIndirectBindlessCountNV;
/*      */   public final long glGetTextureHandleNV;
/*      */   public final long glGetTextureSamplerHandleNV;
/*      */   public final long glMakeTextureHandleResidentNV;
/*      */   public final long glMakeTextureHandleNonResidentNV;
/*      */   public final long glGetImageHandleNV;
/*      */   public final long glMakeImageHandleResidentNV;
/*      */   public final long glMakeImageHandleNonResidentNV;
/*      */   public final long glUniformHandleui64NV;
/*      */   public final long glUniformHandleui64vNV;
/*      */   public final long glProgramUniformHandleui64NV;
/*      */   public final long glProgramUniformHandleui64vNV;
/*      */   public final long glIsTextureHandleResidentNV;
/*      */   public final long glIsImageHandleResidentNV;
/*      */   public final long glBlendParameteriNV;
/*      */   public final long glBlendBarrierNV;
/*      */   public final long glViewportPositionWScaleNV;
/*      */   public final long glCreateStatesNV;
/*      */   public final long glDeleteStatesNV;
/*      */   public final long glIsStateNV;
/*      */   public final long glStateCaptureNV;
/*      */   public final long glGetCommandHeaderNV;
/*      */   public final long glGetStageIndexNV;
/*      */   public final long glDrawCommandsNV;
/*      */   public final long glDrawCommandsAddressNV;
/*      */   public final long glDrawCommandsStatesNV;
/*      */   public final long glDrawCommandsStatesAddressNV;
/*      */   public final long glCreateCommandListsNV;
/*      */   public final long glDeleteCommandListsNV;
/*      */   public final long glIsCommandListNV;
/*      */   public final long glListDrawCommandsStatesClientNV;
/*      */   public final long glCommandListSegmentsNV;
/*      */   public final long glCompileCommandListNV;
/*      */   public final long glCallCommandListNV;
/*      */   public final long glBeginConditionalRenderNV;
/*      */   public final long glEndConditionalRenderNV;
/*      */   public final long glSubpixelPrecisionBiasNV;
/*      */   public final long glConservativeRasterParameterfNV;
/*      */   public final long glConservativeRasterParameteriNV;
/*      */   public final long glCopyImageSubDataNV;
/*      */   public final long glDepthRangedNV;
/*      */   public final long glClearDepthdNV;
/*      */   public final long glDepthBoundsdNV;
/*      */   public final long glDrawTextureNV;
/*      */   public final long glDrawVkImageNV;
/*      */   public final long glGetVkProcAddrNV;
/*      */   public final long glWaitVkSemaphoreNV;
/*      */   public final long glSignalVkSemaphoreNV;
/*      */   public final long glSignalVkFenceNV;
/*      */   public final long glGetMultisamplefvNV;
/*      */   public final long glSampleMaskIndexedNV;
/*      */   public final long glTexRenderbufferNV;
/*      */   public final long glDeleteFencesNV;
/*      */   public final long glGenFencesNV;
/*      */   public final long glIsFenceNV;
/*      */   public final long glTestFenceNV;
/*      */   public final long glGetFenceivNV;
/*      */   public final long glFinishFenceNV;
/*      */   public final long glSetFenceNV;
/*      */   public final long glFragmentCoverageColorNV;
/*      */   public final long glCoverageModulationTableNV;
/*      */   public final long glGetCoverageModulationTableNV;
/*      */   public final long glCoverageModulationNV;
/*      */   public final long glRenderbufferStorageMultisampleCoverageNV;
/*      */   public final long glRenderGpuMaskNV;
/*      */   public final long glMulticastBufferSubDataNV;
/*      */   public final long glMulticastCopyBufferSubDataNV;
/*      */   public final long glMulticastCopyImageSubDataNV;
/*      */   public final long glMulticastBlitFramebufferNV;
/*      */   public final long glMulticastFramebufferSampleLocationsfvNV;
/*      */   public final long glMulticastBarrierNV;
/*      */   public final long glMulticastWaitSyncNV;
/*      */   public final long glMulticastGetQueryObjectivNV;
/*      */   public final long glMulticastGetQueryObjectuivNV;
/*      */   public final long glMulticastGetQueryObjecti64vNV;
/*      */   public final long glMulticastGetQueryObjectui64vNV;
/*      */   public final long glUniform1i64NV;
/*      */   public final long glUniform2i64NV;
/*      */   public final long glUniform3i64NV;
/*      */   public final long glUniform4i64NV;
/*      */   public final long glUniform1i64vNV;
/*      */   public final long glUniform2i64vNV;
/*      */   public final long glUniform3i64vNV;
/*      */   public final long glUniform4i64vNV;
/*      */   public final long glUniform1ui64NV;
/*      */   public final long glUniform2ui64NV;
/*      */   public final long glUniform3ui64NV;
/*      */   public final long glUniform4ui64NV;
/*      */   public final long glUniform1ui64vNV;
/*      */   public final long glUniform2ui64vNV;
/*      */   public final long glUniform3ui64vNV;
/*      */   public final long glUniform4ui64vNV;
/*      */   public final long glGetUniformi64vNV;
/*      */   public final long glProgramUniform1i64NV;
/*      */   public final long glProgramUniform2i64NV;
/*      */   public final long glProgramUniform3i64NV;
/*      */   public final long glProgramUniform4i64NV;
/*      */   public final long glProgramUniform1i64vNV;
/*      */   public final long glProgramUniform2i64vNV;
/*      */   public final long glProgramUniform3i64vNV;
/*      */   public final long glProgramUniform4i64vNV;
/*      */   public final long glProgramUniform1ui64NV;
/*      */   public final long glProgramUniform2ui64NV;
/*      */   public final long glProgramUniform3ui64NV;
/*      */   public final long glProgramUniform4ui64NV;
/*      */   public final long glProgramUniform1ui64vNV;
/*      */   public final long glProgramUniform2ui64vNV;
/*      */   public final long glProgramUniform3ui64vNV;
/*      */   public final long glProgramUniform4ui64vNV;
/*      */   public final long glVertex2hNV;
/*      */   public final long glVertex2hvNV;
/*      */   public final long glVertex3hNV;
/*      */   public final long glVertex3hvNV;
/*      */   public final long glVertex4hNV;
/*      */   public final long glVertex4hvNV;
/*      */   public final long glNormal3hNV;
/*      */   public final long glNormal3hvNV;
/*      */   public final long glColor3hNV;
/*      */   public final long glColor3hvNV;
/*      */   public final long glColor4hNV;
/*      */   public final long glColor4hvNV;
/*      */   public final long glTexCoord1hNV;
/*      */   public final long glTexCoord1hvNV;
/*      */   public final long glTexCoord2hNV;
/*      */   public final long glTexCoord2hvNV;
/*      */   public final long glTexCoord3hNV;
/*      */   public final long glTexCoord3hvNV;
/*      */   public final long glTexCoord4hNV;
/*      */   public final long glTexCoord4hvNV;
/*      */   public final long glMultiTexCoord1hNV;
/*      */   public final long glMultiTexCoord1hvNV;
/*      */   public final long glMultiTexCoord2hNV;
/*      */   public final long glMultiTexCoord2hvNV;
/*      */   public final long glMultiTexCoord3hNV;
/*      */   public final long glMultiTexCoord3hvNV;
/*      */   public final long glMultiTexCoord4hNV;
/*      */   public final long glMultiTexCoord4hvNV;
/*      */   public final long glFogCoordhNV;
/*      */   public final long glFogCoordhvNV;
/*      */   public final long glSecondaryColor3hNV;
/*      */   public final long glSecondaryColor3hvNV;
/*      */   public final long glVertexWeighthNV;
/*      */   public final long glVertexWeighthvNV;
/*      */   public final long glVertexAttrib1hNV;
/*      */   public final long glVertexAttrib1hvNV;
/*      */   public final long glVertexAttrib2hNV;
/*      */   public final long glVertexAttrib2hvNV;
/*      */   public final long glVertexAttrib3hNV;
/*      */   public final long glVertexAttrib3hvNV;
/*      */   public final long glVertexAttrib4hNV;
/*      */   public final long glVertexAttrib4hvNV;
/*      */   public final long glVertexAttribs1hvNV;
/*      */   public final long glVertexAttribs2hvNV;
/*      */   public final long glVertexAttribs3hvNV;
/*      */   public final long glVertexAttribs4hvNV;
/*      */   public final long glGetInternalformatSampleivNV;
/*      */   public final long glGetMemoryObjectDetachedResourcesuivNV;
/*      */   public final long glResetMemoryObjectParameterNV;
/*      */   public final long glTexAttachMemoryNV;
/*      */   public final long glBufferAttachMemoryNV;
/*      */   public final long glTextureAttachMemoryNV;
/*      */   public final long glNamedBufferAttachMemoryNV;
/*      */   public final long glDrawMeshTasksNV;
/*      */   public final long glDrawMeshTasksIndirectNV;
/*      */   public final long glMultiDrawMeshTasksIndirectNV;
/*      */   public final long glMultiDrawMeshTasksIndirectCountNV;
/*      */   public final long glPathCommandsNV;
/*      */   public final long glPathCoordsNV;
/*      */   public final long glPathSubCommandsNV;
/*      */   public final long glPathSubCoordsNV;
/*      */   public final long glPathStringNV;
/*      */   public final long glPathGlyphsNV;
/*      */   public final long glPathGlyphRangeNV;
/*      */   public final long glPathGlyphIndexArrayNV;
/*      */   public final long glPathMemoryGlyphIndexArrayNV;
/*      */   public final long glCopyPathNV;
/*      */   public final long glWeightPathsNV;
/*      */   public final long glInterpolatePathsNV;
/*      */   public final long glTransformPathNV;
/*      */   public final long glPathParameterivNV;
/*      */   public final long glPathParameteriNV;
/*      */   public final long glPathParameterfvNV;
/*      */   public final long glPathParameterfNV;
/*      */   public final long glPathDashArrayNV;
/*      */   public final long glGenPathsNV;
/*      */   public final long glDeletePathsNV;
/*      */   public final long glIsPathNV;
/*      */   public final long glPathStencilFuncNV;
/*      */   public final long glPathStencilDepthOffsetNV;
/*      */   public final long glStencilFillPathNV;
/*      */   public final long glStencilStrokePathNV;
/*      */   public final long glStencilFillPathInstancedNV;
/*      */   public final long glStencilStrokePathInstancedNV;
/*      */   public final long glPathCoverDepthFuncNV;
/*      */   public final long glPathColorGenNV;
/*      */   public final long glPathTexGenNV;
/*      */   public final long glPathFogGenNV;
/*      */   public final long glCoverFillPathNV;
/*      */   public final long glCoverStrokePathNV;
/*      */   public final long glCoverFillPathInstancedNV;
/*      */   public final long glCoverStrokePathInstancedNV;
/*      */   public final long glStencilThenCoverFillPathNV;
/*      */   public final long glStencilThenCoverStrokePathNV;
/*      */   public final long glStencilThenCoverFillPathInstancedNV;
/*      */   public final long glStencilThenCoverStrokePathInstancedNV;
/*      */   public final long glPathGlyphIndexRangeNV;
/*      */   public final long glProgramPathFragmentInputGenNV;
/*      */   public final long glGetPathParameterivNV;
/*      */   public final long glGetPathParameterfvNV;
/*      */   public final long glGetPathCommandsNV;
/*      */   public final long glGetPathCoordsNV;
/*      */   public final long glGetPathDashArrayNV;
/*      */   public final long glGetPathMetricsNV;
/*      */   public final long glGetPathMetricRangeNV;
/*      */   public final long glGetPathSpacingNV;
/*      */   public final long glGetPathColorGenivNV;
/*      */   public final long glGetPathColorGenfvNV;
/*      */   public final long glGetPathTexGenivNV;
/*      */   public final long glGetPathTexGenfvNV;
/*      */   public final long glIsPointInFillPathNV;
/*      */   public final long glIsPointInStrokePathNV;
/*      */   public final long glGetPathLengthNV;
/*      */   public final long glPointAlongPathNV;
/*      */   public final long glMatrixLoad3x2fNV;
/*      */   public final long glMatrixLoad3x3fNV;
/*      */   public final long glMatrixLoadTranspose3x3fNV;
/*      */   public final long glMatrixMult3x2fNV;
/*      */   public final long glMatrixMult3x3fNV;
/*      */   public final long glMatrixMultTranspose3x3fNV;
/*      */   public final long glGetProgramResourcefvNV;
/*      */   public final long glPixelDataRangeNV;
/*      */   public final long glFlushPixelDataRangeNV;
/*      */   public final long glPointParameteriNV;
/*      */   public final long glPointParameterivNV;
/*      */   public final long glPrimitiveRestartNV;
/*      */   public final long glPrimitiveRestartIndexNV;
/*      */   public final long glQueryResourceNV;
/*      */   public final long glGenQueryResourceTagNV;
/*      */   public final long glDeleteQueryResourceTagNV;
/*      */   public final long glQueryResourceTagNV;
/*      */   public final long glFramebufferSampleLocationsfvNV;
/*      */   public final long glNamedFramebufferSampleLocationsfvNV;
/*      */   public final long glResolveDepthValuesNV;
/*      */   public final long glScissorExclusiveArrayvNV;
/*      */   public final long glScissorExclusiveNV;
/*      */   public final long glMakeBufferResidentNV;
/*      */   public final long glMakeBufferNonResidentNV;
/*      */   public final long glIsBufferResidentNV;
/*      */   public final long glMakeNamedBufferResidentNV;
/*      */   public final long glMakeNamedBufferNonResidentNV;
/*      */   public final long glIsNamedBufferResidentNV;
/*      */   public final long glGetBufferParameterui64vNV;
/*      */   public final long glGetNamedBufferParameterui64vNV;
/*      */   public final long glGetIntegerui64vNV;
/*      */   public final long glUniformui64NV;
/*      */   public final long glUniformui64vNV;
/*      */   public final long glGetUniformui64vNV;
/*      */   public final long glProgramUniformui64NV;
/*      */   public final long glProgramUniformui64vNV;
/*      */   public final long glBindShadingRateImageNV;
/*      */   public final long glShadingRateImagePaletteNV;
/*      */   public final long glGetShadingRateImagePaletteNV;
/*      */   public final long glShadingRateImageBarrierNV;
/*      */   public final long glShadingRateSampleOrderNV;
/*      */   public final long glShadingRateSampleOrderCustomNV;
/*      */   public final long glGetShadingRateSampleLocationivNV;
/*      */   public final long glTextureBarrierNV;
/*      */   public final long glTexImage2DMultisampleCoverageNV;
/*      */   public final long glTexImage3DMultisampleCoverageNV;
/*      */   public final long glTextureImage2DMultisampleNV;
/*      */   public final long glTextureImage3DMultisampleNV;
/*      */   public final long glTextureImage2DMultisampleCoverageNV;
/*      */   public final long glTextureImage3DMultisampleCoverageNV;
/*      */   public final long glBeginTransformFeedbackNV;
/*      */   public final long glEndTransformFeedbackNV;
/*      */   public final long glTransformFeedbackAttribsNV;
/*      */   public final long glBindBufferRangeNV;
/*      */   public final long glBindBufferOffsetNV;
/*      */   public final long glBindBufferBaseNV;
/*      */   public final long glTransformFeedbackVaryingsNV;
/*      */   public final long glActiveVaryingNV;
/*      */   public final long glGetVaryingLocationNV;
/*      */   public final long glGetActiveVaryingNV;
/*      */   public final long glGetTransformFeedbackVaryingNV;
/*      */   public final long glTransformFeedbackStreamAttribsNV;
/*      */   public final long glBindTransformFeedbackNV;
/*      */   public final long glDeleteTransformFeedbacksNV;
/*      */   public final long glGenTransformFeedbacksNV;
/*      */   public final long glIsTransformFeedbackNV;
/*      */   public final long glPauseTransformFeedbackNV;
/*      */   public final long glResumeTransformFeedbackNV;
/*      */   public final long glDrawTransformFeedbackNV;
/*      */   public final long glVertexArrayRangeNV;
/*      */   public final long glFlushVertexArrayRangeNV;
/*      */   public final long glVertexAttribL1i64NV;
/*      */   public final long glVertexAttribL2i64NV;
/*      */   public final long glVertexAttribL3i64NV;
/*      */   public final long glVertexAttribL4i64NV;
/*      */   public final long glVertexAttribL1i64vNV;
/*      */   public final long glVertexAttribL2i64vNV;
/*      */   public final long glVertexAttribL3i64vNV;
/*      */   public final long glVertexAttribL4i64vNV;
/*      */   public final long glVertexAttribL1ui64NV;
/*      */   public final long glVertexAttribL2ui64NV;
/*      */   public final long glVertexAttribL3ui64NV;
/*      */   public final long glVertexAttribL4ui64NV;
/*      */   public final long glVertexAttribL1ui64vNV;
/*      */   public final long glVertexAttribL2ui64vNV;
/*      */   public final long glVertexAttribL3ui64vNV;
/*      */   public final long glVertexAttribL4ui64vNV;
/*      */   public final long glGetVertexAttribLi64vNV;
/*      */   public final long glGetVertexAttribLui64vNV;
/*      */   public final long glVertexAttribLFormatNV;
/*      */   public final long glBufferAddressRangeNV;
/*      */   public final long glVertexFormatNV;
/*      */   public final long glNormalFormatNV;
/*      */   public final long glColorFormatNV;
/*      */   public final long glIndexFormatNV;
/*      */   public final long glTexCoordFormatNV;
/*      */   public final long glEdgeFlagFormatNV;
/*      */   public final long glSecondaryColorFormatNV;
/*      */   public final long glFogCoordFormatNV;
/*      */   public final long glVertexAttribFormatNV;
/*      */   public final long glVertexAttribIFormatNV;
/*      */   public final long glGetIntegerui64i_vNV;
/*      */   public final long glViewportSwizzleNV;
/*      */   public final long glBeginConditionalRenderNVX;
/*      */   public final long glEndConditionalRenderNVX;
/*      */   public final long glAsyncCopyImageSubDataNVX;
/*      */   public final long glAsyncCopyBufferSubDataNVX;
/*      */   public final long glUploadGpuMaskNVX;
/*      */   public final long glMulticastViewportArrayvNVX;
/*      */   public final long glMulticastScissorArrayvNVX;
/*      */   public final long glMulticastViewportPositionWScaleNVX;
/*      */   public final long glCreateProgressFenceNVX;
/*      */   public final long glSignalSemaphoreui64NVX;
/*      */   public final long glWaitSemaphoreui64NVX;
/*      */   public final long glClientWaitSemaphoreui64NVX;
/*      */   public final long glFramebufferTextureMultiviewOVR;
/*      */   public final long glNamedFramebufferTextureMultiviewOVR;
/*      */   public final boolean OpenGL11;
/*      */   public final boolean OpenGL12;
/*      */   public final boolean OpenGL13;
/*      */   public final boolean OpenGL14;
/*      */   public final boolean OpenGL15;
/*      */   public final boolean OpenGL20;
/*      */   public final boolean OpenGL21;
/*      */   public final boolean OpenGL30;
/*      */   public final boolean OpenGL31;
/*      */   public final boolean OpenGL32;
/*      */   public final boolean OpenGL33;
/*      */   public final boolean OpenGL40;
/*      */   public final boolean OpenGL41;
/*      */   public final boolean OpenGL42;
/*      */   public final boolean OpenGL43;
/*      */   public final boolean OpenGL44;
/*      */   public final boolean OpenGL45;
/*      */   public final boolean OpenGL46;
/*      */   public final boolean GL_AMD_blend_minmax_factor;
/*      */   public final boolean GL_AMD_conservative_depth;
/*      */   public final boolean GL_AMD_debug_output;
/*      */   public final boolean GL_AMD_depth_clamp_separate;
/*      */   public final boolean GL_AMD_draw_buffers_blend;
/*      */   public final boolean GL_AMD_framebuffer_multisample_advanced;
/*      */   public final boolean GL_AMD_gcn_shader;
/*      */   public final boolean GL_AMD_gpu_shader_half_float;
/*      */   public final boolean GL_AMD_gpu_shader_half_float_fetch;
/*      */   public final boolean GL_AMD_gpu_shader_int16;
/*      */   public final boolean GL_AMD_gpu_shader_int64;
/*      */   public final boolean GL_AMD_interleaved_elements;
/*      */   public final boolean GL_AMD_occlusion_query_event;
/*      */   public final boolean GL_AMD_performance_monitor;
/*      */   public final boolean GL_AMD_pinned_memory;
/*      */   public final boolean GL_AMD_query_buffer_object;
/*      */   public final boolean GL_AMD_sample_positions;
/*      */   public final boolean GL_AMD_seamless_cubemap_per_texture;
/*      */   public final boolean GL_AMD_shader_atomic_counter_ops;
/*      */   public final boolean GL_AMD_shader_ballot;
/*      */   public final boolean GL_AMD_shader_explicit_vertex_parameter;
/*      */   public final boolean GL_AMD_shader_image_load_store_lod;
/*      */   public final boolean GL_AMD_shader_stencil_export;
/*      */   public final boolean GL_AMD_shader_trinary_minmax;
/*      */   public final boolean GL_AMD_sparse_texture;
/*      */   public final boolean GL_AMD_stencil_operation_extended;
/*      */   public final boolean GL_AMD_texture_gather_bias_lod;
/*      */   public final boolean GL_AMD_texture_texture4;
/*      */   public final boolean GL_AMD_transform_feedback3_lines_triangles;
/*      */   public final boolean GL_AMD_transform_feedback4;
/*      */   public final boolean GL_AMD_vertex_shader_layer;
/*      */   public final boolean GL_AMD_vertex_shader_tessellator;
/*      */   public final boolean GL_AMD_vertex_shader_viewport_index;
/*      */   public final boolean GL_ARB_arrays_of_arrays;
/*      */   public final boolean GL_ARB_base_instance;
/*      */   public final boolean GL_ARB_bindless_texture;
/*      */   public final boolean GL_ARB_blend_func_extended;
/*      */   public final boolean GL_ARB_buffer_storage;
/*      */   public final boolean GL_ARB_cl_event;
/*      */   public final boolean GL_ARB_clear_buffer_object;
/*      */   public final boolean GL_ARB_clear_texture;
/*      */   public final boolean GL_ARB_clip_control;
/*      */   public final boolean GL_ARB_color_buffer_float;
/*      */   public final boolean GL_ARB_compatibility;
/*      */   public final boolean GL_ARB_compressed_texture_pixel_storage;
/*      */   public final boolean GL_ARB_compute_shader;
/*      */   public final boolean GL_ARB_compute_variable_group_size;
/*      */   public final boolean GL_ARB_conditional_render_inverted;
/*      */   public final boolean GL_ARB_conservative_depth;
/*      */   public final boolean GL_ARB_copy_buffer;
/*      */   public final boolean GL_ARB_copy_image;
/*      */   public final boolean GL_ARB_cull_distance;
/*      */   public final boolean GL_ARB_debug_output;
/*      */   public final boolean GL_ARB_depth_buffer_float;
/*      */   public final boolean GL_ARB_depth_clamp;
/*      */   public final boolean GL_ARB_depth_texture;
/*      */   public final boolean GL_ARB_derivative_control;
/*      */   public final boolean GL_ARB_direct_state_access;
/*      */   public final boolean GL_ARB_draw_buffers;
/*      */   public final boolean GL_ARB_draw_buffers_blend;
/*      */   public final boolean GL_ARB_draw_elements_base_vertex;
/*      */   public final boolean GL_ARB_draw_indirect;
/*      */   public final boolean GL_ARB_draw_instanced;
/*      */   public final boolean GL_ARB_enhanced_layouts;
/*      */   public final boolean GL_ARB_ES2_compatibility;
/*      */   public final boolean GL_ARB_ES3_1_compatibility;
/*      */   public final boolean GL_ARB_ES3_2_compatibility;
/*      */   public final boolean GL_ARB_ES3_compatibility;
/*      */   public final boolean GL_ARB_explicit_attrib_location;
/*      */   public final boolean GL_ARB_explicit_uniform_location;
/*      */   public final boolean GL_ARB_fragment_coord_conventions;
/*      */   public final boolean GL_ARB_fragment_layer_viewport;
/*      */   public final boolean GL_ARB_fragment_program;
/*      */   public final boolean GL_ARB_fragment_program_shadow;
/*      */   public final boolean GL_ARB_fragment_shader;
/*      */   public final boolean GL_ARB_fragment_shader_interlock;
/*      */   public final boolean GL_ARB_framebuffer_no_attachments;
/*      */   public final boolean GL_ARB_framebuffer_object;
/*      */   public final boolean GL_ARB_framebuffer_sRGB;
/*      */   public final boolean GL_ARB_geometry_shader4;
/*      */   public final boolean GL_ARB_get_program_binary;
/*      */   public final boolean GL_ARB_get_texture_sub_image;
/*      */   public final boolean GL_ARB_gl_spirv;
/*      */   public final boolean GL_ARB_gpu_shader5;
/*      */   public final boolean GL_ARB_gpu_shader_fp64;
/*      */   public final boolean GL_ARB_gpu_shader_int64;
/*      */   public final boolean GL_ARB_half_float_pixel;
/*      */   public final boolean GL_ARB_half_float_vertex;
/*      */   public final boolean GL_ARB_imaging;
/*      */   public final boolean GL_ARB_indirect_parameters;
/*      */   public final boolean GL_ARB_instanced_arrays;
/*      */   public final boolean GL_ARB_internalformat_query;
/*      */   public final boolean GL_ARB_internalformat_query2;
/*      */   public final boolean GL_ARB_invalidate_subdata;
/*      */   public final boolean GL_ARB_map_buffer_alignment;
/*      */   public final boolean GL_ARB_map_buffer_range;
/*      */   public final boolean GL_ARB_matrix_palette;
/*      */   public final boolean GL_ARB_multi_bind;
/*      */   public final boolean GL_ARB_multi_draw_indirect;
/*      */   public final boolean GL_ARB_multisample;
/*      */   public final boolean GL_ARB_multitexture;
/*      */   public final boolean GL_ARB_occlusion_query;
/*      */   public final boolean GL_ARB_occlusion_query2;
/*      */   public final boolean GL_ARB_parallel_shader_compile;
/*      */   public final boolean GL_ARB_pipeline_statistics_query;
/*      */   public final boolean GL_ARB_pixel_buffer_object;
/*      */   public final boolean GL_ARB_point_parameters;
/*      */   public final boolean GL_ARB_point_sprite;
/*      */   public final boolean GL_ARB_polygon_offset_clamp;
/*      */   public final boolean GL_ARB_post_depth_coverage;
/*      */   public final boolean GL_ARB_program_interface_query;
/*      */   public final boolean GL_ARB_provoking_vertex;
/*      */   public final boolean GL_ARB_query_buffer_object;
/*      */   public final boolean GL_ARB_robust_buffer_access_behavior;
/*      */   public final boolean GL_ARB_robustness;
/*      */   public final boolean GL_ARB_robustness_application_isolation;
/*      */   public final boolean GL_ARB_robustness_share_group_isolation;
/*      */   public final boolean GL_ARB_sample_locations;
/*      */   public final boolean GL_ARB_sample_shading;
/*      */   public final boolean GL_ARB_sampler_objects;
/*      */   public final boolean GL_ARB_seamless_cube_map;
/*      */   public final boolean GL_ARB_seamless_cubemap_per_texture;
/*      */   public final boolean GL_ARB_separate_shader_objects;
/*      */   public final boolean GL_ARB_shader_atomic_counter_ops;
/*      */   public final boolean GL_ARB_shader_atomic_counters;
/*      */   public final boolean GL_ARB_shader_ballot;
/*      */   public final boolean GL_ARB_shader_bit_encoding;
/*      */   public final boolean GL_ARB_shader_clock;
/*      */   public final boolean GL_ARB_shader_draw_parameters;
/*      */   public final boolean GL_ARB_shader_group_vote;
/*      */   public final boolean GL_ARB_shader_image_load_store;
/*      */   public final boolean GL_ARB_shader_image_size;
/*      */   public final boolean GL_ARB_shader_objects;
/*      */   public final boolean GL_ARB_shader_precision;
/*      */   public final boolean GL_ARB_shader_stencil_export;
/*      */   public final boolean GL_ARB_shader_storage_buffer_object;
/*      */   public final boolean GL_ARB_shader_subroutine;
/*      */   public final boolean GL_ARB_shader_texture_image_samples;
/*      */   public final boolean GL_ARB_shader_texture_lod;
/*      */   public final boolean GL_ARB_shader_viewport_layer_array;
/*      */   public final boolean GL_ARB_shading_language_100;
/*      */   public final boolean GL_ARB_shading_language_420pack;
/*      */   public final boolean GL_ARB_shading_language_include;
/*      */   public final boolean GL_ARB_shading_language_packing;
/*      */   public final boolean GL_ARB_shadow;
/*      */   public final boolean GL_ARB_shadow_ambient;
/*      */   public final boolean GL_ARB_sparse_buffer;
/*      */   public final boolean GL_ARB_sparse_texture;
/*      */   public final boolean GL_ARB_sparse_texture2;
/*      */   public final boolean GL_ARB_sparse_texture_clamp;
/*      */   public final boolean GL_ARB_spirv_extensions;
/*      */   public final boolean GL_ARB_stencil_texturing;
/*      */   public final boolean GL_ARB_sync;
/*      */   public final boolean GL_ARB_tessellation_shader;
/*      */   public final boolean GL_ARB_texture_barrier;
/*      */   public final boolean GL_ARB_texture_border_clamp;
/*      */   public final boolean GL_ARB_texture_buffer_object;
/*      */   public final boolean GL_ARB_texture_buffer_object_rgb32;
/*      */   public final boolean GL_ARB_texture_buffer_range;
/*      */   public final boolean GL_ARB_texture_compression;
/*      */   public final boolean GL_ARB_texture_compression_bptc;
/*      */   public final boolean GL_ARB_texture_compression_rgtc;
/*      */   public final boolean GL_ARB_texture_cube_map;
/*      */   public final boolean GL_ARB_texture_cube_map_array;
/*      */   public final boolean GL_ARB_texture_env_add;
/*      */   public final boolean GL_ARB_texture_env_combine;
/*      */   public final boolean GL_ARB_texture_env_crossbar;
/*      */   public final boolean GL_ARB_texture_env_dot3;
/*      */   public final boolean GL_ARB_texture_filter_anisotropic;
/*      */   public final boolean GL_ARB_texture_filter_minmax;
/*      */   public final boolean GL_ARB_texture_float;
/*      */   public final boolean GL_ARB_texture_gather;
/*      */   public final boolean GL_ARB_texture_mirror_clamp_to_edge;
/*      */   public final boolean GL_ARB_texture_mirrored_repeat;
/*      */   public final boolean GL_ARB_texture_multisample;
/*      */   public final boolean GL_ARB_texture_non_power_of_two;
/*      */   public final boolean GL_ARB_texture_query_levels;
/*      */   public final boolean GL_ARB_texture_query_lod;
/*      */   public final boolean GL_ARB_texture_rectangle;
/*      */   public final boolean GL_ARB_texture_rg;
/*      */   public final boolean GL_ARB_texture_rgb10_a2ui;
/*      */   public final boolean GL_ARB_texture_stencil8;
/*      */   public final boolean GL_ARB_texture_storage;
/*      */   public final boolean GL_ARB_texture_storage_multisample;
/*      */   public final boolean GL_ARB_texture_swizzle;
/*      */   public final boolean GL_ARB_texture_view;
/*      */   public final boolean GL_ARB_timer_query;
/*      */   public final boolean GL_ARB_transform_feedback2;
/*      */   public final boolean GL_ARB_transform_feedback3;
/*      */   public final boolean GL_ARB_transform_feedback_instanced;
/*      */   public final boolean GL_ARB_transform_feedback_overflow_query;
/*      */   public final boolean GL_ARB_transpose_matrix;
/*      */   public final boolean GL_ARB_uniform_buffer_object;
/*      */   public final boolean GL_ARB_vertex_array_bgra;
/*      */   public final boolean GL_ARB_vertex_array_object;
/*      */   public final boolean GL_ARB_vertex_attrib_64bit;
/*      */   public final boolean GL_ARB_vertex_attrib_binding;
/*      */   public final boolean GL_ARB_vertex_blend;
/*      */   public final boolean GL_ARB_vertex_buffer_object;
/*      */   public final boolean GL_ARB_vertex_program;
/*      */   public final boolean GL_ARB_vertex_shader;
/*      */   public final boolean GL_ARB_vertex_type_10f_11f_11f_rev;
/*      */   public final boolean GL_ARB_vertex_type_2_10_10_10_rev;
/*      */   public final boolean GL_ARB_viewport_array;
/*      */   public final boolean GL_ARB_window_pos;
/*      */   public final boolean GL_ATI_meminfo;
/*      */   public final boolean GL_ATI_shader_texture_lod;
/*      */   public final boolean GL_ATI_texture_compression_3dc;
/*      */   public final boolean GL_EXT_422_pixels;
/*      */   public final boolean GL_EXT_abgr;
/*      */   public final boolean GL_EXT_bgra;
/*      */   public final boolean GL_EXT_bindable_uniform;
/*      */   public final boolean GL_EXT_blend_color;
/*      */   public final boolean GL_EXT_blend_equation_separate;
/*      */   public final boolean GL_EXT_blend_func_separate;
/*      */   public final boolean GL_EXT_blend_minmax;
/*      */   public final boolean GL_EXT_blend_subtract;
/*      */   public final boolean GL_EXT_clip_volume_hint;
/*      */   public final boolean GL_EXT_compiled_vertex_array;
/*      */   public final boolean GL_EXT_debug_label;
/*      */   public final boolean GL_EXT_debug_marker;
/*      */   public final boolean GL_EXT_depth_bounds_test;
/*      */   public final boolean GL_EXT_direct_state_access;
/*      */   public final boolean GL_EXT_draw_buffers2;
/*      */   public final boolean GL_EXT_draw_instanced;
/*      */   public final boolean GL_EXT_EGL_image_storage;
/*      */   public final boolean GL_EXT_external_buffer;
/*      */   public final boolean GL_EXT_framebuffer_blit;
/*      */   public final boolean GL_EXT_framebuffer_multisample;
/*      */   public final boolean GL_EXT_framebuffer_multisample_blit_scaled;
/*      */   public final boolean GL_EXT_framebuffer_object;
/*      */   public final boolean GL_EXT_framebuffer_sRGB;
/*      */   public final boolean GL_EXT_geometry_shader4;
/*      */   public final boolean GL_EXT_gpu_program_parameters;
/*      */   public final boolean GL_EXT_gpu_shader4;
/*      */   public final boolean GL_EXT_memory_object;
/*      */   public final boolean GL_EXT_memory_object_fd;
/*      */   public final boolean GL_EXT_memory_object_win32;
/*      */   public final boolean GL_EXT_multiview_tessellation_geometry_shader;
/*      */   public final boolean GL_EXT_multiview_texture_multisample;
/*      */   public final boolean GL_EXT_multiview_timer_query;
/*      */   public final boolean GL_EXT_packed_depth_stencil;
/*      */   public final boolean GL_EXT_packed_float;
/*      */   public final boolean GL_EXT_pixel_buffer_object;
/*      */   public final boolean GL_EXT_point_parameters;
/*      */   public final boolean GL_EXT_polygon_offset_clamp;
/*      */   public final boolean GL_EXT_post_depth_coverage;
/*      */   public final boolean GL_EXT_provoking_vertex;
/*      */   public final boolean GL_EXT_raster_multisample;
/*      */   public final boolean GL_EXT_secondary_color;
/*      */   public final boolean GL_EXT_semaphore;
/*      */   public final boolean GL_EXT_semaphore_fd;
/*      */   public final boolean GL_EXT_semaphore_win32;
/*      */   public final boolean GL_EXT_separate_shader_objects;
/*      */   public final boolean GL_EXT_shader_framebuffer_fetch;
/*      */   public final boolean GL_EXT_shader_framebuffer_fetch_non_coherent;
/*      */   public final boolean GL_EXT_shader_image_load_formatted;
/*      */   public final boolean GL_EXT_shader_image_load_store;
/*      */   public final boolean GL_EXT_shader_integer_mix;
/*      */   public final boolean GL_EXT_shadow_funcs;
/*      */   public final boolean GL_EXT_shared_texture_palette;
/*      */   public final boolean GL_EXT_sparse_texture2;
/*      */   public final boolean GL_EXT_stencil_clear_tag;
/*      */   public final boolean GL_EXT_stencil_two_side;
/*      */   public final boolean GL_EXT_stencil_wrap;
/*      */   public final boolean GL_EXT_texture_array;
/*      */   public final boolean GL_EXT_texture_buffer_object;
/*      */   public final boolean GL_EXT_texture_compression_latc;
/*      */   public final boolean GL_EXT_texture_compression_rgtc;
/*      */   public final boolean GL_EXT_texture_compression_s3tc;
/*      */   public final boolean GL_EXT_texture_filter_anisotropic;
/*      */   public final boolean GL_EXT_texture_filter_minmax;
/*      */   public final boolean GL_EXT_texture_integer;
/*      */   public final boolean GL_EXT_texture_mirror_clamp;
/*      */   public final boolean GL_EXT_texture_shadow_lod;
/*      */   public final boolean GL_EXT_texture_shared_exponent;
/*      */   public final boolean GL_EXT_texture_snorm;
/*      */   public final boolean GL_EXT_texture_sRGB;
/*      */   public final boolean GL_EXT_texture_sRGB_decode;
/*      */   public final boolean GL_EXT_texture_sRGB_R8;
/*      */   public final boolean GL_EXT_texture_swizzle;
/*      */   public final boolean GL_EXT_timer_query;
/*      */   public final boolean GL_EXT_transform_feedback;
/*      */   public final boolean GL_EXT_vertex_array_bgra;
/*      */   public final boolean GL_EXT_vertex_attrib_64bit;
/*      */   public final boolean GL_EXT_win32_keyed_mutex;
/*      */   public final boolean GL_EXT_window_rectangles;
/*      */   public final boolean GL_EXT_x11_sync_object;
/*      */   public final boolean GL_GREMEDY_frame_terminator;
/*      */   public final boolean GL_GREMEDY_string_marker;
/*      */   public final boolean GL_INTEL_blackhole_render;
/*      */   public final boolean GL_INTEL_conservative_rasterization;
/*      */   public final boolean GL_INTEL_fragment_shader_ordering;
/*      */   public final boolean GL_INTEL_framebuffer_CMAA;
/*      */   public final boolean GL_INTEL_map_texture;
/*      */   public final boolean GL_INTEL_performance_query;
/*      */   public final boolean GL_KHR_blend_equation_advanced;
/*      */   public final boolean GL_KHR_blend_equation_advanced_coherent;
/*      */   public final boolean GL_KHR_context_flush_control;
/*      */   public final boolean GL_KHR_debug;
/*      */   public final boolean GL_KHR_no_error;
/*      */   public final boolean GL_KHR_parallel_shader_compile;
/*      */   public final boolean GL_KHR_robust_buffer_access_behavior;
/*      */   public final boolean GL_KHR_robustness;
/*      */   public final boolean GL_KHR_shader_subgroup;
/*      */   public final boolean GL_KHR_texture_compression_astc_hdr;
/*      */   public final boolean GL_KHR_texture_compression_astc_ldr;
/*      */   public final boolean GL_KHR_texture_compression_astc_sliced_3d;
/*      */   public final boolean GL_NV_alpha_to_coverage_dither_control;
/*      */   public final boolean GL_NV_bindless_multi_draw_indirect;
/*      */   public final boolean GL_NV_bindless_multi_draw_indirect_count;
/*      */   public final boolean GL_NV_bindless_texture;
/*      */   public final boolean GL_NV_blend_equation_advanced;
/*      */   public final boolean GL_NV_blend_equation_advanced_coherent;
/*      */   public final boolean GL_NV_blend_minmax_factor;
/*      */   public final boolean GL_NV_blend_square;
/*      */   public final boolean GL_NV_clip_space_w_scaling;
/*      */   public final boolean GL_NV_command_list;
/*      */   public final boolean GL_NV_compute_shader_derivatives;
/*      */   public final boolean GL_NV_conditional_render;
/*      */   public final boolean GL_NV_conservative_raster;
/*      */   public final boolean GL_NV_conservative_raster_dilate;
/*      */   public final boolean GL_NV_conservative_raster_pre_snap;
/*      */   public final boolean GL_NV_conservative_raster_pre_snap_triangles;
/*      */   public final boolean GL_NV_conservative_raster_underestimation;
/*      */   public final boolean GL_NV_copy_depth_to_color;
/*      */   public final boolean GL_NV_copy_image;
/*      */   public final boolean GL_NV_deep_texture3D;
/*      */   public final boolean GL_NV_depth_buffer_float;
/*      */   public final boolean GL_NV_depth_clamp;
/*      */   public final boolean GL_NV_draw_texture;
/*      */   public final boolean GL_NV_draw_vulkan_image;
/*      */   public final boolean GL_NV_ES3_1_compatibility;
/*      */   public final boolean GL_NV_explicit_multisample;
/*      */   public final boolean GL_NV_fence;
/*      */   public final boolean GL_NV_fill_rectangle;
/*      */   public final boolean GL_NV_float_buffer;
/*      */   public final boolean GL_NV_fog_distance;
/*      */   public final boolean GL_NV_fragment_coverage_to_color;
/*      */   public final boolean GL_NV_fragment_program4;
/*      */   public final boolean GL_NV_fragment_program_option;
/*      */   public final boolean GL_NV_fragment_shader_barycentric;
/*      */   public final boolean GL_NV_fragment_shader_interlock;
/*      */   public final boolean GL_NV_framebuffer_mixed_samples;
/*      */   public final boolean GL_NV_framebuffer_multisample_coverage;
/*      */   public final boolean GL_NV_geometry_shader4;
/*      */   public final boolean GL_NV_geometry_shader_passthrough;
/*      */   public final boolean GL_NV_gpu_multicast;
/*      */   public final boolean GL_NV_gpu_shader5;
/*      */   public final boolean GL_NV_half_float;
/*      */   public final boolean GL_NV_internalformat_sample_query;
/*      */   public final boolean GL_NV_light_max_exponent;
/*      */   public final boolean GL_NV_memory_attachment;
/*      */   public final boolean GL_NV_mesh_shader;
/*      */   public final boolean GL_NV_multisample_coverage;
/*      */   public final boolean GL_NV_multisample_filter_hint;
/*      */   public final boolean GL_NV_packed_depth_stencil;
/*      */   public final boolean GL_NV_path_rendering;
/*      */   public final boolean GL_NV_path_rendering_shared_edge;
/*      */   public final boolean GL_NV_pixel_data_range;
/*      */   public final boolean GL_NV_point_sprite;
/*      */   public final boolean GL_NV_primitive_restart;
/*      */   public final boolean GL_NV_query_resource;
/*      */   public final boolean GL_NV_query_resource_tag;
/*      */   public final boolean GL_NV_representative_fragment_test;
/*      */   public final boolean GL_NV_robustness_video_memory_purge;
/*      */   public final boolean GL_NV_sample_locations;
/*      */   public final boolean GL_NV_sample_mask_override_coverage;
/*      */   public final boolean GL_NV_scissor_exclusive;
/*      */   public final boolean GL_NV_shader_atomic_float;
/*      */   public final boolean GL_NV_shader_atomic_float64;
/*      */   public final boolean GL_NV_shader_atomic_fp16_vector;
/*      */   public final boolean GL_NV_shader_atomic_int64;
/*      */   public final boolean GL_NV_shader_buffer_load;
/*      */   public final boolean GL_NV_shader_buffer_store;
/*      */   public final boolean GL_NV_shader_subgroup_partitioned;
/*      */   public final boolean GL_NV_shader_texture_footprint;
/*      */   public final boolean GL_NV_shader_thread_group;
/*      */   public final boolean GL_NV_shader_thread_shuffle;
/*      */   public final boolean GL_NV_shading_rate_image;
/*      */   public final boolean GL_NV_stereo_view_rendering;
/*      */   public final boolean GL_NV_texgen_reflection;
/*      */   public final boolean GL_NV_texture_barrier;
/*      */   public final boolean GL_NV_texture_compression_vtc;
/*      */   public final boolean GL_NV_texture_multisample;
/*      */   public final boolean GL_NV_texture_rectangle_compressed;
/*      */   public final boolean GL_NV_transform_feedback;
/*      */   public final boolean GL_NV_transform_feedback2;
/*      */   public final boolean GL_NV_uniform_buffer_unified_memory;
/*      */   public final boolean GL_NV_vertex_array_range;
/*      */   public final boolean GL_NV_vertex_array_range2;
/*      */   public final boolean GL_NV_vertex_attrib_integer_64bit;
/*      */   public final boolean GL_NV_vertex_buffer_unified_memory;
/*      */   public final boolean GL_NV_viewport_array2;
/*      */   public final boolean GL_NV_viewport_swizzle;
/*      */   public final boolean GL_NVX_blend_equation_advanced_multi_draw_buffers;
/*      */   public final boolean GL_NVX_conditional_render;
/*      */   public final boolean GL_NVX_gpu_memory_info;
/*      */   public final boolean GL_NVX_gpu_multicast2;
/*      */   public final boolean GL_NVX_progress_fence;
/*      */   public final boolean GL_OVR_multiview;
/*      */   public final boolean GL_OVR_multiview2;
/*      */   public final boolean forwardCompatible;
/*      */   final PointerBuffer addresses;
/*      */   
/*      */   GLCapabilities(FunctionProvider provider, Set<String> ext, boolean fc) {
/* 4194 */     this.forwardCompatible = fc;
/*      */     
/* 4196 */     this.glAccum = getFunctionAddress(fc, provider, "glAccum");
/* 4197 */     this.glAlphaFunc = getFunctionAddress(fc, provider, "glAlphaFunc");
/* 4198 */     this.glAreTexturesResident = getFunctionAddress(fc, provider, "glAreTexturesResident");
/* 4199 */     this.glArrayElement = getFunctionAddress(fc, provider, "glArrayElement");
/* 4200 */     this.glBegin = getFunctionAddress(fc, provider, "glBegin");
/* 4201 */     this.glBitmap = getFunctionAddress(fc, provider, "glBitmap");
/* 4202 */     this.glCallList = getFunctionAddress(fc, provider, "glCallList");
/* 4203 */     this.glCallLists = getFunctionAddress(fc, provider, "glCallLists");
/* 4204 */     this.glClearAccum = getFunctionAddress(fc, provider, "glClearAccum");
/* 4205 */     this.glClearIndex = getFunctionAddress(fc, provider, "glClearIndex");
/* 4206 */     this.glClipPlane = getFunctionAddress(fc, provider, "glClipPlane");
/* 4207 */     this.glColor3b = getFunctionAddress(fc, provider, "glColor3b");
/* 4208 */     this.glColor3s = getFunctionAddress(fc, provider, "glColor3s");
/* 4209 */     this.glColor3i = getFunctionAddress(fc, provider, "glColor3i");
/* 4210 */     this.glColor3f = getFunctionAddress(fc, provider, "glColor3f");
/* 4211 */     this.glColor3d = getFunctionAddress(fc, provider, "glColor3d");
/* 4212 */     this.glColor3ub = getFunctionAddress(fc, provider, "glColor3ub");
/* 4213 */     this.glColor3us = getFunctionAddress(fc, provider, "glColor3us");
/* 4214 */     this.glColor3ui = getFunctionAddress(fc, provider, "glColor3ui");
/* 4215 */     this.glColor3bv = getFunctionAddress(fc, provider, "glColor3bv");
/* 4216 */     this.glColor3sv = getFunctionAddress(fc, provider, "glColor3sv");
/* 4217 */     this.glColor3iv = getFunctionAddress(fc, provider, "glColor3iv");
/* 4218 */     this.glColor3fv = getFunctionAddress(fc, provider, "glColor3fv");
/* 4219 */     this.glColor3dv = getFunctionAddress(fc, provider, "glColor3dv");
/* 4220 */     this.glColor3ubv = getFunctionAddress(fc, provider, "glColor3ubv");
/* 4221 */     this.glColor3usv = getFunctionAddress(fc, provider, "glColor3usv");
/* 4222 */     this.glColor3uiv = getFunctionAddress(fc, provider, "glColor3uiv");
/* 4223 */     this.glColor4b = getFunctionAddress(fc, provider, "glColor4b");
/* 4224 */     this.glColor4s = getFunctionAddress(fc, provider, "glColor4s");
/* 4225 */     this.glColor4i = getFunctionAddress(fc, provider, "glColor4i");
/* 4226 */     this.glColor4f = getFunctionAddress(fc, provider, "glColor4f");
/* 4227 */     this.glColor4d = getFunctionAddress(fc, provider, "glColor4d");
/* 4228 */     this.glColor4ub = getFunctionAddress(fc, provider, "glColor4ub");
/* 4229 */     this.glColor4us = getFunctionAddress(fc, provider, "glColor4us");
/* 4230 */     this.glColor4ui = getFunctionAddress(fc, provider, "glColor4ui");
/* 4231 */     this.glColor4bv = getFunctionAddress(fc, provider, "glColor4bv");
/* 4232 */     this.glColor4sv = getFunctionAddress(fc, provider, "glColor4sv");
/* 4233 */     this.glColor4iv = getFunctionAddress(fc, provider, "glColor4iv");
/* 4234 */     this.glColor4fv = getFunctionAddress(fc, provider, "glColor4fv");
/* 4235 */     this.glColor4dv = getFunctionAddress(fc, provider, "glColor4dv");
/* 4236 */     this.glColor4ubv = getFunctionAddress(fc, provider, "glColor4ubv");
/* 4237 */     this.glColor4usv = getFunctionAddress(fc, provider, "glColor4usv");
/* 4238 */     this.glColor4uiv = getFunctionAddress(fc, provider, "glColor4uiv");
/* 4239 */     this.glColorMaterial = getFunctionAddress(fc, provider, "glColorMaterial");
/* 4240 */     this.glColorPointer = getFunctionAddress(fc, provider, "glColorPointer");
/* 4241 */     this.glCopyPixels = getFunctionAddress(fc, provider, "glCopyPixels");
/* 4242 */     this.glDeleteLists = getFunctionAddress(fc, provider, "glDeleteLists");
/* 4243 */     this.glDisableClientState = provider.getFunctionAddress("glDisableClientState");
/* 4244 */     this.glDrawPixels = getFunctionAddress(fc, provider, "glDrawPixels");
/* 4245 */     this.glEdgeFlag = getFunctionAddress(fc, provider, "glEdgeFlag");
/* 4246 */     this.glEdgeFlagv = getFunctionAddress(fc, provider, "glEdgeFlagv");
/* 4247 */     this.glEdgeFlagPointer = getFunctionAddress(fc, provider, "glEdgeFlagPointer");
/* 4248 */     this.glEnableClientState = provider.getFunctionAddress("glEnableClientState");
/* 4249 */     this.glEnd = getFunctionAddress(fc, provider, "glEnd");
/* 4250 */     this.glEvalCoord1f = getFunctionAddress(fc, provider, "glEvalCoord1f");
/* 4251 */     this.glEvalCoord1fv = getFunctionAddress(fc, provider, "glEvalCoord1fv");
/* 4252 */     this.glEvalCoord1d = getFunctionAddress(fc, provider, "glEvalCoord1d");
/* 4253 */     this.glEvalCoord1dv = getFunctionAddress(fc, provider, "glEvalCoord1dv");
/* 4254 */     this.glEvalCoord2f = getFunctionAddress(fc, provider, "glEvalCoord2f");
/* 4255 */     this.glEvalCoord2fv = getFunctionAddress(fc, provider, "glEvalCoord2fv");
/* 4256 */     this.glEvalCoord2d = getFunctionAddress(fc, provider, "glEvalCoord2d");
/* 4257 */     this.glEvalCoord2dv = getFunctionAddress(fc, provider, "glEvalCoord2dv");
/* 4258 */     this.glEvalMesh1 = getFunctionAddress(fc, provider, "glEvalMesh1");
/* 4259 */     this.glEvalMesh2 = getFunctionAddress(fc, provider, "glEvalMesh2");
/* 4260 */     this.glEvalPoint1 = getFunctionAddress(fc, provider, "glEvalPoint1");
/* 4261 */     this.glEvalPoint2 = getFunctionAddress(fc, provider, "glEvalPoint2");
/* 4262 */     this.glFeedbackBuffer = getFunctionAddress(fc, provider, "glFeedbackBuffer");
/* 4263 */     this.glFogi = getFunctionAddress(fc, provider, "glFogi");
/* 4264 */     this.glFogiv = getFunctionAddress(fc, provider, "glFogiv");
/* 4265 */     this.glFogf = getFunctionAddress(fc, provider, "glFogf");
/* 4266 */     this.glFogfv = getFunctionAddress(fc, provider, "glFogfv");
/* 4267 */     this.glGenLists = getFunctionAddress(fc, provider, "glGenLists");
/* 4268 */     this.glGetClipPlane = getFunctionAddress(fc, provider, "glGetClipPlane");
/* 4269 */     this.glGetLightiv = getFunctionAddress(fc, provider, "glGetLightiv");
/* 4270 */     this.glGetLightfv = getFunctionAddress(fc, provider, "glGetLightfv");
/* 4271 */     this.glGetMapiv = getFunctionAddress(fc, provider, "glGetMapiv");
/* 4272 */     this.glGetMapfv = getFunctionAddress(fc, provider, "glGetMapfv");
/* 4273 */     this.glGetMapdv = getFunctionAddress(fc, provider, "glGetMapdv");
/* 4274 */     this.glGetMaterialiv = getFunctionAddress(fc, provider, "glGetMaterialiv");
/* 4275 */     this.glGetMaterialfv = getFunctionAddress(fc, provider, "glGetMaterialfv");
/* 4276 */     this.glGetPixelMapfv = getFunctionAddress(fc, provider, "glGetPixelMapfv");
/* 4277 */     this.glGetPixelMapusv = getFunctionAddress(fc, provider, "glGetPixelMapusv");
/* 4278 */     this.glGetPixelMapuiv = getFunctionAddress(fc, provider, "glGetPixelMapuiv");
/* 4279 */     this.glGetPolygonStipple = getFunctionAddress(fc, provider, "glGetPolygonStipple");
/* 4280 */     this.glGetTexEnviv = getFunctionAddress(fc, provider, "glGetTexEnviv");
/* 4281 */     this.glGetTexEnvfv = getFunctionAddress(fc, provider, "glGetTexEnvfv");
/* 4282 */     this.glGetTexGeniv = getFunctionAddress(fc, provider, "glGetTexGeniv");
/* 4283 */     this.glGetTexGenfv = getFunctionAddress(fc, provider, "glGetTexGenfv");
/* 4284 */     this.glGetTexGendv = getFunctionAddress(fc, provider, "glGetTexGendv");
/* 4285 */     this.glIndexi = getFunctionAddress(fc, provider, "glIndexi");
/* 4286 */     this.glIndexub = getFunctionAddress(fc, provider, "glIndexub");
/* 4287 */     this.glIndexs = getFunctionAddress(fc, provider, "glIndexs");
/* 4288 */     this.glIndexf = getFunctionAddress(fc, provider, "glIndexf");
/* 4289 */     this.glIndexd = getFunctionAddress(fc, provider, "glIndexd");
/* 4290 */     this.glIndexiv = getFunctionAddress(fc, provider, "glIndexiv");
/* 4291 */     this.glIndexubv = getFunctionAddress(fc, provider, "glIndexubv");
/* 4292 */     this.glIndexsv = getFunctionAddress(fc, provider, "glIndexsv");
/* 4293 */     this.glIndexfv = getFunctionAddress(fc, provider, "glIndexfv");
/* 4294 */     this.glIndexdv = getFunctionAddress(fc, provider, "glIndexdv");
/* 4295 */     this.glIndexMask = getFunctionAddress(fc, provider, "glIndexMask");
/* 4296 */     this.glIndexPointer = getFunctionAddress(fc, provider, "glIndexPointer");
/* 4297 */     this.glInitNames = getFunctionAddress(fc, provider, "glInitNames");
/* 4298 */     this.glInterleavedArrays = getFunctionAddress(fc, provider, "glInterleavedArrays");
/* 4299 */     this.glIsList = getFunctionAddress(fc, provider, "glIsList");
/* 4300 */     this.glLightModeli = getFunctionAddress(fc, provider, "glLightModeli");
/* 4301 */     this.glLightModelf = getFunctionAddress(fc, provider, "glLightModelf");
/* 4302 */     this.glLightModeliv = getFunctionAddress(fc, provider, "glLightModeliv");
/* 4303 */     this.glLightModelfv = getFunctionAddress(fc, provider, "glLightModelfv");
/* 4304 */     this.glLighti = getFunctionAddress(fc, provider, "glLighti");
/* 4305 */     this.glLightf = getFunctionAddress(fc, provider, "glLightf");
/* 4306 */     this.glLightiv = getFunctionAddress(fc, provider, "glLightiv");
/* 4307 */     this.glLightfv = getFunctionAddress(fc, provider, "glLightfv");
/* 4308 */     this.glLineStipple = getFunctionAddress(fc, provider, "glLineStipple");
/* 4309 */     this.glListBase = getFunctionAddress(fc, provider, "glListBase");
/* 4310 */     this.glLoadMatrixf = getFunctionAddress(fc, provider, "glLoadMatrixf");
/* 4311 */     this.glLoadMatrixd = getFunctionAddress(fc, provider, "glLoadMatrixd");
/* 4312 */     this.glLoadIdentity = getFunctionAddress(fc, provider, "glLoadIdentity");
/* 4313 */     this.glLoadName = getFunctionAddress(fc, provider, "glLoadName");
/* 4314 */     this.glMap1f = getFunctionAddress(fc, provider, "glMap1f");
/* 4315 */     this.glMap1d = getFunctionAddress(fc, provider, "glMap1d");
/* 4316 */     this.glMap2f = getFunctionAddress(fc, provider, "glMap2f");
/* 4317 */     this.glMap2d = getFunctionAddress(fc, provider, "glMap2d");
/* 4318 */     this.glMapGrid1f = getFunctionAddress(fc, provider, "glMapGrid1f");
/* 4319 */     this.glMapGrid1d = getFunctionAddress(fc, provider, "glMapGrid1d");
/* 4320 */     this.glMapGrid2f = getFunctionAddress(fc, provider, "glMapGrid2f");
/* 4321 */     this.glMapGrid2d = getFunctionAddress(fc, provider, "glMapGrid2d");
/* 4322 */     this.glMateriali = getFunctionAddress(fc, provider, "glMateriali");
/* 4323 */     this.glMaterialf = getFunctionAddress(fc, provider, "glMaterialf");
/* 4324 */     this.glMaterialiv = getFunctionAddress(fc, provider, "glMaterialiv");
/* 4325 */     this.glMaterialfv = getFunctionAddress(fc, provider, "glMaterialfv");
/* 4326 */     this.glMatrixMode = getFunctionAddress(fc, provider, "glMatrixMode");
/* 4327 */     this.glMultMatrixf = getFunctionAddress(fc, provider, "glMultMatrixf");
/* 4328 */     this.glMultMatrixd = getFunctionAddress(fc, provider, "glMultMatrixd");
/* 4329 */     this.glFrustum = getFunctionAddress(fc, provider, "glFrustum");
/* 4330 */     this.glNewList = getFunctionAddress(fc, provider, "glNewList");
/* 4331 */     this.glEndList = getFunctionAddress(fc, provider, "glEndList");
/* 4332 */     this.glNormal3f = getFunctionAddress(fc, provider, "glNormal3f");
/* 4333 */     this.glNormal3b = getFunctionAddress(fc, provider, "glNormal3b");
/* 4334 */     this.glNormal3s = getFunctionAddress(fc, provider, "glNormal3s");
/* 4335 */     this.glNormal3i = getFunctionAddress(fc, provider, "glNormal3i");
/* 4336 */     this.glNormal3d = getFunctionAddress(fc, provider, "glNormal3d");
/* 4337 */     this.glNormal3fv = getFunctionAddress(fc, provider, "glNormal3fv");
/* 4338 */     this.glNormal3bv = getFunctionAddress(fc, provider, "glNormal3bv");
/* 4339 */     this.glNormal3sv = getFunctionAddress(fc, provider, "glNormal3sv");
/* 4340 */     this.glNormal3iv = getFunctionAddress(fc, provider, "glNormal3iv");
/* 4341 */     this.glNormal3dv = getFunctionAddress(fc, provider, "glNormal3dv");
/* 4342 */     this.glNormalPointer = getFunctionAddress(fc, provider, "glNormalPointer");
/* 4343 */     this.glOrtho = getFunctionAddress(fc, provider, "glOrtho");
/* 4344 */     this.glPassThrough = getFunctionAddress(fc, provider, "glPassThrough");
/* 4345 */     this.glPixelMapfv = getFunctionAddress(fc, provider, "glPixelMapfv");
/* 4346 */     this.glPixelMapusv = getFunctionAddress(fc, provider, "glPixelMapusv");
/* 4347 */     this.glPixelMapuiv = getFunctionAddress(fc, provider, "glPixelMapuiv");
/* 4348 */     this.glPixelTransferi = getFunctionAddress(fc, provider, "glPixelTransferi");
/* 4349 */     this.glPixelTransferf = getFunctionAddress(fc, provider, "glPixelTransferf");
/* 4350 */     this.glPixelZoom = getFunctionAddress(fc, provider, "glPixelZoom");
/* 4351 */     this.glPolygonStipple = getFunctionAddress(fc, provider, "glPolygonStipple");
/* 4352 */     this.glPushAttrib = getFunctionAddress(fc, provider, "glPushAttrib");
/* 4353 */     this.glPushClientAttrib = getFunctionAddress(fc, provider, "glPushClientAttrib");
/* 4354 */     this.glPopAttrib = getFunctionAddress(fc, provider, "glPopAttrib");
/* 4355 */     this.glPopClientAttrib = getFunctionAddress(fc, provider, "glPopClientAttrib");
/* 4356 */     this.glPopMatrix = getFunctionAddress(fc, provider, "glPopMatrix");
/* 4357 */     this.glPopName = getFunctionAddress(fc, provider, "glPopName");
/* 4358 */     this.glPrioritizeTextures = getFunctionAddress(fc, provider, "glPrioritizeTextures");
/* 4359 */     this.glPushMatrix = getFunctionAddress(fc, provider, "glPushMatrix");
/* 4360 */     this.glPushName = getFunctionAddress(fc, provider, "glPushName");
/* 4361 */     this.glRasterPos2i = getFunctionAddress(fc, provider, "glRasterPos2i");
/* 4362 */     this.glRasterPos2s = getFunctionAddress(fc, provider, "glRasterPos2s");
/* 4363 */     this.glRasterPos2f = getFunctionAddress(fc, provider, "glRasterPos2f");
/* 4364 */     this.glRasterPos2d = getFunctionAddress(fc, provider, "glRasterPos2d");
/* 4365 */     this.glRasterPos2iv = getFunctionAddress(fc, provider, "glRasterPos2iv");
/* 4366 */     this.glRasterPos2sv = getFunctionAddress(fc, provider, "glRasterPos2sv");
/* 4367 */     this.glRasterPos2fv = getFunctionAddress(fc, provider, "glRasterPos2fv");
/* 4368 */     this.glRasterPos2dv = getFunctionAddress(fc, provider, "glRasterPos2dv");
/* 4369 */     this.glRasterPos3i = getFunctionAddress(fc, provider, "glRasterPos3i");
/* 4370 */     this.glRasterPos3s = getFunctionAddress(fc, provider, "glRasterPos3s");
/* 4371 */     this.glRasterPos3f = getFunctionAddress(fc, provider, "glRasterPos3f");
/* 4372 */     this.glRasterPos3d = getFunctionAddress(fc, provider, "glRasterPos3d");
/* 4373 */     this.glRasterPos3iv = getFunctionAddress(fc, provider, "glRasterPos3iv");
/* 4374 */     this.glRasterPos3sv = getFunctionAddress(fc, provider, "glRasterPos3sv");
/* 4375 */     this.glRasterPos3fv = getFunctionAddress(fc, provider, "glRasterPos3fv");
/* 4376 */     this.glRasterPos3dv = getFunctionAddress(fc, provider, "glRasterPos3dv");
/* 4377 */     this.glRasterPos4i = getFunctionAddress(fc, provider, "glRasterPos4i");
/* 4378 */     this.glRasterPos4s = getFunctionAddress(fc, provider, "glRasterPos4s");
/* 4379 */     this.glRasterPos4f = getFunctionAddress(fc, provider, "glRasterPos4f");
/* 4380 */     this.glRasterPos4d = getFunctionAddress(fc, provider, "glRasterPos4d");
/* 4381 */     this.glRasterPos4iv = getFunctionAddress(fc, provider, "glRasterPos4iv");
/* 4382 */     this.glRasterPos4sv = getFunctionAddress(fc, provider, "glRasterPos4sv");
/* 4383 */     this.glRasterPos4fv = getFunctionAddress(fc, provider, "glRasterPos4fv");
/* 4384 */     this.glRasterPos4dv = getFunctionAddress(fc, provider, "glRasterPos4dv");
/* 4385 */     this.glRecti = getFunctionAddress(fc, provider, "glRecti");
/* 4386 */     this.glRects = getFunctionAddress(fc, provider, "glRects");
/* 4387 */     this.glRectf = getFunctionAddress(fc, provider, "glRectf");
/* 4388 */     this.glRectd = getFunctionAddress(fc, provider, "glRectd");
/* 4389 */     this.glRectiv = getFunctionAddress(fc, provider, "glRectiv");
/* 4390 */     this.glRectsv = getFunctionAddress(fc, provider, "glRectsv");
/* 4391 */     this.glRectfv = getFunctionAddress(fc, provider, "glRectfv");
/* 4392 */     this.glRectdv = getFunctionAddress(fc, provider, "glRectdv");
/* 4393 */     this.glRenderMode = getFunctionAddress(fc, provider, "glRenderMode");
/* 4394 */     this.glRotatef = getFunctionAddress(fc, provider, "glRotatef");
/* 4395 */     this.glRotated = getFunctionAddress(fc, provider, "glRotated");
/* 4396 */     this.glScalef = getFunctionAddress(fc, provider, "glScalef");
/* 4397 */     this.glScaled = getFunctionAddress(fc, provider, "glScaled");
/* 4398 */     this.glSelectBuffer = getFunctionAddress(fc, provider, "glSelectBuffer");
/* 4399 */     this.glShadeModel = getFunctionAddress(fc, provider, "glShadeModel");
/* 4400 */     this.glTexCoord1f = getFunctionAddress(fc, provider, "glTexCoord1f");
/* 4401 */     this.glTexCoord1s = getFunctionAddress(fc, provider, "glTexCoord1s");
/* 4402 */     this.glTexCoord1i = getFunctionAddress(fc, provider, "glTexCoord1i");
/* 4403 */     this.glTexCoord1d = getFunctionAddress(fc, provider, "glTexCoord1d");
/* 4404 */     this.glTexCoord1fv = getFunctionAddress(fc, provider, "glTexCoord1fv");
/* 4405 */     this.glTexCoord1sv = getFunctionAddress(fc, provider, "glTexCoord1sv");
/* 4406 */     this.glTexCoord1iv = getFunctionAddress(fc, provider, "glTexCoord1iv");
/* 4407 */     this.glTexCoord1dv = getFunctionAddress(fc, provider, "glTexCoord1dv");
/* 4408 */     this.glTexCoord2f = getFunctionAddress(fc, provider, "glTexCoord2f");
/* 4409 */     this.glTexCoord2s = getFunctionAddress(fc, provider, "glTexCoord2s");
/* 4410 */     this.glTexCoord2i = getFunctionAddress(fc, provider, "glTexCoord2i");
/* 4411 */     this.glTexCoord2d = getFunctionAddress(fc, provider, "glTexCoord2d");
/* 4412 */     this.glTexCoord2fv = getFunctionAddress(fc, provider, "glTexCoord2fv");
/* 4413 */     this.glTexCoord2sv = getFunctionAddress(fc, provider, "glTexCoord2sv");
/* 4414 */     this.glTexCoord2iv = getFunctionAddress(fc, provider, "glTexCoord2iv");
/* 4415 */     this.glTexCoord2dv = getFunctionAddress(fc, provider, "glTexCoord2dv");
/* 4416 */     this.glTexCoord3f = getFunctionAddress(fc, provider, "glTexCoord3f");
/* 4417 */     this.glTexCoord3s = getFunctionAddress(fc, provider, "glTexCoord3s");
/* 4418 */     this.glTexCoord3i = getFunctionAddress(fc, provider, "glTexCoord3i");
/* 4419 */     this.glTexCoord3d = getFunctionAddress(fc, provider, "glTexCoord3d");
/* 4420 */     this.glTexCoord3fv = getFunctionAddress(fc, provider, "glTexCoord3fv");
/* 4421 */     this.glTexCoord3sv = getFunctionAddress(fc, provider, "glTexCoord3sv");
/* 4422 */     this.glTexCoord3iv = getFunctionAddress(fc, provider, "glTexCoord3iv");
/* 4423 */     this.glTexCoord3dv = getFunctionAddress(fc, provider, "glTexCoord3dv");
/* 4424 */     this.glTexCoord4f = getFunctionAddress(fc, provider, "glTexCoord4f");
/* 4425 */     this.glTexCoord4s = getFunctionAddress(fc, provider, "glTexCoord4s");
/* 4426 */     this.glTexCoord4i = getFunctionAddress(fc, provider, "glTexCoord4i");
/* 4427 */     this.glTexCoord4d = getFunctionAddress(fc, provider, "glTexCoord4d");
/* 4428 */     this.glTexCoord4fv = getFunctionAddress(fc, provider, "glTexCoord4fv");
/* 4429 */     this.glTexCoord4sv = getFunctionAddress(fc, provider, "glTexCoord4sv");
/* 4430 */     this.glTexCoord4iv = getFunctionAddress(fc, provider, "glTexCoord4iv");
/* 4431 */     this.glTexCoord4dv = getFunctionAddress(fc, provider, "glTexCoord4dv");
/* 4432 */     this.glTexCoordPointer = getFunctionAddress(fc, provider, "glTexCoordPointer");
/* 4433 */     this.glTexEnvi = getFunctionAddress(fc, provider, "glTexEnvi");
/* 4434 */     this.glTexEnviv = getFunctionAddress(fc, provider, "glTexEnviv");
/* 4435 */     this.glTexEnvf = getFunctionAddress(fc, provider, "glTexEnvf");
/* 4436 */     this.glTexEnvfv = getFunctionAddress(fc, provider, "glTexEnvfv");
/* 4437 */     this.glTexGeni = getFunctionAddress(fc, provider, "glTexGeni");
/* 4438 */     this.glTexGeniv = getFunctionAddress(fc, provider, "glTexGeniv");
/* 4439 */     this.glTexGenf = getFunctionAddress(fc, provider, "glTexGenf");
/* 4440 */     this.glTexGenfv = getFunctionAddress(fc, provider, "glTexGenfv");
/* 4441 */     this.glTexGend = getFunctionAddress(fc, provider, "glTexGend");
/* 4442 */     this.glTexGendv = getFunctionAddress(fc, provider, "glTexGendv");
/* 4443 */     this.glTranslatef = getFunctionAddress(fc, provider, "glTranslatef");
/* 4444 */     this.glTranslated = getFunctionAddress(fc, provider, "glTranslated");
/* 4445 */     this.glVertex2f = getFunctionAddress(fc, provider, "glVertex2f");
/* 4446 */     this.glVertex2s = getFunctionAddress(fc, provider, "glVertex2s");
/* 4447 */     this.glVertex2i = getFunctionAddress(fc, provider, "glVertex2i");
/* 4448 */     this.glVertex2d = getFunctionAddress(fc, provider, "glVertex2d");
/* 4449 */     this.glVertex2fv = getFunctionAddress(fc, provider, "glVertex2fv");
/* 4450 */     this.glVertex2sv = getFunctionAddress(fc, provider, "glVertex2sv");
/* 4451 */     this.glVertex2iv = getFunctionAddress(fc, provider, "glVertex2iv");
/* 4452 */     this.glVertex2dv = getFunctionAddress(fc, provider, "glVertex2dv");
/* 4453 */     this.glVertex3f = getFunctionAddress(fc, provider, "glVertex3f");
/* 4454 */     this.glVertex3s = getFunctionAddress(fc, provider, "glVertex3s");
/* 4455 */     this.glVertex3i = getFunctionAddress(fc, provider, "glVertex3i");
/* 4456 */     this.glVertex3d = getFunctionAddress(fc, provider, "glVertex3d");
/* 4457 */     this.glVertex3fv = getFunctionAddress(fc, provider, "glVertex3fv");
/* 4458 */     this.glVertex3sv = getFunctionAddress(fc, provider, "glVertex3sv");
/* 4459 */     this.glVertex3iv = getFunctionAddress(fc, provider, "glVertex3iv");
/* 4460 */     this.glVertex3dv = getFunctionAddress(fc, provider, "glVertex3dv");
/* 4461 */     this.glVertex4f = getFunctionAddress(fc, provider, "glVertex4f");
/* 4462 */     this.glVertex4s = getFunctionAddress(fc, provider, "glVertex4s");
/* 4463 */     this.glVertex4i = getFunctionAddress(fc, provider, "glVertex4i");
/* 4464 */     this.glVertex4d = getFunctionAddress(fc, provider, "glVertex4d");
/* 4465 */     this.glVertex4fv = getFunctionAddress(fc, provider, "glVertex4fv");
/* 4466 */     this.glVertex4sv = getFunctionAddress(fc, provider, "glVertex4sv");
/* 4467 */     this.glVertex4iv = getFunctionAddress(fc, provider, "glVertex4iv");
/* 4468 */     this.glVertex4dv = getFunctionAddress(fc, provider, "glVertex4dv");
/* 4469 */     this.glVertexPointer = getFunctionAddress(fc, provider, "glVertexPointer");
/* 4470 */     this.glEnable = provider.getFunctionAddress("glEnable");
/* 4471 */     this.glDisable = provider.getFunctionAddress("glDisable");
/* 4472 */     this.glBindTexture = provider.getFunctionAddress("glBindTexture");
/* 4473 */     this.glBlendFunc = provider.getFunctionAddress("glBlendFunc");
/* 4474 */     this.glClear = provider.getFunctionAddress("glClear");
/* 4475 */     this.glClearColor = provider.getFunctionAddress("glClearColor");
/* 4476 */     this.glClearDepth = provider.getFunctionAddress("glClearDepth");
/* 4477 */     this.glClearStencil = provider.getFunctionAddress("glClearStencil");
/* 4478 */     this.glColorMask = provider.getFunctionAddress("glColorMask");
/* 4479 */     this.glCullFace = provider.getFunctionAddress("glCullFace");
/* 4480 */     this.glDepthFunc = provider.getFunctionAddress("glDepthFunc");
/* 4481 */     this.glDepthMask = provider.getFunctionAddress("glDepthMask");
/* 4482 */     this.glDepthRange = provider.getFunctionAddress("glDepthRange");
/* 4483 */     this.glDrawArrays = provider.getFunctionAddress("glDrawArrays");
/* 4484 */     this.glDrawBuffer = provider.getFunctionAddress("glDrawBuffer");
/* 4485 */     this.glDrawElements = provider.getFunctionAddress("glDrawElements");
/* 4486 */     this.glFinish = provider.getFunctionAddress("glFinish");
/* 4487 */     this.glFlush = provider.getFunctionAddress("glFlush");
/* 4488 */     this.glFrontFace = provider.getFunctionAddress("glFrontFace");
/* 4489 */     this.glGenTextures = provider.getFunctionAddress("glGenTextures");
/* 4490 */     this.glDeleteTextures = provider.getFunctionAddress("glDeleteTextures");
/* 4491 */     this.glGetBooleanv = provider.getFunctionAddress("glGetBooleanv");
/* 4492 */     this.glGetFloatv = provider.getFunctionAddress("glGetFloatv");
/* 4493 */     this.glGetIntegerv = provider.getFunctionAddress("glGetIntegerv");
/* 4494 */     this.glGetDoublev = provider.getFunctionAddress("glGetDoublev");
/* 4495 */     this.glGetError = provider.getFunctionAddress("glGetError");
/* 4496 */     this.glGetPointerv = provider.getFunctionAddress("glGetPointerv");
/* 4497 */     this.glGetString = provider.getFunctionAddress("glGetString");
/* 4498 */     this.glGetTexImage = provider.getFunctionAddress("glGetTexImage");
/* 4499 */     this.glGetTexLevelParameteriv = provider.getFunctionAddress("glGetTexLevelParameteriv");
/* 4500 */     this.glGetTexLevelParameterfv = provider.getFunctionAddress("glGetTexLevelParameterfv");
/* 4501 */     this.glGetTexParameteriv = provider.getFunctionAddress("glGetTexParameteriv");
/* 4502 */     this.glGetTexParameterfv = provider.getFunctionAddress("glGetTexParameterfv");
/* 4503 */     this.glHint = provider.getFunctionAddress("glHint");
/* 4504 */     this.glIsEnabled = provider.getFunctionAddress("glIsEnabled");
/* 4505 */     this.glIsTexture = provider.getFunctionAddress("glIsTexture");
/* 4506 */     this.glLineWidth = provider.getFunctionAddress("glLineWidth");
/* 4507 */     this.glLogicOp = provider.getFunctionAddress("glLogicOp");
/* 4508 */     this.glPixelStorei = provider.getFunctionAddress("glPixelStorei");
/* 4509 */     this.glPixelStoref = provider.getFunctionAddress("glPixelStoref");
/* 4510 */     this.glPointSize = provider.getFunctionAddress("glPointSize");
/* 4511 */     this.glPolygonMode = provider.getFunctionAddress("glPolygonMode");
/* 4512 */     this.glPolygonOffset = provider.getFunctionAddress("glPolygonOffset");
/* 4513 */     this.glReadBuffer = provider.getFunctionAddress("glReadBuffer");
/* 4514 */     this.glReadPixels = provider.getFunctionAddress("glReadPixels");
/* 4515 */     this.glScissor = provider.getFunctionAddress("glScissor");
/* 4516 */     this.glStencilFunc = provider.getFunctionAddress("glStencilFunc");
/* 4517 */     this.glStencilMask = provider.getFunctionAddress("glStencilMask");
/* 4518 */     this.glStencilOp = provider.getFunctionAddress("glStencilOp");
/* 4519 */     this.glTexImage1D = provider.getFunctionAddress("glTexImage1D");
/* 4520 */     this.glTexImage2D = provider.getFunctionAddress("glTexImage2D");
/* 4521 */     this.glCopyTexImage1D = provider.getFunctionAddress("glCopyTexImage1D");
/* 4522 */     this.glCopyTexImage2D = provider.getFunctionAddress("glCopyTexImage2D");
/* 4523 */     this.glCopyTexSubImage1D = provider.getFunctionAddress("glCopyTexSubImage1D");
/* 4524 */     this.glCopyTexSubImage2D = provider.getFunctionAddress("glCopyTexSubImage2D");
/* 4525 */     this.glTexParameteri = provider.getFunctionAddress("glTexParameteri");
/* 4526 */     this.glTexParameteriv = provider.getFunctionAddress("glTexParameteriv");
/* 4527 */     this.glTexParameterf = provider.getFunctionAddress("glTexParameterf");
/* 4528 */     this.glTexParameterfv = provider.getFunctionAddress("glTexParameterfv");
/* 4529 */     this.glTexSubImage1D = provider.getFunctionAddress("glTexSubImage1D");
/* 4530 */     this.glTexSubImage2D = provider.getFunctionAddress("glTexSubImage2D");
/* 4531 */     this.glViewport = provider.getFunctionAddress("glViewport");
/* 4532 */     this.glTexImage3D = provider.getFunctionAddress("glTexImage3D");
/* 4533 */     this.glTexSubImage3D = provider.getFunctionAddress("glTexSubImage3D");
/* 4534 */     this.glCopyTexSubImage3D = provider.getFunctionAddress("glCopyTexSubImage3D");
/* 4535 */     this.glDrawRangeElements = provider.getFunctionAddress("glDrawRangeElements");
/* 4536 */     this.glClientActiveTexture = getFunctionAddress(fc, provider, "glClientActiveTexture");
/* 4537 */     this.glMultiTexCoord1f = getFunctionAddress(fc, provider, "glMultiTexCoord1f");
/* 4538 */     this.glMultiTexCoord1s = getFunctionAddress(fc, provider, "glMultiTexCoord1s");
/* 4539 */     this.glMultiTexCoord1i = getFunctionAddress(fc, provider, "glMultiTexCoord1i");
/* 4540 */     this.glMultiTexCoord1d = getFunctionAddress(fc, provider, "glMultiTexCoord1d");
/* 4541 */     this.glMultiTexCoord1fv = getFunctionAddress(fc, provider, "glMultiTexCoord1fv");
/* 4542 */     this.glMultiTexCoord1sv = getFunctionAddress(fc, provider, "glMultiTexCoord1sv");
/* 4543 */     this.glMultiTexCoord1iv = getFunctionAddress(fc, provider, "glMultiTexCoord1iv");
/* 4544 */     this.glMultiTexCoord1dv = getFunctionAddress(fc, provider, "glMultiTexCoord1dv");
/* 4545 */     this.glMultiTexCoord2f = getFunctionAddress(fc, provider, "glMultiTexCoord2f");
/* 4546 */     this.glMultiTexCoord2s = getFunctionAddress(fc, provider, "glMultiTexCoord2s");
/* 4547 */     this.glMultiTexCoord2i = getFunctionAddress(fc, provider, "glMultiTexCoord2i");
/* 4548 */     this.glMultiTexCoord2d = getFunctionAddress(fc, provider, "glMultiTexCoord2d");
/* 4549 */     this.glMultiTexCoord2fv = getFunctionAddress(fc, provider, "glMultiTexCoord2fv");
/* 4550 */     this.glMultiTexCoord2sv = getFunctionAddress(fc, provider, "glMultiTexCoord2sv");
/* 4551 */     this.glMultiTexCoord2iv = getFunctionAddress(fc, provider, "glMultiTexCoord2iv");
/* 4552 */     this.glMultiTexCoord2dv = getFunctionAddress(fc, provider, "glMultiTexCoord2dv");
/* 4553 */     this.glMultiTexCoord3f = getFunctionAddress(fc, provider, "glMultiTexCoord3f");
/* 4554 */     this.glMultiTexCoord3s = getFunctionAddress(fc, provider, "glMultiTexCoord3s");
/* 4555 */     this.glMultiTexCoord3i = getFunctionAddress(fc, provider, "glMultiTexCoord3i");
/* 4556 */     this.glMultiTexCoord3d = getFunctionAddress(fc, provider, "glMultiTexCoord3d");
/* 4557 */     this.glMultiTexCoord3fv = getFunctionAddress(fc, provider, "glMultiTexCoord3fv");
/* 4558 */     this.glMultiTexCoord3sv = getFunctionAddress(fc, provider, "glMultiTexCoord3sv");
/* 4559 */     this.glMultiTexCoord3iv = getFunctionAddress(fc, provider, "glMultiTexCoord3iv");
/* 4560 */     this.glMultiTexCoord3dv = getFunctionAddress(fc, provider, "glMultiTexCoord3dv");
/* 4561 */     this.glMultiTexCoord4f = getFunctionAddress(fc, provider, "glMultiTexCoord4f");
/* 4562 */     this.glMultiTexCoord4s = getFunctionAddress(fc, provider, "glMultiTexCoord4s");
/* 4563 */     this.glMultiTexCoord4i = getFunctionAddress(fc, provider, "glMultiTexCoord4i");
/* 4564 */     this.glMultiTexCoord4d = getFunctionAddress(fc, provider, "glMultiTexCoord4d");
/* 4565 */     this.glMultiTexCoord4fv = getFunctionAddress(fc, provider, "glMultiTexCoord4fv");
/* 4566 */     this.glMultiTexCoord4sv = getFunctionAddress(fc, provider, "glMultiTexCoord4sv");
/* 4567 */     this.glMultiTexCoord4iv = getFunctionAddress(fc, provider, "glMultiTexCoord4iv");
/* 4568 */     this.glMultiTexCoord4dv = getFunctionAddress(fc, provider, "glMultiTexCoord4dv");
/* 4569 */     this.glLoadTransposeMatrixf = getFunctionAddress(fc, provider, "glLoadTransposeMatrixf");
/* 4570 */     this.glLoadTransposeMatrixd = getFunctionAddress(fc, provider, "glLoadTransposeMatrixd");
/* 4571 */     this.glMultTransposeMatrixf = getFunctionAddress(fc, provider, "glMultTransposeMatrixf");
/* 4572 */     this.glMultTransposeMatrixd = getFunctionAddress(fc, provider, "glMultTransposeMatrixd");
/* 4573 */     this.glCompressedTexImage3D = provider.getFunctionAddress("glCompressedTexImage3D");
/* 4574 */     this.glCompressedTexImage2D = provider.getFunctionAddress("glCompressedTexImage2D");
/* 4575 */     this.glCompressedTexImage1D = provider.getFunctionAddress("glCompressedTexImage1D");
/* 4576 */     this.glCompressedTexSubImage3D = provider.getFunctionAddress("glCompressedTexSubImage3D");
/* 4577 */     this.glCompressedTexSubImage2D = provider.getFunctionAddress("glCompressedTexSubImage2D");
/* 4578 */     this.glCompressedTexSubImage1D = provider.getFunctionAddress("glCompressedTexSubImage1D");
/* 4579 */     this.glGetCompressedTexImage = provider.getFunctionAddress("glGetCompressedTexImage");
/* 4580 */     this.glSampleCoverage = provider.getFunctionAddress("glSampleCoverage");
/* 4581 */     this.glActiveTexture = provider.getFunctionAddress("glActiveTexture");
/* 4582 */     this.glFogCoordf = getFunctionAddress(fc, provider, "glFogCoordf");
/* 4583 */     this.glFogCoordd = getFunctionAddress(fc, provider, "glFogCoordd");
/* 4584 */     this.glFogCoordfv = getFunctionAddress(fc, provider, "glFogCoordfv");
/* 4585 */     this.glFogCoorddv = getFunctionAddress(fc, provider, "glFogCoorddv");
/* 4586 */     this.glFogCoordPointer = getFunctionAddress(fc, provider, "glFogCoordPointer");
/* 4587 */     this.glSecondaryColor3b = getFunctionAddress(fc, provider, "glSecondaryColor3b");
/* 4588 */     this.glSecondaryColor3s = getFunctionAddress(fc, provider, "glSecondaryColor3s");
/* 4589 */     this.glSecondaryColor3i = getFunctionAddress(fc, provider, "glSecondaryColor3i");
/* 4590 */     this.glSecondaryColor3f = getFunctionAddress(fc, provider, "glSecondaryColor3f");
/* 4591 */     this.glSecondaryColor3d = getFunctionAddress(fc, provider, "glSecondaryColor3d");
/* 4592 */     this.glSecondaryColor3ub = getFunctionAddress(fc, provider, "glSecondaryColor3ub");
/* 4593 */     this.glSecondaryColor3us = getFunctionAddress(fc, provider, "glSecondaryColor3us");
/* 4594 */     this.glSecondaryColor3ui = getFunctionAddress(fc, provider, "glSecondaryColor3ui");
/* 4595 */     this.glSecondaryColor3bv = getFunctionAddress(fc, provider, "glSecondaryColor3bv");
/* 4596 */     this.glSecondaryColor3sv = getFunctionAddress(fc, provider, "glSecondaryColor3sv");
/* 4597 */     this.glSecondaryColor3iv = getFunctionAddress(fc, provider, "glSecondaryColor3iv");
/* 4598 */     this.glSecondaryColor3fv = getFunctionAddress(fc, provider, "glSecondaryColor3fv");
/* 4599 */     this.glSecondaryColor3dv = getFunctionAddress(fc, provider, "glSecondaryColor3dv");
/* 4600 */     this.glSecondaryColor3ubv = getFunctionAddress(fc, provider, "glSecondaryColor3ubv");
/* 4601 */     this.glSecondaryColor3usv = getFunctionAddress(fc, provider, "glSecondaryColor3usv");
/* 4602 */     this.glSecondaryColor3uiv = getFunctionAddress(fc, provider, "glSecondaryColor3uiv");
/* 4603 */     this.glSecondaryColorPointer = getFunctionAddress(fc, provider, "glSecondaryColorPointer");
/* 4604 */     this.glWindowPos2i = getFunctionAddress(fc, provider, "glWindowPos2i");
/* 4605 */     this.glWindowPos2s = getFunctionAddress(fc, provider, "glWindowPos2s");
/* 4606 */     this.glWindowPos2f = getFunctionAddress(fc, provider, "glWindowPos2f");
/* 4607 */     this.glWindowPos2d = getFunctionAddress(fc, provider, "glWindowPos2d");
/* 4608 */     this.glWindowPos2iv = getFunctionAddress(fc, provider, "glWindowPos2iv");
/* 4609 */     this.glWindowPos2sv = getFunctionAddress(fc, provider, "glWindowPos2sv");
/* 4610 */     this.glWindowPos2fv = getFunctionAddress(fc, provider, "glWindowPos2fv");
/* 4611 */     this.glWindowPos2dv = getFunctionAddress(fc, provider, "glWindowPos2dv");
/* 4612 */     this.glWindowPos3i = getFunctionAddress(fc, provider, "glWindowPos3i");
/* 4613 */     this.glWindowPos3s = getFunctionAddress(fc, provider, "glWindowPos3s");
/* 4614 */     this.glWindowPos3f = getFunctionAddress(fc, provider, "glWindowPos3f");
/* 4615 */     this.glWindowPos3d = getFunctionAddress(fc, provider, "glWindowPos3d");
/* 4616 */     this.glWindowPos3iv = getFunctionAddress(fc, provider, "glWindowPos3iv");
/* 4617 */     this.glWindowPos3sv = getFunctionAddress(fc, provider, "glWindowPos3sv");
/* 4618 */     this.glWindowPos3fv = getFunctionAddress(fc, provider, "glWindowPos3fv");
/* 4619 */     this.glWindowPos3dv = getFunctionAddress(fc, provider, "glWindowPos3dv");
/* 4620 */     this.glBlendColor = provider.getFunctionAddress("glBlendColor");
/* 4621 */     this.glBlendEquation = provider.getFunctionAddress("glBlendEquation");
/* 4622 */     this.glMultiDrawArrays = provider.getFunctionAddress("glMultiDrawArrays");
/* 4623 */     this.glMultiDrawElements = provider.getFunctionAddress("glMultiDrawElements");
/* 4624 */     this.glPointParameterf = provider.getFunctionAddress("glPointParameterf");
/* 4625 */     this.glPointParameteri = provider.getFunctionAddress("glPointParameteri");
/* 4626 */     this.glPointParameterfv = provider.getFunctionAddress("glPointParameterfv");
/* 4627 */     this.glPointParameteriv = provider.getFunctionAddress("glPointParameteriv");
/* 4628 */     this.glBlendFuncSeparate = provider.getFunctionAddress("glBlendFuncSeparate");
/* 4629 */     this.glBindBuffer = provider.getFunctionAddress("glBindBuffer");
/* 4630 */     this.glDeleteBuffers = provider.getFunctionAddress("glDeleteBuffers");
/* 4631 */     this.glGenBuffers = provider.getFunctionAddress("glGenBuffers");
/* 4632 */     this.glIsBuffer = provider.getFunctionAddress("glIsBuffer");
/* 4633 */     this.glBufferData = provider.getFunctionAddress("glBufferData");
/* 4634 */     this.glBufferSubData = provider.getFunctionAddress("glBufferSubData");
/* 4635 */     this.glGetBufferSubData = provider.getFunctionAddress("glGetBufferSubData");
/* 4636 */     this.glMapBuffer = provider.getFunctionAddress("glMapBuffer");
/* 4637 */     this.glUnmapBuffer = provider.getFunctionAddress("glUnmapBuffer");
/* 4638 */     this.glGetBufferParameteriv = provider.getFunctionAddress("glGetBufferParameteriv");
/* 4639 */     this.glGetBufferPointerv = provider.getFunctionAddress("glGetBufferPointerv");
/* 4640 */     this.glGenQueries = provider.getFunctionAddress("glGenQueries");
/* 4641 */     this.glDeleteQueries = provider.getFunctionAddress("glDeleteQueries");
/* 4642 */     this.glIsQuery = provider.getFunctionAddress("glIsQuery");
/* 4643 */     this.glBeginQuery = provider.getFunctionAddress("glBeginQuery");
/* 4644 */     this.glEndQuery = provider.getFunctionAddress("glEndQuery");
/* 4645 */     this.glGetQueryiv = provider.getFunctionAddress("glGetQueryiv");
/* 4646 */     this.glGetQueryObjectiv = provider.getFunctionAddress("glGetQueryObjectiv");
/* 4647 */     this.glGetQueryObjectuiv = provider.getFunctionAddress("glGetQueryObjectuiv");
/* 4648 */     this.glCreateProgram = provider.getFunctionAddress("glCreateProgram");
/* 4649 */     this.glDeleteProgram = provider.getFunctionAddress("glDeleteProgram");
/* 4650 */     this.glIsProgram = provider.getFunctionAddress("glIsProgram");
/* 4651 */     this.glCreateShader = provider.getFunctionAddress("glCreateShader");
/* 4652 */     this.glDeleteShader = provider.getFunctionAddress("glDeleteShader");
/* 4653 */     this.glIsShader = provider.getFunctionAddress("glIsShader");
/* 4654 */     this.glAttachShader = provider.getFunctionAddress("glAttachShader");
/* 4655 */     this.glDetachShader = provider.getFunctionAddress("glDetachShader");
/* 4656 */     this.glShaderSource = provider.getFunctionAddress("glShaderSource");
/* 4657 */     this.glCompileShader = provider.getFunctionAddress("glCompileShader");
/* 4658 */     this.glLinkProgram = provider.getFunctionAddress("glLinkProgram");
/* 4659 */     this.glUseProgram = provider.getFunctionAddress("glUseProgram");
/* 4660 */     this.glValidateProgram = provider.getFunctionAddress("glValidateProgram");
/* 4661 */     this.glUniform1f = provider.getFunctionAddress("glUniform1f");
/* 4662 */     this.glUniform2f = provider.getFunctionAddress("glUniform2f");
/* 4663 */     this.glUniform3f = provider.getFunctionAddress("glUniform3f");
/* 4664 */     this.glUniform4f = provider.getFunctionAddress("glUniform4f");
/* 4665 */     this.glUniform1i = provider.getFunctionAddress("glUniform1i");
/* 4666 */     this.glUniform2i = provider.getFunctionAddress("glUniform2i");
/* 4667 */     this.glUniform3i = provider.getFunctionAddress("glUniform3i");
/* 4668 */     this.glUniform4i = provider.getFunctionAddress("glUniform4i");
/* 4669 */     this.glUniform1fv = provider.getFunctionAddress("glUniform1fv");
/* 4670 */     this.glUniform2fv = provider.getFunctionAddress("glUniform2fv");
/* 4671 */     this.glUniform3fv = provider.getFunctionAddress("glUniform3fv");
/* 4672 */     this.glUniform4fv = provider.getFunctionAddress("glUniform4fv");
/* 4673 */     this.glUniform1iv = provider.getFunctionAddress("glUniform1iv");
/* 4674 */     this.glUniform2iv = provider.getFunctionAddress("glUniform2iv");
/* 4675 */     this.glUniform3iv = provider.getFunctionAddress("glUniform3iv");
/* 4676 */     this.glUniform4iv = provider.getFunctionAddress("glUniform4iv");
/* 4677 */     this.glUniformMatrix2fv = provider.getFunctionAddress("glUniformMatrix2fv");
/* 4678 */     this.glUniformMatrix3fv = provider.getFunctionAddress("glUniformMatrix3fv");
/* 4679 */     this.glUniformMatrix4fv = provider.getFunctionAddress("glUniformMatrix4fv");
/* 4680 */     this.glGetShaderiv = provider.getFunctionAddress("glGetShaderiv");
/* 4681 */     this.glGetProgramiv = provider.getFunctionAddress("glGetProgramiv");
/* 4682 */     this.glGetShaderInfoLog = provider.getFunctionAddress("glGetShaderInfoLog");
/* 4683 */     this.glGetProgramInfoLog = provider.getFunctionAddress("glGetProgramInfoLog");
/* 4684 */     this.glGetAttachedShaders = provider.getFunctionAddress("glGetAttachedShaders");
/* 4685 */     this.glGetUniformLocation = provider.getFunctionAddress("glGetUniformLocation");
/* 4686 */     this.glGetActiveUniform = provider.getFunctionAddress("glGetActiveUniform");
/* 4687 */     this.glGetUniformfv = provider.getFunctionAddress("glGetUniformfv");
/* 4688 */     this.glGetUniformiv = provider.getFunctionAddress("glGetUniformiv");
/* 4689 */     this.glGetShaderSource = provider.getFunctionAddress("glGetShaderSource");
/* 4690 */     this.glVertexAttrib1f = provider.getFunctionAddress("glVertexAttrib1f");
/* 4691 */     this.glVertexAttrib1s = provider.getFunctionAddress("glVertexAttrib1s");
/* 4692 */     this.glVertexAttrib1d = provider.getFunctionAddress("glVertexAttrib1d");
/* 4693 */     this.glVertexAttrib2f = provider.getFunctionAddress("glVertexAttrib2f");
/* 4694 */     this.glVertexAttrib2s = provider.getFunctionAddress("glVertexAttrib2s");
/* 4695 */     this.glVertexAttrib2d = provider.getFunctionAddress("glVertexAttrib2d");
/* 4696 */     this.glVertexAttrib3f = provider.getFunctionAddress("glVertexAttrib3f");
/* 4697 */     this.glVertexAttrib3s = provider.getFunctionAddress("glVertexAttrib3s");
/* 4698 */     this.glVertexAttrib3d = provider.getFunctionAddress("glVertexAttrib3d");
/* 4699 */     this.glVertexAttrib4f = provider.getFunctionAddress("glVertexAttrib4f");
/* 4700 */     this.glVertexAttrib4s = provider.getFunctionAddress("glVertexAttrib4s");
/* 4701 */     this.glVertexAttrib4d = provider.getFunctionAddress("glVertexAttrib4d");
/* 4702 */     this.glVertexAttrib4Nub = provider.getFunctionAddress("glVertexAttrib4Nub");
/* 4703 */     this.glVertexAttrib1fv = provider.getFunctionAddress("glVertexAttrib1fv");
/* 4704 */     this.glVertexAttrib1sv = provider.getFunctionAddress("glVertexAttrib1sv");
/* 4705 */     this.glVertexAttrib1dv = provider.getFunctionAddress("glVertexAttrib1dv");
/* 4706 */     this.glVertexAttrib2fv = provider.getFunctionAddress("glVertexAttrib2fv");
/* 4707 */     this.glVertexAttrib2sv = provider.getFunctionAddress("glVertexAttrib2sv");
/* 4708 */     this.glVertexAttrib2dv = provider.getFunctionAddress("glVertexAttrib2dv");
/* 4709 */     this.glVertexAttrib3fv = provider.getFunctionAddress("glVertexAttrib3fv");
/* 4710 */     this.glVertexAttrib3sv = provider.getFunctionAddress("glVertexAttrib3sv");
/* 4711 */     this.glVertexAttrib3dv = provider.getFunctionAddress("glVertexAttrib3dv");
/* 4712 */     this.glVertexAttrib4fv = provider.getFunctionAddress("glVertexAttrib4fv");
/* 4713 */     this.glVertexAttrib4sv = provider.getFunctionAddress("glVertexAttrib4sv");
/* 4714 */     this.glVertexAttrib4dv = provider.getFunctionAddress("glVertexAttrib4dv");
/* 4715 */     this.glVertexAttrib4iv = provider.getFunctionAddress("glVertexAttrib4iv");
/* 4716 */     this.glVertexAttrib4bv = provider.getFunctionAddress("glVertexAttrib4bv");
/* 4717 */     this.glVertexAttrib4ubv = provider.getFunctionAddress("glVertexAttrib4ubv");
/* 4718 */     this.glVertexAttrib4usv = provider.getFunctionAddress("glVertexAttrib4usv");
/* 4719 */     this.glVertexAttrib4uiv = provider.getFunctionAddress("glVertexAttrib4uiv");
/* 4720 */     this.glVertexAttrib4Nbv = provider.getFunctionAddress("glVertexAttrib4Nbv");
/* 4721 */     this.glVertexAttrib4Nsv = provider.getFunctionAddress("glVertexAttrib4Nsv");
/* 4722 */     this.glVertexAttrib4Niv = provider.getFunctionAddress("glVertexAttrib4Niv");
/* 4723 */     this.glVertexAttrib4Nubv = provider.getFunctionAddress("glVertexAttrib4Nubv");
/* 4724 */     this.glVertexAttrib4Nusv = provider.getFunctionAddress("glVertexAttrib4Nusv");
/* 4725 */     this.glVertexAttrib4Nuiv = provider.getFunctionAddress("glVertexAttrib4Nuiv");
/* 4726 */     this.glVertexAttribPointer = provider.getFunctionAddress("glVertexAttribPointer");
/* 4727 */     this.glEnableVertexAttribArray = provider.getFunctionAddress("glEnableVertexAttribArray");
/* 4728 */     this.glDisableVertexAttribArray = provider.getFunctionAddress("glDisableVertexAttribArray");
/* 4729 */     this.glBindAttribLocation = provider.getFunctionAddress("glBindAttribLocation");
/* 4730 */     this.glGetActiveAttrib = provider.getFunctionAddress("glGetActiveAttrib");
/* 4731 */     this.glGetAttribLocation = provider.getFunctionAddress("glGetAttribLocation");
/* 4732 */     this.glGetVertexAttribiv = provider.getFunctionAddress("glGetVertexAttribiv");
/* 4733 */     this.glGetVertexAttribfv = provider.getFunctionAddress("glGetVertexAttribfv");
/* 4734 */     this.glGetVertexAttribdv = provider.getFunctionAddress("glGetVertexAttribdv");
/* 4735 */     this.glGetVertexAttribPointerv = provider.getFunctionAddress("glGetVertexAttribPointerv");
/* 4736 */     this.glDrawBuffers = provider.getFunctionAddress("glDrawBuffers");
/* 4737 */     this.glBlendEquationSeparate = provider.getFunctionAddress("glBlendEquationSeparate");
/* 4738 */     this.glStencilOpSeparate = provider.getFunctionAddress("glStencilOpSeparate");
/* 4739 */     this.glStencilFuncSeparate = provider.getFunctionAddress("glStencilFuncSeparate");
/* 4740 */     this.glStencilMaskSeparate = provider.getFunctionAddress("glStencilMaskSeparate");
/* 4741 */     this.glUniformMatrix2x3fv = provider.getFunctionAddress("glUniformMatrix2x3fv");
/* 4742 */     this.glUniformMatrix3x2fv = provider.getFunctionAddress("glUniformMatrix3x2fv");
/* 4743 */     this.glUniformMatrix2x4fv = provider.getFunctionAddress("glUniformMatrix2x4fv");
/* 4744 */     this.glUniformMatrix4x2fv = provider.getFunctionAddress("glUniformMatrix4x2fv");
/* 4745 */     this.glUniformMatrix3x4fv = provider.getFunctionAddress("glUniformMatrix3x4fv");
/* 4746 */     this.glUniformMatrix4x3fv = provider.getFunctionAddress("glUniformMatrix4x3fv");
/* 4747 */     this.glGetStringi = provider.getFunctionAddress("glGetStringi");
/* 4748 */     this.glClearBufferiv = provider.getFunctionAddress("glClearBufferiv");
/* 4749 */     this.glClearBufferuiv = provider.getFunctionAddress("glClearBufferuiv");
/* 4750 */     this.glClearBufferfv = provider.getFunctionAddress("glClearBufferfv");
/* 4751 */     this.glClearBufferfi = provider.getFunctionAddress("glClearBufferfi");
/* 4752 */     this.glVertexAttribI1i = provider.getFunctionAddress("glVertexAttribI1i");
/* 4753 */     this.glVertexAttribI2i = provider.getFunctionAddress("glVertexAttribI2i");
/* 4754 */     this.glVertexAttribI3i = provider.getFunctionAddress("glVertexAttribI3i");
/* 4755 */     this.glVertexAttribI4i = provider.getFunctionAddress("glVertexAttribI4i");
/* 4756 */     this.glVertexAttribI1ui = provider.getFunctionAddress("glVertexAttribI1ui");
/* 4757 */     this.glVertexAttribI2ui = provider.getFunctionAddress("glVertexAttribI2ui");
/* 4758 */     this.glVertexAttribI3ui = provider.getFunctionAddress("glVertexAttribI3ui");
/* 4759 */     this.glVertexAttribI4ui = provider.getFunctionAddress("glVertexAttribI4ui");
/* 4760 */     this.glVertexAttribI1iv = provider.getFunctionAddress("glVertexAttribI1iv");
/* 4761 */     this.glVertexAttribI2iv = provider.getFunctionAddress("glVertexAttribI2iv");
/* 4762 */     this.glVertexAttribI3iv = provider.getFunctionAddress("glVertexAttribI3iv");
/* 4763 */     this.glVertexAttribI4iv = provider.getFunctionAddress("glVertexAttribI4iv");
/* 4764 */     this.glVertexAttribI1uiv = provider.getFunctionAddress("glVertexAttribI1uiv");
/* 4765 */     this.glVertexAttribI2uiv = provider.getFunctionAddress("glVertexAttribI2uiv");
/* 4766 */     this.glVertexAttribI3uiv = provider.getFunctionAddress("glVertexAttribI3uiv");
/* 4767 */     this.glVertexAttribI4uiv = provider.getFunctionAddress("glVertexAttribI4uiv");
/* 4768 */     this.glVertexAttribI4bv = provider.getFunctionAddress("glVertexAttribI4bv");
/* 4769 */     this.glVertexAttribI4sv = provider.getFunctionAddress("glVertexAttribI4sv");
/* 4770 */     this.glVertexAttribI4ubv = provider.getFunctionAddress("glVertexAttribI4ubv");
/* 4771 */     this.glVertexAttribI4usv = provider.getFunctionAddress("glVertexAttribI4usv");
/* 4772 */     this.glVertexAttribIPointer = provider.getFunctionAddress("glVertexAttribIPointer");
/* 4773 */     this.glGetVertexAttribIiv = provider.getFunctionAddress("glGetVertexAttribIiv");
/* 4774 */     this.glGetVertexAttribIuiv = provider.getFunctionAddress("glGetVertexAttribIuiv");
/* 4775 */     this.glUniform1ui = provider.getFunctionAddress("glUniform1ui");
/* 4776 */     this.glUniform2ui = provider.getFunctionAddress("glUniform2ui");
/* 4777 */     this.glUniform3ui = provider.getFunctionAddress("glUniform3ui");
/* 4778 */     this.glUniform4ui = provider.getFunctionAddress("glUniform4ui");
/* 4779 */     this.glUniform1uiv = provider.getFunctionAddress("glUniform1uiv");
/* 4780 */     this.glUniform2uiv = provider.getFunctionAddress("glUniform2uiv");
/* 4781 */     this.glUniform3uiv = provider.getFunctionAddress("glUniform3uiv");
/* 4782 */     this.glUniform4uiv = provider.getFunctionAddress("glUniform4uiv");
/* 4783 */     this.glGetUniformuiv = provider.getFunctionAddress("glGetUniformuiv");
/* 4784 */     this.glBindFragDataLocation = provider.getFunctionAddress("glBindFragDataLocation");
/* 4785 */     this.glGetFragDataLocation = provider.getFunctionAddress("glGetFragDataLocation");
/* 4786 */     this.glBeginConditionalRender = provider.getFunctionAddress("glBeginConditionalRender");
/* 4787 */     this.glEndConditionalRender = provider.getFunctionAddress("glEndConditionalRender");
/* 4788 */     this.glMapBufferRange = provider.getFunctionAddress("glMapBufferRange");
/* 4789 */     this.glFlushMappedBufferRange = provider.getFunctionAddress("glFlushMappedBufferRange");
/* 4790 */     this.glClampColor = provider.getFunctionAddress("glClampColor");
/* 4791 */     this.glIsRenderbuffer = provider.getFunctionAddress("glIsRenderbuffer");
/* 4792 */     this.glBindRenderbuffer = provider.getFunctionAddress("glBindRenderbuffer");
/* 4793 */     this.glDeleteRenderbuffers = provider.getFunctionAddress("glDeleteRenderbuffers");
/* 4794 */     this.glGenRenderbuffers = provider.getFunctionAddress("glGenRenderbuffers");
/* 4795 */     this.glRenderbufferStorage = provider.getFunctionAddress("glRenderbufferStorage");
/* 4796 */     this.glRenderbufferStorageMultisample = provider.getFunctionAddress("glRenderbufferStorageMultisample");
/* 4797 */     this.glGetRenderbufferParameteriv = provider.getFunctionAddress("glGetRenderbufferParameteriv");
/* 4798 */     this.glIsFramebuffer = provider.getFunctionAddress("glIsFramebuffer");
/* 4799 */     this.glBindFramebuffer = provider.getFunctionAddress("glBindFramebuffer");
/* 4800 */     this.glDeleteFramebuffers = provider.getFunctionAddress("glDeleteFramebuffers");
/* 4801 */     this.glGenFramebuffers = provider.getFunctionAddress("glGenFramebuffers");
/* 4802 */     this.glCheckFramebufferStatus = provider.getFunctionAddress("glCheckFramebufferStatus");
/* 4803 */     this.glFramebufferTexture1D = provider.getFunctionAddress("glFramebufferTexture1D");
/* 4804 */     this.glFramebufferTexture2D = provider.getFunctionAddress("glFramebufferTexture2D");
/* 4805 */     this.glFramebufferTexture3D = provider.getFunctionAddress("glFramebufferTexture3D");
/* 4806 */     this.glFramebufferTextureLayer = provider.getFunctionAddress("glFramebufferTextureLayer");
/* 4807 */     this.glFramebufferRenderbuffer = provider.getFunctionAddress("glFramebufferRenderbuffer");
/* 4808 */     this.glGetFramebufferAttachmentParameteriv = provider.getFunctionAddress("glGetFramebufferAttachmentParameteriv");
/* 4809 */     this.glBlitFramebuffer = provider.getFunctionAddress("glBlitFramebuffer");
/* 4810 */     this.glGenerateMipmap = provider.getFunctionAddress("glGenerateMipmap");
/* 4811 */     this.glTexParameterIiv = provider.getFunctionAddress("glTexParameterIiv");
/* 4812 */     this.glTexParameterIuiv = provider.getFunctionAddress("glTexParameterIuiv");
/* 4813 */     this.glGetTexParameterIiv = provider.getFunctionAddress("glGetTexParameterIiv");
/* 4814 */     this.glGetTexParameterIuiv = provider.getFunctionAddress("glGetTexParameterIuiv");
/* 4815 */     this.glColorMaski = provider.getFunctionAddress("glColorMaski");
/* 4816 */     this.glGetBooleani_v = provider.getFunctionAddress("glGetBooleani_v");
/* 4817 */     this.glGetIntegeri_v = provider.getFunctionAddress("glGetIntegeri_v");
/* 4818 */     this.glEnablei = provider.getFunctionAddress("glEnablei");
/* 4819 */     this.glDisablei = provider.getFunctionAddress("glDisablei");
/* 4820 */     this.glIsEnabledi = provider.getFunctionAddress("glIsEnabledi");
/* 4821 */     this.glBindBufferRange = provider.getFunctionAddress("glBindBufferRange");
/* 4822 */     this.glBindBufferBase = provider.getFunctionAddress("glBindBufferBase");
/* 4823 */     this.glBeginTransformFeedback = provider.getFunctionAddress("glBeginTransformFeedback");
/* 4824 */     this.glEndTransformFeedback = provider.getFunctionAddress("glEndTransformFeedback");
/* 4825 */     this.glTransformFeedbackVaryings = provider.getFunctionAddress("glTransformFeedbackVaryings");
/* 4826 */     this.glGetTransformFeedbackVarying = provider.getFunctionAddress("glGetTransformFeedbackVarying");
/* 4827 */     this.glBindVertexArray = provider.getFunctionAddress("glBindVertexArray");
/* 4828 */     this.glDeleteVertexArrays = provider.getFunctionAddress("glDeleteVertexArrays");
/* 4829 */     this.glGenVertexArrays = provider.getFunctionAddress("glGenVertexArrays");
/* 4830 */     this.glIsVertexArray = provider.getFunctionAddress("glIsVertexArray");
/* 4831 */     this.glDrawArraysInstanced = provider.getFunctionAddress("glDrawArraysInstanced");
/* 4832 */     this.glDrawElementsInstanced = provider.getFunctionAddress("glDrawElementsInstanced");
/* 4833 */     this.glCopyBufferSubData = provider.getFunctionAddress("glCopyBufferSubData");
/* 4834 */     this.glPrimitiveRestartIndex = provider.getFunctionAddress("glPrimitiveRestartIndex");
/* 4835 */     this.glTexBuffer = provider.getFunctionAddress("glTexBuffer");
/* 4836 */     this.glGetUniformIndices = provider.getFunctionAddress("glGetUniformIndices");
/* 4837 */     this.glGetActiveUniformsiv = provider.getFunctionAddress("glGetActiveUniformsiv");
/* 4838 */     this.glGetActiveUniformName = provider.getFunctionAddress("glGetActiveUniformName");
/* 4839 */     this.glGetUniformBlockIndex = provider.getFunctionAddress("glGetUniformBlockIndex");
/* 4840 */     this.glGetActiveUniformBlockiv = provider.getFunctionAddress("glGetActiveUniformBlockiv");
/* 4841 */     this.glGetActiveUniformBlockName = provider.getFunctionAddress("glGetActiveUniformBlockName");
/* 4842 */     this.glUniformBlockBinding = provider.getFunctionAddress("glUniformBlockBinding");
/* 4843 */     this.glGetBufferParameteri64v = provider.getFunctionAddress("glGetBufferParameteri64v");
/* 4844 */     this.glDrawElementsBaseVertex = provider.getFunctionAddress("glDrawElementsBaseVertex");
/* 4845 */     this.glDrawRangeElementsBaseVertex = provider.getFunctionAddress("glDrawRangeElementsBaseVertex");
/* 4846 */     this.glDrawElementsInstancedBaseVertex = provider.getFunctionAddress("glDrawElementsInstancedBaseVertex");
/* 4847 */     this.glMultiDrawElementsBaseVertex = provider.getFunctionAddress("glMultiDrawElementsBaseVertex");
/* 4848 */     this.glProvokingVertex = provider.getFunctionAddress("glProvokingVertex");
/* 4849 */     this.glTexImage2DMultisample = provider.getFunctionAddress("glTexImage2DMultisample");
/* 4850 */     this.glTexImage3DMultisample = provider.getFunctionAddress("glTexImage3DMultisample");
/* 4851 */     this.glGetMultisamplefv = provider.getFunctionAddress("glGetMultisamplefv");
/* 4852 */     this.glSampleMaski = provider.getFunctionAddress("glSampleMaski");
/* 4853 */     this.glFramebufferTexture = provider.getFunctionAddress("glFramebufferTexture");
/* 4854 */     this.glFenceSync = provider.getFunctionAddress("glFenceSync");
/* 4855 */     this.glIsSync = provider.getFunctionAddress("glIsSync");
/* 4856 */     this.glDeleteSync = provider.getFunctionAddress("glDeleteSync");
/* 4857 */     this.glClientWaitSync = provider.getFunctionAddress("glClientWaitSync");
/* 4858 */     this.glWaitSync = provider.getFunctionAddress("glWaitSync");
/* 4859 */     this.glGetInteger64v = provider.getFunctionAddress("glGetInteger64v");
/* 4860 */     this.glGetInteger64i_v = provider.getFunctionAddress("glGetInteger64i_v");
/* 4861 */     this.glGetSynciv = provider.getFunctionAddress("glGetSynciv");
/* 4862 */     this.glVertexP2ui = getFunctionAddress(fc, provider, "glVertexP2ui");
/* 4863 */     this.glVertexP3ui = getFunctionAddress(fc, provider, "glVertexP3ui");
/* 4864 */     this.glVertexP4ui = getFunctionAddress(fc, provider, "glVertexP4ui");
/* 4865 */     this.glVertexP2uiv = getFunctionAddress(fc, provider, "glVertexP2uiv");
/* 4866 */     this.glVertexP3uiv = getFunctionAddress(fc, provider, "glVertexP3uiv");
/* 4867 */     this.glVertexP4uiv = getFunctionAddress(fc, provider, "glVertexP4uiv");
/* 4868 */     this.glTexCoordP1ui = getFunctionAddress(fc, provider, "glTexCoordP1ui");
/* 4869 */     this.glTexCoordP2ui = getFunctionAddress(fc, provider, "glTexCoordP2ui");
/* 4870 */     this.glTexCoordP3ui = getFunctionAddress(fc, provider, "glTexCoordP3ui");
/* 4871 */     this.glTexCoordP4ui = getFunctionAddress(fc, provider, "glTexCoordP4ui");
/* 4872 */     this.glTexCoordP1uiv = getFunctionAddress(fc, provider, "glTexCoordP1uiv");
/* 4873 */     this.glTexCoordP2uiv = getFunctionAddress(fc, provider, "glTexCoordP2uiv");
/* 4874 */     this.glTexCoordP3uiv = getFunctionAddress(fc, provider, "glTexCoordP3uiv");
/* 4875 */     this.glTexCoordP4uiv = getFunctionAddress(fc, provider, "glTexCoordP4uiv");
/* 4876 */     this.glMultiTexCoordP1ui = getFunctionAddress(fc, provider, "glMultiTexCoordP1ui");
/* 4877 */     this.glMultiTexCoordP2ui = getFunctionAddress(fc, provider, "glMultiTexCoordP2ui");
/* 4878 */     this.glMultiTexCoordP3ui = getFunctionAddress(fc, provider, "glMultiTexCoordP3ui");
/* 4879 */     this.glMultiTexCoordP4ui = getFunctionAddress(fc, provider, "glMultiTexCoordP4ui");
/* 4880 */     this.glMultiTexCoordP1uiv = getFunctionAddress(fc, provider, "glMultiTexCoordP1uiv");
/* 4881 */     this.glMultiTexCoordP2uiv = getFunctionAddress(fc, provider, "glMultiTexCoordP2uiv");
/* 4882 */     this.glMultiTexCoordP3uiv = getFunctionAddress(fc, provider, "glMultiTexCoordP3uiv");
/* 4883 */     this.glMultiTexCoordP4uiv = getFunctionAddress(fc, provider, "glMultiTexCoordP4uiv");
/* 4884 */     this.glNormalP3ui = getFunctionAddress(fc, provider, "glNormalP3ui");
/* 4885 */     this.glNormalP3uiv = getFunctionAddress(fc, provider, "glNormalP3uiv");
/* 4886 */     this.glColorP3ui = getFunctionAddress(fc, provider, "glColorP3ui");
/* 4887 */     this.glColorP4ui = getFunctionAddress(fc, provider, "glColorP4ui");
/* 4888 */     this.glColorP3uiv = getFunctionAddress(fc, provider, "glColorP3uiv");
/* 4889 */     this.glColorP4uiv = getFunctionAddress(fc, provider, "glColorP4uiv");
/* 4890 */     this.glSecondaryColorP3ui = getFunctionAddress(fc, provider, "glSecondaryColorP3ui");
/* 4891 */     this.glSecondaryColorP3uiv = getFunctionAddress(fc, provider, "glSecondaryColorP3uiv");
/* 4892 */     this.glBindFragDataLocationIndexed = provider.getFunctionAddress("glBindFragDataLocationIndexed");
/* 4893 */     this.glGetFragDataIndex = provider.getFunctionAddress("glGetFragDataIndex");
/* 4894 */     this.glGenSamplers = provider.getFunctionAddress("glGenSamplers");
/* 4895 */     this.glDeleteSamplers = provider.getFunctionAddress("glDeleteSamplers");
/* 4896 */     this.glIsSampler = provider.getFunctionAddress("glIsSampler");
/* 4897 */     this.glBindSampler = provider.getFunctionAddress("glBindSampler");
/* 4898 */     this.glSamplerParameteri = provider.getFunctionAddress("glSamplerParameteri");
/* 4899 */     this.glSamplerParameterf = provider.getFunctionAddress("glSamplerParameterf");
/* 4900 */     this.glSamplerParameteriv = provider.getFunctionAddress("glSamplerParameteriv");
/* 4901 */     this.glSamplerParameterfv = provider.getFunctionAddress("glSamplerParameterfv");
/* 4902 */     this.glSamplerParameterIiv = provider.getFunctionAddress("glSamplerParameterIiv");
/* 4903 */     this.glSamplerParameterIuiv = provider.getFunctionAddress("glSamplerParameterIuiv");
/* 4904 */     this.glGetSamplerParameteriv = provider.getFunctionAddress("glGetSamplerParameteriv");
/* 4905 */     this.glGetSamplerParameterfv = provider.getFunctionAddress("glGetSamplerParameterfv");
/* 4906 */     this.glGetSamplerParameterIiv = provider.getFunctionAddress("glGetSamplerParameterIiv");
/* 4907 */     this.glGetSamplerParameterIuiv = provider.getFunctionAddress("glGetSamplerParameterIuiv");
/* 4908 */     this.glQueryCounter = provider.getFunctionAddress("glQueryCounter");
/* 4909 */     this.glGetQueryObjecti64v = provider.getFunctionAddress("glGetQueryObjecti64v");
/* 4910 */     this.glGetQueryObjectui64v = provider.getFunctionAddress("glGetQueryObjectui64v");
/* 4911 */     this.glVertexAttribDivisor = provider.getFunctionAddress("glVertexAttribDivisor");
/* 4912 */     this.glVertexAttribP1ui = provider.getFunctionAddress("glVertexAttribP1ui");
/* 4913 */     this.glVertexAttribP2ui = provider.getFunctionAddress("glVertexAttribP2ui");
/* 4914 */     this.glVertexAttribP3ui = provider.getFunctionAddress("glVertexAttribP3ui");
/* 4915 */     this.glVertexAttribP4ui = provider.getFunctionAddress("glVertexAttribP4ui");
/* 4916 */     this.glVertexAttribP1uiv = provider.getFunctionAddress("glVertexAttribP1uiv");
/* 4917 */     this.glVertexAttribP2uiv = provider.getFunctionAddress("glVertexAttribP2uiv");
/* 4918 */     this.glVertexAttribP3uiv = provider.getFunctionAddress("glVertexAttribP3uiv");
/* 4919 */     this.glVertexAttribP4uiv = provider.getFunctionAddress("glVertexAttribP4uiv");
/* 4920 */     this.glBlendEquationi = provider.getFunctionAddress("glBlendEquationi");
/* 4921 */     this.glBlendEquationSeparatei = provider.getFunctionAddress("glBlendEquationSeparatei");
/* 4922 */     this.glBlendFunci = provider.getFunctionAddress("glBlendFunci");
/* 4923 */     this.glBlendFuncSeparatei = provider.getFunctionAddress("glBlendFuncSeparatei");
/* 4924 */     this.glDrawArraysIndirect = provider.getFunctionAddress("glDrawArraysIndirect");
/* 4925 */     this.glDrawElementsIndirect = provider.getFunctionAddress("glDrawElementsIndirect");
/* 4926 */     this.glUniform1d = provider.getFunctionAddress("glUniform1d");
/* 4927 */     this.glUniform2d = provider.getFunctionAddress("glUniform2d");
/* 4928 */     this.glUniform3d = provider.getFunctionAddress("glUniform3d");
/* 4929 */     this.glUniform4d = provider.getFunctionAddress("glUniform4d");
/* 4930 */     this.glUniform1dv = provider.getFunctionAddress("glUniform1dv");
/* 4931 */     this.glUniform2dv = provider.getFunctionAddress("glUniform2dv");
/* 4932 */     this.glUniform3dv = provider.getFunctionAddress("glUniform3dv");
/* 4933 */     this.glUniform4dv = provider.getFunctionAddress("glUniform4dv");
/* 4934 */     this.glUniformMatrix2dv = provider.getFunctionAddress("glUniformMatrix2dv");
/* 4935 */     this.glUniformMatrix3dv = provider.getFunctionAddress("glUniformMatrix3dv");
/* 4936 */     this.glUniformMatrix4dv = provider.getFunctionAddress("glUniformMatrix4dv");
/* 4937 */     this.glUniformMatrix2x3dv = provider.getFunctionAddress("glUniformMatrix2x3dv");
/* 4938 */     this.glUniformMatrix2x4dv = provider.getFunctionAddress("glUniformMatrix2x4dv");
/* 4939 */     this.glUniformMatrix3x2dv = provider.getFunctionAddress("glUniformMatrix3x2dv");
/* 4940 */     this.glUniformMatrix3x4dv = provider.getFunctionAddress("glUniformMatrix3x4dv");
/* 4941 */     this.glUniformMatrix4x2dv = provider.getFunctionAddress("glUniformMatrix4x2dv");
/* 4942 */     this.glUniformMatrix4x3dv = provider.getFunctionAddress("glUniformMatrix4x3dv");
/* 4943 */     this.glGetUniformdv = provider.getFunctionAddress("glGetUniformdv");
/* 4944 */     this.glMinSampleShading = provider.getFunctionAddress("glMinSampleShading");
/* 4945 */     this.glGetSubroutineUniformLocation = provider.getFunctionAddress("glGetSubroutineUniformLocation");
/* 4946 */     this.glGetSubroutineIndex = provider.getFunctionAddress("glGetSubroutineIndex");
/* 4947 */     this.glGetActiveSubroutineUniformiv = provider.getFunctionAddress("glGetActiveSubroutineUniformiv");
/* 4948 */     this.glGetActiveSubroutineUniformName = provider.getFunctionAddress("glGetActiveSubroutineUniformName");
/* 4949 */     this.glGetActiveSubroutineName = provider.getFunctionAddress("glGetActiveSubroutineName");
/* 4950 */     this.glUniformSubroutinesuiv = provider.getFunctionAddress("glUniformSubroutinesuiv");
/* 4951 */     this.glGetUniformSubroutineuiv = provider.getFunctionAddress("glGetUniformSubroutineuiv");
/* 4952 */     this.glGetProgramStageiv = provider.getFunctionAddress("glGetProgramStageiv");
/* 4953 */     this.glPatchParameteri = provider.getFunctionAddress("glPatchParameteri");
/* 4954 */     this.glPatchParameterfv = provider.getFunctionAddress("glPatchParameterfv");
/* 4955 */     this.glBindTransformFeedback = provider.getFunctionAddress("glBindTransformFeedback");
/* 4956 */     this.glDeleteTransformFeedbacks = provider.getFunctionAddress("glDeleteTransformFeedbacks");
/* 4957 */     this.glGenTransformFeedbacks = provider.getFunctionAddress("glGenTransformFeedbacks");
/* 4958 */     this.glIsTransformFeedback = provider.getFunctionAddress("glIsTransformFeedback");
/* 4959 */     this.glPauseTransformFeedback = provider.getFunctionAddress("glPauseTransformFeedback");
/* 4960 */     this.glResumeTransformFeedback = provider.getFunctionAddress("glResumeTransformFeedback");
/* 4961 */     this.glDrawTransformFeedback = provider.getFunctionAddress("glDrawTransformFeedback");
/* 4962 */     this.glDrawTransformFeedbackStream = provider.getFunctionAddress("glDrawTransformFeedbackStream");
/* 4963 */     this.glBeginQueryIndexed = provider.getFunctionAddress("glBeginQueryIndexed");
/* 4964 */     this.glEndQueryIndexed = provider.getFunctionAddress("glEndQueryIndexed");
/* 4965 */     this.glGetQueryIndexediv = provider.getFunctionAddress("glGetQueryIndexediv");
/* 4966 */     this.glReleaseShaderCompiler = provider.getFunctionAddress("glReleaseShaderCompiler");
/* 4967 */     this.glShaderBinary = provider.getFunctionAddress("glShaderBinary");
/* 4968 */     this.glGetShaderPrecisionFormat = provider.getFunctionAddress("glGetShaderPrecisionFormat");
/* 4969 */     this.glDepthRangef = provider.getFunctionAddress("glDepthRangef");
/* 4970 */     this.glClearDepthf = provider.getFunctionAddress("glClearDepthf");
/* 4971 */     this.glGetProgramBinary = provider.getFunctionAddress("glGetProgramBinary");
/* 4972 */     this.glProgramBinary = provider.getFunctionAddress("glProgramBinary");
/* 4973 */     this.glProgramParameteri = provider.getFunctionAddress("glProgramParameteri");
/* 4974 */     this.glUseProgramStages = provider.getFunctionAddress("glUseProgramStages");
/* 4975 */     this.glActiveShaderProgram = provider.getFunctionAddress("glActiveShaderProgram");
/* 4976 */     this.glCreateShaderProgramv = provider.getFunctionAddress("glCreateShaderProgramv");
/* 4977 */     this.glBindProgramPipeline = provider.getFunctionAddress("glBindProgramPipeline");
/* 4978 */     this.glDeleteProgramPipelines = provider.getFunctionAddress("glDeleteProgramPipelines");
/* 4979 */     this.glGenProgramPipelines = provider.getFunctionAddress("glGenProgramPipelines");
/* 4980 */     this.glIsProgramPipeline = provider.getFunctionAddress("glIsProgramPipeline");
/* 4981 */     this.glGetProgramPipelineiv = provider.getFunctionAddress("glGetProgramPipelineiv");
/* 4982 */     this.glProgramUniform1i = provider.getFunctionAddress("glProgramUniform1i");
/* 4983 */     this.glProgramUniform2i = provider.getFunctionAddress("glProgramUniform2i");
/* 4984 */     this.glProgramUniform3i = provider.getFunctionAddress("glProgramUniform3i");
/* 4985 */     this.glProgramUniform4i = provider.getFunctionAddress("glProgramUniform4i");
/* 4986 */     this.glProgramUniform1ui = provider.getFunctionAddress("glProgramUniform1ui");
/* 4987 */     this.glProgramUniform2ui = provider.getFunctionAddress("glProgramUniform2ui");
/* 4988 */     this.glProgramUniform3ui = provider.getFunctionAddress("glProgramUniform3ui");
/* 4989 */     this.glProgramUniform4ui = provider.getFunctionAddress("glProgramUniform4ui");
/* 4990 */     this.glProgramUniform1f = provider.getFunctionAddress("glProgramUniform1f");
/* 4991 */     this.glProgramUniform2f = provider.getFunctionAddress("glProgramUniform2f");
/* 4992 */     this.glProgramUniform3f = provider.getFunctionAddress("glProgramUniform3f");
/* 4993 */     this.glProgramUniform4f = provider.getFunctionAddress("glProgramUniform4f");
/* 4994 */     this.glProgramUniform1d = provider.getFunctionAddress("glProgramUniform1d");
/* 4995 */     this.glProgramUniform2d = provider.getFunctionAddress("glProgramUniform2d");
/* 4996 */     this.glProgramUniform3d = provider.getFunctionAddress("glProgramUniform3d");
/* 4997 */     this.glProgramUniform4d = provider.getFunctionAddress("glProgramUniform4d");
/* 4998 */     this.glProgramUniform1iv = provider.getFunctionAddress("glProgramUniform1iv");
/* 4999 */     this.glProgramUniform2iv = provider.getFunctionAddress("glProgramUniform2iv");
/* 5000 */     this.glProgramUniform3iv = provider.getFunctionAddress("glProgramUniform3iv");
/* 5001 */     this.glProgramUniform4iv = provider.getFunctionAddress("glProgramUniform4iv");
/* 5002 */     this.glProgramUniform1uiv = provider.getFunctionAddress("glProgramUniform1uiv");
/* 5003 */     this.glProgramUniform2uiv = provider.getFunctionAddress("glProgramUniform2uiv");
/* 5004 */     this.glProgramUniform3uiv = provider.getFunctionAddress("glProgramUniform3uiv");
/* 5005 */     this.glProgramUniform4uiv = provider.getFunctionAddress("glProgramUniform4uiv");
/* 5006 */     this.glProgramUniform1fv = provider.getFunctionAddress("glProgramUniform1fv");
/* 5007 */     this.glProgramUniform2fv = provider.getFunctionAddress("glProgramUniform2fv");
/* 5008 */     this.glProgramUniform3fv = provider.getFunctionAddress("glProgramUniform3fv");
/* 5009 */     this.glProgramUniform4fv = provider.getFunctionAddress("glProgramUniform4fv");
/* 5010 */     this.glProgramUniform1dv = provider.getFunctionAddress("glProgramUniform1dv");
/* 5011 */     this.glProgramUniform2dv = provider.getFunctionAddress("glProgramUniform2dv");
/* 5012 */     this.glProgramUniform3dv = provider.getFunctionAddress("glProgramUniform3dv");
/* 5013 */     this.glProgramUniform4dv = provider.getFunctionAddress("glProgramUniform4dv");
/* 5014 */     this.glProgramUniformMatrix2fv = provider.getFunctionAddress("glProgramUniformMatrix2fv");
/* 5015 */     this.glProgramUniformMatrix3fv = provider.getFunctionAddress("glProgramUniformMatrix3fv");
/* 5016 */     this.glProgramUniformMatrix4fv = provider.getFunctionAddress("glProgramUniformMatrix4fv");
/* 5017 */     this.glProgramUniformMatrix2dv = provider.getFunctionAddress("glProgramUniformMatrix2dv");
/* 5018 */     this.glProgramUniformMatrix3dv = provider.getFunctionAddress("glProgramUniformMatrix3dv");
/* 5019 */     this.glProgramUniformMatrix4dv = provider.getFunctionAddress("glProgramUniformMatrix4dv");
/* 5020 */     this.glProgramUniformMatrix2x3fv = provider.getFunctionAddress("glProgramUniformMatrix2x3fv");
/* 5021 */     this.glProgramUniformMatrix3x2fv = provider.getFunctionAddress("glProgramUniformMatrix3x2fv");
/* 5022 */     this.glProgramUniformMatrix2x4fv = provider.getFunctionAddress("glProgramUniformMatrix2x4fv");
/* 5023 */     this.glProgramUniformMatrix4x2fv = provider.getFunctionAddress("glProgramUniformMatrix4x2fv");
/* 5024 */     this.glProgramUniformMatrix3x4fv = provider.getFunctionAddress("glProgramUniformMatrix3x4fv");
/* 5025 */     this.glProgramUniformMatrix4x3fv = provider.getFunctionAddress("glProgramUniformMatrix4x3fv");
/* 5026 */     this.glProgramUniformMatrix2x3dv = provider.getFunctionAddress("glProgramUniformMatrix2x3dv");
/* 5027 */     this.glProgramUniformMatrix3x2dv = provider.getFunctionAddress("glProgramUniformMatrix3x2dv");
/* 5028 */     this.glProgramUniformMatrix2x4dv = provider.getFunctionAddress("glProgramUniformMatrix2x4dv");
/* 5029 */     this.glProgramUniformMatrix4x2dv = provider.getFunctionAddress("glProgramUniformMatrix4x2dv");
/* 5030 */     this.glProgramUniformMatrix3x4dv = provider.getFunctionAddress("glProgramUniformMatrix3x4dv");
/* 5031 */     this.glProgramUniformMatrix4x3dv = provider.getFunctionAddress("glProgramUniformMatrix4x3dv");
/* 5032 */     this.glValidateProgramPipeline = provider.getFunctionAddress("glValidateProgramPipeline");
/* 5033 */     this.glGetProgramPipelineInfoLog = provider.getFunctionAddress("glGetProgramPipelineInfoLog");
/* 5034 */     this.glVertexAttribL1d = provider.getFunctionAddress("glVertexAttribL1d");
/* 5035 */     this.glVertexAttribL2d = provider.getFunctionAddress("glVertexAttribL2d");
/* 5036 */     this.glVertexAttribL3d = provider.getFunctionAddress("glVertexAttribL3d");
/* 5037 */     this.glVertexAttribL4d = provider.getFunctionAddress("glVertexAttribL4d");
/* 5038 */     this.glVertexAttribL1dv = provider.getFunctionAddress("glVertexAttribL1dv");
/* 5039 */     this.glVertexAttribL2dv = provider.getFunctionAddress("glVertexAttribL2dv");
/* 5040 */     this.glVertexAttribL3dv = provider.getFunctionAddress("glVertexAttribL3dv");
/* 5041 */     this.glVertexAttribL4dv = provider.getFunctionAddress("glVertexAttribL4dv");
/* 5042 */     this.glVertexAttribLPointer = provider.getFunctionAddress("glVertexAttribLPointer");
/* 5043 */     this.glGetVertexAttribLdv = provider.getFunctionAddress("glGetVertexAttribLdv");
/* 5044 */     this.glViewportArrayv = provider.getFunctionAddress("glViewportArrayv");
/* 5045 */     this.glViewportIndexedf = provider.getFunctionAddress("glViewportIndexedf");
/* 5046 */     this.glViewportIndexedfv = provider.getFunctionAddress("glViewportIndexedfv");
/* 5047 */     this.glScissorArrayv = provider.getFunctionAddress("glScissorArrayv");
/* 5048 */     this.glScissorIndexed = provider.getFunctionAddress("glScissorIndexed");
/* 5049 */     this.glScissorIndexedv = provider.getFunctionAddress("glScissorIndexedv");
/* 5050 */     this.glDepthRangeArrayv = provider.getFunctionAddress("glDepthRangeArrayv");
/* 5051 */     this.glDepthRangeIndexed = provider.getFunctionAddress("glDepthRangeIndexed");
/* 5052 */     this.glGetFloati_v = provider.getFunctionAddress("glGetFloati_v");
/* 5053 */     this.glGetDoublei_v = provider.getFunctionAddress("glGetDoublei_v");
/* 5054 */     this.glGetActiveAtomicCounterBufferiv = provider.getFunctionAddress("glGetActiveAtomicCounterBufferiv");
/* 5055 */     this.glTexStorage1D = provider.getFunctionAddress("glTexStorage1D");
/* 5056 */     this.glTexStorage2D = provider.getFunctionAddress("glTexStorage2D");
/* 5057 */     this.glTexStorage3D = provider.getFunctionAddress("glTexStorage3D");
/* 5058 */     this.glDrawTransformFeedbackInstanced = provider.getFunctionAddress("glDrawTransformFeedbackInstanced");
/* 5059 */     this.glDrawTransformFeedbackStreamInstanced = provider.getFunctionAddress("glDrawTransformFeedbackStreamInstanced");
/* 5060 */     this.glDrawArraysInstancedBaseInstance = provider.getFunctionAddress("glDrawArraysInstancedBaseInstance");
/* 5061 */     this.glDrawElementsInstancedBaseInstance = provider.getFunctionAddress("glDrawElementsInstancedBaseInstance");
/* 5062 */     this.glDrawElementsInstancedBaseVertexBaseInstance = provider.getFunctionAddress("glDrawElementsInstancedBaseVertexBaseInstance");
/* 5063 */     this.glBindImageTexture = provider.getFunctionAddress("glBindImageTexture");
/* 5064 */     this.glMemoryBarrier = provider.getFunctionAddress("glMemoryBarrier");
/* 5065 */     this.glGetInternalformativ = provider.getFunctionAddress("glGetInternalformativ");
/* 5066 */     this.glClearBufferData = provider.getFunctionAddress("glClearBufferData");
/* 5067 */     this.glClearBufferSubData = provider.getFunctionAddress("glClearBufferSubData");
/* 5068 */     this.glDispatchCompute = provider.getFunctionAddress("glDispatchCompute");
/* 5069 */     this.glDispatchComputeIndirect = provider.getFunctionAddress("glDispatchComputeIndirect");
/* 5070 */     this.glCopyImageSubData = provider.getFunctionAddress("glCopyImageSubData");
/* 5071 */     this.glDebugMessageControl = provider.getFunctionAddress("glDebugMessageControl");
/* 5072 */     this.glDebugMessageInsert = provider.getFunctionAddress("glDebugMessageInsert");
/* 5073 */     this.glDebugMessageCallback = provider.getFunctionAddress("glDebugMessageCallback");
/* 5074 */     this.glGetDebugMessageLog = provider.getFunctionAddress("glGetDebugMessageLog");
/* 5075 */     this.glPushDebugGroup = provider.getFunctionAddress("glPushDebugGroup");
/* 5076 */     this.glPopDebugGroup = provider.getFunctionAddress("glPopDebugGroup");
/* 5077 */     this.glObjectLabel = provider.getFunctionAddress("glObjectLabel");
/* 5078 */     this.glGetObjectLabel = provider.getFunctionAddress("glGetObjectLabel");
/* 5079 */     this.glObjectPtrLabel = provider.getFunctionAddress("glObjectPtrLabel");
/* 5080 */     this.glGetObjectPtrLabel = provider.getFunctionAddress("glGetObjectPtrLabel");
/* 5081 */     this.glFramebufferParameteri = provider.getFunctionAddress("glFramebufferParameteri");
/* 5082 */     this.glGetFramebufferParameteriv = provider.getFunctionAddress("glGetFramebufferParameteriv");
/* 5083 */     this.glGetInternalformati64v = provider.getFunctionAddress("glGetInternalformati64v");
/* 5084 */     this.glInvalidateTexSubImage = provider.getFunctionAddress("glInvalidateTexSubImage");
/* 5085 */     this.glInvalidateTexImage = provider.getFunctionAddress("glInvalidateTexImage");
/* 5086 */     this.glInvalidateBufferSubData = provider.getFunctionAddress("glInvalidateBufferSubData");
/* 5087 */     this.glInvalidateBufferData = provider.getFunctionAddress("glInvalidateBufferData");
/* 5088 */     this.glInvalidateFramebuffer = provider.getFunctionAddress("glInvalidateFramebuffer");
/* 5089 */     this.glInvalidateSubFramebuffer = provider.getFunctionAddress("glInvalidateSubFramebuffer");
/* 5090 */     this.glMultiDrawArraysIndirect = provider.getFunctionAddress("glMultiDrawArraysIndirect");
/* 5091 */     this.glMultiDrawElementsIndirect = provider.getFunctionAddress("glMultiDrawElementsIndirect");
/* 5092 */     this.glGetProgramInterfaceiv = provider.getFunctionAddress("glGetProgramInterfaceiv");
/* 5093 */     this.glGetProgramResourceIndex = provider.getFunctionAddress("glGetProgramResourceIndex");
/* 5094 */     this.glGetProgramResourceName = provider.getFunctionAddress("glGetProgramResourceName");
/* 5095 */     this.glGetProgramResourceiv = provider.getFunctionAddress("glGetProgramResourceiv");
/* 5096 */     this.glGetProgramResourceLocation = provider.getFunctionAddress("glGetProgramResourceLocation");
/* 5097 */     this.glGetProgramResourceLocationIndex = provider.getFunctionAddress("glGetProgramResourceLocationIndex");
/* 5098 */     this.glShaderStorageBlockBinding = provider.getFunctionAddress("glShaderStorageBlockBinding");
/* 5099 */     this.glTexBufferRange = provider.getFunctionAddress("glTexBufferRange");
/* 5100 */     this.glTexStorage2DMultisample = provider.getFunctionAddress("glTexStorage2DMultisample");
/* 5101 */     this.glTexStorage3DMultisample = provider.getFunctionAddress("glTexStorage3DMultisample");
/* 5102 */     this.glTextureView = provider.getFunctionAddress("glTextureView");
/* 5103 */     this.glBindVertexBuffer = provider.getFunctionAddress("glBindVertexBuffer");
/* 5104 */     this.glVertexAttribFormat = provider.getFunctionAddress("glVertexAttribFormat");
/* 5105 */     this.glVertexAttribIFormat = provider.getFunctionAddress("glVertexAttribIFormat");
/* 5106 */     this.glVertexAttribLFormat = provider.getFunctionAddress("glVertexAttribLFormat");
/* 5107 */     this.glVertexAttribBinding = provider.getFunctionAddress("glVertexAttribBinding");
/* 5108 */     this.glVertexBindingDivisor = provider.getFunctionAddress("glVertexBindingDivisor");
/* 5109 */     this.glBufferStorage = provider.getFunctionAddress("glBufferStorage");
/* 5110 */     this.glClearTexSubImage = provider.getFunctionAddress("glClearTexSubImage");
/* 5111 */     this.glClearTexImage = provider.getFunctionAddress("glClearTexImage");
/* 5112 */     this.glBindBuffersBase = provider.getFunctionAddress("glBindBuffersBase");
/* 5113 */     this.glBindBuffersRange = provider.getFunctionAddress("glBindBuffersRange");
/* 5114 */     this.glBindTextures = provider.getFunctionAddress("glBindTextures");
/* 5115 */     this.glBindSamplers = provider.getFunctionAddress("glBindSamplers");
/* 5116 */     this.glBindImageTextures = provider.getFunctionAddress("glBindImageTextures");
/* 5117 */     this.glBindVertexBuffers = provider.getFunctionAddress("glBindVertexBuffers");
/* 5118 */     this.glGetnMapdv = provider.getFunctionAddress("glGetnMapdv");
/* 5119 */     this.glGetnMapfv = provider.getFunctionAddress("glGetnMapfv");
/* 5120 */     this.glGetnMapiv = provider.getFunctionAddress("glGetnMapiv");
/* 5121 */     this.glGetnPixelMapfv = provider.getFunctionAddress("glGetnPixelMapfv");
/* 5122 */     this.glGetnPixelMapuiv = provider.getFunctionAddress("glGetnPixelMapuiv");
/* 5123 */     this.glGetnPixelMapusv = provider.getFunctionAddress("glGetnPixelMapusv");
/* 5124 */     this.glGetnPolygonStipple = provider.getFunctionAddress("glGetnPolygonStipple");
/* 5125 */     this.glGetnColorTable = provider.getFunctionAddress("glGetnColorTable");
/* 5126 */     this.glGetnConvolutionFilter = provider.getFunctionAddress("glGetnConvolutionFilter");
/* 5127 */     this.glGetnSeparableFilter = provider.getFunctionAddress("glGetnSeparableFilter");
/* 5128 */     this.glGetnHistogram = provider.getFunctionAddress("glGetnHistogram");
/* 5129 */     this.glGetnMinmax = provider.getFunctionAddress("glGetnMinmax");
/* 5130 */     this.glClipControl = provider.getFunctionAddress("glClipControl");
/* 5131 */     this.glCreateTransformFeedbacks = provider.getFunctionAddress("glCreateTransformFeedbacks");
/* 5132 */     this.glTransformFeedbackBufferBase = provider.getFunctionAddress("glTransformFeedbackBufferBase");
/* 5133 */     this.glTransformFeedbackBufferRange = provider.getFunctionAddress("glTransformFeedbackBufferRange");
/* 5134 */     this.glGetTransformFeedbackiv = provider.getFunctionAddress("glGetTransformFeedbackiv");
/* 5135 */     this.glGetTransformFeedbacki_v = provider.getFunctionAddress("glGetTransformFeedbacki_v");
/* 5136 */     this.glGetTransformFeedbacki64_v = provider.getFunctionAddress("glGetTransformFeedbacki64_v");
/* 5137 */     this.glCreateBuffers = provider.getFunctionAddress("glCreateBuffers");
/* 5138 */     this.glNamedBufferStorage = provider.getFunctionAddress("glNamedBufferStorage");
/* 5139 */     this.glNamedBufferData = provider.getFunctionAddress("glNamedBufferData");
/* 5140 */     this.glNamedBufferSubData = provider.getFunctionAddress("glNamedBufferSubData");
/* 5141 */     this.glCopyNamedBufferSubData = provider.getFunctionAddress("glCopyNamedBufferSubData");
/* 5142 */     this.glClearNamedBufferData = provider.getFunctionAddress("glClearNamedBufferData");
/* 5143 */     this.glClearNamedBufferSubData = provider.getFunctionAddress("glClearNamedBufferSubData");
/* 5144 */     this.glMapNamedBuffer = provider.getFunctionAddress("glMapNamedBuffer");
/* 5145 */     this.glMapNamedBufferRange = provider.getFunctionAddress("glMapNamedBufferRange");
/* 5146 */     this.glUnmapNamedBuffer = provider.getFunctionAddress("glUnmapNamedBuffer");
/* 5147 */     this.glFlushMappedNamedBufferRange = provider.getFunctionAddress("glFlushMappedNamedBufferRange");
/* 5148 */     this.glGetNamedBufferParameteriv = provider.getFunctionAddress("glGetNamedBufferParameteriv");
/* 5149 */     this.glGetNamedBufferParameteri64v = provider.getFunctionAddress("glGetNamedBufferParameteri64v");
/* 5150 */     this.glGetNamedBufferPointerv = provider.getFunctionAddress("glGetNamedBufferPointerv");
/* 5151 */     this.glGetNamedBufferSubData = provider.getFunctionAddress("glGetNamedBufferSubData");
/* 5152 */     this.glCreateFramebuffers = provider.getFunctionAddress("glCreateFramebuffers");
/* 5153 */     this.glNamedFramebufferRenderbuffer = provider.getFunctionAddress("glNamedFramebufferRenderbuffer");
/* 5154 */     this.glNamedFramebufferParameteri = provider.getFunctionAddress("glNamedFramebufferParameteri");
/* 5155 */     this.glNamedFramebufferTexture = provider.getFunctionAddress("glNamedFramebufferTexture");
/* 5156 */     this.glNamedFramebufferTextureLayer = provider.getFunctionAddress("glNamedFramebufferTextureLayer");
/* 5157 */     this.glNamedFramebufferDrawBuffer = provider.getFunctionAddress("glNamedFramebufferDrawBuffer");
/* 5158 */     this.glNamedFramebufferDrawBuffers = provider.getFunctionAddress("glNamedFramebufferDrawBuffers");
/* 5159 */     this.glNamedFramebufferReadBuffer = provider.getFunctionAddress("glNamedFramebufferReadBuffer");
/* 5160 */     this.glInvalidateNamedFramebufferData = provider.getFunctionAddress("glInvalidateNamedFramebufferData");
/* 5161 */     this.glInvalidateNamedFramebufferSubData = provider.getFunctionAddress("glInvalidateNamedFramebufferSubData");
/* 5162 */     this.glClearNamedFramebufferiv = provider.getFunctionAddress("glClearNamedFramebufferiv");
/* 5163 */     this.glClearNamedFramebufferuiv = provider.getFunctionAddress("glClearNamedFramebufferuiv");
/* 5164 */     this.glClearNamedFramebufferfv = provider.getFunctionAddress("glClearNamedFramebufferfv");
/* 5165 */     this.glClearNamedFramebufferfi = provider.getFunctionAddress("glClearNamedFramebufferfi");
/* 5166 */     this.glBlitNamedFramebuffer = provider.getFunctionAddress("glBlitNamedFramebuffer");
/* 5167 */     this.glCheckNamedFramebufferStatus = provider.getFunctionAddress("glCheckNamedFramebufferStatus");
/* 5168 */     this.glGetNamedFramebufferParameteriv = provider.getFunctionAddress("glGetNamedFramebufferParameteriv");
/* 5169 */     this.glGetNamedFramebufferAttachmentParameteriv = provider.getFunctionAddress("glGetNamedFramebufferAttachmentParameteriv");
/* 5170 */     this.glCreateRenderbuffers = provider.getFunctionAddress("glCreateRenderbuffers");
/* 5171 */     this.glNamedRenderbufferStorage = provider.getFunctionAddress("glNamedRenderbufferStorage");
/* 5172 */     this.glNamedRenderbufferStorageMultisample = provider.getFunctionAddress("glNamedRenderbufferStorageMultisample");
/* 5173 */     this.glGetNamedRenderbufferParameteriv = provider.getFunctionAddress("glGetNamedRenderbufferParameteriv");
/* 5174 */     this.glCreateTextures = provider.getFunctionAddress("glCreateTextures");
/* 5175 */     this.glTextureBuffer = provider.getFunctionAddress("glTextureBuffer");
/* 5176 */     this.glTextureBufferRange = provider.getFunctionAddress("glTextureBufferRange");
/* 5177 */     this.glTextureStorage1D = provider.getFunctionAddress("glTextureStorage1D");
/* 5178 */     this.glTextureStorage2D = provider.getFunctionAddress("glTextureStorage2D");
/* 5179 */     this.glTextureStorage3D = provider.getFunctionAddress("glTextureStorage3D");
/* 5180 */     this.glTextureStorage2DMultisample = provider.getFunctionAddress("glTextureStorage2DMultisample");
/* 5181 */     this.glTextureStorage3DMultisample = provider.getFunctionAddress("glTextureStorage3DMultisample");
/* 5182 */     this.glTextureSubImage1D = provider.getFunctionAddress("glTextureSubImage1D");
/* 5183 */     this.glTextureSubImage2D = provider.getFunctionAddress("glTextureSubImage2D");
/* 5184 */     this.glTextureSubImage3D = provider.getFunctionAddress("glTextureSubImage3D");
/* 5185 */     this.glCompressedTextureSubImage1D = provider.getFunctionAddress("glCompressedTextureSubImage1D");
/* 5186 */     this.glCompressedTextureSubImage2D = provider.getFunctionAddress("glCompressedTextureSubImage2D");
/* 5187 */     this.glCompressedTextureSubImage3D = provider.getFunctionAddress("glCompressedTextureSubImage3D");
/* 5188 */     this.glCopyTextureSubImage1D = provider.getFunctionAddress("glCopyTextureSubImage1D");
/* 5189 */     this.glCopyTextureSubImage2D = provider.getFunctionAddress("glCopyTextureSubImage2D");
/* 5190 */     this.glCopyTextureSubImage3D = provider.getFunctionAddress("glCopyTextureSubImage3D");
/* 5191 */     this.glTextureParameterf = provider.getFunctionAddress("glTextureParameterf");
/* 5192 */     this.glTextureParameterfv = provider.getFunctionAddress("glTextureParameterfv");
/* 5193 */     this.glTextureParameteri = provider.getFunctionAddress("glTextureParameteri");
/* 5194 */     this.glTextureParameterIiv = provider.getFunctionAddress("glTextureParameterIiv");
/* 5195 */     this.glTextureParameterIuiv = provider.getFunctionAddress("glTextureParameterIuiv");
/* 5196 */     this.glTextureParameteriv = provider.getFunctionAddress("glTextureParameteriv");
/* 5197 */     this.glGenerateTextureMipmap = provider.getFunctionAddress("glGenerateTextureMipmap");
/* 5198 */     this.glBindTextureUnit = provider.getFunctionAddress("glBindTextureUnit");
/* 5199 */     this.glGetTextureImage = provider.getFunctionAddress("glGetTextureImage");
/* 5200 */     this.glGetCompressedTextureImage = provider.getFunctionAddress("glGetCompressedTextureImage");
/* 5201 */     this.glGetTextureLevelParameterfv = provider.getFunctionAddress("glGetTextureLevelParameterfv");
/* 5202 */     this.glGetTextureLevelParameteriv = provider.getFunctionAddress("glGetTextureLevelParameteriv");
/* 5203 */     this.glGetTextureParameterfv = provider.getFunctionAddress("glGetTextureParameterfv");
/* 5204 */     this.glGetTextureParameterIiv = provider.getFunctionAddress("glGetTextureParameterIiv");
/* 5205 */     this.glGetTextureParameterIuiv = provider.getFunctionAddress("glGetTextureParameterIuiv");
/* 5206 */     this.glGetTextureParameteriv = provider.getFunctionAddress("glGetTextureParameteriv");
/* 5207 */     this.glCreateVertexArrays = provider.getFunctionAddress("glCreateVertexArrays");
/* 5208 */     this.glDisableVertexArrayAttrib = provider.getFunctionAddress("glDisableVertexArrayAttrib");
/* 5209 */     this.glEnableVertexArrayAttrib = provider.getFunctionAddress("glEnableVertexArrayAttrib");
/* 5210 */     this.glVertexArrayElementBuffer = provider.getFunctionAddress("glVertexArrayElementBuffer");
/* 5211 */     this.glVertexArrayVertexBuffer = provider.getFunctionAddress("glVertexArrayVertexBuffer");
/* 5212 */     this.glVertexArrayVertexBuffers = provider.getFunctionAddress("glVertexArrayVertexBuffers");
/* 5213 */     this.glVertexArrayAttribFormat = provider.getFunctionAddress("glVertexArrayAttribFormat");
/* 5214 */     this.glVertexArrayAttribIFormat = provider.getFunctionAddress("glVertexArrayAttribIFormat");
/* 5215 */     this.glVertexArrayAttribLFormat = provider.getFunctionAddress("glVertexArrayAttribLFormat");
/* 5216 */     this.glVertexArrayAttribBinding = provider.getFunctionAddress("glVertexArrayAttribBinding");
/* 5217 */     this.glVertexArrayBindingDivisor = provider.getFunctionAddress("glVertexArrayBindingDivisor");
/* 5218 */     this.glGetVertexArrayiv = provider.getFunctionAddress("glGetVertexArrayiv");
/* 5219 */     this.glGetVertexArrayIndexediv = provider.getFunctionAddress("glGetVertexArrayIndexediv");
/* 5220 */     this.glGetVertexArrayIndexed64iv = provider.getFunctionAddress("glGetVertexArrayIndexed64iv");
/* 5221 */     this.glCreateSamplers = provider.getFunctionAddress("glCreateSamplers");
/* 5222 */     this.glCreateProgramPipelines = provider.getFunctionAddress("glCreateProgramPipelines");
/* 5223 */     this.glCreateQueries = provider.getFunctionAddress("glCreateQueries");
/* 5224 */     this.glGetQueryBufferObjectiv = provider.getFunctionAddress("glGetQueryBufferObjectiv");
/* 5225 */     this.glGetQueryBufferObjectuiv = provider.getFunctionAddress("glGetQueryBufferObjectuiv");
/* 5226 */     this.glGetQueryBufferObjecti64v = provider.getFunctionAddress("glGetQueryBufferObjecti64v");
/* 5227 */     this.glGetQueryBufferObjectui64v = provider.getFunctionAddress("glGetQueryBufferObjectui64v");
/* 5228 */     this.glMemoryBarrierByRegion = provider.getFunctionAddress("glMemoryBarrierByRegion");
/* 5229 */     this.glGetTextureSubImage = provider.getFunctionAddress("glGetTextureSubImage");
/* 5230 */     this.glGetCompressedTextureSubImage = provider.getFunctionAddress("glGetCompressedTextureSubImage");
/* 5231 */     this.glTextureBarrier = provider.getFunctionAddress("glTextureBarrier");
/* 5232 */     this.glGetGraphicsResetStatus = provider.getFunctionAddress("glGetGraphicsResetStatus");
/* 5233 */     this.glGetnTexImage = provider.getFunctionAddress("glGetnTexImage");
/* 5234 */     this.glReadnPixels = provider.getFunctionAddress("glReadnPixels");
/* 5235 */     this.glGetnCompressedTexImage = provider.getFunctionAddress("glGetnCompressedTexImage");
/* 5236 */     this.glGetnUniformfv = provider.getFunctionAddress("glGetnUniformfv");
/* 5237 */     this.glGetnUniformdv = provider.getFunctionAddress("glGetnUniformdv");
/* 5238 */     this.glGetnUniformiv = provider.getFunctionAddress("glGetnUniformiv");
/* 5239 */     this.glGetnUniformuiv = provider.getFunctionAddress("glGetnUniformuiv");
/* 5240 */     this.glMultiDrawArraysIndirectCount = provider.getFunctionAddress("glMultiDrawArraysIndirectCount");
/* 5241 */     this.glMultiDrawElementsIndirectCount = provider.getFunctionAddress("glMultiDrawElementsIndirectCount");
/* 5242 */     this.glPolygonOffsetClamp = provider.getFunctionAddress("glPolygonOffsetClamp");
/* 5243 */     this.glSpecializeShader = provider.getFunctionAddress("glSpecializeShader");
/* 5244 */     this.glDebugMessageEnableAMD = provider.getFunctionAddress("glDebugMessageEnableAMD");
/* 5245 */     this.glDebugMessageInsertAMD = provider.getFunctionAddress("glDebugMessageInsertAMD");
/* 5246 */     this.glDebugMessageCallbackAMD = provider.getFunctionAddress("glDebugMessageCallbackAMD");
/* 5247 */     this.glGetDebugMessageLogAMD = provider.getFunctionAddress("glGetDebugMessageLogAMD");
/* 5248 */     this.glBlendFuncIndexedAMD = provider.getFunctionAddress("glBlendFuncIndexedAMD");
/* 5249 */     this.glBlendFuncSeparateIndexedAMD = provider.getFunctionAddress("glBlendFuncSeparateIndexedAMD");
/* 5250 */     this.glBlendEquationIndexedAMD = provider.getFunctionAddress("glBlendEquationIndexedAMD");
/* 5251 */     this.glBlendEquationSeparateIndexedAMD = provider.getFunctionAddress("glBlendEquationSeparateIndexedAMD");
/* 5252 */     this.glRenderbufferStorageMultisampleAdvancedAMD = provider.getFunctionAddress("glRenderbufferStorageMultisampleAdvancedAMD");
/* 5253 */     this.glNamedRenderbufferStorageMultisampleAdvancedAMD = provider.getFunctionAddress("glNamedRenderbufferStorageMultisampleAdvancedAMD");
/* 5254 */     this.glVertexAttribParameteriAMD = provider.getFunctionAddress("glVertexAttribParameteriAMD");
/* 5255 */     this.glQueryObjectParameteruiAMD = provider.getFunctionAddress("glQueryObjectParameteruiAMD");
/* 5256 */     this.glGetPerfMonitorGroupsAMD = provider.getFunctionAddress("glGetPerfMonitorGroupsAMD");
/* 5257 */     this.glGetPerfMonitorCountersAMD = provider.getFunctionAddress("glGetPerfMonitorCountersAMD");
/* 5258 */     this.glGetPerfMonitorGroupStringAMD = provider.getFunctionAddress("glGetPerfMonitorGroupStringAMD");
/* 5259 */     this.glGetPerfMonitorCounterStringAMD = provider.getFunctionAddress("glGetPerfMonitorCounterStringAMD");
/* 5260 */     this.glGetPerfMonitorCounterInfoAMD = provider.getFunctionAddress("glGetPerfMonitorCounterInfoAMD");
/* 5261 */     this.glGenPerfMonitorsAMD = provider.getFunctionAddress("glGenPerfMonitorsAMD");
/* 5262 */     this.glDeletePerfMonitorsAMD = provider.getFunctionAddress("glDeletePerfMonitorsAMD");
/* 5263 */     this.glSelectPerfMonitorCountersAMD = provider.getFunctionAddress("glSelectPerfMonitorCountersAMD");
/* 5264 */     this.glBeginPerfMonitorAMD = provider.getFunctionAddress("glBeginPerfMonitorAMD");
/* 5265 */     this.glEndPerfMonitorAMD = provider.getFunctionAddress("glEndPerfMonitorAMD");
/* 5266 */     this.glGetPerfMonitorCounterDataAMD = provider.getFunctionAddress("glGetPerfMonitorCounterDataAMD");
/* 5267 */     this.glSetMultisamplefvAMD = provider.getFunctionAddress("glSetMultisamplefvAMD");
/* 5268 */     this.glTexStorageSparseAMD = provider.getFunctionAddress("glTexStorageSparseAMD");
/* 5269 */     this.glTextureStorageSparseAMD = provider.getFunctionAddress("glTextureStorageSparseAMD");
/* 5270 */     this.glStencilOpValueAMD = provider.getFunctionAddress("glStencilOpValueAMD");
/* 5271 */     this.glTessellationFactorAMD = provider.getFunctionAddress("glTessellationFactorAMD");
/* 5272 */     this.glTessellationModeAMD = provider.getFunctionAddress("glTessellationModeAMD");
/* 5273 */     this.glGetTextureHandleARB = provider.getFunctionAddress("glGetTextureHandleARB");
/* 5274 */     this.glGetTextureSamplerHandleARB = provider.getFunctionAddress("glGetTextureSamplerHandleARB");
/* 5275 */     this.glMakeTextureHandleResidentARB = provider.getFunctionAddress("glMakeTextureHandleResidentARB");
/* 5276 */     this.glMakeTextureHandleNonResidentARB = provider.getFunctionAddress("glMakeTextureHandleNonResidentARB");
/* 5277 */     this.glGetImageHandleARB = provider.getFunctionAddress("glGetImageHandleARB");
/* 5278 */     this.glMakeImageHandleResidentARB = provider.getFunctionAddress("glMakeImageHandleResidentARB");
/* 5279 */     this.glMakeImageHandleNonResidentARB = provider.getFunctionAddress("glMakeImageHandleNonResidentARB");
/* 5280 */     this.glUniformHandleui64ARB = provider.getFunctionAddress("glUniformHandleui64ARB");
/* 5281 */     this.glUniformHandleui64vARB = provider.getFunctionAddress("glUniformHandleui64vARB");
/* 5282 */     this.glProgramUniformHandleui64ARB = provider.getFunctionAddress("glProgramUniformHandleui64ARB");
/* 5283 */     this.glProgramUniformHandleui64vARB = provider.getFunctionAddress("glProgramUniformHandleui64vARB");
/* 5284 */     this.glIsTextureHandleResidentARB = provider.getFunctionAddress("glIsTextureHandleResidentARB");
/* 5285 */     this.glIsImageHandleResidentARB = provider.getFunctionAddress("glIsImageHandleResidentARB");
/* 5286 */     this.glVertexAttribL1ui64ARB = provider.getFunctionAddress("glVertexAttribL1ui64ARB");
/* 5287 */     this.glVertexAttribL1ui64vARB = provider.getFunctionAddress("glVertexAttribL1ui64vARB");
/* 5288 */     this.glGetVertexAttribLui64vARB = provider.getFunctionAddress("glGetVertexAttribLui64vARB");
/* 5289 */     this.glNamedBufferStorageEXT = provider.getFunctionAddress("glNamedBufferStorageEXT");
/* 5290 */     this.glCreateSyncFromCLeventARB = provider.getFunctionAddress("glCreateSyncFromCLeventARB");
/* 5291 */     this.glClearNamedBufferDataEXT = provider.getFunctionAddress("glClearNamedBufferDataEXT");
/* 5292 */     this.glClearNamedBufferSubDataEXT = provider.getFunctionAddress("glClearNamedBufferSubDataEXT");
/* 5293 */     this.glClampColorARB = provider.getFunctionAddress("glClampColorARB");
/* 5294 */     this.glDispatchComputeGroupSizeARB = provider.getFunctionAddress("glDispatchComputeGroupSizeARB");
/* 5295 */     this.glDebugMessageControlARB = provider.getFunctionAddress("glDebugMessageControlARB");
/* 5296 */     this.glDebugMessageInsertARB = provider.getFunctionAddress("glDebugMessageInsertARB");
/* 5297 */     this.glDebugMessageCallbackARB = provider.getFunctionAddress("glDebugMessageCallbackARB");
/* 5298 */     this.glGetDebugMessageLogARB = provider.getFunctionAddress("glGetDebugMessageLogARB");
/* 5299 */     this.glDrawBuffersARB = provider.getFunctionAddress("glDrawBuffersARB");
/* 5300 */     this.glBlendEquationiARB = provider.getFunctionAddress("glBlendEquationiARB");
/* 5301 */     this.glBlendEquationSeparateiARB = provider.getFunctionAddress("glBlendEquationSeparateiARB");
/* 5302 */     this.glBlendFunciARB = provider.getFunctionAddress("glBlendFunciARB");
/* 5303 */     this.glBlendFuncSeparateiARB = provider.getFunctionAddress("glBlendFuncSeparateiARB");
/* 5304 */     this.glDrawArraysInstancedARB = provider.getFunctionAddress("glDrawArraysInstancedARB");
/* 5305 */     this.glDrawElementsInstancedARB = provider.getFunctionAddress("glDrawElementsInstancedARB");
/* 5306 */     this.glPrimitiveBoundingBoxARB = provider.getFunctionAddress("glPrimitiveBoundingBoxARB");
/* 5307 */     this.glNamedFramebufferParameteriEXT = provider.getFunctionAddress("glNamedFramebufferParameteriEXT");
/* 5308 */     this.glGetNamedFramebufferParameterivEXT = provider.getFunctionAddress("glGetNamedFramebufferParameterivEXT");
/* 5309 */     this.glProgramParameteriARB = provider.getFunctionAddress("glProgramParameteriARB");
/* 5310 */     this.glFramebufferTextureARB = provider.getFunctionAddress("glFramebufferTextureARB");
/* 5311 */     this.glFramebufferTextureLayerARB = provider.getFunctionAddress("glFramebufferTextureLayerARB");
/* 5312 */     this.glFramebufferTextureFaceARB = provider.getFunctionAddress("glFramebufferTextureFaceARB");
/* 5313 */     this.glSpecializeShaderARB = provider.getFunctionAddress("glSpecializeShaderARB");
/* 5314 */     this.glProgramUniform1dEXT = provider.getFunctionAddress("glProgramUniform1dEXT");
/* 5315 */     this.glProgramUniform2dEXT = provider.getFunctionAddress("glProgramUniform2dEXT");
/* 5316 */     this.glProgramUniform3dEXT = provider.getFunctionAddress("glProgramUniform3dEXT");
/* 5317 */     this.glProgramUniform4dEXT = provider.getFunctionAddress("glProgramUniform4dEXT");
/* 5318 */     this.glProgramUniform1dvEXT = provider.getFunctionAddress("glProgramUniform1dvEXT");
/* 5319 */     this.glProgramUniform2dvEXT = provider.getFunctionAddress("glProgramUniform2dvEXT");
/* 5320 */     this.glProgramUniform3dvEXT = provider.getFunctionAddress("glProgramUniform3dvEXT");
/* 5321 */     this.glProgramUniform4dvEXT = provider.getFunctionAddress("glProgramUniform4dvEXT");
/* 5322 */     this.glProgramUniformMatrix2dvEXT = provider.getFunctionAddress("glProgramUniformMatrix2dvEXT");
/* 5323 */     this.glProgramUniformMatrix3dvEXT = provider.getFunctionAddress("glProgramUniformMatrix3dvEXT");
/* 5324 */     this.glProgramUniformMatrix4dvEXT = provider.getFunctionAddress("glProgramUniformMatrix4dvEXT");
/* 5325 */     this.glProgramUniformMatrix2x3dvEXT = provider.getFunctionAddress("glProgramUniformMatrix2x3dvEXT");
/* 5326 */     this.glProgramUniformMatrix2x4dvEXT = provider.getFunctionAddress("glProgramUniformMatrix2x4dvEXT");
/* 5327 */     this.glProgramUniformMatrix3x2dvEXT = provider.getFunctionAddress("glProgramUniformMatrix3x2dvEXT");
/* 5328 */     this.glProgramUniformMatrix3x4dvEXT = provider.getFunctionAddress("glProgramUniformMatrix3x4dvEXT");
/* 5329 */     this.glProgramUniformMatrix4x2dvEXT = provider.getFunctionAddress("glProgramUniformMatrix4x2dvEXT");
/* 5330 */     this.glProgramUniformMatrix4x3dvEXT = provider.getFunctionAddress("glProgramUniformMatrix4x3dvEXT");
/* 5331 */     this.glUniform1i64ARB = provider.getFunctionAddress("glUniform1i64ARB");
/* 5332 */     this.glUniform1i64vARB = provider.getFunctionAddress("glUniform1i64vARB");
/* 5333 */     this.glProgramUniform1i64ARB = provider.getFunctionAddress("glProgramUniform1i64ARB");
/* 5334 */     this.glProgramUniform1i64vARB = provider.getFunctionAddress("glProgramUniform1i64vARB");
/* 5335 */     this.glUniform2i64ARB = provider.getFunctionAddress("glUniform2i64ARB");
/* 5336 */     this.glUniform2i64vARB = provider.getFunctionAddress("glUniform2i64vARB");
/* 5337 */     this.glProgramUniform2i64ARB = provider.getFunctionAddress("glProgramUniform2i64ARB");
/* 5338 */     this.glProgramUniform2i64vARB = provider.getFunctionAddress("glProgramUniform2i64vARB");
/* 5339 */     this.glUniform3i64ARB = provider.getFunctionAddress("glUniform3i64ARB");
/* 5340 */     this.glUniform3i64vARB = provider.getFunctionAddress("glUniform3i64vARB");
/* 5341 */     this.glProgramUniform3i64ARB = provider.getFunctionAddress("glProgramUniform3i64ARB");
/* 5342 */     this.glProgramUniform3i64vARB = provider.getFunctionAddress("glProgramUniform3i64vARB");
/* 5343 */     this.glUniform4i64ARB = provider.getFunctionAddress("glUniform4i64ARB");
/* 5344 */     this.glUniform4i64vARB = provider.getFunctionAddress("glUniform4i64vARB");
/* 5345 */     this.glProgramUniform4i64ARB = provider.getFunctionAddress("glProgramUniform4i64ARB");
/* 5346 */     this.glProgramUniform4i64vARB = provider.getFunctionAddress("glProgramUniform4i64vARB");
/* 5347 */     this.glUniform1ui64ARB = provider.getFunctionAddress("glUniform1ui64ARB");
/* 5348 */     this.glUniform1ui64vARB = provider.getFunctionAddress("glUniform1ui64vARB");
/* 5349 */     this.glProgramUniform1ui64ARB = provider.getFunctionAddress("glProgramUniform1ui64ARB");
/* 5350 */     this.glProgramUniform1ui64vARB = provider.getFunctionAddress("glProgramUniform1ui64vARB");
/* 5351 */     this.glUniform2ui64ARB = provider.getFunctionAddress("glUniform2ui64ARB");
/* 5352 */     this.glUniform2ui64vARB = provider.getFunctionAddress("glUniform2ui64vARB");
/* 5353 */     this.glProgramUniform2ui64ARB = provider.getFunctionAddress("glProgramUniform2ui64ARB");
/* 5354 */     this.glProgramUniform2ui64vARB = provider.getFunctionAddress("glProgramUniform2ui64vARB");
/* 5355 */     this.glUniform3ui64ARB = provider.getFunctionAddress("glUniform3ui64ARB");
/* 5356 */     this.glUniform3ui64vARB = provider.getFunctionAddress("glUniform3ui64vARB");
/* 5357 */     this.glProgramUniform3ui64ARB = provider.getFunctionAddress("glProgramUniform3ui64ARB");
/* 5358 */     this.glProgramUniform3ui64vARB = provider.getFunctionAddress("glProgramUniform3ui64vARB");
/* 5359 */     this.glUniform4ui64ARB = provider.getFunctionAddress("glUniform4ui64ARB");
/* 5360 */     this.glUniform4ui64vARB = provider.getFunctionAddress("glUniform4ui64vARB");
/* 5361 */     this.glProgramUniform4ui64ARB = provider.getFunctionAddress("glProgramUniform4ui64ARB");
/* 5362 */     this.glProgramUniform4ui64vARB = provider.getFunctionAddress("glProgramUniform4ui64vARB");
/* 5363 */     this.glGetUniformi64vARB = provider.getFunctionAddress("glGetUniformi64vARB");
/* 5364 */     this.glGetUniformui64vARB = provider.getFunctionAddress("glGetUniformui64vARB");
/* 5365 */     this.glGetnUniformi64vARB = provider.getFunctionAddress("glGetnUniformi64vARB");
/* 5366 */     this.glGetnUniformui64vARB = provider.getFunctionAddress("glGetnUniformui64vARB");
/* 5367 */     this.glColorTable = getFunctionAddress(fc, provider, "glColorTable");
/* 5368 */     this.glCopyColorTable = getFunctionAddress(fc, provider, "glCopyColorTable");
/* 5369 */     this.glColorTableParameteriv = getFunctionAddress(fc, provider, "glColorTableParameteriv");
/* 5370 */     this.glColorTableParameterfv = getFunctionAddress(fc, provider, "glColorTableParameterfv");
/* 5371 */     this.glGetColorTable = getFunctionAddress(fc, provider, "glGetColorTable");
/* 5372 */     this.glGetColorTableParameteriv = getFunctionAddress(fc, provider, "glGetColorTableParameteriv");
/* 5373 */     this.glGetColorTableParameterfv = getFunctionAddress(fc, provider, "glGetColorTableParameterfv");
/* 5374 */     this.glColorSubTable = getFunctionAddress(fc, provider, "glColorSubTable");
/* 5375 */     this.glCopyColorSubTable = getFunctionAddress(fc, provider, "glCopyColorSubTable");
/* 5376 */     this.glConvolutionFilter1D = getFunctionAddress(fc, provider, "glConvolutionFilter1D");
/* 5377 */     this.glConvolutionFilter2D = getFunctionAddress(fc, provider, "glConvolutionFilter2D");
/* 5378 */     this.glCopyConvolutionFilter1D = getFunctionAddress(fc, provider, "glCopyConvolutionFilter1D");
/* 5379 */     this.glCopyConvolutionFilter2D = getFunctionAddress(fc, provider, "glCopyConvolutionFilter2D");
/* 5380 */     this.glGetConvolutionFilter = getFunctionAddress(fc, provider, "glGetConvolutionFilter");
/* 5381 */     this.glSeparableFilter2D = getFunctionAddress(fc, provider, "glSeparableFilter2D");
/* 5382 */     this.glGetSeparableFilter = getFunctionAddress(fc, provider, "glGetSeparableFilter");
/* 5383 */     this.glConvolutionParameteri = getFunctionAddress(fc, provider, "glConvolutionParameteri");
/* 5384 */     this.glConvolutionParameteriv = getFunctionAddress(fc, provider, "glConvolutionParameteriv");
/* 5385 */     this.glConvolutionParameterf = getFunctionAddress(fc, provider, "glConvolutionParameterf");
/* 5386 */     this.glConvolutionParameterfv = getFunctionAddress(fc, provider, "glConvolutionParameterfv");
/* 5387 */     this.glGetConvolutionParameteriv = getFunctionAddress(fc, provider, "glGetConvolutionParameteriv");
/* 5388 */     this.glGetConvolutionParameterfv = getFunctionAddress(fc, provider, "glGetConvolutionParameterfv");
/* 5389 */     this.glHistogram = getFunctionAddress(fc, provider, "glHistogram");
/* 5390 */     this.glResetHistogram = getFunctionAddress(fc, provider, "glResetHistogram");
/* 5391 */     this.glGetHistogram = getFunctionAddress(fc, provider, "glGetHistogram");
/* 5392 */     this.glGetHistogramParameteriv = getFunctionAddress(fc, provider, "glGetHistogramParameteriv");
/* 5393 */     this.glGetHistogramParameterfv = getFunctionAddress(fc, provider, "glGetHistogramParameterfv");
/* 5394 */     this.glMinmax = getFunctionAddress(fc, provider, "glMinmax");
/* 5395 */     this.glResetMinmax = getFunctionAddress(fc, provider, "glResetMinmax");
/* 5396 */     this.glGetMinmax = getFunctionAddress(fc, provider, "glGetMinmax");
/* 5397 */     this.glGetMinmaxParameteriv = getFunctionAddress(fc, provider, "glGetMinmaxParameteriv");
/* 5398 */     this.glGetMinmaxParameterfv = getFunctionAddress(fc, provider, "glGetMinmaxParameterfv");
/* 5399 */     this.glMultiDrawArraysIndirectCountARB = provider.getFunctionAddress("glMultiDrawArraysIndirectCountARB");
/* 5400 */     this.glMultiDrawElementsIndirectCountARB = provider.getFunctionAddress("glMultiDrawElementsIndirectCountARB");
/* 5401 */     this.glVertexAttribDivisorARB = provider.getFunctionAddress("glVertexAttribDivisorARB");
/* 5402 */     this.glVertexArrayVertexAttribDivisorEXT = provider.getFunctionAddress("glVertexArrayVertexAttribDivisorEXT");
/* 5403 */     this.glCurrentPaletteMatrixARB = provider.getFunctionAddress("glCurrentPaletteMatrixARB");
/* 5404 */     this.glMatrixIndexuivARB = provider.getFunctionAddress("glMatrixIndexuivARB");
/* 5405 */     this.glMatrixIndexubvARB = provider.getFunctionAddress("glMatrixIndexubvARB");
/* 5406 */     this.glMatrixIndexusvARB = provider.getFunctionAddress("glMatrixIndexusvARB");
/* 5407 */     this.glMatrixIndexPointerARB = provider.getFunctionAddress("glMatrixIndexPointerARB");
/* 5408 */     this.glSampleCoverageARB = provider.getFunctionAddress("glSampleCoverageARB");
/* 5409 */     this.glActiveTextureARB = provider.getFunctionAddress("glActiveTextureARB");
/* 5410 */     this.glClientActiveTextureARB = provider.getFunctionAddress("glClientActiveTextureARB");
/* 5411 */     this.glMultiTexCoord1fARB = provider.getFunctionAddress("glMultiTexCoord1fARB");
/* 5412 */     this.glMultiTexCoord1sARB = provider.getFunctionAddress("glMultiTexCoord1sARB");
/* 5413 */     this.glMultiTexCoord1iARB = provider.getFunctionAddress("glMultiTexCoord1iARB");
/* 5414 */     this.glMultiTexCoord1dARB = provider.getFunctionAddress("glMultiTexCoord1dARB");
/* 5415 */     this.glMultiTexCoord1fvARB = provider.getFunctionAddress("glMultiTexCoord1fvARB");
/* 5416 */     this.glMultiTexCoord1svARB = provider.getFunctionAddress("glMultiTexCoord1svARB");
/* 5417 */     this.glMultiTexCoord1ivARB = provider.getFunctionAddress("glMultiTexCoord1ivARB");
/* 5418 */     this.glMultiTexCoord1dvARB = provider.getFunctionAddress("glMultiTexCoord1dvARB");
/* 5419 */     this.glMultiTexCoord2fARB = provider.getFunctionAddress("glMultiTexCoord2fARB");
/* 5420 */     this.glMultiTexCoord2sARB = provider.getFunctionAddress("glMultiTexCoord2sARB");
/* 5421 */     this.glMultiTexCoord2iARB = provider.getFunctionAddress("glMultiTexCoord2iARB");
/* 5422 */     this.glMultiTexCoord2dARB = provider.getFunctionAddress("glMultiTexCoord2dARB");
/* 5423 */     this.glMultiTexCoord2fvARB = provider.getFunctionAddress("glMultiTexCoord2fvARB");
/* 5424 */     this.glMultiTexCoord2svARB = provider.getFunctionAddress("glMultiTexCoord2svARB");
/* 5425 */     this.glMultiTexCoord2ivARB = provider.getFunctionAddress("glMultiTexCoord2ivARB");
/* 5426 */     this.glMultiTexCoord2dvARB = provider.getFunctionAddress("glMultiTexCoord2dvARB");
/* 5427 */     this.glMultiTexCoord3fARB = provider.getFunctionAddress("glMultiTexCoord3fARB");
/* 5428 */     this.glMultiTexCoord3sARB = provider.getFunctionAddress("glMultiTexCoord3sARB");
/* 5429 */     this.glMultiTexCoord3iARB = provider.getFunctionAddress("glMultiTexCoord3iARB");
/* 5430 */     this.glMultiTexCoord3dARB = provider.getFunctionAddress("glMultiTexCoord3dARB");
/* 5431 */     this.glMultiTexCoord3fvARB = provider.getFunctionAddress("glMultiTexCoord3fvARB");
/* 5432 */     this.glMultiTexCoord3svARB = provider.getFunctionAddress("glMultiTexCoord3svARB");
/* 5433 */     this.glMultiTexCoord3ivARB = provider.getFunctionAddress("glMultiTexCoord3ivARB");
/* 5434 */     this.glMultiTexCoord3dvARB = provider.getFunctionAddress("glMultiTexCoord3dvARB");
/* 5435 */     this.glMultiTexCoord4fARB = provider.getFunctionAddress("glMultiTexCoord4fARB");
/* 5436 */     this.glMultiTexCoord4sARB = provider.getFunctionAddress("glMultiTexCoord4sARB");
/* 5437 */     this.glMultiTexCoord4iARB = provider.getFunctionAddress("glMultiTexCoord4iARB");
/* 5438 */     this.glMultiTexCoord4dARB = provider.getFunctionAddress("glMultiTexCoord4dARB");
/* 5439 */     this.glMultiTexCoord4fvARB = provider.getFunctionAddress("glMultiTexCoord4fvARB");
/* 5440 */     this.glMultiTexCoord4svARB = provider.getFunctionAddress("glMultiTexCoord4svARB");
/* 5441 */     this.glMultiTexCoord4ivARB = provider.getFunctionAddress("glMultiTexCoord4ivARB");
/* 5442 */     this.glMultiTexCoord4dvARB = provider.getFunctionAddress("glMultiTexCoord4dvARB");
/* 5443 */     this.glGenQueriesARB = provider.getFunctionAddress("glGenQueriesARB");
/* 5444 */     this.glDeleteQueriesARB = provider.getFunctionAddress("glDeleteQueriesARB");
/* 5445 */     this.glIsQueryARB = provider.getFunctionAddress("glIsQueryARB");
/* 5446 */     this.glBeginQueryARB = provider.getFunctionAddress("glBeginQueryARB");
/* 5447 */     this.glEndQueryARB = provider.getFunctionAddress("glEndQueryARB");
/* 5448 */     this.glGetQueryivARB = provider.getFunctionAddress("glGetQueryivARB");
/* 5449 */     this.glGetQueryObjectivARB = provider.getFunctionAddress("glGetQueryObjectivARB");
/* 5450 */     this.glGetQueryObjectuivARB = provider.getFunctionAddress("glGetQueryObjectuivARB");
/* 5451 */     this.glMaxShaderCompilerThreadsARB = provider.getFunctionAddress("glMaxShaderCompilerThreadsARB");
/* 5452 */     this.glPointParameterfARB = provider.getFunctionAddress("glPointParameterfARB");
/* 5453 */     this.glPointParameterfvARB = provider.getFunctionAddress("glPointParameterfvARB");
/* 5454 */     this.glGetGraphicsResetStatusARB = provider.getFunctionAddress("glGetGraphicsResetStatusARB");
/* 5455 */     this.glGetnMapdvARB = provider.getFunctionAddress("glGetnMapdvARB");
/* 5456 */     this.glGetnMapfvARB = provider.getFunctionAddress("glGetnMapfvARB");
/* 5457 */     this.glGetnMapivARB = provider.getFunctionAddress("glGetnMapivARB");
/* 5458 */     this.glGetnPixelMapfvARB = provider.getFunctionAddress("glGetnPixelMapfvARB");
/* 5459 */     this.glGetnPixelMapuivARB = provider.getFunctionAddress("glGetnPixelMapuivARB");
/* 5460 */     this.glGetnPixelMapusvARB = provider.getFunctionAddress("glGetnPixelMapusvARB");
/* 5461 */     this.glGetnPolygonStippleARB = provider.getFunctionAddress("glGetnPolygonStippleARB");
/* 5462 */     this.glGetnTexImageARB = provider.getFunctionAddress("glGetnTexImageARB");
/* 5463 */     this.glReadnPixelsARB = provider.getFunctionAddress("glReadnPixelsARB");
/* 5464 */     this.glGetnColorTableARB = provider.getFunctionAddress("glGetnColorTableARB");
/* 5465 */     this.glGetnConvolutionFilterARB = provider.getFunctionAddress("glGetnConvolutionFilterARB");
/* 5466 */     this.glGetnSeparableFilterARB = provider.getFunctionAddress("glGetnSeparableFilterARB");
/* 5467 */     this.glGetnHistogramARB = provider.getFunctionAddress("glGetnHistogramARB");
/* 5468 */     this.glGetnMinmaxARB = provider.getFunctionAddress("glGetnMinmaxARB");
/* 5469 */     this.glGetnCompressedTexImageARB = provider.getFunctionAddress("glGetnCompressedTexImageARB");
/* 5470 */     this.glGetnUniformfvARB = provider.getFunctionAddress("glGetnUniformfvARB");
/* 5471 */     this.glGetnUniformivARB = provider.getFunctionAddress("glGetnUniformivARB");
/* 5472 */     this.glGetnUniformuivARB = provider.getFunctionAddress("glGetnUniformuivARB");
/* 5473 */     this.glGetnUniformdvARB = provider.getFunctionAddress("glGetnUniformdvARB");
/* 5474 */     this.glFramebufferSampleLocationsfvARB = provider.getFunctionAddress("glFramebufferSampleLocationsfvARB");
/* 5475 */     this.glNamedFramebufferSampleLocationsfvARB = provider.getFunctionAddress("glNamedFramebufferSampleLocationsfvARB");
/* 5476 */     this.glEvaluateDepthValuesARB = provider.getFunctionAddress("glEvaluateDepthValuesARB");
/* 5477 */     this.glMinSampleShadingARB = provider.getFunctionAddress("glMinSampleShadingARB");
/* 5478 */     this.glDeleteObjectARB = provider.getFunctionAddress("glDeleteObjectARB");
/* 5479 */     this.glGetHandleARB = provider.getFunctionAddress("glGetHandleARB");
/* 5480 */     this.glDetachObjectARB = provider.getFunctionAddress("glDetachObjectARB");
/* 5481 */     this.glCreateShaderObjectARB = provider.getFunctionAddress("glCreateShaderObjectARB");
/* 5482 */     this.glShaderSourceARB = provider.getFunctionAddress("glShaderSourceARB");
/* 5483 */     this.glCompileShaderARB = provider.getFunctionAddress("glCompileShaderARB");
/* 5484 */     this.glCreateProgramObjectARB = provider.getFunctionAddress("glCreateProgramObjectARB");
/* 5485 */     this.glAttachObjectARB = provider.getFunctionAddress("glAttachObjectARB");
/* 5486 */     this.glLinkProgramARB = provider.getFunctionAddress("glLinkProgramARB");
/* 5487 */     this.glUseProgramObjectARB = provider.getFunctionAddress("glUseProgramObjectARB");
/* 5488 */     this.glValidateProgramARB = provider.getFunctionAddress("glValidateProgramARB");
/* 5489 */     this.glUniform1fARB = provider.getFunctionAddress("glUniform1fARB");
/* 5490 */     this.glUniform2fARB = provider.getFunctionAddress("glUniform2fARB");
/* 5491 */     this.glUniform3fARB = provider.getFunctionAddress("glUniform3fARB");
/* 5492 */     this.glUniform4fARB = provider.getFunctionAddress("glUniform4fARB");
/* 5493 */     this.glUniform1iARB = provider.getFunctionAddress("glUniform1iARB");
/* 5494 */     this.glUniform2iARB = provider.getFunctionAddress("glUniform2iARB");
/* 5495 */     this.glUniform3iARB = provider.getFunctionAddress("glUniform3iARB");
/* 5496 */     this.glUniform4iARB = provider.getFunctionAddress("glUniform4iARB");
/* 5497 */     this.glUniform1fvARB = provider.getFunctionAddress("glUniform1fvARB");
/* 5498 */     this.glUniform2fvARB = provider.getFunctionAddress("glUniform2fvARB");
/* 5499 */     this.glUniform3fvARB = provider.getFunctionAddress("glUniform3fvARB");
/* 5500 */     this.glUniform4fvARB = provider.getFunctionAddress("glUniform4fvARB");
/* 5501 */     this.glUniform1ivARB = provider.getFunctionAddress("glUniform1ivARB");
/* 5502 */     this.glUniform2ivARB = provider.getFunctionAddress("glUniform2ivARB");
/* 5503 */     this.glUniform3ivARB = provider.getFunctionAddress("glUniform3ivARB");
/* 5504 */     this.glUniform4ivARB = provider.getFunctionAddress("glUniform4ivARB");
/* 5505 */     this.glUniformMatrix2fvARB = provider.getFunctionAddress("glUniformMatrix2fvARB");
/* 5506 */     this.glUniformMatrix3fvARB = provider.getFunctionAddress("glUniformMatrix3fvARB");
/* 5507 */     this.glUniformMatrix4fvARB = provider.getFunctionAddress("glUniformMatrix4fvARB");
/* 5508 */     this.glGetObjectParameterfvARB = provider.getFunctionAddress("glGetObjectParameterfvARB");
/* 5509 */     this.glGetObjectParameterivARB = provider.getFunctionAddress("glGetObjectParameterivARB");
/* 5510 */     this.glGetInfoLogARB = provider.getFunctionAddress("glGetInfoLogARB");
/* 5511 */     this.glGetAttachedObjectsARB = provider.getFunctionAddress("glGetAttachedObjectsARB");
/* 5512 */     this.glGetUniformLocationARB = provider.getFunctionAddress("glGetUniformLocationARB");
/* 5513 */     this.glGetActiveUniformARB = provider.getFunctionAddress("glGetActiveUniformARB");
/* 5514 */     this.glGetUniformfvARB = provider.getFunctionAddress("glGetUniformfvARB");
/* 5515 */     this.glGetUniformivARB = provider.getFunctionAddress("glGetUniformivARB");
/* 5516 */     this.glGetShaderSourceARB = provider.getFunctionAddress("glGetShaderSourceARB");
/* 5517 */     this.glNamedStringARB = provider.getFunctionAddress("glNamedStringARB");
/* 5518 */     this.glDeleteNamedStringARB = provider.getFunctionAddress("glDeleteNamedStringARB");
/* 5519 */     this.glCompileShaderIncludeARB = provider.getFunctionAddress("glCompileShaderIncludeARB");
/* 5520 */     this.glIsNamedStringARB = provider.getFunctionAddress("glIsNamedStringARB");
/* 5521 */     this.glGetNamedStringARB = provider.getFunctionAddress("glGetNamedStringARB");
/* 5522 */     this.glGetNamedStringivARB = provider.getFunctionAddress("glGetNamedStringivARB");
/* 5523 */     this.glBufferPageCommitmentARB = provider.getFunctionAddress("glBufferPageCommitmentARB");
/* 5524 */     this.glNamedBufferPageCommitmentEXT = provider.getFunctionAddress("glNamedBufferPageCommitmentEXT");
/* 5525 */     this.glNamedBufferPageCommitmentARB = provider.getFunctionAddress("glNamedBufferPageCommitmentARB");
/* 5526 */     this.glTexPageCommitmentARB = provider.getFunctionAddress("glTexPageCommitmentARB");
/* 5527 */     this.glTexturePageCommitmentEXT = provider.getFunctionAddress("glTexturePageCommitmentEXT");
/* 5528 */     this.glTexBufferARB = provider.getFunctionAddress("glTexBufferARB");
/* 5529 */     this.glTextureBufferRangeEXT = provider.getFunctionAddress("glTextureBufferRangeEXT");
/* 5530 */     this.glCompressedTexImage3DARB = provider.getFunctionAddress("glCompressedTexImage3DARB");
/* 5531 */     this.glCompressedTexImage2DARB = provider.getFunctionAddress("glCompressedTexImage2DARB");
/* 5532 */     this.glCompressedTexImage1DARB = provider.getFunctionAddress("glCompressedTexImage1DARB");
/* 5533 */     this.glCompressedTexSubImage3DARB = provider.getFunctionAddress("glCompressedTexSubImage3DARB");
/* 5534 */     this.glCompressedTexSubImage2DARB = provider.getFunctionAddress("glCompressedTexSubImage2DARB");
/* 5535 */     this.glCompressedTexSubImage1DARB = provider.getFunctionAddress("glCompressedTexSubImage1DARB");
/* 5536 */     this.glGetCompressedTexImageARB = provider.getFunctionAddress("glGetCompressedTexImageARB");
/* 5537 */     this.glTextureStorage1DEXT = provider.getFunctionAddress("glTextureStorage1DEXT");
/* 5538 */     this.glTextureStorage2DEXT = provider.getFunctionAddress("glTextureStorage2DEXT");
/* 5539 */     this.glTextureStorage3DEXT = provider.getFunctionAddress("glTextureStorage3DEXT");
/* 5540 */     this.glTextureStorage2DMultisampleEXT = provider.getFunctionAddress("glTextureStorage2DMultisampleEXT");
/* 5541 */     this.glTextureStorage3DMultisampleEXT = provider.getFunctionAddress("glTextureStorage3DMultisampleEXT");
/* 5542 */     this.glLoadTransposeMatrixfARB = provider.getFunctionAddress("glLoadTransposeMatrixfARB");
/* 5543 */     this.glLoadTransposeMatrixdARB = provider.getFunctionAddress("glLoadTransposeMatrixdARB");
/* 5544 */     this.glMultTransposeMatrixfARB = provider.getFunctionAddress("glMultTransposeMatrixfARB");
/* 5545 */     this.glMultTransposeMatrixdARB = provider.getFunctionAddress("glMultTransposeMatrixdARB");
/* 5546 */     this.glVertexArrayVertexAttribLOffsetEXT = provider.getFunctionAddress("glVertexArrayVertexAttribLOffsetEXT");
/* 5547 */     this.glVertexArrayBindVertexBufferEXT = provider.getFunctionAddress("glVertexArrayBindVertexBufferEXT");
/* 5548 */     this.glVertexArrayVertexAttribFormatEXT = provider.getFunctionAddress("glVertexArrayVertexAttribFormatEXT");
/* 5549 */     this.glVertexArrayVertexAttribIFormatEXT = provider.getFunctionAddress("glVertexArrayVertexAttribIFormatEXT");
/* 5550 */     this.glVertexArrayVertexAttribLFormatEXT = provider.getFunctionAddress("glVertexArrayVertexAttribLFormatEXT");
/* 5551 */     this.glVertexArrayVertexAttribBindingEXT = provider.getFunctionAddress("glVertexArrayVertexAttribBindingEXT");
/* 5552 */     this.glVertexArrayVertexBindingDivisorEXT = provider.getFunctionAddress("glVertexArrayVertexBindingDivisorEXT");
/* 5553 */     this.glWeightfvARB = provider.getFunctionAddress("glWeightfvARB");
/* 5554 */     this.glWeightbvARB = provider.getFunctionAddress("glWeightbvARB");
/* 5555 */     this.glWeightubvARB = provider.getFunctionAddress("glWeightubvARB");
/* 5556 */     this.glWeightsvARB = provider.getFunctionAddress("glWeightsvARB");
/* 5557 */     this.glWeightusvARB = provider.getFunctionAddress("glWeightusvARB");
/* 5558 */     this.glWeightivARB = provider.getFunctionAddress("glWeightivARB");
/* 5559 */     this.glWeightuivARB = provider.getFunctionAddress("glWeightuivARB");
/* 5560 */     this.glWeightdvARB = provider.getFunctionAddress("glWeightdvARB");
/* 5561 */     this.glWeightPointerARB = provider.getFunctionAddress("glWeightPointerARB");
/* 5562 */     this.glVertexBlendARB = provider.getFunctionAddress("glVertexBlendARB");
/* 5563 */     this.glBindBufferARB = provider.getFunctionAddress("glBindBufferARB");
/* 5564 */     this.glDeleteBuffersARB = provider.getFunctionAddress("glDeleteBuffersARB");
/* 5565 */     this.glGenBuffersARB = provider.getFunctionAddress("glGenBuffersARB");
/* 5566 */     this.glIsBufferARB = provider.getFunctionAddress("glIsBufferARB");
/* 5567 */     this.glBufferDataARB = provider.getFunctionAddress("glBufferDataARB");
/* 5568 */     this.glBufferSubDataARB = provider.getFunctionAddress("glBufferSubDataARB");
/* 5569 */     this.glGetBufferSubDataARB = provider.getFunctionAddress("glGetBufferSubDataARB");
/* 5570 */     this.glMapBufferARB = provider.getFunctionAddress("glMapBufferARB");
/* 5571 */     this.glUnmapBufferARB = provider.getFunctionAddress("glUnmapBufferARB");
/* 5572 */     this.glGetBufferParameterivARB = provider.getFunctionAddress("glGetBufferParameterivARB");
/* 5573 */     this.glGetBufferPointervARB = provider.getFunctionAddress("glGetBufferPointervARB");
/* 5574 */     this.glProgramStringARB = provider.getFunctionAddress("glProgramStringARB");
/* 5575 */     this.glBindProgramARB = provider.getFunctionAddress("glBindProgramARB");
/* 5576 */     this.glDeleteProgramsARB = provider.getFunctionAddress("glDeleteProgramsARB");
/* 5577 */     this.glGenProgramsARB = provider.getFunctionAddress("glGenProgramsARB");
/* 5578 */     this.glProgramEnvParameter4dARB = provider.getFunctionAddress("glProgramEnvParameter4dARB");
/* 5579 */     this.glProgramEnvParameter4dvARB = provider.getFunctionAddress("glProgramEnvParameter4dvARB");
/* 5580 */     this.glProgramEnvParameter4fARB = provider.getFunctionAddress("glProgramEnvParameter4fARB");
/* 5581 */     this.glProgramEnvParameter4fvARB = provider.getFunctionAddress("glProgramEnvParameter4fvARB");
/* 5582 */     this.glProgramLocalParameter4dARB = provider.getFunctionAddress("glProgramLocalParameter4dARB");
/* 5583 */     this.glProgramLocalParameter4dvARB = provider.getFunctionAddress("glProgramLocalParameter4dvARB");
/* 5584 */     this.glProgramLocalParameter4fARB = provider.getFunctionAddress("glProgramLocalParameter4fARB");
/* 5585 */     this.glProgramLocalParameter4fvARB = provider.getFunctionAddress("glProgramLocalParameter4fvARB");
/* 5586 */     this.glGetProgramEnvParameterfvARB = provider.getFunctionAddress("glGetProgramEnvParameterfvARB");
/* 5587 */     this.glGetProgramEnvParameterdvARB = provider.getFunctionAddress("glGetProgramEnvParameterdvARB");
/* 5588 */     this.glGetProgramLocalParameterfvARB = provider.getFunctionAddress("glGetProgramLocalParameterfvARB");
/* 5589 */     this.glGetProgramLocalParameterdvARB = provider.getFunctionAddress("glGetProgramLocalParameterdvARB");
/* 5590 */     this.glGetProgramivARB = provider.getFunctionAddress("glGetProgramivARB");
/* 5591 */     this.glGetProgramStringARB = provider.getFunctionAddress("glGetProgramStringARB");
/* 5592 */     this.glIsProgramARB = provider.getFunctionAddress("glIsProgramARB");
/* 5593 */     this.glVertexAttrib1fARB = provider.getFunctionAddress("glVertexAttrib1fARB");
/* 5594 */     this.glVertexAttrib1sARB = provider.getFunctionAddress("glVertexAttrib1sARB");
/* 5595 */     this.glVertexAttrib1dARB = provider.getFunctionAddress("glVertexAttrib1dARB");
/* 5596 */     this.glVertexAttrib2fARB = provider.getFunctionAddress("glVertexAttrib2fARB");
/* 5597 */     this.glVertexAttrib2sARB = provider.getFunctionAddress("glVertexAttrib2sARB");
/* 5598 */     this.glVertexAttrib2dARB = provider.getFunctionAddress("glVertexAttrib2dARB");
/* 5599 */     this.glVertexAttrib3fARB = provider.getFunctionAddress("glVertexAttrib3fARB");
/* 5600 */     this.glVertexAttrib3sARB = provider.getFunctionAddress("glVertexAttrib3sARB");
/* 5601 */     this.glVertexAttrib3dARB = provider.getFunctionAddress("glVertexAttrib3dARB");
/* 5602 */     this.glVertexAttrib4fARB = provider.getFunctionAddress("glVertexAttrib4fARB");
/* 5603 */     this.glVertexAttrib4sARB = provider.getFunctionAddress("glVertexAttrib4sARB");
/* 5604 */     this.glVertexAttrib4dARB = provider.getFunctionAddress("glVertexAttrib4dARB");
/* 5605 */     this.glVertexAttrib4NubARB = provider.getFunctionAddress("glVertexAttrib4NubARB");
/* 5606 */     this.glVertexAttrib1fvARB = provider.getFunctionAddress("glVertexAttrib1fvARB");
/* 5607 */     this.glVertexAttrib1svARB = provider.getFunctionAddress("glVertexAttrib1svARB");
/* 5608 */     this.glVertexAttrib1dvARB = provider.getFunctionAddress("glVertexAttrib1dvARB");
/* 5609 */     this.glVertexAttrib2fvARB = provider.getFunctionAddress("glVertexAttrib2fvARB");
/* 5610 */     this.glVertexAttrib2svARB = provider.getFunctionAddress("glVertexAttrib2svARB");
/* 5611 */     this.glVertexAttrib2dvARB = provider.getFunctionAddress("glVertexAttrib2dvARB");
/* 5612 */     this.glVertexAttrib3fvARB = provider.getFunctionAddress("glVertexAttrib3fvARB");
/* 5613 */     this.glVertexAttrib3svARB = provider.getFunctionAddress("glVertexAttrib3svARB");
/* 5614 */     this.glVertexAttrib3dvARB = provider.getFunctionAddress("glVertexAttrib3dvARB");
/* 5615 */     this.glVertexAttrib4fvARB = provider.getFunctionAddress("glVertexAttrib4fvARB");
/* 5616 */     this.glVertexAttrib4svARB = provider.getFunctionAddress("glVertexAttrib4svARB");
/* 5617 */     this.glVertexAttrib4dvARB = provider.getFunctionAddress("glVertexAttrib4dvARB");
/* 5618 */     this.glVertexAttrib4ivARB = provider.getFunctionAddress("glVertexAttrib4ivARB");
/* 5619 */     this.glVertexAttrib4bvARB = provider.getFunctionAddress("glVertexAttrib4bvARB");
/* 5620 */     this.glVertexAttrib4ubvARB = provider.getFunctionAddress("glVertexAttrib4ubvARB");
/* 5621 */     this.glVertexAttrib4usvARB = provider.getFunctionAddress("glVertexAttrib4usvARB");
/* 5622 */     this.glVertexAttrib4uivARB = provider.getFunctionAddress("glVertexAttrib4uivARB");
/* 5623 */     this.glVertexAttrib4NbvARB = provider.getFunctionAddress("glVertexAttrib4NbvARB");
/* 5624 */     this.glVertexAttrib4NsvARB = provider.getFunctionAddress("glVertexAttrib4NsvARB");
/* 5625 */     this.glVertexAttrib4NivARB = provider.getFunctionAddress("glVertexAttrib4NivARB");
/* 5626 */     this.glVertexAttrib4NubvARB = provider.getFunctionAddress("glVertexAttrib4NubvARB");
/* 5627 */     this.glVertexAttrib4NusvARB = provider.getFunctionAddress("glVertexAttrib4NusvARB");
/* 5628 */     this.glVertexAttrib4NuivARB = provider.getFunctionAddress("glVertexAttrib4NuivARB");
/* 5629 */     this.glVertexAttribPointerARB = provider.getFunctionAddress("glVertexAttribPointerARB");
/* 5630 */     this.glEnableVertexAttribArrayARB = provider.getFunctionAddress("glEnableVertexAttribArrayARB");
/* 5631 */     this.glDisableVertexAttribArrayARB = provider.getFunctionAddress("glDisableVertexAttribArrayARB");
/* 5632 */     this.glBindAttribLocationARB = provider.getFunctionAddress("glBindAttribLocationARB");
/* 5633 */     this.glGetActiveAttribARB = provider.getFunctionAddress("glGetActiveAttribARB");
/* 5634 */     this.glGetAttribLocationARB = provider.getFunctionAddress("glGetAttribLocationARB");
/* 5635 */     this.glGetVertexAttribivARB = provider.getFunctionAddress("glGetVertexAttribivARB");
/* 5636 */     this.glGetVertexAttribfvARB = provider.getFunctionAddress("glGetVertexAttribfvARB");
/* 5637 */     this.glGetVertexAttribdvARB = provider.getFunctionAddress("glGetVertexAttribdvARB");
/* 5638 */     this.glGetVertexAttribPointervARB = provider.getFunctionAddress("glGetVertexAttribPointervARB");
/* 5639 */     this.glWindowPos2iARB = provider.getFunctionAddress("glWindowPos2iARB");
/* 5640 */     this.glWindowPos2sARB = provider.getFunctionAddress("glWindowPos2sARB");
/* 5641 */     this.glWindowPos2fARB = provider.getFunctionAddress("glWindowPos2fARB");
/* 5642 */     this.glWindowPos2dARB = provider.getFunctionAddress("glWindowPos2dARB");
/* 5643 */     this.glWindowPos2ivARB = provider.getFunctionAddress("glWindowPos2ivARB");
/* 5644 */     this.glWindowPos2svARB = provider.getFunctionAddress("glWindowPos2svARB");
/* 5645 */     this.glWindowPos2fvARB = provider.getFunctionAddress("glWindowPos2fvARB");
/* 5646 */     this.glWindowPos2dvARB = provider.getFunctionAddress("glWindowPos2dvARB");
/* 5647 */     this.glWindowPos3iARB = provider.getFunctionAddress("glWindowPos3iARB");
/* 5648 */     this.glWindowPos3sARB = provider.getFunctionAddress("glWindowPos3sARB");
/* 5649 */     this.glWindowPos3fARB = provider.getFunctionAddress("glWindowPos3fARB");
/* 5650 */     this.glWindowPos3dARB = provider.getFunctionAddress("glWindowPos3dARB");
/* 5651 */     this.glWindowPos3ivARB = provider.getFunctionAddress("glWindowPos3ivARB");
/* 5652 */     this.glWindowPos3svARB = provider.getFunctionAddress("glWindowPos3svARB");
/* 5653 */     this.glWindowPos3fvARB = provider.getFunctionAddress("glWindowPos3fvARB");
/* 5654 */     this.glWindowPos3dvARB = provider.getFunctionAddress("glWindowPos3dvARB");
/* 5655 */     this.glUniformBufferEXT = provider.getFunctionAddress("glUniformBufferEXT");
/* 5656 */     this.glGetUniformBufferSizeEXT = provider.getFunctionAddress("glGetUniformBufferSizeEXT");
/* 5657 */     this.glGetUniformOffsetEXT = provider.getFunctionAddress("glGetUniformOffsetEXT");
/* 5658 */     this.glBlendColorEXT = provider.getFunctionAddress("glBlendColorEXT");
/* 5659 */     this.glBlendEquationSeparateEXT = provider.getFunctionAddress("glBlendEquationSeparateEXT");
/* 5660 */     this.glBlendFuncSeparateEXT = provider.getFunctionAddress("glBlendFuncSeparateEXT");
/* 5661 */     this.glBlendEquationEXT = provider.getFunctionAddress("glBlendEquationEXT");
/* 5662 */     this.glLockArraysEXT = provider.getFunctionAddress("glLockArraysEXT");
/* 5663 */     this.glUnlockArraysEXT = provider.getFunctionAddress("glUnlockArraysEXT");
/* 5664 */     this.glLabelObjectEXT = provider.getFunctionAddress("glLabelObjectEXT");
/* 5665 */     this.glGetObjectLabelEXT = provider.getFunctionAddress("glGetObjectLabelEXT");
/* 5666 */     this.glInsertEventMarkerEXT = provider.getFunctionAddress("glInsertEventMarkerEXT");
/* 5667 */     this.glPushGroupMarkerEXT = provider.getFunctionAddress("glPushGroupMarkerEXT");
/* 5668 */     this.glPopGroupMarkerEXT = provider.getFunctionAddress("glPopGroupMarkerEXT");
/* 5669 */     this.glDepthBoundsEXT = provider.getFunctionAddress("glDepthBoundsEXT");
/* 5670 */     this.glClientAttribDefaultEXT = provider.getFunctionAddress("glClientAttribDefaultEXT");
/* 5671 */     this.glPushClientAttribDefaultEXT = provider.getFunctionAddress("glPushClientAttribDefaultEXT");
/* 5672 */     this.glMatrixLoadfEXT = provider.getFunctionAddress("glMatrixLoadfEXT");
/* 5673 */     this.glMatrixLoaddEXT = provider.getFunctionAddress("glMatrixLoaddEXT");
/* 5674 */     this.glMatrixMultfEXT = provider.getFunctionAddress("glMatrixMultfEXT");
/* 5675 */     this.glMatrixMultdEXT = provider.getFunctionAddress("glMatrixMultdEXT");
/* 5676 */     this.glMatrixLoadIdentityEXT = provider.getFunctionAddress("glMatrixLoadIdentityEXT");
/* 5677 */     this.glMatrixRotatefEXT = provider.getFunctionAddress("glMatrixRotatefEXT");
/* 5678 */     this.glMatrixRotatedEXT = provider.getFunctionAddress("glMatrixRotatedEXT");
/* 5679 */     this.glMatrixScalefEXT = provider.getFunctionAddress("glMatrixScalefEXT");
/* 5680 */     this.glMatrixScaledEXT = provider.getFunctionAddress("glMatrixScaledEXT");
/* 5681 */     this.glMatrixTranslatefEXT = provider.getFunctionAddress("glMatrixTranslatefEXT");
/* 5682 */     this.glMatrixTranslatedEXT = provider.getFunctionAddress("glMatrixTranslatedEXT");
/* 5683 */     this.glMatrixOrthoEXT = provider.getFunctionAddress("glMatrixOrthoEXT");
/* 5684 */     this.glMatrixFrustumEXT = provider.getFunctionAddress("glMatrixFrustumEXT");
/* 5685 */     this.glMatrixPushEXT = provider.getFunctionAddress("glMatrixPushEXT");
/* 5686 */     this.glMatrixPopEXT = provider.getFunctionAddress("glMatrixPopEXT");
/* 5687 */     this.glTextureParameteriEXT = provider.getFunctionAddress("glTextureParameteriEXT");
/* 5688 */     this.glTextureParameterivEXT = provider.getFunctionAddress("glTextureParameterivEXT");
/* 5689 */     this.glTextureParameterfEXT = provider.getFunctionAddress("glTextureParameterfEXT");
/* 5690 */     this.glTextureParameterfvEXT = provider.getFunctionAddress("glTextureParameterfvEXT");
/* 5691 */     this.glTextureImage1DEXT = provider.getFunctionAddress("glTextureImage1DEXT");
/* 5692 */     this.glTextureImage2DEXT = provider.getFunctionAddress("glTextureImage2DEXT");
/* 5693 */     this.glTextureSubImage1DEXT = provider.getFunctionAddress("glTextureSubImage1DEXT");
/* 5694 */     this.glTextureSubImage2DEXT = provider.getFunctionAddress("glTextureSubImage2DEXT");
/* 5695 */     this.glCopyTextureImage1DEXT = provider.getFunctionAddress("glCopyTextureImage1DEXT");
/* 5696 */     this.glCopyTextureImage2DEXT = provider.getFunctionAddress("glCopyTextureImage2DEXT");
/* 5697 */     this.glCopyTextureSubImage1DEXT = provider.getFunctionAddress("glCopyTextureSubImage1DEXT");
/* 5698 */     this.glCopyTextureSubImage2DEXT = provider.getFunctionAddress("glCopyTextureSubImage2DEXT");
/* 5699 */     this.glGetTextureImageEXT = provider.getFunctionAddress("glGetTextureImageEXT");
/* 5700 */     this.glGetTextureParameterfvEXT = provider.getFunctionAddress("glGetTextureParameterfvEXT");
/* 5701 */     this.glGetTextureParameterivEXT = provider.getFunctionAddress("glGetTextureParameterivEXT");
/* 5702 */     this.glGetTextureLevelParameterfvEXT = provider.getFunctionAddress("glGetTextureLevelParameterfvEXT");
/* 5703 */     this.glGetTextureLevelParameterivEXT = provider.getFunctionAddress("glGetTextureLevelParameterivEXT");
/* 5704 */     this.glTextureImage3DEXT = provider.getFunctionAddress("glTextureImage3DEXT");
/* 5705 */     this.glTextureSubImage3DEXT = provider.getFunctionAddress("glTextureSubImage3DEXT");
/* 5706 */     this.glCopyTextureSubImage3DEXT = provider.getFunctionAddress("glCopyTextureSubImage3DEXT");
/* 5707 */     this.glBindMultiTextureEXT = provider.getFunctionAddress("glBindMultiTextureEXT");
/* 5708 */     this.glMultiTexCoordPointerEXT = provider.getFunctionAddress("glMultiTexCoordPointerEXT");
/* 5709 */     this.glMultiTexEnvfEXT = provider.getFunctionAddress("glMultiTexEnvfEXT");
/* 5710 */     this.glMultiTexEnvfvEXT = provider.getFunctionAddress("glMultiTexEnvfvEXT");
/* 5711 */     this.glMultiTexEnviEXT = provider.getFunctionAddress("glMultiTexEnviEXT");
/* 5712 */     this.glMultiTexEnvivEXT = provider.getFunctionAddress("glMultiTexEnvivEXT");
/* 5713 */     this.glMultiTexGendEXT = provider.getFunctionAddress("glMultiTexGendEXT");
/* 5714 */     this.glMultiTexGendvEXT = provider.getFunctionAddress("glMultiTexGendvEXT");
/* 5715 */     this.glMultiTexGenfEXT = provider.getFunctionAddress("glMultiTexGenfEXT");
/* 5716 */     this.glMultiTexGenfvEXT = provider.getFunctionAddress("glMultiTexGenfvEXT");
/* 5717 */     this.glMultiTexGeniEXT = provider.getFunctionAddress("glMultiTexGeniEXT");
/* 5718 */     this.glMultiTexGenivEXT = provider.getFunctionAddress("glMultiTexGenivEXT");
/* 5719 */     this.glGetMultiTexEnvfvEXT = provider.getFunctionAddress("glGetMultiTexEnvfvEXT");
/* 5720 */     this.glGetMultiTexEnvivEXT = provider.getFunctionAddress("glGetMultiTexEnvivEXT");
/* 5721 */     this.glGetMultiTexGendvEXT = provider.getFunctionAddress("glGetMultiTexGendvEXT");
/* 5722 */     this.glGetMultiTexGenfvEXT = provider.getFunctionAddress("glGetMultiTexGenfvEXT");
/* 5723 */     this.glGetMultiTexGenivEXT = provider.getFunctionAddress("glGetMultiTexGenivEXT");
/* 5724 */     this.glMultiTexParameteriEXT = provider.getFunctionAddress("glMultiTexParameteriEXT");
/* 5725 */     this.glMultiTexParameterivEXT = provider.getFunctionAddress("glMultiTexParameterivEXT");
/* 5726 */     this.glMultiTexParameterfEXT = provider.getFunctionAddress("glMultiTexParameterfEXT");
/* 5727 */     this.glMultiTexParameterfvEXT = provider.getFunctionAddress("glMultiTexParameterfvEXT");
/* 5728 */     this.glMultiTexImage1DEXT = provider.getFunctionAddress("glMultiTexImage1DEXT");
/* 5729 */     this.glMultiTexImage2DEXT = provider.getFunctionAddress("glMultiTexImage2DEXT");
/* 5730 */     this.glMultiTexSubImage1DEXT = provider.getFunctionAddress("glMultiTexSubImage1DEXT");
/* 5731 */     this.glMultiTexSubImage2DEXT = provider.getFunctionAddress("glMultiTexSubImage2DEXT");
/* 5732 */     this.glCopyMultiTexImage1DEXT = provider.getFunctionAddress("glCopyMultiTexImage1DEXT");
/* 5733 */     this.glCopyMultiTexImage2DEXT = provider.getFunctionAddress("glCopyMultiTexImage2DEXT");
/* 5734 */     this.glCopyMultiTexSubImage1DEXT = provider.getFunctionAddress("glCopyMultiTexSubImage1DEXT");
/* 5735 */     this.glCopyMultiTexSubImage2DEXT = provider.getFunctionAddress("glCopyMultiTexSubImage2DEXT");
/* 5736 */     this.glGetMultiTexImageEXT = provider.getFunctionAddress("glGetMultiTexImageEXT");
/* 5737 */     this.glGetMultiTexParameterfvEXT = provider.getFunctionAddress("glGetMultiTexParameterfvEXT");
/* 5738 */     this.glGetMultiTexParameterivEXT = provider.getFunctionAddress("glGetMultiTexParameterivEXT");
/* 5739 */     this.glGetMultiTexLevelParameterfvEXT = provider.getFunctionAddress("glGetMultiTexLevelParameterfvEXT");
/* 5740 */     this.glGetMultiTexLevelParameterivEXT = provider.getFunctionAddress("glGetMultiTexLevelParameterivEXT");
/* 5741 */     this.glMultiTexImage3DEXT = provider.getFunctionAddress("glMultiTexImage3DEXT");
/* 5742 */     this.glMultiTexSubImage3DEXT = provider.getFunctionAddress("glMultiTexSubImage3DEXT");
/* 5743 */     this.glCopyMultiTexSubImage3DEXT = provider.getFunctionAddress("glCopyMultiTexSubImage3DEXT");
/* 5744 */     this.glEnableClientStateIndexedEXT = provider.getFunctionAddress("glEnableClientStateIndexedEXT");
/* 5745 */     this.glDisableClientStateIndexedEXT = provider.getFunctionAddress("glDisableClientStateIndexedEXT");
/* 5746 */     this.glEnableClientStateiEXT = provider.getFunctionAddress("glEnableClientStateiEXT");
/* 5747 */     this.glDisableClientStateiEXT = provider.getFunctionAddress("glDisableClientStateiEXT");
/* 5748 */     this.glGetFloatIndexedvEXT = provider.getFunctionAddress("glGetFloatIndexedvEXT");
/* 5749 */     this.glGetDoubleIndexedvEXT = provider.getFunctionAddress("glGetDoubleIndexedvEXT");
/* 5750 */     this.glGetPointerIndexedvEXT = provider.getFunctionAddress("glGetPointerIndexedvEXT");
/* 5751 */     this.glGetFloati_vEXT = provider.getFunctionAddress("glGetFloati_vEXT");
/* 5752 */     this.glGetDoublei_vEXT = provider.getFunctionAddress("glGetDoublei_vEXT");
/* 5753 */     this.glGetPointeri_vEXT = provider.getFunctionAddress("glGetPointeri_vEXT");
/* 5754 */     this.glNamedProgramStringEXT = provider.getFunctionAddress("glNamedProgramStringEXT");
/* 5755 */     this.glNamedProgramLocalParameter4dEXT = provider.getFunctionAddress("glNamedProgramLocalParameter4dEXT");
/* 5756 */     this.glNamedProgramLocalParameter4dvEXT = provider.getFunctionAddress("glNamedProgramLocalParameter4dvEXT");
/* 5757 */     this.glNamedProgramLocalParameter4fEXT = provider.getFunctionAddress("glNamedProgramLocalParameter4fEXT");
/* 5758 */     this.glNamedProgramLocalParameter4fvEXT = provider.getFunctionAddress("glNamedProgramLocalParameter4fvEXT");
/* 5759 */     this.glGetNamedProgramLocalParameterdvEXT = provider.getFunctionAddress("glGetNamedProgramLocalParameterdvEXT");
/* 5760 */     this.glGetNamedProgramLocalParameterfvEXT = provider.getFunctionAddress("glGetNamedProgramLocalParameterfvEXT");
/* 5761 */     this.glGetNamedProgramivEXT = provider.getFunctionAddress("glGetNamedProgramivEXT");
/* 5762 */     this.glGetNamedProgramStringEXT = provider.getFunctionAddress("glGetNamedProgramStringEXT");
/* 5763 */     this.glCompressedTextureImage3DEXT = provider.getFunctionAddress("glCompressedTextureImage3DEXT");
/* 5764 */     this.glCompressedTextureImage2DEXT = provider.getFunctionAddress("glCompressedTextureImage2DEXT");
/* 5765 */     this.glCompressedTextureImage1DEXT = provider.getFunctionAddress("glCompressedTextureImage1DEXT");
/* 5766 */     this.glCompressedTextureSubImage3DEXT = provider.getFunctionAddress("glCompressedTextureSubImage3DEXT");
/* 5767 */     this.glCompressedTextureSubImage2DEXT = provider.getFunctionAddress("glCompressedTextureSubImage2DEXT");
/* 5768 */     this.glCompressedTextureSubImage1DEXT = provider.getFunctionAddress("glCompressedTextureSubImage1DEXT");
/* 5769 */     this.glGetCompressedTextureImageEXT = provider.getFunctionAddress("glGetCompressedTextureImageEXT");
/* 5770 */     this.glCompressedMultiTexImage3DEXT = provider.getFunctionAddress("glCompressedMultiTexImage3DEXT");
/* 5771 */     this.glCompressedMultiTexImage2DEXT = provider.getFunctionAddress("glCompressedMultiTexImage2DEXT");
/* 5772 */     this.glCompressedMultiTexImage1DEXT = provider.getFunctionAddress("glCompressedMultiTexImage1DEXT");
/* 5773 */     this.glCompressedMultiTexSubImage3DEXT = provider.getFunctionAddress("glCompressedMultiTexSubImage3DEXT");
/* 5774 */     this.glCompressedMultiTexSubImage2DEXT = provider.getFunctionAddress("glCompressedMultiTexSubImage2DEXT");
/* 5775 */     this.glCompressedMultiTexSubImage1DEXT = provider.getFunctionAddress("glCompressedMultiTexSubImage1DEXT");
/* 5776 */     this.glGetCompressedMultiTexImageEXT = provider.getFunctionAddress("glGetCompressedMultiTexImageEXT");
/* 5777 */     this.glMatrixLoadTransposefEXT = provider.getFunctionAddress("glMatrixLoadTransposefEXT");
/* 5778 */     this.glMatrixLoadTransposedEXT = provider.getFunctionAddress("glMatrixLoadTransposedEXT");
/* 5779 */     this.glMatrixMultTransposefEXT = provider.getFunctionAddress("glMatrixMultTransposefEXT");
/* 5780 */     this.glMatrixMultTransposedEXT = provider.getFunctionAddress("glMatrixMultTransposedEXT");
/* 5781 */     this.glNamedBufferDataEXT = provider.getFunctionAddress("glNamedBufferDataEXT");
/* 5782 */     this.glNamedBufferSubDataEXT = provider.getFunctionAddress("glNamedBufferSubDataEXT");
/* 5783 */     this.glMapNamedBufferEXT = provider.getFunctionAddress("glMapNamedBufferEXT");
/* 5784 */     this.glUnmapNamedBufferEXT = provider.getFunctionAddress("glUnmapNamedBufferEXT");
/* 5785 */     this.glGetNamedBufferParameterivEXT = provider.getFunctionAddress("glGetNamedBufferParameterivEXT");
/* 5786 */     this.glGetNamedBufferSubDataEXT = provider.getFunctionAddress("glGetNamedBufferSubDataEXT");
/* 5787 */     this.glProgramUniform1fEXT = provider.getFunctionAddress("glProgramUniform1fEXT");
/* 5788 */     this.glProgramUniform2fEXT = provider.getFunctionAddress("glProgramUniform2fEXT");
/* 5789 */     this.glProgramUniform3fEXT = provider.getFunctionAddress("glProgramUniform3fEXT");
/* 5790 */     this.glProgramUniform4fEXT = provider.getFunctionAddress("glProgramUniform4fEXT");
/* 5791 */     this.glProgramUniform1iEXT = provider.getFunctionAddress("glProgramUniform1iEXT");
/* 5792 */     this.glProgramUniform2iEXT = provider.getFunctionAddress("glProgramUniform2iEXT");
/* 5793 */     this.glProgramUniform3iEXT = provider.getFunctionAddress("glProgramUniform3iEXT");
/* 5794 */     this.glProgramUniform4iEXT = provider.getFunctionAddress("glProgramUniform4iEXT");
/* 5795 */     this.glProgramUniform1fvEXT = provider.getFunctionAddress("glProgramUniform1fvEXT");
/* 5796 */     this.glProgramUniform2fvEXT = provider.getFunctionAddress("glProgramUniform2fvEXT");
/* 5797 */     this.glProgramUniform3fvEXT = provider.getFunctionAddress("glProgramUniform3fvEXT");
/* 5798 */     this.glProgramUniform4fvEXT = provider.getFunctionAddress("glProgramUniform4fvEXT");
/* 5799 */     this.glProgramUniform1ivEXT = provider.getFunctionAddress("glProgramUniform1ivEXT");
/* 5800 */     this.glProgramUniform2ivEXT = provider.getFunctionAddress("glProgramUniform2ivEXT");
/* 5801 */     this.glProgramUniform3ivEXT = provider.getFunctionAddress("glProgramUniform3ivEXT");
/* 5802 */     this.glProgramUniform4ivEXT = provider.getFunctionAddress("glProgramUniform4ivEXT");
/* 5803 */     this.glProgramUniformMatrix2fvEXT = provider.getFunctionAddress("glProgramUniformMatrix2fvEXT");
/* 5804 */     this.glProgramUniformMatrix3fvEXT = provider.getFunctionAddress("glProgramUniformMatrix3fvEXT");
/* 5805 */     this.glProgramUniformMatrix4fvEXT = provider.getFunctionAddress("glProgramUniformMatrix4fvEXT");
/* 5806 */     this.glProgramUniformMatrix2x3fvEXT = provider.getFunctionAddress("glProgramUniformMatrix2x3fvEXT");
/* 5807 */     this.glProgramUniformMatrix3x2fvEXT = provider.getFunctionAddress("glProgramUniformMatrix3x2fvEXT");
/* 5808 */     this.glProgramUniformMatrix2x4fvEXT = provider.getFunctionAddress("glProgramUniformMatrix2x4fvEXT");
/* 5809 */     this.glProgramUniformMatrix4x2fvEXT = provider.getFunctionAddress("glProgramUniformMatrix4x2fvEXT");
/* 5810 */     this.glProgramUniformMatrix3x4fvEXT = provider.getFunctionAddress("glProgramUniformMatrix3x4fvEXT");
/* 5811 */     this.glProgramUniformMatrix4x3fvEXT = provider.getFunctionAddress("glProgramUniformMatrix4x3fvEXT");
/* 5812 */     this.glTextureBufferEXT = provider.getFunctionAddress("glTextureBufferEXT");
/* 5813 */     this.glMultiTexBufferEXT = provider.getFunctionAddress("glMultiTexBufferEXT");
/* 5814 */     this.glTextureParameterIivEXT = provider.getFunctionAddress("glTextureParameterIivEXT");
/* 5815 */     this.glTextureParameterIuivEXT = provider.getFunctionAddress("glTextureParameterIuivEXT");
/* 5816 */     this.glGetTextureParameterIivEXT = provider.getFunctionAddress("glGetTextureParameterIivEXT");
/* 5817 */     this.glGetTextureParameterIuivEXT = provider.getFunctionAddress("glGetTextureParameterIuivEXT");
/* 5818 */     this.glMultiTexParameterIivEXT = provider.getFunctionAddress("glMultiTexParameterIivEXT");
/* 5819 */     this.glMultiTexParameterIuivEXT = provider.getFunctionAddress("glMultiTexParameterIuivEXT");
/* 5820 */     this.glGetMultiTexParameterIivEXT = provider.getFunctionAddress("glGetMultiTexParameterIivEXT");
/* 5821 */     this.glGetMultiTexParameterIuivEXT = provider.getFunctionAddress("glGetMultiTexParameterIuivEXT");
/* 5822 */     this.glProgramUniform1uiEXT = provider.getFunctionAddress("glProgramUniform1uiEXT");
/* 5823 */     this.glProgramUniform2uiEXT = provider.getFunctionAddress("glProgramUniform2uiEXT");
/* 5824 */     this.glProgramUniform3uiEXT = provider.getFunctionAddress("glProgramUniform3uiEXT");
/* 5825 */     this.glProgramUniform4uiEXT = provider.getFunctionAddress("glProgramUniform4uiEXT");
/* 5826 */     this.glProgramUniform1uivEXT = provider.getFunctionAddress("glProgramUniform1uivEXT");
/* 5827 */     this.glProgramUniform2uivEXT = provider.getFunctionAddress("glProgramUniform2uivEXT");
/* 5828 */     this.glProgramUniform3uivEXT = provider.getFunctionAddress("glProgramUniform3uivEXT");
/* 5829 */     this.glProgramUniform4uivEXT = provider.getFunctionAddress("glProgramUniform4uivEXT");
/* 5830 */     this.glNamedProgramLocalParameters4fvEXT = provider.getFunctionAddress("glNamedProgramLocalParameters4fvEXT");
/* 5831 */     this.glNamedProgramLocalParameterI4iEXT = provider.getFunctionAddress("glNamedProgramLocalParameterI4iEXT");
/* 5832 */     this.glNamedProgramLocalParameterI4ivEXT = provider.getFunctionAddress("glNamedProgramLocalParameterI4ivEXT");
/* 5833 */     this.glNamedProgramLocalParametersI4ivEXT = provider.getFunctionAddress("glNamedProgramLocalParametersI4ivEXT");
/* 5834 */     this.glNamedProgramLocalParameterI4uiEXT = provider.getFunctionAddress("glNamedProgramLocalParameterI4uiEXT");
/* 5835 */     this.glNamedProgramLocalParameterI4uivEXT = provider.getFunctionAddress("glNamedProgramLocalParameterI4uivEXT");
/* 5836 */     this.glNamedProgramLocalParametersI4uivEXT = provider.getFunctionAddress("glNamedProgramLocalParametersI4uivEXT");
/* 5837 */     this.glGetNamedProgramLocalParameterIivEXT = provider.getFunctionAddress("glGetNamedProgramLocalParameterIivEXT");
/* 5838 */     this.glGetNamedProgramLocalParameterIuivEXT = provider.getFunctionAddress("glGetNamedProgramLocalParameterIuivEXT");
/* 5839 */     this.glNamedRenderbufferStorageEXT = provider.getFunctionAddress("glNamedRenderbufferStorageEXT");
/* 5840 */     this.glGetNamedRenderbufferParameterivEXT = provider.getFunctionAddress("glGetNamedRenderbufferParameterivEXT");
/* 5841 */     this.glNamedRenderbufferStorageMultisampleEXT = provider.getFunctionAddress("glNamedRenderbufferStorageMultisampleEXT");
/* 5842 */     this.glNamedRenderbufferStorageMultisampleCoverageEXT = provider.getFunctionAddress("glNamedRenderbufferStorageMultisampleCoverageEXT");
/* 5843 */     this.glCheckNamedFramebufferStatusEXT = provider.getFunctionAddress("glCheckNamedFramebufferStatusEXT");
/* 5844 */     this.glNamedFramebufferTexture1DEXT = provider.getFunctionAddress("glNamedFramebufferTexture1DEXT");
/* 5845 */     this.glNamedFramebufferTexture2DEXT = provider.getFunctionAddress("glNamedFramebufferTexture2DEXT");
/* 5846 */     this.glNamedFramebufferTexture3DEXT = provider.getFunctionAddress("glNamedFramebufferTexture3DEXT");
/* 5847 */     this.glNamedFramebufferRenderbufferEXT = provider.getFunctionAddress("glNamedFramebufferRenderbufferEXT");
/* 5848 */     this.glGetNamedFramebufferAttachmentParameterivEXT = provider.getFunctionAddress("glGetNamedFramebufferAttachmentParameterivEXT");
/* 5849 */     this.glGenerateTextureMipmapEXT = provider.getFunctionAddress("glGenerateTextureMipmapEXT");
/* 5850 */     this.glGenerateMultiTexMipmapEXT = provider.getFunctionAddress("glGenerateMultiTexMipmapEXT");
/* 5851 */     this.glFramebufferDrawBufferEXT = provider.getFunctionAddress("glFramebufferDrawBufferEXT");
/* 5852 */     this.glFramebufferDrawBuffersEXT = provider.getFunctionAddress("glFramebufferDrawBuffersEXT");
/* 5853 */     this.glFramebufferReadBufferEXT = provider.getFunctionAddress("glFramebufferReadBufferEXT");
/* 5854 */     this.glGetFramebufferParameterivEXT = provider.getFunctionAddress("glGetFramebufferParameterivEXT");
/* 5855 */     this.glNamedCopyBufferSubDataEXT = provider.getFunctionAddress("glNamedCopyBufferSubDataEXT");
/* 5856 */     this.glNamedFramebufferTextureEXT = provider.getFunctionAddress("glNamedFramebufferTextureEXT");
/* 5857 */     this.glNamedFramebufferTextureLayerEXT = provider.getFunctionAddress("glNamedFramebufferTextureLayerEXT");
/* 5858 */     this.glNamedFramebufferTextureFaceEXT = provider.getFunctionAddress("glNamedFramebufferTextureFaceEXT");
/* 5859 */     this.glTextureRenderbufferEXT = provider.getFunctionAddress("glTextureRenderbufferEXT");
/* 5860 */     this.glMultiTexRenderbufferEXT = provider.getFunctionAddress("glMultiTexRenderbufferEXT");
/* 5861 */     this.glVertexArrayVertexOffsetEXT = provider.getFunctionAddress("glVertexArrayVertexOffsetEXT");
/* 5862 */     this.glVertexArrayColorOffsetEXT = provider.getFunctionAddress("glVertexArrayColorOffsetEXT");
/* 5863 */     this.glVertexArrayEdgeFlagOffsetEXT = provider.getFunctionAddress("glVertexArrayEdgeFlagOffsetEXT");
/* 5864 */     this.glVertexArrayIndexOffsetEXT = provider.getFunctionAddress("glVertexArrayIndexOffsetEXT");
/* 5865 */     this.glVertexArrayNormalOffsetEXT = provider.getFunctionAddress("glVertexArrayNormalOffsetEXT");
/* 5866 */     this.glVertexArrayTexCoordOffsetEXT = provider.getFunctionAddress("glVertexArrayTexCoordOffsetEXT");
/* 5867 */     this.glVertexArrayMultiTexCoordOffsetEXT = provider.getFunctionAddress("glVertexArrayMultiTexCoordOffsetEXT");
/* 5868 */     this.glVertexArrayFogCoordOffsetEXT = provider.getFunctionAddress("glVertexArrayFogCoordOffsetEXT");
/* 5869 */     this.glVertexArraySecondaryColorOffsetEXT = provider.getFunctionAddress("glVertexArraySecondaryColorOffsetEXT");
/* 5870 */     this.glVertexArrayVertexAttribOffsetEXT = provider.getFunctionAddress("glVertexArrayVertexAttribOffsetEXT");
/* 5871 */     this.glVertexArrayVertexAttribIOffsetEXT = provider.getFunctionAddress("glVertexArrayVertexAttribIOffsetEXT");
/* 5872 */     this.glEnableVertexArrayEXT = provider.getFunctionAddress("glEnableVertexArrayEXT");
/* 5873 */     this.glDisableVertexArrayEXT = provider.getFunctionAddress("glDisableVertexArrayEXT");
/* 5874 */     this.glEnableVertexArrayAttribEXT = provider.getFunctionAddress("glEnableVertexArrayAttribEXT");
/* 5875 */     this.glDisableVertexArrayAttribEXT = provider.getFunctionAddress("glDisableVertexArrayAttribEXT");
/* 5876 */     this.glGetVertexArrayIntegervEXT = provider.getFunctionAddress("glGetVertexArrayIntegervEXT");
/* 5877 */     this.glGetVertexArrayPointervEXT = provider.getFunctionAddress("glGetVertexArrayPointervEXT");
/* 5878 */     this.glGetVertexArrayIntegeri_vEXT = provider.getFunctionAddress("glGetVertexArrayIntegeri_vEXT");
/* 5879 */     this.glGetVertexArrayPointeri_vEXT = provider.getFunctionAddress("glGetVertexArrayPointeri_vEXT");
/* 5880 */     this.glMapNamedBufferRangeEXT = provider.getFunctionAddress("glMapNamedBufferRangeEXT");
/* 5881 */     this.glFlushMappedNamedBufferRangeEXT = provider.getFunctionAddress("glFlushMappedNamedBufferRangeEXT");
/* 5882 */     this.glColorMaskIndexedEXT = provider.getFunctionAddress("glColorMaskIndexedEXT");
/* 5883 */     this.glGetBooleanIndexedvEXT = provider.getFunctionAddress("glGetBooleanIndexedvEXT");
/* 5884 */     this.glGetIntegerIndexedvEXT = provider.getFunctionAddress("glGetIntegerIndexedvEXT");
/* 5885 */     this.glEnableIndexedEXT = provider.getFunctionAddress("glEnableIndexedEXT");
/* 5886 */     this.glDisableIndexedEXT = provider.getFunctionAddress("glDisableIndexedEXT");
/* 5887 */     this.glIsEnabledIndexedEXT = provider.getFunctionAddress("glIsEnabledIndexedEXT");
/* 5888 */     this.glDrawArraysInstancedEXT = provider.getFunctionAddress("glDrawArraysInstancedEXT");
/* 5889 */     this.glDrawElementsInstancedEXT = provider.getFunctionAddress("glDrawElementsInstancedEXT");
/* 5890 */     this.glEGLImageTargetTexStorageEXT = provider.getFunctionAddress("glEGLImageTargetTexStorageEXT");
/* 5891 */     this.glEGLImageTargetTextureStorageEXT = provider.getFunctionAddress("glEGLImageTargetTextureStorageEXT");
/* 5892 */     this.glBufferStorageExternalEXT = provider.getFunctionAddress("glBufferStorageExternalEXT");
/* 5893 */     this.glNamedBufferStorageExternalEXT = provider.getFunctionAddress("glNamedBufferStorageExternalEXT");
/* 5894 */     this.glBlitFramebufferEXT = provider.getFunctionAddress("glBlitFramebufferEXT");
/* 5895 */     this.glRenderbufferStorageMultisampleEXT = provider.getFunctionAddress("glRenderbufferStorageMultisampleEXT");
/* 5896 */     this.glIsRenderbufferEXT = provider.getFunctionAddress("glIsRenderbufferEXT");
/* 5897 */     this.glBindRenderbufferEXT = provider.getFunctionAddress("glBindRenderbufferEXT");
/* 5898 */     this.glDeleteRenderbuffersEXT = provider.getFunctionAddress("glDeleteRenderbuffersEXT");
/* 5899 */     this.glGenRenderbuffersEXT = provider.getFunctionAddress("glGenRenderbuffersEXT");
/* 5900 */     this.glRenderbufferStorageEXT = provider.getFunctionAddress("glRenderbufferStorageEXT");
/* 5901 */     this.glGetRenderbufferParameterivEXT = provider.getFunctionAddress("glGetRenderbufferParameterivEXT");
/* 5902 */     this.glIsFramebufferEXT = provider.getFunctionAddress("glIsFramebufferEXT");
/* 5903 */     this.glBindFramebufferEXT = provider.getFunctionAddress("glBindFramebufferEXT");
/* 5904 */     this.glDeleteFramebuffersEXT = provider.getFunctionAddress("glDeleteFramebuffersEXT");
/* 5905 */     this.glGenFramebuffersEXT = provider.getFunctionAddress("glGenFramebuffersEXT");
/* 5906 */     this.glCheckFramebufferStatusEXT = provider.getFunctionAddress("glCheckFramebufferStatusEXT");
/* 5907 */     this.glFramebufferTexture1DEXT = provider.getFunctionAddress("glFramebufferTexture1DEXT");
/* 5908 */     this.glFramebufferTexture2DEXT = provider.getFunctionAddress("glFramebufferTexture2DEXT");
/* 5909 */     this.glFramebufferTexture3DEXT = provider.getFunctionAddress("glFramebufferTexture3DEXT");
/* 5910 */     this.glFramebufferRenderbufferEXT = provider.getFunctionAddress("glFramebufferRenderbufferEXT");
/* 5911 */     this.glGetFramebufferAttachmentParameterivEXT = provider.getFunctionAddress("glGetFramebufferAttachmentParameterivEXT");
/* 5912 */     this.glGenerateMipmapEXT = provider.getFunctionAddress("glGenerateMipmapEXT");
/* 5913 */     this.glProgramParameteriEXT = provider.getFunctionAddress("glProgramParameteriEXT");
/* 5914 */     this.glFramebufferTextureEXT = provider.getFunctionAddress("glFramebufferTextureEXT");
/* 5915 */     this.glFramebufferTextureFaceEXT = provider.getFunctionAddress("glFramebufferTextureFaceEXT");
/* 5916 */     this.glProgramEnvParameters4fvEXT = provider.getFunctionAddress("glProgramEnvParameters4fvEXT");
/* 5917 */     this.glProgramLocalParameters4fvEXT = provider.getFunctionAddress("glProgramLocalParameters4fvEXT");
/* 5918 */     this.glVertexAttribI1iEXT = provider.getFunctionAddress("glVertexAttribI1iEXT");
/* 5919 */     this.glVertexAttribI2iEXT = provider.getFunctionAddress("glVertexAttribI2iEXT");
/* 5920 */     this.glVertexAttribI3iEXT = provider.getFunctionAddress("glVertexAttribI3iEXT");
/* 5921 */     this.glVertexAttribI4iEXT = provider.getFunctionAddress("glVertexAttribI4iEXT");
/* 5922 */     this.glVertexAttribI1uiEXT = provider.getFunctionAddress("glVertexAttribI1uiEXT");
/* 5923 */     this.glVertexAttribI2uiEXT = provider.getFunctionAddress("glVertexAttribI2uiEXT");
/* 5924 */     this.glVertexAttribI3uiEXT = provider.getFunctionAddress("glVertexAttribI3uiEXT");
/* 5925 */     this.glVertexAttribI4uiEXT = provider.getFunctionAddress("glVertexAttribI4uiEXT");
/* 5926 */     this.glVertexAttribI1ivEXT = provider.getFunctionAddress("glVertexAttribI1ivEXT");
/* 5927 */     this.glVertexAttribI2ivEXT = provider.getFunctionAddress("glVertexAttribI2ivEXT");
/* 5928 */     this.glVertexAttribI3ivEXT = provider.getFunctionAddress("glVertexAttribI3ivEXT");
/* 5929 */     this.glVertexAttribI4ivEXT = provider.getFunctionAddress("glVertexAttribI4ivEXT");
/* 5930 */     this.glVertexAttribI1uivEXT = provider.getFunctionAddress("glVertexAttribI1uivEXT");
/* 5931 */     this.glVertexAttribI2uivEXT = provider.getFunctionAddress("glVertexAttribI2uivEXT");
/* 5932 */     this.glVertexAttribI3uivEXT = provider.getFunctionAddress("glVertexAttribI3uivEXT");
/* 5933 */     this.glVertexAttribI4uivEXT = provider.getFunctionAddress("glVertexAttribI4uivEXT");
/* 5934 */     this.glVertexAttribI4bvEXT = provider.getFunctionAddress("glVertexAttribI4bvEXT");
/* 5935 */     this.glVertexAttribI4svEXT = provider.getFunctionAddress("glVertexAttribI4svEXT");
/* 5936 */     this.glVertexAttribI4ubvEXT = provider.getFunctionAddress("glVertexAttribI4ubvEXT");
/* 5937 */     this.glVertexAttribI4usvEXT = provider.getFunctionAddress("glVertexAttribI4usvEXT");
/* 5938 */     this.glVertexAttribIPointerEXT = provider.getFunctionAddress("glVertexAttribIPointerEXT");
/* 5939 */     this.glGetVertexAttribIivEXT = provider.getFunctionAddress("glGetVertexAttribIivEXT");
/* 5940 */     this.glGetVertexAttribIuivEXT = provider.getFunctionAddress("glGetVertexAttribIuivEXT");
/* 5941 */     this.glGetUniformuivEXT = provider.getFunctionAddress("glGetUniformuivEXT");
/* 5942 */     this.glBindFragDataLocationEXT = provider.getFunctionAddress("glBindFragDataLocationEXT");
/* 5943 */     this.glGetFragDataLocationEXT = provider.getFunctionAddress("glGetFragDataLocationEXT");
/* 5944 */     this.glUniform1uiEXT = provider.getFunctionAddress("glUniform1uiEXT");
/* 5945 */     this.glUniform2uiEXT = provider.getFunctionAddress("glUniform2uiEXT");
/* 5946 */     this.glUniform3uiEXT = provider.getFunctionAddress("glUniform3uiEXT");
/* 5947 */     this.glUniform4uiEXT = provider.getFunctionAddress("glUniform4uiEXT");
/* 5948 */     this.glUniform1uivEXT = provider.getFunctionAddress("glUniform1uivEXT");
/* 5949 */     this.glUniform2uivEXT = provider.getFunctionAddress("glUniform2uivEXT");
/* 5950 */     this.glUniform3uivEXT = provider.getFunctionAddress("glUniform3uivEXT");
/* 5951 */     this.glUniform4uivEXT = provider.getFunctionAddress("glUniform4uivEXT");
/* 5952 */     this.glGetUnsignedBytevEXT = provider.getFunctionAddress("glGetUnsignedBytevEXT");
/* 5953 */     this.glGetUnsignedBytei_vEXT = provider.getFunctionAddress("glGetUnsignedBytei_vEXT");
/* 5954 */     this.glDeleteMemoryObjectsEXT = provider.getFunctionAddress("glDeleteMemoryObjectsEXT");
/* 5955 */     this.glIsMemoryObjectEXT = provider.getFunctionAddress("glIsMemoryObjectEXT");
/* 5956 */     this.glCreateMemoryObjectsEXT = provider.getFunctionAddress("glCreateMemoryObjectsEXT");
/* 5957 */     this.glMemoryObjectParameterivEXT = provider.getFunctionAddress("glMemoryObjectParameterivEXT");
/* 5958 */     this.glGetMemoryObjectParameterivEXT = provider.getFunctionAddress("glGetMemoryObjectParameterivEXT");
/* 5959 */     this.glTexStorageMem2DEXT = provider.getFunctionAddress("glTexStorageMem2DEXT");
/* 5960 */     this.glTexStorageMem2DMultisampleEXT = provider.getFunctionAddress("glTexStorageMem2DMultisampleEXT");
/* 5961 */     this.glTexStorageMem3DEXT = provider.getFunctionAddress("glTexStorageMem3DEXT");
/* 5962 */     this.glTexStorageMem3DMultisampleEXT = provider.getFunctionAddress("glTexStorageMem3DMultisampleEXT");
/* 5963 */     this.glBufferStorageMemEXT = provider.getFunctionAddress("glBufferStorageMemEXT");
/* 5964 */     this.glTextureStorageMem2DEXT = provider.getFunctionAddress("glTextureStorageMem2DEXT");
/* 5965 */     this.glTextureStorageMem2DMultisampleEXT = provider.getFunctionAddress("glTextureStorageMem2DMultisampleEXT");
/* 5966 */     this.glTextureStorageMem3DEXT = provider.getFunctionAddress("glTextureStorageMem3DEXT");
/* 5967 */     this.glTextureStorageMem3DMultisampleEXT = provider.getFunctionAddress("glTextureStorageMem3DMultisampleEXT");
/* 5968 */     this.glNamedBufferStorageMemEXT = provider.getFunctionAddress("glNamedBufferStorageMemEXT");
/* 5969 */     this.glTexStorageMem1DEXT = provider.getFunctionAddress("glTexStorageMem1DEXT");
/* 5970 */     this.glTextureStorageMem1DEXT = provider.getFunctionAddress("glTextureStorageMem1DEXT");
/* 5971 */     this.glImportMemoryFdEXT = provider.getFunctionAddress("glImportMemoryFdEXT");
/* 5972 */     this.glImportMemoryWin32HandleEXT = provider.getFunctionAddress("glImportMemoryWin32HandleEXT");
/* 5973 */     this.glImportMemoryWin32NameEXT = provider.getFunctionAddress("glImportMemoryWin32NameEXT");
/* 5974 */     this.glPointParameterfEXT = provider.getFunctionAddress("glPointParameterfEXT");
/* 5975 */     this.glPointParameterfvEXT = provider.getFunctionAddress("glPointParameterfvEXT");
/* 5976 */     this.glPolygonOffsetClampEXT = provider.getFunctionAddress("glPolygonOffsetClampEXT");
/* 5977 */     this.glProvokingVertexEXT = provider.getFunctionAddress("glProvokingVertexEXT");
/* 5978 */     this.glRasterSamplesEXT = provider.getFunctionAddress("glRasterSamplesEXT");
/* 5979 */     this.glSecondaryColor3bEXT = provider.getFunctionAddress("glSecondaryColor3bEXT");
/* 5980 */     this.glSecondaryColor3sEXT = provider.getFunctionAddress("glSecondaryColor3sEXT");
/* 5981 */     this.glSecondaryColor3iEXT = provider.getFunctionAddress("glSecondaryColor3iEXT");
/* 5982 */     this.glSecondaryColor3fEXT = provider.getFunctionAddress("glSecondaryColor3fEXT");
/* 5983 */     this.glSecondaryColor3dEXT = provider.getFunctionAddress("glSecondaryColor3dEXT");
/* 5984 */     this.glSecondaryColor3ubEXT = provider.getFunctionAddress("glSecondaryColor3ubEXT");
/* 5985 */     this.glSecondaryColor3usEXT = provider.getFunctionAddress("glSecondaryColor3usEXT");
/* 5986 */     this.glSecondaryColor3uiEXT = provider.getFunctionAddress("glSecondaryColor3uiEXT");
/* 5987 */     this.glSecondaryColor3bvEXT = provider.getFunctionAddress("glSecondaryColor3bvEXT");
/* 5988 */     this.glSecondaryColor3svEXT = provider.getFunctionAddress("glSecondaryColor3svEXT");
/* 5989 */     this.glSecondaryColor3ivEXT = provider.getFunctionAddress("glSecondaryColor3ivEXT");
/* 5990 */     this.glSecondaryColor3fvEXT = provider.getFunctionAddress("glSecondaryColor3fvEXT");
/* 5991 */     this.glSecondaryColor3dvEXT = provider.getFunctionAddress("glSecondaryColor3dvEXT");
/* 5992 */     this.glSecondaryColor3ubvEXT = provider.getFunctionAddress("glSecondaryColor3ubvEXT");
/* 5993 */     this.glSecondaryColor3usvEXT = provider.getFunctionAddress("glSecondaryColor3usvEXT");
/* 5994 */     this.glSecondaryColor3uivEXT = provider.getFunctionAddress("glSecondaryColor3uivEXT");
/* 5995 */     this.glSecondaryColorPointerEXT = provider.getFunctionAddress("glSecondaryColorPointerEXT");
/* 5996 */     this.glGenSemaphoresEXT = provider.getFunctionAddress("glGenSemaphoresEXT");
/* 5997 */     this.glDeleteSemaphoresEXT = provider.getFunctionAddress("glDeleteSemaphoresEXT");
/* 5998 */     this.glIsSemaphoreEXT = provider.getFunctionAddress("glIsSemaphoreEXT");
/* 5999 */     this.glSemaphoreParameterui64vEXT = provider.getFunctionAddress("glSemaphoreParameterui64vEXT");
/* 6000 */     this.glGetSemaphoreParameterui64vEXT = provider.getFunctionAddress("glGetSemaphoreParameterui64vEXT");
/* 6001 */     this.glWaitSemaphoreEXT = provider.getFunctionAddress("glWaitSemaphoreEXT");
/* 6002 */     this.glSignalSemaphoreEXT = provider.getFunctionAddress("glSignalSemaphoreEXT");
/* 6003 */     this.glImportSemaphoreFdEXT = provider.getFunctionAddress("glImportSemaphoreFdEXT");
/* 6004 */     this.glImportSemaphoreWin32HandleEXT = provider.getFunctionAddress("glImportSemaphoreWin32HandleEXT");
/* 6005 */     this.glImportSemaphoreWin32NameEXT = provider.getFunctionAddress("glImportSemaphoreWin32NameEXT");
/* 6006 */     this.glUseShaderProgramEXT = provider.getFunctionAddress("glUseShaderProgramEXT");
/* 6007 */     this.glActiveProgramEXT = provider.getFunctionAddress("glActiveProgramEXT");
/* 6008 */     this.glCreateShaderProgramEXT = provider.getFunctionAddress("glCreateShaderProgramEXT");
/* 6009 */     this.glFramebufferFetchBarrierEXT = provider.getFunctionAddress("glFramebufferFetchBarrierEXT");
/* 6010 */     this.glBindImageTextureEXT = provider.getFunctionAddress("glBindImageTextureEXT");
/* 6011 */     this.glMemoryBarrierEXT = provider.getFunctionAddress("glMemoryBarrierEXT");
/* 6012 */     this.glStencilClearTagEXT = provider.getFunctionAddress("glStencilClearTagEXT");
/* 6013 */     this.glActiveStencilFaceEXT = provider.getFunctionAddress("glActiveStencilFaceEXT");
/* 6014 */     this.glFramebufferTextureLayerEXT = provider.getFunctionAddress("glFramebufferTextureLayerEXT");
/* 6015 */     this.glTexBufferEXT = provider.getFunctionAddress("glTexBufferEXT");
/* 6016 */     this.glClearColorIiEXT = provider.getFunctionAddress("glClearColorIiEXT");
/* 6017 */     this.glClearColorIuiEXT = provider.getFunctionAddress("glClearColorIuiEXT");
/* 6018 */     this.glTexParameterIivEXT = provider.getFunctionAddress("glTexParameterIivEXT");
/* 6019 */     this.glTexParameterIuivEXT = provider.getFunctionAddress("glTexParameterIuivEXT");
/* 6020 */     this.glGetTexParameterIivEXT = provider.getFunctionAddress("glGetTexParameterIivEXT");
/* 6021 */     this.glGetTexParameterIuivEXT = provider.getFunctionAddress("glGetTexParameterIuivEXT");
/* 6022 */     this.glGetQueryObjecti64vEXT = provider.getFunctionAddress("glGetQueryObjecti64vEXT");
/* 6023 */     this.glGetQueryObjectui64vEXT = provider.getFunctionAddress("glGetQueryObjectui64vEXT");
/* 6024 */     this.glBindBufferRangeEXT = provider.getFunctionAddress("glBindBufferRangeEXT");
/* 6025 */     this.glBindBufferOffsetEXT = provider.getFunctionAddress("glBindBufferOffsetEXT");
/* 6026 */     this.glBindBufferBaseEXT = provider.getFunctionAddress("glBindBufferBaseEXT");
/* 6027 */     this.glBeginTransformFeedbackEXT = provider.getFunctionAddress("glBeginTransformFeedbackEXT");
/* 6028 */     this.glEndTransformFeedbackEXT = provider.getFunctionAddress("glEndTransformFeedbackEXT");
/* 6029 */     this.glTransformFeedbackVaryingsEXT = provider.getFunctionAddress("glTransformFeedbackVaryingsEXT");
/* 6030 */     this.glGetTransformFeedbackVaryingEXT = provider.getFunctionAddress("glGetTransformFeedbackVaryingEXT");
/* 6031 */     this.glVertexAttribL1dEXT = provider.getFunctionAddress("glVertexAttribL1dEXT");
/* 6032 */     this.glVertexAttribL2dEXT = provider.getFunctionAddress("glVertexAttribL2dEXT");
/* 6033 */     this.glVertexAttribL3dEXT = provider.getFunctionAddress("glVertexAttribL3dEXT");
/* 6034 */     this.glVertexAttribL4dEXT = provider.getFunctionAddress("glVertexAttribL4dEXT");
/* 6035 */     this.glVertexAttribL1dvEXT = provider.getFunctionAddress("glVertexAttribL1dvEXT");
/* 6036 */     this.glVertexAttribL2dvEXT = provider.getFunctionAddress("glVertexAttribL2dvEXT");
/* 6037 */     this.glVertexAttribL3dvEXT = provider.getFunctionAddress("glVertexAttribL3dvEXT");
/* 6038 */     this.glVertexAttribL4dvEXT = provider.getFunctionAddress("glVertexAttribL4dvEXT");
/* 6039 */     this.glVertexAttribLPointerEXT = provider.getFunctionAddress("glVertexAttribLPointerEXT");
/* 6040 */     this.glGetVertexAttribLdvEXT = provider.getFunctionAddress("glGetVertexAttribLdvEXT");
/* 6041 */     this.glAcquireKeyedMutexWin32EXT = provider.getFunctionAddress("glAcquireKeyedMutexWin32EXT");
/* 6042 */     this.glReleaseKeyedMutexWin32EXT = provider.getFunctionAddress("glReleaseKeyedMutexWin32EXT");
/* 6043 */     this.glWindowRectanglesEXT = provider.getFunctionAddress("glWindowRectanglesEXT");
/* 6044 */     this.glImportSyncEXT = provider.getFunctionAddress("glImportSyncEXT");
/* 6045 */     this.glFrameTerminatorGREMEDY = provider.getFunctionAddress("glFrameTerminatorGREMEDY");
/* 6046 */     this.glStringMarkerGREMEDY = provider.getFunctionAddress("glStringMarkerGREMEDY");
/* 6047 */     this.glApplyFramebufferAttachmentCMAAINTEL = provider.getFunctionAddress("glApplyFramebufferAttachmentCMAAINTEL");
/* 6048 */     this.glSyncTextureINTEL = provider.getFunctionAddress("glSyncTextureINTEL");
/* 6049 */     this.glUnmapTexture2DINTEL = provider.getFunctionAddress("glUnmapTexture2DINTEL");
/* 6050 */     this.glMapTexture2DINTEL = provider.getFunctionAddress("glMapTexture2DINTEL");
/* 6051 */     this.glBeginPerfQueryINTEL = provider.getFunctionAddress("glBeginPerfQueryINTEL");
/* 6052 */     this.glCreatePerfQueryINTEL = provider.getFunctionAddress("glCreatePerfQueryINTEL");
/* 6053 */     this.glDeletePerfQueryINTEL = provider.getFunctionAddress("glDeletePerfQueryINTEL");
/* 6054 */     this.glEndPerfQueryINTEL = provider.getFunctionAddress("glEndPerfQueryINTEL");
/* 6055 */     this.glGetFirstPerfQueryIdINTEL = provider.getFunctionAddress("glGetFirstPerfQueryIdINTEL");
/* 6056 */     this.glGetNextPerfQueryIdINTEL = provider.getFunctionAddress("glGetNextPerfQueryIdINTEL");
/* 6057 */     this.glGetPerfCounterInfoINTEL = provider.getFunctionAddress("glGetPerfCounterInfoINTEL");
/* 6058 */     this.glGetPerfQueryDataINTEL = provider.getFunctionAddress("glGetPerfQueryDataINTEL");
/* 6059 */     this.glGetPerfQueryIdByNameINTEL = provider.getFunctionAddress("glGetPerfQueryIdByNameINTEL");
/* 6060 */     this.glGetPerfQueryInfoINTEL = provider.getFunctionAddress("glGetPerfQueryInfoINTEL");
/* 6061 */     this.glBlendBarrierKHR = provider.getFunctionAddress("glBlendBarrierKHR");
/* 6062 */     this.glMaxShaderCompilerThreadsKHR = provider.getFunctionAddress("glMaxShaderCompilerThreadsKHR");
/* 6063 */     this.glAlphaToCoverageDitherControlNV = provider.getFunctionAddress("glAlphaToCoverageDitherControlNV");
/* 6064 */     this.glMultiDrawArraysIndirectBindlessNV = provider.getFunctionAddress("glMultiDrawArraysIndirectBindlessNV");
/* 6065 */     this.glMultiDrawElementsIndirectBindlessNV = provider.getFunctionAddress("glMultiDrawElementsIndirectBindlessNV");
/* 6066 */     this.glMultiDrawArraysIndirectBindlessCountNV = provider.getFunctionAddress("glMultiDrawArraysIndirectBindlessCountNV");
/* 6067 */     this.glMultiDrawElementsIndirectBindlessCountNV = provider.getFunctionAddress("glMultiDrawElementsIndirectBindlessCountNV");
/* 6068 */     this.glGetTextureHandleNV = provider.getFunctionAddress("glGetTextureHandleNV");
/* 6069 */     this.glGetTextureSamplerHandleNV = provider.getFunctionAddress("glGetTextureSamplerHandleNV");
/* 6070 */     this.glMakeTextureHandleResidentNV = provider.getFunctionAddress("glMakeTextureHandleResidentNV");
/* 6071 */     this.glMakeTextureHandleNonResidentNV = provider.getFunctionAddress("glMakeTextureHandleNonResidentNV");
/* 6072 */     this.glGetImageHandleNV = provider.getFunctionAddress("glGetImageHandleNV");
/* 6073 */     this.glMakeImageHandleResidentNV = provider.getFunctionAddress("glMakeImageHandleResidentNV");
/* 6074 */     this.glMakeImageHandleNonResidentNV = provider.getFunctionAddress("glMakeImageHandleNonResidentNV");
/* 6075 */     this.glUniformHandleui64NV = provider.getFunctionAddress("glUniformHandleui64NV");
/* 6076 */     this.glUniformHandleui64vNV = provider.getFunctionAddress("glUniformHandleui64vNV");
/* 6077 */     this.glProgramUniformHandleui64NV = provider.getFunctionAddress("glProgramUniformHandleui64NV");
/* 6078 */     this.glProgramUniformHandleui64vNV = provider.getFunctionAddress("glProgramUniformHandleui64vNV");
/* 6079 */     this.glIsTextureHandleResidentNV = provider.getFunctionAddress("glIsTextureHandleResidentNV");
/* 6080 */     this.glIsImageHandleResidentNV = provider.getFunctionAddress("glIsImageHandleResidentNV");
/* 6081 */     this.glBlendParameteriNV = provider.getFunctionAddress("glBlendParameteriNV");
/* 6082 */     this.glBlendBarrierNV = provider.getFunctionAddress("glBlendBarrierNV");
/* 6083 */     this.glViewportPositionWScaleNV = provider.getFunctionAddress("glViewportPositionWScaleNV");
/* 6084 */     this.glCreateStatesNV = provider.getFunctionAddress("glCreateStatesNV");
/* 6085 */     this.glDeleteStatesNV = provider.getFunctionAddress("glDeleteStatesNV");
/* 6086 */     this.glIsStateNV = provider.getFunctionAddress("glIsStateNV");
/* 6087 */     this.glStateCaptureNV = provider.getFunctionAddress("glStateCaptureNV");
/* 6088 */     this.glGetCommandHeaderNV = provider.getFunctionAddress("glGetCommandHeaderNV");
/* 6089 */     this.glGetStageIndexNV = provider.getFunctionAddress("glGetStageIndexNV");
/* 6090 */     this.glDrawCommandsNV = provider.getFunctionAddress("glDrawCommandsNV");
/* 6091 */     this.glDrawCommandsAddressNV = provider.getFunctionAddress("glDrawCommandsAddressNV");
/* 6092 */     this.glDrawCommandsStatesNV = provider.getFunctionAddress("glDrawCommandsStatesNV");
/* 6093 */     this.glDrawCommandsStatesAddressNV = provider.getFunctionAddress("glDrawCommandsStatesAddressNV");
/* 6094 */     this.glCreateCommandListsNV = provider.getFunctionAddress("glCreateCommandListsNV");
/* 6095 */     this.glDeleteCommandListsNV = provider.getFunctionAddress("glDeleteCommandListsNV");
/* 6096 */     this.glIsCommandListNV = provider.getFunctionAddress("glIsCommandListNV");
/* 6097 */     this.glListDrawCommandsStatesClientNV = provider.getFunctionAddress("glListDrawCommandsStatesClientNV");
/* 6098 */     this.glCommandListSegmentsNV = provider.getFunctionAddress("glCommandListSegmentsNV");
/* 6099 */     this.glCompileCommandListNV = provider.getFunctionAddress("glCompileCommandListNV");
/* 6100 */     this.glCallCommandListNV = provider.getFunctionAddress("glCallCommandListNV");
/* 6101 */     this.glBeginConditionalRenderNV = provider.getFunctionAddress("glBeginConditionalRenderNV");
/* 6102 */     this.glEndConditionalRenderNV = provider.getFunctionAddress("glEndConditionalRenderNV");
/* 6103 */     this.glSubpixelPrecisionBiasNV = provider.getFunctionAddress("glSubpixelPrecisionBiasNV");
/* 6104 */     this.glConservativeRasterParameterfNV = provider.getFunctionAddress("glConservativeRasterParameterfNV");
/* 6105 */     this.glConservativeRasterParameteriNV = provider.getFunctionAddress("glConservativeRasterParameteriNV");
/* 6106 */     this.glCopyImageSubDataNV = provider.getFunctionAddress("glCopyImageSubDataNV");
/* 6107 */     this.glDepthRangedNV = provider.getFunctionAddress("glDepthRangedNV");
/* 6108 */     this.glClearDepthdNV = provider.getFunctionAddress("glClearDepthdNV");
/* 6109 */     this.glDepthBoundsdNV = provider.getFunctionAddress("glDepthBoundsdNV");
/* 6110 */     this.glDrawTextureNV = provider.getFunctionAddress("glDrawTextureNV");
/* 6111 */     this.glDrawVkImageNV = provider.getFunctionAddress("glDrawVkImageNV");
/* 6112 */     this.glGetVkProcAddrNV = provider.getFunctionAddress("glGetVkProcAddrNV");
/* 6113 */     this.glWaitVkSemaphoreNV = provider.getFunctionAddress("glWaitVkSemaphoreNV");
/* 6114 */     this.glSignalVkSemaphoreNV = provider.getFunctionAddress("glSignalVkSemaphoreNV");
/* 6115 */     this.glSignalVkFenceNV = provider.getFunctionAddress("glSignalVkFenceNV");
/* 6116 */     this.glGetMultisamplefvNV = provider.getFunctionAddress("glGetMultisamplefvNV");
/* 6117 */     this.glSampleMaskIndexedNV = provider.getFunctionAddress("glSampleMaskIndexedNV");
/* 6118 */     this.glTexRenderbufferNV = provider.getFunctionAddress("glTexRenderbufferNV");
/* 6119 */     this.glDeleteFencesNV = provider.getFunctionAddress("glDeleteFencesNV");
/* 6120 */     this.glGenFencesNV = provider.getFunctionAddress("glGenFencesNV");
/* 6121 */     this.glIsFenceNV = provider.getFunctionAddress("glIsFenceNV");
/* 6122 */     this.glTestFenceNV = provider.getFunctionAddress("glTestFenceNV");
/* 6123 */     this.glGetFenceivNV = provider.getFunctionAddress("glGetFenceivNV");
/* 6124 */     this.glFinishFenceNV = provider.getFunctionAddress("glFinishFenceNV");
/* 6125 */     this.glSetFenceNV = provider.getFunctionAddress("glSetFenceNV");
/* 6126 */     this.glFragmentCoverageColorNV = provider.getFunctionAddress("glFragmentCoverageColorNV");
/* 6127 */     this.glCoverageModulationTableNV = provider.getFunctionAddress("glCoverageModulationTableNV");
/* 6128 */     this.glGetCoverageModulationTableNV = provider.getFunctionAddress("glGetCoverageModulationTableNV");
/* 6129 */     this.glCoverageModulationNV = provider.getFunctionAddress("glCoverageModulationNV");
/* 6130 */     this.glRenderbufferStorageMultisampleCoverageNV = provider.getFunctionAddress("glRenderbufferStorageMultisampleCoverageNV");
/* 6131 */     this.glRenderGpuMaskNV = provider.getFunctionAddress("glRenderGpuMaskNV");
/* 6132 */     this.glMulticastBufferSubDataNV = provider.getFunctionAddress("glMulticastBufferSubDataNV");
/* 6133 */     this.glMulticastCopyBufferSubDataNV = provider.getFunctionAddress("glMulticastCopyBufferSubDataNV");
/* 6134 */     this.glMulticastCopyImageSubDataNV = provider.getFunctionAddress("glMulticastCopyImageSubDataNV");
/* 6135 */     this.glMulticastBlitFramebufferNV = provider.getFunctionAddress("glMulticastBlitFramebufferNV");
/* 6136 */     this.glMulticastFramebufferSampleLocationsfvNV = provider.getFunctionAddress("glMulticastFramebufferSampleLocationsfvNV");
/* 6137 */     this.glMulticastBarrierNV = provider.getFunctionAddress("glMulticastBarrierNV");
/* 6138 */     this.glMulticastWaitSyncNV = provider.getFunctionAddress("glMulticastWaitSyncNV");
/* 6139 */     this.glMulticastGetQueryObjectivNV = provider.getFunctionAddress("glMulticastGetQueryObjectivNV");
/* 6140 */     this.glMulticastGetQueryObjectuivNV = provider.getFunctionAddress("glMulticastGetQueryObjectuivNV");
/* 6141 */     this.glMulticastGetQueryObjecti64vNV = provider.getFunctionAddress("glMulticastGetQueryObjecti64vNV");
/* 6142 */     this.glMulticastGetQueryObjectui64vNV = provider.getFunctionAddress("glMulticastGetQueryObjectui64vNV");
/* 6143 */     this.glUniform1i64NV = provider.getFunctionAddress("glUniform1i64NV");
/* 6144 */     this.glUniform2i64NV = provider.getFunctionAddress("glUniform2i64NV");
/* 6145 */     this.glUniform3i64NV = provider.getFunctionAddress("glUniform3i64NV");
/* 6146 */     this.glUniform4i64NV = provider.getFunctionAddress("glUniform4i64NV");
/* 6147 */     this.glUniform1i64vNV = provider.getFunctionAddress("glUniform1i64vNV");
/* 6148 */     this.glUniform2i64vNV = provider.getFunctionAddress("glUniform2i64vNV");
/* 6149 */     this.glUniform3i64vNV = provider.getFunctionAddress("glUniform3i64vNV");
/* 6150 */     this.glUniform4i64vNV = provider.getFunctionAddress("glUniform4i64vNV");
/* 6151 */     this.glUniform1ui64NV = provider.getFunctionAddress("glUniform1ui64NV");
/* 6152 */     this.glUniform2ui64NV = provider.getFunctionAddress("glUniform2ui64NV");
/* 6153 */     this.glUniform3ui64NV = provider.getFunctionAddress("glUniform3ui64NV");
/* 6154 */     this.glUniform4ui64NV = provider.getFunctionAddress("glUniform4ui64NV");
/* 6155 */     this.glUniform1ui64vNV = provider.getFunctionAddress("glUniform1ui64vNV");
/* 6156 */     this.glUniform2ui64vNV = provider.getFunctionAddress("glUniform2ui64vNV");
/* 6157 */     this.glUniform3ui64vNV = provider.getFunctionAddress("glUniform3ui64vNV");
/* 6158 */     this.glUniform4ui64vNV = provider.getFunctionAddress("glUniform4ui64vNV");
/* 6159 */     this.glGetUniformi64vNV = provider.getFunctionAddress("glGetUniformi64vNV");
/* 6160 */     this.glProgramUniform1i64NV = provider.getFunctionAddress("glProgramUniform1i64NV");
/* 6161 */     this.glProgramUniform2i64NV = provider.getFunctionAddress("glProgramUniform2i64NV");
/* 6162 */     this.glProgramUniform3i64NV = provider.getFunctionAddress("glProgramUniform3i64NV");
/* 6163 */     this.glProgramUniform4i64NV = provider.getFunctionAddress("glProgramUniform4i64NV");
/* 6164 */     this.glProgramUniform1i64vNV = provider.getFunctionAddress("glProgramUniform1i64vNV");
/* 6165 */     this.glProgramUniform2i64vNV = provider.getFunctionAddress("glProgramUniform2i64vNV");
/* 6166 */     this.glProgramUniform3i64vNV = provider.getFunctionAddress("glProgramUniform3i64vNV");
/* 6167 */     this.glProgramUniform4i64vNV = provider.getFunctionAddress("glProgramUniform4i64vNV");
/* 6168 */     this.glProgramUniform1ui64NV = provider.getFunctionAddress("glProgramUniform1ui64NV");
/* 6169 */     this.glProgramUniform2ui64NV = provider.getFunctionAddress("glProgramUniform2ui64NV");
/* 6170 */     this.glProgramUniform3ui64NV = provider.getFunctionAddress("glProgramUniform3ui64NV");
/* 6171 */     this.glProgramUniform4ui64NV = provider.getFunctionAddress("glProgramUniform4ui64NV");
/* 6172 */     this.glProgramUniform1ui64vNV = provider.getFunctionAddress("glProgramUniform1ui64vNV");
/* 6173 */     this.glProgramUniform2ui64vNV = provider.getFunctionAddress("glProgramUniform2ui64vNV");
/* 6174 */     this.glProgramUniform3ui64vNV = provider.getFunctionAddress("glProgramUniform3ui64vNV");
/* 6175 */     this.glProgramUniform4ui64vNV = provider.getFunctionAddress("glProgramUniform4ui64vNV");
/* 6176 */     this.glVertex2hNV = provider.getFunctionAddress("glVertex2hNV");
/* 6177 */     this.glVertex2hvNV = provider.getFunctionAddress("glVertex2hvNV");
/* 6178 */     this.glVertex3hNV = provider.getFunctionAddress("glVertex3hNV");
/* 6179 */     this.glVertex3hvNV = provider.getFunctionAddress("glVertex3hvNV");
/* 6180 */     this.glVertex4hNV = provider.getFunctionAddress("glVertex4hNV");
/* 6181 */     this.glVertex4hvNV = provider.getFunctionAddress("glVertex4hvNV");
/* 6182 */     this.glNormal3hNV = provider.getFunctionAddress("glNormal3hNV");
/* 6183 */     this.glNormal3hvNV = provider.getFunctionAddress("glNormal3hvNV");
/* 6184 */     this.glColor3hNV = provider.getFunctionAddress("glColor3hNV");
/* 6185 */     this.glColor3hvNV = provider.getFunctionAddress("glColor3hvNV");
/* 6186 */     this.glColor4hNV = provider.getFunctionAddress("glColor4hNV");
/* 6187 */     this.glColor4hvNV = provider.getFunctionAddress("glColor4hvNV");
/* 6188 */     this.glTexCoord1hNV = provider.getFunctionAddress("glTexCoord1hNV");
/* 6189 */     this.glTexCoord1hvNV = provider.getFunctionAddress("glTexCoord1hvNV");
/* 6190 */     this.glTexCoord2hNV = provider.getFunctionAddress("glTexCoord2hNV");
/* 6191 */     this.glTexCoord2hvNV = provider.getFunctionAddress("glTexCoord2hvNV");
/* 6192 */     this.glTexCoord3hNV = provider.getFunctionAddress("glTexCoord3hNV");
/* 6193 */     this.glTexCoord3hvNV = provider.getFunctionAddress("glTexCoord3hvNV");
/* 6194 */     this.glTexCoord4hNV = provider.getFunctionAddress("glTexCoord4hNV");
/* 6195 */     this.glTexCoord4hvNV = provider.getFunctionAddress("glTexCoord4hvNV");
/* 6196 */     this.glMultiTexCoord1hNV = provider.getFunctionAddress("glMultiTexCoord1hNV");
/* 6197 */     this.glMultiTexCoord1hvNV = provider.getFunctionAddress("glMultiTexCoord1hvNV");
/* 6198 */     this.glMultiTexCoord2hNV = provider.getFunctionAddress("glMultiTexCoord2hNV");
/* 6199 */     this.glMultiTexCoord2hvNV = provider.getFunctionAddress("glMultiTexCoord2hvNV");
/* 6200 */     this.glMultiTexCoord3hNV = provider.getFunctionAddress("glMultiTexCoord3hNV");
/* 6201 */     this.glMultiTexCoord3hvNV = provider.getFunctionAddress("glMultiTexCoord3hvNV");
/* 6202 */     this.glMultiTexCoord4hNV = provider.getFunctionAddress("glMultiTexCoord4hNV");
/* 6203 */     this.glMultiTexCoord4hvNV = provider.getFunctionAddress("glMultiTexCoord4hvNV");
/* 6204 */     this.glFogCoordhNV = provider.getFunctionAddress("glFogCoordhNV");
/* 6205 */     this.glFogCoordhvNV = provider.getFunctionAddress("glFogCoordhvNV");
/* 6206 */     this.glSecondaryColor3hNV = provider.getFunctionAddress("glSecondaryColor3hNV");
/* 6207 */     this.glSecondaryColor3hvNV = provider.getFunctionAddress("glSecondaryColor3hvNV");
/* 6208 */     this.glVertexWeighthNV = provider.getFunctionAddress("glVertexWeighthNV");
/* 6209 */     this.glVertexWeighthvNV = provider.getFunctionAddress("glVertexWeighthvNV");
/* 6210 */     this.glVertexAttrib1hNV = provider.getFunctionAddress("glVertexAttrib1hNV");
/* 6211 */     this.glVertexAttrib1hvNV = provider.getFunctionAddress("glVertexAttrib1hvNV");
/* 6212 */     this.glVertexAttrib2hNV = provider.getFunctionAddress("glVertexAttrib2hNV");
/* 6213 */     this.glVertexAttrib2hvNV = provider.getFunctionAddress("glVertexAttrib2hvNV");
/* 6214 */     this.glVertexAttrib3hNV = provider.getFunctionAddress("glVertexAttrib3hNV");
/* 6215 */     this.glVertexAttrib3hvNV = provider.getFunctionAddress("glVertexAttrib3hvNV");
/* 6216 */     this.glVertexAttrib4hNV = provider.getFunctionAddress("glVertexAttrib4hNV");
/* 6217 */     this.glVertexAttrib4hvNV = provider.getFunctionAddress("glVertexAttrib4hvNV");
/* 6218 */     this.glVertexAttribs1hvNV = provider.getFunctionAddress("glVertexAttribs1hvNV");
/* 6219 */     this.glVertexAttribs2hvNV = provider.getFunctionAddress("glVertexAttribs2hvNV");
/* 6220 */     this.glVertexAttribs3hvNV = provider.getFunctionAddress("glVertexAttribs3hvNV");
/* 6221 */     this.glVertexAttribs4hvNV = provider.getFunctionAddress("glVertexAttribs4hvNV");
/* 6222 */     this.glGetInternalformatSampleivNV = provider.getFunctionAddress("glGetInternalformatSampleivNV");
/* 6223 */     this.glGetMemoryObjectDetachedResourcesuivNV = provider.getFunctionAddress("glGetMemoryObjectDetachedResourcesuivNV");
/* 6224 */     this.glResetMemoryObjectParameterNV = provider.getFunctionAddress("glResetMemoryObjectParameterNV");
/* 6225 */     this.glTexAttachMemoryNV = provider.getFunctionAddress("glTexAttachMemoryNV");
/* 6226 */     this.glBufferAttachMemoryNV = provider.getFunctionAddress("glBufferAttachMemoryNV");
/* 6227 */     this.glTextureAttachMemoryNV = provider.getFunctionAddress("glTextureAttachMemoryNV");
/* 6228 */     this.glNamedBufferAttachMemoryNV = provider.getFunctionAddress("glNamedBufferAttachMemoryNV");
/* 6229 */     this.glDrawMeshTasksNV = provider.getFunctionAddress("glDrawMeshTasksNV");
/* 6230 */     this.glDrawMeshTasksIndirectNV = provider.getFunctionAddress("glDrawMeshTasksIndirectNV");
/* 6231 */     this.glMultiDrawMeshTasksIndirectNV = provider.getFunctionAddress("glMultiDrawMeshTasksIndirectNV");
/* 6232 */     this.glMultiDrawMeshTasksIndirectCountNV = provider.getFunctionAddress("glMultiDrawMeshTasksIndirectCountNV");
/* 6233 */     this.glPathCommandsNV = provider.getFunctionAddress("glPathCommandsNV");
/* 6234 */     this.glPathCoordsNV = provider.getFunctionAddress("glPathCoordsNV");
/* 6235 */     this.glPathSubCommandsNV = provider.getFunctionAddress("glPathSubCommandsNV");
/* 6236 */     this.glPathSubCoordsNV = provider.getFunctionAddress("glPathSubCoordsNV");
/* 6237 */     this.glPathStringNV = provider.getFunctionAddress("glPathStringNV");
/* 6238 */     this.glPathGlyphsNV = provider.getFunctionAddress("glPathGlyphsNV");
/* 6239 */     this.glPathGlyphRangeNV = provider.getFunctionAddress("glPathGlyphRangeNV");
/* 6240 */     this.glPathGlyphIndexArrayNV = provider.getFunctionAddress("glPathGlyphIndexArrayNV");
/* 6241 */     this.glPathMemoryGlyphIndexArrayNV = provider.getFunctionAddress("glPathMemoryGlyphIndexArrayNV");
/* 6242 */     this.glCopyPathNV = provider.getFunctionAddress("glCopyPathNV");
/* 6243 */     this.glWeightPathsNV = provider.getFunctionAddress("glWeightPathsNV");
/* 6244 */     this.glInterpolatePathsNV = provider.getFunctionAddress("glInterpolatePathsNV");
/* 6245 */     this.glTransformPathNV = provider.getFunctionAddress("glTransformPathNV");
/* 6246 */     this.glPathParameterivNV = provider.getFunctionAddress("glPathParameterivNV");
/* 6247 */     this.glPathParameteriNV = provider.getFunctionAddress("glPathParameteriNV");
/* 6248 */     this.glPathParameterfvNV = provider.getFunctionAddress("glPathParameterfvNV");
/* 6249 */     this.glPathParameterfNV = provider.getFunctionAddress("glPathParameterfNV");
/* 6250 */     this.glPathDashArrayNV = provider.getFunctionAddress("glPathDashArrayNV");
/* 6251 */     this.glGenPathsNV = provider.getFunctionAddress("glGenPathsNV");
/* 6252 */     this.glDeletePathsNV = provider.getFunctionAddress("glDeletePathsNV");
/* 6253 */     this.glIsPathNV = provider.getFunctionAddress("glIsPathNV");
/* 6254 */     this.glPathStencilFuncNV = provider.getFunctionAddress("glPathStencilFuncNV");
/* 6255 */     this.glPathStencilDepthOffsetNV = provider.getFunctionAddress("glPathStencilDepthOffsetNV");
/* 6256 */     this.glStencilFillPathNV = provider.getFunctionAddress("glStencilFillPathNV");
/* 6257 */     this.glStencilStrokePathNV = provider.getFunctionAddress("glStencilStrokePathNV");
/* 6258 */     this.glStencilFillPathInstancedNV = provider.getFunctionAddress("glStencilFillPathInstancedNV");
/* 6259 */     this.glStencilStrokePathInstancedNV = provider.getFunctionAddress("glStencilStrokePathInstancedNV");
/* 6260 */     this.glPathCoverDepthFuncNV = provider.getFunctionAddress("glPathCoverDepthFuncNV");
/* 6261 */     this.glPathColorGenNV = provider.getFunctionAddress("glPathColorGenNV");
/* 6262 */     this.glPathTexGenNV = provider.getFunctionAddress("glPathTexGenNV");
/* 6263 */     this.glPathFogGenNV = provider.getFunctionAddress("glPathFogGenNV");
/* 6264 */     this.glCoverFillPathNV = provider.getFunctionAddress("glCoverFillPathNV");
/* 6265 */     this.glCoverStrokePathNV = provider.getFunctionAddress("glCoverStrokePathNV");
/* 6266 */     this.glCoverFillPathInstancedNV = provider.getFunctionAddress("glCoverFillPathInstancedNV");
/* 6267 */     this.glCoverStrokePathInstancedNV = provider.getFunctionAddress("glCoverStrokePathInstancedNV");
/* 6268 */     this.glStencilThenCoverFillPathNV = provider.getFunctionAddress("glStencilThenCoverFillPathNV");
/* 6269 */     this.glStencilThenCoverStrokePathNV = provider.getFunctionAddress("glStencilThenCoverStrokePathNV");
/* 6270 */     this.glStencilThenCoverFillPathInstancedNV = provider.getFunctionAddress("glStencilThenCoverFillPathInstancedNV");
/* 6271 */     this.glStencilThenCoverStrokePathInstancedNV = provider.getFunctionAddress("glStencilThenCoverStrokePathInstancedNV");
/* 6272 */     this.glPathGlyphIndexRangeNV = provider.getFunctionAddress("glPathGlyphIndexRangeNV");
/* 6273 */     this.glProgramPathFragmentInputGenNV = provider.getFunctionAddress("glProgramPathFragmentInputGenNV");
/* 6274 */     this.glGetPathParameterivNV = provider.getFunctionAddress("glGetPathParameterivNV");
/* 6275 */     this.glGetPathParameterfvNV = provider.getFunctionAddress("glGetPathParameterfvNV");
/* 6276 */     this.glGetPathCommandsNV = provider.getFunctionAddress("glGetPathCommandsNV");
/* 6277 */     this.glGetPathCoordsNV = provider.getFunctionAddress("glGetPathCoordsNV");
/* 6278 */     this.glGetPathDashArrayNV = provider.getFunctionAddress("glGetPathDashArrayNV");
/* 6279 */     this.glGetPathMetricsNV = provider.getFunctionAddress("glGetPathMetricsNV");
/* 6280 */     this.glGetPathMetricRangeNV = provider.getFunctionAddress("glGetPathMetricRangeNV");
/* 6281 */     this.glGetPathSpacingNV = provider.getFunctionAddress("glGetPathSpacingNV");
/* 6282 */     this.glGetPathColorGenivNV = provider.getFunctionAddress("glGetPathColorGenivNV");
/* 6283 */     this.glGetPathColorGenfvNV = provider.getFunctionAddress("glGetPathColorGenfvNV");
/* 6284 */     this.glGetPathTexGenivNV = provider.getFunctionAddress("glGetPathTexGenivNV");
/* 6285 */     this.glGetPathTexGenfvNV = provider.getFunctionAddress("glGetPathTexGenfvNV");
/* 6286 */     this.glIsPointInFillPathNV = provider.getFunctionAddress("glIsPointInFillPathNV");
/* 6287 */     this.glIsPointInStrokePathNV = provider.getFunctionAddress("glIsPointInStrokePathNV");
/* 6288 */     this.glGetPathLengthNV = provider.getFunctionAddress("glGetPathLengthNV");
/* 6289 */     this.glPointAlongPathNV = provider.getFunctionAddress("glPointAlongPathNV");
/* 6290 */     this.glMatrixLoad3x2fNV = provider.getFunctionAddress("glMatrixLoad3x2fNV");
/* 6291 */     this.glMatrixLoad3x3fNV = provider.getFunctionAddress("glMatrixLoad3x3fNV");
/* 6292 */     this.glMatrixLoadTranspose3x3fNV = provider.getFunctionAddress("glMatrixLoadTranspose3x3fNV");
/* 6293 */     this.glMatrixMult3x2fNV = provider.getFunctionAddress("glMatrixMult3x2fNV");
/* 6294 */     this.glMatrixMult3x3fNV = provider.getFunctionAddress("glMatrixMult3x3fNV");
/* 6295 */     this.glMatrixMultTranspose3x3fNV = provider.getFunctionAddress("glMatrixMultTranspose3x3fNV");
/* 6296 */     this.glGetProgramResourcefvNV = provider.getFunctionAddress("glGetProgramResourcefvNV");
/* 6297 */     this.glPixelDataRangeNV = provider.getFunctionAddress("glPixelDataRangeNV");
/* 6298 */     this.glFlushPixelDataRangeNV = provider.getFunctionAddress("glFlushPixelDataRangeNV");
/* 6299 */     this.glPointParameteriNV = provider.getFunctionAddress("glPointParameteriNV");
/* 6300 */     this.glPointParameterivNV = provider.getFunctionAddress("glPointParameterivNV");
/* 6301 */     this.glPrimitiveRestartNV = provider.getFunctionAddress("glPrimitiveRestartNV");
/* 6302 */     this.glPrimitiveRestartIndexNV = provider.getFunctionAddress("glPrimitiveRestartIndexNV");
/* 6303 */     this.glQueryResourceNV = provider.getFunctionAddress("glQueryResourceNV");
/* 6304 */     this.glGenQueryResourceTagNV = provider.getFunctionAddress("glGenQueryResourceTagNV");
/* 6305 */     this.glDeleteQueryResourceTagNV = provider.getFunctionAddress("glDeleteQueryResourceTagNV");
/* 6306 */     this.glQueryResourceTagNV = provider.getFunctionAddress("glQueryResourceTagNV");
/* 6307 */     this.glFramebufferSampleLocationsfvNV = provider.getFunctionAddress("glFramebufferSampleLocationsfvNV");
/* 6308 */     this.glNamedFramebufferSampleLocationsfvNV = provider.getFunctionAddress("glNamedFramebufferSampleLocationsfvNV");
/* 6309 */     this.glResolveDepthValuesNV = provider.getFunctionAddress("glResolveDepthValuesNV");
/* 6310 */     this.glScissorExclusiveArrayvNV = provider.getFunctionAddress("glScissorExclusiveArrayvNV");
/* 6311 */     this.glScissorExclusiveNV = provider.getFunctionAddress("glScissorExclusiveNV");
/* 6312 */     this.glMakeBufferResidentNV = provider.getFunctionAddress("glMakeBufferResidentNV");
/* 6313 */     this.glMakeBufferNonResidentNV = provider.getFunctionAddress("glMakeBufferNonResidentNV");
/* 6314 */     this.glIsBufferResidentNV = provider.getFunctionAddress("glIsBufferResidentNV");
/* 6315 */     this.glMakeNamedBufferResidentNV = provider.getFunctionAddress("glMakeNamedBufferResidentNV");
/* 6316 */     this.glMakeNamedBufferNonResidentNV = provider.getFunctionAddress("glMakeNamedBufferNonResidentNV");
/* 6317 */     this.glIsNamedBufferResidentNV = provider.getFunctionAddress("glIsNamedBufferResidentNV");
/* 6318 */     this.glGetBufferParameterui64vNV = provider.getFunctionAddress("glGetBufferParameterui64vNV");
/* 6319 */     this.glGetNamedBufferParameterui64vNV = provider.getFunctionAddress("glGetNamedBufferParameterui64vNV");
/* 6320 */     this.glGetIntegerui64vNV = provider.getFunctionAddress("glGetIntegerui64vNV");
/* 6321 */     this.glUniformui64NV = provider.getFunctionAddress("glUniformui64NV");
/* 6322 */     this.glUniformui64vNV = provider.getFunctionAddress("glUniformui64vNV");
/* 6323 */     this.glGetUniformui64vNV = provider.getFunctionAddress("glGetUniformui64vNV");
/* 6324 */     this.glProgramUniformui64NV = provider.getFunctionAddress("glProgramUniformui64NV");
/* 6325 */     this.glProgramUniformui64vNV = provider.getFunctionAddress("glProgramUniformui64vNV");
/* 6326 */     this.glBindShadingRateImageNV = provider.getFunctionAddress("glBindShadingRateImageNV");
/* 6327 */     this.glShadingRateImagePaletteNV = provider.getFunctionAddress("glShadingRateImagePaletteNV");
/* 6328 */     this.glGetShadingRateImagePaletteNV = provider.getFunctionAddress("glGetShadingRateImagePaletteNV");
/* 6329 */     this.glShadingRateImageBarrierNV = provider.getFunctionAddress("glShadingRateImageBarrierNV");
/* 6330 */     this.glShadingRateSampleOrderNV = provider.getFunctionAddress("glShadingRateSampleOrderNV");
/* 6331 */     this.glShadingRateSampleOrderCustomNV = provider.getFunctionAddress("glShadingRateSampleOrderCustomNV");
/* 6332 */     this.glGetShadingRateSampleLocationivNV = provider.getFunctionAddress("glGetShadingRateSampleLocationivNV");
/* 6333 */     this.glTextureBarrierNV = provider.getFunctionAddress("glTextureBarrierNV");
/* 6334 */     this.glTexImage2DMultisampleCoverageNV = provider.getFunctionAddress("glTexImage2DMultisampleCoverageNV");
/* 6335 */     this.glTexImage3DMultisampleCoverageNV = provider.getFunctionAddress("glTexImage3DMultisampleCoverageNV");
/* 6336 */     this.glTextureImage2DMultisampleNV = provider.getFunctionAddress("glTextureImage2DMultisampleNV");
/* 6337 */     this.glTextureImage3DMultisampleNV = provider.getFunctionAddress("glTextureImage3DMultisampleNV");
/* 6338 */     this.glTextureImage2DMultisampleCoverageNV = provider.getFunctionAddress("glTextureImage2DMultisampleCoverageNV");
/* 6339 */     this.glTextureImage3DMultisampleCoverageNV = provider.getFunctionAddress("glTextureImage3DMultisampleCoverageNV");
/* 6340 */     this.glBeginTransformFeedbackNV = provider.getFunctionAddress("glBeginTransformFeedbackNV");
/* 6341 */     this.glEndTransformFeedbackNV = provider.getFunctionAddress("glEndTransformFeedbackNV");
/* 6342 */     this.glTransformFeedbackAttribsNV = provider.getFunctionAddress("glTransformFeedbackAttribsNV");
/* 6343 */     this.glBindBufferRangeNV = provider.getFunctionAddress("glBindBufferRangeNV");
/* 6344 */     this.glBindBufferOffsetNV = provider.getFunctionAddress("glBindBufferOffsetNV");
/* 6345 */     this.glBindBufferBaseNV = provider.getFunctionAddress("glBindBufferBaseNV");
/* 6346 */     this.glTransformFeedbackVaryingsNV = provider.getFunctionAddress("glTransformFeedbackVaryingsNV");
/* 6347 */     this.glActiveVaryingNV = provider.getFunctionAddress("glActiveVaryingNV");
/* 6348 */     this.glGetVaryingLocationNV = provider.getFunctionAddress("glGetVaryingLocationNV");
/* 6349 */     this.glGetActiveVaryingNV = provider.getFunctionAddress("glGetActiveVaryingNV");
/* 6350 */     this.glGetTransformFeedbackVaryingNV = provider.getFunctionAddress("glGetTransformFeedbackVaryingNV");
/* 6351 */     this.glTransformFeedbackStreamAttribsNV = provider.getFunctionAddress("glTransformFeedbackStreamAttribsNV");
/* 6352 */     this.glBindTransformFeedbackNV = provider.getFunctionAddress("glBindTransformFeedbackNV");
/* 6353 */     this.glDeleteTransformFeedbacksNV = provider.getFunctionAddress("glDeleteTransformFeedbacksNV");
/* 6354 */     this.glGenTransformFeedbacksNV = provider.getFunctionAddress("glGenTransformFeedbacksNV");
/* 6355 */     this.glIsTransformFeedbackNV = provider.getFunctionAddress("glIsTransformFeedbackNV");
/* 6356 */     this.glPauseTransformFeedbackNV = provider.getFunctionAddress("glPauseTransformFeedbackNV");
/* 6357 */     this.glResumeTransformFeedbackNV = provider.getFunctionAddress("glResumeTransformFeedbackNV");
/* 6358 */     this.glDrawTransformFeedbackNV = provider.getFunctionAddress("glDrawTransformFeedbackNV");
/* 6359 */     this.glVertexArrayRangeNV = provider.getFunctionAddress("glVertexArrayRangeNV");
/* 6360 */     this.glFlushVertexArrayRangeNV = provider.getFunctionAddress("glFlushVertexArrayRangeNV");
/* 6361 */     this.glVertexAttribL1i64NV = provider.getFunctionAddress("glVertexAttribL1i64NV");
/* 6362 */     this.glVertexAttribL2i64NV = provider.getFunctionAddress("glVertexAttribL2i64NV");
/* 6363 */     this.glVertexAttribL3i64NV = provider.getFunctionAddress("glVertexAttribL3i64NV");
/* 6364 */     this.glVertexAttribL4i64NV = provider.getFunctionAddress("glVertexAttribL4i64NV");
/* 6365 */     this.glVertexAttribL1i64vNV = provider.getFunctionAddress("glVertexAttribL1i64vNV");
/* 6366 */     this.glVertexAttribL2i64vNV = provider.getFunctionAddress("glVertexAttribL2i64vNV");
/* 6367 */     this.glVertexAttribL3i64vNV = provider.getFunctionAddress("glVertexAttribL3i64vNV");
/* 6368 */     this.glVertexAttribL4i64vNV = provider.getFunctionAddress("glVertexAttribL4i64vNV");
/* 6369 */     this.glVertexAttribL1ui64NV = provider.getFunctionAddress("glVertexAttribL1ui64NV");
/* 6370 */     this.glVertexAttribL2ui64NV = provider.getFunctionAddress("glVertexAttribL2ui64NV");
/* 6371 */     this.glVertexAttribL3ui64NV = provider.getFunctionAddress("glVertexAttribL3ui64NV");
/* 6372 */     this.glVertexAttribL4ui64NV = provider.getFunctionAddress("glVertexAttribL4ui64NV");
/* 6373 */     this.glVertexAttribL1ui64vNV = provider.getFunctionAddress("glVertexAttribL1ui64vNV");
/* 6374 */     this.glVertexAttribL2ui64vNV = provider.getFunctionAddress("glVertexAttribL2ui64vNV");
/* 6375 */     this.glVertexAttribL3ui64vNV = provider.getFunctionAddress("glVertexAttribL3ui64vNV");
/* 6376 */     this.glVertexAttribL4ui64vNV = provider.getFunctionAddress("glVertexAttribL4ui64vNV");
/* 6377 */     this.glGetVertexAttribLi64vNV = provider.getFunctionAddress("glGetVertexAttribLi64vNV");
/* 6378 */     this.glGetVertexAttribLui64vNV = provider.getFunctionAddress("glGetVertexAttribLui64vNV");
/* 6379 */     this.glVertexAttribLFormatNV = provider.getFunctionAddress("glVertexAttribLFormatNV");
/* 6380 */     this.glBufferAddressRangeNV = provider.getFunctionAddress("glBufferAddressRangeNV");
/* 6381 */     this.glVertexFormatNV = provider.getFunctionAddress("glVertexFormatNV");
/* 6382 */     this.glNormalFormatNV = provider.getFunctionAddress("glNormalFormatNV");
/* 6383 */     this.glColorFormatNV = provider.getFunctionAddress("glColorFormatNV");
/* 6384 */     this.glIndexFormatNV = provider.getFunctionAddress("glIndexFormatNV");
/* 6385 */     this.glTexCoordFormatNV = provider.getFunctionAddress("glTexCoordFormatNV");
/* 6386 */     this.glEdgeFlagFormatNV = provider.getFunctionAddress("glEdgeFlagFormatNV");
/* 6387 */     this.glSecondaryColorFormatNV = provider.getFunctionAddress("glSecondaryColorFormatNV");
/* 6388 */     this.glFogCoordFormatNV = provider.getFunctionAddress("glFogCoordFormatNV");
/* 6389 */     this.glVertexAttribFormatNV = provider.getFunctionAddress("glVertexAttribFormatNV");
/* 6390 */     this.glVertexAttribIFormatNV = provider.getFunctionAddress("glVertexAttribIFormatNV");
/* 6391 */     this.glGetIntegerui64i_vNV = provider.getFunctionAddress("glGetIntegerui64i_vNV");
/* 6392 */     this.glViewportSwizzleNV = provider.getFunctionAddress("glViewportSwizzleNV");
/* 6393 */     this.glBeginConditionalRenderNVX = provider.getFunctionAddress("glBeginConditionalRenderNVX");
/* 6394 */     this.glEndConditionalRenderNVX = provider.getFunctionAddress("glEndConditionalRenderNVX");
/* 6395 */     this.glAsyncCopyImageSubDataNVX = provider.getFunctionAddress("glAsyncCopyImageSubDataNVX");
/* 6396 */     this.glAsyncCopyBufferSubDataNVX = provider.getFunctionAddress("glAsyncCopyBufferSubDataNVX");
/* 6397 */     this.glUploadGpuMaskNVX = provider.getFunctionAddress("glUploadGpuMaskNVX");
/* 6398 */     this.glMulticastViewportArrayvNVX = provider.getFunctionAddress("glMulticastViewportArrayvNVX");
/* 6399 */     this.glMulticastScissorArrayvNVX = provider.getFunctionAddress("glMulticastScissorArrayvNVX");
/* 6400 */     this.glMulticastViewportPositionWScaleNVX = provider.getFunctionAddress("glMulticastViewportPositionWScaleNVX");
/* 6401 */     this.glCreateProgressFenceNVX = provider.getFunctionAddress("glCreateProgressFenceNVX");
/* 6402 */     this.glSignalSemaphoreui64NVX = provider.getFunctionAddress("glSignalSemaphoreui64NVX");
/* 6403 */     this.glWaitSemaphoreui64NVX = provider.getFunctionAddress("glWaitSemaphoreui64NVX");
/* 6404 */     this.glClientWaitSemaphoreui64NVX = provider.getFunctionAddress("glClientWaitSemaphoreui64NVX");
/* 6405 */     this.glFramebufferTextureMultiviewOVR = provider.getFunctionAddress("glFramebufferTextureMultiviewOVR");
/* 6406 */     this.glNamedFramebufferTextureMultiviewOVR = provider.getFunctionAddress("glNamedFramebufferTextureMultiviewOVR");
/*      */     
/* 6408 */     this.OpenGL11 = (ext.contains("OpenGL11") && checkExtension("OpenGL11", GL11.isAvailable(this, ext, fc)));
/* 6409 */     this.OpenGL12 = (ext.contains("OpenGL12") && checkExtension("OpenGL12", GL12.isAvailable(this)));
/* 6410 */     this.OpenGL13 = (ext.contains("OpenGL13") && checkExtension("OpenGL13", GL13.isAvailable(this, fc)));
/* 6411 */     this.OpenGL14 = (ext.contains("OpenGL14") && checkExtension("OpenGL14", GL14.isAvailable(this, fc)));
/* 6412 */     this.OpenGL15 = (ext.contains("OpenGL15") && checkExtension("OpenGL15", GL15.isAvailable(this)));
/* 6413 */     this.OpenGL20 = (ext.contains("OpenGL20") && checkExtension("OpenGL20", GL20.isAvailable(this)));
/* 6414 */     this.OpenGL21 = (ext.contains("OpenGL21") && checkExtension("OpenGL21", GL21.isAvailable(this)));
/* 6415 */     this.OpenGL30 = (ext.contains("OpenGL30") && checkExtension("OpenGL30", GL30.isAvailable(this)));
/* 6416 */     this.OpenGL31 = (ext.contains("OpenGL31") && checkExtension("OpenGL31", GL31.isAvailable(this)));
/* 6417 */     this.OpenGL32 = (ext.contains("OpenGL32") && checkExtension("OpenGL32", GL32.isAvailable(this)));
/* 6418 */     this.OpenGL33 = (ext.contains("OpenGL33") && checkExtension("OpenGL33", GL33.isAvailable(this, fc)));
/* 6419 */     this.OpenGL40 = (ext.contains("OpenGL40") && checkExtension("OpenGL40", GL40.isAvailable(this)));
/* 6420 */     this.OpenGL41 = (ext.contains("OpenGL41") && checkExtension("OpenGL41", GL41.isAvailable(this)));
/* 6421 */     this.OpenGL42 = (ext.contains("OpenGL42") && checkExtension("OpenGL42", GL42.isAvailable(this)));
/* 6422 */     this.OpenGL43 = (ext.contains("OpenGL43") && checkExtension("OpenGL43", GL43.isAvailable(this)));
/* 6423 */     this.OpenGL44 = (ext.contains("OpenGL44") && checkExtension("OpenGL44", GL44.isAvailable(this)));
/* 6424 */     this.OpenGL45 = (ext.contains("OpenGL45") && checkExtension("OpenGL45", GL45.isAvailable(this, ext)));
/* 6425 */     this.OpenGL46 = (ext.contains("OpenGL46") && checkExtension("OpenGL46", GL46.isAvailable(this)));
/* 6426 */     this.GL_AMD_blend_minmax_factor = ext.contains("GL_AMD_blend_minmax_factor");
/* 6427 */     this.GL_AMD_conservative_depth = ext.contains("GL_AMD_conservative_depth");
/* 6428 */     this.GL_AMD_debug_output = (ext.contains("GL_AMD_debug_output") && checkExtension("GL_AMD_debug_output", AMDDebugOutput.isAvailable(this)));
/* 6429 */     this.GL_AMD_depth_clamp_separate = ext.contains("GL_AMD_depth_clamp_separate");
/* 6430 */     this.GL_AMD_draw_buffers_blend = (ext.contains("GL_AMD_draw_buffers_blend") && checkExtension("GL_AMD_draw_buffers_blend", AMDDrawBuffersBlend.isAvailable(this)));
/* 6431 */     this.GL_AMD_framebuffer_multisample_advanced = (ext.contains("GL_AMD_framebuffer_multisample_advanced") && checkExtension("GL_AMD_framebuffer_multisample_advanced", AMDFramebufferMultisampleAdvanced.isAvailable(this)));
/* 6432 */     this.GL_AMD_gcn_shader = ext.contains("GL_AMD_gcn_shader");
/* 6433 */     this.GL_AMD_gpu_shader_half_float = ext.contains("GL_AMD_gpu_shader_half_float");
/* 6434 */     this.GL_AMD_gpu_shader_half_float_fetch = ext.contains("GL_AMD_gpu_shader_half_float_fetch");
/* 6435 */     this.GL_AMD_gpu_shader_int16 = ext.contains("GL_AMD_gpu_shader_int16");
/* 6436 */     this.GL_AMD_gpu_shader_int64 = (ext.contains("GL_AMD_gpu_shader_int64") && checkExtension("GL_AMD_gpu_shader_int64", AMDGPUShaderInt64.isAvailable(this, ext)));
/* 6437 */     this.GL_AMD_interleaved_elements = (ext.contains("GL_AMD_interleaved_elements") && checkExtension("GL_AMD_interleaved_elements", AMDInterleavedElements.isAvailable(this)));
/* 6438 */     this.GL_AMD_occlusion_query_event = (ext.contains("GL_AMD_occlusion_query_event") && checkExtension("GL_AMD_occlusion_query_event", AMDOcclusionQueryEvent.isAvailable(this)));
/* 6439 */     this.GL_AMD_performance_monitor = (ext.contains("GL_AMD_performance_monitor") && checkExtension("GL_AMD_performance_monitor", AMDPerformanceMonitor.isAvailable(this)));
/* 6440 */     this.GL_AMD_pinned_memory = ext.contains("GL_AMD_pinned_memory");
/* 6441 */     this.GL_AMD_query_buffer_object = ext.contains("GL_AMD_query_buffer_object");
/* 6442 */     this.GL_AMD_sample_positions = (ext.contains("GL_AMD_sample_positions") && checkExtension("GL_AMD_sample_positions", AMDSamplePositions.isAvailable(this)));
/* 6443 */     this.GL_AMD_seamless_cubemap_per_texture = ext.contains("GL_AMD_seamless_cubemap_per_texture");
/* 6444 */     this.GL_AMD_shader_atomic_counter_ops = ext.contains("GL_AMD_shader_atomic_counter_ops");
/* 6445 */     this.GL_AMD_shader_ballot = ext.contains("GL_AMD_shader_ballot");
/* 6446 */     this.GL_AMD_shader_explicit_vertex_parameter = ext.contains("GL_AMD_shader_explicit_vertex_parameter");
/* 6447 */     this.GL_AMD_shader_image_load_store_lod = ext.contains("GL_AMD_shader_image_load_store_lod");
/* 6448 */     this.GL_AMD_shader_stencil_export = ext.contains("GL_AMD_shader_stencil_export");
/* 6449 */     this.GL_AMD_shader_trinary_minmax = ext.contains("GL_AMD_shader_trinary_minmax");
/* 6450 */     this.GL_AMD_sparse_texture = (ext.contains("GL_AMD_sparse_texture") && checkExtension("GL_AMD_sparse_texture", AMDSparseTexture.isAvailable(this)));
/* 6451 */     this.GL_AMD_stencil_operation_extended = (ext.contains("GL_AMD_stencil_operation_extended") && checkExtension("GL_AMD_stencil_operation_extended", AMDStencilOperationExtended.isAvailable(this)));
/* 6452 */     this.GL_AMD_texture_gather_bias_lod = ext.contains("GL_AMD_texture_gather_bias_lod");
/* 6453 */     this.GL_AMD_texture_texture4 = ext.contains("GL_AMD_texture_texture4");
/* 6454 */     this.GL_AMD_transform_feedback3_lines_triangles = ext.contains("GL_AMD_transform_feedback3_lines_triangles");
/* 6455 */     this.GL_AMD_transform_feedback4 = ext.contains("GL_AMD_transform_feedback4");
/* 6456 */     this.GL_AMD_vertex_shader_layer = ext.contains("GL_AMD_vertex_shader_layer");
/* 6457 */     this.GL_AMD_vertex_shader_tessellator = (ext.contains("GL_AMD_vertex_shader_tessellator") && checkExtension("GL_AMD_vertex_shader_tessellator", AMDVertexShaderTessellator.isAvailable(this)));
/* 6458 */     this.GL_AMD_vertex_shader_viewport_index = ext.contains("GL_AMD_vertex_shader_viewport_index");
/* 6459 */     this.GL_ARB_arrays_of_arrays = ext.contains("GL_ARB_arrays_of_arrays");
/* 6460 */     this.GL_ARB_base_instance = (ext.contains("GL_ARB_base_instance") && checkExtension("GL_ARB_base_instance", ARBBaseInstance.isAvailable(this)));
/* 6461 */     this.GL_ARB_bindless_texture = (ext.contains("GL_ARB_bindless_texture") && checkExtension("GL_ARB_bindless_texture", ARBBindlessTexture.isAvailable(this)));
/* 6462 */     this.GL_ARB_blend_func_extended = (ext.contains("GL_ARB_blend_func_extended") && checkExtension("GL_ARB_blend_func_extended", ARBBlendFuncExtended.isAvailable(this)));
/* 6463 */     this.GL_ARB_buffer_storage = (ext.contains("GL_ARB_buffer_storage") && checkExtension("GL_ARB_buffer_storage", ARBBufferStorage.isAvailable(this, ext)));
/* 6464 */     this.GL_ARB_cl_event = (ext.contains("GL_ARB_cl_event") && checkExtension("GL_ARB_cl_event", ARBCLEvent.isAvailable(this)));
/* 6465 */     this.GL_ARB_clear_buffer_object = (ext.contains("GL_ARB_clear_buffer_object") && checkExtension("GL_ARB_clear_buffer_object", ARBClearBufferObject.isAvailable(this, ext)));
/* 6466 */     this.GL_ARB_clear_texture = (ext.contains("GL_ARB_clear_texture") && checkExtension("GL_ARB_clear_texture", ARBClearTexture.isAvailable(this)));
/* 6467 */     this.GL_ARB_clip_control = (ext.contains("GL_ARB_clip_control") && checkExtension("GL_ARB_clip_control", ARBClipControl.isAvailable(this)));
/* 6468 */     this.GL_ARB_color_buffer_float = (ext.contains("GL_ARB_color_buffer_float") && checkExtension("GL_ARB_color_buffer_float", ARBColorBufferFloat.isAvailable(this)));
/* 6469 */     this.GL_ARB_compatibility = ext.contains("GL_ARB_compatibility");
/* 6470 */     this.GL_ARB_compressed_texture_pixel_storage = ext.contains("GL_ARB_compressed_texture_pixel_storage");
/* 6471 */     this.GL_ARB_compute_shader = (ext.contains("GL_ARB_compute_shader") && checkExtension("GL_ARB_compute_shader", ARBComputeShader.isAvailable(this)));
/* 6472 */     this.GL_ARB_compute_variable_group_size = (ext.contains("GL_ARB_compute_variable_group_size") && checkExtension("GL_ARB_compute_variable_group_size", ARBComputeVariableGroupSize.isAvailable(this)));
/* 6473 */     this.GL_ARB_conditional_render_inverted = ext.contains("GL_ARB_conditional_render_inverted");
/* 6474 */     this.GL_ARB_conservative_depth = ext.contains("GL_ARB_conservative_depth");
/* 6475 */     this.GL_ARB_copy_buffer = (ext.contains("GL_ARB_copy_buffer") && checkExtension("GL_ARB_copy_buffer", ARBCopyBuffer.isAvailable(this)));
/* 6476 */     this.GL_ARB_copy_image = (ext.contains("GL_ARB_copy_image") && checkExtension("GL_ARB_copy_image", ARBCopyImage.isAvailable(this)));
/* 6477 */     this.GL_ARB_cull_distance = ext.contains("GL_ARB_cull_distance");
/* 6478 */     this.GL_ARB_debug_output = (ext.contains("GL_ARB_debug_output") && checkExtension("GL_ARB_debug_output", ARBDebugOutput.isAvailable(this)));
/* 6479 */     this.GL_ARB_depth_buffer_float = ext.contains("GL_ARB_depth_buffer_float");
/* 6480 */     this.GL_ARB_depth_clamp = ext.contains("GL_ARB_depth_clamp");
/* 6481 */     this.GL_ARB_depth_texture = ext.contains("GL_ARB_depth_texture");
/* 6482 */     this.GL_ARB_derivative_control = ext.contains("GL_ARB_derivative_control");
/* 6483 */     this.GL_ARB_direct_state_access = (ext.contains("GL_ARB_direct_state_access") && checkExtension("GL_ARB_direct_state_access", ARBDirectStateAccess.isAvailable(this, ext)));
/* 6484 */     this.GL_ARB_draw_buffers = (ext.contains("GL_ARB_draw_buffers") && checkExtension("GL_ARB_draw_buffers", ARBDrawBuffers.isAvailable(this)));
/* 6485 */     this.GL_ARB_draw_buffers_blend = (ext.contains("GL_ARB_draw_buffers_blend") && checkExtension("GL_ARB_draw_buffers_blend", ARBDrawBuffersBlend.isAvailable(this)));
/* 6486 */     this.GL_ARB_draw_elements_base_vertex = (ext.contains("GL_ARB_draw_elements_base_vertex") && checkExtension("GL_ARB_draw_elements_base_vertex", ARBDrawElementsBaseVertex.isAvailable(this)));
/* 6487 */     this.GL_ARB_draw_indirect = (ext.contains("GL_ARB_draw_indirect") && checkExtension("GL_ARB_draw_indirect", ARBDrawIndirect.isAvailable(this)));
/* 6488 */     this.GL_ARB_draw_instanced = (ext.contains("GL_ARB_draw_instanced") && checkExtension("GL_ARB_draw_instanced", ARBDrawInstanced.isAvailable(this)));
/* 6489 */     this.GL_ARB_enhanced_layouts = ext.contains("GL_ARB_enhanced_layouts");
/* 6490 */     this.GL_ARB_ES2_compatibility = (ext.contains("GL_ARB_ES2_compatibility") && checkExtension("GL_ARB_ES2_compatibility", ARBES2Compatibility.isAvailable(this)));
/* 6491 */     this.GL_ARB_ES3_1_compatibility = (ext.contains("GL_ARB_ES3_1_compatibility") && checkExtension("GL_ARB_ES3_1_compatibility", ARBES31Compatibility.isAvailable(this)));
/* 6492 */     this.GL_ARB_ES3_2_compatibility = (ext.contains("GL_ARB_ES3_2_compatibility") && checkExtension("GL_ARB_ES3_2_compatibility", ARBES32Compatibility.isAvailable(this)));
/* 6493 */     this.GL_ARB_ES3_compatibility = ext.contains("GL_ARB_ES3_compatibility");
/* 6494 */     this.GL_ARB_explicit_attrib_location = ext.contains("GL_ARB_explicit_attrib_location");
/* 6495 */     this.GL_ARB_explicit_uniform_location = ext.contains("GL_ARB_explicit_uniform_location");
/* 6496 */     this.GL_ARB_fragment_coord_conventions = ext.contains("GL_ARB_fragment_coord_conventions");
/* 6497 */     this.GL_ARB_fragment_layer_viewport = ext.contains("GL_ARB_fragment_layer_viewport");
/* 6498 */     this.GL_ARB_fragment_program = ext.contains("GL_ARB_fragment_program");
/* 6499 */     this.GL_ARB_fragment_program_shadow = ext.contains("GL_ARB_fragment_program_shadow");
/* 6500 */     this.GL_ARB_fragment_shader = ext.contains("GL_ARB_fragment_shader");
/* 6501 */     this.GL_ARB_fragment_shader_interlock = ext.contains("GL_ARB_fragment_shader_interlock");
/* 6502 */     this.GL_ARB_framebuffer_no_attachments = (ext.contains("GL_ARB_framebuffer_no_attachments") && checkExtension("GL_ARB_framebuffer_no_attachments", ARBFramebufferNoAttachments.isAvailable(this, ext)));
/* 6503 */     this.GL_ARB_framebuffer_object = (ext.contains("GL_ARB_framebuffer_object") && checkExtension("GL_ARB_framebuffer_object", ARBFramebufferObject.isAvailable(this)));
/* 6504 */     this.GL_ARB_framebuffer_sRGB = ext.contains("GL_ARB_framebuffer_sRGB");
/* 6505 */     this.GL_ARB_geometry_shader4 = (ext.contains("GL_ARB_geometry_shader4") && checkExtension("GL_ARB_geometry_shader4", ARBGeometryShader4.isAvailable(this)));
/* 6506 */     this.GL_ARB_get_program_binary = (ext.contains("GL_ARB_get_program_binary") && checkExtension("GL_ARB_get_program_binary", ARBGetProgramBinary.isAvailable(this)));
/* 6507 */     this.GL_ARB_get_texture_sub_image = (ext.contains("GL_ARB_get_texture_sub_image") && checkExtension("GL_ARB_get_texture_sub_image", ARBGetTextureSubImage.isAvailable(this)));
/* 6508 */     this.GL_ARB_gl_spirv = (ext.contains("GL_ARB_gl_spirv") && checkExtension("GL_ARB_gl_spirv", ARBGLSPIRV.isAvailable(this)));
/* 6509 */     this.GL_ARB_gpu_shader5 = ext.contains("GL_ARB_gpu_shader5");
/* 6510 */     this.GL_ARB_gpu_shader_fp64 = (ext.contains("GL_ARB_gpu_shader_fp64") && checkExtension("GL_ARB_gpu_shader_fp64", ARBGPUShaderFP64.isAvailable(this, ext)));
/* 6511 */     this.GL_ARB_gpu_shader_int64 = (ext.contains("GL_ARB_gpu_shader_int64") && checkExtension("GL_ARB_gpu_shader_int64", ARBGPUShaderInt64.isAvailable(this)));
/* 6512 */     this.GL_ARB_half_float_pixel = ext.contains("GL_ARB_half_float_pixel");
/* 6513 */     this.GL_ARB_half_float_vertex = ext.contains("GL_ARB_half_float_vertex");
/* 6514 */     this.GL_ARB_imaging = (ext.contains("GL_ARB_imaging") && checkExtension("GL_ARB_imaging", ARBImaging.isAvailable(this, fc)));
/* 6515 */     this.GL_ARB_indirect_parameters = (ext.contains("GL_ARB_indirect_parameters") && checkExtension("GL_ARB_indirect_parameters", ARBIndirectParameters.isAvailable(this)));
/* 6516 */     this.GL_ARB_instanced_arrays = (ext.contains("GL_ARB_instanced_arrays") && checkExtension("GL_ARB_instanced_arrays", ARBInstancedArrays.isAvailable(this, ext)));
/* 6517 */     this.GL_ARB_internalformat_query = (ext.contains("GL_ARB_internalformat_query") && checkExtension("GL_ARB_internalformat_query", ARBInternalformatQuery.isAvailable(this)));
/* 6518 */     this.GL_ARB_internalformat_query2 = (ext.contains("GL_ARB_internalformat_query2") && checkExtension("GL_ARB_internalformat_query2", ARBInternalformatQuery2.isAvailable(this)));
/* 6519 */     this.GL_ARB_invalidate_subdata = (ext.contains("GL_ARB_invalidate_subdata") && checkExtension("GL_ARB_invalidate_subdata", ARBInvalidateSubdata.isAvailable(this)));
/* 6520 */     this.GL_ARB_map_buffer_alignment = ext.contains("GL_ARB_map_buffer_alignment");
/* 6521 */     this.GL_ARB_map_buffer_range = (ext.contains("GL_ARB_map_buffer_range") && checkExtension("GL_ARB_map_buffer_range", ARBMapBufferRange.isAvailable(this)));
/* 6522 */     this.GL_ARB_matrix_palette = (ext.contains("GL_ARB_matrix_palette") && checkExtension("GL_ARB_matrix_palette", ARBMatrixPalette.isAvailable(this)));
/* 6523 */     this.GL_ARB_multi_bind = (ext.contains("GL_ARB_multi_bind") && checkExtension("GL_ARB_multi_bind", ARBMultiBind.isAvailable(this)));
/* 6524 */     this.GL_ARB_multi_draw_indirect = (ext.contains("GL_ARB_multi_draw_indirect") && checkExtension("GL_ARB_multi_draw_indirect", ARBMultiDrawIndirect.isAvailable(this)));
/* 6525 */     this.GL_ARB_multisample = (ext.contains("GL_ARB_multisample") && checkExtension("GL_ARB_multisample", ARBMultisample.isAvailable(this)));
/* 6526 */     this.GL_ARB_multitexture = (ext.contains("GL_ARB_multitexture") && checkExtension("GL_ARB_multitexture", ARBMultitexture.isAvailable(this)));
/* 6527 */     this.GL_ARB_occlusion_query = (ext.contains("GL_ARB_occlusion_query") && checkExtension("GL_ARB_occlusion_query", ARBOcclusionQuery.isAvailable(this)));
/* 6528 */     this.GL_ARB_occlusion_query2 = ext.contains("GL_ARB_occlusion_query2");
/* 6529 */     this.GL_ARB_parallel_shader_compile = (ext.contains("GL_ARB_parallel_shader_compile") && checkExtension("GL_ARB_parallel_shader_compile", ARBParallelShaderCompile.isAvailable(this)));
/* 6530 */     this.GL_ARB_pipeline_statistics_query = ext.contains("GL_ARB_pipeline_statistics_query");
/* 6531 */     this.GL_ARB_pixel_buffer_object = ext.contains("GL_ARB_pixel_buffer_object");
/* 6532 */     this.GL_ARB_point_parameters = (ext.contains("GL_ARB_point_parameters") && checkExtension("GL_ARB_point_parameters", ARBPointParameters.isAvailable(this)));
/* 6533 */     this.GL_ARB_point_sprite = ext.contains("GL_ARB_point_sprite");
/* 6534 */     this.GL_ARB_polygon_offset_clamp = (ext.contains("GL_ARB_polygon_offset_clamp") && checkExtension("GL_ARB_polygon_offset_clamp", ARBPolygonOffsetClamp.isAvailable(this)));
/* 6535 */     this.GL_ARB_post_depth_coverage = ext.contains("GL_ARB_post_depth_coverage");
/* 6536 */     this.GL_ARB_program_interface_query = (ext.contains("GL_ARB_program_interface_query") && checkExtension("GL_ARB_program_interface_query", ARBProgramInterfaceQuery.isAvailable(this)));
/* 6537 */     this.GL_ARB_provoking_vertex = (ext.contains("GL_ARB_provoking_vertex") && checkExtension("GL_ARB_provoking_vertex", ARBProvokingVertex.isAvailable(this)));
/* 6538 */     this.GL_ARB_query_buffer_object = ext.contains("GL_ARB_query_buffer_object");
/* 6539 */     this.GL_ARB_robust_buffer_access_behavior = ext.contains("GL_ARB_robust_buffer_access_behavior");
/* 6540 */     this.GL_ARB_robustness = (ext.contains("GL_ARB_robustness") && checkExtension("GL_ARB_robustness", ARBRobustness.isAvailable(this, ext)));
/* 6541 */     this.GL_ARB_robustness_application_isolation = ext.contains("GL_ARB_robustness_application_isolation");
/* 6542 */     this.GL_ARB_robustness_share_group_isolation = ext.contains("GL_ARB_robustness_share_group_isolation");
/* 6543 */     this.GL_ARB_sample_locations = (ext.contains("GL_ARB_sample_locations") && checkExtension("GL_ARB_sample_locations", ARBSampleLocations.isAvailable(this)));
/* 6544 */     this.GL_ARB_sample_shading = (ext.contains("GL_ARB_sample_shading") && checkExtension("GL_ARB_sample_shading", ARBSampleShading.isAvailable(this)));
/* 6545 */     this.GL_ARB_sampler_objects = (ext.contains("GL_ARB_sampler_objects") && checkExtension("GL_ARB_sampler_objects", ARBSamplerObjects.isAvailable(this)));
/* 6546 */     this.GL_ARB_seamless_cube_map = ext.contains("GL_ARB_seamless_cube_map");
/* 6547 */     this.GL_ARB_seamless_cubemap_per_texture = ext.contains("GL_ARB_seamless_cubemap_per_texture");
/* 6548 */     this.GL_ARB_separate_shader_objects = (ext.contains("GL_ARB_separate_shader_objects") && checkExtension("GL_ARB_separate_shader_objects", ARBSeparateShaderObjects.isAvailable(this)));
/* 6549 */     this.GL_ARB_shader_atomic_counter_ops = ext.contains("GL_ARB_shader_atomic_counter_ops");
/* 6550 */     this.GL_ARB_shader_atomic_counters = (ext.contains("GL_ARB_shader_atomic_counters") && checkExtension("GL_ARB_shader_atomic_counters", ARBShaderAtomicCounters.isAvailable(this)));
/* 6551 */     this.GL_ARB_shader_ballot = ext.contains("GL_ARB_shader_ballot");
/* 6552 */     this.GL_ARB_shader_bit_encoding = ext.contains("GL_ARB_shader_bit_encoding");
/* 6553 */     this.GL_ARB_shader_clock = ext.contains("GL_ARB_shader_clock");
/* 6554 */     this.GL_ARB_shader_draw_parameters = ext.contains("GL_ARB_shader_draw_parameters");
/* 6555 */     this.GL_ARB_shader_group_vote = ext.contains("GL_ARB_shader_group_vote");
/* 6556 */     this.GL_ARB_shader_image_load_store = (ext.contains("GL_ARB_shader_image_load_store") && checkExtension("GL_ARB_shader_image_load_store", ARBShaderImageLoadStore.isAvailable(this)));
/* 6557 */     this.GL_ARB_shader_image_size = ext.contains("GL_ARB_shader_image_size");
/* 6558 */     this.GL_ARB_shader_objects = (ext.contains("GL_ARB_shader_objects") && checkExtension("GL_ARB_shader_objects", ARBShaderObjects.isAvailable(this)));
/* 6559 */     this.GL_ARB_shader_precision = ext.contains("GL_ARB_shader_precision");
/* 6560 */     this.GL_ARB_shader_stencil_export = ext.contains("GL_ARB_shader_stencil_export");
/* 6561 */     this.GL_ARB_shader_storage_buffer_object = (ext.contains("GL_ARB_shader_storage_buffer_object") && checkExtension("GL_ARB_shader_storage_buffer_object", ARBShaderStorageBufferObject.isAvailable(this)));
/* 6562 */     this.GL_ARB_shader_subroutine = (ext.contains("GL_ARB_shader_subroutine") && checkExtension("GL_ARB_shader_subroutine", ARBShaderSubroutine.isAvailable(this)));
/* 6563 */     this.GL_ARB_shader_texture_image_samples = ext.contains("GL_ARB_shader_texture_image_samples");
/* 6564 */     this.GL_ARB_shader_texture_lod = ext.contains("GL_ARB_shader_texture_lod");
/* 6565 */     this.GL_ARB_shader_viewport_layer_array = ext.contains("GL_ARB_shader_viewport_layer_array");
/* 6566 */     this.GL_ARB_shading_language_100 = ext.contains("GL_ARB_shading_language_100");
/* 6567 */     this.GL_ARB_shading_language_420pack = ext.contains("GL_ARB_shading_language_420pack");
/* 6568 */     this.GL_ARB_shading_language_include = (ext.contains("GL_ARB_shading_language_include") && checkExtension("GL_ARB_shading_language_include", ARBShadingLanguageInclude.isAvailable(this)));
/* 6569 */     this.GL_ARB_shading_language_packing = ext.contains("GL_ARB_shading_language_packing");
/* 6570 */     this.GL_ARB_shadow = ext.contains("GL_ARB_shadow");
/* 6571 */     this.GL_ARB_shadow_ambient = ext.contains("GL_ARB_shadow_ambient");
/* 6572 */     this.GL_ARB_sparse_buffer = (ext.contains("GL_ARB_sparse_buffer") && checkExtension("GL_ARB_sparse_buffer", ARBSparseBuffer.isAvailable(this, ext)));
/* 6573 */     this.GL_ARB_sparse_texture = (ext.contains("GL_ARB_sparse_texture") && checkExtension("GL_ARB_sparse_texture", ARBSparseTexture.isAvailable(this, ext)));
/* 6574 */     this.GL_ARB_sparse_texture2 = ext.contains("GL_ARB_sparse_texture2");
/* 6575 */     this.GL_ARB_sparse_texture_clamp = ext.contains("GL_ARB_sparse_texture_clamp");
/* 6576 */     this.GL_ARB_spirv_extensions = ext.contains("GL_ARB_spirv_extensions");
/* 6577 */     this.GL_ARB_stencil_texturing = ext.contains("GL_ARB_stencil_texturing");
/* 6578 */     this.GL_ARB_sync = (ext.contains("GL_ARB_sync") && checkExtension("GL_ARB_sync", ARBSync.isAvailable(this)));
/* 6579 */     this.GL_ARB_tessellation_shader = (ext.contains("GL_ARB_tessellation_shader") && checkExtension("GL_ARB_tessellation_shader", ARBTessellationShader.isAvailable(this)));
/* 6580 */     this.GL_ARB_texture_barrier = (ext.contains("GL_ARB_texture_barrier") && checkExtension("GL_ARB_texture_barrier", ARBTextureBarrier.isAvailable(this)));
/* 6581 */     this.GL_ARB_texture_border_clamp = ext.contains("GL_ARB_texture_border_clamp");
/* 6582 */     this.GL_ARB_texture_buffer_object = (ext.contains("GL_ARB_texture_buffer_object") && checkExtension("GL_ARB_texture_buffer_object", ARBTextureBufferObject.isAvailable(this)));
/* 6583 */     this.GL_ARB_texture_buffer_object_rgb32 = ext.contains("GL_ARB_texture_buffer_object_rgb32");
/* 6584 */     this.GL_ARB_texture_buffer_range = (ext.contains("GL_ARB_texture_buffer_range") && checkExtension("GL_ARB_texture_buffer_range", ARBTextureBufferRange.isAvailable(this, ext)));
/* 6585 */     this.GL_ARB_texture_compression = (ext.contains("GL_ARB_texture_compression") && checkExtension("GL_ARB_texture_compression", ARBTextureCompression.isAvailable(this)));
/* 6586 */     this.GL_ARB_texture_compression_bptc = ext.contains("GL_ARB_texture_compression_bptc");
/* 6587 */     this.GL_ARB_texture_compression_rgtc = ext.contains("GL_ARB_texture_compression_rgtc");
/* 6588 */     this.GL_ARB_texture_cube_map = ext.contains("GL_ARB_texture_cube_map");
/* 6589 */     this.GL_ARB_texture_cube_map_array = ext.contains("GL_ARB_texture_cube_map_array");
/* 6590 */     this.GL_ARB_texture_env_add = ext.contains("GL_ARB_texture_env_add");
/* 6591 */     this.GL_ARB_texture_env_combine = ext.contains("GL_ARB_texture_env_combine");
/* 6592 */     this.GL_ARB_texture_env_crossbar = ext.contains("GL_ARB_texture_env_crossbar");
/* 6593 */     this.GL_ARB_texture_env_dot3 = ext.contains("GL_ARB_texture_env_dot3");
/* 6594 */     this.GL_ARB_texture_filter_anisotropic = ext.contains("GL_ARB_texture_filter_anisotropic");
/* 6595 */     this.GL_ARB_texture_filter_minmax = ext.contains("GL_ARB_texture_filter_minmax");
/* 6596 */     this.GL_ARB_texture_float = ext.contains("GL_ARB_texture_float");
/* 6597 */     this.GL_ARB_texture_gather = ext.contains("GL_ARB_texture_gather");
/* 6598 */     this.GL_ARB_texture_mirror_clamp_to_edge = ext.contains("GL_ARB_texture_mirror_clamp_to_edge");
/* 6599 */     this.GL_ARB_texture_mirrored_repeat = ext.contains("GL_ARB_texture_mirrored_repeat");
/* 6600 */     this.GL_ARB_texture_multisample = (ext.contains("GL_ARB_texture_multisample") && checkExtension("GL_ARB_texture_multisample", ARBTextureMultisample.isAvailable(this)));
/* 6601 */     this.GL_ARB_texture_non_power_of_two = ext.contains("GL_ARB_texture_non_power_of_two");
/* 6602 */     this.GL_ARB_texture_query_levels = ext.contains("GL_ARB_texture_query_levels");
/* 6603 */     this.GL_ARB_texture_query_lod = ext.contains("GL_ARB_texture_query_lod");
/* 6604 */     this.GL_ARB_texture_rectangle = ext.contains("GL_ARB_texture_rectangle");
/* 6605 */     this.GL_ARB_texture_rg = ext.contains("GL_ARB_texture_rg");
/* 6606 */     this.GL_ARB_texture_rgb10_a2ui = ext.contains("GL_ARB_texture_rgb10_a2ui");
/* 6607 */     this.GL_ARB_texture_stencil8 = ext.contains("GL_ARB_texture_stencil8");
/* 6608 */     this.GL_ARB_texture_storage = (ext.contains("GL_ARB_texture_storage") && checkExtension("GL_ARB_texture_storage", ARBTextureStorage.isAvailable(this, ext)));
/* 6609 */     this.GL_ARB_texture_storage_multisample = (ext.contains("GL_ARB_texture_storage_multisample") && checkExtension("GL_ARB_texture_storage_multisample", ARBTextureStorageMultisample.isAvailable(this, ext)));
/* 6610 */     this.GL_ARB_texture_swizzle = ext.contains("GL_ARB_texture_swizzle");
/* 6611 */     this.GL_ARB_texture_view = (ext.contains("GL_ARB_texture_view") && checkExtension("GL_ARB_texture_view", ARBTextureView.isAvailable(this)));
/* 6612 */     this.GL_ARB_timer_query = (ext.contains("GL_ARB_timer_query") && checkExtension("GL_ARB_timer_query", ARBTimerQuery.isAvailable(this)));
/* 6613 */     this.GL_ARB_transform_feedback2 = (ext.contains("GL_ARB_transform_feedback2") && checkExtension("GL_ARB_transform_feedback2", ARBTransformFeedback2.isAvailable(this)));
/* 6614 */     this.GL_ARB_transform_feedback3 = (ext.contains("GL_ARB_transform_feedback3") && checkExtension("GL_ARB_transform_feedback3", ARBTransformFeedback3.isAvailable(this)));
/* 6615 */     this.GL_ARB_transform_feedback_instanced = (ext.contains("GL_ARB_transform_feedback_instanced") && checkExtension("GL_ARB_transform_feedback_instanced", ARBTransformFeedbackInstanced.isAvailable(this)));
/* 6616 */     this.GL_ARB_transform_feedback_overflow_query = ext.contains("GL_ARB_transform_feedback_overflow_query");
/* 6617 */     this.GL_ARB_transpose_matrix = (ext.contains("GL_ARB_transpose_matrix") && checkExtension("GL_ARB_transpose_matrix", ARBTransposeMatrix.isAvailable(this)));
/* 6618 */     this.GL_ARB_uniform_buffer_object = (ext.contains("GL_ARB_uniform_buffer_object") && checkExtension("GL_ARB_uniform_buffer_object", ARBUniformBufferObject.isAvailable(this)));
/* 6619 */     this.GL_ARB_vertex_array_bgra = ext.contains("GL_ARB_vertex_array_bgra");
/* 6620 */     this.GL_ARB_vertex_array_object = (ext.contains("GL_ARB_vertex_array_object") && checkExtension("GL_ARB_vertex_array_object", ARBVertexArrayObject.isAvailable(this)));
/* 6621 */     this.GL_ARB_vertex_attrib_64bit = (ext.contains("GL_ARB_vertex_attrib_64bit") && checkExtension("GL_ARB_vertex_attrib_64bit", ARBVertexAttrib64Bit.isAvailable(this, ext)));
/* 6622 */     this.GL_ARB_vertex_attrib_binding = (ext.contains("GL_ARB_vertex_attrib_binding") && checkExtension("GL_ARB_vertex_attrib_binding", ARBVertexAttribBinding.isAvailable(this, ext)));
/* 6623 */     this.GL_ARB_vertex_blend = (ext.contains("GL_ARB_vertex_blend") && checkExtension("GL_ARB_vertex_blend", ARBVertexBlend.isAvailable(this)));
/* 6624 */     this.GL_ARB_vertex_buffer_object = (ext.contains("GL_ARB_vertex_buffer_object") && checkExtension("GL_ARB_vertex_buffer_object", ARBVertexBufferObject.isAvailable(this)));
/* 6625 */     this.GL_ARB_vertex_program = (ext.contains("GL_ARB_vertex_program") && checkExtension("GL_ARB_vertex_program", ARBVertexProgram.isAvailable(this)));
/* 6626 */     this.GL_ARB_vertex_shader = (ext.contains("GL_ARB_vertex_shader") && checkExtension("GL_ARB_vertex_shader", ARBVertexShader.isAvailable(this)));
/* 6627 */     this.GL_ARB_vertex_type_10f_11f_11f_rev = ext.contains("GL_ARB_vertex_type_10f_11f_11f_rev");
/* 6628 */     this.GL_ARB_vertex_type_2_10_10_10_rev = (ext.contains("GL_ARB_vertex_type_2_10_10_10_rev") && checkExtension("GL_ARB_vertex_type_2_10_10_10_rev", ARBVertexType2_10_10_10_REV.isAvailable(this, fc)));
/* 6629 */     this.GL_ARB_viewport_array = (ext.contains("GL_ARB_viewport_array") && checkExtension("GL_ARB_viewport_array", ARBViewportArray.isAvailable(this)));
/* 6630 */     this.GL_ARB_window_pos = (ext.contains("GL_ARB_window_pos") && checkExtension("GL_ARB_window_pos", ARBWindowPos.isAvailable(this)));
/* 6631 */     this.GL_ATI_meminfo = ext.contains("GL_ATI_meminfo");
/* 6632 */     this.GL_ATI_shader_texture_lod = ext.contains("GL_ATI_shader_texture_lod");
/* 6633 */     this.GL_ATI_texture_compression_3dc = ext.contains("GL_ATI_texture_compression_3dc");
/* 6634 */     this.GL_EXT_422_pixels = ext.contains("GL_EXT_422_pixels");
/* 6635 */     this.GL_EXT_abgr = ext.contains("GL_EXT_abgr");
/* 6636 */     this.GL_EXT_bgra = ext.contains("GL_EXT_bgra");
/* 6637 */     this.GL_EXT_bindable_uniform = (ext.contains("GL_EXT_bindable_uniform") && checkExtension("GL_EXT_bindable_uniform", EXTBindableUniform.isAvailable(this)));
/* 6638 */     this.GL_EXT_blend_color = (ext.contains("GL_EXT_blend_color") && checkExtension("GL_EXT_blend_color", EXTBlendColor.isAvailable(this)));
/* 6639 */     this.GL_EXT_blend_equation_separate = (ext.contains("GL_EXT_blend_equation_separate") && checkExtension("GL_EXT_blend_equation_separate", EXTBlendEquationSeparate.isAvailable(this)));
/* 6640 */     this.GL_EXT_blend_func_separate = (ext.contains("GL_EXT_blend_func_separate") && checkExtension("GL_EXT_blend_func_separate", EXTBlendFuncSeparate.isAvailable(this)));
/* 6641 */     this.GL_EXT_blend_minmax = (ext.contains("GL_EXT_blend_minmax") && checkExtension("GL_EXT_blend_minmax", EXTBlendMinmax.isAvailable(this)));
/* 6642 */     this.GL_EXT_blend_subtract = ext.contains("GL_EXT_blend_subtract");
/* 6643 */     this.GL_EXT_clip_volume_hint = ext.contains("GL_EXT_clip_volume_hint");
/* 6644 */     this.GL_EXT_compiled_vertex_array = (ext.contains("GL_EXT_compiled_vertex_array") && checkExtension("GL_EXT_compiled_vertex_array", EXTCompiledVertexArray.isAvailable(this)));
/* 6645 */     this.GL_EXT_debug_label = (ext.contains("GL_EXT_debug_label") && checkExtension("GL_EXT_debug_label", EXTDebugLabel.isAvailable(this)));
/* 6646 */     this.GL_EXT_debug_marker = (ext.contains("GL_EXT_debug_marker") && checkExtension("GL_EXT_debug_marker", EXTDebugMarker.isAvailable(this)));
/* 6647 */     this.GL_EXT_depth_bounds_test = (ext.contains("GL_EXT_depth_bounds_test") && checkExtension("GL_EXT_depth_bounds_test", EXTDepthBoundsTest.isAvailable(this)));
/* 6648 */     this.GL_EXT_direct_state_access = (ext.contains("GL_EXT_direct_state_access") && checkExtension("GL_EXT_direct_state_access", EXTDirectStateAccess.isAvailable(this, ext)));
/* 6649 */     this.GL_EXT_draw_buffers2 = (ext.contains("GL_EXT_draw_buffers2") && checkExtension("GL_EXT_draw_buffers2", EXTDrawBuffers2.isAvailable(this)));
/* 6650 */     this.GL_EXT_draw_instanced = (ext.contains("GL_EXT_draw_instanced") && checkExtension("GL_EXT_draw_instanced", EXTDrawInstanced.isAvailable(this)));
/* 6651 */     this.GL_EXT_EGL_image_storage = (ext.contains("GL_EXT_EGL_image_storage") && checkExtension("GL_EXT_EGL_image_storage", EXTEGLImageStorage.isAvailable(this, ext)));
/* 6652 */     this.GL_EXT_external_buffer = (ext.contains("GL_EXT_external_buffer") && checkExtension("GL_EXT_external_buffer", EXTExternalBuffer.isAvailable(this, ext)));
/* 6653 */     this.GL_EXT_framebuffer_blit = (ext.contains("GL_EXT_framebuffer_blit") && checkExtension("GL_EXT_framebuffer_blit", EXTFramebufferBlit.isAvailable(this)));
/* 6654 */     this.GL_EXT_framebuffer_multisample = (ext.contains("GL_EXT_framebuffer_multisample") && checkExtension("GL_EXT_framebuffer_multisample", EXTFramebufferMultisample.isAvailable(this)));
/* 6655 */     this.GL_EXT_framebuffer_multisample_blit_scaled = ext.contains("GL_EXT_framebuffer_multisample_blit_scaled");
/* 6656 */     this.GL_EXT_framebuffer_object = (ext.contains("GL_EXT_framebuffer_object") && checkExtension("GL_EXT_framebuffer_object", EXTFramebufferObject.isAvailable(this)));
/* 6657 */     this.GL_EXT_framebuffer_sRGB = ext.contains("GL_EXT_framebuffer_sRGB");
/* 6658 */     this.GL_EXT_geometry_shader4 = (ext.contains("GL_EXT_geometry_shader4") && checkExtension("GL_EXT_geometry_shader4", EXTGeometryShader4.isAvailable(this)));
/* 6659 */     this.GL_EXT_gpu_program_parameters = (ext.contains("GL_EXT_gpu_program_parameters") && checkExtension("GL_EXT_gpu_program_parameters", EXTGPUProgramParameters.isAvailable(this)));
/* 6660 */     this.GL_EXT_gpu_shader4 = (ext.contains("GL_EXT_gpu_shader4") && checkExtension("GL_EXT_gpu_shader4", EXTGPUShader4.isAvailable(this)));
/* 6661 */     this.GL_EXT_memory_object = (ext.contains("GL_EXT_memory_object") && checkExtension("GL_EXT_memory_object", EXTMemoryObject.isAvailable(this, ext)));
/* 6662 */     this.GL_EXT_memory_object_fd = (ext.contains("GL_EXT_memory_object_fd") && checkExtension("GL_EXT_memory_object_fd", EXTMemoryObjectFD.isAvailable(this)));
/* 6663 */     this.GL_EXT_memory_object_win32 = (ext.contains("GL_EXT_memory_object_win32") && checkExtension("GL_EXT_memory_object_win32", EXTMemoryObjectWin32.isAvailable(this)));
/* 6664 */     this.GL_EXT_multiview_tessellation_geometry_shader = ext.contains("GL_EXT_multiview_tessellation_geometry_shader");
/* 6665 */     this.GL_EXT_multiview_texture_multisample = ext.contains("GL_EXT_multiview_texture_multisample");
/* 6666 */     this.GL_EXT_multiview_timer_query = ext.contains("GL_EXT_multiview_timer_query");
/* 6667 */     this.GL_EXT_packed_depth_stencil = ext.contains("GL_EXT_packed_depth_stencil");
/* 6668 */     this.GL_EXT_packed_float = ext.contains("GL_EXT_packed_float");
/* 6669 */     this.GL_EXT_pixel_buffer_object = ext.contains("GL_EXT_pixel_buffer_object");
/* 6670 */     this.GL_EXT_point_parameters = (ext.contains("GL_EXT_point_parameters") && checkExtension("GL_EXT_point_parameters", EXTPointParameters.isAvailable(this)));
/* 6671 */     this.GL_EXT_polygon_offset_clamp = (ext.contains("GL_EXT_polygon_offset_clamp") && checkExtension("GL_EXT_polygon_offset_clamp", EXTPolygonOffsetClamp.isAvailable(this)));
/* 6672 */     this.GL_EXT_post_depth_coverage = ext.contains("GL_EXT_post_depth_coverage");
/* 6673 */     this.GL_EXT_provoking_vertex = (ext.contains("GL_EXT_provoking_vertex") && checkExtension("GL_EXT_provoking_vertex", EXTProvokingVertex.isAvailable(this)));
/* 6674 */     this.GL_EXT_raster_multisample = (ext.contains("GL_EXT_raster_multisample") && checkExtension("GL_EXT_raster_multisample", EXTRasterMultisample.isAvailable(this)));
/* 6675 */     this.GL_EXT_secondary_color = (ext.contains("GL_EXT_secondary_color") && checkExtension("GL_EXT_secondary_color", EXTSecondaryColor.isAvailable(this)));
/* 6676 */     this.GL_EXT_semaphore = (ext.contains("GL_EXT_semaphore") && checkExtension("GL_EXT_semaphore", EXTSemaphore.isAvailable(this)));
/* 6677 */     this.GL_EXT_semaphore_fd = (ext.contains("GL_EXT_semaphore_fd") && checkExtension("GL_EXT_semaphore_fd", EXTSemaphoreFD.isAvailable(this)));
/* 6678 */     this.GL_EXT_semaphore_win32 = (ext.contains("GL_EXT_semaphore_win32") && checkExtension("GL_EXT_semaphore_win32", EXTSemaphoreWin32.isAvailable(this)));
/* 6679 */     this.GL_EXT_separate_shader_objects = (ext.contains("GL_EXT_separate_shader_objects") && checkExtension("GL_EXT_separate_shader_objects", EXTSeparateShaderObjects.isAvailable(this)));
/* 6680 */     this.GL_EXT_shader_framebuffer_fetch = ext.contains("GL_EXT_shader_framebuffer_fetch");
/* 6681 */     this.GL_EXT_shader_framebuffer_fetch_non_coherent = (ext.contains("GL_EXT_shader_framebuffer_fetch_non_coherent") && checkExtension("GL_EXT_shader_framebuffer_fetch_non_coherent", EXTShaderFramebufferFetchNonCoherent.isAvailable(this)));
/* 6682 */     this.GL_EXT_shader_image_load_formatted = ext.contains("GL_EXT_shader_image_load_formatted");
/* 6683 */     this.GL_EXT_shader_image_load_store = (ext.contains("GL_EXT_shader_image_load_store") && checkExtension("GL_EXT_shader_image_load_store", EXTShaderImageLoadStore.isAvailable(this)));
/* 6684 */     this.GL_EXT_shader_integer_mix = ext.contains("GL_EXT_shader_integer_mix");
/* 6685 */     this.GL_EXT_shadow_funcs = ext.contains("GL_EXT_shadow_funcs");
/* 6686 */     this.GL_EXT_shared_texture_palette = ext.contains("GL_EXT_shared_texture_palette");
/* 6687 */     this.GL_EXT_sparse_texture2 = ext.contains("GL_EXT_sparse_texture2");
/* 6688 */     this.GL_EXT_stencil_clear_tag = (ext.contains("GL_EXT_stencil_clear_tag") && checkExtension("GL_EXT_stencil_clear_tag", EXTStencilClearTag.isAvailable(this)));
/* 6689 */     this.GL_EXT_stencil_two_side = (ext.contains("GL_EXT_stencil_two_side") && checkExtension("GL_EXT_stencil_two_side", EXTStencilTwoSide.isAvailable(this)));
/* 6690 */     this.GL_EXT_stencil_wrap = ext.contains("GL_EXT_stencil_wrap");
/* 6691 */     this.GL_EXT_texture_array = (ext.contains("GL_EXT_texture_array") && checkExtension("GL_EXT_texture_array", EXTTextureArray.isAvailable(this)));
/* 6692 */     this.GL_EXT_texture_buffer_object = (ext.contains("GL_EXT_texture_buffer_object") && checkExtension("GL_EXT_texture_buffer_object", EXTTextureBufferObject.isAvailable(this)));
/* 6693 */     this.GL_EXT_texture_compression_latc = ext.contains("GL_EXT_texture_compression_latc");
/* 6694 */     this.GL_EXT_texture_compression_rgtc = ext.contains("GL_EXT_texture_compression_rgtc");
/* 6695 */     this.GL_EXT_texture_compression_s3tc = ext.contains("GL_EXT_texture_compression_s3tc");
/* 6696 */     this.GL_EXT_texture_filter_anisotropic = ext.contains("GL_EXT_texture_filter_anisotropic");
/* 6697 */     this.GL_EXT_texture_filter_minmax = ext.contains("GL_EXT_texture_filter_minmax");
/* 6698 */     this.GL_EXT_texture_integer = (ext.contains("GL_EXT_texture_integer") && checkExtension("GL_EXT_texture_integer", EXTTextureInteger.isAvailable(this)));
/* 6699 */     this.GL_EXT_texture_mirror_clamp = ext.contains("GL_EXT_texture_mirror_clamp");
/* 6700 */     this.GL_EXT_texture_shadow_lod = ext.contains("GL_EXT_texture_shadow_lod");
/* 6701 */     this.GL_EXT_texture_shared_exponent = ext.contains("GL_EXT_texture_shared_exponent");
/* 6702 */     this.GL_EXT_texture_snorm = ext.contains("GL_EXT_texture_snorm");
/* 6703 */     this.GL_EXT_texture_sRGB = ext.contains("GL_EXT_texture_sRGB");
/* 6704 */     this.GL_EXT_texture_sRGB_decode = ext.contains("GL_EXT_texture_sRGB_decode");
/* 6705 */     this.GL_EXT_texture_sRGB_R8 = ext.contains("GL_EXT_texture_sRGB_R8");
/* 6706 */     this.GL_EXT_texture_swizzle = ext.contains("GL_EXT_texture_swizzle");
/* 6707 */     this.GL_EXT_timer_query = (ext.contains("GL_EXT_timer_query") && checkExtension("GL_EXT_timer_query", EXTTimerQuery.isAvailable(this)));
/* 6708 */     this.GL_EXT_transform_feedback = (ext.contains("GL_EXT_transform_feedback") && checkExtension("GL_EXT_transform_feedback", EXTTransformFeedback.isAvailable(this)));
/* 6709 */     this.GL_EXT_vertex_array_bgra = ext.contains("GL_EXT_vertex_array_bgra");
/* 6710 */     this.GL_EXT_vertex_attrib_64bit = (ext.contains("GL_EXT_vertex_attrib_64bit") && checkExtension("GL_EXT_vertex_attrib_64bit", EXTVertexAttrib64bit.isAvailable(this, ext)));
/* 6711 */     this.GL_EXT_win32_keyed_mutex = (ext.contains("GL_EXT_win32_keyed_mutex") && checkExtension("GL_EXT_win32_keyed_mutex", EXTWin32KeyedMutex.isAvailable(this)));
/* 6712 */     this.GL_EXT_window_rectangles = (ext.contains("GL_EXT_window_rectangles") && checkExtension("GL_EXT_window_rectangles", EXTWindowRectangles.isAvailable(this)));
/* 6713 */     this.GL_EXT_x11_sync_object = (ext.contains("GL_EXT_x11_sync_object") && checkExtension("GL_EXT_x11_sync_object", EXTX11SyncObject.isAvailable(this)));
/* 6714 */     this.GL_GREMEDY_frame_terminator = (ext.contains("GL_GREMEDY_frame_terminator") && checkExtension("GL_GREMEDY_frame_terminator", GREMEDYFrameTerminator.isAvailable(this)));
/* 6715 */     this.GL_GREMEDY_string_marker = (ext.contains("GL_GREMEDY_string_marker") && checkExtension("GL_GREMEDY_string_marker", GREMEDYStringMarker.isAvailable(this)));
/* 6716 */     this.GL_INTEL_blackhole_render = ext.contains("GL_INTEL_blackhole_render");
/* 6717 */     this.GL_INTEL_conservative_rasterization = ext.contains("GL_INTEL_conservative_rasterization");
/* 6718 */     this.GL_INTEL_fragment_shader_ordering = ext.contains("GL_INTEL_fragment_shader_ordering");
/* 6719 */     this.GL_INTEL_framebuffer_CMAA = (ext.contains("GL_INTEL_framebuffer_CMAA") && checkExtension("GL_INTEL_framebuffer_CMAA", INTELFramebufferCMAA.isAvailable(this)));
/* 6720 */     this.GL_INTEL_map_texture = (ext.contains("GL_INTEL_map_texture") && checkExtension("GL_INTEL_map_texture", INTELMapTexture.isAvailable(this)));
/* 6721 */     this.GL_INTEL_performance_query = (ext.contains("GL_INTEL_performance_query") && checkExtension("GL_INTEL_performance_query", INTELPerformanceQuery.isAvailable(this)));
/* 6722 */     this.GL_KHR_blend_equation_advanced = (ext.contains("GL_KHR_blend_equation_advanced") && checkExtension("GL_KHR_blend_equation_advanced", KHRBlendEquationAdvanced.isAvailable(this)));
/* 6723 */     this.GL_KHR_blend_equation_advanced_coherent = ext.contains("GL_KHR_blend_equation_advanced_coherent");
/* 6724 */     this.GL_KHR_context_flush_control = ext.contains("GL_KHR_context_flush_control");
/* 6725 */     this.GL_KHR_debug = (ext.contains("GL_KHR_debug") && checkExtension("GL_KHR_debug", KHRDebug.isAvailable(this)));
/* 6726 */     this.GL_KHR_no_error = ext.contains("GL_KHR_no_error");
/* 6727 */     this.GL_KHR_parallel_shader_compile = (ext.contains("GL_KHR_parallel_shader_compile") && checkExtension("GL_KHR_parallel_shader_compile", KHRParallelShaderCompile.isAvailable(this)));
/* 6728 */     this.GL_KHR_robust_buffer_access_behavior = ext.contains("GL_KHR_robust_buffer_access_behavior");
/* 6729 */     this.GL_KHR_robustness = (ext.contains("GL_KHR_robustness") && checkExtension("GL_KHR_robustness", KHRRobustness.isAvailable(this)));
/* 6730 */     this.GL_KHR_shader_subgroup = ext.contains("GL_KHR_shader_subgroup");
/* 6731 */     this.GL_KHR_texture_compression_astc_hdr = ext.contains("GL_KHR_texture_compression_astc_hdr");
/* 6732 */     this.GL_KHR_texture_compression_astc_ldr = ext.contains("GL_KHR_texture_compression_astc_ldr");
/* 6733 */     this.GL_KHR_texture_compression_astc_sliced_3d = ext.contains("GL_KHR_texture_compression_astc_sliced_3d");
/* 6734 */     this.GL_NV_alpha_to_coverage_dither_control = (ext.contains("GL_NV_alpha_to_coverage_dither_control") && checkExtension("GL_NV_alpha_to_coverage_dither_control", NVAlphaToCoverageDitherControl.isAvailable(this)));
/* 6735 */     this.GL_NV_bindless_multi_draw_indirect = (ext.contains("GL_NV_bindless_multi_draw_indirect") && checkExtension("GL_NV_bindless_multi_draw_indirect", NVBindlessMultiDrawIndirect.isAvailable(this)));
/* 6736 */     this.GL_NV_bindless_multi_draw_indirect_count = (ext.contains("GL_NV_bindless_multi_draw_indirect_count") && checkExtension("GL_NV_bindless_multi_draw_indirect_count", NVBindlessMultiDrawIndirectCount.isAvailable(this)));
/* 6737 */     this.GL_NV_bindless_texture = (ext.contains("GL_NV_bindless_texture") && checkExtension("GL_NV_bindless_texture", NVBindlessTexture.isAvailable(this)));
/* 6738 */     this.GL_NV_blend_equation_advanced = (ext.contains("GL_NV_blend_equation_advanced") && checkExtension("GL_NV_blend_equation_advanced", NVBlendEquationAdvanced.isAvailable(this)));
/* 6739 */     this.GL_NV_blend_equation_advanced_coherent = ext.contains("GL_NV_blend_equation_advanced_coherent");
/* 6740 */     this.GL_NV_blend_minmax_factor = ext.contains("GL_NV_blend_minmax_factor");
/* 6741 */     this.GL_NV_blend_square = ext.contains("GL_NV_blend_square");
/* 6742 */     this.GL_NV_clip_space_w_scaling = (ext.contains("GL_NV_clip_space_w_scaling") && checkExtension("GL_NV_clip_space_w_scaling", NVClipSpaceWScaling.isAvailable(this)));
/* 6743 */     this.GL_NV_command_list = (ext.contains("GL_NV_command_list") && checkExtension("GL_NV_command_list", NVCommandList.isAvailable(this)));
/* 6744 */     this.GL_NV_compute_shader_derivatives = ext.contains("GL_NV_compute_shader_derivatives");
/* 6745 */     this.GL_NV_conditional_render = (ext.contains("GL_NV_conditional_render") && checkExtension("GL_NV_conditional_render", NVConditionalRender.isAvailable(this)));
/* 6746 */     this.GL_NV_conservative_raster = (ext.contains("GL_NV_conservative_raster") && checkExtension("GL_NV_conservative_raster", NVConservativeRaster.isAvailable(this)));
/* 6747 */     this.GL_NV_conservative_raster_dilate = (ext.contains("GL_NV_conservative_raster_dilate") && checkExtension("GL_NV_conservative_raster_dilate", NVConservativeRasterDilate.isAvailable(this)));
/* 6748 */     this.GL_NV_conservative_raster_pre_snap = ext.contains("GL_NV_conservative_raster_pre_snap");
/* 6749 */     this.GL_NV_conservative_raster_pre_snap_triangles = (ext.contains("GL_NV_conservative_raster_pre_snap_triangles") && checkExtension("GL_NV_conservative_raster_pre_snap_triangles", NVConservativeRasterPreSnapTriangles.isAvailable(this)));
/* 6750 */     this.GL_NV_conservative_raster_underestimation = ext.contains("GL_NV_conservative_raster_underestimation");
/* 6751 */     this.GL_NV_copy_depth_to_color = ext.contains("GL_NV_copy_depth_to_color");
/* 6752 */     this.GL_NV_copy_image = (ext.contains("GL_NV_copy_image") && checkExtension("GL_NV_copy_image", NVCopyImage.isAvailable(this)));
/* 6753 */     this.GL_NV_deep_texture3D = ext.contains("GL_NV_deep_texture3D");
/* 6754 */     this.GL_NV_depth_buffer_float = (ext.contains("GL_NV_depth_buffer_float") && checkExtension("GL_NV_depth_buffer_float", NVDepthBufferFloat.isAvailable(this)));
/* 6755 */     this.GL_NV_depth_clamp = ext.contains("GL_NV_depth_clamp");
/* 6756 */     this.GL_NV_draw_texture = (ext.contains("GL_NV_draw_texture") && checkExtension("GL_NV_draw_texture", NVDrawTexture.isAvailable(this)));
/* 6757 */     this.GL_NV_draw_vulkan_image = (ext.contains("GL_NV_draw_vulkan_image") && checkExtension("GL_NV_draw_vulkan_image", NVDrawVulkanImage.isAvailable(this)));
/* 6758 */     this.GL_NV_ES3_1_compatibility = ext.contains("GL_NV_ES3_1_compatibility");
/* 6759 */     this.GL_NV_explicit_multisample = (ext.contains("GL_NV_explicit_multisample") && checkExtension("GL_NV_explicit_multisample", NVExplicitMultisample.isAvailable(this)));
/* 6760 */     this.GL_NV_fence = (ext.contains("GL_NV_fence") && checkExtension("GL_NV_fence", NVFence.isAvailable(this)));
/* 6761 */     this.GL_NV_fill_rectangle = ext.contains("GL_NV_fill_rectangle");
/* 6762 */     this.GL_NV_float_buffer = ext.contains("GL_NV_float_buffer");
/* 6763 */     this.GL_NV_fog_distance = ext.contains("GL_NV_fog_distance");
/* 6764 */     this.GL_NV_fragment_coverage_to_color = (ext.contains("GL_NV_fragment_coverage_to_color") && checkExtension("GL_NV_fragment_coverage_to_color", NVFragmentCoverageToColor.isAvailable(this)));
/* 6765 */     this.GL_NV_fragment_program4 = ext.contains("GL_NV_fragment_program4");
/* 6766 */     this.GL_NV_fragment_program_option = ext.contains("GL_NV_fragment_program_option");
/* 6767 */     this.GL_NV_fragment_shader_barycentric = ext.contains("GL_NV_fragment_shader_barycentric");
/* 6768 */     this.GL_NV_fragment_shader_interlock = ext.contains("GL_NV_fragment_shader_interlock");
/* 6769 */     this.GL_NV_framebuffer_mixed_samples = (ext.contains("GL_NV_framebuffer_mixed_samples") && checkExtension("GL_NV_framebuffer_mixed_samples", NVFramebufferMixedSamples.isAvailable(this)));
/* 6770 */     this.GL_NV_framebuffer_multisample_coverage = (ext.contains("GL_NV_framebuffer_multisample_coverage") && checkExtension("GL_NV_framebuffer_multisample_coverage", NVFramebufferMultisampleCoverage.isAvailable(this)));
/* 6771 */     this.GL_NV_geometry_shader4 = ext.contains("GL_NV_geometry_shader4");
/* 6772 */     this.GL_NV_geometry_shader_passthrough = ext.contains("GL_NV_geometry_shader_passthrough");
/* 6773 */     this.GL_NV_gpu_multicast = (ext.contains("GL_NV_gpu_multicast") && checkExtension("GL_NV_gpu_multicast", NVGPUMulticast.isAvailable(this)));
/* 6774 */     this.GL_NV_gpu_shader5 = (ext.contains("GL_NV_gpu_shader5") && checkExtension("GL_NV_gpu_shader5", NVGPUShader5.isAvailable(this, ext)));
/* 6775 */     this.GL_NV_half_float = (ext.contains("GL_NV_half_float") && checkExtension("GL_NV_half_float", NVHalfFloat.isAvailable(this, ext)));
/* 6776 */     this.GL_NV_internalformat_sample_query = (ext.contains("GL_NV_internalformat_sample_query") && checkExtension("GL_NV_internalformat_sample_query", NVInternalformatSampleQuery.isAvailable(this)));
/* 6777 */     this.GL_NV_light_max_exponent = ext.contains("GL_NV_light_max_exponent");
/* 6778 */     this.GL_NV_memory_attachment = (ext.contains("GL_NV_memory_attachment") && checkExtension("GL_NV_memory_attachment", NVMemoryAttachment.isAvailable(this, ext)));
/* 6779 */     this.GL_NV_mesh_shader = (ext.contains("GL_NV_mesh_shader") && checkExtension("GL_NV_mesh_shader", NVMeshShader.isAvailable(this)));
/* 6780 */     this.GL_NV_multisample_coverage = ext.contains("GL_NV_multisample_coverage");
/* 6781 */     this.GL_NV_multisample_filter_hint = ext.contains("GL_NV_multisample_filter_hint");
/* 6782 */     this.GL_NV_packed_depth_stencil = ext.contains("GL_NV_packed_depth_stencil");
/* 6783 */     this.GL_NV_path_rendering = (ext.contains("GL_NV_path_rendering") && checkExtension("GL_NV_path_rendering", NVPathRendering.isAvailable(this)));
/* 6784 */     this.GL_NV_path_rendering_shared_edge = ext.contains("GL_NV_path_rendering_shared_edge");
/* 6785 */     this.GL_NV_pixel_data_range = (ext.contains("GL_NV_pixel_data_range") && checkExtension("GL_NV_pixel_data_range", NVPixelDataRange.isAvailable(this)));
/* 6786 */     this.GL_NV_point_sprite = (ext.contains("GL_NV_point_sprite") && checkExtension("GL_NV_point_sprite", NVPointSprite.isAvailable(this)));
/* 6787 */     this.GL_NV_primitive_restart = (ext.contains("GL_NV_primitive_restart") && checkExtension("GL_NV_primitive_restart", NVPrimitiveRestart.isAvailable(this)));
/* 6788 */     this.GL_NV_query_resource = (ext.contains("GL_NV_query_resource") && checkExtension("GL_NV_query_resource", NVQueryResource.isAvailable(this)));
/* 6789 */     this.GL_NV_query_resource_tag = (ext.contains("GL_NV_query_resource_tag") && checkExtension("GL_NV_query_resource_tag", NVQueryResourceTag.isAvailable(this)));
/* 6790 */     this.GL_NV_representative_fragment_test = ext.contains("GL_NV_representative_fragment_test");
/* 6791 */     this.GL_NV_robustness_video_memory_purge = ext.contains("GL_NV_robustness_video_memory_purge");
/* 6792 */     this.GL_NV_sample_locations = (ext.contains("GL_NV_sample_locations") && checkExtension("GL_NV_sample_locations", NVSampleLocations.isAvailable(this)));
/* 6793 */     this.GL_NV_sample_mask_override_coverage = ext.contains("GL_NV_sample_mask_override_coverage");
/* 6794 */     this.GL_NV_scissor_exclusive = (ext.contains("GL_NV_scissor_exclusive") && checkExtension("GL_NV_scissor_exclusive", NVScissorExclusive.isAvailable(this)));
/* 6795 */     this.GL_NV_shader_atomic_float = ext.contains("GL_NV_shader_atomic_float");
/* 6796 */     this.GL_NV_shader_atomic_float64 = ext.contains("GL_NV_shader_atomic_float64");
/* 6797 */     this.GL_NV_shader_atomic_fp16_vector = ext.contains("GL_NV_shader_atomic_fp16_vector");
/* 6798 */     this.GL_NV_shader_atomic_int64 = ext.contains("GL_NV_shader_atomic_int64");
/* 6799 */     this.GL_NV_shader_buffer_load = (ext.contains("GL_NV_shader_buffer_load") && checkExtension("GL_NV_shader_buffer_load", NVShaderBufferLoad.isAvailable(this)));
/* 6800 */     this.GL_NV_shader_buffer_store = ext.contains("GL_NV_shader_buffer_store");
/* 6801 */     this.GL_NV_shader_subgroup_partitioned = ext.contains("GL_NV_shader_subgroup_partitioned");
/* 6802 */     this.GL_NV_shader_texture_footprint = ext.contains("GL_NV_shader_texture_footprint");
/* 6803 */     this.GL_NV_shader_thread_group = ext.contains("GL_NV_shader_thread_group");
/* 6804 */     this.GL_NV_shader_thread_shuffle = ext.contains("GL_NV_shader_thread_shuffle");
/* 6805 */     this.GL_NV_shading_rate_image = (ext.contains("GL_NV_shading_rate_image") && checkExtension("GL_NV_shading_rate_image", NVShadingRateImage.isAvailable(this)));
/* 6806 */     this.GL_NV_stereo_view_rendering = ext.contains("GL_NV_stereo_view_rendering");
/* 6807 */     this.GL_NV_texgen_reflection = ext.contains("GL_NV_texgen_reflection");
/* 6808 */     this.GL_NV_texture_barrier = (ext.contains("GL_NV_texture_barrier") && checkExtension("GL_NV_texture_barrier", NVTextureBarrier.isAvailable(this)));
/* 6809 */     this.GL_NV_texture_compression_vtc = ext.contains("GL_NV_texture_compression_vtc");
/* 6810 */     this.GL_NV_texture_multisample = (ext.contains("GL_NV_texture_multisample") && checkExtension("GL_NV_texture_multisample", NVTextureMultisample.isAvailable(this)));
/* 6811 */     this.GL_NV_texture_rectangle_compressed = ext.contains("GL_NV_texture_rectangle_compressed");
/* 6812 */     this.GL_NV_transform_feedback = (ext.contains("GL_NV_transform_feedback") && checkExtension("GL_NV_transform_feedback", NVTransformFeedback.isAvailable(this)));
/* 6813 */     this.GL_NV_transform_feedback2 = (ext.contains("GL_NV_transform_feedback2") && checkExtension("GL_NV_transform_feedback2", NVTransformFeedback2.isAvailable(this)));
/* 6814 */     this.GL_NV_uniform_buffer_unified_memory = ext.contains("GL_NV_uniform_buffer_unified_memory");
/* 6815 */     this.GL_NV_vertex_array_range = (ext.contains("GL_NV_vertex_array_range") && checkExtension("GL_NV_vertex_array_range", NVVertexArrayRange.isAvailable(this)));
/* 6816 */     this.GL_NV_vertex_array_range2 = ext.contains("GL_NV_vertex_array_range2");
/* 6817 */     this.GL_NV_vertex_attrib_integer_64bit = (ext.contains("GL_NV_vertex_attrib_integer_64bit") && checkExtension("GL_NV_vertex_attrib_integer_64bit", NVVertexAttribInteger64bit.isAvailable(this, ext)));
/* 6818 */     this.GL_NV_vertex_buffer_unified_memory = (ext.contains("GL_NV_vertex_buffer_unified_memory") && checkExtension("GL_NV_vertex_buffer_unified_memory", NVVertexBufferUnifiedMemory.isAvailable(this)));
/* 6819 */     this.GL_NV_viewport_array2 = ext.contains("GL_NV_viewport_array2");
/* 6820 */     this.GL_NV_viewport_swizzle = (ext.contains("GL_NV_viewport_swizzle") && checkExtension("GL_NV_viewport_swizzle", NVViewportSwizzle.isAvailable(this)));
/* 6821 */     this.GL_NVX_blend_equation_advanced_multi_draw_buffers = ext.contains("GL_NVX_blend_equation_advanced_multi_draw_buffers");
/* 6822 */     this.GL_NVX_conditional_render = (ext.contains("GL_NVX_conditional_render") && checkExtension("GL_NVX_conditional_render", NVXConditionalRender.isAvailable(this)));
/* 6823 */     this.GL_NVX_gpu_memory_info = ext.contains("GL_NVX_gpu_memory_info");
/* 6824 */     this.GL_NVX_gpu_multicast2 = (ext.contains("GL_NVX_gpu_multicast2") && checkExtension("GL_NVX_gpu_multicast2", NVXGpuMulticast2.isAvailable(this)));
/* 6825 */     this.GL_NVX_progress_fence = (ext.contains("GL_NVX_progress_fence") && checkExtension("GL_NVX_progress_fence", NVXProgressFence.isAvailable(this)));
/* 6826 */     this.GL_OVR_multiview = (ext.contains("GL_OVR_multiview") && checkExtension("GL_OVR_multiview", OVRMultiview.isAvailable(this, ext)));
/* 6827 */     this.GL_OVR_multiview2 = ext.contains("GL_OVR_multiview2");
/*      */     
/* 6829 */     this.addresses = ThreadLocalUtil.getAddressesFromCapabilities(this);
/*      */   }
/*      */   
/*      */   boolean hasDSA(Set<String> ext) {
/* 6833 */     return (ext.contains("GL45") || ext.contains("GL_ARB_direct_state_access") || ext.contains("GL_EXT_direct_state_access"));
/*      */   }
/*      */   
/*      */   private static long getFunctionAddress(boolean fc, FunctionProvider provider, String functionName) {
/* 6837 */     return fc ? 0L : provider.getFunctionAddress(functionName);
/*      */   }
/*      */   
/*      */   private static boolean checkExtension(String extension, boolean supported) {
/* 6841 */     if (supported) {
/* 6842 */       return true;
/*      */     }
/*      */     
/* 6845 */     APIUtil.apiLog("[GL] " + extension + " was reported as available but an entry point is missing.");
/* 6846 */     return false;
/*      */   }
/*      */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\opengl\GLCapabilities.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */