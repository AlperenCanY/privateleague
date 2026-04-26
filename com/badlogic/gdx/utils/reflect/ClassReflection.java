/*     */ package com.badlogic.gdx.utils.reflect;
/*     */ 
/*     */ import java.lang.annotation.Annotation;
/*     */ import java.lang.reflect.Constructor;
/*     */ import java.lang.reflect.Field;
/*     */ import java.lang.reflect.Method;
/*     */ import java.lang.reflect.Modifier;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public final class ClassReflection
/*     */ {
/*     */   public static Class forName(String name) throws ReflectionException {
/*     */     try {
/*  28 */       return Class.forName(name);
/*  29 */     } catch (ClassNotFoundException e) {
/*  30 */       throw new ReflectionException("Class not found: " + name, e);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public static String getSimpleName(Class c) {
/*  36 */     return c.getSimpleName();
/*     */   }
/*     */ 
/*     */   
/*     */   public static boolean isInstance(Class c, Object obj) {
/*  41 */     return c.isInstance(obj);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static boolean isAssignableFrom(Class c1, Class<?> c2) {
/*  47 */     return c1.isAssignableFrom(c2);
/*     */   }
/*     */ 
/*     */   
/*     */   public static boolean isMemberClass(Class c) {
/*  52 */     return c.isMemberClass();
/*     */   }
/*     */ 
/*     */   
/*     */   public static boolean isStaticClass(Class c) {
/*  57 */     return Modifier.isStatic(c.getModifiers());
/*     */   }
/*     */ 
/*     */   
/*     */   public static boolean isArray(Class c) {
/*  62 */     return c.isArray();
/*     */   }
/*     */ 
/*     */   
/*     */   public static boolean isPrimitive(Class c) {
/*  67 */     return c.isPrimitive();
/*     */   }
/*     */ 
/*     */   
/*     */   public static boolean isEnum(Class c) {
/*  72 */     return c.isEnum();
/*     */   }
/*     */ 
/*     */   
/*     */   public static boolean isAnnotation(Class c) {
/*  77 */     return c.isAnnotation();
/*     */   }
/*     */ 
/*     */   
/*     */   public static boolean isInterface(Class c) {
/*  82 */     return c.isInterface();
/*     */   }
/*     */ 
/*     */   
/*     */   public static boolean isAbstract(Class c) {
/*  87 */     return Modifier.isAbstract(c.getModifiers());
/*     */   }
/*     */ 
/*     */   
/*     */   public static <T> T newInstance(Class<T> c) throws ReflectionException {
/*     */     try {
/*  93 */       return c.newInstance();
/*  94 */     } catch (InstantiationException e) {
/*  95 */       throw new ReflectionException("Could not instantiate instance of class: " + c.getName(), e);
/*  96 */     } catch (IllegalAccessException e) {
/*  97 */       throw new ReflectionException("Could not instantiate instance of class: " + c.getName(), e);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public static Class getComponentType(Class c) {
/* 103 */     return c.getComponentType();
/*     */   }
/*     */ 
/*     */   
/*     */   public static Constructor[] getConstructors(Class c) {
/* 108 */     Constructor[] constructors = (Constructor[])c.getConstructors();
/* 109 */     Constructor[] result = new Constructor[constructors.length];
/* 110 */     for (int i = 0, j = constructors.length; i < j; i++) {
/* 111 */       result[i] = new Constructor(constructors[i]);
/*     */     }
/* 113 */     return result;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static Constructor getConstructor(Class c, Class... parameterTypes) throws ReflectionException {
/*     */     try {
/* 120 */       return new Constructor(c.getConstructor(parameterTypes));
/* 121 */     } catch (SecurityException e) {
/* 122 */       throw new ReflectionException("Security violation occurred while getting constructor for class: '" + c.getName() + "'.", e);
/*     */     }
/* 124 */     catch (NoSuchMethodException e) {
/* 125 */       throw new ReflectionException("Constructor not found for class: " + c.getName(), e);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static Constructor getDeclaredConstructor(Class c, Class... parameterTypes) throws ReflectionException {
/*     */     try {
/* 133 */       return new Constructor(c.getDeclaredConstructor(parameterTypes));
/* 134 */     } catch (SecurityException e) {
/* 135 */       throw new ReflectionException("Security violation while getting constructor for class: " + c.getName(), e);
/* 136 */     } catch (NoSuchMethodException e) {
/* 137 */       throw new ReflectionException("Constructor not found for class: " + c.getName(), e);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public static Object[] getEnumConstants(Class<Object> c) {
/* 143 */     return c.getEnumConstants();
/*     */   }
/*     */ 
/*     */   
/*     */   public static Method[] getMethods(Class c) {
/* 148 */     Method[] methods = c.getMethods();
/* 149 */     Method[] result = new Method[methods.length];
/* 150 */     for (int i = 0, j = methods.length; i < j; i++) {
/* 151 */       result[i] = new Method(methods[i]);
/*     */     }
/* 153 */     return result;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static Method getMethod(Class c, String name, Class... parameterTypes) throws ReflectionException {
/*     */     try {
/* 160 */       return new Method(c.getMethod(name, parameterTypes));
/* 161 */     } catch (SecurityException e) {
/* 162 */       throw new ReflectionException("Security violation while getting method: " + name + ", for class: " + c.getName(), e);
/* 163 */     } catch (NoSuchMethodException e) {
/* 164 */       throw new ReflectionException("Method not found: " + name + ", for class: " + c.getName(), e);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public static Method[] getDeclaredMethods(Class c) {
/* 170 */     Method[] methods = c.getDeclaredMethods();
/* 171 */     Method[] result = new Method[methods.length];
/* 172 */     for (int i = 0, j = methods.length; i < j; i++) {
/* 173 */       result[i] = new Method(methods[i]);
/*     */     }
/* 175 */     return result;
/*     */   }
/*     */ 
/*     */   
/*     */   public static Method getDeclaredMethod(Class c, String name, Class... parameterTypes) throws ReflectionException {
/*     */     try {
/* 181 */       return new Method(c.getDeclaredMethod(name, parameterTypes));
/* 182 */     } catch (SecurityException e) {
/* 183 */       throw new ReflectionException("Security violation while getting method: " + name + ", for class: " + c.getName(), e);
/* 184 */     } catch (NoSuchMethodException e) {
/* 185 */       throw new ReflectionException("Method not found: " + name + ", for class: " + c.getName(), e);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public static Field[] getFields(Class c) {
/* 191 */     Field[] fields = c.getFields();
/* 192 */     Field[] result = new Field[fields.length];
/* 193 */     for (int i = 0, j = fields.length; i < j; i++) {
/* 194 */       result[i] = new Field(fields[i]);
/*     */     }
/* 196 */     return result;
/*     */   }
/*     */ 
/*     */   
/*     */   public static Field getField(Class c, String name) throws ReflectionException {
/*     */     try {
/* 202 */       return new Field(c.getField(name));
/* 203 */     } catch (SecurityException e) {
/* 204 */       throw new ReflectionException("Security violation while getting field: " + name + ", for class: " + c.getName(), e);
/* 205 */     } catch (NoSuchFieldException e) {
/* 206 */       throw new ReflectionException("Field not found: " + name + ", for class: " + c.getName(), e);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public static Field[] getDeclaredFields(Class c) {
/* 212 */     Field[] fields = c.getDeclaredFields();
/* 213 */     Field[] result = new Field[fields.length];
/* 214 */     for (int i = 0, j = fields.length; i < j; i++) {
/* 215 */       result[i] = new Field(fields[i]);
/*     */     }
/* 217 */     return result;
/*     */   }
/*     */ 
/*     */   
/*     */   public static Field getDeclaredField(Class c, String name) throws ReflectionException {
/*     */     try {
/* 223 */       return new Field(c.getDeclaredField(name));
/* 224 */     } catch (SecurityException e) {
/* 225 */       throw new ReflectionException("Security violation while getting field: " + name + ", for class: " + c.getName(), e);
/* 226 */     } catch (NoSuchFieldException e) {
/* 227 */       throw new ReflectionException("Field not found: " + name + ", for class: " + c.getName(), e);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public static boolean isAnnotationPresent(Class c, Class<? extends Annotation> annotationType) {
/* 233 */     return c.isAnnotationPresent(annotationType);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static Annotation[] getAnnotations(Class c) {
/* 239 */     Annotation[] annotations = c.getAnnotations();
/* 240 */     Annotation[] result = new Annotation[annotations.length];
/* 241 */     for (int i = 0; i < annotations.length; i++) {
/* 242 */       result[i] = new Annotation(annotations[i]);
/*     */     }
/* 244 */     return result;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static Annotation getAnnotation(Class c, Class<? extends Annotation> annotationType) {
/* 250 */     Annotation annotation = (Annotation)c.getAnnotation(annotationType);
/* 251 */     if (annotation != null) return new Annotation(annotation); 
/* 252 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static Annotation[] getDeclaredAnnotations(Class c) {
/* 258 */     Annotation[] annotations = c.getDeclaredAnnotations();
/* 259 */     Annotation[] result = new Annotation[annotations.length];
/* 260 */     for (int i = 0; i < annotations.length; i++) {
/* 261 */       result[i] = new Annotation(annotations[i]);
/*     */     }
/* 263 */     return result;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static Annotation getDeclaredAnnotation(Class c, Class<? extends Annotation> annotationType) {
/* 269 */     Annotation[] annotations = c.getDeclaredAnnotations();
/* 270 */     for (Annotation annotation : annotations) {
/* 271 */       if (annotation.annotationType().equals(annotationType)) return new Annotation(annotation); 
/*     */     } 
/* 273 */     return null;
/*     */   }
/*     */   
/*     */   public static Class[] getInterfaces(Class c) {
/* 277 */     return c.getInterfaces();
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gd\\utils\reflect\ClassReflection.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */