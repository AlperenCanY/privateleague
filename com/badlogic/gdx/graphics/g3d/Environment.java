/*     */ package com.badlogic.gdx.graphics.g3d;
/*     */ 
/*     */ import com.badlogic.gdx.graphics.g3d.attributes.DirectionalLightsAttribute;
/*     */ import com.badlogic.gdx.graphics.g3d.attributes.PointLightsAttribute;
/*     */ import com.badlogic.gdx.graphics.g3d.attributes.SpotLightsAttribute;
/*     */ import com.badlogic.gdx.graphics.g3d.environment.BaseLight;
/*     */ import com.badlogic.gdx.graphics.g3d.environment.DirectionalLight;
/*     */ import com.badlogic.gdx.graphics.g3d.environment.PointLight;
/*     */ import com.badlogic.gdx.graphics.g3d.environment.ShadowMap;
/*     */ import com.badlogic.gdx.graphics.g3d.environment.SpotLight;
/*     */ import com.badlogic.gdx.utils.Array;
/*     */ import com.badlogic.gdx.utils.GdxRuntimeException;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class Environment
/*     */   extends Attributes
/*     */ {
/*     */   public ShadowMap shadowMap;
/*     */   
/*     */   public Environment add(BaseLight... lights) {
/*  39 */     for (BaseLight light : lights)
/*  40 */       add(light); 
/*  41 */     return this;
/*     */   }
/*     */   
/*     */   public Environment add(Array<BaseLight> lights) {
/*  45 */     for (Array.ArrayIterator<BaseLight> arrayIterator = lights.iterator(); arrayIterator.hasNext(); ) { BaseLight light = arrayIterator.next();
/*  46 */       add(light); }
/*  47 */      return this;
/*     */   }
/*     */   
/*     */   public Environment add(BaseLight light) {
/*  51 */     if (light instanceof DirectionalLight) {
/*  52 */       add((DirectionalLight)light);
/*  53 */     } else if (light instanceof PointLight) {
/*  54 */       add((PointLight)light);
/*  55 */     } else if (light instanceof SpotLight) {
/*  56 */       add((SpotLight)light);
/*     */     } else {
/*  58 */       throw new GdxRuntimeException("Unknown light type");
/*  59 */     }  return this;
/*     */   }
/*     */   
/*     */   public Environment add(DirectionalLight light) {
/*  63 */     DirectionalLightsAttribute dirLights = (DirectionalLightsAttribute)get(DirectionalLightsAttribute.Type);
/*  64 */     if (dirLights == null) set((Attribute)(dirLights = new DirectionalLightsAttribute())); 
/*  65 */     dirLights.lights.add(light);
/*  66 */     return this;
/*     */   }
/*     */   
/*     */   public Environment add(PointLight light) {
/*  70 */     PointLightsAttribute pointLights = (PointLightsAttribute)get(PointLightsAttribute.Type);
/*  71 */     if (pointLights == null) set((Attribute)(pointLights = new PointLightsAttribute())); 
/*  72 */     pointLights.lights.add(light);
/*  73 */     return this;
/*     */   }
/*     */   
/*     */   public Environment add(SpotLight light) {
/*  77 */     SpotLightsAttribute spotLights = (SpotLightsAttribute)get(SpotLightsAttribute.Type);
/*  78 */     if (spotLights == null) set((Attribute)(spotLights = new SpotLightsAttribute())); 
/*  79 */     spotLights.lights.add(light);
/*  80 */     return this;
/*     */   }
/*     */   
/*     */   public Environment remove(BaseLight... lights) {
/*  84 */     for (BaseLight light : lights)
/*  85 */       remove(light); 
/*  86 */     return this;
/*     */   }
/*     */   
/*     */   public Environment remove(Array<BaseLight> lights) {
/*  90 */     for (Array.ArrayIterator<BaseLight> arrayIterator = lights.iterator(); arrayIterator.hasNext(); ) { BaseLight light = arrayIterator.next();
/*  91 */       remove(light); }
/*  92 */      return this;
/*     */   }
/*     */   
/*     */   public Environment remove(BaseLight light) {
/*  96 */     if (light instanceof DirectionalLight) {
/*  97 */       remove((DirectionalLight)light);
/*  98 */     } else if (light instanceof PointLight) {
/*  99 */       remove((PointLight)light);
/* 100 */     } else if (light instanceof SpotLight) {
/* 101 */       remove((SpotLight)light);
/*     */     } else {
/* 103 */       throw new GdxRuntimeException("Unknown light type");
/* 104 */     }  return this;
/*     */   }
/*     */   
/*     */   public Environment remove(DirectionalLight light) {
/* 108 */     if (has(DirectionalLightsAttribute.Type)) {
/* 109 */       DirectionalLightsAttribute dirLights = (DirectionalLightsAttribute)get(DirectionalLightsAttribute.Type);
/* 110 */       dirLights.lights.removeValue(light, false);
/* 111 */       if (dirLights.lights.size == 0)
/* 112 */         remove(DirectionalLightsAttribute.Type); 
/*     */     } 
/* 114 */     return this;
/*     */   }
/*     */   
/*     */   public Environment remove(PointLight light) {
/* 118 */     if (has(PointLightsAttribute.Type)) {
/* 119 */       PointLightsAttribute pointLights = (PointLightsAttribute)get(PointLightsAttribute.Type);
/* 120 */       pointLights.lights.removeValue(light, false);
/* 121 */       if (pointLights.lights.size == 0)
/* 122 */         remove(PointLightsAttribute.Type); 
/*     */     } 
/* 124 */     return this;
/*     */   }
/*     */   
/*     */   public Environment remove(SpotLight light) {
/* 128 */     if (has(SpotLightsAttribute.Type)) {
/* 129 */       SpotLightsAttribute spotLights = (SpotLightsAttribute)get(SpotLightsAttribute.Type);
/* 130 */       spotLights.lights.removeValue(light, false);
/* 131 */       if (spotLights.lights.size == 0)
/* 132 */         remove(SpotLightsAttribute.Type); 
/*     */     } 
/* 134 */     return this;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\graphics\g3d\Environment.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */